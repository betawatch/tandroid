// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ne implements ky2, acf, taf, ac1, ul0, wva {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public ne(int i, byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.c = new long[i];
                return;
            case 11:
                if (i > 0) {
                    this.c = new Object[i];
                    return;
                } else {
                    ji6.l("The max pool size must be > 0");
                    throw null;
                }
            case 16:
                this.c = new CountDownLatch(1);
                this.b = i;
                return;
            default:
                this.c = ByteBuffer.allocate(i);
                this.b = 0;
                return;
        }
    }

    public final void A(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = w();
        }
    }

    @Override // ky2
    public final boolean A0() {
        return false;
    }

    @Override // ac1
    public final String B0() {
        return null;
    }

    @Override // ky2
    public final boolean C1() {
        return false;
    }

    @Override // ac1
    public final void D(String str) {
        String c = e21.c(str);
        if (TextUtils.isEmpty(c)) {
            nm.h3(new yt6((byte) 15));
        } else {
            gj7.w1(this.b).e2().a(c, null, new d45((e) this.c, (byte) 1));
        }
    }

    public final byte E(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    public final int F(Bitmap bitmap) {
        q8f q8fVar = (q8f) this.c;
        if (q8fVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            q8fVar.f(bitmap);
        }
        return this.b;
    }

    @Override // ky2
    public final boolean F0() {
        return false;
    }

    public final long H(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        ji6.i(this.b, emb.m(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override // ky2
    public final boolean I() {
        return false;
    }

    @Override // taf
    public final void I0() {
        xp7 xp7Var = (xp7) this.c;
        int i = this.b;
        ng3 ng3Var = xp7Var.o;
        ng3Var.getClass();
        synchronized (ng3Var) {
            evh.q(t7f.l(ng3Var.f, i));
            boolean z = false;
            byte b = 1;
            evh.q(ng3Var.o != -1);
            ((mg3) ng3Var.f.get(i)).b = true;
            int i2 = 0;
            while (true) {
                if (i2 >= ng3Var.f.size()) {
                    z = true;
                    break;
                } else if (!((mg3) ng3Var.f.valueAt(i2)).b) {
                    break;
                } else {
                    i2++;
                }
            }
            ng3Var.g = z;
            if (((mg3) ng3Var.f.get(ng3Var.o)).a.isEmpty()) {
                if (i == ng3Var.o) {
                    ng3Var.d();
                }
                if (z) {
                    ng3Var.a.s();
                    return;
                }
            }
            if (i != ng3Var.o && ((mg3) ng3Var.f.get(i)).a.size() == 1) {
                ng3Var.e.f(new jg3(ng3Var, b), true);
            }
        }
    }

    public final boolean J(int i) {
        return (E(i / 8) & (1 << (i % 8))) != 0;
    }

    @Override // ky2
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    public final List K(h69 h69Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (N(32)) {
            return list2;
        }
        z68 z68Var = new z68((byte[]) h69Var.b);
        while (z68Var.a() > 0) {
            int A = z68Var.A();
            int A2 = z68Var.b + z68Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = z68Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = z68Var.y(3, StandardCharsets.UTF_8);
                    int A4 = z68Var.A();
                    boolean z = (A4 & 128) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) z68Var.A();
                    z68Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = lm2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    ct4 ct4Var = new ct4();
                    ct4Var.s = sm7.n(str);
                    ct4Var.d = y;
                    ct4Var.S = i;
                    ct4Var.v = list;
                    arrayList.add(new dt4(ct4Var));
                }
                list2 = arrayList;
            }
            z68Var.N(A2);
        }
        return list2;
    }

    public final int L() {
        int i = this.b;
        int i2 = i + 4;
        rxf rxfVar = (rxf) this.c;
        if (i2 > rxfVar.d) {
            throw rxf.a();
        }
        int i3 = rxfVar.a.getInt(i);
        this.b += 4;
        return i3;
    }

    public final boolean N(int i) {
        return (this.b & i) != 0;
    }

    public final void O(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            u(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final void P(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            u(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    public final int Q(int[] iArr, int i) {
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            if (J(i2 + i4)) {
                i5 += i3;
            }
            i4++;
            i3 <<= 1;
        }
        iArr[0] = iArr[0] + i;
        return i5;
    }

    public final long R(sd3 sd3Var) {
        z68 z68Var = (z68) this.c;
        int i = 0;
        sd3Var.i(z68Var.a, 0, 1, false);
        int i2 = z68Var.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        sd3Var.i(z68Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (z68Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void T(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                vce.b("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    @Override // ac1
    public final boolean U(String str, tb1 tb1Var) {
        return false;
    }

    @Override // ul0
    public final se6 W(vz6 vz6Var) {
        se6 W = ((ul0) this.c).W(vz6Var);
        if (W == null) {
            return null;
        }
        return e4.o(W, new dw4(this, (byte) 3));
    }

    public final byte[] X(int i, int i2) {
        int i3 = i2 - i;
        if (i3 < 0 || i < 0 || this.b < i2) {
            throw new IllegalArgumentException(String.format("Bad range: beginIndex=%d, endIndex=%d, length=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.b)));
        }
        byte[] bArr = new byte[i3];
        if (i3 != 0) {
            System.arraycopy(((ByteBuffer) this.c).array(), i, bArr, 0, i3);
        }
        return bArr;
    }

    @Override // ky2
    public final String Z0(boolean z) {
        return null;
    }

    @Override // ky2
    public final long a() {
        return 0L;
    }

    @Override // ky2
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override // ky2
    public final boolean b() {
        return false;
    }

    public final Object c() {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object obj = objArr[i2];
        obj.getClass();
        objArr[i2] = null;
        this.b--;
        return obj;
    }

    @Override // taf
    public final void d(laf lafVar) {
        xp7 xp7Var = (xp7) this.c;
        xp7Var.e.execute(new yj7(xp7Var, lafVar, (byte) 14));
    }

    @Override // ky2
    public final boolean e() {
        return false;
    }

    @Override // ky2
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override // ky2
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override // ky2
    public final boolean i1() {
        return false;
    }

    public final void j(int i, int i2, int i3) {
        if (i3 == 0 || i >= i2) {
            return;
        }
        int i4 = this.b;
        if (i4 >= 3) {
            int[] iArr = (int[]) this.c;
            if (iArr[i4 - 1] == i3 && iArr[i4 - 2] == i) {
                iArr[i4 - 2] = i2;
                return;
            }
        }
        int i5 = i4 + 3;
        int[] iArr2 = (int[]) this.c;
        if (i5 > iArr2.length) {
            iArr2 = Arrays.copyOf(iArr2, iArr2.length << 1);
            this.c = iArr2;
        }
        int i6 = this.b;
        int i7 = i6 + 1;
        this.b = i7;
        iArr2[i6] = i;
        int i8 = i6 + 2;
        this.b = i8;
        iArr2[i7] = i2;
        this.b = i6 + 3;
        iArr2[i8] = i3;
    }

    @Override // ky2
    public final Boolean j2(TLRPC.Document document) {
        return null;
    }

    public final void l(long j) {
        int i = this.b;
        long[] jArr = (long[]) this.c;
        if (i == jArr.length) {
            jArr = Arrays.copyOf(jArr, i << 1);
            this.c = jArr;
        }
        int i2 = this.b;
        this.b = i2 + 1;
        jArr[i2] = j;
    }

    @Override // ky2
    public final g16 l1(ViewGroup viewGroup) {
        g16 I = g16.I(viewGroup, null, new View(((o82) this.c).getContext()));
        final byte b = 0;
        I.s = (short) 0;
        I.t = false;
        String M0 = ki6.M0(2131745833, null);
        final int i = this.b;
        I.b(R.drawable.msg_replace, M0, new Runnable(this) { // from class: y72
            public final /* synthetic */ ne b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i2 = i;
                ne neVar = this.b;
                switch (b2) {
                    case 0:
                        ((o82) neVar.c).s0(i2);
                        break;
                    default:
                        ((o82) neVar.c).w0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_delete, ki6.M0(2131751521, null), new Runnable(this) { // from class: y72
            public final /* synthetic */ ne b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i2 = i;
                ne neVar = this.b;
                switch (b22) {
                    case 0:
                        ((o82) neVar.c).s0(i2);
                        break;
                    default:
                        ((o82) neVar.c).w0(i2, null);
                        break;
                }
            }
        }, true);
        return I;
    }

    @Override // ky2
    public final boolean m() {
        return false;
    }

    @Override // ky2
    public final boolean m2() {
        return true;
    }

    public final void n(long[] jArr) {
        int length = this.b + jArr.length;
        long[] jArr2 = (long[]) this.c;
        if (length > jArr2.length) {
            jArr2 = Arrays.copyOf(jArr2, Math.max(jArr2.length << 1, length));
            this.c = jArr2;
        }
        System.arraycopy(jArr, 0, jArr2, this.b, jArr.length);
        this.b = length;
    }

    @Override // ky2
    public final boolean n0() {
        return true;
    }

    @Override // ky2
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override // acf
    public final void onStateChanged(boolean z, int i) {
        nm.h3(new mu((Object) this, this.b, i, (byte) 9));
    }

    @Override // acf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final int p(int i, int i2) {
        int L = L();
        if (L < 0 || L > i || ((L * i2) << 2) > ((rxf) this.c).d - this.b) {
            throw rxf.a();
        }
        return L;
    }

    @Override // ul0
    public final se6 p0(byte[] bArr) {
        return e4.o(((ul0) this.c).p0(bArr), new dw4(this, (byte) 3));
    }

    @Override // ky2
    public final boolean q() {
        return true;
    }

    public final af r() {
        yd ydVar = (yd) this.c;
        ContextThemeWrapper contextThemeWrapper = ydVar.a;
        af afVar = new af(contextThemeWrapper, this.b);
        View view = ydVar.e;
        be beVar = afVar.f;
        if (view != null) {
            beVar.r = view;
        } else {
            CharSequence charSequence = ydVar.d;
            if (charSequence != null) {
                beVar.d = charSequence;
                TextView textView = beVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = ydVar.c;
            if (drawable != null) {
                beVar.n = drawable;
                ImageView imageView = beVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    beVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = ydVar.f;
        if (charSequence2 != null) {
            jl0 jl0Var = ydVar.g;
            beVar.getClass();
            Message obtainMessage = jl0Var != null ? beVar.z.obtainMessage(-2, jl0Var) : null;
            beVar.j = charSequence2;
            beVar.k = obtainMessage;
        }
        if (ydVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) ydVar.b.inflate(beVar.v, (ViewGroup) null);
            int i = ydVar.l ? beVar.w : beVar.x;
            ListAdapter listAdapter = ydVar.i;
            if (listAdapter == null) {
                listAdapter = new ae(contextThemeWrapper, i, android.R.id.text1, null);
            }
            beVar.s = listAdapter;
            beVar.t = ydVar.m;
            if (ydVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new xd(ydVar, beVar));
            }
            if (ydVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            beVar.e = alertController$RecycleListView;
        }
        View view2 = ydVar.k;
        if (view2 != null) {
            beVar.f = view2;
            beVar.g = false;
        }
        afVar.setCancelable(true);
        afVar.setCanceledOnTouchOutside(true);
        afVar.setOnCancelListener(null);
        afVar.setOnDismissListener(null);
        k87 k87Var = ydVar.h;
        if (k87Var != null) {
            afVar.setOnKeyListener(k87Var);
        }
        return afVar;
    }

    @Override // ky2
    public final boolean s() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final p1f t(int i, h69 h69Var) {
        String str = (String) h69Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new qf8(new qo7(str, h69Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new qf8(new cw3());
            }
            if (i == 27) {
                if (N(4)) {
                    return null;
                }
                return new qf8(new tk5(new w7a(K(h69Var), (byte) 0), N(1), N(8)));
            }
            if (i == 36) {
                return new qf8(new vk5(new w7a(K(h69Var), (byte) 0)));
            }
            if (i == 45) {
                return new qf8(new so7());
            }
            if (i == 89) {
                return new qf8(new cw3((List) h69Var.d));
            }
            if (i == 172) {
                return new qf8(new g4(str, h69Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new p6a(new wa7("application/vnd.dvb.ait", (byte) 4));
            }
            if (i != 138) {
                if (i == 139) {
                    return new qf8(new mv3(str, h69Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (N(2)) {
                            return null;
                        }
                        return new qf8(new nb(h69Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new qf8(new qk5(new w7a(K(h69Var), (byte) 1)));
                    case 17:
                        if (N(2)) {
                            return null;
                        }
                        return new qf8(new p66(str, h69Var.a()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case yv7.M1 /* 129 */:
                                return new qf8(new g4(str, h69Var.a(), "video/mp2t", (byte) 0));
                            case yv7.N1 /* 130 */:
                                if (!N(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case yv7.R1 /* 134 */:
                                        if (N(16)) {
                                            return null;
                                        }
                                        return new p6a(new wa7("application/x-scte35", (byte) 4));
                                    case yv7.S1 /* 135 */:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new qf8(new mv3(str, h69Var.a(), TLObject.FLAG_12));
        }
        return new qf8(new nk5(new w7a(K(h69Var), (byte) 1), "video/mp2t"));
    }

    public final String toString() {
        switch (this.a) {
            case 19:
                av5 av5Var = (av5) this.c;
                int i = av5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    int b = av5Var.b(i2);
                    String str = t7f.a;
                    arrayList.add(new String(new byte[]{(byte) (b >> 24), (byte) (b >> 16), (byte) (b >> 8), (byte) b}, StandardCharsets.US_ASCII));
                }
                StringBuilder sb = new StringBuilder("UnsupportedBrands{major=");
                int i3 = this.b;
                String str2 = t7f.a;
                sb.append(new String(new byte[]{(byte) (i3 >> 24), (byte) (i3 >> 16), (byte) (i3 >> 8), (byte) i3}, StandardCharsets.US_ASCII));
                sb.append(", compatible=");
                sb.append(arrayList);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final void u(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    @Override // ky2
    public final boolean v(int i) {
        return false;
    }

    public final float w() {
        float intBitsToFloat = Float.intBitsToFloat(L());
        if (Float.isNaN(intBitsToFloat) || Float.isInfinite(intBitsToFloat)) {
            return 0.0f;
        }
        return intBitsToFloat;
    }

    public final void z(hi4 hi4Var, final String str, final long j, final long j2, final boolean z) {
        ((xt5) this.c).u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = hi4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            hi4Var.S = elapsedRealtime;
            final int i = this.b;
            nm.h3(new Runnable() { // from class: gt5
                @Override // java.lang.Runnable
                public final void run() {
                    yv7.f(i).k(yv7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }

    @Override // ky2
    public final xa7 z0() {
        return null;
    }

    @Override // acf
    public final void onRenderedFirstFrame() {
    }

    @Override // ky2
    public final void H1() {
    }

    @Override // ky2
    public final void S() {
    }

    @Override // ky2
    public final void T1() {
    }

    @Override // ky2
    public final void V() {
    }

    @Override // taf
    public final void o0() {
    }

    @Override // ac1
    public final void onDismiss() {
    }

    @Override // ky2
    public final void B(String str) {
    }

    @Override // ky2
    public final void E0(TLRPC.Document document) {
    }

    @Override // ky2
    public final void G(TLRPC.Document document) {
    }

    @Override // ky2
    public final void M(TLRPC.Document document) {
    }

    @Override // ac1
    public final void N0(to7 to7Var) {
    }

    @Override // ky2
    public final void X0(TLRPC.Document document) {
    }

    @Override // ky2
    public final void c2(String str) {
    }

    @Override // ky2
    public final void g0(TLRPC.Document document) {
    }

    @Override // ky2
    public final void h1(TLRPC.Document document) {
    }

    @Override // taf
    public final void k(float f) {
    }

    @Override // acf
    public final void onRenderedFirstFrame(al alVar) {
    }

    @Override // acf
    public final void onSeekFinished(al alVar) {
    }

    @Override // acf
    public final void onSeekStarted(al alVar) {
    }

    @Override // acf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // ky2
    public final void q1(ofa ofaVar) {
    }

    @Override // ky2
    public final void u0(String str) {
    }

    @Override // taf
    public final void f(int i, int i2) {
    }

    @Override // taf
    public final void h(long j, boolean z) {
    }

    @Override // ky2
    public final void j0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // acf
    public final void onError(ccf ccfVar, Exception exc) {
    }

    @Override // ky2
    public final void w1(Object obj, Object obj2) {
    }

    @Override // ky2
    public final void y(x7c x7cVar, boolean z) {
    }

    public /* synthetic */ ne(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ ne(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public ne(vu2 vu2Var, int i) {
        this.a = (byte) 22;
        dvh.h(vu2Var);
        this.c = vu2Var;
        this.b = i;
    }

    public ne(byte b) {
        this.a = b;
        switch (b) {
            case 15:
                this.c = new z68(8);
                break;
            case 20:
                this.c = new q8f();
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    public ne(int[] iArr, int i) {
        this.a = (byte) 19;
        this.b = i;
        av5 av5Var = av5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            av5Var = new av5(copyOf, copyOf.length);
        }
        this.c = av5Var;
    }

    public /* synthetic */ ne(byte b, boolean z) {
        this.a = b;
    }

    public ne(rxf rxfVar) {
        this.a = (byte) 21;
        this.c = rxfVar;
        this.b = 20;
    }

    @Override // ky2
    public final void C(CharSequence charSequence, String str, av1 av1Var) {
    }

    public ne(Context context) {
        this.a = (byte) 0;
        int e = af.e(context, 0);
        this.c = new yd(new ContextThemeWrapper(context, af.e(context, e)));
        this.b = e;
    }

    @Override // acf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // ky2
    public final void q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ky2
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

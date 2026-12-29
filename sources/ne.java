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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ne implements my2, wff, pef, bc1, ul0, rxa {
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
                    ej6.j("The max pool size must be > 0");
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

    @Override // my2
    public final boolean A0() {
        return false;
    }

    @Override // my2
    public final boolean C1() {
        return false;
    }

    @Override // bc1
    public final void D(String str) {
        String c = f21.c(str);
        if (TextUtils.isEmpty(c)) {
            nm.h3(new ln6((byte) 19));
        } else {
            mk7.w1(this.b).e2().a(c, null, new e45((e) this.c, (byte) 1));
        }
    }

    @Override // ul0
    public final we6 D0(byte[] bArr) {
        return e4.o(((ul0) this.c).D0(bArr), new ew4(this, (byte) 3));
    }

    public final byte E(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    public final int F(Bitmap bitmap) {
        hcf hcfVar = (hcf) this.c;
        if (hcfVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            hcfVar.f(bitmap);
        }
        return this.b;
    }

    @Override // my2
    public final boolean F0() {
        return false;
    }

    @Override // my2
    public final boolean G() {
        return false;
    }

    public final long H(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        ej6.h(this.b, mob.m(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override // pef
    public final void I0() {
        cr7 cr7Var = (cr7) this.c;
        int i = this.b;
        og3 og3Var = cr7Var.o;
        og3Var.getClass();
        synchronized (og3Var) {
            wyh.q(lbf.l(og3Var.f, i));
            boolean z = false;
            byte b = 1;
            wyh.q(og3Var.o != -1);
            ((ng3) og3Var.f.get(i)).b = true;
            int i2 = 0;
            while (true) {
                if (i2 >= og3Var.f.size()) {
                    z = true;
                    break;
                } else if (!((ng3) og3Var.f.valueAt(i2)).b) {
                    break;
                } else {
                    i2++;
                }
            }
            og3Var.g = z;
            if (((ng3) og3Var.f.get(og3Var.o)).a.isEmpty()) {
                if (i == og3Var.o) {
                    og3Var.d();
                }
                if (z) {
                    og3Var.a.s();
                    return;
                }
            }
            if (i != og3Var.o && ((ng3) og3Var.f.get(i)).a.size() == 1) {
                og3Var.e.f(new kg3(og3Var, b), true);
            }
        }
    }

    public final boolean J(int i) {
        return (E(i / 8) & (1 << (i % 8))) != 0;
    }

    @Override // my2
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    public final List K(a89 a89Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (N(32)) {
            return list2;
        }
        r88 r88Var = new r88((byte[]) a89Var.b);
        while (r88Var.a() > 0) {
            int A = r88Var.A();
            int A2 = r88Var.b + r88Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = r88Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = r88Var.y(3, StandardCharsets.UTF_8);
                    int A4 = r88Var.A();
                    boolean z = (A4 & 128) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) r88Var.A();
                    r88Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = mm2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    dt4 dt4Var = new dt4();
                    dt4Var.s = xn7.n(str);
                    dt4Var.d = y;
                    dt4Var.S = i;
                    dt4Var.v = list;
                    arrayList.add(new et4(dt4Var));
                }
                list2 = arrayList;
            }
            r88Var.N(A2);
        }
        return list2;
    }

    public final int L() {
        int i = this.b;
        int i2 = i + 4;
        l1g l1gVar = (l1g) this.c;
        if (i2 > l1gVar.d) {
            throw l1g.a();
        }
        int i3 = l1gVar.a.getInt(i);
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

    public final long R(td3 td3Var) {
        r88 r88Var = (r88) this.c;
        int i = 0;
        td3Var.i(r88Var.a, 0, 1, false);
        int i2 = r88Var.a[0] & 255;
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
        td3Var.i(r88Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (r88Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void S(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                rfe.b("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    @Override // bc1
    public final boolean T(String str, ub1 ub1Var) {
        return false;
    }

    public final byte[] V(int i, int i2) {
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

    @Override // ul0
    public final we6 Z(c17 c17Var) {
        we6 Z = ((ul0) this.c).Z(c17Var);
        if (Z == null) {
            return null;
        }
        return e4.o(Z, new ew4(this, (byte) 3));
    }

    @Override // my2
    public final String Z0(boolean z) {
        return null;
    }

    @Override // my2
    public final long a() {
        return 0L;
    }

    @Override // my2
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override // my2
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

    @Override // pef
    public final void d(hef hefVar) {
        cr7 cr7Var = (cr7) this.c;
        cr7Var.e.execute(new fk7(cr7Var, hefVar, (byte) 17));
    }

    @Override // my2
    public final boolean e() {
        return false;
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override // my2
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override // my2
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

    @Override // my2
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

    @Override // my2
    public final h16 l1(ViewGroup viewGroup) {
        h16 I = h16.I(viewGroup, null, new View(((p82) this.c).getContext()));
        final byte b = 0;
        I.s = (short) 0;
        I.t = false;
        String M0 = fj6.M0(2131745800, null);
        final int i = this.b;
        I.b(R.drawable.msg_replace, M0, new Runnable(this) { // from class: z72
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
                        ((p82) neVar.c).s0(i2);
                        break;
                    default:
                        ((p82) neVar.c).w0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_delete, fj6.M0(2131751521, null), new Runnable(this) { // from class: z72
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
                        ((p82) neVar.c).s0(i2);
                        break;
                    default:
                        ((p82) neVar.c).w0(i2, null);
                        break;
                }
            }
        }, true);
        return I;
    }

    @Override // my2
    public final boolean m() {
        return false;
    }

    @Override // my2
    public final boolean m0() {
        return true;
    }

    @Override // my2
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

    @Override // my2
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override // wff
    public final void onStateChanged(boolean z, int i) {
        nm.h3(new mu((Object) this, this.b, i, (byte) 9));
    }

    @Override // wff
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final int p(int i, int i2) {
        int L = L();
        if (L < 0 || L > i || ((L * i2) << 2) > ((l1g) this.c).d - this.b) {
            throw l1g.a();
        }
        return L;
    }

    @Override // my2
    public final boolean q() {
        return true;
    }

    @Override // bc1
    public final String q0() {
        return null;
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
        q97 q97Var = ydVar.h;
        if (q97Var != null) {
            afVar.setOnKeyListener(q97Var);
        }
        return afVar;
    }

    @Override // my2
    public final boolean s() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h5f t(int i, a89 a89Var) {
        String str = (String) a89Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new ih8(new vp7(str, a89Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new ih8(new dw3());
            }
            if (i == 27) {
                if (N(4)) {
                    return null;
                }
                return new ih8(new vk5(new r9a(K(a89Var), (byte) 0), N(1), N(8)));
            }
            if (i == 36) {
                return new ih8(new xk5(new r9a(K(a89Var), (byte) 0)));
            }
            if (i == 45) {
                return new ih8(new xp7());
            }
            if (i == 89) {
                return new ih8(new dw3((List) a89Var.d));
            }
            if (i == 172) {
                return new ih8(new g4(str, a89Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new k8a(new cc7("application/vnd.dvb.ait", (byte) 4));
            }
            if (i != 138) {
                if (i == 139) {
                    return new ih8(new nv3(str, a89Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (N(2)) {
                            return null;
                        }
                        return new ih8(new nb(a89Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new ih8(new sk5(new r9a(K(a89Var), (byte) 1)));
                    case 17:
                        if (N(2)) {
                            return null;
                        }
                        return new ih8(new s66(str, a89Var.a()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case ex7.M1 /* 129 */:
                                return new ih8(new g4(str, a89Var.a(), "video/mp2t", (byte) 0));
                            case ex7.N1 /* 130 */:
                                if (!N(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case ex7.R1 /* 134 */:
                                        if (N(16)) {
                                            return null;
                                        }
                                        return new k8a(new cc7("application/x-scte35", (byte) 4));
                                    case ex7.S1 /* 135 */:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new ih8(new nv3(str, a89Var.a(), TLObject.FLAG_12));
        }
        return new ih8(new pk5(new r9a(K(a89Var), (byte) 1), "video/mp2t"));
    }

    public final String toString() {
        switch (this.a) {
            case 18:
                cv5 cv5Var = (cv5) this.c;
                int i = cv5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    int b = cv5Var.b(i2);
                    String str = lbf.a;
                    arrayList.add(new String(new byte[]{(byte) (b >> 24), (byte) (b >> 16), (byte) (b >> 8), (byte) b}, StandardCharsets.US_ASCII));
                }
                StringBuilder sb = new StringBuilder("UnsupportedBrands{major=");
                int i3 = this.b;
                String str2 = lbf.a;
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

    @Override // my2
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

    public final void z(ii4 ii4Var, final String str, final long j, final long j2, final boolean z) {
        ((zt5) this.c).u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = ii4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            ii4Var.S = elapsedRealtime;
            final int i = this.b;
            nm.h3(new Runnable() { // from class: it5
                @Override // java.lang.Runnable
                public final void run() {
                    ex7.f(i).k(ex7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }

    @Override // my2
    public final dc7 z0() {
        return null;
    }

    @Override // wff
    public final void onRenderedFirstFrame() {
    }

    @Override // pef
    public final void B0() {
    }

    @Override // my2
    public final void I1() {
    }

    @Override // my2
    public final void M() {
    }

    @Override // my2
    public final void U() {
    }

    @Override // my2
    public final void U1() {
    }

    @Override // bc1
    public final void onDismiss() {
    }

    @Override // my2
    public final void B(String str) {
    }

    @Override // my2
    public final void C(TLRPC.Document document) {
    }

    @Override // my2
    public final void E0(TLRPC.Document document) {
    }

    @Override // my2
    public final void I(TLRPC.Document document) {
    }

    @Override // bc1
    public final void N0(yp7 yp7Var) {
    }

    @Override // my2
    public final void X0(TLRPC.Document document) {
    }

    @Override // my2
    public final void c2(String str) {
    }

    @Override // my2
    public final void f0(TLRPC.Document document) {
    }

    @Override // my2
    public final void h1(TLRPC.Document document) {
    }

    @Override // pef
    public final void k(float f) {
    }

    @Override // wff
    public final void onRenderedFirstFrame(al alVar) {
    }

    @Override // wff
    public final void onSeekFinished(al alVar) {
    }

    @Override // wff
    public final void onSeekStarted(al alVar) {
    }

    @Override // wff
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // my2
    public final void q1(hha hhaVar) {
    }

    @Override // my2
    public final void t0(String str) {
    }

    @Override // pef
    public final void f(int i, int i2) {
    }

    @Override // pef
    public final void h(long j, boolean z) {
    }

    @Override // my2
    public final void i0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // wff
    public final void onError(yff yffVar, Exception exc) {
    }

    @Override // my2
    public final void w1(Object obj, Object obj2) {
    }

    @Override // my2
    public final void y(oac oacVar, boolean z) {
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

    public ne(wu2 wu2Var, int i) {
        this.a = (byte) 21;
        ryh.h(wu2Var);
        this.c = wu2Var;
        this.b = i;
    }

    public ne(byte b) {
        this.a = b;
        switch (b) {
            case 15:
                this.c = new r88(8);
                break;
            case 19:
                this.c = new hcf();
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    public ne(int[] iArr, int i) {
        this.a = (byte) 18;
        this.b = i;
        cv5 cv5Var = cv5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            cv5Var = new cv5(copyOf, copyOf.length);
        }
        this.c = cv5Var;
    }

    public /* synthetic */ ne(byte b, boolean z) {
        this.a = b;
    }

    public ne(l1g l1gVar) {
        this.a = (byte) 20;
        this.c = l1gVar;
        this.b = 20;
    }

    @Override // my2
    public final void H1(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    public ne(Context context) {
        this.a = (byte) 0;
        int e = af.e(context, 0);
        this.c = new yd(new ContextThemeWrapper(context, af.e(context, e)));
        this.b = e;
    }

    @Override // wff
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // my2
    public final void p0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // my2
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

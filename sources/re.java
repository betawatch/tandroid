// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Message;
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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class re implements n13, k2d, d1d, od1, tm0, f7b {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public re(int i, byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.c = new long[i];
                return;
            case 10:
                if (i > 0) {
                    this.c = new Object[i];
                    return;
                } else {
                    wo6.j("The max pool size must be > 0");
                    throw null;
                }
            case 15:
                this.c = new CountDownLatch(1);
                this.b = i;
                return;
            default:
                this.c = ByteBuffer.allocate(i);
                this.b = 0;
                return;
        }
    }

    @Override // n13
    public final fi7 B() {
        return null;
    }

    @Override // od1
    public final void C(String str) {
        String c = m31.c(str);
        if (TextUtils.isEmpty(c)) {
            cn.g3(new hz6((byte) 16));
        } else {
            pq7.v1(this.b).d2().a(c, null, new k85((e) this.c, (byte) 1));
        }
    }

    @Override // n13
    public final boolean D() {
        return false;
    }

    @Override // n13
    public final boolean F() {
        return false;
    }

    @Override // n13
    public final boolean G(TLRPC.Document document) {
        return false;
    }

    @Override // n13
    public final String I(boolean z) {
        return null;
    }

    @Override // tm0
    public final dl6 J(a77 a77Var) {
        dl6 J = ((tm0) this.c).J(a77Var);
        if (J == null) {
            return null;
        }
        return e4.o(J, new j05(this, (byte) 3));
    }

    @Override // od1
    public final boolean L(String str, hd1 hd1Var) {
        return false;
    }

    @Override // n13
    public final boolean M() {
        return false;
    }

    @Override // n13
    public final g76 N(ViewGroup viewGroup) {
        g76 I = g76.I(viewGroup, null, new View(((va2) this.c).getContext()));
        final byte b = 0;
        I.s = (short) 0;
        I.t = false;
        String M0 = xo6.M0(2131745830, null);
        final int i = this.b;
        I.b(R.drawable.msg_replace, M0, new Runnable(this) { // from class: fa2
            public final /* synthetic */ re b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i2 = i;
                re reVar = this.b;
                switch (b2) {
                    case 0:
                        ((va2) reVar.c).r0(i2);
                        break;
                    default:
                        ((va2) reVar.c).w0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_delete, xo6.M0(2131751521, null), new Runnable(this) { // from class: fa2
            public final /* synthetic */ re b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i2 = i;
                re reVar = this.b;
                switch (b22) {
                    case 0:
                        ((va2) reVar.c).r0(i2);
                        break;
                    default:
                        ((va2) reVar.c).w0(i2, null);
                        break;
                }
            }
        }, true);
        return I;
    }

    @Override // n13
    public final boolean Q() {
        return false;
    }

    @Override // n13
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override // n13
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override // n13
    public final boolean Y() {
        return true;
    }

    @Override // tm0
    public final dl6 Z(byte[] bArr) {
        return e4.o(((tm0) this.c).Z(bArr), new j05(this, (byte) 3));
    }

    @Override // n13
    public final long a() {
        return 0L;
    }

    public final Object a0() {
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

    @Override // n13
    public final boolean b() {
        return false;
    }

    public final void b0(int i, int i2, int i3) {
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

    @Override // d1d
    public final void c(v0d v0dVar) {
        fx7 fx7Var = (fx7) this.c;
        fx7Var.e.execute(new ar7(fx7Var, v0dVar, (byte) 15));
    }

    public final void c0(long j) {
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

    @Override // n13
    public final boolean d() {
        return false;
    }

    public final void d0(long[] jArr) {
        int length = this.b + jArr.length;
        long[] jArr2 = (long[]) this.c;
        if (length > jArr2.length) {
            jArr2 = Arrays.copyOf(jArr2, Math.max(jArr2.length << 1, length));
            this.c = jArr2;
        }
        System.arraycopy(jArr, 0, jArr2, this.b, jArr.length);
        this.b = length;
    }

    @Override // n13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    public final int e0(int i, int i2) {
        int q0 = q0();
        if (q0 < 0 || q0 > i || ((q0 * i2) << 2) > ((aod) this.c).d - this.b) {
            throw aod.a();
        }
        return q0;
    }

    @Override // n13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // d1d
    public final void f0() {
        fx7 fx7Var = (fx7) this.c;
        int i = this.b;
        rj3 rj3Var = fx7Var.o;
        rj3Var.getClass();
        synchronized (rj3Var) {
            alf.q(ayc.l(rj3Var.f, i));
            boolean z = false;
            byte b = 1;
            alf.q(rj3Var.o != -1);
            ((qj3) rj3Var.f.get(i)).b = true;
            int i2 = 0;
            while (true) {
                if (i2 >= rj3Var.f.size()) {
                    z = true;
                    break;
                } else if (!((qj3) rj3Var.f.valueAt(i2)).b) {
                    break;
                } else {
                    i2++;
                }
            }
            rj3Var.g = z;
            if (((qj3) rj3Var.f.get(rj3Var.o)).a.isEmpty()) {
                if (i == rj3Var.o) {
                    rj3Var.d();
                }
                if (z) {
                    rj3Var.a.s();
                    return;
                }
            }
            if (i != rj3Var.o && ((qj3) rj3Var.f.get(i)).a.size() == 1) {
                rj3Var.e.f(new nj3(rj3Var, b), true);
            }
        }
    }

    public final ff g0() {
        ce ceVar = (ce) this.c;
        ContextThemeWrapper contextThemeWrapper = ceVar.a;
        ff ffVar = new ff(contextThemeWrapper, this.b);
        View view = ceVar.e;
        fe feVar = ffVar.f;
        if (view != null) {
            feVar.r = view;
        } else {
            CharSequence charSequence = ceVar.d;
            if (charSequence != null) {
                feVar.d = charSequence;
                TextView textView = feVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = ceVar.c;
            if (drawable != null) {
                feVar.n = drawable;
                ImageView imageView = feVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    feVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = ceVar.f;
        if (charSequence2 != null) {
            gm0 gm0Var = ceVar.g;
            feVar.getClass();
            Message obtainMessage = gm0Var != null ? feVar.z.obtainMessage(-2, gm0Var) : null;
            feVar.j = charSequence2;
            feVar.k = obtainMessage;
        }
        if (ceVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) ceVar.b.inflate(feVar.v, (ViewGroup) null);
            int i = ceVar.l ? feVar.w : feVar.x;
            ListAdapter listAdapter = ceVar.i;
            if (listAdapter == null) {
                listAdapter = new ee(contextThemeWrapper, i, android.R.id.text1, null);
            }
            feVar.s = listAdapter;
            feVar.t = ceVar.m;
            if (ceVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new be(ceVar, feVar));
            }
            if (ceVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            feVar.e = alertController$RecycleListView;
        }
        View view2 = ceVar.k;
        if (view2 != null) {
            feVar.f = view2;
            feVar.g = false;
        }
        ffVar.setCancelable(true);
        ffVar.setCanceledOnTouchOutside(true);
        ffVar.setOnCancelListener(null);
        ffVar.setOnDismissListener(null);
        rf7 rf7Var = ceVar.h;
        if (rf7Var != null) {
            ffVar.setOnKeyListener(rf7Var);
        }
        return ffVar;
    }

    @Override // n13
    public final boolean h() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final src h0(int i, kf9 kf9Var) {
        String str = (String) kf9Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new yn8(new yv7(str, kf9Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new yn8(new jz3());
            }
            if (i == 27) {
                if (r0(4)) {
                    return null;
                }
                return new yn8(new qq5(new yha(p0(kf9Var), (byte) 0), r0(1), r0(8)));
            }
            if (i == 36) {
                return new yn8(new sq5(new yha(p0(kf9Var), (byte) 0)));
            }
            if (i == 45) {
                return new yn8(new aw7());
            }
            if (i == 89) {
                return new yn8(new jz3((List) kf9Var.d));
            }
            if (i == 172) {
                return new yn8(new g4(str, kf9Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new rga(new xh8("application/vnd.dvb.ait", (byte) 0));
            }
            if (i != 138) {
                if (i == 139) {
                    return new yn8(new ty3(str, kf9Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (r0(2)) {
                            return null;
                        }
                        return new yn8(new pb(kf9Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new yn8(new nq5(new yha(p0(kf9Var), (byte) 1)));
                    case 17:
                        if (r0(2)) {
                            return null;
                        }
                        return new yn8(new vc6(str, kf9Var.a()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case j38.M1 /* 129 */:
                                return new yn8(new g4(str, kf9Var.a(), "video/mp2t", (byte) 0));
                            case j38.N1 /* 130 */:
                                if (!r0(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case j38.R1 /* 134 */:
                                        if (r0(16)) {
                                            return null;
                                        }
                                        return new rga(new xh8("application/x-scte35", (byte) 0));
                                    case j38.S1 /* 135 */:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new yn8(new ty3(str, kf9Var.a(), TLObject.FLAG_12));
        }
        return new yn8(new kq5(new yha(p0(kf9Var), (byte) 1), "video/mp2t"));
    }

    public final void i0(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    @Override // n13
    public final TLRPC.PollAnswer j() {
        return null;
    }

    public final float j0() {
        float intBitsToFloat = Float.intBitsToFloat(q0());
        if (Float.isNaN(intBitsToFloat) || Float.isInfinite(intBitsToFloat)) {
            return 0.0f;
        }
        return intBitsToFloat;
    }

    public final void k0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = j0();
        }
    }

    @Override // n13
    public final boolean l() {
        return true;
    }

    public final byte l0(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    public final int m0(Bitmap bitmap) {
        xyc xycVar = (xyc) this.c;
        if (xycVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            xycVar.f(bitmap);
        }
        return this.b;
    }

    @Override // n13
    public final boolean n() {
        return false;
    }

    public final long n0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        wo6.h(this.b, xyb.k(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override // n13
    public final boolean o(int i) {
        return false;
    }

    public final boolean o0(int i) {
        return (l0(i / 8) & (1 << (i % 8))) != 0;
    }

    @Override // k2d
    public final void onStateChanged(boolean z, int i) {
        cn.g3(new cv((Object) this, this.b, i, (byte) 10));
    }

    @Override // k2d
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final List p0(kf9 kf9Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (r0(32)) {
            return list2;
        }
        ye8 ye8Var = new ye8((byte[]) kf9Var.b);
        while (ye8Var.a() > 0) {
            int A = ye8Var.A();
            int A2 = ye8Var.b + ye8Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = ye8Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = ye8Var.y(3, StandardCharsets.UTF_8);
                    int A4 = ye8Var.A();
                    boolean z = (A4 & 128) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) ye8Var.A();
                    ye8Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = ip2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    hx4 hx4Var = new hx4();
                    hx4Var.s = zt7.n(str);
                    hx4Var.d = y;
                    hx4Var.S = i;
                    hx4Var.v = list;
                    arrayList.add(new ix4(hx4Var));
                }
                list2 = arrayList;
            }
            ye8Var.N(A2);
        }
        return list2;
    }

    public final int q0() {
        int i = this.b;
        int i2 = i + 4;
        aod aodVar = (aod) this.c;
        if (i2 > aodVar.d) {
            throw aod.a();
        }
        int i3 = aodVar.a.getInt(i);
        this.b += 4;
        return i3;
    }

    public final boolean r0(int i) {
        return (this.b & i) != 0;
    }

    @Override // n13
    public final boolean s() {
        return false;
    }

    public final void s0(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            i0(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final void t0(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            i0(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    public final String toString() {
        switch (this.a) {
            case 17:
                y06 y06Var = (y06) this.c;
                int i = y06Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    int b = y06Var.b(i2);
                    String str = ayc.a;
                    arrayList.add(new String(new byte[]{(byte) (b >> 24), (byte) (b >> 16), (byte) (b >> 8), (byte) b}, StandardCharsets.US_ASCII));
                }
                StringBuilder sb = new StringBuilder("UnsupportedBrands{major=");
                int i3 = this.b;
                String str2 = ayc.a;
                sb.append(new String(new byte[]{(byte) (i3 >> 24), (byte) (i3 >> 16), (byte) (i3 >> 8), (byte) i3}, StandardCharsets.US_ASCII));
                sb.append(", compatible=");
                sb.append(arrayList);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final int u0(int[] iArr, int i) {
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            if (o0(i2 + i4)) {
                i5 += i3;
            }
            i4++;
            i3 <<= 1;
        }
        iArr[0] = iArr[0] + i;
        return i5;
    }

    public final long v0(xg3 xg3Var) {
        ye8 ye8Var = (ye8) this.c;
        int i = 0;
        xg3Var.h(ye8Var.a, 0, 1, false);
        int i2 = ye8Var.a[0] & 255;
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
        xg3Var.h(ye8Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (ye8Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    @Override // od1
    public final String w0() {
        return null;
    }

    public final void x0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                w5c.h("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    @Override // n13
    public final boolean y() {
        return true;
    }

    public final byte[] y0(int i, int i2) {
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

    @Override // k2d
    public final void onRenderedFirstFrame() {
    }

    @Override // n13
    public final void R() {
    }

    @Override // n13
    public final void S() {
    }

    @Override // d1d
    public final void W() {
    }

    @Override // od1
    public final void onDismiss() {
    }

    @Override // n13
    public final void u() {
    }

    @Override // n13
    public final void v() {
    }

    @Override // n13
    public final void A(String str) {
    }

    @Override // n13
    public final void E(TLRPC.Document document) {
    }

    @Override // n13
    public final void H(TLRPC.Document document) {
    }

    @Override // n13
    public final void K(TLRPC.Document document) {
    }

    @Override // od1
    public final void K0(bw7 bw7Var) {
    }

    @Override // n13
    public final void O(xpa xpaVar) {
    }

    @Override // n13
    public final void V(String str) {
    }

    @Override // d1d
    public final void k(float f) {
    }

    @Override // k2d
    public final void onRenderedFirstFrame(pl plVar) {
    }

    @Override // k2d
    public final void onSeekFinished(pl plVar) {
    }

    @Override // k2d
    public final void onSeekStarted(pl plVar) {
    }

    @Override // k2d
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // n13
    public final void q(String str) {
    }

    @Override // n13
    public final void r(TLRPC.Document document) {
    }

    @Override // n13
    public final void t(TLRPC.Document document) {
    }

    @Override // n13
    public final void w(TLRPC.Document document) {
    }

    @Override // n13
    public final void P(Object obj, Object obj2) {
    }

    @Override // n13
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // d1d
    public final void g(int i, int i2) {
    }

    @Override // d1d
    public final void i(long j, boolean z) {
    }

    @Override // k2d
    public final void onError(m2d m2dVar, Exception exc) {
    }

    @Override // n13
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    public /* synthetic */ re(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ re(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public re(vx2 vx2Var, int i) {
        this.a = (byte) 20;
        zkf.h(vx2Var);
        this.c = vx2Var;
        this.b = i;
    }

    public re(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.c = new ye8(8);
                break;
            case 18:
                this.c = new xyc();
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    public re(int[] iArr, int i) {
        this.a = (byte) 17;
        this.b = i;
        y06 y06Var = y06.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            y06Var = new y06(copyOf, copyOf.length);
        }
        this.c = y06Var;
    }

    @Override // n13
    public final void m(CharSequence charSequence, String str, ww1 ww1Var) {
    }

    public /* synthetic */ re(byte b, boolean z) {
        this.a = b;
    }

    public re(aod aodVar) {
        this.a = (byte) 19;
        this.c = aodVar;
        this.b = 20;
    }

    public re(Context context) {
        this.a = (byte) 0;
        int e = ff.e(context, 0);
        this.c = new ce(new ContextThemeWrapper(context, ff.e(context, e)));
        this.b = e;
    }

    @Override // k2d
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // n13
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // n13
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

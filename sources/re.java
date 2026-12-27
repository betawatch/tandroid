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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class re implements e13, ake, tie, hd1, qm0, z5b {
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
                    no6.j("The max pool size must be > 0");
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

    @Override // hd1
    public final boolean C(String str, ad1 ad1Var) {
        return false;
    }

    @Override // e13
    public final hh7 D() {
        return null;
    }

    @Override // e13
    public final boolean E() {
        return false;
    }

    @Override // e13
    public final boolean G() {
        return false;
    }

    @Override // e13
    public final boolean H(TLRPC.Document document) {
        return false;
    }

    @Override // e13
    public final String J(boolean z) {
        return null;
    }

    @Override // e13
    public final boolean L() {
        return false;
    }

    @Override // qm0
    public final vk6 M(f67 f67Var) {
        vk6 M = ((qm0) this.c).M(f67Var);
        if (M == null) {
            return null;
        }
        return e4.o(M, new c05(this, (byte) 3));
    }

    @Override // e13
    public final w66 N(ViewGroup viewGroup) {
        w66 I = w66.I(viewGroup, null, new View(((na2) this.c).getContext()));
        final byte b = 0;
        I.s = (short) 0;
        I.t = false;
        String M0 = oo6.M0(2131745833, null);
        final int i = this.b;
        I.b(R.drawable.msg_replace, M0, new Runnable(this) { // from class: x92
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
                        ((na2) reVar.c).s0(i2);
                        break;
                    default:
                        ((na2) reVar.c).w0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_delete, oo6.M0(2131751521, null), new Runnable(this) { // from class: x92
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
                        ((na2) reVar.c).s0(i2);
                        break;
                    default:
                        ((na2) reVar.c).w0(i2, null);
                        break;
                }
            }
        }, true);
        return I;
    }

    @Override // e13
    public final boolean Q() {
        return false;
    }

    @Override // qm0
    public final vk6 S(byte[] bArr) {
        return e4.o(((qm0) this.c).S(bArr), new c05(this, (byte) 3));
    }

    @Override // e13
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override // hd1
    public final String X() {
        return null;
    }

    @Override // e13
    public final Boolean Y(TLRPC.Document document) {
        return null;
    }

    @Override // e13
    public final boolean Z() {
        return true;
    }

    @Override // e13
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

    @Override // e13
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

    @Override // tie
    public final void c(lie lieVar) {
        nw7 nw7Var = (nw7) this.c;
        nw7Var.e.execute(new qq7(nw7Var, lieVar, (byte) 14));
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

    @Override // e13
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

    @Override // e13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    public final int e0(int i, int i2) {
        int r0 = r0();
        if (r0 < 0 || r0 > i || ((r0 * i2) << 2) > ((r5f) this.c).d - this.b) {
            throw r5f.a();
        }
        return r0;
    }

    @Override // e13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    public final ef f0() {
        ce ceVar = (ce) this.c;
        ContextThemeWrapper contextThemeWrapper = ceVar.a;
        ef efVar = new ef(contextThemeWrapper, this.b);
        View view = ceVar.e;
        fe feVar = efVar.f;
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
            dm0 dm0Var = ceVar.g;
            feVar.getClass();
            Message obtainMessage = dm0Var != null ? feVar.z.obtainMessage(-2, dm0Var) : null;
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
        efVar.setCancelable(true);
        efVar.setCanceledOnTouchOutside(true);
        efVar.setOnCancelListener(null);
        efVar.setOnDismissListener(null);
        ue7 ue7Var = ceVar.h;
        if (ue7Var != null) {
            efVar.setOnKeyListener(ue7Var);
        }
        return efVar;
    }

    @Override // e13
    public final boolean g() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k9e g0(int i, he9 he9Var) {
        String str = (String) he9Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new um8(new gv7(str, he9Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new um8(new cz3());
            }
            if (i == 27) {
                if (s0(4)) {
                    return null;
                }
                return new um8(new fq5(new rga(p0(he9Var), (byte) 0), s0(1), s0(8)));
            }
            if (i == 36) {
                return new um8(new hq5(new rga(p0(he9Var), (byte) 0)));
            }
            if (i == 45) {
                return new um8(new iv7());
            }
            if (i == 89) {
                return new um8(new cz3((List) he9Var.d));
            }
            if (i == 172) {
                return new um8(new g4(str, he9Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new lfa(new sg8("application/vnd.dvb.ait", (byte) 0));
            }
            if (i != 138) {
                if (i == 139) {
                    return new um8(new my3(str, he9Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (s0(2)) {
                            return null;
                        }
                        return new um8(new pb(he9Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new um8(new cq5(new rga(p0(he9Var), (byte) 1)));
                    case 17:
                        if (s0(2)) {
                            return null;
                        }
                        return new um8(new lc6(str, he9Var.a()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case q28.M1 /* 129 */:
                                return new um8(new g4(str, he9Var.a(), "video/mp2t", (byte) 0));
                            case q28.N1 /* 130 */:
                                if (!s0(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case q28.R1 /* 134 */:
                                        if (s0(16)) {
                                            return null;
                                        }
                                        return new lfa(new sg8("application/x-scte35", (byte) 0));
                                    case q28.S1 /* 135 */:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new um8(new my3(str, he9Var.a(), TLObject.FLAG_12));
        }
        return new um8(new zp5(new rga(p0(he9Var), (byte) 1), "video/mp2t"));
    }

    @Override // e13
    public final TLRPC.PollAnswer h() {
        return null;
    }

    public final void h0(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    public final float i0() {
        float intBitsToFloat = Float.intBitsToFloat(r0());
        if (Float.isNaN(intBitsToFloat) || Float.isInfinite(intBitsToFloat)) {
            return 0.0f;
        }
        return intBitsToFloat;
    }

    @Override // e13
    public final boolean k() {
        return true;
    }

    public final void k0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = i0();
        }
    }

    public final byte l0(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    @Override // e13
    public final boolean m() {
        return false;
    }

    public final int m0(Bitmap bitmap) {
        rge rgeVar = (rge) this.c;
        if (rgeVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            rgeVar.f(bitmap);
        }
        return this.b;
    }

    @Override // e13
    public final boolean n(int i) {
        return false;
    }

    public final long n0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        no6.h(this.b, uwb.l(i, "Invalid index ", ", size is "));
        return 0L;
    }

    public final boolean o0(int i) {
        return (l0(i / 8) & (1 << (i % 8))) != 0;
    }

    @Override // ake
    public final void onStateChanged(boolean z, int i) {
        an.h3(new av((Object) this, this.b, i, (byte) 9));
    }

    @Override // ake
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final List p0(he9 he9Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (s0(32)) {
            return list2;
        }
        td8 td8Var = new td8((byte[]) he9Var.b);
        while (td8Var.a() > 0) {
            int A = td8Var.A();
            int A2 = td8Var.b + td8Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = td8Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = td8Var.y(3, StandardCharsets.UTF_8);
                    int A4 = td8Var.A();
                    boolean z = (A4 & 128) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) td8Var.A();
                    td8Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = zo2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    ax4 ax4Var = new ax4();
                    ax4Var.s = ht7.n(str);
                    ax4Var.d = y;
                    ax4Var.S = i;
                    ax4Var.v = list;
                    arrayList.add(new bx4(ax4Var));
                }
                list2 = arrayList;
            }
            td8Var.N(A2);
        }
        return list2;
    }

    @Override // tie
    public final void q0() {
        nw7 nw7Var = (nw7) this.c;
        int i = this.b;
        hj3 hj3Var = nw7Var.o;
        hj3Var.getClass();
        synchronized (hj3Var) {
            v2h.q(ufe.l(hj3Var.f, i));
            boolean z = false;
            byte b = 1;
            v2h.q(hj3Var.o != -1);
            ((gj3) hj3Var.f.get(i)).b = true;
            int i2 = 0;
            while (true) {
                if (i2 >= hj3Var.f.size()) {
                    z = true;
                    break;
                } else if (!((gj3) hj3Var.f.valueAt(i2)).b) {
                    break;
                } else {
                    i2++;
                }
            }
            hj3Var.g = z;
            if (((gj3) hj3Var.f.get(hj3Var.o)).a.isEmpty()) {
                if (i == hj3Var.o) {
                    hj3Var.d();
                }
                if (z) {
                    hj3Var.a.B();
                    return;
                }
            }
            if (i != hj3Var.o && ((gj3) hj3Var.f.get(i)).a.size() == 1) {
                hj3Var.e.f(new dj3(hj3Var, b), true);
            }
        }
    }

    public final int r0() {
        int i = this.b;
        int i2 = i + 4;
        r5f r5fVar = (r5f) this.c;
        if (i2 > r5fVar.d) {
            throw r5f.a();
        }
        int i3 = r5fVar.a.getInt(i);
        this.b += 4;
        return i3;
    }

    @Override // e13
    public final boolean s() {
        return false;
    }

    public final boolean s0(int i) {
        return (this.b & i) != 0;
    }

    @Override // hd1
    public final void t(String str) {
        String c = f31.c(str);
        if (TextUtils.isEmpty(c)) {
            an.h3(new i07((byte) 15));
        } else {
            wp7.w1(this.b).e2().a(c, null, new e85((e) this.c, (byte) 1));
        }
    }

    public final void t0(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            h0(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final String toString() {
        switch (this.a) {
            case 18:
                o06 o06Var = (o06) this.c;
                int i = o06Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    int b = o06Var.b(i2);
                    String str = ufe.a;
                    arrayList.add(new String(new byte[]{(byte) (b >> 24), (byte) (b >> 16), (byte) (b >> 8), (byte) b}, StandardCharsets.US_ASCII));
                }
                StringBuilder sb = new StringBuilder("UnsupportedBrands{major=");
                int i3 = this.b;
                String str2 = ufe.a;
                sb.append(new String(new byte[]{(byte) (i3 >> 24), (byte) (i3 >> 16), (byte) (i3 >> 8), (byte) i3}, StandardCharsets.US_ASCII));
                sb.append(", compatible=");
                sb.append(arrayList);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final void u0(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            h0(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    public final int v0(int[] iArr, int i) {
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

    public final long w0(og3 og3Var) {
        td8 td8Var = (td8) this.c;
        int i = 0;
        og3Var.e(td8Var.a, 0, 1, false);
        int i2 = td8Var.a[0] & 255;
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
        og3Var.e(td8Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (td8Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void x0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                ujd.b("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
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

    @Override // e13
    public final boolean z() {
        return true;
    }

    @Override // ake
    public final void onRenderedFirstFrame() {
    }

    @Override // e13
    public final void R() {
    }

    @Override // e13
    public final void T() {
    }

    @Override // tie
    public final void j0() {
    }

    @Override // hd1
    public final void onDismiss() {
    }

    @Override // e13
    public final void v() {
    }

    @Override // e13
    public final void w() {
    }

    @Override // e13
    public final void B(String str) {
    }

    @Override // hd1
    public final void B0(jv7 jv7Var) {
    }

    @Override // e13
    public final void F(TLRPC.Document document) {
    }

    @Override // e13
    public final void I(TLRPC.Document document) {
    }

    @Override // e13
    public final void K(TLRPC.Document document) {
    }

    @Override // e13
    public final void O(qoa qoaVar) {
    }

    @Override // e13
    public final void W(String str) {
    }

    @Override // tie
    public final void l(float f) {
    }

    @Override // ake
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override // ake
    public final void onSeekFinished(nl nlVar) {
    }

    @Override // ake
    public final void onSeekStarted(nl nlVar) {
    }

    @Override // ake
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // e13
    public final void p(String str) {
    }

    @Override // e13
    public final void r(TLRPC.Document document) {
    }

    @Override // e13
    public final void u(TLRPC.Document document) {
    }

    @Override // e13
    public final void x(TLRPC.Document document) {
    }

    @Override // e13
    public final void P(Object obj, Object obj2) {
    }

    @Override // e13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // tie
    public final void i(int i, int i2) {
    }

    @Override // tie
    public final void j(long j, boolean z) {
    }

    @Override // ake
    public final void onError(cke ckeVar, Exception exc) {
    }

    @Override // e13
    public final void y(TLRPC.StickerSet stickerSet, String str) {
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

    public re(mx2 mx2Var, int i) {
        this.a = (byte) 21;
        t2h.h(mx2Var);
        this.c = mx2Var;
        this.b = i;
    }

    public re(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.c = new td8(8);
                break;
            case 19:
                this.c = new rge();
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    public re(int[] iArr, int i) {
        this.a = (byte) 18;
        this.b = i;
        o06 o06Var = o06.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            o06Var = new o06(copyOf, copyOf.length);
        }
        this.c = o06Var;
    }

    public /* synthetic */ re(byte b, boolean z) {
        this.a = b;
    }

    public re(r5f r5fVar) {
        this.a = (byte) 20;
        this.c = r5fVar;
        this.b = 20;
    }

    @Override // e13
    public final void q(CharSequence charSequence, String str, ow1 ow1Var) {
    }

    public re(Context context) {
        this.a = (byte) 0;
        int e = ef.e(context, 0);
        this.c = new ce(new ContextThemeWrapper(context, ef.e(context, e)));
        this.b = e;
    }

    @Override // ake
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // e13
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // e13
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

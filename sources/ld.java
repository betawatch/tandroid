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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ld implements my2, klc, kb1, vk0, nta {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public ld(int i, byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.c = new long[i];
                return;
            case 11:
                if (i > 0) {
                    this.c = new Object[i];
                    return;
                } else {
                    of6.i("The max pool size must be > 0");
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

    @Override // my2
    public final boolean A() {
        return false;
    }

    @Override // my2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final String D(boolean z) {
        return null;
    }

    @Override // vk0
    public final vb6 F(kx6 kx6Var) {
        vb6 F = ((vk0) this.c).F(kx6Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new vt4(this, (byte) 3));
    }

    @Override // my2
    public final boolean H() {
        return false;
    }

    @Override // kb1
    public final boolean I(String str, db1 db1Var) {
        return false;
    }

    @Override // my2
    public final cy5 J(ViewGroup viewGroup) {
        cy5 I = cy5.I(viewGroup, null, new View(((o82) this.c).getContext()));
        final byte b = 0;
        I.s = (short) 0;
        I.t = false;
        String M0 = pf6.M0(2131745985, null);
        final int i = this.b;
        I.b(R.drawable.msg_replace, M0, new Runnable(this) { // from class: z72
            public final /* synthetic */ ld b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i2 = i;
                ld ldVar = this.b;
                switch (b2) {
                    case 0:
                        ((o82) ldVar.c).r0(i2);
                        break;
                    default:
                        ((o82) ldVar.c).v0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_delete, pf6.M0(2131751555, null), new Runnable(this) { // from class: z72
            public final /* synthetic */ ld b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i2 = i;
                ld ldVar = this.b;
                switch (b22) {
                    case 0:
                        ((o82) ldVar.c).r0(i2);
                        break;
                    default:
                        ((o82) ldVar.c).v0(i2, null);
                        break;
                }
            }
        }, true);
        return I;
    }

    @Override // my2
    public final boolean M() {
        return false;
    }

    @Override // vk0
    public final vb6 O(byte[] bArr) {
        return e4.o(((vk0) this.c).O(bArr), new vt4(this, (byte) 3));
    }

    @Override // my2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // my2
    public final boolean U() {
        return true;
    }

    @Override // kb1
    public final String V() {
        return null;
    }

    public final Object W() {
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

    public final void X(int i, int i2, int i3) {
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

    public final void Y(long j) {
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

    public final void Z(long[] jArr) {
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
    public final long a() {
        return 0L;
    }

    public final int a0(int i, int i2) {
        int l0 = l0();
        if (l0 < 0 || l0 > i || ((l0 * i2) << 2) > ((p6d) this.c).d - this.b) {
            throw p6d.a();
        }
        return l0;
    }

    @Override // my2
    public final boolean b() {
        return false;
    }

    public final qd b0() {
        xc xcVar = (xc) this.c;
        ContextThemeWrapper contextThemeWrapper = xcVar.a;
        qd qdVar = new qd(contextThemeWrapper, this.b);
        View view = xcVar.e;
        ad adVar = qdVar.f;
        if (view != null) {
            adVar.r = view;
        } else {
            CharSequence charSequence = xcVar.d;
            if (charSequence != null) {
                adVar.d = charSequence;
                TextView textView = adVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = xcVar.c;
            if (drawable != null) {
                adVar.n = drawable;
                ImageView imageView = adVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    adVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = xcVar.f;
        if (charSequence2 != null) {
            jk0 jk0Var = xcVar.g;
            adVar.getClass();
            Message obtainMessage = jk0Var != null ? adVar.z.obtainMessage(-2, jk0Var) : null;
            adVar.j = charSequence2;
            adVar.k = obtainMessage;
        }
        if (xcVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) xcVar.b.inflate(adVar.v, (ViewGroup) null);
            int i = xcVar.l ? adVar.w : adVar.x;
            ListAdapter listAdapter = xcVar.i;
            if (listAdapter == null) {
                listAdapter = new zc(contextThemeWrapper, i, android.R.id.text1, null);
            }
            adVar.s = listAdapter;
            adVar.t = xcVar.m;
            if (xcVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new wc(xcVar, adVar));
            }
            if (xcVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            adVar.e = alertController$RecycleListView;
        }
        View view2 = xcVar.k;
        if (view2 != null) {
            adVar.f = view2;
            adVar.g = false;
        }
        qdVar.setCancelable(true);
        qdVar.setCanceledOnTouchOutside(true);
        qdVar.setOnCancelListener(null);
        qdVar.setOnDismissListener(null);
        e67 e67Var = xcVar.h;
        if (e67Var != null) {
            qdVar.setOnKeyListener(e67Var);
        }
        return qdVar;
    }

    @Override // my2
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kcc c0(int i, d39 d39Var) {
        String str = (String) d39Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new dc8(new em7(str, d39Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new dc8(new pu3());
            }
            if (i == 27) {
                if (m0(4)) {
                    return null;
                }
                return new dc8(new zh5(new z4a(k0(d39Var), (byte) 0), m0(1), m0(8)));
            }
            if (i == 36) {
                return new dc8(new bi5(new z4a(k0(d39Var), (byte) 0)));
            }
            if (i == 45) {
                return new dc8(new gm7());
            }
            if (i == 89) {
                return new dc8(new pu3((List) d39Var.d));
            }
            if (i == 172) {
                return new dc8(new g4(str, d39Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new x3a(new no3("application/vnd.dvb.ait", (byte) 24));
            }
            if (i != 138) {
                if (i == 139) {
                    return new dc8(new zt3(str, d39Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (m0(2)) {
                            return null;
                        }
                        return new dc8(new mb(d39Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new dc8(new wh5(new z4a(k0(d39Var), (byte) 1)));
                    case 17:
                        if (m0(2)) {
                            return null;
                        }
                        return new dc8(new o36(str, d39Var.a()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case es7.M1 /* 129 */:
                                return new dc8(new g4(str, d39Var.a(), "video/mp2t", (byte) 0));
                            case es7.N1 /* 130 */:
                                if (!m0(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case 134:
                                        if (m0(16)) {
                                            return null;
                                        }
                                        return new x3a(new no3("application/x-scte35", (byte) 24));
                                    case 135:
                                        break;
                                    case es7.R1 /* 136 */:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new dc8(new zt3(str, d39Var.a(), TLObject.FLAG_12));
        }
        return new dc8(new th5(new z4a(k0(d39Var), (byte) 1), "video/mp2t"));
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    public final void d0(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    @Override // my2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    public final float e0() {
        float intBitsToFloat = Float.intBitsToFloat(l0());
        if (Float.isNaN(intBitsToFloat) || Float.isInfinite(intBitsToFloat)) {
            return 0.0f;
        }
        return intBitsToFloat;
    }

    @Override // my2
    public final boolean f() {
        return false;
    }

    public final void f0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = e0();
        }
    }

    @Override // my2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    public final byte g0(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    @Override // my2
    public final boolean h() {
        return true;
    }

    public final int h0(Bitmap bitmap) {
        djc djcVar = (djc) this.c;
        if (djcVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            djcVar.f(bitmap);
        }
        return this.b;
    }

    @Override // my2
    public final boolean i() {
        return false;
    }

    public final long i0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        of6.g(this.b, dn9.m(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override // my2
    public final boolean j(int i) {
        return false;
    }

    public final boolean j0(int i) {
        return (g0(i / 8) & (1 << (i % 8))) != 0;
    }

    public final List k0(d39 d39Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (m0(32)) {
            return list2;
        }
        d38 d38Var = new d38(d39Var.b);
        while (d38Var.a() > 0) {
            int A = d38Var.A();
            int A2 = d38Var.b + d38Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = d38Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = d38Var.y(3, StandardCharsets.UTF_8);
                    int A4 = d38Var.A();
                    boolean z = (A4 & 128) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) d38Var.A();
                    d38Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = im2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    cr4 cr4Var = new cr4();
                    cr4Var.s = jk7.n(str);
                    cr4Var.d = y;
                    cr4Var.S = i;
                    cr4Var.v = list;
                    arrayList.add(new dr4(cr4Var));
                }
                list2 = arrayList;
            }
            d38Var.N(A2);
        }
        return list2;
    }

    public final int l0() {
        int i = this.b;
        int i2 = i + 4;
        p6d p6dVar = (p6d) this.c;
        if (i2 > p6dVar.d) {
            throw p6d.a();
        }
        int i3 = p6dVar.a.getInt(i);
        this.b += 4;
        return i3;
    }

    public final boolean m0(int i) {
        return (this.b & i) != 0;
    }

    @Override // my2
    public final boolean n() {
        return false;
    }

    public final void n0(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            d0(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final void o0(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            d0(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    @Override // klc
    public final void onStateChanged(boolean z, int i) {
        ol.d3(new nt((Object) this, this.b, i, (byte) 10));
    }

    @Override // klc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final int p0(int[] iArr, int i) {
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            if (j0(i2 + i4)) {
                i5 += i3;
            }
            i4++;
            i3 <<= 1;
        }
        iArr[0] = iArr[0] + i;
        return i5;
    }

    public final long q0(bd3 bd3Var) {
        d38 d38Var = (d38) this.c;
        int i = 0;
        bd3Var.d(d38Var.a, 0, 1, false);
        int i2 = d38Var.a[0] & 255;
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
        bd3Var.d(d38Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (d38Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void r0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                knb.g("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    public final byte[] s0(int i, int i2) {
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

    @Override // my2
    public final boolean t() {
        return true;
    }

    public final String toString() {
        switch (this.a) {
            case 19:
                fs5 fs5Var = (fs5) this.c;
                int i = fs5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(hic.f0(fs5Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + hic.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override // kb1
    public final void w(String str) {
        String c = k11.c(str);
        if (TextUtils.isEmpty(c)) {
            ol.d3(new rk6((byte) 17));
        } else {
            zg7.s1(this.b).a2().a(c, null, new p05((e) this.c, (byte) 1));
        }
    }

    @Override // my2
    public final t87 x() {
        return null;
    }

    @Override // my2
    public final boolean y() {
        return false;
    }

    @Override // klc
    public final void onRenderedFirstFrame() {
    }

    @Override // my2
    public final void N() {
    }

    @Override // my2
    public final void P() {
    }

    @Override // kb1
    public final void onDismiss() {
    }

    @Override // my2
    public final void p() {
    }

    @Override // my2
    public final void q() {
    }

    @Override // my2
    public final void C(TLRPC.Document document) {
    }

    @Override // my2
    public final void G(TLRPC.Document document) {
    }

    @Override // my2
    public final void K(wca wcaVar) {
    }

    @Override // my2
    public final void S(String str) {
    }

    @Override // my2
    public final void l(String str) {
    }

    @Override // my2
    public final void m(TLRPC.Document document) {
    }

    @Override // my2
    public final void o(TLRPC.Document document) {
    }

    @Override // klc
    public final void onRenderedFirstFrame(bk bkVar) {
    }

    @Override // klc
    public final void onSeekFinished(bk bkVar) {
    }

    @Override // klc
    public final void onSeekStarted(bk bkVar) {
    }

    @Override // klc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // my2
    public final void r(TLRPC.Document document) {
    }

    @Override // my2
    public final void v(String str) {
    }

    @Override // kb1
    public final void v0(hm7 hm7Var) {
    }

    @Override // my2
    public final void z(TLRPC.Document document) {
    }

    @Override // my2
    public final void L(Object obj, Object obj2) {
    }

    @Override // my2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // klc
    public final void onError(mlc mlcVar, Exception exc) {
    }

    @Override // my2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    public /* synthetic */ ld(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ ld(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public ld(ru2 ru2Var, int i) {
        this.a = (byte) 22;
        v2f.h(ru2Var);
        this.c = ru2Var;
        this.b = i;
    }

    public ld(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.c = new vq3[2];
                break;
            case 15:
                this.c = new d38(8);
                break;
            case 20:
                this.c = new djc();
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    public ld(int[] iArr, int i) {
        this.a = (byte) 19;
        this.b = i;
        fs5 fs5Var = fs5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            fs5Var = new fs5(copyOf, copyOf.length);
        }
        this.c = fs5Var;
    }

    @Override // my2
    public final void E(CharSequence charSequence, String str, ty1 ty1Var) {
    }

    public /* synthetic */ ld(byte b, boolean z) {
        this.a = b;
    }

    public ld(p6d p6dVar) {
        this.a = (byte) 21;
        this.c = p6dVar;
        this.b = 20;
    }

    public ld(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.c = context;
                this.b = -1;
                break;
            default:
                int e = qd.e(context, 0);
                this.c = new xc(new ContextThemeWrapper(context, qd.e(context, e)));
                this.b = e;
                break;
        }
    }

    @Override // klc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // my2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // my2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

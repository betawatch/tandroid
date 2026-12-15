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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qd implements gz2, rpc, yb1, il0, kxa {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public qd(int i, byte b) {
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
                    gi6.j("The max pool size must be > 0");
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

    @Override // gz2
    public final boolean A() {
        return false;
    }

    @Override // gz2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final String D(boolean z) {
        return null;
    }

    @Override // gz2
    public final boolean F() {
        return false;
    }

    @Override // gz2
    public final s06 G(ViewGroup viewGroup) {
        s06 I = s06.I(viewGroup, null, new View(((v82) this.c).getContext()));
        final byte b = 0;
        I.s = (short) 0;
        I.t = false;
        String M0 = hi6.M0(2131745911, null);
        final int i = this.b;
        I.b(R.drawable.msg_replace, M0, new Runnable(this) { // from class: f82
            public final /* synthetic */ qd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i2 = i;
                qd qdVar = this.b;
                switch (b2) {
                    case 0:
                        ((v82) qdVar.c).s0(i2);
                        break;
                    default:
                        ((v82) qdVar.c).w0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_delete, hi6.M0(2131751557, null), new Runnable(this) { // from class: f82
            public final /* synthetic */ qd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i2 = i;
                qd qdVar = this.b;
                switch (b22) {
                    case 0:
                        ((v82) qdVar.c).s0(i2);
                        break;
                    default:
                        ((v82) qdVar.c).w0(i2, null);
                        break;
                }
            }
        }, true);
        return I;
    }

    @Override // il0
    public final ne6 H(sz6 sz6Var) {
        ne6 H = ((il0) this.c).H(sz6Var);
        if (H == null) {
            return null;
        }
        return e4.o(H, new bv4(this, (byte) 3));
    }

    @Override // yb1
    public final void I(String str) {
        String c = v11.c(str);
        if (TextUtils.isEmpty(c)) {
            bm.f3(new kn6((byte) 17));
        } else {
            lj7.s1(this.b).a2().a(c, null, new x25((e) this.c, (byte) 1));
        }
    }

    @Override // gz2
    public final boolean L() {
        return false;
    }

    @Override // il0
    public final ne6 N(byte[] bArr) {
        return e4.o(((il0) this.c).N(bArr), new bv4(this, (byte) 3));
    }

    @Override // gz2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final Boolean S(TLRPC.Document document) {
        return null;
    }

    @Override // gz2
    public final boolean T() {
        return true;
    }

    public final Object U() {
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

    public final void V(int i, int i2, int i3) {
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

    public final void W(long j) {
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

    public final void X(long[] jArr) {
        int length = this.b + jArr.length;
        long[] jArr2 = (long[]) this.c;
        if (length > jArr2.length) {
            jArr2 = Arrays.copyOf(jArr2, Math.max(jArr2.length << 1, length));
            this.c = jArr2;
        }
        System.arraycopy(jArr, 0, jArr2, this.b, jArr.length);
        this.b = length;
    }

    public final int Y(int i, int i2) {
        int k0 = k0();
        if (k0 < 0 || k0 > i || ((k0 * i2) << 2) > ((bbd) this.c).d - this.b) {
            throw bbd.a();
        }
        return k0;
    }

    public final ee Z() {
        bd bdVar = (bd) this.c;
        ContextThemeWrapper contextThemeWrapper = bdVar.a;
        ee eeVar = new ee(contextThemeWrapper, this.b);
        View view = bdVar.e;
        ed edVar = eeVar.f;
        if (view != null) {
            edVar.r = view;
        } else {
            CharSequence charSequence = bdVar.d;
            if (charSequence != null) {
                edVar.d = charSequence;
                TextView textView = edVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = bdVar.c;
            if (drawable != null) {
                edVar.n = drawable;
                ImageView imageView = edVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    edVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = bdVar.f;
        if (charSequence2 != null) {
            vk0 vk0Var = bdVar.g;
            edVar.getClass();
            Message obtainMessage = vk0Var != null ? edVar.z.obtainMessage(-2, vk0Var) : null;
            edVar.j = charSequence2;
            edVar.k = obtainMessage;
        }
        if (bdVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) bdVar.b.inflate(edVar.v, (ViewGroup) null);
            int i = bdVar.l ? edVar.w : edVar.x;
            ListAdapter listAdapter = bdVar.i;
            if (listAdapter == null) {
                listAdapter = new dd(contextThemeWrapper, i, android.R.id.text1, null);
            }
            edVar.s = listAdapter;
            edVar.t = bdVar.m;
            if (bdVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new ad(bdVar, edVar));
            }
            if (bdVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            edVar.e = alertController$RecycleListView;
        }
        View view2 = bdVar.k;
        if (view2 != null) {
            edVar.f = view2;
            edVar.g = false;
        }
        eeVar.setCancelable(true);
        eeVar.setCanceledOnTouchOutside(true);
        eeVar.setOnCancelListener(null);
        eeVar.setOnDismissListener(null);
        l87 l87Var = bdVar.h;
        if (l87Var != null) {
            eeVar.setOnKeyListener(l87Var);
        }
        return eeVar;
    }

    @Override // gz2
    public final long a() {
        return 0L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ugc a0(int i, x69 x69Var) {
        String str = (String) x69Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new tf8(new oo7(str, x69Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new tf8(new nv3());
            }
            if (i == 27) {
                if (l0(4)) {
                    return null;
                }
                return new tf8(new ok5(new m8a(j0(x69Var), (byte) 0), l0(1), l0(8)));
            }
            if (i == 36) {
                return new tf8(new qk5(new m8a(j0(x69Var), (byte) 0)));
            }
            if (i == 45) {
                return new tf8(new qo7());
            }
            if (i == 89) {
                return new tf8(new nv3((List) x69Var.d));
            }
            if (i == 172) {
                return new tf8(new g4(str, x69Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new i7a(new lp3("application/vnd.dvb.ait", (byte) 25));
            }
            if (i != 138) {
                if (i == 139) {
                    return new tf8(new xu3(str, x69Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (l0(2)) {
                            return null;
                        }
                        return new tf8(new pb(x69Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new tf8(new lk5(new m8a(j0(x69Var), (byte) 1)));
                    case 17:
                        if (l0(2)) {
                            return null;
                        }
                        return new tf8(new e66(str, x69Var.a()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case rv7.M1 /* 129 */:
                                return new tf8(new g4(str, x69Var.a(), "video/mp2t", (byte) 0));
                            case rv7.N1 /* 130 */:
                                if (!l0(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case rv7.R1 /* 134 */:
                                        if (l0(16)) {
                                            return null;
                                        }
                                        return new i7a(new lp3("application/x-scte35", (byte) 25));
                                    case rv7.S1 /* 135 */:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new tf8(new xu3(str, x69Var.a(), TLObject.FLAG_12));
        }
        return new tf8(new ik5(new m8a(j0(x69Var), (byte) 1), "video/mp2t"));
    }

    @Override // gz2
    public final boolean b() {
        return false;
    }

    public final void b0(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    @Override // gz2
    public final boolean c() {
        return false;
    }

    public final float c0() {
        float intBitsToFloat = Float.intBitsToFloat(k0());
        if (Float.isNaN(intBitsToFloat) || Float.isInfinite(intBitsToFloat)) {
            return 0.0f;
        }
        return intBitsToFloat;
    }

    @Override // yb1
    public final String c1() {
        return null;
    }

    @Override // gz2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    public final void d0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = c0();
        }
    }

    @Override // gz2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    public final byte e0(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    @Override // gz2
    public final boolean f() {
        return false;
    }

    public final int f0(Bitmap bitmap) {
        knc kncVar = (knc) this.c;
        if (kncVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            kncVar.f(bitmap);
        }
        return this.b;
    }

    @Override // gz2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    public final long g0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        gi6.h(this.b, ps9.l(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override // gz2
    public final boolean h() {
        return true;
    }

    @Override // yb1
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    public final boolean i0(int i) {
        return (e0(i / 8) & (1 << (i % 8))) != 0;
    }

    @Override // gz2
    public final boolean j() {
        return false;
    }

    public final List j0(x69 x69Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (l0(32)) {
            return list2;
        }
        s68 s68Var = new s68(x69Var.b);
        while (s68Var.a() > 0) {
            int A = s68Var.A();
            int A2 = s68Var.b + s68Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = s68Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = s68Var.y(3, StandardCharsets.UTF_8);
                    int A4 = s68Var.A();
                    boolean z = (A4 & 128) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) s68Var.A();
                    s68Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = dn2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    gs4 gs4Var = new gs4();
                    gs4Var.s = tm7.n(str);
                    gs4Var.d = y;
                    gs4Var.S = i;
                    gs4Var.v = list;
                    arrayList.add(new hs4(gs4Var));
                }
                list2 = arrayList;
            }
            s68Var.N(A2);
        }
        return list2;
    }

    @Override // gz2
    public final boolean k(int i) {
        return false;
    }

    public final int k0() {
        int i = this.b;
        int i2 = i + 4;
        bbd bbdVar = (bbd) this.c;
        if (i2 > bbdVar.d) {
            throw bbd.a();
        }
        int i3 = bbdVar.a.getInt(i);
        this.b += 4;
        return i3;
    }

    public final boolean l0(int i) {
        return (this.b & i) != 0;
    }

    public final void m0(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            b0(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final void n0(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            b0(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    @Override // gz2
    public final boolean o() {
        return false;
    }

    public final int o0(int[] iArr, int i) {
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            if (i0(i2 + i4)) {
                i5 += i3;
            }
            i4++;
            i3 <<= 1;
        }
        iArr[0] = iArr[0] + i;
        return i5;
    }

    @Override // rpc
    public final void onStateChanged(boolean z, int i) {
        bm.f3(new au((Object) this, this.b, i, (byte) 10));
    }

    @Override // rpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final long p0(yd3 yd3Var) {
        s68 s68Var = (s68) this.c;
        int i = 0;
        yd3Var.f(s68Var.a, 0, 1, false);
        int i2 = s68Var.a[0] & 255;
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
        yd3Var.f(s68Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (s68Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void q0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                prb.b("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    public final byte[] r0(int i, int i2) {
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

    public final String toString() {
        switch (this.a) {
            case 19:
                uu5 uu5Var = (uu5) this.c;
                int i = uu5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(nmc.f0(uu5Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + nmc.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override // gz2
    public final boolean u() {
        return true;
    }

    @Override // gz2
    public final ab7 x() {
        return null;
    }

    @Override // gz2
    public final boolean y() {
        return false;
    }

    @Override // rpc
    public final void onRenderedFirstFrame() {
    }

    @Override // gz2
    public final void M() {
    }

    @Override // gz2
    public final void O() {
    }

    @Override // yb1
    public final void onDismiss() {
    }

    @Override // gz2
    public final void q() {
    }

    @Override // gz2
    public final void r() {
    }

    @Override // gz2
    public final void C(TLRPC.Document document) {
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
    }

    @Override // gz2
    public final void J(jga jgaVar) {
    }

    @Override // yb1
    public final void P1(ro7 ro7Var) {
    }

    @Override // gz2
    public final void R(String str) {
    }

    @Override // gz2
    public final void m(String str) {
    }

    @Override // gz2
    public final void n(TLRPC.Document document) {
    }

    @Override // rpc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // rpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // rpc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // rpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // gz2
    public final void p(TLRPC.Document document) {
    }

    @Override // gz2
    public final void s(TLRPC.Document document) {
    }

    @Override // gz2
    public final void w(String str) {
    }

    @Override // gz2
    public final void z(TLRPC.Document document) {
    }

    @Override // gz2
    public final void K(Object obj, Object obj2) {
    }

    @Override // gz2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // rpc
    public final void onError(tpc tpcVar, Exception exc) {
    }

    @Override // gz2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    public /* synthetic */ qd(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ qd(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public qd(mv2 mv2Var, int i) {
        this.a = (byte) 22;
        j7f.h(mv2Var);
        this.c = mv2Var;
        this.b = i;
    }

    public qd(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.c = new tr3[2];
                break;
            case 15:
                this.c = new s68(8);
                break;
            case 20:
                this.c = new knc();
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    @Override // gz2
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    public qd(int[] iArr, int i) {
        this.a = (byte) 19;
        this.b = i;
        uu5 uu5Var = uu5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            uu5Var = new uu5(copyOf, copyOf.length);
        }
        this.c = uu5Var;
    }

    public /* synthetic */ qd(byte b, boolean z) {
        this.a = b;
    }

    public qd(bbd bbdVar) {
        this.a = (byte) 21;
        this.c = bbdVar;
        this.b = 20;
    }

    public qd(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.c = context;
                this.b = -1;
                break;
            default:
                int e = ee.e(context, 0);
                this.c = new bd(new ContextThemeWrapper(context, ee.e(context, e)));
                this.b = e;
                break;
        }
    }

    @Override // rpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // gz2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // gz2
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

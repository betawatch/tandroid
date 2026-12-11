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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pd implements ty2, rnc, vb1, il0, yva {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public pd(int i, byte b) {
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
                    ih6.i("The max pool size must be > 0");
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

    @Override // vb1
    public final void A(String str) {
        String c = v11.c(str);
        if (TextUtils.isEmpty(c)) {
            am.f3(new km6((byte) 18));
        } else {
            li7.s1(this.b).a2().a(c, null, new i25((e) this.c, (byte) 1));
        }
    }

    @Override // ty2
    public final boolean B() {
        return false;
    }

    @Override // ty2
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override // ty2
    public final String E(boolean z) {
        return null;
    }

    @Override // il0
    public final pd6 F(uy6 uy6Var) {
        pd6 F = ((il0) this.c).F(uy6Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new lu4(this, (byte) 3));
    }

    @Override // ty2
    public final boolean H() {
        return false;
    }

    @Override // ty2
    public final uz5 I(ViewGroup viewGroup) {
        uz5 I = uz5.I(viewGroup, null, new View(((v82) this.c).getContext()));
        final byte b = 0;
        I.s = (short) 0;
        I.t = false;
        String M0 = jh6.M0(2131745927, null);
        final int i = this.b;
        I.b(R.drawable.msg_replace, M0, new Runnable(this) { // from class: f82
            public final /* synthetic */ pd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i2 = i;
                pd pdVar = this.b;
                switch (b2) {
                    case 0:
                        ((v82) pdVar.c).r0(i2);
                        break;
                    default:
                        ((v82) pdVar.c).v0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_delete, jh6.M0(2131751557, null), new Runnable(this) { // from class: f82
            public final /* synthetic */ pd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i2 = i;
                pd pdVar = this.b;
                switch (b22) {
                    case 0:
                        ((v82) pdVar.c).r0(i2);
                        break;
                    default:
                        ((v82) pdVar.c).v0(i2, null);
                        break;
                }
            }
        }, true);
        return I;
    }

    @Override // vb1
    public final boolean K(String str, ob1 ob1Var) {
        return false;
    }

    @Override // ty2
    public final boolean M() {
        return false;
    }

    @Override // il0
    public final pd6 O(byte[] bArr) {
        return e4.o(((il0) this.c).O(bArr), new lu4(this, (byte) 3));
    }

    @Override // ty2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ty2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ty2
    public final boolean U() {
        return true;
    }

    public final Object V() {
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

    public final void W(int i, int i2, int i3) {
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

    public final void X(long j) {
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

    public final void Y(long[] jArr) {
        int length = this.b + jArr.length;
        long[] jArr2 = (long[]) this.c;
        if (length > jArr2.length) {
            jArr2 = Arrays.copyOf(jArr2, Math.max(jArr2.length << 1, length));
            this.c = jArr2;
        }
        System.arraycopy(jArr, 0, jArr2, this.b, jArr.length);
        this.b = length;
    }

    public final int Z(int i, int i2) {
        int l0 = l0();
        if (l0 < 0 || l0 > i || ((l0 * i2) << 2) > ((x8d) this.c).d - this.b) {
            throw x8d.a();
        }
        return l0;
    }

    @Override // ty2
    public final long a() {
        return 0L;
    }

    public final de a0() {
        ad adVar = (ad) this.c;
        ContextThemeWrapper contextThemeWrapper = adVar.a;
        de deVar = new de(contextThemeWrapper, this.b);
        View view = adVar.e;
        dd ddVar = deVar.f;
        if (view != null) {
            ddVar.r = view;
        } else {
            CharSequence charSequence = adVar.d;
            if (charSequence != null) {
                ddVar.d = charSequence;
                TextView textView = ddVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = adVar.c;
            if (drawable != null) {
                ddVar.n = drawable;
                ImageView imageView = ddVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    ddVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = adVar.f;
        if (charSequence2 != null) {
            vk0 vk0Var = adVar.g;
            ddVar.getClass();
            Message obtainMessage = vk0Var != null ? ddVar.z.obtainMessage(-2, vk0Var) : null;
            ddVar.j = charSequence2;
            ddVar.k = obtainMessage;
        }
        if (adVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) adVar.b.inflate(ddVar.v, (ViewGroup) null);
            int i = adVar.l ? ddVar.w : ddVar.x;
            ListAdapter listAdapter = adVar.i;
            if (listAdapter == null) {
                listAdapter = new cd(contextThemeWrapper, i, android.R.id.text1, null);
            }
            ddVar.s = listAdapter;
            ddVar.t = adVar.m;
            if (adVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new zc(adVar, ddVar));
            }
            if (adVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            ddVar.e = alertController$RecycleListView;
        }
        View view2 = adVar.k;
        if (view2 != null) {
            ddVar.f = view2;
            ddVar.g = false;
        }
        deVar.setCancelable(true);
        deVar.setCanceledOnTouchOutside(true);
        deVar.setOnCancelListener(null);
        deVar.setOnDismissListener(null);
        n77 n77Var = adVar.h;
        if (n77Var != null) {
            deVar.setOnKeyListener(n77Var);
        }
        return deVar;
    }

    @Override // ty2
    public final boolean b() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final uec b0(int i, t59 t59Var) {
        String str = (String) t59Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new oe8(new on7(str, t59Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new oe8(new xu3());
            }
            if (i == 27) {
                if (m0(4)) {
                    return null;
                }
                return new oe8(new rj5(new f7a(k0(t59Var), (byte) 0), m0(1), m0(8)));
            }
            if (i == 36) {
                return new oe8(new tj5(new f7a(k0(t59Var), (byte) 0)));
            }
            if (i == 45) {
                return new oe8(new qn7());
            }
            if (i == 89) {
                return new oe8(new xu3((List) t59Var.d));
            }
            if (i == 172) {
                return new oe8(new g4(str, t59Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new b6a(new wo3("application/vnd.dvb.ait", (byte) 24));
            }
            if (i != 138) {
                if (i == 139) {
                    return new oe8(new hu3(str, t59Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (m0(2)) {
                            return null;
                        }
                        return new oe8(new ob(t59Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new oe8(new oj5(new f7a(k0(t59Var), (byte) 1)));
                    case 17:
                        if (m0(2)) {
                            return null;
                        }
                        return new oe8(new g56(str, t59Var.a()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case ru7.M1 /* 129 */:
                                return new oe8(new g4(str, t59Var.a(), "video/mp2t", (byte) 0));
                            case ru7.N1 /* 130 */:
                                if (!m0(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case ru7.R1 /* 134 */:
                                        if (m0(16)) {
                                            return null;
                                        }
                                        return new b6a(new wo3("application/x-scte35", (byte) 24));
                                    case ru7.S1 /* 135 */:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new oe8(new hu3(str, t59Var.a(), TLObject.FLAG_12));
        }
        return new oe8(new lj5(new f7a(k0(t59Var), (byte) 1), "video/mp2t"));
    }

    @Override // ty2
    public final boolean c() {
        return false;
    }

    public final void c0(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    @Override // ty2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // vb1
    public final String d0() {
        return null;
    }

    @Override // ty2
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

    @Override // ty2
    public final boolean f() {
        return false;
    }

    public final void f0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = e0();
        }
    }

    @Override // ty2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    public final byte g0(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    @Override // ty2
    public final boolean h() {
        return true;
    }

    public final int h0(Bitmap bitmap) {
        klc klcVar = (klc) this.c;
        if (klcVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            klcVar.f(bitmap);
        }
        return this.b;
    }

    @Override // ty2
    public final boolean i() {
        return false;
    }

    public final long i0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        ih6.g(this.b, gp9.m(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override // ty2
    public final boolean j(int i) {
        return false;
    }

    public final boolean j0(int i) {
        return (g0(i / 8) & (1 << (i % 8))) != 0;
    }

    public final List k0(t59 t59Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (m0(32)) {
            return list2;
        }
        o58 o58Var = new o58(t59Var.b);
        while (o58Var.a() > 0) {
            int A = o58Var.A();
            int A2 = o58Var.b + o58Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = o58Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = o58Var.y(3, StandardCharsets.UTF_8);
                    int A4 = o58Var.A();
                    boolean z = (A4 & 128) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) o58Var.A();
                    o58Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = rm2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    rr4 rr4Var = new rr4();
                    rr4Var.s = tl7.n(str);
                    rr4Var.d = y;
                    rr4Var.S = i;
                    rr4Var.v = list;
                    arrayList.add(new sr4(rr4Var));
                }
                list2 = arrayList;
            }
            o58Var.N(A2);
        }
        return list2;
    }

    public final int l0() {
        int i = this.b;
        int i2 = i + 4;
        x8d x8dVar = (x8d) this.c;
        if (i2 > x8dVar.d) {
            throw x8d.a();
        }
        int i3 = x8dVar.a.getInt(i);
        this.b += 4;
        return i3;
    }

    public final boolean m0(int i) {
        return (this.b & i) != 0;
    }

    @Override // ty2
    public final boolean n() {
        return false;
    }

    public final void n0(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            c0(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final void o0(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            c0(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    @Override // rnc
    public final void onStateChanged(boolean z, int i) {
        am.f3(new zt((Object) this, this.b, i, (byte) 10));
    }

    @Override // rnc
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

    public final long q0(kd3 kd3Var) {
        o58 o58Var = (o58) this.c;
        int i = 0;
        kd3Var.d(o58Var.a, 0, 1, false);
        int i2 = o58Var.a[0] & 255;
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
        kd3Var.d(o58Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (o58Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void r0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                xpb.d("Already in the pool!");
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

    @Override // ty2
    public final boolean t() {
        return true;
    }

    public final String toString() {
        switch (this.a) {
            case 19:
                xt5 xt5Var = (xt5) this.c;
                int i = xt5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(nkc.f0(xt5Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + nkc.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override // ty2
    public final ca7 x() {
        return null;
    }

    @Override // ty2
    public final boolean y() {
        return false;
    }

    @Override // rnc
    public final void onRenderedFirstFrame() {
    }

    @Override // ty2
    public final void N() {
    }

    @Override // ty2
    public final void P() {
    }

    @Override // vb1
    public final void onDismiss() {
    }

    @Override // ty2
    public final void p() {
    }

    @Override // ty2
    public final void q() {
    }

    @Override // ty2
    public final void D(TLRPC.Document document) {
    }

    @Override // ty2
    public final void G(TLRPC.Document document) {
    }

    @Override // ty2
    public final void J(bfa bfaVar) {
    }

    @Override // ty2
    public final void S(String str) {
    }

    @Override // ty2
    public final void l(String str) {
    }

    @Override // ty2
    public final void m(TLRPC.Document document) {
    }

    @Override // ty2
    public final void o(TLRPC.Document document) {
    }

    @Override // rnc
    public final void onRenderedFirstFrame(nk nkVar) {
    }

    @Override // rnc
    public final void onSeekFinished(nk nkVar) {
    }

    @Override // rnc
    public final void onSeekStarted(nk nkVar) {
    }

    @Override // rnc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // ty2
    public final void r(TLRPC.Document document) {
    }

    @Override // ty2
    public final void v(String str) {
    }

    @Override // vb1
    public final void w0(rn7 rn7Var) {
    }

    @Override // ty2
    public final void z(TLRPC.Document document) {
    }

    @Override // ty2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ty2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // rnc
    public final void onError(tnc tncVar, Exception exc) {
    }

    @Override // ty2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    public /* synthetic */ pd(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ pd(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public pd(av2 av2Var, int i) {
        this.a = (byte) 22;
        f5f.h(av2Var);
        this.c = av2Var;
        this.b = i;
    }

    public pd(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.c = new dr3[2];
                break;
            case 15:
                this.c = new o58(8);
                break;
            case 20:
                this.c = new klc();
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    @Override // ty2
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }

    public pd(int[] iArr, int i) {
        this.a = (byte) 19;
        this.b = i;
        xt5 xt5Var = xt5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            xt5Var = new xt5(copyOf, copyOf.length);
        }
        this.c = xt5Var;
    }

    public /* synthetic */ pd(byte b, boolean z) {
        this.a = b;
    }

    public pd(x8d x8dVar) {
        this.a = (byte) 21;
        this.c = x8dVar;
        this.b = 20;
    }

    public pd(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.c = context;
                this.b = -1;
                break;
            default:
                int e = de.e(context, 0);
                this.c = new ad(new ContextThemeWrapper(context, de.e(context, e)));
                this.b = e;
                break;
        }
    }

    @Override // rnc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // ty2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ty2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

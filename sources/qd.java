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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qd implements wy2, boc, vb1, hl0, ewa {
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
                    jh6.j("The max pool size must be > 0");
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

    @Override // wy2
    public final boolean A() {
        return false;
    }

    @Override // wy2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // vb1
    public final void C(String str) {
        String c = v11.c(str);
        if (TextUtils.isEmpty(c)) {
            bm.f3(new lm6((byte) 18));
        } else {
            xi7.s1(this.b).a2().a(c, null, new i25((e) this.c, (byte) 1));
        }
    }

    @Override // wy2
    public final String E(boolean z) {
        return null;
    }

    @Override // hl0
    public final qd6 F(gz6 gz6Var) {
        qd6 F = ((hl0) this.c).F(gz6Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new nu4(this, (byte) 3));
    }

    @Override // wy2
    public final boolean H() {
        return false;
    }

    @Override // wy2
    public final wz5 I(ViewGroup viewGroup) {
        wz5 I = wz5.I(viewGroup, null, new View(((x82) this.c).getContext()));
        final byte b = 0;
        I.s = (short) 0;
        I.t = false;
        String M0 = kh6.M0(2131745935, null);
        final int i = this.b;
        I.b(R.drawable.msg_replace, M0, new Runnable(this) { // from class: i82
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
                        ((x82) qdVar.c).r0(i2);
                        break;
                    default:
                        ((x82) qdVar.c).v0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_delete, kh6.M0(2131751556, null), new Runnable(this) { // from class: i82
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
                        ((x82) qdVar.c).r0(i2);
                        break;
                    default:
                        ((x82) qdVar.c).v0(i2, null);
                        break;
                }
            }
        }, true);
        return I;
    }

    @Override // vb1
    public final boolean L(String str, ob1 ob1Var) {
        return false;
    }

    @Override // wy2
    public final boolean M() {
        return false;
    }

    @Override // hl0
    public final qd6 Q(byte[] bArr) {
        return e4.o(((hl0) this.c).Q(bArr), new nu4(this, (byte) 3));
    }

    @Override // wy2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // wy2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // wy2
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
        if (l0 < 0 || l0 > i || ((l0 * i2) << 2) > ((g9d) this.c).d - this.b) {
            throw g9d.a();
        }
        return l0;
    }

    @Override // wy2
    public final long a() {
        return 0L;
    }

    public final ee a0() {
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
            uk0 uk0Var = bdVar.g;
            edVar.getClass();
            Message obtainMessage = uk0Var != null ? edVar.z.obtainMessage(-2, uk0Var) : null;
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
        z77 z77Var = bdVar.h;
        if (z77Var != null) {
            eeVar.setOnKeyListener(z77Var);
        }
        return eeVar;
    }

    @Override // wy2
    public final boolean b() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zec b0(int i, d69 d69Var) {
        String str = (String) d69Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new xe8(new bo7(str, d69Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new xe8(new zu3());
            }
            if (i == 27) {
                if (m0(4)) {
                    return null;
                }
                return new xe8(new sj5(new l7a(k0(d69Var), (byte) 0), m0(1), m0(8)));
            }
            if (i == 36) {
                return new xe8(new uj5(new l7a(k0(d69Var), (byte) 0)));
            }
            if (i == 45) {
                return new xe8(new do7());
            }
            if (i == 89) {
                return new xe8(new zu3((List) d69Var.d));
            }
            if (i == 172) {
                return new xe8(new g4(str, d69Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new j6a(new xo3("application/vnd.dvb.ait", (byte) 24));
            }
            if (i != 138) {
                if (i == 139) {
                    return new xe8(new ju3(str, d69Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (m0(2)) {
                            return null;
                        }
                        return new xe8(new pb(d69Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new xe8(new pj5(new l7a(k0(d69Var), (byte) 1)));
                    case 17:
                        if (m0(2)) {
                            return null;
                        }
                        return new xe8(new j56(str, d69Var.a()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case dv7.M1 /* 129 */:
                                return new xe8(new g4(str, d69Var.a(), "video/mp2t", (byte) 0));
                            case dv7.N1 /* 130 */:
                                if (!m0(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case dv7.R1 /* 134 */:
                                        if (m0(16)) {
                                            return null;
                                        }
                                        return new j6a(new xo3("application/x-scte35", (byte) 24));
                                    case dv7.S1 /* 135 */:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new xe8(new ju3(str, d69Var.a(), TLObject.FLAG_12));
        }
        return new xe8(new mj5(new l7a(k0(d69Var), (byte) 1), "video/mp2t"));
    }

    @Override // wy2
    public final boolean c() {
        return false;
    }

    @Override // vb1
    public final String c0() {
        return null;
    }

    @Override // wy2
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

    @Override // wy2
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

    @Override // wy2
    public final boolean f() {
        return false;
    }

    public final void f0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = e0();
        }
    }

    @Override // wy2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    public final byte g0(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    @Override // wy2
    public final boolean h() {
        return true;
    }

    public final int h0(Bitmap bitmap) {
        tlc tlcVar = (tlc) this.c;
        if (tlcVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            tlcVar.f(bitmap);
        }
        return this.b;
    }

    @Override // wy2
    public final boolean i() {
        return false;
    }

    public final long i0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        jh6.g(this.b, op9.m(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override // wy2
    public final boolean j(int i) {
        return false;
    }

    public final boolean j0(int i) {
        return (g0(i / 8) & (1 << (i % 8))) != 0;
    }

    public final List k0(d69 d69Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (m0(32)) {
            return list2;
        }
        z58 z58Var = new z58(d69Var.b);
        while (z58Var.a() > 0) {
            int A = z58Var.A();
            int A2 = z58Var.b + z58Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = z58Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = z58Var.y(3, StandardCharsets.UTF_8);
                    int A4 = z58Var.A();
                    boolean z = (A4 & 128) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) z58Var.A();
                    z58Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = rm2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    tr4 tr4Var = new tr4();
                    tr4Var.s = gm7.n(str);
                    tr4Var.d = y;
                    tr4Var.S = i;
                    tr4Var.v = list;
                    arrayList.add(new ur4(tr4Var));
                }
                list2 = arrayList;
            }
            z58Var.N(A2);
        }
        return list2;
    }

    public final int l0() {
        int i = this.b;
        int i2 = i + 4;
        g9d g9dVar = (g9d) this.c;
        if (i2 > g9dVar.d) {
            throw g9d.a();
        }
        int i3 = g9dVar.a.getInt(i);
        this.b += 4;
        return i3;
    }

    public final boolean m0(int i) {
        return (this.b & i) != 0;
    }

    @Override // wy2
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

    @Override // boc
    public final void onStateChanged(boolean z, int i) {
        bm.f3(new zt((Object) this, this.b, i, (byte) 10));
    }

    @Override // boc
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

    public final long q0(md3 md3Var) {
        z58 z58Var = (z58) this.c;
        int i = 0;
        md3Var.d(z58Var.a, 0, 1, false);
        int i2 = z58Var.a[0] & 255;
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
        md3Var.d(z58Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (z58Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void r0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                bqb.d("Already in the pool!");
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

    @Override // wy2
    public final boolean t() {
        return true;
    }

    public final String toString() {
        switch (this.a) {
            case 19:
                yt5 yt5Var = (yt5) this.c;
                int i = yt5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(wkc.f0(yt5Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + wkc.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override // wy2
    public final pa7 x() {
        return null;
    }

    @Override // wy2
    public final boolean y() {
        return false;
    }

    @Override // boc
    public final void onRenderedFirstFrame() {
    }

    @Override // wy2
    public final void N() {
    }

    @Override // wy2
    public final void O() {
    }

    @Override // vb1
    public final void onDismiss() {
    }

    @Override // wy2
    public final void p() {
    }

    @Override // wy2
    public final void q() {
    }

    @Override // wy2
    public final void D(TLRPC.Document document) {
    }

    @Override // wy2
    public final void G(TLRPC.Document document) {
    }

    @Override // wy2
    public final void J(jfa jfaVar) {
    }

    @Override // wy2
    public final void S(String str) {
    }

    @Override // wy2
    public final void l(String str) {
    }

    @Override // wy2
    public final void m(TLRPC.Document document) {
    }

    @Override // wy2
    public final void o(TLRPC.Document document) {
    }

    @Override // boc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // boc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // boc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // boc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // wy2
    public final void r(TLRPC.Document document) {
    }

    @Override // wy2
    public final void v(String str) {
    }

    @Override // vb1
    public final void w0(eo7 eo7Var) {
    }

    @Override // wy2
    public final void z(TLRPC.Document document) {
    }

    @Override // wy2
    public final void K(Object obj, Object obj2) {
    }

    @Override // wy2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // boc
    public final void onError(doc docVar, Exception exc) {
    }

    @Override // wy2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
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

    public qd(bv2 bv2Var, int i) {
        this.a = (byte) 22;
        o5f.h(bv2Var);
        this.c = bv2Var;
        this.b = i;
    }

    public qd(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.c = new er3[2];
                break;
            case 15:
                this.c = new z58(8);
                break;
            case 20:
                this.c = new tlc();
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    @Override // wy2
    public final void w(CharSequence charSequence, String str, xx1 xx1Var) {
    }

    public qd(int[] iArr, int i) {
        this.a = (byte) 19;
        this.b = i;
        yt5 yt5Var = yt5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            yt5Var = new yt5(copyOf, copyOf.length);
        }
        this.c = yt5Var;
    }

    public /* synthetic */ qd(byte b, boolean z) {
        this.a = b;
    }

    public qd(g9d g9dVar) {
        this.a = (byte) 21;
        this.c = g9dVar;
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

    @Override // boc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // wy2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // wy2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

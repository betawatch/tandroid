// default package

import android.content.Context;
import android.graphics.Shader;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ee implements vx2, kic, mb1, xk0, qqa {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public ee(int i, byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.c = new long[i];
                return;
            case 12:
                if (i > 0) {
                    this.c = new Object[i];
                    return;
                } else {
                    no5.i("The max pool size must be > 0");
                    throw null;
                }
            case 17:
                this.c = new CountDownLatch(1);
                this.b = i;
                return;
            default:
                this.c = ByteBuffer.allocate(i);
                this.b = 0;
                return;
        }
    }

    @Override // vx2
    public final boolean B() {
        return false;
    }

    @Override // mb1
    public final boolean C(String str, fb1 fb1Var) {
        return false;
    }

    @Override // vx2
    public final boolean D(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final String F(boolean z) {
        return null;
    }

    @Override // xk0
    public final v96 G(lv6 lv6Var) {
        v96 G = ((xk0) this.c).G(lv6Var);
        if (G == null) {
            return null;
        }
        return e4.o(G, new fs4(this, (byte) 3));
    }

    @Override // vx2
    public final boolean I() {
        return false;
    }

    @Override // vx2
    public final bw5 J(ViewGroup viewGroup) {
        bw5 G = bw5.G(viewGroup, null, new View(((d82) this.c).getContext()));
        final byte b = 0;
        G.s = (short) 0;
        G.t = false;
        String M0 = nd6.M0(2131745966, null);
        final int i = this.b;
        G.b(R.drawable.msg_replace, M0, new Runnable(this) { // from class: o72
            public final /* synthetic */ ee b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i2 = i;
                ee eeVar = this.b;
                switch (b2) {
                    case 0:
                        ((d82) eeVar.c).d0(i2);
                        break;
                    default:
                        ((d82) eeVar.c).h0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        G.b(R.drawable.msg_delete, nd6.M0(2131751531, null), new Runnable(this) { // from class: o72
            public final /* synthetic */ ee b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i2 = i;
                ee eeVar = this.b;
                switch (b22) {
                    case 0:
                        ((d82) eeVar.c).d0(i2);
                        break;
                    default:
                        ((d82) eeVar.c).h0(i2, null);
                        break;
                }
            }
        }, true);
        return G;
    }

    @Override // vx2
    public final boolean M() {
        return false;
    }

    @Override // xk0
    public final v96 O(byte[] bArr) {
        return e4.o(((xk0) this.c).O(bArr), new fs4(this, (byte) 3));
    }

    @Override // vx2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // vx2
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
        int k0 = k0();
        if (k0 < 0 || k0 > i || ((k0 * i2) << 2) > ((f3d) this.c).d - this.b) {
            throw f3d.a();
        }
        return k0;
    }

    @Override // vx2
    public final long a() {
        return 0L;
    }

    public final je a0() {
        qd qdVar = (qd) this.c;
        ContextThemeWrapper contextThemeWrapper = qdVar.a;
        je jeVar = new je(contextThemeWrapper, this.b);
        View view = qdVar.e;
        td tdVar = jeVar.f;
        if (view != null) {
            tdVar.r = view;
        } else {
            CharSequence charSequence = qdVar.d;
            if (charSequence != null) {
                tdVar.d = charSequence;
                TextView textView = tdVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = qdVar.c;
            if (drawable != null) {
                tdVar.n = drawable;
                ImageView imageView = tdVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    tdVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = qdVar.f;
        if (charSequence2 != null) {
            lk0 lk0Var = qdVar.g;
            tdVar.getClass();
            Message obtainMessage = lk0Var != null ? tdVar.z.obtainMessage(-2, lk0Var) : null;
            tdVar.j = charSequence2;
            tdVar.k = obtainMessage;
        }
        if (qdVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) qdVar.b.inflate(tdVar.v, (ViewGroup) null);
            int i = qdVar.l ? tdVar.w : tdVar.x;
            ListAdapter listAdapter = qdVar.i;
            if (listAdapter == null) {
                listAdapter = new sd(contextThemeWrapper, i, android.R.id.text1, null);
            }
            tdVar.s = listAdapter;
            tdVar.t = qdVar.m;
            if (qdVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new pd(qdVar, tdVar));
            }
            if (qdVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            tdVar.e = alertController$RecycleListView;
        }
        View view2 = qdVar.k;
        if (view2 != null) {
            tdVar.f = view2;
            tdVar.g = false;
        }
        jeVar.setCancelable(true);
        jeVar.setCanceledOnTouchOutside(true);
        jeVar.setOnCancelListener(null);
        jeVar.setOnDismissListener(null);
        e47 e47Var = qdVar.h;
        if (e47Var != null) {
            jeVar.setOnKeyListener(e47Var);
        }
        return jeVar;
    }

    @Override // vx2
    public final boolean b() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final n9c b0(int i, h09 h09Var) {
        String str = (String) h09Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new m98(new gk7(str, h09Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new m98(new wt3());
            }
            if (i == 27) {
                if (l0(4)) {
                    return null;
                }
                return new m98(new yf5(new h2a(j0(h09Var), (byte) 0), l0(1), l0(8)));
            }
            if (i == 36) {
                return new m98(new ag5(new h2a(j0(h09Var), (byte) 0)));
            }
            if (i == 45) {
                return new m98(new ik7());
            }
            if (i == 89) {
                return new m98(new wt3((List) h09Var.d));
            }
            if (i == 172) {
                return new m98(new g4(str, h09Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new f1a(new wn3("application/vnd.dvb.ait", (byte) 24));
            }
            if (i != 138) {
                if (i == 139) {
                    return new m98(new gt3(str, h09Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (l0(2)) {
                            return null;
                        }
                        return new m98(new mb(h09Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new m98(new vf5(new h2a(j0(h09Var), (byte) 1)));
                    case 17:
                        if (l0(2)) {
                            return null;
                        }
                        return new m98(new o16(str, h09Var.a()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case op7.M1 /* 129 */:
                                return new m98(new g4(str, h09Var.a(), "video/mp2t", (byte) 0));
                            case op7.N1 /* 130 */:
                                if (!l0(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case 134:
                                        if (l0(16)) {
                                            return null;
                                        }
                                        return new f1a(new wn3("application/x-scte35", (byte) 24));
                                    case 135:
                                        break;
                                    case op7.R1 /* 136 */:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new m98(new gt3(str, h09Var.a(), TLObject.FLAG_12));
        }
        return new m98(new sf5(new h2a(j0(h09Var), (byte) 1), "video/mp2t"));
    }

    @Override // vx2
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

    @Override // vx2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    public final float d0() {
        float intBitsToFloat = Float.intBitsToFloat(k0());
        if (Float.isNaN(intBitsToFloat) || Float.isInfinite(intBitsToFloat)) {
            return 0.0f;
        }
        return intBitsToFloat;
    }

    @Override // vx2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // mb1
    public final String e0() {
        return null;
    }

    @Override // vx2
    public final boolean f() {
        return false;
    }

    public final void f0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = d0();
        }
    }

    @Override // vx2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    public final byte g0(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    @Override // vx2
    public final boolean h() {
        return true;
    }

    public final long h0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        no5.g(this.b, mk9.m(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override // vx2
    public final boolean i() {
        return false;
    }

    public final boolean i0(int i) {
        return (g0(i / 8) & (1 << (i % 8))) != 0;
    }

    @Override // vx2
    public final boolean j(int i) {
        return false;
    }

    public final List j0(h09 h09Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (l0(32)) {
            return list2;
        }
        n08 n08Var = new n08(h09Var.b);
        while (n08Var.a() > 0) {
            int A = n08Var.A();
            int A2 = n08Var.b + n08Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = n08Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = n08Var.y(3, StandardCharsets.UTF_8);
                    int A4 = n08Var.A();
                    boolean z = (A4 & 128) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) n08Var.A();
                    n08Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = yl2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    mp4 mp4Var = new mp4();
                    mp4Var.s = hi7.n(str);
                    mp4Var.d = y;
                    mp4Var.S = i;
                    mp4Var.v = list;
                    arrayList.add(new np4(mp4Var));
                }
                list2 = arrayList;
            }
            n08Var.N(A2);
        }
        return list2;
    }

    public final int k0() {
        int i = this.b;
        int i2 = i + 4;
        f3d f3dVar = (f3d) this.c;
        if (i2 > f3dVar.d) {
            throw f3d.a();
        }
        int i3 = f3dVar.a.getInt(i);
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
            c0(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final void n0(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            c0(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    @Override // vx2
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

    @Override // kic
    public final void onStateChanged(boolean z, int i) {
        hm.c3(new bu((Object) this, this.b, i, (byte) 10));
    }

    @Override // kic
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final long p0(kc3 kc3Var) {
        n08 n08Var = (n08) this.c;
        int i = 0;
        kc3Var.d(n08Var.a, 0, 1, false);
        int i2 = n08Var.a[0] & 255;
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
        kc3Var.d(n08Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (n08Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void q0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                okb.g("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    public final boolean r0(int i) {
        if (((ao2) this.c) != null && this.b == i) {
            return false;
        }
        this.b = i;
        this.c = new ao2(0.0f, 0.0f, 1.0f, 0.0f, new int[]{i, i}, null, Shader.TileMode.CLAMP);
        return true;
    }

    @Override // mb1
    public final void s(String str) {
        String c = m11.c(str);
        if (TextUtils.isEmpty(c)) {
            hm.c3(new qi6((byte) 17));
        } else {
            ye7.t1(this.b).b2().a(c, null, new zy4((e) this.c, (byte) 1));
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

    public final String toString() {
        switch (this.a) {
            case 20:
                gq5 gq5Var = (gq5) this.c;
                int i = gq5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(ifc.f0(gq5Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + ifc.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override // vx2
    public final boolean v() {
        return true;
    }

    @Override // vx2
    public final s67 y() {
        return null;
    }

    @Override // vx2
    public final boolean z() {
        return false;
    }

    @Override // kic
    public final void onRenderedFirstFrame() {
    }

    @Override // vx2
    public final void N() {
    }

    @Override // vx2
    public final void P() {
    }

    @Override // mb1
    public final void onDismiss() {
    }

    @Override // vx2
    public final void q() {
    }

    @Override // vx2
    public final void r() {
    }

    @Override // vx2
    public final void A(TLRPC.Document document) {
    }

    @Override // vx2
    public final void E(TLRPC.Document document) {
    }

    @Override // vx2
    public final void H(TLRPC.Document document) {
    }

    @Override // vx2
    public final void K(caa caaVar) {
    }

    @Override // mb1
    public final void L0(jk7 jk7Var) {
    }

    @Override // vx2
    public final void S(String str) {
    }

    @Override // vx2
    public final void l(String str) {
    }

    @Override // vx2
    public final void n(TLRPC.Document document) {
    }

    @Override // kic
    public final void onRenderedFirstFrame(uk ukVar) {
    }

    @Override // kic
    public final void onSeekFinished(uk ukVar) {
    }

    @Override // kic
    public final void onSeekStarted(uk ukVar) {
    }

    @Override // kic
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // vx2
    public final void p(TLRPC.Document document) {
    }

    @Override // vx2
    public final void t(TLRPC.Document document) {
    }

    @Override // vx2
    public final void x(String str) {
    }

    @Override // vx2
    public final void L(Object obj, Object obj2) {
    }

    @Override // vx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // kic
    public final void onError(mic micVar, Exception exc) {
    }

    @Override // vx2
    public final void u(TLRPC.StickerSet stickerSet, String str) {
    }

    public /* synthetic */ ee(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ ee(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public ee(cu2 cu2Var, int i) {
        this.a = (byte) 22;
        hze.h(cu2Var);
        this.c = cu2Var;
        this.b = i;
    }

    public ee(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.c = new bq3[2];
                break;
            case 16:
                this.c = new n08(8);
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    public ee(int[] iArr, int i) {
        this.a = (byte) 20;
        this.b = i;
        gq5 gq5Var = gq5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            gq5Var = new gq5(copyOf, copyOf.length);
        }
        this.c = gq5Var;
    }

    @Override // vx2
    public final void m(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    public /* synthetic */ ee(byte b, boolean z) {
        this.a = b;
    }

    public ee(f3d f3dVar) {
        this.a = (byte) 21;
        this.c = f3dVar;
        this.b = 20;
    }

    public ee(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.c = context;
                this.b = -1;
                break;
            default:
                int e = je.e(context, 0);
                this.c = new qd(new ContextThemeWrapper(context, je.e(context, e)));
                this.b = e;
                break;
        }
    }

    @Override // kic
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // vx2
    public final void w(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // vx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

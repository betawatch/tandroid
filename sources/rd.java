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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rd implements ry2, gnc, qb1, cl0, iva {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public rd(int i, byte b) {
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
                    eg6.i("The max pool size must be > 0");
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

    @Override // ry2
    public final boolean A(TLRPC.Document document) {
        return false;
    }

    @Override // qb1
    public final void C(String str) {
        String c = q11.c(str);
        if (TextUtils.isEmpty(c)) {
            ul.e3(new hl6((byte) 17));
        } else {
            qh7.s1(this.b).a2().a(c, null, new e15((e) this.c, (byte) 1));
        }
    }

    @Override // ry2
    public final String D(boolean z) {
        return null;
    }

    @Override // cl0
    public final lc6 F(by6 by6Var) {
        lc6 F = ((cl0) this.c).F(by6Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new iu4(this, (byte) 3));
    }

    @Override // ry2
    public final boolean H() {
        return false;
    }

    @Override // ry2
    public final sy5 I(ViewGroup viewGroup) {
        sy5 I = sy5.I(viewGroup, null, new View(((t82) this.c).getContext()));
        final byte b = 0;
        I.s = (short) 0;
        I.t = false;
        String M0 = fg6.M0(2131745944, null);
        final int i = this.b;
        I.b(R.drawable.msg_replace, M0, new Runnable(this) { // from class: e82
            public final /* synthetic */ rd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i2 = i;
                rd rdVar = this.b;
                switch (b2) {
                    case 0:
                        ((t82) rdVar.c).r0(i2);
                        break;
                    default:
                        ((t82) rdVar.c).v0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_delete, fg6.M0(2131751556, null), new Runnable(this) { // from class: e82
            public final /* synthetic */ rd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i2 = i;
                rd rdVar = this.b;
                switch (b22) {
                    case 0:
                        ((t82) rdVar.c).r0(i2);
                        break;
                    default:
                        ((t82) rdVar.c).v0(i2, null);
                        break;
                }
            }
        }, true);
        return I;
    }

    @Override // qb1
    public final boolean L(String str, jb1 jb1Var) {
        return false;
    }

    @Override // ry2
    public final boolean M() {
        return false;
    }

    @Override // cl0
    public final lc6 O(byte[] bArr) {
        return e4.o(((cl0) this.c).O(bArr), new iu4(this, (byte) 3));
    }

    @Override // ry2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ry2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ry2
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
        if (l0 < 0 || l0 > i || ((l0 * i2) << 2) > ((m8d) this.c).d - this.b) {
            throw m8d.a();
        }
        return l0;
    }

    @Override // ry2
    public final long a() {
        return 0L;
    }

    public final xd a0() {
        ad adVar = (ad) this.c;
        ContextThemeWrapper contextThemeWrapper = adVar.a;
        xd xdVar = new xd(contextThemeWrapper, this.b);
        View view = adVar.e;
        dd ddVar = xdVar.f;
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
            pk0 pk0Var = adVar.g;
            ddVar.getClass();
            Message obtainMessage = pk0Var != null ? ddVar.z.obtainMessage(-2, pk0Var) : null;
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
        xdVar.setCancelable(true);
        xdVar.setCanceledOnTouchOutside(true);
        xdVar.setOnCancelListener(null);
        xdVar.setOnDismissListener(null);
        v67 v67Var = adVar.h;
        if (v67Var != null) {
            xdVar.setOnKeyListener(v67Var);
        }
        return xdVar;
    }

    @Override // ry2
    public final boolean b() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fec b0(int i, u49 u49Var) {
        String str = (String) u49Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new sd8(new vm7(str, u49Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new sd8(new vu3());
            }
            if (i == 27) {
                if (m0(4)) {
                    return null;
                }
                return new sd8(new oi5(new r6a(k0(u49Var), (byte) 0), m0(1), m0(8)));
            }
            if (i == 36) {
                return new sd8(new qi5(new r6a(k0(u49Var), (byte) 0)));
            }
            if (i == 45) {
                return new sd8(new xm7());
            }
            if (i == 89) {
                return new sd8(new vu3((List) u49Var.d));
            }
            if (i == 172) {
                return new sd8(new g4(str, u49Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new p5a(new uo3("application/vnd.dvb.ait", (byte) 24));
            }
            if (i != 138) {
                if (i == 139) {
                    return new sd8(new fu3(str, u49Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (m0(2)) {
                            return null;
                        }
                        return new sd8(new ob(u49Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new sd8(new li5(new r6a(k0(u49Var), (byte) 1)));
                    case 17:
                        if (m0(2)) {
                            return null;
                        }
                        return new sd8(new d46(str, u49Var.a()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case yt7.M1 /* 129 */:
                                return new sd8(new g4(str, u49Var.a(), "video/mp2t", (byte) 0));
                            case yt7.N1 /* 130 */:
                                if (!m0(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case yt7.R1 /* 134 */:
                                        if (m0(16)) {
                                            return null;
                                        }
                                        return new p5a(new uo3("application/x-scte35", (byte) 24));
                                    case yt7.S1 /* 135 */:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new sd8(new fu3(str, u49Var.a(), TLObject.FLAG_12));
        }
        return new sd8(new ii5(new r6a(k0(u49Var), (byte) 1), "video/mp2t"));
    }

    @Override // ry2
    public final boolean c() {
        return false;
    }

    @Override // qb1
    public final String c0() {
        return null;
    }

    @Override // ry2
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

    @Override // ry2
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

    @Override // ry2
    public final boolean f() {
        return false;
    }

    public final void f0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = e0();
        }
    }

    @Override // ry2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    public final byte g0(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    @Override // ry2
    public final boolean h() {
        return true;
    }

    public final int h0(Bitmap bitmap) {
        zkc zkcVar = (zkc) this.c;
        if (zkcVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            zkcVar.f(bitmap);
        }
        return this.b;
    }

    @Override // ry2
    public final boolean i() {
        return false;
    }

    public final long i0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        eg6.g(this.b, to9.m(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override // ry2
    public final boolean j(int i) {
        return false;
    }

    public final boolean j0(int i) {
        return (g0(i / 8) & (1 << (i % 8))) != 0;
    }

    public final List k0(u49 u49Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (m0(32)) {
            return list2;
        }
        r48 r48Var = new r48(u49Var.b);
        while (r48Var.a() > 0) {
            int A = r48Var.A();
            int A2 = r48Var.b + r48Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = r48Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = r48Var.y(3, StandardCharsets.UTF_8);
                    int A4 = r48Var.A();
                    boolean z = (A4 & 128) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) r48Var.A();
                    r48Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = mm2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    nr4 nr4Var = new nr4();
                    nr4Var.s = al7.n(str);
                    nr4Var.d = y;
                    nr4Var.S = i;
                    nr4Var.v = list;
                    arrayList.add(new or4(nr4Var));
                }
                list2 = arrayList;
            }
            r48Var.N(A2);
        }
        return list2;
    }

    public final int l0() {
        int i = this.b;
        int i2 = i + 4;
        m8d m8dVar = (m8d) this.c;
        if (i2 > m8dVar.d) {
            throw m8d.a();
        }
        int i3 = m8dVar.a.getInt(i);
        this.b += 4;
        return i3;
    }

    public final boolean m0(int i) {
        return (this.b & i) != 0;
    }

    @Override // ry2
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

    @Override // gnc
    public final void onStateChanged(boolean z, int i) {
        ul.e3(new tt((Object) this, this.b, i, (byte) 10));
    }

    @Override // gnc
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

    public final long q0(hd3 hd3Var) {
        r48 r48Var = (r48) this.c;
        int i = 0;
        hd3Var.d(r48Var.a, 0, 1, false);
        int i2 = r48Var.a[0] & 255;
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
        hd3Var.d(r48Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (r48Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void r0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                fpb.c("Already in the pool!");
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

    @Override // ry2
    public final boolean t() {
        return true;
    }

    public final String toString() {
        switch (this.a) {
            case 19:
                us5 us5Var = (us5) this.c;
                int i = us5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(dkc.f0(us5Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + dkc.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override // ry2
    public final k97 w() {
        return null;
    }

    @Override // ry2
    public final boolean x() {
        return false;
    }

    @Override // ry2
    public final boolean z() {
        return false;
    }

    @Override // gnc
    public final void onRenderedFirstFrame() {
    }

    @Override // ry2
    public final void N() {
    }

    @Override // ry2
    public final void P() {
    }

    @Override // qb1
    public final void onDismiss() {
    }

    @Override // ry2
    public final void p() {
    }

    @Override // ry2
    public final void q() {
    }

    @Override // ry2
    public final void B(TLRPC.Document document) {
    }

    @Override // ry2
    public final void G(TLRPC.Document document) {
    }

    @Override // ry2
    public final void J(oea oeaVar) {
    }

    @Override // ry2
    public final void S(String str) {
    }

    @Override // ry2
    public final void l(String str) {
    }

    @Override // ry2
    public final void m(TLRPC.Document document) {
    }

    @Override // ry2
    public final void o(TLRPC.Document document) {
    }

    @Override // gnc
    public final void onRenderedFirstFrame(ik ikVar) {
    }

    @Override // gnc
    public final void onSeekFinished(ik ikVar) {
    }

    @Override // gnc
    public final void onSeekStarted(ik ikVar) {
    }

    @Override // gnc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // ry2
    public final void r(TLRPC.Document document) {
    }

    @Override // ry2
    public final void v(String str) {
    }

    @Override // qb1
    public final void w0(ym7 ym7Var) {
    }

    @Override // ry2
    public final void y(TLRPC.Document document) {
    }

    @Override // ry2
    public final void K(Object obj, Object obj2) {
    }

    @Override // ry2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // gnc
    public final void onError(inc incVar, Exception exc) {
    }

    @Override // ry2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    public /* synthetic */ rd(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ rd(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public rd(wu2 wu2Var, int i) {
        this.a = (byte) 22;
        r4f.h(wu2Var);
        this.c = wu2Var;
        this.b = i;
    }

    public rd(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.c = new br3[2];
                break;
            case 15:
                this.c = new r48(8);
                break;
            case 20:
                this.c = new zkc();
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    @Override // ry2
    public final void E(CharSequence charSequence, String str, yy1 yy1Var) {
    }

    public rd(int[] iArr, int i) {
        this.a = (byte) 19;
        this.b = i;
        us5 us5Var = us5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            us5Var = new us5(copyOf, copyOf.length);
        }
        this.c = us5Var;
    }

    public /* synthetic */ rd(byte b, boolean z) {
        this.a = b;
    }

    public rd(m8d m8dVar) {
        this.a = (byte) 21;
        this.c = m8dVar;
        this.b = 20;
    }

    public rd(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.c = context;
                this.b = -1;
                break;
            default:
                int e = xd.e(context, 0);
                this.c = new ad(new ContextThemeWrapper(context, xd.e(context, e)));
                this.b = e;
                break;
        }
    }

    @Override // gnc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // ry2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ry2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

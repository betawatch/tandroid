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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dd implements tx2, mkc, ya1, ik0, tsa {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public dd(int i, byte b) {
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
                    ue6.j("The max pool size must be > 0");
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

    @Override // tx2
    public final boolean A() {
        return false;
    }

    @Override // tx2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final String D(boolean z) {
        return null;
    }

    @Override // ik0
    public final bb6 G(rw6 rw6Var) {
        bb6 G = ((ik0) this.c).G(rw6Var);
        if (G == null) {
            return null;
        }
        return e4.o(G, new ct4(this, (byte) 3));
    }

    @Override // tx2
    public final boolean H() {
        return false;
    }

    @Override // ya1
    public final boolean I(String str, ra1 ra1Var) {
        return false;
    }

    @Override // tx2
    public final ix5 J(ViewGroup viewGroup) {
        ix5 I = ix5.I(viewGroup, null, new View(((b82) this.c).getContext()));
        final byte b = 0;
        I.s = (short) 0;
        I.t = false;
        String M0 = ve6.M0(2131745990, null);
        final int i = this.b;
        I.b(R.drawable.msg_replace, M0, new Runnable(this) { // from class: m72
            public final /* synthetic */ dd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i2 = i;
                dd ddVar = this.b;
                switch (b2) {
                    case 0:
                        ((b82) ddVar.c).r0(i2);
                        break;
                    default:
                        ((b82) ddVar.c).v0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_delete, ve6.M0(2131751555, null), new Runnable(this) { // from class: m72
            public final /* synthetic */ dd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i2 = i;
                dd ddVar = this.b;
                switch (b22) {
                    case 0:
                        ((b82) ddVar.c).r0(i2);
                        break;
                    default:
                        ((b82) ddVar.c).v0(i2, null);
                        break;
                }
            }
        }, true);
        return I;
    }

    @Override // tx2
    public final boolean M() {
        return false;
    }

    @Override // ik0
    public final bb6 O(byte[] bArr) {
        return e4.o(((ik0) this.c).O(bArr), new ct4(this, (byte) 3));
    }

    @Override // tx2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // tx2
    public final boolean U() {
        return true;
    }

    @Override // ya1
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

    @Override // tx2
    public final long a() {
        return 0L;
    }

    public final int a0(int i, int i2) {
        int k0 = k0();
        if (k0 < 0 || k0 > i || ((k0 * i2) << 2) > ((p5d) this.c).d - this.b) {
            throw p5d.a();
        }
        return k0;
    }

    @Override // tx2
    public final boolean b() {
        return false;
    }

    public final id b0() {
        pc pcVar = (pc) this.c;
        ContextThemeWrapper contextThemeWrapper = pcVar.a;
        id idVar = new id(contextThemeWrapper, this.b);
        View view = pcVar.e;
        sc scVar = idVar.f;
        if (view != null) {
            scVar.r = view;
        } else {
            CharSequence charSequence = pcVar.d;
            if (charSequence != null) {
                scVar.d = charSequence;
                TextView textView = scVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = pcVar.c;
            if (drawable != null) {
                scVar.n = drawable;
                ImageView imageView = scVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    scVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = pcVar.f;
        if (charSequence2 != null) {
            wj0 wj0Var = pcVar.g;
            scVar.getClass();
            Message obtainMessage = wj0Var != null ? scVar.z.obtainMessage(-2, wj0Var) : null;
            scVar.j = charSequence2;
            scVar.k = obtainMessage;
        }
        if (pcVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) pcVar.b.inflate(scVar.v, (ViewGroup) null);
            int i = pcVar.l ? scVar.w : scVar.x;
            ListAdapter listAdapter = pcVar.i;
            if (listAdapter == null) {
                listAdapter = new rc(contextThemeWrapper, i, android.R.id.text1, null);
            }
            scVar.s = listAdapter;
            scVar.t = pcVar.m;
            if (pcVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new oc(pcVar, scVar));
            }
            if (pcVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            scVar.e = alertController$RecycleListView;
        }
        View view2 = pcVar.k;
        if (view2 != null) {
            scVar.f = view2;
            scVar.g = false;
        }
        idVar.setCancelable(true);
        idVar.setCanceledOnTouchOutside(true);
        idVar.setOnCancelListener(null);
        idVar.setOnDismissListener(null);
        l57 l57Var = pcVar.h;
        if (l57Var != null) {
            idVar.setOnKeyListener(l57Var);
        }
        return idVar;
    }

    @Override // tx2
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final obc c0(int i, l29 l29Var) {
        String str = (String) l29Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new mb8(new ol7(str, l29Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new mb8(new wt3());
            }
            if (i == 27) {
                if (l0(4)) {
                    return null;
                }
                return new mb8(new fh5(new i4a(j0(l29Var), (byte) 0), l0(1), l0(8)));
            }
            if (i == 36) {
                return new mb8(new hh5(new i4a(j0(l29Var), (byte) 0)));
            }
            if (i == 45) {
                return new mb8(new ql7());
            }
            if (i == 89) {
                return new mb8(new wt3((List) l29Var.d));
            }
            if (i == 172) {
                return new mb8(new g4(str, l29Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new g3a(new vn3("application/vnd.dvb.ait", (byte) 24));
            }
            if (i != 138) {
                if (i == 139) {
                    return new mb8(new gt3(str, l29Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (l0(2)) {
                            return null;
                        }
                        return new mb8(new lb(l29Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new mb8(new ch5(new i4a(j0(l29Var), (byte) 1)));
                    case 17:
                        if (l0(2)) {
                            return null;
                        }
                        return new mb8(new u26(str, l29Var.a()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case nr7.M1 /* 129 */:
                                return new mb8(new g4(str, l29Var.a(), "video/mp2t", (byte) 0));
                            case nr7.N1 /* 130 */:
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
                                        return new g3a(new vn3("application/x-scte35", (byte) 24));
                                    case 135:
                                        break;
                                    case nr7.R1 /* 136 */:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new mb8(new gt3(str, l29Var.a(), TLObject.FLAG_12));
        }
        return new mb8(new zg5(new i4a(j0(l29Var), (byte) 1), "video/mp2t"));
    }

    @Override // tx2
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

    @Override // tx2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    public final float e0() {
        float intBitsToFloat = Float.intBitsToFloat(k0());
        if (Float.isNaN(intBitsToFloat) || Float.isInfinite(intBitsToFloat)) {
            return 0.0f;
        }
        return intBitsToFloat;
    }

    @Override // tx2
    public final boolean f() {
        return false;
    }

    public final void f0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = e0();
        }
    }

    @Override // tx2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    public final byte g0(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    @Override // tx2
    public final boolean h() {
        return true;
    }

    public final long h0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        ue6.g(this.b, mm9.l(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override // tx2
    public final boolean i() {
        return false;
    }

    public final boolean i0(int i) {
        return (g0(i / 8) & (1 << (i % 8))) != 0;
    }

    @Override // tx2
    public final boolean j(int i) {
        return false;
    }

    public final List j0(l29 l29Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (l0(32)) {
            return list2;
        }
        m28 m28Var = new m28(l29Var.b);
        while (m28Var.a() > 0) {
            int A = m28Var.A();
            int A2 = m28Var.b + m28Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = m28Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = m28Var.y(3, StandardCharsets.UTF_8);
                    int A4 = m28Var.A();
                    boolean z = (A4 & 128) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) m28Var.A();
                    m28Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = ul2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    jq4 jq4Var = new jq4();
                    jq4Var.s = pj7.n(str);
                    jq4Var.d = y;
                    jq4Var.S = i;
                    jq4Var.v = list;
                    arrayList.add(new kq4(jq4Var));
                }
                list2 = arrayList;
            }
            m28Var.N(A2);
        }
        return list2;
    }

    public final int k0() {
        int i = this.b;
        int i2 = i + 4;
        p5d p5dVar = (p5d) this.c;
        if (i2 > p5dVar.d) {
            throw p5d.a();
        }
        int i3 = p5dVar.a.getInt(i);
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
            d0(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    @Override // tx2
    public final boolean n() {
        return false;
    }

    public final void n0(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            d0(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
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

    @Override // mkc
    public final void onStateChanged(boolean z, int i) {
        gl.d3(new zs((Object) this, this.b, i, (byte) 10));
    }

    @Override // mkc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final long p0(ic3 ic3Var) {
        m28 m28Var = (m28) this.c;
        int i = 0;
        ic3Var.d(m28Var.a, 0, 1, false);
        int i2 = m28Var.a[0] & 255;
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
        ic3Var.d(m28Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (m28Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void q0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                qmb.g("Already in the pool!");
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
        if (((wn2) this.c) != null && this.b == i) {
            return false;
        }
        this.b = i;
        this.c = new wn2(0.0f, 0.0f, 1.0f, 0.0f, new int[]{i, i}, null, Shader.TileMode.CLAMP);
        return true;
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

    @Override // tx2
    public final boolean t() {
        return true;
    }

    public final String toString() {
        switch (this.a) {
            case 20:
                lr5 lr5Var = (lr5) this.c;
                int i = lr5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(jhc.f0(lr5Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + jhc.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override // ya1
    public final void v(String str) {
        String c = y01.c(str);
        if (TextUtils.isEmpty(c)) {
            gl.d3(new xj6((byte) 17));
        } else {
            fg7.s1(this.b).a2().a(c, null, new vz4((e) this.c, (byte) 1));
        }
    }

    @Override // tx2
    public final a87 x() {
        return null;
    }

    @Override // tx2
    public final boolean y() {
        return false;
    }

    @Override // mkc
    public final void onRenderedFirstFrame() {
    }

    @Override // tx2
    public final void N() {
    }

    @Override // tx2
    public final void P() {
    }

    @Override // ya1
    public final void onDismiss() {
    }

    @Override // tx2
    public final void p() {
    }

    @Override // tx2
    public final void q() {
    }

    @Override // tx2
    public final void C(TLRPC.Document document) {
    }

    @Override // tx2
    public final void F(TLRPC.Document document) {
    }

    @Override // tx2
    public final void K(gca gcaVar) {
    }

    @Override // tx2
    public final void S(String str) {
    }

    @Override // tx2
    public final void l(String str) {
    }

    @Override // tx2
    public final void m(TLRPC.Document document) {
    }

    @Override // tx2
    public final void o(TLRPC.Document document) {
    }

    @Override // mkc
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    @Override // mkc
    public final void onSeekFinished(tj tjVar) {
    }

    @Override // mkc
    public final void onSeekStarted(tj tjVar) {
    }

    @Override // mkc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // tx2
    public final void r(TLRPC.Document document) {
    }

    @Override // ya1
    public final void u0(rl7 rl7Var) {
    }

    @Override // tx2
    public final void w(String str) {
    }

    @Override // tx2
    public final void z(TLRPC.Document document) {
    }

    @Override // tx2
    public final void L(Object obj, Object obj2) {
    }

    @Override // tx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // mkc
    public final void onError(okc okcVar, Exception exc) {
    }

    @Override // tx2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    public /* synthetic */ dd(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ dd(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public dd(zt2 zt2Var, int i) {
        this.a = (byte) 22;
        w1f.h(zt2Var);
        this.c = zt2Var;
        this.b = i;
    }

    public dd(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.c = new bq3[2];
                break;
            case 16:
                this.c = new m28(8);
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    public dd(int[] iArr, int i) {
        this.a = (byte) 20;
        this.b = i;
        lr5 lr5Var = lr5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            lr5Var = new lr5(copyOf, copyOf.length);
        }
        this.c = lr5Var;
    }

    @Override // tx2
    public final void E(CharSequence charSequence, String str, gy1 gy1Var) {
    }

    public /* synthetic */ dd(byte b, boolean z) {
        this.a = b;
    }

    public dd(p5d p5dVar) {
        this.a = (byte) 21;
        this.c = p5dVar;
        this.b = 20;
    }

    public dd(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.c = context;
                this.b = -1;
                break;
            default:
                int e = id.e(context, 0);
                this.c = new pc(new ContextThemeWrapper(context, id.e(context, e)));
                this.b = e;
                break;
        }
    }

    @Override // mkc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // tx2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // tx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

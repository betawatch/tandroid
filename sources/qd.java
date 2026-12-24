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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class qd implements dz2, atc, vb1, hl0, lza {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public qd(int i, byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.c = new long[i];
                return;
            case 10:
                if (i > 0) {
                    this.c = new Object[i];
                    return;
                } else {
                    vi6.i("The max pool size must be > 0");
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

    @Override // dz2
    public final boolean B() {
        return false;
    }

    @Override // dz2
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override // vb1
    public final String D0() {
        return null;
    }

    @Override // dz2
    public final String E(boolean z) {
        return null;
    }

    @Override // hl0
    public final cf6 F(x07 x07Var) {
        cf6 F = ((hl0) this.c).F(x07Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new jv4(this, (byte) 3));
    }

    @Override // dz2
    public final boolean H() {
        return false;
    }

    @Override // dz2
    public final g16 I(ViewGroup viewGroup) {
        g16 I = g16.I(viewGroup, null, new View(((q82) this.c).getContext()));
        final byte b = 0;
        I.s = (short) 0;
        I.t = false;
        String M0 = wi6.M0(2131745861, null);
        final int i = this.b;
        I.b(R.drawable.msg_replace, M0, new Runnable(this) { // from class: a82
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
                        ((q82) qdVar.c).s0(i2);
                        break;
                    default:
                        ((q82) qdVar.c).w0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_delete, wi6.M0(2131751554, null), new Runnable(this) { // from class: a82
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
                        ((q82) qdVar.c).s0(i2);
                        break;
                    default:
                        ((q82) qdVar.c).w0(i2, null);
                        break;
                }
            }
        }, true);
        return I;
    }

    @Override // vb1
    public final boolean J(String str, ob1 ob1Var) {
        return false;
    }

    @Override // dz2
    public final boolean M() {
        return false;
    }

    @Override // hl0
    public final cf6 O(byte[] bArr) {
        return e4.o(((hl0) this.c).O(bArr), new jv4(this, (byte) 3));
    }

    @Override // dz2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // dz2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // dz2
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
        if (k0 < 0 || k0 > i || ((k0 * i2) << 2) > ((led) this.c).d - this.b) {
            throw led.a();
        }
        return k0;
    }

    @Override // dz2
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
        q97 q97Var = bdVar.h;
        if (q97Var != null) {
            eeVar.setOnKeyListener(q97Var);
        }
        return eeVar;
    }

    @Override // dz2
    public final boolean b() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mjc b0(int i, u89 u89Var) {
        String str = (String) u89Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new kh8(new tp7(str, u89Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new kh8(new pv3());
            }
            if (i == 27) {
                if (l0(4)) {
                    return null;
                }
                return new kh8(new cl5(new kaa(j0(u89Var), (byte) 0), l0(1), l0(8)));
            }
            if (i == 36) {
                return new kh8(new el5(new kaa(j0(u89Var), (byte) 0)));
            }
            if (i == 45) {
                return new kh8(new vp7());
            }
            if (i == 89) {
                return new kh8(new pv3((List) u89Var.d));
            }
            if (i == 172) {
                return new kh8(new g4(str, u89Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new g9a(new ue3("application/vnd.dvb.ait", (byte) 26));
            }
            if (i != 138) {
                if (i == 139) {
                    return new kh8(new zu3(str, u89Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (l0(2)) {
                            return null;
                        }
                        return new kh8(new pb(u89Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new kh8(new zk5(new kaa(j0(u89Var), (byte) 1)));
                    case 17:
                        if (l0(2)) {
                            return null;
                        }
                        return new kh8(new t66(str, u89Var.a()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case xw7.M1 /* 129 */:
                                return new kh8(new g4(str, u89Var.a(), "video/mp2t", (byte) 0));
                            case xw7.N1 /* 130 */:
                                if (!l0(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case xw7.R1 /* 134 */:
                                        if (l0(16)) {
                                            return null;
                                        }
                                        return new g9a(new ue3("application/x-scte35", (byte) 26));
                                    case xw7.S1 /* 135 */:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new kh8(new zu3(str, u89Var.a(), TLObject.FLAG_12));
        }
        return new kh8(new wk5(new kaa(j0(u89Var), (byte) 1), "video/mp2t"));
    }

    @Override // dz2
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

    @Override // dz2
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

    @Override // dz2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    public final void e0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = d0();
        }
    }

    @Override // dz2
    public final boolean f() {
        return false;
    }

    public final byte f0(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    @Override // dz2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    public final int g0(Bitmap bitmap) {
        pqc pqcVar = (pqc) this.c;
        if (pqcVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            pqcVar.f(bitmap);
        }
        return this.b;
    }

    @Override // dz2
    public final boolean h() {
        return true;
    }

    public final long h0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        vi6.g(this.b, nu9.m(i, "Invalid index ", ", size is "));
        return 0L;
    }

    public final boolean i0(int i) {
        return (f0(i / 8) & (1 << (i % 8))) != 0;
    }

    @Override // dz2
    public final boolean j() {
        return false;
    }

    public final List j0(u89 u89Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (l0(32)) {
            return list2;
        }
        m88 m88Var = new m88(u89Var.b);
        while (m88Var.a() > 0) {
            int A = m88Var.A();
            int A2 = m88Var.b + m88Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = m88Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = m88Var.y(3, StandardCharsets.UTF_8);
                    int A4 = m88Var.A();
                    boolean z = (A4 & 128) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) m88Var.A();
                    m88Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = bn2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    hs4 hs4Var = new hs4();
                    hs4Var.s = yn7.n(str);
                    hs4Var.d = y;
                    hs4Var.S = i;
                    hs4Var.v = list;
                    arrayList.add(new is4(hs4Var));
                }
                list2 = arrayList;
            }
            m88Var.N(A2);
        }
        return list2;
    }

    @Override // dz2
    public final boolean k(int i) {
        return false;
    }

    public final int k0() {
        int i = this.b;
        int i2 = i + 4;
        led ledVar = (led) this.c;
        if (i2 > ledVar.d) {
            throw led.a();
        }
        int i3 = ledVar.a.getInt(i);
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

    @Override // dz2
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

    @Override // atc
    public final void onStateChanged(boolean z, int i) {
        bm.g3(new au((Object) this, this.b, i, (byte) 10));
    }

    @Override // atc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final long p0(sd3 sd3Var) {
        m88 m88Var = (m88) this.c;
        int i = 0;
        sd3Var.d(m88Var.a, 0, 1, false);
        int i2 = m88Var.a[0] & 255;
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
        sd3Var.d(m88Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (m88Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void q0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                cub.b("Already in the pool!");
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
            case 17:
                hv5 hv5Var = (hv5) this.c;
                int i = hv5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(spc.f0(hv5Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + spc.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override // dz2
    public final boolean u() {
        return true;
    }

    @Override // vb1
    public final void x(String str) {
        String c = s11.c(str);
        if (TextUtils.isEmpty(c)) {
            bm.g3(new ft6((byte) 16));
        } else {
            pk7.u1(this.b).c2().a(c, null, new i35((e) this.c, (byte) 1));
        }
    }

    @Override // dz2
    public final fc7 y() {
        return null;
    }

    @Override // dz2
    public final boolean z() {
        return false;
    }

    @Override // atc
    public final void onRenderedFirstFrame() {
    }

    @Override // dz2
    public final void N() {
    }

    @Override // dz2
    public final void P() {
    }

    @Override // vb1
    public final void onDismiss() {
    }

    @Override // dz2
    public final void q() {
    }

    @Override // dz2
    public final void r() {
    }

    @Override // dz2
    public final void A(TLRPC.Document document) {
    }

    @Override // dz2
    public final void D(TLRPC.Document document) {
    }

    @Override // vb1
    public final void F0(wp7 wp7Var) {
    }

    @Override // dz2
    public final void G(TLRPC.Document document) {
    }

    @Override // dz2
    public final void K(iia iiaVar) {
    }

    @Override // dz2
    public final void S(String str) {
    }

    @Override // dz2
    public final void m(String str) {
    }

    @Override // dz2
    public final void n(TLRPC.Document document) {
    }

    @Override // atc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // atc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // atc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // atc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // dz2
    public final void p(TLRPC.Document document) {
    }

    @Override // dz2
    public final void s(TLRPC.Document document) {
    }

    @Override // dz2
    public final void w(String str) {
    }

    @Override // dz2
    public final void L(Object obj, Object obj2) {
    }

    @Override // dz2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // atc
    public final void onError(ctc ctcVar, Exception exc) {
    }

    @Override // dz2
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

    public qd(kv2 kv2Var, int i) {
        this.a = (byte) 20;
        raf.h(kv2Var);
        this.c = kv2Var;
        this.b = i;
    }

    public qd(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.c = new m88(8);
                break;
            case 18:
                this.c = new pqc();
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    public qd(int[] iArr, int i) {
        this.a = (byte) 17;
        this.b = i;
        hv5 hv5Var = hv5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            hv5Var = new hv5(copyOf, copyOf.length);
        }
        this.c = hv5Var;
    }

    public /* synthetic */ qd(byte b, boolean z) {
        this.a = b;
    }

    public qd(led ledVar) {
        this.a = (byte) 19;
        this.c = ledVar;
        this.b = 20;
    }

    @Override // dz2
    public final void i(CharSequence charSequence, String str, nx1 nx1Var) {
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

    @Override // atc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // dz2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // dz2
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

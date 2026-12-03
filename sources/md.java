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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class md implements ny2, klc, lb1, wk0, nta {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public md(int i, byte b) {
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
                    pf6.i("The max pool size must be > 0");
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

    @Override // ny2
    public final boolean A() {
        return false;
    }

    @Override // ny2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // ny2
    public final String D(boolean z) {
        return null;
    }

    @Override // wk0
    public final wb6 F(lx6 lx6Var) {
        wb6 F = ((wk0) this.c).F(lx6Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new wt4(this, (byte) 3));
    }

    @Override // ny2
    public final boolean H() {
        return false;
    }

    @Override // lb1
    public final boolean I(String str, eb1 eb1Var) {
        return false;
    }

    @Override // ny2
    public final dy5 J(ViewGroup viewGroup) {
        dy5 I = dy5.I(viewGroup, null, new View(((p82) this.c).getContext()));
        final byte b = 0;
        I.s = (short) 0;
        I.t = false;
        String M0 = qf6.M0(2131745983, null);
        final int i = this.b;
        I.b(R.drawable.msg_replace, M0, new Runnable(this) { // from class: a82
            public final /* synthetic */ md b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i2 = i;
                md mdVar = this.b;
                switch (b2) {
                    case 0:
                        ((p82) mdVar.c).r0(i2);
                        break;
                    default:
                        ((p82) mdVar.c).v0(i2, null);
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_delete, qf6.M0(2131751555, null), new Runnable(this) { // from class: a82
            public final /* synthetic */ md b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i2 = i;
                md mdVar = this.b;
                switch (b22) {
                    case 0:
                        ((p82) mdVar.c).r0(i2);
                        break;
                    default:
                        ((p82) mdVar.c).v0(i2, null);
                        break;
                }
            }
        }, true);
        return I;
    }

    @Override // ny2
    public final boolean M() {
        return false;
    }

    @Override // wk0
    public final wb6 O(byte[] bArr) {
        return e4.o(((wk0) this.c).O(bArr), new wt4(this, (byte) 3));
    }

    @Override // ny2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ny2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ny2
    public final boolean U() {
        return true;
    }

    @Override // lb1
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

    @Override // ny2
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

    @Override // ny2
    public final boolean b() {
        return false;
    }

    public final rd b0() {
        yc ycVar = (yc) this.c;
        ContextThemeWrapper contextThemeWrapper = ycVar.a;
        rd rdVar = new rd(contextThemeWrapper, this.b);
        View view = ycVar.e;
        bd bdVar = rdVar.f;
        if (view != null) {
            bdVar.r = view;
        } else {
            CharSequence charSequence = ycVar.d;
            if (charSequence != null) {
                bdVar.d = charSequence;
                TextView textView = bdVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = ycVar.c;
            if (drawable != null) {
                bdVar.n = drawable;
                ImageView imageView = bdVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    bdVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = ycVar.f;
        if (charSequence2 != null) {
            kk0 kk0Var = ycVar.g;
            bdVar.getClass();
            Message obtainMessage = kk0Var != null ? bdVar.z.obtainMessage(-2, kk0Var) : null;
            bdVar.j = charSequence2;
            bdVar.k = obtainMessage;
        }
        if (ycVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) ycVar.b.inflate(bdVar.v, (ViewGroup) null);
            int i = ycVar.l ? bdVar.w : bdVar.x;
            ListAdapter listAdapter = ycVar.i;
            if (listAdapter == null) {
                listAdapter = new ad(contextThemeWrapper, i, android.R.id.text1, null);
            }
            bdVar.s = listAdapter;
            bdVar.t = ycVar.m;
            if (ycVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new xc(ycVar, bdVar));
            }
            if (ycVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            bdVar.e = alertController$RecycleListView;
        }
        View view2 = ycVar.k;
        if (view2 != null) {
            bdVar.f = view2;
            bdVar.g = false;
        }
        rdVar.setCancelable(true);
        rdVar.setCanceledOnTouchOutside(true);
        rdVar.setOnCancelListener(null);
        rdVar.setOnDismissListener(null);
        f67 f67Var = ycVar.h;
        if (f67Var != null) {
            rdVar.setOnKeyListener(f67Var);
        }
        return rdVar;
    }

    @Override // ny2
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
                return new dc8(new qu3());
            }
            if (i == 27) {
                if (m0(4)) {
                    return null;
                }
                return new dc8(new ai5(new z4a(k0(d39Var), (byte) 0), m0(1), m0(8)));
            }
            if (i == 36) {
                return new dc8(new ci5(new z4a(k0(d39Var), (byte) 0)));
            }
            if (i == 45) {
                return new dc8(new gm7());
            }
            if (i == 89) {
                return new dc8(new qu3((List) d39Var.d));
            }
            if (i == 172) {
                return new dc8(new g4(str, d39Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new x3a(new oo3("application/vnd.dvb.ait", (byte) 24));
            }
            if (i != 138) {
                if (i == 139) {
                    return new dc8(new au3(str, d39Var.a(), 5408));
                }
                switch (i) {
                    case 15:
                        if (m0(2)) {
                            return null;
                        }
                        return new dc8(new mb(d39Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new dc8(new xh5(new z4a(k0(d39Var), (byte) 1)));
                    case 17:
                        if (m0(2)) {
                            return null;
                        }
                        return new dc8(new p36(str, d39Var.a()));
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
                                        return new x3a(new oo3("application/x-scte35", (byte) 24));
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
            return new dc8(new au3(str, d39Var.a(), TLObject.FLAG_12));
        }
        return new dc8(new uh5(new z4a(k0(d39Var), (byte) 1), "video/mp2t"));
    }

    @Override // ny2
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

    @Override // ny2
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

    @Override // ny2
    public final boolean f() {
        return false;
    }

    public final void f0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = e0();
        }
    }

    @Override // ny2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    public final byte g0(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    @Override // ny2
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

    @Override // ny2
    public final boolean i() {
        return false;
    }

    public final long i0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        pf6.g(this.b, ep9.l(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override // ny2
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
                        byte[] bArr = jm2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    dr4 dr4Var = new dr4();
                    dr4Var.s = jk7.n(str);
                    dr4Var.d = y;
                    dr4Var.S = i;
                    dr4Var.v = list;
                    arrayList.add(new er4(dr4Var));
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

    @Override // ny2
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
        pl.e3(new ot((Object) this, this.b, i, (byte) 10));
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

    public final long q0(cd3 cd3Var) {
        d38 d38Var = (d38) this.c;
        int i = 0;
        cd3Var.d(d38Var.a, 0, 1, false);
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
        cd3Var.d(d38Var.a, 1, i4, false);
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

    @Override // ny2
    public final boolean t() {
        return true;
    }

    public final String toString() {
        switch (this.a) {
            case 19:
                gs5 gs5Var = (gs5) this.c;
                int i = gs5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(hic.f0(gs5Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + hic.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override // lb1
    public final void w(String str) {
        String c = l11.c(str);
        if (TextUtils.isEmpty(c)) {
            pl.e3(new sk6((byte) 17));
        } else {
            ah7.s1(this.b).a2().a(c, null, new q05((e) this.c, (byte) 1));
        }
    }

    @Override // ny2
    public final u87 x() {
        return null;
    }

    @Override // ny2
    public final boolean y() {
        return false;
    }

    @Override // klc
    public final void onRenderedFirstFrame() {
    }

    @Override // ny2
    public final void N() {
    }

    @Override // ny2
    public final void P() {
    }

    @Override // lb1
    public final void onDismiss() {
    }

    @Override // ny2
    public final void p() {
    }

    @Override // ny2
    public final void q() {
    }

    @Override // ny2
    public final void C(TLRPC.Document document) {
    }

    @Override // ny2
    public final void G(TLRPC.Document document) {
    }

    @Override // ny2
    public final void K(wca wcaVar) {
    }

    @Override // ny2
    public final void S(String str) {
    }

    @Override // ny2
    public final void l(String str) {
    }

    @Override // ny2
    public final void m(TLRPC.Document document) {
    }

    @Override // ny2
    public final void o(TLRPC.Document document) {
    }

    @Override // klc
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    @Override // klc
    public final void onSeekFinished(ck ckVar) {
    }

    @Override // klc
    public final void onSeekStarted(ck ckVar) {
    }

    @Override // klc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // ny2
    public final void r(TLRPC.Document document) {
    }

    @Override // ny2
    public final void v(String str) {
    }

    @Override // lb1
    public final void v0(hm7 hm7Var) {
    }

    @Override // ny2
    public final void z(TLRPC.Document document) {
    }

    @Override // ny2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ny2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // klc
    public final void onError(mlc mlcVar, Exception exc) {
    }

    @Override // ny2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    public /* synthetic */ md(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ md(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public md(su2 su2Var, int i) {
        this.a = (byte) 22;
        u2f.h(su2Var);
        this.c = su2Var;
        this.b = i;
    }

    public md(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.c = new wq3[2];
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

    public md(int[] iArr, int i) {
        this.a = (byte) 19;
        this.b = i;
        gs5 gs5Var = gs5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            gs5Var = new gs5(copyOf, copyOf.length);
        }
        this.c = gs5Var;
    }

    @Override // ny2
    public final void E(CharSequence charSequence, String str, uy1 uy1Var) {
    }

    public /* synthetic */ md(byte b, boolean z) {
        this.a = b;
    }

    public md(p6d p6dVar) {
        this.a = (byte) 21;
        this.c = p6dVar;
        this.b = 20;
    }

    public md(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.c = context;
                this.b = -1;
                break;
            default:
                int e = rd.e(context, 0);
                this.c = new yc(new ContextThemeWrapper(context, rd.e(context, e)));
                this.b = e;
                break;
        }
    }

    @Override // klc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // ny2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ny2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

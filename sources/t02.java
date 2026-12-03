// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public wr1 F;
    public uc4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final ap1 f;
    public fd4 h;
    public final dd4 n;
    public bw1 r;
    public s87 s;
    public long w;
    public boolean x;
    public String y;

    public t02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new ap1(this, (byte) 20);
        this.n = new dd4();
        this.a = lka.b1;
    }

    public final void a(s87 s87Var, String str, String str2, String str3, boolean z) {
        s87 s87Var2 = s87Var;
        long[] g = (s87Var2 == null || s87.B0(s87Var2.k) != this.w) ? null : g(s87Var);
        if (g == null) {
            return;
        }
        long j = s87Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        zl6 zl6Var = this.r.P6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < zl6Var.m(); i3++) {
            n87 n87Var = (n87) zl6Var.n(i3);
            if (!n87Var.d.isEmpty() && ((s87) n87Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(n87Var));
            }
        }
        TLRPC.Chat M0 = yg7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        rz0 rz0Var = this.r.Cb;
        yc4 yc4Var = new yc4(j3, j2, i2, str, str2, str4, rz0Var != null ? rz0Var.a(i2, j) : null, vc4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            yc4Var.k = this.w;
            yc4Var.l = s87Var2.e1();
        }
        if (!z) {
            s87Var2 = null;
        }
        this.s = s87Var2;
        fd4 fd4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        fd4Var.a(yc4Var, equals, z2);
        vc4.c(this.r.getCurrentAccount(), yc4Var, str3);
        h(100L);
    }

    public final void b(final s87 s87Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = xre.b(str, str != null && k11.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            dd4 dd4Var = this.n;
            if (str == null || !str.equals(dd4Var.a) || uptimeMillis - dd4Var.b >= 1000) {
                dd4Var.a = str;
                dd4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = k11.C(Uri.parse(str)).toString();
                    aj2 aj2Var = vc4.g;
                    Runnable runnable = new Runnable(this) { // from class: r02
                        public final /* synthetic */ t02 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(s87Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(s87Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    aj2Var.b = str;
                    aj2Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(s87Var, "open_link", b3, null, false);
                    return;
                }
                aj2 aj2Var2 = vc4.g;
                Runnable runnable2 = new Runnable(this) { // from class: r02
                    public final /* synthetic */ t02 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(s87Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(s87Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                aj2Var2.b = str;
                aj2Var2.c = runnable2;
            }
        }
    }

    public final void c(bw1 bw1Var, long j, ViewGroup viewGroup, wr1 wr1Var) {
        this.r = bw1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = wr1Var;
        this.h = new fd4(new xt3((byte) 23), new pc4(vc4.i(bw1Var.getCurrentAccount()), (byte) 0));
        boolean V = ne2.V(bw1Var.e);
        this.x = V;
        String str = j == xgc.h(bw1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? lhc.v(bw1Var.i()) ? "bot" : "chat" : V ? "channel" : bw1Var.v4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.G = new uc4(bw1Var.getCurrentAccount(), this.y);
    }

    public final int d(n87 n87Var) {
        ArrayList arrayList = n87Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((s87) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [ld2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long e1;
        n87 n87Var;
        ld2 ld2Var;
        n87 n87Var2;
        int i3;
        n87 n87Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        ld2 ld2Var2;
        if (this.E == null || this.F == null || this.G == null) {
            return;
        }
        bw1 bw1Var = this.r;
        long[] jArr = null;
        if (bw1Var.Cb != null) {
            int currentAccount = bw1Var.getCurrentAccount();
            bw1 bw1Var2 = this.r;
            rz0 rz0Var = bw1Var2.Cb;
            if (vc4.a.a.get(Integer.valueOf(currentAccount)) != bw1Var2 || vc4.c > rz0Var.b) {
                this.r.Cb = null;
            }
        }
        LongSparseArray longSparseArray2 = this.e;
        longSparseArray2.clear();
        int childCount = this.F.getChildCount();
        char c = 0;
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = this.F.getChildAt(i8);
            ?? r9 = childAt instanceof ld2 ? (ld2) childAt : jArr;
            s87 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || s87.B0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.E;
                RectF rectF = this.d;
                if (yoc.c(childAt, viewGroup, rectF)) {
                    long j = messageObject.k.grouped_id;
                    if (j != 0) {
                        view = childAt;
                        e1 = j;
                        f = 0.0f;
                        b = 1;
                    } else {
                        f = 0.0f;
                        view = childAt;
                        b = 1;
                        e1 = messageObject.e1();
                    }
                    s02 s02Var = (s02) longSparseArray2.get(e1);
                    if (s02Var == null) {
                        long e12 = j != 0 ? j : messageObject.e1();
                        s02 s02Var2 = new s02();
                        longSparseArray2.put(e12, s02Var2);
                        s02Var2.a.set(rectF);
                        s02Var2.c = j;
                        s02Var2.d = g[c];
                        s02Var2.e = messageObject.e1();
                        s02Var = s02Var2;
                    }
                    HashMap hashMap = s02Var.j;
                    s02Var.a.union(rectF);
                    s02Var.f = (int) Math.min(s02Var.f, g[b]);
                    n87 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    k87 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (s02Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            zl6 zl6Var = this.r.P6;
                            int i9 = 0;
                            ld2 ld2Var3 = r9;
                            while (i9 < zl6Var.m()) {
                                n87 n87Var4 = (n87) zl6Var.n(i9);
                                if (arrayList.contains(n87Var4) || n87Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    ld2Var2 = ld2Var3;
                                } else {
                                    i7 = childCount;
                                    ld2Var2 = ld2Var3;
                                    if (((s87) n87Var4.d.get(0)).k.grouped_id == s02Var.c) {
                                        arrayList.add(n87Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                ld2Var3 = ld2Var2;
                            }
                            i = childCount;
                            ld2Var = ld2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            s02Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new h01(this, b));
                                s02Var.f = Math.min(s02Var.f, d((n87) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((n87) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i12 = size;
                                        float f4 = ((k87) obj2).s;
                                        if (f4 > f) {
                                            f3 = f4;
                                        }
                                        size = i12;
                                    }
                                }
                                int size3 = arrayList.size();
                                int i13 = 0;
                                while (i13 < size3) {
                                    Object obj3 = arrayList.get(i13);
                                    i13++;
                                    n87 n87Var5 = (n87) obj3;
                                    int length = s02Var.i.length;
                                    hashMap.put(n87Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = n87Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        n87Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(s02Var.i, length + 1);
                                        s02Var.i = copyOf;
                                        s87 s87Var = (s87) n87Var5.d.get(0);
                                        if (s87Var.U2() || s87Var.I3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize x = pe4.x(s87Var.p0, ol.Z0(false), false, null, false);
                                            f2 = ((x == null || (i5 = x.w) <= 0 || (i6 = x.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        n87Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i14 = 0;
                                    while (i14 < size4) {
                                        Object obj4 = arrayList3.get(i14);
                                        i14++;
                                        int i15 = ((k87) obj4).d + length;
                                        float[] fArr2 = s02Var.i;
                                        int i16 = size4;
                                        if (i15 >= fArr2.length) {
                                            s02Var.i = Arrays.copyOf(fArr2, i15 + 1);
                                        }
                                        size4 = i16;
                                    }
                                    int size5 = arrayList3.size();
                                    int i17 = 0;
                                    while (i17 < size5) {
                                        Object obj5 = arrayList3.get(i17);
                                        i17++;
                                        k87 k87Var = (k87) obj5;
                                        int i18 = k87Var.c;
                                        int i19 = size5;
                                        while (true) {
                                            if (i18 <= k87Var.d) {
                                                float[] fArr3 = s02Var.i;
                                                int i20 = length + i18;
                                                float f5 = fArr3[i20];
                                                int i21 = i17;
                                                float f6 = k87Var.f;
                                                float f7 = k87Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i20] = Math.max(f5, (f7 * f6) / ((r2 - k87Var.c) + 1));
                                                i18++;
                                                i17 = i21;
                                            }
                                        }
                                        size5 = i19;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = n87Var3;
                                    i8 = i4;
                                }
                            }
                            n87Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            n87Var = currentMessagesGroup;
                            i2 = i8;
                            ld2Var = r9;
                        }
                        if (n87Var == null) {
                            int e13 = messageObject.e1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    n87Var2 = null;
                                    break;
                                }
                                n87 n87Var6 = (n87) it.next();
                                ArrayList arrayList4 = n87Var6.d;
                                int size6 = arrayList4.size();
                                int i22 = 0;
                                while (i22 < size6) {
                                    Object obj6 = arrayList4.get(i22);
                                    i22++;
                                    if (((s87) obj6).e1() == e13) {
                                        n87Var2 = n87Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            n87Var2 = n87Var;
                        }
                        Integer num = n87Var2 != null ? (Integer) hashMap.get(n87Var2) : null;
                        if (num != null && (currentPosition != null || n87Var2.e.isEmpty())) {
                            ImageReceiver photoImage = ld2Var.getPhotoImage();
                            boolean z = !n87Var2.i && !messageObject.U2() && !messageObject.I3() && photoImage.O0 > f && photoImage.M0 >= f && photoImage.x() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.M0;
                            }
                            s02Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.O0 + f8 : rectF.bottom);
                            s02Var.g = Math.min(s02Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            s02Var.h = Math.max(s02Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
                        }
                        i8 = i2 + 1;
                        childCount = i;
                        jArr = null;
                        c = 0;
                    }
                }
            }
            i = childCount;
            i2 = i8;
            i8 = i2 + 1;
            childCount = i;
            jArr = null;
            c = 0;
        }
        ArrayList arrayList5 = new ArrayList();
        int i23 = 0;
        while (i23 < longSparseArray2.size()) {
            s02 s02Var3 = (s02) longSparseArray2.valueAt(i23);
            int i24 = s02Var3.h;
            RectF rectF2 = s02Var3.a;
            if (i24 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = s02Var3.b;
                float f11 = rectF3.top;
                float f12 = rectF3.bottom;
                float[] fArr4 = s02Var3.i;
                int i25 = s02Var3.g;
                longSparseArray = longSparseArray2;
                float f13 = 0.0f;
                float f14 = 0.0f;
                float f15 = 0.0f;
                for (int i26 = 0; i26 < fArr4.length; i26++) {
                    if (i26 < i25) {
                        f14 += fArr4[i26];
                    } else if (i26 > i24) {
                        f15 += fArr4[i26];
                    } else {
                        f13 += fArr4[i26];
                    }
                }
                float f16 = f13 > 0.0f ? (f12 - f11) / f13 : 0.0f;
                float[] fArr5 = {Math.min(f9, f11 - (f14 * f16)), Math.max(f10, (f15 * f16) + f12)};
                rectF2.top = fArr5[0];
                rectF2.bottom = fArr5[1];
            } else {
                longSparseArray = longSparseArray2;
            }
            long j2 = s02Var3.d;
            int i27 = s02Var3.f;
            long j3 = s02Var3.c;
            float f17 = rectF2.top;
            float f18 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f19 = rectF4.top;
            float f20 = rectF4.bottom;
            rz0 rz0Var2 = this.r.Cb;
            xc4 a = xre.a(j2, i27, j3, f17, f18, f19, f20, rz0Var2 != null ? rz0Var2.a(i27, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = s02Var3.e;
                }
                arrayList5.add(a);
            }
            i23++;
            longSparseArray2 = longSparseArray;
        }
        this.G.a.d(arrayList5);
        if (this.a) {
            invalidate();
        }
    }

    public final void f() {
        uc4 uc4Var = this.G;
        if (uc4Var != null) {
            uc4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(s87 s87Var) {
        long j;
        TLRPC.MessageFwdHeader messageFwdHeader = s87Var.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if (peer instanceof TLRPC.TL_peerChannel) {
                j = peer.channel_id;
                if (s87Var.e1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int e1 = s87Var.e1();
                    int i = messageFwdHeader != null ? messageFwdHeader.channel_post : 0;
                    if (z) {
                        return new long[]{j2, e1};
                    }
                    if (j != 0 && i != 0) {
                        return new long[]{-j, i};
                    }
                }
                return null;
            }
        }
        j = 0;
        if (s87Var.e1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        ol.e3(this.f, j);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.J = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
        this.J.addOnGlobalLayoutListener(this);
        this.J.addOnScrollChangedListener(this);
        h(100L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.J;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.J.removeOnPreDrawListener(this);
            this.J.removeOnGlobalLayoutListener(this);
            this.J.removeOnScrollChangedListener(this);
        }
        this.J = null;
        ol.r(this.f);
        this.I = false;
        uc4 uc4Var = this.G;
        if (uc4Var != null) {
            uc4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, wtb.Im);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((s02) longSparseArray.valueAt(i)).a, wtb.Jm);
            i++;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.H = true;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = this.b;
        this.c.set(rectF.left, rectF.top, getMeasuredWidth() - rectF.right, getMeasuredHeight() - rectF.bottom);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (!this.H) {
            return true;
        }
        e();
        this.H = false;
        if (this.e.size() <= 0) {
            return true;
        }
        h(100L);
        return true;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        this.H = true;
    }
}

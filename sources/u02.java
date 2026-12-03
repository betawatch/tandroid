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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class u02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public xr1 F;
    public vc4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final cp1 f;
    public gd4 h;
    public final ed4 n;
    public cw1 r;
    public u87 s;
    public long w;
    public boolean x;
    public String y;

    public u02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new cp1(this, (byte) 20);
        this.n = new ed4();
        this.a = mka.b1;
    }

    public final void a(u87 u87Var, String str, String str2, String str3, boolean z) {
        u87 u87Var2 = u87Var;
        long[] g = (u87Var2 == null || u87.B0(u87Var2.k) != this.w) ? null : g(u87Var);
        if (g == null) {
            return;
        }
        long j = u87Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        bm6 bm6Var = this.r.P6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < bm6Var.m(); i3++) {
            p87 p87Var = (p87) bm6Var.n(i3);
            if (!p87Var.d.isEmpty() && ((u87) p87Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(p87Var));
            }
        }
        TLRPC.Chat M0 = ah7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        sz0 sz0Var = this.r.Cb;
        zc4 zc4Var = new zc4(j3, j2, i2, str, str2, str4, sz0Var != null ? sz0Var.a(i2, j) : null, wc4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            zc4Var.k = this.w;
            zc4Var.l = u87Var2.f1();
        }
        if (!z) {
            u87Var2 = null;
        }
        this.s = u87Var2;
        gd4 gd4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        gd4Var.a(zc4Var, equals, z2);
        wc4.c(this.r.getCurrentAccount(), zc4Var, str3);
        h(100L);
    }

    public final void b(final u87 u87Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = xre.b(str, str != null && l11.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            ed4 ed4Var = this.n;
            if (str == null || !str.equals(ed4Var.a) || uptimeMillis - ed4Var.b >= 1000) {
                ed4Var.a = str;
                ed4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = l11.C(Uri.parse(str)).toString();
                    bj2 bj2Var = wc4.g;
                    Runnable runnable = new Runnable(this) { // from class: s02
                        public final /* synthetic */ u02 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(u87Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(u87Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    bj2Var.b = str;
                    bj2Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(u87Var, "open_link", b3, null, false);
                    return;
                }
                bj2 bj2Var2 = wc4.g;
                Runnable runnable2 = new Runnable(this) { // from class: s02
                    public final /* synthetic */ u02 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(u87Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(u87Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                bj2Var2.b = str;
                bj2Var2.c = runnable2;
            }
        }
    }

    public final void c(cw1 cw1Var, long j, ViewGroup viewGroup, xr1 xr1Var) {
        this.r = cw1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = xr1Var;
        this.h = new gd4(new yt3((byte) 23), new qc4(wc4.i(cw1Var.getCurrentAccount()), (byte) 0));
        boolean V = oe2.V(cw1Var.e);
        this.x = V;
        String str = j == ygc.h(cw1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? mhc.v(cw1Var.i()) ? "bot" : "chat" : V ? "channel" : cw1Var.v4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.G = new vc4(cw1Var.getCurrentAccount(), this.y);
    }

    public final int d(p87 p87Var) {
        ArrayList arrayList = p87Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((u87) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [md2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long f1;
        p87 p87Var;
        md2 md2Var;
        p87 p87Var2;
        int i3;
        p87 p87Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        md2 md2Var2;
        if (this.E == null || this.F == null || this.G == null) {
            return;
        }
        cw1 cw1Var = this.r;
        long[] jArr = null;
        if (cw1Var.Cb != null) {
            int currentAccount = cw1Var.getCurrentAccount();
            cw1 cw1Var2 = this.r;
            sz0 sz0Var = cw1Var2.Cb;
            if (wc4.a.a.get(Integer.valueOf(currentAccount)) != cw1Var2 || wc4.c > sz0Var.b) {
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
            ?? r9 = childAt instanceof md2 ? (md2) childAt : jArr;
            u87 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || u87.B0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.E;
                RectF rectF = this.d;
                if (zoc.c(childAt, viewGroup, rectF)) {
                    long j = messageObject.k.grouped_id;
                    if (j != 0) {
                        view = childAt;
                        f1 = j;
                        f = 0.0f;
                        b = 1;
                    } else {
                        f = 0.0f;
                        view = childAt;
                        b = 1;
                        f1 = messageObject.f1();
                    }
                    t02 t02Var = (t02) longSparseArray2.get(f1);
                    if (t02Var == null) {
                        long f12 = j != 0 ? j : messageObject.f1();
                        t02 t02Var2 = new t02();
                        longSparseArray2.put(f12, t02Var2);
                        t02Var2.a.set(rectF);
                        t02Var2.c = j;
                        t02Var2.d = g[c];
                        t02Var2.e = messageObject.f1();
                        t02Var = t02Var2;
                    }
                    HashMap hashMap = t02Var.j;
                    t02Var.a.union(rectF);
                    t02Var.f = (int) Math.min(t02Var.f, g[b]);
                    p87 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    m87 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (t02Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            bm6 bm6Var = this.r.P6;
                            int i9 = 0;
                            md2 md2Var3 = r9;
                            while (i9 < bm6Var.m()) {
                                p87 p87Var4 = (p87) bm6Var.n(i9);
                                if (arrayList.contains(p87Var4) || p87Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    md2Var2 = md2Var3;
                                } else {
                                    i7 = childCount;
                                    md2Var2 = md2Var3;
                                    if (((u87) p87Var4.d.get(0)).k.grouped_id == t02Var.c) {
                                        arrayList.add(p87Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                md2Var3 = md2Var2;
                            }
                            i = childCount;
                            md2Var = md2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            t02Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new i01(this, b));
                                t02Var.f = Math.min(t02Var.f, d((p87) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((p87) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i12 = size;
                                        float f4 = ((m87) obj2).s;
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
                                    p87 p87Var5 = (p87) obj3;
                                    int length = t02Var.i.length;
                                    hashMap.put(p87Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = p87Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        p87Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(t02Var.i, length + 1);
                                        t02Var.i = copyOf;
                                        u87 u87Var = (u87) p87Var5.d.get(0);
                                        if (u87Var.V2() || u87Var.J3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize x = qe4.x(u87Var.p0, pl.Z0(false), false, null, false);
                                            f2 = ((x == null || (i5 = x.w) <= 0 || (i6 = x.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        p87Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i14 = 0;
                                    while (i14 < size4) {
                                        Object obj4 = arrayList3.get(i14);
                                        i14++;
                                        int i15 = ((m87) obj4).d + length;
                                        float[] fArr2 = t02Var.i;
                                        int i16 = size4;
                                        if (i15 >= fArr2.length) {
                                            t02Var.i = Arrays.copyOf(fArr2, i15 + 1);
                                        }
                                        size4 = i16;
                                    }
                                    int size5 = arrayList3.size();
                                    int i17 = 0;
                                    while (i17 < size5) {
                                        Object obj5 = arrayList3.get(i17);
                                        i17++;
                                        m87 m87Var = (m87) obj5;
                                        int i18 = m87Var.c;
                                        int i19 = size5;
                                        while (true) {
                                            if (i18 <= m87Var.d) {
                                                float[] fArr3 = t02Var.i;
                                                int i20 = length + i18;
                                                float f5 = fArr3[i20];
                                                int i21 = i17;
                                                float f6 = m87Var.f;
                                                float f7 = m87Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i20] = Math.max(f5, (f7 * f6) / ((r2 - m87Var.c) + 1));
                                                i18++;
                                                i17 = i21;
                                            }
                                        }
                                        size5 = i19;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = p87Var3;
                                    i8 = i4;
                                }
                            }
                            p87Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            p87Var = currentMessagesGroup;
                            i2 = i8;
                            md2Var = r9;
                        }
                        if (p87Var == null) {
                            int f13 = messageObject.f1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    p87Var2 = null;
                                    break;
                                }
                                p87 p87Var6 = (p87) it.next();
                                ArrayList arrayList4 = p87Var6.d;
                                int size6 = arrayList4.size();
                                int i22 = 0;
                                while (i22 < size6) {
                                    Object obj6 = arrayList4.get(i22);
                                    i22++;
                                    if (((u87) obj6).f1() == f13) {
                                        p87Var2 = p87Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            p87Var2 = p87Var;
                        }
                        Integer num = p87Var2 != null ? (Integer) hashMap.get(p87Var2) : null;
                        if (num != null && (currentPosition != null || p87Var2.e.isEmpty())) {
                            ImageReceiver photoImage = md2Var.getPhotoImage();
                            boolean z = !p87Var2.i && !messageObject.V2() && !messageObject.J3() && photoImage.O0 > f && photoImage.M0 >= f && photoImage.x() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.M0;
                            }
                            t02Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.O0 + f8 : rectF.bottom);
                            t02Var.g = Math.min(t02Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            t02Var.h = Math.max(t02Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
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
            t02 t02Var3 = (t02) longSparseArray2.valueAt(i23);
            int i24 = t02Var3.h;
            RectF rectF2 = t02Var3.a;
            if (i24 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = t02Var3.b;
                float f11 = rectF3.top;
                float f14 = rectF3.bottom;
                float[] fArr4 = t02Var3.i;
                int i25 = t02Var3.g;
                longSparseArray = longSparseArray2;
                float f15 = 0.0f;
                float f16 = 0.0f;
                float f17 = 0.0f;
                for (int i26 = 0; i26 < fArr4.length; i26++) {
                    if (i26 < i25) {
                        f16 += fArr4[i26];
                    } else if (i26 > i24) {
                        f17 += fArr4[i26];
                    } else {
                        f15 += fArr4[i26];
                    }
                }
                float f18 = f15 > 0.0f ? (f14 - f11) / f15 : 0.0f;
                float[] fArr5 = {Math.min(f9, f11 - (f16 * f18)), Math.max(f10, (f17 * f18) + f14)};
                rectF2.top = fArr5[0];
                rectF2.bottom = fArr5[1];
            } else {
                longSparseArray = longSparseArray2;
            }
            long j2 = t02Var3.d;
            int i27 = t02Var3.f;
            long j3 = t02Var3.c;
            float f19 = rectF2.top;
            float f20 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f21 = rectF4.top;
            float f22 = rectF4.bottom;
            sz0 sz0Var2 = this.r.Cb;
            yc4 a = xre.a(j2, i27, j3, f19, f20, f21, f22, sz0Var2 != null ? sz0Var2.a(i27, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = t02Var3.e;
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
        vc4 vc4Var = this.G;
        if (vc4Var != null) {
            vc4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(u87 u87Var) {
        long j;
        TLRPC.MessageFwdHeader messageFwdHeader = u87Var.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if (peer instanceof TLRPC.TL_peerChannel) {
                j = peer.channel_id;
                if (u87Var.f1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int f1 = u87Var.f1();
                    int i = messageFwdHeader != null ? messageFwdHeader.channel_post : 0;
                    if (z) {
                        return new long[]{j2, f1};
                    }
                    if (j != 0 && i != 0) {
                        return new long[]{-j, i};
                    }
                }
                return null;
            }
        }
        j = 0;
        if (u87Var.f1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        pl.f3(this.f, j);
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
        pl.r(this.f);
        this.I = false;
        vc4 vc4Var = this.G;
        if (vc4Var != null) {
            vc4Var.a.b(false);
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
            canvas.drawRect(((t02) longSparseArray.valueAt(i)).a, wtb.Jm);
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

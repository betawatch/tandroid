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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tz1 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public jr1 I;
    public mo6 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final ro1 f;
    public cd4 h;
    public final bd4 n;
    public wu1 r;
    public z77 s;
    public long w;
    public boolean x;
    public String y;

    public tz1(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new ro1(this, (byte) 22);
        this.n = new bd4();
        this.a = oia.c1;
    }

    public final void a(z77 z77Var, String str, String str2, String str3, boolean z) {
        z77 z77Var2 = z77Var;
        long[] g = (z77Var2 == null || z77.E0(z77Var2.k) != this.w) ? null : g(z77Var);
        if (g == null) {
            return;
        }
        long j = z77Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        bm6 bm6Var = this.r.U6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < bm6Var.m(); i3++) {
            u77 u77Var = (u77) bm6Var.n(i3);
            if (!u77Var.d.isEmpty() && ((z77) u77Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(u77Var));
            }
        }
        iqb O0 = gg7.w1(this.r.getCurrentAccount()).O0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (O0 != null && !O0.min) {
            j2 = O0.access_hash;
        }
        String str4 = this.y;
        yz0 yz0Var = this.r.Rb;
        vc4 vc4Var = new vc4(j3, j2, i2, str, str2, str4, yz0Var != null ? yz0Var.a(i2, j) : null, sc4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            vc4Var.k = this.w;
            vc4Var.l = z77Var2.j1();
        }
        if (!z) {
            z77Var2 = null;
        }
        this.s = z77Var2;
        cd4 cd4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.B0() || !PhotoViewer.q0().W0())) {
            z2 = false;
        }
        cd4Var.a(vc4Var, equals, z2);
        sc4.c(this.r.getCurrentAccount(), vc4Var, str3);
        h(100L);
    }

    public final void b(final z77 z77Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = twh.b(str, str != null && j4h.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            bd4 bd4Var = this.n;
            if (str == null || !str.equals(bd4Var.a) || uptimeMillis - bd4Var.b >= 1000) {
                bd4Var.a = str;
                bd4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = j4h.C(Uri.parse(str)).toString();
                    oj3 oj3Var = sc4.h;
                    Runnable runnable = new Runnable(this) { // from class: rz1
                        public final /* synthetic */ tz1 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(z77Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(z77Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    oj3Var.b = str;
                    oj3Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(z77Var, "open_link", b3, null, false);
                    return;
                }
                oj3 oj3Var2 = sc4.h;
                Runnable runnable2 = new Runnable(this) { // from class: rz1
                    public final /* synthetic */ tz1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(z77Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(z77Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                oj3Var2.b = str;
                oj3Var2.c = runnable2;
            }
        }
    }

    public final void c(wu1 wu1Var, long j, ViewGroup viewGroup, jr1 jr1Var) {
        this.r = wu1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = jr1Var;
        this.h = new cd4(new lq3((byte) 27), new wb3(sc4.i(wu1Var.getCurrentAccount()), (byte) 1));
        boolean V = gd2.V(wu1Var.e);
        this.x = V;
        String str = j == zhf.h(wu1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? iif.v(wu1Var.h()) ? "bot" : "chat" : V ? "channel" : wu1Var.z4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.J = new mo6(wu1Var.getCurrentAccount(), this.y);
    }

    public final int d(u77 u77Var) {
        ArrayList arrayList = u77Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((z77) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [hc2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long j1;
        u77 u77Var;
        hc2 hc2Var;
        u77 u77Var2;
        int i3;
        u77 u77Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        hc2 hc2Var2;
        if (this.H == null || this.I == null || this.J == null) {
            return;
        }
        wu1 wu1Var = this.r;
        long[] jArr = null;
        if (wu1Var.Rb != null) {
            int currentAccount = wu1Var.getCurrentAccount();
            wu1 wu1Var2 = this.r;
            yz0 yz0Var = wu1Var2.Rb;
            if (sc4.a.a.get(Integer.valueOf(currentAccount)) != wu1Var2 || sc4.c > yz0Var.b) {
                this.r.Rb = null;
            }
        }
        LongSparseArray longSparseArray2 = this.e;
        longSparseArray2.clear();
        int childCount = this.I.getChildCount();
        char c = 0;
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = this.I.getChildAt(i8);
            ?? r9 = childAt instanceof hc2 ? (hc2) childAt : jArr;
            z77 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || z77.E0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.H;
                RectF rectF = this.d;
                if (xrf.c(childAt, viewGroup, rectF)) {
                    long j = messageObject.k.grouped_id;
                    if (j != 0) {
                        view = childAt;
                        j1 = j;
                        f = 0.0f;
                        b = 1;
                    } else {
                        f = 0.0f;
                        view = childAt;
                        b = 1;
                        j1 = messageObject.j1();
                    }
                    sz1 sz1Var = (sz1) longSparseArray2.get(j1);
                    if (sz1Var == null) {
                        long j12 = j != 0 ? j : messageObject.j1();
                        sz1 sz1Var2 = new sz1();
                        longSparseArray2.put(j12, sz1Var2);
                        sz1Var2.a.set(rectF);
                        sz1Var2.c = j;
                        sz1Var2.d = g[c];
                        sz1Var2.e = messageObject.j1();
                        sz1Var = sz1Var2;
                    }
                    HashMap hashMap = sz1Var.j;
                    sz1Var.a.union(rectF);
                    sz1Var.f = (int) Math.min(sz1Var.f, g[b]);
                    u77 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    r77 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (sz1Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            bm6 bm6Var = this.r.U6;
                            int i9 = 0;
                            hc2 hc2Var3 = r9;
                            while (i9 < bm6Var.m()) {
                                u77 u77Var4 = (u77) bm6Var.n(i9);
                                if (arrayList.contains(u77Var4) || u77Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    hc2Var2 = hc2Var3;
                                } else {
                                    i7 = childCount;
                                    hc2Var2 = hc2Var3;
                                    if (((z77) u77Var4.d.get(0)).k.grouped_id == sz1Var.c) {
                                        arrayList.add(u77Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                hc2Var3 = hc2Var2;
                            }
                            i = childCount;
                            hc2Var = hc2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            sz1Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new q01(this, b));
                                sz1Var.f = Math.min(sz1Var.f, d((u77) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((u77) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i12 = size;
                                        float f4 = ((r77) obj2).s;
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
                                    u77 u77Var5 = (u77) obj3;
                                    int length = sz1Var.i.length;
                                    hashMap.put(u77Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = u77Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        u77Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(sz1Var.i, length + 1);
                                        sz1Var.i = copyOf;
                                        z77 z77Var = (z77) u77Var5.d.get(0);
                                        if (z77Var.i3() || z77Var.W3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize y = le4.y(z77Var.p0, pm.b1(false), false, null, false);
                                            f2 = ((y == null || (i5 = y.w) <= 0 || (i6 = y.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        u77Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i14 = 0;
                                    while (i14 < size4) {
                                        Object obj4 = arrayList3.get(i14);
                                        i14++;
                                        int i15 = ((r77) obj4).d + length;
                                        float[] fArr2 = sz1Var.i;
                                        int i16 = size4;
                                        if (i15 >= fArr2.length) {
                                            sz1Var.i = Arrays.copyOf(fArr2, i15 + 1);
                                        }
                                        size4 = i16;
                                    }
                                    int size5 = arrayList3.size();
                                    int i17 = 0;
                                    while (i17 < size5) {
                                        Object obj5 = arrayList3.get(i17);
                                        i17++;
                                        r77 r77Var = (r77) obj5;
                                        int i18 = r77Var.c;
                                        int i19 = size5;
                                        while (true) {
                                            if (i18 <= r77Var.d) {
                                                float[] fArr3 = sz1Var.i;
                                                int i20 = length + i18;
                                                float f5 = fArr3[i20];
                                                int i21 = i17;
                                                float f6 = r77Var.f;
                                                float f7 = r77Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i20] = Math.max(f5, (f7 * f6) / ((r2 - r77Var.c) + 1));
                                                i18++;
                                                i17 = i21;
                                            }
                                        }
                                        size5 = i19;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = u77Var3;
                                    i8 = i4;
                                }
                            }
                            u77Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            u77Var = currentMessagesGroup;
                            i2 = i8;
                            hc2Var = r9;
                        }
                        if (u77Var == null) {
                            int j13 = messageObject.j1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    u77Var2 = null;
                                    break;
                                }
                                u77 u77Var6 = (u77) it.next();
                                ArrayList arrayList4 = u77Var6.d;
                                int size6 = arrayList4.size();
                                int i22 = 0;
                                while (i22 < size6) {
                                    Object obj6 = arrayList4.get(i22);
                                    i22++;
                                    if (((z77) obj6).j1() == j13) {
                                        u77Var2 = u77Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            u77Var2 = u77Var;
                        }
                        Integer num = u77Var2 != null ? (Integer) hashMap.get(u77Var2) : null;
                        if (num != null && (currentPosition != null || u77Var2.e.isEmpty())) {
                            ImageReceiver photoImage = hc2Var.getPhotoImage();
                            boolean z = !u77Var2.i && !messageObject.i3() && !messageObject.W3() && photoImage.R0 > f && photoImage.P0 >= f && photoImage.w() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.P0;
                            }
                            sz1Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.R0 + f8 : rectF.bottom);
                            sz1Var.g = Math.min(sz1Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            sz1Var.h = Math.max(sz1Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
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
            sz1 sz1Var3 = (sz1) longSparseArray2.valueAt(i23);
            int i24 = sz1Var3.h;
            RectF rectF2 = sz1Var3.a;
            if (i24 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = sz1Var3.b;
                float f11 = rectF3.top;
                float f12 = rectF3.bottom;
                float[] fArr4 = sz1Var3.i;
                int i25 = sz1Var3.g;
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
            long j2 = sz1Var3.d;
            int i27 = sz1Var3.f;
            long j3 = sz1Var3.c;
            float f17 = rectF2.top;
            float f18 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f19 = rectF4.top;
            float f20 = rectF4.bottom;
            yz0 yz0Var2 = this.r.Rb;
            uc4 a = twh.a(j2, i27, j3, f17, f18, f19, f20, yz0Var2 != null ? yz0Var2.a(i27, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = sz1Var3.e;
                }
                arrayList5.add(a);
            }
            i23++;
            longSparseArray2 = longSparseArray;
        }
        ((ad4) this.J.c).d(arrayList5);
        if (this.a) {
            invalidate();
        }
    }

    public final void f() {
        mo6 mo6Var = this.J;
        if (mo6Var != null) {
            ((ad4) mo6Var.c).e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(z77 z77Var) {
        long j;
        jfc jfcVar = z77Var.k.fwd_from;
        if (jfcVar != null) {
            bnc bncVar = jfcVar.from_id;
            if (bncVar instanceof snc) {
                j = bncVar.channel_id;
                if (z77Var.j1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int j1 = z77Var.j1();
                    int i = jfcVar != null ? jfcVar.channel_post : 0;
                    if (z) {
                        return new long[]{j2, j1};
                    }
                    if (j != 0 && i != 0) {
                        return new long[]{-j, i};
                    }
                }
                return null;
            }
        }
        j = 0;
        if (z77Var.j1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.L) {
            return;
        }
        this.L = true;
        pm.i3(this.f, j);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.M = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
        this.M.addOnGlobalLayoutListener(this);
        this.M.addOnScrollChangedListener(this);
        h(100L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.M;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.M.removeOnPreDrawListener(this);
            this.M.removeOnGlobalLayoutListener(this);
            this.M.removeOnScrollChangedListener(this);
        }
        this.M = null;
        pm.r(this.f);
        this.L = false;
        mo6 mo6Var = this.J;
        if (mo6Var != null) {
            ((ad4) mo6Var.c).b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, ave.Am);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((sz1) longSparseArray.valueAt(i)).a, ave.Bm);
            i++;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.K = true;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = this.b;
        this.c.set(rectF.left, rectF.top, getMeasuredWidth() - rectF.right, getMeasuredHeight() - rectF.bottom);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (!this.K) {
            return true;
        }
        e();
        this.K = false;
        if (this.e.size() <= 0) {
            return true;
        }
        h(100L);
        return true;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        this.K = true;
    }
}

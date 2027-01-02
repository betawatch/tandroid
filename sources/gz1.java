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
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gz1 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public ViewGroup I;
    public hm6 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final ko1 f;
    public jb4 h;
    public final ib4 n;
    public ku1 r;
    public n57 s;
    public long w;
    public boolean x;
    public String y;

    public gz1(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new ko1(this, (byte) 22);
        this.n = new ib4();
        this.a = yda.c1;
    }

    public final void a(n57 n57Var, String str, String str2, String str3, boolean z) {
        n57 n57Var2 = n57Var;
        long[] g = (n57Var2 == null || n57.E0(n57Var2.k) != this.w) ? null : g(n57Var);
        if (g == null) {
            return;
        }
        long j = n57Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        xj6 xj6Var = this.r.U6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < xj6Var.m(); i3++) {
            i57 i57Var = (i57) xj6Var.n(i3);
            if (!i57Var.d.isEmpty() && ((n57) i57Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(i57Var));
            }
        }
        jlb O0 = rd7.w1(this.r.getCurrentAccount()).O0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (O0 != null && !O0.min) {
            j2 = O0.access_hash;
        }
        String str4 = this.y;
        tz0 tz0Var = this.r.Rb;
        db4 db4Var = new db4(j3, j2, i2, str, str2, str4, tz0Var != null ? tz0Var.a(i2, j) : null, ab4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            db4Var.k = this.w;
            db4Var.l = n57Var2.j1();
        }
        if (!z) {
            n57Var2 = null;
        }
        this.s = n57Var2;
        jb4 jb4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.D0() || !PhotoViewer.s0().W0())) {
            z2 = false;
        }
        jb4Var.a(db4Var, equals, z2);
        ab4.c(this.r.getCurrentAccount(), db4Var, str3);
        h(100L);
    }

    public final void b(final n57 n57Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = uwh.b(str, str != null && i4h.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            ib4 ib4Var = this.n;
            if (str == null || !str.equals(ib4Var.a) || uptimeMillis - ib4Var.b >= 1000) {
                ib4Var.a = str;
                ib4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = i4h.C(Uri.parse(str)).toString();
                    nf3 nf3Var = ab4.h;
                    Runnable runnable = new Runnable(this) { // from class: ez1
                        public final /* synthetic */ gz1 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(n57Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(n57Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    nf3Var.b = str;
                    nf3Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(n57Var, "open_link", b3, null, false);
                    return;
                }
                nf3 nf3Var2 = ab4.h;
                Runnable runnable2 = new Runnable(this) { // from class: ez1
                    public final /* synthetic */ gz1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(n57Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(n57Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                nf3Var2.b = str;
                nf3Var2.c = runnable2;
            }
        }
    }

    public final void c(ku1 ku1Var, long j, ViewGroup viewGroup, ViewGroup viewGroup2) {
        this.r = ku1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = viewGroup2;
        this.h = new jb4(new cp3((byte) 27), new ra3(ab4.i(ku1Var.getCurrentAccount()), (byte) 1));
        boolean V = lc2.V(ku1Var.e);
        this.x = V;
        String str = j == yhf.h(ku1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? hif.v(ku1Var.l()) ? "bot" : "chat" : V ? "channel" : ku1Var.z4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.J = new hm6(ku1Var.getCurrentAccount(), this.y);
    }

    public final int d(i57 i57Var) {
        ArrayList arrayList = i57Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((n57) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [nb2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long j1;
        i57 i57Var;
        nb2 nb2Var;
        i57 i57Var2;
        int i3;
        i57 i57Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        nb2 nb2Var2;
        if (this.H == null || this.I == null || this.J == null) {
            return;
        }
        ku1 ku1Var = this.r;
        long[] jArr = null;
        if (ku1Var.Rb != null) {
            int currentAccount = ku1Var.getCurrentAccount();
            ku1 ku1Var2 = this.r;
            tz0 tz0Var = ku1Var2.Rb;
            if (ab4.a.a.get(Integer.valueOf(currentAccount)) != ku1Var2 || ab4.c > tz0Var.b) {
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
            ?? r9 = childAt instanceof nb2 ? (nb2) childAt : jArr;
            n57 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || n57.E0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.H;
                RectF rectF = this.d;
                if (vrf.c(childAt, viewGroup, rectF)) {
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
                    fz1 fz1Var = (fz1) longSparseArray2.get(j1);
                    if (fz1Var == null) {
                        long j12 = j != 0 ? j : messageObject.j1();
                        fz1 fz1Var2 = new fz1();
                        longSparseArray2.put(j12, fz1Var2);
                        fz1Var2.a.set(rectF);
                        fz1Var2.c = j;
                        fz1Var2.d = g[c];
                        fz1Var2.e = messageObject.j1();
                        fz1Var = fz1Var2;
                    }
                    HashMap hashMap = fz1Var.j;
                    fz1Var.a.union(rectF);
                    fz1Var.f = (int) Math.min(fz1Var.f, g[b]);
                    i57 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    f57 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (fz1Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            xj6 xj6Var = this.r.U6;
                            int i9 = 0;
                            nb2 nb2Var3 = r9;
                            while (i9 < xj6Var.m()) {
                                i57 i57Var4 = (i57) xj6Var.n(i9);
                                if (arrayList.contains(i57Var4) || i57Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    nb2Var2 = nb2Var3;
                                } else {
                                    i7 = childCount;
                                    nb2Var2 = nb2Var3;
                                    if (((n57) i57Var4.d.get(0)).k.grouped_id == fz1Var.c) {
                                        arrayList.add(i57Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                nb2Var3 = nb2Var2;
                            }
                            i = childCount;
                            nb2Var = nb2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            fz1Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new l01(this, b));
                                fz1Var.f = Math.min(fz1Var.f, d((i57) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((i57) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i12 = size;
                                        float f4 = ((f57) obj2).s;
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
                                    i57 i57Var5 = (i57) obj3;
                                    int length = fz1Var.i.length;
                                    hashMap.put(i57Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = i57Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        i57Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(fz1Var.i, length + 1);
                                        fz1Var.i = copyOf;
                                        n57 n57Var = (n57) i57Var5.d.get(0);
                                        if (n57Var.i3() || n57Var.W3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            qnc y = sc4.y(n57Var.p0, pm.b1(false), false, null, false);
                                            f2 = ((y == null || (i5 = y.w) <= 0 || (i6 = y.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        i57Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i14 = 0;
                                    while (i14 < size4) {
                                        Object obj4 = arrayList3.get(i14);
                                        i14++;
                                        int i15 = ((f57) obj4).d + length;
                                        float[] fArr2 = fz1Var.i;
                                        int i16 = size4;
                                        if (i15 >= fArr2.length) {
                                            fz1Var.i = Arrays.copyOf(fArr2, i15 + 1);
                                        }
                                        size4 = i16;
                                    }
                                    int size5 = arrayList3.size();
                                    int i17 = 0;
                                    while (i17 < size5) {
                                        Object obj5 = arrayList3.get(i17);
                                        i17++;
                                        f57 f57Var = (f57) obj5;
                                        int i18 = f57Var.c;
                                        int i19 = size5;
                                        while (true) {
                                            if (i18 <= f57Var.d) {
                                                float[] fArr3 = fz1Var.i;
                                                int i20 = length + i18;
                                                float f5 = fArr3[i20];
                                                int i21 = i17;
                                                float f6 = f57Var.f;
                                                float f7 = f57Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i20] = Math.max(f5, (f7 * f6) / ((r2 - f57Var.c) + 1));
                                                i18++;
                                                i17 = i21;
                                            }
                                        }
                                        size5 = i19;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = i57Var3;
                                    i8 = i4;
                                }
                            }
                            i57Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            i57Var = currentMessagesGroup;
                            i2 = i8;
                            nb2Var = r9;
                        }
                        if (i57Var == null) {
                            int j13 = messageObject.j1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    i57Var2 = null;
                                    break;
                                }
                                i57 i57Var6 = (i57) it.next();
                                ArrayList arrayList4 = i57Var6.d;
                                int size6 = arrayList4.size();
                                int i22 = 0;
                                while (i22 < size6) {
                                    Object obj6 = arrayList4.get(i22);
                                    i22++;
                                    if (((n57) obj6).j1() == j13) {
                                        i57Var2 = i57Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            i57Var2 = i57Var;
                        }
                        Integer num = i57Var2 != null ? (Integer) hashMap.get(i57Var2) : null;
                        if (num != null && (currentPosition != null || i57Var2.e.isEmpty())) {
                            ImageReceiver photoImage = nb2Var.getPhotoImage();
                            boolean z = !i57Var2.i && !messageObject.i3() && !messageObject.W3() && photoImage.R0 > f && photoImage.P0 >= f && photoImage.w() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.P0;
                            }
                            fz1Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.R0 + f8 : rectF.bottom);
                            fz1Var.g = Math.min(fz1Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            fz1Var.h = Math.max(fz1Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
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
            fz1 fz1Var3 = (fz1) longSparseArray2.valueAt(i23);
            int i24 = fz1Var3.h;
            RectF rectF2 = fz1Var3.a;
            if (i24 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = fz1Var3.b;
                float f11 = rectF3.top;
                float f12 = rectF3.bottom;
                float[] fArr4 = fz1Var3.i;
                int i25 = fz1Var3.g;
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
            long j2 = fz1Var3.d;
            int i27 = fz1Var3.f;
            long j3 = fz1Var3.c;
            float f17 = rectF2.top;
            float f18 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f19 = rectF4.top;
            float f20 = rectF4.bottom;
            tz0 tz0Var2 = this.r.Rb;
            cb4 a = uwh.a(j2, i27, j3, f17, f18, f19, f20, tz0Var2 != null ? tz0Var2.a(i27, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = fz1Var3.e;
                }
                arrayList5.add(a);
            }
            i23++;
            longSparseArray2 = longSparseArray;
        }
        ((hb4) this.J.c).d(arrayList5);
        if (this.a) {
            invalidate();
        }
    }

    public final void f() {
        hm6 hm6Var = this.J;
        if (hm6Var != null) {
            ((hb4) hm6Var.c).e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(n57 n57Var) {
        long j;
        cec cecVar = n57Var.k.fwd_from;
        if (cecVar != null) {
            ylc ylcVar = cecVar.from_id;
            if (ylcVar instanceof qmc) {
                j = ylcVar.channel_id;
                if (n57Var.j1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int j1 = n57Var.j1();
                    int i = cecVar != null ? cecVar.channel_post : 0;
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
        if (n57Var.j1() > 0) {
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
        hm6 hm6Var = this.J;
        if (hm6Var != null) {
            ((hb4) hm6Var.c).b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, eve.Am);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((fz1) longSparseArray.valueAt(i)).a, eve.Bm);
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

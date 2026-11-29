// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e72 extends ViewGroup {
    public long E;
    public d72 F;
    public c72 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final b72 O;
    public int P;
    public final /* synthetic */ f72 Q;
    public final dm1 a;
    public final ArrayList b;
    public final HashMap c;
    public HashMap d;
    public ArrayList e;
    public HashMap f;
    public ArrayList h;
    public final int n;
    public final int r;
    public int s;
    public float w;
    public float x;
    public boolean[] y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e72(f72 f72Var, Context context) {
        super(context);
        this.Q = f72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = hm.L(16.0f);
        this.r = hm.L(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 16);
        this.O = new b72(this);
        this.P = 0;
        setWillNotDraw(false);
        dm1 dm1Var = new dm1(f72Var.n, context, true);
        this.a = dm1Var;
        dm1Var.setCustomText(nd6.M0(2131753921, null));
        addView(dm1Var);
    }

    public final void a() {
        String str;
        this.d = this.Q.Q.getSelectedPhotos();
        this.e = new ArrayList(this.d.entrySet());
        this.f = new HashMap();
        this.h = new ArrayList();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) ((d72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    lq6 lq6Var = (lq6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(lq6Var)) {
                        Object obj = hashMap.get(lq6Var);
                        this.f.put(obj, lq6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == lq6Var) {
                                    Object key = entry.getKey();
                                    this.f.put(key, value);
                                    this.h.add(key);
                                    break;
                                }
                                i3++;
                            } else {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < this.e.size()) {
                                        Map.Entry entry2 = (Map.Entry) this.e.get(i4);
                                        Object value2 = entry2.getValue();
                                        if ((value2 instanceof lq6) && (str = ((lq6) value2).I) != null && lq6Var != null && str.equals(lq6Var.I)) {
                                            Object key2 = entry2.getKey();
                                            this.f.put(key2, value2);
                                            this.h.add(key2);
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final PointF b() {
        f72 f72Var = this.Q;
        c72 c72Var = f72Var.K;
        PointF pointF = this.L;
        if (c72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (f72Var.L) {
            RectF e = c72Var.e(c72Var.c());
            RectF e2 = f72Var.K.e(1.0f);
            pointF.x = hm.R1((e.width() / 2.0f) + e2.left, this.I, this.H / this.K);
            pointF.y = hm.R1((e.height() / 2.0f) + f72Var.K.a.a + e2.top, this.J, this.H / this.K);
            return pointF;
        }
        RectF e3 = c72Var.e(c72Var.c());
        RectF e4 = f72Var.K.e(1.0f);
        pointF.x = hm.R1((e3.width() / 2.0f) + e4.left, f72Var.E - ((f72Var.H - 0.5f) * f72Var.I), this.H);
        pointF.y = hm.R1((e3.height() / 2.0f) + f72Var.K.a.a + e4.top, (f72Var.F - ((f72Var.G - 0.5f) * f72Var.J)) + f72Var.N, this.H);
        return pointF;
    }

    public final void c() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            ArrayList arrayList2 = ((d72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                c72 c72Var = (c72) arrayList2.get(i2);
                hsa hsaVar = c72Var.s;
                if (hsaVar != null) {
                    hsaVar.b(c72Var.O.z);
                    c72Var.s = null;
                }
            }
            i++;
        }
        arrayList.clear();
        ArrayList arrayList3 = new ArrayList();
        int size = this.h.size();
        int i3 = size - 1;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = (Integer) this.h.get(i4);
            num.getClass();
            arrayList3.add((lq6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                d72 d72Var = new d72(this);
                d72Var.b(new z62(this.Q, arrayList3), false);
                arrayList.add(d72Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.Q.r.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - r3.getListTopPadding());
        this.x = (r4.getMeasuredHeight() - r3.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((d72) arrayList.get(i)).a() + f;
            float f2 = this.w;
            zArr[i] = (f >= f2 && f <= this.x) || (a >= f2 && a <= this.x) || (f <= f2 && a >= this.x);
            i++;
            f = a;
        }
        return zArr;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final int e() {
        int i = this.n + this.r;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            i = (int) (((d72) arrayList.get(i2)).a() + i);
        }
        dm1 dm1Var = this.a;
        if (dm1Var.getMeasuredHeight() <= 0) {
            dm1Var.measure(View.MeasureSpec.makeMeasureSpec(hm.q.x, TLObject.FLAG_30), -2147473649);
        }
        return dm1Var.getMeasuredHeight() + i;
    }

    public final void f(d72 d72Var, lq6 lq6Var, int i) {
        ArrayList arrayList = (ArrayList) d72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), lq6Var);
        if (((ArrayList) d72Var.k.f).size() == 11) {
            lq6 lq6Var2 = (lq6) ((ArrayList) d72Var.k.f).get(10);
            ((ArrayList) d72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(d72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                d72 d72Var2 = i2 == arrayList2.size() ? null : (d72) arrayList2.get(i2);
                if (d72Var2 == null) {
                    d72 d72Var3 = new d72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(lq6Var2);
                    d72Var3.b(new z62(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(d72Var2, lq6Var2, 0);
                }
            }
        }
        d72Var.b(d72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            d72 d72Var = (d72) arrayList.get(i2);
            float a = d72Var.a();
            d72Var.a = f;
            d72Var.b = i;
            f += a;
            i += ((ArrayList) d72Var.k.f).size();
        }
    }

    public final void h() {
        f72 f72Var = this.Q;
        ValueAnimator valueAnimator = f72Var.M;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        f72Var.L = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        f72Var.M = ofFloat;
        ofFloat.addUpdateListener(new a72(this, (byte) 0));
        f72Var.M.addListener(new c91((Object) this, (byte) 20));
        f72Var.M.setDuration(200L);
        f72Var.M.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        x62 x62Var = chatAttachAlertPhotoLayout.H;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        j62 j62Var = chatAttachAlertPhotoLayout.F;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.z1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.A1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.C0(false);
            chatAttachAlertPhotoLayout.A0();
            int childCount = j62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = j62Var.getChildAt(i);
                if (childAt instanceof ma8) {
                    int S = RecyclerView.S(childAt);
                    boolean z2 = x62Var.f;
                    boolean z3 = x62Var.d;
                    if (z2 && S > chatAttachAlertPhotoLayout.N0) {
                        S--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                        S--;
                    }
                    ma8 ma8Var = (ma8) childAt;
                    if (o22Var.N2 != 0 || o22Var.B1) {
                        ma8Var.getCheckBox().setVisibility(8);
                    }
                    lq6 e0 = chatAttachAlertPhotoLayout.e0(S);
                    if (e0 != null) {
                        int i2 = e0.C;
                        ma8Var.d(e0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0, S == x62Var.b() - 1, o22Var.c2);
                        if ((o22Var.Z1 instanceof zv1) && o22Var.Q3) {
                            ma8Var.b(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            ma8Var.b(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
                        }
                    }
                }
            }
        }
        if (size != this.h.size()) {
            this.Q.b.G1(1);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        int d = b10.d(45.0f, hm.q.y - a.getCurrentActionBarHeight(), e());
        if (this.s != d) {
            this.s = d;
            requestLayout();
        }
        super.invalidate();
    }

    public final void j() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            d72 d72Var = (d72) arrayList.get(i);
            if (((ArrayList) d72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) d72Var.k.f).size();
                d72 d72Var2 = (d72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) d72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((lq6) ((ArrayList) d72Var2.k.f).remove(0));
                }
                ((ArrayList) d72Var.k.f).addAll(arrayList2);
                d72Var.b(d72Var.k, true);
                d72Var2.b(d72Var2.k, true);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        float f2;
        c72 c72Var;
        float f3 = this.n;
        f72 f72Var = this.Q;
        int computeVerticalScrollOffset = f72Var.r.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - f72Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - f72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            d72 d72Var = (d72) arrayList2.get(i4);
            float a = d72Var.a();
            d72Var.a = f4;
            d72Var.b = i5;
            float f5 = this.w;
            if (f4 < f5 || f4 > this.x) {
                float f6 = f4 + a;
                if ((f6 < f5 || f6 > this.x) && (f4 > f5 || f6 < this.x)) {
                    f = a;
                    arrayList = arrayList2;
                    i = size;
                    i2 = i4;
                    i3 = i5;
                    canvas.translate(0.0f, f);
                    f4 += f;
                    i5 = ((ArrayList) d72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = d72Var.h;
            int i6 = d72Var.l;
            s57 s57Var = d72Var.x;
            e72 e72Var = d72Var.z;
            arrayList = arrayList2;
            float interpolation = d72Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - d72Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            Point point = hm.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            float R1 = hm.R1(d72Var.f, d72Var.d, interpolation);
            int width = e72Var.getWidth();
            f72 f72Var2 = e72Var.Q;
            float previewScale = width * R1 * f72Var2.getPreviewScale();
            boolean z2 = z;
            float previewScale2 = f72Var2.getPreviewScale() * hm.R1(d72Var.g, d72Var.e, interpolation) * max;
            if (s57Var != null) {
                f2 = 2.0f;
                d72Var.p = 0.0f;
                float width2 = e72Var.getWidth();
                float f7 = i6;
                d72Var.n = (width2 - Math.max(f7, previewScale)) / 2.0f;
                d72Var.o = (Math.max(f7, previewScale) + e72Var.getWidth()) / 2.0f;
                d72Var.q = Math.max(i6 << 1, previewScale2);
                d72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                s57Var.setBounds((int) d72Var.n, (int) d72Var.p, (int) d72Var.o, (int) d72Var.q);
                s57Var.setAlpha((int) ((d72Var.d <= 0.0f ? 1.0f - interpolation : d72Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                s57Var.d(canvas, d72Var.y, null);
                d72Var.p += f7;
                d72Var.n += f7;
                d72Var.q -= f7;
                d72Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            d72Var.r = d72Var.o - d72Var.n;
            d72Var.s = d72Var.q - d72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                c72 c72Var2 = (c72) arrayList3.get(i7);
                if (c72Var2 != null && (((c72Var = f72Var2.K) == null || c72Var.b != c72Var2.b) && c72Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = d72Var.w;
            RectF rectF = d72Var.t;
            long j = d72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (d72Var.u == null || d72Var.v != j) {
                    d72Var.v = j;
                    d72Var.u = new qnb(h2b.b1(false, nd6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, hm.o());
                }
                float L = hm.L(28.0f) + d72Var.u.c;
                float L2 = hm.L(32.0f);
                float f8 = d72Var.n;
                float f9 = d72Var.r;
                float f10 = f2;
                float z3 = bq1.z(f9, L, f10, f8);
                i = size;
                float f11 = d72Var.p;
                i2 = i4;
                float f12 = d72Var.s;
                i3 = i5;
                rectF.set(z3, bq1.z(f12, L2, f10, f11), te4.e(f9, L, f10, f8), te4.e(f12, L2, f10, f11));
                paint.setColor(1610612736);
                float f13 = L2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                qnb qnbVar = d72Var.u;
                float L3 = hm.L(14.0f) + (((d72Var.r / f10) + d72Var.n) - (L / f10));
                float f14 = d72Var.p + (d72Var.s / f10);
                f = a;
                qnbVar.c(L3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) d72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        dm1 dm1Var = this.a;
        dm1Var.k0(f4, dm1Var.getMeasuredHeight());
        if (dm1Var.S()) {
            dm1Var.I(canvas, true);
            dm1Var.L(canvas, true);
        }
        dm1Var.draw(canvas);
        canvas.restore();
        if (f72Var.K != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (f72Var.K.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        dm1 dm1Var = this.a;
        dm1Var.layout(0, 0, dm1Var.getMeasuredWidth(), dm1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            this.s = b10.d(45.0f, hm.q.y - a.getCurrentActionBarHeight(), e());
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), TLObject.FLAG_30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05da  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d72 d72Var;
        c72 c72Var;
        float f;
        d72 d72Var2;
        c72 c72Var2;
        int action;
        boolean z;
        int i;
        c72 c72Var3;
        int i2;
        zv1 zv1Var;
        c72 c72Var4;
        z62 z62Var;
        ArrayList arrayList;
        c72 c72Var5;
        ValueAnimator valueAnimator;
        z62 z62Var2;
        int i3;
        int i4;
        int i5;
        float f2;
        f72 f72Var = this.Q;
        o22 o22Var = f72Var.b;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i6 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i6 >= size) {
                d72Var = null;
                break;
            }
            d72Var = (d72) arrayList2.get(i6);
            float a = d72Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i6++;
        }
        if (d72Var != null) {
            ArrayList arrayList3 = d72Var.h;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                c72Var = (c72) arrayList3.get(i7);
                if (c72Var != null && c72Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        c72Var = null;
        c72 c72Var6 = f72Var.K;
        if (c72Var6 != null) {
            RectF e = c72Var6.e(c72Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i8 = 0;
            d72Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i8 < size) {
                d72 d72Var3 = (d72) arrayList2.get(i8);
                float a2 = d72Var3.a() + f6;
                int i9 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            d72Var2 = d72Var3;
                        }
                    }
                }
                i8++;
                f6 = a2;
                size = i9;
            }
            if (d72Var2 != null) {
                ArrayList arrayList4 = d72Var2.h;
                int size3 = arrayList4.size();
                int i10 = 0;
                c72Var2 = null;
                float f9 = 0.0f;
                while (i10 < size3) {
                    c72 c72Var7 = (c72) arrayList4.get(i10);
                    ArrayList arrayList5 = arrayList4;
                    if (c72Var7 == null || c72Var7 == f72Var.K) {
                        i3 = size3;
                    } else {
                        i3 = size3;
                        if (((ArrayList) d72Var2.k.f).contains(c72Var7.b)) {
                            RectF b2 = c72Var7.b();
                            int i11 = c72Var7.i;
                            if ((i11 & 4) > 0) {
                                i5 = i11;
                                f2 = 0.0f;
                                b2.top = 0.0f;
                            } else {
                                i5 = i11;
                                f2 = 0.0f;
                            }
                            if ((i5 & 1) > 0) {
                                b2.left = f2;
                            }
                            if ((i5 & 2) > 0) {
                                b2.right = getWidth();
                            }
                            if ((c72Var7.i & 8) > 0) {
                                b2.bottom = d72Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i4 = i10;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    c72Var2 = c72Var7;
                                }
                                i10 = i4 + 1;
                                arrayList4 = arrayList5;
                                size3 = i3;
                            }
                        }
                    }
                    i4 = i10;
                    i10 = i4 + 1;
                    arrayList4 = arrayList5;
                    size3 = i3;
                }
                action = motionEvent.getAction();
                p1 p1Var = this.N;
                if (action == 0 || f72Var.K != null || f72Var.r.J1 || (((valueAnimator = f72Var.M) != null && valueAnimator.isRunning()) || d72Var == null || c72Var == null || (z62Var2 = d72Var.k) == null || !((ArrayList) z62Var2.f).contains(c72Var.b))) {
                    if (action == 2 || f72Var.K == null || f72Var.L) {
                        if (action == 1) {
                            c72 c72Var8 = f72Var.K;
                            if (c72Var8 != null) {
                                if (d72Var == null || c72Var == null || c72Var == c72Var8) {
                                    if (d72Var2 == null || c72Var2 == null || c72Var2 == c72Var8 || c72Var2.b == c72Var8.b) {
                                        d72Var = null;
                                        c72Var = null;
                                    } else {
                                        d72Var = d72Var2;
                                        c72Var = c72Var2;
                                    }
                                }
                                if (d72Var != null) {
                                    ArrayList arrayList6 = d72Var.h;
                                    if (c72Var != null && c72Var != c72Var8) {
                                        int indexOf = ((ArrayList) c72Var8.a.k.f).indexOf(c72Var8.b);
                                        int indexOf2 = ((ArrayList) d72Var.k.f).indexOf(c72Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) f72Var.K.a.k.f).remove(indexOf);
                                            d72 d72Var4 = f72Var.K.a;
                                            d72Var4.b(d72Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(d72Var) > arrayList2.indexOf(f72Var.K.a)) {
                                                indexOf2++;
                                            }
                                            f(d72Var, f72Var.K.b, indexOf2);
                                            if (f72Var.K.a != d72Var) {
                                                int size4 = arrayList6.size();
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 >= size4) {
                                                        c72Var5 = null;
                                                        break;
                                                    }
                                                    c72Var5 = (c72) arrayList6.get(i12);
                                                    if (c72Var5.b == f72Var.K.b) {
                                                        break;
                                                    }
                                                    i12++;
                                                }
                                                if (c72Var5 != null) {
                                                    g();
                                                    c72 c72Var9 = f72Var.K;
                                                    d72 d72Var5 = c72Var5.O;
                                                    float f10 = c72Var9.j;
                                                    RectF rectF2 = c72Var9.g;
                                                    c72Var5.j = hm.R1(f10, c72Var9.k, c72Var9.c());
                                                    if (c72Var5.f == null) {
                                                        c72Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = c72Var5.f;
                                                    RectF rectF5 = c72Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        hm.X1(rectF4, rectF5, c72Var5.c(), rectF3);
                                                    }
                                                    RectF rectF6 = c72Var9.f;
                                                    if (rectF6 != null) {
                                                        hm.X1(rectF6, rectF2, c72Var9.c(), c72Var5.f);
                                                        c72Var5.f.set(rectF3.centerX() - (((c72Var5.f.width() / f) * c72Var9.a.r) / d72Var5.r), rectF3.centerY() - (((c72Var5.f.height() / f) * c72Var9.a.s) / d72Var5.s), (((c72Var5.f.width() / f) * c72Var9.a.r) / d72Var5.r) + rectF3.centerX(), (((c72Var5.f.height() / f) * c72Var9.a.s) / d72Var5.s) + rectF3.centerY());
                                                    } else {
                                                        c72Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * c72Var9.a.r) / d72Var5.r), rectF3.centerY() - (((rectF2.height() / f) * c72Var9.a.s) / d72Var5.s), (((rectF2.width() / f) * c72Var9.a.r) / d72Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * c72Var9.a.s) / d72Var5.s) + rectF3.centerY());
                                                    }
                                                    c72Var5.j = hm.R1(c72Var5.j, c72Var5.k, c72Var5.c());
                                                    c72Var5.h = SystemClock.elapsedRealtime();
                                                    f72Var.K = c72Var5;
                                                    c72Var5.a = d72Var;
                                                    c72Var5.j = 1.0f;
                                                    c72Var5.k = 1.0f;
                                                    g();
                                                }
                                            }
                                        }
                                        try {
                                            f72Var.performHapticFeedback(7, 2);
                                        } catch (Exception unused) {
                                        }
                                        j();
                                        i(f72Var.Q, false);
                                    }
                                }
                                h();
                            } else if (c72Var8 == null && (c72Var3 = this.G) != null && this.F != null) {
                                if (c72Var3.e && c72Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    c72Var3.m = x2;
                                    c72Var3.n = y2;
                                    RectF b3 = c72Var3.b();
                                    c72Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) owe.a(c72Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(r53.j);
                                    duration.addUpdateListener(new ft1(c72Var3, (byte) 5));
                                    duration.addListener(new c91((Object) c72Var3, (byte) 21));
                                    duration.start();
                                } else {
                                    RectF b4 = c72Var3.b();
                                    RectF rectF7 = hm.P;
                                    float L = b4.right - hm.L(36.4f);
                                    float f11 = this.F.p + b4.top;
                                    rectF7.set(L, f11, b4.right, hm.L(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.G.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i13 = 0; i13 < size5; i13++) {
                                            d72 d72Var6 = (d72) arrayList2.get(i13);
                                            if (d72Var6 != null && (z62Var = d72Var6.k) != null && (arrayList = (ArrayList) z62Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.G.b);
                                        byte b5 = o22Var.N2;
                                        e eVar = o22Var.Z1;
                                        if (b5 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof zv1) {
                                            zv1Var = (zv1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.Q();
                                            }
                                            if (!o22Var.W3.J()) {
                                                hm.t1(eVar.getFragmentView().findFocus());
                                                hm.t1(o22Var.c.findFocus());
                                            }
                                            PhotoViewer.r0().T1(null, eVar, f72Var.a);
                                            PhotoViewer.r0().U1(o22Var);
                                            PhotoViewer r0 = PhotoViewer.r0();
                                            int i14 = o22Var.P3;
                                            boolean z2 = o22Var.Q3;
                                            r0.h = i14;
                                            r0.n = z2;
                                            this.O.a = arrayList7;
                                            PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, zv1Var);
                                            f72Var.Q.getClass();
                                            if (ChatAttachAlertPhotoLayout.U()) {
                                                PhotoViewer r02 = PhotoViewer.r0();
                                                Editable text = o22Var.V0().getText();
                                                r02.v7 = true;
                                                r02.w7 = text;
                                                c72Var4 = null;
                                                r02.J1(null, text, false, false);
                                                r02.E2(null);
                                                this.G = c72Var4;
                                                this.E = 0L;
                                                f72Var.K = c72Var4;
                                                this.H = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        zv1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!o22Var.W3.J()) {
                                        }
                                        PhotoViewer.r0().T1(null, eVar, f72Var.a);
                                        PhotoViewer.r0().U1(o22Var);
                                        PhotoViewer r03 = PhotoViewer.r0();
                                        int i142 = o22Var.P3;
                                        boolean z22 = o22Var.Q3;
                                        r03.h = i142;
                                        r03.n = z22;
                                        this.O.a = arrayList7;
                                        PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, zv1Var);
                                        f72Var.Q.getClass();
                                        if (ChatAttachAlertPhotoLayout.U()) {
                                        }
                                    } else if (f72Var.getSelectedItemsCount() > 1) {
                                        lq6 lq6Var = this.G.b;
                                        int indexOf4 = ((ArrayList) this.F.k.f).indexOf(lq6Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f72Var.Q;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i15 = 0;
                                                while (true) {
                                                    if (i15 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i15)).getValue() == lq6Var) {
                                                        this.c.put(lq6Var, ((Map.Entry) arrayList8.get(i15)).getKey());
                                                        break;
                                                    }
                                                    i15++;
                                                }
                                            }
                                            d72 d72Var7 = this.F;
                                            ((ArrayList) d72Var7.k.f).remove(indexOf4);
                                            d72Var7.b(d72Var7.k, true);
                                            j();
                                            i(f72Var.Q, false);
                                            int i16 = this.P + 1;
                                            this.P = i16;
                                            f72Var.x.k(0L, 82, lq6Var, null, null, new er6((Object) this, (Object) d72Var7, (Object) lq6Var, indexOf4, (byte) 15));
                                            postDelayed(new ze((Object) this, i16, (byte) 25), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = f72Var.M;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    c72Var4 = null;
                                    this.G = c72Var4;
                                    this.E = 0L;
                                    f72Var.K = c72Var4;
                                    this.H = 0.0f;
                                }
                            }
                            z = true;
                            i = 1;
                            if (action != i || action == 3) {
                                this.E = 0L;
                                removeCallbacks(p1Var);
                                this.M = false;
                                if (!z) {
                                    h();
                                    return i;
                                }
                            }
                            return z;
                        }
                        z = false;
                        i = 1;
                        if (action != i) {
                        }
                        this.E = 0L;
                        removeCallbacks(p1Var);
                        this.M = false;
                        if (!z) {
                        }
                        return z;
                    }
                    f72Var.E = x;
                    f72Var.F = y;
                    if (!this.M) {
                        this.M = true;
                        postDelayed(p1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.F = d72Var;
                    this.G = c72Var;
                    f72Var.E = x;
                    f72Var.F = y;
                    f72Var.K = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.E = elapsedRealtime;
                    hm.d3(new ag2(this, elapsedRealtime, this.G, (byte) 18), ViewConfiguration.getLongPressTimeout());
                    invalidate();
                }
                z = true;
                i = 1;
                if (action != i) {
                }
                this.E = 0L;
                removeCallbacks(p1Var);
                this.M = false;
                if (!z) {
                }
                return z;
            }
        } else {
            f = 2.0f;
            d72Var2 = null;
        }
        c72Var2 = null;
        action = motionEvent.getAction();
        p1 p1Var2 = this.N;
        if (action == 0) {
        }
        if (action == 2) {
        }
        if (action == 1) {
        }
        z = false;
        i = 1;
        if (action != i) {
        }
        this.E = 0L;
        removeCallbacks(p1Var2);
        this.M = false;
        if (!z) {
        }
        return z;
    }
}

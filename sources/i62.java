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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i62 extends ViewGroup {
    public long E;
    public h62 F;
    public g62 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final f62 O;
    public int P;
    public final /* synthetic */ j62 Q;
    public final fl1 a;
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
    public i62(j62 j62Var, Context context) {
        super(context);
        this.Q = j62Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = hl.M(16.0f);
        this.r = hl.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 16);
        this.O = new f62(this);
        this.P = 0;
        setWillNotDraw(false);
        fl1 fl1Var = new fl1(j62Var.n, context, true);
        this.a = fl1Var;
        fl1Var.setCustomText(xd6.M0(2131753945, null));
        addView(fl1Var);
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
            ArrayList arrayList2 = (ArrayList) ((h62) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    uq6 uq6Var = (uq6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(uq6Var)) {
                        Object obj = hashMap.get(uq6Var);
                        this.f.put(obj, uq6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == uq6Var) {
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
                                        if ((value2 instanceof uq6) && (str = ((uq6) value2).I) != null && uq6Var != null && str.equals(uq6Var.I)) {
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
        j62 j62Var = this.Q;
        g62 g62Var = j62Var.K;
        PointF pointF = this.L;
        if (g62Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (j62Var.L) {
            RectF e = g62Var.e(g62Var.c());
            RectF e2 = j62Var.K.e(1.0f);
            pointF.x = hl.S1((e.width() / 2.0f) + e2.left, this.I, this.H / this.K);
            pointF.y = hl.S1((e.height() / 2.0f) + j62Var.K.a.a + e2.top, this.J, this.H / this.K);
            return pointF;
        }
        RectF e3 = g62Var.e(g62Var.c());
        RectF e4 = j62Var.K.e(1.0f);
        pointF.x = hl.S1((e3.width() / 2.0f) + e4.left, j62Var.E - ((j62Var.H - 0.5f) * j62Var.I), this.H);
        pointF.y = hl.S1((e3.height() / 2.0f) + j62Var.K.a.a + e4.top, (j62Var.F - ((j62Var.G - 0.5f) * j62Var.J)) + j62Var.N, this.H);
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
            ArrayList arrayList2 = ((h62) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                g62 g62Var = (g62) arrayList2.get(i2);
                gta gtaVar = g62Var.s;
                if (gtaVar != null) {
                    gtaVar.b(g62Var.O.z);
                    g62Var.s = null;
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
            arrayList3.add((uq6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                h62 h62Var = new h62(this);
                h62Var.b(new d62(this.Q, arrayList3), false);
                arrayList.add(h62Var);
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
            float a = ((h62) arrayList.get(i)).a() + f;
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
            i = (int) (((h62) arrayList.get(i2)).a() + i);
        }
        fl1 fl1Var = this.a;
        if (fl1Var.getMeasuredHeight() <= 0) {
            fl1Var.measure(View.MeasureSpec.makeMeasureSpec(hl.q.x, TLObject.FLAG_30), -2147473649);
        }
        return fl1Var.getMeasuredHeight() + i;
    }

    public final void f(h62 h62Var, uq6 uq6Var, int i) {
        ArrayList arrayList = (ArrayList) h62Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), uq6Var);
        if (((ArrayList) h62Var.k.f).size() == 11) {
            uq6 uq6Var2 = (uq6) ((ArrayList) h62Var.k.f).get(10);
            ((ArrayList) h62Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(h62Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                h62 h62Var2 = i2 == arrayList2.size() ? null : (h62) arrayList2.get(i2);
                if (h62Var2 == null) {
                    h62 h62Var3 = new h62(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(uq6Var2);
                    h62Var3.b(new d62(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(h62Var2, uq6Var2, 0);
                }
            }
        }
        h62Var.b(h62Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            h62 h62Var = (h62) arrayList.get(i2);
            float a = h62Var.a();
            h62Var.a = f;
            h62Var.b = i;
            f += a;
            i += ((ArrayList) h62Var.k.f).size();
        }
    }

    public final void h() {
        j62 j62Var = this.Q;
        ValueAnimator valueAnimator = j62Var.M;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        j62Var.L = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        j62Var.M = ofFloat;
        ofFloat.addUpdateListener(new e62(this, (byte) 0));
        j62Var.M.addListener(new lb1((Object) this, (byte) 18));
        j62Var.M.setDuration(200L);
        j62Var.M.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        b62 b62Var = chatAttachAlertPhotoLayout.H;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        n52 n52Var = chatAttachAlertPhotoLayout.F;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.z1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.A1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.C0(false);
            chatAttachAlertPhotoLayout.A0();
            int childCount = n52Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof ib8) {
                    int S = RecyclerView.S(childAt);
                    boolean z2 = b62Var.f;
                    boolean z3 = b62Var.d;
                    if (z2 && S > chatAttachAlertPhotoLayout.N0) {
                        S--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                        S--;
                    }
                    ib8 ib8Var = (ib8) childAt;
                    if (s12Var.N2 != 0 || s12Var.B1) {
                        ib8Var.getCheckBox().setVisibility(8);
                    }
                    uq6 e0 = chatAttachAlertPhotoLayout.e0(S);
                    if (e0 != null) {
                        int i2 = e0.C;
                        ib8Var.d(e0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0, S == b62Var.b() - 1, s12Var.c2);
                        if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
                            ib8Var.b(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            ib8Var.b(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        int d = b00.d(45.0f, hl.q.y - a.getCurrentActionBarHeight(), e());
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
            h62 h62Var = (h62) arrayList.get(i);
            if (((ArrayList) h62Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) h62Var.k.f).size();
                h62 h62Var2 = (h62) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) h62Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((uq6) ((ArrayList) h62Var2.k.f).remove(0));
                }
                ((ArrayList) h62Var.k.f).addAll(arrayList2);
                h62Var.b(h62Var.k, true);
                h62Var2.b(h62Var2.k, true);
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
        g62 g62Var;
        float f3 = this.n;
        j62 j62Var = this.Q;
        int computeVerticalScrollOffset = j62Var.r.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - j62Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - j62Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            h62 h62Var = (h62) arrayList2.get(i4);
            float a = h62Var.a();
            h62Var.a = f4;
            h62Var.b = i5;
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
                    i5 = ((ArrayList) h62Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = h62Var.h;
            int i6 = h62Var.l;
            a67 a67Var = h62Var.x;
            i62 i62Var = h62Var.z;
            arrayList = arrayList2;
            float interpolation = h62Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - h62Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            Point point = hl.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            float S1 = hl.S1(h62Var.f, h62Var.d, interpolation);
            int width = i62Var.getWidth();
            j62 j62Var2 = i62Var.Q;
            float previewScale = width * S1 * j62Var2.getPreviewScale();
            boolean z2 = z;
            float previewScale2 = j62Var2.getPreviewScale() * hl.S1(h62Var.g, h62Var.e, interpolation) * max;
            if (a67Var != null) {
                f2 = 2.0f;
                h62Var.p = 0.0f;
                float width2 = i62Var.getWidth();
                float f7 = i6;
                h62Var.n = (width2 - Math.max(f7, previewScale)) / 2.0f;
                h62Var.o = (Math.max(f7, previewScale) + i62Var.getWidth()) / 2.0f;
                h62Var.q = Math.max(i6 << 1, previewScale2);
                h62Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                a67Var.setBounds((int) h62Var.n, (int) h62Var.p, (int) h62Var.o, (int) h62Var.q);
                a67Var.setAlpha((int) ((h62Var.d <= 0.0f ? 1.0f - interpolation : h62Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                a67Var.d(canvas, h62Var.y, null);
                h62Var.p += f7;
                h62Var.n += f7;
                h62Var.q -= f7;
                h62Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            h62Var.r = h62Var.o - h62Var.n;
            h62Var.s = h62Var.q - h62Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                g62 g62Var2 = (g62) arrayList3.get(i7);
                if (g62Var2 != null && (((g62Var = j62Var2.K) == null || g62Var.b != g62Var2.b) && g62Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = h62Var.w;
            RectF rectF = h62Var.t;
            long j = h62Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (h62Var.u == null || h62Var.v != j) {
                    h62Var.v = j;
                    h62Var.u = new mob(h3b.a1(false, xd6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, hl.o());
                }
                float M = hl.M(28.0f) + h62Var.u.c;
                float M2 = hl.M(32.0f);
                float f8 = h62Var.n;
                float f9 = h62Var.r;
                float f10 = f2;
                float z3 = dp1.z(f9, M, f10, f8);
                i = size;
                float f11 = h62Var.p;
                i2 = i4;
                float f12 = h62Var.s;
                i3 = i5;
                rectF.set(z3, dp1.z(f12, M2, f10, f11), se4.e(f9, M, f10, f8), se4.e(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                mob mobVar = h62Var.u;
                float M3 = hl.M(14.0f) + (((h62Var.r / f10) + h62Var.n) - (M / f10));
                float f14 = h62Var.p + (h62Var.s / f10);
                f = a;
                mobVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) h62Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        fl1 fl1Var = this.a;
        fl1Var.k0(f4, fl1Var.getMeasuredHeight());
        if (fl1Var.S()) {
            fl1Var.I(canvas, true);
            fl1Var.L(canvas, true);
        }
        fl1Var.draw(canvas);
        canvas.restore();
        if (j62Var.K != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (j62Var.K.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fl1 fl1Var = this.a;
        fl1Var.layout(0, 0, fl1Var.getMeasuredWidth(), fl1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            this.s = b00.d(45.0f, hl.q.y - a.getCurrentActionBarHeight(), e());
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), TLObject.FLAG_30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05e3  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        h62 h62Var;
        g62 g62Var;
        float f;
        h62 h62Var2;
        g62 g62Var2;
        int action;
        boolean z;
        int i;
        g62 g62Var3;
        int i2;
        cv1 cv1Var;
        g62 g62Var4;
        d62 d62Var;
        ArrayList arrayList;
        g62 g62Var5;
        ValueAnimator valueAnimator;
        d62 d62Var2;
        int i3;
        int i4;
        int i5;
        float f2;
        j62 j62Var = this.Q;
        s12 s12Var = j62Var.b;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i6 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i6 >= size) {
                h62Var = null;
                break;
            }
            h62Var = (h62) arrayList2.get(i6);
            float a = h62Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i6++;
        }
        if (h62Var != null) {
            ArrayList arrayList3 = h62Var.h;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                g62Var = (g62) arrayList3.get(i7);
                if (g62Var != null && g62Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        g62Var = null;
        g62 g62Var6 = j62Var.K;
        if (g62Var6 != null) {
            RectF e = g62Var6.e(g62Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i8 = 0;
            h62Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i8 < size) {
                h62 h62Var3 = (h62) arrayList2.get(i8);
                float a2 = h62Var3.a() + f6;
                int i9 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            h62Var2 = h62Var3;
                        }
                    }
                }
                i8++;
                f6 = a2;
                size = i9;
            }
            if (h62Var2 != null) {
                ArrayList arrayList4 = h62Var2.h;
                int size3 = arrayList4.size();
                int i10 = 0;
                g62Var2 = null;
                float f9 = 0.0f;
                while (i10 < size3) {
                    g62 g62Var7 = (g62) arrayList4.get(i10);
                    ArrayList arrayList5 = arrayList4;
                    if (g62Var7 == null || g62Var7 == j62Var.K) {
                        i3 = size3;
                    } else {
                        i3 = size3;
                        if (((ArrayList) h62Var2.k.f).contains(g62Var7.b)) {
                            RectF b2 = g62Var7.b();
                            int i11 = g62Var7.i;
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
                            if ((g62Var7.i & 8) > 0) {
                                b2.bottom = h62Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i4 = i10;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    g62Var2 = g62Var7;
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
                if (action == 0 || j62Var.K != null || j62Var.r.J1 || (((valueAnimator = j62Var.M) != null && valueAnimator.isRunning()) || h62Var == null || g62Var == null || (d62Var2 = h62Var.k) == null || !((ArrayList) d62Var2.f).contains(g62Var.b))) {
                    if (action == 2 || j62Var.K == null || j62Var.L) {
                        if (action == 1) {
                            g62 g62Var8 = j62Var.K;
                            if (g62Var8 != null) {
                                if (h62Var == null || g62Var == null || g62Var == g62Var8) {
                                    if (h62Var2 == null || g62Var2 == null || g62Var2 == g62Var8 || g62Var2.b == g62Var8.b) {
                                        h62Var = null;
                                        g62Var = null;
                                    } else {
                                        h62Var = h62Var2;
                                        g62Var = g62Var2;
                                    }
                                }
                                if (h62Var != null) {
                                    ArrayList arrayList6 = h62Var.h;
                                    if (g62Var != null && g62Var != g62Var8) {
                                        int indexOf = ((ArrayList) g62Var8.a.k.f).indexOf(g62Var8.b);
                                        int indexOf2 = ((ArrayList) h62Var.k.f).indexOf(g62Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) j62Var.K.a.k.f).remove(indexOf);
                                            h62 h62Var4 = j62Var.K.a;
                                            h62Var4.b(h62Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(h62Var) > arrayList2.indexOf(j62Var.K.a)) {
                                                indexOf2++;
                                            }
                                            f(h62Var, j62Var.K.b, indexOf2);
                                            if (j62Var.K.a != h62Var) {
                                                int size4 = arrayList6.size();
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 >= size4) {
                                                        g62Var5 = null;
                                                        break;
                                                    }
                                                    g62Var5 = (g62) arrayList6.get(i12);
                                                    if (g62Var5.b == j62Var.K.b) {
                                                        break;
                                                    }
                                                    i12++;
                                                }
                                                if (g62Var5 != null) {
                                                    g();
                                                    g62 g62Var9 = j62Var.K;
                                                    h62 h62Var5 = g62Var5.O;
                                                    float f10 = g62Var9.j;
                                                    RectF rectF2 = g62Var9.g;
                                                    g62Var5.j = hl.S1(f10, g62Var9.k, g62Var9.c());
                                                    if (g62Var5.f == null) {
                                                        g62Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = g62Var5.f;
                                                    RectF rectF5 = g62Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        hl.W1(g62Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = g62Var9.f;
                                                    if (rectF6 != null) {
                                                        hl.W1(g62Var9.c(), rectF6, rectF2, g62Var5.f);
                                                        g62Var5.f.set(rectF3.centerX() - (((g62Var5.f.width() / f) * g62Var9.a.r) / h62Var5.r), rectF3.centerY() - (((g62Var5.f.height() / f) * g62Var9.a.s) / h62Var5.s), (((g62Var5.f.width() / f) * g62Var9.a.r) / h62Var5.r) + rectF3.centerX(), (((g62Var5.f.height() / f) * g62Var9.a.s) / h62Var5.s) + rectF3.centerY());
                                                    } else {
                                                        g62Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * g62Var9.a.r) / h62Var5.r), rectF3.centerY() - (((rectF2.height() / f) * g62Var9.a.s) / h62Var5.s), (((rectF2.width() / f) * g62Var9.a.r) / h62Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * g62Var9.a.s) / h62Var5.s) + rectF3.centerY());
                                                    }
                                                    g62Var5.j = hl.S1(g62Var5.j, g62Var5.k, g62Var5.c());
                                                    g62Var5.h = SystemClock.elapsedRealtime();
                                                    j62Var.K = g62Var5;
                                                    g62Var5.a = h62Var;
                                                    g62Var5.j = 1.0f;
                                                    g62Var5.k = 1.0f;
                                                    g();
                                                }
                                            }
                                        }
                                        try {
                                            j62Var.performHapticFeedback(7, 2);
                                        } catch (Exception unused) {
                                        }
                                        j();
                                        i(j62Var.Q, false);
                                    }
                                }
                                h();
                            } else if (g62Var8 == null && (g62Var3 = this.G) != null && this.F != null) {
                                byte b3 = 4;
                                if (g62Var3.e && g62Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    g62Var3.m = x2;
                                    g62Var3.n = y2;
                                    RectF b4 = g62Var3.b();
                                    g62Var3.o = (float) Math.sqrt(Math.pow(b4.height(), 2.0d) + Math.pow(b4.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) xxe.a(g62Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(v43.j);
                                    duration.addUpdateListener(new dz1(g62Var3, b3));
                                    duration.addListener(new lb1((Object) g62Var3, (byte) 19));
                                    duration.start();
                                } else {
                                    RectF b5 = g62Var3.b();
                                    RectF rectF7 = hl.P;
                                    float M = b5.right - hl.M(36.4f);
                                    float f11 = this.F.p + b5.top;
                                    rectF7.set(M, f11, b5.right, hl.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.G.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i13 = 0; i13 < size5; i13++) {
                                            h62 h62Var6 = (h62) arrayList2.get(i13);
                                            if (h62Var6 != null && (d62Var = h62Var6.k) != null && (arrayList = (ArrayList) d62Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.G.b);
                                        byte b6 = s12Var.N2;
                                        e eVar = s12Var.Z1;
                                        if (b6 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof cv1) {
                                            cv1Var = (cv1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.Q();
                                            }
                                            if (!s12Var.W3.J()) {
                                                hl.u1(eVar.getFragmentView().findFocus());
                                                hl.u1(s12Var.c.findFocus());
                                            }
                                            PhotoViewer.r0().T1(null, eVar, j62Var.a);
                                            PhotoViewer.r0().U1(s12Var);
                                            PhotoViewer r0 = PhotoViewer.r0();
                                            int i14 = s12Var.P3;
                                            boolean z2 = s12Var.Q3;
                                            r0.h = i14;
                                            r0.n = z2;
                                            this.O.a = arrayList7;
                                            PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, cv1Var);
                                            j62Var.Q.getClass();
                                            if (ChatAttachAlertPhotoLayout.U()) {
                                                PhotoViewer r02 = PhotoViewer.r0();
                                                Editable text = s12Var.V0().getText();
                                                r02.v7 = true;
                                                r02.w7 = text;
                                                g62Var4 = null;
                                                r02.J1(null, text, false, false);
                                                r02.E2(null);
                                                this.G = g62Var4;
                                                this.E = 0L;
                                                j62Var.K = g62Var4;
                                                this.H = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        cv1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!s12Var.W3.J()) {
                                        }
                                        PhotoViewer.r0().T1(null, eVar, j62Var.a);
                                        PhotoViewer.r0().U1(s12Var);
                                        PhotoViewer r03 = PhotoViewer.r0();
                                        int i142 = s12Var.P3;
                                        boolean z22 = s12Var.Q3;
                                        r03.h = i142;
                                        r03.n = z22;
                                        this.O.a = arrayList7;
                                        PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, cv1Var);
                                        j62Var.Q.getClass();
                                        if (ChatAttachAlertPhotoLayout.U()) {
                                        }
                                    } else if (j62Var.getSelectedItemsCount() > 1) {
                                        uq6 uq6Var = this.G.b;
                                        int indexOf4 = ((ArrayList) this.F.k.f).indexOf(uq6Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j62Var.Q;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i15 = 0;
                                                while (true) {
                                                    if (i15 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i15)).getValue() == uq6Var) {
                                                        this.c.put(uq6Var, ((Map.Entry) arrayList8.get(i15)).getKey());
                                                        break;
                                                    }
                                                    i15++;
                                                }
                                            }
                                            h62 h62Var7 = this.F;
                                            ((ArrayList) h62Var7.k.f).remove(indexOf4);
                                            h62Var7.b(h62Var7.k, true);
                                            j();
                                            i(j62Var.Q, false);
                                            int i16 = this.P + 1;
                                            this.P = i16;
                                            j62Var.x.k(0L, 82, uq6Var, null, null, new nr6((Object) this, (Object) h62Var7, (Object) uq6Var, indexOf4, (byte) 15));
                                            postDelayed(new zd((Object) this, i16, (byte) 25), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = j62Var.M;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    g62Var4 = null;
                                    this.G = g62Var4;
                                    this.E = 0L;
                                    j62Var.K = g62Var4;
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
                    j62Var.E = x;
                    j62Var.F = y;
                    if (!this.M) {
                        this.M = true;
                        postDelayed(p1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.F = h62Var;
                    this.G = g62Var;
                    j62Var.E = x;
                    j62Var.F = y;
                    j62Var.K = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.E = elapsedRealtime;
                    hl.e3(new ef2(this, elapsedRealtime, this.G, (byte) 18), ViewConfiguration.getLongPressTimeout());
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
            h62Var2 = null;
        }
        g62Var2 = null;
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

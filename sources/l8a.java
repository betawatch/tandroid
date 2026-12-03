// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class l8a extends ViewGroup {
    public final /* synthetic */ byte a = 0;
    public AnimatorSet b;
    public boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public final /* synthetic */ ScrollView n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8a(m8a m8aVar, Context context) {
        super(context);
        this.n = m8aVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
    }

    public final void a() {
        pfb pfbVar = (pfb) this.n;
        byte b = 1;
        pfbVar.I = true;
        ArrayList arrayList = pfbVar.e;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.h;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        arrayList.clear();
        for (int i = 0; i < arrayList2.size(); i++) {
            ((vg5) arrayList2.get(i)).setOnClickListener(null);
        }
        c();
        this.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        this.b = animatorSet;
        animatorSet.addListener(new ofb(this, arrayList2, b));
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        ArrayList arrayList5 = this.d;
        arrayList5.clear();
        this.e.clear();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            vg5 vg5Var = (vg5) arrayList2.get(i2);
            arrayList5.add(vg5Var);
            arrayList4.add(ObjectAnimator.ofFloat(vg5Var, (Property<vg5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList4.add(ObjectAnimator.ofFloat(vg5Var, (Property<vg5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList4.add(ObjectAnimator.ofFloat(vg5Var, (Property<vg5, Float>) View.ALPHA, 1.0f, 0.0f));
        }
        requestLayout();
    }

    public final void b(boolean z) {
        m8a m8aVar = (m8a) this.n;
        byte b = 1;
        m8aVar.I = true;
        ArrayList arrayList = m8aVar.e;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.h;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        arrayList.clear();
        for (int i = 0; i < arrayList2.size(); i++) {
            ((vg5) arrayList2.get(i)).setOnClickListener(null);
        }
        c();
        if (z) {
            this.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            this.b = animatorSet;
            animatorSet.addListener(new k8a(this, arrayList2, b));
            ArrayList arrayList4 = this.f;
            arrayList4.clear();
            ArrayList arrayList5 = this.d;
            arrayList5.clear();
            this.e.clear();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                vg5 vg5Var = (vg5) arrayList2.get(i2);
                arrayList5.add(vg5Var);
                arrayList4.add(ObjectAnimator.ofFloat(vg5Var, (Property<vg5, Float>) View.SCALE_X, 1.0f, 0.01f));
                arrayList4.add(ObjectAnimator.ofFloat(vg5Var, (Property<vg5, Float>) View.SCALE_Y, 1.0f, 0.01f));
                arrayList4.add(ObjectAnimator.ofFloat(vg5Var, (Property<vg5, Float>) View.ALPHA, 1.0f, 0.0f));
            }
        } else {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                removeView((View) arrayList2.get(i3));
            }
            arrayList3.clear();
            this.b = null;
            this.c = false;
            m8aVar.b.setAllowDrawCursor(true);
        }
        requestLayout();
    }

    public final void c() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.e;
        int i = 0;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setScaleX(1.0f);
                    ((View) arrayList.get(i2)).setScaleY(1.0f);
                    ((View) arrayList.get(i2)).setAlpha(1.0f);
                }
                while (i < arrayList2.size()) {
                    ((View) arrayList2.get(i)).setScaleX(0.0f);
                    ((View) arrayList2.get(i)).setScaleY(0.0f);
                    ((View) arrayList2.get(i)).setAlpha(0.0f);
                    i++;
                }
                arrayList.clear();
                arrayList2.clear();
                break;
            default:
                AnimatorSet animatorSet2 = this.b;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setScaleX(1.0f);
                    ((View) arrayList.get(i3)).setScaleY(1.0f);
                    ((View) arrayList.get(i3)).setAlpha(1.0f);
                }
                while (i < arrayList2.size()) {
                    ((View) arrayList2.get(i)).setScaleX(0.0f);
                    ((View) arrayList2.get(i)).setScaleY(0.0f);
                    ((View) arrayList2.get(i)).setAlpha(0.0f);
                    i++;
                }
                arrayList.clear();
                arrayList2.clear();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                int childCount = getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = getChildAt(i5);
                    childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                }
                break;
            default:
                int childCount2 = getChildCount();
                for (int i6 = 0; i6 < childCount2; i6++) {
                    View childAt2 = getChildAt(i6);
                    childAt2.layout(0, 0, childAt2.getMeasuredWidth(), childAt2.getMeasuredHeight());
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x033b  */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int D;
        int i3;
        int i4;
        ?? r7;
        int i5;
        int i6;
        int i7;
        int i8;
        char c;
        int D2;
        int i9;
        int i10;
        boolean z;
        int i11;
        int i12;
        float f;
        byte b = this.a;
        ScrollView scrollView = this.n;
        ArrayList arrayList = this.f;
        ArrayList arrayList2 = this.h;
        Property property = View.TRANSLATION_X;
        Property property2 = View.TRANSLATION_Y;
        switch (b) {
            case 0:
                m8a m8aVar = (m8a) scrollView;
                l7 l7Var = m8aVar.b;
                int childCount = getChildCount();
                int size = View.MeasureSpec.getSize(i);
                int M = size - pl.M(28.0f);
                int M2 = pl.M(10.0f);
                int M3 = pl.M(10.0f);
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (i13 < childCount) {
                    View childAt = getChildAt(i13);
                    int i16 = childCount;
                    if (childAt instanceof vg5) {
                        i5 = i13;
                        int i17 = i14;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(28.0f), TLObject.FLAG_30));
                        boolean contains = arrayList2.contains(childAt);
                        if (contains || childAt.getMeasuredWidth() + i17 <= M) {
                            i6 = i17;
                        } else {
                            M2 = ep9.v(4.0f, childAt.getMeasuredHeight(), M2);
                            i6 = 0;
                        }
                        if (childAt.getMeasuredWidth() + i15 > M) {
                            M3 = ep9.v(4.0f, childAt.getMeasuredHeight(), M3);
                            i15 = 0;
                        }
                        int M4 = pl.M(14.0f) + i6;
                        if (!this.c) {
                            if (contains) {
                                childAt.setTranslationX(pl.M(14.0f) + i15);
                                childAt.setTranslationY(M3);
                            } else {
                                if (arrayList2.isEmpty()) {
                                    i7 = M;
                                    childAt.setTranslationX(M4);
                                    childAt.setTranslationY(M2);
                                } else {
                                    float f2 = M4;
                                    i7 = M;
                                    if (childAt.getTranslationX() != f2) {
                                        i8 = 1;
                                        c = 0;
                                        arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property, f2));
                                    } else {
                                        i8 = 1;
                                        c = 0;
                                    }
                                    float f3 = M2;
                                    if (childAt.getTranslationY() != f3) {
                                        float[] fArr = new float[i8];
                                        fArr[c] = f3;
                                        arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property2, fArr));
                                    }
                                }
                                if (!contains) {
                                    i6 = ep9.v(6.0f, childAt.getMeasuredWidth(), i6);
                                }
                                i15 = ep9.v(6.0f, childAt.getMeasuredWidth(), i15);
                                i14 = i6;
                            }
                        }
                        i7 = M;
                        if (!contains) {
                        }
                        i15 = ep9.v(6.0f, childAt.getMeasuredWidth(), i15);
                        i14 = i6;
                    } else {
                        i7 = M;
                        i5 = i13;
                    }
                    i13 = i5 + 1;
                    childCount = i16;
                    M = i7;
                }
                int i18 = M;
                int i19 = i14;
                if (pl.Q1()) {
                    D = pl.M(376.0f) / 3;
                } else {
                    Point point = pl.q;
                    D = op8.D(154.0f, Math.min(point.x, point.y), 3);
                }
                if (i18 - i19 < D) {
                    M2 += pl.M(36.0f);
                    i3 = 0;
                } else {
                    i3 = i19;
                }
                if (i18 - i15 < D) {
                    M3 += pl.M(36.0f);
                }
                l7Var.measure(View.MeasureSpec.makeMeasureSpec(i18 - i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(28.0f), TLObject.FLAG_30));
                l7Var.u(l7Var.getMeasuredWidth() > m8aVar.c, true);
                if (!this.c) {
                    int M5 = pl.M(38.0f) + M3;
                    int M6 = pl.M(16.0f) + i3;
                    m8aVar.J = M2;
                    if (this.b != null) {
                        int M7 = pl.M(38.0f) + M2;
                        float f4 = m8aVar.K;
                        float f5 = M7;
                        if (f4 != f5) {
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f5);
                            ofFloat.addUpdateListener(new p89(m8aVar, (byte) 24));
                            arrayList.add(ofFloat);
                        }
                        float f6 = M6;
                        if (l7Var.getTranslationX() != f6) {
                            i4 = 1;
                            r7 = 0;
                            arrayList.add(ObjectAnimator.ofFloat(l7Var, (Property<l7, Float>) property, f6));
                        } else {
                            i4 = 1;
                            r7 = 0;
                        }
                        float translationY = l7Var.getTranslationY();
                        float f7 = m8aVar.J;
                        if (translationY != f7) {
                            float[] fArr2 = new float[i4];
                            fArr2[r7] = f7;
                            arrayList.add(ObjectAnimator.ofFloat(l7Var, (Property<l7, Float>) property2, fArr2));
                        }
                        l7Var.setAllowDrawCursor(r7);
                        this.b.playTogether(arrayList);
                        this.b.setDuration(180L);
                        this.b.setInterpolator(new LinearInterpolator());
                        this.b.start();
                        this.c = true;
                    } else {
                        m8aVar.K = M5;
                        l7Var.setTranslationX(M6);
                        l7Var.setTranslationY(m8aVar.J);
                    }
                } else if (this.b != null && !m8aVar.I && arrayList2.isEmpty()) {
                    l7Var.bringPointIntoView(l7Var.getSelectionStart());
                }
                setMeasuredDimension(size, (int) m8aVar.K);
                break;
            default:
                pfb pfbVar = (pfb) scrollView;
                dfb dfbVar = pfbVar.h;
                l7 l7Var2 = pfbVar.b;
                int childCount2 = getChildCount();
                int size2 = View.MeasureSpec.getSize(i);
                int M8 = size2 - pl.M(14.0f);
                int M9 = pl.M(10.0f);
                int M10 = pl.M(10.0f);
                int i20 = M9;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                while (i21 < childCount2) {
                    View childAt2 = getChildAt(i21);
                    dfb dfbVar2 = dfbVar;
                    if (childAt2 instanceof vg5) {
                        i9 = childCount2;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(28.0f), TLObject.FLAG_30));
                        boolean contains2 = arrayList2.contains(childAt2);
                        if (contains2 || childAt2.getMeasuredWidth() + i22 <= M8) {
                            i10 = i22;
                        } else {
                            i20 = ep9.v(4.0f, childAt2.getMeasuredHeight(), i20);
                            i10 = 0;
                        }
                        if (childAt2.getMeasuredWidth() + i23 > M8) {
                            z = contains2;
                            M10 = ep9.v(4.0f, childAt2.getMeasuredHeight(), M10);
                            i11 = 0;
                        } else {
                            z = contains2;
                            i11 = i23;
                        }
                        int M11 = pl.M(7.0f) + i10;
                        i12 = M8;
                        if (!this.c) {
                            if (z) {
                                childAt2.setTranslationX(pl.M(7.0f) + i11);
                                childAt2.setTranslationY(M10);
                            } else if (arrayList2.isEmpty()) {
                                childAt2.setTranslationX(M11);
                                childAt2.setTranslationY(i20);
                            } else {
                                float f8 = M11;
                                if (childAt2.getTranslationX() != f8) {
                                    arrayList.add(ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) property, f8));
                                }
                                float f9 = i20;
                                if (childAt2.getTranslationY() != f9) {
                                    arrayList.add(ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) property2, f9));
                                }
                            }
                        }
                        if (z) {
                            f = 4.0f;
                        } else {
                            f = 4.0f;
                            i10 = ep9.v(4.0f, childAt2.getMeasuredWidth(), i10);
                        }
                        i23 = ep9.v(f, childAt2.getMeasuredWidth(), i11);
                        i22 = i10;
                    } else {
                        i9 = childCount2;
                        i12 = M8;
                    }
                    i21++;
                    dfbVar = dfbVar2;
                    childCount2 = i9;
                    M8 = i12;
                }
                dfb dfbVar3 = dfbVar;
                int i24 = M8;
                if (pl.Q1()) {
                    D2 = pl.M(394.0f) / 3;
                } else {
                    Point point2 = pl.q;
                    D2 = op8.D(136.0f, Math.min(point2.x, point2.y), 3);
                }
                if (i24 - i22 < D2) {
                    i20 += pl.M(36.0f);
                    i22 = 0;
                }
                if (i24 - i23 < D2) {
                    M10 += pl.M(36.0f);
                }
                l7Var2.measure(View.MeasureSpec.makeMeasureSpec(i24 - i22, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(28.0f), TLObject.FLAG_30));
                l7Var2.u(l7Var2.getMeasuredWidth() > pfbVar.c, true);
                if (!this.c) {
                    int M12 = pl.M(38.0f) + M10;
                    int M13 = pl.M(16.0f) + i22;
                    pfbVar.J = i20;
                    if (this.b != null) {
                        int M14 = pl.M(38.0f) + i20;
                        pfbVar.L = M14;
                        float f10 = pfbVar.K;
                        float f11 = M14;
                        if (f10 != f11) {
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f10, f11);
                            ofFloat2.addUpdateListener(new dja(pfbVar, (byte) 23));
                            arrayList.add(ofFloat2);
                        }
                        float f12 = M13;
                        if (l7Var2.getTranslationX() != f12) {
                            arrayList.add(ObjectAnimator.ofFloat(l7Var2, (Property<l7, Float>) property, f12));
                        }
                        float translationY2 = l7Var2.getTranslationY();
                        float f13 = pfbVar.J;
                        if (translationY2 != f13) {
                            arrayList.add(ObjectAnimator.ofFloat(l7Var2, (Property<l7, Float>) property2, f13));
                        }
                        l7Var2.setAllowDrawCursor(false);
                        this.b.playTogether(arrayList);
                        this.b.setDuration(180L);
                        this.b.setInterpolator(new LinearInterpolator());
                        this.b.start();
                        this.c = true;
                        if (dfbVar3 != null) {
                            dfbVar3.run();
                        }
                    } else {
                        pfbVar.L = M12;
                        pfbVar.K = M12;
                        l7Var2.setTranslationX(M13);
                        l7Var2.setTranslationY(pfbVar.J);
                        if (dfbVar3 != null) {
                            dfbVar3.run();
                        }
                        if (pfbVar.M) {
                            post(new jcb(this, (byte) 7));
                            pfbVar.M = false;
                        }
                    }
                } else if (this.b != null) {
                    if (!pfbVar.I && arrayList2.isEmpty()) {
                        l7Var2.bringPointIntoView(l7Var2.getSelectionStart());
                    }
                    if (pfbVar.M) {
                        pfbVar.fullScroll(es7.N1);
                        pfbVar.M = false;
                    }
                }
                setMeasuredDimension(size2, (int) pfbVar.K);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8a(pfb pfbVar, Context context) {
        super(context);
        this.n = pfbVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
    }
}

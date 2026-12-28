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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dba extends ViewGroup {
    public final /* synthetic */ byte a = 0;
    public AnimatorSet b;
    public boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public final /* synthetic */ ScrollView n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dba(eba ebaVar, Context context) {
        super(context);
        this.n = ebaVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
    }

    public final void a() {
        zhb zhbVar = (zhb) this.n;
        byte b = 1;
        zhbVar.L = true;
        ArrayList arrayList = zhbVar.e;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.h;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        arrayList.clear();
        for (int i = 0; i < arrayList2.size(); i++) {
            ((pj5) arrayList2.get(i)).setOnClickListener(null);
        }
        c();
        this.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        this.b = animatorSet;
        animatorSet.addListener(new yhb(this, arrayList2, b));
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        ArrayList arrayList5 = this.d;
        arrayList5.clear();
        this.e.clear();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            pj5 pj5Var = (pj5) arrayList2.get(i2);
            arrayList5.add(pj5Var);
            arrayList4.add(ObjectAnimator.ofFloat(pj5Var, (Property<pj5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList4.add(ObjectAnimator.ofFloat(pj5Var, (Property<pj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList4.add(ObjectAnimator.ofFloat(pj5Var, (Property<pj5, Float>) View.ALPHA, 1.0f, 0.0f));
        }
        requestLayout();
    }

    public final void b(boolean z) {
        eba ebaVar = (eba) this.n;
        byte b = 1;
        ebaVar.L = true;
        ArrayList arrayList = ebaVar.e;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.h;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        arrayList.clear();
        for (int i = 0; i < arrayList2.size(); i++) {
            ((pj5) arrayList2.get(i)).setOnClickListener(null);
        }
        c();
        if (z) {
            this.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            this.b = animatorSet;
            animatorSet.addListener(new cba(this, arrayList2, b));
            ArrayList arrayList4 = this.f;
            arrayList4.clear();
            ArrayList arrayList5 = this.d;
            arrayList5.clear();
            this.e.clear();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                pj5 pj5Var = (pj5) arrayList2.get(i2);
                arrayList5.add(pj5Var);
                arrayList4.add(ObjectAnimator.ofFloat(pj5Var, (Property<pj5, Float>) View.SCALE_X, 1.0f, 0.01f));
                arrayList4.add(ObjectAnimator.ofFloat(pj5Var, (Property<pj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
                arrayList4.add(ObjectAnimator.ofFloat(pj5Var, (Property<pj5, Float>) View.ALPHA, 1.0f, 0.0f));
            }
        } else {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                removeView((View) arrayList2.get(i3));
            }
            arrayList3.clear();
            this.b = null;
            this.c = false;
            ebaVar.b.setAllowDrawCursor(true);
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
    /* JADX WARN: Removed duplicated region for block: B:118:0x033a  */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int E;
        int i3;
        int i4;
        ?? r7;
        int i5;
        int i6;
        int i7;
        int i8;
        char c;
        int E2;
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
                eba ebaVar = (eba) scrollView;
                l7 l7Var = ebaVar.b;
                int childCount = getChildCount();
                int size = View.MeasureSpec.getSize(i);
                int M = size - nm.M(28.0f);
                int M2 = nm.M(10.0f);
                int M3 = nm.M(10.0f);
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (i13 < childCount) {
                    View childAt = getChildAt(i13);
                    int i16 = childCount;
                    if (childAt instanceof pj5) {
                        i5 = i13;
                        int i17 = i14;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(28.0f), TLObject.FLAG_30));
                        boolean contains = arrayList2.contains(childAt);
                        if (contains || childAt.getMeasuredWidth() + i17 <= M) {
                            i6 = i17;
                        } else {
                            M2 = g59.v(4.0f, childAt.getMeasuredHeight(), M2);
                            i6 = 0;
                        }
                        if (childAt.getMeasuredWidth() + i15 > M) {
                            M3 = g59.v(4.0f, childAt.getMeasuredHeight(), M3);
                            i15 = 0;
                        }
                        int M4 = nm.M(14.0f) + i6;
                        if (!this.c) {
                            if (contains) {
                                childAt.setTranslationX(nm.M(14.0f) + i15);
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
                                    i6 = g59.v(6.0f, childAt.getMeasuredWidth(), i6);
                                }
                                i15 = g59.v(6.0f, childAt.getMeasuredWidth(), i15);
                                i14 = i6;
                            }
                        }
                        i7 = M;
                        if (!contains) {
                        }
                        i15 = g59.v(6.0f, childAt.getMeasuredWidth(), i15);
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
                if (nm.S1()) {
                    E = nm.M(376.0f) / 3;
                } else {
                    Point point = nm.q;
                    E = vs8.E(154.0f, Math.min(point.x, point.y), 3);
                }
                if (i18 - i19 < E) {
                    M2 += nm.M(36.0f);
                    i3 = 0;
                } else {
                    i3 = i19;
                }
                if (i18 - i15 < E) {
                    M3 += nm.M(36.0f);
                }
                l7Var.measure(View.MeasureSpec.makeMeasureSpec(i18 - i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(28.0f), TLObject.FLAG_30));
                l7Var.u(l7Var.getMeasuredWidth() > ebaVar.c, true);
                if (!this.c) {
                    int M5 = nm.M(38.0f) + M3;
                    int M6 = nm.M(16.0f) + i3;
                    ebaVar.M = M2;
                    if (this.b != null) {
                        int M7 = nm.M(38.0f) + M2;
                        float f4 = ebaVar.N;
                        float f5 = M7;
                        if (f4 != f5) {
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f5);
                            ofFloat.addUpdateListener(new k6a(ebaVar, (byte) 4));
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
                        float f7 = ebaVar.M;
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
                        ebaVar.N = M5;
                        l7Var.setTranslationX(M6);
                        l7Var.setTranslationY(ebaVar.M);
                    }
                } else if (this.b != null && !ebaVar.L && arrayList2.isEmpty()) {
                    l7Var.bringPointIntoView(l7Var.getSelectionStart());
                }
                setMeasuredDimension(size, (int) ebaVar.N);
                break;
            default:
                zhb zhbVar = (zhb) scrollView;
                ohb ohbVar = zhbVar.h;
                l7 l7Var2 = zhbVar.b;
                int childCount2 = getChildCount();
                int size2 = View.MeasureSpec.getSize(i);
                int M8 = size2 - nm.M(14.0f);
                int M9 = nm.M(10.0f);
                int M10 = nm.M(10.0f);
                int i20 = M9;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                while (i21 < childCount2) {
                    View childAt2 = getChildAt(i21);
                    ohb ohbVar2 = ohbVar;
                    if (childAt2 instanceof pj5) {
                        i9 = childCount2;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(28.0f), TLObject.FLAG_30));
                        boolean contains2 = arrayList2.contains(childAt2);
                        if (contains2 || childAt2.getMeasuredWidth() + i22 <= M8) {
                            i10 = i22;
                        } else {
                            i20 = g59.v(4.0f, childAt2.getMeasuredHeight(), i20);
                            i10 = 0;
                        }
                        if (childAt2.getMeasuredWidth() + i23 > M8) {
                            z = contains2;
                            M10 = g59.v(4.0f, childAt2.getMeasuredHeight(), M10);
                            i11 = 0;
                        } else {
                            z = contains2;
                            i11 = i23;
                        }
                        int M11 = nm.M(7.0f) + i10;
                        i12 = M8;
                        if (!this.c) {
                            if (z) {
                                childAt2.setTranslationX(nm.M(7.0f) + i11);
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
                            i10 = g59.v(4.0f, childAt2.getMeasuredWidth(), i10);
                        }
                        i23 = g59.v(f, childAt2.getMeasuredWidth(), i11);
                        i22 = i10;
                    } else {
                        i9 = childCount2;
                        i12 = M8;
                    }
                    i21++;
                    ohbVar = ohbVar2;
                    childCount2 = i9;
                    M8 = i12;
                }
                ohb ohbVar3 = ohbVar;
                int i24 = M8;
                if (nm.S1()) {
                    E2 = nm.M(394.0f) / 3;
                } else {
                    Point point2 = nm.q;
                    E2 = vs8.E(136.0f, Math.min(point2.x, point2.y), 3);
                }
                if (i24 - i22 < E2) {
                    i20 += nm.M(36.0f);
                    i22 = 0;
                }
                if (i24 - i23 < E2) {
                    M10 += nm.M(36.0f);
                }
                l7Var2.measure(View.MeasureSpec.makeMeasureSpec(i24 - i22, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(28.0f), TLObject.FLAG_30));
                l7Var2.u(l7Var2.getMeasuredWidth() > zhbVar.c, true);
                if (!this.c) {
                    int M12 = nm.M(38.0f) + M10;
                    int M13 = nm.M(16.0f) + i22;
                    zhbVar.M = i20;
                    if (this.b != null) {
                        int M14 = nm.M(38.0f) + i20;
                        zhbVar.O = M14;
                        float f10 = zhbVar.N;
                        float f11 = M14;
                        if (f10 != f11) {
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f10, f11);
                            ofFloat2.addUpdateListener(new ogb(zhbVar, (byte) 3));
                            arrayList.add(ofFloat2);
                        }
                        float f12 = M13;
                        if (l7Var2.getTranslationX() != f12) {
                            arrayList.add(ObjectAnimator.ofFloat(l7Var2, (Property<l7, Float>) property, f12));
                        }
                        float translationY2 = l7Var2.getTranslationY();
                        float f13 = zhbVar.M;
                        if (translationY2 != f13) {
                            arrayList.add(ObjectAnimator.ofFloat(l7Var2, (Property<l7, Float>) property2, f13));
                        }
                        l7Var2.setAllowDrawCursor(false);
                        this.b.playTogether(arrayList);
                        this.b.setDuration(180L);
                        this.b.setInterpolator(new LinearInterpolator());
                        this.b.start();
                        this.c = true;
                        if (ohbVar3 != null) {
                            ohbVar3.run();
                        }
                    } else {
                        zhbVar.O = M12;
                        zhbVar.N = M12;
                        l7Var2.setTranslationX(M13);
                        l7Var2.setTranslationY(zhbVar.M);
                        if (ohbVar3 != null) {
                            ohbVar3.run();
                        }
                        if (zhbVar.P) {
                            post(new ghb(this, (byte) 1));
                            zhbVar.P = false;
                        }
                    }
                } else if (this.b != null) {
                    if (!zhbVar.L && arrayList2.isEmpty()) {
                        l7Var2.bringPointIntoView(l7Var2.getSelectionStart());
                    }
                    if (zhbVar.P) {
                        zhbVar.fullScroll(yv7.N1);
                        zhbVar.P = false;
                    }
                }
                setMeasuredDimension(size2, (int) zhbVar.N);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dba(zhb zhbVar, Context context) {
        super(context);
        this.n = zhbVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
    }
}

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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class raa extends ViewGroup {
    public final /* synthetic */ byte a = 1;
    public AnimatorSet b;
    public boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public final /* synthetic */ ScrollView n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public raa(saa saaVar, Context context) {
        super(context);
        this.n = saaVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
    }

    public final void a() {
        bib bibVar = (bib) this.n;
        byte b = 1;
        bibVar.I = true;
        ArrayList arrayList = bibVar.e;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.h;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        arrayList.clear();
        for (int i = 0; i < arrayList2.size(); i++) {
            ((li5) arrayList2.get(i)).setOnClickListener(null);
        }
        c();
        this.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        this.b = animatorSet;
        animatorSet.addListener(new aib(this, arrayList2, b));
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        ArrayList arrayList5 = this.d;
        arrayList5.clear();
        this.e.clear();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            li5 li5Var = (li5) arrayList2.get(i2);
            arrayList5.add(li5Var);
            arrayList4.add(ObjectAnimator.ofFloat(li5Var, (Property<li5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList4.add(ObjectAnimator.ofFloat(li5Var, (Property<li5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList4.add(ObjectAnimator.ofFloat(li5Var, (Property<li5, Float>) View.ALPHA, 1.0f, 0.0f));
        }
        requestLayout();
    }

    public final void b(boolean z) {
        saa saaVar = (saa) this.n;
        byte b = 1;
        saaVar.I = true;
        ArrayList arrayList = saaVar.e;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.h;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        arrayList.clear();
        for (int i = 0; i < arrayList2.size(); i++) {
            ((li5) arrayList2.get(i)).setOnClickListener(null);
        }
        c();
        if (z) {
            this.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            this.b = animatorSet;
            animatorSet.addListener(new qaa(this, arrayList2, b));
            ArrayList arrayList4 = this.f;
            arrayList4.clear();
            ArrayList arrayList5 = this.d;
            arrayList5.clear();
            this.e.clear();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                li5 li5Var = (li5) arrayList2.get(i2);
                arrayList5.add(li5Var);
                arrayList4.add(ObjectAnimator.ofFloat(li5Var, (Property<li5, Float>) View.SCALE_X, 1.0f, 0.01f));
                arrayList4.add(ObjectAnimator.ofFloat(li5Var, (Property<li5, Float>) View.SCALE_Y, 1.0f, 0.01f));
                arrayList4.add(ObjectAnimator.ofFloat(li5Var, (Property<li5, Float>) View.ALPHA, 1.0f, 0.0f));
            }
        } else {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                removeView((View) arrayList2.get(i3));
            }
            arrayList3.clear();
            this.b = null;
            this.c = false;
            saaVar.b.setAllowDrawCursor(true);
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
    /* JADX WARN: Removed duplicated region for block: B:118:0x033e  */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v4 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int E;
        int i3;
        ?? r8;
        int i4;
        int i5;
        int i6;
        int i7;
        char c;
        int E2;
        int i8;
        int i9;
        boolean z;
        int i10;
        int i11;
        float f;
        byte b = this.a;
        ScrollView scrollView = this.n;
        ArrayList arrayList = this.f;
        ArrayList arrayList2 = this.h;
        Property property = View.TRANSLATION_X;
        Property property2 = View.TRANSLATION_Y;
        switch (b) {
            case 0:
                saa saaVar = (saa) scrollView;
                n7 n7Var = saaVar.b;
                int childCount = getChildCount();
                int size = View.MeasureSpec.getSize(i);
                int M = size - am.M(28.0f);
                int M2 = am.M(10.0f);
                int M3 = am.M(10.0f);
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (i12 < childCount) {
                    View childAt = getChildAt(i12);
                    int i15 = childCount;
                    if (childAt instanceof li5) {
                        i4 = i12;
                        int i16 = i13;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(28.0f), TLObject.FLAG_30));
                        boolean contains = arrayList2.contains(childAt);
                        if (contains || childAt.getMeasuredWidth() + i16 <= M) {
                            i5 = i16;
                        } else {
                            M2 = gp9.w(4.0f, childAt.getMeasuredHeight(), M2);
                            i5 = 0;
                        }
                        if (childAt.getMeasuredWidth() + i14 > M) {
                            M3 = gp9.w(4.0f, childAt.getMeasuredHeight(), M3);
                            i14 = 0;
                        }
                        int M4 = am.M(14.0f) + i5;
                        if (!this.c) {
                            if (contains) {
                                childAt.setTranslationX(am.M(14.0f) + i14);
                                childAt.setTranslationY(M3);
                            } else {
                                if (arrayList2.isEmpty()) {
                                    i6 = M;
                                    childAt.setTranslationX(M4);
                                    childAt.setTranslationY(M2);
                                } else {
                                    float f2 = M4;
                                    i6 = M;
                                    if (childAt.getTranslationX() != f2) {
                                        i7 = 1;
                                        c = 0;
                                        arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property, f2));
                                    } else {
                                        i7 = 1;
                                        c = 0;
                                    }
                                    float f3 = M2;
                                    if (childAt.getTranslationY() != f3) {
                                        float[] fArr = new float[i7];
                                        fArr[c] = f3;
                                        arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property2, fArr));
                                    }
                                }
                                if (!contains) {
                                    i5 = gp9.w(6.0f, childAt.getMeasuredWidth(), i5);
                                }
                                i14 = gp9.w(6.0f, childAt.getMeasuredWidth(), i14);
                                i13 = i5;
                            }
                        }
                        i6 = M;
                        if (!contains) {
                        }
                        i14 = gp9.w(6.0f, childAt.getMeasuredWidth(), i14);
                        i13 = i5;
                    } else {
                        i6 = M;
                        i4 = i12;
                    }
                    i12 = i4 + 1;
                    childCount = i15;
                    M = i6;
                }
                int i17 = M;
                int i18 = i13;
                if (am.R1()) {
                    E = am.M(376.0f) / 3;
                } else {
                    Point point = am.q;
                    E = zr8.E(154.0f, Math.min(point.x, point.y), 3);
                }
                if (i17 - i18 < E) {
                    M2 += am.M(36.0f);
                    i3 = 0;
                } else {
                    i3 = i18;
                }
                if (i17 - i14 < E) {
                    M3 += am.M(36.0f);
                }
                n7Var.measure(View.MeasureSpec.makeMeasureSpec(i17 - i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(28.0f), TLObject.FLAG_30));
                n7Var.u(n7Var.getMeasuredWidth() > saaVar.c, true);
                if (!this.c) {
                    int M5 = am.M(38.0f) + M3;
                    int M6 = am.M(16.0f) + i3;
                    saaVar.J = M2;
                    if (this.b != null) {
                        int M7 = am.M(38.0f) + M2;
                        float f4 = saaVar.K;
                        float f5 = M7;
                        if (f4 != f5) {
                            r8 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f5);
                            ofFloat.addUpdateListener(new oaa(saaVar, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat);
                        } else {
                            r8 = 0;
                        }
                        float f6 = M6;
                        if (n7Var.getTranslationX() != f6) {
                            float[] fArr2 = new float[1];
                            fArr2[r8] = f6;
                            arrayList.add(ObjectAnimator.ofFloat(n7Var, (Property<n7, Float>) property, fArr2));
                        }
                        float translationY = n7Var.getTranslationY();
                        float f7 = saaVar.J;
                        if (translationY != f7) {
                            float[] fArr3 = new float[1];
                            fArr3[r8] = f7;
                            arrayList.add(ObjectAnimator.ofFloat(n7Var, (Property<n7, Float>) property2, fArr3));
                        }
                        n7Var.setAllowDrawCursor(r8);
                        this.b.playTogether(arrayList);
                        this.b.setDuration(180L);
                        this.b.setInterpolator(new LinearInterpolator());
                        this.b.start();
                        this.c = true;
                    } else {
                        saaVar.K = M5;
                        n7Var.setTranslationX(M6);
                        n7Var.setTranslationY(saaVar.J);
                    }
                } else if (this.b != null && !saaVar.I && arrayList2.isEmpty()) {
                    n7Var.bringPointIntoView(n7Var.getSelectionStart());
                }
                setMeasuredDimension(size, (int) saaVar.K);
                break;
            default:
                bib bibVar = (bib) scrollView;
                qhb qhbVar = bibVar.h;
                n7 n7Var2 = bibVar.b;
                int childCount2 = getChildCount();
                int size2 = View.MeasureSpec.getSize(i);
                int M8 = size2 - am.M(14.0f);
                int M9 = am.M(10.0f);
                int M10 = am.M(10.0f);
                int i19 = M9;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                while (i20 < childCount2) {
                    View childAt2 = getChildAt(i20);
                    qhb qhbVar2 = qhbVar;
                    if (childAt2 instanceof li5) {
                        i8 = childCount2;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(28.0f), TLObject.FLAG_30));
                        boolean contains2 = arrayList2.contains(childAt2);
                        if (contains2 || childAt2.getMeasuredWidth() + i21 <= M8) {
                            i9 = i21;
                        } else {
                            i19 = gp9.w(4.0f, childAt2.getMeasuredHeight(), i19);
                            i9 = 0;
                        }
                        if (childAt2.getMeasuredWidth() + i22 > M8) {
                            z = contains2;
                            M10 = gp9.w(4.0f, childAt2.getMeasuredHeight(), M10);
                            i10 = 0;
                        } else {
                            z = contains2;
                            i10 = i22;
                        }
                        int M11 = am.M(7.0f) + i9;
                        i11 = M8;
                        if (!this.c) {
                            if (z) {
                                childAt2.setTranslationX(am.M(7.0f) + i10);
                                childAt2.setTranslationY(M10);
                            } else if (arrayList2.isEmpty()) {
                                childAt2.setTranslationX(M11);
                                childAt2.setTranslationY(i19);
                            } else {
                                float f8 = M11;
                                if (childAt2.getTranslationX() != f8) {
                                    arrayList.add(ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) property, f8));
                                }
                                float f9 = i19;
                                if (childAt2.getTranslationY() != f9) {
                                    arrayList.add(ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) property2, f9));
                                }
                            }
                        }
                        if (z) {
                            f = 4.0f;
                        } else {
                            f = 4.0f;
                            i9 = gp9.w(4.0f, childAt2.getMeasuredWidth(), i9);
                        }
                        i22 = gp9.w(f, childAt2.getMeasuredWidth(), i10);
                        i21 = i9;
                    } else {
                        i8 = childCount2;
                        i11 = M8;
                    }
                    i20++;
                    qhbVar = qhbVar2;
                    childCount2 = i8;
                    M8 = i11;
                }
                qhb qhbVar3 = qhbVar;
                int i23 = M8;
                if (am.R1()) {
                    E2 = am.M(394.0f) / 3;
                } else {
                    Point point2 = am.q;
                    E2 = zr8.E(136.0f, Math.min(point2.x, point2.y), 3);
                }
                if (i23 - i21 < E2) {
                    i19 += am.M(36.0f);
                    i21 = 0;
                }
                if (i23 - i22 < E2) {
                    M10 += am.M(36.0f);
                }
                n7Var2.measure(View.MeasureSpec.makeMeasureSpec(i23 - i21, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(28.0f), TLObject.FLAG_30));
                n7Var2.u(n7Var2.getMeasuredWidth() > bibVar.c, true);
                if (!this.c) {
                    int M12 = am.M(38.0f) + M10;
                    int M13 = am.M(16.0f) + i21;
                    bibVar.J = i19;
                    if (this.b != null) {
                        int M14 = am.M(38.0f) + i19;
                        bibVar.L = M14;
                        float f10 = bibVar.K;
                        float f11 = M14;
                        if (f10 != f11) {
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f10, f11);
                            ofFloat2.addUpdateListener(new oaa(bibVar, (byte) 29));
                            arrayList.add(ofFloat2);
                        }
                        float f12 = M13;
                        if (n7Var2.getTranslationX() != f12) {
                            arrayList.add(ObjectAnimator.ofFloat(n7Var2, (Property<n7, Float>) property, f12));
                        }
                        float translationY2 = n7Var2.getTranslationY();
                        float f13 = bibVar.J;
                        if (translationY2 != f13) {
                            arrayList.add(ObjectAnimator.ofFloat(n7Var2, (Property<n7, Float>) property2, f13));
                        }
                        n7Var2.setAllowDrawCursor(false);
                        this.b.playTogether(arrayList);
                        this.b.setDuration(180L);
                        this.b.setInterpolator(new LinearInterpolator());
                        this.b.start();
                        this.c = true;
                        if (qhbVar3 != null) {
                            qhbVar3.run();
                        }
                    } else {
                        bibVar.L = M12;
                        bibVar.K = M12;
                        n7Var2.setTranslationX(M13);
                        n7Var2.setTranslationY(bibVar.J);
                        if (qhbVar3 != null) {
                            qhbVar3.run();
                        }
                        if (bibVar.M) {
                            post(new lab((Object) this, (byte) 16));
                            bibVar.M = false;
                        }
                    }
                } else if (this.b != null) {
                    if (!bibVar.I && arrayList2.isEmpty()) {
                        n7Var2.bringPointIntoView(n7Var2.getSelectionStart());
                    }
                    if (bibVar.M) {
                        bibVar.fullScroll(ru7.N1);
                        bibVar.M = false;
                    }
                }
                setMeasuredDimension(size2, (int) bibVar.K);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public raa(bib bibVar, Context context) {
        super(context);
        this.n = bibVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
    }
}

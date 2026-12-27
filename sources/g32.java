// default package

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g32 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ g32(r32 r32Var, int i, int i2, m52 m52Var, boolean z, iy0 iy0Var) {
        this.e = r32Var;
        this.c = i;
        this.d = i2;
        this.f = m52Var;
        this.b = z;
        this.g = iy0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.g;
        int i = this.d;
        int i2 = this.c;
        boolean z = this.b;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                m52 m52Var = (m52) obj2;
                iy0 iy0Var = (iy0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = fr2.f(floatValue, i2, i);
                s42 s42Var = ((r32) obj3).e;
                g42 g42Var = s42Var.K1;
                a aVar = s42Var.j2;
                o3b o3bVar = s42Var.k2;
                if (g42Var != m52Var && s42Var.L1 != m52Var) {
                    m52Var.setCustomActionBarBackground(i);
                    m52Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    break;
                } else {
                    s42Var.p3 = f;
                    s42Var.o3 = true;
                    if (aVar != null) {
                        aVar.updateColors();
                        aVar.invalidate();
                    }
                    s42Var.M4.a(f);
                    s42Var.o1();
                    k32 k32Var = s42Var.h1;
                    if (k32Var != null) {
                        k32Var.invalidate();
                    }
                    m52Var.setCustomActionBarBackground(f);
                    m52Var.setCustomActionBarColorsOverride(s42Var.e1);
                    s42Var.K1.invalidate();
                    s42Var.B2.invalidate();
                    iy0Var.b(aVar, floatValue);
                    if (o3bVar != null) {
                        int a = iy0Var.a(fqd.A6);
                        o3bVar.setTitleColor(a);
                        o3bVar.d0(a, false);
                        o3bVar.c0(iy0Var.a(fqd.o8), false);
                        o3bVar.i0();
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                v87 v87Var = ((rm9) obj3).e;
                pn9 pn9Var = (pn9) v87Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= pn9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - pn9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                pn9Var.invalidate();
                tm9 tm9Var = (tm9) v87Var.h;
                if (tm9Var != null) {
                    tm9Var.f();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ g32(rm9 rm9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = rm9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}

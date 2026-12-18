// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ny4 extends ViewGroup {
    public AnimatorSet a;
    public boolean b;
    public final ArrayList c;
    public eo5 d;
    public final ArrayList e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ oy4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny4(oy4 oy4Var, Context context) {
        super(context);
        this.r = oy4Var;
        this.c = new ArrayList();
        this.e = new ArrayList();
        this.f = -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        int E;
        byte b;
        byte b2;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - cm.M(26.0f);
        int M2 = cm.M(10.0f);
        int M3 = cm.M(10.0f);
        byte b3 = 0;
        if (!this.b) {
            this.n = 0;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            arrayList = this.c;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt instanceof eo5) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30));
                ArrayList arrayList2 = this.e;
                boolean contains = arrayList2.contains(childAt);
                if (contains) {
                    b2 = b3;
                } else {
                    b2 = b3;
                    if (childAt.getMeasuredWidth() + i4 > M) {
                        M2 = le9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i4 = b2;
                    }
                }
                if (childAt.getMeasuredWidth() + i5 > M) {
                    M3 = le9.w(8.0f, childAt.getMeasuredHeight(), M3);
                    i5 = b2;
                }
                int M4 = cm.M(13.0f) + i4;
                if (!this.b) {
                    if (contains) {
                        childAt.setTranslationX(cm.M(13.0f) + i5);
                        childAt.setTranslationY(M3);
                    } else if (arrayList2.isEmpty()) {
                        childAt.setTranslationX(M4);
                        childAt.setTranslationY(M2);
                        this.n = Math.max(this.n, M2);
                    } else {
                        float f = M4;
                        if (childAt.getTranslationX() != f) {
                            float[] fArr = new float[1];
                            fArr[b2] = f;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.TRANSLATION_X, fArr));
                        }
                        float f2 = M2;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr2 = new float[1];
                            fArr2[b2] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.TRANSLATION_Y, fArr2));
                        }
                        this.n = Math.max(this.n, M2);
                    }
                }
                if (!contains) {
                    i4 = le9.w(9.0f, childAt.getMeasuredWidth(), i4);
                }
                i5 = le9.w(9.0f, childAt.getMeasuredWidth(), i5);
            } else {
                b2 = b3;
            }
            i3++;
            b3 = b2;
        }
        byte b4 = b3;
        if (cm.R1()) {
            E = cm.M(372.0f) / 3;
        } else {
            Point point = cm.q;
            E = wz8.E(158.0f, Math.min(point.x, point.y), 3);
        }
        if (M - i4 < E) {
            M2 += cm.M(40.0f);
        }
        if (M - i5 < E) {
            M3 += cm.M(40.0f);
        }
        boolean z = this.b;
        oy4 oy4Var = this.r;
        if (z) {
            b = b4;
        } else {
            int M5 = cm.M(42.0f) + M3;
            oy4Var.n = M2;
            if (this.a != null) {
                this.h = cm.M(42.0f) + M2;
                this.a.playTogether(arrayList);
                b = b4;
                this.a.addListener(new my4(this, b));
                this.f = v18.f(oy4Var.a).p(null, this.f, true);
                this.a.start();
                this.b = true;
            } else {
                b = b4;
                this.h = M5;
            }
        }
        int i6 = this.n;
        oy4Var.e = i6 > 0 ? cm.M(40.0f) + i6 : b;
        setMeasuredDimension(size, this.h);
        ly4 ly4Var = oy4Var.f;
        if (ly4Var != null) {
            ly4Var.a(oy4Var.e);
        }
    }
}

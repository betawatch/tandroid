// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hbf extends ViewGroup {
    public AnimatorSet a;
    public boolean b;
    public final ArrayList c;
    public rj5 d;
    public rj5 e;
    public final /* synthetic */ UsersSelectActivity f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hbf(UsersSelectActivity usersSelectActivity, Context context) {
        super(context);
        this.f = usersSelectActivity;
        this.c = new ArrayList();
    }

    public final void a(rj5 rj5Var, boolean z) {
        UsersSelectActivity usersSelectActivity = this.f;
        usersSelectActivity.T.add(rj5Var);
        long uid = rj5Var.getUid();
        if (uid > -9223372036854775801L) {
            usersSelectActivity.x++;
        }
        usersSelectActivity.S.k(uid, rj5Var);
        l7 l7Var = usersSelectActivity.c;
        l7Var.u(false, TextUtils.isEmpty(l7Var.getText()));
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.a.setupEndValues();
            this.a.cancel();
        }
        this.b = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.a = animatorSet2;
            animatorSet2.addListener(new eza(this, (byte) 27));
            this.a.setDuration(150L);
            this.d = rj5Var;
            ArrayList arrayList = this.c;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<rj5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<rj5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<rj5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(rj5Var);
    }

    public final void b(rj5 rj5Var) {
        UsersSelectActivity usersSelectActivity = this.f;
        usersSelectActivity.w = true;
        long uid = rj5Var.getUid();
        if (uid > -9223372036854775801L) {
            usersSelectActivity.x--;
        }
        usersSelectActivity.S.l(uid);
        usersSelectActivity.T.remove(rj5Var);
        rj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            this.a.cancel();
        }
        this.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a = animatorSet2;
        animatorSet2.addListener(new wa8((Object) this, (Object) rj5Var, (byte) 23));
        this.a.setDuration(150L);
        this.e = rj5Var;
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<rj5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<rj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<rj5, Float>) View.ALPHA, 1.0f, 0.0f));
        requestLayout();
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
        Property property;
        Property property2;
        ArrayList arrayList;
        int E;
        int i3;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - nm.M(26.0f);
        int M2 = nm.M(10.0f);
        int M3 = nm.M(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            property = View.TRANSLATION_Y;
            property2 = View.TRANSLATION_X;
            arrayList = this.c;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof rj5) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.e && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = y69.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = y69.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = nm.M(13.0f) + i5;
                if (!this.b) {
                    rj5 rj5Var = this.e;
                    if (childAt == rj5Var) {
                        childAt.setTranslationX(nm.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (rj5Var != null) {
                        float f = M4;
                        if (childAt.getTranslationX() != f) {
                            i3 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property2, f));
                        } else {
                            i3 = 1;
                        }
                        float f2 = M2;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr = new float[i3];
                            fArr[0] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property, fArr));
                        }
                    } else {
                        childAt.setTranslationX(M4);
                        childAt.setTranslationY(M2);
                    }
                }
                if (childAt != this.e) {
                    i5 = y69.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = y69.v(9.0f, childAt.getMeasuredWidth(), i6);
            }
            i4++;
        }
        if (nm.S1()) {
            E = nm.M(372.0f) / 3;
        } else {
            Point point = nm.q;
            E = nu8.E(158.0f, Math.min(point.x, point.y), 3);
        }
        if (M - i5 < E) {
            M2 += nm.M(40.0f);
            i5 = 0;
        }
        if (M - i6 < E) {
            M3 += nm.M(40.0f);
        }
        UsersSelectActivity usersSelectActivity = this.f;
        usersSelectActivity.c.measure(View.MeasureSpec.makeMeasureSpec(M - i5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_30));
        if (!this.b) {
            int M5 = nm.M(42.0f) + M3;
            int M6 = nm.M(16.0f) + i5;
            usersSelectActivity.V = M2;
            if (this.a != null) {
                int M7 = nm.M(42.0f) + M2;
                if (usersSelectActivity.H != M7) {
                    arrayList.add(ObjectAnimator.ofInt(usersSelectActivity, "containerHeight", M7));
                }
                float f3 = M6;
                if (usersSelectActivity.c.getTranslationX() != f3) {
                    arrayList.add(ObjectAnimator.ofFloat(usersSelectActivity.c, (Property<l7, Float>) property2, f3));
                }
                float translationY = usersSelectActivity.c.getTranslationY();
                float f4 = usersSelectActivity.V;
                if (translationY != f4) {
                    arrayList.add(ObjectAnimator.ofFloat(usersSelectActivity.c, (Property<l7, Float>) property, f4));
                }
                usersSelectActivity.c.setAllowDrawCursor(false);
                this.a.playTogether(arrayList);
                this.a.start();
                this.b = true;
            } else {
                usersSelectActivity.H = M5;
                usersSelectActivity.c.setTranslationX(M6);
                usersSelectActivity.c.setTranslationY(usersSelectActivity.V);
            }
        } else if (this.a != null && !usersSelectActivity.w && this.e == null) {
            l7 l7Var = usersSelectActivity.c;
            l7Var.bringPointIntoView(l7Var.getSelectionStart());
        }
        setMeasuredDimension(size, usersSelectActivity.H);
    }
}

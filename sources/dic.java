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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dic extends ViewGroup {
    public AnimatorSet a;
    public boolean b;
    public final ArrayList c;
    public ug5 d;
    public ug5 e;
    public final /* synthetic */ UsersSelectActivity f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dic(UsersSelectActivity usersSelectActivity, Context context) {
        super(context);
        this.f = usersSelectActivity;
        this.c = new ArrayList();
    }

    public final void a(ug5 ug5Var, boolean z) {
        UsersSelectActivity usersSelectActivity = this.f;
        usersSelectActivity.Q.add(ug5Var);
        long uid = ug5Var.getUid();
        if (uid > -9223372036854775801L) {
            usersSelectActivity.x++;
        }
        usersSelectActivity.P.k(uid, ug5Var);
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
            animatorSet2.addListener(new kfb(this, (byte) 16));
            this.a.setDuration(150L);
            this.d = ug5Var;
            ArrayList arrayList = this.c;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<ug5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<ug5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<ug5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(ug5Var);
    }

    public final void b(ug5 ug5Var) {
        UsersSelectActivity usersSelectActivity = this.f;
        usersSelectActivity.w = true;
        long uid = ug5Var.getUid();
        if (uid > -9223372036854775801L) {
            usersSelectActivity.x--;
        }
        usersSelectActivity.P.l(uid);
        usersSelectActivity.Q.remove(ug5Var);
        ug5Var.setOnClickListener(null);
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            this.a.cancel();
        }
        this.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a = animatorSet2;
        animatorSet2.addListener(new aj8((Object) this, (Object) ug5Var, (byte) 20));
        this.a.setDuration(150L);
        this.e = ug5Var;
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<ug5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<ug5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<ug5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        int D;
        int i3;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - ol.M(26.0f);
        int M2 = ol.M(10.0f);
        int M3 = ol.M(10.0f);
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
            if (childAt instanceof ug5) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.e && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = dn9.w(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = dn9.w(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = ol.M(13.0f) + i5;
                if (!this.b) {
                    ug5 ug5Var = this.e;
                    if (childAt == ug5Var) {
                        childAt.setTranslationX(ol.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (ug5Var != null) {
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
                    i5 = dn9.w(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = dn9.w(9.0f, childAt.getMeasuredWidth(), i6);
            }
            i4++;
        }
        if (ol.P1()) {
            D = ol.M(372.0f) / 3;
        } else {
            Point point = ol.q;
            D = op8.D(158.0f, Math.min(point.x, point.y), 3);
        }
        if (M - i5 < D) {
            M2 += ol.M(40.0f);
            i5 = 0;
        }
        if (M - i6 < D) {
            M3 += ol.M(40.0f);
        }
        UsersSelectActivity usersSelectActivity = this.f;
        usersSelectActivity.c.measure(View.MeasureSpec.makeMeasureSpec(M - i5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), TLObject.FLAG_30));
        if (!this.b) {
            int M5 = ol.M(42.0f) + M3;
            int M6 = ol.M(16.0f) + i5;
            usersSelectActivity.S = M2;
            if (this.a != null) {
                int M7 = ol.M(42.0f) + M2;
                if (usersSelectActivity.E != M7) {
                    arrayList.add(ObjectAnimator.ofInt(usersSelectActivity, "containerHeight", M7));
                }
                float f3 = M6;
                if (usersSelectActivity.c.getTranslationX() != f3) {
                    arrayList.add(ObjectAnimator.ofFloat(usersSelectActivity.c, (Property<l7, Float>) property2, f3));
                }
                float translationY = usersSelectActivity.c.getTranslationY();
                float f4 = usersSelectActivity.S;
                if (translationY != f4) {
                    arrayList.add(ObjectAnimator.ofFloat(usersSelectActivity.c, (Property<l7, Float>) property, f4));
                }
                usersSelectActivity.c.setAllowDrawCursor(false);
                this.a.playTogether(arrayList);
                this.a.start();
                this.b = true;
            } else {
                usersSelectActivity.E = M5;
                usersSelectActivity.c.setTranslationX(M6);
                usersSelectActivity.c.setTranslationY(usersSelectActivity.S);
            }
        } else if (this.a != null && !usersSelectActivity.w && this.e == null) {
            l7 l7Var = usersSelectActivity.c;
            l7Var.bringPointIntoView(l7Var.getSelectionStart());
        }
        setMeasuredDimension(size, usersSelectActivity.E);
    }
}

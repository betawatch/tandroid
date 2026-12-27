// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class lz4 extends ScrollView {
    public final int a;
    public final dv6 b;
    public final ArrayList c;
    public final kz4 d;
    public int e;
    public iz4 f;
    public boolean h;
    public int n;

    public lz4(Context context, int i) {
        super(context);
        this.b = new dv6();
        this.c = new ArrayList();
        this.a = i;
        kz4 kz4Var = new kz4(this, context);
        this.d = kz4Var;
        setVerticalScrollBarEnabled(false);
        addView(kz4Var, hyg.c(-2.0f, -1));
    }

    public void a(ap5 ap5Var) {
        kz4 kz4Var = this.d;
        ArrayList arrayList = kz4Var.c;
        lz4 lz4Var = kz4Var.r;
        lz4Var.c.add(ap5Var);
        if (!ap5Var.d) {
            lz4Var.b.k(ap5Var.getUid(), ap5Var);
        }
        AnimatorSet animatorSet = kz4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            kz4Var.a.setupEndValues();
            kz4Var.a.cancel();
        }
        kz4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        kz4Var.a = animatorSet2;
        animatorSet2.addListener(new jz4(kz4Var, (byte) 1));
        kz4Var.a.setDuration(150L);
        kz4Var.d = ap5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(kz4Var.d, (Property<ap5, Float>) View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(kz4Var.d, (Property<ap5, Float>) View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(kz4Var.d, (Property<ap5, Float>) View.ALPHA, 0.0f, 1.0f));
        kz4Var.addView(ap5Var);
    }

    public void b() {
        kz4 kz4Var = this.d;
        ArrayList arrayList = kz4Var.c;
        lz4 lz4Var = kz4Var.r;
        lz4Var.h = true;
        ArrayList arrayList2 = lz4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = kz4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((ap5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = kz4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            kz4Var.a.setupEndValues();
            kz4Var.a.cancel();
        }
        kz4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        kz4Var.a = animatorSet2;
        animatorSet2.addListener(new v5((Object) kz4Var, (Object) arrayList3, (byte) 25));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            ap5 ap5Var = (ap5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.ALPHA, 1.0f, 0.0f));
        }
        kz4Var.requestLayout();
    }

    public void c(ap5 ap5Var) {
        kz4 kz4Var = this.d;
        ArrayList arrayList = kz4Var.e;
        ArrayList arrayList2 = kz4Var.c;
        lz4 lz4Var = kz4Var.r;
        lz4Var.h = true;
        if (!ap5Var.d) {
            lz4Var.b.l(ap5Var.getUid());
        }
        lz4Var.c.remove(ap5Var);
        ap5Var.setOnClickListener(null);
        AnimatorSet animatorSet = kz4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            kz4Var.a.cancel();
        }
        kz4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        kz4Var.a = animatorSet2;
        animatorSet2.addListener(new v5((Object) kz4Var, (Object) ap5Var, (byte) 24));
        kz4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(ap5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.ALPHA, 1.0f, 0.0f));
        kz4Var.requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float f = this.e;
        float y = motionEvent.getY();
        if (action != 0 || y <= f) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public ViewGroup getSpansContainer() {
        return this.d;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.h) {
            this.h = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = dd9.v(20.0f, this.n, rect.top);
        rect.bottom = dd9.v(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(iz4 iz4Var) {
        this.f = iz4Var;
    }
}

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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class fr4 extends ScrollView {
    public final int a;
    public final xj6 b;
    public final ArrayList c;
    public final er4 d;
    public int e;
    public cr4 f;
    public boolean h;
    public int n;

    public fr4(Context context, int i) {
        super(context);
        this.b = new xj6();
        this.c = new ArrayList();
        this.a = i;
        er4 er4Var = new er4(this, context);
        this.d = er4Var;
        setVerticalScrollBarEnabled(false);
        addView(er4Var, f2i.c(-2.0f, -1));
    }

    public void a(we5 we5Var) {
        er4 er4Var = this.d;
        ArrayList arrayList = er4Var.c;
        fr4 fr4Var = er4Var.r;
        fr4Var.c.add(we5Var);
        if (!we5Var.d) {
            fr4Var.b.k(we5Var.getUid(), we5Var);
        }
        AnimatorSet animatorSet = er4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            er4Var.a.setupEndValues();
            er4Var.a.cancel();
        }
        er4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        er4Var.a = animatorSet2;
        animatorSet2.addListener(new dr4(er4Var, (byte) 1));
        er4Var.a.setDuration(150L);
        er4Var.d = we5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(er4Var.d, (Property<we5, Float>) View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(er4Var.d, (Property<we5, Float>) View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(er4Var.d, (Property<we5, Float>) View.ALPHA, 0.0f, 1.0f));
        er4Var.addView(we5Var);
    }

    public void b() {
        er4 er4Var = this.d;
        ArrayList arrayList = er4Var.c;
        fr4 fr4Var = er4Var.r;
        fr4Var.h = true;
        ArrayList arrayList2 = fr4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = er4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((we5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = er4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            er4Var.a.setupEndValues();
            er4Var.a.cancel();
        }
        er4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        er4Var.a = animatorSet2;
        animatorSet2.addListener(new w5((Object) er4Var, (Object) arrayList3, (byte) 25));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            we5 we5Var = (we5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.ALPHA, 1.0f, 0.0f));
        }
        er4Var.requestLayout();
    }

    public void c(we5 we5Var) {
        er4 er4Var = this.d;
        ArrayList arrayList = er4Var.e;
        ArrayList arrayList2 = er4Var.c;
        fr4 fr4Var = er4Var.r;
        fr4Var.h = true;
        if (!we5Var.d) {
            fr4Var.b.l(we5Var.getUid());
        }
        fr4Var.c.remove(we5Var);
        we5Var.setOnClickListener(null);
        AnimatorSet animatorSet = er4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            er4Var.a.cancel();
        }
        er4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        er4Var.a = animatorSet2;
        animatorSet2.addListener(new w5((Object) er4Var, (Object) we5Var, (byte) 24));
        er4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(we5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.ALPHA, 1.0f, 0.0f));
        er4Var.requestLayout();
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
        rect.top = s98.u(20.0f, this.n, rect.top);
        rect.bottom = s98.u(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(cr4 cr4Var) {
        this.f = cr4Var;
    }
}

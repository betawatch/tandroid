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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class nv4 extends ScrollView {
    public final int a;
    public final sp6 b;
    public final ArrayList c;
    public final mv4 d;
    public int e;
    public kv4 f;
    public boolean h;
    public int n;

    public nv4(Context context, int i) {
        super(context);
        this.b = new sp6();
        this.c = new ArrayList();
        this.a = i;
        mv4 mv4Var = new mv4(this, context);
        this.d = mv4Var;
        setVerticalScrollBarEnabled(false);
        addView(mv4Var, euh.c(-2.0f, -1));
    }

    public void a(rj5 rj5Var) {
        mv4 mv4Var = this.d;
        ArrayList arrayList = mv4Var.c;
        nv4 nv4Var = mv4Var.r;
        nv4Var.c.add(rj5Var);
        if (!rj5Var.d) {
            nv4Var.b.k(rj5Var.getUid(), rj5Var);
        }
        AnimatorSet animatorSet = mv4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            mv4Var.a.setupEndValues();
            mv4Var.a.cancel();
        }
        mv4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        mv4Var.a = animatorSet2;
        animatorSet2.addListener(new lv4(mv4Var, (byte) 1));
        mv4Var.a.setDuration(150L);
        mv4Var.d = rj5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(mv4Var.d, (Property<rj5, Float>) View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(mv4Var.d, (Property<rj5, Float>) View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(mv4Var.d, (Property<rj5, Float>) View.ALPHA, 0.0f, 1.0f));
        mv4Var.addView(rj5Var);
    }

    public void b() {
        mv4 mv4Var = this.d;
        ArrayList arrayList = mv4Var.c;
        nv4 nv4Var = mv4Var.r;
        nv4Var.h = true;
        ArrayList arrayList2 = nv4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = mv4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((rj5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = mv4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            mv4Var.a.setupEndValues();
            mv4Var.a.cancel();
        }
        mv4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        mv4Var.a = animatorSet2;
        animatorSet2.addListener(new u5((Object) mv4Var, (Object) arrayList3, (byte) 25));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            rj5 rj5Var = (rj5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(rj5Var, (Property<rj5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(rj5Var, (Property<rj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(rj5Var, (Property<rj5, Float>) View.ALPHA, 1.0f, 0.0f));
        }
        mv4Var.requestLayout();
    }

    public void c(rj5 rj5Var) {
        mv4 mv4Var = this.d;
        ArrayList arrayList = mv4Var.e;
        ArrayList arrayList2 = mv4Var.c;
        nv4 nv4Var = mv4Var.r;
        nv4Var.h = true;
        if (!rj5Var.d) {
            nv4Var.b.l(rj5Var.getUid());
        }
        nv4Var.c.remove(rj5Var);
        rj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = mv4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            mv4Var.a.cancel();
        }
        mv4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        mv4Var.a = animatorSet2;
        animatorSet2.addListener(new u5((Object) mv4Var, (Object) rj5Var, (byte) 24));
        mv4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(rj5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(rj5Var, (Property<rj5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(rj5Var, (Property<rj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(rj5Var, (Property<rj5, Float>) View.ALPHA, 1.0f, 0.0f));
        mv4Var.requestLayout();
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
        rect.top = y69.v(20.0f, this.n, rect.top);
        rect.bottom = y69.v(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(kv4 kv4Var) {
        this.f = kv4Var;
    }
}

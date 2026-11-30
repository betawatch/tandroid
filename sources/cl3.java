// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cl3 extends LinearLayout {
    public float a;
    public Runnable b;
    public yt2 c;
    public boolean d;
    public ValueAnimator e;
    public final m49 f;
    public final TextView h;
    public final mpb n;
    public int r;
    public int s;
    public final int w;

    public cl3(Context context) {
        super(context);
        this.r = -1;
        this.w = pdc.t0;
        setGravity(17);
        setOrientation(1);
        setOnTouchListener(new e02((byte) 6));
        m49 m49Var = new m49(context);
        this.f = m49Var;
        m49Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(m49Var, que.d(100, 100.0f, 17, 52.0f, 4.0f, 52.0f, 0.0f));
        m49Var.setOnClickListener(new vh3(this, (byte) 2));
        TextView textView = new TextView(context);
        this.h = textView;
        me4.w(textView, pqb.m9, null, 1, 20.0f);
        textView.setGravity(17);
        addView(textView, que.d(-1, -2.0f, 51, 52.0f, 10.0f, 52.0f, 0.0f));
        mpb mpbVar = new mpb(context);
        this.n = mpbVar;
        mpbVar.setFactory(new zk3(context, (byte) 0));
        mpbVar.setInAnimation(context, R.anim.alpha_in);
        mpbVar.setOutAnimation(context, R.anim.alpha_out);
        addView(mpbVar, que.d(-1, -2.0f, 51, 52.0f, 7.0f, 52.0f, 0.0f));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = true;
        if (z) {
            String M0 = sc6.M0(2131747952, null);
            if (gl.P1() && !gl.O1()) {
                M0 = M0.replace('\n', ' ');
            }
            this.n.a(M0, true, false);
        }
        ValueAnimator duration = ValueAnimator.ofFloat(this.a, 1.0f).setDuration(250L);
        this.e = duration;
        duration.setInterpolator(nt3.d);
        this.e.addUpdateListener(new al3(this, (byte) 0));
        this.e.addListener(new bl3(this, (byte) 1));
        this.e.start();
    }

    public final void b() {
        int i;
        int i2 = 0;
        if ((getParent() instanceof View) && (((i = this.r) == 2 || i == 3 || i == 4) && ((View) getParent()).getPaddingTop() != 0)) {
            i2 = 0 - (getTop() / 2);
        }
        int i3 = this.r;
        if (i3 == 0 || i3 == 1) {
            i2 -= (int) ((1.0f - this.a) * (a.getCurrentActionBarHeight() / 2.0f));
        }
        float f = i2;
        this.f.setTranslationY(f);
        this.h.setTranslationY(f);
        this.n.setTranslationY(f);
    }

    @Override // android.view.View
    public final void offsetTopAndBottom(int i) {
        super.offsetTopAndBottom(i);
        b();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        int size2;
        int i3 = this.r;
        if (i3 == 0 || i3 == 1) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
            if (getParent() instanceof View) {
                View view = (View) getParent();
                size = (view.getMeasuredHeight() - view.getPaddingTop()) - view.getPaddingBottom();
            } else {
                size = View.MeasureSpec.getSize(i2);
            }
            if (size == 0) {
                size = (gl.q.y - a.getCurrentActionBarHeight()) - gl.m;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (((gl.M(320.0f) - size) * this.a) + size), TLObject.FLAG_30));
            return;
        }
        if (i3 != 2 && i3 != 3 && i3 != 4) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(166.0f), TLObject.FLAG_30));
            return;
        }
        if (getParent() instanceof View) {
            View view2 = (View) getParent();
            size2 = view2.getMeasuredHeight();
            if (view2.getPaddingTop() != 0) {
                size2 -= gl.m;
            }
        } else {
            size2 = View.MeasureSpec.getSize(i2);
        }
        if (size2 == 0) {
            size2 = (gl.q.y - a.getCurrentActionBarHeight()) - gl.m;
        }
        if (getParent() instanceof sl0) {
            size2 -= ((sl0) getParent()).f3;
        }
        ArrayList arrayList = ce7.s1(this.w).s;
        if (!arrayList.isEmpty()) {
            size2 = km8.B(50.0f, (arrayList.size() + (arrayList.size() * gl.M(72.0f))) - 1, size2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }

    public void setOnUtyanAnimationEndListener(Runnable runnable) {
        this.b = runnable;
    }

    public void setOnUtyanAnimationUpdateListener(yt2 yt2Var) {
        this.c = yt2Var;
    }
}

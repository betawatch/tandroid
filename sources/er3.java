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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class er3 extends LinearLayout {
    public float a;
    public Runnable b;
    public oy2 c;
    public boolean d;
    public ValueAnimator e;
    public final yj9 f;
    public final TextView h;
    public final h7c n;
    public int r;
    public int s;
    public final int w;

    public er3(Context context) {
        super(context);
        this.r = -1;
        this.w = hwc.w0;
        setGravity(17);
        setOrientation(1);
        setOnTouchListener(new x72((byte) 4));
        yj9 yj9Var = new yj9(context);
        this.f = yj9Var;
        yj9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(yj9Var, mgf.d(100, 100.0f, 17, 52.0f, 4.0f, 52.0f, 0.0f));
        yj9Var.setOnClickListener(new xk3(this, (byte) 4));
        TextView textView = new TextView(context);
        this.h = textView;
        rl4.w(textView, l8c.g9, null, 1, 20.0f);
        textView.setGravity(17);
        addView(textView, mgf.d(-1, -2.0f, 51, 52.0f, 10.0f, 52.0f, 0.0f));
        h7c h7cVar = new h7c(context);
        this.n = h7cVar;
        h7cVar.setFactory(new br3(context, (byte) 0));
        h7cVar.setInAnimation(context, R.anim.alpha_in);
        h7cVar.setOutAnimation(context, R.anim.alpha_out);
        addView(h7cVar, mgf.d(-1, -2.0f, 51, 52.0f, 7.0f, 52.0f, 0.0f));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = true;
        if (z) {
            String M0 = xo6.M0(2131747795, null);
            if (cn.S1() && !cn.R1()) {
                M0 = M0.replace('\n', ' ');
            }
            this.n.a(M0, true, false);
        }
        ValueAnimator duration = ValueAnimator.ofFloat(this.a, 1.0f).setDuration(250L);
        this.e = duration;
        duration.setInterpolator(zz3.d);
        this.e.addUpdateListener(new cr3(this, (byte) 0));
        this.e.addListener(new dr3(this, (byte) 1));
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
                size = (cn.q.y - a.getCurrentActionBarHeight()) - cn.m;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (((cn.M(320.0f) - size) * this.a) + size), TLObject.FLAG_30));
            return;
        }
        if (i3 != 2 && i3 != 3 && i3 != 4) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(166.0f), TLObject.FLAG_30));
            return;
        }
        if (getParent() instanceof View) {
            View view2 = (View) getParent();
            size2 = view2.getMeasuredHeight();
            if (view2.getPaddingTop() != 0) {
                size2 -= cn.m;
            }
        } else {
            size2 = View.MeasureSpec.getSize(i2);
        }
        if (size2 == 0) {
            size2 = (cn.q.y - a.getCurrentActionBarHeight()) - cn.m;
        }
        if (getParent() instanceof so0) {
            size2 -= ((so0) getParent()).i3;
        }
        ArrayList arrayList = pq7.v1(this.w).s;
        if (!arrayList.isEmpty()) {
            size2 = j19.C(50.0f, (arrayList.size() + (arrayList.size() * cn.M(72.0f))) - 1, size2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }

    public void setOnUtyanAnimationEndListener(Runnable runnable) {
        this.b = runnable;
    }

    public void setOnUtyanAnimationUpdateListener(oy2 oy2Var) {
        this.c = oy2Var;
    }
}

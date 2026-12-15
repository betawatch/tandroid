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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ln3 extends LinearLayout {
    public float a;
    public Runnable b;
    public fw2 c;
    public boolean d;
    public ValueAnimator e;
    public final hb9 f;
    public final TextView h;
    public final cxb n;
    public int r;
    public int s;
    public final int w;

    public ln3(Context context) {
        super(context);
        this.r = -1;
        this.w = glc.t0;
        setGravity(17);
        setOrientation(1);
        setOnTouchListener(new y52((byte) 4));
        hb9 hb9Var = new hb9(context);
        this.f = hb9Var;
        hb9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(hb9Var, j3f.d(100, 100.0f, 17, 52.0f, 4.0f, 52.0f, 0.0f));
        hb9Var.setOnClickListener(new vh3(this, (byte) 3));
        TextView textView = new TextView(context);
        this.h = textView;
        zu2.s(textView, eyb.g9, null, 1, 20.0f);
        textView.setGravity(17);
        addView(textView, j3f.d(-1, -2.0f, 51, 52.0f, 10.0f, 52.0f, 0.0f));
        cxb cxbVar = new cxb(context);
        this.n = cxbVar;
        cxbVar.setFactory(new in3(context, (byte) 0));
        cxbVar.setInAnimation(context, R.anim.alpha_in);
        cxbVar.setOutAnimation(context, R.anim.alpha_out);
        addView(cxbVar, j3f.d(-1, -2.0f, 51, 52.0f, 7.0f, 52.0f, 0.0f));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = true;
        if (z) {
            String M0 = ii6.M0(2131747875, null);
            if (bm.R1() && !bm.Q1()) {
                M0 = M0.replace('\n', ' ');
            }
            this.n.a(M0, true, false);
        }
        ValueAnimator duration = ValueAnimator.ofFloat(this.a, 1.0f).setDuration(250L);
        this.e = duration;
        duration.setInterpolator(ew3.d);
        this.e.addUpdateListener(new jn3(this, (byte) 0));
        this.e.addListener(new kn3(this, (byte) 1));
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
                size = (bm.q.y - a.getCurrentActionBarHeight()) - bm.m;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (((bm.M(320.0f) - size) * this.a) + size), TLObject.FLAG_30));
            return;
        }
        if (i3 != 2 && i3 != 3 && i3 != 4) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(166.0f), TLObject.FLAG_30));
            return;
        }
        if (getParent() instanceof View) {
            View view2 = (View) getParent();
            size2 = view2.getMeasuredHeight();
            if (view2.getPaddingTop() != 0) {
                size2 -= bm.m;
            }
        } else {
            size2 = View.MeasureSpec.getSize(i2);
        }
        if (size2 == 0) {
            size2 = (bm.q.y - a.getCurrentActionBarHeight()) - bm.m;
        }
        if (getParent() instanceof bn0) {
            size2 -= ((bn0) getParent()).g3;
        }
        ArrayList arrayList = mj7.s1(this.w).s;
        if (!arrayList.isEmpty()) {
            size2 = dt8.C(50.0f, (arrayList.size() + (arrayList.size() * bm.M(72.0f))) - 1, size2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }

    public void setOnUtyanAnimationEndListener(Runnable runnable) {
        this.b = runnable;
    }

    public void setOnUtyanAnimationUpdateListener(fw2 fw2Var) {
        this.c = fw2Var;
    }
}

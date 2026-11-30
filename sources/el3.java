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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class el3 extends LinearLayout {
    public float a;
    public Runnable b;
    public yt2 c;
    public boolean d;
    public ValueAnimator e;
    public final s59 f;
    public final TextView h;
    public final uqb n;
    public int r;
    public int s;
    public final int w;

    public el3(Context context) {
        super(context);
        this.r = -1;
        this.w = wec.t0;
        setGravity(17);
        setOrientation(1);
        setOnTouchListener(new e02((byte) 6));
        s59 s59Var = new s59(context);
        this.f = s59Var;
        s59Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(s59Var, rwe.d(100, 100.0f, 17, 52.0f, 4.0f, 52.0f, 0.0f));
        s59Var.setOnClickListener(new yh3(this, (byte) 2));
        TextView textView = new TextView(context);
        this.h = textView;
        se4.x(textView, xrb.m9, null, 1, 20.0f);
        textView.setGravity(17);
        addView(textView, rwe.d(-1, -2.0f, 51, 52.0f, 10.0f, 52.0f, 0.0f));
        uqb uqbVar = new uqb(context);
        this.n = uqbVar;
        uqbVar.setFactory(new bl3(context, (byte) 0));
        uqbVar.setInAnimation(context, R.anim.alpha_in);
        uqbVar.setOutAnimation(context, R.anim.alpha_out);
        addView(uqbVar, rwe.d(-1, -2.0f, 51, 52.0f, 7.0f, 52.0f, 0.0f));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = true;
        if (z) {
            String M0 = xd6.M0(2131747952, null);
            if (hl.P1() && !hl.O1()) {
                M0 = M0.replace('\n', ' ');
            }
            this.n.a(M0, true, false);
        }
        ValueAnimator duration = ValueAnimator.ofFloat(this.a, 1.0f).setDuration(250L);
        this.e = duration;
        duration.setInterpolator(rt3.d);
        this.e.addUpdateListener(new cl3(this, (byte) 0));
        this.e.addListener(new dl3(this, (byte) 1));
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
                size = (hl.q.y - a.getCurrentActionBarHeight()) - hl.m;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (((hl.M(320.0f) - size) * this.a) + size), TLObject.FLAG_30));
            return;
        }
        if (i3 != 2 && i3 != 3 && i3 != 4) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(166.0f), TLObject.FLAG_30));
            return;
        }
        if (getParent() instanceof View) {
            View view2 = (View) getParent();
            size2 = view2.getMeasuredHeight();
            if (view2.getPaddingTop() != 0) {
                size2 -= hl.m;
            }
        } else {
            size2 = View.MeasureSpec.getSize(i2);
        }
        if (size2 == 0) {
            size2 = (hl.q.y - a.getCurrentActionBarHeight()) - hl.m;
        }
        if (getParent() instanceof sl0) {
            size2 -= ((sl0) getParent()).f3;
        }
        ArrayList arrayList = ef7.s1(this.w).s;
        if (!arrayList.isEmpty()) {
            size2 = tn8.B(50.0f, (arrayList.size() + (arrayList.size() * hl.M(72.0f))) - 1, size2);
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

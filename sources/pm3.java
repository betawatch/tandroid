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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pm3 extends LinearLayout {
    public float a;
    public Runnable b;
    public lv2 c;
    public boolean d;
    public ValueAnimator e;
    public final o79 f;
    public final TextView h;
    public final usb n;
    public int r;
    public int s;
    public final int w;

    public pm3(Context context) {
        super(context);
        this.r = -1;
        this.w = ygc.t0;
        setGravity(17);
        setOrientation(1);
        setOnTouchListener(new d12((byte) 6));
        o79 o79Var = new o79(context);
        this.f = o79Var;
        o79Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(o79Var, tye.d(100, 100.0f, 17, 52.0f, 4.0f, 52.0f, 0.0f));
        o79Var.setOnClickListener(new kj3(this, (byte) 2));
        TextView textView = new TextView(context);
        this.h = textView;
        jg4.w(textView, xtb.m9, null, 1, 20.0f);
        textView.setGravity(17);
        addView(textView, tye.d(-1, -2.0f, 51, 52.0f, 10.0f, 52.0f, 0.0f));
        usb usbVar = new usb(context);
        this.n = usbVar;
        usbVar.setFactory(new mm3(context, (byte) 0));
        usbVar.setInAnimation(context, R.anim.alpha_in);
        usbVar.setOutAnimation(context, R.anim.alpha_out);
        addView(usbVar, tye.d(-1, -2.0f, 51, 52.0f, 7.0f, 52.0f, 0.0f));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = true;
        if (z) {
            String M0 = pf6.M0(2131747947, null);
            if (ol.P1() && !ol.O1()) {
                M0 = M0.replace('\n', ' ');
            }
            this.n.a(M0, true, false);
        }
        ValueAnimator duration = ValueAnimator.ofFloat(this.a, 1.0f).setDuration(250L);
        this.e = duration;
        duration.setInterpolator(fv3.d);
        this.e.addUpdateListener(new nm3(this, (byte) 0));
        this.e.addListener(new om3(this, (byte) 1));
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
                size = (ol.q.y - a.getCurrentActionBarHeight()) - ol.m;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (((ol.M(320.0f) - size) * this.a) + size), TLObject.FLAG_30));
            return;
        }
        if (i3 != 2 && i3 != 3 && i3 != 4) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(166.0f), TLObject.FLAG_30));
            return;
        }
        if (getParent() instanceof View) {
            View view2 = (View) getParent();
            size2 = view2.getMeasuredHeight();
            if (view2.getPaddingTop() != 0) {
                size2 -= ol.m;
            }
        } else {
            size2 = View.MeasureSpec.getSize(i2);
        }
        if (size2 == 0) {
            size2 = (ol.q.y - a.getCurrentActionBarHeight()) - ol.m;
        }
        if (getParent() instanceof pm0) {
            size2 -= ((pm0) getParent()).f3;
        }
        ArrayList arrayList = zg7.s1(this.w).s;
        if (!arrayList.isEmpty()) {
            size2 = op8.B(50.0f, (arrayList.size() + (arrayList.size() * ol.M(72.0f))) - 1, size2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }

    public void setOnUtyanAnimationEndListener(Runnable runnable) {
        this.b = runnable;
    }

    public void setOnUtyanAnimationUpdateListener(lv2 lv2Var) {
        this.c = lv2Var;
    }
}

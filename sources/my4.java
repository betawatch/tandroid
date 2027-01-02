// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class my4 extends LinearLayout {
    public final se3 a;
    public final zm0 b;
    public final int c;
    public final ave d;
    public int e;
    public int f;
    public final TextView h;
    public final ly4 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public sh4 x;

    public my4(Context context, ave aveVar, se3 se3Var, bn0 bn0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = se3Var;
        this.c = i;
        zm0 c = bn0Var.c(this, n3h.m(aveVar), false);
        c.s(pm.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(pm.M(7.0f) + i, pm.M(2.0f) + i, pm.M(7.0f) + i, pm.M(7.0f) + i);
        setClickable(true);
        this.d = aveVar;
        this.e = eve.u0(eve.A6, aveVar);
        this.f = eve.u0(eve.s6, aveVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        sr2.s(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(md6.M0(2131745901, null));
        frameLayout.addView(textView, f2i.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, f2i.o(-1, 30));
        ly4 ly4Var = new ly4(context, (byte) 0);
        this.n = ly4Var;
        addView(ly4Var, f2i.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        linearLayout.setBackground(b());
        bai.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{eve.Z(pm.M(14.0f), eve.q1(0.06f, this.e)), eve.W(eve.q1(0.1f, this.e), pm.M(14.0f), pm.M(14.0f))});
    }

    public final ky4 c(String str) {
        ky4 ky4Var = new ky4(getContext());
        ky4Var.setTextSize(1, 14.0f);
        ky4Var.setTypeface(pm.o());
        ky4Var.setTextColor(this.e);
        ky4Var.setText(str);
        return ky4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float width = getWidth();
        float f = this.s;
        if (f < 0.0f) {
            f = getHeight();
        }
        canvas.clipRect(0.0f, 0.0f, width, f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || lyh.a(this, motionEvent, this.c)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        float f = this.s;
        int height = f < 0.0f ? getHeight() : Math.round(f);
        zm0 zm0Var = this.b;
        zm0Var.setBounds(0, 0, width, height);
        zm0Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.r && i4 > 0) {
            float f = this.s;
            if (f >= 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, i2);
                this.w = ofFloat;
                ofFloat.addUpdateListener(new v94((Object) this, (byte) 16));
                this.w.setDuration(240L);
                this.w.setInterpolator(q33.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        sh4 sh4Var = this.x;
        if (sh4Var != null) {
            sh4Var.run();
        }
    }
}

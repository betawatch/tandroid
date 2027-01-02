// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.q;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fg2 extends LinearLayout {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public View d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg2(Context context, ave aveVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                cpe cpeVar = new cpe(context, 70, 0);
                frameLayout.addView(cpeVar, f2i.c(-1.0f, -1));
                x0g x0gVar = new x0g(jq7.z2, context, false);
                this.b = x0gVar;
                x0gVar.setStarParticlesView(cpeVar);
                frameLayout.addView(x0gVar, f2i.d(jq7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                x0gVar.setPaused(false);
                addView(frameLayout, f2i.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                sr2.s(textView, 1, 20.0f);
                int i = eve.d5;
                fwe.X(textView, i, aveVar);
                textView.setGravity(17);
                addView(textView, f2i.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                fwe.X(textView2, i, aveVar);
                textView2.setGravity(17);
                addView(textView2, f2i.t(-2, -2, 1, 0, 9, 0, 18));
                break;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new uwa(context, 70, 0), f2i.c(-1.0f, -1));
                vf0 vf0Var = new vf0(context);
                this.b = vf0Var;
                vf0Var.setRoundRadius(pm.M(50.0f));
                frameLayout2.addView(vf0Var, f2i.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, f2i.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                sr2.s(textView3, 1, 20.0f);
                int i2 = eve.d5;
                fwe.X(textView3, i2, aveVar);
                textView3.setGravity(17);
                addView(textView3, f2i.t(-2, -2, 1, 0, 2, 0, 0));
                x76 x76Var = new x76(context, aveVar);
                this.d = x76Var;
                fwe.G(x76Var, eve.Rc, aveVar);
                x76Var.setTextSize(1, 14.0f);
                fwe.X(x76Var, i2, aveVar);
                x76Var.setGravity(17);
                addView(x76Var, f2i.t(-2, -2, 1, 0, 9, 0, 18));
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        switch (this.a) {
            case 1:
                RectF rectF = (RectF) this.b;
                Paint paint = (Paint) this.c;
                q qVar = (q) this.d;
                paint.setColor(eve.u0(eve.c5, qVar.h0));
                int left = qVar.I[0].getLeft() - pm.M(13.0f);
                float M = pm.M(91.0f);
                e7 e7Var = qVar.J;
                if (e7Var.getVisibility() == 0) {
                    f = e7Var.getAlpha() * pm.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, pm.M(5.0f), left + ((int) (M + f)), pm.M(37.0f));
                canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), paint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
                break;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                p39 p39Var = (p39) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), TLObject.FLAG_31);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int z = b50.z(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), pm.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) p39Var.getLayoutParams();
                    int i3 = z < pm.M(56.0f) ? 8 : 0;
                    if (p39Var.getVisibility() != i3) {
                        p39Var.setVisibility(i3);
                    }
                    int max = Math.max(0, z);
                    layoutParams.height = max;
                    layoutParams.width = max;
                }
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        switch (this.a) {
            case 5:
                ((ImageView) this.b).setOnClickListener(onClickListener);
                break;
            default:
                super.setOnClickListener(onClickListener);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg2(q qVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = qVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg2(gg2 gg2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = eve.A6;
        ave aveVar = gg2Var.b;
        eve.u0(i2, aveVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            fwe.s(imageView, i2, aveVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        xo xoVar = new xo(context, false, true, false);
        this.c = xoVar;
        xoVar.setTextSize(pm.M(13.0f));
        fwe.U(xoVar, i2, aveVar);
        xoVar.setIncludeFontPadding(false);
        xoVar.setTypeface(pm.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        fwe.x(this, mutate, i2, aveVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (md6.a0) {
            addView(view, f2i.t(16, 16, 16, 11, 0, 3, 0));
            addView(xoVar, f2i.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, f2i.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, f2i.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(xoVar, f2i.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, f2i.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = eve.c6;
        Drawable W = eve.W(eve.u0(i3, aveVar), 16, 16);
        bwe M = fwe.M(i3);
        setBackground(W);
        fwe.j(this, W, null, M, aveVar);
        setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg2(Context context, TextView textView, TextView textView2, p39 p39Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = p39Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg2(LaunchActivity launchActivity, int i, pq9 pq9Var, en0 en0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(pm.M(17.0f), pm.M(17.0f), pm.M(17.0f), pm.M(17.0f));
        zm0 c = pq9Var.c(imageView, en0Var, false);
        qm8.s(c, pm.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) eve.g0(pm.M(52.0f), 0, im2.p(-1, 51)), pm.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, f2i.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, f2i.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                vf0 vf0Var = new vf0(context);
                this.b = vf0Var;
                vf0Var.setRoundRadius(pm.M(35.0f));
                addView(vf0Var, f2i.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(pm.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, f2i.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(pm.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, f2i.o(-1, -2));
                break;
            default:
                break;
        }
    }
}

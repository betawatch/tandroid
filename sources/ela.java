// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ela extends FrameLayout {
    public final LinearLayout a;
    public final Paint b;
    public final TextView c;
    public final TextView d;
    public final RectF e;
    public float f;
    public float h;
    public final RectF n;
    public float r;
    public boolean s;
    public final pr9 w;
    public ValueAnimator x;
    public final /* synthetic */ mla y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ela(mla mlaVar, Context context) {
        super(context);
        this.y = mlaVar;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = d7c.c6;
        ab3 ab3Var = mlaVar.s;
        paint.setColor(d7c.u0(i, ab3Var));
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 0;
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(uo6.M0(2131754239, null));
        int i2 = d7c.d5;
        f8c.X(textView, i2, ab3Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), cn.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(uo6.M0(2131751703, null));
        f8c.X(textView2, i2, ab3Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), cn.M(4.0f));
        linearLayout.setPadding(0, cn.M(6.0f), 0, cn.M(6.0f));
        linearLayout.addView(textView, eff.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, eff.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(cn.M(6.0f), 0, cn.M(6.0f), 0);
        ShapeDrawable Z = d7c.Z(cn.M(26.0f), d7c.u0(i, ab3Var));
        b8c M = f8c.M(i);
        linearLayout2.setBackground(Z);
        f8c.j(linearLayout2, Z, M, null, ab3Var);
        linearLayout2.setOrientation(0);
        pr9 pr9Var = new pr9(getContext());
        this.w = pr9Var;
        pr9Var.r = true;
        pr9Var.a(R.drawable.menu_views_reactions3, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(pr9Var);
        imageView.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
        linearLayout2.addView(imageView, eff.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.arrow_more);
        linearLayout2.addView(imageView2, eff.o(16, 26));
        addView(linearLayout, eff.c(-2.0f, -2));
        addView(linearLayout2, eff.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: bla
            public final /* synthetic */ ela b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ela elaVar = this.b;
                switch (b3) {
                    case 0:
                        mla mlaVar2 = elaVar.y;
                        ala alaVar = mlaVar2.S;
                        if (alaVar.b) {
                            alaVar.b = false;
                            mlaVar2.g(true);
                            mlaVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        mla mlaVar3 = elaVar.y;
                        ala alaVar2 = mlaVar3.S;
                        if (!alaVar2.b) {
                            alaVar2.b = true;
                            mlaVar3.g(true);
                            mlaVar3.e();
                            break;
                        }
                        break;
                    default:
                        mla mlaVar4 = elaVar.y;
                        dla dlaVar = new dla(elaVar, elaVar.getContext(), mlaVar4.s);
                        mlaVar4.f = dlaVar;
                        LinearLayout linearLayout3 = elaVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - cn.M(8.0f);
                        dlaVar.a = true;
                        ((o8) dlaVar.b).showAsDropDown(linearLayout3, 0, M2);
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: bla
            public final /* synthetic */ ela b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ela elaVar = this.b;
                switch (b3) {
                    case 0:
                        mla mlaVar2 = elaVar.y;
                        ala alaVar = mlaVar2.S;
                        if (alaVar.b) {
                            alaVar.b = false;
                            mlaVar2.g(true);
                            mlaVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        mla mlaVar3 = elaVar.y;
                        ala alaVar2 = mlaVar3.S;
                        if (!alaVar2.b) {
                            alaVar2.b = true;
                            mlaVar3.g(true);
                            mlaVar3.e();
                            break;
                        }
                        break;
                    default:
                        mla mlaVar4 = elaVar.y;
                        dla dlaVar = new dla(elaVar, elaVar.getContext(), mlaVar4.s);
                        mlaVar4.f = dlaVar;
                        LinearLayout linearLayout3 = elaVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - cn.M(8.0f);
                        dlaVar.a = true;
                        ((o8) dlaVar.b).showAsDropDown(linearLayout3, 0, M2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: bla
            public final /* synthetic */ ela b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ela elaVar = this.b;
                switch (b32) {
                    case 0:
                        mla mlaVar2 = elaVar.y;
                        ala alaVar = mlaVar2.S;
                        if (alaVar.b) {
                            alaVar.b = false;
                            mlaVar2.g(true);
                            mlaVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        mla mlaVar3 = elaVar.y;
                        ala alaVar2 = mlaVar3.S;
                        if (!alaVar2.b) {
                            alaVar2.b = true;
                            mlaVar3.g(true);
                            mlaVar3.e();
                            break;
                        }
                        break;
                    default:
                        mla mlaVar4 = elaVar.y;
                        dla dlaVar = new dla(elaVar, elaVar.getContext(), mlaVar4.s);
                        mlaVar4.f = dlaVar;
                        LinearLayout linearLayout3 = elaVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - cn.M(8.0f);
                        dlaVar.a = true;
                        ((o8) dlaVar.b).showAsDropDown(linearLayout3, 0, M2);
                        break;
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Rect rect;
        float f;
        if (this.y.a0) {
            boolean z = this.s;
            TextView textView = this.d;
            float f2 = 0.5f;
            TextView textView2 = this.c;
            if (z) {
                rect = cn.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            } else {
                rect = cn.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = cn.V1(this.f, f2, f3);
                f = cn.V1(this.h, f, this.r);
                cn.Z1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}

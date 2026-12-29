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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class oda extends FrameLayout {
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
    public final xk9 w;
    public ValueAnimator x;
    public final /* synthetic */ wda y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oda(wda wdaVar, Context context) {
        super(context);
        this.y = wdaVar;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = yle.c6;
        y73 y73Var = wdaVar.s;
        paint.setColor(yle.u0(i, y73Var));
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 0;
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(fj6.M0(2131754239, null));
        int i2 = yle.d5;
        ane.X(textView, i2, y73Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(fj6.M0(2131751703, null));
        ane.X(textView2, i2, y73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(4.0f));
        linearLayout.setPadding(0, nm.M(6.0f), 0, nm.M(6.0f));
        linearLayout.addView(textView, euh.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, euh.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
        ShapeDrawable Z = yle.Z(nm.M(26.0f), yle.u0(i, y73Var));
        wme M = ane.M(i);
        linearLayout2.setBackground(Z);
        ane.j(linearLayout2, Z, M, null, y73Var);
        linearLayout2.setOrientation(0);
        xk9 xk9Var = new xk9(getContext());
        this.w = xk9Var;
        xk9Var.r = true;
        xk9Var.a(R.drawable.menu_views_reactions3, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(xk9Var);
        imageView.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
        linearLayout2.addView(imageView, euh.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.arrow_more);
        linearLayout2.addView(imageView2, euh.o(16, 26));
        addView(linearLayout, euh.c(-2.0f, -2));
        addView(linearLayout2, euh.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: lda
            public final /* synthetic */ oda b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                oda odaVar = this.b;
                switch (b3) {
                    case 0:
                        wda wdaVar2 = odaVar.y;
                        kda kdaVar = wdaVar2.S;
                        if (kdaVar.b) {
                            kdaVar.b = false;
                            wdaVar2.g(true);
                            wdaVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        wda wdaVar3 = odaVar.y;
                        kda kdaVar2 = wdaVar3.S;
                        if (!kdaVar2.b) {
                            kdaVar2.b = true;
                            wdaVar3.g(true);
                            wdaVar3.e();
                            break;
                        }
                        break;
                    default:
                        wda wdaVar4 = odaVar.y;
                        nda ndaVar = new nda(odaVar, odaVar.getContext(), wdaVar4.s);
                        wdaVar4.f = ndaVar;
                        LinearLayout linearLayout3 = odaVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - nm.M(8.0f);
                        ndaVar.a = true;
                        ((m8) ndaVar.b).showAsDropDown(linearLayout3, 0, M2);
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: lda
            public final /* synthetic */ oda b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                oda odaVar = this.b;
                switch (b3) {
                    case 0:
                        wda wdaVar2 = odaVar.y;
                        kda kdaVar = wdaVar2.S;
                        if (kdaVar.b) {
                            kdaVar.b = false;
                            wdaVar2.g(true);
                            wdaVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        wda wdaVar3 = odaVar.y;
                        kda kdaVar2 = wdaVar3.S;
                        if (!kdaVar2.b) {
                            kdaVar2.b = true;
                            wdaVar3.g(true);
                            wdaVar3.e();
                            break;
                        }
                        break;
                    default:
                        wda wdaVar4 = odaVar.y;
                        nda ndaVar = new nda(odaVar, odaVar.getContext(), wdaVar4.s);
                        wdaVar4.f = ndaVar;
                        LinearLayout linearLayout3 = odaVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - nm.M(8.0f);
                        ndaVar.a = true;
                        ((m8) ndaVar.b).showAsDropDown(linearLayout3, 0, M2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: lda
            public final /* synthetic */ oda b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                oda odaVar = this.b;
                switch (b32) {
                    case 0:
                        wda wdaVar2 = odaVar.y;
                        kda kdaVar = wdaVar2.S;
                        if (kdaVar.b) {
                            kdaVar.b = false;
                            wdaVar2.g(true);
                            wdaVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        wda wdaVar3 = odaVar.y;
                        kda kdaVar2 = wdaVar3.S;
                        if (!kdaVar2.b) {
                            kdaVar2.b = true;
                            wdaVar3.g(true);
                            wdaVar3.e();
                            break;
                        }
                        break;
                    default:
                        wda wdaVar4 = odaVar.y;
                        nda ndaVar = new nda(odaVar, odaVar.getContext(), wdaVar4.s);
                        wdaVar4.f = ndaVar;
                        LinearLayout linearLayout3 = odaVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - nm.M(8.0f);
                        ndaVar.a = true;
                        ((m8) ndaVar.b).showAsDropDown(linearLayout3, 0, M2);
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
                rect = nm.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            } else {
                rect = nm.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = nm.V1(this.f, f2, f3);
                f = nm.V1(this.h, f, this.r);
                nm.Z1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}

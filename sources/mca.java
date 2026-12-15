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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class mca extends FrameLayout {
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
    public final uj9 w;
    public ValueAnimator x;
    public final /* synthetic */ uca y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mca(uca ucaVar, Context context) {
        super(context);
        this.y = ucaVar;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = vxb.c6;
        s83 s83Var = ucaVar.s;
        paint.setColor(vxb.u0(i, s83Var));
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 0;
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(fi6.M0(2131754271, null));
        int i2 = vxb.d5;
        xyb.X(textView, i2, s83Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(fi6.M0(2131751739, null));
        xyb.X(textView2, i2, s83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        linearLayout.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        linearLayout.addView(textView, x2f.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, x2f.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        ShapeDrawable Y = vxb.Y(bm.M(26.0f), vxb.u0(i, s83Var));
        tyb M = xyb.M(i);
        linearLayout2.setBackground(Y);
        xyb.j(linearLayout2, Y, M, null, s83Var);
        linearLayout2.setOrientation(0);
        uj9 uj9Var = new uj9(getContext());
        this.w = uj9Var;
        uj9Var.r = true;
        uj9Var.a(R.drawable.menu_views_reactions3, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(uj9Var);
        imageView.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        linearLayout2.addView(imageView, x2f.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.arrow_more);
        linearLayout2.addView(imageView2, x2f.o(16, 26));
        addView(linearLayout, x2f.c(-2.0f, -2));
        addView(linearLayout2, x2f.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: jca
            public final /* synthetic */ mca b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                mca mcaVar = this.b;
                switch (b3) {
                    case 0:
                        uca ucaVar2 = mcaVar.y;
                        ica icaVar = ucaVar2.P;
                        if (icaVar.b) {
                            icaVar.b = false;
                            ucaVar2.g(true);
                            ucaVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        uca ucaVar3 = mcaVar.y;
                        ica icaVar2 = ucaVar3.P;
                        if (!icaVar2.b) {
                            icaVar2.b = true;
                            ucaVar3.g(true);
                            ucaVar3.e();
                            break;
                        }
                        break;
                    default:
                        uca ucaVar4 = mcaVar.y;
                        lca lcaVar = new lca(mcaVar, mcaVar.getContext(), ucaVar4.s);
                        ucaVar4.f = lcaVar;
                        LinearLayout linearLayout3 = mcaVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - bm.M(8.0f);
                        lcaVar.a = true;
                        ((o8) lcaVar.b).showAsDropDown(linearLayout3, 0, M2);
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: jca
            public final /* synthetic */ mca b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                mca mcaVar = this.b;
                switch (b3) {
                    case 0:
                        uca ucaVar2 = mcaVar.y;
                        ica icaVar = ucaVar2.P;
                        if (icaVar.b) {
                            icaVar.b = false;
                            ucaVar2.g(true);
                            ucaVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        uca ucaVar3 = mcaVar.y;
                        ica icaVar2 = ucaVar3.P;
                        if (!icaVar2.b) {
                            icaVar2.b = true;
                            ucaVar3.g(true);
                            ucaVar3.e();
                            break;
                        }
                        break;
                    default:
                        uca ucaVar4 = mcaVar.y;
                        lca lcaVar = new lca(mcaVar, mcaVar.getContext(), ucaVar4.s);
                        ucaVar4.f = lcaVar;
                        LinearLayout linearLayout3 = mcaVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - bm.M(8.0f);
                        lcaVar.a = true;
                        ((o8) lcaVar.b).showAsDropDown(linearLayout3, 0, M2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: jca
            public final /* synthetic */ mca b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                mca mcaVar = this.b;
                switch (b32) {
                    case 0:
                        uca ucaVar2 = mcaVar.y;
                        ica icaVar = ucaVar2.P;
                        if (icaVar.b) {
                            icaVar.b = false;
                            ucaVar2.g(true);
                            ucaVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        uca ucaVar3 = mcaVar.y;
                        ica icaVar2 = ucaVar3.P;
                        if (!icaVar2.b) {
                            icaVar2.b = true;
                            ucaVar3.g(true);
                            ucaVar3.e();
                            break;
                        }
                        break;
                    default:
                        uca ucaVar4 = mcaVar.y;
                        lca lcaVar = new lca(mcaVar, mcaVar.getContext(), ucaVar4.s);
                        ucaVar4.f = lcaVar;
                        LinearLayout linearLayout3 = mcaVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - bm.M(8.0f);
                        lcaVar.a = true;
                        ((o8) lcaVar.b).showAsDropDown(linearLayout3, 0, M2);
                        break;
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Rect rect;
        float f;
        if (this.y.U) {
            boolean z = this.s;
            TextView textView = this.d;
            float f2 = 0.5f;
            TextView textView2 = this.c;
            if (z) {
                rect = bm.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            } else {
                rect = bm.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = bm.U1(this.f, f2, f3);
                f = bm.U1(this.h, f, this.r);
                bm.Y1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}

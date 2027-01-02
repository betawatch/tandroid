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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class b3a extends FrameLayout {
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
    public final tb9 w;
    public ValueAnimator x;
    public final /* synthetic */ i3a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3a(i3a i3aVar, Context context) {
        super(context);
        this.y = i3aVar;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = eve.c6;
        e53 e53Var = i3aVar.s;
        paint.setColor(eve.u0(i, e53Var));
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 0;
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(md6.M0(2131754239, null));
        int i2 = eve.d5;
        fwe.X(textView, i2, e53Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), pm.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(md6.M0(2131751703, null));
        fwe.X(textView2, i2, e53Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), pm.M(4.0f));
        linearLayout.setPadding(0, pm.M(6.0f), 0, pm.M(6.0f));
        linearLayout.addView(textView, f2i.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, f2i.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
        ShapeDrawable Z = eve.Z(pm.M(26.0f), eve.u0(i, e53Var));
        bwe M = fwe.M(i);
        linearLayout2.setBackground(Z);
        fwe.j(linearLayout2, Z, M, null, e53Var);
        linearLayout2.setOrientation(0);
        tb9 tb9Var = new tb9(getContext());
        this.w = tb9Var;
        tb9Var.r = true;
        tb9Var.a(R.drawable.menu_views_reactions3, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(tb9Var);
        imageView.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
        linearLayout2.addView(imageView, f2i.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.arrow_more);
        linearLayout2.addView(imageView2, f2i.o(16, 26));
        addView(linearLayout, f2i.c(-2.0f, -2));
        addView(linearLayout2, f2i.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: y2a
            public final /* synthetic */ b3a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                b3a b3aVar = this.b;
                switch (b3) {
                    case 0:
                        i3a i3aVar2 = b3aVar.y;
                        x2a x2aVar = i3aVar2.S;
                        if (x2aVar.b) {
                            x2aVar.b = false;
                            i3aVar2.g(true);
                            i3aVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        i3a i3aVar3 = b3aVar.y;
                        x2a x2aVar2 = i3aVar3.S;
                        if (!x2aVar2.b) {
                            x2aVar2.b = true;
                            i3aVar3.g(true);
                            i3aVar3.e();
                            break;
                        }
                        break;
                    default:
                        i3a i3aVar4 = b3aVar.y;
                        a3a a3aVar = new a3a(b3aVar, b3aVar.getContext(), i3aVar4.s);
                        i3aVar4.f = a3aVar;
                        LinearLayout linearLayout3 = b3aVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - pm.M(8.0f);
                        a3aVar.a = true;
                        ((o8) a3aVar.b).showAsDropDown(linearLayout3, 0, M2);
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: y2a
            public final /* synthetic */ b3a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                b3a b3aVar = this.b;
                switch (b3) {
                    case 0:
                        i3a i3aVar2 = b3aVar.y;
                        x2a x2aVar = i3aVar2.S;
                        if (x2aVar.b) {
                            x2aVar.b = false;
                            i3aVar2.g(true);
                            i3aVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        i3a i3aVar3 = b3aVar.y;
                        x2a x2aVar2 = i3aVar3.S;
                        if (!x2aVar2.b) {
                            x2aVar2.b = true;
                            i3aVar3.g(true);
                            i3aVar3.e();
                            break;
                        }
                        break;
                    default:
                        i3a i3aVar4 = b3aVar.y;
                        a3a a3aVar = new a3a(b3aVar, b3aVar.getContext(), i3aVar4.s);
                        i3aVar4.f = a3aVar;
                        LinearLayout linearLayout3 = b3aVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - pm.M(8.0f);
                        a3aVar.a = true;
                        ((o8) a3aVar.b).showAsDropDown(linearLayout3, 0, M2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: y2a
            public final /* synthetic */ b3a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                b3a b3aVar = this.b;
                switch (b32) {
                    case 0:
                        i3a i3aVar2 = b3aVar.y;
                        x2a x2aVar = i3aVar2.S;
                        if (x2aVar.b) {
                            x2aVar.b = false;
                            i3aVar2.g(true);
                            i3aVar2.e();
                            break;
                        }
                        break;
                    case 1:
                        i3a i3aVar3 = b3aVar.y;
                        x2a x2aVar2 = i3aVar3.S;
                        if (!x2aVar2.b) {
                            x2aVar2.b = true;
                            i3aVar3.g(true);
                            i3aVar3.e();
                            break;
                        }
                        break;
                    default:
                        i3a i3aVar4 = b3aVar.y;
                        a3a a3aVar = new a3a(b3aVar, b3aVar.getContext(), i3aVar4.s);
                        i3aVar4.f = a3aVar;
                        LinearLayout linearLayout3 = b3aVar.a;
                        int M2 = (-linearLayout3.getMeasuredHeight()) - pm.M(8.0f);
                        a3aVar.a = true;
                        ((o8) a3aVar.b).showAsDropDown(linearLayout3, 0, M2);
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
                rect = pm.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            } else {
                rect = pm.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = pm.V1(this.f, f2, f3);
                f = pm.V1(this.h, f, this.r);
                pm.Z1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class kn8 extends FrameLayout {
    public final yoa a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public fo8 f;
    public um h;
    public Drawable n;

    public kn8(Context context, wqb wqbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        yoaVar.setTypeface(hm.o());
        yoaVar.setTextSize(15);
        asb.W(yoaVar, brb.G6, wqbVar);
        linearLayout.addView(yoaVar, dve.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        asb.X(textView, brb.y6, wqbVar);
        textView.setLineSpacing(hm.L(2.0f), 1.0f);
        linearLayout.addView(textView, dve.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, dve.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, dve.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_arrowright);
        asb.s(imageView2, brb.M6, wqbVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, dve.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(fo8 fo8Var, boolean z) {
        boolean p = aec.h(aec.t0).p();
        ImageView imageView = this.d;
        if (p && fo8Var.a == 12 && fo8Var.b == R.drawable.filled_premium_status2) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new um(hm.L(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = nec.i(aec.h(aec.t0).f());
            b(i == null ? 0L : i.longValue(), false);
        } else {
            imageView.setVisibility(0);
            um umVar = this.h;
            if (umVar != null) {
                umVar.b();
                this.h = null;
            }
        }
        this.f = fo8Var;
        this.a.l(fo8Var.c, false);
        this.b.setText(fo8Var.d);
        this.c.setImageResource(fo8Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new um(hm.L(24.0f), 13, this, false);
            if (isAttachedToWindow()) {
                this.h.a();
            }
        }
        if (j != 0) {
            this.h.j(j, z);
            return;
        }
        if (this.n == null) {
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_prolfilestar).mutate();
            this.n = mutate;
            asb.x(this, mutate, brb.v6, null, PorterDuff.Mode.SRC_IN);
        }
        this.h.g(this.n, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - hm.L(21.0f), (getHeight() - this.h.s) / 2, getWidth() - hm.L(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(brb.w0(null, brb.v6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(hm.L(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), brb.j0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        um umVar = this.h;
        if (umVar != null) {
            umVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        um umVar = this.h;
        if (umVar != null) {
            umVar.b();
        }
        super.onDetachedFromWindow();
    }
}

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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class hn8 extends FrameLayout {
    public final nka a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public zn8 f;
    public cn h;
    public Drawable n;

    public hn8(Context context, ave aveVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        nka nkaVar = new nka(context);
        this.a = nkaVar;
        nkaVar.setTypeface(pm.o());
        nkaVar.setTextSize(15);
        fwe.W(nkaVar, eve.A6, aveVar);
        linearLayout.addView(nkaVar, f2i.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        fwe.X(textView, eve.s6, aveVar);
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        linearLayout.addView(textView, f2i.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, f2i.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, f2i.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_arrowright);
        fwe.s(imageView2, eve.G6, aveVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, f2i.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(zn8 zn8Var, boolean z) {
        boolean p = yhf.h(yhf.w0).p();
        ImageView imageView = this.d;
        if (p && zn8Var.a == 12 && zn8Var.b == R.drawable.filled_premium_status2) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new cn(pm.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = hif.i(yhf.h(yhf.w0).f());
            b(i == null ? 0L : i.longValue(), false);
        } else {
            imageView.setVisibility(0);
            cn cnVar = this.h;
            if (cnVar != null) {
                cnVar.b();
                this.h = null;
            }
        }
        this.f = zn8Var;
        this.a.l(zn8Var.c, false);
        this.b.setText(zn8Var.d);
        this.c.setImageResource(zn8Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new cn(pm.M(24.0f), 13, this, false);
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
            fwe.x(this, mutate, eve.p6, null, PorterDuff.Mode.SRC_IN);
        }
        this.h.i(this.n, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - pm.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - pm.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(eve.v0(null, eve.p6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(pm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), eve.h0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        cn cnVar = this.h;
        if (cnVar != null) {
            cnVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        cn cnVar = this.h;
        if (cnVar != null) {
            cnVar.b();
        }
        super.onDetachedFromWindow();
    }
}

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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class pp8 extends FrameLayout {
    public final era a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public kq8 f;
    public tl h;
    public Drawable n;

    public pp8(Context context, atb atbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        era eraVar = new era(context);
        this.a = eraVar;
        eraVar.setTypeface(gl.o());
        eraVar.setTextSize(15);
        cub.W(eraVar, etb.G6, atbVar);
        linearLayout.addView(eraVar, vxe.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        cub.X(textView, etb.y6, atbVar);
        textView.setLineSpacing(gl.M(2.0f), 1.0f);
        linearLayout.addView(textView, vxe.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, vxe.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, vxe.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_arrowright);
        cub.s(imageView2, etb.M6, atbVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, vxe.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(kq8 kq8Var, boolean z) {
        boolean p = dgc.h(dgc.t0).p();
        ImageView imageView = this.d;
        if (p && kq8Var.a == 12 && kq8Var.b == R.drawable.filled_premium_status2) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new tl(gl.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = rgc.i(dgc.h(dgc.t0).f());
            b(i == null ? 0L : i.longValue(), false);
        } else {
            imageView.setVisibility(0);
            tl tlVar = this.h;
            if (tlVar != null) {
                tlVar.b();
                this.h = null;
            }
        }
        this.f = kq8Var;
        this.a.l(kq8Var.c, false);
        this.b.setText(kq8Var.d);
        this.c.setImageResource(kq8Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new tl(gl.M(24.0f), 13, this, false);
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
            cub.x(this, mutate, etb.v6, null, PorterDuff.Mode.SRC_IN);
        }
        this.h.g(this.n, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - gl.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - gl.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(etb.w0(null, etb.v6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(gl.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), etb.j0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        tl tlVar = this.h;
        if (tlVar != null) {
            tlVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        tl tlVar = this.h;
        if (tlVar != null) {
            tlVar.b();
        }
        super.onDetachedFromWindow();
    }
}

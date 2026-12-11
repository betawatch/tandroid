// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class maa extends FrameLayout implements bwb {
    public int a;
    public final ewb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final oe0 f;
    public final Paint h;

    public maa(Context context, ewb ewbVar) {
        super(context);
        this.h = new Paint(1);
        this.b = ewbVar;
        TextView textView = new TextView(context);
        this.d = textView;
        zr8.v(textView, 1, 20.0f);
        textView.setGravity(jh6.a0 ? 5 : 3);
        int i = jwb.j5;
        hxb.X(textView, i, ewbVar);
        boolean z = jh6.a0;
        addView(textView, b1f.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        oe0 oe0Var = new oe0(false);
        this.f = oe0Var;
        imageView.setImageDrawable(oe0Var);
        int w0 = jwb.w0(i, ewbVar);
        this.a = w0;
        oe0Var.a(w0);
        oe0Var.b(jwb.w0(i, ewbVar));
        oe0Var.k = 220.0f;
        addView(imageView, b1f.d(24, 24.0f, (jh6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new mt8(this, (byte) 26));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int w0 = jwb.w0(jwb.d7, this.b);
        Paint paint = this.h;
        paint.setColor(w0);
        canvas.drawRect(0.0f, getHeight() - am.h1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return am.M(56.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getHeaderHeight(), TLObject.FLAG_30));
    }

    public void setBackImage(int i) {
        this.c.setImageResource(i);
    }

    public void setCloseImageVisible(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
        boolean z2 = jh6.a0;
        this.d.setLayoutParams(b1f.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // bwb
    public final void updateColors() {
        oe0 oe0Var = this.f;
        if (oe0Var != null) {
            try {
                int w0 = jwb.w0(jwb.j5, this.b);
                if (w0 != this.a) {
                    this.a = w0;
                    oe0Var.a(w0);
                    oe0Var.b(w0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}

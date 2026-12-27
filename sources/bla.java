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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class bla extends FrameLayout implements hrd {
    public int a;
    public final krd b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final yf0 f;
    public final Paint h;

    public bla(Context context, krd krdVar) {
        super(context);
        this.h = new Paint(1);
        this.b = krdVar;
        TextView textView = new TextView(context);
        this.d = textView;
        g19.w(textView, 1, 20.0f);
        textView.setGravity(qo6.a0 ? 5 : 3);
        int i = ord.d5;
        qsd.X(textView, i, krdVar);
        boolean z = qo6.a0;
        addView(textView, tzg.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        yf0 yf0Var = new yf0(false);
        this.f = yf0Var;
        imageView.setImageDrawable(yf0Var);
        int u0 = ord.u0(i, krdVar);
        this.a = u0;
        yf0Var.a(u0);
        yf0Var.b(ord.u0(i, krdVar));
        yf0Var.k = 220.0f;
        addView(imageView, tzg.d(24, 24.0f, (qo6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new pz8(this, (byte) 28));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int u0 = ord.u0(ord.X6, this.b);
        Paint paint = this.h;
        paint.setColor(u0);
        canvas.drawRect(0.0f, getHeight() - an.i1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return an.M(56.0f);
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
        boolean z2 = qo6.a0;
        this.d.setLayoutParams(tzg.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // hrd
    public final void updateColors() {
        yf0 yf0Var = this.f;
        if (yf0Var != null) {
            try {
                int u0 = ord.u0(ord.d5, this.b);
                if (u0 != this.a) {
                    this.a = u0;
                    yf0Var.a(u0);
                    yf0Var.b(u0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}

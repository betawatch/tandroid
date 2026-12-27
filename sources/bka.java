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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class bka extends FrameLayout implements ypd {
    public int a;
    public final bqd b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final yf0 f;
    public final Paint h;

    public bka(Context context, bqd bqdVar) {
        super(context);
        this.h = new Paint(1);
        this.b = bqdVar;
        TextView textView = new TextView(context);
        this.d = textView;
        g09.w(textView, 1, 20.0f);
        textView.setGravity(oo6.a0 ? 5 : 3);
        int i = fqd.d5;
        hrd.X(textView, i, bqdVar);
        boolean z = oo6.a0;
        addView(textView, hyg.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        yf0 yf0Var = new yf0(false);
        this.f = yf0Var;
        imageView.setImageDrawable(yf0Var);
        int u0 = fqd.u0(i, bqdVar);
        this.a = u0;
        yf0Var.a(u0);
        yf0Var.b(fqd.u0(i, bqdVar));
        yf0Var.k = 220.0f;
        addView(imageView, hyg.d(24, 24.0f, (oo6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new py8(this, (byte) 28));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int u0 = fqd.u0(fqd.X6, this.b);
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
        boolean z2 = oo6.a0;
        this.d.setLayoutParams(hyg.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // ypd
    public final void updateColors() {
        yf0 yf0Var = this.f;
        if (yf0Var != null) {
            try {
                int u0 = fqd.u0(fqd.d5, this.b);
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
                lk4.g(e, true);
            }
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class g8a extends FrameLayout implements otb {
    public int a;
    public final rtb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final de0 f;
    public final Paint h;

    public g8a(Context context, rtb rtbVar) {
        super(context);
        this.h = new Paint(1);
        this.b = rtbVar;
        TextView textView = new TextView(context);
        this.d = textView;
        np8.v(textView, 1, 20.0f);
        textView.setGravity(of6.a0 ? 5 : 3);
        int i = wtb.j5;
        uub.X(textView, i, rtbVar);
        boolean z = of6.a0;
        addView(textView, sye.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        de0 de0Var = new de0(false);
        this.f = de0Var;
        imageView.setImageDrawable(de0Var);
        int v0 = wtb.v0(i, rtbVar);
        this.a = v0;
        de0Var.a(v0);
        de0Var.b(wtb.v0(i, rtbVar));
        de0Var.k = 220.0f;
        addView(imageView, sye.d(24, 24.0f, (of6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new ws8(this, (byte) 21));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int v0 = wtb.v0(wtb.d7, this.b);
        Paint paint = this.h;
        paint.setColor(v0);
        canvas.drawRect(0.0f, getHeight() - ol.f1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return ol.M(56.0f);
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
        boolean z2 = of6.a0;
        this.d.setLayoutParams(sye.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // otb
    public final void updateColors() {
        de0 de0Var = this.f;
        if (de0Var != null) {
            try {
                int v0 = wtb.v0(wtb.j5, this.b);
                if (v0 != this.a) {
                    this.a = v0;
                    de0Var.a(v0);
                    de0Var.b(v0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}

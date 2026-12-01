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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class r7a extends FrameLayout implements vsb {
    public int a;
    public final ysb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final qd0 f;
    public final Paint h;

    public r7a(Context context, ysb ysbVar) {
        super(context);
        this.h = new Paint(1);
        this.b = ysbVar;
        TextView textView = new TextView(context);
        this.d = textView;
        yo8.v(textView, 1, 20.0f);
        textView.setGravity(ve6.a0 ? 5 : 3);
        int i = ctb.j5;
        aub.X(textView, i, ysbVar);
        boolean z = ve6.a0;
        addView(textView, uxe.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        qd0 qd0Var = new qd0(false);
        this.f = qd0Var;
        imageView.setImageDrawable(qd0Var);
        int v0 = ctb.v0(i, ysbVar);
        this.a = v0;
        qd0Var.a(v0);
        qd0Var.b(ctb.v0(i, ysbVar));
        qd0Var.k = 220.0f;
        addView(imageView, uxe.d(24, 24.0f, (ve6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new gs8(this, (byte) 21));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int v0 = ctb.v0(ctb.d7, this.b);
        Paint paint = this.h;
        paint.setColor(v0);
        canvas.drawRect(0.0f, getHeight() - gl.f1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return gl.M(56.0f);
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
        boolean z2 = ve6.a0;
        this.d.setLayoutParams(uxe.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // vsb
    public final void updateColors() {
        qd0 qd0Var = this.f;
        if (qd0Var != null) {
            try {
                int v0 = ctb.v0(ctb.j5, this.b);
                if (v0 != this.a) {
                    this.a = v0;
                    qd0Var.a(v0);
                    qd0Var.b(v0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}

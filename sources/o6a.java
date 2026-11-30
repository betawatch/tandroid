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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class o6a extends FrameLayout implements qrb {
    public int a;
    public final trb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final gd0 f;
    public final Paint h;

    public o6a(Context context, trb trbVar) {
        super(context);
        this.h = new Paint(1);
        this.b = trbVar;
        TextView textView = new TextView(context);
        this.d = textView;
        tn8.v(textView, 1, 20.0f);
        textView.setGravity(xd6.a0 ? 5 : 3);
        int i = xrb.j5;
        vsb.X(textView, i, trbVar);
        boolean z = xd6.a0;
        addView(textView, rwe.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        gd0 gd0Var = new gd0(false);
        this.f = gd0Var;
        imageView.setImageDrawable(gd0Var);
        int v0 = xrb.v0(i, trbVar);
        this.a = v0;
        gd0Var.a(v0);
        gd0Var.b(xrb.v0(i, trbVar));
        gd0Var.k = 220.0f;
        addView(imageView, rwe.d(24, 24.0f, (xd6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new cr8(this, (byte) 21));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int v0 = xrb.v0(xrb.d7, this.b);
        Paint paint = this.h;
        paint.setColor(v0);
        canvas.drawRect(0.0f, getHeight() - hl.f1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return hl.M(56.0f);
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
        boolean z2 = xd6.a0;
        this.d.setLayoutParams(rwe.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // qrb
    public final void updateColors() {
        gd0 gd0Var = this.f;
        if (gd0Var != null) {
            try {
                int v0 = xrb.v0(xrb.j5, this.b);
                if (v0 != this.a) {
                    this.a = v0;
                    gd0Var.a(v0);
                    gd0Var.b(v0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}

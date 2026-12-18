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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class qja extends FrameLayout implements c6c {
    public int a;
    public final f6c b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final af0 f;
    public final Paint h;

    public qja(Context context, f6c f6cVar) {
        super(context);
        this.h = new Paint(1);
        this.b = f6cVar;
        TextView textView = new TextView(context);
        this.d = textView;
        wz8.w(textView, 1, 20.0f);
        textView.setGravity(on6.a0 ? 5 : 3);
        int i = j6c.d5;
        m7c.X(textView, i, f6cVar);
        boolean z = on6.a0;
        addView(textView, zdf.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        af0 af0Var = new af0(false);
        this.f = af0Var;
        imageView.setImageDrawable(af0Var);
        int u0 = j6c.u0(i, f6cVar);
        this.a = u0;
        af0Var.a(u0);
        af0Var.b(j6c.u0(i, f6cVar));
        af0Var.k = 220.0f;
        addView(imageView, zdf.d(24, 24.0f, (on6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new b19(this, (byte) 26));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int u0 = j6c.u0(j6c.X6, this.b);
        Paint paint = this.h;
        paint.setColor(u0);
        canvas.drawRect(0.0f, getHeight() - cm.h1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return cm.M(56.0f);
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
        boolean z2 = on6.a0;
        this.d.setLayoutParams(zdf.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // c6c
    public final void updateColors() {
        af0 af0Var = this.f;
        if (af0Var != null) {
            try {
                int u0 = j6c.u0(j6c.d5, this.b);
                if (u0 != this.a) {
                    this.a = u0;
                    af0Var.a(u0);
                    af0Var.b(u0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class t6a extends FrameLayout implements tue {
    public int a;
    public final wue b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final ze0 f;
    public final Paint h;

    public t6a(Context context, wue wueVar) {
        super(context);
        this.h = new Paint(1);
        this.b = wueVar;
        TextView textView = new TextView(context);
        this.d = textView;
        qp8.w(textView, 1, 20.0f);
        textView.setGravity(rf6.a0 ? 5 : 3);
        int i = ave.d5;
        bwe.X(textView, i, wueVar);
        boolean z = rf6.a0;
        addView(textView, g2i.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ze0 ze0Var = new ze0(false);
        this.f = ze0Var;
        imageView.setImageDrawable(ze0Var);
        int u0 = ave.u0(i, wueVar);
        this.a = u0;
        ze0Var.a(u0);
        ze0Var.b(ave.u0(i, wueVar));
        ze0Var.k = 220.0f;
        addView(imageView, g2i.d(24, 24.0f, (rf6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new bo8(this, (byte) 28));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int u0 = ave.u0(ave.X6, this.b);
        Paint paint = this.h;
        paint.setColor(u0);
        canvas.drawRect(0.0f, getHeight() - pm.i1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return pm.M(56.0f);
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
        boolean z2 = rf6.a0;
        this.d.setLayoutParams(g2i.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // tue
    public final void updateColors() {
        ze0 ze0Var = this.f;
        if (ze0Var != null) {
            try {
                int u0 = ave.u0(ave.d5, this.b);
                if (u0 != this.a) {
                    this.a = u0;
                    ze0Var.a(u0);
                    ze0Var.b(u0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}

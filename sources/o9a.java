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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class o9a extends FrameLayout implements evb {
    public int a;
    public final hvb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final ee0 f;
    public final Paint h;

    public o9a(Context context, hvb hvbVar) {
        super(context);
        this.h = new Paint(1);
        this.b = hvbVar;
        TextView textView = new TextView(context);
        this.d = textView;
        xq8.v(textView, 1, 20.0f);
        textView.setGravity(ag6.a0 ? 5 : 3);
        int i = lvb.j5;
        jwb.X(textView, i, hvbVar);
        boolean z = ag6.a0;
        addView(textView, j0f.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ee0 ee0Var = new ee0(false);
        this.f = ee0Var;
        imageView.setImageDrawable(ee0Var);
        int v0 = lvb.v0(i, hvbVar);
        this.a = v0;
        ee0Var.a(v0);
        ee0Var.b(lvb.v0(i, hvbVar));
        ee0Var.k = 220.0f;
        addView(imageView, j0f.d(24, 24.0f, (ag6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new au8(this, (byte) 22));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int v0 = lvb.v0(lvb.d7, this.b);
        Paint paint = this.h;
        paint.setColor(v0);
        canvas.drawRect(0.0f, getHeight() - pl.g1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return pl.M(56.0f);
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
        boolean z2 = ag6.a0;
        this.d.setLayoutParams(j0f.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // evb
    public final void updateColors() {
        ee0 ee0Var = this.f;
        if (ee0Var != null) {
            try {
                int v0 = lvb.v0(lvb.j5, this.b);
                if (v0 != this.a) {
                    this.a = v0;
                    ee0Var.a(v0);
                    ee0Var.b(v0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}

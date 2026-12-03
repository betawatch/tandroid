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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class h8a extends FrameLayout implements ptb {
    public int a;
    public final stb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final ee0 f;
    public final Paint h;

    public h8a(Context context, stb stbVar) {
        super(context);
        this.h = new Paint(1);
        this.b = stbVar;
        TextView textView = new TextView(context);
        this.d = textView;
        op8.v(textView, 1, 20.0f);
        textView.setGravity(qf6.a0 ? 5 : 3);
        int i = wtb.j5;
        uub.X(textView, i, stbVar);
        boolean z = qf6.a0;
        addView(textView, sye.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ee0 ee0Var = new ee0(false);
        this.f = ee0Var;
        imageView.setImageDrawable(ee0Var);
        int v0 = wtb.v0(i, stbVar);
        this.a = v0;
        ee0Var.a(v0);
        ee0Var.b(wtb.v0(i, stbVar));
        ee0Var.k = 220.0f;
        addView(imageView, sye.d(24, 24.0f, (qf6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new xs8(this, (byte) 21));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int v0 = wtb.v0(wtb.d7, this.b);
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
        boolean z2 = qf6.a0;
        this.d.setLayoutParams(sye.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // ptb
    public final void updateColors() {
        ee0 ee0Var = this.f;
        if (ee0Var != null) {
            try {
                int v0 = wtb.v0(wtb.j5, this.b);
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
                ve4.g(e, true);
            }
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}

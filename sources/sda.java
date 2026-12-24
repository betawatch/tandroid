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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class sda extends FrameLayout implements h0c {
    public int a;
    public final k0c b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final pe0 f;
    public final Paint h;

    public sda(Context context, k0c k0cVar) {
        super(context);
        this.h = new Paint(1);
        this.b = k0cVar;
        TextView textView = new TextView(context);
        this.d = textView;
        vu8.w(textView, 1, 20.0f);
        textView.setGravity(wi6.a0 ? 5 : 3);
        int i = p0c.d5;
        r1c.X(textView, i, k0cVar);
        boolean z = wi6.a0;
        addView(textView, o6f.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        pe0 pe0Var = new pe0(false);
        this.f = pe0Var;
        imageView.setImageDrawable(pe0Var);
        int u0 = p0c.u0(i, k0cVar);
        this.a = u0;
        pe0Var.a(u0);
        pe0Var.b(p0c.u0(i, k0cVar));
        pe0Var.k = 220.0f;
        addView(imageView, o6f.d(24, 24.0f, (wi6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new aw8(this, (byte) 26));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int u0 = p0c.u0(p0c.X6, this.b);
        Paint paint = this.h;
        paint.setColor(u0);
        canvas.drawRect(0.0f, getHeight() - bm.i1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return bm.M(56.0f);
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
        boolean z2 = wi6.a0;
        this.d.setLayoutParams(o6f.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // h0c
    public final void updateColors() {
        pe0 pe0Var = this.f;
        if (pe0Var != null) {
            try {
                int u0 = p0c.u0(p0c.d5, this.b);
                if (u0 != this.a) {
                    this.a = u0;
                    pe0Var.a(u0);
                    pe0Var.b(u0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}

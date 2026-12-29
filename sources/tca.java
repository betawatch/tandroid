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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class tca extends FrameLayout implements rle {
    public int a;
    public final ule b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final ff0 f;
    public final Paint h;

    public tca(Context context, ule uleVar) {
        super(context);
        this.h = new Paint(1);
        this.b = uleVar;
        TextView textView = new TextView(context);
        this.d = textView;
        nu8.w(textView, 1, 20.0f);
        textView.setGravity(fj6.a0 ? 5 : 3);
        int i = yle.d5;
        ane.X(textView, i, uleVar);
        boolean z = fj6.a0;
        addView(textView, euh.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ff0 ff0Var = new ff0(false);
        this.f = ff0Var;
        imageView.setImageDrawable(ff0Var);
        int u0 = yle.u0(i, uleVar);
        this.a = u0;
        ff0Var.a(u0);
        ff0Var.b(yle.u0(i, uleVar));
        ff0Var.k = 220.0f;
        addView(imageView, euh.d(24, 24.0f, (fj6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new xs8(this, (byte) 28));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int u0 = yle.u0(yle.X6, this.b);
        Paint paint = this.h;
        paint.setColor(u0);
        canvas.drawRect(0.0f, getHeight() - nm.i1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return nm.M(56.0f);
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
        boolean z2 = fj6.a0;
        this.d.setLayoutParams(euh.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // rle
    public final void updateColors() {
        ff0 ff0Var = this.f;
        if (ff0Var != null) {
            try {
                int u0 = yle.u0(yle.d5, this.b);
                if (u0 != this.a) {
                    this.a = u0;
                    ff0Var.a(u0);
                    ff0Var.b(u0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}

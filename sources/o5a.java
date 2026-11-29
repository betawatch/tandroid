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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class o5a extends FrameLayout implements tqb {
    public int a;
    public final wqb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final ge0 f;
    public final Paint h;

    public o5a(Context context, wqb wqbVar) {
        super(context);
        this.h = new Paint(1);
        this.b = wqbVar;
        TextView textView = new TextView(context);
        this.d = textView;
        um8.v(textView, 1, 20.0f);
        textView.setGravity(nd6.a0 ? 5 : 3);
        int i = brb.j5;
        asb.X(textView, i, wqbVar);
        boolean z = nd6.a0;
        addView(textView, dve.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ge0 ge0Var = new ge0(false);
        this.f = ge0Var;
        imageView.setImageDrawable(ge0Var);
        int v0 = brb.v0(i, wqbVar);
        this.a = v0;
        ge0Var.a(v0);
        ge0Var.b(brb.v0(i, wqbVar));
        ge0Var.k = 220.0f;
        addView(imageView, dve.d(24, 24.0f, (nd6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new uo8(this, (byte) 24));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int v0 = brb.v0(brb.d7, this.b);
        Paint paint = this.h;
        paint.setColor(v0);
        canvas.drawRect(0.0f, getHeight() - hm.e1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return hm.L(56.0f);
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
        boolean z2 = nd6.a0;
        this.d.setLayoutParams(dve.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // tqb
    public final void updateColors() {
        ge0 ge0Var = this.f;
        if (ge0Var != null) {
            try {
                int v0 = brb.v0(brb.j5, this.b);
                if (v0 != this.a) {
                    this.a = v0;
                    ge0Var.a(v0);
                    ge0Var.b(v0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}

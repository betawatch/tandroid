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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class h5a extends FrameLayout implements hqb {
    public int a;
    public final kqb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final gd0 f;
    public final Paint h;

    public h5a(Context context, kqb kqbVar) {
        super(context);
        this.h = new Paint(1);
        this.b = kqbVar;
        TextView textView = new TextView(context);
        this.d = textView;
        km8.v(textView, 1, 20.0f);
        textView.setGravity(sc6.a0 ? 5 : 3);
        int i = pqb.j5;
        nrb.X(textView, i, kqbVar);
        boolean z = sc6.a0;
        addView(textView, que.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        gd0 gd0Var = new gd0(false);
        this.f = gd0Var;
        imageView.setImageDrawable(gd0Var);
        int v0 = pqb.v0(i, kqbVar);
        this.a = v0;
        gd0Var.a(v0);
        gd0Var.b(pqb.v0(i, kqbVar));
        gd0Var.k = 220.0f;
        addView(imageView, que.d(24, 24.0f, (sc6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new up8(this, (byte) 21));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int v0 = pqb.v0(pqb.d7, this.b);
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
        boolean z2 = sc6.a0;
        this.d.setLayoutParams(que.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // hqb
    public final void updateColors() {
        gd0 gd0Var = this.f;
        if (gd0Var != null) {
            try {
                int v0 = pqb.v0(pqb.j5, this.b);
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
                yc4.g(e, true);
            }
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}

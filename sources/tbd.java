// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class tbd extends FrameLayout implements h0c {
    public final ImageView a;
    public final TextView b;
    public final jy0 c;
    public qm d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public tbd(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, n6f.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        r1c.X(textView, p0c.A6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, n6f.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        jy0 jy0Var = new jy0((byte) 12, context, this);
        this.c = jy0Var;
        r1c.X(jy0Var, p0c.s6, null);
        jy0Var.setTextSize(1, 13.0f);
        jy0Var.setMaxLines(1);
        jy0Var.setEllipsize(truncateAt);
        jy0Var.setPivotX(0.0f);
        addView(jy0Var, n6f.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        r1c.s(imageView2, p0c.u6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, n6f.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(bm.M(64.0f), getHeight() - 1, getWidth(), getHeight(), p0c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                p0c.A1(p0c.p1(0.1f, p0c.v0(null, p0c.A6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}

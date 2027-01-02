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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class i6g extends FrameLayout implements xue {
    public final ImageView a;
    public final TextView b;
    public final fy0 c;
    public en d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public i6g(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, f2i.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        fwe.X(textView, eve.A6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, f2i.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        fy0 fy0Var = new fy0((byte) 12, context, this);
        this.c = fy0Var;
        fwe.X(fy0Var, eve.s6, null);
        fy0Var.setTextSize(1, 13.0f);
        fy0Var.setMaxLines(1);
        fy0Var.setEllipsize(truncateAt);
        fy0Var.setPivotX(0.0f);
        addView(fy0Var, f2i.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        fwe.s(imageView2, eve.u6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, f2i.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(pm.M(64.0f), getHeight() - 1, getWidth(), getHeight(), eve.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                eve.B1(eve.q1(0.1f, eve.v0(null, eve.A6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}

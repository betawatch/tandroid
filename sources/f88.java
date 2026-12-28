// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f88 extends FrameLayout implements tie {
    public boolean a;
    public int b;
    public final int c;
    public final wie d;
    public final FrameLayout e;
    public final cg0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public f88(int i, wie wieVar, Context context) {
        super(context);
        this.c = i;
        this.d = wieVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, nqh.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.f = cg0Var;
        cg0Var.setImageResource(R.drawable.msg2_permissions);
        a();
        frameLayout.addView(cg0Var, nqh.e(36, 36, 17));
        TextView b = c0i.b(context, 15.0f, aje.A6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, nqh.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = aje.s6;
        TextView b2 = c0i.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, nqh.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        cke.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i3, wieVar), 1, -1);
        yje M = cke.M(i3);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M, wieVar);
        addView(imageView, nqh.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = aje.q1(0.3f, aje.u0(aje.A6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            Paint V0 = aje.V0(this.d);
            if (V0 == null) {
                V0 = aje.h0;
            }
            canvas.drawRect(nm.M(ki6.a0 ? 0.0f : 72.0f), getMeasuredHeight() - 1, getWidth() - nm.M(ki6.a0 ? 72.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // tie
    public final void updateColors() {
        cg0 cg0Var;
        int q1;
        try {
            if (!this.a || (cg0Var = this.f) == null || (q1 = aje.q1(0.3f, aje.u0(aje.A6, this.d))) == this.b) {
                return;
            }
            this.b = q1;
            cg0Var.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}

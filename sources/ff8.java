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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ff8 extends FrameLayout implements w6c {
    public boolean a;
    public int b;
    public final int c;
    public final z6c d;
    public final FrameLayout e;
    public final yg0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public ff8(int i, z6c z6cVar, Context context) {
        super(context);
        this.c = i;
        this.d = z6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, eff.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.f = yg0Var;
        yg0Var.setImageResource(R.drawable.msg2_permissions);
        a();
        frameLayout.addView(yg0Var, eff.e(36, 36, 17));
        TextView b = eof.b(context, 15.0f, d7c.A6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, eff.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = d7c.s6;
        TextView b2 = eof.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, eff.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        f8c.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i3, z6cVar), 1, -1);
        b8c M = f8c.M(i3);
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, M, z6cVar);
        addView(imageView, eff.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = d7c.q1(0.3f, d7c.u0(d7c.A6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            Paint V0 = d7c.V0(this.d);
            if (V0 == null) {
                V0 = d7c.h0;
            }
            canvas.drawRect(cn.M(uo6.a0 ? 0.0f : 72.0f), getMeasuredHeight() - 1, getWidth() - cn.M(uo6.a0 ? 72.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), TLObject.FLAG_30));
    }

    @Override // w6c
    public final void updateColors() {
        yg0 yg0Var;
        int q1;
        try {
            if (!this.a || (yg0Var = this.f) == null || (q1 = d7c.q1(0.3f, d7c.u0(d7c.A6, this.d))) == this.b) {
                return;
            }
            this.b = q1;
            yg0Var.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

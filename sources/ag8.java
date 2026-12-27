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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ag8 extends FrameLayout implements hrd {
    public boolean a;
    public int b;
    public final int c;
    public final krd d;
    public final FrameLayout e;
    public final vg0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public ag8(int i, krd krdVar, Context context) {
        super(context);
        this.c = i;
        this.d = krdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, tzg.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.f = vg0Var;
        vg0Var.setImageResource(R.drawable.msg2_permissions);
        a();
        frameLayout.addView(vg0Var, tzg.e(36, 36, 17));
        TextView b = c9h.b(context, 15.0f, ord.A6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, tzg.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = ord.s6;
        TextView b2 = c9h.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, tzg.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        qsd.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i3, krdVar), 1, -1);
        msd M = qsd.M(i3);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, M, krdVar);
        addView(imageView, tzg.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = ord.q1(0.3f, ord.u0(ord.A6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            Paint V0 = ord.V0(this.d);
            if (V0 == null) {
                V0 = ord.h0;
            }
            canvas.drawRect(an.M(qo6.a0 ? 0.0f : 72.0f), getMeasuredHeight() - 1, getWidth() - an.M(qo6.a0 ? 72.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        vg0 vg0Var;
        int q1;
        try {
            if (!this.a || (vg0Var = this.f) == null || (q1 = ord.q1(0.3f, ord.u0(ord.A6, this.d))) == this.b) {
                return;
            }
            this.b = q1;
            vg0Var.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}

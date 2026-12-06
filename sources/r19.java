// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r19 extends LinearLayout implements kvb {
    public final hy8 a;
    public final lf6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public r19(Context context, hy8 hy8Var) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = hy8Var;
        setOrientation(1);
        lf6 lf6Var = new lf6();
        this.b = lf6Var;
        int i = svb.G6;
        int w0 = svb.w0(i, hy8Var);
        lf6Var.g(svb.r1(0.05f, w0), svb.r1(0.15f, w0), svb.r1(0.1f, w0), svb.r1(0.3f, w0));
        lf6Var.j(4.0f);
        lf6Var.x.setStrokeWidth(ul.M(1.0f));
        imageReceiver.q0(ul.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(fg6.a0 ? 5 : 3);
        qwb.X(textView, i, hy8Var);
        textView.setTextSize(1, 16.0f);
        boolean z = fg6.a0;
        addView(textView, n0f.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(fg6.a0 ? 5 : 3);
        qwb.X(textView2, svb.z6, hy8Var);
        textView2.setText(fg6.M0(2131752663, null));
        textView2.setTextSize(1, 13.0f);
        boolean z2 = fg6.a0;
        addView(textView2, n0f.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(sr5.p(x5d.b(tL_businessLocation.geo_point, ul.M(44.0f), ul.M(44.0f), 15, Math.min(2, (int) Math.ceil(ul.p)))), "44_44", this.b, 0L, null, null, 0);
            } else {
                imageReceiver.g0(null);
            }
        }
        this.e = z;
        setPadding(0, 0, 0, z ? 1 : 0);
        invalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float M = fg6.a0 ? ul.M(16.0f) : getWidth() - ul.M(60.0f);
        float M2 = ul.M(8.0f);
        float M3 = ul.M(44.0f);
        float M4 = ul.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = svb.V0("paintDivider", this.a);
            if (V0 == null) {
                V0 = svb.j0;
            }
            canvas.drawRect(ul.M(fg6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - ul.M(fg6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // kvb
    public final void updateColors() {
        lf6 lf6Var = this.b;
        if (lf6Var != null) {
            try {
                int w0 = svb.w0(svb.G6, this.a);
                lf6Var.g(svb.r1(0.05f, w0), svb.r1(0.15f, w0), svb.r1(0.1f, w0), svb.r1(0.3f, w0));
                invalidate();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}

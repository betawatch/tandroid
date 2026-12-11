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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p29 extends LinearLayout implements bwb {
    public final ez8 a;
    public final pg6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public p29(Context context, ez8 ez8Var) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = ez8Var;
        setOrientation(1);
        pg6 pg6Var = new pg6();
        this.b = pg6Var;
        int i = jwb.G6;
        int w0 = jwb.w0(i, ez8Var);
        pg6Var.g(jwb.r1(0.05f, w0), jwb.r1(0.15f, w0), jwb.r1(0.1f, w0), jwb.r1(0.3f, w0));
        pg6Var.j(4.0f);
        pg6Var.x.setStrokeWidth(am.M(1.0f));
        imageReceiver.q0(am.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(jh6.a0 ? 5 : 3);
        hxb.X(textView, i, ez8Var);
        textView.setTextSize(1, 16.0f);
        boolean z = jh6.a0;
        addView(textView, b1f.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(jh6.a0 ? 5 : 3);
        hxb.X(textView2, jwb.z6, ez8Var);
        textView2.setText(jh6.M0(2131752664, null));
        textView2.setTextSize(1, 13.0f);
        boolean z2 = jh6.a0;
        addView(textView2, b1f.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(vs5.p(g6d.b(tL_businessLocation.geo_point, am.M(44.0f), am.M(44.0f), 15, Math.min(2, (int) Math.ceil(am.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = jh6.a0 ? am.M(16.0f) : getWidth() - am.M(60.0f);
        float M2 = am.M(8.0f);
        float M3 = am.M(44.0f);
        float M4 = am.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = jwb.V0("paintDivider", this.a);
            if (V0 == null) {
                V0 = jwb.j0;
            }
            canvas.drawRect(am.M(jh6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - am.M(jh6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // bwb
    public final void updateColors() {
        pg6 pg6Var = this.b;
        if (pg6Var != null) {
            try {
                int w0 = jwb.w0(jwb.G6, this.a);
                pg6Var.g(jwb.r1(0.05f, w0), jwb.r1(0.15f, w0), jwb.r1(0.1f, w0), jwb.r1(0.3f, w0));
                invalidate();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}

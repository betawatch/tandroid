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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gb9 extends LinearLayout implements w6c {
    public final z6c a;
    public final ao6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public gb9(Context context, z6c z6cVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = z6cVar;
        setOrientation(1);
        ao6 ao6Var = new ao6();
        this.b = ao6Var;
        int i = d7c.A6;
        int u0 = d7c.u0(i, z6cVar);
        ao6Var.h(d7c.q1(0.05f, u0), d7c.q1(0.15f, u0), d7c.q1(0.1f, u0), d7c.q1(0.3f, u0));
        ao6Var.k(4.0f);
        ao6Var.x.setStrokeWidth(cn.M(1.0f));
        imageReceiver.p0(cn.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(uo6.a0 ? 5 : 3);
        f8c.X(textView, i, z6cVar);
        textView.setTextSize(1, 16.0f);
        boolean z = uo6.a0;
        addView(textView, eff.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(uo6.a0 ? 5 : 3);
        k09.y(textView2, d7c.t6, z6cVar, null, 2131752632);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = uo6.a0;
        addView(textView2, eff.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.b0(tz5.p(bkd.b(tL_businessLocation.geo_point, cn.M(44.0f), cn.M(44.0f), 15, Math.min(2, (int) Math.ceil(cn.p)))), "44_44", this.b, 0L, null, null, 0);
            } else {
                imageReceiver.f0(null);
            }
        }
        this.e = z;
        setPadding(0, 0, 0, z ? 1 : 0);
        invalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float M = uo6.a0 ? cn.M(16.0f) : getWidth() - cn.M(60.0f);
        float M2 = cn.M(8.0f);
        float M3 = cn.M(44.0f);
        float M4 = cn.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.h0(M, M2, M3, M4);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = d7c.V0(this.a);
            if (V0 == null) {
                V0 = d7c.h0;
            }
            canvas.drawRect(cn.M(uo6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - cn.M(uo6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // w6c
    public final void updateColors() {
        ao6 ao6Var = this.b;
        if (ao6Var != null) {
            try {
                int u0 = d7c.u0(d7c.A6, this.a);
                ao6Var.h(d7c.q1(0.05f, u0), d7c.q1(0.15f, u0), d7c.q1(0.1f, u0), d7c.q1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

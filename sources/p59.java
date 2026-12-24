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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class p59 extends LinearLayout implements h0c {
    public final k0c a;
    public final ci6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public p59(Context context, k0c k0cVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = k0cVar;
        setOrientation(1);
        ci6 ci6Var = new ci6();
        this.b = ci6Var;
        int i = p0c.A6;
        int u0 = p0c.u0(i, k0cVar);
        ci6Var.h(p0c.p1(0.05f, u0), p0c.p1(0.15f, u0), p0c.p1(0.1f, u0), p0c.p1(0.3f, u0));
        ci6Var.k(4.0f);
        ci6Var.x.setStrokeWidth(bm.M(1.0f));
        imageReceiver.o0(bm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(wi6.a0 ? 5 : 3);
        r1c.X(textView, i, k0cVar);
        textView.setTextSize(1, 16.0f);
        boolean z = wi6.a0;
        addView(textView, o6f.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(wi6.a0 ? 5 : 3);
        vu8.y(textView2, p0c.t6, k0cVar, null, 2131752664);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = wi6.a0;
        addView(textView2, o6f.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.a0(gu5.p(vbd.b(tL_businessLocation.geo_point, bm.M(44.0f), bm.M(44.0f), 15, Math.min(2, (int) Math.ceil(bm.p)))), "44_44", this.b, 0L, null, null, 0);
            } else {
                imageReceiver.e0(null);
            }
        }
        this.e = z;
        setPadding(0, 0, 0, z ? 1 : 0);
        invalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float M = wi6.a0 ? bm.M(16.0f) : getWidth() - bm.M(60.0f);
        float M2 = bm.M(8.0f);
        float M3 = bm.M(44.0f);
        float M4 = bm.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g0(M, M2, M3, M4);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = p0c.U0(this.a);
            if (U0 == null) {
                U0 = p0c.h0;
            }
            canvas.drawRect(bm.M(wi6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - bm.M(wi6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // h0c
    public final void updateColors() {
        ci6 ci6Var = this.b;
        if (ci6Var != null) {
            try {
                int u0 = p0c.u0(p0c.A6, this.a);
                ci6Var.h(p0c.p1(0.05f, u0), p0c.p1(0.15f, u0), p0c.p1(0.1f, u0), p0c.p1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}

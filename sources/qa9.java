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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qa9 extends LinearLayout implements c6c {
    public final e79 a;
    public final um6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public qa9(Context context, e79 e79Var) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = e79Var;
        setOrientation(1);
        um6 um6Var = new um6();
        this.b = um6Var;
        int i = j6c.A6;
        int u0 = j6c.u0(i, e79Var);
        um6Var.h(j6c.p1(0.05f, u0), j6c.p1(0.15f, u0), j6c.p1(0.1f, u0), j6c.p1(0.3f, u0));
        um6Var.k(4.0f);
        um6Var.x.setStrokeWidth(cm.M(1.0f));
        imageReceiver.p0(cm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(on6.a0 ? 5 : 3);
        m7c.X(textView, i, e79Var);
        textView.setTextSize(1, 16.0f);
        boolean z = on6.a0;
        addView(textView, zdf.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(on6.a0 ? 5 : 3);
        m7c.X(textView2, j6c.t6, e79Var);
        textView2.setText(on6.M0(2131752664, null));
        textView2.setTextSize(1, 13.0f);
        boolean z2 = on6.a0;
        addView(textView2, zdf.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.b0(qy5.p(vid.b(tL_businessLocation.geo_point, cm.M(44.0f), cm.M(44.0f), 15, Math.min(2, (int) Math.ceil(cm.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = on6.a0 ? cm.M(16.0f) : getWidth() - cm.M(60.0f);
        float M2 = cm.M(8.0f);
        float M3 = cm.M(44.0f);
        float M4 = cm.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.h0(M, M2, M3, M4);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint T0 = j6c.T0(this.a);
            if (T0 == null) {
                T0 = j6c.h0;
            }
            canvas.drawRect(cm.M(on6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - cm.M(on6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), T0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // c6c
    public final void updateColors() {
        um6 um6Var = this.b;
        if (um6Var != null) {
            try {
                int u0 = j6c.u0(j6c.A6, this.a);
                um6Var.h(j6c.p1(0.05f, u0), j6c.p1(0.15f, u0), j6c.p1(0.1f, u0), j6c.p1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

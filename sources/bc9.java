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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bc9 extends LinearLayout implements hrd {
    public final krd a;
    public final wn6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public bc9(Context context, krd krdVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = krdVar;
        setOrientation(1);
        wn6 wn6Var = new wn6();
        this.b = wn6Var;
        int i = ord.A6;
        int u0 = ord.u0(i, krdVar);
        wn6Var.h(ord.q1(0.05f, u0), ord.q1(0.15f, u0), ord.q1(0.1f, u0), ord.q1(0.3f, u0));
        wn6Var.k(4.0f);
        wn6Var.x.setStrokeWidth(an.M(1.0f));
        imageReceiver.p0(an.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(qo6.a0 ? 5 : 3);
        qsd.X(textView, i, krdVar);
        textView.setTextSize(1, 16.0f);
        boolean z = qo6.a0;
        addView(textView, tzg.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(qo6.a0 ? 5 : 3);
        g19.y(textView2, ord.t6, krdVar, null, 2131752632);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = qo6.a0;
        addView(textView2, tzg.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.b0(oz5.p(r4f.b(tL_businessLocation.geo_point, an.M(44.0f), an.M(44.0f), 15, Math.min(2, (int) Math.ceil(an.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = qo6.a0 ? an.M(16.0f) : getWidth() - an.M(60.0f);
        float M2 = an.M(8.0f);
        float M3 = an.M(44.0f);
        float M4 = an.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.h0(M, M2, M3, M4);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = ord.V0(this.a);
            if (V0 == null) {
                V0 = ord.h0;
            }
            canvas.drawRect(an.M(qo6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - an.M(qo6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // hrd
    public final void updateColors() {
        wn6 wn6Var = this.b;
        if (wn6Var != null) {
            try {
                int u0 = ord.u0(ord.A6, this.a);
                wn6Var.h(ord.q1(0.05f, u0), ord.q1(0.15f, u0), ord.q1(0.1f, u0), ord.q1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}

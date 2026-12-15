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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class s39 extends LinearLayout implements oxb {
    public final f09 a;
    public final lh6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public s39(Context context, f09 f09Var) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = f09Var;
        setOrientation(1);
        lh6 lh6Var = new lh6();
        this.b = lh6Var;
        int i = vxb.A6;
        int u0 = vxb.u0(i, f09Var);
        lh6Var.h(vxb.p1(0.05f, u0), vxb.p1(0.15f, u0), vxb.p1(0.1f, u0), vxb.p1(0.3f, u0));
        lh6Var.k(4.0f);
        lh6Var.x.setStrokeWidth(bm.M(1.0f));
        imageReceiver.q0(bm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(fi6.a0 ? 5 : 3);
        xyb.X(textView, i, f09Var);
        textView.setTextSize(1, 16.0f);
        boolean z = fi6.a0;
        addView(textView, x2f.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(fi6.a0 ? 5 : 3);
        xyb.X(textView2, vxb.t6, f09Var);
        textView2.setText(fi6.M0(2131752664, null));
        textView2.setTextSize(1, 13.0f);
        boolean z2 = fi6.a0;
        addView(textView2, x2f.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(qt5.p(b8d.b(tL_businessLocation.geo_point, bm.M(44.0f), bm.M(44.0f), 15, Math.min(2, (int) Math.ceil(bm.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = fi6.a0 ? bm.M(16.0f) : getWidth() - bm.M(60.0f);
        float M2 = bm.M(8.0f);
        float M3 = bm.M(44.0f);
        float M4 = bm.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint T0 = vxb.T0(this.a);
            if (T0 == null) {
                T0 = vxb.h0;
            }
            canvas.drawRect(bm.M(fi6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - bm.M(fi6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), T0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // oxb
    public final void updateColors() {
        lh6 lh6Var = this.b;
        if (lh6Var != null) {
            try {
                int u0 = vxb.u0(vxb.A6, this.a);
                lh6Var.h(vxb.p1(0.05f, u0), vxb.p1(0.15f, u0), vxb.p1(0.1f, u0), vxb.p1(0.3f, u0));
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

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

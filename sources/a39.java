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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a39 extends LinearLayout implements fwb {
    public final nz8 a;
    public final qg6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public a39(Context context, nz8 nz8Var) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = nz8Var;
        setOrientation(1);
        qg6 qg6Var = new qg6();
        this.b = qg6Var;
        int i = nwb.G6;
        int w0 = nwb.w0(i, nz8Var);
        qg6Var.g(nwb.r1(0.05f, w0), nwb.r1(0.15f, w0), nwb.r1(0.1f, w0), nwb.r1(0.3f, w0));
        qg6Var.j(4.0f);
        qg6Var.x.setStrokeWidth(bm.M(1.0f));
        imageReceiver.q0(bm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(kh6.a0 ? 5 : 3);
        lxb.X(textView, i, nz8Var);
        textView.setTextSize(1, 16.0f);
        boolean z = kh6.a0;
        addView(textView, k1f.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(kh6.a0 ? 5 : 3);
        lxb.X(textView2, nwb.z6, nz8Var);
        textView2.setText(kh6.M0(2131752663, null));
        textView2.setTextSize(1, 13.0f);
        boolean z2 = kh6.a0;
        addView(textView2, k1f.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(ws5.p(q6d.b(tL_businessLocation.geo_point, bm.M(44.0f), bm.M(44.0f), 15, Math.min(2, (int) Math.ceil(bm.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = kh6.a0 ? bm.M(16.0f) : getWidth() - bm.M(60.0f);
        float M2 = bm.M(8.0f);
        float M3 = bm.M(44.0f);
        float M4 = bm.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = nwb.V0("paintDivider", this.a);
            if (V0 == null) {
                V0 = nwb.j0;
            }
            canvas.drawRect(bm.M(kh6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - bm.M(kh6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // fwb
    public final void updateColors() {
        qg6 qg6Var = this.b;
        if (qg6Var != null) {
            try {
                int w0 = nwb.w0(nwb.G6, this.a);
                qg6Var.g(nwb.r1(0.05f, w0), nwb.r1(0.15f, w0), nwb.r1(0.1f, w0), nwb.r1(0.3f, w0));
                invalidate();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}

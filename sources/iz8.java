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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class iz8 extends LinearLayout implements vsb {
    public final ysb a;
    public final be6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public iz8(Context context, ysb ysbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = ysbVar;
        setOrientation(1);
        be6 be6Var = new be6();
        this.b = be6Var;
        int i = ctb.G6;
        int v0 = ctb.v0(i, ysbVar);
        be6Var.g(ctb.p1(0.05f, v0), ctb.p1(0.15f, v0), ctb.p1(0.1f, v0), ctb.p1(0.3f, v0));
        be6Var.j(4.0f);
        be6Var.x.setStrokeWidth(gl.M(1.0f));
        imageReceiver.q0(gl.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(ve6.a0 ? 5 : 3);
        aub.X(textView, i, ysbVar);
        textView.setTextSize(1, 16.0f);
        boolean z = ve6.a0;
        addView(textView, uxe.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(ve6.a0 ? 5 : 3);
        yo8.x(textView2, ctb.z6, ysbVar, null, 2131752662);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = ve6.a0;
        addView(textView2, uxe.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(jq5.p(b3d.b(tL_businessLocation.geo_point, gl.M(44.0f), gl.M(44.0f), 15, Math.min(2, (int) Math.ceil(gl.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = ve6.a0 ? gl.M(16.0f) : getWidth() - gl.M(60.0f);
        float M2 = gl.M(8.0f);
        float M3 = gl.M(44.0f);
        float M4 = gl.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = ctb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = ctb.j0;
            }
            canvas.drawRect(gl.M(ve6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - gl.M(ve6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // vsb
    public final void updateColors() {
        be6 be6Var = this.b;
        if (be6Var != null) {
            try {
                int v0 = ctb.v0(ctb.G6, this.a);
                be6Var.g(ctb.p1(0.05f, v0), ctb.p1(0.15f, v0), ctb.p1(0.1f, v0), ctb.p1(0.3f, v0));
                invalidate();
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}

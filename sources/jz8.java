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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class jz8 extends LinearLayout implements xsb {
    public final atb a;
    public final ae6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public jz8(Context context, atb atbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = atbVar;
        setOrientation(1);
        ae6 ae6Var = new ae6();
        this.b = ae6Var;
        int i = etb.G6;
        int v0 = etb.v0(i, atbVar);
        ae6Var.g(etb.p1(0.05f, v0), etb.p1(0.15f, v0), etb.p1(0.1f, v0), etb.p1(0.3f, v0));
        ae6Var.j(4.0f);
        ae6Var.x.setStrokeWidth(gl.M(1.0f));
        imageReceiver.q0(gl.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(ue6.a0 ? 5 : 3);
        cub.X(textView, i, atbVar);
        textView.setTextSize(1, 16.0f);
        boolean z = ue6.a0;
        addView(textView, vxe.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(ue6.a0 ? 5 : 3);
        zo8.x(textView2, etb.z6, atbVar, null, 2131752662);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = ue6.a0;
        addView(textView2, vxe.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(iq5.p(c3d.b(tL_businessLocation.geo_point, gl.M(44.0f), gl.M(44.0f), 15, Math.min(2, (int) Math.ceil(gl.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = ue6.a0 ? gl.M(16.0f) : getWidth() - gl.M(60.0f);
        float M2 = gl.M(8.0f);
        float M3 = gl.M(44.0f);
        float M4 = gl.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = etb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = etb.j0;
            }
            canvas.drawRect(gl.M(ue6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - gl.M(ue6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // xsb
    public final void updateColors() {
        ae6 ae6Var = this.b;
        if (ae6Var != null) {
            try {
                int v0 = etb.v0(etb.G6, this.a);
                ae6Var.g(etb.p1(0.05f, v0), etb.p1(0.15f, v0), etb.p1(0.1f, v0), etb.p1(0.3f, v0));
                invalidate();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}

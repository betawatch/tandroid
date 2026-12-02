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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class a09 extends LinearLayout implements ptb {
    public final stb a;
    public final ve6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public a09(Context context, stb stbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = stbVar;
        setOrientation(1);
        ve6 ve6Var = new ve6();
        this.b = ve6Var;
        int i = xtb.G6;
        int v0 = xtb.v0(i, stbVar);
        ve6Var.g(xtb.p1(0.05f, v0), xtb.p1(0.15f, v0), xtb.p1(0.1f, v0), xtb.p1(0.3f, v0));
        ve6Var.j(4.0f);
        ve6Var.x.setStrokeWidth(ol.M(1.0f));
        imageReceiver.q0(ol.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(pf6.a0 ? 5 : 3);
        vub.X(textView, i, stbVar);
        textView.setTextSize(1, 16.0f);
        boolean z = pf6.a0;
        addView(textView, tye.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(pf6.a0 ? 5 : 3);
        op8.x(textView2, xtb.z6, stbVar, null, 2131752662);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = pf6.a0;
        addView(textView2, tye.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(dr5.p(b4d.b(tL_businessLocation.geo_point, ol.M(44.0f), ol.M(44.0f), 15, Math.min(2, (int) Math.ceil(ol.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = pf6.a0 ? ol.M(16.0f) : getWidth() - ol.M(60.0f);
        float M2 = ol.M(8.0f);
        float M3 = ol.M(44.0f);
        float M4 = ol.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = xtb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = xtb.j0;
            }
            canvas.drawRect(ol.M(pf6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - ol.M(pf6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // ptb
    public final void updateColors() {
        ve6 ve6Var = this.b;
        if (ve6Var != null) {
            try {
                int v0 = xtb.v0(xtb.G6, this.a);
                ve6Var.g(xtb.p1(0.05f, v0), xtb.p1(0.15f, v0), xtb.p1(0.1f, v0), xtb.p1(0.3f, v0));
                invalidate();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class b09 extends LinearLayout implements ptb {
    public final stb a;
    public final we6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public b09(Context context, stb stbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = stbVar;
        setOrientation(1);
        we6 we6Var = new we6();
        this.b = we6Var;
        int i = wtb.G6;
        int v0 = wtb.v0(i, stbVar);
        we6Var.g(wtb.p1(0.05f, v0), wtb.p1(0.15f, v0), wtb.p1(0.1f, v0), wtb.p1(0.3f, v0));
        we6Var.j(4.0f);
        we6Var.x.setStrokeWidth(pl.M(1.0f));
        imageReceiver.q0(pl.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(qf6.a0 ? 5 : 3);
        uub.X(textView, i, stbVar);
        textView.setTextSize(1, 16.0f);
        boolean z = qf6.a0;
        addView(textView, sye.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(qf6.a0 ? 5 : 3);
        op8.x(textView2, wtb.z6, stbVar, null, 2131752662);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = qf6.a0;
        addView(textView2, sye.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(er5.p(b4d.b(tL_businessLocation.geo_point, pl.M(44.0f), pl.M(44.0f), 15, Math.min(2, (int) Math.ceil(pl.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = qf6.a0 ? pl.M(16.0f) : getWidth() - pl.M(60.0f);
        float M2 = pl.M(8.0f);
        float M3 = pl.M(44.0f);
        float M4 = pl.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = wtb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = wtb.j0;
            }
            canvas.drawRect(pl.M(qf6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - pl.M(qf6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // ptb
    public final void updateColors() {
        we6 we6Var = this.b;
        if (we6Var != null) {
            try {
                int v0 = wtb.v0(wtb.G6, this.a);
                we6Var.g(wtb.p1(0.05f, v0), wtb.p1(0.15f, v0), wtb.p1(0.1f, v0), wtb.p1(0.3f, v0));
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

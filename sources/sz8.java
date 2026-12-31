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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sz8 extends LinearLayout implements tue {
    public final wue a;
    public final ge6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public sz8(Context context, wue wueVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = wueVar;
        setOrientation(1);
        ge6 ge6Var = new ge6();
        this.b = ge6Var;
        int i = ave.A6;
        int u0 = ave.u0(i, wueVar);
        ge6Var.g(ave.q1(0.05f, u0), ave.q1(0.15f, u0), ave.q1(0.1f, u0), ave.q1(0.3f, u0));
        ge6Var.j(4.0f);
        ge6Var.x.setStrokeWidth(pm.M(1.0f));
        imageReceiver.o0(pm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(rf6.a0 ? 5 : 3);
        bwe.X(textView, i, wueVar);
        textView.setTextSize(1, 16.0f);
        boolean z = rf6.a0;
        addView(textView, g2i.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(rf6.a0 ? 5 : 3);
        qp8.y(textView2, ave.t6, wueVar, null, 2131752632);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = rf6.a0;
        addView(textView2, g2i.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(onb onbVar, boolean z) {
        if (onbVar != null) {
            this.d.setText(onbVar.address);
            lyb lybVar = onbVar.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (lybVar != null) {
                imageReceiver.a0(tq5.p(o6g.b(onbVar.geo_point, pm.M(44.0f), pm.M(44.0f), 15, Math.min(2, (int) Math.ceil(pm.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = rf6.a0 ? pm.M(16.0f) : getWidth() - pm.M(60.0f);
        float M2 = pm.M(8.0f);
        float M3 = pm.M(44.0f);
        float M4 = pm.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g0(M, M2, M3, M4);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = ave.V0(this.a);
            if (V0 == null) {
                V0 = ave.h0;
            }
            canvas.drawRect(pm.M(rf6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - pm.M(rf6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // tue
    public final void updateColors() {
        ge6 ge6Var = this.b;
        if (ge6Var != null) {
            try {
                int u0 = ave.u0(ave.A6, this.a);
                ge6Var.g(ave.q1(0.05f, u0), ave.q1(0.15f, u0), ave.q1(0.1f, u0), ave.q1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}

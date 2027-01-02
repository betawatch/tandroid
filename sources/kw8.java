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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kw8 extends LinearLayout implements xue {
    public final ave a;
    public final ec6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public kw8(Context context, ave aveVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = aveVar;
        setOrientation(1);
        ec6 ec6Var = new ec6();
        this.b = ec6Var;
        int i = eve.A6;
        int u0 = eve.u0(i, aveVar);
        ec6Var.g(eve.q1(0.05f, u0), eve.q1(0.15f, u0), eve.q1(0.1f, u0), eve.q1(0.3f, u0));
        ec6Var.j(4.0f);
        ec6Var.x.setStrokeWidth(pm.M(1.0f));
        imageReceiver.o0(pm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(md6.a0 ? 5 : 3);
        fwe.X(textView, i, aveVar);
        textView.setTextSize(1, 16.0f);
        boolean z = md6.a0;
        addView(textView, f2i.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(md6.a0 ? 5 : 3);
        qm8.y(textView2, eve.t6, aveVar, null, 2131752632);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = md6.a0;
        addView(textView2, f2i.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(fib fibVar, boolean z) {
        if (fibVar != null) {
            this.d.setText(fibVar.address);
            dwb dwbVar = fibVar.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (dwbVar != null) {
                imageReceiver.a0(vo5.p(k6g.b(fibVar.geo_point, pm.M(44.0f), pm.M(44.0f), 15, Math.min(2, (int) Math.ceil(pm.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = md6.a0 ? pm.M(16.0f) : getWidth() - pm.M(60.0f);
        float M2 = pm.M(8.0f);
        float M3 = pm.M(44.0f);
        float M4 = pm.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g0(M, M2, M3, M4);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = eve.V0(this.a);
            if (V0 == null) {
                V0 = eve.h0;
            }
            canvas.drawRect(pm.M(md6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - pm.M(md6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // xue
    public final void updateColors() {
        ec6 ec6Var = this.b;
        if (ec6Var != null) {
            try {
                int u0 = eve.u0(eve.A6, this.a);
                ec6Var.g(eve.q1(0.05f, u0), eve.q1(0.15f, u0), eve.q1(0.1f, u0), eve.q1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}

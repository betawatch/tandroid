// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class im4 extends ViewGroup {
    public final /* synthetic */ jm4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im4(jm4 jm4Var, Activity activity) {
        super(activity);
        this.a = jm4Var;
    }

    public final int a() {
        if (this.a.d) {
            return pm.M(3.0f);
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jm4 jm4Var = this.a;
        if (jm4Var.e && eve.e3 != null) {
            ko9 g0 = jm4Var.b.g0();
            if (g0 != null) {
                int a = a();
                eve.e3.setAlpha(jq7.d4);
                float f = a;
                eve.e3.a(canvas, g0.d(f, f, jm4Var.B - (a << 1), pm.M(2.0f)));
            }
        } else if (jm4Var.d && eve.e3 != null) {
            int a2 = a();
            eve.e3.setAlpha(jq7.d4);
            eve.e3.setBounds(a2 - pm.M(2.0f), a2 - pm.M(1.0f), pm.M(2.0f) + (jm4Var.B - a2), pm.M(2.0f) + (jm4Var.C - a2));
            eve.e3.draw(canvas);
            Paint paint = eve.Q1;
            if (paint != null) {
                paint.setColor(eve.v0(null, eve.la, false));
                canvas.drawCircle(jm4Var.B / 2.0f, jm4Var.C / 2.0f, ((r2 - (a2 << 1)) / 2.0f) - pm.M(0.5f), eve.Q1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.a.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(r0.B / r0.l.getWidth(), r0.C / r0.l.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int a = a();
        jm4 jm4Var = this.a;
        jm4Var.l.layout(a, a, jm4Var.B - a, jm4Var.C - a);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int a = a();
        jm4 jm4Var = this.a;
        int i3 = a << 1;
        jm4Var.l.measure(View.MeasureSpec.makeMeasureSpec(jm4Var.B - i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(jm4Var.C - i3, TLObject.FLAG_30));
    }
}

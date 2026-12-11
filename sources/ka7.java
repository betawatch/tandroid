// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ka7 extends FrameLayout implements bwb {
    public final ewb a;
    public final ho b;
    public final ho c;

    public ka7(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        ho hoVar = new ho(true, true, true);
        this.b = hoVar;
        r63 r63Var = r63.h;
        hoVar.n(0.3f, 430L, r63Var);
        hoVar.x(am.o());
        hoVar.u(jwb.w0(jwb.A8, ewbVar));
        hoVar.w(am.M(18.0f));
        hoVar.q(!jh6.a0);
        hoVar.setCallback(this);
        Point point = am.q;
        hoVar.N = point.x;
        ho hoVar2 = new ho(true, true, true);
        this.c = hoVar2;
        hoVar2.n(0.3f, 430L, r63Var);
        hoVar2.u(jwb.w0(jwb.B8, ewbVar));
        hoVar2.w(am.M(14.0f));
        hoVar2.q(!jh6.a0);
        hoVar2.setCallback(this);
        hoVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        this.c.t(charSequence, z && !jh6.a0, true);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.B8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.t(charSequence, z && !jh6.a0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = am.M(29.0f);
        int M2 = am.M(18.83f);
        ho hoVar = this.c;
        float X1 = am.X1(hoVar.i(), M, M2);
        int paddingLeft = getPaddingLeft();
        int i = (int) X1;
        int M3 = i - am.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = am.M(32.0f) + i;
        ho hoVar2 = this.b;
        hoVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        hoVar2.draw(canvas);
        hoVar.setBounds(getPaddingLeft(), r0 - am.M(32.0f), getMeasuredWidth() - getPaddingRight(), am.M(32.0f) + r0);
        hoVar.draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(56.0f), TLObject.FLAG_30));
        setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            ho hoVar = this.b;
            ewb ewbVar = this.a;
            if (hoVar != null) {
                hoVar.u(jwb.w0(jwb.A8, ewbVar));
            }
            ho hoVar2 = this.c;
            if (hoVar2 != null) {
                hoVar2.u(jwb.w0(jwb.B8, ewbVar));
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }
}

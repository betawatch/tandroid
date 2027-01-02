// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t57 extends FrameLayout implements xue {
    public final ave a;
    public final wo b;
    public final wo c;

    public t57(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        wo woVar = new wo(true, true, true);
        this.b = woVar;
        q33 q33Var = q33.h;
        woVar.n(0.3f, 430L, q33Var);
        woVar.x(pm.o());
        woVar.u(eve.u0(eve.u8, aveVar));
        woVar.w(pm.M(18.0f));
        woVar.q(!md6.a0);
        woVar.setCallback(this);
        Point point = pm.q;
        woVar.N = point.x;
        wo woVar2 = new wo(true, true, true);
        this.c = woVar2;
        woVar2.n(0.3f, 430L, q33Var);
        woVar2.u(eve.u0(eve.v8, aveVar));
        woVar2.w(pm.M(14.0f));
        woVar2.q(!md6.a0);
        woVar2.setCallback(this);
        woVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        this.c.t(charSequence, z && !md6.a0, true);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.t(charSequence, z && !md6.a0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = pm.M(29.0f);
        int M2 = pm.M(18.83f);
        wo woVar = this.c;
        float Y1 = pm.Y1(woVar.i(), M, M2);
        int paddingLeft = getPaddingLeft();
        int i = (int) Y1;
        int M3 = i - pm.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = pm.M(32.0f) + i;
        wo woVar2 = this.b;
        woVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        woVar2.draw(canvas);
        woVar.setBounds(getPaddingLeft(), r0 - pm.M(32.0f), getMeasuredWidth() - getPaddingRight(), pm.M(32.0f) + r0);
        woVar.draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
        setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
    }

    @Override // xue
    public final void updateColors() {
        try {
            wo woVar = this.b;
            ave aveVar = this.a;
            if (woVar != null) {
                woVar.u(eve.u0(eve.u8, aveVar));
            }
            wo woVar2 = this.c;
            if (woVar2 != null) {
                woVar2.u(eve.u0(eve.v8, aveVar));
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }
}

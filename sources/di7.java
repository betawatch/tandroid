// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class di7 extends FrameLayout implements hrd {
    public final krd a;
    public final hp b;
    public final hp c;

    public di7(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        hp hpVar = new hp(true, true, true);
        this.b = hpVar;
        d93 d93Var = d93.h;
        hpVar.n(0.3f, 430L, d93Var);
        hpVar.x(an.o());
        hpVar.u(ord.u0(ord.u8, krdVar));
        hpVar.w(an.M(18.0f));
        hpVar.q(!qo6.a0);
        hpVar.setCallback(this);
        Point point = an.q;
        hpVar.N = point.x;
        hp hpVar2 = new hp(true, true, true);
        this.c = hpVar2;
        hpVar2.n(0.3f, 430L, d93Var);
        hpVar2.u(ord.u0(ord.v8, krdVar));
        hpVar2.w(an.M(14.0f));
        hpVar2.q(!qo6.a0);
        hpVar2.setCallback(this);
        hpVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        this.c.t(charSequence, z && !qo6.a0, true);
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.t(charSequence, z && !qo6.a0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = an.M(29.0f);
        int M2 = an.M(18.83f);
        hp hpVar = this.c;
        float Y1 = an.Y1(hpVar.i(), M, M2);
        int paddingLeft = getPaddingLeft();
        int i = (int) Y1;
        int M3 = i - an.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = an.M(32.0f) + i;
        hp hpVar2 = this.b;
        hpVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        hpVar2.draw(canvas);
        hpVar.setBounds(getPaddingLeft(), r0 - an.M(32.0f), getMeasuredWidth() - getPaddingRight(), an.M(32.0f) + r0);
        hpVar.draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
        setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
    }

    @Override // hrd
    public final void updateColors() {
        try {
            hp hpVar = this.b;
            krd krdVar = this.a;
            if (hpVar != null) {
                hpVar.u(ord.u0(ord.u8, krdVar));
            }
            hp hpVar2 = this.c;
            if (hpVar2 != null) {
                hpVar2.u(ord.u0(ord.v8, krdVar));
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }
}

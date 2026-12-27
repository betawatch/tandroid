// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ph7 extends FrameLayout implements ypd {
    public final bqd a;
    public final hp b;
    public final hp c;

    public ph7(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
        hp hpVar = new hp(true, true, true);
        this.b = hpVar;
        c93 c93Var = c93.h;
        hpVar.n(0.3f, 430L, c93Var);
        hpVar.x(an.o());
        hpVar.u(fqd.u0(fqd.u8, bqdVar));
        hpVar.w(an.M(18.0f));
        hpVar.q(!oo6.a0);
        hpVar.setCallback(this);
        Point point = an.q;
        hpVar.N = point.x;
        hp hpVar2 = new hp(true, true, true);
        this.c = hpVar2;
        hpVar2.n(0.3f, 430L, c93Var);
        hpVar2.u(fqd.u0(fqd.v8, bqdVar));
        hpVar2.w(an.M(14.0f));
        hpVar2.q(!oo6.a0);
        hpVar2.setCallback(this);
        hpVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        this.c.t(charSequence, z && !oo6.a0, true);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.t(charSequence, z && !oo6.a0, true);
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

    @Override // ypd
    public final void updateColors() {
        try {
            hp hpVar = this.b;
            bqd bqdVar = this.a;
            if (hpVar != null) {
                hpVar.u(fqd.u0(fqd.u8, bqdVar));
            }
            hp hpVar2 = this.c;
            if (hpVar2 != null) {
                hpVar2.u(fqd.u0(fqd.v8, bqdVar));
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }
}

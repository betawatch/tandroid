// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class db7 extends FrameLayout implements tie {
    public final wie a;
    public final uo b;
    public final uo c;

    public db7(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        uo uoVar = new uo(true, true, true);
        this.b = uoVar;
        h63 h63Var = h63.h;
        uoVar.n(0.3f, 430L, h63Var);
        uoVar.x(nm.o());
        uoVar.u(aje.u0(aje.u8, wieVar));
        uoVar.w(nm.M(18.0f));
        uoVar.q(!ki6.a0);
        uoVar.setCallback(this);
        Point point = nm.q;
        uoVar.N = point.x;
        uo uoVar2 = new uo(true, true, true);
        this.c = uoVar2;
        uoVar2.n(0.3f, 430L, h63Var);
        uoVar2.u(aje.u0(aje.v8, wieVar));
        uoVar2.w(nm.M(14.0f));
        uoVar2.q(!ki6.a0);
        uoVar2.setCallback(this);
        uoVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        this.c.t(charSequence, z && !ki6.a0, true);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.t(charSequence, z && !ki6.a0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = nm.M(29.0f);
        int M2 = nm.M(18.83f);
        uo uoVar = this.c;
        float Y1 = nm.Y1(uoVar.i(), M, M2);
        int paddingLeft = getPaddingLeft();
        int i = (int) Y1;
        int M3 = i - nm.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = nm.M(32.0f) + i;
        uo uoVar2 = this.b;
        uoVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        uoVar2.draw(canvas);
        uoVar.setBounds(getPaddingLeft(), r0 - nm.M(32.0f), getMeasuredWidth() - getPaddingRight(), nm.M(32.0f) + r0);
        uoVar.draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), TLObject.FLAG_30));
        setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
    }

    @Override // tie
    public final void updateColors() {
        try {
            uo uoVar = this.b;
            wie wieVar = this.a;
            if (uoVar != null) {
                uoVar.u(aje.u0(aje.u8, wieVar));
            }
            uo uoVar2 = this.c;
            if (uoVar2 != null) {
                uoVar2.u(aje.u0(aje.v8, wieVar));
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }
}

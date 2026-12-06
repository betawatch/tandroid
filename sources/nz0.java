// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nz0 extends a {
    public final /* synthetic */ kua I1;
    public final /* synthetic */ rz0 J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz0(rz0 rz0Var, Context context, kua kuaVar) {
        super(context, null);
        this.J1 = rz0Var;
        this.I1 = kuaVar;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        rz0 rz0Var = this.J1;
        if (rz0Var.B1 && rz0Var.C1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.I1.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        super.setTag(obj);
        this.J1.Q0();
    }
}

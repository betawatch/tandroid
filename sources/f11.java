// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f11 extends a {
    public final /* synthetic */ j5b L1;
    public final /* synthetic */ j11 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f11(j11 j11Var, Context context, j5b j5bVar) {
        super(context, null);
        this.M1 = j11Var;
        this.L1 = j5bVar;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        j11 j11Var = this.M1;
        if (j11Var.E1 && j11Var.F1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.L1.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        super.setTag(obj);
        this.M1.R0();
    }
}

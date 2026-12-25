// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class to3 extends cn3 {
    public final /* synthetic */ eq3 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to3(eq3 eq3Var, Context context, eq3 eq3Var2, int i, int i2) {
        super(context, eq3Var2, i, i2);
        this.S0 = eq3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.S0).actionBar;
        return !aVar.E() && super.dispatchTouchEvent(motionEvent);
    }
}

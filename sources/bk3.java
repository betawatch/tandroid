// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bk3 extends ji3 {
    public final /* synthetic */ jl3 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk3(jl3 jl3Var, Context context, jl3 jl3Var2, int i, int i2) {
        super(context, jl3Var2, i, i2);
        this.S0 = jl3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.S0).actionBar;
        return !aVar.D() && super.dispatchTouchEvent(motionEvent);
    }
}

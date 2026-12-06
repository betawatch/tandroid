// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mk3 extends ti3 {
    public final /* synthetic */ xl3 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk3(xl3 xl3Var, Context context, xl3 xl3Var2, int i, int i2) {
        super(context, xl3Var2, i, i2);
        this.P0 = xl3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        return !aVar.C() && super.dispatchTouchEvent(motionEvent);
    }
}

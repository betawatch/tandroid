// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c15 extends LinearLayout implements oxb {
    public final /* synthetic */ int a;
    public final /* synthetic */ g15 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c15(g15 g15Var, Context context, int i) {
        super(context);
        this.b = g15Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || nye.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // oxb
    public final void updateColors() {
        this.b.a();
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

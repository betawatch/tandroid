// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e15 extends LinearLayout implements vxb {
    public final /* synthetic */ int a;
    public final /* synthetic */ i15 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e15(i15 i15Var, Context context, int i) {
        super(context);
        this.b = i15Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || xye.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // vxb
    public final void updateColors() {
        this.b.a();
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m05 extends LinearLayout implements fwb {
    public final /* synthetic */ int a;
    public final /* synthetic */ q05 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m05(q05 q05Var, Context context, int i) {
        super(context);
        this.b = q05Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || xwe.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // fwb
    public final void updateColors() {
        this.b.a();
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}

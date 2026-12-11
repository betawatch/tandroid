// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m05 extends LinearLayout implements bwb {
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
        if (motionEvent.getActionMasked() != 0 || pwe.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // bwb
    public final void updateColors() {
        this.b.a();
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}

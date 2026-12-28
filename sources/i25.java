// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i25 extends LinearLayout implements tie {
    public final /* synthetic */ int a;
    public final /* synthetic */ m25 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i25(m25 m25Var, Context context, int i) {
        super(context);
        this.b = m25Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || omh.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // tie
    public final void updateColors() {
        this.b.a();
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}

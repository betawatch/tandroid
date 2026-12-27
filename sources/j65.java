// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j65 extends LinearLayout implements hrd {
    public final /* synthetic */ int a;
    public final /* synthetic */ n65 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j65(n65 n65Var, Context context, int i) {
        super(context);
        this.b = n65Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || tvg.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // hrd
    public final void updateColors() {
        this.b.a();
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}

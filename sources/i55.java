// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class i55 extends LinearLayout implements c6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ m55 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i55(m55 m55Var, Context context, int i) {
        super(context);
        this.b = m55Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || x9f.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // c6c
    public final void updateColors() {
        this.b.a();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

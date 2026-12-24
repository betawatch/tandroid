// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p65 extends LinearLayout implements e8c {
    public final /* synthetic */ int a;
    public final /* synthetic */ t65 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p65(t65 t65Var, Context context, int i) {
        super(context);
        this.b = t65Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || kcf.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // e8c
    public final void updateColors() {
        this.b.a();
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}

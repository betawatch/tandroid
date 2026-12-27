// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i65 extends LinearLayout implements ypd {
    public final /* synthetic */ int a;
    public final /* synthetic */ m65 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i65(m65 m65Var, Context context, int i) {
        super(context);
        this.b = m65Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || fug.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // ypd
    public final void updateColors() {
        this.b.a();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}

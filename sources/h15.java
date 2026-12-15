// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h15 extends LinearLayout implements zxb {
    public final /* synthetic */ int a;
    public final /* synthetic */ l15 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h15(l15 l15Var, Context context, int i) {
        super(context);
        this.b = l15Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || bze.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // zxb
    public final void updateColors() {
        this.b.a();
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

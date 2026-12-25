// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m65 extends LinearLayout implements w6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ q65 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m65(q65 q65Var, Context context, int i) {
        super(context);
        this.b = q65Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || ebf.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // w6c
    public final void updateColors() {
        this.b.a();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

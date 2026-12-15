// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f15 extends LinearLayout implements xxb {
    public final /* synthetic */ int a;
    public final /* synthetic */ j15 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f15(j15 j15Var, Context context, int i) {
        super(context);
        this.b = j15Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || zye.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // xxb
    public final void updateColors() {
        this.b.a();
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

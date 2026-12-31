// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tz4 extends LinearLayout implements tue {
    public final /* synthetic */ int a;
    public final /* synthetic */ xz4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz4(xz4 xz4Var, Context context, int i) {
        super(context);
        this.b = xz4Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || pyh.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // tue
    public final void updateColors() {
        this.b.a();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}

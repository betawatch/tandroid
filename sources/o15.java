// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class o15 extends LinearLayout implements h0c {
    public final /* synthetic */ int a;
    public final /* synthetic */ s15 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o15(s15 s15Var, Context context, int i) {
        super(context);
        this.b = s15Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || d2f.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // h0c
    public final void updateColors() {
        this.b.a();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}

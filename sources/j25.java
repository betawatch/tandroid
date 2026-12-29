// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j25 extends LinearLayout implements rle {
    public final /* synthetic */ int a;
    public final /* synthetic */ n25 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j25(n25 n25Var, Context context, int i) {
        super(context);
        this.b = n25Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || bqh.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // rle
    public final void updateColors() {
        this.b.a();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}

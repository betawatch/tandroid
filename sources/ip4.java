// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ip4 extends ImageButton {
    public final /* synthetic */ np4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip4(np4 np4Var, Context context) {
        super(context);
        this.a = np4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

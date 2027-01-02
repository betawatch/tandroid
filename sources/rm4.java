// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rm4 extends ImageButton {
    public final /* synthetic */ wm4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rm4(wm4 wm4Var, Context context) {
        super(context);
        this.a = wm4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

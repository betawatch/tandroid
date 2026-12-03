// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class aza extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aza(q0b q0bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = q0bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                if (q0bVar.S2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (q0bVar.S2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (q0bVar.S2.c(2)) {
                    break;
                }
                break;
            default:
                if (q0bVar.S2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

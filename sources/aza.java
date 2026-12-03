// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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

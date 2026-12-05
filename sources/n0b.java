// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n0b extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0b(d2b d2bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = d2bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                if (d2bVar.S2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (d2bVar.S2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (d2bVar.S2.c(2)) {
                    break;
                }
                break;
            default:
                if (d2bVar.S2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

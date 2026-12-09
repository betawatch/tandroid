// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r1b extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r1b(h3b h3bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = h3bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                if (h3bVar.T2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (h3bVar.T2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (h3bVar.T2.c(2)) {
                    break;
                }
                break;
            default:
                if (h3bVar.T2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

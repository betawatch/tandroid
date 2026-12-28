// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class l1b extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l1b(c3b c3bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = c3bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                if (c3bVar.c3.c(0)) {
                    break;
                }
                break;
            case 1:
                if (c3bVar.c3.c(1)) {
                    break;
                }
                break;
            case 2:
                if (c3bVar.c3.c(2)) {
                    break;
                }
                break;
            default:
                if (c3bVar.c3.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

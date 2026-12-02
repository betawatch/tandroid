// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hya extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hya(xza xzaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = xzaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                if (xzaVar.S2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (xzaVar.S2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (xzaVar.S2.c(2)) {
                    break;
                }
                break;
            default:
                if (xzaVar.S2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

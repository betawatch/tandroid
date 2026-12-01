// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gya extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gya(wza wzaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wzaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                if (wzaVar.S2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (wzaVar.S2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (wzaVar.S2.c(2)) {
                    break;
                }
                break;
            default:
                if (wzaVar.S2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

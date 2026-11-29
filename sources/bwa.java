// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bwa extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bwa(sxa sxaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = sxaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                if (sxaVar.W2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (sxaVar.W2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (sxaVar.W2.c(2)) {
                    break;
                }
                break;
            default:
                if (sxaVar.W2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

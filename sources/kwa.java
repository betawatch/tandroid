// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kwa extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kwa(zxa zxaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zxaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                if (zxaVar.c3.c(0)) {
                    break;
                }
                break;
            case 1:
                if (zxaVar.c3.c(1)) {
                    break;
                }
                break;
            case 2:
                if (zxaVar.c3.c(2)) {
                    break;
                }
                break;
            default:
                if (zxaVar.c3.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

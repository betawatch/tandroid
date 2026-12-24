// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class tcb extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tcb(meb mebVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = mebVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                if (mebVar.c3.c(0)) {
                    break;
                }
                break;
            case 1:
                if (mebVar.c3.c(1)) {
                    break;
                }
                break;
            case 2:
                if (mebVar.c3.c(2)) {
                    break;
                }
                break;
            default:
                if (mebVar.c3.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oo3 extends ky4 {
    public final /* synthetic */ byte O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oo3(Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.O = b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.O) {
            case 0:
                if (motionEvent.getAction() != 0 || getAlpha() >= 0.25f) {
                    break;
                }
                break;
            default:
                if (motionEvent.getAction() != 0 || getAlpha() >= 0.25f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

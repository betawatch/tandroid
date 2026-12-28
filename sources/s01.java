// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class s01 extends a7a {
    public final /* synthetic */ byte q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s01(Context context, wke wkeVar) {
        super(wkeVar, context, false);
        this.q0 = (byte) 3;
    }

    @Override // a7a, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.q0) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 1:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 2:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                break;
        }
        return d(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s01(Context context, boolean z, wie wieVar, byte b) {
        super(wieVar, context, z);
        this.q0 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s01(Context context) {
        super(context);
        this.q0 = (byte) 1;
    }
}

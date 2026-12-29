// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t01 extends w8a {
    public final /* synthetic */ byte q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t01(Context context, vne vneVar) {
        super(vneVar, context, false);
        this.q0 = (byte) 3;
    }

    @Override // w8a, android.view.View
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
    public /* synthetic */ t01(Context context, boolean z, ule uleVar, byte b) {
        super(uleVar, context, z);
        this.q0 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t01(Context context) {
        super(context);
        this.q0 = (byte) 1;
    }
}

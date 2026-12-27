// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class mcb extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mcb(geb gebVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = gebVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                if (gebVar.c3.c(0)) {
                    break;
                }
                break;
            case 1:
                if (gebVar.c3.c(1)) {
                    break;
                }
                break;
            case 2:
                if (gebVar.c3.c(2)) {
                    break;
                }
                break;
            default:
                if (gebVar.c3.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

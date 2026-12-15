// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class a3b extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a3b(s4b s4bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = s4bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                if (s4bVar.W2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (s4bVar.W2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (s4bVar.W2.c(2)) {
                    break;
                }
                break;
            default:
                if (s4bVar.W2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

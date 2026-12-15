// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d3b extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d3b(v4b v4bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = v4bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                if (v4bVar.W2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (v4bVar.W2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (v4bVar.W2.c(2)) {
                    break;
                }
                break;
            default:
                if (v4bVar.W2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

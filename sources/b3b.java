// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class b3b extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b3b(t4b t4bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = t4bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                if (t4bVar.W2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (t4bVar.W2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (t4bVar.W2.c(2)) {
                    break;
                }
                break;
            default:
                if (t4bVar.W2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

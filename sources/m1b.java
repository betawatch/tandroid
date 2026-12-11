// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m1b extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m1b(d3b d3bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = d3bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                if (d3bVar.W2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (d3bVar.W2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (d3bVar.W2.c(2)) {
                    break;
                }
                break;
            default:
                if (d3bVar.W2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

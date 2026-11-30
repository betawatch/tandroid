// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uva extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uva(kxa kxaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = kxaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                if (kxaVar.W2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (kxaVar.W2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (kxaVar.W2.c(2)) {
                    break;
                }
                break;
            default:
                if (kxaVar.W2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

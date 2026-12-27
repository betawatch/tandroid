// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nbb extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nbb(hdb hdbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = hdbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                if (hdbVar.c3.c(0)) {
                    break;
                }
                break;
            case 1:
                if (hdbVar.c3.c(1)) {
                    break;
                }
                break;
            case 2:
                if (hdbVar.c3.c(2)) {
                    break;
                }
                break;
            default:
                if (hdbVar.c3.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

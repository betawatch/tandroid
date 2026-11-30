// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cxa extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cxa(sya syaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = syaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                if (syaVar.W2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (syaVar.W2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (syaVar.W2.c(2)) {
                    break;
                }
                break;
            default:
                if (syaVar.W2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

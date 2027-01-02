// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nra extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nra(bta btaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = btaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        bta btaVar = this.b;
        switch (b) {
            case 0:
                if (btaVar.c3.c(0)) {
                    break;
                }
                break;
            case 1:
                if (btaVar.c3.c(1)) {
                    break;
                }
                break;
            case 2:
                if (btaVar.c3.c(2)) {
                    break;
                }
                break;
            default:
                if (btaVar.c3.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

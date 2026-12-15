// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class aha extends FrameLayout {
    public final /* synthetic */ dha a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aha(dha dhaVar, Context context) {
        super(context);
        this.a = dhaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dha dhaVar = this.a;
        View contentView = dhaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + dhaVar.F;
        iArr[1] = iArr[1] + dhaVar.G;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (bm.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!dhaVar.B && !dhaVar.E) {
            dhaVar.E = true;
            dhaVar.l(new pza[0]);
        }
        return true;
    }
}

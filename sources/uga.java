// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uga extends FrameLayout {
    public final /* synthetic */ xga a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uga(xga xgaVar, Context context) {
        super(context);
        this.a = xgaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xga xgaVar = this.a;
        View contentView = xgaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + xgaVar.F;
        iArr[1] = iArr[1] + xgaVar.G;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (bm.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!xgaVar.B && !xgaVar.E) {
            xgaVar.E = true;
            xgaVar.l(new jza[0]);
        }
        return true;
    }
}

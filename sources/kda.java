// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class kda extends FrameLayout {
    public final /* synthetic */ nda a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kda(nda ndaVar, Context context) {
        super(context);
        this.a = ndaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nda ndaVar = this.a;
        View contentView = ndaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + ndaVar.E;
        iArr[1] = iArr[1] + ndaVar.F;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (pl.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!ndaVar.A && !ndaVar.D) {
            ndaVar.D = true;
            ndaVar.l(new nva[0]);
        }
        return true;
    }
}

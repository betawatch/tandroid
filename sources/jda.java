// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jda extends FrameLayout {
    public final /* synthetic */ mda a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jda(mda mdaVar, Context context) {
        super(context);
        this.a = mdaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mda mdaVar = this.a;
        View contentView = mdaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + mdaVar.E;
        iArr[1] = iArr[1] + mdaVar.F;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (ol.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!mdaVar.A && !mdaVar.D) {
            mdaVar.D = true;
            mdaVar.l(new mva[0]);
        }
        return true;
    }
}

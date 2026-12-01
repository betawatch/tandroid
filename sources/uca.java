// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uca extends FrameLayout {
    public final /* synthetic */ xca a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uca(xca xcaVar, Context context) {
        super(context);
        this.a = xcaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xca xcaVar = this.a;
        View contentView = xcaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + xcaVar.E;
        iArr[1] = iArr[1] + xcaVar.F;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (gl.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!xcaVar.A && !xcaVar.D) {
            xcaVar.D = true;
            xcaVar.l(new tua[0]);
        }
        return true;
    }
}

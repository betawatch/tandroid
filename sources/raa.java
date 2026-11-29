// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class raa extends FrameLayout {
    public final /* synthetic */ uaa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public raa(uaa uaaVar, Context context) {
        super(context);
        this.a = uaaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        uaa uaaVar = this.a;
        View contentView = uaaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + uaaVar.E;
        iArr[1] = iArr[1] + uaaVar.F;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (hm.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!uaaVar.A && !uaaVar.D) {
            uaaVar.D = true;
            uaaVar.l(new qsa[0]);
        }
        return true;
    }
}

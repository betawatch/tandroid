// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class laa extends FrameLayout {
    public final /* synthetic */ oaa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public laa(oaa oaaVar, Context context) {
        super(context);
        this.a = oaaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        oaa oaaVar = this.a;
        View contentView = oaaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + oaaVar.E;
        iArr[1] = iArr[1] + oaaVar.F;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (gl.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!oaaVar.A && !oaaVar.D) {
            oaaVar.D = true;
            oaaVar.l(new hsa[0]);
        }
        return true;
    }
}

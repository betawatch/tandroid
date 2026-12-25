// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lpa extends FrameLayout {
    public final /* synthetic */ opa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lpa(opa opaVar, Context context) {
        super(context);
        this.a = opaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        opa opaVar = this.a;
        View contentView = opaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + opaVar.F;
        iArr[1] = iArr[1] + opaVar.G;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (cn.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!opaVar.B && !opaVar.E) {
            opaVar.E = true;
            opaVar.l(new h8b[0]);
        }
        return true;
    }
}

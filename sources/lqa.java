// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lqa extends FrameLayout {
    public final /* synthetic */ oqa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lqa(oqa oqaVar, Context context) {
        super(context);
        this.a = oqaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        oqa oqaVar = this.a;
        View contentView = oqaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + oqaVar.F;
        iArr[1] = iArr[1] + oqaVar.G;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (cn.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!oqaVar.B && !oqaVar.E) {
            oqaVar.E = true;
            oqaVar.l(new g9b[0]);
        }
        return true;
    }
}

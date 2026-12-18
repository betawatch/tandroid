// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uoa extends FrameLayout {
    public final /* synthetic */ xoa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uoa(xoa xoaVar, Context context) {
        super(context);
        this.a = xoaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xoa xoaVar = this.a;
        View contentView = xoaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + xoaVar.F;
        iArr[1] = iArr[1] + xoaVar.G;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (cm.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!xoaVar.B && !xoaVar.E) {
            xoaVar.E = true;
            xoaVar.l(new j7b[0]);
        }
        return true;
    }
}

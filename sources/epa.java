// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class epa extends FrameLayout {
    public final /* synthetic */ hpa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public epa(hpa hpaVar, Context context) {
        super(context);
        this.a = hpaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        hpa hpaVar = this.a;
        View contentView = hpaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + hpaVar.F;
        iArr[1] = iArr[1] + hpaVar.G;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (an.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!hpaVar.B && !hpaVar.E) {
            hpaVar.E = true;
            hpaVar.l(new a8b[0]);
        }
        return true;
    }
}

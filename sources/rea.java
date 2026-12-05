// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rea extends FrameLayout {
    public final /* synthetic */ uea a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rea(uea ueaVar, Context context) {
        super(context);
        this.a = ueaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        uea ueaVar = this.a;
        View contentView = ueaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + ueaVar.F;
        iArr[1] = iArr[1] + ueaVar.G;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (pl.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!ueaVar.B && !ueaVar.E) {
            ueaVar.E = true;
            ueaVar.l(new axa[0]);
        }
        return true;
    }
}

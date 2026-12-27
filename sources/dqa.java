// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dqa extends FrameLayout {
    public final /* synthetic */ gqa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqa(gqa gqaVar, Context context) {
        super(context);
        this.a = gqaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gqa gqaVar = this.a;
        View contentView = gqaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + gqaVar.F;
        iArr[1] = iArr[1] + gqaVar.G;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (an.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!gqaVar.B && !gqaVar.E) {
            gqaVar.E = true;
            gqaVar.l(new z8b[0]);
        }
        return true;
    }
}

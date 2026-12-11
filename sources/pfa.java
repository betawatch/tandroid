// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pfa extends FrameLayout {
    public final /* synthetic */ sfa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pfa(sfa sfaVar, Context context) {
        super(context);
        this.a = sfaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sfa sfaVar = this.a;
        View contentView = sfaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + sfaVar.F;
        iArr[1] = iArr[1] + sfaVar.G;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (am.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!sfaVar.B && !sfaVar.E) {
            sfaVar.E = true;
            sfaVar.l(new zxa[0]);
        }
        return true;
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cfa extends FrameLayout {
    public final /* synthetic */ ffa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfa(ffa ffaVar, Context context) {
        super(context);
        this.a = ffaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ffa ffaVar = this.a;
        View contentView = ffaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + ffaVar.F;
        iArr[1] = iArr[1] + ffaVar.G;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (ul.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!ffaVar.B && !ffaVar.E) {
            ffaVar.E = true;
            ffaVar.l(new jxa[0]);
        }
        return true;
    }
}

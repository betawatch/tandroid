// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class atf extends ep3 {
    public final /* synthetic */ btf P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atf(btf btfVar, Context context) {
        super(context);
        this.P = btfVar;
    }

    @Override // ep3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.P.y && super.onTouchEvent(motionEvent);
    }
}

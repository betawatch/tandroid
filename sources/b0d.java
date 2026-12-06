// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class b0d extends co3 {
    public final /* synthetic */ c0d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0d(c0d c0dVar, Context context) {
        super(context);
        this.M = c0dVar;
    }

    @Override // co3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}

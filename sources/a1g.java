// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a1g extends on3 {
    public final /* synthetic */ b1g P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1g(b1g b1gVar, Context context) {
        super(context);
        this.P = b1gVar;
    }

    @Override // on3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.P.y && super.onTouchEvent(motionEvent);
    }
}

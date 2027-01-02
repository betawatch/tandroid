// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v00 extends b05 {
    public final /* synthetic */ byte B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v00(Context context, int i, ave aveVar, byte b) {
        super(i, aveVar, context);
        this.B0 = b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.B0;
        return false;
    }
}

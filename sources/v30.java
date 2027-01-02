// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v30 extends ly9 {
    public final /* synthetic */ d40 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v30(d40 d40Var, Activity activity, ave aveVar) {
        super(aveVar, activity, false);
        this.q0 = d40Var;
    }

    @Override // ly9
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

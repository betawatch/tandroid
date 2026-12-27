// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfa b;

    public /* synthetic */ oc5(qfa qfaVar, byte b) {
        this.a = b;
        this.b = qfaVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                return qfaVar.c(motionEvent);
            default:
                return qfaVar.d(motionEvent);
        }
    }
}

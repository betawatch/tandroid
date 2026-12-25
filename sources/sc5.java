// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfa b;

    public /* synthetic */ sc5(xfa xfaVar, byte b) {
        this.a = b;
        this.b = xfaVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        xfa xfaVar = this.b;
        switch (b) {
            case 0:
                return xfaVar.c(motionEvent);
            default:
                return xfaVar.d(motionEvent);
        }
    }
}

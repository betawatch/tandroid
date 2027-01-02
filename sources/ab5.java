// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ab5 implements fq7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ l5 c;

    public ab5(long j, LaunchActivity launchActivity, l5 l5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = l5Var;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jc2 jc2Var;
        lwb lwbVar;
        if (VoIPService.getSharedInstance() != null) {
            jq7.e().n(this, jq7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (jc2Var = sharedInstance.groupCall) == null || (lwbVar = jc2Var.b) == null || lwbVar.id != this.a || this.b.isFinishing()) {
                return;
            }
            vb5.O0(this.b, this.c, null, null, false, null);
        }
    }
}

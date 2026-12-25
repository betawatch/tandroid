// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i8a extends FrameLayout {
    public final f8d a;
    public boolean b;
    public boolean c;
    public final long d;
    public final vj7 e;
    public final /* synthetic */ j8a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8a(j8a j8aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = j8aVar;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new vj7(this, (byte) 24);
        setBackgroundColor(-16777216);
        nc1 nc1Var = new nc1(launchActivity);
        addView(nc1Var, eff.c(-1.0f, -1));
        f8d f8dVar = new f8d(launchActivity, false, false, false, false);
        this.a = f8dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        d8d d8dVar = f8dVar.d;
        d8dVar.setScalingType(scalingType);
        f8dVar.e0 = (byte) 0;
        d8dVar.setRotateTextureWithScreen(true);
        d8dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = f8dVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(f8dVar, eff.c(-1.0f, -1));
        dh2 d = j8a.d();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (d == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        nc1Var.a(sharedInstance.getChat());
    }

    public final void a() {
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        f8d f8dVar = this.a;
        f8dVar.animate().cancel();
        k09.t(f8dVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}

// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c8a extends FrameLayout {
    public final ire a;
    public boolean b;
    public boolean c;
    public final long d;
    public final mj7 e;
    public final /* synthetic */ d8a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8a(d8a d8aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = d8aVar;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new mj7(this, (byte) 24);
        setBackgroundColor(-16777216);
        ic1 ic1Var = new ic1(launchActivity);
        addView(ic1Var, hyg.c(-1.0f, -1));
        ire ireVar = new ire(launchActivity, false, false, false, false);
        this.a = ireVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        hre hreVar = ireVar.d;
        hreVar.setScalingType(scalingType);
        ireVar.e0 = (byte) 0;
        hreVar.setRotateTextureWithScreen(true);
        hreVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = ireVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(ireVar, hyg.c(-1.0f, -1));
        vg2 d = d8a.d();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (d == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        ic1Var.a(sharedInstance.getChat());
    }

    public final void a() {
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        ire ireVar = this.a;
        ireVar.animate().cancel();
        g09.t(ireVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}

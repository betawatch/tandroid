// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g0a extends FrameLayout {
    public final twc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final hd7 e;
    public final /* synthetic */ h0a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0a(h0a h0aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = h0aVar;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new hd7(this, (byte) 24);
        setBackgroundColor(-16777216);
        za1 za1Var = new za1(launchActivity);
        addView(za1Var, j3f.c(-1.0f, -1));
        twc twcVar = new twc(launchActivity, false, false, false, false);
        this.a = twcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        swc swcVar = twcVar.d;
        swcVar.setScalingType(scalingType);
        twcVar.b0 = (byte) 0;
        swcVar.setRotateTextureWithScreen(true);
        swcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = twcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(twcVar, j3f.c(-1.0f, -1));
        ze2 b = h0a.b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (b == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        za1Var.a(sharedInstance.getChat());
    }

    public final void a() {
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        twc twcVar = this.a;
        twcVar.animate().cancel();
        dt8.t(twcVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}

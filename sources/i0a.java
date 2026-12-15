// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i0a extends FrameLayout {
    public final vwc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final jd7 e;
    public final /* synthetic */ j0a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0a(j0a j0aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = j0aVar;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new jd7(this, (byte) 24);
        setBackgroundColor(-16777216);
        za1 za1Var = new za1(launchActivity);
        addView(za1Var, l3f.c(-1.0f, -1));
        vwc vwcVar = new vwc(launchActivity, false, false, false, false);
        this.a = vwcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        uwc uwcVar = vwcVar.d;
        uwcVar.setScalingType(scalingType);
        vwcVar.b0 = (byte) 0;
        uwcVar.setRotateTextureWithScreen(true);
        uwcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = vwcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(vwcVar, l3f.c(-1.0f, -1));
        ze2 b = j0a.b();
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
        vwc vwcVar = this.a;
        vwcVar.animate().cancel();
        ft8.t(vwcVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}

// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class au9 extends FrameLayout {
    public final kpc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final pk7 e;
    public final /* synthetic */ bu9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au9(bu9 bu9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = bu9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new pk7(this, (byte) 23);
        setBackgroundColor(-16777216);
        na1 na1Var = new na1(launchActivity);
        addView(na1Var, dve.c(-1.0f, -1));
        kpc kpcVar = new kpc(launchActivity, false, false, false, false);
        this.a = kpcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        jpc jpcVar = kpcVar.d;
        jpcVar.setScalingType(scalingType);
        kpcVar.b0 = (byte) 0;
        jpcVar.setRotateTextureWithScreen(true);
        jpcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = kpcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(kpcVar, dve.c(-1.0f, -1));
        be2 c = bu9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        na1Var.a(sharedInstance.getChat());
    }

    public final void a() {
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        kpc kpcVar = this.a;
        kpcVar.animate().cancel();
        um8.s(kpcVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}

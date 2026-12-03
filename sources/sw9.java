// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class sw9 extends FrameLayout {
    public final ksc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final a97 e;
    public final /* synthetic */ tw9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw9(tw9 tw9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = tw9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new a97(this, (byte) 25);
        setBackgroundColor(-16777216);
        ma1 ma1Var = new ma1(launchActivity);
        addView(ma1Var, sye.c(-1.0f, -1));
        ksc kscVar = new ksc(launchActivity, false, false, false, false);
        this.a = kscVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        jsc jscVar = kscVar.d;
        jscVar.setScalingType(scalingType);
        kscVar.b0 = (byte) 0;
        jscVar.setRotateTextureWithScreen(true);
        jscVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = kscVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(kscVar, sye.c(-1.0f, -1));
        me2 c = tw9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        ma1Var.a(sharedInstance.getChat());
    }

    public final void a() {
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        ksc kscVar = this.a;
        kscVar.animate().cancel();
        op8.s(kscVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}

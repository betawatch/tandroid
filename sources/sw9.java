// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sw9 extends FrameLayout {
    public final ksc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final z87 e;
    public final /* synthetic */ tw9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw9(tw9 tw9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = tw9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new z87(this, (byte) 25);
        setBackgroundColor(-16777216);
        la1 la1Var = new la1(launchActivity);
        addView(la1Var, tye.c(-1.0f, -1));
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
        addView(kscVar, tye.c(-1.0f, -1));
        le2 c = tw9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        la1Var.a(sharedInstance.getChat());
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

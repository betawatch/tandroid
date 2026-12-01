// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bw9 extends FrameLayout {
    public final nrc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final g87 e;
    public final /* synthetic */ cw9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw9(cw9 cw9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = cw9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new g87(this, (byte) 25);
        setBackgroundColor(-16777216);
        z91 z91Var = new z91(launchActivity);
        addView(z91Var, uxe.c(-1.0f, -1));
        nrc nrcVar = new nrc(launchActivity, false, false, false, false);
        this.a = nrcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        mrc mrcVar = nrcVar.d;
        mrcVar.setScalingType(scalingType);
        nrcVar.b0 = (byte) 0;
        mrcVar.setRotateTextureWithScreen(true);
        mrcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = nrcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(nrcVar, uxe.c(-1.0f, -1));
        yd2 c = cw9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        z91Var.a(sharedInstance.getChat());
    }

    public final void a() {
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        nrc nrcVar = this.a;
        nrcVar.animate().cancel();
        yo8.s(nrcVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}

// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f0a extends FrameLayout {
    public final qwc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final gd7 e;
    public final /* synthetic */ g0a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0a(g0a g0aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = g0aVar;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new gd7(this, (byte) 24);
        setBackgroundColor(-16777216);
        za1 za1Var = new za1(launchActivity);
        addView(za1Var, h3f.c(-1.0f, -1));
        qwc qwcVar = new qwc(launchActivity, false, false, false, false);
        this.a = qwcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        pwc pwcVar = qwcVar.d;
        pwcVar.setScalingType(scalingType);
        qwcVar.b0 = (byte) 0;
        pwcVar.setRotateTextureWithScreen(true);
        pwcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = qwcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(qwcVar, h3f.c(-1.0f, -1));
        ze2 b = g0a.b();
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
        qwc qwcVar = this.a;
        qwcVar.animate().cancel();
        ct8.t(qwcVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}

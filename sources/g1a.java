// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g1a extends FrameLayout {
    public final enf a;
    public boolean b;
    public boolean c;
    public final long d;
    public final hw6 e;
    public final /* synthetic */ h1a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1a(h1a h1aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = h1aVar;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new hw6(this, (byte) 28);
        setBackgroundColor(-16777216);
        cb1 cb1Var = new cb1(launchActivity);
        addView(cb1Var, euh.c(-1.0f, -1));
        enf enfVar = new enf(launchActivity, false, false, false, false);
        this.a = enfVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        dnf dnfVar = enfVar.d;
        dnfVar.setScalingType(scalingType);
        enfVar.e0 = (byte) 0;
        dnfVar.setRotateTextureWithScreen(true);
        dnfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = enfVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(enfVar, euh.c(-1.0f, -1));
        oe2 c = h1a.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        cb1Var.a(sharedInstance.getChat());
    }

    public final void a() {
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        enf enfVar = this.a;
        enfVar.animate().cancel();
        nu8.t(enfVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}

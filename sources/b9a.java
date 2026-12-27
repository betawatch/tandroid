// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b9a extends FrameLayout {
    public final xse a;
    public boolean b;
    public boolean c;
    public final long d;
    public final ak7 e;
    public final /* synthetic */ c9a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9a(c9a c9aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = c9aVar;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new ak7(this, (byte) 24);
        setBackgroundColor(-16777216);
        jc1 jc1Var = new jc1(launchActivity);
        addView(jc1Var, tzg.c(-1.0f, -1));
        xse xseVar = new xse(launchActivity, false, false, false, false);
        this.a = xseVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        wse wseVar = xseVar.d;
        wseVar.setScalingType(scalingType);
        xseVar.e0 = (byte) 0;
        wseVar.setRotateTextureWithScreen(true);
        wseVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = xseVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(xseVar, tzg.c(-1.0f, -1));
        wg2 d = c9a.d();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (d == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        jc1Var.a(sharedInstance.getChat());
    }

    public final void a() {
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        xse xseVar = this.a;
        xseVar.animate().cancel();
        g19.t(xseVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}

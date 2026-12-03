// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rw9 extends FrameLayout {
    public final jsc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final y87 e;
    public final /* synthetic */ sw9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw9(sw9 sw9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = sw9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new y87(this, (byte) 25);
        setBackgroundColor(-16777216);
        la1 la1Var = new la1(launchActivity);
        addView(la1Var, sye.c(-1.0f, -1));
        jsc jscVar = new jsc(launchActivity, false, false, false, false);
        this.a = jscVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        isc iscVar = jscVar.d;
        iscVar.setScalingType(scalingType);
        jscVar.b0 = (byte) 0;
        iscVar.setRotateTextureWithScreen(true);
        iscVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = jscVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(jscVar, sye.c(-1.0f, -1));
        le2 c = sw9.c();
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
        jsc jscVar = this.a;
        jscVar.animate().cancel();
        np8.s(jscVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}

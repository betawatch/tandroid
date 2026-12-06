// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ly9 extends FrameLayout {
    public final guc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final q97 e;
    public final /* synthetic */ my9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly9(my9 my9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = my9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new q97(this, (byte) 25);
        setBackgroundColor(-16777216);
        ra1 ra1Var = new ra1(launchActivity);
        addView(ra1Var, n0f.c(-1.0f, -1));
        guc gucVar = new guc(launchActivity, false, false, false, false);
        this.a = gucVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        fuc fucVar = gucVar.d;
        fucVar.setScalingType(scalingType);
        gucVar.b0 = (byte) 0;
        fucVar.setRotateTextureWithScreen(true);
        fucVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = gucVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(gucVar, n0f.c(-1.0f, -1));
        qe2 c = my9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        ra1Var.a(sharedInstance.getChat());
    }

    public final void a() {
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        guc gucVar = this.a;
        gucVar.animate().cancel();
        er8.s(gucVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}

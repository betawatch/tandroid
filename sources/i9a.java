// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i9a extends FrameLayout {
    public final r9d a;
    public boolean b;
    public boolean c;
    public final long d;
    public final kk7 e;
    public final /* synthetic */ j9a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9a(j9a j9aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = j9aVar;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new kk7(this, (byte) 24);
        setBackgroundColor(-16777216);
        pc1 pc1Var = new pc1(launchActivity);
        addView(pc1Var, mgf.c(-1.0f, -1));
        r9d r9dVar = new r9d(launchActivity, false, false, false, false);
        this.a = r9dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        p9d p9dVar = r9dVar.d;
        p9dVar.setScalingType(scalingType);
        r9dVar.e0 = (byte) 0;
        p9dVar.setRotateTextureWithScreen(true);
        p9dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = r9dVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(r9dVar, mgf.c(-1.0f, -1));
        fh2 d = j9a.d();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (d == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        pc1Var.a(sharedInstance.getChat());
    }

    public final void a() {
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        r9d r9dVar = this.a;
        r9dVar.animate().cancel();
        j19.t(r9dVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}

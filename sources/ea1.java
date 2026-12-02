// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ea1 extends FrameLayout {
    public final prc a;
    public final z91 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;
    public final ca1 f;
    public TLRPC.User h;
    public boolean n;
    public long r;

    public ea1(LaunchActivity launchActivity) {
        super(launchActivity);
        this.n = false;
        this.r = SystemClock.elapsedRealtime();
        setBackgroundColor(-14999773);
        prc prcVar = new prc(launchActivity, false, true, false, false);
        this.a = prcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        orc orcVar = prcVar.d;
        orcVar.setScalingType(scalingType);
        orcVar.setEnableHardwareScaler(true);
        orcVar.setRotateTextureWithScreen(true);
        prcVar.b0 = (byte) 1;
        orcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = prcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(prcVar, vxe.c(-1.0f, -1));
        z91 z91Var = new z91(launchActivity);
        this.b = z91Var;
        addView(z91Var, vxe.c(-1.0f, -1));
        TextView textView = new TextView(launchActivity);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(gl.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        addView(textView, vxe.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 8.0f));
        TextView textView2 = new TextView(launchActivity);
        this.d = textView2;
        textView2.setTextColor(-1275068417);
        textView2.setTextSize(1, 11.0f);
        textView2.setSingleLine();
        textView2.setGravity(1);
        textView2.setShadowLayer(gl.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        textView2.setVisibility(8);
        addView(textView2, vxe.d(-1, -2.0f, 49, 32.0f, 8.0f, 32.0f, 0.0f));
        ca1 ca1Var = new ca1(launchActivity);
        this.f = ca1Var;
        addView(ca1Var, vxe.c(-1.0f, -1));
        ca1Var.a();
        ImageView imageView = new ImageView(launchActivity);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(-1);
        imageView.setBackground(etb.K(gl.M(28.0f), 1711276032));
        addView(imageView, vxe.d(28, 28.0f, 51, 6.0f, 6.0f, 0.0f, 0.0f));
    }

    public static boolean a(VoIPService voIPService) {
        return voIPService != null && voIPService.getRemoteVideoState() == 2;
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        TLRPC.User user = sharedInstance.getUser();
        TextView textView = this.c;
        z91 z91Var = this.b;
        if (user != null && user != this.h) {
            this.h = user;
            sharedInstance.getAccount();
            z91Var.a(user);
            textView.setText(rgc.r(user));
        }
        boolean a = a(sharedInstance);
        boolean z = true;
        prc prcVar = this.a;
        boolean z2 = a && !prcVar.d.c.P && SystemClock.elapsedRealtime() - this.r < 1200;
        if (!a || (!prcVar.d.c.P && !z2)) {
            z = false;
        }
        if (this.n != z) {
            this.n = z;
            z91Var.setVisibility(z ? 8 : 0);
            textView.setVisibility(z ? 8 : 0);
        }
        this.e.setImageResource(sharedInstance.isMicMute() ? R.drawable.msg_voice_muted : R.drawable.msg_voice_unmuted);
        this.f.c();
        int callState = sharedInstance.getCallState();
        TextView textView2 = this.d;
        if (callState == 5) {
            textView2.setText(ue6.M0(2131742892, null));
            textView2.setVisibility(0);
        } else if (callState == 3) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(ue6.M0(2131743058, null));
            textView2.setVisibility(0);
        }
    }
}

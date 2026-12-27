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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nc1 extends FrameLayout {
    public final ire a;
    public final ic1 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;
    public final lc1 f;
    public TLRPC.User h;
    public boolean n;
    public long r;

    public nc1(LaunchActivity launchActivity) {
        super(launchActivity);
        this.n = false;
        this.r = SystemClock.elapsedRealtime();
        setBackgroundColor(-14999773);
        ire ireVar = new ire(launchActivity, false, true, false, false);
        this.a = ireVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        hre hreVar = ireVar.d;
        hreVar.setScalingType(scalingType);
        hreVar.setEnableHardwareScaler(true);
        hreVar.setRotateTextureWithScreen(true);
        ireVar.e0 = (byte) 1;
        hreVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = ireVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(ireVar, hyg.c(-1.0f, -1));
        ic1 ic1Var = new ic1(launchActivity);
        this.b = ic1Var;
        addView(ic1Var, hyg.c(-1.0f, -1));
        TextView textView = new TextView(launchActivity);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(an.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        addView(textView, hyg.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 8.0f));
        TextView textView2 = new TextView(launchActivity);
        this.d = textView2;
        textView2.setTextColor(-1275068417);
        textView2.setTextSize(1, 11.0f);
        textView2.setSingleLine();
        textView2.setGravity(1);
        textView2.setShadowLayer(an.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        textView2.setVisibility(8);
        addView(textView2, hyg.d(-1, -2.0f, 49, 32.0f, 8.0f, 32.0f, 0.0f));
        lc1 lc1Var = new lc1(launchActivity);
        this.f = lc1Var;
        addView(lc1Var, hyg.c(-1.0f, -1));
        lc1Var.a();
        ImageView imageView = new ImageView(launchActivity);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(-1);
        imageView.setBackground(fqd.I(an.M(28.0f), 1711276032));
        addView(imageView, hyg.d(28, 28.0f, 51, 6.0f, 6.0f, 0.0f, 0.0f));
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
        ic1 ic1Var = this.b;
        if (user != null && user != this.h) {
            this.h = user;
            sharedInstance.getAccount();
            ic1Var.a(user);
            textView.setText(nee.r(user));
        }
        boolean a = a(sharedInstance);
        boolean z = true;
        ire ireVar = this.a;
        boolean z2 = a && !ireVar.d.c.S && SystemClock.elapsedRealtime() - this.r < 1200;
        if (!a || (!ireVar.d.c.S && !z2)) {
            z = false;
        }
        if (this.n != z) {
            this.n = z;
            ic1Var.setVisibility(z ? 8 : 0);
            textView.setVisibility(z ? 8 : 0);
        }
        this.e.setImageResource(sharedInstance.isMicMute() ? R.drawable.msg_voice_muted : R.drawable.msg_voice_unmuted);
        this.f.c();
        int callState = sharedInstance.getCallState();
        TextView textView2 = this.d;
        if (callState == 5) {
            textView2.setText(oo6.M0(2131742698, null));
            textView2.setVisibility(0);
        } else if (callState == 3) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(oo6.M0(2131742864, null));
            textView2.setVisibility(0);
        }
    }
}

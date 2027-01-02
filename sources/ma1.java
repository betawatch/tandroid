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
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ma1 extends FrameLayout {
    public final fvf a;
    public final ha1 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;
    public final ka1 f;
    public w8d h;
    public boolean n;
    public long r;

    public ma1(LaunchActivity launchActivity) {
        super(launchActivity);
        this.n = false;
        this.r = SystemClock.elapsedRealtime();
        setBackgroundColor(-14999773);
        fvf fvfVar = new fvf(launchActivity, false, true, false, false);
        this.a = fvfVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        evf evfVar = fvfVar.d;
        evfVar.setScalingType(scalingType);
        evfVar.setEnableHardwareScaler(true);
        evfVar.setRotateTextureWithScreen(true);
        fvfVar.e0 = (byte) 1;
        evfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = fvfVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(fvfVar, f2i.c(-1.0f, -1));
        ha1 ha1Var = new ha1(launchActivity);
        this.b = ha1Var;
        addView(ha1Var, f2i.c(-1.0f, -1));
        TextView textView = new TextView(launchActivity);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(pm.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        addView(textView, f2i.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 8.0f));
        TextView textView2 = new TextView(launchActivity);
        this.d = textView2;
        textView2.setTextColor(-1275068417);
        textView2.setTextSize(1, 11.0f);
        textView2.setSingleLine();
        textView2.setGravity(1);
        textView2.setShadowLayer(pm.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        textView2.setVisibility(8);
        addView(textView2, f2i.d(-1, -2.0f, 49, 32.0f, 8.0f, 32.0f, 0.0f));
        ka1 ka1Var = new ka1(launchActivity);
        this.f = ka1Var;
        addView(ka1Var, f2i.c(-1.0f, -1));
        ka1Var.a();
        ImageView imageView = new ImageView(launchActivity);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(-1);
        imageView.setBackground(eve.I(pm.M(28.0f), 1711276032));
        addView(imageView, f2i.d(28, 28.0f, 51, 6.0f, 6.0f, 0.0f, 0.0f));
    }

    public static boolean a(VoIPService voIPService) {
        return voIPService != null && voIPService.getRemoteVideoState() == 2;
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        w8d user = sharedInstance.getUser();
        TextView textView = this.c;
        ha1 ha1Var = this.b;
        if (user != null && user != this.h) {
            this.h = user;
            sharedInstance.getAccount();
            ha1Var.a(user);
            textView.setText(hif.r(user));
        }
        boolean a = a(sharedInstance);
        boolean z = true;
        fvf fvfVar = this.a;
        boolean z2 = a && !fvfVar.d.c.S && SystemClock.elapsedRealtime() - this.r < 1200;
        if (!a || (!fvfVar.d.c.S && !z2)) {
            z = false;
        }
        if (this.n != z) {
            this.n = z;
            ha1Var.setVisibility(z ? 8 : 0);
            textView.setVisibility(z ? 8 : 0);
        }
        this.e.setImageResource(sharedInstance.isMicMute() ? R.drawable.msg_voice_muted : R.drawable.msg_voice_unmuted);
        this.f.c();
        int callState = sharedInstance.getCallState();
        TextView textView2 = this.d;
        if (callState == 5) {
            textView2.setText(md6.M0(2131742599, null));
            textView2.setVisibility(0);
        } else if (callState == 3) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(md6.M0(2131742765, null));
            textView2.setVisibility(0);
        }
    }
}

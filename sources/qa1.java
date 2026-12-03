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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qa1 extends FrameLayout {
    public final jsc a;
    public final la1 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;
    public final oa1 f;
    public TLRPC.User h;
    public boolean n;
    public long r;

    public qa1(LaunchActivity launchActivity) {
        super(launchActivity);
        this.n = false;
        this.r = SystemClock.elapsedRealtime();
        setBackgroundColor(-14999773);
        jsc jscVar = new jsc(launchActivity, false, true, false, false);
        this.a = jscVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        isc iscVar = jscVar.d;
        iscVar.setScalingType(scalingType);
        iscVar.setEnableHardwareScaler(true);
        iscVar.setRotateTextureWithScreen(true);
        jscVar.b0 = (byte) 1;
        iscVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = jscVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(jscVar, sye.c(-1.0f, -1));
        la1 la1Var = new la1(launchActivity);
        this.b = la1Var;
        addView(la1Var, sye.c(-1.0f, -1));
        TextView textView = new TextView(launchActivity);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(ol.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        addView(textView, sye.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 8.0f));
        TextView textView2 = new TextView(launchActivity);
        this.d = textView2;
        textView2.setTextColor(-1275068417);
        textView2.setTextSize(1, 11.0f);
        textView2.setSingleLine();
        textView2.setGravity(1);
        textView2.setShadowLayer(ol.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        textView2.setVisibility(8);
        addView(textView2, sye.d(-1, -2.0f, 49, 32.0f, 8.0f, 32.0f, 0.0f));
        oa1 oa1Var = new oa1(launchActivity);
        this.f = oa1Var;
        addView(oa1Var, sye.c(-1.0f, -1));
        oa1Var.a();
        ImageView imageView = new ImageView(launchActivity);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(-1);
        imageView.setBackground(wtb.K(ol.M(28.0f), 1711276032));
        addView(imageView, sye.d(28, 28.0f, 51, 6.0f, 6.0f, 0.0f, 0.0f));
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
        la1 la1Var = this.b;
        if (user != null && user != this.h) {
            this.h = user;
            sharedInstance.getAccount();
            la1Var.a(user);
            textView.setText(lhc.r(user));
        }
        boolean a = a(sharedInstance);
        boolean z = true;
        jsc jscVar = this.a;
        boolean z2 = a && !jscVar.d.c.P && SystemClock.elapsedRealtime() - this.r < 1200;
        if (!a || (!jscVar.d.c.P && !z2)) {
            z = false;
        }
        if (this.n != z) {
            this.n = z;
            la1Var.setVisibility(z ? 8 : 0);
            textView.setVisibility(z ? 8 : 0);
        }
        this.e.setImageResource(sharedInstance.isMicMute() ? R.drawable.msg_voice_muted : R.drawable.msg_voice_unmuted);
        this.f.c();
        int callState = sharedInstance.getCallState();
        TextView textView2 = this.d;
        if (callState == 5) {
            textView2.setText(of6.M0(2131742891, null));
            textView2.setVisibility(0);
        } else if (callState == 3) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(of6.M0(2131743057, null));
            textView2.setVisibility(0);
        }
    }
}

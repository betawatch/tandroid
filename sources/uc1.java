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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uc1 extends FrameLayout {
    public final r9d a;
    public final pc1 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;
    public final sc1 f;
    public TLRPC.User h;
    public boolean n;
    public long r;

    public uc1(LaunchActivity launchActivity) {
        super(launchActivity);
        this.n = false;
        this.r = SystemClock.elapsedRealtime();
        setBackgroundColor(-14999773);
        r9d r9dVar = new r9d(launchActivity, false, true, false, false);
        this.a = r9dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        p9d p9dVar = r9dVar.d;
        p9dVar.setScalingType(scalingType);
        p9dVar.setEnableHardwareScaler(true);
        p9dVar.setRotateTextureWithScreen(true);
        r9dVar.e0 = (byte) 1;
        p9dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = r9dVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(r9dVar, mgf.c(-1.0f, -1));
        pc1 pc1Var = new pc1(launchActivity);
        this.b = pc1Var;
        addView(pc1Var, mgf.c(-1.0f, -1));
        TextView textView = new TextView(launchActivity);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(cn.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        addView(textView, mgf.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 8.0f));
        TextView textView2 = new TextView(launchActivity);
        this.d = textView2;
        textView2.setTextColor(-1275068417);
        textView2.setTextSize(1, 11.0f);
        textView2.setSingleLine();
        textView2.setGravity(1);
        textView2.setShadowLayer(cn.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        textView2.setVisibility(8);
        addView(textView2, mgf.d(-1, -2.0f, 49, 32.0f, 8.0f, 32.0f, 0.0f));
        sc1 sc1Var = new sc1(launchActivity);
        this.f = sc1Var;
        addView(sc1Var, mgf.c(-1.0f, -1));
        sc1Var.a();
        ImageView imageView = new ImageView(launchActivity);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(-1);
        imageView.setBackground(l8c.I(cn.M(28.0f), 1711276032));
        addView(imageView, mgf.d(28, 28.0f, 51, 6.0f, 6.0f, 0.0f, 0.0f));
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
        pc1 pc1Var = this.b;
        if (user != null && user != this.h) {
            this.h = user;
            sharedInstance.getAccount();
            pc1Var.a(user);
            textView.setText(uwc.r(user));
        }
        boolean a = a(sharedInstance);
        boolean z = true;
        r9d r9dVar = this.a;
        boolean z2 = a && !r9dVar.d.c.S && SystemClock.elapsedRealtime() - this.r < 1200;
        if (!a || (!r9dVar.d.c.S && !z2)) {
            z = false;
        }
        if (this.n != z) {
            this.n = z;
            pc1Var.setVisibility(z ? 8 : 0);
            textView.setVisibility(z ? 8 : 0);
        }
        this.e.setImageResource(sharedInstance.isMicMute() ? R.drawable.msg_voice_muted : R.drawable.msg_voice_unmuted);
        this.f.c();
        int callState = sharedInstance.getCallState();
        TextView textView2 = this.d;
        if (callState == 5) {
            textView2.setText(xo6.M0(2131742695, null));
            textView2.setVisibility(0);
        } else if (callState == 3) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(xo6.M0(2131742861, null));
            textView2.setVisibility(0);
        }
    }
}

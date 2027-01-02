// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.projection.MediaProjectionManager;
import android.text.Editable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k95 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb5 b;

    public /* synthetic */ k95(vb5 vb5Var, byte b) {
        this.a = b;
        this.b = vb5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = 2;
        byte b2 = 1;
        vb5 vb5Var = this.b;
        switch (b) {
            case 0:
                t7 t7Var = vb5Var.a3;
                c8 c8Var = vb5Var.o3;
                c8 c8Var2 = vb5Var.p3;
                c8 c8Var3 = vb5Var.f3;
                jc2 jc2Var = vb5Var.S2;
                if (jc2Var != null && !vb5Var.S3.b) {
                    if (jc2Var.b.join_muted) {
                        int i2 = eve.Qg;
                        c8Var.d(eve.v0(null, i2, false), eve.v0(null, i2, false));
                        c8Var.setChecked(false);
                        int i3 = eve.fh;
                        c8Var2.d(eve.v0(null, i3, false), eve.v0(null, i3, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i4 = eve.fh;
                        c8Var.d(eve.v0(null, i4, false), eve.v0(null, i4, false));
                        c8Var.setChecked(true);
                        int i5 = eve.Qg;
                        c8Var2.d(eve.v0(null, i5, false), eve.v0(null, i5, false));
                        c8Var2.setChecked(false);
                    }
                    vb5Var.d2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(R.drawable.msg_voice_bluetooth);
                            c8Var3.setSubtext(VoIPService.getSharedInstance().currentBluetoothDeviceName != null ? VoIPService.getSharedInstance().currentBluetoothDeviceName : md6.M0(2131742849, null));
                        } else {
                            int i6 = R.drawable.msg_voice_phone;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i6 = R.drawable.msg_voice_headphones;
                                }
                                c8Var3.setIcon(i6);
                                c8Var3.setSubtext(md6.M0(VoIPService.getSharedInstance().isHeadsetPlugged() ? 2131742847 : 2131742846, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(R.drawable.msg_voice_speaker);
                                    c8Var3.setSubtext(md6.M0(2131742845, null));
                                } else {
                                    c8Var3.setIcon(R.drawable.msg_voice_phone);
                                    c8Var3.setSubtext(md6.M0(2131742846, null));
                                }
                            }
                        }
                    }
                    vb5Var.A1();
                    t7Var.V(null, null);
                    break;
                }
                break;
            case 1:
                ad5.j0 = false;
                vb5Var.dismiss();
                break;
            case 2:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        break;
                    } else {
                        LaunchActivity launchActivity = vb5Var.a2;
                        if (launchActivity != null) {
                            vb5Var.a2.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                            break;
                        }
                    }
                }
                break;
            case 3:
                vb5Var.a3.p();
                vb5Var.a2.u0(new ena());
                vb5Var.dismiss();
                break;
            case 4:
                jc2 jc2Var2 = vb5Var.S2;
                if (jc2Var2 != null && jc2Var2.w) {
                    vb5Var.x1(vb5Var.G1.getTitleTextView());
                    break;
                }
                break;
            case 5:
                na5 na5Var = vb5Var.z1;
                if (na5Var.o()) {
                    na5Var.k();
                    break;
                } else {
                    na5Var.l();
                    break;
                }
            case 6:
                Editable text = vb5Var.z1.getText();
                h1d h1dVar = new h1d();
                h1dVar.text = text.toString();
                h1dVar.entities = ut6.e0(vb5Var.a).Z(new CharSequence[]{text}, true, true);
                vb5Var.p1(h1dVar);
                break;
            case 7:
                int B0 = vb5Var.B0();
                if (B0 > 0 && B0 != Integer.MAX_VALUE) {
                    vb5Var.I1.C0(0, B0, null);
                }
                na5 na5Var2 = vb5Var.z1;
                uu3 uu3Var = na5Var2.a;
                uu3Var.requestFocus();
                yu3 yu3Var = na5Var2.T;
                if (yu3Var != null) {
                    ((f12) ((mm9) yu3Var).b).v(uu3Var);
                    break;
                } else {
                    pm.J3(uu3Var);
                    break;
                }
                break;
            case 8:
                jc2 jc2Var3 = vb5Var.S2;
                if (jc2Var3 != null && !jc2Var3.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(vb5Var.getContext(), false);
                        break;
                    }
                } else {
                    vb5Var.W0(false);
                    break;
                }
                break;
            case 9:
                jc2 jc2Var4 = vb5Var.S2;
                if (jc2Var4 != null && jc2Var4.w) {
                    vb5Var.x1(vb5Var.G1.getTitleTextView());
                    break;
                }
                break;
            case 10:
                jc2 jc2Var5 = vb5Var.S2;
                if (jc2Var5 != null && jc2Var5.w) {
                    vb5Var.x1(vb5Var.G1.getTitleTextView());
                    break;
                }
                break;
            case 11:
                ArrayList arrayList = vb5Var.Q3;
                n39 n39Var = vb5Var.v4;
                ha5 ha5Var = vb5Var.S3;
                zq3 zq3Var = ha5Var.l0;
                if (ha5Var.k0) {
                    pm.r(zq3Var);
                }
                pm.i3(zq3Var, 3000L);
                ha5Var.k0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (vb5Var.w4 == 18) {
                        vb5Var.w4 = (byte) 39;
                        n39Var.L(39);
                        n39Var.start();
                    } else {
                        n39Var.J(0, false, false);
                        vb5Var.w4 = (byte) 18;
                        n39Var.L(18);
                        n39Var.start();
                    }
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        uc5 uc5Var = (uc5) arrayList.get(i7);
                        kc2 kc2Var = uc5Var.x;
                        if (kc2Var.a.self && !kc2Var.b) {
                            qc5 qc5Var = uc5Var.a;
                            if (uc5Var.K0 == null) {
                                uc5Var.L0 = false;
                                ImageView imageView = uc5Var.A0;
                                if (imageView == null) {
                                    uc5Var.A0 = new ImageView(uc5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (qc5Var.d.c.S) {
                                    Bitmap bitmap = qc5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        uc5Var.A0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    uc5Var.A0.setAlpha(0.0f);
                                } else {
                                    uc5Var.A0.setAlpha(1.0f);
                                }
                                if (uc5Var.A0.getParent() == null) {
                                    qc5Var.addView(uc5Var.A0);
                                }
                                ((FrameLayout.LayoutParams) uc5Var.A0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                uc5Var.K0 = ofFloat;
                                ofFloat.addUpdateListener(new pc5(uc5Var, (byte) 1));
                                uc5Var.K0.addListener(new sc5(uc5Var, (byte) 2));
                                uc5Var.K0.setDuration(400L);
                                uc5Var.K0.setInterpolator(q33.f);
                                uc5Var.K0.start();
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                if (vb5Var.U0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                vb5Var.m5 = Integer.valueOf(i);
                vb5Var.H1(true, true);
                vb5Var.m5 = null;
                pm.h3(new vv1(vb5Var, i, b2));
                break;
        }
    }
}

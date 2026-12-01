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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u85 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc5 b;

    public /* synthetic */ u85(jc5 jc5Var, byte b) {
        this.a = b;
        this.b = jc5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = 2;
        byte b2 = 1;
        jc5 jc5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        break;
                    } else {
                        LaunchActivity launchActivity = jc5Var.X1;
                        if (launchActivity != null) {
                            jc5Var.X1.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                            break;
                        }
                    }
                }
                break;
            case 1:
                jc5Var.X2.p();
                jc5Var.X1.t0(new vta());
                jc5Var.dismiss();
                break;
            case 2:
                yd2 yd2Var = jc5Var.P2;
                if (yd2Var != null && yd2Var.w) {
                    jc5Var.w1(jc5Var.D1.getTitleTextView());
                    break;
                }
                break;
            case 3:
                oa5 oa5Var = jc5Var.w1;
                if (oa5Var.o()) {
                    oa5Var.k();
                    break;
                } else {
                    oa5Var.l();
                    break;
                }
            case 4:
                Editable text = jc5Var.w1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = nv6.d0(jc5Var.a).Y(new CharSequence[]{text}, true, true);
                jc5Var.o1(tL_textWithEntities);
                break;
            case 5:
                int A0 = jc5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    jc5Var.F1.A0(0, A0, null);
                }
                oa5 oa5Var2 = jc5Var.w1;
                mv3 mv3Var = oa5Var2.a;
                mv3Var.requestFocus();
                sv3 sv3Var = oa5Var2.Q;
                if (sv3Var != null) {
                    ((j22) ((sed) sv3Var).a).w(mv3Var);
                    break;
                } else {
                    gl.F3(mv3Var);
                    break;
                }
                break;
            case 6:
                yd2 yd2Var2 = jc5Var.P2;
                if (yd2Var2 != null && !yd2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(jc5Var.getContext(), false);
                        break;
                    }
                } else {
                    jc5Var.V0(false);
                    break;
                }
                break;
            case 7:
                yd2 yd2Var3 = jc5Var.P2;
                if (yd2Var3 != null && yd2Var3.w) {
                    jc5Var.w1(jc5Var.D1.getTitleTextView());
                    break;
                }
                break;
            case 8:
                yd2 yd2Var4 = jc5Var.P2;
                if (yd2Var4 != null && yd2Var4.w) {
                    jc5Var.w1(jc5Var.D1.getTitleTextView());
                    break;
                }
                break;
            case 9:
                ArrayList arrayList = jc5Var.N3;
                t69 t69Var = jc5Var.s4;
                ea5 ea5Var = jc5Var.P3;
                lv3 lv3Var = ea5Var.i0;
                if (ea5Var.h0) {
                    gl.r(lv3Var);
                }
                gl.e3(lv3Var, 3000L);
                ea5Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (jc5Var.t4 == 18) {
                        jc5Var.t4 = (byte) 39;
                        t69Var.K(39);
                        t69Var.start();
                    } else {
                        t69Var.I(0, false, false);
                        jc5Var.t4 = (byte) 18;
                        t69Var.K(18);
                        t69Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        kd5 kd5Var = (kd5) arrayList.get(i2);
                        zd2 zd2Var = kd5Var.x;
                        if (zd2Var.a.self && !zd2Var.b) {
                            gd5 gd5Var = kd5Var.a;
                            if (kd5Var.H0 == null) {
                                kd5Var.I0 = false;
                                ImageView imageView = kd5Var.x0;
                                if (imageView == null) {
                                    kd5Var.x0 = new ImageView(kd5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (gd5Var.d.c.P) {
                                    Bitmap bitmap = gd5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        kd5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    kd5Var.x0.setAlpha(0.0f);
                                } else {
                                    kd5Var.x0.setAlpha(1.0f);
                                }
                                if (kd5Var.x0.getParent() == null) {
                                    gd5Var.addView(kd5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) kd5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                kd5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new ed5(kd5Var, (byte) 1));
                                kd5Var.H0.addListener(new id5(kd5Var, (byte) 2));
                                kd5Var.H0.setDuration(400L);
                                kd5Var.H0.setInterpolator(q53.f);
                                kd5Var.H0.start();
                            }
                        }
                    }
                    break;
                }
                break;
            case 10:
                if (jc5Var.T0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                jc5Var.j5 = Integer.valueOf(i);
                jc5Var.G1(true, true);
                jc5Var.j5 = null;
                gl.d3(new vw1(jc5Var, i, b2));
                break;
            case 11:
                r7 r7Var = jc5Var.X2;
                a8 a8Var = jc5Var.l3;
                a8 a8Var2 = jc5Var.m3;
                a8 a8Var3 = jc5Var.c3;
                yd2 yd2Var5 = jc5Var.P2;
                if (yd2Var5 != null && !jc5Var.P3.b) {
                    if (yd2Var5.b.join_muted) {
                        int i3 = etb.Yg;
                        a8Var.d(etb.w0(null, i3, false), etb.w0(null, i3, false));
                        a8Var.setChecked(false);
                        int i4 = etb.nh;
                        a8Var2.d(etb.w0(null, i4, false), etb.w0(null, i4, false));
                        a8Var2.setChecked(true);
                    } else {
                        int i5 = etb.nh;
                        a8Var.d(etb.w0(null, i5, false), etb.w0(null, i5, false));
                        a8Var.setChecked(true);
                        int i6 = etb.Yg;
                        a8Var2.d(etb.w0(null, i6, false), etb.w0(null, i6, false));
                        a8Var2.setChecked(false);
                    }
                    jc5Var.a2 = false;
                    r7Var.u(1);
                    r7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            a8Var3.setIcon(R.drawable.msg_voice_bluetooth);
                            a8Var3.setSubtext(VoIPService.getSharedInstance().currentBluetoothDeviceName != null ? VoIPService.getSharedInstance().currentBluetoothDeviceName : ue6.M0(2131743145, null));
                        } else {
                            int i7 = R.drawable.msg_voice_phone;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = R.drawable.msg_voice_headphones;
                                }
                                a8Var3.setIcon(i7);
                                a8Var3.setSubtext(ue6.M0(VoIPService.getSharedInstance().isHeadsetPlugged() ? 2131743143 : 2131743142, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    a8Var3.setIcon(R.drawable.msg_voice_speaker);
                                    a8Var3.setSubtext(ue6.M0(2131743141, null));
                                } else {
                                    a8Var3.setIcon(R.drawable.msg_voice_phone);
                                    a8Var3.setSubtext(ue6.M0(2131743142, null));
                                }
                            }
                        }
                    }
                    jc5Var.z1();
                    r7Var.U(null, null);
                    break;
                }
                break;
            default:
                rd5.g0 = false;
                jc5Var.dismiss();
                break;
        }
    }
}

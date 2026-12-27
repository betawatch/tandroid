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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl5 b;

    public /* synthetic */ ai5(nl5 nl5Var, byte b) {
        this.a = b;
        this.b = nl5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = 2;
        byte b2 = 1;
        nl5 nl5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        break;
                    } else {
                        LaunchActivity launchActivity = nl5Var.a2;
                        if (launchActivity != null) {
                            nl5Var.a2.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                            break;
                        }
                    }
                }
                break;
            case 1:
                nl5Var.a3.p();
                nl5Var.a2.u0(new a7b());
                nl5Var.dismiss();
                break;
            case 2:
                vg2 vg2Var = nl5Var.S2;
                if (vg2Var != null && vg2Var.w) {
                    nl5Var.x1(nl5Var.G1.getTitleTextView());
                    break;
                }
                break;
            case 3:
                sj5 sj5Var = nl5Var.z1;
                if (sj5Var.o()) {
                    sj5Var.k();
                    break;
                } else {
                    sj5Var.l();
                    break;
                }
            case 4:
                Editable text = nl5Var.z1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = c57.e0(nl5Var.a).Z(new CharSequence[]{text}, true, true);
                nl5Var.p1(tL_textWithEntities);
                break;
            case 5:
                int B0 = nl5Var.B0();
                if (B0 > 0 && B0 != Integer.MAX_VALUE) {
                    nl5Var.I1.C0(0, B0, null);
                }
                sj5 sj5Var2 = nl5Var.z1;
                u04 u04Var = sj5Var2.a;
                u04Var.requestFocus();
                z04 z04Var = sj5Var2.T;
                if (z04Var != null) {
                    ((s42) ((xef) z04Var).b).v(u04Var);
                    break;
                } else {
                    an.J3(u04Var);
                    break;
                }
                break;
            case 6:
                vg2 vg2Var2 = nl5Var.S2;
                if (vg2Var2 != null && !vg2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(nl5Var.getContext(), false);
                        break;
                    }
                } else {
                    nl5Var.W0(false);
                    break;
                }
                break;
            case 7:
                vg2 vg2Var3 = nl5Var.S2;
                if (vg2Var3 != null && vg2Var3.w) {
                    nl5Var.x1(nl5Var.G1.getTitleTextView());
                    break;
                }
                break;
            case 8:
                vg2 vg2Var4 = nl5Var.S2;
                if (vg2Var4 != null && vg2Var4.w) {
                    nl5Var.x1(nl5Var.G1.getTitleTextView());
                    break;
                }
                break;
            case 9:
                ArrayList arrayList = nl5Var.Q3;
                qi9 qi9Var = nl5Var.v4;
                ij5 ij5Var = nl5Var.S3;
                t04 t04Var = ij5Var.l0;
                if (ij5Var.k0) {
                    an.r(t04Var);
                }
                an.i3(t04Var, 3000L);
                ij5Var.k0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (nl5Var.w4 == 18) {
                        nl5Var.w4 = (byte) 39;
                        qi9Var.L(39);
                        qi9Var.start();
                    } else {
                        qi9Var.J(0, false, false);
                        nl5Var.w4 = (byte) 18;
                        qi9Var.L(18);
                        qi9Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        nm5 nm5Var = (nm5) arrayList.get(i2);
                        wg2 wg2Var = nm5Var.x;
                        if (wg2Var.a.self && !wg2Var.b) {
                            jm5 jm5Var = nm5Var.a;
                            if (nm5Var.K0 == null) {
                                nm5Var.L0 = false;
                                ImageView imageView = nm5Var.A0;
                                if (imageView == null) {
                                    nm5Var.A0 = new ImageView(nm5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (jm5Var.d.c.S) {
                                    Bitmap bitmap = jm5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        nm5Var.A0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    nm5Var.A0.setAlpha(0.0f);
                                } else {
                                    nm5Var.A0.setAlpha(1.0f);
                                }
                                if (nm5Var.A0.getParent() == null) {
                                    jm5Var.addView(nm5Var.A0);
                                }
                                ((FrameLayout.LayoutParams) nm5Var.A0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                nm5Var.K0 = ofFloat;
                                ofFloat.addUpdateListener(new im5(nm5Var, (byte) 1));
                                nm5Var.K0.addListener(new lm5(nm5Var, (byte) 2));
                                nm5Var.K0.setDuration(400L);
                                nm5Var.K0.setInterpolator(c93.f);
                                nm5Var.K0.start();
                            }
                        }
                    }
                    break;
                }
                break;
            case 10:
                if (nl5Var.U0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                nl5Var.m5 = Integer.valueOf(i);
                nl5Var.H1(true, true);
                nl5Var.m5 = null;
                an.h3(new cz1(nl5Var, i, b2));
                break;
            case 11:
                t7 t7Var = nl5Var.a3;
                c8 c8Var = nl5Var.o3;
                c8 c8Var2 = nl5Var.p3;
                c8 c8Var3 = nl5Var.f3;
                vg2 vg2Var5 = nl5Var.S2;
                if (vg2Var5 != null && !nl5Var.S3.b) {
                    if (vg2Var5.b.join_muted) {
                        int i3 = fqd.Qg;
                        c8Var.d(fqd.v0(null, i3, false), fqd.v0(null, i3, false));
                        c8Var.setChecked(false);
                        int i4 = fqd.fh;
                        c8Var2.d(fqd.v0(null, i4, false), fqd.v0(null, i4, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i5 = fqd.fh;
                        c8Var.d(fqd.v0(null, i5, false), fqd.v0(null, i5, false));
                        c8Var.setChecked(true);
                        int i6 = fqd.Qg;
                        c8Var2.d(fqd.v0(null, i6, false), fqd.v0(null, i6, false));
                        c8Var2.setChecked(false);
                    }
                    nl5Var.d2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(R.drawable.msg_voice_bluetooth);
                            c8Var3.setSubtext(VoIPService.getSharedInstance().currentBluetoothDeviceName != null ? VoIPService.getSharedInstance().currentBluetoothDeviceName : oo6.M0(2131742948, null));
                        } else {
                            int i7 = R.drawable.msg_voice_phone;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = R.drawable.msg_voice_headphones;
                                }
                                c8Var3.setIcon(i7);
                                c8Var3.setSubtext(oo6.M0(VoIPService.getSharedInstance().isHeadsetPlugged() ? 2131742946 : 2131742945, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(R.drawable.msg_voice_speaker);
                                    c8Var3.setSubtext(oo6.M0(2131742944, null));
                                } else {
                                    c8Var3.setIcon(R.drawable.msg_voice_phone);
                                    c8Var3.setSubtext(oo6.M0(2131742945, null));
                                }
                            }
                        }
                    }
                    nl5Var.A1();
                    t7Var.U(null, null);
                    break;
                }
                break;
            default:
                um5.j0 = false;
                nl5Var.dismiss();
                break;
        }
    }
}

// default package

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h50 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h50(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        byte b2 = 2;
        int i2 = 0;
        int i3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                z6a z6aVar = (z6a) obj;
                dpf.a.b(i == 0 ? u50.a : u50.b);
                ((i50) z6aVar.c).g(1);
                break;
            case 1:
                zp3 zp3Var = (zp3) obj;
                if (i != 0) {
                    if (i == 1 && zp3Var.i0 != null) {
                        while (true) {
                            yp3[] yp3VarArr = zp3Var.i0;
                            if (i2 >= yp3VarArr.length) {
                                break;
                            } else {
                                yp3 yp3Var = yp3VarArr[i2];
                                if (yp3Var.s == 0 && yp3Var.getVisibility() == 0) {
                                    vl3 u3 = zp3.u3(zp3Var.i0[i2]);
                                    vp3 vp3Var = zp3Var.i0[i2].a;
                                    int i4 = vp3.F3;
                                    vp3Var.L1(true, u3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    at7 messagesStorage = zp3Var.getMessagesStorage();
                    messagesStorage.a.b(new rq7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                wu6 wu6Var = (wu6) obj;
                if (i != 0) {
                    ProfileActivity.J3(wu6Var.m0.getParentActivity(), false);
                    break;
                } else {
                    a41.a = !a41.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", a41.a).commit();
                    x51.b0(wu6Var.m0).Q(R.raw.chats_infotip, 36, a41.a ? "Logs enabled." : "Logs disabled.").j();
                    if (a41.a) {
                        g19.r(a.s, new StringBuilder("app start time = "));
                        try {
                            mk4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                rh8 rh8Var = (rh8) obj;
                if (i != 0) {
                    if (i == 1) {
                        rh8Var.x = "female";
                        rh8Var.c0[4].setText(qo6.M0(2131747134, null));
                        break;
                    }
                } else {
                    rh8Var.x = "male";
                    rh8Var.c0[4].setText(qo6.M0(2131747073, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                jq2 jq2Var = (jq2) obj;
                z2f z2fVar = (z2f) jq2Var.e;
                Activity activity = (Activity) jq2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    z2fVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                z2fVar.a();
                                break;
                            }
                        } else {
                            jq2Var.B();
                            break;
                        }
                    } else {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = an.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                jq2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
                break;
        }
    }
}

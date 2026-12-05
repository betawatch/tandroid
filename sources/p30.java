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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p30 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        byte b2 = 3;
        int i2 = 0;
        int i3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                bw9 bw9Var = (bw9) obj;
                bw9Var.getClass();
                aqd.c.b(i == 0 ? c40.a : c40.b);
                ((q30) bw9Var.c).g(2);
                break;
            case 1:
                rl3 rl3Var = (rl3) obj;
                if (i != 0) {
                    if (i == 1 && rl3Var.f0 != null) {
                        while (true) {
                            ql3[] ql3VarArr = rl3Var.f0;
                            if (i2 >= ql3VarArr.length) {
                                break;
                            } else {
                                ql3 ql3Var = ql3VarArr[i2];
                                if (ql3Var.s == 0 && ql3Var.getVisibility() == 0) {
                                    mh3 n3 = rl3.n3(rl3Var.f0[i2]);
                                    nl3 nl3Var = rl3Var.f0[i2].a;
                                    int i4 = nl3.C3;
                                    nl3Var.I1(true, n3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    ak7 messagesStorage = rl3Var.getMessagesStorage();
                    messagesStorage.a.b(new ph7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                cm6 cm6Var = (cm6) obj;
                if (i != 0) {
                    ProfileActivity.m3(cm6Var.h0.getParentActivity(), false);
                    break;
                } else {
                    e21.a = !e21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", e21.a).commit();
                    c41.b0(cm6Var.h0).Q(R.raw.chats_infotip, 36, e21.a ? "Logs enabled." : "Logs disabled.").j();
                    if (e21.a) {
                        xq8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            ef4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                k78 k78Var = (k78) obj;
                if (i != 0) {
                    if (i == 1) {
                        k78Var.x = "female";
                        k78Var.Z[4].setText(ag6.M0(2131747243, null));
                        break;
                    }
                } else {
                    k78Var.x = "male";
                    k78Var.Z[4].setText(ag6.M0(2131747182, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                rn2 rn2Var = (rn2) obj;
                w3d w3dVar = (w3d) rn2Var.e;
                Activity activity = (Activity) rn2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    w3dVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                w3dVar.a();
                                break;
                            }
                        } else {
                            rn2Var.C();
                            break;
                        }
                    } else {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = pl.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                rn2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            ef4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    ef4.g(e3, true);
                }
                break;
        }
    }
}

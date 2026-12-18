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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i40 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i40(Object obj, byte b) {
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
                s5a s5aVar = (s5a) obj;
                d3e.a.b(i == 0 ? w40.a : w40.b);
                ((j40) s5aVar.c).g(1);
                break;
            case 1:
                bp3 bp3Var = (bp3) obj;
                if (i != 0) {
                    if (i == 1 && bp3Var.i0 != null) {
                        while (true) {
                            ap3[] ap3VarArr = bp3Var.i0;
                            if (i2 >= ap3VarArr.length) {
                                break;
                            } else {
                                ap3 ap3Var = ap3VarArr[i2];
                                if (ap3Var.s == 0 && ap3Var.getVisibility() == 0) {
                                    yk3 u3 = bp3.u3(bp3Var.i0[i2]);
                                    xo3 xo3Var = bp3Var.i0[i2].a;
                                    int i4 = xo3.G3;
                                    xo3Var.J1(true, u3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    sr7 messagesStorage = bp3Var.getMessagesStorage();
                    messagesStorage.a.b(new lp7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                tt6 tt6Var = (tt6) obj;
                if (i != 0) {
                    ProfileActivity.E3(tt6Var.k0.getParentActivity(), false);
                    break;
                } else {
                    g31.a = !g31.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", g31.a).commit();
                    d51.b0(tt6Var.k0).Q(R.raw.chats_infotip, 36, g31.a ? "Logs enabled." : "Logs disabled.").j();
                    if (g31.a) {
                        wz8.r(a.s, new StringBuilder("app start time = "));
                        try {
                            pj4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                lg8 lg8Var = (lg8) obj;
                if (i != 0) {
                    if (i == 1) {
                        lg8Var.x = "female";
                        lg8Var.c0[4].setText(on6.M0(2131747175, null));
                        break;
                    }
                } else {
                    lg8Var.x = "male";
                    lg8Var.c0[4].setText(on6.M0(2131747114, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                pp2 pp2Var = (pp2) obj;
                dhd dhdVar = (dhd) pp2Var.e;
                Activity activity = (Activity) pp2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    dhdVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                dhdVar.a();
                                break;
                            }
                        } else {
                            pp2Var.D();
                            break;
                        }
                    } else {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = cm.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                pp2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    pj4.g(e3, true);
                }
                break;
        }
    }
}

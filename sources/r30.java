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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r30 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        int i2 = 0;
        byte b2 = 2;
        int i3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                cs9 cs9Var = (cs9) obj;
                cs9Var.getClass();
                zkd.c.b(i == 0 ? e40.a : e40.b);
                ((s30) cs9Var.c).g(2);
                break;
            case 1:
                bl3 bl3Var = (bl3) obj;
                if (i != 0) {
                    if (i == 1 && bl3Var.f0 != null) {
                        while (true) {
                            al3[] al3VarArr = bl3Var.f0;
                            if (i2 >= al3VarArr.length) {
                                break;
                            } else {
                                al3 al3Var = al3VarArr[i2];
                                if (al3Var.s == 0 && al3Var.getVisibility() == 0) {
                                    xg3 n3 = bl3.n3(bl3Var.f0[i2]);
                                    xk3 xk3Var = bl3Var.f0[i2].a;
                                    int i4 = xk3.C3;
                                    xk3Var.E1(true, n3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    nh7 messagesStorage = bl3Var.getMessagesStorage();
                    messagesStorage.a.c(new ff7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                qj6 qj6Var = (qj6) obj;
                if (i != 0) {
                    ProfileActivity.p3(qj6Var.h0.getParentActivity(), false);
                    break;
                } else {
                    f21.a = !f21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", f21.a).commit();
                    d41.b0(qj6Var.h0).Q(R.raw.chats_infotip, 36, f21.a ? "Logs enabled." : "Logs disabled.").j();
                    if (f21.a) {
                        um8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            fd4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            fd4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                j38 j38Var = (j38) obj;
                if (i != 0) {
                    if (i == 1) {
                        j38Var.x = "female";
                        j38Var.Z[4].setText(nd6.M0(2131747264, null));
                        break;
                    }
                } else {
                    j38Var.x = "male";
                    j38Var.Z[4].setText(nd6.M0(2131747203, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                hn2 hn2Var = (hn2) obj;
                vyc vycVar = (vyc) hn2Var.e;
                Activity activity = (Activity) hn2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    vycVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                vycVar.a();
                                break;
                            }
                        } else {
                            hn2Var.C();
                            break;
                        }
                    } else {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File q0 = hm.q0(null, false);
                            if (q0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", q0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(q0));
                                }
                                hn2Var.b = q0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    fd4.g(e3, true);
                }
                break;
        }
    }
}

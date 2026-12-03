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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o30 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o30(Object obj, byte b) {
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
                tu9 tu9Var = (tu9) obj;
                tu9Var.getClass();
                kod.c.b(i == 0 ? b40.a : b40.b);
                ((p30) tu9Var.c).g(2);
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
                                    nl3Var.J1(true, n3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    oj7 messagesStorage = rl3Var.getMessagesStorage();
                    messagesStorage.a.c(new dh7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                ql6 ql6Var = (ql6) obj;
                if (i != 0) {
                    ProfileActivity.m3(ql6Var.h0.getParentActivity(), false);
                    break;
                } else {
                    d21.a = !d21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", d21.a).commit();
                    b41.b0(ql6Var.h0).Q(R.raw.chats_infotip, 36, d21.a ? "Logs enabled." : "Logs disabled.").j();
                    if (d21.a) {
                        np8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            ue4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            ue4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                a68 a68Var = (a68) obj;
                if (i != 0) {
                    if (i == 1) {
                        a68Var.x = "female";
                        a68Var.Z[4].setText(of6.M0(2131747283, null));
                        break;
                    }
                } else {
                    a68Var.x = "male";
                    a68Var.Z[4].setText(of6.M0(2131747222, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                rn2 rn2Var = (rn2) obj;
                f2d f2dVar = (f2d) rn2Var.e;
                Activity activity = (Activity) rn2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    f2dVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                f2dVar.a();
                                break;
                            }
                        } else {
                            rn2Var.B();
                            break;
                        }
                    } else {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = ol.r0(null, false);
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
                            ue4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    ue4.g(e3, true);
                }
                break;
        }
    }
}

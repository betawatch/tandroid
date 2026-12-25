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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class j50 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j50(Object obj, byte b) {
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
                g6a g6aVar = (g6a) obj;
                n4e.a.b(i == 0 ? w50.a : w50.b);
                ((k50) g6aVar.c).g(1);
                break;
            case 1:
                eq3 eq3Var = (eq3) obj;
                if (i != 0) {
                    if (i == 1 && eq3Var.i0 != null) {
                        while (true) {
                            dq3[] dq3VarArr = eq3Var.i0;
                            if (i2 >= dq3VarArr.length) {
                                break;
                            } else {
                                dq3 dq3Var = dq3VarArr[i2];
                                if (dq3Var.s == 0 && dq3Var.getVisibility() == 0) {
                                    am3 u3 = eq3.u3(eq3Var.i0[i2]);
                                    aq3 aq3Var = eq3Var.i0[i2].a;
                                    int i4 = aq3.F3;
                                    aq3Var.L1(true, u3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    qs7 messagesStorage = eq3Var.getMessagesStorage();
                    messagesStorage.a.b(new jq7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                av6 av6Var = (av6) obj;
                if (i != 0) {
                    ProfileActivity.J3(av6Var.m0.getParentActivity(), false);
                    break;
                } else {
                    e41.a = !e41.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", e41.a).commit();
                    b61.b0(av6Var.m0).Q(R.raw.chats_infotip, 36, e41.a ? "Logs enabled." : "Logs disabled.").j();
                    if (e41.a) {
                        k09.r(a.s, new StringBuilder("app start time = "));
                        try {
                            rk4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                wg8 wg8Var = (wg8) obj;
                if (i != 0) {
                    if (i == 1) {
                        wg8Var.x = "female";
                        wg8Var.c0[4].setText(uo6.M0(2131747134, null));
                        break;
                    }
                } else {
                    wg8Var.x = "male";
                    wg8Var.c0[4].setText(uo6.M0(2131747073, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                pq2 pq2Var = (pq2) obj;
                jid jidVar = (jid) pq2Var.e;
                Activity activity = (Activity) pq2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    jidVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                jidVar.a();
                                break;
                            }
                        } else {
                            pq2Var.D();
                            break;
                        }
                    } else {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = cn.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                pq2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
                break;
        }
    }
}

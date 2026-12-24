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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                g7a g7aVar = (g7a) obj;
                s5e.a.b(i == 0 ? w50.a : w50.b);
                ((k50) g7aVar.c).g(1);
                break;
            case 1:
                gq3 gq3Var = (gq3) obj;
                if (i != 0) {
                    if (i == 1 && gq3Var.i0 != null) {
                        while (true) {
                            fq3[] fq3VarArr = gq3Var.i0;
                            if (i2 >= fq3VarArr.length) {
                                break;
                            } else {
                                fq3 fq3Var = fq3VarArr[i2];
                                if (fq3Var.s == 0 && fq3Var.getVisibility() == 0) {
                                    cm3 u3 = gq3.u3(gq3Var.i0[i2]);
                                    cq3 cq3Var = gq3Var.i0[i2].a;
                                    int i4 = cq3.F3;
                                    cq3Var.K1(true, u3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    et7 messagesStorage = gq3Var.getMessagesStorage();
                    messagesStorage.a.b(new wq7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                dv6 dv6Var = (dv6) obj;
                if (i != 0) {
                    ProfileActivity.J3(dv6Var.m0.getParentActivity(), false);
                    break;
                } else {
                    g41.a = !g41.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", g41.a).commit();
                    d61.b0(dv6Var.m0).Q(R.raw.chats_infotip, 36, g41.a ? "Logs enabled." : "Logs disabled.").j();
                    if (g41.a) {
                        j19.r(a.s, new StringBuilder("app start time = "));
                        try {
                            tk4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                wh8 wh8Var = (wh8) obj;
                if (i != 0) {
                    if (i == 1) {
                        wh8Var.x = "female";
                        wh8Var.c0[4].setText(xo6.M0(2131747131, null));
                        break;
                    }
                } else {
                    wh8Var.x = "male";
                    wh8Var.c0[4].setText(xo6.M0(2131747070, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                rq2 rq2Var = (rq2) obj;
                sjd sjdVar = (sjd) rq2Var.e;
                Activity activity = (Activity) rq2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    sjdVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                sjdVar.a();
                                break;
                            }
                        } else {
                            rq2Var.D();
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
                                rq2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            tk4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    tk4.g(e3, true);
                }
                break;
        }
    }
}

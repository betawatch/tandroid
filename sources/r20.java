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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r20 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r20(Object obj, byte b) {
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
                ur9 ur9Var = (ur9) obj;
                ur9Var.getClass();
                mkd.c.b(i == 0 ? e30.a : e30.b);
                ((s20) ur9Var.c).g(2);
                break;
            case 1:
                dk3 dk3Var = (dk3) obj;
                if (i != 0) {
                    if (i == 1 && dk3Var.f0 != null) {
                        while (true) {
                            ck3[] ck3VarArr = dk3Var.f0;
                            if (i2 >= ck3VarArr.length) {
                                break;
                            } else {
                                ck3 ck3Var = ck3VarArr[i2];
                                if (ck3Var.s == 0 && ck3Var.getVisibility() == 0) {
                                    xf3 m3 = dk3.m3(dk3Var.f0[i2]);
                                    zj3 zj3Var = dk3Var.f0[i2].a;
                                    int i4 = zj3.C3;
                                    zj3Var.F1(true, m3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    rg7 messagesStorage = dk3Var.getMessagesStorage();
                    messagesStorage.a.c(new je7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                ui6 ui6Var = (ui6) obj;
                if (i != 0) {
                    ProfileActivity.l3(ui6Var.h0.getParentActivity(), false);
                    break;
                } else {
                    g11.a = !g11.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", g11.a).commit();
                    e31.b0(ui6Var.h0).Q(R.raw.chats_infotip, 36, g11.a ? "Logs enabled." : "Logs disabled.").j();
                    if (g11.a) {
                        km8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            yc4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                z28 z28Var = (z28) obj;
                if (i != 0) {
                    if (i == 1) {
                        z28Var.x = "female";
                        z28Var.Z[4].setText(sc6.M0(2131747288, null));
                        break;
                    }
                } else {
                    z28Var.x = "male";
                    z28Var.Z[4].setText(sc6.M0(2131747227, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                jm2 jm2Var = (jm2) obj;
                lyc lycVar = (lyc) jm2Var.e;
                Activity activity = (Activity) jm2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    lycVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                lycVar.a();
                                break;
                            }
                        } else {
                            jm2Var.C();
                            break;
                        }
                    } else {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = gl.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                jm2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
                break;
        }
    }
}

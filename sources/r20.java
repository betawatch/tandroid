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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                bt9 bt9Var = (bt9) obj;
                bt9Var.getClass();
                gmd.c.b(i == 0 ? e30.a : e30.b);
                ((s20) bt9Var.c).g(2);
                break;
            case 1:
                gk3 gk3Var = (gk3) obj;
                if (i != 0) {
                    if (i == 1 && gk3Var.f0 != null) {
                        while (true) {
                            fk3[] fk3VarArr = gk3Var.f0;
                            if (i2 >= fk3VarArr.length) {
                                break;
                            } else {
                                fk3 fk3Var = fk3VarArr[i2];
                                if (fk3Var.s == 0 && fk3Var.getVisibility() == 0) {
                                    ag3 m3 = gk3.m3(gk3Var.f0[i2]);
                                    ck3 ck3Var = gk3Var.f0[i2].a;
                                    int i4 = ck3.C3;
                                    ck3Var.F1(true, m3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    uh7 messagesStorage = gk3Var.getMessagesStorage();
                    messagesStorage.a.c(new lf7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                zj6 zj6Var = (zj6) obj;
                if (i != 0) {
                    ProfileActivity.l3(zj6Var.h0.getParentActivity(), false);
                    break;
                } else {
                    g11.a = !g11.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", g11.a).commit();
                    e31.b0(zj6Var.h0).Q(R.raw.chats_infotip, 36, g11.a ? "Logs enabled." : "Logs disabled.").j();
                    if (g11.a) {
                        tn8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            ed4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                g48 g48Var = (g48) obj;
                if (i != 0) {
                    if (i == 1) {
                        g48Var.x = "female";
                        g48Var.Z[4].setText(xd6.M0(2131747288, null));
                        break;
                    }
                } else {
                    g48Var.x = "male";
                    g48Var.Z[4].setText(xd6.M0(2131747227, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                km2 km2Var = (km2) obj;
                d0d d0dVar = (d0d) km2Var.e;
                Activity activity = (Activity) km2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    d0dVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                d0dVar.a();
                                break;
                            }
                        } else {
                            km2Var.C();
                            break;
                        }
                    } else {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = hl.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                km2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            ed4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    ed4.g(e3, true);
                }
                break;
        }
    }
}

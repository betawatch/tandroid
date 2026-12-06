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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class u30 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u30(Object obj, byte b) {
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
                mw9 mw9Var = (mw9) obj;
                mw9Var.getClass();
                eqd.b.b(i == 0 ? h40.a : h40.b);
                ((v30) mw9Var.c).g(2);
                break;
            case 1:
                xl3 xl3Var = (xl3) obj;
                if (i != 0) {
                    if (i == 1 && xl3Var.f0 != null) {
                        while (true) {
                            wl3[] wl3VarArr = xl3Var.f0;
                            if (i2 >= wl3VarArr.length) {
                                break;
                            } else {
                                wl3 wl3Var = wl3VarArr[i2];
                                if (wl3Var.s == 0 && wl3Var.getVisibility() == 0) {
                                    sh3 m3 = xl3.m3(xl3Var.f0[i2]);
                                    tl3 tl3Var = xl3Var.f0[i2].a;
                                    int i4 = tl3.D3;
                                    tl3Var.J1(true, m3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    gk7 messagesStorage = xl3Var.getMessagesStorage();
                    messagesStorage.a.b(new vh7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                hm6 hm6Var = (hm6) obj;
                if (i != 0) {
                    ProfileActivity.w3(hm6Var.h0.getParentActivity(), false);
                    break;
                } else {
                    j21.a = !j21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", j21.a).commit();
                    h41.b0(hm6Var.h0).Q(R.raw.chats_infotip, 36, j21.a ? "Logs enabled." : "Logs disabled.").j();
                    if (j21.a) {
                        er8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            if4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            if4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                r78 r78Var = (r78) obj;
                if (i != 0) {
                    if (i == 1) {
                        r78Var.x = "female";
                        r78Var.Z[4].setText(fg6.M0(2131747244, null));
                        break;
                    }
                } else {
                    r78Var.x = "male";
                    r78Var.Z[4].setText(fg6.M0(2131747183, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                vn2 vn2Var = (vn2) obj;
                d4d d4dVar = (d4d) vn2Var.e;
                Activity activity = (Activity) vn2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    d4dVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                d4dVar.a();
                                break;
                            }
                        } else {
                            vn2Var.C();
                            break;
                        }
                    } else {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = ul.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                vn2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            if4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    if4.g(e3, true);
                }
                break;
        }
    }
}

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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                z5a z5aVar = (z5a) obj;
                pnf.a.b(i == 0 ? u50.a : u50.b);
                ((i50) z5aVar.c).g(1);
                break;
            case 1:
                yp3 yp3Var = (yp3) obj;
                if (i != 0) {
                    if (i == 1 && yp3Var.i0 != null) {
                        while (true) {
                            xp3[] xp3VarArr = yp3Var.i0;
                            if (i2 >= xp3VarArr.length) {
                                break;
                            } else {
                                xp3 xp3Var = xp3VarArr[i2];
                                if (xp3Var.s == 0 && xp3Var.getVisibility() == 0) {
                                    ul3 u3 = yp3.u3(yp3Var.i0[i2]);
                                    up3 up3Var = yp3Var.i0[i2].a;
                                    int i4 = up3.F3;
                                    up3Var.L1(true, u3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    ms7 messagesStorage = yp3Var.getMessagesStorage();
                    messagesStorage.a.b(new dq7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                uu6 uu6Var = (uu6) obj;
                if (i != 0) {
                    ProfileActivity.J3(uu6Var.m0.getParentActivity(), false);
                    break;
                } else {
                    z31.a = !z31.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", z31.a).commit();
                    w51.b0(uu6Var.m0).Q(R.raw.chats_infotip, 36, z31.a ? "Logs enabled." : "Logs disabled.").j();
                    if (z31.a) {
                        g09.r(a.s, new StringBuilder("app start time = "));
                        try {
                            lk4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            lk4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                rg8 rg8Var = (rg8) obj;
                if (i != 0) {
                    if (i == 1) {
                        rg8Var.x = "female";
                        rg8Var.c0[4].setText(oo6.M0(2131747134, null));
                        break;
                    }
                } else {
                    rg8Var.x = "male";
                    rg8Var.c0[4].setText(oo6.M0(2131747073, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                iq2 iq2Var = (iq2) obj;
                k1f k1fVar = (k1f) iq2Var.e;
                Activity activity = (Activity) iq2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    k1fVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                k1fVar.a();
                                break;
                            }
                        } else {
                            iq2Var.B();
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
                                iq2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            lk4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    lk4.g(e3, true);
                }
                break;
        }
    }
}

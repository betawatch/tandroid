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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n40 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n40(Object obj, byte b) {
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
                lt9 lt9Var = (lt9) obj;
                vqg.a.b(i == 0 ? a50.a : a50.b);
                ((o40) lt9Var.c).g(1);
                break;
            case 1:
                jl3 jl3Var = (jl3) obj;
                if (i != 0) {
                    if (i == 1 && jl3Var.i0 != null) {
                        while (true) {
                            il3[] il3VarArr = jl3Var.i0;
                            if (i2 >= il3VarArr.length) {
                                break;
                            } else {
                                il3 il3Var = il3VarArr[i2];
                                if (il3Var.s == 0 && il3Var.getVisibility() == 0) {
                                    hh3 u3 = jl3.u3(jl3Var.i0[i2]);
                                    fl3 fl3Var = jl3Var.i0[i2].a;
                                    int i4 = fl3.F3;
                                    fl3Var.L1(true, u3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    wi7 messagesStorage = jl3Var.getMessagesStorage();
                    messagesStorage.a.b(new mg7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                sl6 sl6Var = (sl6) obj;
                if (i != 0) {
                    ProfileActivity.J3(sl6Var.n0.getParentActivity(), false);
                    break;
                } else {
                    n21.a = !n21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", n21.a).commit();
                    j41.b0(sl6Var.n0).Q(R.raw.chats_infotip, 36, n21.a ? "Logs enabled." : "Logs disabled.").j();
                    if (n21.a) {
                        qp8.r(a.s, new StringBuilder("app start time = "));
                        try {
                            qe4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                x68 x68Var = (x68) obj;
                if (i != 0) {
                    if (i == 1) {
                        x68Var.x = "female";
                        x68Var.c0[4].setText(rf6.M0(2131747101, null));
                        break;
                    }
                } else {
                    x68Var.x = "male";
                    x68Var.c0[4].setText(rf6.M0(2131747040, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                hm2 hm2Var = (hm2) obj;
                y4g y4gVar = (y4g) hm2Var.e;
                Activity activity = (Activity) hm2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    y4gVar.h(null, null, false);
                                    break;
                                }
                            } else {
                                y4gVar.a();
                                break;
                            }
                        } else {
                            hm2Var.I();
                            break;
                        }
                    } else {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = pm.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                hm2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
                break;
        }
    }
}

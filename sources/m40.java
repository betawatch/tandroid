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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m40 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m40(Object obj, byte b) {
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
                cp9 cp9Var = (cp9) obj;
                oqg.a.b(i == 0 ? z40.a : z40.b);
                ((n40) cp9Var.c).g(1);
                break;
            case 1:
                dk3 dk3Var = (dk3) obj;
                if (i != 0) {
                    if (i == 1 && dk3Var.i0 != null) {
                        while (true) {
                            ck3[] ck3VarArr = dk3Var.i0;
                            if (i2 >= ck3VarArr.length) {
                                break;
                            } else {
                                ck3 ck3Var = ck3VarArr[i2];
                                if (ck3Var.s == 0 && ck3Var.getVisibility() == 0) {
                                    fg3 u3 = dk3.u3(dk3Var.i0[i2]);
                                    zj3 zj3Var = dk3Var.i0[i2].a;
                                    int i4 = zj3.F3;
                                    zj3Var.L1(true, u3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    hg7 messagesStorage = dk3Var.getMessagesStorage();
                    messagesStorage.a.b(new xd7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                oj6 oj6Var = (oj6) obj;
                if (i != 0) {
                    ProfileActivity.J3(oj6Var.n0.getParentActivity(), false);
                    break;
                } else {
                    i21.a = !i21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", i21.a).commit();
                    d41.b0(oj6Var.n0).Q(R.raw.chats_infotip, 36, i21.a ? "Logs enabled." : "Logs disabled.").j();
                    if (i21.a) {
                        qm8.r(a.s, new StringBuilder("app start time = "));
                        try {
                            xc4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            xc4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                i48 i48Var = (i48) obj;
                if (i != 0) {
                    if (i == 1) {
                        i48Var.x = "female";
                        i48Var.c0[4].setText(md6.M0(2131747101, null));
                        break;
                    }
                } else {
                    i48Var.x = "male";
                    i48Var.c0[4].setText(md6.M0(2131747040, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                ll2 ll2Var = (ll2) obj;
                w4g w4gVar = (w4g) ll2Var.e;
                Activity activity = (Activity) ll2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    w4gVar.g(null, null, false);
                                    break;
                                }
                            } else {
                                w4gVar.e();
                                break;
                            }
                        } else {
                            ll2Var.G();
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
                                ll2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    xc4.g(e3, true);
                }
                break;
        }
    }
}

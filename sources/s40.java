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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s40 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s40(Object obj, byte b) {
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
                px9 px9Var = (px9) obj;
                kfg.a.b(i == 0 ? f50.a : f50.b);
                ((t40) px9Var.c).g(1);
                break;
            case 1:
                zm3 zm3Var = (zm3) obj;
                if (i != 0) {
                    if (i == 1 && zm3Var.i0 != null) {
                        while (true) {
                            ym3[] ym3VarArr = zm3Var.i0;
                            if (i2 >= ym3VarArr.length) {
                                break;
                            } else {
                                ym3 ym3Var = ym3VarArr[i2];
                                if (ym3Var.s == 0 && ym3Var.getVisibility() == 0) {
                                    xi3 u3 = zm3.u3(zm3Var.i0[i2]);
                                    vm3 vm3Var = zm3Var.i0[i2].a;
                                    int i4 = vm3.F3;
                                    vm3Var.L1(true, u3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    xl7 messagesStorage = zm3Var.getMessagesStorage();
                    messagesStorage.a.b(new nj7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                oo6 oo6Var = (oo6) obj;
                if (i != 0) {
                    ProfileActivity.J3(oo6Var.m0.getParentActivity(), false);
                    break;
                } else {
                    y21.a = !y21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", y21.a).commit();
                    u41.b0(oo6Var.m0).Q(R.raw.chats_infotip, 36, y21.a ? "Logs enabled." : "Logs disabled.").j();
                    if (y21.a) {
                        vs8.r(a.s, new StringBuilder("app start time = "));
                        try {
                            tg4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                u98 u98Var = (u98) obj;
                if (i != 0) {
                    if (i == 1) {
                        u98Var.x = "female";
                        u98Var.c0[4].setText(ki6.M0(2131747134, null));
                        break;
                    }
                } else {
                    u98Var.x = "male";
                    u98Var.c0[4].setText(ki6.M0(2131747073, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                un2 un2Var = (un2) obj;
                ktf ktfVar = (ktf) un2Var.e;
                Activity activity = (Activity) un2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    ktfVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                ktfVar.a();
                                break;
                            }
                        } else {
                            un2Var.F();
                            break;
                        }
                    } else {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = nm.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                un2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                break;
        }
    }
}

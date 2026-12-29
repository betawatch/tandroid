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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                jz9 jz9Var = (jz9) obj;
                djg.a.b(i == 0 ? f50.a : f50.b);
                ((t40) jz9Var.c).g(1);
                break;
            case 1:
                an3 an3Var = (an3) obj;
                if (i != 0) {
                    if (i == 1 && an3Var.i0 != null) {
                        while (true) {
                            zm3[] zm3VarArr = an3Var.i0;
                            if (i2 >= zm3VarArr.length) {
                                break;
                            } else {
                                zm3 zm3Var = zm3VarArr[i2];
                                if (zm3Var.s == 0 && zm3Var.getVisibility() == 0) {
                                    yi3 u3 = an3.u3(an3Var.i0[i2]);
                                    wm3 wm3Var = an3Var.i0[i2].a;
                                    int i4 = wm3.F3;
                                    wm3Var.L1(true, u3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    cn7 messagesStorage = an3Var.getMessagesStorage();
                    messagesStorage.a.b(new tk7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                jp6 jp6Var = (jp6) obj;
                if (i != 0) {
                    ProfileActivity.J3(jp6Var.m0.getParentActivity(), false);
                    break;
                } else {
                    z21.a = !z21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", z21.a).commit();
                    v41.b0(jp6Var.m0).Q(R.raw.chats_infotip, 36, z21.a ? "Logs enabled." : "Logs disabled.").j();
                    if (z21.a) {
                        nu8.r(a.s, new StringBuilder("app start time = "));
                        try {
                            ug4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                mb8 mb8Var = (mb8) obj;
                if (i != 0) {
                    if (i == 1) {
                        mb8Var.x = "female";
                        mb8Var.c0[4].setText(fj6.M0(2131747101, null));
                        break;
                    }
                } else {
                    mb8Var.x = "male";
                    mb8Var.c0[4].setText(fj6.M0(2131747040, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                vn2 vn2Var = (vn2) obj;
                fxf fxfVar = (fxf) vn2Var.e;
                Activity activity = (Activity) vn2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    fxfVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                fxfVar.a();
                                break;
                            }
                        } else {
                            vn2Var.F();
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
                                vn2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
                break;
        }
    }
}

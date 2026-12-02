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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b30 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b30(Object obj, byte b) {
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
                eu9 eu9Var = (eu9) obj;
                eu9Var.getClass();
                lnd.c.b(i == 0 ? o30.a : o30.b);
                ((c30) eu9Var.c).g(2);
                break;
            case 1:
                yk3 yk3Var = (yk3) obj;
                if (i != 0) {
                    if (i == 1 && yk3Var.f0 != null) {
                        while (true) {
                            xk3[] xk3VarArr = yk3Var.f0;
                            if (i2 >= xk3VarArr.length) {
                                break;
                            } else {
                                xk3 xk3Var = xk3VarArr[i2];
                                if (xk3Var.s == 0 && xk3Var.getVisibility() == 0) {
                                    tg3 n3 = yk3.n3(yk3Var.f0[i2]);
                                    uk3 uk3Var = yk3Var.f0[i2].a;
                                    int i4 = uk3.C3;
                                    uk3Var.I1(true, n3);
                                }
                                i2++;
                            }
                        }
                    }
                } else {
                    vi7 messagesStorage = yk3Var.getMessagesStorage();
                    messagesStorage.a.c(new kg7(messagesStorage, i3, b2));
                    break;
                }
                break;
            case 2:
                wk6 wk6Var = (wk6) obj;
                if (i != 0) {
                    ProfileActivity.m3(wk6Var.h0.getParentActivity(), false);
                    break;
                } else {
                    r11.a = !r11.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", r11.a).commit();
                    p31.b0(wk6Var.h0).Q(R.raw.chats_infotip, 36, r11.a ? "Logs enabled." : "Logs disabled.").j();
                    if (r11.a) {
                        zo8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            zd4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            break;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 3:
                l58 l58Var = (l58) obj;
                if (i != 0) {
                    if (i == 1) {
                        l58Var.x = "female";
                        l58Var.Z[4].setText(ue6.M0(2131747283, null));
                        break;
                    }
                } else {
                    l58Var.x = "male";
                    l58Var.Z[4].setText(ue6.M0(2131747222, null));
                    break;
                }
                break;
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                break;
            default:
                dn2 dn2Var = (dn2) obj;
                h1d h1dVar = (h1d) dn2Var.e;
                Activity activity = (Activity) dn2Var.c;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    h1dVar.b(null, null, false);
                                    break;
                                }
                            } else {
                                h1dVar.a();
                                break;
                            }
                        } else {
                            dn2Var.C();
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
                                dn2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            break;
                        } catch (Exception e2) {
                            zd4.g(e2, true);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    zd4.g(e3, true);
                }
                break;
        }
    }
}

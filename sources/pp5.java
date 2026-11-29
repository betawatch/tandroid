// default package

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
import org.telegram.ui.g0;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp5 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pp5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        e eVar;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                up5 up5Var = (up5) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue == 0) {
                    up5Var.l();
                    break;
                } else if (intValue == 1) {
                    up5Var.m();
                    break;
                } else if (intValue == 2) {
                    up5Var.q();
                    break;
                } else if (intValue == 3) {
                    runnable.run();
                    break;
                } else if (intValue == 4 && (eVar = up5Var.a) != null && eVar.getParentActivity() != null) {
                    try {
                        if (up5Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                            File s0 = hm.s0(false);
                            if (s0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    Activity parentActivity = up5Var.a.getParentActivity();
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", s0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(s0));
                                }
                                intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                                intent.putExtra("android.intent.extras.LENS_FACING_FRONT", 1);
                                intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
                                intent.putExtra("android.intent.extra.durationLimit", 10);
                                up5Var.f = s0.getAbsolutePath();
                            }
                            up5Var.a.startActivityForResult(intent, 15);
                            break;
                        } else {
                            up5Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                            break;
                        }
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                f0 f0Var = (f0) obj3;
                zqb zqbVar = (zqb) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3 && themeActivity.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                                    String M0 = nd6.M0(2131751417, "DeleteThemeTitle");
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.S = M0;
                                    ieVar.U = nd6.M0(2131751418, "DeleteThemeAlert");
                                    alertDialog$Builder.j(nd6.M0(2131751531, "Delete"), new w68((Object) f0Var, (Object) g0Var, (Object) zqbVar, (byte) 17));
                                    alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
                                    themeActivity.showDialog(ieVar);
                                    TextView textView = (TextView) ieVar.c(-1);
                                    if (textView != null) {
                                        asb.X(textView, brb.q7, null);
                                        break;
                                    }
                                }
                            } else {
                                themeActivity.presentFragment(new aub(zqbVar.b, zqbVar, false));
                                break;
                            }
                        } else if (zqbVar.r != null) {
                            String str = "https://" + themeActivity.getMessagesController().N2 + "/addtheme/" + zqbVar.r.slug;
                            themeActivity.showDialog(new dha(themeActivity.getParentActivity(), null, str, false, str, false, null));
                            break;
                        } else {
                            themeActivity.getMessagesController().K4(zqbVar.b, zqbVar);
                            op7.e().k(op7.v4, zqbVar.b, zqbVar);
                            break;
                        }
                    } else {
                        jk.T(themeActivity, i == 1 ? 2 : 1, zqbVar.b, zqbVar);
                        break;
                    }
                }
                break;
        }
    }
}

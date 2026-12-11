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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt5 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gt5(Object obj, Object obj2, Object obj3, byte b) {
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
                lt5 lt5Var = (lt5) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue == 0) {
                    lt5Var.l();
                    break;
                } else if (intValue == 1) {
                    lt5Var.m();
                    break;
                } else if (intValue == 2) {
                    lt5Var.q();
                    break;
                } else if (intValue == 3) {
                    runnable.run();
                    break;
                } else if (intValue == 4 && (eVar = lt5Var.a) != null && eVar.getParentActivity() != null) {
                    try {
                        if (lt5Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                            File t0 = am.t0(false);
                            if (t0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    Activity parentActivity = lt5Var.a.getParentActivity();
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", t0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(t0));
                                }
                                intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                                intent.putExtra("android.intent.extras.LENS_FACING_FRONT", 1);
                                intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
                                intent.putExtra("android.intent.extra.durationLimit", 10);
                                lt5Var.f = t0.getAbsolutePath();
                            }
                            lt5Var.a.startActivityForResult(intent, 15);
                            break;
                        } else {
                            lt5Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                            break;
                        }
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                f0 f0Var = (f0) obj3;
                hwb hwbVar = (hwb) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3 && themeActivity.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                                    String M0 = jh6.M0(2131751443, "DeleteThemeTitle");
                                    ce ceVar = alertDialog$Builder.a;
                                    ceVar.S = M0;
                                    ceVar.U = jh6.M0(2131751444, "DeleteThemeAlert");
                                    alertDialog$Builder.j(jh6.M0(2131751557, "Delete"), new zb8((Object) f0Var, (Object) g0Var, (Object) hwbVar, (byte) 17));
                                    alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
                                    themeActivity.showDialog(ceVar);
                                    TextView textView = (TextView) ceVar.d(-1);
                                    if (textView != null) {
                                        hxb.X(textView, jwb.q7, null);
                                        break;
                                    }
                                }
                            } else {
                                themeActivity.presentFragment(new hzb(hwbVar.b, hwbVar, false));
                                break;
                            }
                        } else if (hwbVar.r != null) {
                            String str = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + hwbVar.r.slug;
                            themeActivity.showDialog(new gma(themeActivity.getParentActivity(), null, str, false, str, false, null));
                            break;
                        } else {
                            themeActivity.getMessagesController().K4(hwbVar.b, hwbVar);
                            ru7.e().k(ru7.x4, hwbVar.b, hwbVar);
                            break;
                        }
                    } else {
                        ck.T(themeActivity, i == 1 ? 2 : 1, hwbVar.b, hwbVar);
                        break;
                    }
                }
                break;
        }
    }
}

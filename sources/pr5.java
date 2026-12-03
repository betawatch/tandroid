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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pr5 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pr5(Object obj, Object obj2, Object obj3, byte b) {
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
                ur5 ur5Var = (ur5) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue == 0) {
                    ur5Var.l();
                    break;
                } else if (intValue == 1) {
                    ur5Var.m();
                    break;
                } else if (intValue == 2) {
                    ur5Var.q();
                    break;
                } else if (intValue == 3) {
                    runnable.run();
                    break;
                } else if (intValue == 4 && (eVar = ur5Var.a) != null && eVar.getParentActivity() != null) {
                    try {
                        if (ur5Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                            File t0 = pl.t0(false);
                            if (t0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    Activity parentActivity = ur5Var.a.getParentActivity();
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
                                ur5Var.f = t0.getAbsolutePath();
                            }
                            ur5Var.a.startActivityForResult(intent, 15);
                            break;
                        } else {
                            ur5Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                            break;
                        }
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                f0 f0Var = (f0) obj3;
                utb utbVar = (utb) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3 && themeActivity.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                                    String M0 = qf6.M0(2131751441, "DeleteThemeTitle");
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M0;
                                    qdVar.U = qf6.M0(2131751442, "DeleteThemeAlert");
                                    alertDialog$Builder.j(qf6.M0(2131751555, "Delete"), new o98((Object) f0Var, (Object) g0Var, (Object) utbVar, (byte) 17));
                                    alertDialog$Builder.g(qf6.M0(2131752562, "Cancel"), null);
                                    themeActivity.showDialog(qdVar);
                                    TextView textView = (TextView) qdVar.c(-1);
                                    if (textView != null) {
                                        uub.X(textView, wtb.q7, null);
                                        break;
                                    }
                                }
                            } else {
                                themeActivity.presentFragment(new uwb(utbVar.b, utbVar, false));
                                break;
                            }
                        } else if (utbVar.r != null) {
                            String str = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + utbVar.r.slug;
                            themeActivity.showDialog(new zja(themeActivity.getParentActivity(), null, str, false, str, false, null));
                            break;
                        } else {
                            themeActivity.getMessagesController().K4(utbVar.b, utbVar);
                            es7.e().k(es7.v4, utbVar.b, utbVar);
                            break;
                        }
                    } else {
                        rj.T(themeActivity, i == 1 ? 2 : 1, utbVar.b, utbVar);
                        break;
                    }
                }
                break;
        }
    }
}

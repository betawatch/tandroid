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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class az5 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ az5(Object obj, Object obj2, Object obj3, byte b) {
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
                fz5 fz5Var = (fz5) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue == 0) {
                    fz5Var.l();
                    break;
                } else if (intValue == 1) {
                    fz5Var.m();
                    break;
                } else if (intValue == 2) {
                    fz5Var.q();
                    break;
                } else if (intValue == 3) {
                    runnable.run();
                    break;
                } else if (intValue == 4 && (eVar = fz5Var.a) != null && eVar.getParentActivity() != null) {
                    try {
                        if (fz5Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                            File t0 = cm.t0(false);
                            if (t0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    Activity parentActivity = fz5Var.a.getParentActivity();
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
                                fz5Var.f = t0.getAbsolutePath();
                            }
                            fz5Var.a.startActivityForResult(intent, 15);
                            break;
                        } else {
                            fz5Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                            break;
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                f0 f0Var = (f0) obj3;
                h6c h6cVar = (h6c) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3 && themeActivity.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                                    String M0 = on6.M0(2131751443, "DeleteThemeTitle");
                                    ee eeVar = alertDialog$Builder.a;
                                    eeVar.V = M0;
                                    eeVar.X = on6.M0(2131751444, "DeleteThemeAlert");
                                    alertDialog$Builder.j(on6.M0(2131751557, "Delete"), new xj8((Object) f0Var, (Object) g0Var, (Object) h6cVar, (byte) 17));
                                    alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                                    themeActivity.showDialog(eeVar);
                                    TextView textView = (TextView) eeVar.d(-1);
                                    if (textView != null) {
                                        m7c.X(textView, j6c.k7, null);
                                        break;
                                    }
                                }
                            } else {
                                themeActivity.presentFragment(new o9c(h6cVar.b, h6cVar, false));
                                break;
                            }
                        } else if (h6cVar.r != null) {
                            String str = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + h6cVar.r.slug;
                            themeActivity.showDialog(new tva(themeActivity.getParentActivity(), null, str, false, str, false, null));
                            break;
                        } else {
                            themeActivity.getMessagesController().K4(h6cVar.b, h6cVar);
                            v18.e().k(v18.x4, h6cVar.b, h6cVar);
                            break;
                        }
                    } else {
                        ek.T(themeActivity, i == 1 ? 2 : 1, h6cVar.b, h6cVar);
                        break;
                    }
                }
                break;
        }
    }
}

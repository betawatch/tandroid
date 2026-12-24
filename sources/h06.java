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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h06 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h06(Object obj, Object obj2, Object obj3, byte b) {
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
                m06 m06Var = (m06) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue == 0) {
                    m06Var.l();
                    break;
                } else if (intValue == 1) {
                    m06Var.m();
                    break;
                } else if (intValue == 2) {
                    m06Var.q();
                    break;
                } else if (intValue == 3) {
                    runnable.run();
                    break;
                } else if (intValue == 4 && (eVar = m06Var.a) != null && eVar.getParentActivity() != null) {
                    try {
                        if (m06Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                            File t0 = cn.t0(false);
                            if (t0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    Activity parentActivity = m06Var.a.getParentActivity();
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
                                m06Var.f = t0.getAbsolutePath();
                            }
                            m06Var.a.startActivityForResult(intent, 15);
                            break;
                        } else {
                            m06Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                            break;
                        }
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                f0 f0Var = (f0) obj3;
                j8c j8cVar = (j8c) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3 && themeActivity.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                                    String M0 = xo6.M0(2131751407, "DeleteThemeTitle");
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = xo6.M0(2131751408, "DeleteThemeAlert");
                                    alertDialog$Builder.j(xo6.M0(2131751521, "Delete"), new kl8((Object) f0Var, (Object) g0Var, (Object) j8cVar, (byte) 17));
                                    alertDialog$Builder.g(xo6.M0(2131752532, "Cancel"), null);
                                    themeActivity.showDialog(efVar);
                                    TextView textView = (TextView) efVar.d(-1);
                                    if (textView != null) {
                                        n9c.X(textView, l8c.k7, null);
                                        break;
                                    }
                                }
                            } else {
                                themeActivity.presentFragment(new qbc(j8cVar.b, j8cVar, false));
                                break;
                            }
                        } else if (j8cVar.r != null) {
                            String str = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + j8cVar.r.slug;
                            themeActivity.showDialog(new jxa(themeActivity.getParentActivity(), null, str, false, str, false, null));
                            break;
                        } else {
                            themeActivity.getMessagesController().O4(j8cVar.b, j8cVar);
                            j38.e().k(j38.B4, j8cVar.b, j8cVar);
                            break;
                        }
                    } else {
                        el.T(themeActivity, i == 1 ? 2 : 1, j8cVar.b, j8cVar);
                        break;
                    }
                }
                break;
        }
    }
}

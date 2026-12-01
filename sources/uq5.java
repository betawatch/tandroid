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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uq5 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uq5(Object obj, Object obj2, Object obj3, byte b) {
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
                zq5 zq5Var = (zq5) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue == 0) {
                    zq5Var.l();
                    break;
                } else if (intValue == 1) {
                    zq5Var.m();
                    break;
                } else if (intValue == 2) {
                    zq5Var.q();
                    break;
                } else if (intValue == 3) {
                    runnable.run();
                    break;
                } else if (intValue == 4 && (eVar = zq5Var.a) != null && eVar.getParentActivity() != null) {
                    try {
                        if (zq5Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                            File t0 = gl.t0(false);
                            if (t0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    Activity parentActivity = zq5Var.a.getParentActivity();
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
                                zq5Var.f = t0.getAbsolutePath();
                            }
                            zq5Var.a.startActivityForResult(intent, 15);
                            break;
                        } else {
                            zq5Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                            break;
                        }
                    } catch (Exception e) {
                        ae4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                f0 f0Var = (f0) obj3;
                atb atbVar = (atb) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3 && themeActivity.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                                    String M0 = ve6.M0(2131751441, "DeleteThemeTitle");
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    hdVar.U = ve6.M0(2131751442, "DeleteThemeAlert");
                                    alertDialog$Builder.j(ve6.M0(2131751555, "Delete"), new x88((Object) f0Var, (Object) g0Var, (Object) atbVar, (byte) 17));
                                    alertDialog$Builder.g(ve6.M0(2131752562, "Cancel"), null);
                                    themeActivity.showDialog(hdVar);
                                    TextView textView = (TextView) hdVar.c(-1);
                                    if (textView != null) {
                                        aub.X(textView, ctb.q7, null);
                                        break;
                                    }
                                }
                            } else {
                                themeActivity.presentFragment(new awb(atbVar.b, atbVar, false));
                                break;
                            }
                        } else if (atbVar.r != null) {
                            String str = "https://" + themeActivity.getMessagesController().N2 + "/addtheme/" + atbVar.r.slug;
                            themeActivity.showDialog(new ija(themeActivity.getParentActivity(), null, str, false, str, false, null));
                            break;
                        } else {
                            themeActivity.getMessagesController().J4(atbVar.b, atbVar);
                            nr7.e().k(nr7.v4, atbVar.b, atbVar);
                            break;
                        }
                    } else {
                        ij.T(themeActivity, i == 1 ? 2 : 1, atbVar.b, atbVar);
                        break;
                    }
                }
                break;
        }
    }
}

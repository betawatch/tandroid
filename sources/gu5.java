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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu5 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gu5(Object obj, Object obj2, Object obj3, byte b) {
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
                lu5 lu5Var = (lu5) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue == 0) {
                    lu5Var.l();
                    break;
                } else if (intValue == 1) {
                    lu5Var.m();
                    break;
                } else if (intValue == 2) {
                    lu5Var.q();
                    break;
                } else if (intValue == 3) {
                    runnable.run();
                    break;
                } else if (intValue == 4 && (eVar = lu5Var.a) != null && eVar.getParentActivity() != null) {
                    try {
                        if (lu5Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                            File t0 = bm.t0(false);
                            if (t0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    Activity parentActivity = lu5Var.a.getParentActivity();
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
                                lu5Var.f = t0.getAbsolutePath();
                            }
                            lu5Var.a.startActivityForResult(intent, 15);
                            break;
                        } else {
                            lu5Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                            break;
                        }
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                f0 f0Var = (f0) obj3;
                eyb eybVar = (eyb) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3 && themeActivity.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                                    String M0 = ki6.M0(2131751443, "DeleteThemeTitle");
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = ki6.M0(2131751444, "DeleteThemeAlert");
                                    alertDialog$Builder.j(ki6.M0(2131751557, "Delete"), new hd8((Object) f0Var, (Object) g0Var, (Object) eybVar, (byte) 17));
                                    alertDialog$Builder.g(ki6.M0(2131752564, "Cancel"), null);
                                    themeActivity.showDialog(deVar);
                                    TextView textView = (TextView) deVar.d(-1);
                                    if (textView != null) {
                                        izb.X(textView, gyb.k7, null);
                                        break;
                                    }
                                }
                            } else {
                                themeActivity.presentFragment(new j1c(eybVar.b, eybVar, false));
                                break;
                            }
                        } else if (eybVar.r != null) {
                            String str = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + eybVar.r.slug;
                            themeActivity.showDialog(new wna(themeActivity.getParentActivity(), null, str, false, str, false, null));
                            break;
                        } else {
                            themeActivity.getMessagesController().K4(eybVar.b, eybVar);
                            uv7.e().k(uv7.x4, eybVar.b, eybVar);
                            break;
                        }
                    } else {
                        dk.T(themeActivity, i == 1 ? 2 : 1, eybVar.b, eybVar);
                        break;
                    }
                }
                break;
        }
    }
}

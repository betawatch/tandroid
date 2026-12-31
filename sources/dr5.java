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
import org.telegram.ui.c0;
import org.telegram.ui.d0;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class dr5 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dr5(Object obj, Object obj2, Object obj3, byte b) {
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
                hr5 hr5Var = (hr5) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue == 0) {
                    hr5Var.l();
                    break;
                } else if (intValue == 1) {
                    hr5Var.m();
                    break;
                } else if (intValue == 2) {
                    hr5Var.q();
                    break;
                } else if (intValue == 3) {
                    runnable.run();
                    break;
                } else if (intValue == 4 && (eVar = hr5Var.a) != null && eVar.getParentActivity() != null) {
                    try {
                        if (hr5Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                            File t0 = pm.t0(false);
                            if (t0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    Activity parentActivity = hr5Var.a.getParentActivity();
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
                                hr5Var.f = t0.getAbsolutePath();
                            }
                            hr5Var.a.startActivityForResult(intent, 15);
                            break;
                        } else {
                            hr5Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                            break;
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                c0 c0Var = (c0) obj3;
                yue yueVar = (yue) obj2;
                d0 d0Var = (d0) obj;
                ThemeActivity themeActivity = c0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3 && themeActivity.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                                    String M0 = rf6.M0(2131751407, "DeleteThemeTitle");
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = rf6.M0(2131751408, "DeleteThemeAlert");
                                    alertDialog$Builder.j(rf6.M0(2131751521, "Delete"), new da8((Object) c0Var, (Object) d0Var, (Object) yueVar, (byte) 17));
                                    alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
                                    themeActivity.showDialog(bfVar);
                                    TextView textView = (TextView) bfVar.d(-1);
                                    if (textView != null) {
                                        bwe.X(textView, ave.k7, null);
                                        break;
                                    }
                                }
                            } else {
                                themeActivity.presentFragment(new uxe(yueVar.b, yueVar, false));
                                break;
                            }
                        } else if (yueVar.r != null) {
                            String str = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + yueVar.r.slug;
                            themeActivity.showDialog(new bia(themeActivity.getParentActivity(), null, str, false, str, false, null));
                            break;
                        } else {
                            themeActivity.getMessagesController().O4(yueVar.b, yueVar);
                            ws7.e().k(ws7.B4, yueVar.b, yueVar);
                            break;
                        }
                    } else {
                        sk.T(themeActivity, i == 1 ? 2 : 1, yueVar.b, yueVar);
                        break;
                    }
                }
                break;
        }
    }
}

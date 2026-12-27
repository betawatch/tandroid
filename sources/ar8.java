// default package

import android.content.DialogInterface;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.t;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ShareActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ar8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        qj9 qj9Var;
        WeakReference weakReference;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) obj).T1 = null;
                break;
            case 1:
                j29 j29Var = (j29) obj;
                qg4 qg4Var = j29Var.l2;
                if (qg4Var != null) {
                    qg4Var.setDialogVisible(false);
                }
                j29Var.k2.setPaused(false);
                break;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.x0.g();
                qj9 qj9Var2 = privacyControlActivity.y0;
                if (!g) {
                    qj9Var2.L(86);
                    privacyControlActivity.z0.e.d();
                    break;
                } else {
                    qj9Var2.J(0, false, false);
                    break;
                }
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                boolean g2 = profileActivity.u0.g();
                qj9 qj9Var3 = profileActivity.Y;
                if (!g2) {
                    qj9Var3.L(86);
                    profileActivity.Z.L(86);
                    a69 a69Var = profileActivity.d0;
                    if (a69Var != null) {
                        x59 i = a69.i(14, a69Var.a);
                        if (i != null && (qj9Var = i.k) != null) {
                            qj9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    hod hodVar = profileActivity.Q2;
                    if (hodVar != null) {
                        hodVar.getImageView().d();
                        break;
                    }
                } else {
                    qj9Var3.J(0, false, false);
                    profileActivity.Z.J(0, false, false);
                    break;
                }
                break;
            case 4:
                an.x1((k72) obj);
                break;
            case 5:
                ((ey9) obj).S0 = null;
                break;
            case 6:
                an.x1((gea) obj);
                break;
            case 7:
                ((pja) obj).v(0.0f);
                break;
            case 8:
                ShareActivity shareActivity = (ShareActivity) obj;
                int i2 = ShareActivity.b;
                if (!shareActivity.isFinishing()) {
                    shareActivity.finish();
                }
                shareActivity.a = null;
                break;
            case 9:
                ((jbb) obj).run();
                break;
            case 10:
                ((ps9) obj).run();
                break;
            case 11:
                ewb ewbVar = (ewb) obj;
                if (dialogInterface == ewbVar.y0) {
                    ewbVar.y0 = null;
                    ewbVar.U();
                    break;
                }
                break;
            case 12:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                themeActivity.r = null;
                themeActivity.h = null;
                themeActivity.n = null;
                break;
            case 13:
                ThemeEditorView themeEditorView = ((t) obj).d;
                themeEditorView.n = null;
                if (themeEditorView.d != null) {
                    an.x3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
                    try {
                        themeEditorView.j.addView(themeEditorView.c, themeEditorView.i);
                        themeEditorView.e();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 14:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                twoStepVerificationActivity.getNotificationCenter().k(56, new Object[0]);
                twoStepVerificationActivity.finishFragment();
                break;
            case 15:
                rge rgeVar = (rge) obj;
                rgeVar.l = false;
                if (tge.b != null && (weakReference = tge.e) != null && weakReference.get() == rgeVar) {
                    tge.b.d = null;
                    break;
                }
                break;
            case 16:
                ((yqe) obj).x0.b();
                break;
            case 17:
                g8e g8eVar = (g8e) obj;
                if (g8eVar != null) {
                    g8eVar.run();
                    break;
                }
                break;
            case 18:
                TLRPC.User user = (TLRPC.User) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new c1f(user));
                    break;
                }
                break;
            default:
                c1f c1fVar = (c1f) obj;
                EditTextBoldCursor editTextBoldCursor = c1fVar.L;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    an.J3(c1fVar.L);
                    break;
                }
                break;
        }
    }
}

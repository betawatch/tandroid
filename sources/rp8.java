// default package

import android.content.DialogInterface;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rp8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        bi9 bi9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) obj).T1 = null;
                break;
            case 1:
                z09 z09Var = (z09) obj;
                tf4 tf4Var = z09Var.l2;
                if (tf4Var != null) {
                    tf4Var.setDialogVisible(false);
                }
                z09Var.k2.setPaused(false);
                break;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.x0.g();
                bi9 bi9Var2 = privacyControlActivity.y0;
                if (!g) {
                    bi9Var2.L(86);
                    privacyControlActivity.z0.e.d();
                    break;
                } else {
                    bi9Var2.J(0, false, false);
                    break;
                }
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.v7;
                boolean g2 = profileActivity.u0.g();
                bi9 bi9Var3 = profileActivity.Y;
                if (!g2) {
                    bi9Var3.L(86);
                    profileActivity.Z.L(86);
                    r49 r49Var = profileActivity.d0;
                    if (r49Var != null) {
                        o49 i = r49.i(14, r49Var.a);
                        if (i != null && (bi9Var = i.k) != null) {
                            bi9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    b3c b3cVar = profileActivity.Q2;
                    if (b3cVar != null) {
                        b3cVar.getImageView().d();
                        break;
                    }
                } else {
                    bi9Var3.J(0, false, false);
                    profileActivity.Z.J(0, false, false);
                    break;
                }
                break;
            case 4:
                cm.w1((u62) obj);
                break;
            case 5:
                ((tw9) obj).S0 = null;
                break;
            case 6:
                cm.w1((zca) obj);
                break;
            case 7:
                ((iia) obj).v(0.0f);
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
                ((gab) obj).run();
                break;
            case 10:
                ((dr9) obj).run();
                break;
            case 11:
                kub kubVar = (kub) obj;
                if (dialogInterface == kubVar.y0) {
                    kubVar.y0 = null;
                    kubVar.U();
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
                    cm.v3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                ((i5d) obj).x0.b();
                break;
            case 16:
                noc nocVar = (noc) obj;
                if (nocVar != null) {
                    nocVar.run();
                    break;
                }
                break;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new ffd(user));
                    break;
                }
                break;
            default:
                ffd ffdVar = (ffd) obj;
                EditTextBoldCursor editTextBoldCursor = ffdVar.L;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    cm.H3(ffdVar.L);
                    break;
                }
                break;
        }
    }
}

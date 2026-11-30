// default package

import android.content.DialogInterface;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ShareActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gn8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        j49 j49Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                on8 on8Var = (on8) obj;
                r94 r94Var = on8Var.m2;
                if (r94Var != null) {
                    r94Var.setDialogVisible(false);
                }
                on8Var.l2.setPaused(false);
                break;
            case 1:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                j49 j49Var2 = privacyControlActivity.v0;
                if (!g) {
                    j49Var2.K(86);
                    privacyControlActivity.w0.e.d();
                    break;
                } else {
                    j49Var2.I(0, false, false);
                    break;
                }
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                boolean g2 = profileActivity.r0.g();
                j49 j49Var3 = profileActivity.V;
                if (!g2) {
                    j49Var3.K(86);
                    profileActivity.W.K(86);
                    gr8 gr8Var = profileActivity.a0;
                    if (gr8Var != null) {
                        dr8 i = gr8.i(14, gr8Var.a);
                        if (i != null && (j49Var = i.k) != null) {
                            j49Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    hnb hnbVar = profileActivity.N2;
                    if (hnbVar != null) {
                        hnbVar.getImageView().d();
                        break;
                    }
                } else {
                    j49Var3.I(0, false, false);
                    profileActivity.W.I(0, false, false);
                    break;
                }
                break;
            case 3:
                gl.u1((k42) obj);
                break;
            case 4:
                ((gj9) obj).P0 = null;
                break;
            case 5:
                gl.u1((ty9) obj);
                break;
            case 6:
                ((y3a) obj).w(0.0f);
                break;
            case 7:
                ShareActivity shareActivity = (ShareActivity) obj;
                int i2 = ShareActivity.b;
                if (!shareActivity.isFinishing()) {
                    shareActivity.finish();
                }
                shareActivity.a = null;
                break;
            case 8:
                ((x9a) obj).run();
                break;
            case 9:
                ((ld9) obj).run();
                break;
            case 10:
                cfb cfbVar = (cfb) obj;
                if (dialogInterface == cfbVar.v0) {
                    cfbVar.v0 = null;
                    cfbVar.U();
                    break;
                }
                break;
            case 11:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                themeActivity.r = null;
                themeActivity.h = null;
                themeActivity.n = null;
                break;
            case 12:
                ThemeEditorView themeEditorView = ((s) obj).d;
                themeEditorView.n = null;
                if (themeEditorView.d != null) {
                    gl.t3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
                    try {
                        themeEditorView.j.addView(themeEditorView.c, themeEditorView.i);
                        themeEditorView.e();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 13:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                twoStepVerificationActivity.getNotificationCenter().k(54, new Object[0]);
                twoStepVerificationActivity.finishFragment();
                break;
            case 14:
                ((enc) obj).u0.b();
                break;
            case 15:
                l1c l1cVar = (l1c) obj;
                if (l1cVar != null) {
                    l1cVar.run();
                    break;
                }
                break;
            case 16:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new zwc(user));
                    break;
                }
                break;
            default:
                zwc zwcVar = (zwc) obj;
                EditTextBoldCursor editTextBoldCursor = zwcVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    gl.F3(zwcVar.I);
                    break;
                }
                break;
        }
    }
}

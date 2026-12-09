// default package

import android.content.DialogInterface;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ShareActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ di8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ia9 ia9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).Q1 = null;
                break;
            case 1:
                lt8 lt8Var = (lt8) obj;
                qb4 qb4Var = lt8Var.i2;
                if (qb4Var != null) {
                    qb4Var.setDialogVisible(false);
                }
                lt8Var.h2.setPaused(false);
                break;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                ia9 ia9Var2 = privacyControlActivity.v0;
                if (!g) {
                    ia9Var2.L(86);
                    privacyControlActivity.w0.e.d();
                    break;
                } else {
                    ia9Var2.J(0, false, false);
                    break;
                }
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                boolean g2 = profileActivity.r0.g();
                ia9 ia9Var3 = profileActivity.V;
                if (!g2) {
                    ia9Var3.L(86);
                    profileActivity.W.L(86);
                    bx8 bx8Var = profileActivity.a0;
                    if (bx8Var != null) {
                        yw8 i = bx8.i(14, bx8Var.a);
                        if (i != null && (ia9Var = i.k) != null) {
                            ia9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    gtb gtbVar = profileActivity.N2;
                    if (gtbVar != null) {
                        gtbVar.getImageView().d();
                        break;
                    }
                } else {
                    ia9Var3.J(0, false, false);
                    profileActivity.W.J(0, false, false);
                    break;
                }
                break;
            case 4:
                bm.w1((w52) obj);
                break;
            case 5:
                ((so9) obj).P0 = null;
                break;
            case 6:
                bm.w1((g4a) obj);
                break;
            case 7:
                ((m9a) obj).w(0.0f);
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
                ((fqa) obj).run();
                break;
            case 10:
                ((gj9) obj).run();
                break;
            case 11:
                zkb zkbVar = (zkb) obj;
                if (dialogInterface == zkbVar.v0) {
                    zkbVar.v0 = null;
                    zkbVar.U();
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
                ThemeEditorView themeEditorView = ((s) obj).d;
                themeEditorView.n = null;
                if (themeEditorView.d != null) {
                    bm.v3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                ((etc) obj).u0.b();
                break;
            case 16:
                inc incVar = (inc) obj;
                if (incVar != null) {
                    incVar.run();
                    break;
                }
                break;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new a3d(user));
                    break;
                }
                break;
            default:
                a3d a3dVar = (a3d) obj;
                EditTextBoldCursor editTextBoldCursor = a3dVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(a3dVar.I);
                    break;
                }
                break;
        }
    }
}

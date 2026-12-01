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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ se8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        r69 r69Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).Q1 = null;
                break;
            case 1:
                aq8 aq8Var = (aq8) obj;
                pa4 pa4Var = aq8Var.i2;
                if (pa4Var != null) {
                    pa4Var.setDialogVisible(false);
                }
                aq8Var.h2.setPaused(false);
                break;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                r69 r69Var2 = privacyControlActivity.v0;
                if (!g) {
                    r69Var2.K(86);
                    privacyControlActivity.w0.e.d();
                    break;
                } else {
                    r69Var2.I(0, false, false);
                    break;
                }
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                boolean g2 = profileActivity.r0.g();
                r69 r69Var3 = profileActivity.V;
                if (!g2) {
                    r69Var3.K(86);
                    profileActivity.W.K(86);
                    st8 st8Var = profileActivity.a0;
                    if (st8Var != null) {
                        pt8 i = st8.i(14, st8Var.a);
                        if (i != null && (r69Var = i.k) != null) {
                            r69Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    vpb vpbVar = profileActivity.N2;
                    if (vpbVar != null) {
                        vpbVar.getImageView().d();
                        break;
                    }
                } else {
                    r69Var3.I(0, false, false);
                    profileActivity.W.I(0, false, false);
                    break;
                }
                break;
            case 4:
                gl.u1((a52) obj);
                break;
            case 5:
                ((ql9) obj).P0 = null;
                break;
            case 6:
                gl.u1((d1a) obj);
                break;
            case 7:
                ((h6a) obj).w(0.0f);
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
                ((bca) obj).run();
                break;
            case 10:
                ((wf9) obj).run();
                break;
            case 11:
                nhb nhbVar = (nhb) obj;
                if (dialogInterface == nhbVar.v0) {
                    nhbVar.v0 = null;
                    nhbVar.U();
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
            case 14:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                twoStepVerificationActivity.getNotificationCenter().k(54, new Object[0]);
                twoStepVerificationActivity.finishFragment();
                break;
            case 15:
                ((spc) obj).u0.b();
                break;
            case 16:
                ixb ixbVar = (ixb) obj;
                if (ixbVar != null) {
                    ixbVar.run();
                    break;
                }
                break;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new nzc(user));
                    break;
                }
                break;
            default:
                nzc nzcVar = (nzc) obj;
                EditTextBoldCursor editTextBoldCursor = nzcVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    gl.F3(nzcVar.I);
                    break;
                }
                break;
        }
    }
}

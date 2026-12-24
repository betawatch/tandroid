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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fr8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fr8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        vj9 vj9Var;
        WeakReference weakReference;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) obj).T1 = null;
                break;
            case 1:
                n29 n29Var = (n29) obj;
                xg4 xg4Var = n29Var.l2;
                if (xg4Var != null) {
                    xg4Var.setDialogVisible(false);
                }
                n29Var.k2.setPaused(false);
                break;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.x0.g();
                vj9 vj9Var2 = privacyControlActivity.y0;
                if (!g) {
                    vj9Var2.L(86);
                    privacyControlActivity.z0.e.d();
                    break;
                } else {
                    vj9Var2.J(0, false, false);
                    break;
                }
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                boolean g2 = profileActivity.u0.g();
                vj9 vj9Var3 = profileActivity.Y;
                if (!g2) {
                    vj9Var3.L(86);
                    profileActivity.Z.L(86);
                    f69 f69Var = profileActivity.d0;
                    if (f69Var != null) {
                        c69 i = f69.i(14, f69Var.a);
                        if (i != null && (vj9Var = i.k) != null) {
                            vj9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    c5c c5cVar = profileActivity.Q2;
                    if (c5cVar != null) {
                        c5cVar.getImageView().d();
                        break;
                    }
                } else {
                    vj9Var3.J(0, false, false);
                    profileActivity.Z.J(0, false, false);
                    break;
                }
                break;
            case 4:
                cn.x1((r72) obj);
                break;
            case 5:
                ((ly9) obj).S0 = null;
                break;
            case 6:
                cn.x1((oea) obj);
                break;
            case 7:
                ((xja) obj).v(0.0f);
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
                ((abb) obj).run();
                break;
            case 10:
                ((vs9) obj).run();
                break;
            case 11:
                lwb lwbVar = (lwb) obj;
                if (dialogInterface == lwbVar.y0) {
                    lwbVar.y0 = null;
                    lwbVar.U();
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
                    cn.w3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                lxc lxcVar = (lxc) obj;
                lxcVar.l = false;
                if (nxc.b != null && (weakReference = nxc.e) != null && weakReference.get() == lxcVar) {
                    nxc.b.d = null;
                    break;
                }
                break;
            case 16:
                ((r7d) obj).x0.b();
                break;
            case 17:
                bpc bpcVar = (bpc) obj;
                if (bpcVar != null) {
                    bpcVar.run();
                    break;
                }
                break;
            case 18:
                TLRPC.User user = (TLRPC.User) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new thd(user));
                    break;
                }
                break;
            default:
                thd thdVar = (thd) obj;
                EditTextBoldCursor editTextBoldCursor = thdVar.L;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    cn.I3(thdVar.L);
                    break;
                }
                break;
        }
    }
}

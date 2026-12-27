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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aq8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        qi9 qi9Var;
        WeakReference weakReference;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) obj).T1 = null;
                break;
            case 1:
                j19 j19Var = (j19) obj;
                pg4 pg4Var = j19Var.l2;
                if (pg4Var != null) {
                    pg4Var.setDialogVisible(false);
                }
                j19Var.k2.setPaused(false);
                break;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.x0.g();
                qi9 qi9Var2 = privacyControlActivity.y0;
                if (!g) {
                    qi9Var2.L(86);
                    privacyControlActivity.z0.e.d();
                    break;
                } else {
                    qi9Var2.J(0, false, false);
                    break;
                }
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                boolean g2 = profileActivity.u0.g();
                qi9 qi9Var3 = profileActivity.Y;
                if (!g2) {
                    qi9Var3.L(86);
                    profileActivity.Z.L(86);
                    b59 b59Var = profileActivity.d0;
                    if (b59Var != null) {
                        y49 i = b59.i(14, b59Var.a);
                        if (i != null && (qi9Var = i.k) != null) {
                            qi9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    ymd ymdVar = profileActivity.Q2;
                    if (ymdVar != null) {
                        ymdVar.getImageView().d();
                        break;
                    }
                } else {
                    qi9Var3.J(0, false, false);
                    profileActivity.Z.J(0, false, false);
                    break;
                }
                break;
            case 4:
                an.x1((j72) obj);
                break;
            case 5:
                ((fx9) obj).S0 = null;
                break;
            case 6:
                an.x1((hda) obj);
                break;
            case 7:
                ((pia) obj).v(0.0f);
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
                ((uab) obj).run();
                break;
            case 10:
                ((qr9) obj).run();
                break;
            case 11:
                gvb gvbVar = (gvb) obj;
                if (dialogInterface == gvbVar.y0) {
                    gvbVar.y0 = null;
                    gvbVar.U();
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
                efe efeVar = (efe) obj;
                efeVar.l = false;
                if (gfe.b != null && (weakReference = gfe.e) != null && weakReference.get() == efeVar) {
                    gfe.b.d = null;
                    break;
                }
                break;
            case 16:
                ((jpe) obj).x0.b();
                break;
            case 17:
                u6e u6eVar = (u6e) obj;
                if (u6eVar != null) {
                    u6eVar.run();
                    break;
                }
                break;
            case 18:
                TLRPC.User user = (TLRPC.User) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new nze(user));
                    break;
                }
                break;
            default:
                nze nzeVar = (nze) obj;
                EditTextBoldCursor editTextBoldCursor = nzeVar.L;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    an.J3(nzeVar.L);
                    break;
                }
                break;
        }
    }
}

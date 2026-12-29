// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class t35 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 19;
        byte b3 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        char c = 1;
        char c2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                a45 a45Var = (a45) obj;
                LinkedHashMap linkedHashMap = a45Var.Y1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList = new ArrayList(linkedHashMap.values());
                    a45Var.dismiss();
                    ((fs0) a45Var.T1.b).a(arrayList);
                    break;
                }
                break;
            case 1:
                au1 au1Var = (au1) obj;
                switch (au1Var.k1) {
                    case 0:
                        yv1 yv1Var = (yv1) au1Var.l1;
                        yv1Var.o6();
                        UndoView undoView = yv1Var.R3;
                        if (undoView != null) {
                            undoView.j(75, 0L, null);
                            yv1Var.getMessagesController().A4(yv1Var.q6, "CONVERT_GIGAGROUP");
                            break;
                        }
                        break;
                }
                au1Var.dismiss();
                break;
            case 2:
                ((bg5) obj).dismiss();
                break;
            case 3:
                nh5 nh5Var = (nh5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                nh5Var.R.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                break;
            case 4:
                ((th5) obj).f(false);
                break;
            case 5:
                vh5 vh5Var = (vh5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(vh5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    vh5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 6:
                pf5 pf5Var = (pf5) obj;
                pf5Var.z0(pf5Var.p1);
                pf5Var.dismiss();
                break;
            case 7:
                ki2 ki2Var = (ki2) obj;
                CheckBoxBase checkBoxBase = ki2Var.a;
                ki2Var.a(!checkBoxBase.q, true);
                mk7.g1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 8:
                ui5 ui5Var = (ui5) obj;
                ui5Var.d(ui5Var);
                break;
            case 9:
                ((wi5) obj).b.i1(19);
                break;
            case 10:
                lj5 lj5Var = ((jj5) obj).M;
                lj5Var.b0 = null;
                lj5Var.d0.b();
                lj5Var.h.b();
                lj5Var.u0();
                lj5Var.E0();
                break;
            case 11:
                pj5 pj5Var = (pj5) obj;
                pj5Var.P.n(pj5Var.x != null, new s45(pj5Var, b2), new n1(pj5Var, (byte) 24), 0);
                pj5Var.T.I(0);
                pj5Var.T.L(43);
                pj5Var.f.d();
                break;
            case 12:
                ((ck5) obj).d.q0(null);
                break;
            case 13:
                ((nk5) obj).dismiss();
                break;
            case 14:
                kl5 kl5Var = (kl5) obj;
                kl5Var.i0(!kl5Var.H, true);
                pk7 pk7Var = kl5Var.r;
                boolean z = kl5Var.H;
                ValueAnimator valueAnimator = pk7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(pk7Var.e, z ? 1.0f : 0.0f);
                pk7Var.f = ofFloat;
                ofFloat.addUpdateListener(new bg0(pk7Var, (byte) 8));
                pk7Var.f.addListener(new wl4(pk7Var, z, (byte) 14));
                pk7Var.f.setDuration(320L);
                pk7Var.f.setInterpolator(i63.h);
                pk7Var.f.start();
                break;
            case 15:
                ((uv5) obj).dismiss();
                break;
            case 16:
                ((mz5) obj).n0();
                break;
            case 17:
                ((m06) obj).performClick();
                break;
            case 18:
                z26 z26Var = (z26) obj;
                z26Var.x1 = mk7.w1(z26Var.a).n1(dc7.G1(z26Var.v1));
                z26Var.y1 = true;
                z26Var.dismiss();
                break;
            case 19:
                b36 b36Var = (b36) obj;
                b36Var.k1 = true;
                b36Var.dismiss();
                break;
            case 20:
                ((h36) obj).dismiss();
                break;
            case 21:
                ((nb5) obj).run();
                break;
            case 22:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.I1;
                ArrayList arrayList2 = launchActivity.G0;
                launchActivity.J0 = null;
                launchActivity.u0(new LanguageSelectActivity());
                for (int i = 0; i < arrayList2.size(); i++) {
                    if (((Dialog) arrayList2.get(i)).isShowing()) {
                        ((Dialog) arrayList2.get(i)).dismiss();
                    }
                }
                arrayList2.clear();
                break;
            case 23:
                ((od6) obj).performClick();
                break;
            case 24:
                wc6 wc6Var = (wc6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wc6Var.getParentActivity());
                String M0 = fj6.M0(2131745554, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.X = M0;
                zeVar.V = fj6.M0(2131745551, null);
                alertDialog$Builder.j(fj6.M0(2131745552, null), new mc6(wc6Var, c == true ? 1 : 0));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                wc6Var.showDialog(zeVar);
                break;
            case 25:
                ((if8) obj).p(!r0.j0, true);
                break;
            case 26:
                ((mk6) obj).J();
                break;
            case 27:
                final pn6 pn6Var = (pn6) obj;
                kp6 kp6Var = pn6Var.H;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kp6Var.getParentActivity());
                String M02 = fj6.M0(2131745599, "RestorePasswordNoEmailTitle");
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M02;
                zeVar2.X = fj6.M0(2131745603, "RestoreEmailTroubleText");
                String M03 = fj6.M0(2131747363, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new re() { // from class: on6
                    @Override // re
                    public final void u(ze zeVar3, int i2) {
                        byte b4 = objArr3;
                        pn6 pn6Var2 = pn6Var;
                        switch (b4) {
                            case 0:
                                pn6Var2.H.a2(6, true, new Bundle(), true);
                                break;
                            default:
                                pn6Var2.H.f2(pn6Var2.r, pn6Var2.s, pn6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = fj6.M0(2131745645, null);
                final char c3 = c2 == true ? 1 : 0;
                alertDialog$Builder2.g(M04, new re() { // from class: on6
                    @Override // re
                    public final void u(ze zeVar3, int i2) {
                        byte b4 = c3;
                        pn6 pn6Var2 = pn6Var;
                        switch (b4) {
                            case 0:
                                pn6Var2.H.a2(6, true, new Bundle(), true);
                                break;
                            default:
                                pn6Var2.H.f2(pn6Var2.r, pn6Var2.s, pn6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = kp6Var.showDialog(zeVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 28:
                yn6 yn6Var = (yn6) obj;
                kp6 kp6Var2 = yn6Var.K;
                if (kp6Var2.Z.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(kp6Var2.getParentActivity());
                    String M05 = fj6.M0(2131745627, "ResetMyAccountWarning");
                    ze zeVar3 = alertDialog$Builder3.a;
                    zeVar3.V = M05;
                    zeVar3.X = fj6.M0(2131745625, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(fj6.M0(2131745626, "ResetMyAccountWarningReset"), new b96(yn6Var, (byte) 4));
                    alertDialog$Builder3.g(fj6.M0(2131752532, "Cancel"), null);
                    kp6Var2.showDialog(zeVar3);
                    break;
                }
                break;
            default:
                bo6 bo6Var = (bo6) obj;
                ex7.e().a(new ae0(bo6Var, b3), ex7.l5);
                Context context = bo6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = z21.h;
                ryh.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.I)) {
                    Scope scope = GoogleSignInOptions.H;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                if4 a = nqh.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new ao6(bo6Var, a, objArr2 == true ? 1 : 0));
                break;
        }
    }
}

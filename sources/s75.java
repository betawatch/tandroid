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
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s75(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 2;
        Object[] objArr = 0;
        char c = 1;
        char c2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                a85 a85Var = (a85) obj;
                LinkedHashMap linkedHashMap = a85Var.Y1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList = new ArrayList(linkedHashMap.values());
                    a85Var.dismiss();
                    a85Var.T1.c.a(arrayList);
                    break;
                }
                break;
            case 1:
                z85 z85Var = (z85) obj;
                z85Var.z0();
                z85Var.dismiss();
                break;
            case 2:
                ((al5) obj).dismiss();
                break;
            case 3:
                nm5 nm5Var = (nm5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                nm5Var.R.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                break;
            case 4:
                ((um5) obj).f(false);
                break;
            case 5:
                xm5 xm5Var = (xm5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(xm5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    xm5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 6:
                kk5 kk5Var = (kk5) obj;
                kk5Var.A0(kk5Var.p1);
                kk5Var.dismiss();
                break;
            case 7:
                vk2 vk2Var = (vk2) obj;
                CheckBoxBase checkBoxBase = vk2Var.a;
                vk2Var.a(!checkBoxBase.q, true);
                wp7.g1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 8:
                bo5 bo5Var = (bo5) obj;
                bo5Var.d(bo5Var);
                break;
            case 9:
                ((do5) obj).b.i1(19);
                break;
            case 10:
                to5 to5Var = ((ro5) obj).M;
                to5Var.b0 = null;
                to5Var.d0.b();
                to5Var.h.b();
                to5Var.u0();
                to5Var.E0();
                break;
            case 11:
                yo5 yo5Var = (yo5) obj;
                yo5Var.P.n(yo5Var.x != null, new kb5(yo5Var, (byte) 17), new n1(yo5Var, (byte) 24), 0);
                yo5Var.T.I(0);
                yo5Var.T.L(43);
                yo5Var.f.d();
                break;
            case 12:
                ((lp5) obj).d.q0(null);
                break;
            case 13:
                ((xp5) obj).dismiss();
                break;
            case 14:
                uq5 uq5Var = (uq5) obj;
                uq5Var.i0(!uq5Var.H, true);
                zp7 zp7Var = uq5Var.r;
                boolean z = uq5Var.H;
                ValueAnimator valueAnimator = zp7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(zp7Var.e, z ? 1.0f : 0.0f);
                zp7Var.f = ofFloat;
                ofFloat.addUpdateListener(new ug0(zp7Var, (byte) 8));
                zp7Var.f.addListener(new op4((byte) 14, zp7Var, z));
                zp7Var.f.setDuration(320L);
                zp7Var.f.setInterpolator(c93.h);
                zp7Var.f.start();
                break;
            case 15:
                ((g16) obj).dismiss();
                break;
            case 16:
                ((w46) obj).n0();
                break;
            case 17:
                ((b66) obj).performClick();
                break;
            case 18:
                t86 t86Var = (t86) obj;
                t86Var.x1 = wp7.w1(t86Var.a).n1(hh7.F1(t86Var.v1));
                t86Var.y1 = true;
                t86Var.dismiss();
                break;
            case 19:
                v86 v86Var = (v86) obj;
                v86Var.k1 = true;
                v86Var.dismiss();
                break;
            case 20:
                ((b96) obj).dismiss();
                break;
            case 21:
                ((nf5) obj).run();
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
                ((nj6) obj).performClick();
                break;
            case 24:
                ui6 ui6Var = (ui6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ui6Var.getParentActivity());
                String M0 = oo6.M0(2131745587, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.X = M0;
                dfVar.V = oo6.M0(2131745584, null);
                alertDialog$Builder.j(oo6.M0(2131745585, null), new ki6(ui6Var, c == true ? 1 : 0));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                ui6Var.showDialog(dfVar);
                break;
            case 25:
                ((tk8) obj).p(!r12.j0, true);
                break;
            case 26:
                ((wp6) obj).J();
                break;
            case 27:
                final zs6 zs6Var = (zs6) obj;
                vu6 vu6Var = zs6Var.H;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vu6Var.getParentActivity());
                String M02 = oo6.M0(2131745632, "RestorePasswordNoEmailTitle");
                df dfVar2 = alertDialog$Builder2.a;
                dfVar2.V = M02;
                dfVar2.X = oo6.M0(2131745636, "RestoreEmailTroubleText");
                String M03 = oo6.M0(2131747396, null);
                final Object[] objArr2 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new ve() { // from class: ys6
                    @Override // ve
                    public final void o(df dfVar3, int i2) {
                        byte b3 = objArr2;
                        zs6 zs6Var2 = zs6Var;
                        switch (b3) {
                            case 0:
                                zs6Var2.H.a2(6, true, new Bundle(), true);
                                break;
                            default:
                                zs6Var2.H.f2(zs6Var2.r, zs6Var2.s, zs6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = oo6.M0(2131745678, null);
                final char c3 = c2 == true ? 1 : 0;
                alertDialog$Builder2.g(M04, new ve() { // from class: ys6
                    @Override // ve
                    public final void o(df dfVar3, int i2) {
                        byte b3 = c3;
                        zs6 zs6Var2 = zs6Var;
                        switch (b3) {
                            case 0:
                                zs6Var2.H.a2(6, true, new Bundle(), true);
                                break;
                            default:
                                zs6Var2.H.f2(zs6Var2.r, zs6Var2.s, zs6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = vu6Var.showDialog(dfVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 28:
                it6 it6Var = (it6) obj;
                vu6 vu6Var2 = it6Var.K;
                if (vu6Var2.Z.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(vu6Var2.getParentActivity());
                    String M05 = oo6.M0(2131745660, "ResetMyAccountWarning");
                    df dfVar3 = alertDialog$Builder3.a;
                    dfVar3.V = M05;
                    dfVar3.X = oo6.M0(2131745658, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(oo6.M0(2131745659, "ResetMyAccountWarningReset"), new as6(it6Var, b2));
                    alertDialog$Builder3.g(oo6.M0(2131752532, "Cancel"), null);
                    vu6Var2.showDialog(dfVar3);
                    break;
                }
                break;
            default:
                kt6 kt6Var = (kt6) obj;
                q28.e().a(new re0(kt6Var, b2), q28.l5);
                Context context = kt6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = z31.h;
                t2h.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.I)) {
                    Scope scope = GoogleSignInOptions.H;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                zi4 a = kug.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new i04(kt6Var, a, (byte) 29));
                break;
        }
    }
}

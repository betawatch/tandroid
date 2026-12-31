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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c15 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c15(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        char c = 1;
        char c2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                i15 i15Var = (i15) obj;
                LinkedHashMap linkedHashMap = i15Var.Y1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList = new ArrayList(linkedHashMap.values());
                    i15Var.dismiss();
                    ((xr0) i15Var.T1.d).a(arrayList);
                    break;
                }
                break;
            case 1:
                ct1 ct1Var = (ct1) obj;
                switch (ct1Var.k1) {
                    case 0:
                        wu1 wu1Var = (wu1) ct1Var.l1;
                        wu1Var.o6();
                        UndoView undoView = wu1Var.R3;
                        if (undoView != null) {
                            undoView.j(75, 0L, null);
                            wu1Var.getMessagesController().A4(wu1Var.q6, "CONVERT_GIGAGROUP");
                            break;
                        }
                        break;
                }
                ct1Var.dismiss();
                break;
            case 2:
                ((ed5) obj).dismiss();
                break;
            case 3:
                qe5 qe5Var = (qe5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                qe5Var.R.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                break;
            case 4:
                ((we5) obj).f(false);
                break;
            case 5:
                ye5 ye5Var = (ye5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(ye5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    ye5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 6:
                uc5 uc5Var = (uc5) obj;
                uc5Var.y0(uc5Var.p1);
                uc5Var.dismiss();
                break;
            case 7:
                xg2 xg2Var = (xg2) obj;
                CheckBoxBase checkBoxBase = xg2Var.a;
                xg2Var.a(!checkBoxBase.q, true);
                gg7.g1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 8:
                vf5 vf5Var = (vf5) obj;
                vf5Var.d(vf5Var);
                break;
            case 9:
                ((xf5) obj).b.i1(19);
                break;
            case 10:
                mg5 mg5Var = ((kg5) obj).M;
                mg5Var.b0 = null;
                mg5Var.d0.b();
                mg5Var.h.b();
                mg5Var.t0();
                mg5Var.D0();
                break;
            case 11:
                qg5 qg5Var = (qg5) obj;
                qg5Var.P.n(qg5Var.x != null, new u65(qg5Var, (byte) 16), new n1(qg5Var, (byte) 24), 0);
                qg5Var.T.I(0);
                qg5Var.T.L(43);
                qg5Var.f.d();
                break;
            case 12:
                ((ch5) ((st) obj).e).p0(null);
                break;
            case 13:
                ((lh5) obj).dismiss();
                break;
            case 14:
                hi5 hi5Var = (hi5) obj;
                hi5Var.f0(!hi5Var.H, true);
                jg7 jg7Var = hi5Var.r;
                boolean z = hi5Var.H;
                ValueAnimator valueAnimator = jg7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(jg7Var.e, z ? 1.0f : 0.0f);
                jg7Var.f = ofFloat;
                ofFloat.addUpdateListener(new vf0(jg7Var, (byte) 8));
                jg7Var.f.addListener(new ij4(jg7Var, z, (byte) 14));
                jg7Var.f.setDuration(320L);
                jg7Var.f.setInterpolator(t43.h);
                jg7Var.f.start();
                break;
            case 15:
                ((ks5) obj).dismiss();
                break;
            case 16:
                ((bw5) obj).m0();
                break;
            case 17:
                ((ax5) obj).performClick();
                break;
            case 18:
                oz5 oz5Var = (oz5) obj;
                oz5Var.x1 = gg7.w1(oz5Var.a).n1(z77.G1(oz5Var.v1));
                oz5Var.y1 = true;
                oz5Var.dismiss();
                break;
            case 19:
                qz5 qz5Var = (qz5) obj;
                qz5Var.k1 = true;
                qz5Var.dismiss();
                break;
            case 20:
                ((wz5) obj).dismiss();
                break;
            case 21:
                ((t85) obj).run();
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
                ((aa6) obj).performClick();
                break;
            case 24:
                i96 i96Var = (i96) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i96Var.getParentActivity());
                String M0 = rf6.M0(2131745554, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.X = M0;
                bfVar.V = rf6.M0(2131745551, null);
                alertDialog$Builder.j(rf6.M0(2131745552, null), new z86(i96Var, c == true ? 1 : 0));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                i96Var.showDialog(bfVar);
                break;
            case 25:
                ((ra8) obj).p(!r0.j0, true);
                break;
            case 26:
                ((wg6) obj).J();
                break;
            case 27:
                final yj6 yj6Var = (yj6) obj;
                tl6 tl6Var = yj6Var.H;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tl6Var.getParentActivity());
                String M02 = rf6.M0(2131745599, "RestorePasswordNoEmailTitle");
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = M02;
                bfVar2.X = rf6.M0(2131745603, "RestoreEmailTroubleText");
                String M03 = rf6.M0(2131747363, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new te() { // from class: xj6
                    @Override // te
                    public final void q(bf bfVar3, int i2) {
                        byte b3 = objArr3;
                        yj6 yj6Var2 = yj6Var;
                        switch (b3) {
                            case 0:
                                yj6Var2.H.a2(6, true, new Bundle(), true);
                                break;
                            default:
                                yj6Var2.H.f2(yj6Var2.r, yj6Var2.s, yj6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = rf6.M0(2131745645, null);
                final char c3 = c2 == true ? 1 : 0;
                alertDialog$Builder2.g(M04, new te() { // from class: xj6
                    @Override // te
                    public final void q(bf bfVar3, int i2) {
                        byte b3 = c3;
                        yj6 yj6Var2 = yj6Var;
                        switch (b3) {
                            case 0:
                                yj6Var2.H.a2(6, true, new Bundle(), true);
                                break;
                            default:
                                yj6Var2.H.f2(yj6Var2.r, yj6Var2.s, yj6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = tl6Var.showDialog(bfVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 28:
                hk6 hk6Var = (hk6) obj;
                tl6 tl6Var2 = hk6Var.K;
                if (tl6Var2.Z.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(tl6Var2.getParentActivity());
                    String M05 = rf6.M0(2131745627, "ResetMyAccountWarning");
                    bf bfVar3 = alertDialog$Builder3.a;
                    bfVar3.V = M05;
                    bfVar3.X = rf6.M0(2131745625, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(rf6.M0(2131745626, "ResetMyAccountWarningReset"), new q56(hk6Var, (byte) 4));
                    alertDialog$Builder3.g(rf6.M0(2131752532, "Cancel"), null);
                    tl6Var2.showDialog(bfVar3);
                    break;
                }
                break;
            default:
                kk6 kk6Var = (kk6) obj;
                ws7.e().a(new vd0(kk6Var, b2), ws7.l5);
                Context context = kk6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = n21.h;
                z6i.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.I)) {
                    Scope scope = GoogleSignInOptions.H;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                fd4 a = ryh.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new jk6(kk6Var, a, objArr2 == true ? 1 : 0));
                break;
        }
    }
}

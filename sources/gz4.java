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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gz4(Object obj, byte b) {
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
                mz4 mz4Var = (mz4) obj;
                LinkedHashMap linkedHashMap = mz4Var.Y1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList = new ArrayList(linkedHashMap.values());
                    mz4Var.dismiss();
                    ((ur0) mz4Var.T1.d).a(arrayList);
                    break;
                }
                break;
            case 1:
                ts1 ts1Var = (ts1) obj;
                switch (ts1Var.k1) {
                    case 0:
                        ku1 ku1Var = (ku1) ts1Var.l1;
                        ku1Var.o6();
                        UndoView undoView = ku1Var.R3;
                        if (undoView != null) {
                            undoView.j(75, 0L, null);
                            ku1Var.getMessagesController().A4(ku1Var.q6, "CONVERT_GIGAGROUP");
                            break;
                        }
                        break;
                }
                ts1Var.dismiss();
                break;
            case 2:
                ((ib5) obj).dismiss();
                break;
            case 3:
                uc5 uc5Var = (uc5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                uc5Var.R.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                break;
            case 4:
                ((ad5) obj).f(false);
                break;
            case 5:
                cd5 cd5Var = (cd5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(cd5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    cd5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 6:
                ya5 ya5Var = (ya5) obj;
                ya5Var.z0(ya5Var.p1);
                ya5Var.dismiss();
                break;
            case 7:
                cg2 cg2Var = (cg2) obj;
                CheckBoxBase checkBoxBase = cg2Var.a;
                cg2Var.a(!checkBoxBase.q, true);
                rd7.g1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 8:
                zd5 zd5Var = (zd5) obj;
                zd5Var.d(zd5Var);
                break;
            case 9:
                ((be5) obj).b.i1(19);
                break;
            case 10:
                qe5 qe5Var = ((oe5) obj).M;
                qe5Var.b0 = null;
                qe5Var.d0.b();
                qe5Var.h.b();
                qe5Var.u0();
                qe5Var.E0();
                break;
            case 11:
                ue5 ue5Var = (ue5) obj;
                ue5Var.P.n(ue5Var.x != null, new c55(ue5Var, (byte) 15), new n1(ue5Var, (byte) 24), 0);
                ue5Var.T.I(0);
                ue5Var.T.L(43);
                ue5Var.f.d();
                break;
            case 12:
                ((gf5) ((st) obj).e).p0(null);
                break;
            case 13:
                ((pf5) obj).dismiss();
                break;
            case 14:
                lg5 lg5Var = (lg5) obj;
                lg5Var.g0(!lg5Var.H, true);
                ud7 ud7Var = lg5Var.r;
                boolean z = lg5Var.H;
                ValueAnimator valueAnimator = ud7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ud7Var.e, z ? 1.0f : 0.0f);
                ud7Var.f = ofFloat;
                ofFloat.addUpdateListener(new uf0(ud7Var, (byte) 8));
                ud7Var.f.addListener(new ph4(ud7Var, z, (byte) 14));
                ud7Var.f.setDuration(320L);
                ud7Var.f.setInterpolator(q33.h);
                ud7Var.f.start();
                break;
            case 15:
                ((mq5) obj).dismiss();
                break;
            case 16:
                ((zt5) obj).l0();
                break;
            case 17:
                ((yu5) obj).performClick();
                break;
            case 18:
                mx5 mx5Var = (mx5) obj;
                mx5Var.x1 = rd7.w1(mx5Var.a).n1(n57.G1(mx5Var.v1));
                mx5Var.y1 = true;
                mx5Var.dismiss();
                break;
            case 19:
                ox5 ox5Var = (ox5) obj;
                ox5Var.k1 = true;
                ox5Var.dismiss();
                break;
            case 20:
                ((ux5) obj).dismiss();
                break;
            case 21:
                ((x65) obj).run();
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
                ((x76) obj).performClick();
                break;
            case 24:
                f76 f76Var = (f76) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(f76Var.getParentActivity());
                String M0 = md6.M0(2131745554, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.X = M0;
                bfVar.V = md6.M0(2131745551, null);
                alertDialog$Builder.j(md6.M0(2131745552, null), new v66(f76Var, c == true ? 1 : 0));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                f76Var.showDialog(bfVar);
                break;
            case 25:
                ((y78) obj).p(!r0.j0, true);
                break;
            case 26:
                ((re6) obj).J();
                break;
            case 27:
                final th6 th6Var = (th6) obj;
                pj6 pj6Var = th6Var.H;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pj6Var.getParentActivity());
                String M02 = md6.M0(2131745599, "RestorePasswordNoEmailTitle");
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = M02;
                bfVar2.X = md6.M0(2131745603, "RestoreEmailTroubleText");
                String M03 = md6.M0(2131747363, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new te() { // from class: sh6
                    @Override // te
                    public final void r(bf bfVar3, int i2) {
                        byte b3 = objArr3;
                        th6 th6Var2 = th6Var;
                        switch (b3) {
                            case 0:
                                th6Var2.H.a2(6, true, new Bundle(), true);
                                break;
                            default:
                                th6Var2.H.f2(th6Var2.r, th6Var2.s, th6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = md6.M0(2131745645, null);
                final char c3 = c2 == true ? 1 : 0;
                alertDialog$Builder2.g(M04, new te() { // from class: sh6
                    @Override // te
                    public final void r(bf bfVar3, int i2) {
                        byte b3 = c3;
                        th6 th6Var2 = th6Var;
                        switch (b3) {
                            case 0:
                                th6Var2.H.a2(6, true, new Bundle(), true);
                                break;
                            default:
                                th6Var2.H.f2(th6Var2.r, th6Var2.s, th6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = pj6Var.showDialog(bfVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 28:
                di6 di6Var = (di6) obj;
                pj6 pj6Var2 = di6Var.K;
                if (pj6Var2.Z.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(pj6Var2.getParentActivity());
                    String M05 = md6.M0(2131745627, "ResetMyAccountWarning");
                    bf bfVar3 = alertDialog$Builder3.a;
                    bfVar3.V = M05;
                    bfVar3.X = md6.M0(2131745625, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(md6.M0(2131745626, "ResetMyAccountWarningReset"), new l36(di6Var, (byte) 4));
                    alertDialog$Builder3.g(md6.M0(2131752532, "Cancel"), null);
                    pj6Var2.showDialog(bfVar3);
                    break;
                }
                break;
            default:
                gi6 gi6Var = (gi6) obj;
                jq7.e().a(new ud0(gi6Var, b2), jq7.l5);
                Context context = gi6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = i21.h;
                c7i.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.I)) {
                    Scope scope = GoogleSignInOptions.H;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                mb4 a = pyh.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new fi6(gi6Var, a, objArr2 == true ? 1 : 0));
                break;
        }
    }
}

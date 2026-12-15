// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rg5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        final byte b2 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                wg5 wg5Var = (wg5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                wg5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                break;
            case 1:
                ((dh5) obj).f(false);
                break;
            case 2:
                gh5 gh5Var = (gh5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(gh5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    gh5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 3:
                se5 se5Var = (se5) obj;
                se5Var.z0(se5Var.m1);
                se5Var.dismiss();
                break;
            case 4:
                yi2 yi2Var = (yi2) obj;
                CheckBoxBase checkBoxBase = yi2Var.a;
                yi2Var.a(!checkBoxBase.q, true);
                mj7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 5:
                ki5 ki5Var = (ki5) obj;
                ki5Var.d(ki5Var);
                break;
            case 6:
                ((mi5) obj).b.b1(19);
                break;
            case 7:
                cj5 cj5Var = ((aj5) obj).J;
                cj5Var.Y = null;
                cj5Var.a0.b();
                cj5Var.h.b();
                cj5Var.n0();
                cj5Var.x0();
                break;
            case 8:
                hj5 hj5Var = (hj5) obj;
                hj5Var.M.n(hj5Var.x != null, new xb5(hj5Var, (byte) 10), new o1(hj5Var, (byte) 24), 0);
                hj5Var.Q.I(0);
                hj5Var.Q.L(43);
                hj5Var.f.d();
                break;
            case 9:
                ((vj5) obj).d.j0(null);
                break;
            case 10:
                ((hk5) obj).dismiss();
                break;
            case 11:
                el5 el5Var = (el5) obj;
                el5Var.b0(!el5Var.E, true);
                pj7 pj7Var = el5Var.r;
                boolean z = el5Var.E;
                ValueAnimator valueAnimator = pj7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(pj7Var.e, z ? 1.0f : 0.0f);
                pj7Var.f = ofFloat;
                ofFloat.addUpdateListener(new lf0(pj7Var, (byte) 9));
                pj7Var.f.addListener(new gj4((byte) 15, pj7Var, z));
                pj7Var.f.setDuration(320L);
                pj7Var.f.setInterpolator(f73.h);
                pj7Var.f.start();
                break;
            case 12:
                ((ov5) obj).dismiss();
                break;
            case 13:
                ((ty5) obj).g0();
                break;
            case 14:
                ((yz5) obj).performClick();
                break;
            case 15:
                o26 o26Var = (o26) obj;
                o26Var.u1 = mj7.s1(o26Var.a).j1(bb7.C1(o26Var.s1));
                o26Var.v1 = true;
                o26Var.dismiss();
                break;
            case 16:
                q26 q26Var = (q26) obj;
                q26Var.h1 = true;
                q26Var.dismiss();
                break;
            case 17:
                ((w26) obj).dismiss();
                break;
            case 18:
                ((wc5) obj).run();
                break;
            case 19:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.D1;
                ArrayList arrayList = launchActivity.D0;
                launchActivity.G0 = null;
                launchActivity.t0(new LanguageSelectActivity());
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((Dialog) arrayList.get(i)).isShowing()) {
                        ((Dialog) arrayList.get(i)).dismiss();
                    }
                }
                arrayList.clear();
                break;
            case 20:
                ((gd6) obj).performClick();
                break;
            case 21:
                nc6 nc6Var = (nc6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nc6Var.getParentActivity());
                String M0 = ii6.M0(2131745665, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = ii6.M0(2131745662, null);
                alertDialog$Builder.j(ii6.M0(2131745663, null), new dc6(nc6Var, r6 ? (byte) 1 : (byte) 0));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                nc6Var.showDialog(deVar);
                break;
            case 22:
                ((td8) obj).p(!r13.g0, true);
                break;
            case 23:
                ((pj6) obj).J();
                break;
            case 24:
                final rm6 rm6Var = (rm6) obj;
                lo6 lo6Var = rm6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lo6Var.getParentActivity());
                String M02 = ii6.M0(2131745710, "RestorePasswordNoEmailTitle");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                deVar2.U = ii6.M0(2131745714, "RestoreEmailTroubleText");
                String M03 = ii6.M0(2131747473, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new vd() { // from class: pm6
                    @Override // vd
                    public final void o(de deVar3, int i2) {
                        byte b3 = objArr3;
                        rm6 rm6Var2 = rm6Var;
                        switch (b3) {
                            case 0:
                                rm6Var2.E.L1(6, true, new Bundle(), true);
                                break;
                            default:
                                rm6Var2.E.Q1(rm6Var2.r, rm6Var2.s, rm6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = ii6.M0(2131745756, null);
                final byte b3 = r6 ? (byte) 1 : (byte) 0;
                alertDialog$Builder2.g(M04, new vd() { // from class: pm6
                    @Override // vd
                    public final void o(de deVar3, int i2) {
                        byte b32 = b3;
                        rm6 rm6Var2 = rm6Var;
                        switch (b32) {
                            case 0:
                                rm6Var2.E.L1(6, true, new Bundle(), true);
                                break;
                            default:
                                rm6Var2.E.Q1(rm6Var2.r, rm6Var2.s, rm6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = lo6Var.showDialog(deVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 25:
                zm6 zm6Var = (zm6) obj;
                lo6 lo6Var2 = zm6Var.H;
                if (lo6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(lo6Var2.getParentActivity());
                    String M05 = ii6.M0(2131745738, "ResetMyAccountWarning");
                    de deVar3 = alertDialog$Builder3.a;
                    deVar3.S = M05;
                    deVar3.U = ii6.M0(2131745736, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(ii6.M0(2131745737, "ResetMyAccountWarningReset"), new a65((Object) zm6Var, (byte) 28));
                    alertDialog$Builder3.g(ii6.M0(2131752564, "Cancel"), null);
                    lo6Var2.showDialog(deVar3);
                    break;
                }
                break;
            case 26:
                bn6 bn6Var = (bn6) obj;
                sv7.e().a(new id0(bn6Var, b2), sv7.h5);
                Context context = bn6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = o21.h;
                l7f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                qe4 a = jze.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new v64(bn6Var, a, (byte) 26));
                break;
            case 27:
                fq6 fq6Var = (fq6) obj;
                fq6Var.M.d(fq6Var, true);
                break;
            case 28:
                final tq6 tq6Var = (tq6) obj;
                wq6 wq6Var = tq6Var.L;
                if (tq6Var.n != null) {
                    View view2 = wq6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        t06 I = t06.I((ViewGroup) view2, null, tq6Var);
                        if (tq6Var.n.revoked) {
                            String M06 = ii6.M0(2131751557, null);
                            final Object[] objArr4 = objArr2 == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M06, new Runnable() { // from class: qq6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b4 = 1;
                                    switch (objArr4) {
                                        case 0:
                                            final tq6 tq6Var2 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = tq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(tq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ii6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ii6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ii6.M0(2131751557, null), new vd() { // from class: rq6
                                                @Override // vd
                                                public final void o(de deVar4, int i2) {
                                                    byte b5 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    tq6 tq6Var3 = tq6Var2;
                                                    switch (b5) {
                                                        case 0:
                                                            tq6Var3.L.k0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            tq6Var3.L.f0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            tq6 tq6Var3 = tq6Var;
                                            try {
                                                if (tq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tq6Var3.n.link));
                                                    m41.j(tq6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            tq6 tq6Var4 = tq6Var;
                                            wq6 wq6Var2 = tq6Var4.L;
                                            try {
                                                if (tq6Var4.n.link != null) {
                                                    Context context2 = tq6Var4.getContext();
                                                    String str3 = tq6Var4.n.link;
                                                    wq6Var2.showDialog(new sq6(tq6Var4, context2, str3, str3, wq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            tq6 tq6Var5 = tq6Var;
                                            wq6 wq6Var3 = tq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tq6Var5.n;
                                            nc6 nc6Var2 = new nc6(1, wq6Var3.n);
                                            nc6Var2.T = wq6Var3.t0;
                                            nc6Var2.e0(tL_chatInviteExported2);
                                            wq6Var3.presentFragment(nc6Var2);
                                            break;
                                        default:
                                            final tq6 tq6Var6 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = tq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(tq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ii6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ii6.M0(2131745662, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(ii6.M0(2131745663, null), new vd() { // from class: rq6
                                                @Override // vd
                                                public final void o(de deVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    tq6 tq6Var32 = tq6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M07 = ii6.M0(2131751721, null);
                            final byte b4 = r6 ? (byte) 1 : (byte) 0;
                            I.b(R.drawable.msg_copy, M07, new Runnable() { // from class: qq6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b42 = 1;
                                    switch (b4) {
                                        case 0:
                                            final tq6 tq6Var2 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = tq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(tq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ii6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ii6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ii6.M0(2131751557, null), new vd() { // from class: rq6
                                                @Override // vd
                                                public final void o(de deVar4, int i2) {
                                                    byte b52 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    tq6 tq6Var32 = tq6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            tq6 tq6Var3 = tq6Var;
                                            try {
                                                if (tq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tq6Var3.n.link));
                                                    m41.j(tq6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            tq6 tq6Var4 = tq6Var;
                                            wq6 wq6Var2 = tq6Var4.L;
                                            try {
                                                if (tq6Var4.n.link != null) {
                                                    Context context2 = tq6Var4.getContext();
                                                    String str3 = tq6Var4.n.link;
                                                    wq6Var2.showDialog(new sq6(tq6Var4, context2, str3, str3, wq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            tq6 tq6Var5 = tq6Var;
                                            wq6 wq6Var3 = tq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tq6Var5.n;
                                            nc6 nc6Var2 = new nc6(1, wq6Var3.n);
                                            nc6Var2.T = wq6Var3.t0;
                                            nc6Var2.e0(tL_chatInviteExported2);
                                            wq6Var3.presentFragment(nc6Var2);
                                            break;
                                        default:
                                            final tq6 tq6Var6 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = tq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(tq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ii6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ii6.M0(2131745662, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(ii6.M0(2131745663, null), new vd() { // from class: rq6
                                                @Override // vd
                                                public final void o(de deVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    tq6 tq6Var32 = tq6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, ii6.M0(2131745092, null), new Runnable() { // from class: qq6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b42 = 1;
                                    switch (b2) {
                                        case 0:
                                            final tq6 tq6Var2 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = tq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(tq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ii6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ii6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ii6.M0(2131751557, null), new vd() { // from class: rq6
                                                @Override // vd
                                                public final void o(de deVar4, int i2) {
                                                    byte b52 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    tq6 tq6Var32 = tq6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            tq6 tq6Var3 = tq6Var;
                                            try {
                                                if (tq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tq6Var3.n.link));
                                                    m41.j(tq6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            tq6 tq6Var4 = tq6Var;
                                            wq6 wq6Var2 = tq6Var4.L;
                                            try {
                                                if (tq6Var4.n.link != null) {
                                                    Context context2 = tq6Var4.getContext();
                                                    String str3 = tq6Var4.n.link;
                                                    wq6Var2.showDialog(new sq6(tq6Var4, context2, str3, str3, wq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            tq6 tq6Var5 = tq6Var;
                                            wq6 wq6Var3 = tq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tq6Var5.n;
                                            nc6 nc6Var2 = new nc6(1, wq6Var3.n);
                                            nc6Var2.T = wq6Var3.t0;
                                            nc6Var2.e0(tL_chatInviteExported2);
                                            wq6Var3.presentFragment(nc6Var2);
                                            break;
                                        default:
                                            final tq6 tq6Var6 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = tq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(tq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ii6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ii6.M0(2131745662, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(ii6.M0(2131745663, null), new vd() { // from class: rq6
                                                @Override // vd
                                                public final void o(de deVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    tq6 tq6Var32 = tq6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            final byte b5 = 3;
                            I.l(R.drawable.msg_edit, ii6.M0(2131751236, null), new Runnable() { // from class: qq6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b42 = 1;
                                    switch (b5) {
                                        case 0:
                                            final tq6 tq6Var2 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = tq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(tq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ii6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ii6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ii6.M0(2131751557, null), new vd() { // from class: rq6
                                                @Override // vd
                                                public final void o(de deVar4, int i2) {
                                                    byte b52 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    tq6 tq6Var32 = tq6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            tq6 tq6Var3 = tq6Var;
                                            try {
                                                if (tq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tq6Var3.n.link));
                                                    m41.j(tq6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            tq6 tq6Var4 = tq6Var;
                                            wq6 wq6Var2 = tq6Var4.L;
                                            try {
                                                if (tq6Var4.n.link != null) {
                                                    Context context2 = tq6Var4.getContext();
                                                    String str3 = tq6Var4.n.link;
                                                    wq6Var2.showDialog(new sq6(tq6Var4, context2, str3, str3, wq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            tq6 tq6Var5 = tq6Var;
                                            wq6 wq6Var3 = tq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tq6Var5.n;
                                            nc6 nc6Var2 = new nc6(1, wq6Var3.n);
                                            nc6Var2.T = wq6Var3.t0;
                                            nc6Var2.e0(tL_chatInviteExported2);
                                            wq6Var3.presentFragment(nc6Var2);
                                            break;
                                        default:
                                            final tq6 tq6Var6 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = tq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(tq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ii6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ii6.M0(2131745662, null);
                                            final byte b52 = 0;
                                            alertDialog$Builder5.j(ii6.M0(2131745663, null), new vd() { // from class: rq6
                                                @Override // vd
                                                public final void o(de deVar4, int i2) {
                                                    byte b522 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    tq6 tq6Var32 = tq6Var6;
                                                    switch (b522) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, !tq6Var.n.permanent && wq6Var.q0);
                            final byte b6 = 4;
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: qq6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b42 = 1;
                                    switch (b6) {
                                        case 0:
                                            final tq6 tq6Var2 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = tq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(tq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ii6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ii6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ii6.M0(2131751557, null), new vd() { // from class: rq6
                                                @Override // vd
                                                public final void o(de deVar4, int i2) {
                                                    byte b522 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    tq6 tq6Var32 = tq6Var2;
                                                    switch (b522) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            tq6 tq6Var3 = tq6Var;
                                            try {
                                                if (tq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tq6Var3.n.link));
                                                    m41.j(tq6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            tq6 tq6Var4 = tq6Var;
                                            wq6 wq6Var2 = tq6Var4.L;
                                            try {
                                                if (tq6Var4.n.link != null) {
                                                    Context context2 = tq6Var4.getContext();
                                                    String str3 = tq6Var4.n.link;
                                                    wq6Var2.showDialog(new sq6(tq6Var4, context2, str3, str3, wq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            tq6 tq6Var5 = tq6Var;
                                            wq6 wq6Var3 = tq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tq6Var5.n;
                                            nc6 nc6Var2 = new nc6(1, wq6Var3.n);
                                            nc6Var2.T = wq6Var3.t0;
                                            nc6Var2.e0(tL_chatInviteExported2);
                                            wq6Var3.presentFragment(nc6Var2);
                                            break;
                                        default:
                                            final tq6 tq6Var6 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = tq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(tq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ii6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ii6.M0(2131745662, null);
                                            final byte b52 = 0;
                                            alertDialog$Builder5.j(ii6.M0(2131745663, null), new vd() { // from class: rq6
                                                @Override // vd
                                                public final void o(de deVar4, int i2) {
                                                    byte b522 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    tq6 tq6Var32 = tq6Var6;
                                                    switch (b522) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, ii6.M0(2131745662, null), wq6Var.q0, true);
                        }
                        I.Z(wq6Var.b.b1(tq6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            default:
                ((u07) obj).dismiss();
                break;
        }
    }
}

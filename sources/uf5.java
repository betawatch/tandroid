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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uf5(Object obj, byte b) {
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
                ((wf5) obj).dismiss();
                break;
            case 1:
                jh5 jh5Var = (jh5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                jh5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                break;
            case 2:
                ((qh5) obj).f(false);
                break;
            case 3:
                th5 th5Var = (th5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(th5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    th5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 4:
                ff5 ff5Var = (ff5) obj;
                ff5Var.A0(ff5Var.m1);
                ff5Var.dismiss();
                break;
            case 5:
                yi2 yi2Var = (yi2) obj;
                CheckBoxBase checkBoxBase = yi2Var.a;
                yi2Var.a(!checkBoxBase.q, true);
                pk7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 6:
                xi5 xi5Var = (xi5) obj;
                xi5Var.d(xi5Var);
                break;
            case 7:
                ((zi5) obj).b.b1(19);
                break;
            case 8:
                pj5 pj5Var = ((nj5) obj).J;
                pj5Var.Y = null;
                pj5Var.a0.b();
                pj5Var.h.b();
                pj5Var.m0();
                pj5Var.x0();
                break;
            case 9:
                uj5 uj5Var = (uj5) obj;
                uj5Var.M.n(uj5Var.x != null, new ya5(uj5Var, (byte) 11), new o1(uj5Var, (byte) 24), 0);
                uj5Var.Q.I(0);
                uj5Var.Q.L(43);
                uj5Var.f.d();
                break;
            case 10:
                ((ik5) obj).d.i0(null);
                break;
            case 11:
                ((uk5) obj).dismiss();
                break;
            case 12:
                rl5 rl5Var = (rl5) obj;
                rl5Var.a0(!rl5Var.E, true);
                sk7 sk7Var = rl5Var.r;
                boolean z = rl5Var.E;
                ValueAnimator valueAnimator = sk7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(sk7Var.e, z ? 1.0f : 0.0f);
                sk7Var.f = ofFloat;
                ofFloat.addUpdateListener(new lf0(sk7Var, (byte) 8));
                sk7Var.f.addListener(new xk4((byte) 14, sk7Var, z));
                sk7Var.f.setDuration(320L);
                sk7Var.f.setInterpolator(a73.h);
                sk7Var.f.start();
                break;
            case 13:
                ((aw5) obj).dismiss();
                break;
            case 14:
                ((gz5) obj).f0();
                break;
            case 15:
                ((l06) obj).performClick();
                break;
            case 16:
                b36 b36Var = (b36) obj;
                b36Var.u1 = pk7.u1(b36Var.a).l1(fc7.F1(b36Var.s1));
                b36Var.v1 = true;
                b36Var.dismiss();
                break;
            case 17:
                d36 d36Var = (d36) obj;
                d36Var.h1 = true;
                d36Var.dismiss();
                break;
            case 18:
                ((j36) obj).dismiss();
                break;
            case 19:
                ((ga5) obj).run();
                break;
            case 20:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.G1;
                ArrayList arrayList = launchActivity.D0;
                launchActivity.G0 = null;
                launchActivity.u0(new LanguageSelectActivity());
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((Dialog) arrayList.get(i)).isShowing()) {
                        ((Dialog) arrayList.get(i)).dismiss();
                    }
                }
                arrayList.clear();
                break;
            case 21:
                ((ud6) obj).performClick();
                break;
            case 22:
                bd6 bd6Var = (bd6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bd6Var.getParentActivity());
                String M0 = wi6.M0(2131745615, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = wi6.M0(2131745612, null);
                alertDialog$Builder.j(wi6.M0(2131745613, null), new rc6(bd6Var, r6 ? (byte) 1 : (byte) 0));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                bd6Var.showDialog(deVar);
                break;
            case 23:
                ((kf8) obj).p(!r13.g0, true);
                break;
            case 24:
                ((dk6) obj).J();
                break;
            case 25:
                final gn6 gn6Var = (gn6) obj;
                cp6 cp6Var = gn6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(cp6Var.getParentActivity());
                String M02 = wi6.M0(2131745660, "RestorePasswordNoEmailTitle");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                deVar2.U = wi6.M0(2131745664, "RestoreEmailTroubleText");
                String M03 = wi6.M0(2131747424, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new vd() { // from class: en6
                    @Override // vd
                    public final void u(de deVar3, int i2) {
                        byte b3 = objArr3;
                        gn6 gn6Var2 = gn6Var;
                        switch (b3) {
                            case 0:
                                gn6Var2.E.T1(6, true, new Bundle(), true);
                                break;
                            default:
                                gn6Var2.E.Y1(gn6Var2.r, gn6Var2.s, gn6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = wi6.M0(2131745706, null);
                final byte b3 = r6 ? (byte) 1 : (byte) 0;
                alertDialog$Builder2.g(M04, new vd() { // from class: en6
                    @Override // vd
                    public final void u(de deVar3, int i2) {
                        byte b32 = b3;
                        gn6 gn6Var2 = gn6Var;
                        switch (b32) {
                            case 0:
                                gn6Var2.E.T1(6, true, new Bundle(), true);
                                break;
                            default:
                                gn6Var2.E.Y1(gn6Var2.r, gn6Var2.s, gn6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = cp6Var.showDialog(deVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 26:
                on6 on6Var = (on6) obj;
                cp6 cp6Var2 = on6Var.H;
                if (cp6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(cp6Var2.getParentActivity());
                    String M05 = wi6.M0(2131745688, "ResetMyAccountWarning");
                    de deVar3 = alertDialog$Builder3.a;
                    deVar3.S = M05;
                    deVar3.U = wi6.M0(2131745686, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(wi6.M0(2131745687, "ResetMyAccountWarningReset"), new c45((Object) on6Var, (byte) 29));
                    alertDialog$Builder3.g(wi6.M0(2131752564, "Cancel"), null);
                    cp6Var2.showDialog(deVar3);
                    break;
                }
                break;
            case 27:
                qn6 qn6Var = (qn6) obj;
                xw7.e().a(new id0(qn6Var, b2), xw7.k5);
                Context context = qn6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = l21.h;
                raf.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                ne4 a = m2f.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new t64(qn6Var, a, (byte) 26));
                break;
            case 28:
                xq6 xq6Var = (xq6) obj;
                xq6Var.M.c(xq6Var, true);
                break;
            default:
                final lr6 lr6Var = (lr6) obj;
                or6 or6Var = lr6Var.L;
                if (lr6Var.n != null) {
                    View view2 = or6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        g16 I = g16.I((ViewGroup) view2, null, lr6Var);
                        if (lr6Var.n.revoked) {
                            String M06 = wi6.M0(2131751554, null);
                            final Object[] objArr4 = objArr2 == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M06, new Runnable() { // from class: ir6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b4 = 1;
                                    switch (objArr4) {
                                        case 0:
                                            final lr6 lr6Var2 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = lr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(lr6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = wi6.M0(2131751490, null);
                                            alertDialog$Builder4.a.U = wi6.M0(2131751489, null);
                                            alertDialog$Builder4.j(wi6.M0(2131751554, null), new vd() { // from class: jr6
                                                @Override // vd
                                                public final void u(de deVar4, int i2) {
                                                    byte b5 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    lr6 lr6Var3 = lr6Var2;
                                                    switch (b5) {
                                                        case 0:
                                                            lr6Var3.L.j0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            lr6Var3.L.e0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            lr6 lr6Var3 = lr6Var;
                                            try {
                                                if (lr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lr6Var3.n.link));
                                                    j41.j(lr6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            lr6 lr6Var4 = lr6Var;
                                            or6 or6Var2 = lr6Var4.L;
                                            try {
                                                if (lr6Var4.n.link != null) {
                                                    Context context2 = lr6Var4.getContext();
                                                    String str3 = lr6Var4.n.link;
                                                    or6Var2.showDialog(new kr6(lr6Var4, context2, str3, str3, or6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            lr6 lr6Var5 = lr6Var;
                                            or6 or6Var3 = lr6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = lr6Var5.n;
                                            bd6 bd6Var2 = new bd6(1, or6Var3.n);
                                            bd6Var2.T = or6Var3.t0;
                                            bd6Var2.d0(tL_chatInviteExported2);
                                            or6Var3.presentFragment(bd6Var2);
                                            break;
                                        default:
                                            final lr6 lr6Var6 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = lr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(lr6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = wi6.M0(2131745615, null);
                                            alertDialog$Builder5.a.S = wi6.M0(2131745612, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(wi6.M0(2131745613, null), new vd() { // from class: jr6
                                                @Override // vd
                                                public final void u(de deVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    lr6 lr6Var32 = lr6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M07 = wi6.M0(2131751718, null);
                            final byte b4 = r6 ? (byte) 1 : (byte) 0;
                            I.b(R.drawable.msg_copy, M07, new Runnable() { // from class: ir6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b42 = 1;
                                    switch (b4) {
                                        case 0:
                                            final lr6 lr6Var2 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = lr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(lr6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = wi6.M0(2131751490, null);
                                            alertDialog$Builder4.a.U = wi6.M0(2131751489, null);
                                            alertDialog$Builder4.j(wi6.M0(2131751554, null), new vd() { // from class: jr6
                                                @Override // vd
                                                public final void u(de deVar4, int i2) {
                                                    byte b52 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    lr6 lr6Var32 = lr6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            lr6 lr6Var3 = lr6Var;
                                            try {
                                                if (lr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lr6Var3.n.link));
                                                    j41.j(lr6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            lr6 lr6Var4 = lr6Var;
                                            or6 or6Var2 = lr6Var4.L;
                                            try {
                                                if (lr6Var4.n.link != null) {
                                                    Context context2 = lr6Var4.getContext();
                                                    String str3 = lr6Var4.n.link;
                                                    or6Var2.showDialog(new kr6(lr6Var4, context2, str3, str3, or6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            lr6 lr6Var5 = lr6Var;
                                            or6 or6Var3 = lr6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = lr6Var5.n;
                                            bd6 bd6Var2 = new bd6(1, or6Var3.n);
                                            bd6Var2.T = or6Var3.t0;
                                            bd6Var2.d0(tL_chatInviteExported2);
                                            or6Var3.presentFragment(bd6Var2);
                                            break;
                                        default:
                                            final lr6 lr6Var6 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = lr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(lr6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = wi6.M0(2131745615, null);
                                            alertDialog$Builder5.a.S = wi6.M0(2131745612, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(wi6.M0(2131745613, null), new vd() { // from class: jr6
                                                @Override // vd
                                                public final void u(de deVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    lr6 lr6Var32 = lr6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, wi6.M0(2131745042, null), new Runnable() { // from class: ir6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b42 = 1;
                                    switch (b2) {
                                        case 0:
                                            final lr6 lr6Var2 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = lr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(lr6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = wi6.M0(2131751490, null);
                                            alertDialog$Builder4.a.U = wi6.M0(2131751489, null);
                                            alertDialog$Builder4.j(wi6.M0(2131751554, null), new vd() { // from class: jr6
                                                @Override // vd
                                                public final void u(de deVar4, int i2) {
                                                    byte b52 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    lr6 lr6Var32 = lr6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            lr6 lr6Var3 = lr6Var;
                                            try {
                                                if (lr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lr6Var3.n.link));
                                                    j41.j(lr6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            lr6 lr6Var4 = lr6Var;
                                            or6 or6Var2 = lr6Var4.L;
                                            try {
                                                if (lr6Var4.n.link != null) {
                                                    Context context2 = lr6Var4.getContext();
                                                    String str3 = lr6Var4.n.link;
                                                    or6Var2.showDialog(new kr6(lr6Var4, context2, str3, str3, or6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            lr6 lr6Var5 = lr6Var;
                                            or6 or6Var3 = lr6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = lr6Var5.n;
                                            bd6 bd6Var2 = new bd6(1, or6Var3.n);
                                            bd6Var2.T = or6Var3.t0;
                                            bd6Var2.d0(tL_chatInviteExported2);
                                            or6Var3.presentFragment(bd6Var2);
                                            break;
                                        default:
                                            final lr6 lr6Var6 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = lr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(lr6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = wi6.M0(2131745615, null);
                                            alertDialog$Builder5.a.S = wi6.M0(2131745612, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(wi6.M0(2131745613, null), new vd() { // from class: jr6
                                                @Override // vd
                                                public final void u(de deVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    lr6 lr6Var32 = lr6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            final byte b5 = 3;
                            I.l(R.drawable.msg_edit, wi6.M0(2131751233, null), new Runnable() { // from class: ir6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b42 = 1;
                                    switch (b5) {
                                        case 0:
                                            final lr6 lr6Var2 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = lr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(lr6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = wi6.M0(2131751490, null);
                                            alertDialog$Builder4.a.U = wi6.M0(2131751489, null);
                                            alertDialog$Builder4.j(wi6.M0(2131751554, null), new vd() { // from class: jr6
                                                @Override // vd
                                                public final void u(de deVar4, int i2) {
                                                    byte b52 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    lr6 lr6Var32 = lr6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            lr6 lr6Var3 = lr6Var;
                                            try {
                                                if (lr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lr6Var3.n.link));
                                                    j41.j(lr6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            lr6 lr6Var4 = lr6Var;
                                            or6 or6Var2 = lr6Var4.L;
                                            try {
                                                if (lr6Var4.n.link != null) {
                                                    Context context2 = lr6Var4.getContext();
                                                    String str3 = lr6Var4.n.link;
                                                    or6Var2.showDialog(new kr6(lr6Var4, context2, str3, str3, or6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            lr6 lr6Var5 = lr6Var;
                                            or6 or6Var3 = lr6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = lr6Var5.n;
                                            bd6 bd6Var2 = new bd6(1, or6Var3.n);
                                            bd6Var2.T = or6Var3.t0;
                                            bd6Var2.d0(tL_chatInviteExported2);
                                            or6Var3.presentFragment(bd6Var2);
                                            break;
                                        default:
                                            final lr6 lr6Var6 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = lr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(lr6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = wi6.M0(2131745615, null);
                                            alertDialog$Builder5.a.S = wi6.M0(2131745612, null);
                                            final byte b52 = 0;
                                            alertDialog$Builder5.j(wi6.M0(2131745613, null), new vd() { // from class: jr6
                                                @Override // vd
                                                public final void u(de deVar4, int i2) {
                                                    byte b522 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    lr6 lr6Var32 = lr6Var6;
                                                    switch (b522) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, !lr6Var.n.permanent && or6Var.q0);
                            final byte b6 = 4;
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: ir6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b42 = 1;
                                    switch (b6) {
                                        case 0:
                                            final lr6 lr6Var2 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = lr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(lr6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = wi6.M0(2131751490, null);
                                            alertDialog$Builder4.a.U = wi6.M0(2131751489, null);
                                            alertDialog$Builder4.j(wi6.M0(2131751554, null), new vd() { // from class: jr6
                                                @Override // vd
                                                public final void u(de deVar4, int i2) {
                                                    byte b522 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    lr6 lr6Var32 = lr6Var2;
                                                    switch (b522) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            lr6 lr6Var3 = lr6Var;
                                            try {
                                                if (lr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lr6Var3.n.link));
                                                    j41.j(lr6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            lr6 lr6Var4 = lr6Var;
                                            or6 or6Var2 = lr6Var4.L;
                                            try {
                                                if (lr6Var4.n.link != null) {
                                                    Context context2 = lr6Var4.getContext();
                                                    String str3 = lr6Var4.n.link;
                                                    or6Var2.showDialog(new kr6(lr6Var4, context2, str3, str3, or6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            lr6 lr6Var5 = lr6Var;
                                            or6 or6Var3 = lr6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = lr6Var5.n;
                                            bd6 bd6Var2 = new bd6(1, or6Var3.n);
                                            bd6Var2.T = or6Var3.t0;
                                            bd6Var2.d0(tL_chatInviteExported2);
                                            or6Var3.presentFragment(bd6Var2);
                                            break;
                                        default:
                                            final lr6 lr6Var6 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = lr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(lr6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = wi6.M0(2131745615, null);
                                            alertDialog$Builder5.a.S = wi6.M0(2131745612, null);
                                            final byte b52 = 0;
                                            alertDialog$Builder5.j(wi6.M0(2131745613, null), new vd() { // from class: jr6
                                                @Override // vd
                                                public final void u(de deVar4, int i2) {
                                                    byte b522 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    lr6 lr6Var32 = lr6Var6;
                                                    switch (b522) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, wi6.M0(2131745612, null), or6Var.q0, true);
                        }
                        I.Z(or6Var.b.c1(lr6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
        }
    }
}

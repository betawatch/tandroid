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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qb5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 25;
        final byte b3 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                tb5 tb5Var = (tb5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(tb5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    tb5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 1:
                e95 e95Var = (e95) obj;
                e95Var.F0(e95Var.q1);
                e95Var.dismiss();
                break;
            case 2:
                xg2 xg2Var = (xg2) obj;
                CheckBoxBase checkBoxBase = xg2Var.a;
                xg2Var.a(!checkBoxBase.q, true);
                ce7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 3:
                xc5 xc5Var = (xc5) obj;
                xc5Var.d(xc5Var);
                break;
            case 4:
                ((zc5) obj).b.Z0(19);
                break;
            case 5:
                pd5 pd5Var = ((nd5) obj).J;
                pd5Var.Y = null;
                pd5Var.a0.b();
                pd5Var.h.b();
                pd5Var.k0();
                pd5Var.u0();
                break;
            case 6:
                ((je5) obj).d.g0(null);
                break;
            case 7:
                ((ve5) obj).dismiss();
                break;
            case 8:
                sf5 sf5Var = (sf5) obj;
                sf5Var.Y(!sf5Var.E, true);
                fe7 fe7Var = sf5Var.r;
                boolean z = sf5Var.E;
                ValueAnimator valueAnimator = fe7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fe7Var.e, z ? 1.0f : 0.0f);
                fe7Var.f = ofFloat;
                ofFloat.addUpdateListener(new ce0(fe7Var, (byte) 9));
                fe7Var.f.addListener(new dg4((byte) 15, fe7Var, z));
                fe7Var.f.setDuration(320L);
                fe7Var.f.setInterpolator(t43.h);
                fe7Var.f.start();
                break;
            case 9:
                ((dq5) obj).dismiss();
                break;
            case 10:
                ((ht5) obj).d0();
                break;
            case 11:
                ((mu5) obj).performClick();
                break;
            case 12:
                cx5 cx5Var = (cx5) obj;
                cx5Var.y1 = ce7.s1(cx5Var.a).j1(y57.B1(cx5Var.w1));
                cx5Var.z1 = true;
                cx5Var.dismiss();
                break;
            case 13:
                ex5 ex5Var = (ex5) obj;
                ex5Var.l1 = true;
                ex5Var.dismiss();
                break;
            case 14:
                ((kx5) obj).dismiss();
                break;
            case 15:
                ((i75) obj).run();
                break;
            case 16:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.C1;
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
            case 17:
                ((s76) obj).performClick();
                break;
            case 18:
                y66 y66Var = (y66) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(y66Var.getParentActivity());
                String M0 = sc6.M0(2131745745, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                hdVar.S = sc6.M0(2131745742, null);
                alertDialog$Builder.j(sc6.M0(2131745743, null), new o66(y66Var, c == true ? 1 : 0));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                y66Var.showDialog(hdVar);
                break;
            case 19:
                ((a78) obj).p(!r14.g0, true);
                break;
            case 20:
                ((zd6) obj).J();
                break;
            case 21:
                final ah6 ah6Var = (ah6) obj;
                vi6 vi6Var = ah6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vi6Var.getParentActivity());
                String M02 = sc6.M0(2131745790, "RestorePasswordNoEmailTitle");
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                hdVar2.U = sc6.M0(2131745794, "RestoreEmailTroubleText");
                String M03 = sc6.M0(2131747550, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new ed() { // from class: zg6
                    @Override // ed
                    public final void w(hd hdVar3, int i2) {
                        byte b4 = objArr3;
                        ah6 ah6Var2 = ah6Var;
                        switch (b4) {
                            case 0:
                                ah6Var2.E.I1(6, true, new Bundle(), true);
                                break;
                            default:
                                ah6Var2.E.N1(ah6Var2.r, ah6Var2.s, ah6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = sc6.M0(2131745836, null);
                final char c4 = c2 == true ? 1 : 0;
                alertDialog$Builder2.g(M04, new ed() { // from class: zg6
                    @Override // ed
                    public final void w(hd hdVar3, int i2) {
                        byte b4 = c4;
                        ah6 ah6Var2 = ah6Var;
                        switch (b4) {
                            case 0:
                                ah6Var2.E.I1(6, true, new Bundle(), true);
                                break;
                            default:
                                ah6Var2.E.N1(ah6Var2.r, ah6Var2.s, ah6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = vi6Var.showDialog(hdVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 22:
                ih6 ih6Var = (ih6) obj;
                vi6 vi6Var2 = ih6Var.H;
                if (vi6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(vi6Var2.getParentActivity());
                    String M05 = sc6.M0(2131745818, "ResetMyAccountWarning");
                    hd hdVar3 = alertDialog$Builder3.a;
                    hdVar3.S = M05;
                    hdVar3.U = sc6.M0(2131745816, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(sc6.M0(2131745817, "ResetMyAccountWarningReset"), new b15((Object) ih6Var, (byte) 28));
                    alertDialog$Builder3.g(sc6.M0(2131752562, "Cancel"), null);
                    vi6Var2.showDialog(hdVar3);
                    break;
                }
                break;
            case 23:
                kh6 kh6Var = (kh6) obj;
                ep7.e().a(new zb0(kh6Var, b3), ep7.f5);
                Context context = kh6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = g11.h;
                vye.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                mb4 a = pqe.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new d44(kh6Var, a, b2));
                break;
            case 24:
                qk6 qk6Var = (qk6) obj;
                qk6Var.M.a(qk6Var, true);
                break;
            case 25:
                final el6 el6Var = (el6) obj;
                hl6 hl6Var = el6Var.L;
                if (el6Var.n != null) {
                    View view2 = hl6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        gv5 I = gv5.I((ViewGroup) view2, null, el6Var);
                        if (el6Var.n.revoked) {
                            String M06 = sc6.M0(2131751555, null);
                            final Object[] objArr4 = objArr2 == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M06, new Runnable() { // from class: bl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b4 = 1;
                                    switch (objArr4) {
                                        case 0:
                                            final el6 el6Var2 = el6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = el6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(el6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = sc6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = sc6.M0(2131751490, null);
                                            alertDialog$Builder4.j(sc6.M0(2131751555, null), new ed() { // from class: cl6
                                                @Override // ed
                                                public final void w(hd hdVar4, int i2) {
                                                    byte b5 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    el6 el6Var3 = el6Var2;
                                                    switch (b5) {
                                                        case 0:
                                                            el6Var3.L.h0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            el6Var3.L.c0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            km8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            el6 el6Var3 = el6Var;
                                            try {
                                                if (el6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", el6Var3.n.link));
                                                    e31.j(el6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                yc4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            el6 el6Var4 = el6Var;
                                            hl6 hl6Var2 = el6Var4.L;
                                            try {
                                                if (el6Var4.n.link != null) {
                                                    Context context2 = el6Var4.getContext();
                                                    String str3 = el6Var4.n.link;
                                                    hl6Var2.showDialog(new dl6(el6Var4, context2, str3, str3, hl6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                yc4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            el6 el6Var5 = el6Var;
                                            hl6 hl6Var3 = el6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = el6Var5.n;
                                            y66 y66Var2 = new y66(1, hl6Var3.n);
                                            y66Var2.T = hl6Var3.t0;
                                            y66Var2.b0(tL_chatInviteExported2);
                                            hl6Var3.presentFragment(y66Var2);
                                            break;
                                        default:
                                            final el6 el6Var6 = el6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = el6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(el6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = sc6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = sc6.M0(2131745742, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(sc6.M0(2131745743, null), new ed() { // from class: cl6
                                                @Override // ed
                                                public final void w(hd hdVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    el6 el6Var32 = el6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            el6Var32.L.h0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            el6Var32.L.c0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            km8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M07 = sc6.M0(2131751719, null);
                            final char c5 = c3 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M07, new Runnable() { // from class: bl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b4 = 1;
                                    switch (c5) {
                                        case 0:
                                            final el6 el6Var2 = el6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = el6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(el6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = sc6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = sc6.M0(2131751490, null);
                                            alertDialog$Builder4.j(sc6.M0(2131751555, null), new ed() { // from class: cl6
                                                @Override // ed
                                                public final void w(hd hdVar4, int i2) {
                                                    byte b52 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    el6 el6Var32 = el6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            el6Var32.L.h0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            el6Var32.L.c0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            km8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            el6 el6Var3 = el6Var;
                                            try {
                                                if (el6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", el6Var3.n.link));
                                                    e31.j(el6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                yc4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            el6 el6Var4 = el6Var;
                                            hl6 hl6Var2 = el6Var4.L;
                                            try {
                                                if (el6Var4.n.link != null) {
                                                    Context context2 = el6Var4.getContext();
                                                    String str3 = el6Var4.n.link;
                                                    hl6Var2.showDialog(new dl6(el6Var4, context2, str3, str3, hl6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                yc4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            el6 el6Var5 = el6Var;
                                            hl6 hl6Var3 = el6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = el6Var5.n;
                                            y66 y66Var2 = new y66(1, hl6Var3.n);
                                            y66Var2.T = hl6Var3.t0;
                                            y66Var2.b0(tL_chatInviteExported2);
                                            hl6Var3.presentFragment(y66Var2);
                                            break;
                                        default:
                                            final el6 el6Var6 = el6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = el6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(el6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = sc6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = sc6.M0(2131745742, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(sc6.M0(2131745743, null), new ed() { // from class: cl6
                                                @Override // ed
                                                public final void w(hd hdVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    el6 el6Var32 = el6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            el6Var32.L.h0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            el6Var32.L.c0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            km8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, sc6.M0(2131745178, null), new Runnable() { // from class: bl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b4 = 1;
                                    switch (b3) {
                                        case 0:
                                            final el6 el6Var2 = el6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = el6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(el6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = sc6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = sc6.M0(2131751490, null);
                                            alertDialog$Builder4.j(sc6.M0(2131751555, null), new ed() { // from class: cl6
                                                @Override // ed
                                                public final void w(hd hdVar4, int i2) {
                                                    byte b52 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    el6 el6Var32 = el6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            el6Var32.L.h0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            el6Var32.L.c0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            km8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            el6 el6Var3 = el6Var;
                                            try {
                                                if (el6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", el6Var3.n.link));
                                                    e31.j(el6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                yc4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            el6 el6Var4 = el6Var;
                                            hl6 hl6Var2 = el6Var4.L;
                                            try {
                                                if (el6Var4.n.link != null) {
                                                    Context context2 = el6Var4.getContext();
                                                    String str3 = el6Var4.n.link;
                                                    hl6Var2.showDialog(new dl6(el6Var4, context2, str3, str3, hl6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                yc4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            el6 el6Var5 = el6Var;
                                            hl6 hl6Var3 = el6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = el6Var5.n;
                                            y66 y66Var2 = new y66(1, hl6Var3.n);
                                            y66Var2.T = hl6Var3.t0;
                                            y66Var2.b0(tL_chatInviteExported2);
                                            hl6Var3.presentFragment(y66Var2);
                                            break;
                                        default:
                                            final el6 el6Var6 = el6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = el6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(el6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = sc6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = sc6.M0(2131745742, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(sc6.M0(2131745743, null), new ed() { // from class: cl6
                                                @Override // ed
                                                public final void w(hd hdVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    el6 el6Var32 = el6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            el6Var32.L.h0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            el6Var32.L.c0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            km8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            final byte b4 = 3;
                            I.l(R.drawable.msg_edit, sc6.M0(2131751234, null), new Runnable() { // from class: bl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b42 = 1;
                                    switch (b4) {
                                        case 0:
                                            final el6 el6Var2 = el6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = el6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(el6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = sc6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = sc6.M0(2131751490, null);
                                            alertDialog$Builder4.j(sc6.M0(2131751555, null), new ed() { // from class: cl6
                                                @Override // ed
                                                public final void w(hd hdVar4, int i2) {
                                                    byte b52 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    el6 el6Var32 = el6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            el6Var32.L.h0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            el6Var32.L.c0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            km8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            el6 el6Var3 = el6Var;
                                            try {
                                                if (el6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", el6Var3.n.link));
                                                    e31.j(el6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                yc4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            el6 el6Var4 = el6Var;
                                            hl6 hl6Var2 = el6Var4.L;
                                            try {
                                                if (el6Var4.n.link != null) {
                                                    Context context2 = el6Var4.getContext();
                                                    String str3 = el6Var4.n.link;
                                                    hl6Var2.showDialog(new dl6(el6Var4, context2, str3, str3, hl6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                yc4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            el6 el6Var5 = el6Var;
                                            hl6 hl6Var3 = el6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = el6Var5.n;
                                            y66 y66Var2 = new y66(1, hl6Var3.n);
                                            y66Var2.T = hl6Var3.t0;
                                            y66Var2.b0(tL_chatInviteExported2);
                                            hl6Var3.presentFragment(y66Var2);
                                            break;
                                        default:
                                            final el6 el6Var6 = el6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = el6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(el6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = sc6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = sc6.M0(2131745742, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(sc6.M0(2131745743, null), new ed() { // from class: cl6
                                                @Override // ed
                                                public final void w(hd hdVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    el6 el6Var32 = el6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            el6Var32.L.h0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            el6Var32.L.c0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            km8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, !el6Var.n.permanent && hl6Var.q0);
                            final byte b5 = 4;
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: bl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b42 = 1;
                                    switch (b5) {
                                        case 0:
                                            final el6 el6Var2 = el6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = el6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(el6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = sc6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = sc6.M0(2131751490, null);
                                            alertDialog$Builder4.j(sc6.M0(2131751555, null), new ed() { // from class: cl6
                                                @Override // ed
                                                public final void w(hd hdVar4, int i2) {
                                                    byte b52 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    el6 el6Var32 = el6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            el6Var32.L.h0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            el6Var32.L.c0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            km8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            el6 el6Var3 = el6Var;
                                            try {
                                                if (el6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", el6Var3.n.link));
                                                    e31.j(el6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                yc4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            el6 el6Var4 = el6Var;
                                            hl6 hl6Var2 = el6Var4.L;
                                            try {
                                                if (el6Var4.n.link != null) {
                                                    Context context2 = el6Var4.getContext();
                                                    String str3 = el6Var4.n.link;
                                                    hl6Var2.showDialog(new dl6(el6Var4, context2, str3, str3, hl6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                yc4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            el6 el6Var5 = el6Var;
                                            hl6 hl6Var3 = el6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = el6Var5.n;
                                            y66 y66Var2 = new y66(1, hl6Var3.n);
                                            y66Var2.T = hl6Var3.t0;
                                            y66Var2.b0(tL_chatInviteExported2);
                                            hl6Var3.presentFragment(y66Var2);
                                            break;
                                        default:
                                            final el6 el6Var6 = el6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = el6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(el6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = sc6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = sc6.M0(2131745742, null);
                                            final byte b52 = 0;
                                            alertDialog$Builder5.j(sc6.M0(2131745743, null), new ed() { // from class: cl6
                                                @Override // ed
                                                public final void w(hd hdVar4, int i2) {
                                                    byte b522 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    el6 el6Var32 = el6Var6;
                                                    switch (b522) {
                                                        case 0:
                                                            el6Var32.L.h0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            el6Var32.L.c0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            km8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, sc6.M0(2131745742, null), hl6Var.q0, true);
                        }
                        I.Z(hl6Var.b.Y0(el6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 26:
                ((sv6) obj).dismiss();
                break;
            case 27:
                b77 b77Var = (b77) obj;
                b77.b(b77Var.getContext(), b77Var.a, b77Var.n, false, b77Var.y, new gb6(b77Var, b2), b77Var.c);
                break;
            case 28:
                g87 g87Var = (g87) obj;
                long j = g87Var.b;
                if (!g87Var.n.w4()) {
                    if (g87Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) g87Var.getParentLayout().getFragmentStack().get(g87Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof cv1) && ((cv1) eVar).e.id == j) {
                            g87Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = uv6.k(j, "chat_id");
                    k.putInt("message_id", g87Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    g87Var.presentFragment(new cv1(k));
                    break;
                }
                break;
            default:
                ((h87) obj).dismiss();
                break;
        }
    }
}

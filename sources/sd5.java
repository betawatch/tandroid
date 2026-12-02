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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sd5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sd5(Object obj, byte b) {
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
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                vd5 vd5Var = (vd5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(vd5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    vd5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 1:
                fb5 fb5Var = (fb5) obj;
                fb5Var.z0(fb5Var.m1);
                fb5Var.dismiss();
                break;
            case 2:
                qh2 qh2Var = (qh2) obj;
                CheckBoxBase checkBoxBase = qh2Var.a;
                qh2Var.a(!checkBoxBase.q, true);
                fg7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 3:
                ze5 ze5Var = (ze5) obj;
                ze5Var.d(ze5Var);
                break;
            case 4:
                ((bf5) obj).b.a1(19);
                break;
            case 5:
                rf5 rf5Var = ((pf5) obj).J;
                rf5Var.Y = null;
                rf5Var.a0.b();
                rf5Var.h.b();
                rf5Var.m0();
                rf5Var.w0();
                break;
            case 6:
                ((kg5) obj).d.i0(null);
                break;
            case 7:
                ((wg5) obj).dismiss();
                break;
            case 8:
                th5 th5Var = (th5) obj;
                th5Var.a0(!th5Var.E, true);
                ig7 ig7Var = th5Var.r;
                boolean z = th5Var.E;
                ValueAnimator valueAnimator = ig7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ig7Var.e, z ? 1.0f : 0.0f);
                ig7Var.f = ofFloat;
                ofFloat.addUpdateListener(new me0(ig7Var, (byte) 9));
                ig7Var.f.addListener(new eh4((byte) 15, ig7Var, z));
                ig7Var.f.setDuration(320L);
                ig7Var.f.setInterpolator(q53.h);
                ig7Var.f.start();
                break;
            case 9:
                ((ds5) obj).dismiss();
                break;
            case 10:
                ((iv5) obj).f0();
                break;
            case 11:
                ((nw5) obj).performClick();
                break;
            case 12:
                dz5 dz5Var = (dz5) obj;
                dz5Var.u1 = fg7.s1(dz5Var.a).j1(z77.B1(dz5Var.s1));
                dz5Var.v1 = true;
                dz5Var.dismiss();
                break;
            case 13:
                fz5 fz5Var = (fz5) obj;
                fz5Var.h1 = true;
                fz5Var.dismiss();
                break;
            case 14:
                ((lz5) obj).dismiss();
                break;
            case 15:
                ((j95) obj).run();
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
                ((t96) obj).performClick();
                break;
            case 18:
                y86 y86Var = (y86) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(y86Var.getParentActivity());
                String M0 = ue6.M0(2131745740, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                hdVar.S = ue6.M0(2131745737, null);
                alertDialog$Builder.j(ue6.M0(2131745738, null), new o86(y86Var, c == true ? 1 : 0));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                y86Var.showDialog(hdVar);
                break;
            case 19:
                ((l98) obj).p(!r12.g0, true);
                break;
            case 20:
                ((bg6) obj).J();
                break;
            case 21:
                final cj6 cj6Var = (cj6) obj;
                xk6 xk6Var = cj6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xk6Var.getParentActivity());
                String M02 = ue6.M0(2131745785, "RestorePasswordNoEmailTitle");
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                hdVar2.U = ue6.M0(2131745789, "RestoreEmailTroubleText");
                String M03 = ue6.M0(2131747545, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new ed() { // from class: bj6
                    @Override // ed
                    public final void r(hd hdVar3, int i2) {
                        byte b3 = objArr3;
                        cj6 cj6Var2 = cj6Var;
                        switch (b3) {
                            case 0:
                                cj6Var2.E.J1(6, true, new Bundle(), true);
                                break;
                            default:
                                cj6Var2.E.O1(cj6Var2.r, cj6Var2.s, cj6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = ue6.M0(2131745831, null);
                final char c4 = c2 == true ? 1 : 0;
                alertDialog$Builder2.g(M04, new ed() { // from class: bj6
                    @Override // ed
                    public final void r(hd hdVar3, int i2) {
                        byte b3 = c4;
                        cj6 cj6Var2 = cj6Var;
                        switch (b3) {
                            case 0:
                                cj6Var2.E.J1(6, true, new Bundle(), true);
                                break;
                            default:
                                cj6Var2.E.O1(cj6Var2.r, cj6Var2.s, cj6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = xk6Var.showDialog(hdVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 22:
                kj6 kj6Var = (kj6) obj;
                xk6 xk6Var2 = kj6Var.H;
                if (xk6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(xk6Var2.getParentActivity());
                    String M05 = ue6.M0(2131745813, "ResetMyAccountWarning");
                    hd hdVar3 = alertDialog$Builder3.a;
                    hdVar3.S = M05;
                    hdVar3.U = ue6.M0(2131745811, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(ue6.M0(2131745812, "ResetMyAccountWarningReset"), new t25((Object) kj6Var, (byte) 28));
                    alertDialog$Builder3.g(ue6.M0(2131752562, "Cancel"), null);
                    xk6Var2.showDialog(hdVar3);
                    break;
                }
                break;
            case 23:
                mj6 mj6Var = (mj6) obj;
                or7.e().a(new jc0(mj6Var, b2), or7.f5);
                Context context = mj6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = r11.h;
                x1f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                nc4 a = tte.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new c54(mj6Var, a, (byte) 25));
                break;
            case 24:
                rm6 rm6Var = (rm6) obj;
                rm6Var.M.a(rm6Var, true);
                break;
            case 25:
                final fn6 fn6Var = (fn6) obj;
                in6 in6Var = fn6Var.L;
                if (fn6Var.n != null) {
                    View view2 = in6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        hx5 I = hx5.I((ViewGroup) view2, null, fn6Var);
                        if (fn6Var.n.revoked) {
                            String M06 = ue6.M0(2131751555, null);
                            final Object[] objArr4 = objArr2 == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M06, new Runnable() { // from class: cn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (objArr4) {
                                        case 0:
                                            final fn6 fn6Var2 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = fn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(fn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ue6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ue6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ue6.M0(2131751555, null), new ed() { // from class: dn6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b4 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    fn6 fn6Var3 = fn6Var2;
                                                    switch (b4) {
                                                        case 0:
                                                            fn6Var3.L.j0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            fn6Var3.L.e0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            fn6 fn6Var3 = fn6Var;
                                            try {
                                                if (fn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fn6Var3.n.link));
                                                    p31.j(fn6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                zd4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            fn6 fn6Var4 = fn6Var;
                                            in6 in6Var2 = fn6Var4.L;
                                            try {
                                                if (fn6Var4.n.link != null) {
                                                    Context context2 = fn6Var4.getContext();
                                                    String str3 = fn6Var4.n.link;
                                                    in6Var2.showDialog(new en6(fn6Var4, context2, str3, str3, in6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                zd4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            fn6 fn6Var5 = fn6Var;
                                            in6 in6Var3 = fn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = fn6Var5.n;
                                            y86 y86Var2 = new y86(1, in6Var3.n);
                                            y86Var2.T = in6Var3.t0;
                                            y86Var2.d0(tL_chatInviteExported2);
                                            in6Var3.presentFragment(y86Var2);
                                            break;
                                        default:
                                            final fn6 fn6Var6 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = fn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(fn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ue6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = ue6.M0(2131745737, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(ue6.M0(2131745738, null), new ed() { // from class: dn6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    fn6 fn6Var32 = fn6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M07 = ue6.M0(2131751719, null);
                            final char c5 = c3 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M07, new Runnable() { // from class: cn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (c5) {
                                        case 0:
                                            final fn6 fn6Var2 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = fn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(fn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ue6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ue6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ue6.M0(2131751555, null), new ed() { // from class: dn6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    fn6 fn6Var32 = fn6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            fn6 fn6Var3 = fn6Var;
                                            try {
                                                if (fn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fn6Var3.n.link));
                                                    p31.j(fn6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                zd4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            fn6 fn6Var4 = fn6Var;
                                            in6 in6Var2 = fn6Var4.L;
                                            try {
                                                if (fn6Var4.n.link != null) {
                                                    Context context2 = fn6Var4.getContext();
                                                    String str3 = fn6Var4.n.link;
                                                    in6Var2.showDialog(new en6(fn6Var4, context2, str3, str3, in6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                zd4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            fn6 fn6Var5 = fn6Var;
                                            in6 in6Var3 = fn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = fn6Var5.n;
                                            y86 y86Var2 = new y86(1, in6Var3.n);
                                            y86Var2.T = in6Var3.t0;
                                            y86Var2.d0(tL_chatInviteExported2);
                                            in6Var3.presentFragment(y86Var2);
                                            break;
                                        default:
                                            final fn6 fn6Var6 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = fn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(fn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ue6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = ue6.M0(2131745737, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(ue6.M0(2131745738, null), new ed() { // from class: dn6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    fn6 fn6Var32 = fn6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, ue6.M0(2131745173, null), new Runnable() { // from class: cn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (b2) {
                                        case 0:
                                            final fn6 fn6Var2 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = fn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(fn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ue6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ue6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ue6.M0(2131751555, null), new ed() { // from class: dn6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    fn6 fn6Var32 = fn6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            fn6 fn6Var3 = fn6Var;
                                            try {
                                                if (fn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fn6Var3.n.link));
                                                    p31.j(fn6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                zd4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            fn6 fn6Var4 = fn6Var;
                                            in6 in6Var2 = fn6Var4.L;
                                            try {
                                                if (fn6Var4.n.link != null) {
                                                    Context context2 = fn6Var4.getContext();
                                                    String str3 = fn6Var4.n.link;
                                                    in6Var2.showDialog(new en6(fn6Var4, context2, str3, str3, in6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                zd4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            fn6 fn6Var5 = fn6Var;
                                            in6 in6Var3 = fn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = fn6Var5.n;
                                            y86 y86Var2 = new y86(1, in6Var3.n);
                                            y86Var2.T = in6Var3.t0;
                                            y86Var2.d0(tL_chatInviteExported2);
                                            in6Var3.presentFragment(y86Var2);
                                            break;
                                        default:
                                            final fn6 fn6Var6 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = fn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(fn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ue6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = ue6.M0(2131745737, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(ue6.M0(2131745738, null), new ed() { // from class: dn6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    fn6 fn6Var32 = fn6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            final byte b3 = 3;
                            I.l(R.drawable.msg_edit, ue6.M0(2131751234, null), new Runnable() { // from class: cn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b32 = 1;
                                    switch (b3) {
                                        case 0:
                                            final fn6 fn6Var2 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = fn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(fn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ue6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ue6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ue6.M0(2131751555, null), new ed() { // from class: dn6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b32;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    fn6 fn6Var32 = fn6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            fn6 fn6Var3 = fn6Var;
                                            try {
                                                if (fn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fn6Var3.n.link));
                                                    p31.j(fn6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                zd4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            fn6 fn6Var4 = fn6Var;
                                            in6 in6Var2 = fn6Var4.L;
                                            try {
                                                if (fn6Var4.n.link != null) {
                                                    Context context2 = fn6Var4.getContext();
                                                    String str3 = fn6Var4.n.link;
                                                    in6Var2.showDialog(new en6(fn6Var4, context2, str3, str3, in6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                zd4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            fn6 fn6Var5 = fn6Var;
                                            in6 in6Var3 = fn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = fn6Var5.n;
                                            y86 y86Var2 = new y86(1, in6Var3.n);
                                            y86Var2.T = in6Var3.t0;
                                            y86Var2.d0(tL_chatInviteExported2);
                                            in6Var3.presentFragment(y86Var2);
                                            break;
                                        default:
                                            final fn6 fn6Var6 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = fn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(fn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ue6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = ue6.M0(2131745737, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(ue6.M0(2131745738, null), new ed() { // from class: dn6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    fn6 fn6Var32 = fn6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, !fn6Var.n.permanent && in6Var.q0);
                            final byte b4 = 4;
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: cn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b32 = 1;
                                    switch (b4) {
                                        case 0:
                                            final fn6 fn6Var2 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = fn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(fn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ue6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ue6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ue6.M0(2131751555, null), new ed() { // from class: dn6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b32;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    fn6 fn6Var32 = fn6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            fn6 fn6Var3 = fn6Var;
                                            try {
                                                if (fn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fn6Var3.n.link));
                                                    p31.j(fn6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                zd4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            fn6 fn6Var4 = fn6Var;
                                            in6 in6Var2 = fn6Var4.L;
                                            try {
                                                if (fn6Var4.n.link != null) {
                                                    Context context2 = fn6Var4.getContext();
                                                    String str3 = fn6Var4.n.link;
                                                    in6Var2.showDialog(new en6(fn6Var4, context2, str3, str3, in6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                zd4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            fn6 fn6Var5 = fn6Var;
                                            in6 in6Var3 = fn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = fn6Var5.n;
                                            y86 y86Var2 = new y86(1, in6Var3.n);
                                            y86Var2.T = in6Var3.t0;
                                            y86Var2.d0(tL_chatInviteExported2);
                                            in6Var3.presentFragment(y86Var2);
                                            break;
                                        default:
                                            final fn6 fn6Var6 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = fn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(fn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ue6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = ue6.M0(2131745737, null);
                                            final byte b42 = 0;
                                            alertDialog$Builder5.j(ue6.M0(2131745738, null), new ed() { // from class: dn6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b422 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    fn6 fn6Var32 = fn6Var6;
                                                    switch (b422) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, ue6.M0(2131745737, null), in6Var.q0, true);
                        }
                        I.Z(in6Var.b.Z0(fn6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 26:
                ((sx6) obj).dismiss();
                break;
            case 27:
                d97 d97Var = (d97) obj;
                d97.b(d97Var.getContext(), d97Var.a, d97Var.n, false, d97Var.y, new f96(d97Var, (byte) 29), d97Var.c);
                break;
            case 28:
                ia7 ia7Var = (ia7) obj;
                long j = ia7Var.b;
                if (!ia7Var.n.w4()) {
                    if (ia7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) ia7Var.getParentLayout().getFragmentStack().get(ia7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof ov1) && ((ov1) eVar).e.id == j) {
                            ia7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = rw6.k(j, "chat_id");
                    k.putInt("message_id", ia7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    ia7Var.presentFragment(new ov1(k));
                    break;
                }
                break;
            default:
                ((ka7) obj).dismiss();
                break;
        }
    }
}

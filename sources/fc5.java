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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fc5(Object obj, byte b) {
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
        char c4 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((mc5) obj).f(false);
                break;
            case 1:
                pc5 pc5Var = (pc5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(pc5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    pc5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 2:
                z95 z95Var = (z95) obj;
                z95Var.F0(z95Var.q1);
                z95Var.dismiss();
                break;
            case 3:
                vh2 vh2Var = (vh2) obj;
                CheckBoxBase checkBoxBase = vh2Var.a;
                vh2Var.a(!checkBoxBase.q, true);
                ye7.f1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 4:
                td5 td5Var = (td5) obj;
                td5Var.d(td5Var);
                break;
            case 5:
                ((vd5) obj).b.a1(19);
                break;
            case 6:
                le5 le5Var = ((je5) obj).J;
                le5Var.Y = null;
                le5Var.a0.b();
                le5Var.h.b();
                le5Var.m0();
                le5Var.w0();
                break;
            case 7:
                ((ef5) obj).d.i0(null);
                break;
            case 8:
                ((qf5) obj).dismiss();
                break;
            case 9:
                ng5 ng5Var = (ng5) obj;
                ng5Var.a0(!ng5Var.E, true);
                bf7 bf7Var = ng5Var.r;
                boolean z = ng5Var.E;
                ValueAnimator valueAnimator = bf7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(bf7Var.e, z ? 1.0f : 0.0f);
                bf7Var.f = ofFloat;
                ofFloat.addUpdateListener(new cf0(bf7Var, (byte) 9));
                bf7Var.f.addListener(new kg4((byte) 15, bf7Var, z));
                bf7Var.f.setDuration(320L);
                bf7Var.f.setInterpolator(r53.h);
                bf7Var.f.start();
                break;
            case 10:
                ((zq5) obj).dismiss();
                break;
            case 11:
                ((cu5) obj).f0();
                break;
            case 12:
                ((hv5) obj).performClick();
                break;
            case 13:
                xx5 xx5Var = (xx5) obj;
                xx5Var.y1 = ye7.t1(xx5Var.a).k1(s67.B1(xx5Var.w1));
                xx5Var.z1 = true;
                xx5Var.dismiss();
                break;
            case 14:
                zx5 zx5Var = (zx5) obj;
                zx5Var.l1 = true;
                zx5Var.dismiss();
                break;
            case 15:
                ((fy5) obj).dismiss();
                break;
            case 16:
                ((d85) obj).run();
                break;
            case 17:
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
            case 18:
                ((n86) obj).performClick();
                break;
            case 19:
                t76 t76Var = (t76) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(t76Var.getParentActivity());
                String M0 = nd6.M0(2131745721, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.U = M0;
                ieVar.S = nd6.M0(2131745718, null);
                alertDialog$Builder.j(nd6.M0(2131745719, null), new j76(t76Var, c == true ? 1 : 0));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                t76Var.showDialog(ieVar);
                break;
            case 20:
                ((k78) obj).p(!r12.g0, true);
                break;
            case 21:
                ((ue6) obj).J();
                break;
            case 22:
                final wh6 wh6Var = (wh6) obj;
                rj6 rj6Var = wh6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rj6Var.getParentActivity());
                String M02 = nd6.M0(2131745766, "RestorePasswordNoEmailTitle");
                ie ieVar2 = alertDialog$Builder2.a;
                ieVar2.S = M02;
                ieVar2.U = nd6.M0(2131745770, "RestoreEmailTroubleText");
                String M03 = nd6.M0(2131747526, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new fe() { // from class: vh6
                    @Override // fe
                    public final void v(ie ieVar3, int i2) {
                        byte b3 = objArr3;
                        wh6 wh6Var2 = wh6Var;
                        switch (b3) {
                            case 0:
                                wh6Var2.E.J1(6, true, new Bundle(), true);
                                break;
                            default:
                                wh6Var2.E.O1(wh6Var2.r, wh6Var2.s, wh6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = nd6.M0(2131745812, null);
                final char c5 = c2 == true ? 1 : 0;
                alertDialog$Builder2.g(M04, new fe() { // from class: vh6
                    @Override // fe
                    public final void v(ie ieVar3, int i2) {
                        byte b3 = c5;
                        wh6 wh6Var2 = wh6Var;
                        switch (b3) {
                            case 0:
                                wh6Var2.E.J1(6, true, new Bundle(), true);
                                break;
                            default:
                                wh6Var2.E.O1(wh6Var2.r, wh6Var2.s, wh6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = rj6Var.showDialog(ieVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 23:
                ei6 ei6Var = (ei6) obj;
                rj6 rj6Var2 = ei6Var.H;
                if (rj6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(rj6Var2.getParentActivity());
                    String M05 = nd6.M0(2131745794, "ResetMyAccountWarning");
                    ie ieVar3 = alertDialog$Builder3.a;
                    ieVar3.S = M05;
                    ieVar3.U = nd6.M0(2131745792, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(nd6.M0(2131745793, "ResetMyAccountWarningReset"), new lh6(ei6Var, c3 == true ? 1 : 0));
                    alertDialog$Builder3.g(nd6.M0(2131752538, "Cancel"), null);
                    rj6Var2.showDialog(ieVar3);
                    break;
                }
                break;
            case 24:
                gi6 gi6Var = (gi6) obj;
                op7.e().a(new zc0(gi6Var, b2), op7.f5);
                Context context = gi6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = f21.h;
                hze.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                tb4 a = cre.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new z44(gi6Var, a, (byte) 25));
                break;
            case 25:
                ll6 ll6Var = (ll6) obj;
                ll6Var.M.a(ll6Var, true);
                break;
            case 26:
                final zl6 zl6Var = (zl6) obj;
                cm6 cm6Var = zl6Var.L;
                if (zl6Var.n != null) {
                    View view2 = cm6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        bw5 G = bw5.G((ViewGroup) view2, null, zl6Var);
                        if (zl6Var.n.revoked) {
                            String M06 = nd6.M0(2131751531, null);
                            final Object[] objArr4 = objArr2 == true ? 1 : 0;
                            G.b(R.drawable.msg_delete, M06, new Runnable() { // from class: wl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (objArr4) {
                                        case 0:
                                            final zl6 zl6Var2 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zl6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = nd6.M0(2131751467, null);
                                            alertDialog$Builder4.a.U = nd6.M0(2131751466, null);
                                            alertDialog$Builder4.j(nd6.M0(2131751531, null), new fe() { // from class: xl6
                                                @Override // fe
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b4 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    zl6 zl6Var3 = zl6Var2;
                                                    switch (b4) {
                                                        case 0:
                                                            zl6Var3.L.j0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            zl6Var3.L.e0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            zl6 zl6Var3 = zl6Var;
                                            try {
                                                if (zl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zl6Var3.n.link));
                                                    d41.j(zl6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            zl6 zl6Var4 = zl6Var;
                                            cm6 cm6Var2 = zl6Var4.L;
                                            try {
                                                if (zl6Var4.n.link != null) {
                                                    Context context2 = zl6Var4.getContext();
                                                    String str3 = zl6Var4.n.link;
                                                    cm6Var2.showDialog(new yl6(zl6Var4, context2, str3, str3, cm6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                fd4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            zl6 zl6Var5 = zl6Var;
                                            cm6 cm6Var3 = zl6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zl6Var5.n;
                                            t76 t76Var2 = new t76(1, cm6Var3.n);
                                            t76Var2.T = cm6Var3.t0;
                                            t76Var2.d0(tL_chatInviteExported2);
                                            cm6Var3.presentFragment(t76Var2);
                                            break;
                                        default:
                                            final zl6 zl6Var6 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zl6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = nd6.M0(2131745721, null);
                                            alertDialog$Builder5.a.S = nd6.M0(2131745718, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(nd6.M0(2131745719, null), new fe() { // from class: xl6
                                                @Override // fe
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zl6 zl6Var32 = zl6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M07 = nd6.M0(2131751695, null);
                            final char c6 = c4 == true ? 1 : 0;
                            G.b(R.drawable.msg_copy, M07, new Runnable() { // from class: wl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (c6) {
                                        case 0:
                                            final zl6 zl6Var2 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zl6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = nd6.M0(2131751467, null);
                                            alertDialog$Builder4.a.U = nd6.M0(2131751466, null);
                                            alertDialog$Builder4.j(nd6.M0(2131751531, null), new fe() { // from class: xl6
                                                @Override // fe
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b42 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    zl6 zl6Var32 = zl6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            zl6 zl6Var3 = zl6Var;
                                            try {
                                                if (zl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zl6Var3.n.link));
                                                    d41.j(zl6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            zl6 zl6Var4 = zl6Var;
                                            cm6 cm6Var2 = zl6Var4.L;
                                            try {
                                                if (zl6Var4.n.link != null) {
                                                    Context context2 = zl6Var4.getContext();
                                                    String str3 = zl6Var4.n.link;
                                                    cm6Var2.showDialog(new yl6(zl6Var4, context2, str3, str3, cm6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                fd4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            zl6 zl6Var5 = zl6Var;
                                            cm6 cm6Var3 = zl6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zl6Var5.n;
                                            t76 t76Var2 = new t76(1, cm6Var3.n);
                                            t76Var2.T = cm6Var3.t0;
                                            t76Var2.d0(tL_chatInviteExported2);
                                            cm6Var3.presentFragment(t76Var2);
                                            break;
                                        default:
                                            final zl6 zl6Var6 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zl6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = nd6.M0(2131745721, null);
                                            alertDialog$Builder5.a.S = nd6.M0(2131745718, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(nd6.M0(2131745719, null), new fe() { // from class: xl6
                                                @Override // fe
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zl6 zl6Var32 = zl6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            G.b(R.drawable.msg_share, nd6.M0(2131745154, null), new Runnable() { // from class: wl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (b2) {
                                        case 0:
                                            final zl6 zl6Var2 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zl6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = nd6.M0(2131751467, null);
                                            alertDialog$Builder4.a.U = nd6.M0(2131751466, null);
                                            alertDialog$Builder4.j(nd6.M0(2131751531, null), new fe() { // from class: xl6
                                                @Override // fe
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b42 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    zl6 zl6Var32 = zl6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            zl6 zl6Var3 = zl6Var;
                                            try {
                                                if (zl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zl6Var3.n.link));
                                                    d41.j(zl6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            zl6 zl6Var4 = zl6Var;
                                            cm6 cm6Var2 = zl6Var4.L;
                                            try {
                                                if (zl6Var4.n.link != null) {
                                                    Context context2 = zl6Var4.getContext();
                                                    String str3 = zl6Var4.n.link;
                                                    cm6Var2.showDialog(new yl6(zl6Var4, context2, str3, str3, cm6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                fd4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            zl6 zl6Var5 = zl6Var;
                                            cm6 cm6Var3 = zl6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zl6Var5.n;
                                            t76 t76Var2 = new t76(1, cm6Var3.n);
                                            t76Var2.T = cm6Var3.t0;
                                            t76Var2.d0(tL_chatInviteExported2);
                                            cm6Var3.presentFragment(t76Var2);
                                            break;
                                        default:
                                            final zl6 zl6Var6 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zl6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = nd6.M0(2131745721, null);
                                            alertDialog$Builder5.a.S = nd6.M0(2131745718, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(nd6.M0(2131745719, null), new fe() { // from class: xl6
                                                @Override // fe
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zl6 zl6Var32 = zl6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            final byte b3 = 3;
                            G.k(R.drawable.msg_edit, nd6.M0(2131751210, null), new Runnable() { // from class: wl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b32 = 1;
                                    switch (b3) {
                                        case 0:
                                            final zl6 zl6Var2 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zl6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = nd6.M0(2131751467, null);
                                            alertDialog$Builder4.a.U = nd6.M0(2131751466, null);
                                            alertDialog$Builder4.j(nd6.M0(2131751531, null), new fe() { // from class: xl6
                                                @Override // fe
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b42 = b32;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    zl6 zl6Var32 = zl6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            zl6 zl6Var3 = zl6Var;
                                            try {
                                                if (zl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zl6Var3.n.link));
                                                    d41.j(zl6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            zl6 zl6Var4 = zl6Var;
                                            cm6 cm6Var2 = zl6Var4.L;
                                            try {
                                                if (zl6Var4.n.link != null) {
                                                    Context context2 = zl6Var4.getContext();
                                                    String str3 = zl6Var4.n.link;
                                                    cm6Var2.showDialog(new yl6(zl6Var4, context2, str3, str3, cm6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                fd4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            zl6 zl6Var5 = zl6Var;
                                            cm6 cm6Var3 = zl6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zl6Var5.n;
                                            t76 t76Var2 = new t76(1, cm6Var3.n);
                                            t76Var2.T = cm6Var3.t0;
                                            t76Var2.d0(tL_chatInviteExported2);
                                            cm6Var3.presentFragment(t76Var2);
                                            break;
                                        default:
                                            final zl6 zl6Var6 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zl6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = nd6.M0(2131745721, null);
                                            alertDialog$Builder5.a.S = nd6.M0(2131745718, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(nd6.M0(2131745719, null), new fe() { // from class: xl6
                                                @Override // fe
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zl6 zl6Var32 = zl6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, !zl6Var.n.permanent && cm6Var.q0);
                            final byte b4 = 4;
                            G.l(R.drawable.msg_delete, new Runnable() { // from class: wl6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b32 = 1;
                                    switch (b4) {
                                        case 0:
                                            final zl6 zl6Var2 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zl6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = nd6.M0(2131751467, null);
                                            alertDialog$Builder4.a.U = nd6.M0(2131751466, null);
                                            alertDialog$Builder4.j(nd6.M0(2131751531, null), new fe() { // from class: xl6
                                                @Override // fe
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b42 = b32;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    zl6 zl6Var32 = zl6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            zl6 zl6Var3 = zl6Var;
                                            try {
                                                if (zl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zl6Var3.n.link));
                                                    d41.j(zl6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            zl6 zl6Var4 = zl6Var;
                                            cm6 cm6Var2 = zl6Var4.L;
                                            try {
                                                if (zl6Var4.n.link != null) {
                                                    Context context2 = zl6Var4.getContext();
                                                    String str3 = zl6Var4.n.link;
                                                    cm6Var2.showDialog(new yl6(zl6Var4, context2, str3, str3, cm6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                fd4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            zl6 zl6Var5 = zl6Var;
                                            cm6 cm6Var3 = zl6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zl6Var5.n;
                                            t76 t76Var2 = new t76(1, cm6Var3.n);
                                            t76Var2.T = cm6Var3.t0;
                                            t76Var2.d0(tL_chatInviteExported2);
                                            cm6Var3.presentFragment(t76Var2);
                                            break;
                                        default:
                                            final zl6 zl6Var6 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zl6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = nd6.M0(2131745721, null);
                                            alertDialog$Builder5.a.S = nd6.M0(2131745718, null);
                                            final byte b42 = 0;
                                            alertDialog$Builder5.j(nd6.M0(2131745719, null), new fe() { // from class: xl6
                                                @Override // fe
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b422 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zl6 zl6Var32 = zl6Var6;
                                                    switch (b422) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, nd6.M0(2131745718, null), cm6Var.q0, true);
                        }
                        G.X(cm6Var.b.X0(zl6Var, false));
                        G.a0();
                        break;
                    }
                }
                break;
            case 27:
                ((mw6) obj).dismiss();
                break;
            case 28:
                v77 v77Var = (v77) obj;
                v77.b(v77Var.getContext(), v77Var.a, v77Var.n, false, v77Var.y, new z76(v77Var, (byte) 29), v77Var.c);
                break;
            default:
                a97 a97Var = (a97) obj;
                long j = a97Var.b;
                if (!a97Var.n.w4()) {
                    if (a97Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) a97Var.getParentLayout().getFragmentStack().get(a97Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof zv1) && ((zv1) eVar).e.id == j) {
                            a97Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = ow6.k(j, "chat_id");
                    k.putInt("message_id", a97Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    a97Var.presentFragment(new zv1(k));
                    break;
                }
                break;
        }
    }
}

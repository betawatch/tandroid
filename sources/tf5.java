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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tf5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        final byte b2 = 3;
        final byte b3 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                yf5 yf5Var = (yf5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                yf5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                break;
            case 1:
                ((fg5) obj).f(false);
                break;
            case 2:
                ig5 ig5Var = (ig5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(ig5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    ig5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 3:
                ud5 ud5Var = (ud5) obj;
                ud5Var.z0(ud5Var.m1);
                ud5Var.dismiss();
                break;
            case 4:
                mi2 mi2Var = (mi2) obj;
                CheckBoxBase checkBoxBase = mi2Var.a;
                mi2Var.a(!checkBoxBase.q, true);
                xi7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 5:
                mh5 mh5Var = (mh5) obj;
                mh5Var.d(mh5Var);
                break;
            case 6:
                ((oh5) obj).b.a1(19);
                break;
            case 7:
                ei5 ei5Var = ((ci5) obj).J;
                ei5Var.Y = null;
                ei5Var.a0.b();
                ei5Var.h.b();
                ei5Var.m0();
                ei5Var.w0();
                break;
            case 8:
                ((yi5) obj).d.i0(null);
                break;
            case 9:
                ((kj5) obj).dismiss();
                break;
            case 10:
                hk5 hk5Var = (hk5) obj;
                hk5Var.a0(!hk5Var.E, true);
                aj7 aj7Var = hk5Var.r;
                boolean z = hk5Var.E;
                ValueAnimator valueAnimator = aj7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(aj7Var.e, z ? 1.0f : 0.0f);
                aj7Var.f = ofFloat;
                ofFloat.addUpdateListener(new kf0(aj7Var, (byte) 9));
                aj7Var.f.addListener(new si4((byte) 15, aj7Var, z));
                aj7Var.f.setDuration(320L);
                aj7Var.f.setInterpolator(t63.h);
                aj7Var.f.start();
                break;
            case 11:
                ((ru5) obj).dismiss();
                break;
            case 12:
                ((wx5) obj).f0();
                break;
            case 13:
                ((bz5) obj).performClick();
                break;
            case 14:
                r16 r16Var = (r16) obj;
                r16Var.u1 = xi7.s1(r16Var.a).j1(pa7.C1(r16Var.s1));
                r16Var.v1 = true;
                r16Var.dismiss();
                break;
            case 15:
                t16 t16Var = (t16) obj;
                t16Var.h1 = true;
                t16Var.dismiss();
                break;
            case 16:
                ((z16) obj).dismiss();
                break;
            case 17:
                ((yb5) obj).run();
                break;
            case 18:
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
            case 19:
                ((ic6) obj).performClick();
                break;
            case 20:
                pb6 pb6Var = (pb6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pb6Var.getParentActivity());
                String M0 = kh6.M0(2131745689, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = kh6.M0(2131745686, null);
                alertDialog$Builder.j(kh6.M0(2131745687, null), new fb6(pb6Var, c == true ? 1 : 0));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                pb6Var.showDialog(deVar);
                break;
            case 21:
                ((wc8) obj).p(!r14.g0, true);
                break;
            case 22:
                ((ri6) obj).J();
                break;
            case 23:
                final tl6 tl6Var = (tl6) obj;
                nn6 nn6Var = tl6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nn6Var.getParentActivity());
                String M02 = kh6.M0(2131745734, "RestorePasswordNoEmailTitle");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                deVar2.U = kh6.M0(2131745738, "RestoreEmailTroubleText");
                String M03 = kh6.M0(2131747497, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new vd() { // from class: rl6
                    @Override // vd
                    public final void m(de deVar3, int i2) {
                        byte b4 = objArr3;
                        tl6 tl6Var2 = tl6Var;
                        switch (b4) {
                            case 0:
                                tl6Var2.E.K1(6, true, new Bundle(), true);
                                break;
                            default:
                                tl6Var2.E.P1(tl6Var2.r, tl6Var2.s, tl6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = kh6.M0(2131745780, null);
                final char c4 = c2 == true ? 1 : 0;
                alertDialog$Builder2.g(M04, new vd() { // from class: rl6
                    @Override // vd
                    public final void m(de deVar3, int i2) {
                        byte b4 = c4;
                        tl6 tl6Var2 = tl6Var;
                        switch (b4) {
                            case 0:
                                tl6Var2.E.K1(6, true, new Bundle(), true);
                                break;
                            default:
                                tl6Var2.E.P1(tl6Var2.r, tl6Var2.s, tl6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = nn6Var.showDialog(deVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 24:
                bm6 bm6Var = (bm6) obj;
                nn6 nn6Var2 = bm6Var.H;
                if (nn6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(nn6Var2.getParentActivity());
                    String M05 = kh6.M0(2131745762, "ResetMyAccountWarning");
                    de deVar3 = alertDialog$Builder3.a;
                    deVar3.S = M05;
                    deVar3.U = kh6.M0(2131745760, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(kh6.M0(2131745761, "ResetMyAccountWarningReset"), new c35((Object) bm6Var, (byte) 29));
                    alertDialog$Builder3.g(kh6.M0(2131752563, "Cancel"), null);
                    nn6Var2.showDialog(deVar3);
                    break;
                }
                break;
            case 25:
                dm6 dm6Var = (dm6) obj;
                dv7.e().a(new hd0(dm6Var, b3), dv7.h5);
                Context context = dm6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = o21.h;
                o5f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                ae4 a = lxe.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new g64(dm6Var, a, (byte) 25));
                break;
            case 26:
                jp6 jp6Var = (jp6) obj;
                jp6Var.M.c(jp6Var, true);
                break;
            case 27:
                final xp6 xp6Var = (xp6) obj;
                aq6 aq6Var = xp6Var.L;
                if (xp6Var.n != null) {
                    View view2 = aq6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        wz5 I = wz5.I((ViewGroup) view2, null, xp6Var);
                        if (xp6Var.n.revoked) {
                            String M06 = kh6.M0(2131751556, null);
                            final Object[] objArr4 = objArr2 == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M06, new Runnable() { // from class: up6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b4 = 1;
                                    switch (objArr4) {
                                        case 0:
                                            final xp6 xp6Var2 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = xp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(xp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = kh6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = kh6.M0(2131751491, null);
                                            alertDialog$Builder4.j(kh6.M0(2131751556, null), new vd() { // from class: vp6
                                                @Override // vd
                                                public final void m(de deVar4, int i2) {
                                                    byte b5 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    xp6 xp6Var3 = xp6Var2;
                                                    switch (b5) {
                                                        case 0:
                                                            xp6Var3.L.j0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            xp6Var3.L.e0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            xp6 xp6Var3 = xp6Var;
                                            try {
                                                if (xp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xp6Var3.n.link));
                                                    m41.j(xp6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            xp6 xp6Var4 = xp6Var;
                                            aq6 aq6Var2 = xp6Var4.L;
                                            try {
                                                if (xp6Var4.n.link != null) {
                                                    Context context2 = xp6Var4.getContext();
                                                    String str3 = xp6Var4.n.link;
                                                    aq6Var2.showDialog(new wp6(xp6Var4, context2, str3, str3, aq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                mf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            xp6 xp6Var5 = xp6Var;
                                            aq6 aq6Var3 = xp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xp6Var5.n;
                                            pb6 pb6Var2 = new pb6(1, aq6Var3.n);
                                            pb6Var2.T = aq6Var3.t0;
                                            pb6Var2.d0(tL_chatInviteExported2);
                                            aq6Var3.presentFragment(pb6Var2);
                                            break;
                                        default:
                                            final xp6 xp6Var6 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = xp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(xp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = kh6.M0(2131745689, null);
                                            alertDialog$Builder5.a.S = kh6.M0(2131745686, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(kh6.M0(2131745687, null), new vd() { // from class: vp6
                                                @Override // vd
                                                public final void m(de deVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    xp6 xp6Var32 = xp6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M07 = kh6.M0(2131751720, null);
                            final char c5 = c3 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M07, new Runnable() { // from class: up6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b4 = 1;
                                    switch (c5) {
                                        case 0:
                                            final xp6 xp6Var2 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = xp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(xp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = kh6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = kh6.M0(2131751491, null);
                                            alertDialog$Builder4.j(kh6.M0(2131751556, null), new vd() { // from class: vp6
                                                @Override // vd
                                                public final void m(de deVar4, int i2) {
                                                    byte b52 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    xp6 xp6Var32 = xp6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            xp6 xp6Var3 = xp6Var;
                                            try {
                                                if (xp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xp6Var3.n.link));
                                                    m41.j(xp6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            xp6 xp6Var4 = xp6Var;
                                            aq6 aq6Var2 = xp6Var4.L;
                                            try {
                                                if (xp6Var4.n.link != null) {
                                                    Context context2 = xp6Var4.getContext();
                                                    String str3 = xp6Var4.n.link;
                                                    aq6Var2.showDialog(new wp6(xp6Var4, context2, str3, str3, aq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                mf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            xp6 xp6Var5 = xp6Var;
                                            aq6 aq6Var3 = xp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xp6Var5.n;
                                            pb6 pb6Var2 = new pb6(1, aq6Var3.n);
                                            pb6Var2.T = aq6Var3.t0;
                                            pb6Var2.d0(tL_chatInviteExported2);
                                            aq6Var3.presentFragment(pb6Var2);
                                            break;
                                        default:
                                            final xp6 xp6Var6 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = xp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(xp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = kh6.M0(2131745689, null);
                                            alertDialog$Builder5.a.S = kh6.M0(2131745686, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(kh6.M0(2131745687, null), new vd() { // from class: vp6
                                                @Override // vd
                                                public final void m(de deVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    xp6 xp6Var32 = xp6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, kh6.M0(2131745122, null), new Runnable() { // from class: up6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b4 = 1;
                                    switch (b3) {
                                        case 0:
                                            final xp6 xp6Var2 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = xp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(xp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = kh6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = kh6.M0(2131751491, null);
                                            alertDialog$Builder4.j(kh6.M0(2131751556, null), new vd() { // from class: vp6
                                                @Override // vd
                                                public final void m(de deVar4, int i2) {
                                                    byte b52 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    xp6 xp6Var32 = xp6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            xp6 xp6Var3 = xp6Var;
                                            try {
                                                if (xp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xp6Var3.n.link));
                                                    m41.j(xp6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            xp6 xp6Var4 = xp6Var;
                                            aq6 aq6Var2 = xp6Var4.L;
                                            try {
                                                if (xp6Var4.n.link != null) {
                                                    Context context2 = xp6Var4.getContext();
                                                    String str3 = xp6Var4.n.link;
                                                    aq6Var2.showDialog(new wp6(xp6Var4, context2, str3, str3, aq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                mf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            xp6 xp6Var5 = xp6Var;
                                            aq6 aq6Var3 = xp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xp6Var5.n;
                                            pb6 pb6Var2 = new pb6(1, aq6Var3.n);
                                            pb6Var2.T = aq6Var3.t0;
                                            pb6Var2.d0(tL_chatInviteExported2);
                                            aq6Var3.presentFragment(pb6Var2);
                                            break;
                                        default:
                                            final xp6 xp6Var6 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = xp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(xp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = kh6.M0(2131745689, null);
                                            alertDialog$Builder5.a.S = kh6.M0(2131745686, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(kh6.M0(2131745687, null), new vd() { // from class: vp6
                                                @Override // vd
                                                public final void m(de deVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    xp6 xp6Var32 = xp6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.l(R.drawable.msg_edit, kh6.M0(2131751235, null), new Runnable() { // from class: up6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b4 = 1;
                                    switch (b2) {
                                        case 0:
                                            final xp6 xp6Var2 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = xp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(xp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = kh6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = kh6.M0(2131751491, null);
                                            alertDialog$Builder4.j(kh6.M0(2131751556, null), new vd() { // from class: vp6
                                                @Override // vd
                                                public final void m(de deVar4, int i2) {
                                                    byte b52 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    xp6 xp6Var32 = xp6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            xp6 xp6Var3 = xp6Var;
                                            try {
                                                if (xp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xp6Var3.n.link));
                                                    m41.j(xp6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            xp6 xp6Var4 = xp6Var;
                                            aq6 aq6Var2 = xp6Var4.L;
                                            try {
                                                if (xp6Var4.n.link != null) {
                                                    Context context2 = xp6Var4.getContext();
                                                    String str3 = xp6Var4.n.link;
                                                    aq6Var2.showDialog(new wp6(xp6Var4, context2, str3, str3, aq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                mf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            xp6 xp6Var5 = xp6Var;
                                            aq6 aq6Var3 = xp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xp6Var5.n;
                                            pb6 pb6Var2 = new pb6(1, aq6Var3.n);
                                            pb6Var2.T = aq6Var3.t0;
                                            pb6Var2.d0(tL_chatInviteExported2);
                                            aq6Var3.presentFragment(pb6Var2);
                                            break;
                                        default:
                                            final xp6 xp6Var6 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = xp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(xp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = kh6.M0(2131745689, null);
                                            alertDialog$Builder5.a.S = kh6.M0(2131745686, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(kh6.M0(2131745687, null), new vd() { // from class: vp6
                                                @Override // vd
                                                public final void m(de deVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    xp6 xp6Var32 = xp6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, !xp6Var.n.permanent && aq6Var.q0);
                            final byte b4 = 4;
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: up6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b42 = 1;
                                    switch (b4) {
                                        case 0:
                                            final xp6 xp6Var2 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = xp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(xp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = kh6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = kh6.M0(2131751491, null);
                                            alertDialog$Builder4.j(kh6.M0(2131751556, null), new vd() { // from class: vp6
                                                @Override // vd
                                                public final void m(de deVar4, int i2) {
                                                    byte b52 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    xp6 xp6Var32 = xp6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            xp6 xp6Var3 = xp6Var;
                                            try {
                                                if (xp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xp6Var3.n.link));
                                                    m41.j(xp6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            xp6 xp6Var4 = xp6Var;
                                            aq6 aq6Var2 = xp6Var4.L;
                                            try {
                                                if (xp6Var4.n.link != null) {
                                                    Context context2 = xp6Var4.getContext();
                                                    String str3 = xp6Var4.n.link;
                                                    aq6Var2.showDialog(new wp6(xp6Var4, context2, str3, str3, aq6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                mf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            xp6 xp6Var5 = xp6Var;
                                            aq6 aq6Var3 = xp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xp6Var5.n;
                                            pb6 pb6Var2 = new pb6(1, aq6Var3.n);
                                            pb6Var2.T = aq6Var3.t0;
                                            pb6Var2.d0(tL_chatInviteExported2);
                                            aq6Var3.presentFragment(pb6Var2);
                                            break;
                                        default:
                                            final xp6 xp6Var6 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = xp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(xp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = kh6.M0(2131745689, null);
                                            alertDialog$Builder5.a.S = kh6.M0(2131745686, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(kh6.M0(2131745687, null), new vd() { // from class: vp6
                                                @Override // vd
                                                public final void m(de deVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    xp6 xp6Var32 = xp6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, kh6.M0(2131745686, null), aq6Var.q0, true);
                        }
                        I.Z(aq6Var.b.a1(xp6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 28:
                ((h07) obj).dismiss();
                break;
            default:
                tb7 tb7Var = (tb7) obj;
                tb7.b(tb7Var.getContext(), tb7Var.a, tb7Var.n, false, tb7Var.y, new o97(tb7Var, b2), tb7Var.c);
                break;
        }
    }
}

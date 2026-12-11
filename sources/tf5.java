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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        byte b2 = 9;
        final byte b3 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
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
                li7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 5:
                mh5 mh5Var = (mh5) obj;
                mh5Var.d(mh5Var);
                break;
            case 6:
                ((oh5) obj).b.b1(19);
                break;
            case 7:
                ei5 ei5Var = ((ci5) obj).J;
                ei5Var.Y = null;
                ei5Var.a0.b();
                ei5Var.h.b();
                ei5Var.n0();
                ei5Var.x0();
                break;
            case 8:
                ji5 ji5Var = (ji5) obj;
                ji5Var.M.n(ji5Var.x != null, new cb5(ji5Var, b2), new o1(ji5Var, (byte) 24), 0);
                ji5Var.Q.I(0);
                ji5Var.Q.L(43);
                ji5Var.f.d();
                break;
            case 9:
                ((xi5) obj).d.j0(null);
                break;
            case 10:
                ((jj5) obj).dismiss();
                break;
            case 11:
                gk5 gk5Var = (gk5) obj;
                gk5Var.b0(!gk5Var.E, true);
                oi7 oi7Var = gk5Var.r;
                boolean z = gk5Var.E;
                ValueAnimator valueAnimator = oi7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(oi7Var.e, z ? 1.0f : 0.0f);
                oi7Var.f = ofFloat;
                ofFloat.addUpdateListener(new kf0(oi7Var, b2));
                oi7Var.f.addListener(new ri4((byte) 15, oi7Var, z));
                oi7Var.f.setDuration(320L);
                oi7Var.f.setInterpolator(r63.h);
                oi7Var.f.start();
                break;
            case 12:
                ((qu5) obj).dismiss();
                break;
            case 13:
                ((ux5) obj).g0();
                break;
            case 14:
                ((zy5) obj).performClick();
                break;
            case 15:
                p16 p16Var = (p16) obj;
                p16Var.u1 = li7.s1(p16Var.a).j1(ca7.C1(p16Var.s1));
                p16Var.v1 = true;
                p16Var.dismiss();
                break;
            case 16:
                r16 r16Var = (r16) obj;
                r16Var.h1 = true;
                r16Var.dismiss();
                break;
            case 17:
                ((x16) obj).dismiss();
                break;
            case 18:
                ((yb5) obj).run();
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
                ((hc6) obj).performClick();
                break;
            case 21:
                ob6 ob6Var = (ob6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ob6Var.getParentActivity());
                String M0 = jh6.M0(2131745681, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.U = M0;
                ceVar.S = jh6.M0(2131745678, null);
                alertDialog$Builder.j(jh6.M0(2131745679, null), new eb6(ob6Var, r7 ? (byte) 1 : (byte) 0));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                ob6Var.showDialog(ceVar);
                break;
            case 22:
                ((nc8) obj).p(!r14.g0, true);
                break;
            case 23:
                ((qi6) obj).J();
                break;
            case 24:
                final sl6 sl6Var = (sl6) obj;
                nn6 nn6Var = sl6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nn6Var.getParentActivity());
                String M02 = jh6.M0(2131745726, "RestorePasswordNoEmailTitle");
                ce ceVar2 = alertDialog$Builder2.a;
                ceVar2.S = M02;
                ceVar2.U = jh6.M0(2131745730, "RestoreEmailTroubleText");
                String M03 = jh6.M0(2131747489, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new ud() { // from class: ql6
                    @Override // ud
                    public final void p(ce ceVar3, int i2) {
                        byte b4 = objArr3;
                        sl6 sl6Var2 = sl6Var;
                        switch (b4) {
                            case 0:
                                sl6Var2.E.L1(6, true, new Bundle(), true);
                                break;
                            default:
                                sl6Var2.E.Q1(sl6Var2.r, sl6Var2.s, sl6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = jh6.M0(2131745772, null);
                final byte b4 = r7 ? (byte) 1 : (byte) 0;
                alertDialog$Builder2.g(M04, new ud() { // from class: ql6
                    @Override // ud
                    public final void p(ce ceVar3, int i2) {
                        byte b42 = b4;
                        sl6 sl6Var2 = sl6Var;
                        switch (b42) {
                            case 0:
                                sl6Var2.E.L1(6, true, new Bundle(), true);
                                break;
                            default:
                                sl6Var2.E.Q1(sl6Var2.r, sl6Var2.s, sl6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = nn6Var.showDialog(ceVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 25:
                am6 am6Var = (am6) obj;
                nn6 nn6Var2 = am6Var.H;
                if (nn6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(nn6Var2.getParentActivity());
                    String M05 = jh6.M0(2131745754, "ResetMyAccountWarning");
                    ce ceVar3 = alertDialog$Builder3.a;
                    ceVar3.S = M05;
                    ceVar3.U = jh6.M0(2131745752, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(jh6.M0(2131745753, "ResetMyAccountWarningReset"), new c35((Object) am6Var, (byte) 29));
                    alertDialog$Builder3.g(jh6.M0(2131752564, "Cancel"), null);
                    nn6Var2.showDialog(ceVar3);
                    break;
                }
                break;
            case 26:
                cm6 cm6Var = (cm6) obj;
                ru7.e().a(new hd0(cm6Var, b3), ru7.h5);
                Context context = cm6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = o21.h;
                f5f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                zd4 a = dxe.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new e64(cm6Var, a, (byte) 25));
                break;
            case 27:
                ip6 ip6Var = (ip6) obj;
                ip6Var.M.c(ip6Var, true);
                break;
            case 28:
                final wp6 wp6Var = (wp6) obj;
                zp6 zp6Var = wp6Var.L;
                if (wp6Var.n != null) {
                    View view2 = zp6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        uz5 I = uz5.I((ViewGroup) view2, null, wp6Var);
                        if (wp6Var.n.revoked) {
                            String M06 = jh6.M0(2131751557, null);
                            final Object[] objArr4 = objArr2 == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M06, new Runnable() { // from class: tp6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b5 = 1;
                                    switch (objArr4) {
                                        case 0:
                                            final wp6 wp6Var2 = wp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = wp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(wp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = jh6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = jh6.M0(2131751492, null);
                                            alertDialog$Builder4.j(jh6.M0(2131751557, null), new ud() { // from class: up6
                                                @Override // ud
                                                public final void p(ce ceVar4, int i2) {
                                                    byte b6 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    wp6 wp6Var3 = wp6Var2;
                                                    switch (b6) {
                                                        case 0:
                                                            wp6Var3.L.k0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            wp6Var3.L.f0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            zr8.y(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            wp6 wp6Var3 = wp6Var;
                                            try {
                                                if (wp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wp6Var3.n.link));
                                                    m41.j(wp6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                lf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            wp6 wp6Var4 = wp6Var;
                                            zp6 zp6Var2 = wp6Var4.L;
                                            try {
                                                if (wp6Var4.n.link != null) {
                                                    Context context2 = wp6Var4.getContext();
                                                    String str3 = wp6Var4.n.link;
                                                    zp6Var2.showDialog(new vp6(wp6Var4, context2, str3, str3, zp6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                lf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            wp6 wp6Var5 = wp6Var;
                                            zp6 zp6Var3 = wp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = wp6Var5.n;
                                            ob6 ob6Var2 = new ob6(1, zp6Var3.n);
                                            ob6Var2.T = zp6Var3.t0;
                                            ob6Var2.e0(tL_chatInviteExported2);
                                            zp6Var3.presentFragment(ob6Var2);
                                            break;
                                        default:
                                            final wp6 wp6Var6 = wp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = wp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(wp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = jh6.M0(2131745681, null);
                                            alertDialog$Builder5.a.S = jh6.M0(2131745678, null);
                                            final byte b6 = 0;
                                            alertDialog$Builder5.j(jh6.M0(2131745679, null), new ud() { // from class: up6
                                                @Override // ud
                                                public final void p(ce ceVar4, int i2) {
                                                    byte b62 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    wp6 wp6Var32 = wp6Var6;
                                                    switch (b62) {
                                                        case 0:
                                                            wp6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            wp6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zr8.y(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M07 = jh6.M0(2131751721, null);
                            final byte b5 = r7 ? (byte) 1 : (byte) 0;
                            I.b(R.drawable.msg_copy, M07, new Runnable() { // from class: tp6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b52 = 1;
                                    switch (b5) {
                                        case 0:
                                            final wp6 wp6Var2 = wp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = wp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(wp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = jh6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = jh6.M0(2131751492, null);
                                            alertDialog$Builder4.j(jh6.M0(2131751557, null), new ud() { // from class: up6
                                                @Override // ud
                                                public final void p(ce ceVar4, int i2) {
                                                    byte b62 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    wp6 wp6Var32 = wp6Var2;
                                                    switch (b62) {
                                                        case 0:
                                                            wp6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            wp6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zr8.y(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            wp6 wp6Var3 = wp6Var;
                                            try {
                                                if (wp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wp6Var3.n.link));
                                                    m41.j(wp6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                lf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            wp6 wp6Var4 = wp6Var;
                                            zp6 zp6Var2 = wp6Var4.L;
                                            try {
                                                if (wp6Var4.n.link != null) {
                                                    Context context2 = wp6Var4.getContext();
                                                    String str3 = wp6Var4.n.link;
                                                    zp6Var2.showDialog(new vp6(wp6Var4, context2, str3, str3, zp6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                lf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            wp6 wp6Var5 = wp6Var;
                                            zp6 zp6Var3 = wp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = wp6Var5.n;
                                            ob6 ob6Var2 = new ob6(1, zp6Var3.n);
                                            ob6Var2.T = zp6Var3.t0;
                                            ob6Var2.e0(tL_chatInviteExported2);
                                            zp6Var3.presentFragment(ob6Var2);
                                            break;
                                        default:
                                            final wp6 wp6Var6 = wp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = wp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(wp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = jh6.M0(2131745681, null);
                                            alertDialog$Builder5.a.S = jh6.M0(2131745678, null);
                                            final byte b6 = 0;
                                            alertDialog$Builder5.j(jh6.M0(2131745679, null), new ud() { // from class: up6
                                                @Override // ud
                                                public final void p(ce ceVar4, int i2) {
                                                    byte b62 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    wp6 wp6Var32 = wp6Var6;
                                                    switch (b62) {
                                                        case 0:
                                                            wp6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            wp6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zr8.y(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, jh6.M0(2131745108, null), new Runnable() { // from class: tp6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b52 = 1;
                                    switch (b3) {
                                        case 0:
                                            final wp6 wp6Var2 = wp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = wp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(wp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = jh6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = jh6.M0(2131751492, null);
                                            alertDialog$Builder4.j(jh6.M0(2131751557, null), new ud() { // from class: up6
                                                @Override // ud
                                                public final void p(ce ceVar4, int i2) {
                                                    byte b62 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    wp6 wp6Var32 = wp6Var2;
                                                    switch (b62) {
                                                        case 0:
                                                            wp6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            wp6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zr8.y(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            wp6 wp6Var3 = wp6Var;
                                            try {
                                                if (wp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wp6Var3.n.link));
                                                    m41.j(wp6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                lf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            wp6 wp6Var4 = wp6Var;
                                            zp6 zp6Var2 = wp6Var4.L;
                                            try {
                                                if (wp6Var4.n.link != null) {
                                                    Context context2 = wp6Var4.getContext();
                                                    String str3 = wp6Var4.n.link;
                                                    zp6Var2.showDialog(new vp6(wp6Var4, context2, str3, str3, zp6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                lf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            wp6 wp6Var5 = wp6Var;
                                            zp6 zp6Var3 = wp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = wp6Var5.n;
                                            ob6 ob6Var2 = new ob6(1, zp6Var3.n);
                                            ob6Var2.T = zp6Var3.t0;
                                            ob6Var2.e0(tL_chatInviteExported2);
                                            zp6Var3.presentFragment(ob6Var2);
                                            break;
                                        default:
                                            final wp6 wp6Var6 = wp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = wp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(wp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = jh6.M0(2131745681, null);
                                            alertDialog$Builder5.a.S = jh6.M0(2131745678, null);
                                            final byte b6 = 0;
                                            alertDialog$Builder5.j(jh6.M0(2131745679, null), new ud() { // from class: up6
                                                @Override // ud
                                                public final void p(ce ceVar4, int i2) {
                                                    byte b62 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    wp6 wp6Var32 = wp6Var6;
                                                    switch (b62) {
                                                        case 0:
                                                            wp6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            wp6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zr8.y(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            final byte b6 = 3;
                            I.l(R.drawable.msg_edit, jh6.M0(2131751236, null), new Runnable() { // from class: tp6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b52 = 1;
                                    switch (b6) {
                                        case 0:
                                            final wp6 wp6Var2 = wp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = wp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(wp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = jh6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = jh6.M0(2131751492, null);
                                            alertDialog$Builder4.j(jh6.M0(2131751557, null), new ud() { // from class: up6
                                                @Override // ud
                                                public final void p(ce ceVar4, int i2) {
                                                    byte b62 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    wp6 wp6Var32 = wp6Var2;
                                                    switch (b62) {
                                                        case 0:
                                                            wp6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            wp6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zr8.y(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            wp6 wp6Var3 = wp6Var;
                                            try {
                                                if (wp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wp6Var3.n.link));
                                                    m41.j(wp6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                lf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            wp6 wp6Var4 = wp6Var;
                                            zp6 zp6Var2 = wp6Var4.L;
                                            try {
                                                if (wp6Var4.n.link != null) {
                                                    Context context2 = wp6Var4.getContext();
                                                    String str3 = wp6Var4.n.link;
                                                    zp6Var2.showDialog(new vp6(wp6Var4, context2, str3, str3, zp6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                lf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            wp6 wp6Var5 = wp6Var;
                                            zp6 zp6Var3 = wp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = wp6Var5.n;
                                            ob6 ob6Var2 = new ob6(1, zp6Var3.n);
                                            ob6Var2.T = zp6Var3.t0;
                                            ob6Var2.e0(tL_chatInviteExported2);
                                            zp6Var3.presentFragment(ob6Var2);
                                            break;
                                        default:
                                            final wp6 wp6Var6 = wp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = wp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(wp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = jh6.M0(2131745681, null);
                                            alertDialog$Builder5.a.S = jh6.M0(2131745678, null);
                                            final byte b62 = 0;
                                            alertDialog$Builder5.j(jh6.M0(2131745679, null), new ud() { // from class: up6
                                                @Override // ud
                                                public final void p(ce ceVar4, int i2) {
                                                    byte b622 = b62;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    wp6 wp6Var32 = wp6Var6;
                                                    switch (b622) {
                                                        case 0:
                                                            wp6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            wp6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zr8.y(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, !wp6Var.n.permanent && zp6Var.q0);
                            final byte b7 = 4;
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: tp6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b52 = 1;
                                    switch (b7) {
                                        case 0:
                                            final wp6 wp6Var2 = wp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = wp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(wp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = jh6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = jh6.M0(2131751492, null);
                                            alertDialog$Builder4.j(jh6.M0(2131751557, null), new ud() { // from class: up6
                                                @Override // ud
                                                public final void p(ce ceVar4, int i2) {
                                                    byte b622 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    wp6 wp6Var32 = wp6Var2;
                                                    switch (b622) {
                                                        case 0:
                                                            wp6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            wp6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zr8.y(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            wp6 wp6Var3 = wp6Var;
                                            try {
                                                if (wp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wp6Var3.n.link));
                                                    m41.j(wp6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                lf4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            wp6 wp6Var4 = wp6Var;
                                            zp6 zp6Var2 = wp6Var4.L;
                                            try {
                                                if (wp6Var4.n.link != null) {
                                                    Context context2 = wp6Var4.getContext();
                                                    String str3 = wp6Var4.n.link;
                                                    zp6Var2.showDialog(new vp6(wp6Var4, context2, str3, str3, zp6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                lf4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            wp6 wp6Var5 = wp6Var;
                                            zp6 zp6Var3 = wp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = wp6Var5.n;
                                            ob6 ob6Var2 = new ob6(1, zp6Var3.n);
                                            ob6Var2.T = zp6Var3.t0;
                                            ob6Var2.e0(tL_chatInviteExported2);
                                            zp6Var3.presentFragment(ob6Var2);
                                            break;
                                        default:
                                            final wp6 wp6Var6 = wp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = wp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(wp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = jh6.M0(2131745681, null);
                                            alertDialog$Builder5.a.S = jh6.M0(2131745678, null);
                                            final byte b62 = 0;
                                            alertDialog$Builder5.j(jh6.M0(2131745679, null), new ud() { // from class: up6
                                                @Override // ud
                                                public final void p(ce ceVar4, int i2) {
                                                    byte b622 = b62;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    wp6 wp6Var32 = wp6Var6;
                                                    switch (b622) {
                                                        case 0:
                                                            wp6Var32.L.k0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            wp6Var32.L.f0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            zr8.y(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, jh6.M0(2131745678, null), zp6Var.q0, true);
                        }
                        I.Z(zp6Var.b.a1(wp6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            default:
                ((vz6) obj).dismiss();
                break;
        }
    }
}

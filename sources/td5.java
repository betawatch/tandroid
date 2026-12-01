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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class td5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ td5(Object obj, byte b) {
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
                wd5 wd5Var = (wd5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(wd5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    wd5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 1:
                gb5 gb5Var = (gb5) obj;
                gb5Var.z0(gb5Var.m1);
                gb5Var.dismiss();
                break;
            case 2:
                qh2 qh2Var = (qh2) obj;
                CheckBoxBase checkBoxBase = qh2Var.a;
                qh2Var.a(!checkBoxBase.q, true);
                fg7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 3:
                af5 af5Var = (af5) obj;
                af5Var.d(af5Var);
                break;
            case 4:
                ((cf5) obj).b.Z0(19);
                break;
            case 5:
                sf5 sf5Var = ((qf5) obj).J;
                sf5Var.Y = null;
                sf5Var.a0.b();
                sf5Var.h.b();
                sf5Var.l0();
                sf5Var.v0();
                break;
            case 6:
                ((lg5) obj).d.h0(null);
                break;
            case 7:
                ((xg5) obj).dismiss();
                break;
            case 8:
                uh5 uh5Var = (uh5) obj;
                uh5Var.Z(!uh5Var.E, true);
                jg7 jg7Var = uh5Var.r;
                boolean z = uh5Var.E;
                ValueAnimator valueAnimator = jg7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(jg7Var.e, z ? 1.0f : 0.0f);
                jg7Var.f = ofFloat;
                ofFloat.addUpdateListener(new me0(jg7Var, (byte) 9));
                jg7Var.f.addListener(new fh4((byte) 15, jg7Var, z));
                jg7Var.f.setDuration(320L);
                jg7Var.f.setInterpolator(q53.h);
                jg7Var.f.start();
                break;
            case 9:
                ((es5) obj).dismiss();
                break;
            case 10:
                ((jv5) obj).e0();
                break;
            case 11:
                ((ow5) obj).performClick();
                break;
            case 12:
                ez5 ez5Var = (ez5) obj;
                ez5Var.u1 = fg7.s1(ez5Var.a).j1(a87.B1(ez5Var.s1));
                ez5Var.v1 = true;
                ez5Var.dismiss();
                break;
            case 13:
                gz5 gz5Var = (gz5) obj;
                gz5Var.h1 = true;
                gz5Var.dismiss();
                break;
            case 14:
                ((mz5) obj).dismiss();
                break;
            case 15:
                ((k95) obj).run();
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
                z86 z86Var = (z86) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z86Var.getParentActivity());
                String M0 = ve6.M0(2131745745, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                hdVar.S = ve6.M0(2131745742, null);
                alertDialog$Builder.j(ve6.M0(2131745743, null), new p86(z86Var, c == true ? 1 : 0));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                z86Var.showDialog(hdVar);
                break;
            case 19:
                ((k98) obj).p(!r12.g0, true);
                break;
            case 20:
                ((cg6) obj).J();
                break;
            case 21:
                final dj6 dj6Var = (dj6) obj;
                yk6 yk6Var = dj6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yk6Var.getParentActivity());
                String M02 = ve6.M0(2131745790, "RestorePasswordNoEmailTitle");
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                hdVar2.U = ve6.M0(2131745794, "RestoreEmailTroubleText");
                String M03 = ve6.M0(2131747550, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new ed() { // from class: cj6
                    @Override // ed
                    public final void r(hd hdVar3, int i2) {
                        byte b3 = objArr3;
                        dj6 dj6Var2 = dj6Var;
                        switch (b3) {
                            case 0:
                                dj6Var2.E.I1(6, true, new Bundle(), true);
                                break;
                            default:
                                dj6Var2.E.N1(dj6Var2.r, dj6Var2.s, dj6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = ve6.M0(2131745836, null);
                final char c4 = c2 == true ? 1 : 0;
                alertDialog$Builder2.g(M04, new ed() { // from class: cj6
                    @Override // ed
                    public final void r(hd hdVar3, int i2) {
                        byte b3 = c4;
                        dj6 dj6Var2 = dj6Var;
                        switch (b3) {
                            case 0:
                                dj6Var2.E.I1(6, true, new Bundle(), true);
                                break;
                            default:
                                dj6Var2.E.N1(dj6Var2.r, dj6Var2.s, dj6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = yk6Var.showDialog(hdVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 22:
                lj6 lj6Var = (lj6) obj;
                yk6 yk6Var2 = lj6Var.H;
                if (yk6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(yk6Var2.getParentActivity());
                    String M05 = ve6.M0(2131745818, "ResetMyAccountWarning");
                    hd hdVar3 = alertDialog$Builder3.a;
                    hdVar3.S = M05;
                    hdVar3.U = ve6.M0(2131745816, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(ve6.M0(2131745817, "ResetMyAccountWarningReset"), new u25((Object) lj6Var, (byte) 28));
                    alertDialog$Builder3.g(ve6.M0(2131752562, "Cancel"), null);
                    yk6Var2.showDialog(hdVar3);
                    break;
                }
                break;
            case 23:
                nj6 nj6Var = (nj6) obj;
                nr7.e().a(new jc0(nj6Var, b2), nr7.f5);
                Context context = nj6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = r11.h;
                w1f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                oc4 a = ste.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new d54(nj6Var, a, (byte) 25));
                break;
            case 24:
                sm6 sm6Var = (sm6) obj;
                sm6Var.M.a(sm6Var, true);
                break;
            case 25:
                final gn6 gn6Var = (gn6) obj;
                jn6 jn6Var = gn6Var.L;
                if (gn6Var.n != null) {
                    View view2 = jn6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        ix5 I = ix5.I((ViewGroup) view2, null, gn6Var);
                        if (gn6Var.n.revoked) {
                            String M06 = ve6.M0(2131751555, null);
                            final Object[] objArr4 = objArr2 == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M06, new Runnable() { // from class: dn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (objArr4) {
                                        case 0:
                                            final gn6 gn6Var2 = gn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = gn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(gn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ve6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ve6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ve6.M0(2131751555, null), new ed() { // from class: en6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b4 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    gn6 gn6Var3 = gn6Var2;
                                                    switch (b4) {
                                                        case 0:
                                                            gn6Var3.L.i0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            gn6Var3.L.d0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            yo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            gn6 gn6Var3 = gn6Var;
                                            try {
                                                if (gn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gn6Var3.n.link));
                                                    p31.j(gn6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ae4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            gn6 gn6Var4 = gn6Var;
                                            jn6 jn6Var2 = gn6Var4.L;
                                            try {
                                                if (gn6Var4.n.link != null) {
                                                    Context context2 = gn6Var4.getContext();
                                                    String str3 = gn6Var4.n.link;
                                                    jn6Var2.showDialog(new fn6(gn6Var4, context2, str3, str3, jn6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ae4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            gn6 gn6Var5 = gn6Var;
                                            jn6 jn6Var3 = gn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = gn6Var5.n;
                                            z86 z86Var2 = new z86(1, jn6Var3.n);
                                            z86Var2.T = jn6Var3.t0;
                                            z86Var2.c0(tL_chatInviteExported2);
                                            jn6Var3.presentFragment(z86Var2);
                                            break;
                                        default:
                                            final gn6 gn6Var6 = gn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = gn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(gn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ve6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = ve6.M0(2131745742, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(ve6.M0(2131745743, null), new ed() { // from class: en6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    gn6 gn6Var32 = gn6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            gn6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gn6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            yo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M07 = ve6.M0(2131751719, null);
                            final char c5 = c3 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M07, new Runnable() { // from class: dn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (c5) {
                                        case 0:
                                            final gn6 gn6Var2 = gn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = gn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(gn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ve6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ve6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ve6.M0(2131751555, null), new ed() { // from class: en6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    gn6 gn6Var32 = gn6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            gn6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gn6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            yo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            gn6 gn6Var3 = gn6Var;
                                            try {
                                                if (gn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gn6Var3.n.link));
                                                    p31.j(gn6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ae4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            gn6 gn6Var4 = gn6Var;
                                            jn6 jn6Var2 = gn6Var4.L;
                                            try {
                                                if (gn6Var4.n.link != null) {
                                                    Context context2 = gn6Var4.getContext();
                                                    String str3 = gn6Var4.n.link;
                                                    jn6Var2.showDialog(new fn6(gn6Var4, context2, str3, str3, jn6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ae4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            gn6 gn6Var5 = gn6Var;
                                            jn6 jn6Var3 = gn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = gn6Var5.n;
                                            z86 z86Var2 = new z86(1, jn6Var3.n);
                                            z86Var2.T = jn6Var3.t0;
                                            z86Var2.c0(tL_chatInviteExported2);
                                            jn6Var3.presentFragment(z86Var2);
                                            break;
                                        default:
                                            final gn6 gn6Var6 = gn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = gn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(gn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ve6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = ve6.M0(2131745742, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(ve6.M0(2131745743, null), new ed() { // from class: en6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    gn6 gn6Var32 = gn6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            gn6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gn6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            yo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, ve6.M0(2131745178, null), new Runnable() { // from class: dn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (b2) {
                                        case 0:
                                            final gn6 gn6Var2 = gn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = gn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(gn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ve6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ve6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ve6.M0(2131751555, null), new ed() { // from class: en6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    gn6 gn6Var32 = gn6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            gn6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gn6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            yo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            gn6 gn6Var3 = gn6Var;
                                            try {
                                                if (gn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gn6Var3.n.link));
                                                    p31.j(gn6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ae4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            gn6 gn6Var4 = gn6Var;
                                            jn6 jn6Var2 = gn6Var4.L;
                                            try {
                                                if (gn6Var4.n.link != null) {
                                                    Context context2 = gn6Var4.getContext();
                                                    String str3 = gn6Var4.n.link;
                                                    jn6Var2.showDialog(new fn6(gn6Var4, context2, str3, str3, jn6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ae4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            gn6 gn6Var5 = gn6Var;
                                            jn6 jn6Var3 = gn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = gn6Var5.n;
                                            z86 z86Var2 = new z86(1, jn6Var3.n);
                                            z86Var2.T = jn6Var3.t0;
                                            z86Var2.c0(tL_chatInviteExported2);
                                            jn6Var3.presentFragment(z86Var2);
                                            break;
                                        default:
                                            final gn6 gn6Var6 = gn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = gn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(gn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ve6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = ve6.M0(2131745742, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(ve6.M0(2131745743, null), new ed() { // from class: en6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    gn6 gn6Var32 = gn6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            gn6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gn6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            yo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            final byte b3 = 3;
                            I.l(R.drawable.msg_edit, ve6.M0(2131751234, null), new Runnable() { // from class: dn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b32 = 1;
                                    switch (b3) {
                                        case 0:
                                            final gn6 gn6Var2 = gn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = gn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(gn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ve6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ve6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ve6.M0(2131751555, null), new ed() { // from class: en6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b32;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    gn6 gn6Var32 = gn6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            gn6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gn6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            yo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            gn6 gn6Var3 = gn6Var;
                                            try {
                                                if (gn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gn6Var3.n.link));
                                                    p31.j(gn6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ae4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            gn6 gn6Var4 = gn6Var;
                                            jn6 jn6Var2 = gn6Var4.L;
                                            try {
                                                if (gn6Var4.n.link != null) {
                                                    Context context2 = gn6Var4.getContext();
                                                    String str3 = gn6Var4.n.link;
                                                    jn6Var2.showDialog(new fn6(gn6Var4, context2, str3, str3, jn6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ae4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            gn6 gn6Var5 = gn6Var;
                                            jn6 jn6Var3 = gn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = gn6Var5.n;
                                            z86 z86Var2 = new z86(1, jn6Var3.n);
                                            z86Var2.T = jn6Var3.t0;
                                            z86Var2.c0(tL_chatInviteExported2);
                                            jn6Var3.presentFragment(z86Var2);
                                            break;
                                        default:
                                            final gn6 gn6Var6 = gn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = gn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(gn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ve6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = ve6.M0(2131745742, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(ve6.M0(2131745743, null), new ed() { // from class: en6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    gn6 gn6Var32 = gn6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            gn6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gn6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            yo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, !gn6Var.n.permanent && jn6Var.q0);
                            final byte b4 = 4;
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: dn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b32 = 1;
                                    switch (b4) {
                                        case 0:
                                            final gn6 gn6Var2 = gn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = gn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(gn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ve6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ve6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ve6.M0(2131751555, null), new ed() { // from class: en6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b42 = b32;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    gn6 gn6Var32 = gn6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            gn6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gn6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            yo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            gn6 gn6Var3 = gn6Var;
                                            try {
                                                if (gn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gn6Var3.n.link));
                                                    p31.j(gn6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ae4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            gn6 gn6Var4 = gn6Var;
                                            jn6 jn6Var2 = gn6Var4.L;
                                            try {
                                                if (gn6Var4.n.link != null) {
                                                    Context context2 = gn6Var4.getContext();
                                                    String str3 = gn6Var4.n.link;
                                                    jn6Var2.showDialog(new fn6(gn6Var4, context2, str3, str3, jn6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ae4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            gn6 gn6Var5 = gn6Var;
                                            jn6 jn6Var3 = gn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = gn6Var5.n;
                                            z86 z86Var2 = new z86(1, jn6Var3.n);
                                            z86Var2.T = jn6Var3.t0;
                                            z86Var2.c0(tL_chatInviteExported2);
                                            jn6Var3.presentFragment(z86Var2);
                                            break;
                                        default:
                                            final gn6 gn6Var6 = gn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = gn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(gn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ve6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = ve6.M0(2131745742, null);
                                            final byte b42 = 0;
                                            alertDialog$Builder5.j(ve6.M0(2131745743, null), new ed() { // from class: en6
                                                @Override // ed
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b422 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    gn6 gn6Var32 = gn6Var6;
                                                    switch (b422) {
                                                        case 0:
                                                            gn6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            gn6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            yo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, ve6.M0(2131745742, null), jn6Var.q0, true);
                        }
                        I.Z(jn6Var.b.Z0(gn6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 26:
                ((tx6) obj).dismiss();
                break;
            case 27:
                e97 e97Var = (e97) obj;
                e97.b(e97Var.getContext(), e97Var.a, e97Var.n, false, e97Var.y, new ac6(e97Var, (byte) 27), e97Var.c);
                break;
            case 28:
                ja7 ja7Var = (ja7) obj;
                long j = ja7Var.b;
                if (!ja7Var.n.w4()) {
                    if (ja7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) ja7Var.getParentLayout().getFragmentStack().get(ja7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof ov1) && ((ov1) eVar).e.id == j) {
                            ja7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = sw6.k(j, "chat_id");
                    k.putInt("message_id", ja7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    ja7Var.presentFragment(new ov1(k));
                    break;
                }
                break;
            default:
                ((ka7) obj).dismiss();
                break;
        }
    }
}

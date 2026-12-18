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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ck5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 28;
        final byte b3 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ek5) obj).dismiss();
                break;
            case 1:
                rl5 rl5Var = (rl5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                rl5Var.R.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                break;
            case 2:
                ((yl5) obj).f(false);
                break;
            case 3:
                bm5 bm5Var = (bm5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(bm5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    bm5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 4:
                nj5 nj5Var = (nj5) obj;
                nj5Var.y0(nj5Var.p1);
                nj5Var.dismiss();
                break;
            case 5:
                ck2 ck2Var = (ck2) obj;
                CheckBoxBase checkBoxBase = ck2Var.a;
                ck2Var.a(!checkBoxBase.q, true);
                ep7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 6:
                fn5 fn5Var = (fn5) obj;
                fn5Var.d(fn5Var);
                break;
            case 7:
                ((hn5) obj).b.i1(19);
                break;
            case 8:
                xn5 xn5Var = ((vn5) obj).M;
                xn5Var.b0 = null;
                xn5Var.d0.b();
                xn5Var.h.b();
                xn5Var.t0();
                xn5Var.E0();
                break;
            case 9:
                co5 co5Var = (co5) obj;
                co5Var.P.n(co5Var.x != null, new ff5(co5Var, (byte) 11), new n1(co5Var, (byte) 24), 0);
                co5Var.T.I(0);
                co5Var.T.L(43);
                co5Var.f.d();
                break;
            case 10:
                ((po5) obj).d.p0(null);
                break;
            case 11:
                ((bp5) obj).dismiss();
                break;
            case 12:
                yp5 yp5Var = (yp5) obj;
                yp5Var.h0(!yp5Var.H, true);
                hp7 hp7Var = yp5Var.r;
                boolean z = yp5Var.H;
                ValueAnimator valueAnimator = hp7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(hp7Var.e, z ? 1.0f : 0.0f);
                hp7Var.f = ofFloat;
                ofFloat.addUpdateListener(new wf0(hp7Var, (byte) 8));
                hp7Var.f.addListener(new ro4((byte) 14, hp7Var, z));
                hp7Var.f.setDuration(320L);
                hp7Var.f.setInterpolator(i83.h);
                hp7Var.f.start();
                break;
            case 13:
                ((j06) obj).dismiss();
                break;
            case 14:
                ((y36) obj).m0();
                break;
            case 15:
                ((d56) obj).performClick();
                break;
            case 16:
                v76 v76Var = (v76) obj;
                v76Var.x1 = ep7.s1(v76Var.a).j1(ug7.C1(v76Var.v1));
                v76Var.y1 = true;
                v76Var.dismiss();
                break;
            case 17:
                x76 x76Var = (x76) obj;
                x76Var.k1 = true;
                x76Var.dismiss();
                break;
            case 18:
                ((d86) obj).dismiss();
                break;
            case 19:
                ((rh5) obj).run();
                break;
            case 20:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.G1;
                ArrayList arrayList = launchActivity.G0;
                launchActivity.J0 = null;
                launchActivity.t0(new LanguageSelectActivity());
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((Dialog) arrayList.get(i)).isShowing()) {
                        ((Dialog) arrayList.get(i)).dismiss();
                    }
                }
                arrayList.clear();
                break;
            case 21:
                ((mi6) obj).performClick();
                break;
            case 22:
                th6 th6Var = (th6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(th6Var.getParentActivity());
                String M0 = on6.M0(2131745629, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.X = M0;
                eeVar.V = on6.M0(2131745626, null);
                alertDialog$Builder.j(on6.M0(2131745627, null), new jh6(th6Var, r7 ? (byte) 1 : (byte) 0));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                th6Var.showDialog(eeVar);
                break;
            case 23:
                ((mk8) obj).p(!r14.j0, true);
                break;
            case 24:
                ((wo6) obj).J();
                break;
            case 25:
                final yr6 yr6Var = (yr6) obj;
                ut6 ut6Var = yr6Var.H;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ut6Var.getParentActivity());
                String M02 = on6.M0(2131745674, "RestorePasswordNoEmailTitle");
                ee eeVar2 = alertDialog$Builder2.a;
                eeVar2.V = M02;
                eeVar2.X = on6.M0(2131745678, "RestoreEmailTroubleText");
                String M03 = on6.M0(2131747437, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new wd() { // from class: wr6
                    @Override // wd
                    public final void p(ee eeVar3, int i2) {
                        byte b4 = objArr3;
                        yr6 yr6Var2 = yr6Var;
                        switch (b4) {
                            case 0:
                                yr6Var2.H.S1(6, true, new Bundle(), true);
                                break;
                            default:
                                yr6Var2.H.X1(yr6Var2.r, yr6Var2.s, yr6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = on6.M0(2131745720, null);
                final byte b4 = r7 ? (byte) 1 : (byte) 0;
                alertDialog$Builder2.g(M04, new wd() { // from class: wr6
                    @Override // wd
                    public final void p(ee eeVar3, int i2) {
                        byte b42 = b4;
                        yr6 yr6Var2 = yr6Var;
                        switch (b42) {
                            case 0:
                                yr6Var2.H.S1(6, true, new Bundle(), true);
                                break;
                            default:
                                yr6Var2.H.X1(yr6Var2.r, yr6Var2.s, yr6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = ut6Var.showDialog(eeVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 26:
                gs6 gs6Var = (gs6) obj;
                ut6 ut6Var2 = gs6Var.K;
                if (ut6Var2.Z.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ut6Var2.getParentActivity());
                    String M05 = on6.M0(2131745702, "ResetMyAccountWarning");
                    ee eeVar3 = alertDialog$Builder3.a;
                    eeVar3.V = M05;
                    eeVar3.X = on6.M0(2131745700, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(on6.M0(2131745701, "ResetMyAccountWarningReset"), new qa5(gs6Var, b2));
                    alertDialog$Builder3.g(on6.M0(2131752564, "Cancel"), null);
                    ut6Var2.showDialog(eeVar3);
                    break;
                }
                break;
            case 27:
                is6 is6Var = (is6) obj;
                v18.e().a(new td0(is6Var, b3), v18.h5);
                Context context = is6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = g31.h;
                mif.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.I)) {
                    Scope scope = GoogleSignInOptions.H;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                di4 a = baf.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new p34(is6Var, a, b2));
                break;
            case 28:
                ov6 ov6Var = (ov6) obj;
                ov6Var.P.c(ov6Var, true);
                break;
            default:
                final cw6 cw6Var = (cw6) obj;
                fw6 fw6Var = cw6Var.O;
                if (cw6Var.n != null) {
                    View view2 = fw6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        y56 I = y56.I((ViewGroup) view2, null, cw6Var);
                        if (cw6Var.n.revoked) {
                            String M06 = on6.M0(2131751557, null);
                            final Object[] objArr4 = objArr2 == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M06, new Runnable() { // from class: zv6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b5 = 1;
                                    switch (objArr4) {
                                        case 0:
                                            final cw6 cw6Var2 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = cw6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(cw6Var2.O.getParentActivity());
                                            alertDialog$Builder4.a.V = on6.M0(2131751493, null);
                                            alertDialog$Builder4.a.X = on6.M0(2131751492, null);
                                            alertDialog$Builder4.j(on6.M0(2131751557, null), new wd() { // from class: aw6
                                                @Override // wd
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b6 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    cw6 cw6Var3 = cw6Var2;
                                                    switch (b6) {
                                                        case 0:
                                                            cw6Var3.O.q0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            cw6Var3.O.l0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            cw6 cw6Var3 = cw6Var;
                                            try {
                                                if (cw6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cw6Var3.n.link));
                                                    d51.j(cw6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            cw6 cw6Var4 = cw6Var;
                                            fw6 fw6Var2 = cw6Var4.O;
                                            try {
                                                if (cw6Var4.n.link != null) {
                                                    Context context2 = cw6Var4.getContext();
                                                    String str3 = cw6Var4.n.link;
                                                    fw6Var2.showDialog(new bw6(cw6Var4, context2, str3, str3, fw6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                pj4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            cw6 cw6Var5 = cw6Var;
                                            fw6 fw6Var3 = cw6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = cw6Var5.n;
                                            th6 th6Var2 = new th6(1, fw6Var3.n);
                                            th6Var2.W = fw6Var3.w0;
                                            th6Var2.k0(tL_chatInviteExported2);
                                            fw6Var3.presentFragment(th6Var2);
                                            break;
                                        default:
                                            final cw6 cw6Var6 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = cw6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(cw6Var6.O.getParentActivity());
                                            alertDialog$Builder5.a.X = on6.M0(2131745629, null);
                                            alertDialog$Builder5.a.V = on6.M0(2131745626, null);
                                            final byte b6 = 0;
                                            alertDialog$Builder5.j(on6.M0(2131745627, null), new wd() { // from class: aw6
                                                @Override // wd
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b62 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    cw6 cw6Var32 = cw6Var6;
                                                    switch (b62) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M07 = on6.M0(2131751721, null);
                            final byte b5 = r7 ? (byte) 1 : (byte) 0;
                            I.b(R.drawable.msg_copy, M07, new Runnable() { // from class: zv6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b52 = 1;
                                    switch (b5) {
                                        case 0:
                                            final cw6 cw6Var2 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = cw6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(cw6Var2.O.getParentActivity());
                                            alertDialog$Builder4.a.V = on6.M0(2131751493, null);
                                            alertDialog$Builder4.a.X = on6.M0(2131751492, null);
                                            alertDialog$Builder4.j(on6.M0(2131751557, null), new wd() { // from class: aw6
                                                @Override // wd
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b62 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    cw6 cw6Var32 = cw6Var2;
                                                    switch (b62) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            cw6 cw6Var3 = cw6Var;
                                            try {
                                                if (cw6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cw6Var3.n.link));
                                                    d51.j(cw6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            cw6 cw6Var4 = cw6Var;
                                            fw6 fw6Var2 = cw6Var4.O;
                                            try {
                                                if (cw6Var4.n.link != null) {
                                                    Context context2 = cw6Var4.getContext();
                                                    String str3 = cw6Var4.n.link;
                                                    fw6Var2.showDialog(new bw6(cw6Var4, context2, str3, str3, fw6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                pj4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            cw6 cw6Var5 = cw6Var;
                                            fw6 fw6Var3 = cw6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = cw6Var5.n;
                                            th6 th6Var2 = new th6(1, fw6Var3.n);
                                            th6Var2.W = fw6Var3.w0;
                                            th6Var2.k0(tL_chatInviteExported2);
                                            fw6Var3.presentFragment(th6Var2);
                                            break;
                                        default:
                                            final cw6 cw6Var6 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = cw6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(cw6Var6.O.getParentActivity());
                                            alertDialog$Builder5.a.X = on6.M0(2131745629, null);
                                            alertDialog$Builder5.a.V = on6.M0(2131745626, null);
                                            final byte b6 = 0;
                                            alertDialog$Builder5.j(on6.M0(2131745627, null), new wd() { // from class: aw6
                                                @Override // wd
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b62 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    cw6 cw6Var32 = cw6Var6;
                                                    switch (b62) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, on6.M0(2131745056, null), new Runnable() { // from class: zv6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b52 = 1;
                                    switch (b3) {
                                        case 0:
                                            final cw6 cw6Var2 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = cw6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(cw6Var2.O.getParentActivity());
                                            alertDialog$Builder4.a.V = on6.M0(2131751493, null);
                                            alertDialog$Builder4.a.X = on6.M0(2131751492, null);
                                            alertDialog$Builder4.j(on6.M0(2131751557, null), new wd() { // from class: aw6
                                                @Override // wd
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b62 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    cw6 cw6Var32 = cw6Var2;
                                                    switch (b62) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            cw6 cw6Var3 = cw6Var;
                                            try {
                                                if (cw6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cw6Var3.n.link));
                                                    d51.j(cw6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            cw6 cw6Var4 = cw6Var;
                                            fw6 fw6Var2 = cw6Var4.O;
                                            try {
                                                if (cw6Var4.n.link != null) {
                                                    Context context2 = cw6Var4.getContext();
                                                    String str3 = cw6Var4.n.link;
                                                    fw6Var2.showDialog(new bw6(cw6Var4, context2, str3, str3, fw6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                pj4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            cw6 cw6Var5 = cw6Var;
                                            fw6 fw6Var3 = cw6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = cw6Var5.n;
                                            th6 th6Var2 = new th6(1, fw6Var3.n);
                                            th6Var2.W = fw6Var3.w0;
                                            th6Var2.k0(tL_chatInviteExported2);
                                            fw6Var3.presentFragment(th6Var2);
                                            break;
                                        default:
                                            final cw6 cw6Var6 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = cw6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(cw6Var6.O.getParentActivity());
                                            alertDialog$Builder5.a.X = on6.M0(2131745629, null);
                                            alertDialog$Builder5.a.V = on6.M0(2131745626, null);
                                            final byte b6 = 0;
                                            alertDialog$Builder5.j(on6.M0(2131745627, null), new wd() { // from class: aw6
                                                @Override // wd
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b62 = b6;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    cw6 cw6Var32 = cw6Var6;
                                                    switch (b62) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            final byte b6 = 3;
                            I.l(R.drawable.msg_edit, on6.M0(2131751236, null), new Runnable() { // from class: zv6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b52 = 1;
                                    switch (b6) {
                                        case 0:
                                            final cw6 cw6Var2 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = cw6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(cw6Var2.O.getParentActivity());
                                            alertDialog$Builder4.a.V = on6.M0(2131751493, null);
                                            alertDialog$Builder4.a.X = on6.M0(2131751492, null);
                                            alertDialog$Builder4.j(on6.M0(2131751557, null), new wd() { // from class: aw6
                                                @Override // wd
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b62 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    cw6 cw6Var32 = cw6Var2;
                                                    switch (b62) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            cw6 cw6Var3 = cw6Var;
                                            try {
                                                if (cw6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cw6Var3.n.link));
                                                    d51.j(cw6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            cw6 cw6Var4 = cw6Var;
                                            fw6 fw6Var2 = cw6Var4.O;
                                            try {
                                                if (cw6Var4.n.link != null) {
                                                    Context context2 = cw6Var4.getContext();
                                                    String str3 = cw6Var4.n.link;
                                                    fw6Var2.showDialog(new bw6(cw6Var4, context2, str3, str3, fw6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                pj4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            cw6 cw6Var5 = cw6Var;
                                            fw6 fw6Var3 = cw6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = cw6Var5.n;
                                            th6 th6Var2 = new th6(1, fw6Var3.n);
                                            th6Var2.W = fw6Var3.w0;
                                            th6Var2.k0(tL_chatInviteExported2);
                                            fw6Var3.presentFragment(th6Var2);
                                            break;
                                        default:
                                            final cw6 cw6Var6 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = cw6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(cw6Var6.O.getParentActivity());
                                            alertDialog$Builder5.a.X = on6.M0(2131745629, null);
                                            alertDialog$Builder5.a.V = on6.M0(2131745626, null);
                                            final byte b62 = 0;
                                            alertDialog$Builder5.j(on6.M0(2131745627, null), new wd() { // from class: aw6
                                                @Override // wd
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b622 = b62;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    cw6 cw6Var32 = cw6Var6;
                                                    switch (b622) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, !cw6Var.n.permanent && fw6Var.t0);
                            final byte b7 = 4;
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: zv6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b52 = 1;
                                    switch (b7) {
                                        case 0:
                                            final cw6 cw6Var2 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = cw6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(cw6Var2.O.getParentActivity());
                                            alertDialog$Builder4.a.V = on6.M0(2131751493, null);
                                            alertDialog$Builder4.a.X = on6.M0(2131751492, null);
                                            alertDialog$Builder4.j(on6.M0(2131751557, null), new wd() { // from class: aw6
                                                @Override // wd
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b622 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    cw6 cw6Var32 = cw6Var2;
                                                    switch (b622) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            cw6 cw6Var3 = cw6Var;
                                            try {
                                                if (cw6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cw6Var3.n.link));
                                                    d51.j(cw6Var3.O).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            cw6 cw6Var4 = cw6Var;
                                            fw6 fw6Var2 = cw6Var4.O;
                                            try {
                                                if (cw6Var4.n.link != null) {
                                                    Context context2 = cw6Var4.getContext();
                                                    String str3 = cw6Var4.n.link;
                                                    fw6Var2.showDialog(new bw6(cw6Var4, context2, str3, str3, fw6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                pj4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            cw6 cw6Var5 = cw6Var;
                                            fw6 fw6Var3 = cw6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = cw6Var5.n;
                                            th6 th6Var2 = new th6(1, fw6Var3.n);
                                            th6Var2.W = fw6Var3.w0;
                                            th6Var2.k0(tL_chatInviteExported2);
                                            fw6Var3.presentFragment(th6Var2);
                                            break;
                                        default:
                                            final cw6 cw6Var6 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = cw6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(cw6Var6.O.getParentActivity());
                                            alertDialog$Builder5.a.X = on6.M0(2131745629, null);
                                            alertDialog$Builder5.a.V = on6.M0(2131745626, null);
                                            final byte b62 = 0;
                                            alertDialog$Builder5.j(on6.M0(2131745627, null), new wd() { // from class: aw6
                                                @Override // wd
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b622 = b62;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    cw6 cw6Var32 = cw6Var6;
                                                    switch (b622) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, on6.M0(2131745626, null), fw6Var.t0, true);
                        }
                        I.Z(fw6Var.b.b1(cw6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
        }
    }
}

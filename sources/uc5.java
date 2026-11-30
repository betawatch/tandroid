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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uc5(Object obj, byte b) {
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
                xc5 xc5Var = (xc5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(xc5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    xc5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 1:
                ia5 ia5Var = (ia5) obj;
                ia5Var.F0(ia5Var.q1);
                ia5Var.dismiss();
                break;
            case 2:
                yg2 yg2Var = (yg2) obj;
                CheckBoxBase checkBoxBase = yg2Var.a;
                yg2Var.a(!checkBoxBase.q, true);
                ef7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 3:
                be5 be5Var = (be5) obj;
                be5Var.d(be5Var);
                break;
            case 4:
                ((de5) obj).b.Z0(19);
                break;
            case 5:
                te5 te5Var = ((re5) obj).J;
                te5Var.Y = null;
                te5Var.a0.b();
                te5Var.h.b();
                te5Var.l0();
                te5Var.v0();
                break;
            case 6:
                ((nf5) obj).d.h0(null);
                break;
            case 7:
                ((zf5) obj).dismiss();
                break;
            case 8:
                wg5 wg5Var = (wg5) obj;
                wg5Var.Z(!wg5Var.E, true);
                hf7 hf7Var = wg5Var.r;
                boolean z = wg5Var.E;
                ValueAnimator valueAnimator = hf7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(hf7Var.e, z ? 1.0f : 0.0f);
                hf7Var.f = ofFloat;
                ofFloat.addUpdateListener(new ce0(hf7Var, (byte) 9));
                hf7Var.f.addListener(new jg4((byte) 15, hf7Var, z));
                hf7Var.f.setDuration(320L);
                hf7Var.f.setInterpolator(v43.h);
                hf7Var.f.start();
                break;
            case 9:
                ((hr5) obj).dismiss();
                break;
            case 10:
                ((ku5) obj).e0();
                break;
            case 11:
                ((pv5) obj).performClick();
                break;
            case 12:
                fy5 fy5Var = (fy5) obj;
                fy5Var.y1 = ef7.s1(fy5Var.a).j1(a77.B1(fy5Var.w1));
                fy5Var.z1 = true;
                fy5Var.dismiss();
                break;
            case 13:
                hy5 hy5Var = (hy5) obj;
                hy5Var.l1 = true;
                hy5Var.dismiss();
                break;
            case 14:
                ((ny5) obj).dismiss();
                break;
            case 15:
                ((m85) obj).run();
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
                ((v86) obj).performClick();
                break;
            case 18:
                c86 c86Var = (c86) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(c86Var.getParentActivity());
                String M0 = xd6.M0(2131745745, null);
                id idVar = alertDialog$Builder.a;
                idVar.U = M0;
                idVar.S = xd6.M0(2131745742, null);
                alertDialog$Builder.j(xd6.M0(2131745743, null), new s76(c86Var, c == true ? 1 : 0));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                c86Var.showDialog(idVar);
                break;
            case 19:
                ((h88) obj).p(!r12.g0, true);
                break;
            case 20:
                ((ef6) obj).J();
                break;
            case 21:
                final fi6 fi6Var = (fi6) obj;
                ak6 ak6Var = fi6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ak6Var.getParentActivity());
                String M02 = xd6.M0(2131745790, "RestorePasswordNoEmailTitle");
                id idVar2 = alertDialog$Builder2.a;
                idVar2.S = M02;
                idVar2.U = xd6.M0(2131745794, "RestoreEmailTroubleText");
                String M03 = xd6.M0(2131747550, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new fd() { // from class: ei6
                    @Override // fd
                    public final void u(id idVar3, int i2) {
                        byte b3 = objArr3;
                        fi6 fi6Var2 = fi6Var;
                        switch (b3) {
                            case 0:
                                fi6Var2.E.I1(6, true, new Bundle(), true);
                                break;
                            default:
                                fi6Var2.E.N1(fi6Var2.r, fi6Var2.s, fi6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = xd6.M0(2131745836, null);
                final char c4 = c2 == true ? 1 : 0;
                alertDialog$Builder2.g(M04, new fd() { // from class: ei6
                    @Override // fd
                    public final void u(id idVar3, int i2) {
                        byte b3 = c4;
                        fi6 fi6Var2 = fi6Var;
                        switch (b3) {
                            case 0:
                                fi6Var2.E.I1(6, true, new Bundle(), true);
                                break;
                            default:
                                fi6Var2.E.N1(fi6Var2.r, fi6Var2.s, fi6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = ak6Var.showDialog(idVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 22:
                ni6 ni6Var = (ni6) obj;
                ak6 ak6Var2 = ni6Var.H;
                if (ak6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ak6Var2.getParentActivity());
                    String M05 = xd6.M0(2131745818, "ResetMyAccountWarning");
                    id idVar3 = alertDialog$Builder3.a;
                    idVar3.S = M05;
                    idVar3.U = xd6.M0(2131745816, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(xd6.M0(2131745817, "ResetMyAccountWarningReset"), new n25((Object) ni6Var, (byte) 27));
                    alertDialog$Builder3.g(xd6.M0(2131752562, "Cancel"), null);
                    ak6Var2.showDialog(idVar3);
                    break;
                }
                break;
            case 23:
                pi6 pi6Var = (pi6) obj;
                lq7.e().a(new zb0(pi6Var, b2), lq7.f5);
                Context context = pi6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = g11.h;
                r0f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                sb4 a = nse.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new g44(pi6Var, a, (byte) 25));
                break;
            case 24:
                ul6 ul6Var = (ul6) obj;
                ul6Var.M.a(ul6Var, true);
                break;
            case 25:
                final im6 im6Var = (im6) obj;
                lm6 lm6Var = im6Var.L;
                if (im6Var.n != null) {
                    View view2 = lm6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        jw5 I = jw5.I((ViewGroup) view2, null, im6Var);
                        if (im6Var.n.revoked) {
                            String M06 = xd6.M0(2131751555, null);
                            final Object[] objArr4 = objArr2 == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M06, new Runnable() { // from class: fm6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (objArr4) {
                                        case 0:
                                            final im6 im6Var2 = im6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = im6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(im6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = xd6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = xd6.M0(2131751490, null);
                                            alertDialog$Builder4.j(xd6.M0(2131751555, null), new fd() { // from class: gm6
                                                @Override // fd
                                                public final void u(id idVar4, int i2) {
                                                    byte b4 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    im6 im6Var3 = im6Var2;
                                                    switch (b4) {
                                                        case 0:
                                                            im6Var3.L.i0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            im6Var3.L.d0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            tn8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            im6 im6Var3 = im6Var;
                                            try {
                                                if (im6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", im6Var3.n.link));
                                                    e31.j(im6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ed4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            im6 im6Var4 = im6Var;
                                            lm6 lm6Var2 = im6Var4.L;
                                            try {
                                                if (im6Var4.n.link != null) {
                                                    Context context2 = im6Var4.getContext();
                                                    String str3 = im6Var4.n.link;
                                                    lm6Var2.showDialog(new hm6(im6Var4, context2, str3, str3, lm6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ed4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            im6 im6Var5 = im6Var;
                                            lm6 lm6Var3 = im6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = im6Var5.n;
                                            c86 c86Var2 = new c86(1, lm6Var3.n);
                                            c86Var2.T = lm6Var3.t0;
                                            c86Var2.c0(tL_chatInviteExported2);
                                            lm6Var3.presentFragment(c86Var2);
                                            break;
                                        default:
                                            final im6 im6Var6 = im6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = im6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(im6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = xd6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = xd6.M0(2131745742, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(xd6.M0(2131745743, null), new fd() { // from class: gm6
                                                @Override // fd
                                                public final void u(id idVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    im6 im6Var32 = im6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            im6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            im6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            tn8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M07 = xd6.M0(2131751719, null);
                            final char c5 = c3 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M07, new Runnable() { // from class: fm6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (c5) {
                                        case 0:
                                            final im6 im6Var2 = im6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = im6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(im6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = xd6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = xd6.M0(2131751490, null);
                                            alertDialog$Builder4.j(xd6.M0(2131751555, null), new fd() { // from class: gm6
                                                @Override // fd
                                                public final void u(id idVar4, int i2) {
                                                    byte b42 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    im6 im6Var32 = im6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            im6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            im6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            tn8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            im6 im6Var3 = im6Var;
                                            try {
                                                if (im6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", im6Var3.n.link));
                                                    e31.j(im6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ed4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            im6 im6Var4 = im6Var;
                                            lm6 lm6Var2 = im6Var4.L;
                                            try {
                                                if (im6Var4.n.link != null) {
                                                    Context context2 = im6Var4.getContext();
                                                    String str3 = im6Var4.n.link;
                                                    lm6Var2.showDialog(new hm6(im6Var4, context2, str3, str3, lm6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ed4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            im6 im6Var5 = im6Var;
                                            lm6 lm6Var3 = im6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = im6Var5.n;
                                            c86 c86Var2 = new c86(1, lm6Var3.n);
                                            c86Var2.T = lm6Var3.t0;
                                            c86Var2.c0(tL_chatInviteExported2);
                                            lm6Var3.presentFragment(c86Var2);
                                            break;
                                        default:
                                            final im6 im6Var6 = im6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = im6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(im6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = xd6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = xd6.M0(2131745742, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(xd6.M0(2131745743, null), new fd() { // from class: gm6
                                                @Override // fd
                                                public final void u(id idVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    im6 im6Var32 = im6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            im6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            im6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            tn8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, xd6.M0(2131745178, null), new Runnable() { // from class: fm6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (b2) {
                                        case 0:
                                            final im6 im6Var2 = im6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = im6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(im6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = xd6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = xd6.M0(2131751490, null);
                                            alertDialog$Builder4.j(xd6.M0(2131751555, null), new fd() { // from class: gm6
                                                @Override // fd
                                                public final void u(id idVar4, int i2) {
                                                    byte b42 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    im6 im6Var32 = im6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            im6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            im6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            tn8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            im6 im6Var3 = im6Var;
                                            try {
                                                if (im6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", im6Var3.n.link));
                                                    e31.j(im6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ed4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            im6 im6Var4 = im6Var;
                                            lm6 lm6Var2 = im6Var4.L;
                                            try {
                                                if (im6Var4.n.link != null) {
                                                    Context context2 = im6Var4.getContext();
                                                    String str3 = im6Var4.n.link;
                                                    lm6Var2.showDialog(new hm6(im6Var4, context2, str3, str3, lm6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ed4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            im6 im6Var5 = im6Var;
                                            lm6 lm6Var3 = im6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = im6Var5.n;
                                            c86 c86Var2 = new c86(1, lm6Var3.n);
                                            c86Var2.T = lm6Var3.t0;
                                            c86Var2.c0(tL_chatInviteExported2);
                                            lm6Var3.presentFragment(c86Var2);
                                            break;
                                        default:
                                            final im6 im6Var6 = im6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = im6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(im6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = xd6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = xd6.M0(2131745742, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(xd6.M0(2131745743, null), new fd() { // from class: gm6
                                                @Override // fd
                                                public final void u(id idVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    im6 im6Var32 = im6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            im6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            im6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            tn8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            final byte b3 = 3;
                            I.l(R.drawable.msg_edit, xd6.M0(2131751234, null), new Runnable() { // from class: fm6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b32 = 1;
                                    switch (b3) {
                                        case 0:
                                            final im6 im6Var2 = im6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = im6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(im6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = xd6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = xd6.M0(2131751490, null);
                                            alertDialog$Builder4.j(xd6.M0(2131751555, null), new fd() { // from class: gm6
                                                @Override // fd
                                                public final void u(id idVar4, int i2) {
                                                    byte b42 = b32;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    im6 im6Var32 = im6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            im6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            im6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            tn8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            im6 im6Var3 = im6Var;
                                            try {
                                                if (im6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", im6Var3.n.link));
                                                    e31.j(im6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ed4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            im6 im6Var4 = im6Var;
                                            lm6 lm6Var2 = im6Var4.L;
                                            try {
                                                if (im6Var4.n.link != null) {
                                                    Context context2 = im6Var4.getContext();
                                                    String str3 = im6Var4.n.link;
                                                    lm6Var2.showDialog(new hm6(im6Var4, context2, str3, str3, lm6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ed4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            im6 im6Var5 = im6Var;
                                            lm6 lm6Var3 = im6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = im6Var5.n;
                                            c86 c86Var2 = new c86(1, lm6Var3.n);
                                            c86Var2.T = lm6Var3.t0;
                                            c86Var2.c0(tL_chatInviteExported2);
                                            lm6Var3.presentFragment(c86Var2);
                                            break;
                                        default:
                                            final im6 im6Var6 = im6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = im6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(im6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = xd6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = xd6.M0(2131745742, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(xd6.M0(2131745743, null), new fd() { // from class: gm6
                                                @Override // fd
                                                public final void u(id idVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    im6 im6Var32 = im6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            im6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            im6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            tn8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, !im6Var.n.permanent && lm6Var.q0);
                            final byte b4 = 4;
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: fm6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b32 = 1;
                                    switch (b4) {
                                        case 0:
                                            final im6 im6Var2 = im6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = im6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(im6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = xd6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = xd6.M0(2131751490, null);
                                            alertDialog$Builder4.j(xd6.M0(2131751555, null), new fd() { // from class: gm6
                                                @Override // fd
                                                public final void u(id idVar4, int i2) {
                                                    byte b42 = b32;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    im6 im6Var32 = im6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            im6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            im6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            tn8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            im6 im6Var3 = im6Var;
                                            try {
                                                if (im6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", im6Var3.n.link));
                                                    e31.j(im6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ed4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            im6 im6Var4 = im6Var;
                                            lm6 lm6Var2 = im6Var4.L;
                                            try {
                                                if (im6Var4.n.link != null) {
                                                    Context context2 = im6Var4.getContext();
                                                    String str3 = im6Var4.n.link;
                                                    lm6Var2.showDialog(new hm6(im6Var4, context2, str3, str3, lm6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ed4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            im6 im6Var5 = im6Var;
                                            lm6 lm6Var3 = im6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = im6Var5.n;
                                            c86 c86Var2 = new c86(1, lm6Var3.n);
                                            c86Var2.T = lm6Var3.t0;
                                            c86Var2.c0(tL_chatInviteExported2);
                                            lm6Var3.presentFragment(c86Var2);
                                            break;
                                        default:
                                            final im6 im6Var6 = im6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = im6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(im6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = xd6.M0(2131745745, null);
                                            alertDialog$Builder5.a.S = xd6.M0(2131745742, null);
                                            final byte b42 = 0;
                                            alertDialog$Builder5.j(xd6.M0(2131745743, null), new fd() { // from class: gm6
                                                @Override // fd
                                                public final void u(id idVar4, int i2) {
                                                    byte b422 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    im6 im6Var32 = im6Var6;
                                                    switch (b422) {
                                                        case 0:
                                                            im6Var32.L.i0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            im6Var32.L.d0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            tn8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, xd6.M0(2131745742, null), lm6Var.q0, true);
                        }
                        I.Z(lm6Var.b.Y0(im6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 26:
                ((vw6) obj).dismiss();
                break;
            case 27:
                d87 d87Var = (d87) obj;
                d87.b(d87Var.getContext(), d87Var.a, d87Var.n, false, d87Var.y, new hb6(d87Var, (byte) 26), d87Var.c);
                break;
            case 28:
                i97 i97Var = (i97) obj;
                long j = i97Var.b;
                if (!i97Var.n.w4()) {
                    if (i97Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) i97Var.getParentLayout().getFragmentStack().get(i97Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof cv1) && ((cv1) eVar).e.id == j) {
                            i97Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = uv6.k(j, "chat_id");
                    k.putInt("message_id", i97Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    i97Var.presentFragment(new cv1(k));
                    break;
                }
                break;
            default:
                ((j97) obj).dismiss();
                break;
        }
    }
}

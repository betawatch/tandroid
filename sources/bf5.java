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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bf5(Object obj, byte b) {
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
                ef5 ef5Var = (ef5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(ef5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    ef5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 1:
                pc5 pc5Var = (pc5) obj;
                pc5Var.z0(pc5Var.m1);
                pc5Var.dismiss();
                break;
            case 2:
                ii2 ii2Var = (ii2) obj;
                CheckBoxBase checkBoxBase = ii2Var.a;
                ii2Var.a(!checkBoxBase.q, true);
                qh7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 3:
                ig5 ig5Var = (ig5) obj;
                ig5Var.d(ig5Var);
                break;
            case 4:
                ((kg5) obj).b.a1(19);
                break;
            case 5:
                ah5 ah5Var = ((yg5) obj).J;
                ah5Var.Y = null;
                ah5Var.a0.b();
                ah5Var.h.b();
                ah5Var.m0();
                ah5Var.w0();
                break;
            case 6:
                ((th5) obj).d.i0(null);
                break;
            case 7:
                ((gi5) obj).dismiss();
                break;
            case 8:
                dj5 dj5Var = (dj5) obj;
                dj5Var.a0(!dj5Var.E, true);
                th7 th7Var = dj5Var.r;
                boolean z = dj5Var.E;
                ValueAnimator valueAnimator = th7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(th7Var.e, z ? 1.0f : 0.0f);
                th7Var.f = ofFloat;
                ofFloat.addUpdateListener(new ff0(th7Var, (byte) 9));
                th7Var.f.addListener(new oi4((byte) 15, th7Var, z));
                th7Var.f.setDuration(320L);
                th7Var.f.setInterpolator(n63.h);
                th7Var.f.start();
                break;
            case 9:
                ((nt5) obj).dismiss();
                break;
            case 10:
                ((rw5) obj).f0();
                break;
            case 11:
                ((wx5) obj).performClick();
                break;
            case 12:
                n06 n06Var = (n06) obj;
                n06Var.u1 = qh7.s1(n06Var.a).j1(k97.C1(n06Var.s1));
                n06Var.v1 = true;
                n06Var.dismiss();
                break;
            case 13:
                p06 p06Var = (p06) obj;
                p06Var.h1 = true;
                p06Var.dismiss();
                break;
            case 14:
                ((v06) obj).dismiss();
                break;
            case 15:
                ((ta5) obj).run();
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
                ((db6) obj).performClick();
                break;
            case 18:
                ja6 ja6Var = (ja6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ja6Var.getParentActivity());
                String M0 = fg6.M0(2131745698, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.U = M0;
                wdVar.S = fg6.M0(2131745695, null);
                alertDialog$Builder.j(fg6.M0(2131745696, null), new z96(ja6Var, c == true ? 1 : 0));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                ja6Var.showDialog(wdVar);
                break;
            case 19:
                ((rb8) obj).p(!r12.g0, true);
                break;
            case 20:
                ((mh6) obj).J();
                break;
            case 21:
                final nk6 nk6Var = (nk6) obj;
                im6 im6Var = nk6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(im6Var.getParentActivity());
                String M02 = fg6.M0(2131745743, "RestorePasswordNoEmailTitle");
                wd wdVar2 = alertDialog$Builder2.a;
                wdVar2.S = M02;
                wdVar2.U = fg6.M0(2131745747, "RestoreEmailTroubleText");
                String M03 = fg6.M0(2131747506, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new td() { // from class: mk6
                    @Override // td
                    public final void r(wd wdVar3, int i2) {
                        byte b3 = objArr3;
                        nk6 nk6Var2 = nk6Var;
                        switch (b3) {
                            case 0:
                                nk6Var2.E.J1(6, true, new Bundle(), true);
                                break;
                            default:
                                nk6Var2.E.O1(nk6Var2.r, nk6Var2.s, nk6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = fg6.M0(2131745789, null);
                final char c4 = c2 == true ? 1 : 0;
                alertDialog$Builder2.g(M04, new td() { // from class: mk6
                    @Override // td
                    public final void r(wd wdVar3, int i2) {
                        byte b3 = c4;
                        nk6 nk6Var2 = nk6Var;
                        switch (b3) {
                            case 0:
                                nk6Var2.E.J1(6, true, new Bundle(), true);
                                break;
                            default:
                                nk6Var2.E.O1(nk6Var2.r, nk6Var2.s, nk6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = im6Var.showDialog(wdVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 22:
                vk6 vk6Var = (vk6) obj;
                im6 im6Var2 = vk6Var.H;
                if (im6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(im6Var2.getParentActivity());
                    String M05 = fg6.M0(2131745771, "ResetMyAccountWarning");
                    wd wdVar3 = alertDialog$Builder3.a;
                    wdVar3.S = M05;
                    wdVar3.U = fg6.M0(2131745769, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(fg6.M0(2131745770, "ResetMyAccountWarningReset"), new d45((Object) vk6Var, (byte) 28));
                    alertDialog$Builder3.g(fg6.M0(2131752563, "Cancel"), null);
                    im6Var2.showDialog(wdVar3);
                    break;
                }
                break;
            case 23:
                xk6 xk6Var = (xk6) obj;
                yt7.e().a(new cd0(xk6Var, b2), yt7.h5);
                Context context = xk6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = j21.h;
                r4f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                wd4 a = mwe.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new c64(xk6Var, a, (byte) 25));
                break;
            case 24:
                co6 co6Var = (co6) obj;
                co6Var.M.c(co6Var, true);
                break;
            case 25:
                final qo6 qo6Var = (qo6) obj;
                to6 to6Var = qo6Var.L;
                if (qo6Var.n != null) {
                    View view2 = to6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        sy5 I = sy5.I((ViewGroup) view2, null, qo6Var);
                        if (qo6Var.n.revoked) {
                            String M06 = fg6.M0(2131751556, null);
                            final Object[] objArr4 = objArr2 == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M06, new Runnable() { // from class: no6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (objArr4) {
                                        case 0:
                                            final qo6 qo6Var2 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qo6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qo6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fg6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = fg6.M0(2131751491, null);
                                            alertDialog$Builder4.j(fg6.M0(2131751556, null), new td() { // from class: oo6
                                                @Override // td
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b4 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    qo6 qo6Var3 = qo6Var2;
                                                    switch (b4) {
                                                        case 0:
                                                            qo6Var3.L.j0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            qo6Var3.L.e0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            qo6 qo6Var3 = qo6Var;
                                            try {
                                                if (qo6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qo6Var3.n.link));
                                                    h41.j(qo6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            qo6 qo6Var4 = qo6Var;
                                            to6 to6Var2 = qo6Var4.L;
                                            try {
                                                if (qo6Var4.n.link != null) {
                                                    Context context2 = qo6Var4.getContext();
                                                    String str3 = qo6Var4.n.link;
                                                    to6Var2.showDialog(new po6(qo6Var4, context2, str3, str3, to6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                if4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            qo6 qo6Var5 = qo6Var;
                                            to6 to6Var3 = qo6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qo6Var5.n;
                                            ja6 ja6Var2 = new ja6(1, to6Var3.n);
                                            ja6Var2.T = to6Var3.t0;
                                            ja6Var2.d0(tL_chatInviteExported2);
                                            to6Var3.presentFragment(ja6Var2);
                                            break;
                                        default:
                                            final qo6 qo6Var6 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qo6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qo6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fg6.M0(2131745698, null);
                                            alertDialog$Builder5.a.S = fg6.M0(2131745695, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(fg6.M0(2131745696, null), new td() { // from class: oo6
                                                @Override // td
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qo6 qo6Var32 = qo6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M07 = fg6.M0(2131751720, null);
                            final char c5 = c3 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M07, new Runnable() { // from class: no6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (c5) {
                                        case 0:
                                            final qo6 qo6Var2 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qo6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qo6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fg6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = fg6.M0(2131751491, null);
                                            alertDialog$Builder4.j(fg6.M0(2131751556, null), new td() { // from class: oo6
                                                @Override // td
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b42 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    qo6 qo6Var32 = qo6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            qo6 qo6Var3 = qo6Var;
                                            try {
                                                if (qo6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qo6Var3.n.link));
                                                    h41.j(qo6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            qo6 qo6Var4 = qo6Var;
                                            to6 to6Var2 = qo6Var4.L;
                                            try {
                                                if (qo6Var4.n.link != null) {
                                                    Context context2 = qo6Var4.getContext();
                                                    String str3 = qo6Var4.n.link;
                                                    to6Var2.showDialog(new po6(qo6Var4, context2, str3, str3, to6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                if4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            qo6 qo6Var5 = qo6Var;
                                            to6 to6Var3 = qo6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qo6Var5.n;
                                            ja6 ja6Var2 = new ja6(1, to6Var3.n);
                                            ja6Var2.T = to6Var3.t0;
                                            ja6Var2.d0(tL_chatInviteExported2);
                                            to6Var3.presentFragment(ja6Var2);
                                            break;
                                        default:
                                            final qo6 qo6Var6 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qo6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qo6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fg6.M0(2131745698, null);
                                            alertDialog$Builder5.a.S = fg6.M0(2131745695, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(fg6.M0(2131745696, null), new td() { // from class: oo6
                                                @Override // td
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qo6 qo6Var32 = qo6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, fg6.M0(2131745131, null), new Runnable() { // from class: no6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b3 = 1;
                                    switch (b2) {
                                        case 0:
                                            final qo6 qo6Var2 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qo6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qo6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fg6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = fg6.M0(2131751491, null);
                                            alertDialog$Builder4.j(fg6.M0(2131751556, null), new td() { // from class: oo6
                                                @Override // td
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b42 = b3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    qo6 qo6Var32 = qo6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            qo6 qo6Var3 = qo6Var;
                                            try {
                                                if (qo6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qo6Var3.n.link));
                                                    h41.j(qo6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            qo6 qo6Var4 = qo6Var;
                                            to6 to6Var2 = qo6Var4.L;
                                            try {
                                                if (qo6Var4.n.link != null) {
                                                    Context context2 = qo6Var4.getContext();
                                                    String str3 = qo6Var4.n.link;
                                                    to6Var2.showDialog(new po6(qo6Var4, context2, str3, str3, to6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                if4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            qo6 qo6Var5 = qo6Var;
                                            to6 to6Var3 = qo6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qo6Var5.n;
                                            ja6 ja6Var2 = new ja6(1, to6Var3.n);
                                            ja6Var2.T = to6Var3.t0;
                                            ja6Var2.d0(tL_chatInviteExported2);
                                            to6Var3.presentFragment(ja6Var2);
                                            break;
                                        default:
                                            final qo6 qo6Var6 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qo6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qo6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fg6.M0(2131745698, null);
                                            alertDialog$Builder5.a.S = fg6.M0(2131745695, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(fg6.M0(2131745696, null), new td() { // from class: oo6
                                                @Override // td
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qo6 qo6Var32 = qo6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            final byte b3 = 3;
                            I.l(R.drawable.msg_edit, fg6.M0(2131751235, null), new Runnable() { // from class: no6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b32 = 1;
                                    switch (b3) {
                                        case 0:
                                            final qo6 qo6Var2 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qo6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qo6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fg6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = fg6.M0(2131751491, null);
                                            alertDialog$Builder4.j(fg6.M0(2131751556, null), new td() { // from class: oo6
                                                @Override // td
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b42 = b32;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    qo6 qo6Var32 = qo6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            qo6 qo6Var3 = qo6Var;
                                            try {
                                                if (qo6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qo6Var3.n.link));
                                                    h41.j(qo6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            qo6 qo6Var4 = qo6Var;
                                            to6 to6Var2 = qo6Var4.L;
                                            try {
                                                if (qo6Var4.n.link != null) {
                                                    Context context2 = qo6Var4.getContext();
                                                    String str3 = qo6Var4.n.link;
                                                    to6Var2.showDialog(new po6(qo6Var4, context2, str3, str3, to6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                if4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            qo6 qo6Var5 = qo6Var;
                                            to6 to6Var3 = qo6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qo6Var5.n;
                                            ja6 ja6Var2 = new ja6(1, to6Var3.n);
                                            ja6Var2.T = to6Var3.t0;
                                            ja6Var2.d0(tL_chatInviteExported2);
                                            to6Var3.presentFragment(ja6Var2);
                                            break;
                                        default:
                                            final qo6 qo6Var6 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qo6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qo6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fg6.M0(2131745698, null);
                                            alertDialog$Builder5.a.S = fg6.M0(2131745695, null);
                                            final byte b4 = 0;
                                            alertDialog$Builder5.j(fg6.M0(2131745696, null), new td() { // from class: oo6
                                                @Override // td
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b42 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qo6 qo6Var32 = qo6Var6;
                                                    switch (b42) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, !qo6Var.n.permanent && to6Var.q0);
                            final byte b4 = 4;
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: no6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b32 = 1;
                                    switch (b4) {
                                        case 0:
                                            final qo6 qo6Var2 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qo6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qo6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fg6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = fg6.M0(2131751491, null);
                                            alertDialog$Builder4.j(fg6.M0(2131751556, null), new td() { // from class: oo6
                                                @Override // td
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b42 = b32;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    qo6 qo6Var32 = qo6Var2;
                                                    switch (b42) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            qo6 qo6Var3 = qo6Var;
                                            try {
                                                if (qo6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qo6Var3.n.link));
                                                    h41.j(qo6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            qo6 qo6Var4 = qo6Var;
                                            to6 to6Var2 = qo6Var4.L;
                                            try {
                                                if (qo6Var4.n.link != null) {
                                                    Context context2 = qo6Var4.getContext();
                                                    String str3 = qo6Var4.n.link;
                                                    to6Var2.showDialog(new po6(qo6Var4, context2, str3, str3, to6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                if4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            qo6 qo6Var5 = qo6Var;
                                            to6 to6Var3 = qo6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qo6Var5.n;
                                            ja6 ja6Var2 = new ja6(1, to6Var3.n);
                                            ja6Var2.T = to6Var3.t0;
                                            ja6Var2.d0(tL_chatInviteExported2);
                                            to6Var3.presentFragment(ja6Var2);
                                            break;
                                        default:
                                            final qo6 qo6Var6 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qo6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qo6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fg6.M0(2131745698, null);
                                            alertDialog$Builder5.a.S = fg6.M0(2131745695, null);
                                            final byte b42 = 0;
                                            alertDialog$Builder5.j(fg6.M0(2131745696, null), new td() { // from class: oo6
                                                @Override // td
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b422 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qo6 qo6Var32 = qo6Var6;
                                                    switch (b422) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, fg6.M0(2131745695, null), to6Var.q0, true);
                        }
                        I.Z(to6Var.b.a1(qo6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 26:
                ((cz6) obj).dismiss();
                break;
            case 27:
                oa7 oa7Var = (oa7) obj;
                oa7.b(oa7Var.getContext(), oa7Var.a, oa7Var.n, false, oa7Var.y, new pa6(oa7Var, (byte) 29), oa7Var.c);
                break;
            case 28:
                tb7 tb7Var = (tb7) obj;
                long j = tb7Var.b;
                if (!tb7Var.n.x4()) {
                    if (tb7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) tb7Var.getParentLayout().getFragmentStack().get(tb7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof gw1) && ((gw1) eVar).e.id == j) {
                            tb7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = ez6.k(j, "chat_id");
                    k.putInt("message_id", tb7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    tb7Var.presentFragment(new gw1(k));
                    break;
                }
                break;
            default:
                ((vb7) obj).dismiss();
                break;
        }
    }
}

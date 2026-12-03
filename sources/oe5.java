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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oe5(Object obj, byte b) {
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
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                re5 re5Var = (re5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(re5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    re5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 1:
                bc5 bc5Var = (bc5) obj;
                bc5Var.z0(bc5Var.m1);
                bc5Var.dismiss();
                break;
            case 2:
                ei2 ei2Var = (ei2) obj;
                CheckBoxBase checkBoxBase = ei2Var.a;
                ei2Var.a(!checkBoxBase.q, true);
                ah7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 3:
                vf5 vf5Var = (vf5) obj;
                vf5Var.d(vf5Var);
                break;
            case 4:
                ((xf5) obj).b.a1(19);
                break;
            case 5:
                ng5 ng5Var = ((lg5) obj).J;
                ng5Var.Y = null;
                ng5Var.a0.b();
                ng5Var.h.b();
                ng5Var.m0();
                ng5Var.w0();
                break;
            case 6:
                ((gh5) obj).d.i0(null);
                break;
            case 7:
                ((sh5) obj).dismiss();
                break;
            case 8:
                pi5 pi5Var = (pi5) obj;
                pi5Var.a0(!pi5Var.E, true);
                dh7 dh7Var = pi5Var.r;
                boolean z = pi5Var.E;
                ValueAnimator valueAnimator = dh7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(dh7Var.e, z ? 1.0f : 0.0f);
                dh7Var.f = ofFloat;
                ofFloat.addUpdateListener(new af0(dh7Var, (byte) 9));
                dh7Var.f.addListener(new ai4((byte) 15, dh7Var, z));
                dh7Var.f.setDuration(320L);
                dh7Var.f.setInterpolator(k63.h);
                dh7Var.f.start();
                break;
            case 9:
                ((zs5) obj).dismiss();
                break;
            case 10:
                ((ew5) obj).f0();
                break;
            case 11:
                ((jx5) obj).performClick();
                break;
            case 12:
                zz5 zz5Var = (zz5) obj;
                zz5Var.u1 = ah7.s1(zz5Var.a).j1(u87.C1(zz5Var.s1));
                zz5Var.v1 = true;
                zz5Var.dismiss();
                break;
            case 13:
                b06 b06Var = (b06) obj;
                b06Var.h1 = true;
                b06Var.dismiss();
                break;
            case 14:
                ((h06) obj).dismiss();
                break;
            case 15:
                ((fa5) obj).run();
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
                ((oa6) obj).performClick();
                break;
            case 18:
                u96 u96Var = (u96) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u96Var.getParentActivity());
                String M0 = qf6.M0(2131745738, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.U = M0;
                qdVar.S = qf6.M0(2131745735, null);
                alertDialog$Builder.j(qf6.M0(2131745736, null), new k96(u96Var, c == true ? 1 : 0));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                u96Var.showDialog(qdVar);
                break;
            case 19:
                ((ba8) obj).p(!r13.g0, true);
                break;
            case 20:
                ((xg6) obj).J();
                break;
            case 21:
                final yj6 yj6Var = (yj6) obj;
                tl6 tl6Var = yj6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tl6Var.getParentActivity());
                String M02 = qf6.M0(2131745783, "RestorePasswordNoEmailTitle");
                qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.S = M02;
                qdVar2.U = qf6.M0(2131745787, "RestoreEmailTroubleText");
                String M03 = qf6.M0(2131747545, null);
                final Object[] objArr3 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new nd() { // from class: xj6
                    @Override // nd
                    public final void n(qd qdVar3, int i2) {
                        byte b4 = objArr3;
                        yj6 yj6Var2 = yj6Var;
                        switch (b4) {
                            case 0:
                                yj6Var2.E.J1(6, true, new Bundle(), true);
                                break;
                            default:
                                yj6Var2.E.O1(yj6Var2.r, yj6Var2.s, yj6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = qf6.M0(2131745829, null);
                final char c4 = c2 == true ? 1 : 0;
                alertDialog$Builder2.g(M04, new nd() { // from class: xj6
                    @Override // nd
                    public final void n(qd qdVar3, int i2) {
                        byte b4 = c4;
                        yj6 yj6Var2 = yj6Var;
                        switch (b4) {
                            case 0:
                                yj6Var2.E.J1(6, true, new Bundle(), true);
                                break;
                            default:
                                yj6Var2.E.O1(yj6Var2.r, yj6Var2.s, yj6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = tl6Var.showDialog(qdVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 22:
                gk6 gk6Var = (gk6) obj;
                tl6 tl6Var2 = gk6Var.H;
                if (tl6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(tl6Var2.getParentActivity());
                    String M05 = qf6.M0(2131745811, "ResetMyAccountWarning");
                    qd qdVar3 = alertDialog$Builder3.a;
                    qdVar3.S = M05;
                    qdVar3.U = qf6.M0(2131745809, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(qf6.M0(2131745810, "ResetMyAccountWarningReset"), new p35(gk6Var, b2));
                    alertDialog$Builder3.g(qf6.M0(2131752562, "Cancel"), null);
                    tl6Var2.showDialog(qdVar3);
                    break;
                }
                break;
            case 23:
                ik6 ik6Var = (ik6) obj;
                es7.e().a(new xc0(ik6Var, b3), es7.f5);
                Context context = ik6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = e21.h;
                u2f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                jd4 a = rue.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new y54(ik6Var, a, (byte) 25));
                break;
            case 24:
                mn6 mn6Var = (mn6) obj;
                mn6Var.M.a(mn6Var, true);
                break;
            case 25:
                final ao6 ao6Var = (ao6) obj;
                do6 do6Var = ao6Var.L;
                if (ao6Var.n != null) {
                    View view2 = do6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        dy5 I = dy5.I((ViewGroup) view2, null, ao6Var);
                        if (ao6Var.n.revoked) {
                            String M06 = qf6.M0(2131751555, null);
                            final Object[] objArr4 = objArr2 == true ? 1 : 0;
                            I.b(R.drawable.msg_delete, M06, new Runnable() { // from class: xn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b4 = 1;
                                    switch (objArr4) {
                                        case 0:
                                            final ao6 ao6Var2 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ao6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ao6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = qf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = qf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(qf6.M0(2131751555, null), new nd() { // from class: yn6
                                                @Override // nd
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b5 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    ao6 ao6Var3 = ao6Var2;
                                                    switch (b5) {
                                                        case 0:
                                                            ao6Var3.L.j0(tL_chatInviteExported2);
                                                            break;
                                                        default:
                                                            ao6Var3.L.e0(tL_chatInviteExported2);
                                                            break;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            ao6 ao6Var3 = ao6Var;
                                            try {
                                                if (ao6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ao6Var3.n.link));
                                                    c41.j(ao6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            ao6 ao6Var4 = ao6Var;
                                            do6 do6Var2 = ao6Var4.L;
                                            try {
                                                if (ao6Var4.n.link != null) {
                                                    Context context2 = ao6Var4.getContext();
                                                    String str3 = ao6Var4.n.link;
                                                    do6Var2.showDialog(new zn6(ao6Var4, context2, str3, str3, do6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            ao6 ao6Var5 = ao6Var;
                                            do6 do6Var3 = ao6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ao6Var5.n;
                                            u96 u96Var2 = new u96(1, do6Var3.n);
                                            u96Var2.T = do6Var3.t0;
                                            u96Var2.d0(tL_chatInviteExported2);
                                            do6Var3.presentFragment(u96Var2);
                                            break;
                                        default:
                                            final ao6 ao6Var6 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ao6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ao6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = qf6.M0(2131745738, null);
                                            alertDialog$Builder5.a.S = qf6.M0(2131745735, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(qf6.M0(2131745736, null), new nd() { // from class: yn6
                                                @Override // nd
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ao6 ao6Var32 = ao6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, true);
                        } else {
                            String M07 = qf6.M0(2131751719, null);
                            final char c5 = c3 == true ? 1 : 0;
                            I.b(R.drawable.msg_copy, M07, new Runnable() { // from class: xn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b4 = 1;
                                    switch (c5) {
                                        case 0:
                                            final ao6 ao6Var2 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ao6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ao6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = qf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = qf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(qf6.M0(2131751555, null), new nd() { // from class: yn6
                                                @Override // nd
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b52 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ao6 ao6Var32 = ao6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            ao6 ao6Var3 = ao6Var;
                                            try {
                                                if (ao6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ao6Var3.n.link));
                                                    c41.j(ao6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            ao6 ao6Var4 = ao6Var;
                                            do6 do6Var2 = ao6Var4.L;
                                            try {
                                                if (ao6Var4.n.link != null) {
                                                    Context context2 = ao6Var4.getContext();
                                                    String str3 = ao6Var4.n.link;
                                                    do6Var2.showDialog(new zn6(ao6Var4, context2, str3, str3, do6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            ao6 ao6Var5 = ao6Var;
                                            do6 do6Var3 = ao6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ao6Var5.n;
                                            u96 u96Var2 = new u96(1, do6Var3.n);
                                            u96Var2.T = do6Var3.t0;
                                            u96Var2.d0(tL_chatInviteExported2);
                                            do6Var3.presentFragment(u96Var2);
                                            break;
                                        default:
                                            final ao6 ao6Var6 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ao6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ao6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = qf6.M0(2131745738, null);
                                            alertDialog$Builder5.a.S = qf6.M0(2131745735, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(qf6.M0(2131745736, null), new nd() { // from class: yn6
                                                @Override // nd
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ao6 ao6Var32 = ao6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            I.b(R.drawable.msg_share, qf6.M0(2131745171, null), new Runnable() { // from class: xn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b4 = 1;
                                    switch (b3) {
                                        case 0:
                                            final ao6 ao6Var2 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ao6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ao6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = qf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = qf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(qf6.M0(2131751555, null), new nd() { // from class: yn6
                                                @Override // nd
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b52 = b4;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ao6 ao6Var32 = ao6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            ao6 ao6Var3 = ao6Var;
                                            try {
                                                if (ao6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ao6Var3.n.link));
                                                    c41.j(ao6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            ao6 ao6Var4 = ao6Var;
                                            do6 do6Var2 = ao6Var4.L;
                                            try {
                                                if (ao6Var4.n.link != null) {
                                                    Context context2 = ao6Var4.getContext();
                                                    String str3 = ao6Var4.n.link;
                                                    do6Var2.showDialog(new zn6(ao6Var4, context2, str3, str3, do6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            ao6 ao6Var5 = ao6Var;
                                            do6 do6Var3 = ao6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ao6Var5.n;
                                            u96 u96Var2 = new u96(1, do6Var3.n);
                                            u96Var2.T = do6Var3.t0;
                                            u96Var2.d0(tL_chatInviteExported2);
                                            do6Var3.presentFragment(u96Var2);
                                            break;
                                        default:
                                            final ao6 ao6Var6 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ao6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ao6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = qf6.M0(2131745738, null);
                                            alertDialog$Builder5.a.S = qf6.M0(2131745735, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(qf6.M0(2131745736, null), new nd() { // from class: yn6
                                                @Override // nd
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ao6 ao6Var32 = ao6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, false);
                            final byte b4 = 3;
                            I.l(R.drawable.msg_edit, qf6.M0(2131751234, null), new Runnable() { // from class: xn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b42 = 1;
                                    switch (b4) {
                                        case 0:
                                            final ao6 ao6Var2 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ao6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ao6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = qf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = qf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(qf6.M0(2131751555, null), new nd() { // from class: yn6
                                                @Override // nd
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b52 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ao6 ao6Var32 = ao6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            ao6 ao6Var3 = ao6Var;
                                            try {
                                                if (ao6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ao6Var3.n.link));
                                                    c41.j(ao6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            ao6 ao6Var4 = ao6Var;
                                            do6 do6Var2 = ao6Var4.L;
                                            try {
                                                if (ao6Var4.n.link != null) {
                                                    Context context2 = ao6Var4.getContext();
                                                    String str3 = ao6Var4.n.link;
                                                    do6Var2.showDialog(new zn6(ao6Var4, context2, str3, str3, do6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            ao6 ao6Var5 = ao6Var;
                                            do6 do6Var3 = ao6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ao6Var5.n;
                                            u96 u96Var2 = new u96(1, do6Var3.n);
                                            u96Var2.T = do6Var3.t0;
                                            u96Var2.d0(tL_chatInviteExported2);
                                            do6Var3.presentFragment(u96Var2);
                                            break;
                                        default:
                                            final ao6 ao6Var6 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ao6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ao6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = qf6.M0(2131745738, null);
                                            alertDialog$Builder5.a.S = qf6.M0(2131745735, null);
                                            final byte b5 = 0;
                                            alertDialog$Builder5.j(qf6.M0(2131745736, null), new nd() { // from class: yn6
                                                @Override // nd
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b52 = b5;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ao6 ao6Var32 = ao6Var6;
                                                    switch (b52) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, !ao6Var.n.permanent && do6Var.q0);
                            final byte b5 = 4;
                            I.m(R.drawable.msg_delete, new Runnable() { // from class: xn6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final byte b42 = 1;
                                    switch (b5) {
                                        case 0:
                                            final ao6 ao6Var2 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ao6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ao6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = qf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = qf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(qf6.M0(2131751555, null), new nd() { // from class: yn6
                                                @Override // nd
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b52 = b42;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ao6 ao6Var32 = ao6Var2;
                                                    switch (b52) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            break;
                                        case 1:
                                            ao6 ao6Var3 = ao6Var;
                                            try {
                                                if (ao6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ao6Var3.n.link));
                                                    c41.j(ao6Var3.L).j();
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                            break;
                                        case 2:
                                            ao6 ao6Var4 = ao6Var;
                                            do6 do6Var2 = ao6Var4.L;
                                            try {
                                                if (ao6Var4.n.link != null) {
                                                    Context context2 = ao6Var4.getContext();
                                                    String str3 = ao6Var4.n.link;
                                                    do6Var2.showDialog(new zn6(ao6Var4, context2, str3, str3, do6Var2.getResourceProvider()));
                                                    break;
                                                }
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                            break;
                                        case 3:
                                            ao6 ao6Var5 = ao6Var;
                                            do6 do6Var3 = ao6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ao6Var5.n;
                                            u96 u96Var2 = new u96(1, do6Var3.n);
                                            u96Var2.T = do6Var3.t0;
                                            u96Var2.d0(tL_chatInviteExported2);
                                            do6Var3.presentFragment(u96Var2);
                                            break;
                                        default:
                                            final ao6 ao6Var6 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ao6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ao6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = qf6.M0(2131745738, null);
                                            alertDialog$Builder5.a.S = qf6.M0(2131745735, null);
                                            final byte b52 = 0;
                                            alertDialog$Builder5.j(qf6.M0(2131745736, null), new nd() { // from class: yn6
                                                @Override // nd
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b522 = b52;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ao6 ao6Var32 = ao6Var6;
                                                    switch (b522) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            break;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            break;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            break;
                                    }
                                }
                            }, qf6.M0(2131745735, null), do6Var.q0, true);
                        }
                        I.Z(do6Var.b.Z0(ao6Var, false));
                        I.c0();
                        break;
                    }
                }
                break;
            case 26:
                ((my6) obj).dismiss();
                break;
            case 27:
                y97 y97Var = (y97) obj;
                y97.b(y97Var.getContext(), y97Var.a, y97Var.n, false, y97Var.y, new rc6(y97Var, b2), y97Var.c);
                break;
            case 28:
                db7 db7Var = (db7) obj;
                long j = db7Var.b;
                if (!db7Var.n.x4()) {
                    if (db7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) db7Var.getParentLayout().getFragmentStack().get(db7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof cw1) && ((cw1) eVar).e.id == j) {
                            db7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = x07.k(j, "chat_id");
                    k.putInt("message_id", db7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    db7Var.presentFragment(new cw1(k));
                    break;
                }
                break;
            default:
                ((eb7) obj).dismiss();
                break;
        }
    }
}

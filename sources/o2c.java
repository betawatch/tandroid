// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_payments_getPaymentReceipt;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o2c implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o2c(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rq2 rq2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((lq3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                break;
            case 1:
                ((lq3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 2:
                CharSequence charSequence = (CharSequence) this.b;
                abb abbVar = (abb) this.c;
                cn.g(charSequence);
                abbVar.run();
                break;
            case 3:
                i01 i01Var = (i01) this.b;
                boolean[] zArr = (boolean[]) this.c;
                i01Var.dismiss();
                if (!zArr[0]) {
                    pq7.f1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 4:
                qbc qbcVar = (qbc) this.b;
                Context context = (Context) this.c;
                if (qbcVar.getParentActivity() != null) {
                    fxd fxdVar = new fxd(qbcVar.getParentActivity(), (h8c) null);
                    ((i01) fxdVar.b).x0 = false;
                    LinearLayout j = dg9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(xo6.M0(2131752035, null));
                    rl4.w(textView, l8c.d5, null, 1, 20.0f);
                    j.addView(textView, mgf.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new x72((byte) 26));
                    ((i01) fxdVar.b).Q = j;
                    ArrayList arrayList = new ArrayList();
                    int size = l8c.F.size();
                    while (b2 < size) {
                        k8c k8cVar = (k8c) l8c.F.get(b2);
                        TLRPC.TL_theme tL_theme = k8cVar.J;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(k8cVar);
                        }
                        b2++;
                    }
                    a9c a9cVar = new a9c(context, qbcVar, arrayList, new ArrayList(), fxdVar);
                    j.addView(a9cVar, mgf.k(0.0f, 7.0f, 0.0f, 1.0f, -1, j38.d2));
                    a9cVar.I1(qbcVar.fragmentView.getMeasuredWidth());
                    qbcVar.showDialog((i01) fxdVar.b);
                    break;
                }
                break;
            case 5:
                jlc jlcVar = (jlc) this.b;
                av1 av1Var = (av1) this.c;
                jlcVar.d();
                yx1 yx1Var = av1Var.a;
                wic m0 = wic.m0(-yx1Var.p6, 0L);
                m0.H = yx1Var;
                yx1Var.presentFragment(m0);
                break;
            case 6:
                gpc gpcVar = (gpc) this.b;
                suc sucVar = (suc) this.c;
                gpcVar.e2 = false;
                gpcVar.O0();
                sucVar.O(true);
                gpcVar.z0();
                break;
            case 7:
                apc apcVar = (apc) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = apcVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(m93.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                xu1 xu1Var = (xu1) this.b;
                ((o8) this.c).d(true);
                lpc.a(xu1Var.getContext(), xu1Var.d);
                break;
            case 9:
                f81 f81Var = (f81) this.b;
                i01 i01Var2 = (i01) this.c;
                if (f81Var.M > 0) {
                    cn.E3(3.0f, f81Var, null);
                    tz0.H.a();
                    break;
                } else {
                    i01Var2.dismiss();
                    break;
                }
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.m0;
                undoView.d(1, true);
                TLMethod_payments_getPaymentReceipt tLMethod_payments_getPaymentReceipt = new TLMethod_payments_getPaymentReceipt();
                tLMethod_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tLMethod_payments_getPaymentReceipt.peer = eVar.getMessagesController().p1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tLMethod_payments_getPaymentReceipt, new aka(undoView, (byte) 18), 2);
                break;
            case 11:
                tvc tvcVar = (tvc) this.b;
                File file = (File) this.c;
                Activity X = cn.X(tvcVar.getContext());
                if (X != null) {
                    cn.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    tvcVar.dismiss();
                    break;
                }
                break;
            case 12:
                bxc bxcVar = (bxc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = bxcVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    bxcVar.g2.remove(l);
                }
                bxcVar.U0();
                bxcVar.T1.b(true, hashSet, new vwc(bxcVar, (byte) 5), null);
                bxcVar.c1(true, true);
                bxcVar.V0();
                break;
            case 13:
                final bxc bxcVar2 = (bxc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                g76 I = g76.I(bxcVar2.c, bxcVar2.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, xo6.M0(2131745154, null), new Runnable() { // from class: ywc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        bxc bxcVar3 = bxcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = bxcVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new yx1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        wi0 wi0Var = new wi0();
                                        wi0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            T.showAsSheet(new yx1(bundle2), wi0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = bxcVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != null) {
                                            wi0 wi0Var2 = new wi0();
                                            wi0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle4, null), wi0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, xo6.M0(2131747348, null), new Runnable() { // from class: ywc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        bxc bxcVar3 = bxcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = bxcVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new yx1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        wi0 wi0Var = new wi0();
                                        wi0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            T.showAsSheet(new yx1(bundle2), wi0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = bxcVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != null) {
                                            wi0 wi0Var2 = new wi0();
                                            wi0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle4, null), wi0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.c0();
                break;
            case 14:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                break;
            case 15:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                break;
            case 16:
                r7d r7dVar = (r7d) this.b;
                Activity activity = (Activity) this.c;
                bxc bxcVar3 = r7dVar.Q;
                if (bxcVar3 != null) {
                    bxcVar3.dismiss();
                    r7dVar.Q = null;
                }
                bxc bxcVar4 = new bxc(activity, r7dVar.a, new bb3());
                TLRPC.User user2 = r7dVar.c;
                long j2 = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = r7dVar.d;
                long[] jArr = {j2, user3 != null ? user3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    bxcVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                bxcVar4.b1(false, true);
                bxcVar4.s2 = new os0((byte) 4);
                r7dVar.Q = bxcVar4;
                bxcVar4.show();
                break;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                jl2 jl2Var = (jl2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                jl2Var.c(z, true);
                break;
            case 18:
                k8d k8dVar = (k8d) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        r7d.n((Activity) context2, k8dVar.Q);
                        break;
                    }
                }
                break;
            case 19:
                gdd gddVar = (gdd) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    gddVar.dismiss();
                    cid cidVar = new cid();
                    cidVar.u0(nftitem);
                    T.presentFragment(cidVar);
                    break;
                }
                break;
            case 20:
                rk2 rk2Var = (rk2) this.b;
                oz7[] oz7VarArr = (oz7[]) this.c;
                rk2Var.run();
                oz7VarArr[0].dismiss();
                break;
            case 21:
                jl2 jl2Var2 = (jl2) this.b;
                TextView textView2 = (TextView) this.c;
                jl2Var2.c(!jl2Var2.b(), true);
                textView2.setVisibility(jl2Var2.b() ? 0 : 8);
                break;
            case 22:
                ((jid) this.b).q0((Context) this.c);
                break;
            case 23:
                i01 i01Var3 = (i01) this.b;
                pcd pcdVar = (pcd) this.c;
                i01Var3.dismiss();
                pcdVar.run();
                break;
            case 24:
                i01 i01Var4 = (i01) this.b;
                pcd pcdVar2 = (pcd) this.c;
                i01Var4.dismiss();
                pcdVar2.run();
                break;
            default:
                f81 f81Var2 = (f81) this.b;
                int[] iArr = (int[]) this.c;
                if (!f81Var2.U && (rq2Var = lkd.d) != null) {
                    f81Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] h = rq2Var.h();
                        hj4 hj4Var = new hj4(applicationContext, ac5.c);
                        String str = (String) rq2Var.e;
                        rud rudVar = hj4Var.i;
                        gte gteVar = new gte(rudVar, str, "/tg-wear-auth/answer", h);
                        rudVar.b.d(0, gteVar);
                        u4e.a(gteVar, sye.e).addOnSuccessListener(new kl8((Object) rq2Var, (Object) f81Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new jkd(f81Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        f81Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}

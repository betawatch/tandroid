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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class npb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ npb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rn2 rn2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((wl3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                break;
            case 1:
                ((wl3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 2:
                CharSequence charSequence = (CharSequence) this.b;
                pza pzaVar = (pza) this.c;
                pl.g(charSequence);
                pzaVar.run();
                break;
            case 3:
                ly0 ly0Var = (ly0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ly0Var.dismiss();
                if (!zArr[0]) {
                    kh7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 4:
                lyb lybVar = (lyb) this.b;
                Context context = (Context) this.c;
                if (lybVar.getParentActivity() != null) {
                    ghd ghdVar = new ghd(lybVar.getParentActivity(), null);
                    ((ly0) ghdVar.a).u0 = false;
                    LinearLayout i2 = io9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(ag6.M0(2131752069, null));
                    tg4.x(textView, lvb.j5, null, 1, 20.0f);
                    i2.addView(textView, j0f.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new jyb((byte) 0));
                    ((ly0) ghdVar.a).N = i2;
                    ArrayList arrayList = new ArrayList();
                    int size = lvb.F.size();
                    while (b2 < size) {
                        kvb kvbVar = (kvb) lvb.F.get(b2);
                        TLRPC.TL_theme tL_theme = kvbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(kvbVar);
                        }
                        b2++;
                    }
                    awb awbVar = new awb(context, lybVar, arrayList, new ArrayList(), ghdVar);
                    i2.addView(awbVar, j0f.k(0.0f, 7.0f, 0.0f, 1.0f, -1, rt7.d2));
                    awbVar.G1(lybVar.fragmentView.getMeasuredWidth());
                    lybVar.showDialog((ly0) ghdVar.a);
                    break;
                }
                break;
            case 5:
                z7c z7cVar = (z7c) this.b;
                ct1 ct1Var = (ct1) this.c;
                z7cVar.d();
                bw1 bw1Var = ct1Var.a;
                k5c f0 = k5c.f0(-bw1Var.l6, 0L);
                f0.E = bw1Var;
                bw1Var.presentFragment(f0);
                break;
            case 6:
                nbc nbcVar = (nbc) this.b;
                ahc ahcVar = (ahc) this.c;
                nbcVar.b2 = false;
                nbcVar.N0();
                ahcVar.O(true);
                nbcVar.y0();
                break;
            case 7:
                ibc ibcVar = (ibc) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ibcVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(j63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                at1 at1Var = (at1) this.b;
                ((n8) this.c).d(true);
                rbc.a(at1Var.getContext(), at1Var.d);
                break;
            case 9:
                b61 b61Var = (b61) this.b;
                ly0 ly0Var2 = (ly0) this.c;
                if (b61Var.J > 0) {
                    pl.C3(3.0f, b61Var, null);
                    wx0.E.a();
                    break;
                } else {
                    ly0Var2.dismiss();
                    break;
                }
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i3 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new lt9(undoView, (byte) 21), 2);
                break;
            case 11:
                yhc yhcVar = (yhc) this.b;
                File file = (File) this.c;
                Activity X = pl.X(yhcVar.getContext());
                if (X != null) {
                    pl.u2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    yhcVar.dismiss();
                    break;
                }
                break;
            case 12:
                ijc ijcVar = (ijc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = ijcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    ijcVar.d2.remove(l);
                }
                ijcVar.T0();
                ijcVar.Q1.b(true, hashSet, new cjc(ijcVar, (byte) 5), null);
                ijcVar.b1(true, true);
                ijcVar.U0();
                break;
            case 13:
                final ijc ijcVar2 = (ijc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                ny5 I = ny5.I(ijcVar2.c, ijcVar2.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, ag6.M0(2131745273, null), new Runnable() { // from class: fjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        ijc ijcVar3 = ijcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ijcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new bw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        zg0 zg0Var = new zg0();
                                        zg0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new bw1(bundle2), zg0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ijcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            zg0 zg0Var2 = new zg0();
                                            zg0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), zg0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, ag6.M0(2131747460, null), new Runnable() { // from class: fjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        ijc ijcVar3 = ijcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ijcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new bw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        zg0 zg0Var = new zg0();
                                        zg0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new bw1(bundle2), zg0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ijcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            zg0 zg0Var2 = new zg0();
                                            zg0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), zg0Var2);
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
                esc escVar = (esc) this.b;
                Activity activity = (Activity) this.c;
                ijc ijcVar3 = escVar.N;
                if (ijcVar3 != null) {
                    ijcVar3.dismiss();
                    escVar.N = null;
                }
                ijc ijcVar4 = new ijc(activity, escVar.a, new v73());
                TLRPC.User user2 = escVar.c;
                long j = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = escVar.d;
                long[] jArr = {j, user3 != null ? user3.id : 0L};
                for (int i4 = 0; i4 < 2; i4++) {
                    ijcVar4.o2.add(Long.valueOf(jArr[i4]));
                }
                ijcVar4.a1(false, true);
                ijcVar4.p2 = new nq0((byte) 4);
                escVar.N = ijcVar4;
                ijcVar4.show();
                break;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                ii2 ii2Var = (ii2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ii2Var.c(z, true);
                break;
            case 18:
                vsc vscVar = (vsc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        esc.n((Activity) context2, vscVar.N);
                        break;
                    }
                }
                break;
            case 19:
                nxc nxcVar = (nxc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    nxcVar.dismiss();
                    f2d f2dVar = new f2d();
                    f2dVar.n0(nftitem);
                    S.presentFragment(f2dVar);
                    break;
                }
                break;
            case 20:
                xl1 xl1Var = (xl1) this.b;
                xp7[] xp7VarArr = (xp7[]) this.c;
                xl1Var.run();
                xp7VarArr[0].dismiss();
                break;
            case 21:
                ii2 ii2Var2 = (ii2) this.b;
                TextView textView2 = (TextView) this.c;
                ii2Var2.c(!ii2Var2.b(), true);
                textView2.setVisibility(ii2Var2.b() ? 0 : 8);
                break;
            case 22:
                ((n2d) this.b).i0((Context) this.c);
                break;
            case 23:
                ly0 ly0Var3 = (ly0) this.b;
                wwc wwcVar = (wwc) this.c;
                ly0Var3.dismiss();
                wwcVar.run();
                break;
            case 24:
                ly0 ly0Var4 = (ly0) this.b;
                wwc wwcVar2 = (wwc) this.c;
                ly0Var4.dismiss();
                wwcVar2.run();
                break;
            case 25:
                ly0 ly0Var5 = (ly0) this.b;
                wwc wwcVar3 = (wwc) this.c;
                ly0Var5.dismiss();
                if (wwcVar3 != null) {
                    wwcVar3.run();
                    break;
                }
                break;
            default:
                b61 b61Var2 = (b61) this.b;
                int[] iArr = (int[]) this.c;
                if (!b61Var2.R && (rn2Var = q4d.d) != null) {
                    b61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] g = rn2Var.g();
                        sd4 sd4Var = new sd4(applicationContext, z35.c);
                        String str = (String) rn2Var.e;
                        ued uedVar = sd4Var.i;
                        ode odeVar = new ode(uedVar, str, "/tg-wear-auth/answer", g);
                        uedVar.b.d(0, odeVar);
                        bpd.a(odeVar, tj5.f).addOnSuccessListener(new wa8((Object) rn2Var, (Object) b61Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new o4d(b61Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        b61Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}

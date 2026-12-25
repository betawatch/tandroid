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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class i1c implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i1c(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        pq2 pq2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((jq3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                break;
            case 1:
                ((jq3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 2:
                CharSequence charSequence = (CharSequence) this.b;
                xab xabVar = (xab) this.c;
                cn.g(charSequence);
                xabVar.run();
                break;
            case 3:
                h01 h01Var = (h01) this.b;
                boolean[] zArr = (boolean[]) this.c;
                h01Var.dismiss();
                if (!zArr[0]) {
                    cq7.g1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 4:
                hac hacVar = (hac) this.b;
                Context context = (Context) this.c;
                if (hacVar.getParentActivity() != null) {
                    wvd wvdVar = new wvd(hacVar.getParentActivity(), (z6c) null);
                    ((h01) wvdVar.b).x0 = false;
                    LinearLayout j = hd9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(uo6.M0(2131752035, null));
                    pl4.w(textView, d7c.d5, null, 1, 20.0f);
                    j.addView(textView, eff.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new v72((byte) 26));
                    ((h01) wvdVar.b).Q = j;
                    ArrayList arrayList = new ArrayList();
                    int size = d7c.F.size();
                    while (b2 < size) {
                        c7c c7cVar = (c7c) d7c.F.get(b2);
                        TLRPC.TL_theme tL_theme = c7cVar.J;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(c7cVar);
                        }
                        b2++;
                    }
                    s7c s7cVar = new s7c(context, hacVar, arrayList, new ArrayList(), wvdVar);
                    j.addView(s7cVar, eff.k(0.0f, 7.0f, 0.0f, 1.0f, -1, v28.d2));
                    s7cVar.J1(hacVar.fragmentView.getMeasuredWidth());
                    hacVar.showDialog((h01) wvdVar.b);
                    break;
                }
                break;
            case 5:
                zjc zjcVar = (zjc) this.b;
                yu1 yu1Var = (yu1) this.c;
                zjcVar.d();
                wx1 wx1Var = yu1Var.a;
                mhc m0 = mhc.m0(-wx1Var.p6, 0L);
                m0.H = wx1Var;
                wx1Var.presentFragment(m0);
                break;
            case 6:
                ync yncVar = (ync) this.b;
                jtc jtcVar = (jtc) this.c;
                yncVar.e2 = false;
                yncVar.O0();
                jtcVar.O(true);
                yncVar.z0();
                break;
            case 7:
                tnc tncVar = (tnc) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = tncVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(k93.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                vu1 vu1Var = (vu1) this.b;
                ((o8) this.c).d(true);
                coc.a(vu1Var.getContext(), vu1Var.d);
                break;
            case 9:
                d81 d81Var = (d81) this.b;
                h01 h01Var2 = (h01) this.c;
                if (d81Var.M > 0) {
                    cn.E3(3.0f, d81Var, null);
                    sz0.H.a();
                    break;
                } else {
                    h01Var2.dismiss();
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
                tLMethod_payments_getPaymentReceipt.peer = eVar.getMessagesController().q1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tLMethod_payments_getPaymentReceipt, new aja(undoView, (byte) 18), 2);
                break;
            case 11:
                kuc kucVar = (kuc) this.b;
                File file = (File) this.c;
                Activity X = cn.X(kucVar.getContext());
                if (X != null) {
                    cn.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    kucVar.dismiss();
                    break;
                }
                break;
            case 12:
                svc svcVar = (svc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = svcVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    svcVar.g2.remove(l);
                }
                svcVar.U0();
                svcVar.T1.b(true, hashSet, new mvc(svcVar, (byte) 5), null);
                svcVar.c1(true, true);
                svcVar.V0();
                break;
            case 13:
                final svc svcVar2 = (svc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                d76 I = d76.I(svcVar2.c, svcVar2.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, uo6.M0(2131745157, null), new Runnable() { // from class: pvc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        svc svcVar3 = svcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = svcVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new wx1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        wi0 wi0Var = new wi0();
                                        wi0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            T.showAsSheet(new wx1(bundle2), wi0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = svcVar3.q1;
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
                I.b(R.drawable.msg_openprofile, uo6.M0(2131747351, null), new Runnable() { // from class: pvc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        svc svcVar3 = svcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = svcVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new wx1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        wi0 wi0Var = new wi0();
                                        wi0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            T.showAsSheet(new wx1(bundle2), wi0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = svcVar3.q1;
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
                h6d h6dVar = (h6d) this.b;
                Activity activity = (Activity) this.c;
                svc svcVar3 = h6dVar.Q;
                if (svcVar3 != null) {
                    svcVar3.dismiss();
                    h6dVar.Q = null;
                }
                svc svcVar4 = new svc(activity, h6dVar.a, new za3());
                TLRPC.User user2 = h6dVar.c;
                long j2 = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = h6dVar.d;
                long[] jArr = {j2, user3 != null ? user3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    svcVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                svcVar4.b1(false, true);
                svcVar4.s2 = new ns0((byte) 4);
                h6dVar.Q = svcVar4;
                svcVar4.show();
                break;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                hl2 hl2Var = (hl2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                hl2Var.c(z, true);
                break;
            case 18:
                z6d z6dVar = (z6d) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        h6d.n((Activity) context2, z6dVar.Q);
                        break;
                    }
                }
                break;
            case 19:
                vbd vbdVar = (vbd) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    vbdVar.dismiss();
                    tgd tgdVar = new tgd();
                    tgdVar.v0(nftitem);
                    T.presentFragment(tgdVar);
                    break;
                }
                break;
            case 20:
                pk2 pk2Var = (pk2) this.b;
                az7[] az7VarArr = (az7[]) this.c;
                pk2Var.run();
                az7VarArr[0].dismiss();
                break;
            case 21:
                hl2 hl2Var2 = (hl2) this.b;
                TextView textView2 = (TextView) this.c;
                hl2Var2.c(!hl2Var2.b(), true);
                textView2.setVisibility(hl2Var2.b() ? 0 : 8);
                break;
            case 22:
                ((ahd) this.b).q0((Context) this.c);
                break;
            case 23:
                h01 h01Var3 = (h01) this.b;
                gbd gbdVar = (gbd) this.c;
                h01Var3.dismiss();
                gbdVar.run();
                break;
            case 24:
                h01 h01Var4 = (h01) this.b;
                gbd gbdVar2 = (gbd) this.c;
                h01Var4.dismiss();
                gbdVar2.run();
                break;
            default:
                d81 d81Var2 = (d81) this.b;
                int[] iArr = (int[]) this.c;
                if (!d81Var2.U && (pq2Var = cjd.d) != null) {
                    d81Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] h = pq2Var.h();
                        fj4 fj4Var = new fj4(applicationContext, xb5.c);
                        String str = (String) pq2Var.e;
                        itd itdVar = fj4Var.i;
                        xre xreVar = new xre(itdVar, str, "/tg-wear-auth/answer", h);
                        itdVar.b.d(0, xreVar);
                        q3e.a(xreVar, jxe.e).addOnSuccessListener(new jk8((Object) pq2Var, (Object) d81Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new ajd(d81Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        d81Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}

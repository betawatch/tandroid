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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class msb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ msb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        mo2 mo2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((bi3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                break;
            case 1:
                ((bi3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 2:
                CharSequence charSequence = (CharSequence) this.b;
                dra draVar = (dra) this.c;
                bm.g(charSequence);
                draVar.run();
                break;
            case 3:
                vy0 vy0Var = (vy0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                vy0Var.dismiss();
                if (!zArr[0]) {
                    oj7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 4:
                j1c j1cVar = (j1c) this.b;
                Context context = (Context) this.c;
                if (j1cVar.getParentActivity() != null) {
                    ekd ekdVar = new ekd(j1cVar.getParentActivity(), (cyb) null);
                    ((vy0) ekdVar.a).u0 = false;
                    LinearLayout i2 = ss9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(ki6.M0(2131752071, null));
                    zu2.s(textView, gyb.d5, null, 1, 20.0f);
                    i2.addView(textView, l3f.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new y52((byte) 26));
                    ((vy0) ekdVar.a).N = i2;
                    ArrayList arrayList = new ArrayList();
                    int size = gyb.F.size();
                    while (b2 < size) {
                        fyb fybVar = (fyb) gyb.F.get(b2);
                        TLRPC.TL_theme tL_theme = fybVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(fybVar);
                        }
                        b2++;
                    }
                    vyb vybVar = new vyb(context, j1cVar, arrayList, new ArrayList(), ekdVar);
                    i2.addView(vybVar, l3f.k(0.0f, 7.0f, 0.0f, 1.0f, -1, uv7.d2));
                    vybVar.H1(j1cVar.fragmentView.getMeasuredWidth());
                    j1cVar.showDialog((vy0) ekdVar.a);
                    break;
                }
                break;
            case 5:
                wac wacVar = (wac) this.b;
                kt1 kt1Var = (kt1) this.c;
                wacVar.d();
                gw1 gw1Var = kt1Var.a;
                j8c g0 = j8c.g0(-gw1Var.l6, 0L);
                g0.E = gw1Var;
                gw1Var.presentFragment(g0);
                break;
            case 6:
                lec lecVar = (lec) this.b;
                vjc vjcVar = (vjc) this.c;
                lecVar.b2 = false;
                lecVar.N0();
                vjcVar.O(true);
                lecVar.y0();
                break;
            case 7:
                gec gecVar = (gec) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = gecVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(f73.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                it1 it1Var = (it1) this.b;
                ((o8) this.c).d(true);
                pec.a(it1Var.getContext(), it1Var.d);
                break;
            case 9:
                o61 o61Var = (o61) this.b;
                vy0 vy0Var2 = (vy0) this.c;
                if (o61Var.J > 0) {
                    bm.D3(3.0f, o61Var, null);
                    gy0.E.a();
                    break;
                } else {
                    vy0Var2.dismiss();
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
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new xv9(undoView, (byte) 20), 2);
                break;
            case 11:
                tkc tkcVar = (tkc) this.b;
                File file = (File) this.c;
                Activity X = bm.X(tkcVar.getContext());
                if (X != null) {
                    bm.v2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    tkcVar.dismiss();
                    break;
                }
                break;
            case 12:
                dmc dmcVar = (dmc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = dmcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    dmcVar.d2.remove(l);
                }
                dmcVar.T0();
                dmcVar.Q1.b(true, hashSet, new xlc(dmcVar, (byte) 5), null);
                dmcVar.b1(true, true);
                dmcVar.U0();
                break;
            case 13:
                final dmc dmcVar2 = (dmc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                v06 I = v06.I(dmcVar2.c, dmcVar2.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, ki6.M0(2131745235, null), new Runnable() { // from class: amc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        dmc dmcVar3 = dmcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = dmcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new gw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        kh0 kh0Var = new kh0();
                                        kh0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new gw1(bundle2), kh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = dmcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            kh0 kh0Var2 = new kh0();
                                            kh0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), kh0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, ki6.M0(2131747428, null), new Runnable() { // from class: amc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        dmc dmcVar3 = dmcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = dmcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new gw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        kh0 kh0Var = new kh0();
                                        kh0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new gw1(bundle2), kh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = dmcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            kh0 kh0Var2 = new kh0();
                                            kh0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), kh0Var2);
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
                avc avcVar = (avc) this.b;
                Activity activity = (Activity) this.c;
                dmc dmcVar3 = avcVar.N;
                if (dmcVar3 != null) {
                    dmcVar3.dismiss();
                    avcVar.N = null;
                }
                dmc dmcVar4 = new dmc(activity, avcVar.a, new r83());
                TLRPC.User user2 = avcVar.c;
                long j = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = avcVar.d;
                long[] jArr = {j, user3 != null ? user3.id : 0L};
                for (int i4 = 0; i4 < 2; i4++) {
                    dmcVar4.o2.add(Long.valueOf(jArr[i4]));
                }
                dmcVar4.a1(false, true);
                dmcVar4.p2 = new yq0((byte) 4);
                avcVar.N = dmcVar4;
                dmcVar4.show();
                break;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                dj2 dj2Var = (dj2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                dj2Var.c(z, true);
                break;
            case 18:
                rvc rvcVar = (rvc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        avc.n((Activity) context2, rvcVar.N);
                        break;
                    }
                }
                break;
            case 19:
                k0d k0dVar = (k0d) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    k0dVar.dismiss();
                    f5d f5dVar = new f5d();
                    f5dVar.o0(nftitem);
                    S.presentFragment(f5dVar);
                    break;
                }
                break;
            case 20:
                ki2 ki2Var = (ki2) this.b;
                as7[] as7VarArr = (as7[]) this.c;
                ki2Var.run();
                as7VarArr[0].dismiss();
                break;
            case 21:
                dj2 dj2Var2 = (dj2) this.b;
                TextView textView2 = (TextView) this.c;
                dj2Var2.c(!dj2Var2.b(), true);
                textView2.setVisibility(dj2Var2.b() ? 0 : 8);
                break;
            case 22:
                ((n5d) this.b).j0((Context) this.c);
                break;
            case 23:
                vy0 vy0Var3 = (vy0) this.b;
                tzc tzcVar = (tzc) this.c;
                vy0Var3.dismiss();
                tzcVar.run();
                break;
            case 24:
                vy0 vy0Var4 = (vy0) this.b;
                tzc tzcVar2 = (tzc) this.c;
                vy0Var4.dismiss();
                tzcVar2.run();
                break;
            default:
                o61 o61Var2 = (o61) this.b;
                int[] iArr = (int[]) this.c;
                if (!o61Var2.R && (mo2Var = q7d.d) != null) {
                    o61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] j2 = mo2Var.j();
                        qe4 qe4Var = new qe4(applicationContext, e65.c);
                        String str = (String) mo2Var.e;
                        rhd rhdVar = qe4Var.i;
                        lge lgeVar = new lge(rhdVar, str, "/tg-wear-auth/answer", j2);
                        rhdVar.b.d(0, lgeVar);
                        yrd.a(lgeVar, cm5.f).addOnSuccessListener(new hd8((Object) mo2Var, (Object) o61Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new n7d(o61Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        o61Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}

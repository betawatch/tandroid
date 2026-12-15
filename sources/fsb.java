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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fsb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fsb(Object obj, Object obj2, byte b) {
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
                ara araVar = (ara) this.c;
                bm.g(charSequence);
                araVar.run();
                break;
            case 3:
                vy0 vy0Var = (vy0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                vy0Var.dismiss();
                if (!zArr[0]) {
                    lj7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 4:
                f1c f1cVar = (f1c) this.b;
                Context context = (Context) this.c;
                if (f1cVar.getParentActivity() != null) {
                    akd akdVar = new akd(f1cVar.getParentActivity(), (yxb) null);
                    ((vy0) akdVar.a).u0 = false;
                    LinearLayout i2 = ps9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(hi6.M0(2131752071, null));
                    zu2.s(textView, cyb.d5, null, 1, 20.0f);
                    i2.addView(textView, h3f.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new y52((byte) 26));
                    ((vy0) akdVar.a).N = i2;
                    ArrayList arrayList = new ArrayList();
                    int size = cyb.F.size();
                    while (b2 < size) {
                        byb bybVar = (byb) cyb.F.get(b2);
                        TLRPC.TL_theme tL_theme = bybVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(bybVar);
                        }
                        b2++;
                    }
                    ryb rybVar = new ryb(context, f1cVar, arrayList, new ArrayList(), akdVar);
                    i2.addView(rybVar, h3f.k(0.0f, 7.0f, 0.0f, 1.0f, -1, rv7.d2));
                    rybVar.H1(f1cVar.fragmentView.getMeasuredWidth());
                    f1cVar.showDialog((vy0) akdVar.a);
                    break;
                }
                break;
            case 5:
                sac sacVar = (sac) this.b;
                kt1 kt1Var = (kt1) this.c;
                sacVar.d();
                gw1 gw1Var = kt1Var.a;
                f8c g0 = f8c.g0(-gw1Var.l6, 0L);
                g0.E = gw1Var;
                gw1Var.presentFragment(g0);
                break;
            case 6:
                hec hecVar = (hec) this.b;
                rjc rjcVar = (rjc) this.c;
                hecVar.b2 = false;
                hecVar.N0();
                rjcVar.O(true);
                hecVar.y0();
                break;
            case 7:
                cec cecVar = (cec) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = cecVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(f73.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                it1 it1Var = (it1) this.b;
                ((o8) this.c).d(true);
                lec.a(it1Var.getContext(), it1Var.d);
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
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new uv9(undoView, (byte) 20), 2);
                break;
            case 11:
                pkc pkcVar = (pkc) this.b;
                File file = (File) this.c;
                Activity X = bm.X(pkcVar.getContext());
                if (X != null) {
                    bm.v2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    pkcVar.dismiss();
                    break;
                }
                break;
            case 12:
                ylc ylcVar = (ylc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = ylcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    ylcVar.d2.remove(l);
                }
                ylcVar.T0();
                ylcVar.Q1.b(true, hashSet, new slc(ylcVar, (byte) 5), null);
                ylcVar.b1(true, true);
                ylcVar.U0();
                break;
            case 13:
                final ylc ylcVar2 = (ylc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                s06 I = s06.I(ylcVar2.c, ylcVar2.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, hi6.M0(2131745235, null), new Runnable() { // from class: vlc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        ylc ylcVar3 = ylcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ylcVar3.n1;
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
                                    e eVar3 = ylcVar3.n1;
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
                I.b(R.drawable.msg_openprofile, hi6.M0(2131747428, null), new Runnable() { // from class: vlc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        ylc ylcVar3 = ylcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ylcVar3.n1;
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
                                    e eVar3 = ylcVar3.n1;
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
                wuc wucVar = (wuc) this.b;
                Activity activity = (Activity) this.c;
                ylc ylcVar3 = wucVar.N;
                if (ylcVar3 != null) {
                    ylcVar3.dismiss();
                    wucVar.N = null;
                }
                ylc ylcVar4 = new ylc(activity, wucVar.a, new r83());
                TLRPC.User user2 = wucVar.c;
                long j = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = wucVar.d;
                long[] jArr = {j, user3 != null ? user3.id : 0L};
                for (int i4 = 0; i4 < 2; i4++) {
                    ylcVar4.o2.add(Long.valueOf(jArr[i4]));
                }
                ylcVar4.a1(false, true);
                ylcVar4.p2 = new yq0((byte) 4);
                wucVar.N = ylcVar4;
                ylcVar4.show();
                break;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                dj2 dj2Var = (dj2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                dj2Var.c(z, true);
                break;
            case 18:
                nvc nvcVar = (nvc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        wuc.n((Activity) context2, nvcVar.N);
                        break;
                    }
                }
                break;
            case 19:
                g0d g0dVar = (g0d) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    g0dVar.dismiss();
                    b5d b5dVar = new b5d();
                    b5dVar.o0(nftitem);
                    S.presentFragment(b5dVar);
                    break;
                }
                break;
            case 20:
                ki2 ki2Var = (ki2) this.b;
                xr7[] xr7VarArr = (xr7[]) this.c;
                ki2Var.run();
                xr7VarArr[0].dismiss();
                break;
            case 21:
                dj2 dj2Var2 = (dj2) this.b;
                TextView textView2 = (TextView) this.c;
                dj2Var2.c(!dj2Var2.b(), true);
                textView2.setVisibility(dj2Var2.b() ? 0 : 8);
                break;
            case 22:
                ((j5d) this.b).j0((Context) this.c);
                break;
            case 23:
                vy0 vy0Var3 = (vy0) this.b;
                pzc pzcVar = (pzc) this.c;
                vy0Var3.dismiss();
                pzcVar.run();
                break;
            case 24:
                vy0 vy0Var4 = (vy0) this.b;
                pzc pzcVar2 = (pzc) this.c;
                vy0Var4.dismiss();
                pzcVar2.run();
                break;
            default:
                o61 o61Var2 = (o61) this.b;
                int[] iArr = (int[]) this.c;
                if (!o61Var2.R && (mo2Var = m7d.d) != null) {
                    o61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] j2 = mo2Var.j();
                        pe4 pe4Var = new pe4(applicationContext, b65.c);
                        String str = (String) mo2Var.e;
                        nhd nhdVar = pe4Var.i;
                        hge hgeVar = new hge(nhdVar, str, "/tg-wear-auth/answer", j2);
                        nhdVar.b.d(0, hgeVar);
                        urd.a(hgeVar, zl5.f).addOnSuccessListener(new ed8((Object) mo2Var, (Object) o61Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new j7d(o61Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        o61Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}

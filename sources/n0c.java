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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n0c implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n0c(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        pp2 pp2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((gp3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                break;
            case 1:
                ((gp3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 2:
                CharSequence charSequence = (CharSequence) this.b;
                gab gabVar = (gab) this.c;
                cm.g(charSequence);
                gabVar.run();
                break;
            case 3:
                jz0 jz0Var = (jz0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                jz0Var.dismiss();
                if (!zArr[0]) {
                    ep7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 4:
                o9c o9cVar = (o9c) this.b;
                Context context = (Context) this.c;
                if (o9cVar.getParentActivity() != null) {
                    sud sudVar = new sud(o9cVar.getParentActivity(), (f6c) null);
                    ((jz0) sudVar.b).x0 = false;
                    LinearLayout k = le9.k(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(on6.M0(2131752071, null));
                    nk4.w(textView, j6c.d5, null, 1, 20.0f);
                    k.addView(textView, zdf.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new a72((byte) 26));
                    ((jz0) sudVar.b).Q = k;
                    ArrayList arrayList = new ArrayList();
                    int size = j6c.F.size();
                    while (b2 < size) {
                        i6c i6cVar = (i6c) j6c.F.get(b2);
                        TLRPC.TL_theme tL_theme = i6cVar.J;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(i6cVar);
                        }
                        b2++;
                    }
                    z6c z6cVar = new z6c(context, o9cVar, arrayList, new ArrayList(), sudVar);
                    k.addView(z6cVar, zdf.k(0.0f, 7.0f, 0.0f, 1.0f, -1, v18.d2));
                    z6cVar.H1(o9cVar.fragmentView.getMeasuredWidth());
                    o9cVar.showDialog((jz0) sudVar.b);
                    break;
                }
                break;
            case 5:
                fjc fjcVar = (fjc) this.b;
                cu1 cu1Var = (cu1) this.c;
                fjcVar.d();
                zw1 zw1Var = cu1Var.a;
                qgc m0 = qgc.m0(-zw1Var.o6, 0L);
                m0.H = zw1Var;
                zw1Var.presentFragment(m0);
                break;
            case 6:
                bnc bncVar = (bnc) this.b;
                ksc kscVar = (ksc) this.c;
                bncVar.e2 = false;
                bncVar.N0();
                kscVar.O(true);
                bncVar.x0();
                break;
            case 7:
                wmc wmcVar = (wmc) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = wmcVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(i83.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                au1 au1Var = (au1) this.b;
                ((o8) this.c).d(true);
                fnc.a(au1Var.getContext(), au1Var.d);
                break;
            case 9:
                f71 f71Var = (f71) this.b;
                jz0 jz0Var2 = (jz0) this.c;
                if (f71Var.M > 0) {
                    cm.D3(3.0f, f71Var, null);
                    uy0.H.a();
                    break;
                } else {
                    jz0Var2.dismiss();
                    break;
                }
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.m0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new u2a(undoView, (byte) 20), 2);
                break;
            case 11:
                ltc ltcVar = (ltc) this.b;
                File file = (File) this.c;
                Activity X = cm.X(ltcVar.getContext());
                if (X != null) {
                    cm.v2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    ltcVar.dismiss();
                    break;
                }
                break;
            case 12:
                tuc tucVar = (tuc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = tucVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    tucVar.g2.remove(l);
                }
                tucVar.T0();
                tucVar.T1.b(true, hashSet, new nuc(tucVar, (byte) 5), null);
                tucVar.b1(true, true);
                tucVar.U0();
                break;
            case 13:
                final tuc tucVar2 = (tuc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                y56 I = y56.I(tucVar2.c, tucVar2.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, on6.M0(2131745199, null), new Runnable() { // from class: quc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        tuc tucVar3 = tucVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = tucVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new zw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        vh0 vh0Var = new vh0();
                                        vh0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new zw1(bundle2), vh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = tucVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            vh0 vh0Var2 = new vh0();
                                            vh0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), vh0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, on6.M0(2131747392, null), new Runnable() { // from class: quc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        tuc tucVar3 = tucVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = tucVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new zw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        vh0 vh0Var = new vh0();
                                        vh0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new zw1(bundle2), vh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = tucVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            vh0 vh0Var2 = new vh0();
                                            vh0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), vh0Var2);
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
                i5d i5dVar = (i5d) this.b;
                Activity activity = (Activity) this.c;
                tuc tucVar3 = i5dVar.Q;
                if (tucVar3 != null) {
                    tucVar3.dismiss();
                    i5dVar.Q = null;
                }
                tuc tucVar4 = new tuc(activity, i5dVar.a, new x93());
                TLRPC.User user2 = i5dVar.c;
                long j = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = i5dVar.d;
                long[] jArr = {j, user3 != null ? user3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    tucVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                tucVar4.a1(false, true);
                tucVar4.s2 = new or0((byte) 4);
                i5dVar.Q = tucVar4;
                tucVar4.show();
                break;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                gk2 gk2Var = (gk2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                gk2Var.c(z, true);
                break;
            case 18:
                a6d a6dVar = (a6d) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        i5d.n((Activity) context2, a6dVar.Q);
                        break;
                    }
                }
                break;
            case 19:
                tad tadVar = (tad) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    tadVar.dismiss();
                    nfd nfdVar = new nfd();
                    nfdVar.u0(nftitem);
                    S.presentFragment(nfdVar);
                    break;
                }
                break;
            case 20:
                nj2 nj2Var = (nj2) this.b;
                dy7[] dy7VarArr = (dy7[]) this.c;
                nj2Var.run();
                dy7VarArr[0].dismiss();
                break;
            case 21:
                gk2 gk2Var2 = (gk2) this.b;
                TextView textView2 = (TextView) this.c;
                gk2Var2.c(!gk2Var2.b(), true);
                textView2.setVisibility(gk2Var2.b() ? 0 : 8);
                break;
            case 22:
                ((vfd) this.b).p0((Context) this.c);
                break;
            case 23:
                jz0 jz0Var3 = (jz0) this.b;
                dad dadVar = (dad) this.c;
                jz0Var3.dismiss();
                dadVar.run();
                break;
            case 24:
                jz0 jz0Var4 = (jz0) this.b;
                dad dadVar2 = (dad) this.c;
                jz0Var4.dismiss();
                dadVar2.run();
                break;
            default:
                f71 f71Var2 = (f71) this.b;
                int[] iArr = (int[]) this.c;
                if (!f71Var2.U && (pp2Var = xhd.d) != null) {
                    f71Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] j2 = pp2Var.j();
                        di4 di4Var = new di4(applicationContext, sa5.c);
                        String str = (String) pp2Var.e;
                        esd esdVar = di4Var.i;
                        rqe rqeVar = new rqe(esdVar, str, "/tg-wear-auth/answer", j2);
                        esdVar.b.d(0, rqeVar);
                        g2e.a(rqeVar, ewe.e).addOnSuccessListener(new xj8((Object) pp2Var, (Object) f71Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new vhd(f71Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        f71Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}

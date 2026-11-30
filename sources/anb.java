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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class anb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ anb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        km2 km2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                CharSequence charSequence = (CharSequence) this.b;
                u0b u0bVar = (u0b) this.c;
                hl.g(charSequence);
                u0bVar.run();
                break;
            case 1:
                nx0 nx0Var = (nx0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                nx0Var.dismiss();
                if (!zArr[0]) {
                    ef7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 2:
                vub vubVar = (vub) this.b;
                Context context = (Context) this.c;
                if (vubVar.getParentActivity() != null) {
                    pdd pddVar = new pdd(vubVar.getParentActivity(), (trb) null);
                    ((nx0) pddVar.b).w0 = false;
                    LinearLayout i2 = jl9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(xd6.M0(2131752069, null));
                    se4.x(textView, xrb.j5, null, 1, 20.0f);
                    i2.addView(textView, rwe.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new tub((byte) 0));
                    ((nx0) pddVar.b).O = i2;
                    ArrayList arrayList = new ArrayList();
                    int size = xrb.F.size();
                    while (b2 < size) {
                        wrb wrbVar = (wrb) xrb.F.get(b2);
                        TLRPC.TL_theme tL_theme = wrbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(wrbVar);
                        }
                        b2++;
                    }
                    msb msbVar = new msb(context, vubVar, arrayList, new ArrayList(), pddVar);
                    i2.addView(msbVar, rwe.k(0.0f, 7.0f, 0.0f, 1.0f, -1, lq7.d2));
                    msbVar.D1(vubVar.fragmentView.getMeasuredWidth());
                    vubVar.showDialog((nx0) pddVar.b);
                    break;
                }
                break;
            case 3:
                l4c l4cVar = (l4c) this.b;
                es1 es1Var = (es1) this.c;
                l4cVar.d();
                cv1 cv1Var = es1Var.a;
                u1c e0 = u1c.e0(-cv1Var.l6, 0L);
                e0.E = cv1Var;
                cv1Var.presentFragment(e0);
                break;
            case 4:
                z7c z7cVar = (z7c) this.b;
                jdc jdcVar = (jdc) this.c;
                z7cVar.f2 = false;
                z7cVar.T0();
                jdcVar.O(true);
                z7cVar.E0();
                break;
            case 5:
                u7c u7cVar = (u7c) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = u7cVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(v43.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 6:
                cs1 cs1Var = (cs1) this.b;
                ((m8) this.c).d(true);
                d8c.a(cs1Var.getContext(), cs1Var.d);
                break;
            case 7:
                d51 d51Var = (d51) this.b;
                nx0 nx0Var2 = (nx0) this.c;
                if (d51Var.J > 0) {
                    hl.B3(3.0f, d51Var, null);
                    yw0.E.a();
                    break;
                } else {
                    nx0Var2.dismiss();
                    break;
                }
            case 8:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i3 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new pt9(undoView, (byte) 19), 2);
                break;
            case 9:
                hec hecVar = (hec) this.b;
                File file = (File) this.c;
                Activity X = hl.X(hecVar.getContext());
                if (X != null) {
                    hl.t2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    hecVar.dismiss();
                    break;
                }
                break;
            case 10:
                qfc qfcVar = (qfc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = qfcVar.b2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    qfcVar.h2.remove(l);
                }
                qfcVar.Z0();
                qfcVar.U1.b(true, hashSet, new kfc(qfcVar, (byte) 5), null);
                qfcVar.h1(true, true);
                qfcVar.a1();
                break;
            case 11:
                final qfc qfcVar2 = (qfc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                jw5 I = jw5.I(qfcVar2.c, qfcVar2.J0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, xd6.M0(2131745321, null), new Runnable() { // from class: nfc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        qfc qfcVar3 = qfcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = qfcVar3.r1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new cv1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        bg0 bg0Var = new bg0();
                                        bg0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new cv1(bundle2), bg0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = qfcVar3.r1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            bg0 bg0Var2 = new bg0();
                                            bg0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), bg0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, xd6.M0(2131747505, null), new Runnable() { // from class: nfc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        qfc qfcVar3 = qfcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = qfcVar3.r1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new cv1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        bg0 bg0Var = new bg0();
                                        bg0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new cv1(bundle2), bg0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = qfcVar3.r1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            bg0 bg0Var2 = new bg0();
                                            bg0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), bg0Var2);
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
            case 12:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                break;
            case 13:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                break;
            case 14:
                noc nocVar = (noc) this.b;
                Activity activity = (Activity) this.c;
                qfc qfcVar3 = nocVar.N;
                if (qfcVar3 != null) {
                    qfcVar3.dismiss();
                    nocVar.N = null;
                }
                qfc qfcVar4 = new qfc(activity, nocVar.a, new i63());
                TLRPC.User user2 = nocVar.c;
                long j = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = nocVar.d;
                long[] jArr = {j, user3 != null ? user3.id : 0L};
                for (int i4 = 0; i4 < 2; i4++) {
                    qfcVar4.s2.add(Long.valueOf(jArr[i4]));
                }
                qfcVar4.g1(false, true);
                qfcVar4.t2 = new pp0((byte) 4);
                nocVar.N = qfcVar4;
                qfcVar4.show();
                break;
            case 15:
                boolean[] zArr2 = (boolean[]) this.b;
                ch2 ch2Var = (ch2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ch2Var.c(z, true);
                break;
            case 16:
                fpc fpcVar = (fpc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        noc.n((Activity) context2, fpcVar.N);
                        break;
                    }
                }
                break;
            case 17:
                xtc xtcVar = (xtc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    xtcVar.dismiss();
                    syc sycVar = new syc();
                    sycVar.m0(nftitem);
                    S.presentFragment(sycVar);
                    break;
                }
                break;
            case 18:
                yk1 yk1Var = (yk1) this.b;
                wn7[] wn7VarArr = (wn7[]) this.c;
                yk1Var.run();
                wn7VarArr[0].dismiss();
                break;
            case 19:
                ch2 ch2Var2 = (ch2) this.b;
                TextView textView2 = (TextView) this.c;
                ch2Var2.c(!ch2Var2.b(), true);
                textView2.setVisibility(ch2Var2.b() ? 0 : 8);
                break;
            case 20:
                ((azc) this.b).h0((Context) this.c);
                break;
            case 21:
                nx0 nx0Var3 = (nx0) this.b;
                gtc gtcVar = (gtc) this.c;
                nx0Var3.dismiss();
                gtcVar.run();
                break;
            case 22:
                nx0 nx0Var4 = (nx0) this.b;
                gtc gtcVar2 = (gtc) this.c;
                nx0Var4.dismiss();
                gtcVar2.run();
                break;
            case 23:
                nx0 nx0Var5 = (nx0) this.b;
                gtc gtcVar3 = (gtc) this.c;
                nx0Var5.dismiss();
                if (gtcVar3 != null) {
                    gtcVar3.run();
                    break;
                }
                break;
            default:
                d51 d51Var2 = (d51) this.b;
                int[] iArr = (int[]) this.c;
                if (!d51Var2.R && (km2Var = y0d.d) != null) {
                    d51Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] e = km2Var.e();
                        sb4 sb4Var = new sb4(applicationContext, x15.c);
                        String str = (String) km2Var.e;
                        dbd dbdVar = sb4Var.i;
                        x9e x9eVar = new x9e(dbdVar, str, "/tg-wear-auth/answer", e);
                        dbdVar.b.d(0, x9eVar);
                        ild.a(x9eVar, sh5.f).addOnSuccessListener(new u78((Object) km2Var, (Object) d51Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new w0d(d51Var2, (byte) 0));
                        break;
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                        d51Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}

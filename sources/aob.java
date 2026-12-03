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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class aob implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ aob(Object obj, Object obj2, byte b) {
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
                ((wl3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 1:
                CharSequence charSequence = (CharSequence) this.b;
                p2b p2bVar = (p2b) this.c;
                ol.g(charSequence);
                p2bVar.run();
                break;
            case 2:
                ky0 ky0Var = (ky0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ky0Var.dismiss();
                if (!zArr[0]) {
                    zg7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 3:
                vwb vwbVar = (vwb) this.b;
                Context context = (Context) this.c;
                if (vwbVar.getParentActivity() != null) {
                    sfd sfdVar = new sfd(vwbVar.getParentActivity(), null);
                    ((ky0) sfdVar.a).u0 = false;
                    LinearLayout j = dn9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(pf6.M0(2131752069, null));
                    jg4.w(textView, xtb.j5, null, 1, 20.0f);
                    j.addView(textView, tye.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new twb((byte) 0));
                    ((ky0) sfdVar.a).N = j;
                    ArrayList arrayList = new ArrayList();
                    int size = xtb.F.size();
                    while (b2 < size) {
                        wtb wtbVar = (wtb) xtb.F.get(b2);
                        TLRPC.TL_theme tL_theme = wtbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(wtbVar);
                        }
                        b2++;
                    }
                    mub mubVar = new mub(context, vwbVar, arrayList, new ArrayList(), sfdVar);
                    j.addView(mubVar, tye.k(0.0f, 7.0f, 0.0f, 1.0f, -1, es7.d2));
                    mubVar.H1(vwbVar.fragmentView.getMeasuredWidth());
                    vwbVar.showDialog((ky0) sfdVar.a);
                    break;
                }
                break;
            case 4:
                l6c l6cVar = (l6c) this.b;
                ct1 ct1Var = (ct1) this.c;
                l6cVar.d();
                bw1 bw1Var = ct1Var.a;
                w3c f0 = w3c.f0(-bw1Var.l6, 0L);
                f0.E = bw1Var;
                bw1Var.presentFragment(f0);
                break;
            case 5:
                z9c z9cVar = (z9c) this.b;
                lfc lfcVar = (lfc) this.c;
                z9cVar.b2 = false;
                z9cVar.N0();
                lfcVar.O(true);
                z9cVar.y0();
                break;
            case 6:
                u9c u9cVar = (u9c) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = u9cVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(j63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 7:
                at1 at1Var = (at1) this.b;
                ((m8) this.c).d(true);
                eac.a(at1Var.getContext(), at1Var.d);
                break;
            case 8:
                a61 a61Var = (a61) this.b;
                ky0 ky0Var2 = (ky0) this.c;
                if (a61Var.J > 0) {
                    ol.B3(3.0f, a61Var, null);
                    vx0.E.a();
                    break;
                } else {
                    ky0Var2.dismiss();
                    break;
                }
            case 9:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new iv9(undoView, (byte) 19), 2);
                break;
            case 10:
                jgc jgcVar = (jgc) this.b;
                File file = (File) this.c;
                Activity X = ol.X(jgcVar.getContext());
                if (X != null) {
                    ol.t2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    jgcVar.dismiss();
                    break;
                }
                break;
            case 11:
                thc thcVar = (thc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = thcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    thcVar.d2.remove(l);
                }
                thcVar.T0();
                thcVar.Q1.b(true, hashSet, new nhc(thcVar, (byte) 5), null);
                thcVar.b1(true, true);
                thcVar.U0();
                break;
            case 12:
                final thc thcVar2 = (thc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                cy5 I = cy5.I(thcVar2.c, thcVar2.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, pf6.M0(2131745316, null), new Runnable() { // from class: qhc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        thc thcVar3 = thcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = thcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new bw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        yg0 yg0Var = new yg0();
                                        yg0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new bw1(bundle2), yg0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = thcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            yg0 yg0Var2 = new yg0();
                                            yg0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), yg0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, pf6.M0(2131747500, null), new Runnable() { // from class: qhc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        thc thcVar3 = thcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = thcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new bw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        yg0 yg0Var = new yg0();
                                        yg0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new bw1(bundle2), yg0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = thcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            yg0 yg0Var2 = new yg0();
                                            yg0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), yg0Var2);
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
            case 13:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                break;
            case 14:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                break;
            case 15:
                qqc qqcVar = (qqc) this.b;
                Activity activity = (Activity) this.c;
                thc thcVar3 = qqcVar.N;
                if (thcVar3 != null) {
                    thcVar3.dismiss();
                    qqcVar.N = null;
                }
                thc thcVar4 = new thc(activity, qqcVar.a, new v73());
                TLRPC.User user2 = qqcVar.c;
                long j2 = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = qqcVar.d;
                long[] jArr = {j2, user3 != null ? user3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    thcVar4.o2.add(Long.valueOf(jArr[i3]));
                }
                thcVar4.a1(false, true);
                thcVar4.p2 = new mq0((byte) 4);
                qqcVar.N = thcVar4;
                thcVar4.show();
                break;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                ii2 ii2Var = (ii2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ii2Var.c(z, true);
                break;
            case 17:
                hrc hrcVar = (hrc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        qqc.n((Activity) context2, hrcVar.N);
                        break;
                    }
                }
                break;
            case 18:
                wvc wvcVar = (wvc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    wvcVar.dismiss();
                    s0d s0dVar = new s0d();
                    s0dVar.n0(nftitem);
                    S.presentFragment(s0dVar);
                    break;
                }
                break;
            case 19:
                xl1 xl1Var = (xl1) this.b;
                mp7[] mp7VarArr = (mp7[]) this.c;
                xl1Var.run();
                mp7VarArr[0].dismiss();
                break;
            case 20:
                ii2 ii2Var2 = (ii2) this.b;
                TextView textView2 = (TextView) this.c;
                ii2Var2.c(!ii2Var2.b(), true);
                textView2.setVisibility(ii2Var2.b() ? 0 : 8);
                break;
            case 21:
                ((z0d) this.b).i0((Context) this.c);
                break;
            case 22:
                ky0 ky0Var3 = (ky0) this.b;
                gvc gvcVar = (gvc) this.c;
                ky0Var3.dismiss();
                gvcVar.run();
                break;
            case 23:
                ky0 ky0Var4 = (ky0) this.b;
                gvc gvcVar2 = (gvc) this.c;
                ky0Var4.dismiss();
                gvcVar2.run();
                break;
            case 24:
                ky0 ky0Var5 = (ky0) this.b;
                gvc gvcVar3 = (gvc) this.c;
                ky0Var5.dismiss();
                if (gvcVar3 != null) {
                    gvcVar3.run();
                    break;
                }
                break;
            default:
                a61 a61Var2 = (a61) this.b;
                int[] iArr = (int[]) this.c;
                if (!a61Var2.R && (rn2Var = b3d.d) != null) {
                    a61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] k = rn2Var.k();
                        jd4 jd4Var = new jd4(applicationContext, q35.c);
                        String str = (String) rn2Var.e;
                        gdd gddVar = jd4Var.i;
                        zbe zbeVar = new zbe(gddVar, str, "/tg-wear-auth/answer", k);
                        gddVar.b.d(0, zbeVar);
                        mnd.a(zbeVar, kj5.f).addOnSuccessListener(new o98((Object) rn2Var, (Object) a61Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new z2d(a61Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        a61Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}

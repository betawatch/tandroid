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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hnb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hnb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        dn2 dn2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((dl3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 1:
                CharSequence charSequence = (CharSequence) this.b;
                w1b w1bVar = (w1b) this.c;
                gl.g(charSequence);
                w1bVar.run();
                break;
            case 2:
                yx0 yx0Var = (yx0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                yx0Var.dismiss();
                if (!zArr[0]) {
                    fg7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 3:
                cwb cwbVar = (cwb) this.b;
                Context context = (Context) this.c;
                if (cwbVar.getParentActivity() != null) {
                    sed sedVar = new sed(cwbVar.getParentActivity(), null);
                    ((yx0) sedVar.a).u0 = false;
                    LinearLayout i2 = nm9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(ue6.M0(2131752069, null));
                    nf4.x(textView, etb.j5, null, 1, 20.0f);
                    i2.addView(textView, vxe.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new awb((byte) 0));
                    ((yx0) sedVar.a).N = i2;
                    ArrayList arrayList = new ArrayList();
                    int size = etb.F.size();
                    while (b2 < size) {
                        dtb dtbVar = (dtb) etb.F.get(b2);
                        TLRPC.TL_theme tL_theme = dtbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(dtbVar);
                        }
                        b2++;
                    }
                    ttb ttbVar = new ttb(context, cwbVar, arrayList, new ArrayList(), sedVar);
                    i2.addView(ttbVar, vxe.k(0.0f, 7.0f, 0.0f, 1.0f, -1, or7.d2));
                    ttbVar.G1(cwbVar.fragmentView.getMeasuredWidth());
                    cwbVar.showDialog((yx0) sedVar.a);
                    break;
                }
                break;
            case 4:
                s5c s5cVar = (s5c) this.b;
                ps1 ps1Var = (ps1) this.c;
                s5cVar.d();
                ov1 ov1Var = ps1Var.a;
                d3c f0 = d3c.f0(-ov1Var.l6, 0L);
                f0.E = ov1Var;
                ov1Var.presentFragment(f0);
                break;
            case 5:
                g9c g9cVar = (g9c) this.b;
                qec qecVar = (qec) this.c;
                g9cVar.b2 = false;
                g9cVar.N0();
                qecVar.O(true);
                g9cVar.y0();
                break;
            case 6:
                b9c b9cVar = (b9c) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = b9cVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(q53.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 7:
                ns1 ns1Var = (ns1) this.b;
                ((m8) this.c).d(true);
                l9c.a(ns1Var.getContext(), ns1Var.d);
                break;
            case 8:
                o51 o51Var = (o51) this.b;
                yx0 yx0Var2 = (yx0) this.c;
                if (o51Var.J > 0) {
                    gl.B3(3.0f, o51Var, null);
                    jx0.E.a();
                    break;
                } else {
                    yx0Var2.dismiss();
                    break;
                }
            case 9:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i3 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new su9(undoView, (byte) 19), 2);
                break;
            case 10:
                ofc ofcVar = (ofc) this.b;
                File file = (File) this.c;
                Activity X = gl.X(ofcVar.getContext());
                if (X != null) {
                    gl.t2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    ofcVar.dismiss();
                    break;
                }
                break;
            case 11:
                ygc ygcVar = (ygc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = ygcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    ygcVar.d2.remove(l);
                }
                ygcVar.T0();
                ygcVar.Q1.b(true, hashSet, new sgc(ygcVar, (byte) 5), null);
                ygcVar.b1(true, true);
                ygcVar.U0();
                break;
            case 12:
                final ygc ygcVar2 = (ygc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                hx5 I = hx5.I(ygcVar2.c, ygcVar2.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, ue6.M0(2131745316, null), new Runnable() { // from class: vgc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        ygc ygcVar3 = ygcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ygcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new ov1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        lg0 lg0Var = new lg0();
                                        lg0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new ov1(bundle2), lg0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ygcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            lg0 lg0Var2 = new lg0();
                                            lg0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), lg0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, ue6.M0(2131747500, null), new Runnable() { // from class: vgc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        ygc ygcVar3 = ygcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ygcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new ov1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        lg0 lg0Var = new lg0();
                                        lg0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new ov1(bundle2), lg0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ygcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            lg0 lg0Var2 = new lg0();
                                            lg0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), lg0Var2);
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
                vpc vpcVar = (vpc) this.b;
                Activity activity = (Activity) this.c;
                ygc ygcVar3 = vpcVar.N;
                if (ygcVar3 != null) {
                    ygcVar3.dismiss();
                    vpcVar.N = null;
                }
                ygc ygcVar4 = new ygc(activity, vpcVar.a, new c73());
                TLRPC.User user2 = vpcVar.c;
                long j = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = vpcVar.d;
                long[] jArr = {j, user3 != null ? user3.id : 0L};
                for (int i4 = 0; i4 < 2; i4++) {
                    ygcVar4.o2.add(Long.valueOf(jArr[i4]));
                }
                ygcVar4.a1(false, true);
                ygcVar4.p2 = new aq0((byte) 4);
                vpcVar.N = ygcVar4;
                ygcVar4.show();
                break;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                vh2 vh2Var = (vh2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                vh2Var.c(z, true);
                break;
            case 17:
                mqc mqcVar = (mqc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        vpc.n((Activity) context2, mqcVar.N);
                        break;
                    }
                }
                break;
            case 18:
                bvc bvcVar = (bvc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    bvcVar.dismiss();
                    xzc xzcVar = new xzc();
                    xzcVar.n0(nftitem);
                    S.presentFragment(xzcVar);
                    break;
                }
                break;
            case 19:
                kl1 kl1Var = (kl1) this.b;
                wo7[] wo7VarArr = (wo7[]) this.c;
                kl1Var.run();
                wo7VarArr[0].dismiss();
                break;
            case 20:
                vh2 vh2Var2 = (vh2) this.b;
                TextView textView2 = (TextView) this.c;
                vh2Var2.c(!vh2Var2.b(), true);
                textView2.setVisibility(vh2Var2.b() ? 0 : 8);
                break;
            case 21:
                ((e0d) this.b).i0((Context) this.c);
                break;
            case 22:
                yx0 yx0Var3 = (yx0) this.b;
                luc lucVar = (luc) this.c;
                yx0Var3.dismiss();
                lucVar.run();
                break;
            case 23:
                yx0 yx0Var4 = (yx0) this.b;
                luc lucVar2 = (luc) this.c;
                yx0Var4.dismiss();
                lucVar2.run();
                break;
            case 24:
                yx0 yx0Var5 = (yx0) this.b;
                luc lucVar3 = (luc) this.c;
                yx0Var5.dismiss();
                if (lucVar3 != null) {
                    lucVar3.run();
                    break;
                }
                break;
            default:
                o51 o51Var2 = (o51) this.b;
                int[] iArr = (int[]) this.c;
                if (!o51Var2.R && (dn2Var = c2d.d) != null) {
                    o51Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] g = dn2Var.g();
                        nc4 nc4Var = new nc4(applicationContext, v25.c);
                        String str = (String) dn2Var.e;
                        hcd hcdVar = nc4Var.i;
                        abe abeVar = new abe(hcdVar, str, "/tg-wear-auth/answer", g);
                        hcdVar.b.d(0, abeVar);
                        mmd.a(abeVar, pi5.f).addOnSuccessListener(new y88((Object) dn2Var, (Object) o51Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new a2d(o51Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        o51Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}

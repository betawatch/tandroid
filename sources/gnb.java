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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gnb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gnb(Object obj, Object obj2, byte b) {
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
                y1b y1bVar = (y1b) this.c;
                gl.g(charSequence);
                y1bVar.run();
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
                awb awbVar = (awb) this.b;
                Context context = (Context) this.c;
                if (awbVar.getParentActivity() != null) {
                    red redVar = new red(awbVar.getParentActivity(), null);
                    ((yx0) redVar.a).u0 = false;
                    LinearLayout i2 = mm9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(ve6.M0(2131752069, null));
                    of4.x(textView, ctb.j5, null, 1, 20.0f);
                    i2.addView(textView, uxe.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new yvb((byte) 0));
                    ((yx0) redVar.a).N = i2;
                    ArrayList arrayList = new ArrayList();
                    int size = ctb.F.size();
                    while (b2 < size) {
                        btb btbVar = (btb) ctb.F.get(b2);
                        TLRPC.TL_theme tL_theme = btbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(btbVar);
                        }
                        b2++;
                    }
                    rtb rtbVar = new rtb(context, awbVar, arrayList, new ArrayList(), redVar);
                    i2.addView(rtbVar, uxe.k(0.0f, 7.0f, 0.0f, 1.0f, -1, nr7.d2));
                    rtbVar.G1(awbVar.fragmentView.getMeasuredWidth());
                    awbVar.showDialog((yx0) redVar.a);
                    break;
                }
                break;
            case 4:
                q5c q5cVar = (q5c) this.b;
                ps1 ps1Var = (ps1) this.c;
                q5cVar.d();
                ov1 ov1Var = ps1Var.a;
                b3c e0 = b3c.e0(-ov1Var.l6, 0L);
                e0.E = ov1Var;
                ov1Var.presentFragment(e0);
                break;
            case 5:
                e9c e9cVar = (e9c) this.b;
                oec oecVar = (oec) this.c;
                e9cVar.b2 = false;
                e9cVar.N0();
                oecVar.O(true);
                e9cVar.y0();
                break;
            case 6:
                z8c z8cVar = (z8c) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = z8cVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(q53.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 7:
                ns1 ns1Var = (ns1) this.b;
                ((m8) this.c).d(true);
                i9c.a(ns1Var.getContext(), ns1Var.d);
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
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new ru9(undoView, (byte) 19), 2);
                break;
            case 10:
                mfc mfcVar = (mfc) this.b;
                File file = (File) this.c;
                Activity X = gl.X(mfcVar.getContext());
                if (X != null) {
                    gl.t2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    mfcVar.dismiss();
                    break;
                }
                break;
            case 11:
                vgc vgcVar = (vgc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = vgcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    vgcVar.d2.remove(l);
                }
                vgcVar.T0();
                vgcVar.Q1.b(true, hashSet, new pgc(vgcVar, (byte) 5), null);
                vgcVar.b1(true, true);
                vgcVar.U0();
                break;
            case 12:
                final vgc vgcVar2 = (vgc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                ix5 I = ix5.I(vgcVar2.c, vgcVar2.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, ve6.M0(2131745321, null), new Runnable() { // from class: sgc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        vgc vgcVar3 = vgcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = vgcVar3.n1;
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
                                    e eVar3 = vgcVar3.n1;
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
                I.b(R.drawable.msg_openprofile, ve6.M0(2131747505, null), new Runnable() { // from class: sgc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        vgc vgcVar3 = vgcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = vgcVar3.n1;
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
                                    e eVar3 = vgcVar3.n1;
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
                spc spcVar = (spc) this.b;
                Activity activity = (Activity) this.c;
                vgc vgcVar3 = spcVar.N;
                if (vgcVar3 != null) {
                    vgcVar3.dismiss();
                    spcVar.N = null;
                }
                vgc vgcVar4 = new vgc(activity, spcVar.a, new c73());
                TLRPC.User user2 = spcVar.c;
                long j = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = spcVar.d;
                long[] jArr = {j, user3 != null ? user3.id : 0L};
                for (int i4 = 0; i4 < 2; i4++) {
                    vgcVar4.o2.add(Long.valueOf(jArr[i4]));
                }
                vgcVar4.a1(false, true);
                vgcVar4.p2 = new aq0((byte) 4);
                spcVar.N = vgcVar4;
                vgcVar4.show();
                break;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                vh2 vh2Var = (vh2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                vh2Var.c(z, true);
                break;
            case 17:
                jqc jqcVar = (jqc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        spc.n((Activity) context2, jqcVar.N);
                        break;
                    }
                }
                break;
            case 18:
                avc avcVar = (avc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    avcVar.dismiss();
                    vzc vzcVar = new vzc();
                    vzcVar.m0(nftitem);
                    S.presentFragment(vzcVar);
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
                ((d0d) this.b).h0((Context) this.c);
                break;
            case 22:
                yx0 yx0Var3 = (yx0) this.b;
                juc jucVar = (juc) this.c;
                yx0Var3.dismiss();
                jucVar.run();
                break;
            case 23:
                yx0 yx0Var4 = (yx0) this.b;
                juc jucVar2 = (juc) this.c;
                yx0Var4.dismiss();
                jucVar2.run();
                break;
            case 24:
                yx0 yx0Var5 = (yx0) this.b;
                juc jucVar3 = (juc) this.c;
                yx0Var5.dismiss();
                if (jucVar3 != null) {
                    jucVar3.run();
                    break;
                }
                break;
            default:
                o51 o51Var2 = (o51) this.b;
                int[] iArr = (int[]) this.c;
                if (!o51Var2.R && (dn2Var = b2d.d) != null) {
                    o51Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] g = dn2Var.g();
                        oc4 oc4Var = new oc4(applicationContext, w25.c);
                        String str = (String) dn2Var.e;
                        gcd gcdVar = oc4Var.i;
                        zae zaeVar = new zae(gcdVar, str, "/tg-wear-auth/answer", g);
                        gcdVar.b.d(0, zaeVar);
                        lmd.a(zaeVar, qi5.f).addOnSuccessListener(new x88((Object) dn2Var, (Object) o51Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new z1d(o51Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        ae4.g(e, true);
                        o51Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}

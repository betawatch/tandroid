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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class tib implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tib(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ao2 ao2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                bkb bkbVar = (bkb) this.b;
                new lhb((Activity) this.c, bkbVar.c, true, bkbVar.y0, new kib(bkbVar, (byte) 21), bkbVar.a).show();
                break;
            case 1:
                ((fm3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                break;
            case 2:
                ((fm3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 3:
                CharSequence charSequence = (CharSequence) this.b;
                zpa zpaVar = (zpa) this.c;
                am.g(charSequence);
                zpaVar.run();
                break;
            case 4:
                vy0 vy0Var = (vy0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                vy0Var.dismiss();
                if (!zArr[0]) {
                    li7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 5:
                hzb hzbVar = (hzb) this.b;
                Context context = (Context) this.c;
                if (hzbVar.getParentActivity() != null) {
                    xhd xhdVar = new xhd(hzbVar.getParentActivity(), null);
                    ((vy0) xhdVar.a).u0 = false;
                    LinearLayout j = gp9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(jh6.M0(2131752071, null));
                    ah4.w(textView, jwb.j5, null, 1, 20.0f);
                    j.addView(textView, b1f.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new y52((byte) 26));
                    ((vy0) xhdVar.a).N = j;
                    ArrayList arrayList = new ArrayList();
                    int size = jwb.F.size();
                    while (b2 < size) {
                        iwb iwbVar = (iwb) jwb.F.get(b2);
                        TLRPC.TL_theme tL_theme = iwbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(iwbVar);
                        }
                        b2++;
                    }
                    ywb ywbVar = new ywb(context, hzbVar, arrayList, new ArrayList(), xhdVar);
                    j.addView(ywbVar, b1f.k(0.0f, 7.0f, 0.0f, 1.0f, -1, ru7.d2));
                    ywbVar.H1(hzbVar.fragmentView.getMeasuredWidth());
                    hzbVar.showDialog((vy0) xhdVar.a);
                    break;
                }
                break;
            case 6:
                s8c s8cVar = (s8c) this.b;
                kt1 kt1Var = (kt1) this.c;
                s8cVar.d();
                hw1 hw1Var = kt1Var.a;
                f6c g0 = f6c.g0(-hw1Var.l6, 0L);
                g0.E = hw1Var;
                hw1Var.presentFragment(g0);
                break;
            case 7:
                hcc hccVar = (hcc) this.b;
                rhc rhcVar = (rhc) this.c;
                hccVar.b2 = false;
                hccVar.N0();
                rhcVar.O(true);
                hccVar.y0();
                break;
            case 8:
                ccc cccVar = (ccc) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = cccVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(r63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 9:
                it1 it1Var = (it1) this.b;
                ((o8) this.c).d(true);
                lcc.a(it1Var.getContext(), it1Var.d);
                break;
            case 10:
                l61 l61Var = (l61) this.b;
                vy0 vy0Var2 = (vy0) this.c;
                if (l61Var.J > 0) {
                    am.D3(3.0f, l61Var, null);
                    gy0.E.a();
                    break;
                } else {
                    vy0Var2.dismiss();
                    break;
                }
            case 11:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new lu9(undoView, (byte) 20), 2);
                break;
            case 12:
                pic picVar = (pic) this.b;
                File file = (File) this.c;
                Activity X = am.X(picVar.getContext());
                if (X != null) {
                    am.v2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    picVar.dismiss();
                    break;
                }
                break;
            case 13:
                yjc yjcVar = (yjc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = yjcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    yjcVar.d2.remove(l);
                }
                yjcVar.T0();
                yjcVar.Q1.b(true, hashSet, new sjc(yjcVar, (byte) 5), null);
                yjcVar.b1(true, true);
                yjcVar.U0();
                break;
            case 14:
                final yjc yjcVar2 = (yjc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                uz5 I = uz5.I(yjcVar2.c, yjcVar2.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, jh6.M0(2131745251, null), new Runnable() { // from class: vjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        yjc yjcVar3 = yjcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = yjcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new hw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        kh0 kh0Var = new kh0();
                                        kh0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new hw1(bundle2), kh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = yjcVar3.n1;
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
                I.b(R.drawable.msg_openprofile, jh6.M0(2131747444, null), new Runnable() { // from class: vjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        yjc yjcVar3 = yjcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = yjcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new hw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        kh0 kh0Var = new kh0();
                                        kh0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new hw1(bundle2), kh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = yjcVar3.n1;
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
            case 15:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                break;
            case 16:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                break;
            case 17:
                vsc vscVar = (vsc) this.b;
                Activity activity = (Activity) this.c;
                yjc yjcVar3 = vscVar.N;
                if (yjcVar3 != null) {
                    yjcVar3.dismiss();
                    vscVar.N = null;
                }
                yjc yjcVar4 = new yjc(activity, vscVar.a, new d83());
                TLRPC.User user2 = vscVar.c;
                long j2 = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = vscVar.d;
                long[] jArr = {j2, user3 != null ? user3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    yjcVar4.o2.add(Long.valueOf(jArr[i3]));
                }
                yjcVar4.a1(false, true);
                yjcVar4.p2 = new yq0((byte) 4);
                vscVar.N = yjcVar4;
                yjcVar4.show();
                break;
            case 18:
                boolean[] zArr2 = (boolean[]) this.b;
                ri2 ri2Var = (ri2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ri2Var.c(z, true);
                break;
            case 19:
                mtc mtcVar = (mtc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        vsc.n((Activity) context2, mtcVar.N);
                        break;
                    }
                }
                break;
            case 20:
                eyc eycVar = (eyc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    eycVar.dismiss();
                    x2d x2dVar = new x2d();
                    x2dVar.o0(nftitem);
                    S.presentFragment(x2dVar);
                    break;
                }
                break;
            case 21:
                fm1 fm1Var = (fm1) this.b;
                yq7[] yq7VarArr = (yq7[]) this.c;
                fm1Var.run();
                yq7VarArr[0].dismiss();
                break;
            case 22:
                ri2 ri2Var2 = (ri2) this.b;
                TextView textView2 = (TextView) this.c;
                ri2Var2.c(!ri2Var2.b(), true);
                textView2.setVisibility(ri2Var2.b() ? 0 : 8);
                break;
            case 23:
                ((g3d) this.b).j0((Context) this.c);
                break;
            case 24:
                vy0 vy0Var3 = (vy0) this.b;
                nxc nxcVar = (nxc) this.c;
                vy0Var3.dismiss();
                nxcVar.run();
                break;
            case 25:
                vy0 vy0Var4 = (vy0) this.b;
                nxc nxcVar2 = (nxc) this.c;
                vy0Var4.dismiss();
                nxcVar2.run();
                break;
            default:
                l61 l61Var2 = (l61) this.b;
                int[] iArr = (int[]) this.c;
                if (!l61Var2.R && (ao2Var = i5d.d) != null) {
                    l61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] h = ao2Var.h();
                        zd4 zd4Var = new zd4(applicationContext, j55.c);
                        String str = (String) ao2Var.e;
                        mfd mfdVar = zd4Var.i;
                        fee feeVar = new fee(mfdVar, str, "/tg-wear-auth/answer", h);
                        mfdVar.b.d(0, feeVar);
                        spd.a(feeVar, cl5.f).addOnSuccessListener(new zb8((Object) ao2Var, (Object) l61Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new g5d(l61Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        l61Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}

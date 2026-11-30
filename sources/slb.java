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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class slb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ slb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jm2 jm2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                CharSequence charSequence = (CharSequence) this.b;
                h0b h0bVar = (h0b) this.c;
                gl.g(charSequence);
                h0bVar.run();
                break;
            case 1:
                nx0 nx0Var = (nx0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                nx0Var.dismiss();
                if (!zArr[0]) {
                    ce7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 2:
                ntb ntbVar = (ntb) this.b;
                Context context = (Context) this.c;
                if (ntbVar.getParentActivity() != null) {
                    wbd wbdVar = new wbd(ntbVar.getParentActivity(), (kqb) null);
                    ((nx0) wbdVar.b).w0 = false;
                    LinearLayout j = ck9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(sc6.M0(2131752069, null));
                    me4.w(textView, pqb.j5, null, 1, 20.0f);
                    j.addView(textView, que.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new ltb((byte) 0));
                    ((nx0) wbdVar.b).O = j;
                    ArrayList arrayList = new ArrayList();
                    int size = pqb.F.size();
                    while (b2 < size) {
                        oqb oqbVar = (oqb) pqb.F.get(b2);
                        TLRPC.TL_theme tL_theme = oqbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(oqbVar);
                        }
                        b2++;
                    }
                    erb erbVar = new erb(context, ntbVar, arrayList, new ArrayList(), wbdVar);
                    j.addView(erbVar, que.k(0.0f, 7.0f, 0.0f, 1.0f, -1, ep7.d2));
                    erbVar.D1(ntbVar.fragmentView.getMeasuredWidth());
                    ntbVar.showDialog((nx0) wbdVar.b);
                    break;
                }
                break;
            case 3:
                e3c e3cVar = (e3c) this.b;
                es1 es1Var = (es1) this.c;
                e3cVar.d();
                cv1 cv1Var = es1Var.a;
                n0c d0 = n0c.d0(-cv1Var.l6, 0L);
                d0.E = cv1Var;
                cv1Var.presentFragment(d0);
                break;
            case 4:
                s6c s6cVar = (s6c) this.b;
                ccc cccVar = (ccc) this.c;
                s6cVar.f2 = false;
                s6cVar.T0();
                cccVar.O(true);
                s6cVar.E0();
                break;
            case 5:
                n6c n6cVar = (n6c) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = n6cVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(t43.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 6:
                cs1 cs1Var = (cs1) this.b;
                ((m8) this.c).d(true);
                w6c.a(cs1Var.getContext(), cs1Var.d);
                break;
            case 7:
                d51 d51Var = (d51) this.b;
                nx0 nx0Var2 = (nx0) this.c;
                if (d51Var.J > 0) {
                    gl.B3(3.0f, d51Var, null);
                    yw0.E.a();
                    break;
                } else {
                    nx0Var2.dismiss();
                    break;
                }
            case 8:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new is9(undoView, (byte) 19), 2);
                break;
            case 9:
                adc adcVar = (adc) this.b;
                File file = (File) this.c;
                Activity X = gl.X(adcVar.getContext());
                if (X != null) {
                    gl.t2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    adcVar.dismiss();
                    break;
                }
                break;
            case 10:
                jec jecVar = (jec) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = jecVar.b2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    jecVar.h2.remove(l);
                }
                jecVar.Z0();
                jecVar.U1.b(true, hashSet, new dec(jecVar, (byte) 5), null);
                jecVar.h1(true, true);
                jecVar.a1();
                break;
            case 11:
                final jec jecVar2 = (jec) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                gv5 I = gv5.I(jecVar2.c, jecVar2.J0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, sc6.M0(2131745321, null), new Runnable() { // from class: gec
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        jec jecVar3 = jecVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = jecVar3.r1;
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
                                    e eVar3 = jecVar3.r1;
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
                I.b(R.drawable.msg_openprofile, sc6.M0(2131747505, null), new Runnable() { // from class: gec
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        jec jecVar3 = jecVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = jecVar3.r1;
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
                                    e eVar3 = jecVar3.r1;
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
                enc encVar = (enc) this.b;
                Activity activity = (Activity) this.c;
                jec jecVar3 = encVar.N;
                if (jecVar3 != null) {
                    jecVar3.dismiss();
                    encVar.N = null;
                }
                jec jecVar4 = new jec(activity, encVar.a, new f63());
                TLRPC.User user2 = encVar.c;
                long j2 = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = encVar.d;
                long[] jArr = {j2, user3 != null ? user3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    jecVar4.s2.add(Long.valueOf(jArr[i3]));
                }
                jecVar4.g1(false, true);
                jecVar4.t2 = new pp0((byte) 4);
                encVar.N = jecVar4;
                jecVar4.show();
                break;
            case 15:
                boolean[] zArr2 = (boolean[]) this.b;
                bh2 bh2Var = (bh2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                bh2Var.c(z, true);
                break;
            case 16:
                wnc wncVar = (wnc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        enc.n((Activity) context2, wncVar.N);
                        break;
                    }
                }
                break;
            case 17:
                nsc nscVar = (nsc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    nscVar.dismiss();
                    hxc hxcVar = new hxc();
                    hxcVar.l0(nftitem);
                    S.presentFragment(hxcVar);
                    break;
                }
                break;
            case 18:
                yk1 yk1Var = (yk1) this.b;
                um7[] um7VarArr = (um7[]) this.c;
                yk1Var.run();
                um7VarArr[0].dismiss();
                break;
            case 19:
                bh2 bh2Var2 = (bh2) this.b;
                TextView textView2 = (TextView) this.c;
                bh2Var2.c(!bh2Var2.b(), true);
                textView2.setVisibility(bh2Var2.b() ? 0 : 8);
                break;
            default:
                d51 d51Var2 = (d51) this.b;
                int[] iArr = (int[]) this.c;
                if (!d51Var2.R && (jm2Var = izc.d) != null) {
                    d51Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] h = jm2Var.h();
                        mb4 mb4Var = new mb4(applicationContext, d15.c);
                        String str = (String) jm2Var.e;
                        l9d l9dVar = mb4Var.i;
                        d8e d8eVar = new d8e(l9dVar, str, "/tg-wear-auth/answer", h);
                        l9dVar.b.d(0, d8eVar);
                        mjd.a(d8eVar, og5.f).addOnSuccessListener(new n68((Object) jm2Var, (Object) d51Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new gzc(d51Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        d51Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}

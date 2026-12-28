// default package

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class joe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ joe(nwe nweVar, ArrayList arrayList, sd sdVar) {
        this.a = (byte) 6;
        this.b = nweVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLObject f2;
        TLObject f22;
        y6f y6fVar;
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                nm.g((String) obj);
                ((ooe) obj2).b(true);
                break;
            case 1:
                nm.g(xa7.i0(((nsc) obj).title, false));
                ((ooe) obj2).b(true);
                break;
            case 2:
                tte tteVar = (tte) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    wl7 wl7Var = (wl7) arrayList.get(i3);
                    long j = -wl7Var.a;
                    xo6 xo6Var = (xo6) tteVar.b.f(j);
                    if (xo6Var != null) {
                        xo6Var.l(wl7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) tteVar.a.f(j);
                    if (arrayList2 != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if ((tteVar.getMessagesController().F2(wl7Var.a) ? fj3.n(((TLRPC.TL_forumTopic) arrayList2.get(i4)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i4)).id) == wl7Var.b) {
                                arrayList2.remove(i4);
                                tteVar.getNotificationCenter().k(yv7.A1, Long.valueOf(-j), Long.valueOf(wl7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    tteVar.z(((Long) it.next()).longValue(), true);
                }
                break;
            case 3:
                Bundle bundle = new Bundle();
                uue uueVar = ((cue) obj2).b;
                bundle.putLong("dialog_id", -uueVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                uueVar.presentFragment(new r39(bundle, null));
                break;
            case 4:
                que queVar = (que) obj2;
                String str = (String) obj;
                ArrayList arrayList3 = queVar.i0;
                uue uueVar2 = queVar.z0;
                String lowerCase = str.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i5 = 0;
                while (true) {
                    ArrayList arrayList5 = uueVar2.b;
                    if (i5 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        queVar.N();
                        if (!arrayList3.isEmpty()) {
                            queVar.r0 = false;
                            queVar.u0.b(0);
                        }
                        queVar.L(str);
                        break;
                    } else {
                        if (((nue) arrayList5.get(i5)).c != null && ((nue) arrayList5.get(i5)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((nue) arrayList5.get(i5)).c);
                            ((nue) arrayList5.get(i5)).c.searchQuery = lowerCase;
                        }
                        i5++;
                    }
                }
                break;
            case 5:
                ave aveVar = ((wue) obj2).b.a;
                aveVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                aveVar.i0();
                break;
            case 6:
                nwe nweVar = (nwe) obj2;
                gj7.w1(nweVar.e).m4.e((ArrayList) obj, -nweVar.f);
                break;
            case 7:
                gj7.w1(((nwe) obj2).e).j3(0, ((ezc) obj).chats.get(0).id, true);
                break;
            case 8:
                hd2 hd2Var = (hd2) obj2;
                ged gedVar = (ged) obj;
                if (hd2Var != null) {
                    hd2Var.X(gedVar.trial_remains_num > 0 ? (byte) 1 : (byte) 2);
                    break;
                }
                break;
            case 9:
                yv7 yv7Var = (yv7) obj2;
                uxe uxeVar = (uxe) obj;
                yv7Var.n(uxeVar, yv7.a2);
                yv7Var.n(uxeVar, yv7.b2);
                break;
            case 10:
                iye iyeVar = (iye) obj2;
                yu9 yu9Var = iyeVar.e;
                oh9 g = ((bv5) obj).g();
                w37 w37Var = iyeVar.d;
                String str2 = (String) w37Var.c;
                String str3 = (String) w37Var.d;
                rd3 rd3Var = (rd3) yu9Var.b;
                cb4 cb4Var = rd3Var.o;
                kkh.a(cb4Var, g, str2, str3);
                ph8 ph8Var = rd3Var.h;
                eb4 a = cb4Var.a();
                eye eyeVar = (eye) ph8Var.b;
                eyeVar.c();
                eyeVar.f.e(-1, new uce(ph8Var, a));
                if (eyeVar.a()) {
                    ny3 ny3Var = eyeVar.s;
                    ny3Var.getClass();
                    ny3Var.g(a);
                }
                eyeVar.o = null;
                break;
            case 11:
                yye yyeVar = (yye) obj2;
                TLObject tLObject = (TLObject) obj;
                xr9 xr9Var = yyeVar.r1;
                yyeVar.k1 = null;
                if (tLObject instanceof hed) {
                    hed hedVar = (hed) tLObject;
                    if (!hedVar.result.isEmpty() && hedVar.result.get(0) != null) {
                        yyeVar.N1 = false;
                        ylc ylcVar = hedVar.result.get(0);
                        if (xr9Var != null) {
                            xr9Var.set(ylcVar);
                            yyeVar.G1.D(xr9Var);
                            break;
                        }
                    }
                }
                if (yyeVar.N1) {
                    yyeVar.dismiss();
                    yv7.e().k(yv7.Y4, 1, ki6.M0(2131743395, null));
                    break;
                } else {
                    emb.w(null, 2131743395, new u41((FrameLayout) yyeVar.b, yyeVar.K0), null);
                    uye uyeVar = yyeVar.v1.e;
                    String str4 = yyeVar.u1;
                    yyeVar.t1 = str4;
                    uyeVar.setText(yye.G0(str4, null, null));
                    break;
                }
                break;
            case 12:
                ct1 ct1Var = (ct1) obj2;
                ((m8) obj).d(true);
                mze.a(ct1Var.getContext(), ct1Var.d);
                break;
            case 13:
                ((i0f) obj).L(((ct1) obj2).b, false, false);
                break;
            case 14:
                ((TwoStepVerificationActivity) obj2).r0((ind) obj);
                break;
            case 15:
                ((TwoStepVerificationActivity) obj2).y0((TLRPC.TL_error) obj);
                break;
            case 16:
                ((TwoStepVerificationActivity) obj2).z0((byte[]) obj);
                break;
            case 17:
                ((q2f) obj2).v0((String) obj);
                break;
            case 18:
                Runnable runnable = (Runnable) obj;
                for (hm2 hm2Var : ((q2f) obj2).s.f) {
                    hm2Var.E(0.0f);
                }
                runnable.run();
                break;
            case 19:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i6 = UndoView.m0;
                if (tLObject2 instanceof cfd) {
                    undoView.s.presentFragment(new m((cfd) tLObject2));
                    break;
                }
                break;
            case 20:
                ((d3f) obj2).E.onClick((wfe) obj);
                break;
            case 21:
                z4f z4fVar = (z4f) obj2;
                TLObject tLObject3 = (TLObject) obj;
                a5f a5fVar = z4fVar.g;
                z4fVar.f = -1;
                z4fVar.d = false;
                if (tLObject3 instanceof lgd) {
                    lgd lgdVar = (lgd) tLObject3;
                    gj7.w1(a5fVar.a).q4(lgdVar.users, false);
                    gj7.w1(a5fVar.a).j4(lgdVar.chats, false);
                    ArrayList<TL_stars.StarGift> arrayList6 = lgdVar.gifts;
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        TL_stars.StarGift starGift = arrayList6.get(i7);
                        i7++;
                        TL_stars.StarGift starGift2 = starGift;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            emc emcVar = new emc();
                            emcVar.gift = starGift2;
                            emcVar.name_hidden = true;
                            z4fVar.b.add(emcVar);
                        }
                    }
                    String str5 = lgdVar.next_offset;
                    z4fVar.c = str5;
                    z4fVar.e = TextUtils.isEmpty(str5) || lgdVar.gifts.isEmpty();
                } else {
                    z4fVar.e = true;
                }
                a5fVar.V1.O(true);
                nm.i3(new dwe(a5fVar, (byte) 10), 150L);
                break;
            case 22:
                b6f b6fVar = (b6f) obj2;
                TLObject tLObject4 = (TLObject) obj;
                b6fVar.getClass();
                if (tLObject4 != null) {
                    b6fVar.t0 = ((xxb) tLObject4).period / 60;
                    b6fVar.getNotificationCenter().k(yv7.B5, new Object[0]);
                    b6fVar.u0 = false;
                    b6fVar.v0 = System.currentTimeMillis();
                    break;
                }
                break;
            case 23:
                f6f f6fVar = (f6f) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList7 = f6fVar.e;
                ArrayList arrayList8 = f6fVar.d;
                if (tLObject5 instanceof uad) {
                    arrayList8.clear();
                    arrayList8.addAll(((uad) tLObject5).chats);
                }
                gj7.w1(f6fVar.a).j4(arrayList8, false);
                f6fVar.c = false;
                f6fVar.b = true;
                int size2 = arrayList7.size();
                while (i2 < size2) {
                    Object obj3 = arrayList7.get(i2);
                    i2++;
                    ((Runnable) obj3).run();
                }
                arrayList7.clear();
                break;
            case 24:
                u6f u6fVar = (u6f) obj2;
                TLObject tLObject6 = (TLObject) obj;
                ArrayList arrayList9 = u6fVar.d2;
                arrayList9.clear();
                u6fVar.p2 = -1;
                if (tLObject6 instanceof j7d) {
                    j7d j7dVar = (j7d) tLObject6;
                    gj7 w1 = gj7.w1(u6fVar.a);
                    w1.q4(j7dVar.users, false);
                    w1.j4(j7dVar.chats, false);
                    HashSet hashSet2 = new HashSet();
                    ArrayList<cic> arrayList10 = j7dVar.my_results;
                    int size3 = arrayList10.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        cic cicVar = arrayList10.get(i8);
                        i8++;
                        long n = fj3.n(cicVar);
                        if (!hashSet2.contains(Long.valueOf(n)) && (f22 = w1.f2(n)) != null) {
                            arrayList9.add(f22);
                            hashSet2.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<cic> arrayList11 = j7dVar.results;
                    int size4 = arrayList11.size();
                    while (i < size4) {
                        cic cicVar2 = arrayList11.get(i);
                        i++;
                        long n2 = fj3.n(cicVar2);
                        if (!hashSet2.contains(Long.valueOf(n2)) && (f2 = w1.f2(n2)) != null) {
                            arrayList9.add(f2);
                            hashSet2.add(Long.valueOf(n2));
                        }
                    }
                }
                u6fVar.c1(true, true);
                break;
            case 25:
                d7f d7fVar = (d7f) obj2;
                d7fVar.a((ewf) obj);
                if (d7fVar.l && (y6fVar = d7fVar.m) != null) {
                    y6fVar.run();
                    break;
                }
                break;
            case 26:
                ((d7f) obj2).l = false;
                ((e7f) obj).dismiss();
                break;
            case 27:
                d7f d7fVar2 = (d7f) obj2;
                TLObject tLObject7 = (TLObject) obj;
                StringBuilder sb = new StringBuilder("@");
                String str6 = d7fVar2.d;
                sb.append(str6);
                String sb2 = sb.toString();
                boolean v = n6f.v(tLObject7 instanceof qzc ? (qzc) tLObject7 : null);
                ze zeVar = new ze(3, d7fVar2.f, d7fVar2.a);
                boolean[] zArr = new boolean[1];
                int i9 = d7fVar2.b;
                jc5 jc5Var = new jc5(zArr, zeVar, v, d7fVar2, tLObject7, sb2);
                qud qudVar = new qud();
                qudVar.username = str6;
                qudVar.peer = gj7.r1(tLObject7);
                zeVar.setOnCancelListener(new wg(zArr, d7fVar2, ConnectionsManager.getInstance(i9).sendRequest(qudVar, new b95(jc5Var, b2), 1024)));
                zeVar.r(300L);
                break;
            case 28:
                d7f d7fVar3 = (d7f) obj2;
                i8d i8dVar = (i8d) obj;
                c F = c.F(d7fVar3.b);
                String str7 = "@" + d7fVar3.d;
                long C = F.C();
                long j2 = i8dVar.amount;
                if (C < j2) {
                    f7f.k().t(ki6.a0(null, null, 2131749476, c.t(i8dVar.amount, false)), null).j();
                    break;
                } else {
                    ma5 ma5Var = new ma5(i8dVar.nft_address, j2, i8dVar.payload, null, 3);
                    ze zeVar2 = new ze(3, d7fVar3.f, d7fVar3.a);
                    F.w0(ma5Var, new ee(zeVar2, r5), new bw0(zeVar2, d7fVar3, ma5Var, str7, false, (byte) 24), new joe((Object) zeVar2, (Object) str7, (byte) 29));
                    break;
                }
            default:
                ((ze) obj2).dismiss();
                h50.w(ki6.a0(null, null, 2131750406, (String) obj), f7f.k(), R.raw.contact_check, 36);
                break;
        }
    }

    public /* synthetic */ joe(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

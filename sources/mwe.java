// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mwe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mwe(z7f z7fVar, ArrayList arrayList, ud udVar) {
        this.a = (byte) 11;
        this.b = z7fVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String[] x;
        byte b = this.a;
        int i = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                kxe kxeVar = (kxe) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (kxeVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    kxeVar.F0.c(kxeVar.P0[0]);
                    break;
                }
                break;
            case 1:
                ((uxe) obj2).i0((c1d) obj);
                break;
            case 2:
                ((uxe) obj2).f0((String) obj);
                break;
            case 3:
                ((f) obj2).I1((zue) obj);
                break;
            case 4:
                mze mzeVar = (mze) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (mzeVar.n && !mzeVar.l) {
                    mzeVar.d.add(new lze(mzeVar, bitmap));
                    mzeVar.n = false;
                    mzeVar.q.invalidate();
                    break;
                }
                break;
            case 5:
                pm.g((String) obj);
                ((l0f) obj2).b(true);
                break;
            case 6:
                pm.g(z77.i0(((p1d) obj).title, false));
                ((l0f) obj2).b(true);
                break;
            case 7:
                r5f r5fVar = (r5f) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    vi7 vi7Var = (vi7) arrayList.get(i2);
                    long j = -vi7Var.a;
                    bm6 bm6Var = (bm6) r5fVar.b.f(j);
                    if (bm6Var != null) {
                        bm6Var.l(vi7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) r5fVar.a.f(j);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if ((r5fVar.getMessagesController().F2(vi7Var.a) ? nth.n(((fyb) arrayList2.get(i3)).from_id) : ((fyb) arrayList2.get(i3)).id) == vi7Var.b) {
                                arrayList2.remove(i3);
                                r5fVar.getNotificationCenter().k(ws7.A1, Long.valueOf(-j), Long.valueOf(vi7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    r5fVar.z(((Long) it.next()).longValue(), true);
                }
                break;
            case 8:
                Bundle bundle = new Bundle();
                l6f l6fVar = (l6f) ((xc9) obj2).c;
                bundle.putLong("dialog_id", -l6fVar.a);
                bundle.putLong("topic_id", ((fyb) obj).id);
                l6fVar.presentFragment(new d09(bundle, null));
                break;
            case 9:
                i6f i6fVar = (i6f) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = i6fVar.i0;
                l6f l6fVar2 = i6fVar.z0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = l6fVar2.b;
                    if (i4 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        i6fVar.M();
                        if (!arrayList3.isEmpty()) {
                            i6fVar.r0 = false;
                            i6fVar.u0.b(0);
                        }
                        i6fVar.K(str2);
                        break;
                    } else {
                        if (((g6f) arrayList5.get(i4)).c != null && ((g6f) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((g6f) arrayList5.get(i4)).c);
                            ((g6f) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    }
                }
                break;
            case 10:
                o6f o6fVar = (o6f) ((qf1) ((k49) obj2).c).b;
                o6fVar.e.remove(Integer.valueOf(((fyb) obj).id));
                o6fVar.f0();
                break;
            case 11:
                z7f z7fVar = (z7f) obj2;
                gg7.w1(z7fVar.e).m4.e((ArrayList) obj, -z7fVar.f);
                break;
            case 12:
                gg7.w1(((z7f) obj2).e).h3(0, ((g8d) obj).chats.get(0).id, true);
                break;
            case 13:
                ac2 ac2Var = (ac2) obj2;
                npd npdVar = (npd) obj;
                if (ac2Var != null) {
                    ac2Var.W(npdVar.trial_remains_num > 0 ? 1 : 2);
                    break;
                }
                break;
            case 14:
                ws7 ws7Var = (ws7) obj2;
                h9f h9fVar = (h9f) obj;
                ws7Var.n(h9fVar, ws7.a2);
                ws7Var.n(h9fVar, ws7.b2);
                break;
            case 15:
                v9f v9fVar = (v9f) obj2;
                dig digVar = v9fVar.e;
                wd9 g = ((tr5) obj).g();
                f17 f17Var = v9fVar.d;
                String str3 = (String) f17Var.c;
                String str4 = (String) f17Var.d;
                dc3 dc3Var = (dc3) digVar.a;
                c94 c94Var = dc3Var.o;
                kwh.a(c94Var, g, str3, str4);
                w6b w6bVar = dc3Var.h;
                e94 a = c94Var.a();
                r9f r9fVar = (r9f) w6bVar.b;
                r9fVar.c();
                r9fVar.f.e(-1, new i9b(w6bVar, a));
                if (r9fVar.a()) {
                    xw3 xw3Var = r9fVar.s;
                    xw3Var.getClass();
                    xw3Var.g(a);
                }
                r9fVar.o = null;
                break;
            case 16:
                paf pafVar = (paf) obj2;
                TLObject tLObject = (TLObject) obj;
                xn9 xn9Var = pafVar.r1;
                pafVar.k1 = null;
                if (tLObject instanceof opd) {
                    opd opdVar = (opd) tLObject;
                    if (!opdVar.result.isEmpty() && opdVar.result.get(0) != null) {
                        pafVar.N1 = false;
                        trc trcVar = opdVar.result.get(0);
                        if (xn9Var != null) {
                            xn9Var.set(trcVar);
                            pafVar.G1.D(xn9Var);
                            break;
                        }
                    }
                }
                if (pafVar.N1) {
                    pafVar.dismiss();
                    ws7.e().k(ws7.Y4, 1, rf6.M0(2131743359, null));
                    break;
                } else {
                    loa.v(null, 2131743359, new j41((FrameLayout) pafVar.b, pafVar.K0), null);
                    iaf iafVar = pafVar.v1.f;
                    String str5 = pafVar.u1;
                    pafVar.t1 = str5;
                    iafVar.setText(paf.H0(str5, null, null));
                    break;
                }
                break;
            case 17:
                ((ecf) obj).T(((hs1) obj2).b, false, false);
                break;
            case 18:
                hs1 hs1Var = (hs1) obj2;
                ((o8) obj).d(true);
                ebf.a(hs1Var.getContext(), hs1Var.d);
                break;
            case 19:
                hcf hcfVar = (hcf) obj2;
                fcf fcfVar = (fcf) obj;
                View view = fcfVar.g0;
                if ((hcfVar.fragmentView instanceof ViewGroup) && view != null && hcfVar.a != null && (x = cf6.x((str = fcfVar.a))) != null) {
                    ViewGroup viewGroup = (ViewGroup) hcfVar.fragmentView;
                    d05 d05Var = new d05(hcfVar.getParentActivity(), view, hcfVar.getResourceProvider(), new i9b((Object) hcfVar, (byte) 18));
                    d05Var.i(ws7.w3);
                    d05Var.n = pm.M(292.0f);
                    d05Var.O = 0;
                    d05Var.e0 = true;
                    int u0 = ave.u0(ave.A6, hcfVar.getResourceProvider());
                    int v = cf6.v(str);
                    int i5 = 0;
                    while (i5 < x.length) {
                        Activity parentActivity = hcfVar.getParentActivity();
                        String w = cf6.w(i5, str);
                        boolean z = i5 == v;
                        t43 t43Var = xo3.M0;
                        d05Var.a(new m7(parentActivity, w, null, u0, z), 44, new mga((Object) hcfVar, i5, (Object) str, (Object) fcfVar, (byte) 19));
                        i5++;
                    }
                    d05Var.setFocusableInTouchMode(true);
                    d05Var.setOnKeyListener(new cy1(d05Var, (byte) 5));
                    viewGroup.addView(d05Var, new FrameLayout.LayoutParams(-1, -1));
                    d05Var.requestFocus();
                    d05Var.g();
                    break;
                }
                break;
            case 20:
                ((TwoStepVerificationActivity) obj2).x0((jxb) obj);
                break;
            case 21:
                ((TwoStepVerificationActivity) obj2).q0((fzd) obj);
                break;
            case 22:
                ((TwoStepVerificationActivity) obj2).y0((byte[]) obj);
                break;
            case 23:
                ((nef) obj2).u0((String) obj);
                break;
            case 24:
                Runnable runnable = (Runnable) obj;
                for (vk2 vk2Var : ((nef) obj2).s.f) {
                    vk2Var.E(0.0f);
                }
                runnable.run();
                break;
            case 25:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i6 = UndoView.m0;
                if (tLObject2 instanceof lqd) {
                    undoView.s.presentFragment(new m((lqd) tLObject2));
                    break;
                }
                break;
            case 26:
                ((aff) obj2).E.onClick((ure) obj);
                break;
            case 27:
                h01 h01Var = (h01) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ugf ugfVar = (ugf) h01Var.g;
                h01Var.d = -1;
                h01Var.b = false;
                if (tLObject3 instanceof zrd) {
                    zrd zrdVar = (zrd) tLObject3;
                    gg7.w1(ugfVar.a).o4(zrdVar.users, false);
                    gg7.w1(ugfVar.a).h4(zrdVar.chats, false);
                    ArrayList<fwc> arrayList6 = zrdVar.gifts;
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        fwc fwcVar = arrayList6.get(i7);
                        i7++;
                        fwc fwcVar2 = fwcVar;
                        if (fwcVar2 instanceof nxc) {
                            ftc ftcVar = new ftc();
                            ftcVar.gift = fwcVar2;
                            ftcVar.name_hidden = true;
                            ((ArrayList) h01Var.e).add(ftcVar);
                        }
                    }
                    String str6 = zrdVar.next_offset;
                    h01Var.f = str6;
                    h01Var.c = TextUtils.isEmpty(str6) || zrdVar.gifts.isEmpty();
                } else {
                    h01Var.c = true;
                }
                ugfVar.V1.O(true);
                pm.i3(new u8f(ugfVar, (byte) 13), 150L);
                break;
            case 28:
                zhf zhfVar = (zhf) obj2;
                TLObject tLObject4 = (TLObject) obj;
                zhfVar.getClass();
                if (tLObject4 != null) {
                    zhfVar.t0 = ((pub) tLObject4).period / 60;
                    zhfVar.getNotificationCenter().k(ws7.B5, new Object[0]);
                    zhfVar.u0 = false;
                    zhfVar.v0 = System.currentTimeMillis();
                    break;
                }
                break;
            default:
                p39 p39Var = (p39) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList7 = (ArrayList) p39Var.d;
                ArrayList arrayList8 = (ArrayList) p39Var.e;
                if (tLObject5 instanceof vld) {
                    arrayList8.clear();
                    arrayList8.addAll(((vld) tLObject5).chats);
                }
                gg7.w1(p39Var.c).h4(arrayList8, false);
                p39Var.b = false;
                p39Var.a = true;
                int size2 = arrayList7.size();
                while (i < size2) {
                    Object obj3 = arrayList7.get(i);
                    i++;
                    ((Runnable) obj3).run();
                }
                arrayList7.clear();
                break;
        }
    }

    public /* synthetic */ mwe(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

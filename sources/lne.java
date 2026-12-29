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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lne implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lne(rze rzeVar, ArrayList arrayList, sd sdVar) {
        this.a = (byte) 11;
        this.b = rzeVar;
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
                ooe ooeVar = (ooe) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (ooeVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    ooeVar.F0.c(ooeVar.P0[0]);
                    break;
                }
                break;
            case 1:
                ((yoe) obj2).j0((TLRPC.TL_theme) obj);
                break;
            case 2:
                ((yoe) obj2).i0((String) obj);
                break;
            case 3:
                ((f) obj2).I1((xle) obj);
                break;
            case 4:
                pqe pqeVar = (pqe) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (pqeVar.n && !pqeVar.l) {
                    pqeVar.d.add(new oqe(pqeVar, bitmap));
                    pqeVar.n = false;
                    pqeVar.q.invalidate();
                    break;
                }
                break;
            case 5:
                nm.g((String) obj);
                ((pre) obj2).b(true);
                break;
            case 6:
                nm.g(dc7.i0(((gvc) obj).title, false));
                ((pre) obj2).b(true);
                break;
            case 7:
                wwe wweVar = (wwe) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    bn7 bn7Var = (bn7) arrayList.get(i2);
                    long j = -bn7Var.a;
                    sp6 sp6Var = (sp6) wweVar.b.f(j);
                    if (sp6Var != null) {
                        sp6Var.l(bn7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) wweVar.a.f(j);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if ((wweVar.getMessagesController().F2(bn7Var.a) ? gj3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id) == bn7Var.b) {
                                arrayList2.remove(i3);
                                wweVar.getNotificationCenter().k(ex7.A1, Long.valueOf(-j), Long.valueOf(bn7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    wweVar.z(((Long) it.next()).longValue(), true);
                }
                break;
            case 8:
                Bundle bundle = new Bundle();
                xxe xxeVar = ((fxe) obj2).b;
                bundle.putLong("dialog_id", -xxeVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                xxeVar.presentFragment(new j59(bundle, null));
                break;
            case 9:
                txe txeVar = (txe) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = txeVar.i0;
                xxe xxeVar2 = txeVar.z0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = xxeVar2.b;
                    if (i4 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        txeVar.N();
                        if (!arrayList3.isEmpty()) {
                            txeVar.r0 = false;
                            txeVar.u0.b(0);
                        }
                        txeVar.L(str2);
                        break;
                    } else {
                        if (((qxe) arrayList5.get(i4)).c != null && ((qxe) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((qxe) arrayList5.get(i4)).c);
                            ((qxe) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    }
                }
                break;
            case 10:
                dye dyeVar = ((zxe) obj2).b.a;
                dyeVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                dyeVar.i0();
                break;
            case 11:
                rze rzeVar = (rze) obj2;
                mk7.w1(rzeVar.e).m4.e((ArrayList) obj, -rzeVar.f);
                break;
            case 12:
                mk7.w1(((rze) obj2).e).h3(0, ((y1d) obj).chats.get(0).id, true);
                break;
            case 13:
                id2 id2Var = (id2) obj2;
                ahd ahdVar = (ahd) obj;
                if (id2Var != null) {
                    id2Var.W(ahdVar.trial_remains_num > 0 ? 1 : 2);
                    break;
                }
                break;
            case 14:
                ex7 ex7Var = (ex7) obj2;
                x0f x0fVar = (x0f) obj;
                ex7Var.n(x0fVar, ex7.a2);
                ex7Var.n(x0fVar, ex7.b2);
                break;
            case 15:
                l1f l1fVar = (l1f) obj2;
                sw9 sw9Var = l1fVar.e;
                gj9 g = ((dv5) obj).g();
                d57 d57Var = l1fVar.d;
                String str3 = (String) d57Var.c;
                String str4 = (String) d57Var.d;
                sd3 sd3Var = (sd3) sw9Var.b;
                db4 db4Var = sd3Var.o;
                doh.a(db4Var, g, str3, str4);
                hj8 hj8Var = sd3Var.h;
                fb4 a = db4Var.a();
                h1f h1fVar = (h1f) hj8Var.b;
                h1fVar.c();
                h1fVar.f.e(-1, new tlb(hj8Var, a));
                if (h1fVar.a()) {
                    oy3 oy3Var = h1fVar.s;
                    oy3Var.getClass();
                    oy3Var.g(a);
                }
                h1fVar.o = null;
                break;
            case 16:
                h2f h2fVar = (h2f) obj2;
                TLObject tLObject = (TLObject) obj;
                pt9 pt9Var = h2fVar.r1;
                h2fVar.k1 = null;
                if (tLObject instanceof bhd) {
                    bhd bhdVar = (bhd) tLObject;
                    if (!bhdVar.result.isEmpty() && bhdVar.result.get(0) != null) {
                        h2fVar.N1 = false;
                        qoc qocVar = bhdVar.result.get(0);
                        if (pt9Var != null) {
                            pt9Var.set(qocVar);
                            h2fVar.G1.D(pt9Var);
                            break;
                        }
                    }
                }
                if (h2fVar.N1) {
                    h2fVar.dismiss();
                    ex7.e().k(ex7.Y4, 1, fj6.M0(2131743361, null));
                    break;
                } else {
                    mob.w(null, 2131743361, new v41((FrameLayout) h2fVar.b, h2fVar.K0), null);
                    a2f a2fVar = h2fVar.v1.f;
                    String str5 = h2fVar.u1;
                    h2fVar.t1 = str5;
                    a2fVar.setText(h2f.H0(str5, null, null));
                    break;
                }
                break;
            case 17:
                ((x3f) obj).T(((et1) obj2).b, false, false);
                break;
            case 18:
                et1 et1Var = (et1) obj2;
                ((m8) obj).d(true);
                w2f.a(et1Var.getContext(), et1Var.d);
                break;
            case 19:
                a4f a4fVar = (a4f) obj2;
                y3f y3fVar = (y3f) obj;
                View view = y3fVar.g0;
                if ((a4fVar.fragmentView instanceof ViewGroup) && view != null && a4fVar.a != null && (x = qi6.x((str = y3fVar.a))) != null) {
                    ViewGroup viewGroup = (ViewGroup) a4fVar.fragmentView;
                    t25 t25Var = new t25(a4fVar.getParentActivity(), view, a4fVar.getResourceProvider(), new tlb((Object) a4fVar, (byte) 17));
                    t25Var.i(ex7.w3);
                    t25Var.n = nm.M(292.0f);
                    t25Var.O = 0;
                    t25Var.e0 = true;
                    int u0 = yle.u0(yle.A6, a4fVar.getResourceProvider());
                    int v = qi6.v(str);
                    int i5 = 0;
                    while (i5 < x.length) {
                        Activity parentActivity = a4fVar.getParentActivity();
                        String w = qi6.w(i5, str);
                        boolean z = i5 == v;
                        i63 i63Var = nq3.M0;
                        t25Var.a(new k7(parentActivity, w, null, u0, z), 44, new xma((Object) a4fVar, i5, (Object) str, (Object) y3fVar, (byte) 19));
                        i5++;
                    }
                    t25Var.setFocusableInTouchMode(true);
                    t25Var.setOnKeyListener(new dz1(t25Var, (byte) 5));
                    viewGroup.addView(t25Var, new FrameLayout.LayoutParams(-1, -1));
                    t25Var.requestFocus();
                    t25Var.g();
                    break;
                }
                break;
            case 20:
                ((TwoStepVerificationActivity) obj2).r0((dqd) obj);
                break;
            case 21:
                ((TwoStepVerificationActivity) obj2).y0((TLRPC.TL_error) obj);
                break;
            case 22:
                ((TwoStepVerificationActivity) obj2).z0((byte[]) obj);
                break;
            case 23:
                ((i6f) obj2).v0((String) obj);
                break;
            case 24:
                Runnable runnable = (Runnable) obj;
                for (im2 im2Var : ((i6f) obj2).s.f) {
                    im2Var.E(0.0f);
                }
                runnable.run();
                break;
            case 25:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i6 = UndoView.m0;
                if (tLObject2 instanceof whd) {
                    undoView.s.presentFragment(new m((whd) tLObject2));
                    break;
                }
                break;
            case 26:
                ((v6f) obj2).E.onClick((sie) obj);
                break;
            case 27:
                q8f q8fVar = (q8f) obj2;
                TLObject tLObject3 = (TLObject) obj;
                r8f r8fVar = q8fVar.g;
                q8fVar.f = -1;
                q8fVar.d = false;
                if (tLObject3 instanceof fjd) {
                    fjd fjdVar = (fjd) tLObject3;
                    mk7.w1(r8fVar.a).o4(fjdVar.users, false);
                    mk7.w1(r8fVar.a).h4(fjdVar.chats, false);
                    ArrayList<TL_stars.StarGift> arrayList6 = fjdVar.gifts;
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        TL_stars.StarGift starGift = arrayList6.get(i7);
                        i7++;
                        TL_stars.StarGift starGift2 = starGift;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            woc wocVar = new woc();
                            wocVar.gift = starGift2;
                            wocVar.name_hidden = true;
                            q8fVar.b.add(wocVar);
                        }
                    }
                    String str6 = fjdVar.next_offset;
                    q8fVar.c = str6;
                    q8fVar.e = TextUtils.isEmpty(str6) || fjdVar.gifts.isEmpty();
                } else {
                    q8fVar.e = true;
                }
                r8fVar.V1.O(true);
                nm.i3(new axe(r8fVar, (byte) 16), 150L);
                break;
            case 28:
                t9f t9fVar = (t9f) obj2;
                TLObject tLObject4 = (TLObject) obj;
                t9fVar.getClass();
                if (tLObject4 != null) {
                    t9fVar.t0 = ((f0c) tLObject4).period / 60;
                    t9fVar.getNotificationCenter().k(ex7.B5, new Object[0]);
                    t9fVar.u0 = false;
                    t9fVar.v0 = System.currentTimeMillis();
                    break;
                }
                break;
            default:
                x9f x9fVar = (x9f) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList7 = x9fVar.e;
                ArrayList arrayList8 = x9fVar.d;
                if (tLObject5 instanceof odd) {
                    arrayList8.clear();
                    arrayList8.addAll(((odd) tLObject5).chats);
                }
                mk7.w1(x9fVar.a).h4(arrayList8, false);
                x9fVar.c = false;
                x9fVar.b = true;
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

    public /* synthetic */ lne(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

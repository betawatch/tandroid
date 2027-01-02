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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qwe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qwe(c8f c8fVar, ArrayList arrayList, ud udVar) {
        this.a = (byte) 11;
        this.b = c8fVar;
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
                oxe oxeVar = (oxe) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (oxeVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    oxeVar.F0.c(oxeVar.P0[0]);
                    break;
                }
                break;
            case 1:
                ((yxe) obj2).h0((i1d) obj);
                break;
            case 2:
                ((yxe) obj2).g0((String) obj);
                break;
            case 3:
                ((f) obj2).I1((dve) obj);
                break;
            case 4:
                qze qzeVar = (qze) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (qzeVar.n && !qzeVar.l) {
                    qzeVar.d.add(new pze(qzeVar, bitmap));
                    qzeVar.n = false;
                    qzeVar.q.invalidate();
                    break;
                }
                break;
            case 5:
                pm.g((String) obj);
                ((p0f) obj2).b(true);
                break;
            case 6:
                pm.g(n57.i0(((t1d) obj).title, false));
                ((p0f) obj2).b(true);
                break;
            case 7:
                t5f t5fVar = (t5f) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    gg7 gg7Var = (gg7) arrayList.get(i2);
                    long j = -gg7Var.a;
                    xj6 xj6Var = (xj6) t5fVar.b.f(j);
                    if (xj6Var != null) {
                        xj6Var.l(gg7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) t5fVar.a.f(j);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if ((t5fVar.getMessagesController().F2(gg7Var.a) ? pth.n(((xvb) arrayList2.get(i3)).from_id) : ((xvb) arrayList2.get(i3)).id) == gg7Var.b) {
                                arrayList2.remove(i3);
                                t5fVar.getNotificationCenter().k(jq7.A1, Long.valueOf(-j), Long.valueOf(gg7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    t5fVar.z(((Long) it.next()).longValue(), true);
                }
                break;
            case 8:
                Bundle bundle = new Bundle();
                n6f n6fVar = (n6f) ((lq8) obj2).c;
                bundle.putLong("dialog_id", -n6fVar.a);
                bundle.putLong("topic_id", ((xvb) obj).id);
                n6fVar.presentFragment(new uw8(bundle, null));
                break;
            case 9:
                k6f k6fVar = (k6f) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = k6fVar.i0;
                n6f n6fVar2 = k6fVar.z0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = n6fVar2.b;
                    if (i4 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        k6fVar.N();
                        if (!arrayList3.isEmpty()) {
                            k6fVar.r0 = false;
                            k6fVar.u0.b(0);
                        }
                        k6fVar.L(str2);
                        break;
                    } else {
                        if (((i6f) arrayList5.get(i4)).c != null && ((i6f) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((i6f) arrayList5.get(i4)).c);
                            ((i6f) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    }
                }
                break;
            case 10:
                q6f q6fVar = (q6f) ((kf1) ((u38) obj2).c).b;
                q6fVar.e.remove(Integer.valueOf(((xvb) obj).id));
                q6fVar.g0();
                break;
            case 11:
                c8f c8fVar = (c8f) obj2;
                rd7.w1(c8fVar.e).m4.e((ArrayList) obj, -c8fVar.f);
                break;
            case 12:
                rd7.w1(((c8f) obj2).e).h3(0, ((k8d) obj).chats.get(0).id, true);
                break;
            case 13:
                gb2 gb2Var = (gb2) obj2;
                tpd tpdVar = (tpd) obj;
                if (gb2Var != null) {
                    gb2Var.u0(tpdVar.trial_remains_num > 0 ? 1 : 2);
                    break;
                }
                break;
            case 14:
                jq7 jq7Var = (jq7) obj2;
                i9f i9fVar = (i9f) obj;
                jq7Var.n(i9fVar, jq7.a2);
                jq7Var.n(i9fVar, jq7.b2);
                break;
            case 15:
                x9f x9fVar = (x9f) obj2;
                ya3 ya3Var = x9fVar.e;
                da9 g = ((vp5) obj).g();
                yy6 yy6Var = x9fVar.d;
                String str3 = (String) yy6Var.c;
                String str4 = (String) yy6Var.d;
                za3 za3Var = (za3) ya3Var.b;
                k74 k74Var = za3Var.o;
                mwh.a(k74Var, g, str3, str4);
                pcb pcbVar = za3Var.h;
                m74 a = k74Var.a();
                s9f s9fVar = (s9f) pcbVar.b;
                s9fVar.c();
                s9fVar.f.e(-1, new d4b(pcbVar, a));
                if (s9fVar.a()) {
                    mv3 mv3Var = s9fVar.s;
                    mv3Var.getClass();
                    mv3Var.g(a);
                }
                s9fVar.o = null;
                break;
            case 16:
                qaf qafVar = (qaf) obj2;
                TLObject tLObject = (TLObject) obj;
                sj9 sj9Var = qafVar.r1;
                qafVar.k1 = null;
                if (tLObject instanceof upd) {
                    upd updVar = (upd) tLObject;
                    if (!updVar.result.isEmpty() && updVar.result.get(0) != null) {
                        qafVar.N1 = false;
                        prc prcVar = updVar.result.get(0);
                        if (sj9Var != null) {
                            sj9Var.set(prcVar);
                            qafVar.G1.D(sj9Var);
                            break;
                        }
                    }
                }
                if (qafVar.N1) {
                    qafVar.dismiss();
                    jq7.e().k(jq7.Y4, 1, md6.M0(2131743297, null));
                    break;
                } else {
                    dja.u(null, 2131743297, new d41((FrameLayout) qafVar.b, qafVar.K0), null);
                    jaf jafVar = qafVar.v1.f;
                    String str5 = qafVar.u1;
                    qafVar.t1 = str5;
                    jafVar.setText(qaf.H0(str5, null, null));
                    break;
                }
                break;
            case 17:
                ((fcf) obj).T(((zr1) obj2).b, false, false);
                break;
            case 18:
                zr1 zr1Var = (zr1) obj2;
                ((o8) obj).d(true);
                fbf.a(zr1Var.getContext(), zr1Var.d);
                break;
            case 19:
                icf icfVar = (icf) obj2;
                gcf gcfVar = (gcf) obj;
                View view = gcfVar.g0;
                if ((icfVar.fragmentView instanceof ViewGroup) && view != null && icfVar.a != null && (x = xc6.x((str = gcfVar.a))) != null) {
                    ViewGroup viewGroup = (ViewGroup) icfVar.fragmentView;
                    iy4 iy4Var = new iy4(icfVar.getParentActivity(), view, icfVar.getResourceProvider(), new d4b((Object) icfVar, (byte) 18));
                    iy4Var.i(jq7.w3);
                    iy4Var.n = pm.M(292.0f);
                    iy4Var.O = 0;
                    iy4Var.e0 = true;
                    int u0 = eve.u0(eve.A6, icfVar.getResourceProvider());
                    int v = xc6.v(str);
                    int i5 = 0;
                    while (i5 < x.length) {
                        Activity parentActivity = icfVar.getParentActivity();
                        String w = xc6.w(i5, str);
                        boolean z = i5 == v;
                        q33 q33Var = on3.M0;
                        iy4Var.a(new m7(parentActivity, w, null, u0, z), 44, new yba((Object) icfVar, i5, (Object) str, (Object) gcfVar, (byte) 19));
                        i5++;
                    }
                    iy4Var.setFocusableInTouchMode(true);
                    iy4Var.setOnKeyListener(new px1(iy4Var, (byte) 5));
                    viewGroup.addView(iy4Var, new FrameLayout.LayoutParams(-1, -1));
                    iy4Var.requestFocus();
                    iy4Var.g();
                    break;
                }
                break;
            case 20:
                ((TwoStepVerificationActivity) obj2).y0((bvb) obj);
                break;
            case 21:
                ((TwoStepVerificationActivity) obj2).r0((kzd) obj);
                break;
            case 22:
                ((TwoStepVerificationActivity) obj2).z0((byte[]) obj);
                break;
            case 23:
                ((mef) obj2).v0((String) obj);
                break;
            case 24:
                Runnable runnable = (Runnable) obj;
                for (zj2 zj2Var : ((mef) obj2).s.f) {
                    zj2Var.E(0.0f);
                }
                runnable.run();
                break;
            case 25:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i6 = UndoView.m0;
                if (tLObject2 instanceof qqd) {
                    undoView.s.presentFragment(new m((qqd) tLObject2));
                    break;
                }
                break;
            case 26:
                ((zef) obj2).E.onClick((zre) obj);
                break;
            case 27:
                c01 c01Var = (c01) obj2;
                TLObject tLObject3 = (TLObject) obj;
                tgf tgfVar = (tgf) c01Var.g;
                c01Var.d = -1;
                c01Var.b = false;
                if (tLObject3 instanceof esd) {
                    esd esdVar = (esd) tLObject3;
                    rd7.w1(tgfVar.a).o4(esdVar.users, false);
                    rd7.w1(tgfVar.a).h4(esdVar.chats, false);
                    ArrayList<cwc> arrayList6 = esdVar.gifts;
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        cwc cwcVar = arrayList6.get(i7);
                        i7++;
                        cwc cwcVar2 = cwcVar;
                        if (cwcVar2 instanceof kxc) {
                            ctc ctcVar = new ctc();
                            ctcVar.gift = cwcVar2;
                            ctcVar.name_hidden = true;
                            ((ArrayList) c01Var.e).add(ctcVar);
                        }
                    }
                    String str6 = esdVar.next_offset;
                    c01Var.f = str6;
                    c01Var.c = TextUtils.isEmpty(str6) || esdVar.gifts.isEmpty();
                } else {
                    c01Var.c = true;
                }
                tgfVar.V1.O(true);
                pm.i3(new t9f(tgfVar, (byte) 12), 150L);
                break;
            case 28:
                yhf yhfVar = (yhf) obj2;
                TLObject tLObject4 = (TLObject) obj;
                yhfVar.getClass();
                if (tLObject4 != null) {
                    yhfVar.t0 = ((jrb) tLObject4).period / 60;
                    yhfVar.getNotificationCenter().k(jq7.B5, new Object[0]);
                    yhfVar.u0 = false;
                    yhfVar.v0 = System.currentTimeMillis();
                    break;
                }
                break;
            default:
                g09 g09Var = (g09) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList7 = (ArrayList) g09Var.d;
                ArrayList arrayList8 = (ArrayList) g09Var.e;
                if (tLObject5 instanceof zld) {
                    arrayList8.clear();
                    arrayList8.addAll(((zld) tLObject5).chats);
                }
                rd7.w1(g09Var.c).h4(arrayList8, false);
                g09Var.b = false;
                g09Var.a = true;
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

    public /* synthetic */ qwe(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

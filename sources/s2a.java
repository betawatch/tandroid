// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s2a(bia biaVar, TLObject tLObject, Context context) {
        this.a = (byte) 14;
        this.b = biaVar;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fac facVar;
        byte b;
        byte b2 = 15;
        byte b3 = 4;
        byte b4 = 2;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                ((t2a) this.b).sendAccessibilityEvent((View) this.c, 4);
                break;
            case 1:
                q5a q5aVar = (q5a) this.b;
                e eVar = (e) this.c;
                q5aVar.u(null, false, false);
                eVar.presentFragment(new StickersActivity(5, q5aVar.P0));
                g5a g5aVar = q5aVar.Y1;
                if (g5aVar != null) {
                    g5aVar.run();
                    break;
                }
                break;
            case 2:
                u5a u5aVar = (u5a) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = u5aVar.W1;
                u5aVar.o2 = false;
                u5aVar.n2 = false;
                if (tLObject instanceof pnd) {
                    pnd pndVar = (pnd) tLObject;
                    gg7.w1(u5aVar.a).o4(pndVar.users, false);
                    gg7.w1(u5aVar.a).h4(pndVar.chats, false);
                    ArrayList<fac> arrayList2 = pndVar.messages;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        fac facVar2 = arrayList2.get(i);
                        i++;
                        arrayList.add(new z77(u5aVar.a, facVar2, false, true));
                    }
                    if ((pndVar instanceof tnd) && arrayList.size() < pndVar.count) {
                        z = true;
                    }
                    u5aVar.m2 = z;
                    u5aVar.l2 = pndVar.next_rate;
                } else {
                    u5aVar.m2 = false;
                    u5aVar.l2 = 0;
                }
                u5aVar.i2.O(true);
                break;
            case 3:
                u5a u5aVar2 = (u5a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                u5aVar2.D2 = false;
                u5aVar2.V1.addAll(arrayList3);
                u5aVar2.i2.O(true);
                break;
            case 4:
                i7a i7aVar = (i7a) this.b;
                String str = (String) this.c;
                i7aVar.f = null;
                u7a u7aVar = i7aVar.h;
                u7aVar.U = false;
                u7aVar.S.c = str.toLowerCase();
                u7aVar.e();
                break;
            case 5:
                hba hbaVar = (hba) this.b;
                k8d k8dVar = (k8d) this.c;
                hbaVar.getMessagesController().b4(k8dVar.pts, k8dVar.date, k8dVar.pts_count);
                break;
            case 6:
                hba hbaVar2 = (hba) this.b;
                z77 z77Var = (z77) this.c;
                if (z77Var != null && (facVar = z77Var.k) != null) {
                    facVar.reqId = 0;
                    if (facVar.send_state == 3) {
                        facVar.send_state = 0;
                        hbaVar2.getNotificationCenter().k(52, Long.valueOf(z77.E0(z77Var.k)), zo6.t(z77Var));
                        break;
                    }
                }
                break;
            case 7:
                yaa yaaVar = (yaa) this.b;
                String str2 = (String) this.c;
                zaa zaaVar = (zaa) yaaVar.b;
                HashSet hashSet = zaaVar.c;
                hashSet.remove(str2);
                hba hbaVar3 = zaaVar.q;
                hbaVar3.getNotificationCenter().k(ws7.x1, Long.valueOf(zaaVar.j));
                if (hashSet.isEmpty()) {
                    nfe nfeVar = new nfe();
                    nfeVar.peer = zaaVar.g;
                    nfeVar.import_id = zaaVar.k;
                    hbaVar3.getConnectionsManager().sendRequest(nfeVar, new yaa(zaaVar, nfeVar, b4));
                    break;
                }
                break;
            case 8:
                cba cbaVar = (cba) this.b;
                String str3 = (String) this.c;
                HashMap hashMap = cbaVar.a;
                hashMap.remove(str3);
                cbaVar.o.getNotificationCenter().k(ws7.y1, cbaVar.e);
                if (hashMap.isEmpty()) {
                    cbaVar.b();
                    break;
                }
                break;
            case 9:
                pba pbaVar = (pba) this.b;
                wu1 wu1Var = (wu1) this.c;
                if (wu1Var != null) {
                    wu1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    pbaVar.dismiss();
                    break;
                }
                break;
            case 10:
                ((WindowManager) this.c).removeView(((pba) this.b).C);
                break;
            case 11:
                ((yba) this.b).i((Bitmap) this.c);
                break;
            case 12:
                jfa jfaVar = (jfa) this.b;
                pm.g((String) this.c);
                j41.b0(jfaVar).k(false).j();
                break;
            case 13:
                ((jfa) this.b).n0((mkb) this.c);
                break;
            case 14:
                bia biaVar = (bia) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    biaVar.e2 = (qxb) tLObject2;
                    biaVar.R0();
                    if (biaVar.g2) {
                        biaVar.A0();
                    }
                }
                biaVar.f2 = false;
                break;
            case 15:
                wka wkaVar = (wka) this.b;
                yi8 yi8Var = (yi8) this.c;
                wkaVar.H = null;
                wkaVar.I = null;
                yi8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new bt8((Object) yi8Var, (byte) 25)).start();
                break;
            case 16:
                c0b c0bVar = (c0b) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                c0bVar.e = !c0bVar.e;
                runnableArr[0].run();
                c0bVar.k(true);
                break;
            case 17:
                tla tlaVar = (tla) this.b;
                m8b m8bVar = (m8b) this.c;
                uja ujaVar = tlaVar.P;
                if (ujaVar != null) {
                    int i2 = m8bVar.a;
                    ujaVar.b.f(i2, ujaVar.d.i(i2));
                    break;
                }
                break;
            case 18:
                j41.b0(((mka) this.b).f.k1).Q(R.raw.contact_check, 36, rf6.a0(null, null, 2131742145, ((iqb) this.c).title)).k(true);
                break;
            case 19:
                xka xkaVar = (xka) this.b;
                String str4 = (String) this.c;
                if (!xkaVar.w.i1[xkaVar.r].a.isEmpty() && ((b = xkaVar.r) == 1 || b == 4)) {
                    z77 z77Var2 = (z77) c50.g(1, xkaVar.w.i1[b].a);
                    int j1 = z77Var2.j1();
                    long E0 = z77.E0(z77Var2.k);
                    tla tlaVar2 = xkaVar.w;
                    xkaVar.F(j1, E0, tlaVar2.c1 == tlaVar2.k1.getUserConfig().e() ? z77Var2.X1() : 0L, str4);
                } else if (xkaVar.r == 3) {
                    tla tlaVar3 = xkaVar.w;
                    xkaVar.F(0, tlaVar3.c1, tlaVar3.d, str4);
                }
                byte b5 = xkaVar.r;
                if (b5 == 1 || b5 == 4) {
                    ArrayList arrayList4 = new ArrayList(xkaVar.w.i1[xkaVar.r].a);
                    xkaVar.s++;
                    Utilities.g.b(new lea((Object) xkaVar, (Object) str4, (Object) arrayList4, (byte) 7));
                    break;
                }
                break;
            case 20:
                xka xkaVar2 = (xka) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                tla tlaVar4 = xkaVar2.w;
                boolean z2 = tlaVar4.M0;
                wka[] wkaVarArr = tlaVar4.b0;
                if (z2) {
                    xkaVar2.s--;
                    int b6 = xkaVar2.b();
                    xkaVar2.d = arrayList5;
                    int b7 = xkaVar2.b();
                    if (xkaVar2.s == 0 || b7 != 0) {
                        tlaVar4.E1(false);
                    }
                    for (int i3 = 0; i3 < wkaVarArr.length; i3++) {
                        wka wkaVar2 = wkaVarArr[i3];
                        if (wkaVar2.y == xkaVar2.r) {
                            if (xkaVar2.s == 0 && b7 == 0) {
                                wkaVar2.r.d.setText(rf6.M0(2131747703, "NoResult"));
                                wkaVarArr[i3].r.f.setVisibility(8);
                                wkaVarArr[i3].r.e(false, true);
                            } else if (b6 == 0) {
                                tlaVar4.j(wkaVar2.h, 0, null);
                            }
                        }
                    }
                    xkaVar2.f();
                    break;
                }
                break;
            case 21:
                ((hoa) this.b).c(((d7d) this.c).state, "update");
                break;
            case 22:
                hoa hoaVar = (hoa) this.b;
                yjf yjfVar = (yjf) this.c;
                if (hoaVar.r()) {
                    hoaVar.V = true;
                    long d = hoaVar.d("recovery", true);
                    if (d == 0) {
                        hoaVar.l(2, yjfVar);
                        break;
                    } else {
                        hoaVar.K = d;
                        hoaVar.L = new foa(hoaVar, yjfVar, d, false);
                        break;
                    }
                } else {
                    pm.h3(new ap0(yjfVar, (byte) 13));
                    break;
                }
            case 23:
                ((li9) this.b).a((String) this.c);
                break;
            case 24:
                ((mw1) this.b).a((Boolean) this.c);
                break;
            case 25:
                hoa hoaVar2 = (hoa) this.b;
                coa coaVar = (coa) this.c;
                boolean z3 = coaVar != null;
                if (!hoaVar2.H || z3) {
                    hoaVar2.H = true;
                    hoaVar2.getConnectionsManager().sendRequest(new ewd((byte) 10), new vj1(hoaVar2, z3, coaVar, b2), 2);
                    break;
                }
            case 26:
                ((mpa) ((hh2) this.b).c).d.d((kmf) this.c);
                break;
            case 27:
                zra zraVar = (zra) this.b;
                DictationAsr.F0(zraVar.a, (String) this.c);
                zraVar.f();
                break;
            case 28:
                asa asaVar = (asa) this.b;
                zra zraVar2 = (zra) this.c;
                View view = zraVar2.y0;
                View view2 = asaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    d05 d05Var = new d05(asaVar.getParentActivity(), view, asaVar.getResourceProvider(), new uv9(asaVar, b2));
                    d05Var.i(ws7.w3);
                    d05Var.n = pm.M(292.0f);
                    d05Var.O = 0;
                    d05Var.e0 = true;
                    int u0 = ave.u0(ave.A6, asaVar.getResourceProvider());
                    String M0 = DictationAsr.M0(zraVar2.L, zraVar2.a);
                    for (String str5 : zraVar2.x0) {
                        d05Var.a(new m7(asaVar.getParentActivity(), xo3.S(str5), null, u0, str5.equals(M0)), 44, new s2a((Object) zraVar2, (Object) str5, (byte) 27));
                    }
                    d05Var.setFocusableInTouchMode(true);
                    d05Var.setOnKeyListener(new cy1(d05Var, b3));
                    viewGroup.addView(d05Var, new FrameLayout.LayoutParams(-1, -1));
                    d05Var.requestFocus();
                    d05Var.g();
                    break;
                }
                break;
            default:
                e eVar2 = (e) this.b;
                new vta(eVar2.getContext(), eVar2.getCurrentAccount(), eVar2.getResourceProvider(), (x0) this.c).show();
                break;
        }
    }

    public /* synthetic */ s2a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

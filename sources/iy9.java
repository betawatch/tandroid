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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iy9(lda ldaVar, TLObject tLObject, Context context) {
        this.a = (byte) 14;
        this.b = ldaVar;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a9c a9cVar;
        byte b;
        byte b2 = 15;
        byte b3 = 4;
        byte b4 = 2;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                ((jy9) this.b).sendAccessibilityEvent((View) this.c, 4);
                break;
            case 1:
                d1a d1aVar = (d1a) this.b;
                e eVar = (e) this.c;
                d1aVar.u(null, false, false);
                eVar.presentFragment(new StickersActivity(5, d1aVar.P0));
                t0a t0aVar = d1aVar.Y1;
                if (t0aVar != null) {
                    t0aVar.run();
                    break;
                }
                break;
            case 2:
                h1a h1aVar = (h1a) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = h1aVar.W1;
                h1aVar.o2 = false;
                h1aVar.n2 = false;
                if (tLObject instanceof und) {
                    und undVar = (und) tLObject;
                    rd7.w1(h1aVar.a).o4(undVar.users, false);
                    rd7.w1(h1aVar.a).h4(undVar.chats, false);
                    ArrayList<a9c> arrayList2 = undVar.messages;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        a9c a9cVar2 = arrayList2.get(i);
                        i++;
                        arrayList.add(new n57(h1aVar.a, a9cVar2, false, true));
                    }
                    if ((undVar instanceof ynd) && arrayList.size() < undVar.count) {
                        z = true;
                    }
                    h1aVar.m2 = z;
                    h1aVar.l2 = undVar.next_rate;
                } else {
                    h1aVar.m2 = false;
                    h1aVar.l2 = 0;
                }
                h1aVar.i2.O(true);
                break;
            case 3:
                h1a h1aVar2 = (h1a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                h1aVar2.D2 = false;
                h1aVar2.V1.addAll(arrayList3);
                h1aVar2.i2.O(true);
                break;
            case 4:
                w2a w2aVar = (w2a) this.b;
                String str = (String) this.c;
                w2aVar.f = null;
                i3a i3aVar = w2aVar.h;
                i3aVar.U = false;
                i3aVar.S.c = str.toLowerCase();
                i3aVar.e();
                break;
            case 5:
                u6a u6aVar = (u6a) this.b;
                o8d o8dVar = (o8d) this.c;
                u6aVar.getMessagesController().b4(o8dVar.pts, o8dVar.date, o8dVar.pts_count);
                break;
            case 6:
                u6a u6aVar2 = (u6a) this.b;
                n57 n57Var = (n57) this.c;
                if (n57Var != null && (a9cVar = n57Var.k) != null) {
                    a9cVar.reqId = 0;
                    if (a9cVar.send_state == 3) {
                        a9cVar.send_state = 0;
                        u6aVar2.getNotificationCenter().k(52, Long.valueOf(n57.E0(n57Var.k)), tm6.u(n57Var));
                        break;
                    }
                }
                break;
            case 7:
                m6a m6aVar = (m6a) this.b;
                String str2 = (String) this.c;
                n6a n6aVar = (n6a) m6aVar.b;
                HashSet hashSet = n6aVar.c;
                hashSet.remove(str2);
                u6a u6aVar3 = n6aVar.q;
                u6aVar3.getNotificationCenter().k(jq7.x1, Long.valueOf(n6aVar.j));
                if (hashSet.isEmpty()) {
                    vfe vfeVar = new vfe();
                    vfeVar.peer = n6aVar.g;
                    vfeVar.import_id = n6aVar.k;
                    u6aVar3.getConnectionsManager().sendRequest(vfeVar, new m6a(n6aVar, vfeVar, b4));
                    break;
                }
                break;
            case 8:
                p6a p6aVar = (p6a) this.b;
                String str3 = (String) this.c;
                HashMap hashMap = p6aVar.a;
                hashMap.remove(str3);
                p6aVar.o.getNotificationCenter().k(jq7.y1, p6aVar.e);
                if (hashMap.isEmpty()) {
                    p6aVar.b();
                    break;
                }
                break;
            case 9:
                c7a c7aVar = (c7a) this.b;
                ku1 ku1Var = (ku1) this.c;
                if (ku1Var != null) {
                    ku1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    c7aVar.dismiss();
                    break;
                }
                break;
            case 10:
                ((WindowManager) this.c).removeView(((c7a) this.b).C);
                break;
            case 11:
                ((l7a) this.b).i((Bitmap) this.c);
                break;
            case 12:
                xaa xaaVar = (xaa) this.b;
                pm.g((String) this.c);
                d41.b0(xaaVar).k(false).j();
                break;
            case 13:
                ((xaa) this.b).m0((efb) this.c);
                break;
            case 14:
                lda ldaVar = (lda) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    ldaVar.e2 = (jvb) tLObject2;
                    ldaVar.R0();
                    if (ldaVar.g2) {
                        ldaVar.B0();
                    }
                }
                ldaVar.f2 = false;
                break;
            case 15:
                ega egaVar = (ega) this.b;
                eg8 eg8Var = (eg8) this.c;
                egaVar.H = null;
                egaVar.I = null;
                eg8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new yp8((Object) eg8Var, (byte) 25)).start();
                break;
            case 16:
                eva evaVar = (eva) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                evaVar.e = !evaVar.e;
                runnableArr[0].run();
                evaVar.k(true);
                break;
            case 17:
                yga ygaVar = (yga) this.b;
                h3b h3bVar = (h3b) this.c;
                efa efaVar = ygaVar.P;
                if (efaVar != null) {
                    int i2 = h3bVar.a;
                    efaVar.b.f(i2, efaVar.d.i(i2));
                    break;
                }
                break;
            case 18:
                d41.b0(((yga) ((ci1) this.b).h).k1).Q(R.raw.contact_check, 36, md6.a0(null, null, 2131742083, ((jlb) this.c).title)).k(true);
                break;
            case 19:
                fga fgaVar = (fga) this.b;
                String str4 = (String) this.c;
                if (!fgaVar.w.i1[fgaVar.r].a.isEmpty() && ((b = fgaVar.r) == 1 || b == 4)) {
                    n57 n57Var2 = (n57) b50.g(1, fgaVar.w.i1[b].a);
                    int j1 = n57Var2.j1();
                    long E0 = n57.E0(n57Var2.k);
                    yga ygaVar2 = fgaVar.w;
                    fgaVar.F(j1, E0, ygaVar2.c1 == ygaVar2.k1.getUserConfig().e() ? n57Var2.X1() : 0L, str4);
                } else if (fgaVar.r == 3) {
                    yga ygaVar3 = fgaVar.w;
                    fgaVar.F(0, ygaVar3.c1, ygaVar3.d, str4);
                }
                byte b5 = fgaVar.r;
                if (b5 == 1 || b5 == 4) {
                    ArrayList arrayList4 = new ArrayList(fgaVar.w.i1[fgaVar.r].a);
                    fgaVar.s++;
                    Utilities.g.b(new y9a((Object) fgaVar, (Object) str4, (Object) arrayList4, (byte) 7));
                    break;
                }
                break;
            case 20:
                fga fgaVar2 = (fga) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                yga ygaVar4 = fgaVar2.w;
                boolean z2 = ygaVar4.M0;
                ega[] egaVarArr = ygaVar4.b0;
                if (z2) {
                    fgaVar2.s--;
                    int b6 = fgaVar2.b();
                    fgaVar2.d = arrayList5;
                    int b7 = fgaVar2.b();
                    if (fgaVar2.s == 0 || b7 != 0) {
                        ygaVar4.E1(false);
                    }
                    for (int i3 = 0; i3 < egaVarArr.length; i3++) {
                        ega egaVar2 = egaVarArr[i3];
                        if (egaVar2.y == fgaVar2.r) {
                            if (fgaVar2.s == 0 && b7 == 0) {
                                egaVar2.r.d.setText(md6.M0(2131747703, "NoResult"));
                                egaVarArr[i3].r.f.setVisibility(8);
                                egaVarArr[i3].r.e(false, true);
                            } else if (b6 == 0) {
                                ygaVar4.j(egaVar2.h, 0, null);
                            }
                        }
                    }
                    fgaVar2.f();
                    break;
                }
                break;
            case 21:
                ((lja) this.b).c(((h7d) this.c).state, "update");
                break;
            case 22:
                lja ljaVar = (lja) this.b;
                xjf xjfVar = (xjf) this.c;
                if (ljaVar.r()) {
                    ljaVar.V = true;
                    long d = ljaVar.d("recovery", true);
                    if (d == 0) {
                        ljaVar.l(2, xjfVar);
                        break;
                    } else {
                        ljaVar.K = d;
                        ljaVar.L = new jja(ljaVar, xjfVar, d, false);
                        break;
                    }
                } else {
                    pm.h3(new xo0(xjfVar, (byte) 13));
                    break;
                }
            case 23:
                ((qe9) this.b).a((String) this.c);
                break;
            case 24:
                ((aw1) this.b).a((Boolean) this.c);
                break;
            case 25:
                lja ljaVar2 = (lja) this.b;
                gja gjaVar = (gja) this.c;
                boolean z3 = gjaVar != null;
                if (!ljaVar2.H || z3) {
                    ljaVar2.H = true;
                    ljaVar2.getConnectionsManager().sendRequest(new jwd((byte) 10), new oj1(ljaVar2, z3, gjaVar, b2), 2);
                    break;
                }
            case 26:
                ((pka) ((mg2) this.b).c).d.d((kmf) this.c);
                break;
            case 27:
                dna dnaVar = (dna) this.b;
                DictationAsr.D0(dnaVar.a, (String) this.c);
                dnaVar.f();
                break;
            case 28:
                ena enaVar = (ena) this.b;
                dna dnaVar2 = (dna) this.c;
                View view = dnaVar2.y0;
                View view2 = enaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    iy4 iy4Var = new iy4(enaVar.getParentActivity(), view, enaVar.getResourceProvider(), new mr9(enaVar, b2));
                    iy4Var.i(jq7.w3);
                    iy4Var.n = pm.M(292.0f);
                    iy4Var.O = 0;
                    iy4Var.e0 = true;
                    int u0 = eve.u0(eve.A6, enaVar.getResourceProvider());
                    String K0 = DictationAsr.K0(dnaVar2.L, dnaVar2.a);
                    for (String str5 : dnaVar2.x0) {
                        iy4Var.a(new m7(enaVar.getParentActivity(), on3.S(str5), null, u0, str5.equals(K0)), 44, new iy9((Object) dnaVar2, (Object) str5, (byte) 27));
                    }
                    iy4Var.setFocusableInTouchMode(true);
                    iy4Var.setOnKeyListener(new px1(iy4Var, b3));
                    viewGroup.addView(iy4Var, new FrameLayout.LayoutParams(-1, -1));
                    iy4Var.requestFocus();
                    iy4Var.g();
                    break;
                }
                break;
            default:
                e eVar2 = (e) this.b;
                new zoa(eVar2.getContext(), eVar2.getCurrentAccount(), eVar2.getResourceProvider(), (x0) this.c).show();
                break;
        }
    }

    public /* synthetic */ iy9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ql3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ TLObject r;

    public /* synthetic */ ql3(ut6 ut6Var, TLObject tLObject, ArrayList arrayList, int i, xj6 xj6Var, uzc uzcVar, dld dldVar, int i2) {
        this.a = (byte) 2;
        this.b = ut6Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = xj6Var;
        this.f = uzcVar;
        this.r = dldVar;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        ArrayList arrayList = this.n;
        int i2 = this.d;
        TLObject tLObject = this.r;
        Object obj = this.f;
        Object obj2 = this.e;
        int i3 = this.c;
        TLObject tLObject2 = this.h;
        Object obj3 = this.b;
        int i4 = 0;
        switch (b) {
            case 0:
                uw9 uw9Var = (uw9) obj3;
                bvb bvbVar = (bvb) obj2;
                String str = (String) obj;
                uee ueeVar = (uee) tLObject;
                ul3 ul3Var = uw9Var.n0;
                ArrayList arrayList2 = uw9Var.M;
                ArrayList arrayList3 = uw9Var.L;
                int i5 = uw9Var.w0;
                if (i3 == uw9Var.T && (i2 <= 0 || i2 == uw9Var.h0)) {
                    uw9Var.H0--;
                    if (bvbVar == null) {
                        uw9Var.f0 = str;
                        und undVar = (und) tLObject2;
                        hg7.c0(i5).s1(undVar.users, undVar.chats, true, true);
                        rd7.w1(i5).o4(undVar.users, false);
                        rd7.w1(i5).h4(undVar.chats, false);
                        if (ueeVar.offset_id == 0) {
                            arrayList2.clear();
                        }
                        uw9Var.g0 = undVar.next_rate;
                        int i6 = 0;
                        while (i6 < undVar.messages.size()) {
                            a9c a9cVar = undVar.messages.get(i6);
                            int i7 = rd7.w1(i5).Z.get(n57.E0(a9cVar));
                            if (i7 == 0 || a9cVar.id > i7) {
                                n57 n57Var = (n57) arrayList.get(i6);
                                if (!arrayList3.isEmpty()) {
                                    for (int i8 = i4; i8 < arrayList3.size(); i8++) {
                                        n57 n57Var2 = (n57) arrayList3.get(i8);
                                        if (n57Var2 == null || n57Var == null || n57Var.j1() != n57Var2.j1() || n57.E0(n57Var.k) != n57.E0(n57Var2.k)) {
                                        }
                                    }
                                }
                                arrayList2.add(n57Var);
                                Integer num = (Integer) (a9cVar.out ? rd7.w1(i5).V : rd7.w1(i5).U).get(Long.valueOf(n57.E0(a9cVar)));
                                if (num != null) {
                                    a9cVar.unread = num.intValue() < a9cVar.id;
                                }
                            }
                            i6++;
                            i4 = 0;
                        }
                        uw9Var.R = true;
                        uw9Var.a0 = undVar.messages.size() != 20;
                        if (i2 > 0) {
                            uw9Var.k0 = i2;
                            if (uw9Var.j0 != i2) {
                                uw9Var.s.clear();
                            }
                            if (uw9Var.i0 != i2) {
                                ul3Var.b();
                            }
                        }
                        ul3Var.f(uw9Var.s, uw9Var.z0);
                        ki3 ki3Var = uw9Var.Y;
                        if (ki3Var != null) {
                            ki3Var.e(uw9Var.H0 > 0, true);
                            uw9Var.Y.c();
                        }
                        uw9Var.K0 = true;
                        uw9Var.L0 = true;
                        i = 0;
                        uw9Var.d = false;
                        rve rveVar = uw9Var.I0;
                        if (rveVar != null) {
                            ((TextView) rveVar.b).setText(md6.a0(null, null, 2131745279, uw9Var.d0));
                        }
                        uw9Var.f();
                        uw9Var.S = i;
                        break;
                    }
                }
                i = 0;
                uw9Var.S = i;
                break;
            case 1:
                uw9 uw9Var2 = (uw9) obj3;
                bvb bvbVar2 = (bvb) obj2;
                String str2 = (String) obj;
                ree reeVar = (ree) tLObject;
                ul3 ul3Var2 = uw9Var2.n0;
                ArrayList arrayList4 = uw9Var2.L;
                int i9 = uw9Var2.w0;
                if (i3 == uw9Var2.X && (i2 <= 0 || i2 == uw9Var2.h0)) {
                    uw9Var2.H0--;
                    if (bvbVar2 == null) {
                        uw9Var2.f0 = str2;
                        und undVar2 = (und) tLObject2;
                        hg7.c0(i9).s1(undVar2.users, undVar2.chats, true, true);
                        rd7.w1(i9).o4(undVar2.users, false);
                        rd7.w1(i9).h4(undVar2.chats, false);
                        if (reeVar.add_offset == 0) {
                            arrayList4.clear();
                        }
                        uw9Var2.g0 = undVar2.next_rate;
                        for (int i10 = 0; i10 < undVar2.messages.size(); i10++) {
                            a9c a9cVar2 = undVar2.messages.get(i10);
                            int i11 = rd7.w1(i9).Z.get(n57.E0(a9cVar2));
                            if (i11 == 0 || a9cVar2.id > i11) {
                                arrayList4.add((n57) arrayList.get(i10));
                            }
                        }
                        uw9Var2.R = true;
                        uw9Var2.b0 = undVar2.messages.size() != 20;
                        if (i2 > 0) {
                            uw9Var2.k0 = i2;
                            if (uw9Var2.j0 != i2) {
                                uw9Var2.s.clear();
                            }
                            if (uw9Var2.i0 != i2) {
                                ul3Var2.b();
                            }
                        }
                        ul3Var2.f(uw9Var2.s, uw9Var2.z0);
                        ki3 ki3Var2 = uw9Var2.Y;
                        if (ki3Var2 != null) {
                            ki3Var2.e(uw9Var2.H0 > 0, true);
                            uw9Var2.Y.c();
                        }
                        uw9Var2.f();
                    }
                }
                uw9Var2.U = 0;
                break;
            default:
                ut6 ut6Var = (ut6) obj3;
                xj6 xj6Var = (xj6) obj2;
                dld dldVar = (dld) tLObject;
                jpd jpdVar = (jpd) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, jpdVar);
                xj6Var.k(((uzc) obj).id, jpdVar);
                if (xj6Var.m() == dldVar.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    ut6Var.C1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), dldVar.hash2, null);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ql3(uw9 uw9Var, int i, int i2, bvb bvbVar, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = uw9Var;
        this.c = i;
        this.d = i2;
        this.e = bvbVar;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}

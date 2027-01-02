// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ jf1(kf1 kf1Var, String str, TLObject tLObject, int i, boolean z, bvb bvbVar, wad wadVar, boolean z2) {
        this.e = kf1Var;
        this.f = str;
        this.h = tLObject;
        this.d = i;
        this.b = z;
        this.n = bvbVar;
        this.r = wadVar;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        TLObject tLObject = this.h;
        Serializable serializable = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                kf1 kf1Var = (kf1) obj3;
                bvb bvbVar = (bvb) obj2;
                wad wadVar = (wad) obj;
                sf1 sf1Var = (sf1) kf1Var.b;
                ArrayList arrayList = sf1Var.x;
                ArrayList arrayList2 = sf1Var.w;
                arrayList.remove((String) serializable);
                boolean b2 = dja.b(xfb.b, tLObject);
                int i2 = this.d;
                boolean z = this.b;
                wad wadVar2 = null;
                if (b2) {
                    sf1Var.v0(i2, z, false);
                } else {
                    boolean z2 = this.c;
                    if (bvbVar == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(bvbVar.text)) {
                        sf1Var.w0(wadVar, z2, true);
                    } else {
                        wadVar.active = z;
                        sf1Var.v0(i2, z, false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sf1Var.getResourceProvider(), sf1Var.getParentActivity());
                        String M0 = md6.M0(2131743023, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = md6.M0(2131743024, null);
                        alertDialog$Builder.j(md6.M0(2131747363, null), new mi((Object) kf1Var, (Object) wadVar, z2, (byte) 4));
                        alertDialog$Builder.o();
                    }
                }
                i = ((e) sf1Var).currentAccount;
                w8d b22 = rd7.w1(i).b2(Long.valueOf(sf1Var.l0()));
                sf1Var.getMessagesController().N5(wadVar.username, b22, wadVar.active);
                if (sf1Var.y != 0 && arrayList2 != null) {
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (((wad) obj4).active) {
                            break;
                        }
                    }
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj5 = arrayList2.get(i4);
                            i4++;
                            wad wadVar3 = (wad) obj5;
                            if (wadVar3.editable) {
                                wadVar2 = wadVar3;
                            }
                        }
                    }
                    if (wadVar2 != null) {
                        sf1Var.w0(wadVar2, true, false);
                        sf1Var.getMessagesController().N5(wadVar2.username, b22, wadVar2.active);
                        break;
                    }
                }
                break;
            default:
                u6a u6aVar = (u6a) obj3;
                hg7 messagesStorage = u6aVar.getMessagesStorage();
                boolean z3 = this.b;
                messagesStorage.p1((ArrayList) serializable, true, false, false, 0, false, !z3 ? 1 : 0, 0L);
                pm.h3(new in7(u6aVar, this.c, (a9c) tLObject, (ArrayList) obj2, z3, (ArrayList) obj, this.d));
                break;
        }
    }

    public /* synthetic */ jf1(u6a u6aVar, ArrayList arrayList, boolean z, boolean z2, a9c a9cVar, ArrayList arrayList2, ArrayList arrayList3, int i) {
        this.e = u6aVar;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = a9cVar;
        this.n = arrayList2;
        this.r = arrayList3;
        this.d = i;
    }
}

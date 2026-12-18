// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ds9 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it9 b;

    public /* synthetic */ ds9(it9 it9Var, byte b) {
        this.a = b;
        this.b = it9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013c  */
    @Override // yvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        int n0;
        ksc kscVar;
        ys9 ys9Var;
        boolean z2;
        HashSet hashSet;
        boolean z3;
        HashSet hashSet2;
        boolean z4;
        byte b = this.a;
        Long l = null;
        it9 it9Var = this.b;
        switch (b) {
            case 0:
                int i = 0;
                HashSet hashSet3 = (HashSet) obj;
                ys9 ys9Var2 = it9Var.d;
                if (!hashSet3.equals(it9Var.E0())) {
                    it9Var.P = null;
                    it9Var.R = null;
                    ys9Var2.l.clear();
                    if (!hashSet3.isEmpty()) {
                        ArrayList arrayList = ys9Var2.h;
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj2;
                            TLRPC.Document document = stargiftattributemodel.document;
                            if (document != null && !hashSet3.contains(Long.valueOf(document.id))) {
                                ys9Var2.l.add(Long.valueOf(stargiftattributemodel.document.id));
                            }
                        }
                    }
                    ys9Var2.r();
                    it9Var.L0();
                    break;
                }
                break;
            case 1:
                it9Var.s0((HashSet) obj);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ys9 ys9Var3 = it9Var.d;
                if (!it9Var.S) {
                    e29 e29Var = it9Var.R;
                    if (e29Var != null) {
                        boolean z5 = ys9Var3.z;
                        ArrayList arrayList2 = ys9Var3.j;
                        ArrayList arrayList3 = ys9Var3.i;
                        ArrayList arrayList4 = ys9Var3.h;
                        if (!z5 && (!arrayList4.isEmpty() || !arrayList3.isEmpty() || !arrayList2.isEmpty())) {
                            it9Var.R = null;
                            if (!ys9Var3.m()) {
                                HashSet hashSet4 = (HashSet) e29Var.b;
                                HashSet hashSet5 = ys9Var3.l;
                                if (!hashSet4.isEmpty()) {
                                    ArrayList arrayList5 = new ArrayList();
                                    int size2 = arrayList4.size();
                                    boolean z6 = false;
                                    int i2 = 0;
                                    while (i2 < size2) {
                                        Object obj3 = arrayList4.get(i2);
                                        i2++;
                                        TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) obj3;
                                        TLRPC.Document document2 = stargiftattributemodel2.document;
                                        ys9 ys9Var4 = ys9Var3;
                                        if (document2 != null) {
                                            l = Long.valueOf(document2.id);
                                        }
                                        if (l != null) {
                                            String str = stargiftattributemodel2.name;
                                            if (str == null || !hashSet4.contains(it9.t0(str))) {
                                                arrayList5.add(l);
                                            } else {
                                                z6 = true;
                                            }
                                        }
                                        ys9Var3 = ys9Var4;
                                        l = null;
                                    }
                                    ys9Var = ys9Var3;
                                    if (z6) {
                                        hashSet5.clear();
                                        hashSet5.addAll(arrayList5);
                                        z2 = true;
                                        hashSet = (HashSet) e29Var.c;
                                        ys9Var3 = ys9Var;
                                        HashSet hashSet6 = ys9Var3.m;
                                        if (!hashSet.isEmpty()) {
                                            ArrayList arrayList6 = new ArrayList();
                                            int size3 = arrayList3.size();
                                            boolean z7 = false;
                                            int i3 = 0;
                                            while (i3 < size3) {
                                                Object obj4 = arrayList3.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                Integer valueOf = Integer.valueOf(stargiftattributebackdrop.backdrop_id);
                                                String str2 = stargiftattributebackdrop.name;
                                                if (str2 == null || !hashSet.contains(it9.t0(str2))) {
                                                    arrayList6.add(valueOf);
                                                } else {
                                                    z7 = true;
                                                }
                                            }
                                            if (z7) {
                                                hashSet6.clear();
                                                hashSet6.addAll(arrayList6);
                                                z3 = true;
                                                boolean z8 = z2 | z3;
                                                hashSet2 = (HashSet) e29Var.d;
                                                HashSet hashSet7 = ys9Var3.n;
                                                if (!hashSet2.isEmpty()) {
                                                    ArrayList arrayList7 = new ArrayList();
                                                    int size4 = arrayList2.size();
                                                    boolean z9 = false;
                                                    int i4 = 0;
                                                    while (i4 < size4) {
                                                        Object obj5 = arrayList2.get(i4);
                                                        i4++;
                                                        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                        TLRPC.Document document3 = stargiftattributepattern.document;
                                                        Long valueOf2 = document3 == null ? null : Long.valueOf(document3.id);
                                                        if (valueOf2 != null) {
                                                            String str3 = stargiftattributepattern.name;
                                                            if (str3 == null || !hashSet2.contains(it9.t0(str3))) {
                                                                arrayList7.add(valueOf2);
                                                            } else {
                                                                z9 = true;
                                                            }
                                                        }
                                                    }
                                                    if (z9) {
                                                        hashSet7.clear();
                                                        hashSet7.addAll(arrayList7);
                                                        z4 = true;
                                                        z = z8 | z4;
                                                        if (z) {
                                                            ys9Var3.r();
                                                        }
                                                        if (!z) {
                                                            it9Var.L0();
                                                            break;
                                                        } else {
                                                            TL_stars.StarGiftAttribute starGiftAttribute = it9Var.P;
                                                            if (starGiftAttribute != null && !ys9Var3.z) {
                                                                it9Var.P = null;
                                                                if (!ys9Var3.m() && ys9Var3.k(it9Var.Q) && it9Var.h0(starGiftAttribute)) {
                                                                    it9Var.L0();
                                                                    break;
                                                                }
                                                            }
                                                            za zaVar = it9Var.h;
                                                            if (zaVar != null && (kscVar = zaVar.k3) != null) {
                                                                kscVar.O(true);
                                                                if (booleanValue) {
                                                                    it9Var.h.B0(0);
                                                                }
                                                            }
                                                            it9Var.L0();
                                                            if (it9Var.M != null && (n0 = it9Var.n0()) != it9Var.N) {
                                                                it9Var.N = n0;
                                                                it9Var.M.run();
                                                            }
                                                            if (it9Var.h != null && it9Var.q0()) {
                                                                ys9Var3.q(false);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                z4 = false;
                                                z = z8 | z4;
                                                if (z) {
                                                }
                                                if (!z) {
                                                }
                                            }
                                        }
                                        z3 = false;
                                        boolean z82 = z2 | z3;
                                        hashSet2 = (HashSet) e29Var.d;
                                        HashSet hashSet72 = ys9Var3.n;
                                        if (!hashSet2.isEmpty()) {
                                        }
                                        z4 = false;
                                        z = z82 | z4;
                                        if (z) {
                                        }
                                        if (!z) {
                                        }
                                    }
                                    z2 = false;
                                    hashSet = (HashSet) e29Var.c;
                                    ys9Var3 = ys9Var;
                                    HashSet hashSet62 = ys9Var3.m;
                                    if (!hashSet.isEmpty()) {
                                    }
                                    z3 = false;
                                    boolean z822 = z2 | z3;
                                    hashSet2 = (HashSet) e29Var.d;
                                    HashSet hashSet722 = ys9Var3.n;
                                    if (!hashSet2.isEmpty()) {
                                    }
                                    z4 = false;
                                    z = z822 | z4;
                                    if (z) {
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ys9Var = ys9Var3;
                            z2 = false;
                            hashSet = (HashSet) e29Var.c;
                            ys9Var3 = ys9Var;
                            HashSet hashSet622 = ys9Var3.m;
                            if (!hashSet.isEmpty()) {
                            }
                            z3 = false;
                            boolean z8222 = z2 | z3;
                            hashSet2 = (HashSet) e29Var.d;
                            HashSet hashSet7222 = ys9Var3.n;
                            if (!hashSet2.isEmpty()) {
                            }
                            z4 = false;
                            z = z8222 | z4;
                            if (z) {
                            }
                            if (!z) {
                            }
                        }
                    }
                    z = false;
                    if (!z) {
                    }
                }
                break;
        }
    }
}

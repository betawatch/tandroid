// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn9 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ho9 b;

    public /* synthetic */ bn9(ho9 ho9Var, byte b) {
        this.a = b;
        this.b = ho9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013c  */
    @Override // cqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        int g0;
        jmc jmcVar;
        wn9 wn9Var;
        boolean z2;
        HashSet hashSet;
        boolean z3;
        HashSet hashSet2;
        boolean z4;
        byte b = this.a;
        Long l = null;
        ho9 ho9Var = this.b;
        switch (b) {
            case 0:
                int i = 0;
                HashSet hashSet3 = (HashSet) obj;
                wn9 wn9Var2 = ho9Var.d;
                if (!hashSet3.equals(ho9Var.x0())) {
                    ho9Var.M = null;
                    ho9Var.O = null;
                    wn9Var2.l.clear();
                    if (!hashSet3.isEmpty()) {
                        ArrayList arrayList = wn9Var2.h;
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj2;
                            TLRPC.Document document = stargiftattributemodel.document;
                            if (document != null && !hashSet3.contains(Long.valueOf(document.id))) {
                                wn9Var2.l.add(Long.valueOf(stargiftattributemodel.document.id));
                            }
                        }
                    }
                    wn9Var2.r();
                    ho9Var.E0();
                    break;
                }
                break;
            case 1:
                ho9Var.l0((HashSet) obj);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                wn9 wn9Var3 = ho9Var.d;
                if (!ho9Var.P) {
                    on9 on9Var = ho9Var.O;
                    if (on9Var != null) {
                        boolean z5 = wn9Var3.z;
                        ArrayList arrayList2 = wn9Var3.j;
                        ArrayList arrayList3 = wn9Var3.i;
                        ArrayList arrayList4 = wn9Var3.h;
                        if (!z5 && (!arrayList4.isEmpty() || !arrayList3.isEmpty() || !arrayList2.isEmpty())) {
                            ho9Var.O = null;
                            if (!wn9Var3.m()) {
                                HashSet hashSet4 = (HashSet) on9Var.b;
                                HashSet hashSet5 = wn9Var3.l;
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
                                        wn9 wn9Var4 = wn9Var3;
                                        if (document2 != null) {
                                            l = Long.valueOf(document2.id);
                                        }
                                        if (l != null) {
                                            String str = stargiftattributemodel2.name;
                                            if (str == null || !hashSet4.contains(ho9.m0(str))) {
                                                arrayList5.add(l);
                                            } else {
                                                z6 = true;
                                            }
                                        }
                                        wn9Var3 = wn9Var4;
                                        l = null;
                                    }
                                    wn9Var = wn9Var3;
                                    if (z6) {
                                        hashSet5.clear();
                                        hashSet5.addAll(arrayList5);
                                        z2 = true;
                                        hashSet = (HashSet) on9Var.c;
                                        wn9Var3 = wn9Var;
                                        HashSet hashSet6 = wn9Var3.m;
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
                                                if (str2 == null || !hashSet.contains(ho9.m0(str2))) {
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
                                                hashSet2 = (HashSet) on9Var.d;
                                                HashSet hashSet7 = wn9Var3.n;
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
                                                            if (str3 == null || !hashSet2.contains(ho9.m0(str3))) {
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
                                                            wn9Var3.r();
                                                        }
                                                        if (!z) {
                                                            ho9Var.E0();
                                                            break;
                                                        } else {
                                                            TL_stars.StarGiftAttribute starGiftAttribute = ho9Var.M;
                                                            if (starGiftAttribute != null && !wn9Var3.z) {
                                                                ho9Var.M = null;
                                                                if (!wn9Var3.m() && wn9Var3.k(ho9Var.N) && ho9Var.a0(starGiftAttribute)) {
                                                                    ho9Var.E0();
                                                                    break;
                                                                }
                                                            }
                                                            za zaVar = ho9Var.h;
                                                            if (zaVar != null && (jmcVar = zaVar.g3) != null) {
                                                                jmcVar.O(true);
                                                                if (booleanValue) {
                                                                    ho9Var.h.B0(0);
                                                                }
                                                            }
                                                            ho9Var.E0();
                                                            if (ho9Var.J != null && (g0 = ho9Var.g0()) != ho9Var.K) {
                                                                ho9Var.K = g0;
                                                                ho9Var.J.run();
                                                            }
                                                            if (ho9Var.h != null && ho9Var.j0()) {
                                                                wn9Var3.q(false);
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
                                        hashSet2 = (HashSet) on9Var.d;
                                        HashSet hashSet72 = wn9Var3.n;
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
                                    hashSet = (HashSet) on9Var.c;
                                    wn9Var3 = wn9Var;
                                    HashSet hashSet62 = wn9Var3.m;
                                    if (!hashSet.isEmpty()) {
                                    }
                                    z3 = false;
                                    boolean z822 = z2 | z3;
                                    hashSet2 = (HashSet) on9Var.d;
                                    HashSet hashSet722 = wn9Var3.n;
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
                            wn9Var = wn9Var3;
                            z2 = false;
                            hashSet = (HashSet) on9Var.c;
                            wn9Var3 = wn9Var;
                            HashSet hashSet622 = wn9Var3.m;
                            if (!hashSet.isEmpty()) {
                            }
                            z3 = false;
                            boolean z8222 = z2 | z3;
                            hashSet2 = (HashSet) on9Var.d;
                            HashSet hashSet7222 = wn9Var3.n;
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

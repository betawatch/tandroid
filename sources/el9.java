// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class el9 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hm9 b;

    public /* synthetic */ el9(hm9 hm9Var, byte b) {
        this.a = b;
        this.b = hm9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013c  */
    @Override // xmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        int g0;
        rjc rjcVar;
        xl9 xl9Var;
        boolean z2;
        HashSet hashSet;
        boolean z3;
        HashSet hashSet2;
        boolean z4;
        byte b = this.a;
        Long l = null;
        hm9 hm9Var = this.b;
        switch (b) {
            case 0:
                int i = 0;
                HashSet hashSet3 = (HashSet) obj;
                xl9 xl9Var2 = hm9Var.d;
                if (!hashSet3.equals(hm9Var.v0())) {
                    hm9Var.M = null;
                    hm9Var.O = null;
                    xl9Var2.k.clear();
                    if (!hashSet3.isEmpty()) {
                        ArrayList arrayList = xl9Var2.g;
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj2;
                            TLRPC.Document document = stargiftattributemodel.document;
                            if (document != null && !hashSet3.contains(Long.valueOf(document.id))) {
                                xl9Var2.k.add(Long.valueOf(stargiftattributemodel.document.id));
                            }
                        }
                    }
                    xl9Var2.r();
                    hm9Var.B0();
                    break;
                }
                break;
            case 1:
                hm9Var.l0((HashSet) obj);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                xl9 xl9Var3 = hm9Var.d;
                if (!hm9Var.P) {
                    lp3 lp3Var = hm9Var.O;
                    if (lp3Var != null) {
                        boolean z5 = xl9Var3.y;
                        ArrayList arrayList2 = xl9Var3.i;
                        ArrayList arrayList3 = xl9Var3.h;
                        ArrayList arrayList4 = xl9Var3.g;
                        if (!z5 && (!arrayList4.isEmpty() || !arrayList3.isEmpty() || !arrayList2.isEmpty())) {
                            hm9Var.O = null;
                            if (!xl9Var3.m()) {
                                HashSet hashSet4 = (HashSet) lp3Var.b;
                                HashSet hashSet5 = xl9Var3.k;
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
                                        xl9 xl9Var4 = xl9Var3;
                                        if (document2 != null) {
                                            l = Long.valueOf(document2.id);
                                        }
                                        if (l != null) {
                                            String str = stargiftattributemodel2.name;
                                            if (str == null || !hashSet4.contains(hm9.m0(str))) {
                                                arrayList5.add(l);
                                            } else {
                                                z6 = true;
                                            }
                                        }
                                        xl9Var3 = xl9Var4;
                                        l = null;
                                    }
                                    xl9Var = xl9Var3;
                                    if (z6) {
                                        hashSet5.clear();
                                        hashSet5.addAll(arrayList5);
                                        z2 = true;
                                        hashSet = (HashSet) lp3Var.c;
                                        xl9Var3 = xl9Var;
                                        HashSet hashSet6 = xl9Var3.l;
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
                                                if (str2 == null || !hashSet.contains(hm9.m0(str2))) {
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
                                                hashSet2 = (HashSet) lp3Var.d;
                                                HashSet hashSet7 = xl9Var3.m;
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
                                                            if (str3 == null || !hashSet2.contains(hm9.m0(str3))) {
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
                                                            xl9Var3.r();
                                                        }
                                                        if (!z) {
                                                            hm9Var.B0();
                                                            break;
                                                        } else {
                                                            TL_stars.StarGiftAttribute starGiftAttribute = hm9Var.M;
                                                            if (starGiftAttribute != null && !xl9Var3.y) {
                                                                hm9Var.M = null;
                                                                if (!xl9Var3.m() && xl9Var3.k(hm9Var.N) && hm9Var.b0(starGiftAttribute)) {
                                                                    hm9Var.B0();
                                                                    break;
                                                                }
                                                            }
                                                            za zaVar = hm9Var.h;
                                                            if (zaVar != null && (rjcVar = zaVar.h3) != null) {
                                                                rjcVar.O(true);
                                                                if (booleanValue) {
                                                                    hm9Var.h.A0(0);
                                                                }
                                                            }
                                                            hm9Var.B0();
                                                            if (hm9Var.J != null && (g0 = hm9Var.g0()) != hm9Var.K) {
                                                                hm9Var.K = g0;
                                                                hm9Var.J.run();
                                                            }
                                                            if (hm9Var.h != null && hm9Var.j0()) {
                                                                xl9Var3.q(false);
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
                                        hashSet2 = (HashSet) lp3Var.d;
                                        HashSet hashSet72 = xl9Var3.m;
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
                                    hashSet = (HashSet) lp3Var.c;
                                    xl9Var3 = xl9Var;
                                    HashSet hashSet62 = xl9Var3.l;
                                    if (!hashSet.isEmpty()) {
                                    }
                                    z3 = false;
                                    boolean z822 = z2 | z3;
                                    hashSet2 = (HashSet) lp3Var.d;
                                    HashSet hashSet722 = xl9Var3.m;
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
                            xl9Var = xl9Var3;
                            z2 = false;
                            hashSet = (HashSet) lp3Var.c;
                            xl9Var3 = xl9Var;
                            HashSet hashSet622 = xl9Var3.l;
                            if (!hashSet.isEmpty()) {
                            }
                            z3 = false;
                            boolean z8222 = z2 | z3;
                            hashSet2 = (HashSet) lp3Var.d;
                            HashSet hashSet7222 = xl9Var3.m;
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

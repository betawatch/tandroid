// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class os9 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt9 b;

    public /* synthetic */ os9(vt9 vt9Var, byte b) {
        this.a = b;
        this.b = vt9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0153  */
    @Override // ege
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        boolean z2;
        int m0;
        kt9 kt9Var;
        boolean z3;
        HashSet hashSet;
        boolean z4;
        HashSet hashSet2;
        boolean z5;
        byte b = this.a;
        Long l = null;
        vt9 vt9Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                kt9 kt9Var2 = vt9Var.d;
                if (!vt9Var.S) {
                    sg8 sg8Var = vt9Var.Q;
                    if (sg8Var != null) {
                        boolean z6 = kt9Var2.z;
                        ArrayList arrayList = kt9Var2.j;
                        ArrayList arrayList2 = kt9Var2.i;
                        ArrayList arrayList3 = kt9Var2.h;
                        if (!z6 && (!arrayList3.isEmpty() || !arrayList2.isEmpty() || !arrayList.isEmpty())) {
                            vt9Var.Q = null;
                            if (!kt9Var2.m()) {
                                HashSet hashSet3 = (HashSet) sg8Var.b;
                                HashSet hashSet4 = kt9Var2.l;
                                if (!hashSet3.isEmpty()) {
                                    ArrayList arrayList4 = new ArrayList();
                                    int size = arrayList3.size();
                                    boolean z7 = false;
                                    int i = 0;
                                    while (i < size) {
                                        Object obj2 = arrayList3.get(i);
                                        i++;
                                        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj2;
                                        TLRPC.Document document = stargiftattributemodel.document;
                                        kt9 kt9Var3 = kt9Var2;
                                        if (document != null) {
                                            l = Long.valueOf(document.id);
                                        }
                                        if (l != null) {
                                            String str = stargiftattributemodel.name;
                                            if (str == null || !hashSet3.contains(vt9.s0(str))) {
                                                arrayList4.add(l);
                                            } else {
                                                z7 = true;
                                            }
                                        }
                                        kt9Var2 = kt9Var3;
                                        l = null;
                                    }
                                    kt9Var = kt9Var2;
                                    z = true;
                                    if (z7) {
                                        hashSet4.clear();
                                        hashSet4.addAll(arrayList4);
                                        z3 = true;
                                        hashSet = (HashSet) sg8Var.c;
                                        kt9Var2 = kt9Var;
                                        HashSet hashSet5 = kt9Var2.m;
                                        if (!hashSet.isEmpty()) {
                                            ArrayList arrayList5 = new ArrayList();
                                            int size2 = arrayList2.size();
                                            boolean z8 = false;
                                            int i2 = 0;
                                            while (i2 < size2) {
                                                Object obj3 = arrayList2.get(i2);
                                                i2++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj3;
                                                Integer valueOf = Integer.valueOf(stargiftattributebackdrop.backdrop_id);
                                                String str2 = stargiftattributebackdrop.name;
                                                if (str2 == null || !hashSet.contains(vt9.s0(str2))) {
                                                    arrayList5.add(valueOf);
                                                } else {
                                                    z8 = z;
                                                }
                                            }
                                            if (z8) {
                                                hashSet5.clear();
                                                hashSet5.addAll(arrayList5);
                                                z4 = z;
                                                boolean z9 = z3 | z4;
                                                hashSet2 = (HashSet) sg8Var.d;
                                                HashSet hashSet6 = kt9Var2.n;
                                                if (!hashSet2.isEmpty()) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    int size3 = arrayList.size();
                                                    boolean z10 = false;
                                                    int i3 = 0;
                                                    while (i3 < size3) {
                                                        Object obj4 = arrayList.get(i3);
                                                        i3++;
                                                        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj4;
                                                        TLRPC.Document document2 = stargiftattributepattern.document;
                                                        Long valueOf2 = document2 == null ? null : Long.valueOf(document2.id);
                                                        if (valueOf2 != null) {
                                                            String str3 = stargiftattributepattern.name;
                                                            if (str3 == null || !hashSet2.contains(vt9.s0(str3))) {
                                                                arrayList6.add(valueOf2);
                                                            } else {
                                                                z10 = z;
                                                            }
                                                        }
                                                    }
                                                    if (z10) {
                                                        hashSet6.clear();
                                                        hashSet6.addAll(arrayList6);
                                                        z5 = z;
                                                        z2 = z9 | z5;
                                                        if (z2) {
                                                            kt9Var2.r();
                                                        }
                                                        if (!z2) {
                                                            vt9Var.H0();
                                                            break;
                                                        } else {
                                                            TL_stars.StarGiftAttribute starGiftAttribute = vt9Var.O;
                                                            if (starGiftAttribute != null && !kt9Var2.z) {
                                                                vt9Var.O = null;
                                                                if (!kt9Var2.m() && kt9Var2.k(vt9Var.P) && vt9Var.i0(starGiftAttribute)) {
                                                                    vt9Var.H0();
                                                                    break;
                                                                }
                                                            }
                                                            za zaVar = vt9Var.h;
                                                            if (zaVar != null && zaVar.j3 != null) {
                                                                boolean z11 = (vt9Var.T || kt9Var2.e.isEmpty()) ? false : z;
                                                                vt9Var.T = !kt9Var2.e.isEmpty();
                                                                vt9Var.h.j3.O(z);
                                                                if (booleanValue || z11) {
                                                                    vt9Var.h.B0(0);
                                                                }
                                                            }
                                                            vt9Var.H0();
                                                            if (vt9Var.M != null && (m0 = vt9Var.m0()) != vt9Var.N) {
                                                                vt9Var.N = m0;
                                                                vt9Var.M.run();
                                                            }
                                                            if (vt9Var.h != null && vt9Var.p0()) {
                                                                kt9Var2.q(false);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                z5 = false;
                                                z2 = z9 | z5;
                                                if (z2) {
                                                }
                                                if (!z2) {
                                                }
                                            }
                                        }
                                        z4 = false;
                                        boolean z92 = z3 | z4;
                                        hashSet2 = (HashSet) sg8Var.d;
                                        HashSet hashSet62 = kt9Var2.n;
                                        if (!hashSet2.isEmpty()) {
                                        }
                                        z5 = false;
                                        z2 = z92 | z5;
                                        if (z2) {
                                        }
                                        if (!z2) {
                                        }
                                    }
                                    z3 = false;
                                    hashSet = (HashSet) sg8Var.c;
                                    kt9Var2 = kt9Var;
                                    HashSet hashSet52 = kt9Var2.m;
                                    if (!hashSet.isEmpty()) {
                                    }
                                    z4 = false;
                                    boolean z922 = z3 | z4;
                                    hashSet2 = (HashSet) sg8Var.d;
                                    HashSet hashSet622 = kt9Var2.n;
                                    if (!hashSet2.isEmpty()) {
                                    }
                                    z5 = false;
                                    z2 = z922 | z5;
                                    if (z2) {
                                    }
                                    if (!z2) {
                                    }
                                }
                            }
                            kt9Var = kt9Var2;
                            z = true;
                            z3 = false;
                            hashSet = (HashSet) sg8Var.c;
                            kt9Var2 = kt9Var;
                            HashSet hashSet522 = kt9Var2.m;
                            if (!hashSet.isEmpty()) {
                            }
                            z4 = false;
                            boolean z9222 = z3 | z4;
                            hashSet2 = (HashSet) sg8Var.d;
                            HashSet hashSet6222 = kt9Var2.n;
                            if (!hashSet2.isEmpty()) {
                            }
                            z5 = false;
                            z2 = z9222 | z5;
                            if (z2) {
                            }
                            if (!z2) {
                            }
                        }
                    }
                    z = true;
                    z2 = false;
                    if (!z2) {
                    }
                }
                break;
            case 1:
                HashSet hashSet7 = (HashSet) obj;
                kt9 kt9Var4 = vt9Var.d;
                if (!hashSet7.equals(vt9Var.B0())) {
                    vt9Var.O = null;
                    vt9Var.Q = null;
                    kt9Var4.l.clear();
                    if (!hashSet7.isEmpty()) {
                        ArrayList arrayList7 = kt9Var4.h;
                        int size4 = arrayList7.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj5 = arrayList7.get(i4);
                            i4++;
                            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) obj5;
                            TLRPC.Document document3 = stargiftattributemodel2.document;
                            if (document3 != null && !hashSet7.contains(Long.valueOf(document3.id))) {
                                kt9Var4.l.add(Long.valueOf(stargiftattributemodel2.document.id));
                            }
                        }
                    }
                    kt9Var4.r();
                    vt9Var.H0();
                    break;
                }
                break;
            default:
                vt9Var.r0((HashSet) obj);
                break;
        }
    }
}

// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bl9 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em9 b;

    public /* synthetic */ bl9(em9 em9Var, byte b) {
        this.a = b;
        this.b = em9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013c  */
    @Override // qmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        int g0;
        kjc kjcVar;
        ul9 ul9Var;
        boolean z2;
        HashSet hashSet;
        boolean z3;
        HashSet hashSet2;
        boolean z4;
        byte b = this.a;
        Long l = null;
        em9 em9Var = this.b;
        switch (b) {
            case 0:
                int i = 0;
                HashSet hashSet3 = (HashSet) obj;
                ul9 ul9Var2 = em9Var.d;
                if (!hashSet3.equals(em9Var.v0())) {
                    em9Var.M = null;
                    em9Var.O = null;
                    ul9Var2.k.clear();
                    if (!hashSet3.isEmpty()) {
                        ArrayList arrayList = ul9Var2.g;
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj2;
                            TLRPC.Document document = stargiftattributemodel.document;
                            if (document != null && !hashSet3.contains(Long.valueOf(document.id))) {
                                ul9Var2.k.add(Long.valueOf(stargiftattributemodel.document.id));
                            }
                        }
                    }
                    ul9Var2.r();
                    em9Var.B0();
                    break;
                }
                break;
            case 1:
                em9Var.l0((HashSet) obj);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ul9 ul9Var3 = em9Var.d;
                if (!em9Var.P) {
                    jp3 jp3Var = em9Var.O;
                    if (jp3Var != null) {
                        boolean z5 = ul9Var3.y;
                        ArrayList arrayList2 = ul9Var3.i;
                        ArrayList arrayList3 = ul9Var3.h;
                        ArrayList arrayList4 = ul9Var3.g;
                        if (!z5 && (!arrayList4.isEmpty() || !arrayList3.isEmpty() || !arrayList2.isEmpty())) {
                            em9Var.O = null;
                            if (!ul9Var3.m()) {
                                HashSet hashSet4 = (HashSet) jp3Var.b;
                                HashSet hashSet5 = ul9Var3.k;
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
                                        ul9 ul9Var4 = ul9Var3;
                                        if (document2 != null) {
                                            l = Long.valueOf(document2.id);
                                        }
                                        if (l != null) {
                                            String str = stargiftattributemodel2.name;
                                            if (str == null || !hashSet4.contains(em9.m0(str))) {
                                                arrayList5.add(l);
                                            } else {
                                                z6 = true;
                                            }
                                        }
                                        ul9Var3 = ul9Var4;
                                        l = null;
                                    }
                                    ul9Var = ul9Var3;
                                    if (z6) {
                                        hashSet5.clear();
                                        hashSet5.addAll(arrayList5);
                                        z2 = true;
                                        hashSet = (HashSet) jp3Var.c;
                                        ul9Var3 = ul9Var;
                                        HashSet hashSet6 = ul9Var3.l;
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
                                                if (str2 == null || !hashSet.contains(em9.m0(str2))) {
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
                                                hashSet2 = (HashSet) jp3Var.d;
                                                HashSet hashSet7 = ul9Var3.m;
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
                                                            if (str3 == null || !hashSet2.contains(em9.m0(str3))) {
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
                                                            ul9Var3.r();
                                                        }
                                                        if (!z) {
                                                            em9Var.B0();
                                                            break;
                                                        } else {
                                                            TL_stars.StarGiftAttribute starGiftAttribute = em9Var.M;
                                                            if (starGiftAttribute != null && !ul9Var3.y) {
                                                                em9Var.M = null;
                                                                if (!ul9Var3.m() && ul9Var3.k(em9Var.N) && em9Var.b0(starGiftAttribute)) {
                                                                    em9Var.B0();
                                                                    break;
                                                                }
                                                            }
                                                            za zaVar = em9Var.h;
                                                            if (zaVar != null && (kjcVar = zaVar.h3) != null) {
                                                                kjcVar.O(true);
                                                                if (booleanValue) {
                                                                    em9Var.h.A0(0);
                                                                }
                                                            }
                                                            em9Var.B0();
                                                            if (em9Var.J != null && (g0 = em9Var.g0()) != em9Var.K) {
                                                                em9Var.K = g0;
                                                                em9Var.J.run();
                                                            }
                                                            if (em9Var.h != null && em9Var.j0()) {
                                                                ul9Var3.q(false);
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
                                        hashSet2 = (HashSet) jp3Var.d;
                                        HashSet hashSet72 = ul9Var3.m;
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
                                    hashSet = (HashSet) jp3Var.c;
                                    ul9Var3 = ul9Var;
                                    HashSet hashSet62 = ul9Var3.l;
                                    if (!hashSet.isEmpty()) {
                                    }
                                    z3 = false;
                                    boolean z822 = z2 | z3;
                                    hashSet2 = (HashSet) jp3Var.d;
                                    HashSet hashSet722 = ul9Var3.m;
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
                            ul9Var = ul9Var3;
                            z2 = false;
                            hashSet = (HashSet) jp3Var.c;
                            ul9Var3 = ul9Var;
                            HashSet hashSet622 = ul9Var3.l;
                            if (!hashSet.isEmpty()) {
                            }
                            z3 = false;
                            boolean z8222 = z2 | z3;
                            hashSet2 = (HashSet) jp3Var.d;
                            HashSet hashSet7222 = ul9Var3.m;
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

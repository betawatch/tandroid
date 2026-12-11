// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ak9 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl9 b;

    public /* synthetic */ ak9(bl9 bl9Var, byte b) {
        this.a = b;
        this.b = bl9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013c  */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        int g0;
        rhc rhcVar;
        sk9 sk9Var;
        boolean z2;
        HashSet hashSet;
        boolean z3;
        HashSet hashSet2;
        boolean z4;
        byte b = this.a;
        Long l = null;
        bl9 bl9Var = this.b;
        switch (b) {
            case 0:
                int i = 0;
                HashSet hashSet3 = (HashSet) obj;
                sk9 sk9Var2 = bl9Var.d;
                if (!hashSet3.equals(bl9Var.w0())) {
                    bl9Var.K = null;
                    bl9Var.M = null;
                    sk9Var2.k.clear();
                    if (!hashSet3.isEmpty()) {
                        ArrayList arrayList = sk9Var2.g;
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj2;
                            TLRPC.Document document = stargiftattributemodel.document;
                            if (document != null && !hashSet3.contains(Long.valueOf(document.id))) {
                                sk9Var2.k.add(Long.valueOf(stargiftattributemodel.document.id));
                            }
                        }
                    }
                    sk9Var2.q();
                    bl9Var.C0();
                    break;
                }
                break;
            case 1:
                bl9Var.m0((HashSet) obj);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                sk9 sk9Var3 = bl9Var.d;
                if (!bl9Var.N) {
                    wo3 wo3Var = bl9Var.M;
                    if (wo3Var != null) {
                        boolean z5 = sk9Var3.y;
                        ArrayList arrayList2 = sk9Var3.i;
                        ArrayList arrayList3 = sk9Var3.h;
                        ArrayList arrayList4 = sk9Var3.g;
                        if (!z5 && (!arrayList4.isEmpty() || !arrayList3.isEmpty() || !arrayList2.isEmpty())) {
                            bl9Var.M = null;
                            if (!sk9Var3.m()) {
                                HashSet hashSet4 = (HashSet) wo3Var.b;
                                HashSet hashSet5 = sk9Var3.k;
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
                                        sk9 sk9Var4 = sk9Var3;
                                        if (document2 != null) {
                                            l = Long.valueOf(document2.id);
                                        }
                                        if (l != null) {
                                            String str = stargiftattributemodel2.name;
                                            if (str == null || !hashSet4.contains(bl9.n0(str))) {
                                                arrayList5.add(l);
                                            } else {
                                                z6 = true;
                                            }
                                        }
                                        sk9Var3 = sk9Var4;
                                        l = null;
                                    }
                                    sk9Var = sk9Var3;
                                    if (z6) {
                                        hashSet5.clear();
                                        hashSet5.addAll(arrayList5);
                                        z2 = true;
                                        hashSet = (HashSet) wo3Var.c;
                                        sk9Var3 = sk9Var;
                                        HashSet hashSet6 = sk9Var3.l;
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
                                                if (str2 == null || !hashSet.contains(bl9.n0(str2))) {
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
                                                hashSet2 = (HashSet) wo3Var.d;
                                                HashSet hashSet7 = sk9Var3.m;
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
                                                            if (str3 == null || !hashSet2.contains(bl9.n0(str3))) {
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
                                                            sk9Var3.q();
                                                        }
                                                        if (!z) {
                                                            bl9Var.C0();
                                                            break;
                                                        } else {
                                                            TL_stars.StarGiftAttribute starGiftAttribute = bl9Var.K;
                                                            if (starGiftAttribute != null && !sk9Var3.y) {
                                                                bl9Var.K = null;
                                                                if (!sk9Var3.m() && sk9Var3.k(bl9Var.L) && bl9Var.b0(starGiftAttribute)) {
                                                                    bl9Var.C0();
                                                                    break;
                                                                }
                                                            }
                                                            ya yaVar = bl9Var.h;
                                                            if (yaVar != null && (rhcVar = yaVar.h3) != null) {
                                                                rhcVar.O(true);
                                                                if (booleanValue) {
                                                                    bl9Var.h.z0(0);
                                                                }
                                                            }
                                                            bl9Var.C0();
                                                            if (bl9Var.H != null && (g0 = bl9Var.g0()) != bl9Var.I) {
                                                                bl9Var.I = g0;
                                                                bl9Var.H.run();
                                                            }
                                                            if (bl9Var.h != null && bl9Var.j0()) {
                                                                sk9Var3.p(false);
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
                                        hashSet2 = (HashSet) wo3Var.d;
                                        HashSet hashSet72 = sk9Var3.m;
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
                                    hashSet = (HashSet) wo3Var.c;
                                    sk9Var3 = sk9Var;
                                    HashSet hashSet62 = sk9Var3.l;
                                    if (!hashSet.isEmpty()) {
                                    }
                                    z3 = false;
                                    boolean z822 = z2 | z3;
                                    hashSet2 = (HashSet) wo3Var.d;
                                    HashSet hashSet722 = sk9Var3.m;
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
                            sk9Var = sk9Var3;
                            z2 = false;
                            hashSet = (HashSet) wo3Var.c;
                            sk9Var3 = sk9Var;
                            HashSet hashSet622 = sk9Var3.l;
                            if (!hashSet.isEmpty()) {
                            }
                            z3 = false;
                            boolean z8222 = z2 | z3;
                            hashSet2 = (HashSet) wo3Var.d;
                            HashSet hashSet7222 = sk9Var3.m;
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

// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl9 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im9 b;

    public /* synthetic */ fl9(im9 im9Var, byte b) {
        this.a = b;
        this.b = im9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013c  */
    @Override // zmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        int g0;
        tjc tjcVar;
        yl9 yl9Var;
        boolean z2;
        HashSet hashSet;
        boolean z3;
        HashSet hashSet2;
        boolean z4;
        byte b = this.a;
        Long l = null;
        im9 im9Var = this.b;
        switch (b) {
            case 0:
                int i = 0;
                HashSet hashSet3 = (HashSet) obj;
                yl9 yl9Var2 = im9Var.d;
                if (!hashSet3.equals(im9Var.v0())) {
                    im9Var.M = null;
                    im9Var.O = null;
                    yl9Var2.k.clear();
                    if (!hashSet3.isEmpty()) {
                        ArrayList arrayList = yl9Var2.g;
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj2;
                            TLRPC.Document document = stargiftattributemodel.document;
                            if (document != null && !hashSet3.contains(Long.valueOf(document.id))) {
                                yl9Var2.k.add(Long.valueOf(stargiftattributemodel.document.id));
                            }
                        }
                    }
                    yl9Var2.r();
                    im9Var.B0();
                    break;
                }
                break;
            case 1:
                im9Var.l0((HashSet) obj);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                yl9 yl9Var3 = im9Var.d;
                if (!im9Var.P) {
                    lp3 lp3Var = im9Var.O;
                    if (lp3Var != null) {
                        boolean z5 = yl9Var3.y;
                        ArrayList arrayList2 = yl9Var3.i;
                        ArrayList arrayList3 = yl9Var3.h;
                        ArrayList arrayList4 = yl9Var3.g;
                        if (!z5 && (!arrayList4.isEmpty() || !arrayList3.isEmpty() || !arrayList2.isEmpty())) {
                            im9Var.O = null;
                            if (!yl9Var3.m()) {
                                HashSet hashSet4 = (HashSet) lp3Var.b;
                                HashSet hashSet5 = yl9Var3.k;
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
                                        yl9 yl9Var4 = yl9Var3;
                                        if (document2 != null) {
                                            l = Long.valueOf(document2.id);
                                        }
                                        if (l != null) {
                                            String str = stargiftattributemodel2.name;
                                            if (str == null || !hashSet4.contains(im9.m0(str))) {
                                                arrayList5.add(l);
                                            } else {
                                                z6 = true;
                                            }
                                        }
                                        yl9Var3 = yl9Var4;
                                        l = null;
                                    }
                                    yl9Var = yl9Var3;
                                    if (z6) {
                                        hashSet5.clear();
                                        hashSet5.addAll(arrayList5);
                                        z2 = true;
                                        hashSet = (HashSet) lp3Var.c;
                                        yl9Var3 = yl9Var;
                                        HashSet hashSet6 = yl9Var3.l;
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
                                                if (str2 == null || !hashSet.contains(im9.m0(str2))) {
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
                                                HashSet hashSet7 = yl9Var3.m;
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
                                                            if (str3 == null || !hashSet2.contains(im9.m0(str3))) {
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
                                                            yl9Var3.r();
                                                        }
                                                        if (!z) {
                                                            im9Var.B0();
                                                            break;
                                                        } else {
                                                            TL_stars.StarGiftAttribute starGiftAttribute = im9Var.M;
                                                            if (starGiftAttribute != null && !yl9Var3.y) {
                                                                im9Var.M = null;
                                                                if (!yl9Var3.m() && yl9Var3.k(im9Var.N) && im9Var.b0(starGiftAttribute)) {
                                                                    im9Var.B0();
                                                                    break;
                                                                }
                                                            }
                                                            za zaVar = im9Var.h;
                                                            if (zaVar != null && (tjcVar = zaVar.h3) != null) {
                                                                tjcVar.O(true);
                                                                if (booleanValue) {
                                                                    im9Var.h.A0(0);
                                                                }
                                                            }
                                                            im9Var.B0();
                                                            if (im9Var.J != null && (g0 = im9Var.g0()) != im9Var.K) {
                                                                im9Var.K = g0;
                                                                im9Var.J.run();
                                                            }
                                                            if (im9Var.h != null && im9Var.j0()) {
                                                                yl9Var3.q(false);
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
                                        HashSet hashSet72 = yl9Var3.m;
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
                                    yl9Var3 = yl9Var;
                                    HashSet hashSet62 = yl9Var3.l;
                                    if (!hashSet.isEmpty()) {
                                    }
                                    z3 = false;
                                    boolean z822 = z2 | z3;
                                    hashSet2 = (HashSet) lp3Var.d;
                                    HashSet hashSet722 = yl9Var3.m;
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
                            yl9Var = yl9Var3;
                            z2 = false;
                            hashSet = (HashSet) lp3Var.c;
                            yl9Var3 = yl9Var;
                            HashSet hashSet622 = yl9Var3.l;
                            if (!hashSet.isEmpty()) {
                            }
                            z3 = false;
                            boolean z8222 = z2 | z3;
                            hashSet2 = (HashSet) lp3Var.d;
                            HashSet hashSet7222 = yl9Var3.m;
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

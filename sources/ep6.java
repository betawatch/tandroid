// default package

import j$.util.DesugarCollections;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ep6 extends mzg {
    public final ArrayList a;
    public urc b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final lp6 e = new lp6(new yj2((byte) 22), new rfi());
    public final ArrayDeque f;

    public ep6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof cp6) {
                list.add(((cp6) obj).a);
            } else if (obj instanceof dp6) {
                C((dp6) obj, list, i);
            }
        }
    }

    public static int B(an6 an6Var) {
        pre preVar;
        String str;
        an6 an6Var2 = (an6) an6Var.c;
        if (!(an6Var2 instanceof d48)) {
            return -1;
        }
        an6 an6Var3 = (an6) an6Var2.c;
        if (!(an6Var3 instanceof pre) || (str = (preVar = (pre) an6Var3).g) == null) {
            return -1;
        }
        int i = 3;
        if (str.length() < 3) {
            return -1;
        }
        int i2 = 0;
        if (str.charAt(0) != '[' || str.charAt(2) != ']') {
            return -1;
        }
        char charAt = str.charAt(1);
        if (charAt != ' ') {
            if (charAt != 'x' && charAt != 'X') {
                return -1;
            }
            i2 = 1;
        }
        if (str.length() > 3 && str.charAt(3) == ' ') {
            i = 4;
        }
        preVar.g = str.substring(i);
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void C(dp6 dp6Var, List list, int i) {
        String str;
        sl5 sl5Var = dp6Var.a;
        ArrayList arrayList = dp6Var.c;
        String str2 = sl5Var.a;
        String lowerCase = str2 == null ? "" : str2.toLowerCase();
        if (i >= 64) {
            A(arrayList, list, i + 1);
        }
        switch (lowerCase.hashCode()) {
            case -1857640538:
                if (lowerCase.equals("summary")) {
                }
                A(arrayList, list, i + 1);
                break;
            case -1268861541:
                str = "footer";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case -1221270899:
                str = "header";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case -732377866:
                str = "article";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case ws7.w1 /* 112 */:
                str = "p";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case 99473:
                str = "div";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case 108835:
                str = "nav";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case 3343801:
                str = "main";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case 93111608:
                str = "aside";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case 1557721666:
                if (lowerCase.equals("details")) {
                    mkc mkcVar = new mkc();
                    Map map = sl5Var.c;
                    int i2 = 0;
                    mkcVar.open = map != null && map.containsKey("open");
                    mkcVar.title = new isc();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof dp6;
                        if (z) {
                            dp6 dp6Var2 = (dp6) obj;
                            if ("summary".equalsIgnoreCase(dp6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, dp6Var2.c);
                                String trim = sb.toString().trim();
                                mkcVar.title = trim.isEmpty() ? new isc() : ip6.l(trim);
                            }
                        }
                        if (obj instanceof cp6) {
                            arrayList2.add(((cp6) obj).a);
                        } else if (z) {
                            C((dp6) obj, arrayList2, i + 1);
                        }
                    }
                    mkcVar.blocks.addAll(arrayList2);
                    list.add(mkcVar);
                    break;
                }
                A(arrayList, list, i + 1);
                break;
            case 1970241253:
                str = "section";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            default:
                A(arrayList, list, i + 1);
                break;
        }
    }

    public static void w(StringBuilder sb, ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof cp6) {
                wjc wjcVar = ((cp6) obj).a;
                if (wjcVar instanceof ilc) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ip6.o(((ilc) wjcVar).text));
                } else if (wjcVar instanceof vkc) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ip6.o(((vkc) wjcVar).text));
                } else if (wjcVar instanceof qlc) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ip6.o(((qlc) wjcVar).text));
                }
            } else if (obj instanceof dp6) {
                w(sb, ((dp6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sl5 sl5Var = (sl5) it.next();
            arrayList.add(sl5Var);
            ArrayList arrayList2 = sl5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // mzg
    public final void a(em0 em0Var) {
        for (urc urcVar : ip6.p(ip6.n(em0Var, null))) {
            dkc dkcVar = new dkc();
            dkcVar.text = urcVar;
            dkcVar.caption_text = new isc();
            x(dkcVar);
        }
    }

    @Override // mzg
    public final void b(o21 o21Var) {
        dlc dlcVar = new dlc();
        for (an6 an6Var = (an6) o21Var.c; an6Var != null; an6Var = (an6) an6Var.f) {
            if (an6Var instanceof ua6) {
                int B = B(an6Var);
                cmc cmcVar = new cmc();
                if (B >= 0) {
                    cmcVar.checkbox = true;
                    cmcVar.checked = B == 1;
                }
                cmcVar.text = ip6.b(ip6.n(an6Var, dlcVar));
                dlcVar.items.add(cmcVar);
            }
        }
        x(dlcVar);
    }

    @Override // mzg
    public final void f(dd4 dd4Var) {
        llc llcVar = new llc();
        llcVar.text = ip6.b(ip6.l(dd4Var.k));
        String str = dd4Var.j;
        if (str == null) {
            str = "";
        }
        llcVar.language = str;
        x(llcVar);
    }

    @Override // mzg
    public final void g(zi5 zi5Var) {
        urc b = ip6.b(ip6.n(zi5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (zi5Var.g) {
            case 1:
                wkc wkcVar = new wkc();
                wkcVar.text = b;
                x(wkcVar);
                break;
            case 2:
                xkc xkcVar = new xkc();
                xkcVar.text = b;
                x(xkcVar);
                break;
            case 3:
                ykc ykcVar = new ykc();
                ykcVar.text = b;
                x(ykcVar);
                break;
            case 4:
                zkc zkcVar = new zkc();
                zkcVar.text = b;
                x(zkcVar);
                break;
            case 5:
                alc alcVar = new alc();
                alcVar.text = b;
                x(alcVar);
                break;
            case 6:
                blc blcVar = new blc();
                blcVar.text = b;
                x(blcVar);
                break;
            default:
                vkc vkcVar = new vkc();
                vkcVar.text = b;
                x(vkcVar);
                break;
        }
    }

    @Override // mzg
    public final void h(pl5 pl5Var) {
        StringBuilder sb = this.d;
        String str = pl5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            qe4.g(th, true);
            sb.append(str);
        }
    }

    @Override // mzg
    public final void j(ss5 ss5Var) {
        llc llcVar = new llc();
        llcVar.text = ip6.b(ip6.l(ss5Var.g));
        llcVar.language = "";
        x(llcVar);
    }

    @Override // mzg
    public final void k(na6 na6Var) {
        if (!(na6Var instanceof gpe)) {
            if (!(na6Var instanceof my5)) {
                v(na6Var);
                return;
            }
            wjc ilcVar = new ilc();
            ilcVar.text = ip6.h(((my5) na6Var).g);
            x(ilcVar);
            return;
        }
        slc slcVar = new slc();
        slcVar.bordered = true;
        slcVar.title = new isc();
        for (an6 an6Var = (an6) ((gpe) na6Var).c; an6Var != null; an6Var = (an6) an6Var.f) {
            boolean z = an6Var instanceof rpe;
            if (z || (an6Var instanceof ipe)) {
                for (an6 an6Var2 = (an6) an6Var.c; an6Var2 != null; an6Var2 = (an6) an6Var2.f) {
                    if (an6Var2 instanceof hqe) {
                        ArrayList<lmc> arrayList = slcVar.rows;
                        lmc lmcVar = new lmc();
                        for (an6 an6Var3 = (an6) ((hqe) an6Var2).c; an6Var3 != null; an6Var3 = (an6) an6Var3.f) {
                            if (an6Var3 instanceof ppe) {
                                ArrayList<kmc> arrayList2 = lmcVar.cells;
                                ppe ppeVar = (ppe) an6Var3;
                                kmc kmcVar = new kmc();
                                kmcVar.header = z || ppeVar.g;
                                npe npeVar = ppeVar.h;
                                if (npeVar == npe.b) {
                                    kmcVar.align_center = true;
                                } else if (npeVar == npe.c) {
                                    kmcVar.align_right = true;
                                }
                                kmcVar.text = ip6.b(ip6.n(ppeVar, null));
                                kmcVar.flags |= 128;
                                arrayList2.add(kmcVar);
                            }
                        }
                        arrayList.add(lmcVar);
                    }
                }
            }
        }
        x(slcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    @Override // mzg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(f08 f08Var) {
        String valueOf;
        int B;
        glc glcVar = new glc();
        boolean z = ((cm0) ((an6) f08Var.b)) instanceof ir3;
        int i = f08Var.g;
        for (an6 an6Var = (an6) f08Var.c; an6Var != null; an6Var = (an6) an6Var.f) {
            if (an6Var instanceof ua6) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(an6Var);
                        hmc hmcVar = new hmc();
                        if (B >= 0) {
                            hmcVar.checkbox = true;
                            hmcVar.checked = B == 1;
                        }
                        hmcVar.num = valueOf;
                        hmcVar.text = ip6.b(ip6.n(an6Var, glcVar));
                        glcVar.items.add(hmcVar);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(an6Var);
                hmc hmcVar2 = new hmc();
                if (B >= 0) {
                }
                hmcVar2.num = valueOf;
                hmcVar2.text = ip6.b(ip6.n(an6Var, glcVar));
                glcVar.items.add(hmcVar2);
            }
        }
        x(glcVar);
    }

    @Override // mzg
    public final void n(d48 d48Var) {
        for (urc urcVar : ip6.p(ip6.n(d48Var, null))) {
            ilc ilcVar = new ilc();
            ilcVar.text = urcVar;
            x(ilcVar);
        }
    }

    @Override // mzg
    public final void p(kue kueVar) {
        x(new nkc());
    }

    public final void x(wjc wjcVar) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new cp6(length, wjcVar));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            lp6 lp6Var = this.e;
            int length = sb.length();
            sl5 sl5Var = lp6Var.b;
            while (true) {
                sl5 sl5Var2 = sl5Var.e;
                if (sl5Var2 == null) {
                    break;
                } else {
                    sl5Var = sl5Var2;
                }
            }
            if (length > -1) {
                sl5Var.b(length);
            }
            ArrayList arrayList2 = sl5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            lp6Var.b = new sl5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            qe4.g(th, true);
        }
        ArrayList arrayList3 = new ArrayList();
        z(arrayList3, arrayList);
        HashMap hashMap = new HashMap();
        ArrayList arrayList4 = this.c;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList4.get(i);
            i++;
            cp6 cp6Var = (cp6) obj;
            hashMap.put(Integer.valueOf(cp6Var.b), cp6Var);
        }
        TreeSet treeSet = new TreeSet();
        treeSet.add(0);
        treeSet.add(Integer.valueOf(sb.length()));
        for (Integer num : hashMap.keySet()) {
            treeSet.add(num);
            treeSet.add(Integer.valueOf(num.intValue() + 1));
        }
        int size2 = arrayList3.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList3.get(i2);
            i2++;
            sl5 sl5Var3 = (sl5) obj2;
            treeSet.add(Integer.valueOf(sl5Var3.b));
            treeSet.add(Integer.valueOf(sl5Var3.d));
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it = treeSet.iterator();
        Integer num2 = null;
        while (it.hasNext()) {
            Integer num3 = (Integer) it.next();
            if (num2 != null && num3.intValue() > num2.intValue()) {
                int intValue = num2.intValue();
                int intValue2 = num3.intValue();
                if (intValue2 - intValue == 1 && hashMap.containsKey(num2)) {
                    arrayList5.add((cp6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        ilc ilcVar = new ilc();
                        ilcVar.text = ip6.b(ip6.l(trim));
                        arrayList5.add(new cp6(intValue, ilcVar));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new ic6((byte) 7));
        dp6 dp6Var = new dp6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(dp6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            cp6 cp6Var2 = (cp6) obj3;
            while (i3 < arrayList3.size() && ((sl5) arrayList3.get(i3)).b <= cp6Var2.b) {
                int i5 = i3 + 1;
                sl5 sl5Var4 = (sl5) arrayList3.get(i3);
                int i6 = sl5Var4.d;
                int i7 = sl5Var4.b;
                if (i6 >= cp6Var2.b) {
                    while (arrayDeque.peek() != dp6Var && ((dp6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    dp6 dp6Var2 = new dp6(sl5Var4, sl5Var4.d);
                    ((dp6) arrayDeque.peek()).c.add(dp6Var2);
                    arrayDeque.push(dp6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != dp6Var && ((dp6) arrayDeque.peek()).b <= cp6Var2.b) {
                arrayDeque.pop();
            }
            wjc wjcVar = cp6Var2.a;
            ((dp6) arrayDeque.peek()).c.add(cp6Var2);
        }
        A(dp6Var.c, this.a, 0);
    }
}

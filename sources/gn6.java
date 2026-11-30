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
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gn6 extends yud {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final nn6 e = new nn6(new uef((byte) 20), new ak2((byte) 28));
    public final ArrayDeque f;

    public gn6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof en6) {
                list.add(((en6) obj).a);
            } else if (obj instanceof fn6) {
                C((fn6) obj, list, i);
            }
        }
    }

    public static int B(hl6 hl6Var) {
        nob nobVar;
        String str;
        hl6 hl6Var2 = (hl6) hl6Var.c;
        if (!(hl6Var2 instanceof e18)) {
            return -1;
        }
        hl6 hl6Var3 = (hl6) hl6Var2.c;
        if (!(hl6Var3 instanceof nob) || (str = (nobVar = (nob) hl6Var3).g) == null) {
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
        nobVar.g = str.substring(i);
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void C(fn6 fn6Var, List list, int i) {
        String str;
        kk5 kk5Var = fn6Var.a;
        ArrayList arrayList = fn6Var.c;
        String str2 = kk5Var.a;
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
            case lq7.w1 /* 112 */:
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
                    TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
                    Map map = kk5Var.c;
                    int i2 = 0;
                    pageblockdetails.open = map != null && map.containsKey("open");
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof fn6;
                        if (z) {
                            fn6 fn6Var2 = (fn6) obj;
                            if ("summary".equalsIgnoreCase(fn6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, fn6Var2.c);
                                String trim = sb.toString().trim();
                                pageblockdetails.title = trim.isEmpty() ? new TL_iv.textEmpty() : kn6.l(trim);
                            }
                        }
                        if (obj instanceof en6) {
                            arrayList2.add(((en6) obj).a);
                        } else if (z) {
                            C((fn6) obj, arrayList2, i + 1);
                        }
                    }
                    pageblockdetails.blocks.addAll(arrayList2);
                    list.add(pageblockdetails);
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
            if (obj instanceof en6) {
                TL_iv.PageBlock pageBlock = ((en6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(kn6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(kn6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(kn6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof fn6) {
                w(sb, ((fn6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kk5 kk5Var = (kk5) it.next();
            arrayList.add(kk5Var);
            ArrayList arrayList2 = kk5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // yud
    public final void a(jk0 jk0Var) {
        for (TL_iv.RichText richText : kn6.p(kn6.n(jk0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override // yud
    public final void b(h11 h11Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (hl6 hl6Var = (hl6) h11Var.c; hl6Var != null; hl6Var = (hl6) hl6Var.f) {
            if (hl6Var instanceof p96) {
                int B = B(hl6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    tL_pageListItemText.checkbox = true;
                    tL_pageListItemText.checked = B == 1;
                }
                tL_pageListItemText.text = kn6.b(kn6.n(hl6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override // yud
    public final void f(qb4 qb4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = kn6.b(kn6.l(qb4Var.k));
        String str = qb4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override // yud
    public final void g(qh5 qh5Var) {
        TL_iv.RichText b = kn6.b(kn6.n(qh5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (qh5Var.g) {
            case 1:
                TL_iv.pageBlockHeading1 pageblockheading1 = new TL_iv.pageBlockHeading1();
                pageblockheading1.text = b;
                x(pageblockheading1);
                break;
            case 2:
                TL_iv.pageBlockHeading2 pageblockheading2 = new TL_iv.pageBlockHeading2();
                pageblockheading2.text = b;
                x(pageblockheading2);
                break;
            case 3:
                TL_iv.pageBlockHeading3 pageblockheading3 = new TL_iv.pageBlockHeading3();
                pageblockheading3.text = b;
                x(pageblockheading3);
                break;
            case 4:
                TL_iv.pageBlockHeading4 pageblockheading4 = new TL_iv.pageBlockHeading4();
                pageblockheading4.text = b;
                x(pageblockheading4);
                break;
            case 5:
                TL_iv.pageBlockHeading5 pageblockheading5 = new TL_iv.pageBlockHeading5();
                pageblockheading5.text = b;
                x(pageblockheading5);
                break;
            case 6:
                TL_iv.pageBlockHeading6 pageblockheading6 = new TL_iv.pageBlockHeading6();
                pageblockheading6.text = b;
                x(pageblockheading6);
                break;
            default:
                TL_iv.pageBlockHeader pageblockheader = new TL_iv.pageBlockHeader();
                pageblockheader.text = b;
                x(pageblockheader);
                break;
        }
    }

    @Override // yud
    public final void h(hk5 hk5Var) {
        StringBuilder sb = this.d;
        String str = hk5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            ed4.g(th, true);
            sb.append(str);
        }
    }

    @Override // yud
    public final void j(nr5 nr5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = kn6.b(kn6.l(nr5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override // yud
    public final void k(i96 i96Var) {
        if (!(i96Var instanceof xlb)) {
            if (!(i96Var instanceof xw5)) {
                v(i96Var);
                return;
            }
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = kn6.h(((xw5) i96Var).g);
            x(pageblockparagraph);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.title = new TL_iv.textEmpty();
        for (hl6 hl6Var = (hl6) ((xlb) i96Var).c; hl6Var != null; hl6Var = (hl6) hl6Var.f) {
            boolean z = hl6Var instanceof hmb;
            if (z || (hl6Var instanceof zlb)) {
                for (hl6 hl6Var2 = (hl6) hl6Var.c; hl6Var2 != null; hl6Var2 = (hl6) hl6Var2.f) {
                    if (hl6Var2 instanceof ymb) {
                        ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        for (hl6 hl6Var3 = (hl6) ((ymb) hl6Var2).c; hl6Var3 != null; hl6Var3 = (hl6) hl6Var3.f) {
                            if (hl6Var3 instanceof fmb) {
                                ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                fmb fmbVar = (fmb) hl6Var3;
                                TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                pagetablecell.header = z || fmbVar.g;
                                dmb dmbVar = fmbVar.h;
                                if (dmbVar == dmb.b) {
                                    pagetablecell.align_center = true;
                                } else if (dmbVar == dmb.c) {
                                    pagetablecell.align_right = true;
                                }
                                pagetablecell.text = kn6.b(kn6.n(fmbVar, null));
                                pagetablecell.flags |= 128;
                                arrayList2.add(pagetablecell);
                            }
                        }
                        arrayList.add(pagetablerow);
                    }
                }
            }
        }
        x(pageblocktable);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    @Override // yud
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(gx7 gx7Var) {
        String valueOf;
        int B;
        TL_iv.pageBlockOrderedList pageblockorderedlist = new TL_iv.pageBlockOrderedList();
        boolean z = ((hk0) ((hl6) gx7Var.b)) instanceof vp3;
        int i = gx7Var.g;
        for (hl6 hl6Var = (hl6) gx7Var.c; hl6Var != null; hl6Var = (hl6) hl6Var.f) {
            if (hl6Var instanceof p96) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(hl6Var);
                        TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                        if (B >= 0) {
                            tL_pageListOrderedItemText.checkbox = true;
                            tL_pageListOrderedItemText.checked = B == 1;
                        }
                        tL_pageListOrderedItemText.num = valueOf;
                        tL_pageListOrderedItemText.text = kn6.b(kn6.n(hl6Var, pageblockorderedlist));
                        pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(hl6Var);
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText2 = new TL_iv.TL_pageListOrderedItemText();
                if (B >= 0) {
                }
                tL_pageListOrderedItemText2.num = valueOf;
                tL_pageListOrderedItemText2.text = kn6.b(kn6.n(hl6Var, pageblockorderedlist));
                pageblockorderedlist.items.add(tL_pageListOrderedItemText2);
            }
        }
        x(pageblockorderedlist);
    }

    @Override // yud
    public final void n(e18 e18Var) {
        for (TL_iv.RichText richText : kn6.p(kn6.n(e18Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override // yud
    public final void p(grb grbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new en6(length, pageBlock));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            nn6 nn6Var = this.e;
            int length = sb.length();
            kk5 kk5Var = nn6Var.b;
            while (true) {
                kk5 kk5Var2 = kk5Var.e;
                if (kk5Var2 == null) {
                    break;
                } else {
                    kk5Var = kk5Var2;
                }
            }
            if (length > -1) {
                kk5Var.b(length);
            }
            ArrayList arrayList2 = kk5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            nn6Var.b = new kk5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            ed4.g(th, true);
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
            en6 en6Var = (en6) obj;
            hashMap.put(Integer.valueOf(en6Var.b), en6Var);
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
            kk5 kk5Var3 = (kk5) obj2;
            treeSet.add(Integer.valueOf(kk5Var3.b));
            treeSet.add(Integer.valueOf(kk5Var3.d));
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
                    arrayList5.add((en6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = kn6.b(kn6.l(trim));
                        arrayList5.add(new en6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new lb6((byte) 2));
        fn6 fn6Var = new fn6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(fn6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            en6 en6Var2 = (en6) obj3;
            while (i3 < arrayList3.size() && ((kk5) arrayList3.get(i3)).b <= en6Var2.b) {
                int i5 = i3 + 1;
                kk5 kk5Var4 = (kk5) arrayList3.get(i3);
                int i6 = kk5Var4.d;
                int i7 = kk5Var4.b;
                if (i6 >= en6Var2.b) {
                    while (arrayDeque.peek() != fn6Var && ((fn6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    fn6 fn6Var2 = new fn6(kk5Var4, kk5Var4.d);
                    ((fn6) arrayDeque.peek()).c.add(fn6Var2);
                    arrayDeque.push(fn6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != fn6Var && ((fn6) arrayDeque.peek()).b <= en6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = en6Var2.a;
            ((fn6) arrayDeque.peek()).c.add(en6Var2);
        }
        A(fn6Var.c, this.a, 0);
    }
}

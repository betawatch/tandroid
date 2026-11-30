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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dm6 extends wsd {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final km6 e = new km6(new cdf((byte) 20), new zj2((byte) 28));
    public final ArrayDeque f;

    public dm6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof bm6) {
                list.add(((bm6) obj).a);
            } else if (obj instanceof cm6) {
                C((cm6) obj, list, i);
            }
        }
    }

    public static int B(dk6 dk6Var) {
        fnb fnbVar;
        String str;
        dk6 dk6Var2 = (dk6) dk6Var.c;
        if (!(dk6Var2 instanceof xz7)) {
            return -1;
        }
        dk6 dk6Var3 = (dk6) dk6Var2.c;
        if (!(dk6Var3 instanceof fnb) || (str = (fnbVar = (fnb) dk6Var3).g) == null) {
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
        fnbVar.g = str.substring(i);
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void C(cm6 cm6Var, List list, int i) {
        String str;
        gj5 gj5Var = cm6Var.a;
        ArrayList arrayList = cm6Var.c;
        String str2 = gj5Var.a;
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
            case ep7.w1 /* 112 */:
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
                    Map map = gj5Var.c;
                    int i2 = 0;
                    pageblockdetails.open = map != null && map.containsKey("open");
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof cm6;
                        if (z) {
                            cm6 cm6Var2 = (cm6) obj;
                            if ("summary".equalsIgnoreCase(cm6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, cm6Var2.c);
                                String trim = sb.toString().trim();
                                pageblockdetails.title = trim.isEmpty() ? new TL_iv.textEmpty() : hm6.l(trim);
                            }
                        }
                        if (obj instanceof bm6) {
                            arrayList2.add(((bm6) obj).a);
                        } else if (z) {
                            C((cm6) obj, arrayList2, i + 1);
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
            if (obj instanceof bm6) {
                TL_iv.PageBlock pageBlock = ((bm6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(hm6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(hm6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(hm6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof cm6) {
                w(sb, ((cm6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gj5 gj5Var = (gj5) it.next();
            arrayList.add(gj5Var);
            ArrayList arrayList2 = gj5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // wsd
    public final void a(jk0 jk0Var) {
        for (TL_iv.RichText richText : hm6.p(hm6.n(jk0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override // wsd
    public final void b(h11 h11Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (dk6 dk6Var = (dk6) h11Var.c; dk6Var != null; dk6Var = (dk6) dk6Var.f) {
            if (dk6Var instanceof m86) {
                int B = B(dk6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    tL_pageListItemText.checkbox = true;
                    tL_pageListItemText.checked = B == 1;
                }
                tL_pageListItemText.text = hm6.b(hm6.n(dk6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override // wsd
    public final void f(kb4 kb4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = hm6.b(hm6.l(kb4Var.k));
        String str = kb4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override // wsd
    public final void g(mg5 mg5Var) {
        TL_iv.RichText b = hm6.b(hm6.n(mg5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (mg5Var.g) {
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

    @Override // wsd
    public final void h(dj5 dj5Var) {
        StringBuilder sb = this.d;
        String str = dj5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            yc4.g(th, true);
            sb.append(str);
        }
    }

    @Override // wsd
    public final void j(jq5 jq5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = hm6.b(hm6.l(jq5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override // wsd
    public final void k(f86 f86Var) {
        if (!(f86Var instanceof pkb)) {
            if (!(f86Var instanceof uv5)) {
                v(f86Var);
                return;
            }
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = hm6.h(((uv5) f86Var).g);
            x(pageblockparagraph);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.title = new TL_iv.textEmpty();
        for (dk6 dk6Var = (dk6) ((pkb) f86Var).c; dk6Var != null; dk6Var = (dk6) dk6Var.f) {
            boolean z = dk6Var instanceof zkb;
            if (z || (dk6Var instanceof rkb)) {
                for (dk6 dk6Var2 = (dk6) dk6Var.c; dk6Var2 != null; dk6Var2 = (dk6) dk6Var2.f) {
                    if (dk6Var2 instanceof qlb) {
                        ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        for (dk6 dk6Var3 = (dk6) ((qlb) dk6Var2).c; dk6Var3 != null; dk6Var3 = (dk6) dk6Var3.f) {
                            if (dk6Var3 instanceof xkb) {
                                ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                xkb xkbVar = (xkb) dk6Var3;
                                TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                pagetablecell.header = z || xkbVar.g;
                                vkb vkbVar = xkbVar.h;
                                if (vkbVar == vkb.b) {
                                    pagetablecell.align_center = true;
                                } else if (vkbVar == vkb.c) {
                                    pagetablecell.align_right = true;
                                }
                                pagetablecell.text = hm6.b(hm6.n(xkbVar, null));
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
    @Override // wsd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(zv7 zv7Var) {
        String valueOf;
        int B;
        TL_iv.pageBlockOrderedList pageblockorderedlist = new TL_iv.pageBlockOrderedList();
        boolean z = ((hk0) ((dk6) zv7Var.b)) instanceof sp3;
        int i = zv7Var.g;
        for (dk6 dk6Var = (dk6) zv7Var.c; dk6Var != null; dk6Var = (dk6) dk6Var.f) {
            if (dk6Var instanceof m86) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(dk6Var);
                        TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                        if (B >= 0) {
                            tL_pageListOrderedItemText.checkbox = true;
                            tL_pageListOrderedItemText.checked = B == 1;
                        }
                        tL_pageListOrderedItemText.num = valueOf;
                        tL_pageListOrderedItemText.text = hm6.b(hm6.n(dk6Var, pageblockorderedlist));
                        pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(dk6Var);
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText2 = new TL_iv.TL_pageListOrderedItemText();
                if (B >= 0) {
                }
                tL_pageListOrderedItemText2.num = valueOf;
                tL_pageListOrderedItemText2.text = hm6.b(hm6.n(dk6Var, pageblockorderedlist));
                pageblockorderedlist.items.add(tL_pageListOrderedItemText2);
            }
        }
        x(pageblockorderedlist);
    }

    @Override // wsd
    public final void n(xz7 xz7Var) {
        for (TL_iv.RichText richText : hm6.p(hm6.n(xz7Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override // wsd
    public final void p(ypb ypbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new bm6(length, pageBlock));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            km6 km6Var = this.e;
            int length = sb.length();
            gj5 gj5Var = km6Var.b;
            while (true) {
                gj5 gj5Var2 = gj5Var.e;
                if (gj5Var2 == null) {
                    break;
                } else {
                    gj5Var = gj5Var2;
                }
            }
            if (length > -1) {
                gj5Var.b(length);
            }
            ArrayList arrayList2 = gj5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            km6Var.b = new gj5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            yc4.g(th, true);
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
            bm6 bm6Var = (bm6) obj;
            hashMap.put(Integer.valueOf(bm6Var.b), bm6Var);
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
            gj5 gj5Var3 = (gj5) obj2;
            treeSet.add(Integer.valueOf(gj5Var3.b));
            treeSet.add(Integer.valueOf(gj5Var3.d));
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
                    arrayList5.add((bm6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = hm6.b(hm6.l(trim));
                        arrayList5.add(new bm6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new am6((byte) 0));
        cm6 cm6Var = new cm6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(cm6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            bm6 bm6Var2 = (bm6) obj3;
            while (i3 < arrayList3.size() && ((gj5) arrayList3.get(i3)).b <= bm6Var2.b) {
                int i5 = i3 + 1;
                gj5 gj5Var4 = (gj5) arrayList3.get(i3);
                int i6 = gj5Var4.d;
                int i7 = gj5Var4.b;
                if (i6 >= bm6Var2.b) {
                    while (arrayDeque.peek() != cm6Var && ((cm6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    cm6 cm6Var2 = new cm6(gj5Var4, gj5Var4.d);
                    ((cm6) arrayDeque.peek()).c.add(cm6Var2);
                    arrayDeque.push(cm6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != cm6Var && ((cm6) arrayDeque.peek()).b <= bm6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = bm6Var2.a;
            ((cm6) arrayDeque.peek()).c.add(bm6Var2);
        }
        A(cm6Var.c, this.a, 0);
    }
}

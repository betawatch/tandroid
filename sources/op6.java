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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class op6 extends vyd {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final vp6 e = new vp6(new rif((byte) 20), new ll2((byte) 28));
    public final ArrayDeque f;

    public op6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof mp6) {
                list.add(((mp6) obj).a);
            } else if (obj instanceof np6) {
                C((np6) obj, list, i);
            }
        }
    }

    public static int B(pn6 pn6Var) {
        isb isbVar;
        String str;
        pn6 pn6Var2 = (pn6) pn6Var.c;
        if (!(pn6Var2 instanceof n48)) {
            return -1;
        }
        pn6 pn6Var3 = (pn6) pn6Var2.c;
        if (!(pn6Var3 instanceof isb) || (str = (isbVar = (isb) pn6Var3).g) == null) {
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
        isbVar.g = str.substring(i);
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void C(np6 np6Var, List list, int i) {
        String str;
        qm5 qm5Var = np6Var.a;
        ArrayList arrayList = np6Var.c;
        String str2 = qm5Var.a;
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
            case yt7.w1 /* 112 */:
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
                    Map map = qm5Var.c;
                    int i2 = 0;
                    pageblockdetails.open = map != null && map.containsKey("open");
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof np6;
                        if (z) {
                            np6 np6Var2 = (np6) obj;
                            if ("summary".equalsIgnoreCase(np6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, np6Var2.c);
                                String trim = sb.toString().trim();
                                pageblockdetails.title = trim.isEmpty() ? new TL_iv.textEmpty() : sp6.l(trim);
                            }
                        }
                        if (obj instanceof mp6) {
                            arrayList2.add(((mp6) obj).a);
                        } else if (z) {
                            C((np6) obj, arrayList2, i + 1);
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
            if (obj instanceof mp6) {
                TL_iv.PageBlock pageBlock = ((mp6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(sp6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(sp6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(sp6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof np6) {
                w(sb, ((np6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qm5 qm5Var = (qm5) it.next();
            arrayList.add(qm5Var);
            ArrayList arrayList2 = qm5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // vyd
    public final void a(nl0 nl0Var) {
        for (TL_iv.RichText richText : sp6.p(sp6.n(nl0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override // vyd
    public final void b(k21 k21Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (pn6 pn6Var = (pn6) k21Var.c; pn6Var != null; pn6Var = (pn6) pn6Var.f) {
            if (pn6Var instanceof xb6) {
                int B = B(pn6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    tL_pageListItemText.checkbox = true;
                    tL_pageListItemText.checked = B == 1;
                }
                tL_pageListItemText.text = sp6.b(sp6.n(pn6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override // vyd
    public final void f(ud4 ud4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = sp6.b(sp6.l(ud4Var.k));
        String str = ud4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override // vyd
    public final void g(xj5 xj5Var) {
        TL_iv.RichText b = sp6.b(sp6.n(xj5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (xj5Var.g) {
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

    @Override // vyd
    public final void h(nm5 nm5Var) {
        StringBuilder sb = this.d;
        String str = nm5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            if4.g(th, true);
            sb.append(str);
        }
    }

    @Override // vyd
    public final void j(tt5 tt5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = sp6.b(sp6.l(tt5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override // vyd
    public final void k(qb6 qb6Var) {
        if (!(qb6Var instanceof rpb)) {
            if (!(qb6Var instanceof gz5)) {
                v(qb6Var);
                return;
            }
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = sp6.h(((gz5) qb6Var).g);
            x(pageblockparagraph);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.title = new TL_iv.textEmpty();
        for (pn6 pn6Var = (pn6) ((rpb) qb6Var).c; pn6Var != null; pn6Var = (pn6) pn6Var.f) {
            boolean z = pn6Var instanceof cqb;
            if (z || (pn6Var instanceof tpb)) {
                for (pn6 pn6Var2 = (pn6) pn6Var.c; pn6Var2 != null; pn6Var2 = (pn6) pn6Var2.f) {
                    if (pn6Var2 instanceof tqb) {
                        ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        for (pn6 pn6Var3 = (pn6) ((tqb) pn6Var2).c; pn6Var3 != null; pn6Var3 = (pn6) pn6Var3.f) {
                            if (pn6Var3 instanceof aqb) {
                                ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                aqb aqbVar = (aqb) pn6Var3;
                                TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                pagetablecell.header = z || aqbVar.g;
                                ypb ypbVar = aqbVar.h;
                                if (ypbVar == ypb.b) {
                                    pagetablecell.align_center = true;
                                } else if (ypbVar == ypb.c) {
                                    pagetablecell.align_right = true;
                                }
                                pagetablecell.text = sp6.b(sp6.n(aqbVar, null));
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
    @Override // vyd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(q08 q08Var) {
        String valueOf;
        int B;
        TL_iv.pageBlockOrderedList pageblockorderedlist = new TL_iv.pageBlockOrderedList();
        boolean z = ((ll0) ((pn6) q08Var.b)) instanceof pr3;
        int i = q08Var.g;
        for (pn6 pn6Var = (pn6) q08Var.c; pn6Var != null; pn6Var = (pn6) pn6Var.f) {
            if (pn6Var instanceof xb6) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(pn6Var);
                        TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                        if (B >= 0) {
                            tL_pageListOrderedItemText.checkbox = true;
                            tL_pageListOrderedItemText.checked = B == 1;
                        }
                        tL_pageListOrderedItemText.num = valueOf;
                        tL_pageListOrderedItemText.text = sp6.b(sp6.n(pn6Var, pageblockorderedlist));
                        pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(pn6Var);
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText2 = new TL_iv.TL_pageListOrderedItemText();
                if (B >= 0) {
                }
                tL_pageListOrderedItemText2.num = valueOf;
                tL_pageListOrderedItemText2.text = sp6.b(sp6.n(pn6Var, pageblockorderedlist));
                pageblockorderedlist.items.add(tL_pageListOrderedItemText2);
            }
        }
        x(pageblockorderedlist);
    }

    @Override // vyd
    public final void n(n48 n48Var) {
        for (TL_iv.RichText richText : sp6.p(sp6.n(n48Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override // vyd
    public final void p(bvb bvbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new mp6(length, pageBlock));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            vp6 vp6Var = this.e;
            int length = sb.length();
            qm5 qm5Var = vp6Var.b;
            while (true) {
                qm5 qm5Var2 = qm5Var.e;
                if (qm5Var2 == null) {
                    break;
                } else {
                    qm5Var = qm5Var2;
                }
            }
            if (length > -1) {
                qm5Var.b(length);
            }
            ArrayList arrayList2 = qm5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            vp6Var.b = new qm5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            if4.g(th, true);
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
            mp6 mp6Var = (mp6) obj;
            hashMap.put(Integer.valueOf(mp6Var.b), mp6Var);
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
            qm5 qm5Var3 = (qm5) obj2;
            treeSet.add(Integer.valueOf(qm5Var3.b));
            treeSet.add(Integer.valueOf(qm5Var3.d));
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
                    arrayList5.add((mp6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = sp6.b(sp6.l(trim));
                        arrayList5.add(new mp6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new sd6((byte) 2));
        np6 np6Var = new np6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(np6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            mp6 mp6Var2 = (mp6) obj3;
            while (i3 < arrayList3.size() && ((qm5) arrayList3.get(i3)).b <= mp6Var2.b) {
                int i5 = i3 + 1;
                qm5 qm5Var4 = (qm5) arrayList3.get(i3);
                int i6 = qm5Var4.d;
                int i7 = qm5Var4.b;
                if (i6 >= mp6Var2.b) {
                    while (arrayDeque.peek() != np6Var && ((np6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    np6 np6Var2 = new np6(qm5Var4, qm5Var4.d);
                    ((np6) arrayDeque.peek()).c.add(np6Var2);
                    arrayDeque.push(np6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != np6Var && ((np6) arrayDeque.peek()).b <= mp6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = mp6Var2.a;
            ((np6) arrayDeque.peek()).c.add(mp6Var2);
        }
        A(np6Var.c, this.a, 0);
    }
}

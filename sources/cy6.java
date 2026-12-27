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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cy6 extends iwf {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final jy6 e = new jy6(new nch((byte) 21), new gph((byte) 28));
    public final ArrayDeque f;

    public cy6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof ay6) {
                list.add(((ay6) obj).a);
            } else if (obj instanceof by6) {
                C((by6) obj, list, i);
            }
        }
    }

    public static int B(cw6 cw6Var) {
        wmd wmdVar;
        String str;
        cw6 cw6Var2 = (cw6) cw6Var.c;
        if (!(cw6Var2 instanceof pd8)) {
            return -1;
        }
        cw6 cw6Var3 = (cw6) cw6Var2.c;
        if (!(cw6Var3 instanceof wmd) || (str = (wmdVar = (wmd) cw6Var3).g) == null) {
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
        wmdVar.g = str.substring(i);
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void C(by6 by6Var, List list, int i) {
        String str;
        hu5 hu5Var = by6Var.a;
        ArrayList arrayList = by6Var.c;
        String str2 = hu5Var.a;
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
            case q28.w1 /* 112 */:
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
                    Map map = hu5Var.c;
                    int i2 = 0;
                    pageblockdetails.open = map != null && map.containsKey("open");
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof by6;
                        if (z) {
                            by6 by6Var2 = (by6) obj;
                            if ("summary".equalsIgnoreCase(by6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, by6Var2.c);
                                String trim = sb.toString().trim();
                                pageblockdetails.title = trim.isEmpty() ? new TL_iv.textEmpty() : gy6.l(trim);
                            }
                        }
                        if (obj instanceof ay6) {
                            arrayList2.add(((ay6) obj).a);
                        } else if (z) {
                            C((by6) obj, arrayList2, i + 1);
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
            if (obj instanceof ay6) {
                TL_iv.PageBlock pageBlock = ((ay6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(gy6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(gy6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(gy6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof by6) {
                w(sb, ((by6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hu5 hu5Var = (hu5) it.next();
            arrayList.add(hu5Var);
            ArrayList arrayList2 = hu5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // iwf
    public final void a(gn0 gn0Var) {
        for (TL_iv.RichText richText : gy6.p(gy6.n(gn0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override // iwf
    public final void b(a41 a41Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (cw6 cw6Var = (cw6) a41Var.c; cw6Var != null; cw6Var = (cw6) cw6Var.f) {
            if (cw6Var instanceof hk6) {
                int B = B(cw6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    tL_pageListItemText.checkbox = true;
                    tL_pageListItemText.checked = B == 1;
                }
                tL_pageListItemText.text = gy6.b(gy6.n(cw6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override // iwf
    public final void f(xi4 xi4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = gy6.b(gy6.l(xi4Var.k));
        String str = xi4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override // iwf
    public final void g(or5 or5Var) {
        TL_iv.RichText b = gy6.b(gy6.n(or5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (or5Var.g) {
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

    @Override // iwf
    public final void h(eu5 eu5Var) {
        StringBuilder sb = this.d;
        String str = eu5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            lk4.g(th, true);
            sb.append(str);
        }
    }

    @Override // iwf
    public final void j(o16 o16Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = gy6.b(gy6.l(o16Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override // iwf
    public final void k(ak6 ak6Var) {
        if (!(ak6Var instanceof gkd)) {
            if (!(ak6Var instanceof m76)) {
                v(ak6Var);
                return;
            }
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = gy6.h(((m76) ak6Var).g);
            x(pageblockparagraph);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.title = new TL_iv.textEmpty();
        for (cw6 cw6Var = (cw6) ((gkd) ak6Var).c; cw6Var != null; cw6Var = (cw6) cw6Var.f) {
            boolean z = cw6Var instanceof rkd;
            if (z || (cw6Var instanceof ikd)) {
                for (cw6 cw6Var2 = (cw6) cw6Var.c; cw6Var2 != null; cw6Var2 = (cw6) cw6Var2.f) {
                    if (cw6Var2 instanceof ild) {
                        ArrayList<d5c> arrayList = pageblocktable.rows;
                        d5c d5cVar = new d5c();
                        for (cw6 cw6Var3 = (cw6) ((ild) cw6Var2).c; cw6Var3 != null; cw6Var3 = (cw6) cw6Var3.f) {
                            if (cw6Var3 instanceof pkd) {
                                ArrayList<TL_iv.pageTableCell> arrayList2 = d5cVar.cells;
                                pkd pkdVar = (pkd) cw6Var3;
                                TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                pagetablecell.header = z || pkdVar.g;
                                nkd nkdVar = pkdVar.h;
                                if (nkdVar == nkd.b) {
                                    pagetablecell.align_center = true;
                                } else if (nkdVar == nkd.c) {
                                    pagetablecell.align_right = true;
                                }
                                pagetablecell.text = gy6.b(gy6.n(pkdVar, null));
                                pagetablecell.flags |= 128;
                                arrayList2.add(pagetablecell);
                            }
                        }
                        arrayList.add(d5cVar);
                    }
                }
            }
        }
        x(pageblocktable);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    @Override // iwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(r98 r98Var) {
        String valueOf;
        int B;
        TL_iv.pageBlockOrderedList pageblockorderedlist = new TL_iv.pageBlockOrderedList();
        boolean z = ((en0) ((cw6) r98Var.b)) instanceof xv3;
        int i = r98Var.g;
        for (cw6 cw6Var = (cw6) r98Var.c; cw6Var != null; cw6Var = (cw6) cw6Var.f) {
            if (cw6Var instanceof hk6) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(cw6Var);
                        TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                        if (B >= 0) {
                            tL_pageListOrderedItemText.checkbox = true;
                            tL_pageListOrderedItemText.checked = B == 1;
                        }
                        tL_pageListOrderedItemText.num = valueOf;
                        tL_pageListOrderedItemText.text = gy6.b(gy6.n(cw6Var, pageblockorderedlist));
                        pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(cw6Var);
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText2 = new TL_iv.TL_pageListOrderedItemText();
                if (B >= 0) {
                }
                tL_pageListOrderedItemText2.num = valueOf;
                tL_pageListOrderedItemText2.text = gy6.b(gy6.n(cw6Var, pageblockorderedlist));
                pageblockorderedlist.items.add(tL_pageListOrderedItemText2);
            }
        }
        x(pageblockorderedlist);
    }

    @Override // iwf
    public final void n(pd8 pd8Var) {
        for (TL_iv.RichText richText : gy6.p(gy6.n(pd8Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override // iwf
    public final void p(ppd ppdVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new ay6(length, pageBlock));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            jy6 jy6Var = this.e;
            int length = sb.length();
            hu5 hu5Var = jy6Var.b;
            while (true) {
                hu5 hu5Var2 = hu5Var.e;
                if (hu5Var2 == null) {
                    break;
                } else {
                    hu5Var = hu5Var2;
                }
            }
            if (length > -1) {
                hu5Var.b(length);
            }
            ArrayList arrayList2 = hu5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            jy6Var.b = new hu5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            lk4.g(th, true);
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
            ay6 ay6Var = (ay6) obj;
            hashMap.put(Integer.valueOf(ay6Var.b), ay6Var);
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
            hu5 hu5Var3 = (hu5) obj2;
            treeSet.add(Integer.valueOf(hu5Var3.b));
            treeSet.add(Integer.valueOf(hu5Var3.d));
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
                    arrayList5.add((ay6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = gy6.b(gy6.l(trim));
                        arrayList5.add(new ay6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new am6((byte) 3));
        by6 by6Var = new by6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(by6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            ay6 ay6Var2 = (ay6) obj3;
            while (i3 < arrayList3.size() && ((hu5) arrayList3.get(i3)).b <= ay6Var2.b) {
                int i5 = i3 + 1;
                hu5 hu5Var4 = (hu5) arrayList3.get(i3);
                int i6 = hu5Var4.d;
                int i7 = hu5Var4.b;
                if (i6 >= ay6Var2.b) {
                    while (arrayDeque.peek() != by6Var && ((by6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    by6 by6Var2 = new by6(hu5Var4, hu5Var4.d);
                    ((by6) arrayDeque.peek()).c.add(by6Var2);
                    arrayDeque.push(by6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != by6Var && ((by6) arrayDeque.peek()).b <= ay6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = ay6Var2.a;
            ((by6) arrayDeque.peek()).c.add(ay6Var2);
        }
        A(by6Var.c, this.a, 0);
    }
}

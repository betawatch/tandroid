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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tr6 extends n1e {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final as6 e = new as6(new ilf((byte) 20), new bm2((byte) 28));
    public final ArrayDeque f;

    public tr6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof rr6) {
                list.add(((rr6) obj).a);
            } else if (obj instanceof sr6) {
                C((sr6) obj, list, i);
            }
        }
    }

    public static int B(up6 up6Var) {
        yub yubVar;
        String str;
        up6 up6Var2 = (up6) up6Var.c;
        if (!(up6Var2 instanceof r68)) {
            return -1;
        }
        up6 up6Var3 = (up6) up6Var2.c;
        if (!(up6Var3 instanceof yub) || (str = (yubVar = (yub) up6Var3).g) == null) {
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
        yubVar.g = str.substring(i);
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void C(sr6 sr6Var, List list, int i) {
        String str;
        to5 to5Var = sr6Var.a;
        ArrayList arrayList = sr6Var.c;
        String str2 = to5Var.a;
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
            case uv7.w1 /* 112 */:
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
                    Map map = to5Var.c;
                    int i2 = 0;
                    pageblockdetails.open = map != null && map.containsKey("open");
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof sr6;
                        if (z) {
                            sr6 sr6Var2 = (sr6) obj;
                            if ("summary".equalsIgnoreCase(sr6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, sr6Var2.c);
                                String trim = sb.toString().trim();
                                pageblockdetails.title = trim.isEmpty() ? new TL_iv.textEmpty() : xr6.l(trim);
                            }
                        }
                        if (obj instanceof rr6) {
                            arrayList2.add(((rr6) obj).a);
                        } else if (z) {
                            C((sr6) obj, arrayList2, i + 1);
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
            if (obj instanceof rr6) {
                TL_iv.PageBlock pageBlock = ((rr6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(xr6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(xr6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(xr6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof sr6) {
                w(sb, ((sr6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            to5 to5Var = (to5) it.next();
            arrayList.add(to5Var);
            ArrayList arrayList2 = to5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // n1e
    public final void a(tl0 tl0Var) {
        for (TL_iv.RichText richText : xr6.p(xr6.n(tl0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override // n1e
    public final void b(p21 p21Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (up6 up6Var = (up6) p21Var.c; up6Var != null; up6Var = (up6) up6Var.f) {
            if (up6Var instanceof ce6) {
                int B = B(up6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    tL_pageListItemText.checkbox = true;
                    tL_pageListItemText.checked = B == 1;
                }
                tL_pageListItemText.text = xr6.b(xr6.n(up6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override // n1e
    public final void f(oe4 oe4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = xr6.b(xr6.l(oe4Var.k));
        String str = oe4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override // n1e
    public final void g(am5 am5Var) {
        TL_iv.RichText b = xr6.b(xr6.n(am5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (am5Var.g) {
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

    @Override // n1e
    public final void h(qo5 qo5Var) {
        StringBuilder sb = this.d;
        String str = qo5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            cg4.g(th, true);
            sb.append(str);
        }
    }

    @Override // n1e
    public final void j(wv5 wv5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = xr6.b(xr6.l(wv5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override // n1e
    public final void k(vd6 vd6Var) {
        if (!(vd6Var instanceof isb)) {
            if (!(vd6Var instanceof j16)) {
                v(vd6Var);
                return;
            }
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = xr6.h(((j16) vd6Var).g);
            x(pageblockparagraph);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.title = new TL_iv.textEmpty();
        for (up6 up6Var = (up6) ((isb) vd6Var).c; up6Var != null; up6Var = (up6) up6Var.f) {
            boolean z = up6Var instanceof tsb;
            if (z || (up6Var instanceof ksb)) {
                for (up6 up6Var2 = (up6) up6Var.c; up6Var2 != null; up6Var2 = (up6) up6Var2.f) {
                    if (up6Var2 instanceof ktb) {
                        ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        for (up6 up6Var3 = (up6) ((ktb) up6Var2).c; up6Var3 != null; up6Var3 = (up6) up6Var3.f) {
                            if (up6Var3 instanceof rsb) {
                                ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                rsb rsbVar = (rsb) up6Var3;
                                TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                pagetablecell.header = z || rsbVar.g;
                                psb psbVar = rsbVar.h;
                                if (psbVar == psb.b) {
                                    pagetablecell.align_center = true;
                                } else if (psbVar == psb.c) {
                                    pagetablecell.align_right = true;
                                }
                                pagetablecell.text = xr6.b(xr6.n(rsbVar, null));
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
    @Override // n1e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(u28 u28Var) {
        String valueOf;
        int B;
        TL_iv.pageBlockOrderedList pageblockorderedlist = new TL_iv.pageBlockOrderedList();
        boolean z = ((rl0) ((up6) u28Var.b)) instanceof is3;
        int i = u28Var.g;
        for (up6 up6Var = (up6) u28Var.c; up6Var != null; up6Var = (up6) up6Var.f) {
            if (up6Var instanceof ce6) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(up6Var);
                        TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                        if (B >= 0) {
                            tL_pageListOrderedItemText.checkbox = true;
                            tL_pageListOrderedItemText.checked = B == 1;
                        }
                        tL_pageListOrderedItemText.num = valueOf;
                        tL_pageListOrderedItemText.text = xr6.b(xr6.n(up6Var, pageblockorderedlist));
                        pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(up6Var);
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText2 = new TL_iv.TL_pageListOrderedItemText();
                if (B >= 0) {
                }
                tL_pageListOrderedItemText2.num = valueOf;
                tL_pageListOrderedItemText2.text = xr6.b(xr6.n(up6Var, pageblockorderedlist));
                pageblockorderedlist.items.add(tL_pageListOrderedItemText2);
            }
        }
        x(pageblockorderedlist);
    }

    @Override // n1e
    public final void n(r68 r68Var) {
        for (TL_iv.RichText richText : xr6.p(xr6.n(r68Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override // n1e
    public final void p(qxb qxbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new rr6(length, pageBlock));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            as6 as6Var = this.e;
            int length = sb.length();
            to5 to5Var = as6Var.b;
            while (true) {
                to5 to5Var2 = to5Var.e;
                if (to5Var2 == null) {
                    break;
                } else {
                    to5Var = to5Var2;
                }
            }
            if (length > -1) {
                to5Var.b(length);
            }
            ArrayList arrayList2 = to5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            as6Var.b = new to5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            cg4.g(th, true);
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
            rr6 rr6Var = (rr6) obj;
            hashMap.put(Integer.valueOf(rr6Var.b), rr6Var);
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
            to5 to5Var3 = (to5) obj2;
            treeSet.add(Integer.valueOf(to5Var3.b));
            treeSet.add(Integer.valueOf(to5Var3.d));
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
                    arrayList5.add((rr6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = xr6.b(xr6.l(trim));
                        arrayList5.add(new rr6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new wf6((byte) 3));
        sr6 sr6Var = new sr6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(sr6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            rr6 rr6Var2 = (rr6) obj3;
            while (i3 < arrayList3.size() && ((to5) arrayList3.get(i3)).b <= rr6Var2.b) {
                int i5 = i3 + 1;
                to5 to5Var4 = (to5) arrayList3.get(i3);
                int i6 = to5Var4.d;
                int i7 = to5Var4.b;
                if (i6 >= rr6Var2.b) {
                    while (arrayDeque.peek() != sr6Var && ((sr6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    sr6 sr6Var2 = new sr6(to5Var4, to5Var4.d);
                    ((sr6) arrayDeque.peek()).c.add(sr6Var2);
                    arrayDeque.push(sr6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != sr6Var && ((sr6) arrayDeque.peek()).b <= rr6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = rr6Var2.a;
            ((sr6) arrayDeque.peek()).c.add(rr6Var2);
        }
        A(sr6Var.c, this.a, 0);
    }
}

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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rr6 extends l1e {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final yr6 e = new yr6(new glf((byte) 20), new bm2((byte) 28));
    public final ArrayDeque f;

    public rr6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof pr6) {
                list.add(((pr6) obj).a);
            } else if (obj instanceof qr6) {
                C((qr6) obj, list, i);
            }
        }
    }

    public static int B(sp6 sp6Var) {
        wub wubVar;
        String str;
        sp6 sp6Var2 = (sp6) sp6Var.c;
        if (!(sp6Var2 instanceof p68)) {
            return -1;
        }
        sp6 sp6Var3 = (sp6) sp6Var2.c;
        if (!(sp6Var3 instanceof wub) || (str = (wubVar = (wub) sp6Var3).g) == null) {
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
        wubVar.g = str.substring(i);
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void C(qr6 qr6Var, List list, int i) {
        String str;
        ro5 ro5Var = qr6Var.a;
        ArrayList arrayList = qr6Var.c;
        String str2 = ro5Var.a;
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
            case sv7.w1 /* 112 */:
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
                    Map map = ro5Var.c;
                    int i2 = 0;
                    pageblockdetails.open = map != null && map.containsKey("open");
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof qr6;
                        if (z) {
                            qr6 qr6Var2 = (qr6) obj;
                            if ("summary".equalsIgnoreCase(qr6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, qr6Var2.c);
                                String trim = sb.toString().trim();
                                pageblockdetails.title = trim.isEmpty() ? new TL_iv.textEmpty() : vr6.l(trim);
                            }
                        }
                        if (obj instanceof pr6) {
                            arrayList2.add(((pr6) obj).a);
                        } else if (z) {
                            C((qr6) obj, arrayList2, i + 1);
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
            if (obj instanceof pr6) {
                TL_iv.PageBlock pageBlock = ((pr6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(vr6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(vr6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(vr6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof qr6) {
                w(sb, ((qr6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ro5 ro5Var = (ro5) it.next();
            arrayList.add(ro5Var);
            ArrayList arrayList2 = ro5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // l1e
    public final void a(tl0 tl0Var) {
        for (TL_iv.RichText richText : vr6.p(vr6.n(tl0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override // l1e
    public final void b(p21 p21Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (sp6 sp6Var = (sp6) p21Var.c; sp6Var != null; sp6Var = (sp6) sp6Var.f) {
            if (sp6Var instanceof ae6) {
                int B = B(sp6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    tL_pageListItemText.checkbox = true;
                    tL_pageListItemText.checked = B == 1;
                }
                tL_pageListItemText.text = vr6.b(vr6.n(sp6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override // l1e
    public final void f(oe4 oe4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = vr6.b(vr6.l(oe4Var.k));
        String str = oe4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override // l1e
    public final void g(yl5 yl5Var) {
        TL_iv.RichText b = vr6.b(vr6.n(yl5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (yl5Var.g) {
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

    @Override // l1e
    public final void h(oo5 oo5Var) {
        StringBuilder sb = this.d;
        String str = oo5Var.g;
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

    @Override // l1e
    public final void j(uv5 uv5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = vr6.b(vr6.l(uv5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override // l1e
    public final void k(td6 td6Var) {
        if (!(td6Var instanceof fsb)) {
            if (!(td6Var instanceof h16)) {
                v(td6Var);
                return;
            }
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = vr6.h(((h16) td6Var).g);
            x(pageblockparagraph);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.title = new TL_iv.textEmpty();
        for (sp6 sp6Var = (sp6) ((fsb) td6Var).c; sp6Var != null; sp6Var = (sp6) sp6Var.f) {
            boolean z = sp6Var instanceof qsb;
            if (z || (sp6Var instanceof hsb)) {
                for (sp6 sp6Var2 = (sp6) sp6Var.c; sp6Var2 != null; sp6Var2 = (sp6) sp6Var2.f) {
                    if (sp6Var2 instanceof htb) {
                        ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        for (sp6 sp6Var3 = (sp6) ((htb) sp6Var2).c; sp6Var3 != null; sp6Var3 = (sp6) sp6Var3.f) {
                            if (sp6Var3 instanceof osb) {
                                ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                osb osbVar = (osb) sp6Var3;
                                TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                pagetablecell.header = z || osbVar.g;
                                msb msbVar = osbVar.h;
                                if (msbVar == msb.b) {
                                    pagetablecell.align_center = true;
                                } else if (msbVar == msb.c) {
                                    pagetablecell.align_right = true;
                                }
                                pagetablecell.text = vr6.b(vr6.n(osbVar, null));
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
    @Override // l1e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(r28 r28Var) {
        String valueOf;
        int B;
        TL_iv.pageBlockOrderedList pageblockorderedlist = new TL_iv.pageBlockOrderedList();
        boolean z = ((rl0) ((sp6) r28Var.b)) instanceof is3;
        int i = r28Var.g;
        for (sp6 sp6Var = (sp6) r28Var.c; sp6Var != null; sp6Var = (sp6) sp6Var.f) {
            if (sp6Var instanceof ae6) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(sp6Var);
                        TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                        if (B >= 0) {
                            tL_pageListOrderedItemText.checkbox = true;
                            tL_pageListOrderedItemText.checked = B == 1;
                        }
                        tL_pageListOrderedItemText.num = valueOf;
                        tL_pageListOrderedItemText.text = vr6.b(vr6.n(sp6Var, pageblockorderedlist));
                        pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(sp6Var);
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText2 = new TL_iv.TL_pageListOrderedItemText();
                if (B >= 0) {
                }
                tL_pageListOrderedItemText2.num = valueOf;
                tL_pageListOrderedItemText2.text = vr6.b(vr6.n(sp6Var, pageblockorderedlist));
                pageblockorderedlist.items.add(tL_pageListOrderedItemText2);
            }
        }
        x(pageblockorderedlist);
    }

    @Override // l1e
    public final void n(p68 p68Var) {
        for (TL_iv.RichText richText : vr6.p(vr6.n(p68Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override // l1e
    public final void p(oxb oxbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new pr6(length, pageBlock));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            yr6 yr6Var = this.e;
            int length = sb.length();
            ro5 ro5Var = yr6Var.b;
            while (true) {
                ro5 ro5Var2 = ro5Var.e;
                if (ro5Var2 == null) {
                    break;
                } else {
                    ro5Var = ro5Var2;
                }
            }
            if (length > -1) {
                ro5Var.b(length);
            }
            ArrayList arrayList2 = ro5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            yr6Var.b = new ro5("", 0, Collections.EMPTY_MAP, null);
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
            pr6 pr6Var = (pr6) obj;
            hashMap.put(Integer.valueOf(pr6Var.b), pr6Var);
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
            ro5 ro5Var3 = (ro5) obj2;
            treeSet.add(Integer.valueOf(ro5Var3.b));
            treeSet.add(Integer.valueOf(ro5Var3.d));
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
                    arrayList5.add((pr6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = vr6.b(vr6.l(trim));
                        arrayList5.add(new pr6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new uf6((byte) 3));
        qr6 qr6Var = new qr6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(qr6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            pr6 pr6Var2 = (pr6) obj3;
            while (i3 < arrayList3.size() && ((ro5) arrayList3.get(i3)).b <= pr6Var2.b) {
                int i5 = i3 + 1;
                ro5 ro5Var4 = (ro5) arrayList3.get(i3);
                int i6 = ro5Var4.d;
                int i7 = ro5Var4.b;
                if (i6 >= pr6Var2.b) {
                    while (arrayDeque.peek() != qr6Var && ((qr6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    qr6 qr6Var2 = new qr6(ro5Var4, ro5Var4.d);
                    ((qr6) arrayDeque.peek()).c.add(qr6Var2);
                    arrayDeque.push(qr6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != qr6Var && ((qr6) arrayDeque.peek()).b <= pr6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = pr6Var2.a;
            ((qr6) arrayDeque.peek()).c.add(pr6Var2);
        }
        A(qr6Var.c, this.a, 0);
    }
}

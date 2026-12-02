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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class do6 extends cwd {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final ko6 e = new ko6(new xff((byte) 20), new tk2((byte) 28));
    public final ArrayDeque f;

    public do6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof bo6) {
                list.add(((bo6) obj).a);
            } else if (obj instanceof co6) {
                C((co6) obj, list, i);
            }
        }
    }

    public static int B(em6 em6Var) {
        vpb vpbVar;
        String str;
        em6 em6Var2 = (em6) em6Var.c;
        if (!(em6Var2 instanceof j28)) {
            return -1;
        }
        em6 em6Var3 = (em6) em6Var2.c;
        if (!(em6Var3 instanceof vpb) || (str = (vpbVar = (vpb) em6Var3).g) == null) {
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
        vpbVar.g = str.substring(i);
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void C(co6 co6Var, List list, int i) {
        String str;
        hl5 hl5Var = co6Var.a;
        ArrayList arrayList = co6Var.c;
        String str2 = hl5Var.a;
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
            case or7.w1 /* 112 */:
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
                    Map map = hl5Var.c;
                    int i2 = 0;
                    pageblockdetails.open = map != null && map.containsKey("open");
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof co6;
                        if (z) {
                            co6 co6Var2 = (co6) obj;
                            if ("summary".equalsIgnoreCase(co6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, co6Var2.c);
                                String trim = sb.toString().trim();
                                pageblockdetails.title = trim.isEmpty() ? new TL_iv.textEmpty() : ho6.l(trim);
                            }
                        }
                        if (obj instanceof bo6) {
                            arrayList2.add(((bo6) obj).a);
                        } else if (z) {
                            C((co6) obj, arrayList2, i + 1);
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
            if (obj instanceof bo6) {
                TL_iv.PageBlock pageBlock = ((bo6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ho6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ho6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ho6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof co6) {
                w(sb, ((co6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hl5 hl5Var = (hl5) it.next();
            arrayList.add(hl5Var);
            ArrayList arrayList2 = hl5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // cwd
    public final void a(uk0 uk0Var) {
        for (TL_iv.RichText richText : ho6.p(ho6.n(uk0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override // cwd
    public final void b(s11 s11Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (em6 em6Var = (em6) s11Var.c; em6Var != null; em6Var = (em6) em6Var.f) {
            if (em6Var instanceof na6) {
                int B = B(em6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    tL_pageListItemText.checkbox = true;
                    tL_pageListItemText.checked = B == 1;
                }
                tL_pageListItemText.text = ho6.b(ho6.n(em6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override // cwd
    public final void f(lc4 lc4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = ho6.b(ho6.l(lc4Var.k));
        String str = lc4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override // cwd
    public final void g(ni5 ni5Var) {
        TL_iv.RichText b = ho6.b(ho6.n(ni5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (ni5Var.g) {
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

    @Override // cwd
    public final void h(el5 el5Var) {
        StringBuilder sb = this.d;
        String str = el5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            zd4.g(th, true);
            sb.append(str);
        }
    }

    @Override // cwd
    public final void j(js5 js5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = ho6.b(ho6.l(js5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override // cwd
    public final void k(ga6 ga6Var) {
        if (!(ga6Var instanceof dnb)) {
            if (!(ga6Var instanceof vx5)) {
                v(ga6Var);
                return;
            }
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = ho6.h(((vx5) ga6Var).g);
            x(pageblockparagraph);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.title = new TL_iv.textEmpty();
        for (em6 em6Var = (em6) ((dnb) ga6Var).c; em6Var != null; em6Var = (em6) em6Var.f) {
            boolean z = em6Var instanceof onb;
            if (z || (em6Var instanceof fnb)) {
                for (em6 em6Var2 = (em6) em6Var.c; em6Var2 != null; em6Var2 = (em6) em6Var2.f) {
                    if (em6Var2 instanceof fob) {
                        ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        for (em6 em6Var3 = (em6) ((fob) em6Var2).c; em6Var3 != null; em6Var3 = (em6) em6Var3.f) {
                            if (em6Var3 instanceof mnb) {
                                ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                mnb mnbVar = (mnb) em6Var3;
                                TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                pagetablecell.header = z || mnbVar.g;
                                knb knbVar = mnbVar.h;
                                if (knbVar == knb.b) {
                                    pagetablecell.align_center = true;
                                } else if (knbVar == knb.c) {
                                    pagetablecell.align_right = true;
                                }
                                pagetablecell.text = ho6.b(ho6.n(mnbVar, null));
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
    @Override // cwd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(ly7 ly7Var) {
        String valueOf;
        int B;
        TL_iv.pageBlockOrderedList pageblockorderedlist = new TL_iv.pageBlockOrderedList();
        boolean z = ((sk0) ((em6) ly7Var.b)) instanceof oq3;
        int i = ly7Var.g;
        for (em6 em6Var = (em6) ly7Var.c; em6Var != null; em6Var = (em6) em6Var.f) {
            if (em6Var instanceof na6) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(em6Var);
                        TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                        if (B >= 0) {
                            tL_pageListOrderedItemText.checkbox = true;
                            tL_pageListOrderedItemText.checked = B == 1;
                        }
                        tL_pageListOrderedItemText.num = valueOf;
                        tL_pageListOrderedItemText.text = ho6.b(ho6.n(em6Var, pageblockorderedlist));
                        pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(em6Var);
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText2 = new TL_iv.TL_pageListOrderedItemText();
                if (B >= 0) {
                }
                tL_pageListOrderedItemText2.num = valueOf;
                tL_pageListOrderedItemText2.text = ho6.b(ho6.n(em6Var, pageblockorderedlist));
                pageblockorderedlist.items.add(tL_pageListOrderedItemText2);
            }
        }
        x(pageblockorderedlist);
    }

    @Override // cwd
    public final void n(j28 j28Var) {
        for (TL_iv.RichText richText : ho6.p(ho6.n(j28Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override // cwd
    public final void p(nsb nsbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new bo6(length, pageBlock));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            ko6 ko6Var = this.e;
            int length = sb.length();
            hl5 hl5Var = ko6Var.b;
            while (true) {
                hl5 hl5Var2 = hl5Var.e;
                if (hl5Var2 == null) {
                    break;
                } else {
                    hl5Var = hl5Var2;
                }
            }
            if (length > -1) {
                hl5Var.b(length);
            }
            ArrayList arrayList2 = hl5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            ko6Var.b = new hl5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            zd4.g(th, true);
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
            bo6 bo6Var = (bo6) obj;
            hashMap.put(Integer.valueOf(bo6Var.b), bo6Var);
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
            hl5 hl5Var3 = (hl5) obj2;
            treeSet.add(Integer.valueOf(hl5Var3.b));
            treeSet.add(Integer.valueOf(hl5Var3.d));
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
                    arrayList5.add((bo6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = ho6.b(ho6.l(trim));
                        arrayList5.add(new bo6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new ic6((byte) 2));
        co6 co6Var = new co6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(co6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            bo6 bo6Var2 = (bo6) obj3;
            while (i3 < arrayList3.size() && ((hl5) arrayList3.get(i3)).b <= bo6Var2.b) {
                int i5 = i3 + 1;
                hl5 hl5Var4 = (hl5) arrayList3.get(i3);
                int i6 = hl5Var4.d;
                int i7 = hl5Var4.b;
                if (i6 >= bo6Var2.b) {
                    while (arrayDeque.peek() != co6Var && ((co6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    co6 co6Var2 = new co6(hl5Var4, hl5Var4.d);
                    ((co6) arrayDeque.peek()).c.add(co6Var2);
                    arrayDeque.push(co6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != co6Var && ((co6) arrayDeque.peek()).b <= bo6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = bo6Var2.a;
            ((co6) arrayDeque.peek()).c.add(bo6Var2);
        }
        A(co6Var.c, this.a, 0);
    }
}

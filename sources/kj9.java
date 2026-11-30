// default package

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class kj9 {
    public final t29 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final d89 g = new d89(this, 9);
    public jj9 d = b();

    public kj9(t29 t29Var) {
        this.a = t29Var;
    }

    public static void e(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            if (pageBlock.text == null) {
                pageBlock.text = new TL_iv.textEmpty();
            }
            if (pageBlock.caption == null) {
                TL_iv.PageCaption pageCaption = new TL_iv.PageCaption();
                pageCaption.text = new TL_iv.textEmpty();
                pageCaption.credit = new TL_iv.textEmpty();
                pageBlock.caption = pageCaption;
            }
            int i = 0;
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
                if (pageblockblockquote.caption == null) {
                    pageblockblockquote.caption = new TL_iv.textEmpty();
                }
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                ArrayList<TL_iv.PageBlock> arrayList = pageblockblockquoteblocks.blocks;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    pageblockblockquoteblocks.blocks = arrayList;
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    TL_iv.PageBlock pageBlock2 = arrayList.get(i2);
                    i2++;
                    e(pageBlock2);
                }
                if (pageblockblockquoteblocks.caption == null) {
                    pageblockblockquoteblocks.caption = new TL_iv.textEmpty();
                }
            } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                if (pageblockpullquote.caption == null) {
                    pageblockpullquote.caption = new TL_iv.textEmpty();
                }
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (pageblockpreformatted.language == null) {
                    pageblockpreformatted.language = "";
                    return;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockMath) {
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                if (pageblockmath.source == null) {
                    pageblockmath.source = "";
                    return;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                if (pageblockmap.geo == null) {
                    pageblockmap.geo = new TLRPC.TL_geoPointEmpty();
                    return;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
                if (pageblocktable.title == null) {
                    pageblocktable.title = new TL_iv.textEmpty();
                }
                ArrayList<TL_iv.pageTableRow> arrayList2 = pageblocktable.rows;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    pageblocktable.rows = arrayList2;
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    TL_iv.pageTableRow pagetablerow = arrayList2.get(i3);
                    i3++;
                    TL_iv.pageTableRow pagetablerow2 = pagetablerow;
                    if (pagetablerow2 != null) {
                        ArrayList<TL_iv.pageTableCell> arrayList3 = pagetablerow2.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            pagetablerow2.cells = arrayList3;
                        }
                        int size3 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            TL_iv.pageTableCell pagetablecell = arrayList3.get(i4);
                            i4++;
                            TL_iv.pageTableCell pagetablecell2 = pagetablecell;
                            if (pagetablecell2 != null && pagetablecell2.text == null) {
                                pagetablecell2.text = new TL_iv.textEmpty();
                            }
                        }
                    }
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                ArrayList<TL_keyboard.PageButton> arrayList4 = pageblockbuttonrow.buttons;
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList<>();
                    pageblockbuttonrow.buttons = arrayList4;
                }
                int size4 = arrayList4.size();
                while (i < size4) {
                    TL_keyboard.PageButton pageButton = arrayList4.get(i);
                    i++;
                    TL_keyboard.PageButton pageButton2 = pageButton;
                    if (pageButton2 != null && pageButton2.text == null) {
                        pageButton2.text = new TL_iv.textEmpty();
                    }
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockCollage) {
                TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                ArrayList<TL_iv.PageBlock> arrayList5 = pageblockcollage.items;
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList<>();
                    pageblockcollage.items = arrayList5;
                }
                int size5 = arrayList5.size();
                while (i < size5) {
                    TL_iv.PageBlock pageBlock3 = arrayList5.get(i);
                    i++;
                    e(pageBlock3);
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                ArrayList<TL_iv.PageBlock> arrayList6 = pageblockslideshow.items;
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList<>();
                    pageblockslideshow.items = arrayList6;
                }
                int size6 = arrayList6.size();
                while (i < size6) {
                    TL_iv.PageBlock pageBlock4 = arrayList6.get(i);
                    i++;
                    e(pageBlock4);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0030, code lost:
    
        if (r0 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(jj9 jj9Var) {
        ij9 ij9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(jj9Var.a.length);
        ij9[] ij9VarArr = jj9Var.a;
        int length = ij9VarArr.length;
        int i = 0;
        while (i < length) {
            ij9Var = ij9VarArr[i];
            byte[] bArr = ij9Var.b;
            arrayList = ij9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                yc4.g(th, z);
            }
        }
        hj9 hj9Var = jj9Var.b;
        t29 t29Var = this.a;
        xk9 xk9Var = (xk9) t29Var.b;
        xk9Var.v3.e(false);
        ArrayList arrayList3 = xk9Var.t3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        xk9Var.w4();
        xk9Var.g3.O(false);
        if (hj9Var.a >= 0) {
            xk9Var.post(new v19(xk9Var, hj9Var, (byte) 25));
        }
        xk9Var.p3.onContentChanged();
        this.f = false;
        ((xk9) t29Var.b).p3.R();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        mk0 mk0Var = new mk0(pageBlock, ij9Var.c, ij9Var.d, ij9Var.a);
        mk0Var.e = ij9Var.e;
        mk0Var.f = ij9Var.f;
        mk0Var.i = ij9Var.g;
        mk0Var.g = ij9Var.h;
        mk0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        mk0Var.k.addAll(ij9Var.j);
        arrayList2.add(mk0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, mi9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [fo9] */
    public final jj9 b() {
        hj9 hj9Var;
        th9 th9Var;
        ArrayList arrayList;
        t29 t29Var = this.a;
        ArrayList arrayList2 = ((xk9) t29Var.b).t3;
        HashMap hashMap = new HashMap();
        jj9 jj9Var = this.d;
        if (jj9Var != null) {
            for (ij9 ij9Var : jj9Var.a) {
                hashMap.put(Long.valueOf(ij9Var.a), ij9Var);
            }
        }
        ij9[] ij9VarArr = new ij9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            mk0 mk0Var = (mk0) arrayList2.get(i);
            TL_iv.PageBlock pageBlock = mk0Var.b;
            ArrayList arrayList3 = mk0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            ij9 ij9Var2 = (ij9) hashMap.get(Long.valueOf(mk0Var.a));
            if (ij9Var2 != null && ij9Var2.c == mk0Var.c && ij9Var2.d == mk0Var.d && ij9Var2.e == mk0Var.e && ij9Var2.f == mk0Var.f && ij9Var2.g == mk0Var.i && ij9Var2.h == mk0Var.g) {
                ArrayList arrayList4 = ij9Var2.i;
                ArrayList arrayList5 = mk0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (ij9Var2.j.equals(arrayList3) && Arrays.equals(ij9Var2.b, byteArray)) {
                    ij9VarArr[i] = ij9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            ij9VarArr[i] = new ij9(mk0Var.a, byteArray, mk0Var.c, mk0Var.d, mk0Var.e, mk0Var.f, mk0Var.i, mk0Var.g, mk0Var.h != null ? new ArrayList(mk0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((xk9) t29Var.b).findFocus();
        if (findFocus instanceof mi9) {
            ?? r1 = (mi9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? T2 = xk9.T2(r1);
            if (T2 == 0 || T2.getRow() == null) {
                if (!(r1 instanceof th9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            th9Var = null;
                            break;
                        }
                        if (parent instanceof th9) {
                            th9Var = (th9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    th9Var = (th9) r1;
                }
                if (th9Var == null || th9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof so9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof so9) {
                        so9 so9Var = (so9) r1;
                        if (so9Var.getRow() != null) {
                            hj9Var = new hj9(-1, selectionStart, selectionEnd, so9Var.getRow().a);
                        }
                    }
                } else {
                    hj9Var = new hj9(-1, selectionStart, selectionEnd, th9Var.getRow().a);
                }
            } else if (r1 == T2.getTitleEditText()) {
                hj9Var = new hj9(0, selectionStart, selectionEnd, T2.getRow().a);
            } else {
                io9 q = T2.q(r1);
                hj9Var = new hj9(q != null ? T2.m(q.b) : -1, selectionStart, selectionEnd, T2.getRow().a);
            }
            return new jj9(ij9VarArr, hj9Var);
        }
        hj9Var = hj9.e;
        return new jj9(ij9VarArr, hj9Var);
    }

    public final void c() {
        gl.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        jj9 b = b();
        this.e = false;
        jj9 jj9Var = this.d;
        if (jj9Var != null) {
            ij9[] ij9VarArr = jj9Var.a;
            ij9[] ij9VarArr2 = b.a;
            if (ij9VarArr.length == ij9VarArr2.length) {
                for (int i = 0; i < ij9VarArr.length; i++) {
                    if (ij9VarArr[i] == ij9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        jj9 jj9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(jj9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((xk9) this.a.b).p3.R();
    }

    public final void d() {
        gl.r(this.g);
        c();
    }

    public final void f(int i, int i2) {
        if (this.f) {
            return;
        }
        if (i > 16 || i2 > 16) {
            d();
        }
    }

    public final void g() {
        if (this.f) {
            return;
        }
        this.e = true;
        d89 d89Var = this.g;
        gl.r(d89Var);
        gl.e3(d89Var, 800L);
        ((xk9) this.a.b).p3.R();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        gl.r(this.g);
        this.e = true;
        c();
    }

    public final void i() {
        d();
        ArrayDeque arrayDeque = this.c;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.b.addLast(this.d);
        jj9 jj9Var = (jj9) arrayDeque.removeLast();
        this.d = jj9Var;
        a(jj9Var);
    }

    public final void j() {
        gl.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((xk9) this.a.b).p3.R();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        jj9 jj9Var = (jj9) arrayDeque.removeLast();
        this.d = jj9Var;
        a(jj9Var);
    }
}

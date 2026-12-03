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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class km9 {
    public final u59 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final ta9 g = new ta9(this, 12);
    public jm9 d = b();

    public km9(u59 u59Var) {
        this.a = u59Var;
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
    public final void a(jm9 jm9Var) {
        im9 im9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(jm9Var.a.length);
        im9[] im9VarArr = jm9Var.a;
        int length = im9VarArr.length;
        int i = 0;
        while (i < length) {
            im9Var = im9VarArr[i];
            byte[] bArr = im9Var.b;
            arrayList = im9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                ue4.g(th, z);
            }
        }
        hm9 hm9Var = jm9Var.b;
        u59 u59Var = this.a;
        xn9 xn9Var = (xn9) u59Var.b;
        xn9Var.v3.e(false);
        ArrayList arrayList3 = xn9Var.t3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        xn9Var.A4();
        xn9Var.g3.O(false);
        if (hm9Var.a >= 0) {
            xn9Var.post(new r49(xn9Var, hm9Var, (byte) 27));
        }
        xn9Var.p3.onContentChanged();
        this.f = false;
        ((xn9) u59Var.b).p3.L();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        jl0 jl0Var = new jl0(pageBlock, im9Var.c, im9Var.d, im9Var.a);
        jl0Var.e = im9Var.e;
        jl0Var.f = im9Var.f;
        jl0Var.i = im9Var.g;
        jl0Var.g = im9Var.h;
        jl0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        jl0Var.k.addAll(im9Var.j);
        arrayList2.add(jl0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, ml9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [gr9] */
    public final jm9 b() {
        hm9 hm9Var;
        tk9 tk9Var;
        ArrayList arrayList;
        u59 u59Var = this.a;
        ArrayList arrayList2 = ((xn9) u59Var.b).t3;
        HashMap hashMap = new HashMap();
        jm9 jm9Var = this.d;
        if (jm9Var != null) {
            for (im9 im9Var : jm9Var.a) {
                hashMap.put(Long.valueOf(im9Var.a), im9Var);
            }
        }
        im9[] im9VarArr = new im9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            jl0 jl0Var = (jl0) arrayList2.get(i);
            TL_iv.PageBlock pageBlock = jl0Var.b;
            ArrayList arrayList3 = jl0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            im9 im9Var2 = (im9) hashMap.get(Long.valueOf(jl0Var.a));
            if (im9Var2 != null && im9Var2.c == jl0Var.c && im9Var2.d == jl0Var.d && im9Var2.e == jl0Var.e && im9Var2.f == jl0Var.f && im9Var2.g == jl0Var.i && im9Var2.h == jl0Var.g) {
                ArrayList arrayList4 = im9Var2.i;
                ArrayList arrayList5 = jl0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (im9Var2.j.equals(arrayList3) && Arrays.equals(im9Var2.b, byteArray)) {
                    im9VarArr[i] = im9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            im9VarArr[i] = new im9(jl0Var.a, byteArray, jl0Var.c, jl0Var.d, jl0Var.e, jl0Var.f, jl0Var.i, jl0Var.g, jl0Var.h != null ? new ArrayList(jl0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((xn9) u59Var.b).findFocus();
        if (findFocus instanceof ml9) {
            ?? r1 = (ml9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? X2 = xn9.X2(r1);
            if (X2 == 0 || X2.getRow() == null) {
                if (!(r1 instanceof tk9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            tk9Var = null;
                            break;
                        }
                        if (parent instanceof tk9) {
                            tk9Var = (tk9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    tk9Var = (tk9) r1;
                }
                if (tk9Var == null || tk9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof tr9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof tr9) {
                        tr9 tr9Var = (tr9) r1;
                        if (tr9Var.getRow() != null) {
                            hm9Var = new hm9(-1, selectionStart, selectionEnd, tr9Var.getRow().a);
                        }
                    }
                } else {
                    hm9Var = new hm9(-1, selectionStart, selectionEnd, tk9Var.getRow().a);
                }
            } else if (r1 == X2.getTitleEditText()) {
                hm9Var = new hm9(0, selectionStart, selectionEnd, X2.getRow().a);
            } else {
                jr9 q = X2.q(r1);
                hm9Var = new hm9(q != null ? X2.l(q.b) : -1, selectionStart, selectionEnd, X2.getRow().a);
            }
            return new jm9(im9VarArr, hm9Var);
        }
        hm9Var = hm9.e;
        return new jm9(im9VarArr, hm9Var);
    }

    public final void c() {
        ol.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        jm9 b = b();
        this.e = false;
        jm9 jm9Var = this.d;
        if (jm9Var != null) {
            im9[] im9VarArr = jm9Var.a;
            im9[] im9VarArr2 = b.a;
            if (im9VarArr.length == im9VarArr2.length) {
                for (int i = 0; i < im9VarArr.length; i++) {
                    if (im9VarArr[i] == im9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        jm9 jm9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(jm9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((xn9) this.a.b).p3.L();
    }

    public final void d() {
        ol.r(this.g);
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
        ta9 ta9Var = this.g;
        ol.r(ta9Var);
        ol.e3(ta9Var, 800L);
        ((xn9) this.a.b).p3.L();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        ol.r(this.g);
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
        jm9 jm9Var = (jm9) arrayDeque.removeLast();
        this.d = jm9Var;
        a(jm9Var);
    }

    public final void j() {
        ol.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((xn9) this.a.b).p3.L();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        jm9 jm9Var = (jm9) arrayDeque.removeLast();
        this.d = jm9Var;
        a(jm9Var);
    }
}

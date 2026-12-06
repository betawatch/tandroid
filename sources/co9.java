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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class co9 {
    public final he9 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final u79 g = new u79(this, 17);
    public bo9 d = b();

    public co9(he9 he9Var) {
        this.a = he9Var;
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
    public final void a(bo9 bo9Var) {
        ao9 ao9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(bo9Var.a.length);
        ao9[] ao9VarArr = bo9Var.a;
        int length = ao9VarArr.length;
        int i = 0;
        while (i < length) {
            ao9Var = ao9VarArr[i];
            byte[] bArr = ao9Var.b;
            arrayList = ao9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                if4.g(th, z);
            }
        }
        zn9 zn9Var = bo9Var.b;
        he9 he9Var = this.a;
        op9 op9Var = (op9) he9Var.b;
        op9Var.w3.e(false);
        ArrayList arrayList3 = op9Var.u3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        op9Var.A4();
        op9Var.h3.O(false);
        if (zn9Var.a >= 0) {
            op9Var.post(new si9(op9Var, zn9Var, (byte) 7));
        }
        op9Var.q3.onContentChanged();
        this.f = false;
        ((op9) he9Var.b).q3.K();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        ql0 ql0Var = new ql0(pageBlock, ao9Var.c, ao9Var.d, ao9Var.a);
        ql0Var.e = ao9Var.e;
        ql0Var.f = ao9Var.f;
        ql0Var.i = ao9Var.g;
        ql0Var.g = ao9Var.h;
        ql0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        ql0Var.k.addAll(ao9Var.j);
        arrayList2.add(ql0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, en9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [ws9] */
    public final bo9 b() {
        zn9 zn9Var;
        lm9 lm9Var;
        ArrayList arrayList;
        he9 he9Var = this.a;
        ArrayList arrayList2 = ((op9) he9Var.b).u3;
        HashMap hashMap = new HashMap();
        bo9 bo9Var = this.d;
        if (bo9Var != null) {
            for (ao9 ao9Var : bo9Var.a) {
                hashMap.put(Long.valueOf(ao9Var.a), ao9Var);
            }
        }
        ao9[] ao9VarArr = new ao9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            ql0 ql0Var = (ql0) arrayList2.get(i);
            TL_iv.PageBlock pageBlock = ql0Var.b;
            ArrayList arrayList3 = ql0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            ao9 ao9Var2 = (ao9) hashMap.get(Long.valueOf(ql0Var.a));
            if (ao9Var2 != null && ao9Var2.c == ql0Var.c && ao9Var2.d == ql0Var.d && ao9Var2.e == ql0Var.e && ao9Var2.f == ql0Var.f && ao9Var2.g == ql0Var.i && ao9Var2.h == ql0Var.g) {
                ArrayList arrayList4 = ao9Var2.i;
                ArrayList arrayList5 = ql0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (ao9Var2.j.equals(arrayList3) && Arrays.equals(ao9Var2.b, byteArray)) {
                    ao9VarArr[i] = ao9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            ao9VarArr[i] = new ao9(ql0Var.a, byteArray, ql0Var.c, ql0Var.d, ql0Var.e, ql0Var.f, ql0Var.i, ql0Var.g, ql0Var.h != null ? new ArrayList(ql0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((op9) he9Var.b).findFocus();
        if (findFocus instanceof en9) {
            ?? r1 = (en9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? X2 = op9.X2(r1);
            if (X2 == 0 || X2.getRow() == null) {
                if (!(r1 instanceof lm9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            lm9Var = null;
                            break;
                        }
                        if (parent instanceof lm9) {
                            lm9Var = (lm9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    lm9Var = (lm9) r1;
                }
                if (lm9Var == null || lm9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof kt9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof kt9) {
                        kt9 kt9Var = (kt9) r1;
                        if (kt9Var.getRow() != null) {
                            zn9Var = new zn9(-1, selectionStart, selectionEnd, kt9Var.getRow().a);
                        }
                    }
                } else {
                    zn9Var = new zn9(-1, selectionStart, selectionEnd, lm9Var.getRow().a);
                }
            } else if (r1 == X2.getTitleEditText()) {
                zn9Var = new zn9(0, selectionStart, selectionEnd, X2.getRow().a);
            } else {
                zs9 q = X2.q(r1);
                zn9Var = new zn9(q != null ? X2.l(q.b) : -1, selectionStart, selectionEnd, X2.getRow().a);
            }
            return new bo9(ao9VarArr, zn9Var);
        }
        zn9Var = zn9.e;
        return new bo9(ao9VarArr, zn9Var);
    }

    public final void c() {
        ul.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        bo9 b = b();
        this.e = false;
        bo9 bo9Var = this.d;
        if (bo9Var != null) {
            ao9[] ao9VarArr = bo9Var.a;
            ao9[] ao9VarArr2 = b.a;
            if (ao9VarArr.length == ao9VarArr2.length) {
                for (int i = 0; i < ao9VarArr.length; i++) {
                    if (ao9VarArr[i] == ao9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        bo9 bo9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(bo9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((op9) this.a.b).q3.K();
    }

    public final void d() {
        ul.r(this.g);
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
        u79 u79Var = this.g;
        ul.r(u79Var);
        ul.f3(u79Var, 800L);
        ((op9) this.a.b).q3.K();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        ul.r(this.g);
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
        bo9 bo9Var = (bo9) arrayDeque.removeLast();
        this.d = bo9Var;
        a(bo9Var);
    }

    public final void j() {
        ul.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((op9) this.a.b).q3.K();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        bo9 bo9Var = (bo9) arrayDeque.removeLast();
        this.d = bo9Var;
        a(bo9Var);
    }
}

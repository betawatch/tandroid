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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class tp9 {
    public final uz8 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final f49 g = new f49(this, 24);
    public sp9 d = b();

    public tp9(uz8 uz8Var) {
        this.a = uz8Var;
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
    public final void a(sp9 sp9Var) {
        rp9 rp9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(sp9Var.a.length);
        rp9[] rp9VarArr = sp9Var.a;
        int length = rp9VarArr.length;
        int i = 0;
        while (i < length) {
            rp9Var = rp9VarArr[i];
            byte[] bArr = rp9Var.b;
            arrayList = rp9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                zf4.g(th, z);
            }
        }
        qp9 qp9Var = sp9Var.b;
        uz8 uz8Var = this.a;
        gr9 gr9Var = (gr9) uz8Var.b;
        gr9Var.w3.e(false);
        ArrayList arrayList3 = gr9Var.u3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        gr9Var.A4();
        gr9Var.h3.O(false);
        if (qp9Var.a >= 0) {
            gr9Var.post(new ak9(gr9Var, qp9Var, (byte) 15));
        }
        gr9Var.q3.onContentChanged();
        this.f = false;
        ((gr9) uz8Var.b).q3.H();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        wl0 wl0Var = new wl0(pageBlock, rp9Var.c, rp9Var.d, rp9Var.a);
        wl0Var.e = rp9Var.e;
        wl0Var.f = rp9Var.f;
        wl0Var.i = rp9Var.g;
        wl0Var.g = rp9Var.h;
        wl0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        wl0Var.k.addAll(rp9Var.j);
        arrayList2.add(wl0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, vo9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [pu9] */
    public final sp9 b() {
        qp9 qp9Var;
        bo9 bo9Var;
        ArrayList arrayList;
        uz8 uz8Var = this.a;
        ArrayList arrayList2 = ((gr9) uz8Var.b).u3;
        HashMap hashMap = new HashMap();
        sp9 sp9Var = this.d;
        if (sp9Var != null) {
            for (rp9 rp9Var : sp9Var.a) {
                hashMap.put(Long.valueOf(rp9Var.a), rp9Var);
            }
        }
        rp9[] rp9VarArr = new rp9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            wl0 wl0Var = (wl0) arrayList2.get(i);
            TL_iv.PageBlock pageBlock = wl0Var.b;
            ArrayList arrayList3 = wl0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            rp9 rp9Var2 = (rp9) hashMap.get(Long.valueOf(wl0Var.a));
            if (rp9Var2 != null && rp9Var2.c == wl0Var.c && rp9Var2.d == wl0Var.d && rp9Var2.e == wl0Var.e && rp9Var2.f == wl0Var.f && rp9Var2.g == wl0Var.i && rp9Var2.h == wl0Var.g) {
                ArrayList arrayList4 = rp9Var2.i;
                ArrayList arrayList5 = wl0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (rp9Var2.j.equals(arrayList3) && Arrays.equals(rp9Var2.b, byteArray)) {
                    rp9VarArr[i] = rp9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            rp9VarArr[i] = new rp9(wl0Var.a, byteArray, wl0Var.c, wl0Var.d, wl0Var.e, wl0Var.f, wl0Var.i, wl0Var.g, wl0Var.h != null ? new ArrayList(wl0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((gr9) uz8Var.b).findFocus();
        if (findFocus instanceof vo9) {
            ?? r1 = (vo9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? X2 = gr9.X2(r1);
            if (X2 == 0 || X2.getRow() == null) {
                if (!(r1 instanceof bo9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            bo9Var = null;
                            break;
                        }
                        if (parent instanceof bo9) {
                            bo9Var = (bo9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    bo9Var = (bo9) r1;
                }
                if (bo9Var == null || bo9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof cv9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof cv9) {
                        cv9 cv9Var = (cv9) r1;
                        if (cv9Var.getRow() != null) {
                            qp9Var = new qp9(-1, selectionStart, selectionEnd, cv9Var.getRow().a);
                        }
                    }
                } else {
                    qp9Var = new qp9(-1, selectionStart, selectionEnd, bo9Var.getRow().a);
                }
            } else if (r1 == X2.getTitleEditText()) {
                qp9Var = new qp9(0, selectionStart, selectionEnd, X2.getRow().a);
            } else {
                su9 q = X2.q(r1);
                qp9Var = new qp9(q != null ? X2.l(q.b) : -1, selectionStart, selectionEnd, X2.getRow().a);
            }
            return new sp9(rp9VarArr, qp9Var);
        }
        qp9Var = qp9.e;
        return new sp9(rp9VarArr, qp9Var);
    }

    public final void c() {
        bm.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        sp9 b = b();
        this.e = false;
        sp9 sp9Var = this.d;
        if (sp9Var != null) {
            rp9[] rp9VarArr = sp9Var.a;
            rp9[] rp9VarArr2 = b.a;
            if (rp9VarArr.length == rp9VarArr2.length) {
                for (int i = 0; i < rp9VarArr.length; i++) {
                    if (rp9VarArr[i] == rp9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        sp9 sp9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(sp9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((gr9) this.a.b).q3.H();
    }

    public final void d() {
        bm.r(this.g);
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
        f49 f49Var = this.g;
        bm.r(f49Var);
        bm.g3(f49Var, 800L);
        ((gr9) this.a.b).q3.H();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        bm.r(this.g);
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
        sp9 sp9Var = (sp9) arrayDeque.removeLast();
        this.d = sp9Var;
        a(sp9Var);
    }

    public final void j() {
        bm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((gr9) this.a.b).q3.H();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        sp9 sp9Var = (sp9) arrayDeque.removeLast();
        this.d = sp9Var;
        a(sp9Var);
    }
}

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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class uj9 {
    public final e29 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final j89 g = new j89(this, 10);
    public tj9 d = b();

    public uj9(e29 e29Var) {
        this.a = e29Var;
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
    public final void a(tj9 tj9Var) {
        sj9 sj9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(tj9Var.a.length);
        sj9[] sj9VarArr = tj9Var.a;
        int length = sj9VarArr.length;
        int i = 0;
        while (i < length) {
            sj9Var = sj9VarArr[i];
            byte[] bArr = sj9Var.b;
            arrayList = sj9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                fd4.g(th, z);
            }
        }
        rj9 rj9Var = tj9Var.b;
        e29 e29Var = this.a;
        hl9 hl9Var = (hl9) e29Var.b;
        hl9Var.v3.e(false);
        ArrayList arrayList3 = hl9Var.t3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        hl9Var.v4();
        hl9Var.g3.O(false);
        if (rj9Var.a >= 0) {
            hl9Var.post(new d29(hl9Var, rj9Var, (byte) 23));
        }
        hl9Var.p3.onContentChanged();
        this.f = false;
        ((hl9) e29Var.b).p3.N();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        ml0 ml0Var = new ml0(pageBlock, sj9Var.c, sj9Var.d, sj9Var.a);
        ml0Var.e = sj9Var.e;
        ml0Var.f = sj9Var.f;
        ml0Var.i = sj9Var.g;
        ml0Var.g = sj9Var.h;
        ml0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        ml0Var.k.addAll(sj9Var.j);
        arrayList2.add(ml0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, vi9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [po9] */
    public final tj9 b() {
        rj9 rj9Var;
        bi9 bi9Var;
        ArrayList arrayList;
        e29 e29Var = this.a;
        ArrayList arrayList2 = ((hl9) e29Var.b).t3;
        HashMap hashMap = new HashMap();
        tj9 tj9Var = this.d;
        if (tj9Var != null) {
            for (sj9 sj9Var : tj9Var.a) {
                hashMap.put(Long.valueOf(sj9Var.a), sj9Var);
            }
        }
        sj9[] sj9VarArr = new sj9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            ml0 ml0Var = (ml0) arrayList2.get(i);
            TL_iv.PageBlock pageBlock = ml0Var.b;
            ArrayList arrayList3 = ml0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            sj9 sj9Var2 = (sj9) hashMap.get(Long.valueOf(ml0Var.a));
            if (sj9Var2 != null && sj9Var2.c == ml0Var.c && sj9Var2.d == ml0Var.d && sj9Var2.e == ml0Var.e && sj9Var2.f == ml0Var.f && sj9Var2.g == ml0Var.i && sj9Var2.h == ml0Var.g) {
                ArrayList arrayList4 = sj9Var2.i;
                ArrayList arrayList5 = ml0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (sj9Var2.j.equals(arrayList3) && Arrays.equals(sj9Var2.b, byteArray)) {
                    sj9VarArr[i] = sj9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            sj9VarArr[i] = new sj9(ml0Var.a, byteArray, ml0Var.c, ml0Var.d, ml0Var.e, ml0Var.f, ml0Var.i, ml0Var.g, ml0Var.h != null ? new ArrayList(ml0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((hl9) e29Var.b).findFocus();
        if (findFocus instanceof vi9) {
            ?? r1 = (vi9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? S2 = hl9.S2(r1);
            if (S2 == 0 || S2.getRow() == null) {
                if (!(r1 instanceof bi9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            bi9Var = null;
                            break;
                        }
                        if (parent instanceof bi9) {
                            bi9Var = (bi9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    bi9Var = (bi9) r1;
                }
                if (bi9Var == null || bi9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof cp9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof cp9) {
                        cp9 cp9Var = (cp9) r1;
                        if (cp9Var.getRow() != null) {
                            rj9Var = new rj9(-1, selectionStart, selectionEnd, cp9Var.getRow().a);
                        }
                    }
                } else {
                    rj9Var = new rj9(-1, selectionStart, selectionEnd, bi9Var.getRow().a);
                }
            } else if (r1 == S2.getTitleEditText()) {
                rj9Var = new rj9(0, selectionStart, selectionEnd, S2.getRow().a);
            } else {
                so9 q = S2.q(r1);
                rj9Var = new rj9(q != null ? S2.m(q.b) : -1, selectionStart, selectionEnd, S2.getRow().a);
            }
            return new tj9(sj9VarArr, rj9Var);
        }
        rj9Var = rj9.e;
        return new tj9(sj9VarArr, rj9Var);
    }

    public final void c() {
        hm.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        tj9 b = b();
        this.e = false;
        tj9 tj9Var = this.d;
        if (tj9Var != null) {
            sj9[] sj9VarArr = tj9Var.a;
            sj9[] sj9VarArr2 = b.a;
            if (sj9VarArr.length == sj9VarArr2.length) {
                for (int i = 0; i < sj9VarArr.length; i++) {
                    if (sj9VarArr[i] == sj9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        tj9 tj9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(tj9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((hl9) this.a.b).p3.N();
    }

    public final void d() {
        hm.r(this.g);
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
        j89 j89Var = this.g;
        hm.r(j89Var);
        hm.d3(j89Var, 800L);
        ((hl9) this.a.b).p3.N();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        hm.r(this.g);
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
        tj9 tj9Var = (tj9) arrayDeque.removeLast();
        this.d = tj9Var;
        a(tj9Var);
    }

    public final void j() {
        hm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((hl9) this.a.b).p3.N();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        tj9 tj9Var = (tj9) arrayDeque.removeLast();
        this.d = tj9Var;
        a(tj9Var);
    }
}

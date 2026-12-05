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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class rn9 {
    public final ct8 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final l79 g = new l79(this, 17);
    public qn9 d = b();

    public rn9(ct8 ct8Var) {
        this.a = ct8Var;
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
    public final void a(qn9 qn9Var) {
        pn9 pn9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(qn9Var.a.length);
        pn9[] pn9VarArr = qn9Var.a;
        int length = pn9VarArr.length;
        int i = 0;
        while (i < length) {
            pn9Var = pn9VarArr[i];
            byte[] bArr = pn9Var.b;
            arrayList = pn9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                ef4.g(th, z);
            }
        }
        on9 on9Var = qn9Var.b;
        ct8 ct8Var = this.a;
        dp9 dp9Var = (dp9) ct8Var.b;
        dp9Var.v3.e(false);
        ArrayList arrayList3 = dp9Var.t3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        dp9Var.z4();
        dp9Var.g3.O(false);
        if (on9Var.a >= 0) {
            dp9Var.post(new hi9(dp9Var, on9Var, (byte) 7));
        }
        dp9Var.p3.onContentChanged();
        this.f = false;
        ((dp9) ct8Var.b).p3.E();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        kl0 kl0Var = new kl0(pageBlock, pn9Var.c, pn9Var.d, pn9Var.a);
        kl0Var.e = pn9Var.e;
        kl0Var.f = pn9Var.f;
        kl0Var.i = pn9Var.g;
        kl0Var.g = pn9Var.h;
        kl0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        kl0Var.k.addAll(pn9Var.j);
        arrayList2.add(kl0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, tm9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [ls9] */
    public final qn9 b() {
        on9 on9Var;
        am9 am9Var;
        ArrayList arrayList;
        ct8 ct8Var = this.a;
        ArrayList arrayList2 = ((dp9) ct8Var.b).t3;
        HashMap hashMap = new HashMap();
        qn9 qn9Var = this.d;
        if (qn9Var != null) {
            for (pn9 pn9Var : qn9Var.a) {
                hashMap.put(Long.valueOf(pn9Var.a), pn9Var);
            }
        }
        pn9[] pn9VarArr = new pn9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            kl0 kl0Var = (kl0) arrayList2.get(i);
            TL_iv.PageBlock pageBlock = kl0Var.b;
            ArrayList arrayList3 = kl0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            pn9 pn9Var2 = (pn9) hashMap.get(Long.valueOf(kl0Var.a));
            if (pn9Var2 != null && pn9Var2.c == kl0Var.c && pn9Var2.d == kl0Var.d && pn9Var2.e == kl0Var.e && pn9Var2.f == kl0Var.f && pn9Var2.g == kl0Var.i && pn9Var2.h == kl0Var.g) {
                ArrayList arrayList4 = pn9Var2.i;
                ArrayList arrayList5 = kl0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (pn9Var2.j.equals(arrayList3) && Arrays.equals(pn9Var2.b, byteArray)) {
                    pn9VarArr[i] = pn9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            pn9VarArr[i] = new pn9(kl0Var.a, byteArray, kl0Var.c, kl0Var.d, kl0Var.e, kl0Var.f, kl0Var.i, kl0Var.g, kl0Var.h != null ? new ArrayList(kl0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((dp9) ct8Var.b).findFocus();
        if (findFocus instanceof tm9) {
            ?? r1 = (tm9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? W2 = dp9.W2(r1);
            if (W2 == 0 || W2.getRow() == null) {
                if (!(r1 instanceof am9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            am9Var = null;
                            break;
                        }
                        if (parent instanceof am9) {
                            am9Var = (am9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    am9Var = (am9) r1;
                }
                if (am9Var == null || am9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof zs9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof zs9) {
                        zs9 zs9Var = (zs9) r1;
                        if (zs9Var.getRow() != null) {
                            on9Var = new on9(-1, selectionStart, selectionEnd, zs9Var.getRow().a);
                        }
                    }
                } else {
                    on9Var = new on9(-1, selectionStart, selectionEnd, am9Var.getRow().a);
                }
            } else if (r1 == W2.getTitleEditText()) {
                on9Var = new on9(0, selectionStart, selectionEnd, W2.getRow().a);
            } else {
                os9 q = W2.q(r1);
                on9Var = new on9(q != null ? W2.l(q.b) : -1, selectionStart, selectionEnd, W2.getRow().a);
            }
            return new qn9(pn9VarArr, on9Var);
        }
        on9Var = on9.e;
        return new qn9(pn9VarArr, on9Var);
    }

    public final void c() {
        pl.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        qn9 b = b();
        this.e = false;
        qn9 qn9Var = this.d;
        if (qn9Var != null) {
            pn9[] pn9VarArr = qn9Var.a;
            pn9[] pn9VarArr2 = b.a;
            if (pn9VarArr.length == pn9VarArr2.length) {
                for (int i = 0; i < pn9VarArr.length; i++) {
                    if (pn9VarArr[i] == pn9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        qn9 qn9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(qn9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((dp9) this.a.b).p3.E();
    }

    public final void d() {
        pl.r(this.g);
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
        l79 l79Var = this.g;
        pl.r(l79Var);
        pl.f3(l79Var, 800L);
        ((dp9) this.a.b).p3.E();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        pl.r(this.g);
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
        qn9 qn9Var = (qn9) arrayDeque.removeLast();
        this.d = qn9Var;
        a(qn9Var);
    }

    public final void j() {
        pl.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((dp9) this.a.b).p3.E();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        qn9 qn9Var = (qn9) arrayDeque.removeLast();
        this.d = qn9Var;
        a(qn9Var);
    }
}

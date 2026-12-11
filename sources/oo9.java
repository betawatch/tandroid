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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class oo9 {
    public final fu8 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final b59 g = new b59(this, 21);
    public no9 d = b();

    public oo9(fu8 fu8Var) {
        this.a = fu8Var;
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
    public final void a(no9 no9Var) {
        mo9 mo9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(no9Var.a.length);
        mo9[] mo9VarArr = no9Var.a;
        int length = mo9VarArr.length;
        int i = 0;
        while (i < length) {
            mo9Var = mo9VarArr[i];
            byte[] bArr = mo9Var.b;
            arrayList = mo9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                lf4.g(th, z);
            }
        }
        lo9 lo9Var = no9Var.b;
        fu8 fu8Var = this.a;
        cq9 cq9Var = (cq9) fu8Var.b;
        cq9Var.w3.e(false);
        ArrayList arrayList3 = cq9Var.u3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        cq9Var.A4();
        cq9Var.h3.O(false);
        if (lo9Var.a >= 0) {
            cq9Var.post(new yi9(cq9Var, lo9Var, (byte) 15));
        }
        cq9Var.q3.onContentChanged();
        this.f = false;
        ((cq9) fu8Var.b).q3.L();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        wl0 wl0Var = new wl0(pageBlock, mo9Var.c, mo9Var.d, mo9Var.a);
        wl0Var.e = mo9Var.e;
        wl0Var.f = mo9Var.f;
        wl0Var.i = mo9Var.g;
        wl0Var.g = mo9Var.h;
        wl0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        wl0Var.k.addAll(mo9Var.j);
        arrayList2.add(wl0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, pn9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [kt9] */
    public final no9 b() {
        lo9 lo9Var;
        wm9 wm9Var;
        ArrayList arrayList;
        fu8 fu8Var = this.a;
        ArrayList arrayList2 = ((cq9) fu8Var.b).u3;
        HashMap hashMap = new HashMap();
        no9 no9Var = this.d;
        if (no9Var != null) {
            for (mo9 mo9Var : no9Var.a) {
                hashMap.put(Long.valueOf(mo9Var.a), mo9Var);
            }
        }
        mo9[] mo9VarArr = new mo9[arrayList2.size()];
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
            mo9 mo9Var2 = (mo9) hashMap.get(Long.valueOf(wl0Var.a));
            if (mo9Var2 != null && mo9Var2.c == wl0Var.c && mo9Var2.d == wl0Var.d && mo9Var2.e == wl0Var.e && mo9Var2.f == wl0Var.f && mo9Var2.g == wl0Var.i && mo9Var2.h == wl0Var.g) {
                ArrayList arrayList4 = mo9Var2.i;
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
                if (mo9Var2.j.equals(arrayList3) && Arrays.equals(mo9Var2.b, byteArray)) {
                    mo9VarArr[i] = mo9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            mo9VarArr[i] = new mo9(wl0Var.a, byteArray, wl0Var.c, wl0Var.d, wl0Var.e, wl0Var.f, wl0Var.i, wl0Var.g, wl0Var.h != null ? new ArrayList(wl0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((cq9) fu8Var.b).findFocus();
        if (findFocus instanceof pn9) {
            ?? r1 = (pn9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? X2 = cq9.X2(r1);
            if (X2 == 0 || X2.getRow() == null) {
                if (!(r1 instanceof wm9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            wm9Var = null;
                            break;
                        }
                        if (parent instanceof wm9) {
                            wm9Var = (wm9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    wm9Var = (wm9) r1;
                }
                if (wm9Var == null || wm9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof xt9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof xt9) {
                        xt9 xt9Var = (xt9) r1;
                        if (xt9Var.getRow() != null) {
                            lo9Var = new lo9(-1, selectionStart, selectionEnd, xt9Var.getRow().a);
                        }
                    }
                } else {
                    lo9Var = new lo9(-1, selectionStart, selectionEnd, wm9Var.getRow().a);
                }
            } else if (r1 == X2.getTitleEditText()) {
                lo9Var = new lo9(0, selectionStart, selectionEnd, X2.getRow().a);
            } else {
                nt9 q = X2.q(r1);
                lo9Var = new lo9(q != null ? X2.l(q.b) : -1, selectionStart, selectionEnd, X2.getRow().a);
            }
            return new no9(mo9VarArr, lo9Var);
        }
        lo9Var = lo9.e;
        return new no9(mo9VarArr, lo9Var);
    }

    public final void c() {
        am.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        no9 b = b();
        this.e = false;
        no9 no9Var = this.d;
        if (no9Var != null) {
            mo9[] mo9VarArr = no9Var.a;
            mo9[] mo9VarArr2 = b.a;
            if (mo9VarArr.length == mo9VarArr2.length) {
                for (int i = 0; i < mo9VarArr.length; i++) {
                    if (mo9VarArr[i] == mo9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        no9 no9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(no9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((cq9) this.a.b).q3.L();
    }

    public final void d() {
        am.r(this.g);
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
        b59 b59Var = this.g;
        am.r(b59Var);
        am.g3(b59Var, 800L);
        ((cq9) this.a.b).q3.L();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        am.r(this.g);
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
        no9 no9Var = (no9) arrayDeque.removeLast();
        this.d = no9Var;
        a(no9Var);
    }

    public final void j() {
        am.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((cq9) this.a.b).q3.L();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        no9 no9Var = (no9) arrayDeque.removeLast();
        this.d = no9Var;
        a(no9Var);
    }
}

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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class jx9 {
    public final zk8 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final bx9 g = new bx9(this, 1);
    public ix9 d = b();

    public jx9(zk8 zk8Var) {
        this.a = zk8Var;
    }

    public static void e(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            if (pageBlock.text == null) {
                pageBlock.text = new TL_iv.textEmpty();
            }
            if (pageBlock.caption == null) {
                c5c c5cVar = new c5c();
                c5cVar.text = new TL_iv.textEmpty();
                c5cVar.credit = new TL_iv.textEmpty();
                pageBlock.caption = c5cVar;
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
                ArrayList<d5c> arrayList2 = pageblocktable.rows;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    pageblocktable.rows = arrayList2;
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    d5c d5cVar = arrayList2.get(i3);
                    i3++;
                    d5c d5cVar2 = d5cVar;
                    if (d5cVar2 != null) {
                        ArrayList<TL_iv.pageTableCell> arrayList3 = d5cVar2.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            d5cVar2.cells = arrayList3;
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
    public final void a(ix9 ix9Var) {
        hx9 hx9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(ix9Var.a.length);
        hx9[] hx9VarArr = ix9Var.a;
        int length = hx9VarArr.length;
        int i = 0;
        while (i < length) {
            hx9Var = hx9VarArr[i];
            byte[] bArr = hx9Var.b;
            arrayList = hx9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                lk4.g(th, z);
            }
        }
        gx9 gx9Var = ix9Var.b;
        zk8 zk8Var = this.a;
        uy9 uy9Var = (uy9) zk8Var.b;
        uy9Var.y3.e(false);
        ArrayList arrayList3 = uy9Var.w3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        uy9Var.C4();
        uy9Var.j3.O(false);
        if (gx9Var.a >= 0) {
            uy9Var.post(new eg9(uy9Var, gx9Var, (byte) 28));
        }
        uy9Var.s3.onContentChanged();
        this.f = false;
        ((uy9) zk8Var.b).s3.A0();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        jn0 jn0Var = new jn0(pageBlock, hx9Var.c, hx9Var.d, hx9Var.a);
        jn0Var.e = hx9Var.e;
        jn0Var.f = hx9Var.f;
        jn0Var.i = hx9Var.g;
        jn0Var.g = hx9Var.h;
        jn0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        jn0Var.k.addAll(hx9Var.j);
        arrayList2.add(jn0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, jw9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [d2a] */
    public final ix9 b() {
        gx9 gx9Var;
        qv9 qv9Var;
        ArrayList arrayList;
        zk8 zk8Var = this.a;
        ArrayList arrayList2 = ((uy9) zk8Var.b).w3;
        HashMap hashMap = new HashMap();
        ix9 ix9Var = this.d;
        if (ix9Var != null) {
            for (hx9 hx9Var : ix9Var.a) {
                hashMap.put(Long.valueOf(hx9Var.a), hx9Var);
            }
        }
        hx9[] hx9VarArr = new hx9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            jn0 jn0Var = (jn0) arrayList2.get(i);
            TL_iv.PageBlock pageBlock = jn0Var.b;
            ArrayList arrayList3 = jn0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            hx9 hx9Var2 = (hx9) hashMap.get(Long.valueOf(jn0Var.a));
            if (hx9Var2 != null && hx9Var2.c == jn0Var.c && hx9Var2.d == jn0Var.d && hx9Var2.e == jn0Var.e && hx9Var2.f == jn0Var.f && hx9Var2.g == jn0Var.i && hx9Var2.h == jn0Var.g) {
                ArrayList arrayList4 = hx9Var2.i;
                ArrayList arrayList5 = jn0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (hx9Var2.j.equals(arrayList3) && Arrays.equals(hx9Var2.b, byteArray)) {
                    hx9VarArr[i] = hx9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            hx9VarArr[i] = new hx9(jn0Var.a, byteArray, jn0Var.c, jn0Var.d, jn0Var.e, jn0Var.f, jn0Var.i, jn0Var.g, jn0Var.h != null ? new ArrayList(jn0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((uy9) zk8Var.b).findFocus();
        if (findFocus instanceof jw9) {
            ?? r1 = (jw9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? Z2 = uy9.Z2(r1);
            if (Z2 == 0 || Z2.getRow() == null) {
                if (!(r1 instanceof qv9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            qv9Var = null;
                            break;
                        }
                        if (parent instanceof qv9) {
                            qv9Var = (qv9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    qv9Var = (qv9) r1;
                }
                if (qv9Var == null || qv9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof q2a)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof q2a) {
                        q2a q2aVar = (q2a) r1;
                        if (q2aVar.getRow() != null) {
                            gx9Var = new gx9(-1, selectionStart, selectionEnd, q2aVar.getRow().a);
                        }
                    }
                } else {
                    gx9Var = new gx9(-1, selectionStart, selectionEnd, qv9Var.getRow().a);
                }
            } else if (r1 == Z2.getTitleEditText()) {
                gx9Var = new gx9(0, selectionStart, selectionEnd, Z2.getRow().a);
            } else {
                g2a q = Z2.q(r1);
                gx9Var = new gx9(q != null ? Z2.l(q.b) : -1, selectionStart, selectionEnd, Z2.getRow().a);
            }
            return new ix9(hx9VarArr, gx9Var);
        }
        gx9Var = gx9.e;
        return new ix9(hx9VarArr, gx9Var);
    }

    public final void c() {
        an.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        ix9 b = b();
        this.e = false;
        ix9 ix9Var = this.d;
        if (ix9Var != null) {
            hx9[] hx9VarArr = ix9Var.a;
            hx9[] hx9VarArr2 = b.a;
            if (hx9VarArr.length == hx9VarArr2.length) {
                for (int i = 0; i < hx9VarArr.length; i++) {
                    if (hx9VarArr[i] == hx9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        ix9 ix9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(ix9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((uy9) this.a.b).s3.A0();
    }

    public final void d() {
        an.r(this.g);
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
        bx9 bx9Var = this.g;
        an.r(bx9Var);
        an.i3(bx9Var, 800L);
        ((uy9) this.a.b).s3.A0();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        an.r(this.g);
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
        ix9 ix9Var = (ix9) arrayDeque.removeLast();
        this.d = ix9Var;
        a(ix9Var);
    }

    public final void j() {
        an.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((uy9) this.a.b).s3.A0();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        ix9 ix9Var = (ix9) arrayDeque.removeLast();
        this.d = ix9Var;
        a(ix9Var);
    }
}

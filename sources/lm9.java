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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class lm9 {
    public final v59 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final ua9 g = new ua9(this, 12);
    public km9 d = b();

    public lm9(v59 v59Var) {
        this.a = v59Var;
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
    public final void a(km9 km9Var) {
        jm9 jm9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(km9Var.a.length);
        jm9[] jm9VarArr = km9Var.a;
        int length = jm9VarArr.length;
        int i = 0;
        while (i < length) {
            jm9Var = jm9VarArr[i];
            byte[] bArr = jm9Var.b;
            arrayList = jm9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                ve4.g(th, z);
            }
        }
        im9 im9Var = km9Var.b;
        v59 v59Var = this.a;
        yn9 yn9Var = (yn9) v59Var.b;
        yn9Var.v3.e(false);
        ArrayList arrayList3 = yn9Var.t3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        yn9Var.A4();
        yn9Var.g3.O(false);
        if (im9Var.a >= 0) {
            yn9Var.post(new s49(yn9Var, im9Var, (byte) 27));
        }
        yn9Var.p3.onContentChanged();
        this.f = false;
        ((yn9) v59Var.b).p3.L();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        jl0 jl0Var = new jl0(pageBlock, jm9Var.c, jm9Var.d, jm9Var.a);
        jl0Var.e = jm9Var.e;
        jl0Var.f = jm9Var.f;
        jl0Var.i = jm9Var.g;
        jl0Var.g = jm9Var.h;
        jl0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        jl0Var.k.addAll(jm9Var.j);
        arrayList2.add(jl0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, nl9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [hr9] */
    public final km9 b() {
        im9 im9Var;
        uk9 uk9Var;
        ArrayList arrayList;
        v59 v59Var = this.a;
        ArrayList arrayList2 = ((yn9) v59Var.b).t3;
        HashMap hashMap = new HashMap();
        km9 km9Var = this.d;
        if (km9Var != null) {
            for (jm9 jm9Var : km9Var.a) {
                hashMap.put(Long.valueOf(jm9Var.a), jm9Var);
            }
        }
        jm9[] jm9VarArr = new jm9[arrayList2.size()];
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
            jm9 jm9Var2 = (jm9) hashMap.get(Long.valueOf(jl0Var.a));
            if (jm9Var2 != null && jm9Var2.c == jl0Var.c && jm9Var2.d == jl0Var.d && jm9Var2.e == jl0Var.e && jm9Var2.f == jl0Var.f && jm9Var2.g == jl0Var.i && jm9Var2.h == jl0Var.g) {
                ArrayList arrayList4 = jm9Var2.i;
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
                if (jm9Var2.j.equals(arrayList3) && Arrays.equals(jm9Var2.b, byteArray)) {
                    jm9VarArr[i] = jm9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            jm9VarArr[i] = new jm9(jl0Var.a, byteArray, jl0Var.c, jl0Var.d, jl0Var.e, jl0Var.f, jl0Var.i, jl0Var.g, jl0Var.h != null ? new ArrayList(jl0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((yn9) v59Var.b).findFocus();
        if (findFocus instanceof nl9) {
            ?? r1 = (nl9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? X2 = yn9.X2(r1);
            if (X2 == 0 || X2.getRow() == null) {
                if (!(r1 instanceof uk9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            uk9Var = null;
                            break;
                        }
                        if (parent instanceof uk9) {
                            uk9Var = (uk9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    uk9Var = (uk9) r1;
                }
                if (uk9Var == null || uk9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof ur9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof ur9) {
                        ur9 ur9Var = (ur9) r1;
                        if (ur9Var.getRow() != null) {
                            im9Var = new im9(-1, selectionStart, selectionEnd, ur9Var.getRow().a);
                        }
                    }
                } else {
                    im9Var = new im9(-1, selectionStart, selectionEnd, uk9Var.getRow().a);
                }
            } else if (r1 == X2.getTitleEditText()) {
                im9Var = new im9(0, selectionStart, selectionEnd, X2.getRow().a);
            } else {
                kr9 q = X2.q(r1);
                im9Var = new im9(q != null ? X2.l(q.b) : -1, selectionStart, selectionEnd, X2.getRow().a);
            }
            return new km9(jm9VarArr, im9Var);
        }
        im9Var = im9.e;
        return new km9(jm9VarArr, im9Var);
    }

    public final void c() {
        ol.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        km9 b = b();
        this.e = false;
        km9 km9Var = this.d;
        if (km9Var != null) {
            jm9[] jm9VarArr = km9Var.a;
            jm9[] jm9VarArr2 = b.a;
            if (jm9VarArr.length == jm9VarArr2.length) {
                for (int i = 0; i < jm9VarArr.length; i++) {
                    if (jm9VarArr[i] == jm9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        km9 km9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(km9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((yn9) this.a.b).p3.L();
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
        ua9 ua9Var = this.g;
        ol.r(ua9Var);
        ol.e3(ua9Var, 800L);
        ((yn9) this.a.b).p3.L();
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
        km9 km9Var = (km9) arrayDeque.removeLast();
        this.d = km9Var;
        a(km9Var);
    }

    public final void j() {
        ol.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((yn9) this.a.b).p3.L();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        km9 km9Var = (km9) arrayDeque.removeLast();
        this.d = km9Var;
        a(km9Var);
    }
}

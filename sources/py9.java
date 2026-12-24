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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class py9 {
    public final r39 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final hy9 g = new hy9(this, 1);
    public oy9 d = b();

    public py9(r39 r39Var) {
        this.a = r39Var;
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
    public final void a(oy9 oy9Var) {
        ny9 ny9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(oy9Var.a.length);
        ny9[] ny9VarArr = oy9Var.a;
        int length = ny9VarArr.length;
        int i = 0;
        while (i < length) {
            ny9Var = ny9VarArr[i];
            byte[] bArr = ny9Var.b;
            arrayList = ny9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                tk4.g(th, z);
            }
        }
        my9 my9Var = oy9Var.b;
        r39 r39Var = this.a;
        b0a b0aVar = (b0a) r39Var.b;
        b0aVar.y3.e(false);
        ArrayList arrayList3 = b0aVar.w3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        b0aVar.B4();
        b0aVar.j3.O(false);
        if (my9Var.a >= 0) {
            b0aVar.post(new hw9(b0aVar, my9Var, (byte) 3));
        }
        b0aVar.s3.onContentChanged();
        this.f = false;
        ((b0a) r39Var.b).s3.Y();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        nn0 nn0Var = new nn0(pageBlock, ny9Var.c, ny9Var.d, ny9Var.a);
        nn0Var.e = ny9Var.e;
        nn0Var.f = ny9Var.f;
        nn0Var.i = ny9Var.g;
        nn0Var.g = ny9Var.h;
        nn0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        nn0Var.k.addAll(ny9Var.j);
        arrayList2.add(nn0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, px9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [j3a] */
    public final oy9 b() {
        my9 my9Var;
        ww9 ww9Var;
        ArrayList arrayList;
        r39 r39Var = this.a;
        ArrayList arrayList2 = ((b0a) r39Var.b).w3;
        HashMap hashMap = new HashMap();
        oy9 oy9Var = this.d;
        if (oy9Var != null) {
            for (ny9 ny9Var : oy9Var.a) {
                hashMap.put(Long.valueOf(ny9Var.a), ny9Var);
            }
        }
        ny9[] ny9VarArr = new ny9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            nn0 nn0Var = (nn0) arrayList2.get(i);
            TL_iv.PageBlock pageBlock = nn0Var.b;
            ArrayList arrayList3 = nn0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            ny9 ny9Var2 = (ny9) hashMap.get(Long.valueOf(nn0Var.a));
            if (ny9Var2 != null && ny9Var2.c == nn0Var.c && ny9Var2.d == nn0Var.d && ny9Var2.e == nn0Var.e && ny9Var2.f == nn0Var.f && ny9Var2.g == nn0Var.i && ny9Var2.h == nn0Var.g) {
                ArrayList arrayList4 = ny9Var2.i;
                ArrayList arrayList5 = nn0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (ny9Var2.j.equals(arrayList3) && Arrays.equals(ny9Var2.b, byteArray)) {
                    ny9VarArr[i] = ny9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            ny9VarArr[i] = new ny9(nn0Var.a, byteArray, nn0Var.c, nn0Var.d, nn0Var.e, nn0Var.f, nn0Var.i, nn0Var.g, nn0Var.h != null ? new ArrayList(nn0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((b0a) r39Var.b).findFocus();
        if (findFocus instanceof px9) {
            ?? r1 = (px9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? Y2 = b0a.Y2(r1);
            if (Y2 == 0 || Y2.getRow() == null) {
                if (!(r1 instanceof ww9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            ww9Var = null;
                            break;
                        }
                        if (parent instanceof ww9) {
                            ww9Var = (ww9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    ww9Var = (ww9) r1;
                }
                if (ww9Var == null || ww9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof w3a)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof w3a) {
                        w3a w3aVar = (w3a) r1;
                        if (w3aVar.getRow() != null) {
                            my9Var = new my9(-1, selectionStart, selectionEnd, w3aVar.getRow().a);
                        }
                    }
                } else {
                    my9Var = new my9(-1, selectionStart, selectionEnd, ww9Var.getRow().a);
                }
            } else if (r1 == Y2.getTitleEditText()) {
                my9Var = new my9(0, selectionStart, selectionEnd, Y2.getRow().a);
            } else {
                m3a q = Y2.q(r1);
                my9Var = new my9(q != null ? Y2.l(q.b) : -1, selectionStart, selectionEnd, Y2.getRow().a);
            }
            return new oy9(ny9VarArr, my9Var);
        }
        my9Var = my9.e;
        return new oy9(ny9VarArr, my9Var);
    }

    public final void c() {
        cn.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        oy9 b = b();
        this.e = false;
        oy9 oy9Var = this.d;
        if (oy9Var != null) {
            ny9[] ny9VarArr = oy9Var.a;
            ny9[] ny9VarArr2 = b.a;
            if (ny9VarArr.length == ny9VarArr2.length) {
                for (int i = 0; i < ny9VarArr.length; i++) {
                    if (ny9VarArr[i] == ny9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        oy9 oy9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(oy9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((b0a) this.a.b).s3.Y();
    }

    public final void d() {
        cn.r(this.g);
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
        hy9 hy9Var = this.g;
        cn.r(hy9Var);
        cn.h3(hy9Var, 800L);
        ((b0a) this.a.b).s3.Y();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        cn.r(this.g);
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
        oy9 oy9Var = (oy9) arrayDeque.removeLast();
        this.d = oy9Var;
        a(oy9Var);
    }

    public final void j() {
        cn.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((b0a) this.a.b).s3.Y();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        oy9 oy9Var = (oy9) arrayDeque.removeLast();
        this.d = oy9Var;
        a(oy9Var);
    }
}

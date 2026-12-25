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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ox9 {
    public final r29 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final ov9 g = new ov9(this, 3);
    public nx9 d = b();

    public ox9(r29 r29Var) {
        this.a = r29Var;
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
    public final void a(nx9 nx9Var) {
        mx9 mx9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(nx9Var.a.length);
        mx9[] mx9VarArr = nx9Var.a;
        int length = mx9VarArr.length;
        int i = 0;
        while (i < length) {
            mx9Var = mx9VarArr[i];
            byte[] bArr = mx9Var.b;
            arrayList = mx9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                rk4.g(th, z);
            }
        }
        lx9 lx9Var = nx9Var.b;
        r29 r29Var = this.a;
        az9 az9Var = (az9) r29Var.b;
        az9Var.y3.e(false);
        ArrayList arrayList3 = az9Var.w3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        az9Var.C4();
        az9Var.j3.O(false);
        if (lx9Var.a >= 0) {
            az9Var.post(new jg9(az9Var, lx9Var, (byte) 29));
        }
        az9Var.s3.onContentChanged();
        this.f = false;
        ((az9) r29Var.b).s3.Y();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        mn0 mn0Var = new mn0(pageBlock, mx9Var.c, mx9Var.d, mx9Var.a);
        mn0Var.e = mx9Var.e;
        mn0Var.f = mx9Var.f;
        mn0Var.i = mx9Var.g;
        mn0Var.g = mx9Var.h;
        mn0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        mn0Var.k.addAll(mx9Var.j);
        arrayList2.add(mn0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, pw9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [i2a] */
    public final nx9 b() {
        lx9 lx9Var;
        wv9 wv9Var;
        ArrayList arrayList;
        r29 r29Var = this.a;
        ArrayList arrayList2 = ((az9) r29Var.b).w3;
        HashMap hashMap = new HashMap();
        nx9 nx9Var = this.d;
        if (nx9Var != null) {
            for (mx9 mx9Var : nx9Var.a) {
                hashMap.put(Long.valueOf(mx9Var.a), mx9Var);
            }
        }
        mx9[] mx9VarArr = new mx9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            mn0 mn0Var = (mn0) arrayList2.get(i);
            TL_iv.PageBlock pageBlock = mn0Var.b;
            ArrayList arrayList3 = mn0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            mx9 mx9Var2 = (mx9) hashMap.get(Long.valueOf(mn0Var.a));
            if (mx9Var2 != null && mx9Var2.c == mn0Var.c && mx9Var2.d == mn0Var.d && mx9Var2.e == mn0Var.e && mx9Var2.f == mn0Var.f && mx9Var2.g == mn0Var.i && mx9Var2.h == mn0Var.g) {
                ArrayList arrayList4 = mx9Var2.i;
                ArrayList arrayList5 = mn0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (mx9Var2.j.equals(arrayList3) && Arrays.equals(mx9Var2.b, byteArray)) {
                    mx9VarArr[i] = mx9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            mx9VarArr[i] = new mx9(mn0Var.a, byteArray, mn0Var.c, mn0Var.d, mn0Var.e, mn0Var.f, mn0Var.i, mn0Var.g, mn0Var.h != null ? new ArrayList(mn0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((az9) r29Var.b).findFocus();
        if (findFocus instanceof pw9) {
            ?? r1 = (pw9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? Z2 = az9.Z2(r1);
            if (Z2 == 0 || Z2.getRow() == null) {
                if (!(r1 instanceof wv9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            wv9Var = null;
                            break;
                        }
                        if (parent instanceof wv9) {
                            wv9Var = (wv9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    wv9Var = (wv9) r1;
                }
                if (wv9Var == null || wv9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof v2a)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof v2a) {
                        v2a v2aVar = (v2a) r1;
                        if (v2aVar.getRow() != null) {
                            lx9Var = new lx9(-1, selectionStart, selectionEnd, v2aVar.getRow().a);
                        }
                    }
                } else {
                    lx9Var = new lx9(-1, selectionStart, selectionEnd, wv9Var.getRow().a);
                }
            } else if (r1 == Z2.getTitleEditText()) {
                lx9Var = new lx9(0, selectionStart, selectionEnd, Z2.getRow().a);
            } else {
                l2a q = Z2.q(r1);
                lx9Var = new lx9(q != null ? Z2.l(q.b) : -1, selectionStart, selectionEnd, Z2.getRow().a);
            }
            return new nx9(mx9VarArr, lx9Var);
        }
        lx9Var = lx9.e;
        return new nx9(mx9VarArr, lx9Var);
    }

    public final void c() {
        cn.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        nx9 b = b();
        this.e = false;
        nx9 nx9Var = this.d;
        if (nx9Var != null) {
            mx9[] mx9VarArr = nx9Var.a;
            mx9[] mx9VarArr2 = b.a;
            if (mx9VarArr.length == mx9VarArr2.length) {
                for (int i = 0; i < mx9VarArr.length; i++) {
                    if (mx9VarArr[i] == mx9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        nx9 nx9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(nx9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((az9) this.a.b).s3.Y();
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
        ov9 ov9Var = this.g;
        cn.r(ov9Var);
        cn.h3(ov9Var, 800L);
        ((az9) this.a.b).s3.Y();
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
        nx9 nx9Var = (nx9) arrayDeque.removeLast();
        this.d = nx9Var;
        a(nx9Var);
    }

    public final void j() {
        cn.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((az9) this.a.b).s3.Y();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        nx9 nx9Var = (nx9) arrayDeque.removeLast();
        this.d = nx9Var;
        a(nx9Var);
    }
}

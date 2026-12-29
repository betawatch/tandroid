// default package

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class uq9 {
    public final hj8 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final um9 g = new um9(this, 6);
    public tq9 d = b();

    public uq9(hj8 hj8Var) {
        this.a = hj8Var;
    }

    public static void e(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            if (pageBlock.text == null) {
                pageBlock.text = new TL_iv.textEmpty();
            }
            if (pageBlock.caption == null) {
                yjc yjcVar = new yjc();
                yjcVar.text = new TL_iv.textEmpty();
                yjcVar.credit = new TL_iv.textEmpty();
                pageBlock.caption = yjcVar;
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
                    pageblockmap.geo = new m3c();
                    return;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
                if (pageblocktable.title == null) {
                    pageblocktable.title = new TL_iv.textEmpty();
                }
                ArrayList<jkc> arrayList2 = pageblocktable.rows;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    pageblocktable.rows = arrayList2;
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    jkc jkcVar = arrayList2.get(i3);
                    i3++;
                    jkc jkcVar2 = jkcVar;
                    if (jkcVar2 != null) {
                        ArrayList<ikc> arrayList3 = jkcVar2.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            jkcVar2.cells = arrayList3;
                        }
                        int size3 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            ikc ikcVar = arrayList3.get(i4);
                            i4++;
                            ikc ikcVar2 = ikcVar;
                            if (ikcVar2 != null && ikcVar2.text == null) {
                                ikcVar2.text = new TL_iv.textEmpty();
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
    public final void a(tq9 tq9Var) {
        sq9 sq9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(tq9Var.a.length);
        sq9[] sq9VarArr = tq9Var.a;
        int length = sq9VarArr.length;
        int i = 0;
        while (i < length) {
            sq9Var = sq9VarArr[i];
            byte[] bArr = sq9Var.b;
            arrayList = sq9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                ug4.g(th, z);
            }
        }
        rq9 rq9Var = tq9Var.b;
        hj8 hj8Var = this.a;
        fs9 fs9Var = (fs9) hj8Var.b;
        fs9Var.y3.e(false);
        ArrayList arrayList3 = fs9Var.w3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        fs9Var.C4();
        fs9Var.j3.O(false);
        if (rq9Var.a >= 0) {
            fs9Var.post(new po9(fs9Var, rq9Var, (byte) 3));
        }
        fs9Var.s3.onContentChanged();
        this.f = false;
        ((fs9) hj8Var.b).s3.c0();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        nm0 nm0Var = new nm0(pageBlock, sq9Var.c, sq9Var.d, sq9Var.a);
        nm0Var.e = sq9Var.e;
        nm0Var.f = sq9Var.f;
        nm0Var.i = sq9Var.g;
        nm0Var.g = sq9Var.h;
        nm0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        nm0Var.k.addAll(sq9Var.j);
        arrayList2.add(nm0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, wp9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [ov9] */
    public final tq9 b() {
        rq9 rq9Var;
        dp9 dp9Var;
        ArrayList arrayList;
        hj8 hj8Var = this.a;
        ArrayList arrayList2 = ((fs9) hj8Var.b).w3;
        HashMap hashMap = new HashMap();
        tq9 tq9Var = this.d;
        if (tq9Var != null) {
            for (sq9 sq9Var : tq9Var.a) {
                hashMap.put(Long.valueOf(sq9Var.a), sq9Var);
            }
        }
        sq9[] sq9VarArr = new sq9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            nm0 nm0Var = (nm0) arrayList2.get(i);
            TL_iv.PageBlock pageBlock = nm0Var.b;
            ArrayList arrayList3 = nm0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            sq9 sq9Var2 = (sq9) hashMap.get(Long.valueOf(nm0Var.a));
            if (sq9Var2 != null && sq9Var2.c == nm0Var.c && sq9Var2.d == nm0Var.d && sq9Var2.e == nm0Var.e && sq9Var2.f == nm0Var.f && sq9Var2.g == nm0Var.i && sq9Var2.h == nm0Var.g) {
                ArrayList arrayList4 = sq9Var2.i;
                ArrayList arrayList5 = nm0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (sq9Var2.j.equals(arrayList3) && Arrays.equals(sq9Var2.b, byteArray)) {
                    sq9VarArr[i] = sq9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            sq9VarArr[i] = new sq9(nm0Var.a, byteArray, nm0Var.c, nm0Var.d, nm0Var.e, nm0Var.f, nm0Var.i, nm0Var.g, nm0Var.h != null ? new ArrayList(nm0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((fs9) hj8Var.b).findFocus();
        if (findFocus instanceof wp9) {
            ?? r1 = (wp9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? Z2 = fs9.Z2(r1);
            if (Z2 == 0 || Z2.getRow() == null) {
                if (!(r1 instanceof dp9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            dp9Var = null;
                            break;
                        }
                        if (parent instanceof dp9) {
                            dp9Var = (dp9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    dp9Var = (dp9) r1;
                }
                if (dp9Var == null || dp9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof bw9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof bw9) {
                        bw9 bw9Var = (bw9) r1;
                        if (bw9Var.getRow() != null) {
                            rq9Var = new rq9(-1, selectionStart, selectionEnd, bw9Var.getRow().a);
                        }
                    }
                } else {
                    rq9Var = new rq9(-1, selectionStart, selectionEnd, dp9Var.getRow().a);
                }
            } else if (r1 == Z2.getTitleEditText()) {
                rq9Var = new rq9(0, selectionStart, selectionEnd, Z2.getRow().a);
            } else {
                rv9 q = Z2.q(r1);
                rq9Var = new rq9(q != null ? Z2.l(q.b) : -1, selectionStart, selectionEnd, Z2.getRow().a);
            }
            return new tq9(sq9VarArr, rq9Var);
        }
        rq9Var = rq9.e;
        return new tq9(sq9VarArr, rq9Var);
    }

    public final void c() {
        nm.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        tq9 b = b();
        this.e = false;
        tq9 tq9Var = this.d;
        if (tq9Var != null) {
            sq9[] sq9VarArr = tq9Var.a;
            sq9[] sq9VarArr2 = b.a;
            if (sq9VarArr.length == sq9VarArr2.length) {
                for (int i = 0; i < sq9VarArr.length; i++) {
                    if (sq9VarArr[i] == sq9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        tq9 tq9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(tq9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((fs9) this.a.b).s3.c0();
    }

    public final void d() {
        nm.r(this.g);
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
        um9 um9Var = this.g;
        nm.r(um9Var);
        nm.i3(um9Var, 800L);
        ((fs9) this.a.b).s3.c0();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        nm.r(this.g);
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
        tq9 tq9Var = (tq9) arrayDeque.removeLast();
        this.d = tq9Var;
        a(tq9Var);
    }

    public final void j() {
        nm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((fs9) this.a.b).s3.c0();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        tq9 tq9Var = (tq9) arrayDeque.removeLast();
        this.d = tq9Var;
        a(tq9Var);
    }
}

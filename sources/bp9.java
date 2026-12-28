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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class bp9 {
    public final ph8 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final vm9 g = new vm9(this, 4);
    public ap9 d = b();

    public bp9(ph8 ph8Var) {
        this.a = ph8Var;
    }

    public static void e(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            if (pageBlock.text == null) {
                pageBlock.text = new TL_iv.textEmpty();
            }
            if (pageBlock.caption == null) {
                ghc ghcVar = new ghc();
                ghcVar.text = new TL_iv.textEmpty();
                ghcVar.credit = new TL_iv.textEmpty();
                pageBlock.caption = ghcVar;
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
                    pageblockmap.geo = new v0c();
                    return;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
                if (pageblocktable.title == null) {
                    pageblocktable.title = new TL_iv.textEmpty();
                }
                ArrayList<rhc> arrayList2 = pageblocktable.rows;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    pageblocktable.rows = arrayList2;
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    rhc rhcVar = arrayList2.get(i3);
                    i3++;
                    rhc rhcVar2 = rhcVar;
                    if (rhcVar2 != null) {
                        ArrayList<qhc> arrayList3 = rhcVar2.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            rhcVar2.cells = arrayList3;
                        }
                        int size3 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            qhc qhcVar = arrayList3.get(i4);
                            i4++;
                            qhc qhcVar2 = qhcVar;
                            if (qhcVar2 != null && qhcVar2.text == null) {
                                qhcVar2.text = new TL_iv.textEmpty();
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
    public final void a(ap9 ap9Var) {
        zo9 zo9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(ap9Var.a.length);
        zo9[] zo9VarArr = ap9Var.a;
        int length = zo9VarArr.length;
        int i = 0;
        while (i < length) {
            zo9Var = zo9VarArr[i];
            byte[] bArr = zo9Var.b;
            arrayList = zo9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                tg4.g(th, z);
            }
        }
        yo9 yo9Var = ap9Var.b;
        ph8 ph8Var = this.a;
        mq9 mq9Var = (mq9) ph8Var.b;
        mq9Var.y3.e(false);
        ArrayList arrayList3 = mq9Var.w3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        mq9Var.C4();
        mq9Var.j3.O(false);
        if (yo9Var.a >= 0) {
            mq9Var.post(new e89(mq9Var, yo9Var, (byte) 28));
        }
        mq9Var.s3.onContentChanged();
        this.f = false;
        ((mq9) ph8Var.b).s3.e0();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        nm0 nm0Var = new nm0(pageBlock, zo9Var.c, zo9Var.d, zo9Var.a);
        nm0Var.e = zo9Var.e;
        nm0Var.f = zo9Var.f;
        nm0Var.i = zo9Var.g;
        nm0Var.g = zo9Var.h;
        nm0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        nm0Var.k.addAll(zo9Var.j);
        arrayList2.add(nm0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, do9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [ut9] */
    public final ap9 b() {
        yo9 yo9Var;
        kn9 kn9Var;
        ArrayList arrayList;
        ph8 ph8Var = this.a;
        ArrayList arrayList2 = ((mq9) ph8Var.b).w3;
        HashMap hashMap = new HashMap();
        ap9 ap9Var = this.d;
        if (ap9Var != null) {
            for (zo9 zo9Var : ap9Var.a) {
                hashMap.put(Long.valueOf(zo9Var.a), zo9Var);
            }
        }
        zo9[] zo9VarArr = new zo9[arrayList2.size()];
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
            zo9 zo9Var2 = (zo9) hashMap.get(Long.valueOf(nm0Var.a));
            if (zo9Var2 != null && zo9Var2.c == nm0Var.c && zo9Var2.d == nm0Var.d && zo9Var2.e == nm0Var.e && zo9Var2.f == nm0Var.f && zo9Var2.g == nm0Var.i && zo9Var2.h == nm0Var.g) {
                ArrayList arrayList4 = zo9Var2.i;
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
                if (zo9Var2.j.equals(arrayList3) && Arrays.equals(zo9Var2.b, byteArray)) {
                    zo9VarArr[i] = zo9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            zo9VarArr[i] = new zo9(nm0Var.a, byteArray, nm0Var.c, nm0Var.d, nm0Var.e, nm0Var.f, nm0Var.i, nm0Var.g, nm0Var.h != null ? new ArrayList(nm0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((mq9) ph8Var.b).findFocus();
        if (findFocus instanceof do9) {
            ?? r1 = (do9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? Z2 = mq9.Z2(r1);
            if (Z2 == 0 || Z2.getRow() == null) {
                if (!(r1 instanceof kn9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            kn9Var = null;
                            break;
                        }
                        if (parent instanceof kn9) {
                            kn9Var = (kn9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    kn9Var = (kn9) r1;
                }
                if (kn9Var == null || kn9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof hu9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof hu9) {
                        hu9 hu9Var = (hu9) r1;
                        if (hu9Var.getRow() != null) {
                            yo9Var = new yo9(-1, selectionStart, selectionEnd, hu9Var.getRow().a);
                        }
                    }
                } else {
                    yo9Var = new yo9(-1, selectionStart, selectionEnd, kn9Var.getRow().a);
                }
            } else if (r1 == Z2.getTitleEditText()) {
                yo9Var = new yo9(0, selectionStart, selectionEnd, Z2.getRow().a);
            } else {
                xt9 q = Z2.q(r1);
                yo9Var = new yo9(q != null ? Z2.l(q.b) : -1, selectionStart, selectionEnd, Z2.getRow().a);
            }
            return new ap9(zo9VarArr, yo9Var);
        }
        yo9Var = yo9.e;
        return new ap9(zo9VarArr, yo9Var);
    }

    public final void c() {
        nm.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        ap9 b = b();
        this.e = false;
        ap9 ap9Var = this.d;
        if (ap9Var != null) {
            zo9[] zo9VarArr = ap9Var.a;
            zo9[] zo9VarArr2 = b.a;
            if (zo9VarArr.length == zo9VarArr2.length) {
                for (int i = 0; i < zo9VarArr.length; i++) {
                    if (zo9VarArr[i] == zo9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        ap9 ap9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(ap9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((mq9) this.a.b).s3.e0();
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
        vm9 vm9Var = this.g;
        nm.r(vm9Var);
        nm.i3(vm9Var, 800L);
        ((mq9) this.a.b).s3.e0();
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
        ap9 ap9Var = (ap9) arrayDeque.removeLast();
        this.d = ap9Var;
        a(ap9Var);
    }

    public final void j() {
        nm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((mq9) this.a.b).s3.e0();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        ap9 ap9Var = (ap9) arrayDeque.removeLast();
        this.d = ap9Var;
        a(ap9Var);
    }
}

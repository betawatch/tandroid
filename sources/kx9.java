// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class kx9 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;

    public static void a(TL_iv.RichText richText, int i, kx9 kx9Var) {
        if (richText != null) {
            kx9Var.a = s2a.l(richText).length() + kx9Var.a;
            int c = c(richText) + i;
            if (c > kx9Var.c) {
                kx9Var.c = c;
            }
        }
    }

    public static void b(TL_iv.PageBlock pageBlock, int i, kx9 kx9Var) {
        int i2;
        if (pageBlock != null) {
            if (i > kx9Var.c) {
                kx9Var.c = i;
            }
            a(pageBlock.text, i, kx9Var);
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                a(((TL_iv.pageBlockBlockquote) pageBlock).caption, i, kx9Var);
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                a(((TL_iv.pageBlockPullquote) pageBlock).caption, i, kx9Var);
                return;
            }
            int i3 = 0;
            if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                a(pageblockblockquoteblocks.caption, i, kx9Var);
                kx9Var.b = pageblockblockquoteblocks.blocks.size() + kx9Var.b;
                while (i3 < pageblockblockquoteblocks.blocks.size()) {
                    b(pageblockblockquoteblocks.blocks.get(i3), i + 1, kx9Var);
                    i3++;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                a(pageblockdetails.title, i, kx9Var);
                kx9Var.b = pageblockdetails.blocks.size() + kx9Var.b;
                while (i3 < pageblockdetails.blocks.size()) {
                    b(pageblockdetails.blocks.get(i3), i + 1, kx9Var);
                    i3++;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockList) {
                TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                kx9Var.b = pageblocklist.items.size() + kx9Var.b;
                for (int i4 = 0; i4 < pageblocklist.items.size(); i4++) {
                    TL_iv.PageListItem pageListItem = pageblocklist.items.get(i4);
                    int i5 = i + 1;
                    if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                        a(((TL_iv.TL_pageListItemText) pageListItem).text, i5, kx9Var);
                    } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                        ArrayList<TL_iv.PageBlock> arrayList = ((TL_iv.TL_pageListItemBlocks) pageListItem).blocks;
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            b(arrayList.get(i6), i5, kx9Var);
                        }
                    }
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                kx9Var.b = pageblockorderedlist.items.size() + kx9Var.b;
                for (int i7 = 0; i7 < pageblockorderedlist.items.size(); i7++) {
                    TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i7);
                    int i8 = i + 1;
                    if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemText) {
                        a(((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem).text, i8, kx9Var);
                    } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                        ArrayList<TL_iv.PageBlock> arrayList2 = ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem).blocks;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            b(arrayList2.get(i9), i8, kx9Var);
                        }
                    }
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
                a(pageblocktable.title, i, kx9Var);
                ArrayList<d5c> arrayList3 = pageblocktable.rows;
                if (arrayList3 != null) {
                    kx9Var.b = arrayList3.size() + kx9Var.b;
                    for (int i10 = 0; i10 < pageblocktable.rows.size(); i10++) {
                        d5c d5cVar = pageblocktable.rows.get(i10);
                        if (d5cVar.cells != null) {
                            i2 = 0;
                            for (int i11 = 0; i11 < d5cVar.cells.size(); i11++) {
                                TL_iv.pageTableCell pagetablecell = d5cVar.cells.get(i11);
                                i2 += hld.n(pagetablecell);
                                a(pagetablecell.text, i + 1, kx9Var);
                            }
                        } else {
                            i2 = 0;
                        }
                        if (i2 > kx9Var.e) {
                            kx9Var.e = i2;
                        }
                    }
                    return;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                ArrayList<TL_keyboard.PageButton> arrayList4 = ((TL_iv.pageBlockButtonRow) pageBlock).buttons;
                if (arrayList4 != null) {
                    int size = arrayList4.size();
                    while (i3 < size) {
                        TL_keyboard.PageButton pageButton = arrayList4.get(i3);
                        i3++;
                        TL_keyboard.PageButton pageButton2 = pageButton;
                        if (pageButton2 != null) {
                            a(pageButton2.text, i + 1, kx9Var);
                        }
                    }
                    return;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockCollage) {
                c5c c5cVar = pageBlock.caption;
                if (c5cVar != null) {
                    a(c5cVar.text, i, kx9Var);
                    a(c5cVar.credit, i, kx9Var);
                }
                ArrayList<TL_iv.PageBlock> arrayList5 = ((TL_iv.pageBlockCollage) pageBlock).items;
                while (i3 < arrayList5.size()) {
                    b(arrayList5.get(i3), i + 1, kx9Var);
                    i3++;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                c5c c5cVar2 = pageBlock.caption;
                if (c5cVar2 != null) {
                    a(c5cVar2.text, i, kx9Var);
                    a(c5cVar2.credit, i, kx9Var);
                }
                ArrayList<TL_iv.PageBlock> arrayList6 = ((TL_iv.pageBlockSlideshow) pageBlock).items;
                while (i3 < arrayList6.size()) {
                    b(arrayList6.get(i3), i + 1, kx9Var);
                    i3++;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockMath) {
                String str = ((TL_iv.pageBlockMath) pageBlock).source;
                if (str != null) {
                    kx9Var.a = str.length() + kx9Var.a;
                    return;
                }
                return;
            }
            c5c c5cVar3 = pageBlock.caption;
            if (c5cVar3 == null) {
                return;
            }
            a(c5cVar3.text, i, kx9Var);
            a(c5cVar3.credit, i, kx9Var);
        }
    }

    public static int c(TL_iv.RichText richText) {
        int i = 0;
        if (richText == null || (richText instanceof TL_iv.textEmpty) || (richText instanceof TL_iv.textPlain) || (richText instanceof TL_iv.textCustomEmoji)) {
            return 0;
        }
        if (!(richText instanceof TL_iv.textConcat)) {
            return c(richText.text) + 1;
        }
        ArrayList<TL_iv.RichText> arrayList = ((TL_iv.textConcat) richText).texts;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            TL_iv.RichText richText2 = arrayList.get(i2);
            i2++;
            i = Math.max(i, c(richText2));
        }
        return i;
    }
}

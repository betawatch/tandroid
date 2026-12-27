// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.IdentityHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r1a {
    public final ArrayList a;
    public final int b;

    public r1a(ArrayList arrayList, int i) {
        this.a = arrayList;
        this.b = i;
    }

    public static void a(TL_iv.RichText richText, ArrayList arrayList) {
        if (richText == null || g(richText) <= 0) {
            return;
        }
        arrayList.add(richText);
    }

    public static void b(TL_iv.RichText richText, StringBuilder sb, ArrayList arrayList) {
        TLRPC.MessageEntity messageEntity;
        int length;
        if (richText == null || (richText instanceof TL_iv.textEmpty) || (richText instanceof TL_iv.textImage)) {
            return;
        }
        if (richText instanceof TL_iv.textPlain) {
            String str = ((TL_iv.textPlain) richText).text;
            if (str != null) {
                sb.append(str);
                return;
            }
            return;
        }
        if (richText instanceof TL_iv.textMath) {
            String str2 = ((TL_iv.textMath) richText).source;
            if (str2 != null) {
                sb.append(str2);
                return;
            }
            return;
        }
        int length2 = sb.length();
        if (richText instanceof TL_iv.textCustomEmoji) {
            TL_iv.textCustomEmoji textcustomemoji = (TL_iv.textCustomEmoji) richText;
            sb.append(TextUtils.isEmpty(textcustomemoji.alt) ? "😀" : textcustomemoji.alt);
            if (arrayList != null) {
                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                tL_messageEntityCustomEmoji.document_id = textcustomemoji.document_id;
                int length3 = sb.length();
                if (length3 > length2) {
                    tL_messageEntityCustomEmoji.offset = length2;
                    tL_messageEntityCustomEmoji.length = length3 - length2;
                    arrayList.add(tL_messageEntityCustomEmoji);
                    return;
                }
                return;
            }
            return;
        }
        if (richText instanceof TL_iv.textConcat) {
            ArrayList<TL_iv.RichText> arrayList2 = richText.texts;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TL_iv.RichText richText2 = arrayList2.get(i);
                i++;
                b(richText2, sb, arrayList);
            }
            return;
        }
        if (richText instanceof TL_iv.textDiff) {
            TL_iv.textDiff textdiff = (TL_iv.textDiff) richText;
            b(s2a.j(textdiff.text) ? textdiff.old_text : textdiff.text, sb, arrayList);
            return;
        }
        b(richText.text, sb, arrayList);
        if (arrayList != null) {
            if (richText instanceof TL_iv.textBold) {
                messageEntity = new TLRPC.TL_messageEntityBold();
            } else if (richText instanceof TL_iv.textItalic) {
                messageEntity = new TLRPC.TL_messageEntityItalic();
            } else if (richText instanceof TL_iv.textUnderline) {
                messageEntity = new TLRPC.TL_messageEntityUnderline();
            } else if (richText instanceof TL_iv.textStrike) {
                messageEntity = new TLRPC.TL_messageEntityStrike();
            } else if (richText instanceof TL_iv.textFixed) {
                messageEntity = new TLRPC.TL_messageEntityCode();
            } else if (richText instanceof TL_iv.textSpoiler) {
                messageEntity = new TLRPC.TL_messageEntitySpoiler();
            } else if (richText instanceof TL_iv.textUrl) {
                TLRPC.TL_messageEntityTextUrl tL_messageEntityTextUrl = new TLRPC.TL_messageEntityTextUrl();
                tL_messageEntityTextUrl.url = ((TL_iv.textUrl) richText).url;
                messageEntity = tL_messageEntityTextUrl;
            } else {
                messageEntity = null;
            }
            if (messageEntity == null || (length = sb.length()) <= length2) {
                return;
            }
            messageEntity.offset = length2;
            messageEntity.length = length - length2;
            arrayList.add(messageEntity);
        }
    }

    public static boolean c(hh7 hh7Var) {
        TLRPC.Message message;
        j6c j6cVar;
        n1a n1aVar;
        return (hh7Var == null || (message = hh7Var.k) == null || (j6cVar = message.rich_message) == null || (n1aVar = hh7Var.z2) == null || n1aVar.c != j6cVar) ? false : true;
    }

    public static void d(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if ((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockFooter) || (pageBlock instanceof TL_iv.pageBlockThinking) || (pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                    a(pageBlock.text, arrayList2);
                } else if (pageBlock instanceof TL_iv.pageBlockMath) {
                    String str = ((TL_iv.pageBlockMath) pageBlock).source;
                    if (!TextUtils.isEmpty(str)) {
                        TL_iv.textMath textmath = new TL_iv.textMath();
                        textmath.source = str;
                        arrayList2.add(textmath);
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    a(pageBlock.text, arrayList2);
                    a(((TL_iv.pageBlockBlockquote) pageBlock).caption, arrayList2);
                } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    d(pageblockblockquoteblocks.blocks, arrayList2);
                    a(pageblockblockquoteblocks.caption, arrayList2);
                } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    a(pageBlock.text, arrayList2);
                    a(((TL_iv.pageBlockPullquote) pageBlock).caption, arrayList2);
                } else if (pageBlock instanceof TL_iv.pageBlockList) {
                    ArrayList<TL_iv.PageListItem> arrayList3 = ((TL_iv.pageBlockList) pageBlock).items;
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TL_iv.PageListItem pageListItem = arrayList3.get(i2);
                        i2++;
                        TL_iv.PageListItem pageListItem2 = pageListItem;
                        if (pageListItem2 instanceof TL_iv.TL_pageListItemText) {
                            a(((TL_iv.TL_pageListItemText) pageListItem2).text, arrayList2);
                        } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                            d(((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, arrayList2);
                        }
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                    ArrayList<TL_iv.PageListOrderedItem> arrayList4 = ((TL_iv.pageBlockOrderedList) pageBlock).items;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        TL_iv.PageListOrderedItem pageListOrderedItem = arrayList4.get(i3);
                        i3++;
                        TL_iv.PageListOrderedItem pageListOrderedItem2 = pageListOrderedItem;
                        if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemText) {
                            a(((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, arrayList2);
                        } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                            d(((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, arrayList2);
                        }
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
                    a(pageblocktable.title, arrayList2);
                    ArrayList<d5c> arrayList5 = pageblocktable.rows;
                    int size4 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        d5c d5cVar = arrayList5.get(i4);
                        i4++;
                        ArrayList<TL_iv.pageTableCell> arrayList6 = d5cVar.cells;
                        int size5 = arrayList6.size();
                        int i5 = 0;
                        while (i5 < size5) {
                            TL_iv.pageTableCell pagetablecell = arrayList6.get(i5);
                            i5++;
                            a(pagetablecell.text, arrayList2);
                        }
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    a(pageblockdetails.title, arrayList2);
                    d(pageblockdetails.blocks, arrayList2);
                } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockMap)) {
                    c5c c5cVar = pageBlock.caption;
                    if (c5cVar != null) {
                        a(c5cVar.text, arrayList2);
                        a(c5cVar.credit, arrayList2);
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    d(((TL_iv.pageBlockCollage) pageBlock).items, arrayList2);
                    c5c c5cVar2 = pageBlock.caption;
                    if (c5cVar2 != null) {
                        a(c5cVar2.text, arrayList2);
                        a(c5cVar2.credit, arrayList2);
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    d(((TL_iv.pageBlockSlideshow) pageBlock).items, arrayList2);
                    c5c c5cVar3 = pageBlock.caption;
                    if (c5cVar3 != null) {
                        a(c5cVar3.text, arrayList2);
                        a(c5cVar3.credit, arrayList2);
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public static ArrayList e(j6c j6cVar) {
        ArrayList arrayList = new ArrayList();
        if (j6cVar != null) {
            d(j6cVar.blocks, arrayList);
        }
        return arrayList;
    }

    public static int[] f(hh7 hh7Var, String str, int i) {
        ArrayList arrayList;
        int[] iArr = null;
        if (hh7Var == null || hh7Var.z2 == null || TextUtils.isEmpty(str)) {
            return null;
        }
        n1a n1aVar = hh7Var.z2;
        j6c j6cVar = n1aVar.c;
        ArrayList arrayList2 = n1aVar.n;
        ArrayList e = e(j6cVar);
        if (e.isEmpty()) {
            return null;
        }
        int[] iArr2 = new int[e.size()];
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (int i3 = 0; i3 < e.size(); i3++) {
            if (i3 > 0) {
                sb.append('\n');
            }
            iArr2[i3] = sb.length();
            b((TL_iv.RichText) e.get(i3), sb, null);
        }
        int Z = hh7.Z(i, sb.toString(), str);
        if (Z < 0) {
            return null;
        }
        int length = str.length() + Z;
        IdentityHashMap identityHashMap = new IdentityHashMap();
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            CharSequence l = l((rod) arrayList2.get(i4));
            if (l instanceof Spanned) {
                Spanned spanned = (Spanned) l;
                int intValue = ((Integer) n1aVar.o.get(i4)).intValue();
                h0a[] h0aVarArr = (h0a[]) spanned.getSpans(i2, l.length(), h0a.class);
                int length2 = h0aVarArr.length;
                int i5 = i2;
                while (i5 < length2) {
                    h0a h0aVar = h0aVarArr[i5];
                    int[] iArr3 = iArr;
                    if (identityHashMap.containsKey(h0aVar.a)) {
                        arrayList = arrayList2;
                    } else {
                        arrayList = arrayList2;
                        identityHashMap.put(h0aVar.a, new int[]{spanned.getSpanStart(h0aVar) + intValue, spanned.getSpanEnd(h0aVar) + intValue, h0aVar.b});
                    }
                    i5++;
                    iArr = iArr3;
                    arrayList2 = arrayList;
                }
            }
            i4++;
            iArr = iArr;
            arrayList2 = arrayList2;
            i2 = 0;
        }
        int[] iArr4 = iArr;
        int i6 = -1;
        int i7 = -1;
        for (int i8 = 0; i8 < e.size(); i8++) {
            int g = g((TL_iv.RichText) e.get(i8)) + iArr2[i8];
            if (i6 < 0 && Z < g && identityHashMap.containsKey(e.get(i8))) {
                i6 = i8;
            }
            if (iArr2[i8] < length && identityHashMap.containsKey(e.get(i8))) {
                i7 = i8;
            }
        }
        if (i6 < 0 || i7 < 0 || i6 > i7) {
            return iArr4;
        }
        int[] iArr5 = (int[]) identityHashMap.get(e.get(i6));
        int[] iArr6 = (int[]) identityHashMap.get(e.get(i7));
        int i9 = i(n1aVar, (TL_iv.RichText) e.get(i6), iArr5[2], Math.max(0, Z - iArr2[i6]), false);
        int i10 = i(n1aVar, (TL_iv.RichText) e.get(i7), iArr6[2], Math.min(g((TL_iv.RichText) e.get(i7)), length - iArr2[i7]), true);
        int i11 = iArr5[0];
        int min = Math.min(i9, iArr5[1] - i11) + i11;
        int i12 = iArr6[0];
        int min2 = Math.min(i10, iArr6[1] - i12) + i12;
        return min2 <= min ? iArr4 : new int[]{min, min2};
    }

    public static int g(TL_iv.RichText richText) {
        StringBuilder sb = new StringBuilder();
        b(richText, sb, null);
        return sb.toString().length();
    }

    public static String h(ArrayList arrayList, ArrayList arrayList2) {
        StringBuilder sb = new StringBuilder();
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (i > 0) {
                    sb.append('\n');
                }
                b((TL_iv.RichText) arrayList.get(i), sb, arrayList2);
            }
        }
        return sb.toString();
    }

    public static int i(n1a n1aVar, TL_iv.RichText richText, int i, int i2, boolean z) {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        SpannableStringBuilder o = n1aVar.o(richText, i, identityHashMap);
        int j = j(richText, identityHashMap, i2, z, new int[]{0});
        return j < 0 ? o.length() : j;
    }

    public static int j(TL_iv.RichText richText, IdentityHashMap identityHashMap, int i, boolean z, int[] iArr) {
        if (richText == null || (richText instanceof TL_iv.textEmpty) || (richText instanceof TL_iv.textImage)) {
            return -1;
        }
        int[] iArr2 = (int[]) identityHashMap.get(richText);
        int i2 = 0;
        if (richText instanceof TL_iv.textConcat) {
            ArrayList<TL_iv.RichText> arrayList = richText.texts;
            int size = arrayList.size();
            while (i2 < size) {
                TL_iv.RichText richText2 = arrayList.get(i2);
                i2++;
                int j = j(richText2, identityHashMap, i, z, iArr);
                if (j >= 0) {
                    return j;
                }
            }
            return -1;
        }
        if (richText instanceof TL_iv.textDiff) {
            TL_iv.textDiff textdiff = (TL_iv.textDiff) richText;
            return j(s2a.j(textdiff.text) ? textdiff.old_text : textdiff.text, identityHashMap, i, z, iArr);
        }
        boolean z2 = richText instanceof TL_iv.textPlain;
        if (!z2 && !(richText instanceof TL_iv.textMath) && !(richText instanceof TL_iv.textCustomEmoji) && !(richText instanceof TL_iv.textButton)) {
            return j(richText.text, identityHashMap, i, z, iArr);
        }
        int g = g(richText);
        int i3 = iArr[0];
        int i4 = i - i3;
        iArr[0] = i3 + g;
        if (iArr2 == null) {
            return -1;
        }
        if (z) {
            if (i4 > g) {
                return -1;
            }
        } else if (i4 >= g) {
            return -1;
        }
        if (z2) {
            int i5 = iArr2[1];
            int i6 = iArr2[0];
            if (i5 - i6 == g) {
                return Math.max(0, i4) + i6;
            }
        }
        return (!z || i4 <= 0) ? iArr2[0] : iArr2[1];
    }

    public static r1a k(int i, int i2, hh7 hh7Var) {
        int intValue;
        int intValue2;
        boolean z;
        int i3;
        TL_iv.RichText b;
        int i4;
        if (c(hh7Var)) {
            n1a n1aVar = hh7Var.z2;
            int f = wp7.w1(hh7Var.K1).r4.d2.f();
            ArrayList e = e(n1aVar.c);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            for (int i5 = 0; i5 < e.size(); i5++) {
                identityHashMap.put((TL_iv.RichText) e.get(i5), Integer.valueOf(i5));
            }
            boolean z2 = true;
            hs n = n(n1aVar, Math.min(i, i2), true, identityHashMap);
            hs n2 = n(n1aVar, Math.max(i, i2), false, identityHashMap);
            if (n != null) {
                int i6 = n.a;
                if (n2 != null && (intValue = ((Integer) identityHashMap.get(((h0a) n.c).a)).intValue()) <= (intValue2 = ((Integer) identityHashMap.get(((h0a) n2.c).a)).intValue()) && (intValue != intValue2 || i6 < n2.a)) {
                    q1a a = q1a.a(n1aVar, n);
                    q1a a2 = intValue == intValue2 ? a : q1a.a(n1aVar, n2);
                    if (a != null && a2 != null) {
                        p1a p1aVar = new p1a(n1aVar, e, intValue, n.a, a, intValue2, n2.a, a2);
                        if ((intValue2 - intValue) + 1 > 32) {
                            int i7 = intValue + 31;
                            if (i7 != intValue2) {
                                p1aVar.h = null;
                            }
                            p1aVar.f = i7;
                            p1aVar.g = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        int i8 = 0;
                        loop1: while (i8 < 8 && p1aVar.f >= intValue) {
                            int i9 = intValue;
                            int i10 = 0;
                            while (i9 <= p1aVar.f) {
                                TL_iv.RichText a3 = p1aVar.a(i9);
                                StringBuilder sb = new StringBuilder();
                                b(a3, sb, null);
                                String sb2 = sb.toString();
                                int codePointCount = sb2.codePointCount(0, sb2.length()) + i10;
                                if (codePointCount > f) {
                                    int i11 = f - i10;
                                    int i12 = p1aVar.d;
                                    if (i11 <= 0) {
                                        i3 = -1;
                                        z = z2;
                                    } else {
                                        int offsetByCodePoints = sb2.offsetByCodePoints(0, i11);
                                        z = z2;
                                        q1a b2 = p1aVar.b(i9);
                                        if (i9 == intValue && i12 > 0 && (b = p1aVar.e.b(0, i12)) != null) {
                                            offsetByCodePoints += g(b);
                                        }
                                        i3 = i(p1aVar.a, (TL_iv.RichText) p1aVar.b.get(i9), b2.d, offsetByCodePoints, false);
                                    }
                                    if (i11 > 0) {
                                        if (i9 != p1aVar.c) {
                                            i12 = 0;
                                        }
                                        if (i3 > i12 && (i9 != (i4 = p1aVar.f) || i3 < p1aVar.g)) {
                                            if (i9 != i4) {
                                                p1aVar.h = null;
                                            }
                                            p1aVar.f = i9;
                                            p1aVar.g = i3;
                                            i8++;
                                            z2 = z;
                                        }
                                    }
                                    int i13 = i9 - 1;
                                    if (i13 != p1aVar.f) {
                                        p1aVar.h = null;
                                    }
                                    p1aVar.f = i13;
                                    p1aVar.g = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                    i8++;
                                    z2 = z;
                                } else {
                                    i9++;
                                    i10 = codePointCount;
                                }
                            }
                        }
                        if (p1aVar.f >= intValue) {
                            ArrayList arrayList = new ArrayList();
                            for (int i14 = intValue; i14 <= p1aVar.f; i14++) {
                                TL_iv.RichText o = o(p1aVar.a(i14));
                                if (o != null && g(o) > 0) {
                                    arrayList.add(o);
                                }
                            }
                            if (!arrayList.isEmpty() && arrayList.size() <= 32) {
                                int i15 = 0;
                                for (int i16 = 0; i16 < intValue; i16++) {
                                    i15 += g((TL_iv.RichText) e.get(i16)) + 1;
                                }
                                TL_iv.RichText b3 = a.b(0, i6);
                                if (b3 != null) {
                                    i15 += g(b3);
                                }
                                return new r1a(arrayList, i15);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static CharSequence l(rod rodVar) {
        Layout a = rodVar == null ? null : rodVar.a();
        if (a == null) {
            return null;
        }
        return a.getText();
    }

    public static boolean m(TL_iv.RichText richText) {
        if (richText == null) {
            return false;
        }
        if (richText instanceof TL_iv.textButton) {
            return true;
        }
        if (!(richText instanceof TL_iv.textConcat)) {
            return m(richText.text);
        }
        ArrayList<TL_iv.RichText> arrayList = richText.texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_iv.RichText richText2 = arrayList.get(i);
            i++;
            if (m(richText2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static hs n(n1a n1aVar, int i, final boolean z, IdentityHashMap identityHashMap) {
        int i2;
        int i3;
        final Spanned spanned;
        h0a h0aVar;
        int spanStart;
        int min;
        ArrayList arrayList = n1aVar.n;
        ArrayList arrayList2 = n1aVar.o;
        int size = arrayList.size();
        boolean z2 = true;
        int i4 = 0;
        if (z) {
            i3 = 1;
            i2 = 0;
        } else {
            i2 = size - 1;
            i3 = -1;
        }
        while (true) {
            if (z) {
                if (i2 >= size) {
                    break;
                }
                int intValue = ((Integer) arrayList2.get(i2)).intValue();
                CharSequence l = l((rod) arrayList.get(i2));
                int length = (l != null ? 0 : l.length()) + intValue;
                if (z) {
                    if (intValue < i) {
                        break;
                    }
                    i2 += i3;
                } else {
                    if (length > i) {
                        break;
                    }
                    i2 += i3;
                }
            } else {
                if (i2 < 0) {
                    break;
                }
                int intValue2 = ((Integer) arrayList2.get(i2)).intValue();
                CharSequence l2 = l((rod) arrayList.get(i2));
                int length2 = (l2 != null ? 0 : l2.length()) + intValue2;
                if (z) {
                }
            }
        }
        loop1: while (true) {
            if (z) {
                if (i2 >= size) {
                    return null;
                }
            } else if (i2 < 0) {
                return null;
            }
            int intValue3 = ((Integer) arrayList2.get(i2)).intValue();
            CharSequence l3 = l((rod) arrayList.get(i2));
            if (l3 instanceof Spanned) {
                spanned = (Spanned) l3;
                int max = z2 ? Math.max(i4, Math.min(l3.length(), i - intValue3)) : z ? i4 : l3.length();
                h0a[] h0aVarArr = (h0a[]) spanned.getSpans(i4, l3.length(), h0a.class);
                if (h0aVarArr != null && h0aVarArr.length != 0) {
                    Arrays.sort(h0aVarArr, new Comparator() { // from class: o1a
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            h0a h0aVar2 = (h0a) obj;
                            h0a h0aVar3 = (h0a) obj2;
                            boolean z3 = z;
                            Spanned spanned2 = spanned;
                            return z3 ? spanned2.getSpanStart(h0aVar2) - spanned2.getSpanStart(h0aVar3) : spanned2.getSpanEnd(h0aVar3) - spanned2.getSpanEnd(h0aVar2);
                        }
                    });
                    int length3 = h0aVarArr.length;
                    for (int i5 = i4; i5 < length3; i5++) {
                        h0aVar = h0aVarArr[i5];
                        if (identityHashMap.containsKey(h0aVar.a)) {
                            spanStart = spanned.getSpanStart(h0aVar);
                            int spanEnd = spanned.getSpanEnd(h0aVar);
                            if (!z) {
                                if (spanStart < max) {
                                    min = Math.min(max, spanEnd);
                                    break loop1;
                                }
                            } else {
                                if (spanEnd > max) {
                                    min = Math.max(max, spanStart);
                                    break loop1;
                                }
                            }
                        }
                    }
                }
            }
            i2 += i3;
            z2 = false;
            i4 = 0;
        }
        int i6 = min - spanStart;
        hs hsVar = new hs();
        hsVar.c = h0aVar;
        hsVar.a = i6;
        hsVar.d = spanned;
        hsVar.b = spanStart;
        return hsVar;
    }

    public static TL_iv.RichText o(TL_iv.RichText richText) {
        TL_iv.RichText richText2;
        if (richText == null || !m(richText)) {
            return richText;
        }
        if (richText instanceof TL_iv.textButton) {
            TL_iv.textPlain textplain = new TL_iv.textPlain();
            textplain.text = n1a.w(richText.text);
            return textplain;
        }
        if (!(richText instanceof TL_iv.textConcat)) {
            try {
                richText2 = (TL_iv.RichText) TLObject.deepCopy(richText, new ku9((byte) 1));
            } catch (Exception e) {
                lk4.g(e, true);
                richText2 = null;
            }
            if (richText2 == null) {
                return null;
            }
            richText2.text = o(richText.text);
            return richText2;
        }
        TL_iv.textConcat textconcat = new TL_iv.textConcat();
        ArrayList<TL_iv.RichText> arrayList = richText.texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_iv.RichText richText3 = arrayList.get(i);
            i++;
            textconcat.texts.add(o(richText3));
        }
        return textconcat;
    }
}

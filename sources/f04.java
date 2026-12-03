// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class f04 extends lc9 {
    public final /* synthetic */ p04 c;

    public f04(p04 p04Var) {
        this.c = p04Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 1;
    }

    public final int E(int i) {
        p04 p04Var = this.c;
        b04 b04Var = p04Var.k1;
        int i2 = p04Var.y1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = b04Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (b04Var.c.length > 1) {
                size = Math.min(p04Var.t1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // sc9
    public final int b() {
        int i;
        ArrayList arrayList;
        p04 p04Var = this.c;
        b04 b04Var = p04Var.k1;
        ?? r1 = (ygc.h(p04Var.a).p() || (arrayList = b04Var.b) == null || arrayList.size() != 1 || !u87.V3((TLRPC.TL_messages_stickerSet) b04Var.b.get(0))) ? 0 : 1;
        p04Var.y1 = r1;
        int i2 = r1 + 1;
        if (b04Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = b04Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(b04Var.f.t1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, b04Var.c.length - 1) + i2 + i;
    }

    @Override // sc9
    public final int d(int i) {
        p04 p04Var = this.c;
        b04 b04Var = p04Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (p04Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = b04Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (b04Var.c.length > 1) {
                size = Math.min(p04Var.t1.J << 1, size);
            }
            int i5 = size + 1 + i4;
            if (i3 == i5) {
                return 4;
            }
            i4 = i5 + 1;
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0173 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a5  */
    /* JADX WARN: Type inference failed for: r6v12, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r7v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        y24 y24Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        p04 p04Var = this.c;
        n95 n95Var = p04Var.t1;
        b04 b04Var = p04Var.k1;
        int i2 = i - 1;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (p04Var.y1) {
                i2 = i - 2;
            }
            i04 i04Var = (i04) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = b04Var.c;
                if (i4 >= arrayListArr.length) {
                    y24Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (b04Var.c.length > 1) {
                    size = Math.min(n95Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    y24Var = (y24) b04Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            pm pmVar = i04Var.c;
            if (pmVar != null || y24Var == null) {
                if (y24Var == null) {
                    if (pmVar == null) {
                        return;
                    }
                } else if (pmVar.documentId == y24Var.b) {
                    return;
                }
            }
            if (y24Var == null) {
                i04Var.c = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = y24Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < y24Var.a.documents.size(); i6++) {
                    document = y24Var.a.documents.get(i6);
                    if (document != null && document.id == y24Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                i04Var.c = new pm(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                i04Var.c = new pm(y24Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                uub.X(textView2, wtb.Of, p04Var.H0);
                textView2.setText(pl.U2(qf6.M0(2131746721, null)));
                textView2.setPadding(pl.M(14.0f), 0, pl.M(30.0f), pl.M(14.0f));
                return;
            }
            return;
        }
        if (p04Var.y1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = b04Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (b04Var.c.length > 1) {
                size2 = Math.min(n95Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = b04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) b04Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!u87.n3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < b04Var.c.length) {
            l04 l04Var = (l04) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = l04Var.d;
            TextView textView4 = l04Var.c;
            p04 p04Var2 = l04Var.y;
            up8 up8Var = l04Var.e;
            oa6 oa6Var = l04Var.a;
            l04Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                oa6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = p04.L1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            p04.L1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            ve4.g(e, r7);
                            if (charSequence == null) {
                            }
                            oa6Var.setText(charSequence);
                            textView = l04Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (up8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            l04Var.a(z2, false);
                        }
                    }
                    Matcher matcher = pattern.matcher(tL_messages_stickerSet2.set.title);
                    while (true) {
                        ?? r6 = charSequence;
                        if (!matcher.find()) {
                            break;
                        }
                        if (charSequence == null) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messages_stickerSet2.set.title);
                            try {
                                oa6Var.setMovementMethod(new ll(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                ve4.g(e, r7);
                                if (charSequence == null) {
                                }
                                oa6Var.setText(charSequence);
                                textView = l04Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = p04.L1;
                                    if (!ygc.h(p04Var2.a).p()) {
                                    }
                                }
                                if (up8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                l04Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new k04(l04Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
                        b = 1;
                        charSequence = r6;
                    }
                } catch (Exception e3) {
                    e = e3;
                    r7 = 1;
                    charSequence = charSequence;
                }
                if (charSequence == null) {
                    charSequence = tL_messages_stickerSet2.set.title;
                }
                oa6Var.setText(charSequence);
            }
            textView = l04Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(qf6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(qf6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && up8Var != null) {
                Pattern pattern22 = p04.L1;
                if (!ygc.h(p04Var2.a).p()) {
                    up8Var.setVisibility(0);
                    if (textView4 != null) {
                        textView4.setVisibility(8);
                    }
                    if (textView3 != null) {
                        textView3.setVisibility(8);
                        return;
                    }
                    return;
                }
            }
            if (up8Var != null) {
                up8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = p04.L1;
                if (iw6.d0(p04Var2.a).D0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    l04Var.a(z2, false);
                }
            }
            z2 = false;
            l04Var.a(z2, false);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View o04Var;
        p04 p04Var = this.c;
        if (i == 0) {
            view = p04Var.j1;
        } else {
            if (i == 1) {
                i04 i04Var = new i04(p04Var.getContext());
                i04Var.a = new gr5[2];
                view = i04Var;
            } else {
                if (i == 2) {
                    o04Var = new l04(p04Var, p04Var.getContext(), p04Var.k1.c.length <= 1);
                } else if (i == 3) {
                    o04Var = new TextView(p04Var.getContext());
                } else if (i == 4) {
                    o04Var = new o04(p04Var.getContext());
                    int i2 = wtb.Cf;
                    Pattern pattern = p04.L1;
                    uub.h(i2, p04Var.H0, o04Var);
                    bd9 bd9Var = new bd9(-1, pl.g1());
                    ((ViewGroup.MarginLayoutParams) bd9Var).topMargin = pl.M(14.0f);
                    o04Var.setLayoutParams(bd9Var);
                } else {
                    view = null;
                }
                view = o04Var;
            }
        }
        return new wb9(view);
    }
}

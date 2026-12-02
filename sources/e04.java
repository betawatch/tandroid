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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class e04 extends lc9 {
    public final /* synthetic */ o04 c;

    public e04(o04 o04Var) {
        this.c = o04Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 1;
    }

    public final int E(int i) {
        o04 o04Var = this.c;
        a04 a04Var = o04Var.k1;
        int i2 = o04Var.y1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = a04Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (a04Var.c.length > 1) {
                size = Math.min(o04Var.t1.J << 1, size);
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
        o04 o04Var = this.c;
        a04 a04Var = o04Var.k1;
        ?? r1 = (ygc.h(o04Var.a).p() || (arrayList = a04Var.b) == null || arrayList.size() != 1 || !t87.U3((TLRPC.TL_messages_stickerSet) a04Var.b.get(0))) ? 0 : 1;
        o04Var.y1 = r1;
        int i2 = r1 + 1;
        if (a04Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = a04Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(a04Var.f.t1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, a04Var.c.length - 1) + i2 + i;
    }

    @Override // sc9
    public final int d(int i) {
        o04 o04Var = this.c;
        a04 a04Var = o04Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (o04Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = a04Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (a04Var.c.length > 1) {
                size = Math.min(o04Var.t1.J << 1, size);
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
        x24 x24Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        o04 o04Var = this.c;
        m95 m95Var = o04Var.t1;
        a04 a04Var = o04Var.k1;
        int i2 = i - 1;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (o04Var.y1) {
                i2 = i - 2;
            }
            h04 h04Var = (h04) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = a04Var.c;
                if (i4 >= arrayListArr.length) {
                    x24Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (a04Var.c.length > 1) {
                    size = Math.min(m95Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    x24Var = (x24) a04Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            om omVar = h04Var.c;
            if (omVar != null || x24Var == null) {
                if (x24Var == null) {
                    if (omVar == null) {
                        return;
                    }
                } else if (omVar.documentId == x24Var.b) {
                    return;
                }
            }
            if (x24Var == null) {
                h04Var.c = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = x24Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < x24Var.a.documents.size(); i6++) {
                    document = x24Var.a.documents.get(i6);
                    if (document != null && document.id == x24Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                h04Var.c = new om(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                h04Var.c = new om(x24Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                vub.X(textView2, xtb.Of, o04Var.H0);
                textView2.setText(ol.T2(pf6.M0(2131746721, null)));
                textView2.setPadding(ol.M(14.0f), 0, ol.M(30.0f), ol.M(14.0f));
                return;
            }
            return;
        }
        if (o04Var.y1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = a04Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (a04Var.c.length > 1) {
                size2 = Math.min(m95Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = a04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) a04Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!t87.m3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < a04Var.c.length) {
            k04 k04Var = (k04) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = k04Var.d;
            TextView textView4 = k04Var.c;
            o04 o04Var2 = k04Var.y;
            up8 up8Var = k04Var.e;
            na6 na6Var = k04Var.a;
            k04Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                na6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = o04.L1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            o04.L1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            ve4.g(e, r7);
                            if (charSequence == null) {
                            }
                            na6Var.setText(charSequence);
                            textView = k04Var.b;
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
                            k04Var.a(z2, false);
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
                                na6Var.setMovementMethod(new kl(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                ve4.g(e, r7);
                                if (charSequence == null) {
                                }
                                na6Var.setText(charSequence);
                                textView = k04Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = o04.L1;
                                    if (!ygc.h(o04Var2.a).p()) {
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
                                k04Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new j04(k04Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                na6Var.setText(charSequence);
            }
            textView = k04Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(pf6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(pf6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && up8Var != null) {
                Pattern pattern22 = o04.L1;
                if (!ygc.h(o04Var2.a).p()) {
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
                Pattern pattern3 = o04.L1;
                if (hw6.d0(o04Var2.a).D0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    k04Var.a(z2, false);
                }
            }
            z2 = false;
            k04Var.a(z2, false);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View n04Var;
        o04 o04Var = this.c;
        if (i == 0) {
            view = o04Var.j1;
        } else {
            if (i == 1) {
                h04 h04Var = new h04(o04Var.getContext());
                h04Var.a = new fr5[2];
                view = h04Var;
            } else {
                if (i == 2) {
                    n04Var = new k04(o04Var, o04Var.getContext(), o04Var.k1.c.length <= 1);
                } else if (i == 3) {
                    n04Var = new TextView(o04Var.getContext());
                } else if (i == 4) {
                    n04Var = new n04(o04Var.getContext());
                    int i2 = xtb.Cf;
                    Pattern pattern = o04.L1;
                    vub.h(i2, o04Var.H0, n04Var);
                    bd9 bd9Var = new bd9(-1, ol.f1());
                    ((ViewGroup.MarginLayoutParams) bd9Var).topMargin = ol.M(14.0f);
                    n04Var.setLayoutParams(bd9Var);
                } else {
                    view = null;
                }
                view = n04Var;
            }
        }
        return new wb9(view);
    }
}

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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c14 extends fg9 {
    public final /* synthetic */ m14 c;

    public c14(m14 m14Var) {
        this.c = m14Var;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 1;
    }

    public final int E(int i) {
        m14 m14Var = this.c;
        y04 y04Var = m14Var.k1;
        int i2 = m14Var.y1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = y04Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (y04Var.c.length > 1) {
                size = Math.min(m14Var.t1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // lg9
    public final int b() {
        int i;
        ArrayList arrayList;
        m14 m14Var = this.c;
        y04 y04Var = m14Var.k1;
        ?? r1 = (ilc.h(m14Var.a).p() || (arrayList = y04Var.b) == null || arrayList.size() != 1 || !db7.W3((TLRPC.TL_messages_stickerSet) y04Var.b.get(0))) ? 0 : 1;
        m14Var.y1 = r1;
        int i2 = r1 + 1;
        if (y04Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = y04Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(y04Var.f.t1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, y04Var.c.length - 1) + i2 + i;
    }

    @Override // lg9
    public final int d(int i) {
        m14 m14Var = this.c;
        y04 y04Var = m14Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (m14Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = y04Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (y04Var.c.length > 1) {
                size = Math.min(m14Var.t1.J << 1, size);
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
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        v34 v34Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        m14 m14Var = this.c;
        dc5 dc5Var = m14Var.t1;
        y04 y04Var = m14Var.k1;
        int i2 = i - 1;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (m14Var.y1) {
                i2 = i - 2;
            }
            f14 f14Var = (f14) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = y04Var.c;
                if (i4 >= arrayListArr.length) {
                    v34Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (y04Var.c.length > 1) {
                    size = Math.min(dc5Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    v34Var = (v34) y04Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            bn bnVar = f14Var.c;
            if (bnVar != null || v34Var == null) {
                if (v34Var == null) {
                    if (bnVar == null) {
                        return;
                    }
                } else if (bnVar.documentId == v34Var.b) {
                    return;
                }
            }
            if (v34Var == null) {
                f14Var.c = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = v34Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < v34Var.a.documents.size(); i6++) {
                    document = v34Var.a.documents.get(i6);
                    if (document != null && document.id == v34Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                f14Var.c = new bn(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                f14Var.c = new bn(v34Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                izb.X(textView2, gyb.If, m14Var.H0);
                textView2.setText(bm.V2(ki6.M0(2131746649, null)));
                textView2.setPadding(bm.M(14.0f), 0, bm.M(30.0f), bm.M(14.0f));
                return;
            }
            return;
        }
        if (m14Var.y1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = y04Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (y04Var.c.length > 1) {
                size2 = Math.min(dc5Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = y04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) y04Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!db7.o3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < y04Var.c.length) {
            i14 i14Var = (i14) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = i14Var.d;
            TextView textView4 = i14Var.c;
            m14 m14Var2 = i14Var.y;
            lt8 lt8Var = i14Var.e;
            id6 id6Var = i14Var.a;
            i14Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                id6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = m14.L1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            m14.L1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            cg4.g(e, r7);
                            if (charSequence == null) {
                            }
                            id6Var.setText(charSequence);
                            textView = i14Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (lt8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            i14Var.a(z2, false);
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
                                id6Var.setMovementMethod(new xl(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                cg4.g(e, r7);
                                if (charSequence == null) {
                                }
                                id6Var.setText(charSequence);
                                textView = i14Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = m14.L1;
                                    if (!ilc.h(m14Var2.a).p()) {
                                    }
                                }
                                if (lt8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                i14Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new h14(i14Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                id6Var.setText(charSequence);
            }
            textView = i14Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(ki6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(ki6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && lt8Var != null) {
                Pattern pattern22 = m14.L1;
                if (!ilc.h(m14Var2.a).p()) {
                    lt8Var.setVisibility(0);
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
            if (lt8Var != null) {
                lt8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = m14.L1;
                if (sy6.d0(m14Var2.a).D0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    i14Var.a(z2, false);
                }
            }
            z2 = false;
            i14Var.a(z2, false);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        View l14Var;
        m14 m14Var = this.c;
        if (i == 0) {
            view = m14Var.j1;
        } else {
            if (i == 1) {
                f14 f14Var = new f14(m14Var.getContext());
                f14Var.a = new xt5[2];
                view = f14Var;
            } else {
                if (i == 2) {
                    l14Var = new i14(m14Var, m14Var.getContext(), m14Var.k1.c.length <= 1);
                } else if (i == 3) {
                    l14Var = new TextView(m14Var.getContext());
                } else if (i == 4) {
                    l14Var = new l14(m14Var.getContext());
                    int i2 = gyb.wf;
                    Pattern pattern = m14.L1;
                    izb.h(i2, m14Var.H0, l14Var);
                    tg9 tg9Var = new tg9(-1, bm.h1());
                    ((ViewGroup.MarginLayoutParams) tg9Var).topMargin = bm.M(14.0f);
                    l14Var.setLayoutParams(tg9Var);
                } else {
                    view = null;
                }
                view = l14Var;
            }
        }
        return new qf9(view);
    }
}

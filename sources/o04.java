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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o04 extends gf9 {
    public final /* synthetic */ y04 c;

    public o04(y04 y04Var) {
        this.c = y04Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 1;
    }

    public final int E(int i) {
        y04 y04Var = this.c;
        k04 k04Var = y04Var.k1;
        int i2 = y04Var.y1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = k04Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (k04Var.c.length > 1) {
                size = Math.min(y04Var.t1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // mf9
    public final int b() {
        int i;
        ArrayList arrayList;
        y04 y04Var = this.c;
        k04 k04Var = y04Var.k1;
        ?? r1 = (njc.h(y04Var.a).p() || (arrayList = k04Var.b) == null || arrayList.size() != 1 || !pa7.V3((TLRPC.TL_messages_stickerSet) k04Var.b.get(0))) ? 0 : 1;
        y04Var.y1 = r1;
        int i2 = r1 + 1;
        if (k04Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = k04Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(k04Var.f.t1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, k04Var.c.length - 1) + i2 + i;
    }

    @Override // mf9
    public final int d(int i) {
        y04 y04Var = this.c;
        k04 k04Var = y04Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (y04Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = k04Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (k04Var.c.length > 1) {
                size = Math.min(y04Var.t1.J << 1, size);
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        g34 g34Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        y04 y04Var = this.c;
        gb5 gb5Var = y04Var.t1;
        k04 k04Var = y04Var.k1;
        int i2 = i - 1;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (y04Var.y1) {
                i2 = i - 2;
            }
            r04 r04Var = (r04) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = k04Var.c;
                if (i4 >= arrayListArr.length) {
                    g34Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (k04Var.c.length > 1) {
                    size = Math.min(gb5Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    g34Var = (g34) k04Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            bn bnVar = r04Var.c;
            if (bnVar != null || g34Var == null) {
                if (g34Var == null) {
                    if (bnVar == null) {
                        return;
                    }
                } else if (bnVar.documentId == g34Var.b) {
                    return;
                }
            }
            if (g34Var == null) {
                r04Var.c = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = g34Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < g34Var.a.documents.size(); i6++) {
                    document = g34Var.a.documents.get(i6);
                    if (document != null && document.id == g34Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                r04Var.c = new bn(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                r04Var.c = new bn(g34Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                lxb.X(textView2, nwb.Of, y04Var.H0);
                textView2.setText(bm.V2(kh6.M0(2131746673, null)));
                textView2.setPadding(bm.M(14.0f), 0, bm.M(30.0f), bm.M(14.0f));
                return;
            }
            return;
        }
        if (y04Var.y1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = k04Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (k04Var.c.length > 1) {
                size2 = Math.min(gb5Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = k04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) k04Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!pa7.n3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < k04Var.c.length) {
            u04 u04Var = (u04) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = u04Var.d;
            TextView textView4 = u04Var.c;
            y04 y04Var2 = u04Var.y;
            ps8 ps8Var = u04Var.e;
            ic6 ic6Var = u04Var.a;
            u04Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                ic6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = y04.L1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            y04.L1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            mf4.g(e, r7);
                            if (charSequence == null) {
                            }
                            ic6Var.setText(charSequence);
                            textView = u04Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (ps8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            u04Var.a(z2, false);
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
                                ic6Var.setMovementMethod(new xl(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                mf4.g(e, r7);
                                if (charSequence == null) {
                                }
                                ic6Var.setText(charSequence);
                                textView = u04Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = y04.L1;
                                    if (!njc.h(y04Var2.a).p()) {
                                    }
                                }
                                if (ps8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                u04Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new t04(u04Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                ic6Var.setText(charSequence);
            }
            textView = u04Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(kh6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(kh6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && ps8Var != null) {
                Pattern pattern22 = y04.L1;
                if (!njc.h(y04Var2.a).p()) {
                    ps8Var.setVisibility(0);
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
            if (ps8Var != null) {
                ps8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = y04.L1;
                if (dy6.d0(y04Var2.a).D0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    u04Var.a(z2, false);
                }
            }
            z2 = false;
            u04Var.a(z2, false);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        View x04Var;
        y04 y04Var = this.c;
        if (i == 0) {
            view = y04Var.j1;
        } else {
            if (i == 1) {
                r04 r04Var = new r04(y04Var.getContext());
                r04Var.a = new ys5[2];
                view = r04Var;
            } else {
                if (i == 2) {
                    x04Var = new u04(y04Var, y04Var.getContext(), y04Var.k1.c.length <= 1);
                } else if (i == 3) {
                    x04Var = new TextView(y04Var.getContext());
                } else if (i == 4) {
                    x04Var = new x04(y04Var.getContext());
                    int i2 = nwb.Cf;
                    Pattern pattern = y04.L1;
                    lxb.h(i2, y04Var.H0, x04Var);
                    uf9 uf9Var = new uf9(-1, bm.h1());
                    ((ViewGroup.MarginLayoutParams) uf9Var).topMargin = bm.M(14.0f);
                    x04Var.setLayoutParams(uf9Var);
                } else {
                    view = null;
                }
                view = x04Var;
            }
        }
        return new re9(view);
    }
}

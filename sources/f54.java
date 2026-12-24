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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f54 extends to9 {
    public final /* synthetic */ o54 c;

    public f54(o54 o54Var) {
        this.c = o54Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 1;
    }

    public final int E(int i) {
        o54 o54Var = this.c;
        b54 b54Var = o54Var.n1;
        int i2 = o54Var.B1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = b54Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (b54Var.c.length > 1) {
                size = Math.min(o54Var.w1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // zo9
    public final int b() {
        int i;
        ArrayList arrayList;
        o54 o54Var = this.c;
        b54 b54Var = o54Var.n1;
        ?? r1 = (hwc.h(o54Var.a).p() || (arrayList = b54Var.b) == null || arrayList.size() != 1 || !fi7.g4((TLRPC.TL_messages_stickerSet) b54Var.b.get(0))) ? 0 : 1;
        o54Var.B1 = r1;
        int i2 = r1 + 1;
        if (b54Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = b54Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(b54Var.f.w1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, b54Var.c.length - 1) + i2 + i;
    }

    @Override // zo9
    public final int d(int i) {
        o54 o54Var = this.c;
        b54 b54Var = o54Var.n1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (o54Var.B1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = b54Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (b54Var.c.length > 1) {
                size = Math.min(o54Var.w1.J << 1, size);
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        w74 w74Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        o54 o54Var = this.c;
        ai5 ai5Var = o54Var.w1;
        b54 b54Var = o54Var.n1;
        int i2 = i - 1;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (o54Var.B1) {
                i2 = i - 2;
            }
            h54 h54Var = (h54) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = b54Var.c;
                if (i4 >= arrayListArr.length) {
                    w74Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (b54Var.c.length > 1) {
                    size = Math.min(ai5Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    w74Var = (w74) b54Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            co coVar = h54Var.a;
            if (coVar != null || w74Var == null) {
                if (w74Var == null) {
                    if (coVar == null) {
                        return;
                    }
                } else if (coVar.documentId == w74Var.b) {
                    return;
                }
            }
            if (w74Var == null) {
                h54Var.a = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = w74Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < w74Var.a.documents.size(); i6++) {
                    document = w74Var.a.documents.get(i6);
                    if (document != null && document.id == w74Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                h54Var.a = new co(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                h54Var.a = new co(w74Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                n9c.X(textView2, l8c.If, o54Var.K0);
                textView2.setText(cn.W2(xo6.M0(2131746568, null)));
                textView2.setPadding(cn.M(14.0f), 0, cn.M(30.0f), cn.M(14.0f));
                return;
            }
            return;
        }
        if (o54Var.B1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = b54Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (b54Var.c.length > 1) {
                size2 = Math.min(ai5Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = b54Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) b54Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!fi7.y3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < b54Var.c.length) {
            k54 k54Var = (k54) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = k54Var.d;
            TextView textView4 = k54Var.c;
            o54 o54Var2 = k54Var.y;
            q19 q19Var = k54Var.e;
            vj6 vj6Var = k54Var.a;
            k54Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                vj6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = o54.O1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            o54.O1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            tk4.g(e, r7);
                            if (charSequence == null) {
                            }
                            vj6Var.setText(charSequence);
                            textView = k54Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (q19Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            k54Var.a(z2, false);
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
                                vj6Var.setMovementMethod(new ym(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                tk4.g(e, r7);
                                if (charSequence == null) {
                                }
                                vj6Var.setText(charSequence);
                                textView = k54Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = o54.O1;
                                    if (!hwc.h(o54Var2.a).p()) {
                                    }
                                }
                                if (q19Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                k54Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new j54(k54Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                vj6Var.setText(charSequence);
            }
            textView = k54Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(xo6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(xo6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && q19Var != null) {
                Pattern pattern22 = o54.O1;
                if (!hwc.h(o54Var2.a).p()) {
                    q19Var.setVisibility(0);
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
            if (q19Var != null) {
                q19Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = o54.O1;
                if (x57.e0(o54Var2.a).E0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    k54Var.a(z2, false);
                }
            }
            z2 = false;
            k54Var.a(z2, false);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        View n54Var;
        o54 o54Var = this.c;
        if (i == 0) {
            view = o54Var.m1;
        } else {
            if (i == 1) {
                n54Var = new h54(o54Var.getContext());
            } else if (i == 2) {
                view = new k54(o54Var, o54Var.getContext(), o54Var.n1.c.length <= 1);
            } else if (i == 3) {
                n54Var = new TextView(o54Var.getContext());
            } else if (i == 4) {
                n54Var = new n54(o54Var.getContext());
                int i2 = l8c.wf;
                Pattern pattern = o54.O1;
                n9c.h(i2, o54Var.K0, n54Var);
                hp9 hp9Var = new hp9(-1, cn.i1());
                ((ViewGroup.MarginLayoutParams) hp9Var).topMargin = cn.M(14.0f);
                n54Var.setLayoutParams(hp9Var);
            } else {
                view = null;
            }
            view = n54Var;
        }
        return new eo9(view);
    }
}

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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gz3 extends t99 {
    public final /* synthetic */ qz3 c;

    public gz3(qz3 qz3Var) {
        this.c = qz3Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 1;
    }

    public final int E(int i) {
        qz3 qz3Var = this.c;
        cz3 cz3Var = qz3Var.o1;
        int i2 = qz3Var.C1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = cz3Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (cz3Var.c.length > 1) {
                size = Math.min(qz3Var.x1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // aa9
    public final int b() {
        int i;
        ArrayList arrayList;
        qz3 qz3Var = this.c;
        cz3 cz3Var = qz3Var.o1;
        ?? r1 = (aec.h(qz3Var.a).p() || (arrayList = cz3Var.b) == null || arrayList.size() != 1 || !s67.U3((TLRPC.TL_messages_stickerSet) cz3Var.b.get(0))) ? 0 : 1;
        qz3Var.C1 = r1;
        int i2 = r1 + 1;
        if (cz3Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = cz3Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(cz3Var.f.x1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, cz3Var.c.length - 1) + i2 + i;
    }

    @Override // aa9
    public final int d(int i) {
        qz3 qz3Var = this.c;
        cz3 cz3Var = qz3Var.o1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (qz3Var.C1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = cz3Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (cz3Var.c.length > 1) {
                size = Math.min(qz3Var.x1.J << 1, size);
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
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        z14 z14Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        qz3 qz3Var = this.c;
        m75 m75Var = qz3Var.x1;
        cz3 cz3Var = qz3Var.o1;
        int i2 = i - 1;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (qz3Var.C1) {
                i2 = i - 2;
            }
            jz3 jz3Var = (jz3) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = cz3Var.c;
                if (i4 >= arrayListArr.length) {
                    z14Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (cz3Var.c.length > 1) {
                    size = Math.min(m75Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    z14Var = (z14) cz3Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            hn hnVar = jz3Var.c;
            if (hnVar != null || z14Var == null) {
                if (z14Var == null) {
                    if (hnVar == null) {
                        return;
                    }
                } else if (hnVar.documentId == z14Var.b) {
                    return;
                }
            }
            if (z14Var == null) {
                jz3Var.c = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = z14Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < z14Var.a.documents.size(); i6++) {
                    document = z14Var.a.documents.get(i6);
                    if (document != null && document.id == z14Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                jz3Var.c = new hn(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                jz3Var.c = new hn(z14Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                asb.X(textView2, brb.Of, qz3Var.J0);
                textView2.setText(hm.S2(nd6.M0(2131746702, null)));
                textView2.setPadding(hm.L(14.0f), 0, hm.L(30.0f), hm.L(14.0f));
                return;
            }
            return;
        }
        if (qz3Var.C1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = cz3Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (cz3Var.c.length > 1) {
                size2 = Math.min(m75Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = cz3Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) cz3Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!s67.m3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < cz3Var.c.length) {
            mz3 mz3Var = (mz3) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = mz3Var.d;
            TextView textView4 = mz3Var.c;
            qz3 qz3Var2 = mz3Var.y;
            an8 an8Var = mz3Var.e;
            n86 n86Var = mz3Var.a;
            mz3Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                n86Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = qz3.P1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            qz3.P1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            fd4.g(e, r7);
                            if (charSequence == null) {
                            }
                            n86Var.setText(charSequence);
                            textView = mz3Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (an8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            mz3Var.a(z2, false);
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
                                n86Var.setMovementMethod(new dm(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                fd4.g(e, r7);
                                if (charSequence == null) {
                                }
                                n86Var.setText(charSequence);
                                textView = mz3Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = qz3.P1;
                                    if (!aec.h(qz3Var2.a).p()) {
                                    }
                                }
                                if (an8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                mz3Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new lz3(mz3Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                n86Var.setText(charSequence);
            }
            textView = mz3Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(nd6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(nd6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && an8Var != null) {
                Pattern pattern22 = qz3.P1;
                if (!aec.h(qz3Var2.a).p()) {
                    an8Var.setVisibility(0);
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
            if (an8Var != null) {
                an8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = qz3.P1;
                if (iu6.d0(qz3Var2.a).D0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    mz3Var.a(z2, false);
                }
            }
            z2 = false;
            mz3Var.a(z2, false);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        View pz3Var;
        qz3 qz3Var = this.c;
        if (i == 0) {
            view = qz3Var.n1;
        } else {
            if (i == 1) {
                jz3 jz3Var = new jz3(qz3Var.getContext());
                jz3Var.a = new gp5[2];
                view = jz3Var;
            } else {
                if (i == 2) {
                    pz3Var = new mz3(qz3Var, qz3Var.getContext(), qz3Var.o1.c.length <= 1);
                } else if (i == 3) {
                    pz3Var = new TextView(qz3Var.getContext());
                } else if (i == 4) {
                    pz3Var = new pz3(qz3Var.getContext());
                    int i2 = brb.Cf;
                    Pattern pattern = qz3.P1;
                    asb.h(i2, qz3Var.J0, pz3Var);
                    ja9 ja9Var = new ja9(-1, hm.e1());
                    ((ViewGroup.MarginLayoutParams) ja9Var).topMargin = hm.L(14.0f);
                    pz3Var.setLayoutParams(ja9Var);
                } else {
                    view = null;
                }
                view = pz3Var;
            }
        }
        return new e99(view);
    }
}

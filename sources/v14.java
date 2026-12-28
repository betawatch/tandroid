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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class v14 extends jf9 {
    public final /* synthetic */ e24 c;

    public v14(e24 e24Var) {
        this.c = e24Var;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return kg9Var.f == 1;
    }

    public final int E(int i) {
        e24 e24Var = this.c;
        s14 s14Var = e24Var.n1;
        int i2 = e24Var.B1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = s14Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (s14Var.c.length > 1) {
                size = Math.min(e24Var.w1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // of9
    public final int b() {
        int i;
        ArrayList arrayList;
        e24 e24Var = this.c;
        s14 s14Var = e24Var.n1;
        ?? r1 = (b6f.h(e24Var.a).p() || (arrayList = s14Var.b) == null || arrayList.size() != 1 || !xa7.h4((TLRPC.TL_messages_stickerSet) s14Var.b.get(0))) ? 0 : 1;
        e24Var.B1 = r1;
        int i2 = r1 + 1;
        if (s14Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = s14Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(s14Var.f.w1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, s14Var.c.length - 1) + i2 + i;
    }

    @Override // of9
    public final int d(int i) {
        e24 e24Var = this.c;
        s14 s14Var = e24Var.n1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (e24Var.B1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = s14Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (s14Var.c.length > 1) {
                size = Math.min(e24Var.w1.J << 1, size);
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        b44 b44Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        e24 e24Var = this.c;
        nd5 nd5Var = e24Var.w1;
        s14 s14Var = e24Var.n1;
        int i2 = i - 1;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (e24Var.B1) {
                i2 = i - 2;
            }
            x14 x14Var = (x14) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = s14Var.c;
                if (i4 >= arrayListArr.length) {
                    b44Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (s14Var.c.length > 1) {
                    size = Math.min(nd5Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    b44Var = (b44) s14Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            nn nnVar = x14Var.a;
            if (nnVar != null || b44Var == null) {
                if (b44Var == null) {
                    if (nnVar == null) {
                        return;
                    }
                } else if (nnVar.documentId == b44Var.b) {
                    return;
                }
            }
            if (b44Var == null) {
                x14Var.a = null;
                return;
            }
            f8c f8cVar = new f8c();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = b44Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            f8cVar.id = stickerSet2.id;
            f8cVar.short_name = stickerSet2.short_name;
            f8cVar.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < b44Var.a.documents.size(); i6++) {
                    document = b44Var.a.documents.get(i6);
                    if (document != null && document.id == b44Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                x14Var.a = new nn(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                x14Var.a = new nn(b44Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                cke.X(textView2, aje.If, e24Var.K0);
                textView2.setText(nm.X2(ki6.M0(2131746571, null)));
                textView2.setPadding(nm.M(14.0f), 0, nm.M(30.0f), nm.M(14.0f));
                return;
            }
            return;
        }
        if (e24Var.B1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = s14Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (s14Var.c.length > 1) {
                size2 = Math.min(nd5Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = s14Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) s14Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!xa7.z3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < s14Var.c.length) {
            a24 a24Var = (a24) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = a24Var.d;
            TextView textView4 = a24Var.c;
            e24 e24Var2 = a24Var.y;
            ct8 ct8Var = a24Var.e;
            kd6 kd6Var = a24Var.a;
            a24Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                kd6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = e24.O1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            e24.O1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            tg4.g(e, r7);
                            if (charSequence == null) {
                            }
                            kd6Var.setText(charSequence);
                            textView = a24Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (ct8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            a24Var.a(z2, false);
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
                                kd6Var.setMovementMethod(new jm(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                tg4.g(e, r7);
                                if (charSequence == null) {
                                }
                                kd6Var.setText(charSequence);
                                textView = a24Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = e24.O1;
                                    if (!b6f.h(e24Var2.a).p()) {
                                    }
                                }
                                if (ct8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                a24Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new z14(a24Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                kd6Var.setText(charSequence);
            }
            textView = a24Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(ki6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(ki6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && ct8Var != null) {
                Pattern pattern22 = e24.O1;
                if (!b6f.h(e24Var2.a).p()) {
                    ct8Var.setVisibility(0);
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
            if (ct8Var != null) {
                ct8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = e24.O1;
                if (sy6.e0(e24Var2.a).E0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    a24Var.a(z2, false);
                }
            }
            z2 = false;
            a24Var.a(z2, false);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        View d24Var;
        e24 e24Var = this.c;
        if (i == 0) {
            view = e24Var.m1;
        } else {
            if (i == 1) {
                d24Var = new x14(e24Var.getContext());
            } else if (i == 2) {
                view = new a24(e24Var, e24Var.getContext(), e24Var.n1.c.length <= 1);
            } else if (i == 3) {
                d24Var = new TextView(e24Var.getContext());
            } else if (i == 4) {
                d24Var = new d24(e24Var.getContext());
                int i2 = aje.wf;
                Pattern pattern = e24.O1;
                cke.h(i2, e24Var.K0, d24Var);
                wf9 wf9Var = new wf9(-1, nm.i1());
                ((ViewGroup.MarginLayoutParams) wf9Var).topMargin = nm.M(14.0f);
                d24Var.setLayoutParams(wf9Var);
            } else {
                view = null;
            }
            view = d24Var;
        }
        return new ue9(view);
    }
}

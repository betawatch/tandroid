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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j04 extends be9 {
    public final /* synthetic */ t04 c;

    public j04(t04 t04Var) {
        this.c = t04Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 1;
    }

    public final int E(int i) {
        t04 t04Var = this.c;
        f04 f04Var = t04Var.k1;
        int i2 = t04Var.y1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = f04Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (f04Var.c.length > 1) {
                size = Math.min(t04Var.t1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // ie9
    public final int b() {
        int i;
        ArrayList arrayList;
        t04 t04Var = this.c;
        f04 f04Var = t04Var.k1;
        ?? r1 = (uic.h(t04Var.a).p() || (arrayList = f04Var.b) == null || arrayList.size() != 1 || !k97.V3((TLRPC.TL_messages_stickerSet) f04Var.b.get(0))) ? 0 : 1;
        t04Var.y1 = r1;
        int i2 = r1 + 1;
        if (f04Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = f04Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(f04Var.f.t1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, f04Var.c.length - 1) + i2 + i;
    }

    @Override // ie9
    public final int d(int i) {
        t04 t04Var = this.c;
        f04 f04Var = t04Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (t04Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = f04Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (f04Var.c.length > 1) {
                size = Math.min(t04Var.t1.J << 1, size);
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
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        c34 c34Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        t04 t04Var = this.c;
        ba5 ba5Var = t04Var.t1;
        f04 f04Var = t04Var.k1;
        int i2 = i - 1;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (t04Var.y1) {
                i2 = i - 2;
            }
            m04 m04Var = (m04) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = f04Var.c;
                if (i4 >= arrayListArr.length) {
                    c34Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (f04Var.c.length > 1) {
                    size = Math.min(ba5Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    c34Var = (c34) f04Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            um umVar = m04Var.c;
            if (umVar != null || c34Var == null) {
                if (c34Var == null) {
                    if (umVar == null) {
                        return;
                    }
                } else if (umVar.documentId == c34Var.b) {
                    return;
                }
            }
            if (c34Var == null) {
                m04Var.c = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = c34Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < c34Var.a.documents.size(); i6++) {
                    document = c34Var.a.documents.get(i6);
                    if (document != null && document.id == c34Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                m04Var.c = new um(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                m04Var.c = new um(c34Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                qwb.X(textView2, svb.Of, t04Var.H0);
                textView2.setText(ul.U2(fg6.M0(2131746682, null)));
                textView2.setPadding(ul.M(14.0f), 0, ul.M(30.0f), ul.M(14.0f));
                return;
            }
            return;
        }
        if (t04Var.y1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = f04Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (f04Var.c.length > 1) {
                size2 = Math.min(ba5Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = f04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) f04Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!k97.n3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < f04Var.c.length) {
            p04 p04Var = (p04) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = p04Var.d;
            TextView textView4 = p04Var.c;
            t04 t04Var2 = p04Var.y;
            kr8 kr8Var = p04Var.e;
            db6 db6Var = p04Var.a;
            p04Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                db6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = t04.L1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            t04.L1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            if4.g(e, r7);
                            if (charSequence == null) {
                            }
                            db6Var.setText(charSequence);
                            textView = p04Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (kr8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            p04Var.a(z2, false);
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
                                db6Var.setMovementMethod(new ql(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                if4.g(e, r7);
                                if (charSequence == null) {
                                }
                                db6Var.setText(charSequence);
                                textView = p04Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = t04.L1;
                                    if (!uic.h(t04Var2.a).p()) {
                                    }
                                }
                                if (kr8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                p04Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new o04(p04Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                db6Var.setText(charSequence);
            }
            textView = p04Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(fg6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(fg6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && kr8Var != null) {
                Pattern pattern22 = t04.L1;
                if (!uic.h(t04Var2.a).p()) {
                    kr8Var.setVisibility(0);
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
            if (kr8Var != null) {
                kr8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = t04.L1;
                if (yw6.d0(t04Var2.a).D0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    p04Var.a(z2, false);
                }
            }
            z2 = false;
            p04Var.a(z2, false);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        View s04Var;
        t04 t04Var = this.c;
        if (i == 0) {
            view = t04Var.j1;
        } else {
            if (i == 1) {
                m04 m04Var = new m04(t04Var.getContext());
                m04Var.a = new ur5[2];
                view = m04Var;
            } else {
                if (i == 2) {
                    s04Var = new p04(t04Var, t04Var.getContext(), t04Var.k1.c.length <= 1);
                } else if (i == 3) {
                    s04Var = new TextView(t04Var.getContext());
                } else if (i == 4) {
                    s04Var = new s04(t04Var.getContext());
                    int i2 = svb.Cf;
                    Pattern pattern = t04.L1;
                    qwb.h(i2, t04Var.H0, s04Var);
                    qe9 qe9Var = new qe9(-1, ul.g1());
                    ((ViewGroup.MarginLayoutParams) qe9Var).topMargin = ul.M(14.0f);
                    s04Var.setLayoutParams(qe9Var);
                } else {
                    view = null;
                }
                view = s04Var;
            }
        }
        return new md9(view);
    }
}

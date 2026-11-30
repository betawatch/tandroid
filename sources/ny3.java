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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ny3 extends qa9 {
    public final /* synthetic */ xy3 c;

    public ny3(xy3 xy3Var) {
        this.c = xy3Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 1;
    }

    public final int E(int i) {
        xy3 xy3Var = this.c;
        jy3 jy3Var = xy3Var.o1;
        int i2 = xy3Var.C1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = jy3Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (jy3Var.c.length > 1) {
                size = Math.min(xy3Var.x1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // xa9
    public final int b() {
        int i;
        ArrayList arrayList;
        xy3 xy3Var = this.c;
        jy3 jy3Var = xy3Var.o1;
        ?? r1 = (wec.h(xy3Var.a).p() || (arrayList = jy3Var.b) == null || arrayList.size() != 1 || !a77.U3((TLRPC.TL_messages_stickerSet) jy3Var.b.get(0))) ? 0 : 1;
        xy3Var.C1 = r1;
        int i2 = r1 + 1;
        if (jy3Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = jy3Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(jy3Var.f.x1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, jy3Var.c.length - 1) + i2 + i;
    }

    @Override // xa9
    public final int d(int i) {
        xy3 xy3Var = this.c;
        jy3 jy3Var = xy3Var.o1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (xy3Var.C1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = jy3Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (jy3Var.c.length > 1) {
                size = Math.min(xy3Var.x1.J << 1, size);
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
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        g14 g14Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        xy3 xy3Var = this.c;
        u75 u75Var = xy3Var.x1;
        jy3 jy3Var = xy3Var.o1;
        int i2 = i - 1;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (xy3Var.C1) {
                i2 = i - 2;
            }
            qy3 qy3Var = (qy3) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = jy3Var.c;
                if (i4 >= arrayListArr.length) {
                    g14Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (jy3Var.c.length > 1) {
                    size = Math.min(u75Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    g14Var = (g14) jy3Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            hm hmVar = qy3Var.c;
            if (hmVar != null || g14Var == null) {
                if (g14Var == null) {
                    if (hmVar == null) {
                        return;
                    }
                } else if (hmVar.documentId == g14Var.b) {
                    return;
                }
            }
            if (g14Var == null) {
                qy3Var.c = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = g14Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < g14Var.a.documents.size(); i6++) {
                    document = g14Var.a.documents.get(i6);
                    if (document != null && document.id == g14Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                qy3Var.c = new hm(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                qy3Var.c = new hm(g14Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                vsb.X(textView2, xrb.Of, xy3Var.J0);
                textView2.setText(hl.T2(xd6.M0(2131746726, null)));
                textView2.setPadding(hl.M(14.0f), 0, hl.M(30.0f), hl.M(14.0f));
                return;
            }
            return;
        }
        if (xy3Var.C1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = jy3Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (jy3Var.c.length > 1) {
                size2 = Math.min(u75Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = jy3Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) jy3Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!a77.m3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < jy3Var.c.length) {
            ty3 ty3Var = (ty3) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = ty3Var.d;
            TextView textView4 = ty3Var.c;
            xy3 xy3Var2 = ty3Var.y;
            zn8 zn8Var = ty3Var.e;
            v86 v86Var = ty3Var.a;
            ty3Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                v86Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = xy3.P1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            xy3.P1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            ed4.g(e, r7);
                            if (charSequence == null) {
                            }
                            v86Var.setText(charSequence);
                            textView = ty3Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (zn8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            ty3Var.a(z2, false);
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
                                v86Var.setMovementMethod(new dl(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                ed4.g(e, r7);
                                if (charSequence == null) {
                                }
                                v86Var.setText(charSequence);
                                textView = ty3Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = xy3.P1;
                                    if (!wec.h(xy3Var2.a).p()) {
                                    }
                                }
                                if (zn8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                ty3Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new sy3(ty3Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                v86Var.setText(charSequence);
            }
            textView = ty3Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(xd6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(xd6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && zn8Var != null) {
                Pattern pattern22 = xy3.P1;
                if (!wec.h(xy3Var2.a).p()) {
                    zn8Var.setVisibility(0);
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
            if (zn8Var != null) {
                zn8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = xy3.P1;
                if (qu6.d0(xy3Var2.a).D0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    ty3Var.a(z2, false);
                }
            }
            z2 = false;
            ty3Var.a(z2, false);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        View wy3Var;
        xy3 xy3Var = this.c;
        if (i == 0) {
            view = xy3Var.n1;
        } else {
            if (i == 1) {
                qy3 qy3Var = new qy3(xy3Var.getContext());
                qy3Var.a = new op5[2];
                view = qy3Var;
            } else {
                if (i == 2) {
                    wy3Var = new ty3(xy3Var, xy3Var.getContext(), xy3Var.o1.c.length <= 1);
                } else if (i == 3) {
                    wy3Var = new TextView(xy3Var.getContext());
                } else if (i == 4) {
                    wy3Var = new wy3(xy3Var.getContext());
                    int i2 = xrb.Cf;
                    Pattern pattern = xy3.P1;
                    vsb.h(i2, xy3Var.J0, wy3Var);
                    gb9 gb9Var = new gb9(-1, hl.f1());
                    ((ViewGroup.MarginLayoutParams) gb9Var).topMargin = hl.M(14.0f);
                    wy3Var.setLayoutParams(gb9Var);
                } else {
                    view = null;
                }
                view = wy3Var;
            }
        }
        return new ba9(view);
    }
}

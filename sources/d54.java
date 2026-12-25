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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d54 extends tn9 {
    public final /* synthetic */ m54 c;

    public d54(m54 m54Var) {
        this.c = m54Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 1;
    }

    public final int E(int i) {
        m54 m54Var = this.c;
        z44 z44Var = m54Var.n1;
        int i2 = m54Var.B1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = z44Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (z44Var.c.length > 1) {
                size = Math.min(m54Var.w1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // zn9
    public final int b() {
        int i;
        ArrayList arrayList;
        m54 m54Var = this.c;
        z44 z44Var = m54Var.n1;
        ?? r1 = (yuc.h(m54Var.a).p() || (arrayList = z44Var.b) == null || arrayList.size() != 1 || !qh7.g4((TLRPC.TL_messages_stickerSet) z44Var.b.get(0))) ? 0 : 1;
        m54Var.B1 = r1;
        int i2 = r1 + 1;
        if (z44Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = z44Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(z44Var.f.w1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, z44Var.c.length - 1) + i2 + i;
    }

    @Override // zn9
    public final int d(int i) {
        m54 m54Var = this.c;
        z44 z44Var = m54Var.n1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (m54Var.B1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = z44Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (z44Var.c.length > 1) {
                size = Math.min(m54Var.w1.J << 1, size);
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        u74 u74Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        m54 m54Var = this.c;
        wh5 wh5Var = m54Var.w1;
        z44 z44Var = m54Var.n1;
        int i2 = i - 1;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (m54Var.B1) {
                i2 = i - 2;
            }
            f54 f54Var = (f54) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = z44Var.c;
                if (i4 >= arrayListArr.length) {
                    u74Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (z44Var.c.length > 1) {
                    size = Math.min(wh5Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    u74Var = (u74) z44Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            co coVar = f54Var.a;
            if (coVar != null || u74Var == null) {
                if (u74Var == null) {
                    if (coVar == null) {
                        return;
                    }
                } else if (coVar.documentId == u74Var.b) {
                    return;
                }
            }
            if (u74Var == null) {
                f54Var.a = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u74Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < u74Var.a.documents.size(); i6++) {
                    document = u74Var.a.documents.get(i6);
                    if (document != null && document.id == u74Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                f54Var.a = new co(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                f54Var.a = new co(u74Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                f8c.X(textView2, d7c.If, m54Var.K0);
                textView2.setText(cn.W2(uo6.M0(2131746571, null)));
                textView2.setPadding(cn.M(14.0f), 0, cn.M(30.0f), cn.M(14.0f));
                return;
            }
            return;
        }
        if (m54Var.B1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = z44Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (z44Var.c.length > 1) {
                size2 = Math.min(wh5Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = z44Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) z44Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!qh7.y3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < z44Var.c.length) {
            i54 i54Var = (i54) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = i54Var.d;
            TextView textView4 = i54Var.c;
            m54 m54Var2 = i54Var.y;
            r09 r09Var = i54Var.e;
            tj6 tj6Var = i54Var.a;
            i54Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                tj6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = m54.O1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            m54.O1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            rk4.g(e, r7);
                            if (charSequence == null) {
                            }
                            tj6Var.setText(charSequence);
                            textView = i54Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (r09Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            i54Var.a(z2, false);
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
                                tj6Var.setMovementMethod(new ym(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                rk4.g(e, r7);
                                if (charSequence == null) {
                                }
                                tj6Var.setText(charSequence);
                                textView = i54Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = m54.O1;
                                    if (!yuc.h(m54Var2.a).p()) {
                                    }
                                }
                                if (r09Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                i54Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new h54(i54Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                tj6Var.setText(charSequence);
            }
            textView = i54Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(uo6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(uo6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && r09Var != null) {
                Pattern pattern22 = m54.O1;
                if (!yuc.h(m54Var2.a).p()) {
                    r09Var.setVisibility(0);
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
            if (r09Var != null) {
                r09Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = m54.O1;
                if (i57.e0(m54Var2.a).E0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    i54Var.a(z2, false);
                }
            }
            z2 = false;
            i54Var.a(z2, false);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View l54Var;
        m54 m54Var = this.c;
        if (i == 0) {
            view = m54Var.m1;
        } else {
            if (i == 1) {
                l54Var = new f54(m54Var.getContext());
            } else if (i == 2) {
                view = new i54(m54Var, m54Var.getContext(), m54Var.n1.c.length <= 1);
            } else if (i == 3) {
                l54Var = new TextView(m54Var.getContext());
            } else if (i == 4) {
                l54Var = new l54(m54Var.getContext());
                int i2 = d7c.wf;
                Pattern pattern = m54.O1;
                f8c.h(i2, m54Var.K0, l54Var);
                ho9 ho9Var = new ho9(-1, cn.i1());
                ((ViewGroup.MarginLayoutParams) ho9Var).topMargin = cn.M(14.0f);
                l54Var.setLayoutParams(ho9Var);
            } else {
                view = null;
            }
            view = l54Var;
        }
        return new en9(view);
    }
}

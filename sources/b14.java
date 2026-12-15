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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b14 extends cg9 {
    public final /* synthetic */ l14 c;

    public b14(l14 l14Var) {
        this.c = l14Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 1;
    }

    public final int E(int i) {
        l14 l14Var = this.c;
        x04 x04Var = l14Var.k1;
        int i2 = l14Var.y1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = x04Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (x04Var.c.length > 1) {
                size = Math.min(l14Var.t1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // ig9
    public final int b() {
        int i;
        ArrayList arrayList;
        l14 l14Var = this.c;
        x04 x04Var = l14Var.k1;
        ?? r1 = (dlc.h(l14Var.a).p() || (arrayList = x04Var.b) == null || arrayList.size() != 1 || !ab7.W3((TLRPC.TL_messages_stickerSet) x04Var.b.get(0))) ? 0 : 1;
        l14Var.y1 = r1;
        int i2 = r1 + 1;
        if (x04Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = x04Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(x04Var.f.t1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, x04Var.c.length - 1) + i2 + i;
    }

    @Override // ig9
    public final int d(int i) {
        l14 l14Var = this.c;
        x04 x04Var = l14Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (l14Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = x04Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (x04Var.c.length > 1) {
                size = Math.min(l14Var.t1.J << 1, size);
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
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        u34 u34Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        l14 l14Var = this.c;
        ac5 ac5Var = l14Var.t1;
        x04 x04Var = l14Var.k1;
        int i2 = i - 1;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (l14Var.y1) {
                i2 = i - 2;
            }
            e14 e14Var = (e14) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = x04Var.c;
                if (i4 >= arrayListArr.length) {
                    u34Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (x04Var.c.length > 1) {
                    size = Math.min(ac5Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    u34Var = (u34) x04Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            bn bnVar = e14Var.c;
            if (bnVar != null || u34Var == null) {
                if (u34Var == null) {
                    if (bnVar == null) {
                        return;
                    }
                } else if (bnVar.documentId == u34Var.b) {
                    return;
                }
            }
            if (u34Var == null) {
                e14Var.c = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u34Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < u34Var.a.documents.size(); i6++) {
                    document = u34Var.a.documents.get(i6);
                    if (document != null && document.id == u34Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                e14Var.c = new bn(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                e14Var.c = new bn(u34Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                ezb.X(textView2, cyb.If, l14Var.H0);
                textView2.setText(bm.V2(hi6.M0(2131746649, null)));
                textView2.setPadding(bm.M(14.0f), 0, bm.M(30.0f), bm.M(14.0f));
                return;
            }
            return;
        }
        if (l14Var.y1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = x04Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (x04Var.c.length > 1) {
                size2 = Math.min(ac5Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = x04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) x04Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!ab7.o3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < x04Var.c.length) {
            h14 h14Var = (h14) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = h14Var.d;
            TextView textView4 = h14Var.c;
            l14 l14Var2 = h14Var.y;
            it8 it8Var = h14Var.e;
            fd6 fd6Var = h14Var.a;
            h14Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                fd6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = l14.L1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            l14.L1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            bg4.g(e, r7);
                            if (charSequence == null) {
                            }
                            fd6Var.setText(charSequence);
                            textView = h14Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (it8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            h14Var.a(z2, false);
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
                                fd6Var.setMovementMethod(new xl(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                bg4.g(e, r7);
                                if (charSequence == null) {
                                }
                                fd6Var.setText(charSequence);
                                textView = h14Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = l14.L1;
                                    if (!dlc.h(l14Var2.a).p()) {
                                    }
                                }
                                if (it8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                h14Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new g14(h14Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                fd6Var.setText(charSequence);
            }
            textView = h14Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(hi6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(hi6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && it8Var != null) {
                Pattern pattern22 = l14.L1;
                if (!dlc.h(l14Var2.a).p()) {
                    it8Var.setVisibility(0);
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
            if (it8Var != null) {
                it8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = l14.L1;
                if (py6.d0(l14Var2.a).D0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    h14Var.a(z2, false);
                }
            }
            z2 = false;
            h14Var.a(z2, false);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        View k14Var;
        l14 l14Var = this.c;
        if (i == 0) {
            view = l14Var.j1;
        } else {
            if (i == 1) {
                e14 e14Var = new e14(l14Var.getContext());
                e14Var.a = new ut5[2];
                view = e14Var;
            } else {
                if (i == 2) {
                    k14Var = new h14(l14Var, l14Var.getContext(), l14Var.k1.c.length <= 1);
                } else if (i == 3) {
                    k14Var = new TextView(l14Var.getContext());
                } else if (i == 4) {
                    k14Var = new k14(l14Var.getContext());
                    int i2 = cyb.wf;
                    Pattern pattern = l14.L1;
                    ezb.h(i2, l14Var.H0, k14Var);
                    qg9 qg9Var = new qg9(-1, bm.h1());
                    ((ViewGroup.MarginLayoutParams) qg9Var).topMargin = bm.M(14.0f);
                    k14Var.setLayoutParams(qg9Var);
                } else {
                    view = null;
                }
                view = k14Var;
            }
        }
        return new nf9(view);
    }
}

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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ky3 extends k99 {
    public final /* synthetic */ uy3 c;

    public ky3(uy3 uy3Var) {
        this.c = uy3Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 1;
    }

    public final int E(int i) {
        uy3 uy3Var = this.c;
        gy3 gy3Var = uy3Var.o1;
        int i2 = uy3Var.C1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = gy3Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (gy3Var.c.length > 1) {
                size = Math.min(uy3Var.x1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // r99
    public final int b() {
        int i;
        ArrayList arrayList;
        uy3 uy3Var = this.c;
        gy3 gy3Var = uy3Var.o1;
        ?? r1 = (pdc.h(uy3Var.a).p() || (arrayList = gy3Var.b) == null || arrayList.size() != 1 || !y57.U3((TLRPC.TL_messages_stickerSet) gy3Var.b.get(0))) ? 0 : 1;
        uy3Var.C1 = r1;
        int i2 = r1 + 1;
        if (gy3Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = gy3Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(gy3Var.f.x1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, gy3Var.c.length - 1) + i2 + i;
    }

    @Override // r99
    public final int d(int i) {
        uy3 uy3Var = this.c;
        gy3 gy3Var = uy3Var.o1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (uy3Var.C1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = gy3Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (gy3Var.c.length > 1) {
                size = Math.min(uy3Var.x1.J << 1, size);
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
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        d14 d14Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        uy3 uy3Var = this.c;
        r65 r65Var = uy3Var.x1;
        gy3 gy3Var = uy3Var.o1;
        int i2 = i - 1;
        int i3 = na9Var.f;
        View view = na9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (uy3Var.C1) {
                i2 = i - 2;
            }
            ny3 ny3Var = (ny3) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = gy3Var.c;
                if (i4 >= arrayListArr.length) {
                    d14Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (gy3Var.c.length > 1) {
                    size = Math.min(r65Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    d14Var = (d14) gy3Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            gm gmVar = ny3Var.c;
            if (gmVar != null || d14Var == null) {
                if (d14Var == null) {
                    if (gmVar == null) {
                        return;
                    }
                } else if (gmVar.documentId == d14Var.b) {
                    return;
                }
            }
            if (d14Var == null) {
                ny3Var.c = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = d14Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < d14Var.a.documents.size(); i6++) {
                    document = d14Var.a.documents.get(i6);
                    if (document != null && document.id == d14Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                ny3Var.c = new gm(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                ny3Var.c = new gm(d14Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                nrb.X(textView2, pqb.Of, uy3Var.J0);
                textView2.setText(gl.T2(sc6.M0(2131746726, null)));
                textView2.setPadding(gl.M(14.0f), 0, gl.M(30.0f), gl.M(14.0f));
                return;
            }
            return;
        }
        if (uy3Var.C1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = gy3Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (gy3Var.c.length > 1) {
                size2 = Math.min(r65Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = gy3Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) gy3Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!y57.m3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < gy3Var.c.length) {
            qy3 qy3Var = (qy3) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = qy3Var.d;
            TextView textView4 = qy3Var.c;
            uy3 uy3Var2 = qy3Var.y;
            rm8 rm8Var = qy3Var.e;
            s76 s76Var = qy3Var.a;
            qy3Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                s76Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = uy3.P1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            uy3.P1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            yc4.g(e, r7);
                            if (charSequence == null) {
                            }
                            s76Var.setText(charSequence);
                            textView = qy3Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (rm8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            qy3Var.a(z2, false);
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
                                s76Var.setMovementMethod(new cl(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                yc4.g(e, r7);
                                if (charSequence == null) {
                                }
                                s76Var.setText(charSequence);
                                textView = qy3Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = uy3.P1;
                                    if (!pdc.h(uy3Var2.a).p()) {
                                    }
                                }
                                if (rm8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                qy3Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new py3(qy3Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                s76Var.setText(charSequence);
            }
            textView = qy3Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(sc6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(sc6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && rm8Var != null) {
                Pattern pattern22 = uy3.P1;
                if (!pdc.h(uy3Var2.a).p()) {
                    rm8Var.setVisibility(0);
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
            if (rm8Var != null) {
                rm8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = uy3.P1;
                if (ot6.d0(uy3Var2.a).D0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    qy3Var.a(z2, false);
                }
            }
            z2 = false;
            qy3Var.a(z2, false);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        View ty3Var;
        uy3 uy3Var = this.c;
        if (i == 0) {
            view = uy3Var.n1;
        } else {
            if (i == 1) {
                ny3 ny3Var = new ny3(uy3Var.getContext());
                ny3Var.a = new ko5[2];
                view = ny3Var;
            } else {
                if (i == 2) {
                    ty3Var = new qy3(uy3Var, uy3Var.getContext(), uy3Var.o1.c.length <= 1);
                } else if (i == 3) {
                    ty3Var = new TextView(uy3Var.getContext());
                } else if (i == 4) {
                    ty3Var = new ty3(uy3Var.getContext());
                    int i2 = pqb.Cf;
                    Pattern pattern = uy3.P1;
                    nrb.h(i2, uy3Var.J0, ty3Var);
                    z99 z99Var = new z99(-1, gl.f1());
                    ((ViewGroup.MarginLayoutParams) z99Var).topMargin = gl.M(14.0f);
                    ty3Var.setLayoutParams(z99Var);
                } else {
                    view = null;
                }
                view = ty3Var;
            }
        }
        return new v89(view);
    }
}

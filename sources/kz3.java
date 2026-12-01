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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kz3 extends sb9 {
    public final /* synthetic */ uz3 c;

    public kz3(uz3 uz3Var) {
        this.c = uz3Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 1;
    }

    public final int E(int i) {
        uz3 uz3Var = this.c;
        gz3 gz3Var = uz3Var.k1;
        int i2 = uz3Var.y1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = gz3Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (gz3Var.c.length > 1) {
                size = Math.min(uz3Var.t1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // bc9
    public final int b() {
        int i;
        ArrayList arrayList;
        uz3 uz3Var = this.c;
        gz3 gz3Var = uz3Var.k1;
        ?? r1 = (bgc.h(uz3Var.a).p() || (arrayList = gz3Var.b) == null || arrayList.size() != 1 || !a87.U3((TLRPC.TL_messages_stickerSet) gz3Var.b.get(0))) ? 0 : 1;
        uz3Var.y1 = r1;
        int i2 = r1 + 1;
        if (gz3Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = gz3Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(gz3Var.f.t1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, gz3Var.c.length - 1) + i2 + i;
    }

    @Override // bc9
    public final int d(int i) {
        uz3 uz3Var = this.c;
        gz3 gz3Var = uz3Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (uz3Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = gz3Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (gz3Var.c.length > 1) {
                size = Math.min(uz3Var.t1.J << 1, size);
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        d24 d24Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        uz3 uz3Var = this.c;
        s85 s85Var = uz3Var.t1;
        gz3 gz3Var = uz3Var.k1;
        int i2 = i - 1;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (uz3Var.y1) {
                i2 = i - 2;
            }
            nz3 nz3Var = (nz3) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = gz3Var.c;
                if (i4 >= arrayListArr.length) {
                    d24Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (gz3Var.c.length > 1) {
                    size = Math.min(s85Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    d24Var = (d24) gz3Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            gm gmVar = nz3Var.c;
            if (gmVar != null || d24Var == null) {
                if (d24Var == null) {
                    if (gmVar == null) {
                        return;
                    }
                } else if (gmVar.documentId == d24Var.b) {
                    return;
                }
            }
            if (d24Var == null) {
                nz3Var.c = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = d24Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < d24Var.a.documents.size(); i6++) {
                    document = d24Var.a.documents.get(i6);
                    if (document != null && document.id == d24Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                nz3Var.c = new gm(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                nz3Var.c = new gm(d24Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                aub.X(textView2, ctb.Of, uz3Var.H0);
                textView2.setText(gl.T2(ve6.M0(2131746726, null)));
                textView2.setPadding(gl.M(14.0f), 0, gl.M(30.0f), gl.M(14.0f));
                return;
            }
            return;
        }
        if (uz3Var.y1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = gz3Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (gz3Var.c.length > 1) {
                size2 = Math.min(s85Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = gz3Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) gz3Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!a87.m3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < gz3Var.c.length) {
            qz3 qz3Var = (qz3) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = qz3Var.d;
            TextView textView4 = qz3Var.c;
            uz3 uz3Var2 = qz3Var.y;
            ep8 ep8Var = qz3Var.e;
            t96 t96Var = qz3Var.a;
            qz3Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                t96Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = uz3.L1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            uz3.L1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            ae4.g(e, r7);
                            if (charSequence == null) {
                            }
                            t96Var.setText(charSequence);
                            textView = qz3Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (ep8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            qz3Var.a(z2, false);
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
                                t96Var.setMovementMethod(new cl(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                ae4.g(e, r7);
                                if (charSequence == null) {
                                }
                                t96Var.setText(charSequence);
                                textView = qz3Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = uz3.L1;
                                    if (!bgc.h(uz3Var2.a).p()) {
                                    }
                                }
                                if (ep8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                qz3Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new pz3(qz3Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                t96Var.setText(charSequence);
            }
            textView = qz3Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(ve6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(ve6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && ep8Var != null) {
                Pattern pattern22 = uz3.L1;
                if (!bgc.h(uz3Var2.a).p()) {
                    ep8Var.setVisibility(0);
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
            if (ep8Var != null) {
                ep8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = uz3.L1;
                if (ov6.d0(uz3Var2.a).D0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    qz3Var.a(z2, false);
                }
            }
            z2 = false;
            qz3Var.a(z2, false);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        View tz3Var;
        uz3 uz3Var = this.c;
        if (i == 0) {
            view = uz3Var.j1;
        } else {
            if (i == 1) {
                nz3 nz3Var = new nz3(uz3Var.getContext());
                nz3Var.a = new lq5[2];
                view = nz3Var;
            } else {
                if (i == 2) {
                    tz3Var = new qz3(uz3Var, uz3Var.getContext(), uz3Var.k1.c.length <= 1);
                } else if (i == 3) {
                    tz3Var = new TextView(uz3Var.getContext());
                } else if (i == 4) {
                    tz3Var = new tz3(uz3Var.getContext());
                    int i2 = ctb.Cf;
                    Pattern pattern = uz3.L1;
                    aub.h(i2, uz3Var.H0, tz3Var);
                    kc9 kc9Var = new kc9(-1, gl.f1());
                    ((ViewGroup.MarginLayoutParams) kc9Var).topMargin = gl.M(14.0f);
                    tz3Var.setLayoutParams(kc9Var);
                } else {
                    view = null;
                }
                view = tz3Var;
            }
        }
        return new db9(view);
    }
}

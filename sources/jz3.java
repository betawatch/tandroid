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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class jz3 extends tb9 {
    public final /* synthetic */ tz3 c;

    public jz3(tz3 tz3Var) {
        this.c = tz3Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 1;
    }

    public final int E(int i) {
        tz3 tz3Var = this.c;
        fz3 fz3Var = tz3Var.k1;
        int i2 = tz3Var.y1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = fz3Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (fz3Var.c.length > 1) {
                size = Math.min(tz3Var.t1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // cc9
    public final int b() {
        int i;
        ArrayList arrayList;
        tz3 tz3Var = this.c;
        fz3 fz3Var = tz3Var.k1;
        ?? r1 = (dgc.h(tz3Var.a).p() || (arrayList = fz3Var.b) == null || arrayList.size() != 1 || !z77.U3((TLRPC.TL_messages_stickerSet) fz3Var.b.get(0))) ? 0 : 1;
        tz3Var.y1 = r1;
        int i2 = r1 + 1;
        if (fz3Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = fz3Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(fz3Var.f.t1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, fz3Var.c.length - 1) + i2 + i;
    }

    @Override // cc9
    public final int d(int i) {
        tz3 tz3Var = this.c;
        fz3 fz3Var = tz3Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (tz3Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = fz3Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (fz3Var.c.length > 1) {
                size = Math.min(tz3Var.t1.J << 1, size);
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
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        c24 c24Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        tz3 tz3Var = this.c;
        r85 r85Var = tz3Var.t1;
        fz3 fz3Var = tz3Var.k1;
        int i2 = i - 1;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (tz3Var.y1) {
                i2 = i - 2;
            }
            mz3 mz3Var = (mz3) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = fz3Var.c;
                if (i4 >= arrayListArr.length) {
                    c24Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (fz3Var.c.length > 1) {
                    size = Math.min(r85Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    c24Var = (c24) fz3Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            gm gmVar = mz3Var.c;
            if (gmVar != null || c24Var == null) {
                if (c24Var == null) {
                    if (gmVar == null) {
                        return;
                    }
                } else if (gmVar.documentId == c24Var.b) {
                    return;
                }
            }
            if (c24Var == null) {
                mz3Var.c = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = c24Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < c24Var.a.documents.size(); i6++) {
                    document = c24Var.a.documents.get(i6);
                    if (document != null && document.id == c24Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                mz3Var.c = new gm(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                mz3Var.c = new gm(c24Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                cub.X(textView2, etb.Of, tz3Var.H0);
                textView2.setText(gl.T2(ue6.M0(2131746724, null)));
                textView2.setPadding(gl.M(14.0f), 0, gl.M(30.0f), gl.M(14.0f));
                return;
            }
            return;
        }
        if (tz3Var.y1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = fz3Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (fz3Var.c.length > 1) {
                size2 = Math.min(r85Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = fz3Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) fz3Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!z77.m3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < fz3Var.c.length) {
            pz3 pz3Var = (pz3) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = pz3Var.d;
            TextView textView4 = pz3Var.c;
            tz3 tz3Var2 = pz3Var.y;
            fp8 fp8Var = pz3Var.e;
            t96 t96Var = pz3Var.a;
            pz3Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                t96Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = tz3.L1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            tz3.L1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            zd4.g(e, r7);
                            if (charSequence == null) {
                            }
                            t96Var.setText(charSequence);
                            textView = pz3Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (fp8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            pz3Var.a(z2, false);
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
                                zd4.g(e, r7);
                                if (charSequence == null) {
                                }
                                t96Var.setText(charSequence);
                                textView = pz3Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = tz3.L1;
                                    if (!dgc.h(tz3Var2.a).p()) {
                                    }
                                }
                                if (fp8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                pz3Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new oz3(pz3Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
            textView = pz3Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(ue6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(ue6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && fp8Var != null) {
                Pattern pattern22 = tz3.L1;
                if (!dgc.h(tz3Var2.a).p()) {
                    fp8Var.setVisibility(0);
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
            if (fp8Var != null) {
                fp8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = tz3.L1;
                if (nv6.d0(tz3Var2.a).D0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    pz3Var.a(z2, false);
                }
            }
            z2 = false;
            pz3Var.a(z2, false);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        View sz3Var;
        tz3 tz3Var = this.c;
        if (i == 0) {
            view = tz3Var.j1;
        } else {
            if (i == 1) {
                mz3 mz3Var = new mz3(tz3Var.getContext());
                mz3Var.a = new kq5[2];
                view = mz3Var;
            } else {
                if (i == 2) {
                    sz3Var = new pz3(tz3Var, tz3Var.getContext(), tz3Var.k1.c.length <= 1);
                } else if (i == 3) {
                    sz3Var = new TextView(tz3Var.getContext());
                } else if (i == 4) {
                    sz3Var = new sz3(tz3Var.getContext());
                    int i2 = etb.Cf;
                    Pattern pattern = tz3.L1;
                    cub.h(i2, tz3Var.H0, sz3Var);
                    lc9 lc9Var = new lc9(-1, gl.f1());
                    ((ViewGroup.MarginLayoutParams) lc9Var).topMargin = gl.M(14.0f);
                    sz3Var.setLayoutParams(lc9Var);
                } else {
                    view = null;
                }
                view = sz3Var;
            }
        }
        return new eb9(view);
    }
}

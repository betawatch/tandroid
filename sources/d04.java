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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d04 extends qb9 {
    public final /* synthetic */ l04 c;

    public d04(l04 l04Var) {
        this.c = l04Var;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return rc9Var.f == 1;
    }

    public final int E(int i) {
        l04 l04Var = this.c;
        c04 c04Var = l04Var.n1;
        int i2 = l04Var.B1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = c04Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (c04Var.c.length > 1) {
                size = Math.min(l04Var.w1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // vb9
    public final int b() {
        int i;
        ArrayList arrayList;
        l04 l04Var = this.c;
        c04 c04Var = l04Var.n1;
        ?? r1 = (zhf.h(l04Var.a).p() || (arrayList = c04Var.b) == null || arrayList.size() != 1 || !z77.i4((dpd) c04Var.b.get(0))) ? 0 : 1;
        l04Var.B1 = r1;
        int i2 = r1 + 1;
        if (c04Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = c04Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(c04Var.f.w1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, c04Var.c.length - 1) + i2 + i;
    }

    @Override // vb9
    public final int d(int i) {
        l04 l04Var = this.c;
        c04 c04Var = l04Var.n1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (l04Var.B1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = c04Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (c04Var.c.length > 1) {
                size = Math.min(l04Var.w1.J << 1, size);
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
    /* JADX WARN: Removed duplicated region for block: B:67:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0174 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a6  */
    /* JADX WARN: Type inference failed for: r6v12, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v22 */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        h24 h24Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        rzc rzcVar;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        l04 l04Var = this.c;
        va5 va5Var = l04Var.w1;
        c04 c04Var = l04Var.n1;
        int i2 = i - 1;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (l04Var.B1) {
                i2 = i - 2;
            }
            f04 f04Var = (f04) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = c04Var.c;
                if (i5 >= arrayListArr.length) {
                    h24Var = null;
                    break;
                }
                int size = arrayListArr[i5].size();
                if (c04Var.c.length > 1) {
                    size = Math.min(va5Var.J << 1, size);
                }
                if (i2 > i4 && i2 <= i4 + size) {
                    h24Var = (h24) c04Var.c[i5].get((i2 - i4) - 1);
                    break;
                } else {
                    i4 += size + 2;
                    i5++;
                }
            }
            pn pnVar = f04Var.a;
            if (pnVar != null || h24Var == null) {
                if (h24Var == null) {
                    if (pnVar == null) {
                        return;
                    }
                } else if (pnVar.documentId == h24Var.b) {
                    return;
                }
            }
            if (h24Var == null) {
                f04Var.a = null;
                return;
            }
            a7c a7cVar = new a7c();
            dpd dpdVar = h24Var.a;
            rzc rzcVar2 = dpdVar.set;
            a7cVar.id = rzcVar2.id;
            a7cVar.short_name = rzcVar2.short_name;
            a7cVar.access_hash = rzcVar2.access_hash;
            if (dpdVar.documents != null) {
                for (int i6 = 0; i6 < h24Var.a.documents.size(); i6++) {
                    document = h24Var.a.documents.get(i6);
                    if (document != null && document.id == h24Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                f04Var.a = new pn(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                f04Var.a = new pn(h24Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                bwe.X(textView2, ave.If, l04Var.K0);
                textView2.setText(pm.X2(rf6.M0(2131746538, null)));
                textView2.setPadding(pm.M(14.0f), 0, pm.M(30.0f), pm.M(14.0f));
                return;
            }
            return;
        }
        if (l04Var.B1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = c04Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (c04Var.c.length > 1) {
                size2 = Math.min(va5Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = c04Var.b;
        dpd dpdVar2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (dpd) c04Var.b.get(i7);
        if (dpdVar2 != null && dpdVar2.documents != null) {
            for (int i9 = 0; i9 < dpdVar2.documents.size(); i9++) {
                if (!z77.A3(dpdVar2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < c04Var.c.length) {
            h04 h04Var = (h04) view;
            int size3 = (dpdVar2 == null || (arrayList = dpdVar2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = h04Var.d;
            TextView textView4 = h04Var.c;
            l04 l04Var2 = h04Var.y;
            xp8 xp8Var = h04Var.e;
            aa6 aa6Var = h04Var.a;
            h04Var.r = dpdVar2;
            if (dpdVar2 == null || dpdVar2.set == null) {
                aa6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = l04.O1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            l04.O1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            qe4.g(e, r7);
                            if (charSequence == null) {
                            }
                            aa6Var.setText(charSequence);
                            textView = h04Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (xp8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (dpdVar2 != null) {
                            }
                            z2 = false;
                            h04Var.a(z2, false);
                        }
                    }
                    Matcher matcher = pattern.matcher(dpdVar2.set.title);
                    while (true) {
                        ?? r6 = charSequence;
                        if (!matcher.find()) {
                            break;
                        }
                        if (charSequence == null) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dpdVar2.set.title);
                            try {
                                aa6Var.setMovementMethod(new lm(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                qe4.g(e, r7);
                                if (charSequence == null) {
                                }
                                aa6Var.setText(charSequence);
                                textView = h04Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = l04.O1;
                                    if (!zhf.h(l04Var2.a).p()) {
                                    }
                                }
                                if (xp8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (dpdVar2 != null) {
                                }
                                z2 = false;
                                h04Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (dpdVar2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new lj((Object) h04Var, dpdVar2.set.title.subSequence(start + 1, end).toString(), (byte) 2), start, end, 0);
                        b = 1;
                        charSequence = r6;
                    }
                } catch (Exception e3) {
                    e = e3;
                    r7 = 1;
                    charSequence = charSequence;
                }
                if (charSequence == null) {
                    charSequence = dpdVar2.set.title;
                }
                aa6Var.setText(charSequence);
            }
            textView = h04Var.b;
            if (textView != null) {
                if (dpdVar2 == null || (rzcVar = dpdVar2.set) == null || rzcVar.emojis) {
                    textView.setText(rf6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(rf6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && xp8Var != null) {
                Pattern pattern22 = l04.O1;
                if (!zhf.h(l04Var2.a).p()) {
                    xp8Var.setVisibility(0);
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
            if (xp8Var != null) {
                xp8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (dpdVar2 != null) {
                Pattern pattern3 = l04.O1;
                if (cw6.e0(l04Var2.a).E0(dpdVar2.set.id, true)) {
                    z2 = true;
                    h04Var.a(z2, false);
                }
            }
            z2 = false;
            h04Var.a(z2, false);
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        View k04Var;
        l04 l04Var = this.c;
        if (i == 0) {
            view = l04Var.m1;
        } else {
            if (i == 1) {
                k04Var = new f04(l04Var.getContext());
            } else if (i == 2) {
                view = new h04(l04Var, l04Var.getContext(), l04Var.n1.c.length <= 1);
            } else if (i == 3) {
                k04Var = new TextView(l04Var.getContext());
            } else if (i == 4) {
                k04Var = new k04(l04Var.getContext());
                int i2 = ave.wf;
                Pattern pattern = l04.O1;
                bwe.h(i2, l04Var.K0, k04Var);
                dc9 dc9Var = new dc9(-1, pm.i1());
                ((ViewGroup.MarginLayoutParams) dc9Var).topMargin = pm.M(14.0f);
                k04Var.setLayoutParams(dc9Var);
            } else {
                view = null;
            }
            view = k04Var;
        }
        return new bb9(view);
    }
}

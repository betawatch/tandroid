// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d39 implements LeadingMarginSpan {
    public final float[] H;
    private final Path I;
    public final Paint J;
    public final float[] K;
    private final Path L;
    public int M;
    public uc4 N;
    public SpannableString O;
    public final boolean a;
    public boolean b = true;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final c39 s;
    public hm w;
    public final Drawable x;
    public final Paint y;

    public d39(boolean z, boolean z2, c39 c39Var) {
        Paint paint = new Paint(1);
        this.y = paint;
        this.H = new float[8];
        this.I = new Path();
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new float[8];
        this.L = new Path();
        this.M = -1;
        this.a = z;
        this.s = c39Var;
        this.e = z2;
        this.x = b50.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.M);
        paint.setColor(im2.p(this.M, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        c39[] c39VarArr = (c39[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), c39.class);
        int i = 0;
        while (true) {
            if (i >= c39VarArr.length) {
                break;
            }
            c39 c39Var = c39VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(c39Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(c39Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (c39Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(c39Var);
            spannableStringBuilder.removeSpan(c39Var.a);
            i++;
        }
        Iterator it = treeSet.iterator();
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            int intValue2 = ((Integer) hashMap.get(num)).intValue();
            if (i2 != intValue) {
                int i4 = intValue - 1;
                int i5 = (i4 < 0 || i4 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(i4) != '\n') ? intValue : intValue - 1;
                if (i3 > 0) {
                    e(spannableStringBuilder, i2, i5, z);
                }
                i2 = intValue + 1;
                if (i2 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(intValue) != '\n') {
                    i2 = intValue;
                }
            }
            if ((intValue2 & 2) != 0) {
                i3--;
            }
            if ((intValue2 & 1) != 0 || (intValue2 & 16) != 0) {
                i3++;
                z = (intValue2 & 16) != 0;
            }
        }
        if (i2 >= spannableStringBuilder.length() || i3 <= 0) {
            return;
        }
        e(spannableStringBuilder, i2, spannableStringBuilder.length(), z);
    }

    public static void d(Spannable spannable, int i, int i2, boolean z) {
        d39[] d39VarArr = (d39[]) spannable.getSpans(i, i2, d39.class);
        if (d39VarArr == null || d39VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            c39 c39Var = new c39();
            d39 d39Var = new d39(false, z, c39Var);
            c39Var.a = d39Var;
            d39Var.c = j;
            d39Var.d = j2;
            spannable.setSpan(c39Var, j, j2, 33);
            spannable.setSpan(d39Var, j, j2, 33);
        }
    }

    public static int e(Editable editable, int i, int i2, boolean z) {
        if (editable == null) {
            return -1;
        }
        int j = Utilities.j(i, editable.length(), 0);
        int j2 = Utilities.j(i2, editable.length(), 0);
        if (j > 0 && editable.charAt(j - 1) != '\n') {
            editable.insert(j, "\n");
            j++;
            j2++;
        }
        int i3 = j2 + 1;
        if (j2 >= editable.length() || editable.charAt(j2) != '\n') {
            editable.insert(j2, "\n");
        }
        c39 c39Var = new c39();
        d39 d39Var = new d39(true, z, c39Var);
        c39Var.a = d39Var;
        d39Var.c = j;
        d39Var.d = j2;
        editable.setSpan(d39Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(c39Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(su3 su3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        d39[] d39VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        su3 su3Var2 = su3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                d39[] d39VarArr2 = (d39[]) spannable.getSpans(0, spannable.length(), d39.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < d39VarArr2.length) {
                    d39 d39Var = d39VarArr2[i3];
                    boolean z5 = d39Var.n;
                    z29 z29Var = new z29(su3Var2, layout, spannable, d39Var);
                    if (d39Var.a) {
                        int i4 = d39Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (d39Var.d != text.length() && text.charAt(d39Var.d) != '\n') {
                                int i5 = d39Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(d39VarArr2[i3]);
                                spannable.removeSpan(d39VarArr2[i3].s);
                                spannable.setSpan(d39VarArr2[i3], d39Var.c, i5, 33);
                                spannable.setSpan(d39VarArr2[i3].s, d39Var.c, i5, 33);
                                z29Var = new z29(su3Var2, layout, spannable, d39VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            d39 d39Var2 = z29Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = d39Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (z29Var.b()) {
                                    int i7 = d39Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - pm.M(12.0f) > z29Var.d - (d39Var2.N != null ? (pm.M(23.66f) + r12.a) + (pm.M(3.333f) << 1) : pm.M(23.66f) + (pm.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = d39Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    d39VarArr = d39VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == d39Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = d39Var2.d;
                                                    if (d39Var2.O == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        d39Var2.O = spannableString;
                                                        charSequence = text;
                                                        d39VarArr = d39VarArr2;
                                                        spannableString.setSpan(new b39(), 0, d39Var2.O.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        d39VarArr = d39VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) d39Var2.O);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = d39Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                d39Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(d39VarArr[i3]);
                                                spannable.removeSpan(d39VarArr[i3].s);
                                                spannable.setSpan(d39VarArr[i3], d39Var2.c, d39Var2.d, 33);
                                                spannable.setSpan(d39VarArr[i3].s, d39Var2.c, d39Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                d39VarArr = d39VarArr2;
                                            }
                                        }
                                        z3 = z4;
                                        if (z7 != z3) {
                                        }
                                    }
                                }
                                z = true;
                                z3 = z4;
                                if (z7 != z3) {
                                }
                            } else {
                                charSequence = text;
                                d39VarArr = d39VarArr2;
                                z = true;
                            }
                            hm hmVar = d39Var2.w;
                            if (hmVar != null) {
                                spannable.removeSpan(hmVar);
                            }
                            if (d39Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(d39Var2.c) + 3, layout.getLineCount()))) < (i = d39Var2.d)) {
                                hm hmVar2 = d39Var2.w;
                                if (hmVar2 == null) {
                                    hmVar2 = new hm(d39Var2);
                                    d39Var2.w = hmVar2;
                                }
                                spannable.setSpan(hmVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(d39VarArr2[i3]);
                            spannable.removeSpan(d39VarArr2[i3].s);
                            hm hmVar3 = d39VarArr2[i3].w;
                            if (hmVar3 != null) {
                                spannable.removeSpan(hmVar3);
                            }
                            charSequence = text;
                            d39VarArr = d39VarArr2;
                            z2 = z4;
                            i3++;
                            su3Var2 = su3Var;
                            z4 = z2;
                            text = charSequence;
                            d39VarArr2 = d39VarArr;
                        }
                    } else {
                        charSequence = text;
                        d39VarArr = d39VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (d39VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(z29Var);
                    i3++;
                    su3Var2 = su3Var;
                    z4 = z2;
                    text = charSequence;
                    d39VarArr2 = d39VarArr;
                }
                return arrayList2;
            }
            if (arrayList != null) {
                arrayList.clear();
            }
        } else if (arrayList != null) {
            arrayList.clear();
            return arrayList;
        }
        return arrayList;
    }

    public static ArrayList g(Layout layout, ArrayList arrayList) {
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spanned)) {
                Spanned spanned = (Spanned) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                for (d39 d39Var : (d39[]) spanned.getSpans(0, spanned.length(), d39.class)) {
                    boolean z = d39Var.n;
                    z29 z29Var = new z29(null, layout, spanned, d39Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(z29Var);
                }
                return arrayList;
            }
            if (arrayList != null) {
                arrayList.clear();
            }
        } else if (arrayList != null) {
            arrayList.clear();
            return arrayList;
        }
        return arrayList;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return pm.M(this.b ? 8.0f : 10.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}

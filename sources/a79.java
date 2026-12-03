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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a79 implements LeadingMarginSpan {
    public final float[] E;
    private final Path F;
    public final Paint G;
    public final float[] H;
    private final Path I;
    public int J;
    public re4 K;
    public SpannableString L;
    public final boolean a;
    public boolean b = true;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final z69 s;
    public gl w;
    public final Drawable x;
    public final Paint y;

    public a79(boolean z, boolean z2, z69 z69Var) {
        Paint paint = new Paint(1);
        this.y = paint;
        this.E = new float[8];
        this.F = new Path();
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new float[8];
        this.I = new Path();
        this.J = -1;
        this.a = z;
        this.s = z69Var;
        this.e = z2;
        this.x = z00.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.J);
        paint.setColor(lo2.o(this.J, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        z69[] z69VarArr = (z69[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), z69.class);
        int i = 0;
        while (true) {
            if (i >= z69VarArr.length) {
                break;
            }
            z69 z69Var = z69VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(z69Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(z69Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (z69Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(z69Var);
            spannableStringBuilder.removeSpan(z69Var.a);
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
        a79[] a79VarArr = (a79[]) spannable.getSpans(i, i2, a79.class);
        if (a79VarArr == null || a79VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            z69 z69Var = new z69();
            a79 a79Var = new a79(false, z, z69Var);
            z69Var.a = a79Var;
            a79Var.c = j;
            a79Var.d = j2;
            spannable.setSpan(z69Var, j, j2, 33);
            spannable.setSpan(a79Var, j, j2, 33);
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
        z69 z69Var = new z69();
        a79 a79Var = new a79(true, z, z69Var);
        z69Var.a = a79Var;
        a79Var.c = j;
        a79Var.d = j2;
        editable.setSpan(a79Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(z69Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(dw3 dw3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        a79[] a79VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        dw3 dw3Var2 = dw3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                a79[] a79VarArr2 = (a79[]) spannable.getSpans(0, spannable.length(), a79.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < a79VarArr2.length) {
                    a79 a79Var = a79VarArr2[i3];
                    boolean z5 = a79Var.n;
                    w69 w69Var = new w69(dw3Var2, layout, spannable, a79Var);
                    if (a79Var.a) {
                        int i4 = a79Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (a79Var.d != text.length() && text.charAt(a79Var.d) != '\n') {
                                int i5 = a79Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(a79VarArr2[i3]);
                                spannable.removeSpan(a79VarArr2[i3].s);
                                spannable.setSpan(a79VarArr2[i3], a79Var.c, i5, 33);
                                spannable.setSpan(a79VarArr2[i3].s, a79Var.c, i5, 33);
                                w69Var = new w69(dw3Var2, layout, spannable, a79VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            a79 a79Var2 = w69Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = a79Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (w69Var.b()) {
                                    int i7 = a79Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - ol.M(12.0f) > w69Var.d - (a79Var2.K != null ? (ol.M(23.66f) + r12.a) + (ol.M(3.333f) << 1) : ol.M(23.66f) + (ol.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = a79Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    a79VarArr = a79VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == a79Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = a79Var2.d;
                                                    if (a79Var2.L == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        a79Var2.L = spannableString;
                                                        charSequence = text;
                                                        a79VarArr = a79VarArr2;
                                                        spannableString.setSpan(new y69(), 0, a79Var2.L.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        a79VarArr = a79VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) a79Var2.L);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = a79Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                a79Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(a79VarArr[i3]);
                                                spannable.removeSpan(a79VarArr[i3].s);
                                                spannable.setSpan(a79VarArr[i3], a79Var2.c, a79Var2.d, 33);
                                                spannable.setSpan(a79VarArr[i3].s, a79Var2.c, a79Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                a79VarArr = a79VarArr2;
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
                                a79VarArr = a79VarArr2;
                                z = true;
                            }
                            gl glVar = a79Var2.w;
                            if (glVar != null) {
                                spannable.removeSpan(glVar);
                            }
                            if (a79Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(a79Var2.c) + 3, layout.getLineCount()))) < (i = a79Var2.d)) {
                                gl glVar2 = a79Var2.w;
                                if (glVar2 == null) {
                                    glVar2 = new gl(a79Var2);
                                    a79Var2.w = glVar2;
                                }
                                spannable.setSpan(glVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(a79VarArr2[i3]);
                            spannable.removeSpan(a79VarArr2[i3].s);
                            gl glVar3 = a79VarArr2[i3].w;
                            if (glVar3 != null) {
                                spannable.removeSpan(glVar3);
                            }
                            charSequence = text;
                            a79VarArr = a79VarArr2;
                            z2 = z4;
                            i3++;
                            dw3Var2 = dw3Var;
                            z4 = z2;
                            text = charSequence;
                            a79VarArr2 = a79VarArr;
                        }
                    } else {
                        charSequence = text;
                        a79VarArr = a79VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (a79VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(w69Var);
                    i3++;
                    dw3Var2 = dw3Var;
                    z4 = z2;
                    text = charSequence;
                    a79VarArr2 = a79VarArr;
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
                for (a79 a79Var : (a79[]) spanned.getSpans(0, spanned.length(), a79.class)) {
                    boolean z = a79Var.n;
                    w69 w69Var = new w69(null, layout, spanned, a79Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(w69Var);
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
        return ol.M(this.b ? 8.0f : 10.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}

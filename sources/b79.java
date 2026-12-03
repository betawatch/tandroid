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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class b79 implements LeadingMarginSpan {
    public final float[] E;
    private final Path F;
    public final Paint G;
    public final float[] H;
    private final Path I;
    public int J;
    public se4 K;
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
    public final a79 s;
    public hl w;
    public final Drawable x;
    public final Paint y;

    public b79(boolean z, boolean z2, a79 a79Var) {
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
        this.s = a79Var;
        this.e = z2;
        this.x = a10.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.J);
        paint.setColor(mo2.o(this.J, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        a79[] a79VarArr = (a79[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a79.class);
        int i = 0;
        while (true) {
            if (i >= a79VarArr.length) {
                break;
            }
            a79 a79Var = a79VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(a79Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(a79Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (a79Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(a79Var);
            spannableStringBuilder.removeSpan(a79Var.a);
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
        b79[] b79VarArr = (b79[]) spannable.getSpans(i, i2, b79.class);
        if (b79VarArr == null || b79VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            a79 a79Var = new a79();
            b79 b79Var = new b79(false, z, a79Var);
            a79Var.a = b79Var;
            b79Var.c = j;
            b79Var.d = j2;
            spannable.setSpan(a79Var, j, j2, 33);
            spannable.setSpan(b79Var, j, j2, 33);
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
        a79 a79Var = new a79();
        b79 b79Var = new b79(true, z, a79Var);
        a79Var.a = b79Var;
        b79Var.c = j;
        b79Var.d = j2;
        editable.setSpan(b79Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(a79Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(ew3 ew3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        b79[] b79VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        ew3 ew3Var2 = ew3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                b79[] b79VarArr2 = (b79[]) spannable.getSpans(0, spannable.length(), b79.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < b79VarArr2.length) {
                    b79 b79Var = b79VarArr2[i3];
                    boolean z5 = b79Var.n;
                    x69 x69Var = new x69(ew3Var2, layout, spannable, b79Var);
                    if (b79Var.a) {
                        int i4 = b79Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (b79Var.d != text.length() && text.charAt(b79Var.d) != '\n') {
                                int i5 = b79Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(b79VarArr2[i3]);
                                spannable.removeSpan(b79VarArr2[i3].s);
                                spannable.setSpan(b79VarArr2[i3], b79Var.c, i5, 33);
                                spannable.setSpan(b79VarArr2[i3].s, b79Var.c, i5, 33);
                                x69Var = new x69(ew3Var2, layout, spannable, b79VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            b79 b79Var2 = x69Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = b79Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (x69Var.b()) {
                                    int i7 = b79Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - pl.M(12.0f) > x69Var.d - (b79Var2.K != null ? (pl.M(23.66f) + r12.a) + (pl.M(3.333f) << 1) : pl.M(23.66f) + (pl.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = b79Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    b79VarArr = b79VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == b79Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = b79Var2.d;
                                                    if (b79Var2.L == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        b79Var2.L = spannableString;
                                                        charSequence = text;
                                                        b79VarArr = b79VarArr2;
                                                        spannableString.setSpan(new z69(), 0, b79Var2.L.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        b79VarArr = b79VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) b79Var2.L);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = b79Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                b79Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(b79VarArr[i3]);
                                                spannable.removeSpan(b79VarArr[i3].s);
                                                spannable.setSpan(b79VarArr[i3], b79Var2.c, b79Var2.d, 33);
                                                spannable.setSpan(b79VarArr[i3].s, b79Var2.c, b79Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                b79VarArr = b79VarArr2;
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
                                b79VarArr = b79VarArr2;
                                z = true;
                            }
                            hl hlVar = b79Var2.w;
                            if (hlVar != null) {
                                spannable.removeSpan(hlVar);
                            }
                            if (b79Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(b79Var2.c) + 3, layout.getLineCount()))) < (i = b79Var2.d)) {
                                hl hlVar2 = b79Var2.w;
                                if (hlVar2 == null) {
                                    hlVar2 = new hl(b79Var2);
                                    b79Var2.w = hlVar2;
                                }
                                spannable.setSpan(hlVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(b79VarArr2[i3]);
                            spannable.removeSpan(b79VarArr2[i3].s);
                            hl hlVar3 = b79VarArr2[i3].w;
                            if (hlVar3 != null) {
                                spannable.removeSpan(hlVar3);
                            }
                            charSequence = text;
                            b79VarArr = b79VarArr2;
                            z2 = z4;
                            i3++;
                            ew3Var2 = ew3Var;
                            z4 = z2;
                            text = charSequence;
                            b79VarArr2 = b79VarArr;
                        }
                    } else {
                        charSequence = text;
                        b79VarArr = b79VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (b79VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(x69Var);
                    i3++;
                    ew3Var2 = ew3Var;
                    z4 = z2;
                    text = charSequence;
                    b79VarArr2 = b79VarArr;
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
                for (b79 b79Var : (b79[]) spanned.getSpans(0, spanned.length(), b79.class)) {
                    boolean z = b79Var.n;
                    x69 x69Var = new x69(null, layout, spanned, b79Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(x69Var);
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
        return pl.M(this.b ? 8.0f : 10.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}

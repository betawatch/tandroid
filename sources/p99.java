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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p99 implements LeadingMarginSpan {
    public final float[] E;
    private final Path F;
    public final Paint G;
    public final float[] H;
    private final Path I;
    public int J;
    public if4 K;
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
    public final o99 s;
    public sl w;
    public final Drawable x;
    public final Paint y;

    public p99(boolean z, boolean z2, o99 o99Var) {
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
        this.s = o99Var;
        this.e = z2;
        this.x = j10.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.J);
        paint.setColor(vo2.o(this.J, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        o99[] o99VarArr = (o99[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), o99.class);
        int i = 0;
        while (true) {
            if (i >= o99VarArr.length) {
                break;
            }
            o99 o99Var = o99VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(o99Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(o99Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (o99Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(o99Var);
            spannableStringBuilder.removeSpan(o99Var.a);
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
        p99[] p99VarArr = (p99[]) spannable.getSpans(i, i2, p99.class);
        if (p99VarArr == null || p99VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            o99 o99Var = new o99();
            p99 p99Var = new p99(false, z, o99Var);
            o99Var.a = p99Var;
            p99Var.c = j;
            p99Var.d = j2;
            spannable.setSpan(o99Var, j, j2, 33);
            spannable.setSpan(p99Var, j, j2, 33);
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
        o99 o99Var = new o99();
        p99 p99Var = new p99(true, z, o99Var);
        o99Var.a = p99Var;
        p99Var.c = j;
        p99Var.d = j2;
        editable.setSpan(p99Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(o99Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(mw3 mw3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        p99[] p99VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        mw3 mw3Var2 = mw3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                p99[] p99VarArr2 = (p99[]) spannable.getSpans(0, spannable.length(), p99.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < p99VarArr2.length) {
                    p99 p99Var = p99VarArr2[i3];
                    boolean z5 = p99Var.n;
                    l99 l99Var = new l99(mw3Var2, layout, spannable, p99Var);
                    if (p99Var.a) {
                        int i4 = p99Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (p99Var.d != text.length() && text.charAt(p99Var.d) != '\n') {
                                int i5 = p99Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(p99VarArr2[i3]);
                                spannable.removeSpan(p99VarArr2[i3].s);
                                spannable.setSpan(p99VarArr2[i3], p99Var.c, i5, 33);
                                spannable.setSpan(p99VarArr2[i3].s, p99Var.c, i5, 33);
                                l99Var = new l99(mw3Var2, layout, spannable, p99VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            p99 p99Var2 = l99Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = p99Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (l99Var.b()) {
                                    int i7 = p99Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - am.M(12.0f) > l99Var.d - (p99Var2.K != null ? (am.M(23.66f) + r12.a) + (am.M(3.333f) << 1) : am.M(23.66f) + (am.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = p99Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    p99VarArr = p99VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == p99Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = p99Var2.d;
                                                    if (p99Var2.L == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        p99Var2.L = spannableString;
                                                        charSequence = text;
                                                        p99VarArr = p99VarArr2;
                                                        spannableString.setSpan(new n99(), 0, p99Var2.L.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        p99VarArr = p99VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) p99Var2.L);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = p99Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                p99Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(p99VarArr[i3]);
                                                spannable.removeSpan(p99VarArr[i3].s);
                                                spannable.setSpan(p99VarArr[i3], p99Var2.c, p99Var2.d, 33);
                                                spannable.setSpan(p99VarArr[i3].s, p99Var2.c, p99Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                p99VarArr = p99VarArr2;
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
                                p99VarArr = p99VarArr2;
                                z = true;
                            }
                            sl slVar = p99Var2.w;
                            if (slVar != null) {
                                spannable.removeSpan(slVar);
                            }
                            if (p99Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(p99Var2.c) + 3, layout.getLineCount()))) < (i = p99Var2.d)) {
                                sl slVar2 = p99Var2.w;
                                if (slVar2 == null) {
                                    slVar2 = new sl(p99Var2);
                                    p99Var2.w = slVar2;
                                }
                                spannable.setSpan(slVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(p99VarArr2[i3]);
                            spannable.removeSpan(p99VarArr2[i3].s);
                            sl slVar3 = p99VarArr2[i3].w;
                            if (slVar3 != null) {
                                spannable.removeSpan(slVar3);
                            }
                            charSequence = text;
                            p99VarArr = p99VarArr2;
                            z2 = z4;
                            i3++;
                            mw3Var2 = mw3Var;
                            z4 = z2;
                            text = charSequence;
                            p99VarArr2 = p99VarArr;
                        }
                    } else {
                        charSequence = text;
                        p99VarArr = p99VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (p99VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(l99Var);
                    i3++;
                    mw3Var2 = mw3Var;
                    z4 = z2;
                    text = charSequence;
                    p99VarArr2 = p99VarArr;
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
                for (p99 p99Var : (p99[]) spanned.getSpans(0, spanned.length(), p99.class)) {
                    boolean z = p99Var.n;
                    l99 l99Var = new l99(null, layout, spanned, p99Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(l99Var);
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
        return am.M(this.b ? 8.0f : 10.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}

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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ta9 implements LeadingMarginSpan {
    public final float[] E;
    private final Path F;
    public final Paint G;
    public final float[] H;
    private final Path I;
    public int J;
    public yf4 K;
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
    public final sa9 s;
    public tl w;
    public final Drawable x;
    public final Paint y;

    public ta9(boolean z, boolean z2, sa9 sa9Var) {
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
        this.s = sa9Var;
        this.e = z2;
        this.x = o40.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.J);
        paint.setColor(hp2.o(this.J, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        sa9[] sa9VarArr = (sa9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), sa9.class);
        int i = 0;
        while (true) {
            if (i >= sa9VarArr.length) {
                break;
            }
            sa9 sa9Var = sa9VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(sa9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(sa9Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (sa9Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(sa9Var);
            spannableStringBuilder.removeSpan(sa9Var.a);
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
        ta9[] ta9VarArr = (ta9[]) spannable.getSpans(i, i2, ta9.class);
        if (ta9VarArr == null || ta9VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            sa9 sa9Var = new sa9();
            ta9 ta9Var = new ta9(false, z, sa9Var);
            sa9Var.a = ta9Var;
            ta9Var.c = j;
            ta9Var.d = j2;
            spannable.setSpan(sa9Var, j, j2, 33);
            spannable.setSpan(ta9Var, j, j2, 33);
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
        sa9 sa9Var = new sa9();
        ta9 ta9Var = new ta9(true, z, sa9Var);
        sa9Var.a = ta9Var;
        ta9Var.c = j;
        ta9Var.d = j2;
        editable.setSpan(ta9Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(sa9Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(bx3 bx3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        ta9[] ta9VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        bx3 bx3Var2 = bx3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                ta9[] ta9VarArr2 = (ta9[]) spannable.getSpans(0, spannable.length(), ta9.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < ta9VarArr2.length) {
                    ta9 ta9Var = ta9VarArr2[i3];
                    boolean z5 = ta9Var.n;
                    pa9 pa9Var = new pa9(bx3Var2, layout, spannable, ta9Var);
                    if (ta9Var.a) {
                        int i4 = ta9Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (ta9Var.d != text.length() && text.charAt(ta9Var.d) != '\n') {
                                int i5 = ta9Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(ta9VarArr2[i3]);
                                spannable.removeSpan(ta9VarArr2[i3].s);
                                spannable.setSpan(ta9VarArr2[i3], ta9Var.c, i5, 33);
                                spannable.setSpan(ta9VarArr2[i3].s, ta9Var.c, i5, 33);
                                pa9Var = new pa9(bx3Var2, layout, spannable, ta9VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            ta9 ta9Var2 = pa9Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = ta9Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (pa9Var.b()) {
                                    int i7 = ta9Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - bm.M(12.0f) > pa9Var.d - (ta9Var2.K != null ? (bm.M(23.66f) + r12.a) + (bm.M(3.333f) << 1) : bm.M(23.66f) + (bm.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = ta9Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    ta9VarArr = ta9VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == ta9Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = ta9Var2.d;
                                                    if (ta9Var2.L == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        ta9Var2.L = spannableString;
                                                        charSequence = text;
                                                        ta9VarArr = ta9VarArr2;
                                                        spannableString.setSpan(new ra9(), 0, ta9Var2.L.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        ta9VarArr = ta9VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) ta9Var2.L);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = ta9Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                ta9Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(ta9VarArr[i3]);
                                                spannable.removeSpan(ta9VarArr[i3].s);
                                                spannable.setSpan(ta9VarArr[i3], ta9Var2.c, ta9Var2.d, 33);
                                                spannable.setSpan(ta9VarArr[i3].s, ta9Var2.c, ta9Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                ta9VarArr = ta9VarArr2;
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
                                ta9VarArr = ta9VarArr2;
                                z = true;
                            }
                            tl tlVar = ta9Var2.w;
                            if (tlVar != null) {
                                spannable.removeSpan(tlVar);
                            }
                            if (ta9Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(ta9Var2.c) + 3, layout.getLineCount()))) < (i = ta9Var2.d)) {
                                tl tlVar2 = ta9Var2.w;
                                if (tlVar2 == null) {
                                    tlVar2 = new tl(ta9Var2);
                                    ta9Var2.w = tlVar2;
                                }
                                spannable.setSpan(tlVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(ta9VarArr2[i3]);
                            spannable.removeSpan(ta9VarArr2[i3].s);
                            tl tlVar3 = ta9VarArr2[i3].w;
                            if (tlVar3 != null) {
                                spannable.removeSpan(tlVar3);
                            }
                            charSequence = text;
                            ta9VarArr = ta9VarArr2;
                            z2 = z4;
                            i3++;
                            bx3Var2 = bx3Var;
                            z4 = z2;
                            text = charSequence;
                            ta9VarArr2 = ta9VarArr;
                        }
                    } else {
                        charSequence = text;
                        ta9VarArr = ta9VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (ta9VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(pa9Var);
                    i3++;
                    bx3Var2 = bx3Var;
                    z4 = z2;
                    text = charSequence;
                    ta9VarArr2 = ta9VarArr;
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
                for (ta9 ta9Var : (ta9[]) spanned.getSpans(0, spanned.length(), ta9.class)) {
                    boolean z = ta9Var.n;
                    pa9 pa9Var = new pa9(null, layout, spanned, ta9Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(pa9Var);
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
        return bm.M(this.b ? 8.0f : 10.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}

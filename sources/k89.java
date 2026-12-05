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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k89 implements LeadingMarginSpan {
    public final float[] E;
    private final Path F;
    public final Paint G;
    public final float[] H;
    private final Path I;
    public int J;
    public bf4 K;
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
    public final j89 s;
    public hl w;
    public final Drawable x;
    public final Paint y;

    public k89(boolean z, boolean z2, j89 j89Var) {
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
        this.s = j89Var;
        this.e = z2;
        this.x = a10.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.J);
        paint.setColor(mo2.o(this.J, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        j89[] j89VarArr = (j89[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), j89.class);
        int i = 0;
        while (true) {
            if (i >= j89VarArr.length) {
                break;
            }
            j89 j89Var = j89VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(j89Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(j89Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (j89Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(j89Var);
            spannableStringBuilder.removeSpan(j89Var.a);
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
        k89[] k89VarArr = (k89[]) spannable.getSpans(i, i2, k89.class);
        if (k89VarArr == null || k89VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            j89 j89Var = new j89();
            k89 k89Var = new k89(false, z, j89Var);
            j89Var.a = k89Var;
            k89Var.c = j;
            k89Var.d = j2;
            spannable.setSpan(j89Var, j, j2, 33);
            spannable.setSpan(k89Var, j, j2, 33);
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
        j89 j89Var = new j89();
        k89 k89Var = new k89(true, z, j89Var);
        j89Var.a = k89Var;
        k89Var.c = j;
        k89Var.d = j2;
        editable.setSpan(k89Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(j89Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(fw3 fw3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        k89[] k89VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        fw3 fw3Var2 = fw3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                k89[] k89VarArr2 = (k89[]) spannable.getSpans(0, spannable.length(), k89.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < k89VarArr2.length) {
                    k89 k89Var = k89VarArr2[i3];
                    boolean z5 = k89Var.n;
                    g89 g89Var = new g89(fw3Var2, layout, spannable, k89Var);
                    if (k89Var.a) {
                        int i4 = k89Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (k89Var.d != text.length() && text.charAt(k89Var.d) != '\n') {
                                int i5 = k89Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(k89VarArr2[i3]);
                                spannable.removeSpan(k89VarArr2[i3].s);
                                spannable.setSpan(k89VarArr2[i3], k89Var.c, i5, 33);
                                spannable.setSpan(k89VarArr2[i3].s, k89Var.c, i5, 33);
                                g89Var = new g89(fw3Var2, layout, spannable, k89VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            k89 k89Var2 = g89Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = k89Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (g89Var.b()) {
                                    int i7 = k89Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - pl.M(12.0f) > g89Var.d - (k89Var2.K != null ? (pl.M(23.66f) + r12.a) + (pl.M(3.333f) << 1) : pl.M(23.66f) + (pl.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = k89Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    k89VarArr = k89VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == k89Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = k89Var2.d;
                                                    if (k89Var2.L == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        k89Var2.L = spannableString;
                                                        charSequence = text;
                                                        k89VarArr = k89VarArr2;
                                                        spannableString.setSpan(new i89(), 0, k89Var2.L.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        k89VarArr = k89VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) k89Var2.L);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = k89Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                k89Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(k89VarArr[i3]);
                                                spannable.removeSpan(k89VarArr[i3].s);
                                                spannable.setSpan(k89VarArr[i3], k89Var2.c, k89Var2.d, 33);
                                                spannable.setSpan(k89VarArr[i3].s, k89Var2.c, k89Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                k89VarArr = k89VarArr2;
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
                                k89VarArr = k89VarArr2;
                                z = true;
                            }
                            hl hlVar = k89Var2.w;
                            if (hlVar != null) {
                                spannable.removeSpan(hlVar);
                            }
                            if (k89Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(k89Var2.c) + 3, layout.getLineCount()))) < (i = k89Var2.d)) {
                                hl hlVar2 = k89Var2.w;
                                if (hlVar2 == null) {
                                    hlVar2 = new hl(k89Var2);
                                    k89Var2.w = hlVar2;
                                }
                                spannable.setSpan(hlVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(k89VarArr2[i3]);
                            spannable.removeSpan(k89VarArr2[i3].s);
                            hl hlVar3 = k89VarArr2[i3].w;
                            if (hlVar3 != null) {
                                spannable.removeSpan(hlVar3);
                            }
                            charSequence = text;
                            k89VarArr = k89VarArr2;
                            z2 = z4;
                            i3++;
                            fw3Var2 = fw3Var;
                            z4 = z2;
                            text = charSequence;
                            k89VarArr2 = k89VarArr;
                        }
                    } else {
                        charSequence = text;
                        k89VarArr = k89VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (k89VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(g89Var);
                    i3++;
                    fw3Var2 = fw3Var;
                    z4 = z2;
                    text = charSequence;
                    k89VarArr2 = k89VarArr;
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
                for (k89 k89Var : (k89[]) spanned.getSpans(0, spanned.length(), k89.class)) {
                    boolean z = k89Var.n;
                    g89 g89Var = new g89(null, layout, spanned, k89Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(g89Var);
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

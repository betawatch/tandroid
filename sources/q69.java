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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q69 implements LeadingMarginSpan {
    public final float[] H;
    private final Path I;
    public final Paint J;
    public final float[] K;
    private final Path L;
    public int M;
    public ne4 N;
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
    public final p69 s;
    public hm w;
    public final Drawable x;
    public final Paint y;

    public q69(boolean z, boolean z2, p69 p69Var) {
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
        this.s = p69Var;
        this.e = z2;
        this.x = c50.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.M);
        paint.setColor(en2.p(this.M, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        p69[] p69VarArr = (p69[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), p69.class);
        int i = 0;
        while (true) {
            if (i >= p69VarArr.length) {
                break;
            }
            p69 p69Var = p69VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(p69Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(p69Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (p69Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(p69Var);
            spannableStringBuilder.removeSpan(p69Var.a);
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
        q69[] q69VarArr = (q69[]) spannable.getSpans(i, i2, q69.class);
        if (q69VarArr == null || q69VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            p69 p69Var = new p69();
            q69 q69Var = new q69(false, z, p69Var);
            p69Var.a = q69Var;
            q69Var.c = j;
            q69Var.d = j2;
            spannable.setSpan(p69Var, j, j2, 33);
            spannable.setSpan(q69Var, j, j2, 33);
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
        p69 p69Var = new p69();
        q69 q69Var = new q69(true, z, p69Var);
        p69Var.a = q69Var;
        q69Var.c = j;
        q69Var.d = j2;
        editable.setSpan(q69Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(p69Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(bw3 bw3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        q69[] q69VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        bw3 bw3Var2 = bw3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                q69[] q69VarArr2 = (q69[]) spannable.getSpans(0, spannable.length(), q69.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < q69VarArr2.length) {
                    q69 q69Var = q69VarArr2[i3];
                    boolean z5 = q69Var.n;
                    m69 m69Var = new m69(bw3Var2, layout, spannable, q69Var);
                    if (q69Var.a) {
                        int i4 = q69Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (q69Var.d != text.length() && text.charAt(q69Var.d) != '\n') {
                                int i5 = q69Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(q69VarArr2[i3]);
                                spannable.removeSpan(q69VarArr2[i3].s);
                                spannable.setSpan(q69VarArr2[i3], q69Var.c, i5, 33);
                                spannable.setSpan(q69VarArr2[i3].s, q69Var.c, i5, 33);
                                m69Var = new m69(bw3Var2, layout, spannable, q69VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            q69 q69Var2 = m69Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = q69Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (m69Var.b()) {
                                    int i7 = q69Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - pm.M(12.0f) > m69Var.d - (q69Var2.N != null ? (pm.M(23.66f) + r12.a) + (pm.M(3.333f) << 1) : pm.M(23.66f) + (pm.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = q69Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    q69VarArr = q69VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == q69Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = q69Var2.d;
                                                    if (q69Var2.O == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        q69Var2.O = spannableString;
                                                        charSequence = text;
                                                        q69VarArr = q69VarArr2;
                                                        spannableString.setSpan(new o69(), 0, q69Var2.O.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        q69VarArr = q69VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) q69Var2.O);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = q69Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                q69Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(q69VarArr[i3]);
                                                spannable.removeSpan(q69VarArr[i3].s);
                                                spannable.setSpan(q69VarArr[i3], q69Var2.c, q69Var2.d, 33);
                                                spannable.setSpan(q69VarArr[i3].s, q69Var2.c, q69Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                q69VarArr = q69VarArr2;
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
                                q69VarArr = q69VarArr2;
                                z = true;
                            }
                            hm hmVar = q69Var2.w;
                            if (hmVar != null) {
                                spannable.removeSpan(hmVar);
                            }
                            if (q69Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(q69Var2.c) + 3, layout.getLineCount()))) < (i = q69Var2.d)) {
                                hm hmVar2 = q69Var2.w;
                                if (hmVar2 == null) {
                                    hmVar2 = new hm(q69Var2);
                                    q69Var2.w = hmVar2;
                                }
                                spannable.setSpan(hmVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(q69VarArr2[i3]);
                            spannable.removeSpan(q69VarArr2[i3].s);
                            hm hmVar3 = q69VarArr2[i3].w;
                            if (hmVar3 != null) {
                                spannable.removeSpan(hmVar3);
                            }
                            charSequence = text;
                            q69VarArr = q69VarArr2;
                            z2 = z4;
                            i3++;
                            bw3Var2 = bw3Var;
                            z4 = z2;
                            text = charSequence;
                            q69VarArr2 = q69VarArr;
                        }
                    } else {
                        charSequence = text;
                        q69VarArr = q69VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (q69VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(m69Var);
                    i3++;
                    bw3Var2 = bw3Var;
                    z4 = z2;
                    text = charSequence;
                    q69VarArr2 = q69VarArr;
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
                for (q69 q69Var : (q69[]) spanned.getSpans(0, spanned.length(), q69.class)) {
                    boolean z = q69Var.n;
                    m69 m69Var = new m69(null, layout, spanned, q69Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(m69Var);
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

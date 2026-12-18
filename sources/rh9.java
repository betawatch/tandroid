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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rh9 implements LeadingMarginSpan {
    public final float[] H;
    private final Path I;
    public final Paint J;
    public final float[] K;
    private final Path L;
    public int M;
    public mj4 N;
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
    public final qh9 s;
    public ul w;
    public final Drawable x;
    public final Paint y;

    public rh9(boolean z, boolean z2, qh9 qh9Var) {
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
        this.s = qh9Var;
        this.e = z2;
        this.x = y40.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.M);
        paint.setColor(lq2.o(this.M, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        qh9[] qh9VarArr = (qh9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qh9.class);
        int i = 0;
        while (true) {
            if (i >= qh9VarArr.length) {
                break;
            }
            qh9 qh9Var = qh9VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(qh9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(qh9Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (qh9Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(qh9Var);
            spannableStringBuilder.removeSpan(qh9Var.a);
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
        rh9[] rh9VarArr = (rh9[]) spannable.getSpans(i, i2, rh9.class);
        if (rh9VarArr == null || rh9VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            qh9 qh9Var = new qh9();
            rh9 rh9Var = new rh9(false, z, qh9Var);
            qh9Var.a = rh9Var;
            rh9Var.c = j;
            rh9Var.d = j2;
            spannable.setSpan(qh9Var, j, j2, 33);
            spannable.setSpan(rh9Var, j, j2, 33);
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
        qh9 qh9Var = new qh9();
        rh9 rh9Var = new rh9(true, z, qh9Var);
        qh9Var.a = rh9Var;
        rh9Var.c = j;
        rh9Var.d = j2;
        editable.setSpan(rh9Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(qh9Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(pz3 pz3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        rh9[] rh9VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        pz3 pz3Var2 = pz3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                rh9[] rh9VarArr2 = (rh9[]) spannable.getSpans(0, spannable.length(), rh9.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < rh9VarArr2.length) {
                    rh9 rh9Var = rh9VarArr2[i3];
                    boolean z5 = rh9Var.n;
                    nh9 nh9Var = new nh9(pz3Var2, layout, spannable, rh9Var);
                    if (rh9Var.a) {
                        int i4 = rh9Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (rh9Var.d != text.length() && text.charAt(rh9Var.d) != '\n') {
                                int i5 = rh9Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(rh9VarArr2[i3]);
                                spannable.removeSpan(rh9VarArr2[i3].s);
                                spannable.setSpan(rh9VarArr2[i3], rh9Var.c, i5, 33);
                                spannable.setSpan(rh9VarArr2[i3].s, rh9Var.c, i5, 33);
                                nh9Var = new nh9(pz3Var2, layout, spannable, rh9VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            rh9 rh9Var2 = nh9Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = rh9Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (nh9Var.b()) {
                                    int i7 = rh9Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - cm.M(12.0f) > nh9Var.d - (rh9Var2.N != null ? (cm.M(23.66f) + r12.a) + (cm.M(3.333f) << 1) : cm.M(23.66f) + (cm.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = rh9Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    rh9VarArr = rh9VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == rh9Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = rh9Var2.d;
                                                    if (rh9Var2.O == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        rh9Var2.O = spannableString;
                                                        charSequence = text;
                                                        rh9VarArr = rh9VarArr2;
                                                        spannableString.setSpan(new ph9(), 0, rh9Var2.O.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        rh9VarArr = rh9VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) rh9Var2.O);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = rh9Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                rh9Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(rh9VarArr[i3]);
                                                spannable.removeSpan(rh9VarArr[i3].s);
                                                spannable.setSpan(rh9VarArr[i3], rh9Var2.c, rh9Var2.d, 33);
                                                spannable.setSpan(rh9VarArr[i3].s, rh9Var2.c, rh9Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                rh9VarArr = rh9VarArr2;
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
                                rh9VarArr = rh9VarArr2;
                                z = true;
                            }
                            ul ulVar = rh9Var2.w;
                            if (ulVar != null) {
                                spannable.removeSpan(ulVar);
                            }
                            if (rh9Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(rh9Var2.c) + 3, layout.getLineCount()))) < (i = rh9Var2.d)) {
                                ul ulVar2 = rh9Var2.w;
                                if (ulVar2 == null) {
                                    ulVar2 = new ul(rh9Var2);
                                    rh9Var2.w = ulVar2;
                                }
                                spannable.setSpan(ulVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(rh9VarArr2[i3]);
                            spannable.removeSpan(rh9VarArr2[i3].s);
                            ul ulVar3 = rh9VarArr2[i3].w;
                            if (ulVar3 != null) {
                                spannable.removeSpan(ulVar3);
                            }
                            charSequence = text;
                            rh9VarArr = rh9VarArr2;
                            z2 = z4;
                            i3++;
                            pz3Var2 = pz3Var;
                            z4 = z2;
                            text = charSequence;
                            rh9VarArr2 = rh9VarArr;
                        }
                    } else {
                        charSequence = text;
                        rh9VarArr = rh9VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (rh9VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(nh9Var);
                    i3++;
                    pz3Var2 = pz3Var;
                    z4 = z2;
                    text = charSequence;
                    rh9VarArr2 = rh9VarArr;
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
                for (rh9 rh9Var : (rh9[]) spanned.getSpans(0, spanned.length(), rh9.class)) {
                    boolean z = rh9Var.n;
                    nh9 nh9Var = new nh9(null, layout, spanned, rh9Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(nh9Var);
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
        return cm.M(this.b ? 8.0f : 10.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}

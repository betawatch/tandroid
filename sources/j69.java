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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class j69 implements LeadingMarginSpan {
    public final float[] E;
    private final Path F;
    public final Paint G;
    public final float[] H;
    private final Path I;
    public int J;
    public wd4 K;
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
    public final i69 s;
    public yk w;
    public final Drawable x;
    public final Paint y;

    public j69(boolean z, boolean z2, i69 i69Var) {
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
        this.s = i69Var;
        this.e = z2;
        this.x = m00.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.J);
        paint.setColor(yn2.o(this.J, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        i69[] i69VarArr = (i69[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), i69.class);
        int i = 0;
        while (true) {
            if (i >= i69VarArr.length) {
                break;
            }
            i69 i69Var = i69VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(i69Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(i69Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (i69Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(i69Var);
            spannableStringBuilder.removeSpan(i69Var.a);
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
        j69[] j69VarArr = (j69[]) spannable.getSpans(i, i2, j69.class);
        if (j69VarArr == null || j69VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            i69 i69Var = new i69();
            j69 j69Var = new j69(false, z, i69Var);
            i69Var.a = j69Var;
            j69Var.c = j;
            j69Var.d = j2;
            spannable.setSpan(i69Var, j, j2, 33);
            spannable.setSpan(j69Var, j, j2, 33);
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
        i69 i69Var = new i69();
        j69 j69Var = new j69(true, z, i69Var);
        i69Var.a = j69Var;
        j69Var.c = j;
        j69Var.d = j2;
        editable.setSpan(j69Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(i69Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(jv3 jv3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        j69[] j69VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        jv3 jv3Var2 = jv3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                j69[] j69VarArr2 = (j69[]) spannable.getSpans(0, spannable.length(), j69.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < j69VarArr2.length) {
                    j69 j69Var = j69VarArr2[i3];
                    boolean z5 = j69Var.n;
                    f69 f69Var = new f69(jv3Var2, layout, spannable, j69Var);
                    if (j69Var.a) {
                        int i4 = j69Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (j69Var.d != text.length() && text.charAt(j69Var.d) != '\n') {
                                int i5 = j69Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(j69VarArr2[i3]);
                                spannable.removeSpan(j69VarArr2[i3].s);
                                spannable.setSpan(j69VarArr2[i3], j69Var.c, i5, 33);
                                spannable.setSpan(j69VarArr2[i3].s, j69Var.c, i5, 33);
                                f69Var = new f69(jv3Var2, layout, spannable, j69VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            j69 j69Var2 = f69Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = j69Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (f69Var.b()) {
                                    int i7 = j69Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - gl.M(12.0f) > f69Var.d - (j69Var2.K != null ? (gl.M(23.66f) + r12.a) + (gl.M(3.333f) << 1) : gl.M(23.66f) + (gl.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = j69Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    j69VarArr = j69VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == j69Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = j69Var2.d;
                                                    if (j69Var2.L == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        j69Var2.L = spannableString;
                                                        charSequence = text;
                                                        j69VarArr = j69VarArr2;
                                                        spannableString.setSpan(new h69(), 0, j69Var2.L.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        j69VarArr = j69VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) j69Var2.L);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = j69Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                j69Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(j69VarArr[i3]);
                                                spannable.removeSpan(j69VarArr[i3].s);
                                                spannable.setSpan(j69VarArr[i3], j69Var2.c, j69Var2.d, 33);
                                                spannable.setSpan(j69VarArr[i3].s, j69Var2.c, j69Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                j69VarArr = j69VarArr2;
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
                                j69VarArr = j69VarArr2;
                                z = true;
                            }
                            yk ykVar = j69Var2.w;
                            if (ykVar != null) {
                                spannable.removeSpan(ykVar);
                            }
                            if (j69Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(j69Var2.c) + 3, layout.getLineCount()))) < (i = j69Var2.d)) {
                                yk ykVar2 = j69Var2.w;
                                if (ykVar2 == null) {
                                    ykVar2 = new yk(j69Var2);
                                    j69Var2.w = ykVar2;
                                }
                                spannable.setSpan(ykVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(j69VarArr2[i3]);
                            spannable.removeSpan(j69VarArr2[i3].s);
                            yk ykVar3 = j69VarArr2[i3].w;
                            if (ykVar3 != null) {
                                spannable.removeSpan(ykVar3);
                            }
                            charSequence = text;
                            j69VarArr = j69VarArr2;
                            z2 = z4;
                            i3++;
                            jv3Var2 = jv3Var;
                            z4 = z2;
                            text = charSequence;
                            j69VarArr2 = j69VarArr;
                        }
                    } else {
                        charSequence = text;
                        j69VarArr = j69VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (j69VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(f69Var);
                    i3++;
                    jv3Var2 = jv3Var;
                    z4 = z2;
                    text = charSequence;
                    j69VarArr2 = j69VarArr;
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
                for (j69 j69Var : (j69[]) spanned.getSpans(0, spanned.length(), j69.class)) {
                    boolean z = j69Var.n;
                    f69 f69Var = new f69(null, layout, spanned, j69Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(f69Var);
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
        return gl.M(this.b ? 8.0f : 10.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}

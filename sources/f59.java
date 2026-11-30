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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class f59 implements LeadingMarginSpan {
    public final float[] E;
    private final Path F;
    public final Paint G;
    public final float[] H;
    private final Path I;
    public int J;
    public bd4 K;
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
    public final e59 s;
    public zk w;
    public final Drawable x;
    public final Paint y;

    public f59(boolean z, boolean z2, e59 e59Var) {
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
        this.s = e59Var;
        this.e = z2;
        this.x = b00.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.J);
        paint.setColor(fn2.o(this.J, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        e59[] e59VarArr = (e59[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), e59.class);
        int i = 0;
        while (true) {
            if (i >= e59VarArr.length) {
                break;
            }
            e59 e59Var = e59VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(e59Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(e59Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (e59Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(e59Var);
            spannableStringBuilder.removeSpan(e59Var.a);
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
        f59[] f59VarArr = (f59[]) spannable.getSpans(i, i2, f59.class);
        if (f59VarArr == null || f59VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            e59 e59Var = new e59();
            f59 f59Var = new f59(false, z, e59Var);
            e59Var.a = f59Var;
            f59Var.c = j;
            f59Var.d = j2;
            spannable.setSpan(e59Var, j, j2, 33);
            spannable.setSpan(f59Var, j, j2, 33);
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
        e59 e59Var = new e59();
        f59 f59Var = new f59(true, z, e59Var);
        e59Var.a = f59Var;
        f59Var.c = j;
        f59Var.d = j2;
        editable.setSpan(f59Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(e59Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(pu3 pu3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        f59[] f59VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        pu3 pu3Var2 = pu3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                f59[] f59VarArr2 = (f59[]) spannable.getSpans(0, spannable.length(), f59.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < f59VarArr2.length) {
                    f59 f59Var = f59VarArr2[i3];
                    boolean z5 = f59Var.n;
                    b59 b59Var = new b59(pu3Var2, layout, spannable, f59Var);
                    if (f59Var.a) {
                        int i4 = f59Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (f59Var.d != text.length() && text.charAt(f59Var.d) != '\n') {
                                int i5 = f59Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(f59VarArr2[i3]);
                                spannable.removeSpan(f59VarArr2[i3].s);
                                spannable.setSpan(f59VarArr2[i3], f59Var.c, i5, 33);
                                spannable.setSpan(f59VarArr2[i3].s, f59Var.c, i5, 33);
                                b59Var = new b59(pu3Var2, layout, spannable, f59VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            f59 f59Var2 = b59Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = f59Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (b59Var.b()) {
                                    int i7 = f59Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - hl.M(12.0f) > b59Var.d - (f59Var2.K != null ? (hl.M(23.66f) + r12.a) + (hl.M(3.333f) << 1) : hl.M(23.66f) + (hl.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = f59Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    f59VarArr = f59VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == f59Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = f59Var2.d;
                                                    if (f59Var2.L == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        f59Var2.L = spannableString;
                                                        charSequence = text;
                                                        f59VarArr = f59VarArr2;
                                                        spannableString.setSpan(new d59(), 0, f59Var2.L.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        f59VarArr = f59VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) f59Var2.L);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = f59Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                f59Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(f59VarArr[i3]);
                                                spannable.removeSpan(f59VarArr[i3].s);
                                                spannable.setSpan(f59VarArr[i3], f59Var2.c, f59Var2.d, 33);
                                                spannable.setSpan(f59VarArr[i3].s, f59Var2.c, f59Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                f59VarArr = f59VarArr2;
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
                                f59VarArr = f59VarArr2;
                                z = true;
                            }
                            zk zkVar = f59Var2.w;
                            if (zkVar != null) {
                                spannable.removeSpan(zkVar);
                            }
                            if (f59Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(f59Var2.c) + 3, layout.getLineCount()))) < (i = f59Var2.d)) {
                                zk zkVar2 = f59Var2.w;
                                if (zkVar2 == null) {
                                    zkVar2 = new zk(f59Var2);
                                    f59Var2.w = zkVar2;
                                }
                                spannable.setSpan(zkVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(f59VarArr2[i3]);
                            spannable.removeSpan(f59VarArr2[i3].s);
                            zk zkVar3 = f59VarArr2[i3].w;
                            if (zkVar3 != null) {
                                spannable.removeSpan(zkVar3);
                            }
                            charSequence = text;
                            f59VarArr = f59VarArr2;
                            z2 = z4;
                            i3++;
                            pu3Var2 = pu3Var;
                            z4 = z2;
                            text = charSequence;
                            f59VarArr2 = f59VarArr;
                        }
                    } else {
                        charSequence = text;
                        f59VarArr = f59VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (f59VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(b59Var);
                    i3++;
                    pu3Var2 = pu3Var;
                    z4 = z2;
                    text = charSequence;
                    f59VarArr2 = f59VarArr;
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
                for (f59 f59Var : (f59[]) spanned.getSpans(0, spanned.length(), f59.class)) {
                    boolean z = f59Var.n;
                    b59 b59Var = new b59(null, layout, spanned, f59Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(b59Var);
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
        return hl.M(this.b ? 8.0f : 10.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}

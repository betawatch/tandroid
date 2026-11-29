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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g49 implements LeadingMarginSpan {
    public final float[] E;
    private final Path F;
    public final Paint G;
    public final float[] H;
    private final Path I;
    public int J;
    public cd4 K;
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
    public final f49 s;
    public zl w;
    public final Drawable x;
    public final Paint y;

    public g49(boolean z, boolean z2, f49 f49Var) {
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
        this.s = f49Var;
        this.e = z2;
        this.x = b10.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.J);
        paint.setColor(co2.p(this.J, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        f49[] f49VarArr = (f49[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), f49.class);
        int i = 0;
        while (true) {
            if (i >= f49VarArr.length) {
                break;
            }
            f49 f49Var = f49VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(f49Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(f49Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (f49Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(f49Var);
            spannableStringBuilder.removeSpan(f49Var.a);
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
        g49[] g49VarArr = (g49[]) spannable.getSpans(i, i2, g49.class);
        if (g49VarArr == null || g49VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            f49 f49Var = new f49();
            g49 g49Var = new g49(false, z, f49Var);
            f49Var.a = g49Var;
            g49Var.c = j;
            g49Var.d = j2;
            spannable.setSpan(f49Var, j, j2, 33);
            spannable.setSpan(g49Var, j, j2, 33);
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
        f49 f49Var = new f49();
        g49 g49Var = new g49(true, z, f49Var);
        f49Var.a = g49Var;
        g49Var.c = j;
        g49Var.d = j2;
        editable.setSpan(g49Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(f49Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(kv3 kv3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        g49[] g49VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        kv3 kv3Var2 = kv3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                g49[] g49VarArr2 = (g49[]) spannable.getSpans(0, spannable.length(), g49.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < g49VarArr2.length) {
                    g49 g49Var = g49VarArr2[i3];
                    boolean z5 = g49Var.n;
                    c49 c49Var = new c49(kv3Var2, layout, spannable, g49Var);
                    if (g49Var.a) {
                        int i4 = g49Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (g49Var.d != text.length() && text.charAt(g49Var.d) != '\n') {
                                int i5 = g49Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(g49VarArr2[i3]);
                                spannable.removeSpan(g49VarArr2[i3].s);
                                spannable.setSpan(g49VarArr2[i3], g49Var.c, i5, 33);
                                spannable.setSpan(g49VarArr2[i3].s, g49Var.c, i5, 33);
                                c49Var = new c49(kv3Var2, layout, spannable, g49VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            g49 g49Var2 = c49Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = g49Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (c49Var.b()) {
                                    int i7 = g49Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - hm.L(12.0f) > c49Var.d - (g49Var2.K != null ? (hm.L(23.66f) + r12.a) + (hm.L(3.333f) << 1) : hm.L(23.66f) + (hm.L(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = g49Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    g49VarArr = g49VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == g49Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = g49Var2.d;
                                                    if (g49Var2.L == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        g49Var2.L = spannableString;
                                                        charSequence = text;
                                                        g49VarArr = g49VarArr2;
                                                        spannableString.setSpan(new e49(), 0, g49Var2.L.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        g49VarArr = g49VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) g49Var2.L);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = g49Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                g49Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(g49VarArr[i3]);
                                                spannable.removeSpan(g49VarArr[i3].s);
                                                spannable.setSpan(g49VarArr[i3], g49Var2.c, g49Var2.d, 33);
                                                spannable.setSpan(g49VarArr[i3].s, g49Var2.c, g49Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                g49VarArr = g49VarArr2;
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
                                g49VarArr = g49VarArr2;
                                z = true;
                            }
                            zl zlVar = g49Var2.w;
                            if (zlVar != null) {
                                spannable.removeSpan(zlVar);
                            }
                            if (g49Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(g49Var2.c) + 3, layout.getLineCount()))) < (i = g49Var2.d)) {
                                zl zlVar2 = g49Var2.w;
                                if (zlVar2 == null) {
                                    zlVar2 = new zl(g49Var2);
                                    g49Var2.w = zlVar2;
                                }
                                spannable.setSpan(zlVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(g49VarArr2[i3]);
                            spannable.removeSpan(g49VarArr2[i3].s);
                            zl zlVar3 = g49VarArr2[i3].w;
                            if (zlVar3 != null) {
                                spannable.removeSpan(zlVar3);
                            }
                            charSequence = text;
                            g49VarArr = g49VarArr2;
                            z2 = z4;
                            i3++;
                            kv3Var2 = kv3Var;
                            z4 = z2;
                            text = charSequence;
                            g49VarArr2 = g49VarArr;
                        }
                    } else {
                        charSequence = text;
                        g49VarArr = g49VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (g49VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(c49Var);
                    i3++;
                    kv3Var2 = kv3Var;
                    z4 = z2;
                    text = charSequence;
                    g49VarArr2 = g49VarArr;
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
                for (g49 g49Var : (g49[]) spanned.getSpans(0, spanned.length(), g49.class)) {
                    boolean z = g49Var.n;
                    c49 c49Var = new c49(null, layout, spanned, g49Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c49Var);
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
        return hm.L(this.b ? 8.0f : 10.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}

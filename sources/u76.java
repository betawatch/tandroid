// default package

import android.graphics.Canvas;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Pair;
import android.view.View;
import java.net.IDN;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class u76 {
    public int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public u76(ni9 ni9Var, kg9 kg9Var, int i, int i2, zi9 zi9Var) {
        yrc yrcVar;
        this.f = ni9Var;
        this.c = kg9Var;
        this.a = i;
        this.b = i2;
        this.d = zi9Var;
        if (zi9Var == null || (yrcVar = zi9Var.a) == null) {
            this.e = gqg.f(new SpannableStringBuilder(kg9Var.getText().subSequence(i, i2)));
        } else {
            this.e = yrcVar.text;
        }
    }

    public static ec6 k(Layout layout, CharacterStyle characterStyle, float f) {
        if (layout == null || characterStyle == null || !(layout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) layout.getText();
        n76 n76Var = new n76(true);
        int spanStart = spanned.getSpanStart(characterStyle);
        int spanEnd = spanned.getSpanEnd(characterStyle);
        n76Var.d(layout, spanStart, f);
        layout.getSelectionPath(spanStart, spanEnd, n76Var);
        ec6 ec6Var = new ec6();
        ec6Var.l(n76Var);
        ec6Var.D = true;
        ec6Var.j(4.0f);
        ec6Var.k();
        return ec6Var;
    }

    public final void a(y76 y76Var, Object obj) {
        ((ArrayList) this.e).add(new Pair(y76Var, obj));
        this.a++;
        j(obj, true);
    }

    public final void b(ec6 ec6Var, Object obj) {
        ((ArrayList) this.f).add(new Pair(ec6Var, obj));
        this.b++;
        j(obj, true);
    }

    public final void c(bxb bxbVar) {
        Editable text;
        yrc yrcVar;
        kg9 kg9Var = (kg9) this.c;
        int i = this.a;
        ni9 ni9Var = (ni9) this.f;
        int i2 = this.b;
        if (!zi9.c(bxbVar) || (text = kg9Var.getText()) == null || i < 0 || i2 > text.length() || i >= i2) {
            return;
        }
        gh9 gh9Var = ni9Var.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        di9 di9Var = ni9Var.y3;
        if (di9Var != null) {
            di9Var.e(false);
        }
        kg9Var.setLocked(false);
        for (zi9 zi9Var : (zi9[]) text.getSpans(i, i2, zi9.class)) {
            text.removeSpan(zi9Var);
        }
        gqg.n(text, i, i2);
        gqg.m(text, i, i2);
        zi9 zi9Var2 = (zi9) this.d;
        if (zi9Var2 == null || (yrcVar = zi9Var2.a) == null) {
            yrcVar = new yrc();
        }
        yrcVar.text = (qrc) this.e;
        yrcVar.type = bxbVar;
        if (yrcVar.style == null) {
            yrcVar.style = new orc();
        }
        zi9 zi9Var3 = new zi9(yrcVar);
        zi9Var3.a(ni9Var.q3, ni9Var.r3, kg9Var);
        text.setSpan(zi9Var3, i, i2, 33);
        zi9Var3.d(text);
        kg9Var.setSelection(Math.min(i2, kg9Var.length()));
        ni9Var.T3 = true;
        try {
            mu3 mu3Var = kg9Var.X1;
            if (mu3Var != null) {
                mu3Var.i();
            }
            kg9Var.z2 = true;
            kg9Var.invalidate();
            kg9Var.requestLayout();
            kg9Var.f();
            ni9Var.T3 = false;
            gh9 gh9Var2 = ni9Var.U3;
            if (gh9Var2 != null) {
                gh9Var2.h();
            }
            ni9Var.s3.onContentChanged();
        } catch (Throwable th) {
            ni9Var.T3 = false;
            throw th;
        }
    }

    public final zy8 d() {
        String str;
        String str2;
        if (this.a == 3) {
            String str3 = (String) this.c;
            if (TextUtils.isEmpty(str3)) {
                str3 = "";
            } else {
                int indexOf = str3.indexOf(47);
                if (indexOf >= 0) {
                    str2 = str3.substring(0, indexOf);
                    str = str3.substring(indexOf + 1);
                } else {
                    str = null;
                    str2 = str3;
                }
                if (!TextUtils.isEmpty(str2) && str2.indexOf(58) < 0 && str2.indexOf(63) < 0 && str2.indexOf(35) < 0 && (str == null || (str.length() <= 128 && zy8.g.matcher(str).matches()))) {
                    try {
                        String lowerCase = IDN.toASCII(str2, 3).toLowerCase(Locale.US);
                        if (str == null) {
                            str3 = lowerCase;
                        } else {
                            str3 = lowerCase + '/' + str;
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                }
            }
            this.c = str3;
            boolean z = str3 != null && str3.indexOf(47) >= 0;
            String str4 = (String) this.f;
            if (z) {
                String b = zy8.b(str4);
                if (b == null) {
                    b = ((String) this.f).toLowerCase(Locale.US);
                }
                this.f = b;
            } else {
                this.f = str4.toLowerCase(Locale.US);
            }
        }
        return new zy8(this);
    }

    public final void e() {
        f(true);
    }

    public final void f(boolean z) {
        ArrayList arrayList = (ArrayList) this.e;
        if (z) {
            for (int i = 0; i < this.a; i++) {
                l(i);
            }
        } else if (this.a > 0) {
            for (int i2 = 0; i2 < this.a; i2++) {
                ((y76) ((Pair) arrayList.get(i2)).first).c();
                j(((Pair) arrayList.get(i2)).second, false);
            }
            arrayList.clear();
            this.a = 0;
            j(null, true);
        }
    }

    public final void g() {
        for (int i = 0; i < this.b; i++) {
            o(i, true);
        }
    }

    public final boolean h(Canvas canvas) {
        int i = 0;
        boolean z = false;
        while (i < this.b) {
            ((ec6) ((Pair) ((ArrayList) this.f).get(i)).first).draw(canvas);
            i++;
            z = true;
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            z = ((y76) ((Pair) ((ArrayList) this.e).get(i2)).first).a(canvas) || z;
        }
        return z;
    }

    public final boolean i(Canvas canvas, Object obj) {
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        boolean z = false;
        for (int i = 0; i < this.b; i++) {
            if (((Pair) arrayList2.get(i)).second == obj) {
                ((ec6) ((Pair) arrayList2.get(i)).first).draw(canvas);
                z = true;
            }
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            if (((Pair) arrayList.get(i2)).second == obj) {
                z = ((y76) ((Pair) arrayList.get(i2)).first).a(canvas) || z;
            }
        }
        j(obj, false);
        return z;
    }

    public final void j(Object obj, boolean z) {
        View view;
        View view2;
        if (obj instanceof View) {
            ((View) obj).invalidate();
        } else if (obj instanceof gx) {
            gx gxVar = (gx) obj;
            if (!gxVar.c && (view2 = gxVar.b) != null) {
                view2.invalidate();
            }
        } else if (z && (view = (View) this.c) != null) {
            view.invalidate();
        }
        va2 va2Var = (va2) this.d;
        if (va2Var != null) {
            va2Var.run();
        }
    }

    public final void l(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (i < 0 || i >= this.a) {
            return;
        }
        Pair pair = (Pair) arrayList.get(i);
        y76 y76Var = (y76) pair.first;
        if (y76Var.p < 0) {
            y76Var.p = Math.max(y76Var.o + y76Var.q, SystemClock.elapsedRealtime());
            j(pair.second, true);
            pm.i3(new t76(this, y76Var, (byte) 1), Math.max(0L, (y76Var.p - SystemClock.elapsedRealtime()) + 175));
        }
    }

    public final void m(y76 y76Var, boolean z) {
        Pair pair;
        ArrayList arrayList = (ArrayList) this.e;
        if (y76Var != null) {
            int i = 0;
            while (true) {
                if (i >= this.a) {
                    pair = null;
                    break;
                } else {
                    if (((Pair) arrayList.get(i)).first == y76Var) {
                        pair = (Pair) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (pair != null) {
                if (!z) {
                    arrayList.remove(pair);
                    y76Var.c();
                    this.a = arrayList.size();
                    j(pair.second, true);
                    return;
                }
                if (y76Var.p < 0) {
                    y76Var.p = Math.max(y76Var.o + y76Var.q, SystemClock.elapsedRealtime());
                    j(pair.second, true);
                    pm.i3(new t76(this, y76Var, (byte) 0), Math.max(0L, (y76Var.p - SystemClock.elapsedRealtime()) + 175));
                }
            }
        }
    }

    public final void n(ec6 ec6Var, boolean z) {
        if (ec6Var != null) {
            for (int i = 0; i < this.b; i++) {
                if (((Pair) ((ArrayList) this.f).get(i)).first == ec6Var) {
                    o(i, z);
                    return;
                }
            }
        }
    }

    public final void o(int i, boolean z) {
        Pair pair;
        ArrayList arrayList = (ArrayList) this.f;
        if (i < 0 || i >= this.b || (pair = (Pair) arrayList.get(i)) == null) {
            return;
        }
        ec6 ec6Var = (ec6) pair.first;
        if (!z) {
            arrayList.remove(pair);
            ec6Var.b = -1L;
            ec6Var.c = -1L;
            this.b = arrayList.size();
            j(pair.second, true);
            return;
        }
        if (ec6Var.c()) {
            n(ec6Var, false);
            return;
        }
        if (!ec6Var.d()) {
            ec6Var.a();
        }
        pm.i3(new y06(this, ec6Var, (byte) 17), ec6Var.c > 0 ? 320 - (SystemClock.elapsedRealtime() - ec6Var.c) : 0L);
    }

    public final void p(int i) {
        if (i == 0) {
            i = 1;
        }
        this.a = i;
    }

    public u76(View view) {
        this.e = new ArrayList();
        this.a = 0;
        this.f = new ArrayList();
        this.b = 0;
        this.c = view;
    }

    public u76() {
        this.e = new ArrayList();
        this.a = 0;
        this.f = new ArrayList();
        this.b = 0;
    }
}

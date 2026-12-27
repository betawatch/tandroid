// default package

import android.graphics.Canvas;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Pair;
import android.view.View;
import java.io.Serializable;
import java.net.IDN;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kj6 {
    public Object c;
    public Object d;
    public Serializable e = new ArrayList();
    public int a = 0;
    public Serializable f = new ArrayList();
    public int b = 0;

    public kj6(View view) {
        this.c = view;
    }

    public static un6 j(Layout layout, CharacterStyle characterStyle, float f) {
        if (layout == null || characterStyle == null || !(layout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) layout.getText();
        dj6 dj6Var = new dj6(true);
        int spanStart = spanned.getSpanStart(characterStyle);
        int spanEnd = spanned.getSpanEnd(characterStyle);
        dj6Var.d(layout, spanStart, f);
        layout.getSelectionPath(spanStart, spanEnd, dj6Var);
        un6 un6Var = new un6();
        un6Var.m(dj6Var);
        un6Var.D = true;
        un6Var.k(4.0f);
        un6Var.l();
        return un6Var;
    }

    public final void a(oj6 oj6Var, Object obj) {
        ((ArrayList) this.e).add(new Pair(oj6Var, obj));
        this.a++;
        i(obj, true);
    }

    public final void b(un6 un6Var, Object obj) {
        ((ArrayList) this.f).add(new Pair(un6Var, obj));
        this.b++;
        i(obj, true);
    }

    public final yd9 c() {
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
                if (!TextUtils.isEmpty(str2) && str2.indexOf(58) < 0 && str2.indexOf(63) < 0 && str2.indexOf(35) < 0 && (str == null || (str.length() <= 128 && yd9.g.matcher(str).matches()))) {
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
                String b = yd9.b(str4);
                if (b == null) {
                    b = ((String) this.f).toLowerCase(Locale.US);
                }
                this.f = b;
            } else {
                this.f = str4.toLowerCase(Locale.US);
            }
        }
        return new yd9(this);
    }

    public final void d() {
        e(true);
    }

    public final void e(boolean z) {
        ArrayList arrayList = (ArrayList) this.e;
        if (z) {
            for (int i = 0; i < this.a; i++) {
                k(i);
            }
        } else if (this.a > 0) {
            for (int i2 = 0; i2 < this.a; i2++) {
                ((oj6) ((Pair) arrayList.get(i2)).first).c();
                i(((Pair) arrayList.get(i2)).second, false);
            }
            arrayList.clear();
            this.a = 0;
            i(null, true);
        }
    }

    public final void f() {
        for (int i = 0; i < this.b; i++) {
            n(i, true);
        }
    }

    public final boolean g(Canvas canvas) {
        int i = 0;
        boolean z = false;
        while (i < this.b) {
            ((un6) ((Pair) ((ArrayList) this.f).get(i)).first).draw(canvas);
            i++;
            z = true;
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            z = ((oj6) ((Pair) ((ArrayList) this.e).get(i2)).first).a(canvas) || z;
        }
        return z;
    }

    public final boolean h(Canvas canvas, Object obj) {
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        boolean z = false;
        for (int i = 0; i < this.b; i++) {
            if (((Pair) arrayList2.get(i)).second == obj) {
                ((un6) ((Pair) arrayList2.get(i)).first).draw(canvas);
                z = true;
            }
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            if (((Pair) arrayList.get(i2)).second == obj) {
                z = ((oj6) ((Pair) arrayList.get(i2)).first).a(canvas) || z;
            }
        }
        i(obj, false);
        return z;
    }

    public final void i(Object obj, boolean z) {
        View view;
        View view2;
        if (obj instanceof View) {
            ((View) obj).invalidate();
        } else if (obj instanceof yx) {
            yx yxVar = (yx) obj;
            if (!yxVar.c && (view2 = yxVar.b) != null) {
                view2.invalidate();
            }
        } else if (z && (view = (View) this.c) != null) {
            view.invalidate();
        }
        df2 df2Var = (df2) this.d;
        if (df2Var != null) {
            df2Var.run();
        }
    }

    public final void k(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (i < 0 || i >= this.a) {
            return;
        }
        Pair pair = (Pair) arrayList.get(i);
        oj6 oj6Var = (oj6) pair.first;
        if (oj6Var.p < 0) {
            oj6Var.p = Math.max(oj6Var.o + oj6Var.q, SystemClock.elapsedRealtime());
            i(pair.second, true);
            an.i3(new jj6(this, oj6Var, (byte) 1), Math.max(0L, (oj6Var.p - SystemClock.elapsedRealtime()) + 175));
        }
    }

    public final void l(oj6 oj6Var, boolean z) {
        Pair pair;
        ArrayList arrayList = (ArrayList) this.e;
        if (oj6Var != null) {
            int i = 0;
            while (true) {
                if (i >= this.a) {
                    pair = null;
                    break;
                } else {
                    if (((Pair) arrayList.get(i)).first == oj6Var) {
                        pair = (Pair) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (pair != null) {
                if (!z) {
                    arrayList.remove(pair);
                    oj6Var.c();
                    this.a = arrayList.size();
                    i(pair.second, true);
                    return;
                }
                if (oj6Var.p < 0) {
                    oj6Var.p = Math.max(oj6Var.o + oj6Var.q, SystemClock.elapsedRealtime());
                    i(pair.second, true);
                    an.i3(new jj6(this, oj6Var, (byte) 0), Math.max(0L, (oj6Var.p - SystemClock.elapsedRealtime()) + 175));
                }
            }
        }
    }

    public final void m(un6 un6Var, boolean z) {
        if (un6Var != null) {
            for (int i = 0; i < this.b; i++) {
                if (((Pair) ((ArrayList) this.f).get(i)).first == un6Var) {
                    n(i, z);
                    return;
                }
            }
        }
    }

    public final void n(int i, boolean z) {
        Pair pair;
        ArrayList arrayList = (ArrayList) this.f;
        if (i < 0 || i >= this.b || (pair = (Pair) arrayList.get(i)) == null) {
            return;
        }
        un6 un6Var = (un6) pair.first;
        if (!z) {
            arrayList.remove(pair);
            un6Var.b = -1L;
            un6Var.c = -1L;
            this.b = arrayList.size();
            i(pair.second, true);
            return;
        }
        if (un6Var.c()) {
            m(un6Var, false);
            return;
        }
        if (!un6Var.d()) {
            un6Var.a();
        }
        an.i3(new fc6(this, un6Var, (byte) 17), un6Var.c > 0 ? 320 - (SystemClock.elapsedRealtime() - un6Var.c) : 0L);
    }

    public final void o(int i) {
        if (i == 0) {
            i = 1;
        }
        this.a = i;
    }

    public kj6() {
    }
}

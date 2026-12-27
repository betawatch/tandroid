// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t01 extends oe4 {
    public final /* synthetic */ byte o = 1;
    public final Rect p;
    public final /* synthetic */ View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t01(x01 x01Var, x01 x01Var2) {
        super(x01Var2);
        this.q = x01Var;
        this.p = new Rect();
    }

    @Override // oe4
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                x01 x01Var = (x01) view;
                ArrayList arrayList = x01Var.V;
                if (x01Var.c0 >= 0.5f) {
                    e4a e4aVar = x01Var.m0;
                    if (e4aVar == null || !e4aVar.getBounds().contains((int) f, (int) f2)) {
                        int size = arrayList.size() - 1;
                        while (size >= 0) {
                            w01 w01Var = (w01) arrayList.get(size);
                            float f3 = w01Var.i;
                            RectF rectF = w01Var.a;
                            if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                                Rect bounds = w01Var.d.l.getBounds();
                                if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - an.M(24.0f)))) {
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                size--;
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                hn9 hn9Var = (hn9) view;
                if (Math.abs(f - hn9Var.o0) > an.M(30.0f) || Math.abs(f2 - hn9Var.n0) > an.M(30.0f) || hn9Var.b() || hn9Var.y0) {
                    if (Math.abs(f - hn9Var.p0) > an.M(30.0f) || Math.abs(f2 - hn9Var.n0) > an.M(30.0f) || hn9Var.b() || hn9Var.y0) {
                        if (Math.abs(f - hn9Var.m0) > an.M(60.0f) || Math.abs(f2 - hn9Var.n0) > an.M(60.0f)) {
                        }
                    }
                }
                break;
        }
        return 1;
    }

    @Override // oe4
    public final void h(ArrayList arrayList) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                x01 x01Var = (x01) view;
                ArrayList arrayList2 = x01Var.V;
                if (x01Var.c0 >= 0.5f) {
                    e4a e4aVar = x01Var.m0;
                    if (e4aVar != null && !e4aVar.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        w01 w01Var = (w01) arrayList2.get(i);
                        if (Math.abs(w01Var.i) < 0.4f && !w01Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!w01Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                hn9 hn9Var = (hn9) view;
                if (!hn9Var.b() && !hn9Var.y0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!hn9Var.b() && !hn9Var.y0) {
                    arrayList.add(2);
                    break;
                }
                break;
        }
    }

    @Override // oe4
    public final boolean k(int i, int i2) {
        int i3;
        boolean z;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                x01 x01Var = (x01) view;
                ArrayList arrayList = x01Var.V;
                if (i2 == 16) {
                    if (i == 1) {
                        p01 p01Var = x01Var.a;
                        if (p01Var != null) {
                            p01Var.f();
                        }
                        x01Var.a(false);
                    } else {
                        if (i >= 2000) {
                            i3 = i - 2000;
                            z = true;
                        } else if (i >= 1000) {
                            i3 = i - 1000;
                            z = false;
                        }
                        if (i3 >= 0 && i3 < arrayList.size()) {
                            w01 w01Var = (w01) arrayList.get(i3);
                            p01 p01Var2 = x01Var.a;
                            if (z) {
                                if (p01Var2 != null) {
                                    p01Var2.g(w01Var.c, new x0(this, w01Var, (byte) 12));
                                }
                            } else if (p01Var2 != null) {
                                x01Var.a(false);
                                w01Var.getClass();
                                x01Var.a.e(w01Var.c);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                hn9 hn9Var = (hn9) view;
                if (hn9Var.a != null && !hn9Var.y0 && i2 == 16) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2 && !hn9Var.b()) {
                                hn9Var.d(180.0f);
                                ((lub) hn9Var.a).b();
                            }
                        } else if (hn9Var.b()) {
                            ((lub) hn9Var.a).a();
                        } else if (hn9Var.v0) {
                            hn9Var.v0 = false;
                            hn9Var.D0 = false;
                            hn9Var.z0 = SystemClock.elapsedRealtime();
                            hn9Var.y0 = true;
                            ((lub) hn9Var.a).e(false);
                            hn9Var.invalidate();
                        } else {
                            boolean z2 = hn9Var.s0;
                            gn9 gn9Var = hn9Var.a;
                            if (!z2) {
                                ((lub) gn9Var).d();
                            } else if (((lub) gn9Var).a.Z()) {
                                hn9Var.V = 0L;
                                hn9Var.U = System.currentTimeMillis();
                                hn9Var.E0 = false;
                                ((lub) hn9Var.a).f(new d99(this, (byte) 18), false);
                            }
                        }
                    } else if (!hn9Var.b()) {
                        if (hn9Var.v0 && hn9Var.E0) {
                            hn9Var.D0 = false;
                            hn9Var.K0.f(true, 1.0f);
                            js5 js5Var = ((lub) hn9Var.a).a.X0;
                            js5Var.a.t(qo6.M0(2131744111, null), true, true);
                            js5Var.invalidate();
                            hn9Var.invalidate();
                        } else {
                            ((lub) hn9Var.a).c();
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }

    @Override // oe4
    public final void l(int i, v4 v4Var) {
        int i2;
        boolean z;
        boolean z2;
        byte b = this.o;
        String str = "";
        View view = this.q;
        Rect rect = this.p;
        switch (b) {
            case 0:
                x01 x01Var = (x01) view;
                ArrayList arrayList = x01Var.V;
                v4Var.i("android.widget.Button");
                v4Var.b(s4.e);
                if (i != 1) {
                    if (i < 2000) {
                        if (i < 1000) {
                            rect.set(0, 0, 1, 1);
                            v4Var.h(rect);
                            v4Var.p(false);
                            break;
                        } else {
                            i2 = i - 1000;
                            z = false;
                        }
                    } else {
                        i2 = i - 2000;
                        z = true;
                    }
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        w01 w01Var = (w01) arrayList.get(i2);
                        o01 o01Var = w01Var.c;
                        RectF rectF = w01Var.a;
                        if (o01Var != null && o01Var.b() != null) {
                            str = w01Var.c.b();
                        }
                        if (!z) {
                            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? qo6.M0(2131747382, null) : w50.k(new StringBuilder(qo6.M0(2131747382, null)), ", ", str));
                            break;
                        } else {
                            Rect bounds = w01Var.d.l.getBounds();
                            rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + an.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + an.M(24.0f) + bounds.bottom));
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? qo6.M0(2131751964, null) : w50.k(new StringBuilder(qo6.M0(2131751964, null)), ", ", str));
                            break;
                        }
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.h(rect);
                        v4Var.p(false);
                        break;
                    }
                } else {
                    e4a e4aVar = x01Var.m0;
                    if (e4aVar != null) {
                        rect.set(e4aVar.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(qo6.M0(2131753054, null));
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                hn9 hn9Var = (hn9) view;
                v4Var.i("android.widget.Button");
                if (i == 0) {
                    int M = an.M(22.0f);
                    float f = hn9Var.o0;
                    float f2 = M;
                    float f3 = hn9Var.n0;
                    rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                    v4Var.h(rect);
                    v4Var.j((hn9Var.v0 && hn9Var.E0) ? qo6.M0(2131754841, null) : qo6.M0(2131754908, null));
                    z2 = (hn9Var.y0 || hn9Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 1) {
                    int M2 = an.M(40.0f);
                    float f4 = hn9Var.m0;
                    float f5 = M2;
                    float f6 = hn9Var.n0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    v4Var.j(hn9Var.b() ? qo6.M0(2131745196, null) : hn9Var.v0 ? qo6.M0(2131754749, null) : hn9Var.s0 ? qo6.M0(2131754753, null) : qo6.M0(2131754742, null));
                    accessibilityNodeInfo.setEnabled(!hn9Var.y0);
                    if (!hn9Var.y0) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 2) {
                    int M3 = an.M(22.0f);
                    float f7 = hn9Var.p0;
                    float f8 = M3;
                    float f9 = hn9Var.n0;
                    rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                    v4Var.h(rect);
                    v4Var.j(qo6.M0(2131754747, null));
                    z2 = (hn9Var.y0 || hn9Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else {
                    rect.set(0, 0, 1, 1);
                    v4Var.h(rect);
                    v4Var.p(false);
                    v4Var.j("");
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t01(hn9 hn9Var, hn9 hn9Var2) {
        super(hn9Var2);
        this.q = hn9Var;
        this.p = new Rect();
    }
}

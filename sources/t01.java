// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t01 extends ne4 {
    public final /* synthetic */ byte o = 1;
    public final Rect p;
    public final /* synthetic */ View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t01(x01 x01Var, x01 x01Var2) {
        super(x01Var2);
        this.q = x01Var;
        this.p = new Rect();
    }

    @Override // ne4
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                x01 x01Var = (x01) view;
                ArrayList arrayList = x01Var.V;
                if (x01Var.c0 >= 0.5f) {
                    f3a f3aVar = x01Var.m0;
                    if (f3aVar == null || !f3aVar.getBounds().contains((int) f, (int) f2)) {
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
                im9 im9Var = (im9) view;
                if (Math.abs(f - im9Var.o0) > an.M(30.0f) || Math.abs(f2 - im9Var.n0) > an.M(30.0f) || im9Var.b() || im9Var.y0) {
                    if (Math.abs(f - im9Var.p0) > an.M(30.0f) || Math.abs(f2 - im9Var.n0) > an.M(30.0f) || im9Var.b() || im9Var.y0) {
                        if (Math.abs(f - im9Var.m0) > an.M(60.0f) || Math.abs(f2 - im9Var.n0) > an.M(60.0f)) {
                        }
                    }
                }
                break;
        }
        return 1;
    }

    @Override // ne4
    public final void h(ArrayList arrayList) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                x01 x01Var = (x01) view;
                ArrayList arrayList2 = x01Var.V;
                if (x01Var.c0 >= 0.5f) {
                    f3a f3aVar = x01Var.m0;
                    if (f3aVar != null && !f3aVar.getBounds().isEmpty()) {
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
                im9 im9Var = (im9) view;
                if (!im9Var.b() && !im9Var.y0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!im9Var.b() && !im9Var.y0) {
                    arrayList.add(2);
                    break;
                }
                break;
        }
    }

    @Override // ne4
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
                im9 im9Var = (im9) view;
                if (im9Var.a != null && !im9Var.y0 && i2 == 16) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2 && !im9Var.b()) {
                                im9Var.d(180.0f);
                                ((mtb) im9Var.a).b();
                            }
                        } else if (im9Var.b()) {
                            ((mtb) im9Var.a).a();
                        } else if (im9Var.v0) {
                            im9Var.v0 = false;
                            im9Var.D0 = false;
                            im9Var.z0 = SystemClock.elapsedRealtime();
                            im9Var.y0 = true;
                            ((mtb) im9Var.a).e(false);
                            im9Var.invalidate();
                        } else {
                            boolean z2 = im9Var.s0;
                            hm9 hm9Var = im9Var.a;
                            if (!z2) {
                                ((mtb) hm9Var).d();
                            } else if (((mtb) hm9Var).a.Z()) {
                                im9Var.V = 0L;
                                im9Var.U = System.currentTimeMillis();
                                im9Var.E0 = false;
                                ((mtb) im9Var.a).f(new e89(this, (byte) 18), false);
                            }
                        }
                    } else if (!im9Var.b()) {
                        if (im9Var.v0 && im9Var.E0) {
                            im9Var.D0 = false;
                            im9Var.K0.f(true, 1.0f);
                            hs5 hs5Var = ((mtb) im9Var.a).a.X0;
                            hs5Var.a.t(oo6.M0(2131744111, null), true, true);
                            hs5Var.invalidate();
                            im9Var.invalidate();
                        } else {
                            ((mtb) im9Var.a).c();
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }

    @Override // ne4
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
                            v4Var.j(TextUtils.isEmpty(str) ? oo6.M0(2131747382, null) : w50.k(new StringBuilder(oo6.M0(2131747382, null)), ", ", str));
                            break;
                        } else {
                            Rect bounds = w01Var.d.l.getBounds();
                            rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + an.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + an.M(24.0f) + bounds.bottom));
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? oo6.M0(2131751964, null) : w50.k(new StringBuilder(oo6.M0(2131751964, null)), ", ", str));
                            break;
                        }
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.h(rect);
                        v4Var.p(false);
                        break;
                    }
                } else {
                    f3a f3aVar = x01Var.m0;
                    if (f3aVar != null) {
                        rect.set(f3aVar.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(oo6.M0(2131753054, null));
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                im9 im9Var = (im9) view;
                v4Var.i("android.widget.Button");
                if (i == 0) {
                    int M = an.M(22.0f);
                    float f = im9Var.o0;
                    float f2 = M;
                    float f3 = im9Var.n0;
                    rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                    v4Var.h(rect);
                    v4Var.j((im9Var.v0 && im9Var.E0) ? oo6.M0(2131754841, null) : oo6.M0(2131754908, null));
                    z2 = (im9Var.y0 || im9Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 1) {
                    int M2 = an.M(40.0f);
                    float f4 = im9Var.m0;
                    float f5 = M2;
                    float f6 = im9Var.n0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    v4Var.j(im9Var.b() ? oo6.M0(2131745196, null) : im9Var.v0 ? oo6.M0(2131754749, null) : im9Var.s0 ? oo6.M0(2131754753, null) : oo6.M0(2131754742, null));
                    accessibilityNodeInfo.setEnabled(!im9Var.y0);
                    if (!im9Var.y0) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 2) {
                    int M3 = an.M(22.0f);
                    float f7 = im9Var.p0;
                    float f8 = M3;
                    float f9 = im9Var.n0;
                    rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                    v4Var.h(rect);
                    v4Var.j(oo6.M0(2131754747, null));
                    z2 = (im9Var.y0 || im9Var.b()) ? false : true;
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
    public t01(im9 im9Var, im9 im9Var2) {
        super(im9Var2);
        this.q = im9Var;
        this.p = new Rect();
    }
}

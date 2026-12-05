// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bz0 extends n94 {
    public final /* synthetic */ byte o = 0;
    public final Rect p;
    public final /* synthetic */ View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz0(fz0 fz0Var, fz0 fz0Var2) {
        super(fz0Var2);
        this.q = fz0Var;
        this.p = new Rect();
    }

    @Override // n94
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                fz0 fz0Var = (fz0) view;
                ArrayList arrayList = fz0Var.S;
                if (fz0Var.W >= 0.5f) {
                    fg0 fg0Var = fz0Var.j0;
                    if (fg0Var == null || !fg0Var.getBounds().contains((int) f, (int) f2)) {
                        int size = arrayList.size() - 1;
                        while (size >= 0) {
                            ez0 ez0Var = (ez0) arrayList.get(size);
                            float f3 = ez0Var.i;
                            RectF rectF = ez0Var.a;
                            if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                                Rect bounds = ez0Var.d.l.getBounds();
                                if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - pl.M(24.0f)))) {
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
                lc9 lc9Var = (lc9) view;
                if (Math.abs(f - lc9Var.l0) > pl.M(30.0f) || Math.abs(f2 - lc9Var.k0) > pl.M(30.0f) || lc9Var.b() || lc9Var.v0) {
                    if (Math.abs(f - lc9Var.m0) > pl.M(30.0f) || Math.abs(f2 - lc9Var.k0) > pl.M(30.0f) || lc9Var.b() || lc9Var.v0) {
                        if (Math.abs(f - lc9Var.j0) > pl.M(60.0f) || Math.abs(f2 - lc9Var.k0) > pl.M(60.0f)) {
                        }
                    }
                }
                break;
        }
        return 1;
    }

    @Override // n94
    public final void h(ArrayList arrayList) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                fz0 fz0Var = (fz0) view;
                ArrayList arrayList2 = fz0Var.S;
                if (fz0Var.W >= 0.5f) {
                    fg0 fg0Var = fz0Var.j0;
                    if (fg0Var != null && !fg0Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        ez0 ez0Var = (ez0) arrayList2.get(i);
                        if (Math.abs(ez0Var.i) < 0.4f && !ez0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!ez0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                lc9 lc9Var = (lc9) view;
                if (!lc9Var.b() && !lc9Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!lc9Var.b() && !lc9Var.v0) {
                    arrayList.add(2);
                    break;
                }
                break;
        }
    }

    @Override // n94
    public final boolean k(int i, int i2) {
        int i3;
        boolean z;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                fz0 fz0Var = (fz0) view;
                ArrayList arrayList = fz0Var.S;
                if (i2 == 16) {
                    if (i == 1) {
                        xy0 xy0Var = fz0Var.a;
                        if (xy0Var != null) {
                            xy0Var.f();
                        }
                        fz0Var.a(false);
                    } else {
                        if (i >= 2000) {
                            i3 = i - 2000;
                            z = true;
                        } else if (i >= 1000) {
                            i3 = i - 1000;
                            z = false;
                        }
                        if (i3 >= 0 && i3 < arrayList.size()) {
                            ez0 ez0Var = (ez0) arrayList.get(i3);
                            xy0 xy0Var2 = fz0Var.a;
                            if (z) {
                                if (xy0Var2 != null) {
                                    xy0Var2.g(ez0Var.c, new y0(this, ez0Var, (byte) 10));
                                }
                            } else if (xy0Var2 != null) {
                                fz0Var.a(false);
                                ez0Var.getClass();
                                fz0Var.a.e(ez0Var.c);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                lc9 lc9Var = (lc9) view;
                if (lc9Var.a != null && !lc9Var.v0 && i2 == 16) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2 && !lc9Var.b()) {
                                lc9Var.d(180.0f);
                                ((bib) lc9Var.a).b();
                            }
                        } else if (lc9Var.b()) {
                            ((bib) lc9Var.a).a();
                        } else if (lc9Var.s0) {
                            lc9Var.s0 = false;
                            lc9Var.A0 = false;
                            lc9Var.w0 = SystemClock.elapsedRealtime();
                            lc9Var.v0 = true;
                            ((bib) lc9Var.a).e(false);
                            lc9Var.invalidate();
                        } else {
                            boolean z2 = lc9Var.p0;
                            kc9 kc9Var = lc9Var.a;
                            if (!z2) {
                                ((bib) kc9Var).d();
                            } else if (((bib) kc9Var).a.Z()) {
                                lc9Var.S = 0L;
                                lc9Var.R = System.currentTimeMillis();
                                lc9Var.B0 = false;
                                ((bib) lc9Var.a).f(new l79(this, (byte) 7), false);
                            }
                        }
                    } else if (!lc9Var.b()) {
                        if (lc9Var.s0 && lc9Var.B0) {
                            lc9Var.A0 = false;
                            lc9Var.H0.e(true, 1.0f);
                            kk5 kk5Var = ((bib) lc9Var.a).a.U0;
                            kk5Var.a.t(ag6.M0(2131744256, null), true, true);
                            kk5Var.invalidate();
                            lc9Var.invalidate();
                        } else {
                            ((bib) lc9Var.a).c();
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }

    @Override // n94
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
                fz0 fz0Var = (fz0) view;
                ArrayList arrayList = fz0Var.S;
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
                        ez0 ez0Var = (ez0) arrayList.get(i2);
                        wy0 wy0Var = ez0Var.c;
                        RectF rectF = ez0Var.a;
                        if (wy0Var != null && wy0Var.b() != null) {
                            str = ez0Var.c.b();
                        }
                        if (!z) {
                            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? ag6.M0(2131747491, null) : a10.k(new StringBuilder(ag6.M0(2131747491, null)), ", ", str));
                            break;
                        } else {
                            Rect bounds = ez0Var.d.l.getBounds();
                            rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + pl.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + pl.M(24.0f) + bounds.bottom));
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? ag6.M0(2131751998, null) : a10.k(new StringBuilder(ag6.M0(2131751998, null)), ", ", str));
                            break;
                        }
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.h(rect);
                        v4Var.p(false);
                        break;
                    }
                } else {
                    fg0 fg0Var = fz0Var.j0;
                    if (fg0Var != null) {
                        rect.set(fg0Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(ag6.M0(2131753084, null));
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                lc9 lc9Var = (lc9) view;
                v4Var.i("android.widget.Button");
                if (i == 0) {
                    int M = pl.M(22.0f);
                    float f = lc9Var.l0;
                    float f2 = M;
                    float f3 = lc9Var.k0;
                    rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                    v4Var.h(rect);
                    v4Var.j((lc9Var.s0 && lc9Var.B0) ? ag6.M0(2131754841, null) : ag6.M0(2131754908, null));
                    z2 = (lc9Var.v0 || lc9Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 1) {
                    int M2 = pl.M(40.0f);
                    float f4 = lc9Var.j0;
                    float f5 = M2;
                    float f6 = lc9Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    v4Var.j(lc9Var.b() ? ag6.M0(2131745312, null) : lc9Var.s0 ? ag6.M0(2131754749, null) : lc9Var.p0 ? ag6.M0(2131754753, null) : ag6.M0(2131754742, null));
                    accessibilityNodeInfo.setEnabled(!lc9Var.v0);
                    if (!lc9Var.v0) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 2) {
                    int M3 = pl.M(22.0f);
                    float f7 = lc9Var.m0;
                    float f8 = M3;
                    float f9 = lc9Var.k0;
                    rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                    v4Var.h(rect);
                    v4Var.j(ag6.M0(2131754747, null));
                    z2 = (lc9Var.v0 || lc9Var.b()) ? false : true;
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
    public bz0(lc9 lc9Var, lc9 lc9Var2) {
        super(lc9Var2);
        this.q = lc9Var;
        this.p = new Rect();
    }
}

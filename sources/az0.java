// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class az0 extends n94 {
    public final /* synthetic */ byte o = 1;
    public final Rect p;
    public final /* synthetic */ View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az0(ez0 ez0Var, ez0 ez0Var2) {
        super(ez0Var2);
        this.q = ez0Var;
        this.p = new Rect();
    }

    @Override // n94
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                ez0 ez0Var = (ez0) view;
                ArrayList arrayList = ez0Var.S;
                if (ez0Var.W >= 0.5f) {
                    eg0 eg0Var = ez0Var.j0;
                    if (eg0Var == null || !eg0Var.getBounds().contains((int) f, (int) f2)) {
                        int size = arrayList.size() - 1;
                        while (size >= 0) {
                            dz0 dz0Var = (dz0) arrayList.get(size);
                            float f3 = dz0Var.i;
                            RectF rectF = dz0Var.a;
                            if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                                Rect bounds = dz0Var.d.l.getBounds();
                                if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - ol.M(24.0f)))) {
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
                eb9 eb9Var = (eb9) view;
                if (Math.abs(f - eb9Var.l0) > ol.M(30.0f) || Math.abs(f2 - eb9Var.k0) > ol.M(30.0f) || eb9Var.b() || eb9Var.v0) {
                    if (Math.abs(f - eb9Var.m0) > ol.M(30.0f) || Math.abs(f2 - eb9Var.k0) > ol.M(30.0f) || eb9Var.b() || eb9Var.v0) {
                        if (Math.abs(f - eb9Var.j0) > ol.M(60.0f) || Math.abs(f2 - eb9Var.k0) > ol.M(60.0f)) {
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
                ez0 ez0Var = (ez0) view;
                ArrayList arrayList2 = ez0Var.S;
                if (ez0Var.W >= 0.5f) {
                    eg0 eg0Var = ez0Var.j0;
                    if (eg0Var != null && !eg0Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        dz0 dz0Var = (dz0) arrayList2.get(i);
                        if (Math.abs(dz0Var.i) < 0.4f && !dz0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!dz0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                eb9 eb9Var = (eb9) view;
                if (!eb9Var.b() && !eb9Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!eb9Var.b() && !eb9Var.v0) {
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
                ez0 ez0Var = (ez0) view;
                ArrayList arrayList = ez0Var.S;
                if (i2 == 16) {
                    if (i == 1) {
                        wy0 wy0Var = ez0Var.a;
                        if (wy0Var != null) {
                            wy0Var.f();
                        }
                        ez0Var.a(false);
                    } else {
                        if (i >= 2000) {
                            i3 = i - 2000;
                            z = true;
                        } else if (i >= 1000) {
                            i3 = i - 1000;
                            z = false;
                        }
                        if (i3 >= 0 && i3 < arrayList.size()) {
                            dz0 dz0Var = (dz0) arrayList.get(i3);
                            wy0 wy0Var2 = ez0Var.a;
                            if (z) {
                                if (wy0Var2 != null) {
                                    wy0Var2.g(dz0Var.c, new y0(this, dz0Var, (byte) 10));
                                }
                            } else if (wy0Var2 != null) {
                                ez0Var.a(false);
                                dz0Var.getClass();
                                ez0Var.a.e(dz0Var.c);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                eb9 eb9Var = (eb9) view;
                if (eb9Var.a != null && !eb9Var.v0 && i2 == 16) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2 && !eb9Var.b()) {
                                eb9Var.d(180.0f);
                                ((ogb) eb9Var.a).b();
                            }
                        } else if (eb9Var.b()) {
                            ((ogb) eb9Var.a).a();
                        } else if (eb9Var.s0) {
                            eb9Var.s0 = false;
                            eb9Var.A0 = false;
                            eb9Var.w0 = SystemClock.elapsedRealtime();
                            eb9Var.v0 = true;
                            ((ogb) eb9Var.a).e(false);
                            eb9Var.invalidate();
                        } else {
                            boolean z2 = eb9Var.p0;
                            db9 db9Var = eb9Var.a;
                            if (!z2) {
                                ((ogb) db9Var).d();
                            } else if (((ogb) db9Var).a.Z()) {
                                eb9Var.S = 0L;
                                eb9Var.R = System.currentTimeMillis();
                                eb9Var.B0 = false;
                                ((ogb) eb9Var.a).f(new ua9(this, (byte) 2), false);
                            }
                        }
                    } else if (!eb9Var.b()) {
                        if (eb9Var.s0 && eb9Var.B0) {
                            eb9Var.A0 = false;
                            eb9Var.H0.e(true, 1.0f);
                            bk5 bk5Var = ((ogb) eb9Var.a).a.U0;
                            bk5Var.a.t(pf6.M0(2131744301, null), true, true);
                            bk5Var.invalidate();
                            eb9Var.invalidate();
                        } else {
                            ((ogb) eb9Var.a).c();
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
                ez0 ez0Var = (ez0) view;
                ArrayList arrayList = ez0Var.S;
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
                        dz0 dz0Var = (dz0) arrayList.get(i2);
                        vy0 vy0Var = dz0Var.c;
                        RectF rectF = dz0Var.a;
                        if (vy0Var != null && vy0Var.b() != null) {
                            str = dz0Var.c.b();
                        }
                        if (!z) {
                            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? pf6.M0(2131747531, null) : z00.k(new StringBuilder(pf6.M0(2131747531, null)), ", ", str));
                            break;
                        } else {
                            Rect bounds = dz0Var.d.l.getBounds();
                            rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + ol.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + ol.M(24.0f) + bounds.bottom));
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? pf6.M0(2131751998, null) : z00.k(new StringBuilder(pf6.M0(2131751998, null)), ", ", str));
                            break;
                        }
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.h(rect);
                        v4Var.p(false);
                        break;
                    }
                } else {
                    eg0 eg0Var = ez0Var.j0;
                    if (eg0Var != null) {
                        rect.set(eg0Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(pf6.M0(2131753084, null));
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                eb9 eb9Var = (eb9) view;
                v4Var.i("android.widget.Button");
                if (i == 0) {
                    int M = ol.M(22.0f);
                    float f = eb9Var.l0;
                    float f2 = M;
                    float f3 = eb9Var.k0;
                    rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                    v4Var.h(rect);
                    v4Var.j((eb9Var.s0 && eb9Var.B0) ? pf6.M0(2131754841, null) : pf6.M0(2131754908, null));
                    z2 = (eb9Var.v0 || eb9Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 1) {
                    int M2 = ol.M(40.0f);
                    float f4 = eb9Var.j0;
                    float f5 = M2;
                    float f6 = eb9Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    v4Var.j(eb9Var.b() ? pf6.M0(2131745355, null) : eb9Var.s0 ? pf6.M0(2131754749, null) : eb9Var.p0 ? pf6.M0(2131754753, null) : pf6.M0(2131754742, null));
                    accessibilityNodeInfo.setEnabled(!eb9Var.v0);
                    if (!eb9Var.v0) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 2) {
                    int M3 = ol.M(22.0f);
                    float f7 = eb9Var.m0;
                    float f8 = M3;
                    float f9 = eb9Var.k0;
                    rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                    v4Var.h(rect);
                    v4Var.j(pf6.M0(2131754747, null));
                    z2 = (eb9Var.v0 || eb9Var.b()) ? false : true;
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
    public az0(eb9 eb9Var, eb9 eb9Var2) {
        super(eb9Var2);
        this.q = eb9Var;
        this.p = new Rect();
    }
}

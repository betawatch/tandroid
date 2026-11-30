// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dy0 extends v74 {
    public final /* synthetic */ byte o = 1;
    public final Rect p;
    public final /* synthetic */ View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy0(hy0 hy0Var, hy0 hy0Var2) {
        super(hy0Var2);
        this.q = hy0Var;
        this.p = new Rect();
    }

    @Override // v74
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                hy0 hy0Var = (hy0) view;
                ArrayList arrayList = hy0Var.S;
                if (hy0Var.W >= 0.5f) {
                    hf0 hf0Var = hy0Var.j0;
                    if (hf0Var == null || !hf0Var.getBounds().contains((int) f, (int) f2)) {
                        int size = arrayList.size() - 1;
                        while (size >= 0) {
                            gy0 gy0Var = (gy0) arrayList.get(size);
                            float f3 = gy0Var.i;
                            RectF rectF = gy0Var.a;
                            if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                                Rect bounds = gy0Var.d.l.getBounds();
                                if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - gl.M(24.0f)))) {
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
                c89 c89Var = (c89) view;
                if (Math.abs(f - c89Var.l0) > gl.M(30.0f) || Math.abs(f2 - c89Var.k0) > gl.M(30.0f) || c89Var.b() || c89Var.v0) {
                    if (Math.abs(f - c89Var.m0) > gl.M(30.0f) || Math.abs(f2 - c89Var.k0) > gl.M(30.0f) || c89Var.b() || c89Var.v0) {
                        if (Math.abs(f - c89Var.j0) > gl.M(60.0f) || Math.abs(f2 - c89Var.k0) > gl.M(60.0f)) {
                        }
                    }
                }
                break;
        }
        return 1;
    }

    @Override // v74
    public final void h(ArrayList arrayList) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                hy0 hy0Var = (hy0) view;
                ArrayList arrayList2 = hy0Var.S;
                if (hy0Var.W >= 0.5f) {
                    hf0 hf0Var = hy0Var.j0;
                    if (hf0Var != null && !hf0Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        gy0 gy0Var = (gy0) arrayList2.get(i);
                        if (Math.abs(gy0Var.i) < 0.4f && !gy0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!gy0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                c89 c89Var = (c89) view;
                if (!c89Var.b() && !c89Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!c89Var.b() && !c89Var.v0) {
                    arrayList.add(2);
                    break;
                }
                break;
        }
    }

    @Override // v74
    public final boolean k(int i, int i2) {
        int i3;
        boolean z;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                hy0 hy0Var = (hy0) view;
                ArrayList arrayList = hy0Var.S;
                if (i2 == 16) {
                    if (i == 1) {
                        zx0 zx0Var = hy0Var.a;
                        if (zx0Var != null) {
                            zx0Var.f();
                        }
                        hy0Var.a(false);
                    } else {
                        if (i >= 2000) {
                            i3 = i - 2000;
                            z = true;
                        } else if (i >= 1000) {
                            i3 = i - 1000;
                            z = false;
                        }
                        if (i3 >= 0 && i3 < arrayList.size()) {
                            gy0 gy0Var = (gy0) arrayList.get(i3);
                            zx0 zx0Var2 = hy0Var.a;
                            if (z) {
                                if (zx0Var2 != null) {
                                    zx0Var2.g(gy0Var.c, new y0(this, gy0Var, (byte) 10));
                                }
                            } else if (zx0Var2 != null) {
                                hy0Var.a(false);
                                gy0Var.getClass();
                                hy0Var.a.e(gy0Var.c);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                c89 c89Var = (c89) view;
                if (c89Var.a != null && !c89Var.v0 && i2 == 16) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2 && !c89Var.b()) {
                                c89Var.d(180.0f);
                                ((jdb) c89Var.a).b();
                            }
                        } else if (c89Var.b()) {
                            ((jdb) c89Var.a).a();
                        } else if (c89Var.s0) {
                            c89Var.s0 = false;
                            c89Var.A0 = false;
                            c89Var.w0 = SystemClock.elapsedRealtime();
                            c89Var.v0 = true;
                            ((jdb) c89Var.a).e(false);
                            c89Var.invalidate();
                        } else {
                            boolean z2 = c89Var.p0;
                            b89 b89Var = c89Var.a;
                            if (!z2) {
                                ((jdb) b89Var).d();
                            } else if (((jdb) b89Var).a.Z()) {
                                c89Var.S = 0L;
                                c89Var.R = System.currentTimeMillis();
                                c89Var.B0 = false;
                                ((jdb) c89Var.a).f(new om8(this, (byte) 29), false);
                            }
                        }
                    } else if (!c89Var.b()) {
                        if (c89Var.s0 && c89Var.B0) {
                            c89Var.A0 = false;
                            c89Var.H0.e(true, 1.0f);
                            fh5 fh5Var = ((jdb) c89Var.a).a.U0;
                            fh5Var.a.t(sc6.M0(2131744307, null), true, true);
                            fh5Var.invalidate();
                            c89Var.invalidate();
                        } else {
                            ((jdb) c89Var.a).c();
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }

    @Override // v74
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
                hy0 hy0Var = (hy0) view;
                ArrayList arrayList = hy0Var.S;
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
                        gy0 gy0Var = (gy0) arrayList.get(i2);
                        yx0 yx0Var = gy0Var.c;
                        RectF rectF = gy0Var.a;
                        if (yx0Var != null && yx0Var.b() != null) {
                            str = gy0Var.c.b();
                        }
                        if (!z) {
                            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? sc6.M0(2131747536, null) : b00.k(new StringBuilder(sc6.M0(2131747536, null)), ", ", str));
                            break;
                        } else {
                            Rect bounds = gy0Var.d.l.getBounds();
                            rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + gl.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + gl.M(24.0f) + bounds.bottom));
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? sc6.M0(2131751998, null) : b00.k(new StringBuilder(sc6.M0(2131751998, null)), ", ", str));
                            break;
                        }
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.h(rect);
                        v4Var.p(false);
                        break;
                    }
                } else {
                    hf0 hf0Var = hy0Var.j0;
                    if (hf0Var != null) {
                        rect.set(hf0Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(sc6.M0(2131753084, null));
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                c89 c89Var = (c89) view;
                v4Var.i("android.widget.Button");
                if (i == 0) {
                    int M = gl.M(22.0f);
                    float f = c89Var.l0;
                    float f2 = M;
                    float f3 = c89Var.k0;
                    rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                    v4Var.h(rect);
                    v4Var.j((c89Var.s0 && c89Var.B0) ? sc6.M0(2131754841, null) : sc6.M0(2131754908, null));
                    z2 = (c89Var.v0 || c89Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 1) {
                    int M2 = gl.M(40.0f);
                    float f4 = c89Var.j0;
                    float f5 = M2;
                    float f6 = c89Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    v4Var.j(c89Var.b() ? sc6.M0(2131745360, null) : c89Var.s0 ? sc6.M0(2131754749, null) : c89Var.p0 ? sc6.M0(2131754753, null) : sc6.M0(2131754742, null));
                    accessibilityNodeInfo.setEnabled(!c89Var.v0);
                    if (!c89Var.v0) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 2) {
                    int M3 = gl.M(22.0f);
                    float f7 = c89Var.m0;
                    float f8 = M3;
                    float f9 = c89Var.k0;
                    rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                    v4Var.h(rect);
                    v4Var.j(sc6.M0(2131754747, null));
                    z2 = (c89Var.v0 || c89Var.b()) ? false : true;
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
    public dy0(c89 c89Var, c89 c89Var2) {
        super(c89Var2);
        this.q = c89Var;
        this.p = new Rect();
    }
}

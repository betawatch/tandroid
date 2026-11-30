// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dy0 extends x74 {
    public final /* synthetic */ byte o = 0;
    public final Rect p;
    public final /* synthetic */ View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy0(hy0 hy0Var, hy0 hy0Var2) {
        super(hy0Var2);
        this.q = hy0Var;
        this.p = new Rect();
    }

    @Override // x74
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
                                if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - hl.M(24.0f)))) {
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
                i99 i99Var = (i99) view;
                if (Math.abs(f - i99Var.l0) > hl.M(30.0f) || Math.abs(f2 - i99Var.k0) > hl.M(30.0f) || i99Var.b() || i99Var.v0) {
                    if (Math.abs(f - i99Var.m0) > hl.M(30.0f) || Math.abs(f2 - i99Var.k0) > hl.M(30.0f) || i99Var.b() || i99Var.v0) {
                        if (Math.abs(f - i99Var.j0) > hl.M(60.0f) || Math.abs(f2 - i99Var.k0) > hl.M(60.0f)) {
                        }
                    }
                }
                break;
        }
        return 1;
    }

    @Override // x74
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
                i99 i99Var = (i99) view;
                if (!i99Var.b() && !i99Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!i99Var.b() && !i99Var.v0) {
                    arrayList.add(2);
                    break;
                }
                break;
        }
    }

    @Override // x74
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
                i99 i99Var = (i99) view;
                if (i99Var.a != null && !i99Var.v0 && i2 == 16) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2 && !i99Var.b()) {
                                i99Var.d(180.0f);
                                ((qeb) i99Var.a).b();
                            }
                        } else if (i99Var.b()) {
                            ((qeb) i99Var.a).a();
                        } else if (i99Var.s0) {
                            i99Var.s0 = false;
                            i99Var.A0 = false;
                            i99Var.w0 = SystemClock.elapsedRealtime();
                            i99Var.v0 = true;
                            ((qeb) i99Var.a).e(false);
                            i99Var.invalidate();
                        } else {
                            boolean z2 = i99Var.p0;
                            h99 h99Var = i99Var.a;
                            if (!z2) {
                                ((qeb) h99Var).d();
                            } else if (((qeb) h99Var).a.Z()) {
                                i99Var.S = 0L;
                                i99Var.R = System.currentTimeMillis();
                                i99Var.B0 = false;
                                ((qeb) i99Var.a).f(new hk8(this, (byte) 29), false);
                            }
                        }
                    } else if (!i99Var.b()) {
                        if (i99Var.s0 && i99Var.B0) {
                            i99Var.A0 = false;
                            i99Var.H0.e(true, 1.0f);
                            ji5 ji5Var = ((qeb) i99Var.a).a.U0;
                            ji5Var.a.t(xd6.M0(2131744307, null), true, true);
                            ji5Var.invalidate();
                            i99Var.invalidate();
                        } else {
                            ((qeb) i99Var.a).c();
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }

    @Override // x74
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
                            v4Var.j(TextUtils.isEmpty(str) ? xd6.M0(2131747536, null) : b00.k(new StringBuilder(xd6.M0(2131747536, null)), ", ", str));
                            break;
                        } else {
                            Rect bounds = gy0Var.d.l.getBounds();
                            rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + hl.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + hl.M(24.0f) + bounds.bottom));
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? xd6.M0(2131751998, null) : b00.k(new StringBuilder(xd6.M0(2131751998, null)), ", ", str));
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
                    v4Var.j(xd6.M0(2131753084, null));
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                i99 i99Var = (i99) view;
                v4Var.i("android.widget.Button");
                if (i == 0) {
                    int M = hl.M(22.0f);
                    float f = i99Var.l0;
                    float f2 = M;
                    float f3 = i99Var.k0;
                    rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                    v4Var.h(rect);
                    v4Var.j((i99Var.s0 && i99Var.B0) ? xd6.M0(2131754841, null) : xd6.M0(2131754908, null));
                    z2 = (i99Var.v0 || i99Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 1) {
                    int M2 = hl.M(40.0f);
                    float f4 = i99Var.j0;
                    float f5 = M2;
                    float f6 = i99Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    v4Var.j(i99Var.b() ? xd6.M0(2131745360, null) : i99Var.s0 ? xd6.M0(2131754749, null) : i99Var.p0 ? xd6.M0(2131754753, null) : xd6.M0(2131754742, null));
                    accessibilityNodeInfo.setEnabled(!i99Var.v0);
                    if (!i99Var.v0) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 2) {
                    int M3 = hl.M(22.0f);
                    float f7 = i99Var.m0;
                    float f8 = M3;
                    float f9 = i99Var.k0;
                    rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                    v4Var.h(rect);
                    v4Var.j(xd6.M0(2131754747, null));
                    z2 = (i99Var.v0 || i99Var.b()) ? false : true;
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
    public dy0(i99 i99Var, i99 i99Var2) {
        super(i99Var2);
        this.q = i99Var;
        this.p = new Rect();
    }
}

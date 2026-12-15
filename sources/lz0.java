// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lz0 extends ia4 {
    public final /* synthetic */ byte o = 0;
    public final Rect p;
    public final /* synthetic */ View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz0(pz0 pz0Var, pz0 pz0Var2) {
        super(pz0Var2);
        this.q = pz0Var;
        this.p = new Rect();
    }

    @Override // ia4
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                pz0 pz0Var = (pz0) view;
                ArrayList arrayList = pz0Var.S;
                if (pz0Var.W >= 0.5f) {
                    tv9 tv9Var = pz0Var.j0;
                    if (tv9Var == null || !tv9Var.getBounds().contains((int) f, (int) f2)) {
                        int size = arrayList.size() - 1;
                        while (size >= 0) {
                            oz0 oz0Var = (oz0) arrayList.get(size);
                            float f3 = oz0Var.i;
                            RectF rectF = oz0Var.a;
                            if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                                Rect bounds = oz0Var.d.l.getBounds();
                                if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - bm.M(24.0f)))) {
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
                se9 se9Var = (se9) view;
                if (Math.abs(f - se9Var.l0) > bm.M(30.0f) || Math.abs(f2 - se9Var.k0) > bm.M(30.0f) || se9Var.b() || se9Var.v0) {
                    if (Math.abs(f - se9Var.m0) > bm.M(30.0f) || Math.abs(f2 - se9Var.k0) > bm.M(30.0f) || se9Var.b() || se9Var.v0) {
                        if (Math.abs(f - se9Var.j0) > bm.M(60.0f) || Math.abs(f2 - se9Var.k0) > bm.M(60.0f)) {
                        }
                    }
                }
                break;
        }
        return 1;
    }

    @Override // ia4
    public final void h(ArrayList arrayList) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                pz0 pz0Var = (pz0) view;
                ArrayList arrayList2 = pz0Var.S;
                if (pz0Var.W >= 0.5f) {
                    tv9 tv9Var = pz0Var.j0;
                    if (tv9Var != null && !tv9Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        oz0 oz0Var = (oz0) arrayList2.get(i);
                        if (Math.abs(oz0Var.i) < 0.4f && !oz0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!oz0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                se9 se9Var = (se9) view;
                if (!se9Var.b() && !se9Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!se9Var.b() && !se9Var.v0) {
                    arrayList.add(2);
                    break;
                }
                break;
        }
    }

    @Override // ia4
    public final boolean k(int i, int i2) {
        int i3;
        boolean z;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                pz0 pz0Var = (pz0) view;
                ArrayList arrayList = pz0Var.S;
                if (i2 == 16) {
                    if (i == 1) {
                        hz0 hz0Var = pz0Var.a;
                        if (hz0Var != null) {
                            hz0Var.f();
                        }
                        pz0Var.a(false);
                    } else {
                        if (i >= 2000) {
                            i3 = i - 2000;
                            z = true;
                        } else if (i >= 1000) {
                            i3 = i - 1000;
                            z = false;
                        }
                        if (i3 >= 0 && i3 < arrayList.size()) {
                            oz0 oz0Var = (oz0) arrayList.get(i3);
                            hz0 hz0Var2 = pz0Var.a;
                            if (z) {
                                if (hz0Var2 != null) {
                                    hz0Var2.g(oz0Var.c, new y0(this, oz0Var, (byte) 11));
                                }
                            } else if (hz0Var2 != null) {
                                pz0Var.a(false);
                                oz0Var.getClass();
                                pz0Var.a.e(oz0Var.c);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                se9 se9Var = (se9) view;
                if (se9Var.a != null && !se9Var.v0 && i2 == 16) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2 && !se9Var.b()) {
                                se9Var.d(180.0f);
                                ((nkb) se9Var.a).b();
                            }
                        } else if (se9Var.b()) {
                            ((nkb) se9Var.a).a();
                        } else if (se9Var.s0) {
                            se9Var.s0 = false;
                            se9Var.A0 = false;
                            se9Var.w0 = SystemClock.elapsedRealtime();
                            se9Var.v0 = true;
                            ((nkb) se9Var.a).e(false);
                            se9Var.invalidate();
                        } else {
                            boolean z2 = se9Var.p0;
                            re9 re9Var = se9Var.a;
                            if (!z2) {
                                ((nkb) re9Var).d();
                            } else if (((nkb) re9Var).a.Z()) {
                                se9Var.S = 0L;
                                se9Var.R = System.currentTimeMillis();
                                se9Var.B0 = false;
                                ((nkb) se9Var.a).f(new f49(this, (byte) 12), false);
                            }
                        }
                    } else if (!se9Var.b()) {
                        if (se9Var.s0 && se9Var.B0) {
                            se9Var.A0 = false;
                            se9Var.H0.e(true, 1.0f);
                            om5 om5Var = ((nkb) se9Var.a).a.U0;
                            om5Var.a.t(fi6.M0(2131744218, null), true, true);
                            om5Var.invalidate();
                            se9Var.invalidate();
                        } else {
                            ((nkb) se9Var.a).c();
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }

    @Override // ia4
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
                pz0 pz0Var = (pz0) view;
                ArrayList arrayList = pz0Var.S;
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
                        oz0 oz0Var = (oz0) arrayList.get(i2);
                        gz0 gz0Var = oz0Var.c;
                        RectF rectF = oz0Var.a;
                        if (gz0Var != null && gz0Var.b() != null) {
                            str = oz0Var.c.b();
                        }
                        if (!z) {
                            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? fi6.M0(2131747459, null) : o40.l(new StringBuilder(fi6.M0(2131747459, null)), ", ", str));
                            break;
                        } else {
                            Rect bounds = oz0Var.d.l.getBounds();
                            rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + bm.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + bm.M(24.0f) + bounds.bottom));
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? fi6.M0(2131752000, null) : o40.l(new StringBuilder(fi6.M0(2131752000, null)), ", ", str));
                            break;
                        }
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.h(rect);
                        v4Var.p(false);
                        break;
                    }
                } else {
                    tv9 tv9Var = pz0Var.j0;
                    if (tv9Var != null) {
                        rect.set(tv9Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(fi6.M0(2131753086, null));
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                se9 se9Var = (se9) view;
                v4Var.i("android.widget.Button");
                if (i == 0) {
                    int M = bm.M(22.0f);
                    float f = se9Var.l0;
                    float f2 = M;
                    float f3 = se9Var.k0;
                    rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                    v4Var.h(rect);
                    v4Var.j((se9Var.s0 && se9Var.B0) ? fi6.M0(2131754841, null) : fi6.M0(2131754908, null));
                    z2 = (se9Var.v0 || se9Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 1) {
                    int M2 = bm.M(40.0f);
                    float f4 = se9Var.j0;
                    float f5 = M2;
                    float f6 = se9Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    v4Var.j(se9Var.b() ? fi6.M0(2131745274, null) : se9Var.s0 ? fi6.M0(2131754749, null) : se9Var.p0 ? fi6.M0(2131754753, null) : fi6.M0(2131754742, null));
                    accessibilityNodeInfo.setEnabled(!se9Var.v0);
                    if (!se9Var.v0) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 2) {
                    int M3 = bm.M(22.0f);
                    float f7 = se9Var.m0;
                    float f8 = M3;
                    float f9 = se9Var.k0;
                    rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                    v4Var.h(rect);
                    v4Var.j(fi6.M0(2131754747, null));
                    z2 = (se9Var.v0 || se9Var.b()) ? false : true;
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
    public lz0(se9 se9Var, se9 se9Var2) {
        super(se9Var2);
        this.q = se9Var;
        this.p = new Rect();
    }
}

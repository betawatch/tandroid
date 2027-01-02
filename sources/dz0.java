// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dz0 extends h74 {
    public final /* synthetic */ byte o = 0;
    public final Rect p;
    public final /* synthetic */ View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz0(kqe kqeVar, kqe kqeVar2) {
        super(kqeVar2);
        this.q = kqeVar;
        this.p = new Rect();
    }

    @Override // h74
    public final int g(float f, float f2) {
        int i;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                hz0 hz0Var = (hz0) view;
                ArrayList arrayList = hz0Var.V;
                if (hz0Var.c0 >= 0.5f) {
                    km9 km9Var = hz0Var.m0;
                    if (km9Var != null && km9Var.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        gz0 gz0Var = (gz0) arrayList.get(size);
                        float f3 = gz0Var.i;
                        RectF rectF = gz0Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = gz0Var.d.l.getBounds();
                            return (bounds.isEmpty() || !bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - ((float) pm.M(24.0f))))) ? size + 1000 : size + 2000;
                        }
                    }
                }
                return -1;
            case 1:
                u69 u69Var = (u69) view;
                if (Math.abs(f - u69Var.o0) <= pm.M(30.0f) && Math.abs(f2 - u69Var.n0) <= pm.M(30.0f) && !u69Var.b() && !u69Var.y0) {
                    return 0;
                }
                if (Math.abs(f - u69Var.p0) <= pm.M(30.0f) && Math.abs(f2 - u69Var.n0) <= pm.M(30.0f) && !u69Var.b() && !u69Var.y0) {
                    return 2;
                }
                if (Math.abs(f - u69Var.m0) > pm.M(60.0f) || Math.abs(f2 - u69Var.n0) > pm.M(60.0f)) {
                    return TLObject.FLAG_31;
                }
                return 1;
            default:
                kqe kqeVar = (kqe) view;
                int childCount = kqeVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    eqe e = kqeVar.e(i2);
                    if (e.k > 0 && (i = e.l) > 0) {
                        if (f >= e.p && f < r6 + r4) {
                            if (f2 >= e.q && f2 < r3 + i) {
                                return i2;
                            }
                        }
                    }
                }
                return TLObject.FLAG_31;
        }
    }

    @Override // h74
    public final void h(ArrayList arrayList) {
        byte b = this.o;
        View view = this.q;
        int i = 0;
        switch (b) {
            case 0:
                hz0 hz0Var = (hz0) view;
                ArrayList arrayList2 = hz0Var.V;
                if (hz0Var.c0 >= 0.5f) {
                    km9 km9Var = hz0Var.m0;
                    if (km9Var != null && !km9Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    while (i < arrayList2.size()) {
                        gz0 gz0Var = (gz0) arrayList2.get(i);
                        if (Math.abs(gz0Var.i) < 0.4f && !gz0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!gz0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 1:
                u69 u69Var = (u69) view;
                if (!u69Var.b() && !u69Var.y0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!u69Var.b() && !u69Var.y0) {
                    arrayList.add(2);
                    break;
                }
                break;
            default:
                kqe kqeVar = (kqe) view;
                int childCount = kqeVar.getChildCount();
                while (i < childCount) {
                    eqe e = kqeVar.e(i);
                    if (e.k > 0 && e.l > 0) {
                        arrayList.add(Integer.valueOf(i));
                    }
                    i++;
                }
                break;
        }
    }

    @Override // h74
    public final boolean k(int i, int i2) {
        int i3;
        boolean z;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                hz0 hz0Var = (hz0) view;
                ArrayList arrayList = hz0Var.V;
                if (i2 == 16) {
                    if (i != 1) {
                        if (i >= 2000) {
                            i3 = i - 2000;
                            z = true;
                        } else if (i >= 1000) {
                            i3 = i - 1000;
                            z = false;
                        }
                        if (i3 >= 0 && i3 < arrayList.size()) {
                            gz0 gz0Var = (gz0) arrayList.get(i3);
                            yy0 yy0Var = hz0Var.a;
                            if (!z) {
                                if (yy0Var != null) {
                                    hz0Var.a(false);
                                    gz0Var.getClass();
                                    hz0Var.a.e(gz0Var.c);
                                    break;
                                }
                            } else if (yy0Var != null) {
                                yy0Var.g(gz0Var.c, new x0(this, gz0Var, (byte) 12));
                                break;
                            }
                        }
                    } else {
                        yy0 yy0Var2 = hz0Var.a;
                        if (yy0Var2 != null) {
                            yy0Var2.f();
                        }
                        hz0Var.a(false);
                        break;
                    }
                }
                break;
            case 1:
                u69 u69Var = (u69) view;
                if (u69Var.a != null && !u69Var.y0 && i2 == 16) {
                    if (i == 0) {
                        if (!u69Var.b()) {
                            if (!u69Var.v0 || !u69Var.E0) {
                                ((f8b) u69Var.a).c();
                                break;
                            } else {
                                u69Var.D0 = false;
                                u69Var.K0.f(true, 1.0f);
                                uh5 uh5Var = ((f8b) u69Var.a).a.X0;
                                uh5Var.a.t(md6.M0(2131744040, null), true, true);
                                uh5Var.invalidate();
                                u69Var.invalidate();
                                break;
                            }
                        }
                    } else if (i == 1) {
                        if (!u69Var.b()) {
                            if (!u69Var.v0) {
                                boolean z2 = u69Var.s0;
                                t69 t69Var = u69Var.a;
                                if (!z2) {
                                    ((f8b) t69Var).d();
                                    break;
                                } else if (((f8b) t69Var).a.Z()) {
                                    u69Var.V = 0L;
                                    u69Var.U = System.currentTimeMillis();
                                    u69Var.E0 = false;
                                    ((f8b) u69Var.a).f(new xs8(this, (byte) 19), false);
                                    break;
                                }
                            } else {
                                u69Var.v0 = false;
                                u69Var.D0 = false;
                                u69Var.z0 = SystemClock.elapsedRealtime();
                                u69Var.y0 = true;
                                ((f8b) u69Var.a).e(false);
                                u69Var.invalidate();
                                break;
                            }
                        } else {
                            ((f8b) u69Var.a).a();
                            break;
                        }
                    } else if (i == 2 && !u69Var.b()) {
                        u69Var.d(180.0f);
                        ((f8b) u69Var.a).b();
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // h74
    public final void l(int i, x4 x4Var) {
        int i2;
        boolean z;
        boolean z2;
        byte b = this.o;
        String str = "";
        Rect rect = this.p;
        View view = this.q;
        switch (b) {
            case 0:
                hz0 hz0Var = (hz0) view;
                ArrayList arrayList = hz0Var.V;
                x4Var.i("android.widget.Button");
                x4Var.b(u4.e);
                if (i != 1) {
                    if (i < 2000) {
                        if (i < 1000) {
                            rect.set(0, 0, 1, 1);
                            x4Var.h(rect);
                            x4Var.p(false);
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
                        gz0 gz0Var = (gz0) arrayList.get(i2);
                        xy0 xy0Var = gz0Var.c;
                        RectF rectF = gz0Var.a;
                        if (xy0Var != null && xy0Var.b() != null) {
                            str = gz0Var.c.b();
                        }
                        if (!z) {
                            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                            x4Var.h(rect);
                            x4Var.j(TextUtils.isEmpty(str) ? md6.M0(2131747349, null) : b50.k(new StringBuilder(md6.M0(2131747349, null)), ", ", str));
                            break;
                        } else {
                            Rect bounds = gz0Var.d.l.getBounds();
                            rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + pm.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + pm.M(24.0f) + bounds.bottom));
                            x4Var.h(rect);
                            x4Var.j(TextUtils.isEmpty(str) ? md6.M0(2131751964, null) : b50.k(new StringBuilder(md6.M0(2131751964, null)), ", ", str));
                            break;
                        }
                    } else {
                        rect.set(0, 0, 1, 1);
                        x4Var.h(rect);
                        x4Var.p(false);
                        break;
                    }
                } else {
                    km9 km9Var = hz0Var.m0;
                    if (km9Var != null) {
                        rect.set(km9Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        x4Var.p(false);
                    }
                    x4Var.h(rect);
                    x4Var.j(md6.M0(2131753054, null));
                    break;
                }
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo = x4Var.a;
                u69 u69Var = (u69) view;
                x4Var.i("android.widget.Button");
                if (i == 0) {
                    int M = pm.M(22.0f);
                    float f = u69Var.o0;
                    float f2 = M;
                    float f3 = u69Var.n0;
                    rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                    x4Var.h(rect);
                    x4Var.j((u69Var.v0 && u69Var.E0) ? md6.M0(2131754841, null) : md6.M0(2131754908, null));
                    z2 = (u69Var.y0 || u69Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        x4Var.b(u4.e);
                        break;
                    }
                } else if (i == 1) {
                    int M2 = pm.M(40.0f);
                    float f4 = u69Var.m0;
                    float f5 = M2;
                    float f6 = u69Var.n0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    x4Var.h(rect);
                    x4Var.j(u69Var.b() ? md6.M0(2131745163, null) : u69Var.v0 ? md6.M0(2131754749, null) : u69Var.s0 ? md6.M0(2131754753, null) : md6.M0(2131754742, null));
                    accessibilityNodeInfo.setEnabled(!u69Var.y0);
                    if (!u69Var.y0) {
                        x4Var.b(u4.e);
                        break;
                    }
                } else if (i == 2) {
                    int M3 = pm.M(22.0f);
                    float f7 = u69Var.p0;
                    float f8 = M3;
                    float f9 = u69Var.n0;
                    rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                    x4Var.h(rect);
                    x4Var.j(md6.M0(2131754747, null));
                    z2 = (u69Var.y0 || u69Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        x4Var.b(u4.e);
                        break;
                    }
                } else {
                    rect.set(0, 0, 1, 1);
                    x4Var.h(rect);
                    x4Var.p(false);
                    x4Var.j("");
                    break;
                }
                break;
            default:
                kqe kqeVar = (kqe) view;
                if (i >= 0 && i < kqeVar.getChildCount()) {
                    eqe e = kqeVar.e(i);
                    int i3 = e.p;
                    int i4 = e.q;
                    rect.set(i3, i4, e.k + i3, e.l + i4);
                    x4Var.h(rect);
                    x4Var.i("android.widget.TextView");
                    x4Var.a.setEnabled(true);
                    dqe dqeVar = e.b;
                    CharSequence text = dqeVar != null ? dqeVar.getText() : null;
                    if (text == null || text.length() == 0) {
                        text = " ";
                    }
                    x4Var.o(text);
                    dlc dlcVar = e.c;
                    if (dlcVar != null && dlcVar.header) {
                        x4Var.k(true);
                        break;
                    }
                } else {
                    rect.set(0, 0, 1, 1);
                    x4Var.h(rect);
                    x4Var.p(false);
                    x4Var.j("");
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz0(hz0 hz0Var, hz0 hz0Var2) {
        super(hz0Var2);
        this.q = hz0Var;
        this.p = new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz0(u69 u69Var, u69 u69Var2) {
        super(u69Var2);
        this.q = u69Var;
        this.p = new Rect();
    }
}

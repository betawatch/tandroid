// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tz0 extends za4 {
    public final /* synthetic */ byte o = 1;
    public final Rect p;
    public final /* synthetic */ View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz0(gee geeVar, gee geeVar2) {
        super(geeVar2);
        this.q = geeVar;
        this.p = new Rect();
    }

    @Override // za4
    public final int g(float f, float f2) {
        int i;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                xz0 xz0Var = (xz0) view;
                ArrayList arrayList = xz0Var.V;
                if (xz0Var.c0 >= 0.5f) {
                    wu9 wu9Var = xz0Var.m0;
                    if (wu9Var != null && wu9Var.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        wz0 wz0Var = (wz0) arrayList.get(size);
                        float f3 = wz0Var.i;
                        RectF rectF = wz0Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = wz0Var.d.l.getBounds();
                            return (bounds.isEmpty() || !bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - ((float) nm.M(24.0f))))) ? size + 1000 : size + 2000;
                        }
                    }
                }
                return -1;
            case 1:
                de9 de9Var = (de9) view;
                if (Math.abs(f - de9Var.o0) <= nm.M(30.0f) && Math.abs(f2 - de9Var.n0) <= nm.M(30.0f) && !de9Var.b() && !de9Var.y0) {
                    return 0;
                }
                if (Math.abs(f - de9Var.p0) <= nm.M(30.0f) && Math.abs(f2 - de9Var.n0) <= nm.M(30.0f) && !de9Var.b() && !de9Var.y0) {
                    return 2;
                }
                if (Math.abs(f - de9Var.m0) > nm.M(60.0f) || Math.abs(f2 - de9Var.n0) > nm.M(60.0f)) {
                    return TLObject.FLAG_31;
                }
                return 1;
            default:
                gee geeVar = (gee) view;
                int childCount = geeVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    aee e = geeVar.e(i2);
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

    @Override // za4
    public final void h(ArrayList arrayList) {
        byte b = this.o;
        View view = this.q;
        int i = 0;
        switch (b) {
            case 0:
                xz0 xz0Var = (xz0) view;
                ArrayList arrayList2 = xz0Var.V;
                if (xz0Var.c0 >= 0.5f) {
                    wu9 wu9Var = xz0Var.m0;
                    if (wu9Var != null && !wu9Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    while (i < arrayList2.size()) {
                        wz0 wz0Var = (wz0) arrayList2.get(i);
                        if (Math.abs(wz0Var.i) < 0.4f && !wz0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!wz0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 1:
                de9 de9Var = (de9) view;
                if (!de9Var.b() && !de9Var.y0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!de9Var.b() && !de9Var.y0) {
                    arrayList.add(2);
                    break;
                }
                break;
            default:
                gee geeVar = (gee) view;
                int childCount = geeVar.getChildCount();
                while (i < childCount) {
                    aee e = geeVar.e(i);
                    if (e.k > 0 && e.l > 0) {
                        arrayList.add(Integer.valueOf(i));
                    }
                    i++;
                }
                break;
        }
    }

    @Override // za4
    public final boolean k(int i, int i2) {
        int i3;
        boolean z;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                xz0 xz0Var = (xz0) view;
                ArrayList arrayList = xz0Var.V;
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
                            wz0 wz0Var = (wz0) arrayList.get(i3);
                            oz0 oz0Var = xz0Var.a;
                            if (!z) {
                                if (oz0Var != null) {
                                    xz0Var.a(false);
                                    wz0Var.getClass();
                                    xz0Var.a.e(wz0Var.c);
                                    break;
                                }
                            } else if (oz0Var != null) {
                                oz0Var.g(wz0Var.c, new x0(this, wz0Var, (byte) 12));
                                break;
                            }
                        }
                    } else {
                        oz0 oz0Var2 = xz0Var.a;
                        if (oz0Var2 != null) {
                            oz0Var2.f();
                        }
                        xz0Var.a(false);
                        break;
                    }
                }
                break;
            case 1:
                de9 de9Var = (de9) view;
                if (de9Var.a != null && !de9Var.y0 && i2 == 16) {
                    if (i == 0) {
                        if (!de9Var.b()) {
                            if (!de9Var.v0 || !de9Var.E0) {
                                ((xib) de9Var.a).c();
                                break;
                            } else {
                                de9Var.D0 = false;
                                de9Var.K0.f(true, 1.0f);
                                um5 um5Var = ((xib) de9Var.a).a.X0;
                                um5Var.a.t(ki6.M0(2131744111, null), true, true);
                                um5Var.invalidate();
                                de9Var.invalidate();
                                break;
                            }
                        }
                    } else if (i == 1) {
                        if (!de9Var.b()) {
                            if (!de9Var.v0) {
                                boolean z2 = de9Var.s0;
                                ce9 ce9Var = de9Var.a;
                                if (!z2) {
                                    ((xib) ce9Var).d();
                                    break;
                                } else if (((xib) ce9Var).a.Z()) {
                                    de9Var.V = 0L;
                                    de9Var.U = System.currentTimeMillis();
                                    de9Var.E0 = false;
                                    ((xib) de9Var.a).f(new qy8(this, (byte) 21), false);
                                    break;
                                }
                            } else {
                                de9Var.v0 = false;
                                de9Var.D0 = false;
                                de9Var.z0 = SystemClock.elapsedRealtime();
                                de9Var.y0 = true;
                                ((xib) de9Var.a).e(false);
                                de9Var.invalidate();
                                break;
                            }
                        } else {
                            ((xib) de9Var.a).a();
                            break;
                        }
                    } else if (i == 2 && !de9Var.b()) {
                        de9Var.d(180.0f);
                        ((xib) de9Var.a).b();
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // za4
    public final void l(int i, v4 v4Var) {
        int i2;
        boolean z;
        boolean z2;
        byte b = this.o;
        String str = "";
        Rect rect = this.p;
        View view = this.q;
        switch (b) {
            case 0:
                xz0 xz0Var = (xz0) view;
                ArrayList arrayList = xz0Var.V;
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
                        wz0 wz0Var = (wz0) arrayList.get(i2);
                        nz0 nz0Var = wz0Var.c;
                        RectF rectF = wz0Var.a;
                        if (nz0Var != null && nz0Var.b() != null) {
                            str = wz0Var.c.b();
                        }
                        if (!z) {
                            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? ki6.M0(2131747382, null) : h50.k(new StringBuilder(ki6.M0(2131747382, null)), ", ", str));
                            break;
                        } else {
                            Rect bounds = wz0Var.d.l.getBounds();
                            rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + nm.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + nm.M(24.0f) + bounds.bottom));
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? ki6.M0(2131751964, null) : h50.k(new StringBuilder(ki6.M0(2131751964, null)), ", ", str));
                            break;
                        }
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.h(rect);
                        v4Var.p(false);
                        break;
                    }
                } else {
                    wu9 wu9Var = xz0Var.m0;
                    if (wu9Var != null) {
                        rect.set(wu9Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(ki6.M0(2131753054, null));
                    break;
                }
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                de9 de9Var = (de9) view;
                v4Var.i("android.widget.Button");
                if (i == 0) {
                    int M = nm.M(22.0f);
                    float f = de9Var.o0;
                    float f2 = M;
                    float f3 = de9Var.n0;
                    rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                    v4Var.h(rect);
                    v4Var.j((de9Var.v0 && de9Var.E0) ? ki6.M0(2131754841, null) : ki6.M0(2131754908, null));
                    z2 = (de9Var.y0 || de9Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 1) {
                    int M2 = nm.M(40.0f);
                    float f4 = de9Var.m0;
                    float f5 = M2;
                    float f6 = de9Var.n0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    v4Var.j(de9Var.b() ? ki6.M0(2131745196, null) : de9Var.v0 ? ki6.M0(2131754749, null) : de9Var.s0 ? ki6.M0(2131754753, null) : ki6.M0(2131754742, null));
                    accessibilityNodeInfo.setEnabled(!de9Var.y0);
                    if (!de9Var.y0) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 2) {
                    int M3 = nm.M(22.0f);
                    float f7 = de9Var.p0;
                    float f8 = M3;
                    float f9 = de9Var.n0;
                    rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                    v4Var.h(rect);
                    v4Var.j(ki6.M0(2131754747, null));
                    z2 = (de9Var.y0 || de9Var.b()) ? false : true;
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
            default:
                gee geeVar = (gee) view;
                if (i >= 0 && i < geeVar.getChildCount()) {
                    aee e = geeVar.e(i);
                    int i3 = e.p;
                    int i4 = e.q;
                    rect.set(i3, i4, e.k + i3, e.l + i4);
                    v4Var.h(rect);
                    v4Var.i("android.widget.TextView");
                    v4Var.a.setEnabled(true);
                    zde zdeVar = e.b;
                    CharSequence text = zdeVar != null ? zdeVar.getText() : null;
                    if (text == null || text.length() == 0) {
                        text = " ";
                    }
                    v4Var.o(text);
                    qhc qhcVar = e.c;
                    if (qhcVar != null && qhcVar.header) {
                        v4Var.k(true);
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
    public tz0(xz0 xz0Var, xz0 xz0Var2) {
        super(xz0Var2);
        this.q = xz0Var;
        this.p = new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz0(de9 de9Var, de9 de9Var2) {
        super(de9Var2);
        this.q = de9Var;
        this.p = new Rect();
    }
}

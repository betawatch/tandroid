// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iz0 extends z84 {
    public final /* synthetic */ byte o = 2;
    public final Rect p;
    public final /* synthetic */ View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz0(fqe fqeVar, fqe fqeVar2) {
        super(fqeVar2);
        this.q = fqeVar;
        this.p = new Rect();
    }

    @Override // z84
    public final int g(float f, float f2) {
        int i;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                mz0 mz0Var = (mz0) view;
                ArrayList arrayList = mz0Var.V;
                if (mz0Var.c0 >= 0.5f) {
                    rq9 rq9Var = mz0Var.m0;
                    if (rq9Var != null && rq9Var.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        lz0 lz0Var = (lz0) arrayList.get(size);
                        float f3 = lz0Var.i;
                        RectF rectF = lz0Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = lz0Var.d.l.getBounds();
                            return (bounds.isEmpty() || !bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - ((float) pm.M(24.0f))))) ? size + 1000 : size + 2000;
                        }
                    }
                }
                return -1;
            case 1:
                ka9 ka9Var = (ka9) view;
                if (Math.abs(f - ka9Var.o0) <= pm.M(30.0f) && Math.abs(f2 - ka9Var.n0) <= pm.M(30.0f) && !ka9Var.b() && !ka9Var.y0) {
                    return 0;
                }
                if (Math.abs(f - ka9Var.p0) <= pm.M(30.0f) && Math.abs(f2 - ka9Var.n0) <= pm.M(30.0f) && !ka9Var.b() && !ka9Var.y0) {
                    return 2;
                }
                if (Math.abs(f - ka9Var.m0) > pm.M(60.0f) || Math.abs(f2 - ka9Var.n0) > pm.M(60.0f)) {
                    return TLObject.FLAG_31;
                }
                return 1;
            default:
                fqe fqeVar = (fqe) view;
                int childCount = fqeVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    zpe e = fqeVar.e(i2);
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

    @Override // z84
    public final void h(ArrayList arrayList) {
        byte b = this.o;
        View view = this.q;
        int i = 0;
        switch (b) {
            case 0:
                mz0 mz0Var = (mz0) view;
                ArrayList arrayList2 = mz0Var.V;
                if (mz0Var.c0 >= 0.5f) {
                    rq9 rq9Var = mz0Var.m0;
                    if (rq9Var != null && !rq9Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    while (i < arrayList2.size()) {
                        lz0 lz0Var = (lz0) arrayList2.get(i);
                        if (Math.abs(lz0Var.i) < 0.4f && !lz0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!lz0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 1:
                ka9 ka9Var = (ka9) view;
                if (!ka9Var.b() && !ka9Var.y0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!ka9Var.b() && !ka9Var.y0) {
                    arrayList.add(2);
                    break;
                }
                break;
            default:
                fqe fqeVar = (fqe) view;
                int childCount = fqeVar.getChildCount();
                while (i < childCount) {
                    zpe e = fqeVar.e(i);
                    if (e.k > 0 && e.l > 0) {
                        arrayList.add(Integer.valueOf(i));
                    }
                    i++;
                }
                break;
        }
    }

    @Override // z84
    public final boolean k(int i, int i2) {
        int i3;
        boolean z;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                mz0 mz0Var = (mz0) view;
                ArrayList arrayList = mz0Var.V;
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
                            lz0 lz0Var = (lz0) arrayList.get(i3);
                            dz0 dz0Var = mz0Var.a;
                            if (!z) {
                                if (dz0Var != null) {
                                    mz0Var.a(false);
                                    lz0Var.getClass();
                                    mz0Var.a.e(lz0Var.c);
                                    break;
                                }
                            } else if (dz0Var != null) {
                                dz0Var.g(lz0Var.c, new x0(this, lz0Var, (byte) 12));
                                break;
                            }
                        }
                    } else {
                        dz0 dz0Var2 = mz0Var.a;
                        if (dz0Var2 != null) {
                            dz0Var2.f();
                        }
                        mz0Var.a(false);
                        break;
                    }
                }
                break;
            case 1:
                ka9 ka9Var = (ka9) view;
                if (ka9Var.a != null && !ka9Var.y0 && i2 == 16) {
                    if (i == 0) {
                        if (!ka9Var.b()) {
                            if (!ka9Var.v0 || !ka9Var.E0) {
                                ((odb) ka9Var.a).c();
                                break;
                            } else {
                                ka9Var.D0 = false;
                                ka9Var.K0.f(true, 1.0f);
                                sj5 sj5Var = ((odb) ka9Var.a).a.X0;
                                sj5Var.a.t(rf6.M0(2131744075, null), true, true);
                                sj5Var.invalidate();
                                ka9Var.invalidate();
                                break;
                            }
                        }
                    } else if (i == 1) {
                        if (!ka9Var.b()) {
                            if (!ka9Var.v0) {
                                boolean z2 = ka9Var.s0;
                                ja9 ja9Var = ka9Var.a;
                                if (!z2) {
                                    ((odb) ja9Var).d();
                                    break;
                                } else if (((odb) ja9Var).a.Z()) {
                                    ka9Var.V = 0L;
                                    ka9Var.U = System.currentTimeMillis();
                                    ka9Var.E0 = false;
                                    ((odb) ka9Var.a).f(new nv8(this, (byte) 20), false);
                                    break;
                                }
                            } else {
                                ka9Var.v0 = false;
                                ka9Var.D0 = false;
                                ka9Var.z0 = SystemClock.elapsedRealtime();
                                ka9Var.y0 = true;
                                ((odb) ka9Var.a).e(false);
                                ka9Var.invalidate();
                                break;
                            }
                        } else {
                            ((odb) ka9Var.a).a();
                            break;
                        }
                    } else if (i == 2 && !ka9Var.b()) {
                        ka9Var.d(180.0f);
                        ((odb) ka9Var.a).b();
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // z84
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
                mz0 mz0Var = (mz0) view;
                ArrayList arrayList = mz0Var.V;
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
                        lz0 lz0Var = (lz0) arrayList.get(i2);
                        cz0 cz0Var = lz0Var.c;
                        RectF rectF = lz0Var.a;
                        if (cz0Var != null && cz0Var.b() != null) {
                            str = lz0Var.c.b();
                        }
                        if (!z) {
                            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                            x4Var.h(rect);
                            x4Var.j(TextUtils.isEmpty(str) ? rf6.M0(2131747349, null) : c50.k(new StringBuilder(rf6.M0(2131747349, null)), ", ", str));
                            break;
                        } else {
                            Rect bounds = lz0Var.d.l.getBounds();
                            rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + pm.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + pm.M(24.0f) + bounds.bottom));
                            x4Var.h(rect);
                            x4Var.j(TextUtils.isEmpty(str) ? rf6.M0(2131751964, null) : c50.k(new StringBuilder(rf6.M0(2131751964, null)), ", ", str));
                            break;
                        }
                    } else {
                        rect.set(0, 0, 1, 1);
                        x4Var.h(rect);
                        x4Var.p(false);
                        break;
                    }
                } else {
                    rq9 rq9Var = mz0Var.m0;
                    if (rq9Var != null) {
                        rect.set(rq9Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        x4Var.p(false);
                    }
                    x4Var.h(rect);
                    x4Var.j(rf6.M0(2131753054, null));
                    break;
                }
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo = x4Var.a;
                ka9 ka9Var = (ka9) view;
                x4Var.i("android.widget.Button");
                if (i == 0) {
                    int M = pm.M(22.0f);
                    float f = ka9Var.o0;
                    float f2 = M;
                    float f3 = ka9Var.n0;
                    rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                    x4Var.h(rect);
                    x4Var.j((ka9Var.v0 && ka9Var.E0) ? rf6.M0(2131754841, null) : rf6.M0(2131754908, null));
                    z2 = (ka9Var.y0 || ka9Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        x4Var.b(u4.e);
                        break;
                    }
                } else if (i == 1) {
                    int M2 = pm.M(40.0f);
                    float f4 = ka9Var.m0;
                    float f5 = M2;
                    float f6 = ka9Var.n0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    x4Var.h(rect);
                    x4Var.j(ka9Var.b() ? rf6.M0(2131745163, null) : ka9Var.v0 ? rf6.M0(2131754749, null) : ka9Var.s0 ? rf6.M0(2131754753, null) : rf6.M0(2131754742, null));
                    accessibilityNodeInfo.setEnabled(!ka9Var.y0);
                    if (!ka9Var.y0) {
                        x4Var.b(u4.e);
                        break;
                    }
                } else if (i == 2) {
                    int M3 = pm.M(22.0f);
                    float f7 = ka9Var.p0;
                    float f8 = M3;
                    float f9 = ka9Var.n0;
                    rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                    x4Var.h(rect);
                    x4Var.j(rf6.M0(2131754747, null));
                    z2 = (ka9Var.y0 || ka9Var.b()) ? false : true;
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
                fqe fqeVar = (fqe) view;
                if (i >= 0 && i < fqeVar.getChildCount()) {
                    zpe e = fqeVar.e(i);
                    int i3 = e.p;
                    int i4 = e.q;
                    rect.set(i3, i4, e.k + i3, e.l + i4);
                    x4Var.h(rect);
                    x4Var.i("android.widget.TextView");
                    x4Var.a.setEnabled(true);
                    ype ypeVar = e.b;
                    CharSequence text = ypeVar != null ? ypeVar.getText() : null;
                    if (text == null || text.length() == 0) {
                        text = " ";
                    }
                    x4Var.o(text);
                    kmc kmcVar = e.c;
                    if (kmcVar != null && kmcVar.header) {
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
    public iz0(mz0 mz0Var, mz0 mz0Var2) {
        super(mz0Var2);
        this.q = mz0Var;
        this.p = new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz0(ka9 ka9Var, ka9 ka9Var2) {
        super(ka9Var2);
        this.q = ka9Var;
        this.p = new Rect();
    }
}

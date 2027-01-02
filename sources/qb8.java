// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qb8 extends kf8 {
    public final /* synthetic */ wb8 a;

    public qb8(wb8 wb8Var) {
        this.a = wb8Var;
    }

    @Override // kf8, qf8
    public final int D(int i, bmf bmfVar) {
        int h0;
        boolean z;
        wb8 wb8Var = this.a;
        ArrayList arrayList = wb8Var.f;
        ArrayList arrayList2 = wb8Var.c;
        mp6 mp6Var = wb8Var.N;
        if (mp6Var != null) {
            if (i >= 0 && i < mp6Var.e.size()) {
                vp6 vp6Var = (vp6) mp6Var.e.get(i);
                h0 = wb8Var.h0(-1, vp6Var);
                if (h0 == -1) {
                    vp6Var.s = bmfVar;
                    h0 = arrayList2.indexOf(Integer.valueOf(vp6Var.C));
                    z = true;
                } else {
                    vp6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            zp6 zp6Var = (zp6) arrayList.get(i);
            h0 = wb8Var.h0(-1, zp6Var);
            if (h0 == -1) {
                zp6Var.s = bmfVar;
                h0 = arrayList2.indexOf(zp6Var.B);
                z = true;
            } else {
                zp6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = wb8Var.O.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = wb8Var.O.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((qa8) childAt).e(wb8Var.e ? h0 : -1, z, false);
            } else {
                i2++;
            }
        }
        wb8Var.v0(z ? 1 : 2);
        wb8Var.w0.k();
        return h0;
    }

    @Override // kf8, qf8
    public final void F() {
        wb8 wb8Var = this.a;
        int childCount = wb8Var.O.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = wb8Var.O.getChildAt(i);
            if (childAt instanceof qa8) {
                ((qa8) childAt).k(true);
            }
        }
    }

    @Override // kf8, qf8
    public final int G() {
        return this.a.b.size();
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        wb8 wb8Var = this.a;
        ArrayList arrayList = wb8Var.f;
        mp6 mp6Var = wb8Var.N;
        if (wb8Var.b.isEmpty()) {
            if (mp6Var != null) {
                if (i < 0 || i >= mp6Var.e.size()) {
                    return;
                }
                vp6 vp6Var = (vp6) mp6Var.e.get(i);
                vp6Var.s = bmfVar;
                wb8Var.h0(-1, vp6Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                zp6 zp6Var = (zp6) arrayList.get(i);
                zp6Var.s = bmfVar;
                wb8Var.h0(-1, zp6Var);
            }
        }
        wb8Var.r0(i2, z);
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wb8 wb8Var = this.a;
        qa8 j0 = wb8Var.j0(i);
        if (j0 == null) {
            return null;
        }
        vf0 imageView = j0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        rf8 rf8Var = new rf8();
        rf8Var.b = iArr[0];
        rf8Var.c = iArr[1];
        rf8Var.d = wb8Var.O;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        rf8Var.a = imageReceiver;
        rf8Var.e = imageReceiver.o();
        rf8Var.k = j0.getScale();
        j0.k(false);
        return rf8Var;
    }

    @Override // kf8, qf8
    public final int R(Object obj) {
        wb8 wb8Var = this.a;
        ArrayList arrayList = wb8Var.c;
        HashMap hashMap = wb8Var.b;
        Object valueOf = obj instanceof vp6 ? Integer.valueOf(((vp6) obj).C) : obj instanceof zp6 ? ((zp6) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (wb8Var.e) {
            wb8Var.u0();
        }
        return indexOf;
    }

    @Override // kf8, qf8
    public final void X(int i) {
        wb8 wb8Var = this.a;
        mp6 mp6Var = wb8Var.N;
        qa8 j0 = wb8Var.j0(i);
        if (j0 != null) {
            if (mp6Var == null) {
                j0.i((zp6) wb8Var.f.get(i));
                return;
            }
            vf0 imageView = j0.getImageView();
            imageView.r();
            vp6 vp6Var = (vp6) mp6Var.e.get(i);
            String str = vp6Var.c;
            int i2 = vp6Var.C;
            if (str != null) {
                imageView.p(str, null, eve.L4);
                return;
            }
            if (vp6Var.I == null) {
                imageView.setImageDrawable(eve.L4);
                return;
            }
            imageView.s(vp6Var.J, vp6Var.K, true);
            if (!vp6Var.b || vp6Var.d()) {
                StringBuilder m = dja.m(i2, "thumb://", ":");
                m.append(vp6Var.I);
                imageView.p(m.toString(), null, eve.L4);
            } else {
                StringBuilder m2 = dja.m(i2, "vthumb://", ":");
                m2.append(vp6Var.I);
                imageView.p(m2.toString(), null, eve.L4);
            }
        }
    }

    @Override // kf8, qf8
    public final void b0(int i) {
        wb8 wb8Var = this.a;
        int childCount = wb8Var.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = wb8Var.O.getChildAt(i2);
            if (childAt.getTag() != null) {
                qa8 qa8Var = (qa8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                mp6 mp6Var = wb8Var.N;
                if (mp6Var == null ? !(intValue < 0 || intValue >= wb8Var.f.size()) : !(intValue < 0 || intValue >= mp6Var.e.size())) {
                    if (intValue == i) {
                        qa8Var.k(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // kf8, qf8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // kf8, qf8
    public final xo5 k(int i) {
        qa8 j0 = this.a.j0(i);
        if (j0 != null) {
            return j0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override // kf8, qf8
    public final boolean t() {
        wb8 wb8Var = this.a;
        wb8Var.w0.v(0, true, true);
        wb8Var.finishFragment();
        return true;
    }

    @Override // kf8, qf8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // kf8, qf8
    public final boolean w(int i) {
        wb8 wb8Var = this.a;
        ArrayList arrayList = wb8Var.f;
        HashMap hashMap = wb8Var.b;
        mp6 mp6Var = wb8Var.N;
        return mp6Var != null ? i >= 0 && i < mp6Var.e.size() && hashMap.containsKey(Integer.valueOf(((vp6) mp6Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((zp6) arrayList.get(i)).B);
    }

    @Override // kf8, qf8
    public final boolean y() {
        return this.a.I;
    }
}

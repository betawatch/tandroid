// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ai9 {
    public final /* synthetic */ ni9 a;

    public ai9(ni9 ni9Var) {
        this.a = ni9Var;
    }

    public final int a(em0 em0Var) {
        int i;
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(em0Var);
        return pm.M((indexOf < 0 || (i = indexOf + 1) >= arrayList.size() || ((em0) arrayList.get(i)).c <= 0) ? 11.0f : 5.0f);
    }

    public final int b(em0 em0Var) {
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(em0Var);
        return pm.M((indexOf <= 0 || ((em0) arrayList.get(indexOf + (-1))).c <= 0) ? 8.0f : 2.0f);
    }

    public final void c(em0 em0Var, int i) {
        ni9 ni9Var = this.a;
        mi9 mi9Var = ni9Var.s3;
        if (i == 7) {
            ni9Var.d5(em0Var, new zic(), 0, 0, false, false);
        }
        ni9Var.m4 = null;
        ni9Var.n4 = em0Var;
        gh9 gh9Var = ni9Var.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        if (em0Var != null) {
            wl9.c(em0Var.b, "");
            View L1 = ni9Var.L1(em0Var);
            if (L1 instanceof wl9) {
                ((wl9) L1).getEditText().setTextSilently("");
            }
        }
        gh9 gh9Var2 = ni9Var.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        byte b = 1;
        switch (i) {
            case 1:
                mi9Var.i(3);
                break;
            case 2:
                mi9Var.i(6);
                break;
            case 3:
                k72.p0(ni9Var.getContext(), "", new tg9(ni9Var, b), ni9Var.r3);
                break;
            case 4:
            case 5:
                mi9Var.i(1);
                break;
            case 6:
                ni9Var.y3();
                break;
        }
    }

    public final void d(em0 em0Var, oic oicVar, int i, int i2, boolean z, boolean z2) {
        boolean z3 = oicVar instanceof vic;
        ni9 ni9Var = this.a;
        if (!z3) {
            ni9Var.d5(em0Var, oicVar, i, i2, z, z2);
            return;
        }
        if (em0Var == null) {
            em0Var = ni9Var.j5();
        }
        if (em0Var != null) {
            ArrayList arrayList = em0Var.k;
            if (ni9Var.w3.indexOf(em0Var) < 0 || ni9.C3(em0Var) || em0Var.i) {
                return;
            }
            gh9 gh9Var = ni9Var.U3;
            if (gh9Var != null) {
                gh9Var.d();
            }
            boolean z4 = arrayList.isEmpty() && !wl9.n(em0Var.b);
            if (z4) {
                vic vicVar = new vic();
                vicVar.caption_text = new fsc();
                em0Var.b = vicVar;
            } else {
                if (wl9.n(em0Var.b)) {
                    long a = xf9.a();
                    qrc h = wl9.h(em0Var.b);
                    if (h != null && !(h instanceof fsc)) {
                        ni9Var.x3.put(Long.valueOf(a), h);
                    }
                    arrayList.add(Long.valueOf(a));
                }
                em0Var.b = new akc();
                arrayList.add(Long.valueOf(xf9.a()));
            }
            ni9Var.C4();
            if (z4 && (ni9Var.findFocus() instanceof kg9)) {
                ni9Var.c2();
                gh9 gh9Var2 = ni9Var.U3;
                if (gh9Var2 != null) {
                    gh9Var2.h();
                }
                ni9Var.i3(em0Var);
                return;
            }
            ni9Var.j3.O(false);
            gh9 gh9Var3 = ni9Var.U3;
            if (gh9Var3 != null) {
                gh9Var3.h();
            }
            ni9Var.post(new vh9(ni9Var, em0Var, (byte) 5));
        }
    }
}

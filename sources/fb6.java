// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fb6 implements ga9, hgc {
    public final /* synthetic */ h88 a;

    public /* synthetic */ fb6(h88 h88Var) {
        this.a = h88Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hgc
    public final Object g(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // ga9
    public final void h(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        h88 h88Var = this.a;
        fu fuVar = h88Var.c;
        ArrayList arrayList = h88Var.r;
        wb6 wb6Var = ((ub6) view).f;
        int i5 = h88Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= wb6Var.f.size()) {
                break;
            }
            vb6 vb6Var = (vb6) wb6Var.f.get(i7);
            long j = vb6Var.g;
            if (j > 0 && currentTime - vb6Var.d <= gi5.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(vb6Var.a));
            }
            i7++;
        }
        fc6 fc6Var = h88Var.Q;
        long m = fc6Var != null ? fc6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            vb6 vb6Var2 = (vb6) arrayList.get(i8);
            if (vb6Var2.b || !vb6Var2.e || vb6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(vb6Var2.a)) || (h88Var.x == wb6Var.b && (i4 = h88Var.y) != 0 && vb6Var2.a >= i4)) {
                    i9++;
                }
            }
            i8++;
        }
        if (i3 < 0) {
            int i10 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    break;
                }
                vb6 vb6Var3 = (vb6) arrayList.get(i6);
                if (vb6Var3.b || !vb6Var3.e || vb6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(vb6Var3.a))) {
                        i2 = vb6Var3.a;
                        break;
                    }
                    i10++;
                }
                i6++;
            }
            i9 = i10;
        } else {
            i2 = i3;
        }
        if (i2 < 0) {
            return;
        }
        h88Var.x = wb6Var.b;
        h88Var.y = i2;
        h88Var.E = true;
        cb9 itemAnimator = fuVar.getItemAnimator();
        fuVar.setItemAnimator(null);
        h88Var.d.h1(i9, fuVar.getHeight() / 2, true);
        h88Var.e.g(i9);
        fuVar.setItemAnimator(itemAnimator);
    }

    @Override // ga9
    public final boolean r(View view) {
        return false;
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
    }
}

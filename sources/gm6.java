// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gm6 implements jo9, eyc {
    public final /* synthetic */ yl8 a;

    public /* synthetic */ gm6(yl8 yl8Var) {
        this.a = yl8Var;
    }

    @Override // jo9
    public final boolean G(View view) {
        return false;
    }

    @Override // jo9
    public final void f(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        yl8 yl8Var = this.a;
        ew ewVar = yl8Var.c;
        ArrayList arrayList = yl8Var.r;
        wm6 wm6Var = ((um6) view).f;
        int i5 = yl8Var.R;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= wm6Var.f.size()) {
                break;
            }
            vm6 vm6Var = (vm6) wm6Var.f.get(i7);
            long j = vm6Var.g;
            if (j > 0 && currentTime - vm6Var.d <= ps5.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(vm6Var.a));
            }
            i7++;
        }
        fn6 fn6Var = yl8Var.T;
        long m = fn6Var != null ? fn6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            vm6 vm6Var2 = (vm6) arrayList.get(i8);
            if (vm6Var2.b || !vm6Var2.e || vm6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(vm6Var2.a)) || (yl8Var.x == wm6Var.b && (i4 = yl8Var.y) != 0 && vm6Var2.a >= i4)) {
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
                vm6 vm6Var3 = (vm6) arrayList.get(i6);
                if (vm6Var3.b || !vm6Var3.e || vm6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(vm6Var3.a))) {
                        i2 = vm6Var3.a;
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
        yl8Var.x = wm6Var.b;
        yl8Var.y = i2;
        yl8Var.H = true;
        ep9 itemAnimator = ewVar.getItemAnimator();
        ewVar.setItemAnimator(null);
        yl8Var.d.h1(i9, ewVar.getHeight() / 2, true);
        yl8Var.e.g(i9);
        ewVar.setItemAnimator(itemAnimator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // eyc
    public final Object i(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
    }
}

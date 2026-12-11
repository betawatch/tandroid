// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class re6 implements ne9, rkc {
    public final /* synthetic */ nc8 a;

    public /* synthetic */ re6(nc8 nc8Var) {
        this.a = nc8Var;
    }

    @Override // ne9
    public final void c(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        nc8 nc8Var = this.a;
        bv bvVar = nc8Var.c;
        ArrayList arrayList = nc8Var.r;
        if6 if6Var = ((gf6) view).f;
        int i5 = nc8Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= if6Var.f.size()) {
                break;
            }
            hf6 hf6Var = (hf6) if6Var.f.get(i7);
            long j = hf6Var.g;
            if (j > 0 && currentTime - hf6Var.d <= ql5.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(hf6Var.a));
            }
            i7++;
        }
        rf6 rf6Var = nc8Var.Q;
        long m = rf6Var != null ? rf6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            hf6 hf6Var2 = (hf6) arrayList.get(i8);
            if (hf6Var2.b || !hf6Var2.e || hf6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(hf6Var2.a)) || (nc8Var.x == if6Var.b && (i4 = nc8Var.y) != 0 && hf6Var2.a >= i4)) {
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
                hf6 hf6Var3 = (hf6) arrayList.get(i6);
                if (hf6Var3.b || !hf6Var3.e || hf6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(hf6Var3.a))) {
                        i2 = hf6Var3.a;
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
        nc8Var.x = if6Var.b;
        nc8Var.y = i2;
        nc8Var.E = true;
        if9 itemAnimator = bvVar.getItemAnimator();
        bvVar.setItemAnimator(null);
        nc8Var.d.h1(i9, bvVar.getHeight() / 2, true);
        nc8Var.e.g(i9);
        bvVar.setItemAnimator(itemAnimator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rkc
    public final Object g(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // ne9
    public final boolean o0(View view) {
        return false;
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
    }
}

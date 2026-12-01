// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ec6 implements ib9, mhc {
    public final /* synthetic */ k98 a;

    public /* synthetic */ ec6(k98 k98Var) {
        this.a = k98Var;
    }

    @Override // ib9
    public final boolean f0(View view) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mhc
    public final Object g(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // ib9
    public final void h(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        k98 k98Var = this.a;
        eu euVar = k98Var.c;
        ArrayList arrayList = k98Var.r;
        uc6 uc6Var = ((sc6) view).f;
        int i5 = k98Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= uc6Var.f.size()) {
                break;
            }
            tc6 tc6Var = (tc6) uc6Var.f.get(i7);
            long j = tc6Var.g;
            if (j > 0 && currentTime - tc6Var.d <= ej5.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(tc6Var.a));
            }
            i7++;
        }
        dd6 dd6Var = k98Var.Q;
        long m = dd6Var != null ? dd6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            tc6 tc6Var2 = (tc6) arrayList.get(i8);
            if (tc6Var2.b || !tc6Var2.e || tc6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(tc6Var2.a)) || (k98Var.x == uc6Var.b && (i4 = k98Var.y) != 0 && tc6Var2.a >= i4)) {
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
                tc6 tc6Var3 = (tc6) arrayList.get(i6);
                if (tc6Var3.b || !tc6Var3.e || tc6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(tc6Var3.a))) {
                        i2 = tc6Var3.a;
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
        k98Var.x = uc6Var.b;
        k98Var.y = i2;
        k98Var.E = true;
        gc9 itemAnimator = euVar.getItemAnimator();
        euVar.setItemAnimator(null);
        k98Var.d.h1(i9, euVar.getHeight() / 2, true);
        k98Var.e.g(i9);
        euVar.setItemAnimator(itemAnimator);
    }

    @Override // ib9
    public final void H(View view, float f, float f2) {
    }
}

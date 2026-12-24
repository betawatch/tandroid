// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eg6 implements qh9, wpc {
    public final /* synthetic */ kf8 a;

    public /* synthetic */ eg6(kf8 kf8Var) {
        this.a = kf8Var;
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        kf8 kf8Var = this.a;
        cv cvVar = kf8Var.c;
        ArrayList arrayList = kf8Var.r;
        vg6 vg6Var = ((tg6) view).f;
        int i5 = kf8Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= vg6Var.f.size()) {
                break;
            }
            ug6 ug6Var = (ug6) vg6Var.f.get(i7);
            long j = ug6Var.g;
            if (j > 0 && currentTime - ug6Var.d <= bn5.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(ug6Var.a));
            }
            i7++;
        }
        eh6 eh6Var = kf8Var.Q;
        long m = eh6Var != null ? eh6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            ug6 ug6Var2 = (ug6) arrayList.get(i8);
            if (ug6Var2.b || !ug6Var2.e || ug6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(ug6Var2.a)) || (kf8Var.x == vg6Var.b && (i4 = kf8Var.y) != 0 && ug6Var2.a >= i4)) {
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
                ug6 ug6Var3 = (ug6) arrayList.get(i6);
                if (ug6Var3.b || !ug6Var3.e || ug6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(ug6Var3.a))) {
                        i2 = ug6Var3.a;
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
        kf8Var.x = vg6Var.b;
        kf8Var.y = i2;
        kf8Var.E = true;
        li9 itemAnimator = cvVar.getItemAnimator();
        cvVar.setItemAnimator(null);
        kf8Var.d.h1(i9, cvVar.getHeight() / 2, true);
        kf8Var.e.g(i9);
        cvVar.setItemAnimator(itemAnimator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wpc
    public final Object i(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}

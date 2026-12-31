// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class kc6 implements gb9, sjf {
    public final /* synthetic */ ra8 a;

    public /* synthetic */ kc6(ra8 ra8Var) {
        this.a = ra8Var;
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        ra8 ra8Var = this.a;
        pv pvVar = ra8Var.c;
        ArrayList arrayList = ra8Var.r;
        zc6 zc6Var = ((xc6) view).f;
        int i5 = ra8Var.R;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= zc6Var.f.size()) {
                break;
            }
            yc6 yc6Var = (yc6) zc6Var.f.get(i7);
            long j = yc6Var.g;
            if (j > 0 && currentTime - yc6Var.d <= pj5.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(yc6Var.a));
            }
            i7++;
        }
        id6 id6Var = ra8Var.T;
        long m = id6Var != null ? id6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            yc6 yc6Var2 = (yc6) arrayList.get(i8);
            if (yc6Var2.b || !yc6Var2.e || yc6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(yc6Var2.a)) || (ra8Var.x == zc6Var.b && (i4 = ra8Var.y) != 0 && yc6Var2.a >= i4)) {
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
                yc6 yc6Var3 = (yc6) arrayList.get(i6);
                if (yc6Var3.b || !yc6Var3.e || yc6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(yc6Var3.a))) {
                        i2 = yc6Var3.a;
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
        ra8Var.x = zc6Var.b;
        ra8Var.y = i2;
        ra8Var.H = true;
        ac9 itemAnimator = pvVar.getItemAnimator();
        pvVar.setItemAnimator(null);
        ra8Var.d.h1(i9, pvVar.getHeight() / 2, true);
        ra8Var.e.g(i9);
        pvVar.setItemAnimator(itemAnimator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sjf
    public final Object h(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}

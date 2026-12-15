// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pf6 implements sf9, rmc {
    public final /* synthetic */ sd8 a;

    public /* synthetic */ pf6(sd8 sd8Var) {
        this.a = sd8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rmc
    public final Object f(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // sf9
    public final void g(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        sd8 sd8Var = this.a;
        cv cvVar = sd8Var.c;
        ArrayList arrayList = sd8Var.r;
        gg6 gg6Var = ((eg6) view).f;
        int i5 = sd8Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= gg6Var.f.size()) {
                break;
            }
            fg6 fg6Var = (fg6) gg6Var.f.get(i7);
            long j = fg6Var.g;
            if (j > 0 && currentTime - fg6Var.d <= nm5.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(fg6Var.a));
            }
            i7++;
        }
        pg6 pg6Var = sd8Var.Q;
        long m = pg6Var != null ? pg6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            fg6 fg6Var2 = (fg6) arrayList.get(i8);
            if (fg6Var2.b || !fg6Var2.e || fg6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(fg6Var2.a)) || (sd8Var.x == gg6Var.b && (i4 = sd8Var.y) != 0 && fg6Var2.a >= i4)) {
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
                fg6 fg6Var3 = (fg6) arrayList.get(i6);
                if (fg6Var3.b || !fg6Var3.e || fg6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(fg6Var3.a))) {
                        i2 = fg6Var3.a;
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
        sd8Var.x = gg6Var.b;
        sd8Var.y = i2;
        sd8Var.E = true;
        ng9 itemAnimator = cvVar.getItemAnimator();
        cvVar.setItemAnimator(null);
        sd8Var.d.h1(i9, cvVar.getHeight() / 2, true);
        sd8Var.e.g(i9);
        cvVar.setItemAnimator(itemAnimator);
    }

    @Override // sf9
    public final boolean z(View view) {
        return false;
    }

    @Override // sf9
    public final void l(View view, float f, float f2) {
    }
}

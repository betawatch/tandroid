// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sf6 implements vf9, wmc {
    public final /* synthetic */ vd8 a;

    public /* synthetic */ sf6(vd8 vd8Var) {
        this.a = vd8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wmc
    public final Object f(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // vf9
    public final void g(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        vd8 vd8Var = this.a;
        cv cvVar = vd8Var.c;
        ArrayList arrayList = vd8Var.r;
        jg6 jg6Var = ((hg6) view).f;
        int i5 = vd8Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= jg6Var.f.size()) {
                break;
            }
            ig6 ig6Var = (ig6) jg6Var.f.get(i7);
            long j = ig6Var.g;
            if (j > 0 && currentTime - ig6Var.d <= qm5.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(ig6Var.a));
            }
            i7++;
        }
        sg6 sg6Var = vd8Var.Q;
        long m = sg6Var != null ? sg6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            ig6 ig6Var2 = (ig6) arrayList.get(i8);
            if (ig6Var2.b || !ig6Var2.e || ig6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(ig6Var2.a)) || (vd8Var.x == jg6Var.b && (i4 = vd8Var.y) != 0 && ig6Var2.a >= i4)) {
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
                ig6 ig6Var3 = (ig6) arrayList.get(i6);
                if (ig6Var3.b || !ig6Var3.e || ig6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(ig6Var3.a))) {
                        i2 = ig6Var3.a;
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
        vd8Var.x = jg6Var.b;
        vd8Var.y = i2;
        vd8Var.E = true;
        qg9 itemAnimator = cvVar.getItemAnimator();
        cvVar.setItemAnimator(null);
        vd8Var.d.h1(i9, cvVar.getHeight() / 2, true);
        vd8Var.e.g(i9);
        cvVar.setItemAnimator(itemAnimator);
    }

    @Override // vf9
    public final boolean z(View view) {
        return false;
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
    }
}

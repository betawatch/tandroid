// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dc6 implements jb9, phc {
    public final /* synthetic */ l98 a;

    public /* synthetic */ dc6(l98 l98Var) {
        this.a = l98Var;
    }

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // phc
    public final Object g(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        l98 l98Var = this.a;
        eu euVar = l98Var.c;
        ArrayList arrayList = l98Var.r;
        tc6 tc6Var = ((rc6) view).f;
        int i5 = l98Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= tc6Var.f.size()) {
                break;
            }
            sc6 sc6Var = (sc6) tc6Var.f.get(i7);
            long j = sc6Var.g;
            if (j > 0 && currentTime - sc6Var.d <= dj5.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(sc6Var.a));
            }
            i7++;
        }
        cd6 cd6Var = l98Var.Q;
        long m = cd6Var != null ? cd6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            sc6 sc6Var2 = (sc6) arrayList.get(i8);
            if (sc6Var2.b || !sc6Var2.e || sc6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(sc6Var2.a)) || (l98Var.x == tc6Var.b && (i4 = l98Var.y) != 0 && sc6Var2.a >= i4)) {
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
                sc6 sc6Var3 = (sc6) arrayList.get(i6);
                if (sc6Var3.b || !sc6Var3.e || sc6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(sc6Var3.a))) {
                        i2 = sc6Var3.a;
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
        l98Var.x = tc6Var.b;
        l98Var.y = i2;
        l98Var.E = true;
        hc9 itemAnimator = euVar.getItemAnimator();
        euVar.setItemAnimator(null);
        l98Var.d.h1(i9, euVar.getHeight() / 2, true);
        l98Var.e.g(i9);
        euVar.setItemAnimator(itemAnimator);
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }
}

// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ha6 implements p79, rjf {
    public final /* synthetic */ y78 a;

    public /* synthetic */ ha6(y78 y78Var) {
        this.a = y78Var;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        y78 y78Var = this.a;
        pv pvVar = y78Var.c;
        ArrayList arrayList = y78Var.r;
        xa6 xa6Var = ((va6) view).f;
        int i5 = y78Var.R;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= xa6Var.f.size()) {
                break;
            }
            wa6 wa6Var = (wa6) xa6Var.f.get(i7);
            long j = wa6Var.g;
            if (j > 0 && currentTime - wa6Var.d <= czh.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(wa6Var.a));
            }
            i7++;
        }
        gb6 gb6Var = y78Var.T;
        long m = gb6Var != null ? gb6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            wa6 wa6Var2 = (wa6) arrayList.get(i8);
            if (wa6Var2.b || !wa6Var2.e || wa6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(wa6Var2.a)) || (y78Var.x == xa6Var.b && (i4 = y78Var.y) != 0 && wa6Var2.a >= i4)) {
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
                wa6 wa6Var3 = (wa6) arrayList.get(i6);
                if (wa6Var3.b || !wa6Var3.e || wa6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(wa6Var3.a))) {
                        i2 = wa6Var3.a;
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
        y78Var.x = xa6Var.b;
        y78Var.y = i2;
        y78Var.H = true;
        i89 itemAnimator = pvVar.getItemAnimator();
        pvVar.setItemAnimator(null);
        y78Var.d.h1(i9, pvVar.getHeight() / 2, true);
        y78Var.e.g(i9);
        pvVar.setItemAnimator(itemAnimator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rjf
    public final Object h(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}

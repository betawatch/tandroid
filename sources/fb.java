// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fb implements ut7 {
    public final int b;
    public final Runnable c;
    public final String d;
    public boolean f;
    public boolean h;
    public boolean n;
    public final ArrayList a = new ArrayList();
    public final int e = ConnectionsManager.generateClassGuid();

    public fb(String str, int i, Runnable runnable) {
        this.b = i;
        this.d = str;
        this.c = runnable;
    }

    public final void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        int i = this.b;
        yt7.f(i).b(this, yt7.X);
        yt7.f(i).b(this, yt7.J1);
        if (TextUtils.isEmpty(this.d)) {
            d();
        }
    }

    public final void b(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.a;
            if (i >= arrayList2.size()) {
                return;
            }
            if (arrayList.contains(Integer.valueOf(((k97) arrayList2.get(i)).f1()))) {
                arrayList2.remove(i);
                i--;
            }
            i++;
        }
    }

    public final void c() {
        if (this.h) {
            this.h = false;
            int i = this.b;
            yt7.f(i).n(this, yt7.X);
            yt7.f(i).n(this, yt7.J1);
            ConnectionsManager.getInstance(i).cancelRequestsForGuid(this.e);
            this.n = false;
        }
    }

    public final void d() {
        ArrayList arrayList;
        if (this.n || this.f) {
            return;
        }
        this.n = true;
        int i = this.b;
        long e = uic.h(i).e();
        int i2 = 0;
        int i3 = Integer.MAX_VALUE;
        while (true) {
            arrayList = this.a;
            if (i2 >= arrayList.size()) {
                break;
            }
            i3 = Math.min(i3, ((k97) arrayList.get(i2)).f1());
            i2++;
        }
        yw6 d0 = yw6.d0(i);
        int i4 = arrayList.isEmpty() ? 30 : 50;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        d0.Q0(e, i4, i3, 0, 3, 0L, 1, this.e, 0, null, this.d);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.X;
        ArrayList arrayList = this.a;
        if (i != i3) {
            if (i == yt7.J1) {
                arrayList.add(0, (k97) objArr[0]);
            }
        } else if (((Integer) objArr[3]).intValue() == this.e) {
            this.n = false;
            ArrayList arrayList2 = (ArrayList) objArr[2];
            this.f = ((Boolean) objArr[5]).booleanValue();
            arrayList.addAll(arrayList2);
            this.c.run();
        }
    }
}

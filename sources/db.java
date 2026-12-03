// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class db implements zr7 {
    public final int b;
    public final Runnable c;
    public final String d;
    public boolean f;
    public boolean h;
    public boolean n;
    public final ArrayList a = new ArrayList();
    public final int e = ConnectionsManager.generateClassGuid();

    public db(String str, int i, Runnable runnable) {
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
        ds7.f(i).b(this, ds7.V);
        ds7.f(i).b(this, ds7.H1);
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
            if (arrayList.contains(Integer.valueOf(((s87) arrayList2.get(i)).e1()))) {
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
            ds7.f(i).n(this, ds7.V);
            ds7.f(i).n(this, ds7.H1);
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
        long e = xgc.h(i).e();
        int i2 = 0;
        int i3 = Integer.MAX_VALUE;
        while (true) {
            arrayList = this.a;
            if (i2 >= arrayList.size()) {
                break;
            }
            i3 = Math.min(i3, ((s87) arrayList.get(i2)).e1());
            i2++;
        }
        gw6 d0 = gw6.d0(i);
        int i4 = arrayList.isEmpty() ? 30 : 50;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        d0.Q0(e, i4, i3, 0, 3, 0L, 1, this.e, 0, null, this.d);
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.V;
        ArrayList arrayList = this.a;
        if (i != i3) {
            if (i == ds7.H1) {
                arrayList.add(0, (s87) objArr[0]);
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

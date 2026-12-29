// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eb implements ax7 {
    public final int b;
    public final Runnable c;
    public final String d;
    public boolean f;
    public boolean h;
    public boolean n;
    public final ArrayList a = new ArrayList();
    public final int e = ConnectionsManager.generateClassGuid();

    public eb(String str, int i, Runnable runnable) {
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
        ex7.f(i).b(this, ex7.X);
        ex7.f(i).b(this, ex7.J1);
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
            if (arrayList.contains(Integer.valueOf(((dc7) arrayList2.get(i)).j1()))) {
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
            ex7.f(i).n(this, ex7.X);
            ex7.f(i).n(this, ex7.J1);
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
        long e = t9f.h(i).e();
        int i2 = 0;
        int i3 = Integer.MAX_VALUE;
        while (true) {
            arrayList = this.a;
            if (i2 >= arrayList.size()) {
                break;
            }
            i3 = Math.min(i3, ((dc7) arrayList.get(i2)).j1());
            i2++;
        }
        zz6 e0 = zz6.e0(i);
        int i4 = arrayList.isEmpty() ? 30 : 50;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        e0.R0(e, i4, i3, 0, 3, 0L, 1, this.e, 0, null, this.d);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.X;
        ArrayList arrayList = this.a;
        if (i != i3) {
            if (i == ex7.J1) {
                arrayList.add(0, (dc7) objArr[0]);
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

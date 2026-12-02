// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class tmb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public tmb(Handler handler) {
        this.a = handler;
    }

    public static smb d() {
        smb smbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            smbVar = arrayList.isEmpty() ? new smb() : (smb) arrayList.remove(arrayList.size() - 1);
        }
        return smbVar;
    }

    public final smb a(int i) {
        smb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final smb b(int i, int i2, int i3) {
        smb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final smb c(int i, Object obj) {
        smb d = d();
        d.a = this.a.obtainMessage(i, obj);
        return d;
    }

    public final void e(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void f() {
        this.a.removeCallbacksAndMessages(null);
    }

    public final void g(int i) {
        w2f.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}

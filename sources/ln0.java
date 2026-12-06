// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ln0 {
    public final String a;
    public volatile boolean b;
    public volatile boolean c;
    public volatile boolean d;

    public ln0(String str) {
        this.a = str;
    }

    public final void a() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            if (!this.b) {
                SharedPreferences sharedPreferences = eja.a;
                this.c = sharedPreferences.contains(this.a);
                this.d = sharedPreferences.getBoolean(this.a, true);
                this.b = true;
            }
        }
    }

    public final synchronized void b(boolean z) {
        this.d = z;
        this.c = true;
        this.b = true;
        eja.a.edit().putBoolean(this.a, z).apply();
    }
}

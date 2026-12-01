// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tm0 {
    public final String a;
    public final boolean b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile boolean e;

    public tm0(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final void a() {
        if (this.c) {
            return;
        }
        synchronized (this) {
            if (!this.c) {
                SharedPreferences sharedPreferences = wga.a;
                this.d = sharedPreferences.contains(this.a);
                this.e = sharedPreferences.getBoolean(this.a, this.b);
                this.c = true;
            }
        }
    }

    public final synchronized boolean b() {
        boolean z;
        if (!this.c) {
            SharedPreferences sharedPreferences = wga.a;
            this.d = sharedPreferences.contains(this.a);
            this.e = sharedPreferences.getBoolean(this.a, this.b);
            this.c = true;
        }
        z = !this.e;
        this.e = z;
        this.d = true;
        this.c = true;
        wga.a.edit().putBoolean(this.a, z).apply();
        return z;
    }
}

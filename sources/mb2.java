// default package

import android.os.SystemClock;
import android.text.StaticLayout;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mb2 {
    public final View a;
    public final String b;
    public jrb c;
    public ArrayList d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public float i;
    public String j;
    public float k;
    public StaticLayout l;
    public float m;
    public long n;

    public mb2(View view, String str) {
        this.a = view;
        this.b = str;
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h = uptimeMillis;
        this.n = uptimeMillis;
    }

    public final void a() {
        jrb jrbVar = this.c;
        if (jrbVar != null) {
            jrbVar.e();
            this.c = null;
        }
        this.d = null;
        this.e = false;
        this.l = null;
        this.j = null;
    }
}

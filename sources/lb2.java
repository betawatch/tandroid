// default package

import android.os.SystemClock;
import android.text.StaticLayout;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lb2 {
    public final View a;
    public final String b;
    public kqb c;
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

    public lb2(View view, String str) {
        this.a = view;
        this.b = str;
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h = uptimeMillis;
        this.n = uptimeMillis;
    }

    public final void a() {
        kqb kqbVar = this.c;
        if (kqbVar != null) {
            kqbVar.e();
            this.c = null;
        }
        this.d = null;
        this.e = false;
        this.l = null;
        this.j = null;
    }
}

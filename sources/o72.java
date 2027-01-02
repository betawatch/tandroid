// default package

import android.os.SystemClock;
import android.text.StaticLayout;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o72 {
    public final View a;
    public final String b;
    public j5b c;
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
    public StaticLayout o;
    public long p;
    public long q;
    public long r;
    public boolean s;

    public o72(View view, String str) {
        this.a = view;
        this.b = str;
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h = uptimeMillis;
        this.n = uptimeMillis;
    }

    public final void a() {
        j5b j5bVar = this.c;
        if (j5bVar != null) {
            j5bVar.f();
            this.c = null;
        }
        this.d = null;
        this.e = false;
        this.l = null;
        this.j = null;
        this.o = null;
    }
}

// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class i9h {
    public static c9h a;

    public static void a(View view, float f, float f2, float f3, float f4) {
        view.setPadding(an.M(f), an.M(f2), an.M(f3), an.M(f4));
    }

    public static synchronized x7h b(m6h m6hVar) {
        x7h x7hVar;
        synchronized (i9h.class) {
            c9h c9hVar = a;
            if (c9hVar == null) {
                c9hVar = new c9h((byte) 0);
                a = c9hVar;
            }
            x7hVar = (x7h) c9hVar.c(m6hVar);
        }
        return x7hVar;
    }
}

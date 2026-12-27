// default package

import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class o03 implements n03, q03 {
    public static o03 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public o03(o03 o03Var) {
        ClipData clipData = (ClipData) o03Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = o03Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            po6.j("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            po6.j("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = o03Var.d;
        this.e = (Uri) o03Var.e;
        this.f = (Bundle) o03Var.f;
    }

    public static synchronized o03 g(Context context) {
        o03 o03Var;
        synchronized (o03.class) {
            o03Var = g;
            if (o03Var == null) {
                o03Var = new o03(context);
                g = o03Var;
            }
        }
        return o03Var;
    }

    @Override // q03
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // q03
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // n03
    public final r03 build() {
        return new r03(new o03(this));
    }

    @Override // n03
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // n03
    public final void d(int i) {
        this.d = i;
    }

    @Override // q03
    public final ContentInfo e() {
        return null;
    }

    @Override // q03
    public final int f() {
        return this.c;
    }

    public final int h() {
        byte b;
        synchronized (this.f) {
            b = this.c;
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(int i) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.e;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            kz7 kz7Var = (kz7) it.next();
            if (kz7Var.a.get() == null) {
                copyOnWriteArrayList.remove(kz7Var);
            }
        }
        synchronized (this.f) {
            if (this.d && this.c == i) {
                return;
            }
            this.d = true;
            this.c = i;
            Iterator it2 = ((CopyOnWriteArrayList) this.e).iterator();
            while (it2.hasNext()) {
                kz7 kz7Var2 = (kz7) it2.next();
                kz7Var2.b.execute(new c57(kz7Var2, (byte) 19));
            }
        }
    }

    @Override // n03
    public final void setExtras(Bundle bundle) {
        this.f = bundle;
    }

    public final String toString() {
        String str;
        switch (this.a) {
            case 1:
                Uri uri = (Uri) this.e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.b).getDescription());
                sb.append(", source=");
                byte b = this.c;
                sb.append(b != 0 ? b != 1 ? b != 2 ? b != 3 ? b != 4 ? b != 5 ? String.valueOf((int) b) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                boolean z = this.d;
                sb.append(z ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(z ? 1 : 0));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return w50.k(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public o03(Context context) {
        Executor a = ig0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new vq7(this, context, (byte) 16));
    }

    public /* synthetic */ o03() {
    }
}

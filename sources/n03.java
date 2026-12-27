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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n03 implements m03, p03 {
    public static n03 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public n03(n03 n03Var) {
        ClipData clipData = (ClipData) n03Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = n03Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            no6.j("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            no6.j("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = n03Var.d;
        this.e = (Uri) n03Var.e;
        this.f = (Bundle) n03Var.f;
    }

    public static synchronized n03 g(Context context) {
        n03 n03Var;
        synchronized (n03.class) {
            n03Var = g;
            if (n03Var == null) {
                n03Var = new n03(context);
                g = n03Var;
            }
        }
        return n03Var;
    }

    @Override // p03
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // p03
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // m03
    public final q03 build() {
        return new q03(new n03(this));
    }

    @Override // m03
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m03
    public final void d(int i) {
        this.d = i;
    }

    @Override // p03
    public final ContentInfo e() {
        return null;
    }

    @Override // p03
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
            wy7 wy7Var = (wy7) it.next();
            if (wy7Var.a.get() == null) {
                copyOnWriteArrayList.remove(wy7Var);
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
                wy7 wy7Var2 = (wy7) it2.next();
                wy7Var2.b.execute(new o47(wy7Var2, (byte) 19));
            }
        }
    }

    @Override // m03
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

    public n03(Context context) {
        Executor a = ig0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new qq7(this, context, (byte) 15));
    }

    public /* synthetic */ n03() {
    }
}

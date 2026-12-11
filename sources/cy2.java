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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cy2 implements by2, ey2 {
    public static cy2 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public cy2(cy2 cy2Var) {
        ClipData clipData = (ClipData) cy2Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = cy2Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            ih6.i("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            ih6.i("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = cy2Var.d;
        this.e = (Uri) cy2Var.e;
        this.f = (Bundle) cy2Var.f;
    }

    public static synchronized cy2 g(Context context) {
        cy2 cy2Var;
        synchronized (cy2.class) {
            cy2Var = g;
            if (cy2Var == null) {
                cy2Var = new cy2(context);
                g = cy2Var;
            }
        }
        return cy2Var;
    }

    @Override // ey2
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // ey2
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // by2
    public final fy2 build() {
        return new fy2(new cy2(this));
    }

    @Override // by2
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // by2
    public final void d(int i) {
        this.d = i;
    }

    @Override // ey2
    public final ContentInfo e() {
        return null;
    }

    @Override // ey2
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
            xq7 xq7Var = (xq7) it.next();
            if (xq7Var.a.get() == null) {
                copyOnWriteArrayList.remove(xq7Var);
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
                xq7 xq7Var2 = (xq7) it2.next();
                xq7Var2.b.execute(new qa7(xq7Var2, (byte) 10));
            }
        }
    }

    @Override // by2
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
                return j10.k(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public cy2(Context context) {
        Executor a = ze0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new fk7(this, context, (byte) 4));
    }

    public /* synthetic */ cy2() {
    }
}

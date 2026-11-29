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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ex2 implements dx2, gx2 {
    public static ex2 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public ex2(ex2 ex2Var) {
        ClipData clipData = (ClipData) ex2Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = ex2Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            no5.i("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            no5.i("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = ex2Var.d;
        this.e = (Uri) ex2Var.e;
        this.f = (Bundle) ex2Var.f;
    }

    public static synchronized ex2 g(Context context) {
        ex2 ex2Var;
        synchronized (ex2.class) {
            ex2Var = g;
            if (ex2Var == null) {
                ex2Var = new ex2(context);
                g = ex2Var;
            }
        }
        return ex2Var;
    }

    @Override // gx2
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // gx2
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // dx2
    public final hx2 build() {
        return new hx2(new ex2(this));
    }

    @Override // dx2
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dx2
    public final void d(int i) {
        this.d = i;
    }

    @Override // gx2
    public final ContentInfo e() {
        return null;
    }

    @Override // gx2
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
            on7 on7Var = (on7) it.next();
            if (on7Var.a.get() == null) {
                copyOnWriteArrayList.remove(on7Var);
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
                on7 on7Var2 = (on7) it2.next();
                on7Var2.b.execute(new c97(on7Var2, (byte) 8));
            }
        }
    }

    @Override // dx2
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
                return b10.k(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public ex2(Context context) {
        Executor a = re0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new sa7(this, context, (byte) 28));
    }

    public /* synthetic */ ex2() {
    }
}

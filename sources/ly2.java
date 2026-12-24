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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ly2 implements ky2, ny2 {
    public static ly2 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public ly2(ly2 ly2Var) {
        ClipData clipData = (ClipData) ly2Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = ly2Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            vi6.i("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            vi6.i("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = ly2Var.d;
        this.e = (Uri) ly2Var.e;
        this.f = (Bundle) ly2Var.f;
    }

    public static synchronized ly2 g(Context context) {
        ly2 ly2Var;
        synchronized (ly2.class) {
            ly2Var = g;
            if (ly2Var == null) {
                ly2Var = new ly2(context);
                g = ly2Var;
            }
        }
        return ly2Var;
    }

    @Override // ny2
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // ny2
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // ky2
    public final oy2 build() {
        return new oy2(new ly2(this));
    }

    @Override // ky2
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ky2
    public final void d(int i) {
        this.d = i;
    }

    @Override // ny2
    public final ContentInfo e() {
        return null;
    }

    @Override // ny2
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
            bt7 bt7Var = (bt7) it.next();
            if (bt7Var.a.get() == null) {
                copyOnWriteArrayList.remove(bt7Var);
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
                bt7 bt7Var2 = (bt7) it2.next();
                bt7Var2.b.execute(new hb7(bt7Var2, (byte) 11));
            }
        }
    }

    @Override // ky2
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
                return o40.l(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public ly2(Context context) {
        Executor a = af0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new im7(this, context, (byte) 6));
    }

    public /* synthetic */ ly2() {
    }
}

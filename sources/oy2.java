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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class oy2 implements ny2, qy2 {
    public static oy2 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public oy2(oy2 oy2Var) {
        ClipData clipData = (ClipData) oy2Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = oy2Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            ji6.j("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            ji6.j("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = oy2Var.d;
        this.e = (Uri) oy2Var.e;
        this.f = (Bundle) oy2Var.f;
    }

    public static synchronized oy2 g(Context context) {
        oy2 oy2Var;
        synchronized (oy2.class) {
            oy2Var = g;
            if (oy2Var == null) {
                oy2Var = new oy2(context);
                g = oy2Var;
            }
        }
        return oy2Var;
    }

    @Override // qy2
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // qy2
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // ny2
    public final ry2 build() {
        return new ry2(new oy2(this));
    }

    @Override // ny2
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ny2
    public final void d(int i) {
        this.d = i;
    }

    @Override // qy2
    public final ContentInfo e() {
        return null;
    }

    @Override // qy2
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
            zr7 zr7Var = (zr7) it.next();
            if (zr7Var.a.get() == null) {
                copyOnWriteArrayList.remove(zr7Var);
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
                zr7 zr7Var2 = (zr7) it2.next();
                zr7Var2.b.execute(new da7(zr7Var2, (byte) 12));
            }
        }
    }

    @Override // ny2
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

    public oy2(Context context) {
        Executor a = af0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new il7(this, context, (byte) 4));
    }

    public /* synthetic */ oy2() {
    }
}

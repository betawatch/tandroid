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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fy2 implements ey2, hy2 {
    public static fy2 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public fy2(fy2 fy2Var) {
        ClipData clipData = (ClipData) fy2Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = fy2Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            jh6.j("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            jh6.j("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = fy2Var.d;
        this.e = (Uri) fy2Var.e;
        this.f = (Bundle) fy2Var.f;
    }

    public static synchronized fy2 g(Context context) {
        fy2 fy2Var;
        synchronized (fy2.class) {
            fy2Var = g;
            if (fy2Var == null) {
                fy2Var = new fy2(context);
                g = fy2Var;
            }
        }
        return fy2Var;
    }

    @Override // hy2
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // hy2
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // ey2
    public final iy2 build() {
        return new iy2(new fy2(this));
    }

    @Override // ey2
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ey2
    public final void d(int i) {
        this.d = i;
    }

    @Override // hy2
    public final ContentInfo e() {
        return null;
    }

    @Override // hy2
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
            kr7 kr7Var = (kr7) it.next();
            if (kr7Var.a.get() == null) {
                copyOnWriteArrayList.remove(kr7Var);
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
                kr7 kr7Var2 = (kr7) it2.next();
                kr7Var2.b.execute(new o97(kr7Var2, (byte) 12));
            }
        }
    }

    @Override // ey2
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
                return k10.k(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public fy2(Context context) {
        Executor a = ze0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new sk7(this, context, (byte) 4));
    }

    public /* synthetic */ fy2() {
    }
}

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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cx2 implements bx2, ex2 {
    public static cx2 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public cx2(cx2 cx2Var) {
        ClipData clipData = (ClipData) cx2Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = cx2Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            te6.i("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            te6.i("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = cx2Var.d;
        this.e = (Uri) cx2Var.e;
        this.f = (Bundle) cx2Var.f;
    }

    public static synchronized cx2 g(Context context) {
        cx2 cx2Var;
        synchronized (cx2.class) {
            cx2Var = g;
            if (cx2Var == null) {
                cx2Var = new cx2(context);
                g = cx2Var;
            }
        }
        return cx2Var;
    }

    @Override // ex2
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // ex2
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // bx2
    public final fx2 build() {
        return new fx2(new cx2(this));
    }

    @Override // bx2
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bx2
    public final void d(int i) {
        this.d = i;
    }

    @Override // ex2
    public final ContentInfo e() {
        return null;
    }

    @Override // ex2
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
            vo7 vo7Var = (vo7) it.next();
            if (vo7Var.a.get() == null) {
                copyOnWriteArrayList.remove(vo7Var);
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
                vo7 vo7Var2 = (vo7) it2.next();
                vo7Var2.b.execute(new ja7(vo7Var2, (byte) 8));
            }
        }
    }

    @Override // bx2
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
                return m00.k(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public cx2(Context context) {
        Executor a = be0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new dc7(this, context, (byte) 28));
    }

    public /* synthetic */ cx2() {
    }
}

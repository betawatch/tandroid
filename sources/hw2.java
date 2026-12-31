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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hw2 implements gw2, jw2 {
    public static hw2 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public hw2(hw2 hw2Var) {
        ClipData clipData = (ClipData) hw2Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = hw2Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            qf6.j("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            qf6.j("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = hw2Var.d;
        this.e = (Uri) hw2Var.e;
        this.f = (Bundle) hw2Var.f;
    }

    public static synchronized hw2 g(Context context) {
        hw2 hw2Var;
        synchronized (hw2.class) {
            hw2Var = g;
            if (hw2Var == null) {
                hw2Var = new hw2(context);
                g = hw2Var;
            }
        }
        return hw2Var;
    }

    @Override // jw2
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // jw2
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // gw2
    public final kw2 build() {
        return new kw2(new hw2(this));
    }

    @Override // gw2
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gw2
    public final void d(int i) {
        this.d = i;
    }

    @Override // jw2
    public final ContentInfo e() {
        return null;
    }

    @Override // jw2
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
            dp7 dp7Var = (dp7) it.next();
            if (dp7Var.a.get() == null) {
                copyOnWriteArrayList.remove(dp7Var);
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
                dp7 dp7Var2 = (dp7) it2.next();
                dp7Var2.b.execute(new pt6(dp7Var2, (byte) 20));
            }
        }
    }

    @Override // gw2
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
                return c50.k(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public hw2(Context context) {
        Executor a = jf0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new zf7(this, context, (byte) 18));
    }

    public /* synthetic */ hw2() {
    }
}

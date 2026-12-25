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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u03 implements t03, w03 {
    public static u03 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public u03(u03 u03Var) {
        ClipData clipData = (ClipData) u03Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = u03Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            to6.k("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            to6.k("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = u03Var.d;
        this.e = (Uri) u03Var.e;
        this.f = (Bundle) u03Var.f;
    }

    public static synchronized u03 g(Context context) {
        u03 u03Var;
        synchronized (u03.class) {
            u03Var = g;
            if (u03Var == null) {
                u03Var = new u03(context);
                g = u03Var;
            }
        }
        return u03Var;
    }

    @Override // w03
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // w03
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // t03
    public final x03 build() {
        return new x03(new u03(this));
    }

    @Override // t03
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // t03
    public final void d(int i) {
        this.d = i;
    }

    @Override // w03
    public final ContentInfo e() {
        return null;
    }

    @Override // w03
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
            zy7 zy7Var = (zy7) it.next();
            if (zy7Var.a.get() == null) {
                copyOnWriteArrayList.remove(zy7Var);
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
                zy7 zy7Var2 = (zy7) it2.next();
                zy7Var2.b.execute(new r17(zy7Var2, (byte) 21));
            }
        }
    }

    @Override // t03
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
                return y50.k(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public u03(Context context) {
        Executor a = lg0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new wq7(this, context, (byte) 15));
    }

    public /* synthetic */ u03() {
    }
}

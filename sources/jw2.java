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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jw2 implements iw2, lw2 {
    public static jw2 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public jw2(jw2 jw2Var) {
        ClipData clipData = (ClipData) jw2Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = jw2Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            wd6.i("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            wd6.i("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = jw2Var.d;
        this.e = (Uri) jw2Var.e;
        this.f = (Bundle) jw2Var.f;
    }

    public static synchronized jw2 g(Context context) {
        jw2 jw2Var;
        synchronized (jw2.class) {
            jw2Var = g;
            if (jw2Var == null) {
                jw2Var = new jw2(context);
                g = jw2Var;
            }
        }
        return jw2Var;
    }

    @Override // lw2
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // lw2
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // iw2
    public final mw2 build() {
        return new mw2(new jw2(this));
    }

    @Override // iw2
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // iw2
    public final void d(int i) {
        this.d = i;
    }

    @Override // lw2
    public final ContentInfo e() {
        return null;
    }

    @Override // lw2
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
            vn7 vn7Var = (vn7) it.next();
            if (vn7Var.a.get() == null) {
                copyOnWriteArrayList.remove(vn7Var);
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
                vn7 vn7Var2 = (vn7) it2.next();
                vn7Var2.b.execute(new qg7(vn7Var2, (byte) 5));
            }
        }
    }

    @Override // iw2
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
                return b00.k(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public jw2(Context context) {
        Executor a = rd0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new ya7(this, context, (byte) 28));
    }

    public /* synthetic */ jw2() {
    }
}

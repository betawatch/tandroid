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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jv2 implements iv2, lv2 {
    public static jv2 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public jv2(jv2 jv2Var) {
        ClipData clipData = (ClipData) jv2Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = jv2Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            ld6.l("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            ld6.l("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = jv2Var.d;
        this.e = (Uri) jv2Var.e;
        this.f = (Bundle) jv2Var.f;
    }

    public static synchronized jv2 g(Context context) {
        jv2 jv2Var;
        synchronized (jv2.class) {
            jv2Var = g;
            if (jv2Var == null) {
                jv2Var = new jv2(context);
                g = jv2Var;
            }
        }
        return jv2Var;
    }

    @Override // lv2
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // lv2
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // iv2
    public final mv2 build() {
        return new mv2(new jv2(this));
    }

    @Override // iv2
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // iv2
    public final void d(int i) {
        this.d = i;
    }

    @Override // lv2
    public final ContentInfo e() {
        return null;
    }

    @Override // lv2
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
            pm7 pm7Var = (pm7) it.next();
            if (pm7Var.a.get() == null) {
                copyOnWriteArrayList.remove(pm7Var);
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
                pm7 pm7Var2 = (pm7) it2.next();
                pm7Var2.b.execute(new ht6(pm7Var2, (byte) 19));
            }
        }
    }

    @Override // iv2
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
                return b50.k(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public jv2(Context context) {
        Executor a = if0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new kd7(this, context, (byte) 18));
    }

    public /* synthetic */ jv2() {
    }
}

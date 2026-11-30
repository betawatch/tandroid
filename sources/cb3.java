// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cb3 implements t73 {
    public final Context a;
    public final ArrayList b;
    public final t73 c;
    public yb4 d;
    public kx e;
    public ew2 f;
    public t73 h;
    public jcc n;
    public m73 r;
    public l69 s;
    public t73 w;

    public cb3(Context context, t73 t73Var) {
        this.a = context.getApplicationContext();
        t73Var.getClass();
        this.c = t73Var;
        this.b = new ArrayList();
    }

    public static void f(t73 t73Var, t6c t6cVar) {
        if (t73Var != null) {
            t73Var.addTransferListener(t6cVar);
        }
    }

    public final void a(t73 t73Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            t73Var.addTransferListener((t6c) arrayList.get(i));
            i++;
        }
    }

    @Override // t73
    public final void addTransferListener(t6c t6cVar) {
        t6cVar.getClass();
        this.c.addTransferListener(t6cVar);
        this.b.add(t6cVar);
        f(this.d, t6cVar);
        f(this.e, t6cVar);
        f(this.f, t6cVar);
        f(this.h, t6cVar);
        f(this.n, t6cVar);
        f(this.r, t6cVar);
        f(this.s, t6cVar);
    }

    @Override // t73
    public final void close() {
        t73 t73Var = this.w;
        if (t73Var != null) {
            try {
                t73Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // t73
    public final Map getResponseHeaders() {
        t73 t73Var = this.w;
        return t73Var == null ? Collections.EMPTY_MAP : t73Var.getResponseHeaders();
    }

    @Override // t73
    public final Uri getUri() {
        t73 t73Var = this.w;
        if (t73Var == null) {
            return null;
        }
        return t73Var.getUri();
    }

    @Override // t73
    public final long open(z73 z73Var) {
        t73 t73Var;
        u0f.p(this.w == null);
        Uri uri = z73Var.a;
        String scheme = uri.getScheme();
        String str = egc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    yb4 yb4Var = new yb4(false);
                    this.d = yb4Var;
                    a(yb4Var);
                }
                t73Var = this.d;
                this.w = t73Var;
            } else {
                if (this.e == null) {
                    kx kxVar = new kx(context);
                    this.e = kxVar;
                    a(kxVar);
                }
                t73Var = this.e;
                this.w = t73Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                kx kxVar2 = new kx(context);
                this.e = kxVar2;
                a(kxVar2);
            }
            t73Var = this.e;
            this.w = t73Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                ew2 ew2Var = new ew2(context);
                this.f = ew2Var;
                a(ew2Var);
            }
            t73Var = this.f;
            this.w = t73Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            t73 t73Var2 = this.c;
            if (equals) {
                t73Var = this.h;
                if (t73Var == null) {
                    try {
                        t73 t73Var3 = (t73) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = t73Var3;
                        a(t73Var3);
                    } catch (ClassNotFoundException unused) {
                        xjd.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        fhc.g("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    t73 t73Var4 = this.h;
                    if (t73Var4 == null) {
                        this.h = t73Var2;
                    } else {
                        t73Var2 = t73Var4;
                    }
                    t73Var = t73Var2;
                }
                this.w = t73Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    jcc jccVar = new jcc();
                    this.n = jccVar;
                    a(jccVar);
                }
                t73Var = this.n;
                this.w = t73Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    m73 m73Var = new m73(false);
                    this.r = m73Var;
                    a(m73Var);
                }
                t73Var = this.r;
                this.w = t73Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    l69 l69Var = new l69(context);
                    this.s = l69Var;
                    a(l69Var);
                }
                t73Var = this.s;
                this.w = t73Var;
            } else {
                this.w = t73Var2;
                t73Var = t73Var2;
            }
        }
        return t73Var.open(z73Var);
    }

    @Override // l73
    public final int read(byte[] bArr, int i, int i2) {
        t73 t73Var = this.w;
        t73Var.getClass();
        return t73Var.read(bArr, i, i2);
    }
}

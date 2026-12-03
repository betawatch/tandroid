// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qc3 implements h93 {
    public final Context a;
    public final ArrayList b;
    public final h93 c;
    public pd4 d;
    public xx e;
    public rx2 f;
    public h93 h;
    public lec n;
    public a93 r;
    public h89 s;
    public h93 w;

    public qc3(Context context, h93 h93Var) {
        this.a = context.getApplicationContext();
        h93Var.getClass();
        this.c = h93Var;
        this.b = new ArrayList();
    }

    public static void f(h93 h93Var, t8c t8cVar) {
        if (h93Var != null) {
            h93Var.addTransferListener(t8cVar);
        }
    }

    public final void a(h93 h93Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            h93Var.addTransferListener((t8c) arrayList.get(i));
            i++;
        }
    }

    @Override // h93
    public final void addTransferListener(t8c t8cVar) {
        t8cVar.getClass();
        this.c.addTransferListener(t8cVar);
        this.b.add(t8cVar);
        f(this.d, t8cVar);
        f(this.e, t8cVar);
        f(this.f, t8cVar);
        f(this.h, t8cVar);
        f(this.n, t8cVar);
        f(this.r, t8cVar);
        f(this.s, t8cVar);
    }

    @Override // h93
    public final void close() {
        h93 h93Var = this.w;
        if (h93Var != null) {
            try {
                h93Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // h93
    public final Map getResponseHeaders() {
        h93 h93Var = this.w;
        return h93Var == null ? Collections.EMPTY_MAP : h93Var.getResponseHeaders();
    }

    @Override // h93
    public final Uri getUri() {
        h93 h93Var = this.w;
        if (h93Var == null) {
            return null;
        }
        return h93Var.getUri();
    }

    @Override // h93
    public final long open(n93 n93Var) {
        h93 h93Var;
        v2f.p(this.w == null);
        Uri uri = n93Var.a;
        String scheme = uri.getScheme();
        String str = hic.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    pd4 pd4Var = new pd4(false);
                    this.d = pd4Var;
                    a(pd4Var);
                }
                h93Var = this.d;
                this.w = h93Var;
            } else {
                if (this.e == null) {
                    xx xxVar = new xx(context);
                    this.e = xxVar;
                    a(xxVar);
                }
                h93Var = this.e;
                this.w = h93Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                xx xxVar2 = new xx(context);
                this.e = xxVar2;
                a(xxVar2);
            }
            h93Var = this.e;
            this.w = h93Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                rx2 rx2Var = new rx2(context);
                this.f = rx2Var;
                a(rx2Var);
            }
            h93Var = this.f;
            this.w = h93Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            h93 h93Var2 = this.c;
            if (equals) {
                h93Var = this.h;
                if (h93Var == null) {
                    try {
                        h93 h93Var3 = (h93) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = h93Var3;
                        a(h93Var3);
                    } catch (ClassNotFoundException unused) {
                        amd.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        rkc.f("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    h93 h93Var4 = this.h;
                    if (h93Var4 == null) {
                        this.h = h93Var2;
                    } else {
                        h93Var2 = h93Var4;
                    }
                    h93Var = h93Var2;
                }
                this.w = h93Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    lec lecVar = new lec();
                    this.n = lecVar;
                    a(lecVar);
                }
                h93Var = this.n;
                this.w = h93Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    a93 a93Var = new a93(false);
                    this.r = a93Var;
                    a(a93Var);
                }
                h93Var = this.r;
                this.w = h93Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    h89 h89Var = new h89(context);
                    this.s = h89Var;
                    a(h89Var);
                }
                h93Var = this.s;
                this.w = h93Var;
            } else {
                this.w = h93Var2;
                h93Var = h93Var2;
            }
        }
        return h93Var.open(n93Var);
    }

    @Override // z83
    public final int read(byte[] bArr, int i, int i2) {
        h93 h93Var = this.w;
        h93Var.getClass();
        return h93Var.read(bArr, i, i2);
    }
}

// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pc3 implements g93 {
    public final Context a;
    public final ArrayList b;
    public final g93 c;
    public yd4 d;
    public xx e;
    public qx2 f;
    public g93 h;
    public agc n;
    public z83 r;
    public q99 s;
    public g93 w;

    public pc3(Context context, g93 g93Var) {
        this.a = context.getApplicationContext();
        g93Var.getClass();
        this.c = g93Var;
        this.b = new ArrayList();
    }

    public static void f(g93 g93Var, hac hacVar) {
        if (g93Var != null) {
            g93Var.addTransferListener(hacVar);
        }
    }

    public final void a(g93 g93Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            g93Var.addTransferListener((hac) arrayList.get(i));
            i++;
        }
    }

    @Override // g93
    public final void addTransferListener(hac hacVar) {
        hacVar.getClass();
        this.c.addTransferListener(hacVar);
        this.b.add(hacVar);
        f(this.d, hacVar);
        f(this.e, hacVar);
        f(this.f, hacVar);
        f(this.h, hacVar);
        f(this.n, hacVar);
        f(this.r, hacVar);
        f(this.s, hacVar);
    }

    @Override // g93
    public final void close() {
        g93 g93Var = this.w;
        if (g93Var != null) {
            try {
                g93Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // g93
    public final Map getResponseHeaders() {
        g93 g93Var = this.w;
        return g93Var == null ? Collections.EMPTY_MAP : g93Var.getResponseHeaders();
    }

    @Override // g93
    public final Uri getUri() {
        g93 g93Var = this.w;
        if (g93Var == null) {
            return null;
        }
        return g93Var.getUri();
    }

    @Override // g93
    public final long open(m93 m93Var) {
        g93 g93Var;
        q4f.p(this.w == null);
        Uri uri = m93Var.a;
        String scheme = uri.getScheme();
        String str = wjc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    yd4 yd4Var = new yd4(false);
                    this.d = yd4Var;
                    a(yd4Var);
                }
                g93Var = this.d;
                this.w = g93Var;
            } else {
                if (this.e == null) {
                    xx xxVar = new xx(context);
                    this.e = xxVar;
                    a(xxVar);
                }
                g93Var = this.e;
                this.w = g93Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                xx xxVar2 = new xx(context);
                this.e = xxVar2;
                a(xxVar2);
            }
            g93Var = this.e;
            this.w = g93Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                qx2 qx2Var = new qx2(context);
                this.f = qx2Var;
                a(qx2Var);
            }
            g93Var = this.f;
            this.w = g93Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            g93 g93Var2 = this.c;
            if (equals) {
                g93Var = this.h;
                if (g93Var == null) {
                    try {
                        g93 g93Var3 = (g93) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = g93Var3;
                        a(g93Var3);
                    } catch (ClassNotFoundException unused) {
                        qnd.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        ucc.g("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    g93 g93Var4 = this.h;
                    if (g93Var4 == null) {
                        this.h = g93Var2;
                    } else {
                        g93Var2 = g93Var4;
                    }
                    g93Var = g93Var2;
                }
                this.w = g93Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    agc agcVar = new agc();
                    this.n = agcVar;
                    a(agcVar);
                }
                g93Var = this.n;
                this.w = g93Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    z83 z83Var = new z83(false);
                    this.r = z83Var;
                    a(z83Var);
                }
                g93Var = this.r;
                this.w = g93Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    q99 q99Var = new q99(context);
                    this.s = q99Var;
                    a(q99Var);
                }
                g93Var = this.s;
                this.w = g93Var;
            } else {
                this.w = g93Var2;
                g93Var = g93Var2;
            }
        }
        return g93Var.open(m93Var);
    }

    @Override // y83
    public final int read(byte[] bArr, int i, int i2) {
        g93 g93Var = this.w;
        g93Var.getClass();
        return g93Var.read(bArr, i, i2);
    }
}

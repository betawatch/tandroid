// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class pc3 implements g93 {
    public final Context a;
    public final ArrayList b;
    public final g93 c;
    public pd4 d;
    public wx e;
    public qx2 f;
    public g93 h;
    public lec n;
    public z83 r;
    public h89 s;
    public g93 w;

    public pc3(Context context, g93 g93Var) {
        this.a = context.getApplicationContext();
        g93Var.getClass();
        this.c = g93Var;
        this.b = new ArrayList();
    }

    public static void f(g93 g93Var, t8c t8cVar) {
        if (g93Var != null) {
            g93Var.addTransferListener(t8cVar);
        }
    }

    public final void a(g93 g93Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            g93Var.addTransferListener((t8c) arrayList.get(i));
            i++;
        }
    }

    @Override // g93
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
        w2f.p(this.w == null);
        Uri uri = m93Var.a;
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
                g93Var = this.d;
                this.w = g93Var;
            } else {
                if (this.e == null) {
                    wx wxVar = new wx(context);
                    this.e = wxVar;
                    a(wxVar);
                }
                g93Var = this.e;
                this.w = g93Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                wx wxVar2 = new wx(context);
                this.e = wxVar2;
                a(wxVar2);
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
                        bmd.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        rkc.f("Error instantiating RTMP extension", e);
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
                    lec lecVar = new lec();
                    this.n = lecVar;
                    a(lecVar);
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
                    h89 h89Var = new h89(context);
                    this.s = h89Var;
                    a(h89Var);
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

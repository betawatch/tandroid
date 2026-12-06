// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uc3 implements l93 {
    public final Context a;
    public final ArrayList b;
    public final l93 c;
    public ce4 d;
    public dy e;
    public vx2 f;
    public l93 h;
    public hgc n;
    public e93 r;
    public z99 s;
    public l93 w;

    public uc3(Context context, l93 l93Var) {
        this.a = context.getApplicationContext();
        l93Var.getClass();
        this.c = l93Var;
        this.b = new ArrayList();
    }

    public static void e(l93 l93Var, nac nacVar) {
        if (l93Var != null) {
            l93Var.addTransferListener(nacVar);
        }
    }

    public final void a(l93 l93Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            l93Var.addTransferListener((nac) arrayList.get(i));
            i++;
        }
    }

    @Override // l93
    public final void addTransferListener(nac nacVar) {
        nacVar.getClass();
        this.c.addTransferListener(nacVar);
        this.b.add(nacVar);
        e(this.d, nacVar);
        e(this.e, nacVar);
        e(this.f, nacVar);
        e(this.h, nacVar);
        e(this.n, nacVar);
        e(this.r, nacVar);
        e(this.s, nacVar);
    }

    @Override // l93
    public final void close() {
        l93 l93Var = this.w;
        if (l93Var != null) {
            try {
                l93Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // l93
    public final Map getResponseHeaders() {
        l93 l93Var = this.w;
        return l93Var == null ? Collections.EMPTY_MAP : l93Var.getResponseHeaders();
    }

    @Override // l93
    public final Uri getUri() {
        l93 l93Var = this.w;
        if (l93Var == null) {
            return null;
        }
        return l93Var.getUri();
    }

    @Override // l93
    public final long open(r93 r93Var) {
        l93 l93Var;
        u4f.p(this.w == null);
        Uri uri = r93Var.a;
        String scheme = uri.getScheme();
        String str = dkc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    ce4 ce4Var = new ce4(false);
                    this.d = ce4Var;
                    a(ce4Var);
                }
                l93Var = this.d;
                this.w = l93Var;
            } else {
                if (this.e == null) {
                    dy dyVar = new dy(context);
                    this.e = dyVar;
                    a(dyVar);
                }
                l93Var = this.e;
                this.w = l93Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                dy dyVar2 = new dy(context);
                this.e = dyVar2;
                a(dyVar2);
            }
            l93Var = this.e;
            this.w = l93Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                vx2 vx2Var = new vx2(context);
                this.f = vx2Var;
                a(vx2Var);
            }
            l93Var = this.f;
            this.w = l93Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            l93 l93Var2 = this.c;
            if (equals) {
                l93Var = this.h;
                if (l93Var == null) {
                    try {
                        l93 l93Var3 = (l93) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = l93Var3;
                        a(l93Var3);
                    } catch (ClassNotFoundException unused) {
                        vnd.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        lec.g("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    l93 l93Var4 = this.h;
                    if (l93Var4 == null) {
                        this.h = l93Var2;
                    } else {
                        l93Var2 = l93Var4;
                    }
                    l93Var = l93Var2;
                }
                this.w = l93Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    hgc hgcVar = new hgc();
                    this.n = hgcVar;
                    a(hgcVar);
                }
                l93Var = this.n;
                this.w = l93Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    e93 e93Var = new e93(false);
                    this.r = e93Var;
                    a(e93Var);
                }
                l93Var = this.r;
                this.w = l93Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    z99 z99Var = new z99(context);
                    this.s = z99Var;
                    a(z99Var);
                }
                l93Var = this.s;
                this.w = l93Var;
            } else {
                this.w = l93Var2;
                l93Var = l93Var2;
            }
        }
        return l93Var.open(r93Var);
    }

    @Override // d93
    public final int read(byte[] bArr, int i, int i2) {
        l93 l93Var = this.w;
        l93Var.getClass();
        return l93Var.read(bArr, i, i2);
    }
}

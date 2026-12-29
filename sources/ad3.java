// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ad3 implements i93 {
    public final Context a;
    public final ArrayList b;
    public final i93 c;
    public pf4 d;
    public ty e;
    public rx2 f;
    public i93 h;
    public e7f n;
    public b93 r;
    public fd9 s;
    public i93 w;

    public ad3(Context context, i93 i93Var) {
        this.a = context.getApplicationContext();
        i93Var.getClass();
        this.c = i93Var;
        this.b = new ArrayList();
    }

    public static void b(i93 i93Var, b1f b1fVar) {
        if (i93Var != null) {
            i93Var.addTransferListener(b1fVar);
        }
    }

    public final void a(i93 i93Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            i93Var.addTransferListener((b1f) arrayList.get(i));
            i++;
        }
    }

    @Override // i93
    public final void addTransferListener(b1f b1fVar) {
        b1fVar.getClass();
        this.c.addTransferListener(b1fVar);
        this.b.add(b1fVar);
        b(this.d, b1fVar);
        b(this.e, b1fVar);
        b(this.f, b1fVar);
        b(this.h, b1fVar);
        b(this.n, b1fVar);
        b(this.r, b1fVar);
        b(this.s, b1fVar);
    }

    @Override // i93
    public final void close() {
        i93 i93Var = this.w;
        if (i93Var != null) {
            try {
                i93Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // i93
    public final Map getResponseHeaders() {
        i93 i93Var = this.w;
        return i93Var == null ? Collections.EMPTY_MAP : i93Var.getResponseHeaders();
    }

    @Override // i93
    public final Uri getUri() {
        i93 i93Var = this.w;
        if (i93Var == null) {
            return null;
        }
        return i93Var.getUri();
    }

    @Override // i93
    public final long open(o93 o93Var) {
        i93 i93Var;
        wyh.q(this.w == null);
        Uri uri = o93Var.a;
        String scheme = uri.getScheme();
        String str = lbf.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    pf4 pf4Var = new pf4(false);
                    this.d = pf4Var;
                    a(pf4Var);
                }
                i93Var = this.d;
                this.w = i93Var;
            } else {
                if (this.e == null) {
                    ty tyVar = new ty(context);
                    this.e = tyVar;
                    a(tyVar);
                }
                i93Var = this.e;
                this.w = i93Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                ty tyVar2 = new ty(context);
                this.e = tyVar2;
                a(tyVar2);
            }
            i93Var = this.e;
            this.w = i93Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                rx2 rx2Var = new rx2(context);
                this.f = rx2Var;
                a(rx2Var);
            }
            i93Var = this.f;
            this.w = i93Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            i93 i93Var2 = this.c;
            if (equals) {
                i93Var = this.h;
                if (i93Var == null) {
                    try {
                        i93 i93Var3 = (i93) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = i93Var3;
                        a(i93Var3);
                    } catch (ClassNotFoundException unused) {
                        tgg.g("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        cze.g("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    i93 i93Var4 = this.h;
                    if (i93Var4 == null) {
                        this.h = i93Var2;
                    } else {
                        i93Var2 = i93Var4;
                    }
                    i93Var = i93Var2;
                }
                this.w = i93Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    e7f e7fVar = new e7f();
                    this.n = e7fVar;
                    a(e7fVar);
                }
                i93Var = this.n;
                this.w = i93Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    b93 b93Var = new b93(false);
                    this.r = b93Var;
                    a(b93Var);
                }
                i93Var = this.r;
                this.w = i93Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    fd9 fd9Var = new fd9(context);
                    this.s = fd9Var;
                    a(fd9Var);
                }
                i93Var = this.s;
                this.w = i93Var;
            } else {
                this.w = i93Var2;
                i93Var = i93Var2;
            }
        }
        return i93Var.open(o93Var);
    }

    @Override // a93
    public final int read(byte[] bArr, int i, int i2) {
        i93 i93Var = this.w;
        i93Var.getClass();
        return i93Var.read(bArr, i, i2);
    }
}

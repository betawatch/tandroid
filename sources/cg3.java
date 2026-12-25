// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cg3 implements kc3 {
    public final Context a;
    public final ArrayList b;
    public final kc3 c;
    public lj4 d;
    public kz e;
    public p03 f;
    public kc3 h;
    public hsc n;
    public dc3 r;
    public sj9 s;
    public kc3 w;

    public cg3(Context context, kc3 kc3Var) {
        this.a = context.getApplicationContext();
        kc3Var.getClass();
        this.c = kc3Var;
        this.b = new ArrayList();
    }

    public static void b(kc3 kc3Var, kmc kmcVar) {
        if (kc3Var != null) {
            kc3Var.addTransferListener(kmcVar);
        }
    }

    public final void a(kc3 kc3Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            kc3Var.addTransferListener((kmc) arrayList.get(i));
            i++;
        }
    }

    @Override // kc3
    public final void addTransferListener(kmc kmcVar) {
        kmcVar.getClass();
        this.c.addTransferListener(kmcVar);
        this.b.add(kmcVar);
        b(this.d, kmcVar);
        b(this.e, kmcVar);
        b(this.f, kmcVar);
        b(this.h, kmcVar);
        b(this.n, kmcVar);
        b(this.r, kmcVar);
        b(this.s, kmcVar);
    }

    @Override // kc3
    public final void close() {
        kc3 kc3Var = this.w;
        if (kc3Var != null) {
            try {
                kc3Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // kc3
    public final Map getResponseHeaders() {
        kc3 kc3Var = this.w;
        return kc3Var == null ? Collections.EMPTY_MAP : kc3Var.getResponseHeaders();
    }

    @Override // kc3
    public final Uri getUri() {
        kc3 kc3Var = this.w;
        if (kc3Var == null) {
            return null;
        }
        return kc3Var.getUri();
    }

    @Override // kc3
    public final long open(qc3 qc3Var) {
        kc3 kc3Var;
        tjf.q(this.w == null);
        Uri uri = qc3Var.a;
        String scheme = uri.getScheme();
        String str = swc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    lj4 lj4Var = new lj4(false);
                    this.d = lj4Var;
                    a(lj4Var);
                }
                kc3Var = this.d;
                this.w = kc3Var;
            } else {
                if (this.e == null) {
                    kz kzVar = new kz(context);
                    this.e = kzVar;
                    a(kzVar);
                }
                kc3Var = this.e;
                this.w = kc3Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                kz kzVar2 = new kz(context);
                this.e = kzVar2;
                a(kzVar2);
            }
            kc3Var = this.e;
            this.w = kc3Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                p03 p03Var = new p03(context);
                this.f = p03Var;
                a(p03Var);
            }
            kc3Var = this.f;
            this.w = kc3Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            kc3 kc3Var2 = this.c;
            if (equals) {
                kc3Var = this.h;
                if (kc3Var == null) {
                    try {
                        kc3 kc3Var3 = (kc3) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = kc3Var3;
                        a(kc3Var3);
                    } catch (ClassNotFoundException unused) {
                        b2e.g("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        qac.h("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    kc3 kc3Var4 = this.h;
                    if (kc3Var4 == null) {
                        this.h = kc3Var2;
                    } else {
                        kc3Var2 = kc3Var4;
                    }
                    kc3Var = kc3Var2;
                }
                this.w = kc3Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    hsc hscVar = new hsc();
                    this.n = hscVar;
                    a(hscVar);
                }
                kc3Var = this.n;
                this.w = kc3Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    dc3 dc3Var = new dc3(false);
                    this.r = dc3Var;
                    a(dc3Var);
                }
                kc3Var = this.r;
                this.w = kc3Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    sj9 sj9Var = new sj9(context);
                    this.s = sj9Var;
                    a(sj9Var);
                }
                kc3Var = this.s;
                this.w = kc3Var;
            } else {
                this.w = kc3Var2;
                kc3Var = kc3Var2;
            }
        }
        return kc3Var.open(qc3Var);
    }

    @Override // cc3
    public final int read(byte[] bArr, int i, int i2) {
        kc3 kc3Var = this.w;
        kc3Var.getClass();
        return kc3Var.read(bArr, i, i2);
    }
}

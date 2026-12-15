// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ld3 implements ca3 {
    public final Context a;
    public final ArrayList b;
    public final ca3 c;
    public we4 d;
    public iy e;
    public jy2 f;
    public ca3 h;
    public ric n;
    public v93 r;
    public ac9 s;
    public ca3 w;

    public ld3(Context context, ca3 ca3Var) {
        this.a = context.getApplicationContext();
        ca3Var.getClass();
        this.c = ca3Var;
        this.b = new ArrayList();
    }

    public static void c(ca3 ca3Var, ddc ddcVar) {
        if (ca3Var != null) {
            ca3Var.addTransferListener(ddcVar);
        }
    }

    public final void a(ca3 ca3Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            ca3Var.addTransferListener((ddc) arrayList.get(i));
            i++;
        }
    }

    @Override // ca3
    public final void addTransferListener(ddc ddcVar) {
        ddcVar.getClass();
        this.c.addTransferListener(ddcVar);
        this.b.add(ddcVar);
        c(this.d, ddcVar);
        c(this.e, ddcVar);
        c(this.f, ddcVar);
        c(this.h, ddcVar);
        c(this.n, ddcVar);
        c(this.r, ddcVar);
        c(this.s, ddcVar);
    }

    @Override // ca3
    public final void close() {
        ca3 ca3Var = this.w;
        if (ca3Var != null) {
            try {
                ca3Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // ca3
    public final Map getResponseHeaders() {
        ca3 ca3Var = this.w;
        return ca3Var == null ? Collections.EMPTY_MAP : ca3Var.getResponseHeaders();
    }

    @Override // ca3
    public final Uri getUri() {
        ca3 ca3Var = this.w;
        if (ca3Var == null) {
            return null;
        }
        return ca3Var.getUri();
    }

    @Override // ca3
    public final long open(ia3 ia3Var) {
        ca3 ca3Var;
        m7f.p(this.w == null);
        Uri uri = ia3Var.a;
        String scheme = uri.getScheme();
        String str = pmc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    we4 we4Var = new we4(false);
                    this.d = we4Var;
                    a(we4Var);
                }
                ca3Var = this.d;
                this.w = ca3Var;
            } else {
                if (this.e == null) {
                    iy iyVar = new iy(context);
                    this.e = iyVar;
                    a(iyVar);
                }
                ca3Var = this.e;
                this.w = ca3Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                iy iyVar2 = new iy(context);
                this.e = iyVar2;
                a(iyVar2);
            }
            ca3Var = this.e;
            this.w = ca3Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                jy2 jy2Var = new jy2(context);
                this.f = jy2Var;
                a(jy2Var);
            }
            ca3Var = this.f;
            this.w = ca3Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            ca3 ca3Var2 = this.c;
            if (equals) {
                ca3Var = this.h;
                if (ca3Var == null) {
                    try {
                        ca3 ca3Var3 = (ca3) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = ca3Var3;
                        a(ca3Var3);
                    } catch (ClassNotFoundException unused) {
                        lqd.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        pfc.h("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    ca3 ca3Var4 = this.h;
                    if (ca3Var4 == null) {
                        this.h = ca3Var2;
                    } else {
                        ca3Var2 = ca3Var4;
                    }
                    ca3Var = ca3Var2;
                }
                this.w = ca3Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    ric ricVar = new ric();
                    this.n = ricVar;
                    a(ricVar);
                }
                ca3Var = this.n;
                this.w = ca3Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    v93 v93Var = new v93(false);
                    this.r = v93Var;
                    a(v93Var);
                }
                ca3Var = this.r;
                this.w = ca3Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    ac9 ac9Var = new ac9(context);
                    this.s = ac9Var;
                    a(ac9Var);
                }
                ca3Var = this.s;
                this.w = ca3Var;
            } else {
                this.w = ca3Var2;
                ca3Var = ca3Var2;
            }
        }
        return ca3Var.open(ia3Var);
    }

    @Override // u93
    public final int read(byte[] bArr, int i, int i2) {
        ca3 ca3Var = this.w;
        ca3Var.getClass();
        return ca3Var.read(bArr, i, i2);
    }
}

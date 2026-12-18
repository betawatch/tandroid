// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bf3 implements ib3 {
    public final Context a;
    public final ArrayList b;
    public final ib3 c;
    public ji4 d;
    public ky e;
    public pz2 f;
    public ib3 h;
    public irc n;
    public bb3 r;
    public yi9 s;
    public ib3 w;

    public bf3(Context context, ib3 ib3Var) {
        this.a = context.getApplicationContext();
        ib3Var.getClass();
        this.c = ib3Var;
        this.b = new ArrayList();
    }

    public static void b(ib3 ib3Var, olc olcVar) {
        if (ib3Var != null) {
            ib3Var.addTransferListener(olcVar);
        }
    }

    public final void a(ib3 ib3Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            ib3Var.addTransferListener((olc) arrayList.get(i));
            i++;
        }
    }

    @Override // ib3
    public final void addTransferListener(olc olcVar) {
        olcVar.getClass();
        this.c.addTransferListener(olcVar);
        this.b.add(olcVar);
        b(this.d, olcVar);
        b(this.e, olcVar);
        b(this.f, olcVar);
        b(this.h, olcVar);
        b(this.n, olcVar);
        b(this.r, olcVar);
        b(this.s, olcVar);
    }

    @Override // ib3
    public final void close() {
        ib3 ib3Var = this.w;
        if (ib3Var != null) {
            try {
                ib3Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // ib3
    public final Map getResponseHeaders() {
        ib3 ib3Var = this.w;
        return ib3Var == null ? Collections.EMPTY_MAP : ib3Var.getResponseHeaders();
    }

    @Override // ib3
    public final Uri getUri() {
        ib3 ib3Var = this.w;
        if (ib3Var == null) {
            return null;
        }
        return ib3Var.getUri();
    }

    @Override // ib3
    public final long open(ob3 ob3Var) {
        ib3 ib3Var;
        nif.q(this.w == null);
        Uri uri = ob3Var.a;
        String scheme = uri.getScheme();
        String str = ovc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    ji4 ji4Var = new ji4(false);
                    this.d = ji4Var;
                    a(ji4Var);
                }
                ib3Var = this.d;
                this.w = ib3Var;
            } else {
                if (this.e == null) {
                    ky kyVar = new ky(context);
                    this.e = kyVar;
                    a(kyVar);
                }
                ib3Var = this.e;
                this.w = ib3Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                ky kyVar2 = new ky(context);
                this.e = kyVar2;
                a(kyVar2);
            }
            ib3Var = this.e;
            this.w = ib3Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                pz2 pz2Var = new pz2(context);
                this.f = pz2Var;
                a(pz2Var);
            }
            ib3Var = this.f;
            this.w = ib3Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            ib3 ib3Var2 = this.c;
            if (equals) {
                ib3Var = this.h;
                if (ib3Var == null) {
                    try {
                        ib3 ib3Var3 = (ib3) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = ib3Var3;
                        a(ib3Var3);
                    } catch (ClassNotFoundException unused) {
                        v0e.g("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        nhc.k("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    ib3 ib3Var4 = this.h;
                    if (ib3Var4 == null) {
                        this.h = ib3Var2;
                    } else {
                        ib3Var2 = ib3Var4;
                    }
                    ib3Var = ib3Var2;
                }
                this.w = ib3Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    irc ircVar = new irc();
                    this.n = ircVar;
                    a(ircVar);
                }
                ib3Var = this.n;
                this.w = ib3Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    bb3 bb3Var = new bb3(false);
                    this.r = bb3Var;
                    a(bb3Var);
                }
                ib3Var = this.r;
                this.w = ib3Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    yi9 yi9Var = new yi9(context);
                    this.s = yi9Var;
                    a(yi9Var);
                }
                ib3Var = this.s;
                this.w = ib3Var;
            } else {
                this.w = ib3Var2;
                ib3Var = ib3Var2;
            }
        }
        return ib3Var.open(ob3Var);
    }

    @Override // ab3
    public final int read(byte[] bArr, int i, int i2) {
        ib3 ib3Var = this.w;
        ib3Var.getClass();
        return ib3Var.read(bArr, i, i2);
    }
}

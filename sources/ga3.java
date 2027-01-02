// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ga3 implements p63 {
    public final Context a;
    public final ArrayList b;
    public final p63 c;
    public sb4 d;
    public oy e;
    public ev2 f;
    public p63 h;
    public iff n;
    public i63 r;
    public j49 s;
    public p63 w;

    public ga3(Context context, p63 p63Var) {
        this.a = context.getApplicationContext();
        p63Var.getClass();
        this.c = p63Var;
        this.b = new ArrayList();
    }

    public static void c(p63 p63Var, m9f m9fVar) {
        if (p63Var != null) {
            p63Var.addTransferListener(m9fVar);
        }
    }

    public final void a(p63 p63Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            p63Var.addTransferListener((m9f) arrayList.get(i));
            i++;
        }
    }

    @Override // p63
    public final void addTransferListener(m9f m9fVar) {
        m9fVar.getClass();
        this.c.addTransferListener(m9fVar);
        this.b.add(m9fVar);
        c(this.d, m9fVar);
        c(this.e, m9fVar);
        c(this.f, m9fVar);
        c(this.h, m9fVar);
        c(this.n, m9fVar);
        c(this.r, m9fVar);
        c(this.s, m9fVar);
    }

    @Override // p63
    public final void close() {
        p63 p63Var = this.w;
        if (p63Var != null) {
            try {
                p63Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // p63
    public final Map getResponseHeaders() {
        p63 p63Var = this.w;
        return p63Var == null ? Collections.EMPTY_MAP : p63Var.getResponseHeaders();
    }

    @Override // p63
    public final Uri getUri() {
        p63 p63Var = this.w;
        if (p63Var == null) {
            return null;
        }
        return p63Var.getUri();
    }

    @Override // p63
    public final long open(v63 v63Var) {
        p63 p63Var;
        d7i.q(this.w == null);
        Uri uri = v63Var.a;
        String scheme = uri.getScheme();
        String str = ojf.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    sb4 sb4Var = new sb4(false);
                    this.d = sb4Var;
                    a(sb4Var);
                }
                p63Var = this.d;
                this.w = p63Var;
            } else {
                if (this.e == null) {
                    oy oyVar = new oy(context);
                    this.e = oyVar;
                    a(oyVar);
                }
                p63Var = this.e;
                this.w = p63Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                oy oyVar2 = new oy(context);
                this.e = oyVar2;
                a(oyVar2);
            }
            p63Var = this.e;
            this.w = p63Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                ev2 ev2Var = new ev2(context);
                this.f = ev2Var;
                a(ev2Var);
            }
            p63Var = this.f;
            this.w = p63Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            p63 p63Var2 = this.c;
            if (equals) {
                p63Var = this.h;
                if (p63Var == null) {
                    try {
                        p63 p63Var3 = (p63) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = p63Var3;
                        a(p63Var3);
                    } catch (ClassNotFoundException unused) {
                        dog.g("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        o7f.g("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    p63 p63Var4 = this.h;
                    if (p63Var4 == null) {
                        this.h = p63Var2;
                    } else {
                        p63Var2 = p63Var4;
                    }
                    p63Var = p63Var2;
                }
                this.w = p63Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    iff iffVar = new iff();
                    this.n = iffVar;
                    a(iffVar);
                }
                p63Var = this.n;
                this.w = p63Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    i63 i63Var = new i63(false);
                    this.r = i63Var;
                    a(i63Var);
                }
                p63Var = this.r;
                this.w = p63Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    j49 j49Var = new j49(context);
                    this.s = j49Var;
                    a(j49Var);
                }
                p63Var = this.s;
                this.w = p63Var;
            } else {
                this.w = p63Var2;
                p63Var = p63Var2;
            }
        }
        return p63Var.open(v63Var);
    }

    @Override // h63
    public final int read(byte[] bArr, int i, int i2) {
        p63 p63Var = this.w;
        p63Var.getClass();
        return p63Var.read(bArr, i, i2);
    }
}

// default package

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oj9 implements fq7 {
    public int H;
    public volatile String I;
    public String J;
    public qzb K;
    public boolean L;
    public final int a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int h;
    public final int n;
    public final dsb r;
    public final nj9 s;
    public boolean w;
    public boolean x;
    public boolean y;

    public oj9(int i, String str, boolean z, int i2, int i3, int i4, ci9 ci9Var) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = false;
        this.e = false;
        this.f = i2;
        this.h = i3;
        this.n = i4;
        this.r = null;
        this.s = ci9Var;
    }

    public final void a(String str) {
        if (this.x || this.y) {
            return;
        }
        this.I = str;
        jq7 f = jq7.f(this.a);
        f.a(this, jq7.W1);
        f.a(this, jq7.X1);
        f.a(this, jq7.Y1);
        sc4.I(this.a).k0(false, this.c ? 33554432 : this.d ? ConnectionsManager.FileTypeAudio : this.e ? 67108864 : 16777216, this.I, (this.c || this.d || this.e) ? false : true);
    }

    public final void b() {
        if (this.y || this.x) {
            return;
        }
        this.x = true;
        try {
            if (this.I != null) {
                sc4.I(this.a).b(this.I, false);
            }
        } catch (Throwable unused) {
        }
        if (this.H != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.H, true);
            this.H = 0;
        }
        e();
    }

    public final void c(qzb qzbVar, qzb qzbVar2) {
        String str;
        rge rgeVar = new rge();
        rgeVar.peer = new a3c();
        if (this.c) {
            w1c w1cVar = new w1c();
            w1cVar.file = qzbVar;
            w1cVar.mime_type = "video/mp4";
            psb psbVar = new psb();
            psbVar.supports_streaming = true;
            psbVar.duration = this.n;
            psbVar.w = this.f;
            psbVar.h = this.h;
            w1cVar.attributes.add(psbVar);
            rgeVar.media = w1cVar;
        } else {
            boolean z = this.d;
            boolean z2 = this.e;
            if (z || z2) {
                w1c w1cVar2 = new w1c();
                w1cVar2.file = qzbVar;
                dsb dsbVar = this.r;
                if (z2) {
                    str = "application/octet-stream";
                } else if (dsbVar == null || (str = dsbVar.mime_type) == null) {
                    str = "audio/mpeg";
                }
                w1cVar2.mime_type = str;
                if (dsbVar != null) {
                    if (z2) {
                        ArrayList<esb> arrayList = dsbVar.attributes;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            esb esbVar = arrayList.get(i);
                            i++;
                            esb esbVar2 = esbVar;
                            if (esbVar2 instanceof jsb) {
                                w1cVar2.attributes.add(esbVar2);
                            }
                        }
                    } else {
                        w1cVar2.attributes.addAll(dsbVar.attributes);
                    }
                }
                if (z2) {
                    w1cVar2.force_file = true;
                    if (qzbVar2 != null) {
                        w1cVar2.thumb = qzbVar2;
                    }
                }
                rgeVar.media = w1cVar2;
            } else {
                x1c x1cVar = new x1c();
                x1cVar.file = qzbVar;
                rgeVar.media = x1cVar;
            }
        }
        this.H = ConnectionsManager.getInstance(this.a).sendRequest(rgeVar, new df5(this, (byte) 25));
    }

    public final void d() {
        int i;
        int i2;
        if (this.w || this.x || this.y) {
            return;
        }
        byte b = 1;
        this.w = true;
        if (this.c) {
            nj9 nj9Var = this.s;
            int i3 = this.f;
            if (i3 > 0 && (i2 = this.h) > 0) {
                nj9Var.c(i3, i2);
            }
            a(this.b);
            return;
        }
        if (this.e) {
            Utilities.e.b(new mj9(this, (byte) 0));
            return;
        }
        if (this.d) {
            a(this.b);
            return;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(this.b, options);
            int i4 = options.outWidth;
            if (i4 > 0 && (i = options.outHeight) > 0) {
                this.s.c(i4, i);
            }
        } catch (Exception unused) {
        }
        Utilities.e.b(new mj9(this, b));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qzb qzbVar;
        if (i2 != this.a || this.x || this.y) {
            return;
        }
        String str = (String) objArr[0];
        if (this.I == null || !this.I.equals(str)) {
            return;
        }
        if (i == jq7.W1) {
            qzb qzbVar2 = (qzb) objArr[1];
            if (this.e && !this.L && !TextUtils.isEmpty(this.J)) {
                this.K = qzbVar2;
                this.L = true;
                this.I = this.J;
                sc4.I(this.a).k0(false, 16777216, this.I, true);
                return;
            }
            if (this.e && this.L) {
                c(this.K, qzbVar2);
                return;
            } else {
                c(qzbVar2, null);
                return;
            }
        }
        if (i == jq7.X1) {
            if (this.e && this.L && (qzbVar = this.K) != null) {
                c(qzbVar, null);
                return;
            }
            this.y = true;
            e();
            this.s.d();
            return;
        }
        if (i == jq7.Y1) {
            long longValue = ((Long) objArr[1]).longValue();
            long longValue2 = ((Long) objArr[2]).longValue();
            nj9 nj9Var = this.s;
            if (this.L) {
                return;
            }
            nj9Var.h(longValue2 > 0 ? longValue / longValue2 : 0.0f);
        }
    }

    public final void e() {
        jq7 f = jq7.f(this.a);
        f.n(this, jq7.W1);
        f.n(this, jq7.X1);
        f.n(this, jq7.Y1);
    }

    public oj9(int i, String str, dsb dsbVar, bi9 bi9Var) {
        this.a = i;
        this.b = str;
        this.c = false;
        this.d = true;
        this.e = false;
        this.f = 0;
        this.h = 0;
        this.n = 0;
        this.r = dsbVar;
        this.s = bi9Var;
    }

    public oj9(int i, String str, dsb dsbVar, m7g m7gVar) {
        this.a = i;
        this.b = str;
        this.c = false;
        this.d = false;
        this.e = true;
        this.f = 0;
        this.h = 0;
        this.n = 0;
        this.r = dsbVar;
        this.s = m7gVar;
    }
}

// default package

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class rn9 implements ss7 {
    public int H;
    public volatile String I;
    public String J;
    public k1c K;
    public boolean L;
    public final int a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int h;
    public final int n;
    public final TLRPC.Document r;
    public final qn9 s;
    public boolean w;
    public boolean x;
    public boolean y;

    public rn9(int i, String str, boolean z, int i2, int i3, int i4, bm9 bm9Var) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = false;
        this.e = false;
        this.f = i2;
        this.h = i3;
        this.n = i4;
        this.r = null;
        this.s = bm9Var;
    }

    public final void a(String str) {
        if (this.x || this.y) {
            return;
        }
        this.I = str;
        ws7 f = ws7.f(this.a);
        f.a(this, ws7.W1);
        f.a(this, ws7.X1);
        f.a(this, ws7.Y1);
        le4.I(this.a).k0(false, this.c ? 33554432 : this.d ? ConnectionsManager.FileTypeAudio : this.e ? 67108864 : 16777216, this.I, (this.c || this.d || this.e) ? false : true);
    }

    public final void b() {
        if (this.y || this.x) {
            return;
        }
        this.x = true;
        try {
            if (this.I != null) {
                le4.I(this.a).b(this.I, false);
            }
        } catch (Throwable unused) {
        }
        if (this.H != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.H, true);
            this.H = 0;
        }
        e();
    }

    public final void c(k1c k1cVar, k1c k1cVar2) {
        String str;
        jge jgeVar = new jge();
        jgeVar.peer = new q4c();
        if (this.c) {
            n3c n3cVar = new n3c();
            n3cVar.file = k1cVar;
            n3cVar.mime_type = "video/mp4";
            qvb qvbVar = new qvb();
            qvbVar.supports_streaming = true;
            qvbVar.duration = this.n;
            qvbVar.w = this.f;
            qvbVar.h = this.h;
            n3cVar.attributes.add(qvbVar);
            jgeVar.media = n3cVar;
        } else {
            boolean z = this.d;
            boolean z2 = this.e;
            if (z || z2) {
                n3c n3cVar2 = new n3c();
                n3cVar2.file = k1cVar;
                TLRPC.Document document = this.r;
                if (z2) {
                    str = "application/octet-stream";
                } else if (document == null || (str = document.mime_type) == null) {
                    str = "audio/mpeg";
                }
                n3cVar2.mime_type = str;
                if (document != null) {
                    if (z2) {
                        ArrayList<jvb> arrayList = document.attributes;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            jvb jvbVar = arrayList.get(i);
                            i++;
                            jvb jvbVar2 = jvbVar;
                            if (jvbVar2 instanceof mvb) {
                                n3cVar2.attributes.add(jvbVar2);
                            }
                        }
                    } else {
                        n3cVar2.attributes.addAll(document.attributes);
                    }
                }
                if (z2) {
                    n3cVar2.force_file = true;
                    if (k1cVar2 != null) {
                        n3cVar2.thumb = k1cVar2;
                        n3cVar2.flags |= 4;
                    }
                }
                jgeVar.media = n3cVar2;
            } else {
                o3c o3cVar = new o3c();
                o3cVar.file = k1cVar;
                jgeVar.media = o3cVar;
            }
        }
        this.H = ConnectionsManager.getInstance(this.a).sendRequest(jgeVar, new zg5(this, (byte) 25));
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
            qn9 qn9Var = this.s;
            int i3 = this.f;
            if (i3 > 0 && (i2 = this.h) > 0) {
                qn9Var.b(i3, i2);
            }
            a(this.b);
            return;
        }
        if (this.e) {
            Utilities.e.b(new pn9(this, (byte) 0));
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
                this.s.b(i4, i);
            }
        } catch (Exception unused) {
        }
        Utilities.e.b(new pn9(this, b));
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k1c k1cVar;
        if (i2 != this.a || this.x || this.y) {
            return;
        }
        String str = (String) objArr[0];
        if (this.I == null || !this.I.equals(str)) {
            return;
        }
        if (i == ws7.W1) {
            k1c k1cVar2 = (k1c) objArr[1];
            if (this.e && !this.L && !TextUtils.isEmpty(this.J)) {
                this.K = k1cVar2;
                this.L = true;
                this.I = this.J;
                le4.I(this.a).k0(false, 16777216, this.I, true);
                return;
            }
            if (this.e && this.L) {
                c(this.K, k1cVar2);
                return;
            } else {
                c(k1cVar2, null);
                return;
            }
        }
        if (i == ws7.X1) {
            if (this.e && this.L && (k1cVar = this.K) != null) {
                c(k1cVar, null);
                return;
            }
            this.y = true;
            e();
            this.s.a();
            return;
        }
        if (i == ws7.Y1) {
            long longValue = ((Long) objArr[1]).longValue();
            long longValue2 = ((Long) objArr[2]).longValue();
            qn9 qn9Var = this.s;
            if (this.L) {
                return;
            }
            qn9Var.g(longValue2 > 0 ? longValue / longValue2 : 0.0f);
        }
    }

    public final void e() {
        ws7 f = ws7.f(this.a);
        f.n(this, ws7.W1);
        f.n(this, ws7.X1);
        f.n(this, ws7.Y1);
    }

    public rn9(int i, String str, TLRPC.Document document, am9 am9Var) {
        this.a = i;
        this.b = str;
        this.c = false;
        this.d = true;
        this.e = false;
        this.f = 0;
        this.h = 0;
        this.n = 0;
        this.r = document;
        this.s = am9Var;
    }

    public rn9(int i, String str, TLRPC.Document document, zl9 zl9Var) {
        this.a = i;
        this.b = str;
        this.c = false;
        this.d = false;
        this.e = true;
        this.f = 0;
        this.h = 0;
        this.n = 0;
        this.r = document;
        this.s = zl9Var;
    }
}

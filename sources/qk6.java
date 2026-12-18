// default package

import java.io.ByteArrayOutputStream;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qk6 {
    public final int a;
    public int c;
    public ds3 d;
    public long e;
    public long f;
    public int g;
    public int h;
    public boolean i;
    public String k;
    public int l;
    public String m;
    public int n;
    public int o;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public boolean v;
    public int w;
    public final /* synthetic */ rk6 x;
    public final byte[] b = new byte[te1.AUDIO_CONTENT_SAMPLING_RATE];
    public String j = "";
    public final ByteArrayOutputStream p = new ByteArrayOutputStream();
    public final ByteArrayOutputStream q = new ByteArrayOutputStream();

    public qk6(rk6 rk6Var, int i) {
        this.x = rk6Var;
        this.a = i;
    }

    public final void a() {
        ByteArrayOutputStream byteArrayOutputStream = this.p;
        if (this.s < 0 || this.u || this.d == null || DictationLid.c == 0) {
            return;
        }
        int size = byteArrayOutputStream.size();
        if (size - this.t >= 16000) {
            this.t = size;
            this.u = true;
            int i = this.r;
            DictationLid.j(DictationLid.m[this.s], new rh((Object) this, i, (byte) 13), null, byteArrayOutputStream.toByteArray());
        }
    }

    public final void b() {
        qk6 qk6Var;
        if (this.j.isEmpty()) {
            qk6Var = this;
        } else {
            qk6Var = this;
            cm.f3(new m81((Object) qk6Var, this.f, (Object) this.j, true, (byte) 2));
            qk6Var.j = "";
        }
        rk6 rk6Var = qk6Var.x;
        long j = rk6Var.f;
        rk6Var.f = 1 + j;
        qk6Var.f = j;
        qk6Var.q.reset();
    }

    public final void c(int i, int i2, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = this.q;
        ByteArrayOutputStream byteArrayOutputStream2 = this.p;
        if (this.s < 0 || DictationLid.c == 0) {
            return;
        }
        if (byteArrayOutputStream2.size() <= 1920000) {
            byteArrayOutputStream2.write(bArr, i, i2);
            byteArrayOutputStream.write(bArr, i, i2);
        } else {
            this.s = -1;
            byteArrayOutputStream2.reset();
            byteArrayOutputStream.reset();
        }
    }

    public final void d(int i, int i2, byte[] bArr) {
        byte[] bArr2 = this.b;
        if (i2 >= 16000) {
            System.arraycopy(bArr, (i + i2) - te1.AUDIO_CONTENT_SAMPLING_RATE, bArr2, 0, te1.AUDIO_CONTENT_SAMPLING_RATE);
            this.c = te1.AUDIO_CONTENT_SAMPLING_RATE;
        } else {
            int min = Math.min(this.c, 16000 - i2);
            System.arraycopy(bArr2, this.c - min, bArr2, 0, min);
            System.arraycopy(bArr, i, bArr2, min, i2);
            this.c = min + i2;
        }
    }

    public final void e() {
        this.r++;
        this.p.reset();
        this.q.reset();
        this.s = this.x.c ? 0 : -1;
        this.t = 0;
        this.o = 0;
        this.v = false;
    }
}

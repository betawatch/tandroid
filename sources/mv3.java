// default package

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.logging.Logger;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mv3 extends bh0 {
    public static final Logger p = Logger.getLogger(mv3.class.getName());
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public String j;
    public int k;
    public int l;
    public xb3 m;
    public wz9 n;
    public ArrayList o;

    @Override // bh0
    public final void b(ByteBuffer byteBuffer) {
        this.d = lze.f(byteBuffer);
        int a = lze.a(byteBuffer.get());
        int i = a >>> 7;
        this.e = i;
        this.f = (a >>> 6) & 1;
        this.g = (a >>> 5) & 1;
        this.h = a & 31;
        if (i == 1) {
            this.k = lze.f(byteBuffer);
        }
        if (this.f == 1) {
            int a2 = lze.a(byteBuffer.get());
            this.i = a2;
            byte[] bArr = new byte[a2];
            byteBuffer.get(bArr);
            try {
                this.j = new String(bArr, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                throw new Error(e);
            }
        }
        if (this.g == 1) {
            this.l = lze.f(byteBuffer);
        }
        int i2 = this.c + 4 + (this.e == 1 ? 2 : 0) + (this.f == 1 ? this.i + 1 : 0) + (this.g == 1 ? 2 : 0);
        int position = byteBuffer.position();
        int a3 = a();
        int i3 = i2 + 2;
        Logger logger = p;
        if (a3 > i3) {
            bh0 a4 = ry7.a(-1, byteBuffer);
            logger.finer(a4 + " - ESDescriptor1 read: " + (byteBuffer.position() - position) + ", size: " + Integer.valueOf(a4.a()));
            int a5 = a4.a();
            byteBuffer.position(position + a5);
            i2 += a5;
            if (a4 instanceof xb3) {
                this.m = (xb3) a4;
            }
        }
        int position2 = byteBuffer.position();
        if (a() > i2 + 2) {
            bh0 a6 = ry7.a(-1, byteBuffer);
            logger.finer(a6 + " - ESDescriptor2 read: " + (byteBuffer.position() - position2) + ", size: " + Integer.valueOf(a6.a()));
            int a7 = a6.a();
            byteBuffer.position(position2 + a7);
            i2 += a7;
            if (a6 instanceof wz9) {
                this.n = (wz9) a6;
            }
        } else {
            logger.warning("SLConfigDescriptor is missing!");
        }
        while (a() - i2 > 2) {
            int position3 = byteBuffer.position();
            bh0 a8 = ry7.a(-1, byteBuffer);
            logger.finer(a8 + " - ESDescriptor3 read: " + (byteBuffer.position() - position3) + ", size: " + Integer.valueOf(a8.a()));
            int a9 = a8.a();
            byteBuffer.position(position3 + a9);
            i2 += a9;
            this.o.add(a8);
        }
    }

    public final int c() {
        int i = this.e > 0 ? 7 : 5;
        if (this.f > 0) {
            i += this.i + 1;
        }
        if (this.g > 0) {
            i += 2;
        }
        g50 g50Var = this.m.j;
        int i2 = 0;
        if (g50Var != null) {
            if (g50Var.e != 2) {
                ffc.f("can't serialize that yet");
                return 0;
            }
            i2 = 4;
        }
        this.n.getClass();
        return i2 + 15 + i + 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0057, code lost:
    
        if (r2 == null) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mv3.class == obj.getClass()) {
            mv3 mv3Var = (mv3) obj;
            if (this.f == mv3Var.f && this.i == mv3Var.i && this.k == mv3Var.k && this.d == mv3Var.d && this.l == mv3Var.l && this.g == mv3Var.g && this.e == mv3Var.e && this.h == mv3Var.h) {
                String str = this.j;
                String str2 = mv3Var.j;
                if (str == null ? str2 == null : str.equals(str2)) {
                    xb3 xb3Var = this.m;
                    xb3 xb3Var2 = mv3Var.m;
                    if (xb3Var != null) {
                        if (xb3Var != xb3Var2) {
                            return false;
                        }
                    }
                    ArrayList arrayList = this.o;
                    ArrayList arrayList2 = mv3Var.o;
                    if (arrayList == null ? arrayList2 == null : arrayList.equals(arrayList2)) {
                        wz9 wz9Var = this.n;
                        wz9 wz9Var2 = mv3Var.n;
                        if (wz9Var != null) {
                            if (wz9Var.equals(wz9Var2)) {
                                return true;
                            }
                        } else if (wz9Var2 == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = ((((((((((this.d * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31;
        String str = this.j;
        int hashCode = (((((i + (str != null ? str.hashCode() : 0)) * 961) + this.k) * 31) + this.l) * 31;
        xb3 xb3Var = this.m;
        int hashCode2 = (hashCode + (xb3Var != null ? xb3Var.hashCode() : 0)) * 31;
        wz9 wz9Var = this.n;
        int i2 = (hashCode2 + (wz9Var != null ? wz9Var.d : 0)) * 31;
        ArrayList arrayList = this.o;
        return i2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return "ESDescriptor{esId=" + this.d + ", streamDependenceFlag=" + this.e + ", URLFlag=" + this.f + ", oCRstreamFlag=" + this.g + ", streamPriority=" + this.h + ", URLLength=" + this.i + ", URLString='" + this.j + "', remoteODFlag=0, dependsOnEsId=" + this.k + ", oCREsId=" + this.l + ", decoderConfigDescriptor=" + this.m + ", slConfigDescriptor=" + this.n + '}';
    }
}

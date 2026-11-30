// default package

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.logging.Logger;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kt3 extends tf0 {
    public static final Logger p = Logger.getLogger(kt3.class.getName());
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public String j;
    public int k;
    public int l;
    public x93 m;
    public iu9 n;
    public ArrayList o;

    @Override // tf0
    public final void b(ByteBuffer byteBuffer) {
        this.d = wse.f(byteBuffer);
        int a = wse.a(byteBuffer.get());
        int i = a >>> 7;
        this.e = i;
        this.f = (a >>> 6) & 1;
        this.g = (a >>> 5) & 1;
        this.h = a & 31;
        if (i == 1) {
            this.k = wse.f(byteBuffer);
        }
        if (this.f == 1) {
            int a2 = wse.a(byteBuffer.get());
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
            this.l = wse.f(byteBuffer);
        }
        int i2 = this.c + 4 + (this.e == 1 ? 2 : 0) + (this.f == 1 ? this.i + 1 : 0) + (this.g == 1 ? 2 : 0);
        int position = byteBuffer.position();
        int a3 = a();
        int i3 = i2 + 2;
        Logger logger = p;
        if (a3 > i3) {
            tf0 a4 = ts7.a(-1, byteBuffer);
            logger.finer(a4 + " - ESDescriptor1 read: " + (byteBuffer.position() - position) + ", size: " + Integer.valueOf(a4.a()));
            int a5 = a4.a();
            byteBuffer.position(position + a5);
            i2 += a5;
            if (a4 instanceof x93) {
                this.m = (x93) a4;
            }
        }
        int position2 = byteBuffer.position();
        if (a() > i2 + 2) {
            tf0 a6 = ts7.a(-1, byteBuffer);
            logger.finer(a6 + " - ESDescriptor2 read: " + (byteBuffer.position() - position2) + ", size: " + Integer.valueOf(a6.a()));
            int a7 = a6.a();
            byteBuffer.position(position2 + a7);
            i2 += a7;
            if (a6 instanceof iu9) {
                this.n = (iu9) a6;
            }
        } else {
            logger.warning("SLConfigDescriptor is missing!");
        }
        while (a() - i2 > 2) {
            int position3 = byteBuffer.position();
            tf0 a8 = ts7.a(-1, byteBuffer);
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
        y30 y30Var = this.m.j;
        int i2 = 0;
        if (y30Var != null) {
            if (y30Var.e != 2) {
                n1d.c("can't serialize that yet");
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
        if (obj != null && kt3.class == obj.getClass()) {
            kt3 kt3Var = (kt3) obj;
            if (this.f == kt3Var.f && this.i == kt3Var.i && this.k == kt3Var.k && this.d == kt3Var.d && this.l == kt3Var.l && this.g == kt3Var.g && this.e == kt3Var.e && this.h == kt3Var.h) {
                String str = this.j;
                String str2 = kt3Var.j;
                if (str == null ? str2 == null : str.equals(str2)) {
                    x93 x93Var = this.m;
                    x93 x93Var2 = kt3Var.m;
                    if (x93Var != null) {
                        if (x93Var != x93Var2) {
                            return false;
                        }
                    }
                    ArrayList arrayList = this.o;
                    ArrayList arrayList2 = kt3Var.o;
                    if (arrayList == null ? arrayList2 == null : arrayList.equals(arrayList2)) {
                        iu9 iu9Var = this.n;
                        iu9 iu9Var2 = kt3Var.n;
                        if (iu9Var != null) {
                            if (iu9Var.equals(iu9Var2)) {
                                return true;
                            }
                        } else if (iu9Var2 == null) {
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
        x93 x93Var = this.m;
        int hashCode2 = (hashCode + (x93Var != null ? x93Var.hashCode() : 0)) * 31;
        iu9 iu9Var = this.n;
        int i2 = (hashCode2 + (iu9Var != null ? iu9Var.d : 0)) * 31;
        ArrayList arrayList = this.o;
        return i2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return "ESDescriptor{esId=" + this.d + ", streamDependenceFlag=" + this.e + ", URLFlag=" + this.f + ", oCRstreamFlag=" + this.g + ", streamPriority=" + this.h + ", URLLength=" + this.i + ", URLString='" + this.j + "', remoteODFlag=0, dependsOnEsId=" + this.k + ", oCREsId=" + this.l + ", decoderConfigDescriptor=" + this.m + ", slConfigDescriptor=" + this.n + '}';
    }
}

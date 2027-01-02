// default package

import android.graphics.PointF;
import android.text.SpannableString;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qr3 {
    public final long A;
    public final ArrayList B;
    public final ArrayList C;
    public final String D;
    public final xp6 E;
    public final int F;
    public boolean G;
    public int H;
    public long I;
    public long J;
    public long K;
    public long L;
    public final boolean M;
    public final bvb N;
    public final String O;
    public final hzb P;
    public final String Q;
    public final String R;
    public final long S;
    public final long T;
    public final float U;
    public final float V;
    public final float W;
    public final String X;
    public final String Y;
    public final long Z;
    public long a;
    public final long a0;
    public final long b;
    public final float b0;
    public final String c;
    public final float c0;
    public final String d;
    public final float d0;
    public final boolean e;
    public final float e0;
    public final String f;
    public final r2c f0;
    public final boolean g;
    public final long g0;
    public final boolean h;
    public final String h0;
    public final long i;
    public final c1c i0;
    public final long j;
    public final mk2 j0;
    public final int k;
    public final ArrayList k0;
    public final int l;
    public final int m;
    public final int n;
    public final op6 o;
    public final int p;
    public final int q;
    public final long r;
    public final float[] s;
    public final int t;
    public final int u;
    public final String v;
    public final ArrayList w;
    public final ArrayList x;
    public final String y;
    public final String z;

    public qr3(NativeByteBuffer nativeByteBuffer) {
        int readInt32;
        TLObject m3cVar;
        this.s = new float[9];
        this.x = new ArrayList();
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        bvb bvbVar = null;
        if (nativeByteBuffer.readInt32(true) != -1318387531) {
            zi4.h("StoryDraft parse error");
            throw null;
        }
        this.b = nativeByteBuffer.readInt64(true);
        String readString = nativeByteBuffer.readString(true);
        this.c = readString;
        if (readString != null && readString.length() == 0) {
            this.c = null;
        }
        this.e = nativeByteBuffer.readBool(true);
        String readString2 = nativeByteBuffer.readString(true);
        this.f = readString2;
        if (readString2 != null && readString2.length() == 0) {
            this.f = null;
        }
        this.g = nativeByteBuffer.readBool(true);
        this.h = nativeByteBuffer.readBool(true);
        this.i = nativeByteBuffer.readInt64(true);
        this.j = nativeByteBuffer.readInt64(true);
        this.k = nativeByteBuffer.readInt32(true);
        this.l = nativeByteBuffer.readInt32(true);
        this.m = nativeByteBuffer.readInt32(true);
        this.n = nativeByteBuffer.readInt32(true);
        this.p = nativeByteBuffer.readInt32(true);
        this.q = nativeByteBuffer.readInt32(true);
        this.r = nativeByteBuffer.readInt64(true);
        int i = 0;
        while (true) {
            float[] fArr = this.s;
            if (i >= fArr.length) {
                break;
            }
            fArr[i] = nativeByteBuffer.readFloat(true);
            i++;
        }
        this.t = nativeByteBuffer.readInt32(true);
        this.u = nativeByteBuffer.readInt32(true);
        String readString3 = nativeByteBuffer.readString(true);
        this.v = readString3;
        if (readString3 != null && readString3.length() == 0) {
            this.v = null;
        }
        if (nativeByteBuffer.readInt32(true) != 481674261) {
            zi4.h("Vector magic in StoryDraft parse error (1)");
            throw null;
        }
        int readInt322 = nativeByteBuffer.readInt32(true);
        for (int i2 = 0; i2 < readInt322; i2++) {
            if (this.w == null) {
                this.w = new ArrayList();
            }
            this.w.add(wcc.a(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
        }
        if (nativeByteBuffer.readInt32(true) != 481674261) {
            zi4.h("Vector magic in StoryDraft parse error (2)");
            throw null;
        }
        int readInt323 = nativeByteBuffer.readInt32(true);
        this.x.clear();
        for (int i3 = 0; i3 < readInt323; i3++) {
            ArrayList arrayList = this.x;
            int readInt324 = nativeByteBuffer.readInt32(true);
            int i4 = j3c.a;
            switch (readInt324) {
                case -2079962673:
                    m3cVar = new m3c();
                    break;
                case -1877932953:
                    m3cVar = new r3c();
                    break;
                case -991594219:
                    m3cVar = new l3c((byte) 3);
                    break;
                case -697604407:
                    m3cVar = new l3c((byte) 2);
                    break;
                case -380694650:
                    m3cVar = new q3c();
                    break;
                case 195371015:
                    m3cVar = new l3c((byte) 4);
                    break;
                case 218751099:
                    m3cVar = new o3c();
                    break;
                case 320652927:
                    m3cVar = new p3c();
                    break;
                case 407582158:
                    m3cVar = new k3c();
                    break;
                case 793067081:
                    m3cVar = new n3c();
                    break;
                case 1515179237:
                    m3cVar = new l3c((byte) 0);
                    break;
                case 2009975281:
                    m3cVar = new l3c((byte) 1);
                    break;
                default:
                    m3cVar = null;
                    break;
            }
            arrayList.add((j3c) TLObject.TLdeserialize("InputPrivacyRule", m3cVar, (InputSerializedData) nativeByteBuffer, readInt324, true));
        }
        nativeByteBuffer.readBool(true);
        String readString4 = nativeByteBuffer.readString(true);
        this.y = readString4;
        if (readString4 != null && readString4.length() == 0) {
            this.y = null;
        }
        this.A = nativeByteBuffer.readInt64(true);
        if (nativeByteBuffer.readInt32(true) != 481674261) {
            zi4.h("Vector magic in StoryDraft parse error (3)");
            throw null;
        }
        int readInt325 = nativeByteBuffer.readInt32(true);
        for (int i5 = 0; i5 < readInt325; i5++) {
            if (this.B == null) {
                this.B = new ArrayList();
            }
            this.B.add(new zlf(nativeByteBuffer, true, true));
        }
        if (nativeByteBuffer.readInt32(true) != 481674261) {
            zi4.h("Vector magic in StoryDraft parse error (4)");
            throw null;
        }
        int readInt326 = nativeByteBuffer.readInt32(true);
        for (int i6 = 0; i6 < readInt326; i6++) {
            if (this.C == null) {
                this.C = new ArrayList();
            }
            this.C.add(hzb.a(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
        }
        String readString5 = nativeByteBuffer.readString(true);
        this.D = readString5;
        if (readString5 != null && readString5.length() == 0) {
            this.D = null;
        }
        int readInt327 = nativeByteBuffer.readInt32(true);
        if (readInt327 == 1450380236) {
            this.E = null;
        } else if (readInt327 == -1318387530) {
            xp6 xp6Var = new xp6();
            this.E = xp6Var;
            xp6Var.a = nativeByteBuffer.readFloat(true);
            xp6Var.b = nativeByteBuffer.readFloat(true);
            xp6Var.c = nativeByteBuffer.readFloat(true);
            xp6Var.d = nativeByteBuffer.readFloat(true);
            xp6Var.e = nativeByteBuffer.readFloat(true);
            xp6Var.f = nativeByteBuffer.readFloat(true);
            xp6Var.g = nativeByteBuffer.readFloat(true);
            xp6Var.h = nativeByteBuffer.readInt32(true);
            xp6Var.i = nativeByteBuffer.readInt32(true);
            xp6Var.j = nativeByteBuffer.readFloat(true);
            xp6Var.k = nativeByteBuffer.readFloat(true);
            xp6Var.l = nativeByteBuffer.readFloat(true);
            xp6Var.m = nativeByteBuffer.readFloat(true);
            xp6Var.n = nativeByteBuffer.readInt32(true);
            xp6Var.o = nativeByteBuffer.readFloat(true);
            jv4 jv4Var = xp6Var.p;
            ((lb8) jv4Var.b).c(nativeByteBuffer);
            ((lb8) jv4Var.c).c(nativeByteBuffer);
            ((lb8) jv4Var.d).c(nativeByteBuffer);
            ((lb8) jv4Var.e).c(nativeByteBuffer);
            xp6Var.q = nativeByteBuffer.readFloat(true);
            if (nativeByteBuffer.readInt32(true) == 1450380236) {
                xp6Var.r = null;
            } else {
                PointF pointF = xp6Var.r;
                if (pointF == null) {
                    pointF = new PointF();
                    xp6Var.r = pointF;
                }
                pointF.x = nativeByteBuffer.readFloat(true);
                xp6Var.r.y = nativeByteBuffer.readFloat(true);
            }
            xp6Var.s = nativeByteBuffer.readFloat(true);
            xp6Var.t = nativeByteBuffer.readFloat(true);
        }
        if (nativeByteBuffer.remaining() >= 4) {
            this.F = nativeByteBuffer.readInt32(true);
        }
        if (nativeByteBuffer.remaining() > 0) {
            if (nativeByteBuffer.readInt32(true) != 481674261) {
                zi4.h("Vector magic in StoryDraft parse error (5)");
                throw null;
            }
            nativeByteBuffer.readInt32(true);
        }
        if (nativeByteBuffer.remaining() > 0) {
            this.G = nativeByteBuffer.readBool(true);
            this.H = nativeByteBuffer.readInt32(true);
            this.I = nativeByteBuffer.readInt64(true);
            this.L = nativeByteBuffer.readInt64(true);
            this.K = nativeByteBuffer.readInt64(true);
            this.J = nativeByteBuffer.readInt64(true);
        }
        if (nativeByteBuffer.remaining() > 0) {
            String readString6 = nativeByteBuffer.readString(true);
            this.z = readString6;
            if (readString6 != null && readString6.length() == 0) {
                this.z = null;
            }
        }
        if (nativeByteBuffer.remaining() > 0) {
            this.M = nativeByteBuffer.readBool(true);
            int readInt328 = nativeByteBuffer.readInt32(true);
            if (readInt328 == 1450380236) {
                this.N = null;
            } else {
                if (-994444869 != readInt328) {
                    int i7 = bvb.a;
                } else {
                    bvbVar = new bvb();
                }
                this.N = (bvb) TLObject.TLdeserialize("error", bvbVar, (InputSerializedData) nativeByteBuffer, readInt328, true);
            }
            this.d = nativeByteBuffer.readString(true);
        }
        if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == -1739392570) {
            this.O = nativeByteBuffer.readString(true);
            if (nativeByteBuffer.readInt32(true) == -1222740358) {
                this.Q = nativeByteBuffer.readString(true);
            }
            if (nativeByteBuffer.readInt32(true) == -1222740358) {
                this.R = nativeByteBuffer.readString(true);
            }
            this.S = nativeByteBuffer.readInt64(true);
            this.T = nativeByteBuffer.readInt64(true);
            this.U = nativeByteBuffer.readFloat(true);
            this.V = nativeByteBuffer.readFloat(true);
            this.W = nativeByteBuffer.readFloat(true);
        }
        if (nativeByteBuffer.remaining() > 0) {
            this.f0 = r2c.a(nativeByteBuffer, nativeByteBuffer.readInt32(true), true);
        }
        if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 884090137) {
            this.X = nativeByteBuffer.readString(true);
            this.Z = nativeByteBuffer.readInt64(true);
            this.a0 = nativeByteBuffer.readInt64(true);
            this.b0 = nativeByteBuffer.readFloat(true);
            this.c0 = nativeByteBuffer.readFloat(true);
            this.d0 = nativeByteBuffer.readFloat(true);
        }
        if (nativeByteBuffer.remaining() > 0) {
            this.e0 = nativeByteBuffer.readFloat(true);
        }
        if (nativeByteBuffer.remaining() > 0) {
            this.g0 = nativeByteBuffer.readInt64(true);
            this.h0 = nativeByteBuffer.readString(true);
            int readInt329 = nativeByteBuffer.readInt32(true);
            if (readInt329 != 1450380236) {
                this.i0 = c1c.a(nativeByteBuffer, readInt329, true);
            }
        }
        if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == -559038737) {
            this.j0 = new mk2(nativeByteBuffer.readString(true));
            this.k0 = new ArrayList();
            for (int i8 = 0; i8 < this.j0.e.size(); i8++) {
                amf amfVar = new amf();
                amfVar.readParams(nativeByteBuffer, true);
                amfVar.r = (lk2) this.j0.e.get(i8);
                this.k0.add(amfVar);
            }
        }
        if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 1151577037) {
            op6 op6Var = new op6();
            this.o = op6Var;
            op6Var.readParams(nativeByteBuffer, true);
        }
        if (nativeByteBuffer.remaining() <= 0 || (readInt32 = nativeByteBuffer.readInt32(true)) != 448771445) {
            return;
        }
        this.P = hzb.a(nativeByteBuffer, readInt32, true);
    }

    public final s5b a() {
        s5b s5bVar = new s5b();
        s5bVar.b = this.a;
        s5bVar.c = true;
        s5bVar.d = this.b;
        String str = this.c;
        if (!TextUtils.isEmpty(str)) {
            s5bVar.O0 = new File(str);
        }
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            s5bVar.N0 = new File(str2);
        }
        s5bVar.K = this.e;
        String str3 = this.f;
        if (str3 != null) {
            s5bVar.L = new File(str3);
        }
        s5bVar.M = this.g;
        s5bVar.Y = this.h;
        long j = this.r;
        s5bVar.h0 = j;
        if (j > 0) {
            float f = j;
            s5bVar.Z = this.i / f;
            s5bVar.a0 = this.j / f;
        } else {
            s5bVar.Z = 0.0f;
            s5bVar.a0 = 1.0f;
        }
        s5bVar.Q = this.k;
        s5bVar.R = this.l;
        s5bVar.k0 = this.m;
        s5bVar.l0 = this.n;
        s5bVar.m0 = this.o;
        s5bVar.i0 = this.p;
        s5bVar.j0 = this.q;
        s5bVar.n0.setValues(this.s);
        s5bVar.A0 = this.t;
        s5bVar.B0 = this.u;
        ArrayList arrayList = null;
        String str4 = this.v;
        int i = 0;
        if (str4 != null) {
            SpannableString spannableString = new SpannableString(str4);
            if (eve.i2 == null) {
                eve.N();
            }
            CharSequence m = lw3.m(spannableString, eve.i2.getFontMetricsInt(), true, null, 0);
            n57.b(m, this.w, true, false, true, false, 0);
            s5bVar.C0 = n57.Q5(m, this.w, eve.i2.getFontMetricsInt(), false);
        } else {
            s5bVar.C0 = "";
        }
        ArrayList arrayList2 = s5bVar.F0;
        arrayList2.clear();
        arrayList2.addAll(this.x);
        String str5 = this.y;
        if (str5 != null) {
            s5bVar.P0 = new File(str5);
        }
        String str6 = this.z;
        if (str6 != null) {
            s5bVar.R0 = new File(str6);
        }
        s5bVar.S0 = this.A;
        s5bVar.T0 = this.B;
        s5bVar.U0 = this.C;
        String str7 = this.D;
        if (str7 != null) {
            s5bVar.Z0 = new File(str7);
        }
        s5bVar.a1 = this.E;
        s5bVar.I0 = this.F;
        s5bVar.g = this.G;
        s5bVar.f = this.H;
        s5bVar.e = this.I;
        s5bVar.J = this.L;
        s5bVar.I = this.K;
        s5bVar.H = this.J;
        s5bVar.w = this.M;
        s5bVar.x = this.N;
        s5bVar.y = this.O;
        s5bVar.z = this.P;
        s5bVar.A = this.Q;
        s5bVar.B = this.R;
        s5bVar.C = this.S;
        s5bVar.D = this.T;
        s5bVar.E = this.U;
        s5bVar.F = this.V;
        s5bVar.G = this.W;
        String str8 = this.X;
        if (str8 != null) {
            s5bVar.o0 = new File(str8);
        }
        s5bVar.p0 = this.Y;
        s5bVar.q0 = this.Z;
        s5bVar.r0 = this.a0;
        s5bVar.s0 = this.b0;
        s5bVar.t0 = this.c0;
        s5bVar.u0 = this.d0;
        s5bVar.P = this.e0;
        s5bVar.v0 = this.f0;
        s5bVar.J0 = this.g0;
        s5bVar.K0 = this.h0;
        s5bVar.L0 = this.i0;
        s5bVar.S = this.j0;
        int i2 = amf.C;
        ArrayList arrayList3 = this.k0;
        if (arrayList3 != null) {
            arrayList = new ArrayList();
            int size = arrayList3.size();
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                amf amfVar = (amf) obj;
                s5b s5bVar2 = new s5b();
                s5bVar2.K = amfVar.b;
                s5bVar2.Y = amfVar.c;
                s5bVar2.L = new File(amfVar.d);
                s5bVar2.P = amfVar.e;
                s5bVar2.U = amfVar.i;
                s5bVar2.X = amfVar.f;
                s5bVar2.V = amfVar.j;
                s5bVar2.W = amfVar.k;
                s5bVar2.k0 = amfVar.l;
                s5bVar2.l0 = amfVar.m;
                s5bVar2.h0 = amfVar.o;
                arrayList.add(s5bVar2);
            }
        }
        s5bVar.T = arrayList;
        return s5bVar;
    }

    public final void b(OutputSerializedData outputSerializedData) {
        ArrayList arrayList;
        outputSerializedData.writeInt32(-1318387531);
        outputSerializedData.writeInt64(this.b);
        outputSerializedData.writeString(this.c);
        outputSerializedData.writeBool(this.e);
        outputSerializedData.writeString(this.f);
        outputSerializedData.writeBool(this.g);
        outputSerializedData.writeBool(this.h);
        outputSerializedData.writeInt64(this.i);
        outputSerializedData.writeInt64(this.j);
        outputSerializedData.writeInt32(this.k);
        outputSerializedData.writeInt32(this.l);
        outputSerializedData.writeInt32(this.m);
        outputSerializedData.writeInt32(this.n);
        outputSerializedData.writeInt32(this.p);
        outputSerializedData.writeInt32(this.q);
        outputSerializedData.writeInt64(this.r);
        int i = 0;
        int i2 = 0;
        while (true) {
            float[] fArr = this.s;
            if (i2 >= fArr.length) {
                break;
            }
            outputSerializedData.writeFloat(fArr[i2]);
            i2++;
        }
        outputSerializedData.writeInt32(this.t);
        outputSerializedData.writeInt32(this.u);
        outputSerializedData.writeString(this.v);
        outputSerializedData.writeInt32(Vector.constructor);
        ArrayList arrayList2 = this.w;
        outputSerializedData.writeInt32(arrayList2 == null ? 0 : arrayList2.size());
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                ((wcc) arrayList2.get(i3)).serializeToStream(outputSerializedData);
            }
        }
        outputSerializedData.writeInt32(Vector.constructor);
        ArrayList arrayList3 = this.x;
        outputSerializedData.writeInt32(arrayList3 == null ? 0 : arrayList3.size());
        if (arrayList3 != null) {
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                ((j3c) arrayList3.get(i4)).serializeToStream(outputSerializedData);
            }
        }
        outputSerializedData.writeBool(false);
        outputSerializedData.writeString(this.y);
        outputSerializedData.writeInt64(this.A);
        outputSerializedData.writeInt32(Vector.constructor);
        ArrayList arrayList4 = this.B;
        outputSerializedData.writeInt32(arrayList4 == null ? 0 : arrayList4.size());
        if (arrayList4 != null) {
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((zlf) arrayList4.get(i5)).b(outputSerializedData, true);
            }
        }
        outputSerializedData.writeInt32(Vector.constructor);
        ArrayList arrayList5 = this.C;
        outputSerializedData.writeInt32(arrayList5 == null ? 0 : arrayList5.size());
        if (arrayList5 != null) {
            for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                ((hzb) arrayList5.get(i6)).serializeToStream(outputSerializedData);
            }
        }
        String str = this.D;
        if (str == null) {
            str = "";
        }
        outputSerializedData.writeString(str);
        xp6 xp6Var = this.E;
        if (xp6Var == null) {
            outputSerializedData.writeInt32(1450380236);
        } else {
            outputSerializedData.writeInt32(-1318387530);
            outputSerializedData.writeFloat(xp6Var.a);
            outputSerializedData.writeFloat(xp6Var.b);
            outputSerializedData.writeFloat(xp6Var.c);
            outputSerializedData.writeFloat(xp6Var.d);
            outputSerializedData.writeFloat(xp6Var.e);
            outputSerializedData.writeFloat(xp6Var.f);
            outputSerializedData.writeFloat(xp6Var.g);
            outputSerializedData.writeInt32(xp6Var.h);
            outputSerializedData.writeInt32(xp6Var.i);
            outputSerializedData.writeFloat(xp6Var.j);
            outputSerializedData.writeFloat(xp6Var.k);
            outputSerializedData.writeFloat(xp6Var.l);
            outputSerializedData.writeFloat(xp6Var.m);
            outputSerializedData.writeInt32(xp6Var.n);
            outputSerializedData.writeFloat(xp6Var.o);
            jv4 jv4Var = xp6Var.p;
            ((lb8) jv4Var.b).d(outputSerializedData);
            ((lb8) jv4Var.c).d(outputSerializedData);
            ((lb8) jv4Var.d).d(outputSerializedData);
            ((lb8) jv4Var.e).d(outputSerializedData);
            outputSerializedData.writeFloat(xp6Var.q);
            if (xp6Var.r == null) {
                outputSerializedData.writeInt32(1450380236);
            } else {
                outputSerializedData.writeInt32(-559038737);
                outputSerializedData.writeFloat(xp6Var.r.x);
                outputSerializedData.writeFloat(xp6Var.r.y);
            }
            outputSerializedData.writeFloat(xp6Var.s);
            outputSerializedData.writeFloat(xp6Var.t);
        }
        outputSerializedData.writeInt32(this.F);
        outputSerializedData.writeInt32(Vector.constructor);
        outputSerializedData.writeInt32(0);
        outputSerializedData.writeBool(this.G);
        outputSerializedData.writeInt32(this.H);
        outputSerializedData.writeInt64(this.I);
        outputSerializedData.writeInt64(this.L);
        outputSerializedData.writeInt64(this.K);
        outputSerializedData.writeInt64(this.J);
        outputSerializedData.writeString(this.z);
        outputSerializedData.writeBool(this.M);
        bvb bvbVar = this.N;
        if (bvbVar == null) {
            outputSerializedData.writeInt32(1450380236);
        } else {
            bvbVar.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.d);
        String str2 = this.O;
        if (str2 == null) {
            outputSerializedData.writeInt32(1450380236);
        } else {
            outputSerializedData.writeInt32(-1739392570);
            outputSerializedData.writeString(str2);
            String str3 = this.Q;
            if (str3 == null) {
                outputSerializedData.writeInt32(1450380236);
            } else {
                outputSerializedData.writeInt32(-1222740358);
                outputSerializedData.writeString(str3);
            }
            String str4 = this.R;
            if (str4 == null) {
                outputSerializedData.writeInt32(1450380236);
            } else {
                outputSerializedData.writeInt32(-1222740358);
                outputSerializedData.writeString(str4);
            }
            outputSerializedData.writeInt64(this.S);
            outputSerializedData.writeInt64(this.T);
            outputSerializedData.writeFloat(this.U);
            outputSerializedData.writeFloat(this.V);
            outputSerializedData.writeFloat(this.W);
        }
        r2c r2cVar = this.f0;
        if (r2cVar != null) {
            r2cVar.serializeToStream(outputSerializedData);
        } else {
            new a3c();
            outputSerializedData.writeInt32(2107670217);
        }
        String str5 = this.X;
        if (TextUtils.isEmpty(str5)) {
            outputSerializedData.writeInt32(1450380236);
        } else {
            outputSerializedData.writeInt32(884090137);
            outputSerializedData.writeString(str5);
            outputSerializedData.writeInt64(this.Z);
            outputSerializedData.writeInt64(this.a0);
            outputSerializedData.writeFloat(this.b0);
            outputSerializedData.writeFloat(this.c0);
            outputSerializedData.writeFloat(this.d0);
        }
        outputSerializedData.writeFloat(this.e0);
        outputSerializedData.writeInt64(this.g0);
        String str6 = this.h0;
        outputSerializedData.writeString(str6 != null ? str6 : "");
        c1c c1cVar = this.i0;
        if (c1cVar == null) {
            outputSerializedData.writeInt32(1450380236);
        } else {
            c1cVar.serializeToStream(outputSerializedData);
        }
        mk2 mk2Var = this.j0;
        if (mk2Var == null || mk2Var.e.size() <= 1 || (arrayList = this.k0) == null || arrayList.size() <= 1) {
            outputSerializedData.writeInt32(1450380236);
        } else {
            outputSerializedData.writeInt32(-559038737);
            outputSerializedData.writeString(mk2Var.a);
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((amf) obj).serializeToStream(outputSerializedData);
            }
        }
        op6 op6Var = this.o;
        if (op6Var == null) {
            outputSerializedData.writeInt32(1450380236);
        } else {
            op6Var.serializeToStream(outputSerializedData);
        }
        hzb hzbVar = this.P;
        if (hzbVar == null) {
            outputSerializedData.writeInt32(1450380236);
        } else {
            hzbVar.serializeToStream(outputSerializedData);
        }
    }

    public qr3(s5b s5bVar) {
        float[] fArr = new float[9];
        this.s = fArr;
        ArrayList arrayList = new ArrayList();
        this.x = arrayList;
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.a = s5bVar.b;
        this.b = s5bVar.d;
        File file = s5bVar.O0;
        this.c = file == null ? "" : file.toString();
        File file2 = s5bVar.N0;
        this.d = file2 == null ? "" : file2.toString();
        this.e = s5bVar.K;
        File file3 = s5bVar.L;
        this.f = file3 == null ? "" : file3.toString();
        this.g = s5bVar.M;
        this.h = s5bVar.Y;
        float f = s5bVar.Z;
        long j = s5bVar.h0;
        float f2 = j;
        this.i = (long) (f * f2);
        this.j = (long) (s5bVar.a0 * f2);
        this.k = s5bVar.Q;
        this.l = s5bVar.R;
        this.m = s5bVar.k0;
        this.n = s5bVar.l0;
        this.o = s5bVar.m0;
        this.p = s5bVar.i0;
        this.q = s5bVar.j0;
        this.r = j;
        s5bVar.n0.getValues(fArr);
        this.t = s5bVar.A0;
        this.u = s5bVar.B0;
        CharSequence[] charSequenceArr = {s5bVar.C0};
        this.w = s5bVar.D0 ? ut6.e0(s5bVar.a).Z(charSequenceArr, true, true) : null;
        CharSequence charSequence = charSequenceArr[0];
        this.v = charSequence == null ? "" : charSequence.toString();
        arrayList.addAll(s5bVar.F0);
        File file4 = s5bVar.P0;
        this.y = file4 == null ? "" : file4.toString();
        File file5 = s5bVar.R0;
        this.z = file5 == null ? "" : file5.toString();
        this.A = s5bVar.S0;
        this.B = s5bVar.T0;
        this.C = s5bVar.U0;
        File file6 = s5bVar.Z0;
        this.D = file6 != null ? file6.toString() : "";
        this.E = s5bVar.a1;
        this.F = s5bVar.I0;
        this.M = s5bVar.w;
        this.N = s5bVar.x;
        this.O = s5bVar.y;
        this.P = s5bVar.z;
        this.Q = s5bVar.A;
        this.R = s5bVar.B;
        this.S = s5bVar.C;
        this.T = s5bVar.D;
        this.U = s5bVar.E;
        this.V = s5bVar.F;
        this.W = s5bVar.G;
        File file7 = s5bVar.o0;
        this.X = file7 != null ? file7.getAbsolutePath() : null;
        this.Y = s5bVar.p0;
        this.Z = s5bVar.q0;
        this.a0 = s5bVar.r0;
        this.b0 = s5bVar.s0;
        this.c0 = s5bVar.t0;
        this.d0 = s5bVar.u0;
        this.e0 = s5bVar.P;
        this.f0 = s5bVar.v0;
        this.g0 = s5bVar.J0;
        this.h0 = s5bVar.K0;
        this.i0 = s5bVar.L0;
        this.j0 = s5bVar.S;
        this.k0 = amf.a(s5bVar);
    }
}

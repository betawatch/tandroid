// default package

import android.graphics.PointF;
import android.text.SpannableString;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class px3 {
    public final long A;
    public final ArrayList B;
    public final ArrayList C;
    public final String D;
    public final h17 E;
    public final int F;
    public boolean G;
    public int H;
    public long I;
    public long J;
    public long K;
    public long L;
    public final boolean M;
    public final TLRPC.TL_error N;
    public final String O;
    public final TLRPC.InputDocument P;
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
    public final TLRPC.InputPeer f0;
    public final boolean g;
    public final long g0;
    public final boolean h;
    public final String h0;
    public final long i;
    public final TLRPC.InputMedia i0;
    public final long j;
    public final ip2 j0;
    public final int k;
    public final ArrayList k0;
    public final int l;
    public final int m;
    public final int n;
    public final x07 o;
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

    public px3(NativeByteBuffer nativeByteBuffer) {
        int readInt32;
        this.s = new float[9];
        this.x = new ArrayList();
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        if (nativeByteBuffer.readInt32(true) != -1318387531) {
            zq4.h("StoryDraft parse error");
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
            zq4.h("Vector magic in StoryDraft parse error (1)");
            throw null;
        }
        int readInt322 = nativeByteBuffer.readInt32(true);
        for (int i2 = 0; i2 < readInt322; i2++) {
            if (this.w == null) {
                this.w = new ArrayList();
            }
            this.w.add(TLRPC.MessageEntity.TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
        }
        if (nativeByteBuffer.readInt32(true) != 481674261) {
            zq4.h("Vector magic in StoryDraft parse error (2)");
            throw null;
        }
        int readInt323 = nativeByteBuffer.readInt32(true);
        this.x.clear();
        for (int i3 = 0; i3 < readInt323; i3++) {
            this.x.add(TLRPC.InputPrivacyRule.TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
        }
        nativeByteBuffer.readBool(true);
        String readString4 = nativeByteBuffer.readString(true);
        this.y = readString4;
        if (readString4 != null && readString4.length() == 0) {
            this.y = null;
        }
        this.A = nativeByteBuffer.readInt64(true);
        if (nativeByteBuffer.readInt32(true) != 481674261) {
            zq4.h("Vector magic in StoryDraft parse error (3)");
            throw null;
        }
        int readInt324 = nativeByteBuffer.readInt32(true);
        for (int i4 = 0; i4 < readInt324; i4++) {
            if (this.B == null) {
                this.B = new ArrayList();
            }
            this.B.add(new bie(nativeByteBuffer, true, true));
        }
        if (nativeByteBuffer.readInt32(true) != 481674261) {
            zq4.h("Vector magic in StoryDraft parse error (4)");
            throw null;
        }
        int readInt325 = nativeByteBuffer.readInt32(true);
        for (int i5 = 0; i5 < readInt325; i5++) {
            if (this.C == null) {
                this.C = new ArrayList();
            }
            this.C.add(TLRPC.InputDocument.TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
        }
        String readString5 = nativeByteBuffer.readString(true);
        this.D = readString5;
        if (readString5 != null && readString5.length() == 0) {
            this.D = null;
        }
        int readInt326 = nativeByteBuffer.readInt32(true);
        if (readInt326 == 1450380236) {
            this.E = null;
        } else if (readInt326 == -1318387530) {
            h17 h17Var = new h17();
            this.E = h17Var;
            h17Var.a = nativeByteBuffer.readFloat(true);
            h17Var.b = nativeByteBuffer.readFloat(true);
            h17Var.c = nativeByteBuffer.readFloat(true);
            h17Var.d = nativeByteBuffer.readFloat(true);
            h17Var.e = nativeByteBuffer.readFloat(true);
            h17Var.f = nativeByteBuffer.readFloat(true);
            h17Var.g = nativeByteBuffer.readFloat(true);
            h17Var.h = nativeByteBuffer.readInt32(true);
            h17Var.i = nativeByteBuffer.readInt32(true);
            h17Var.j = nativeByteBuffer.readFloat(true);
            h17Var.k = nativeByteBuffer.readFloat(true);
            h17Var.l = nativeByteBuffer.readFloat(true);
            h17Var.m = nativeByteBuffer.readFloat(true);
            h17Var.n = nativeByteBuffer.readInt32(true);
            h17Var.o = nativeByteBuffer.readFloat(true);
            s35 s35Var = h17Var.p;
            ((po8) s35Var.b).c(nativeByteBuffer);
            ((po8) s35Var.c).c(nativeByteBuffer);
            ((po8) s35Var.d).c(nativeByteBuffer);
            ((po8) s35Var.e).c(nativeByteBuffer);
            h17Var.q = nativeByteBuffer.readFloat(true);
            if (nativeByteBuffer.readInt32(true) == 1450380236) {
                h17Var.r = null;
            } else {
                PointF pointF = h17Var.r;
                if (pointF == null) {
                    pointF = new PointF();
                    h17Var.r = pointF;
                }
                pointF.x = nativeByteBuffer.readFloat(true);
                h17Var.r.y = nativeByteBuffer.readFloat(true);
            }
            h17Var.s = nativeByteBuffer.readFloat(true);
            h17Var.t = nativeByteBuffer.readFloat(true);
        }
        if (nativeByteBuffer.remaining() >= 4) {
            this.F = nativeByteBuffer.readInt32(true);
        }
        if (nativeByteBuffer.remaining() > 0) {
            if (nativeByteBuffer.readInt32(true) != 481674261) {
                zq4.h("Vector magic in StoryDraft parse error (5)");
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
            int readInt327 = nativeByteBuffer.readInt32(true);
            if (readInt327 == 1450380236) {
                this.N = null;
            } else {
                this.N = TLRPC.TL_error.TLdeserialize(nativeByteBuffer, readInt327, true);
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
            this.f0 = TLRPC.InputPeer.TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(true), true);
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
            int readInt328 = nativeByteBuffer.readInt32(true);
            if (readInt328 != 1450380236) {
                this.i0 = TLRPC.InputMedia.TLdeserialize(nativeByteBuffer, readInt328, true);
            }
        }
        if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == -559038737) {
            this.j0 = new ip2(nativeByteBuffer.readString(true));
            this.k0 = new ArrayList();
            for (int i6 = 0; i6 < this.j0.e.size(); i6++) {
                cie cieVar = new cie();
                cieVar.readParams(nativeByteBuffer, true);
                cieVar.r = (hp2) this.j0.e.get(i6);
                this.k0.add(cieVar);
            }
        }
        if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 1151577037) {
            x07 x07Var = new x07();
            this.o = x07Var;
            x07Var.readParams(nativeByteBuffer, true);
        }
        if (nativeByteBuffer.remaining() <= 0 || (readInt32 = nativeByteBuffer.readInt32(true)) != 448771445) {
            return;
        }
        this.P = TLRPC.InputDocument.TLdeserialize(nativeByteBuffer, readInt32, true);
    }

    public final vqb a() {
        vqb vqbVar = new vqb();
        vqbVar.b = this.a;
        vqbVar.c = true;
        vqbVar.d = this.b;
        String str = this.c;
        if (!TextUtils.isEmpty(str)) {
            vqbVar.O0 = new File(str);
        }
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            vqbVar.N0 = new File(str2);
        }
        vqbVar.K = this.e;
        String str3 = this.f;
        if (str3 != null) {
            vqbVar.L = new File(str3);
        }
        vqbVar.M = this.g;
        vqbVar.Y = this.h;
        long j = this.r;
        vqbVar.h0 = j;
        if (j > 0) {
            float f = j;
            vqbVar.Z = this.i / f;
            vqbVar.a0 = this.j / f;
        } else {
            vqbVar.Z = 0.0f;
            vqbVar.a0 = 1.0f;
        }
        vqbVar.Q = this.k;
        vqbVar.R = this.l;
        vqbVar.k0 = this.m;
        vqbVar.l0 = this.n;
        vqbVar.m0 = this.o;
        vqbVar.i0 = this.p;
        vqbVar.j0 = this.q;
        vqbVar.n0.setValues(this.s);
        vqbVar.A0 = this.t;
        vqbVar.B0 = this.u;
        ArrayList arrayList = null;
        String str4 = this.v;
        int i = 0;
        if (str4 != null) {
            SpannableString spannableString = new SpannableString(str4);
            if (fqd.i2 == null) {
                fqd.N();
            }
            CharSequence m = o24.m(spannableString, fqd.i2.getFontMetricsInt(), true, null, 0);
            hh7.b(m, this.w, true, false, true, false, 0);
            vqbVar.C0 = hh7.O5(m, this.w, fqd.i2.getFontMetricsInt(), false);
        } else {
            vqbVar.C0 = "";
        }
        ArrayList arrayList2 = vqbVar.F0;
        arrayList2.clear();
        arrayList2.addAll(this.x);
        String str5 = this.y;
        if (str5 != null) {
            vqbVar.P0 = new File(str5);
        }
        String str6 = this.z;
        if (str6 != null) {
            vqbVar.R0 = new File(str6);
        }
        vqbVar.S0 = this.A;
        vqbVar.T0 = this.B;
        vqbVar.U0 = this.C;
        String str7 = this.D;
        if (str7 != null) {
            vqbVar.Z0 = new File(str7);
        }
        vqbVar.a1 = this.E;
        vqbVar.I0 = this.F;
        vqbVar.g = this.G;
        vqbVar.f = this.H;
        vqbVar.e = this.I;
        vqbVar.J = this.L;
        vqbVar.I = this.K;
        vqbVar.H = this.J;
        vqbVar.w = this.M;
        vqbVar.x = this.N;
        vqbVar.y = this.O;
        vqbVar.z = this.P;
        vqbVar.A = this.Q;
        vqbVar.B = this.R;
        vqbVar.C = this.S;
        vqbVar.D = this.T;
        vqbVar.E = this.U;
        vqbVar.F = this.V;
        vqbVar.G = this.W;
        String str8 = this.X;
        if (str8 != null) {
            vqbVar.o0 = new File(str8);
        }
        vqbVar.p0 = this.Y;
        vqbVar.q0 = this.Z;
        vqbVar.r0 = this.a0;
        vqbVar.s0 = this.b0;
        vqbVar.t0 = this.c0;
        vqbVar.u0 = this.d0;
        vqbVar.P = this.e0;
        vqbVar.v0 = this.f0;
        vqbVar.J0 = this.g0;
        vqbVar.K0 = this.h0;
        vqbVar.L0 = this.i0;
        vqbVar.S = this.j0;
        int i2 = cie.C;
        ArrayList arrayList3 = this.k0;
        if (arrayList3 != null) {
            arrayList = new ArrayList();
            int size = arrayList3.size();
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                cie cieVar = (cie) obj;
                vqb vqbVar2 = new vqb();
                vqbVar2.K = cieVar.b;
                vqbVar2.Y = cieVar.c;
                vqbVar2.L = new File(cieVar.d);
                vqbVar2.P = cieVar.e;
                vqbVar2.U = cieVar.i;
                vqbVar2.X = cieVar.f;
                vqbVar2.V = cieVar.j;
                vqbVar2.W = cieVar.k;
                vqbVar2.k0 = cieVar.l;
                vqbVar2.l0 = cieVar.m;
                vqbVar2.h0 = cieVar.o;
                arrayList.add(vqbVar2);
            }
        }
        vqbVar.T = arrayList;
        return vqbVar;
    }

    public final void b(NativeByteBuffer nativeByteBuffer) {
        ArrayList arrayList;
        nativeByteBuffer.writeInt32(-1318387531);
        nativeByteBuffer.writeInt64(this.b);
        nativeByteBuffer.writeString(this.c);
        nativeByteBuffer.writeBool(this.e);
        nativeByteBuffer.writeString(this.f);
        nativeByteBuffer.writeBool(this.g);
        nativeByteBuffer.writeBool(this.h);
        nativeByteBuffer.writeInt64(this.i);
        nativeByteBuffer.writeInt64(this.j);
        nativeByteBuffer.writeInt32(this.k);
        nativeByteBuffer.writeInt32(this.l);
        nativeByteBuffer.writeInt32(this.m);
        nativeByteBuffer.writeInt32(this.n);
        nativeByteBuffer.writeInt32(this.p);
        nativeByteBuffer.writeInt32(this.q);
        nativeByteBuffer.writeInt64(this.r);
        int i = 0;
        int i2 = 0;
        while (true) {
            float[] fArr = this.s;
            if (i2 >= fArr.length) {
                break;
            }
            nativeByteBuffer.writeFloat(fArr[i2]);
            i2++;
        }
        nativeByteBuffer.writeInt32(this.t);
        nativeByteBuffer.writeInt32(this.u);
        nativeByteBuffer.writeString(this.v);
        nativeByteBuffer.writeInt32(Vector.constructor);
        ArrayList arrayList2 = this.w;
        nativeByteBuffer.writeInt32(arrayList2 == null ? 0 : arrayList2.size());
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                ((TLRPC.MessageEntity) arrayList2.get(i3)).serializeToStream(nativeByteBuffer);
            }
        }
        nativeByteBuffer.writeInt32(Vector.constructor);
        ArrayList arrayList3 = this.x;
        nativeByteBuffer.writeInt32(arrayList3 == null ? 0 : arrayList3.size());
        if (arrayList3 != null) {
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                ((TLRPC.InputPrivacyRule) arrayList3.get(i4)).serializeToStream(nativeByteBuffer);
            }
        }
        nativeByteBuffer.writeBool(false);
        nativeByteBuffer.writeString(this.y);
        nativeByteBuffer.writeInt64(this.A);
        nativeByteBuffer.writeInt32(Vector.constructor);
        ArrayList arrayList4 = this.B;
        nativeByteBuffer.writeInt32(arrayList4 == null ? 0 : arrayList4.size());
        if (arrayList4 != null) {
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((bie) arrayList4.get(i5)).b(nativeByteBuffer, true);
            }
        }
        nativeByteBuffer.writeInt32(Vector.constructor);
        ArrayList arrayList5 = this.C;
        nativeByteBuffer.writeInt32(arrayList5 == null ? 0 : arrayList5.size());
        if (arrayList5 != null) {
            for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                ((TLRPC.InputDocument) arrayList5.get(i6)).serializeToStream(nativeByteBuffer);
            }
        }
        String str = this.D;
        if (str == null) {
            str = "";
        }
        nativeByteBuffer.writeString(str);
        h17 h17Var = this.E;
        if (h17Var == null) {
            nativeByteBuffer.writeInt32(TLRPC.TL_null.constructor);
        } else {
            nativeByteBuffer.writeInt32(-1318387530);
            nativeByteBuffer.writeFloat(h17Var.a);
            nativeByteBuffer.writeFloat(h17Var.b);
            nativeByteBuffer.writeFloat(h17Var.c);
            nativeByteBuffer.writeFloat(h17Var.d);
            nativeByteBuffer.writeFloat(h17Var.e);
            nativeByteBuffer.writeFloat(h17Var.f);
            nativeByteBuffer.writeFloat(h17Var.g);
            nativeByteBuffer.writeInt32(h17Var.h);
            nativeByteBuffer.writeInt32(h17Var.i);
            nativeByteBuffer.writeFloat(h17Var.j);
            nativeByteBuffer.writeFloat(h17Var.k);
            nativeByteBuffer.writeFloat(h17Var.l);
            nativeByteBuffer.writeFloat(h17Var.m);
            nativeByteBuffer.writeInt32(h17Var.n);
            nativeByteBuffer.writeFloat(h17Var.o);
            s35 s35Var = h17Var.p;
            ((po8) s35Var.b).d(nativeByteBuffer);
            ((po8) s35Var.c).d(nativeByteBuffer);
            ((po8) s35Var.d).d(nativeByteBuffer);
            ((po8) s35Var.e).d(nativeByteBuffer);
            nativeByteBuffer.writeFloat(h17Var.q);
            if (h17Var.r == null) {
                nativeByteBuffer.writeInt32(TLRPC.TL_null.constructor);
            } else {
                nativeByteBuffer.writeInt32(-559038737);
                nativeByteBuffer.writeFloat(h17Var.r.x);
                nativeByteBuffer.writeFloat(h17Var.r.y);
            }
            nativeByteBuffer.writeFloat(h17Var.s);
            nativeByteBuffer.writeFloat(h17Var.t);
        }
        nativeByteBuffer.writeInt32(this.F);
        nativeByteBuffer.writeInt32(Vector.constructor);
        nativeByteBuffer.writeInt32(0);
        nativeByteBuffer.writeBool(this.G);
        nativeByteBuffer.writeInt32(this.H);
        nativeByteBuffer.writeInt64(this.I);
        nativeByteBuffer.writeInt64(this.L);
        nativeByteBuffer.writeInt64(this.K);
        nativeByteBuffer.writeInt64(this.J);
        nativeByteBuffer.writeString(this.z);
        nativeByteBuffer.writeBool(this.M);
        TLRPC.TL_error tL_error = this.N;
        if (tL_error == null) {
            nativeByteBuffer.writeInt32(TLRPC.TL_null.constructor);
        } else {
            tL_error.serializeToStream(nativeByteBuffer);
        }
        nativeByteBuffer.writeString(this.d);
        String str2 = this.O;
        if (str2 == null) {
            nativeByteBuffer.writeInt32(TLRPC.TL_null.constructor);
        } else {
            nativeByteBuffer.writeInt32(TLRPC.TL_documentAttributeAudio.constructor);
            nativeByteBuffer.writeString(str2);
            String str3 = this.Q;
            if (str3 == null) {
                nativeByteBuffer.writeInt32(TLRPC.TL_null.constructor);
            } else {
                nativeByteBuffer.writeInt32(TLRPC.TL_jsonString.constructor);
                nativeByteBuffer.writeString(str3);
            }
            String str4 = this.R;
            if (str4 == null) {
                nativeByteBuffer.writeInt32(TLRPC.TL_null.constructor);
            } else {
                nativeByteBuffer.writeInt32(TLRPC.TL_jsonString.constructor);
                nativeByteBuffer.writeString(str4);
            }
            nativeByteBuffer.writeInt64(this.S);
            nativeByteBuffer.writeInt64(this.T);
            nativeByteBuffer.writeFloat(this.U);
            nativeByteBuffer.writeFloat(this.V);
            nativeByteBuffer.writeFloat(this.W);
        }
        TLRPC.InputPeer inputPeer = this.f0;
        if (inputPeer != null) {
            inputPeer.serializeToStream(nativeByteBuffer);
        } else {
            new TLRPC.TL_inputPeerSelf().serializeToStream(nativeByteBuffer);
        }
        String str5 = this.X;
        if (TextUtils.isEmpty(str5)) {
            nativeByteBuffer.writeInt32(TLRPC.TL_null.constructor);
        } else {
            nativeByteBuffer.writeInt32(TLRPC.TL_documentAttributeVideo.constructor);
            nativeByteBuffer.writeString(str5);
            nativeByteBuffer.writeInt64(this.Z);
            nativeByteBuffer.writeInt64(this.a0);
            nativeByteBuffer.writeFloat(this.b0);
            nativeByteBuffer.writeFloat(this.c0);
            nativeByteBuffer.writeFloat(this.d0);
        }
        nativeByteBuffer.writeFloat(this.e0);
        nativeByteBuffer.writeInt64(this.g0);
        String str6 = this.h0;
        nativeByteBuffer.writeString(str6 != null ? str6 : "");
        TLRPC.InputMedia inputMedia = this.i0;
        if (inputMedia == null) {
            nativeByteBuffer.writeInt32(TLRPC.TL_null.constructor);
        } else {
            inputMedia.serializeToStream(nativeByteBuffer);
        }
        ip2 ip2Var = this.j0;
        if (ip2Var == null || ip2Var.e.size() <= 1 || (arrayList = this.k0) == null || arrayList.size() <= 1) {
            nativeByteBuffer.writeInt32(TLRPC.TL_null.constructor);
        } else {
            nativeByteBuffer.writeInt32(-559038737);
            nativeByteBuffer.writeString(ip2Var.a);
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((cie) obj).serializeToStream(nativeByteBuffer);
            }
        }
        x07 x07Var = this.o;
        if (x07Var == null) {
            nativeByteBuffer.writeInt32(TLRPC.TL_null.constructor);
        } else {
            x07Var.serializeToStream(nativeByteBuffer);
        }
        TLRPC.InputDocument inputDocument = this.P;
        if (inputDocument == null) {
            nativeByteBuffer.writeInt32(TLRPC.TL_null.constructor);
        } else {
            inputDocument.serializeToStream(nativeByteBuffer);
        }
    }

    public px3(vqb vqbVar) {
        float[] fArr = new float[9];
        this.s = fArr;
        ArrayList arrayList = new ArrayList();
        this.x = arrayList;
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.a = vqbVar.b;
        this.b = vqbVar.d;
        File file = vqbVar.O0;
        this.c = file == null ? "" : file.toString();
        File file2 = vqbVar.N0;
        this.d = file2 == null ? "" : file2.toString();
        this.e = vqbVar.K;
        File file3 = vqbVar.L;
        this.f = file3 == null ? "" : file3.toString();
        this.g = vqbVar.M;
        this.h = vqbVar.Y;
        float f = vqbVar.Z;
        long j = vqbVar.h0;
        float f2 = j;
        this.i = (long) (f * f2);
        this.j = (long) (vqbVar.a0 * f2);
        this.k = vqbVar.Q;
        this.l = vqbVar.R;
        this.m = vqbVar.k0;
        this.n = vqbVar.l0;
        this.o = vqbVar.m0;
        this.p = vqbVar.i0;
        this.q = vqbVar.j0;
        this.r = j;
        vqbVar.n0.getValues(fArr);
        this.t = vqbVar.A0;
        this.u = vqbVar.B0;
        CharSequence[] charSequenceArr = {vqbVar.C0};
        this.w = vqbVar.D0 ? c57.e0(vqbVar.a).Z(charSequenceArr, true, true) : null;
        CharSequence charSequence = charSequenceArr[0];
        this.v = charSequence == null ? "" : charSequence.toString();
        arrayList.addAll(vqbVar.F0);
        File file4 = vqbVar.P0;
        this.y = file4 == null ? "" : file4.toString();
        File file5 = vqbVar.R0;
        this.z = file5 == null ? "" : file5.toString();
        this.A = vqbVar.S0;
        this.B = vqbVar.T0;
        this.C = vqbVar.U0;
        File file6 = vqbVar.Z0;
        this.D = file6 != null ? file6.toString() : "";
        this.E = vqbVar.a1;
        this.F = vqbVar.I0;
        this.M = vqbVar.w;
        this.N = vqbVar.x;
        this.O = vqbVar.y;
        this.P = vqbVar.z;
        this.Q = vqbVar.A;
        this.R = vqbVar.B;
        this.S = vqbVar.C;
        this.T = vqbVar.D;
        this.U = vqbVar.E;
        this.V = vqbVar.F;
        this.W = vqbVar.G;
        File file7 = vqbVar.o0;
        this.X = file7 != null ? file7.getAbsolutePath() : null;
        this.Y = vqbVar.p0;
        this.Z = vqbVar.q0;
        this.a0 = vqbVar.r0;
        this.b0 = vqbVar.s0;
        this.c0 = vqbVar.t0;
        this.d0 = vqbVar.u0;
        this.e0 = vqbVar.P;
        this.f0 = vqbVar.v0;
        this.g0 = vqbVar.J0;
        this.h0 = vqbVar.K0;
        this.i0 = vqbVar.L0;
        this.j0 = vqbVar.S;
        this.k0 = cie.a(vqbVar);
    }
}

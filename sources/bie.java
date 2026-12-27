// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.AbstractSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bie {
    public boolean A;
    public TLRPC.Document B;
    public Object C;
    public RLottieNative D;
    public float E;
    public float F;
    public Bitmap G;
    public Matrix H;
    public View I;
    public Canvas J;
    public fo K;
    public boolean L;
    public Canvas M;
    public TL_stories.MediaArea N;
    public TLRPC.MessageMedia O;
    public l2f P;
    public float Q;
    public long R;
    public long S;
    public long T;
    public long U;
    public long V;
    public long W;
    public int[] X;
    public int Y;
    public int Z;
    public byte a;
    public ej6 a0;
    public byte b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public String j;
    public ArrayList k;
    public int l;
    public int m;
    public jb8 n;
    public String o;
    public int p;
    public int q;
    public int r;
    public float s;
    public String t;
    public x07 u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    public bie(AbstractSerializedData abstractSerializedData, boolean z, boolean z2) {
        jb8 jb8Var;
        int readInt32;
        this.j = "";
        this.k = new ArrayList();
        this.t = "";
        this.v = 1.0f;
        this.a = abstractSerializedData.readByte(z2);
        this.b = abstractSerializedData.readByte(z2);
        this.c = abstractSerializedData.readFloat(z2);
        this.d = abstractSerializedData.readFloat(z2);
        this.e = abstractSerializedData.readFloat(z2);
        this.f = abstractSerializedData.readFloat(z2);
        this.g = abstractSerializedData.readFloat(z2);
        this.j = abstractSerializedData.readString(z2);
        int readInt322 = abstractSerializedData.readInt32(z2);
        for (int i = 0; i < readInt322; i++) {
            aie aieVar = new aie();
            abstractSerializedData.readInt32(z2);
            aieVar.readParams(abstractSerializedData, z2);
            this.k.add(aieVar);
        }
        this.l = abstractSerializedData.readInt32(z2);
        this.m = abstractSerializedData.readInt32(z2);
        this.q = abstractSerializedData.readInt32(z2);
        this.r = abstractSerializedData.readInt32(z2);
        this.p = abstractSerializedData.readInt32(z2);
        String readString = abstractSerializedData.readString(z2);
        this.o = readString;
        jb8 jb8Var2 = jb8.e;
        ej6 ej6Var = null;
        if (readString != null && !TextUtils.isEmpty(readString)) {
            List a = jb8.a();
            for (int i2 = 0; i2 < a.size(); i2++) {
                jb8Var = (jb8) a.get(i2);
                if (jb8Var != null && TextUtils.equals(readString, jb8Var.a)) {
                    break;
                }
            }
        }
        jb8Var = null;
        this.n = jb8Var;
        this.v = abstractSerializedData.readFloat(z2);
        this.w = abstractSerializedData.readFloat(z2);
        this.x = abstractSerializedData.readFloat(z2);
        this.y = abstractSerializedData.readFloat(z2);
        this.z = abstractSerializedData.readFloat(z2);
        if (z) {
            int readInt323 = abstractSerializedData.readInt32(z2);
            if (readInt323 == 1450380236) {
                this.B = null;
            } else {
                this.B = TLRPC.Document.TLdeserialize(abstractSerializedData, readInt323, z2);
            }
        }
        byte b = this.a;
        if (b == 3) {
            this.Q = abstractSerializedData.readFloat(z2);
            this.N = TL_stories.MediaArea.TLdeserialize(abstractSerializedData, abstractSerializedData.readInt32(z2), z2);
            this.O = TLRPC.MessageMedia.TLdeserialize(abstractSerializedData, abstractSerializedData.readInt32(z2), z2);
            if (abstractSerializedData.remaining() <= 0 || abstractSerializedData.readInt32(z2) != -559038737) {
                return;
            }
            String readString2 = abstractSerializedData.readString(z2);
            TLRPC.MessageMedia messageMedia = this.O;
            if (messageMedia instanceof TLRPC.TL_messageMediaVenue) {
                ((TLRPC.TL_messageMediaVenue) messageMedia).emoji = readString2;
                return;
            }
            return;
        }
        if (b == 7) {
            this.Q = abstractSerializedData.readFloat(z2);
            this.N = TL_stories.MediaArea.TLdeserialize(abstractSerializedData, abstractSerializedData.readInt32(z2), z2);
            int readInt324 = abstractSerializedData.readInt32(z2);
            if (-625858389 != readInt324) {
                int i3 = ej6.j;
            } else {
                ej6Var = new ej6();
            }
            this.a0 = (ej6) TLObject.TLdeserialize((Class<ej6>) ej6.class, ej6Var, abstractSerializedData, readInt324, z2);
            return;
        }
        if (b == 4) {
            this.N = TL_stories.MediaArea.TLdeserialize(abstractSerializedData, abstractSerializedData.readInt32(z2), z2);
            return;
        }
        if (b == 5) {
            this.R = abstractSerializedData.readInt64(z2);
            this.S = abstractSerializedData.readInt64(z2);
            this.T = abstractSerializedData.readInt64(z2);
            this.U = abstractSerializedData.readInt64(z2);
            return;
        }
        if (b == 11 || b == 10) {
            this.V = abstractSerializedData.readInt64(z2);
            this.W = abstractSerializedData.readInt64(z2);
            if (this.a == 11 && (readInt32 = abstractSerializedData.readInt32(z2)) > 0 && readInt32 <= 4096) {
                this.X = new int[readInt32];
                for (int i4 = 0; i4 < readInt32; i4++) {
                    this.X[i4] = abstractSerializedData.readInt32(z2);
                }
            }
            this.a = (byte) 11;
            return;
        }
        if (b == 2) {
            this.t = abstractSerializedData.readString(z2);
            if (abstractSerializedData.readInt32(z2) == 1151577037) {
                x07 x07Var = new x07();
                this.u = x07Var;
                x07Var.readParams(abstractSerializedData, z2);
                return;
            }
            return;
        }
        if (b == 8 && abstractSerializedData.readInt32(z2) == 132805945) {
            l2f l2fVar = new l2f();
            l2fVar.a = abstractSerializedData.readDouble(false);
            l2fVar.b = abstractSerializedData.readDouble(false);
            l2fVar.c = abstractSerializedData.readString(false);
            l2fVar.d = abstractSerializedData.readFloat(false);
            this.P = l2fVar;
        }
    }

    public final bie a() {
        bie bieVar = new bie();
        bieVar.a = this.a;
        bieVar.b = this.b;
        bieVar.c = this.c;
        bieVar.d = this.d;
        bieVar.e = this.e;
        bieVar.f = this.f;
        bieVar.g = this.g;
        bieVar.i = this.i;
        bieVar.j = this.j;
        if (this.k != null) {
            ArrayList arrayList = new ArrayList();
            bieVar.k = arrayList;
            arrayList.addAll(this.k);
        }
        bieVar.l = this.l;
        bieVar.m = this.m;
        bieVar.n = this.n;
        bieVar.o = this.o;
        bieVar.p = this.p;
        bieVar.q = this.q;
        bieVar.r = this.r;
        bieVar.s = this.s;
        bieVar.v = this.v;
        bieVar.w = this.w;
        bieVar.x = this.x;
        bieVar.y = this.y;
        bieVar.z = this.z;
        bieVar.B = this.B;
        bieVar.C = this.C;
        bieVar.D = this.D;
        bieVar.E = this.E;
        bieVar.F = this.F;
        bieVar.G = this.G;
        bieVar.I = this.I;
        bieVar.J = this.J;
        bieVar.K = this.K;
        bieVar.M = this.M;
        bieVar.N = this.N;
        bieVar.O = this.O;
        bieVar.Q = this.Q;
        bieVar.Y = this.Y;
        bieVar.Z = this.Z;
        bieVar.R = this.R;
        bieVar.U = this.U;
        bieVar.S = this.S;
        bieVar.T = this.T;
        bieVar.V = this.V;
        bieVar.W = this.W;
        bieVar.X = this.X;
        bieVar.a0 = this.a0;
        bieVar.P = this.P;
        return bieVar;
    }

    public final void b(AbstractSerializedData abstractSerializedData, boolean z) {
        String str;
        abstractSerializedData.writeByte(this.a);
        abstractSerializedData.writeByte(this.b);
        abstractSerializedData.writeFloat(this.c);
        abstractSerializedData.writeFloat(this.d);
        abstractSerializedData.writeFloat(this.e);
        abstractSerializedData.writeFloat(this.f);
        abstractSerializedData.writeFloat(this.g);
        abstractSerializedData.writeString(this.j);
        abstractSerializedData.writeInt32(this.k.size());
        for (int i = 0; i < this.k.size(); i++) {
            ((aie) this.k.get(i)).serializeToStream(abstractSerializedData);
        }
        abstractSerializedData.writeInt32(this.l);
        abstractSerializedData.writeInt32(this.m);
        abstractSerializedData.writeInt32(this.q);
        abstractSerializedData.writeInt32(this.r);
        abstractSerializedData.writeInt32(this.p);
        jb8 jb8Var = this.n;
        if (jb8Var == null) {
            str = this.o;
            if (str == null) {
                str = "";
            }
        } else {
            str = jb8Var.a;
        }
        abstractSerializedData.writeString(str);
        abstractSerializedData.writeFloat(this.v);
        abstractSerializedData.writeFloat(this.w);
        abstractSerializedData.writeFloat(this.x);
        abstractSerializedData.writeFloat(this.y);
        abstractSerializedData.writeFloat(this.z);
        if (z) {
            TLRPC.Document document = this.B;
            if (document == null) {
                abstractSerializedData.writeInt32(TLRPC.TL_null.constructor);
            } else {
                document.serializeToStream(abstractSerializedData);
            }
        }
        byte b = this.a;
        if (b == 3) {
            abstractSerializedData.writeFloat(this.Q);
            this.N.serializeToStream(abstractSerializedData);
            TLRPC.MessageMedia messageMedia = this.O;
            if (messageMedia.provider == null) {
                messageMedia.provider = "";
            }
            if (messageMedia.venue_id == null) {
                messageMedia.venue_id = "";
            }
            if (messageMedia.venue_type == null) {
                messageMedia.venue_type = "";
            }
            messageMedia.serializeToStream(abstractSerializedData);
            TLRPC.MessageMedia messageMedia2 = this.O;
            if (!(messageMedia2 instanceof TLRPC.TL_messageMediaVenue) || ((TLRPC.TL_messageMediaVenue) messageMedia2).emoji == null) {
                abstractSerializedData.writeInt32(TLRPC.TL_null.constructor);
                return;
            } else {
                abstractSerializedData.writeInt32(-559038737);
                abstractSerializedData.writeString(((TLRPC.TL_messageMediaVenue) this.O).emoji);
                return;
            }
        }
        if (b == 7) {
            abstractSerializedData.writeFloat(this.Q);
            this.N.serializeToStream(abstractSerializedData);
            this.a0.serializeToStream(abstractSerializedData);
            return;
        }
        if (b == 4) {
            this.N.serializeToStream(abstractSerializedData);
            return;
        }
        if (b == 5) {
            abstractSerializedData.writeInt64(this.R);
            abstractSerializedData.writeInt64(this.S);
            abstractSerializedData.writeInt64(this.T);
            abstractSerializedData.writeInt64(this.U);
            return;
        }
        if (b == 11) {
            abstractSerializedData.writeInt64(this.V);
            abstractSerializedData.writeInt64(this.W);
            int[] iArr = this.X;
            int length = (iArr == null || iArr.length > 4096) ? 0 : iArr.length;
            abstractSerializedData.writeInt32(length);
            for (int i2 = 0; i2 < length; i2++) {
                abstractSerializedData.writeInt32(this.X[i2]);
            }
            return;
        }
        if (b == 2) {
            abstractSerializedData.writeString(this.t);
            x07 x07Var = this.u;
            if (x07Var != null) {
                x07Var.serializeToStream(abstractSerializedData);
                return;
            } else {
                abstractSerializedData.writeInt32(TLRPC.TL_null.constructor);
                return;
            }
        }
        if (b == 8) {
            if (this.P == null) {
                abstractSerializedData.writeInt32(-559038737);
            } else {
                abstractSerializedData.writeInt32(132805945);
                this.P.serializeToStream(abstractSerializedData);
            }
        }
    }

    public bie() {
        this.j = "";
        this.k = new ArrayList();
        this.t = "";
        this.v = 1.0f;
    }
}

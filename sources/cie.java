// default package

import android.graphics.SurfaceTexture;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import org.telegram.messenger.video.MediaCodecPlayer;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class cie extends TLObject {
    public static final /* synthetic */ int C = 0;
    public MediaCodecPlayer B;
    public int a;
    public boolean b;
    public boolean c;
    public String d;
    public float e = 1.0f;
    public long f = 0;
    public boolean i = true;
    public float j;
    public float k;
    public int l;
    public int m;
    public long o;
    public hp2 r;
    public FloatBuffer s;
    public FloatBuffer t;
    public fo u;
    public float v;
    public SurfaceTexture z;

    public static ArrayList a(vqb vqbVar) {
        if (vqbVar == null || vqbVar.T == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < vqbVar.T.size(); i++) {
            vqb vqbVar2 = (vqb) vqbVar.T.get(i);
            cie cieVar = new cie();
            cieVar.e = 1.0f;
            cieVar.f = 0L;
            cieVar.i = true;
            cieVar.b = vqbVar2.K;
            cieVar.c = vqbVar2.Y;
            cieVar.d = vqbVar2.L.getAbsolutePath();
            cieVar.e = vqbVar2.P;
            cieVar.i = vqbVar2.U;
            cieVar.f = vqbVar2.X;
            cieVar.j = vqbVar2.V;
            cieVar.k = vqbVar2.W;
            cieVar.l = vqbVar2.k0;
            cieVar.m = vqbVar2.l0;
            cieVar.o = vqbVar2.h0;
            cieVar.r = (hp2) vqbVar.S.e.get(i);
            arrayList.add(cieVar);
        }
        return arrayList;
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.a = readInt32;
        this.b = (readInt32 & 1) != 0;
        this.i = (readInt32 & 2) != 0;
        this.c = (readInt32 & 4) != 0;
        this.d = inputSerializedData.readString(z);
        this.e = inputSerializedData.readFloat(z);
        this.f = inputSerializedData.readInt64(z);
        this.j = inputSerializedData.readFloat(z);
        this.k = inputSerializedData.readFloat(z);
        this.l = inputSerializedData.readInt32(z);
        this.m = inputSerializedData.readInt32(z);
        this.o = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z = this.b;
        int i = this.a;
        int i2 = z ? i | 1 : i & (-2);
        this.a = i2;
        int i3 = this.i ? i2 | 2 : i2 & (-3);
        this.a = i3;
        int i4 = this.c ? i3 | 4 : i3 & (-5);
        this.a = i4;
        outputSerializedData.writeInt32(i4);
        outputSerializedData.writeString(this.d);
        outputSerializedData.writeFloat(this.e);
        outputSerializedData.writeInt64(this.f);
        outputSerializedData.writeFloat(this.j);
        outputSerializedData.writeFloat(this.k);
        outputSerializedData.writeInt32(this.l);
        outputSerializedData.writeInt32(this.m);
        outputSerializedData.writeInt64(this.o);
    }
}

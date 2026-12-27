// default package

import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rbe extends TLObject {
    public final boolean a;
    public final long b;
    public final long c;
    public final int d;
    public final String e;
    public final String f;
    public final /* synthetic */ sbe i;

    public rbe(sbe sbeVar, NativeByteBuffer nativeByteBuffer) {
        this.i = sbeVar;
        int readInt32 = nativeByteBuffer.readInt32(true);
        if (readInt32 == 2058772876) {
            this.b = nativeByteBuffer.readInt64(true);
            this.d = nativeByteBuffer.readInt32(true);
            this.e = nativeByteBuffer.readString(true);
            this.f = nativeByteBuffer.readString(true);
            return;
        }
        if (readInt32 != 2058772877) {
            TLParseException.doThrowOrLog(nativeByteBuffer, "UnconfirmedAuth", readInt32, true);
            return;
        }
        this.a = true;
        long readInt64 = nativeByteBuffer.readInt64(true);
        this.c = readInt64;
        this.b = readInt64;
        this.d = nativeByteBuffer.readInt32(true);
        this.e = nativeByteBuffer.readString(true);
        this.f = nativeByteBuffer.readString(true);
    }

    public final long a() {
        return (wp7.w1(this.i.a).r4.y3.g(TimeUnit.SECONDS) + ConnectionsManager.getInstance(r0.a).getCurrentTime()) - this.d;
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z = this.a;
        String str = this.f;
        String str2 = this.e;
        int i = this.d;
        if (z) {
            outputSerializedData.writeInt32(2058772877);
            outputSerializedData.writeInt64(this.c);
            outputSerializedData.writeInt32(i);
            outputSerializedData.writeString(str2);
            outputSerializedData.writeString(str);
            return;
        }
        outputSerializedData.writeInt32(2058772876);
        outputSerializedData.writeInt64(this.b);
        outputSerializedData.writeInt32(i);
        outputSerializedData.writeString(str2);
        outputSerializedData.writeString(str);
    }

    public rbe(sbe sbeVar, rbc rbcVar) {
        this.i = sbeVar;
        this.b = rbcVar.hash;
        this.d = rbcVar.date;
        this.e = rbcVar.device;
        this.f = rbcVar.location;
    }

    public rbe(sbe sbeVar, sbc sbcVar) {
        this.i = sbeVar;
        this.a = true;
        long j = sbcVar.bot_id;
        this.c = j;
        this.b = j;
        this.d = sbcVar.date;
        this.e = sbcVar.device;
        this.f = sbcVar.location;
    }
}

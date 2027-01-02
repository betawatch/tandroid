// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dcf extends TLObject {
    public h1d a;
    public ArrayList b = new ArrayList();
    public h1d c;

    public static dcf a(bfc bfcVar) {
        aoc aocVar = bfcVar.poll;
        dcf dcfVar = new dcf();
        dcfVar.a = aocVar.question;
        for (int i = 0; i < aocVar.answers.size(); i++) {
            boc bocVar = aocVar.answers.get(i);
            goc gocVar = new goc();
            gocVar.text = bocVar.text;
            gocVar.option = bocVar.option;
            dcfVar.b.add(gocVar);
        }
        ioc iocVar = bfcVar.results;
        if (iocVar != null && !TextUtils.isEmpty(iocVar.solution)) {
            h1d h1dVar = new h1d();
            dcfVar.c = h1dVar;
            ioc iocVar2 = bfcVar.results;
            h1dVar.text = iocVar2.solution;
            h1dVar.entities = iocVar2.solution_entities;
        }
        return dcfVar;
    }

    public static boolean b(n57 n57Var, dcf dcfVar) {
        bfc bfcVar;
        aoc aocVar;
        fec r1 = n57.r1(n57Var);
        if (!(r1 instanceof bfc) || (aocVar = (bfcVar = (bfc) r1).poll) == null) {
            return true;
        }
        if ((aocVar.question != null) != (dcfVar.a != null)) {
            return false;
        }
        ioc iocVar = bfcVar.results;
        return (iocVar != null && iocVar.solution != null) == (dcfVar.c != null) && aocVar.answers.size() == dcfVar.b.size();
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        if ((readInt32 & 1) != 0) {
            this.a = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if ((readInt32 & 2) != 0) {
            this.b = Vector.deserialize(inputSerializedData, new o7f((byte) 9), z);
        }
        if ((readInt32 & 4) != 0) {
            this.c = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(613759672);
        int i = this.a != null ? 1 : 0;
        ArrayList arrayList = this.b;
        if (arrayList != null && !arrayList.isEmpty()) {
            i |= 2;
        }
        if (this.c != null) {
            i |= 4;
        }
        outputSerializedData.writeInt32(i);
        if ((i & 1) != 0) {
            this.a.serializeToStream(outputSerializedData);
        }
        if ((i & 2) != 0) {
            Vector.serialize(outputSerializedData, this.b);
        }
        if ((i & 4) != 0) {
            this.c.serializeToStream(outputSerializedData);
        }
    }
}

// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ccf extends TLObject {
    public TLRPC.TL_textWithEntities a;
    public ArrayList b = new ArrayList();
    public TLRPC.TL_textWithEntities c;

    public static ccf a(hgc hgcVar) {
        soc socVar = hgcVar.poll;
        ccf ccfVar = new ccf();
        ccfVar.a = socVar.question;
        for (int i = 0; i < socVar.answers.size(); i++) {
            toc tocVar = socVar.answers.get(i);
            xoc xocVar = new xoc();
            xocVar.text = tocVar.text;
            xocVar.option = tocVar.option;
            ccfVar.b.add(xocVar);
        }
        apc apcVar = hgcVar.results;
        if (apcVar != null && !TextUtils.isEmpty(apcVar.solution)) {
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            ccfVar.c = tL_textWithEntities;
            apc apcVar2 = hgcVar.results;
            tL_textWithEntities.text = apcVar2.solution;
            tL_textWithEntities.entities = apcVar2.solution_entities;
        }
        return ccfVar;
    }

    public static boolean b(z77 z77Var, ccf ccfVar) {
        hgc hgcVar;
        soc socVar;
        mfc r1 = z77.r1(z77Var);
        if (!(r1 instanceof hgc) || (socVar = (hgcVar = (hgc) r1).poll) == null) {
            return true;
        }
        if ((socVar.question != null) != (ccfVar.a != null)) {
            return false;
        }
        apc apcVar = hgcVar.results;
        return (apcVar != null && apcVar.solution != null) == (ccfVar.c != null) && socVar.answers.size() == ccfVar.b.size();
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        if ((readInt32 & 1) != 0) {
            this.a = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if ((readInt32 & 2) != 0) {
            this.b = Vector.deserialize(inputSerializedData, new v8f((byte) 7), z);
        }
        if ((readInt32 & 4) != 0) {
            this.c = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jgd extends hgd {
    private int flags;
    public boolean sim_check_required;
    public skd terms_of_service;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "auth.authorizationSignUpRequired";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.sim_check_required = TLObject.hasFlag(readInt32, 2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.terms_of_service = skd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1148485274);
        int flag = TLObject.setFlag(this.flags, 2, this.sim_check_required);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.terms_of_service != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.terms_of_service.serializeToStream(outputSerializedData);
        }
    }
}

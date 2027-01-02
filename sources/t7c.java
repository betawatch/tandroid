// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t7c extends u7c {
    public final /* synthetic */ byte a;

    public /* synthetic */ t7c(byte b) {
        this.a = b;
    }

    @Override // u7c, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                qib qibVar = new qib();
                this.type = qibVar;
                int readInt32 = inputSerializedData.readInt32(z) & (-1025);
                this.flags = readInt32;
                qibVar.name_requested = TLObject.hasFlag(readInt32, 1);
                qibVar.username_requested = TLObject.hasFlag(this.flags, 2);
                qibVar.photo_requested = TLObject.hasFlag(this.flags, 4);
                this.text = inputSerializedData.readString(z);
                qibVar.button_id = inputSerializedData.readInt32(z);
                qibVar.peer_type = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                qibVar.max_quantity = inputSerializedData.readInt32(z);
                this.flags &= -8;
                break;
            case 1:
                qib qibVar2 = new qib();
                this.type = qibVar2;
                int readInt322 = inputSerializedData.readInt32(z);
                this.flags = readInt322;
                qibVar2.name_requested = TLObject.hasFlag(readInt322, 1);
                qibVar2.username_requested = TLObject.hasFlag(this.flags, 2);
                qibVar2.photo_requested = TLObject.hasFlag(this.flags, 4);
                if (TLObject.hasFlag(this.flags, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                qibVar2.button_id = inputSerializedData.readInt32(z);
                qibVar2.peer_type = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                qibVar2.max_quantity = inputSerializedData.readInt32(z);
                this.flags &= -8;
                break;
            case 2:
                this.type = new lib();
                int readInt323 = inputSerializedData.readInt32(z);
                this.flags = readInt323;
                if (TLObject.hasFlag(readInt323, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                break;
            case 3:
                mib mibVar = new mib();
                this.type = mibVar;
                int readInt324 = inputSerializedData.readInt32(z);
                this.flags = readInt324;
                if (TLObject.hasFlag(readInt324, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                mibVar.button_id = inputSerializedData.readInt32(z);
                mibVar.peer_type = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                mibVar.max_quantity = inputSerializedData.readInt32(z);
                break;
            case 4:
                this.type = new nib();
                int readInt325 = inputSerializedData.readInt32(z);
                this.flags = readInt325;
                if (TLObject.hasFlag(readInt325, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                break;
            case 5:
                oib oibVar = new oib();
                this.type = oibVar;
                int readInt326 = inputSerializedData.readInt32(z) & (-1025);
                this.flags = readInt326;
                if (TLObject.hasFlag(readInt326, 1)) {
                    oibVar.quiz = Boolean.valueOf(inputSerializedData.readBool(z));
                }
                this.text = inputSerializedData.readString(z);
                this.flags &= -2;
                break;
            case 6:
                oib oibVar2 = new oib();
                this.type = oibVar2;
                int readInt327 = inputSerializedData.readInt32(z);
                this.flags = readInt327;
                if (TLObject.hasFlag(readInt327, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 1)) {
                    oibVar2.quiz = Boolean.valueOf(inputSerializedData.readBool(z));
                }
                this.text = inputSerializedData.readString(z);
                this.flags &= -2;
                break;
            case 7:
                pib pibVar = new pib();
                this.type = pibVar;
                int readInt328 = inputSerializedData.readInt32(z);
                this.flags = readInt328;
                if (TLObject.hasFlag(readInt328, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                pibVar.url = inputSerializedData.readString(z);
                break;
            case 8:
                this.type = new kib();
                int readInt329 = inputSerializedData.readInt32(z);
                this.flags = readInt329;
                if (TLObject.hasFlag(readInt329, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                break;
            case 9:
                this.type = new lib();
                this.text = inputSerializedData.readString(z);
                break;
            case 10:
                mib mibVar2 = new mib();
                mibVar2.max_quantity = 0;
                this.type = mibVar2;
                this.text = inputSerializedData.readString(z);
                mibVar2.button_id = inputSerializedData.readInt32(z);
                mibVar2.peer_type = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                break;
            case 11:
                mib mibVar3 = new mib();
                this.type = mibVar3;
                this.text = inputSerializedData.readString(z);
                mibVar3.button_id = inputSerializedData.readInt32(z);
                mibVar3.peer_type = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                mibVar3.max_quantity = inputSerializedData.readInt32(z);
                break;
            case 12:
                this.type = new nib();
                this.text = inputSerializedData.readString(z);
                break;
            case 13:
                pib pibVar2 = new pib();
                this.type = pibVar2;
                this.text = inputSerializedData.readString(z);
                pibVar2.url = inputSerializedData.readString(z);
                break;
            default:
                this.type = new kib();
                this.text = inputSerializedData.readString(z);
                break;
        }
    }
}

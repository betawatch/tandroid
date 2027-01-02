// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class dsb extends TLObject {
    public long access_hash;
    public int date;
    public int dc_id;
    public String file_name;
    public String file_name_fixed;
    public byte[] file_reference;
    public int flags;
    public long id;
    public byte[] iv;
    public byte[] key;
    public String localPath;
    public String localThumbPath;
    public String mime_type;
    public long size;
    public long user_id;
    public int version;
    public ArrayList<qnc> thumbs = new ArrayList<>();
    public ArrayList<hbd> video_thumbs = new ArrayList<>();
    public ArrayList<esb> attributes = new ArrayList<>();

    public static dsb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject wsbVar;
        rsb tsbVar;
        switch (i) {
            case -2027738169:
                wsbVar = new wsb();
                break;
            case rsb.constructor /* -1881881384 */:
                wsbVar = new rsb();
                break;
            case -1683841855:
                tsbVar = new tsb();
                tsbVar.keep_thumb_locations = true;
                wsbVar = tsbVar;
                break;
            case TLRPC.TL_document_layer21.constructor /* -1627626714 */:
                wsbVar = new TLRPC.TL_document_layer21();
                break;
            case -106717361:
                tsbVar = new vsb();
                tsbVar.file_reference = new byte[0];
                tsbVar.keep_thumb_locations = true;
                wsbVar = tsbVar;
                break;
            case 512177195:
                wsbVar = new usb();
                break;
            case 922273905:
                wsbVar = new ssb();
                break;
            case TLRPC.TL_documentEncrypted_old.constructor /* 1431655766 */:
                wsbVar = new TLRPC.TL_documentEncrypted_old();
                break;
            case TLRPC.TL_documentEncrypted.constructor /* 1431655768 */:
                wsbVar = new TLRPC.TL_documentEncrypted();
                break;
            case 1498631756:
                tsbVar = new xsb();
                tsbVar.keep_thumb_locations = true;
                wsbVar = tsbVar;
                break;
            default:
                wsbVar = null;
                break;
        }
        dsb dsbVar = (dsb) TLObject.TLdeserialize("Document", wsbVar, inputSerializedData, i, z);
        if (dsbVar != null) {
            dsbVar.file_name_fixed = sc4.D(dsbVar);
        }
        return dsbVar;
    }
}

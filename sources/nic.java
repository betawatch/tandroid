// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class nic extends TLObject {
    public int flags;
    public File local;
    public boolean part;
    public boolean rtl;
    public String url;
    public boolean v2;
    public int views;
    public boolean web;
    public ArrayList<oic> blocks = new ArrayList<>();
    public ArrayList<TLRPC.Photo> photos = new ArrayList<>();
    public ArrayList<dsb> documents = new ArrayList<>();

    public static nic a(InputSerializedData inputSerializedData, int i, boolean z) {
        nic ilcVar;
        nic nicVar;
        switch (i) {
            case -1913754556:
                ilcVar = new ilc();
                ilcVar.url = "";
                ilcVar.part = true;
                nicVar = ilcVar;
                break;
            case -1908433218:
                ilcVar = new jlc();
                ilcVar.url = "";
                ilcVar.part = true;
                nicVar = ilcVar;
                break;
            case -1738178803:
                nicVar = new flc();
                break;
            case -1366746132:
                nicVar = new klc();
                break;
            case -677274263:
                nicVar = new glc();
                nicVar.url = "";
                break;
            case -241590104:
                nicVar = new llc();
                nicVar.url = "";
                break;
            case 1433323434:
                nicVar = new hlc();
                nicVar.url = "";
                break;
            default:
                nicVar = null;
                break;
        }
        return (nic) TLObject.TLdeserialize("Page", nicVar, inputSerializedData, i, z);
    }
}

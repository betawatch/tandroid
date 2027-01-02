// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class i0d extends TLObject {
    public ArrayList<Integer> albums;
    public String attachPath;
    public String caption;
    public boolean close_friends;
    public boolean contacts;
    public int date;
    public String detectedLng;
    public long dialogId;
    public boolean edited;
    public int expire_date;
    public int fileReference;
    public String firstFramePath;
    public int flags;
    public ylc from_id;
    public h0d fwd_from;
    public int id;
    public boolean isPublic;
    public boolean justUploaded;
    public long lastUpdateTime;
    public fec media;
    public int messageId;
    public int messageType;
    public boolean min;
    public dsb music;
    public boolean noforwards;
    public boolean out;
    public h7b parsedPrivacy;
    public boolean pinned;
    public boolean selected_contacts;
    public zpc sent_reaction;
    public boolean translated;
    public String translatedLng;
    public h1d translatedText;
    public c1d views;
    public ArrayList<wcc> entities = new ArrayList<>();
    public ArrayList<m8c> media_areas = new ArrayList<>();
    public ArrayList<hpc> privacy = new ArrayList<>();

    public static i0d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject p0dVar;
        switch (i) {
            case -1352440415:
                p0dVar = new p0d();
                break;
            case -487799091:
                p0dVar = new k0d();
                break;
            case -302947087:
                p0dVar = new r0d();
                break;
            case -5388013:
                p0dVar = new m0d();
                break;
            case 379894076:
                p0dVar = new s0d();
                break;
            case 1153718222:
                p0dVar = new o0d();
                break;
            case 1374088783:
                p0dVar = new l0d();
                break;
            case 1445635639:
                p0dVar = new n0d();
                break;
            case 2041735716:
                p0dVar = new q0d();
                break;
            default:
                p0dVar = null;
                break;
        }
        return (i0d) TLObject.TLdeserialize("StoryItem", p0dVar, inputSerializedData, i, z);
    }
}

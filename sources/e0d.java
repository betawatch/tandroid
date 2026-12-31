// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class e0d extends TLObject {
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
    public bnc from_id;
    public d0d fwd_from;
    public int id;
    public boolean isPublic;
    public boolean justUploaded;
    public long lastUpdateTime;
    public mfc media;
    public int messageId;
    public int messageType;
    public boolean min;
    public TLRPC.Document music;
    public boolean noforwards;
    public boolean out;
    public rcb parsedPrivacy;
    public boolean pinned;
    public boolean selected_contacts;
    public int sent_paid_reaction_count;
    public pmc sent_paid_reaction_privacy;
    public qqc sent_reaction;
    public boolean translated;
    public String translatedLng;
    public TLRPC.TL_textWithEntities translatedText;
    public x0d views;
    public ArrayList<fec> entities = new ArrayList<>();
    public ArrayList<r9c> media_areas = new ArrayList<>();
    public ArrayList<ypc> privacy = new ArrayList<>();

    public static e0d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject k0dVar;
        switch (i) {
            case -1352440415:
                k0dVar = new k0d();
                break;
            case -487799091:
                k0dVar = new f0d();
                break;
            case -302947087:
                k0dVar = new m0d();
                break;
            case -5388013:
                k0dVar = new h0d();
                break;
            case 379894076:
                k0dVar = new n0d();
                break;
            case 1153718222:
                k0dVar = new j0d();
                break;
            case 1374088783:
                k0dVar = new g0d();
                break;
            case 1445635639:
                k0dVar = new i0d();
                break;
            case 2041735716:
                k0dVar = new l0d();
                break;
            default:
                k0dVar = null;
                break;
        }
        return (e0d) TLObject.TLdeserialize("StoryItem", k0dVar, inputSerializedData, i, z);
    }
}

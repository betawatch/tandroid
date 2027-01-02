// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class cvb extends TLObject {
    public long admin_id;
    public int date;
    public int expire_date;
    public boolean expired;
    public ArrayList<w8d> importers;
    public String link;
    public boolean permanent;
    public boolean request_needed;
    public int requested;
    public boolean revoked;
    public int start_date;
    public int subscription_expired;
    public jyc subscription_pricing;
    public String title;
    public int usage;
    public int usage_limit;

    public static cvb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject evbVar;
        switch (i) {
            case -1574126186:
                evbVar = new evb();
                break;
            case -1316944408:
                evbVar = new fvb((byte) 2);
                break;
            case -317687113:
                evbVar = new gvb();
                break;
            case -64092740:
                evbVar = new fvb();
                break;
            case 179611673:
                evbVar = new fvb((byte) 3);
                break;
            case 1776236393:
                evbVar = new dvb();
                break;
            case 1847917725:
                evbVar = new fvb((byte) 1);
                break;
            default:
                evbVar = null;
                break;
        }
        return (cvb) TLObject.TLdeserialize("ExportedChatInvite", evbVar, inputSerializedData, i, z);
    }
}

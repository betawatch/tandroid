// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class dbd extends TLObject {
    public ArrayList<Integer> background_colors = new ArrayList<>();
    public int flags;
    public int h;
    public TLRPC.FileLocation location;
    public int size;
    public String type;
    public double video_start_ts;
    public int w;

    public static dbd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject ebdVar;
        switch (i) {
            case ebd.constructor /* -567037804 */:
                ebdVar = new ebd();
                break;
            case TLRPC.TL_videoSize_layer127.constructor /* -399391402 */:
                ebdVar = new TLRPC.TL_videoSize_layer127();
                break;
            case -128171716:
                ebdVar = new fbd();
                break;
            case 228623102:
                ebdVar = new gbd();
                break;
            case TLRPC.TL_videoSize_layer115.constructor /* 1130084743 */:
                ebdVar = new TLRPC.TL_videoSize_layer115();
                break;
            default:
                ebdVar = null;
                break;
        }
        dbd dbdVar = (dbd) TLObject.TLdeserialize("VideoSize", ebdVar, inputSerializedData, i, z);
        if (dbdVar != null && dbdVar.location == null) {
            dbdVar.location = new TLRPC.TL_fileLocationUnavailable();
        }
        return dbdVar;
    }
}

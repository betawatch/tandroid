// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class hbd extends TLObject {
    public ArrayList<Integer> background_colors = new ArrayList<>();
    public int flags;
    public int h;
    public TLRPC.FileLocation location;
    public int size;
    public String type;
    public double video_start_ts;
    public int w;

    public static hbd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject ibdVar;
        switch (i) {
            case ibd.constructor /* -567037804 */:
                ibdVar = new ibd();
                break;
            case TLRPC.TL_videoSize_layer127.constructor /* -399391402 */:
                ibdVar = new TLRPC.TL_videoSize_layer127();
                break;
            case -128171716:
                ibdVar = new jbd();
                break;
            case 228623102:
                ibdVar = new kbd();
                break;
            case TLRPC.TL_videoSize_layer115.constructor /* 1130084743 */:
                ibdVar = new TLRPC.TL_videoSize_layer115();
                break;
            default:
                ibdVar = null;
                break;
        }
        hbd hbdVar = (hbd) TLObject.TLdeserialize("VideoSize", ibdVar, inputSerializedData, i, z);
        if (hbdVar != null && hbdVar.location == null) {
            hbdVar.location = new TLRPC.TL_fileLocationUnavailable();
        }
        return hbdVar;
    }
}

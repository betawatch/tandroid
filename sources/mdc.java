// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class mdc extends TLObject {
    public ndc coordinates;
    public boolean dark;
    public boolean flipped;
    public TLRPC.Reaction reaction;

    public static mdc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_mediaAreaWeather2;
        switch (i) {
            case TL_stories.TL_mediaAreaWeather2.constructor /* -2057362882 */:
                tL_mediaAreaWeather2 = new TL_stories.TL_mediaAreaWeather2();
                break;
            case -1300094593:
                tL_mediaAreaWeather2 = new rdc();
                break;
            case -1098720356:
                tL_mediaAreaWeather2 = new ydc();
                break;
            case -891992787:
                tL_mediaAreaWeather2 = new tdc();
                break;
            case -544523486:
                tL_mediaAreaWeather2 = new udc();
                break;
            case 340088945:
                tL_mediaAreaWeather2 = new wdc();
                break;
            case 577893055:
                tL_mediaAreaWeather2 = new qdc();
                break;
            case 926421125:
                tL_mediaAreaWeather2 = new xdc();
                break;
            case TL_stories.TL_mediaAreaWeatherOld.constructor /* 1132918857 */:
                tL_mediaAreaWeather2 = new TL_stories.TL_mediaAreaWeatherOld();
                break;
            case 1235637404:
                tL_mediaAreaWeather2 = new zdc();
                break;
            case 1468491885:
                tL_mediaAreaWeather2 = new vdc();
                break;
            case 1996756655:
                tL_mediaAreaWeather2 = new sdc();
                break;
            default:
                tL_mediaAreaWeather2 = null;
                break;
        }
        return (mdc) TLObject.TLdeserialize("MediaArea", tL_mediaAreaWeather2, inputSerializedData, i, z);
    }
}

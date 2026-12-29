// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class u0c extends TLObject {
    public String alt;
    public double duration;
    public String file_name;
    public int flags;
    public int h;
    public boolean mask;
    public ldc mask_coords;
    public boolean nosound;
    public String performer;
    public int preload_prefix_size;
    public boolean round_message;
    public oac stickerset;
    public boolean supports_streaming;
    public String title;
    public String video_codec;
    public double video_start_ts;
    public boolean voice;
    public int w;
    public byte[] waveform;

    public static u0c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject y0cVar;
        switch (i) {
            case -1744710921:
                y0cVar = new y0c();
                break;
            case TLRPC.TL_documentAttributeAudio.constructor /* -1739392570 */:
                y0cVar = new TLRPC.TL_documentAttributeAudio();
                break;
            case TLRPC.TL_documentAttributeSticker_old2.constructor /* -1723033470 */:
                y0cVar = new TLRPC.TL_documentAttributeSticker_old2();
                break;
            case -745541182:
                y0cVar = new c1c((byte) 0);
                break;
            case TLRPC.TL_documentAttributeAudio_layer45.constructor /* -556656416 */:
                y0cVar = new TLRPC.TL_documentAttributeAudio_layer45();
                break;
            case TLRPC.TL_documentAttributeSticker_old.constructor /* -83208409 */:
                y0cVar = new TLRPC.TL_documentAttributeSticker_old();
                break;
            case -48981863:
                y0cVar = new w0c();
                break;
            case TLRPC.TL_documentAttributeAudio_old.constructor /* 85215461 */:
                y0cVar = new TLRPC.TL_documentAttributeAudio_old();
                break;
            case TLRPC.TL_documentAttributeVideo_layer159.constructor /* 250621158 */:
                y0cVar = new TLRPC.TL_documentAttributeVideo_layer159();
                break;
            case 297109817:
                y0cVar = new v0c();
                break;
            case 358154344:
                y0cVar = new x0c();
                break;
            case 389652397:
                y0cVar = new c1c((byte) 1);
                break;
            case b1c.constructor /* 884090137 */:
                y0cVar = new b1c();
                break;
            case TLRPC.TL_documentAttributeSticker_layer55.constructor /* 978674434 */:
                y0cVar = new TLRPC.TL_documentAttributeSticker_layer55();
                break;
            case 1137015880:
                y0cVar = new c1c((byte) 2);
                break;
            case TLRPC.TL_documentAttributeVideo_layer65.constructor /* 1494273227 */:
                y0cVar = new TLRPC.TL_documentAttributeVideo_layer65();
                break;
            case a1c.constructor /* 1662637586 */:
                y0cVar = new a1c();
                break;
            case 1815593308:
                y0cVar = new z0c();
                break;
            default:
                y0cVar = null;
                break;
        }
        return (u0c) TLObject.TLdeserialize("DocumentAttribute", y0cVar, inputSerializedData, i, z);
    }
}

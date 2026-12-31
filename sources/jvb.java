// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class jvb extends TLObject {
    public String alt;
    public double duration;
    public String file_name;
    public int flags;
    public int h;
    public boolean mask;
    public q9c mask_coords;
    public boolean nosound;
    public String performer;
    public int preload_prefix_size;
    public boolean round_message;
    public q6c stickerset;
    public boolean supports_streaming;
    public String title;
    public String video_codec;
    public double video_start_ts;
    public boolean voice;
    public int w;
    public byte[] waveform;

    public static jvb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject nvbVar;
        switch (i) {
            case -1744710921:
                nvbVar = new nvb();
                break;
            case TLRPC.TL_documentAttributeAudio.constructor /* -1739392570 */:
                nvbVar = new TLRPC.TL_documentAttributeAudio();
                break;
            case TLRPC.TL_documentAttributeSticker_old2.constructor /* -1723033470 */:
                nvbVar = new TLRPC.TL_documentAttributeSticker_old2();
                break;
            case -745541182:
                nvbVar = new rvb((byte) 0);
                break;
            case TLRPC.TL_documentAttributeAudio_layer45.constructor /* -556656416 */:
                nvbVar = new TLRPC.TL_documentAttributeAudio_layer45();
                break;
            case TLRPC.TL_documentAttributeSticker_old.constructor /* -83208409 */:
                nvbVar = new TLRPC.TL_documentAttributeSticker_old();
                break;
            case -48981863:
                nvbVar = new lvb();
                break;
            case TLRPC.TL_documentAttributeAudio_old.constructor /* 85215461 */:
                nvbVar = new TLRPC.TL_documentAttributeAudio_old();
                break;
            case TLRPC.TL_documentAttributeVideo_layer159.constructor /* 250621158 */:
                nvbVar = new TLRPC.TL_documentAttributeVideo_layer159();
                break;
            case 297109817:
                nvbVar = new kvb();
                break;
            case 358154344:
                nvbVar = new mvb();
                break;
            case 389652397:
                nvbVar = new rvb((byte) 1);
                break;
            case qvb.constructor /* 884090137 */:
                nvbVar = new qvb();
                break;
            case TLRPC.TL_documentAttributeSticker_layer55.constructor /* 978674434 */:
                nvbVar = new TLRPC.TL_documentAttributeSticker_layer55();
                break;
            case 1137015880:
                nvbVar = new rvb((byte) 2);
                break;
            case TLRPC.TL_documentAttributeVideo_layer65.constructor /* 1494273227 */:
                nvbVar = new TLRPC.TL_documentAttributeVideo_layer65();
                break;
            case pvb.constructor /* 1662637586 */:
                nvbVar = new pvb();
                break;
            case 1815593308:
                nvbVar = new ovb();
                break;
            default:
                nvbVar = null;
                break;
        }
        return (jvb) TLObject.TLdeserialize("DocumentAttribute", nvbVar, inputSerializedData, i, z);
    }
}

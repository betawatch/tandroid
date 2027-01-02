// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class esb extends TLObject {
    public String alt;
    public double duration;
    public int flags;
    public int h;
    public String performer;
    public boolean round_message;
    public a5c stickerset;
    public String title;
    public boolean voice;
    public int w;
    public byte[] waveform;

    public static esb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject ksbVar;
        switch (i) {
            case -1744710921:
                ksbVar = new ksb();
                break;
            case -1739392570:
                ksbVar = new gsb();
                break;
            case -1723033470:
                ksbVar = new nsb((byte) 1);
                break;
            case -745541182:
                ksbVar = new qsb((byte) 1);
                break;
            case -556656416:
                ksbVar = new hsb((byte) 1);
                break;
            case -83208409:
                ksbVar = new nsb((byte) 0);
                break;
            case -48981863:
                ksbVar = new isb();
                break;
            case 85215461:
                ksbVar = new hsb((byte) 0);
                break;
            case 250621158:
                ksbVar = new qsb((byte) 0);
                break;
            case 297109817:
                ksbVar = new fsb();
                break;
            case 358154344:
                ksbVar = new jsb();
                break;
            case 389652397:
                ksbVar = new qsb((byte) 2);
                break;
            case 884090137:
                ksbVar = new psb();
                break;
            case 978674434:
                ksbVar = new osb();
                break;
            case 1137015880:
                ksbVar = new qsb((byte) 3);
                break;
            case 1494273227:
                ksbVar = new qsb((byte) 4);
                break;
            case 1662637586:
                ksbVar = new msb();
                break;
            case 1815593308:
                ksbVar = new lsb();
                break;
            default:
                ksbVar = null;
                break;
        }
        return (esb) TLObject.TLdeserialize("DocumentAttribute", ksbVar, inputSerializedData, i, z);
    }
}

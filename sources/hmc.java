// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hmc extends TLObject {
    public xhc android_sound;
    public int flags;
    public xhc ios_sound;
    public int mute_until;
    public xhc other_sound;
    public boolean show_previews;
    public boolean silent;
    public xhc stories_android_sound;
    public boolean stories_hide_sender;
    public xhc stories_ios_sound;
    public boolean stories_muted;
    public xhc stories_other_sound;

    public static hmc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject jmcVar;
        switch (i) {
            case -1923214866:
                jmcVar = new jmc((byte) 2);
                break;
            case imc.constructor /* -1721619444 */:
                jmcVar = new imc();
                break;
            case TLRPC.TL_peerNotifySettings_layer77.constructor /* -1697798976 */:
                jmcVar = new TLRPC.TL_peerNotifySettings_layer77();
                break;
            case -1472527322:
                jmcVar = new jmc((byte) 1);
                break;
            case -1353671392:
                jmcVar = new jmc((byte) 0);
                break;
            case TLRPC.TL_peerNotifySettingsEmpty_layer77.constructor /* 1889961234 */:
                jmcVar = new TLRPC.TL_peerNotifySettingsEmpty_layer77();
                break;
            default:
                jmcVar = null;
                break;
        }
        return (hmc) TLObject.TLdeserialize("PeerNotifySettings", jmcVar, inputSerializedData, i, z);
    }
}

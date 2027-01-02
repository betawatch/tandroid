// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class eub extends TLObject {
    public byte[] a_or_b;
    public long access_hash;
    public long admin_id;
    public byte[] auth_key;
    public long exchange_id;
    public byte[] future_auth_key;
    public long future_key_fingerprint;
    public byte[] g_a;
    public byte[] g_a_or_b;
    public int id;
    public int in_seq_no;
    public int key_create_date;
    public long key_fingerprint;
    public byte[] key_hash;
    public short key_use_count_in;
    public short key_use_count_out;
    public int layer;
    public int mtproto_seq;
    public long participant_id;
    public int seq_in;
    public int seq_out;
    public int ttl;
    public long user_id;

    public static eub a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject iubVar;
        switch (i) {
            case -1417756512:
                iubVar = new iub();
                break;
            case -931638658:
                iubVar = new lub((byte) 0);
                break;
            case -94974410:
                iubVar = new pub();
                break;
            case -39213129:
                iubVar = new kub();
                break;
            case 332848423:
                iubVar = new hub();
                break;
            case 505183301:
                iubVar = new gub();
                break;
            case 1006044124:
                iubVar = new nub();
                break;
            case 1223809356:
                iubVar = new jub();
                break;
            case 1643173063:
                iubVar = new fub();
                break;
            case 1651608194:
                iubVar = new lub((byte) 1);
                break;
            case 1711395151:
                iubVar = new oub();
                break;
            case 1722964307:
                iubVar = new mub();
                break;
            default:
                iubVar = null;
                break;
        }
        return (eub) TLObject.TLdeserialize("EncryptedChat", iubVar, inputSerializedData, i, z);
    }
}

// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j0d implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ j0d(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        z1d z1dVar = null;
        rib ribVar = null;
        zfd zfdVar = null;
        yfd yfdVar = null;
        wfd wfdVar = null;
        rcd rcdVar = null;
        qlc qlcVar = null;
        npb npbVar = null;
        qfb qfbVar = null;
        TLObject tLObject = null;
        abd abdVar = null;
        TLObject fmcVar = null;
        wvb wvbVar = null;
        switch (this.a) {
            case 0:
                return hpc.a(inputSerializedData, i, z);
            case 1:
                if (-305282981 != i) {
                    int i2 = z1d.a;
                } else {
                    z1dVar = new z1d();
                }
                return (z1d) TLObject.TLdeserialize("topPeer", z1dVar, inputSerializedData, i, z);
            case 2:
                if (-373643672 != i) {
                    int i3 = wvb.a;
                } else {
                    wvbVar = new wvb();
                }
                return (wvb) TLObject.TLdeserialize("folderPeer", wvbVar, inputSerializedData, i, z);
            case 3:
                return pwb.a(inputSerializedData, i, z);
            case 4:
                int i4 = emc.a;
                if (i == -901375139) {
                    fmcVar = new fmc();
                } else if (i == -118740917) {
                    fmcVar = new gmc();
                }
                return (emc) TLObject.TLdeserialize("PeerLocated", fmcVar, inputSerializedData, i, z);
            case 5:
                return urb.a(inputSerializedData, i, z);
            case 6:
                return ypc.a(inputSerializedData, i, z);
            case 7:
                return e2d.a(inputSerializedData, i, z);
            case 8:
                return jlb.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.TL_premiumGiftOption.TLdeserialize(inputSerializedData, i, z);
            case 10:
                if (-1083010565 != i) {
                    int i5 = abd.a;
                } else {
                    abdVar = new abd();
                }
                return (abd) TLObject.TLdeserialize("videoMessageTrackEvent", abdVar, inputSerializedData, i, z);
            case 11:
                return ycd.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return ytc.a(inputSerializedData, i, z);
            case 13:
                int i6 = ztc.a;
                switch (i) {
                    case -2037765467:
                        tLObject = new fuc();
                        break;
                    case -2036501105:
                        tLObject = new auc();
                        break;
                    case -1592506512:
                        tLObject = new huc();
                        break;
                    case -449327402:
                        tLObject = new guc();
                        break;
                    case -391902247:
                        tLObject = new buc();
                        break;
                    case 12467706:
                        tLObject = new euc();
                        break;
                    case 878931416:
                        iuc iucVar = new iuc();
                        iucVar.file_hash = new ArrayList<>();
                        tLObject = iucVar;
                        break;
                    case 1717706985:
                        duc ducVar = new duc();
                        ducVar.file_hash = new ArrayList<>();
                        tLObject = ducVar;
                        break;
                    case 2054162547:
                        tLObject = new cuc();
                        break;
                }
                return (ztc) TLObject.TLdeserialize("SecureValueError", tLObject, inputSerializedData, i, z);
            case 14:
                if (-1392388579 != i) {
                    int i7 = qfb.a;
                } else {
                    qfbVar = new qfb();
                }
                return (qfb) TLObject.TLdeserialize("authorization", qfbVar, inputSerializedData, i, z);
            case 15:
                return cib.a(inputSerializedData, i, z);
            case 16:
                return job.a(inputSerializedData, i, z);
            case 17:
                if (54448129 != i) {
                    int i8 = npb.a;
                } else {
                    npbVar = new npb();
                }
                return (npb) TLObject.TLdeserialize("connectedBot", npbVar, inputSerializedData, i, z);
            case 18:
                return xtb.a(inputSerializedData, i, z);
            case 19:
                if (-1738457409 != i) {
                    int i9 = qlc.a;
                } else {
                    qlcVar = new qlc();
                }
                return (qlc) TLObject.TLdeserialize("passkey", qlcVar, inputSerializedData, i, z);
            case 20:
                return i1d.a(inputSerializedData, i, z);
            case 21:
                return mbd.TLdeserialize(inputSerializedData, i, z);
            case 22:
                if (-1493633966 != i) {
                    int i10 = rcd.a;
                } else {
                    rcdVar = new rcd();
                }
                return (rcd) TLObject.TLdeserialize("webAuthorization", rcdVar, inputSerializedData, i, z);
            case 23:
                return wcd.a(inputSerializedData, i, z);
            case 24:
                if (-707511254 != i) {
                    int i11 = wfd.a;
                } else {
                    wfdVar = new wfd();
                }
                return (wfd) TLObject.TLdeserialize("agentModel", wfdVar, inputSerializedData, i, z);
            case 25:
                if (1194491015 != i) {
                    int i12 = yfd.a;
                } else {
                    yfdVar = new yfd();
                }
                return (yfd) TLObject.TLdeserialize("agentProvider", yfdVar, inputSerializedData, i, z);
            case 26:
                if (2018344464 != i) {
                    int i13 = zfd.a;
                } else {
                    zfdVar = new zfd();
                }
                return (zfd) TLObject.TLdeserialize("agent.providerKey", zfdVar, inputSerializedData, i, z);
            case 27:
                return afb.a(inputSerializedData, i, z);
            case 28:
                return nhb.a(inputSerializedData, i, z);
            default:
                if (531458253 != i) {
                    int i14 = rib.a;
                } else {
                    ribVar = new rib();
                }
                return (rib) TLObject.TLdeserialize("channelAdminLogEvent", ribVar, inputSerializedData, i, z);
        }
    }
}

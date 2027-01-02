// default package

import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fce implements Vector.TLDeserializer, zo5, NativeLifecycleLock.NativeDisposer, te {
    public final /* synthetic */ byte a;

    public /* synthetic */ fce(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void a() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void b(String str) {
        throw new IllegalStateException(str);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        zod zodVar = null;
        ofb ofbVar = null;
        zud zudVar = null;
        TLObject lrcVar = null;
        myc mycVar = null;
        eyc eycVar = null;
        dyc dycVar = null;
        zoc zocVar = null;
        kic kicVar = null;
        lbd lbdVar = null;
        c2d c2dVar = null;
        mrb mrbVar = null;
        switch (this.a) {
            case 0:
                if (-398136321 != i) {
                    int i2 = zod.a;
                } else {
                    zodVar = new zod();
                }
                return (zod) TLObject.TLdeserialize("messages.searchCounter", zodVar, inputSerializedData, i, z);
            case 1:
                if (2004110666 != i) {
                    int i3 = mrb.a;
                } else {
                    mrbVar = new mrb();
                }
                return (mrb) TLObject.TLdeserialize("dialogFilterSuggested", mrbVar, inputSerializedData, i, z);
            case 2:
                if (12676885 != i) {
                    int i4 = c2d.a;
                } else {
                    c2dVar = new c2d();
                }
                return (c2d) TLObject.TLdeserialize("transcriptionModel", c2dVar, inputSerializedData, i, z);
            case 3:
                if (389459662 != i) {
                    int i5 = lbd.a;
                } else {
                    lbdVar = new lbd();
                }
                return (lbd) TLObject.TLdeserialize("voipModel", lbdVar, inputSerializedData, i, z);
            case 4:
                if (230847874 != i) {
                    int i6 = kic.a;
                } else {
                    kicVar = new kic();
                    kicVar.crypto_currencies = new ArrayList<>();
                }
                return (kic) TLObject.TLdeserialize("onrampProviderInfo", kicVar, inputSerializedData, i, z);
            case 5:
                if (629052971 != i) {
                    int i7 = zoc.a;
                } else {
                    zocVar = new zoc();
                }
                return (zoc) TLObject.TLdeserialize("premiumGiftCodeOption", zocVar, inputSerializedData, i, z);
            case 6:
                if (1577421297 != i) {
                    int i8 = dyc.a;
                } else {
                    dycVar = new dyc();
                }
                return (dyc) TLObject.TLdeserialize("starsGiftOption", dycVar, inputSerializedData, i, z);
            case 7:
                if (-1798404822 != i) {
                    int i9 = eyc.a;
                } else {
                    eycVar = new eyc();
                    eycVar.winners = new ArrayList<>();
                }
                return (eyc) TLObject.TLdeserialize("starsGiveawayOption", eycVar, inputSerializedData, i, z);
            case 8:
                if (198776256 != i) {
                    int i10 = myc.a;
                } else {
                    mycVar = new myc();
                }
                return (myc) TLObject.TLdeserialize("starsTopupOption", mycVar, inputSerializedData, i, z);
            case 9:
                return pqc.a(inputSerializedData, i, z);
            case 10:
                int i11 = jrc.a;
                if (i == -1258914157) {
                    lrcVar = new lrc();
                } else if (i == -444472087) {
                    lrcVar = new mrc();
                } else if (i == 84580409) {
                    lrcVar = new krc();
                }
                return (jrc) TLObject.TLdeserialize("RequirementToContact", lrcVar, inputSerializedData, i, z);
            case 11:
                if (-103410961 != i) {
                    int i12 = zud.a;
                } else {
                    zudVar = new zud();
                }
                return (zud) TLObject.TLdeserialize("wallet.holderDc", zudVar, inputSerializedData, i, z);
            case 12:
                switch (i) {
                    case -1020528102:
                        ofbVar = ofb.a;
                        break;
                    case -247016673:
                        ofbVar = ofb.d;
                        break;
                    case 84480319:
                        ofbVar = ofb.c;
                        break;
                    case 2080104188:
                        ofbVar = ofb.b;
                        break;
                    case 2104224014:
                        ofbVar = ofb.e;
                        break;
                }
                if (ofbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "AttachMenuPeerType", i, z);
                }
                return ofbVar;
            case 13:
                return gfb.a(inputSerializedData, i, z);
            case 14:
                return igb.a(inputSerializedData, i, z);
            case 15:
                return nrc.a(inputSerializedData, i, z);
            case 16:
                return wad.a(inputSerializedData, i, z);
            case 17:
                return qnb.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return esb.a(inputSerializedData, i, z);
            case 19:
                return dsb.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return w8d.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return aqc.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return qnc.a(inputSerializedData, i, z);
            default:
                return w7c.a(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        TimestampAligner.lambda$dispose$1(j);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        bfVar.dismiss();
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if ((imageReceiver.n0 instanceof o74) || (imageReceiver.W instanceof o74) || (imageReceiver.e0 instanceof o74) || (imageReceiver.q0 instanceof o74)) {
            imageReceiver.r1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }
}

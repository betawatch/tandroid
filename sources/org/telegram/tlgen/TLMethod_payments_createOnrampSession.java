package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_toncenter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public class TLMethod_payments_createOnrampSession extends TLMethod<TL_toncenter.onrampSession> {
    public String address;
    public String base_amount;
    public String base_currency;
    public String crypto_amount;
    public String crypto_currency;
    public String fail_return_url;
    private int flags;
    public String memo;
    public String payment_method;
    public String provider;
    public String success_return_url;
    public String theme;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1575387914);
        int flag = TLObject.setFlag(this.flags, 1, this.payment_method != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.base_currency != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.base_amount != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.memo != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.theme != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.success_return_url != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 64, this.fail_return_url != null);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 128, this.crypto_amount != null);
        this.flags = flag8;
        outputSerializedData.writeInt32(flag8);
        outputSerializedData.writeString(this.provider);
        outputSerializedData.writeString(this.crypto_currency);
        outputSerializedData.writeString(this.address);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.payment_method);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.base_currency);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.base_amount);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.memo);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.theme);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeString(this.success_return_url);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeString(this.fail_return_url);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeString(this.crypto_amount);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_toncenter.onrampSession deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_toncenter.onrampSession.TLdeserialize(inputSerializedData, i, z);
    }
}

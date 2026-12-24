package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class TLMethod_account_setReactionsNotifySettings extends TLMethod<TL_account.TL_reactionsNotifySettings> {
    public TL_account.TL_reactionsNotifySettings settings;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(829220168);
        this.settings.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_account.TL_reactionsNotifySettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.TL_reactionsNotifySettings.TLdeserialize(inputSerializedData, i, z);
    }
}

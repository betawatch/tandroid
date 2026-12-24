package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_account_updateWebBrowserSettings extends TLMethod<TL_account.WebBrowserSettings> {
    public boolean display_close_button;
    private int flags;
    public boolean open_external_browser;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1696627970);
        int flag = TLObject.setFlag(this.flags, 1, this.open_external_browser);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.display_close_button);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_account.WebBrowserSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
    }
}

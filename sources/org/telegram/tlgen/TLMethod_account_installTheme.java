package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_account_installTheme extends TLMethod<TLRPC.Bool> {
    public TLRPC.BaseTheme base_theme;
    public boolean dark;
    private int flags;
    public String format;
    public TLRPC.InputTheme theme;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-953697477);
        int flag = TLObject.setFlag(this.flags, 1, this.dark);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.theme != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.format != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.base_theme != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.theme.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.format);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.base_theme.serializeToStream(outputSerializedData);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}

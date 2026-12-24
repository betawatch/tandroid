package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_account_updateTheme extends TLMethod<TLRPC.TL_theme> {
    public TLRPC.InputDocument document;
    private int flags;
    public String format;
    public ArrayList<TLRPC.TL_inputThemeSettings> settings;
    public String slug;
    public TLRPC.InputTheme theme;
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(737414348);
        int flag = TLObject.setFlag(this.flags, 1, this.slug != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.title != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.document != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.settings != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeString(this.format);
        this.theme.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.slug);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.document.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.settings);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_theme deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
    }
}

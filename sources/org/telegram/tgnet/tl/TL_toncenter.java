package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class TL_toncenter {

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static class onrampBaseCurrencies extends TLObject {
        public ArrayList<String> currencies = new ArrayList<>();

        public static onrampBaseCurrencies TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            if (i != 481674261) {
                return (onrampBaseCurrencies) TLObject.TLdeserialize((Class<TLObject>) onrampBaseCurrencies.class, (TLObject) null, inputSerializedData, i, z);
            }
            onrampBaseCurrencies onrampbasecurrencies = new onrampBaseCurrencies();
            onrampbasecurrencies.readParams(inputSerializedData, z);
            return onrampbasecurrencies;
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.currencies = Vector.deserializeString(inputSerializedData, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            Vector.serializeString(outputSerializedData, this.currencies);
        }
    }
}

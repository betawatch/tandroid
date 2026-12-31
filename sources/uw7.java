// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wallet.wobs.CommonWalletObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class uw7 extends e4 {
    public static final Parcelable.Creator<uw7> CREATOR = new cti((byte) 3);
    public final int a;
    public final String b;
    public final CommonWalletObject c;

    public uw7(int i, String str, String str2, CommonWalletObject commonWalletObject) {
        this.a = i;
        this.b = str2;
        if (i >= 3) {
            this.c = commonWalletObject;
            return;
        }
        CommonWalletObject commonWalletObject2 = new CommonWalletObject();
        commonWalletObject2.a = str;
        this.c = commonWalletObject2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.l(parcel, 3, this.b);
        o8i.k(parcel, 4, this.c, i);
        o8i.s(parcel, r);
    }
}

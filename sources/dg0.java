// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dg0 implements Parcelable {
    public static final Parcelable.Creator<dg0> CREATOR = new z51((byte) 4);
    public final boolean H;
    public final int[] a;
    public final ArrayList b;
    public final int[] c;
    public final int[] d;
    public final int e;
    public final String f;
    public final int h;
    public final int n;
    public final CharSequence r;
    public final int s;
    public final CharSequence w;
    public final ArrayList x;
    public final ArrayList y;

    public dg0(cg0 cg0Var) {
        int size = cg0Var.a.size();
        this.a = new int[size * 6];
        if (!cg0Var.g) {
            ujd.b("Not on back stack");
            throw null;
        }
        this.b = new ArrayList(size);
        this.c = new int[size];
        this.d = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            qz4 qz4Var = (qz4) cg0Var.a.get(i2);
            int i3 = i + 1;
            this.a[i] = qz4Var.a;
            ArrayList arrayList = this.b;
            xx4 xx4Var = qz4Var.b;
            arrayList.add(xx4Var != null ? xx4Var.e : null);
            int[] iArr = this.a;
            iArr[i3] = qz4Var.c ? 1 : 0;
            iArr[i + 2] = qz4Var.d;
            iArr[i + 3] = qz4Var.e;
            int i4 = i + 5;
            iArr[i + 4] = qz4Var.f;
            i += 6;
            iArr[i4] = qz4Var.g;
            this.c[i2] = qz4Var.h.ordinal();
            this.d[i2] = qz4Var.i.ordinal();
        }
        this.e = cg0Var.f;
        this.f = cg0Var.h;
        this.h = cg0Var.s;
        this.n = cg0Var.i;
        this.r = cg0Var.j;
        this.s = cg0Var.k;
        this.w = cg0Var.l;
        this.x = cg0Var.m;
        this.y = cg0Var.n;
        this.H = cg0Var.o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.h);
        parcel.writeInt(this.n);
        TextUtils.writeToParcel(this.r, parcel, 0);
        parcel.writeInt(this.s);
        TextUtils.writeToParcel(this.w, parcel, 0);
        parcel.writeStringList(this.x);
        parcel.writeStringList(this.y);
        parcel.writeInt(this.H ? 1 : 0);
    }

    public dg0(Parcel parcel) {
        this.a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.h = parcel.readInt();
        this.n = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.r = (CharSequence) creator.createFromParcel(parcel);
        this.s = parcel.readInt();
        this.w = (CharSequence) creator.createFromParcel(parcel);
        this.x = parcel.createStringArrayList();
        this.y = parcel.createStringArrayList();
        this.H = parcel.readInt() != 0;
    }
}

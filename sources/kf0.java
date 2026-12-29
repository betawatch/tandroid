// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kf0 implements Parcelable {
    public static final Parcelable.Creator<kf0> CREATOR = new y41((byte) 4);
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

    public kf0(jf0 jf0Var) {
        int size = jf0Var.a.size();
        this.a = new int[size * 6];
        if (!jf0Var.g) {
            rfe.b("Not on back stack");
            throw null;
        }
        this.b = new ArrayList(size);
        this.c = new int[size];
        this.d = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            sv4 sv4Var = (sv4) jf0Var.a.get(i2);
            int i3 = i + 1;
            this.a[i] = sv4Var.a;
            ArrayList arrayList = this.b;
            au4 au4Var = sv4Var.b;
            arrayList.add(au4Var != null ? au4Var.e : null);
            int[] iArr = this.a;
            iArr[i3] = sv4Var.c ? 1 : 0;
            iArr[i + 2] = sv4Var.d;
            iArr[i + 3] = sv4Var.e;
            int i4 = i + 5;
            iArr[i + 4] = sv4Var.f;
            i += 6;
            iArr[i4] = sv4Var.g;
            this.c[i2] = sv4Var.h.ordinal();
            this.d[i2] = sv4Var.i.ordinal();
        }
        this.e = jf0Var.f;
        this.f = jf0Var.h;
        this.h = jf0Var.s;
        this.n = jf0Var.i;
        this.r = jf0Var.j;
        this.s = jf0Var.k;
        this.w = jf0Var.l;
        this.x = jf0Var.m;
        this.y = jf0Var.n;
        this.H = jf0Var.o;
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

    public kf0(Parcel parcel) {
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

// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ie0 implements Parcelable {
    public static final Parcelable.Creator<ie0> CREATOR = new e41((byte) 4);
    public final boolean E;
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

    public ie0(he0 he0Var) {
        int size = he0Var.a.size();
        this.a = new int[size * 6];
        if (!he0Var.g) {
            jnb.g("Not on back stack");
            throw null;
        }
        this.b = new ArrayList(size);
        this.c = new int[size];
        this.d = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            rt4 rt4Var = (rt4) he0Var.a.get(i2);
            int i3 = i + 1;
            this.a[i] = rt4Var.a;
            ArrayList arrayList = this.b;
            yr4 yr4Var = rt4Var.b;
            arrayList.add(yr4Var != null ? yr4Var.e : null);
            int[] iArr = this.a;
            iArr[i3] = rt4Var.c ? 1 : 0;
            iArr[i + 2] = rt4Var.d;
            iArr[i + 3] = rt4Var.e;
            int i4 = i + 5;
            iArr[i + 4] = rt4Var.f;
            i += 6;
            iArr[i4] = rt4Var.g;
            this.c[i2] = rt4Var.h.ordinal();
            this.d[i2] = rt4Var.i.ordinal();
        }
        this.e = he0Var.f;
        this.f = he0Var.h;
        this.h = he0Var.s;
        this.n = he0Var.i;
        this.r = he0Var.j;
        this.s = he0Var.k;
        this.w = he0Var.l;
        this.x = he0Var.m;
        this.y = he0Var.n;
        this.E = he0Var.o;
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
        parcel.writeInt(this.E ? 1 : 0);
    }

    public ie0(Parcel parcel) {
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
        this.E = parcel.readInt() != 0;
    }
}

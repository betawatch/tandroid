// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class df0 implements Parcelable {
    public static final Parcelable.Creator<df0> CREATOR = new g41((byte) 4);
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

    public df0(cf0 cf0Var) {
        int size = cf0Var.a.size();
        this.a = new int[size * 6];
        if (!cf0Var.g) {
            fce.b("Not on back stack");
            throw null;
        }
        this.b = new ArrayList(size);
        this.c = new int[size];
        this.d = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            kr4 kr4Var = (kr4) cf0Var.a.get(i2);
            int i3 = i + 1;
            this.a[i] = kr4Var.a;
            ArrayList arrayList = this.b;
            sp4 sp4Var = kr4Var.b;
            arrayList.add(sp4Var != null ? sp4Var.e : null);
            int[] iArr = this.a;
            iArr[i3] = kr4Var.c ? 1 : 0;
            iArr[i + 2] = kr4Var.d;
            iArr[i + 3] = kr4Var.e;
            int i4 = i + 5;
            iArr[i + 4] = kr4Var.f;
            i += 6;
            iArr[i4] = kr4Var.g;
            this.c[i2] = kr4Var.h.ordinal();
            this.d[i2] = kr4Var.i.ordinal();
        }
        this.e = cf0Var.f;
        this.f = cf0Var.h;
        this.h = cf0Var.s;
        this.n = cf0Var.i;
        this.r = cf0Var.j;
        this.s = cf0Var.k;
        this.w = cf0Var.l;
        this.x = cf0Var.m;
        this.y = cf0Var.n;
        this.H = cf0Var.o;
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

    public df0(Parcel parcel) {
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

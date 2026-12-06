// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class d27 implements Parcelable {
    public static final Parcelable.Creator<d27> CREATOR = new a27(2);
    public final MediaSession.Token b;
    public wo5 c;
    public final Object a = new Object();
    public xlc d = null;

    public d27(MediaSession.Token token, t17 t17Var) {
        this.b = token;
        this.c = t17Var;
    }

    public final wo5 a() {
        wo5 wo5Var;
        synchronized (this.a) {
            wo5Var = this.c;
        }
        return wo5Var;
    }

    public final void b(wo5 wo5Var) {
        synchronized (this.a) {
            this.c = wo5Var;
        }
    }

    public final void c(xlc xlcVar) {
        synchronized (this.a) {
            this.d = xlcVar;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d27) {
            return this.b.equals(((d27) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}

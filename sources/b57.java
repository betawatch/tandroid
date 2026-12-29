// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class b57 implements Parcelable {
    public static final Parcelable.Creator<b57> CREATOR = new y47(2);
    public final MediaSession.Token b;
    public cr5 c;
    public final Object a = new Object();
    public idf d = null;

    public b57(MediaSession.Token token, r47 r47Var) {
        this.b = token;
        this.c = r47Var;
    }

    public final cr5 a() {
        cr5 cr5Var;
        synchronized (this.a) {
            cr5Var = this.c;
        }
        return cr5Var;
    }

    public final void b(cr5 cr5Var) {
        synchronized (this.a) {
            this.c = cr5Var;
        }
    }

    public final void c(idf idfVar) {
        synchronized (this.a) {
            this.d = idfVar;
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
        if (obj instanceof b57) {
            return this.b.equals(((b57) obj).b);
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

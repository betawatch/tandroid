// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class n97 implements Parcelable {
    public static final Parcelable.Creator<n97> CREATOR = new k97(2);
    public final MediaSession.Token b;
    public rv5 c;
    public final Object a = new Object();
    public mxc d = null;

    public n97(MediaSession.Token token, d97 d97Var) {
        this.b = token;
        this.c = d97Var;
    }

    public final rv5 a() {
        rv5 rv5Var;
        synchronized (this.a) {
            rv5Var = this.c;
        }
        return rv5Var;
    }

    public final void b(rv5 rv5Var) {
        synchronized (this.a) {
            this.c = rv5Var;
        }
    }

    public final void c(mxc mxcVar) {
        synchronized (this.a) {
            this.d = mxcVar;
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
        if (obj instanceof n97) {
            return this.b.equals(((n97) obj).b);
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

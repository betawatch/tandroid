// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class da7 implements Parcelable {
    public static final Parcelable.Creator<da7> CREATOR = new aa7(2);
    public final MediaSession.Token b;
    public nw5 c;
    public final Object a = new Object();
    public phe d = null;

    public da7(MediaSession.Token token, t97 t97Var) {
        this.b = token;
        this.c = t97Var;
    }

    public final nw5 a() {
        nw5 nw5Var;
        synchronized (this.a) {
            nw5Var = this.c;
        }
        return nw5Var;
    }

    public final void b(nw5 nw5Var) {
        synchronized (this.a) {
            this.c = nw5Var;
        }
    }

    public final void c(phe pheVar) {
        synchronized (this.a) {
            this.d = pheVar;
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
        if (obj instanceof da7) {
            return this.b.equals(((da7) obj).b);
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

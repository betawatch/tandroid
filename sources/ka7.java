// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ka7 implements Parcelable {
    public static final Parcelable.Creator<ka7> CREATOR = new ha7(2);
    public final MediaSession.Token b;
    public uw5 c;
    public final Object a = new Object();
    public nyc d = null;

    public ka7(MediaSession.Token token, aa7 aa7Var) {
        this.b = token;
        this.c = aa7Var;
    }

    public final uw5 a() {
        uw5 uw5Var;
        synchronized (this.a) {
            uw5Var = this.c;
        }
        return uw5Var;
    }

    public final void b(uw5 uw5Var) {
        synchronized (this.a) {
            this.c = uw5Var;
        }
    }

    public final void c(nyc nycVar) {
        synchronized (this.a) {
            this.d = nycVar;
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
        if (obj instanceof ka7) {
            return this.b.equals(((ka7) obj).b);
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

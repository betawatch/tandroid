// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dn6 {
    public final xig a;

    public dn6(xig xigVar) {
        c7i.h(xigVar);
        this.a = xigVar;
    }

    public final void a(pk6 pk6Var) {
        xig xigVar = this.a;
        try {
            lm5 lm5Var = (lm5) pk6Var.b;
            pui puiVar = (pui) xigVar;
            Parcel R = puiVar.R();
            aug.c(R, lm5Var);
            puiVar.V(R, 18);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dn6)) {
            return false;
        }
        try {
            xig xigVar = this.a;
            xig xigVar2 = ((dn6) obj).a;
            pui puiVar = (pui) xigVar;
            Parcel R = puiVar.R();
            aug.c(R, xigVar2);
            Parcel Q = puiVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            tag.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            pui puiVar = (pui) this.a;
            Parcel Q = puiVar.Q(puiVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            tag.k(e);
            return 0;
        }
    }
}

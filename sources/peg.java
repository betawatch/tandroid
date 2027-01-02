// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class peg extends tcg implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public peg(byte b) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", (byte) 1);
        this.b = b;
        switch (b) {
            case 1:
                super("com.google.android.gms.signin.internal.ISignInCallbacks", (byte) 1);
                break;
            default:
                break;
        }
    }

    public void T(Status status, th7 th7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(sgg sggVar);

    public void V(Status status, vh7 vh7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // tcg
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) ufg.a(parcel, Status.CREATOR);
                    th7 th7Var = (th7) ufg.a(parcel, th7.CREATOR);
                    ufg.d(parcel);
                    T(status, th7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) ufg.a(parcel, Status.CREATOR);
                    vh7 vh7Var = (vh7) ufg.a(parcel, vh7.CREATOR);
                    ufg.d(parcel);
                    V(status2, vh7Var);
                    break;
                } else {
                    if (i == 3) {
                        ufg.d(parcel);
                        tag.b();
                    } else if (i == 4) {
                        ufg.d(parcel);
                        tag.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        ufg.d(parcel);
                        break;
                    case 4:
                        ufg.d(parcel);
                        break;
                    case 6:
                        ufg.d(parcel);
                        break;
                    case 7:
                        ufg.d(parcel);
                        break;
                    case 8:
                        sgg sggVar = (sgg) ufg.a(parcel, sgg.CREATOR);
                        ufg.d(parcel);
                        U(sggVar);
                        break;
                    case 9:
                        ufg.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}

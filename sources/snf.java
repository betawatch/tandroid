// default package

import android.os.Parcel;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class snf extends o9f {
    public final rra b;
    public final Class c;

    public snf(rra rraVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = rraVar;
        this.c = kg1.class;
    }

    @Override // o9f
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        Class cls = this.c;
        rra rraVar = this.b;
        switch (i) {
            case 1:
                h68 h68Var = new h68(rraVar);
                parcel2.writeNoException();
                sqf.d(parcel2, h68Var);
                return true;
            case 2:
                ax5 T = h68.T(parcel.readStrongBinder());
                sqf.b(parcel);
                kqa kqaVar = (kqa) h68.U(T);
                if (cls.isInstance(kqaVar) && rraVar != null) {
                    rraVar.m((kqa) cls.cast(kqaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                ax5 T2 = h68.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                sqf.b(parcel);
                kqa kqaVar2 = (kqa) h68.U(T2);
                if (cls.isInstance(kqaVar2) && rraVar != null) {
                    rraVar.D((kqa) cls.cast(kqaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                ax5 T3 = h68.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                sqf.b(parcel);
                kqa kqaVar3 = (kqa) h68.U(T3);
                if (cls.isInstance(kqaVar3) && rraVar != null) {
                    rraVar.y((kqa) cls.cast(kqaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                ax5 T4 = h68.T(parcel.readStrongBinder());
                sqf.b(parcel);
                kqa kqaVar4 = (kqa) h68.U(T4);
                if (cls.isInstance(kqaVar4) && rraVar != null) {
                    rraVar.o((kqa) cls.cast(kqaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                ax5 T5 = h68.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                sqf.b(parcel);
                kqa kqaVar5 = (kqa) h68.U(T5);
                if (cls.isInstance(kqaVar5) && rraVar != null) {
                    rraVar.d((kqa) cls.cast(kqaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                ax5 T6 = h68.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                sqf.b(parcel);
                kqa kqaVar6 = (kqa) h68.U(T6);
                if (cls.isInstance(kqaVar6) && rraVar != null) {
                    rraVar.C((kqa) cls.cast(kqaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                ax5 T7 = h68.T(parcel.readStrongBinder());
                int i2 = sqf.a;
                boolean z = parcel.readInt() != 0;
                sqf.b(parcel);
                kqa kqaVar7 = (kqa) h68.U(T7);
                if (cls.isInstance(kqaVar7) && rraVar != null) {
                    rraVar.r((kqa) cls.cast(kqaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                ax5 T8 = h68.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                sqf.b(parcel);
                kqa kqaVar8 = (kqa) h68.U(T8);
                if (cls.isInstance(kqaVar8) && rraVar != null) {
                    rraVar.t((kqa) cls.cast(kqaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                ax5 T9 = h68.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                sqf.b(parcel);
                kqa kqaVar9 = (kqa) h68.U(T9);
                if (cls.isInstance(kqaVar9) && rraVar != null) {
                    rraVar.n((kqa) cls.cast(kqaVar9), readInt4);
                }
                parcel2.writeNoException();
                return true;
            case 11:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            default:
                return false;
        }
    }
}

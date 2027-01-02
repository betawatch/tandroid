// default package

import android.os.Parcel;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rqg extends tcg {
    public final h9a b;
    public final Class c;

    public rqg(h9a h9aVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = h9aVar;
        this.c = ie1.class;
    }

    @Override // tcg
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        Class cls = this.c;
        h9a h9aVar = this.b;
        switch (i) {
            case 1:
                xt7 xt7Var = new xt7(h9aVar);
                parcel2.writeNoException();
                rtg.d(parcel2, xt7Var);
                return true;
            case 2:
                lm5 T = xt7.T(parcel.readStrongBinder());
                rtg.b(parcel);
                g8a g8aVar = (g8a) xt7.U(T);
                if (cls.isInstance(g8aVar) && h9aVar != null) {
                    h9aVar.x((g8a) cls.cast(g8aVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                lm5 T2 = xt7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                rtg.b(parcel);
                g8a g8aVar2 = (g8a) xt7.U(T2);
                if (cls.isInstance(g8aVar2) && h9aVar != null) {
                    h9aVar.h2((g8a) cls.cast(g8aVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                lm5 T3 = xt7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                rtg.b(parcel);
                g8a g8aVar3 = (g8a) xt7.U(T3);
                if (cls.isInstance(g8aVar3) && h9aVar != null) {
                    h9aVar.o1((g8a) cls.cast(g8aVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                lm5 T4 = xt7.T(parcel.readStrongBinder());
                rtg.b(parcel);
                g8a g8aVar4 = (g8a) xt7.U(T4);
                if (cls.isInstance(g8aVar4) && h9aVar != null) {
                    h9aVar.r0((g8a) cls.cast(g8aVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                lm5 T5 = xt7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                rtg.b(parcel);
                g8a g8aVar5 = (g8a) xt7.U(T5);
                if (cls.isInstance(g8aVar5) && h9aVar != null) {
                    h9aVar.i((g8a) cls.cast(g8aVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                lm5 T6 = xt7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                rtg.b(parcel);
                g8a g8aVar6 = (g8a) xt7.U(T6);
                if (cls.isInstance(g8aVar6) && h9aVar != null) {
                    h9aVar.X1((g8a) cls.cast(g8aVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                lm5 T7 = xt7.T(parcel.readStrongBinder());
                int i2 = rtg.a;
                boolean z = parcel.readInt() != 0;
                rtg.b(parcel);
                g8a g8aVar7 = (g8a) xt7.U(T7);
                if (cls.isInstance(g8aVar7) && h9aVar != null) {
                    h9aVar.J0((g8a) cls.cast(g8aVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                lm5 T8 = xt7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                rtg.b(parcel);
                g8a g8aVar8 = (g8a) xt7.U(T8);
                if (cls.isInstance(g8aVar8) && h9aVar != null) {
                    h9aVar.R0((g8a) cls.cast(g8aVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                lm5 T9 = xt7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                rtg.b(parcel);
                g8a g8aVar9 = (g8a) xt7.U(T9);
                if (cls.isInstance(g8aVar9) && h9aVar != null) {
                    h9aVar.S((g8a) cls.cast(g8aVar9), readInt4);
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

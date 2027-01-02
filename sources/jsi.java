// default package

import android.os.Parcel;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jsi extends ucg {
    public final rsi Z(xt7 xt7Var, dsi dsiVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = eug.a;
        obtain.writeStrongBinder(xt7Var);
        obtain.writeInt(1);
        dsiVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        rsi createFromParcel = T.readInt() == 0 ? null : rsi.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}

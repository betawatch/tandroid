// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class r10 implements fdb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ r10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // fdb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return e20.e(context);
            case 1:
                return new gc3(context, new bb3());
            case 2:
                return new mc3(context);
            case 3:
                return new gc3(context, new bb3());
            case 4:
                return new md3(context);
            default:
                return aa3.d(context);
        }
    }
}

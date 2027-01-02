// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;

    public /* synthetic */ hj7(mj7 mj7Var, byte b) {
        this.a = b;
        this.b = mj7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                lj7 lj7Var = mj7Var.k2;
                HashSet hashSet = mj7Var.X1;
                if (hashSet.size() != 0 && lj7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (w8d w8dVar : mj7Var.c2.values()) {
                        if (hashSet.contains(Long.valueOf(w8dVar.id))) {
                            arrayList.add(Long.valueOf(w8dVar.id));
                        }
                    }
                    lj7Var.a(arrayList);
                    mj7Var.dismiss();
                    break;
                }
                break;
            default:
                mj7Var.X1.clear();
                mj7Var.S1.d.b(true);
                mj7Var.X0(true, false);
                break;
        }
    }
}

// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h42 extends hi0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ fq7 I;
    public final Context x;
    public final ave y;

    public h42(ave aveVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = aveVar;
        new fl4(context, null).setIsSingleCell(true);
    }

    public final gfc H(int i) {
        int i2;
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty() || i - 1 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return (gfc) arrayList.get(i2);
    }

    @Override // d89
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // d89
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // d89
    public final void f() {
        byte b = this.H;
        fq7 fq7Var = this.I;
        switch (b) {
            case 0:
                k42 k42Var = (k42) fq7Var;
                h42 h42Var = k42Var.l0;
                zja zjaVar = k42Var.Q;
                if (zjaVar != null) {
                    zjaVar.setShowSearchProgress(h42Var.w);
                }
                TextView textView = k42Var.P;
                if (textView != null) {
                    textView.setText(md6.a0(null, null, 2131747701, h42Var.h));
                }
                super.f();
                break;
            default:
                qe6 qe6Var = (qe6) fq7Var;
                zja zjaVar2 = qe6Var.r;
                if (zjaVar2 != null) {
                    zjaVar2.setShowSearchProgress(qe6Var.W.w);
                }
                TextView textView2 = qe6Var.n;
                if (textView2 != null) {
                    textView2.setText(md6.a0(null, null, 2131747701, qe6Var.W.h));
                }
                super.f();
                break;
        }
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 0) {
            gfc H = H(i);
            ((te6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((u85) view).setText(md6.M0(2131748358, null));
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        ave aveVar = this.y;
        Context context = this.x;
        return new k79(i == 0 ? new te6(context, aveVar) : new u85(context, aveVar));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h42(k42 k42Var, Context context, ave aveVar, boolean z) {
        this(aveVar, context, z, false);
        this.H = (byte) 0;
        this.I = k42Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h42(qe6 qe6Var, Context context, ave aveVar, boolean z) {
        this(aveVar, context, false, z);
        this.H = (byte) 1;
        this.I = qe6Var;
    }
}

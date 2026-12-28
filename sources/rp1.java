// default package

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Serializable h;
    public final /* synthetic */ p5c n;
    public final /* synthetic */ int[] r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ qp1 w;
    public final /* synthetic */ Object x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rp1(yv1 yv1Var, int i, ArrayList arrayList, String[] strArr, String str, String str2, p5c p5cVar, int[] iArr, CharSequence charSequence, boolean z, qp1 qp1Var) {
        this.a = (byte) 2;
        this.b = yv1Var;
        this.c = i;
        this.d = arrayList;
        this.h = strArr;
        this.e = str;
        this.f = str2;
        this.n = p5cVar;
        this.r = iArr;
        this.x = charSequence;
        this.s = z;
        this.w = qp1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.x;
        Object obj2 = this.h;
        switch (b) {
            case 0:
                this.b.F8(this.c, this.d, this.e, this.f, (String) obj2, this.n, this.r, (ylc) obj, this.s, this.w);
                break;
            case 1:
                this.b.G8(this.c, this.d, this.e, this.f, (String) obj2, this.n, this.r, (CharSequence) obj, this.s, this.w);
                break;
            default:
                boolean z = this.s;
                qp1 qp1Var = this.w;
                this.b.H8(this.c, this.d, (String[]) obj2, this.e, this.f, this.n, this.r, (CharSequence) obj, z, qp1Var);
                break;
        }
    }

    public /* synthetic */ rp1(yv1 yv1Var, int i, ArrayList arrayList, String str, String str2, String str3, p5c p5cVar, int[] iArr, Object obj, boolean z, qp1 qp1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = i;
        this.d = arrayList;
        this.e = str;
        this.f = str2;
        this.h = str3;
        this.n = p5cVar;
        this.r = iArr;
        this.x = obj;
        this.s = z;
        this.w = qp1Var;
    }
}

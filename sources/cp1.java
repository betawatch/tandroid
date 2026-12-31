// default package

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Serializable h;
    public final /* synthetic */ h4c n;
    public final /* synthetic */ int[] r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ bp1 w;
    public final /* synthetic */ Object x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cp1(wu1 wu1Var, int i, ArrayList arrayList, String[] strArr, String str, String str2, h4c h4cVar, int[] iArr, CharSequence charSequence, boolean z, bp1 bp1Var) {
        this.a = (byte) 2;
        this.b = wu1Var;
        this.c = i;
        this.d = arrayList;
        this.h = strArr;
        this.e = str;
        this.f = str2;
        this.n = h4cVar;
        this.r = iArr;
        this.x = charSequence;
        this.s = z;
        this.w = bp1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.x;
        Object obj2 = this.h;
        switch (b) {
            case 0:
                this.b.F8(this.c, this.d, this.e, this.f, (String) obj2, this.n, this.r, (trc) obj, this.s, this.w);
                break;
            case 1:
                this.b.G8(this.c, this.d, this.e, this.f, (String) obj2, this.n, this.r, (CharSequence) obj, this.s, this.w);
                break;
            default:
                boolean z = this.s;
                bp1 bp1Var = this.w;
                this.b.H8(this.c, this.d, (String[]) obj2, this.e, this.f, this.n, this.r, (CharSequence) obj, z, bp1Var);
                break;
        }
    }

    public /* synthetic */ cp1(wu1 wu1Var, int i, ArrayList arrayList, String str, String str2, String str3, h4c h4cVar, int[] iArr, Object obj, boolean z, bp1 bp1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = i;
        this.d = arrayList;
        this.e = str;
        this.f = str2;
        this.h = str3;
        this.n = h4cVar;
        this.r = iArr;
        this.x = obj;
        this.s = z;
        this.w = bp1Var;
    }
}

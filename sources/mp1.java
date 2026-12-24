// default package

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Serializable h;
    public final /* synthetic */ TLRPC.InputPeer n;
    public final /* synthetic */ int[] r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ lp1 w;
    public final /* synthetic */ Object x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mp1(zv1 zv1Var, int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, lp1 lp1Var) {
        this.a = (byte) 2;
        this.b = zv1Var;
        this.c = i;
        this.d = arrayList;
        this.h = strArr;
        this.e = str;
        this.f = str2;
        this.n = inputPeer;
        this.r = iArr;
        this.x = charSequence;
        this.s = z;
        this.w = lp1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.x;
        Object obj2 = this.h;
        switch (b) {
            case 0:
                this.b.t8(this.c, this.d, this.e, this.f, (String) obj2, this.n, this.r, (TL_iv.RichMessage) obj, this.s, this.w);
                break;
            case 1:
                this.b.u8(this.c, this.d, this.e, this.f, (String) obj2, this.n, this.r, (CharSequence) obj, this.s, this.w);
                break;
            default:
                boolean z = this.s;
                lp1 lp1Var = this.w;
                this.b.v8(this.c, this.d, (String[]) obj2, this.e, this.f, this.n, this.r, (CharSequence) obj, z, lp1Var);
                break;
        }
    }

    public /* synthetic */ mp1(zv1 zv1Var, int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, Object obj, boolean z, lp1 lp1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = i;
        this.d = arrayList;
        this.e = str;
        this.f = str2;
        this.h = str3;
        this.n = inputPeer;
        this.r = iArr;
        this.x = obj;
        this.s = z;
        this.w = lp1Var;
    }
}

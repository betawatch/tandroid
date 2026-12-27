// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w91 b;
    public final /* synthetic */ o c;
    public final /* synthetic */ l91 d;

    public /* synthetic */ d91(w91 w91Var, o oVar, l91 l91Var, byte b) {
        this.a = b;
        this.b = w91Var;
        this.c = oVar;
        this.d = l91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new d91(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.o0(this.c, this.d);
                break;
        }
    }
}

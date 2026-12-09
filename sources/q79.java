// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q79 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ glc c;
    public final /* synthetic */ e d;

    public /* synthetic */ q79(String str, glc glcVar, e eVar) {
        this.b = str;
        this.c = glcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        glc glcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                s79.p(eVar, 0, new q79(str, glcVar, eVar));
                break;
            default:
                if (str == null) {
                    m41.b0(eVar).N(kh6.M0(2131745525, null), kh6.M0(2131751063, null)).j();
                    break;
                } else {
                    glcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ q79(e eVar, String str, glc glcVar) {
        this.d = eVar;
        this.b = str;
        this.c = glcVar;
    }
}

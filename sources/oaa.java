// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class oaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qaa b;

    public /* synthetic */ oaa(qaa qaaVar, byte b) {
        this.a = b;
        this.b = qaaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qaa qaaVar = this.b;
        switch (b) {
            case 0:
                qaaVar.o = false;
                qaaVar.l = false;
                break;
            case 1:
                qaaVar.o = false;
                break;
            case 2:
                qaaVar.k();
                break;
            case 3:
                qaaVar.g(false);
                break;
            default:
                if (!qaaVar.o) {
                    qaaVar.o = true;
                    ArrayList arrayList = new ArrayList(qaaVar.j);
                    qs7 a0 = qs7.a0(qaaVar.a);
                    a0.a.b(new ig9((Object) qaaVar, (Object) a0, (Object) arrayList, (byte) 18));
                    break;
                }
                break;
        }
    }
}

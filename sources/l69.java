// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l69 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q69 b;

    public /* synthetic */ l69(q69 q69Var, byte b) {
        this.a = b;
        this.b = q69Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        q69 q69Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = q69Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    ofc ofcVar = (ofc) obj3;
                    long n = pth.n(ofcVar.peer);
                    TLObject f2 = rd7.w1(q69Var.a).f2(n);
                    int i2 = ofcVar.date;
                    g00 g00Var = new g00(q69Var, n, (byte) 5);
                    int i3 = n69.b;
                    zef M = zef.M(n69.class);
                    M.H = f2;
                    M.C = n;
                    M.A = i2;
                    M.E = g00Var;
                    arrayList.add(M);
                }
                if (!q69Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = p69.b;
                        arrayList.add(zef.M(p69.class));
                        break;
                    } else {
                        int i5 = o69.b;
                        arrayList.add(zef.M(o69.class));
                        arrayList.add(zef.M(o69.class));
                        arrayList.add(zef.M(o69.class));
                        arrayList.add(zef.M(o69.class));
                        arrayList.add(zef.M(o69.class));
                        break;
                    }
                }
                break;
            default:
                wpd wpdVar = (wpd) obj;
                int i6 = q69Var.a;
                q69Var.i = false;
                if (wpdVar == null) {
                    q69Var.g = null;
                    q69Var.h = true;
                    break;
                } else {
                    rd7.w1(i6).o4(wpdVar.users, false);
                    rd7.w1(i6).h4(wpdVar.chats, false);
                    String str = wpdVar.next_offset;
                    q69Var.g = str;
                    q69Var.h = str == null;
                    q69Var.j.addAll(wpdVar.votes);
                    q69Var.e.run();
                    break;
                }
        }
    }
}

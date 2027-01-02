// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class fc2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc2 b;

    public /* synthetic */ fc2(jc2 jc2Var, byte b) {
        this.a = b;
        this.b = jc2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final byte b2 = 0;
        final jc2 jc2Var = this.b;
        switch (b) {
            case 0:
                jc2Var.getClass();
                if (tLObject != null) {
                    rd7.w1(jc2Var.C.a).d4((k8d) tLObject, false);
                    break;
                }
                break;
            case 1:
                jc2Var.getClass();
                if (tLObject != null) {
                    rd7.w1(jc2Var.C.a).d4((k8d) tLObject, false);
                    break;
                }
                break;
            case 2:
                jc2Var.getClass();
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: gc2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        switch (b4) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                jc2 jc2Var2 = jc2Var;
                                jc2Var2.N = elapsedRealtime;
                                jc2Var2.O = false;
                                if (tLObject2 != null) {
                                    msd msdVar = (msd) tLObject2;
                                    rd7.w1(jc2Var2.C.a).o4(msdVar.users, false);
                                    rd7.w1(jc2Var2.C.a).h4(msdVar.chats, false);
                                    lwb lwbVar = jc2Var2.b;
                                    int i = lwbVar.participants_count;
                                    int i2 = msdVar.count;
                                    if (i != i2) {
                                        lwbVar.participants_count = i2;
                                        if (i21.a) {
                                            b50.q(jc2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        jq7.f(jc2Var2.C.a).k(jq7.x2, Long.valueOf(jc2Var2.c), Long.valueOf(jc2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof hsd;
                                jc2 jc2Var3 = jc2Var;
                                if (!z) {
                                    jc2Var3.getClass();
                                    break;
                                } else {
                                    hsd hsdVar = (hsd) tLObject2;
                                    jc2Var3.b = hsdVar.call;
                                    rd7.w1(jc2Var3.C.a).o4(hsdVar.users, false);
                                    rd7.w1(jc2Var3.C.a).h4(hsdVar.chats, false);
                                    ArrayList<pwb> arrayList = hsdVar.participants;
                                    String str = hsdVar.participants_next_offset;
                                    lwb lwbVar2 = hsdVar.call;
                                    jc2Var3.n(arrayList, true, "", str, lwbVar2.version, lwbVar2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                pm.h3(new Runnable() { // from class: gc2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        switch (b4) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                jc2 jc2Var2 = jc2Var;
                                jc2Var2.N = elapsedRealtime;
                                jc2Var2.O = false;
                                if (tLObject2 != null) {
                                    msd msdVar = (msd) tLObject2;
                                    rd7.w1(jc2Var2.C.a).o4(msdVar.users, false);
                                    rd7.w1(jc2Var2.C.a).h4(msdVar.chats, false);
                                    lwb lwbVar = jc2Var2.b;
                                    int i = lwbVar.participants_count;
                                    int i2 = msdVar.count;
                                    if (i != i2) {
                                        lwbVar.participants_count = i2;
                                        if (i21.a) {
                                            b50.q(jc2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        jq7.f(jc2Var2.C.a).k(jq7.x2, Long.valueOf(jc2Var2.c), Long.valueOf(jc2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof hsd;
                                jc2 jc2Var3 = jc2Var;
                                if (!z) {
                                    jc2Var3.getClass();
                                    break;
                                } else {
                                    hsd hsdVar = (hsd) tLObject2;
                                    jc2Var3.b = hsdVar.call;
                                    rd7.w1(jc2Var3.C.a).o4(hsdVar.users, false);
                                    rd7.w1(jc2Var3.C.a).h4(hsdVar.chats, false);
                                    ArrayList<pwb> arrayList = hsdVar.participants;
                                    String str = hsdVar.participants_next_offset;
                                    lwb lwbVar2 = hsdVar.call;
                                    jc2Var3.n(arrayList, true, "", str, lwbVar2.version, lwbVar2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}

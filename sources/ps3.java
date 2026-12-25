// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ps3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ at3 c;
    public final /* synthetic */ z63 d;
    public final /* synthetic */ bt3 e;
    public final /* synthetic */ hmc f;
    public final /* synthetic */ boolean[] h;

    public /* synthetic */ ps3(ArrayList arrayList, at3 at3Var, z63 z63Var, bt3 bt3Var, hmc hmcVar, boolean[] zArr) {
        this.b = arrayList;
        this.c = at3Var;
        this.d = z63Var;
        this.e = bt3Var;
        this.f = hmcVar;
        this.h = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.h;
                final at3 at3Var = this.c;
                final z63 z63Var = this.d;
                final hmc hmcVar = this.f;
                final ArrayList arrayList = this.b;
                final bt3 bt3Var = this.e;
                dt3[] dt3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (z63Var != null) {
                        dt3 dt3Var = (dt3) z63Var.b;
                        final Runnable[] runnableArr = {null};
                        if (!DictationAsr.S(dt3Var) && !DictationAsr.N(dt3Var) && !DictationAsr.m0(dt3Var)) {
                            ol7 ol7Var = new ol7(runnableArr, zArr, z63Var, hmcVar, st3.t(z63Var.o()), new long[2]);
                            runnableArr[0] = ol7Var;
                            DictationAsr.p(ol7Var);
                        }
                        DictationAsr.O0(dt3Var, false, new et3() { // from class: us3
                            @Override // et3
                            public final void a(boolean z) {
                                Runnable[] runnableArr2 = runnableArr;
                                hmc hmcVar2 = hmcVar;
                                boolean[] zArr2 = zArr;
                                at3 at3Var2 = at3Var;
                                z63 z63Var2 = z63Var;
                                ArrayList arrayList2 = arrayList;
                                bt3 bt3Var2 = bt3Var;
                                dt3[] dt3VarArr2 = DictationAsr.a;
                                Runnable runnable = runnableArr2[0];
                                if (runnable != null) {
                                    DictationAsr.t0(runnable);
                                    runnableArr2[0] = null;
                                    hmcVar2.b(false, null, 0L, 0L);
                                }
                                if (zArr2[0]) {
                                    if (at3Var2 != null) {
                                        at3Var2.close();
                                    }
                                } else {
                                    if (z) {
                                        new Thread(new ps3(arrayList2, at3Var2, z63Var2, bt3Var2, hmcVar2, zArr2), "DictationAsrFile").start();
                                        return;
                                    }
                                    if (at3Var2 != null) {
                                        at3Var2.close();
                                    }
                                    if (!DictationAsr.m0((dt3) z63Var2.b)) {
                                        hmcVar2.a(null, null, true);
                                        return;
                                    }
                                    String o = z63Var2.o();
                                    HashMap hashMap = jmc.V;
                                    Integer num = hmcVar2.a;
                                    hashMap.remove(num);
                                    jmc.U.remove(num);
                                    jmc.s(hmcVar2.b, o);
                                }
                            }
                        });
                        break;
                    } else {
                        if (at3Var != null) {
                            at3Var.close();
                        }
                        qh7 qh7Var = hmcVar.b;
                        Integer valueOf = Integer.valueOf(jmc.v(qh7Var));
                        int i = qh7Var.K1;
                        jmc.q(valueOf);
                        jmc.U.remove(valueOf);
                        jmc.V.remove(valueOf);
                        HashMap hashMap = jmc.R;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (e41.a) {
                            rk4.b("local transcription of msg_id=" + qh7Var.i1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = qh7Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        jmc.u(qh7Var);
                        v28 f = v28.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(v28.C1, qh7Var, null, null, bool, bool);
                        break;
                    }
                } else if (at3Var != null) {
                    at3Var.close();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = this.b;
                at3 at3Var2 = this.c;
                z63 z63Var2 = this.d;
                bt3 bt3Var2 = this.e;
                hmc hmcVar2 = this.f;
                boolean[] zArr2 = this.h;
                try {
                    DictationAsr.I0(arrayList2, at3Var2, z63Var2, bt3Var2, hmcVar2, zArr2, true);
                    break;
                } catch (Throwable th) {
                    rk4.e("Dictation: tinyasr: transcription failed", th);
                    if (at3Var2 != null) {
                        at3Var2.close();
                    }
                    cn.g3(new os3(zArr2, hmcVar2, (byte) 3));
                }
        }
    }

    public /* synthetic */ ps3(boolean[] zArr, at3 at3Var, z63 z63Var, hmc hmcVar, ArrayList arrayList, bt3 bt3Var) {
        this.h = zArr;
        this.c = at3Var;
        this.d = z63Var;
        this.f = hmcVar;
        this.b = arrayList;
        this.e = bt3Var;
    }
}

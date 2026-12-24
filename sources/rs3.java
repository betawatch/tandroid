// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ct3 c;
    public final /* synthetic */ b73 d;
    public final /* synthetic */ dt3 e;
    public final /* synthetic */ pnc f;
    public final /* synthetic */ boolean[] h;

    public /* synthetic */ rs3(ArrayList arrayList, ct3 ct3Var, b73 b73Var, dt3 dt3Var, pnc pncVar, boolean[] zArr) {
        this.b = arrayList;
        this.c = ct3Var;
        this.d = b73Var;
        this.e = dt3Var;
        this.f = pncVar;
        this.h = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.h;
                final ct3 ct3Var = this.c;
                final b73 b73Var = this.d;
                final pnc pncVar = this.f;
                final ArrayList arrayList = this.b;
                final dt3 dt3Var = this.e;
                ft3[] ft3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (b73Var != null) {
                        ft3 ft3Var = (ft3) b73Var.b;
                        final Runnable[] runnableArr = {null};
                        if (!DictationAsr.S(ft3Var) && !DictationAsr.N(ft3Var) && !DictationAsr.m0(ft3Var)) {
                            gm7 gm7Var = new gm7(runnableArr, zArr, b73Var, pncVar, ut3.t(b73Var.o()), new long[2]);
                            runnableArr[0] = gm7Var;
                            DictationAsr.p(gm7Var);
                        }
                        DictationAsr.O0(ft3Var, false, new gt3() { // from class: ws3
                            @Override // gt3
                            public final void a(boolean z) {
                                Runnable[] runnableArr2 = runnableArr;
                                pnc pncVar2 = pncVar;
                                boolean[] zArr2 = zArr;
                                ct3 ct3Var2 = ct3Var;
                                b73 b73Var2 = b73Var;
                                ArrayList arrayList2 = arrayList;
                                dt3 dt3Var2 = dt3Var;
                                ft3[] ft3VarArr2 = DictationAsr.a;
                                Runnable runnable = runnableArr2[0];
                                if (runnable != null) {
                                    DictationAsr.t0(runnable);
                                    runnableArr2[0] = null;
                                    pncVar2.b(false, null, 0L, 0L);
                                }
                                if (zArr2[0]) {
                                    if (ct3Var2 != null) {
                                        ct3Var2.close();
                                    }
                                } else {
                                    if (z) {
                                        new Thread(new rs3(arrayList2, ct3Var2, b73Var2, dt3Var2, pncVar2, zArr2), "DictationAsrFile").start();
                                        return;
                                    }
                                    if (ct3Var2 != null) {
                                        ct3Var2.close();
                                    }
                                    if (!DictationAsr.m0((ft3) b73Var2.b)) {
                                        pncVar2.a(null, null, true);
                                        return;
                                    }
                                    String o = b73Var2.o();
                                    HashMap hashMap = rnc.V;
                                    Integer num = pncVar2.a;
                                    hashMap.remove(num);
                                    rnc.U.remove(num);
                                    rnc.s(pncVar2.b, o);
                                }
                            }
                        });
                        break;
                    } else {
                        if (ct3Var != null) {
                            ct3Var.close();
                        }
                        fi7 fi7Var = pncVar.b;
                        Integer valueOf = Integer.valueOf(rnc.v(fi7Var));
                        int i = fi7Var.K1;
                        rnc.q(valueOf);
                        rnc.U.remove(valueOf);
                        rnc.V.remove(valueOf);
                        HashMap hashMap = rnc.R;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (g41.a) {
                            tk4.b("local transcription of msg_id=" + fi7Var.i1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = fi7Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        rnc.u(fi7Var);
                        j38 f = j38.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(j38.C1, fi7Var, null, null, bool, bool);
                        break;
                    }
                } else if (ct3Var != null) {
                    ct3Var.close();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = this.b;
                ct3 ct3Var2 = this.c;
                b73 b73Var2 = this.d;
                dt3 dt3Var2 = this.e;
                pnc pncVar2 = this.f;
                boolean[] zArr2 = this.h;
                try {
                    DictationAsr.I0(arrayList2, ct3Var2, b73Var2, dt3Var2, pncVar2, zArr2, true);
                    break;
                } catch (Throwable th) {
                    tk4.e("Dictation: tinyasr: transcription failed", th);
                    if (ct3Var2 != null) {
                        ct3Var2.close();
                    }
                    cn.g3(new qs3(zArr2, pncVar2, (byte) 3));
                }
        }
    }

    public /* synthetic */ rs3(boolean[] zArr, ct3 ct3Var, b73 b73Var, pnc pncVar, ArrayList arrayList, dt3 dt3Var) {
        this.h = zArr;
        this.c = ct3Var;
        this.d = b73Var;
        this.f = pncVar;
        this.b = arrayList;
        this.e = dt3Var;
    }
}

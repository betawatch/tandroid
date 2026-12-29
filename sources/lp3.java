// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ vp3 c;
    public final /* synthetic */ cl2 d;
    public final /* synthetic */ wp3 e;
    public final /* synthetic */ y0f f;
    public final /* synthetic */ boolean[] h;

    public /* synthetic */ lp3(ArrayList arrayList, vp3 vp3Var, cl2 cl2Var, wp3 wp3Var, y0f y0fVar, boolean[] zArr) {
        this.b = arrayList;
        this.c = vp3Var;
        this.d = cl2Var;
        this.e = wp3Var;
        this.f = y0fVar;
        this.h = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.h;
                final vp3 vp3Var = this.c;
                final cl2 cl2Var = this.d;
                final y0f y0fVar = this.f;
                final ArrayList arrayList = this.b;
                final wp3 wp3Var = this.e;
                yp3[] yp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (cl2Var != null) {
                        yp3 yp3Var = (yp3) cl2Var.b;
                        final Runnable[] runnableArr = {null};
                        if (!DictationAsr.S(yp3Var) && !DictationAsr.N(yp3Var) && !DictationAsr.m0(yp3Var)) {
                            qg7 qg7Var = new qg7(runnableArr, zArr, cl2Var, y0fVar, nq3.s(cl2Var.o()), new long[2]);
                            runnableArr[0] = qg7Var;
                            DictationAsr.p(qg7Var);
                        }
                        DictationAsr.O0(yp3Var, false, new zp3() { // from class: qp3
                            @Override // zp3
                            public final void a(boolean z) {
                                Runnable[] runnableArr2 = runnableArr;
                                y0f y0fVar2 = y0fVar;
                                boolean[] zArr2 = zArr;
                                vp3 vp3Var2 = vp3Var;
                                cl2 cl2Var2 = cl2Var;
                                ArrayList arrayList2 = arrayList;
                                wp3 wp3Var2 = wp3Var;
                                yp3[] yp3VarArr2 = DictationAsr.a;
                                Runnable runnable = runnableArr2[0];
                                if (runnable != null) {
                                    DictationAsr.t0(runnable);
                                    runnableArr2[0] = null;
                                    y0fVar2.b(false, null, 0L, 0L);
                                }
                                if (zArr2[0]) {
                                    if (vp3Var2 != null) {
                                        vp3Var2.close();
                                    }
                                } else {
                                    if (z) {
                                        new Thread(new lp3(arrayList2, vp3Var2, cl2Var2, wp3Var2, y0fVar2, zArr2), "DictationAsrFile").start();
                                        return;
                                    }
                                    if (vp3Var2 != null) {
                                        vp3Var2.close();
                                    }
                                    if (!DictationAsr.m0((yp3) cl2Var2.b)) {
                                        y0fVar2.a(null, null, true);
                                        return;
                                    }
                                    String o = cl2Var2.o();
                                    HashMap hashMap = a1f.V;
                                    Integer num = y0fVar2.a;
                                    hashMap.remove(num);
                                    a1f.U.remove(num);
                                    a1f.s(y0fVar2.b, o);
                                }
                            }
                        });
                        break;
                    } else {
                        if (vp3Var != null) {
                            vp3Var.close();
                        }
                        dc7 dc7Var = y0fVar.b;
                        Integer valueOf = Integer.valueOf(a1f.v(dc7Var));
                        int i = dc7Var.K1;
                        a1f.q(valueOf);
                        a1f.U.remove(valueOf);
                        a1f.V.remove(valueOf);
                        HashMap hashMap = a1f.R;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (z21.a) {
                            ug4.b("local transcription of msg_id=" + dc7Var.j1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = dc7Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        a1f.u(dc7Var);
                        ex7 f = ex7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(ex7.C1, dc7Var, null, null, bool, bool);
                        break;
                    }
                } else if (vp3Var != null) {
                    vp3Var.close();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = this.b;
                vp3 vp3Var2 = this.c;
                cl2 cl2Var2 = this.d;
                wp3 wp3Var2 = this.e;
                y0f y0fVar2 = this.f;
                boolean[] zArr2 = this.h;
                try {
                    DictationAsr.I0(arrayList2, vp3Var2, cl2Var2, wp3Var2, y0fVar2, zArr2, true);
                    break;
                } catch (Throwable th) {
                    ug4.e("Dictation: tinyasr: transcription failed", th);
                    if (vp3Var2 != null) {
                        vp3Var2.close();
                    }
                    nm.h3(new kp3(zArr2, y0fVar2, (byte) 3));
                }
        }
    }

    public /* synthetic */ lp3(boolean[] zArr, vp3 vp3Var, cl2 cl2Var, y0f y0fVar, ArrayList arrayList, wp3 wp3Var) {
        this.h = zArr;
        this.c = vp3Var;
        this.d = cl2Var;
        this.f = y0fVar;
        this.b = arrayList;
        this.e = wp3Var;
    }
}

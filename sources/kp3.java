// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ up3 c;
    public final /* synthetic */ bl2 d;
    public final /* synthetic */ vp3 e;
    public final /* synthetic */ vxe f;
    public final /* synthetic */ boolean[] h;

    public /* synthetic */ kp3(ArrayList arrayList, up3 up3Var, bl2 bl2Var, vp3 vp3Var, vxe vxeVar, boolean[] zArr) {
        this.b = arrayList;
        this.c = up3Var;
        this.d = bl2Var;
        this.e = vp3Var;
        this.f = vxeVar;
        this.h = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.h;
                final up3 up3Var = this.c;
                final bl2 bl2Var = this.d;
                final vxe vxeVar = this.f;
                final ArrayList arrayList = this.b;
                final vp3 vp3Var = this.e;
                xp3[] xp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (bl2Var != null) {
                        xp3 xp3Var = (xp3) bl2Var.b;
                        final Runnable[] runnableArr = {null};
                        if (!DictationAsr.S(xp3Var) && !DictationAsr.N(xp3Var) && !DictationAsr.m0(xp3Var)) {
                            jf7 jf7Var = new jf7(runnableArr, zArr, bl2Var, vxeVar, mq3.r(bl2Var.o()), new long[2]);
                            runnableArr[0] = jf7Var;
                            DictationAsr.p(jf7Var);
                        }
                        DictationAsr.O0(xp3Var, false, new yp3() { // from class: pp3
                            @Override // yp3
                            public final void a(boolean z) {
                                Runnable[] runnableArr2 = runnableArr;
                                vxe vxeVar2 = vxeVar;
                                boolean[] zArr2 = zArr;
                                up3 up3Var2 = up3Var;
                                bl2 bl2Var2 = bl2Var;
                                ArrayList arrayList2 = arrayList;
                                vp3 vp3Var2 = vp3Var;
                                xp3[] xp3VarArr2 = DictationAsr.a;
                                Runnable runnable = runnableArr2[0];
                                if (runnable != null) {
                                    DictationAsr.t0(runnable);
                                    runnableArr2[0] = null;
                                    vxeVar2.b(false, null, 0L, 0L);
                                }
                                if (zArr2[0]) {
                                    if (up3Var2 != null) {
                                        up3Var2.close();
                                    }
                                } else {
                                    if (z) {
                                        new Thread(new kp3(arrayList2, up3Var2, bl2Var2, vp3Var2, vxeVar2, zArr2), "DictationAsrFile").start();
                                        return;
                                    }
                                    if (up3Var2 != null) {
                                        up3Var2.close();
                                    }
                                    if (!DictationAsr.m0((xp3) bl2Var2.b)) {
                                        vxeVar2.a(null, null, true);
                                        return;
                                    }
                                    String o = bl2Var2.o();
                                    HashMap hashMap = xxe.V;
                                    Integer num = vxeVar2.a;
                                    hashMap.remove(num);
                                    xxe.U.remove(num);
                                    xxe.s(vxeVar2.b, o);
                                }
                            }
                        });
                        break;
                    } else {
                        if (up3Var != null) {
                            up3Var.close();
                        }
                        xa7 xa7Var = vxeVar.b;
                        Integer valueOf = Integer.valueOf(xxe.v(xa7Var));
                        int i = xa7Var.K1;
                        xxe.q(valueOf);
                        xxe.U.remove(valueOf);
                        xxe.V.remove(valueOf);
                        HashMap hashMap = xxe.R;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (y21.a) {
                            tg4.b("local transcription of msg_id=" + xa7Var.j1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = xa7Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        xxe.u(xa7Var);
                        yv7 f = yv7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(yv7.C1, xa7Var, null, null, bool, bool);
                        break;
                    }
                } else if (up3Var != null) {
                    up3Var.close();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = this.b;
                up3 up3Var2 = this.c;
                bl2 bl2Var2 = this.d;
                vp3 vp3Var2 = this.e;
                vxe vxeVar2 = this.f;
                boolean[] zArr2 = this.h;
                try {
                    DictationAsr.I0(arrayList2, up3Var2, bl2Var2, vp3Var2, vxeVar2, zArr2, true);
                    break;
                } catch (Throwable th) {
                    tg4.e("Dictation: tinyasr: transcription failed", th);
                    if (up3Var2 != null) {
                        up3Var2.close();
                    }
                    nm.h3(new jp3(zArr2, vxeVar2, (byte) 3));
                }
        }
    }

    public /* synthetic */ kp3(boolean[] zArr, up3 up3Var, bl2 bl2Var, vxe vxeVar, ArrayList arrayList, vp3 vp3Var) {
        this.h = zArr;
        this.c = up3Var;
        this.d = bl2Var;
        this.f = vxeVar;
        this.b = arrayList;
        this.e = vp3Var;
    }
}

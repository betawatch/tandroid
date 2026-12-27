// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ks3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ us3 c;
    public final /* synthetic */ s63 d;
    public final /* synthetic */ vs3 e;
    public final /* synthetic */ h5e f;
    public final /* synthetic */ boolean[] h;

    public /* synthetic */ ks3(ArrayList arrayList, us3 us3Var, s63 s63Var, vs3 vs3Var, h5e h5eVar, boolean[] zArr) {
        this.b = arrayList;
        this.c = us3Var;
        this.d = s63Var;
        this.e = vs3Var;
        this.f = h5eVar;
        this.h = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.h;
                final us3 us3Var = this.c;
                final s63 s63Var = this.d;
                final h5e h5eVar = this.f;
                final ArrayList arrayList = this.b;
                final vs3 vs3Var = this.e;
                xs3[] xs3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (s63Var != null) {
                        xs3 xs3Var = (xs3) s63Var.b;
                        final Runnable[] runnableArr = {null};
                        if (!DictationAsr.S(xs3Var) && !DictationAsr.N(xs3Var) && !DictationAsr.m0(xs3Var)) {
                            fl7 fl7Var = new fl7(runnableArr, zArr, s63Var, h5eVar, mt3.t(s63Var.o()), new long[2]);
                            runnableArr[0] = fl7Var;
                            DictationAsr.p(fl7Var);
                        }
                        DictationAsr.O0(xs3Var, false, new ys3() { // from class: ps3
                            @Override // ys3
                            public final void a(boolean z) {
                                Runnable[] runnableArr2 = runnableArr;
                                h5e h5eVar2 = h5eVar;
                                boolean[] zArr2 = zArr;
                                us3 us3Var2 = us3Var;
                                s63 s63Var2 = s63Var;
                                ArrayList arrayList2 = arrayList;
                                vs3 vs3Var2 = vs3Var;
                                xs3[] xs3VarArr2 = DictationAsr.a;
                                Runnable runnable = runnableArr2[0];
                                if (runnable != null) {
                                    DictationAsr.t0(runnable);
                                    runnableArr2[0] = null;
                                    h5eVar2.b(false, null, 0L, 0L);
                                }
                                if (zArr2[0]) {
                                    if (us3Var2 != null) {
                                        us3Var2.close();
                                    }
                                } else {
                                    if (z) {
                                        new Thread(new ks3(arrayList2, us3Var2, s63Var2, vs3Var2, h5eVar2, zArr2), "DictationAsrFile").start();
                                        return;
                                    }
                                    if (us3Var2 != null) {
                                        us3Var2.close();
                                    }
                                    if (!DictationAsr.m0((xs3) s63Var2.b)) {
                                        h5eVar2.a(null, null, true);
                                        return;
                                    }
                                    String o = s63Var2.o();
                                    HashMap hashMap = j5e.V;
                                    Integer num = h5eVar2.a;
                                    hashMap.remove(num);
                                    j5e.U.remove(num);
                                    j5e.s(h5eVar2.b, o);
                                }
                            }
                        });
                        break;
                    } else {
                        if (us3Var != null) {
                            us3Var.close();
                        }
                        hh7 hh7Var = h5eVar.b;
                        Integer valueOf = Integer.valueOf(j5e.v(hh7Var));
                        int i = hh7Var.K1;
                        j5e.q(valueOf);
                        j5e.U.remove(valueOf);
                        j5e.V.remove(valueOf);
                        HashMap hashMap = j5e.R;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (z31.a) {
                            lk4.b("local transcription of msg_id=" + hh7Var.i1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = hh7Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        j5e.u(hh7Var);
                        q28 f = q28.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(q28.C1, hh7Var, null, null, bool, bool);
                        break;
                    }
                } else if (us3Var != null) {
                    us3Var.close();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = this.b;
                us3 us3Var2 = this.c;
                s63 s63Var2 = this.d;
                vs3 vs3Var2 = this.e;
                h5e h5eVar2 = this.f;
                boolean[] zArr2 = this.h;
                try {
                    DictationAsr.I0(arrayList2, us3Var2, s63Var2, vs3Var2, h5eVar2, zArr2, true);
                    break;
                } catch (Throwable th) {
                    lk4.e("Dictation: tinyasr: transcription failed", th);
                    if (us3Var2 != null) {
                        us3Var2.close();
                    }
                    an.h3(new js3(zArr2, h5eVar2, (byte) 3));
                }
        }
    }

    public /* synthetic */ ks3(boolean[] zArr, us3 us3Var, s63 s63Var, h5e h5eVar, ArrayList arrayList, vs3 vs3Var) {
        this.h = zArr;
        this.c = us3Var;
        this.d = s63Var;
        this.f = h5eVar;
        this.b = arrayList;
        this.e = vs3Var;
    }
}

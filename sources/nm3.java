// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ vm3 c;
    public final /* synthetic */ qg2 d;
    public final /* synthetic */ wm3 e;
    public final /* synthetic */ j9f f;
    public final /* synthetic */ boolean[] h;

    public /* synthetic */ nm3(ArrayList arrayList, vm3 vm3Var, qg2 qg2Var, wm3 wm3Var, j9f j9fVar, boolean[] zArr) {
        this.b = arrayList;
        this.c = vm3Var;
        this.d = qg2Var;
        this.e = wm3Var;
        this.f = j9fVar;
        this.h = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.h;
                final vm3 vm3Var = this.c;
                final qg2 qg2Var = this.d;
                final j9f j9fVar = this.f;
                final ArrayList arrayList = this.b;
                final wm3 wm3Var = this.e;
                ym3[] ym3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (qg2Var != null) {
                        ym3 ym3Var = (ym3) qg2Var.b;
                        final Runnable[] runnableArr = {null};
                        if (!DictationAsr.R(ym3Var) && !DictationAsr.M(ym3Var) && !DictationAsr.m0(ym3Var)) {
                            h97 h97Var = new h97(runnableArr, zArr, qg2Var, j9fVar, on3.u((String) qg2Var.c), new long[2]);
                            runnableArr[0] = h97Var;
                            DictationAsr.p(h97Var);
                        }
                        DictationAsr.M0(ym3Var, false, new zm3() { // from class: qm3
                            @Override // zm3
                            public final void a(boolean z) {
                                Runnable[] runnableArr2 = runnableArr;
                                j9f j9fVar2 = j9fVar;
                                boolean[] zArr2 = zArr;
                                vm3 vm3Var2 = vm3Var;
                                qg2 qg2Var2 = qg2Var;
                                ArrayList arrayList2 = arrayList;
                                wm3 wm3Var2 = wm3Var;
                                ym3[] ym3VarArr2 = DictationAsr.a;
                                Runnable runnable = runnableArr2[0];
                                if (runnable != null) {
                                    DictationAsr.t0(runnable);
                                    runnableArr2[0] = null;
                                    j9fVar2.b(false, null, 0L, 0L);
                                }
                                if (zArr2[0]) {
                                    if (vm3Var2 != null) {
                                        vm3Var2.close();
                                    }
                                } else {
                                    if (z) {
                                        new Thread(new nm3(arrayList2, vm3Var2, qg2Var2, wm3Var2, j9fVar2, zArr2), "DictationAsrFile").start();
                                        return;
                                    }
                                    if (vm3Var2 != null) {
                                        vm3Var2.close();
                                    }
                                    if (!DictationAsr.m0((ym3) qg2Var2.b)) {
                                        j9fVar2.a(null, null, true);
                                        return;
                                    }
                                    String str = (String) qg2Var2.c;
                                    HashMap hashMap = l9f.V;
                                    Integer num = j9fVar2.a;
                                    hashMap.remove(num);
                                    l9f.U.remove(num);
                                    l9f.s(j9fVar2.b, str);
                                }
                            }
                        });
                        break;
                    } else {
                        if (vm3Var != null) {
                            vm3Var.close();
                        }
                        n57 n57Var = j9fVar.b;
                        Integer valueOf = Integer.valueOf(l9f.v(n57Var));
                        int i = n57Var.K1;
                        l9f.q(valueOf);
                        l9f.U.remove(valueOf);
                        l9f.V.remove(valueOf);
                        HashMap hashMap = l9f.R;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (i21.a) {
                            xc4.b("local transcription of msg_id=" + n57Var.j1() + ": unknown language, no words");
                        }
                        a9c a9cVar = n57Var.k;
                        a9cVar.voiceTranscription = "";
                        a9cVar.voiceTranscriptionWords = null;
                        a9cVar.voiceTranscriptionLocal = true;
                        a9cVar.voiceTranscriptionFinal = true;
                        a9cVar.voiceTranscriptionOpen = true;
                        a9cVar.voiceTranscriptionId = 0L;
                        l9f.u(n57Var);
                        jq7 f = jq7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(jq7.C1, n57Var, null, null, bool, bool);
                        break;
                    }
                } else if (vm3Var != null) {
                    vm3Var.close();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = this.b;
                vm3 vm3Var2 = this.c;
                qg2 qg2Var2 = this.d;
                wm3 wm3Var2 = this.e;
                j9f j9fVar2 = this.f;
                boolean[] zArr2 = this.h;
                try {
                    DictationAsr.G0(arrayList2, vm3Var2, qg2Var2, wm3Var2, j9fVar2, zArr2, true);
                    break;
                } catch (Throwable th) {
                    xc4.e("Dictation: tinyasr: transcription failed", th);
                    if (vm3Var2 != null) {
                        vm3Var2.close();
                    }
                    pm.h3(new mm3(zArr2, j9fVar2, (byte) 3));
                }
        }
    }

    public /* synthetic */ nm3(boolean[] zArr, vm3 vm3Var, qg2 qg2Var, j9f j9fVar, ArrayList arrayList, wm3 wm3Var) {
        this.h = zArr;
        this.c = vm3Var;
        this.d = qg2Var;
        this.f = j9fVar;
        this.b = arrayList;
        this.e = wm3Var;
    }
}

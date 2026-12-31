// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v12 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c22 b;
    public final /* synthetic */ gg7 c;
    public final /* synthetic */ int d;

    public /* synthetic */ v12(c22 c22Var, gg7 gg7Var, int i, byte b) {
        this.a = b;
        this.b = c22Var;
        this.c = gg7Var;
        this.d = i;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        gg7 gg7Var = this.c;
        c22 c22Var = this.b;
        switch (b) {
            case 0:
                kld kldVar = (kld) obj;
                c22Var.s0 = -1;
                c22Var.B0 = false;
                if (kldVar != null) {
                    gg7Var.o4(kldVar.users, false);
                    ArrayList<pmb> arrayList = kldVar.results;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        pmb pmbVar = arrayList.get(i2);
                        i2++;
                        pmb pmbVar2 = pmbVar;
                        if (pmbVar2 instanceof qmb) {
                            qmb qmbVar = (qmb) pmbVar2;
                            if (qmbVar.document != null) {
                                thc thcVar = new thc();
                                thcVar.out = true;
                                int i3 = c22Var.A0;
                                c22Var.A0 = i3 - 1;
                                thcVar.id = i3;
                                thcVar.peer_id = new wnc();
                                wnc wncVar = new wnc();
                                thcVar.from_id = wncVar;
                                bnc bncVar = thcVar.peer_id;
                                long e = zhf.h(i).e();
                                wncVar.user_id = e;
                                bncVar.user_id = e;
                                thcVar.date = (int) (System.currentTimeMillis() / 1000);
                                thcVar.message = "";
                                rfc rfcVar = new rfc();
                                thcVar.media = rfcVar;
                                rfcVar.flags |= 3;
                                rfcVar.document = qmbVar.document;
                                thcVar.flags |= 768;
                                vr6 vr6Var = new vr6();
                                z77 z77Var = new z77(i, thcVar, false, true);
                                vr6Var.e = z77Var;
                                TLRPC.Document I0 = z77Var.I0();
                                if (I0 != null) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= I0.attributes.size()) {
                                            tL_documentAttributeAudio = null;
                                        } else if (I0.attributes.get(i4) instanceof TLRPC.TL_documentAttributeAudio) {
                                            tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) I0.attributes.get(i4);
                                        } else {
                                            i4++;
                                        }
                                    }
                                    if (tL_documentAttributeAudio != null) {
                                        vr6Var.a = tL_documentAttributeAudio.performer;
                                        vr6Var.b = tL_documentAttributeAudio.title;
                                        vr6Var.c = (int) tL_documentAttributeAudio.duration;
                                        c22Var.e0.add(vr6Var);
                                    }
                                }
                            }
                        }
                    }
                    c22Var.z0 = kldVar.next_offset;
                    c22Var.v0 = !TextUtils.isEmpty(r13);
                    c22Var.g0();
                    break;
                }
                break;
            default:
                pnd pndVar = (pnd) obj;
                ArrayList arrayList2 = c22Var.d0;
                c22Var.m0 = -1;
                c22Var.o0 = false;
                if (pndVar != null) {
                    gg7Var.o4(pndVar.users, false);
                    gg7Var.h4(pndVar.chats, false);
                    ArrayList<fac> arrayList3 = pndVar.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        fac facVar = arrayList3.get(i5);
                        i5++;
                        vr6 vr6Var2 = new vr6();
                        z77 z77Var2 = new z77(i, facVar, false, true);
                        vr6Var2.e = z77Var2;
                        TLRPC.Document I02 = z77Var2.I0();
                        if (I02 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= I02.attributes.size()) {
                                    tL_documentAttributeAudio2 = null;
                                } else if (I02.attributes.get(i6) instanceof TLRPC.TL_documentAttributeAudio) {
                                    tL_documentAttributeAudio2 = (TLRPC.TL_documentAttributeAudio) I02.attributes.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (tL_documentAttributeAudio2 != null) {
                                vr6Var2.a = tL_documentAttributeAudio2.performer;
                                vr6Var2.b = tL_documentAttributeAudio2.title;
                                vr6Var2.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(vr6Var2);
                            }
                        }
                    }
                    int i7 = pndVar.next_rate;
                    c22Var.q0 = i7;
                    if (i7 != 0 || (pndVar.count > 0 && arrayList2.size() < pndVar.count)) {
                        z = true;
                    }
                    c22Var.r0 = z;
                    c22Var.g0();
                    break;
                }
                break;
        }
    }
}

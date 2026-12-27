// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class esb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lsb b;

    public /* synthetic */ esb(lsb lsbVar, byte b) {
        this.a = b;
        this.b = lsbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        osb osbVar;
        byte b = this.a;
        lsb lsbVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                HashMap hashMap = lsbVar.d;
                dv6 dv6Var = lsbVar.b;
                ArrayList arrayList = lsbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    dv6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        dv6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                lsbVar.d0.C1.clear();
                lsbVar.y.d.a();
                lsbVar.g(true);
                lsbVar.f(true);
                break;
            case 1:
                HashMap hashMap2 = lsbVar.d;
                ArrayList arrayList3 = lsbVar.c;
                qsb qsbVar = lsbVar.d0;
                y71 y71Var = lsbVar.w;
                if (!y71Var.U) {
                    int i3 = qsb.W1;
                    int i4 = qsbVar.a;
                    HashMap hashMap3 = qsbVar.n1;
                    ArrayList arrayList4 = qsbVar.m1;
                    HashMap hashMap4 = qsbVar.r1;
                    ArrayList arrayList5 = qsbVar.q1;
                    wp7 w1 = wp7.w1(i4);
                    int i5 = lsbVar.a;
                    if (i5 == 5) {
                        dsb dsbVar = qsbVar.O1;
                        if (dsbVar != null) {
                            dsbVar.a(arrayList3);
                        }
                        qsbVar.dismiss();
                        break;
                    } else if (i5 == 1) {
                        szc szcVar = new szc();
                        szcVar.id = new ArrayList<>();
                        szcVar.id.addAll(arrayList3);
                        y71Var.setLoading(true);
                        ConnectionsManager.getInstance(qsbVar.a).sendRequest(szcVar, new z2b(lsbVar, w1, (byte) 14));
                        break;
                    } else {
                        byte b3 = 2;
                        if (i5 == 0) {
                            int i6 = qsbVar.G1;
                            if (i6 == 3) {
                                osbVar = new osb(qsbVar.G1, qsbVar.a, new ArrayList(qsb.I0(arrayList5, hashMap4)));
                                ArrayList arrayList6 = osbVar.c;
                                arrayList6.clear();
                                arrayList6.addAll(arrayList5);
                                HashMap hashMap5 = osbVar.d;
                                hashMap5.clear();
                                hashMap5.putAll(hashMap4);
                            } else if (i6 == 2) {
                                osbVar = new osb(i6, qsbVar.a, qsbVar.p1);
                            } else if (i6 == 4) {
                                osbVar = new osb(qsbVar.G1, qsbVar.a, new ArrayList(qsb.I0(arrayList4, hashMap3)));
                                ArrayList arrayList7 = osbVar.c;
                                arrayList7.clear();
                                arrayList7.addAll(arrayList4);
                                HashMap hashMap6 = osbVar.d;
                                hashMap6.clear();
                                hashMap6.putAll(hashMap3);
                            } else {
                                osbVar = new osb(i6, qsbVar.a, (ArrayList) null);
                            }
                            qsbVar.C0(osbVar, new tl8(qsbVar, (byte) 1), false);
                            break;
                        } else if (i5 == 2) {
                            if (qsbVar.S1) {
                                qsbVar.B0();
                                qsbVar.C0(new osb(2, qsbVar.a, arrayList3), new tl8(qsbVar, (byte) 1), false);
                                break;
                            } else {
                                qsbVar.B0();
                                qsbVar.k1.E(0);
                                break;
                            }
                        } else if (i5 == 3) {
                            if (qsbVar.S1) {
                                HashSet I0 = qsb.I0(arrayList3, hashMap2);
                                if (!I0.isEmpty()) {
                                    qsbVar.B0();
                                    osb osbVar2 = new osb(3, qsbVar.a, new ArrayList(I0));
                                    ArrayList arrayList8 = osbVar2.c;
                                    arrayList8.clear();
                                    arrayList8.addAll(arrayList3);
                                    HashMap hashMap7 = osbVar2.d;
                                    hashMap7.clear();
                                    hashMap7.putAll(hashMap2);
                                    qsbVar.C0(osbVar2, new csb(lsbVar, b2), false);
                                    break;
                                }
                            } else if (!qsb.I0(arrayList3, hashMap2).isEmpty()) {
                                qsbVar.G1 = 3;
                                qsbVar.B0();
                                qsbVar.k1.E(0);
                                break;
                            }
                        } else if (i5 == 6) {
                            HashSet I02 = qsb.I0(arrayList3, hashMap2);
                            y71Var.setLoading(true);
                            nob S1 = wp7.w1(qsbVar.a).S1();
                            csb csbVar = new csb(lsbVar, b3);
                            int i7 = S1.a;
                            h0d h0dVar = new h0d();
                            h0dVar.id = new ArrayList<>();
                            h0dVar.my_stories_from = true;
                            HashSet hashSet = S1.L;
                            h0dVar.limit = hashSet.size();
                            int size3 = S1.N - hashSet.size();
                            S1.N = size3;
                            if (size3 < 0) {
                                S1.N = 0;
                            }
                            hashSet.clear();
                            Iterator it = I02.iterator();
                            while (it.hasNext()) {
                                Long l = (Long) it.next();
                                TLRPC.InputPeer n1 = wp7.w1(i7).n1(l.longValue());
                                if (!(n1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                    hashSet.add(l);
                                    h0dVar.id.add(n1);
                                }
                            }
                            S1.N = hashSet.size() + S1.N;
                            h0dVar.limit = Math.max(h0dVar.limit, hashSet.size());
                            ConnectionsManager.getInstance(i7).sendRequest(h0dVar, new sia(csbVar, (byte) 8));
                            break;
                        } else {
                            qsbVar.G1 = i5;
                            qsbVar.B0();
                            qsbVar.k1.E(0);
                            break;
                        }
                    }
                }
                break;
            default:
                qsb qsbVar2 = lsbVar.d0;
                if (qsbVar2.H1) {
                    qsbVar2.F1 = 5;
                    qsbVar2.k1.E(1);
                    break;
                } else {
                    qsb qsbVar3 = new qsb(lsbVar.getContext(), qsbVar2.K0);
                    qsbVar3.O1 = new dsb(lsbVar, b2);
                    qsbVar3.J1 = qsbVar2.J1;
                    qsbVar3.show();
                    break;
                }
        }
    }
}

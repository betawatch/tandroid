// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ojb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vjb b;

    public /* synthetic */ ojb(vjb vjbVar, byte b) {
        this.a = b;
        this.b = vjbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zjb zjbVar;
        byte b = this.a;
        vjb vjbVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                HashMap hashMap = vjbVar.d;
                uo6 uo6Var = vjbVar.b;
                ArrayList arrayList = vjbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    uo6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        uo6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                vjbVar.a0.z1.clear();
                vjbVar.y.d.a();
                vjbVar.g(true);
                vjbVar.f(true);
                break;
            case 1:
                HashMap hashMap2 = vjbVar.d;
                ArrayList arrayList3 = vjbVar.c;
                bkb bkbVar = vjbVar.a0;
                o61 o61Var = vjbVar.w;
                if (!o61Var.R) {
                    int i3 = bkb.T1;
                    int i4 = bkbVar.a;
                    HashMap hashMap3 = bkbVar.k1;
                    ArrayList arrayList4 = bkbVar.j1;
                    HashMap hashMap4 = bkbVar.o1;
                    ArrayList arrayList5 = bkbVar.n1;
                    mj7 s1 = mj7.s1(i4);
                    int i5 = vjbVar.a;
                    if (i5 == 5) {
                        njb njbVar = bkbVar.L1;
                        if (njbVar != null) {
                            njbVar.a(arrayList3);
                        }
                        bkbVar.dismiss();
                        break;
                    } else {
                        byte b3 = 10;
                        if (i5 == 1) {
                            TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                            tL_editCloseFriends.id.addAll(arrayList3);
                            o61Var.setLoading(true);
                            ConnectionsManager.getInstance(bkbVar.a).sendRequest(tL_editCloseFriends, new u2b(vjbVar, s1, b3));
                            break;
                        } else {
                            byte b4 = 2;
                            if (i5 == 0) {
                                int i6 = bkbVar.D1;
                                if (i6 == 3) {
                                    zjbVar = new zjb(bkbVar.D1, bkbVar.a, new ArrayList(bkb.H0(arrayList5, hashMap4)));
                                    ArrayList arrayList6 = zjbVar.c;
                                    arrayList6.clear();
                                    arrayList6.addAll(arrayList5);
                                    HashMap hashMap5 = zjbVar.d;
                                    hashMap5.clear();
                                    hashMap5.putAll(hashMap4);
                                } else if (i6 == 2) {
                                    zjbVar = new zjb(i6, bkbVar.a, bkbVar.m1);
                                } else if (i6 == 4) {
                                    zjbVar = new zjb(bkbVar.D1, bkbVar.a, new ArrayList(bkb.H0(arrayList4, hashMap3)));
                                    ArrayList arrayList7 = zjbVar.c;
                                    arrayList7.clear();
                                    arrayList7.addAll(arrayList4);
                                    HashMap hashMap6 = zjbVar.d;
                                    hashMap6.clear();
                                    hashMap6.putAll(hashMap3);
                                } else {
                                    zjbVar = new zjb(i6, bkbVar.a, (ArrayList) null);
                                }
                                bkbVar.B0(zjbVar, new te8(bkbVar, (byte) 1), false);
                                break;
                            } else if (i5 == 2) {
                                if (bkbVar.P1) {
                                    bkbVar.A0();
                                    bkbVar.B0(new zjb(2, bkbVar.a, arrayList3), new te8(bkbVar, (byte) 1), false);
                                    break;
                                } else {
                                    bkbVar.A0();
                                    bkbVar.h1.E(0);
                                    break;
                                }
                            } else if (i5 == 3) {
                                if (bkbVar.P1) {
                                    HashSet H0 = bkb.H0(arrayList3, hashMap2);
                                    if (!H0.isEmpty()) {
                                        bkbVar.A0();
                                        zjb zjbVar2 = new zjb(3, bkbVar.a, new ArrayList(H0));
                                        ArrayList arrayList8 = zjbVar2.c;
                                        arrayList8.clear();
                                        arrayList8.addAll(arrayList3);
                                        HashMap hashMap7 = zjbVar2.d;
                                        hashMap7.clear();
                                        hashMap7.putAll(hashMap2);
                                        bkbVar.B0(zjbVar2, new mjb(vjbVar, b2), false);
                                        break;
                                    }
                                } else if (!bkb.H0(arrayList3, hashMap2).isEmpty()) {
                                    bkbVar.D1 = 3;
                                    bkbVar.A0();
                                    bkbVar.h1.E(0);
                                    break;
                                }
                            } else if (i5 == 6) {
                                HashSet H02 = bkb.H0(arrayList3, hashMap2);
                                o61Var.setLoading(true);
                                cgb O1 = mj7.s1(bkbVar.a).O1();
                                mjb mjbVar = new mjb(vjbVar, b4);
                                int i7 = O1.a;
                                TLRPC.TL_contacts_setBlocked tL_contacts_setBlocked = new TLRPC.TL_contacts_setBlocked();
                                tL_contacts_setBlocked.my_stories_from = true;
                                HashSet hashSet = O1.L;
                                tL_contacts_setBlocked.limit = hashSet.size();
                                int size3 = O1.N - hashSet.size();
                                O1.N = size3;
                                if (size3 < 0) {
                                    O1.N = 0;
                                }
                                hashSet.clear();
                                Iterator it = H02.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    TLRPC.InputPeer j1 = mj7.s1(i7).j1(l.longValue());
                                    if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                        hashSet.add(l);
                                        tL_contacts_setBlocked.id.add(j1);
                                    }
                                }
                                O1.N = hashSet.size() + O1.N;
                                tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                                ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new vv9(mjbVar, b3));
                                break;
                            } else {
                                bkbVar.D1 = i5;
                                bkbVar.A0();
                                bkbVar.h1.E(0);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                bkb bkbVar2 = vjbVar.a0;
                if (bkbVar2.E1) {
                    bkbVar2.C1 = 5;
                    bkbVar2.h1.E(1);
                    break;
                } else {
                    bkb bkbVar3 = new bkb(vjbVar.getContext(), bkbVar2.H0);
                    bkbVar3.L1 = new njb(vjbVar, b2);
                    bkbVar3.G1 = bkbVar2.G1;
                    bkbVar3.show();
                    break;
                }
        }
    }
}

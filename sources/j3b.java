// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class j3b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n3b b;

    public /* synthetic */ j3b(n3b n3bVar, byte b) {
        this.a = b;
        this.b = n3bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b;
        rq6 rq6Var;
        int i;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        int i4;
        int i5;
        ArrayList arrayList;
        int i6;
        switch (this.a) {
            case 0:
                n3b n3bVar = this.b;
                long j = n3bVar.N;
                String str = n3bVar.f;
                boolean z3 = n3bVar.b;
                s5b s5bVar = n3bVar.c;
                int i7 = n3bVar.Q.a;
                byte b2 = 1;
                h7b h7bVar = null;
                if (tLObject instanceof k8d) {
                    n3bVar.M = false;
                    k8d k8dVar = (k8d) tLObject;
                    if (s5bVar.b0) {
                        rd7.w1(i7).d4(k8dVar, false);
                        pm.h3(new k3b(n3bVar, b2));
                        break;
                    } else {
                        int i8 = 0;
                        int i9 = 0;
                        i0d i0dVar = null;
                        while (i8 < k8dVar.updates.size()) {
                            if (k8dVar.updates.get(i8) instanceof q7d) {
                                i0d i0dVar2 = ((q7d) k8dVar.updates.get(i8)).story;
                                i0dVar2.attachPath = n3bVar.e;
                                i0dVar2.firstFramePath = str;
                                i0dVar2.justUploaded = !z3;
                                int i10 = i0dVar2.id;
                                if (i0dVar == null) {
                                    i0dVar = i0dVar2;
                                } else {
                                    i0dVar.media = i0dVar2.media;
                                }
                                i9 = i10;
                            }
                            if (k8dVar.updates.get(i8) instanceof s7d) {
                                s7d s7dVar = (s7d) k8dVar.updates.get(i8);
                                if (i0dVar == null) {
                                    i0dVar = new k0d();
                                    int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                                    i0dVar.date = currentTime;
                                    int i11 = s5bVar.I0;
                                    if (i11 == Integer.MAX_VALUE) {
                                        i11 = 86400;
                                    }
                                    i0dVar.expire_date = currentTime + i11;
                                    i0dVar.parsedPrivacy = h7bVar;
                                    ArrayList arrayList2 = s5bVar.F0;
                                    ArrayList<hpc> arrayList3 = new ArrayList<>();
                                    int i12 = 0;
                                    while (i12 < arrayList2.size()) {
                                        j3c j3cVar = (j3c) arrayList2.get(i12);
                                        int i13 = i8;
                                        if (j3cVar != null) {
                                            if (j3cVar instanceof k3c) {
                                                arrayList3.add(new ipc());
                                            } else if (j3cVar instanceof n3c) {
                                                arrayList3.add(new lpc());
                                            } else if (j3cVar instanceof o3c) {
                                                arrayList3.add(new mpc());
                                            } else {
                                                if (j3cVar instanceof r3c) {
                                                    r3c r3cVar = (r3c) j3cVar;
                                                    tpc tpcVar = new tpc();
                                                    z2 = z3;
                                                    i4 = i9;
                                                    int i14 = 0;
                                                    while (i14 < r3cVar.users.size()) {
                                                        i14 = zlg.f(i14, 1, r3cVar.users.get(i14).user_id, tpcVar.users);
                                                        i7 = i7;
                                                        arrayList2 = arrayList2;
                                                        i12 = i12;
                                                    }
                                                    i5 = i7;
                                                    arrayList = arrayList2;
                                                    i6 = i12;
                                                    arrayList3.add(tpcVar);
                                                } else {
                                                    z2 = z3;
                                                    i4 = i9;
                                                    i5 = i7;
                                                    arrayList = arrayList2;
                                                    i6 = i12;
                                                    if (j3cVar instanceof p3c) {
                                                        p3c p3cVar = (p3c) j3cVar;
                                                        opc opcVar = new opc();
                                                        for (int i15 = 0; i15 < p3cVar.users.size(); i15 = zlg.f(i15, 1, p3cVar.users.get(i15).user_id, opcVar.users)) {
                                                        }
                                                        arrayList3.add(opcVar);
                                                    }
                                                }
                                                i12 = i6 + 1;
                                                i8 = i13;
                                                z3 = z2;
                                                i9 = i4;
                                                i7 = i5;
                                                arrayList2 = arrayList;
                                            }
                                        }
                                        z2 = z3;
                                        i4 = i9;
                                        i5 = i7;
                                        arrayList = arrayList2;
                                        i6 = i12;
                                        i12 = i6 + 1;
                                        i8 = i13;
                                        z3 = z2;
                                        i9 = i4;
                                        i7 = i5;
                                        arrayList2 = arrayList;
                                    }
                                    i = i8;
                                    z = z3;
                                    i2 = i9;
                                    i3 = i7;
                                    i0dVar.privacy = arrayList3;
                                    i0dVar.pinned = s5bVar.I0 == Integer.MAX_VALUE;
                                    i0dVar.dialogId = yhf.h(i3).n;
                                    i0dVar.attachPath = n3bVar.e;
                                    i0dVar.firstFramePath = str;
                                    i0dVar.id = s7dVar.id;
                                    i0dVar.justUploaded = !z;
                                    i8 = i + 1;
                                    z3 = z;
                                    i9 = i2;
                                    i7 = i3;
                                    h7bVar = null;
                                }
                            }
                            i = i8;
                            z = z3;
                            i2 = i9;
                            i3 = i7;
                            i8 = i + 1;
                            z3 = z;
                            i9 = i2;
                            i7 = i3;
                            h7bVar = null;
                        }
                        boolean z4 = z3;
                        int i16 = i7;
                        if (n3bVar.w) {
                            jme jmeVar = new jme();
                            jmeVar.peer = rd7.w1(i16).n1(j);
                            jmeVar.id.add(Integer.valueOf(i9));
                            ConnectionsManager.getInstance(i16).sendRequest(jmeVar, new j3b(n3bVar, (byte) 1));
                        } else {
                            if ((i9 == 0 || z4) && i0dVar != null) {
                                q7d q7dVar = new q7d();
                                q7dVar.peer = rd7.w1(i16).C1(j);
                                q7dVar.story = i0dVar;
                                pm.h3(new l3b(n3bVar, q7dVar, (byte) 0));
                            }
                            if (kdi.a(i0dVar) != null && i0dVar.attachPath != null) {
                                if (kdi.a(i0dVar).document != null) {
                                    sc4.I(i16).h0(i0dVar.attachPath, kdi.a(i0dVar).document);
                                } else if (kdi.a(i0dVar).photo != null) {
                                    sc4.I(i16).h0(i0dVar.attachPath, sc4.y(kdi.a(i0dVar).photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false));
                                }
                            }
                            pm.h3(new ft9((Object) n3bVar, j, (Object) i0dVar, (byte) 7));
                            rd7.w1(i16).c4(k8dVar.updates, k8dVar.users, k8dVar.chats, false, k8dVar.date);
                        }
                    }
                } else if (tLObject instanceof nhb) {
                    n3bVar.P = (nhb) tLObject;
                } else if (bvbVar != null && ud4.r(bvbVar.text) && s5bVar.c0 != null && (rq6Var = s5bVar.d0) != null) {
                    rq6Var.a(new m3b(n3bVar, (byte) 0));
                    s5bVar.d0 = null;
                    break;
                } else if (bvbVar != null && !z3) {
                    b = 1;
                    pm.h3(new l3b(n3bVar, bvbVar, b));
                    pm.h3(new k3b(n3bVar, b));
                    break;
                }
                b = 1;
                pm.h3(new k3b(n3bVar, b));
                break;
            default:
                pm.h3(new s2b(this.b.Q, (byte) 2));
                break;
        }
    }
}

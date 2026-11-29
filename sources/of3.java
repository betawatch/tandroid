// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of3 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf3 b;

    public /* synthetic */ of3(vf3 vf3Var, byte b) {
        this.a = b;
        this.b = vf3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // kfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        vf3 vf3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ncc nccVar = (ncc) obj2;
                uf3 uf3Var = vf3Var.e2;
                uf3 uf3Var2 = vf3Var.g2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = vf3Var.r2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = vf3Var.q2;
                if (vf3Var.W1 != null) {
                    arrayList.add(ebc.D(hm.L(12.0f)));
                    arrayList.add(ebc.u(nd6.M0(2131751526, null)));
                    vf3Var.a1(arrayList, vf3Var.d2);
                    byte b3 = 0;
                    if (vf3Var.u2) {
                        uf3Var.i();
                        int i = (vf3Var.x2 ? 1 : 0) + (vf3Var.y2 ? 1 : 0);
                        String str = uf3Var.b;
                        Locale locale = Locale.US;
                        ebc A = ebc.A(i + "/2", str, 100);
                        A.L(i == 2);
                        A.f = vf3Var.w2;
                        A.E = new sf3(vf3Var, nccVar, b3);
                        arrayList.add(A);
                        if (!vf3Var.w2) {
                            ebc z = ebc.z(101, nd6.M0(2131745754, null));
                            z.L(vf3Var.x2);
                            z.i = 1;
                            arrayList.add(z);
                            ebc z2 = ebc.z(op7.m1, nd6.M0(2131745753, null));
                            z2.L(vf3Var.y2);
                            z2.i = 1;
                            arrayList.add(z2);
                        }
                    } else {
                        vf3Var.a1(arrayList, uf3Var);
                        vf3Var.a1(arrayList, vf3Var.f2);
                    }
                    vf3Var.a1(arrayList, uf3Var2);
                    if (!vf3Var.c2 && uf3Var2.e()) {
                        if (vf3Var.b2) {
                            arrayList.add(ebc.C(null));
                            if (uf3Var2.d()) {
                                String G = nd6.G(uf3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                ebc ebcVar = new ebc(42);
                                ebcVar.d = 0;
                                ebcVar.p = G;
                                arrayList.add(ebcVar);
                            } else {
                                String M0 = nd6.M0(2131743346, null);
                                ebc ebcVar2 = new ebc(42);
                                ebcVar2.d = 0;
                                ebcVar2.p = M0;
                                arrayList.add(ebcVar2);
                            }
                            ebc F = ebc.F(0, nd6.M0(2131743314, null));
                            F.L((tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                            F.u = tL_chatBannedRights2.send_plain;
                            arrayList.add(F);
                            int i2 = (tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? 0 : 1;
                            if (!tL_chatBannedRights.send_videos && !tL_chatBannedRights2.send_videos) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_stickers && !tL_chatBannedRights2.send_stickers) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_audios && !tL_chatBannedRights2.send_audios) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_docs && !tL_chatBannedRights2.send_docs) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_voices && !tL_chatBannedRights2.send_voices) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_roundvideos && !tL_chatBannedRights2.send_roundvideos) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.embed_links && !tL_chatBannedRights2.embed_links && !tL_chatBannedRights.send_plain && !tL_chatBannedRights2.send_plain) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_polls && !tL_chatBannedRights2.send_polls) {
                                i2++;
                            }
                            if (!tL_chatBannedRights.send_reactions && !tL_chatBannedRights2.send_reactions) {
                                i2++;
                            }
                            String M02 = nd6.M0(2131743313, null);
                            Locale locale2 = Locale.US;
                            ebc o = ebc.o(1, M02, i2 + "/10");
                            o.L(i2 > 0);
                            o.u = vf3Var.Z0();
                            o.f = vf3Var.t2;
                            o.E = new af((Object) vf3Var, i2, (Object) nccVar, (byte) 6);
                            arrayList.add(o);
                            if (!vf3Var.t2) {
                                ebc z3 = ebc.z(6, nd6.M0(2131745303, null));
                                z3.L((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                z3.u = tL_chatBannedRights2.send_photos;
                                z3.i = 1;
                                arrayList.add(z3);
                                ebc z4 = ebc.z(7, nd6.M0(2131745300, null));
                                z4.L((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                z4.u = tL_chatBannedRights2.send_videos;
                                z4.i = 1;
                                arrayList.add(z4);
                                ebc z5 = ebc.z(8, nd6.M0(2131745305, null));
                                z5.L((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                z5.u = tL_chatBannedRights2.send_docs;
                                z5.i = 1;
                                arrayList.add(z5);
                                ebc z6 = ebc.z(9, nd6.M0(2131745304, null));
                                z6.L((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                z6.u = tL_chatBannedRights2.send_audios;
                                z6.i = 1;
                                arrayList.add(z6);
                                ebc z7 = ebc.z(10, nd6.M0(2131745299, null));
                                z7.L((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                z7.u = tL_chatBannedRights2.send_voices;
                                z7.i = 1;
                                arrayList.add(z7);
                                ebc z8 = ebc.z(11, nd6.M0(2131745302, null));
                                z8.L((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                z8.u = tL_chatBannedRights2.send_roundvideos;
                                z8.i = 1;
                                arrayList.add(z8);
                                ebc z9 = ebc.z(12, nd6.M0(2131745301, null));
                                z9.L((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                z9.u = tL_chatBannedRights2.send_stickers;
                                z9.i = 1;
                                arrayList.add(z9);
                                ebc z10 = ebc.z(13, nd6.M0(2131745298, null));
                                z10.L((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                z10.u = tL_chatBannedRights2.send_polls;
                                z10.i = 1;
                                arrayList.add(z10);
                                ebc z11 = ebc.z(14, nd6.M0(2131743335, null));
                                z11.L((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                z11.u = tL_chatBannedRights2.embed_links;
                                z11.i = 1;
                                arrayList.add(z11);
                                ebc z12 = ebc.z(15, nd6.M0(2131743310, null));
                                z12.L((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                z12.u = tL_chatBannedRights2.send_reactions;
                                z12.i = 1;
                                arrayList.add(z12);
                            }
                            ebc F2 = ebc.F(2, nd6.M0(2131743334, null));
                            F2.L((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            F2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(F2);
                            ebc F3 = ebc.F(3, nd6.M0(2131743315, null));
                            F3.L((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            F3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(F3);
                            ebc F4 = ebc.F(4, nd6.M0(2131743339, null));
                            F4.L((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            F4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(F4);
                            if (vf3Var.V1) {
                                ebc F5 = ebc.F(5, nd6.M0(2131751633, null));
                                F5.L((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                F5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(F5);
                            }
                        }
                        if (vf3Var.j2) {
                            boolean d = uf3Var2.d();
                            boolean z13 = vf3Var.b2;
                            String M03 = nd6.M0(!d ? z13 ? 2131751412 : 2131751410 : z13 ? 2131751411 : 2131751409, null);
                            ebc ebcVar3 = new ebc(38);
                            ebcVar3.d = 1;
                            ebcVar3.p = M03;
                            ebcVar3.f = !vf3Var.b2;
                            ebcVar3.r = true;
                            arrayList.add(ebcVar3);
                            objArr = false;
                            if (vf3Var.l2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(ebc.D(hm.L(12.0f)));
                                }
                                String M04 = nd6.M0(2131751896, null);
                                ebc ebcVar4 = new ebc(39);
                                ebcVar4.d = op7.n1;
                                ebcVar4.m = M04;
                                ebcVar4.A = 0;
                                ebcVar4.L(vf3Var.k2);
                                arrayList.add(ebcVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = vf3Var.m2;
                                arrayList.add(ebc.B(op7.o1, hm.D2(hm.N2(nd6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new pf3(vf3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (vf3Var.l2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    vf3Var.m2 = participantJoinedChats2;
                    vf3Var.S1.O(true);
                    break;
                }
                break;
        }
    }
}

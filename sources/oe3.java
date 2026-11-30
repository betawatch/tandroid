// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe3 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve3 b;

    public /* synthetic */ oe3(ve3 ve3Var, byte b) {
        this.a = b;
        this.b = ve3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // zec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        ve3 ve3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ccc cccVar = (ccc) obj2;
                ue3 ue3Var = ve3Var.e2;
                ue3 ue3Var2 = ve3Var.g2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = ve3Var.r2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = ve3Var.q2;
                if (ve3Var.W1 != null) {
                    arrayList.add(tac.D(gl.M(12.0f)));
                    arrayList.add(tac.u(sc6.M0(2131751550, null)));
                    ve3Var.a1(arrayList, ve3Var.d2);
                    byte b3 = 0;
                    if (ve3Var.u2) {
                        ue3Var.i();
                        int i = (ve3Var.x2 ? 1 : 0) + (ve3Var.y2 ? 1 : 0);
                        String str = ue3Var.b;
                        Locale locale = Locale.US;
                        tac A = tac.A(i + "/2", str, 100);
                        A.L(i == 2);
                        A.f = ve3Var.w2;
                        A.E = new se3(ve3Var, cccVar, b3);
                        arrayList.add(A);
                        if (!ve3Var.w2) {
                            tac z = tac.z(101, sc6.M0(2131745778, null));
                            z.L(ve3Var.x2);
                            z.i = 1;
                            arrayList.add(z);
                            tac z2 = tac.z(ep7.m1, sc6.M0(2131745777, null));
                            z2.L(ve3Var.y2);
                            z2.i = 1;
                            arrayList.add(z2);
                        }
                    } else {
                        ve3Var.a1(arrayList, ue3Var);
                        ve3Var.a1(arrayList, ve3Var.f2);
                    }
                    ve3Var.a1(arrayList, ue3Var2);
                    if (!ve3Var.c2 && ue3Var2.e()) {
                        if (ve3Var.b2) {
                            arrayList.add(tac.C(null));
                            if (ue3Var2.d()) {
                                String G = sc6.G(ue3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                tac tacVar = new tac(42);
                                tacVar.d = 0;
                                tacVar.p = G;
                                arrayList.add(tacVar);
                            } else {
                                String M0 = sc6.M0(2131743370, null);
                                tac tacVar2 = new tac(42);
                                tacVar2.d = 0;
                                tacVar2.p = M0;
                                arrayList.add(tacVar2);
                            }
                            tac F = tac.F(0, sc6.M0(2131743338, null));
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
                            String M02 = sc6.M0(2131743337, null);
                            Locale locale2 = Locale.US;
                            tac o = tac.o(1, M02, i2 + "/10");
                            o.L(i2 > 0);
                            o.u = ve3Var.Z0();
                            o.f = ve3Var.t2;
                            o.E = new zd((Object) ve3Var, i2, (Object) cccVar, (byte) 6);
                            arrayList.add(o);
                            if (!ve3Var.t2) {
                                tac z3 = tac.z(6, sc6.M0(2131745327, null));
                                z3.L((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                z3.u = tL_chatBannedRights2.send_photos;
                                z3.i = 1;
                                arrayList.add(z3);
                                tac z4 = tac.z(7, sc6.M0(2131745324, null));
                                z4.L((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                z4.u = tL_chatBannedRights2.send_videos;
                                z4.i = 1;
                                arrayList.add(z4);
                                tac z5 = tac.z(8, sc6.M0(2131745329, null));
                                z5.L((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                z5.u = tL_chatBannedRights2.send_docs;
                                z5.i = 1;
                                arrayList.add(z5);
                                tac z6 = tac.z(9, sc6.M0(2131745328, null));
                                z6.L((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                z6.u = tL_chatBannedRights2.send_audios;
                                z6.i = 1;
                                arrayList.add(z6);
                                tac z7 = tac.z(10, sc6.M0(2131745323, null));
                                z7.L((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                z7.u = tL_chatBannedRights2.send_voices;
                                z7.i = 1;
                                arrayList.add(z7);
                                tac z8 = tac.z(11, sc6.M0(2131745326, null));
                                z8.L((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                z8.u = tL_chatBannedRights2.send_roundvideos;
                                z8.i = 1;
                                arrayList.add(z8);
                                tac z9 = tac.z(12, sc6.M0(2131745325, null));
                                z9.L((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                z9.u = tL_chatBannedRights2.send_stickers;
                                z9.i = 1;
                                arrayList.add(z9);
                                tac z10 = tac.z(13, sc6.M0(2131745322, null));
                                z10.L((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                z10.u = tL_chatBannedRights2.send_polls;
                                z10.i = 1;
                                arrayList.add(z10);
                                tac z11 = tac.z(14, sc6.M0(2131743359, null));
                                z11.L((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                z11.u = tL_chatBannedRights2.embed_links;
                                z11.i = 1;
                                arrayList.add(z11);
                                tac z12 = tac.z(15, sc6.M0(2131743334, null));
                                z12.L((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                z12.u = tL_chatBannedRights2.send_reactions;
                                z12.i = 1;
                                arrayList.add(z12);
                            }
                            tac F2 = tac.F(2, sc6.M0(2131743358, null));
                            F2.L((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            F2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(F2);
                            tac F3 = tac.F(3, sc6.M0(2131743339, null));
                            F3.L((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            F3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(F3);
                            tac F4 = tac.F(4, sc6.M0(2131743363, null));
                            F4.L((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            F4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(F4);
                            if (ve3Var.V1) {
                                tac F5 = tac.F(5, sc6.M0(2131751657, null));
                                F5.L((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                F5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(F5);
                            }
                        }
                        if (ve3Var.j2) {
                            boolean d = ue3Var2.d();
                            boolean z13 = ve3Var.b2;
                            String M03 = sc6.M0(!d ? z13 ? 2131751436 : 2131751434 : z13 ? 2131751435 : 2131751433, null);
                            tac tacVar3 = new tac(38);
                            tacVar3.d = 1;
                            tacVar3.p = M03;
                            tacVar3.f = !ve3Var.b2;
                            tacVar3.r = true;
                            arrayList.add(tacVar3);
                            objArr = false;
                            if (ve3Var.l2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(tac.D(gl.M(12.0f)));
                                }
                                String M04 = sc6.M0(2131751920, null);
                                tac tacVar4 = new tac(39);
                                tacVar4.d = ep7.n1;
                                tacVar4.m = M04;
                                tacVar4.A = 0;
                                tacVar4.L(ve3Var.k2);
                                arrayList.add(tacVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = ve3Var.m2;
                                arrayList.add(tac.B(ep7.o1, gl.E2(gl.O2(sc6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new pe3(ve3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (ve3Var.l2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    ve3Var.m2 = participantJoinedChats2;
                    ve3Var.S1.O(true);
                    break;
                }
                break;
        }
    }
}

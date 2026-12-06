// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg3 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg3 b;

    public /* synthetic */ kg3(rg3 rg3Var, byte b) {
        this.a = b;
        this.b = rg3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        rg3 rg3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                hhc hhcVar = (hhc) obj2;
                qg3 qg3Var = rg3Var.a2;
                qg3 qg3Var2 = rg3Var.c2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = rg3Var.n2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = rg3Var.m2;
                if (rg3Var.S1 != null) {
                    arrayList.add(yfc.E(ul.M(12.0f)));
                    arrayList.add(yfc.v(fg6.M0(2131751551, null)));
                    rg3Var.U0(arrayList, rg3Var.Z1);
                    byte b3 = 0;
                    if (rg3Var.q2) {
                        qg3Var.i();
                        int i = (rg3Var.t2 ? 1 : 0) + (rg3Var.u2 ? 1 : 0);
                        String str = qg3Var.b;
                        Locale locale = Locale.US;
                        yfc B = yfc.B(i + "/2", str, 100);
                        B.M(i == 2);
                        B.f = rg3Var.s2;
                        B.E = new og3(rg3Var, hhcVar, b3);
                        arrayList.add(B);
                        if (!rg3Var.s2) {
                            yfc A = yfc.A(101, fg6.M0(2131745731, null));
                            A.M(rg3Var.t2);
                            A.i = 1;
                            arrayList.add(A);
                            yfc A2 = yfc.A(yt7.m1, fg6.M0(2131745730, null));
                            A2.M(rg3Var.u2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        rg3Var.U0(arrayList, qg3Var);
                        rg3Var.U0(arrayList, rg3Var.b2);
                    }
                    rg3Var.U0(arrayList, qg3Var2);
                    if (!rg3Var.Y1 && qg3Var2.e()) {
                        if (rg3Var.X1) {
                            arrayList.add(yfc.D(null));
                            if (qg3Var2.d()) {
                                String G = fg6.G(qg3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                yfc yfcVar = new yfc(42);
                                yfcVar.d = 0;
                                yfcVar.p = G;
                                arrayList.add(yfcVar);
                            } else {
                                String M0 = fg6.M0(2131743320, null);
                                yfc yfcVar2 = new yfc(42);
                                yfcVar2.d = 0;
                                yfcVar2.p = M0;
                                arrayList.add(yfcVar2);
                            }
                            yfc G2 = yfc.G(0, fg6.M0(2131743288, null));
                            G2.M((tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                            G2.u = tL_chatBannedRights2.send_plain;
                            arrayList.add(G2);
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
                            String M02 = fg6.M0(2131743287, null);
                            Locale locale2 = Locale.US;
                            yfc o = yfc.o(1, M02, i2 + "/10");
                            o.M(i2 > 0);
                            o.u = rg3Var.T0();
                            o.f = rg3Var.p2;
                            o.E = new oe((Object) rg3Var, i2, (Object) hhcVar, (byte) 6);
                            arrayList.add(o);
                            if (!rg3Var.p2) {
                                yfc A3 = yfc.A(6, fg6.M0(2131745280, null));
                                A3.M((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                yfc A4 = yfc.A(7, fg6.M0(2131745277, null));
                                A4.M((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                yfc A5 = yfc.A(8, fg6.M0(2131745282, null));
                                A5.M((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                yfc A6 = yfc.A(9, fg6.M0(2131745281, null));
                                A6.M((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                yfc A7 = yfc.A(10, fg6.M0(2131745276, null));
                                A7.M((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                yfc A8 = yfc.A(11, fg6.M0(2131745279, null));
                                A8.M((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                yfc A9 = yfc.A(12, fg6.M0(2131745278, null));
                                A9.M((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                yfc A10 = yfc.A(13, fg6.M0(2131745275, null));
                                A10.M((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                yfc A11 = yfc.A(14, fg6.M0(2131743309, null));
                                A11.M((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                yfc A12 = yfc.A(15, fg6.M0(2131743284, null));
                                A12.M((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            yfc G3 = yfc.G(2, fg6.M0(2131743308, null));
                            G3.M((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            G3.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(G3);
                            yfc G4 = yfc.G(3, fg6.M0(2131743289, null));
                            G4.M((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            G4.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(G4);
                            yfc G5 = yfc.G(4, fg6.M0(2131743313, null));
                            G5.M((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            G5.u = tL_chatBannedRights2.change_info;
                            arrayList.add(G5);
                            if (rg3Var.R1) {
                                yfc G6 = yfc.G(5, fg6.M0(2131751658, null));
                                G6.M((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                G6.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(G6);
                            }
                        }
                        if (rg3Var.f2) {
                            boolean d = qg3Var2.d();
                            boolean z = rg3Var.X1;
                            String M03 = fg6.M0(!d ? z ? 2131751437 : 2131751435 : z ? 2131751436 : 2131751434, null);
                            yfc yfcVar3 = new yfc(38);
                            yfcVar3.d = 1;
                            yfcVar3.p = M03;
                            yfcVar3.f = !rg3Var.X1;
                            yfcVar3.r = true;
                            arrayList.add(yfcVar3);
                            objArr = false;
                            if (rg3Var.h2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(yfc.E(ul.M(12.0f)));
                                }
                                String M04 = fg6.M0(2131751921, null);
                                yfc yfcVar4 = new yfc(39);
                                yfcVar4.d = yt7.n1;
                                yfcVar4.m = M04;
                                yfcVar4.A = 0;
                                yfcVar4.M(rg3Var.g2);
                                arrayList.add(yfcVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = rg3Var.i2;
                                arrayList.add(yfc.C(yt7.o1, ul.F2(ul.P2(fg6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new lg3(rg3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (rg3Var.h2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    rg3Var.i2 = participantJoinedChats2;
                    rg3Var.O1.O(true);
                    break;
                }
                break;
        }
    }
}

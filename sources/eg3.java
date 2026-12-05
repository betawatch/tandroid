// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg3 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg3 b;

    public /* synthetic */ eg3(lg3 lg3Var, byte b) {
        this.a = b;
        this.b = lg3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // yjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        lg3 lg3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ahc ahcVar = (ahc) obj2;
                kg3 kg3Var = lg3Var.a2;
                kg3 kg3Var2 = lg3Var.c2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = lg3Var.n2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = lg3Var.m2;
                if (lg3Var.S1 != null) {
                    arrayList.add(rfc.E(pl.M(12.0f)));
                    arrayList.add(rfc.v(ag6.M0(2131751550, null)));
                    lg3Var.U0(arrayList, lg3Var.Z1);
                    byte b3 = 0;
                    if (lg3Var.q2) {
                        kg3Var.i();
                        int i = (lg3Var.t2 ? 1 : 0) + (lg3Var.u2 ? 1 : 0);
                        String str = kg3Var.b;
                        Locale locale = Locale.US;
                        rfc B = rfc.B(i + "/2", str, 100);
                        B.M(i == 2);
                        B.f = lg3Var.s2;
                        B.E = new ig3(lg3Var, ahcVar, b3);
                        arrayList.add(B);
                        if (!lg3Var.s2) {
                            rfc A = rfc.A(101, ag6.M0(2131745730, null));
                            A.M(lg3Var.t2);
                            A.i = 1;
                            arrayList.add(A);
                            rfc A2 = rfc.A(rt7.m1, ag6.M0(2131745729, null));
                            A2.M(lg3Var.u2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        lg3Var.U0(arrayList, kg3Var);
                        lg3Var.U0(arrayList, lg3Var.b2);
                    }
                    lg3Var.U0(arrayList, kg3Var2);
                    if (!lg3Var.Y1 && kg3Var2.e()) {
                        if (lg3Var.X1) {
                            arrayList.add(rfc.D(null));
                            if (kg3Var2.d()) {
                                String G = ag6.G(kg3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                rfc rfcVar = new rfc(42);
                                rfcVar.d = 0;
                                rfcVar.p = G;
                                arrayList.add(rfcVar);
                            } else {
                                String M0 = ag6.M0(2131743319, null);
                                rfc rfcVar2 = new rfc(42);
                                rfcVar2.d = 0;
                                rfcVar2.p = M0;
                                arrayList.add(rfcVar2);
                            }
                            rfc G2 = rfc.G(0, ag6.M0(2131743287, null));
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
                            String M02 = ag6.M0(2131743286, null);
                            Locale locale2 = Locale.US;
                            rfc o = rfc.o(1, M02, i2 + "/10");
                            o.M(i2 > 0);
                            o.u = lg3Var.T0();
                            o.f = lg3Var.p2;
                            o.E = new ie((Object) lg3Var, i2, (Object) ahcVar, (byte) 6);
                            arrayList.add(o);
                            if (!lg3Var.p2) {
                                rfc A3 = rfc.A(6, ag6.M0(2131745279, null));
                                A3.M((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                rfc A4 = rfc.A(7, ag6.M0(2131745276, null));
                                A4.M((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                rfc A5 = rfc.A(8, ag6.M0(2131745281, null));
                                A5.M((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                rfc A6 = rfc.A(9, ag6.M0(2131745280, null));
                                A6.M((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                rfc A7 = rfc.A(10, ag6.M0(2131745275, null));
                                A7.M((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                rfc A8 = rfc.A(11, ag6.M0(2131745278, null));
                                A8.M((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                rfc A9 = rfc.A(12, ag6.M0(2131745277, null));
                                A9.M((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                rfc A10 = rfc.A(13, ag6.M0(2131745274, null));
                                A10.M((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                rfc A11 = rfc.A(14, ag6.M0(2131743308, null));
                                A11.M((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                rfc A12 = rfc.A(15, ag6.M0(2131743283, null));
                                A12.M((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            rfc G3 = rfc.G(2, ag6.M0(2131743307, null));
                            G3.M((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            G3.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(G3);
                            rfc G4 = rfc.G(3, ag6.M0(2131743288, null));
                            G4.M((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            G4.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(G4);
                            rfc G5 = rfc.G(4, ag6.M0(2131743312, null));
                            G5.M((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            G5.u = tL_chatBannedRights2.change_info;
                            arrayList.add(G5);
                            if (lg3Var.R1) {
                                rfc G6 = rfc.G(5, ag6.M0(2131751657, null));
                                G6.M((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                G6.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(G6);
                            }
                        }
                        if (lg3Var.f2) {
                            boolean d = kg3Var2.d();
                            boolean z = lg3Var.X1;
                            String M03 = ag6.M0(!d ? z ? 2131751436 : 2131751434 : z ? 2131751435 : 2131751433, null);
                            rfc rfcVar3 = new rfc(38);
                            rfcVar3.d = 1;
                            rfcVar3.p = M03;
                            rfcVar3.f = !lg3Var.X1;
                            rfcVar3.r = true;
                            arrayList.add(rfcVar3);
                            objArr = false;
                            if (lg3Var.h2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(rfc.E(pl.M(12.0f)));
                                }
                                String M04 = ag6.M0(2131751920, null);
                                rfc rfcVar4 = new rfc(39);
                                rfcVar4.d = rt7.n1;
                                rfcVar4.m = M04;
                                rfcVar4.A = 0;
                                rfcVar4.M(lg3Var.g2);
                                arrayList.add(rfcVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = lg3Var.i2;
                                arrayList.add(rfc.C(rt7.o1, pl.F2(pl.P2(ag6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new fg3(lg3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (lg3Var.h2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    lg3Var.i2 = participantJoinedChats2;
                    lg3Var.O1.O(true);
                    break;
                }
                break;
        }
    }
}

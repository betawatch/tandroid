// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg3 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg3 b;

    public /* synthetic */ fg3(mg3 mg3Var, byte b) {
        this.a = b;
        this.b = mg3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // jic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        mg3 mg3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                lfc lfcVar = (lfc) obj2;
                lg3 lg3Var = mg3Var.a2;
                lg3 lg3Var2 = mg3Var.c2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = mg3Var.n2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = mg3Var.m2;
                if (mg3Var.S1 != null) {
                    arrayList.add(cec.E(pl.M(12.0f)));
                    arrayList.add(cec.v(qf6.M0(2131751550, null)));
                    mg3Var.U0(arrayList, mg3Var.Z1);
                    byte b3 = 0;
                    if (mg3Var.q2) {
                        lg3Var.i();
                        int i = (mg3Var.t2 ? 1 : 0) + (mg3Var.u2 ? 1 : 0);
                        String str = lg3Var.b;
                        Locale locale = Locale.US;
                        cec B = cec.B(i + "/2", str, 100);
                        B.M(i == 2);
                        B.f = mg3Var.s2;
                        B.E = new jg3(mg3Var, lfcVar, b3);
                        arrayList.add(B);
                        if (!mg3Var.s2) {
                            cec A = cec.A(101, qf6.M0(2131745771, null));
                            A.M(mg3Var.t2);
                            A.i = 1;
                            arrayList.add(A);
                            cec A2 = cec.A(es7.m1, qf6.M0(2131745770, null));
                            A2.M(mg3Var.u2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        mg3Var.U0(arrayList, lg3Var);
                        mg3Var.U0(arrayList, mg3Var.b2);
                    }
                    mg3Var.U0(arrayList, lg3Var2);
                    if (!mg3Var.Y1 && lg3Var2.e()) {
                        if (mg3Var.X1) {
                            arrayList.add(cec.D(null));
                            if (lg3Var2.d()) {
                                String G = qf6.G(lg3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                cec cecVar = new cec(42);
                                cecVar.d = 0;
                                cecVar.p = G;
                                arrayList.add(cecVar);
                            } else {
                                String M0 = qf6.M0(2131743362, null);
                                cec cecVar2 = new cec(42);
                                cecVar2.d = 0;
                                cecVar2.p = M0;
                                arrayList.add(cecVar2);
                            }
                            cec G2 = cec.G(0, qf6.M0(2131743330, null));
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
                            String M02 = qf6.M0(2131743329, null);
                            Locale locale2 = Locale.US;
                            cec o = cec.o(1, M02, i2 + "/10");
                            o.M(i2 > 0);
                            o.u = mg3Var.T0();
                            o.f = mg3Var.p2;
                            o.E = new ie((Object) mg3Var, i2, (Object) lfcVar, (byte) 6);
                            arrayList.add(o);
                            if (!mg3Var.p2) {
                                cec A3 = cec.A(6, qf6.M0(2131745320, null));
                                A3.M((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                cec A4 = cec.A(7, qf6.M0(2131745317, null));
                                A4.M((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                cec A5 = cec.A(8, qf6.M0(2131745322, null));
                                A5.M((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                cec A6 = cec.A(9, qf6.M0(2131745321, null));
                                A6.M((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                cec A7 = cec.A(10, qf6.M0(2131745316, null));
                                A7.M((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                cec A8 = cec.A(11, qf6.M0(2131745319, null));
                                A8.M((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                cec A9 = cec.A(12, qf6.M0(2131745318, null));
                                A9.M((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                cec A10 = cec.A(13, qf6.M0(2131745315, null));
                                A10.M((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                cec A11 = cec.A(14, qf6.M0(2131743351, null));
                                A11.M((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                cec A12 = cec.A(15, qf6.M0(2131743326, null));
                                A12.M((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            cec G3 = cec.G(2, qf6.M0(2131743350, null));
                            G3.M((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            G3.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(G3);
                            cec G4 = cec.G(3, qf6.M0(2131743331, null));
                            G4.M((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            G4.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(G4);
                            cec G5 = cec.G(4, qf6.M0(2131743355, null));
                            G5.M((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            G5.u = tL_chatBannedRights2.change_info;
                            arrayList.add(G5);
                            if (mg3Var.R1) {
                                cec G6 = cec.G(5, qf6.M0(2131751657, null));
                                G6.M((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                G6.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(G6);
                            }
                        }
                        if (mg3Var.f2) {
                            boolean d = lg3Var2.d();
                            boolean z = mg3Var.X1;
                            String M03 = qf6.M0(!d ? z ? 2131751436 : 2131751434 : z ? 2131751435 : 2131751433, null);
                            cec cecVar3 = new cec(38);
                            cecVar3.d = 1;
                            cecVar3.p = M03;
                            cecVar3.f = !mg3Var.X1;
                            cecVar3.r = true;
                            arrayList.add(cecVar3);
                            objArr = false;
                            if (mg3Var.h2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(cec.E(pl.M(12.0f)));
                                }
                                String M04 = qf6.M0(2131751920, null);
                                cec cecVar4 = new cec(39);
                                cecVar4.d = es7.n1;
                                cecVar4.m = M04;
                                cecVar4.A = 0;
                                cecVar4.M(mg3Var.g2);
                                arrayList.add(cecVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = mg3Var.i2;
                                arrayList.add(cec.C(es7.o1, pl.F2(pl.P2(qf6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new gg3(mg3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (mg3Var.h2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    mg3Var.i2 = participantJoinedChats2;
                    mg3Var.O1.O(true);
                    break;
                }
                break;
        }
    }
}

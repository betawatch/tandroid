// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk3 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk3 b;

    public /* synthetic */ rk3(zk3 zk3Var, byte b) {
        this.a = b;
        this.b = zk3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // vwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        zk3 zk3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jtc jtcVar = (jtc) obj2;
                yk3 yk3Var = zk3Var.d2;
                yk3 yk3Var2 = zk3Var.f2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = zk3Var.q2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = zk3Var.p2;
                if (zk3Var.V1 != null) {
                    arrayList.add(yrc.F(cn.M(12.0f)));
                    arrayList.add(yrc.v(uo6.M0(2131751516, null)));
                    zk3Var.V0(arrayList, zk3Var.c2);
                    byte b3 = 0;
                    if (zk3Var.t2) {
                        yk3Var.i();
                        int i = (zk3Var.w2 ? 1 : 0) + (zk3Var.x2 ? 1 : 0);
                        String str = yk3Var.b;
                        Locale locale = Locale.US;
                        yrc B = yrc.B(i + "/2", str, 100);
                        B.N(i == 2);
                        B.f = zk3Var.v2;
                        B.E = new wk3(zk3Var, jtcVar, b3);
                        arrayList.add(B);
                        if (!zk3Var.v2) {
                            yrc A = yrc.A(101, uo6.M0(2131745620, null));
                            A.N(zk3Var.w2);
                            A.i = 1;
                            arrayList.add(A);
                            yrc A2 = yrc.A(v28.m1, uo6.M0(2131745619, null));
                            A2.N(zk3Var.x2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        zk3Var.V0(arrayList, yk3Var);
                        zk3Var.V0(arrayList, zk3Var.e2);
                    }
                    zk3Var.V0(arrayList, yk3Var2);
                    if (!zk3Var.b2 && yk3Var2.e()) {
                        if (zk3Var.a2) {
                            arrayList.add(yrc.E(null));
                            if (yk3Var2.d()) {
                                String G = uo6.G(yk3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                yrc yrcVar = new yrc(42);
                                yrcVar.d = 0;
                                yrcVar.p = G;
                                arrayList.add(yrcVar);
                            } else {
                                String M0 = uo6.M0(2131743172, null);
                                yrc yrcVar2 = new yrc(42);
                                yrcVar2.d = 0;
                                yrcVar2.p = M0;
                                arrayList.add(yrcVar2);
                            }
                            yrc H = yrc.H(0, uo6.M0(2131743140, null));
                            H.N((tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                            H.u = tL_chatBannedRights2.send_plain;
                            arrayList.add(H);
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
                            String M02 = uo6.M0(2131743139, null);
                            Locale locale2 = Locale.US;
                            yrc o = yrc.o(1, M02, i2 + "/10");
                            o.N(i2 > 0);
                            o.u = zk3Var.U0();
                            o.f = zk3Var.s2;
                            o.E = new wf((Object) zk3Var, i2, (Object) jtcVar, (byte) 6);
                            arrayList.add(o);
                            if (!zk3Var.s2) {
                                yrc A3 = yrc.A(6, uo6.M0(2131745163, null));
                                A3.N((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                yrc A4 = yrc.A(7, uo6.M0(2131745160, null));
                                A4.N((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                yrc A5 = yrc.A(8, uo6.M0(2131745165, null));
                                A5.N((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                yrc A6 = yrc.A(9, uo6.M0(2131745164, null));
                                A6.N((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                yrc A7 = yrc.A(10, uo6.M0(2131745159, null));
                                A7.N((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                yrc A8 = yrc.A(11, uo6.M0(2131745162, null));
                                A8.N((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                yrc A9 = yrc.A(12, uo6.M0(2131745161, null));
                                A9.N((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                yrc A10 = yrc.A(13, uo6.M0(2131745158, null));
                                A10.N((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                yrc A11 = yrc.A(14, uo6.M0(2131743161, null));
                                A11.N((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                yrc A12 = yrc.A(15, uo6.M0(2131743136, null));
                                A12.N((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            yrc H2 = yrc.H(2, uo6.M0(2131743160, null));
                            H2.N((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            H2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(H2);
                            yrc H3 = yrc.H(3, uo6.M0(2131743141, null));
                            H3.N((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            H3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(H3);
                            yrc H4 = yrc.H(4, uo6.M0(2131743165, null));
                            H4.N((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            H4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(H4);
                            if (zk3Var.U1) {
                                yrc H5 = yrc.H(5, uo6.M0(2131751623, null));
                                H5.N((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                H5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(H5);
                            }
                        }
                        if (zk3Var.i2) {
                            boolean d = yk3Var2.d();
                            boolean z = zk3Var.a2;
                            String M03 = uo6.M0(!d ? z ? 2131751402 : 2131751400 : z ? 2131751401 : 2131751399, null);
                            yrc yrcVar3 = new yrc(38);
                            yrcVar3.d = 1;
                            yrcVar3.p = M03;
                            yrcVar3.f = !zk3Var.a2;
                            yrcVar3.r = true;
                            arrayList.add(yrcVar3);
                            objArr = false;
                            if (zk3Var.k2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(yrc.F(cn.M(12.0f)));
                                }
                                String M04 = uo6.M0(2131751886, null);
                                yrc yrcVar4 = new yrc(39);
                                yrcVar4.d = v28.n1;
                                yrcVar4.m = M04;
                                yrcVar4.A = 0;
                                yrcVar4.N(zk3Var.j2);
                                arrayList.add(yrcVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = zk3Var.l2;
                                arrayList.add(yrc.D(v28.o1, cn.H2(cn.R2(uo6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new sk3(zk3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (zk3Var.k2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    zk3Var.l2 = participantJoinedChats2;
                    zk3Var.R1.O(true);
                    break;
                }
                break;
        }
    }
}

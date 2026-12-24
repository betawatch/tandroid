// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tk3 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl3 b;

    public /* synthetic */ tk3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // dyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        bl3 bl3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                suc sucVar = (suc) obj2;
                al3 al3Var = bl3Var.d2;
                al3 al3Var2 = bl3Var.f2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = bl3Var.q2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = bl3Var.p2;
                if (bl3Var.V1 != null) {
                    arrayList.add(htc.F(cn.M(12.0f)));
                    arrayList.add(htc.v(xo6.M0(2131751516, null)));
                    bl3Var.V0(arrayList, bl3Var.c2);
                    byte b3 = 0;
                    if (bl3Var.t2) {
                        al3Var.i();
                        int i = (bl3Var.w2 ? 1 : 0) + (bl3Var.x2 ? 1 : 0);
                        String str = al3Var.b;
                        Locale locale = Locale.US;
                        htc B = htc.B(i + "/2", str, 100);
                        B.N(i == 2);
                        B.f = bl3Var.v2;
                        B.E = new yk3(bl3Var, sucVar, b3);
                        arrayList.add(B);
                        if (!bl3Var.v2) {
                            htc A = htc.A(101, xo6.M0(2131745617, null));
                            A.N(bl3Var.w2);
                            A.i = 1;
                            arrayList.add(A);
                            htc A2 = htc.A(j38.m1, xo6.M0(2131745616, null));
                            A2.N(bl3Var.x2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        bl3Var.V0(arrayList, al3Var);
                        bl3Var.V0(arrayList, bl3Var.e2);
                    }
                    bl3Var.V0(arrayList, al3Var2);
                    if (!bl3Var.b2 && al3Var2.e()) {
                        if (bl3Var.a2) {
                            arrayList.add(htc.E(null));
                            if (al3Var2.d()) {
                                String G = xo6.G(al3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                htc htcVar = new htc(42);
                                htcVar.d = 0;
                                htcVar.p = G;
                                arrayList.add(htcVar);
                            } else {
                                String M0 = xo6.M0(2131743169, null);
                                htc htcVar2 = new htc(42);
                                htcVar2.d = 0;
                                htcVar2.p = M0;
                                arrayList.add(htcVar2);
                            }
                            htc H = htc.H(0, xo6.M0(2131743137, null));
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
                            String M02 = xo6.M0(2131743136, null);
                            Locale locale2 = Locale.US;
                            htc o = htc.o(1, M02, i2 + "/10");
                            o.N(i2 > 0);
                            o.u = bl3Var.U0();
                            o.f = bl3Var.s2;
                            o.E = new wf((Object) bl3Var, i2, (Object) sucVar, (byte) 6);
                            arrayList.add(o);
                            if (!bl3Var.s2) {
                                htc A3 = htc.A(6, xo6.M0(2131745160, null));
                                A3.N((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                htc A4 = htc.A(7, xo6.M0(2131745157, null));
                                A4.N((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                htc A5 = htc.A(8, xo6.M0(2131745162, null));
                                A5.N((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                htc A6 = htc.A(9, xo6.M0(2131745161, null));
                                A6.N((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                htc A7 = htc.A(10, xo6.M0(2131745156, null));
                                A7.N((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                htc A8 = htc.A(11, xo6.M0(2131745159, null));
                                A8.N((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                htc A9 = htc.A(12, xo6.M0(2131745158, null));
                                A9.N((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                htc A10 = htc.A(13, xo6.M0(2131745155, null));
                                A10.N((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                htc A11 = htc.A(14, xo6.M0(2131743158, null));
                                A11.N((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                htc A12 = htc.A(15, xo6.M0(2131743133, null));
                                A12.N((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            htc H2 = htc.H(2, xo6.M0(2131743157, null));
                            H2.N((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            H2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(H2);
                            htc H3 = htc.H(3, xo6.M0(2131743138, null));
                            H3.N((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            H3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(H3);
                            htc H4 = htc.H(4, xo6.M0(2131743162, null));
                            H4.N((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            H4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(H4);
                            if (bl3Var.U1) {
                                htc H5 = htc.H(5, xo6.M0(2131751623, null));
                                H5.N((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                H5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(H5);
                            }
                        }
                        if (bl3Var.i2) {
                            boolean d = al3Var2.d();
                            boolean z = bl3Var.a2;
                            String M03 = xo6.M0(!d ? z ? 2131751402 : 2131751400 : z ? 2131751401 : 2131751399, null);
                            htc htcVar3 = new htc(38);
                            htcVar3.d = 1;
                            htcVar3.p = M03;
                            htcVar3.f = !bl3Var.a2;
                            htcVar3.r = true;
                            arrayList.add(htcVar3);
                            objArr = false;
                            if (bl3Var.k2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(htc.F(cn.M(12.0f)));
                                }
                                String M04 = xo6.M0(2131751886, null);
                                htc htcVar4 = new htc(39);
                                htcVar4.d = j38.n1;
                                htcVar4.m = M04;
                                htcVar4.A = 0;
                                htcVar4.N(bl3Var.j2);
                                arrayList.add(htcVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = bl3Var.l2;
                                arrayList.add(htc.D(j38.o1, cn.H2(cn.R2(xo6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new uk3(bl3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (bl3Var.k2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    bl3Var.l2 = participantJoinedChats2;
                    bl3Var.R1.O(true);
                    break;
                }
                break;
        }
    }
}

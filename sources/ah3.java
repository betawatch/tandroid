// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah3 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh3 b;

    public /* synthetic */ ah3(hh3 hh3Var, byte b) {
        this.a = b;
        this.b = hh3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // qmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        hh3 hh3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                rjc rjcVar = (rjc) obj2;
                gh3 gh3Var = hh3Var.a2;
                gh3 gh3Var2 = hh3Var.c2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = hh3Var.n2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = hh3Var.m2;
                if (hh3Var.S1 != null) {
                    arrayList.add(gic.F(bm.M(12.0f)));
                    arrayList.add(gic.v(hi6.M0(2131751552, null)));
                    hh3Var.U0(arrayList, hh3Var.Z1);
                    byte b3 = 0;
                    if (hh3Var.q2) {
                        gh3Var.i();
                        int i = (hh3Var.t2 ? 1 : 0) + (hh3Var.u2 ? 1 : 0);
                        String str = gh3Var.b;
                        Locale locale = Locale.US;
                        gic B = gic.B(i + "/2", str, 100);
                        B.N(i == 2);
                        B.f = hh3Var.s2;
                        B.E = new eh3(hh3Var, rjcVar, b3);
                        arrayList.add(B);
                        if (!hh3Var.s2) {
                            gic A = gic.A(101, hi6.M0(2131745698, null));
                            A.N(hh3Var.t2);
                            A.i = 1;
                            arrayList.add(A);
                            gic A2 = gic.A(rv7.m1, hi6.M0(2131745697, null));
                            A2.N(hh3Var.u2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        hh3Var.U0(arrayList, gh3Var);
                        hh3Var.U0(arrayList, hh3Var.b2);
                    }
                    hh3Var.U0(arrayList, gh3Var2);
                    if (!hh3Var.Y1 && gh3Var2.e()) {
                        if (hh3Var.X1) {
                            arrayList.add(gic.E(null));
                            if (gh3Var2.d()) {
                                String G = hi6.G(gh3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                gic gicVar = new gic(42);
                                gicVar.d = 0;
                                gicVar.p = G;
                                arrayList.add(gicVar);
                            } else {
                                String M0 = hi6.M0(2131743281, null);
                                gic gicVar2 = new gic(42);
                                gicVar2.d = 0;
                                gicVar2.p = M0;
                                arrayList.add(gicVar2);
                            }
                            gic H = gic.H(0, hi6.M0(2131743249, null));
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
                            String M02 = hi6.M0(2131743248, null);
                            Locale locale2 = Locale.US;
                            gic o = gic.o(1, M02, i2 + "/10");
                            o.N(i2 > 0);
                            o.u = hh3Var.T0();
                            o.f = hh3Var.p2;
                            o.E = new ue((Object) hh3Var, i2, (Object) rjcVar, (byte) 6);
                            arrayList.add(o);
                            if (!hh3Var.p2) {
                                gic A3 = gic.A(6, hi6.M0(2131745241, null));
                                A3.N((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                gic A4 = gic.A(7, hi6.M0(2131745238, null));
                                A4.N((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                gic A5 = gic.A(8, hi6.M0(2131745243, null));
                                A5.N((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                gic A6 = gic.A(9, hi6.M0(2131745242, null));
                                A6.N((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                gic A7 = gic.A(10, hi6.M0(2131745237, null));
                                A7.N((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                gic A8 = gic.A(11, hi6.M0(2131745240, null));
                                A8.N((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                gic A9 = gic.A(12, hi6.M0(2131745239, null));
                                A9.N((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                gic A10 = gic.A(13, hi6.M0(2131745236, null));
                                A10.N((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                gic A11 = gic.A(14, hi6.M0(2131743270, null));
                                A11.N((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                gic A12 = gic.A(15, hi6.M0(2131743245, null));
                                A12.N((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            gic H2 = gic.H(2, hi6.M0(2131743269, null));
                            H2.N((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            H2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(H2);
                            gic H3 = gic.H(3, hi6.M0(2131743250, null));
                            H3.N((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            H3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(H3);
                            gic H4 = gic.H(4, hi6.M0(2131743274, null));
                            H4.N((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            H4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(H4);
                            if (hh3Var.R1) {
                                gic H5 = gic.H(5, hi6.M0(2131751659, null));
                                H5.N((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                H5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(H5);
                            }
                        }
                        if (hh3Var.f2) {
                            boolean d = gh3Var2.d();
                            boolean z = hh3Var.X1;
                            String M03 = hi6.M0(!d ? z ? 2131751438 : 2131751436 : z ? 2131751437 : 2131751435, null);
                            gic gicVar3 = new gic(38);
                            gicVar3.d = 1;
                            gicVar3.p = M03;
                            gicVar3.f = !hh3Var.X1;
                            gicVar3.r = true;
                            arrayList.add(gicVar3);
                            objArr = false;
                            if (hh3Var.h2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(gic.F(bm.M(12.0f)));
                                }
                                String M04 = hi6.M0(2131751922, null);
                                gic gicVar4 = new gic(39);
                                gicVar4.d = rv7.n1;
                                gicVar4.m = M04;
                                gicVar4.A = 0;
                                gicVar4.N(hh3Var.g2);
                                arrayList.add(gicVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = hh3Var.i2;
                                arrayList.add(gic.D(rv7.o1, bm.G2(bm.Q2(hi6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new bh3(hh3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (hh3Var.h2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    hh3Var.i2 = participantJoinedChats2;
                    hh3Var.O1.O(true);
                    break;
                }
                break;
        }
    }
}

// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah3 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh3 b;

    public /* synthetic */ ah3(hh3 hh3Var, byte b) {
        this.a = b;
        this.b = hh3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // jmc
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
                kjc kjcVar = (kjc) obj2;
                gh3 gh3Var = hh3Var.a2;
                gh3 gh3Var2 = hh3Var.c2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = hh3Var.n2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = hh3Var.m2;
                if (hh3Var.S1 != null) {
                    arrayList.add(zhc.F(bm.M(12.0f)));
                    arrayList.add(zhc.v(fi6.M0(2131751552, null)));
                    hh3Var.U0(arrayList, hh3Var.Z1);
                    byte b3 = 0;
                    if (hh3Var.q2) {
                        gh3Var.i();
                        int i = (hh3Var.t2 ? 1 : 0) + (hh3Var.u2 ? 1 : 0);
                        String str = gh3Var.b;
                        Locale locale = Locale.US;
                        zhc B = zhc.B(i + "/2", str, 100);
                        B.N(i == 2);
                        B.f = hh3Var.s2;
                        B.E = new eh3(hh3Var, kjcVar, b3);
                        arrayList.add(B);
                        if (!hh3Var.s2) {
                            zhc A = zhc.A(101, fi6.M0(2131745698, null));
                            A.N(hh3Var.t2);
                            A.i = 1;
                            arrayList.add(A);
                            zhc A2 = zhc.A(ov7.m1, fi6.M0(2131745697, null));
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
                            arrayList.add(zhc.E(null));
                            if (gh3Var2.d()) {
                                String G = fi6.G(gh3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                zhc zhcVar = new zhc(42);
                                zhcVar.d = 0;
                                zhcVar.p = G;
                                arrayList.add(zhcVar);
                            } else {
                                String M0 = fi6.M0(2131743281, null);
                                zhc zhcVar2 = new zhc(42);
                                zhcVar2.d = 0;
                                zhcVar2.p = M0;
                                arrayList.add(zhcVar2);
                            }
                            zhc H = zhc.H(0, fi6.M0(2131743249, null));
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
                            String M02 = fi6.M0(2131743248, null);
                            Locale locale2 = Locale.US;
                            zhc o = zhc.o(1, M02, i2 + "/10");
                            o.N(i2 > 0);
                            o.u = hh3Var.T0();
                            o.f = hh3Var.p2;
                            o.E = new ue((Object) hh3Var, i2, (Object) kjcVar, (byte) 6);
                            arrayList.add(o);
                            if (!hh3Var.p2) {
                                zhc A3 = zhc.A(6, fi6.M0(2131745241, null));
                                A3.N((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                zhc A4 = zhc.A(7, fi6.M0(2131745238, null));
                                A4.N((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                zhc A5 = zhc.A(8, fi6.M0(2131745243, null));
                                A5.N((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                zhc A6 = zhc.A(9, fi6.M0(2131745242, null));
                                A6.N((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                zhc A7 = zhc.A(10, fi6.M0(2131745237, null));
                                A7.N((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                zhc A8 = zhc.A(11, fi6.M0(2131745240, null));
                                A8.N((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                zhc A9 = zhc.A(12, fi6.M0(2131745239, null));
                                A9.N((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                zhc A10 = zhc.A(13, fi6.M0(2131745236, null));
                                A10.N((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                zhc A11 = zhc.A(14, fi6.M0(2131743270, null));
                                A11.N((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                zhc A12 = zhc.A(15, fi6.M0(2131743245, null));
                                A12.N((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            zhc H2 = zhc.H(2, fi6.M0(2131743269, null));
                            H2.N((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            H2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(H2);
                            zhc H3 = zhc.H(3, fi6.M0(2131743250, null));
                            H3.N((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            H3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(H3);
                            zhc H4 = zhc.H(4, fi6.M0(2131743274, null));
                            H4.N((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            H4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(H4);
                            if (hh3Var.R1) {
                                zhc H5 = zhc.H(5, fi6.M0(2131751659, null));
                                H5.N((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                H5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(H5);
                            }
                        }
                        if (hh3Var.f2) {
                            boolean d = gh3Var2.d();
                            boolean z = hh3Var.X1;
                            String M03 = fi6.M0(!d ? z ? 2131751438 : 2131751436 : z ? 2131751437 : 2131751435, null);
                            zhc zhcVar3 = new zhc(38);
                            zhcVar3.d = 1;
                            zhcVar3.p = M03;
                            zhcVar3.f = !hh3Var.X1;
                            zhcVar3.r = true;
                            arrayList.add(zhcVar3);
                            objArr = false;
                            if (hh3Var.h2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(zhc.F(bm.M(12.0f)));
                                }
                                String M04 = fi6.M0(2131751922, null);
                                zhc zhcVar4 = new zhc(39);
                                zhcVar4.d = ov7.n1;
                                zhcVar4.m = M04;
                                zhcVar4.A = 0;
                                zhcVar4.N(hh3Var.g2);
                                arrayList.add(zhcVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = hh3Var.i2;
                                arrayList.add(zhc.D(ov7.o1, bm.G2(bm.Q2(fi6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new bh3(hh3Var, b2), null), true)));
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

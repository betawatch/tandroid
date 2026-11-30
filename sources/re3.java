// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re3 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye3 b;

    public /* synthetic */ re3(ye3 ye3Var, byte b) {
        this.a = b;
        this.b = ye3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // ggc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        ye3 ye3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jdc jdcVar = (jdc) obj2;
                xe3 xe3Var = ye3Var.e2;
                xe3 xe3Var2 = ye3Var.g2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = ye3Var.r2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = ye3Var.q2;
                if (ye3Var.W1 != null) {
                    arrayList.add(acc.D(hl.M(12.0f)));
                    arrayList.add(acc.u(xd6.M0(2131751550, null)));
                    ye3Var.a1(arrayList, ye3Var.d2);
                    byte b3 = 0;
                    if (ye3Var.u2) {
                        xe3Var.i();
                        int i = (ye3Var.x2 ? 1 : 0) + (ye3Var.y2 ? 1 : 0);
                        String str = xe3Var.b;
                        Locale locale = Locale.US;
                        acc A = acc.A(i + "/2", str, 100);
                        A.L(i == 2);
                        A.f = ye3Var.w2;
                        A.E = new ve3(ye3Var, jdcVar, b3);
                        arrayList.add(A);
                        if (!ye3Var.w2) {
                            acc z = acc.z(101, xd6.M0(2131745778, null));
                            z.L(ye3Var.x2);
                            z.i = 1;
                            arrayList.add(z);
                            acc z2 = acc.z(lq7.m1, xd6.M0(2131745777, null));
                            z2.L(ye3Var.y2);
                            z2.i = 1;
                            arrayList.add(z2);
                        }
                    } else {
                        ye3Var.a1(arrayList, xe3Var);
                        ye3Var.a1(arrayList, ye3Var.f2);
                    }
                    ye3Var.a1(arrayList, xe3Var2);
                    if (!ye3Var.c2 && xe3Var2.e()) {
                        if (ye3Var.b2) {
                            arrayList.add(acc.C(null));
                            if (xe3Var2.d()) {
                                String G = xd6.G(xe3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                acc accVar = new acc(42);
                                accVar.d = 0;
                                accVar.p = G;
                                arrayList.add(accVar);
                            } else {
                                String M0 = xd6.M0(2131743370, null);
                                acc accVar2 = new acc(42);
                                accVar2.d = 0;
                                accVar2.p = M0;
                                arrayList.add(accVar2);
                            }
                            acc F = acc.F(0, xd6.M0(2131743338, null));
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
                            String M02 = xd6.M0(2131743337, null);
                            Locale locale2 = Locale.US;
                            acc o = acc.o(1, M02, i2 + "/10");
                            o.L(i2 > 0);
                            o.u = ye3Var.Z0();
                            o.f = ye3Var.t2;
                            o.E = new ae((Object) ye3Var, i2, (Object) jdcVar, (byte) 6);
                            arrayList.add(o);
                            if (!ye3Var.t2) {
                                acc z3 = acc.z(6, xd6.M0(2131745327, null));
                                z3.L((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                z3.u = tL_chatBannedRights2.send_photos;
                                z3.i = 1;
                                arrayList.add(z3);
                                acc z4 = acc.z(7, xd6.M0(2131745324, null));
                                z4.L((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                z4.u = tL_chatBannedRights2.send_videos;
                                z4.i = 1;
                                arrayList.add(z4);
                                acc z5 = acc.z(8, xd6.M0(2131745329, null));
                                z5.L((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                z5.u = tL_chatBannedRights2.send_docs;
                                z5.i = 1;
                                arrayList.add(z5);
                                acc z6 = acc.z(9, xd6.M0(2131745328, null));
                                z6.L((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                z6.u = tL_chatBannedRights2.send_audios;
                                z6.i = 1;
                                arrayList.add(z6);
                                acc z7 = acc.z(10, xd6.M0(2131745323, null));
                                z7.L((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                z7.u = tL_chatBannedRights2.send_voices;
                                z7.i = 1;
                                arrayList.add(z7);
                                acc z8 = acc.z(11, xd6.M0(2131745326, null));
                                z8.L((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                z8.u = tL_chatBannedRights2.send_roundvideos;
                                z8.i = 1;
                                arrayList.add(z8);
                                acc z9 = acc.z(12, xd6.M0(2131745325, null));
                                z9.L((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                z9.u = tL_chatBannedRights2.send_stickers;
                                z9.i = 1;
                                arrayList.add(z9);
                                acc z10 = acc.z(13, xd6.M0(2131745322, null));
                                z10.L((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                z10.u = tL_chatBannedRights2.send_polls;
                                z10.i = 1;
                                arrayList.add(z10);
                                acc z11 = acc.z(14, xd6.M0(2131743359, null));
                                z11.L((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                z11.u = tL_chatBannedRights2.embed_links;
                                z11.i = 1;
                                arrayList.add(z11);
                                acc z12 = acc.z(15, xd6.M0(2131743334, null));
                                z12.L((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                z12.u = tL_chatBannedRights2.send_reactions;
                                z12.i = 1;
                                arrayList.add(z12);
                            }
                            acc F2 = acc.F(2, xd6.M0(2131743358, null));
                            F2.L((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            F2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(F2);
                            acc F3 = acc.F(3, xd6.M0(2131743339, null));
                            F3.L((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            F3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(F3);
                            acc F4 = acc.F(4, xd6.M0(2131743363, null));
                            F4.L((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            F4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(F4);
                            if (ye3Var.V1) {
                                acc F5 = acc.F(5, xd6.M0(2131751657, null));
                                F5.L((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                F5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(F5);
                            }
                        }
                        if (ye3Var.j2) {
                            boolean d = xe3Var2.d();
                            boolean z13 = ye3Var.b2;
                            String M03 = xd6.M0(!d ? z13 ? 2131751436 : 2131751434 : z13 ? 2131751435 : 2131751433, null);
                            acc accVar3 = new acc(38);
                            accVar3.d = 1;
                            accVar3.p = M03;
                            accVar3.f = !ye3Var.b2;
                            accVar3.r = true;
                            arrayList.add(accVar3);
                            objArr = false;
                            if (ye3Var.l2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(acc.D(hl.M(12.0f)));
                                }
                                String M04 = xd6.M0(2131751920, null);
                                acc accVar4 = new acc(39);
                                accVar4.d = lq7.n1;
                                accVar4.m = M04;
                                accVar4.A = 0;
                                accVar4.L(ye3Var.k2);
                                arrayList.add(accVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = ye3Var.m2;
                                arrayList.add(acc.B(lq7.o1, hl.E2(hl.O2(xd6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new se3(ye3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (ye3Var.l2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    ye3Var.m2 = participantJoinedChats2;
                    ye3Var.S1.O(true);
                    break;
                }
                break;
        }
    }
}

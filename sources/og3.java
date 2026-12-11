// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class og3 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg3 b;

    public /* synthetic */ og3(vg3 vg3Var, byte b) {
        this.a = b;
        this.b = vg3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // qkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        vg3 vg3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                rhc rhcVar = (rhc) obj2;
                ug3 ug3Var = vg3Var.a2;
                ug3 ug3Var2 = vg3Var.c2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = vg3Var.n2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = vg3Var.m2;
                if (vg3Var.S1 != null) {
                    arrayList.add(ggc.E(am.M(12.0f)));
                    arrayList.add(ggc.v(jh6.M0(2131751552, null)));
                    vg3Var.U0(arrayList, vg3Var.Z1);
                    byte b3 = 0;
                    if (vg3Var.q2) {
                        ug3Var.i();
                        int i = (vg3Var.t2 ? 1 : 0) + (vg3Var.u2 ? 1 : 0);
                        String str = ug3Var.b;
                        Locale locale = Locale.US;
                        ggc B = ggc.B(i + "/2", str, 100);
                        B.M(i == 2);
                        B.f = vg3Var.s2;
                        B.E = new sg3(vg3Var, rhcVar, b3);
                        arrayList.add(B);
                        if (!vg3Var.s2) {
                            ggc A = ggc.A(101, jh6.M0(2131745714, null));
                            A.M(vg3Var.t2);
                            A.i = 1;
                            arrayList.add(A);
                            ggc A2 = ggc.A(ru7.m1, jh6.M0(2131745713, null));
                            A2.M(vg3Var.u2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        vg3Var.U0(arrayList, ug3Var);
                        vg3Var.U0(arrayList, vg3Var.b2);
                    }
                    vg3Var.U0(arrayList, ug3Var2);
                    if (!vg3Var.Y1 && ug3Var2.e()) {
                        if (vg3Var.X1) {
                            arrayList.add(ggc.D(null));
                            if (ug3Var2.d()) {
                                String G = jh6.G(ug3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                ggc ggcVar = new ggc(42);
                                ggcVar.d = 0;
                                ggcVar.p = G;
                                arrayList.add(ggcVar);
                            } else {
                                String M0 = jh6.M0(2131743297, null);
                                ggc ggcVar2 = new ggc(42);
                                ggcVar2.d = 0;
                                ggcVar2.p = M0;
                                arrayList.add(ggcVar2);
                            }
                            ggc G2 = ggc.G(0, jh6.M0(2131743265, null));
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
                            String M02 = jh6.M0(2131743264, null);
                            Locale locale2 = Locale.US;
                            ggc o = ggc.o(1, M02, i2 + "/10");
                            o.M(i2 > 0);
                            o.u = vg3Var.T0();
                            o.f = vg3Var.p2;
                            o.E = new te((Object) vg3Var, i2, (Object) rhcVar, (byte) 6);
                            arrayList.add(o);
                            if (!vg3Var.p2) {
                                ggc A3 = ggc.A(6, jh6.M0(2131745257, null));
                                A3.M((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                ggc A4 = ggc.A(7, jh6.M0(2131745254, null));
                                A4.M((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                ggc A5 = ggc.A(8, jh6.M0(2131745259, null));
                                A5.M((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                ggc A6 = ggc.A(9, jh6.M0(2131745258, null));
                                A6.M((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                ggc A7 = ggc.A(10, jh6.M0(2131745253, null));
                                A7.M((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                ggc A8 = ggc.A(11, jh6.M0(2131745256, null));
                                A8.M((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                ggc A9 = ggc.A(12, jh6.M0(2131745255, null));
                                A9.M((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                ggc A10 = ggc.A(13, jh6.M0(2131745252, null));
                                A10.M((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                ggc A11 = ggc.A(14, jh6.M0(2131743286, null));
                                A11.M((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                ggc A12 = ggc.A(15, jh6.M0(2131743261, null));
                                A12.M((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            ggc G3 = ggc.G(2, jh6.M0(2131743285, null));
                            G3.M((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            G3.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(G3);
                            ggc G4 = ggc.G(3, jh6.M0(2131743266, null));
                            G4.M((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            G4.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(G4);
                            ggc G5 = ggc.G(4, jh6.M0(2131743290, null));
                            G5.M((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            G5.u = tL_chatBannedRights2.change_info;
                            arrayList.add(G5);
                            if (vg3Var.R1) {
                                ggc G6 = ggc.G(5, jh6.M0(2131751659, null));
                                G6.M((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                G6.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(G6);
                            }
                        }
                        if (vg3Var.f2) {
                            boolean d = ug3Var2.d();
                            boolean z = vg3Var.X1;
                            String M03 = jh6.M0(!d ? z ? 2131751438 : 2131751436 : z ? 2131751437 : 2131751435, null);
                            ggc ggcVar3 = new ggc(38);
                            ggcVar3.d = 1;
                            ggcVar3.p = M03;
                            ggcVar3.f = !vg3Var.X1;
                            ggcVar3.r = true;
                            arrayList.add(ggcVar3);
                            objArr = false;
                            if (vg3Var.h2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(ggc.E(am.M(12.0f)));
                                }
                                String M04 = jh6.M0(2131751922, null);
                                ggc ggcVar4 = new ggc(39);
                                ggcVar4.d = ru7.n1;
                                ggcVar4.m = M04;
                                ggcVar4.A = 0;
                                ggcVar4.M(vg3Var.g2);
                                arrayList.add(ggcVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = vg3Var.i2;
                                arrayList.add(ggc.C(ru7.o1, am.G2(am.Q2(jh6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new pg3(vg3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (vg3Var.h2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    vg3Var.i2 = participantJoinedChats2;
                    vg3Var.O1.O(true);
                    break;
                }
                break;
        }
    }
}

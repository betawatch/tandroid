// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg3 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg3 b;

    public /* synthetic */ pg3(wg3 wg3Var, byte b) {
        this.a = b;
        this.b = wg3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // zkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        wg3 wg3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                bic bicVar = (bic) obj2;
                vg3 vg3Var = wg3Var.a2;
                vg3 vg3Var2 = wg3Var.c2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = wg3Var.n2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = wg3Var.m2;
                if (wg3Var.S1 != null) {
                    arrayList.add(sgc.E(bm.M(12.0f)));
                    arrayList.add(sgc.v(kh6.M0(2131751551, null)));
                    wg3Var.U0(arrayList, wg3Var.Z1);
                    byte b3 = 0;
                    if (wg3Var.q2) {
                        vg3Var.i();
                        int i = (wg3Var.t2 ? 1 : 0) + (wg3Var.u2 ? 1 : 0);
                        String str = vg3Var.b;
                        Locale locale = Locale.US;
                        sgc B = sgc.B(i + "/2", str, 100);
                        B.M(i == 2);
                        B.f = wg3Var.s2;
                        B.E = new tg3(wg3Var, bicVar, b3);
                        arrayList.add(B);
                        if (!wg3Var.s2) {
                            sgc A = sgc.A(101, kh6.M0(2131745722, null));
                            A.M(wg3Var.t2);
                            A.i = 1;
                            arrayList.add(A);
                            sgc A2 = sgc.A(dv7.m1, kh6.M0(2131745721, null));
                            A2.M(wg3Var.u2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        wg3Var.U0(arrayList, vg3Var);
                        wg3Var.U0(arrayList, wg3Var.b2);
                    }
                    wg3Var.U0(arrayList, vg3Var2);
                    if (!wg3Var.Y1 && vg3Var2.e()) {
                        if (wg3Var.X1) {
                            arrayList.add(sgc.D(null));
                            if (vg3Var2.d()) {
                                String G = kh6.G(vg3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                sgc sgcVar = new sgc(42);
                                sgcVar.d = 0;
                                sgcVar.p = G;
                                arrayList.add(sgcVar);
                            } else {
                                String M0 = kh6.M0(2131743311, null);
                                sgc sgcVar2 = new sgc(42);
                                sgcVar2.d = 0;
                                sgcVar2.p = M0;
                                arrayList.add(sgcVar2);
                            }
                            sgc G2 = sgc.G(0, kh6.M0(2131743279, null));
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
                            String M02 = kh6.M0(2131743278, null);
                            Locale locale2 = Locale.US;
                            sgc o = sgc.o(1, M02, i2 + "/10");
                            o.M(i2 > 0);
                            o.u = wg3Var.T0();
                            o.f = wg3Var.p2;
                            o.E = new ue((Object) wg3Var, i2, (Object) bicVar, (byte) 6);
                            arrayList.add(o);
                            if (!wg3Var.p2) {
                                sgc A3 = sgc.A(6, kh6.M0(2131745271, null));
                                A3.M((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                sgc A4 = sgc.A(7, kh6.M0(2131745268, null));
                                A4.M((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                sgc A5 = sgc.A(8, kh6.M0(2131745273, null));
                                A5.M((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                sgc A6 = sgc.A(9, kh6.M0(2131745272, null));
                                A6.M((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                sgc A7 = sgc.A(10, kh6.M0(2131745267, null));
                                A7.M((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                sgc A8 = sgc.A(11, kh6.M0(2131745270, null));
                                A8.M((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                sgc A9 = sgc.A(12, kh6.M0(2131745269, null));
                                A9.M((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                sgc A10 = sgc.A(13, kh6.M0(2131745266, null));
                                A10.M((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                sgc A11 = sgc.A(14, kh6.M0(2131743300, null));
                                A11.M((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                sgc A12 = sgc.A(15, kh6.M0(2131743275, null));
                                A12.M((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            sgc G3 = sgc.G(2, kh6.M0(2131743299, null));
                            G3.M((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            G3.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(G3);
                            sgc G4 = sgc.G(3, kh6.M0(2131743280, null));
                            G4.M((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            G4.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(G4);
                            sgc G5 = sgc.G(4, kh6.M0(2131743304, null));
                            G5.M((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            G5.u = tL_chatBannedRights2.change_info;
                            arrayList.add(G5);
                            if (wg3Var.R1) {
                                sgc G6 = sgc.G(5, kh6.M0(2131751658, null));
                                G6.M((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                G6.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(G6);
                            }
                        }
                        if (wg3Var.f2) {
                            boolean d = vg3Var2.d();
                            boolean z = wg3Var.X1;
                            String M03 = kh6.M0(!d ? z ? 2131751437 : 2131751435 : z ? 2131751436 : 2131751434, null);
                            sgc sgcVar3 = new sgc(38);
                            sgcVar3.d = 1;
                            sgcVar3.p = M03;
                            sgcVar3.f = !wg3Var.X1;
                            sgcVar3.r = true;
                            arrayList.add(sgcVar3);
                            objArr = false;
                            if (wg3Var.h2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(sgc.E(bm.M(12.0f)));
                                }
                                String M04 = kh6.M0(2131751921, null);
                                sgc sgcVar4 = new sgc(39);
                                sgcVar4.d = dv7.n1;
                                sgcVar4.m = M04;
                                sgcVar4.A = 0;
                                sgcVar4.M(wg3Var.g2);
                                arrayList.add(sgcVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = wg3Var.i2;
                                arrayList.add(sgc.C(dv7.o1, bm.G2(bm.Q2(kh6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new qg3(wg3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (wg3Var.h2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    wg3Var.i2 = participantJoinedChats2;
                    wg3Var.O1.O(true);
                    break;
                }
                break;
        }
    }
}

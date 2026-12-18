// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj3 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj3 b;

    public /* synthetic */ pj3(wj3 wj3Var, byte b) {
        this.a = b;
        this.b = wj3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // rvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        wj3 wj3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ksc kscVar = (ksc) obj2;
                vj3 vj3Var = wj3Var.d2;
                vj3 vj3Var2 = wj3Var.f2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = wj3Var.q2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = wj3Var.p2;
                if (wj3Var.V1 != null) {
                    arrayList.add(zqc.F(cm.M(12.0f)));
                    arrayList.add(zqc.v(on6.M0(2131751552, null)));
                    wj3Var.U0(arrayList, wj3Var.c2);
                    byte b3 = 0;
                    if (wj3Var.t2) {
                        vj3Var.i();
                        int i = (wj3Var.w2 ? 1 : 0) + (wj3Var.x2 ? 1 : 0);
                        String str = vj3Var.b;
                        Locale locale = Locale.US;
                        zqc B = zqc.B(i + "/2", str, 100);
                        B.N(i == 2);
                        B.f = wj3Var.v2;
                        B.E = new tj3(wj3Var, kscVar, b3);
                        arrayList.add(B);
                        if (!wj3Var.v2) {
                            zqc A = zqc.A(101, on6.M0(2131745662, null));
                            A.N(wj3Var.w2);
                            A.i = 1;
                            arrayList.add(A);
                            zqc A2 = zqc.A(v18.m1, on6.M0(2131745661, null));
                            A2.N(wj3Var.x2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        wj3Var.U0(arrayList, vj3Var);
                        wj3Var.U0(arrayList, wj3Var.e2);
                    }
                    wj3Var.U0(arrayList, vj3Var2);
                    if (!wj3Var.b2 && vj3Var2.e()) {
                        if (wj3Var.a2) {
                            arrayList.add(zqc.E(null));
                            if (vj3Var2.d()) {
                                String G = on6.G(vj3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                zqc zqcVar = new zqc(42);
                                zqcVar.d = 0;
                                zqcVar.p = G;
                                arrayList.add(zqcVar);
                            } else {
                                String M0 = on6.M0(2131743245, null);
                                zqc zqcVar2 = new zqc(42);
                                zqcVar2.d = 0;
                                zqcVar2.p = M0;
                                arrayList.add(zqcVar2);
                            }
                            zqc H = zqc.H(0, on6.M0(2131743213, null));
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
                            String M02 = on6.M0(2131743212, null);
                            Locale locale2 = Locale.US;
                            zqc o = zqc.o(1, M02, i2 + "/10");
                            o.N(i2 > 0);
                            o.u = wj3Var.T0();
                            o.f = wj3Var.s2;
                            o.E = new ve((Object) wj3Var, i2, (Object) kscVar, (byte) 6);
                            arrayList.add(o);
                            if (!wj3Var.s2) {
                                zqc A3 = zqc.A(6, on6.M0(2131745205, null));
                                A3.N((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                zqc A4 = zqc.A(7, on6.M0(2131745202, null));
                                A4.N((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                zqc A5 = zqc.A(8, on6.M0(2131745207, null));
                                A5.N((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                zqc A6 = zqc.A(9, on6.M0(2131745206, null));
                                A6.N((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                zqc A7 = zqc.A(10, on6.M0(2131745201, null));
                                A7.N((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                zqc A8 = zqc.A(11, on6.M0(2131745204, null));
                                A8.N((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                zqc A9 = zqc.A(12, on6.M0(2131745203, null));
                                A9.N((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                zqc A10 = zqc.A(13, on6.M0(2131745200, null));
                                A10.N((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                zqc A11 = zqc.A(14, on6.M0(2131743234, null));
                                A11.N((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                zqc A12 = zqc.A(15, on6.M0(2131743209, null));
                                A12.N((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            zqc H2 = zqc.H(2, on6.M0(2131743233, null));
                            H2.N((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            H2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(H2);
                            zqc H3 = zqc.H(3, on6.M0(2131743214, null));
                            H3.N((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            H3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(H3);
                            zqc H4 = zqc.H(4, on6.M0(2131743238, null));
                            H4.N((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            H4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(H4);
                            if (wj3Var.U1) {
                                zqc H5 = zqc.H(5, on6.M0(2131751659, null));
                                H5.N((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                H5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(H5);
                            }
                        }
                        if (wj3Var.i2) {
                            boolean d = vj3Var2.d();
                            boolean z = wj3Var.a2;
                            String M03 = on6.M0(!d ? z ? 2131751438 : 2131751436 : z ? 2131751437 : 2131751435, null);
                            zqc zqcVar3 = new zqc(38);
                            zqcVar3.d = 1;
                            zqcVar3.p = M03;
                            zqcVar3.f = !wj3Var.a2;
                            zqcVar3.r = true;
                            arrayList.add(zqcVar3);
                            objArr = false;
                            if (wj3Var.k2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(zqc.F(cm.M(12.0f)));
                                }
                                String M04 = on6.M0(2131751922, null);
                                zqc zqcVar4 = new zqc(39);
                                zqcVar4.d = v18.n1;
                                zqcVar4.m = M04;
                                zqcVar4.A = 0;
                                zqcVar4.N(wj3Var.j2);
                                arrayList.add(zqcVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = wj3Var.l2;
                                arrayList.add(zqc.D(v18.o1, cm.G2(cm.Q2(on6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new qj3(wj3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (wj3Var.k2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    wj3Var.l2 = participantJoinedChats2;
                    wj3Var.R1.O(true);
                    break;
                }
                break;
        }
    }
}

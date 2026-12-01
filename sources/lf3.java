// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf3 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf3 b;

    public /* synthetic */ lf3(sf3 sf3Var, byte b) {
        this.a = b;
        this.b = sf3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // lhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        sf3 sf3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                oec oecVar = (oec) obj2;
                rf3 rf3Var = sf3Var.a2;
                rf3 rf3Var2 = sf3Var.c2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = sf3Var.n2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = sf3Var.m2;
                if (sf3Var.S1 != null) {
                    arrayList.add(fdc.E(gl.M(12.0f)));
                    arrayList.add(fdc.v(ve6.M0(2131751550, null)));
                    sf3Var.U0(arrayList, sf3Var.Z1);
                    byte b3 = 0;
                    if (sf3Var.q2) {
                        rf3Var.i();
                        int i = (sf3Var.t2 ? 1 : 0) + (sf3Var.u2 ? 1 : 0);
                        String str = rf3Var.b;
                        Locale locale = Locale.US;
                        fdc B = fdc.B(i + "/2", str, 100);
                        B.M(i == 2);
                        B.f = sf3Var.s2;
                        B.E = new pf3(sf3Var, oecVar, b3);
                        arrayList.add(B);
                        if (!sf3Var.s2) {
                            fdc A = fdc.A(101, ve6.M0(2131745778, null));
                            A.M(sf3Var.t2);
                            A.i = 1;
                            arrayList.add(A);
                            fdc A2 = fdc.A(nr7.m1, ve6.M0(2131745777, null));
                            A2.M(sf3Var.u2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        sf3Var.U0(arrayList, rf3Var);
                        sf3Var.U0(arrayList, sf3Var.b2);
                    }
                    sf3Var.U0(arrayList, rf3Var2);
                    if (!sf3Var.Y1 && rf3Var2.e()) {
                        if (sf3Var.X1) {
                            arrayList.add(fdc.D(null));
                            if (rf3Var2.d()) {
                                String G = ve6.G(rf3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                fdc fdcVar = new fdc(42);
                                fdcVar.d = 0;
                                fdcVar.p = G;
                                arrayList.add(fdcVar);
                            } else {
                                String M0 = ve6.M0(2131743370, null);
                                fdc fdcVar2 = new fdc(42);
                                fdcVar2.d = 0;
                                fdcVar2.p = M0;
                                arrayList.add(fdcVar2);
                            }
                            fdc G2 = fdc.G(0, ve6.M0(2131743338, null));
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
                            String M02 = ve6.M0(2131743337, null);
                            Locale locale2 = Locale.US;
                            fdc o = fdc.o(1, M02, i2 + "/10");
                            o.M(i2 > 0);
                            o.u = sf3Var.T0();
                            o.f = sf3Var.p2;
                            o.E = new zd((Object) sf3Var, i2, (Object) oecVar, (byte) 6);
                            arrayList.add(o);
                            if (!sf3Var.p2) {
                                fdc A3 = fdc.A(6, ve6.M0(2131745327, null));
                                A3.M((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                fdc A4 = fdc.A(7, ve6.M0(2131745324, null));
                                A4.M((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                fdc A5 = fdc.A(8, ve6.M0(2131745329, null));
                                A5.M((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                fdc A6 = fdc.A(9, ve6.M0(2131745328, null));
                                A6.M((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                fdc A7 = fdc.A(10, ve6.M0(2131745323, null));
                                A7.M((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                fdc A8 = fdc.A(11, ve6.M0(2131745326, null));
                                A8.M((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                fdc A9 = fdc.A(12, ve6.M0(2131745325, null));
                                A9.M((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                fdc A10 = fdc.A(13, ve6.M0(2131745322, null));
                                A10.M((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                fdc A11 = fdc.A(14, ve6.M0(2131743359, null));
                                A11.M((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                fdc A12 = fdc.A(15, ve6.M0(2131743334, null));
                                A12.M((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            fdc G3 = fdc.G(2, ve6.M0(2131743358, null));
                            G3.M((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            G3.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(G3);
                            fdc G4 = fdc.G(3, ve6.M0(2131743339, null));
                            G4.M((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            G4.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(G4);
                            fdc G5 = fdc.G(4, ve6.M0(2131743363, null));
                            G5.M((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            G5.u = tL_chatBannedRights2.change_info;
                            arrayList.add(G5);
                            if (sf3Var.R1) {
                                fdc G6 = fdc.G(5, ve6.M0(2131751657, null));
                                G6.M((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                G6.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(G6);
                            }
                        }
                        if (sf3Var.f2) {
                            boolean d = rf3Var2.d();
                            boolean z = sf3Var.X1;
                            String M03 = ve6.M0(!d ? z ? 2131751436 : 2131751434 : z ? 2131751435 : 2131751433, null);
                            fdc fdcVar3 = new fdc(38);
                            fdcVar3.d = 1;
                            fdcVar3.p = M03;
                            fdcVar3.f = !sf3Var.X1;
                            fdcVar3.r = true;
                            arrayList.add(fdcVar3);
                            objArr = false;
                            if (sf3Var.h2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(fdc.E(gl.M(12.0f)));
                                }
                                String M04 = ve6.M0(2131751920, null);
                                fdc fdcVar4 = new fdc(39);
                                fdcVar4.d = nr7.n1;
                                fdcVar4.m = M04;
                                fdcVar4.A = 0;
                                fdcVar4.M(sf3Var.g2);
                                arrayList.add(fdcVar4);
                                TL_communities.ParticipantJoinedChats participantJoinedChats = sf3Var.i2;
                                arrayList.add(fdc.C(nr7.o1, gl.E2(gl.O2(ve6.G(participantJoinedChats != null ? participantJoinedChats.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new mf3(sf3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (sf3Var.h2 == 0) {
                    }
                }
                break;
            default:
                TL_communities.ParticipantJoinedChats participantJoinedChats2 = (TL_communities.ParticipantJoinedChats) obj;
                if (participantJoinedChats2 != null) {
                    sf3Var.i2 = participantJoinedChats2;
                    sf3Var.O1.O(true);
                    break;
                }
                break;
        }
    }
}

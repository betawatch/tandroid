// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk3 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk3 b;

    public /* synthetic */ lk3(tk3 tk3Var, byte b) {
        this.a = b;
        this.b = tk3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // jhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        tk3 tk3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                wde wdeVar = (wde) obj2;
                sk3 sk3Var = tk3Var.d2;
                sk3 sk3Var2 = tk3Var.f2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = tk3Var.q2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = tk3Var.p2;
                if (tk3Var.V1 != null) {
                    arrayList.add(lce.F(an.M(12.0f)));
                    arrayList.add(lce.v(qo6.M0(2131751516, null)));
                    tk3Var.V0(arrayList, tk3Var.c2);
                    byte b3 = 0;
                    if (tk3Var.t2) {
                        sk3Var.i();
                        int i = (tk3Var.w2 ? 1 : 0) + (tk3Var.x2 ? 1 : 0);
                        String str = sk3Var.b;
                        Locale locale = Locale.US;
                        lce B = lce.B(i + "/2", str, 100);
                        B.N(i == 2);
                        B.f = tk3Var.v2;
                        B.E = new qk3(tk3Var, wdeVar, b3);
                        arrayList.add(B);
                        if (!tk3Var.v2) {
                            lce A = lce.A(101, qo6.M0(2131745620, null));
                            A.N(tk3Var.w2);
                            A.i = 1;
                            arrayList.add(A);
                            lce A2 = lce.A(e38.m1, qo6.M0(2131745619, null));
                            A2.N(tk3Var.x2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        tk3Var.V0(arrayList, sk3Var);
                        tk3Var.V0(arrayList, tk3Var.e2);
                    }
                    tk3Var.V0(arrayList, sk3Var2);
                    if (!tk3Var.b2 && sk3Var2.e()) {
                        if (tk3Var.a2) {
                            arrayList.add(lce.E(null));
                            if (sk3Var2.d()) {
                                String G = qo6.G(sk3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                lce lceVar = new lce(42);
                                lceVar.d = 0;
                                lceVar.p = G;
                                arrayList.add(lceVar);
                            } else {
                                String M0 = qo6.M0(2131743172, null);
                                lce lceVar2 = new lce(42);
                                lceVar2.d = 0;
                                lceVar2.p = M0;
                                arrayList.add(lceVar2);
                            }
                            lce H = lce.H(0, qo6.M0(2131743140, null));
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
                            String M02 = qo6.M0(2131743139, null);
                            Locale locale2 = Locale.US;
                            lce o = lce.o(1, M02, i2 + "/10");
                            o.N(i2 > 0);
                            o.u = tk3Var.U0();
                            o.f = tk3Var.s2;
                            o.E = new vf((Object) tk3Var, i2, (Object) wdeVar, (byte) 6);
                            arrayList.add(o);
                            if (!tk3Var.s2) {
                                lce A3 = lce.A(6, qo6.M0(2131745163, null));
                                A3.N((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                lce A4 = lce.A(7, qo6.M0(2131745160, null));
                                A4.N((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                lce A5 = lce.A(8, qo6.M0(2131745165, null));
                                A5.N((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                lce A6 = lce.A(9, qo6.M0(2131745164, null));
                                A6.N((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                lce A7 = lce.A(10, qo6.M0(2131745159, null));
                                A7.N((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                lce A8 = lce.A(11, qo6.M0(2131745162, null));
                                A8.N((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                lce A9 = lce.A(12, qo6.M0(2131745161, null));
                                A9.N((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                lce A10 = lce.A(13, qo6.M0(2131745158, null));
                                A10.N((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                lce A11 = lce.A(14, qo6.M0(2131743161, null));
                                A11.N((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                lce A12 = lce.A(15, qo6.M0(2131743136, null));
                                A12.N((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            lce H2 = lce.H(2, qo6.M0(2131743160, null));
                            H2.N((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            H2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(H2);
                            lce H3 = lce.H(3, qo6.M0(2131743141, null));
                            H3.N((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            H3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(H3);
                            lce H4 = lce.H(4, qo6.M0(2131743165, null));
                            H4.N((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            H4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(H4);
                            if (tk3Var.U1) {
                                lce H5 = lce.H(5, qo6.M0(2131751623, null));
                                H5.N((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                H5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(H5);
                            }
                        }
                        if (tk3Var.i2) {
                            boolean d = sk3Var2.d();
                            boolean z = tk3Var.a2;
                            String M03 = qo6.M0(!d ? z ? 2131751402 : 2131751400 : z ? 2131751401 : 2131751399, null);
                            lce lceVar3 = new lce(38);
                            lceVar3.d = 1;
                            lceVar3.p = M03;
                            lceVar3.f = !tk3Var.a2;
                            lceVar3.r = true;
                            arrayList.add(lceVar3);
                            objArr = false;
                            if (tk3Var.k2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(lce.F(an.M(12.0f)));
                                }
                                String M04 = qo6.M0(2131751886, null);
                                lce lceVar4 = new lce(39);
                                lceVar4.d = e38.n1;
                                lceVar4.m = M04;
                                lceVar4.A = 0;
                                lceVar4.N(tk3Var.j2);
                                arrayList.add(lceVar4);
                                yic yicVar = tk3Var.l2;
                                arrayList.add(lce.D(e38.o1, an.I2(an.S2(qo6.G(yicVar != null ? yicVar.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new mk3(tk3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (tk3Var.k2 == 0) {
                    }
                }
                break;
            default:
                yic yicVar2 = (yic) obj;
                if (yicVar2 != null) {
                    tk3Var.l2 = yicVar2;
                    tk3Var.R1.O(true);
                    break;
                }
                break;
        }
    }
}

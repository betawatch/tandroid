// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kk3 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk3 b;

    public /* synthetic */ kk3(sk3 sk3Var, byte b) {
        this.a = b;
        this.b = sk3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // xfe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        sk3 sk3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kce kceVar = (kce) obj2;
                rk3 rk3Var = sk3Var.d2;
                rk3 rk3Var2 = sk3Var.f2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = sk3Var.q2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = sk3Var.p2;
                if (sk3Var.V1 != null) {
                    arrayList.add(zae.F(an.M(12.0f)));
                    arrayList.add(zae.v(oo6.M0(2131751516, null)));
                    sk3Var.V0(arrayList, sk3Var.c2);
                    byte b3 = 0;
                    if (sk3Var.t2) {
                        rk3Var.i();
                        int i = (sk3Var.w2 ? 1 : 0) + (sk3Var.x2 ? 1 : 0);
                        String str = rk3Var.b;
                        Locale locale = Locale.US;
                        zae B = zae.B(i + "/2", str, 100);
                        B.N(i == 2);
                        B.f = sk3Var.v2;
                        B.E = new pk3(sk3Var, kceVar, b3);
                        arrayList.add(B);
                        if (!sk3Var.v2) {
                            zae A = zae.A(101, oo6.M0(2131745620, null));
                            A.N(sk3Var.w2);
                            A.i = 1;
                            arrayList.add(A);
                            zae A2 = zae.A(q28.m1, oo6.M0(2131745619, null));
                            A2.N(sk3Var.x2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        sk3Var.V0(arrayList, rk3Var);
                        sk3Var.V0(arrayList, sk3Var.e2);
                    }
                    sk3Var.V0(arrayList, rk3Var2);
                    if (!sk3Var.b2 && rk3Var2.e()) {
                        if (sk3Var.a2) {
                            arrayList.add(zae.E(null));
                            if (rk3Var2.d()) {
                                String G = oo6.G(rk3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                zae zaeVar = new zae(42);
                                zaeVar.d = 0;
                                zaeVar.p = G;
                                arrayList.add(zaeVar);
                            } else {
                                String M0 = oo6.M0(2131743172, null);
                                zae zaeVar2 = new zae(42);
                                zaeVar2.d = 0;
                                zaeVar2.p = M0;
                                arrayList.add(zaeVar2);
                            }
                            zae H = zae.H(0, oo6.M0(2131743140, null));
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
                            String M02 = oo6.M0(2131743139, null);
                            Locale locale2 = Locale.US;
                            zae o = zae.o(1, M02, i2 + "/10");
                            o.N(i2 > 0);
                            o.u = sk3Var.U0();
                            o.f = sk3Var.s2;
                            o.E = new vf((Object) sk3Var, i2, (Object) kceVar, (byte) 6);
                            arrayList.add(o);
                            if (!sk3Var.s2) {
                                zae A3 = zae.A(6, oo6.M0(2131745163, null));
                                A3.N((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                zae A4 = zae.A(7, oo6.M0(2131745160, null));
                                A4.N((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                zae A5 = zae.A(8, oo6.M0(2131745165, null));
                                A5.N((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                zae A6 = zae.A(9, oo6.M0(2131745164, null));
                                A6.N((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                zae A7 = zae.A(10, oo6.M0(2131745159, null));
                                A7.N((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                zae A8 = zae.A(11, oo6.M0(2131745162, null));
                                A8.N((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                zae A9 = zae.A(12, oo6.M0(2131745161, null));
                                A9.N((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                zae A10 = zae.A(13, oo6.M0(2131745158, null));
                                A10.N((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                zae A11 = zae.A(14, oo6.M0(2131743161, null));
                                A11.N((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                zae A12 = zae.A(15, oo6.M0(2131743136, null));
                                A12.N((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            zae H2 = zae.H(2, oo6.M0(2131743160, null));
                            H2.N((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            H2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(H2);
                            zae H3 = zae.H(3, oo6.M0(2131743141, null));
                            H3.N((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            H3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(H3);
                            zae H4 = zae.H(4, oo6.M0(2131743165, null));
                            H4.N((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            H4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(H4);
                            if (sk3Var.U1) {
                                zae H5 = zae.H(5, oo6.M0(2131751623, null));
                                H5.N((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                H5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(H5);
                            }
                        }
                        if (sk3Var.i2) {
                            boolean d = rk3Var2.d();
                            boolean z = sk3Var.a2;
                            String M03 = oo6.M0(!d ? z ? 2131751402 : 2131751400 : z ? 2131751401 : 2131751399, null);
                            zae zaeVar3 = new zae(38);
                            zaeVar3.d = 1;
                            zaeVar3.p = M03;
                            zaeVar3.f = !sk3Var.a2;
                            zaeVar3.r = true;
                            arrayList.add(zaeVar3);
                            objArr = false;
                            if (sk3Var.k2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(zae.F(an.M(12.0f)));
                                }
                                String M04 = oo6.M0(2131751886, null);
                                zae zaeVar4 = new zae(39);
                                zaeVar4.d = q28.n1;
                                zaeVar4.m = M04;
                                zaeVar4.A = 0;
                                zaeVar4.N(sk3Var.j2);
                                arrayList.add(zaeVar4);
                                qhc qhcVar = sk3Var.l2;
                                arrayList.add(zae.D(q28.o1, an.I2(an.S2(oo6.G(qhcVar != null ? qhcVar.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new lk3(sk3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (sk3Var.k2 == 0) {
                    }
                }
                break;
            default:
                qhc qhcVar2 = (qhc) obj;
                if (qhcVar2 != null) {
                    sk3Var.l2 = qhcVar2;
                    sk3Var.R1.O(true);
                    break;
                }
                break;
        }
    }
}

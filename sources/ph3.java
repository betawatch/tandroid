// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph3 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xh3 b;

    public /* synthetic */ ph3(xh3 xh3Var, byte b) {
        this.a = b;
        this.b = xh3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // w7f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        xh3 xh3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                o4f o4fVar = (o4f) obj2;
                wh3 wh3Var = xh3Var.d2;
                wh3 wh3Var2 = xh3Var.f2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = xh3Var.q2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = xh3Var.p2;
                if (xh3Var.V1 != null) {
                    arrayList.add(d3f.F(nm.M(12.0f)));
                    arrayList.add(d3f.v(ki6.M0(2131751516, null)));
                    xh3Var.V0(arrayList, xh3Var.c2);
                    byte b3 = 0;
                    if (xh3Var.t2) {
                        wh3Var.i();
                        int i = (xh3Var.w2 ? 1 : 0) + (xh3Var.x2 ? 1 : 0);
                        String str = wh3Var.b;
                        Locale locale = Locale.US;
                        d3f B = d3f.B(i + "/2", str, 100);
                        B.N(i == 2);
                        B.f = xh3Var.v2;
                        B.E = new uh3(xh3Var, o4fVar, b3);
                        arrayList.add(B);
                        if (!xh3Var.v2) {
                            d3f A = d3f.A(101, ki6.M0(2131745620, null));
                            A.N(xh3Var.w2);
                            A.i = 1;
                            arrayList.add(A);
                            d3f A2 = d3f.A(yv7.m1, ki6.M0(2131745619, null));
                            A2.N(xh3Var.x2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        xh3Var.V0(arrayList, wh3Var);
                        xh3Var.V0(arrayList, xh3Var.e2);
                    }
                    xh3Var.V0(arrayList, wh3Var2);
                    if (!xh3Var.b2 && wh3Var2.e()) {
                        if (xh3Var.a2) {
                            arrayList.add(d3f.E(null));
                            if (wh3Var2.d()) {
                                String G = ki6.G(wh3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                d3f d3fVar = new d3f(42);
                                d3fVar.d = 0;
                                d3fVar.p = G;
                                arrayList.add(d3fVar);
                            } else {
                                String M0 = ki6.M0(2131743172, null);
                                d3f d3fVar2 = new d3f(42);
                                d3fVar2.d = 0;
                                d3fVar2.p = M0;
                                arrayList.add(d3fVar2);
                            }
                            d3f H = d3f.H(0, ki6.M0(2131743140, null));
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
                            String M02 = ki6.M0(2131743139, null);
                            Locale locale2 = Locale.US;
                            d3f o = d3f.o(1, M02, i2 + "/10");
                            o.N(i2 > 0);
                            o.u = xh3Var.U0();
                            o.f = xh3Var.s2;
                            o.E = new yf((Object) xh3Var, i2, (Object) o4fVar, (byte) 6);
                            arrayList.add(o);
                            if (!xh3Var.s2) {
                                d3f A3 = d3f.A(6, ki6.M0(2131745163, null));
                                A3.N((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                d3f A4 = d3f.A(7, ki6.M0(2131745160, null));
                                A4.N((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                d3f A5 = d3f.A(8, ki6.M0(2131745165, null));
                                A5.N((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                d3f A6 = d3f.A(9, ki6.M0(2131745164, null));
                                A6.N((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                d3f A7 = d3f.A(10, ki6.M0(2131745159, null));
                                A7.N((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                d3f A8 = d3f.A(11, ki6.M0(2131745162, null));
                                A8.N((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                d3f A9 = d3f.A(12, ki6.M0(2131745161, null));
                                A9.N((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                d3f A10 = d3f.A(13, ki6.M0(2131745158, null));
                                A10.N((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                d3f A11 = d3f.A(14, ki6.M0(2131743161, null));
                                A11.N((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                d3f A12 = d3f.A(15, ki6.M0(2131743136, null));
                                A12.N((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            d3f H2 = d3f.H(2, ki6.M0(2131743160, null));
                            H2.N((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            H2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(H2);
                            d3f H3 = d3f.H(3, ki6.M0(2131743141, null));
                            H3.N((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            H3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(H3);
                            d3f H4 = d3f.H(4, ki6.M0(2131743165, null));
                            H4.N((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            H4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(H4);
                            if (xh3Var.U1) {
                                d3f H5 = d3f.H(5, ki6.M0(2131751623, null));
                                H5.N((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                H5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(H5);
                            }
                        }
                        if (xh3Var.i2) {
                            boolean d = wh3Var2.d();
                            boolean z = xh3Var.a2;
                            String M03 = ki6.M0(!d ? z ? 2131751402 : 2131751400 : z ? 2131751401 : 2131751399, null);
                            d3f d3fVar3 = new d3f(38);
                            d3fVar3.d = 1;
                            d3fVar3.p = M03;
                            d3fVar3.f = !xh3Var.a2;
                            d3fVar3.r = true;
                            arrayList.add(d3fVar3);
                            objArr = false;
                            if (xh3Var.k2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(d3f.F(nm.M(12.0f)));
                                }
                                String M04 = ki6.M0(2131751886, null);
                                d3f d3fVar4 = new d3f(39);
                                d3fVar4.d = yv7.n1;
                                d3fVar4.m = M04;
                                d3fVar4.A = 0;
                                d3fVar4.N(xh3Var.j2);
                                arrayList.add(d3fVar4);
                                a7d a7dVar = xh3Var.l2;
                                arrayList.add(d3f.D(yv7.o1, nm.I2(nm.S2(ki6.G(a7dVar != null ? a7dVar.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new qh3(xh3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (xh3Var.k2 == 0) {
                    }
                }
                break;
            default:
                a7d a7dVar2 = (a7d) obj;
                if (a7dVar2 != null) {
                    xh3Var.l2 = a7dVar2;
                    xh3Var.R1.O(true);
                    break;
                }
                break;
        }
    }
}

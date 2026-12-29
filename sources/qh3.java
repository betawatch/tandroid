// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh3 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh3 b;

    public /* synthetic */ qh3(yh3 yh3Var, byte b) {
        this.a = b;
        this.b = yh3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    @Override // nbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object[] objArr;
        byte b = this.a;
        yh3 yh3Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                f8f f8fVar = (f8f) obj2;
                xh3 xh3Var = yh3Var.d2;
                xh3 xh3Var2 = yh3Var.f2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = yh3Var.q2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = yh3Var.p2;
                if (yh3Var.V1 != null) {
                    arrayList.add(v6f.F(nm.M(12.0f)));
                    arrayList.add(v6f.v(fj6.M0(2131751516, null)));
                    yh3Var.V0(arrayList, yh3Var.c2);
                    byte b3 = 0;
                    if (yh3Var.t2) {
                        xh3Var.i();
                        int i = (yh3Var.w2 ? 1 : 0) + (yh3Var.x2 ? 1 : 0);
                        String str = xh3Var.b;
                        Locale locale = Locale.US;
                        v6f B = v6f.B(i + "/2", str, 100);
                        B.N(i == 2);
                        B.f = yh3Var.v2;
                        B.E = new vh3(yh3Var, f8fVar, b3);
                        arrayList.add(B);
                        if (!yh3Var.v2) {
                            v6f A = v6f.A(101, fj6.M0(2131745587, null));
                            A.N(yh3Var.w2);
                            A.i = 1;
                            arrayList.add(A);
                            v6f A2 = v6f.A(ex7.m1, fj6.M0(2131745586, null));
                            A2.N(yh3Var.x2);
                            A2.i = 1;
                            arrayList.add(A2);
                        }
                    } else {
                        yh3Var.V0(arrayList, xh3Var);
                        yh3Var.V0(arrayList, yh3Var.e2);
                    }
                    yh3Var.V0(arrayList, xh3Var2);
                    if (!yh3Var.b2 && xh3Var2.e()) {
                        if (yh3Var.a2) {
                            arrayList.add(v6f.E(null));
                            if (xh3Var2.d()) {
                                String G = fj6.G(xh3Var2.i, "UserRestrictionsCanDoUsers", new Object[0]);
                                v6f v6fVar = new v6f(42);
                                v6fVar.d = 0;
                                v6fVar.p = G;
                                arrayList.add(v6fVar);
                            } else {
                                String M0 = fj6.M0(2131743138, null);
                                v6f v6fVar2 = new v6f(42);
                                v6fVar2.d = 0;
                                v6fVar2.p = M0;
                                arrayList.add(v6fVar2);
                            }
                            v6f H = v6f.H(0, fj6.M0(2131743106, null));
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
                            String M02 = fj6.M0(2131743105, null);
                            Locale locale2 = Locale.US;
                            v6f o = v6f.o(1, M02, i2 + "/10");
                            o.N(i2 > 0);
                            o.u = yh3Var.U0();
                            o.f = yh3Var.s2;
                            o.E = new yf((Object) yh3Var, i2, (Object) f8fVar, (byte) 6);
                            arrayList.add(o);
                            if (!yh3Var.s2) {
                                v6f A3 = v6f.A(6, fj6.M0(2131745130, null));
                                A3.N((tL_chatBannedRights.send_photos || tL_chatBannedRights2.send_photos) ? false : true);
                                A3.u = tL_chatBannedRights2.send_photos;
                                A3.i = 1;
                                arrayList.add(A3);
                                v6f A4 = v6f.A(7, fj6.M0(2131745127, null));
                                A4.N((tL_chatBannedRights.send_videos || tL_chatBannedRights2.send_videos) ? false : true);
                                A4.u = tL_chatBannedRights2.send_videos;
                                A4.i = 1;
                                arrayList.add(A4);
                                v6f A5 = v6f.A(8, fj6.M0(2131745132, null));
                                A5.N((tL_chatBannedRights.send_docs || tL_chatBannedRights2.send_docs) ? false : true);
                                A5.u = tL_chatBannedRights2.send_docs;
                                A5.i = 1;
                                arrayList.add(A5);
                                v6f A6 = v6f.A(9, fj6.M0(2131745131, null));
                                A6.N((tL_chatBannedRights.send_audios || tL_chatBannedRights2.send_audios) ? false : true);
                                A6.u = tL_chatBannedRights2.send_audios;
                                A6.i = 1;
                                arrayList.add(A6);
                                v6f A7 = v6f.A(10, fj6.M0(2131745126, null));
                                A7.N((tL_chatBannedRights.send_voices || tL_chatBannedRights2.send_voices) ? false : true);
                                A7.u = tL_chatBannedRights2.send_voices;
                                A7.i = 1;
                                arrayList.add(A7);
                                v6f A8 = v6f.A(11, fj6.M0(2131745129, null));
                                A8.N((tL_chatBannedRights.send_roundvideos || tL_chatBannedRights2.send_roundvideos) ? false : true);
                                A8.u = tL_chatBannedRights2.send_roundvideos;
                                A8.i = 1;
                                arrayList.add(A8);
                                v6f A9 = v6f.A(12, fj6.M0(2131745128, null));
                                A9.N((tL_chatBannedRights.send_stickers || tL_chatBannedRights2.send_stickers) ? false : true);
                                A9.u = tL_chatBannedRights2.send_stickers;
                                A9.i = 1;
                                arrayList.add(A9);
                                v6f A10 = v6f.A(13, fj6.M0(2131745125, null));
                                A10.N((tL_chatBannedRights.send_polls || tL_chatBannedRights2.send_polls) ? false : true);
                                A10.u = tL_chatBannedRights2.send_polls;
                                A10.i = 1;
                                arrayList.add(A10);
                                v6f A11 = v6f.A(14, fj6.M0(2131743127, null));
                                A11.N((tL_chatBannedRights.embed_links || tL_chatBannedRights2.embed_links || tL_chatBannedRights.send_plain || tL_chatBannedRights2.send_plain) ? false : true);
                                A11.u = tL_chatBannedRights2.embed_links;
                                A11.i = 1;
                                arrayList.add(A11);
                                v6f A12 = v6f.A(15, fj6.M0(2131743102, null));
                                A12.N((tL_chatBannedRights.send_reactions || tL_chatBannedRights2.send_reactions) ? false : true);
                                A12.u = tL_chatBannedRights2.send_reactions;
                                A12.i = 1;
                                arrayList.add(A12);
                            }
                            v6f H2 = v6f.H(2, fj6.M0(2131743126, null));
                            H2.N((tL_chatBannedRights.invite_users || tL_chatBannedRights2.invite_users) ? false : true);
                            H2.u = tL_chatBannedRights2.invite_users;
                            arrayList.add(H2);
                            v6f H3 = v6f.H(3, fj6.M0(2131743107, null));
                            H3.N((tL_chatBannedRights.pin_messages || tL_chatBannedRights2.pin_messages) ? false : true);
                            H3.u = tL_chatBannedRights2.pin_messages;
                            arrayList.add(H3);
                            v6f H4 = v6f.H(4, fj6.M0(2131743131, null));
                            H4.N((tL_chatBannedRights.change_info || tL_chatBannedRights2.change_info) ? false : true);
                            H4.u = tL_chatBannedRights2.change_info;
                            arrayList.add(H4);
                            if (yh3Var.U1) {
                                v6f H5 = v6f.H(5, fj6.M0(2131751623, null));
                                H5.N((tL_chatBannedRights.manage_topics || tL_chatBannedRights2.manage_topics) ? false : true);
                                H5.u = tL_chatBannedRights2.manage_topics;
                                arrayList.add(H5);
                            }
                        }
                        if (yh3Var.i2) {
                            boolean d = xh3Var2.d();
                            boolean z = yh3Var.a2;
                            String M03 = fj6.M0(!d ? z ? 2131751402 : 2131751400 : z ? 2131751401 : 2131751399, null);
                            v6f v6fVar3 = new v6f(38);
                            v6fVar3.d = 1;
                            v6fVar3.p = M03;
                            v6fVar3.f = !yh3Var.a2;
                            v6fVar3.r = true;
                            arrayList.add(v6fVar3);
                            objArr = false;
                            if (yh3Var.k2 == 0) {
                                if (objArr != false) {
                                    arrayList.add(v6f.F(nm.M(12.0f)));
                                }
                                String M04 = fj6.M0(2131751886, null);
                                v6f v6fVar4 = new v6f(39);
                                v6fVar4.d = ex7.n1;
                                v6fVar4.m = M04;
                                v6fVar4.A = 0;
                                v6fVar4.N(yh3Var.j2);
                                arrayList.add(v6fVar4);
                                t9d t9dVar = yh3Var.l2;
                                arrayList.add(v6f.D(ex7.o1, nm.I2(nm.S2(fj6.G(t9dVar != null ? t9dVar.joined_chat_ids.size() : 1, "CommunityBanFromCommunityInfo", new Object[0]), -1, 0, new rh3(yh3Var, b2), null), true)));
                                break;
                            }
                        }
                    }
                    objArr = true;
                    if (yh3Var.k2 == 0) {
                    }
                }
                break;
            default:
                t9d t9dVar2 = (t9d) obj;
                if (t9dVar2 != null) {
                    yh3Var.l2 = t9dVar2;
                    yh3Var.R1.O(true);
                    break;
                }
                break;
        }
    }
}

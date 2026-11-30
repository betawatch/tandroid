// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gg2 extends k99 {
    public final Context c;
    public final /* synthetic */ kg2 d;

    public gg2(kg2 kg2Var, Context context) {
        this.d = kg2Var;
        this.c = context;
    }

    @Override // r99
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof qk6) {
            ((qk6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.L0) goto L33;
     */
    @Override // k99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i != 16) {
            kg2 kg2Var = this.d;
            if (i == 7 || i == 14) {
                return fd2.w(2, kg2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((qk6) na9Var.a).getCurrentObject();
                if (kg2Var.O != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = na9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == kg2Var.x0) {
                            return fd2.y(13, kg2Var.n);
                        }
                        if (b == kg2Var.J0) {
                            return fd2.y(2, kg2Var.n);
                        }
                    }
                    if (i != 13) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final TLObject E(int i) {
        kg2 kg2Var = this.d;
        int i2 = kg2Var.E0;
        if (i >= i2 && i < kg2Var.F0) {
            return (TLObject) kg2Var.F.get(i - i2);
        }
        int i3 = kg2Var.U0;
        if (i >= i3 && i < kg2Var.V0) {
            return (TLObject) kg2Var.H.get(i - i3);
        }
        int i4 = kg2Var.X0;
        if (i < i4 || i >= kg2Var.Y0) {
            return null;
        }
        return (TLObject) kg2Var.G.get(i - i4);
    }

    @Override // r99
    public final int b() {
        return this.d.d1;
    }

    @Override // r99
    public final int d(int i) {
        kg2 kg2Var = this.d;
        if (i == kg2Var.z0 || i == kg2Var.A0 || i == kg2Var.v0 || i == kg2Var.t0) {
            return 2;
        }
        if (i >= kg2Var.E0 && i < kg2Var.F0) {
            return 0;
        }
        if (i >= kg2Var.X0 && i < kg2Var.Y0) {
            return 0;
        }
        if (i >= kg2Var.U0 && i < kg2Var.V0) {
            return 0;
        }
        if (i == kg2Var.C0 || i == kg2Var.G0 || i == kg2Var.H0) {
            return 3;
        }
        if (i == kg2Var.D0 || i == kg2Var.S || i == kg2Var.N0 || i == kg2Var.s0 || i == kg2Var.p0) {
            return 5;
        }
        if (i == kg2Var.b1 || i == kg2Var.P0 || i == kg2Var.R0 || i == kg2Var.u0 || i == kg2Var.y0 || i == kg2Var.K0 || i == kg2Var.M0 || i == kg2Var.j1 || i == kg2Var.o0 || i == kg2Var.r0) {
            return 1;
        }
        if (i == kg2Var.c1) {
            return 4;
        }
        if (i == kg2Var.B0) {
            return 6;
        }
        if (i == kg2Var.g0 || i == kg2Var.h0 || i == kg2Var.m0 || i == kg2Var.i0 || i == kg2Var.j0 || i == kg2Var.T || i == kg2Var.e0 || i == kg2Var.f0 || i == kg2Var.l0 || i == kg2Var.Q0) {
            return 7;
        }
        if (i == kg2Var.Z0 || i == kg2Var.T0 || i == kg2Var.W0 || i == kg2Var.g1) {
            return 8;
        }
        if (i == kg2Var.O0) {
            return 9;
        }
        if (i == kg2Var.a1) {
            return 10;
        }
        if (i == kg2Var.f1) {
            return 11;
        }
        if (i == kg2Var.x0 || i == kg2Var.J0 || i == kg2Var.L0) {
            return 12;
        }
        if (kg2Var.o0(i)) {
            return 13;
        }
        if (i == kg2Var.U) {
            return 14;
        }
        if (i == kg2Var.S0) {
            return 15;
        }
        if (i == kg2Var.h1 || i == kg2Var.i1 || i == kg2Var.n0) {
            return 16;
        }
        return i == kg2Var.q0 ? 17 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:472:0x0867, code lost:
    
        if (r3.n.megagroup == false) goto L474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x0880, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:695:0x087e, code lost:
    
        if (r3.n.megagroup == false) goto L474;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x0bd6  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        int i2;
        Object[] objArr;
        long j;
        boolean z;
        long j2;
        int i3;
        boolean z2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        boolean z3;
        long j3;
        long j4;
        boolean z4;
        int i4;
        Object[] objArr2;
        TLObject M0;
        boolean z5;
        CharSequence charSequence;
        TLRPC.User X1;
        CharSequence M02;
        boolean z6;
        CharSequence charSequence2;
        CharSequence charSequence3;
        TLRPC.User X12;
        int i5;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        kg2 kg2Var = this.d;
        int i6 = na9Var.f;
        View view = na9Var.a;
        CharSequence charSequence4 = "";
        int i7 = R.drawable.permission_locked;
        r13 = true;
        r13 = true;
        boolean z7 = true;
        switch (i6) {
            case 0:
                qk6 qk6Var = (qk6) view;
                qk6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < kg2Var.E0 || i >= (i2 = kg2Var.F0)) {
                    if (i >= kg2Var.U0 && i < (i2 = kg2Var.V0)) {
                        if (fd2.T(kg2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = kg2Var.Y0;
                    }
                    objArr = false;
                } else {
                    if (fd2.T(kg2Var.n)) {
                        break;
                    }
                    objArr = false;
                }
                if (E instanceof TLRPC.User) {
                    long j5 = ((TLRPC.User) E).id;
                    z = false;
                    z2 = false;
                    i3 = 0;
                    z3 = false;
                    j = 0;
                    j2 = 0;
                    tL_chatBannedRights = null;
                    j3 = j5;
                    j4 = 0;
                } else if (E instanceof TLRPC.ChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
                    long B1 = y57.B1(channelParticipant.peer);
                    j = 0;
                    long j6 = channelParticipant.kicked_by;
                    j4 = channelParticipant.promoted_by;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = channelParticipant.banned_rights;
                    int i8 = channelParticipant.date;
                    boolean z8 = channelParticipant instanceof TLRPC.TL_channelParticipantBanned;
                    boolean z9 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                    z = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                    tL_chatBannedRights = tL_chatBannedRights3;
                    z2 = z9;
                    j3 = B1;
                    j2 = j6;
                    i3 = i8;
                    z3 = z8;
                } else {
                    j = 0;
                    if (E instanceof TLRPC.ChatParticipant) {
                        TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) E;
                        long j7 = chatParticipant.user_id;
                        int i9 = chatParticipant.date;
                        boolean z10 = chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                        z = chatParticipant instanceof TLRPC.TL_chatParticipantAdmin;
                        j2 = 0;
                        i3 = i9;
                        z2 = z10;
                        tL_chatBannedRights = null;
                        z3 = false;
                        j3 = j7;
                        j4 = 0;
                    }
                }
                if (j3 > j) {
                    z4 = z;
                    M0 = kg2Var.getMessagesController().X1(Long.valueOf(j3));
                    i4 = i2;
                    objArr2 = objArr;
                } else {
                    z4 = z;
                    i4 = i2;
                    objArr2 = objArr;
                    M0 = kg2Var.getMessagesController().M0(Long.valueOf(-j3));
                }
                if (M0 != null) {
                    int i10 = kg2Var.O;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    qk6Var.c(M0, null, (!objArr2 == true || i3 == 0) ? null : sc6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z4 || (X1 = kg2Var.getMessagesController().X1(Long.valueOf(j4))) == null) {
                                        z5 = false;
                                        charSequence = null;
                                    } else if (X1.id == j3) {
                                        M02 = sc6.M0(2131752485, null);
                                    } else {
                                        z5 = false;
                                        charSequence = sc6.a0(null, null, 2131751265, cec.r(X1));
                                    }
                                    qk6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                                    break;
                                } else {
                                    M02 = sc6.M0(2131752389, null);
                                }
                                charSequence = M02;
                                z5 = false;
                                qk6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                            }
                        } else {
                            if (!z3 || (X12 = kg2Var.getMessagesController().X1(Long.valueOf(j2))) == null) {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = null;
                            } else {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = sc6.a0(null, null, 2131743379, cec.r(X12));
                            }
                            qk6Var.c(M0, charSequence2, charSequence3, i != i4 + (-1) ? z6 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights != null) {
                            StringBuilder sb = new StringBuilder();
                            boolean z11 = tL_chatBannedRights.view_messages;
                            if (z11 && kg2Var.E.view_messages != z11) {
                                sb.append(sc6.M0(2131743352, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && kg2Var.E.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(sc6.M0(2131743342, "UserRestrictionsNoSendText"));
                            }
                            boolean z12 = tL_chatBannedRights.send_media;
                            if (!z12 || kg2Var.E.send_media == z12) {
                                boolean z13 = tL_chatBannedRights.send_photos;
                                if (z13 && kg2Var.E.send_photos != z13) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(sc6.M0(2131743347, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_videos;
                                if (z14 && kg2Var.E.send_videos != z14) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(sc6.M0(2131743341, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z15 = tL_chatBannedRights.send_audios;
                                if (z15 && kg2Var.E.send_audios != z15) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(sc6.M0(2131743348, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z16 = tL_chatBannedRights.send_docs;
                                if (z16 && kg2Var.E.send_docs != z16) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(sc6.M0(2131743350, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z17 = tL_chatBannedRights.send_voices;
                                if (z17 && kg2Var.E.send_voices != z17) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(sc6.M0(2131743340, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z18 = tL_chatBannedRights.send_roundvideos;
                                if (z18 && kg2Var.E.send_roundvideos != z18) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(sc6.M0(2131743344, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(sc6.M0(2131743349, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z19 = tL_chatBannedRights.send_stickers;
                            if (z19 && kg2Var.E.send_stickers != z19) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(sc6.M0(2131743343, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z20 = tL_chatBannedRights.send_polls;
                            if (z20 && kg2Var.E.send_polls != z20) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(sc6.M0(2131743346, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z21 = tL_chatBannedRights.embed_links;
                            if (z21 && !tL_chatBannedRights.send_plain && kg2Var.E.embed_links != z21) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(sc6.M0(2131743355, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z22 = tL_chatBannedRights.invite_users;
                            if (z22 && kg2Var.E.invite_users != z22) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(sc6.M0(2131743354, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z23 = tL_chatBannedRights.pin_messages;
                            if (z23 && kg2Var.E.pin_messages != z23) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(sc6.M0(2131743353, null));
                            }
                            boolean z24 = tL_chatBannedRights.edit_rank;
                            if (z24 && kg2Var.E.edit_rank != z24) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(sc6.M0(2131743356, null));
                            }
                            boolean z25 = tL_chatBannedRights.send_reactions;
                            if (z25 && kg2Var.E.send_reactions != z25) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(sc6.M0(2131743345, null));
                            }
                            boolean z26 = tL_chatBannedRights.change_info;
                            if (z26 && kg2Var.E.change_info != z26) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(sc6.M0(2131743357, null));
                            }
                            if (sb.length() != 0) {
                                sb.replace(0, 1, sb.substring(0, 1).toUpperCase());
                                sb.append('.');
                            }
                            charSequence4 = sb.toString();
                        }
                        qk6Var.c(M0, null, charSequence4, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                xnb xnbVar = (xnb) view;
                if (i != kg2Var.y0) {
                    if (i != kg2Var.b1) {
                        if (i != kg2Var.P0) {
                            if (i != kg2Var.o0) {
                                if (i != kg2Var.r0) {
                                    if (i != kg2Var.K0) {
                                        if (i != kg2Var.M0) {
                                            if (i != kg2Var.u0) {
                                                if (i != kg2Var.R0) {
                                                    if (i == kg2Var.j1) {
                                                        xnbVar.setText(sc6.M0(kg2Var.v1 ? 2131752250 : 2131752254, null));
                                                        break;
                                                    }
                                                } else if (!kg2Var.r1) {
                                                    xnbVar.setText(sc6.M0(2131749154, null));
                                                    break;
                                                } else {
                                                    xnbVar.setText(sc6.M0(2131749153, null));
                                                    break;
                                                }
                                            } else {
                                                xnbVar.setText(sc6.M0(2131752855, null));
                                                break;
                                            }
                                        } else {
                                            xnbVar.setText(sc6.M0(2131752342, null));
                                            break;
                                        }
                                    } else {
                                        xnbVar.setText(sc6.M0(2131752368, null));
                                        break;
                                    }
                                } else {
                                    xnbVar.setText(sc6.a0(null, null, 2131749169, bc.I0(kg2Var.getMessagesController().l4.Q1.f()), String.valueOf(((int) (kg2Var.getMessagesController().l4.A3.i * ((kg2Var.A1 * (kg2Var.getMessagesController().l4.Q1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                xnbVar.setText(sc6.M0(2131749171, null));
                                break;
                            }
                        } else {
                            int l0 = kg2.l0(kg2Var.p1);
                            if (kg2Var.r != null && l0 != 0) {
                                xnbVar.setText(sc6.a0(null, null, 2131745027, l0 < 60 ? sc6.G(l0, "Seconds", new Object[0]) : l0 < 3600 ? sc6.G(l0 / 60, "Minutes", new Object[0]) : sc6.G((l0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                xnbVar.setText(sc6.M0(2131745028, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = kg2Var.O;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!kg2Var.s || kg2Var.e1 != 0) {
                                        xnbVar.setText("");
                                        break;
                                    } else {
                                        xnbVar.setText(sc6.M0(2131752340, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (kg2Var.z0 == -1) {
                                xnbVar.setText("");
                                break;
                            } else if (!kg2Var.s) {
                                xnbVar.setText(sc6.M0(2131748391, "MegaAdminsInfo"));
                                break;
                            } else {
                                xnbVar.setText(sc6.M0(2131752482, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!kg2Var.s) {
                            if (!kg2Var.w) {
                                xnbVar.setText(sc6.M0(2131747959, null));
                                break;
                            } else {
                                xnbVar.setText(sc6.M0(2131747960, null));
                                break;
                            }
                        } else {
                            xnbVar.setText(sc6.M0(2131747961, null));
                            break;
                        }
                    }
                } else {
                    xnbVar.setText(sc6.M0(2131752429, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                nk6 nk6Var = (nk6) view;
                nk6Var.a(pqb.m6, pqb.G6);
                if (i != kg2Var.z0) {
                    if (i != kg2Var.v0) {
                        if (i != kg2Var.A0) {
                            if (i == kg2Var.t0) {
                                nk6Var.a(pqb.v6, pqb.u6);
                                nk6Var.b(R.drawable.msg_channel, 5, sc6.M0(2131752856, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            nk6Var.a(pqb.v6, pqb.u6);
                            if ((!kg2Var.Q || kg2Var.R) && kg2Var.Z0 == -1 && !kg2Var.F.isEmpty()) {
                                r12 = true;
                            }
                            nk6Var.b(R.drawable.msg_link2, 5, sc6.M0(2131752366, "ChannelInviteViaLink"), r12);
                            break;
                        }
                    } else {
                        nk6Var.b(R.drawable.msg_log, 5, sc6.M0(2131751036, null), kg2Var.x0 > kg2Var.v0);
                        break;
                    }
                } else {
                    int i12 = kg2Var.O;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    nk6Var.a(pqb.v6, pqb.u6);
                                    if (kg2Var.A0 != -1 || ((!kg2Var.Q || kg2Var.R) && kg2Var.Z0 == -1 && !kg2Var.F.isEmpty())) {
                                        r12 = true;
                                    }
                                    if (!kg2Var.s) {
                                        nk6Var.b(R.drawable.msg_contact_add, 5, sc6.M0(2131754394, null), r12);
                                        break;
                                    } else {
                                        nk6Var.b(R.drawable.msg_contact_add, 5, sc6.M0(2131754376, null), r12);
                                        break;
                                    }
                                }
                            } else {
                                nk6Var.a(pqb.v6, pqb.u6);
                                nk6Var.b(R.drawable.msg_admin_add, 5, sc6.M0(2131752501, "ChannelAddAdmin"), !kg2Var.Q || kg2Var.R);
                                break;
                            }
                        } else {
                            nk6Var.b(R.drawable.msg_user_remove, 5, sc6.M0(2131752418, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        nk6Var.a(pqb.v6, pqb.u6);
                        nk6Var.b(R.drawable.msg_contact_add, 5, sc6.M0(2131752500, "ChannelAddException"), kg2Var.E0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                kg5 kg5Var = (kg5) view;
                if (i != kg2Var.D0) {
                    if (i != kg2Var.S) {
                        if (i != kg2Var.N0) {
                            if (i != kg2Var.s0) {
                                if (i == kg2Var.p0) {
                                    kg5Var.setText(sc6.M0(2131749170, null));
                                    break;
                                }
                            } else {
                                kg5Var.setText(sc6.M0(2131752857, null));
                                break;
                            }
                        } else {
                            kg5Var.setText(sc6.M0(2131745030, null));
                            break;
                        }
                    } else {
                        kg5Var.setText(sc6.M0(kg2Var.w ? 2131751842 : 2131752294, null));
                        break;
                    }
                } else if (kg2Var.O != 0) {
                    kg5Var.setText(sc6.M0(2131752266, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = kg2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : kg2Var.F.size();
                    if (size == 0) {
                        kg5Var.setText(sc6.M0(2131752417, null));
                        break;
                    } else {
                        kg5Var.setText(sc6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                gpb gpbVar = (gpb) view;
                String M03 = sc6.M0(2131752419, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = kg2Var.r;
                gpbVar.c(M03, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                knb knbVar = (knb) view;
                knbVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = knbVar.getCheckBox();
                int i13 = pqb.r7;
                int i14 = pqb.V6;
                int i15 = pqb.d6;
                checkBox.d(i13, i14, i15, i15);
                boolean z27 = knbVar.getTag() != null && ((Integer) knbVar.getTag()).intValue() == i;
                knbVar.setTag(Integer.valueOf(i));
                if (i == kg2Var.g0) {
                    knbVar.d(sc6.M0(kg2Var.w ? 2131751924 : 2131743363, null), (kg2Var.E.change_info || fd2.t0(kg2Var.n)) ? false : true, kg2Var.l0 != -1, z27);
                } else if (i == kg2Var.m0) {
                    knbVar.d(sc6.M0(2131751923, null), !kg2Var.E.manage_linked_peers, false, z27);
                } else if (i == kg2Var.h0) {
                    knbVar.d(sc6.M0(2131743358, "UserRestrictionsInviteUsers"), !kg2Var.E.invite_users, true, z27);
                } else if (i == kg2Var.i0) {
                    knbVar.d(sc6.M0(2131743339, null), (kg2Var.E.pin_messages || fd2.t0(kg2Var.n)) ? false : true, true, z27);
                } else if (i == kg2Var.j0) {
                    knbVar.d(sc6.M0(2131743360, null), !kg2Var.E.edit_rank, true, z27);
                } else if (i == kg2Var.T) {
                    knbVar.d(sc6.M0(2131743332, "UserRestrictionsSendText"), !kg2Var.E.send_plain, true, z27);
                } else if (i == kg2Var.Q0) {
                    knbVar.d(sc6.M0(2131749155, null), kg2Var.r1, false, z27);
                    knbVar.getCheckBox().setDrawIconType(0);
                    knbVar.getCheckBox().d(pqb.M6, pqb.N6, i15, i15);
                } else if (i == kg2Var.U) {
                    int m0 = kg2.m0(kg2Var.E);
                    knbVar.d(sc6.M0(2131743337, "UserRestrictionsSendMedia"), m0 > 0, true, z27);
                    Locale locale = Locale.US;
                    knbVar.a(new ut4(this, knbVar, false, (byte) 5), dp1.n(m0, "/10"), !kg2Var.l1);
                } else if (i == kg2Var.e0) {
                    knbVar.d(sc6.M0(2131743333, "UserRestrictionsSendStickers"), !kg2Var.E.send_stickers, true, z27);
                } else if (i == kg2Var.f0) {
                    knbVar.d(sc6.M0(2131743359, "UserRestrictionsEmbedLinks"), !kg2Var.E.embed_links, true, z27);
                } else if (i == kg2Var.d0) {
                    knbVar.d(sc6.M0(2131743335, "UserRestrictionsSendPollsShort"), !kg2Var.E.send_polls, true, false);
                } else if (i == kg2Var.l0) {
                    knbVar.d(sc6.M0(2131751657, "CreateTopicsPermission"), !kg2Var.E.manage_topics, false, z27);
                }
                if (i == kg2Var.i0 || i == kg2Var.g0) {
                    i5 = ((e) kg2Var).currentAccount;
                    if (fd2.Z(i5, kg2Var.N)) {
                        knbVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!fd2.w(2, kg2Var.n)) {
                    knbVar.setIcon(0);
                    break;
                } else if ((i == kg2Var.h0 && !fd2.y(3, kg2Var.n)) || ((i == kg2Var.i0 && !fd2.y(0, kg2Var.n)) || ((i == kg2Var.g0 && !fd2.y(1, kg2Var.n)) || ((i == kg2Var.l0 && !fd2.y(15, kg2Var.n)) || (fd2.t0(kg2Var.n) && (i == kg2Var.i0 || i == kg2Var.g0)))))) {
                    knbVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    knbVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                m65 m65Var = (m65) view;
                if (i != kg2Var.Z0) {
                    if (i != kg2Var.W0) {
                        if (i != kg2Var.T0) {
                            if (i == kg2Var.g1) {
                                m65Var.setText("");
                                break;
                            }
                        } else if (fd2.T(kg2Var.n) && !kg2Var.n.megagroup) {
                            m65Var.setText(sc6.M0(2131752390, "ChannelContacts"));
                            break;
                        } else {
                            m65Var.setText(sc6.M0(2131749202, "GroupContacts"));
                            break;
                        }
                    } else {
                        m65Var.setText(sc6.M0(2131752414, "ChannelBots"));
                        break;
                    }
                } else if (fd2.T(kg2Var.n) && !kg2Var.n.megagroup) {
                    m65Var.setText(sc6.M0(2131752296, "ChannelOtherSubscribers"));
                    break;
                } else {
                    m65Var.setText(sc6.M0(2131752298, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                pl4 pl4Var = (pl4) view;
                if (kg2Var.O != 0) {
                    pl4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = kg2Var.r;
                    pl4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                hnb hnbVar = (hnb) view;
                if (i != kg2Var.x0) {
                    if (i != kg2Var.J0) {
                        if (i == kg2Var.L0) {
                            hnbVar.getCheckBox().setIcon(0);
                            String M04 = sc6.M0(2131752343, null);
                            TLRPC.Chat chat = kg2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z7 = false;
                            }
                            hnbVar.l(M04, z7, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = hnbVar.getCheckBox();
                        if (fd2.y(2, kg2Var.n) && ((chatFull = kg2Var.r) == null || chatFull.participants_hidden || kg2Var.k0() >= kg2Var.getMessagesController().l4.z1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M05 = sc6.M0(2131752369, null);
                        TLRPC.ChatFull chatFull6 = kg2Var.r;
                        hnbVar.l(M05, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = hnbVar.getCheckBox();
                    if (fd2.y(13, kg2Var.n) && ((chatFull2 = kg2Var.r) == null || chatFull2.antispam || kg2Var.k0() >= kg2Var.getMessagesController().l4.y1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M06 = sc6.M0(2131752434, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = kg2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r12 = true;
                    }
                    hnbVar.n(R.drawable.msg_policy, M06, r12);
                    break;
                }
                break;
            case 13:
                bh2 bh2Var = (bh2) view;
                boolean z28 = bh2Var.getTag() != null && ((Integer) bh2Var.getTag()).intValue() == i;
                bh2Var.setTag(Integer.valueOf(i));
                if (i != kg2Var.V) {
                    if (i != kg2Var.W) {
                        if (i != kg2Var.X) {
                            if (i != kg2Var.Y) {
                                if (i != kg2Var.Z) {
                                    if (i != kg2Var.a0) {
                                        if (i != kg2Var.b0) {
                                            if (i != kg2Var.c0) {
                                                if (i != kg2Var.k0) {
                                                    if (i != kg2Var.d0) {
                                                        bh2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        bh2Var.e(sc6.M0(2131745322, "SendMediaPolls"), "", !kg2Var.E.send_polls, true, z28);
                                                        break;
                                                    }
                                                } else {
                                                    bh2Var.e(sc6.M0(2131743334, null), "", !kg2Var.E.send_reactions, false, z28);
                                                    break;
                                                }
                                            } else {
                                                String M07 = sc6.M0(2131745330, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = kg2Var.E;
                                                bh2Var.e(M07, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z28);
                                                break;
                                            }
                                        } else {
                                            bh2Var.e(sc6.M0(2131745326, "SendMediaPermissionRound"), "", !kg2Var.E.send_roundvideos, true, z28);
                                            break;
                                        }
                                    } else {
                                        bh2Var.e(sc6.M0(2131745323, "SendMediaPermissionVoice"), "", !kg2Var.E.send_voices, true, z28);
                                        break;
                                    }
                                } else {
                                    bh2Var.e(sc6.M0(2131745329, "SendMediaPermissionFiles"), "", !kg2Var.E.send_docs, true, z28);
                                    break;
                                }
                            } else {
                                bh2Var.e(sc6.M0(2131745328, "SendMediaPermissionMusic"), "", !kg2Var.E.send_audios, true, z28);
                                break;
                            }
                        } else {
                            bh2Var.e(sc6.M0(2131745325, "SendMediaPermissionStickersGifs"), "", !kg2Var.E.send_stickers, true, z28);
                            break;
                        }
                    } else {
                        bh2Var.e(sc6.M0(2131745324, "SendMediaPermissionVideos"), "", !kg2Var.E.send_videos, true, z28);
                        break;
                    }
                } else {
                    bh2Var.e(sc6.M0(2131745327, "SendMediaPermissionPhotos"), "", !kg2Var.E.send_photos, true, z28);
                    break;
                }
                break;
            case 16:
                lnb lnbVar = (lnb) view;
                if (i != kg2Var.h1) {
                    if (i != kg2Var.i1) {
                        if (i == kg2Var.n0) {
                            lnbVar.f(sc6.M0(2131749172, null), kg2Var.y1, false);
                            break;
                        }
                    } else {
                        lnbVar.f(sc6.M0(2131752251, null), kg2Var.w1, false);
                        break;
                    }
                } else {
                    String M08 = sc6.M0(2131752253, null);
                    boolean z29 = kg2Var.v1;
                    lnbVar.f(M08, z29, z29);
                    break;
                }
                break;
            case 17:
                opa opaVar = (opa) view;
                if (i == kg2Var.q0) {
                    int[] a = opa.a(new int[]{1, 10, 50, 100, ep7.d3, ep7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) kg2Var.getMessagesController().l4.P1.f());
                    int k = (int) Utilities.k(kg2Var.A1, kg2Var.getMessagesController().l4.P1.f(), 1L);
                    h22 h22Var = new h22((byte) 8);
                    npa npaVar = new npa();
                    npaVar.c = a;
                    npaVar.d = (byte) 20;
                    npaVar.e = h22Var;
                    opaVar.d(k, npaVar, new cf2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        kqb kqbVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        kg2 kg2Var = this.d;
        switch (i) {
            case 0:
                int i2 = kg2Var.O;
                qk6 qk6Var = new qk6(this.c, (i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, kg2Var.e1 == 0, null);
                qk6Var.setDelegate(new fg2(this, false ? 1 : 0));
                view2 = qk6Var;
                view = view2;
                break;
            case 1:
                view = new xnb(context);
                break;
            case 2:
                view = new nk6(context);
                break;
            case 3:
                view = new efa(context, (ck9) null);
                break;
            case 4:
                xnb xnbVar = new xnb(context);
                if (!kg2Var.s) {
                    if (!kg2Var.w) {
                        xnbVar.setText(sc6.M0(2131747959, null));
                        view = xnbVar;
                        break;
                    } else {
                        xnbVar.setText(sc6.M0(2131747960, null));
                        view = xnbVar;
                        break;
                    }
                } else {
                    xnbVar.setText(sc6.M0(2131747961, null));
                    view = xnbVar;
                    break;
                }
            case 5:
                kg5 kg5Var = new kg5(this.c, pqb.L6, 21, 11, false, null);
                kg5Var.setHeight(43);
                view2 = kg5Var;
                view = view2;
                break;
            case 6:
                view = new gpb(context);
                break;
            case 7:
            case 14:
                view = new knb(context);
                break;
            case 8:
                kqbVar = ((e) kg2Var).resourceProvider;
                View m65Var = new m65(26, kqbVar, context);
                m65Var.setBackground(null);
                view = m65Var;
                break;
            case 9:
            default:
                mpa mpaVar = new mpa(context, null);
                mpaVar.b(kg2Var.p1, null, sc6.M0(2131745025, "SlowmodeOff"), sc6.a0(null, null, 2131745024, 5), sc6.a0(null, null, 2131745024, 10), sc6.a0(null, null, 2131745024, 30), sc6.a0(null, null, 2131745026, 1), sc6.a0(null, null, 2131745026, 5), sc6.a0(null, null, 2131745026, 15), sc6.a0(null, null, 2131745029, 1));
                mpaVar.setCallback(new fg2(this, b));
                view = mpaVar;
                break;
            case 10:
                view = new yb6(context, gl.M(40.0f), gl.M(120.0f));
                break;
            case 11:
                pl4 pl4Var = new pl4(context, null);
                pl4Var.setIsSingleCell(true);
                pl4Var.setViewType(6);
                pl4Var.x = false;
                pl4Var.setUseHeaderOffset(false);
                pl4Var.setPaddingLeft(gl.M(5.0f));
                z99 z99Var = new z99(-1, -1);
                int M = gl.M(12.0f);
                ((ViewGroup.MarginLayoutParams) z99Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) z99Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) z99Var).topMargin = gl.M(30.0f);
                pl4Var.setLayoutParams(z99Var);
                view = pl4Var;
                break;
            case 12:
                hnb hnbVar = new hnb(23, kg2Var.getResourceProvider(), this.c, false, true);
                hnbVar.w = (byte) 50;
                view = hnbVar;
                break;
            case 13:
                bh2 bh2Var = new bh2(this.c, 4, 21, false, kg2Var.getResourceProvider());
                bh2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                bh2Var.getCheckBoxRound().b(pqb.V6, pqb.g7, pqb.k7);
                bh2Var.setEnabled(true);
                view = bh2Var;
                break;
            case 15:
                mpa mpaVar2 = new mpa(context, null);
                Drawable[] drawableArr = {kg2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), kg2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), kg2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), kg2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), kg2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = kg2Var.s1;
                mpaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                mpaVar2.setCallback(new fg2(this, r5));
                view2 = mpaVar2;
                view = view2;
                break;
            case 16:
                view = new lnb(context, kg2Var.getResourceProvider());
                break;
            case 17:
                view = new opa(context, kg2Var.getResourceProvider());
                break;
        }
        return new v89(view);
    }
}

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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class nh2 extends lc9 {
    public final Context c;
    public final /* synthetic */ rh2 d;

    public nh2(rh2 rh2Var, Context context) {
        this.d = rh2Var;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ln6) {
            ((ln6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.L0) goto L33;
     */
    @Override // lc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 16) {
            rh2 rh2Var = this.d;
            if (i == 7 || i == 14) {
                return ne2.w(2, rh2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((ln6) pd9Var.a).getCurrentObject();
                if (rh2Var.O != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = pd9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == rh2Var.x0) {
                            return ne2.y(13, rh2Var.n);
                        }
                        if (b == rh2Var.J0) {
                            return ne2.y(2, rh2Var.n);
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
        rh2 rh2Var = this.d;
        int i2 = rh2Var.E0;
        if (i >= i2 && i < rh2Var.F0) {
            return (TLObject) rh2Var.F.get(i - i2);
        }
        int i3 = rh2Var.U0;
        if (i >= i3 && i < rh2Var.V0) {
            return (TLObject) rh2Var.H.get(i - i3);
        }
        int i4 = rh2Var.X0;
        if (i < i4 || i >= rh2Var.Y0) {
            return null;
        }
        return (TLObject) rh2Var.G.get(i - i4);
    }

    @Override // sc9
    public final int b() {
        return this.d.d1;
    }

    @Override // sc9
    public final int d(int i) {
        rh2 rh2Var = this.d;
        if (i == rh2Var.z0 || i == rh2Var.A0 || i == rh2Var.v0 || i == rh2Var.t0) {
            return 2;
        }
        if (i >= rh2Var.E0 && i < rh2Var.F0) {
            return 0;
        }
        if (i >= rh2Var.X0 && i < rh2Var.Y0) {
            return 0;
        }
        if (i >= rh2Var.U0 && i < rh2Var.V0) {
            return 0;
        }
        if (i == rh2Var.C0 || i == rh2Var.G0 || i == rh2Var.H0) {
            return 3;
        }
        if (i == rh2Var.D0 || i == rh2Var.S || i == rh2Var.N0 || i == rh2Var.s0 || i == rh2Var.p0) {
            return 5;
        }
        if (i == rh2Var.b1 || i == rh2Var.P0 || i == rh2Var.R0 || i == rh2Var.u0 || i == rh2Var.y0 || i == rh2Var.K0 || i == rh2Var.M0 || i == rh2Var.j1 || i == rh2Var.o0 || i == rh2Var.r0) {
            return 1;
        }
        if (i == rh2Var.c1) {
            return 4;
        }
        if (i == rh2Var.B0) {
            return 6;
        }
        if (i == rh2Var.g0 || i == rh2Var.h0 || i == rh2Var.m0 || i == rh2Var.i0 || i == rh2Var.j0 || i == rh2Var.T || i == rh2Var.e0 || i == rh2Var.f0 || i == rh2Var.l0 || i == rh2Var.Q0) {
            return 7;
        }
        if (i == rh2Var.Z0 || i == rh2Var.T0 || i == rh2Var.W0 || i == rh2Var.g1) {
            return 8;
        }
        if (i == rh2Var.O0) {
            return 9;
        }
        if (i == rh2Var.a1) {
            return 10;
        }
        if (i == rh2Var.f1) {
            return 11;
        }
        if (i == rh2Var.x0 || i == rh2Var.J0 || i == rh2Var.L0) {
            return 12;
        }
        if (rh2Var.q0(i)) {
            return 13;
        }
        if (i == rh2Var.U) {
            return 14;
        }
        if (i == rh2Var.S0) {
            return 15;
        }
        if (i == rh2Var.h1 || i == rh2Var.i1 || i == rh2Var.n0) {
            return 16;
        }
        return i == rh2Var.q0 ? 17 : 0;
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
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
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
        rh2 rh2Var = this.d;
        int i6 = pd9Var.f;
        View view = pd9Var.a;
        byte b = 5;
        CharSequence charSequence4 = "";
        int i7 = R.drawable.permission_locked;
        r13 = true;
        r13 = true;
        boolean z7 = true;
        switch (i6) {
            case 0:
                ln6 ln6Var = (ln6) view;
                ln6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < rh2Var.E0 || i >= (i2 = rh2Var.F0)) {
                    if (i >= rh2Var.U0 && i < (i2 = rh2Var.V0)) {
                        if (ne2.T(rh2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = rh2Var.Y0;
                    }
                    objArr = false;
                } else {
                    if (ne2.T(rh2Var.n)) {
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
                    long B1 = t87.B1(channelParticipant.peer);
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
                    M0 = rh2Var.getMessagesController().X1(Long.valueOf(j3));
                    i4 = i2;
                    objArr2 = objArr;
                } else {
                    z4 = z;
                    i4 = i2;
                    objArr2 = objArr;
                    M0 = rh2Var.getMessagesController().M0(Long.valueOf(-j3));
                }
                if (M0 != null) {
                    int i10 = rh2Var.O;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    ln6Var.c(M0, null, (!objArr2 == true || i3 == 0) ? null : pf6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z4 || (X1 = rh2Var.getMessagesController().X1(Long.valueOf(j4))) == null) {
                                        z5 = false;
                                        charSequence = null;
                                    } else if (X1.id == j3) {
                                        M02 = pf6.M0(2131752485, null);
                                    } else {
                                        z5 = false;
                                        charSequence = pf6.a0(null, null, 2131751265, mhc.r(X1));
                                    }
                                    ln6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                                    break;
                                } else {
                                    M02 = pf6.M0(2131752389, null);
                                }
                                charSequence = M02;
                                z5 = false;
                                ln6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                            }
                        } else {
                            if (!z3 || (X12 = rh2Var.getMessagesController().X1(Long.valueOf(j2))) == null) {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = null;
                            } else {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = pf6.a0(null, null, 2131743373, mhc.r(X12));
                            }
                            ln6Var.c(M0, charSequence2, charSequence3, i != i4 + (-1) ? z6 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights != null) {
                            StringBuilder sb = new StringBuilder();
                            boolean z11 = tL_chatBannedRights.view_messages;
                            if (z11 && rh2Var.E.view_messages != z11) {
                                sb.append(pf6.M0(2131743346, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && rh2Var.E.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(pf6.M0(2131743336, "UserRestrictionsNoSendText"));
                            }
                            boolean z12 = tL_chatBannedRights.send_media;
                            if (!z12 || rh2Var.E.send_media == z12) {
                                boolean z13 = tL_chatBannedRights.send_photos;
                                if (z13 && rh2Var.E.send_photos != z13) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(pf6.M0(2131743341, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_videos;
                                if (z14 && rh2Var.E.send_videos != z14) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(pf6.M0(2131743335, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z15 = tL_chatBannedRights.send_audios;
                                if (z15 && rh2Var.E.send_audios != z15) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(pf6.M0(2131743342, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z16 = tL_chatBannedRights.send_docs;
                                if (z16 && rh2Var.E.send_docs != z16) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(pf6.M0(2131743344, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z17 = tL_chatBannedRights.send_voices;
                                if (z17 && rh2Var.E.send_voices != z17) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(pf6.M0(2131743334, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z18 = tL_chatBannedRights.send_roundvideos;
                                if (z18 && rh2Var.E.send_roundvideos != z18) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(pf6.M0(2131743338, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(pf6.M0(2131743343, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z19 = tL_chatBannedRights.send_stickers;
                            if (z19 && rh2Var.E.send_stickers != z19) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(pf6.M0(2131743337, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z20 = tL_chatBannedRights.send_polls;
                            if (z20 && rh2Var.E.send_polls != z20) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(pf6.M0(2131743340, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z21 = tL_chatBannedRights.embed_links;
                            if (z21 && !tL_chatBannedRights.send_plain && rh2Var.E.embed_links != z21) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(pf6.M0(2131743349, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z22 = tL_chatBannedRights.invite_users;
                            if (z22 && rh2Var.E.invite_users != z22) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(pf6.M0(2131743348, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z23 = tL_chatBannedRights.pin_messages;
                            if (z23 && rh2Var.E.pin_messages != z23) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(pf6.M0(2131743347, null));
                            }
                            boolean z24 = tL_chatBannedRights.edit_rank;
                            if (z24 && rh2Var.E.edit_rank != z24) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(pf6.M0(2131743350, null));
                            }
                            boolean z25 = tL_chatBannedRights.send_reactions;
                            if (z25 && rh2Var.E.send_reactions != z25) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(pf6.M0(2131743339, null));
                            }
                            boolean z26 = tL_chatBannedRights.change_info;
                            if (z26 && rh2Var.E.change_info != z26) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(pf6.M0(2131743351, null));
                            }
                            if (sb.length() != 0) {
                                sb.replace(0, 1, sb.substring(0, 1).toUpperCase());
                                sb.append('.');
                            }
                            charSequence4 = sb.toString();
                        }
                        ln6Var.c(M0, null, charSequence4, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                grb grbVar = (grb) view;
                if (i != rh2Var.y0) {
                    if (i != rh2Var.b1) {
                        if (i != rh2Var.P0) {
                            if (i != rh2Var.o0) {
                                if (i != rh2Var.r0) {
                                    if (i != rh2Var.K0) {
                                        if (i != rh2Var.M0) {
                                            if (i != rh2Var.u0) {
                                                if (i != rh2Var.R0) {
                                                    if (i == rh2Var.j1) {
                                                        grbVar.setText(pf6.M0(rh2Var.v1 ? 2131752250 : 2131752254, null));
                                                        break;
                                                    }
                                                } else if (!rh2Var.r1) {
                                                    grbVar.setText(pf6.M0(2131749154, null));
                                                    break;
                                                } else {
                                                    grbVar.setText(pf6.M0(2131749153, null));
                                                    break;
                                                }
                                            } else {
                                                grbVar.setText(pf6.M0(2131752855, null));
                                                break;
                                            }
                                        } else {
                                            grbVar.setText(pf6.M0(2131752342, null));
                                            break;
                                        }
                                    } else {
                                        grbVar.setText(pf6.M0(2131752368, null));
                                        break;
                                    }
                                } else {
                                    grbVar.setText(pf6.a0(null, null, 2131749169, cc.J0(rh2Var.getMessagesController().l4.R1.f()), String.valueOf(((int) (rh2Var.getMessagesController().l4.B3.i * ((rh2Var.A1 * (rh2Var.getMessagesController().l4.R1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                grbVar.setText(pf6.M0(2131749171, null));
                                break;
                            }
                        } else {
                            int n0 = rh2.n0(rh2Var.p1);
                            if (rh2Var.r != null && n0 != 0) {
                                grbVar.setText(pf6.a0(null, null, 2131745022, n0 < 60 ? pf6.G(n0, "Seconds", new Object[0]) : n0 < 3600 ? pf6.G(n0 / 60, "Minutes", new Object[0]) : pf6.G((n0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                grbVar.setText(pf6.M0(2131745023, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = rh2Var.O;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!rh2Var.s || rh2Var.e1 != 0) {
                                        grbVar.setText("");
                                        break;
                                    } else {
                                        grbVar.setText(pf6.M0(2131752340, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (rh2Var.z0 == -1) {
                                grbVar.setText("");
                                break;
                            } else if (!rh2Var.s) {
                                grbVar.setText(pf6.M0(2131748388, "MegaAdminsInfo"));
                                break;
                            } else {
                                grbVar.setText(pf6.M0(2131752482, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!rh2Var.s) {
                            if (!rh2Var.w) {
                                grbVar.setText(pf6.M0(2131747954, null));
                                break;
                            } else {
                                grbVar.setText(pf6.M0(2131747955, null));
                                break;
                            }
                        } else {
                            grbVar.setText(pf6.M0(2131747956, null));
                            break;
                        }
                    }
                } else {
                    grbVar.setText(pf6.M0(2131752429, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                in6 in6Var = (in6) view;
                in6Var.a(xtb.m6, xtb.G6);
                if (i != rh2Var.z0) {
                    if (i != rh2Var.v0) {
                        if (i != rh2Var.A0) {
                            if (i == rh2Var.t0) {
                                in6Var.a(xtb.v6, xtb.u6);
                                in6Var.b(R.drawable.msg_channel, 5, pf6.M0(2131752856, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            in6Var.a(xtb.v6, xtb.u6);
                            if ((!rh2Var.Q || rh2Var.R) && rh2Var.Z0 == -1 && !rh2Var.F.isEmpty()) {
                                r12 = true;
                            }
                            in6Var.b(R.drawable.msg_link2, 5, pf6.M0(2131752366, "ChannelInviteViaLink"), r12);
                            break;
                        }
                    } else {
                        in6Var.b(R.drawable.msg_log, 5, pf6.M0(2131751036, null), rh2Var.x0 > rh2Var.v0);
                        break;
                    }
                } else {
                    int i12 = rh2Var.O;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    in6Var.a(xtb.v6, xtb.u6);
                                    if (rh2Var.A0 != -1 || ((!rh2Var.Q || rh2Var.R) && rh2Var.Z0 == -1 && !rh2Var.F.isEmpty())) {
                                        r12 = true;
                                    }
                                    if (!rh2Var.s) {
                                        in6Var.b(R.drawable.msg_contact_add, 5, pf6.M0(2131754394, null), r12);
                                        break;
                                    } else {
                                        in6Var.b(R.drawable.msg_contact_add, 5, pf6.M0(2131754376, null), r12);
                                        break;
                                    }
                                }
                            } else {
                                in6Var.a(xtb.v6, xtb.u6);
                                in6Var.b(R.drawable.msg_admin_add, 5, pf6.M0(2131752501, "ChannelAddAdmin"), !rh2Var.Q || rh2Var.R);
                                break;
                            }
                        } else {
                            in6Var.b(R.drawable.msg_user_remove, 5, pf6.M0(2131752418, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        in6Var.a(xtb.v6, xtb.u6);
                        in6Var.b(R.drawable.msg_contact_add, 5, pf6.M0(2131752500, "ChannelAddException"), rh2Var.E0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                gj5 gj5Var = (gj5) view;
                if (i != rh2Var.D0) {
                    if (i != rh2Var.S) {
                        if (i != rh2Var.N0) {
                            if (i != rh2Var.s0) {
                                if (i == rh2Var.p0) {
                                    gj5Var.setText(pf6.M0(2131749170, null));
                                    break;
                                }
                            } else {
                                gj5Var.setText(pf6.M0(2131752857, null));
                                break;
                            }
                        } else {
                            gj5Var.setText(pf6.M0(2131745025, null));
                            break;
                        }
                    } else {
                        gj5Var.setText(pf6.M0(rh2Var.w ? 2131751842 : 2131752294, null));
                        break;
                    }
                } else if (rh2Var.O != 0) {
                    gj5Var.setText(pf6.M0(2131752266, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = rh2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : rh2Var.F.size();
                    if (size == 0) {
                        gj5Var.setText(pf6.M0(2131752417, null));
                        break;
                    } else {
                        gj5Var.setText(pf6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                osb osbVar = (osb) view;
                String M03 = pf6.M0(2131752419, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = rh2Var.r;
                osbVar.c(M03, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                tqb tqbVar = (tqb) view;
                tqbVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = tqbVar.getCheckBox();
                int i13 = xtb.r7;
                int i14 = xtb.V6;
                int i15 = xtb.d6;
                checkBox.d(i13, i14, i15, i15);
                boolean z27 = tqbVar.getTag() != null && ((Integer) tqbVar.getTag()).intValue() == i;
                tqbVar.setTag(Integer.valueOf(i));
                if (i == rh2Var.g0) {
                    tqbVar.d(pf6.M0(rh2Var.w ? 2131751924 : 2131743357, null), (rh2Var.E.change_info || ne2.t0(rh2Var.n)) ? false : true, rh2Var.l0 != -1, z27);
                } else if (i == rh2Var.m0) {
                    tqbVar.d(pf6.M0(2131751923, null), !rh2Var.E.manage_linked_peers, false, z27);
                } else if (i == rh2Var.h0) {
                    tqbVar.d(pf6.M0(2131743352, "UserRestrictionsInviteUsers"), !rh2Var.E.invite_users, true, z27);
                } else if (i == rh2Var.i0) {
                    tqbVar.d(pf6.M0(2131743333, null), (rh2Var.E.pin_messages || ne2.t0(rh2Var.n)) ? false : true, true, z27);
                } else if (i == rh2Var.j0) {
                    tqbVar.d(pf6.M0(2131743354, null), !rh2Var.E.edit_rank, true, z27);
                } else if (i == rh2Var.T) {
                    tqbVar.d(pf6.M0(2131743326, "UserRestrictionsSendText"), !rh2Var.E.send_plain, true, z27);
                } else if (i == rh2Var.Q0) {
                    tqbVar.d(pf6.M0(2131749155, null), rh2Var.r1, false, z27);
                    tqbVar.getCheckBox().setDrawIconType(0);
                    tqbVar.getCheckBox().d(xtb.M6, xtb.N6, i15, i15);
                } else if (i == rh2Var.U) {
                    int o0 = rh2.o0(rh2Var.E);
                    tqbVar.d(pf6.M0(2131743331, "UserRestrictionsSendMedia"), o0 > 0, true, z27);
                    Locale locale = Locale.US;
                    tqbVar.a(new pv4(this, tqbVar, r12, b), cq1.n(o0, "/10"), !rh2Var.l1);
                } else if (i == rh2Var.e0) {
                    tqbVar.d(pf6.M0(2131743327, "UserRestrictionsSendStickers"), !rh2Var.E.send_stickers, true, z27);
                } else if (i == rh2Var.f0) {
                    tqbVar.d(pf6.M0(2131743353, "UserRestrictionsEmbedLinks"), !rh2Var.E.embed_links, true, z27);
                } else if (i == rh2Var.d0) {
                    tqbVar.d(pf6.M0(2131743329, "UserRestrictionsSendPollsShort"), !rh2Var.E.send_polls, true, false);
                } else if (i == rh2Var.l0) {
                    tqbVar.d(pf6.M0(2131751657, "CreateTopicsPermission"), !rh2Var.E.manage_topics, false, z27);
                }
                if (i == rh2Var.i0 || i == rh2Var.g0) {
                    i5 = ((e) rh2Var).currentAccount;
                    if (ne2.Z(i5, rh2Var.N)) {
                        tqbVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!ne2.w(2, rh2Var.n)) {
                    tqbVar.setIcon(0);
                    break;
                } else if ((i == rh2Var.h0 && !ne2.y(3, rh2Var.n)) || ((i == rh2Var.i0 && !ne2.y(0, rh2Var.n)) || ((i == rh2Var.g0 && !ne2.y(1, rh2Var.n)) || ((i == rh2Var.l0 && !ne2.y(15, rh2Var.n)) || (ne2.t0(rh2Var.n) && (i == rh2Var.i0 || i == rh2Var.g0)))))) {
                    tqbVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    tqbVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                h95 h95Var = (h95) view;
                if (i != rh2Var.Z0) {
                    if (i != rh2Var.W0) {
                        if (i != rh2Var.T0) {
                            if (i == rh2Var.g1) {
                                h95Var.setText("");
                                break;
                            }
                        } else if (ne2.T(rh2Var.n) && !rh2Var.n.megagroup) {
                            h95Var.setText(pf6.M0(2131752390, "ChannelContacts"));
                            break;
                        } else {
                            h95Var.setText(pf6.M0(2131749202, "GroupContacts"));
                            break;
                        }
                    } else {
                        h95Var.setText(pf6.M0(2131752414, "ChannelBots"));
                        break;
                    }
                } else if (ne2.T(rh2Var.n) && !rh2Var.n.megagroup) {
                    h95Var.setText(pf6.M0(2131752296, "ChannelOtherSubscribers"));
                    break;
                } else {
                    h95Var.setText(pf6.M0(2131752298, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                ln4 ln4Var = (ln4) view;
                if (rh2Var.O != 0) {
                    ln4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = rh2Var.r;
                    ln4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                qqb qqbVar = (qqb) view;
                if (i != rh2Var.x0) {
                    if (i != rh2Var.J0) {
                        if (i == rh2Var.L0) {
                            qqbVar.getCheckBox().setIcon(0);
                            String M04 = pf6.M0(2131752343, null);
                            TLRPC.Chat chat = rh2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z7 = false;
                            }
                            qqbVar.l(M04, z7, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = qqbVar.getCheckBox();
                        if (ne2.y(2, rh2Var.n) && ((chatFull = rh2Var.r) == null || chatFull.participants_hidden || rh2Var.m0() >= rh2Var.getMessagesController().l4.A1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M05 = pf6.M0(2131752369, null);
                        TLRPC.ChatFull chatFull6 = rh2Var.r;
                        qqbVar.l(M05, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = qqbVar.getCheckBox();
                    if (ne2.y(13, rh2Var.n) && ((chatFull2 = rh2Var.r) == null || chatFull2.antispam || rh2Var.m0() >= rh2Var.getMessagesController().l4.z1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M06 = pf6.M0(2131752434, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = rh2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r12 = true;
                    }
                    qqbVar.n(R.drawable.msg_policy, M06, r12);
                    break;
                }
                break;
            case 13:
                ii2 ii2Var = (ii2) view;
                boolean z28 = ii2Var.getTag() != null && ((Integer) ii2Var.getTag()).intValue() == i;
                ii2Var.setTag(Integer.valueOf(i));
                if (i != rh2Var.V) {
                    if (i != rh2Var.W) {
                        if (i != rh2Var.X) {
                            if (i != rh2Var.Y) {
                                if (i != rh2Var.Z) {
                                    if (i != rh2Var.a0) {
                                        if (i != rh2Var.b0) {
                                            if (i != rh2Var.c0) {
                                                if (i != rh2Var.k0) {
                                                    if (i != rh2Var.d0) {
                                                        ii2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        ii2Var.e(pf6.M0(2131745317, "SendMediaPolls"), "", !rh2Var.E.send_polls, true, z28);
                                                        break;
                                                    }
                                                } else {
                                                    ii2Var.e(pf6.M0(2131743328, null), "", !rh2Var.E.send_reactions, false, z28);
                                                    break;
                                                }
                                            } else {
                                                String M07 = pf6.M0(2131745325, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = rh2Var.E;
                                                ii2Var.e(M07, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z28);
                                                break;
                                            }
                                        } else {
                                            ii2Var.e(pf6.M0(2131745321, "SendMediaPermissionRound"), "", !rh2Var.E.send_roundvideos, true, z28);
                                            break;
                                        }
                                    } else {
                                        ii2Var.e(pf6.M0(2131745318, "SendMediaPermissionVoice"), "", !rh2Var.E.send_voices, true, z28);
                                        break;
                                    }
                                } else {
                                    ii2Var.e(pf6.M0(2131745324, "SendMediaPermissionFiles"), "", !rh2Var.E.send_docs, true, z28);
                                    break;
                                }
                            } else {
                                ii2Var.e(pf6.M0(2131745323, "SendMediaPermissionMusic"), "", !rh2Var.E.send_audios, true, z28);
                                break;
                            }
                        } else {
                            ii2Var.e(pf6.M0(2131745320, "SendMediaPermissionStickersGifs"), "", !rh2Var.E.send_stickers, true, z28);
                            break;
                        }
                    } else {
                        ii2Var.e(pf6.M0(2131745319, "SendMediaPermissionVideos"), "", !rh2Var.E.send_videos, true, z28);
                        break;
                    }
                } else {
                    ii2Var.e(pf6.M0(2131745322, "SendMediaPermissionPhotos"), "", !rh2Var.E.send_photos, true, z28);
                    break;
                }
                break;
            case 16:
                uqb uqbVar = (uqb) view;
                if (i != rh2Var.h1) {
                    if (i != rh2Var.i1) {
                        if (i == rh2Var.n0) {
                            uqbVar.f(pf6.M0(2131749172, null), rh2Var.y1, false);
                            break;
                        }
                    } else {
                        uqbVar.f(pf6.M0(2131752251, null), rh2Var.w1, false);
                        break;
                    }
                } else {
                    String M08 = pf6.M0(2131752253, null);
                    boolean z29 = rh2Var.v1;
                    uqbVar.f(M08, z29, z29);
                    break;
                }
                break;
            case 17:
                usa usaVar = (usa) view;
                if (i == rh2Var.q0) {
                    int[] a = usa.a(new int[]{1, 10, 50, 100, es7.d3, es7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) rh2Var.getMessagesController().l4.Q1.f());
                    int k = (int) Utilities.k(rh2Var.A1, rh2Var.getMessagesController().l4.Q1.f(), 1L);
                    k32 k32Var = new k32((byte) 10);
                    tsa tsaVar = new tsa();
                    tsaVar.c = a;
                    tsaVar.d = (byte) 20;
                    tsaVar.e = k32Var;
                    usaVar.d(k, tsaVar, new jg2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        stb stbVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        rh2 rh2Var = this.d;
        switch (i) {
            case 0:
                int i2 = rh2Var.O;
                ln6 ln6Var = new ln6(this.c, (i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, rh2Var.e1 == 0, null);
                ln6Var.setDelegate(new mh2(this, false ? 1 : 0));
                view2 = ln6Var;
                view = view2;
                break;
            case 1:
                view = new grb(context);
                break;
            case 2:
                view = new in6(context);
                break;
            case 3:
                view = new fia(context, (dn9) null);
                break;
            case 4:
                grb grbVar = new grb(context);
                if (!rh2Var.s) {
                    if (!rh2Var.w) {
                        grbVar.setText(pf6.M0(2131747954, null));
                        view = grbVar;
                        break;
                    } else {
                        grbVar.setText(pf6.M0(2131747955, null));
                        view = grbVar;
                        break;
                    }
                } else {
                    grbVar.setText(pf6.M0(2131747956, null));
                    view = grbVar;
                    break;
                }
            case 5:
                gj5 gj5Var = new gj5(this.c, xtb.L6, 21, 11, false, null);
                gj5Var.setHeight(43);
                view2 = gj5Var;
                view = view2;
                break;
            case 6:
                view = new osb(context);
                break;
            case 7:
            case 14:
                view = new tqb(context);
                break;
            case 8:
                stbVar = ((e) rh2Var).resourceProvider;
                View h95Var = new h95(26, stbVar, context);
                h95Var.setBackground(null);
                view = h95Var;
                break;
            case 9:
            default:
                ssa ssaVar = new ssa(context, null);
                ssaVar.b(rh2Var.p1, null, pf6.M0(2131745020, "SlowmodeOff"), pf6.a0(null, null, 2131745019, 5), pf6.a0(null, null, 2131745019, 10), pf6.a0(null, null, 2131745019, 30), pf6.a0(null, null, 2131745021, 1), pf6.a0(null, null, 2131745021, 5), pf6.a0(null, null, 2131745021, 15), pf6.a0(null, null, 2131745024, 1));
                ssaVar.setCallback(new mh2(this, b));
                view = ssaVar;
                break;
            case 10:
                view = new ue6(context, ol.M(40.0f), ol.M(120.0f));
                break;
            case 11:
                ln4 ln4Var = new ln4(context, null);
                ln4Var.setIsSingleCell(true);
                ln4Var.setViewType(6);
                ln4Var.x = false;
                ln4Var.setUseHeaderOffset(false);
                ln4Var.setPaddingLeft(ol.M(5.0f));
                bd9 bd9Var = new bd9(-1, -1);
                int M = ol.M(12.0f);
                ((ViewGroup.MarginLayoutParams) bd9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) bd9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) bd9Var).topMargin = ol.M(30.0f);
                ln4Var.setLayoutParams(bd9Var);
                view = ln4Var;
                break;
            case 12:
                qqb qqbVar = new qqb(23, rh2Var.getResourceProvider(), this.c, false, true);
                qqbVar.w = (byte) 50;
                view = qqbVar;
                break;
            case 13:
                ii2 ii2Var = new ii2(this.c, 4, 21, false, rh2Var.getResourceProvider());
                ii2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ii2Var.getCheckBoxRound().b(xtb.V6, xtb.g7, xtb.k7);
                ii2Var.setEnabled(true);
                view = ii2Var;
                break;
            case 15:
                ssa ssaVar2 = new ssa(context, null);
                Drawable[] drawableArr = {rh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), rh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), rh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), rh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), rh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = rh2Var.s1;
                ssaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                ssaVar2.setCallback(new mh2(this, r5));
                view2 = ssaVar2;
                view = view2;
                break;
            case 16:
                view = new uqb(context, rh2Var.getResourceProvider());
                break;
            case 17:
                view = new usa(context, rh2Var.getResourceProvider());
                break;
        }
        return new wb9(view);
    }
}

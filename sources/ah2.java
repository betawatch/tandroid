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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ah2 extends sb9 {
    public final Context c;
    public final /* synthetic */ eh2 d;

    public ah2(eh2 eh2Var, Context context) {
        this.d = eh2Var;
        this.c = context;
    }

    @Override // bc9
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof sm6) {
            ((sm6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.L0) goto L33;
     */
    @Override // sb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i != 16) {
            eh2 eh2Var = this.d;
            if (i == 7 || i == 14) {
                return ae2.w(2, eh2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((sm6) yc9Var.a).getCurrentObject();
                if (eh2Var.O != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = yc9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == eh2Var.x0) {
                            return ae2.y(13, eh2Var.n);
                        }
                        if (b == eh2Var.J0) {
                            return ae2.y(2, eh2Var.n);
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
        eh2 eh2Var = this.d;
        int i2 = eh2Var.E0;
        if (i >= i2 && i < eh2Var.F0) {
            return (TLObject) eh2Var.F.get(i - i2);
        }
        int i3 = eh2Var.U0;
        if (i >= i3 && i < eh2Var.V0) {
            return (TLObject) eh2Var.H.get(i - i3);
        }
        int i4 = eh2Var.X0;
        if (i < i4 || i >= eh2Var.Y0) {
            return null;
        }
        return (TLObject) eh2Var.G.get(i - i4);
    }

    @Override // bc9
    public final int b() {
        return this.d.d1;
    }

    @Override // bc9
    public final int d(int i) {
        eh2 eh2Var = this.d;
        if (i == eh2Var.z0 || i == eh2Var.A0 || i == eh2Var.v0 || i == eh2Var.t0) {
            return 2;
        }
        if (i >= eh2Var.E0 && i < eh2Var.F0) {
            return 0;
        }
        if (i >= eh2Var.X0 && i < eh2Var.Y0) {
            return 0;
        }
        if (i >= eh2Var.U0 && i < eh2Var.V0) {
            return 0;
        }
        if (i == eh2Var.C0 || i == eh2Var.G0 || i == eh2Var.H0) {
            return 3;
        }
        if (i == eh2Var.D0 || i == eh2Var.S || i == eh2Var.N0 || i == eh2Var.s0 || i == eh2Var.p0) {
            return 5;
        }
        if (i == eh2Var.b1 || i == eh2Var.P0 || i == eh2Var.R0 || i == eh2Var.u0 || i == eh2Var.y0 || i == eh2Var.K0 || i == eh2Var.M0 || i == eh2Var.j1 || i == eh2Var.o0 || i == eh2Var.r0) {
            return 1;
        }
        if (i == eh2Var.c1) {
            return 4;
        }
        if (i == eh2Var.B0) {
            return 6;
        }
        if (i == eh2Var.g0 || i == eh2Var.h0 || i == eh2Var.m0 || i == eh2Var.i0 || i == eh2Var.j0 || i == eh2Var.T || i == eh2Var.e0 || i == eh2Var.f0 || i == eh2Var.l0 || i == eh2Var.Q0) {
            return 7;
        }
        if (i == eh2Var.Z0 || i == eh2Var.T0 || i == eh2Var.W0 || i == eh2Var.g1) {
            return 8;
        }
        if (i == eh2Var.O0) {
            return 9;
        }
        if (i == eh2Var.a1) {
            return 10;
        }
        if (i == eh2Var.f1) {
            return 11;
        }
        if (i == eh2Var.x0 || i == eh2Var.J0 || i == eh2Var.L0) {
            return 12;
        }
        if (eh2Var.p0(i)) {
            return 13;
        }
        if (i == eh2Var.U) {
            return 14;
        }
        if (i == eh2Var.S0) {
            return 15;
        }
        if (i == eh2Var.h1 || i == eh2Var.i1 || i == eh2Var.n0) {
            return 16;
        }
        return i == eh2Var.q0 ? 17 : 0;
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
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
        eh2 eh2Var = this.d;
        int i6 = yc9Var.f;
        View view = yc9Var.a;
        byte b = 5;
        CharSequence charSequence4 = "";
        int i7 = R.drawable.permission_locked;
        r13 = true;
        r13 = true;
        boolean z7 = true;
        switch (i6) {
            case 0:
                sm6 sm6Var = (sm6) view;
                sm6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < eh2Var.E0 || i >= (i2 = eh2Var.F0)) {
                    if (i >= eh2Var.U0 && i < (i2 = eh2Var.V0)) {
                        if (ae2.T(eh2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = eh2Var.Y0;
                    }
                    objArr = false;
                } else {
                    if (ae2.T(eh2Var.n)) {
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
                    long B1 = a87.B1(channelParticipant.peer);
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
                    M0 = eh2Var.getMessagesController().X1(Long.valueOf(j3));
                    i4 = i2;
                    objArr2 = objArr;
                } else {
                    z4 = z;
                    i4 = i2;
                    objArr2 = objArr;
                    M0 = eh2Var.getMessagesController().M0(Long.valueOf(-j3));
                }
                if (M0 != null) {
                    int i10 = eh2Var.O;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    sm6Var.c(M0, null, (!objArr2 == true || i3 == 0) ? null : ve6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z4 || (X1 = eh2Var.getMessagesController().X1(Long.valueOf(j4))) == null) {
                                        z5 = false;
                                        charSequence = null;
                                    } else if (X1.id == j3) {
                                        M02 = ve6.M0(2131752485, null);
                                    } else {
                                        z5 = false;
                                        charSequence = ve6.a0(null, null, 2131751265, ogc.r(X1));
                                    }
                                    sm6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                                    break;
                                } else {
                                    M02 = ve6.M0(2131752389, null);
                                }
                                charSequence = M02;
                                z5 = false;
                                sm6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                            }
                        } else {
                            if (!z3 || (X12 = eh2Var.getMessagesController().X1(Long.valueOf(j2))) == null) {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = null;
                            } else {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = ve6.a0(null, null, 2131743379, ogc.r(X12));
                            }
                            sm6Var.c(M0, charSequence2, charSequence3, i != i4 + (-1) ? z6 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights != null) {
                            StringBuilder sb = new StringBuilder();
                            boolean z11 = tL_chatBannedRights.view_messages;
                            if (z11 && eh2Var.E.view_messages != z11) {
                                sb.append(ve6.M0(2131743352, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && eh2Var.E.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ve6.M0(2131743342, "UserRestrictionsNoSendText"));
                            }
                            boolean z12 = tL_chatBannedRights.send_media;
                            if (!z12 || eh2Var.E.send_media == z12) {
                                boolean z13 = tL_chatBannedRights.send_photos;
                                if (z13 && eh2Var.E.send_photos != z13) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ve6.M0(2131743347, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_videos;
                                if (z14 && eh2Var.E.send_videos != z14) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ve6.M0(2131743341, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z15 = tL_chatBannedRights.send_audios;
                                if (z15 && eh2Var.E.send_audios != z15) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ve6.M0(2131743348, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z16 = tL_chatBannedRights.send_docs;
                                if (z16 && eh2Var.E.send_docs != z16) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ve6.M0(2131743350, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z17 = tL_chatBannedRights.send_voices;
                                if (z17 && eh2Var.E.send_voices != z17) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ve6.M0(2131743340, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z18 = tL_chatBannedRights.send_roundvideos;
                                if (z18 && eh2Var.E.send_roundvideos != z18) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ve6.M0(2131743344, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ve6.M0(2131743349, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z19 = tL_chatBannedRights.send_stickers;
                            if (z19 && eh2Var.E.send_stickers != z19) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ve6.M0(2131743343, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z20 = tL_chatBannedRights.send_polls;
                            if (z20 && eh2Var.E.send_polls != z20) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ve6.M0(2131743346, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z21 = tL_chatBannedRights.embed_links;
                            if (z21 && !tL_chatBannedRights.send_plain && eh2Var.E.embed_links != z21) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ve6.M0(2131743355, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z22 = tL_chatBannedRights.invite_users;
                            if (z22 && eh2Var.E.invite_users != z22) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ve6.M0(2131743354, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z23 = tL_chatBannedRights.pin_messages;
                            if (z23 && eh2Var.E.pin_messages != z23) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ve6.M0(2131743353, null));
                            }
                            boolean z24 = tL_chatBannedRights.edit_rank;
                            if (z24 && eh2Var.E.edit_rank != z24) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ve6.M0(2131743356, null));
                            }
                            boolean z25 = tL_chatBannedRights.send_reactions;
                            if (z25 && eh2Var.E.send_reactions != z25) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ve6.M0(2131743345, null));
                            }
                            boolean z26 = tL_chatBannedRights.change_info;
                            if (z26 && eh2Var.E.change_info != z26) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ve6.M0(2131743357, null));
                            }
                            if (sb.length() != 0) {
                                sb.replace(0, 1, sb.substring(0, 1).toUpperCase());
                                sb.append('.');
                            }
                            charSequence4 = sb.toString();
                        }
                        sm6Var.c(M0, null, charSequence4, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                lqb lqbVar = (lqb) view;
                if (i != eh2Var.y0) {
                    if (i != eh2Var.b1) {
                        if (i != eh2Var.P0) {
                            if (i != eh2Var.o0) {
                                if (i != eh2Var.r0) {
                                    if (i != eh2Var.K0) {
                                        if (i != eh2Var.M0) {
                                            if (i != eh2Var.u0) {
                                                if (i != eh2Var.R0) {
                                                    if (i == eh2Var.j1) {
                                                        lqbVar.setText(ve6.M0(eh2Var.v1 ? 2131752250 : 2131752254, null));
                                                        break;
                                                    }
                                                } else if (!eh2Var.r1) {
                                                    lqbVar.setText(ve6.M0(2131749154, null));
                                                    break;
                                                } else {
                                                    lqbVar.setText(ve6.M0(2131749153, null));
                                                    break;
                                                }
                                            } else {
                                                lqbVar.setText(ve6.M0(2131752855, null));
                                                break;
                                            }
                                        } else {
                                            lqbVar.setText(ve6.M0(2131752342, null));
                                            break;
                                        }
                                    } else {
                                        lqbVar.setText(ve6.M0(2131752368, null));
                                        break;
                                    }
                                } else {
                                    lqbVar.setText(ve6.a0(null, null, 2131749169, bc.I0(eh2Var.getMessagesController().l4.R1.f()), String.valueOf(((int) (eh2Var.getMessagesController().l4.B3.i * ((eh2Var.A1 * (eh2Var.getMessagesController().l4.R1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                lqbVar.setText(ve6.M0(2131749171, null));
                                break;
                            }
                        } else {
                            int m0 = eh2.m0(eh2Var.p1);
                            if (eh2Var.r != null && m0 != 0) {
                                lqbVar.setText(ve6.a0(null, null, 2131745027, m0 < 60 ? ve6.G(m0, "Seconds", new Object[0]) : m0 < 3600 ? ve6.G(m0 / 60, "Minutes", new Object[0]) : ve6.G((m0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                lqbVar.setText(ve6.M0(2131745028, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = eh2Var.O;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!eh2Var.s || eh2Var.e1 != 0) {
                                        lqbVar.setText("");
                                        break;
                                    } else {
                                        lqbVar.setText(ve6.M0(2131752340, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (eh2Var.z0 == -1) {
                                lqbVar.setText("");
                                break;
                            } else if (!eh2Var.s) {
                                lqbVar.setText(ve6.M0(2131748391, "MegaAdminsInfo"));
                                break;
                            } else {
                                lqbVar.setText(ve6.M0(2131752482, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!eh2Var.s) {
                            if (!eh2Var.w) {
                                lqbVar.setText(ve6.M0(2131747959, null));
                                break;
                            } else {
                                lqbVar.setText(ve6.M0(2131747960, null));
                                break;
                            }
                        } else {
                            lqbVar.setText(ve6.M0(2131747961, null));
                            break;
                        }
                    }
                } else {
                    lqbVar.setText(ve6.M0(2131752429, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                pm6 pm6Var = (pm6) view;
                pm6Var.a(ctb.m6, ctb.G6);
                if (i != eh2Var.z0) {
                    if (i != eh2Var.v0) {
                        if (i != eh2Var.A0) {
                            if (i == eh2Var.t0) {
                                pm6Var.a(ctb.v6, ctb.u6);
                                pm6Var.b(R.drawable.msg_channel, 5, ve6.M0(2131752856, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            pm6Var.a(ctb.v6, ctb.u6);
                            if ((!eh2Var.Q || eh2Var.R) && eh2Var.Z0 == -1 && !eh2Var.F.isEmpty()) {
                                r12 = true;
                            }
                            pm6Var.b(R.drawable.msg_link2, 5, ve6.M0(2131752366, "ChannelInviteViaLink"), r12);
                            break;
                        }
                    } else {
                        pm6Var.b(R.drawable.msg_log, 5, ve6.M0(2131751036, null), eh2Var.x0 > eh2Var.v0);
                        break;
                    }
                } else {
                    int i12 = eh2Var.O;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    pm6Var.a(ctb.v6, ctb.u6);
                                    if (eh2Var.A0 != -1 || ((!eh2Var.Q || eh2Var.R) && eh2Var.Z0 == -1 && !eh2Var.F.isEmpty())) {
                                        r12 = true;
                                    }
                                    if (!eh2Var.s) {
                                        pm6Var.b(R.drawable.msg_contact_add, 5, ve6.M0(2131754394, null), r12);
                                        break;
                                    } else {
                                        pm6Var.b(R.drawable.msg_contact_add, 5, ve6.M0(2131754376, null), r12);
                                        break;
                                    }
                                }
                            } else {
                                pm6Var.a(ctb.v6, ctb.u6);
                                pm6Var.b(R.drawable.msg_admin_add, 5, ve6.M0(2131752501, "ChannelAddAdmin"), !eh2Var.Q || eh2Var.R);
                                break;
                            }
                        } else {
                            pm6Var.b(R.drawable.msg_user_remove, 5, ve6.M0(2131752418, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        pm6Var.a(ctb.v6, ctb.u6);
                        pm6Var.b(R.drawable.msg_contact_add, 5, ve6.M0(2131752500, "ChannelAddException"), eh2Var.E0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                mi5 mi5Var = (mi5) view;
                if (i != eh2Var.D0) {
                    if (i != eh2Var.S) {
                        if (i != eh2Var.N0) {
                            if (i != eh2Var.s0) {
                                if (i == eh2Var.p0) {
                                    mi5Var.setText(ve6.M0(2131749170, null));
                                    break;
                                }
                            } else {
                                mi5Var.setText(ve6.M0(2131752857, null));
                                break;
                            }
                        } else {
                            mi5Var.setText(ve6.M0(2131745030, null));
                            break;
                        }
                    } else {
                        mi5Var.setText(ve6.M0(eh2Var.w ? 2131751842 : 2131752294, null));
                        break;
                    }
                } else if (eh2Var.O != 0) {
                    mi5Var.setText(ve6.M0(2131752266, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = eh2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : eh2Var.F.size();
                    if (size == 0) {
                        mi5Var.setText(ve6.M0(2131752417, null));
                        break;
                    } else {
                        mi5Var.setText(ve6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                trb trbVar = (trb) view;
                String M03 = ve6.M0(2131752419, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = eh2Var.r;
                trbVar.c(M03, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                ypb ypbVar = (ypb) view;
                ypbVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = ypbVar.getCheckBox();
                int i13 = ctb.r7;
                int i14 = ctb.V6;
                int i15 = ctb.d6;
                checkBox.d(i13, i14, i15, i15);
                boolean z27 = ypbVar.getTag() != null && ((Integer) ypbVar.getTag()).intValue() == i;
                ypbVar.setTag(Integer.valueOf(i));
                if (i == eh2Var.g0) {
                    ypbVar.d(ve6.M0(eh2Var.w ? 2131751924 : 2131743363, null), (eh2Var.E.change_info || ae2.t0(eh2Var.n)) ? false : true, eh2Var.l0 != -1, z27);
                } else if (i == eh2Var.m0) {
                    ypbVar.d(ve6.M0(2131751923, null), !eh2Var.E.manage_linked_peers, false, z27);
                } else if (i == eh2Var.h0) {
                    ypbVar.d(ve6.M0(2131743358, "UserRestrictionsInviteUsers"), !eh2Var.E.invite_users, true, z27);
                } else if (i == eh2Var.i0) {
                    ypbVar.d(ve6.M0(2131743339, null), (eh2Var.E.pin_messages || ae2.t0(eh2Var.n)) ? false : true, true, z27);
                } else if (i == eh2Var.j0) {
                    ypbVar.d(ve6.M0(2131743360, null), !eh2Var.E.edit_rank, true, z27);
                } else if (i == eh2Var.T) {
                    ypbVar.d(ve6.M0(2131743332, "UserRestrictionsSendText"), !eh2Var.E.send_plain, true, z27);
                } else if (i == eh2Var.Q0) {
                    ypbVar.d(ve6.M0(2131749155, null), eh2Var.r1, false, z27);
                    ypbVar.getCheckBox().setDrawIconType(0);
                    ypbVar.getCheckBox().d(ctb.M6, ctb.N6, i15, i15);
                } else if (i == eh2Var.U) {
                    int n0 = eh2.n0(eh2Var.E);
                    ypbVar.d(ve6.M0(2131743337, "UserRestrictionsSendMedia"), n0 > 0, true, z27);
                    Locale locale = Locale.US;
                    ypbVar.a(new wu4(this, ypbVar, r12, b), pp1.n(n0, "/10"), !eh2Var.l1);
                } else if (i == eh2Var.e0) {
                    ypbVar.d(ve6.M0(2131743333, "UserRestrictionsSendStickers"), !eh2Var.E.send_stickers, true, z27);
                } else if (i == eh2Var.f0) {
                    ypbVar.d(ve6.M0(2131743359, "UserRestrictionsEmbedLinks"), !eh2Var.E.embed_links, true, z27);
                } else if (i == eh2Var.d0) {
                    ypbVar.d(ve6.M0(2131743335, "UserRestrictionsSendPollsShort"), !eh2Var.E.send_polls, true, false);
                } else if (i == eh2Var.l0) {
                    ypbVar.d(ve6.M0(2131751657, "CreateTopicsPermission"), !eh2Var.E.manage_topics, false, z27);
                }
                if (i == eh2Var.i0 || i == eh2Var.g0) {
                    i5 = ((e) eh2Var).currentAccount;
                    if (ae2.Z(i5, eh2Var.N)) {
                        ypbVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!ae2.w(2, eh2Var.n)) {
                    ypbVar.setIcon(0);
                    break;
                } else if ((i == eh2Var.h0 && !ae2.y(3, eh2Var.n)) || ((i == eh2Var.i0 && !ae2.y(0, eh2Var.n)) || ((i == eh2Var.g0 && !ae2.y(1, eh2Var.n)) || ((i == eh2Var.l0 && !ae2.y(15, eh2Var.n)) || (ae2.t0(eh2Var.n) && (i == eh2Var.i0 || i == eh2Var.g0)))))) {
                    ypbVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    ypbVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                n85 n85Var = (n85) view;
                if (i != eh2Var.Z0) {
                    if (i != eh2Var.W0) {
                        if (i != eh2Var.T0) {
                            if (i == eh2Var.g1) {
                                n85Var.setText("");
                                break;
                            }
                        } else if (ae2.T(eh2Var.n) && !eh2Var.n.megagroup) {
                            n85Var.setText(ve6.M0(2131752390, "ChannelContacts"));
                            break;
                        } else {
                            n85Var.setText(ve6.M0(2131749202, "GroupContacts"));
                            break;
                        }
                    } else {
                        n85Var.setText(ve6.M0(2131752414, "ChannelBots"));
                        break;
                    }
                } else if (ae2.T(eh2Var.n) && !eh2Var.n.megagroup) {
                    n85Var.setText(ve6.M0(2131752296, "ChannelOtherSubscribers"));
                    break;
                } else {
                    n85Var.setText(ve6.M0(2131752298, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                sm4 sm4Var = (sm4) view;
                if (eh2Var.O != 0) {
                    sm4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = eh2Var.r;
                    sm4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                vpb vpbVar = (vpb) view;
                if (i != eh2Var.x0) {
                    if (i != eh2Var.J0) {
                        if (i == eh2Var.L0) {
                            vpbVar.getCheckBox().setIcon(0);
                            String M04 = ve6.M0(2131752343, null);
                            TLRPC.Chat chat = eh2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z7 = false;
                            }
                            vpbVar.l(M04, z7, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = vpbVar.getCheckBox();
                        if (ae2.y(2, eh2Var.n) && ((chatFull = eh2Var.r) == null || chatFull.participants_hidden || eh2Var.l0() >= eh2Var.getMessagesController().l4.A1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M05 = ve6.M0(2131752369, null);
                        TLRPC.ChatFull chatFull6 = eh2Var.r;
                        vpbVar.l(M05, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = vpbVar.getCheckBox();
                    if (ae2.y(13, eh2Var.n) && ((chatFull2 = eh2Var.r) == null || chatFull2.antispam || eh2Var.l0() >= eh2Var.getMessagesController().l4.z1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M06 = ve6.M0(2131752434, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = eh2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r12 = true;
                    }
                    vpbVar.n(R.drawable.msg_policy, M06, r12);
                    break;
                }
                break;
            case 13:
                vh2 vh2Var = (vh2) view;
                boolean z28 = vh2Var.getTag() != null && ((Integer) vh2Var.getTag()).intValue() == i;
                vh2Var.setTag(Integer.valueOf(i));
                if (i != eh2Var.V) {
                    if (i != eh2Var.W) {
                        if (i != eh2Var.X) {
                            if (i != eh2Var.Y) {
                                if (i != eh2Var.Z) {
                                    if (i != eh2Var.a0) {
                                        if (i != eh2Var.b0) {
                                            if (i != eh2Var.c0) {
                                                if (i != eh2Var.k0) {
                                                    if (i != eh2Var.d0) {
                                                        vh2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        vh2Var.e(ve6.M0(2131745322, "SendMediaPolls"), "", !eh2Var.E.send_polls, true, z28);
                                                        break;
                                                    }
                                                } else {
                                                    vh2Var.e(ve6.M0(2131743334, null), "", !eh2Var.E.send_reactions, false, z28);
                                                    break;
                                                }
                                            } else {
                                                String M07 = ve6.M0(2131745330, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = eh2Var.E;
                                                vh2Var.e(M07, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z28);
                                                break;
                                            }
                                        } else {
                                            vh2Var.e(ve6.M0(2131745326, "SendMediaPermissionRound"), "", !eh2Var.E.send_roundvideos, true, z28);
                                            break;
                                        }
                                    } else {
                                        vh2Var.e(ve6.M0(2131745323, "SendMediaPermissionVoice"), "", !eh2Var.E.send_voices, true, z28);
                                        break;
                                    }
                                } else {
                                    vh2Var.e(ve6.M0(2131745329, "SendMediaPermissionFiles"), "", !eh2Var.E.send_docs, true, z28);
                                    break;
                                }
                            } else {
                                vh2Var.e(ve6.M0(2131745328, "SendMediaPermissionMusic"), "", !eh2Var.E.send_audios, true, z28);
                                break;
                            }
                        } else {
                            vh2Var.e(ve6.M0(2131745325, "SendMediaPermissionStickersGifs"), "", !eh2Var.E.send_stickers, true, z28);
                            break;
                        }
                    } else {
                        vh2Var.e(ve6.M0(2131745324, "SendMediaPermissionVideos"), "", !eh2Var.E.send_videos, true, z28);
                        break;
                    }
                } else {
                    vh2Var.e(ve6.M0(2131745327, "SendMediaPermissionPhotos"), "", !eh2Var.E.send_photos, true, z28);
                    break;
                }
                break;
            case 16:
                zpb zpbVar = (zpb) view;
                if (i != eh2Var.h1) {
                    if (i != eh2Var.i1) {
                        if (i == eh2Var.n0) {
                            zpbVar.f(ve6.M0(2131749172, null), eh2Var.y1, false);
                            break;
                        }
                    } else {
                        zpbVar.f(ve6.M0(2131752251, null), eh2Var.w1, false);
                        break;
                    }
                } else {
                    String M08 = ve6.M0(2131752253, null);
                    boolean z29 = eh2Var.v1;
                    zpbVar.f(M08, z29, z29);
                    break;
                }
                break;
            case 17:
                asa asaVar = (asa) view;
                if (i == eh2Var.q0) {
                    int[] a = asa.a(new int[]{1, 10, 50, 100, nr7.d3, nr7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) eh2Var.getMessagesController().l4.Q1.f());
                    int k = (int) Utilities.k(eh2Var.A1, eh2Var.getMessagesController().l4.Q1.f(), 1L);
                    x22 x22Var = new x22((byte) 10);
                    zra zraVar = new zra();
                    zraVar.c = a;
                    zraVar.d = (byte) 20;
                    zraVar.e = x22Var;
                    asaVar.d(k, zraVar, new wf2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        ysb ysbVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        eh2 eh2Var = this.d;
        switch (i) {
            case 0:
                int i2 = eh2Var.O;
                sm6 sm6Var = new sm6(this.c, (i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, eh2Var.e1 == 0, null);
                sm6Var.setDelegate(new zg2(this, false ? 1 : 0));
                view2 = sm6Var;
                view = view2;
                break;
            case 1:
                view = new lqb(context);
                break;
            case 2:
                view = new pm6(context);
                break;
            case 3:
                view = new oha(context, (mm9) null);
                break;
            case 4:
                lqb lqbVar = new lqb(context);
                if (!eh2Var.s) {
                    if (!eh2Var.w) {
                        lqbVar.setText(ve6.M0(2131747959, null));
                        view = lqbVar;
                        break;
                    } else {
                        lqbVar.setText(ve6.M0(2131747960, null));
                        view = lqbVar;
                        break;
                    }
                } else {
                    lqbVar.setText(ve6.M0(2131747961, null));
                    view = lqbVar;
                    break;
                }
            case 5:
                mi5 mi5Var = new mi5(this.c, ctb.L6, 21, 11, false, null);
                mi5Var.setHeight(43);
                view2 = mi5Var;
                view = view2;
                break;
            case 6:
                view = new trb(context);
                break;
            case 7:
            case 14:
                view = new ypb(context);
                break;
            case 8:
                ysbVar = ((e) eh2Var).resourceProvider;
                View n85Var = new n85(26, ysbVar, context);
                n85Var.setBackground(null);
                view = n85Var;
                break;
            case 9:
            default:
                yra yraVar = new yra(context, null);
                yraVar.b(eh2Var.p1, null, ve6.M0(2131745025, "SlowmodeOff"), ve6.a0(null, null, 2131745024, 5), ve6.a0(null, null, 2131745024, 10), ve6.a0(null, null, 2131745024, 30), ve6.a0(null, null, 2131745026, 1), ve6.a0(null, null, 2131745026, 5), ve6.a0(null, null, 2131745026, 15), ve6.a0(null, null, 2131745029, 1));
                yraVar.setCallback(new zg2(this, b));
                view = yraVar;
                break;
            case 10:
                view = new ae6(context, gl.M(40.0f), gl.M(120.0f));
                break;
            case 11:
                sm4 sm4Var = new sm4(context, null);
                sm4Var.setIsSingleCell(true);
                sm4Var.setViewType(6);
                sm4Var.x = false;
                sm4Var.setUseHeaderOffset(false);
                sm4Var.setPaddingLeft(gl.M(5.0f));
                kc9 kc9Var = new kc9(-1, -1);
                int M = gl.M(12.0f);
                ((ViewGroup.MarginLayoutParams) kc9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) kc9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) kc9Var).topMargin = gl.M(30.0f);
                sm4Var.setLayoutParams(kc9Var);
                view = sm4Var;
                break;
            case 12:
                vpb vpbVar = new vpb(23, eh2Var.getResourceProvider(), this.c, false, true);
                vpbVar.w = (byte) 50;
                view = vpbVar;
                break;
            case 13:
                vh2 vh2Var = new vh2(this.c, 4, 21, false, eh2Var.getResourceProvider());
                vh2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                vh2Var.getCheckBoxRound().b(ctb.V6, ctb.g7, ctb.k7);
                vh2Var.setEnabled(true);
                view = vh2Var;
                break;
            case 15:
                yra yraVar2 = new yra(context, null);
                Drawable[] drawableArr = {eh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), eh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), eh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), eh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), eh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = eh2Var.s1;
                yraVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                yraVar2.setCallback(new zg2(this, r5));
                view2 = yraVar2;
                view = view2;
                break;
            case 16:
                view = new zpb(context, eh2Var.getResourceProvider());
                break;
            case 17:
                view = new asa(context, eh2Var.getResourceProvider());
                break;
        }
        return new db9(view);
    }
}

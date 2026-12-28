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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qh2 extends jf9 {
    public final Context c;
    public final /* synthetic */ uh2 d;

    public qh2(uh2 uh2Var, Context context) {
        this.d = uh2Var;
        this.c = context;
    }

    @Override // of9
    public final void A(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof kq6) {
            ((kq6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.O0) goto L33;
     */
    @Override // jf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 16) {
            uh2 uh2Var = this.d;
            if (i == 7 || i == 14) {
                return pe2.w(2, uh2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((kq6) kg9Var.a).getCurrentObject();
                if (uh2Var.R != 1 && (currentObject instanceof qzc) && ((qzc) currentObject).self) {
                    return false;
                }
            } else {
                int b = kg9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == uh2Var.A0) {
                            return pe2.y(13, uh2Var.n);
                        }
                        if (b == uh2Var.M0) {
                            return pe2.y(2, uh2Var.n);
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
        uh2 uh2Var = this.d;
        int i2 = uh2Var.H0;
        if (i >= i2 && i < uh2Var.I0) {
            return (TLObject) uh2Var.I.get(i - i2);
        }
        int i3 = uh2Var.X0;
        if (i >= i3 && i < uh2Var.Y0) {
            return (TLObject) uh2Var.K.get(i - i3);
        }
        int i4 = uh2Var.a1;
        if (i < i4 || i >= uh2Var.b1) {
            return null;
        }
        return (TLObject) uh2Var.J.get(i - i4);
    }

    @Override // of9
    public final int b() {
        return this.d.g1;
    }

    @Override // of9
    public final int d(int i) {
        uh2 uh2Var = this.d;
        if (i == uh2Var.C0 || i == uh2Var.D0 || i == uh2Var.y0 || i == uh2Var.w0) {
            return 2;
        }
        if (i >= uh2Var.H0 && i < uh2Var.I0) {
            return 0;
        }
        if (i >= uh2Var.a1 && i < uh2Var.b1) {
            return 0;
        }
        if (i >= uh2Var.X0 && i < uh2Var.Y0) {
            return 0;
        }
        if (i == uh2Var.F0 || i == uh2Var.J0 || i == uh2Var.K0) {
            return 3;
        }
        if (i == uh2Var.G0 || i == uh2Var.V || i == uh2Var.Q0 || i == uh2Var.v0 || i == uh2Var.s0) {
            return 5;
        }
        if (i == uh2Var.e1 || i == uh2Var.S0 || i == uh2Var.U0 || i == uh2Var.x0 || i == uh2Var.B0 || i == uh2Var.N0 || i == uh2Var.P0 || i == uh2Var.m1 || i == uh2Var.r0 || i == uh2Var.u0) {
            return 1;
        }
        if (i == uh2Var.f1) {
            return 4;
        }
        if (i == uh2Var.E0) {
            return 6;
        }
        if (i == uh2Var.j0 || i == uh2Var.k0 || i == uh2Var.p0 || i == uh2Var.l0 || i == uh2Var.m0 || i == uh2Var.W || i == uh2Var.h0 || i == uh2Var.i0 || i == uh2Var.o0 || i == uh2Var.T0) {
            return 7;
        }
        if (i == uh2Var.c1 || i == uh2Var.W0 || i == uh2Var.Z0 || i == uh2Var.j1) {
            return 8;
        }
        if (i == uh2Var.R0) {
            return 9;
        }
        if (i == uh2Var.d1) {
            return 10;
        }
        if (i == uh2Var.i1) {
            return 11;
        }
        if (i == uh2Var.A0 || i == uh2Var.M0 || i == uh2Var.O0) {
            return 12;
        }
        if (uh2Var.y0(i)) {
            return 13;
        }
        if (i == uh2Var.X) {
            return 14;
        }
        if (i == uh2Var.V0) {
            return 15;
        }
        if (i == uh2Var.k1 || i == uh2Var.l1 || i == uh2Var.q0) {
            return 16;
        }
        return i == uh2Var.t0 ? 17 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:472:0x0865, code lost:
    
        if (r3.n.megagroup == false) goto L474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x087e, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:695:0x087c, code lost:
    
        if (r3.n.megagroup == false) goto L474;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0bcd  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x0bcf  */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        int i2;
        Object[] objArr;
        long j;
        CharSequence charSequence;
        boolean z;
        long j2;
        int i3;
        boolean z2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        boolean z3;
        long j3;
        long j4;
        int i4;
        Object[] objArr2;
        TLObject O0;
        boolean z4;
        CharSequence charSequence2;
        qzc b2;
        CharSequence M0;
        boolean z5;
        CharSequence charSequence3;
        CharSequence charSequence4;
        qzc b22;
        CharSequence sb;
        int i5;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        vub vubVar;
        vub vubVar2;
        uh2 uh2Var = this.d;
        int i6 = kg9Var.f;
        View view = kg9Var.a;
        byte b = 5;
        int i7 = R.drawable.permission_locked;
        r14 = true;
        r14 = true;
        boolean z6 = true;
        switch (i6) {
            case 0:
                kq6 kq6Var = (kq6) view;
                kq6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < uh2Var.H0 || i >= (i2 = uh2Var.I0)) {
                    if (i >= uh2Var.X0 && i < (i2 = uh2Var.Y0)) {
                        if (pe2.T(uh2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = uh2Var.b1;
                    }
                    objArr = false;
                } else {
                    if (pe2.T(uh2Var.n)) {
                        break;
                    }
                    objArr = false;
                }
                if (E instanceof qzc) {
                    j = 0;
                    long j5 = ((qzc) E).id;
                    tL_chatBannedRights = null;
                    z = false;
                    z2 = false;
                    i3 = 0;
                    z3 = false;
                    j2 = j5;
                    j4 = 0;
                    charSequence = "";
                    j3 = 0;
                } else {
                    j = 0;
                    if (E instanceof TLRPC.ChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
                        long G1 = xa7.G1(channelParticipant.peer);
                        j4 = channelParticipant.kicked_by;
                        charSequence = "";
                        j3 = channelParticipant.promoted_by;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = channelParticipant.banned_rights;
                        int i8 = channelParticipant.date;
                        boolean z7 = channelParticipant instanceof TLRPC.TL_channelParticipantBanned;
                        z2 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        z = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                        z3 = z7;
                        i3 = i8;
                        tL_chatBannedRights = tL_chatBannedRights3;
                        j2 = G1;
                    } else {
                        charSequence = "";
                        if (E instanceof TLRPC.ChatParticipant) {
                            TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) E;
                            long j6 = chatParticipant.user_id;
                            int i9 = chatParticipant.date;
                            boolean z8 = chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                            z = chatParticipant instanceof TLRPC.TL_chatParticipantAdmin;
                            j2 = j6;
                            i3 = i9;
                            z2 = z8;
                            tL_chatBannedRights = null;
                            z3 = false;
                            j3 = 0;
                            j4 = 0;
                        }
                    }
                }
                boolean z9 = z;
                if (j2 > j) {
                    i4 = i2;
                    O0 = uh2Var.getMessagesController().b2(Long.valueOf(j2));
                    objArr2 = objArr;
                } else {
                    i4 = i2;
                    objArr2 = objArr;
                    O0 = uh2Var.getMessagesController().O0(Long.valueOf(-j2));
                }
                if (O0 != null) {
                    int i10 = uh2Var.R;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    kq6Var.c(O0, null, (!objArr2 == true || i3 == 0) ? null : ki6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z9 || (b2 = uh2Var.getMessagesController().b2(Long.valueOf(j3))) == null) {
                                        z4 = false;
                                        charSequence2 = null;
                                    } else if (b2.id == j2) {
                                        M0 = ki6.M0(2131752455, null);
                                    } else {
                                        z4 = false;
                                        charSequence2 = ki6.a0(null, null, 2131751231, n6f.r(b2));
                                    }
                                    kq6Var.c(O0, null, charSequence2, i == i4 + (-1) ? true : z4);
                                    break;
                                } else {
                                    M0 = ki6.M0(2131752356, null);
                                }
                                charSequence2 = M0;
                                z4 = false;
                                kq6Var.c(O0, null, charSequence2, i == i4 + (-1) ? true : z4);
                            }
                        } else {
                            if (!z3 || (b22 = uh2Var.getMessagesController().b2(Long.valueOf(j4))) == null) {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = null;
                            } else {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = ki6.a0(null, null, 2131743181, n6f.r(b22));
                            }
                            kq6Var.c(O0, charSequence3, charSequence4, i != i4 + (-1) ? z5 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights == null) {
                            sb = charSequence;
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            boolean z10 = tL_chatBannedRights.view_messages;
                            if (z10 && uh2Var.H.view_messages != z10) {
                                sb2.append(ki6.M0(2131743154, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && uh2Var.H.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(ki6.M0(2131743144, "UserRestrictionsNoSendText"));
                            }
                            boolean z11 = tL_chatBannedRights.send_media;
                            if (!z11 || uh2Var.H.send_media == z11) {
                                boolean z12 = tL_chatBannedRights.send_photos;
                                if (z12 && uh2Var.H.send_photos != z12) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(ki6.M0(2131743149, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z13 = tL_chatBannedRights.send_videos;
                                if (z13 && uh2Var.H.send_videos != z13) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(ki6.M0(2131743143, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_audios;
                                if (z14 && uh2Var.H.send_audios != z14) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(ki6.M0(2131743150, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z15 = tL_chatBannedRights.send_docs;
                                if (z15 && uh2Var.H.send_docs != z15) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(ki6.M0(2131743152, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z16 = tL_chatBannedRights.send_voices;
                                if (z16 && uh2Var.H.send_voices != z16) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(ki6.M0(2131743142, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z17 = tL_chatBannedRights.send_roundvideos;
                                if (z17 && uh2Var.H.send_roundvideos != z17) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(ki6.M0(2131743146, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(ki6.M0(2131743151, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z18 = tL_chatBannedRights.send_stickers;
                            if (z18 && uh2Var.H.send_stickers != z18) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(ki6.M0(2131743145, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z19 = tL_chatBannedRights.send_polls;
                            if (z19 && uh2Var.H.send_polls != z19) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(ki6.M0(2131743148, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z20 = tL_chatBannedRights.embed_links;
                            if (z20 && !tL_chatBannedRights.send_plain && uh2Var.H.embed_links != z20) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(ki6.M0(2131743157, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z21 = tL_chatBannedRights.invite_users;
                            if (z21 && uh2Var.H.invite_users != z21) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(ki6.M0(2131743156, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z22 = tL_chatBannedRights.pin_messages;
                            if (z22 && uh2Var.H.pin_messages != z22) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(ki6.M0(2131743155, null));
                            }
                            boolean z23 = tL_chatBannedRights.edit_rank;
                            if (z23 && uh2Var.H.edit_rank != z23) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(ki6.M0(2131743158, null));
                            }
                            boolean z24 = tL_chatBannedRights.send_reactions;
                            if (z24 && uh2Var.H.send_reactions != z24) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(ki6.M0(2131743147, null));
                            }
                            boolean z25 = tL_chatBannedRights.change_info;
                            if (z25 && uh2Var.H.change_info != z25) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(ki6.M0(2131743159, null));
                            }
                            if (sb2.length() != 0) {
                                sb2.replace(0, 1, sb2.substring(0, 1).toUpperCase());
                                sb2.append('.');
                            }
                            sb = sb2.toString();
                        }
                        kq6Var.c(O0, null, sb, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                jge jgeVar = (jge) view;
                if (i != uh2Var.B0) {
                    if (i != uh2Var.e1) {
                        if (i != uh2Var.S0) {
                            if (i != uh2Var.r0) {
                                if (i != uh2Var.u0) {
                                    if (i != uh2Var.N0) {
                                        if (i != uh2Var.P0) {
                                            if (i != uh2Var.x0) {
                                                if (i != uh2Var.U0) {
                                                    if (i == uh2Var.m1) {
                                                        jgeVar.setText(ki6.M0(uh2Var.y1 ? 2131752217 : 2131752221, null));
                                                        break;
                                                    }
                                                } else if (!uh2Var.u1) {
                                                    jgeVar.setText(ki6.M0(2131749050, null));
                                                    break;
                                                } else {
                                                    jgeVar.setText(ki6.M0(2131749049, null));
                                                    break;
                                                }
                                            } else {
                                                jgeVar.setText(ki6.M0(2131752825, null));
                                                break;
                                            }
                                        } else {
                                            jgeVar.setText(ki6.M0(2131752309, null));
                                            break;
                                        }
                                    } else {
                                        jgeVar.setText(ki6.M0(2131752335, null));
                                        break;
                                    }
                                } else {
                                    jgeVar.setText(ki6.a0(null, null, 2131749065, dc.R0(uh2Var.getMessagesController().r4.Y1.f()), String.valueOf(((int) (uh2Var.getMessagesController().r4.I3.i * ((uh2Var.D1 * (uh2Var.getMessagesController().r4.Y1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                jgeVar.setText(ki6.M0(2131749067, null));
                                break;
                            }
                        } else {
                            int v0 = uh2.v0(uh2Var.s1);
                            if (uh2Var.r != null && v0 != 0) {
                                jgeVar.setText(ki6.a0(null, null, 2131744834, v0 < 60 ? ki6.G(v0, "Seconds", new Object[0]) : v0 < 3600 ? ki6.G(v0 / 60, "Minutes", new Object[0]) : ki6.G((v0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                jgeVar.setText(ki6.M0(2131744835, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = uh2Var.R;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!uh2Var.s || uh2Var.h1 != 0) {
                                        jgeVar.setText("");
                                        break;
                                    } else {
                                        jgeVar.setText(ki6.M0(2131752307, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (uh2Var.C0 == -1) {
                                jgeVar.setText("");
                                break;
                            } else if (!uh2Var.s) {
                                jgeVar.setText(ki6.M0(2131748284, "MegaAdminsInfo"));
                                break;
                            } else {
                                jgeVar.setText(ki6.M0(2131752452, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!uh2Var.s) {
                            if (!uh2Var.w) {
                                jgeVar.setText(ki6.M0(2131747805, null));
                                break;
                            } else {
                                jgeVar.setText(ki6.M0(2131747806, null));
                                break;
                            }
                        } else {
                            jgeVar.setText(ki6.M0(2131747807, null));
                            break;
                        }
                    }
                } else {
                    jgeVar.setText(ki6.M0(2131752399, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                gq6 gq6Var = (gq6) view;
                gq6Var.a(aje.g6, aje.A6);
                if (i != uh2Var.C0) {
                    if (i != uh2Var.y0) {
                        if (i != uh2Var.D0) {
                            if (i == uh2Var.w0) {
                                gq6Var.a(aje.p6, aje.o6);
                                gq6Var.b(R.drawable.msg_channel, 5, ki6.M0(2131752826, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            gq6Var.a(aje.p6, aje.o6);
                            if ((!uh2Var.T || uh2Var.U) && uh2Var.c1 == -1 && !uh2Var.I.isEmpty()) {
                                r13 = true;
                            }
                            gq6Var.b(R.drawable.msg_link2, 5, ki6.M0(2131752333, "ChannelInviteViaLink"), r13);
                            break;
                        }
                    } else {
                        gq6Var.b(R.drawable.msg_log, 5, ki6.M0(2131751002, null), uh2Var.A0 > uh2Var.y0);
                        break;
                    }
                } else {
                    int i12 = uh2Var.R;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    gq6Var.a(aje.p6, aje.o6);
                                    if (uh2Var.D0 != -1 || ((!uh2Var.T || uh2Var.U) && uh2Var.c1 == -1 && !uh2Var.I.isEmpty())) {
                                        r13 = true;
                                    }
                                    if (!uh2Var.s) {
                                        gq6Var.b(R.drawable.msg_contact_add, 5, ki6.M0(2131754394, null), r13);
                                        break;
                                    } else {
                                        gq6Var.b(R.drawable.msg_contact_add, 5, ki6.M0(2131754376, null), r13);
                                        break;
                                    }
                                }
                            } else {
                                gq6Var.a(aje.p6, aje.o6);
                                gq6Var.b(R.drawable.msg_admin_add, 5, ki6.M0(2131752471, "ChannelAddAdmin"), !uh2Var.T || uh2Var.U);
                                break;
                            }
                        } else {
                            gq6Var.b(R.drawable.msg_user_remove, 5, ki6.M0(2131752388, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        gq6Var.a(aje.p6, aje.o6);
                        gq6Var.b(R.drawable.msg_contact_add, 5, ki6.M0(2131752470, "ChannelAddException"), uh2Var.H0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                zl5 zl5Var = (zl5) view;
                if (i != uh2Var.G0) {
                    if (i != uh2Var.V) {
                        if (i != uh2Var.Q0) {
                            if (i != uh2Var.v0) {
                                if (i == uh2Var.s0) {
                                    zl5Var.setText(ki6.M0(2131749066, null));
                                    break;
                                }
                            } else {
                                zl5Var.setText(ki6.M0(2131752827, null));
                                break;
                            }
                        } else {
                            zl5Var.setText(ki6.M0(2131744837, null));
                            break;
                        }
                    } else {
                        zl5Var.setText(ki6.M0(uh2Var.w ? 2131751808 : 2131752261, null));
                        break;
                    }
                } else if (uh2Var.R != 0) {
                    zl5Var.setText(ki6.M0(2131752233, null));
                    break;
                } else {
                    vub vubVar3 = uh2Var.r;
                    int size = vubVar3 != null ? vubVar3.kicked_count : uh2Var.I.size();
                    if (size == 0) {
                        zl5Var.setText(ki6.M0(2131752387, null));
                        break;
                    } else {
                        zl5Var.setText(ki6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                rhe rheVar = (rhe) view;
                String M02 = ki6.M0(2131752389, "ChannelBlacklist");
                vub vubVar4 = uh2Var.r;
                rheVar.c(M02, String.format("%d", Integer.valueOf(vubVar4 != null ? vubVar4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                wfe wfeVar = (wfe) view;
                wfeVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = wfeVar.getCheckBox();
                int i13 = aje.l7;
                int i14 = aje.P6;
                int i15 = aje.X5;
                checkBox.d(i13, i14, i15, i15);
                boolean z26 = wfeVar.getTag() != null && ((Integer) wfeVar.getTag()).intValue() == i;
                wfeVar.setTag(Integer.valueOf(i));
                if (i == uh2Var.j0) {
                    wfeVar.d(ki6.M0(uh2Var.w ? 2131751890 : 2131743165, null), (uh2Var.H.change_info || pe2.t0(uh2Var.n)) ? false : true, uh2Var.o0 != -1, z26);
                } else if (i == uh2Var.p0) {
                    wfeVar.d(ki6.M0(2131751889, null), !uh2Var.H.manage_linked_peers, false, z26);
                } else if (i == uh2Var.k0) {
                    wfeVar.d(ki6.M0(2131743160, "UserRestrictionsInviteUsers"), !uh2Var.H.invite_users, true, z26);
                } else if (i == uh2Var.l0) {
                    wfeVar.d(ki6.M0(2131743141, null), (uh2Var.H.pin_messages || pe2.t0(uh2Var.n)) ? false : true, true, z26);
                } else if (i == uh2Var.m0) {
                    wfeVar.d(ki6.M0(2131743162, null), !uh2Var.H.edit_rank, true, z26);
                } else if (i == uh2Var.W) {
                    wfeVar.d(ki6.M0(2131743134, "UserRestrictionsSendText"), !uh2Var.H.send_plain, true, z26);
                } else if (i == uh2Var.T0) {
                    wfeVar.d(ki6.M0(2131749051, null), uh2Var.u1, false, z26);
                    wfeVar.getCheckBox().setDrawIconType(0);
                    wfeVar.getCheckBox().d(aje.G6, aje.H6, i15, i15);
                } else if (i == uh2Var.X) {
                    int w0 = uh2.w0(uh2Var.H);
                    wfeVar.d(ki6.M0(2131743139, "UserRestrictionsSendMedia"), w0 > 0, true, z26);
                    Locale locale = Locale.US;
                    wfeVar.a(new zx4(this, wfeVar, r13, b), mq1.o(w0, "/10"), !uh2Var.o1);
                } else if (i == uh2Var.h0) {
                    wfeVar.d(ki6.M0(2131743135, "UserRestrictionsSendStickers"), !uh2Var.H.send_stickers, true, z26);
                } else if (i == uh2Var.i0) {
                    wfeVar.d(ki6.M0(2131743161, "UserRestrictionsEmbedLinks"), !uh2Var.H.embed_links, true, z26);
                } else if (i == uh2Var.g0) {
                    wfeVar.d(ki6.M0(2131743137, "UserRestrictionsSendPollsShort"), !uh2Var.H.send_polls, true, false);
                } else if (i == uh2Var.o0) {
                    wfeVar.d(ki6.M0(2131751623, "CreateTopicsPermission"), !uh2Var.H.manage_topics, false, z26);
                }
                if (i == uh2Var.l0 || i == uh2Var.j0) {
                    i5 = ((e) uh2Var).currentAccount;
                    if (pe2.Z(i5, uh2Var.Q)) {
                        wfeVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!pe2.w(2, uh2Var.n)) {
                    wfeVar.setIcon(0);
                    break;
                } else if ((i == uh2Var.k0 && !pe2.y(3, uh2Var.n)) || ((i == uh2Var.l0 && !pe2.y(0, uh2Var.n)) || ((i == uh2Var.j0 && !pe2.y(1, uh2Var.n)) || ((i == uh2Var.o0 && !pe2.y(15, uh2Var.n)) || (pe2.t0(uh2Var.n) && (i == uh2Var.l0 || i == uh2Var.j0)))))) {
                    wfeVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    wfeVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                id5 id5Var = (id5) view;
                if (i != uh2Var.c1) {
                    if (i != uh2Var.Z0) {
                        if (i != uh2Var.W0) {
                            if (i == uh2Var.j1) {
                                id5Var.setText("");
                                break;
                            }
                        } else if (pe2.T(uh2Var.n) && !uh2Var.n.megagroup) {
                            id5Var.setText(ki6.M0(2131752357, "ChannelContacts"));
                            break;
                        } else {
                            id5Var.setText(ki6.M0(2131749098, "GroupContacts"));
                            break;
                        }
                    } else {
                        id5Var.setText(ki6.M0(2131752384, "ChannelBots"));
                        break;
                    }
                } else if (pe2.T(uh2Var.n) && !uh2Var.n.megagroup) {
                    id5Var.setText(ki6.M0(2131752263, "ChannelOtherSubscribers"));
                    break;
                } else {
                    id5Var.setText(ki6.M0(2131752265, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                kp4 kp4Var = (kp4) view;
                if (uh2Var.R != 0) {
                    kp4Var.setItemsCount(1);
                    break;
                } else {
                    vub vubVar5 = uh2Var.r;
                    kp4Var.setItemsCount(vubVar5 != null ? vubVar5.kicked_count : 1);
                    break;
                }
            case 12:
                tfe tfeVar = (tfe) view;
                if (i != uh2Var.A0) {
                    if (i != uh2Var.M0) {
                        if (i == uh2Var.O0) {
                            tfeVar.getCheckBox().setIcon(0);
                            String M03 = ki6.M0(2131752310, null);
                            tub tubVar = uh2Var.n;
                            if (tubVar != null && (tL_chatBannedRights2 = tubVar.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z6 = false;
                            }
                            tfeVar.l(M03, z6, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = tfeVar.getCheckBox();
                        if (pe2.y(2, uh2Var.n) && ((vubVar = uh2Var.r) == null || vubVar.participants_hidden || uh2Var.u0() >= uh2Var.getMessagesController().r4.H1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M04 = ki6.M0(2131752336, null);
                        vub vubVar6 = uh2Var.r;
                        tfeVar.l(M04, vubVar6 != null && vubVar6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = tfeVar.getCheckBox();
                    if (pe2.y(13, uh2Var.n) && ((vubVar2 = uh2Var.r) == null || vubVar2.antispam || uh2Var.u0() >= uh2Var.getMessagesController().r4.G1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M05 = ki6.M0(2131752404, "ChannelAntiSpam");
                    vub vubVar7 = uh2Var.r;
                    if (vubVar7 != null && vubVar7.antispam) {
                        r13 = true;
                    }
                    tfeVar.n(R.drawable.msg_policy, M05, r13);
                    break;
                }
                break;
            case 13:
                ni2 ni2Var = (ni2) view;
                boolean z27 = ni2Var.getTag() != null && ((Integer) ni2Var.getTag()).intValue() == i;
                ni2Var.setTag(Integer.valueOf(i));
                if (i != uh2Var.Y) {
                    if (i != uh2Var.Z) {
                        if (i != uh2Var.a0) {
                            if (i != uh2Var.b0) {
                                if (i != uh2Var.c0) {
                                    if (i != uh2Var.d0) {
                                        if (i != uh2Var.e0) {
                                            if (i != uh2Var.f0) {
                                                if (i != uh2Var.n0) {
                                                    if (i != uh2Var.g0) {
                                                        ni2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        ni2Var.e(ki6.M0(2131745158, "SendMediaPolls"), "", !uh2Var.H.send_polls, true, z27);
                                                        break;
                                                    }
                                                } else {
                                                    ni2Var.e(ki6.M0(2131743136, null), "", !uh2Var.H.send_reactions, false, z27);
                                                    break;
                                                }
                                            } else {
                                                String M06 = ki6.M0(2131745166, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = uh2Var.H;
                                                ni2Var.e(M06, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z27);
                                                break;
                                            }
                                        } else {
                                            ni2Var.e(ki6.M0(2131745162, "SendMediaPermissionRound"), "", !uh2Var.H.send_roundvideos, true, z27);
                                            break;
                                        }
                                    } else {
                                        ni2Var.e(ki6.M0(2131745159, "SendMediaPermissionVoice"), "", !uh2Var.H.send_voices, true, z27);
                                        break;
                                    }
                                } else {
                                    ni2Var.e(ki6.M0(2131745165, "SendMediaPermissionFiles"), "", !uh2Var.H.send_docs, true, z27);
                                    break;
                                }
                            } else {
                                ni2Var.e(ki6.M0(2131745164, "SendMediaPermissionMusic"), "", !uh2Var.H.send_audios, true, z27);
                                break;
                            }
                        } else {
                            ni2Var.e(ki6.M0(2131745161, "SendMediaPermissionStickersGifs"), "", !uh2Var.H.send_stickers, true, z27);
                            break;
                        }
                    } else {
                        ni2Var.e(ki6.M0(2131745160, "SendMediaPermissionVideos"), "", !uh2Var.H.send_videos, true, z27);
                        break;
                    }
                } else {
                    ni2Var.e(ki6.M0(2131745163, "SendMediaPermissionPhotos"), "", !uh2Var.H.send_photos, true, z27);
                    break;
                }
                break;
            case 16:
                xfe xfeVar = (xfe) view;
                if (i != uh2Var.k1) {
                    if (i != uh2Var.l1) {
                        if (i == uh2Var.q0) {
                            xfeVar.f(ki6.M0(2131749068, null), uh2Var.B1, false);
                            break;
                        }
                    } else {
                        xfeVar.f(ki6.M0(2131752218, null), uh2Var.z1, false);
                        break;
                    }
                } else {
                    String M07 = ki6.M0(2131752220, null);
                    boolean z28 = uh2Var.y1;
                    xfeVar.f(M07, z28, z28);
                    break;
                }
                break;
            case 17:
                eva evaVar = (eva) view;
                if (i == uh2Var.t0) {
                    int[] a = eva.a(new int[]{1, 10, 50, 100, yv7.d3, yv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) uh2Var.getMessagesController().r4.X1.f());
                    int k = (int) Utilities.k(uh2Var.D1, uh2Var.getMessagesController().r4.X1.f(), 1L);
                    zx1 zx1Var = new zx1((byte) 13);
                    dva dvaVar = new dva();
                    dvaVar.c = a;
                    dvaVar.d = (byte) 20;
                    dvaVar.e = zx1Var;
                    evaVar.d(k, dvaVar, new mg2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        wie wieVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        uh2 uh2Var = this.d;
        switch (i) {
            case 0:
                int i2 = uh2Var.R;
                kq6 kq6Var = new kq6((i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, null, this.c, uh2Var.h1 == 0);
                kq6Var.setDelegate(new ph2(this, false ? 1 : 0));
                view2 = kq6Var;
                view = view2;
                break;
            case 1:
                view = new jge(context);
                break;
            case 2:
                view = new gq6(context, null);
                break;
            case 3:
                view = new yka(context, (g59) null);
                break;
            case 4:
                jge jgeVar = new jge(context);
                if (!uh2Var.s) {
                    if (!uh2Var.w) {
                        jgeVar.setText(ki6.M0(2131747805, null));
                        view = jgeVar;
                        break;
                    } else {
                        jgeVar.setText(ki6.M0(2131747806, null));
                        view = jgeVar;
                        break;
                    }
                } else {
                    jgeVar.setText(ki6.M0(2131747807, null));
                    view = jgeVar;
                    break;
                }
            case 5:
                zl5 zl5Var = new zl5(this.c, aje.F6, 21, 11, false, null);
                zl5Var.setHeight(43);
                view2 = zl5Var;
                view = view2;
                break;
            case 6:
                view = new rhe(context);
                break;
            case 7:
            case 14:
                view = new wfe(context);
                break;
            case 8:
                wieVar = ((e) uh2Var).resourceProvider;
                View id5Var = new id5(26, wieVar, context);
                id5Var.setBackground(null);
                view = id5Var;
                break;
            case 9:
            default:
                cva cvaVar = new cva(context, null);
                cvaVar.b(uh2Var.s1, null, ki6.M0(2131744832, "SlowmodeOff"), ki6.a0(null, null, 2131744831, 5), ki6.a0(null, null, 2131744831, 10), ki6.a0(null, null, 2131744831, 30), ki6.a0(null, null, 2131744833, 1), ki6.a0(null, null, 2131744833, 5), ki6.a0(null, null, 2131744833, 15), ki6.a0(null, null, 2131744836, 1));
                cvaVar.setCallback(new ph2(this, b));
                view = cvaVar;
                break;
            case 10:
                view = new ph6(context, nm.M(40.0f), nm.M(120.0f));
                break;
            case 11:
                kp4 kp4Var = new kp4(context, null);
                kp4Var.setIsSingleCell(true);
                kp4Var.setViewType(6);
                kp4Var.x = false;
                kp4Var.setUseHeaderOffset(false);
                kp4Var.setPaddingLeft(nm.M(5.0f));
                wf9 wf9Var = new wf9(-1, -1);
                int M = nm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) wf9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) wf9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) wf9Var).topMargin = nm.M(30.0f);
                kp4Var.setLayoutParams(wf9Var);
                view = kp4Var;
                break;
            case 12:
                tfe tfeVar = new tfe(23, uh2Var.getResourceProvider(), this.c, false, true);
                tfeVar.x = (byte) 50;
                view = tfeVar;
                break;
            case 13:
                ni2 ni2Var = new ni2(4, 21, uh2Var.getResourceProvider(), this.c, false);
                ni2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ni2Var.getCheckBoxRound().b(aje.P6, aje.a7, aje.e7);
                ni2Var.setEnabled(true);
                view = ni2Var;
                break;
            case 15:
                cva cvaVar2 = new cva(context, null);
                Drawable[] drawableArr = {uh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), uh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), uh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), uh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), uh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = uh2Var.v1;
                cvaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                cvaVar2.setCallback(new ph2(this, r5));
                view2 = cvaVar2;
                view = view2;
                break;
            case 16:
                view = new xfe(context, uh2Var.getResourceProvider());
                break;
            case 17:
                view = new eva(context, uh2Var.getResourceProvider());
                break;
        }
        return new ue9(view);
    }
}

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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kk2 extends tn9 {
    public final Context c;
    public final /* synthetic */ ok2 d;

    public kk2(ok2 ok2Var, Context context) {
        this.d = ok2Var;
        this.c = context;
    }

    @Override // zn9
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.O0) goto L33;
     */
    @Override // tn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 16) {
            ok2 ok2Var = this.d;
            if (i == 7 || i == 14) {
                return fh2.w(2, ok2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((ww6) vo9Var.a).getCurrentObject();
                if (ok2Var.R != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = vo9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == ok2Var.A0) {
                            return fh2.y(13, ok2Var.n);
                        }
                        if (b == ok2Var.M0) {
                            return fh2.y(2, ok2Var.n);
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
        ok2 ok2Var = this.d;
        int i2 = ok2Var.H0;
        if (i >= i2 && i < ok2Var.I0) {
            return (TLObject) ok2Var.I.get(i - i2);
        }
        int i3 = ok2Var.X0;
        if (i >= i3 && i < ok2Var.Y0) {
            return (TLObject) ok2Var.K.get(i - i3);
        }
        int i4 = ok2Var.a1;
        if (i < i4 || i >= ok2Var.b1) {
            return null;
        }
        return (TLObject) ok2Var.J.get(i - i4);
    }

    @Override // zn9
    public final int b() {
        return this.d.g1;
    }

    @Override // zn9
    public final int d(int i) {
        ok2 ok2Var = this.d;
        if (i == ok2Var.C0 || i == ok2Var.D0 || i == ok2Var.y0 || i == ok2Var.w0) {
            return 2;
        }
        if (i >= ok2Var.H0 && i < ok2Var.I0) {
            return 0;
        }
        if (i >= ok2Var.a1 && i < ok2Var.b1) {
            return 0;
        }
        if (i >= ok2Var.X0 && i < ok2Var.Y0) {
            return 0;
        }
        if (i == ok2Var.F0 || i == ok2Var.J0 || i == ok2Var.K0) {
            return 3;
        }
        if (i == ok2Var.G0 || i == ok2Var.V || i == ok2Var.Q0 || i == ok2Var.v0 || i == ok2Var.s0) {
            return 5;
        }
        if (i == ok2Var.e1 || i == ok2Var.S0 || i == ok2Var.U0 || i == ok2Var.x0 || i == ok2Var.B0 || i == ok2Var.N0 || i == ok2Var.P0 || i == ok2Var.m1 || i == ok2Var.r0 || i == ok2Var.u0) {
            return 1;
        }
        if (i == ok2Var.f1) {
            return 4;
        }
        if (i == ok2Var.E0) {
            return 6;
        }
        if (i == ok2Var.j0 || i == ok2Var.k0 || i == ok2Var.p0 || i == ok2Var.l0 || i == ok2Var.m0 || i == ok2Var.W || i == ok2Var.h0 || i == ok2Var.i0 || i == ok2Var.o0 || i == ok2Var.T0) {
            return 7;
        }
        if (i == ok2Var.c1 || i == ok2Var.W0 || i == ok2Var.Z0 || i == ok2Var.j1) {
            return 8;
        }
        if (i == ok2Var.R0) {
            return 9;
        }
        if (i == ok2Var.d1) {
            return 10;
        }
        if (i == ok2Var.i1) {
            return 11;
        }
        if (i == ok2Var.A0 || i == ok2Var.M0 || i == ok2Var.O0) {
            return 12;
        }
        if (ok2Var.y0(i)) {
            return 13;
        }
        if (i == ok2Var.X) {
            return 14;
        }
        if (i == ok2Var.V0) {
            return 15;
        }
        if (i == ok2Var.k1 || i == ok2Var.l1 || i == ok2Var.q0) {
            return 16;
        }
        return i == ok2Var.t0 ? 17 : 0;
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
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
        TLRPC.User b2;
        CharSequence M0;
        boolean z5;
        CharSequence charSequence3;
        CharSequence charSequence4;
        TLRPC.User b22;
        CharSequence sb;
        int i5;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        ok2 ok2Var = this.d;
        int i6 = vo9Var.f;
        View view = vo9Var.a;
        byte b = 5;
        int i7 = R.drawable.permission_locked;
        r14 = true;
        r14 = true;
        boolean z6 = true;
        switch (i6) {
            case 0:
                ww6 ww6Var = (ww6) view;
                ww6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < ok2Var.H0 || i >= (i2 = ok2Var.I0)) {
                    if (i >= ok2Var.X0 && i < (i2 = ok2Var.Y0)) {
                        if (fh2.T(ok2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = ok2Var.b1;
                    }
                    objArr = false;
                } else {
                    if (fh2.T(ok2Var.n)) {
                        break;
                    }
                    objArr = false;
                }
                if (E instanceof TLRPC.User) {
                    j = 0;
                    long j5 = ((TLRPC.User) E).id;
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
                        long F1 = qh7.F1(channelParticipant.peer);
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
                        j2 = F1;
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
                    O0 = ok2Var.getMessagesController().b2(Long.valueOf(j2));
                    objArr2 = objArr;
                } else {
                    i4 = i2;
                    objArr2 = objArr;
                    O0 = ok2Var.getMessagesController().O0(Long.valueOf(-j2));
                }
                if (O0 != null) {
                    int i10 = ok2Var.R;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    ww6Var.c(O0, null, (!objArr2 == true || i3 == 0) ? null : uo6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z9 || (b2 = ok2Var.getMessagesController().b2(Long.valueOf(j3))) == null) {
                                        z4 = false;
                                        charSequence2 = null;
                                    } else if (b2.id == j2) {
                                        M0 = uo6.M0(2131752455, null);
                                    } else {
                                        z4 = false;
                                        charSequence2 = uo6.a0(null, null, 2131751231, lvc.r(b2));
                                    }
                                    ww6Var.c(O0, null, charSequence2, i == i4 + (-1) ? true : z4);
                                    break;
                                } else {
                                    M0 = uo6.M0(2131752356, null);
                                }
                                charSequence2 = M0;
                                z4 = false;
                                ww6Var.c(O0, null, charSequence2, i == i4 + (-1) ? true : z4);
                            }
                        } else {
                            if (!z3 || (b22 = ok2Var.getMessagesController().b2(Long.valueOf(j4))) == null) {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = null;
                            } else {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = uo6.a0(null, null, 2131743181, lvc.r(b22));
                            }
                            ww6Var.c(O0, charSequence3, charSequence4, i != i4 + (-1) ? z5 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights == null) {
                            sb = charSequence;
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            boolean z10 = tL_chatBannedRights.view_messages;
                            if (z10 && ok2Var.H.view_messages != z10) {
                                sb2.append(uo6.M0(2131743154, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && ok2Var.H.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(uo6.M0(2131743144, "UserRestrictionsNoSendText"));
                            }
                            boolean z11 = tL_chatBannedRights.send_media;
                            if (!z11 || ok2Var.H.send_media == z11) {
                                boolean z12 = tL_chatBannedRights.send_photos;
                                if (z12 && ok2Var.H.send_photos != z12) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(uo6.M0(2131743149, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z13 = tL_chatBannedRights.send_videos;
                                if (z13 && ok2Var.H.send_videos != z13) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(uo6.M0(2131743143, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_audios;
                                if (z14 && ok2Var.H.send_audios != z14) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(uo6.M0(2131743150, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z15 = tL_chatBannedRights.send_docs;
                                if (z15 && ok2Var.H.send_docs != z15) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(uo6.M0(2131743152, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z16 = tL_chatBannedRights.send_voices;
                                if (z16 && ok2Var.H.send_voices != z16) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(uo6.M0(2131743142, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z17 = tL_chatBannedRights.send_roundvideos;
                                if (z17 && ok2Var.H.send_roundvideos != z17) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(uo6.M0(2131743146, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(uo6.M0(2131743151, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z18 = tL_chatBannedRights.send_stickers;
                            if (z18 && ok2Var.H.send_stickers != z18) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(uo6.M0(2131743145, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z19 = tL_chatBannedRights.send_polls;
                            if (z19 && ok2Var.H.send_polls != z19) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(uo6.M0(2131743148, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z20 = tL_chatBannedRights.embed_links;
                            if (z20 && !tL_chatBannedRights.send_plain && ok2Var.H.embed_links != z20) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(uo6.M0(2131743157, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z21 = tL_chatBannedRights.invite_users;
                            if (z21 && ok2Var.H.invite_users != z21) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(uo6.M0(2131743156, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z22 = tL_chatBannedRights.pin_messages;
                            if (z22 && ok2Var.H.pin_messages != z22) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(uo6.M0(2131743155, null));
                            }
                            boolean z23 = tL_chatBannedRights.edit_rank;
                            if (z23 && ok2Var.H.edit_rank != z23) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(uo6.M0(2131743158, null));
                            }
                            boolean z24 = tL_chatBannedRights.send_reactions;
                            if (z24 && ok2Var.H.send_reactions != z24) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(uo6.M0(2131743147, null));
                            }
                            boolean z25 = tL_chatBannedRights.change_info;
                            if (z25 && ok2Var.H.change_info != z25) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(uo6.M0(2131743159, null));
                            }
                            if (sb2.length() != 0) {
                                sb2.replace(0, 1, sb2.substring(0, 1).toUpperCase());
                                sb2.append('.');
                            }
                            sb = sb2.toString();
                        }
                        ww6Var.c(O0, null, sb, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                m4c m4cVar = (m4c) view;
                if (i != ok2Var.B0) {
                    if (i != ok2Var.e1) {
                        if (i != ok2Var.S0) {
                            if (i != ok2Var.r0) {
                                if (i != ok2Var.u0) {
                                    if (i != ok2Var.N0) {
                                        if (i != ok2Var.P0) {
                                            if (i != ok2Var.x0) {
                                                if (i != ok2Var.U0) {
                                                    if (i == ok2Var.m1) {
                                                        m4cVar.setText(uo6.M0(ok2Var.y1 ? 2131752217 : 2131752221, null));
                                                        break;
                                                    }
                                                } else if (!ok2Var.u1) {
                                                    m4cVar.setText(uo6.M0(2131749050, null));
                                                    break;
                                                } else {
                                                    m4cVar.setText(uo6.M0(2131749049, null));
                                                    break;
                                                }
                                            } else {
                                                m4cVar.setText(uo6.M0(2131752825, null));
                                                break;
                                            }
                                        } else {
                                            m4cVar.setText(uo6.M0(2131752309, null));
                                            break;
                                        }
                                    } else {
                                        m4cVar.setText(uo6.M0(2131752335, null));
                                        break;
                                    }
                                } else {
                                    m4cVar.setText(uo6.a0(null, null, 2131749065, fc.R0(ok2Var.getMessagesController().r4.X1.f()), String.valueOf(((int) (ok2Var.getMessagesController().r4.H3.i * ((ok2Var.D1 * (ok2Var.getMessagesController().r4.X1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                m4cVar.setText(uo6.M0(2131749067, null));
                                break;
                            }
                        } else {
                            int v0 = ok2.v0(ok2Var.s1);
                            if (ok2Var.r != null && v0 != 0) {
                                m4cVar.setText(uo6.a0(null, null, 2131744834, v0 < 60 ? uo6.G(v0, "Seconds", new Object[0]) : v0 < 3600 ? uo6.G(v0 / 60, "Minutes", new Object[0]) : uo6.G((v0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                m4cVar.setText(uo6.M0(2131744835, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = ok2Var.R;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!ok2Var.s || ok2Var.h1 != 0) {
                                        m4cVar.setText("");
                                        break;
                                    } else {
                                        m4cVar.setText(uo6.M0(2131752307, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (ok2Var.C0 == -1) {
                                m4cVar.setText("");
                                break;
                            } else if (!ok2Var.s) {
                                m4cVar.setText(uo6.M0(2131748284, "MegaAdminsInfo"));
                                break;
                            } else {
                                m4cVar.setText(uo6.M0(2131752452, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!ok2Var.s) {
                            if (!ok2Var.w) {
                                m4cVar.setText(uo6.M0(2131747805, null));
                                break;
                            } else {
                                m4cVar.setText(uo6.M0(2131747806, null));
                                break;
                            }
                        } else {
                            m4cVar.setText(uo6.M0(2131747807, null));
                            break;
                        }
                    }
                } else {
                    m4cVar.setText(uo6.M0(2131752399, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                sw6 sw6Var = (sw6) view;
                sw6Var.a(d7c.g6, d7c.A6);
                if (i != ok2Var.C0) {
                    if (i != ok2Var.y0) {
                        if (i != ok2Var.D0) {
                            if (i == ok2Var.w0) {
                                sw6Var.a(d7c.p6, d7c.o6);
                                sw6Var.b(R.drawable.msg_channel, 5, uo6.M0(2131752826, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            sw6Var.a(d7c.p6, d7c.o6);
                            if ((!ok2Var.T || ok2Var.U) && ok2Var.c1 == -1 && !ok2Var.I.isEmpty()) {
                                r13 = true;
                            }
                            sw6Var.b(R.drawable.msg_link2, 5, uo6.M0(2131752333, "ChannelInviteViaLink"), r13);
                            break;
                        }
                    } else {
                        sw6Var.b(R.drawable.msg_log, 5, uo6.M0(2131751002, null), ok2Var.A0 > ok2Var.y0);
                        break;
                    }
                } else {
                    int i12 = ok2Var.R;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    sw6Var.a(d7c.p6, d7c.o6);
                                    if (ok2Var.D0 != -1 || ((!ok2Var.T || ok2Var.U) && ok2Var.c1 == -1 && !ok2Var.I.isEmpty())) {
                                        r13 = true;
                                    }
                                    if (!ok2Var.s) {
                                        sw6Var.b(R.drawable.msg_contact_add, 5, uo6.M0(2131754394, null), r13);
                                        break;
                                    } else {
                                        sw6Var.b(R.drawable.msg_contact_add, 5, uo6.M0(2131754376, null), r13);
                                        break;
                                    }
                                }
                            } else {
                                sw6Var.a(d7c.p6, d7c.o6);
                                sw6Var.b(R.drawable.msg_admin_add, 5, uo6.M0(2131752471, "ChannelAddAdmin"), !ok2Var.T || ok2Var.U);
                                break;
                            }
                        } else {
                            sw6Var.b(R.drawable.msg_user_remove, 5, uo6.M0(2131752388, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        sw6Var.a(d7c.p6, d7c.o6);
                        sw6Var.b(R.drawable.msg_contact_add, 5, uo6.M0(2131752470, "ChannelAddException"), ok2Var.H0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                tr5 tr5Var = (tr5) view;
                if (i != ok2Var.G0) {
                    if (i != ok2Var.V) {
                        if (i != ok2Var.Q0) {
                            if (i != ok2Var.v0) {
                                if (i == ok2Var.s0) {
                                    tr5Var.setText(uo6.M0(2131749066, null));
                                    break;
                                }
                            } else {
                                tr5Var.setText(uo6.M0(2131752827, null));
                                break;
                            }
                        } else {
                            tr5Var.setText(uo6.M0(2131744837, null));
                            break;
                        }
                    } else {
                        tr5Var.setText(uo6.M0(ok2Var.w ? 2131751808 : 2131752261, null));
                        break;
                    }
                } else if (ok2Var.R != 0) {
                    tr5Var.setText(uo6.M0(2131752233, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = ok2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : ok2Var.I.size();
                    if (size == 0) {
                        tr5Var.setText(uo6.M0(2131752387, null));
                        break;
                    } else {
                        tr5Var.setText(uo6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                u5c u5cVar = (u5c) view;
                String M02 = uo6.M0(2131752389, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = ok2Var.r;
                u5cVar.c(M02, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                z3c z3cVar = (z3c) view;
                z3cVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = z3cVar.getCheckBox();
                int i13 = d7c.l7;
                int i14 = d7c.P6;
                int i15 = d7c.X5;
                checkBox.d(i13, i14, i15, i15);
                boolean z26 = z3cVar.getTag() != null && ((Integer) z3cVar.getTag()).intValue() == i;
                z3cVar.setTag(Integer.valueOf(i));
                if (i == ok2Var.j0) {
                    z3cVar.d(uo6.M0(ok2Var.w ? 2131751890 : 2131743165, null), (ok2Var.H.change_info || fh2.t0(ok2Var.n)) ? false : true, ok2Var.o0 != -1, z26);
                } else if (i == ok2Var.p0) {
                    z3cVar.d(uo6.M0(2131751889, null), !ok2Var.H.manage_linked_peers, false, z26);
                } else if (i == ok2Var.k0) {
                    z3cVar.d(uo6.M0(2131743160, "UserRestrictionsInviteUsers"), !ok2Var.H.invite_users, true, z26);
                } else if (i == ok2Var.l0) {
                    z3cVar.d(uo6.M0(2131743141, null), (ok2Var.H.pin_messages || fh2.t0(ok2Var.n)) ? false : true, true, z26);
                } else if (i == ok2Var.m0) {
                    z3cVar.d(uo6.M0(2131743162, null), !ok2Var.H.edit_rank, true, z26);
                } else if (i == ok2Var.W) {
                    z3cVar.d(uo6.M0(2131743134, "UserRestrictionsSendText"), !ok2Var.H.send_plain, true, z26);
                } else if (i == ok2Var.T0) {
                    z3cVar.d(uo6.M0(2131749051, null), ok2Var.u1, false, z26);
                    z3cVar.getCheckBox().setDrawIconType(0);
                    z3cVar.getCheckBox().d(d7c.G6, d7c.H6, i15, i15);
                } else if (i == ok2Var.X) {
                    int w0 = ok2.w0(ok2Var.H);
                    z3cVar.d(uo6.M0(2131743139, "UserRestrictionsSendMedia"), w0 > 0, true, z26);
                    Locale locale = Locale.US;
                    z3cVar.a(new d25(this, z3cVar, r13, b), bs1.o(w0, "/10"), !ok2Var.o1);
                } else if (i == ok2Var.h0) {
                    z3cVar.d(uo6.M0(2131743135, "UserRestrictionsSendStickers"), !ok2Var.H.send_stickers, true, z26);
                } else if (i == ok2Var.i0) {
                    z3cVar.d(uo6.M0(2131743161, "UserRestrictionsEmbedLinks"), !ok2Var.H.embed_links, true, z26);
                } else if (i == ok2Var.g0) {
                    z3cVar.d(uo6.M0(2131743137, "UserRestrictionsSendPollsShort"), !ok2Var.H.send_polls, true, false);
                } else if (i == ok2Var.o0) {
                    z3cVar.d(uo6.M0(2131751623, "CreateTopicsPermission"), !ok2Var.H.manage_topics, false, z26);
                }
                if (i == ok2Var.l0 || i == ok2Var.j0) {
                    i5 = ((e) ok2Var).currentAccount;
                    if (fh2.Z(i5, ok2Var.Q)) {
                        z3cVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!fh2.w(2, ok2Var.n)) {
                    z3cVar.setIcon(0);
                    break;
                } else if ((i == ok2Var.k0 && !fh2.y(3, ok2Var.n)) || ((i == ok2Var.l0 && !fh2.y(0, ok2Var.n)) || ((i == ok2Var.j0 && !fh2.y(1, ok2Var.n)) || ((i == ok2Var.o0 && !fh2.y(15, ok2Var.n)) || (fh2.t0(ok2Var.n) && (i == ok2Var.l0 || i == ok2Var.j0)))))) {
                    z3cVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    z3cVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                rh5 rh5Var = (rh5) view;
                if (i != ok2Var.c1) {
                    if (i != ok2Var.Z0) {
                        if (i != ok2Var.W0) {
                            if (i == ok2Var.j1) {
                                rh5Var.setText("");
                                break;
                            }
                        } else if (fh2.T(ok2Var.n) && !ok2Var.n.megagroup) {
                            rh5Var.setText(uo6.M0(2131752357, "ChannelContacts"));
                            break;
                        } else {
                            rh5Var.setText(uo6.M0(2131749098, "GroupContacts"));
                            break;
                        }
                    } else {
                        rh5Var.setText(uo6.M0(2131752384, "ChannelBots"));
                        break;
                    }
                } else if (fh2.T(ok2Var.n) && !ok2Var.n.megagroup) {
                    rh5Var.setText(uo6.M0(2131752263, "ChannelOtherSubscribers"));
                    break;
                } else {
                    rh5Var.setText(uo6.M0(2131752265, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                nt4 nt4Var = (nt4) view;
                if (ok2Var.R != 0) {
                    nt4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = ok2Var.r;
                    nt4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                w3c w3cVar = (w3c) view;
                if (i != ok2Var.A0) {
                    if (i != ok2Var.M0) {
                        if (i == ok2Var.O0) {
                            w3cVar.getCheckBox().setIcon(0);
                            String M03 = uo6.M0(2131752310, null);
                            TLRPC.Chat chat = ok2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z6 = false;
                            }
                            w3cVar.l(M03, z6, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = w3cVar.getCheckBox();
                        if (fh2.y(2, ok2Var.n) && ((chatFull = ok2Var.r) == null || chatFull.participants_hidden || ok2Var.t0() >= ok2Var.getMessagesController().r4.G1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M04 = uo6.M0(2131752336, null);
                        TLRPC.ChatFull chatFull6 = ok2Var.r;
                        w3cVar.l(M04, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = w3cVar.getCheckBox();
                    if (fh2.y(13, ok2Var.n) && ((chatFull2 = ok2Var.r) == null || chatFull2.antispam || ok2Var.t0() >= ok2Var.getMessagesController().r4.F1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M05 = uo6.M0(2131752404, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = ok2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r13 = true;
                    }
                    w3cVar.n(R.drawable.msg_policy, M05, r13);
                    break;
                }
                break;
            case 13:
                hl2 hl2Var = (hl2) view;
                boolean z27 = hl2Var.getTag() != null && ((Integer) hl2Var.getTag()).intValue() == i;
                hl2Var.setTag(Integer.valueOf(i));
                if (i != ok2Var.Y) {
                    if (i != ok2Var.Z) {
                        if (i != ok2Var.a0) {
                            if (i != ok2Var.b0) {
                                if (i != ok2Var.c0) {
                                    if (i != ok2Var.d0) {
                                        if (i != ok2Var.e0) {
                                            if (i != ok2Var.f0) {
                                                if (i != ok2Var.n0) {
                                                    if (i != ok2Var.g0) {
                                                        hl2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        hl2Var.e(uo6.M0(2131745158, "SendMediaPolls"), "", !ok2Var.H.send_polls, true, z27);
                                                        break;
                                                    }
                                                } else {
                                                    hl2Var.e(uo6.M0(2131743136, null), "", !ok2Var.H.send_reactions, false, z27);
                                                    break;
                                                }
                                            } else {
                                                String M06 = uo6.M0(2131745166, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = ok2Var.H;
                                                hl2Var.e(M06, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z27);
                                                break;
                                            }
                                        } else {
                                            hl2Var.e(uo6.M0(2131745162, "SendMediaPermissionRound"), "", !ok2Var.H.send_roundvideos, true, z27);
                                            break;
                                        }
                                    } else {
                                        hl2Var.e(uo6.M0(2131745159, "SendMediaPermissionVoice"), "", !ok2Var.H.send_voices, true, z27);
                                        break;
                                    }
                                } else {
                                    hl2Var.e(uo6.M0(2131745165, "SendMediaPermissionFiles"), "", !ok2Var.H.send_docs, true, z27);
                                    break;
                                }
                            } else {
                                hl2Var.e(uo6.M0(2131745164, "SendMediaPermissionMusic"), "", !ok2Var.H.send_audios, true, z27);
                                break;
                            }
                        } else {
                            hl2Var.e(uo6.M0(2131745161, "SendMediaPermissionStickersGifs"), "", !ok2Var.H.send_stickers, true, z27);
                            break;
                        }
                    } else {
                        hl2Var.e(uo6.M0(2131745160, "SendMediaPermissionVideos"), "", !ok2Var.H.send_videos, true, z27);
                        break;
                    }
                } else {
                    hl2Var.e(uo6.M0(2131745163, "SendMediaPermissionPhotos"), "", !ok2Var.H.send_photos, true, z27);
                    break;
                }
                break;
            case 16:
                a4c a4cVar = (a4c) view;
                if (i != ok2Var.k1) {
                    if (i != ok2Var.l1) {
                        if (i == ok2Var.q0) {
                            a4cVar.f(uo6.M0(2131749068, null), ok2Var.B1, false);
                            break;
                        }
                    } else {
                        a4cVar.f(uo6.M0(2131752218, null), ok2Var.z1, false);
                        break;
                    }
                } else {
                    String M07 = uo6.M0(2131752220, null);
                    boolean z28 = ok2Var.y1;
                    a4cVar.f(M07, z28, z28);
                    break;
                }
                break;
            case 17:
                o5b o5bVar = (o5b) view;
                if (i == ok2Var.t0) {
                    int[] a = o5b.a(new int[]{1, 10, 50, 100, v28.d3, v28.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) ok2Var.getMessagesController().r4.W1.f());
                    int k = (int) Utilities.k(ok2Var.D1, ok2Var.getMessagesController().r4.W1.f(), 1L);
                    zz1 zz1Var = new zz1((byte) 13);
                    n5b n5bVar = new n5b();
                    n5bVar.c = a;
                    n5bVar.d = (byte) 20;
                    n5bVar.e = zz1Var;
                    o5bVar.d(k, n5bVar, new fj2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        z6c z6cVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        ok2 ok2Var = this.d;
        switch (i) {
            case 0:
                int i2 = ok2Var.R;
                ww6 ww6Var = new ww6((i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, null, this.c, ok2Var.h1 == 0);
                ww6Var.setDelegate(new jk2(this, false ? 1 : 0));
                view2 = ww6Var;
                view = view2;
                break;
            case 1:
                view = new m4c(context);
                break;
            case 2:
                view = new sw6(context, null);
                break;
            case 3:
                view = new qua(context, (hd9) null);
                break;
            case 4:
                m4c m4cVar = new m4c(context);
                if (!ok2Var.s) {
                    if (!ok2Var.w) {
                        m4cVar.setText(uo6.M0(2131747805, null));
                        view = m4cVar;
                        break;
                    } else {
                        m4cVar.setText(uo6.M0(2131747806, null));
                        view = m4cVar;
                        break;
                    }
                } else {
                    m4cVar.setText(uo6.M0(2131747807, null));
                    view = m4cVar;
                    break;
                }
            case 5:
                tr5 tr5Var = new tr5(this.c, d7c.F6, 21, 11, false, null);
                tr5Var.setHeight(43);
                view2 = tr5Var;
                view = view2;
                break;
            case 6:
                view = new u5c(context);
                break;
            case 7:
            case 14:
                view = new z3c(context);
                break;
            case 8:
                z6cVar = ((e) ok2Var).resourceProvider;
                View rh5Var = new rh5(26, z6cVar, context);
                rh5Var.setBackground(null);
                view = rh5Var;
                break;
            case 9:
            default:
                m5b m5bVar = new m5b(context, null);
                m5bVar.b(ok2Var.s1, null, uo6.M0(2131744832, "SlowmodeOff"), uo6.a0(null, null, 2131744831, 5), uo6.a0(null, null, 2131744831, 10), uo6.a0(null, null, 2131744831, 30), uo6.a0(null, null, 2131744833, 1), uo6.a0(null, null, 2131744833, 5), uo6.a0(null, null, 2131744833, 15), uo6.a0(null, null, 2131744836, 1));
                m5bVar.setCallback(new jk2(this, b));
                view = m5bVar;
                break;
            case 10:
                view = new zn6(context, cn.M(40.0f), cn.M(120.0f));
                break;
            case 11:
                nt4 nt4Var = new nt4(context, null);
                nt4Var.setIsSingleCell(true);
                nt4Var.setViewType(6);
                nt4Var.x = false;
                nt4Var.setUseHeaderOffset(false);
                nt4Var.setPaddingLeft(cn.M(5.0f));
                ho9 ho9Var = new ho9(-1, -1);
                int M = cn.M(12.0f);
                ((ViewGroup.MarginLayoutParams) ho9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) ho9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) ho9Var).topMargin = cn.M(30.0f);
                nt4Var.setLayoutParams(ho9Var);
                view = nt4Var;
                break;
            case 12:
                w3c w3cVar = new w3c(23, ok2Var.getResourceProvider(), this.c, false, true);
                w3cVar.x = (byte) 50;
                view = w3cVar;
                break;
            case 13:
                hl2 hl2Var = new hl2(4, 21, ok2Var.getResourceProvider(), this.c, false);
                hl2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                hl2Var.getCheckBoxRound().b(d7c.P6, d7c.a7, d7c.e7);
                hl2Var.setEnabled(true);
                view = hl2Var;
                break;
            case 15:
                m5b m5bVar2 = new m5b(context, null);
                Drawable[] drawableArr = {ok2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), ok2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ok2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ok2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ok2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = ok2Var.v1;
                m5bVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                m5bVar2.setCallback(new jk2(this, r5));
                view2 = m5bVar2;
                view = view2;
                break;
            case 16:
                view = new a4c(context, ok2Var.getResourceProvider());
                break;
            case 17:
                view = new o5b(context, ok2Var.getResourceProvider());
                break;
        }
        return new en9(view);
    }
}

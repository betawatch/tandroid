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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mk2 extends to9 {
    public final Context c;
    public final /* synthetic */ qk2 d;

    public mk2(qk2 qk2Var, Context context) {
        this.d = qk2Var;
        this.c = context;
    }

    @Override // zo9
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.O0) goto L33;
     */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 16) {
            qk2 qk2Var = this.d;
            if (i == 7 || i == 14) {
                return hh2.w(2, qk2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((yw6) vp9Var.a).getCurrentObject();
                if (qk2Var.R != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = vp9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == qk2Var.A0) {
                            return hh2.y(13, qk2Var.n);
                        }
                        if (b == qk2Var.M0) {
                            return hh2.y(2, qk2Var.n);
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
        qk2 qk2Var = this.d;
        int i2 = qk2Var.H0;
        if (i >= i2 && i < qk2Var.I0) {
            return (TLObject) qk2Var.I.get(i - i2);
        }
        int i3 = qk2Var.X0;
        if (i >= i3 && i < qk2Var.Y0) {
            return (TLObject) qk2Var.K.get(i - i3);
        }
        int i4 = qk2Var.a1;
        if (i < i4 || i >= qk2Var.b1) {
            return null;
        }
        return (TLObject) qk2Var.J.get(i - i4);
    }

    @Override // zo9
    public final int b() {
        return this.d.g1;
    }

    @Override // zo9
    public final int d(int i) {
        qk2 qk2Var = this.d;
        if (i == qk2Var.C0 || i == qk2Var.D0 || i == qk2Var.y0 || i == qk2Var.w0) {
            return 2;
        }
        if (i >= qk2Var.H0 && i < qk2Var.I0) {
            return 0;
        }
        if (i >= qk2Var.a1 && i < qk2Var.b1) {
            return 0;
        }
        if (i >= qk2Var.X0 && i < qk2Var.Y0) {
            return 0;
        }
        if (i == qk2Var.F0 || i == qk2Var.J0 || i == qk2Var.K0) {
            return 3;
        }
        if (i == qk2Var.G0 || i == qk2Var.V || i == qk2Var.Q0 || i == qk2Var.v0 || i == qk2Var.s0) {
            return 5;
        }
        if (i == qk2Var.e1 || i == qk2Var.S0 || i == qk2Var.U0 || i == qk2Var.x0 || i == qk2Var.B0 || i == qk2Var.N0 || i == qk2Var.P0 || i == qk2Var.m1 || i == qk2Var.r0 || i == qk2Var.u0) {
            return 1;
        }
        if (i == qk2Var.f1) {
            return 4;
        }
        if (i == qk2Var.E0) {
            return 6;
        }
        if (i == qk2Var.j0 || i == qk2Var.k0 || i == qk2Var.p0 || i == qk2Var.l0 || i == qk2Var.m0 || i == qk2Var.W || i == qk2Var.h0 || i == qk2Var.i0 || i == qk2Var.o0 || i == qk2Var.T0) {
            return 7;
        }
        if (i == qk2Var.c1 || i == qk2Var.W0 || i == qk2Var.Z0 || i == qk2Var.j1) {
            return 8;
        }
        if (i == qk2Var.R0) {
            return 9;
        }
        if (i == qk2Var.d1) {
            return 10;
        }
        if (i == qk2Var.i1) {
            return 11;
        }
        if (i == qk2Var.A0 || i == qk2Var.M0 || i == qk2Var.O0) {
            return 12;
        }
        if (qk2Var.y0(i)) {
            return 13;
        }
        if (i == qk2Var.X) {
            return 14;
        }
        if (i == qk2Var.V0) {
            return 15;
        }
        if (i == qk2Var.k1 || i == qk2Var.l1 || i == qk2Var.q0) {
            return 16;
        }
        return i == qk2Var.t0 ? 17 : 0;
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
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
        TLObject N0;
        boolean z4;
        CharSequence charSequence2;
        TLRPC.User a2;
        CharSequence M0;
        boolean z5;
        CharSequence charSequence3;
        CharSequence charSequence4;
        TLRPC.User a22;
        CharSequence sb;
        int i5;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        qk2 qk2Var = this.d;
        int i6 = vp9Var.f;
        View view = vp9Var.a;
        byte b = 5;
        int i7 = R.drawable.permission_locked;
        r14 = true;
        r14 = true;
        boolean z6 = true;
        switch (i6) {
            case 0:
                yw6 yw6Var = (yw6) view;
                yw6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < qk2Var.H0 || i >= (i2 = qk2Var.I0)) {
                    if (i >= qk2Var.X0 && i < (i2 = qk2Var.Y0)) {
                        if (hh2.T(qk2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = qk2Var.b1;
                    }
                    objArr = false;
                } else {
                    if (hh2.T(qk2Var.n)) {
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
                        long F1 = fi7.F1(channelParticipant.peer);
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
                    N0 = qk2Var.getMessagesController().a2(Long.valueOf(j2));
                    objArr2 = objArr;
                } else {
                    i4 = i2;
                    objArr2 = objArr;
                    N0 = qk2Var.getMessagesController().N0(Long.valueOf(-j2));
                }
                if (N0 != null) {
                    int i10 = qk2Var.R;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    yw6Var.c(N0, null, (!objArr2 == true || i3 == 0) ? null : xo6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z9 || (a2 = qk2Var.getMessagesController().a2(Long.valueOf(j3))) == null) {
                                        z4 = false;
                                        charSequence2 = null;
                                    } else if (a2.id == j2) {
                                        M0 = xo6.M0(2131752455, null);
                                    } else {
                                        z4 = false;
                                        charSequence2 = xo6.a0(null, null, 2131751231, uwc.r(a2));
                                    }
                                    yw6Var.c(N0, null, charSequence2, i == i4 + (-1) ? true : z4);
                                    break;
                                } else {
                                    M0 = xo6.M0(2131752356, null);
                                }
                                charSequence2 = M0;
                                z4 = false;
                                yw6Var.c(N0, null, charSequence2, i == i4 + (-1) ? true : z4);
                            }
                        } else {
                            if (!z3 || (a22 = qk2Var.getMessagesController().a2(Long.valueOf(j4))) == null) {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = null;
                            } else {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = xo6.a0(null, null, 2131743178, uwc.r(a22));
                            }
                            yw6Var.c(N0, charSequence3, charSequence4, i != i4 + (-1) ? z5 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights == null) {
                            sb = charSequence;
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            boolean z10 = tL_chatBannedRights.view_messages;
                            if (z10 && qk2Var.H.view_messages != z10) {
                                sb2.append(xo6.M0(2131743151, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && qk2Var.H.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(xo6.M0(2131743141, "UserRestrictionsNoSendText"));
                            }
                            boolean z11 = tL_chatBannedRights.send_media;
                            if (!z11 || qk2Var.H.send_media == z11) {
                                boolean z12 = tL_chatBannedRights.send_photos;
                                if (z12 && qk2Var.H.send_photos != z12) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(xo6.M0(2131743146, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z13 = tL_chatBannedRights.send_videos;
                                if (z13 && qk2Var.H.send_videos != z13) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(xo6.M0(2131743140, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_audios;
                                if (z14 && qk2Var.H.send_audios != z14) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(xo6.M0(2131743147, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z15 = tL_chatBannedRights.send_docs;
                                if (z15 && qk2Var.H.send_docs != z15) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(xo6.M0(2131743149, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z16 = tL_chatBannedRights.send_voices;
                                if (z16 && qk2Var.H.send_voices != z16) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(xo6.M0(2131743139, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z17 = tL_chatBannedRights.send_roundvideos;
                                if (z17 && qk2Var.H.send_roundvideos != z17) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(xo6.M0(2131743143, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(xo6.M0(2131743148, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z18 = tL_chatBannedRights.send_stickers;
                            if (z18 && qk2Var.H.send_stickers != z18) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(xo6.M0(2131743142, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z19 = tL_chatBannedRights.send_polls;
                            if (z19 && qk2Var.H.send_polls != z19) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(xo6.M0(2131743145, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z20 = tL_chatBannedRights.embed_links;
                            if (z20 && !tL_chatBannedRights.send_plain && qk2Var.H.embed_links != z20) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(xo6.M0(2131743154, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z21 = tL_chatBannedRights.invite_users;
                            if (z21 && qk2Var.H.invite_users != z21) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(xo6.M0(2131743153, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z22 = tL_chatBannedRights.pin_messages;
                            if (z22 && qk2Var.H.pin_messages != z22) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(xo6.M0(2131743152, null));
                            }
                            boolean z23 = tL_chatBannedRights.edit_rank;
                            if (z23 && qk2Var.H.edit_rank != z23) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(xo6.M0(2131743155, null));
                            }
                            boolean z24 = tL_chatBannedRights.send_reactions;
                            if (z24 && qk2Var.H.send_reactions != z24) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(xo6.M0(2131743144, null));
                            }
                            boolean z25 = tL_chatBannedRights.change_info;
                            if (z25 && qk2Var.H.change_info != z25) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(xo6.M0(2131743156, null));
                            }
                            if (sb2.length() != 0) {
                                sb2.replace(0, 1, sb2.substring(0, 1).toUpperCase());
                                sb2.append('.');
                            }
                            sb = sb2.toString();
                        }
                        yw6Var.c(N0, null, sb, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                s5c s5cVar = (s5c) view;
                if (i != qk2Var.B0) {
                    if (i != qk2Var.e1) {
                        if (i != qk2Var.S0) {
                            if (i != qk2Var.r0) {
                                if (i != qk2Var.u0) {
                                    if (i != qk2Var.N0) {
                                        if (i != qk2Var.P0) {
                                            if (i != qk2Var.x0) {
                                                if (i != qk2Var.U0) {
                                                    if (i == qk2Var.m1) {
                                                        s5cVar.setText(xo6.M0(qk2Var.y1 ? 2131752217 : 2131752221, null));
                                                        break;
                                                    }
                                                } else if (!qk2Var.u1) {
                                                    s5cVar.setText(xo6.M0(2131749047, null));
                                                    break;
                                                } else {
                                                    s5cVar.setText(xo6.M0(2131749046, null));
                                                    break;
                                                }
                                            } else {
                                                s5cVar.setText(xo6.M0(2131752825, null));
                                                break;
                                            }
                                        } else {
                                            s5cVar.setText(xo6.M0(2131752309, null));
                                            break;
                                        }
                                    } else {
                                        s5cVar.setText(xo6.M0(2131752335, null));
                                        break;
                                    }
                                } else {
                                    s5cVar.setText(xo6.a0(null, null, 2131749062, fc.R0(qk2Var.getMessagesController().r4.X1.f()), String.valueOf(((int) (qk2Var.getMessagesController().r4.H3.i * ((qk2Var.D1 * (qk2Var.getMessagesController().r4.X1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                s5cVar.setText(xo6.M0(2131749064, null));
                                break;
                            }
                        } else {
                            int u0 = qk2.u0(qk2Var.s1);
                            if (qk2Var.r != null && u0 != 0) {
                                s5cVar.setText(xo6.a0(null, null, 2131744831, u0 < 60 ? xo6.G(u0, "Seconds", new Object[0]) : u0 < 3600 ? xo6.G(u0 / 60, "Minutes", new Object[0]) : xo6.G((u0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                s5cVar.setText(xo6.M0(2131744832, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = qk2Var.R;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!qk2Var.s || qk2Var.h1 != 0) {
                                        s5cVar.setText("");
                                        break;
                                    } else {
                                        s5cVar.setText(xo6.M0(2131752307, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (qk2Var.C0 == -1) {
                                s5cVar.setText("");
                                break;
                            } else if (!qk2Var.s) {
                                s5cVar.setText(xo6.M0(2131748281, "MegaAdminsInfo"));
                                break;
                            } else {
                                s5cVar.setText(xo6.M0(2131752452, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!qk2Var.s) {
                            if (!qk2Var.w) {
                                s5cVar.setText(xo6.M0(2131747802, null));
                                break;
                            } else {
                                s5cVar.setText(xo6.M0(2131747803, null));
                                break;
                            }
                        } else {
                            s5cVar.setText(xo6.M0(2131747804, null));
                            break;
                        }
                    }
                } else {
                    s5cVar.setText(xo6.M0(2131752399, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                vw6 vw6Var = (vw6) view;
                vw6Var.a(l8c.g6, l8c.A6);
                if (i != qk2Var.C0) {
                    if (i != qk2Var.y0) {
                        if (i != qk2Var.D0) {
                            if (i == qk2Var.w0) {
                                vw6Var.a(l8c.p6, l8c.o6);
                                vw6Var.b(R.drawable.msg_channel, 5, xo6.M0(2131752826, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            vw6Var.a(l8c.p6, l8c.o6);
                            if ((!qk2Var.T || qk2Var.U) && qk2Var.c1 == -1 && !qk2Var.I.isEmpty()) {
                                r13 = true;
                            }
                            vw6Var.b(R.drawable.msg_link2, 5, xo6.M0(2131752333, "ChannelInviteViaLink"), r13);
                            break;
                        }
                    } else {
                        vw6Var.b(R.drawable.msg_log, 5, xo6.M0(2131751002, null), qk2Var.A0 > qk2Var.y0);
                        break;
                    }
                } else {
                    int i12 = qk2Var.R;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    vw6Var.a(l8c.p6, l8c.o6);
                                    if (qk2Var.D0 != -1 || ((!qk2Var.T || qk2Var.U) && qk2Var.c1 == -1 && !qk2Var.I.isEmpty())) {
                                        r13 = true;
                                    }
                                    if (!qk2Var.s) {
                                        vw6Var.b(R.drawable.msg_contact_add, 5, xo6.M0(2131754394, null), r13);
                                        break;
                                    } else {
                                        vw6Var.b(R.drawable.msg_contact_add, 5, xo6.M0(2131754376, null), r13);
                                        break;
                                    }
                                }
                            } else {
                                vw6Var.a(l8c.p6, l8c.o6);
                                vw6Var.b(R.drawable.msg_admin_add, 5, xo6.M0(2131752471, "ChannelAddAdmin"), !qk2Var.T || qk2Var.U);
                                break;
                            }
                        } else {
                            vw6Var.b(R.drawable.msg_user_remove, 5, xo6.M0(2131752388, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        vw6Var.a(l8c.p6, l8c.o6);
                        vw6Var.b(R.drawable.msg_contact_add, 5, xo6.M0(2131752470, "ChannelAddException"), qk2Var.H0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                xr5 xr5Var = (xr5) view;
                if (i != qk2Var.G0) {
                    if (i != qk2Var.V) {
                        if (i != qk2Var.Q0) {
                            if (i != qk2Var.v0) {
                                if (i == qk2Var.s0) {
                                    xr5Var.setText(xo6.M0(2131749063, null));
                                    break;
                                }
                            } else {
                                xr5Var.setText(xo6.M0(2131752827, null));
                                break;
                            }
                        } else {
                            xr5Var.setText(xo6.M0(2131744834, null));
                            break;
                        }
                    } else {
                        xr5Var.setText(xo6.M0(qk2Var.w ? 2131751808 : 2131752261, null));
                        break;
                    }
                } else if (qk2Var.R != 0) {
                    xr5Var.setText(xo6.M0(2131752233, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = qk2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : qk2Var.I.size();
                    if (size == 0) {
                        xr5Var.setText(xo6.M0(2131752387, null));
                        break;
                    } else {
                        xr5Var.setText(xo6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                b7c b7cVar = (b7c) view;
                String M02 = xo6.M0(2131752389, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = qk2Var.r;
                b7cVar.c(M02, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                f5c f5cVar = (f5c) view;
                f5cVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = f5cVar.getCheckBox();
                int i13 = l8c.l7;
                int i14 = l8c.P6;
                int i15 = l8c.X5;
                checkBox.d(i13, i14, i15, i15);
                boolean z26 = f5cVar.getTag() != null && ((Integer) f5cVar.getTag()).intValue() == i;
                f5cVar.setTag(Integer.valueOf(i));
                if (i == qk2Var.j0) {
                    f5cVar.d(xo6.M0(qk2Var.w ? 2131751890 : 2131743162, null), (qk2Var.H.change_info || hh2.t0(qk2Var.n)) ? false : true, qk2Var.o0 != -1, z26);
                } else if (i == qk2Var.p0) {
                    f5cVar.d(xo6.M0(2131751889, null), !qk2Var.H.manage_linked_peers, false, z26);
                } else if (i == qk2Var.k0) {
                    f5cVar.d(xo6.M0(2131743157, "UserRestrictionsInviteUsers"), !qk2Var.H.invite_users, true, z26);
                } else if (i == qk2Var.l0) {
                    f5cVar.d(xo6.M0(2131743138, null), (qk2Var.H.pin_messages || hh2.t0(qk2Var.n)) ? false : true, true, z26);
                } else if (i == qk2Var.m0) {
                    f5cVar.d(xo6.M0(2131743159, null), !qk2Var.H.edit_rank, true, z26);
                } else if (i == qk2Var.W) {
                    f5cVar.d(xo6.M0(2131743131, "UserRestrictionsSendText"), !qk2Var.H.send_plain, true, z26);
                } else if (i == qk2Var.T0) {
                    f5cVar.d(xo6.M0(2131749048, null), qk2Var.u1, false, z26);
                    f5cVar.getCheckBox().setDrawIconType(0);
                    f5cVar.getCheckBox().d(l8c.G6, l8c.H6, i15, i15);
                } else if (i == qk2Var.X) {
                    int w0 = qk2.w0(qk2Var.H);
                    f5cVar.d(xo6.M0(2131743136, "UserRestrictionsSendMedia"), w0 > 0, true, z26);
                    Locale locale = Locale.US;
                    f5cVar.a(new f25(this, f5cVar, r13, b), ds1.o(w0, "/10"), !qk2Var.o1);
                } else if (i == qk2Var.h0) {
                    f5cVar.d(xo6.M0(2131743132, "UserRestrictionsSendStickers"), !qk2Var.H.send_stickers, true, z26);
                } else if (i == qk2Var.i0) {
                    f5cVar.d(xo6.M0(2131743158, "UserRestrictionsEmbedLinks"), !qk2Var.H.embed_links, true, z26);
                } else if (i == qk2Var.g0) {
                    f5cVar.d(xo6.M0(2131743134, "UserRestrictionsSendPollsShort"), !qk2Var.H.send_polls, true, false);
                } else if (i == qk2Var.o0) {
                    f5cVar.d(xo6.M0(2131751623, "CreateTopicsPermission"), !qk2Var.H.manage_topics, false, z26);
                }
                if (i == qk2Var.l0 || i == qk2Var.j0) {
                    i5 = ((e) qk2Var).currentAccount;
                    if (hh2.Z(i5, qk2Var.Q)) {
                        f5cVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!hh2.w(2, qk2Var.n)) {
                    f5cVar.setIcon(0);
                    break;
                } else if ((i == qk2Var.k0 && !hh2.y(3, qk2Var.n)) || ((i == qk2Var.l0 && !hh2.y(0, qk2Var.n)) || ((i == qk2Var.j0 && !hh2.y(1, qk2Var.n)) || ((i == qk2Var.o0 && !hh2.y(15, qk2Var.n)) || (hh2.t0(qk2Var.n) && (i == qk2Var.l0 || i == qk2Var.j0)))))) {
                    f5cVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    f5cVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                vh5 vh5Var = (vh5) view;
                if (i != qk2Var.c1) {
                    if (i != qk2Var.Z0) {
                        if (i != qk2Var.W0) {
                            if (i == qk2Var.j1) {
                                vh5Var.setText("");
                                break;
                            }
                        } else if (hh2.T(qk2Var.n) && !qk2Var.n.megagroup) {
                            vh5Var.setText(xo6.M0(2131752357, "ChannelContacts"));
                            break;
                        } else {
                            vh5Var.setText(xo6.M0(2131749095, "GroupContacts"));
                            break;
                        }
                    } else {
                        vh5Var.setText(xo6.M0(2131752384, "ChannelBots"));
                        break;
                    }
                } else if (hh2.T(qk2Var.n) && !qk2Var.n.megagroup) {
                    vh5Var.setText(xo6.M0(2131752263, "ChannelOtherSubscribers"));
                    break;
                } else {
                    vh5Var.setText(xo6.M0(2131752265, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                pt4 pt4Var = (pt4) view;
                if (qk2Var.R != 0) {
                    pt4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = qk2Var.r;
                    pt4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                c5c c5cVar = (c5c) view;
                if (i != qk2Var.A0) {
                    if (i != qk2Var.M0) {
                        if (i == qk2Var.O0) {
                            c5cVar.getCheckBox().setIcon(0);
                            String M03 = xo6.M0(2131752310, null);
                            TLRPC.Chat chat = qk2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z6 = false;
                            }
                            c5cVar.l(M03, z6, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = c5cVar.getCheckBox();
                        if (hh2.y(2, qk2Var.n) && ((chatFull = qk2Var.r) == null || chatFull.participants_hidden || qk2Var.t0() >= qk2Var.getMessagesController().r4.G1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M04 = xo6.M0(2131752336, null);
                        TLRPC.ChatFull chatFull6 = qk2Var.r;
                        c5cVar.l(M04, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = c5cVar.getCheckBox();
                    if (hh2.y(13, qk2Var.n) && ((chatFull2 = qk2Var.r) == null || chatFull2.antispam || qk2Var.t0() >= qk2Var.getMessagesController().r4.F1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M05 = xo6.M0(2131752404, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = qk2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r13 = true;
                    }
                    c5cVar.n(R.drawable.msg_policy, M05, r13);
                    break;
                }
                break;
            case 13:
                jl2 jl2Var = (jl2) view;
                boolean z27 = jl2Var.getTag() != null && ((Integer) jl2Var.getTag()).intValue() == i;
                jl2Var.setTag(Integer.valueOf(i));
                if (i != qk2Var.Y) {
                    if (i != qk2Var.Z) {
                        if (i != qk2Var.a0) {
                            if (i != qk2Var.b0) {
                                if (i != qk2Var.c0) {
                                    if (i != qk2Var.d0) {
                                        if (i != qk2Var.e0) {
                                            if (i != qk2Var.f0) {
                                                if (i != qk2Var.n0) {
                                                    if (i != qk2Var.g0) {
                                                        jl2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        jl2Var.e(xo6.M0(2131745155, "SendMediaPolls"), "", !qk2Var.H.send_polls, true, z27);
                                                        break;
                                                    }
                                                } else {
                                                    jl2Var.e(xo6.M0(2131743133, null), "", !qk2Var.H.send_reactions, false, z27);
                                                    break;
                                                }
                                            } else {
                                                String M06 = xo6.M0(2131745163, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = qk2Var.H;
                                                jl2Var.e(M06, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z27);
                                                break;
                                            }
                                        } else {
                                            jl2Var.e(xo6.M0(2131745159, "SendMediaPermissionRound"), "", !qk2Var.H.send_roundvideos, true, z27);
                                            break;
                                        }
                                    } else {
                                        jl2Var.e(xo6.M0(2131745156, "SendMediaPermissionVoice"), "", !qk2Var.H.send_voices, true, z27);
                                        break;
                                    }
                                } else {
                                    jl2Var.e(xo6.M0(2131745162, "SendMediaPermissionFiles"), "", !qk2Var.H.send_docs, true, z27);
                                    break;
                                }
                            } else {
                                jl2Var.e(xo6.M0(2131745161, "SendMediaPermissionMusic"), "", !qk2Var.H.send_audios, true, z27);
                                break;
                            }
                        } else {
                            jl2Var.e(xo6.M0(2131745158, "SendMediaPermissionStickersGifs"), "", !qk2Var.H.send_stickers, true, z27);
                            break;
                        }
                    } else {
                        jl2Var.e(xo6.M0(2131745157, "SendMediaPermissionVideos"), "", !qk2Var.H.send_videos, true, z27);
                        break;
                    }
                } else {
                    jl2Var.e(xo6.M0(2131745160, "SendMediaPermissionPhotos"), "", !qk2Var.H.send_photos, true, z27);
                    break;
                }
                break;
            case 16:
                g5c g5cVar = (g5c) view;
                if (i != qk2Var.k1) {
                    if (i != qk2Var.l1) {
                        if (i == qk2Var.q0) {
                            g5cVar.f(xo6.M0(2131749065, null), qk2Var.B1, false);
                            break;
                        }
                    } else {
                        g5cVar.f(xo6.M0(2131752218, null), qk2Var.z1, false);
                        break;
                    }
                } else {
                    String M07 = xo6.M0(2131752220, null);
                    boolean z28 = qk2Var.y1;
                    g5cVar.f(M07, z28, z28);
                    break;
                }
                break;
            case 17:
                n6b n6bVar = (n6b) view;
                if (i == qk2Var.t0) {
                    int[] a = n6b.a(new int[]{1, 10, 50, 100, j38.d3, j38.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) qk2Var.getMessagesController().r4.W1.f());
                    int k = (int) Utilities.k(qk2Var.D1, qk2Var.getMessagesController().r4.W1.f(), 1L);
                    b02 b02Var = new b02((byte) 13);
                    m6b m6bVar = new m6b();
                    m6bVar.c = a;
                    m6bVar.d = (byte) 20;
                    m6bVar.e = b02Var;
                    n6bVar.d(k, m6bVar, new hj2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        h8c h8cVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        qk2 qk2Var = this.d;
        switch (i) {
            case 0:
                int i2 = qk2Var.R;
                yw6 yw6Var = new yw6((i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, null, this.c, qk2Var.h1 == 0);
                yw6Var.setDelegate(new lk2(this, false ? 1 : 0));
                view2 = yw6Var;
                view = view2;
                break;
            case 1:
                view = new s5c(context);
                break;
            case 2:
                view = new vw6(context, null);
                break;
            case 3:
                view = new qva(context, (dg9) null);
                break;
            case 4:
                s5c s5cVar = new s5c(context);
                if (!qk2Var.s) {
                    if (!qk2Var.w) {
                        s5cVar.setText(xo6.M0(2131747802, null));
                        view = s5cVar;
                        break;
                    } else {
                        s5cVar.setText(xo6.M0(2131747803, null));
                        view = s5cVar;
                        break;
                    }
                } else {
                    s5cVar.setText(xo6.M0(2131747804, null));
                    view = s5cVar;
                    break;
                }
            case 5:
                xr5 xr5Var = new xr5(this.c, l8c.F6, 21, 11, false, null);
                xr5Var.setHeight(43);
                view2 = xr5Var;
                view = view2;
                break;
            case 6:
                view = new b7c(context);
                break;
            case 7:
            case 14:
                view = new f5c(context);
                break;
            case 8:
                h8cVar = ((e) qk2Var).resourceProvider;
                View vh5Var = new vh5(26, h8cVar, context);
                vh5Var.setBackground(null);
                view = vh5Var;
                break;
            case 9:
            default:
                l6b l6bVar = new l6b(context, null);
                l6bVar.b(qk2Var.s1, null, xo6.M0(2131744829, "SlowmodeOff"), xo6.a0(null, null, 2131744828, 5), xo6.a0(null, null, 2131744828, 10), xo6.a0(null, null, 2131744828, 30), xo6.a0(null, null, 2131744830, 1), xo6.a0(null, null, 2131744830, 5), xo6.a0(null, null, 2131744830, 15), xo6.a0(null, null, 2131744833, 1));
                l6bVar.setCallback(new lk2(this, b));
                view = l6bVar;
                break;
            case 10:
                view = new co6(context, cn.M(40.0f), cn.M(120.0f));
                break;
            case 11:
                pt4 pt4Var = new pt4(context, null);
                pt4Var.setIsSingleCell(true);
                pt4Var.setViewType(6);
                pt4Var.x = false;
                pt4Var.setUseHeaderOffset(false);
                pt4Var.setPaddingLeft(cn.M(5.0f));
                hp9 hp9Var = new hp9(-1, -1);
                int M = cn.M(12.0f);
                ((ViewGroup.MarginLayoutParams) hp9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) hp9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) hp9Var).topMargin = cn.M(30.0f);
                pt4Var.setLayoutParams(hp9Var);
                view = pt4Var;
                break;
            case 12:
                c5c c5cVar = new c5c(23, qk2Var.getResourceProvider(), this.c, false, true);
                c5cVar.x = (byte) 50;
                view = c5cVar;
                break;
            case 13:
                jl2 jl2Var = new jl2(4, 21, qk2Var.getResourceProvider(), this.c, false);
                jl2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                jl2Var.getCheckBoxRound().b(l8c.P6, l8c.a7, l8c.e7);
                jl2Var.setEnabled(true);
                view = jl2Var;
                break;
            case 15:
                l6b l6bVar2 = new l6b(context, null);
                Drawable[] drawableArr = {qk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), qk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), qk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), qk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), qk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = qk2Var.v1;
                l6bVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                l6bVar2.setCallback(new lk2(this, r5));
                view2 = l6bVar2;
                view = view2;
                break;
            case 16:
                view = new g5c(context, qk2Var.getResourceProvider());
                break;
            case 17:
                view = new n6b(context, qk2Var.getResourceProvider());
                break;
        }
        return new eo9(view);
    }
}

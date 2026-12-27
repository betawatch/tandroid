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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ck2 extends on9 {
    public final Context c;
    public final /* synthetic */ gk2 d;

    public ck2(gk2 gk2Var, Context context) {
        this.d = gk2Var;
        this.c = context;
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof qw6) {
            ((qw6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.O0) goto L33;
     */
    @Override // on9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        if (i != 16) {
            gk2 gk2Var = this.d;
            if (i == 7 || i == 14) {
                return xg2.w(2, gk2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((qw6) qo9Var.a).getCurrentObject();
                if (gk2Var.R != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = qo9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == gk2Var.A0) {
                            return xg2.y(13, gk2Var.n);
                        }
                        if (b == gk2Var.M0) {
                            return xg2.y(2, gk2Var.n);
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
        gk2 gk2Var = this.d;
        int i2 = gk2Var.H0;
        if (i >= i2 && i < gk2Var.I0) {
            return (TLObject) gk2Var.I.get(i - i2);
        }
        int i3 = gk2Var.X0;
        if (i >= i3 && i < gk2Var.Y0) {
            return (TLObject) gk2Var.K.get(i - i3);
        }
        int i4 = gk2Var.a1;
        if (i < i4 || i >= gk2Var.b1) {
            return null;
        }
        return (TLObject) gk2Var.J.get(i - i4);
    }

    @Override // un9
    public final int b() {
        return this.d.g1;
    }

    @Override // un9
    public final int d(int i) {
        gk2 gk2Var = this.d;
        if (i == gk2Var.C0 || i == gk2Var.D0 || i == gk2Var.y0 || i == gk2Var.w0) {
            return 2;
        }
        if (i >= gk2Var.H0 && i < gk2Var.I0) {
            return 0;
        }
        if (i >= gk2Var.a1 && i < gk2Var.b1) {
            return 0;
        }
        if (i >= gk2Var.X0 && i < gk2Var.Y0) {
            return 0;
        }
        if (i == gk2Var.F0 || i == gk2Var.J0 || i == gk2Var.K0) {
            return 3;
        }
        if (i == gk2Var.G0 || i == gk2Var.V || i == gk2Var.Q0 || i == gk2Var.v0 || i == gk2Var.s0) {
            return 5;
        }
        if (i == gk2Var.e1 || i == gk2Var.S0 || i == gk2Var.U0 || i == gk2Var.x0 || i == gk2Var.B0 || i == gk2Var.N0 || i == gk2Var.P0 || i == gk2Var.m1 || i == gk2Var.r0 || i == gk2Var.u0) {
            return 1;
        }
        if (i == gk2Var.f1) {
            return 4;
        }
        if (i == gk2Var.E0) {
            return 6;
        }
        if (i == gk2Var.j0 || i == gk2Var.k0 || i == gk2Var.p0 || i == gk2Var.l0 || i == gk2Var.m0 || i == gk2Var.W || i == gk2Var.h0 || i == gk2Var.i0 || i == gk2Var.o0 || i == gk2Var.T0) {
            return 7;
        }
        if (i == gk2Var.c1 || i == gk2Var.W0 || i == gk2Var.Z0 || i == gk2Var.j1) {
            return 8;
        }
        if (i == gk2Var.R0) {
            return 9;
        }
        if (i == gk2Var.d1) {
            return 10;
        }
        if (i == gk2Var.i1) {
            return 11;
        }
        if (i == gk2Var.A0 || i == gk2Var.M0 || i == gk2Var.O0) {
            return 12;
        }
        if (gk2Var.y0(i)) {
            return 13;
        }
        if (i == gk2Var.X) {
            return 14;
        }
        if (i == gk2Var.V0) {
            return 15;
        }
        if (i == gk2Var.k1 || i == gk2Var.l1 || i == gk2Var.q0) {
            return 16;
        }
        return i == gk2Var.t0 ? 17 : 0;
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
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
        gk2 gk2Var = this.d;
        int i6 = qo9Var.f;
        View view = qo9Var.a;
        byte b = 5;
        int i7 = R.drawable.permission_locked;
        r14 = true;
        r14 = true;
        boolean z6 = true;
        switch (i6) {
            case 0:
                qw6 qw6Var = (qw6) view;
                qw6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < gk2Var.H0 || i >= (i2 = gk2Var.I0)) {
                    if (i >= gk2Var.X0 && i < (i2 = gk2Var.Y0)) {
                        if (xg2.T(gk2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = gk2Var.b1;
                    }
                    objArr = false;
                } else {
                    if (xg2.T(gk2Var.n)) {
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
                        long F1 = hh7.F1(channelParticipant.peer);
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
                    O0 = gk2Var.getMessagesController().b2(Long.valueOf(j2));
                    objArr2 = objArr;
                } else {
                    i4 = i2;
                    objArr2 = objArr;
                    O0 = gk2Var.getMessagesController().O0(Long.valueOf(-j2));
                }
                if (O0 != null) {
                    int i10 = gk2Var.R;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    qw6Var.c(O0, null, (!objArr2 == true || i3 == 0) ? null : oo6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z9 || (b2 = gk2Var.getMessagesController().b2(Long.valueOf(j3))) == null) {
                                        z4 = false;
                                        charSequence2 = null;
                                    } else if (b2.id == j2) {
                                        M0 = oo6.M0(2131752455, null);
                                    } else {
                                        z4 = false;
                                        charSequence2 = oo6.a0(null, null, 2131751231, nee.r(b2));
                                    }
                                    qw6Var.c(O0, null, charSequence2, i == i4 + (-1) ? true : z4);
                                    break;
                                } else {
                                    M0 = oo6.M0(2131752356, null);
                                }
                                charSequence2 = M0;
                                z4 = false;
                                qw6Var.c(O0, null, charSequence2, i == i4 + (-1) ? true : z4);
                            }
                        } else {
                            if (!z3 || (b22 = gk2Var.getMessagesController().b2(Long.valueOf(j4))) == null) {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = null;
                            } else {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = oo6.a0(null, null, 2131743181, nee.r(b22));
                            }
                            qw6Var.c(O0, charSequence3, charSequence4, i != i4 + (-1) ? z5 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights == null) {
                            sb = charSequence;
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            boolean z10 = tL_chatBannedRights.view_messages;
                            if (z10 && gk2Var.H.view_messages != z10) {
                                sb2.append(oo6.M0(2131743154, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && gk2Var.H.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(oo6.M0(2131743144, "UserRestrictionsNoSendText"));
                            }
                            boolean z11 = tL_chatBannedRights.send_media;
                            if (!z11 || gk2Var.H.send_media == z11) {
                                boolean z12 = tL_chatBannedRights.send_photos;
                                if (z12 && gk2Var.H.send_photos != z12) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(oo6.M0(2131743149, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z13 = tL_chatBannedRights.send_videos;
                                if (z13 && gk2Var.H.send_videos != z13) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(oo6.M0(2131743143, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_audios;
                                if (z14 && gk2Var.H.send_audios != z14) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(oo6.M0(2131743150, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z15 = tL_chatBannedRights.send_docs;
                                if (z15 && gk2Var.H.send_docs != z15) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(oo6.M0(2131743152, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z16 = tL_chatBannedRights.send_voices;
                                if (z16 && gk2Var.H.send_voices != z16) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(oo6.M0(2131743142, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z17 = tL_chatBannedRights.send_roundvideos;
                                if (z17 && gk2Var.H.send_roundvideos != z17) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(oo6.M0(2131743146, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(oo6.M0(2131743151, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z18 = tL_chatBannedRights.send_stickers;
                            if (z18 && gk2Var.H.send_stickers != z18) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(oo6.M0(2131743145, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z19 = tL_chatBannedRights.send_polls;
                            if (z19 && gk2Var.H.send_polls != z19) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(oo6.M0(2131743148, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z20 = tL_chatBannedRights.embed_links;
                            if (z20 && !tL_chatBannedRights.send_plain && gk2Var.H.embed_links != z20) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(oo6.M0(2131743157, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z21 = tL_chatBannedRights.invite_users;
                            if (z21 && gk2Var.H.invite_users != z21) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(oo6.M0(2131743156, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z22 = tL_chatBannedRights.pin_messages;
                            if (z22 && gk2Var.H.pin_messages != z22) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(oo6.M0(2131743155, null));
                            }
                            boolean z23 = tL_chatBannedRights.edit_rank;
                            if (z23 && gk2Var.H.edit_rank != z23) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(oo6.M0(2131743158, null));
                            }
                            boolean z24 = tL_chatBannedRights.send_reactions;
                            if (z24 && gk2Var.H.send_reactions != z24) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(oo6.M0(2131743147, null));
                            }
                            boolean z25 = tL_chatBannedRights.change_info;
                            if (z25 && gk2Var.H.change_info != z25) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(oo6.M0(2131743159, null));
                            }
                            if (sb2.length() != 0) {
                                sb2.replace(0, 1, sb2.substring(0, 1).toUpperCase());
                                sb2.append('.');
                            }
                            sb = sb2.toString();
                        }
                        qw6Var.c(O0, null, sb, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                ond ondVar = (ond) view;
                if (i != gk2Var.B0) {
                    if (i != gk2Var.e1) {
                        if (i != gk2Var.S0) {
                            if (i != gk2Var.r0) {
                                if (i != gk2Var.u0) {
                                    if (i != gk2Var.N0) {
                                        if (i != gk2Var.P0) {
                                            if (i != gk2Var.x0) {
                                                if (i != gk2Var.U0) {
                                                    if (i == gk2Var.m1) {
                                                        ondVar.setText(oo6.M0(gk2Var.y1 ? 2131752217 : 2131752221, null));
                                                        break;
                                                    }
                                                } else if (!gk2Var.u1) {
                                                    ondVar.setText(oo6.M0(2131749050, null));
                                                    break;
                                                } else {
                                                    ondVar.setText(oo6.M0(2131749049, null));
                                                    break;
                                                }
                                            } else {
                                                ondVar.setText(oo6.M0(2131752825, null));
                                                break;
                                            }
                                        } else {
                                            ondVar.setText(oo6.M0(2131752309, null));
                                            break;
                                        }
                                    } else {
                                        ondVar.setText(oo6.M0(2131752335, null));
                                        break;
                                    }
                                } else {
                                    ondVar.setText(oo6.a0(null, null, 2131749065, fc.R0(gk2Var.getMessagesController().r4.Y1.f()), String.valueOf(((int) (gk2Var.getMessagesController().r4.I3.i * ((gk2Var.D1 * (gk2Var.getMessagesController().r4.Y1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                ondVar.setText(oo6.M0(2131749067, null));
                                break;
                            }
                        } else {
                            int v0 = gk2.v0(gk2Var.s1);
                            if (gk2Var.r != null && v0 != 0) {
                                ondVar.setText(oo6.a0(null, null, 2131744834, v0 < 60 ? oo6.G(v0, "Seconds", new Object[0]) : v0 < 3600 ? oo6.G(v0 / 60, "Minutes", new Object[0]) : oo6.G((v0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                ondVar.setText(oo6.M0(2131744835, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = gk2Var.R;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!gk2Var.s || gk2Var.h1 != 0) {
                                        ondVar.setText("");
                                        break;
                                    } else {
                                        ondVar.setText(oo6.M0(2131752307, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (gk2Var.C0 == -1) {
                                ondVar.setText("");
                                break;
                            } else if (!gk2Var.s) {
                                ondVar.setText(oo6.M0(2131748284, "MegaAdminsInfo"));
                                break;
                            } else {
                                ondVar.setText(oo6.M0(2131752452, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!gk2Var.s) {
                            if (!gk2Var.w) {
                                ondVar.setText(oo6.M0(2131747805, null));
                                break;
                            } else {
                                ondVar.setText(oo6.M0(2131747806, null));
                                break;
                            }
                        } else {
                            ondVar.setText(oo6.M0(2131747807, null));
                            break;
                        }
                    }
                } else {
                    ondVar.setText(oo6.M0(2131752399, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                mw6 mw6Var = (mw6) view;
                mw6Var.a(fqd.g6, fqd.A6);
                if (i != gk2Var.C0) {
                    if (i != gk2Var.y0) {
                        if (i != gk2Var.D0) {
                            if (i == gk2Var.w0) {
                                mw6Var.a(fqd.p6, fqd.o6);
                                mw6Var.b(R.drawable.msg_channel, 5, oo6.M0(2131752826, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            mw6Var.a(fqd.p6, fqd.o6);
                            if ((!gk2Var.T || gk2Var.U) && gk2Var.c1 == -1 && !gk2Var.I.isEmpty()) {
                                r13 = true;
                            }
                            mw6Var.b(R.drawable.msg_link2, 5, oo6.M0(2131752333, "ChannelInviteViaLink"), r13);
                            break;
                        }
                    } else {
                        mw6Var.b(R.drawable.msg_log, 5, oo6.M0(2131751002, null), gk2Var.A0 > gk2Var.y0);
                        break;
                    }
                } else {
                    int i12 = gk2Var.R;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    mw6Var.a(fqd.p6, fqd.o6);
                                    if (gk2Var.D0 != -1 || ((!gk2Var.T || gk2Var.U) && gk2Var.c1 == -1 && !gk2Var.I.isEmpty())) {
                                        r13 = true;
                                    }
                                    if (!gk2Var.s) {
                                        mw6Var.b(R.drawable.msg_contact_add, 5, oo6.M0(2131754394, null), r13);
                                        break;
                                    } else {
                                        mw6Var.b(R.drawable.msg_contact_add, 5, oo6.M0(2131754376, null), r13);
                                        break;
                                    }
                                }
                            } else {
                                mw6Var.a(fqd.p6, fqd.o6);
                                mw6Var.b(R.drawable.msg_admin_add, 5, oo6.M0(2131752471, "ChannelAddAdmin"), !gk2Var.T || gk2Var.U);
                                break;
                            }
                        } else {
                            mw6Var.b(R.drawable.msg_user_remove, 5, oo6.M0(2131752388, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        mw6Var.a(fqd.p6, fqd.o6);
                        mw6Var.b(R.drawable.msg_contact_add, 5, oo6.M0(2131752470, "ChannelAddException"), gk2Var.H0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                mr5 mr5Var = (mr5) view;
                if (i != gk2Var.G0) {
                    if (i != gk2Var.V) {
                        if (i != gk2Var.Q0) {
                            if (i != gk2Var.v0) {
                                if (i == gk2Var.s0) {
                                    mr5Var.setText(oo6.M0(2131749066, null));
                                    break;
                                }
                            } else {
                                mr5Var.setText(oo6.M0(2131752827, null));
                                break;
                            }
                        } else {
                            mr5Var.setText(oo6.M0(2131744837, null));
                            break;
                        }
                    } else {
                        mr5Var.setText(oo6.M0(gk2Var.w ? 2131751808 : 2131752261, null));
                        break;
                    }
                } else if (gk2Var.R != 0) {
                    mr5Var.setText(oo6.M0(2131752233, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = gk2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : gk2Var.I.size();
                    if (size == 0) {
                        mr5Var.setText(oo6.M0(2131752387, null));
                        break;
                    } else {
                        mr5Var.setText(oo6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                wod wodVar = (wod) view;
                String M02 = oo6.M0(2131752389, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = gk2Var.r;
                wodVar.c(M02, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                bnd bndVar = (bnd) view;
                bndVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = bndVar.getCheckBox();
                int i13 = fqd.l7;
                int i14 = fqd.P6;
                int i15 = fqd.X5;
                checkBox.d(i13, i14, i15, i15);
                boolean z26 = bndVar.getTag() != null && ((Integer) bndVar.getTag()).intValue() == i;
                bndVar.setTag(Integer.valueOf(i));
                if (i == gk2Var.j0) {
                    bndVar.d(oo6.M0(gk2Var.w ? 2131751890 : 2131743165, null), (gk2Var.H.change_info || xg2.t0(gk2Var.n)) ? false : true, gk2Var.o0 != -1, z26);
                } else if (i == gk2Var.p0) {
                    bndVar.d(oo6.M0(2131751889, null), !gk2Var.H.manage_linked_peers, false, z26);
                } else if (i == gk2Var.k0) {
                    bndVar.d(oo6.M0(2131743160, "UserRestrictionsInviteUsers"), !gk2Var.H.invite_users, true, z26);
                } else if (i == gk2Var.l0) {
                    bndVar.d(oo6.M0(2131743141, null), (gk2Var.H.pin_messages || xg2.t0(gk2Var.n)) ? false : true, true, z26);
                } else if (i == gk2Var.m0) {
                    bndVar.d(oo6.M0(2131743162, null), !gk2Var.H.edit_rank, true, z26);
                } else if (i == gk2Var.W) {
                    bndVar.d(oo6.M0(2131743134, "UserRestrictionsSendText"), !gk2Var.H.send_plain, true, z26);
                } else if (i == gk2Var.T0) {
                    bndVar.d(oo6.M0(2131749051, null), gk2Var.u1, false, z26);
                    bndVar.getCheckBox().setDrawIconType(0);
                    bndVar.getCheckBox().d(fqd.G6, fqd.H6, i15, i15);
                } else if (i == gk2Var.X) {
                    int w0 = gk2.w0(gk2Var.H);
                    bndVar.d(oo6.M0(2131743139, "UserRestrictionsSendMedia"), w0 > 0, true, z26);
                    Locale locale = Locale.US;
                    bndVar.a(new y15(this, bndVar, r13, b), wr1.o(w0, "/10"), !gk2Var.o1);
                } else if (i == gk2Var.h0) {
                    bndVar.d(oo6.M0(2131743135, "UserRestrictionsSendStickers"), !gk2Var.H.send_stickers, true, z26);
                } else if (i == gk2Var.i0) {
                    bndVar.d(oo6.M0(2131743161, "UserRestrictionsEmbedLinks"), !gk2Var.H.embed_links, true, z26);
                } else if (i == gk2Var.g0) {
                    bndVar.d(oo6.M0(2131743137, "UserRestrictionsSendPollsShort"), !gk2Var.H.send_polls, true, false);
                } else if (i == gk2Var.o0) {
                    bndVar.d(oo6.M0(2131751623, "CreateTopicsPermission"), !gk2Var.H.manage_topics, false, z26);
                }
                if (i == gk2Var.l0 || i == gk2Var.j0) {
                    i5 = ((e) gk2Var).currentAccount;
                    if (xg2.Z(i5, gk2Var.Q)) {
                        bndVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!xg2.w(2, gk2Var.n)) {
                    bndVar.setIcon(0);
                    break;
                } else if ((i == gk2Var.k0 && !xg2.y(3, gk2Var.n)) || ((i == gk2Var.l0 && !xg2.y(0, gk2Var.n)) || ((i == gk2Var.j0 && !xg2.y(1, gk2Var.n)) || ((i == gk2Var.o0 && !xg2.y(15, gk2Var.n)) || (xg2.t0(gk2Var.n) && (i == gk2Var.l0 || i == gk2Var.j0)))))) {
                    bndVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    bndVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                kh5 kh5Var = (kh5) view;
                if (i != gk2Var.c1) {
                    if (i != gk2Var.Z0) {
                        if (i != gk2Var.W0) {
                            if (i == gk2Var.j1) {
                                kh5Var.setText("");
                                break;
                            }
                        } else if (xg2.T(gk2Var.n) && !gk2Var.n.megagroup) {
                            kh5Var.setText(oo6.M0(2131752357, "ChannelContacts"));
                            break;
                        } else {
                            kh5Var.setText(oo6.M0(2131749098, "GroupContacts"));
                            break;
                        }
                    } else {
                        kh5Var.setText(oo6.M0(2131752384, "ChannelBots"));
                        break;
                    }
                } else if (xg2.T(gk2Var.n) && !gk2Var.n.megagroup) {
                    kh5Var.setText(oo6.M0(2131752263, "ChannelOtherSubscribers"));
                    break;
                } else {
                    kh5Var.setText(oo6.M0(2131752265, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                ht4 ht4Var = (ht4) view;
                if (gk2Var.R != 0) {
                    ht4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = gk2Var.r;
                    ht4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                ymd ymdVar = (ymd) view;
                if (i != gk2Var.A0) {
                    if (i != gk2Var.M0) {
                        if (i == gk2Var.O0) {
                            ymdVar.getCheckBox().setIcon(0);
                            String M03 = oo6.M0(2131752310, null);
                            TLRPC.Chat chat = gk2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z6 = false;
                            }
                            ymdVar.l(M03, z6, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = ymdVar.getCheckBox();
                        if (xg2.y(2, gk2Var.n) && ((chatFull = gk2Var.r) == null || chatFull.participants_hidden || gk2Var.u0() >= gk2Var.getMessagesController().r4.H1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M04 = oo6.M0(2131752336, null);
                        TLRPC.ChatFull chatFull6 = gk2Var.r;
                        ymdVar.l(M04, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = ymdVar.getCheckBox();
                    if (xg2.y(13, gk2Var.n) && ((chatFull2 = gk2Var.r) == null || chatFull2.antispam || gk2Var.u0() >= gk2Var.getMessagesController().r4.G1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M05 = oo6.M0(2131752404, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = gk2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r13 = true;
                    }
                    ymdVar.n(R.drawable.msg_policy, M05, r13);
                    break;
                }
                break;
            case 13:
                zk2 zk2Var = (zk2) view;
                boolean z27 = zk2Var.getTag() != null && ((Integer) zk2Var.getTag()).intValue() == i;
                zk2Var.setTag(Integer.valueOf(i));
                if (i != gk2Var.Y) {
                    if (i != gk2Var.Z) {
                        if (i != gk2Var.a0) {
                            if (i != gk2Var.b0) {
                                if (i != gk2Var.c0) {
                                    if (i != gk2Var.d0) {
                                        if (i != gk2Var.e0) {
                                            if (i != gk2Var.f0) {
                                                if (i != gk2Var.n0) {
                                                    if (i != gk2Var.g0) {
                                                        zk2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        zk2Var.e(oo6.M0(2131745158, "SendMediaPolls"), "", !gk2Var.H.send_polls, true, z27);
                                                        break;
                                                    }
                                                } else {
                                                    zk2Var.e(oo6.M0(2131743136, null), "", !gk2Var.H.send_reactions, false, z27);
                                                    break;
                                                }
                                            } else {
                                                String M06 = oo6.M0(2131745166, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = gk2Var.H;
                                                zk2Var.e(M06, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z27);
                                                break;
                                            }
                                        } else {
                                            zk2Var.e(oo6.M0(2131745162, "SendMediaPermissionRound"), "", !gk2Var.H.send_roundvideos, true, z27);
                                            break;
                                        }
                                    } else {
                                        zk2Var.e(oo6.M0(2131745159, "SendMediaPermissionVoice"), "", !gk2Var.H.send_voices, true, z27);
                                        break;
                                    }
                                } else {
                                    zk2Var.e(oo6.M0(2131745165, "SendMediaPermissionFiles"), "", !gk2Var.H.send_docs, true, z27);
                                    break;
                                }
                            } else {
                                zk2Var.e(oo6.M0(2131745164, "SendMediaPermissionMusic"), "", !gk2Var.H.send_audios, true, z27);
                                break;
                            }
                        } else {
                            zk2Var.e(oo6.M0(2131745161, "SendMediaPermissionStickersGifs"), "", !gk2Var.H.send_stickers, true, z27);
                            break;
                        }
                    } else {
                        zk2Var.e(oo6.M0(2131745160, "SendMediaPermissionVideos"), "", !gk2Var.H.send_videos, true, z27);
                        break;
                    }
                } else {
                    zk2Var.e(oo6.M0(2131745163, "SendMediaPermissionPhotos"), "", !gk2Var.H.send_photos, true, z27);
                    break;
                }
                break;
            case 16:
                cnd cndVar = (cnd) view;
                if (i != gk2Var.k1) {
                    if (i != gk2Var.l1) {
                        if (i == gk2Var.q0) {
                            cndVar.f(oo6.M0(2131749068, null), gk2Var.B1, false);
                            break;
                        }
                    } else {
                        cndVar.f(oo6.M0(2131752218, null), gk2Var.z1, false);
                        break;
                    }
                } else {
                    String M07 = oo6.M0(2131752220, null);
                    boolean z28 = gk2Var.y1;
                    cndVar.f(M07, z28, z28);
                    break;
                }
                break;
            case 17:
                h5b h5bVar = (h5b) view;
                if (i == gk2Var.t0) {
                    int[] a = h5b.a(new int[]{1, 10, 50, 100, q28.d3, q28.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) gk2Var.getMessagesController().r4.X1.f());
                    int k = (int) Utilities.k(gk2Var.D1, gk2Var.getMessagesController().r4.X1.f(), 1L);
                    tz1 tz1Var = new tz1((byte) 13);
                    g5b g5bVar = new g5b();
                    g5bVar.c = a;
                    g5bVar.d = (byte) 20;
                    g5bVar.e = tz1Var;
                    h5bVar.d(k, g5bVar, new xi2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        bqd bqdVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        gk2 gk2Var = this.d;
        switch (i) {
            case 0:
                int i2 = gk2Var.R;
                qw6 qw6Var = new qw6((i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, null, this.c, gk2Var.h1 == 0);
                qw6Var.setDelegate(new bk2(this, false ? 1 : 0));
                view2 = qw6Var;
                view = view2;
                break;
            case 1:
                view = new ond(context);
                break;
            case 2:
                view = new mw6(context, null);
                break;
            case 3:
                view = new iua(context, (dd9) null);
                break;
            case 4:
                ond ondVar = new ond(context);
                if (!gk2Var.s) {
                    if (!gk2Var.w) {
                        ondVar.setText(oo6.M0(2131747805, null));
                        view = ondVar;
                        break;
                    } else {
                        ondVar.setText(oo6.M0(2131747806, null));
                        view = ondVar;
                        break;
                    }
                } else {
                    ondVar.setText(oo6.M0(2131747807, null));
                    view = ondVar;
                    break;
                }
            case 5:
                mr5 mr5Var = new mr5(this.c, fqd.F6, 21, 11, false, null);
                mr5Var.setHeight(43);
                view2 = mr5Var;
                view = view2;
                break;
            case 6:
                view = new wod(context);
                break;
            case 7:
            case 14:
                view = new bnd(context);
                break;
            case 8:
                bqdVar = ((e) gk2Var).resourceProvider;
                View kh5Var = new kh5(26, bqdVar, context);
                kh5Var.setBackground(null);
                view = kh5Var;
                break;
            case 9:
            default:
                f5b f5bVar = new f5b(context, null);
                f5bVar.b(gk2Var.s1, null, oo6.M0(2131744832, "SlowmodeOff"), oo6.a0(null, null, 2131744831, 5), oo6.a0(null, null, 2131744831, 10), oo6.a0(null, null, 2131744831, 30), oo6.a0(null, null, 2131744833, 1), oo6.a0(null, null, 2131744833, 5), oo6.a0(null, null, 2131744833, 15), oo6.a0(null, null, 2131744836, 1));
                f5bVar.setCallback(new bk2(this, b));
                view = f5bVar;
                break;
            case 10:
                view = new tn6(context, an.M(40.0f), an.M(120.0f));
                break;
            case 11:
                ht4 ht4Var = new ht4(context, null);
                ht4Var.setIsSingleCell(true);
                ht4Var.setViewType(6);
                ht4Var.x = false;
                ht4Var.setUseHeaderOffset(false);
                ht4Var.setPaddingLeft(an.M(5.0f));
                co9 co9Var = new co9(-1, -1);
                int M = an.M(12.0f);
                ((ViewGroup.MarginLayoutParams) co9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) co9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) co9Var).topMargin = an.M(30.0f);
                ht4Var.setLayoutParams(co9Var);
                view = ht4Var;
                break;
            case 12:
                ymd ymdVar = new ymd(23, gk2Var.getResourceProvider(), this.c, false, true);
                ymdVar.x = (byte) 50;
                view = ymdVar;
                break;
            case 13:
                zk2 zk2Var = new zk2(4, 21, gk2Var.getResourceProvider(), this.c, false);
                zk2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                zk2Var.getCheckBoxRound().b(fqd.P6, fqd.a7, fqd.e7);
                zk2Var.setEnabled(true);
                view = zk2Var;
                break;
            case 15:
                f5b f5bVar2 = new f5b(context, null);
                Drawable[] drawableArr = {gk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), gk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), gk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), gk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), gk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = gk2Var.v1;
                f5bVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                f5bVar2.setCallback(new bk2(this, r5));
                view2 = f5bVar2;
                view = view2;
                break;
            case 16:
                view = new cnd(context, gk2Var.getResourceProvider());
                break;
            case 17:
                view = new h5b(context, gk2Var.getResourceProvider());
                break;
        }
        return new zm9(view);
    }
}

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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dh2 extends t99 {
    public final Context c;
    public final /* synthetic */ hh2 d;

    public dh2(hh2 hh2Var, Context context) {
        this.d = hh2Var;
        this.c = context;
    }

    @Override // aa9
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ((ll6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.L0) goto L33;
     */
    @Override // t99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 16) {
            hh2 hh2Var = this.d;
            if (i == 7 || i == 14) {
                return de2.w(2, hh2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((ll6) xa9Var.a).getCurrentObject();
                if (hh2Var.O != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = xa9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == hh2Var.x0) {
                            return de2.y(13, hh2Var.n);
                        }
                        if (b == hh2Var.J0) {
                            return de2.y(2, hh2Var.n);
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
        hh2 hh2Var = this.d;
        int i2 = hh2Var.E0;
        if (i >= i2 && i < hh2Var.F0) {
            return (TLObject) hh2Var.F.get(i - i2);
        }
        int i3 = hh2Var.U0;
        if (i >= i3 && i < hh2Var.V0) {
            return (TLObject) hh2Var.H.get(i - i3);
        }
        int i4 = hh2Var.X0;
        if (i < i4 || i >= hh2Var.Y0) {
            return null;
        }
        return (TLObject) hh2Var.G.get(i - i4);
    }

    @Override // aa9
    public final int b() {
        return this.d.d1;
    }

    @Override // aa9
    public final int d(int i) {
        hh2 hh2Var = this.d;
        if (i == hh2Var.z0 || i == hh2Var.A0 || i == hh2Var.v0 || i == hh2Var.t0) {
            return 2;
        }
        if (i >= hh2Var.E0 && i < hh2Var.F0) {
            return 0;
        }
        if (i >= hh2Var.X0 && i < hh2Var.Y0) {
            return 0;
        }
        if (i >= hh2Var.U0 && i < hh2Var.V0) {
            return 0;
        }
        if (i == hh2Var.C0 || i == hh2Var.G0 || i == hh2Var.H0) {
            return 3;
        }
        if (i == hh2Var.D0 || i == hh2Var.S || i == hh2Var.N0 || i == hh2Var.s0 || i == hh2Var.p0) {
            return 5;
        }
        if (i == hh2Var.b1 || i == hh2Var.P0 || i == hh2Var.R0 || i == hh2Var.u0 || i == hh2Var.y0 || i == hh2Var.K0 || i == hh2Var.M0 || i == hh2Var.j1 || i == hh2Var.o0 || i == hh2Var.r0) {
            return 1;
        }
        if (i == hh2Var.c1) {
            return 4;
        }
        if (i == hh2Var.B0) {
            return 6;
        }
        if (i == hh2Var.g0 || i == hh2Var.h0 || i == hh2Var.m0 || i == hh2Var.i0 || i == hh2Var.j0 || i == hh2Var.T || i == hh2Var.e0 || i == hh2Var.f0 || i == hh2Var.l0 || i == hh2Var.Q0) {
            return 7;
        }
        if (i == hh2Var.Z0 || i == hh2Var.T0 || i == hh2Var.W0 || i == hh2Var.g1) {
            return 8;
        }
        if (i == hh2Var.O0) {
            return 9;
        }
        if (i == hh2Var.a1) {
            return 10;
        }
        if (i == hh2Var.f1) {
            return 11;
        }
        if (i == hh2Var.x0 || i == hh2Var.J0 || i == hh2Var.L0) {
            return 12;
        }
        if (hh2Var.q0(i)) {
            return 13;
        }
        if (i == hh2Var.U) {
            return 14;
        }
        if (i == hh2Var.S0) {
            return 15;
        }
        if (i == hh2Var.h1 || i == hh2Var.i1 || i == hh2Var.n0) {
            return 16;
        }
        return i == hh2Var.q0 ? 17 : 0;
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
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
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
        TLObject N0;
        boolean z5;
        CharSequence charSequence;
        TLRPC.User Y1;
        CharSequence M0;
        boolean z6;
        CharSequence charSequence2;
        CharSequence charSequence3;
        TLRPC.User Y12;
        int i5;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        hh2 hh2Var = this.d;
        int i6 = xa9Var.f;
        View view = xa9Var.a;
        CharSequence charSequence4 = "";
        int i7 = R.drawable.permission_locked;
        r13 = true;
        r13 = true;
        boolean z7 = true;
        switch (i6) {
            case 0:
                ll6 ll6Var = (ll6) view;
                ll6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < hh2Var.E0 || i >= (i2 = hh2Var.F0)) {
                    if (i >= hh2Var.U0 && i < (i2 = hh2Var.V0)) {
                        if (de2.T(hh2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = hh2Var.Y0;
                    }
                    objArr = false;
                } else {
                    if (de2.T(hh2Var.n)) {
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
                    long B1 = s67.B1(channelParticipant.peer);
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
                    N0 = hh2Var.getMessagesController().Y1(Long.valueOf(j3));
                    i4 = i2;
                    objArr2 = objArr;
                } else {
                    z4 = z;
                    i4 = i2;
                    objArr2 = objArr;
                    N0 = hh2Var.getMessagesController().N0(Long.valueOf(-j3));
                }
                if (N0 != null) {
                    int i10 = hh2Var.O;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    ll6Var.c(N0, null, (!objArr2 == true || i3 == 0) ? null : nd6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z4 || (Y1 = hh2Var.getMessagesController().Y1(Long.valueOf(j4))) == null) {
                                        z5 = false;
                                        charSequence = null;
                                    } else if (Y1.id == j3) {
                                        M0 = nd6.M0(2131752461, null);
                                    } else {
                                        z5 = false;
                                        charSequence = nd6.a0(null, null, 2131751241, nec.r(Y1));
                                    }
                                    ll6Var.c(N0, null, charSequence, i == i4 + (-1) ? true : z5);
                                    break;
                                } else {
                                    M0 = nd6.M0(2131752365, null);
                                }
                                charSequence = M0;
                                z5 = false;
                                ll6Var.c(N0, null, charSequence, i == i4 + (-1) ? true : z5);
                            }
                        } else {
                            if (!z3 || (Y12 = hh2Var.getMessagesController().Y1(Long.valueOf(j2))) == null) {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = null;
                            } else {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = nd6.a0(null, null, 2131743355, nec.r(Y12));
                            }
                            ll6Var.c(N0, charSequence2, charSequence3, i != i4 + (-1) ? z6 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights != null) {
                            StringBuilder sb = new StringBuilder();
                            boolean z11 = tL_chatBannedRights.view_messages;
                            if (z11 && hh2Var.E.view_messages != z11) {
                                sb.append(nd6.M0(2131743328, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && hh2Var.E.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(nd6.M0(2131743318, "UserRestrictionsNoSendText"));
                            }
                            boolean z12 = tL_chatBannedRights.send_media;
                            if (!z12 || hh2Var.E.send_media == z12) {
                                boolean z13 = tL_chatBannedRights.send_photos;
                                if (z13 && hh2Var.E.send_photos != z13) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(nd6.M0(2131743323, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_videos;
                                if (z14 && hh2Var.E.send_videos != z14) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(nd6.M0(2131743317, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z15 = tL_chatBannedRights.send_audios;
                                if (z15 && hh2Var.E.send_audios != z15) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(nd6.M0(2131743324, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z16 = tL_chatBannedRights.send_docs;
                                if (z16 && hh2Var.E.send_docs != z16) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(nd6.M0(2131743326, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z17 = tL_chatBannedRights.send_voices;
                                if (z17 && hh2Var.E.send_voices != z17) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(nd6.M0(2131743316, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z18 = tL_chatBannedRights.send_roundvideos;
                                if (z18 && hh2Var.E.send_roundvideos != z18) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(nd6.M0(2131743320, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(nd6.M0(2131743325, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z19 = tL_chatBannedRights.send_stickers;
                            if (z19 && hh2Var.E.send_stickers != z19) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(nd6.M0(2131743319, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z20 = tL_chatBannedRights.send_polls;
                            if (z20 && hh2Var.E.send_polls != z20) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(nd6.M0(2131743322, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z21 = tL_chatBannedRights.embed_links;
                            if (z21 && !tL_chatBannedRights.send_plain && hh2Var.E.embed_links != z21) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(nd6.M0(2131743331, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z22 = tL_chatBannedRights.invite_users;
                            if (z22 && hh2Var.E.invite_users != z22) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(nd6.M0(2131743330, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z23 = tL_chatBannedRights.pin_messages;
                            if (z23 && hh2Var.E.pin_messages != z23) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(nd6.M0(2131743329, null));
                            }
                            boolean z24 = tL_chatBannedRights.edit_rank;
                            if (z24 && hh2Var.E.edit_rank != z24) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(nd6.M0(2131743332, null));
                            }
                            boolean z25 = tL_chatBannedRights.send_reactions;
                            if (z25 && hh2Var.E.send_reactions != z25) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(nd6.M0(2131743321, null));
                            }
                            boolean z26 = tL_chatBannedRights.change_info;
                            if (z26 && hh2Var.E.change_info != z26) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(nd6.M0(2131743333, null));
                            }
                            if (sb.length() != 0) {
                                sb.replace(0, 1, sb.substring(0, 1).toUpperCase());
                                sb.append('.');
                            }
                            charSequence4 = sb.toString();
                        }
                        ll6Var.c(N0, null, charSequence4, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                job jobVar = (job) view;
                if (i != hh2Var.y0) {
                    if (i != hh2Var.b1) {
                        if (i != hh2Var.P0) {
                            if (i != hh2Var.o0) {
                                if (i != hh2Var.r0) {
                                    if (i != hh2Var.K0) {
                                        if (i != hh2Var.M0) {
                                            if (i != hh2Var.u0) {
                                                if (i != hh2Var.R0) {
                                                    if (i == hh2Var.j1) {
                                                        jobVar.setText(nd6.M0(hh2Var.v1 ? 2131752226 : 2131752230, null));
                                                        break;
                                                    }
                                                } else if (!hh2Var.r1) {
                                                    jobVar.setText(nd6.M0(2131749130, null));
                                                    break;
                                                } else {
                                                    jobVar.setText(nd6.M0(2131749129, null));
                                                    break;
                                                }
                                            } else {
                                                jobVar.setText(nd6.M0(2131752831, null));
                                                break;
                                            }
                                        } else {
                                            jobVar.setText(nd6.M0(2131752318, null));
                                            break;
                                        }
                                    } else {
                                        jobVar.setText(nd6.M0(2131752344, null));
                                        break;
                                    }
                                } else {
                                    jobVar.setText(nd6.a0(null, null, 2131749145, cc.J0(hh2Var.getMessagesController().m4.Q1.f()), String.valueOf(((int) (hh2Var.getMessagesController().m4.A3.i * ((hh2Var.A1 * (hh2Var.getMessagesController().m4.Q1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                jobVar.setText(nd6.M0(2131749147, null));
                                break;
                            }
                        } else {
                            int n0 = hh2.n0(hh2Var.p1);
                            if (hh2Var.r != null && n0 != 0) {
                                jobVar.setText(nd6.a0(null, null, 2131745003, n0 < 60 ? nd6.G(n0, "Seconds", new Object[0]) : n0 < 3600 ? nd6.G(n0 / 60, "Minutes", new Object[0]) : nd6.G((n0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                jobVar.setText(nd6.M0(2131745004, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = hh2Var.O;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!hh2Var.s || hh2Var.e1 != 0) {
                                        jobVar.setText("");
                                        break;
                                    } else {
                                        jobVar.setText(nd6.M0(2131752316, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (hh2Var.z0 == -1) {
                                jobVar.setText("");
                                break;
                            } else if (!hh2Var.s) {
                                jobVar.setText(nd6.M0(2131748367, "MegaAdminsInfo"));
                                break;
                            } else {
                                jobVar.setText(nd6.M0(2131752458, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!hh2Var.s) {
                            if (!hh2Var.w) {
                                jobVar.setText(nd6.M0(2131747935, null));
                                break;
                            } else {
                                jobVar.setText(nd6.M0(2131747936, null));
                                break;
                            }
                        } else {
                            jobVar.setText(nd6.M0(2131747937, null));
                            break;
                        }
                    }
                } else {
                    jobVar.setText(nd6.M0(2131752405, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                il6 il6Var = (il6) view;
                il6Var.a(brb.m6, brb.G6);
                if (i != hh2Var.z0) {
                    if (i != hh2Var.v0) {
                        if (i != hh2Var.A0) {
                            if (i == hh2Var.t0) {
                                il6Var.a(brb.v6, brb.u6);
                                il6Var.b(R.drawable.msg_channel, 5, nd6.M0(2131752832, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            il6Var.a(brb.v6, brb.u6);
                            if ((!hh2Var.Q || hh2Var.R) && hh2Var.Z0 == -1 && !hh2Var.F.isEmpty()) {
                                r12 = true;
                            }
                            il6Var.b(R.drawable.msg_link2, 5, nd6.M0(2131752342, "ChannelInviteViaLink"), r12);
                            break;
                        }
                    } else {
                        il6Var.b(R.drawable.msg_log, 5, nd6.M0(2131751012, null), hh2Var.x0 > hh2Var.v0);
                        break;
                    }
                } else {
                    int i12 = hh2Var.O;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    il6Var.a(brb.v6, brb.u6);
                                    if (hh2Var.A0 != -1 || ((!hh2Var.Q || hh2Var.R) && hh2Var.Z0 == -1 && !hh2Var.F.isEmpty())) {
                                        r12 = true;
                                    }
                                    if (!hh2Var.s) {
                                        il6Var.b(R.drawable.msg_contact_add, 5, nd6.M0(2131754394, null), r12);
                                        break;
                                    } else {
                                        il6Var.b(R.drawable.msg_contact_add, 5, nd6.M0(2131754376, null), r12);
                                        break;
                                    }
                                }
                            } else {
                                il6Var.a(brb.v6, brb.u6);
                                il6Var.b(R.drawable.msg_admin_add, 5, nd6.M0(2131752477, "ChannelAddAdmin"), !hh2Var.Q || hh2Var.R);
                                break;
                            }
                        } else {
                            il6Var.b(R.drawable.msg_user_remove, 5, nd6.M0(2131752394, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        il6Var.a(brb.v6, brb.u6);
                        il6Var.b(R.drawable.msg_contact_add, 5, nd6.M0(2131752476, "ChannelAddException"), hh2Var.E0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                fh5 fh5Var = (fh5) view;
                if (i != hh2Var.D0) {
                    if (i != hh2Var.S) {
                        if (i != hh2Var.N0) {
                            if (i != hh2Var.s0) {
                                if (i == hh2Var.p0) {
                                    fh5Var.setText(nd6.M0(2131749146, null));
                                    break;
                                }
                            } else {
                                fh5Var.setText(nd6.M0(2131752833, null));
                                break;
                            }
                        } else {
                            fh5Var.setText(nd6.M0(2131745006, null));
                            break;
                        }
                    } else {
                        fh5Var.setText(nd6.M0(hh2Var.w ? 2131751818 : 2131752270, null));
                        break;
                    }
                } else if (hh2Var.O != 0) {
                    fh5Var.setText(nd6.M0(2131752242, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = hh2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : hh2Var.F.size();
                    if (size == 0) {
                        fh5Var.setText(nd6.M0(2131752393, null));
                        break;
                    } else {
                        fh5Var.setText(nd6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                rpb rpbVar = (rpb) view;
                String M02 = nd6.M0(2131752395, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = hh2Var.r;
                rpbVar.c(M02, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                wnb wnbVar = (wnb) view;
                wnbVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = wnbVar.getCheckBox();
                int i13 = brb.r7;
                int i14 = brb.V6;
                int i15 = brb.d6;
                checkBox.d(i13, i14, i15, i15);
                boolean z27 = wnbVar.getTag() != null && ((Integer) wnbVar.getTag()).intValue() == i;
                wnbVar.setTag(Integer.valueOf(i));
                if (i == hh2Var.g0) {
                    wnbVar.d(nd6.M0(hh2Var.w ? 2131751900 : 2131743339, null), (hh2Var.E.change_info || de2.t0(hh2Var.n)) ? false : true, hh2Var.l0 != -1, z27);
                } else if (i == hh2Var.m0) {
                    wnbVar.d(nd6.M0(2131751899, null), !hh2Var.E.manage_linked_peers, false, z27);
                } else if (i == hh2Var.h0) {
                    wnbVar.d(nd6.M0(2131743334, "UserRestrictionsInviteUsers"), !hh2Var.E.invite_users, true, z27);
                } else if (i == hh2Var.i0) {
                    wnbVar.d(nd6.M0(2131743315, null), (hh2Var.E.pin_messages || de2.t0(hh2Var.n)) ? false : true, true, z27);
                } else if (i == hh2Var.j0) {
                    wnbVar.d(nd6.M0(2131743336, null), !hh2Var.E.edit_rank, true, z27);
                } else if (i == hh2Var.T) {
                    wnbVar.d(nd6.M0(2131743308, "UserRestrictionsSendText"), !hh2Var.E.send_plain, true, z27);
                } else if (i == hh2Var.Q0) {
                    wnbVar.d(nd6.M0(2131749131, null), hh2Var.r1, false, z27);
                    wnbVar.getCheckBox().setDrawIconType(0);
                    wnbVar.getCheckBox().d(brb.M6, brb.N6, i15, i15);
                } else if (i == hh2Var.U) {
                    int o0 = hh2.o0(hh2Var.E);
                    wnbVar.d(nd6.M0(2131743313, "UserRestrictionsSendMedia"), o0 > 0, true, z27);
                    Locale locale = Locale.US;
                    wnbVar.a(new zt4(this, wnbVar, false, (byte) 5), bq1.n(o0, "/10"), !hh2Var.l1);
                } else if (i == hh2Var.e0) {
                    wnbVar.d(nd6.M0(2131743309, "UserRestrictionsSendStickers"), !hh2Var.E.send_stickers, true, z27);
                } else if (i == hh2Var.f0) {
                    wnbVar.d(nd6.M0(2131743335, "UserRestrictionsEmbedLinks"), !hh2Var.E.embed_links, true, z27);
                } else if (i == hh2Var.d0) {
                    wnbVar.d(nd6.M0(2131743311, "UserRestrictionsSendPollsShort"), !hh2Var.E.send_polls, true, false);
                } else if (i == hh2Var.l0) {
                    wnbVar.d(nd6.M0(2131751633, "CreateTopicsPermission"), !hh2Var.E.manage_topics, false, z27);
                }
                if (i == hh2Var.i0 || i == hh2Var.g0) {
                    i5 = ((e) hh2Var).currentAccount;
                    if (de2.Z(i5, hh2Var.N)) {
                        wnbVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!de2.w(2, hh2Var.n)) {
                    wnbVar.setIcon(0);
                    break;
                } else if ((i == hh2Var.h0 && !de2.y(3, hh2Var.n)) || ((i == hh2Var.i0 && !de2.y(0, hh2Var.n)) || ((i == hh2Var.g0 && !de2.y(1, hh2Var.n)) || ((i == hh2Var.l0 && !de2.y(15, hh2Var.n)) || (de2.t0(hh2Var.n) && (i == hh2Var.i0 || i == hh2Var.g0)))))) {
                    wnbVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    wnbVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                h75 h75Var = (h75) view;
                if (i != hh2Var.Z0) {
                    if (i != hh2Var.W0) {
                        if (i != hh2Var.T0) {
                            if (i == hh2Var.g1) {
                                h75Var.setText("");
                                break;
                            }
                        } else if (de2.T(hh2Var.n) && !hh2Var.n.megagroup) {
                            h75Var.setText(nd6.M0(2131752366, "ChannelContacts"));
                            break;
                        } else {
                            h75Var.setText(nd6.M0(2131749178, "GroupContacts"));
                            break;
                        }
                    } else {
                        h75Var.setText(nd6.M0(2131752390, "ChannelBots"));
                        break;
                    }
                } else if (de2.T(hh2Var.n) && !hh2Var.n.megagroup) {
                    h75Var.setText(nd6.M0(2131752272, "ChannelOtherSubscribers"));
                    break;
                } else {
                    h75Var.setText(nd6.M0(2131752274, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                xl4 xl4Var = (xl4) view;
                if (hh2Var.O != 0) {
                    xl4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = hh2Var.r;
                    xl4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                tnb tnbVar = (tnb) view;
                if (i != hh2Var.x0) {
                    if (i != hh2Var.J0) {
                        if (i == hh2Var.L0) {
                            tnbVar.getCheckBox().setIcon(0);
                            String M03 = nd6.M0(2131752319, null);
                            TLRPC.Chat chat = hh2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z7 = false;
                            }
                            tnbVar.l(M03, z7, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = tnbVar.getCheckBox();
                        if (de2.y(2, hh2Var.n) && ((chatFull = hh2Var.r) == null || chatFull.participants_hidden || hh2Var.m0() >= hh2Var.getMessagesController().m4.z1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M04 = nd6.M0(2131752345, null);
                        TLRPC.ChatFull chatFull6 = hh2Var.r;
                        tnbVar.l(M04, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = tnbVar.getCheckBox();
                    if (de2.y(13, hh2Var.n) && ((chatFull2 = hh2Var.r) == null || chatFull2.antispam || hh2Var.m0() >= hh2Var.getMessagesController().m4.y1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M05 = nd6.M0(2131752410, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = hh2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r12 = true;
                    }
                    tnbVar.n(R.drawable.msg_policy, M05, r12);
                    break;
                }
                break;
            case 13:
                ai2 ai2Var = (ai2) view;
                boolean z28 = ai2Var.getTag() != null && ((Integer) ai2Var.getTag()).intValue() == i;
                ai2Var.setTag(Integer.valueOf(i));
                if (i != hh2Var.V) {
                    if (i != hh2Var.W) {
                        if (i != hh2Var.X) {
                            if (i != hh2Var.Y) {
                                if (i != hh2Var.Z) {
                                    if (i != hh2Var.a0) {
                                        if (i != hh2Var.b0) {
                                            if (i != hh2Var.c0) {
                                                if (i != hh2Var.k0) {
                                                    if (i != hh2Var.d0) {
                                                        ai2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        ai2Var.e(nd6.M0(2131745298, "SendMediaPolls"), "", !hh2Var.E.send_polls, true, z28);
                                                        break;
                                                    }
                                                } else {
                                                    ai2Var.e(nd6.M0(2131743310, null), "", !hh2Var.E.send_reactions, false, z28);
                                                    break;
                                                }
                                            } else {
                                                String M06 = nd6.M0(2131745306, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = hh2Var.E;
                                                ai2Var.e(M06, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z28);
                                                break;
                                            }
                                        } else {
                                            ai2Var.e(nd6.M0(2131745302, "SendMediaPermissionRound"), "", !hh2Var.E.send_roundvideos, true, z28);
                                            break;
                                        }
                                    } else {
                                        ai2Var.e(nd6.M0(2131745299, "SendMediaPermissionVoice"), "", !hh2Var.E.send_voices, true, z28);
                                        break;
                                    }
                                } else {
                                    ai2Var.e(nd6.M0(2131745305, "SendMediaPermissionFiles"), "", !hh2Var.E.send_docs, true, z28);
                                    break;
                                }
                            } else {
                                ai2Var.e(nd6.M0(2131745304, "SendMediaPermissionMusic"), "", !hh2Var.E.send_audios, true, z28);
                                break;
                            }
                        } else {
                            ai2Var.e(nd6.M0(2131745301, "SendMediaPermissionStickersGifs"), "", !hh2Var.E.send_stickers, true, z28);
                            break;
                        }
                    } else {
                        ai2Var.e(nd6.M0(2131745300, "SendMediaPermissionVideos"), "", !hh2Var.E.send_videos, true, z28);
                        break;
                    }
                } else {
                    ai2Var.e(nd6.M0(2131745303, "SendMediaPermissionPhotos"), "", !hh2Var.E.send_photos, true, z28);
                    break;
                }
                break;
            case 16:
                xnb xnbVar = (xnb) view;
                if (i != hh2Var.h1) {
                    if (i != hh2Var.i1) {
                        if (i == hh2Var.n0) {
                            xnbVar.f(nd6.M0(2131749148, null), hh2Var.y1, false);
                            break;
                        }
                    } else {
                        xnbVar.f(nd6.M0(2131752227, null), hh2Var.w1, false);
                        break;
                    }
                } else {
                    String M07 = nd6.M0(2131752229, null);
                    boolean z29 = hh2Var.v1;
                    xnbVar.f(M07, z29, z29);
                    break;
                }
                break;
            case 17:
                xpa xpaVar = (xpa) view;
                if (i == hh2Var.q0) {
                    int[] a = xpa.a(new int[]{1, 10, 50, 100, op7.d3, op7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) hh2Var.getMessagesController().m4.P1.f());
                    int k = (int) Utilities.k(hh2Var.A1, hh2Var.getMessagesController().m4.P1.f(), 1L);
                    d32 d32Var = new d32((byte) 10);
                    wpa wpaVar = new wpa();
                    wpaVar.c = a;
                    wpaVar.d = (byte) 20;
                    wpaVar.e = d32Var;
                    xpaVar.d(k, wpaVar, new zf2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        wqb wqbVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        hh2 hh2Var = this.d;
        switch (i) {
            case 0:
                int i2 = hh2Var.O;
                ll6 ll6Var = new ll6(this.c, (i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, hh2Var.e1 == 0, null);
                ll6Var.setDelegate(new ch2(this, false ? 1 : 0));
                view2 = ll6Var;
                view = view2;
                break;
            case 1:
                view = new job(context);
                break;
            case 2:
                view = new il6(context);
                break;
            case 3:
                view = new kfa(context, (mk9) null);
                break;
            case 4:
                job jobVar = new job(context);
                if (!hh2Var.s) {
                    if (!hh2Var.w) {
                        jobVar.setText(nd6.M0(2131747935, null));
                        view = jobVar;
                        break;
                    } else {
                        jobVar.setText(nd6.M0(2131747936, null));
                        view = jobVar;
                        break;
                    }
                } else {
                    jobVar.setText(nd6.M0(2131747937, null));
                    view = jobVar;
                    break;
                }
            case 5:
                fh5 fh5Var = new fh5(this.c, brb.L6, 21, 11, false, null);
                fh5Var.setHeight(43);
                view2 = fh5Var;
                view = view2;
                break;
            case 6:
                view = new rpb(context);
                break;
            case 7:
            case 14:
                view = new wnb(context);
                break;
            case 8:
                wqbVar = ((e) hh2Var).resourceProvider;
                View h75Var = new h75(26, wqbVar, context);
                h75Var.setBackground(null);
                view = h75Var;
                break;
            case 9:
            default:
                upa upaVar = new upa(context, null);
                upaVar.b(hh2Var.p1, null, nd6.M0(2131745001, "SlowmodeOff"), nd6.a0(null, null, 2131745000, 5), nd6.a0(null, null, 2131745000, 10), nd6.a0(null, null, 2131745000, 30), nd6.a0(null, null, 2131745002, 1), nd6.a0(null, null, 2131745002, 5), nd6.a0(null, null, 2131745002, 15), nd6.a0(null, null, 2131745005, 1));
                upaVar.setCallback(new ch2(this, b));
                view = upaVar;
                break;
            case 10:
                view = new tc6(context, hm.L(40.0f), hm.L(120.0f));
                break;
            case 11:
                xl4 xl4Var = new xl4(context, null);
                xl4Var.setIsSingleCell(true);
                xl4Var.setViewType(6);
                xl4Var.x = false;
                xl4Var.setUseHeaderOffset(false);
                xl4Var.setPaddingLeft(hm.L(5.0f));
                ja9 ja9Var = new ja9(-1, -1);
                int L = hm.L(12.0f);
                ((ViewGroup.MarginLayoutParams) ja9Var).rightMargin = L;
                ((ViewGroup.MarginLayoutParams) ja9Var).leftMargin = L;
                ((ViewGroup.MarginLayoutParams) ja9Var).topMargin = hm.L(30.0f);
                xl4Var.setLayoutParams(ja9Var);
                view = xl4Var;
                break;
            case 12:
                tnb tnbVar = new tnb(23, hh2Var.getResourceProvider(), this.c, false, true);
                tnbVar.w = (byte) 50;
                view = tnbVar;
                break;
            case 13:
                ai2 ai2Var = new ai2(this.c, 4, 21, false, hh2Var.getResourceProvider());
                ai2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ai2Var.getCheckBoxRound().b(brb.V6, brb.g7, brb.k7);
                ai2Var.setEnabled(true);
                view = ai2Var;
                break;
            case 15:
                upa upaVar2 = new upa(context, null);
                Drawable[] drawableArr = {hh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), hh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), hh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), hh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), hh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = hh2Var.s1;
                upaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                upaVar2.setCallback(new ch2(this, r5));
                view2 = upaVar2;
                view = view2;
                break;
            case 16:
                view = new xnb(context, hh2Var.getResourceProvider());
                break;
            case 17:
                view = new xpa(context, hh2Var.getResourceProvider());
                break;
        }
        return new e99(view);
    }
}

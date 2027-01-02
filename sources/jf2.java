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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jf2 extends z79 {
    public final Context c;
    public final /* synthetic */ nf2 d;

    public jf2(nf2 nf2Var, Context context) {
        this.d = nf2Var;
        this.c = context;
    }

    @Override // d89
    public final void A(z89 z89Var) {
        View view = z89Var.a;
        if (view instanceof il6) {
            ((il6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.O0) goto L33;
     */
    @Override // z79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        if (i != 16) {
            nf2 nf2Var = this.d;
            if (i == 7 || i == 14) {
                return lc2.w(2, nf2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((il6) z89Var.a).getCurrentObject();
                if (nf2Var.R != 1 && (currentObject instanceof w8d) && ((w8d) currentObject).self) {
                    return false;
                }
            } else {
                int b = z89Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == nf2Var.A0) {
                            return lc2.y(13, nf2Var.n);
                        }
                        if (b == nf2Var.M0) {
                            return lc2.y(2, nf2Var.n);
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
        nf2 nf2Var = this.d;
        int i2 = nf2Var.H0;
        if (i >= i2 && i < nf2Var.I0) {
            return (TLObject) nf2Var.I.get(i - i2);
        }
        int i3 = nf2Var.X0;
        if (i >= i3 && i < nf2Var.Y0) {
            return (TLObject) nf2Var.K.get(i - i3);
        }
        int i4 = nf2Var.a1;
        if (i < i4 || i >= nf2Var.b1) {
            return null;
        }
        return (TLObject) nf2Var.J.get(i - i4);
    }

    @Override // d89
    public final int b() {
        return this.d.g1;
    }

    @Override // d89
    public final int d(int i) {
        nf2 nf2Var = this.d;
        if (i == nf2Var.C0 || i == nf2Var.D0 || i == nf2Var.y0 || i == nf2Var.w0) {
            return 2;
        }
        if (i >= nf2Var.H0 && i < nf2Var.I0) {
            return 0;
        }
        if (i >= nf2Var.a1 && i < nf2Var.b1) {
            return 0;
        }
        if (i >= nf2Var.X0 && i < nf2Var.Y0) {
            return 0;
        }
        if (i == nf2Var.F0 || i == nf2Var.J0 || i == nf2Var.K0) {
            return 3;
        }
        if (i == nf2Var.G0 || i == nf2Var.V || i == nf2Var.Q0 || i == nf2Var.v0 || i == nf2Var.s0) {
            return 5;
        }
        if (i == nf2Var.e1 || i == nf2Var.S0 || i == nf2Var.U0 || i == nf2Var.x0 || i == nf2Var.B0 || i == nf2Var.N0 || i == nf2Var.P0 || i == nf2Var.m1 || i == nf2Var.r0 || i == nf2Var.u0) {
            return 1;
        }
        if (i == nf2Var.f1) {
            return 4;
        }
        if (i == nf2Var.E0) {
            return 6;
        }
        if (i == nf2Var.j0 || i == nf2Var.k0 || i == nf2Var.p0 || i == nf2Var.l0 || i == nf2Var.m0 || i == nf2Var.W || i == nf2Var.h0 || i == nf2Var.i0 || i == nf2Var.o0 || i == nf2Var.T0) {
            return 7;
        }
        if (i == nf2Var.c1 || i == nf2Var.W0 || i == nf2Var.Z0 || i == nf2Var.j1) {
            return 8;
        }
        if (i == nf2Var.R0) {
            return 9;
        }
        if (i == nf2Var.d1) {
            return 10;
        }
        if (i == nf2Var.i1) {
            return 11;
        }
        if (i == nf2Var.A0 || i == nf2Var.M0 || i == nf2Var.O0) {
            return 12;
        }
        if (nf2Var.y0(i)) {
            return 13;
        }
        if (i == nf2Var.X) {
            return 14;
        }
        if (i == nf2Var.V0) {
            return 15;
        }
        if (i == nf2Var.k1 || i == nf2Var.l1 || i == nf2Var.q0) {
            return 16;
        }
        return i == nf2Var.t0 ? 17 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:472:0x0865, code lost:
    
        if (r3.n.megagroup == false) goto L474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x087e, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:699:0x087c, code lost:
    
        if (r3.n.megagroup == false) goto L474;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0bd0  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x0bd2  */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        int i2;
        Object[] objArr;
        long j;
        int i3;
        boolean z;
        long j2;
        boolean z2;
        long j3;
        boolean z3;
        mlb mlbVar;
        long j4;
        long j5;
        boolean z4;
        int i4;
        Object[] objArr2;
        TLObject O0;
        boolean z5;
        CharSequence charSequence;
        w8d b2;
        CharSequence M0;
        CharSequence charSequence2;
        boolean z6;
        CharSequence charSequence3;
        w8d b22;
        int i5;
        mlb mlbVar2;
        nlb nlbVar;
        nlb nlbVar2;
        nf2 nf2Var = this.d;
        int i6 = z89Var.f;
        View view = z89Var.a;
        byte b = 5;
        CharSequence charSequence4 = "";
        int i7 = R.drawable.permission_locked;
        r14 = true;
        r14 = true;
        boolean z7 = true;
        switch (i6) {
            case 0:
                il6 il6Var = (il6) view;
                il6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < nf2Var.H0 || i >= (i2 = nf2Var.I0)) {
                    if (i >= nf2Var.X0 && i < (i2 = nf2Var.Y0)) {
                        if (lc2.T(nf2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = nf2Var.b1;
                    }
                    objArr = false;
                } else {
                    if (lc2.T(nf2Var.n)) {
                        break;
                    }
                    objArr = false;
                }
                if (E instanceof w8d) {
                    j = 0;
                    long j6 = ((w8d) E).id;
                    j2 = 0;
                    z = false;
                    z3 = false;
                    z2 = false;
                    i3 = 0;
                    mlbVar = null;
                    j4 = 0;
                    j3 = j6;
                } else {
                    j = 0;
                    if (E instanceof TLRPC.ChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
                        long G1 = n57.G1(channelParticipant.peer);
                        z3 = channelParticipant instanceof TLRPC.TL_channelParticipantBanned;
                        if (z3) {
                            j5 = G1;
                            j4 = ((TLRPC.TL_channelParticipantBanned) channelParticipant).kicked_by;
                        } else {
                            j5 = G1;
                            j4 = 0;
                        }
                        long j7 = channelParticipant.promoted_by;
                        mlbVar = channelParticipant.banned_rights;
                        i3 = channelParticipant.date;
                        boolean z8 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        z = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                        z2 = z8;
                        j3 = j5;
                        j2 = j7;
                    } else if (E instanceof qnb) {
                        qnb qnbVar = (qnb) E;
                        long j8 = qnbVar.user_id;
                        i3 = qnbVar.date;
                        boolean z9 = qnbVar instanceof unb;
                        z = qnbVar instanceof snb;
                        j2 = 0;
                        z2 = z9;
                        j3 = j8;
                        z3 = false;
                        mlbVar = null;
                        j4 = 0;
                    }
                }
                if (j3 > j) {
                    z4 = z;
                    O0 = nf2Var.getMessagesController().b2(Long.valueOf(j3));
                    i4 = i2;
                    objArr2 = objArr;
                } else {
                    z4 = z;
                    i4 = i2;
                    objArr2 = objArr;
                    O0 = nf2Var.getMessagesController().O0(Long.valueOf(-j3));
                }
                if (O0 != null) {
                    int i8 = nf2Var.R;
                    if (i8 != 3) {
                        int i9 = i3;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 == 2) {
                                    il6Var.c(O0, null, (!objArr2 == true || i9 == 0) ? null : md6.B(i9), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z4 || (b2 = nf2Var.getMessagesController().b2(Long.valueOf(j2))) == null) {
                                        z5 = false;
                                        charSequence = null;
                                    } else if (b2.id == j3) {
                                        M0 = md6.M0(2131752455, null);
                                    } else {
                                        z5 = false;
                                        charSequence = md6.a0(null, null, 2131751231, hif.r(b2));
                                    }
                                    il6Var.c(O0, null, charSequence, i == i4 + (-1) ? true : z5);
                                    break;
                                } else {
                                    M0 = md6.M0(2131752356, null);
                                }
                                charSequence = M0;
                                z5 = false;
                                il6Var.c(O0, null, charSequence, i == i4 + (-1) ? true : z5);
                            }
                        } else {
                            if (!z3 || (b22 = nf2Var.getMessagesController().b2(Long.valueOf(j4))) == null) {
                                charSequence2 = null;
                                z6 = true;
                                charSequence3 = null;
                            } else {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = md6.a0(null, null, 2131743083, hif.r(b22));
                            }
                            il6Var.c(O0, charSequence2, charSequence3, i != i4 + (-1) ? z6 : false);
                            break;
                        }
                    } else {
                        if (mlbVar != null) {
                            StringBuilder sb = new StringBuilder();
                            boolean z10 = mlbVar.view_messages;
                            if (z10 && nf2Var.H.view_messages != z10) {
                                sb.append(md6.M0(2131743056, "UserRestrictionsNoRead"));
                            }
                            if (mlbVar.send_messages && nf2Var.H.send_plain != mlbVar.send_plain) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(md6.M0(2131743046, "UserRestrictionsNoSendText"));
                            }
                            boolean z11 = mlbVar.send_media;
                            if (!z11 || nf2Var.H.send_media == z11) {
                                boolean z12 = mlbVar.send_photos;
                                if (z12 && nf2Var.H.send_photos != z12) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(md6.M0(2131743051, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z13 = mlbVar.send_videos;
                                if (z13 && nf2Var.H.send_videos != z13) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(md6.M0(2131743045, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z14 = mlbVar.send_audios;
                                if (z14 && nf2Var.H.send_audios != z14) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(md6.M0(2131743052, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z15 = mlbVar.send_docs;
                                if (z15 && nf2Var.H.send_docs != z15) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(md6.M0(2131743054, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z16 = mlbVar.send_voices;
                                if (z16 && nf2Var.H.send_voices != z16) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(md6.M0(2131743044, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z17 = mlbVar.send_roundvideos;
                                if (z17 && nf2Var.H.send_roundvideos != z17) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(md6.M0(2131743048, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(md6.M0(2131743053, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z18 = mlbVar.send_stickers;
                            if (z18 && nf2Var.H.send_stickers != z18) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(md6.M0(2131743047, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z19 = mlbVar.send_polls;
                            if (z19 && nf2Var.H.send_polls != z19) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(md6.M0(2131743050, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z20 = mlbVar.embed_links;
                            if (z20 && !mlbVar.send_plain && nf2Var.H.embed_links != z20) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(md6.M0(2131743059, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z21 = mlbVar.invite_users;
                            if (z21 && nf2Var.H.invite_users != z21) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(md6.M0(2131743058, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z22 = mlbVar.pin_messages;
                            if (z22 && nf2Var.H.pin_messages != z22) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(md6.M0(2131743057, null));
                            }
                            boolean z23 = mlbVar.edit_rank;
                            if (z23 && nf2Var.H.edit_rank != z23) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(md6.M0(2131743060, null));
                            }
                            boolean z24 = mlbVar.send_reactions;
                            if (z24 && nf2Var.H.send_reactions != z24) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(md6.M0(2131743049, null));
                            }
                            boolean z25 = mlbVar.change_info;
                            if (z25 && nf2Var.H.change_info != z25) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(md6.M0(2131743061, null));
                            }
                            if (sb.length() != 0) {
                                sb.replace(0, 1, sb.substring(0, 1).toUpperCase());
                                sb.append('.');
                            }
                            charSequence4 = sb.toString();
                        }
                        il6Var.c(O0, null, charSequence4, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                mse mseVar = (mse) view;
                if (i != nf2Var.B0) {
                    if (i != nf2Var.e1) {
                        if (i != nf2Var.S0) {
                            if (i != nf2Var.r0) {
                                if (i != nf2Var.u0) {
                                    if (i != nf2Var.N0) {
                                        if (i != nf2Var.P0) {
                                            if (i != nf2Var.x0) {
                                                if (i != nf2Var.U0) {
                                                    if (i == nf2Var.m1) {
                                                        mseVar.setText(md6.M0(nf2Var.y1 ? 2131752217 : 2131752221, null));
                                                        break;
                                                    }
                                                } else if (!nf2Var.u1) {
                                                    mseVar.setText(md6.M0(2131749050, null));
                                                    break;
                                                } else {
                                                    mseVar.setText(md6.M0(2131749049, null));
                                                    break;
                                                }
                                            } else {
                                                mseVar.setText(md6.M0(2131752825, null));
                                                break;
                                            }
                                        } else {
                                            mseVar.setText(md6.M0(2131752309, null));
                                            break;
                                        }
                                    } else {
                                        mseVar.setText(md6.M0(2131752335, null));
                                        break;
                                    }
                                } else {
                                    mseVar.setText(md6.a0(null, null, 2131749065, fc.R0(nf2Var.getMessagesController().r4.a2.f()), String.valueOf(((int) (nf2Var.getMessagesController().r4.K3.i * ((nf2Var.D1 * (nf2Var.getMessagesController().r4.a2.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                mseVar.setText(md6.M0(2131749067, null));
                                break;
                            }
                        } else {
                            int v0 = nf2.v0(nf2Var.s1);
                            if (nf2Var.r != null && v0 != 0) {
                                mseVar.setText(md6.a0(null, null, 2131744799, v0 < 60 ? md6.G(v0, "Seconds", new Object[0]) : v0 < 3600 ? md6.G(v0 / 60, "Minutes", new Object[0]) : md6.G((v0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                mseVar.setText(md6.M0(2131744800, null));
                                break;
                            }
                        }
                    } else {
                        int i10 = nf2Var.R;
                        if (i10 != 0 && i10 != 3) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    if (!nf2Var.s || nf2Var.h1 != 0) {
                                        mseVar.setText("");
                                        break;
                                    } else {
                                        mseVar.setText(md6.M0(2131752307, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (nf2Var.C0 == -1) {
                                mseVar.setText("");
                                break;
                            } else if (!nf2Var.s) {
                                mseVar.setText(md6.M0(2131748251, "MegaAdminsInfo"));
                                break;
                            } else {
                                mseVar.setText(md6.M0(2131752452, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!nf2Var.s) {
                            if (!nf2Var.w) {
                                mseVar.setText(md6.M0(2131747772, null));
                                break;
                            } else {
                                mseVar.setText(md6.M0(2131747773, null));
                                break;
                            }
                        } else {
                            mseVar.setText(md6.M0(2131747774, null));
                            break;
                        }
                    }
                } else {
                    mseVar.setText(md6.M0(2131752399, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                fl6 fl6Var = (fl6) view;
                fl6Var.a(eve.g6, eve.A6);
                if (i != nf2Var.C0) {
                    if (i != nf2Var.y0) {
                        if (i != nf2Var.D0) {
                            if (i == nf2Var.w0) {
                                fl6Var.a(eve.p6, eve.o6);
                                fl6Var.b(R.drawable.msg_channel, 5, md6.M0(2131752826, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            fl6Var.a(eve.p6, eve.o6);
                            if ((!nf2Var.T || nf2Var.U) && nf2Var.c1 == -1 && !nf2Var.I.isEmpty()) {
                                r13 = true;
                            }
                            fl6Var.b(R.drawable.msg_link2, 5, md6.M0(2131752333, "ChannelInviteViaLink"), r13);
                            break;
                        }
                    } else {
                        fl6Var.b(R.drawable.msg_log, 5, md6.M0(2131751002, null), nf2Var.A0 > nf2Var.y0);
                        break;
                    }
                } else {
                    int i11 = nf2Var.R;
                    if (i11 != 3) {
                        if (i11 != 0) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    fl6Var.a(eve.p6, eve.o6);
                                    if (nf2Var.D0 != -1 || ((!nf2Var.T || nf2Var.U) && nf2Var.c1 == -1 && !nf2Var.I.isEmpty())) {
                                        r13 = true;
                                    }
                                    if (!nf2Var.s) {
                                        fl6Var.b(R.drawable.msg_contact_add, 5, md6.M0(2131754394, null), r13);
                                        break;
                                    } else {
                                        fl6Var.b(R.drawable.msg_contact_add, 5, md6.M0(2131754376, null), r13);
                                        break;
                                    }
                                }
                            } else {
                                fl6Var.a(eve.p6, eve.o6);
                                fl6Var.b(R.drawable.msg_admin_add, 5, md6.M0(2131752471, "ChannelAddAdmin"), !nf2Var.T || nf2Var.U);
                                break;
                            }
                        } else {
                            fl6Var.b(R.drawable.msg_user_remove, 5, md6.M0(2131752388, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        fl6Var.a(eve.p6, eve.o6);
                        fl6Var.b(R.drawable.msg_contact_add, 5, md6.M0(2131752470, "ChannelAddException"), nf2Var.H0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                bh5 bh5Var = (bh5) view;
                if (i != nf2Var.G0) {
                    if (i != nf2Var.V) {
                        if (i != nf2Var.Q0) {
                            if (i != nf2Var.v0) {
                                if (i == nf2Var.s0) {
                                    bh5Var.setText(md6.M0(2131749066, null));
                                    break;
                                }
                            } else {
                                bh5Var.setText(md6.M0(2131752827, null));
                                break;
                            }
                        } else {
                            bh5Var.setText(md6.M0(2131744802, null));
                            break;
                        }
                    } else {
                        bh5Var.setText(md6.M0(nf2Var.w ? 2131751808 : 2131752261, null));
                        break;
                    }
                } else if (nf2Var.R != 0) {
                    bh5Var.setText(md6.M0(2131752233, null));
                    break;
                } else {
                    nlb nlbVar3 = nf2Var.r;
                    int size = nlbVar3 != null ? nlbVar3.kicked_count : nf2Var.I.size();
                    if (size == 0) {
                        bh5Var.setText(md6.M0(2131752387, null));
                        break;
                    } else {
                        bh5Var.setText(md6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                tte tteVar = (tte) view;
                String M02 = md6.M0(2131752389, "ChannelBlacklist");
                nlb nlbVar4 = nf2Var.r;
                tteVar.c(M02, String.format("%d", Integer.valueOf(nlbVar4 != null ? nlbVar4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                zre zreVar = (zre) view;
                zreVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = zreVar.getCheckBox();
                int i12 = eve.l7;
                int i13 = eve.P6;
                int i14 = eve.X5;
                checkBox.d(i12, i13, i14, i14);
                boolean z26 = zreVar.getTag() != null && ((Integer) zreVar.getTag()).intValue() == i;
                zreVar.setTag(Integer.valueOf(i));
                if (i == nf2Var.j0) {
                    zreVar.d(md6.M0(nf2Var.w ? 2131751890 : 2131743067, null), (nf2Var.H.change_info || lc2.t0(nf2Var.n)) ? false : true, nf2Var.o0 != -1, z26);
                } else if (i == nf2Var.p0) {
                    zreVar.d(md6.M0(2131751889, null), !nf2Var.H.manage_linked_peers, false, z26);
                } else if (i == nf2Var.k0) {
                    zreVar.d(md6.M0(2131743062, "UserRestrictionsInviteUsers"), !nf2Var.H.invite_users, true, z26);
                } else if (i == nf2Var.l0) {
                    zreVar.d(md6.M0(2131743043, null), (nf2Var.H.pin_messages || lc2.t0(nf2Var.n)) ? false : true, true, z26);
                } else if (i == nf2Var.m0) {
                    zreVar.d(md6.M0(2131743064, null), !nf2Var.H.edit_rank, true, z26);
                } else if (i == nf2Var.W) {
                    zreVar.d(md6.M0(2131743036, "UserRestrictionsSendText"), !nf2Var.H.send_plain, true, z26);
                } else if (i == nf2Var.T0) {
                    zreVar.d(md6.M0(2131749051, null), nf2Var.u1, false, z26);
                    zreVar.getCheckBox().setDrawIconType(0);
                    zreVar.getCheckBox().d(eve.G6, eve.H6, i14, i14);
                } else if (i == nf2Var.X) {
                    int w0 = nf2.w0(nf2Var.H);
                    zreVar.d(md6.M0(2131743041, "UserRestrictionsSendMedia"), w0 > 0, true, z26);
                    Locale locale = Locale.US;
                    zreVar.a(new qt4(this, zreVar, r13, b), op1.o(w0, "/10"), !nf2Var.o1);
                } else if (i == nf2Var.h0) {
                    zreVar.d(md6.M0(2131743037, "UserRestrictionsSendStickers"), !nf2Var.H.send_stickers, true, z26);
                } else if (i == nf2Var.i0) {
                    zreVar.d(md6.M0(2131743063, "UserRestrictionsEmbedLinks"), !nf2Var.H.embed_links, true, z26);
                } else if (i == nf2Var.g0) {
                    zreVar.d(md6.M0(2131743039, "UserRestrictionsSendPollsShort"), !nf2Var.H.send_polls, true, false);
                } else if (i == nf2Var.o0) {
                    zreVar.d(md6.M0(2131751623, "CreateTopicsPermission"), !nf2Var.H.manage_topics, false, z26);
                }
                if (i == nf2Var.l0 || i == nf2Var.j0) {
                    i5 = ((e) nf2Var).currentAccount;
                    if (lc2.Z(i5, nf2Var.Q)) {
                        zreVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!lc2.w(2, nf2Var.n)) {
                    zreVar.setIcon(0);
                    break;
                } else if ((i == nf2Var.k0 && !lc2.y(3, nf2Var.n)) || ((i == nf2Var.l0 && !lc2.y(0, nf2Var.n)) || ((i == nf2Var.j0 && !lc2.y(1, nf2Var.n)) || ((i == nf2Var.o0 && !lc2.y(15, nf2Var.n)) || (lc2.t0(nf2Var.n) && (i == nf2Var.l0 || i == nf2Var.j0)))))) {
                    zreVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    zreVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                u85 u85Var = (u85) view;
                if (i != nf2Var.c1) {
                    if (i != nf2Var.Z0) {
                        if (i != nf2Var.W0) {
                            if (i == nf2Var.j1) {
                                u85Var.setText("");
                                break;
                            }
                        } else if (lc2.T(nf2Var.n) && !nf2Var.n.megagroup) {
                            u85Var.setText(md6.M0(2131752357, "ChannelContacts"));
                            break;
                        } else {
                            u85Var.setText(md6.M0(2131749098, "GroupContacts"));
                            break;
                        }
                    } else {
                        u85Var.setText(md6.M0(2131752384, "ChannelBots"));
                        break;
                    }
                } else if (lc2.T(nf2Var.n) && !nf2Var.n.megagroup) {
                    u85Var.setText(md6.M0(2131752263, "ChannelOtherSubscribers"));
                    break;
                } else {
                    u85Var.setText(md6.M0(2131752265, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                fl4 fl4Var = (fl4) view;
                if (nf2Var.R != 0) {
                    fl4Var.setItemsCount(1);
                    break;
                } else {
                    nlb nlbVar5 = nf2Var.r;
                    fl4Var.setItemsCount(nlbVar5 != null ? nlbVar5.kicked_count : 1);
                    break;
                }
            case 12:
                wre wreVar = (wre) view;
                if (i != nf2Var.A0) {
                    if (i != nf2Var.M0) {
                        if (i == nf2Var.O0) {
                            wreVar.getCheckBox().setIcon(0);
                            String M03 = md6.M0(2131752310, null);
                            jlb jlbVar = nf2Var.n;
                            if (jlbVar != null && (mlbVar2 = jlbVar.default_banned_rights) != null && mlbVar2.edit_rank) {
                                z7 = false;
                            }
                            wreVar.l(M03, z7, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = wreVar.getCheckBox();
                        if (lc2.y(2, nf2Var.n) && ((nlbVar = nf2Var.r) == null || nlbVar.participants_hidden || nf2Var.u0() >= nf2Var.getMessagesController().r4.J1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M04 = md6.M0(2131752336, null);
                        nlb nlbVar6 = nf2Var.r;
                        wreVar.l(M04, nlbVar6 != null && nlbVar6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = wreVar.getCheckBox();
                    if (lc2.y(13, nf2Var.n) && ((nlbVar2 = nf2Var.r) == null || nlbVar2.antispam || nf2Var.u0() >= nf2Var.getMessagesController().r4.I1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M05 = md6.M0(2131752404, "ChannelAntiSpam");
                    nlb nlbVar7 = nf2Var.r;
                    if (nlbVar7 != null && nlbVar7.antispam) {
                        r13 = true;
                    }
                    wreVar.n(R.drawable.msg_policy, M05, r13);
                    break;
                }
                break;
            case 13:
                gg2 gg2Var = (gg2) view;
                boolean z27 = gg2Var.getTag() != null && ((Integer) gg2Var.getTag()).intValue() == i;
                gg2Var.setTag(Integer.valueOf(i));
                if (i != nf2Var.Y) {
                    if (i != nf2Var.Z) {
                        if (i != nf2Var.a0) {
                            if (i != nf2Var.b0) {
                                if (i != nf2Var.c0) {
                                    if (i != nf2Var.d0) {
                                        if (i != nf2Var.e0) {
                                            if (i != nf2Var.f0) {
                                                if (i != nf2Var.n0) {
                                                    if (i != nf2Var.g0) {
                                                        gg2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        gg2Var.e(md6.M0(2131745125, "SendMediaPolls"), "", !nf2Var.H.send_polls, true, z27);
                                                        break;
                                                    }
                                                } else {
                                                    gg2Var.e(md6.M0(2131743038, null), "", !nf2Var.H.send_reactions, false, z27);
                                                    break;
                                                }
                                            } else {
                                                String M06 = md6.M0(2131745133, "SendMediaEmbededLinks");
                                                mlb mlbVar3 = nf2Var.H;
                                                gg2Var.e(M06, "", (mlbVar3.embed_links || mlbVar3.send_plain) ? false : true, true, z27);
                                                break;
                                            }
                                        } else {
                                            gg2Var.e(md6.M0(2131745129, "SendMediaPermissionRound"), "", !nf2Var.H.send_roundvideos, true, z27);
                                            break;
                                        }
                                    } else {
                                        gg2Var.e(md6.M0(2131745126, "SendMediaPermissionVoice"), "", !nf2Var.H.send_voices, true, z27);
                                        break;
                                    }
                                } else {
                                    gg2Var.e(md6.M0(2131745132, "SendMediaPermissionFiles"), "", !nf2Var.H.send_docs, true, z27);
                                    break;
                                }
                            } else {
                                gg2Var.e(md6.M0(2131745131, "SendMediaPermissionMusic"), "", !nf2Var.H.send_audios, true, z27);
                                break;
                            }
                        } else {
                            gg2Var.e(md6.M0(2131745128, "SendMediaPermissionStickersGifs"), "", !nf2Var.H.send_stickers, true, z27);
                            break;
                        }
                    } else {
                        gg2Var.e(md6.M0(2131745127, "SendMediaPermissionVideos"), "", !nf2Var.H.send_videos, true, z27);
                        break;
                    }
                } else {
                    gg2Var.e(md6.M0(2131745130, "SendMediaPermissionPhotos"), "", !nf2Var.H.send_photos, true, z27);
                    break;
                }
                break;
            case 16:
                ase aseVar = (ase) view;
                if (i != nf2Var.k1) {
                    if (i != nf2Var.l1) {
                        if (i == nf2Var.q0) {
                            aseVar.f(md6.M0(2131749068, null), nf2Var.B1, false);
                            break;
                        }
                    } else {
                        aseVar.f(md6.M0(2131752218, null), nf2Var.z1, false);
                        break;
                    }
                } else {
                    String M07 = md6.M0(2131752220, null);
                    boolean z28 = nf2Var.y1;
                    aseVar.f(M07, z28, z28);
                    break;
                }
                break;
            case 17:
                lla llaVar = (lla) view;
                if (i == nf2Var.t0) {
                    int[] a = lla.a(new int[]{1, 10, 50, 100, jq7.d3, jq7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) nf2Var.getMessagesController().r4.Z1.f());
                    int k = (int) Utilities.k(nf2Var.D1, nf2Var.getMessagesController().r4.Z1.f(), 1L);
                    nw1 nw1Var = new nw1((byte) 13);
                    kla klaVar = new kla();
                    klaVar.c = a;
                    klaVar.d = (byte) 20;
                    klaVar.e = nw1Var;
                    llaVar.d(k, klaVar, new fe2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        ave aveVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        nf2 nf2Var = this.d;
        switch (i) {
            case 0:
                int i2 = nf2Var.R;
                il6 il6Var = new il6((i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, null, this.c, nf2Var.h1 == 0);
                il6Var.setDelegate(new if2(this, false ? 1 : 0));
                view2 = il6Var;
                view = view2;
                break;
            case 1:
                view = new mse(context);
                break;
            case 2:
                view = new fl6(context, null);
                break;
            case 3:
                view = new uba(context, (s98) null);
                break;
            case 4:
                mse mseVar = new mse(context);
                if (!nf2Var.s) {
                    if (!nf2Var.w) {
                        mseVar.setText(md6.M0(2131747772, null));
                        view = mseVar;
                        break;
                    } else {
                        mseVar.setText(md6.M0(2131747773, null));
                        view = mseVar;
                        break;
                    }
                } else {
                    mseVar.setText(md6.M0(2131747774, null));
                    view = mseVar;
                    break;
                }
            case 5:
                bh5 bh5Var = new bh5(this.c, eve.F6, 21, 11, false, null);
                bh5Var.setHeight(43);
                view2 = bh5Var;
                view = view2;
                break;
            case 6:
                view = new tte(context);
                break;
            case 7:
            case 14:
                view = new zre(context);
                break;
            case 8:
                aveVar = ((e) nf2Var).resourceProvider;
                View u85Var = new u85(26, aveVar, context);
                u85Var.setBackground(null);
                view = u85Var;
                break;
            case 9:
            default:
                jla jlaVar = new jla(context, null);
                jlaVar.b(nf2Var.s1, null, md6.M0(2131744797, "SlowmodeOff"), md6.a0(null, null, 2131744796, 5), md6.a0(null, null, 2131744796, 10), md6.a0(null, null, 2131744796, 30), md6.a0(null, null, 2131744798, 1), md6.a0(null, null, 2131744798, 5), md6.a0(null, null, 2131744798, 15), md6.a0(null, null, 2131744801, 1));
                jlaVar.setCallback(new if2(this, b));
                view = jlaVar;
                break;
            case 10:
                view = new dc6(context, pm.M(40.0f), pm.M(120.0f));
                break;
            case 11:
                fl4 fl4Var = new fl4(context, null);
                fl4Var.setIsSingleCell(true);
                fl4Var.setViewType(6);
                fl4Var.x = false;
                fl4Var.setUseHeaderOffset(false);
                fl4Var.setPaddingLeft(pm.M(5.0f));
                l89 l89Var = new l89(-1, -1);
                int M = pm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) l89Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) l89Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) l89Var).topMargin = pm.M(30.0f);
                fl4Var.setLayoutParams(l89Var);
                view = fl4Var;
                break;
            case 12:
                wre wreVar = new wre(23, nf2Var.getResourceProvider(), this.c, false, true);
                wreVar.x = (byte) 50;
                view = wreVar;
                break;
            case 13:
                gg2 gg2Var = new gg2(4, 21, nf2Var.getResourceProvider(), this.c, false);
                gg2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                gg2Var.getCheckBoxRound().b(eve.P6, eve.a7, eve.e7);
                gg2Var.setEnabled(true);
                view = gg2Var;
                break;
            case 15:
                jla jlaVar2 = new jla(context, null);
                Drawable[] drawableArr = {nf2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), nf2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), nf2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), nf2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), nf2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = nf2Var.v1;
                jlaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                jlaVar2.setCallback(new if2(this, r5));
                view2 = jlaVar2;
                view = view2;
                break;
            case 16:
                view = new ase(context, nf2Var.getResourceProvider());
                break;
            case 17:
                view = new lla(context, nf2Var.getResourceProvider());
                break;
        }
        return new k79(view);
    }
}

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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ij2 extends an9 {
    public final Context c;
    public final /* synthetic */ mj2 d;

    public ij2(mj2 mj2Var, Context context) {
        this.d = mj2Var;
        this.c = context;
    }

    @Override // gn9
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.O0) goto L33;
     */
    @Override // an9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i != 16) {
            mj2 mj2Var = this.d;
            if (i == 7 || i == 14) {
                return dg2.w(2, mj2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((ov6) co9Var.a).getCurrentObject();
                if (mj2Var.R != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = co9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == mj2Var.A0) {
                            return dg2.y(13, mj2Var.n);
                        }
                        if (b == mj2Var.M0) {
                            return dg2.y(2, mj2Var.n);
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
        mj2 mj2Var = this.d;
        int i2 = mj2Var.H0;
        if (i >= i2 && i < mj2Var.I0) {
            return (TLObject) mj2Var.I.get(i - i2);
        }
        int i3 = mj2Var.X0;
        if (i >= i3 && i < mj2Var.Y0) {
            return (TLObject) mj2Var.K.get(i - i3);
        }
        int i4 = mj2Var.a1;
        if (i < i4 || i >= mj2Var.b1) {
            return null;
        }
        return (TLObject) mj2Var.J.get(i - i4);
    }

    @Override // gn9
    public final int b() {
        return this.d.g1;
    }

    @Override // gn9
    public final int d(int i) {
        mj2 mj2Var = this.d;
        if (i == mj2Var.C0 || i == mj2Var.D0 || i == mj2Var.y0 || i == mj2Var.w0) {
            return 2;
        }
        if (i >= mj2Var.H0 && i < mj2Var.I0) {
            return 0;
        }
        if (i >= mj2Var.a1 && i < mj2Var.b1) {
            return 0;
        }
        if (i >= mj2Var.X0 && i < mj2Var.Y0) {
            return 0;
        }
        if (i == mj2Var.F0 || i == mj2Var.J0 || i == mj2Var.K0) {
            return 3;
        }
        if (i == mj2Var.G0 || i == mj2Var.V || i == mj2Var.Q0 || i == mj2Var.v0 || i == mj2Var.s0) {
            return 5;
        }
        if (i == mj2Var.e1 || i == mj2Var.S0 || i == mj2Var.U0 || i == mj2Var.x0 || i == mj2Var.B0 || i == mj2Var.N0 || i == mj2Var.P0 || i == mj2Var.m1 || i == mj2Var.r0 || i == mj2Var.u0) {
            return 1;
        }
        if (i == mj2Var.f1) {
            return 4;
        }
        if (i == mj2Var.E0) {
            return 6;
        }
        if (i == mj2Var.j0 || i == mj2Var.k0 || i == mj2Var.p0 || i == mj2Var.l0 || i == mj2Var.m0 || i == mj2Var.W || i == mj2Var.h0 || i == mj2Var.i0 || i == mj2Var.o0 || i == mj2Var.T0) {
            return 7;
        }
        if (i == mj2Var.c1 || i == mj2Var.W0 || i == mj2Var.Z0 || i == mj2Var.j1) {
            return 8;
        }
        if (i == mj2Var.R0) {
            return 9;
        }
        if (i == mj2Var.d1) {
            return 10;
        }
        if (i == mj2Var.i1) {
            return 11;
        }
        if (i == mj2Var.A0 || i == mj2Var.M0 || i == mj2Var.O0) {
            return 12;
        }
        if (mj2Var.x0(i)) {
            return 13;
        }
        if (i == mj2Var.X) {
            return 14;
        }
        if (i == mj2Var.V0) {
            return 15;
        }
        if (i == mj2Var.k1 || i == mj2Var.l1 || i == mj2Var.q0) {
            return 16;
        }
        return i == mj2Var.t0 ? 17 : 0;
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
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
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
        TLObject M0;
        boolean z4;
        CharSequence charSequence2;
        TLRPC.User X1;
        CharSequence M02;
        boolean z5;
        CharSequence charSequence3;
        CharSequence charSequence4;
        TLRPC.User X12;
        CharSequence sb;
        int i5;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        mj2 mj2Var = this.d;
        int i6 = co9Var.f;
        View view = co9Var.a;
        byte b = 5;
        int i7 = R.drawable.permission_locked;
        r14 = true;
        r14 = true;
        boolean z6 = true;
        switch (i6) {
            case 0:
                ov6 ov6Var = (ov6) view;
                ov6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < mj2Var.H0 || i >= (i2 = mj2Var.I0)) {
                    if (i >= mj2Var.X0 && i < (i2 = mj2Var.Y0)) {
                        if (dg2.T(mj2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = mj2Var.b1;
                    }
                    objArr = false;
                } else {
                    if (dg2.T(mj2Var.n)) {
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
                        long C1 = ug7.C1(channelParticipant.peer);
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
                        j2 = C1;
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
                    M0 = mj2Var.getMessagesController().X1(Long.valueOf(j2));
                    objArr2 = objArr;
                } else {
                    i4 = i2;
                    objArr2 = objArr;
                    M0 = mj2Var.getMessagesController().M0(Long.valueOf(-j2));
                }
                if (M0 != null) {
                    int i10 = mj2Var.R;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    ov6Var.c(M0, null, (!objArr2 == true || i3 == 0) ? null : on6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z9 || (X1 = mj2Var.getMessagesController().X1(Long.valueOf(j3))) == null) {
                                        z4 = false;
                                        charSequence2 = null;
                                    } else if (X1.id == j2) {
                                        M02 = on6.M0(2131752487, null);
                                    } else {
                                        z4 = false;
                                        charSequence2 = on6.a0(null, null, 2131751267, muc.r(X1));
                                    }
                                    ov6Var.c(M0, null, charSequence2, i == i4 + (-1) ? true : z4);
                                    break;
                                } else {
                                    M02 = on6.M0(2131752391, null);
                                }
                                charSequence2 = M02;
                                z4 = false;
                                ov6Var.c(M0, null, charSequence2, i == i4 + (-1) ? true : z4);
                            }
                        } else {
                            if (!z3 || (X12 = mj2Var.getMessagesController().X1(Long.valueOf(j4))) == null) {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = null;
                            } else {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = on6.a0(null, null, 2131743254, muc.r(X12));
                            }
                            ov6Var.c(M0, charSequence3, charSequence4, i != i4 + (-1) ? z5 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights == null) {
                            sb = charSequence;
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            boolean z10 = tL_chatBannedRights.view_messages;
                            if (z10 && mj2Var.H.view_messages != z10) {
                                sb2.append(on6.M0(2131743227, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && mj2Var.H.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(on6.M0(2131743217, "UserRestrictionsNoSendText"));
                            }
                            boolean z11 = tL_chatBannedRights.send_media;
                            if (!z11 || mj2Var.H.send_media == z11) {
                                boolean z12 = tL_chatBannedRights.send_photos;
                                if (z12 && mj2Var.H.send_photos != z12) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(on6.M0(2131743222, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z13 = tL_chatBannedRights.send_videos;
                                if (z13 && mj2Var.H.send_videos != z13) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(on6.M0(2131743216, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_audios;
                                if (z14 && mj2Var.H.send_audios != z14) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(on6.M0(2131743223, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z15 = tL_chatBannedRights.send_docs;
                                if (z15 && mj2Var.H.send_docs != z15) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(on6.M0(2131743225, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z16 = tL_chatBannedRights.send_voices;
                                if (z16 && mj2Var.H.send_voices != z16) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(on6.M0(2131743215, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z17 = tL_chatBannedRights.send_roundvideos;
                                if (z17 && mj2Var.H.send_roundvideos != z17) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(on6.M0(2131743219, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(on6.M0(2131743224, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z18 = tL_chatBannedRights.send_stickers;
                            if (z18 && mj2Var.H.send_stickers != z18) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(on6.M0(2131743218, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z19 = tL_chatBannedRights.send_polls;
                            if (z19 && mj2Var.H.send_polls != z19) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(on6.M0(2131743221, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z20 = tL_chatBannedRights.embed_links;
                            if (z20 && !tL_chatBannedRights.send_plain && mj2Var.H.embed_links != z20) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(on6.M0(2131743230, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z21 = tL_chatBannedRights.invite_users;
                            if (z21 && mj2Var.H.invite_users != z21) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(on6.M0(2131743229, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z22 = tL_chatBannedRights.pin_messages;
                            if (z22 && mj2Var.H.pin_messages != z22) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(on6.M0(2131743228, null));
                            }
                            boolean z23 = tL_chatBannedRights.edit_rank;
                            if (z23 && mj2Var.H.edit_rank != z23) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(on6.M0(2131743231, null));
                            }
                            boolean z24 = tL_chatBannedRights.send_reactions;
                            if (z24 && mj2Var.H.send_reactions != z24) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(on6.M0(2131743220, null));
                            }
                            boolean z25 = tL_chatBannedRights.change_info;
                            if (z25 && mj2Var.H.change_info != z25) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(on6.M0(2131743232, null));
                            }
                            if (sb2.length() != 0) {
                                sb2.replace(0, 1, sb2.substring(0, 1).toUpperCase());
                                sb2.append('.');
                            }
                            sb = sb2.toString();
                        }
                        ov6Var.c(M0, null, sb, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                r3c r3cVar = (r3c) view;
                if (i != mj2Var.B0) {
                    if (i != mj2Var.e1) {
                        if (i != mj2Var.S0) {
                            if (i != mj2Var.r0) {
                                if (i != mj2Var.u0) {
                                    if (i != mj2Var.N0) {
                                        if (i != mj2Var.P0) {
                                            if (i != mj2Var.x0) {
                                                if (i != mj2Var.U0) {
                                                    if (i == mj2Var.m1) {
                                                        r3cVar.setText(on6.M0(mj2Var.y1 ? 2131752252 : 2131752256, null));
                                                        break;
                                                    }
                                                } else if (!mj2Var.u1) {
                                                    r3cVar.setText(on6.M0(2131749093, null));
                                                    break;
                                                } else {
                                                    r3cVar.setText(on6.M0(2131749092, null));
                                                    break;
                                                }
                                            } else {
                                                r3cVar.setText(on6.M0(2131752857, null));
                                                break;
                                            }
                                        } else {
                                            r3cVar.setText(on6.M0(2131752344, null));
                                            break;
                                        }
                                    } else {
                                        r3cVar.setText(on6.M0(2131752370, null));
                                        break;
                                    }
                                } else {
                                    r3cVar.setText(on6.a0(null, null, 2131749108, fc.R0(mj2Var.getMessagesController().q4.S1.f()), String.valueOf(((int) (mj2Var.getMessagesController().q4.C3.i * ((mj2Var.D1 * (mj2Var.getMessagesController().q4.S1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                r3cVar.setText(on6.M0(2131749110, null));
                                break;
                            }
                        } else {
                            int u0 = mj2.u0(mj2Var.s1);
                            if (mj2Var.r != null && u0 != 0) {
                                r3cVar.setText(on6.a0(null, null, 2131744905, u0 < 60 ? on6.G(u0, "Seconds", new Object[0]) : u0 < 3600 ? on6.G(u0 / 60, "Minutes", new Object[0]) : on6.G((u0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                r3cVar.setText(on6.M0(2131744906, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = mj2Var.R;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!mj2Var.s || mj2Var.h1 != 0) {
                                        r3cVar.setText("");
                                        break;
                                    } else {
                                        r3cVar.setText(on6.M0(2131752342, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (mj2Var.C0 == -1) {
                                r3cVar.setText("");
                                break;
                            } else if (!mj2Var.s) {
                                r3cVar.setText(on6.M0(2131748327, "MegaAdminsInfo"));
                                break;
                            } else {
                                r3cVar.setText(on6.M0(2131752484, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!mj2Var.s) {
                            if (!mj2Var.w) {
                                r3cVar.setText(on6.M0(2131747846, null));
                                break;
                            } else {
                                r3cVar.setText(on6.M0(2131747847, null));
                                break;
                            }
                        } else {
                            r3cVar.setText(on6.M0(2131747848, null));
                            break;
                        }
                    }
                } else {
                    r3cVar.setText(on6.M0(2131752431, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                lv6 lv6Var = (lv6) view;
                lv6Var.a(j6c.g6, j6c.A6);
                if (i != mj2Var.C0) {
                    if (i != mj2Var.y0) {
                        if (i != mj2Var.D0) {
                            if (i == mj2Var.w0) {
                                lv6Var.a(j6c.p6, j6c.o6);
                                lv6Var.b(R.drawable.msg_channel, 5, on6.M0(2131752858, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            lv6Var.a(j6c.p6, j6c.o6);
                            if ((!mj2Var.T || mj2Var.U) && mj2Var.c1 == -1 && !mj2Var.I.isEmpty()) {
                                r13 = true;
                            }
                            lv6Var.b(R.drawable.msg_link2, 5, on6.M0(2131752368, "ChannelInviteViaLink"), r13);
                            break;
                        }
                    } else {
                        lv6Var.b(R.drawable.msg_log, 5, on6.M0(2131751038, null), mj2Var.A0 > mj2Var.y0);
                        break;
                    }
                } else {
                    int i12 = mj2Var.R;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    lv6Var.a(j6c.p6, j6c.o6);
                                    if (mj2Var.D0 != -1 || ((!mj2Var.T || mj2Var.U) && mj2Var.c1 == -1 && !mj2Var.I.isEmpty())) {
                                        r13 = true;
                                    }
                                    if (!mj2Var.s) {
                                        lv6Var.b(R.drawable.msg_contact_add, 5, on6.M0(2131754394, null), r13);
                                        break;
                                    } else {
                                        lv6Var.b(R.drawable.msg_contact_add, 5, on6.M0(2131754376, null), r13);
                                        break;
                                    }
                                }
                            } else {
                                lv6Var.a(j6c.p6, j6c.o6);
                                lv6Var.b(R.drawable.msg_admin_add, 5, on6.M0(2131752503, "ChannelAddAdmin"), !mj2Var.T || mj2Var.U);
                                break;
                            }
                        } else {
                            lv6Var.b(R.drawable.msg_user_remove, 5, on6.M0(2131752420, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        lv6Var.a(j6c.p6, j6c.o6);
                        lv6Var.b(R.drawable.msg_contact_add, 5, on6.M0(2131752502, "ChannelAddException"), mj2Var.H0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                qq5 qq5Var = (qq5) view;
                if (i != mj2Var.G0) {
                    if (i != mj2Var.V) {
                        if (i != mj2Var.Q0) {
                            if (i != mj2Var.v0) {
                                if (i == mj2Var.s0) {
                                    qq5Var.setText(on6.M0(2131749109, null));
                                    break;
                                }
                            } else {
                                qq5Var.setText(on6.M0(2131752859, null));
                                break;
                            }
                        } else {
                            qq5Var.setText(on6.M0(2131744908, null));
                            break;
                        }
                    } else {
                        qq5Var.setText(on6.M0(mj2Var.w ? 2131751844 : 2131752296, null));
                        break;
                    }
                } else if (mj2Var.R != 0) {
                    qq5Var.setText(on6.M0(2131752268, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = mj2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : mj2Var.I.size();
                    if (size == 0) {
                        qq5Var.setText(on6.M0(2131752419, null));
                        break;
                    } else {
                        qq5Var.setText(on6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                z4c z4cVar = (z4c) view;
                String M03 = on6.M0(2131752421, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = mj2Var.r;
                z4cVar.c(M03, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                e3c e3cVar = (e3c) view;
                e3cVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = e3cVar.getCheckBox();
                int i13 = j6c.l7;
                int i14 = j6c.P6;
                int i15 = j6c.X5;
                checkBox.d(i13, i14, i15, i15);
                boolean z26 = e3cVar.getTag() != null && ((Integer) e3cVar.getTag()).intValue() == i;
                e3cVar.setTag(Integer.valueOf(i));
                if (i == mj2Var.j0) {
                    e3cVar.d(on6.M0(mj2Var.w ? 2131751926 : 2131743238, null), (mj2Var.H.change_info || dg2.t0(mj2Var.n)) ? false : true, mj2Var.o0 != -1, z26);
                } else if (i == mj2Var.p0) {
                    e3cVar.d(on6.M0(2131751925, null), !mj2Var.H.manage_linked_peers, false, z26);
                } else if (i == mj2Var.k0) {
                    e3cVar.d(on6.M0(2131743233, "UserRestrictionsInviteUsers"), !mj2Var.H.invite_users, true, z26);
                } else if (i == mj2Var.l0) {
                    e3cVar.d(on6.M0(2131743214, null), (mj2Var.H.pin_messages || dg2.t0(mj2Var.n)) ? false : true, true, z26);
                } else if (i == mj2Var.m0) {
                    e3cVar.d(on6.M0(2131743235, null), !mj2Var.H.edit_rank, true, z26);
                } else if (i == mj2Var.W) {
                    e3cVar.d(on6.M0(2131743207, "UserRestrictionsSendText"), !mj2Var.H.send_plain, true, z26);
                } else if (i == mj2Var.T0) {
                    e3cVar.d(on6.M0(2131749094, null), mj2Var.u1, false, z26);
                    e3cVar.getCheckBox().setDrawIconType(0);
                    e3cVar.getCheckBox().d(j6c.G6, j6c.H6, i15, i15);
                } else if (i == mj2Var.X) {
                    int v0 = mj2.v0(mj2Var.H);
                    e3cVar.d(on6.M0(2131743212, "UserRestrictionsSendMedia"), v0 > 0, true, z26);
                    Locale locale = Locale.US;
                    e3cVar.a(new a15(this, e3cVar, r13, b), fr1.o(v0, "/10"), !mj2Var.o1);
                } else if (i == mj2Var.h0) {
                    e3cVar.d(on6.M0(2131743208, "UserRestrictionsSendStickers"), !mj2Var.H.send_stickers, true, z26);
                } else if (i == mj2Var.i0) {
                    e3cVar.d(on6.M0(2131743234, "UserRestrictionsEmbedLinks"), !mj2Var.H.embed_links, true, z26);
                } else if (i == mj2Var.g0) {
                    e3cVar.d(on6.M0(2131743210, "UserRestrictionsSendPollsShort"), !mj2Var.H.send_polls, true, false);
                } else if (i == mj2Var.o0) {
                    e3cVar.d(on6.M0(2131751659, "CreateTopicsPermission"), !mj2Var.H.manage_topics, false, z26);
                }
                if (i == mj2Var.l0 || i == mj2Var.j0) {
                    i5 = ((e) mj2Var).currentAccount;
                    if (dg2.Z(i5, mj2Var.Q)) {
                        e3cVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!dg2.w(2, mj2Var.n)) {
                    e3cVar.setIcon(0);
                    break;
                } else if ((i == mj2Var.k0 && !dg2.y(3, mj2Var.n)) || ((i == mj2Var.l0 && !dg2.y(0, mj2Var.n)) || ((i == mj2Var.j0 && !dg2.y(1, mj2Var.n)) || ((i == mj2Var.o0 && !dg2.y(15, mj2Var.n)) || (dg2.t0(mj2Var.n) && (i == mj2Var.l0 || i == mj2Var.j0)))))) {
                    e3cVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    e3cVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                og5 og5Var = (og5) view;
                if (i != mj2Var.c1) {
                    if (i != mj2Var.Z0) {
                        if (i != mj2Var.W0) {
                            if (i == mj2Var.j1) {
                                og5Var.setText("");
                                break;
                            }
                        } else if (dg2.T(mj2Var.n) && !mj2Var.n.megagroup) {
                            og5Var.setText(on6.M0(2131752392, "ChannelContacts"));
                            break;
                        } else {
                            og5Var.setText(on6.M0(2131749141, "GroupContacts"));
                            break;
                        }
                    } else {
                        og5Var.setText(on6.M0(2131752416, "ChannelBots"));
                        break;
                    }
                } else if (dg2.T(mj2Var.n) && !mj2Var.n.megagroup) {
                    og5Var.setText(on6.M0(2131752298, "ChannelOtherSubscribers"));
                    break;
                } else {
                    og5Var.setText(on6.M0(2131752300, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                js4 js4Var = (js4) view;
                if (mj2Var.R != 0) {
                    js4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = mj2Var.r;
                    js4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                b3c b3cVar = (b3c) view;
                if (i != mj2Var.A0) {
                    if (i != mj2Var.M0) {
                        if (i == mj2Var.O0) {
                            b3cVar.getCheckBox().setIcon(0);
                            String M04 = on6.M0(2131752345, null);
                            TLRPC.Chat chat = mj2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z6 = false;
                            }
                            b3cVar.l(M04, z6, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = b3cVar.getCheckBox();
                        if (dg2.y(2, mj2Var.n) && ((chatFull = mj2Var.r) == null || chatFull.participants_hidden || mj2Var.t0() >= mj2Var.getMessagesController().q4.B1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M05 = on6.M0(2131752371, null);
                        TLRPC.ChatFull chatFull6 = mj2Var.r;
                        b3cVar.l(M05, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = b3cVar.getCheckBox();
                    if (dg2.y(13, mj2Var.n) && ((chatFull2 = mj2Var.r) == null || chatFull2.antispam || mj2Var.t0() >= mj2Var.getMessagesController().q4.A1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M06 = on6.M0(2131752436, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = mj2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r13 = true;
                    }
                    b3cVar.n(R.drawable.msg_policy, M06, r13);
                    break;
                }
                break;
            case 13:
                gk2 gk2Var = (gk2) view;
                boolean z27 = gk2Var.getTag() != null && ((Integer) gk2Var.getTag()).intValue() == i;
                gk2Var.setTag(Integer.valueOf(i));
                if (i != mj2Var.Y) {
                    if (i != mj2Var.Z) {
                        if (i != mj2Var.a0) {
                            if (i != mj2Var.b0) {
                                if (i != mj2Var.c0) {
                                    if (i != mj2Var.d0) {
                                        if (i != mj2Var.e0) {
                                            if (i != mj2Var.f0) {
                                                if (i != mj2Var.n0) {
                                                    if (i != mj2Var.g0) {
                                                        gk2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        gk2Var.e(on6.M0(2131745200, "SendMediaPolls"), "", !mj2Var.H.send_polls, true, z27);
                                                        break;
                                                    }
                                                } else {
                                                    gk2Var.e(on6.M0(2131743209, null), "", !mj2Var.H.send_reactions, false, z27);
                                                    break;
                                                }
                                            } else {
                                                String M07 = on6.M0(2131745208, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = mj2Var.H;
                                                gk2Var.e(M07, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z27);
                                                break;
                                            }
                                        } else {
                                            gk2Var.e(on6.M0(2131745204, "SendMediaPermissionRound"), "", !mj2Var.H.send_roundvideos, true, z27);
                                            break;
                                        }
                                    } else {
                                        gk2Var.e(on6.M0(2131745201, "SendMediaPermissionVoice"), "", !mj2Var.H.send_voices, true, z27);
                                        break;
                                    }
                                } else {
                                    gk2Var.e(on6.M0(2131745207, "SendMediaPermissionFiles"), "", !mj2Var.H.send_docs, true, z27);
                                    break;
                                }
                            } else {
                                gk2Var.e(on6.M0(2131745206, "SendMediaPermissionMusic"), "", !mj2Var.H.send_audios, true, z27);
                                break;
                            }
                        } else {
                            gk2Var.e(on6.M0(2131745203, "SendMediaPermissionStickersGifs"), "", !mj2Var.H.send_stickers, true, z27);
                            break;
                        }
                    } else {
                        gk2Var.e(on6.M0(2131745202, "SendMediaPermissionVideos"), "", !mj2Var.H.send_videos, true, z27);
                        break;
                    }
                } else {
                    gk2Var.e(on6.M0(2131745205, "SendMediaPermissionPhotos"), "", !mj2Var.H.send_photos, true, z27);
                    break;
                }
                break;
            case 16:
                f3c f3cVar = (f3c) view;
                if (i != mj2Var.k1) {
                    if (i != mj2Var.l1) {
                        if (i == mj2Var.q0) {
                            f3cVar.f(on6.M0(2131749111, null), mj2Var.B1, false);
                            break;
                        }
                    } else {
                        f3cVar.f(on6.M0(2131752253, null), mj2Var.z1, false);
                        break;
                    }
                } else {
                    String M08 = on6.M0(2131752255, null);
                    boolean z28 = mj2Var.y1;
                    f3cVar.f(M08, z28, z28);
                    break;
                }
                break;
            case 17:
                q4b q4bVar = (q4b) view;
                if (i == mj2Var.t0) {
                    int[] a = q4b.a(new int[]{1, 10, 50, 100, v18.d3, v18.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) mj2Var.getMessagesController().q4.R1.f());
                    int k = (int) Utilities.k(mj2Var.D1, mj2Var.getMessagesController().q4.R1.f(), 1L);
                    dz1 dz1Var = new dz1((byte) 13);
                    p4b p4bVar = new p4b();
                    p4bVar.c = a;
                    p4bVar.d = (byte) 20;
                    p4bVar.e = dz1Var;
                    q4bVar.d(k, p4bVar, new di2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        f6c f6cVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        mj2 mj2Var = this.d;
        switch (i) {
            case 0:
                int i2 = mj2Var.R;
                ov6 ov6Var = new ov6(this.c, (i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, mj2Var.h1 == 0, null);
                ov6Var.setDelegate(new hj2(this, false ? 1 : 0));
                view2 = ov6Var;
                view = view2;
                break;
            case 1:
                view = new r3c(context);
                break;
            case 2:
                view = new lv6(context, null);
                break;
            case 3:
                view = new aua(context, (le9) null);
                break;
            case 4:
                r3c r3cVar = new r3c(context);
                if (!mj2Var.s) {
                    if (!mj2Var.w) {
                        r3cVar.setText(on6.M0(2131747846, null));
                        view = r3cVar;
                        break;
                    } else {
                        r3cVar.setText(on6.M0(2131747847, null));
                        view = r3cVar;
                        break;
                    }
                } else {
                    r3cVar.setText(on6.M0(2131747848, null));
                    view = r3cVar;
                    break;
                }
            case 5:
                qq5 qq5Var = new qq5(this.c, j6c.F6, 21, 11, false, null);
                qq5Var.setHeight(43);
                view2 = qq5Var;
                view = view2;
                break;
            case 6:
                view = new z4c(context);
                break;
            case 7:
            case 14:
                view = new e3c(context);
                break;
            case 8:
                f6cVar = ((e) mj2Var).resourceProvider;
                View og5Var = new og5(26, f6cVar, context);
                og5Var.setBackground(null);
                view = og5Var;
                break;
            case 9:
            default:
                o4b o4bVar = new o4b(context, null);
                o4bVar.b(mj2Var.s1, null, on6.M0(2131744903, "SlowmodeOff"), on6.a0(null, null, 2131744902, 5), on6.a0(null, null, 2131744902, 10), on6.a0(null, null, 2131744902, 30), on6.a0(null, null, 2131744904, 1), on6.a0(null, null, 2131744904, 5), on6.a0(null, null, 2131744904, 15), on6.a0(null, null, 2131744907, 1));
                o4bVar.setCallback(new hj2(this, b));
                view = o4bVar;
                break;
            case 10:
                view = new tm6(context, cm.M(40.0f), cm.M(120.0f));
                break;
            case 11:
                js4 js4Var = new js4(context, null);
                js4Var.setIsSingleCell(true);
                js4Var.setViewType(6);
                js4Var.x = false;
                js4Var.setUseHeaderOffset(false);
                js4Var.setPaddingLeft(cm.M(5.0f));
                on9 on9Var = new on9(-1, -1);
                int M = cm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) on9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) on9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) on9Var).topMargin = cm.M(30.0f);
                js4Var.setLayoutParams(on9Var);
                view = js4Var;
                break;
            case 12:
                b3c b3cVar = new b3c(23, mj2Var.getResourceProvider(), this.c, false, true);
                b3cVar.x = (byte) 50;
                view = b3cVar;
                break;
            case 13:
                gk2 gk2Var = new gk2(this.c, 4, 21, false, mj2Var.getResourceProvider());
                gk2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                gk2Var.getCheckBoxRound().b(j6c.P6, j6c.a7, j6c.e7);
                gk2Var.setEnabled(true);
                view = gk2Var;
                break;
            case 15:
                o4b o4bVar2 = new o4b(context, null);
                Drawable[] drawableArr = {mj2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), mj2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), mj2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), mj2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), mj2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = mj2Var.v1;
                o4bVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                o4bVar2.setCallback(new hj2(this, r5));
                view2 = o4bVar2;
                view = view2;
                break;
            case 16:
                view = new f3c(context, mj2Var.getResourceProvider());
                break;
            case 17:
                view = new q4b(context, mj2Var.getResourceProvider());
                break;
        }
        return new lm9(view);
    }
}

// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ai2 extends tn9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ bi2 e;

    public ai2(bi2 bi2Var, Context context) {
        this.e = bi2Var;
        if (bi2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        TLRPC.Chat chat;
        int i = vo9Var.f;
        bi2 bi2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = bi2Var.T;
        int i2 = bi2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = bi2Var.R;
        if (!bi2Var.x.creator || ((i2 != 0 && (i2 != 2 || !bi2Var.O)) || i != 4 || vo9Var.b() != bi2Var.i0)) {
            if (!bi2Var.M) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = vo9Var.b();
                if (b == bi2Var.a0) {
                    if (!tL_chatAdminRights.add_admins && ((chat = bi2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !bi2Var.O) {
                        return false;
                    }
                    if (b == bi2Var.b0) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !bi2Var.I) {
                            return false;
                        }
                    } else {
                        if (b == bi2Var.c0) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == bi2Var.d0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == bi2Var.e0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == bi2Var.f0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == bi2Var.g0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == bi2Var.O0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == bi2Var.h0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == bi2Var.i0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == bi2Var.j0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == bi2Var.k0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == bi2Var.l0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == bi2Var.m0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == bi2Var.q0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == bi2Var.Y0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == bi2Var.Z0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == bi2Var.a1) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == bi2Var.r0) {
                                return tL_chatAdminRights.manage_linked_peers;
                            }
                        }
                    }
                }
            }
            if (i == 3 || i == 1 || i == 5 || i == 8 || i == 11) {
                return false;
            }
        }
        return true;
    }

    @Override // zn9
    public final int b() {
        return this.e.Z;
    }

    @Override // zn9
    public final long c(int i) {
        bi2 bi2Var = this.e;
        if (bi2Var.H != 2) {
            return -1L;
        }
        if (i == bi2Var.a0) {
            return 1L;
        }
        if (i == bi2Var.b0) {
            return 2L;
        }
        if (i == bi2Var.c0) {
            return 3L;
        }
        if (i == bi2Var.f0) {
            return 4L;
        }
        if (i == bi2Var.g0) {
            return 5L;
        }
        if (i == bi2Var.h0) {
            return 6L;
        }
        if (i == bi2Var.i0) {
            return 7L;
        }
        if (i == bi2Var.j0) {
            return 8L;
        }
        if (i == bi2Var.k0) {
            return 9L;
        }
        if (i == bi2Var.l0) {
            return 10L;
        }
        if (i == bi2Var.s0) {
            return 11L;
        }
        if (i == bi2Var.t0) {
            return 12L;
        }
        if (i == bi2Var.u0) {
            return 13L;
        }
        if (i == bi2Var.v0) {
            return 14L;
        }
        if (i == bi2Var.w0) {
            return 15L;
        }
        if (i == bi2Var.x0) {
            return 16L;
        }
        if (i == bi2Var.y0) {
            return 17L;
        }
        if (i == bi2Var.z0) {
            return 18L;
        }
        if (i == bi2Var.A0) {
            return 19L;
        }
        if (i == bi2Var.C0) {
            return 20L;
        }
        if (i == bi2Var.F0) {
            return 21L;
        }
        if (i == bi2Var.L0) {
            return 22L;
        }
        if (i == bi2Var.M0) {
            return 23L;
        }
        if (i == bi2Var.N0) {
            return 24L;
        }
        if (i == bi2Var.O0) {
            return 25L;
        }
        if (i == bi2Var.P0) {
            return 26L;
        }
        if (i == bi2Var.Q0) {
            return 27L;
        }
        if (i == bi2Var.B0) {
            return 28L;
        }
        if (i == bi2Var.q0) {
            return 29L;
        }
        if (i == bi2Var.G0) {
            return 30L;
        }
        if (i == bi2Var.I0) {
            return 31L;
        }
        if (i == bi2Var.H0) {
            return 32L;
        }
        if (i == bi2Var.J0) {
            return 33L;
        }
        if (i == bi2Var.K0) {
            return 34L;
        }
        if (i == bi2Var.D0) {
            return 35L;
        }
        if (i == bi2Var.R0) {
            return 36L;
        }
        if (i == bi2Var.T0) {
            return 37L;
        }
        if (i == bi2Var.U0) {
            return 38L;
        }
        if (i == bi2Var.V0) {
            return 39L;
        }
        if (i == bi2Var.W0) {
            return 40L;
        }
        if (i == bi2Var.Y0) {
            return 41L;
        }
        if (i == bi2Var.Z0) {
            return 42L;
        }
        if (i == bi2Var.a1) {
            return 43L;
        }
        if (i == bi2Var.d0) {
            return 44L;
        }
        if (i == bi2Var.m0) {
            return 45L;
        }
        if (i == bi2Var.n0) {
            return 46L;
        }
        if (i == bi2Var.o0) {
            return 47L;
        }
        if (i == bi2Var.p0) {
            return 48L;
        }
        if (i == bi2Var.r0) {
            return 49L;
        }
        return i == bi2Var.e0 ? 50L : 0L;
    }

    @Override // zn9
    public final int d(int i) {
        bi2 bi2Var = this.e;
        if (i == bi2Var.L0 || i == bi2Var.N0 || i == bi2Var.M0 || i == bi2Var.F0 || i == bi2Var.G0 || i == bi2Var.I0 || i == bi2Var.H0 || i == bi2Var.K0 || i == bi2Var.J0 || i == bi2Var.n0 || i == bi2Var.T0 || i == bi2Var.U0 || i == bi2Var.V0 || i == bi2Var.Y0 || i == bi2Var.Z0 || i == bi2Var.a1) {
            return 10;
        }
        if (i == bi2Var.D0 || i == bi2Var.R0 || i == bi2Var.W0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == bi2Var.s0 || i == bi2Var.u0 || i == bi2Var.P0 || i == bi2Var.w0) {
            return 5;
        }
        if (i == 2 || i == bi2Var.y0) {
            return 3;
        }
        if (i == bi2Var.b0 || i == bi2Var.c0 || i == bi2Var.d0 || i == bi2Var.f0 || i == bi2Var.g0 || i == bi2Var.h0 || i == bi2Var.j0 || i == bi2Var.k0 || i == bi2Var.l0 || i == bi2Var.m0 || i == bi2Var.C0 || i == bi2Var.i0 || i == bi2Var.O0 || i == bi2Var.a0 || i == bi2Var.q0 || i == bi2Var.o0 || i == bi2Var.r0 || i == bi2Var.e0) {
            return 4;
        }
        if (i == bi2Var.v0 || i == bi2Var.A0 || i == bi2Var.p0) {
            return 1;
        }
        if (i == bi2Var.Q0) {
            return 6;
        }
        if (i == bi2Var.z0) {
            return 11;
        }
        return i == bi2Var.B0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        int i2;
        boolean z;
        bi2 bi2Var = this.e;
        boolean z2 = bi2Var.Y;
        boolean z3 = bi2Var.J;
        boolean z4 = bi2Var.I;
        TLRPC.User user = bi2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = bi2Var.R;
        int i3 = bi2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = bi2Var.Q;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = bi2Var.T;
        int i4 = vo9Var.f;
        View view = vo9Var.a;
        switch (i4) {
            case 0:
                ((uuc) view).a(i3 == 2 ? uo6.L0(2131753111) : null, user);
                break;
            case 1:
                m4c m4cVar = (m4c) view;
                if (i != bi2Var.p0) {
                    if (i != bi2Var.v0) {
                        if (i == bi2Var.A0) {
                            m4cVar.setText(i3 == 0 ? uo6.Z(2131751229, (lvc.D(user) && bi2Var.x.creator) ? uo6.L0(2131752356) : uo6.L0(2131752457)) : uo6.Z(2131751199, lvc.r(user)));
                            break;
                        }
                    } else {
                        m4cVar.setText(uo6.L0(2131751248));
                        break;
                    }
                } else {
                    m4cVar.setText(uo6.L0(2131751232));
                    break;
                }
                break;
            case 2:
                u5c u5cVar = (u5c) view;
                if (i != bi2Var.t0) {
                    if (i == bi2Var.x0) {
                        TextView textView = u5cVar.getTextView();
                        int i5 = d7c.A6;
                        f8c.X(textView, i5, null);
                        u5cVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            u5cVar.b(uo6.L0(2131751238), false);
                            break;
                        } else {
                            u5cVar.b(uo6.L0(2131751245), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = u5cVar.getTextView();
                    int i6 = d7c.j7;
                    f8c.X(textView2, i6, null);
                    u5cVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            u5cVar.b(uo6.L0(2131743173), false);
                            break;
                        }
                    } else {
                        u5cVar.b(uo6.L0(2131751228), false);
                        break;
                    }
                }
                break;
            case 3:
                tr5 tr5Var = (tr5) view;
                if (i != 2) {
                    if (i == bi2Var.y0) {
                        tr5Var.setText(uo6.L0(2131751230));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            tr5Var.setText(uo6.L0(2131743172));
                            break;
                        }
                    } else {
                        tr5Var.setText(uo6.L0(2131751212));
                        break;
                    }
                } else {
                    tr5Var.setText(uo6.L0(2131752932));
                    break;
                }
                break;
            case 4:
            case 9:
                final z3c z3cVar = (z3c) view;
                boolean z5 = i3 != 2 || bi2Var.O;
                TLRPC.Chat chat = bi2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == bi2Var.D0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = bi2Var.S;
                    int i7 = (tL_chatBannedRights2.send_photos || tL_chatBannedRights.send_photos) ? 0 : 1;
                    if (!tL_chatBannedRights2.send_videos && !tL_chatBannedRights.send_videos) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_stickers && !tL_chatBannedRights.send_stickers) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_audios && !tL_chatBannedRights.send_audios) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_docs && !tL_chatBannedRights.send_docs) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_voices && !tL_chatBannedRights.send_voices) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_roundvideos && !tL_chatBannedRights.send_roundvideos) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.embed_links && !tL_chatBannedRights.embed_links && !tL_chatBannedRights2.send_plain && !tL_chatBannedRights.send_plain) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_polls && !tL_chatBannedRights.send_polls) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_reactions && !tL_chatBannedRights.send_reactions) {
                        i7++;
                    }
                    z3cVar.d(uo6.M0(2131743139, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    z3cVar.a(new Runnable(this) { // from class: zh2
                        public final /* synthetic */ ai2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            z3c z3cVar2 = z3cVar;
                            ai2 ai2Var = this.b;
                            switch (b2) {
                                case 0:
                                    bi2 bi2Var2 = ai2Var.e;
                                    if (z3cVar2.isEnabled()) {
                                        if (!bi2Var2.i0()) {
                                            boolean z7 = z3cVar2.d.h;
                                            z3cVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = bi2Var2.S;
                                            tL_chatBannedRights3.send_media = z7;
                                            tL_chatBannedRights3.send_photos = z7;
                                            tL_chatBannedRights3.send_videos = z7;
                                            tL_chatBannedRights3.send_stickers = z7;
                                            tL_chatBannedRights3.send_gifs = z7;
                                            tL_chatBannedRights3.send_games = z7;
                                            tL_chatBannedRights3.send_inline = z7;
                                            tL_chatBannedRights3.send_audios = z7;
                                            tL_chatBannedRights3.send_docs = z7;
                                            tL_chatBannedRights3.send_voices = z7;
                                            tL_chatBannedRights3.send_roundvideos = z7;
                                            tL_chatBannedRights3.embed_links = z7;
                                            tL_chatBannedRights3.send_polls = z7;
                                            tL_chatBannedRights3.send_reactions = z7;
                                            cn.Z3(bi2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bi2Var2.getParentActivity());
                                            String M0 = uo6.M0(2131743168, null);
                                            ef efVar = alertDialog$Builder.a;
                                            efVar.V = M0;
                                            efVar.X = uo6.M0(2131743166, null);
                                            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                            efVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (z3cVar2.isEnabled()) {
                                        boolean z8 = z3cVar2.d.h;
                                        z3cVar2.setChecked(z8);
                                        bi2 bi2Var3 = ai2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = bi2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        cn.Z3(bi2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (z3cVar2.isEnabled()) {
                                        boolean z10 = z3cVar2.d.h;
                                        z3cVar2.setChecked(z10);
                                        bi2 bi2Var4 = ai2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = bi2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        cn.Z3(bi2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, bs1.o(i7, "/10"), !bi2Var.E0);
                    z3cVar.setIcon(bi2Var.i0() ? R.drawable.permission_locked : 0);
                } else if (i == bi2Var.R0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    z3cVar.d(uo6.M0(2131752313, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    z3cVar.a(new Runnable(this) { // from class: zh2
                        public final /* synthetic */ ai2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            z3c z3cVar2 = z3cVar;
                            ai2 ai2Var = this.b;
                            switch (b22) {
                                case 0:
                                    bi2 bi2Var2 = ai2Var.e;
                                    if (z3cVar2.isEnabled()) {
                                        if (!bi2Var2.i0()) {
                                            boolean z7 = z3cVar2.d.h;
                                            z3cVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = bi2Var2.S;
                                            tL_chatBannedRights3.send_media = z7;
                                            tL_chatBannedRights3.send_photos = z7;
                                            tL_chatBannedRights3.send_videos = z7;
                                            tL_chatBannedRights3.send_stickers = z7;
                                            tL_chatBannedRights3.send_gifs = z7;
                                            tL_chatBannedRights3.send_games = z7;
                                            tL_chatBannedRights3.send_inline = z7;
                                            tL_chatBannedRights3.send_audios = z7;
                                            tL_chatBannedRights3.send_docs = z7;
                                            tL_chatBannedRights3.send_voices = z7;
                                            tL_chatBannedRights3.send_roundvideos = z7;
                                            tL_chatBannedRights3.embed_links = z7;
                                            tL_chatBannedRights3.send_polls = z7;
                                            tL_chatBannedRights3.send_reactions = z7;
                                            cn.Z3(bi2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bi2Var2.getParentActivity());
                                            String M0 = uo6.M0(2131743168, null);
                                            ef efVar = alertDialog$Builder.a;
                                            efVar.V = M0;
                                            efVar.X = uo6.M0(2131743166, null);
                                            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                            efVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (z3cVar2.isEnabled()) {
                                        boolean z8 = z3cVar2.d.h;
                                        z3cVar2.setChecked(z8);
                                        bi2 bi2Var3 = ai2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = bi2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        cn.Z3(bi2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (z3cVar2.isEnabled()) {
                                        boolean z10 = z3cVar2.d.h;
                                        z3cVar2.setChecked(z10);
                                        bi2 bi2Var4 = ai2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = bi2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        cn.Z3(bi2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, bs1.o(i9, "/3"), !bi2Var.S0);
                } else if (i == bi2Var.W0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    z3cVar.d(uo6.L0(2131752312), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    z3cVar.a(new Runnable(this) { // from class: zh2
                        public final /* synthetic */ ai2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            z3c z3cVar2 = z3cVar;
                            ai2 ai2Var = this.b;
                            switch (b22) {
                                case 0:
                                    bi2 bi2Var2 = ai2Var.e;
                                    if (z3cVar2.isEnabled()) {
                                        if (!bi2Var2.i0()) {
                                            boolean z7 = z3cVar2.d.h;
                                            z3cVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = bi2Var2.S;
                                            tL_chatBannedRights3.send_media = z7;
                                            tL_chatBannedRights3.send_photos = z7;
                                            tL_chatBannedRights3.send_videos = z7;
                                            tL_chatBannedRights3.send_stickers = z7;
                                            tL_chatBannedRights3.send_gifs = z7;
                                            tL_chatBannedRights3.send_games = z7;
                                            tL_chatBannedRights3.send_inline = z7;
                                            tL_chatBannedRights3.send_audios = z7;
                                            tL_chatBannedRights3.send_docs = z7;
                                            tL_chatBannedRights3.send_voices = z7;
                                            tL_chatBannedRights3.send_roundvideos = z7;
                                            tL_chatBannedRights3.embed_links = z7;
                                            tL_chatBannedRights3.send_polls = z7;
                                            tL_chatBannedRights3.send_reactions = z7;
                                            cn.Z3(bi2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bi2Var2.getParentActivity());
                                            String M0 = uo6.M0(2131743168, null);
                                            ef efVar = alertDialog$Builder.a;
                                            efVar.V = M0;
                                            efVar.X = uo6.M0(2131743166, null);
                                            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                            efVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (z3cVar2.isEnabled()) {
                                        boolean z8 = z3cVar2.d.h;
                                        z3cVar2.setChecked(z8);
                                        bi2 bi2Var3 = ai2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = bi2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        cn.Z3(bi2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (z3cVar2.isEnabled()) {
                                        boolean z10 = z3cVar2.d.h;
                                        z3cVar2.setChecked(z10);
                                        bi2 bi2Var4 = ai2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = bi2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        cn.Z3(bi2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, bs1.o(i11, "/3"), !bi2Var.X0);
                } else if (i == bi2Var.a0) {
                    z3cVar.c(uo6.L0(2131748335), bi2Var.O, true);
                    z3cVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == bi2Var.b0) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            z3cVar.c(uo6.L0(2131751890), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            z3cVar.c(uo6.L0(2131751247), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            z3cVar.c(uo6.L0(2131751246), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            z3cVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == bi2Var.C0) {
                            z3cVar.setEnabled((bi2Var.S.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        z3cVar.c(uo6.L0(z3 ? 2131751890 : 2131743165), (bi2Var.S.change_info || tL_chatBannedRights.change_info) ? false : true, bi2Var.q0 != -1);
                        z3cVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == bi2Var.c0) {
                    z3cVar.c(uo6.L0(2131751235), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        z3cVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == bi2Var.e0) {
                    if (lvc.v(user)) {
                        z3cVar.c(uo6.L0(z4 ? 2131751250 : 2131751249), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        z3cVar.c(uo6.L0(2131751213), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        z3cVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == bi2Var.d0) {
                    z3cVar.c(uo6.L0(2131751237), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        z3cVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == bi2Var.f0) {
                    z3cVar.c(uo6.L0(2131751242), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        z3cVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == bi2Var.g0) {
                    if (z4) {
                        z3cVar.c(uo6.L0(2131751244), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        z3cVar.c(uo6.L0(2131751239), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        z3cVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == bi2Var.h0) {
                    z3cVar.c(uo6.L0(2131751254), z5 && tL_chatAdminRights2.add_admins, (bi2Var.j0 != -1 && z4) || bi2Var.i0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        z3cVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == bi2Var.i0) {
                    z3cVar.c(uo6.L0(2131751226), z5 && tL_chatAdminRights2.anonymous, bi2Var.q0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        z3cVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == bi2Var.o0) {
                    String L0 = uo6.L0(2131751233);
                    TLRPC.ChatFull chatFull = bi2Var.y;
                    if (chatFull != null && user != null) {
                        if ((bi2Var.r ? bi2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            z3cVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                z3cVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    z3cVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == bi2Var.j0) {
                    z3cVar.c(uo6.L0(z3 ? 2131751891 : 2131751251), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        z3cVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == bi2Var.r0) {
                    z3cVar.c(uo6.L0(2131751889), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        z3cVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == bi2Var.O0) {
                    z3cVar.c(uo6.L0(2131744354), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        z3cVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == bi2Var.q0) {
                    if (i3 == 0) {
                        z3cVar.c(uo6.L0(2131748331), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        z3cVar.c(uo6.L0(2131751623), (bi2Var.S.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        z3cVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            z3cVar.c(uo6.L0(2131748331), z5 && tL_chatAdminRights2.manage_topics, z2);
                            z3cVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == bi2Var.k0) {
                    if (i3 == 0) {
                        if (fh2.P(3, chat)) {
                            z3cVar.c(uo6.L0(2131751253), tL_chatAdminRights2.invite_users, true);
                        } else {
                            z3cVar.c(uo6.L0(2131751252), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        z3cVar.c(uo6.L0(2131743160), (bi2Var.S.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        z3cVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            z3cVar.c(uo6.L0(2131751252), z5 && tL_chatAdminRights2.invite_users, true);
                            z3cVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == bi2Var.l0) {
                    if (i3 == 0 || i3 == 2) {
                        z3cVar.c(uo6.L0(2131751236), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            z3cVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        z3cVar.c(uo6.L0(2131743141), (bi2Var.S.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        z3cVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == bi2Var.m0) {
                    if (i3 == 0 || i3 == 2) {
                        z3cVar.c(uo6.L0(2131751240), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            z3cVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        z3cVar.c(uo6.L0(2131743162), (bi2Var.S.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        z3cVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == bi2Var.C0) {
                    z3cVar.c(uo6.L0(2131743140), (bi2Var.S.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    z3cVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                qua quaVar = (qua) view;
                if (i3 != 2 || (i != bi2Var.s0 && i != bi2Var.A0)) {
                    quaVar.setAlpha(1.0f);
                    break;
                } else {
                    quaVar.setAlpha(bi2Var.N);
                    break;
                }
                break;
            case 6:
                g4c g4cVar = (g4c) view;
                if (i == bi2Var.Q0) {
                    int i12 = bi2Var.S.until_date;
                    g4cVar.c(uo6.M0(2131743163, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? uo6.M0(2131743133, null) : uo6.v(bi2Var.S.until_date), false);
                    break;
                }
                break;
            case 7:
                ay8 ay8Var = (ay8) view;
                String M0 = (lvc.D(user) && bi2Var.x.creator) ? uo6.M0(2131752356, null) : uo6.M0(2131752457, null);
                this.d = true;
                ay8Var.getTextView().setEnabled(bi2Var.M || bi2Var.x.creator);
                ay8Var.getTextView().setSingleLine(true);
                ay8Var.getTextView().setImeOptions(6);
                ay8Var.o(bi2Var.W, M0, false);
                this.d = false;
                break;
            case 10:
                hl2 hl2Var = (hl2) view;
                boolean z7 = hl2Var.getTag() != null && ((Integer) hl2Var.getTag()).intValue() == i;
                hl2Var.setTag(Integer.valueOf(i));
                if (i != bi2Var.L0) {
                    if (i != bi2Var.N0) {
                        if (i != bi2Var.M0) {
                            if (i != bi2Var.F0) {
                                if (i != bi2Var.G0) {
                                    if (i != bi2Var.n0) {
                                        if (i != bi2Var.H0) {
                                            if (i != bi2Var.I0) {
                                                if (i != bi2Var.J0) {
                                                    if (i != bi2Var.K0) {
                                                        if (i != bi2Var.T0) {
                                                            if (i != bi2Var.U0) {
                                                                if (i != bi2Var.V0) {
                                                                    if (i != bi2Var.Y0) {
                                                                        if (i != bi2Var.Z0) {
                                                                            if (i == bi2Var.a1) {
                                                                                hl2Var.e(uo6.M0(2131751243, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            hl2Var.e(uo6.M0(2131751241, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        hl2Var.e(uo6.M0(2131751234, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    hl2Var.e(uo6.M0(2131751244, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                hl2Var.e(uo6.M0(2131751242, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            hl2Var.e(uo6.M0(2131751235, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        hl2Var.e(uo6.M0(2131745162, null), "", (bi2Var.S.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        hl2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    hl2Var.e(uo6.M0(2131745159, null), "", (bi2Var.S.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    hl2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                hl2Var.e(uo6.M0(2131745165, null), "", (bi2Var.S.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                hl2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            hl2Var.e(uo6.M0(2131745164, null), "", (bi2Var.S.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            hl2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        hl2Var.e(uo6.M0(2131743136, null), "", (bi2Var.S.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        hl2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    hl2Var.e(uo6.M0(2131745160, null), "", (bi2Var.S.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    hl2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                hl2Var.e(uo6.M0(2131745163, null), "", (bi2Var.S.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                hl2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            hl2Var.e(uo6.M0(2131745158, null), "", (bi2Var.S.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            hl2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = uo6.M0(2131743161, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = bi2Var.S;
                        hl2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        hl2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    hl2Var.e(uo6.M0(2131745161, null), "", (bi2Var.S.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    hl2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((v2c) view).a(bi2Var.w, bi2Var.W, i3 == 0, false, new fj2(this, (byte) 22));
                break;
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View uucVar;
        View tr5Var;
        int i2;
        z6c z6cVar;
        Context context = this.c;
        bi2 bi2Var = this.e;
        switch (i) {
            case 0:
                uucVar = new uuc(context, null);
                f8c.h(d7c.X5, null, uucVar);
                break;
            case 1:
                uucVar = new m4c(context);
                break;
            case 2:
            default:
                uucVar = new u5c(context);
                f8c.h(d7c.X5, null, uucVar);
                break;
            case 3:
                tr5Var = new tr5(this.c, d7c.F6, 21, 15, true, null);
                f8c.h(d7c.X5, null, tr5Var);
                uucVar = tr5Var;
                break;
            case 4:
            case 9:
                uucVar = new z3c(context);
                f8c.h(d7c.X5, null, uucVar);
                break;
            case 5:
                uucVar = new qua(context, (hd9) null);
                break;
            case 6:
                uucVar = new g4c(null, context, false);
                f8c.h(d7c.X5, null, uucVar);
                break;
            case 7:
                ay8 ay8Var = new ay8(context, 0, null, null);
                f8c.h(d7c.X5, null, ay8Var);
                ay8Var.d(new d7(this, (byte) 12));
                uucVar = ay8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                bi2Var.d = frameLayout;
                int i3 = d7c.U6;
                f8c.h(i3, null, frameLayout);
                bi2Var.e = new FrameLayout(context);
                kp kpVar = new kp(context, true, false, false);
                bi2Var.f = kpVar;
                kpVar.setTypeface(cn.o());
                bi2Var.f.setTextColor(-1);
                bi2Var.f.setTextSize(cn.M(14.0f));
                bi2Var.f.setGravity(17);
                kp kpVar2 = bi2Var.f;
                StringBuilder sb = new StringBuilder(uo6.M0(2131754452, null));
                sb.append(" ");
                sb.append(uo6.M0(bi2Var.O ? 2131754451 : 2131754450, null));
                kpVar2.setText(sb.toString());
                bi2Var.e.addView(bi2Var.f, eff.e(-2, -2, 17));
                bi2Var.e.setBackground(v6c.f(d7c.xi, 4.0f));
                bi2Var.e.setOnClickListener(new x91(this, (byte) 16));
                bi2Var.d.addView(bi2Var.e, eff.d(-1, 48.0f, v28.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                bi2Var.d.setLayoutParams(new ho9(-1, -2));
                View view = new View(context);
                f8c.h(i3, null, view);
                bi2Var.d.setClipChildren(false);
                bi2Var.d.setClipToPadding(false);
                bi2Var.d.addView(view, eff.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                uucVar = bi2Var.d;
                break;
            case 10:
                hl2 hl2Var = new hl2(4, 21, bi2Var.getResourceProvider(), this.c, false);
                hl2Var.setPad(1);
                hl2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                hl2Var.getCheckBoxRound().b(d7c.P6, d7c.a7, d7c.e7);
                hl2Var.setEnabled(true);
                f8c.h(d7c.X5, null, hl2Var);
                uucVar = hl2Var;
                break;
            case 11:
                i2 = ((e) bi2Var).currentAccount;
                long j = -bi2Var.s;
                z6cVar = ((e) bi2Var).resourceProvider;
                tr5Var = new v2c(i2, j, z6cVar, this.c);
                uucVar = tr5Var;
                break;
        }
        return new en9(uucVar);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        int b = vo9Var.b();
        bi2 bi2Var = this.e;
        if (b == bi2Var.y0) {
            bi2Var.z0(vo9Var.a);
        }
    }

    @Override // zn9
    public final void z(vo9 vo9Var) {
        int b = vo9Var.b();
        bi2 bi2Var = this.e;
        if (b != bi2Var.z0 || bi2Var.getParentActivity() == null) {
            return;
        }
        cn.x1(bi2Var.getParentActivity().getCurrentFocus());
    }
}

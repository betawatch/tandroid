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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class se2 extends sb9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ te2 e;

    public se2(te2 te2Var, Context context) {
        this.e = te2Var;
        if (te2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        TLRPC.Chat chat;
        int i = yc9Var.f;
        te2 te2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = te2Var.Q;
        int i2 = te2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = te2Var.O;
        if (!te2Var.x.creator || ((i2 != 0 && (i2 != 2 || !te2Var.L)) || i != 4 || yc9Var.b() != te2Var.f0)) {
            if (!te2Var.J) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = yc9Var.b();
                if (b == te2Var.X) {
                    if (!tL_chatAdminRights.add_admins && ((chat = te2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !te2Var.L) {
                        return false;
                    }
                    if (b == te2Var.Y) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !te2Var.F) {
                            return false;
                        }
                    } else {
                        if (b == te2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == te2Var.a0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == te2Var.b0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == te2Var.c0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == te2Var.d0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == te2Var.L0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == te2Var.e0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == te2Var.f0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == te2Var.g0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == te2Var.h0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == te2Var.i0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == te2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == te2Var.n0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == te2Var.V0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == te2Var.W0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == te2Var.X0) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == te2Var.o0) {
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

    @Override // bc9
    public final int b() {
        return this.e.W;
    }

    @Override // bc9
    public final long c(int i) {
        te2 te2Var = this.e;
        if (te2Var.E != 2) {
            return -1L;
        }
        if (i == te2Var.X) {
            return 1L;
        }
        if (i == te2Var.Y) {
            return 2L;
        }
        if (i == te2Var.Z) {
            return 3L;
        }
        if (i == te2Var.c0) {
            return 4L;
        }
        if (i == te2Var.d0) {
            return 5L;
        }
        if (i == te2Var.e0) {
            return 6L;
        }
        if (i == te2Var.f0) {
            return 7L;
        }
        if (i == te2Var.g0) {
            return 8L;
        }
        if (i == te2Var.h0) {
            return 9L;
        }
        if (i == te2Var.i0) {
            return 10L;
        }
        if (i == te2Var.p0) {
            return 11L;
        }
        if (i == te2Var.q0) {
            return 12L;
        }
        if (i == te2Var.r0) {
            return 13L;
        }
        if (i == te2Var.s0) {
            return 14L;
        }
        if (i == te2Var.t0) {
            return 15L;
        }
        if (i == te2Var.u0) {
            return 16L;
        }
        if (i == te2Var.v0) {
            return 17L;
        }
        if (i == te2Var.w0) {
            return 18L;
        }
        if (i == te2Var.x0) {
            return 19L;
        }
        if (i == te2Var.z0) {
            return 20L;
        }
        if (i == te2Var.C0) {
            return 21L;
        }
        if (i == te2Var.I0) {
            return 22L;
        }
        if (i == te2Var.J0) {
            return 23L;
        }
        if (i == te2Var.K0) {
            return 24L;
        }
        if (i == te2Var.L0) {
            return 25L;
        }
        if (i == te2Var.M0) {
            return 26L;
        }
        if (i == te2Var.N0) {
            return 27L;
        }
        if (i == te2Var.y0) {
            return 28L;
        }
        if (i == te2Var.n0) {
            return 29L;
        }
        if (i == te2Var.D0) {
            return 30L;
        }
        if (i == te2Var.F0) {
            return 31L;
        }
        if (i == te2Var.E0) {
            return 32L;
        }
        if (i == te2Var.G0) {
            return 33L;
        }
        if (i == te2Var.H0) {
            return 34L;
        }
        if (i == te2Var.A0) {
            return 35L;
        }
        if (i == te2Var.O0) {
            return 36L;
        }
        if (i == te2Var.Q0) {
            return 37L;
        }
        if (i == te2Var.R0) {
            return 38L;
        }
        if (i == te2Var.S0) {
            return 39L;
        }
        if (i == te2Var.T0) {
            return 40L;
        }
        if (i == te2Var.V0) {
            return 41L;
        }
        if (i == te2Var.W0) {
            return 42L;
        }
        if (i == te2Var.X0) {
            return 43L;
        }
        if (i == te2Var.a0) {
            return 44L;
        }
        if (i == te2Var.j0) {
            return 45L;
        }
        if (i == te2Var.k0) {
            return 46L;
        }
        if (i == te2Var.l0) {
            return 47L;
        }
        if (i == te2Var.m0) {
            return 48L;
        }
        if (i == te2Var.o0) {
            return 49L;
        }
        return i == te2Var.b0 ? 50L : 0L;
    }

    @Override // bc9
    public final int d(int i) {
        te2 te2Var = this.e;
        if (i == te2Var.I0 || i == te2Var.K0 || i == te2Var.J0 || i == te2Var.C0 || i == te2Var.D0 || i == te2Var.F0 || i == te2Var.E0 || i == te2Var.H0 || i == te2Var.G0 || i == te2Var.k0 || i == te2Var.Q0 || i == te2Var.R0 || i == te2Var.S0 || i == te2Var.V0 || i == te2Var.W0 || i == te2Var.X0) {
            return 10;
        }
        if (i == te2Var.A0 || i == te2Var.O0 || i == te2Var.T0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == te2Var.p0 || i == te2Var.r0 || i == te2Var.M0 || i == te2Var.t0) {
            return 5;
        }
        if (i == 2 || i == te2Var.v0) {
            return 3;
        }
        if (i == te2Var.Y || i == te2Var.Z || i == te2Var.a0 || i == te2Var.c0 || i == te2Var.d0 || i == te2Var.e0 || i == te2Var.g0 || i == te2Var.h0 || i == te2Var.i0 || i == te2Var.j0 || i == te2Var.z0 || i == te2Var.f0 || i == te2Var.L0 || i == te2Var.X || i == te2Var.n0 || i == te2Var.l0 || i == te2Var.o0 || i == te2Var.b0) {
            return 4;
        }
        if (i == te2Var.s0 || i == te2Var.x0 || i == te2Var.m0) {
            return 1;
        }
        if (i == te2Var.N0) {
            return 6;
        }
        if (i == te2Var.w0) {
            return 11;
        }
        return i == te2Var.y0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        int i2;
        boolean z;
        te2 te2Var = this.e;
        boolean z2 = te2Var.V;
        boolean z3 = te2Var.G;
        boolean z4 = te2Var.F;
        TLRPC.User user = te2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = te2Var.O;
        int i3 = te2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = te2Var.N;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = te2Var.Q;
        int i4 = yc9Var.f;
        View view = yc9Var.a;
        switch (i4) {
            case 0:
                ((xfc) view).a(i3 == 2 ? ve6.L0(2131753141) : null, user);
                break;
            case 1:
                lqb lqbVar = (lqb) view;
                if (i != te2Var.m0) {
                    if (i != te2Var.s0) {
                        if (i == te2Var.x0) {
                            lqbVar.setText(i3 == 0 ? ve6.Z(2131751263, (ogc.D(user) && te2Var.x.creator) ? ve6.L0(2131752389) : ve6.L0(2131752487)) : ve6.Z(2131751233, ogc.r(user)));
                            break;
                        }
                    } else {
                        lqbVar.setText(ve6.L0(2131751282));
                        break;
                    }
                } else {
                    lqbVar.setText(ve6.L0(2131751266));
                    break;
                }
                break;
            case 2:
                trb trbVar = (trb) view;
                if (i != te2Var.q0) {
                    if (i == te2Var.u0) {
                        TextView textView = trbVar.getTextView();
                        int i5 = ctb.G6;
                        aub.X(textView, i5, null);
                        trbVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            trbVar.b(ve6.L0(2131751272), false);
                            break;
                        } else {
                            trbVar.b(ve6.L0(2131751279), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = trbVar.getTextView();
                    int i6 = ctb.p7;
                    aub.X(textView2, i6, null);
                    trbVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            trbVar.b(ve6.L0(2131743371), false);
                            break;
                        }
                    } else {
                        trbVar.b(ve6.L0(2131751262), false);
                        break;
                    }
                }
                break;
            case 3:
                mi5 mi5Var = (mi5) view;
                if (i != 2) {
                    if (i == te2Var.v0) {
                        mi5Var.setText(ve6.L0(2131751264));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            mi5Var.setText(ve6.L0(2131743370));
                            break;
                        }
                    } else {
                        mi5Var.setText(ve6.L0(2131751246));
                        break;
                    }
                } else {
                    mi5Var.setText(ve6.L0(2131752962));
                    break;
                }
                break;
            case 4:
            case 9:
                final ypb ypbVar = (ypb) view;
                boolean z5 = i3 != 2 || te2Var.L;
                TLRPC.Chat chat = te2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == te2Var.A0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = te2Var.P;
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
                    ypbVar.d(ve6.M0(2131743337, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    ypbVar.a(new Runnable(this) { // from class: re2
                        public final /* synthetic */ se2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            ypb ypbVar2 = ypbVar;
                            se2 se2Var = this.b;
                            switch (b2) {
                                case 0:
                                    te2 te2Var2 = se2Var.e;
                                    if (ypbVar2.isEnabled()) {
                                        if (!te2Var2.a0()) {
                                            boolean z7 = ypbVar2.d.h;
                                            ypbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = te2Var2.P;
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
                                            gl.W3(te2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(te2Var2.getParentActivity());
                                            String M0 = ve6.M0(2131743366, null);
                                            hd hdVar = alertDialog$Builder.a;
                                            hdVar.S = M0;
                                            hdVar.U = ve6.M0(2131743364, null);
                                            alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                                            hdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (ypbVar2.isEnabled()) {
                                        boolean z8 = ypbVar2.d.h;
                                        ypbVar2.setChecked(z8);
                                        te2 te2Var3 = se2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = te2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        gl.W3(te2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (ypbVar2.isEnabled()) {
                                        boolean z10 = ypbVar2.d.h;
                                        ypbVar2.setChecked(z10);
                                        te2 te2Var4 = se2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = te2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        gl.W3(te2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, pp1.n(i7, "/10"), !te2Var.B0);
                    ypbVar.setIcon(te2Var.a0() ? R.drawable.permission_locked : 0);
                } else if (i == te2Var.O0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    ypbVar.d(ve6.M0(2131752346, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    ypbVar.a(new Runnable(this) { // from class: re2
                        public final /* synthetic */ se2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            ypb ypbVar2 = ypbVar;
                            se2 se2Var = this.b;
                            switch (b22) {
                                case 0:
                                    te2 te2Var2 = se2Var.e;
                                    if (ypbVar2.isEnabled()) {
                                        if (!te2Var2.a0()) {
                                            boolean z7 = ypbVar2.d.h;
                                            ypbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = te2Var2.P;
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
                                            gl.W3(te2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(te2Var2.getParentActivity());
                                            String M0 = ve6.M0(2131743366, null);
                                            hd hdVar = alertDialog$Builder.a;
                                            hdVar.S = M0;
                                            hdVar.U = ve6.M0(2131743364, null);
                                            alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                                            hdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (ypbVar2.isEnabled()) {
                                        boolean z8 = ypbVar2.d.h;
                                        ypbVar2.setChecked(z8);
                                        te2 te2Var3 = se2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = te2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        gl.W3(te2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (ypbVar2.isEnabled()) {
                                        boolean z10 = ypbVar2.d.h;
                                        ypbVar2.setChecked(z10);
                                        te2 te2Var4 = se2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = te2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        gl.W3(te2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, pp1.n(i9, "/3"), !te2Var.P0);
                } else if (i == te2Var.T0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    ypbVar.d(ve6.L0(2131752345), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    ypbVar.a(new Runnable(this) { // from class: re2
                        public final /* synthetic */ se2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            ypb ypbVar2 = ypbVar;
                            se2 se2Var = this.b;
                            switch (b22) {
                                case 0:
                                    te2 te2Var2 = se2Var.e;
                                    if (ypbVar2.isEnabled()) {
                                        if (!te2Var2.a0()) {
                                            boolean z7 = ypbVar2.d.h;
                                            ypbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = te2Var2.P;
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
                                            gl.W3(te2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(te2Var2.getParentActivity());
                                            String M0 = ve6.M0(2131743366, null);
                                            hd hdVar = alertDialog$Builder.a;
                                            hdVar.S = M0;
                                            hdVar.U = ve6.M0(2131743364, null);
                                            alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                                            hdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (ypbVar2.isEnabled()) {
                                        boolean z8 = ypbVar2.d.h;
                                        ypbVar2.setChecked(z8);
                                        te2 te2Var3 = se2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = te2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        gl.W3(te2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (ypbVar2.isEnabled()) {
                                        boolean z10 = ypbVar2.d.h;
                                        ypbVar2.setChecked(z10);
                                        te2 te2Var4 = se2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = te2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        gl.W3(te2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, pp1.n(i11, "/3"), !te2Var.U0);
                } else if (i == te2Var.X) {
                    ypbVar.c(ve6.L0(2131748442), te2Var.L, true);
                    ypbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == te2Var.Y) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            ypbVar.c(ve6.L0(2131751924), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            ypbVar.c(ve6.L0(2131751281), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            ypbVar.c(ve6.L0(2131751280), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            ypbVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == te2Var.z0) {
                            ypbVar.setEnabled((te2Var.P.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        ypbVar.c(ve6.L0(z3 ? 2131751924 : 2131743363), (te2Var.P.change_info || tL_chatBannedRights.change_info) ? false : true, te2Var.n0 != -1);
                        ypbVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == te2Var.Z) {
                    ypbVar.c(ve6.L0(2131751269), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        ypbVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == te2Var.b0) {
                    if (ogc.v(user)) {
                        ypbVar.c(ve6.L0(z4 ? 2131751284 : 2131751283), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        ypbVar.c(ve6.L0(2131751247), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        ypbVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == te2Var.a0) {
                    ypbVar.c(ve6.L0(2131751271), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        ypbVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == te2Var.c0) {
                    ypbVar.c(ve6.L0(2131751276), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        ypbVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == te2Var.d0) {
                    if (z4) {
                        ypbVar.c(ve6.L0(2131751278), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        ypbVar.c(ve6.L0(2131751273), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        ypbVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == te2Var.e0) {
                    ypbVar.c(ve6.L0(2131751288), z5 && tL_chatAdminRights2.add_admins, (te2Var.g0 != -1 && z4) || te2Var.f0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        ypbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == te2Var.f0) {
                    ypbVar.c(ve6.L0(2131751260), z5 && tL_chatAdminRights2.anonymous, te2Var.n0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        ypbVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == te2Var.l0) {
                    String L0 = ve6.L0(2131751267);
                    TLRPC.ChatFull chatFull = te2Var.y;
                    if (chatFull != null && user != null) {
                        if ((te2Var.r ? te2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            ypbVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                ypbVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    ypbVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == te2Var.g0) {
                    ypbVar.c(ve6.L0(z3 ? 2131751925 : 2131751285), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        ypbVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == te2Var.o0) {
                    ypbVar.c(ve6.L0(2131751923), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        ypbVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == te2Var.L0) {
                    ypbVar.c(ve6.L0(2131744550), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        ypbVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == te2Var.n0) {
                    if (i3 == 0) {
                        ypbVar.c(ve6.L0(2131748438), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        ypbVar.c(ve6.L0(2131751657), (te2Var.P.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        ypbVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            ypbVar.c(ve6.L0(2131748438), z5 && tL_chatAdminRights2.manage_topics, z2);
                            ypbVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == te2Var.h0) {
                    if (i3 == 0) {
                        if (ae2.P(3, chat)) {
                            ypbVar.c(ve6.L0(2131751287), tL_chatAdminRights2.invite_users, true);
                        } else {
                            ypbVar.c(ve6.L0(2131751286), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        ypbVar.c(ve6.L0(2131743358), (te2Var.P.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        ypbVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            ypbVar.c(ve6.L0(2131751286), z5 && tL_chatAdminRights2.invite_users, true);
                            ypbVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == te2Var.i0) {
                    if (i3 == 0 || i3 == 2) {
                        ypbVar.c(ve6.L0(2131751270), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            ypbVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        ypbVar.c(ve6.L0(2131743339), (te2Var.P.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        ypbVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == te2Var.j0) {
                    if (i3 == 0 || i3 == 2) {
                        ypbVar.c(ve6.L0(2131751274), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            ypbVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        ypbVar.c(ve6.L0(2131743360), (te2Var.P.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        ypbVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == te2Var.z0) {
                    ypbVar.c(ve6.L0(2131743338), (te2Var.P.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    ypbVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                oha ohaVar = (oha) view;
                if (i3 != 2 || (i != te2Var.p0 && i != te2Var.x0)) {
                    ohaVar.setAlpha(1.0f);
                    break;
                } else {
                    ohaVar.setAlpha(te2Var.K);
                    break;
                }
                break;
            case 6:
                fqb fqbVar = (fqb) view;
                if (i == te2Var.N0) {
                    int i12 = te2Var.P.until_date;
                    fqbVar.c(ve6.M0(2131743361, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? ve6.M0(2131743331, null) : ve6.v(te2Var.P.until_date), false);
                    break;
                }
                break;
            case 7:
                om8 om8Var = (om8) view;
                String M0 = (ogc.D(user) && te2Var.x.creator) ? ve6.M0(2131752389, null) : ve6.M0(2131752487, null);
                this.d = true;
                om8Var.getTextView().setEnabled(te2Var.J || te2Var.x.creator);
                om8Var.getTextView().setSingleLine(true);
                om8Var.getTextView().setImeOptions(6);
                om8Var.o(te2Var.T, M0, false);
                this.d = false;
                break;
            case 10:
                vh2 vh2Var = (vh2) view;
                boolean z7 = vh2Var.getTag() != null && ((Integer) vh2Var.getTag()).intValue() == i;
                vh2Var.setTag(Integer.valueOf(i));
                if (i != te2Var.I0) {
                    if (i != te2Var.K0) {
                        if (i != te2Var.J0) {
                            if (i != te2Var.C0) {
                                if (i != te2Var.D0) {
                                    if (i != te2Var.k0) {
                                        if (i != te2Var.E0) {
                                            if (i != te2Var.F0) {
                                                if (i != te2Var.G0) {
                                                    if (i != te2Var.H0) {
                                                        if (i != te2Var.Q0) {
                                                            if (i != te2Var.R0) {
                                                                if (i != te2Var.S0) {
                                                                    if (i != te2Var.V0) {
                                                                        if (i != te2Var.W0) {
                                                                            if (i == te2Var.X0) {
                                                                                vh2Var.e(ve6.M0(2131751277, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            vh2Var.e(ve6.M0(2131751275, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        vh2Var.e(ve6.M0(2131751268, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    vh2Var.e(ve6.M0(2131751278, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                vh2Var.e(ve6.M0(2131751276, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            vh2Var.e(ve6.M0(2131751269, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        vh2Var.e(ve6.M0(2131745326, null), "", (te2Var.P.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        vh2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    vh2Var.e(ve6.M0(2131745323, null), "", (te2Var.P.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    vh2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                vh2Var.e(ve6.M0(2131745329, null), "", (te2Var.P.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                vh2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            vh2Var.e(ve6.M0(2131745328, null), "", (te2Var.P.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            vh2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        vh2Var.e(ve6.M0(2131743334, null), "", (te2Var.P.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        vh2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    vh2Var.e(ve6.M0(2131745324, null), "", (te2Var.P.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    vh2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                vh2Var.e(ve6.M0(2131745327, null), "", (te2Var.P.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                vh2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            vh2Var.e(ve6.M0(2131745322, null), "", (te2Var.P.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            vh2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = ve6.M0(2131743359, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = te2Var.P;
                        vh2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        vh2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    vh2Var.e(ve6.M0(2131745325, null), "", (te2Var.P.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    vh2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((vob) view).a(te2Var.w, te2Var.T, i3 == 0, false, new wf2(this, (byte) 22));
                break;
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View xfcVar;
        View mi5Var;
        int i2;
        ysb ysbVar;
        Context context = this.c;
        te2 te2Var = this.e;
        switch (i) {
            case 0:
                xfcVar = new xfc(context, null);
                aub.h(ctb.d6, null, xfcVar);
                break;
            case 1:
                xfcVar = new lqb(context);
                break;
            case 2:
            default:
                xfcVar = new trb(context);
                aub.h(ctb.d6, null, xfcVar);
                break;
            case 3:
                mi5Var = new mi5(this.c, ctb.L6, 21, 15, true, null);
                aub.h(ctb.d6, null, mi5Var);
                xfcVar = mi5Var;
                break;
            case 4:
            case 9:
                xfcVar = new ypb(context);
                aub.h(ctb.d6, null, xfcVar);
                break;
            case 5:
                xfcVar = new oha(context, (mm9) null);
                break;
            case 6:
                xfcVar = new fqb(null, context, false);
                aub.h(ctb.d6, null, xfcVar);
                break;
            case 7:
                om8 om8Var = new om8(context, 0, null, null);
                aub.h(ctb.d6, null, om8Var);
                om8Var.c(new b7(this, (byte) 12));
                xfcVar = om8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                te2Var.d = frameLayout;
                int i3 = ctb.a7;
                aub.h(i3, null, frameLayout);
                te2Var.e = new FrameLayout(context);
                hn hnVar = new hn(context, true, false, false);
                te2Var.f = hnVar;
                hnVar.setTypeface(gl.o());
                te2Var.f.setTextColor(-1);
                te2Var.f.setTextSize(gl.M(14.0f));
                te2Var.f.setGravity(17);
                hn hnVar2 = te2Var.f;
                StringBuilder sb = new StringBuilder(ve6.M0(2131754452, null));
                sb.append(" ");
                sb.append(ve6.M0(te2Var.L ? 2131754451 : 2131754450, null));
                hnVar2.setText(sb.toString());
                te2Var.e.addView(te2Var.f, uxe.e(-2, -2, 17));
                te2Var.e.setBackground(usb.f(ctb.Fi, 4.0f));
                te2Var.e.setOnClickListener(new f91(this, (byte) 14));
                te2Var.d.addView(te2Var.e, uxe.d(-1, 48.0f, nr7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                te2Var.d.setLayoutParams(new kc9(-1, -2));
                View view = new View(context);
                aub.h(i3, null, view);
                te2Var.d.setClipChildren(false);
                te2Var.d.setClipToPadding(false);
                te2Var.d.addView(view, uxe.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                xfcVar = te2Var.d;
                break;
            case 10:
                vh2 vh2Var = new vh2(this.c, 4, 21, false, te2Var.getResourceProvider());
                vh2Var.setPad(1);
                vh2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                vh2Var.getCheckBoxRound().b(ctb.V6, ctb.g7, ctb.k7);
                vh2Var.setEnabled(true);
                aub.h(ctb.d6, null, vh2Var);
                xfcVar = vh2Var;
                break;
            case 11:
                i2 = ((e) te2Var).currentAccount;
                long j = -te2Var.s;
                ysbVar = ((e) te2Var).resourceProvider;
                mi5Var = new vob(i2, j, ysbVar, this.c);
                xfcVar = mi5Var;
                break;
        }
        return new db9(xfcVar);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        int b = yc9Var.b();
        te2 te2Var = this.e;
        if (b == te2Var.v0) {
            te2Var.q0(yc9Var.a);
        }
    }

    @Override // bc9
    public final void z(yc9 yc9Var) {
        int b = yc9Var.b();
        te2 te2Var = this.e;
        if (b != te2Var.w0 || te2Var.getParentActivity() == null) {
            return;
        }
        gl.u1(te2Var.getParentActivity().getCurrentFocus());
    }
}

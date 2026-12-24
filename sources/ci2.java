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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ci2 extends to9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ di2 e;

    public ci2(di2 di2Var, Context context) {
        this.e = di2Var;
        if (di2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        TLRPC.Chat chat;
        int i = vp9Var.f;
        di2 di2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = di2Var.T;
        int i2 = di2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = di2Var.R;
        if (!di2Var.x.creator || ((i2 != 0 && (i2 != 2 || !di2Var.O)) || i != 4 || vp9Var.b() != di2Var.i0)) {
            if (!di2Var.M) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = vp9Var.b();
                if (b == di2Var.a0) {
                    if (!tL_chatAdminRights.add_admins && ((chat = di2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !di2Var.O) {
                        return false;
                    }
                    if (b == di2Var.b0) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !di2Var.I) {
                            return false;
                        }
                    } else {
                        if (b == di2Var.c0) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == di2Var.d0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == di2Var.e0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == di2Var.f0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == di2Var.g0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == di2Var.O0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == di2Var.h0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == di2Var.i0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == di2Var.j0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == di2Var.k0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == di2Var.l0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == di2Var.m0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == di2Var.q0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == di2Var.Y0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == di2Var.Z0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == di2Var.a1) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == di2Var.r0) {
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

    @Override // zo9
    public final int b() {
        return this.e.Z;
    }

    @Override // zo9
    public final long c(int i) {
        di2 di2Var = this.e;
        if (di2Var.H != 2) {
            return -1L;
        }
        if (i == di2Var.a0) {
            return 1L;
        }
        if (i == di2Var.b0) {
            return 2L;
        }
        if (i == di2Var.c0) {
            return 3L;
        }
        if (i == di2Var.f0) {
            return 4L;
        }
        if (i == di2Var.g0) {
            return 5L;
        }
        if (i == di2Var.h0) {
            return 6L;
        }
        if (i == di2Var.i0) {
            return 7L;
        }
        if (i == di2Var.j0) {
            return 8L;
        }
        if (i == di2Var.k0) {
            return 9L;
        }
        if (i == di2Var.l0) {
            return 10L;
        }
        if (i == di2Var.s0) {
            return 11L;
        }
        if (i == di2Var.t0) {
            return 12L;
        }
        if (i == di2Var.u0) {
            return 13L;
        }
        if (i == di2Var.v0) {
            return 14L;
        }
        if (i == di2Var.w0) {
            return 15L;
        }
        if (i == di2Var.x0) {
            return 16L;
        }
        if (i == di2Var.y0) {
            return 17L;
        }
        if (i == di2Var.z0) {
            return 18L;
        }
        if (i == di2Var.A0) {
            return 19L;
        }
        if (i == di2Var.C0) {
            return 20L;
        }
        if (i == di2Var.F0) {
            return 21L;
        }
        if (i == di2Var.L0) {
            return 22L;
        }
        if (i == di2Var.M0) {
            return 23L;
        }
        if (i == di2Var.N0) {
            return 24L;
        }
        if (i == di2Var.O0) {
            return 25L;
        }
        if (i == di2Var.P0) {
            return 26L;
        }
        if (i == di2Var.Q0) {
            return 27L;
        }
        if (i == di2Var.B0) {
            return 28L;
        }
        if (i == di2Var.q0) {
            return 29L;
        }
        if (i == di2Var.G0) {
            return 30L;
        }
        if (i == di2Var.I0) {
            return 31L;
        }
        if (i == di2Var.H0) {
            return 32L;
        }
        if (i == di2Var.J0) {
            return 33L;
        }
        if (i == di2Var.K0) {
            return 34L;
        }
        if (i == di2Var.D0) {
            return 35L;
        }
        if (i == di2Var.R0) {
            return 36L;
        }
        if (i == di2Var.T0) {
            return 37L;
        }
        if (i == di2Var.U0) {
            return 38L;
        }
        if (i == di2Var.V0) {
            return 39L;
        }
        if (i == di2Var.W0) {
            return 40L;
        }
        if (i == di2Var.Y0) {
            return 41L;
        }
        if (i == di2Var.Z0) {
            return 42L;
        }
        if (i == di2Var.a1) {
            return 43L;
        }
        if (i == di2Var.d0) {
            return 44L;
        }
        if (i == di2Var.m0) {
            return 45L;
        }
        if (i == di2Var.n0) {
            return 46L;
        }
        if (i == di2Var.o0) {
            return 47L;
        }
        if (i == di2Var.p0) {
            return 48L;
        }
        if (i == di2Var.r0) {
            return 49L;
        }
        return i == di2Var.e0 ? 50L : 0L;
    }

    @Override // zo9
    public final int d(int i) {
        di2 di2Var = this.e;
        if (i == di2Var.L0 || i == di2Var.N0 || i == di2Var.M0 || i == di2Var.F0 || i == di2Var.G0 || i == di2Var.I0 || i == di2Var.H0 || i == di2Var.K0 || i == di2Var.J0 || i == di2Var.n0 || i == di2Var.T0 || i == di2Var.U0 || i == di2Var.V0 || i == di2Var.Y0 || i == di2Var.Z0 || i == di2Var.a1) {
            return 10;
        }
        if (i == di2Var.D0 || i == di2Var.R0 || i == di2Var.W0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == di2Var.s0 || i == di2Var.u0 || i == di2Var.P0 || i == di2Var.w0) {
            return 5;
        }
        if (i == 2 || i == di2Var.y0) {
            return 3;
        }
        if (i == di2Var.b0 || i == di2Var.c0 || i == di2Var.d0 || i == di2Var.f0 || i == di2Var.g0 || i == di2Var.h0 || i == di2Var.j0 || i == di2Var.k0 || i == di2Var.l0 || i == di2Var.m0 || i == di2Var.C0 || i == di2Var.i0 || i == di2Var.O0 || i == di2Var.a0 || i == di2Var.q0 || i == di2Var.o0 || i == di2Var.r0 || i == di2Var.e0) {
            return 4;
        }
        if (i == di2Var.v0 || i == di2Var.A0 || i == di2Var.p0) {
            return 1;
        }
        if (i == di2Var.Q0) {
            return 6;
        }
        if (i == di2Var.z0) {
            return 11;
        }
        return i == di2Var.B0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        int i2;
        boolean z;
        di2 di2Var = this.e;
        boolean z2 = di2Var.Y;
        boolean z3 = di2Var.J;
        boolean z4 = di2Var.I;
        TLRPC.User user = di2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = di2Var.R;
        int i3 = di2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = di2Var.Q;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = di2Var.T;
        int i4 = vp9Var.f;
        View view = vp9Var.a;
        switch (i4) {
            case 0:
                ((dwc) view).a(i3 == 2 ? xo6.L0(2131753111) : null, user);
                break;
            case 1:
                s5c s5cVar = (s5c) view;
                if (i != di2Var.p0) {
                    if (i != di2Var.v0) {
                        if (i == di2Var.A0) {
                            s5cVar.setText(i3 == 0 ? xo6.Z(2131751229, (uwc.D(user) && di2Var.x.creator) ? xo6.L0(2131752356) : xo6.L0(2131752457)) : xo6.Z(2131751199, uwc.r(user)));
                            break;
                        }
                    } else {
                        s5cVar.setText(xo6.L0(2131751248));
                        break;
                    }
                } else {
                    s5cVar.setText(xo6.L0(2131751232));
                    break;
                }
                break;
            case 2:
                b7c b7cVar = (b7c) view;
                if (i != di2Var.t0) {
                    if (i == di2Var.x0) {
                        TextView textView = b7cVar.getTextView();
                        int i5 = l8c.A6;
                        n9c.X(textView, i5, null);
                        b7cVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            b7cVar.b(xo6.L0(2131751238), false);
                            break;
                        } else {
                            b7cVar.b(xo6.L0(2131751245), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = b7cVar.getTextView();
                    int i6 = l8c.j7;
                    n9c.X(textView2, i6, null);
                    b7cVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            b7cVar.b(xo6.L0(2131743170), false);
                            break;
                        }
                    } else {
                        b7cVar.b(xo6.L0(2131751228), false);
                        break;
                    }
                }
                break;
            case 3:
                xr5 xr5Var = (xr5) view;
                if (i != 2) {
                    if (i == di2Var.y0) {
                        xr5Var.setText(xo6.L0(2131751230));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            xr5Var.setText(xo6.L0(2131743169));
                            break;
                        }
                    } else {
                        xr5Var.setText(xo6.L0(2131751212));
                        break;
                    }
                } else {
                    xr5Var.setText(xo6.L0(2131752932));
                    break;
                }
                break;
            case 4:
            case 9:
                final f5c f5cVar = (f5c) view;
                boolean z5 = i3 != 2 || di2Var.O;
                TLRPC.Chat chat = di2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == di2Var.D0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = di2Var.S;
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
                    f5cVar.d(xo6.M0(2131743136, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    f5cVar.a(new Runnable(this) { // from class: bi2
                        public final /* synthetic */ ci2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            f5c f5cVar2 = f5cVar;
                            ci2 ci2Var = this.b;
                            switch (b2) {
                                case 0:
                                    di2 di2Var2 = ci2Var.e;
                                    if (f5cVar2.isEnabled()) {
                                        if (!di2Var2.i0()) {
                                            boolean z7 = f5cVar2.d.h;
                                            f5cVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = di2Var2.S;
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
                                            cn.Z3(di2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(di2Var2.getParentActivity());
                                            String M0 = xo6.M0(2131743165, null);
                                            ef efVar = alertDialog$Builder.a;
                                            efVar.V = M0;
                                            efVar.X = xo6.M0(2131743163, null);
                                            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                            efVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (f5cVar2.isEnabled()) {
                                        boolean z8 = f5cVar2.d.h;
                                        f5cVar2.setChecked(z8);
                                        di2 di2Var3 = ci2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = di2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        cn.Z3(di2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (f5cVar2.isEnabled()) {
                                        boolean z10 = f5cVar2.d.h;
                                        f5cVar2.setChecked(z10);
                                        di2 di2Var4 = ci2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = di2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        cn.Z3(di2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ds1.o(i7, "/10"), !di2Var.E0);
                    f5cVar.setIcon(di2Var.i0() ? R.drawable.permission_locked : 0);
                } else if (i == di2Var.R0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    f5cVar.d(xo6.M0(2131752313, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    f5cVar.a(new Runnable(this) { // from class: bi2
                        public final /* synthetic */ ci2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            f5c f5cVar2 = f5cVar;
                            ci2 ci2Var = this.b;
                            switch (b22) {
                                case 0:
                                    di2 di2Var2 = ci2Var.e;
                                    if (f5cVar2.isEnabled()) {
                                        if (!di2Var2.i0()) {
                                            boolean z7 = f5cVar2.d.h;
                                            f5cVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = di2Var2.S;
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
                                            cn.Z3(di2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(di2Var2.getParentActivity());
                                            String M0 = xo6.M0(2131743165, null);
                                            ef efVar = alertDialog$Builder.a;
                                            efVar.V = M0;
                                            efVar.X = xo6.M0(2131743163, null);
                                            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                            efVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (f5cVar2.isEnabled()) {
                                        boolean z8 = f5cVar2.d.h;
                                        f5cVar2.setChecked(z8);
                                        di2 di2Var3 = ci2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = di2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        cn.Z3(di2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (f5cVar2.isEnabled()) {
                                        boolean z10 = f5cVar2.d.h;
                                        f5cVar2.setChecked(z10);
                                        di2 di2Var4 = ci2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = di2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        cn.Z3(di2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ds1.o(i9, "/3"), !di2Var.S0);
                } else if (i == di2Var.W0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    f5cVar.d(xo6.L0(2131752312), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    f5cVar.a(new Runnable(this) { // from class: bi2
                        public final /* synthetic */ ci2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            f5c f5cVar2 = f5cVar;
                            ci2 ci2Var = this.b;
                            switch (b22) {
                                case 0:
                                    di2 di2Var2 = ci2Var.e;
                                    if (f5cVar2.isEnabled()) {
                                        if (!di2Var2.i0()) {
                                            boolean z7 = f5cVar2.d.h;
                                            f5cVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = di2Var2.S;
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
                                            cn.Z3(di2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(di2Var2.getParentActivity());
                                            String M0 = xo6.M0(2131743165, null);
                                            ef efVar = alertDialog$Builder.a;
                                            efVar.V = M0;
                                            efVar.X = xo6.M0(2131743163, null);
                                            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                            efVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (f5cVar2.isEnabled()) {
                                        boolean z8 = f5cVar2.d.h;
                                        f5cVar2.setChecked(z8);
                                        di2 di2Var3 = ci2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = di2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        cn.Z3(di2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (f5cVar2.isEnabled()) {
                                        boolean z10 = f5cVar2.d.h;
                                        f5cVar2.setChecked(z10);
                                        di2 di2Var4 = ci2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = di2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        cn.Z3(di2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ds1.o(i11, "/3"), !di2Var.X0);
                } else if (i == di2Var.a0) {
                    f5cVar.c(xo6.L0(2131748332), di2Var.O, true);
                    f5cVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == di2Var.b0) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            f5cVar.c(xo6.L0(2131751890), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            f5cVar.c(xo6.L0(2131751247), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            f5cVar.c(xo6.L0(2131751246), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            f5cVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == di2Var.C0) {
                            f5cVar.setEnabled((di2Var.S.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        f5cVar.c(xo6.L0(z3 ? 2131751890 : 2131743162), (di2Var.S.change_info || tL_chatBannedRights.change_info) ? false : true, di2Var.q0 != -1);
                        f5cVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == di2Var.c0) {
                    f5cVar.c(xo6.L0(2131751235), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        f5cVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == di2Var.e0) {
                    if (uwc.v(user)) {
                        f5cVar.c(xo6.L0(z4 ? 2131751250 : 2131751249), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        f5cVar.c(xo6.L0(2131751213), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        f5cVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == di2Var.d0) {
                    f5cVar.c(xo6.L0(2131751237), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        f5cVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == di2Var.f0) {
                    f5cVar.c(xo6.L0(2131751242), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        f5cVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == di2Var.g0) {
                    if (z4) {
                        f5cVar.c(xo6.L0(2131751244), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        f5cVar.c(xo6.L0(2131751239), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        f5cVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == di2Var.h0) {
                    f5cVar.c(xo6.L0(2131751254), z5 && tL_chatAdminRights2.add_admins, (di2Var.j0 != -1 && z4) || di2Var.i0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        f5cVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == di2Var.i0) {
                    f5cVar.c(xo6.L0(2131751226), z5 && tL_chatAdminRights2.anonymous, di2Var.q0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        f5cVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == di2Var.o0) {
                    String L0 = xo6.L0(2131751233);
                    TLRPC.ChatFull chatFull = di2Var.y;
                    if (chatFull != null && user != null) {
                        if ((di2Var.r ? di2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            f5cVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                f5cVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    f5cVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == di2Var.j0) {
                    f5cVar.c(xo6.L0(z3 ? 2131751891 : 2131751251), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        f5cVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == di2Var.r0) {
                    f5cVar.c(xo6.L0(2131751889), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        f5cVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == di2Var.O0) {
                    f5cVar.c(xo6.L0(2131744351), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        f5cVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == di2Var.q0) {
                    if (i3 == 0) {
                        f5cVar.c(xo6.L0(2131748328), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        f5cVar.c(xo6.L0(2131751623), (di2Var.S.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        f5cVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            f5cVar.c(xo6.L0(2131748328), z5 && tL_chatAdminRights2.manage_topics, z2);
                            f5cVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == di2Var.k0) {
                    if (i3 == 0) {
                        if (hh2.P(3, chat)) {
                            f5cVar.c(xo6.L0(2131751253), tL_chatAdminRights2.invite_users, true);
                        } else {
                            f5cVar.c(xo6.L0(2131751252), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        f5cVar.c(xo6.L0(2131743157), (di2Var.S.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        f5cVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            f5cVar.c(xo6.L0(2131751252), z5 && tL_chatAdminRights2.invite_users, true);
                            f5cVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == di2Var.l0) {
                    if (i3 == 0 || i3 == 2) {
                        f5cVar.c(xo6.L0(2131751236), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            f5cVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        f5cVar.c(xo6.L0(2131743138), (di2Var.S.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        f5cVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == di2Var.m0) {
                    if (i3 == 0 || i3 == 2) {
                        f5cVar.c(xo6.L0(2131751240), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            f5cVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        f5cVar.c(xo6.L0(2131743159), (di2Var.S.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        f5cVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == di2Var.C0) {
                    f5cVar.c(xo6.L0(2131743137), (di2Var.S.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    f5cVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                qva qvaVar = (qva) view;
                if (i3 != 2 || (i != di2Var.s0 && i != di2Var.A0)) {
                    qvaVar.setAlpha(1.0f);
                    break;
                } else {
                    qvaVar.setAlpha(di2Var.N);
                    break;
                }
                break;
            case 6:
                m5c m5cVar = (m5c) view;
                if (i == di2Var.Q0) {
                    int i12 = di2Var.S.until_date;
                    m5cVar.c(xo6.M0(2131743160, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? xo6.M0(2131743130, null) : xo6.v(di2Var.S.until_date), false);
                    break;
                }
                break;
            case 7:
                az8 az8Var = (az8) view;
                String M0 = (uwc.D(user) && di2Var.x.creator) ? xo6.M0(2131752356, null) : xo6.M0(2131752457, null);
                this.d = true;
                az8Var.getTextView().setEnabled(di2Var.M || di2Var.x.creator);
                az8Var.getTextView().setSingleLine(true);
                az8Var.getTextView().setImeOptions(6);
                az8Var.o(di2Var.W, M0, false);
                this.d = false;
                break;
            case 10:
                jl2 jl2Var = (jl2) view;
                boolean z7 = jl2Var.getTag() != null && ((Integer) jl2Var.getTag()).intValue() == i;
                jl2Var.setTag(Integer.valueOf(i));
                if (i != di2Var.L0) {
                    if (i != di2Var.N0) {
                        if (i != di2Var.M0) {
                            if (i != di2Var.F0) {
                                if (i != di2Var.G0) {
                                    if (i != di2Var.n0) {
                                        if (i != di2Var.H0) {
                                            if (i != di2Var.I0) {
                                                if (i != di2Var.J0) {
                                                    if (i != di2Var.K0) {
                                                        if (i != di2Var.T0) {
                                                            if (i != di2Var.U0) {
                                                                if (i != di2Var.V0) {
                                                                    if (i != di2Var.Y0) {
                                                                        if (i != di2Var.Z0) {
                                                                            if (i == di2Var.a1) {
                                                                                jl2Var.e(xo6.M0(2131751243, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            jl2Var.e(xo6.M0(2131751241, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        jl2Var.e(xo6.M0(2131751234, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    jl2Var.e(xo6.M0(2131751244, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                jl2Var.e(xo6.M0(2131751242, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            jl2Var.e(xo6.M0(2131751235, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        jl2Var.e(xo6.M0(2131745159, null), "", (di2Var.S.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        jl2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    jl2Var.e(xo6.M0(2131745156, null), "", (di2Var.S.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    jl2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                jl2Var.e(xo6.M0(2131745162, null), "", (di2Var.S.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                jl2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            jl2Var.e(xo6.M0(2131745161, null), "", (di2Var.S.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            jl2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        jl2Var.e(xo6.M0(2131743133, null), "", (di2Var.S.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        jl2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    jl2Var.e(xo6.M0(2131745157, null), "", (di2Var.S.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    jl2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                jl2Var.e(xo6.M0(2131745160, null), "", (di2Var.S.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                jl2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            jl2Var.e(xo6.M0(2131745155, null), "", (di2Var.S.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            jl2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = xo6.M0(2131743158, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = di2Var.S;
                        jl2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        jl2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    jl2Var.e(xo6.M0(2131745158, null), "", (di2Var.S.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    jl2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((b4c) view).a(di2Var.w, di2Var.W, i3 == 0, false, new hj2(this, (byte) 22));
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View dwcVar;
        View xr5Var;
        int i2;
        h8c h8cVar;
        Context context = this.c;
        di2 di2Var = this.e;
        switch (i) {
            case 0:
                dwcVar = new dwc(context, null);
                n9c.h(l8c.X5, null, dwcVar);
                break;
            case 1:
                dwcVar = new s5c(context);
                break;
            case 2:
            default:
                dwcVar = new b7c(context);
                n9c.h(l8c.X5, null, dwcVar);
                break;
            case 3:
                xr5Var = new xr5(this.c, l8c.F6, 21, 15, true, null);
                n9c.h(l8c.X5, null, xr5Var);
                dwcVar = xr5Var;
                break;
            case 4:
            case 9:
                dwcVar = new f5c(context);
                n9c.h(l8c.X5, null, dwcVar);
                break;
            case 5:
                dwcVar = new qva(context, (dg9) null);
                break;
            case 6:
                dwcVar = new m5c(null, context, false);
                n9c.h(l8c.X5, null, dwcVar);
                break;
            case 7:
                az8 az8Var = new az8(context, 0, null, null);
                n9c.h(l8c.X5, null, az8Var);
                az8Var.d(new d7(this, (byte) 12));
                dwcVar = az8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                di2Var.d = frameLayout;
                int i3 = l8c.U6;
                n9c.h(i3, null, frameLayout);
                di2Var.e = new FrameLayout(context);
                kp kpVar = new kp(context, true, false, false);
                di2Var.f = kpVar;
                kpVar.setTypeface(cn.o());
                di2Var.f.setTextColor(-1);
                di2Var.f.setTextSize(cn.M(14.0f));
                di2Var.f.setGravity(17);
                kp kpVar2 = di2Var.f;
                StringBuilder sb = new StringBuilder(xo6.M0(2131754452, null));
                sb.append(" ");
                sb.append(xo6.M0(di2Var.O ? 2131754451 : 2131754450, null));
                kpVar2.setText(sb.toString());
                di2Var.e.addView(di2Var.f, mgf.e(-2, -2, 17));
                di2Var.e.setBackground(d8c.f(l8c.xi, 4.0f));
                di2Var.e.setOnClickListener(new z91(this, (byte) 16));
                di2Var.d.addView(di2Var.e, mgf.d(-1, 48.0f, j38.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                di2Var.d.setLayoutParams(new hp9(-1, -2));
                View view = new View(context);
                n9c.h(i3, null, view);
                di2Var.d.setClipChildren(false);
                di2Var.d.setClipToPadding(false);
                di2Var.d.addView(view, mgf.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                dwcVar = di2Var.d;
                break;
            case 10:
                jl2 jl2Var = new jl2(4, 21, di2Var.getResourceProvider(), this.c, false);
                jl2Var.setPad(1);
                jl2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                jl2Var.getCheckBoxRound().b(l8c.P6, l8c.a7, l8c.e7);
                jl2Var.setEnabled(true);
                n9c.h(l8c.X5, null, jl2Var);
                dwcVar = jl2Var;
                break;
            case 11:
                i2 = ((e) di2Var).currentAccount;
                long j = -di2Var.s;
                h8cVar = ((e) di2Var).resourceProvider;
                xr5Var = new b4c(i2, j, h8cVar, this.c);
                dwcVar = xr5Var;
                break;
        }
        return new eo9(dwcVar);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        int b = vp9Var.b();
        di2 di2Var = this.e;
        if (b == di2Var.y0) {
            di2Var.z0(vp9Var.a);
        }
    }

    @Override // zo9
    public final void z(vp9 vp9Var) {
        int b = vp9Var.b();
        di2 di2Var = this.e;
        if (b != di2Var.z0 || di2Var.getParentActivity() == null) {
            return;
        }
        cn.x1(di2Var.getParentActivity().getCurrentFocus());
    }
}

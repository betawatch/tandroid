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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sh2 extends on9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ th2 e;

    public sh2(th2 th2Var, Context context) {
        this.e = th2Var;
        if (th2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        TLRPC.Chat chat;
        int i = qo9Var.f;
        th2 th2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = th2Var.T;
        int i2 = th2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = th2Var.R;
        if (!th2Var.x.creator || ((i2 != 0 && (i2 != 2 || !th2Var.O)) || i != 4 || qo9Var.b() != th2Var.i0)) {
            if (!th2Var.M) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = qo9Var.b();
                if (b == th2Var.a0) {
                    if (!tL_chatAdminRights.add_admins && ((chat = th2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !th2Var.O) {
                        return false;
                    }
                    if (b == th2Var.b0) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !th2Var.I) {
                            return false;
                        }
                    } else {
                        if (b == th2Var.c0) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == th2Var.d0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == th2Var.e0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == th2Var.f0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == th2Var.g0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == th2Var.O0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == th2Var.h0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == th2Var.i0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == th2Var.j0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == th2Var.k0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == th2Var.l0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == th2Var.m0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == th2Var.q0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == th2Var.Y0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == th2Var.Z0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == th2Var.a1) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == th2Var.r0) {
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

    @Override // un9
    public final int b() {
        return this.e.Z;
    }

    @Override // un9
    public final long c(int i) {
        th2 th2Var = this.e;
        if (th2Var.H != 2) {
            return -1L;
        }
        if (i == th2Var.a0) {
            return 1L;
        }
        if (i == th2Var.b0) {
            return 2L;
        }
        if (i == th2Var.c0) {
            return 3L;
        }
        if (i == th2Var.f0) {
            return 4L;
        }
        if (i == th2Var.g0) {
            return 5L;
        }
        if (i == th2Var.h0) {
            return 6L;
        }
        if (i == th2Var.i0) {
            return 7L;
        }
        if (i == th2Var.j0) {
            return 8L;
        }
        if (i == th2Var.k0) {
            return 9L;
        }
        if (i == th2Var.l0) {
            return 10L;
        }
        if (i == th2Var.s0) {
            return 11L;
        }
        if (i == th2Var.t0) {
            return 12L;
        }
        if (i == th2Var.u0) {
            return 13L;
        }
        if (i == th2Var.v0) {
            return 14L;
        }
        if (i == th2Var.w0) {
            return 15L;
        }
        if (i == th2Var.x0) {
            return 16L;
        }
        if (i == th2Var.y0) {
            return 17L;
        }
        if (i == th2Var.z0) {
            return 18L;
        }
        if (i == th2Var.A0) {
            return 19L;
        }
        if (i == th2Var.C0) {
            return 20L;
        }
        if (i == th2Var.F0) {
            return 21L;
        }
        if (i == th2Var.L0) {
            return 22L;
        }
        if (i == th2Var.M0) {
            return 23L;
        }
        if (i == th2Var.N0) {
            return 24L;
        }
        if (i == th2Var.O0) {
            return 25L;
        }
        if (i == th2Var.P0) {
            return 26L;
        }
        if (i == th2Var.Q0) {
            return 27L;
        }
        if (i == th2Var.B0) {
            return 28L;
        }
        if (i == th2Var.q0) {
            return 29L;
        }
        if (i == th2Var.G0) {
            return 30L;
        }
        if (i == th2Var.I0) {
            return 31L;
        }
        if (i == th2Var.H0) {
            return 32L;
        }
        if (i == th2Var.J0) {
            return 33L;
        }
        if (i == th2Var.K0) {
            return 34L;
        }
        if (i == th2Var.D0) {
            return 35L;
        }
        if (i == th2Var.R0) {
            return 36L;
        }
        if (i == th2Var.T0) {
            return 37L;
        }
        if (i == th2Var.U0) {
            return 38L;
        }
        if (i == th2Var.V0) {
            return 39L;
        }
        if (i == th2Var.W0) {
            return 40L;
        }
        if (i == th2Var.Y0) {
            return 41L;
        }
        if (i == th2Var.Z0) {
            return 42L;
        }
        if (i == th2Var.a1) {
            return 43L;
        }
        if (i == th2Var.d0) {
            return 44L;
        }
        if (i == th2Var.m0) {
            return 45L;
        }
        if (i == th2Var.n0) {
            return 46L;
        }
        if (i == th2Var.o0) {
            return 47L;
        }
        if (i == th2Var.p0) {
            return 48L;
        }
        if (i == th2Var.r0) {
            return 49L;
        }
        return i == th2Var.e0 ? 50L : 0L;
    }

    @Override // un9
    public final int d(int i) {
        th2 th2Var = this.e;
        if (i == th2Var.L0 || i == th2Var.N0 || i == th2Var.M0 || i == th2Var.F0 || i == th2Var.G0 || i == th2Var.I0 || i == th2Var.H0 || i == th2Var.K0 || i == th2Var.J0 || i == th2Var.n0 || i == th2Var.T0 || i == th2Var.U0 || i == th2Var.V0 || i == th2Var.Y0 || i == th2Var.Z0 || i == th2Var.a1) {
            return 10;
        }
        if (i == th2Var.D0 || i == th2Var.R0 || i == th2Var.W0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == th2Var.s0 || i == th2Var.u0 || i == th2Var.P0 || i == th2Var.w0) {
            return 5;
        }
        if (i == 2 || i == th2Var.y0) {
            return 3;
        }
        if (i == th2Var.b0 || i == th2Var.c0 || i == th2Var.d0 || i == th2Var.f0 || i == th2Var.g0 || i == th2Var.h0 || i == th2Var.j0 || i == th2Var.k0 || i == th2Var.l0 || i == th2Var.m0 || i == th2Var.C0 || i == th2Var.i0 || i == th2Var.O0 || i == th2Var.a0 || i == th2Var.q0 || i == th2Var.o0 || i == th2Var.r0 || i == th2Var.e0) {
            return 4;
        }
        if (i == th2Var.v0 || i == th2Var.A0 || i == th2Var.p0) {
            return 1;
        }
        if (i == th2Var.Q0) {
            return 6;
        }
        if (i == th2Var.z0) {
            return 11;
        }
        return i == th2Var.B0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        int i2;
        boolean z;
        th2 th2Var = this.e;
        boolean z2 = th2Var.Y;
        boolean z3 = th2Var.J;
        boolean z4 = th2Var.I;
        TLRPC.User user = th2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = th2Var.R;
        int i3 = th2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = th2Var.Q;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = th2Var.T;
        int i4 = qo9Var.f;
        View view = qo9Var.a;
        switch (i4) {
            case 0:
                ((wde) view).a(i3 == 2 ? oo6.L0(2131753111) : null, user);
                break;
            case 1:
                ond ondVar = (ond) view;
                if (i != th2Var.p0) {
                    if (i != th2Var.v0) {
                        if (i == th2Var.A0) {
                            ondVar.setText(i3 == 0 ? oo6.Z(2131751229, (nee.D(user) && th2Var.x.creator) ? oo6.L0(2131752356) : oo6.L0(2131752457)) : oo6.Z(2131751199, nee.r(user)));
                            break;
                        }
                    } else {
                        ondVar.setText(oo6.L0(2131751248));
                        break;
                    }
                } else {
                    ondVar.setText(oo6.L0(2131751232));
                    break;
                }
                break;
            case 2:
                wod wodVar = (wod) view;
                if (i != th2Var.t0) {
                    if (i == th2Var.x0) {
                        TextView textView = wodVar.getTextView();
                        int i5 = fqd.A6;
                        hrd.X(textView, i5, null);
                        wodVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            wodVar.b(oo6.L0(2131751238), false);
                            break;
                        } else {
                            wodVar.b(oo6.L0(2131751245), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = wodVar.getTextView();
                    int i6 = fqd.j7;
                    hrd.X(textView2, i6, null);
                    wodVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            wodVar.b(oo6.L0(2131743173), false);
                            break;
                        }
                    } else {
                        wodVar.b(oo6.L0(2131751228), false);
                        break;
                    }
                }
                break;
            case 3:
                mr5 mr5Var = (mr5) view;
                if (i != 2) {
                    if (i == th2Var.y0) {
                        mr5Var.setText(oo6.L0(2131751230));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            mr5Var.setText(oo6.L0(2131743172));
                            break;
                        }
                    } else {
                        mr5Var.setText(oo6.L0(2131751212));
                        break;
                    }
                } else {
                    mr5Var.setText(oo6.L0(2131752932));
                    break;
                }
                break;
            case 4:
            case 9:
                final bnd bndVar = (bnd) view;
                boolean z5 = i3 != 2 || th2Var.O;
                TLRPC.Chat chat = th2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == th2Var.D0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = th2Var.S;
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
                    bndVar.d(oo6.M0(2131743139, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    bndVar.a(new Runnable(this) { // from class: rh2
                        public final /* synthetic */ sh2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            bnd bndVar2 = bndVar;
                            sh2 sh2Var = this.b;
                            switch (b2) {
                                case 0:
                                    th2 th2Var2 = sh2Var.e;
                                    if (bndVar2.isEnabled()) {
                                        if (!th2Var2.j0()) {
                                            boolean z7 = bndVar2.d.h;
                                            bndVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = th2Var2.S;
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
                                            an.a4(th2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(th2Var2.getParentActivity());
                                            String M0 = oo6.M0(2131743168, null);
                                            df dfVar = alertDialog$Builder.a;
                                            dfVar.V = M0;
                                            dfVar.X = oo6.M0(2131743166, null);
                                            alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                                            dfVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (bndVar2.isEnabled()) {
                                        boolean z8 = bndVar2.d.h;
                                        bndVar2.setChecked(z8);
                                        th2 th2Var3 = sh2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = th2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        an.a4(th2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (bndVar2.isEnabled()) {
                                        boolean z10 = bndVar2.d.h;
                                        bndVar2.setChecked(z10);
                                        th2 th2Var4 = sh2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = th2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        an.a4(th2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, wr1.o(i7, "/10"), !th2Var.E0);
                    bndVar.setIcon(th2Var.j0() ? R.drawable.permission_locked : 0);
                } else if (i == th2Var.R0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    bndVar.d(oo6.M0(2131752313, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    bndVar.a(new Runnable(this) { // from class: rh2
                        public final /* synthetic */ sh2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            bnd bndVar2 = bndVar;
                            sh2 sh2Var = this.b;
                            switch (b22) {
                                case 0:
                                    th2 th2Var2 = sh2Var.e;
                                    if (bndVar2.isEnabled()) {
                                        if (!th2Var2.j0()) {
                                            boolean z7 = bndVar2.d.h;
                                            bndVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = th2Var2.S;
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
                                            an.a4(th2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(th2Var2.getParentActivity());
                                            String M0 = oo6.M0(2131743168, null);
                                            df dfVar = alertDialog$Builder.a;
                                            dfVar.V = M0;
                                            dfVar.X = oo6.M0(2131743166, null);
                                            alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                                            dfVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (bndVar2.isEnabled()) {
                                        boolean z8 = bndVar2.d.h;
                                        bndVar2.setChecked(z8);
                                        th2 th2Var3 = sh2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = th2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        an.a4(th2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (bndVar2.isEnabled()) {
                                        boolean z10 = bndVar2.d.h;
                                        bndVar2.setChecked(z10);
                                        th2 th2Var4 = sh2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = th2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        an.a4(th2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, wr1.o(i9, "/3"), !th2Var.S0);
                } else if (i == th2Var.W0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    bndVar.d(oo6.L0(2131752312), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    bndVar.a(new Runnable(this) { // from class: rh2
                        public final /* synthetic */ sh2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            bnd bndVar2 = bndVar;
                            sh2 sh2Var = this.b;
                            switch (b22) {
                                case 0:
                                    th2 th2Var2 = sh2Var.e;
                                    if (bndVar2.isEnabled()) {
                                        if (!th2Var2.j0()) {
                                            boolean z7 = bndVar2.d.h;
                                            bndVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = th2Var2.S;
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
                                            an.a4(th2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(th2Var2.getParentActivity());
                                            String M0 = oo6.M0(2131743168, null);
                                            df dfVar = alertDialog$Builder.a;
                                            dfVar.V = M0;
                                            dfVar.X = oo6.M0(2131743166, null);
                                            alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                                            dfVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (bndVar2.isEnabled()) {
                                        boolean z8 = bndVar2.d.h;
                                        bndVar2.setChecked(z8);
                                        th2 th2Var3 = sh2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = th2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        an.a4(th2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (bndVar2.isEnabled()) {
                                        boolean z10 = bndVar2.d.h;
                                        bndVar2.setChecked(z10);
                                        th2 th2Var4 = sh2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = th2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        an.a4(th2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, wr1.o(i11, "/3"), !th2Var.X0);
                } else if (i == th2Var.a0) {
                    bndVar.c(oo6.L0(2131748335), th2Var.O, true);
                    bndVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == th2Var.b0) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            bndVar.c(oo6.L0(2131751890), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            bndVar.c(oo6.L0(2131751247), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            bndVar.c(oo6.L0(2131751246), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            bndVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == th2Var.C0) {
                            bndVar.setEnabled((th2Var.S.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        bndVar.c(oo6.L0(z3 ? 2131751890 : 2131743165), (th2Var.S.change_info || tL_chatBannedRights.change_info) ? false : true, th2Var.q0 != -1);
                        bndVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == th2Var.c0) {
                    bndVar.c(oo6.L0(2131751235), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        bndVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == th2Var.e0) {
                    if (nee.v(user)) {
                        bndVar.c(oo6.L0(z4 ? 2131751250 : 2131751249), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        bndVar.c(oo6.L0(2131751213), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        bndVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == th2Var.d0) {
                    bndVar.c(oo6.L0(2131751237), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        bndVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == th2Var.f0) {
                    bndVar.c(oo6.L0(2131751242), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        bndVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == th2Var.g0) {
                    if (z4) {
                        bndVar.c(oo6.L0(2131751244), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        bndVar.c(oo6.L0(2131751239), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        bndVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == th2Var.h0) {
                    bndVar.c(oo6.L0(2131751254), z5 && tL_chatAdminRights2.add_admins, (th2Var.j0 != -1 && z4) || th2Var.i0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        bndVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == th2Var.i0) {
                    bndVar.c(oo6.L0(2131751226), z5 && tL_chatAdminRights2.anonymous, th2Var.q0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        bndVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == th2Var.o0) {
                    String L0 = oo6.L0(2131751233);
                    TLRPC.ChatFull chatFull = th2Var.y;
                    if (chatFull != null && user != null) {
                        if ((th2Var.r ? th2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            bndVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                bndVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    bndVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == th2Var.j0) {
                    bndVar.c(oo6.L0(z3 ? 2131751891 : 2131751251), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        bndVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == th2Var.r0) {
                    bndVar.c(oo6.L0(2131751889), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        bndVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == th2Var.O0) {
                    bndVar.c(oo6.L0(2131744354), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        bndVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == th2Var.q0) {
                    if (i3 == 0) {
                        bndVar.c(oo6.L0(2131748331), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        bndVar.c(oo6.L0(2131751623), (th2Var.S.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        bndVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            bndVar.c(oo6.L0(2131748331), z5 && tL_chatAdminRights2.manage_topics, z2);
                            bndVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == th2Var.k0) {
                    if (i3 == 0) {
                        if (xg2.P(3, chat)) {
                            bndVar.c(oo6.L0(2131751253), tL_chatAdminRights2.invite_users, true);
                        } else {
                            bndVar.c(oo6.L0(2131751252), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        bndVar.c(oo6.L0(2131743160), (th2Var.S.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        bndVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            bndVar.c(oo6.L0(2131751252), z5 && tL_chatAdminRights2.invite_users, true);
                            bndVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == th2Var.l0) {
                    if (i3 == 0 || i3 == 2) {
                        bndVar.c(oo6.L0(2131751236), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            bndVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        bndVar.c(oo6.L0(2131743141), (th2Var.S.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        bndVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == th2Var.m0) {
                    if (i3 == 0 || i3 == 2) {
                        bndVar.c(oo6.L0(2131751240), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            bndVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        bndVar.c(oo6.L0(2131743162), (th2Var.S.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        bndVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == th2Var.C0) {
                    bndVar.c(oo6.L0(2131743140), (th2Var.S.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    bndVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                iua iuaVar = (iua) view;
                if (i3 != 2 || (i != th2Var.s0 && i != th2Var.A0)) {
                    iuaVar.setAlpha(1.0f);
                    break;
                } else {
                    iuaVar.setAlpha(th2Var.N);
                    break;
                }
                break;
            case 6:
                ind indVar = (ind) view;
                if (i == th2Var.Q0) {
                    int i12 = th2Var.S.until_date;
                    indVar.c(oo6.M0(2131743163, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? oo6.M0(2131743133, null) : oo6.v(th2Var.S.until_date), false);
                    break;
                }
                break;
            case 7:
                vx8 vx8Var = (vx8) view;
                String M0 = (nee.D(user) && th2Var.x.creator) ? oo6.M0(2131752356, null) : oo6.M0(2131752457, null);
                this.d = true;
                vx8Var.getTextView().setEnabled(th2Var.M || th2Var.x.creator);
                vx8Var.getTextView().setSingleLine(true);
                vx8Var.getTextView().setImeOptions(6);
                vx8Var.o(th2Var.W, M0, false);
                this.d = false;
                break;
            case 10:
                zk2 zk2Var = (zk2) view;
                boolean z7 = zk2Var.getTag() != null && ((Integer) zk2Var.getTag()).intValue() == i;
                zk2Var.setTag(Integer.valueOf(i));
                if (i != th2Var.L0) {
                    if (i != th2Var.N0) {
                        if (i != th2Var.M0) {
                            if (i != th2Var.F0) {
                                if (i != th2Var.G0) {
                                    if (i != th2Var.n0) {
                                        if (i != th2Var.H0) {
                                            if (i != th2Var.I0) {
                                                if (i != th2Var.J0) {
                                                    if (i != th2Var.K0) {
                                                        if (i != th2Var.T0) {
                                                            if (i != th2Var.U0) {
                                                                if (i != th2Var.V0) {
                                                                    if (i != th2Var.Y0) {
                                                                        if (i != th2Var.Z0) {
                                                                            if (i == th2Var.a1) {
                                                                                zk2Var.e(oo6.M0(2131751243, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            zk2Var.e(oo6.M0(2131751241, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        zk2Var.e(oo6.M0(2131751234, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    zk2Var.e(oo6.M0(2131751244, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                zk2Var.e(oo6.M0(2131751242, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            zk2Var.e(oo6.M0(2131751235, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        zk2Var.e(oo6.M0(2131745162, null), "", (th2Var.S.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        zk2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    zk2Var.e(oo6.M0(2131745159, null), "", (th2Var.S.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    zk2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                zk2Var.e(oo6.M0(2131745165, null), "", (th2Var.S.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                zk2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            zk2Var.e(oo6.M0(2131745164, null), "", (th2Var.S.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            zk2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        zk2Var.e(oo6.M0(2131743136, null), "", (th2Var.S.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        zk2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    zk2Var.e(oo6.M0(2131745160, null), "", (th2Var.S.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    zk2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                zk2Var.e(oo6.M0(2131745163, null), "", (th2Var.S.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                zk2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            zk2Var.e(oo6.M0(2131745158, null), "", (th2Var.S.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            zk2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = oo6.M0(2131743161, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = th2Var.S;
                        zk2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        zk2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    zk2Var.e(oo6.M0(2131745161, null), "", (th2Var.S.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    zk2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((xld) view).a(th2Var.w, th2Var.W, i3 == 0, false, new xi2(this, (byte) 22));
                break;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View wdeVar;
        View mr5Var;
        int i2;
        bqd bqdVar;
        Context context = this.c;
        th2 th2Var = this.e;
        switch (i) {
            case 0:
                wdeVar = new wde(context, null);
                hrd.h(fqd.X5, null, wdeVar);
                break;
            case 1:
                wdeVar = new ond(context);
                break;
            case 2:
            default:
                wdeVar = new wod(context);
                hrd.h(fqd.X5, null, wdeVar);
                break;
            case 3:
                mr5Var = new mr5(this.c, fqd.F6, 21, 15, true, null);
                hrd.h(fqd.X5, null, mr5Var);
                wdeVar = mr5Var;
                break;
            case 4:
            case 9:
                wdeVar = new bnd(context);
                hrd.h(fqd.X5, null, wdeVar);
                break;
            case 5:
                wdeVar = new iua(context, (dd9) null);
                break;
            case 6:
                wdeVar = new ind(null, context, false);
                hrd.h(fqd.X5, null, wdeVar);
                break;
            case 7:
                vx8 vx8Var = new vx8(context, 0, null, null);
                hrd.h(fqd.X5, null, vx8Var);
                vx8Var.d(new d7(this, (byte) 12));
                wdeVar = vx8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                th2Var.d = frameLayout;
                int i3 = fqd.U6;
                hrd.h(i3, null, frameLayout);
                th2Var.e = new FrameLayout(context);
                ip ipVar = new ip(context, true, false, false);
                th2Var.f = ipVar;
                ipVar.setTypeface(an.o());
                th2Var.f.setTextColor(-1);
                th2Var.f.setTextSize(an.M(14.0f));
                th2Var.f.setGravity(17);
                ip ipVar2 = th2Var.f;
                StringBuilder sb = new StringBuilder(oo6.M0(2131754452, null));
                sb.append(" ");
                sb.append(oo6.M0(th2Var.O ? 2131754451 : 2131754450, null));
                ipVar2.setText(sb.toString());
                th2Var.e.addView(th2Var.f, hyg.e(-2, -2, 17));
                th2Var.e.setBackground(xpd.f(fqd.xi, 4.0f));
                th2Var.e.setOnClickListener(new s91(this, (byte) 16));
                th2Var.d.addView(th2Var.e, hyg.d(-1, 48.0f, q28.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                th2Var.d.setLayoutParams(new co9(-1, -2));
                View view = new View(context);
                hrd.h(i3, null, view);
                th2Var.d.setClipChildren(false);
                th2Var.d.setClipToPadding(false);
                th2Var.d.addView(view, hyg.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                wdeVar = th2Var.d;
                break;
            case 10:
                zk2 zk2Var = new zk2(4, 21, th2Var.getResourceProvider(), this.c, false);
                zk2Var.setPad(1);
                zk2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                zk2Var.getCheckBoxRound().b(fqd.P6, fqd.a7, fqd.e7);
                zk2Var.setEnabled(true);
                hrd.h(fqd.X5, null, zk2Var);
                wdeVar = zk2Var;
                break;
            case 11:
                i2 = ((e) th2Var).currentAccount;
                long j = -th2Var.s;
                bqdVar = ((e) th2Var).resourceProvider;
                mr5Var = new xld(i2, j, bqdVar, this.c);
                wdeVar = mr5Var;
                break;
        }
        return new zm9(wdeVar);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        int b = qo9Var.b();
        th2 th2Var = this.e;
        if (b == th2Var.y0) {
            th2Var.z0(qo9Var.a);
        }
    }

    @Override // un9
    public final void z(qo9 qo9Var) {
        int b = qo9Var.b();
        th2 th2Var = this.e;
        if (b != th2Var.z0 || th2Var.getParentActivity() == null) {
            return;
        }
        an.x1(th2Var.getParentActivity().getCurrentFocus());
    }
}

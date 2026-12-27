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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class th2 extends no9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ uh2 e;

    public th2(uh2 uh2Var, Context context) {
        this.e = uh2Var;
        if (uh2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        TLRPC.Chat chat;
        int i = pp9Var.f;
        uh2 uh2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = uh2Var.T;
        int i2 = uh2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = uh2Var.R;
        if (!uh2Var.x.creator || ((i2 != 0 && (i2 != 2 || !uh2Var.O)) || i != 4 || pp9Var.b() != uh2Var.i0)) {
            if (!uh2Var.M) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = pp9Var.b();
                if (b == uh2Var.a0) {
                    if (!tL_chatAdminRights.add_admins && ((chat = uh2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !uh2Var.O) {
                        return false;
                    }
                    if (b == uh2Var.b0) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !uh2Var.I) {
                            return false;
                        }
                    } else {
                        if (b == uh2Var.c0) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == uh2Var.d0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == uh2Var.e0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == uh2Var.f0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == uh2Var.g0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == uh2Var.O0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == uh2Var.h0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == uh2Var.i0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == uh2Var.j0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == uh2Var.k0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == uh2Var.l0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == uh2Var.m0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == uh2Var.q0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == uh2Var.Y0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == uh2Var.Z0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == uh2Var.a1) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == uh2Var.r0) {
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

    @Override // to9
    public final int b() {
        return this.e.Z;
    }

    @Override // to9
    public final long c(int i) {
        uh2 uh2Var = this.e;
        if (uh2Var.H != 2) {
            return -1L;
        }
        if (i == uh2Var.a0) {
            return 1L;
        }
        if (i == uh2Var.b0) {
            return 2L;
        }
        if (i == uh2Var.c0) {
            return 3L;
        }
        if (i == uh2Var.f0) {
            return 4L;
        }
        if (i == uh2Var.g0) {
            return 5L;
        }
        if (i == uh2Var.h0) {
            return 6L;
        }
        if (i == uh2Var.i0) {
            return 7L;
        }
        if (i == uh2Var.j0) {
            return 8L;
        }
        if (i == uh2Var.k0) {
            return 9L;
        }
        if (i == uh2Var.l0) {
            return 10L;
        }
        if (i == uh2Var.s0) {
            return 11L;
        }
        if (i == uh2Var.t0) {
            return 12L;
        }
        if (i == uh2Var.u0) {
            return 13L;
        }
        if (i == uh2Var.v0) {
            return 14L;
        }
        if (i == uh2Var.w0) {
            return 15L;
        }
        if (i == uh2Var.x0) {
            return 16L;
        }
        if (i == uh2Var.y0) {
            return 17L;
        }
        if (i == uh2Var.z0) {
            return 18L;
        }
        if (i == uh2Var.A0) {
            return 19L;
        }
        if (i == uh2Var.C0) {
            return 20L;
        }
        if (i == uh2Var.F0) {
            return 21L;
        }
        if (i == uh2Var.L0) {
            return 22L;
        }
        if (i == uh2Var.M0) {
            return 23L;
        }
        if (i == uh2Var.N0) {
            return 24L;
        }
        if (i == uh2Var.O0) {
            return 25L;
        }
        if (i == uh2Var.P0) {
            return 26L;
        }
        if (i == uh2Var.Q0) {
            return 27L;
        }
        if (i == uh2Var.B0) {
            return 28L;
        }
        if (i == uh2Var.q0) {
            return 29L;
        }
        if (i == uh2Var.G0) {
            return 30L;
        }
        if (i == uh2Var.I0) {
            return 31L;
        }
        if (i == uh2Var.H0) {
            return 32L;
        }
        if (i == uh2Var.J0) {
            return 33L;
        }
        if (i == uh2Var.K0) {
            return 34L;
        }
        if (i == uh2Var.D0) {
            return 35L;
        }
        if (i == uh2Var.R0) {
            return 36L;
        }
        if (i == uh2Var.T0) {
            return 37L;
        }
        if (i == uh2Var.U0) {
            return 38L;
        }
        if (i == uh2Var.V0) {
            return 39L;
        }
        if (i == uh2Var.W0) {
            return 40L;
        }
        if (i == uh2Var.Y0) {
            return 41L;
        }
        if (i == uh2Var.Z0) {
            return 42L;
        }
        if (i == uh2Var.a1) {
            return 43L;
        }
        if (i == uh2Var.d0) {
            return 44L;
        }
        if (i == uh2Var.m0) {
            return 45L;
        }
        if (i == uh2Var.n0) {
            return 46L;
        }
        if (i == uh2Var.o0) {
            return 47L;
        }
        if (i == uh2Var.p0) {
            return 48L;
        }
        if (i == uh2Var.r0) {
            return 49L;
        }
        return i == uh2Var.e0 ? 50L : 0L;
    }

    @Override // to9
    public final int d(int i) {
        uh2 uh2Var = this.e;
        if (i == uh2Var.L0 || i == uh2Var.N0 || i == uh2Var.M0 || i == uh2Var.F0 || i == uh2Var.G0 || i == uh2Var.I0 || i == uh2Var.H0 || i == uh2Var.K0 || i == uh2Var.J0 || i == uh2Var.n0 || i == uh2Var.T0 || i == uh2Var.U0 || i == uh2Var.V0 || i == uh2Var.Y0 || i == uh2Var.Z0 || i == uh2Var.a1) {
            return 10;
        }
        if (i == uh2Var.D0 || i == uh2Var.R0 || i == uh2Var.W0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == uh2Var.s0 || i == uh2Var.u0 || i == uh2Var.P0 || i == uh2Var.w0) {
            return 5;
        }
        if (i == 2 || i == uh2Var.y0) {
            return 3;
        }
        if (i == uh2Var.b0 || i == uh2Var.c0 || i == uh2Var.d0 || i == uh2Var.f0 || i == uh2Var.g0 || i == uh2Var.h0 || i == uh2Var.j0 || i == uh2Var.k0 || i == uh2Var.l0 || i == uh2Var.m0 || i == uh2Var.C0 || i == uh2Var.i0 || i == uh2Var.O0 || i == uh2Var.a0 || i == uh2Var.q0 || i == uh2Var.o0 || i == uh2Var.r0 || i == uh2Var.e0) {
            return 4;
        }
        if (i == uh2Var.v0 || i == uh2Var.A0 || i == uh2Var.p0) {
            return 1;
        }
        if (i == uh2Var.Q0) {
            return 6;
        }
        if (i == uh2Var.z0) {
            return 11;
        }
        return i == uh2Var.B0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        int i2;
        boolean z;
        uh2 uh2Var = this.e;
        boolean z2 = uh2Var.Y;
        boolean z3 = uh2Var.J;
        boolean z4 = uh2Var.I;
        TLRPC.User user = uh2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = uh2Var.R;
        int i3 = uh2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = uh2Var.Q;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = uh2Var.T;
        int i4 = pp9Var.f;
        View view = pp9Var.a;
        switch (i4) {
            case 0:
                ((ife) view).a(i3 == 2 ? qo6.L0(2131753111) : null, user);
                break;
            case 1:
                xod xodVar = (xod) view;
                if (i != uh2Var.p0) {
                    if (i != uh2Var.v0) {
                        if (i == uh2Var.A0) {
                            xodVar.setText(i3 == 0 ? qo6.Z(2131751229, (zfe.D(user) && uh2Var.x.creator) ? qo6.L0(2131752356) : qo6.L0(2131752457)) : qo6.Z(2131751199, zfe.r(user)));
                            break;
                        }
                    } else {
                        xodVar.setText(qo6.L0(2131751248));
                        break;
                    }
                } else {
                    xodVar.setText(qo6.L0(2131751232));
                    break;
                }
                break;
            case 2:
                fqd fqdVar = (fqd) view;
                if (i != uh2Var.t0) {
                    if (i == uh2Var.x0) {
                        TextView textView = fqdVar.getTextView();
                        int i5 = ord.A6;
                        qsd.X(textView, i5, null);
                        fqdVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            fqdVar.b(qo6.L0(2131751238), false);
                            break;
                        } else {
                            fqdVar.b(qo6.L0(2131751245), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = fqdVar.getTextView();
                    int i6 = ord.j7;
                    qsd.X(textView2, i6, null);
                    fqdVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            fqdVar.b(qo6.L0(2131743173), false);
                            break;
                        }
                    } else {
                        fqdVar.b(qo6.L0(2131751228), false);
                        break;
                    }
                }
                break;
            case 3:
                or5 or5Var = (or5) view;
                if (i != 2) {
                    if (i == uh2Var.y0) {
                        or5Var.setText(qo6.L0(2131751230));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            or5Var.setText(qo6.L0(2131743172));
                            break;
                        }
                    } else {
                        or5Var.setText(qo6.L0(2131751212));
                        break;
                    }
                } else {
                    or5Var.setText(qo6.L0(2131752932));
                    break;
                }
                break;
            case 4:
            case 9:
                final kod kodVar = (kod) view;
                boolean z5 = i3 != 2 || uh2Var.O;
                TLRPC.Chat chat = uh2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == uh2Var.D0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = uh2Var.S;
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
                    kodVar.d(qo6.M0(2131743139, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    kodVar.a(new Runnable(this) { // from class: sh2
                        public final /* synthetic */ th2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            kod kodVar2 = kodVar;
                            th2 th2Var = this.b;
                            switch (b2) {
                                case 0:
                                    uh2 uh2Var2 = th2Var.e;
                                    if (kodVar2.isEnabled()) {
                                        if (!uh2Var2.j0()) {
                                            boolean z7 = kodVar2.d.h;
                                            kodVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = uh2Var2.S;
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
                                            an.a4(uh2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uh2Var2.getParentActivity());
                                            String M0 = qo6.M0(2131743168, null);
                                            df dfVar = alertDialog$Builder.a;
                                            dfVar.V = M0;
                                            dfVar.X = qo6.M0(2131743166, null);
                                            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                            dfVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (kodVar2.isEnabled()) {
                                        boolean z8 = kodVar2.d.h;
                                        kodVar2.setChecked(z8);
                                        uh2 uh2Var3 = th2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = uh2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        an.a4(uh2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (kodVar2.isEnabled()) {
                                        boolean z10 = kodVar2.d.h;
                                        kodVar2.setChecked(z10);
                                        uh2 uh2Var4 = th2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = uh2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        an.a4(uh2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, xr1.o(i7, "/10"), !uh2Var.E0);
                    kodVar.setIcon(uh2Var.j0() ? R.drawable.permission_locked : 0);
                } else if (i == uh2Var.R0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    kodVar.d(qo6.M0(2131752313, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    kodVar.a(new Runnable(this) { // from class: sh2
                        public final /* synthetic */ th2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            kod kodVar2 = kodVar;
                            th2 th2Var = this.b;
                            switch (b22) {
                                case 0:
                                    uh2 uh2Var2 = th2Var.e;
                                    if (kodVar2.isEnabled()) {
                                        if (!uh2Var2.j0()) {
                                            boolean z7 = kodVar2.d.h;
                                            kodVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = uh2Var2.S;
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
                                            an.a4(uh2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uh2Var2.getParentActivity());
                                            String M0 = qo6.M0(2131743168, null);
                                            df dfVar = alertDialog$Builder.a;
                                            dfVar.V = M0;
                                            dfVar.X = qo6.M0(2131743166, null);
                                            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                            dfVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (kodVar2.isEnabled()) {
                                        boolean z8 = kodVar2.d.h;
                                        kodVar2.setChecked(z8);
                                        uh2 uh2Var3 = th2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = uh2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        an.a4(uh2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (kodVar2.isEnabled()) {
                                        boolean z10 = kodVar2.d.h;
                                        kodVar2.setChecked(z10);
                                        uh2 uh2Var4 = th2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = uh2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        an.a4(uh2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, xr1.o(i9, "/3"), !uh2Var.S0);
                } else if (i == uh2Var.W0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    kodVar.d(qo6.L0(2131752312), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    kodVar.a(new Runnable(this) { // from class: sh2
                        public final /* synthetic */ th2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            kod kodVar2 = kodVar;
                            th2 th2Var = this.b;
                            switch (b22) {
                                case 0:
                                    uh2 uh2Var2 = th2Var.e;
                                    if (kodVar2.isEnabled()) {
                                        if (!uh2Var2.j0()) {
                                            boolean z7 = kodVar2.d.h;
                                            kodVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = uh2Var2.S;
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
                                            an.a4(uh2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uh2Var2.getParentActivity());
                                            String M0 = qo6.M0(2131743168, null);
                                            df dfVar = alertDialog$Builder.a;
                                            dfVar.V = M0;
                                            dfVar.X = qo6.M0(2131743166, null);
                                            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                            dfVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (kodVar2.isEnabled()) {
                                        boolean z8 = kodVar2.d.h;
                                        kodVar2.setChecked(z8);
                                        uh2 uh2Var3 = th2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = uh2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        an.a4(uh2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (kodVar2.isEnabled()) {
                                        boolean z10 = kodVar2.d.h;
                                        kodVar2.setChecked(z10);
                                        uh2 uh2Var4 = th2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = uh2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        an.a4(uh2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, xr1.o(i11, "/3"), !uh2Var.X0);
                } else if (i == uh2Var.a0) {
                    kodVar.c(qo6.L0(2131748335), uh2Var.O, true);
                    kodVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == uh2Var.b0) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            kodVar.c(qo6.L0(2131751890), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            kodVar.c(qo6.L0(2131751247), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            kodVar.c(qo6.L0(2131751246), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            kodVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == uh2Var.C0) {
                            kodVar.setEnabled((uh2Var.S.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        kodVar.c(qo6.L0(z3 ? 2131751890 : 2131743165), (uh2Var.S.change_info || tL_chatBannedRights.change_info) ? false : true, uh2Var.q0 != -1);
                        kodVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == uh2Var.c0) {
                    kodVar.c(qo6.L0(2131751235), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        kodVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == uh2Var.e0) {
                    if (zfe.v(user)) {
                        kodVar.c(qo6.L0(z4 ? 2131751250 : 2131751249), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        kodVar.c(qo6.L0(2131751213), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        kodVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == uh2Var.d0) {
                    kodVar.c(qo6.L0(2131751237), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        kodVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == uh2Var.f0) {
                    kodVar.c(qo6.L0(2131751242), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        kodVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == uh2Var.g0) {
                    if (z4) {
                        kodVar.c(qo6.L0(2131751244), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        kodVar.c(qo6.L0(2131751239), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        kodVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == uh2Var.h0) {
                    kodVar.c(qo6.L0(2131751254), z5 && tL_chatAdminRights2.add_admins, (uh2Var.j0 != -1 && z4) || uh2Var.i0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        kodVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == uh2Var.i0) {
                    kodVar.c(qo6.L0(2131751226), z5 && tL_chatAdminRights2.anonymous, uh2Var.q0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        kodVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == uh2Var.o0) {
                    String L0 = qo6.L0(2131751233);
                    TLRPC.ChatFull chatFull = uh2Var.y;
                    if (chatFull != null && user != null) {
                        if ((uh2Var.r ? uh2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            kodVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                kodVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    kodVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == uh2Var.j0) {
                    kodVar.c(qo6.L0(z3 ? 2131751891 : 2131751251), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        kodVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == uh2Var.r0) {
                    kodVar.c(qo6.L0(2131751889), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        kodVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == uh2Var.O0) {
                    kodVar.c(qo6.L0(2131744354), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        kodVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == uh2Var.q0) {
                    if (i3 == 0) {
                        kodVar.c(qo6.L0(2131748331), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        kodVar.c(qo6.L0(2131751623), (uh2Var.S.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        kodVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            kodVar.c(qo6.L0(2131748331), z5 && tL_chatAdminRights2.manage_topics, z2);
                            kodVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == uh2Var.k0) {
                    if (i3 == 0) {
                        if (yg2.P(3, chat)) {
                            kodVar.c(qo6.L0(2131751253), tL_chatAdminRights2.invite_users, true);
                        } else {
                            kodVar.c(qo6.L0(2131751252), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        kodVar.c(qo6.L0(2131743160), (uh2Var.S.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        kodVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            kodVar.c(qo6.L0(2131751252), z5 && tL_chatAdminRights2.invite_users, true);
                            kodVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == uh2Var.l0) {
                    if (i3 == 0 || i3 == 2) {
                        kodVar.c(qo6.L0(2131751236), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            kodVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        kodVar.c(qo6.L0(2131743141), (uh2Var.S.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        kodVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == uh2Var.m0) {
                    if (i3 == 0 || i3 == 2) {
                        kodVar.c(qo6.L0(2131751240), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            kodVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        kodVar.c(qo6.L0(2131743162), (uh2Var.S.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        kodVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == uh2Var.C0) {
                    kodVar.c(qo6.L0(2131743140), (uh2Var.S.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    kodVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                iva ivaVar = (iva) view;
                if (i3 != 2 || (i != uh2Var.s0 && i != uh2Var.A0)) {
                    ivaVar.setAlpha(1.0f);
                    break;
                } else {
                    ivaVar.setAlpha(uh2Var.N);
                    break;
                }
                break;
            case 6:
                rod rodVar = (rod) view;
                if (i == uh2Var.Q0) {
                    int i12 = uh2Var.S.until_date;
                    rodVar.c(qo6.M0(2131743163, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? qo6.M0(2131743133, null) : qo6.v(uh2Var.S.until_date), false);
                    break;
                }
                break;
            case 7:
                vy8 vy8Var = (vy8) view;
                String M0 = (zfe.D(user) && uh2Var.x.creator) ? qo6.M0(2131752356, null) : qo6.M0(2131752457, null);
                this.d = true;
                vy8Var.getTextView().setEnabled(uh2Var.M || uh2Var.x.creator);
                vy8Var.getTextView().setSingleLine(true);
                vy8Var.getTextView().setImeOptions(6);
                vy8Var.o(uh2Var.W, M0, false);
                this.d = false;
                break;
            case 10:
                al2 al2Var = (al2) view;
                boolean z7 = al2Var.getTag() != null && ((Integer) al2Var.getTag()).intValue() == i;
                al2Var.setTag(Integer.valueOf(i));
                if (i != uh2Var.L0) {
                    if (i != uh2Var.N0) {
                        if (i != uh2Var.M0) {
                            if (i != uh2Var.F0) {
                                if (i != uh2Var.G0) {
                                    if (i != uh2Var.n0) {
                                        if (i != uh2Var.H0) {
                                            if (i != uh2Var.I0) {
                                                if (i != uh2Var.J0) {
                                                    if (i != uh2Var.K0) {
                                                        if (i != uh2Var.T0) {
                                                            if (i != uh2Var.U0) {
                                                                if (i != uh2Var.V0) {
                                                                    if (i != uh2Var.Y0) {
                                                                        if (i != uh2Var.Z0) {
                                                                            if (i == uh2Var.a1) {
                                                                                al2Var.e(qo6.M0(2131751243, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            al2Var.e(qo6.M0(2131751241, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        al2Var.e(qo6.M0(2131751234, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    al2Var.e(qo6.M0(2131751244, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                al2Var.e(qo6.M0(2131751242, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            al2Var.e(qo6.M0(2131751235, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        al2Var.e(qo6.M0(2131745162, null), "", (uh2Var.S.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        al2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    al2Var.e(qo6.M0(2131745159, null), "", (uh2Var.S.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    al2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                al2Var.e(qo6.M0(2131745165, null), "", (uh2Var.S.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                al2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            al2Var.e(qo6.M0(2131745164, null), "", (uh2Var.S.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            al2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        al2Var.e(qo6.M0(2131743136, null), "", (uh2Var.S.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        al2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    al2Var.e(qo6.M0(2131745160, null), "", (uh2Var.S.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    al2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                al2Var.e(qo6.M0(2131745163, null), "", (uh2Var.S.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                al2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            al2Var.e(qo6.M0(2131745158, null), "", (uh2Var.S.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            al2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = qo6.M0(2131743161, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = uh2Var.S;
                        al2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        al2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    al2Var.e(qo6.M0(2131745161, null), "", (uh2Var.S.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    al2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((gnd) view).a(uh2Var.w, uh2Var.W, i3 == 0, false, new yi2(this, (byte) 22));
                break;
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View ifeVar;
        View or5Var;
        int i2;
        krd krdVar;
        Context context = this.c;
        uh2 uh2Var = this.e;
        switch (i) {
            case 0:
                ifeVar = new ife(context, null);
                qsd.h(ord.X5, null, ifeVar);
                break;
            case 1:
                ifeVar = new xod(context);
                break;
            case 2:
            default:
                ifeVar = new fqd(context);
                qsd.h(ord.X5, null, ifeVar);
                break;
            case 3:
                or5Var = new or5(this.c, ord.F6, 21, 15, true, null);
                qsd.h(ord.X5, null, or5Var);
                ifeVar = or5Var;
                break;
            case 4:
            case 9:
                ifeVar = new kod(context);
                qsd.h(ord.X5, null, ifeVar);
                break;
            case 5:
                ifeVar = new iva(context, (de9) null);
                break;
            case 6:
                ifeVar = new rod(null, context, false);
                qsd.h(ord.X5, null, ifeVar);
                break;
            case 7:
                vy8 vy8Var = new vy8(context, 0, null, null);
                qsd.h(ord.X5, null, vy8Var);
                vy8Var.d(new d7(this, (byte) 12));
                ifeVar = vy8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                uh2Var.d = frameLayout;
                int i3 = ord.U6;
                qsd.h(i3, null, frameLayout);
                uh2Var.e = new FrameLayout(context);
                ip ipVar = new ip(context, true, false, false);
                uh2Var.f = ipVar;
                ipVar.setTypeface(an.o());
                uh2Var.f.setTextColor(-1);
                uh2Var.f.setTextSize(an.M(14.0f));
                uh2Var.f.setGravity(17);
                ip ipVar2 = uh2Var.f;
                StringBuilder sb = new StringBuilder(qo6.M0(2131754452, null));
                sb.append(" ");
                sb.append(qo6.M0(uh2Var.O ? 2131754451 : 2131754450, null));
                ipVar2.setText(sb.toString());
                uh2Var.e.addView(uh2Var.f, tzg.e(-2, -2, 17));
                uh2Var.e.setBackground(grd.f(ord.xi, 4.0f));
                uh2Var.e.setOnClickListener(new t91(this, (byte) 16));
                uh2Var.d.addView(uh2Var.e, tzg.d(-1, 48.0f, e38.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                uh2Var.d.setLayoutParams(new bp9(-1, -2));
                View view = new View(context);
                qsd.h(i3, null, view);
                uh2Var.d.setClipChildren(false);
                uh2Var.d.setClipToPadding(false);
                uh2Var.d.addView(view, tzg.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                ifeVar = uh2Var.d;
                break;
            case 10:
                al2 al2Var = new al2(4, 21, uh2Var.getResourceProvider(), this.c, false);
                al2Var.setPad(1);
                al2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                al2Var.getCheckBoxRound().b(ord.P6, ord.a7, ord.e7);
                al2Var.setEnabled(true);
                qsd.h(ord.X5, null, al2Var);
                ifeVar = al2Var;
                break;
            case 11:
                i2 = ((e) uh2Var).currentAccount;
                long j = -uh2Var.s;
                krdVar = ((e) uh2Var).resourceProvider;
                or5Var = new gnd(i2, j, krdVar, this.c);
                ifeVar = or5Var;
                break;
        }
        return new yn9(ifeVar);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        int b = pp9Var.b();
        uh2 uh2Var = this.e;
        if (b == uh2Var.y0) {
            uh2Var.z0(pp9Var.a);
        }
    }

    @Override // to9
    public final void z(pp9 pp9Var) {
        int b = pp9Var.b();
        uh2 uh2Var = this.e;
        if (b != uh2Var.z0 || uh2Var.getParentActivity() == null) {
            return;
        }
        an.x1(uh2Var.getParentActivity().getCurrentFocus());
    }
}

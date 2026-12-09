// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ai2 extends e implements zu7 {
    public int A0;
    public long A1;
    public int B0;
    public boolean B1;
    public int C0;
    public bo4 C1;
    public int D0;
    public RadialProgressView D1;
    public TLRPC.TL_chatBannedRights E;
    public int E0;
    public int E1;
    public final ArrayList F;
    public int F0;
    public int F1;
    public final ArrayList G;
    public int G0;
    public final ArrayList H;
    public int H0;
    public boolean I;
    public boolean I0;
    public boolean J;
    public int J0;
    public final wn6 K;
    public int K0;
    public final wn6 L;
    public int L0;
    public final wn6 M;
    public int M0;
    public long N;
    public int N0;
    public final int O;
    public int O0;
    public final boolean P;
    public int P0;
    public boolean Q;
    public int Q0;
    public boolean R;
    public int R0;
    public int S;
    public int S0;
    public int T;
    public int T0;
    public int U;
    public int U0;
    public int V;
    public int V0;
    public int W;
    public int W0;
    public int X;
    public int X0;
    public int Y;
    public int Y0;
    public int Z;
    public int Z0;
    public wh2 a;
    public int a0;
    public int a1;
    public kbb b;
    public int b0;
    public int b1;
    public cv c;
    public int c0;
    public int c1;
    public nh2 d;
    public int d0;
    public int d1;
    public zh2 e;
    public int e0;
    public final int e1;
    public eua f;
    public int f0;
    public int f1;
    public int g0;
    public int g1;
    public UndoView h;
    public int h0;
    public int h1;
    public int i0;
    public int i1;
    public int j0;
    public int j1;
    public int k0;
    public int k1;
    public int l0;
    public boolean l1;
    public int m0;
    public th2 m1;
    public TLRPC.Chat n;
    public int n0;
    public final boolean n1;
    public int o0;
    public boolean o1;
    public int p0;
    public int p1;
    public int q0;
    public int q1;
    public TLRPC.ChatFull r;
    public int r0;
    public boolean r1;
    public final boolean s;
    public int s0;
    public int s1;
    public int t0;
    public final boolean t1;
    public int u0;
    public final boolean u1;
    public int v0;
    public boolean v1;
    public final boolean w;
    public boolean w0;
    public boolean w1;
    public final boolean x;
    public int x0;
    public boolean x1;
    public final String y;
    public int y0;
    public boolean y1;
    public int z0;
    public long z1;

    public ai2(Bundle bundle) {
        super(bundle);
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.E = new TLRPC.TL_chatBannedRights();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.K = new wn6();
        this.L = new wn6();
        this.M = new wn6();
        this.z1 = 10L;
        this.A1 = 10L;
        this.N = this.arguments.getLong("chat_id");
        this.O = this.arguments.getInt(TeXSymbolParser.TYPE_ATTR);
        this.P = this.arguments.getBoolean("transfer");
        this.n1 = this.arguments.getBoolean("open_search");
        this.e1 = this.arguments.getInt("selectType");
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.N));
        this.n = M0;
        boolean z = false;
        if (M0 != null && (tL_chatBannedRights = M0.default_banned_rights) != null) {
            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.E;
            tL_chatBannedRights2.view_messages = tL_chatBannedRights.view_messages;
            tL_chatBannedRights2.send_stickers = tL_chatBannedRights.send_stickers;
            boolean z2 = tL_chatBannedRights.send_media;
            tL_chatBannedRights2.send_media = z2;
            tL_chatBannedRights2.embed_links = tL_chatBannedRights.embed_links;
            tL_chatBannedRights2.send_messages = tL_chatBannedRights.send_messages;
            tL_chatBannedRights2.send_games = tL_chatBannedRights.send_games;
            tL_chatBannedRights2.send_inline = tL_chatBannedRights.send_inline;
            tL_chatBannedRights2.send_gifs = tL_chatBannedRights.send_gifs;
            tL_chatBannedRights2.pin_messages = tL_chatBannedRights.pin_messages;
            tL_chatBannedRights2.edit_rank = tL_chatBannedRights.edit_rank;
            tL_chatBannedRights2.send_reactions = tL_chatBannedRights.send_reactions;
            tL_chatBannedRights2.send_polls = tL_chatBannedRights.send_polls;
            tL_chatBannedRights2.invite_users = tL_chatBannedRights.invite_users;
            tL_chatBannedRights2.manage_topics = tL_chatBannedRights.manage_topics;
            tL_chatBannedRights2.change_info = tL_chatBannedRights.change_info;
            tL_chatBannedRights2.manage_linked_peers = tL_chatBannedRights.manage_linked_peers;
            boolean z3 = tL_chatBannedRights.send_photos;
            tL_chatBannedRights2.send_photos = z3;
            boolean z4 = tL_chatBannedRights.send_videos;
            tL_chatBannedRights2.send_videos = z4;
            boolean z5 = tL_chatBannedRights.send_roundvideos;
            tL_chatBannedRights2.send_roundvideos = z5;
            boolean z6 = tL_chatBannedRights.send_audios;
            tL_chatBannedRights2.send_audios = z6;
            boolean z7 = tL_chatBannedRights.send_voices;
            tL_chatBannedRights2.send_voices = z7;
            boolean z8 = tL_chatBannedRights.send_docs;
            tL_chatBannedRights2.send_docs = z8;
            tL_chatBannedRights2.send_plain = tL_chatBannedRights.send_plain;
            if (!z2 && z8 && z7 && z6 && z5 && z4 && z3) {
                tL_chatBannedRights2.send_photos = false;
                tL_chatBannedRights2.send_videos = false;
                tL_chatBannedRights2.send_roundvideos = false;
                tL_chatBannedRights2.send_audios = false;
                tL_chatBannedRights2.send_voices = false;
                tL_chatBannedRights2.send_docs = false;
            }
        }
        this.y = we2.D(this.E);
        boolean Y = we2.Y(this.n);
        this.w = Y;
        if (we2.T(this.n) && !this.n.megagroup && !Y) {
            z = true;
        }
        this.s = z;
        this.x = we2.c0(this.n);
        TLRPC.Chat chat = this.n;
        if (chat != null) {
            boolean z9 = chat.signatures;
            this.v1 = z9;
            this.t1 = z9;
            boolean z10 = chat.signature_profiles;
            this.w1 = z10;
            this.u1 = z10;
        }
    }

    public static int k0(TLObject tLObject) {
        if ((tLObject instanceof TLRPC.TL_channelParticipantCreator) || (tLObject instanceof TLRPC.TL_channelParticipantSelf)) {
            return 0;
        }
        return ((tLObject instanceof TLRPC.TL_channelParticipantAdmin) || (tLObject instanceof TLRPC.TL_channelParticipant)) ? 1 : 2;
    }

    public static int n0(int i) {
        if (i == 1) {
            return 5;
        }
        if (i == 2) {
            return 10;
        }
        if (i == 3) {
            return 30;
        }
        if (i == 4) {
            return 60;
        }
        if (i == 5) {
            return dv7.W4;
        }
        if (i == 6) {
            return 900;
        }
        return i == 7 ? 3600 : 0;
    }

    public static int o0(TLRPC.TL_chatBannedRights tL_chatBannedRights) {
        int i = !tL_chatBannedRights.send_photos ? 1 : 0;
        if (!tL_chatBannedRights.send_videos) {
            i++;
        }
        if (!tL_chatBannedRights.send_stickers) {
            i++;
        }
        if (!tL_chatBannedRights.send_audios) {
            i++;
        }
        if (!tL_chatBannedRights.send_docs) {
            i++;
        }
        if (!tL_chatBannedRights.send_voices) {
            i++;
        }
        if (!tL_chatBannedRights.send_roundvideos) {
            i++;
        }
        if (!tL_chatBannedRights.embed_links && !tL_chatBannedRights.send_plain) {
            i++;
        }
        if (!tL_chatBannedRights.send_polls) {
            i++;
        }
        return !tL_chatBannedRights.send_reactions ? i + 1 : i;
    }

    public final uh2 A0() {
        uh2 uh2Var = new uh2(this);
        uh2Var.a = this.d1;
        uh2Var.h = this.X0;
        uh2Var.i = this.Y0;
        uh2Var.k.clear();
        uh2Var.k.addAll(this.G);
        uh2Var.g = this.V0;
        uh2Var.f = this.U0;
        uh2Var.l.clear();
        uh2Var.l.addAll(this.H);
        uh2Var.d = this.E0;
        uh2Var.e = this.F0;
        uh2Var.j.clear();
        uh2Var.j.addAll(this.F);
        uh2Var.e(uh2Var.b);
        return uh2Var;
    }

    public final void B0(TLRPC.ChatFull chatFull) {
        this.r = chatFull;
        if (chatFull != null) {
            int l0 = l0();
            this.q1 = l0;
            this.p1 = l0;
            int i = this.r.boosts_unrestrict;
            this.r1 = i > 0;
            this.s1 = i;
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.N));
            long j = M0 == null ? 0L : M0.send_paid_messages_stars;
            boolean z = j > 0;
            this.y1 = z;
            this.x1 = z;
            if (j <= 0) {
                j = 10;
            }
            long k = Utilities.k(j, getMessagesController().n4.S1.f(), 1L);
            this.A1 = k;
            this.z1 = k;
        }
    }

    public final void C0(int i) {
        if (this.isPaused || !this.B1) {
            return;
        }
        if (this.c.getAdapter() == this.a && this.R) {
            return;
        }
        View view = null;
        for (int i2 = 0; i2 < this.c.getChildCount(); i2++) {
            View childAt = this.c.getChildAt(i2);
            if (childAt instanceof bo4) {
                view = childAt;
            }
        }
        if (view != null) {
            this.c.removeView(view);
            i--;
        }
        this.c.getViewTreeObserver().addOnPreDrawListener(new i52(this, (bo4) view, i, (byte) 1));
    }

    public final void D0(uh2 uh2Var) {
        View view;
        if (this.a == null) {
            F0();
            return;
        }
        F0();
        uh2Var.e(uh2Var.c);
        x58.a(uh2Var, true).c(this.a);
        cv cvVar = this.c;
        if (cvVar == null || this.d == null || cvVar.getChildCount() <= 0) {
            return;
        }
        int i = 0;
        int i2 = -1;
        while (true) {
            if (i >= this.c.getChildCount()) {
                view = null;
                break;
            }
            i2 = RecyclerView.S(this.c.getChildAt(i));
            if (i2 != -1) {
                view = this.c.getChildAt(i);
                break;
            }
            i++;
        }
        if (view != null) {
            this.d.g1(i2, view.getTop() - this.c.getPaddingTop());
        }
    }

    public final void E0(TLRPC.ChannelParticipant channelParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights) {
        int i = 0;
        while (i < 3) {
            TLObject tLObject = (TLObject) (i == 0 ? this.M : i == 1 ? this.L : this.K).f(pa7.C1(channelParticipant.peer));
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                channelParticipant2.admin_rights = tL_chatAdminRights;
                channelParticipant2.banned_rights = tL_chatBannedRights;
                channelParticipant = channelParticipant2;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x01b7, code lost:
    
        if (we2.w(2, r1) != false) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0() {
        boolean z;
        boolean z2;
        TLRPC.ChatFull chatFull;
        boolean z3;
        TLRPC.ChatFull chatFull2;
        boolean z4;
        TLRPC.ChatFull chatFull3;
        TLRPC.Chat chat;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.N));
        this.n = M0;
        if (M0 != null) {
            this.v0 = -1;
            this.x0 = -1;
            this.y0 = -1;
            this.z0 = -1;
            this.A0 = -1;
            this.J0 = -1;
            this.K0 = -1;
            this.L0 = -1;
            this.M0 = -1;
            this.C0 = -1;
            this.D0 = -1;
            this.E0 = -1;
            this.G0 = -1;
            this.H0 = -1;
            this.u0 = -1;
            this.t0 = -1;
            this.s0 = -1;
            this.F0 = -1;
            this.b1 = -1;
            this.h1 = -1;
            this.i1 = -1;
            this.j1 = -1;
            this.c1 = -1;
            this.S = -1;
            this.T = -1;
            this.U = -1;
            this.e0 = -1;
            this.d0 = -1;
            this.f0 = -1;
            this.h0 = -1;
            this.m0 = -1;
            this.l0 = -1;
            this.i0 = -1;
            this.j0 = -1;
            this.k0 = -1;
            this.g0 = -1;
            this.B0 = -1;
            this.T0 = -1;
            this.U0 = -1;
            this.V0 = -1;
            this.W0 = -1;
            this.X0 = -1;
            this.Y0 = -1;
            this.Z0 = -1;
            this.N0 = -1;
            this.O0 = -1;
            this.P0 = -1;
            this.Q0 = -1;
            this.R0 = -1;
            this.S0 = -1;
            this.a1 = -1;
            this.f1 = -1;
            this.g1 = -1;
            this.V = -1;
            this.W = -1;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.a0 = -1;
            this.b0 = -1;
            this.c0 = -1;
            this.n0 = -1;
            this.o0 = -1;
            this.p0 = -1;
            this.q0 = -1;
            this.r0 = -1;
            this.d1 = 0;
            ArrayList arrayList = this.F;
            boolean z5 = this.w;
            int i = 1;
            int i2 = this.O;
            if (i2 == 3) {
                int i3 = this.d1;
                int i4 = i3 + 1;
                this.d1 = i4;
                this.S = i3;
                if (!z5) {
                    this.T = i4;
                    int i5 = i3 + 3;
                    this.d1 = i5;
                    this.U = i3 + 2;
                    if (this.l1) {
                        this.V = i5;
                        this.W = i3 + 4;
                        this.X = i3 + 5;
                        this.Y = i3 + 6;
                        this.Z = i3 + 7;
                        this.a0 = i3 + 8;
                        this.b0 = i3 + 9;
                        this.c0 = i3 + 10;
                        this.d0 = i3 + 11;
                        i5 = i3 + 13;
                        this.d1 = i5;
                        this.k0 = i3 + 12;
                    }
                    this.h0 = i5;
                    int i6 = i5 + 2;
                    this.i0 = i5 + 1;
                    i4 = i5 + 3;
                    this.d1 = i4;
                    this.j0 = i6;
                }
                int i7 = i4 + 1;
                this.d1 = i7;
                this.g0 = i4;
                if (z5) {
                    this.d1 = i4 + 2;
                    this.m0 = i7;
                } else if (this.x) {
                    this.d1 = i4 + 2;
                    this.l0 = i7;
                }
                if (we2.T(this.n)) {
                    TLRPC.Chat chat2 = this.n;
                    if (chat2.creator && chat2.megagroup && !chat2.gigagroup && !z5) {
                        int i8 = chat2.participants_count;
                        TLRPC.ChatFull chatFull4 = this.r;
                        if (Math.max(i8, chatFull4 != null ? chatFull4.participants_count : 0) >= getMessagesController().S2 - 1000) {
                            int i9 = this.d1;
                            this.H0 = i9;
                            this.s0 = i9 + 1;
                            this.t0 = i9 + 2;
                            this.d1 = i9 + 4;
                            this.u0 = i9 + 3;
                        }
                    }
                }
                TLRPC.ChatFull chatFull5 = this.r;
                if (chatFull5 != null && chatFull5.paid_messages_available && !z5 && we2.w(2, this.n) && (we2.T(this.n) || ((chat = this.n) != null && chat.creator))) {
                    if (this.H0 == -1) {
                        int i10 = this.d1;
                        this.d1 = i10 + 1;
                        this.H0 = i10;
                    }
                    int i11 = this.d1;
                    this.n0 = i11;
                    int i12 = i11 + 2;
                    this.d1 = i12;
                    this.o0 = i11 + 1;
                    if (this.y1) {
                        this.p0 = i12;
                        this.q0 = i11 + 3;
                        this.d1 = i11 + 5;
                        this.r0 = i11 + 4;
                    }
                }
                if (!z5) {
                    if (we2.T(this.n) || !this.n.creator) {
                        TLRPC.Chat chat3 = this.n;
                        if (chat3.megagroup) {
                            if (!chat3.gigagroup) {
                            }
                        }
                    }
                    if (this.H0 == -1) {
                        int i13 = this.d1;
                        this.d1 = i13 + 1;
                        this.H0 = i13;
                    }
                    int i14 = this.d1;
                    this.N0 = i14;
                    this.O0 = i14 + 1;
                    this.d1 = i14 + 3;
                    this.P0 = i14 + 2;
                }
                if (r0() && !z5) {
                    if (this.H0 == -1) {
                        int i15 = this.d1;
                        this.d1 = i15 + 1;
                        this.H0 = i15;
                    }
                    int i16 = this.d1;
                    int i17 = i16 + 1;
                    this.d1 = i17;
                    this.Q0 = i16;
                    if (this.r1) {
                        int i18 = i16 + 2;
                        this.d1 = i18;
                        this.S0 = i17;
                        i17 = i18;
                    }
                    this.d1 = i17 + 1;
                    this.R0 = i17;
                }
                if (we2.T(this.n) && !z5) {
                    if (this.H0 == -1) {
                        int i19 = this.d1;
                        this.d1 = i19 + 1;
                        this.H0 = i19;
                    }
                    int i20 = this.d1;
                    this.d1 = i20 + 1;
                    this.B0 = i20;
                }
                if ((this.P0 == -1 && this.s0 == -1) || this.B0 != -1) {
                    int i21 = this.d1;
                    this.d1 = i21 + 1;
                    this.G0 = i21;
                }
                if (we2.w(2, this.n) && !z5 && m0() > 1 && (we2.T(this.n) || this.n.creator)) {
                    int i22 = this.d1;
                    this.d1 = i22 + 1;
                    this.z0 = i22;
                }
                if (this.Q && !(z4 = this.R)) {
                    if (z4 || (chatFull3 = this.r) == null || chatFull3.banned_count <= 0) {
                        return;
                    }
                    int i23 = this.d1;
                    this.d1 = i23 + 1;
                    this.f1 = i23;
                    return;
                }
                if (!arrayList.isEmpty()) {
                    int i24 = this.d1;
                    this.E0 = i24;
                    int size = arrayList.size() + i24;
                    this.d1 = size;
                    this.F0 = size;
                }
                if (this.z0 == -1 && this.E0 == -1) {
                    return;
                }
                int i25 = this.d1;
                this.d1 = i25 + 1;
                this.C0 = i25;
                return;
            }
            if (i2 == 0) {
                if (we2.w(2, this.n)) {
                    int i26 = this.d1;
                    this.d1 = i26 + 1;
                    this.z0 = i26;
                    if (!arrayList.isEmpty() || (this.Q && !this.R && (chatFull2 = this.r) != null && chatFull2.kicked_count > 0)) {
                        int i27 = this.d1;
                        this.d1 = i27 + 1;
                        this.b1 = i27;
                    }
                }
                if (this.Q && !(z3 = this.R)) {
                    if (z3) {
                        return;
                    }
                    int i28 = this.d1;
                    this.D0 = i28;
                    this.d1 = i28 + 2;
                    this.f1 = i28 + 1;
                    return;
                }
                if (!arrayList.isEmpty()) {
                    int i29 = this.d1;
                    int i30 = i29 + 1;
                    this.d1 = i30;
                    this.D0 = i29;
                    this.E0 = i30;
                    int size2 = arrayList.size() + i30;
                    this.d1 = size2;
                    this.F0 = size2;
                }
                if (this.E0 == -1) {
                    int i31 = this.d1;
                    this.d1 = i31 + 1;
                    this.c1 = i31;
                    return;
                }
                int i32 = this.b1;
                int i33 = this.d1;
                if (i32 == -1) {
                    this.d1 = i33 + 1;
                    this.b1 = i33;
                    return;
                } else {
                    this.d1 = i33 + 1;
                    this.C0 = i33;
                    return;
                }
            }
            if (i2 == 1) {
                boolean z6 = this.P;
                if (!z6 && we2.T(this.n)) {
                    TLRPC.Chat chat4 = this.n;
                    if (chat4.megagroup && !chat4.gigagroup && ((chatFull = this.r) == null || chatFull.participants_count <= 200 || (!this.s && chatFull.can_set_stickers))) {
                        boolean N = we2.N(chat4);
                        int i34 = this.d1;
                        if (N) {
                            this.x0 = i34;
                            this.d1 = i34 + 2;
                            this.y0 = i34 + 1;
                        } else {
                            this.d1 = i34 + 1;
                            this.C0 = i34;
                        }
                    }
                }
                if (we2.w(4, this.n)) {
                    int i35 = this.d1;
                    this.d1 = i35 + 1;
                    this.z0 = i35;
                }
                if (!this.Q || (z2 = this.R)) {
                    if (!arrayList.isEmpty()) {
                        int i36 = this.d1;
                        this.E0 = i36;
                        int size3 = arrayList.size() + i36;
                        this.d1 = size3;
                        this.F0 = size3;
                    }
                    if (!z5) {
                        int i37 = this.d1;
                        this.d1 = i37 + 1;
                        this.b1 = i37;
                    }
                } else if (!z2) {
                    int i38 = this.d1;
                    this.d1 = i38 + 1;
                    this.f1 = i38;
                }
                if (z6 || !we2.V(this.n) || !we2.N(this.n) || z5) {
                    return;
                }
                int i39 = this.d1;
                int i40 = i39 + 1;
                this.d1 = i40;
                this.h1 = i39;
                if (!this.v1) {
                    this.d1 = i39 + 2;
                    this.j1 = i40;
                    return;
                } else {
                    this.i1 = i40;
                    this.d1 = i39 + 3;
                    this.j1 = i39 + 2;
                    return;
                }
            }
            if (i2 == 2) {
                if (we2.T(this.n) && !we2.V(this.n) && !this.n1) {
                    int i41 = this.d1;
                    this.J0 = i41;
                    this.d1 = i41 + 2;
                    this.K0 = i41 + 1;
                }
                int i42 = this.e1;
                if (i42 == 0 && we2.w(3, this.n)) {
                    int i43 = this.d1;
                    this.d1 = i43 + 1;
                    this.z0 = i43;
                }
                if (i42 == 0 && we2.y(3, this.n)) {
                    int i44 = this.d1;
                    this.d1 = i44 + 1;
                    this.A0 = i44;
                }
                if (this.Q && !(z = this.R)) {
                    if (z) {
                        return;
                    }
                    if (i42 == 0) {
                        int i45 = this.d1;
                        this.d1 = i45 + 1;
                        this.g1 = i45;
                    }
                    int i46 = this.d1;
                    this.d1 = i46 + 1;
                    this.f1 = i46;
                    return;
                }
                ArrayList arrayList2 = this.H;
                if (!arrayList2.isEmpty()) {
                    int i47 = this.d1;
                    int i48 = i47 + 1;
                    this.d1 = i48;
                    this.T0 = i47;
                    this.U0 = i48;
                    int size4 = arrayList2.size() + i48;
                    this.d1 = size4;
                    this.V0 = size4;
                    r1 = 1;
                }
                ArrayList arrayList3 = this.G;
                if (arrayList3.isEmpty()) {
                    i = r1;
                } else {
                    int i49 = this.d1;
                    int i50 = i49 + 1;
                    this.d1 = i50;
                    this.W0 = i49;
                    this.X0 = i50;
                    int size5 = arrayList3.size() + i50;
                    this.d1 = size5;
                    this.Y0 = size5;
                }
                if (!arrayList.isEmpty()) {
                    if (i != 0) {
                        int i51 = this.d1;
                        this.d1 = i51 + 1;
                        this.Z0 = i51;
                    }
                    int i52 = this.d1;
                    this.E0 = i52;
                    int size6 = arrayList.size() + i52;
                    this.d1 = size6;
                    this.F0 = size6;
                }
                int i53 = this.d1;
                if (i53 != 0) {
                    this.d1 = i53 + 1;
                    this.b1 = i53;
                }
            }
        }
    }

    public final void G0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.c != null) {
                int x0 = nwb.x0(null, nwb.y6, false);
                int x02 = nwb.x0(null, nwb.n6, false);
                if (x0 == this.E1 && x02 == this.F1) {
                    return;
                }
                this.E1 = x0;
                this.F1 = x02;
                int i = 1;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.c.getChildCount();
                    } else {
                        cv cvVar = this.c;
                        hiddenChildCount = i == 1 ? cvVar.getHiddenChildCount() : i == 2 ? cvVar.getCachedChildCount() : cvVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.c.getChildAt(i2);
                        } else {
                            cv cvVar2 = this.c;
                            X = i == 1 ? cvVar2.X(i2) : i == 2 ? cvVar2.Q(i2) : cvVar2.P(i2);
                        }
                        if (X instanceof jp6) {
                            ((jp6) X).updateColors();
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.v6));
        hashSet.add(Integer.valueOf(nwb.u6));
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.wj));
        hashSet.add(Integer.valueOf(nwb.vj));
        hashSet.add(Integer.valueOf(nwb.uj));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.f7));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return h0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        byte b = 0;
        this.o1 = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.e1;
        int i2 = this.O;
        byte b2 = 3;
        if (i2 == 3) {
            this.simpleActionBar.setTitle(kh6.M0(2131752296, "ChannelPermissions"));
        } else if (i2 == 0) {
            this.simpleActionBar.setTitle(kh6.M0(2131752420, "ChannelBlacklist"));
        } else if (i2 == 1) {
            this.simpleActionBar.setTitle(kh6.M0(2131752485, null));
        } else if (i2 == 2) {
            if (i == 0) {
                xta xtaVar = this.simpleActionBar;
                if (this.s) {
                    xtaVar.setTitle(kh6.M0(2131752248, null));
                } else {
                    xtaVar.setTitle(kh6.M0(2131752342, "ChannelMembers"));
                }
            } else if (i == 1) {
                this.simpleActionBar.setTitle(kh6.M0(2131752502, "ChannelAddAdmin"));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(kh6.M0(2131752419, "ChannelBlockUser"));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(kh6.M0(2131752501, "ChannelAddException"));
            }
        }
        byte b3 = 28;
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, b3));
        if (i != 0 || i2 == 2 || i2 == 0 || i2 == 3) {
            this.e = new zh2(this, context);
            eua a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
            a.N();
            a.E0 = new z20(this, (byte) 5);
            this.f = a;
            if (i2 == 0 && !this.R) {
                a.setVisibility(8);
            }
            eua euaVar = this.f;
            if (i2 == 3) {
                euaVar.setSearchFieldHint(kh6.M0(2131752266, "ChannelSearchException"));
            } else {
                euaVar.setSearchFieldHint(kh6.M0(2131745500, "Search"));
            }
            if (!we2.T(this.n) && !this.n.creator) {
                this.f.setVisibility(8);
            }
            if (i2 == 3) {
                this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
            }
        } else if (i2 == 1 && we2.V(this.n) && we2.N(this.n)) {
            this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        bo4 bo4Var = new bo4(context, null);
        this.C1 = bo4Var;
        bo4Var.setViewType(6);
        bo4 bo4Var2 = this.C1;
        bo4Var2.x = false;
        bo4Var2.setUseHeaderOffset(false);
        bo4 bo4Var3 = this.C1;
        int i3 = nwb.G8;
        int i4 = nwb.i6;
        bo4Var3.e(i3, i4, i4);
        frameLayout2.addView(this.C1, k1f.d(-1, -1.0f, 0, 12.0f, 30.0f, 12.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.D1 = radialProgressView;
        frameLayout2.addView(radialProgressView, k1f.e(-2, -2, 17));
        this.C1.setVisibility(8);
        this.D1.setVisibility(8);
        kbb kbbVar = new kbb(context, frameLayout2, 1, null);
        this.b = kbbVar;
        kbbVar.d.setText(kh6.M0(2131747837, null));
        this.b.e.setText(kh6.M0(2131745471, null));
        this.b.setVisibility(8);
        this.b.setAnimateLayoutChange(true);
        this.b.e(true, false);
        this.b.addView(frameLayout2, 0);
        cv cvVar = new cv((byte) 13, context, (Object) this);
        this.c = cvVar;
        cvVar.y1();
        this.c.setSectionsDrawBackground(true);
        cv cvVar2 = this.c;
        nh2 nh2Var = new nh2(this, b);
        this.d = nh2Var;
        cvVar2.setLayoutManager(nh2Var);
        oh2 oh2Var = new oh2(this);
        oh2Var.n(420L);
        oh2Var.o(t63.h);
        oh2Var.C = false;
        oh2Var.m = false;
        this.c.setItemAnimator(oh2Var);
        cv cvVar3 = this.c;
        cvVar3.X1 = true;
        cvVar3.Y1 = false;
        wh2 wh2Var = new wh2(this, context);
        this.a = wh2Var;
        cvVar3.setAdapter(wh2Var);
        this.c.setVerticalScrollbarPosition(kh6.a0 ? 1 : 2);
        frameLayout.addView(this.c, k1f.c(-1.0f, -1));
        frameLayout.addView(this.b, k1f.c(-1.0f, -1));
        this.c.setOnItemClickListener(new dh2(this, b2));
        this.c.setOnItemLongClickListener(new dh2(this, (byte) 4));
        if (this.f != null) {
            this.c.setOnScrollListener(new y(this, b3));
        }
        UndoView undoView = new UndoView(context);
        this.h = undoView;
        frameLayout.addView(undoView, k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        F0();
        this.c.setEmptyView(this.b);
        cv cvVar4 = this.c;
        cvVar4.X1 = false;
        cvVar4.Y1 = false;
        if (this.n1) {
            this.f.G(false);
        }
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = 0;
        if (i != dv7.V) {
            if (i == dv7.A1 && ((Long) objArr[0]).longValue() == (-this.N)) {
                jq5 jq5Var = this.parentLayout;
                if (jq5Var == null || jq5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
        if (chatFull.id == this.N) {
            if (booleanValue && we2.T(this.n)) {
                return;
            }
            boolean z = this.r != null;
            this.r = chatFull;
            if (!z) {
                int l0 = l0();
                this.q1 = l0;
                this.p1 = l0;
                int i3 = this.r.boosts_unrestrict;
                this.r1 = i3 > 0;
                this.s1 = i3;
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.N));
                long j = M0 == null ? 0L : M0.send_paid_messages_stars;
                boolean z2 = j > 0;
                this.y1 = z2;
                this.x1 = z2;
                if (j <= 0) {
                    j = 10;
                }
                long k = Utilities.k(j, getMessagesController().n4.S1.f(), 1L);
                this.A1 = k;
                this.z1 = k;
            }
            bm.f3(new bh2(this, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cc2 cc2Var = new cc2(this, (byte) 2);
        arrayList.add(new nxb(this.c, 16, new Class[]{zk5.class, jp6.class, gp6.class, jtb.class, evb.class, kva.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        arrayList.add(new nxb(this.c, 0, new Class[]{jtb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.U6));
        arrayList.add(new nxb(this.c, 0, new Class[]{jtb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.V6));
        int i = nwb.y6;
        arrayList.add(new nxb(this.c, 0, new Class[]{jp6.class}, new String[]{"statusColor"}, (Drawable[]) null, cc2Var, i));
        arrayList.add(new nxb(this.c, 0, new Class[]{jp6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, cc2Var, nwb.n6));
        arrayList.add(new nxb(this.b.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G6));
        arrayList.add(new nxb(this.b.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if ((r0 && r5.w1) == r5.u1) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h0(boolean z) {
        byte b = 1;
        if (!this.P) {
            if (we2.D(this.E).equals(this.y) && this.q1 == this.p1 && !p0() && (r0 = this.v1) == this.t1) {
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = kh6.M0(2131743314, "UserRestrictionsApplyChanges");
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (this.s) {
                    deVar.U = kh6.M0(2131752264, "ChannelSettingsChangedAlert");
                } else {
                    deVar.U = kh6.M0(2131749139, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder.j(kh6.M0(2131754201, "ApplyTheme"), new dh2(this, b));
                alertDialog$Builder.g(kh6.M0(2131747246, "PassportDiscard"), new dh2(this, (byte) 2));
                showDialog(deVar);
            }
            return false;
        }
        return true;
    }

    public final boolean i0(TLObject tLObject, boolean z, View view) {
        int i;
        long j;
        String str;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        int i2;
        final long j2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        long j3;
        String str2;
        final byte b;
        String str3;
        int i3;
        boolean z3;
        boolean z4;
        String str4;
        int i4;
        String str5;
        int i5;
        if (tLObject == null || (i = this.e1) != 0) {
            return false;
        }
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            j3 = pa7.C1(channelParticipant.peer);
            z2 = channelParticipant.can_edit;
            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = channelParticipant.banned_rights;
            tL_chatAdminRights = channelParticipant.admin_rights;
            i2 = channelParticipant.date;
            str2 = channelParticipant.rank;
            j = 0;
            tL_chatBannedRights = tL_chatBannedRights2;
        } else {
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                j = 0;
                str = null;
                z2 = false;
                tL_chatAdminRights = null;
                i2 = 0;
                j2 = 0;
                tL_chatBannedRights = null;
                if (j2 == j && j2 != getUserConfig().e()) {
                    boolean z5 = this.s;
                    int i6 = this.O;
                    if (i6 != 2) {
                        String str6 = str;
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = tL_chatAdminRights;
                        final byte b2 = 1;
                        wz5 K = wz5.K(this, view);
                        if (i6 == 3 && we2.w(2, this.n)) {
                            String M0 = kh6.M0(2131752379, null);
                            gg7 gg7Var = new gg7((Object) this, j2, (Object) tL_chatBannedRights, (Object) str6, (Object) tLObject, (byte) 2);
                            final byte b3 = 0;
                            K.b(R.drawable.msg_permissions, M0, gg7Var, false);
                            K.b(R.drawable.msg_delete, kh6.M0(2131752387, "ChannelDeleteFromList"), new Runnable(this) { // from class: ch2
                                public final /* synthetic */ ai2 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    ai2 ai2Var = this.b;
                                    long j4 = j2;
                                    switch (b4) {
                                        case 0:
                                            ai2Var.j0(j4);
                                            break;
                                        case 1:
                                            ai2 ai2Var2 = this.b;
                                            ai2Var2.j0(j4);
                                            ai2Var2.getMessagesController().k(ai2Var2.N, ai2Var2.getMessagesController().X1(Long.valueOf(j4)), null, ai2Var2, false, null, null);
                                            break;
                                        case 2:
                                            ai2Var.j0(j4);
                                            break;
                                        default:
                                            ai2 ai2Var3 = this.b;
                                            ai2Var3.getMessagesController().e5(ai2Var3.N, ai2Var3.getMessagesController().X1(Long.valueOf(j4)), new TLRPC.TL_chatAdminRights(), "", !ai2Var3.s, ai2Var3, false, false, null, null, null);
                                            ai2Var3.z0(j4);
                                            break;
                                    }
                                }
                            }, true);
                        } else if (i6 == 0 && we2.w(2, this.n)) {
                            if (we2.w(3, this.n) && j2 > j && !we2.Y(this.n)) {
                                if (z5) {
                                    i3 = 2131752498;
                                    str3 = null;
                                } else {
                                    str3 = null;
                                    i3 = 2131752496;
                                }
                                K.b(R.drawable.msg_contact_add, kh6.M0(i3, str3), new Runnable(this) { // from class: ch2
                                    public final /* synthetic */ ai2 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        ai2 ai2Var = this.b;
                                        long j4 = j2;
                                        switch (b4) {
                                            case 0:
                                                ai2Var.j0(j4);
                                                break;
                                            case 1:
                                                ai2 ai2Var2 = this.b;
                                                ai2Var2.j0(j4);
                                                ai2Var2.getMessagesController().k(ai2Var2.N, ai2Var2.getMessagesController().X1(Long.valueOf(j4)), null, ai2Var2, false, null, null);
                                                break;
                                            case 2:
                                                ai2Var.j0(j4);
                                                break;
                                            default:
                                                ai2 ai2Var3 = this.b;
                                                ai2Var3.getMessagesController().e5(ai2Var3.N, ai2Var3.getMessagesController().X1(Long.valueOf(j4)), new TLRPC.TL_chatAdminRights(), "", !ai2Var3.s, ai2Var3, false, false, null, null, null);
                                                ai2Var3.z0(j4);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            final byte b4 = 2;
                            K.b(R.drawable.msg_delete, kh6.M0(2131752387, "ChannelDeleteFromList"), new Runnable(this) { // from class: ch2
                                public final /* synthetic */ ai2 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b4;
                                    ai2 ai2Var = this.b;
                                    long j4 = j2;
                                    switch (b42) {
                                        case 0:
                                            ai2Var.j0(j4);
                                            break;
                                        case 1:
                                            ai2 ai2Var2 = this.b;
                                            ai2Var2.j0(j4);
                                            ai2Var2.getMessagesController().k(ai2Var2.N, ai2Var2.getMessagesController().X1(Long.valueOf(j4)), null, ai2Var2, false, null, null);
                                            break;
                                        case 2:
                                            ai2Var.j0(j4);
                                            break;
                                        default:
                                            ai2 ai2Var3 = this.b;
                                            ai2Var3.getMessagesController().e5(ai2Var3.N, ai2Var3.getMessagesController().X1(Long.valueOf(j4)), new TLRPC.TL_chatAdminRights(), "", !ai2Var3.s, ai2Var3, false, false, null, null, null);
                                            ai2Var3.z0(j4);
                                            break;
                                    }
                                }
                            }, true);
                        } else if (i6 == 1 && we2.w(4, this.n) && z2) {
                            if (this.n.creator || !(tLObject instanceof TLRPC.TL_channelParticipantCreator)) {
                                b = 3;
                                K.b(R.drawable.msg_admins, kh6.M0(2131751262, "EditAdminRights"), new gg7((Object) this, j2, (Object) tL_chatAdminRights2, (Object) str6, (Object) tLObject, (byte) 3), false);
                            } else {
                                b = 3;
                            }
                            K.b(R.drawable.msg_remove, kh6.M0(2131752274, "ChannelRemoveUserAdmin"), new Runnable(this) { // from class: ch2
                                public final /* synthetic */ ai2 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b;
                                    ai2 ai2Var = this.b;
                                    long j4 = j2;
                                    switch (b42) {
                                        case 0:
                                            ai2Var.j0(j4);
                                            break;
                                        case 1:
                                            ai2 ai2Var2 = this.b;
                                            ai2Var2.j0(j4);
                                            ai2Var2.getMessagesController().k(ai2Var2.N, ai2Var2.getMessagesController().X1(Long.valueOf(j4)), null, ai2Var2, false, null, null);
                                            break;
                                        case 2:
                                            ai2Var.j0(j4);
                                            break;
                                        default:
                                            ai2 ai2Var3 = this.b;
                                            ai2Var3.getMessagesController().e5(ai2Var3.N, ai2Var3.getMessagesController().X1(Long.valueOf(j4)), new TLRPC.TL_chatAdminRights(), "", !ai2Var3.s, ai2Var3, false, false, null, null, null);
                                            ai2Var3.z0(j4);
                                            break;
                                    }
                                }
                            }, true);
                        }
                        K.Z(this.c.a1(view, false));
                        K.j0 = dv7.T2;
                        boolean z6 = K.A() > 0;
                        if (z || !z6) {
                            return z6;
                        }
                        K.c0();
                        return true;
                    }
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                    boolean z7 = we2.w(4, this.n) && ((tLObject instanceof TLRPC.TL_channelParticipant) || (tLObject instanceof TLRPC.TL_channelParticipantBanned) || (tLObject instanceof TLRPC.TL_chatParticipant) || z2);
                    boolean z8 = tLObject instanceof TLRPC.TL_channelParticipantAdmin;
                    boolean z9 = !(z8 || (tLObject instanceof TLRPC.TL_channelParticipantCreator) || (tLObject instanceof TLRPC.TL_chatParticipantCreator) || (tLObject instanceof TLRPC.TL_chatParticipantAdmin)) || z2;
                    boolean z10 = z8 || (tLObject instanceof TLRPC.TL_chatParticipantAdmin);
                    boolean z11 = we2.w(2, this.n) && z9 && !z5 && we2.T(this.n) && !this.n.gigagroup;
                    if (i == 0) {
                        z7 &= !bkc.z(X1);
                    }
                    if (z7) {
                        z3 = z11;
                    } else {
                        z3 = z11;
                        if (!we2.w(2, this.n) || !z9) {
                            z4 = false;
                            if (!z || !z4) {
                                return z4;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = tL_chatBannedRights;
                            int i7 = i2;
                            boolean z12 = z7;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights3 = tL_chatAdminRights;
                            boolean z13 = z3;
                            boolean z14 = z10;
                            ff ffVar = new ff(this, j2, i7, tLObject, tL_chatAdminRights3, tL_chatBannedRights3, str, z9);
                            long j4 = j2;
                            wz5 K2 = wz5.K(this, view);
                            K2.Z(this.c.a1(view, false));
                            if (z14) {
                                i4 = 2131751262;
                                str4 = null;
                            } else {
                                str4 = null;
                                i4 = 2131745211;
                            }
                            K2.l(R.drawable.msg_admins, kh6.M0(i4, str4), new ab2(ffVar, (byte) 5), z12);
                            K2.l(R.drawable.msg_permissions, kh6.M0(2131752514, "ChangePermissions"), new np1(this, tLObject, X1, ffVar, (byte) 10), z13);
                            boolean z15 = we2.w(2, this.n) && z9;
                            if (z5) {
                                str5 = "ChannelRemoveUser";
                                i5 = 2131752275;
                            } else {
                                str5 = "KickFromGroup";
                                i5 = 2131748793;
                            }
                            K2.m(R.drawable.msg_remove, new tg2((Object) this, (Object) X1, j4, (byte) 19), kh6.M0(i5, str5), z15, true);
                            K2.j0 = dv7.T2;
                            K2.c0();
                            return true;
                        }
                    }
                    z4 = true;
                    if (!z) {
                    }
                    return z4;
                }
            }
            TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) tLObject;
            j3 = chatParticipant.user_id;
            i2 = chatParticipant.date;
            z2 = we2.w(4, this.n);
            str2 = "";
            j = 0;
            tL_chatBannedRights = null;
            tL_chatAdminRights = null;
        }
        str = str2;
        j2 = j3;
        return j2 == j ? false : false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j) {
        if (this.w) {
            TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
            tL_communities_toggleParticipantBanned.participant = getMessagesController().j1(j);
            tL_communities_toggleParticipantBanned.community = getMessagesController().h1(this.N);
            tL_communities_toggleParticipantBanned.unban = true;
            getConnectionsManager().sendRequestTyped(tL_communities_toggleParticipantBanned, new tc((byte) 0), new ka2(this, (byte) 3));
            return;
        }
        TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
        tL_channels_editBanned.participant = getMessagesController().j1(j);
        tL_channels_editBanned.channel = getMessagesController().h1(this.N);
        tL_channels_editBanned.banned_rights = new TLRPC.TL_chatBannedRights();
        getConnectionsManager().sendRequest(tL_channels_editBanned, new tf(this, (byte) 14));
    }

    public final int l0() {
        TLRPC.ChatFull chatFull = this.r;
        if (chatFull == null) {
            return 0;
        }
        int i = chatFull.slowmode_seconds;
        if (i == 5) {
            return 1;
        }
        if (i == 10) {
            return 2;
        }
        if (i == 30) {
            return 3;
        }
        if (i == 60) {
            return 4;
        }
        if (i == 300) {
            return 5;
        }
        if (i == 900) {
            return 6;
        }
        return i == 3600 ? 7 : 0;
    }

    public final int m0() {
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChatFull chatFull = this.r;
        if (chatFull == null) {
            return 0;
        }
        int i = chatFull.participants_count;
        TLRPC.ChatParticipants chatParticipants = chatFull.participants;
        return (chatParticipants == null || (arrayList = chatParticipants.participants) == null) ? i : Math.max(i, arrayList.size());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return h0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.h;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, dv7.V);
        getNotificationCenter().b(this, dv7.A1);
        u0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.V);
        getNotificationCenter().n(this, dv7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        UndoView undoView = this.h;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
        wh2 wh2Var = this.a;
        if (wh2Var != null) {
            wh2Var.f();
        }
        kbb kbbVar = this.b;
        if (kbbVar != null) {
            kbbVar.requestLayout();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            G0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.B1 = true;
            if (z2 || !this.n1) {
                return;
            }
            this.f.getSearchField().requestFocus();
            bm.H3(this.f.getSearchField());
            this.f.setVisibility(8);
        }
    }

    public final boolean p0() {
        boolean z = this.r1 && r0();
        TLRPC.ChatFull chatFull = this.r;
        if (chatFull != null) {
            int i = chatFull.boosts_unrestrict;
            int i2 = this.s1;
            if (i != i2 || (!z ? i2 != 0 : i2 == 0)) {
                return true;
            }
        }
        return false;
    }

    public final boolean q0(int i) {
        return i == this.V || i == this.W || i == this.X || i == this.Y || i == this.Z || i == this.a0 || i == this.k0 || i == this.b0 || i == this.c0 || i == this.d0;
    }

    public final boolean r0() {
        TLRPC.Chat chat = this.n;
        if (!chat.megagroup || chat.gigagroup || !we2.y(13, chat)) {
            return false;
        }
        if (this.p1 > 0) {
            return true;
        }
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.E;
        return tL_chatBannedRights.send_plain || tL_chatBannedRights.send_media || tL_chatBannedRights.send_photos || tL_chatBannedRights.send_videos || tL_chatBannedRights.send_stickers || tL_chatBannedRights.send_audios || tL_chatBannedRights.send_docs || tL_chatBannedRights.send_voices || tL_chatBannedRights.send_roundvideos || tL_chatBannedRights.embed_links || tL_chatBannedRights.send_polls || tL_chatBannedRights.send_reactions;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(int i, View view) {
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        View m;
        TLObject tLObject;
        long j;
        long j2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        String str;
        boolean z;
        TLObject tLObject2;
        int i2;
        boolean w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        final byte b = 0;
        final byte b2 = 1;
        boolean z2 = this.c.getAdapter() == this.a;
        int i3 = this.h1;
        wn6 wn6Var = this.K;
        wn6 wn6Var2 = this.M;
        boolean z3 = this.s;
        int i4 = this.O;
        if (i == i3) {
            boolean z4 = !this.v1;
            this.v1 = z4;
            ((ktb) view).setChecked(z4);
            bm.Y3(this.c);
            uh2 A0 = A0();
            F0();
            D0(A0);
            this.a.g(this.j1);
        } else if (i == this.i1) {
            boolean z5 = !this.w1;
            this.w1 = z5;
            ((ktb) view).setChecked(z5);
            bm.Y3(this.c);
            uh2 A02 = A0();
            F0();
            D0(A02);
            this.a.g(this.j1);
        } else if (i == this.n0) {
            boolean z6 = !this.y1;
            this.y1 = z6;
            ((ktb) view).setChecked(z6);
            bm.Y3(this.c);
            uh2 A03 = A0();
            F0();
            D0(A03);
            this.a.g(this.n0);
        } else if (z2) {
            if (q0(i)) {
                ri2 ri2Var = (ri2) view;
                if (i == this.V) {
                    this.E.send_photos = !r14.send_photos;
                } else if (i == this.W) {
                    this.E.send_videos = !r14.send_videos;
                } else if (i == this.X) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.E;
                    boolean z7 = !tL_chatBannedRights2.send_stickers;
                    tL_chatBannedRights2.send_inline = z7;
                    tL_chatBannedRights2.send_gifs = z7;
                    tL_chatBannedRights2.send_games = z7;
                    tL_chatBannedRights2.send_stickers = z7;
                } else if (i == this.Y) {
                    this.E.send_audios = !r14.send_audios;
                } else if (i == this.Z) {
                    this.E.send_docs = !r14.send_docs;
                } else if (i == this.a0) {
                    this.E.send_voices = !r14.send_voices;
                } else if (i == this.b0) {
                    this.E.send_roundvideos = !r14.send_roundvideos;
                } else if (i == this.c0) {
                    if (this.E.send_plain && (m = this.d.m(this.T)) != null) {
                        bm.E3(m);
                        gy0.E.a();
                        return;
                    } else {
                        this.E.embed_links = !r14.embed_links;
                    }
                } else if (i == this.d0) {
                    this.E.send_polls = !r14.send_polls;
                } else if (i == this.k0) {
                    this.E.send_reactions = !r14.send_reactions;
                }
                ri2Var.c(!ri2Var.b(), true);
                bm.Y3(this.c);
                uh2 A04 = A0();
                F0();
                D0(A04);
            } else if (i == this.Q0) {
                jtb jtbVar = (jtb) view;
                boolean z8 = !jtbVar.d.h;
                this.r1 = z8;
                jtbVar.setChecked(z8);
                bm.Y3(this.c);
                uh2 A05 = A0();
                F0();
                D0(A05);
            } else {
                if (i == this.z0) {
                    if (i4 == 0 || i4 == 3) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.N);
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle.putInt("selectType", i4 == 0 ? 2 : 3);
                        ai2 ai2Var = new ai2(bundle);
                        ai2Var.B0(this.r);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = this.E;
                        if (tL_chatBannedRights3 != null) {
                            ai2Var.E = tL_chatBannedRights3;
                        }
                        ai2Var.m1 = new ph2(this);
                        presentFragment(ai2Var);
                        return;
                    }
                    if (i4 == 1) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.N);
                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle2.putInt("selectType", 1);
                        ai2 ai2Var2 = new ai2(bundle2);
                        ai2Var2.m1 = new qh2(this);
                        ai2Var2.B0(this.r);
                        presentFragment(ai2Var2);
                        return;
                    }
                    if (i4 == 2) {
                        Bundle k = lu2.k("addToGroup", true);
                        k.putLong(z3 ? "channelId" : "chatId", this.n.id);
                        ei5 ei5Var = new ei5(k);
                        ei5Var.J = this.r;
                        if (wn6Var2 != null && wn6Var2.m() != 0) {
                            wn6Var = wn6Var2;
                        }
                        ei5Var.K = wn6Var;
                        ei5Var.y = new rh2(this, ei5Var);
                        presentFragment(ei5Var);
                        return;
                    }
                    return;
                }
                if (i == this.v0) {
                    presentFragment(new hh1(this.n));
                    return;
                }
                if (i == this.x0) {
                    final gtb gtbVar = (gtb) view;
                    TLRPC.ChatFull chatFull3 = this.r;
                    if (chatFull3 != null && !chatFull3.antispam && m0() < getMessagesController().n4.B1.f()) {
                        k10.v(kh6.G(getMessagesController().n4.B1.f(), "ChannelAntiSpamForbidden", new Object[0]), m41.b0(this), R.raw.msg_antispam, 36);
                        return;
                    }
                    if (this.r == null || !we2.y(13, this.n) || this.w0) {
                        return;
                    }
                    this.w0 = true;
                    final boolean z9 = this.r.antispam;
                    TLRPC.TL_channels_toggleAntiSpam tL_channels_toggleAntiSpam = new TLRPC.TL_channels_toggleAntiSpam();
                    tL_channels_toggleAntiSpam.channel = getMessagesController().h1(this.N);
                    TLRPC.ChatFull chatFull4 = this.r;
                    boolean z10 = !chatFull4.antispam;
                    chatFull4.antispam = z10;
                    tL_channels_toggleAntiSpam.enabled = z10;
                    gtbVar.setChecked(z10);
                    gtbVar.getCheckBox().setIcon((we2.y(13, this.n) && ((chatFull2 = this.r) == null || chatFull2.antispam || m0() >= getMessagesController().n4.B1.f())) ? 0 : R.drawable.permission_locked);
                    getConnectionsManager().sendRequest(tL_channels_toggleAntiSpam, new RequestDelegate(this) { // from class: eh2
                        public final /* synthetic */ ai2 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject3, TLRPC.TL_error tL_error) {
                            byte b3 = b;
                            final boolean z11 = z9;
                            final gtb gtbVar2 = gtbVar;
                            final ai2 ai2Var3 = this.b;
                            final byte b4 = 0;
                            switch (b3) {
                                case 0:
                                    if (tLObject3 != null) {
                                        ai2Var3.getMessagesController().Z3((TLRPC.Updates) tLObject3, false);
                                        ai2Var3.getMessagesController().c4(ai2Var3.r);
                                    }
                                    if (tL_error != null) {
                                        ai2Var3.getClass();
                                        if (!"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                                            bm.f3(new Runnable() { // from class: fh2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    TLRPC.ChatFull chatFull5;
                                                    TLRPC.ChatFull chatFull6;
                                                    byte b5 = b4;
                                                    int i5 = R.drawable.permission_locked;
                                                    boolean z12 = z11;
                                                    gtb gtbVar3 = gtbVar2;
                                                    ai2 ai2Var4 = ai2Var3;
                                                    switch (b5) {
                                                        case 0:
                                                            if (ai2Var4.getParentActivity() != null) {
                                                                ai2Var4.r.antispam = z12;
                                                                gtbVar3.setChecked(z12);
                                                                Switch checkBox = gtbVar3.getCheckBox();
                                                                if (we2.y(13, ai2Var4.n) && ((chatFull5 = ai2Var4.r) == null || !chatFull5.antispam || ai2Var4.m0() >= ai2Var4.getMessagesController().n4.B1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox.setIcon(i5);
                                                                lu2.u("UnknownError", 2131743467, m41.b0(ai2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (ai2Var4.getParentActivity() != null) {
                                                                ai2Var4.r.participants_hidden = z12;
                                                                gtbVar3.setChecked(z12);
                                                                Switch checkBox2 = gtbVar3.getCheckBox();
                                                                if (we2.y(2, ai2Var4.n) && ((chatFull6 = ai2Var4.r) == null || !chatFull6.participants_hidden || ai2Var4.m0() >= ai2Var4.getMessagesController().n4.C1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox2.setIcon(i5);
                                                                lu2.u("UnknownError", 2131743467, m41.b0(ai2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    ai2Var3.w0 = false;
                                    break;
                                default:
                                    if (tLObject3 != null) {
                                        ai2Var3.getMessagesController().Z3((TLRPC.Updates) tLObject3, false);
                                        ai2Var3.getMessagesController().c4(ai2Var3.r);
                                    }
                                    if (tL_error != null) {
                                        ai2Var3.getClass();
                                        if (!"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                                            final byte b5 = 1;
                                            bm.f3(new Runnable() { // from class: fh2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    TLRPC.ChatFull chatFull5;
                                                    TLRPC.ChatFull chatFull6;
                                                    byte b52 = b5;
                                                    int i5 = R.drawable.permission_locked;
                                                    boolean z12 = z11;
                                                    gtb gtbVar3 = gtbVar2;
                                                    ai2 ai2Var4 = ai2Var3;
                                                    switch (b52) {
                                                        case 0:
                                                            if (ai2Var4.getParentActivity() != null) {
                                                                ai2Var4.r.antispam = z12;
                                                                gtbVar3.setChecked(z12);
                                                                Switch checkBox = gtbVar3.getCheckBox();
                                                                if (we2.y(13, ai2Var4.n) && ((chatFull5 = ai2Var4.r) == null || !chatFull5.antispam || ai2Var4.m0() >= ai2Var4.getMessagesController().n4.B1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox.setIcon(i5);
                                                                lu2.u("UnknownError", 2131743467, m41.b0(ai2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (ai2Var4.getParentActivity() != null) {
                                                                ai2Var4.r.participants_hidden = z12;
                                                                gtbVar3.setChecked(z12);
                                                                Switch checkBox2 = gtbVar3.getCheckBox();
                                                                if (we2.y(2, ai2Var4.n) && ((chatFull6 = ai2Var4.r) == null || !chatFull6.participants_hidden || ai2Var4.m0() >= ai2Var4.getMessagesController().n4.C1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox2.setIcon(i5);
                                                                lu2.u("UnknownError", 2131743467, m41.b0(ai2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    ai2Var3.I0 = false;
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (i == this.J0) {
                    final gtb gtbVar2 = (gtb) view;
                    if (m0() < getMessagesController().n4.C1.f()) {
                        k10.v(kh6.G(getMessagesController().n4.C1.f(), "ChannelHiddenMembersForbidden", new Object[0]), m41.b0(this), R.raw.contacts_sync_off, 36);
                        return;
                    }
                    if (this.r == null || !we2.y(2, this.n) || this.I0) {
                        return;
                    }
                    this.I0 = true;
                    final boolean z11 = this.r.participants_hidden;
                    TLRPC.TL_channels_toggleParticipantsHidden tL_channels_toggleParticipantsHidden = new TLRPC.TL_channels_toggleParticipantsHidden();
                    tL_channels_toggleParticipantsHidden.channel = getMessagesController().h1(this.N);
                    TLRPC.ChatFull chatFull5 = this.r;
                    boolean z12 = !chatFull5.participants_hidden;
                    chatFull5.participants_hidden = z12;
                    tL_channels_toggleParticipantsHidden.enabled = z12;
                    gtbVar2.setChecked(z12);
                    Switch checkBox = gtbVar2.getCheckBox();
                    if (!we2.y(2, this.n) || ((chatFull = this.r) != null && !chatFull.participants_hidden && m0() < getMessagesController().n4.C1.f())) {
                        b = 2131232539;
                    }
                    checkBox.setIcon(b);
                    getConnectionsManager().sendRequest(tL_channels_toggleParticipantsHidden, new RequestDelegate(this) { // from class: eh2
                        public final /* synthetic */ ai2 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject3, TLRPC.TL_error tL_error) {
                            byte b3 = b2;
                            final boolean z112 = z11;
                            final gtb gtbVar22 = gtbVar2;
                            final ai2 ai2Var3 = this.b;
                            final byte b4 = 0;
                            switch (b3) {
                                case 0:
                                    if (tLObject3 != null) {
                                        ai2Var3.getMessagesController().Z3((TLRPC.Updates) tLObject3, false);
                                        ai2Var3.getMessagesController().c4(ai2Var3.r);
                                    }
                                    if (tL_error != null) {
                                        ai2Var3.getClass();
                                        if (!"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                                            bm.f3(new Runnable() { // from class: fh2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    TLRPC.ChatFull chatFull52;
                                                    TLRPC.ChatFull chatFull6;
                                                    byte b52 = b4;
                                                    int i5 = R.drawable.permission_locked;
                                                    boolean z122 = z112;
                                                    gtb gtbVar3 = gtbVar22;
                                                    ai2 ai2Var4 = ai2Var3;
                                                    switch (b52) {
                                                        case 0:
                                                            if (ai2Var4.getParentActivity() != null) {
                                                                ai2Var4.r.antispam = z122;
                                                                gtbVar3.setChecked(z122);
                                                                Switch checkBox2 = gtbVar3.getCheckBox();
                                                                if (we2.y(13, ai2Var4.n) && ((chatFull52 = ai2Var4.r) == null || !chatFull52.antispam || ai2Var4.m0() >= ai2Var4.getMessagesController().n4.B1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox2.setIcon(i5);
                                                                lu2.u("UnknownError", 2131743467, m41.b0(ai2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (ai2Var4.getParentActivity() != null) {
                                                                ai2Var4.r.participants_hidden = z122;
                                                                gtbVar3.setChecked(z122);
                                                                Switch checkBox22 = gtbVar3.getCheckBox();
                                                                if (we2.y(2, ai2Var4.n) && ((chatFull6 = ai2Var4.r) == null || !chatFull6.participants_hidden || ai2Var4.m0() >= ai2Var4.getMessagesController().n4.C1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox22.setIcon(i5);
                                                                lu2.u("UnknownError", 2131743467, m41.b0(ai2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    ai2Var3.w0 = false;
                                    break;
                                default:
                                    if (tLObject3 != null) {
                                        ai2Var3.getMessagesController().Z3((TLRPC.Updates) tLObject3, false);
                                        ai2Var3.getMessagesController().c4(ai2Var3.r);
                                    }
                                    if (tL_error != null) {
                                        ai2Var3.getClass();
                                        if (!"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                                            final byte b5 = 1;
                                            bm.f3(new Runnable() { // from class: fh2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    TLRPC.ChatFull chatFull52;
                                                    TLRPC.ChatFull chatFull6;
                                                    byte b52 = b5;
                                                    int i5 = R.drawable.permission_locked;
                                                    boolean z122 = z112;
                                                    gtb gtbVar3 = gtbVar22;
                                                    ai2 ai2Var4 = ai2Var3;
                                                    switch (b52) {
                                                        case 0:
                                                            if (ai2Var4.getParentActivity() != null) {
                                                                ai2Var4.r.antispam = z122;
                                                                gtbVar3.setChecked(z122);
                                                                Switch checkBox2 = gtbVar3.getCheckBox();
                                                                if (we2.y(13, ai2Var4.n) && ((chatFull52 = ai2Var4.r) == null || !chatFull52.antispam || ai2Var4.m0() >= ai2Var4.getMessagesController().n4.B1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox2.setIcon(i5);
                                                                lu2.u("UnknownError", 2131743467, m41.b0(ai2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (ai2Var4.getParentActivity() != null) {
                                                                ai2Var4.r.participants_hidden = z122;
                                                                gtbVar3.setChecked(z122);
                                                                Switch checkBox22 = gtbVar3.getCheckBox();
                                                                if (we2.y(2, ai2Var4.n) && ((chatFull6 = ai2Var4.r) == null || !chatFull6.participants_hidden || ai2Var4.m0() >= ai2Var4.getMessagesController().n4.C1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox22.setIcon(i5);
                                                                lu2.u("UnknownError", 2131743467, m41.b0(ai2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    ai2Var3.I0 = false;
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (i == this.L0) {
                    if (this.n == null) {
                        return;
                    }
                    gtb gtbVar3 = (gtb) view;
                    boolean d = gtbVar3.d();
                    gtbVar3.setChecked(!gtbVar3.d());
                    TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = new TLRPC.TL_messages_editChatDefaultBannedRights();
                    tL_messages_editChatDefaultBannedRights.peer = xi7.l1(this.n);
                    TLRPC.Chat chat = this.n;
                    if (chat.default_banned_rights == null) {
                        chat.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    TLRPC.TL_chatBannedRights tL_chatBannedRights4 = this.n.default_banned_rights;
                    tL_messages_editChatDefaultBannedRights.banned_rights = tL_chatBannedRights4;
                    tL_chatBannedRights4.edit_rank = !gtbVar3.d();
                    getConnectionsManager().sendRequestTyped(tL_messages_editChatDefaultBannedRights, new tc(b), new rg2(this, gtbVar3, d, b2));
                } else {
                    if (i == this.B0) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("chat_id", this.N);
                        bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                        ai2 ai2Var3 = new ai2(bundle3);
                        ai2Var3.B0(this.r);
                        presentFragment(ai2Var3);
                        return;
                    }
                    if (i == this.t0) {
                        showDialog(new sh2(this, getParentActivity(), this));
                    } else {
                        if (i == this.A0) {
                            if (this.r != null) {
                                aq6 aq6Var = new aq6(this.N, 0, 0L);
                                TLRPC.ChatFull chatFull6 = this.r;
                                aq6Var.m0(chatFull6, chatFull6.exported_invite);
                                presentFragment(aq6Var);
                                return;
                            }
                            return;
                        }
                        if ((i > this.S && i <= Math.max(this.l0, this.g0)) || i == this.m0) {
                            jtb jtbVar2 = (jtb) view;
                            boolean isEnabled = jtbVar2.isEnabled();
                            Switch r4 = jtbVar2.d;
                            if (isEnabled) {
                                if (r4.G != null) {
                                    if (we2.t0(this.n) && (i == this.i0 || i == this.g0)) {
                                        kwb.x(null, 2131751243, m41.b0(this), null);
                                        return;
                                    } else if (we2.Z(this.currentAccount, this.N) && (i == this.i0 || i == this.g0)) {
                                        kwb.x(null, 2131751244, m41.b0(this), null);
                                        return;
                                    } else {
                                        kwb.x("EditCantEditPermissions", 2131751245, m41.b0(this), null);
                                        return;
                                    }
                                }
                                if (i == this.U) {
                                    uh2 A06 = A0();
                                    this.l1 = !this.l1;
                                    bm.Y3(this.c);
                                    D0(A06);
                                    return;
                                }
                                jtbVar2.setChecked(!r4.h);
                                if (i == this.g0) {
                                    this.E.change_info = !r0.change_info;
                                    return;
                                }
                                if (i == this.m0) {
                                    this.E.manage_linked_peers = !r0.manage_linked_peers;
                                    return;
                                }
                                if (i == this.h0) {
                                    this.E.invite_users = !r0.invite_users;
                                    return;
                                }
                                if (i == this.l0) {
                                    this.E.manage_topics = !r0.manage_topics;
                                    return;
                                }
                                if (i == this.i0) {
                                    this.E.pin_messages = !r0.pin_messages;
                                    return;
                                }
                                if (i == this.j0) {
                                    this.E.edit_rank = !r0.edit_rank;
                                    return;
                                }
                                if (i == this.T) {
                                    this.E.send_plain = !r1.send_plain;
                                    int i5 = this.c0;
                                    if (i5 >= 0) {
                                        this.a.g(i5);
                                    }
                                    int i6 = this.U;
                                    if (i6 >= 0) {
                                        this.a.g(i6);
                                    }
                                    uh2 A07 = A0();
                                    F0();
                                    D0(A07);
                                    return;
                                }
                                if (i == this.U) {
                                    uh2 A08 = A0();
                                    this.l1 = !this.l1;
                                    bm.Y3(this.c);
                                    D0(A08);
                                    return;
                                }
                                if (i == this.e0) {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights5 = this.E;
                                    boolean z13 = !tL_chatBannedRights5.send_stickers;
                                    tL_chatBannedRights5.send_inline = z13;
                                    tL_chatBannedRights5.send_gifs = z13;
                                    tL_chatBannedRights5.send_games = z13;
                                    tL_chatBannedRights5.send_stickers = z13;
                                    return;
                                }
                                if (i == this.f0) {
                                    this.E.embed_links = !r0.embed_links;
                                    return;
                                } else {
                                    if (i == this.d0) {
                                        this.E.send_polls = !r0.send_polls;
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                    }
                }
            }
        }
        if (z2) {
            TLObject E = this.a.E(i);
            if (E instanceof TLRPC.User) {
                tLObject2 = E;
                j2 = ((TLRPC.User) E).id;
                str = "";
                z = true;
                tL_chatBannedRights = null;
                tL_chatAdminRights = null;
                if (j2 == 0) {
                    return;
                }
                int i7 = this.e1;
                if (i7 != 0) {
                    if (i7 != 3 && i7 != 1) {
                        if (we2.T(this.n)) {
                            getMessagesController().d0(this.N, getMessagesController().X1(Long.valueOf(j2)));
                            th2 th2Var = this.m1;
                            if (th2Var != null) {
                                th2Var.d(j2);
                            }
                            finishFragment();
                            return;
                        }
                        return;
                    }
                    if (i7 == 1 || !z || (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin))) {
                        x0(j2, tLObject2, tL_chatAdminRights, tL_chatBannedRights, str, z, i7 == 1 ? 0 : 1, i7 == 1 || i7 == 3);
                        return;
                    }
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = kh6.M0(R.string.AppName, "AppName");
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = kh6.a0("AdminWillBeRemoved", null, 2131754343, bkc.r(X1));
                    alertDialog$Builder.j(kh6.M0(2131747497, "OK"), new yz1(this, X1, tLObject2, tL_chatAdminRights, tL_chatBannedRights, str, z));
                    alertDialog$Builder.g(kh6.M0(2131752563, "Cancel"), null);
                    showDialog(deVar);
                    return;
                }
                if (i4 == 1) {
                    w = j2 != getUserConfig().e() && (this.n.creator || z);
                } else {
                    if (i4 == 0 || i4 == 3) {
                        i2 = 2;
                        w = we2.w(2, this.n);
                        if (i4 != 0 || ((i4 != 1 && z3) || (i4 == i2 && i7 == 0))) {
                            if (j2 == getUserConfig().e()) {
                                Bundle bundle4 = new Bundle();
                                if (j2 > 0) {
                                    bundle4.putLong("user_id", j2);
                                } else {
                                    bundle4.putLong("chat_id", -j2);
                                }
                                presentFragment(new ProfileActivity(bundle4, null));
                                return;
                            }
                            return;
                        }
                        if (tL_chatBannedRights == null) {
                            tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                            tL_chatBannedRights.view_messages = true;
                            tL_chatBannedRights.send_stickers = true;
                            tL_chatBannedRights.send_media = true;
                            tL_chatBannedRights.send_photos = true;
                            tL_chatBannedRights.send_videos = true;
                            tL_chatBannedRights.send_roundvideos = true;
                            tL_chatBannedRights.send_audios = true;
                            tL_chatBannedRights.send_voices = true;
                            tL_chatBannedRights.send_docs = true;
                            tL_chatBannedRights.embed_links = true;
                            tL_chatBannedRights.send_plain = true;
                            tL_chatBannedRights.send_messages = true;
                            tL_chatBannedRights.send_games = true;
                            tL_chatBannedRights.send_inline = true;
                            tL_chatBannedRights.send_gifs = true;
                            tL_chatBannedRights.pin_messages = true;
                            tL_chatBannedRights.edit_rank = true;
                            tL_chatBannedRights.send_reactions = true;
                            tL_chatBannedRights.send_polls = true;
                            tL_chatBannedRights.invite_users = true;
                            tL_chatBannedRights.manage_topics = true;
                            tL_chatBannedRights.change_info = true;
                        }
                        pf2 pf2Var = new pf2(j2, this.N, tL_chatAdminRights, this.E, tL_chatBannedRights, str, i4 == 1 ? 0 : 1, w, tLObject2 == null, null);
                        pf2Var.Y0 = new hh2(this, tLObject2);
                        presentFragment(pf2Var);
                        return;
                    }
                    w = false;
                }
                i2 = 2;
                if (i4 != 0) {
                }
                if (j2 == getUserConfig().e()) {
                }
            } else {
                if (E instanceof TLRPC.ChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
                    long C1 = pa7.C1(channelParticipant.peer);
                    TLRPC.TL_chatBannedRights tL_chatBannedRights6 = channelParticipant.banned_rights;
                    TLRPC.TL_chatAdminRights tL_chatAdminRights3 = channelParticipant.admin_rights;
                    String str2 = channelParticipant.rank;
                    boolean z14 = !((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) || channelParticipant.can_edit;
                    if ((E instanceof TLRPC.TL_channelParticipantCreator) && (tL_chatAdminRights3 = ((TLRPC.TL_channelParticipantCreator) E).admin_rights) == null) {
                        tL_chatAdminRights3 = new TLRPC.TL_chatAdminRights();
                        tL_chatAdminRights3.manage_ranks = true;
                        tL_chatAdminRights3.add_admins = true;
                        tL_chatAdminRights3.pin_messages = true;
                        tL_chatAdminRights3.manage_topics = true;
                        tL_chatAdminRights3.invite_users = true;
                        tL_chatAdminRights3.ban_users = true;
                        tL_chatAdminRights3.delete_messages = true;
                        tL_chatAdminRights3.edit_messages = true;
                        tL_chatAdminRights3.post_messages = true;
                        tL_chatAdminRights3.change_info = true;
                        if (!z3) {
                            tL_chatAdminRights3.manage_call = true;
                        }
                    }
                    tL_chatAdminRights = tL_chatAdminRights3;
                    tL_chatBannedRights = tL_chatBannedRights6;
                    tLObject2 = E;
                    z = z14;
                    j2 = C1;
                    str = str2;
                } else if (E instanceof TLRPC.ChatParticipant) {
                    long j3 = ((TLRPC.ChatParticipant) E).user_id;
                    boolean z15 = this.n.creator;
                    if (E instanceof TLRPC.TL_chatParticipantCreator) {
                        tL_chatAdminRights2 = new TLRPC.TL_chatAdminRights();
                        tL_chatAdminRights2.manage_ranks = true;
                        tL_chatAdminRights2.add_admins = true;
                        tL_chatAdminRights2.pin_messages = true;
                        tL_chatAdminRights2.manage_topics = true;
                        tL_chatAdminRights2.invite_users = true;
                        tL_chatAdminRights2.ban_users = true;
                        tL_chatAdminRights2.delete_messages = true;
                        tL_chatAdminRights2.edit_messages = true;
                        tL_chatAdminRights2.post_messages = true;
                        tL_chatAdminRights2.change_info = true;
                        if (!z3) {
                            tL_chatAdminRights2.manage_call = true;
                        }
                    } else {
                        tL_chatAdminRights2 = null;
                    }
                    tL_chatAdminRights = tL_chatAdminRights2;
                    tL_chatBannedRights = null;
                    tLObject2 = E;
                    z = z15;
                    str = "";
                    j2 = j3;
                } else {
                    str = "";
                    z = false;
                    tL_chatBannedRights = null;
                    tL_chatAdminRights = null;
                    tLObject2 = E;
                    j2 = 0;
                }
                if (j2 == 0) {
                }
            }
        } else {
            TLObject E2 = this.e.E(i);
            if (E2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E2;
                getMessagesController().j4(user, false, false);
                long j4 = user.id;
                int i8 = 0;
                while (true) {
                    if (i8 >= 3) {
                        tLObject = null;
                        break;
                    }
                    tLObject = (TLObject) (i8 == 0 ? wn6Var2 : i8 == 1 ? this.L : wn6Var).f(j4);
                    if (tLObject != null) {
                        break;
                    } else {
                        i8++;
                    }
                }
                j = j4;
            } else if ((E2 instanceof TLRPC.ChannelParticipant) || (E2 instanceof TLRPC.ChatParticipant)) {
                tLObject = E2;
                j = 0;
            } else {
                j = 0;
                tLObject = null;
            }
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                long C12 = pa7.C1(channelParticipant2.peer);
                boolean z16 = !((channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) || channelParticipant2.can_edit;
                TLRPC.TL_chatBannedRights tL_chatBannedRights7 = channelParticipant2.banned_rights;
                tL_chatAdminRights = channelParticipant2.admin_rights;
                tL_chatBannedRights = tL_chatBannedRights7;
                tLObject2 = tLObject;
                str = channelParticipant2.rank;
                z = z16;
                j2 = C12;
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                long j5 = ((TLRPC.ChatParticipant) tLObject).user_id;
                z = this.n.creator;
                j2 = j5;
                str = "";
                tLObject2 = tLObject;
                tL_chatBannedRights = null;
                tL_chatAdminRights = null;
            } else {
                j2 = j;
                tL_chatBannedRights = null;
                tL_chatAdminRights = null;
                str = "";
                z = tLObject == null;
                tLObject2 = tLObject;
            }
            if (j2 == 0) {
            }
        }
    }

    public final /* synthetic */ void t0(long j) {
        if (j != 0) {
            this.N = j;
            this.n = xi7.s1(this.currentAccount).M0(Long.valueOf(j));
            y0();
        }
    }

    public final void u0() {
        TLRPC.ChatFull chatFull;
        TLRPC.ChatParticipants chatParticipants;
        if (this.Q) {
            return;
        }
        int i = 0;
        this.J = false;
        this.I = false;
        boolean z = this.w;
        int i2 = this.O;
        wn6 wn6Var = this.L;
        ArrayList arrayList = this.G;
        wn6 wn6Var2 = this.M;
        ArrayList arrayList2 = this.H;
        wn6 wn6Var3 = this.K;
        ArrayList arrayList3 = this.F;
        if (z && i2 == 2) {
            this.Q = false;
            arrayList3.clear();
            arrayList.clear();
            arrayList2.clear();
            wn6Var3.b();
            wn6Var2.b();
            wn6Var.b();
            HashMap hashMap = sx2.r(this.currentAccount).h0;
            ArrayList arrayList4 = sx2.r(this.currentAccount).i0;
            int size = arrayList4.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList4.get(i3);
                i3++;
                ArrayList arrayList5 = (ArrayList) hashMap.get((String) obj);
                int size2 = arrayList5.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList5.get(i4);
                    i4++;
                    arrayList3.add(getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)));
                }
            }
            F0();
            wh2 wh2Var = this.a;
            if (wh2Var != null) {
                wh2Var.f();
                return;
            }
            return;
        }
        if (we2.T(this.n)) {
            this.Q = true;
            kbb kbbVar = this.b;
            if (kbbVar != null) {
                kbbVar.e(true, false);
            }
            wh2 wh2Var2 = this.a;
            if (wh2Var2 != null) {
                wh2Var2.f();
            }
            ArrayList v0 = v0();
            ArrayList arrayList6 = new ArrayList();
            yo1 yo1Var = new yo1(this, v0, arrayList6, (byte) 22);
            AtomicInteger atomicInteger = new AtomicInteger(0);
            for (int i5 = 0; i5 < v0.size(); i5++) {
                arrayList6.add(null);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest((TLObject) v0.get(i5), new nv0((Object) arrayList6, i5, (Object) atomicInteger, (Object) v0, (Object) yo1Var, (byte) 3)), this.classGuid);
            }
            return;
        }
        this.Q = false;
        arrayList3.clear();
        arrayList.clear();
        arrayList2.clear();
        wn6Var3.b();
        wn6Var2.b();
        wn6Var.b();
        if (i2 == 1) {
            TLRPC.ChatFull chatFull2 = this.r;
            if (chatFull2 != null && (chatParticipants = chatFull2.participants) != null) {
                int size3 = chatParticipants.participants.size();
                while (i < size3) {
                    TLRPC.ChatParticipant chatParticipant = this.r.participants.participants.get(i);
                    if ((chatParticipant instanceof TLRPC.TL_chatParticipantCreator) || (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                        arrayList3.add(chatParticipant);
                    }
                    wn6Var3.k(chatParticipant.user_id, chatParticipant);
                    i++;
                }
            }
        } else if (i2 == 2 && (chatFull = this.r) != null && chatFull.participants != null) {
            long j = getUserConfig().n;
            int size4 = this.r.participants.participants.size();
            while (i < size4) {
                TLRPC.ChatParticipant chatParticipant2 = this.r.participants.participants.get(i);
                int i6 = this.e1;
                if (i6 == 0 || chatParticipant2.user_id != j) {
                    if (i6 == 1) {
                        if (getContactsController().x(chatParticipant2.user_id)) {
                            arrayList2.add(chatParticipant2);
                            wn6Var2.k(chatParticipant2.user_id, chatParticipant2);
                        } else if (!bkc.z(getMessagesController().X1(Long.valueOf(chatParticipant2.user_id)))) {
                            arrayList3.add(chatParticipant2);
                            wn6Var3.k(chatParticipant2.user_id, chatParticipant2);
                        }
                    } else if (getContactsController().x(chatParticipant2.user_id)) {
                        arrayList2.add(chatParticipant2);
                        wn6Var2.k(chatParticipant2.user_id, chatParticipant2);
                    } else {
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(chatParticipant2.user_id));
                        if (X1 == null || !X1.bot) {
                            arrayList3.add(chatParticipant2);
                            wn6Var3.k(chatParticipant2.user_id, chatParticipant2);
                        } else {
                            arrayList.add(chatParticipant2);
                            wn6Var.k(chatParticipant2.user_id, chatParticipant2);
                        }
                    }
                }
                i++;
            }
        }
        wh2 wh2Var3 = this.a;
        if (wh2Var3 != null) {
            wh2Var3.f();
        }
        F0();
        wh2 wh2Var4 = this.a;
        if (wh2Var4 != null) {
            wh2Var4.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final ArrayList v0() {
        TLRPC.Chat chat;
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_channels_getParticipants);
        tL_channels_getParticipants.channel = getMessagesController().h1(this.N);
        int i = this.O;
        if (i == 0) {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsKicked();
        } else if (i == 1) {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        } else if (i == 2) {
            TLRPC.ChatFull chatFull = this.r;
            if (chatFull == null || chatFull.participants_count > 200 || (chat = this.n) == null || !chat.megagroup) {
                boolean z = this.J;
                if (this.e1 == 1) {
                    if (z) {
                        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                    } else {
                        this.k1 = 2;
                        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
                        this.J = true;
                        arrayList.addAll(v0());
                    }
                } else if (!z) {
                    this.k1 = 3;
                    tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
                    this.J = true;
                    arrayList.addAll(v0());
                } else if (this.I) {
                    tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                } else {
                    tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsBots();
                    this.I = true;
                    arrayList.addAll(v0());
                }
            } else {
                tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
            }
        } else if (i == 3) {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsBanned();
        }
        tL_channels_getParticipants.filter.q = "";
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = dv7.d3;
        return arrayList;
    }

    public final void w0(TLRPC.User user) {
        wn6 wn6Var;
        ArrayList arrayList;
        boolean z;
        UndoView undoView = this.h;
        long j = -this.N;
        boolean z2 = this.s;
        undoView.m(j, user, z2 ? 9 : 10);
        this.n.creator = false;
        int i = 0;
        boolean z3 = false;
        while (true) {
            wn6Var = this.K;
            arrayList = this.F;
            if (i >= 3) {
                break;
            }
            boolean z4 = true;
            if (i == 0) {
                wn6Var = this.M;
                arrayList = this.H;
            } else if (i == 1) {
                wn6Var = this.L;
                arrayList = this.G;
            }
            TLObject tLObject = (TLObject) wn6Var.f(user.id);
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator = new TLRPC.TL_channelParticipantCreator();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_channelParticipantCreator.peer = tL_peerUser;
                long j2 = user.id;
                tL_peerUser.user_id = j2;
                wn6Var.k(j2, tL_channelParticipantCreator);
                int indexOf = arrayList.indexOf(tLObject);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_channelParticipantCreator);
                }
                z3 = true;
                z = true;
            } else {
                z = false;
            }
            long e = getUserConfig().e();
            TLObject tLObject2 = (TLObject) wn6Var.f(e);
            if (tLObject2 instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                tL_channelParticipantAdmin.peer = tL_peerUser2;
                tL_peerUser2.user_id = e;
                tL_channelParticipantAdmin.self = true;
                tL_channelParticipantAdmin.inviter_id = e;
                tL_channelParticipantAdmin.promoted_by = e;
                tL_channelParticipantAdmin.date = (int) (System.currentTimeMillis() / 1000);
                TLRPC.TL_chatAdminRights tL_chatAdminRights = new TLRPC.TL_chatAdminRights();
                tL_channelParticipantAdmin.admin_rights = tL_chatAdminRights;
                tL_chatAdminRights.add_admins = true;
                tL_chatAdminRights.manage_ranks = true;
                tL_chatAdminRights.pin_messages = true;
                tL_chatAdminRights.manage_topics = true;
                tL_chatAdminRights.invite_users = true;
                tL_chatAdminRights.ban_users = true;
                tL_chatAdminRights.delete_messages = true;
                tL_chatAdminRights.edit_messages = true;
                tL_chatAdminRights.post_messages = true;
                tL_chatAdminRights.change_info = true;
                if (!z2) {
                    tL_chatAdminRights.manage_call = true;
                }
                wn6Var.k(e, tL_channelParticipantAdmin);
                int indexOf2 = arrayList.indexOf(tLObject2);
                if (indexOf2 >= 0) {
                    arrayList.set(indexOf2, tL_channelParticipantAdmin);
                }
            } else {
                z4 = z;
            }
            if (z4) {
                Collections.sort(arrayList, new wa((byte) 27));
            }
            i++;
        }
        if (!z3) {
            TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator2 = new TLRPC.TL_channelParticipantCreator();
            TLRPC.TL_peerUser tL_peerUser3 = new TLRPC.TL_peerUser();
            tL_channelParticipantCreator2.peer = tL_peerUser3;
            long j3 = user.id;
            tL_peerUser3.user_id = j3;
            wn6Var.k(j3, tL_channelParticipantCreator2);
            arrayList.add(tL_channelParticipantCreator2);
            Collections.sort(arrayList, new wa((byte) 26));
            F0();
        }
        this.a.f();
        th2 th2Var = this.m1;
        if (th2Var != null) {
            th2Var.a(user);
        }
    }

    public final void x0(long j, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, int i, boolean z2) {
        pf2 pf2Var = new pf2(j, this.N, tL_chatAdminRights, this.E, tL_chatBannedRights, str, i, z, tLObject == null, null);
        pf2Var.Y0 = new kh2(this, tLObject, j, z2);
        presentFragment(pf2Var, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0165, code lost:
    
        if ((r15 && r6.w1) != r6.u1) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0() {
        ai2 ai2Var;
        TLRPC.ChatFull chatFull;
        byte b = 0;
        byte b2 = 1;
        int i = this.O;
        if (i == 3) {
            TLRPC.Chat chat = this.n;
            if (chat.creator && !we2.T(chat) && ((this.p1 != this.q1 || this.y1) && this.r != null)) {
                xi7.s1(this.currentAccount).R(getParentActivity(), this.N, this, new dh2(this, b), null);
                return;
            }
            ai2Var = this;
            if (!we2.D(ai2Var.E).equals(ai2Var.y)) {
                ai2Var.getMessagesController().V4(ai2Var.N, ai2Var.E, we2.T(ai2Var.n), ai2Var);
                TLRPC.Chat M0 = ai2Var.getMessagesController().M0(Long.valueOf(ai2Var.N));
                if (M0 != null) {
                    M0.default_banned_rights = ai2Var.E;
                }
            }
            int i2 = ai2Var.p1;
            if (i2 != ai2Var.q1 && (chatFull = ai2Var.r) != null) {
                chatFull.slowmode_seconds = n0(i2);
                ai2Var.r.flags |= 131072;
                xi7 messagesController = ai2Var.getMessagesController();
                long j = ai2Var.N;
                int i3 = ai2Var.r.slowmode_seconds;
                messagesController.getClass();
                TLRPC.TL_channels_toggleSlowMode tL_channels_toggleSlowMode = new TLRPC.TL_channels_toggleSlowMode();
                tL_channels_toggleSlowMode.seconds = i3;
                tL_channels_toggleSlowMode.channel = messagesController.h1(j);
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleSlowMode, new fd7(messagesController, j, (byte) 13));
            }
            boolean z = ai2Var.y1;
            if (z != ai2Var.x1 || (z && ai2Var.z1 != ai2Var.A1)) {
                TL_stars.updatePaidMessagesPrice updatepaidmessagesprice = new TL_stars.updatePaidMessagesPrice();
                updatepaidmessagesprice.channel = ai2Var.getMessagesController().h1(ai2Var.N);
                updatepaidmessagesprice.send_paid_messages_stars = ai2Var.y1 ? ai2Var.A1 : 0L;
                ai2Var.getConnectionsManager().sendRequest(updatepaidmessagesprice, new wg2(b2));
                TLRPC.Chat M02 = ai2Var.getMessagesController().M0(Long.valueOf(ai2Var.N));
                if (M02 != null) {
                    boolean z2 = ai2Var.y1;
                    int i4 = M02.flags2;
                    if (z2) {
                        M02.flags2 = i4 | TLObject.FLAG_14;
                        M02.send_paid_messages_stars = ai2Var.A1;
                    } else {
                        M02.flags2 = i4 & (-16385);
                        M02.send_paid_messages_stars = 0L;
                    }
                    ai2Var.getMessagesController().b4(M02, true);
                }
            }
            if (ai2Var.p0()) {
                boolean z3 = ai2Var.r1 && ai2Var.r0();
                int i5 = ai2Var.s1;
                if (z3) {
                    if (i5 == 0) {
                        ai2Var.getMessagesController().R4(1, ai2Var.N);
                    }
                    ai2Var.getMessagesController().R4(ai2Var.s1, ai2Var.N);
                } else {
                    if (i5 != 0) {
                        ai2Var.getMessagesController().R4(0, ai2Var.N);
                    }
                    ai2Var.getMessagesController().R4(ai2Var.s1, ai2Var.N);
                }
            }
        } else {
            ai2Var = this;
            if (i == 1) {
                boolean z4 = ai2Var.v1;
                if (z4 == ai2Var.t1) {
                }
                xi7 messagesController2 = ai2Var.getMessagesController();
                long j2 = ai2Var.N;
                boolean z5 = ai2Var.v1;
                boolean z6 = z5 && ai2Var.w1;
                TLRPC.Chat M03 = messagesController2.M0(Long.valueOf(j2));
                if (M03 != null) {
                    M03.signatures = z5;
                    M03.signature_profiles = z6;
                    messagesController2.b4(M03, true);
                }
                TLRPC.TL_channels_toggleSignatures tL_channels_toggleSignatures = new TLRPC.TL_channels_toggleSignatures();
                tL_channels_toggleSignatures.channel = messagesController2.h1(j2);
                tL_channels_toggleSignatures.signatures_enabled = z5;
                tL_channels_toggleSignatures.profiles_enabled = z6;
                messagesController2.getConnectionsManager().sendRequest(tL_channels_toggleSignatures, new id7(messagesController2, (byte) 11), 64);
                messagesController2.getNotificationCenter().k(dv7.H3, Long.valueOf(-j2));
            }
        }
        ai2Var.finishFragment();
    }

    public final void z0(long j) {
        wn6 wn6Var;
        ArrayList arrayList;
        TLRPC.ChatFull chatFull;
        uh2 A0 = A0();
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                wn6Var = this.M;
                arrayList = this.H;
            } else if (i == 1) {
                wn6Var = this.L;
                arrayList = this.G;
            } else {
                wn6Var = this.K;
                arrayList = this.F;
            }
            TLObject tLObject = (TLObject) wn6Var.f(j);
            if (tLObject != null) {
                wn6Var.l(j);
                arrayList.remove(tLObject);
                if (this.O == 0 && (chatFull = this.r) != null) {
                    chatFull.kicked_count--;
                }
                z = true;
            }
        }
        if (z) {
            D0(A0);
        }
        mf9 adapter = this.c.getAdapter();
        zh2 zh2Var = this.e;
        if (adapter == zh2Var) {
            p3a p3aVar = zh2Var.h;
            Object f = p3aVar.f.f(j);
            if (f != null) {
                p3aVar.e.remove(f);
            }
            Object f2 = p3aVar.h.f(j);
            if (f2 != null) {
                p3aVar.g.remove(f2);
            }
            Object f3 = zh2Var.e.f(j);
            if (f3 != null) {
                zh2Var.d.remove(f3);
            }
            zh2Var.f();
        }
    }
}

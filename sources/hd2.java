// default package

import android.animation.ValueAnimator;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class hd2 extends e implements fq7 {
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public boolean E0;
    public int F0;
    public int G0;
    public final int H;
    public int H0;
    public final boolean I;
    public int I0;
    public final boolean J;
    public int J0;
    public final boolean K;
    public int K0;
    public boolean L;
    public int L0;
    public final boolean M;
    public int M0;
    public float N;
    public int N0;
    public boolean O;
    public int O0;
    public final boolean P;
    public int P0;
    public final klb Q;
    public int Q0;
    public final klb R;
    public int R0;
    public mlb S;
    public boolean S0;
    public final mlb T;
    public int T0;
    public boolean U;
    public int U0;
    public final String V;
    public int V0;
    public String W;
    public int W0;
    public final String X;
    public boolean X0;
    public final boolean Y;
    public int Y0;
    public int Z;
    public int Z0;
    public gd2 a;
    public int a0;
    public int a1;
    public pv b;
    public int b0;
    public ed2 b1;
    public nt c;
    public int c0;
    public final String c1;
    public FrameLayout d;
    public int d0;
    public final boolean d1;
    public FrameLayout e;
    public int e0;
    public final boolean e1;
    public xo f;
    public int f0;
    public ValueAnimator f1;
    public int g0;
    public vja h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public long n;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public boolean r;
    public int r0;
    public long s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public final w8d w;
    public int w0;
    public jlb x;
    public int x0;
    public nlb y;
    public int y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd2(long j, long j2, klb klbVar, mlb mlbVar, mlb mlbVar2, String str, int i, boolean z, boolean z2, String str2) {
        super(null);
        klb klbVar2;
        boolean z3;
        boolean z4;
        x8d c2;
        mlb mlbVar3;
        klb klbVar3 = klbVar;
        this.L = false;
        this.N = 0.0f;
        this.O = false;
        this.P = false;
        this.V = "";
        this.d1 = z2;
        this.s = j2;
        w8d b2 = rd7.w1(this.currentAccount).b2(Long.valueOf(j));
        this.w = b2;
        this.H = i;
        this.M = z;
        boolean z5 = true;
        boolean z6 = !z;
        this.X0 = z6;
        this.S0 = z6;
        this.c1 = str2;
        this.x = getMessagesController().O0(Long.valueOf(this.s));
        this.y = getMessagesController().P0(this.s);
        this.Y = b2 != null && b2.bot_guard;
        String str3 = str != null ? str : "";
        this.W = str3;
        this.X = str3;
        this.J = lc2.Y(this.x);
        jlb jlbVar = this.x;
        if (jlbVar != null) {
            this.I = lc2.T(jlbVar) && !this.x.megagroup;
            this.K = lc2.c0(this.x);
            jlbVar = this.x;
            this.R = jlbVar.admin_rights;
        }
        if (this.R == null) {
            this.R = k0(i != 2 || (jlbVar != null && jlbVar.creator));
        }
        if (i == 0 || i == 2) {
            if (i == 2 && (c2 = getMessagesController().c2(j)) != null) {
                klb klbVar4 = this.I ? c2.bot_broadcast_admin_rights : c2.bot_group_admin_rights;
                if (klbVar4 != null) {
                    if (klbVar3 == null) {
                        klbVar3 = klbVar4;
                    } else {
                        klbVar3.ban_users = klbVar3.ban_users || klbVar4.ban_users;
                        klbVar3.add_admins = klbVar3.add_admins || klbVar4.add_admins;
                        klbVar3.post_messages = klbVar3.post_messages || klbVar4.post_messages;
                        klbVar3.pin_messages = klbVar3.pin_messages || klbVar4.pin_messages;
                        klbVar3.manage_ranks = klbVar3.manage_ranks || klbVar4.manage_ranks;
                        klbVar3.delete_messages = klbVar3.delete_messages || klbVar4.delete_messages;
                        klbVar3.change_info = klbVar3.change_info || klbVar4.change_info;
                        klbVar3.anonymous = klbVar3.anonymous || klbVar4.anonymous;
                        klbVar3.edit_messages = klbVar3.edit_messages || klbVar4.edit_messages;
                        klbVar3.manage_call = klbVar3.manage_call || klbVar4.manage_call;
                        klbVar3.manage_topics = klbVar3.manage_topics || klbVar4.manage_topics;
                        klbVar3.post_stories = klbVar3.post_stories || klbVar4.post_stories;
                        klbVar3.edit_stories = klbVar3.edit_stories || klbVar4.edit_stories;
                        klbVar3.delete_stories = klbVar3.delete_stories || klbVar4.delete_stories;
                        klbVar3.manage_direct_messages = klbVar3.manage_direct_messages || klbVar4.manage_direct_messages;
                        klbVar3.manage_welcome_messages = klbVar3.manage_welcome_messages || klbVar4.manage_welcome_messages;
                        klbVar3.manage_linked_peers = klbVar3.manage_linked_peers || klbVar4.manage_linked_peers;
                        klbVar3.other = klbVar3.other || klbVar4.other;
                    }
                }
            }
            if (klbVar3 == null) {
                this.P = false;
                if (i == 2) {
                    klbVar2 = k0(false);
                    this.Q = klbVar2;
                    boolean z7 = this.I;
                    this.O = z7;
                    this.N = z7 ? 1.0f : 0.0f;
                    this.e1 = false;
                } else {
                    klbVar2 = new klb();
                    this.Q = klbVar2;
                    klb klbVar5 = this.R;
                    klbVar2.change_info = klbVar5.change_info;
                    klbVar2.post_messages = klbVar5.post_messages;
                    klbVar2.edit_messages = klbVar5.edit_messages;
                    klbVar2.delete_messages = klbVar5.delete_messages;
                    klbVar2.manage_call = klbVar5.manage_call;
                    klbVar2.ban_users = klbVar5.ban_users;
                    klbVar2.invite_users = klbVar5.invite_users;
                    klbVar2.pin_messages = klbVar5.pin_messages;
                    klbVar2.manage_ranks = klbVar5.manage_ranks;
                    klbVar2.manage_topics = klbVar5.manage_topics;
                    klbVar2.post_stories = klbVar5.post_stories;
                    klbVar2.edit_stories = klbVar5.edit_stories;
                    klbVar2.delete_stories = klbVar5.delete_stories;
                    klbVar2.manage_direct_messages = klbVar5.manage_direct_messages;
                    klbVar2.manage_welcome_messages = klbVar5.manage_welcome_messages;
                    klbVar2.manage_linked_peers = klbVar5.manage_linked_peers;
                    klbVar2.other = klbVar5.other;
                    this.e1 = false;
                }
            } else {
                this.P = true;
                klb klbVar6 = new klb();
                this.Q = klbVar6;
                boolean z8 = klbVar3.change_info;
                klbVar6.change_info = z8;
                boolean z9 = klbVar3.post_messages;
                klbVar6.post_messages = z9;
                boolean z10 = klbVar3.edit_messages;
                klbVar6.edit_messages = z10;
                boolean z11 = klbVar3.delete_messages;
                klbVar6.delete_messages = z11;
                boolean z12 = klbVar3.manage_call;
                klbVar6.manage_call = z12;
                boolean z13 = klbVar3.ban_users;
                klbVar6.ban_users = z13;
                boolean z14 = klbVar3.invite_users;
                klbVar6.invite_users = z14;
                boolean z15 = klbVar3.pin_messages;
                klbVar6.pin_messages = z15;
                boolean z16 = klbVar3.manage_ranks;
                klbVar6.manage_ranks = z16;
                boolean z17 = klbVar3.manage_topics;
                klbVar6.manage_topics = z17;
                klbVar6.post_stories = klbVar3.post_stories;
                klbVar6.edit_stories = klbVar3.edit_stories;
                klbVar6.delete_stories = klbVar3.delete_stories;
                boolean z18 = klbVar3.manage_direct_messages;
                klbVar6.manage_direct_messages = z18;
                boolean z19 = klbVar3.manage_welcome_messages;
                klbVar6.manage_welcome_messages = z19;
                boolean z20 = klbVar3.manage_linked_peers;
                klbVar6.manage_linked_peers = z20;
                boolean z21 = klbVar3.add_admins;
                klbVar6.add_admins = z21;
                boolean z22 = klbVar3.anonymous;
                klbVar6.anonymous = z22;
                boolean z23 = klbVar3.other;
                klbVar6.other = z23;
                boolean z24 = z8 || z9 || z18 || z19 || z10 || z11 || z13 || z14 || z20 || z15 || z16 || z21 || z12 || z22 || z17 || z23;
                this.e1 = z24;
                if (i == 2) {
                    boolean z25 = this.I || z24;
                    this.O = z25;
                    this.N = z25 ? 1.0f : 0.0f;
                    this.e1 = false;
                }
                klbVar2 = klbVar6;
            }
            jlb jlbVar2 = this.x;
            if (jlbVar2 != null) {
                this.T = jlbVar2.default_banned_rights;
            }
            if (this.T == null) {
                mlb mlbVar4 = new mlb();
                this.T = mlbVar4;
                mlbVar4.view_messages = false;
                mlbVar4.send_media = false;
                mlbVar4.send_messages = false;
                mlbVar4.embed_links = false;
                mlbVar4.send_stickers = false;
                mlbVar4.send_gifs = false;
                mlbVar4.send_games = false;
                mlbVar4.send_inline = false;
                mlbVar4.send_polls = false;
                mlbVar4.invite_users = false;
                mlbVar4.change_info = false;
                mlbVar4.pin_messages = false;
                mlbVar4.manage_topics = false;
                mlbVar4.send_plain = false;
                mlbVar4.send_videos = false;
                mlbVar4.send_photos = false;
                mlbVar4.send_audios = false;
                mlbVar4.send_docs = false;
                mlbVar4.send_voices = false;
                mlbVar4.send_roundvideos = false;
                mlbVar4.edit_rank = false;
                mlbVar4.send_reactions = false;
            }
            mlb mlbVar5 = this.T;
            if (mlbVar5.change_info || this.I) {
                z3 = true;
            } else {
                z3 = true;
                klbVar2.change_info = true;
            }
            if (!mlbVar5.pin_messages) {
                klbVar2.pin_messages = z3;
            }
            z4 = false;
        } else {
            if (i == 1) {
                this.T = mlbVar;
                if (mlbVar == null) {
                    mlbVar3 = new mlb();
                    this.T = mlbVar3;
                    mlbVar3.view_messages = false;
                    mlbVar3.send_media = false;
                    mlbVar3.send_messages = false;
                    mlbVar3.embed_links = false;
                    mlbVar3.send_stickers = false;
                    mlbVar3.send_gifs = false;
                    mlbVar3.send_games = false;
                    mlbVar3.send_inline = false;
                    mlbVar3.send_polls = false;
                    mlbVar3.invite_users = false;
                    mlbVar3.change_info = false;
                    mlbVar3.pin_messages = false;
                    mlbVar3.manage_topics = false;
                    mlbVar3.send_plain = false;
                    mlbVar3.send_videos = false;
                    mlbVar3.send_photos = false;
                    mlbVar3.send_audios = false;
                    mlbVar3.send_docs = false;
                    mlbVar3.send_voices = false;
                    mlbVar3.send_roundvideos = false;
                    mlbVar3.edit_rank = false;
                    mlbVar3.send_reactions = false;
                } else {
                    mlbVar3 = mlbVar;
                }
                mlb mlbVar6 = new mlb();
                this.S = mlbVar6;
                if (mlbVar2 == null) {
                    mlbVar6.view_messages = false;
                    mlbVar6.send_media = false;
                    mlbVar6.send_messages = false;
                    mlbVar6.embed_links = false;
                    mlbVar6.send_stickers = false;
                    mlbVar6.send_gifs = false;
                    mlbVar6.send_games = false;
                    mlbVar6.send_inline = false;
                    mlbVar6.send_polls = false;
                    mlbVar6.invite_users = false;
                    mlbVar6.change_info = false;
                    mlbVar6.pin_messages = false;
                    mlbVar6.manage_topics = false;
                    mlbVar6.edit_rank = false;
                    mlbVar6.send_reactions = false;
                } else {
                    mlbVar6.view_messages = mlbVar2.view_messages;
                    mlbVar6.send_messages = mlbVar2.send_messages;
                    mlbVar6.send_media = mlbVar2.send_media;
                    mlbVar6.send_stickers = mlbVar2.send_stickers;
                    mlbVar6.send_gifs = mlbVar2.send_gifs;
                    mlbVar6.send_games = mlbVar2.send_games;
                    mlbVar6.send_inline = mlbVar2.send_inline;
                    mlbVar6.embed_links = mlbVar2.embed_links;
                    mlbVar6.send_polls = mlbVar2.send_polls;
                    mlbVar6.invite_users = mlbVar2.invite_users;
                    mlbVar6.change_info = mlbVar2.change_info;
                    mlbVar6.pin_messages = mlbVar2.pin_messages;
                    mlbVar6.until_date = mlbVar2.until_date;
                    mlbVar6.manage_topics = mlbVar2.manage_topics;
                    mlbVar6.send_photos = mlbVar2.send_photos;
                    mlbVar6.send_videos = mlbVar2.send_videos;
                    mlbVar6.send_roundvideos = mlbVar2.send_roundvideos;
                    mlbVar6.send_audios = mlbVar2.send_audios;
                    mlbVar6.send_voices = mlbVar2.send_voices;
                    mlbVar6.send_docs = mlbVar2.send_docs;
                    mlbVar6 = this.S;
                    mlbVar6.send_plain = mlbVar2.send_plain;
                    mlbVar6.edit_rank = mlbVar2.edit_rank;
                    mlbVar6.send_reactions = mlbVar2.send_reactions;
                }
                if (mlbVar3.view_messages) {
                    mlbVar6.view_messages = true;
                }
                if (mlbVar3.send_messages) {
                    mlbVar6.send_messages = true;
                }
                if (mlbVar3.send_media) {
                    mlbVar6.send_media = true;
                }
                if (mlbVar3.send_stickers) {
                    mlbVar6.send_stickers = true;
                }
                if (mlbVar3.send_gifs) {
                    mlbVar6.send_gifs = true;
                }
                if (mlbVar3.send_games) {
                    mlbVar6.send_games = true;
                }
                if (mlbVar3.send_inline) {
                    mlbVar6.send_inline = true;
                }
                if (mlbVar3.embed_links) {
                    mlbVar6.embed_links = true;
                }
                if (mlbVar3.send_polls) {
                    mlbVar6.send_polls = true;
                }
                if (mlbVar3.invite_users) {
                    mlbVar6.invite_users = true;
                }
                if (mlbVar3.change_info) {
                    mlbVar6.change_info = true;
                }
                if (mlbVar3.pin_messages) {
                    mlbVar6.pin_messages = true;
                }
                if (mlbVar3.edit_rank) {
                    mlbVar6.edit_rank = true;
                }
                if (mlbVar3.send_reactions) {
                    mlbVar6.send_reactions = true;
                }
                if (mlbVar3.manage_topics) {
                    mlbVar6.manage_topics = true;
                }
                if (mlbVar3.send_photos) {
                    mlbVar6.send_photos = true;
                }
                if (mlbVar3.send_videos) {
                    mlbVar6.send_videos = true;
                }
                if (mlbVar3.send_audios) {
                    mlbVar6.send_audios = true;
                }
                if (mlbVar3.send_docs) {
                    mlbVar6.send_docs = true;
                }
                if (mlbVar3.send_voices) {
                    mlbVar6.send_voices = true;
                }
                if (mlbVar3.send_roundvideos) {
                    mlbVar6.send_roundvideos = true;
                }
                if (mlbVar3.send_plain) {
                    mlbVar6.send_plain = true;
                }
                this.V = lc2.D(mlbVar6);
                if (mlbVar2 != null && mlbVar2.view_messages) {
                    z5 = false;
                }
                this.e1 = z5;
            }
            z4 = false;
        }
        A0(z4);
    }

    public static klb k0(boolean z) {
        klb klbVar = new klb();
        klbVar.manage_linked_peers = z;
        klbVar.manage_ranks = z;
        klbVar.manage_welcome_messages = z;
        klbVar.manage_direct_messages = z;
        klbVar.delete_stories = z;
        klbVar.edit_stories = z;
        klbVar.post_stories = z;
        klbVar.manage_topics = z;
        klbVar.manage_call = z;
        klbVar.add_admins = z;
        klbVar.pin_messages = z;
        klbVar.invite_users = z;
        klbVar.ban_users = z;
        klbVar.delete_messages = z;
        klbVar.edit_messages = z;
        klbVar.post_messages = z;
        klbVar.change_info = z;
        return klbVar;
    }

    public static klb x0(klb klbVar, klb klbVar2) {
        klb klbVar3 = new klb();
        boolean z = true;
        klbVar3.change_info = klbVar.change_info || klbVar2.change_info;
        klbVar3.post_messages = klbVar.post_messages || klbVar2.post_messages;
        klbVar3.edit_messages = klbVar.edit_messages || klbVar2.edit_messages;
        klbVar3.delete_messages = klbVar.delete_messages || klbVar2.delete_messages;
        klbVar3.ban_users = klbVar.ban_users || klbVar2.ban_users;
        klbVar3.invite_users = klbVar.invite_users || klbVar2.invite_users;
        klbVar3.pin_messages = klbVar.pin_messages || klbVar2.pin_messages;
        klbVar3.manage_ranks = klbVar.manage_ranks || klbVar2.manage_ranks;
        klbVar3.add_admins = klbVar.add_admins || klbVar2.add_admins;
        klbVar3.manage_call = klbVar.manage_call || klbVar2.manage_call;
        klbVar3.manage_topics = klbVar.manage_topics || klbVar2.manage_topics;
        klbVar3.post_stories = klbVar.post_stories || klbVar2.post_stories;
        klbVar3.edit_stories = klbVar.edit_stories || klbVar2.edit_stories;
        klbVar3.delete_stories = klbVar.delete_stories || klbVar2.delete_stories;
        klbVar3.manage_direct_messages = klbVar.manage_direct_messages || klbVar2.manage_direct_messages;
        klbVar3.manage_welcome_messages = klbVar.manage_welcome_messages || klbVar2.manage_welcome_messages;
        if (!klbVar.manage_linked_peers && !klbVar2.manage_linked_peers) {
            z = false;
        }
        klbVar3.manage_linked_peers = z;
        return klbVar3;
    }

    public final void A0(boolean z) {
        int i;
        int i2;
        int min = Math.min(this.w0, this.x0);
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.o0 = -1;
        this.p0 = -1;
        this.s0 = -1;
        this.t0 = -1;
        this.u0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.x0 = -1;
        this.y0 = -1;
        this.z0 = -1;
        this.A0 = -1;
        this.C0 = -1;
        this.D0 = -1;
        this.R0 = -1;
        this.T0 = -1;
        this.U0 = -1;
        this.V0 = -1;
        this.W0 = -1;
        this.Y0 = -1;
        this.Z0 = -1;
        this.a1 = -1;
        this.F0 = -1;
        this.G0 = -1;
        this.H0 = -1;
        this.I0 = -1;
        this.J0 = -1;
        this.K0 = -1;
        this.L0 = -1;
        this.M0 = -1;
        this.N0 = -1;
        this.O0 = -1;
        this.P0 = -1;
        this.Q0 = -1;
        this.B0 = -1;
        this.q0 = -1;
        this.r0 = -1;
        int i3 = 3;
        this.Z = 3;
        int i4 = 8;
        boolean z2 = this.J;
        boolean z3 = this.I;
        boolean z4 = this.K;
        int i5 = this.H;
        if (i5 == 0 || i5 == 2) {
            if (z2) {
                this.b0 = 3;
                this.r0 = 4;
                this.h0 = 5;
                this.Z = 7;
                this.j0 = 6;
                i3 = 7;
            } else if (z3) {
                this.b0 = 3;
                this.Z = 5;
                this.R0 = 4;
                if (this.S0) {
                    this.T0 = 5;
                    this.U0 = 6;
                    this.Z = 8;
                    this.V0 = 7;
                } else {
                    i4 = 5;
                }
                int i6 = i4 + 1;
                this.Z = i6;
                this.W0 = i4;
                if (this.X0) {
                    this.Y0 = i6;
                    int i7 = i4 + 3;
                    this.Z0 = i4 + 2;
                    int i8 = i4 + 4;
                    this.Z = i8;
                    this.a1 = i7;
                    i6 = i8;
                }
                this.d0 = i6;
                this.e0 = i6 + 1;
                this.k0 = i6 + 2;
                this.O0 = i6 + 3;
                int i9 = i6 + 5;
                this.h0 = i6 + 4;
                i3 = i6 + 6;
                this.Z = i3;
                this.j0 = i9;
            } else {
                if (i5 == 2) {
                    this.Z = 4;
                    this.a0 = 3;
                    i3 = 4;
                }
                this.b0 = i3;
                this.g0 = i3 + 1;
                this.j0 = i3 + 2;
                this.k0 = i3 + 3;
                int i10 = i3 + 5;
                this.Z = i10;
                this.l0 = i3 + 4;
                if (i5 != 2) {
                    this.Z = i3 + 6;
                    this.m0 = i10;
                }
                if (lc2.T(this.x)) {
                    int i11 = this.Z;
                    int i12 = i11 + 1;
                    this.Z = i12;
                    this.W0 = i11;
                    if (this.X0) {
                        this.Y0 = i12;
                        this.Z0 = i11 + 2;
                        this.Z = i11 + 4;
                        this.a1 = i11 + 3;
                    }
                }
                int i13 = this.Z;
                this.e0 = i13;
                this.O0 = i13 + 1;
                this.h0 = i13 + 2;
                int i14 = i13 + 4;
                this.Z = i14;
                this.i0 = i13 + 3;
                if (z4) {
                    i3 = i13 + 5;
                    this.Z = i3;
                    this.q0 = i14;
                } else {
                    i3 = i14;
                }
                if (this.Y) {
                    int i15 = i3 + 1;
                    this.o0 = i3;
                    i3 += 2;
                    this.Z = i3;
                    this.p0 = i15;
                }
            }
        } else if (i5 == 1) {
            this.C0 = 3;
            this.Z = 5;
            this.D0 = 4;
            if (this.E0) {
                this.F0 = 5;
                this.G0 = 6;
                this.I0 = 7;
                this.H0 = 8;
                this.J0 = 9;
                this.K0 = 10;
                this.L0 = 11;
                this.M0 = 12;
                this.N0 = 13;
                i2 = 15;
                this.Z = 15;
                this.n0 = 14;
            } else {
                i2 = 5;
            }
            this.k0 = i2;
            this.l0 = i2 + 1;
            this.m0 = i2 + 2;
            int i16 = i2 + 4;
            this.Z = i16;
            this.b0 = i2 + 3;
            if (z4) {
                int i17 = i2 + 5;
                this.Z = i17;
                this.q0 = i16;
                i16 = i17;
            }
            this.P0 = i16;
            int i18 = i16 + 2;
            this.Z = i18;
            this.Q0 = i16 + 1;
            i3 = i18;
        }
        boolean z5 = this.M;
        w8d w8dVar = this.w;
        if (z5) {
            if (!z3 && (i5 == 0 || ((i5 == 2 && this.O) || i5 == 1))) {
                this.s0 = i3;
                int i19 = i3 + 2;
                this.z0 = i3 + 1;
                i3 += 3;
                this.Z = i3;
                this.A0 = i19;
            }
            jlb jlbVar = this.x;
            if (jlbVar != null && jlbVar.creator && i5 == 0) {
                klb klbVar = this.Q;
                if (!z3 ? !(!klbVar.change_info || !klbVar.delete_messages || !klbVar.ban_users || !klbVar.invite_users || !klbVar.pin_messages || !klbVar.manage_ranks || !klbVar.add_admins || !klbVar.manage_call || ((z4 && !klbVar.manage_topics) || !klbVar.manage_welcome_messages)) : !(!klbVar.change_info || !klbVar.post_messages || !klbVar.edit_messages || !klbVar.delete_messages || !klbVar.invite_users || !klbVar.add_admins || !klbVar.manage_call || !klbVar.post_stories || !klbVar.edit_stories || !klbVar.delete_stories || !klbVar.manage_direct_messages || !klbVar.manage_welcome_messages)) {
                    if (!w8dVar.bot && !z2) {
                        int i20 = this.s0;
                        if (i20 == -1) {
                            int i21 = i3 + 1;
                            this.Z = i21;
                            this.w0 = i3;
                            i3 = i21;
                        }
                        int i22 = i3 + 1;
                        this.Z = i22;
                        this.x0 = i3;
                        if (i20 != -1) {
                            i3 += 2;
                            this.Z = i3;
                            this.w0 = i22;
                        } else {
                            i3 = i22;
                        }
                    }
                }
            }
            if (this.e1) {
                if (this.s0 == -1) {
                    int i23 = i3 + 1;
                    this.Z = i23;
                    this.s0 = i3;
                    i3 = i23;
                }
                int i24 = i3 + 1;
                this.t0 = i3;
                i3 += 2;
                this.Z = i3;
                this.u0 = i24;
            }
        } else {
            if (i5 != 0) {
                i = i3 + 1;
                this.Z = i;
                this.s0 = i3;
            } else if (z3 || (this.W.isEmpty() && !(this.x.creator && hif.D(w8dVar)))) {
                int i25 = this.Z;
                i = i25 + 1;
                this.Z = i;
                this.v0 = i25;
            } else {
                int i26 = this.Z;
                this.s0 = i26;
                this.Z = i26 + 2;
                this.z0 = i26 + 1;
                if (this.x.creator && hif.D(w8dVar)) {
                    int i27 = this.Z;
                    i = i27 + 1;
                    this.Z = i;
                    this.A0 = i27;
                } else {
                    int i28 = this.Z;
                    i = i28 + 1;
                    this.Z = i;
                    this.v0 = i28;
                }
            }
            i3 = i;
        }
        if (i5 == 2) {
            this.Z = i3 + 1;
            this.B0 = i3;
        }
        if (z) {
            int i29 = this.w0;
            if (min == -1) {
                if (i29 != -1) {
                    this.a.p(Math.min(i29, this.x0), 2);
                }
            } else if (i29 == -1) {
                this.a.q(min, 2);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.y5));
        hashSet.add(Integer.valueOf(eve.x5));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.B6));
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.j7));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        sja sjaVar = this.simpleActionBar;
        int i2 = this.H;
        if (i2 == 0) {
            sjaVar.setTitle(md6.M0(2131751255, null));
        } else if (i2 == 2) {
            sjaVar.setTitle(md6.M0(2131754456, null));
        } else {
            sjaVar.setTitle(md6.M0(2131743078, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 28));
        if (this.M || (!this.I && this.x.creator && hif.D(this.w))) {
            this.h = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        }
        b91 b91Var = new b91(this, context, (byte) 1);
        this.fragmentView = b91Var;
        b91Var.setFocusableInTouchMode(true);
        pv pvVar = new pv((byte) 12, context, (Object) this);
        this.b = pvVar;
        boolean z = false;
        pvVar.setClipChildren(i2 != 2);
        nt ntVar = new nt((byte) 4, i, z);
        this.c = ntVar;
        ntVar.E = (byte) 100;
        this.b.setLayoutManager(ntVar);
        pv pvVar2 = this.b;
        gd2 gd2Var = new gd2(this, context);
        this.a = gd2Var;
        pvVar2.setAdapter(gd2Var);
        wb3 wb3Var = new wb3();
        if (i2 == 2) {
            this.b.setResetSelectorOnChanged(false);
        }
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.b.setItemAnimator(wb3Var);
        this.b.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        b91Var.addView(this.b, f2i.c(-1.0f, -1));
        this.b.z1();
        this.b.setOnScrollListener(new x(this, (byte) 26));
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 10));
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.V) {
            nlb nlbVar = (nlb) objArr[0];
            jlb jlbVar = this.x;
            if (jlbVar == null || nlbVar.id != jlbVar.id) {
                return;
            }
            this.y = nlbVar;
            j0();
            return;
        }
        if (i == jq7.A1) {
            if ((-this.s) == ((Long) objArr[0]).longValue()) {
                hm5 hm5Var = this.parentLayout;
                if (hm5Var == null || hm5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        w92 w92Var = new w92(this, (byte) 1);
        arrayList.add(new hwe(this.b, 0, new Class[]{zre.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.O6));
        arrayList.add(new hwe(this.b, 0, new Class[]{zre.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.P6));
        arrayList.add(new hwe(this.b, 262144, new Class[]{bh5.class}, new String[]{"textView2"}, (Drawable[]) null, (gwe) null, eve.j7));
        arrayList.add(new hwe(this.b, 0, new Class[]{uhf.class}, new String[]{"statusColor"}, (Drawable[]) null, w92Var, eve.s6));
        arrayList.add(new hwe(this.b, 0, new Class[]{uhf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, w92Var, eve.h6));
        arrayList.add(new hwe((View) null, 0, new Class[]{sg3.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.k5));
        return arrayList;
    }

    public final boolean h0() {
        mlb mlbVar = this.T;
        return mlbVar.send_photos && mlbVar.send_videos && mlbVar.send_stickers && mlbVar.send_audios && mlbVar.send_docs && mlbVar.send_voices && mlbVar.send_roundvideos && mlbVar.embed_links && mlbVar.send_polls && mlbVar.send_reactions;
    }

    public final boolean i0(boolean z) {
        int i = this.H;
        if (i != 2) {
            if (!(i == 1 ? this.V.equals(lc2.D(this.S)) : this.X.equals(this.W))) {
                byte b = 0;
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = md6.M0(2131743077, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(md6.a0("UserRestrictionsApplyChangesText", null, 2131743076, rd7.w1(this.currentAccount).O0(Long.valueOf(this.s)).title));
                    alertDialog$Builder.j(md6.M0(2131754169, null), new yc2(this, b));
                    alertDialog$Builder.g(md6.M0(2131747112, null), new yc2(this, (byte) 4));
                    showDialog(bfVar);
                }
                return false;
            }
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        boolean z;
        w8d w8dVar;
        int i = this.o0;
        if (i >= 0) {
            zre zreVar = (zre) this.c.m(i);
            if (zreVar == null) {
                this.a.g(this.o0);
                return;
            }
            nlb nlbVar = this.y;
            if (nlbVar != null && (w8dVar = this.w) != null) {
                if ((this.r ? this.n : nlbVar.guard_bot_id) == w8dVar.id) {
                    z = true;
                    zreVar.setChecked(z);
                }
            }
            z = false;
            zreVar.setChecked(z);
        }
    }

    public final void l0(yyb yybVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getParentActivity() == null) {
            return;
        }
        if (yybVar != null && !lc2.T(this.x)) {
            rd7.w1(this.currentAccount).R(getParentActivity(), this.s, this, new eg((Object) this, (Object) yybVar, (Object) twoStepVerificationActivity, (byte) 29), null);
            return;
        }
        o2e o2eVar = new o2e();
        if (lc2.T(this.x)) {
            iyb iybVar = new iyb();
            o2eVar.channel = iybVar;
            jlb jlbVar = this.x;
            iybVar.channel_id = jlbVar.id;
            iybVar.access_hash = jlbVar.access_hash;
        } else {
            o2eVar.channel = new jyb();
        }
        o2eVar.password = yybVar != null ? yybVar : new xyb();
        o2eVar.user_id = getMessagesController().u1(this.w);
        getConnectionsManager().sendRequest(o2eVar, new cv0((Object) this, (Object) yybVar, (Object) twoStepVerificationActivity, (Object) o2eVar, (byte) 4));
    }

    public final boolean m0() {
        klb klbVar = this.Q;
        boolean z = klbVar.change_info;
        boolean z2 = this.K;
        if (z && klbVar.delete_messages && klbVar.ban_users && klbVar.invite_users && klbVar.pin_messages && klbVar.manage_ranks && ((!z2 || klbVar.manage_topics) && klbVar.manage_call && !klbVar.add_admins && !klbVar.anonymous)) {
            return true;
        }
        if (z || klbVar.delete_messages || klbVar.ban_users || klbVar.invite_users || klbVar.pin_messages || klbVar.manage_ranks) {
            return false;
        }
        return ((z2 && klbVar.manage_topics) || klbVar.manage_call || klbVar.add_admins || klbVar.anonymous) ? false : true;
    }

    public final void n0(t25 t25Var, View view) {
        int intValue = ((Integer) view.getTag()).intValue();
        if (intValue == 0) {
            this.S.until_date = 0;
            this.a.g(this.Q0);
        } else if (intValue == 1) {
            this.S.until_date = ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 86400;
            this.a.g(this.Q0);
        } else if (intValue == 2) {
            this.S.until_date = ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 604800;
            this.a.g(this.Q0);
        } else if (intValue != 3) {
            byte b = 4;
            if (intValue == 4) {
                Calendar calendar = Calendar.getInstance();
                try {
                    DatePickerDialog datePickerDialog = new DatePickerDialog(getParentActivity(), new DatePickerDialog.OnDateSetListener() { // from class: bd2
                        @Override // android.app.DatePickerDialog.OnDateSetListener
                        public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                            final hd2 hd2Var = hd2.this;
                            hd2Var.getClass();
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.clear();
                            calendar2.set(i, i2, i3);
                            final int time = (int) (calendar2.getTime().getTime() / 1000);
                            try {
                                TimePickerDialog timePickerDialog = new TimePickerDialog(hd2Var.getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: dd2
                                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                                    public final void onTimeSet(TimePicker timePicker, int i4, int i5) {
                                        hd2 hd2Var2 = hd2.this;
                                        hd2Var2.S.until_date = (i5 * 60) + (i4 * 3600) + time;
                                        hd2Var2.a.g(hd2Var2.Q0);
                                    }
                                }, 0, 0, true);
                                timePickerDialog.setButton(-1, md6.M0(2131745073, null), timePickerDialog);
                                timePickerDialog.setButton(-2, md6.M0(2131752532, null), new cd2());
                                hd2Var.showDialog(timePickerDialog);
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                        }
                    }, calendar.get(1), calendar.get(2), calendar.get(5));
                    DatePicker datePicker = datePickerDialog.getDatePicker();
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.set(11, calendar2.getMinimum(11));
                    calendar2.set(12, calendar2.getMinimum(12));
                    calendar2.set(13, calendar2.getMinimum(13));
                    calendar2.set(14, calendar2.getMinimum(14));
                    datePicker.setMinDate(calendar2.getTimeInMillis());
                    calendar2.setTimeInMillis(System.currentTimeMillis() + 31536000000L);
                    calendar2.set(11, calendar2.getMaximum(11));
                    calendar2.set(12, calendar2.getMaximum(12));
                    calendar2.set(13, calendar2.getMaximum(13));
                    calendar2.set(14, calendar2.getMaximum(14));
                    datePicker.setMaxDate(calendar2.getTimeInMillis());
                    datePickerDialog.setButton(-1, md6.M0(2131745073, null), datePickerDialog);
                    datePickerDialog.setButton(-2, md6.M0(2131752532, null), new cd2());
                    datePickerDialog.setOnShowListener(new gi(datePicker, b));
                    showDialog(datePickerDialog);
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        } else {
            this.S.until_date = ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 2592000;
            this.a.g(this.Q0);
        }
        ((ny0) t25Var.a).z0.run();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return i0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.A1);
        getNotificationCenter().b(this, jq7.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.A1);
        getNotificationCenter().n(this, jq7.V);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gd2 gd2Var = this.a;
        if (gd2Var != null) {
            gd2Var.f();
        }
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void p0(long j) {
        nlb nlbVar = this.y;
        long j2 = nlbVar != null ? nlbVar.guard_bot_id : 0L;
        w8d b2 = j2 != 0 ? getMessagesController().b2(Long.valueOf(j2)) : null;
        if (b2 != null && j != 0 && b2.id != j) {
            new pf5(getParentActivity(), this.resourceProvider, b2, this.w, new zc2(this, j, (byte) 0)).show();
            return;
        }
        this.n = j;
        this.r = true;
        j0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:266:0x0481, code lost:
    
        if (r8.change_info != false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x04d5, code lost:
    
        if (r8.pin_messages != false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0503, code lost:
    
        if (r7.creator == false) goto L294;
     */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0760  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(Context context, View view, int i) {
        zre zreVar;
        mlb mlbVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        jlb jlbVar;
        boolean z5;
        boolean z6;
        boolean z7;
        View m;
        boolean z8 = this.M;
        int i2 = this.H;
        if (z8 || (this.x.creator && i2 == 0 && i == this.i0)) {
            if (i == this.D0) {
                if (!(view instanceof zre) || ((zre) view).isEnabled()) {
                    this.E0 = !this.E0;
                    A0(false);
                    this.a.g(this.D0);
                    boolean z9 = this.E0;
                    gd2 gd2Var = this.a;
                    int i3 = this.D0 + 1;
                    if (z9) {
                        gd2Var.p(i3, 10);
                        return;
                    } else {
                        gd2Var.q(i3, 10);
                        return;
                    }
                }
                return;
            }
            int i4 = this.R0;
            if (i == i4) {
                if (!(view instanceof zre) || ((zre) view).isEnabled()) {
                    this.S0 = !this.S0;
                    A0(false);
                    this.a.g(this.R0);
                    boolean z10 = this.S0;
                    gd2 gd2Var2 = this.a;
                    int i5 = this.R0 + 1;
                    if (z10) {
                        gd2Var2.p(i5, 3);
                        return;
                    } else {
                        gd2Var2.q(i5, 3);
                        return;
                    }
                }
                return;
            }
            int i6 = this.W0;
            if (i == i6) {
                if (!(view instanceof zre) || ((zre) view).isEnabled()) {
                    this.X0 = !this.X0;
                    A0(false);
                    this.a.g(this.W0);
                    boolean z11 = this.X0;
                    gd2 gd2Var3 = this.a;
                    int i7 = this.W0 + 1;
                    if (z11) {
                        gd2Var3.p(i7, 3);
                        return;
                    } else {
                        gd2Var3.q(i7, 3);
                        return;
                    }
                }
                return;
            }
            w8d w8dVar = this.w;
            if (i == 0) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", w8dVar.id);
                presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            int i8 = this.t0;
            klb klbVar = this.Q;
            if (i == i8) {
                if (i2 == 0) {
                    rd7.w1(this.currentAccount).i5(this.s, this.w, new klb(), this.W, this.I, getFragmentForAlert(0), this.d1, false, null, null, null);
                    ed2 ed2Var = this.b1;
                    if (ed2Var != null) {
                        ed2Var.o(0, klbVar, this.S, this.W);
                    }
                    finishFragment();
                    return;
                }
                if (i2 == 1) {
                    this.U = true;
                    mlb mlbVar2 = new mlb();
                    this.S = mlbVar2;
                    mlbVar2.view_messages = true;
                    mlbVar2.send_media = true;
                    mlbVar2.send_messages = true;
                    mlbVar2.send_stickers = true;
                    mlbVar2.send_gifs = true;
                    mlbVar2.send_games = true;
                    mlbVar2.send_inline = true;
                    mlbVar2.embed_links = true;
                    mlbVar2.pin_messages = true;
                    mlbVar2.edit_rank = true;
                    mlbVar2.send_reactions = true;
                    mlbVar2.send_polls = true;
                    mlbVar2.invite_users = true;
                    mlbVar2.change_info = true;
                    mlbVar2.manage_topics = true;
                    mlbVar2.until_date = 0;
                    w0(true);
                    return;
                }
                return;
            }
            if (i == this.x0) {
                l0(null, null);
                return;
            }
            if (i == this.Q0) {
                if (getParentActivity() != null) {
                    t25 t25Var = new t25(context, null);
                    ((ny0) t25Var.a).w0 = false;
                    LinearLayout j = s98.j(context, 1);
                    bh5 bh5Var = new bh5(context, eve.h5, 23, 15, false, null);
                    bh5Var.setHeight(47);
                    bh5Var.setText(md6.M0(2131743065, null));
                    j.addView(bh5Var);
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    int i9 = -2;
                    j.addView(linearLayout, f2i.o(-1, -2));
                    hy0[] hy0VarArr = new hy0[5];
                    int i10 = 0;
                    for (int i11 = 5; i10 < i11; i11 = 5) {
                        hy0 hy0Var = new hy0(0, null, context);
                        hy0VarArr[i10] = hy0Var;
                        hy0Var.setPadding(pm.M(7.0f), 0, pm.M(7.0f), 0);
                        hy0VarArr[i10].setTag(Integer.valueOf(i10));
                        hy0VarArr[i10].setBackgroundDrawable(eve.L0(false));
                        hy0VarArr[i10].a(i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? md6.M0(2131743066, null) : md6.G(1, "Months", new Object[0]) : md6.G(1, "Weeks", new Object[0]) : md6.G(1, "Days", new Object[0]) : md6.M0(2131743035, null), 0, null, false);
                        linearLayout.addView(hy0VarArr[i10], f2i.o(-1, i9));
                        hy0VarArr[i10].setOnClickListener(new mc1((Object) this, (Object) t25Var, (byte) 18));
                        i10++;
                        i9 = -2;
                    }
                    ny0 ny0Var = (ny0) t25Var.a;
                    ny0Var.Q = j;
                    showDialog(ny0Var);
                    return;
                }
                return;
            }
            boolean z12 = view instanceof gg2;
            mlb mlbVar3 = this.T;
            if (z12) {
                gg2 gg2Var = (gg2) view;
                int i12 = this.T0;
                if (i == i12 || i == this.U0 || i == this.V0) {
                    if (i == i12) {
                        z5 = !klbVar.post_messages;
                        klbVar.post_messages = z5;
                    } else if (i == this.U0) {
                        z5 = !klbVar.edit_messages;
                        klbVar.edit_messages = z5;
                    } else {
                        z5 = !klbVar.delete_messages;
                        klbVar.delete_messages = z5;
                    }
                    this.a.g(i4);
                    gg2Var.c(z5, true);
                    return;
                }
                int i13 = this.Y0;
                if (i == i13 || i == this.Z0 || i == this.a1) {
                    if (i == i13) {
                        z6 = !klbVar.post_stories;
                        klbVar.post_stories = z6;
                    } else if (i == this.Z0) {
                        z6 = !klbVar.edit_stories;
                        klbVar.edit_stories = z6;
                    } else {
                        z6 = !klbVar.delete_stories;
                        klbVar.delete_stories = z6;
                    }
                    this.a.g(i6);
                    gg2Var.c(z6, true);
                    return;
                }
                if (i2 != 1 || this.S == null) {
                    return;
                }
                gg2Var.b();
                if (gg2Var.r.b != null) {
                    if (i2 != 2) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = md6.M0(2131743070, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = md6.M0(2131743069, null);
                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                        bfVar.show();
                        return;
                    }
                    return;
                }
                if (i == this.F0) {
                    mlb mlbVar4 = this.S;
                    z7 = !mlbVar4.send_photos;
                    mlbVar4.send_photos = z7;
                } else if (i == this.G0) {
                    mlb mlbVar5 = this.S;
                    z7 = !mlbVar5.send_videos;
                    mlbVar5.send_videos = z7;
                } else if (i == this.H0) {
                    mlb mlbVar6 = this.S;
                    z7 = !mlbVar6.send_audios;
                    mlbVar6.send_audios = z7;
                } else if (i == this.n0) {
                    mlb mlbVar7 = this.S;
                    z7 = !mlbVar7.send_reactions;
                    mlbVar7.send_reactions = z7;
                } else if (i == this.I0) {
                    mlb mlbVar8 = this.S;
                    z7 = !mlbVar8.send_docs;
                    mlbVar8.send_docs = z7;
                } else if (i == this.K0) {
                    mlb mlbVar9 = this.S;
                    z7 = !mlbVar9.send_roundvideos;
                    mlbVar9.send_roundvideos = z7;
                } else if (i == this.J0) {
                    mlb mlbVar10 = this.S;
                    z7 = !mlbVar10.send_voices;
                    mlbVar10.send_voices = z7;
                } else if (i == this.L0) {
                    mlb mlbVar11 = this.S;
                    z7 = !mlbVar11.send_stickers;
                    mlbVar11.send_inline = z7;
                    mlbVar11.send_gifs = z7;
                    mlbVar11.send_games = z7;
                    mlbVar11.send_stickers = z7;
                } else if (i == this.N0) {
                    if ((this.S.send_plain || mlbVar3.send_plain) && (m = this.c.m(this.C0)) != null) {
                        pm.G3(m);
                        yx0.H.a();
                        return;
                    } else {
                        mlb mlbVar12 = this.S;
                        z7 = !mlbVar12.embed_links;
                        mlbVar12.embed_links = z7;
                    }
                } else if (i == this.M0) {
                    mlb mlbVar13 = this.S;
                    z7 = !mlbVar13.send_polls;
                    mlbVar13.send_polls = z7;
                } else {
                    z7 = false;
                }
                this.a.g(this.D0);
                gg2Var.c(!z7, true);
                return;
            }
            if (view instanceof zre) {
                zre zreVar2 = (zre) view;
                Switch r2 = zreVar2.d;
                if (r2.J != null) {
                    if (i2 != 2) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                        String M02 = md6.M0(2131743070, null);
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = M02;
                        bfVar2.X = md6.M0(2131743069, null);
                        alertDialog$Builder2.j(md6.M0(2131747363, null), null);
                        bfVar2.show();
                        return;
                    }
                    return;
                }
                if (!zreVar2.isEnabled()) {
                    if (i2 == 2 || i2 == 0) {
                        if ((i != this.b0 || mlbVar3 == null || mlbVar3.change_info) && ((i != this.l0 || mlbVar3 == null || mlbVar3.pin_messages) && (i != this.m0 || mlbVar3 == null || mlbVar3.edit_rank))) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                        String M03 = md6.M0(2131743070, null);
                        bf bfVar3 = alertDialog$Builder3.a;
                        bfVar3.V = M03;
                        bfVar3.X = md6.M0(2131743068, null);
                        alertDialog$Builder3.j(md6.M0(2131747363, null), null);
                        bfVar3.show();
                        return;
                    }
                    return;
                }
                if (i2 != 2 && i != this.o0) {
                    zreVar2.setChecked(!r2.h);
                }
                boolean z13 = r2.h;
                if (i == this.a0) {
                    z13 = !this.O;
                    this.O = z13;
                    FrameLayout frameLayout = this.e;
                    if (frameLayout != null) {
                        frameLayout.invalidate();
                    }
                    int childCount = this.b.getChildCount();
                    for (int i14 = 0; i14 < childCount; i14++) {
                        View childAt = this.b.getChildAt(i14);
                        this.b.getClass();
                        int U = RecyclerView.U(childAt);
                        if (childAt instanceof zre) {
                            boolean z14 = this.O;
                            if (z14) {
                                int i15 = this.a0;
                                klb klbVar2 = this.R;
                                if (U == i15) {
                                    z4 = klbVar2.add_admins || ((jlbVar = this.x) != null && jlbVar.creator);
                                    z3 = z14;
                                } else if (U == this.b0) {
                                    z3 = klbVar.change_info;
                                    if (klbVar2.change_info) {
                                    }
                                    z4 = false;
                                } else if (U == this.c0) {
                                    z3 = klbVar.post_messages;
                                    z4 = klbVar2.post_messages;
                                } else if (U == this.d0) {
                                    z3 = klbVar.manage_direct_messages;
                                    z4 = klbVar2.manage_direct_messages;
                                } else if (U == this.e0) {
                                    z3 = klbVar.manage_welcome_messages;
                                    z4 = klbVar2.manage_welcome_messages;
                                } else if (U == this.f0) {
                                    z3 = klbVar.edit_messages;
                                    z4 = klbVar2.edit_messages;
                                } else if (U == this.g0) {
                                    z3 = klbVar.delete_messages;
                                    z4 = klbVar2.delete_messages;
                                } else if (U == this.j0) {
                                    z3 = klbVar.ban_users;
                                    z4 = klbVar2.ban_users;
                                } else if (U == this.k0) {
                                    z3 = klbVar.invite_users;
                                    z4 = klbVar2.invite_users;
                                } else if (U == this.l0) {
                                    z3 = klbVar.pin_messages;
                                    if (klbVar2.pin_messages) {
                                    }
                                    z4 = false;
                                } else if (U == this.m0) {
                                    z3 = klbVar.manage_ranks;
                                    z4 = klbVar2.manage_ranks;
                                } else if (U == this.O0) {
                                    z3 = klbVar.manage_call;
                                    z4 = klbVar2.manage_call;
                                } else if (U == this.h0) {
                                    z3 = klbVar.add_admins;
                                    z4 = klbVar2.add_admins;
                                } else {
                                    if (U == this.i0) {
                                        z3 = klbVar.anonymous;
                                        if (!klbVar2.anonymous) {
                                            jlb jlbVar2 = this.x;
                                            if (jlbVar2 != null) {
                                            }
                                        }
                                        z4 = true;
                                    } else if (U == this.q0) {
                                        z3 = klbVar.manage_topics;
                                        z4 = klbVar2.manage_topics;
                                    } else if (U == this.r0) {
                                        z3 = klbVar.manage_linked_peers;
                                        z4 = klbVar2.manage_linked_peers;
                                    } else {
                                        z3 = false;
                                    }
                                    z4 = false;
                                }
                                zre zreVar3 = (zre) childAt;
                                zreVar3.setChecked(z3);
                                zreVar3.b(z4, true);
                            } else if ((U != this.b0 || mlbVar3.change_info) && ((U != this.l0 || mlbVar3.pin_messages) && (U != this.m0 || mlbVar3.edit_rank))) {
                                zre zreVar4 = (zre) childAt;
                                zreVar4.setChecked(false);
                                zreVar4.b(U == this.a0, true);
                            } else {
                                zre zreVar5 = (zre) childAt;
                                zreVar5.setChecked(true);
                                zreVar5.b(false, false);
                            }
                        }
                    }
                    this.a.f();
                    xo xoVar = this.f;
                    if (xoVar != null) {
                        StringBuilder sb = new StringBuilder(md6.M0(2131754452, null));
                        sb.append(" ");
                        sb.append(md6.M0(this.O ? 2131754451 : 2131754450, null));
                        xoVar.c(sb.toString(), true, this.O);
                    }
                    ValueAnimator valueAnimator = this.f1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.f1 = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, this.O ? 1.0f : 0.0f);
                    this.f1 = ofFloat;
                    ofFloat.addUpdateListener(new ds1(this, (byte) 11));
                    this.f1.setDuration((long) (Math.abs(this.N - (this.O ? 1.0f : 0.0f)) * 200.0f));
                    this.f1.start();
                } else if (i != this.b0) {
                    if (i != this.c0) {
                        if (i == this.o0) {
                            String t = pth.t(w8dVar);
                            String M04 = md6.M0(2131754135, null);
                            String M05 = md6.M0(!z13 ? 2131754144 : 2131754153, null);
                            boolean z15 = this.I;
                            SpannableStringBuilder X2 = pm.X2(md6.a0(null, null, z13 ? z15 ? 2131754146 : 2131754145 : z15 ? 2131754137 : 2131754136, t));
                            zc2 zc2Var = new zc2(this, !z13 ? w8dVar.id : 0L, (byte) 1);
                            zreVar = zreVar2;
                            sk.s0(this, M04, X2, M05, false, zc2Var);
                        } else {
                            zreVar = zreVar2;
                            if (i == this.e0) {
                                z13 = !klbVar.manage_welcome_messages;
                                klbVar.manage_welcome_messages = z13;
                            } else if (i == this.d0) {
                                z13 = !klbVar.manage_direct_messages;
                                klbVar.manage_direct_messages = z13;
                            } else if (i == this.f0) {
                                z13 = !klbVar.edit_messages;
                                klbVar.edit_messages = z13;
                            } else if (i == this.g0) {
                                z13 = !klbVar.delete_messages;
                                klbVar.delete_messages = z13;
                            } else if (i == this.h0) {
                                z13 = !klbVar.add_admins;
                                klbVar.add_admins = z13;
                            } else if (i == this.i0) {
                                z13 = !klbVar.anonymous;
                                klbVar.anonymous = z13;
                            } else if (i == this.j0) {
                                z13 = !klbVar.ban_users;
                                klbVar.ban_users = z13;
                            } else if (i == this.O0) {
                                z13 = !klbVar.manage_call;
                                klbVar.manage_call = z13;
                            } else if (i == this.q0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !klbVar.manage_topics;
                                    klbVar.manage_topics = z13;
                                } else {
                                    mlb mlbVar14 = this.S;
                                    z13 = !mlbVar14.manage_topics;
                                    mlbVar14.manage_topics = z13;
                                }
                            } else if (i == this.r0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !klbVar.manage_linked_peers;
                                    klbVar.manage_linked_peers = z13;
                                } else {
                                    mlb mlbVar15 = this.S;
                                    z13 = !mlbVar15.manage_linked_peers;
                                    mlbVar15.manage_linked_peers = z13;
                                }
                            } else if (i == this.k0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !klbVar.invite_users;
                                    klbVar.invite_users = z13;
                                } else {
                                    mlb mlbVar16 = this.S;
                                    z13 = !mlbVar16.invite_users;
                                    mlbVar16.invite_users = z13;
                                }
                            } else if (i == this.l0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !klbVar.pin_messages;
                                    klbVar.pin_messages = z13;
                                } else {
                                    mlb mlbVar17 = this.S;
                                    z13 = !mlbVar17.pin_messages;
                                    mlbVar17.pin_messages = z13;
                                }
                            } else if (i == this.m0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !klbVar.manage_ranks;
                                    klbVar.manage_ranks = z13;
                                } else {
                                    mlb mlbVar18 = this.S;
                                    z13 = !mlbVar18.edit_rank;
                                    mlbVar18.edit_rank = z13;
                                }
                            } else if (i2 == 1 && (mlbVar = this.S) != null) {
                                if (i == this.C0) {
                                    z = !mlbVar.send_plain;
                                    mlbVar.send_plain = z;
                                } else {
                                    z = z13;
                                }
                                if (!z13 || ((mlbVar.send_plain && mlbVar.embed_links && mlbVar.send_inline && mlbVar.send_photos && mlbVar.send_videos && mlbVar.send_audios && mlbVar.send_docs && mlbVar.send_voices && mlbVar.send_roundvideos && mlbVar.send_polls && mlbVar.send_reactions) || !mlbVar.view_messages)) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    mlbVar.view_messages = false;
                                }
                                int i16 = this.N0;
                                if (i16 >= 0) {
                                    this.a.g(i16);
                                }
                                int i17 = this.D0;
                                if (i17 >= 0) {
                                    this.a.g(i17);
                                }
                                z13 = z;
                                if (i2 == 2) {
                                    zreVar.setChecked((this.O && z13) ? true : z2);
                                }
                                A0(true);
                            }
                        }
                        z2 = false;
                        if (i2 == 2) {
                        }
                        A0(true);
                    }
                    z13 = !klbVar.post_messages;
                    klbVar.post_messages = z13;
                } else if (i2 == 0 || i2 == 2) {
                    z13 = !klbVar.change_info;
                    klbVar.change_info = z13;
                } else {
                    mlb mlbVar19 = this.S;
                    z13 = !mlbVar19.change_info;
                    mlbVar19.change_info = z13;
                }
                zreVar = zreVar2;
                z2 = false;
                if (i2 == 2) {
                }
                A0(true);
            }
        }
    }

    public final /* synthetic */ void s0(yyb yybVar, TwoStepVerificationActivity twoStepVerificationActivity, long j) {
        if (j != 0) {
            this.s = j;
            this.x = rd7.w1(this.currentAccount).O0(Long.valueOf(j));
            l0(yybVar, twoStepVerificationActivity);
        }
    }

    public final void t0(bvb bvbVar, yyb yybVar, TwoStepVerificationActivity twoStepVerificationActivity, o2e o2eVar) {
        int i;
        w8d w8dVar = this.w;
        if (bvbVar == null) {
            if (yybVar != null) {
                this.b1.n(w8dVar);
                removeSelfFromStack();
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
                return;
            }
            return;
        }
        if (getParentActivity() != null) {
            boolean equals = "PASSWORD_HASH_INVALID".equals(bvbVar.text);
            boolean z = this.I;
            byte b = 5;
            if (equals) {
                if (yybVar == null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    bf bfVar = alertDialog$Builder.a;
                    if (z) {
                        bfVar.V = md6.M0(2131751245, null);
                    } else {
                        bfVar.V = md6.M0(2131751238, null);
                    }
                    bfVar.X = pm.X2(md6.a0(null, null, 2131751216, this.x.title, hif.k(w8dVar, true)));
                    alertDialog$Builder.j(md6.M0(2131751219, null), new yc2(this, b));
                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                    showDialog(bfVar);
                    return;
                }
                return;
            }
            if (!"PASSWORD_MISSING".equals(bvbVar.text) && !bvbVar.text.startsWith("PASSWORD_TOO_FRESH_") && !bvbVar.text.startsWith("SESSION_TOO_FRESH_")) {
                if ("SRP_ID_INVALID".equals(bvbVar.text)) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ywd(), new ym(this, twoStepVerificationActivity, (byte) 22), 8);
                    return;
                }
                if (!bvbVar.text.equals("CHANNELS_TOO_MUCH")) {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.B0();
                        twoStepVerificationActivity.finishFragment();
                    }
                    sk.e0(bvbVar, this, z, this.J, o2eVar);
                    return;
                }
                if (getParentActivity() == null || yhf.h(l5.a(this.currentAccount).a).p()) {
                    presentFragment(new e4f(1));
                    return;
                } else {
                    showDialog(new u56(5, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131751220, null);
            bf bfVar2 = alertDialog$Builder2.a;
            bfVar2.V = M0;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder2.n(linearLayout);
            TextView textView = new TextView(getParentActivity());
            int i2 = eve.d5;
            fwe.X(textView, i2, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((md6.a0 ? 5 : 3) | 48);
            if (z) {
                s98.p("EditChannelAdminTransferAlertText", null, 2131751206, new Object[]{hif.k(w8dVar, true)}, textView);
            } else {
                s98.p("EditAdminTransferAlertText", null, 2131751224, new Object[]{hif.k(w8dVar, true)}, textView);
            }
            linearLayout.addView(textView, f2i.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getParentActivity());
            imageView.setImageResource(R.drawable.list_circle);
            imageView.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            fwe.s(imageView, i2, null, mode);
            TextView textView2 = new TextView(getParentActivity());
            fwe.X(textView2, i2, null);
            textView2.setTextSize(1, 16.0f);
            textView2.setGravity((md6.a0 ? 5 : 3) | 48);
            textView2.setText(pm.X2(md6.M0(2131751223, null)));
            if (md6.a0) {
                linearLayout2.addView(textView2, f2i.o(-1, -2));
                linearLayout2.addView(imageView, f2i.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, f2i.o(-2, -2));
                linearLayout2.addView(textView2, f2i.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getParentActivity());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getParentActivity());
            imageView2.setImageResource(R.drawable.list_circle);
            imageView2.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
            fwe.s(imageView2, i2, null, mode);
            TextView textView3 = new TextView(getParentActivity());
            fwe.X(textView3, i2, null);
            textView3.setTextSize(1, 16.0f);
            textView3.setGravity((md6.a0 ? 5 : 3) | 48);
            textView3.setText(pm.X2(md6.M0(2131751222, null)));
            if (md6.a0) {
                linearLayout3.addView(textView3, f2i.o(-1, -2));
                i = 5;
                linearLayout3.addView(imageView2, f2i.r(-2, -2, 5));
            } else {
                i = 5;
                linearLayout3.addView(imageView2, f2i.o(-2, -2));
                linearLayout3.addView(textView3, f2i.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(bvbVar.text)) {
                alertDialog$Builder2.j(md6.M0(2131751214, null), new yc2(this, (byte) 6));
                alertDialog$Builder2.g(md6.M0(2131752532, null), null);
            } else {
                TextView textView4 = new TextView(getParentActivity());
                fwe.X(textView4, i2, null);
                textView4.setTextSize(1, 16.0f);
                s98.o(textView4, (md6.a0 ? i : 3) | 48, null, 2131751221);
                linearLayout.addView(textView4, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder2.g(md6.M0(2131747363, null), null);
            }
            showDialog(bfVar2);
        }
    }

    public final void u0(long j) {
        if (j != 0) {
            this.s = j;
            this.x = rd7.w1(this.currentAccount).O0(Long.valueOf(j));
            w0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final /* synthetic */ boolean v0(bvb bvbVar) {
        y0(false);
        if (bvbVar == null || !"USER_PRIVACY_RESTRICTED".equals(bvbVar.text)) {
            return true;
        }
        if (!lc2.T(this.x)) {
            u56 u56Var = new u56(11, this.currentAccount, getResourceProvider(), getParentActivity(), this);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.w);
            u56Var.p1(this.x, arrayList, null, null, null);
            u56Var.show();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r1.codePointCount(0, r1.length()) > 16) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (r0.m0() == false) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w0(boolean z) {
        String str;
        hd2 hd2Var = this;
        if (hd2Var.L) {
            return;
        }
        boolean T = lc2.T(hd2Var.x);
        int i = hd2Var.H;
        byte b = 2;
        if (!T) {
            if (i != 1) {
                if (i == 0) {
                    if (hd2Var.m0()) {
                        if (hd2Var.z0 != -1) {
                            String str2 = hd2Var.W;
                        }
                    }
                }
                if (i == 2) {
                    if (hd2Var.W == null) {
                    }
                }
            }
            rd7.w1(hd2Var.currentAccount).R(hd2Var.getParentActivity(), hd2Var.s, hd2Var, new yc2(hd2Var, (byte) 7), null);
            return;
        }
        boolean z2 = hd2Var.J;
        w8d w8dVar = hd2Var.w;
        klb klbVar = hd2Var.Q;
        if (z && z2 && !hd2Var.P && klbVar.manage_linked_peers && klbVar.change_info) {
            sk.s0(hd2Var, md6.M0(2131751842, null), pm.X2(md6.a0(null, null, 2131751844, pth.t(w8dVar))), md6.M0(2131751843, null), false, new ad2(hd2Var, r6));
            return;
        }
        if (hd2Var.z0 != -1 && (str = hd2Var.W) != null && str.codePointCount(0, str.length()) > 16) {
            hd2Var.b.E0(hd2Var.z0);
            Vibrator vibrator = (Vibrator) hd2Var.getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            z89 N = hd2Var.b.N(hd2Var.z0);
            if (N != null) {
                pm.E3(N.a);
                return;
            }
            return;
        }
        if (i == 0 || i == 2) {
            boolean z3 = hd2Var.I;
            if (z3) {
                klbVar.pin_messages = false;
                klbVar.manage_ranks = false;
            } else {
                klbVar.edit_messages = false;
                klbVar.post_messages = false;
            }
            if (klbVar.change_info || klbVar.post_messages || klbVar.edit_messages || klbVar.manage_direct_messages || klbVar.manage_welcome_messages || klbVar.delete_messages || klbVar.ban_users || klbVar.invite_users || ((hd2Var.K && klbVar.manage_topics) || klbVar.pin_messages || klbVar.manage_ranks || klbVar.add_admins || klbVar.anonymous || klbVar.manage_call || (z3 && (klbVar.post_stories || klbVar.edit_stories || klbVar.delete_stories)))) {
                klbVar.other = false;
            } else {
                klbVar.other = true;
            }
        }
        if (i == 0) {
            byte b2 = hd2Var.b1 == null ? (byte) 1 : (byte) 0;
            hd2Var.y0(true);
            rd7.w1(hd2Var.currentAccount).i5(hd2Var.s, hd2Var.w, hd2Var.Q, hd2Var.W, hd2Var.I, hd2Var, (!hd2Var.d1 || z2) ? (byte) 0 : (byte) 1, false, null, new ad2(hd2Var, b), new yc2(hd2Var, (byte) 8));
            hd2Var = hd2Var;
            r6 = b2;
        } else {
            if (i == 1) {
                if (hd2Var.z0 >= 0) {
                    x8e x8eVar = new x8e();
                    x8eVar.peer = rd7.o1(hd2Var.x);
                    x8eVar.participant = rd7.q1(w8dVar);
                    String str3 = hd2Var.W;
                    x8eVar.rank = str3 != null ? str3 : "";
                    ConnectionsManager.getInstance(hd2Var.currentAccount).sendRequest(x8eVar, null);
                }
                rd7.w1(hd2Var.currentAccount).f5(hd2Var.s, hd2Var.w, null, hd2Var.S, hd2Var.I, hd2Var.getFragmentForAlert(1), null);
                mlb mlbVar = hd2Var.S;
                if (mlbVar.send_messages || mlbVar.send_stickers || mlbVar.embed_links || mlbVar.send_media || mlbVar.send_gifs || mlbVar.send_games || mlbVar.send_inline) {
                    b = 1;
                } else {
                    mlbVar.until_date = 0;
                }
                ed2 ed2Var = hd2Var.b1;
                if (ed2Var != null) {
                    ed2Var.o(b, klbVar, mlbVar, hd2Var.W);
                }
            } else if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hd2Var.getParentActivity());
                String M0 = hd2Var.O ? md6.M0(2131754455, null) : md6.M0(2131754456, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                boolean z4 = lc2.T(hd2Var.x) && !hd2Var.x.megagroup;
                jlb jlbVar = hd2Var.x;
                String str4 = jlbVar != null ? jlbVar.title : "";
                bfVar.X = pm.X2(hd2Var.O ? z4 ? md6.a0(null, null, 2131754449, str4) : md6.a0(null, null, 2131754448, str4) : md6.a0(null, null, 2131754392, hif.r(w8dVar), str4));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.j(hd2Var.O ? md6.M0(2131754459, null) : md6.M0(2131754456, null), new yc2(hd2Var, r6));
                hd2Var.showDialog(bfVar);
                r6 = 0;
            }
        }
        if (r6 != 0) {
            hd2Var.finishFragment();
        }
    }

    public final void y0(boolean z) {
        this.L = z;
        this.simpleActionBar.getBackButton().setEnabled(!this.L);
        vja vjaVar = this.h;
        if (vjaVar != null) {
            vjaVar.b(this.L);
        }
    }

    public final void z0(View view) {
        if (view instanceof bh5) {
            bh5 bh5Var = (bh5) view;
            String str = this.W;
            int codePointCount = 16 - (str != null ? str.codePointCount(0, str.length()) : 0);
            if (codePointCount > 4.8f) {
                bh5Var.setText2("");
                return;
            }
            bh5Var.setText2(String.format("%d", Integer.valueOf(codePointCount)));
            nka textView2 = bh5Var.getTextView2();
            int i = codePointCount < 0 ? eve.j7 : eve.u6;
            fwe.W(textView2, i, null);
            textView2.setTag(Integer.valueOf(i));
        }
    }
}

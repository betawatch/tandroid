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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class ce2 extends e implements ss7 {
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
    public final jqb Q;
    public int Q0;
    public final jqb R;
    public int R0;
    public TLRPC.TL_chatBannedRights S;
    public boolean S0;
    public final TLRPC.TL_chatBannedRights T;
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
    public be2 a;
    public int a0;
    public int a1;
    public pv b;
    public int b0;
    public zd2 b1;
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
    public soa h;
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
    public final s8d w;
    public int w0;
    public iqb x;
    public int x0;
    public lqb y;
    public int y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce2(long j, long j2, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean z, boolean z2, String str2) {
        super(null);
        jqb jqbVar2;
        boolean z3;
        boolean z4;
        t8d c2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights3;
        jqb jqbVar3 = jqbVar;
        this.L = false;
        this.N = 0.0f;
        this.O = false;
        this.P = false;
        this.V = "";
        this.d1 = z2;
        this.s = j2;
        s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(j));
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
        this.J = gd2.Y(this.x);
        iqb iqbVar = this.x;
        if (iqbVar != null) {
            this.I = gd2.T(iqbVar) && !this.x.megagroup;
            this.K = gd2.c0(this.x);
            iqbVar = this.x;
            this.R = iqbVar.admin_rights;
        }
        if (this.R == null) {
            this.R = l0(i != 2 || (iqbVar != null && iqbVar.creator));
        }
        if (i == 0 || i == 2) {
            if (i == 2 && (c2 = getMessagesController().c2(j)) != null) {
                jqb jqbVar4 = this.I ? c2.bot_broadcast_admin_rights : c2.bot_group_admin_rights;
                if (jqbVar4 != null) {
                    if (jqbVar3 == null) {
                        jqbVar3 = jqbVar4;
                    } else {
                        jqbVar3.ban_users = jqbVar3.ban_users || jqbVar4.ban_users;
                        jqbVar3.add_admins = jqbVar3.add_admins || jqbVar4.add_admins;
                        jqbVar3.post_messages = jqbVar3.post_messages || jqbVar4.post_messages;
                        jqbVar3.pin_messages = jqbVar3.pin_messages || jqbVar4.pin_messages;
                        jqbVar3.manage_ranks = jqbVar3.manage_ranks || jqbVar4.manage_ranks;
                        jqbVar3.delete_messages = jqbVar3.delete_messages || jqbVar4.delete_messages;
                        jqbVar3.change_info = jqbVar3.change_info || jqbVar4.change_info;
                        jqbVar3.anonymous = jqbVar3.anonymous || jqbVar4.anonymous;
                        jqbVar3.edit_messages = jqbVar3.edit_messages || jqbVar4.edit_messages;
                        jqbVar3.manage_call = jqbVar3.manage_call || jqbVar4.manage_call;
                        jqbVar3.manage_topics = jqbVar3.manage_topics || jqbVar4.manage_topics;
                        jqbVar3.post_stories = jqbVar3.post_stories || jqbVar4.post_stories;
                        jqbVar3.edit_stories = jqbVar3.edit_stories || jqbVar4.edit_stories;
                        jqbVar3.delete_stories = jqbVar3.delete_stories || jqbVar4.delete_stories;
                        jqbVar3.manage_direct_messages = jqbVar3.manage_direct_messages || jqbVar4.manage_direct_messages;
                        jqbVar3.manage_welcome_messages = jqbVar3.manage_welcome_messages || jqbVar4.manage_welcome_messages;
                        jqbVar3.manage_linked_peers = jqbVar3.manage_linked_peers || jqbVar4.manage_linked_peers;
                        jqbVar3.other = jqbVar3.other || jqbVar4.other;
                    }
                }
            }
            if (jqbVar3 == null) {
                this.P = false;
                if (i == 2) {
                    jqbVar2 = l0(false);
                    this.Q = jqbVar2;
                    boolean z7 = this.I;
                    this.O = z7;
                    this.N = z7 ? 1.0f : 0.0f;
                    this.e1 = false;
                } else {
                    jqbVar2 = new jqb();
                    this.Q = jqbVar2;
                    jqb jqbVar5 = this.R;
                    jqbVar2.change_info = jqbVar5.change_info;
                    jqbVar2.post_messages = jqbVar5.post_messages;
                    jqbVar2.edit_messages = jqbVar5.edit_messages;
                    jqbVar2.delete_messages = jqbVar5.delete_messages;
                    jqbVar2.manage_call = jqbVar5.manage_call;
                    jqbVar2.ban_users = jqbVar5.ban_users;
                    jqbVar2.invite_users = jqbVar5.invite_users;
                    jqbVar2.pin_messages = jqbVar5.pin_messages;
                    jqbVar2.manage_ranks = jqbVar5.manage_ranks;
                    jqbVar2.manage_topics = jqbVar5.manage_topics;
                    jqbVar2.post_stories = jqbVar5.post_stories;
                    jqbVar2.edit_stories = jqbVar5.edit_stories;
                    jqbVar2.delete_stories = jqbVar5.delete_stories;
                    jqbVar2.manage_direct_messages = jqbVar5.manage_direct_messages;
                    jqbVar2.manage_welcome_messages = jqbVar5.manage_welcome_messages;
                    jqbVar2.manage_linked_peers = jqbVar5.manage_linked_peers;
                    jqbVar2.other = jqbVar5.other;
                    this.e1 = false;
                }
            } else {
                this.P = true;
                jqb jqbVar6 = new jqb();
                this.Q = jqbVar6;
                boolean z8 = jqbVar3.change_info;
                jqbVar6.change_info = z8;
                boolean z9 = jqbVar3.post_messages;
                jqbVar6.post_messages = z9;
                boolean z10 = jqbVar3.edit_messages;
                jqbVar6.edit_messages = z10;
                boolean z11 = jqbVar3.delete_messages;
                jqbVar6.delete_messages = z11;
                boolean z12 = jqbVar3.manage_call;
                jqbVar6.manage_call = z12;
                boolean z13 = jqbVar3.ban_users;
                jqbVar6.ban_users = z13;
                boolean z14 = jqbVar3.invite_users;
                jqbVar6.invite_users = z14;
                boolean z15 = jqbVar3.pin_messages;
                jqbVar6.pin_messages = z15;
                boolean z16 = jqbVar3.manage_ranks;
                jqbVar6.manage_ranks = z16;
                boolean z17 = jqbVar3.manage_topics;
                jqbVar6.manage_topics = z17;
                jqbVar6.post_stories = jqbVar3.post_stories;
                jqbVar6.edit_stories = jqbVar3.edit_stories;
                jqbVar6.delete_stories = jqbVar3.delete_stories;
                boolean z18 = jqbVar3.manage_direct_messages;
                jqbVar6.manage_direct_messages = z18;
                boolean z19 = jqbVar3.manage_welcome_messages;
                jqbVar6.manage_welcome_messages = z19;
                boolean z20 = jqbVar3.manage_linked_peers;
                jqbVar6.manage_linked_peers = z20;
                boolean z21 = jqbVar3.add_admins;
                jqbVar6.add_admins = z21;
                boolean z22 = jqbVar3.anonymous;
                jqbVar6.anonymous = z22;
                boolean z23 = jqbVar3.other;
                jqbVar6.other = z23;
                boolean z24 = z8 || z9 || z18 || z19 || z10 || z11 || z13 || z14 || z20 || z15 || z16 || z21 || z12 || z22 || z17 || z23;
                this.e1 = z24;
                if (i == 2) {
                    boolean z25 = this.I || z24;
                    this.O = z25;
                    this.N = z25 ? 1.0f : 0.0f;
                    this.e1 = false;
                }
                jqbVar2 = jqbVar6;
            }
            iqb iqbVar2 = this.x;
            if (iqbVar2 != null) {
                this.T = iqbVar2.default_banned_rights;
            }
            if (this.T == null) {
                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = new TLRPC.TL_chatBannedRights();
                this.T = tL_chatBannedRights4;
                tL_chatBannedRights4.view_messages = false;
                tL_chatBannedRights4.send_media = false;
                tL_chatBannedRights4.send_messages = false;
                tL_chatBannedRights4.embed_links = false;
                tL_chatBannedRights4.send_stickers = false;
                tL_chatBannedRights4.send_gifs = false;
                tL_chatBannedRights4.send_games = false;
                tL_chatBannedRights4.send_inline = false;
                tL_chatBannedRights4.send_polls = false;
                tL_chatBannedRights4.invite_users = false;
                tL_chatBannedRights4.change_info = false;
                tL_chatBannedRights4.pin_messages = false;
                tL_chatBannedRights4.manage_topics = false;
                tL_chatBannedRights4.send_plain = false;
                tL_chatBannedRights4.send_videos = false;
                tL_chatBannedRights4.send_photos = false;
                tL_chatBannedRights4.send_audios = false;
                tL_chatBannedRights4.send_docs = false;
                tL_chatBannedRights4.send_voices = false;
                tL_chatBannedRights4.send_roundvideos = false;
                tL_chatBannedRights4.edit_rank = false;
                tL_chatBannedRights4.send_reactions = false;
            }
            TLRPC.TL_chatBannedRights tL_chatBannedRights5 = this.T;
            if (tL_chatBannedRights5.change_info || this.I) {
                z3 = true;
            } else {
                z3 = true;
                jqbVar2.change_info = true;
            }
            if (!tL_chatBannedRights5.pin_messages) {
                jqbVar2.pin_messages = z3;
            }
            z4 = false;
        } else {
            if (i == 1) {
                this.T = tL_chatBannedRights;
                if (tL_chatBannedRights == null) {
                    tL_chatBannedRights3 = new TLRPC.TL_chatBannedRights();
                    this.T = tL_chatBannedRights3;
                    tL_chatBannedRights3.view_messages = false;
                    tL_chatBannedRights3.send_media = false;
                    tL_chatBannedRights3.send_messages = false;
                    tL_chatBannedRights3.embed_links = false;
                    tL_chatBannedRights3.send_stickers = false;
                    tL_chatBannedRights3.send_gifs = false;
                    tL_chatBannedRights3.send_games = false;
                    tL_chatBannedRights3.send_inline = false;
                    tL_chatBannedRights3.send_polls = false;
                    tL_chatBannedRights3.invite_users = false;
                    tL_chatBannedRights3.change_info = false;
                    tL_chatBannedRights3.pin_messages = false;
                    tL_chatBannedRights3.manage_topics = false;
                    tL_chatBannedRights3.send_plain = false;
                    tL_chatBannedRights3.send_videos = false;
                    tL_chatBannedRights3.send_photos = false;
                    tL_chatBannedRights3.send_audios = false;
                    tL_chatBannedRights3.send_docs = false;
                    tL_chatBannedRights3.send_voices = false;
                    tL_chatBannedRights3.send_roundvideos = false;
                    tL_chatBannedRights3.edit_rank = false;
                    tL_chatBannedRights3.send_reactions = false;
                } else {
                    tL_chatBannedRights3 = tL_chatBannedRights;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights6 = new TLRPC.TL_chatBannedRights();
                this.S = tL_chatBannedRights6;
                if (tL_chatBannedRights2 == null) {
                    tL_chatBannedRights6.view_messages = false;
                    tL_chatBannedRights6.send_media = false;
                    tL_chatBannedRights6.send_messages = false;
                    tL_chatBannedRights6.embed_links = false;
                    tL_chatBannedRights6.send_stickers = false;
                    tL_chatBannedRights6.send_gifs = false;
                    tL_chatBannedRights6.send_games = false;
                    tL_chatBannedRights6.send_inline = false;
                    tL_chatBannedRights6.send_polls = false;
                    tL_chatBannedRights6.invite_users = false;
                    tL_chatBannedRights6.change_info = false;
                    tL_chatBannedRights6.pin_messages = false;
                    tL_chatBannedRights6.manage_topics = false;
                    tL_chatBannedRights6.edit_rank = false;
                    tL_chatBannedRights6.send_reactions = false;
                } else {
                    tL_chatBannedRights6.view_messages = tL_chatBannedRights2.view_messages;
                    tL_chatBannedRights6.send_messages = tL_chatBannedRights2.send_messages;
                    tL_chatBannedRights6.send_media = tL_chatBannedRights2.send_media;
                    tL_chatBannedRights6.send_stickers = tL_chatBannedRights2.send_stickers;
                    tL_chatBannedRights6.send_gifs = tL_chatBannedRights2.send_gifs;
                    tL_chatBannedRights6.send_games = tL_chatBannedRights2.send_games;
                    tL_chatBannedRights6.send_inline = tL_chatBannedRights2.send_inline;
                    tL_chatBannedRights6.embed_links = tL_chatBannedRights2.embed_links;
                    tL_chatBannedRights6.send_polls = tL_chatBannedRights2.send_polls;
                    tL_chatBannedRights6.invite_users = tL_chatBannedRights2.invite_users;
                    tL_chatBannedRights6.change_info = tL_chatBannedRights2.change_info;
                    tL_chatBannedRights6.pin_messages = tL_chatBannedRights2.pin_messages;
                    tL_chatBannedRights6.until_date = tL_chatBannedRights2.until_date;
                    tL_chatBannedRights6.manage_topics = tL_chatBannedRights2.manage_topics;
                    tL_chatBannedRights6.send_photos = tL_chatBannedRights2.send_photos;
                    tL_chatBannedRights6.send_videos = tL_chatBannedRights2.send_videos;
                    tL_chatBannedRights6.send_roundvideos = tL_chatBannedRights2.send_roundvideos;
                    tL_chatBannedRights6.send_audios = tL_chatBannedRights2.send_audios;
                    tL_chatBannedRights6.send_voices = tL_chatBannedRights2.send_voices;
                    tL_chatBannedRights6.send_docs = tL_chatBannedRights2.send_docs;
                    tL_chatBannedRights6 = this.S;
                    tL_chatBannedRights6.send_plain = tL_chatBannedRights2.send_plain;
                    tL_chatBannedRights6.edit_rank = tL_chatBannedRights2.edit_rank;
                    tL_chatBannedRights6.send_reactions = tL_chatBannedRights2.send_reactions;
                }
                if (tL_chatBannedRights3.view_messages) {
                    tL_chatBannedRights6.view_messages = true;
                }
                if (tL_chatBannedRights3.send_messages) {
                    tL_chatBannedRights6.send_messages = true;
                }
                if (tL_chatBannedRights3.send_media) {
                    tL_chatBannedRights6.send_media = true;
                }
                if (tL_chatBannedRights3.send_stickers) {
                    tL_chatBannedRights6.send_stickers = true;
                }
                if (tL_chatBannedRights3.send_gifs) {
                    tL_chatBannedRights6.send_gifs = true;
                }
                if (tL_chatBannedRights3.send_games) {
                    tL_chatBannedRights6.send_games = true;
                }
                if (tL_chatBannedRights3.send_inline) {
                    tL_chatBannedRights6.send_inline = true;
                }
                if (tL_chatBannedRights3.embed_links) {
                    tL_chatBannedRights6.embed_links = true;
                }
                if (tL_chatBannedRights3.send_polls) {
                    tL_chatBannedRights6.send_polls = true;
                }
                if (tL_chatBannedRights3.invite_users) {
                    tL_chatBannedRights6.invite_users = true;
                }
                if (tL_chatBannedRights3.change_info) {
                    tL_chatBannedRights6.change_info = true;
                }
                if (tL_chatBannedRights3.pin_messages) {
                    tL_chatBannedRights6.pin_messages = true;
                }
                if (tL_chatBannedRights3.edit_rank) {
                    tL_chatBannedRights6.edit_rank = true;
                }
                if (tL_chatBannedRights3.send_reactions) {
                    tL_chatBannedRights6.send_reactions = true;
                }
                if (tL_chatBannedRights3.manage_topics) {
                    tL_chatBannedRights6.manage_topics = true;
                }
                if (tL_chatBannedRights3.send_photos) {
                    tL_chatBannedRights6.send_photos = true;
                }
                if (tL_chatBannedRights3.send_videos) {
                    tL_chatBannedRights6.send_videos = true;
                }
                if (tL_chatBannedRights3.send_audios) {
                    tL_chatBannedRights6.send_audios = true;
                }
                if (tL_chatBannedRights3.send_docs) {
                    tL_chatBannedRights6.send_docs = true;
                }
                if (tL_chatBannedRights3.send_voices) {
                    tL_chatBannedRights6.send_voices = true;
                }
                if (tL_chatBannedRights3.send_roundvideos) {
                    tL_chatBannedRights6.send_roundvideos = true;
                }
                if (tL_chatBannedRights3.send_plain) {
                    tL_chatBannedRights6.send_plain = true;
                }
                this.V = gd2.D(tL_chatBannedRights6);
                if (tL_chatBannedRights2 != null && tL_chatBannedRights2.view_messages) {
                    z5 = false;
                }
                this.e1 = z5;
            }
            z4 = false;
        }
        z0(z4);
    }

    public static jqb l0(boolean z) {
        jqb jqbVar = new jqb();
        jqbVar.manage_linked_peers = z;
        jqbVar.manage_ranks = z;
        jqbVar.manage_welcome_messages = z;
        jqbVar.manage_direct_messages = z;
        jqbVar.delete_stories = z;
        jqbVar.edit_stories = z;
        jqbVar.post_stories = z;
        jqbVar.manage_topics = z;
        jqbVar.manage_call = z;
        jqbVar.add_admins = z;
        jqbVar.pin_messages = z;
        jqbVar.invite_users = z;
        jqbVar.ban_users = z;
        jqbVar.delete_messages = z;
        jqbVar.edit_messages = z;
        jqbVar.post_messages = z;
        jqbVar.change_info = z;
        return jqbVar;
    }

    public static jqb w0(jqb jqbVar, jqb jqbVar2) {
        jqb jqbVar3 = new jqb();
        boolean z = true;
        jqbVar3.change_info = jqbVar.change_info || jqbVar2.change_info;
        jqbVar3.post_messages = jqbVar.post_messages || jqbVar2.post_messages;
        jqbVar3.edit_messages = jqbVar.edit_messages || jqbVar2.edit_messages;
        jqbVar3.delete_messages = jqbVar.delete_messages || jqbVar2.delete_messages;
        jqbVar3.ban_users = jqbVar.ban_users || jqbVar2.ban_users;
        jqbVar3.invite_users = jqbVar.invite_users || jqbVar2.invite_users;
        jqbVar3.pin_messages = jqbVar.pin_messages || jqbVar2.pin_messages;
        jqbVar3.manage_ranks = jqbVar.manage_ranks || jqbVar2.manage_ranks;
        jqbVar3.add_admins = jqbVar.add_admins || jqbVar2.add_admins;
        jqbVar3.manage_call = jqbVar.manage_call || jqbVar2.manage_call;
        jqbVar3.manage_topics = jqbVar.manage_topics || jqbVar2.manage_topics;
        jqbVar3.post_stories = jqbVar.post_stories || jqbVar2.post_stories;
        jqbVar3.edit_stories = jqbVar.edit_stories || jqbVar2.edit_stories;
        jqbVar3.delete_stories = jqbVar.delete_stories || jqbVar2.delete_stories;
        jqbVar3.manage_direct_messages = jqbVar.manage_direct_messages || jqbVar2.manage_direct_messages;
        jqbVar3.manage_welcome_messages = jqbVar.manage_welcome_messages || jqbVar2.manage_welcome_messages;
        if (!jqbVar.manage_linked_peers && !jqbVar2.manage_linked_peers) {
            z = false;
        }
        jqbVar3.manage_linked_peers = z;
        return jqbVar3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.y5));
        hashSet.add(Integer.valueOf(ave.x5));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.B6));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.j7));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        poa poaVar = this.simpleActionBar;
        int i2 = this.H;
        if (i2 == 0) {
            poaVar.setTitle(rf6.M0(2131751255, null));
        } else if (i2 == 2) {
            poaVar.setTitle(rf6.M0(2131754456, null));
        } else {
            poaVar.setTitle(rf6.M0(2131743140, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 28));
        if (this.M || (!this.I && this.x.creator && iif.D(this.w))) {
            this.h = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        }
        h91 h91Var = new h91(this, context, (byte) 1);
        this.fragmentView = h91Var;
        h91Var.setFocusableInTouchMode(true);
        pv pvVar = new pv((byte) 12, context, (Object) this);
        this.b = pvVar;
        boolean z = false;
        pvVar.setClipChildren(i2 != 2);
        nt ntVar = new nt((byte) 4, i, z);
        this.c = ntVar;
        ntVar.E = (byte) 100;
        this.b.setLayoutManager(ntVar);
        pv pvVar2 = this.b;
        be2 be2Var = new be2(this, context);
        this.a = be2Var;
        pvVar2.setAdapter(be2Var);
        ad3 ad3Var = new ad3();
        if (i2 == 2) {
            this.b.setResetSelectorOnChanged(false);
        }
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.b.setItemAnimator(ad3Var);
        this.b.setVerticalScrollbarPosition(rf6.a0 ? 1 : 2);
        h91Var.addView(this.b, g2i.c(-1.0f, -1));
        this.b.z1();
        this.b.setOnScrollListener(new x(this, (byte) 26));
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 10));
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            iqb iqbVar = this.x;
            if (iqbVar == null || lqbVar.id != iqbVar.id) {
                return;
            }
            this.y = lqbVar;
            k0();
            return;
        }
        if (i == ws7.A1) {
            if ((-this.s) == ((Long) objArr[0]).longValue()) {
                fo5 fo5Var = this.parentLayout;
                if (fo5Var == null || fo5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ra2 ra2Var = new ra2(this, (byte) 1);
        arrayList.add(new dwe(this.b, 0, new Class[]{ure.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.O6));
        arrayList.add(new dwe(this.b, 0, new Class[]{ure.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.P6));
        arrayList.add(new dwe(this.b, 262144, new Class[]{xi5.class}, new String[]{"textView2"}, (Drawable[]) null, (cwe) null, ave.j7));
        arrayList.add(new dwe(this.b, 0, new Class[]{vhf.class}, new String[]{"statusColor"}, (Drawable[]) null, ra2Var, ave.s6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vhf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ra2Var, ave.h6));
        arrayList.add(new dwe((View) null, 0, new Class[]{vh3.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.k5));
        return arrayList;
    }

    public final boolean i0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.T;
        return tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(boolean z) {
        int i = this.H;
        if (i != 2) {
            if (!(i == 1 ? this.V.equals(gd2.D(this.S)) : this.X.equals(this.W))) {
                byte b = 0;
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = rf6.M0(2131743139, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(rf6.a0("UserRestrictionsApplyChangesText", null, 2131743138, gg7.w1(this.currentAccount).O0(Long.valueOf(this.s)).title));
                    alertDialog$Builder.j(rf6.M0(2131754169, null), new td2(this, b));
                    alertDialog$Builder.g(rf6.M0(2131747112, null), new td2(this, (byte) 4));
                    showDialog(bfVar);
                }
                return false;
            }
        }
        return true;
    }

    public final void k0() {
        boolean z;
        s8d s8dVar;
        int i = this.o0;
        if (i >= 0) {
            ure ureVar = (ure) this.c.m(i);
            if (ureVar == null) {
                this.a.g(this.o0);
                return;
            }
            lqb lqbVar = this.y;
            if (lqbVar != null && (s8dVar = this.w) != null) {
                if ((this.r ? this.n : lqbVar.guard_bot_id) == s8dVar.id) {
                    z = true;
                    ureVar.setChecked(z);
                }
            }
            z = false;
            ureVar.setChecked(z);
        }
    }

    public final void m0(t0c t0cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getParentActivity() == null) {
            return;
        }
        if (t0cVar != null && !gd2.T(this.x)) {
            gg7.w1(this.currentAccount).R(getParentActivity(), this.s, this, new cg((Object) this, (Object) t0cVar, (Object) twoStepVerificationActivity, (byte) 29), null);
            return;
        }
        j2e j2eVar = new j2e();
        if (gd2.T(this.x)) {
            d0c d0cVar = new d0c();
            j2eVar.channel = d0cVar;
            iqb iqbVar = this.x;
            d0cVar.channel_id = iqbVar.id;
            d0cVar.access_hash = iqbVar.access_hash;
        } else {
            j2eVar.channel = new e0c();
        }
        j2eVar.password = t0cVar != null ? t0cVar : new s0c();
        j2eVar.user_id = getMessagesController().u1(this.w);
        getConnectionsManager().sendRequest(j2eVar, new gv0((Object) this, (Object) t0cVar, (Object) twoStepVerificationActivity, (Object) j2eVar, (byte) 4));
    }

    public final boolean n0() {
        jqb jqbVar = this.Q;
        boolean z = jqbVar.change_info;
        boolean z2 = this.K;
        if (z && jqbVar.delete_messages && jqbVar.ban_users && jqbVar.invite_users && jqbVar.pin_messages && jqbVar.manage_ranks && ((!z2 || jqbVar.manage_topics) && jqbVar.manage_call && !jqbVar.add_admins && !jqbVar.anonymous)) {
            return true;
        }
        if (z || jqbVar.delete_messages || jqbVar.ban_users || jqbVar.invite_users || jqbVar.pin_messages || jqbVar.manage_ranks) {
            return false;
        }
        return ((z2 && jqbVar.manage_topics) || jqbVar.manage_call || jqbVar.add_admins || jqbVar.anonymous) ? false : true;
    }

    public final void o0(jt2 jt2Var, View view) {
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
                    DatePickerDialog datePickerDialog = new DatePickerDialog(getParentActivity(), new DatePickerDialog.OnDateSetListener() { // from class: wd2
                        @Override // android.app.DatePickerDialog.OnDateSetListener
                        public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                            final ce2 ce2Var = ce2.this;
                            ce2Var.getClass();
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.clear();
                            calendar2.set(i, i2, i3);
                            final int time = (int) (calendar2.getTime().getTime() / 1000);
                            try {
                                TimePickerDialog timePickerDialog = new TimePickerDialog(ce2Var.getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: yd2
                                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                                    public final void onTimeSet(TimePicker timePicker, int i4, int i5) {
                                        ce2 ce2Var2 = ce2.this;
                                        ce2Var2.S.until_date = (i5 * 60) + (i4 * 3600) + time;
                                        ce2Var2.a.g(ce2Var2.Q0);
                                    }
                                }, 0, 0, true);
                                timePickerDialog.setButton(-1, rf6.M0(2131745073, null), timePickerDialog);
                                timePickerDialog.setButton(-2, rf6.M0(2131752532, null), new xd2());
                                ce2Var.showDialog(timePickerDialog);
                            } catch (Exception e) {
                                qe4.g(e, true);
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
                    datePickerDialog.setButton(-1, rf6.M0(2131745073, null), datePickerDialog);
                    datePickerDialog.setButton(-2, rf6.M0(2131752532, null), new xd2());
                    datePickerDialog.setOnShowListener(new fi(datePicker, b));
                    showDialog(datePickerDialog);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        } else {
            this.S.until_date = ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 2592000;
            this.a.g(this.Q0);
        }
        ((sy0) jt2Var.b).z0.run();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return j0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.A1);
        getNotificationCenter().b(this, ws7.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.A1);
        getNotificationCenter().n(this, ws7.V);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        be2 be2Var = this.a;
        if (be2Var != null) {
            be2Var.f();
        }
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0(long j) {
        lqb lqbVar = this.y;
        long j2 = lqbVar != null ? lqbVar.guard_bot_id : 0L;
        s8d b2 = j2 != 0 ? getMessagesController().b2(Long.valueOf(j2)) : null;
        if (b2 != null && j != 0 && b2.id != j) {
            new lh5(getParentActivity(), this.resourceProvider, b2, this.w, new ud2(this, j, (byte) 0)).show();
            return;
        }
        this.n = j;
        this.r = true;
        k0();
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
    public final void q0(Context context, View view, int i) {
        ure ureVar;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        iqb iqbVar;
        boolean z5;
        boolean z6;
        boolean z7;
        View m;
        boolean z8 = this.M;
        int i2 = this.H;
        if (z8 || (this.x.creator && i2 == 0 && i == this.i0)) {
            if (i == this.D0) {
                if (!(view instanceof ure) || ((ure) view).isEnabled()) {
                    this.E0 = !this.E0;
                    z0(false);
                    this.a.g(this.D0);
                    boolean z9 = this.E0;
                    be2 be2Var = this.a;
                    int i3 = this.D0 + 1;
                    if (z9) {
                        be2Var.p(i3, 10);
                        return;
                    } else {
                        be2Var.q(i3, 10);
                        return;
                    }
                }
                return;
            }
            int i4 = this.R0;
            int i5 = 3;
            if (i == i4) {
                if (!(view instanceof ure) || ((ure) view).isEnabled()) {
                    this.S0 = !this.S0;
                    z0(false);
                    this.a.g(this.R0);
                    boolean z10 = this.S0;
                    be2 be2Var2 = this.a;
                    int i6 = this.R0 + 1;
                    if (z10) {
                        be2Var2.p(i6, 3);
                        return;
                    } else {
                        be2Var2.q(i6, 3);
                        return;
                    }
                }
                return;
            }
            int i7 = this.W0;
            if (i == i7) {
                if (!(view instanceof ure) || ((ure) view).isEnabled()) {
                    this.X0 = !this.X0;
                    z0(false);
                    this.a.g(this.W0);
                    boolean z11 = this.X0;
                    be2 be2Var3 = this.a;
                    int i8 = this.W0 + 1;
                    if (z11) {
                        be2Var3.p(i8, 3);
                        return;
                    } else {
                        be2Var3.q(i8, 3);
                        return;
                    }
                }
                return;
            }
            s8d s8dVar = this.w;
            if (i == 0) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", s8dVar.id);
                presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            int i9 = this.t0;
            jqb jqbVar = this.Q;
            if (i == i9) {
                if (i2 == 0) {
                    gg7.w1(this.currentAccount).i5(this.s, this.w, new jqb(), this.W, this.I, getFragmentForAlert(0), this.d1, false, null, null, null);
                    zd2 zd2Var = this.b1;
                    if (zd2Var != null) {
                        zd2Var.b(0, jqbVar, this.S, this.W);
                    }
                    finishFragment();
                    return;
                }
                if (i2 == 1) {
                    this.U = true;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = new TLRPC.TL_chatBannedRights();
                    this.S = tL_chatBannedRights2;
                    tL_chatBannedRights2.view_messages = true;
                    tL_chatBannedRights2.send_media = true;
                    tL_chatBannedRights2.send_messages = true;
                    tL_chatBannedRights2.send_stickers = true;
                    tL_chatBannedRights2.send_gifs = true;
                    tL_chatBannedRights2.send_games = true;
                    tL_chatBannedRights2.send_inline = true;
                    tL_chatBannedRights2.embed_links = true;
                    tL_chatBannedRights2.pin_messages = true;
                    tL_chatBannedRights2.edit_rank = true;
                    tL_chatBannedRights2.send_reactions = true;
                    tL_chatBannedRights2.send_polls = true;
                    tL_chatBannedRights2.invite_users = true;
                    tL_chatBannedRights2.change_info = true;
                    tL_chatBannedRights2.manage_topics = true;
                    tL_chatBannedRights2.until_date = 0;
                    v0(true);
                    return;
                }
                return;
            }
            if (i == this.x0) {
                m0(null, null);
                return;
            }
            if (i == this.Q0) {
                if (getParentActivity() != null) {
                    jt2 jt2Var = new jt2(context, (wue) null);
                    Object obj = jt2Var.b;
                    ((sy0) obj).w0 = false;
                    LinearLayout j = dd8.j(context, 1);
                    xi5 xi5Var = new xi5(context, ave.h5, 23, 15, false, null);
                    xi5Var.setHeight(47);
                    xi5Var.setText(rf6.M0(2131743127, null));
                    j.addView(xi5Var);
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    j.addView(linearLayout, g2i.o(-1, -2));
                    int i10 = 5;
                    my0[] my0VarArr = new my0[5];
                    int i11 = 0;
                    while (i11 < i10) {
                        my0 my0Var = new my0(0, null, context);
                        my0VarArr[i11] = my0Var;
                        my0Var.setPadding(pm.M(7.0f), 0, pm.M(7.0f), 0);
                        my0VarArr[i11].setTag(Integer.valueOf(i11));
                        my0VarArr[i11].setBackgroundDrawable(ave.L0(false));
                        my0VarArr[i11].a(i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != i5 ? rf6.M0(2131743128, null) : rf6.G(1, "Months", new Object[0]) : rf6.G(1, "Weeks", new Object[0]) : rf6.G(1, "Days", new Object[0]) : rf6.M0(2131743097, null), 0, null, false);
                        linearLayout.addView(my0VarArr[i11], g2i.o(-1, -2));
                        my0VarArr[i11].setOnClickListener(new sc1((Object) this, (Object) jt2Var, (byte) 18));
                        i11++;
                        i10 = 5;
                        i5 = 3;
                    }
                    sy0 sy0Var = (sy0) obj;
                    sy0Var.Q = j;
                    showDialog(sy0Var);
                    return;
                }
                return;
            }
            boolean z12 = view instanceof bh2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = this.T;
            if (z12) {
                bh2 bh2Var = (bh2) view;
                int i12 = this.T0;
                if (i == i12 || i == this.U0 || i == this.V0) {
                    if (i == i12) {
                        z5 = !jqbVar.post_messages;
                        jqbVar.post_messages = z5;
                    } else if (i == this.U0) {
                        z5 = !jqbVar.edit_messages;
                        jqbVar.edit_messages = z5;
                    } else {
                        z5 = !jqbVar.delete_messages;
                        jqbVar.delete_messages = z5;
                    }
                    this.a.g(i4);
                    bh2Var.c(z5, true);
                    return;
                }
                int i13 = this.Y0;
                if (i == i13 || i == this.Z0 || i == this.a1) {
                    if (i == i13) {
                        z6 = !jqbVar.post_stories;
                        jqbVar.post_stories = z6;
                    } else if (i == this.Z0) {
                        z6 = !jqbVar.edit_stories;
                        jqbVar.edit_stories = z6;
                    } else {
                        z6 = !jqbVar.delete_stories;
                        jqbVar.delete_stories = z6;
                    }
                    this.a.g(i7);
                    bh2Var.c(z6, true);
                    return;
                }
                if (i2 != 1 || this.S == null) {
                    return;
                }
                bh2Var.b();
                if (bh2Var.r.b != null) {
                    if (i2 != 2) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = rf6.M0(2131743132, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(2131743131, null);
                        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                        bfVar.show();
                        return;
                    }
                    return;
                }
                if (i == this.F0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights4 = this.S;
                    z7 = !tL_chatBannedRights4.send_photos;
                    tL_chatBannedRights4.send_photos = z7;
                } else if (i == this.G0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights5 = this.S;
                    z7 = !tL_chatBannedRights5.send_videos;
                    tL_chatBannedRights5.send_videos = z7;
                } else if (i == this.H0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights6 = this.S;
                    z7 = !tL_chatBannedRights6.send_audios;
                    tL_chatBannedRights6.send_audios = z7;
                } else if (i == this.n0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights7 = this.S;
                    z7 = !tL_chatBannedRights7.send_reactions;
                    tL_chatBannedRights7.send_reactions = z7;
                } else if (i == this.I0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights8 = this.S;
                    z7 = !tL_chatBannedRights8.send_docs;
                    tL_chatBannedRights8.send_docs = z7;
                } else if (i == this.K0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights9 = this.S;
                    z7 = !tL_chatBannedRights9.send_roundvideos;
                    tL_chatBannedRights9.send_roundvideos = z7;
                } else if (i == this.J0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights10 = this.S;
                    z7 = !tL_chatBannedRights10.send_voices;
                    tL_chatBannedRights10.send_voices = z7;
                } else if (i == this.L0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights11 = this.S;
                    z7 = !tL_chatBannedRights11.send_stickers;
                    tL_chatBannedRights11.send_inline = z7;
                    tL_chatBannedRights11.send_gifs = z7;
                    tL_chatBannedRights11.send_games = z7;
                    tL_chatBannedRights11.send_stickers = z7;
                } else if (i == this.N0) {
                    if ((this.S.send_plain || tL_chatBannedRights3.send_plain) && (m = this.c.m(this.C0)) != null) {
                        pm.G3(m);
                        dy0.H.a();
                        return;
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights12 = this.S;
                        z7 = !tL_chatBannedRights12.embed_links;
                        tL_chatBannedRights12.embed_links = z7;
                    }
                } else if (i == this.M0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights13 = this.S;
                    z7 = !tL_chatBannedRights13.send_polls;
                    tL_chatBannedRights13.send_polls = z7;
                } else {
                    z7 = false;
                }
                this.a.g(this.D0);
                bh2Var.c(!z7, true);
                return;
            }
            if (view instanceof ure) {
                ure ureVar2 = (ure) view;
                Switch r2 = ureVar2.d;
                if (r2.J != null) {
                    if (i2 != 2) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                        String M02 = rf6.M0(2131743132, null);
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = M02;
                        bfVar2.X = rf6.M0(2131743131, null);
                        alertDialog$Builder2.j(rf6.M0(2131747363, null), null);
                        bfVar2.show();
                        return;
                    }
                    return;
                }
                if (!ureVar2.isEnabled()) {
                    if (i2 == 2 || i2 == 0) {
                        if ((i != this.b0 || tL_chatBannedRights3 == null || tL_chatBannedRights3.change_info) && ((i != this.l0 || tL_chatBannedRights3 == null || tL_chatBannedRights3.pin_messages) && (i != this.m0 || tL_chatBannedRights3 == null || tL_chatBannedRights3.edit_rank))) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                        String M03 = rf6.M0(2131743132, null);
                        bf bfVar3 = alertDialog$Builder3.a;
                        bfVar3.V = M03;
                        bfVar3.X = rf6.M0(2131743130, null);
                        alertDialog$Builder3.j(rf6.M0(2131747363, null), null);
                        bfVar3.show();
                        return;
                    }
                    return;
                }
                if (i2 != 2 && i != this.o0) {
                    ureVar2.setChecked(!r2.h);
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
                        if (childAt instanceof ure) {
                            boolean z14 = this.O;
                            if (z14) {
                                int i15 = this.a0;
                                jqb jqbVar2 = this.R;
                                if (U == i15) {
                                    z4 = jqbVar2.add_admins || ((iqbVar = this.x) != null && iqbVar.creator);
                                    z3 = z14;
                                } else if (U == this.b0) {
                                    z3 = jqbVar.change_info;
                                    if (jqbVar2.change_info) {
                                    }
                                    z4 = false;
                                } else if (U == this.c0) {
                                    z3 = jqbVar.post_messages;
                                    z4 = jqbVar2.post_messages;
                                } else if (U == this.d0) {
                                    z3 = jqbVar.manage_direct_messages;
                                    z4 = jqbVar2.manage_direct_messages;
                                } else if (U == this.e0) {
                                    z3 = jqbVar.manage_welcome_messages;
                                    z4 = jqbVar2.manage_welcome_messages;
                                } else if (U == this.f0) {
                                    z3 = jqbVar.edit_messages;
                                    z4 = jqbVar2.edit_messages;
                                } else if (U == this.g0) {
                                    z3 = jqbVar.delete_messages;
                                    z4 = jqbVar2.delete_messages;
                                } else if (U == this.j0) {
                                    z3 = jqbVar.ban_users;
                                    z4 = jqbVar2.ban_users;
                                } else if (U == this.k0) {
                                    z3 = jqbVar.invite_users;
                                    z4 = jqbVar2.invite_users;
                                } else if (U == this.l0) {
                                    z3 = jqbVar.pin_messages;
                                    if (jqbVar2.pin_messages) {
                                    }
                                    z4 = false;
                                } else if (U == this.m0) {
                                    z3 = jqbVar.manage_ranks;
                                    z4 = jqbVar2.manage_ranks;
                                } else if (U == this.O0) {
                                    z3 = jqbVar.manage_call;
                                    z4 = jqbVar2.manage_call;
                                } else if (U == this.h0) {
                                    z3 = jqbVar.add_admins;
                                    z4 = jqbVar2.add_admins;
                                } else {
                                    if (U == this.i0) {
                                        z3 = jqbVar.anonymous;
                                        if (!jqbVar2.anonymous) {
                                            iqb iqbVar2 = this.x;
                                            if (iqbVar2 != null) {
                                            }
                                        }
                                        z4 = true;
                                    } else if (U == this.q0) {
                                        z3 = jqbVar.manage_topics;
                                        z4 = jqbVar2.manage_topics;
                                    } else if (U == this.r0) {
                                        z3 = jqbVar.manage_linked_peers;
                                        z4 = jqbVar2.manage_linked_peers;
                                    } else {
                                        z3 = false;
                                    }
                                    z4 = false;
                                }
                                ure ureVar3 = (ure) childAt;
                                ureVar3.setChecked(z3);
                                ureVar3.b(z4, true);
                            } else if ((U != this.b0 || tL_chatBannedRights3.change_info) && ((U != this.l0 || tL_chatBannedRights3.pin_messages) && (U != this.m0 || tL_chatBannedRights3.edit_rank))) {
                                ure ureVar4 = (ure) childAt;
                                ureVar4.setChecked(false);
                                ureVar4.b(U == this.a0, true);
                            } else {
                                ure ureVar5 = (ure) childAt;
                                ureVar5.setChecked(true);
                                ureVar5.b(false, false);
                            }
                        }
                    }
                    this.a.f();
                    xo xoVar = this.f;
                    if (xoVar != null) {
                        StringBuilder sb = new StringBuilder(rf6.M0(2131754452, null));
                        sb.append(" ");
                        sb.append(rf6.M0(this.O ? 2131754451 : 2131754450, null));
                        xoVar.c(sb.toString(), true, this.O);
                    }
                    ValueAnimator valueAnimator = this.f1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.f1 = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, this.O ? 1.0f : 0.0f);
                    this.f1 = ofFloat;
                    ofFloat.addUpdateListener(new ls1(this, (byte) 11));
                    this.f1.setDuration((long) (Math.abs(this.N - (this.O ? 1.0f : 0.0f)) * 200.0f));
                    this.f1.start();
                } else if (i != this.b0) {
                    if (i != this.c0) {
                        if (i == this.o0) {
                            String t = nth.t(s8dVar);
                            String M04 = rf6.M0(2131754135, null);
                            String M05 = rf6.M0(!z13 ? 2131754144 : 2131754153, null);
                            boolean z15 = this.I;
                            SpannableStringBuilder X2 = pm.X2(rf6.a0(null, null, z13 ? z15 ? 2131754146 : 2131754145 : z15 ? 2131754137 : 2131754136, t));
                            ud2 ud2Var = new ud2(this, !z13 ? s8dVar.id : 0L, (byte) 1);
                            ureVar = ureVar2;
                            sk.s0(this, M04, X2, M05, false, ud2Var);
                        } else {
                            ureVar = ureVar2;
                            if (i == this.e0) {
                                z13 = !jqbVar.manage_welcome_messages;
                                jqbVar.manage_welcome_messages = z13;
                            } else if (i == this.d0) {
                                z13 = !jqbVar.manage_direct_messages;
                                jqbVar.manage_direct_messages = z13;
                            } else if (i == this.f0) {
                                z13 = !jqbVar.edit_messages;
                                jqbVar.edit_messages = z13;
                            } else if (i == this.g0) {
                                z13 = !jqbVar.delete_messages;
                                jqbVar.delete_messages = z13;
                            } else if (i == this.h0) {
                                z13 = !jqbVar.add_admins;
                                jqbVar.add_admins = z13;
                            } else if (i == this.i0) {
                                z13 = !jqbVar.anonymous;
                                jqbVar.anonymous = z13;
                            } else if (i == this.j0) {
                                z13 = !jqbVar.ban_users;
                                jqbVar.ban_users = z13;
                            } else if (i == this.O0) {
                                z13 = !jqbVar.manage_call;
                                jqbVar.manage_call = z13;
                            } else if (i == this.q0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !jqbVar.manage_topics;
                                    jqbVar.manage_topics = z13;
                                } else {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights14 = this.S;
                                    z13 = !tL_chatBannedRights14.manage_topics;
                                    tL_chatBannedRights14.manage_topics = z13;
                                }
                            } else if (i == this.r0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !jqbVar.manage_linked_peers;
                                    jqbVar.manage_linked_peers = z13;
                                } else {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights15 = this.S;
                                    z13 = !tL_chatBannedRights15.manage_linked_peers;
                                    tL_chatBannedRights15.manage_linked_peers = z13;
                                }
                            } else if (i == this.k0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !jqbVar.invite_users;
                                    jqbVar.invite_users = z13;
                                } else {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights16 = this.S;
                                    z13 = !tL_chatBannedRights16.invite_users;
                                    tL_chatBannedRights16.invite_users = z13;
                                }
                            } else if (i == this.l0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !jqbVar.pin_messages;
                                    jqbVar.pin_messages = z13;
                                } else {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights17 = this.S;
                                    z13 = !tL_chatBannedRights17.pin_messages;
                                    tL_chatBannedRights17.pin_messages = z13;
                                }
                            } else if (i == this.m0) {
                                if (i2 == 0 || i2 == 2) {
                                    z13 = !jqbVar.manage_ranks;
                                    jqbVar.manage_ranks = z13;
                                } else {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights18 = this.S;
                                    z13 = !tL_chatBannedRights18.edit_rank;
                                    tL_chatBannedRights18.edit_rank = z13;
                                }
                            } else if (i2 == 1 && (tL_chatBannedRights = this.S) != null) {
                                if (i == this.C0) {
                                    z = !tL_chatBannedRights.send_plain;
                                    tL_chatBannedRights.send_plain = z;
                                } else {
                                    z = z13;
                                }
                                if (!z13 || ((tL_chatBannedRights.send_plain && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_inline && tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) || !tL_chatBannedRights.view_messages)) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    tL_chatBannedRights.view_messages = false;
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
                                    ureVar.setChecked((this.O && z13) ? true : z2);
                                }
                                z0(true);
                            }
                        }
                        z2 = false;
                        if (i2 == 2) {
                        }
                        z0(true);
                    }
                    z13 = !jqbVar.post_messages;
                    jqbVar.post_messages = z13;
                } else if (i2 == 0 || i2 == 2) {
                    z13 = !jqbVar.change_info;
                    jqbVar.change_info = z13;
                } else {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights19 = this.S;
                    z13 = !tL_chatBannedRights19.change_info;
                    tL_chatBannedRights19.change_info = z13;
                }
                ureVar = ureVar2;
                z2 = false;
                if (i2 == 2) {
                }
                z0(true);
            }
        }
    }

    public final /* synthetic */ void r0(t0c t0cVar, TwoStepVerificationActivity twoStepVerificationActivity, long j) {
        if (j != 0) {
            this.s = j;
            this.x = gg7.w1(this.currentAccount).O0(Long.valueOf(j));
            m0(t0cVar, twoStepVerificationActivity);
        }
    }

    public final void s0(jxb jxbVar, t0c t0cVar, TwoStepVerificationActivity twoStepVerificationActivity, j2e j2eVar) {
        int i;
        s8d s8dVar = this.w;
        if (jxbVar == null) {
            if (t0cVar != null) {
                this.b1.a(s8dVar);
                removeSelfFromStack();
                twoStepVerificationActivity.A0();
                twoStepVerificationActivity.finishFragment();
                return;
            }
            return;
        }
        if (getParentActivity() != null) {
            boolean equals = "PASSWORD_HASH_INVALID".equals(jxbVar.text);
            boolean z = this.I;
            byte b = 5;
            if (equals) {
                if (t0cVar == null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    bf bfVar = alertDialog$Builder.a;
                    if (z) {
                        bfVar.V = rf6.M0(2131751245, null);
                    } else {
                        bfVar.V = rf6.M0(2131751238, null);
                    }
                    bfVar.X = pm.X2(rf6.a0(null, null, 2131751216, this.x.title, iif.k(s8dVar, true)));
                    alertDialog$Builder.j(rf6.M0(2131751219, null), new td2(this, b));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    showDialog(bfVar);
                    return;
                }
                return;
            }
            if (!"PASSWORD_MISSING".equals(jxbVar.text) && !jxbVar.text.startsWith("PASSWORD_TOO_FRESH_") && !jxbVar.text.startsWith("SESSION_TOO_FRESH_")) {
                if ("SRP_ID_INVALID".equals(jxbVar.text)) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new twd(), new ym(this, twoStepVerificationActivity, (byte) 22), 8);
                    return;
                }
                if (!jxbVar.text.equals("CHANNELS_TOO_MUCH")) {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.A0();
                        twoStepVerificationActivity.finishFragment();
                    }
                    sk.e0(jxbVar, this, z, this.J, j2eVar);
                    return;
                }
                if (getParentActivity() == null || zhf.h(l5.a(this.currentAccount).a).p()) {
                    presentFragment(new a4f(1));
                    return;
                } else {
                    showDialog(new z76(5, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.A0();
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131751220, null);
            bf bfVar2 = alertDialog$Builder2.a;
            bfVar2.V = M0;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder2.n(linearLayout);
            TextView textView = new TextView(getParentActivity());
            int i2 = ave.d5;
            bwe.X(textView, i2, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((rf6.a0 ? 5 : 3) | 48);
            if (z) {
                dd8.p("EditChannelAdminTransferAlertText", null, 2131751206, new Object[]{iif.k(s8dVar, true)}, textView);
            } else {
                dd8.p("EditAdminTransferAlertText", null, 2131751224, new Object[]{iif.k(s8dVar, true)}, textView);
            }
            linearLayout.addView(textView, g2i.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getParentActivity());
            imageView.setImageResource(R.drawable.list_circle);
            imageView.setPadding(rf6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), rf6.a0 ? 0 : pm.M(11.0f), 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.s(imageView, i2, null, mode);
            TextView textView2 = new TextView(getParentActivity());
            bwe.X(textView2, i2, null);
            textView2.setTextSize(1, 16.0f);
            textView2.setGravity((rf6.a0 ? 5 : 3) | 48);
            textView2.setText(pm.X2(rf6.M0(2131751223, null)));
            if (rf6.a0) {
                linearLayout2.addView(textView2, g2i.o(-1, -2));
                linearLayout2.addView(imageView, g2i.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, g2i.o(-2, -2));
                linearLayout2.addView(textView2, g2i.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getParentActivity());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getParentActivity());
            imageView2.setImageResource(R.drawable.list_circle);
            imageView2.setPadding(rf6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), rf6.a0 ? 0 : pm.M(11.0f), 0);
            bwe.s(imageView2, i2, null, mode);
            TextView textView3 = new TextView(getParentActivity());
            bwe.X(textView3, i2, null);
            textView3.setTextSize(1, 16.0f);
            textView3.setGravity((rf6.a0 ? 5 : 3) | 48);
            textView3.setText(pm.X2(rf6.M0(2131751222, null)));
            if (rf6.a0) {
                linearLayout3.addView(textView3, g2i.o(-1, -2));
                i = 5;
                linearLayout3.addView(imageView2, g2i.r(-2, -2, 5));
            } else {
                i = 5;
                linearLayout3.addView(imageView2, g2i.o(-2, -2));
                linearLayout3.addView(textView3, g2i.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(jxbVar.text)) {
                alertDialog$Builder2.j(rf6.M0(2131751214, null), new td2(this, (byte) 6));
                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
            } else {
                TextView textView4 = new TextView(getParentActivity());
                bwe.X(textView4, i2, null);
                textView4.setTextSize(1, 16.0f);
                dd8.o(textView4, (rf6.a0 ? i : 3) | 48, null, 2131751221);
                linearLayout.addView(textView4, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder2.g(rf6.M0(2131747363, null), null);
            }
            showDialog(bfVar2);
        }
    }

    public final void t0(long j) {
        if (j != 0) {
            this.s = j;
            this.x = gg7.w1(this.currentAccount).O0(Long.valueOf(j));
            v0(true);
        }
    }

    public final /* synthetic */ boolean u0(jxb jxbVar) {
        x0(false);
        if (jxbVar == null || !"USER_PRIVACY_RESTRICTED".equals(jxbVar.text)) {
            return true;
        }
        if (!gd2.T(this.x)) {
            z76 z76Var = new z76(11, this.currentAccount, getResourceProvider(), getParentActivity(), this);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.w);
            z76Var.p1(this.x, arrayList, null, null, null);
            z76Var.show();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r1.codePointCount(0, r1.length()) > 16) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (r0.n0() == false) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z) {
        String str;
        ce2 ce2Var = this;
        if (ce2Var.L) {
            return;
        }
        boolean T = gd2.T(ce2Var.x);
        int i = ce2Var.H;
        byte b = 2;
        if (!T) {
            if (i != 1) {
                if (i == 0) {
                    if (ce2Var.n0()) {
                        if (ce2Var.z0 != -1) {
                            String str2 = ce2Var.W;
                        }
                    }
                }
                if (i == 2) {
                    if (ce2Var.W == null) {
                    }
                }
            }
            gg7.w1(ce2Var.currentAccount).R(ce2Var.getParentActivity(), ce2Var.s, ce2Var, new td2(ce2Var, (byte) 7), null);
            return;
        }
        boolean z2 = ce2Var.J;
        s8d s8dVar = ce2Var.w;
        jqb jqbVar = ce2Var.Q;
        if (z && z2 && !ce2Var.P && jqbVar.manage_linked_peers && jqbVar.change_info) {
            sk.s0(ce2Var, rf6.M0(2131751842, null), pm.X2(rf6.a0(null, null, 2131751844, nth.t(s8dVar))), rf6.M0(2131751843, null), false, new vd2(ce2Var, r6));
            return;
        }
        if (ce2Var.z0 != -1 && (str = ce2Var.W) != null && str.codePointCount(0, str.length()) > 16) {
            ce2Var.b.E0(ce2Var.z0);
            Vibrator vibrator = (Vibrator) ce2Var.getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            rc9 N = ce2Var.b.N(ce2Var.z0);
            if (N != null) {
                pm.E3(N.a);
                return;
            }
            return;
        }
        if (i == 0 || i == 2) {
            boolean z3 = ce2Var.I;
            if (z3) {
                jqbVar.pin_messages = false;
                jqbVar.manage_ranks = false;
            } else {
                jqbVar.edit_messages = false;
                jqbVar.post_messages = false;
            }
            if (jqbVar.change_info || jqbVar.post_messages || jqbVar.edit_messages || jqbVar.manage_direct_messages || jqbVar.manage_welcome_messages || jqbVar.delete_messages || jqbVar.ban_users || jqbVar.invite_users || ((ce2Var.K && jqbVar.manage_topics) || jqbVar.pin_messages || jqbVar.manage_ranks || jqbVar.add_admins || jqbVar.anonymous || jqbVar.manage_call || (z3 && (jqbVar.post_stories || jqbVar.edit_stories || jqbVar.delete_stories)))) {
                jqbVar.other = false;
            } else {
                jqbVar.other = true;
            }
        }
        if (i == 0) {
            byte b2 = ce2Var.b1 == null ? (byte) 1 : (byte) 0;
            ce2Var.x0(true);
            gg7.w1(ce2Var.currentAccount).i5(ce2Var.s, ce2Var.w, ce2Var.Q, ce2Var.W, ce2Var.I, ce2Var, (!ce2Var.d1 || z2) ? (byte) 0 : (byte) 1, false, null, new vd2(ce2Var, b), new td2(ce2Var, (byte) 8));
            ce2Var = ce2Var;
            r6 = b2;
        } else {
            if (i == 1) {
                if (ce2Var.z0 >= 0) {
                    s8e s8eVar = new s8e();
                    s8eVar.peer = gg7.o1(ce2Var.x);
                    s8eVar.participant = gg7.q1(s8dVar);
                    String str3 = ce2Var.W;
                    s8eVar.rank = str3 != null ? str3 : "";
                    ConnectionsManager.getInstance(ce2Var.currentAccount).sendRequest(s8eVar, null);
                }
                gg7.w1(ce2Var.currentAccount).f5(ce2Var.s, ce2Var.w, null, ce2Var.S, ce2Var.I, ce2Var.getFragmentForAlert(1), null);
                TLRPC.TL_chatBannedRights tL_chatBannedRights = ce2Var.S;
                if (tL_chatBannedRights.send_messages || tL_chatBannedRights.send_stickers || tL_chatBannedRights.embed_links || tL_chatBannedRights.send_media || tL_chatBannedRights.send_gifs || tL_chatBannedRights.send_games || tL_chatBannedRights.send_inline) {
                    b = 1;
                } else {
                    tL_chatBannedRights.until_date = 0;
                }
                zd2 zd2Var = ce2Var.b1;
                if (zd2Var != null) {
                    zd2Var.b(b, jqbVar, tL_chatBannedRights, ce2Var.W);
                }
            } else if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ce2Var.getParentActivity());
                String M0 = ce2Var.O ? rf6.M0(2131754455, null) : rf6.M0(2131754456, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                boolean z4 = gd2.T(ce2Var.x) && !ce2Var.x.megagroup;
                iqb iqbVar = ce2Var.x;
                String str4 = iqbVar != null ? iqbVar.title : "";
                bfVar.X = pm.X2(ce2Var.O ? z4 ? rf6.a0(null, null, 2131754449, str4) : rf6.a0(null, null, 2131754448, str4) : rf6.a0(null, null, 2131754392, iif.r(s8dVar), str4));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.j(ce2Var.O ? rf6.M0(2131754459, null) : rf6.M0(2131754456, null), new td2(ce2Var, r6));
                ce2Var.showDialog(bfVar);
                r6 = 0;
            }
        }
        if (r6 != 0) {
            ce2Var.finishFragment();
        }
    }

    public final void x0(boolean z) {
        this.L = z;
        this.simpleActionBar.getBackButton().setEnabled(!this.L);
        soa soaVar = this.h;
        if (soaVar != null) {
            soaVar.b(this.L);
        }
    }

    public final void y0(View view) {
        if (view instanceof xi5) {
            xi5 xi5Var = (xi5) view;
            String str = this.W;
            int codePointCount = 16 - (str != null ? str.codePointCount(0, str.length()) : 0);
            if (codePointCount > 4.8f) {
                xi5Var.setText2("");
                return;
            }
            xi5Var.setText2(String.format("%d", Integer.valueOf(codePointCount)));
            kpa textView2 = xi5Var.getTextView2();
            int i = codePointCount < 0 ? ave.j7 : ave.u6;
            bwe.W(textView2, i, null);
            textView2.setTag(Integer.valueOf(i));
        }
    }

    public final void z0(boolean z) {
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
                if (gd2.T(this.x)) {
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
        s8d s8dVar = this.w;
        if (z5) {
            if (!z3 && (i5 == 0 || ((i5 == 2 && this.O) || i5 == 1))) {
                this.s0 = i3;
                int i19 = i3 + 2;
                this.z0 = i3 + 1;
                i3 += 3;
                this.Z = i3;
                this.A0 = i19;
            }
            iqb iqbVar = this.x;
            if (iqbVar != null && iqbVar.creator && i5 == 0) {
                jqb jqbVar = this.Q;
                if (!z3 ? !(!jqbVar.change_info || !jqbVar.delete_messages || !jqbVar.ban_users || !jqbVar.invite_users || !jqbVar.pin_messages || !jqbVar.manage_ranks || !jqbVar.add_admins || !jqbVar.manage_call || ((z4 && !jqbVar.manage_topics) || !jqbVar.manage_welcome_messages)) : !(!jqbVar.change_info || !jqbVar.post_messages || !jqbVar.edit_messages || !jqbVar.delete_messages || !jqbVar.invite_users || !jqbVar.add_admins || !jqbVar.manage_call || !jqbVar.post_stories || !jqbVar.edit_stories || !jqbVar.delete_stories || !jqbVar.manage_direct_messages || !jqbVar.manage_welcome_messages)) {
                    if (!s8dVar.bot && !z2) {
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
            } else if (z3 || (this.W.isEmpty() && !(this.x.creator && iif.D(s8dVar)))) {
                int i25 = this.Z;
                i = i25 + 1;
                this.Z = i;
                this.v0 = i25;
            } else {
                int i26 = this.Z;
                this.s0 = i26;
                this.Z = i26 + 2;
                this.z0 = i26 + 1;
                if (this.x.creator && iif.D(s8dVar)) {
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
}

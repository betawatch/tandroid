// default package

import android.animation.ValueAnimator;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ah2 extends e implements r18 {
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
    public final TLRPC.TL_chatAdminRights Q;
    public int Q0;
    public final TLRPC.TL_chatAdminRights R;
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
    public zg2 a;
    public int a0;
    public int a1;
    public ev b;
    public int b0;
    public xg2 b1;
    public zs c;
    public int c0;
    public final String c1;
    public FrameLayout d;
    public int d0;
    public final boolean d1;
    public FrameLayout e;
    public int e0;
    public final boolean e1;
    public ko f;
    public int f0;
    public ValueAnimator f1;
    public int g0;
    public c3b h;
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
    public final TLRPC.User w;
    public int w0;
    public TLRPC.Chat x;
    public int x0;
    public TLRPC.ChatFull y;
    public int y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah2(long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean z, boolean z2, String str2) {
        super(null);
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        boolean z3;
        boolean z4;
        TLRPC.UserFull Y1;
        TLRPC.TL_chatBannedRights tL_chatBannedRights3;
        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = tL_chatAdminRights;
        this.L = false;
        this.N = 0.0f;
        this.O = false;
        this.P = false;
        this.V = "";
        this.d1 = z2;
        this.s = j2;
        TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(j));
        this.w = X1;
        this.H = i;
        this.M = z;
        boolean z5 = true;
        boolean z6 = !z;
        this.X0 = z6;
        this.S0 = z6;
        this.c1 = str2;
        this.x = getMessagesController().M0(Long.valueOf(this.s));
        this.y = getMessagesController().N0(this.s);
        this.Y = X1 != null && X1.bot_guard;
        String str3 = str != null ? str : "";
        this.W = str3;
        this.X = str3;
        this.J = dg2.Y(this.x);
        TLRPC.Chat chat = this.x;
        if (chat != null) {
            this.I = dg2.T(chat) && !this.x.megagroup;
            this.K = dg2.c0(this.x);
            chat = this.x;
            this.R = chat.admin_rights;
        }
        if (this.R == null) {
            this.R = l0(i != 2 || (chat != null && chat.creator));
        }
        if (i == 0 || i == 2) {
            if (i == 2 && (Y1 = getMessagesController().Y1(j)) != null) {
                TLRPC.TL_chatAdminRights tL_chatAdminRights4 = this.I ? Y1.bot_broadcast_admin_rights : Y1.bot_group_admin_rights;
                if (tL_chatAdminRights4 != null) {
                    if (tL_chatAdminRights3 == null) {
                        tL_chatAdminRights3 = tL_chatAdminRights4;
                    } else {
                        tL_chatAdminRights3.ban_users = tL_chatAdminRights3.ban_users || tL_chatAdminRights4.ban_users;
                        tL_chatAdminRights3.add_admins = tL_chatAdminRights3.add_admins || tL_chatAdminRights4.add_admins;
                        tL_chatAdminRights3.post_messages = tL_chatAdminRights3.post_messages || tL_chatAdminRights4.post_messages;
                        tL_chatAdminRights3.pin_messages = tL_chatAdminRights3.pin_messages || tL_chatAdminRights4.pin_messages;
                        tL_chatAdminRights3.manage_ranks = tL_chatAdminRights3.manage_ranks || tL_chatAdminRights4.manage_ranks;
                        tL_chatAdminRights3.delete_messages = tL_chatAdminRights3.delete_messages || tL_chatAdminRights4.delete_messages;
                        tL_chatAdminRights3.change_info = tL_chatAdminRights3.change_info || tL_chatAdminRights4.change_info;
                        tL_chatAdminRights3.anonymous = tL_chatAdminRights3.anonymous || tL_chatAdminRights4.anonymous;
                        tL_chatAdminRights3.edit_messages = tL_chatAdminRights3.edit_messages || tL_chatAdminRights4.edit_messages;
                        tL_chatAdminRights3.manage_call = tL_chatAdminRights3.manage_call || tL_chatAdminRights4.manage_call;
                        tL_chatAdminRights3.manage_topics = tL_chatAdminRights3.manage_topics || tL_chatAdminRights4.manage_topics;
                        tL_chatAdminRights3.post_stories = tL_chatAdminRights3.post_stories || tL_chatAdminRights4.post_stories;
                        tL_chatAdminRights3.edit_stories = tL_chatAdminRights3.edit_stories || tL_chatAdminRights4.edit_stories;
                        tL_chatAdminRights3.delete_stories = tL_chatAdminRights3.delete_stories || tL_chatAdminRights4.delete_stories;
                        tL_chatAdminRights3.manage_direct_messages = tL_chatAdminRights3.manage_direct_messages || tL_chatAdminRights4.manage_direct_messages;
                        tL_chatAdminRights3.manage_welcome_messages = tL_chatAdminRights3.manage_welcome_messages || tL_chatAdminRights4.manage_welcome_messages;
                        tL_chatAdminRights3.manage_linked_peers = tL_chatAdminRights3.manage_linked_peers || tL_chatAdminRights4.manage_linked_peers;
                        tL_chatAdminRights3.other = tL_chatAdminRights3.other || tL_chatAdminRights4.other;
                    }
                }
            }
            if (tL_chatAdminRights3 == null) {
                this.P = false;
                if (i == 2) {
                    tL_chatAdminRights2 = l0(false);
                    this.Q = tL_chatAdminRights2;
                    boolean z7 = this.I;
                    this.O = z7;
                    this.N = z7 ? 1.0f : 0.0f;
                    this.e1 = false;
                } else {
                    tL_chatAdminRights2 = new TLRPC.TL_chatAdminRights();
                    this.Q = tL_chatAdminRights2;
                    TLRPC.TL_chatAdminRights tL_chatAdminRights5 = this.R;
                    tL_chatAdminRights2.change_info = tL_chatAdminRights5.change_info;
                    tL_chatAdminRights2.post_messages = tL_chatAdminRights5.post_messages;
                    tL_chatAdminRights2.edit_messages = tL_chatAdminRights5.edit_messages;
                    tL_chatAdminRights2.delete_messages = tL_chatAdminRights5.delete_messages;
                    tL_chatAdminRights2.manage_call = tL_chatAdminRights5.manage_call;
                    tL_chatAdminRights2.ban_users = tL_chatAdminRights5.ban_users;
                    tL_chatAdminRights2.invite_users = tL_chatAdminRights5.invite_users;
                    tL_chatAdminRights2.pin_messages = tL_chatAdminRights5.pin_messages;
                    tL_chatAdminRights2.manage_ranks = tL_chatAdminRights5.manage_ranks;
                    tL_chatAdminRights2.manage_topics = tL_chatAdminRights5.manage_topics;
                    tL_chatAdminRights2.post_stories = tL_chatAdminRights5.post_stories;
                    tL_chatAdminRights2.edit_stories = tL_chatAdminRights5.edit_stories;
                    tL_chatAdminRights2.delete_stories = tL_chatAdminRights5.delete_stories;
                    tL_chatAdminRights2.manage_direct_messages = tL_chatAdminRights5.manage_direct_messages;
                    tL_chatAdminRights2.manage_welcome_messages = tL_chatAdminRights5.manage_welcome_messages;
                    tL_chatAdminRights2.manage_linked_peers = tL_chatAdminRights5.manage_linked_peers;
                    tL_chatAdminRights2.other = tL_chatAdminRights5.other;
                    this.e1 = false;
                }
            } else {
                this.P = true;
                TLRPC.TL_chatAdminRights tL_chatAdminRights6 = new TLRPC.TL_chatAdminRights();
                this.Q = tL_chatAdminRights6;
                boolean z8 = tL_chatAdminRights3.change_info;
                tL_chatAdminRights6.change_info = z8;
                boolean z9 = tL_chatAdminRights3.post_messages;
                tL_chatAdminRights6.post_messages = z9;
                boolean z10 = tL_chatAdminRights3.edit_messages;
                tL_chatAdminRights6.edit_messages = z10;
                boolean z11 = tL_chatAdminRights3.delete_messages;
                tL_chatAdminRights6.delete_messages = z11;
                boolean z12 = tL_chatAdminRights3.manage_call;
                tL_chatAdminRights6.manage_call = z12;
                boolean z13 = tL_chatAdminRights3.ban_users;
                tL_chatAdminRights6.ban_users = z13;
                boolean z14 = tL_chatAdminRights3.invite_users;
                tL_chatAdminRights6.invite_users = z14;
                boolean z15 = tL_chatAdminRights3.pin_messages;
                tL_chatAdminRights6.pin_messages = z15;
                boolean z16 = tL_chatAdminRights3.manage_ranks;
                tL_chatAdminRights6.manage_ranks = z16;
                boolean z17 = tL_chatAdminRights3.manage_topics;
                tL_chatAdminRights6.manage_topics = z17;
                tL_chatAdminRights6.post_stories = tL_chatAdminRights3.post_stories;
                tL_chatAdminRights6.edit_stories = tL_chatAdminRights3.edit_stories;
                tL_chatAdminRights6.delete_stories = tL_chatAdminRights3.delete_stories;
                boolean z18 = tL_chatAdminRights3.manage_direct_messages;
                tL_chatAdminRights6.manage_direct_messages = z18;
                boolean z19 = tL_chatAdminRights3.manage_welcome_messages;
                tL_chatAdminRights6.manage_welcome_messages = z19;
                boolean z20 = tL_chatAdminRights3.manage_linked_peers;
                tL_chatAdminRights6.manage_linked_peers = z20;
                boolean z21 = tL_chatAdminRights3.add_admins;
                tL_chatAdminRights6.add_admins = z21;
                boolean z22 = tL_chatAdminRights3.anonymous;
                tL_chatAdminRights6.anonymous = z22;
                boolean z23 = tL_chatAdminRights3.other;
                tL_chatAdminRights6.other = z23;
                boolean z24 = z8 || z9 || z18 || z19 || z10 || z11 || z13 || z14 || z20 || z15 || z16 || z21 || z12 || z22 || z17 || z23;
                this.e1 = z24;
                if (i == 2) {
                    boolean z25 = this.I || z24;
                    this.O = z25;
                    this.N = z25 ? 1.0f : 0.0f;
                    this.e1 = false;
                }
                tL_chatAdminRights2 = tL_chatAdminRights6;
            }
            TLRPC.Chat chat2 = this.x;
            if (chat2 != null) {
                this.T = chat2.default_banned_rights;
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
                tL_chatAdminRights2.change_info = true;
            }
            if (!tL_chatBannedRights5.pin_messages) {
                tL_chatAdminRights2.pin_messages = z3;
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
                this.V = dg2.D(tL_chatBannedRights6);
                if (tL_chatBannedRights2 != null && tL_chatBannedRights2.view_messages) {
                    z5 = false;
                }
                this.e1 = z5;
            }
            z4 = false;
        }
        A0(z4);
    }

    public static TLRPC.TL_chatAdminRights l0(boolean z) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights = new TLRPC.TL_chatAdminRights();
        tL_chatAdminRights.manage_linked_peers = z;
        tL_chatAdminRights.manage_ranks = z;
        tL_chatAdminRights.manage_welcome_messages = z;
        tL_chatAdminRights.manage_direct_messages = z;
        tL_chatAdminRights.delete_stories = z;
        tL_chatAdminRights.edit_stories = z;
        tL_chatAdminRights.post_stories = z;
        tL_chatAdminRights.manage_topics = z;
        tL_chatAdminRights.manage_call = z;
        tL_chatAdminRights.add_admins = z;
        tL_chatAdminRights.pin_messages = z;
        tL_chatAdminRights.invite_users = z;
        tL_chatAdminRights.ban_users = z;
        tL_chatAdminRights.delete_messages = z;
        tL_chatAdminRights.edit_messages = z;
        tL_chatAdminRights.post_messages = z;
        tL_chatAdminRights.change_info = z;
        return tL_chatAdminRights;
    }

    public static TLRPC.TL_chatAdminRights w0(TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatAdminRights tL_chatAdminRights2) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = new TLRPC.TL_chatAdminRights();
        boolean z = true;
        tL_chatAdminRights3.change_info = tL_chatAdminRights.change_info || tL_chatAdminRights2.change_info;
        tL_chatAdminRights3.post_messages = tL_chatAdminRights.post_messages || tL_chatAdminRights2.post_messages;
        tL_chatAdminRights3.edit_messages = tL_chatAdminRights.edit_messages || tL_chatAdminRights2.edit_messages;
        tL_chatAdminRights3.delete_messages = tL_chatAdminRights.delete_messages || tL_chatAdminRights2.delete_messages;
        tL_chatAdminRights3.ban_users = tL_chatAdminRights.ban_users || tL_chatAdminRights2.ban_users;
        tL_chatAdminRights3.invite_users = tL_chatAdminRights.invite_users || tL_chatAdminRights2.invite_users;
        tL_chatAdminRights3.pin_messages = tL_chatAdminRights.pin_messages || tL_chatAdminRights2.pin_messages;
        tL_chatAdminRights3.manage_ranks = tL_chatAdminRights.manage_ranks || tL_chatAdminRights2.manage_ranks;
        tL_chatAdminRights3.add_admins = tL_chatAdminRights.add_admins || tL_chatAdminRights2.add_admins;
        tL_chatAdminRights3.manage_call = tL_chatAdminRights.manage_call || tL_chatAdminRights2.manage_call;
        tL_chatAdminRights3.manage_topics = tL_chatAdminRights.manage_topics || tL_chatAdminRights2.manage_topics;
        tL_chatAdminRights3.post_stories = tL_chatAdminRights.post_stories || tL_chatAdminRights2.post_stories;
        tL_chatAdminRights3.edit_stories = tL_chatAdminRights.edit_stories || tL_chatAdminRights2.edit_stories;
        tL_chatAdminRights3.delete_stories = tL_chatAdminRights.delete_stories || tL_chatAdminRights2.delete_stories;
        tL_chatAdminRights3.manage_direct_messages = tL_chatAdminRights.manage_direct_messages || tL_chatAdminRights2.manage_direct_messages;
        tL_chatAdminRights3.manage_welcome_messages = tL_chatAdminRights.manage_welcome_messages || tL_chatAdminRights2.manage_welcome_messages;
        if (!tL_chatAdminRights.manage_linked_peers && !tL_chatAdminRights2.manage_linked_peers) {
            z = false;
        }
        tL_chatAdminRights3.manage_linked_peers = z;
        return tL_chatAdminRights3;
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
                if (dg2.T(this.x)) {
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
        TLRPC.User user = this.w;
        if (z5) {
            if (!z3 && (i5 == 0 || ((i5 == 2 && this.O) || i5 == 1))) {
                this.s0 = i3;
                int i19 = i3 + 2;
                this.z0 = i3 + 1;
                i3 += 3;
                this.Z = i3;
                this.A0 = i19;
            }
            TLRPC.Chat chat = this.x;
            if (chat != null && chat.creator && i5 == 0) {
                TLRPC.TL_chatAdminRights tL_chatAdminRights = this.Q;
                if (!z3 ? !(!tL_chatAdminRights.change_info || !tL_chatAdminRights.delete_messages || !tL_chatAdminRights.ban_users || !tL_chatAdminRights.invite_users || !tL_chatAdminRights.pin_messages || !tL_chatAdminRights.manage_ranks || !tL_chatAdminRights.add_admins || !tL_chatAdminRights.manage_call || ((z4 && !tL_chatAdminRights.manage_topics) || !tL_chatAdminRights.manage_welcome_messages)) : !(!tL_chatAdminRights.change_info || !tL_chatAdminRights.post_messages || !tL_chatAdminRights.edit_messages || !tL_chatAdminRights.delete_messages || !tL_chatAdminRights.invite_users || !tL_chatAdminRights.add_admins || !tL_chatAdminRights.manage_call || !tL_chatAdminRights.post_stories || !tL_chatAdminRights.edit_stories || !tL_chatAdminRights.delete_stories || !tL_chatAdminRights.manage_direct_messages || !tL_chatAdminRights.manage_welcome_messages)) {
                    if (!user.bot && !z2) {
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
            } else if (z3 || (this.W.isEmpty() && !(this.x.creator && muc.D(user)))) {
                int i25 = this.Z;
                i = i25 + 1;
                this.Z = i;
                this.v0 = i25;
            } else {
                int i26 = this.Z;
                this.s0 = i26;
                this.Z = i26 + 2;
                this.z0 = i26 + 1;
                if (this.x.creator && muc.D(user)) {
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
        hashSet.add(Integer.valueOf(j6c.y5));
        hashSet.add(Integer.valueOf(j6c.x5));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.B6));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.j7));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        z2b z2bVar = this.simpleActionBar;
        int i = this.H;
        if (i == 0) {
            z2bVar.setTitle(on6.M0(2131751291, null));
        } else if (i == 2) {
            z2bVar.setTitle(on6.M0(2131754456, null));
        } else {
            z2bVar.setTitle(on6.M0(2131743249, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 28));
        if (this.M || (!this.I && this.x.creator && muc.D(this.w))) {
            this.h = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        }
        da1 da1Var = new da1(this, context, b);
        this.fragmentView = da1Var;
        da1Var.setFocusableInTouchMode(true);
        ev evVar = new ev((byte) 12, context, (Object) this);
        this.b = evVar;
        boolean z = false;
        evVar.setClipChildren(i != 2);
        zs zsVar = new zs((byte) 4, b, z);
        this.c = zsVar;
        zsVar.E = (byte) 100;
        this.b.setLayoutManager(zsVar);
        ev evVar2 = this.b;
        zg2 zg2Var = new zg2(this, context);
        this.a = zg2Var;
        evVar2.setAdapter(zg2Var);
        pg3 pg3Var = new pg3();
        if (i == 2) {
            this.b.setResetSelectorOnChanged(false);
        }
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.b.setItemAnimator(pg3Var);
        this.b.setVerticalScrollbarPosition(on6.a0 ? 1 : 2);
        da1Var.addView(this.b, zdf.c(-1.0f, -1));
        this.b.y1();
        this.b.setOnScrollListener(new x(this, (byte) 25));
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 10));
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            TLRPC.Chat chat = this.x;
            if (chat == null || chatFull.id != chat.id) {
                return;
            }
            this.y = chatFull;
            k0();
            return;
        }
        if (i == v18.A1) {
            if ((-this.s) == ((Long) objArr[0]).longValue()) {
                aw5 aw5Var = this.parentLayout;
                if (aw5Var == null || aw5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        id2 id2Var = new id2(this, (byte) 1);
        arrayList.add(new o7c(this.b, 0, new Class[]{e3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.O6));
        arrayList.add(new o7c(this.b, 0, new Class[]{e3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.P6));
        arrayList.add(new o7c(this.b, 262144, new Class[]{qq5.class}, new String[]{"textView2"}, (Drawable[]) null, (n7c) null, j6c.j7));
        arrayList.add(new o7c(this.b, 0, new Class[]{vtc.class}, new String[]{"statusColor"}, (Drawable[]) null, id2Var, j6c.s6));
        arrayList.add(new o7c(this.b, 0, new Class[]{vtc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, id2Var, j6c.h6));
        arrayList.add(new o7c((View) null, 0, new Class[]{ml3.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.k5));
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
            if (!(i == 1 ? this.V.equals(dg2.D(this.S)) : this.X.equals(this.W))) {
                byte b = 0;
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = on6.M0(2131743248, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = cm.V2(on6.a0("UserRestrictionsApplyChangesText", null, 2131743247, ep7.s1(this.currentAccount).M0(Long.valueOf(this.s)).title));
                    alertDialog$Builder.j(on6.M0(2131754201, null), new rg2(this, b));
                    alertDialog$Builder.g(on6.M0(2131747186, null), new rg2(this, (byte) 4));
                    showDialog(eeVar);
                }
                return false;
            }
        }
        return true;
    }

    public final void k0() {
        boolean z;
        TLRPC.User user;
        int i = this.o0;
        if (i >= 0) {
            e3c e3cVar = (e3c) this.c.m(i);
            if (e3cVar == null) {
                this.a.g(this.o0);
                return;
            }
            TLRPC.ChatFull chatFull = this.y;
            if (chatFull != null && (user = this.w) != null) {
                if ((this.r ? this.n : chatFull.guard_bot_id) == user.id) {
                    z = true;
                    e3cVar.setChecked(z);
                }
            }
            z = false;
            e3cVar.setChecked(z);
        }
    }

    public final void m0(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getParentActivity() == null) {
            return;
        }
        if (tL_inputCheckPasswordSRP != null && !dg2.T(this.x)) {
            ep7.s1(this.currentAccount).R(getParentActivity(), this.s, this, new df((Object) this, (Object) tL_inputCheckPasswordSRP, (Object) twoStepVerificationActivity, (byte) 29), null);
            return;
        }
        TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
        if (dg2.T(this.x)) {
            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
            tL_channels_editCreator.channel = tL_inputChannel;
            TLRPC.Chat chat = this.x;
            tL_inputChannel.channel_id = chat.id;
            tL_inputChannel.access_hash = chat.access_hash;
        } else {
            tL_channels_editCreator.channel = new TLRPC.TL_inputChannelEmpty();
        }
        tL_channels_editCreator.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
        tL_channels_editCreator.user_id = getMessagesController().q1(this.w);
        getConnectionsManager().sendRequest(tL_channels_editCreator, new xv0((Object) this, (Object) tL_inputCheckPasswordSRP, (Object) twoStepVerificationActivity, (Object) tL_channels_editCreator, (byte) 4));
    }

    public final boolean n0() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights = this.Q;
        boolean z = tL_chatAdminRights.change_info;
        boolean z2 = this.K;
        if (z && tL_chatAdminRights.delete_messages && tL_chatAdminRights.ban_users && tL_chatAdminRights.invite_users && tL_chatAdminRights.pin_messages && tL_chatAdminRights.manage_ranks && ((!z2 || tL_chatAdminRights.manage_topics) && tL_chatAdminRights.manage_call && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous)) {
            return true;
        }
        if (z || tL_chatAdminRights.delete_messages || tL_chatAdminRights.ban_users || tL_chatAdminRights.invite_users || tL_chatAdminRights.pin_messages || tL_chatAdminRights.manage_ranks) {
            return false;
        }
        return ((z2 && tL_chatAdminRights.manage_topics) || tL_chatAdminRights.manage_call || tL_chatAdminRights.add_admins || tL_chatAdminRights.anonymous) ? false : true;
    }

    public final void o0(sud sudVar, View view) {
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
                    DatePickerDialog datePickerDialog = new DatePickerDialog(getParentActivity(), new DatePickerDialog.OnDateSetListener() { // from class: ug2
                        @Override // android.app.DatePickerDialog.OnDateSetListener
                        public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                            final ah2 ah2Var = ah2.this;
                            ah2Var.getClass();
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.clear();
                            calendar2.set(i, i2, i3);
                            final int time = (int) (calendar2.getTime().getTime() / 1000);
                            try {
                                TimePickerDialog timePickerDialog = new TimePickerDialog(ah2Var.getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: wg2
                                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                                    public final void onTimeSet(TimePicker timePicker, int i4, int i5) {
                                        ah2 ah2Var2 = ah2.this;
                                        ah2Var2.S.until_date = (i5 * 60) + (i4 * 3600) + time;
                                        ah2Var2.a.g(ah2Var2.Q0);
                                    }
                                }, 0, 0, true);
                                timePickerDialog.setButton(-1, on6.M0(2131745148, null), timePickerDialog);
                                timePickerDialog.setButton(-2, on6.M0(2131752564, null), new vg2());
                                ah2Var.showDialog(timePickerDialog);
                            } catch (Exception e) {
                                pj4.g(e, true);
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
                    datePickerDialog.setButton(-1, on6.M0(2131745148, null), datePickerDialog);
                    datePickerDialog.setButton(-2, on6.M0(2131752564, null), new vg2());
                    datePickerDialog.setOnShowListener(new dh(datePicker, b));
                    showDialog(datePickerDialog);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        } else {
            this.S.until_date = ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 2592000;
            this.a.g(this.Q0);
        }
        ((jz0) sudVar.b).z0.run();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return j0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.A1);
        getNotificationCenter().b(this, v18.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.A1);
        getNotificationCenter().n(this, v18.V);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        zg2 zg2Var = this.a;
        if (zg2Var != null) {
            zg2Var.f();
        }
        cm.Y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0(long j) {
        TLRPC.ChatFull chatFull = this.y;
        long j2 = chatFull != null ? chatFull.guard_bot_id : 0L;
        TLRPC.User X1 = j2 != 0 ? getMessagesController().X1(Long.valueOf(j2)) : null;
        if (X1 != null && j != 0 && X1.id != j) {
            new bp5(getParentActivity(), this.resourceProvider, X1, this.w, new sg2(this, j, (byte) 0)).show();
            return;
        }
        this.n = j;
        this.r = true;
        k0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:266:0x0483, code lost:
    
        if (r8.change_info != false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x04d7, code lost:
    
        if (r8.pin_messages != false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0505, code lost:
    
        if (r5.creator == false) goto L294;
     */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0761  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0(Context context, View view, int i) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.Chat chat;
        boolean z5;
        boolean z6;
        boolean z7;
        View m;
        boolean z8 = this.M;
        int i2 = this.H;
        if (z8 || (this.x.creator && i2 == 0 && i == this.i0)) {
            if (i == this.D0) {
                if (!(view instanceof e3c) || ((e3c) view).isEnabled()) {
                    this.E0 = !this.E0;
                    A0(false);
                    this.a.g(this.D0);
                    boolean z9 = this.E0;
                    zg2 zg2Var = this.a;
                    int i3 = this.D0 + 1;
                    if (z9) {
                        zg2Var.p(i3, 10);
                        return;
                    } else {
                        zg2Var.q(i3, 10);
                        return;
                    }
                }
                return;
            }
            int i4 = this.R0;
            int i5 = 3;
            if (i == i4) {
                if (!(view instanceof e3c) || ((e3c) view).isEnabled()) {
                    this.S0 = !this.S0;
                    A0(false);
                    this.a.g(this.R0);
                    boolean z10 = this.S0;
                    zg2 zg2Var2 = this.a;
                    int i6 = this.R0 + 1;
                    if (z10) {
                        zg2Var2.p(i6, 3);
                        return;
                    } else {
                        zg2Var2.q(i6, 3);
                        return;
                    }
                }
                return;
            }
            int i7 = this.W0;
            if (i == i7) {
                if (!(view instanceof e3c) || ((e3c) view).isEnabled()) {
                    this.X0 = !this.X0;
                    A0(false);
                    this.a.g(this.W0);
                    boolean z11 = this.X0;
                    zg2 zg2Var3 = this.a;
                    int i8 = this.W0 + 1;
                    if (z11) {
                        zg2Var3.p(i8, 3);
                        return;
                    } else {
                        zg2Var3.q(i8, 3);
                        return;
                    }
                }
                return;
            }
            TLRPC.User user = this.w;
            if (i == 0) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            int i9 = this.t0;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.Q;
            if (i == i9) {
                if (i2 == 0) {
                    ep7.s1(this.currentAccount).e5(this.s, this.w, new TLRPC.TL_chatAdminRights(), this.W, this.I, getFragmentForAlert(0), this.d1, false, null, null, null);
                    xg2 xg2Var = this.b1;
                    if (xg2Var != null) {
                        xg2Var.b(0, tL_chatAdminRights, this.S, this.W);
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
                    sud sudVar = new sud(context, (f6c) null);
                    Object obj = sudVar.b;
                    ((jz0) obj).w0 = false;
                    LinearLayout k = le9.k(context, 1);
                    qq5 qq5Var = new qq5(context, j6c.h5, 23, 15, false, null);
                    qq5Var.setHeight(47);
                    qq5Var.setText(on6.M0(2131743236, null));
                    k.addView(qq5Var);
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    k.addView(linearLayout, zdf.o(-1, -2));
                    int i10 = 5;
                    dz0[] dz0VarArr = new dz0[5];
                    int i11 = 0;
                    while (i11 < i10) {
                        dz0 dz0Var = new dz0(0, null, context);
                        dz0VarArr[i11] = dz0Var;
                        dz0Var.setPadding(cm.M(7.0f), 0, cm.M(7.0f), 0);
                        dz0VarArr[i11].setTag(Integer.valueOf(i11));
                        dz0VarArr[i11].setBackgroundDrawable(j6c.K0(false));
                        dz0VarArr[i11].a(i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != i5 ? on6.M0(2131743237, null) : on6.G(1, "Months", new Object[0]) : on6.G(1, "Weeks", new Object[0]) : on6.G(1, "Days", new Object[0]) : on6.M0(2131743206, null), 0, null, false);
                        linearLayout.addView(dz0VarArr[i11], zdf.o(-1, -2));
                        dz0VarArr[i11].setOnClickListener(new wd1((Object) this, (Object) sudVar, (byte) 19));
                        i11++;
                        i10 = 5;
                        i5 = 3;
                    }
                    jz0 jz0Var = (jz0) obj;
                    jz0Var.Q = k;
                    showDialog(jz0Var);
                    return;
                }
                return;
            }
            boolean z12 = view instanceof gk2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = this.T;
            if (z12) {
                gk2 gk2Var = (gk2) view;
                int i12 = this.T0;
                if (i == i12 || i == this.U0 || i == this.V0) {
                    if (i == i12) {
                        z5 = !tL_chatAdminRights.post_messages;
                        tL_chatAdminRights.post_messages = z5;
                    } else if (i == this.U0) {
                        z5 = !tL_chatAdminRights.edit_messages;
                        tL_chatAdminRights.edit_messages = z5;
                    } else {
                        z5 = !tL_chatAdminRights.delete_messages;
                        tL_chatAdminRights.delete_messages = z5;
                    }
                    this.a.g(i4);
                    gk2Var.c(z5, true);
                    return;
                }
                int i13 = this.Y0;
                if (i == i13 || i == this.Z0 || i == this.a1) {
                    if (i == i13) {
                        z6 = !tL_chatAdminRights.post_stories;
                        tL_chatAdminRights.post_stories = z6;
                    } else if (i == this.Z0) {
                        z6 = !tL_chatAdminRights.edit_stories;
                        tL_chatAdminRights.edit_stories = z6;
                    } else {
                        z6 = !tL_chatAdminRights.delete_stories;
                        tL_chatAdminRights.delete_stories = z6;
                    }
                    this.a.g(i7);
                    gk2Var.c(z6, true);
                    return;
                }
                if (i2 != 1 || this.S == null) {
                    return;
                }
                gk2Var.b();
                if (gk2Var.r.b != null) {
                    if (i2 != 2) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = on6.M0(2131743241, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131743240, null);
                        alertDialog$Builder.j(on6.M0(2131747437, null), null);
                        eeVar.show();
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
                        cm.E3(m);
                        uy0.H.a();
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
                gk2Var.c(!z7, true);
                return;
            }
            if (view instanceof e3c) {
                e3c e3cVar = (e3c) view;
                Switch r1 = e3cVar.d;
                if (r1.J != null) {
                    if (i2 != 2) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                        String M02 = on6.M0(2131743241, null);
                        ee eeVar2 = alertDialog$Builder2.a;
                        eeVar2.V = M02;
                        eeVar2.X = on6.M0(2131743240, null);
                        alertDialog$Builder2.j(on6.M0(2131747437, null), null);
                        eeVar2.show();
                        return;
                    }
                    return;
                }
                if (!e3cVar.isEnabled()) {
                    if (i2 == 2 || i2 == 0) {
                        if ((i != this.b0 || tL_chatBannedRights3 == null || tL_chatBannedRights3.change_info) && ((i != this.l0 || tL_chatBannedRights3 == null || tL_chatBannedRights3.pin_messages) && (i != this.m0 || tL_chatBannedRights3 == null || tL_chatBannedRights3.edit_rank))) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                        String M03 = on6.M0(2131743241, null);
                        ee eeVar3 = alertDialog$Builder3.a;
                        eeVar3.V = M03;
                        eeVar3.X = on6.M0(2131743239, null);
                        alertDialog$Builder3.j(on6.M0(2131747437, null), null);
                        eeVar3.show();
                        return;
                    }
                    return;
                }
                if (i2 != 2 && i != this.o0) {
                    e3cVar.setChecked(!r1.h);
                }
                boolean z13 = r1.h;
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
                        if (childAt instanceof e3c) {
                            boolean z14 = this.O;
                            if (z14) {
                                int i15 = this.a0;
                                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = this.R;
                                if (U == i15) {
                                    z4 = tL_chatAdminRights2.add_admins || ((chat = this.x) != null && chat.creator);
                                    z3 = z14;
                                } else if (U == this.b0) {
                                    z3 = tL_chatAdminRights.change_info;
                                    if (tL_chatAdminRights2.change_info) {
                                    }
                                    z4 = false;
                                } else if (U == this.c0) {
                                    z3 = tL_chatAdminRights.post_messages;
                                    z4 = tL_chatAdminRights2.post_messages;
                                } else if (U == this.d0) {
                                    z3 = tL_chatAdminRights.manage_direct_messages;
                                    z4 = tL_chatAdminRights2.manage_direct_messages;
                                } else if (U == this.e0) {
                                    z3 = tL_chatAdminRights.manage_welcome_messages;
                                    z4 = tL_chatAdminRights2.manage_welcome_messages;
                                } else if (U == this.f0) {
                                    z3 = tL_chatAdminRights.edit_messages;
                                    z4 = tL_chatAdminRights2.edit_messages;
                                } else if (U == this.g0) {
                                    z3 = tL_chatAdminRights.delete_messages;
                                    z4 = tL_chatAdminRights2.delete_messages;
                                } else if (U == this.j0) {
                                    z3 = tL_chatAdminRights.ban_users;
                                    z4 = tL_chatAdminRights2.ban_users;
                                } else if (U == this.k0) {
                                    z3 = tL_chatAdminRights.invite_users;
                                    z4 = tL_chatAdminRights2.invite_users;
                                } else if (U == this.l0) {
                                    z3 = tL_chatAdminRights.pin_messages;
                                    if (tL_chatAdminRights2.pin_messages) {
                                    }
                                    z4 = false;
                                } else if (U == this.m0) {
                                    z3 = tL_chatAdminRights.manage_ranks;
                                    z4 = tL_chatAdminRights2.manage_ranks;
                                } else if (U == this.O0) {
                                    z3 = tL_chatAdminRights.manage_call;
                                    z4 = tL_chatAdminRights2.manage_call;
                                } else if (U == this.h0) {
                                    z3 = tL_chatAdminRights.add_admins;
                                    z4 = tL_chatAdminRights2.add_admins;
                                } else {
                                    if (U == this.i0) {
                                        z3 = tL_chatAdminRights.anonymous;
                                        if (!tL_chatAdminRights2.anonymous) {
                                            TLRPC.Chat chat2 = this.x;
                                            if (chat2 != null) {
                                            }
                                        }
                                        z4 = true;
                                    } else if (U == this.q0) {
                                        z3 = tL_chatAdminRights.manage_topics;
                                        z4 = tL_chatAdminRights2.manage_topics;
                                    } else if (U == this.r0) {
                                        z3 = tL_chatAdminRights.manage_linked_peers;
                                        z4 = tL_chatAdminRights2.manage_linked_peers;
                                    } else {
                                        z3 = false;
                                    }
                                    z4 = false;
                                }
                                e3c e3cVar2 = (e3c) childAt;
                                e3cVar2.setChecked(z3);
                                e3cVar2.b(z4, true);
                            } else if ((U != this.b0 || tL_chatBannedRights3.change_info) && ((U != this.l0 || tL_chatBannedRights3.pin_messages) && (U != this.m0 || tL_chatBannedRights3.edit_rank))) {
                                e3c e3cVar3 = (e3c) childAt;
                                e3cVar3.setChecked(false);
                                e3cVar3.b(U == this.a0, true);
                            } else {
                                e3c e3cVar4 = (e3c) childAt;
                                e3cVar4.setChecked(true);
                                e3cVar4.b(false, false);
                            }
                        }
                    }
                    this.a.f();
                    ko koVar = this.f;
                    if (koVar != null) {
                        StringBuilder sb = new StringBuilder(on6.M0(2131754452, null));
                        sb.append(" ");
                        sb.append(on6.M0(this.O ? 2131754451 : 2131754450, null));
                        koVar.c(sb.toString(), true, this.O);
                    }
                    ValueAnimator valueAnimator = this.f1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.f1 = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, this.O ? 1.0f : 0.0f);
                    this.f1 = ofFloat;
                    ofFloat.addUpdateListener(new h12(this, (byte) 10));
                    this.f1.setDuration((long) (Math.abs(this.N - (this.O ? 1.0f : 0.0f)) * 200.0f));
                    this.f1.start();
                } else if (i == this.b0) {
                    if (i2 == 0 || i2 == 2) {
                        z13 = !tL_chatAdminRights.change_info;
                        tL_chatAdminRights.change_info = z13;
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights14 = this.S;
                        z13 = !tL_chatBannedRights14.change_info;
                        tL_chatBannedRights14.change_info = z13;
                    }
                } else if (i == this.c0) {
                    z13 = !tL_chatAdminRights.post_messages;
                    tL_chatAdminRights.post_messages = z13;
                } else if (i == this.o0) {
                    String t = gl3.t(user);
                    String M04 = on6.M0(2131754167, null);
                    String M05 = on6.M0(!z13 ? 2131754176 : 2131754185, null);
                    boolean z15 = this.I;
                    ek.s0(this, M04, cm.V2(on6.a0(null, null, z13 ? z15 ? 2131754178 : 2131754177 : z15 ? 2131754169 : 2131754168, t)), M05, false, new sg2(this, !z13 ? user.id : 0L, (byte) 1));
                } else if (i == this.e0) {
                    z13 = !tL_chatAdminRights.manage_welcome_messages;
                    tL_chatAdminRights.manage_welcome_messages = z13;
                } else if (i == this.d0) {
                    z13 = !tL_chatAdminRights.manage_direct_messages;
                    tL_chatAdminRights.manage_direct_messages = z13;
                } else if (i == this.f0) {
                    z13 = !tL_chatAdminRights.edit_messages;
                    tL_chatAdminRights.edit_messages = z13;
                } else if (i == this.g0) {
                    z13 = !tL_chatAdminRights.delete_messages;
                    tL_chatAdminRights.delete_messages = z13;
                } else if (i == this.h0) {
                    z13 = !tL_chatAdminRights.add_admins;
                    tL_chatAdminRights.add_admins = z13;
                } else if (i == this.i0) {
                    z13 = !tL_chatAdminRights.anonymous;
                    tL_chatAdminRights.anonymous = z13;
                } else if (i == this.j0) {
                    z13 = !tL_chatAdminRights.ban_users;
                    tL_chatAdminRights.ban_users = z13;
                } else if (i == this.O0) {
                    z13 = !tL_chatAdminRights.manage_call;
                    tL_chatAdminRights.manage_call = z13;
                } else if (i == this.q0) {
                    if (i2 == 0 || i2 == 2) {
                        z13 = !tL_chatAdminRights.manage_topics;
                        tL_chatAdminRights.manage_topics = z13;
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights15 = this.S;
                        z13 = !tL_chatBannedRights15.manage_topics;
                        tL_chatBannedRights15.manage_topics = z13;
                    }
                } else if (i == this.r0) {
                    if (i2 == 0 || i2 == 2) {
                        z13 = !tL_chatAdminRights.manage_linked_peers;
                        tL_chatAdminRights.manage_linked_peers = z13;
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights16 = this.S;
                        z13 = !tL_chatBannedRights16.manage_linked_peers;
                        tL_chatBannedRights16.manage_linked_peers = z13;
                    }
                } else if (i == this.k0) {
                    if (i2 == 0 || i2 == 2) {
                        z13 = !tL_chatAdminRights.invite_users;
                        tL_chatAdminRights.invite_users = z13;
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights17 = this.S;
                        z13 = !tL_chatBannedRights17.invite_users;
                        tL_chatBannedRights17.invite_users = z13;
                    }
                } else if (i == this.l0) {
                    if (i2 == 0 || i2 == 2) {
                        z13 = !tL_chatAdminRights.pin_messages;
                        tL_chatAdminRights.pin_messages = z13;
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights18 = this.S;
                        z13 = !tL_chatBannedRights18.pin_messages;
                        tL_chatBannedRights18.pin_messages = z13;
                    }
                } else if (i == this.m0) {
                    if (i2 == 0 || i2 == 2) {
                        z13 = !tL_chatAdminRights.manage_ranks;
                        tL_chatAdminRights.manage_ranks = z13;
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights19 = this.S;
                        z13 = !tL_chatBannedRights19.edit_rank;
                        tL_chatBannedRights19.edit_rank = z13;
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
                        e3cVar.setChecked((this.O && z13) ? true : z2);
                    }
                    A0(true);
                }
                z2 = false;
                if (i2 == 2) {
                }
                A0(true);
            }
        }
    }

    public final /* synthetic */ void r0(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, long j) {
        if (j != 0) {
            this.s = j;
            this.x = ep7.s1(this.currentAccount).M0(Long.valueOf(j));
            m0(tL_inputCheckPasswordSRP, twoStepVerificationActivity);
        }
    }

    public final void s0(TLRPC.TL_error tL_error, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, TLRPC.TL_channels_editCreator tL_channels_editCreator) {
        int i;
        TLRPC.User user = this.w;
        if (tL_error == null) {
            if (tL_inputCheckPasswordSRP != null) {
                this.b1.a(user);
                removeSelfFromStack();
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
                return;
            }
            return;
        }
        if (getParentActivity() != null) {
            boolean equals = "PASSWORD_HASH_INVALID".equals(tL_error.text);
            boolean z = this.I;
            byte b = 5;
            if (equals) {
                if (tL_inputCheckPasswordSRP == null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    ee eeVar = alertDialog$Builder.a;
                    if (z) {
                        eeVar.V = on6.M0(2131751281, null);
                    } else {
                        eeVar.V = on6.M0(2131751274, null);
                    }
                    eeVar.X = cm.V2(on6.a0(null, null, 2131751252, this.x.title, muc.k(user, true)));
                    alertDialog$Builder.j(on6.M0(2131751255, null), new rg2(this, b));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    showDialog(eeVar);
                    return;
                }
                return;
            }
            if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new lm(this, twoStepVerificationActivity, (byte) 22), 8);
                    return;
                }
                if (!tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.B0();
                        twoStepVerificationActivity.finishFragment();
                    }
                    ek.e0(tL_error, this, z, this.J, tL_channels_editCreator);
                    return;
                }
                if (getParentActivity() == null || ztc.h(k5.a(this.currentAccount).a).p()) {
                    presentFragment(new ufc(1));
                    return;
                } else {
                    showDialog(new ig6(5, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M0 = on6.M0(2131751256, null);
            ee eeVar2 = alertDialog$Builder2.a;
            eeVar2.V = M0;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setPadding(cm.M(24.0f), cm.M(2.0f), cm.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder2.n(linearLayout);
            TextView textView = new TextView(getParentActivity());
            int i2 = j6c.d5;
            m7c.X(textView, i2, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((on6.a0 ? 5 : 3) | 48);
            if (z) {
                le9.r("EditChannelAdminTransferAlertText", null, 2131751242, new Object[]{muc.k(user, true)}, textView);
            } else {
                le9.r("EditAdminTransferAlertText", null, 2131751260, new Object[]{muc.k(user, true)}, textView);
            }
            linearLayout.addView(textView, zdf.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(getParentActivity());
            imageView.setImageResource(R.drawable.list_circle);
            imageView.setPadding(on6.a0 ? cm.M(11.0f) : 0, cm.M(9.0f), on6.a0 ? 0 : cm.M(11.0f), 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            m7c.s(imageView, i2, null, mode);
            TextView textView2 = new TextView(getParentActivity());
            m7c.X(textView2, i2, null);
            textView2.setTextSize(1, 16.0f);
            textView2.setGravity((on6.a0 ? 5 : 3) | 48);
            textView2.setText(cm.V2(on6.M0(2131751259, null)));
            if (on6.a0) {
                linearLayout2.addView(textView2, zdf.o(-1, -2));
                linearLayout2.addView(imageView, zdf.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, zdf.o(-2, -2));
                linearLayout2.addView(textView2, zdf.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(getParentActivity());
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(getParentActivity());
            imageView2.setImageResource(R.drawable.list_circle);
            imageView2.setPadding(on6.a0 ? cm.M(11.0f) : 0, cm.M(9.0f), on6.a0 ? 0 : cm.M(11.0f), 0);
            m7c.s(imageView2, i2, null, mode);
            TextView textView3 = new TextView(getParentActivity());
            m7c.X(textView3, i2, null);
            textView3.setTextSize(1, 16.0f);
            textView3.setGravity((on6.a0 ? 5 : 3) | 48);
            textView3.setText(cm.V2(on6.M0(2131751258, null)));
            if (on6.a0) {
                linearLayout3.addView(textView3, zdf.o(-1, -2));
                i = 5;
                linearLayout3.addView(imageView2, zdf.r(-2, -2, 5));
            } else {
                i = 5;
                linearLayout3.addView(imageView2, zdf.o(-2, -2));
                linearLayout3.addView(textView3, zdf.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder2.j(on6.M0(2131751250, null), new rg2(this, (byte) 6));
                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
            } else {
                TextView textView4 = new TextView(getParentActivity());
                m7c.X(textView4, i2, null);
                textView4.setTextSize(1, 16.0f);
                le9.q(textView4, (on6.a0 ? i : 3) | 48, null, 2131751257);
                linearLayout.addView(textView4, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder2.g(on6.M0(2131747437, null), null);
            }
            showDialog(eeVar2);
        }
    }

    public final void t0(long j) {
        if (j != 0) {
            this.s = j;
            this.x = ep7.s1(this.currentAccount).M0(Long.valueOf(j));
            v0(true);
        }
    }

    public final /* synthetic */ boolean u0(TLRPC.TL_error tL_error) {
        x0(false);
        if (tL_error == null || !"USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return true;
        }
        if (!dg2.T(this.x)) {
            ig6 ig6Var = new ig6(11, this.currentAccount, getResourceProvider(), getParentActivity(), this);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.w);
            ig6Var.o1(this.x, arrayList, null, null, null);
            ig6Var.show();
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
        ah2 ah2Var = this;
        if (ah2Var.L) {
            return;
        }
        boolean T = dg2.T(ah2Var.x);
        int i = ah2Var.H;
        byte b = 2;
        if (!T) {
            if (i != 1) {
                if (i == 0) {
                    if (ah2Var.n0()) {
                        if (ah2Var.z0 != -1) {
                            String str2 = ah2Var.W;
                        }
                    }
                }
                if (i == 2) {
                    if (ah2Var.W == null) {
                    }
                }
            }
            ep7.s1(ah2Var.currentAccount).R(ah2Var.getParentActivity(), ah2Var.s, ah2Var, new rg2(ah2Var, (byte) 7), null);
            return;
        }
        boolean z2 = ah2Var.J;
        TLRPC.User user = ah2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = ah2Var.Q;
        if (z && z2 && !ah2Var.P && tL_chatAdminRights.manage_linked_peers && tL_chatAdminRights.change_info) {
            ek.s0(ah2Var, on6.M0(2131751878, null), cm.V2(on6.a0(null, null, 2131751880, gl3.t(user))), on6.M0(2131751879, null), false, new tg2(ah2Var, r6));
            return;
        }
        if (ah2Var.z0 != -1 && (str = ah2Var.W) != null && str.codePointCount(0, str.length()) > 16) {
            ah2Var.b.E0(ah2Var.z0);
            Vibrator vibrator = (Vibrator) ah2Var.getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            co9 N = ah2Var.b.N(ah2Var.z0);
            if (N != null) {
                cm.C3(N.a);
                return;
            }
            return;
        }
        if (i == 0 || i == 2) {
            boolean z3 = ah2Var.I;
            if (z3) {
                tL_chatAdminRights.pin_messages = false;
                tL_chatAdminRights.manage_ranks = false;
            } else {
                tL_chatAdminRights.edit_messages = false;
                tL_chatAdminRights.post_messages = false;
            }
            if (tL_chatAdminRights.change_info || tL_chatAdminRights.post_messages || tL_chatAdminRights.edit_messages || tL_chatAdminRights.manage_direct_messages || tL_chatAdminRights.manage_welcome_messages || tL_chatAdminRights.delete_messages || tL_chatAdminRights.ban_users || tL_chatAdminRights.invite_users || ((ah2Var.K && tL_chatAdminRights.manage_topics) || tL_chatAdminRights.pin_messages || tL_chatAdminRights.manage_ranks || tL_chatAdminRights.add_admins || tL_chatAdminRights.anonymous || tL_chatAdminRights.manage_call || (z3 && (tL_chatAdminRights.post_stories || tL_chatAdminRights.edit_stories || tL_chatAdminRights.delete_stories)))) {
                tL_chatAdminRights.other = false;
            } else {
                tL_chatAdminRights.other = true;
            }
        }
        if (i == 0) {
            byte b2 = ah2Var.b1 == null ? (byte) 1 : (byte) 0;
            ah2Var.x0(true);
            ep7.s1(ah2Var.currentAccount).e5(ah2Var.s, ah2Var.w, ah2Var.Q, ah2Var.W, ah2Var.I, ah2Var, (!ah2Var.d1 || z2) ? (byte) 0 : (byte) 1, false, null, new tg2(ah2Var, b), new rg2(ah2Var, (byte) 8));
            ah2Var = ah2Var;
            r6 = b2;
        } else {
            if (i == 1) {
                if (ah2Var.z0 >= 0) {
                    TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank = new TLRPC.TL_messages_editChatParticipantRank();
                    tL_messages_editChatParticipantRank.peer = ep7.l1(ah2Var.x);
                    tL_messages_editChatParticipantRank.participant = ep7.n1(user);
                    String str3 = ah2Var.W;
                    tL_messages_editChatParticipantRank.rank = str3 != null ? str3 : "";
                    ConnectionsManager.getInstance(ah2Var.currentAccount).sendRequest(tL_messages_editChatParticipantRank, null);
                }
                ep7.s1(ah2Var.currentAccount).b5(ah2Var.s, ah2Var.w, null, ah2Var.S, ah2Var.I, ah2Var.getFragmentForAlert(1), null);
                TLRPC.TL_chatBannedRights tL_chatBannedRights = ah2Var.S;
                if (tL_chatBannedRights.send_messages || tL_chatBannedRights.send_stickers || tL_chatBannedRights.embed_links || tL_chatBannedRights.send_media || tL_chatBannedRights.send_gifs || tL_chatBannedRights.send_games || tL_chatBannedRights.send_inline) {
                    b = 1;
                } else {
                    tL_chatBannedRights.until_date = 0;
                }
                xg2 xg2Var = ah2Var.b1;
                if (xg2Var != null) {
                    xg2Var.b(b, tL_chatAdminRights, tL_chatBannedRights, ah2Var.W);
                }
            } else if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ah2Var.getParentActivity());
                String M0 = ah2Var.O ? on6.M0(2131754455, null) : on6.M0(2131754456, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                boolean z4 = dg2.T(ah2Var.x) && !ah2Var.x.megagroup;
                TLRPC.Chat chat = ah2Var.x;
                String str4 = chat != null ? chat.title : "";
                eeVar.X = cm.V2(ah2Var.O ? z4 ? on6.a0(null, null, 2131754449, str4) : on6.a0(null, null, 2131754448, str4) : on6.a0(null, null, 2131754392, muc.r(user), str4));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.j(ah2Var.O ? on6.M0(2131754459, null) : on6.M0(2131754456, null), new rg2(ah2Var, r6));
                ah2Var.showDialog(eeVar);
                r6 = 0;
            }
        }
        if (r6 != 0) {
            ah2Var.finishFragment();
        }
    }

    public final void x0(boolean z) {
        this.L = z;
        this.simpleActionBar.getBackButton().setEnabled(!this.L);
        c3b c3bVar = this.h;
        if (c3bVar != null) {
            c3bVar.b(this.L);
        }
    }

    public final void y0(View view) {
        if (view instanceof qq5) {
            qq5 qq5Var = (qq5) view;
            String str = this.W;
            int codePointCount = 16 - (str != null ? str.codePointCount(0, str.length()) : 0);
            if (codePointCount > 4.8f) {
                qq5Var.setText2("");
                return;
            }
            qq5Var.setText2(String.format("%d", Integer.valueOf(codePointCount)));
            t3b textView2 = qq5Var.getTextView2();
            int i = codePointCount < 0 ? j6c.j7 : j6c.u6;
            m7c.W(textView2, i, null);
            textView2.setTag(Integer.valueOf(i));
        }
    }
}

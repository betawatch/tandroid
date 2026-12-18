// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.URLSpan;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.net.URLEncoder;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_videomessage;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ug7 {
    public static Pattern q3;
    public static Pattern r3;
    public static Pattern s3;
    public static final String[] t3 = {" vs. ", " vs ", " versus ", " ft. ", " ft ", " featuring ", " feat. ", " feat ", " presents ", " pres. ", " pres ", " and ", " & ", " . "};
    public static Pattern u3;
    public static CharSequence[] v3;
    public static SpannableStringBuilder w3;
    public static SpannableStringBuilder x3;
    public CharSequence A;
    public p07 A0;
    public boolean A1;
    public boolean A2;
    public SpannableString B;
    public boolean B0;
    public ArrayList B1;
    public ArrayList B2;
    public ug7 C;
    public boolean C0;
    public String C1;
    public boolean C2;
    public int D;
    public String D0;
    public TLRPC.MessageMedia D1;
    public boolean D2;
    public long E;
    public boolean E0;
    public TLRPC.TL_document E1;
    public boolean E2;
    public long F;
    public StringBuilder F0;
    public ArrayList F1;
    public boolean F2;
    public String G;
    public boolean G0;
    public String G1;
    public boolean G2;
    public boolean H;
    public long H0;
    public final oyb H1;
    public boolean H2;
    public boolean I;
    public boolean I0;
    public BitmapDrawable I1;
    public boolean I2;
    public boolean J;
    public long J0;
    public Bitmap J1;
    public boolean J2;
    public boolean K;
    public HashSet K0;
    public final int K1;
    public boolean K2;
    public boolean L;
    public boolean L0;
    public final TLRPC.TL_channelAdminLogEvent L1;
    public boolean L2;
    public boolean M;
    public boolean M0;
    public boolean M1;
    public boolean M2;
    public boolean N;
    public boolean N0;
    public qg7 N1;
    public boolean N2;
    public boolean O;
    public boolean O0;
    public boolean O1;
    public boolean O2;
    public boolean P;
    public boolean P0;
    public int P1;
    public boolean P2;
    public boolean Q;
    public boolean Q0;
    public int Q1;
    public boolean Q2;
    public boolean R;
    public byte[] R0;
    public int R1;
    public boolean R2;
    public byte S;
    public String S0;
    public boolean S1;
    public boolean S2;
    public long T;
    public String T0;
    public int T1;
    public boolean T2;
    public ed2 U;
    public boolean U0;
    public float U1;
    public Boolean U2;
    public final int V;
    public TLRPC.Photo V0;
    public boolean V1;
    public boolean V2;
    public final String W;
    public String W0;
    public float W1;
    public Integer W2;
    public final int X;
    public String X0;
    public boolean X1;
    public Boolean X2;
    public final String Y;
    public String Y0;
    public boolean Y1;
    public boolean Y2;
    public boolean Z;
    public TLRPC.PeerColor Z0;
    public StringBuilder Z1;
    public SpannableString Z2;
    public byte a;
    public boolean a0;
    public TLRPC.MessageMedia a1;
    public ArrayList a2;
    public SpannableString a3;
    public final String b;
    public float b0;
    public boolean b1;
    public boolean b2;
    public Integer b3;
    public String c;
    public float c0;
    public boolean c1;
    public CharSequence c2;
    public z5a c3;
    public long d;
    public int d0;
    public boolean d1;
    public int d2;
    public TL_videomessage.TL_videoMessageDisplayMetadata d3;
    public long e;
    public long e0;
    public int e1;
    public qy5 e2;
    public int e3;
    public final boolean f;
    public long f0;
    public long f1;
    public qy5 f2;
    public TLRPC.TL_webPage f3;
    public final boolean g;
    public float g0;
    public TLRPC.TL_peerColorCollectible g1;
    public boolean g2;
    public boolean g3;
    public Boolean h;
    public float h0;
    public boolean h1;
    public TLRPC.Peer h2;
    public Boolean h3;
    public final boolean i;
    public int i0;
    public boolean i1;
    public final Drawable[] i2;
    public ArrayList i3;
    public inb j;
    public int j0;
    public TLRPC.TL_forumTopic j1;
    public final boolean j2;
    public TLRPC.Document j3;
    public TLRPC.Message k;
    public double k0;
    public boolean k1;
    public final boolean k2;
    public a0d k3;
    public final TL_stories.StoryItem l;
    public boolean l0;
    public boolean l1;
    public boolean l2;
    public a0d l3;
    public unb m;
    public boolean m0;
    public int m1;
    public Drawable m2;
    public a0d m3;
    public TLRPC.Document n;
    public TLObject n0;
    public boolean n1;
    public boolean n2;
    public boolean n3;
    public Long o;
    public TLRPC.Photo o0;
    public boolean o1;
    public boolean o2;
    public Integer o3;
    public boolean p;
    public ArrayList p0;
    public boolean p1;
    public final int p2;
    public Float p3;
    public boolean q;
    public ArrayList q0;
    public boolean q1;
    public rd q2;
    public boolean r;
    public byc r0;
    public boolean r1;
    public byte[] r2;
    public TLRPC.VideoSize s;
    public ArrayList s0;
    public boolean s1;
    public boolean s2;
    public boolean t;
    public boolean t0;
    public boolean t1;
    public Boolean t2;
    public String u;
    public boolean u0;
    public boolean u1;
    public int u2;
    public CharSequence v;
    public boolean v0;
    public boolean v1;
    public int v2;
    public CharSequence w;
    public long w0;
    public boolean w1;
    public boolean w2;
    public SpannableStringBuilder x;
    public int x0;
    public ArrayList x1;
    public float x2;
    public CharSequence y;
    public boolean y0;
    public CharSequence y1;
    public d1a y2;
    public CharSequence z;
    public boolean z0;
    public ArrayList z1;
    public TL_iv.RichMessage z2;

    /* JADX WARN: Code restructure failed: missing block: B:416:0x046c, code lost:
    
        if (r10.until_date != r15.until_date) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x1cb4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x1d03  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x1d08  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x1d9d  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x04e5 A[LOOP:0: B:421:0x04a3->B:435:0x04e5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x04fe A[EDGE_INSN: B:436:0x04fe->B:437:0x04fe BREAK  A[LOOP:0: B:421:0x04a3->B:435:0x04e5], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x1d94  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x1d05  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x0cd8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ug7(int i, TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent, ArrayList arrayList, HashMap hashMap, TLRPC.Chat chat, int[] iArr, boolean z) {
        TLRPC.User user;
        String str;
        TLRPC.ChannelParticipant channelParticipant;
        TLRPC.ChannelParticipant channelParticipant2;
        TLRPC.Chat chat2;
        StringBuilder sb;
        SpannableString spannableString;
        SpannableString spannableString2;
        SpannableString spannableString3;
        boolean z2;
        SpannableString spannableString4;
        int i2;
        CharSequence K5;
        TLRPC.Message message;
        char c;
        String G;
        CharSequence K52;
        ArrayList<TLRPC.MessageEntity> arrayList2;
        TLRPC.WebPage webPage;
        TLRPC.Message message2;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        int i3;
        boolean z3;
        boolean z4;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Peer peer;
        String str2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.User user2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        StringBuilder sb2;
        boolean z5;
        char c2;
        int i4;
        String G2;
        int i5;
        boolean z6;
        char c3;
        TLRPC.Message message3;
        TLRPC.Message message4;
        String str3;
        int[] iArr2;
        int i6;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
        this.D = 1000;
        this.U = ed2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.b2 = true;
        this.i2 = new Drawable[1];
        this.K2 = false;
        this.L2 = false;
        this.M2 = false;
        this.L1 = tL_channelAdminLogEvent2;
        this.K1 = i;
        TLRPC.User X1 = tL_channelAdminLogEvent2.user_id > 0 ? ep7.s1(i).X1(Long.valueOf(tL_channelAdminLogEvent2.user_id)) : null;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(tL_channelAdminLogEvent2.date * 1000);
        int i7 = gregorianCalendar.get(6);
        int i8 = gregorianCalendar.get(1);
        int i9 = gregorianCalendar.get(2);
        this.W = String.format("%d_%02d_%02d", Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i7));
        this.X = (i7 * 100000) + (i9 * 1000) + i8;
        this.Y = String.format("%d_%02d", Integer.valueOf(i8), Integer.valueOf(i9));
        TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
        tL_peerChannel.channel_id = chat.id;
        TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
        if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeTitle) {
            String str4 = ((TLRPC.TL_channelAdminLogEventActionChangeTitle) channelAdminLogEventAction).new_value;
            if (chat.megagroup) {
                this.v = K5(on6.Y(2131750977, "EventLogEditedGroupTitle", str4), "un1", X1);
            } else {
                this.v = K5(on6.Y(2131750982, "EventLogEditedChannelTitle", str4), "un1", X1);
            }
        } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangePhoto) {
            TLRPC.TL_channelAdminLogEventActionChangePhoto tL_channelAdminLogEventActionChangePhoto = (TLRPC.TL_channelAdminLogEventActionChangePhoto) channelAdminLogEventAction;
            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
            this.k = tL_messageService;
            if (tL_channelAdminLogEventActionChangePhoto.new_photo instanceof TLRPC.TL_photoEmpty) {
                tL_messageService.action = new TLRPC.TL_messageActionChatDeletePhoto();
                if (chat.megagroup) {
                    this.v = K5(on6.L0(2131750887), "un1", X1);
                } else {
                    this.v = K5(on6.L0(2131750894), "un1", X1);
                }
            } else {
                tL_messageService.action = new TLRPC.TL_messageActionChatEditPhoto();
                this.k.action.photo = tL_channelAdminLogEventActionChangePhoto.new_photo;
                if (chat.megagroup) {
                    if (N4()) {
                        this.v = K5(on6.L0(2131750976), "un1", X1);
                    } else {
                        this.v = K5(on6.L0(2131750979), "un1", X1);
                    }
                } else if (N4()) {
                    this.v = K5(on6.L0(2131750981), "un1", X1);
                } else {
                    this.v = K5(on6.L0(2131750984), "un1", X1);
                }
            }
        } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) {
            if (chat.megagroup) {
                this.v = K5(on6.L0(2131750937), "un1", X1);
            } else {
                this.v = K5(on6.L0(2131751005), "un1", X1);
            }
        } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantLeave) {
            TLRPC.TL_messageService tL_messageService2 = new TLRPC.TL_messageService();
            this.k = tL_messageService2;
            tL_messageService2.action = new TLRPC.TL_messageActionChatDeleteUser();
            this.k.action.user_id = tL_channelAdminLogEvent2.user_id;
            if (chat.megagroup) {
                this.v = K5(on6.L0(2131750932), "un1", X1);
            } else {
                this.v = K5(on6.L0(2131750933), "un1", X1);
            }
        } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantInvite) {
            TLRPC.TL_messageService tL_messageService3 = new TLRPC.TL_messageService();
            this.k = tL_messageService3;
            tL_messageService3.action = new TLRPC.TL_messageActionChatAddUser();
            long C1 = C1(((TLRPC.TL_channelAdminLogEventActionParticipantInvite) channelAdminLogEventAction).participant.peer);
            TLObject X12 = C1 > 0 ? ep7.s1(i).X1(Long.valueOf(C1)) : ep7.s1(i).M0(Long.valueOf(-C1));
            TLRPC.Peer peer2 = this.k.from_id;
            if (!(peer2 instanceof TLRPC.TL_peerUser) || C1 != peer2.user_id) {
                CharSequence K53 = K5(on6.L0(2131751036), "un2", X12);
                this.v = K53;
                this.v = K5(K53, "un1", X1);
            } else if (chat.megagroup) {
                this.v = K5(on6.L0(2131750937), "un1", X1);
            } else {
                this.v = K5(on6.L0(2131751005), "un1", X1);
            }
        } else {
            if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                user = X1;
                str = "";
                TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                channelParticipant = tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant;
                channelParticipant2 = tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant;
            } else {
                boolean z7 = channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleBan;
                if (z7) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleBan tL_channelAdminLogEventActionParticipantToggleBan = (TLRPC.TL_channelAdminLogEventActionParticipantToggleBan) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleBan.prev_participant instanceof TLRPC.TL_channelParticipantAdmin) && (tL_channelAdminLogEventActionParticipantToggleBan.new_participant instanceof TLRPC.TL_channelParticipant)) {
                        TLRPC.TL_channelAdminLogEventActionParticipantToggleBan tL_channelAdminLogEventActionParticipantToggleBan2 = (TLRPC.TL_channelAdminLogEventActionParticipantToggleBan) channelAdminLogEventAction;
                        channelParticipant = tL_channelAdminLogEventActionParticipantToggleBan2.prev_participant;
                        channelParticipant2 = tL_channelAdminLogEventActionParticipantToggleBan2.new_participant;
                        user = X1;
                        str = "";
                    }
                }
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionDefaultBannedRights) {
                    TLRPC.TL_channelAdminLogEventActionDefaultBannedRights tL_channelAdminLogEventActionDefaultBannedRights = (TLRPC.TL_channelAdminLogEventActionDefaultBannedRights) channelAdminLogEventAction;
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    this.k = tL_message;
                    tL_message.realId = -1;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = tL_channelAdminLogEventActionDefaultBannedRights.prev_banned_rights;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = tL_channelAdminLogEventActionDefaultBannedRights.new_banned_rights;
                    StringBuilder sb3 = new StringBuilder(on6.L0(2131750999));
                    tL_chatBannedRights2 = tL_chatBannedRights2 == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights2;
                    tL_chatBannedRights3 = tL_chatBannedRights3 == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights3;
                    if (tL_chatBannedRights2.send_messages != tL_chatBannedRights3.send_messages) {
                        sb3.append("\n\n");
                        ny6.u(sb3, !tL_chatBannedRights3.send_messages ? '+' : '-', ' ', 2131750876);
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (tL_chatBannedRights2.send_stickers == tL_chatBannedRights3.send_stickers && tL_chatBannedRights2.send_inline == tL_chatBannedRights3.send_inline && tL_chatBannedRights2.send_gifs == tL_chatBannedRights3.send_gifs && tL_chatBannedRights2.send_games == tL_chatBannedRights3.send_games) {
                        c3 = '\n';
                    } else {
                        c3 = '\n';
                        if (!z6) {
                            sb3.append('\n');
                            z6 = true;
                        }
                        sb3.append('\n');
                        ny6.u(sb3, !tL_chatBannedRights3.send_stickers ? '+' : '-', ' ', 2131750873);
                    }
                    if (tL_chatBannedRights2.send_media != tL_chatBannedRights3.send_media) {
                        if (!z6) {
                            sb3.append(c3);
                            z6 = true;
                        }
                        sb3.append(c3);
                        ny6.u(sb3, !tL_chatBannedRights3.send_media ? '+' : '-', ' ', 2131750877);
                    }
                    if (tL_chatBannedRights2.send_polls != tL_chatBannedRights3.send_polls) {
                        if (!z6) {
                            sb3.append('\n');
                            z6 = true;
                        }
                        sb3.append('\n');
                        ny6.u(sb3, !tL_chatBannedRights3.send_polls ? '+' : '-', ' ', 2131750875);
                    }
                    if (tL_chatBannedRights2.embed_links != tL_chatBannedRights3.embed_links) {
                        if (!z6) {
                            sb3.append('\n');
                            z6 = true;
                        }
                        sb3.append('\n');
                        ny6.u(sb3, !tL_chatBannedRights3.embed_links ? '+' : '-', ' ', 2131750878);
                    }
                    if (tL_chatBannedRights2.change_info != tL_chatBannedRights3.change_info) {
                        if (!z6) {
                            sb3.append('\n');
                            z6 = true;
                        }
                        sb3.append('\n');
                        ny6.u(sb3, !tL_chatBannedRights3.change_info ? '+' : '-', ' ', 2131750883);
                    }
                    if (tL_chatBannedRights2.invite_users != tL_chatBannedRights3.invite_users) {
                        if (!z6) {
                            sb3.append('\n');
                            z6 = true;
                        }
                        sb3.append('\n');
                        ny6.u(sb3, !tL_chatBannedRights3.invite_users ? '+' : '-', ' ', 2131750881);
                    }
                    if (tL_chatBannedRights2.pin_messages != tL_chatBannedRights3.pin_messages) {
                        if (!z6) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        ny6.u(sb3, !tL_chatBannedRights3.pin_messages ? '+' : '-', ' ', 2131750880);
                    }
                    if (tL_chatBannedRights2.edit_rank != tL_chatBannedRights3.edit_rank) {
                        if (!z6) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        ny6.u(sb3, !tL_chatBannedRights3.edit_rank ? '+' : '-', ' ', 2131750882);
                    }
                    if (tL_chatBannedRights2.send_reactions != tL_chatBannedRights3.send_reactions) {
                        if (!z6) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        ny6.u(sb3, !tL_chatBannedRights3.send_reactions ? '+' : '-', ' ', 2131750874);
                    }
                    this.v = sb3.toString();
                } else {
                    if (z7) {
                        TLRPC.TL_channelAdminLogEventActionParticipantToggleBan tL_channelAdminLogEventActionParticipantToggleBan3 = (TLRPC.TL_channelAdminLogEventActionParticipantToggleBan) channelAdminLogEventAction;
                        TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                        this.k = tL_message2;
                        tL_message2.realId = -1;
                        long C12 = C1(tL_channelAdminLogEventActionParticipantToggleBan3.prev_participant.peer);
                        TLObject X13 = C12 > 0 ? ep7.s1(i).X1(Long.valueOf(C12)) : ep7.s1(i).M0(Long.valueOf(-C12));
                        TLRPC.TL_chatBannedRights tL_chatBannedRights4 = tL_channelAdminLogEventActionParticipantToggleBan3.prev_participant.banned_rights;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights5 = tL_channelAdminLogEventActionParticipantToggleBan3.new_participant.banned_rights;
                        if (chat.megagroup) {
                            if (tL_chatBannedRights5 != null && tL_chatBannedRights5.view_messages) {
                                if (tL_chatBannedRights4 != null) {
                                }
                            }
                            if (tL_chatBannedRights5 == null || cm.E1(tL_chatBannedRights5)) {
                                user2 = X1;
                                str = "";
                                tL_chatBannedRights = tL_chatBannedRights4;
                                sb2 = new StringBuilder(on6.L0(2131743206));
                            } else {
                                sb2 = new StringBuilder();
                                int i10 = tL_chatBannedRights5.until_date - tL_channelAdminLogEvent2.date;
                                int i11 = ((i10 / 60) / 60) / 24;
                                int i12 = i10 - (i11 * 86400);
                                tL_chatBannedRights = tL_chatBannedRights4;
                                int i13 = (i12 / 60) / 60;
                                str = "";
                                int i14 = (i12 - (i13 * 3600)) / 60;
                                int i15 = 0;
                                int i16 = 0;
                                while (true) {
                                    user2 = X1;
                                    if (i15 >= 3) {
                                        break;
                                    }
                                    if (i15 == 0) {
                                        if (i11 != 0) {
                                            G2 = on6.G(i11, "Days", new Object[0]);
                                            i4 = i16 + 1;
                                            i5 = i4;
                                            if (G2 != null) {
                                                if (sb2.length() > 0) {
                                                    sb2.append(", ");
                                                }
                                                sb2.append(G2);
                                            }
                                            if (i5 == 2) {
                                                break;
                                            }
                                            i15++;
                                            i16 = i5;
                                            X1 = user2;
                                        }
                                        i5 = i16;
                                        G2 = null;
                                        if (G2 != null) {
                                        }
                                        if (i5 == 2) {
                                        }
                                    } else {
                                        if (i15 == 1) {
                                            if (i13 != 0) {
                                                G2 = on6.G(i13, "Hours", new Object[0]);
                                                i4 = i16 + 1;
                                                i5 = i4;
                                                if (G2 != null) {
                                                }
                                                if (i5 == 2) {
                                                }
                                            }
                                        } else if (i14 != 0) {
                                            i4 = i16 + 1;
                                            G2 = on6.G(i14, "Minutes", new Object[0]);
                                            i5 = i4;
                                            if (G2 != null) {
                                            }
                                            if (i5 == 2) {
                                            }
                                        }
                                        i5 = i16;
                                        G2 = null;
                                        if (G2 != null) {
                                        }
                                        if (i5 == 2) {
                                        }
                                    }
                                }
                            }
                            String L0 = on6.L0(2131750872);
                            StringBuilder sb4 = new StringBuilder(String.format(L0, h2(X13, this.k.entities, L0.indexOf("%1$s")), sb2.toString()));
                            TLRPC.TL_chatBannedRights tL_chatBannedRights6 = tL_chatBannedRights == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights;
                            tL_chatBannedRights5 = tL_chatBannedRights5 == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights5;
                            if (tL_chatBannedRights6.view_messages != tL_chatBannedRights5.view_messages) {
                                sb4.append("\n\n");
                                ny6.u(sb4, !tL_chatBannedRights5.view_messages ? '+' : '-', ' ', 2131750879);
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (tL_chatBannedRights6.send_messages != tL_chatBannedRights5.send_messages) {
                                if (!z5) {
                                    sb4.append('\n');
                                    z5 = true;
                                }
                                sb4.append('\n');
                                ny6.u(sb4, !tL_chatBannedRights5.send_messages ? '+' : '-', ' ', 2131750876);
                            }
                            if (tL_chatBannedRights6.send_stickers == tL_chatBannedRights5.send_stickers && tL_chatBannedRights6.send_inline == tL_chatBannedRights5.send_inline && tL_chatBannedRights6.send_gifs == tL_chatBannedRights5.send_gifs && tL_chatBannedRights6.send_games == tL_chatBannedRights5.send_games) {
                                c2 = '\n';
                            } else {
                                c2 = '\n';
                                if (!z5) {
                                    sb4.append('\n');
                                    z5 = true;
                                }
                                sb4.append('\n');
                                ny6.u(sb4, !tL_chatBannedRights5.send_stickers ? '+' : '-', ' ', 2131750873);
                            }
                            if (tL_chatBannedRights6.send_media != tL_chatBannedRights5.send_media) {
                                if (!z5) {
                                    sb4.append(c2);
                                    z5 = true;
                                }
                                sb4.append(c2);
                                ny6.u(sb4, !tL_chatBannedRights5.send_media ? '+' : '-', ' ', 2131750877);
                            }
                            if (tL_chatBannedRights6.send_polls != tL_chatBannedRights5.send_polls) {
                                if (!z5) {
                                    sb4.append('\n');
                                    z5 = true;
                                }
                                sb4.append('\n');
                                ny6.u(sb4, !tL_chatBannedRights5.send_polls ? '+' : '-', ' ', 2131750875);
                            }
                            if (tL_chatBannedRights6.embed_links != tL_chatBannedRights5.embed_links) {
                                if (!z5) {
                                    sb4.append('\n');
                                    z5 = true;
                                }
                                sb4.append('\n');
                                ny6.u(sb4, !tL_chatBannedRights5.embed_links ? '+' : '-', ' ', 2131750878);
                            }
                            if (tL_chatBannedRights6.change_info != tL_chatBannedRights5.change_info) {
                                if (!z5) {
                                    sb4.append('\n');
                                    z5 = true;
                                }
                                sb4.append('\n');
                                ny6.u(sb4, !tL_chatBannedRights5.change_info ? '+' : '-', ' ', 2131750883);
                            }
                            if (tL_chatBannedRights6.invite_users != tL_chatBannedRights5.invite_users) {
                                if (!z5) {
                                    sb4.append('\n');
                                    z5 = true;
                                }
                                sb4.append('\n');
                                ny6.u(sb4, !tL_chatBannedRights5.invite_users ? '+' : '-', ' ', 2131750881);
                            }
                            if (tL_chatBannedRights6.pin_messages != tL_chatBannedRights5.pin_messages) {
                                if (!z5) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                ny6.u(sb4, !tL_chatBannedRights5.pin_messages ? '+' : '-', ' ', 2131750880);
                            }
                            if (tL_chatBannedRights6.edit_rank != tL_chatBannedRights5.edit_rank) {
                                if (!z5) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                ny6.u(sb4, !tL_chatBannedRights5.edit_rank ? '+' : '-', ' ', 2131750882);
                            }
                            if (tL_chatBannedRights6.send_reactions != tL_chatBannedRights5.send_reactions) {
                                if (!z5) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                ny6.u(sb4, !tL_chatBannedRights5.send_reactions ? '+' : '-', ' ', 2131750874);
                            }
                            this.v = sb4.toString();
                            tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                            chat2 = chat;
                            user = user2;
                        }
                        user2 = X1;
                        str = "";
                        String L02 = (tL_chatBannedRights5 == null || !(tL_chatBannedRights4 == null || tL_chatBannedRights5.view_messages)) ? on6.L0(2131751003) : on6.L0(2131751004);
                        this.v = String.format(L02, h2(X13, this.k.entities, L02.indexOf("%1$s")));
                        tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                        chat2 = chat;
                        user = user2;
                    } else {
                        TLRPC.User user3 = X1;
                        str = "";
                        if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionUpdatePinned) {
                            TLRPC.TL_channelAdminLogEventActionUpdatePinned tL_channelAdminLogEventActionUpdatePinned = (TLRPC.TL_channelAdminLogEventActionUpdatePinned) channelAdminLogEventAction;
                            message2 = tL_channelAdminLogEventActionUpdatePinned.message;
                            user = user3;
                            if (user3 != null && user.id == 136817688 && (messageFwdHeader = message2.fwd_from) != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel)) {
                                TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(tL_channelAdminLogEventActionUpdatePinned.message.fwd_from.from_id.channel_id));
                                TLRPC.Message message5 = tL_channelAdminLogEventActionUpdatePinned.message;
                                if ((message5 instanceof TLRPC.TL_messageEmpty) || !message5.pinned) {
                                    this.v = K5(on6.L0(2131750849), "un1", M0);
                                } else {
                                    this.v = K5(on6.L0(2131750927), "un1", M0);
                                }
                            } else if ((message2 instanceof TLRPC.TL_messageEmpty) || !message2.pinned) {
                                this.v = K5(on6.L0(2131750849), "un1", user);
                            } else {
                                this.v = K5(on6.L0(2131750927), "un1", user);
                            }
                        } else {
                            user = user3;
                            if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionStopPoll) {
                                message2 = ((TLRPC.TL_channelAdminLogEventActionStopPoll) channelAdminLogEventAction).message;
                                if ((o1(message2) instanceof TLRPC.TL_messageMediaPoll) && ((TLRPC.TL_messageMediaPoll) o1(message2)).poll.quiz) {
                                    this.v = K5(on6.L0(2131750866), "un1", user);
                                } else {
                                    this.v = K5(on6.L0(2131750867), "un1", user);
                                }
                            } else {
                                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionToggleSignatures) {
                                    if (((TLRPC.TL_channelAdminLogEventActionToggleSignatures) channelAdminLogEventAction).new_value) {
                                        this.v = K5(on6.L0(2131750855), "un1", user);
                                    } else {
                                        this.v = K5(on6.L0(2131750856), "un1", user);
                                    }
                                } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantSubExtend) {
                                    this.v = K5(on6.L0(2131750865), "un1", user);
                                } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionToggleSignatureProfiles) {
                                    if (((TLRPC.TL_channelAdminLogEventActionToggleSignatureProfiles) channelAdminLogEventAction).value) {
                                        this.v = K5(on6.L0(2131750853), "un1", user);
                                    } else {
                                        this.v = K5(on6.L0(2131750854), "un1", user);
                                    }
                                } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionToggleInvites) {
                                    if (((TLRPC.TL_channelAdminLogEventActionToggleInvites) channelAdminLogEventAction).new_value) {
                                        this.v = K5(on6.L0(2131750857), "un1", user);
                                    } else {
                                        this.v = K5(on6.L0(2131750858), "un1", user);
                                    }
                                } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) {
                                    message2 = ((TLRPC.TL_channelAdminLogEventActionDeleteMessage) channelAdminLogEventAction).message;
                                    if (user == null || user.id != ep7.s1(i).R3) {
                                        this.v = K5(on6.L0(2131750997), "un1", user);
                                    } else {
                                        this.v = on6.L0(2131750997).replace("un1", muc.r(user));
                                    }
                                } else {
                                    if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeLinkedChat) {
                                        TLRPC.TL_channelAdminLogEventActionChangeLinkedChat tL_channelAdminLogEventActionChangeLinkedChat = (TLRPC.TL_channelAdminLogEventActionChangeLinkedChat) channelAdminLogEventAction;
                                        long j = tL_channelAdminLogEventActionChangeLinkedChat.new_value;
                                        long j2 = tL_channelAdminLogEventActionChangeLinkedChat.prev_value;
                                        chat2 = chat;
                                        if (chat2.megagroup) {
                                            if (j == 0) {
                                                TLRPC.Chat M02 = ep7.s1(i).M0(Long.valueOf(j2));
                                                CharSequence K54 = K5(on6.L0(2131750891), "un1", user);
                                                this.v = K54;
                                                this.v = K5(K54, "un2", M02);
                                            } else {
                                                TLRPC.Chat M03 = ep7.s1(i).M0(Long.valueOf(j));
                                                CharSequence K55 = K5(on6.L0(2131751016), "un1", user);
                                                this.v = K55;
                                                this.v = K5(K55, "un2", M03);
                                            }
                                        } else if (j == 0) {
                                            TLRPC.Chat M04 = ep7.s1(i).M0(Long.valueOf(j2));
                                            CharSequence K56 = K5(on6.L0(2131750890), "un1", user);
                                            this.v = K56;
                                            this.v = K5(K56, "un2", M04);
                                        } else {
                                            TLRPC.Chat M05 = ep7.s1(i).M0(Long.valueOf(j));
                                            CharSequence K57 = K5(on6.L0(2131751015), "un1", user);
                                            this.v = K57;
                                            this.v = K5(K57, "un2", M05);
                                        }
                                    } else {
                                        chat2 = chat;
                                        if (!(channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionTogglePreHistoryHidden)) {
                                            if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeAbout) {
                                                this.v = K5(on6.L0(chat2.megagroup ? 2131750980 : 2131750985), "un1", user);
                                                message2 = new TLRPC.TL_message();
                                                message2.out = false;
                                                message2.unread = false;
                                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                                message2.from_id = tL_peerUser;
                                                tL_peerUser.user_id = tL_channelAdminLogEvent.user_id;
                                                message2.peer_id = tL_peerChannel;
                                                message2.date = tL_channelAdminLogEvent.date;
                                                TLRPC.TL_channelAdminLogEventActionChangeAbout tL_channelAdminLogEventActionChangeAbout = (TLRPC.TL_channelAdminLogEventActionChangeAbout) tL_channelAdminLogEvent.action;
                                                message2.message = tL_channelAdminLogEventActionChangeAbout.new_value;
                                                if (TextUtils.isEmpty(tL_channelAdminLogEventActionChangeAbout.prev_value)) {
                                                    str2 = str;
                                                    message2.media = new TLRPC.TL_messageMediaEmpty();
                                                } else {
                                                    TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                                                    message2.media = tL_messageMediaWebPage;
                                                    tL_messageMediaWebPage.webpage = new TLRPC.TL_webPage();
                                                    TLRPC.WebPage webPage2 = message2.media.webpage;
                                                    webPage2.flags = 10;
                                                    str2 = str;
                                                    webPage2.display_url = str2;
                                                    webPage2.url = str2;
                                                    webPage2.site_name = on6.L0(2131750926);
                                                    message2.media.webpage.description = ((TLRPC.TL_channelAdminLogEventActionChangeAbout) tL_channelAdminLogEvent.action).prev_value;
                                                }
                                                tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                                                str = str2;
                                            } else {
                                                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeTheme) {
                                                    this.v = K5(on6.L0(chat2.megagroup ? 2131750978 : 2131750983), "un1", user);
                                                    message = new TLRPC.TL_message();
                                                    message.out = false;
                                                    message.unread = false;
                                                    TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                                                    message.from_id = tL_peerUser2;
                                                    tL_peerUser2.user_id = tL_channelAdminLogEvent.user_id;
                                                    message.peer_id = tL_peerChannel;
                                                    message.date = tL_channelAdminLogEvent.date;
                                                    TLRPC.TL_channelAdminLogEventActionChangeTheme tL_channelAdminLogEventActionChangeTheme = (TLRPC.TL_channelAdminLogEventActionChangeTheme) tL_channelAdminLogEvent.action;
                                                    message.message = tL_channelAdminLogEventActionChangeTheme.new_value;
                                                    if (TextUtils.isEmpty(tL_channelAdminLogEventActionChangeTheme.prev_value)) {
                                                        message.media = new TLRPC.TL_messageMediaEmpty();
                                                    } else {
                                                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage2 = new TLRPC.TL_messageMediaWebPage();
                                                        message.media = tL_messageMediaWebPage2;
                                                        tL_messageMediaWebPage2.webpage = new TLRPC.TL_webPage();
                                                        TLRPC.WebPage webPage3 = message.media.webpage;
                                                        webPage3.flags = 10;
                                                        webPage3.display_url = str;
                                                        webPage3.url = str;
                                                        webPage3.site_name = on6.L0(2131750925);
                                                        message.media.webpage.description = ((TLRPC.TL_channelAdminLogEventActionChangeTheme) tL_channelAdminLogEvent.action).prev_value;
                                                    }
                                                } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeUsername) {
                                                    String str5 = ((TLRPC.TL_channelAdminLogEventActionChangeUsername) channelAdminLogEventAction).new_value;
                                                    boolean isEmpty = TextUtils.isEmpty(str5);
                                                    boolean z8 = chat2.megagroup;
                                                    if (isEmpty) {
                                                        this.v = K5(on6.L0(z8 ? 2131750892 : 2131750895), "un1", user);
                                                    } else {
                                                        this.v = K5(on6.L0(z8 ? 2131751017 : 2131751031), "un1", user);
                                                    }
                                                    TLRPC.Message tL_message3 = new TLRPC.TL_message();
                                                    tL_message3.out = false;
                                                    tL_message3.unread = false;
                                                    TLRPC.TL_peerUser tL_peerUser3 = new TLRPC.TL_peerUser();
                                                    tL_message3.from_id = tL_peerUser3;
                                                    tL_peerUser3.user_id = tL_channelAdminLogEvent.user_id;
                                                    tL_message3.peer_id = tL_peerChannel;
                                                    tL_message3.date = tL_channelAdminLogEvent.date;
                                                    if (TextUtils.isEmpty(str5)) {
                                                        tL_message3.message = str;
                                                    } else {
                                                        tL_message3.message = ny6.o(ep7.s1(i).S2, "/", str5, new StringBuilder("https://"));
                                                    }
                                                    TLRPC.TL_messageEntityUrl tL_messageEntityUrl = new TLRPC.TL_messageEntityUrl();
                                                    tL_messageEntityUrl.offset = 0;
                                                    tL_messageEntityUrl.length = tL_message3.message.length();
                                                    tL_message3.entities.add(tL_messageEntityUrl);
                                                    if (TextUtils.isEmpty(((TLRPC.TL_channelAdminLogEventActionChangeUsername) tL_channelAdminLogEvent.action).prev_value)) {
                                                        tL_message3.media = new TLRPC.TL_messageMediaEmpty();
                                                    } else {
                                                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage3 = new TLRPC.TL_messageMediaWebPage();
                                                        tL_message3.media = tL_messageMediaWebPage3;
                                                        tL_messageMediaWebPage3.webpage = new TLRPC.TL_webPage();
                                                        TLRPC.WebPage webPage4 = tL_message3.media.webpage;
                                                        webPage4.flags = 10;
                                                        webPage4.display_url = str;
                                                        webPage4.url = str;
                                                        webPage4.site_name = on6.L0(2131750924);
                                                        tL_message3.media.webpage.description = "https://" + ep7.s1(i).S2 + "/" + ((TLRPC.TL_channelAdminLogEventActionChangeUsername) tL_channelAdminLogEvent.action).prev_value;
                                                    }
                                                    str = str;
                                                    tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                                                    message2 = tL_message3;
                                                } else {
                                                    if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) {
                                                        TLRPC.Message tL_message4 = new TLRPC.TL_message();
                                                        tL_message4.out = false;
                                                        tL_message4.unread = false;
                                                        tL_message4.peer_id = tL_peerChannel;
                                                        tL_message4.date = tL_channelAdminLogEvent.date;
                                                        TLRPC.TL_channelAdminLogEventActionEditMessage tL_channelAdminLogEventActionEditMessage = (TLRPC.TL_channelAdminLogEventActionEditMessage) tL_channelAdminLogEvent.action;
                                                        TLRPC.Message message6 = tL_channelAdminLogEventActionEditMessage.new_message;
                                                        TLRPC.Message message7 = tL_channelAdminLogEventActionEditMessage.prev_message;
                                                        if (message7 != null) {
                                                            tL_message4.reply_to = message7.reply_to;
                                                            tL_message4.id = message7.id;
                                                        } else if (message6 != null) {
                                                            tL_message4.reply_to = message6.reply_to;
                                                            tL_message4.id = message6.id;
                                                        }
                                                        if (message6 == null || (peer = message6.from_id) == null) {
                                                            TLRPC.TL_peerUser tL_peerUser4 = new TLRPC.TL_peerUser();
                                                            tL_message4.from_id = tL_peerUser4;
                                                            tL_peerUser4.user_id = tL_channelAdminLogEvent.user_id;
                                                        } else {
                                                            tL_message4.from_id = peer;
                                                        }
                                                        if (o1(message6) == null || (o1(message6) instanceof TLRPC.TL_messageMediaEmpty) || (o1(message6) instanceof TLRPC.TL_messageMediaWebPage)) {
                                                            this.v = K5(on6.L0(2131750973), "un1", user);
                                                            if (message6.action instanceof TLRPC.TL_messageActionGroupCall) {
                                                                message6.media = new TLRPC.TL_messageMediaEmpty();
                                                                tL_message4 = message6;
                                                            } else {
                                                                tL_message4.message = message6.message;
                                                                tL_message4.entities = message6.entities;
                                                                TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage4 = new TLRPC.TL_messageMediaWebPage();
                                                                tL_message4.media = tL_messageMediaWebPage4;
                                                                tL_messageMediaWebPage4.webpage = new TLRPC.TL_webPage();
                                                                tL_message4.media.webpage.site_name = on6.L0(2131750929);
                                                                boolean isEmpty2 = TextUtils.isEmpty(message7.message);
                                                                TLRPC.MessageMedia messageMedia2 = tL_message4.media;
                                                                if (isEmpty2) {
                                                                    messageMedia2.webpage.description = on6.L0(2131750930);
                                                                } else {
                                                                    messageMedia2.webpage.description = message7.message;
                                                                    arrayList2 = message7.entities;
                                                                    tL_message4.reply_markup = message6.reply_markup;
                                                                    webPage = tL_message4.media.webpage;
                                                                    if (webPage != null) {
                                                                        webPage.flags = 10;
                                                                        webPage.display_url = str;
                                                                        webPage.url = str;
                                                                    }
                                                                    str = str;
                                                                    message2 = tL_message4;
                                                                    tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                                                                    arrayList3 = arrayList2;
                                                                }
                                                            }
                                                            arrayList2 = null;
                                                            tL_message4.reply_markup = message6.reply_markup;
                                                            webPage = tL_message4.media.webpage;
                                                            if (webPage != null) {
                                                            }
                                                            str = str;
                                                            message2 = tL_message4;
                                                            tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                                                            arrayList3 = arrayList2;
                                                        } else {
                                                            boolean equals = TextUtils.equals(message6.message, message7.message);
                                                            TLRPC.MessageMedia o1 = o1(message6);
                                                            TLRPC.MessageMedia o12 = o1(message7);
                                                            if (o12 == null) {
                                                                i3 = 2131750930;
                                                                z3 = false;
                                                                z4 = true;
                                                            } else {
                                                                if (o1.getClass() == o12.getClass()) {
                                                                    TLRPC.Photo photo2 = o1.photo;
                                                                    if (photo2 == null || (photo = o12.photo) == null) {
                                                                        i3 = 2131750930;
                                                                        messageMedia = o1;
                                                                    } else {
                                                                        i3 = 2131750930;
                                                                        messageMedia = photo2.id == photo.id ? o1 : messageMedia;
                                                                    }
                                                                    if (messageMedia.document == null || o12.document == null || o1(message6).document.id == o12.document.id) {
                                                                        z3 = false;
                                                                        z4 = false;
                                                                    }
                                                                } else {
                                                                    i3 = 2131750930;
                                                                }
                                                                z3 = true;
                                                                z4 = false;
                                                            }
                                                            if (z4) {
                                                                this.v = K5(on6.L0(2131751035), "un1", user);
                                                            } else if (z3 && !equals) {
                                                                this.v = K5(on6.L0(2131750974), "un1", user);
                                                            } else if (equals) {
                                                                this.v = K5(on6.L0(2131750975), "un1", user);
                                                            } else {
                                                                this.v = K5(on6.L0(2131750986), "un1", user);
                                                            }
                                                            TLRPC.MessageMedia o13 = o1(message6);
                                                            tL_message4.media = o13;
                                                            if (!equals) {
                                                                o13.webpage = new TLRPC.TL_webPage();
                                                                tL_message4.media.webpage.site_name = on6.L0(2131750931);
                                                                boolean isEmpty3 = TextUtils.isEmpty(message7.message);
                                                                TLRPC.MessageMedia messageMedia3 = tL_message4.media;
                                                                if (isEmpty3) {
                                                                    messageMedia3.webpage.description = on6.L0(i3);
                                                                } else {
                                                                    messageMedia3.webpage.description = message7.message;
                                                                    arrayList2 = message7.entities;
                                                                    tL_message4.reply_markup = message6.reply_markup;
                                                                    webPage = tL_message4.media.webpage;
                                                                    if (webPage != null) {
                                                                    }
                                                                    str = str;
                                                                    message2 = tL_message4;
                                                                    tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                                                                    arrayList3 = arrayList2;
                                                                }
                                                            }
                                                            arrayList2 = null;
                                                            tL_message4.reply_markup = message6.reply_markup;
                                                            webPage = tL_message4.media.webpage;
                                                            if (webPage != null) {
                                                            }
                                                            str = str;
                                                            message2 = tL_message4;
                                                            tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                                                            arrayList3 = arrayList2;
                                                        }
                                                        message3 = this.k;
                                                        if (message3 == null) {
                                                            message3 = new TLRPC.TL_messageService();
                                                            this.k = message3;
                                                        }
                                                        message3.message = this.v.toString();
                                                        this.k.from_id = new TLRPC.TL_peerUser();
                                                        TLRPC.Message message8 = this.k;
                                                        message8.from_id.user_id = tL_channelAdminLogEvent2.user_id;
                                                        message8.date = tL_channelAdminLogEvent2.date;
                                                        int i17 = iArr[0];
                                                        iArr[0] = i17 + 1;
                                                        message8.id = i17;
                                                        this.T = tL_channelAdminLogEvent2.id;
                                                        message8.out = false;
                                                        message8.peer_id = new TLRPC.TL_peerChannel();
                                                        TLRPC.Message message9 = this.k;
                                                        message9.peer_id.channel_id = chat2.id;
                                                        message9.unread = false;
                                                        MediaController x = MediaController.x();
                                                        this.X2 = null;
                                                        message4 = !(message2 instanceof TLRPC.TL_messageEmpty) ? null : message2;
                                                        if (message4 == null) {
                                                            message4.out = false;
                                                            message4.realId = message4.id;
                                                            int i18 = iArr[0];
                                                            iArr[0] = i18 + 1;
                                                            message4.id = i18;
                                                            message4.flags &= -32769;
                                                            message4.dialog_id = -chat2.id;
                                                            if (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) {
                                                                i6 = message4.date;
                                                                message4.date = tL_channelAdminLogEvent2.date;
                                                            } else {
                                                                i6 = 0;
                                                            }
                                                            ug7 ug7Var = new ug7(this.K1, message4, (AbstractMap) null, (AbstractMap) null, true, true, this.T);
                                                            ug7Var.V = i6;
                                                            ug7Var.L1 = tL_channelAdminLogEvent2;
                                                            ed2 ed2Var = ug7Var.U;
                                                            ed2 ed2Var2 = ed2.y;
                                                            if (ed2Var != ed2Var2) {
                                                                if (x.H(ug7Var)) {
                                                                    ug7 ug7Var2 = x.y0;
                                                                    ug7Var.b0 = ug7Var2.b0;
                                                                    ug7Var.i0 = ug7Var2.i0;
                                                                }
                                                                str3 = str;
                                                                O(this.K1, tL_channelAdminLogEvent2, arrayList, hashMap, z);
                                                                if (z) {
                                                                    arrayList.add(0, ug7Var);
                                                                } else {
                                                                    arrayList.add(arrayList.size() - 1, ug7Var);
                                                                }
                                                            } else {
                                                                str3 = str;
                                                                this.U = ed2Var2;
                                                            }
                                                            if (arrayList3 != null) {
                                                                ug7Var.B1 = arrayList3;
                                                                iArr2 = null;
                                                                ug7Var.y = null;
                                                                ug7Var.o0();
                                                                if ((tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || this.U == ed2.y) {
                                                                    return;
                                                                }
                                                                O(this.K1, tL_channelAdminLogEvent2, arrayList, hashMap, z);
                                                                if (z) {
                                                                    arrayList.add(0, this);
                                                                } else {
                                                                    arrayList.add(arrayList.size() - 1, this);
                                                                }
                                                                if (this.v == null) {
                                                                    this.v = str3;
                                                                }
                                                                TextPaint textPaint = o1(this.k) instanceof TLRPC.TL_messageMediaGame ? j6c.r2 : j6c.i2;
                                                                int[] iArr3 = i() ? new int[1] : iArr2;
                                                                CharSequence o = m14.o(this.v, textPaint.getFontMetricsInt(), iArr3);
                                                                this.v = o;
                                                                Spannable G5 = G5(o, textPaint.getFontMetricsInt());
                                                                this.v = G5;
                                                                if (iArr3 != null && iArr3[0] > 1) {
                                                                    J5(G5, iArr3);
                                                                }
                                                                H(iArr3);
                                                                S5();
                                                                p5();
                                                                k0();
                                                                if (x.H(this)) {
                                                                    ug7 ug7Var3 = x.y0;
                                                                    this.b0 = ug7Var3.b0;
                                                                    this.i0 = ug7Var3.i0;
                                                                }
                                                                n0(user);
                                                                this.S1 = true;
                                                                r0(false);
                                                                J();
                                                                return;
                                                            }
                                                        } else {
                                                            str3 = str;
                                                        }
                                                        iArr2 = null;
                                                        if (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                                                        TLRPC.InputStickerSet inputStickerSet = ((TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) channelAdminLogEventAction).new_stickerset;
                                                        if (inputStickerSet == null || (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty)) {
                                                            this.v = K5(on6.L0(2131750893), "un1", user);
                                                        } else {
                                                            this.v = K5(on6.L0(2131751026), "un1", user);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeStickerSet) {
                                                        TLRPC.InputStickerSet inputStickerSet2 = ((TLRPC.TL_channelAdminLogEventActionChangeStickerSet) channelAdminLogEventAction).new_stickerset;
                                                        if (inputStickerSet2 == null || (inputStickerSet2 instanceof TLRPC.TL_inputStickerSetEmpty)) {
                                                            this.v = K5(on6.L0(2131750888), "un1", user);
                                                        } else {
                                                            this.v = K5(on6.L0(2131751008), "un1", user);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeLocation) {
                                                        TLRPC.ChannelLocation channelLocation = ((TLRPC.TL_channelAdminLogEventActionChangeLocation) channelAdminLogEventAction).new_value;
                                                        if (channelLocation instanceof TLRPC.TL_channelLocationEmpty) {
                                                            this.v = K5(on6.L0(2131750889), "un1", user);
                                                        } else {
                                                            this.v = K5(on6.Y(2131751014, "EventLogChangedLocation", ((TLRPC.TL_channelLocation) channelLocation).address), "un1", user);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionToggleSlowMode) {
                                                        int i19 = ((TLRPC.TL_channelAdminLogEventActionToggleSlowMode) channelAdminLogEventAction).new_value;
                                                        if (i19 == 0) {
                                                            this.v = K5(on6.L0(2131750852), "un1", user);
                                                        } else {
                                                            this.v = K5(on6.Z(2131750851, i19 < 60 ? on6.G(i19, "Seconds", new Object[0]) : i19 < 3600 ? on6.G(i19 / 60, "Minutes", new Object[0]) : on6.G((i19 / 60) / 60, "Hours", new Object[0])), "un1", user);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionToggleAutotranslation) {
                                                        this.v = K5(on6.L0(((TLRPC.TL_channelAdminLogEventActionToggleAutotranslation) channelAdminLogEventAction).new_value ? 2131750861 : 2131750862), "un1", user);
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionStartGroupCall) {
                                                        if (!dg2.T(chat2) || (chat2.megagroup && !chat2.gigagroup)) {
                                                            this.v = K5(on6.L0(2131750868), "un1", user);
                                                        } else {
                                                            this.v = K5(on6.L0(2131750869), "un1", user);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionDiscardGroupCall) {
                                                        if (!dg2.T(chat2) || (chat2.megagroup && !chat2.gigagroup)) {
                                                            this.v = K5(on6.L0(2131750967), "un1", user);
                                                        } else {
                                                            this.v = K5(on6.L0(2131750968), "un1", user);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantMute) {
                                                        long C13 = C1(((TLRPC.TL_channelAdminLogEventActionParticipantMute) channelAdminLogEventAction).participant.peer);
                                                        TLObject X14 = C13 > 0 ? ep7.s1(i).X1(Long.valueOf(C13)) : ep7.s1(i).M0(Long.valueOf(-C13));
                                                        CharSequence K58 = K5(on6.L0(2131750847), "un1", user);
                                                        this.v = K58;
                                                        this.v = K5(K58, "un2", X14);
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantUnmute) {
                                                        long C14 = C1(((TLRPC.TL_channelAdminLogEventActionParticipantUnmute) channelAdminLogEventAction).participant.peer);
                                                        TLObject X15 = C14 > 0 ? ep7.s1(i).X1(Long.valueOf(C14)) : ep7.s1(i).M0(Long.valueOf(-C14));
                                                        CharSequence K59 = K5(on6.L0(2131750845), "un1", user);
                                                        this.v = K59;
                                                        this.v = K5(K59, "un2", X15);
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionToggleGroupCallSetting) {
                                                        if (((TLRPC.TL_channelAdminLogEventActionToggleGroupCallSetting) channelAdminLogEventAction).join_muted) {
                                                            this.v = K5(on6.L0(2131750846), "un1", user);
                                                        } else {
                                                            this.v = K5(on6.L0(2131750848), "un1", user);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                                                        TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                                                        if (tL_channelAdminLogEventActionParticipantJoinByInvite.via_chatlist) {
                                                            this.v = K5(on6.L0(dg2.V(chat2) ? 2131754607 : 2131754605), "un1", user);
                                                        } else {
                                                            this.v = K5(on6.L0(dg2.V(chat2) ? 2131754608 : 2131754606), "un1", user);
                                                        }
                                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = tL_channelAdminLogEventActionParticipantJoinByInvite.invite;
                                                        if (tL_chatInviteExported != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                                                            this.v = TextUtils.concat(this.v, " ", tL_channelAdminLogEventActionParticipantJoinByInvite.invite.link);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionToggleNoForwards) {
                                                        TLRPC.TL_channelAdminLogEventActionToggleNoForwards tL_channelAdminLogEventActionToggleNoForwards = (TLRPC.TL_channelAdminLogEventActionToggleNoForwards) channelAdminLogEventAction;
                                                        boolean z9 = dg2.T(chat2) && !chat2.megagroup;
                                                        if (tL_channelAdminLogEventActionToggleNoForwards.new_value) {
                                                            if (z9) {
                                                                this.v = K5(on6.L0(2131754642), "un1", user);
                                                            } else {
                                                                this.v = K5(on6.L0(2131754641), "un1", user);
                                                            }
                                                        } else if (z9) {
                                                            this.v = K5(on6.L0(2131754644), "un1", user);
                                                        } else {
                                                            this.v = K5(on6.L0(2131754643), "un1", user);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionExportedInviteDelete) {
                                                        CharSequence K510 = K5(on6.Z(2131754647, new Object[0]), "un1", user);
                                                        this.v = K510;
                                                        this.v = K5(K510, "un2", ((TLRPC.TL_channelAdminLogEventActionExportedInviteDelete) channelAdminLogEventAction).invite);
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke) {
                                                        TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = (TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke) channelAdminLogEventAction;
                                                        CharSequence K511 = K5(on6.Z(2131754561, tL_channelAdminLogEventActionExportedInviteRevoke.invite.link), "un1", user);
                                                        this.v = K511;
                                                        this.v = K5(K511, "un2", tL_channelAdminLogEventActionExportedInviteRevoke.invite);
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionExportedInviteEdit) {
                                                        TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = (TLRPC.TL_channelAdminLogEventActionExportedInviteEdit) channelAdminLogEventAction;
                                                        String str6 = tL_channelAdminLogEventActionExportedInviteEdit.prev_invite.link;
                                                        if (str6 == null || !str6.equals(tL_channelAdminLogEventActionExportedInviteEdit.new_invite.link)) {
                                                            K52 = K5(on6.Z(2131754646, new Object[0]), "un1", user);
                                                            this.v = K52;
                                                        } else {
                                                            K52 = K5(on6.Z(2131754645, new Object[0]), "un1", user);
                                                            this.v = K52;
                                                        }
                                                        CharSequence K512 = K5(K52, "un2", tL_channelAdminLogEventActionExportedInviteEdit.prev_invite);
                                                        this.v = K512;
                                                        this.v = K5(K512, "un3", tL_channelAdminLogEventActionExportedInviteEdit.new_invite);
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantVolume) {
                                                        long C15 = C1(((TLRPC.TL_channelAdminLogEventActionParticipantVolume) channelAdminLogEventAction).participant.peer);
                                                        TLObject X16 = C15 > 0 ? ep7.s1(i).X1(Long.valueOf(C15)) : ep7.s1(i).M0(Long.valueOf(-C15));
                                                        double H = dg2.H(r10.participant) / 100.0d;
                                                        CharSequence K513 = K5(on6.Y(2131754494, "ActionVolumeChanged", Integer.valueOf((int) (H > 0.0d ? Math.max(H, 1.0d) : 0.0d))), "un1", user);
                                                        this.v = K513;
                                                        this.v = K5(K513, "un2", X16);
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) {
                                                        boolean z10 = chat2.megagroup;
                                                        int i20 = ((TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) channelAdminLogEventAction).new_value;
                                                        if (z10) {
                                                            if (i20 == 0) {
                                                                this.v = K5(on6.L0(2131754531), "un1", user);
                                                            } else {
                                                                if (i20 > 86400) {
                                                                    c = 0;
                                                                    G = on6.G(i20 / 86400, "Days", new Object[0]);
                                                                } else {
                                                                    c = 0;
                                                                    G = i20 >= 3600 ? on6.G(i20 / 3600, "Hours", new Object[0]) : i20 >= 60 ? on6.G(i20 / 60, "Minutes", new Object[0]) : on6.G(i20, "Seconds", new Object[0]);
                                                                }
                                                                Object[] objArr = new Object[1];
                                                                objArr[c] = G;
                                                                this.v = K5(on6.Z(2131754534, objArr), "un1", user);
                                                            }
                                                        } else if (i20 != 0) {
                                                            this.v = on6.Y(2131754533, "ActionTTLChannelChanged", on6.c0(i20));
                                                        } else {
                                                            this.v = on6.L0(2131754532);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest) {
                                                        TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest tL_channelAdminLogEventActionParticipantJoinByRequest = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest) channelAdminLogEventAction;
                                                        TLRPC.ExportedChatInvite exportedChatInvite = tL_channelAdminLogEventActionParticipantJoinByRequest.invite;
                                                        if (((exportedChatInvite instanceof TLRPC.TL_chatInviteExported) && "https://t.me/+PublicChat".equals(((TLRPC.TL_chatInviteExported) exportedChatInvite).link)) || (tL_channelAdminLogEventActionParticipantJoinByRequest.invite instanceof TLRPC.TL_chatInvitePublicJoinRequests)) {
                                                            CharSequence K514 = K5(on6.L0(2131748752), "un1", user);
                                                            this.v = K514;
                                                            this.v = K5(K514, "un2", ep7.s1(i).X1(Long.valueOf(tL_channelAdminLogEventActionParticipantJoinByRequest.approved_by)));
                                                        } else {
                                                            CharSequence K515 = K5(on6.L0(2131748753), "un1", user);
                                                            this.v = K515;
                                                            CharSequence K516 = K5(K515, "un2", tL_channelAdminLogEventActionParticipantJoinByRequest.invite);
                                                            this.v = K516;
                                                            this.v = K5(K516, "un3", ep7.s1(i).X1(Long.valueOf(tL_channelAdminLogEventActionParticipantJoinByRequest.approved_by)));
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionSendMessage) {
                                                        message = ((TLRPC.TL_channelAdminLogEventActionSendMessage) channelAdminLogEventAction).message;
                                                        this.v = K5(on6.L0(2131750870), "un1", user);
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantEditRank) {
                                                        TLRPC.TL_channelAdminLogEventActionParticipantEditRank tL_channelAdminLogEventActionParticipantEditRank = (TLRPC.TL_channelAdminLogEventActionParticipantEditRank) channelAdminLogEventAction;
                                                        if (tL_channelAdminLogEventActionParticipantEditRank.user_id != tL_channelAdminLogEvent.user_id) {
                                                            TLRPC.User X17 = ep7.s1(i).X1(Long.valueOf(tL_channelAdminLogEventActionParticipantEditRank.user_id));
                                                            if (!TextUtils.isEmpty(tL_channelAdminLogEventActionParticipantEditRank.prev_rank) && !TextUtils.isEmpty(tL_channelAdminLogEventActionParticipantEditRank.new_rank)) {
                                                                String Z = on6.Z(2131750900, tL_channelAdminLogEventActionParticipantEditRank.prev_rank, tL_channelAdminLogEventActionParticipantEditRank.new_rank);
                                                                this.v = Z;
                                                                CharSequence K517 = K5(Z, "un1", user);
                                                                this.v = K517;
                                                                this.v = K5(K517, "un2", X17);
                                                            } else if (!TextUtils.isEmpty(tL_channelAdminLogEventActionParticipantEditRank.prev_rank) || TextUtils.isEmpty(tL_channelAdminLogEventActionParticipantEditRank.new_rank)) {
                                                                String Z2 = on6.Z(2131750899, tL_channelAdminLogEventActionParticipantEditRank.prev_rank);
                                                                this.v = Z2;
                                                                CharSequence K518 = K5(Z2, "un1", user);
                                                                this.v = K518;
                                                                this.v = K5(K518, "un2", X17);
                                                            } else {
                                                                String Z3 = on6.Z(2131750901, tL_channelAdminLogEventActionParticipantEditRank.new_rank);
                                                                this.v = Z3;
                                                                CharSequence K519 = K5(Z3, "un1", user);
                                                                this.v = K519;
                                                                this.v = K5(K519, "un2", X17);
                                                            }
                                                        } else if (!TextUtils.isEmpty(tL_channelAdminLogEventActionParticipantEditRank.prev_rank) && !TextUtils.isEmpty(tL_channelAdminLogEventActionParticipantEditRank.new_rank)) {
                                                            String Z4 = on6.Z(2131750897, tL_channelAdminLogEventActionParticipantEditRank.prev_rank, tL_channelAdminLogEventActionParticipantEditRank.new_rank);
                                                            this.v = Z4;
                                                            this.v = K5(Z4, "un1", user);
                                                        } else if (!TextUtils.isEmpty(tL_channelAdminLogEventActionParticipantEditRank.prev_rank) || TextUtils.isEmpty(tL_channelAdminLogEventActionParticipantEditRank.new_rank)) {
                                                            String Z5 = on6.Z(2131750896, tL_channelAdminLogEventActionParticipantEditRank.prev_rank);
                                                            this.v = Z5;
                                                            this.v = K5(Z5, "un1", user);
                                                        } else {
                                                            String Z6 = on6.Z(2131750898, tL_channelAdminLogEventActionParticipantEditRank.new_rank);
                                                            this.v = Z6;
                                                            this.v = K5(Z6, "un1", user);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeAvailableReactions) {
                                                        TLRPC.TL_channelAdminLogEventActionChangeAvailableReactions tL_channelAdminLogEventActionChangeAvailableReactions = (TLRPC.TL_channelAdminLogEventActionChangeAvailableReactions) channelAdminLogEventAction;
                                                        boolean z11 = (tL_channelAdminLogEventActionChangeAvailableReactions.prev_value instanceof TLRPC.TL_chatReactionsSome) && (tL_channelAdminLogEventActionChangeAvailableReactions.new_value instanceof TLRPC.TL_chatReactionsSome);
                                                        CharSequence a2 = a2(tL_channelAdminLogEventActionChangeAvailableReactions.new_value);
                                                        if (z11) {
                                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(K5(on6.Z(2131754574, "**new**"), "un1", user));
                                                            int indexOf = spannableStringBuilder.toString().indexOf("**new**");
                                                            if (indexOf > 0) {
                                                                spannableStringBuilder.replace(indexOf, indexOf + 7, a2);
                                                            }
                                                            this.v = spannableStringBuilder;
                                                        } else {
                                                            CharSequence a22 = a2(tL_channelAdminLogEventActionChangeAvailableReactions.prev_value);
                                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(K5(on6.Z(2131754575, "**old**", "**new**"), "un1", user));
                                                            int indexOf2 = spannableStringBuilder2.toString().indexOf("**old**");
                                                            if (indexOf2 > 0) {
                                                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 7, a22);
                                                            }
                                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("**new**");
                                                            if (indexOf3 > 0) {
                                                                spannableStringBuilder2.replace(indexOf3, indexOf3 + 7, a2);
                                                            }
                                                            this.v = spannableStringBuilder2;
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeUsernames) {
                                                        TLRPC.TL_channelAdminLogEventActionChangeUsernames tL_channelAdminLogEventActionChangeUsernames = (TLRPC.TL_channelAdminLogEventActionChangeUsernames) channelAdminLogEventAction;
                                                        ArrayList<String> arrayList4 = tL_channelAdminLogEventActionChangeUsernames.prev_value;
                                                        ArrayList<String> arrayList5 = tL_channelAdminLogEventActionChangeUsernames.new_value;
                                                        this.v = null;
                                                        if (arrayList4 != null && arrayList5 != null) {
                                                            if (arrayList5.size() + 1 == arrayList4.size()) {
                                                                int i21 = 0;
                                                                String str7 = null;
                                                                while (true) {
                                                                    if (i21 >= arrayList4.size()) {
                                                                        break;
                                                                    }
                                                                    String str8 = arrayList4.get(i21);
                                                                    if (!arrayList5.contains(str8)) {
                                                                        if (str7 != null) {
                                                                            str7 = null;
                                                                            break;
                                                                        }
                                                                        str7 = str8;
                                                                    }
                                                                    i21++;
                                                                }
                                                                if (str7 != null) {
                                                                    this.v = K5(on6.Y(2131751000, "EventLogDeactivatedUsername", "@".concat(str7)), "un1", user);
                                                                }
                                                            } else if (arrayList4.size() + 1 == arrayList5.size()) {
                                                                int i22 = 0;
                                                                String str9 = null;
                                                                while (true) {
                                                                    if (i22 >= arrayList5.size()) {
                                                                        break;
                                                                    }
                                                                    String str10 = arrayList5.get(i22);
                                                                    if (!arrayList4.contains(str10)) {
                                                                        if (str9 != null) {
                                                                            str9 = null;
                                                                            break;
                                                                        }
                                                                        str9 = str10;
                                                                    }
                                                                    i22++;
                                                                }
                                                                if (str9 != null) {
                                                                    this.v = K5(on6.Y(2131751037, "EventLogActivatedUsername", "@".concat(str9)), "un1", user);
                                                                }
                                                            }
                                                        }
                                                        if (this.v == null) {
                                                            this.v = K5(on6.Y(2131751032, "EventLogChangeUsernames", i2(arrayList4), i2(arrayList5)), "un1", user);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionToggleForum) {
                                                        if (((TLRPC.TL_channelAdminLogEventActionToggleForum) channelAdminLogEventAction).new_value) {
                                                            this.v = K5(on6.Y(2131750864, "EventLogSwitchToForum", new Object[0]), "un1", user);
                                                        } else {
                                                            this.v = K5(on6.Y(2131750863, "EventLogSwitchToGroup", new Object[0]), "un1", user);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionCreateTopic) {
                                                        CharSequence K520 = K5(on6.Y(2131751001, "EventLogCreateTopic", new Object[0]), "un1", user);
                                                        this.v = K520;
                                                        this.v = K5(K520, "un2", ((TLRPC.TL_channelAdminLogEventActionCreateTopic) channelAdminLogEventAction).topic);
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionEditTopic) {
                                                        TLRPC.TL_channelAdminLogEventActionEditTopic tL_channelAdminLogEventActionEditTopic = (TLRPC.TL_channelAdminLogEventActionEditTopic) channelAdminLogEventAction;
                                                        TLRPC.ForumTopic forumTopic = tL_channelAdminLogEventActionEditTopic.prev_topic;
                                                        boolean z12 = forumTopic instanceof TLRPC.TL_forumTopic;
                                                        if (z12) {
                                                            TLRPC.ForumTopic forumTopic2 = tL_channelAdminLogEventActionEditTopic.new_topic;
                                                            if (forumTopic2 instanceof TLRPC.TL_forumTopic) {
                                                                boolean z13 = ((TLRPC.TL_forumTopic) forumTopic).hidden;
                                                                boolean z14 = ((TLRPC.TL_forumTopic) forumTopic2).hidden;
                                                                if (z13 != z14) {
                                                                    this.v = K5(on6.L0(z14 ? 2131743541 : 2131743527), "%s", user);
                                                                }
                                                            }
                                                        }
                                                        if (z12) {
                                                            TLRPC.ForumTopic forumTopic3 = tL_channelAdminLogEventActionEditTopic.new_topic;
                                                            if (forumTopic3 instanceof TLRPC.TL_forumTopic) {
                                                                boolean z15 = ((TLRPC.TL_forumTopic) forumTopic).closed;
                                                                boolean z16 = ((TLRPC.TL_forumTopic) forumTopic3).closed;
                                                                if (z15 != z16) {
                                                                    if (z16) {
                                                                        K5 = K5(on6.L0(2131751002), "%s", user);
                                                                        this.v = K5;
                                                                    } else {
                                                                        K5 = K5(on6.L0(2131750884), "%s", user);
                                                                        this.v = K5;
                                                                    }
                                                                    this.v = K5(K5, "un2", tL_channelAdminLogEventActionEditTopic.new_topic);
                                                                }
                                                            }
                                                        }
                                                        CharSequence K521 = K5(on6.L0(2131750987), "un1", user);
                                                        this.v = K521;
                                                        CharSequence K522 = K5(K521, "un2", tL_channelAdminLogEventActionEditTopic.prev_topic);
                                                        this.v = K522;
                                                        this.v = K5(K522, "un3", tL_channelAdminLogEventActionEditTopic.new_topic);
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionDeleteTopic) {
                                                        CharSequence K523 = K5(on6.L0(2131750998), "un1", user);
                                                        this.v = K523;
                                                        this.v = K5(K523, "un2", ((TLRPC.TL_channelAdminLogEventActionDeleteTopic) channelAdminLogEventAction).topic);
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionPinTopic) {
                                                        TLRPC.TL_channelAdminLogEventActionPinTopic tL_channelAdminLogEventActionPinTopic = (TLRPC.TL_channelAdminLogEventActionPinTopic) channelAdminLogEventAction;
                                                        TLRPC.ForumTopic forumTopic4 = tL_channelAdminLogEventActionPinTopic.new_topic;
                                                        if ((forumTopic4 instanceof TLRPC.TL_forumTopic) && ((TLRPC.TL_forumTopic) forumTopic4).pinned) {
                                                            CharSequence K524 = K5(on6.Y(2131750928, "EventLogPinTopic", new Object[0]), "un1", user);
                                                            this.v = K524;
                                                            this.v = K5(K524, "un2", tL_channelAdminLogEventActionPinTopic.new_topic);
                                                        } else {
                                                            CharSequence K525 = K5(on6.Y(2131750850, "EventLogUnpinTopic", new Object[0]), "un1", user);
                                                            this.v = K525;
                                                            this.v = K5(K525, "un2", tL_channelAdminLogEventActionPinTopic.new_topic);
                                                        }
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam) {
                                                        this.v = K5(((TLRPC.TL_channelAdminLogEventActionToggleAntiSpam) channelAdminLogEventAction).new_value ? on6.L0(2131750969) : on6.L0(2131750988), "un1", user);
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeColor) {
                                                        boolean V = dg2.V(chat2);
                                                        TLRPC.TL_channelAdminLogEventActionChangeColor tL_channelAdminLogEventActionChangeColor = (TLRPC.TL_channelAdminLogEventActionChangeColor) tL_channelAdminLogEvent.action;
                                                        int i23 = V ? 2131751030 : 2131751029;
                                                        int i24 = tL_channelAdminLogEventActionChangeColor.prev_value;
                                                        int[][] iArr4 = ld0.L;
                                                        this.v = K5(on6.Z(i23, on6.M0(new int[]{2131751971, 2131751976, 2131751967, 2131751977, 2131751978, 2131751979, 2131751972}[i24 % 7], null).toLowerCase(), on6.M0(new int[]{2131751971, 2131751976, 2131751967, 2131751977, 2131751978, 2131751979, 2131751972}[tL_channelAdminLogEventActionChangeColor.new_value % 7], null).toLowerCase()), "un1", user);
                                                    } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangePeerColor) {
                                                        boolean V2 = dg2.V(chat2);
                                                        TLRPC.TL_channelAdminLogEventActionChangePeerColor tL_channelAdminLogEventActionChangePeerColor = (TLRPC.TL_channelAdminLogEventActionChangePeerColor) tL_channelAdminLogEvent.action;
                                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(on6.L0(V2 ? 2131751012 : 2131751011));
                                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                                                        if ((tL_channelAdminLogEventActionChangePeerColor.prev_value.flags & 1) != 0) {
                                                            spannableStringBuilder4.append((CharSequence) "c");
                                                            str = str;
                                                            i2 = i;
                                                            nj8 nj8Var = new nj8(false, i2, tL_channelAdminLogEventActionChangePeerColor.prev_value.color);
                                                            nj8Var.a(cm.M(18.0f));
                                                            spannableStringBuilder4.setSpan(nj8Var, spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                                        } else {
                                                            str = str;
                                                            i2 = i;
                                                        }
                                                        if ((tL_channelAdminLogEventActionChangePeerColor.prev_value.flags & 2) != 0) {
                                                            if (spannableStringBuilder4.length() > 0) {
                                                                spannableStringBuilder4.append((CharSequence) ", ");
                                                            }
                                                            spannableStringBuilder4.append((CharSequence) "e");
                                                            spannableStringBuilder4.setSpan(new cn(tL_channelAdminLogEventActionChangePeerColor.prev_value.background_emoji_id, j6c.m2.getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                                        }
                                                        if (spannableStringBuilder4.length() == 0) {
                                                            spannableStringBuilder4.append((CharSequence) on6.L0(2131750972));
                                                        }
                                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                                        if ((tL_channelAdminLogEventActionChangePeerColor.new_value.flags & 1) != 0) {
                                                            spannableStringBuilder5.append((CharSequence) "c");
                                                            nj8 nj8Var2 = new nj8(false, i2, tL_channelAdminLogEventActionChangePeerColor.new_value.color);
                                                            nj8Var2.a(cm.M(18.0f));
                                                            spannableStringBuilder5.setSpan(nj8Var2, spannableStringBuilder5.length() - 1, spannableStringBuilder5.length(), 33);
                                                        }
                                                        if ((tL_channelAdminLogEventActionChangePeerColor.new_value.flags & 2) != 0) {
                                                            if (spannableStringBuilder5.length() > 0) {
                                                                spannableStringBuilder5.append((CharSequence) ", ");
                                                            }
                                                            spannableStringBuilder5.append((CharSequence) "e");
                                                            spannableStringBuilder5.setSpan(new cn(tL_channelAdminLogEventActionChangePeerColor.new_value.background_emoji_id, j6c.m2.getFontMetricsInt()), spannableStringBuilder5.length() - 1, spannableStringBuilder5.length(), 33);
                                                        }
                                                        if (spannableStringBuilder5.length() == 0) {
                                                            spannableStringBuilder5.append((CharSequence) on6.L0(2131750972));
                                                        }
                                                        this.v = K5(cm.J2(cm.J2(spannableStringBuilder3, spannableStringBuilder4, "%1$s"), spannableStringBuilder5, "%2$s"), "un1", user);
                                                    } else {
                                                        str = str;
                                                        if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeProfilePeerColor) {
                                                            boolean V3 = dg2.V(chat);
                                                            TLRPC.TL_channelAdminLogEventActionChangeProfilePeerColor tL_channelAdminLogEventActionChangeProfilePeerColor = (TLRPC.TL_channelAdminLogEventActionChangeProfilePeerColor) tL_channelAdminLogEvent.action;
                                                            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(on6.L0(V3 ? 2131751010 : 2131751009));
                                                            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                                            if ((tL_channelAdminLogEventActionChangeProfilePeerColor.prev_value.flags & 1) != 0) {
                                                                spannableStringBuilder7.append((CharSequence) "c");
                                                                nj8 nj8Var3 = new nj8(true, i, tL_channelAdminLogEventActionChangeProfilePeerColor.prev_value.color);
                                                                nj8Var3.a(cm.M(18.0f));
                                                                spannableStringBuilder7.setSpan(nj8Var3, spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                                            }
                                                            if ((tL_channelAdminLogEventActionChangeProfilePeerColor.prev_value.flags & 2) != 0) {
                                                                if (spannableStringBuilder7.length() > 0) {
                                                                    spannableStringBuilder7.append((CharSequence) ", ");
                                                                }
                                                                spannableStringBuilder7.append((CharSequence) "e");
                                                                spannableStringBuilder7.setSpan(new cn(tL_channelAdminLogEventActionChangeProfilePeerColor.prev_value.background_emoji_id, j6c.m2.getFontMetricsInt()), spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                                            }
                                                            if (spannableStringBuilder7.length() == 0) {
                                                                spannableStringBuilder7.append((CharSequence) on6.L0(2131750972));
                                                            }
                                                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                            if ((tL_channelAdminLogEventActionChangeProfilePeerColor.new_value.flags & 1) != 0) {
                                                                spannableStringBuilder8.append((CharSequence) "c");
                                                                nj8 nj8Var4 = new nj8(true, i, tL_channelAdminLogEventActionChangeProfilePeerColor.new_value.color);
                                                                nj8Var4.a(cm.M(18.0f));
                                                                spannableStringBuilder8.setSpan(nj8Var4, spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                            }
                                                            if ((tL_channelAdminLogEventActionChangeProfilePeerColor.new_value.flags & 2) != 0) {
                                                                if (spannableStringBuilder8.length() > 0) {
                                                                    spannableStringBuilder8.append((CharSequence) ", ");
                                                                }
                                                                spannableStringBuilder8.append((CharSequence) "e");
                                                                spannableStringBuilder8.setSpan(new cn(tL_channelAdminLogEventActionChangeProfilePeerColor.new_value.background_emoji_id, j6c.m2.getFontMetricsInt()), spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                            }
                                                            if (spannableStringBuilder8.length() == 0) {
                                                                spannableStringBuilder8.append((CharSequence) on6.L0(2131750972));
                                                            }
                                                            this.v = K5(cm.J2(cm.J2(spannableStringBuilder6, spannableStringBuilder7, "%1$s"), spannableStringBuilder8, "%2$s"), "un1", user);
                                                        } else {
                                                            if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStatus) {
                                                                boolean V4 = dg2.V(chat);
                                                                tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                                                                TLRPC.TL_channelAdminLogEventActionChangeEmojiStatus tL_channelAdminLogEventActionChangeEmojiStatus = (TLRPC.TL_channelAdminLogEventActionChangeEmojiStatus) tL_channelAdminLogEvent2.action;
                                                                if (tL_channelAdminLogEventActionChangeEmojiStatus.prev_value instanceof TLRPC.TL_emojiStatusEmpty) {
                                                                    spannableString3 = new SpannableString(on6.L0(2131750972));
                                                                    z2 = true;
                                                                } else {
                                                                    spannableString3 = new SpannableString("e");
                                                                    spannableString3.setSpan(new cn(gl3.f(tL_channelAdminLogEventActionChangeEmojiStatus.prev_value), j6c.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    z2 = false;
                                                                }
                                                                int g = gl3.g(tL_channelAdminLogEventActionChangeEmojiStatus.new_value);
                                                                if (tL_channelAdminLogEventActionChangeEmojiStatus.new_value instanceof TLRPC.TL_emojiStatusEmpty) {
                                                                    spannableString4 = new SpannableString(on6.L0(2131750972));
                                                                } else {
                                                                    SpannableString spannableString5 = new SpannableString("e");
                                                                    spannableString5.setSpan(new cn(gl3.f(tL_channelAdminLogEventActionChangeEmojiStatus.new_value), j6c.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    spannableString4 = spannableString5;
                                                                }
                                                                SpannableStringBuilder J2 = cm.J2(cm.J2(new SpannableStringBuilder(on6.L0(z2 ? g != 0 ? V4 ? 2131751024 : 2131751023 : V4 ? 2131751025 : 2131751018 : g != 0 ? V4 ? 2131751021 : 2131751020 : V4 ? 2131751022 : 2131751019)), spannableString3, "%1$s"), spannableString4, "%2$s");
                                                                this.v = K5(g != 0 ? cm.J2(J2, on6.c0((int) ((g - tL_channelAdminLogEvent2.date) * 1.05f)), "%3$s") : J2, "un1", user);
                                                            } else {
                                                                tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                                                                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeWallpaper) {
                                                                    TLRPC.TL_channelAdminLogEventActionChangeWallpaper tL_channelAdminLogEventActionChangeWallpaper = (TLRPC.TL_channelAdminLogEventActionChangeWallpaper) channelAdminLogEventAction;
                                                                    boolean V5 = dg2.V(chat);
                                                                    TLRPC.WallPaper wallPaper = tL_channelAdminLogEventActionChangeWallpaper.new_value;
                                                                    if ((wallPaper instanceof TLRPC.TL_wallPaperNoFile) && wallPaper.id == 0 && wallPaper.settings == null) {
                                                                        this.v = K5(on6.L0(V5 ? 2131750886 : 2131750885), "un1", user);
                                                                    } else {
                                                                        ArrayList arrayList6 = new ArrayList();
                                                                        this.p0 = arrayList6;
                                                                        TLRPC.Document document = tL_channelAdminLogEventActionChangeWallpaper.new_value.document;
                                                                        if (document != null) {
                                                                            arrayList6.addAll(document.thumbs);
                                                                            this.n0 = tL_channelAdminLogEventActionChangeWallpaper.new_value.document;
                                                                        }
                                                                        this.v = K5(on6.L0(V5 ? 2131751007 : 2131751006), "un1", user);
                                                                    }
                                                                } else if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeBackgroundEmoji) {
                                                                    boolean V6 = dg2.V(chat);
                                                                    TLRPC.TL_channelAdminLogEventActionChangeBackgroundEmoji tL_channelAdminLogEventActionChangeBackgroundEmoji = (TLRPC.TL_channelAdminLogEventActionChangeBackgroundEmoji) tL_channelAdminLogEvent2.action;
                                                                    this.v = K5(on6.L0(V6 ? 2131751028 : 2131751027), "un1", user);
                                                                    if (tL_channelAdminLogEventActionChangeBackgroundEmoji.prev_value == 0) {
                                                                        spannableString = new SpannableString(on6.L0(2131750972));
                                                                    } else {
                                                                        spannableString = new SpannableString("e");
                                                                        spannableString.setSpan(new cn(tL_channelAdminLogEventActionChangeBackgroundEmoji.prev_value, j6c.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    }
                                                                    this.v = cm.J2(this.v, spannableString, "%1$s");
                                                                    if (tL_channelAdminLogEventActionChangeBackgroundEmoji.new_value == 0) {
                                                                        spannableString2 = new SpannableString(on6.L0(2131750972));
                                                                    } else {
                                                                        spannableString2 = new SpannableString("e");
                                                                        spannableString2.setSpan(new cn(tL_channelAdminLogEventActionChangeBackgroundEmoji.new_value, j6c.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    }
                                                                    this.v = cm.J2(this.v, spannableString2, "%2$s");
                                                                } else {
                                                                    this.v = "unsupported " + tL_channelAdminLogEvent2.action;
                                                                }
                                                            }
                                                            chat2 = chat;
                                                        }
                                                    }
                                                    str = str;
                                                    tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                                                }
                                                str = str;
                                                message2 = message;
                                                tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                                            }
                                            arrayList3 = null;
                                            message3 = this.k;
                                            if (message3 == null) {
                                            }
                                            message3.message = this.v.toString();
                                            this.k.from_id = new TLRPC.TL_peerUser();
                                            TLRPC.Message message82 = this.k;
                                            message82.from_id.user_id = tL_channelAdminLogEvent2.user_id;
                                            message82.date = tL_channelAdminLogEvent2.date;
                                            int i172 = iArr[0];
                                            iArr[0] = i172 + 1;
                                            message82.id = i172;
                                            this.T = tL_channelAdminLogEvent2.id;
                                            message82.out = false;
                                            message82.peer_id = new TLRPC.TL_peerChannel();
                                            TLRPC.Message message92 = this.k;
                                            message92.peer_id.channel_id = chat2.id;
                                            message92.unread = false;
                                            MediaController x2 = MediaController.x();
                                            this.X2 = null;
                                            if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                                            }
                                            if (message4 == null) {
                                            }
                                            iArr2 = null;
                                            if (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) {
                                            }
                                        } else if (((TLRPC.TL_channelAdminLogEventActionTogglePreHistoryHidden) channelAdminLogEventAction).new_value) {
                                            this.v = K5(on6.L0(2131750860), "un1", user);
                                        } else {
                                            this.v = K5(on6.L0(2131750859), "un1", user);
                                        }
                                    }
                                    tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                                }
                                tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                                chat2 = chat;
                            }
                        }
                        tL_channelAdminLogEvent2 = tL_channelAdminLogEvent;
                        chat2 = chat;
                        arrayList3 = null;
                        message3 = this.k;
                        if (message3 == null) {
                        }
                        message3.message = this.v.toString();
                        this.k.from_id = new TLRPC.TL_peerUser();
                        TLRPC.Message message822 = this.k;
                        message822.from_id.user_id = tL_channelAdminLogEvent2.user_id;
                        message822.date = tL_channelAdminLogEvent2.date;
                        int i1722 = iArr[0];
                        iArr[0] = i1722 + 1;
                        message822.id = i1722;
                        this.T = tL_channelAdminLogEvent2.id;
                        message822.out = false;
                        message822.peer_id = new TLRPC.TL_peerChannel();
                        TLRPC.Message message922 = this.k;
                        message922.peer_id.channel_id = chat2.id;
                        message922.unread = false;
                        MediaController x22 = MediaController.x();
                        this.X2 = null;
                        if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                        }
                        if (message4 == null) {
                        }
                        iArr2 = null;
                        if (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) {
                        }
                    }
                    message2 = null;
                    arrayList3 = null;
                    message3 = this.k;
                    if (message3 == null) {
                    }
                    message3.message = this.v.toString();
                    this.k.from_id = new TLRPC.TL_peerUser();
                    TLRPC.Message message8222 = this.k;
                    message8222.from_id.user_id = tL_channelAdminLogEvent2.user_id;
                    message8222.date = tL_channelAdminLogEvent2.date;
                    int i17222 = iArr[0];
                    iArr[0] = i17222 + 1;
                    message8222.id = i17222;
                    this.T = tL_channelAdminLogEvent2.id;
                    message8222.out = false;
                    message8222.peer_id = new TLRPC.TL_peerChannel();
                    TLRPC.Message message9222 = this.k;
                    message9222.peer_id.channel_id = chat2.id;
                    message9222.unread = false;
                    MediaController x222 = MediaController.x();
                    this.X2 = null;
                    if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                    }
                    if (message4 == null) {
                    }
                    iArr2 = null;
                    if (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) {
                    }
                }
            }
            TLRPC.TL_message tL_message5 = new TLRPC.TL_message();
            this.k = tL_message5;
            tL_message5.realId = -1;
            long C16 = C1(channelParticipant.peer);
            TLRPC.User X18 = C16 > 0 ? ep7.s1(i).X1(Long.valueOf(C16)) : ep7.s1(i).X1(Long.valueOf(-C16));
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantCreator) || !(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                TLRPC.TL_chatAdminRights tL_chatAdminRights = channelParticipant.admin_rights;
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                tL_chatAdminRights = tL_chatAdminRights == null ? new TLRPC.TL_chatAdminRights() : tL_chatAdminRights;
                tL_chatAdminRights2 = tL_chatAdminRights2 == null ? new TLRPC.TL_chatAdminRights() : tL_chatAdminRights2;
                String L03 = tL_chatAdminRights2.other ? on6.L0(2131750908) : on6.L0(2131750923);
                StringBuilder sb5 = new StringBuilder(String.format(L03, h2(X18, this.k.entities, L03.indexOf("%1$s"))));
                sb5.append("\n");
                if (!TextUtils.equals(channelParticipant.rank, channelParticipant2.rank)) {
                    if (TextUtils.isEmpty(channelParticipant2.rank)) {
                        sb5.append("\n- ");
                        sb5.append(on6.L0(2131750904));
                    } else {
                        sb5.append("\n+ ");
                        sb5.append(on6.Y(2131750902, "EventLogPromotedTitle", channelParticipant2.rank));
                    }
                }
                if (tL_chatAdminRights.change_info != tL_chatAdminRights2.change_info) {
                    sb5.append('\n');
                    sb5.append(tL_chatAdminRights2.change_info ? '+' : '-');
                    sb5.append(' ');
                    chat2 = chat;
                    sb5.append(on6.L0(chat2.megagroup ? 2131750918 : 2131750919));
                } else {
                    chat2 = chat;
                }
                if (!chat2.megagroup) {
                    if (tL_chatAdminRights.post_messages != tL_chatAdminRights2.post_messages) {
                        sb5.append('\n');
                        ny6.u(sb5, tL_chatAdminRights2.post_messages ? '+' : '-', ' ', 2131750906);
                    }
                    if (tL_chatAdminRights.edit_messages != tL_chatAdminRights2.edit_messages) {
                        sb5.append('\n');
                        ny6.u(sb5, tL_chatAdminRights2.edit_messages ? '+' : '-', ' ', 2131750915);
                    }
                }
                if (tL_chatAdminRights.post_stories != tL_chatAdminRights2.post_stories) {
                    sb5.append('\n');
                    ny6.u(sb5, tL_chatAdminRights2.post_stories ? '+' : '-', ' ', 2131750905);
                }
                if (tL_chatAdminRights.edit_stories != tL_chatAdminRights2.edit_stories) {
                    sb5.append('\n');
                    ny6.u(sb5, tL_chatAdminRights2.edit_stories ? '+' : '-', ' ', 2131750913);
                }
                if (tL_chatAdminRights.delete_stories != tL_chatAdminRights2.delete_stories) {
                    sb5.append('\n');
                    ny6.u(sb5, tL_chatAdminRights2.delete_stories ? '+' : '-', ' ', 2131750916);
                }
                if (tL_chatAdminRights.delete_messages != tL_chatAdminRights2.delete_messages) {
                    sb5.append('\n');
                    ny6.u(sb5, tL_chatAdminRights2.delete_messages ? '+' : '-', ' ', 2131750917);
                }
                if (tL_chatAdminRights.add_admins != tL_chatAdminRights2.add_admins) {
                    sb5.append('\n');
                    ny6.u(sb5, tL_chatAdminRights2.add_admins ? '+' : '-', ' ', 2131750922);
                }
                if (tL_chatAdminRights.anonymous != tL_chatAdminRights2.anonymous) {
                    sb5.append('\n');
                    ny6.u(sb5, tL_chatAdminRights2.anonymous ? '+' : '-', ' ', 2131750903);
                }
                if (chat2.megagroup) {
                    if (tL_chatAdminRights.ban_users != tL_chatAdminRights2.ban_users) {
                        sb5.append('\n');
                        ny6.u(sb5, tL_chatAdminRights2.ban_users ? '+' : '-', ' ', 2131750920);
                    }
                    if (tL_chatAdminRights.manage_call != tL_chatAdminRights2.manage_call) {
                        sb5.append('\n');
                        ny6.u(sb5, tL_chatAdminRights2.manage_call ? '+' : '-', ' ', 2131750912);
                    }
                }
                if (tL_chatAdminRights.invite_users != tL_chatAdminRights2.invite_users) {
                    sb5.append('\n');
                    ny6.u(sb5, tL_chatAdminRights2.invite_users ? '+' : '-', ' ', 2131750921);
                }
                if (chat2.megagroup) {
                    if (tL_chatAdminRights.pin_messages != tL_chatAdminRights2.pin_messages) {
                        sb5.append('\n');
                        ny6.u(sb5, tL_chatAdminRights2.pin_messages ? '+' : '-', ' ', 2131750907);
                    }
                    if (tL_chatAdminRights.manage_ranks != tL_chatAdminRights2.manage_ranks) {
                        sb5.append('\n');
                        ny6.u(sb5, tL_chatAdminRights2.manage_ranks ? '+' : '-', ' ', 2131750914);
                    }
                    if (tL_chatAdminRights.manage_topics != tL_chatAdminRights2.manage_topics) {
                        sb5.append('\n');
                        ny6.u(sb5, tL_chatAdminRights2.manage_topics ? '+' : '-', ' ', 2131750910);
                    }
                }
                if (tL_chatAdminRights.manage_direct_messages != tL_chatAdminRights2.manage_direct_messages) {
                    sb5.append('\n');
                    ny6.u(sb5, tL_chatAdminRights2.manage_direct_messages ? '+' : '-', ' ', 2131750911);
                }
                if (tL_chatAdminRights.manage_welcome_messages != tL_chatAdminRights2.manage_welcome_messages) {
                    sb5.append('\n');
                    ny6.u(sb5, tL_chatAdminRights2.manage_welcome_messages ? '+' : '-', ' ', 2131750909);
                }
                sb = sb5;
            } else {
                String L04 = on6.L0(2131751013);
                sb = new StringBuilder(String.format(L04, h2(X18, this.k.entities, L04.indexOf("%1$s"))));
                chat2 = chat;
            }
            this.v = sb.toString();
            message2 = null;
            arrayList3 = null;
            message3 = this.k;
            if (message3 == null) {
            }
            message3.message = this.v.toString();
            this.k.from_id = new TLRPC.TL_peerUser();
            TLRPC.Message message82222 = this.k;
            message82222.from_id.user_id = tL_channelAdminLogEvent2.user_id;
            message82222.date = tL_channelAdminLogEvent2.date;
            int i172222 = iArr[0];
            iArr[0] = i172222 + 1;
            message82222.id = i172222;
            this.T = tL_channelAdminLogEvent2.id;
            message82222.out = false;
            message82222.peer_id = new TLRPC.TL_peerChannel();
            TLRPC.Message message92222 = this.k;
            message92222.peer_id.channel_id = chat2.id;
            message92222.unread = false;
            MediaController x2222 = MediaController.x();
            this.X2 = null;
            if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
            }
            if (message4 == null) {
            }
            iArr2 = null;
            if (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) {
            }
        }
        user = X1;
        str = "";
        chat2 = chat;
        message2 = null;
        arrayList3 = null;
        message3 = this.k;
        if (message3 == null) {
        }
        message3.message = this.v.toString();
        this.k.from_id = new TLRPC.TL_peerUser();
        TLRPC.Message message822222 = this.k;
        message822222.from_id.user_id = tL_channelAdminLogEvent2.user_id;
        message822222.date = tL_channelAdminLogEvent2.date;
        int i1722222 = iArr[0];
        iArr[0] = i1722222 + 1;
        message822222.id = i1722222;
        this.T = tL_channelAdminLogEvent2.id;
        message822222.out = false;
        message822222.peer_id = new TLRPC.TL_peerChannel();
        TLRPC.Message message922222 = this.k;
        message922222.peer_id.channel_id = chat2.id;
        message922222.unread = false;
        MediaController x22222 = MediaController.x();
        this.X2 = null;
        if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
        }
        if (message4 == null) {
        }
        iArr2 = null;
        if (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) {
        }
    }

    public static boolean A(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (pollResults == null || pollResults.results.isEmpty()) {
            return false;
        }
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        if (!poll.public_voters) {
            return false;
        }
        if (poll.closed || poll.creator) {
            return true;
        }
        return b5(tL_messageMediaPoll) && !tL_messageMediaPoll.poll.hide_results_until_close;
    }

    public static boolean A4(TLRPC.Message message) {
        return o1(message) != null && y4(o1(message).document);
    }

    public static CharSequence A5(int i, TLRPC.Peer peer, boolean z) {
        TLRPC.Chat M0;
        if (peer instanceof TLRPC.TL_peerUser) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(peer.user_id));
            return X1 != null ? z ? new SpannableStringBuilder(o6()).append((CharSequence) " ").append((CharSequence) muc.r(X1)) : muc.r(X1) : "";
        }
        if (peer instanceof TLRPC.TL_peerChat) {
            TLRPC.Chat M02 = ep7.s1(i).M0(Long.valueOf(peer.chat_id));
            if (M02 == null) {
                return "";
            }
            if (z) {
                return new SpannableStringBuilder(dg2.V(M02) ? F() : q2()).append((CharSequence) " ").append((CharSequence) M02.title);
            }
            return M02.title;
        }
        if (!(peer instanceof TLRPC.TL_peerChannel) || (M0 = ep7.s1(i).M0(Long.valueOf(peer.channel_id))) == null) {
            return "";
        }
        if (z) {
            return new SpannableStringBuilder(dg2.V(M0) ? F() : q2()).append((CharSequence) " ").append((CharSequence) M0.title);
        }
        return M0.title;
    }

    public static long B0(TLRPC.Message message) {
        TLRPC.Peer peer;
        long j = message.dialog_id;
        if (j != 0 || (peer = message.peer_id) == null) {
            return j;
        }
        long j2 = peer.chat_id;
        if (j2 != 0) {
            long j3 = -j2;
            message.dialog_id = j3;
            return j3;
        }
        long j4 = peer.channel_id;
        if (j4 != 0) {
            long j5 = -j4;
            message.dialog_id = j5;
            return j5;
        }
        TLRPC.Peer peer2 = message.from_id;
        if (peer2 == null || message.out || message.guestchat_via_from != null) {
            long j6 = peer.user_id;
            message.dialog_id = j6;
            return j6;
        }
        long j7 = peer2.user_id;
        message.dialog_id = j7;
        return j7;
    }

    public static boolean B5(TLRPC.InputPeer inputPeer, TLRPC.InputPeer inputPeer2) {
        if (inputPeer == null) {
            if (inputPeer2 == null) {
                return true;
            }
        } else if (inputPeer2 != null) {
            return ((inputPeer instanceof TLRPC.TL_inputPeerChat) && (inputPeer2 instanceof TLRPC.TL_inputPeerChat)) ? inputPeer.chat_id == inputPeer2.chat_id : ((inputPeer instanceof TLRPC.TL_inputPeerChannel) && (inputPeer2 instanceof TLRPC.TL_inputPeerChannel)) ? inputPeer.channel_id == inputPeer2.channel_id : ((inputPeer instanceof TLRPC.TL_inputPeerUser) && (inputPeer2 instanceof TLRPC.TL_inputPeerUser)) ? inputPeer.user_id == inputPeer2.user_id : (inputPeer instanceof TLRPC.TL_inputPeerSelf) && (inputPeer2 instanceof TLRPC.TL_inputPeerSelf);
        }
        return false;
    }

    public static long C1(TLRPC.Peer peer) {
        long j;
        if (peer == null) {
            return 0L;
        }
        if (peer instanceof TLRPC.TL_peerChat) {
            j = peer.chat_id;
        } else {
            if (!(peer instanceof TLRPC.TL_peerChannel)) {
                return peer.user_id;
            }
            j = peer.channel_id;
        }
        return -j;
    }

    public static boolean C5(TLRPC.Peer peer, TLRPC.Peer peer2) {
        if (peer == null) {
            if (peer2 == null) {
                return true;
            }
        } else if (peer2 != null) {
            return ((peer instanceof TLRPC.TL_peerChat) && (peer2 instanceof TLRPC.TL_peerChat)) ? peer.chat_id == peer2.chat_id : ((peer instanceof TLRPC.TL_peerChannel) && (peer2 instanceof TLRPC.TL_peerChannel)) ? peer.channel_id == peer2.channel_id : (peer instanceof TLRPC.TL_peerUser) && (peer2 instanceof TLRPC.TL_peerUser) && peer.user_id == peer2.user_id;
        }
        return false;
    }

    public static boolean D(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (pollResults != null && !pollResults.results.isEmpty() && !tL_messageMediaPoll.poll.revoting_disabled) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TLRPC.Photo D1(TLRPC.Message message) {
        TL_iv.RichMessage richMessage;
        if (message != null && (richMessage = message.rich_message) != null) {
            return W(TL_iv.pageBlockGroup.unwrap(richMessage.blocks), richMessage);
        }
        if (o1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return o1(message).webpage.photo;
        }
        if (o1(message) != null) {
            return o1(message).photo;
        }
        return null;
    }

    public static boolean D2(TLRPC.Message message) {
        if (message == null || !message.transcribed || TextUtils.isEmpty(message.message)) {
            return false;
        }
        return W4(message) || n4(message);
    }

    public static TLRPC.TL_textWithEntities E5(TLRPC.TL_textWithEntities tL_textWithEntities) {
        if (tL_textWithEntities == null) {
            return null;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
        tL_textWithEntities2.text = tL_textWithEntities.text;
        for (int i = 0; i < tL_textWithEntities.entities.size(); i++) {
            TLRPC.MessageEntity messageEntity = tL_textWithEntities.entities.get(i);
            if (!(messageEntity instanceof TLRPC.TL_messageEntityUrl) && !(messageEntity instanceof TLRPC.TL_messageEntityTextUrl)) {
                tL_textWithEntities2.entities.add(messageEntity);
            }
        }
        return tL_textWithEntities2;
    }

    public static CharSequence F() {
        if (x3 == null) {
            x3 = new SpannableStringBuilder("c");
            mq2 mq2Var = new mq2(R.drawable.msg_folders_channels, 0);
            mq2Var.L = 0.7f;
            mq2Var.M = 0.7f;
            x3.setSpan(mq2Var, 0, 1, 33);
        }
        return x3;
    }

    public static TLRPC.PollAnswerVoters F1(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, byte[] bArr) {
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (pollResults == null || pollResults.results.isEmpty()) {
            return null;
        }
        int size = tL_messageMediaPoll.results.results.size();
        for (int i = 0; i < size; i++) {
            TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i);
            if (Arrays.equals(pollAnswerVoters.option, bArr)) {
                return pollAnswerVoters;
            }
        }
        return null;
    }

    public static boolean F4(ug7 ug7Var) {
        if (ug7Var == null) {
            return false;
        }
        TLRPC.Message message = ug7Var.k;
        return (message instanceof TLRPC.TL_messageService) && (((TLRPC.TL_messageService) message).action instanceof TLRPC.TL_messageActionContactSignUp);
    }

    public static void F5(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
                if (!(uRLSpan instanceof hw4)) {
                    spannable.removeSpan(uRLSpan);
                }
            }
        }
    }

    public static TLRPC.Document G0(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TL_iv.RichMessage richMessage;
        if (message != null && (richMessage = message.rich_message) != null) {
            return a0(TL_iv.pageBlockGroup.unwrap(richMessage.blocks), richMessage);
        }
        if (o1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return o1(message).webpage.document;
        }
        if (o1(message) instanceof TLRPC.TL_messageMediaGame) {
            return o1(message).game.document;
        }
        if (o1(message) instanceof TLRPC.TL_messageMediaStory) {
            TL_stories.StoryItem storyItem = ((TLRPC.TL_messageMediaStory) o1(message)).storyItem;
            if (storyItem != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                return document;
            }
        } else if (o1(message) instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) o1(message);
            if (tL_messageMediaPaidMedia.extended_media.size() == 1 && (tL_messageMediaPaidMedia.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMedia)) {
                return ((TLRPC.TL_messageExtendedMedia) tL_messageMediaPaidMedia.extended_media.get(0)).media.document;
            }
        }
        if (o1(message) != null) {
            return o1(message).document;
        }
        return null;
    }

    public static TLRPC.VideoSize G1(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return document.video_thumbs.get(i);
                }
            }
        }
        return null;
    }

    public static boolean G4(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        j1(document);
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                TLRPC.InputStickerSet inputStickerSet = documentAttribute.stickerset;
                if ((inputStickerSet instanceof TLRPC.TL_inputStickerSetID) && inputStickerSet.id == 1269403972611866647L) {
                    return true;
                }
                return ((TLRPC.TL_documentAttributeCustomEmoji) documentAttribute).text_color;
            }
        }
        return false;
    }

    public static double H0(TLRPC.Document document) {
        if (document == null) {
            return 0.0d;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                return documentAttribute.duration;
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                return documentAttribute.duration;
            }
        }
        return 0.0d;
    }

    public static Spannable H5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z) {
        return I5(charSequence, arrayList, fontMetricsInt, z, 1.2f, 0);
    }

    public static int I1(int i, TLRPC.Message message) {
        ah9 d;
        if (message == null) {
            return 0;
        }
        if ((message.flags & TLObject.FLAG_30) != 0) {
            return message.quick_reply_shortcut_id;
        }
        TLRPC.InputQuickReplyShortcut inputQuickReplyShortcut = message.quick_reply_shortcut;
        if (inputQuickReplyShortcut instanceof TLRPC.TL_inputQuickReplyShortcutId) {
            return ((TLRPC.TL_inputQuickReplyShortcutId) inputQuickReplyShortcut).shortcut_id;
        }
        String K1 = K1(message);
        if (K1 == null || (d = bh9.f(i).d(K1)) == null) {
            return 0;
        }
        return d.a;
    }

    public static boolean I4(ug7 ug7Var) {
        TLRPC.Message message;
        if (ug7Var == null || (message = ug7Var.k) == null) {
            return false;
        }
        TLRPC.MessageAction messageAction = message.action;
        return (messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionTopicEdit);
    }

    public static Spannable I5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z, float f, int i) {
        j14 j14Var;
        j14 j14Var2;
        j14 j14Var3 = null;
        if (charSequence == null) {
            return null;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
        if (arrayList != null) {
            int i2 = (hwa.o() >= 2 ? 100 : 50) - i;
            j14[] j14VarArr = (j14[]) spannableString.getSpans(0, spannableString.length(), j14.class);
            int i3 = 0;
            while (i3 < arrayList.size() && i2 > 0) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i3);
                if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                    int i4 = 0;
                    while (i4 < j14VarArr.length) {
                        j14 j14Var4 = j14VarArr[i4];
                        if (j14Var4 != null) {
                            int spanStart = spannableString.getSpanStart(j14Var4);
                            int spanEnd = spannableString.getSpanEnd(j14Var4);
                            int i5 = tL_messageEntityCustomEmoji.offset;
                            j14Var2 = j14Var3;
                            if (cm.C1(i5, tL_messageEntityCustomEmoji.length + i5, spanStart, spanEnd)) {
                                spannableString.removeSpan(j14Var4);
                                j14VarArr[i4] = j14Var2;
                            }
                        } else {
                            j14Var2 = j14Var3;
                        }
                        i4++;
                        j14Var3 = j14Var2;
                    }
                    j14Var = j14Var3;
                    if (messageEntity.offset + messageEntity.length <= spannableString.length()) {
                        int i6 = messageEntity.offset;
                        cn[] cnVarArr = (cn[]) spannableString.getSpans(i6, messageEntity.length + i6, cn.class);
                        if (cnVarArr != null && cnVarArr.length > 0) {
                            for (cn cnVar : cnVarArr) {
                                spannableString.removeSpan(cnVar);
                            }
                        }
                        cn cnVar2 = tL_messageEntityCustomEmoji.document != null ? new cn(tL_messageEntityCustomEmoji.document, f, fontMetricsInt) : new cn(tL_messageEntityCustomEmoji.document_id, f, fontMetricsInt);
                        cnVar2.top = z;
                        int i7 = messageEntity.offset;
                        spannableString.setSpan(cnVar2, i7, messageEntity.length + i7, 33);
                        i2--;
                    }
                } else {
                    j14Var = j14Var3;
                }
                i3++;
                j14Var3 = j14Var;
            }
        }
        return spannableString;
    }

    public static int J1(TLRPC.Message message) {
        if (message == null) {
            return 0;
        }
        if ((message.flags & TLObject.FLAG_30) != 0) {
            return message.quick_reply_shortcut_id;
        }
        TLRPC.InputQuickReplyShortcut inputQuickReplyShortcut = message.quick_reply_shortcut;
        if (inputQuickReplyShortcut instanceof TLRPC.TL_inputQuickReplyShortcutId) {
            return ((TLRPC.TL_inputQuickReplyShortcutId) inputQuickReplyShortcut).shortcut_id;
        }
        return 0;
    }

    public static boolean J3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && documentAttribute.mask) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TLRPC.VideoSize K0(TLRPC.Document document) {
        if (document == null || document.video_thumbs.isEmpty()) {
            return null;
        }
        return document.video_thumbs.get(0);
    }

    public static String K1(TLRPC.Message message) {
        if (message == null) {
            return null;
        }
        TLRPC.InputQuickReplyShortcut inputQuickReplyShortcut = message.quick_reply_shortcut;
        if (inputQuickReplyShortcut instanceof TLRPC.TL_inputQuickReplyShortcut) {
            return ((TLRPC.TL_inputQuickReplyShortcut) inputQuickReplyShortcut).shortcut;
        }
        return null;
    }

    public static CharSequence K5(CharSequence charSequence, String str, TLObject tLObject) {
        CharSequence charSequence2;
        String str2;
        String str3;
        TLObject tLObject2;
        int indexOf = TextUtils.indexOf(charSequence, str);
        if (indexOf < 0) {
            return charSequence;
        }
        TLObject tLObject3 = null;
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            charSequence2 = muc.r(user).replace('\n', ' ');
            str2 = String.valueOf(user.id);
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            charSequence2 = chat.title.replace('\n', ' ');
            str2 = String.valueOf(-chat.id);
        } else if (tLObject instanceof TLRPC.TL_game) {
            charSequence2 = ((TLRPC.TL_game) tLObject).title.replace('\n', ' ');
            str2 = "game";
        } else {
            if (tLObject instanceof TLRPC.TL_chatInviteExported) {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                charSequence2 = tL_chatInviteExported.link.replace('\n', ' ');
                str3 = "invite";
                tLObject2 = tL_chatInviteExported;
            } else if (tLObject instanceof TLRPC.ForumTopic) {
                charSequence2 = lw4.j((TLRPC.ForumTopic) tLObject, null, null);
                str3 = "topic";
                tLObject2 = tLObject;
            } else {
                charSequence2 = "";
                str2 = "0";
            }
            String str4 = str3;
            tLObject3 = tLObject2;
            str2 = str4;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.replace(charSequence, new String[]{str}, new CharSequence[]{charSequence2}));
        erc ercVar = new erc(str2);
        ercVar.c = tLObject3;
        spannableStringBuilder.setSpan(ercVar, indexOf, charSequence2.length() + indexOf, 33);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder L(boolean z) {
        String str;
        int i;
        if (z) {
            str = "✅";
            i = R.drawable.iv_checkbox_on;
        } else {
            str = "☑️";
            i = R.drawable.iv_checkbox_off;
        }
        return a6(i, str);
    }

    public static TLRPC.Document L0(TLRPC.WebPage webPage, long j) {
        if (webPage.cached_page == null) {
            return null;
        }
        TLRPC.Document document = webPage.document;
        if (document != null && document.id == j) {
            return document;
        }
        for (int i = 0; i < webPage.cached_page.documents.size(); i++) {
            TLRPC.Document document2 = webPage.cached_page.documents.get(i);
            if (document2.id == j) {
                return document2;
            }
        }
        return null;
    }

    public static boolean L3(TLRPC.Message message, boolean z) {
        if (message == null || o1(message) == null || (o1(message) instanceof TLRPC.TL_messageMediaEmpty)) {
            return true;
        }
        return z && (o1(message) instanceof TLRPC.TL_messageMediaWebPage);
    }

    public static boolean M(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() >= 2 && charSequence.length() <= 20480) {
            int length = charSequence.length();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            char c = 0;
            while (i < length) {
                char charAt = charSequence.charAt(i);
                if (charAt >= '0' && charAt <= '9') {
                    i2++;
                    if (i2 >= 6) {
                        return true;
                    }
                    i3 = 0;
                    i4 = 0;
                } else if (charAt == ' ' || i2 <= 0) {
                    i2 = 0;
                }
                if ((charAt != '@' && charAt != '#' && charAt != '/' && charAt != '$') || i != 0) {
                    if (i != 0) {
                        int i5 = i - 1;
                        if (charSequence.charAt(i5) != ' ') {
                            if (charSequence.charAt(i5) == '\n') {
                            }
                        }
                    }
                    if (charAt == ':') {
                        if (i3 == 0) {
                            i3 = 1;
                        }
                        i3 = 0;
                    } else if (charAt != '/') {
                        if (charAt == '.') {
                            if (i4 == 0 && c != ' ') {
                                i4++;
                            }
                        } else if (charAt != ' ' && c == '.' && i4 == 1) {
                            return true;
                        }
                        i4 = 0;
                    } else {
                        if (i3 == 2) {
                            return true;
                        }
                        if (i3 == 1) {
                            i3++;
                        }
                        i3 = 0;
                    }
                    i++;
                    c = charAt;
                }
                return true;
            }
        }
        return false;
    }

    public static boolean M2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                return true;
            }
        }
        return false;
    }

    public static int[] N5(TLRPC.Message message) {
        int i;
        int i2;
        ArrayList<TLRPC.TL_transcriptionTimestamp> arrayList = message.transcription_timestamps;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        String str = message.message;
        int size = arrayList.size() << 2;
        int[] iArr = new int[size];
        int i3 = -1;
        int i4 = 0;
        int i5 = -1;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            TLRPC.TL_transcriptionTimestamp tL_transcriptionTimestamp = arrayList.get(i6);
            if (tL_transcriptionTimestamp != null && (i = tL_transcriptionTimestamp.offset) > i3 && i < str.length() && (i2 = tL_transcriptionTimestamp.time_ms) >= i5 && i2 >= 0) {
                int i7 = tL_transcriptionTimestamp.offset;
                while (i7 < str.length() && !Character.isWhitespace(str.charAt(i7))) {
                    i7++;
                }
                int i8 = tL_transcriptionTimestamp.offset;
                if (i7 != i8) {
                    if (i4 > 0) {
                        iArr[i4 - 1] = tL_transcriptionTimestamp.time_ms;
                        int i9 = i4 - 3;
                        if (iArr[i9] > i8) {
                            iArr[i9] = i8;
                        }
                    }
                    iArr[i4] = i8;
                    iArr[i4 + 1] = i7;
                    int i10 = i4 + 3;
                    int i11 = tL_transcriptionTimestamp.time_ms;
                    iArr[i4 + 2] = i11;
                    i4 += 4;
                    iArr[i10] = i11 + 600;
                    i5 = i11;
                    i3 = i8;
                }
            }
        }
        if (i4 == 0) {
            return null;
        }
        return i4 == size ? iArr : Arrays.copyOf(iArr, i4);
    }

    public static boolean O3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeAudio) {
                    return !r2.voice;
                }
            }
            if (!TextUtils.isEmpty(document.mime_type)) {
                String lowerCase = document.mime_type.toLowerCase();
                if (lowerCase.equals("audio/flac") || lowerCase.equals("audio/ogg") || lowerCase.equals("audio/opus") || lowerCase.equals("audio/x-opus+ogg") || (lowerCase.equals("application/octet-stream") && kj4.C(document).endsWith(".opus"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean P2(TLRPC.Document document, boolean z) {
        if (document != null && (("application/x-tgsticker".equals(document.mime_type) && !document.thumbs.isEmpty()) || "application/x-tgsdice".equals(document.mime_type))) {
            if (z) {
                return true;
            }
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                    return documentAttribute.stickerset instanceof TLRPC.TL_inputStickerSetShortName;
                }
                if (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean P3(TLRPC.Message message) {
        return o1(message) instanceof TLRPC.TL_messageMediaWebPage ? O3(o1(message).webpage.document) : o1(message) != null && O3(o1(message).document);
    }

    public static boolean P4(TLRPC.Document document) {
        int lastIndexOf;
        if (document != null) {
            String str = null;
            int i = 0;
            boolean z = false;
            int i2 = 0;
            int i3 = 0;
            boolean z2 = false;
            while (true) {
                if (i >= document.attributes.size()) {
                    if (str != null && (lastIndexOf = str.lastIndexOf(".")) >= 0) {
                        switch (str.substring(lastIndexOf + 1).toLowerCase().hashCode()) {
                            case -1535907675:
                            case -1422950858:
                            case -1253501876:
                            case -907685685:
                            case -788047292:
                            case -338481545:
                            case 3106:
                            case 3184:
                            case 3215:
                            case 3401:
                            case 3479:
                            case 3494:
                            case 3580:
                            case 3581:
                            case 3593:
                            case 3632:
                            case 3669:
                            case 3756:
                            case 3804:
                            case 96400:
                            case 96586:
                            case 96796:
                            case 96801:
                            case 96894:
                            case 97013:
                            case 97300:
                            case 97301:
                            case 97543:
                            case 98437:
                            case 98472:
                            case 98618:
                            case 98689:
                            case 98719:
                            case 98789:
                            case 98808:
                            case 98819:
                            case 99338:
                            case 99351:
                            case 99548:
                            case 99556:
                            case 99582:
                            case 99640:
                            case 99752:
                            case 100208:
                            case 100511:
                            case 100542:
                            case 100730:
                            case 100882:
                            case 100958:
                            case 101460:
                            case 101671:
                            case 101854:
                            case 102556:
                            case 102572:
                            case 103404:
                            case 103438:
                            case 103637:
                            case 103649:
                            case 104074:
                            case 104269:
                            case 104417:
                            case 104430:
                            case 104435:
                            case 104474:
                            case 104479:
                            case 104582:
                            case 104587:
                            case 104987:
                            case 105532:
                            case 105543:
                            case 105551:
                            case 106202:
                            case 106496:
                            case 107141:
                            case 107305:
                            case 107932:
                            case 107988:
                            case 107989:
                            case 108341:
                            case 108382:
                            case 108413:
                            case 108419:
                            case 108426:
                            case 108430:
                            case 108570:
                            case 109824:
                            case 109860:
                            case 110754:
                            case 110801:
                            case 110834:
                            case 110883:
                            case 110968:
                            case 110989:
                            case 111052:
                            case 111220:
                            case 111265:
                            case 111269:
                            case 111390:
                            case 111420:
                            case 111482:
                            case 111494:
                            case 112185:
                            case 112712:
                            case 112788:
                            case 112862:
                            case 113115:
                            case 113132:
                            case 113291:
                            case 113698:
                            case 113700:
                            case 113837:
                            case 113854:
                            case 114101:
                            case 114130:
                            case 114276:
                            case 114381:
                            case 114809:
                            case 114922:
                            case 114970:
                            case 115161:
                            case 115312:
                            case 115639:
                            case 116079:
                            case 116537:
                            case 116551:
                            case 116609:
                            case 117218:
                            case 117537:
                            case 117840:
                            case 117938:
                            case 118023:
                            case 118026:
                            case 118028:
                            case 118439:
                            case 118783:
                            case 118807:
                            case 118939:
                            case 120703:
                            case 3003834:
                            case 3016404:
                            case 3088960:
                            case 3213227:
                            case 3271912:
                            case 3358271:
                            case 3444044:
                            case 3446979:
                            case 3447940:
                            case 3524225:
                            case 3524692:
                            case 3526257:
                            case 3682393:
                            case 35379135:
                            case 114035747:
                                break;
                        }
                    }
                    if (z && (i2 > 1280 || i3 > 1280)) {
                        z = false;
                    }
                    if (hwa.y0 && !z2 && "video/x-matroska".equals(document.mime_type)) {
                        z2 = true;
                    }
                    if (!z2 || z) {
                        break;
                    }
                    return true;
                }
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    if (documentAttribute.round_message) {
                        break;
                    }
                    i2 = documentAttribute.w;
                    i3 = documentAttribute.h;
                    z2 = true;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) {
                    z = true;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeFilename) {
                    str = documentAttribute.file_name;
                }
                i++;
            }
        }
        return false;
    }

    public static TLRPC.TL_documentAttributeVideo Q1(TLRPC.Document document) {
        if (document != null && document.attributes != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && documentAttribute.round_message) {
                    return (TLRPC.TL_documentAttributeVideo) documentAttribute;
                }
            }
        }
        return null;
    }

    public static boolean Q2(TLRPC.Message message) {
        boolean B = gl3.B(message.dialog_id);
        if ((!B || message.stickerVerified == 1) && o1(message) != null) {
            if (P2(o1(message).document, !B || message.out)) {
                return true;
            }
        }
        return false;
    }

    public static boolean Q4(TLRPC.Message message) {
        TL_iv.RichMessage richMessage;
        if (message != null && (richMessage = message.rich_message) != null) {
            return P4(a0(TL_iv.pageBlockGroup.unwrap(richMessage.blocks), richMessage));
        }
        if (o1(message) == null || !S4(o1(message).document)) {
            return o1(message) instanceof TLRPC.TL_messageMediaWebPage ? P4(o1(message).webpage.document) : o1(message) != null && P4(o1(message).document);
        }
        return false;
    }

    public static void R(Spanned spanned, ArrayList arrayList) {
        String str;
        int i;
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        qh9[] qh9VarArr = (qh9[]) spanned.getSpans(0, spanned.length(), qh9.class);
        int i2 = 0;
        while (true) {
            if (i2 >= qh9VarArr.length) {
                break;
            }
            qh9 qh9Var = qh9VarArr[i2];
            qh9Var.a.b = false;
            int spanStart = spanned.getSpanStart(qh9Var);
            int spanEnd = spanned.getSpanEnd(qh9VarArr[i2]);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (qh9VarArr[i2].a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            i2++;
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            if (intValue >= 0 && intValue < spanned.length() && hashMap.containsKey(num)) {
                int intValue2 = ((Integer) hashMap.get(num)).intValue();
                if ((intValue2 & 17) != 0 && (intValue2 & 2) != 0 && spanned.charAt(intValue) != '\n' && (intValue - 1 <= 0 || spanned.charAt(i) != '\n')) {
                    it.remove();
                    hashMap.remove(num);
                }
            }
        }
        xn2[] xn2VarArr = (xn2[]) spanned.getSpans(0, spanned.length(), xn2.class);
        for (int i3 = 0; i3 < xn2VarArr.length; i3++) {
            int spanStart2 = spanned.getSpanStart(xn2VarArr[i3]);
            int spanEnd2 = spanned.getSpanEnd(xn2VarArr[i3]);
            treeSet.add(Integer.valueOf(spanStart2));
            hashMap.put(Integer.valueOf(spanStart2), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart2)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart2))).intValue() : 0) | 4));
            treeSet.add(Integer.valueOf(spanEnd2));
            hashMap.put(Integer.valueOf(spanEnd2), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd2)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd2))).intValue() : 0) | 8));
        }
        Iterator it2 = treeSet.iterator();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        int i7 = 0;
        while (it2.hasNext()) {
            Integer num2 = (Integer) it2.next();
            int intValue3 = num2.intValue();
            int intValue4 = ((Integer) hashMap.get(num2)).intValue();
            if (i6 != intValue3) {
                int i8 = intValue3 - 1;
                if (i8 >= 0 && i8 < spanned.length() && spanned.charAt(i8) == '\n') {
                    intValue3--;
                }
                int i9 = intValue3;
                if ((intValue4 & 8) == 0 || i5 >= xn2VarArr.length) {
                    str = null;
                } else {
                    str = xn2VarArr[i5].a;
                    i5++;
                }
                int i10 = i5;
                arrayList.add(new tg7(i6, i9, i4 > 0, i7 > 0, z, str));
                i6 = i9 + 1;
                if (i6 >= spanned.length() || spanned.charAt(i9) != '\n') {
                    i6 = i9;
                }
                i5 = i10;
            }
            if ((intValue4 & 2) != 0) {
                i4--;
            }
            if ((intValue4 & 1) != 0 || (intValue4 & 16) != 0) {
                i4++;
                z = (intValue4 & 16) != 0;
            }
            if ((intValue4 & 8) != 0) {
                i7--;
            }
            if ((intValue4 & 4) != 0) {
                i7++;
            }
        }
        if (i6 < spanned.length()) {
            arrayList.add(new tg7(i6, spanned.length(), i4 > 0, i7 > 0, z, null));
        }
    }

    public static boolean R3(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) {
                    z = true;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    i = documentAttribute.w;
                    i2 = documentAttribute.h;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static int S(int i) {
        return k3(i) ? i & (-1879048193) : i;
    }

    public static boolean S2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                return true;
            }
        }
        return false;
    }

    public static boolean S4(TLRPC.Document document) {
        return document != null && T4(document);
    }

    public static long T1(long j, TLRPC.Message message) {
        TLRPC.Peer peer;
        TLRPC.Peer peer2 = message.saved_peer_id;
        if (peer2 != null) {
            long j2 = peer2.chat_id;
            if (j2 == 0) {
                j2 = peer2.channel_id;
                if (j2 == 0) {
                    return peer2.user_id;
                }
            }
            return -j2;
        }
        if (message.from_id.user_id != j) {
            return 0L;
        }
        TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
        if (messageFwdHeader != null && (peer = messageFwdHeader.saved_from_peer) != null) {
            return gl3.n(peer);
        }
        if ((messageFwdHeader == null || messageFwdHeader.from_id == null) && messageFwdHeader != null) {
            return 2666000L;
        }
        return j;
    }

    public static boolean T2(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockTable) || (pageBlock instanceof TL_iv.pageBlockMath) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow);
    }

    public static boolean T4(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                    return "video/webm".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    public static void T5(int i, TLRPC.Message message) {
        message.unread = (i & 1) == 0;
        message.media_unread = (i & 2) == 0;
    }

    public static String U(TLRPC.Document document) {
        return V(document, "😀", null);
    }

    public static String U0(TLRPC.Message message) {
        TLRPC.PhotoSize x;
        if (o1(message) instanceof TLRPC.TL_messageMediaDocument) {
            return kj4.s(null, G0(message));
        }
        if (!(o1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
            return (!(o1(message) instanceof TLRPC.TL_messageMediaWebPage) || o1(message).webpage == null) ? "" : kj4.s(null, o1(message).webpage.document);
        }
        ArrayList<TLRPC.PhotoSize> arrayList = o1(message).photo.sizes;
        return (arrayList.size() <= 0 || (x = kj4.x(arrayList, cm.a1(false), false, null, false)) == null) ? "" : kj4.s(null, x);
    }

    public static String V(TLRPC.Document document, String str, Integer num) {
        if (document != null) {
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeSticker)) {
                    if (num != null) {
                        TLRPC.TL_messages_stickerSet n0 = l47.d0(num.intValue()).n0(documentAttribute.stickerset, true);
                        StringBuilder sb = new StringBuilder("");
                        if (n0 != null && n0.packs != null) {
                            for (int i2 = 0; i2 < n0.packs.size(); i2++) {
                                TLRPC.TL_stickerPack tL_stickerPack = n0.packs.get(i2);
                                if (tL_stickerPack.documents.contains(Long.valueOf(document.id))) {
                                    sb.append(tL_stickerPack.emoticon);
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(sb)) {
                            return sb.toString();
                        }
                    }
                    return documentAttribute.alt;
                }
            }
        }
        return str;
    }

    public static String V0(TLRPC.MessageMedia messageMedia) {
        TLRPC.WebPage webPage;
        TLRPC.PhotoSize x;
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            return kj4.s(null, messageMedia.document);
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
            return (!(messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (webPage = messageMedia.webpage) == null) ? "" : kj4.s(null, webPage.document);
        }
        ArrayList<TLRPC.PhotoSize> arrayList = messageMedia.photo.sizes;
        return (arrayList.size() <= 0 || (x = kj4.x(arrayList, cm.a1(false), false, null, false)) == null) ? "" : kj4.s(null, x);
    }

    public static boolean V2(int i, ug7 ug7Var) {
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        TLRPC.TodoList todoList;
        TLRPC.MessageMedia n1 = n1(ug7Var);
        if ((n1 instanceof TLRPC.TL_messageMediaToDo) && (todoList = (tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) n1).todo) != null && todoList.list != null) {
            for (int i2 = 0; i2 < tL_messageMediaToDo.completions.size(); i2++) {
                if (tL_messageMediaToDo.completions.get(i2).id == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean V4(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    return documentAttribute.voice;
                }
            }
        }
        return false;
    }

    public static TLRPC.Photo W(ArrayList arrayList, TL_iv.RichMessage richMessage) {
        if (arrayList != null && richMessage != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                    ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
                    long j = ((TL_iv.pageBlockPhoto) pageBlock).photo_id;
                    Typeface typeface = cm.a;
                    if (arrayList2 != null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            TLRPC.Photo photo = arrayList2.get(i2);
                            if (photo != null && photo.id == j) {
                                return photo;
                            }
                        }
                    }
                    return null;
                }
                if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    return W(((TL_iv.pageBlockCollage) pageBlock).items, richMessage);
                }
                if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    return W(((TL_iv.pageBlockSlideshow) pageBlock).items, richMessage);
                }
            }
        }
        return null;
    }

    public static boolean W3(TLRPC.Message message) {
        TLRPC.Photo photo;
        TL_iv.RichMessage richMessage;
        if (message != null && (richMessage = message.rich_message) != null) {
            return W(TL_iv.pageBlockGroup.unwrap(richMessage.blocks), richMessage) != null;
        }
        if (o1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return (o1(message).webpage.photo instanceof TLRPC.TL_photo) && !(o1(message).webpage.document instanceof TLRPC.TL_document);
        }
        TLRPC.MessageAction messageAction = message.action;
        return (messageAction == null || (photo = messageAction.photo) == null) ? o1(message) instanceof TLRPC.TL_messageMediaPhoto : photo instanceof TLRPC.TL_photo;
    }

    public static boolean W4(TLRPC.Message message) {
        return o1(message) instanceof TLRPC.TL_messageMediaWebPage ? V4(o1(message).webpage.document) : o1(message) != null && V4(o1(message).document);
    }

    public static TLRPC.PollAnswer X(ug7 ug7Var, byte[] bArr) {
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        TLRPC.Poll poll;
        TLRPC.MessageMedia n1 = n1(ug7Var);
        if ((n1 instanceof TLRPC.TL_messageMediaPoll) && (poll = (tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1).poll) != null && poll.answers != null) {
            for (int i = 0; i < tL_messageMediaPoll.poll.answers.size(); i++) {
                TLRPC.PollAnswer pollAnswer = tL_messageMediaPoll.poll.answers.get(i);
                if (Arrays.equals(pollAnswer.option, bArr)) {
                    return pollAnswer;
                }
            }
        }
        return null;
    }

    public static int Y(int i, String str, String str2) {
        if (str == null || str2 == null) {
            return -1;
        }
        if (i == -1) {
            return str.indexOf(str2);
        }
        if (str2.length() + i < str.length() && str.startsWith(str2, i)) {
            return i;
        }
        int indexOf = str.indexOf(str2, i);
        int lastIndexOf = str.lastIndexOf(str2, i);
        return (indexOf == -1 || (lastIndexOf != -1 && indexOf - i >= i - lastIndexOf)) ? lastIndexOf : indexOf;
    }

    public static boolean Y3(TLRPC.StickerSetCovered stickerSetCovered) {
        TLRPC.StickerSet stickerSet;
        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && !stickerSet.emojis) {
            return false;
        }
        ArrayList<TLRPC.Document> arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
        if (stickerSetCovered != null && arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (!r3(arrayList.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean Y5(TLRPC.Message message) {
        int i;
        if ((message == null || message.media == null || !((V4(G0(message)) || n4(message)) && message.media.ttl_seconds == Integer.MAX_VALUE)) && !(o1(message) instanceof TLRPC.TL_messageMediaPaidMedia)) {
            return message instanceof TLRPC.TL_message_secret ? ((o1(message) instanceof TLRPC.TL_messageMediaPhoto) || Q4(message)) && (i = message.ttl) > 0 && i <= 60 : ((o1(message) instanceof TLRPC.TL_messageMediaPhoto) || (o1(message) instanceof TLRPC.TL_messageMediaDocument)) && o1(message).ttl_seconds != 0;
        }
        return true;
    }

    public static TLRPC.TodoItem Z(int i, ug7 ug7Var) {
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        TLRPC.TodoList todoList;
        TLRPC.MessageMedia n1 = n1(ug7Var);
        if ((n1 instanceof TLRPC.TL_messageMediaToDo) && (todoList = (tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) n1).todo) != null && todoList.list != null) {
            for (int i2 = 0; i2 < tL_messageMediaToDo.todo.list.size(); i2++) {
                TLRPC.TodoItem todoItem = tL_messageMediaToDo.todo.list.get(i2);
                if (todoItem.id == i) {
                    return todoItem;
                }
            }
        }
        return null;
    }

    public static boolean Z3(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.StickerSet stickerSet;
        if ((tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) && tL_messages_stickerSet != null && tL_messages_stickerSet.documents != null) {
            for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                if (!r3(tL_messages_stickerSet.documents.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean Z4(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        TLRPC.PollResults pollResults;
        if (tL_messageMediaPoll != null && (pollResults = tL_messageMediaPoll.results) != null && !pollResults.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).voters > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void a(Spannable spannable, ArrayList arrayList, boolean z) {
        b(spannable, arrayList, z, false, false, false, 0);
    }

    public static TLRPC.Document a0(ArrayList arrayList, TL_iv.RichMessage richMessage) {
        if (arrayList != null && richMessage != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return cm.a0(((TL_iv.pageBlockVideo) pageBlock).video_id, richMessage.documents);
                }
                if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    return a0(((TL_iv.pageBlockCollage) pageBlock).items, richMessage);
                }
                if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    return a0(((TL_iv.pageBlockSlideshow) pageBlock).items, richMessage);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CharSequence a2(TLRPC.ChatReactions chatReactions) {
        String str;
        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
            return on6.M0(2131754276, null);
        }
        if (!(chatReactions instanceof TLRPC.TL_chatReactionsSome)) {
            return on6.M0(2131747785, null);
        }
        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < tL_chatReactionsSome.reactions.size(); i++) {
            if (i != 0) {
                spannableStringBuilder.append((CharSequence) " ");
            }
            TLRPC.Reaction reaction = tL_chatReactionsSome.reactions.get(i);
            if (reaction instanceof TLRPC.TL_reactionEmoji) {
                str = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            } else if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d");
                spannableStringBuilder2.setSpan(new cn(((TLRPC.TL_reactionCustomEmoji) reaction).document_id, (Paint.FontMetricsInt) null), 0, 1, 0);
                str = spannableStringBuilder2;
            } else {
                str = "";
            }
            spannableStringBuilder.append(m14.m(str, null, false, null, 0));
        }
        return spannableStringBuilder;
    }

    public static boolean a3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeHasStickers) {
                    return true;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder a6(int i, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new mq2(i, 0), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    /* JADX WARN: Code restructure failed: missing block: B:166:0x01bc, code lost:
    
        if (r8.contains("domain=telegrampassport") == false) goto L145;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b(CharSequence charSequence, ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        int i2;
        CharSequence charSequence2;
        Spannable spannable;
        byte b;
        int i3;
        String str;
        int i4;
        boolean z5;
        int i5;
        int i6;
        String str2;
        int i7;
        if (!(charSequence instanceof Spannable)) {
            return false;
        }
        CharSequence a = hw4.a(charSequence, false);
        Spannable spannable2 = (Spannable) a;
        URLSpan[] uRLSpanArr = (URLSpan[]) spannable2.getSpans(0, a.length(), URLSpan.class);
        boolean z6 = uRLSpanArr != null && uRLSpanArr.length > 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            byte b2 = z3 ? (byte) 2 : z ? (byte) 1 : (byte) 0;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(arrayList);
            Collections.sort(arrayList3, new al6((byte) 12));
            int size = arrayList3.size();
            int i8 = 0;
            while (i8 < size) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList3.get(i8);
                if (messageEntity.length > 0 && (i6 = messageEntity.offset) >= 0 && i6 < a.length()) {
                    if (messageEntity.offset + messageEntity.length > a.length()) {
                        messageEntity.length = a.length() - messageEntity.offset;
                    }
                    if ((!z4 || (messageEntity instanceof TLRPC.TL_messageEntityBold) || (messageEntity instanceof TLRPC.TL_messageEntityItalic) || (messageEntity instanceof TLRPC.TL_messageEntityStrike) || (messageEntity instanceof TLRPC.TL_messageEntityUnderline) || (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) || (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) || (messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityPre) || (messageEntity instanceof TLRPC.TL_messageEntityMentionName) || (messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) || (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) || (messageEntity instanceof TLRPC.TL_messageEntityDiffInsert) || (messageEntity instanceof TLRPC.TL_messageEntityDiffReplace) || (messageEntity instanceof TLRPC.TL_messageEntityDiffDelete)) && uRLSpanArr != null && uRLSpanArr.length > 0) {
                        for (int i9 = 0; i9 < uRLSpanArr.length; i9++) {
                            URLSpan uRLSpan = uRLSpanArr[i9];
                            if (uRLSpan != null) {
                                int spanStart = spannable2.getSpanStart(uRLSpan);
                                int spanEnd = spannable2.getSpanEnd(uRLSpanArr[i9]);
                                int i10 = messageEntity.offset;
                                if ((i10 <= spanStart && messageEntity.length + i10 >= spanStart) || (i10 <= spanEnd && i10 + messageEntity.length >= spanEnd)) {
                                    spannable2.removeSpan(uRLSpanArr[i9]);
                                    uRLSpanArr[i9] = null;
                                }
                            }
                        }
                    }
                    if ((i != 1 || (messageEntity instanceof TLRPC.TL_messageEntityHashtag)) && !(messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) && !(messageEntity instanceof TLRPC.TL_messageEntityBlockquote) && !(messageEntity instanceof TLRPC.TL_messageEntityPre) && !(messageEntity instanceof TLRPC.TL_messageEntityDiffReplace)) {
                        a5c a5cVar = new a5c();
                        int i11 = messageEntity.offset;
                        a5cVar.b = i11;
                        a5cVar.c = i11 + messageEntity.length;
                        if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                            a5cVar.a = 256;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                            a5cVar.a = 8;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityDiffDelete) {
                            a5cVar.a = TLObject.FLAG_13;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                            a5cVar.a = 16;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                            a5cVar.a = 1;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                            a5cVar.a = 2;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            a5cVar.a = 4;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityDiffInsert) {
                            a5cVar.a = TLObject.FLAG_12;
                        } else {
                            if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                                if (z2) {
                                    a5cVar.a = 64;
                                    a5cVar.d = messageEntity;
                                }
                            } else if (messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                if (z2) {
                                    a5cVar.a = 64;
                                    a5cVar.d = messageEntity;
                                }
                            } else if (!z4 || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate)) {
                                if (((messageEntity instanceof TLRPC.TL_messageEntityUrl) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl)) && (str2 = messageEntity.url) != null) {
                                    try {
                                        String lowerCase = str2.toLowerCase();
                                        if (!lowerCase.startsWith("tg:passport")) {
                                            if (!lowerCase.startsWith("tg://passport")) {
                                                if (!lowerCase.startsWith("tg:secureid")) {
                                                    if (lowerCase.contains("resolve")) {
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                    }
                                }
                                if (!(messageEntity instanceof TLRPC.TL_messageEntityMention) || z2) {
                                    a5cVar.a = 128;
                                    a5cVar.d = messageEntity;
                                    if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                        a5cVar.a = 1152;
                                    }
                                }
                            }
                            i8++;
                            size = i5;
                        }
                        int size2 = arrayList2.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            a5c a5cVar2 = (a5c) arrayList2.get(i12);
                            if ((a5cVar2.a & 256) == 0 || a5cVar.b < a5cVar2.b || a5cVar.c > a5cVar2.c) {
                                int i13 = a5cVar.b;
                                int i14 = a5cVar2.b;
                                if (i13 > i14) {
                                    int i15 = a5cVar2.c;
                                    if (i13 < i15) {
                                        if (a5cVar.c < i15) {
                                            a5c a5cVar3 = new a5c(a5cVar);
                                            a5cVar3.c(a5cVar2);
                                            arrayList2.add(i12 + 1, a5cVar3);
                                            a5c a5cVar4 = new a5c(a5cVar2);
                                            a5cVar4.b = a5cVar.c;
                                            i12 += 2;
                                            size2 += 2;
                                            arrayList2.add(i12, a5cVar4);
                                        } else {
                                            a5c a5cVar5 = new a5c(a5cVar);
                                            a5cVar5.c(a5cVar2);
                                            a5cVar5.c = a5cVar2.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, a5cVar5);
                                        }
                                        int i16 = a5cVar.b;
                                        a5cVar.b = a5cVar2.c;
                                        a5cVar2.c = i16;
                                    }
                                } else {
                                    int i17 = a5cVar.c;
                                    if (i14 < i17) {
                                        i7 = size;
                                        int i18 = a5cVar2.c;
                                        if (i17 == i18) {
                                            a5cVar2.c(a5cVar);
                                        } else if (i17 < i18) {
                                            a5c a5cVar6 = new a5c(a5cVar2);
                                            a5cVar6.c(a5cVar);
                                            a5cVar6.c = a5cVar.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, a5cVar6);
                                            a5cVar2.b = a5cVar.c;
                                        } else {
                                            a5c a5cVar7 = new a5c(a5cVar);
                                            a5cVar7.b = a5cVar2.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, a5cVar7);
                                            a5cVar2.c(a5cVar);
                                        }
                                        a5cVar.c = i14;
                                        i12++;
                                        size = i7;
                                    }
                                }
                            }
                            i7 = size;
                            i12++;
                            size = i7;
                        }
                        i5 = size;
                        if (a5cVar.b < a5cVar.c) {
                            arrayList2.add(a5cVar);
                        }
                        i8++;
                        size = i5;
                    }
                }
                i5 = size;
                i8++;
                size = i5;
            }
            int min = Math.min(1000, arrayList2.size());
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < min) {
                a5c a5cVar8 = (a5c) arrayList2.get(i19);
                int i22 = a5cVar8.b;
                if (i22 >= 0 && i22 < (i3 = a5cVar8.c) && i3 <= a.length() && (i != 1 || (a5cVar8.d instanceof TLRPC.TL_messageEntityHashtag))) {
                    TLRPC.MessageEntity messageEntity2 = a5cVar8.d;
                    if (messageEntity2 != null) {
                        int i23 = messageEntity2.offset;
                        str = TextUtils.substring(a, i23, messageEntity2.length + i23);
                    } else {
                        str = null;
                    }
                    TLRPC.MessageEntity messageEntity3 = a5cVar8.d;
                    if (!(messageEntity3 instanceof TLRPC.TL_messageEntityBotCommand)) {
                        if ((messageEntity3 instanceof TLRPC.TL_messageEntityHashtag) || (messageEntity3 instanceof TLRPC.TL_messageEntityMention)) {
                            charSequence2 = a;
                            spannable = spannable2;
                            b = b2;
                            i4 = v18.Y3;
                        } else if (messageEntity3 instanceof TLRPC.TL_messageEntityCashtag) {
                            charSequence2 = a;
                            spannable = spannable2;
                            i4 = 250;
                            b = b2;
                        } else if (!(messageEntity3 instanceof TLRPC.TL_messageEntityEmail)) {
                            charSequence2 = a;
                            if (messageEntity3 instanceof TLRPC.TL_messageEntityUrl) {
                                if (i20 < 250) {
                                    i20++;
                                    if (!str.toLowerCase().contains("://")) {
                                        boolean z7 = nx0.U0;
                                        str = (nx0.n(Uri.parse(str)) ? "tonsite://" : "http://").concat(str);
                                    }
                                    String replaceAll = str.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                                    if (l21.l(replaceAll)) {
                                        spannable = spannable2;
                                        b = b2;
                                        z6 = true;
                                        i19++;
                                        spannable2 = spannable;
                                        b2 = b;
                                        a = charSequence2;
                                    } else {
                                        spannable2.setSpan(new brc(replaceAll, a5cVar8), a5cVar8.b, a5cVar8.c, 33);
                                        spannable = spannable2;
                                        b = b2;
                                        z5 = false;
                                        z6 = true;
                                    }
                                }
                                spannable = spannable2;
                                b = b2;
                                i19++;
                                spannable2 = spannable;
                                b2 = b;
                                a = charSequence2;
                            } else if (messageEntity3 instanceof TLRPC.TL_messageEntityFormattedDate) {
                                if (i20 < 250) {
                                    i20++;
                                    spannable2.setSpan(new hw4(str, a5cVar8, (TLRPC.TL_messageEntityFormattedDate) a5cVar8.d), a5cVar8.b, a5cVar8.c, 33);
                                    spannable = spannable2;
                                    b = b2;
                                    z5 = false;
                                }
                                spannable = spannable2;
                                b = b2;
                                i19++;
                                spannable2 = spannable;
                                b2 = b;
                                a = charSequence2;
                            } else {
                                if (messageEntity3 instanceof TLRPC.TL_messageEntityTonAddress) {
                                    spannable2.setSpan(new drc(y40.i("tonaddress:", str), a5cVar8), a5cVar8.b, a5cVar8.c, 33);
                                } else if (messageEntity3 instanceof TLRPC.TL_messageEntityBankCard) {
                                    spannable2.setSpan(new drc(y40.i("card:", str), a5cVar8), a5cVar8.b, a5cVar8.c, 33);
                                } else if (messageEntity3 instanceof TLRPC.TL_messageEntityPhone) {
                                    String i24 = om8.i(str, false);
                                    if (str.startsWith("+")) {
                                        i24 = y40.i("+", i24);
                                    }
                                    spannable2.setSpan(new drc(y40.i("tel:", i24), a5cVar8), a5cVar8.b, a5cVar8.c, 33);
                                } else {
                                    if (messageEntity3 instanceof TLRPC.TL_messageEntityTextUrl) {
                                        if (i20 < 250) {
                                            i20++;
                                            String str3 = messageEntity3.url;
                                            if (str3 != null) {
                                                str3 = str3.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                                            }
                                            if (!l21.l(str3)) {
                                                spannable2.setSpan(new frc(str3, a5cVar8), a5cVar8.b, a5cVar8.c, 33);
                                            }
                                        }
                                        spannable = spannable2;
                                        b = b2;
                                        i19++;
                                        spannable2 = spannable;
                                        b2 = b;
                                        a = charSequence2;
                                    } else if (messageEntity3 instanceof TLRPC.TL_messageEntityMentionName) {
                                        spannable2.setSpan(new grc(String.valueOf(((TLRPC.TL_messageEntityMentionName) a5cVar8.d).user_id), b2, a5cVar8), a5cVar8.b, a5cVar8.c, 33);
                                    } else if (messageEntity3 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                        spannable2.setSpan(new grc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) a5cVar8.d).user_id.user_id), b2, a5cVar8), a5cVar8.b, a5cVar8.c, 33);
                                    } else if ((a5cVar8.a & 4) != 0) {
                                        Spannable spannable3 = spannable2;
                                        byte b3 = b2;
                                        spannable = spannable3;
                                        b = b3;
                                        spannable.setSpan(new crc(spannable3, a5cVar8.b, a5cVar8.c, b3, a5cVar8), a5cVar8.b, a5cVar8.c, 33);
                                        z5 = false;
                                    } else {
                                        spannable = spannable2;
                                        b = b2;
                                        spannable.setSpan(new b5c(a5cVar8, 0), a5cVar8.b, a5cVar8.c, 33);
                                        z5 = true;
                                    }
                                    spannable = spannable2;
                                    b = b2;
                                    z5 = false;
                                }
                                spannable = spannable2;
                                b = b2;
                                z5 = false;
                                z6 = true;
                            }
                        } else if (i20 < 250) {
                            i20++;
                            spannable2.setSpan(new frc(y40.i("mailto:", str), a5cVar8), a5cVar8.b, a5cVar8.c, 33);
                            charSequence2 = a;
                            spannable = spannable2;
                            b = b2;
                            z5 = false;
                        }
                        if (i20 < i4) {
                            i20++;
                            spannable.setSpan(new drc(str, a5cVar8), a5cVar8.b, a5cVar8.c, 33);
                            z5 = false;
                        } else {
                            i19++;
                            spannable2 = spannable;
                            b2 = b;
                            a = charSequence2;
                        }
                    } else if (i20 < 250) {
                        i20++;
                        spannable2.setSpan(new arc(str, b2, a5cVar8), a5cVar8.b, a5cVar8.c, 33);
                        charSequence2 = a;
                        spannable = spannable2;
                        b = b2;
                        z5 = false;
                    }
                    if (!z5 && (a5cVar8.a & 256) != 0 && i21 < 100) {
                        i21++;
                        spannable.setSpan(new b5c(a5cVar8, 0), a5cVar8.b, a5cVar8.c, 33);
                    }
                    i19++;
                    spannable2 = spannable;
                    b2 = b;
                    a = charSequence2;
                }
                charSequence2 = a;
                spannable = spannable2;
                b = b2;
                i19++;
                spannable2 = spannable;
                b2 = b;
                a = charSequence2;
            }
            CharSequence charSequence3 = a;
            Spannable spannable4 = spannable2;
            int i25 = 0;
            int size3 = arrayList3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                TLRPC.MessageEntity messageEntity4 = (TLRPC.MessageEntity) arrayList3.get(i26);
                if (messageEntity4.length > 0 && (i2 = messageEntity4.offset) >= 0 && i2 < charSequence3.length()) {
                    if (messageEntity4.offset + messageEntity4.length > charSequence3.length()) {
                        messageEntity4.length = charSequence3.length() - messageEntity4.offset;
                    }
                    if (messageEntity4 instanceof TLRPC.TL_messageEntityBlockquote) {
                        int i27 = messageEntity4.offset;
                        rh9.d(spannable4, i27, messageEntity4.length + i27, messageEntity4.collapsed);
                    } else if (messageEntity4 instanceof TLRPC.TL_messageEntityPre) {
                        if (i25 < 50) {
                            i25++;
                            int i28 = messageEntity4.offset;
                            int i29 = messageEntity4.length + i28;
                            spannable4.setSpan(new xn2(messageEntity4.language, spannable4.subSequence(i28, i29).toString(), true), i28, i29, 33);
                        }
                    } else if (messageEntity4 instanceof TLRPC.TL_messageEntityDiffReplace) {
                        int i30 = messageEntity4.offset;
                        spannable4.setSpan(new l7b(), i30, messageEntity4.length + i30, 33);
                    }
                }
            }
        }
        return z6;
    }

    public static void b0(ArrayList arrayList, long j) {
        if (arrayList == null || arrayList.isEmpty() || j == 0) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            if (message instanceof TLRPC.TL_messageEmpty) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                message.peer_id = tL_peerChannel;
                tL_peerChannel.channel_id = j;
            }
        }
    }

    public static long b1(TLRPC.Message message) {
        return C1(message.from_id);
    }

    public static boolean b3(TLRPC.Document document) {
        if (document != null && !document.thumbs.isEmpty()) {
            int size = document.thumbs.size();
            for (int i = 0; i < size; i++) {
                TLRPC.PhotoSize photoSize = document.thumbs.get(i);
                if (photoSize != null && !(photoSize instanceof TLRPC.TL_photoSizeEmpty) && (!(photoSize.location instanceof TLRPC.TL_fileLocationUnavailable) || photoSize.bytes != null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b4(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b5(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        TLRPC.PollResults pollResults;
        if (tL_messageMediaPoll != null && (pollResults = tL_messageMediaPoll.results) != null && !pollResults.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void c0(TL_iv.PageBlock pageBlock, int i, SpannableStringBuilder spannableStringBuilder, TL_iv.RichMessage richMessage) {
        if ((pageBlock instanceof TL_iv.pageBlockTitle) || (pageBlock instanceof TL_iv.pageBlockHeader) || (pageBlock instanceof TL_iv.pageBlockSubheader) || (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote)) {
            f0(pageBlock.text, i, spannableStringBuilder, 1);
            return;
        }
        int i2 = 0;
        if ((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockFooter) || (pageBlock instanceof TL_iv.pageBlockKicker)) {
            f0(pageBlock.text, i, spannableStringBuilder, 0);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
            TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
            while (i2 < pageblockblockquoteblocks.blocks.size()) {
                if (i2 > 0) {
                    spannableStringBuilder.append("  ");
                }
                c0(pageblockblockquoteblocks.blocks.get(i2), i, spannableStringBuilder, richMessage);
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append("…");
                    return;
                }
                i2++;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            f0(((TL_iv.pageBlockDetails) pageBlock).title, i, spannableStringBuilder, 0);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockAuthorDate) {
            f0(((TL_iv.pageBlockAuthorDate) pageBlock).author, i, spannableStringBuilder, 0);
            return;
        }
        TLRPC.Document document = null;
        if (pageBlock instanceof TL_iv.pageBlockMath) {
            spannableStringBuilder.append((CharSequence) a6(R.drawable.iv_formula, "fx")).append(" ").append((CharSequence) on6.M0(2131754859, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockMap) {
            spannableStringBuilder.append((CharSequence) on6.M0(2131748372, null));
            TL_iv.PageCaption pageCaption = pageBlock.caption;
            if (pageCaption == null || (pageCaption.text instanceof TL_iv.textEmpty)) {
                return;
            }
            spannableStringBuilder.append("  ");
            f0(pageBlock.caption.text, i, spannableStringBuilder, 0);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
            f0(pageBlock.text, i, spannableStringBuilder, 4);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockList) {
            TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
            for (int i3 = 0; i3 < pageblocklist.items.size(); i3++) {
                if (i3 > 0) {
                    spannableStringBuilder.append("  ");
                }
                TL_iv.PageListItem pageListItem = pageblocklist.items.get(i3);
                if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                    TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                    if (tL_pageListItemText.checkbox) {
                        spannableStringBuilder.append((CharSequence) L(tL_pageListItemText.checked)).append(" ");
                    } else {
                        spannableStringBuilder.append("• ");
                    }
                    f0(tL_pageListItemText.text, i, spannableStringBuilder, 0);
                } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                    TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = (TL_iv.TL_pageListItemBlocks) pageListItem;
                    if (tL_pageListItemBlocks.checkbox) {
                        spannableStringBuilder.append((CharSequence) L(tL_pageListItemBlocks.checked)).append(" ");
                    } else {
                        spannableStringBuilder.append("• ");
                    }
                    for (int i4 = 0; i4 < tL_pageListItemBlocks.blocks.size(); i4++) {
                        if (i4 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        c0(tL_pageListItemBlocks.blocks.get(i4), i, spannableStringBuilder, richMessage);
                        if (spannableStringBuilder.length() >= i) {
                            spannableStringBuilder.delete(i, spannableStringBuilder.length());
                            spannableStringBuilder.append("…");
                            return;
                        }
                    }
                }
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append("…");
                    return;
                }
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
            TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
            for (int i5 = 0; i5 < pageblockorderedlist.items.size(); i5++) {
                if (i5 > 0) {
                    spannableStringBuilder.append("  ");
                }
                TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i5);
                if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemText) {
                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = (TL_iv.TL_pageListOrderedItemText) pageListOrderedItem;
                    spannableStringBuilder.append((CharSequence) tL_pageListOrderedItemText.num);
                    spannableStringBuilder.append(". ");
                    if (tL_pageListOrderedItemText.checkbox) {
                        spannableStringBuilder.append((CharSequence) L(tL_pageListOrderedItemText.checked)).append(" ");
                    }
                    f0(tL_pageListOrderedItemText.text, i, spannableStringBuilder, 0);
                } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = (TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem;
                    spannableStringBuilder.append((CharSequence) tL_pageListOrderedItemBlocks.num);
                    spannableStringBuilder.append(". ");
                    if (tL_pageListOrderedItemBlocks.checkbox) {
                        spannableStringBuilder.append((CharSequence) L(tL_pageListOrderedItemBlocks.checked)).append(" ");
                    }
                    for (int i6 = 0; i6 < tL_pageListOrderedItemBlocks.blocks.size(); i6++) {
                        if (i6 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        c0(tL_pageListOrderedItemBlocks.blocks.get(i6), i, spannableStringBuilder, richMessage);
                        if (spannableStringBuilder.length() >= i) {
                            spannableStringBuilder.delete(i, spannableStringBuilder.length());
                            spannableStringBuilder.append("…");
                            return;
                        }
                    }
                }
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append("…");
                    return;
                }
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            spannableStringBuilder.append((CharSequence) a6(R.drawable.iv_preview_table, "⊞")).append(" ");
            TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
            if (richText == null || (richText instanceof TL_iv.textEmpty)) {
                spannableStringBuilder.append((CharSequence) on6.M0(2131754850, null));
                return;
            } else {
                f0(richText, i, spannableStringBuilder, 0);
                return;
            }
        }
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
            while (true) {
                if (i2 >= richMessage.documents.size()) {
                    break;
                }
                if (richMessage.documents.get(i2).id == pageblockaudio.audio_id) {
                    document = richMessage.documents.get(i2);
                    break;
                }
                i2++;
            }
            if (document != null) {
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) cm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes);
                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = (TLRPC.TL_documentAttributeFilename) cm.W(TLRPC.TL_documentAttributeFilename.class, document.attributes);
                if (tL_documentAttributeAudio == null) {
                    if (tL_documentAttributeFilename == null || tL_documentAttributeFilename.file_name == null) {
                        return;
                    }
                    spannableStringBuilder.append((CharSequence) a6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) tL_documentAttributeFilename.file_name);
                    return;
                }
                if (!TextUtils.isEmpty(tL_documentAttributeAudio.title) && !TextUtils.isEmpty(tL_documentAttributeAudio.performer)) {
                    spannableStringBuilder.append((CharSequence) a6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.performer).append(" – ").append((CharSequence) tL_documentAttributeAudio.title);
                    return;
                }
                if (!TextUtils.isEmpty(tL_documentAttributeAudio.title)) {
                    spannableStringBuilder.append((CharSequence) a6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.title);
                    return;
                } else {
                    if (tL_documentAttributeFilename == null || tL_documentAttributeFilename.file_name == null) {
                        return;
                    }
                    spannableStringBuilder.append((CharSequence) a6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) tL_documentAttributeFilename.file_name);
                    return;
                }
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document a0 = cm.a0(((TL_iv.pageBlockDocument) pageBlock).document_id, richMessage.documents);
            if (a0 != null) {
                String C = kj4.C(a0);
                SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) a6(R.drawable.msg_filled_data_files, "📎")).append(" ");
                if (TextUtils.isEmpty(C)) {
                    C = on6.M0(2131753960, null);
                }
                append.append((CharSequence) C);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockCover) {
            c0(((TL_iv.pageBlockCover) pageBlock).cover, i, spannableStringBuilder, richMessage);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            spannableStringBuilder.append((CharSequence) on6.M0(2131753933, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            spannableStringBuilder.append((CharSequence) on6.M0(2131753918, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            spannableStringBuilder.append((CharSequence) on6.M0(2131754891, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            spannableStringBuilder.append((CharSequence) on6.M0(2131754851, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
            spannableStringBuilder.append((CharSequence) on6.M0(2131743355, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
            TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
            for (int i7 = 0; i7 < pageblockbuttonrow.buttons.size(); i7++) {
                if (i7 > 0) {
                    spannableStringBuilder.append("  ");
                }
                f0(pageblockbuttonrow.buttons.get(i7).text, i, spannableStringBuilder, 0);
            }
        }
    }

    public static long c2(int i, TLRPC.Message message, int i2) {
        long e2 = e2(i, message, dfe.a(i2, 1), dfe.a(i2, 4));
        if (e2 == 0 && dfe.a(i2, 8)) {
            return -1L;
        }
        return e2;
    }

    public static void d(CharSequence charSequence, boolean z) {
        e(z, charSequence, true, false, false);
    }

    public static SpannableStringBuilder d0(TL_iv.RichMessage richMessage) {
        return e0(richMessage, 1024);
    }

    public static long d2(int i, TLRPC.Message message, boolean z) {
        return e2(i, message, z, false);
    }

    public static void e(boolean z, CharSequence charSequence, boolean z2, boolean z3, boolean z4) {
        if ((charSequence instanceof Spannable) && M(charSequence)) {
            try {
                cm.c((Spannable) charSequence, 1, z4, false);
            } catch (Exception e) {
                pj4.g(e, true);
            }
            h(z, charSequence, z2, 0, 0, z3);
        }
    }

    public static SpannableStringBuilder e0(TL_iv.RichMessage richMessage, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (richMessage != null) {
            ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(richMessage.blocks);
            for (int i2 = 0; i2 < unwrap.size(); i2++) {
                TL_iv.PageBlock pageBlock = unwrap.get(i2);
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) "  ");
                }
                c0(pageBlock, i, spannableStringBuilder, richMessage);
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append((CharSequence) "…");
                    return spannableStringBuilder;
                }
            }
        }
        return spannableStringBuilder;
    }

    public static long e2(int i, TLRPC.Message message, boolean z, boolean z2) {
        int i2;
        long e = ztc.h(i).e();
        if (z2) {
            return v1(message);
        }
        if ((message.flags & TLObject.FLAG_30) != 0 && gl3.n(message.peer_id) == e) {
            i2 = message.quick_reply_shortcut_id;
        } else {
            if (!z && i >= 0 && gl3.n(message.peer_id) == e) {
                return T1(e, message);
            }
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionTopicCreate) {
                i2 = message.id;
            } else {
                TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                if (messageReplyHeader == null || !messageReplyHeader.forum_topic) {
                    return z ? 1L : 0L;
                }
                if (!(message instanceof TLRPC.TL_messageService) || (messageAction instanceof TLRPC.TL_messageActionPinMessage)) {
                    i2 = messageReplyHeader.reply_to_top_id;
                    if (i2 == 0) {
                        i2 = messageReplyHeader.reply_to_msg_id;
                    }
                } else {
                    i2 = messageReplyHeader.reply_to_msg_id;
                    if (i2 == 0) {
                        i2 = messageReplyHeader.reply_to_top_id;
                    }
                }
            }
        }
        return i2;
    }

    public static void f0(TL_iv.RichText richText, int i, SpannableStringBuilder spannableStringBuilder, int i2) {
        if (richText != null) {
            int length = spannableStringBuilder.length();
            if (richText instanceof TL_iv.textPlain) {
                spannableStringBuilder.append((CharSequence) ((TL_iv.textPlain) richText).text);
            } else if (richText instanceof TL_iv.textButton) {
                f0(richText.text, i, spannableStringBuilder, i2);
            } else if (richText instanceof TL_iv.textBold) {
                f0(richText.text, i, spannableStringBuilder, i2 | 1);
            } else if (richText instanceof TL_iv.textItalic) {
                f0(richText.text, i, spannableStringBuilder, i2 | 2);
            } else if (richText instanceof TL_iv.textUnderline) {
                f0(richText.text, i, spannableStringBuilder, i2 | 16);
            } else if (richText instanceof TL_iv.textStrike) {
                f0(richText.text, i, spannableStringBuilder, i2 | 8);
            } else if (richText instanceof TL_iv.textFixed) {
                f0(richText.text, i, spannableStringBuilder, i2 | 4);
            } else if (richText instanceof TL_iv.textSpoiler) {
                f0(richText.text, i, spannableStringBuilder, i2 | 256);
            } else if (richText instanceof TL_iv.textUrl) {
                f0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    a5c a5cVar = new a5c();
                    a5cVar.a = i2;
                    spannableStringBuilder.setSpan(new brc(richText.url, a5cVar), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textEmail) {
                f0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    a5c a5cVar2 = new a5c();
                    a5cVar2.a = i2;
                    spannableStringBuilder.setSpan(new frc("mailto:" + richText.email, a5cVar2), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textMath) {
                spannableStringBuilder.append((CharSequence) a6(R.drawable.iv_formula, "fx")).append(" ").append((CharSequence) on6.M0(2131754859, null));
            } else if (richText instanceof TL_iv.textPhone) {
                f0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i3 = om8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i3 = y40.i("+", i3);
                    }
                    a5c a5cVar3 = new a5c();
                    a5cVar3.a = i2;
                    spannableStringBuilder.setSpan(new drc(y40.i("tel:", i3), a5cVar3), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textConcat) {
                ArrayList<TL_iv.RichText> arrayList = ((TL_iv.textConcat) richText).texts;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    TL_iv.RichText richText2 = arrayList.get(i4);
                    i4++;
                    f0(richText2, i, spannableStringBuilder, i2);
                    if (spannableStringBuilder.length() >= i) {
                        spannableStringBuilder.delete(i, spannableStringBuilder.length());
                        spannableStringBuilder.append("…");
                        return;
                    }
                }
            }
            if (spannableStringBuilder.length() <= length || i2 == 0) {
                return;
            }
            a5c a5cVar4 = new a5c();
            a5cVar4.a = i2;
            spannableStringBuilder.setSpan(new b5c(a5cVar4, 0), length, spannableStringBuilder.length(), 33);
        }
    }

    public static int f2(TLRPC.Message message) {
        int i = !message.unread ? 1 : 0;
        return !message.media_unread ? i | 2 : i;
    }

    public static boolean f4(TLRPC.Message message) {
        if (message != null) {
            return ((message.flags & TLObject.FLAG_30) == 0 && message.quick_reply_shortcut == null) ? false : true;
        }
        return false;
    }

    public static void g(int i, TLRPC.MessageReactions messageReactions, int i2, long j, boolean z) {
        TLRPC.MessageReactor messageReactor = null;
        TLRPC.ReactionCount reactionCount = null;
        for (int i3 = 0; i3 < messageReactions.results.size(); i3++) {
            if (messageReactions.results.get(i3).reaction instanceof TLRPC.TL_reactionPaid) {
                reactionCount = messageReactions.results.get(i3);
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 >= messageReactions.top_reactors.size()) {
                break;
            }
            if (messageReactions.top_reactors.get(i4).my) {
                messageReactor = messageReactions.top_reactors.get(i4);
                break;
            }
            i4++;
        }
        if (reactionCount == null && i2 > 0) {
            reactionCount = new TLRPC.TL_reactionCount();
            reactionCount.reaction = new TLRPC.TL_reactionPaid();
            messageReactions.results.add(0, reactionCount);
        }
        if (reactionCount != null) {
            reactionCount.chosen = z;
            int max = Math.max(0, reactionCount.count + i2);
            reactionCount.count = max;
            if (max <= 0) {
                messageReactions.results.remove(reactionCount);
            }
        }
        if (messageReactor == null && i2 > 0) {
            messageReactor = new TLRPC.TL_messageReactor();
            messageReactor.my = true;
            messageReactions.top_reactors.add(messageReactor);
        }
        if (messageReactor != null) {
            messageReactor.count = Math.max(0, messageReactor.count + i2);
            messageReactor.anonymous = j == 2666000;
            if (j == 0 || j == 2666000) {
                messageReactor.peer_id = ep7.s1(i).y1(ztc.h(i).e());
            } else {
                messageReactor.peer_id = ep7.s1(i).y1(j);
            }
            if (messageReactor.count <= 0) {
                messageReactions.top_reactors.remove(messageReactor);
            }
        }
    }

    public static int g1(TLRPC.BotInlineResult botInlineResult) {
        int n2 = (int) n2(botInlineResult.content);
        return n2 == 0 ? (int) n2(botInlineResult.thumb) : n2;
    }

    public static void g6(int i, long j, TLRPC.TL_messageMediaToDo tL_messageMediaToDo, int i2, boolean z, int i3) {
        int i4 = 0;
        while (i4 < tL_messageMediaToDo.completions.size()) {
            if (tL_messageMediaToDo.completions.get(i4).id == i2) {
                tL_messageMediaToDo.completions.remove(i4);
                if (tL_messageMediaToDo.completions.isEmpty()) {
                    tL_messageMediaToDo.flags &= -2;
                }
                i4--;
            }
            i4++;
        }
        if (z) {
            TLRPC.TL_todoCompletion tL_todoCompletion = new TLRPC.TL_todoCompletion();
            tL_todoCompletion.id = i2;
            tL_todoCompletion.completed_by = ep7.s1(i).y1(j);
            tL_todoCompletion.date = i3;
            tL_messageMediaToDo.flags |= 1;
            tL_messageMediaToDo.completions.add(tL_todoCompletion);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0230  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void h(boolean z, CharSequence charSequence, boolean z2, int i, int i2, boolean z3) {
        boolean z4;
        Matcher matcher;
        int i3;
        int i4;
        int i5;
        drc drcVar;
        Object[] objArr;
        drc arcVar;
        if (charSequence == null) {
            return;
        }
        int i6 = 3;
        int i7 = 1;
        try {
            if (i == 3 || i == 4) {
                try {
                    Pattern pattern = s3;
                    if (pattern == null) {
                        pattern = Pattern.compile("\\b(?:(\\d{1,2}):)?(\\d{1,3}):([0-5][0-9])\\b(?: - |)([^\\n]*)");
                        s3 = pattern;
                    }
                    matcher = pattern.matcher(charSequence);
                } catch (Exception e) {
                    e = e;
                    z4 = 1;
                    pj4.g(e, z4);
                    return;
                }
            } else if (i == 1) {
                Pattern pattern2 = r3;
                if (pattern2 == null) {
                    pattern2 = Pattern.compile("(^|\\s|\\()@[a-zA-Z\\d_.]{1,32}|(^|\\s|\\()#[\\w.]+");
                    r3 = pattern2;
                }
                matcher = pattern2.matcher(charSequence);
            } else {
                Pattern pattern3 = q3;
                if (pattern3 == null) {
                    pattern3 = Pattern.compile("(^|\\s)/[a-zA-Z@\\d_]{1,255}|(^|\\s|\\()@[a-zA-Z\\d_]{1,32}|(^|\\s|\\()#[^0-9][\\w.]+(@[^0-9][\\w.]+)?|(^|\\s|\\()\\$[^0-9][\\w.]+(@[^0-9][\\w.]+)?|(^|\\s)\\$[A-Z]{3,8}([ ,.]|$)");
                    q3 = pattern3;
                }
                matcher = pattern3.matcher(charSequence);
            }
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                int i8 = 0;
                while (matcher.find() && i8 < 100) {
                    int start = matcher.start();
                    int end = matcher.end();
                    drc drcVar2 = null;
                    if (i == i6 || i == 4) {
                        i3 = 0;
                        matcher.groupCount();
                        int start2 = matcher.start(i7);
                        int end2 = matcher.end(i7);
                        int start3 = matcher.start(2);
                        int end3 = matcher.end(2);
                        int start4 = matcher.start(i6);
                        int end4 = matcher.end(i6);
                        int start5 = matcher.start(4);
                        i4 = i8;
                        int end5 = matcher.end(4);
                        int intValue = Utilities.z(charSequence.subSequence(start3, end3)).intValue();
                        int intValue2 = Utilities.z(charSequence.subSequence(start4, end4)).intValue();
                        int intValue3 = (start2 < 0 || end2 < 0) ? -1 : Utilities.z(charSequence.subSequence(start2, end2)).intValue();
                        String charSequence2 = (start5 < 0 || end5 < 0) ? null : charSequence.subSequence(start5, end5).toString();
                        if (start5 >= 0 || end5 >= 0) {
                            end = end4;
                        }
                        URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(start, end, URLSpan.class);
                        if (uRLSpanArr == null || uRLSpanArr.length <= 0) {
                            int i9 = (intValue * 60) + intValue2;
                            if (intValue3 > 0) {
                                i9 += intValue3 * 3600;
                            }
                            if (i9 <= i2) {
                                i5 = 3;
                                if (i == 3) {
                                    drcVar = new drc("video?" + i9, (a5c) null);
                                } else {
                                    drcVar = new drc("audio?" + i9, (a5c) null);
                                }
                                drcVar2 = drcVar;
                                drcVar2.d = charSequence2;
                                if (drcVar2 == null) {
                                    if (z3 && (objArr = (ClickableSpan[]) spannable.getSpans(start, end, ClickableSpan.class)) != null && objArr.length > 0) {
                                        spannable.removeSpan(objArr[i3]);
                                    }
                                    spannable.setSpan(drcVar2, start, end, i3);
                                    i8 = i4 + 1;
                                } else {
                                    i8 = i4;
                                }
                                i6 = i5;
                            }
                        }
                        i8 = i4;
                        i6 = 3;
                    } else {
                        char charAt = charSequence.charAt(start);
                        i3 = 0;
                        if (i != 0) {
                            if (charAt != '@' && charAt != '#') {
                                start++;
                            }
                            charAt = charSequence.charAt(start);
                            if (charAt != '@' && charAt != '#') {
                                i4 = i8;
                                i8 = i4;
                                i6 = 3;
                            }
                        } else if (charAt != '@' && charAt != '#' && charAt != '/' && charAt != '$') {
                            start++;
                        }
                        if (i == i7) {
                            if (charAt == '@') {
                                arcVar = new drc("https://instagram.com/" + charSequence.subSequence(start + 1, end).toString(), (a5c) null);
                            } else {
                                arcVar = new drc("https://www.instagram.com/explore/tags/" + charSequence.subSequence(start + 1, end).toString(), (a5c) null);
                            }
                        } else if (i == 2) {
                            if (charAt == '@') {
                                arcVar = new drc("https://twitter.com/" + charSequence.subSequence(start + 1, end).toString(), (a5c) null);
                            } else {
                                arcVar = new drc("https://twitter.com/hashtag/" + charSequence.subSequence(start + 1, end).toString(), (a5c) null);
                            }
                        } else if (charSequence.charAt(start) != '/') {
                            String charSequence3 = charSequence.subSequence(start, end).toString();
                            if (charSequence3 != null) {
                                charSequence3 = charSequence3.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                            }
                            i5 = i6;
                            i4 = i8;
                            drcVar2 = new drc(charSequence3, (a5c) null);
                            if (drcVar2 == null) {
                            }
                            i6 = i5;
                        } else if (z2) {
                            arcVar = new arc(charSequence.subSequence(start, end).toString(), z ? 1 : 0, null);
                        } else {
                            i5 = i6;
                            i4 = i8;
                            if (drcVar2 == null) {
                            }
                            i6 = i5;
                        }
                        i5 = i6;
                        drcVar2 = arcVar;
                        i4 = i8;
                        if (drcVar2 == null) {
                        }
                        i6 = i5;
                    }
                    i7 = 1;
                }
            }
        } catch (Exception e2) {
            e = e2;
            z4 = i7;
        }
    }

    public static CharSequence h0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        j6c.L();
        TextPaint textPaint = j6c.m2;
        if (textPaint == null) {
            textPaint = new TextPaint(1);
            textPaint.setTypeface(cm.o());
            textPaint.setTextSize(cm.M(Math.max(16, hwa.S0) - 2));
        }
        return j0(tL_textWithEntities, z, false, textPaint);
    }

    public static int[] h1(TLRPC.BotInlineResult botInlineResult) {
        int[] o2 = o2(botInlineResult.content);
        if (o2 != null) {
            return o2;
        }
        int[] o22 = o2(botInlineResult.thumb);
        return o22 == null ? new int[]{0, 0} : o22;
    }

    public static String h2(TLObject tLObject, ArrayList arrayList, int i) {
        String str;
        String K;
        long j;
        String str2;
        long j2;
        String str3 = null;
        if (tLObject == null) {
            str2 = "";
            j2 = 0;
        } else {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = user.deleted ? on6.M0(2131749013, null) : gz2.m(0, user.first_name, user.last_name);
                K = muc.p(user);
                j = user.id;
            } else {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                str = chat.title;
                K = dg2.K(chat, false);
                j = -chat.id;
            }
            str2 = str;
            str3 = K;
            j2 = j;
        }
        if (i >= 0) {
            TLRPC.TL_messageEntityMentionName tL_messageEntityMentionName = new TLRPC.TL_messageEntityMentionName();
            tL_messageEntityMentionName.user_id = j2;
            tL_messageEntityMentionName.offset = i;
            tL_messageEntityMentionName.length = str2.length();
            arrayList.add(tL_messageEntityMentionName);
        }
        if (TextUtils.isEmpty(str3)) {
            return str2;
        }
        if (i >= 0) {
            TLRPC.TL_messageEntityMentionName tL_messageEntityMentionName2 = new TLRPC.TL_messageEntityMentionName();
            tL_messageEntityMentionName2.user_id = j2;
            tL_messageEntityMentionName2.offset = str2.length() + i + 2;
            tL_messageEntityMentionName2.length = str3.length() + 1;
            arrayList.add(tL_messageEntityMentionName2);
        }
        return String.format("%1$s (@%2$s)", str2, str3);
    }

    public static boolean h3(TLRPC.Message message) {
        if (message != null) {
            return k3(message.id) || message.ephemeralReceiverBotId != 0;
        }
        return false;
    }

    public static CharSequence i0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, TextPaint textPaint) {
        return j0(tL_textWithEntities, z, false, textPaint);
    }

    public static String i2(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return on6.M0(2131743183, null).toLowerCase();
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append("@");
            sb.append((String) arrayList.get(i));
            if (i < arrayList.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    public static boolean i5(TLRPC.Message message) {
        if (h3(message)) {
            return message.ephemeralReceiverBotId == -1 || message.ephemeralAnchorMsgId != 0;
        }
        return false;
    }

    public static CharSequence j0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, boolean z2, TextPaint textPaint) {
        if (tL_textWithEntities == null || tL_textWithEntities.text == null) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
        b(spannableStringBuilder, tL_textWithEntities.entities, z, false, z2, false, 0);
        return H5(m14.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
    }

    public static TLRPC.InputStickerSet j1(TLRPC.Document document) {
        if (document == null) {
            return null;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                TLRPC.InputStickerSet inputStickerSet = documentAttribute.stickerset;
                if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) {
                    return null;
                }
                return inputStickerSet;
            }
        }
        return null;
    }

    public static boolean j3(TLRPC.Message message) {
        return h3(message) && !i5(message);
    }

    public static void j6(ArrayList arrayList, List list) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i);
            if (photoSize != null) {
                int size2 = list.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size2) {
                        TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) list.get(i2);
                        if (!(photoSize2 instanceof TLRPC.TL_photoSizeEmpty) && !(photoSize2 instanceof TLRPC.TL_photoCachedSize) && photoSize2 != null && photoSize2.type.equals(photoSize.type)) {
                            photoSize.location = photoSize2.location;
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
    }

    public static TLRPC.InputStickerSet k1(TLRPC.Message message) {
        TLRPC.Document G0 = G0(message);
        if (G0 != null) {
            return j1(G0);
        }
        return null;
    }

    public static boolean k3(int i) {
        return (i & 1879048192) == 1610612736;
    }

    public static void k5(TLRPC.Message message, TLRPC.Message message2) {
        if (message == null || message2 == null) {
            return;
        }
        message2.via_bot_id = message.via_bot_id;
        message2.via_bot_name = message.via_bot_name;
        int i = message.flags & 2048;
        int i2 = message2.flags;
        if (i != 0) {
            message2.flags = i2 | 2048;
        } else {
            message2.flags = i2 & (-2049);
        }
    }

    public static void k6(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollResults pollResults) {
        TLRPC.Poll poll;
        ArrayList<TLRPC.PollAnswerVoters> arrayList;
        ArrayList arrayList2;
        byte[] bArr;
        ArrayList<TLRPC.PollAnswerVoters> arrayList3;
        if (tL_messageMediaPoll == null || pollResults == null) {
            return;
        }
        int i = pollResults.flags & 2;
        boolean z = pollResults.min;
        if (i != 0) {
            if (!z || (arrayList3 = tL_messageMediaPoll.results.results) == null) {
                arrayList2 = null;
                bArr = null;
            } else {
                int size = arrayList3.size();
                arrayList2 = null;
                bArr = null;
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i2);
                    if (pollAnswerVoters.chosen) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(pollAnswerVoters.option);
                    }
                    if (pollAnswerVoters.correct) {
                        bArr = pollAnswerVoters.option;
                    }
                }
            }
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            ArrayList<TLRPC.PollAnswerVoters> arrayList4 = pollResults.results;
            pollResults2.results = arrayList4;
            if (arrayList2 != null || bArr != null) {
                int size2 = arrayList4.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.PollAnswerVoters pollAnswerVoters2 = tL_messageMediaPoll.results.results.get(i3);
                    if (arrayList2 != null) {
                        int size3 = arrayList2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size3) {
                                break;
                            }
                            if (Arrays.equals(pollAnswerVoters2.option, (byte[]) arrayList2.get(i4))) {
                                pollAnswerVoters2.chosen = true;
                                arrayList2.remove(i4);
                                break;
                            }
                            i4++;
                        }
                        if (arrayList2.isEmpty()) {
                            arrayList2 = null;
                        }
                    }
                    if (bArr != null && Arrays.equals(pollAnswerVoters2.option, bArr)) {
                        pollAnswerVoters2.correct = true;
                        bArr = null;
                    }
                    if (arrayList2 == null && bArr == null) {
                        break;
                    }
                }
            }
            tL_messageMediaPoll.results.flags |= 2;
        } else if (!z && (poll = tL_messageMediaPoll.poll) != null && poll.hide_results_until_close && ((arrayList = pollResults.results) == null || arrayList.isEmpty())) {
            tL_messageMediaPoll.results.results = new ArrayList<>();
            TLRPC.PollResults pollResults3 = tL_messageMediaPoll.results;
            pollResults3.flags = dfe.b(pollResults3.flags, 2, false);
        }
        if ((pollResults.flags & 4) != 0) {
            TLRPC.PollResults pollResults4 = tL_messageMediaPoll.results;
            pollResults4.total_voters = pollResults.total_voters;
            pollResults4.flags |= 4;
        }
        if ((pollResults.flags & 8) != 0) {
            TLRPC.PollResults pollResults5 = tL_messageMediaPoll.results;
            pollResults5.recent_voters = pollResults.recent_voters;
            pollResults5.flags |= 8;
        }
        if ((pollResults.flags & 16) != 0) {
            TLRPC.PollResults pollResults6 = tL_messageMediaPoll.results;
            pollResults6.solution = pollResults.solution;
            pollResults6.solution_entities = pollResults.solution_entities;
            pollResults6.flags |= 16;
        }
        if (pollResults.min) {
            return;
        }
        TLRPC.PollResults pollResults7 = tL_messageMediaPoll.results;
        pollResults7.has_unread_votes = pollResults.has_unread_votes;
        pollResults7.can_view_stats = pollResults.can_view_stats;
    }

    public static int l2(TLRPC.TL_document tL_document) {
        if (tL_document != null) {
            int size = tL_document.attributes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = tL_document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    return documentAttribute.w;
                }
            }
        }
        return 0;
    }

    public static boolean m4(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    i = documentAttribute.w;
                    i2 = documentAttribute.h;
                    z = documentAttribute.round_message;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static StaticLayout m5(CharSequence charSequence, TextPaint textPaint, int i, float f, float f2, boolean z, Layout.Alignment alignment, boolean z2) {
        if (i <= 0) {
            i = 1;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 24) {
            return new StaticLayout(charSequence, textPaint, i, alignment, f, f2, false);
        }
        StaticLayout.Builder alignment2 = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setLineSpacing(f2, f).setBreakStrategy(!z2 ? 1 : 0).setHyphenationFrequency(0).setAlignment(alignment);
        if (z) {
            alignment2.setIncludePad(false);
        }
        if (i2 >= 28) {
            alignment2.setUseLineSpacingFromFallbacks(false);
        }
        StaticLayout build = alignment2.build();
        for (int i3 = 0; i3 < build.getLineCount(); i3++) {
            if (build.getLineRight(i3) > i) {
                StaticLayout.Builder alignment3 = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setLineSpacing(f2, f).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(alignment);
                if (z) {
                    alignment3.setIncludePad(false);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    alignment3.setUseLineSpacingFromFallbacks(false);
                }
                return alignment3.build();
            }
        }
        return build;
    }

    public static void m6(TLRPC.Message message, TLRPC.TL_messageReactions tL_messageReactions) {
        if (message == null || tL_messageReactions == null) {
            return;
        }
        TLRPC.TL_messageReactions tL_messageReactions2 = message.reactions;
        if (tL_messageReactions2 != null) {
            int size = tL_messageReactions2.results.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                TLRPC.ReactionCount reactionCount = message.reactions.results.get(i);
                int size2 = tL_messageReactions.results.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    TLRPC.ReactionCount reactionCount2 = tL_messageReactions.results.get(i2);
                    if (wk9.g(reactionCount.reaction, reactionCount2.reaction)) {
                        if (!z && tL_messageReactions.min && reactionCount.chosen) {
                            reactionCount2.chosen = true;
                            z = true;
                        }
                        reactionCount2.lastDrawnPosition = reactionCount.lastDrawnPosition;
                    }
                }
                if (reactionCount.chosen) {
                    z = true;
                }
            }
        }
        message.reactions = tL_messageReactions;
        message.flags |= TLObject.FLAG_20;
    }

    public static TLRPC.MessageMedia n1(ug7 ug7Var) {
        TLRPC.Message message;
        if (ug7Var == null || (message = ug7Var.k) == null) {
            return null;
        }
        TLRPC.MessageMedia messageMedia = ug7Var.a1;
        return messageMedia != null ? messageMedia : o1(message);
    }

    public static double n2(TLRPC.WebDocument webDocument) {
        if (webDocument == null) {
            return 0.0d;
        }
        int size = webDocument.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = webDocument.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                return documentAttribute.duration;
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                return documentAttribute.duration;
            }
        }
        return 0.0d;
    }

    public static boolean n4(TLRPC.Message message) {
        return (!(o1(message) instanceof TLRPC.TL_messageMediaWebPage) || o1(message).webpage == null) ? o1(message) != null && m4(o1(message).document) : m4(o1(message).webpage.document);
    }

    public static StaticLayout n5(CharSequence charSequence, TextPaint textPaint, int i, float f, boolean z) {
        return m5(charSequence, textPaint, i, 1.0f, f, z, Layout.Alignment.ALIGN_NORMAL, false);
    }

    public static TLRPC.MessageMedia o1(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia = message.media;
        return (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(message.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMedia)) ? message.media : ((TLRPC.TL_messageExtendedMedia) message.media.extended_media.get(0)).media;
    }

    public static int[] o2(TLRPC.WebDocument webDocument) {
        if (webDocument == null) {
            return null;
        }
        int size = webDocument.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = webDocument.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                return new int[]{documentAttribute.w, documentAttribute.h};
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                return new int[]{documentAttribute.w, documentAttribute.h};
            }
        }
        return null;
    }

    public static CharSequence o6() {
        CharSequence[] charSequenceArr = v3;
        if (charSequenceArr == null) {
            charSequenceArr = new CharSequence[2];
            v3 = charSequenceArr;
        }
        if (charSequenceArr[0] == null) {
            charSequenceArr[0] = new SpannableStringBuilder("u");
            mq2 mq2Var = new mq2(R.drawable.mini_reply_user, 0);
            mq2Var.K = 0.9f;
            float M = cm.M(1.0f);
            mq2Var.r = 0.0f;
            mq2Var.s = M;
            ((SpannableStringBuilder) v3[0]).setSpan(mq2Var, 0, 1, 33);
        }
        return v3[0];
    }

    public static boolean p(TLRPC.Document document) {
        return (P2(document, true) || T4(document)) && fk6.e(1);
    }

    public static long q1(TLRPC.MessageMedia messageMedia) {
        TLRPC.WebPage webPage;
        TLRPC.Document document = (!(messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (webPage = messageMedia.webpage) == null) ? messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game.document : messageMedia != null ? messageMedia.document : null : webPage.document;
        if (document != null) {
            return document.size;
        }
        return 0L;
    }

    public static CharSequence q2() {
        if (w3 == null) {
            w3 = new SpannableStringBuilder("g");
            mq2 mq2Var = new mq2(R.drawable.msg_folders_groups, 0);
            mq2Var.L = 0.7f;
            mq2Var.M = 0.7f;
            w3.setSpan(mq2Var, 0, 1, 33);
        }
        return w3;
    }

    public static boolean q3(TLRPC.Message message) {
        return ((message.flags & 4) == 0 || message.fwd_from == null) ? false : true;
    }

    public static boolean q4(TLRPC.Message message) {
        if (message instanceof TLRPC.TL_message_secret) {
            return ((o1(message) instanceof TLRPC.TL_messageMediaPhoto) || n4(message) || Q4(message)) && o1(message).ttl_seconds != 0;
        }
        if (message instanceof TLRPC.TL_message) {
            return ((o1(message) instanceof TLRPC.TL_messageMediaPhoto) || (o1(message) instanceof TLRPC.TL_messageMediaDocument)) && o1(message).ttl_seconds != 0;
        }
        return false;
    }

    public static boolean r(int i, boolean z, TLRPC.Message message, TLRPC.Chat chat) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.Peer peer;
        if (message == null) {
            return false;
        }
        if (dg2.V(chat) && (message.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) {
            return false;
        }
        if (message.id >= 0) {
            if (chat == null && (peer = message.peer_id) != null && peer.channel_id != 0) {
                chat = ep7.s1(i).M0(Long.valueOf(message.peer_id.channel_id));
            }
            if (dg2.T(chat)) {
                if (!z || chat.megagroup) {
                    boolean z2 = message.out;
                    if (z2 && (message instanceof TLRPC.TL_messageService)) {
                        if (message.id == 1 || !dg2.y(13, chat)) {
                            return false;
                        }
                    } else if (!z) {
                        if (message.id == 1) {
                            return false;
                        }
                        if (!chat.creator && (((tL_chatAdminRights = chat.admin_rights) == null || (!tL_chatAdminRights.delete_messages && (!z2 || (!chat.megagroup && !tL_chatAdminRights.post_messages)))) && (!chat.megagroup || !z2))) {
                            return false;
                        }
                    }
                } else if (!chat.creator) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = chat.admin_rights;
                    if (tL_chatAdminRights2 == null) {
                        return false;
                    }
                    if (!tL_chatAdminRights2.delete_messages && !message.out) {
                        return false;
                    }
                }
            } else if (!z && !message.out && dg2.T(chat)) {
                return false;
            }
        }
        return true;
    }

    public static boolean r3(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                return ((TLRPC.TL_documentAttributeCustomEmoji) documentAttribute).free;
            }
        }
        return false;
    }

    public static String t0(TLRPC.Document document, boolean z) {
        if (document == null || "audio/ogg".equals(document.mime_type)) {
            return null;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                if (documentAttribute.voice) {
                    return null;
                }
                String str = documentAttribute.performer;
                String str2 = documentAttribute.title;
                if (!TextUtils.isEmpty(str)) {
                    for (int i2 = 0; i2 < 14; i2++) {
                        str = str.replace(t3[i2], " ");
                    }
                }
                if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    return null;
                }
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("athumb://itunes.apple.com/search?term=");
                    sb.append(URLEncoder.encode(str + " - " + str2, "UTF-8"));
                    sb.append("&entity=song&limit=4");
                    sb.append(z ? "&s=1" : "");
                    return sb.toString();
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return null;
    }

    public static long v0(TLRPC.Message message) {
        TLRPC.Peer peer = message.peer_id;
        if (peer != null) {
            return peer.channel_id;
        }
        return 0L;
    }

    public static long v1(TLRPC.Message message) {
        TLRPC.Peer peer;
        if (message == null || (peer = message.saved_peer_id) == null) {
            return 0L;
        }
        long j = peer.chat_id;
        if (j == 0) {
            j = peer.channel_id;
            if (j == 0) {
                return peer.user_id;
            }
        }
        return -j;
    }

    public static String w1(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && !documentAttribute.voice) {
                    String str = documentAttribute.performer;
                    return TextUtils.isEmpty(str) ? on6.M0(2131753886, null) : str;
                }
            }
        }
        return on6.M0(2131753886, null);
    }

    public static boolean w3(vid vidVar) {
        if (vidVar != null) {
            if (vidVar.e.equals("image/gif")) {
                return true;
            }
            if ("video/mp4".equals(vidVar.e)) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < vidVar.c.size(); i3++) {
                    TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) vidVar.c.get(i3);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) && (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i = documentAttribute.w;
                        i2 = documentAttribute.h;
                    }
                }
                if (i <= 1280 && i2 <= 1280) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean x3(TLRPC.Document document, boolean z) {
        String str;
        if (document == null || (str = document.mime_type) == null) {
            return false;
        }
        return (str.equals("image/gif") && !z) || R3(document);
    }

    public static void x5(TLRPC.Message message) {
        TLRPC.Peer peer = message.from_id;
        if (peer == null) {
            message.flags &= -257;
        }
        if (peer == null) {
            message.flags &= -5;
        }
        if (message.reply_to == null) {
            message.flags &= -9;
        }
        if (message.media == null) {
            message.flags &= -513;
        }
        if (message.reply_markup == null) {
            message.flags &= -65;
        }
        if (message.replies == null) {
            message.flags &= -8388609;
        }
        if (message.reactions == null) {
            message.flags &= -1048577;
        }
    }

    public static boolean y(TLRPC.Document document) {
        String str;
        if (document != null && (str = document.mime_type) != null) {
            if (!(b3(document) && (str.equalsIgnoreCase("image/png") || str.equalsIgnoreCase("image/jpg") || str.equalsIgnoreCase("image/jpeg"))) && (Build.VERSION.SDK_INT < 26 || !str.equalsIgnoreCase("image/heic"))) {
                boolean z = g31.a;
            } else {
                for (int i = 0; i < document.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                        TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = (TLRPC.TL_documentAttributeImageSize) documentAttribute;
                        return tL_documentAttributeImageSize.w < 6000 && tL_documentAttributeImageSize.h < 6000;
                    }
                }
            }
        }
        return false;
    }

    public static String y1(TLRPC.Document document) {
        if (document == null) {
            return on6.M0(2131753885, null);
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                String str = documentAttribute.title;
                if (str != null && !str.isEmpty()) {
                    return str;
                }
                String C = kj4.C(document);
                return TextUtils.isEmpty(C) ? on6.M0(2131753885, null) : C;
            }
        }
        String C2 = kj4.C(document);
        return !TextUtils.isEmpty(C2) ? C2 : on6.M0(2131753885, null);
    }

    public static boolean y3(TLRPC.Message message) {
        if (o1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return x3(o1(message).webpage.document, false);
        }
        if (o1(message) != null) {
            if (x3(o1(message).document, message.grouped_id != 0)) {
                return true;
            }
        }
        return false;
    }

    public static boolean y4(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker) {
                    return "image/webp".equals(document.mime_type) || "video/webm".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    public static int z0(TLRPC.TL_messageMediaToDo tL_messageMediaToDo) {
        TLRPC.TodoList todoList = tL_messageMediaToDo.todo;
        if (todoList == null || todoList.list == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < tL_messageMediaToDo.completions.size(); i2++) {
            TLRPC.TodoCompletion todoCompletion = tL_messageMediaToDo.completions.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= tL_messageMediaToDo.todo.list.size()) {
                    break;
                }
                if (tL_messageMediaToDo.todo.list.get(i3).id == todoCompletion.id) {
                    i++;
                    break;
                }
                i3++;
            }
        }
        return i;
    }

    public static boolean z4(TLRPC.Document document) {
        TLRPC.InputStickerSet inputStickerSet;
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && (inputStickerSet = documentAttribute.stickerset) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence z5(int i, long j) {
        if (j >= 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
            return X1 != null ? cm.D2(muc.r(X1)) : "";
        }
        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
        if (M0 != null) {
            return new SpannableStringBuilder(dg2.V(M0) ? F() : q2()).append((CharSequence) " ").append((CharSequence) cm.D2(M0.title));
        }
        return "";
    }

    public final long A0() {
        return B0(this.k);
    }

    public final Long A1() {
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.MessageReactor> arrayList;
        TLRPC.Message message = this.k;
        if (message == null || (tL_messageReactions = message.reactions) == null || (arrayList = tL_messageReactions.top_reactors) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.MessageReactor messageReactor = arrayList.get(i);
            i++;
            TLRPC.MessageReactor messageReactor2 = messageReactor;
            if (messageReactor2 != null && messageReactor2.my) {
                if (messageReactor2.anonymous) {
                    return 2666000L;
                }
                TLRPC.Peer peer = messageReactor2.peer_id;
                if (peer != null) {
                    return Long.valueOf(gl3.n(peer));
                }
            }
        }
        return null;
    }

    public final boolean A2() {
        TLRPC.TL_messageReactions tL_messageReactions = this.k.reactions;
        return (tL_messageReactions == null || tL_messageReactions.results.isEmpty()) ? false : true;
    }

    public final boolean A3() {
        return z3() || B3();
    }

    public final boolean B() {
        if (I2(true)) {
            return true;
        }
        TLRPC.Document F0 = F0();
        if (F0 != null && !(F0 instanceof TLRPC.TL_documentEncrypted)) {
            if (hwa.x0) {
                return true;
            }
            for (int i = 0; i < F0.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    return documentAttribute.supports_streaming;
                }
            }
            if (hwa.y0 && "video/x-matroska".equals(F0.mime_type)) {
                return true;
            }
        }
        return false;
    }

    public final int B1() {
        int i;
        int M;
        int i2;
        if (this.t1 && (i2 = this.d2) > 0) {
            return i2;
        }
        if (!cm.R1()) {
            Point point = cm.q;
            i = point.x;
            if (i <= point.y) {
                return i;
            }
            M = cm.M(50.0f);
        } else {
            if (this.D != 36) {
                return cm.R0();
            }
            Point point2 = cm.q;
            i = point2.x;
            if (cm.E) {
                return i;
            }
            if (cm.Q1() && i <= point2.y) {
                return i;
            }
            M = cm.n1(i, 0, 0);
        }
        return i - M;
    }

    public final boolean B2() {
        TLRPC.MessageReplies messageReplies = this.k.replies;
        return messageReplies != null && messageReplies.replies > 0;
    }

    public final boolean B3() {
        return this.D == 28;
    }

    public final boolean B4() {
        return this.l != null;
    }

    public final boolean C() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia o1 = o1(this.k);
        if (o1 instanceof TLRPC.TL_messageMediaPoll) {
            return D((TLRPC.TL_messageMediaPoll) o1);
        }
        return false;
    }

    public final String C0() {
        if (!Y2()) {
            return null;
        }
        TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) o1(this.k);
        return TextUtils.isEmpty(tL_messageMediaDice.emoticon) ? "🎲" : tL_messageMediaDice.emoticon.replace("️", "");
    }

    public final boolean C2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        return (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMedia)) ? false : true;
    }

    public final boolean C3() {
        return t4() && !ep7.s1(this.K1).h5();
    }

    public final boolean C4() {
        TLRPC.Message message = this.k;
        return message != null && (message.media instanceof TLRPC.TL_messageMediaStory);
    }

    public final int D0() {
        if (o1(this.k) instanceof TLRPC.TL_messageMediaDice) {
            return ((TLRPC.TL_messageMediaDice) o1(this.k)).value;
        }
        return -1;
    }

    public final boolean D3() {
        TLRPC.MessageFwdHeader messageFwdHeader = this.k.fwd_from;
        return messageFwdHeader != null && messageFwdHeader.imported;
    }

    public final boolean D4() {
        return this.D == 24 && !l3();
    }

    public final boolean D5() {
        if (!X4() && F0() != null && t2a.i.contains(F0().mime_type) && F0().size < (ep7.s1(this.K1).q4.b1.f() << 1)) {
            for (int i = 0; i < F0().attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = F0().attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration < 5.0d) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean E() {
        if (this.k.action == null) {
            if (B2()) {
                return true;
            }
            ug7 ug7Var = this.C;
            if (ug7Var != null && ug7Var.k.replies != null) {
                return true;
            }
            TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
            if ((messageReplyHeader != null ? messageReplyHeader.reply_to_top_id : 0) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0093, code lost:
    
        if (r10 > 0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TL_iv.RichMessage E0() {
        xld xldVar;
        long j;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message = this.k;
        if (message == null) {
            return null;
        }
        if (this.L2 && (richMessage = message.translatedRichMessage) != null) {
            return richMessage;
        }
        if (message.rich_message != null || !(o1(message) instanceof TLRPC.TL_messageMediaWidget)) {
            return this.k.rich_message;
        }
        TL_iv.RichMessage richMessage2 = this.z2;
        if (richMessage2 != null) {
            return richMessage2;
        }
        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) o1(this.k);
        ConcurrentHashMap concurrentHashMap = amd.a;
        String str = "tg-widget:" + this.K1 + "/" + B0(this.k) + "/" + this.k.id + "/" + Arrays.hashCode(tL_messageMediaWidget.payload);
        ConcurrentHashMap concurrentHashMap2 = amd.a;
        xld xldVar2 = (xld) concurrentHashMap2.get(str);
        if (xldVar2 == null) {
            int i = this.K1;
            long B0 = B0(this.k);
            TLRPC.Message message2 = this.k;
            int i2 = message2.id;
            long j2 = message2.via_bot_id;
            if (j2 == 0) {
                TLRPC.MessageFwdHeader messageFwdHeader = message2.fwd_from;
                if (messageFwdHeader != null) {
                    TLRPC.Peer peer = messageFwdHeader.from_id;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        j2 = peer.user_id;
                    }
                    j = 0;
                } else {
                    j2 = a1();
                }
                xldVar = new xld(str, i, B0, i2, j, tL_messageMediaWidget, false);
                byte b = 1;
                if (!z.a()) {
                    x xVar = x.w;
                    synchronized (xVar.a) {
                        if (xVar.k && xVar.l && xVar.s() > 1) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime >= xVar.f) {
                                xVar.e = 1;
                            }
                            xVar.e = Math.min(4, xVar.e + 1);
                            xVar.f = elapsedRealtime + 4000;
                            xVar.w();
                            xVar.b.removeCallbacks(xVar.u);
                            xVar.b.postDelayed(xVar.u, 4050L);
                        }
                    }
                }
                if (((xld) concurrentHashMap2.putIfAbsent(str, xldVar)) == null) {
                    sr7 a0 = sr7.a0(xldVar.b);
                    a0.a.b(new uld(a0, xldVar, b));
                }
            }
            j = j2;
            xldVar = new xld(str, i, B0, i2, j, tL_messageMediaWidget, false);
            byte b2 = 1;
            if (!z.a()) {
            }
            if (((xld) concurrentHashMap2.putIfAbsent(str, xldVar)) == null) {
            }
        } else if (xldVar2.t != tL_messageMediaWidget) {
            cm.f3(new mad(xldVar2, tL_messageMediaWidget, (byte) 29));
        }
        TL_iv.RichMessage n = amd.n(str);
        this.z2 = n;
        return n;
    }

    public final long E1() {
        if (this.D != 17) {
            return 0L;
        }
        TLRPC.MessageMedia o1 = o1(this.k);
        if (o1 instanceof TLRPC.TL_messageMediaPoll) {
            return ((TLRPC.TL_messageMediaPoll) o1).poll.id;
        }
        return 0L;
    }

    public final boolean E2() {
        int i;
        if (d1() == 0) {
            return false;
        }
        ArrayList arrayList = this.p0;
        return !(arrayList == null || arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || N3() || Z2();
    }

    public final boolean E3() {
        return o1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
    }

    public final boolean E4() {
        if (this.g) {
            return true;
        }
        Boolean bool = this.h;
        if (bool != null) {
            return bool.booleanValue();
        }
        TLRPC.Peer peer = this.k.peer_id;
        if (peer != null) {
            long j = peer.channel_id;
            if (j != 0) {
                TLRPC.Chat w0 = w0(null, null, j);
                if (w0 == null) {
                    return false;
                }
                boolean z = w0.megagroup;
                this.h = Boolean.valueOf(z);
                return z;
            }
        }
        this.h = Boolean.FALSE;
        return false;
    }

    public final TLRPC.Document F0() {
        a0d a0dVar;
        TLRPC.Document document = this.n;
        return document != null ? document : (!I2(true) || (a0dVar = this.k3) == null) ? G0(this.k) : a0dVar.g;
    }

    public final boolean F2() {
        int i;
        if (d1() == 0) {
            return false;
        }
        ArrayList arrayList = this.p0;
        return !(arrayList == null || arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || i == 14 || i == 9;
    }

    public final boolean F3() {
        TLRPC.WebPage webPage = (this.G0 || this.N2 || !(o1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || !(o1(this.k).webpage instanceof TLRPC.TL_webPage)) ? null : o1(this.k).webpage;
        String str = webPage != null ? webPage.type : null;
        if (webPage != null && TextUtils.isEmpty(webPage.description) && TextUtils.isEmpty(webPage.title)) {
            return false;
        }
        return "app".equals(str) || "profile".equals(str) || "article".equals(str) || "telegram_bot".equals(str) || "telegram_botinvite".equals(str) || "telegram_user".equals(str) || "telegram_channel".equals(str) || "telegram_megagroup".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str);
    }

    public final void G() {
        cn[] cnVarArr;
        int i;
        this.n = null;
        this.o = null;
        if (this.P1 == 1 && !(o1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && !(o1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && ((o1(this.k) instanceof TLRPC.TL_messageMediaEmpty) || o1(this.k) == null)) {
            TLRPC.Message message = this.k;
            if (message.grouped_id == 0) {
                boolean isEmpty = message.entities.isEmpty();
                int i2 = this.K1;
                if (isEmpty) {
                    CharSequence charSequence = this.v;
                    int indexOf = TextUtils.indexOf(charSequence, "🏻");
                    if (indexOf >= 0) {
                        this.u = "_c1";
                        charSequence = charSequence.subSequence(0, indexOf);
                    } else {
                        indexOf = TextUtils.indexOf(charSequence, "🏼");
                        if (indexOf >= 0) {
                            this.u = "_c2";
                            charSequence = charSequence.subSequence(0, indexOf);
                        } else {
                            indexOf = TextUtils.indexOf(charSequence, "🏽");
                            if (indexOf >= 0) {
                                this.u = "_c3";
                                charSequence = charSequence.subSequence(0, indexOf);
                            } else {
                                indexOf = TextUtils.indexOf(charSequence, "🏾");
                                if (indexOf >= 0) {
                                    this.u = "_c4";
                                    charSequence = charSequence.subSequence(0, indexOf);
                                } else {
                                    indexOf = TextUtils.indexOf(charSequence, "🏿");
                                    if (indexOf >= 0) {
                                        this.u = "_c5";
                                        charSequence = charSequence.subSequence(0, indexOf);
                                    } else {
                                        this.u = "";
                                    }
                                }
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(this.u) && (i = indexOf + 2) < this.v.length()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(charSequence.toString());
                        CharSequence charSequence2 = this.v;
                        sb.append(charSequence2.subSequence(i, charSequence2.length()).toString());
                        charSequence = sb.toString();
                    }
                    if (TextUtils.isEmpty(this.u) || f34.k.contains(charSequence.toString())) {
                        this.n = l47.d0(i2).V(charSequence);
                    }
                } else if (this.k.entities.size() == 1 && (this.k.entities.get(0) instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                    try {
                        Long valueOf = Long.valueOf(((TLRPC.TL_messageEntityCustomEmoji) this.k.entities.get(0)).document_id);
                        this.o = valueOf;
                        TLRPC.Document e = rm.e(i2, valueOf.longValue());
                        this.n = e;
                        if (e == null) {
                            CharSequence charSequence3 = this.v;
                            if ((charSequence3 instanceof Spanned) && (cnVarArr = (cn[]) ((Spanned) charSequence3).getSpans(0, charSequence3.length(), cn.class)) != null && cnVarArr.length == 1) {
                                this.n = cnVarArr[0].document;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (this.n == null && this.o == null) {
            n0(null);
            return;
        }
        if (x4()) {
            this.D = 13;
        } else if (O2()) {
            this.D = 15;
        } else {
            this.D = 1000;
        }
    }

    public final boolean G2() {
        ug7 ug7Var;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.Message message = this.k;
        if ((message == null || (messageReplyHeader = message.reply_to) == null || !messageReplyHeader.forum_topic || messageReplyHeader.reply_to_msg_id != messageReplyHeader.reply_to_top_id) && (ug7Var = this.C) != null) {
            TLRPC.Message message2 = ug7Var.k;
            if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                TLRPC.MessageAction messageAction = message2.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionHistoryClear) && !(messageAction instanceof TLRPC.TL_messageActionTopicCreate)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean G3(long j) {
        TLRPC.MessageReplies messageReplies = this.k.replies;
        if (messageReplies != null) {
            return j == 0 || messageReplies.channel_id == j;
        }
        return false;
    }

    public final Spannable G5(CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        return H5(charSequence, P0(), fontMetricsInt, false);
    }

    public final void H(int[] iArr) {
        TextPaint textPaint;
        Integer valueOf = iArr == null ? null : Integer.valueOf(iArr[0]);
        if (valueOf == null || valueOf.intValue() < 1 || this.k == null || y2()) {
            CharSequence charSequence = this.v;
            cn[] cnVarArr = (cn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), cn.class);
            if (cnVarArr == null || cnVarArr.length <= 0) {
                this.R1 = 0;
                return;
            }
            this.R1 = cnVarArr.length;
            for (int i = 0; i < cnVarArr.length; i++) {
                cnVarArr[i].replaceFontMetrics(j6c.i2.getFontMetricsInt(), (int) (j6c.i2.getTextSize() + cm.M(4.0f)), -1);
                cnVarArr[i].full = false;
            }
            return;
        }
        CharSequence charSequence2 = this.v;
        j14[] j14VarArr = (j14[]) ((Spannable) charSequence2).getSpans(0, charSequence2.length(), j14.class);
        CharSequence charSequence3 = this.v;
        cn[] cnVarArr2 = (cn[]) ((Spannable) charSequence3).getSpans(0, charSequence3.length(), cn.class);
        this.P1 = Math.max(valueOf.intValue(), (j14VarArr == null ? 0 : j14VarArr.length) + (cnVarArr2 == null ? 0 : cnVarArr2.length));
        this.R1 = cnVarArr2 == null ? 0 : cnVarArr2.length;
        this.Q1 = 0;
        if (cnVarArr2 != null) {
            for (cn cnVar : cnVarArr2) {
                if (!cnVar.standard) {
                    this.Q1++;
                }
            }
        }
        int i2 = this.P1;
        boolean z = (i2 - (j14VarArr == null ? 0 : j14VarArr.length)) - (cnVarArr2 == null ? 0 : cnVarArr2.length) > 0;
        this.O1 = z;
        if (i2 == 0 || z) {
            if (cnVarArr2 == null || cnVarArr2.length <= 0) {
                return;
            }
            for (int i3 = 0; i3 < cnVarArr2.length; i3++) {
                cnVarArr2[i3].replaceFontMetrics(j6c.i2.getFontMetricsInt(), (int) (j6c.i2.getTextSize() + cm.M(4.0f)), -1);
                cnVarArr2[i3].full = false;
            }
            return;
        }
        int i4 = this.Q1;
        boolean z2 = i2 == i4;
        int i5 = 2;
        switch (Math.max(i2, i4)) {
            case 0:
            case 1:
            case 2:
                TextPaint[] textPaintArr = j6c.s2;
                textPaint = z2 ? textPaintArr[0] : textPaintArr[2];
                i5 = 1;
                break;
            case 3:
                TextPaint[] textPaintArr2 = j6c.s2;
                textPaint = z2 ? textPaintArr2[1] : textPaintArr2[3];
                i5 = 1;
                break;
            case 4:
                TextPaint[] textPaintArr3 = j6c.s2;
                textPaint = z2 ? textPaintArr3[2] : textPaintArr3[4];
                i5 = 1;
                break;
            case 5:
                TextPaint[] textPaintArr4 = j6c.s2;
                if (z2) {
                    textPaint = textPaintArr4[3];
                    break;
                } else {
                    textPaint = textPaintArr4[5];
                    break;
                }
            case 6:
                TextPaint[] textPaintArr5 = j6c.s2;
                if (z2) {
                    textPaint = textPaintArr5[4];
                    break;
                } else {
                    textPaint = textPaintArr5[5];
                    break;
                }
            default:
                int i6 = this.P1 > 9 ? 0 : -1;
                textPaint = j6c.s2[5];
                i5 = i6;
                break;
        }
        int textSize = (int) (textPaint.getTextSize() + cm.M(4.0f));
        if (j14VarArr != null && j14VarArr.length > 0) {
            for (j14 j14Var : j14VarArr) {
                j14Var.a = textPaint.getFontMetricsInt();
                j14Var.c = textSize;
            }
        }
        if (cnVarArr2 == null || cnVarArr2.length <= 0) {
            return;
        }
        for (int i7 = 0; i7 < cnVarArr2.length; i7++) {
            cnVarArr2[i7].replaceFontMetrics(textPaint.getFontMetricsInt(), textSize, i5);
            cnVarArr2[i7].full = true;
        }
    }

    public float H1() {
        return 0.0f;
    }

    public final boolean H2() {
        return I2(true);
    }

    public final boolean H3() {
        return o1(this.k) instanceof TLRPC.TL_messageMediaGeoLive;
    }

    public final boolean H4() {
        return this.D == 17 && (o1(this.k) instanceof TLRPC.TL_messageMediaToDo);
    }

    public final boolean I() {
        CharSequence charSequence;
        int i = this.D;
        if ((i == 0 || i == 19 || i == 36) && this.k.peer_id != null && (charSequence = this.v) != null && (charSequence.length() != 0 || this.Y1)) {
            if (this.S1) {
                int B1 = (!cm.R1() || this.T == 0) ? B1() : cm.M(530.0f);
                TextPaint textPaint = j6c.i2;
                float textSize = textPaint != null ? textPaint.getTextSize() : 0.0f;
                if (Math.abs(this.T1 - B1) > (this.D == 36 ? 0 : cm.M(52.0f)) || this.U1 != cm.p || this.W1 != textSize || this.V1 != U2()) {
                    this.S1 = false;
                }
            }
            if (!this.S1) {
                this.S1 = true;
                TLRPC.User X1 = u3() ? ep7.s1(this.K1).X1(Long.valueOf(this.k.from_id.user_id)) : null;
                TextPaint textPaint2 = o1(this.k) instanceof TLRPC.TL_messageMediaGame ? j6c.r2 : j6c.i2;
                int[] iArr = i() ? new int[1] : null;
                CharSequence m = m14.m(this.v, textPaint2.getFontMetricsInt(), false, iArr, 0);
                this.v = m;
                Spannable G5 = G5(m, textPaint2.getFontMetricsInt());
                this.v = G5;
                if (iArr != null && iArr[0] > 1) {
                    J5(G5, iArr);
                }
                H(iArr);
                G();
                S5();
                n0(X1);
                if (this.z != null) {
                    this.z = null;
                    k0();
                }
                return true;
            }
        }
        return false;
    }

    public final TLRPC.Document I0() {
        TLRPC.Document document = this.n;
        return document != null ? document : G0(this.k);
    }

    public final boolean I2(boolean z) {
        TLRPC.MessageMedia messageMedia;
        ArrayList X;
        if (this.h3 == null) {
            try {
                TLRPC.Message message = this.k;
                if (message == null || (messageMedia = message.media) == null || messageMedia.document == null || messageMedia.alt_documents.isEmpty()) {
                    this.h3 = Boolean.FALSE;
                    return false;
                }
                int i = this.K1;
                TLRPC.Message message2 = this.k;
                TLRPC.MessageMedia messageMedia2 = message2 != null ? message2.media : null;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    X = b0d.X(i, messageMedia2.document, messageMedia2.alt_documents, 0, z);
                } else {
                    int i2 = b0d.r0;
                    X = new ArrayList();
                }
                this.i3 = X;
                this.h3 = Boolean.valueOf(X.size() > 1);
                this.k3 = b0d.a0(this.i3);
                this.l3 = b0d.b0(this.i3);
                this.m3 = b0d.O(this.i3);
            } catch (Exception e) {
                pj4.g(e, true);
                this.h3 = Boolean.FALSE;
            }
        }
        return this.h3.booleanValue();
    }

    public final boolean I3() {
        TLRPC.MessageMedia n1 = n1(this);
        return n1 != null && n1.live_photo;
    }

    public final void J() {
        K(true);
    }

    public final String J0() {
        return kj4.C(I0());
    }

    public final boolean J2() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia o1 = o1(this.k);
        if (o1 instanceof TLRPC.TL_messageMediaPoll) {
            return Z4((TLRPC.TL_messageMediaPoll) o1);
        }
        return false;
    }

    public final boolean J4() {
        if (!D2(this.k) || this.k.voiceTranscriptionExpanded || this.P2 || this.L2 || !Y4()) {
            return false;
        }
        TLRPC.Message message = this.k;
        return message.message.equals(message.voiceTranscription);
    }

    public final void J5(Spannable spannable, int[] iArr) {
        boolean z;
        CharSequence charSequence;
        if (wz8.B(spannable)) {
            j14[] j14VarArr = (j14[]) spannable.getSpans(0, spannable.length(), j14.class);
            cn[] cnVarArr = (cn[]) spannable.getSpans(0, spannable.length(), cn.class);
            if (j14VarArr != null) {
                if ((iArr[0] - j14VarArr.length) - (cnVarArr == null ? 0 : cnVarArr.length) <= 0) {
                    for (int i = 0; i < j14VarArr.length; i++) {
                        String str = j14VarArr[i].d;
                        if (m14.b(str)) {
                            z = true;
                            charSequence = str.subSequence(0, str.length() - 2);
                        } else {
                            z = false;
                            charSequence = str;
                        }
                        TLRPC.Document V = l47.d0(this.K1).V(charSequence);
                        if (V != null) {
                            int spanStart = spannable.getSpanStart(j14VarArr[i]);
                            int spanEnd = spannable.getSpanEnd(j14VarArr[i]);
                            spannable.removeSpan(j14VarArr[i]);
                            cn cnVar = new cn(V, j14VarArr[i].a);
                            cnVar.standard = true;
                            cnVar.invert = z;
                            spannable.setSpan(cnVar, spanStart, spanEnd, 33);
                        }
                    }
                }
            }
        }
    }

    public final void K(boolean z) {
        int i;
        a0d a0dVar;
        File O;
        this.y0 = false;
        this.z0 = false;
        int i2 = this.D;
        int i3 = this.K1;
        if (i2 == 20) {
            TLRPC.TL_messageExtendedMediaPreview tL_messageExtendedMediaPreview = (TLRPC.TL_messageExtendedMediaPreview) this.k.media.extended_media.get(0);
            if (tL_messageExtendedMediaPreview.thumb != null) {
                kj4.H(i3);
                File L = kj4.L(tL_messageExtendedMediaPreview.thumb, null, z, true);
                if (!this.z0) {
                    this.z0 = xj4.e(L) || (tL_messageExtendedMediaPreview.thumb instanceof TLRPC.TL_photoStrippedSize);
                }
            }
        } else if (i2 == 1 && kj4.x(this.p0, cm.a1(true), false, null, false) != null) {
            kj4.H(i3);
            File O2 = kj4.O(this.k, false, z);
            if (t5()) {
                this.z0 = xj4.e(new File(O2.getAbsolutePath() + ".enc"));
            }
            if (!this.z0) {
                this.z0 = xj4.e(O2);
            }
        }
        if ((!this.z0 && this.D == 8) || (i = this.D) == 3 || i == 9 || i == 2 || i == 14 || i == 5) {
            String str = this.k.attachPath;
            if (str != null && str.length() > 0) {
                this.y0 = xj4.e(new File(this.k.attachPath));
            }
            if (!this.y0) {
                if (this.D == 3 && t5() && I3() && I0() != null) {
                    kj4.H(i3);
                    O = kj4.L(I0(), null, true, z);
                } else {
                    kj4.H(i3);
                    O = kj4.O(this.k, false, z);
                }
                if ((this.D == 3 && t5()) || X4() || k4()) {
                    this.z0 = xj4.e(new File(O.getAbsolutePath() + ".enc"));
                }
                if (!this.z0) {
                    this.z0 = xj4.e(O);
                }
            }
        }
        if (!this.z0) {
            TLRPC.Document I0 = I0();
            if (I0 == null) {
                int i4 = this.D;
                if (i4 == 0) {
                    TLRPC.PhotoSize x = kj4.x(this.p0, cm.a1(false), false, null, false);
                    if (x == null) {
                        return;
                    }
                    kj4.H(i3);
                    this.z0 = xj4.e(kj4.L(x, null, true, z));
                } else if (i4 == 11) {
                    TLRPC.Photo photo = this.k.action.photo;
                    if (photo == null || photo.video_sizes.isEmpty()) {
                        return;
                    }
                    kj4.H(i3);
                    this.z0 = xj4.e(kj4.L(photo.video_sizes.get(0), null, true, z));
                }
            } else if ((o1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && o1(this.k).webpage != null && "telegram_background".equals(o1(this.k).webpage.type)) {
                kj4.H(i3);
                this.z0 = xj4.e(kj4.L(I0, null, true, z));
            } else {
                kj4.H(i3);
                this.z0 = xj4.e(kj4.L(I0, null, false, z));
            }
        }
        l6(z);
        if (this.z0 || !Boolean.TRUE.equals(this.h3) || (a0dVar = this.k3) == null) {
            return;
        }
        this.z0 = a0dVar.b();
    }

    public final boolean K2() {
        return L2() && M2(F0());
    }

    public final boolean K3() {
        return L3(this.k, true);
    }

    public final boolean K4() {
        TLRPC.Message message = this.k;
        return message != null && message.unread;
    }

    public final TLRPC.MessagePeerReaction L1() {
        ArrayList<TLRPC.MessagePeerReaction> arrayList;
        TLRPC.TL_messageReactions tL_messageReactions = this.k.reactions;
        if (tL_messageReactions == null || (arrayList = tL_messageReactions.recent_reactions) == null || arrayList.isEmpty()) {
            return null;
        }
        return this.k.reactions.recent_reactions.get(0);
    }

    public final boolean L2() {
        return (this.n == null && this.o == null) ? false : true;
    }

    public final boolean L4() {
        return o1(this.k) instanceof TLRPC.TL_messageMediaUnsupported;
    }

    public final CharSequence L5(String str, ArrayList arrayList, AbstractMap abstractMap, cu6 cu6Var) {
        if (TextUtils.indexOf(str, "un2") < 0) {
            return str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User user = abstractMap != null ? (TLRPC.User) abstractMap.get(arrayList.get(i)) : cu6Var != null ? (TLRPC.User) cu6Var.f(((Long) arrayList.get(i)).longValue()) : null;
            if (user == null) {
                user = ep7.s1(this.K1).X1((Long) arrayList.get(i));
            }
            if (user != null) {
                String r = muc.r(user);
                int length = spannableStringBuilder.length();
                if (spannableStringBuilder.length() != 0) {
                    spannableStringBuilder.append((CharSequence) ", ");
                }
                spannableStringBuilder.append((CharSequence) r);
                spannableStringBuilder.setSpan(new erc(String.valueOf(user.id)), length, r.length() + length, 33);
            }
        }
        return TextUtils.replace(str, new String[]{"un2"}, new CharSequence[]{spannableStringBuilder});
    }

    public final double M0() {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        double d = this.k0;
        if (d > 0.0d) {
            return d;
        }
        TLRPC.Document I0 = I0();
        if (I0 == null && this.D == 23 && (storyItem = o1(this.k).storyItem) != null && (messageMedia = storyItem.media) != null) {
            I0 = messageMedia.document;
        }
        if (I0 == null) {
            return 0.0d;
        }
        int i = this.j0;
        if (i > 0) {
            return i;
        }
        for (int i2 = 0; i2 < I0.attributes.size(); i2++) {
            TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i2);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                double d2 = documentAttribute.duration;
                this.k0 = d2;
                return d2;
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                double d3 = documentAttribute.duration;
                this.k0 = d3;
                return d3;
            }
        }
        return this.j0;
    }

    public final int M1() {
        TLRPC.Message message = this.k;
        int i = message.realId;
        return i != 0 ? i : message.id;
    }

    public final boolean M3() {
        TLRPC.Message message = this.k;
        return message == null || o1(message) == null || (o1(message) instanceof TLRPC.TL_messageMediaEmpty);
    }

    public final boolean M4() {
        return Q4(this.k);
    }

    public final void M5() {
        this.b0 = 0.0f;
        this.i0 = 0;
        this.g0 = 0.0f;
    }

    public final void N(ug7 ug7Var) {
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.ReactionCount> arrayList2;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.m1 = ug7Var.m1;
        TLRPC.Message message = this.k;
        message.premiumEffectWasPlayed = ug7Var.k.premiumEffectWasPlayed;
        this.R = ug7Var.R;
        this.X1 = ug7Var.X1;
        TLRPC.TL_messageReactions tL_messageReactions2 = message.reactions;
        int i = 0;
        if (tL_messageReactions2 != null && (arrayList2 = tL_messageReactions2.results) != null && !arrayList2.isEmpty() && (tL_messageReactions = ug7Var.k.reactions) != null && tL_messageReactions.results != null) {
            for (int i2 = 0; i2 < this.k.reactions.results.size(); i2++) {
                TLRPC.ReactionCount reactionCount = this.k.reactions.results.get(i2);
                for (int i3 = 0; i3 < ug7Var.k.reactions.results.size(); i3++) {
                    TLRPC.ReactionCount reactionCount2 = ug7Var.k.reactions.results.get(i3);
                    if (wk9.g(reactionCount.reaction, reactionCount2.reaction)) {
                        reactionCount.lastDrawnPosition = reactionCount2.lastDrawnPosition;
                    }
                }
            }
        }
        boolean z = ug7Var.N0;
        this.N0 = z;
        TLRPC.Message message2 = this.k;
        TLRPC.Message message3 = ug7Var.k;
        message2.replyStory = message3.replyStory;
        TLRPC.MessageMedia messageMedia2 = message2.media;
        if (messageMedia2 != null && (messageMedia = message3.media) != null) {
            messageMedia2.storyItem = messageMedia.storyItem;
        }
        if (!z || (arrayList = this.B2) == null) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rg7) obj).y.clear();
        }
    }

    public final TLRPC.TL_availableEffect N0() {
        TLRPC.Message message = this.k;
        if (message == null || (message.flags2 & 4) == 0) {
            return null;
        }
        return ep7.s1(this.K1).Z0(this.k.effect);
    }

    public final int N1() {
        TLRPC.MessageReplies messageReplies = this.k.replies;
        if (messageReplies != null) {
            return messageReplies.replies;
        }
        return 0;
    }

    public final boolean N2() {
        return this.D == 19;
    }

    public final boolean N3() {
        return (!P3(this.k) || Q4(this.k) || l4()) ? false : true;
    }

    public final boolean N4() {
        TLRPC.Photo photo;
        TLRPC.MessageAction messageAction = this.k.action;
        return (messageAction == null || (photo = messageAction.photo) == null || photo.video_sizes.isEmpty()) ? false : true;
    }

    public final void O(int i, TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent, ArrayList arrayList, HashMap hashMap, boolean z) {
        String str = this.W;
        if (((ArrayList) hashMap.get(str)) == null) {
            hashMap.put(str, new ArrayList());
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = on6.u(tL_channelAdminLogEvent.date, false);
            tL_message.id = 0;
            tL_message.date = tL_channelAdminLogEvent.date;
            ug7 ug7Var = new ug7(i, tL_message, false, false);
            ug7Var.D = 10;
            ug7Var.U = ed2.b;
            ug7Var.l0 = true;
            if (z) {
                arrayList.add(0, ug7Var);
            } else {
                arrayList.add(ug7Var);
            }
        }
    }

    public final long O0() {
        TLRPC.Message message = this.k;
        if (message == null || (message.flags2 & 4) == 0) {
            return 0L;
        }
        return message.effect;
    }

    public final int O1() {
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader != null) {
            return messageReplyHeader.reply_to_msg_id;
        }
        return 0;
    }

    public final boolean O2() {
        int i = this.D;
        if (i != 1000) {
            return i == 15;
        }
        boolean B = gl3.B(B0(this.k));
        if (B && this.k.stickerVerified != 1) {
            return false;
        }
        if (this.o == null || this.n != null) {
            return P2(I0(), (this.n == null && B && !S3()) ? false : true);
        }
        return true;
    }

    public final boolean O4() {
        TLRPC.MessageAction messageAction = this.k.action;
        if ((messageAction instanceof TLRPC.TL_messageActionPhoneCall) && messageAction.video) {
            return true;
        }
        return (messageAction instanceof TLRPC.TL_messageActionConferenceCall) && messageAction.video;
    }

    public final boolean O5(vk9 vk9Var, boolean z) {
        TLRPC.Peer tL_peerUser;
        TLRPC.Peer tL_peerUser2;
        int i;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.Message message = this.k;
        TLRPC.TL_messageReactions tL_messageReactions2 = message.reactions;
        int i2 = this.K1;
        if (tL_messageReactions2 == null) {
            message.reactions = new TLRPC.TL_messageReactions();
            TLRPC.Message message2 = this.k;
            message2.reactions.reactions_as_tags = B0(message2) == ztc.h(i2).e();
            this.k.reactions.can_see_list = t3() || u3();
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.ReactionCount reactionCount = null;
        int i3 = 0;
        for (int i4 = 0; i4 < this.k.reactions.results.size(); i4++) {
            TLRPC.ReactionCount reactionCount2 = this.k.reactions.results.get(i4);
            if (reactionCount2.chosen && !(reactionCount2.reaction instanceof TLRPC.TL_reactionPaid)) {
                arrayList.add(reactionCount2);
                int i5 = reactionCount2.chosen_order;
                if (i5 > i3) {
                    i3 = i5;
                }
            }
            TLRPC.Reaction reaction = this.k.reactions.results.get(i4).reaction;
            if (reaction instanceof TLRPC.TL_reactionEmoji) {
                String str = vk9Var.f;
                if (str != null) {
                    if (((TLRPC.TL_reactionEmoji) reaction).emoticon.equals(str)) {
                        reactionCount = this.k.reactions.results.get(i4);
                    }
                }
            }
            if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                long j = vk9Var.g;
                if (j != 0 && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == j) {
                    reactionCount = this.k.reactions.results.get(i4);
                }
            }
        }
        if (!arrayList.isEmpty() && arrayList.contains(reactionCount) && z) {
            return true;
        }
        ep7 s1 = ep7.s1(i2);
        boolean p = s1.getUserConfig().p();
        hs hsVar = s1.q4;
        int f = (p ? hsVar.x1 : hsVar.w1).f();
        if (!arrayList.isEmpty() && arrayList.contains(reactionCount)) {
            if (reactionCount != null) {
                reactionCount.chosen = false;
                int i6 = reactionCount.count - 1;
                reactionCount.count = i6;
                if (i6 <= 0) {
                    this.k.reactions.results.remove(reactionCount);
                }
            }
            if (this.k.reactions.can_see_list) {
                int i7 = 0;
                while (i7 < this.k.reactions.recent_reactions.size()) {
                    if (C1(this.k.reactions.recent_reactions.get(i7).peer_id) == ztc.h(i2).e() && yk9.c(this.k.reactions.recent_reactions.get(i7).reaction, vk9Var)) {
                        this.k.reactions.recent_reactions.remove(i7);
                        i7--;
                    }
                    i7++;
                }
            }
            this.H = true;
            return false;
        }
        while (!arrayList.isEmpty() && arrayList.size() >= f) {
            int i8 = 0;
            for (int i9 = 1; i9 < arrayList.size(); i9++) {
                if (!(((TLRPC.ReactionCount) arrayList.get(i9)).reaction instanceof TLRPC.TL_reactionPaid) && ((TLRPC.ReactionCount) arrayList.get(i9)).chosen_order < ((TLRPC.ReactionCount) arrayList.get(i8)).chosen_order) {
                    i8 = i9;
                }
            }
            TLRPC.ReactionCount reactionCount3 = (TLRPC.ReactionCount) arrayList.get(i8);
            reactionCount3.chosen = false;
            int i10 = reactionCount3.count - 1;
            reactionCount3.count = i10;
            if (i10 <= 0) {
                this.k.reactions.results.remove(reactionCount3);
            }
            arrayList.remove(reactionCount3);
            if (this.k.reactions.can_see_list) {
                int i11 = 0;
                while (i11 < this.k.reactions.recent_reactions.size()) {
                    if (C1(this.k.reactions.recent_reactions.get(i11).peer_id) == ztc.h(i2).e() && yk9.c(this.k.reactions.recent_reactions.get(i11).reaction, vk9Var)) {
                        this.k.reactions.recent_reactions.remove(i11);
                        i11--;
                    }
                    i11++;
                }
            }
        }
        if (reactionCount == null) {
            int O0 = ep7.s1(i2).O0(B0(this.k));
            TLRPC.Message message3 = this.k;
            if (message3 == null || (tL_messageReactions = message3.reactions) == null) {
                i = 0;
            } else {
                ArrayList<TLRPC.ReactionCount> arrayList2 = tL_messageReactions.results;
                int size = arrayList2.size();
                i = 0;
                int i12 = 0;
                while (i12 < size) {
                    TLRPC.ReactionCount reactionCount4 = arrayList2.get(i12);
                    i12++;
                    if (!(reactionCount4.reaction instanceof TLRPC.TL_reactionPaid)) {
                        i++;
                    }
                }
            }
            if (i + 1 > O0) {
                return false;
            }
            reactionCount = new TLRPC.TL_reactionCount();
            reactionCount.reaction = vk9Var.g();
            this.k.reactions.results.add(reactionCount);
        }
        reactionCount.chosen = true;
        reactionCount.count++;
        reactionCount.chosen_order = i3 + 1;
        TLRPC.Message message4 = this.k;
        if (message4.reactions.can_see_list || (message4.dialog_id > 0 && f > 1)) {
            TLRPC.TL_messagePeerReaction tL_messagePeerReaction = new TLRPC.TL_messagePeerReaction();
            TLRPC.Message message5 = this.k;
            if (!message5.isThreadMessage || message5.fwd_from == null) {
                ep7 s12 = ep7.s1(i2);
                TLRPC.ChatFull N0 = s12.N0(-B0(this.k));
                if (N0 == null || (tL_peerUser = N0.default_send_as) == null) {
                    tL_peerUser = new TLRPC.TL_peerUser();
                    tL_peerUser.user_id = ztc.h(s12.getAccountInstance().a).n;
                }
                tL_messagePeerReaction.peer_id = tL_peerUser;
            } else {
                ep7 s13 = ep7.s1(i2);
                TLRPC.ChatFull N02 = s13.N0(-a1());
                if (N02 == null || (tL_peerUser2 = N02.default_send_as) == null) {
                    tL_peerUser2 = new TLRPC.TL_peerUser();
                    tL_peerUser2.user_id = ztc.h(s13.getAccountInstance().a).n;
                }
                tL_messagePeerReaction.peer_id = tL_peerUser2;
            }
            this.k.reactions.recent_reactions.add(0, tL_messagePeerReaction);
            if (vk9Var.f != null) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_messagePeerReaction.reaction = tL_reactionEmoji;
                tL_reactionEmoji.emoticon = vk9Var.f;
            } else {
                TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
                tL_messagePeerReaction.reaction = tL_reactionCustomEmoji;
                tL_reactionCustomEmoji.document_id = vk9Var.g;
            }
        }
        this.H = true;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        if (P4(r6.document) != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
    
        if ((((org.telegram.tgnet.TLRPC.TL_messageExtendedMediaPreview) r6).flags & 4) != 0) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(boolean z) {
        boolean z2;
        String str;
        TLRPC.Message message;
        String str2;
        String str3;
        int i;
        String str4;
        String str5;
        int parseInt;
        TLRPC.MessageMedia f;
        byc bycVar = this.r0;
        boolean z3 = bycVar != null && bycVar.P;
        TLRPC.Message message2 = this.k;
        if (message2.message == null) {
            return;
        }
        if ((message2.id >= 0 && !d3()) || this.k.params == null) {
            return;
        }
        TLRPC.MessageMedia n1 = n1(this);
        if (!z && !Q4(this.k) && !Q3() && !l4() && !R4()) {
            if ((n1 instanceof TLRPC.TL_messageMediaPaidMedia) && n1.extended_media.size() == 1) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = n1.extended_media.get(0);
                if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
                    TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    }
                } else if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
                }
                if (!z2 && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
                    str5 = this.k.params.get("pollMediaIndex");
                    if (str5 != null) {
                        try {
                            parseInt = Integer.parseInt(str5);
                        } catch (Throwable unused) {
                        }
                        f = ww8.f((TLRPC.TL_messageMediaPoll) n1, parseInt);
                        if (f != null && P4(f.document)) {
                            z2 = true;
                        }
                    }
                    parseInt = -1;
                    f = ww8.f((TLRPC.TL_messageMediaPoll) n1, parseInt);
                    if (f != null) {
                        z2 = true;
                    }
                }
                str = this.k.params.get("ve");
                if (str != null && z2) {
                    byc bycVar2 = new byc();
                    this.r0 = bycVar2;
                    if (str.length() >= 6) {
                        try {
                            String[] split = str.split("_");
                            if (split.length >= 12) {
                                bycVar2.a = Long.parseLong(split[1]);
                                bycVar2.b = Long.parseLong(split[2]);
                                bycVar2.g = Integer.parseInt(split[3]);
                                bycVar2.h = Integer.parseInt(split[4]);
                                bycVar2.i = Integer.parseInt(split[5]);
                                bycVar2.m = Integer.parseInt(split[6]);
                                bycVar2.k = Integer.parseInt(split[7]);
                                bycVar2.l = Integer.parseInt(split[8]);
                                bycVar2.w = Long.parseLong(split[9]);
                                bycVar2.n = Integer.parseInt(split[10]);
                                bycVar2.p = Long.parseLong(split[11]);
                                bycVar2.u = bycVar2.m == -1;
                                if (split[12].startsWith("-")) {
                                    String substring = split[12].substring(1);
                                    if (substring.length() > 0) {
                                        SerializedData serializedData = new SerializedData(Utilities.v(substring));
                                        int readInt32 = serializedData.readInt32(false);
                                        if (readInt32 >= 3) {
                                            str3 = "_";
                                            bycVar2.c = serializedData.readInt64(false);
                                            bycVar2.j = serializedData.readInt32(false);
                                        } else {
                                            str3 = "_";
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            r07 r07Var = new r07();
                                            bycVar2.B = r07Var;
                                            r07Var.a = serializedData.readFloat(false);
                                            if (readInt32 >= 5) {
                                                bycVar2.B.b = serializedData.readFloat(false);
                                            }
                                            bycVar2.B.c = serializedData.readFloat(false);
                                            bycVar2.B.d = serializedData.readFloat(false);
                                            bycVar2.B.e = serializedData.readFloat(false);
                                            bycVar2.B.f = serializedData.readFloat(false);
                                            bycVar2.B.g = serializedData.readFloat(false);
                                            bycVar2.B.h = serializedData.readInt32(false);
                                            bycVar2.B.i = serializedData.readInt32(false);
                                            bycVar2.B.j = serializedData.readFloat(false);
                                            bycVar2.B.k = serializedData.readFloat(false);
                                            bycVar2.B.l = serializedData.readFloat(false);
                                            bycVar2.B.m = serializedData.readFloat(false);
                                            bycVar2.B.n = serializedData.readInt32(false);
                                            bycVar2.B.o = serializedData.readFloat(false);
                                            bycVar2.B.q = serializedData.readFloat(false);
                                            bycVar2.B.r = new PointF(serializedData.readFloat(false), serializedData.readFloat(false));
                                            bycVar2.B.s = serializedData.readFloat(false);
                                            bycVar2.B.t = serializedData.readFloat(false);
                                            int i2 = 0;
                                            while (i2 < 4) {
                                                r07 r07Var2 = bycVar2.B;
                                                ho8 ho8Var = i2 == 0 ? (ho8) r07Var2.p.b : i2 == 1 ? (ho8) r07Var2.p.c : i2 == 2 ? (ho8) r07Var2.p.d : (ho8) r07Var2.p.e;
                                                ho8Var.a = serializedData.readFloat(false);
                                                ho8Var.b = serializedData.readFloat(false);
                                                ho8Var.c = serializedData.readFloat(false);
                                                ho8Var.d = serializedData.readFloat(false);
                                                ho8Var.e = serializedData.readFloat(false);
                                                i2++;
                                            }
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            bycVar2.C = new String(serializedData.readByteArray(false));
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            int readInt322 = serializedData.readInt32(false);
                                            bycVar2.H = new ArrayList(readInt322);
                                            for (int i3 = 0; i3 < readInt322; i3++) {
                                                bycVar2.H.add(new zxc(serializedData, false, false));
                                            }
                                            bycVar2.J = serializedData.readByte(false) == 1;
                                        }
                                        if (readInt32 >= 2 && serializedData.readByte(false) != 0) {
                                            h07 h07Var = new h07();
                                            bycVar2.I = h07Var;
                                            h07Var.a = serializedData.readFloat(false);
                                            bycVar2.I.b = serializedData.readFloat(false);
                                            bycVar2.I.e = serializedData.readFloat(false);
                                            bycVar2.I.f = serializedData.readFloat(false);
                                            bycVar2.I.c = serializedData.readFloat(false);
                                            bycVar2.I.d = serializedData.readFloat(false);
                                            bycVar2.I.i = serializedData.readInt32(false);
                                            bycVar2.I.j = serializedData.readInt32(false);
                                            bycVar2.I.k = serializedData.readInt32(false);
                                            if (readInt32 >= 4) {
                                                bycVar2.I.l = serializedData.readBool(false);
                                            }
                                        }
                                        if (readInt32 >= 6) {
                                            serializedData.readInt32(false);
                                        }
                                        if (readInt32 >= 7) {
                                            bycVar2.K = serializedData.readBool(false);
                                            bycVar2.a0 = serializedData.readBool(false);
                                        }
                                        if (readInt32 >= 8 && serializedData.readByte(false) != 0) {
                                            bycVar2.D = new String(serializedData.readByteArray(false));
                                        }
                                        if (readInt32 >= 9) {
                                            bycVar2.v = serializedData.readFloat(false);
                                        }
                                        if (readInt32 >= 10) {
                                            bycVar2.O = serializedData.readBool(false);
                                        }
                                        if (readInt32 >= 11 && serializedData.readInt32(false) == -559038737) {
                                            bycVar2.M = new po2(serializedData.readString(false));
                                            bycVar2.N = new ArrayList();
                                            for (int i4 = 0; i4 < bycVar2.M.e.size(); i4++) {
                                                ayc aycVar = new ayc();
                                                aycVar.r = (oo2) bycVar2.M.e.get(i4);
                                                aycVar.readParams(serializedData, false);
                                                bycVar2.N.add(aycVar);
                                            }
                                        }
                                        serializedData.cleanup();
                                    } else {
                                        str3 = "_";
                                    }
                                    i = 13;
                                } else {
                                    str3 = "_";
                                    i = 12;
                                }
                                while (i < split.length) {
                                    if (bycVar2.o == null) {
                                        bycVar2.o = split[i];
                                        str4 = str3;
                                    } else {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(bycVar2.o);
                                        str4 = str3;
                                        sb.append(str4);
                                        sb.append(split[i]);
                                        bycVar2.o = sb.toString();
                                    }
                                    i++;
                                    str3 = str4;
                                }
                            }
                            this.r0.s = l4();
                            this.r0.P = z3;
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                    }
                    this.r0 = null;
                }
                message = this.k;
                if (message.send_state != 3 || (str2 = message.params.get("prevMedia")) == null) {
                    return;
                }
                SerializedData serializedData2 = new SerializedData(Base64.decode(str2, 0));
                this.D1 = TLRPC.MessageMedia.TLdeserialize(serializedData2, serializedData2.readInt32(false), false);
                this.C1 = serializedData2.readString(false);
                this.G1 = serializedData2.readString(false);
                int readInt323 = serializedData2.readInt32(false);
                this.F1 = new ArrayList(readInt323);
                for (int i5 = 0; i5 < readInt323; i5++) {
                    this.F1.add(TLRPC.MessageEntity.TLdeserialize(serializedData2, serializedData2.readInt32(false), false));
                }
                serializedData2.cleanup();
                return;
            }
            z2 = false;
            if (!z2) {
                str5 = this.k.params.get("pollMediaIndex");
                if (str5 != null) {
                }
                parseInt = -1;
                f = ww8.f((TLRPC.TL_messageMediaPoll) n1, parseInt);
                if (f != null) {
                }
            }
            str = this.k.params.get("ve");
            if (str != null) {
                byc bycVar22 = new byc();
                this.r0 = bycVar22;
                if (str.length() >= 6) {
                }
                this.r0 = null;
            }
            message = this.k;
            if (message.send_state != 3) {
                return;
            } else {
                return;
            }
        }
        z2 = true;
        if (!z2) {
        }
        str = this.k.params.get("ve");
        if (str != null) {
        }
        message = this.k;
        if (message.send_state != 3) {
        }
    }

    public final ArrayList P0() {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message = this.k;
        if (message == null) {
            return null;
        }
        boolean z = this.M2;
        boolean z2 = this.L2;
        if (z) {
            if (z2 && (tL_textWithEntities = message.translatedSummaryText) != null) {
                return tL_textWithEntities.entities;
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = message.summaryText;
            if (tL_textWithEntities2 != null) {
                return tL_textWithEntities2.entities;
            }
            return null;
        }
        if (!z2) {
            return message.entities;
        }
        if (message.voiceTranscriptionOpen) {
            TLRPC.TL_textWithEntities tL_textWithEntities3 = message.translatedVoiceTranscription;
            if (tL_textWithEntities3 != null) {
                return tL_textWithEntities3.entities;
            }
            return null;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities4 = message.translatedText;
        if (tL_textWithEntities4 != null) {
            return tL_textWithEntities4.entities;
        }
        return null;
    }

    public final CharSequence P1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence A5;
        TLRPC.Message message = this.k;
        if (message == null) {
            return "";
        }
        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
        int i = this.K1;
        if (messageReplyHeader == null) {
            boolean y = gl3.y(B0(message));
            TLRPC.Message message2 = this.k;
            if (y) {
                A5 = z5(i, B0(message2));
                charSequence2 = A5;
                charSequence = null;
            } else {
                charSequence = z5(i, B0(message2));
                charSequence2 = null;
            }
        } else {
            if (messageReplyHeader.reply_from != null) {
                TLRPC.Peer peer = messageReplyHeader.reply_to_peer_id;
                boolean z = peer == null || gl3.n(peer) != B0(this.k);
                TLRPC.MessageFwdHeader messageFwdHeader = this.k.reply_to.reply_from;
                TLRPC.Peer peer2 = messageFwdHeader.from_id;
                if (peer2 == null) {
                    TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                    if (peer3 != null) {
                        if (peer3 instanceof TLRPC.TL_peerUser) {
                            charSequence = A5(i, peer3, z);
                        } else {
                            A5 = A5(i, peer3, z);
                            charSequence2 = A5;
                            charSequence = null;
                        }
                    } else if (!TextUtils.isEmpty(messageFwdHeader.from_name)) {
                        charSequence = z ? new SpannableStringBuilder(o6()).append((CharSequence) " ").append((CharSequence) this.k.reply_to.reply_from.from_name) : new SpannableStringBuilder(this.k.reply_to.reply_from.from_name);
                    }
                    charSequence2 = null;
                } else if (peer2 instanceof TLRPC.TL_peerUser) {
                    charSequence = A5(i, peer2, z);
                    charSequence2 = null;
                } else {
                    A5 = A5(i, peer2, z);
                    charSequence2 = A5;
                    charSequence = null;
                }
            }
            charSequence = null;
            charSequence2 = null;
        }
        TLRPC.Peer peer4 = this.k.reply_to.reply_to_peer_id;
        if (peer4 != null && gl3.n(peer4) != B0(this.k)) {
            TLRPC.Peer peer5 = this.k.reply_to.reply_to_peer_id;
            boolean z2 = peer5 instanceof TLRPC.TL_peerUser;
            if (z2) {
                charSequence = A5(i, peer5, true);
            } else {
                charSequence2 = A5(i, peer5, !z2);
            }
        }
        ug7 ug7Var = this.C;
        if (ug7Var != null) {
            if (gl3.y(ug7Var.U1())) {
                if (charSequence2 == null) {
                    charSequence2 = z5(i, this.C.U1());
                }
            } else if (charSequence == null) {
                charSequence = z5(i, this.C.U1());
            }
        }
        return charSequence2 != null ? charSequence != null ? new SpannableStringBuilder(charSequence).append((CharSequence) " ").append(charSequence2) : charSequence2 : charSequence != null ? charSequence : on6.M0(2131748461, null);
    }

    public final void P5() {
        this.k.unread = false;
    }

    public final void Q() {
        if (this.p0 != null) {
            if ((hwa.o() == 2 || u2()) && this.I1 == null) {
                try {
                    String str = l4() ? "br" : "b";
                    int size = this.p0.size();
                    for (int i = 0; i < size; i++) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.p0.get(i);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            this.I1 = new BitmapDrawable(a.b.getResources(), py5.B(str, photoSize.bytes));
                            return;
                        }
                    }
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
            }
        }
    }

    public final int Q0() {
        if (h3(this.k)) {
            return S(this.k.id);
        }
        return 0;
    }

    public final boolean Q3() {
        return o1(this.k) != null && R3(I0());
    }

    public final void Q5(long j) {
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.MessageReactor> arrayList;
        TLRPC.Message message = this.k;
        if (message == null || (tL_messageReactions = message.reactions) == null || (arrayList = tL_messageReactions.top_reactors) == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.MessageReactor messageReactor = arrayList.get(i);
            i++;
            TLRPC.MessageReactor messageReactor2 = messageReactor;
            if (messageReactor2 != null && messageReactor2.my) {
                boolean z = j == 2666000;
                messageReactor2.anonymous = z;
                int i2 = messageReactor2.flags;
                if (z) {
                    messageReactor2.flags = i2 & (-9);
                    messageReactor2.peer_id = null;
                } else {
                    messageReactor2.flags = i2 | 8;
                    messageReactor2.peer_id = ep7.s1(this.K1).y1(j);
                }
            }
        }
    }

    public final String R0() {
        String T0 = T0();
        int lastIndexOf = T0.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? T0.substring(lastIndexOf + 1) : null;
        if (substring == null || substring.length() == 0) {
            substring = F0().mime_type;
        }
        if (substring == null) {
            substring = "";
        }
        return substring.toUpperCase();
    }

    public final z5a R1(int i) {
        TL_videomessage.TL_videoMessageDisplayMetadata j2 = j2();
        if (j2 == null) {
            return null;
        }
        if (i <= 0) {
            i = 30;
        }
        if (this.d3 != j2 || this.e3 != i) {
            this.d3 = j2;
            this.e3 = i;
            TLRPC.TL_documentAttributeVideo Q1 = Q1(F0());
            this.c3 = Q1 != null ? z5a.c(j2, Q1.w, Q1.h, i) : null;
        }
        return this.c3;
    }

    public final boolean R2() {
        int i = this.D;
        return i == 13 || i == 15 || i == 19;
    }

    public final boolean R4() {
        return F0() != null && T4(F0());
    }

    public final void R5(String str, boolean z) {
        String str2;
        int indexOf;
        if (TextUtils.isEmpty(str)) {
            this.a2 = null;
            this.c2 = null;
            this.b2 = true;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String lowerCase = str.trim().toLowerCase();
        String[] split = lowerCase.split("[^\\p{L}#$]+");
        ArrayList arrayList2 = new ArrayList();
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader != null && !TextUtils.isEmpty(messageReplyHeader.quote_text)) {
            String lowerCase2 = this.k.reply_to.quote_text.trim().toLowerCase();
            if (lowerCase2.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                r2(arrayList, split, true, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase2.split("[^\\p{L}#$]+")));
        }
        if (!TextUtils.isEmpty(this.k.message)) {
            String lowerCase3 = this.k.message.trim().toLowerCase();
            if (lowerCase3.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                r2(arrayList, split, false, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase3.split("[^\\p{L}#$]+")));
        }
        if (F0() != null) {
            String lowerCase4 = kj4.C(F0()).toLowerCase();
            if (lowerCase4.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
            arrayList2.addAll(Arrays.asList(lowerCase4.split("[^\\p{L}#$]+")));
        }
        if ((o1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && (o1(this.k).webpage instanceof TLRPC.TL_webPage)) {
            TLRPC.WebPage webPage = o1(this.k).webpage;
            String str3 = webPage.title;
            if (str3 == null) {
                str3 = webPage.site_name;
            }
            if (str3 != null) {
                String lowerCase5 = str3.toLowerCase();
                if (lowerCase5.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                    arrayList.add(lowerCase);
                }
                arrayList2.addAll(Arrays.asList(lowerCase5.split("[^\\p{L}#$]+")));
            }
        }
        String x1 = x1(true);
        if (x1 != null) {
            String lowerCase6 = x1.toLowerCase();
            if (lowerCase6.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
            arrayList2.addAll(Arrays.asList(lowerCase6.split("[^\\p{L}#$]+")));
        }
        for (String str4 : split) {
            if (str4.length() >= 2) {
                for (int i = 0; i < arrayList2.size(); i++) {
                    if (!arrayList.contains(arrayList2.get(i)) && (indexOf = (str2 = (String) arrayList2.get(i)).indexOf(str4.charAt(0))) >= 0) {
                        int max = Math.max(str4.length(), str2.length());
                        if (indexOf != 0) {
                            str2 = str2.substring(indexOf);
                        }
                        int min = Math.min(str4.length(), str2.length());
                        int i2 = 0;
                        for (int i3 = 0; i3 < min && str2.charAt(i3) == str4.charAt(i3); i3++) {
                            i2++;
                        }
                        if (i2 / max >= 0.5d) {
                            arrayList.add((String) arrayList2.get(i));
                        }
                    }
                }
            }
        }
        r2(arrayList, split, false, z);
    }

    public final TLRPC.TL_factCheck S0() {
        TLRPC.TL_factCheck tL_factCheck;
        bf4 b = bf4.b(this.K1);
        LongSparseArray longSparseArray = b.c;
        LongSparseArray longSparseArray2 = b.b;
        TLRPC.Message message = this.k;
        if (message == null || (tL_factCheck = message.factcheck) == null) {
            return null;
        }
        if (!tL_factCheck.need_check) {
            if (longSparseArray2.get(tL_factCheck.hash) == null) {
                TLRPC.TL_factCheck tL_factCheck2 = this.k.factcheck;
                longSparseArray2.put(tL_factCheck2.hash, tL_factCheck2);
                TLRPC.TL_factCheck tL_factCheck3 = this.k.factcheck;
                int i = b.a;
                if (tL_factCheck3 != null) {
                    sr7 a0 = sr7.a0(i);
                    a0.a.b(new s34(a0, tL_factCheck3, (byte) 13));
                    if (!b.f) {
                        b.f = true;
                        sr7 a02 = sr7.a0(i);
                        a02.a.b(new qp7(a02, (byte) 9));
                    }
                }
            }
            return this.k.factcheck;
        }
        long B0 = B0(message);
        int f1 = f1();
        long j = this.k.factcheck.hash;
        af4 af4Var = new af4(B0, f1, j);
        if (f1 < 0) {
            return null;
        }
        TLRPC.TL_factCheck tL_factCheck4 = (TLRPC.TL_factCheck) longSparseArray2.get(j);
        if (tL_factCheck4 != null) {
            this.k.factcheck = tL_factCheck4;
            return tL_factCheck4;
        }
        if (b.d.contains(af4Var)) {
            return this.k.factcheck;
        }
        HashMap hashMap = (HashMap) longSparseArray.get(B0);
        if (hashMap == null) {
            hashMap = new HashMap();
            longSparseArray.put(B0, hashMap);
        }
        if (!hashMap.containsKey(af4Var)) {
            hashMap.put(af4Var, new sd(b, af4Var, this, (byte) 17));
            b24 b24Var = b.e;
            cm.r(b24Var);
            cm.g3(b24Var, 80L);
        }
        return this.k.factcheck;
    }

    public final long S1() {
        return T1(ztc.h(this.K1).e(), this.k);
    }

    public boolean S3() {
        return this.k.out;
    }

    public final void S5() {
        int i;
        int i2 = this.D;
        this.D = 1000;
        this.S = (byte) 0;
        boolean v4 = v4();
        int i3 = this.K1;
        if (v4) {
            this.D = 0;
        } else {
            if (this.h1) {
                this.U = ed2.a;
                this.D = 27;
                this.i1 = ep7.s1(i3).d4.getBoolean("c" + B0(this.k) + "_rec", true);
            } else {
                TLRPC.Message message = this.k;
                if (!(message instanceof TLRPC.TL_message) && !(message instanceof TLRPC.TL_messageForwarded_old2)) {
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = this.L1;
                    if (tL_channelAdminLogEvent != null) {
                        TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                        if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeWallpaper) {
                            TLRPC.TL_channelAdminLogEventActionChangeWallpaper tL_channelAdminLogEventActionChangeWallpaper = (TLRPC.TL_channelAdminLogEventActionChangeWallpaper) channelAdminLogEventAction;
                            this.U = ed2.b;
                            TLRPC.WallPaper wallPaper = tL_channelAdminLogEventActionChangeWallpaper.new_value;
                            if ((wallPaper instanceof TLRPC.TL_wallPaperNoFile) && wallPaper.id == 0 && wallPaper.settings == null) {
                                this.D = 10;
                            } else {
                                this.D = 22;
                                ArrayList arrayList = new ArrayList();
                                this.p0 = arrayList;
                                TLRPC.Document document = tL_channelAdminLogEventActionChangeWallpaper.new_value.document;
                                if (document != null) {
                                    arrayList.addAll(document.thumbs);
                                    this.n0 = tL_channelAdminLogEventActionChangeWallpaper.new_value.document;
                                }
                            }
                        }
                    }
                    if (message instanceof TLRPC.TL_messageService) {
                        TLRPC.MessageAction messageAction = message.action;
                        if ((messageAction instanceof TLRPC.TL_messageActionChangeCreator) || (messageAction instanceof TLRPC.TL_messageActionNewCreatorPending) || (messageAction instanceof TLRPC.TL_messageActionManagedBotCreated)) {
                            this.U = ed2.b;
                            this.D = 10;
                        } else if (messageAction instanceof TLRPC.TL_messageActionSetSameChatWallPaper) {
                            this.U = ed2.b;
                            this.D = 10;
                        } else if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                            this.U = ed2.b;
                            this.D = 22;
                            TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) messageAction;
                            ArrayList arrayList2 = new ArrayList();
                            this.p0 = arrayList2;
                            TLRPC.Document document2 = tL_messageActionSetChatWallPaper.wallpaper.document;
                            if (document2 != null) {
                                arrayList2.addAll(document2.thumbs);
                                this.n0 = tL_messageActionSetChatWallPaper.wallpaper.document;
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionSuggestProfilePhoto) {
                            this.U = ed2.b;
                            this.D = 21;
                            ArrayList arrayList3 = new ArrayList();
                            this.p0 = arrayList3;
                            arrayList3.addAll(this.k.action.photo.sizes);
                            this.n0 = this.k.action.photo;
                        } else if (messageAction instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                            this.D = 0;
                        } else {
                            boolean z = messageAction instanceof TLRPC.TL_messageActionGiftCode;
                            if (z && ((TLRPC.TL_messageActionGiftCode) messageAction).boost_peer != null) {
                                this.U = ed2.b;
                                this.D = 25;
                            } else if ((messageAction instanceof TLRPC.TL_messageActionGiftPremium) || z) {
                                this.U = ed2.b;
                                this.D = 18;
                            } else if ((messageAction instanceof TLRPC.TL_messageActionGiftStars) || (messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionPrizeStars) || (((messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) && ((TLRPC.TL_messageActionStarGiftUnique) messageAction).refunded) || (messageAction instanceof TLRPC.TL_messageActionGiftTon))) {
                                this.U = ed2.b;
                                this.D = 30;
                            } else if ((messageAction instanceof TLRPC.TL_messageActionChatEditPhoto) || (messageAction instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                this.U = ed2.b;
                                this.D = 11;
                            } else if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                                TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                                if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                                    this.U = ed2.b;
                                    this.D = 10;
                                } else {
                                    this.U = ed2.y;
                                    this.D = -1;
                                }
                            } else if (messageAction instanceof TLRPC.TL_messageActionHistoryClear) {
                                this.U = ed2.y;
                                this.D = -1;
                            } else if ((messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
                                this.D = 16;
                            } else if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && (((TLRPC.TL_messageActionSetChatTheme) messageAction).theme instanceof TLRPC.TL_chatThemeUniqueGift)) {
                                this.D = 31;
                                this.U = ed2.b;
                            } else if (r78.o(message)) {
                                this.D = 10;
                                this.U = ed2.b;
                            } else {
                                TLRPC.MessageAction messageAction2 = this.k.action;
                                if ((messageAction2 instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) || (messageAction2 instanceof TLRPC.TL_messageActionStarGiftOnchainOffer)) {
                                    this.D = 33;
                                    this.U = ed2.b;
                                } else if ((messageAction2 instanceof TLRPC.TL_messageActionChangeCommunity) && ((TLRPC.TL_messageActionChangeCommunity) messageAction2).community_id != 0) {
                                    this.D = 37;
                                    this.U = ed2.b;
                                } else if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftPurchaseOfferDeclined) {
                                    this.D = 34;
                                    this.U = ed2.b;
                                } else if (messageAction2 instanceof TLRPC.TL_messageActionSuggestBirthday) {
                                    this.D = 32;
                                    this.U = ed2.b;
                                } else if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                    this.D = 35;
                                    this.U = ed2.b;
                                } else {
                                    this.U = ed2.b;
                                    this.D = 10;
                                }
                            }
                        }
                    }
                } else if (o1(message) instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.U = ed2.s;
                    this.D = 38;
                } else if (this.G0) {
                    this.D = 0;
                } else {
                    TLRPC.Message message2 = this.k;
                    if (message2.rich_message != null || (o1(message2) instanceof TLRPC.TL_messageMediaWidget)) {
                        this.D = 36;
                    } else if (this.n == null && this.o == null) {
                        TLRPC.Message message3 = this.k;
                        if (message3.media instanceof TLRPC.TL_messageMediaPaidMedia) {
                            this.D = 29;
                        } else if (L3(message3, false) && !Y2() && !v4() && this.P1 >= 1 && !this.O1 && this.k != null && !y2()) {
                            this.D = 19;
                        } else if (K3()) {
                            this.D = 0;
                            if (TextUtils.isEmpty(this.v) && this.T == 0) {
                                this.v = "";
                            }
                        } else if (u2()) {
                            this.D = 20;
                        } else if (o1(this.k).ttl_seconds != 0 && ((o1(this.k).photo instanceof TLRPC.TL_photoEmpty) || (I0() instanceof TLRPC.TL_documentEmpty) || (((o1(this.k) instanceof TLRPC.TL_messageMediaDocument) && I0() == null) || this.I0))) {
                            this.U = ed2.b;
                            this.D = 10;
                        } else if (o1(this.k) instanceof TLRPC.TL_messageMediaGiveaway) {
                            this.D = 26;
                        } else if (o1(this.k) instanceof TLRPC.TL_messageMediaGiveawayResults) {
                            this.D = 28;
                        } else if (o1(this.k) instanceof TLRPC.TL_messageMediaDice) {
                            this.D = 15;
                            if (o1(this.k).document == null) {
                                o1(this.k).document = new TLRPC.TL_document();
                                o1(this.k).document.file_reference = new byte[0];
                                o1(this.k).document.mime_type = "application/x-tgsdice";
                                o1(this.k).document.dc_id = TLObject.FLAG_31;
                                o1(this.k).document.id = -2147483648L;
                                TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = new TLRPC.TL_documentAttributeImageSize();
                                tL_documentAttributeImageSize.w = 512;
                                tL_documentAttributeImageSize.h = 512;
                                o1(this.k).document.attributes.add(tL_documentAttributeImageSize);
                            }
                        } else {
                            boolean z2 = o1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
                            TLRPC.Message message4 = this.k;
                            if (z2) {
                                this.D = Q4(message4) ? 3 : 1;
                            } else if ((o1(message4) instanceof TLRPC.TL_messageMediaGeo) || (o1(this.k) instanceof TLRPC.TL_messageMediaVenue) || (o1(this.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                                this.D = 4;
                            } else if (l4()) {
                                this.D = 5;
                            } else if (Q4(this.k)) {
                                this.D = 3;
                            } else if (W4(this.k)) {
                                this.D = 2;
                            } else if (N3()) {
                                this.D = 14;
                            } else if (o1(this.k) instanceof TLRPC.TL_messageMediaContact) {
                                this.D = 12;
                            } else if ((o1(this.k) instanceof TLRPC.TL_messageMediaPoll) || (o1(this.k) instanceof TLRPC.TL_messageMediaToDo)) {
                                this.D = 17;
                                this.x1 = new ArrayList();
                            } else if (o1(this.k) instanceof TLRPC.TL_messageMediaUnsupported) {
                                this.D = 0;
                            } else if (o1(this.k) instanceof TLRPC.TL_messageMediaDocument) {
                                TLRPC.Document I0 = I0();
                                if (I0 == null || I0.mime_type == null) {
                                    this.D = 9;
                                } else if (x3(I0, E2())) {
                                    this.D = 8;
                                } else if (x4()) {
                                    this.D = 13;
                                } else if (O2()) {
                                    this.D = 15;
                                } else {
                                    this.D = 9;
                                }
                            } else if (o1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                                this.D = 0;
                            } else if (o1(this.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                this.D = 0;
                            } else if (o1(this.k) instanceof TLRPC.TL_messageMediaStory) {
                                int i4 = o1(this.k).via_mention ? 24 : 23;
                                this.D = i4;
                                if (i4 == 24) {
                                    this.U = ed2.b;
                                }
                            }
                        }
                    } else if (x4()) {
                        this.D = 13;
                    } else {
                        this.D = 15;
                    }
                }
            }
        }
        if (i2 == 1000 || i2 == (i = this.D) || i == 19) {
            return;
        }
        i6(ep7.s1(i3).d, ep7.s1(i3).b, null, null);
        r0(false);
    }

    public final boolean T(ug7 ug7Var) {
        return ug7Var != null && f1() == ug7Var.f1() && B0(this.k) == B0(ug7Var.k);
    }

    public final String T0() {
        return F0() != null ? kj4.s(null, F0()) : U0(this.k);
    }

    public boolean T3() {
        boolean z = true;
        if (this.u1) {
            return true;
        }
        Boolean bool = this.X2;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (i5(this.k) && !g5()) {
            this.X2 = Boolean.FALSE;
            return false;
        }
        long e = ztc.h(this.K1).e();
        if (this.n2 || B0(this.k) == e) {
            TLRPC.MessageFwdHeader messageFwdHeader = this.k.fwd_from;
            if (messageFwdHeader == null) {
                this.X2 = Boolean.TRUE;
                return true;
            }
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if ((peer == null || peer.user_id != e) && !messageFwdHeader.saved_out) {
                z = false;
            }
            this.X2 = Boolean.valueOf(z);
            return z;
        }
        TLRPC.Peer peer2 = this.k.peer_id;
        TLRPC.Chat chat = null;
        if (peer2 != null) {
            long j = peer2.channel_id;
            if (j != 0) {
                chat = w0(null, null, j);
            }
        }
        TLRPC.Message message = this.k;
        if (message.out) {
            TLRPC.Peer peer3 = message.from_id;
            if ((peer3 instanceof TLRPC.TL_peerUser) || ((peer3 instanceof TLRPC.TL_peerChannel) && !dg2.V(chat))) {
                TLRPC.Message message2 = this.k;
                if (!message2.post) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = message2.fwd_from;
                    if (messageFwdHeader2 == null) {
                        this.X2 = Boolean.TRUE;
                        return true;
                    }
                    TLRPC.Peer peer4 = messageFwdHeader2.saved_from_peer;
                    if (peer4 != null && peer4.user_id != e) {
                        z = false;
                    }
                    this.X2 = Boolean.valueOf(z);
                    return z;
                }
            }
        }
        this.X2 = Boolean.FALSE;
        return false;
    }

    public final long U1() {
        TLRPC.Peer peer;
        TLRPC.Message message = this.k;
        TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
        if (messageFwdHeader == null || (peer = messageFwdHeader.saved_from_peer) == null) {
            TLRPC.Peer peer2 = message.from_id;
            if (peer2 instanceof TLRPC.TL_peerUser) {
                return peer2.user_id;
            }
            if (peer2 instanceof TLRPC.TL_peerChannel) {
                return -peer2.channel_id;
            }
            if (peer2 instanceof TLRPC.TL_peerChat) {
                return -peer2.chat_id;
            }
            if (message.post) {
                return message.peer_id.channel_id;
            }
        } else {
            long j = peer.user_id;
            if (j != 0) {
                TLRPC.Peer peer3 = messageFwdHeader.from_id;
                return peer3 instanceof TLRPC.TL_peerUser ? peer3.user_id : j;
            }
            if (peer.channel_id != 0) {
                if (o4()) {
                    TLRPC.Peer peer4 = this.k.fwd_from.from_id;
                    if (peer4 instanceof TLRPC.TL_peerUser) {
                        return peer4.user_id;
                    }
                }
                TLRPC.MessageFwdHeader messageFwdHeader2 = this.k.fwd_from;
                TLRPC.Peer peer5 = messageFwdHeader2.from_id;
                return peer5 instanceof TLRPC.TL_peerChannel ? -peer5.channel_id : peer5 instanceof TLRPC.TL_peerChat ? -peer5.chat_id : -messageFwdHeader2.saved_from_peer.channel_id;
            }
            long j2 = peer.chat_id;
            if (j2 != 0) {
                TLRPC.Peer peer6 = messageFwdHeader.from_id;
                return peer6 instanceof TLRPC.TL_peerUser ? peer6.user_id : peer6 instanceof TLRPC.TL_peerChannel ? -peer6.channel_id : peer6 instanceof TLRPC.TL_peerChat ? -peer6.chat_id : -j2;
            }
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean U2() {
        TLRPC.Message message;
        if (!hwa.C0) {
            if (!this.Y2 && (message = this.k) != null && B0(message) != 0) {
                this.Y2 = true;
            }
            if (this.Y2 != 2 || hwa.D0) {
                return false;
            }
        }
        return true;
    }

    public final boolean U3() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        if (!message.paid_suggested_post_stars && !message.paid_suggested_post_ton) {
            return false;
        }
        int i = this.K1;
        return ((long) (ConnectionsManager.getInstance(i).getCurrentTime() - this.k.date)) < ep7.s1(i).q4.h.g(TimeUnit.SECONDS);
    }

    public final boolean U4() {
        return W4(this.k);
    }

    public final boolean U5() {
        if (!this.X1) {
            return false;
        }
        if (this.D == 5 || W4(this.k)) {
            return true;
        }
        if (!R2() || this.N1 == null) {
            return (this.v == null || this.N1 == null) ? false : true;
        }
        return true;
    }

    public final long V1() {
        a0d a0dVar = this.k3;
        if (a0dVar != null) {
            return a0dVar.g.size;
        }
        a0d a0dVar2 = this.l3;
        if (a0dVar2 != null) {
            return a0dVar2.g.size;
        }
        a0d a0dVar3 = this.m3;
        return a0dVar3 != null ? a0dVar3.g.size : q1(o1(this.k));
    }

    public final boolean V3() {
        return W3(this.k);
    }

    public final boolean V5() {
        return !this.j2;
    }

    public final String W0() {
        return I0() != null ? kj4.s(null, I0()) : U0(this.k);
    }

    public final long W1() {
        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome;
        TLRPC.MessageMedia o1 = o1(this.k);
        if (!(o1 instanceof TLRPC.TL_messageMediaDice) || (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o1).game_outcome) == null) {
            return 0L;
        }
        long j = tL_messages_emojiGameOutcome.ton_amount;
        return j > 0 ? j : -tL_messages_emojiGameOutcome.stake_ton_amount;
    }

    public final boolean W2() {
        return this.k.media_unread;
    }

    public final boolean W5() {
        if (v4()) {
            return false;
        }
        int i = this.D;
        return i == 13 || i == 15 || i == 5 || i == 19 || l3();
    }

    public final Long X0() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message = this.k;
        if (message == null || (messageFwdHeader = message.fwd_from) == null || (peer = messageFwdHeader.from_id) == null) {
            return null;
        }
        return Long.valueOf(gl3.n(peer));
    }

    public final String X1() {
        TLRPC.Document I0 = I0();
        if (I0 == null) {
            return null;
        }
        ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
            i++;
            TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
            if (documentAttribute2 instanceof TLRPC.TL_documentAttributeSticker) {
                return documentAttribute2.alt;
            }
        }
        return null;
    }

    public final boolean X2() {
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        TLRPC.UserFull Y1;
        TLRPC.WallPaper wallPaper;
        return (!c5() || (message = this.k) == null || (messageAction = message.action) == null || messageAction.wallpaper == null || (Y1 = ep7.s1(this.K1).Y1(B0(this.k))) == null || (wallPaper = Y1.wallpaper) == null || !Y1.wallpaper_overridden || this.k.action.wallpaper.id != wallPaper.id) ? false : true;
    }

    public final boolean X3() {
        return this.D == 17 && (o1(this.k) instanceof TLRPC.TL_messageMediaPoll);
    }

    public final boolean X4() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        return W4(this.k) && (message = this.k) != null && (messageMedia = message.media) != null && messageMedia.ttl_seconds == Integer.MAX_VALUE;
    }

    public final boolean X5() {
        return Y5(this.k);
    }

    public final TLObject Y0() {
        Long X0 = X0();
        if (X0 == null) {
            return null;
        }
        return ep7.s1(this.K1).b2(X0.longValue());
    }

    public final String Y1() {
        TLRPC.Document F0 = F0();
        if (F0 == null) {
            return null;
        }
        for (int i = 0; i < F0.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                String str = documentAttribute.alt;
                if (str != null && str.length() > 0) {
                    return documentAttribute.alt;
                }
                return null;
            }
        }
        return null;
    }

    public final boolean Y2() {
        return o1(this.k) instanceof TLRPC.TL_messageMediaDice;
    }

    public final boolean Y4() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        if (!W4(message) && (!l4() || !nlc.p(this))) {
            return false;
        }
        TLRPC.Message message2 = this.k;
        if (!message2.voiceTranscriptionOpen || message2.voiceTranscription == null) {
            return false;
        }
        return message2.voiceTranscriptionFinal || nlc.o(this);
    }

    public final String Z0() {
        TLRPC.MessageFwdHeader messageFwdHeader = this.k.fwd_from;
        if (messageFwdHeader == null) {
            return null;
        }
        TLRPC.Peer peer = messageFwdHeader.from_id;
        boolean z = peer instanceof TLRPC.TL_peerChannel;
        int i = this.K1;
        if (z) {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
            if (M0 != null) {
                return M0.title;
            }
            return null;
        }
        if (peer instanceof TLRPC.TL_peerChat) {
            TLRPC.Chat M02 = ep7.s1(i).M0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
            if (M02 != null) {
                return M02.title;
            }
            return null;
        }
        if (peer instanceof TLRPC.TL_peerUser) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(this.k.fwd_from.from_id.user_id));
            if (X1 != null) {
                return muc.r(X1);
            }
            return null;
        }
        String str = messageFwdHeader.from_name;
        if (str != null) {
            return str;
        }
        return null;
    }

    public final TLRPC.WebPage Z1() {
        if (!D4()) {
            return null;
        }
        TLRPC.TL_webPage tL_webPage = this.f3;
        if (tL_webPage != null) {
            return tL_webPage;
        }
        TLRPC.TL_webPage tL_webPage2 = new TLRPC.TL_webPage();
        tL_webPage2.type = "telegram_story";
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory = new TLRPC.TL_webPageAttributeStory();
        tL_webPageAttributeStory.id = this.k.media.id;
        tL_webPageAttributeStory.peer = ep7.s1(this.K1).y1(this.k.media.user_id);
        TL_stories.StoryItem storyItem = this.k.media.storyItem;
        if (storyItem != null) {
            tL_webPageAttributeStory.flags |= 1;
            tL_webPageAttributeStory.storyItem = storyItem;
        }
        tL_webPage2.attributes.add(tL_webPageAttributeStory);
        this.f3 = tL_webPage2;
        return tL_webPage2;
    }

    public final boolean Z2() {
        return (I0() == null || Q4(this.k) || N3() || W4(this.k) || R2()) ? false : true;
    }

    public final boolean Z5() {
        TLRPC.Message message = this.k;
        return (message == null || message.peer_id == null || S3() || v4() || !ep7.s1(this.K1).O2(B0(this.k))) ? false : true;
    }

    public final long a1() {
        return C1(this.k.from_id);
    }

    public final boolean a4() {
        if (o1(this.k) == null || !o1(this.k).nopremium) {
            return b4(F0());
        }
        return false;
    }

    public final boolean a5() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia o1 = o1(this.k);
        if (o1 instanceof TLRPC.TL_messageMediaPoll) {
            return b5((TLRPC.TL_messageMediaPoll) o1);
        }
        return false;
    }

    public final long b2() {
        int i = this.K1;
        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-B0(this.k)));
        return c2(i, this.k, dfe.b(dfe.b(dfe.b(0, 1, dg2.c0(M0)), 4, dg2.p0(M0)), 8, muc.w(ep7.s1(i).X1(Long.valueOf(B0(this.k))))));
    }

    public final void b6() {
        TLRPC.Message message;
        if (this.K2 || this.v == null || (message = this.k) == null || message.entities == null) {
            return;
        }
        TLRPC.Peer peer = message.from_id;
        if (peer instanceof TLRPC.TL_peerUser) {
            long j = peer.user_id;
            if (j == 777000 || j == 489000) {
                Pattern pattern = u3;
                if (pattern == null) {
                    pattern = Pattern.compile("[\\d\\-]{5,8}");
                    u3 = pattern;
                }
                try {
                    Matcher matcher = pattern.matcher(this.v);
                    if (matcher.find()) {
                        TLRPC.TL_messageEntitySpoiler tL_messageEntitySpoiler = new TLRPC.TL_messageEntitySpoiler();
                        tL_messageEntitySpoiler.offset = matcher.start();
                        tL_messageEntitySpoiler.length = matcher.end() - tL_messageEntitySpoiler.offset;
                        this.k.entities.add(tL_messageEntitySpoiler);
                    }
                } catch (Exception e) {
                    pj4.g(e, false);
                }
                this.K2 = true;
            }
        }
    }

    public final boolean c(CharSequence charSequence, boolean z, boolean z2) {
        if (charSequence == null) {
            return false;
        }
        if (!this.G0 && !(o1(this.k) instanceof TLRPC.TL_messageMediaUnsupported)) {
            return b(charSequence, P0(), T3(), true, z, z2, 0);
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityItalic tL_messageEntityItalic = new TLRPC.TL_messageEntityItalic();
        tL_messageEntityItalic.offset = 0;
        tL_messageEntityItalic.length = charSequence.length();
        arrayList.add(tL_messageEntityItalic);
        return b(charSequence, arrayList, T3(), true, z, z2, 0);
    }

    public final TLObject c1() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return null;
        }
        TLRPC.Peer peer = message.from_id;
        boolean z = peer instanceof TLRPC.TL_peerChannel_layer131;
        int i = this.K1;
        if (z || (peer instanceof TLRPC.TL_peerChannel)) {
            return ep7.s1(i).M0(Long.valueOf(this.k.from_id.channel_id));
        }
        if ((peer instanceof TLRPC.TL_peerUser_layer131) || (peer instanceof TLRPC.TL_peerUser)) {
            return ep7.s1(i).X1(Long.valueOf(this.k.from_id.user_id));
        }
        if ((peer instanceof TLRPC.TL_peerChat_layer131) || (peer instanceof TLRPC.TL_peerChat)) {
            return ep7.s1(i).M0(Long.valueOf(this.k.from_id.chat_id));
        }
        return null;
    }

    public final boolean c3() {
        TLRPC.Message message = this.k;
        return (message == null || (message.flags & 32768) == 0 || message.edit_date == 0 || message.edit_hide) ? false : true;
    }

    public final boolean c4() {
        TLRPC.MessageFwdHeader messageFwdHeader = this.k.fwd_from;
        return (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.from_name)) ? false : true;
    }

    public final boolean c5() {
        if (this.D == 22) {
            return true;
        }
        TLRPC.Message message = this.k;
        return message != null && (message.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper);
    }

    public final int c6() {
        d1a d1aVar = this.y2;
        if (d1aVar != null) {
            return d1aVar.t();
        }
        if (this.B2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.B2.size(); i2++) {
            int i3 = ((rg7) this.B2.get(i2)).f;
            rg7 rg7Var = (rg7) this.B2.get(i2);
            i += ((rg7Var.N && rg7Var.h()) ? rg7Var.J : rg7Var.w) + i3 + ((rg7) this.B2.get(i2)).h;
        }
        return i;
    }

    public final long d1() {
        long j = this.d;
        return j != 0 ? j : e1();
    }

    public final boolean d3() {
        TLRPC.Message message = this.k;
        return message.send_state == 3 && message.id > 0;
    }

    public final boolean d4() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia o1 = o1(this.k);
        if (o1 instanceof TLRPC.TL_messageMediaPoll) {
            return ((TLRPC.TL_messageMediaPoll) o1).poll.public_voters;
        }
        return false;
    }

    public final boolean d5() {
        TLRPC.Message message;
        if (!c5() || (message = this.k) == null) {
            return false;
        }
        TLRPC.MessageAction messageAction = message.action;
        return (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) && ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).for_both;
    }

    public final int d6(if2 if2Var) {
        if (this.B2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.B2.size(); i2++) {
            i += ((rg7) this.B2.get(i2)).l(if2Var) + ((rg7) this.B2.get(i2)).f + ((rg7) this.B2.get(i2)).h;
        }
        return i;
    }

    public final long e1() {
        long j = this.e;
        return j != 0 ? j : this.k.grouped_id;
    }

    public final boolean e3() {
        boolean z = o1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message = this.k;
        return z ? o1(message).photo.id == 0 : (o1(message) instanceof TLRPC.TL_messageMediaDocument) && o1(this.k).document.dc_id == 0;
    }

    public final boolean e4() {
        return f4(this.k);
    }

    public final boolean e5() {
        return o1(this.k) instanceof TLRPC.TL_messageMediaWebPage;
    }

    public final int e6() {
        d1a d1aVar = this.y2;
        if (d1aVar != null) {
            return d1aVar.t();
        }
        Integer num = this.W2;
        if (num != null) {
            return num.intValue();
        }
        if (this.B2 == null) {
            this.W2 = 0;
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.B2.size(); i2++) {
            int i3 = ((rg7) this.B2.get(i2)).f;
            rg7 rg7Var = (rg7) this.B2.get(i2);
            i += i3 + (rg7Var.N ? rg7Var.J : rg7Var.w) + ((rg7) this.B2.get(i2)).h;
        }
        this.W2 = Integer.valueOf(i);
        return i;
    }

    public final void f(int i, long j, boolean z) {
        TLRPC.Message message = this.k;
        if (message.reactions == null) {
            message.reactions = new TLRPC.TL_messageReactions();
            TLRPC.Message message2 = this.k;
            message2.reactions.reactions_as_tags = B0(message2) == ztc.h(this.K1).e();
            this.k.reactions.can_see_list = t3() || u3();
        }
        g(this.K1, this.k.reactions, i, j, z);
    }

    public final int f1() {
        TLRPC.Message message = this.k;
        int i = message.ephemeralAnchorMsgId;
        return i != 0 ? i : message.id;
    }

    public final boolean f3() {
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        TLRPC.MessageMedia messageMedia2;
        Boolean bool = this.U2;
        TLRPC.Message message = this.k;
        boolean z = false;
        if (bool != null) {
            return (message == null || (messageMedia2 = message.media) == null || messageMedia2.webpage == null || !bool.booleanValue()) ? false : true;
        }
        if (message != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(vjd.e(webPage.url))) {
            z = true;
        }
        this.U2 = Boolean.valueOf(z);
        return z;
    }

    public final boolean f5() {
        return (!(o1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || o1(this.k).webpage.document == null || x3(o1(this.k).webpage.document, false)) ? false : true;
    }

    public final void f6() {
        boolean z = !this.i1;
        SharedPreferences.Editor edit = ep7.s1(this.K1).d4.edit();
        String str = "c" + B0(this.k) + "_rec";
        this.i1 = z;
        edit.putBoolean(str, z).apply();
    }

    public final Spannable g0(TLRPC.TodoItem todoItem) {
        CharSequence h0 = h0(todoItem.title, T3());
        if (!(h0 instanceof Spannable)) {
            h0 = new SpannableStringBuilder(h0);
        }
        Spannable spannable = (Spannable) h0;
        spannable.setSpan(new drc("task?" + todoItem.id, 0), 0, h0.length(), 33);
        return spannable;
    }

    public final TLRPC.User g2(AbstractMap abstractMap, cu6 cu6Var, long j) {
        TLRPC.User user = abstractMap != null ? (TLRPC.User) abstractMap.get(Long.valueOf(j)) : cu6Var != null ? (TLRPC.User) cu6Var.f(j) : null;
        return user == null ? ep7.s1(this.K1).X1(Long.valueOf(j)) : user;
    }

    public final boolean g3() {
        return h3(this.k);
    }

    public final boolean g4() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia o1 = o1(this.k);
        if (o1 instanceof TLRPC.TL_messageMediaPoll) {
            return ((TLRPC.TL_messageMediaPoll) o1).poll.quiz;
        }
        return false;
    }

    public final boolean g5() {
        TLRPC.Message message = this.k;
        return h3(message) && message.ephemeralAnchorMsgId != 0;
    }

    public final boolean h4() {
        return (d3() || v4() || !u4() || h3(this.k) || l3() || !z()) ? false : true;
    }

    public final boolean h5() {
        return i5(this.k);
    }

    public final void h6() {
        int i = this.K1;
        i6(ep7.s1(i).d, ep7.s1(i).b, null, null);
    }

    public final boolean i() {
        TLRPC.Peer peer;
        if (!hwa.P0) {
            return false;
        }
        TLRPC.Message message = this.k;
        if (message != null && (peer = message.peer_id) != null && (peer.channel_id != 0 || peer.chat_id != 0)) {
            ep7 s1 = ep7.s1(this.K1);
            TLRPC.Peer peer2 = this.k.peer_id;
            long j = peer2.channel_id;
            if (j == 0) {
                j = peer2.chat_id;
            }
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
            if ((M0 == null || !M0.gigagroup) && M0 != null && ((dg2.C(M0.banned_rights, 8) || dg2.C(M0.default_banned_rights, 8)) && !dg2.N(M0))) {
                return false;
            }
        }
        return true;
    }

    public final TLRPC.InputStickerSet i1() {
        return k1(this.k);
    }

    public final boolean i3() {
        return j3(this.k);
    }

    public final boolean i4() {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        ug7 ug7Var = this.C;
        if ((ug7Var == null || !(ug7Var.k instanceof TLRPC.TL_messageEmpty)) && (messageReplyHeader = (message = this.k).reply_to) != null) {
            return ((messageReplyHeader.reply_to_msg_id == 0 && messageReplyHeader.reply_to_random_id == 0) || (message.flags & 8) == 0) ? false : true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:1507:0x279d, code lost:
    
        if (P4(r4.document) != false) goto L1490;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1508:0x27ae, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1528:0x27ac, code lost:
    
        if ((((org.telegram.tgnet.TLRPC.TL_messageExtendedMediaPreview) r5).flags & 4) != 0) goto L1490;
     */
    /* JADX WARN: Removed duplicated region for block: B:1434:0x25ac  */
    /* JADX WARN: Removed duplicated region for block: B:1452:0x2617  */
    /* JADX WARN: Removed duplicated region for block: B:1454:0x261b  */
    /* JADX WARN: Removed duplicated region for block: B:1634:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x09a1  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x09e4  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x09ac  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0a40  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0a64  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0f56  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x1130  */
    /* JADX WARN: Removed duplicated region for block: B:684:0x114c  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:703:0x11a9  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x11be  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x1206  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x1211  */
    /* JADX WARN: Removed duplicated region for block: B:811:0x1417  */
    /* JADX WARN: Removed duplicated region for block: B:831:0x14b6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x2a54  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i6(AbstractMap abstractMap, AbstractMap abstractMap2, cu6 cu6Var, cu6 cu6Var2) {
        TLRPC.User user;
        TLRPC.Chat w0;
        boolean z;
        String str;
        char c;
        String G;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String str2;
        String p;
        boolean V;
        TLRPC.Chat w02;
        TLRPC.TodoItem todoItem;
        String p2;
        String str3;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        long j;
        String str4;
        String str5;
        TLObject tLObject;
        TLRPC.Chat chat3;
        TLRPC.Chat chat4;
        TLRPC.Chat chat5;
        ArrayList<TLRPC.VideoSize> arrayList;
        CharSequence K5;
        int indexOf;
        SpannableStringBuilder V2;
        int i;
        TLObject tLObject2;
        TLRPC.Peer peer;
        TLRPC.Chat chat6;
        boolean z2;
        TLRPC.Chat chat7;
        String str6;
        boolean z3;
        TLRPC.Chat chat8;
        jk jkVar;
        jk jkVar2;
        TLRPC.Chat w03;
        char c2;
        String G2;
        String L0;
        TLRPC.Peer peer2 = this.k.from_id;
        if (peer2 instanceof TLRPC.TL_peerUser) {
            user = g2(abstractMap, cu6Var, peer2.user_id);
        } else {
            if (peer2 instanceof TLRPC.TL_peerChannel) {
                w0 = w0(abstractMap2, cu6Var2, peer2.channel_id);
                user = null;
                TLObject tLObject3 = user == null ? user : w0;
                this.s2 = false;
                this.h1 = false;
                TLRPC.Message message = this.k;
                z = message instanceof TLRPC.TL_messageService;
                int i2 = this.K1;
                if (z) {
                    TLRPC.Chat chat9 = w0;
                    str = "";
                    this.G0 = false;
                    String E1 = ep7.s1(i2).E1(this.k.restriction_reason);
                    if (TextUtils.isEmpty(E1)) {
                        TL_iv.RichMessage richMessage = this.k.rich_message;
                        if (richMessage != null) {
                            T3();
                            SpannableStringBuilder d0 = d0(richMessage);
                            this.v = d0;
                            this.v = cm.M2(d0);
                        } else if (K3() || v4()) {
                            String str7 = this.k.message;
                            if (str7 != null) {
                                try {
                                    if (str7.length() > 200) {
                                        this.v = cm.V.matcher(this.k.message).replaceAll("\u200c");
                                    } else {
                                        this.v = cm.U.matcher(this.k.message).replaceAll("\u200c");
                                    }
                                } catch (Throwable unused) {
                                    this.v = this.k.message;
                                }
                            } else {
                                this.v = str7;
                            }
                        } else {
                            boolean z4 = o1(this.k) instanceof TLRPC.TL_messageMediaGiveaway;
                            TLRPC.Message message2 = this.k;
                            if (z4) {
                                TLRPC.MessageFwdHeader messageFwdHeader = message2.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer3 = messageFwdHeader.from_id;
                                    if (peer3 instanceof TLRPC.TL_peerChannel) {
                                        V = dg2.V(w0(abstractMap2, cu6Var2, peer3.channel_id));
                                        this.v = on6.L0(!V ? 2131753469 : 2131753463);
                                    }
                                }
                                V = dg2.V(chat9);
                                this.v = on6.L0(!V ? 2131753469 : 2131753463);
                            } else if (o1(message2) instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                this.v = on6.L0(2131753379);
                            } else {
                                boolean z5 = o1(this.k) instanceof TLRPC.TL_messageMediaStory;
                                TLRPC.Message message3 = this.k;
                                if (z5) {
                                    if (o1(message3).via_mention) {
                                        TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(o1(this.k).user_id));
                                        if (X1 == null || (p = muc.p(X1)) == null) {
                                            str2 = null;
                                        } else {
                                            StringBuilder sb = new StringBuilder();
                                            ny6.v(sb, ep7.s1(i2).S2, "/", p, "/s/");
                                            sb.append(o1(this.k).id);
                                            str2 = sb.toString();
                                        }
                                        if (str2 != null) {
                                            SpannableString spannableString = new SpannableString(str2);
                                            this.v = spannableString;
                                            spannableString.setSpan(new frc("https://".concat(str2), new a5c()), 0, this.v.length(), 33);
                                        } else {
                                            this.v = str;
                                        }
                                    } else {
                                        this.v = on6.L0(2131750497);
                                    }
                                } else if (o1(message3) instanceof TLRPC.TL_messageMediaDice) {
                                    this.v = C0();
                                } else {
                                    boolean z6 = o1(this.k) instanceof TLRPC.TL_messageMediaPoll;
                                    TLRPC.Message message4 = this.k;
                                    if (z6) {
                                        if (((TLRPC.TL_messageMediaPoll) o1(message4)).poll.quiz) {
                                            this.v = on6.L0(2131746051);
                                        } else {
                                            this.v = on6.L0(2131746791);
                                        }
                                    } else if (o1(message4) instanceof TLRPC.TL_messageMediaToDo) {
                                        TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) o1(this.k);
                                        TLRPC.TodoList todoList = tL_messageMediaToDo.todo;
                                        if (todoList == null || (tL_textWithEntities = todoList.title) == null || tL_textWithEntities.text.isEmpty()) {
                                            this.v = on6.L0(2131748144);
                                        } else {
                                            this.v = on6.U(2131748142, h0(tL_messageMediaToDo.todo.title, T3()));
                                        }
                                    } else if (X4()) {
                                        this.v = on6.L0(2131753936);
                                    } else if (k4()) {
                                        this.v = on6.L0(2131753935);
                                    } else {
                                        boolean z7 = o1(this.k) instanceof TLRPC.TL_messageMediaPaidMedia;
                                        TLRPC.Message message5 = this.k;
                                        if (z7) {
                                            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) o1(message5);
                                            int size = tL_messageMediaPaidMedia.extended_media.size();
                                            boolean z8 = false;
                                            for (int i3 = 0; i3 < size; i3++) {
                                                TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i3);
                                                if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
                                                    TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
                                                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                                    }
                                                    z8 = false;
                                                } else if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
                                                }
                                                if (z8) {
                                                    break;
                                                }
                                            }
                                            if (size == 1) {
                                                G = on6.L0(z8 ? 2131753918 : 2131753933);
                                                c = 0;
                                            } else {
                                                c = 0;
                                                G = on6.G(size, z8 ? "Media" : "Photos", new Object[0]);
                                            }
                                            this.v = G;
                                            Object[] objArr = new Object[1];
                                            objArr[c] = G;
                                            this.v = fhb.b1(on6.Z(2131753934, objArr));
                                        } else if (o1(message5) instanceof TLRPC.TL_messageMediaPhoto) {
                                            if (o1(this.k).ttl_seconds != 0 && !(this.k instanceof TLRPC.TL_message_secret)) {
                                                this.v = on6.L0(2131753962);
                                            } else if (d1() != 0) {
                                                this.v = on6.L0(2131754290);
                                            } else if (I3()) {
                                                this.v = on6.L0(2131753947);
                                            } else {
                                                this.v = on6.L0(2131753933);
                                            }
                                        } else if (M4() || ((o1(this.k) instanceof TLRPC.TL_messageMediaDocument) && (((I0() instanceof TLRPC.TL_documentEmpty) || I0() == null) && o1(this.k).ttl_seconds != 0))) {
                                            if (o1(this.k).ttl_seconds != 0) {
                                                TLRPC.Message message6 = this.k;
                                                if (!(message6 instanceof TLRPC.TL_message_secret)) {
                                                    if (o1(message6).voice) {
                                                        this.v = on6.L0(2131753914);
                                                    } else if (o1(this.k).round) {
                                                        this.v = on6.L0(2131753925);
                                                    } else {
                                                        this.v = on6.L0(2131753961);
                                                    }
                                                }
                                            }
                                            this.v = on6.L0(2131753918);
                                        } else if (U4()) {
                                            this.v = on6.L0(2131753967);
                                        } else if (l4()) {
                                            this.v = on6.L0(2131753926);
                                        } else if ((o1(this.k) instanceof TLRPC.TL_messageMediaGeo) || (o1(this.k) instanceof TLRPC.TL_messageMediaVenue)) {
                                            this.v = on6.L0(2131753946);
                                        } else if (o1(this.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                                            this.v = on6.L0(2131753951);
                                        } else if (o1(this.k) instanceof TLRPC.TL_messageMediaContact) {
                                            this.v = on6.L0(2131753964);
                                            if (!TextUtils.isEmpty(o1(this.k).vcard)) {
                                                this.Z1 = re3.A(o1(this.k).vcard);
                                            }
                                        } else {
                                            boolean z9 = o1(this.k) instanceof TLRPC.TL_messageMediaGame;
                                            TLRPC.Message message7 = this.k;
                                            if (z9) {
                                                this.v = message7.message;
                                            } else {
                                                boolean z10 = o1(message7) instanceof TLRPC.TL_messageMediaInvoice;
                                                TLRPC.Message message8 = this.k;
                                                if (z10) {
                                                    this.v = o1(message8).description;
                                                } else if (o1(message8) instanceof TLRPC.TL_messageMediaUnsupported) {
                                                    this.v = on6.L0(2131743351);
                                                } else {
                                                    boolean z11 = o1(this.k) instanceof TLRPC.TL_messageMediaWidget;
                                                    TLRPC.Message message9 = this.k;
                                                    if (z11) {
                                                        this.v = TextUtils.isEmpty(message9.message) ? on6.L0(2131753911) : this.k.message;
                                                    } else if (o1(message9) instanceof TLRPC.TL_messageMediaDocument) {
                                                        if (x4() || P2(I0(), true)) {
                                                            String X12 = X1();
                                                            if (X12 == null || X12.length() <= 0) {
                                                                this.v = on6.L0(2131753921);
                                                            } else {
                                                                this.v = ny6.m(X12, " ", on6.L0(2131753921));
                                                            }
                                                        } else if (N3()) {
                                                            this.v = on6.L0(2131753937);
                                                        } else if (v3()) {
                                                            this.v = on6.L0(2131753956);
                                                        } else {
                                                            String C = kj4.C(I0());
                                                            if (TextUtils.isEmpty(C)) {
                                                                this.v = on6.L0(2131753960);
                                                            } else {
                                                                this.v = C;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        this.v = E1;
                        this.G0 = true;
                    }
                } else {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction != null) {
                        String str8 = "un1";
                        if (messageAction instanceof TLRPC.TL_messageActionNewCreatorPending) {
                            TLRPC.User g2 = g2(abstractMap, cu6Var, ((TLRPC.TL_messageActionNewCreatorPending) messageAction).new_creator_id);
                            String L02 = on6.L0(2131754594);
                            this.v = L02;
                            CharSequence K52 = K5(L02, "un1", g2);
                            this.v = K52;
                            this.v = K5(K52, "un2", tLObject3);
                        } else if (messageAction instanceof TLRPC.TL_messageActionChangeCreator) {
                            TLRPC.User g22 = g2(abstractMap, cu6Var, ((TLRPC.TL_messageActionChangeCreator) messageAction).new_creator_id);
                            String L03 = on6.L0(2131754661);
                            this.v = L03;
                            CharSequence K53 = K5(L03, "un1", tLObject3);
                            this.v = K53;
                            this.v = K5(K53, "un2", g22);
                        } else if (messageAction instanceof TLRPC.TL_messageActionManagedBotCreated) {
                            TLRPC.User g23 = g2(abstractMap, cu6Var, ((TLRPC.TL_messageActionManagedBotCreated) messageAction).bot_id);
                            TLRPC.User g24 = g2(abstractMap, cu6Var, this.k.peer_id.user_id);
                            String L04 = on6.L0(2131754597);
                            this.v = L04;
                            CharSequence K54 = K5(L04, "un1", g23);
                            this.v = K54;
                            this.v = K5(K54, "un2", g24);
                        } else if (messageAction instanceof TLRPC.TL_messageActionBotInvite) {
                            long j2 = ((TLRPC.TL_messageActionBotInvite) messageAction).inviter_id;
                            TLRPC.User g25 = j2 != 0 ? g2(abstractMap, cu6Var, j2) : null;
                            if (g25 == null || muc.D(g25)) {
                                this.v = on6.L0(2131754663);
                            } else {
                                this.v = K5(on6.L0(2131754664), "un1", g25);
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionSetSameChatWallPaper) {
                            this.U = ed2.b;
                            this.D = 10;
                            TLRPC.TL_messageActionSetSameChatWallPaper tL_messageActionSetSameChatWallPaper = (TLRPC.TL_messageActionSetSameChatWallPaper) messageAction;
                            TLRPC.User g26 = g2(abstractMap, cu6Var, T3() ? 0L : A0());
                            ArrayList arrayList2 = new ArrayList();
                            this.p0 = arrayList2;
                            TLRPC.Document document = tL_messageActionSetSameChatWallPaper.wallpaper.document;
                            if (document != null) {
                                arrayList2.addAll(document.thumbs);
                                this.n0 = tL_messageActionSetSameChatWallPaper.wallpaper.document;
                            }
                            if (g26 != null) {
                                if (g26.id == ztc.h(i2).n) {
                                    this.v = on6.Z(2131754559, new Object[0]);
                                } else {
                                    this.v = on6.Z(2131754560, g26.first_name);
                                }
                            } else if (w0 != null) {
                                this.v = on6.L0(dg2.V(w0) ? 2131754558 : 2131754553);
                            } else if (user != null) {
                                this.v = on6.Z(2131754552, muc.j(user));
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                            this.U = ed2.b;
                            TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) messageAction;
                            this.D = 22;
                            ArrayList arrayList3 = new ArrayList();
                            this.p0 = arrayList3;
                            TLRPC.Document document2 = tL_messageActionSetChatWallPaper.wallpaper.document;
                            if (document2 != null) {
                                arrayList3.addAll(document2.thumbs);
                                this.n0 = tL_messageActionSetChatWallPaper.wallpaper.document;
                            }
                            TLRPC.User g27 = g2(abstractMap, cu6Var, T3() ? 0L : A0());
                            TLRPC.User g28 = g2(abstractMap, cu6Var, A0());
                            if (g27 != null) {
                                if (g27.id != ztc.h(i2).n) {
                                    SpannableString spannableString2 = new SpannableString(muc.j(g27));
                                    spannableString2.setSpan(new wqc(cm.o()), 0, spannableString2.length(), 33);
                                    if (tL_messageActionSetChatWallPaper.same) {
                                        this.D = 10;
                                        L0 = on6.L0(2131754560);
                                        this.v = L0;
                                    } else if (tL_messageActionSetChatWallPaper.for_both) {
                                        L0 = on6.L0(2131754556);
                                        this.v = L0;
                                    } else {
                                        L0 = on6.L0(2131754557);
                                        this.v = L0;
                                    }
                                    this.v = cm.J2(L0, spannableString2, "%s");
                                } else if (tL_messageActionSetChatWallPaper.same) {
                                    this.D = 10;
                                    this.v = on6.Z(2131754559, new Object[0]);
                                } else if (!tL_messageActionSetChatWallPaper.for_both || g28 == null) {
                                    this.v = on6.L0(2131754555);
                                } else {
                                    this.v = on6.L0(2131754554);
                                    SpannableString spannableString3 = new SpannableString(muc.j(g28));
                                    spannableString3.setSpan(new wqc(cm.o()), 0, spannableString3.length(), 33);
                                    this.v = cm.J2(this.v, spannableString3, "%s");
                                }
                            } else if (w0 != null) {
                                this.v = on6.L0(dg2.V(w0) ? 2131754558 : 2131754553);
                            } else if (user != null) {
                                this.v = on6.Z(2131754552, muc.j(user));
                            }
                        } else {
                            if (messageAction instanceof TLRPC.TL_messageActionGroupCallScheduled) {
                                TLRPC.TL_messageActionGroupCallScheduled tL_messageActionGroupCallScheduled = (TLRPC.TL_messageActionGroupCallScheduled) messageAction;
                                if ((message.peer_id instanceof TLRPC.TL_peerChat) || E4()) {
                                    this.v = on6.Z(2131754612, on6.W(3, tL_messageActionGroupCallScheduled.schedule_date, false));
                                } else {
                                    this.v = on6.Z(2131754655, on6.W(3, tL_messageActionGroupCallScheduled.schedule_date, false));
                                }
                            } else if (messageAction instanceof TLRPC.TL_messageActionGroupCall) {
                                int i4 = messageAction.duration;
                                if (i4 != 0) {
                                    int i5 = i4 / 86400;
                                    if (i5 > 0) {
                                        c2 = 0;
                                        G2 = on6.G(i5, "Days", new Object[0]);
                                    } else {
                                        c2 = 0;
                                        int i6 = i4 / 3600;
                                        if (i6 > 0) {
                                            G2 = on6.G(i6, "Hours", new Object[0]);
                                        } else {
                                            int i7 = i4 / 60;
                                            G2 = i7 > 0 ? on6.G(i7, "Minutes", new Object[0]) : on6.G(i4, "Seconds", new Object[0]);
                                        }
                                    }
                                    if (!(this.k.peer_id instanceof TLRPC.TL_peerChat) && !E4()) {
                                        Object[] objArr2 = new Object[1];
                                        objArr2[c2] = G2;
                                        this.v = on6.Z(2131754657, objArr2);
                                    } else if (S3()) {
                                        Object[] objArr3 = new Object[1];
                                        objArr3[c2] = G2;
                                        this.v = on6.Z(2131754615, objArr3);
                                    } else {
                                        Object[] objArr4 = new Object[1];
                                        objArr4[c2] = G2;
                                        this.v = K5(on6.Z(2131754616, objArr4), "un1", tLObject3);
                                    }
                                } else if (!(message.peer_id instanceof TLRPC.TL_peerChat) && !E4()) {
                                    this.v = on6.L0(2131754656);
                                } else if (S3()) {
                                    this.v = on6.L0(2131754610);
                                } else {
                                    this.v = K5(on6.L0(2131754611), "un1", tLObject3);
                                }
                            } else if (messageAction instanceof TLRPC.TL_messageActionInviteToGroupCall) {
                                long j3 = messageAction.user_id;
                                if (j3 == 0 && messageAction.users.size() == 1) {
                                    j3 = this.k.action.users.get(0).longValue();
                                }
                                if (j3 != 0) {
                                    TLRPC.User g29 = g2(abstractMap, cu6Var, j3);
                                    if (S3()) {
                                        this.v = K5(on6.L0(2131754609), "un2", g29);
                                    } else if (j3 == ztc.h(i2).e()) {
                                        this.v = K5(on6.L0(2131754613), "un1", tLObject3);
                                    } else {
                                        CharSequence K55 = K5(on6.L0(2131754614), "un2", g29);
                                        this.v = K55;
                                        this.v = K5(K55, "un1", tLObject3);
                                    }
                                } else if (S3()) {
                                    this.v = L5(on6.L0(2131754609), this.k.action.users, abstractMap, cu6Var);
                                } else {
                                    CharSequence L5 = L5(on6.L0(2131754614), this.k.action.users, abstractMap, cu6Var);
                                    this.v = L5;
                                    this.v = K5(L5, "un1", tLObject3);
                                }
                            } else if (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) {
                                TLRPC.TL_messageActionGeoProximityReached tL_messageActionGeoProximityReached = (TLRPC.TL_messageActionGeoProximityReached) messageAction;
                                long C1 = C1(tL_messageActionGeoProximityReached.from_id);
                                TLObject g210 = C1 > 0 ? g2(abstractMap, cu6Var, C1) : w0(abstractMap2, cu6Var2, -C1);
                                long C12 = C1(tL_messageActionGeoProximityReached.to_id);
                                long e = ztc.h(i2).e();
                                if (C12 == e) {
                                    this.v = K5(on6.Z(2131754496, on6.y(tL_messageActionGeoProximityReached.distance, 2, null)), "un1", g210);
                                } else {
                                    TLObject g211 = C12 > 0 ? g2(abstractMap, cu6Var, C12) : w0(abstractMap2, cu6Var2, -C12);
                                    int i8 = tL_messageActionGeoProximityReached.distance;
                                    if (C1 == e) {
                                        this.v = K5(on6.Z(2131754495, on6.y(i8, 2, null)), "un1", g211);
                                    } else {
                                        CharSequence K56 = K5(on6.Z(2131754497, on6.y(i8, 2, null)), "un2", g211);
                                        this.v = K56;
                                        this.v = K5(K56, "un1", g210);
                                    }
                                }
                            } else if (messageAction instanceof TLRPC.TL_messageActionCustomAction) {
                                this.v = messageAction.message;
                            } else if (messageAction instanceof TLRPC.TL_messageActionChatCreate) {
                                if (S3()) {
                                    this.v = on6.L0(2131754489);
                                } else {
                                    this.v = K5(on6.L0(2131754649), "un1", tLObject3);
                                }
                            } else if (messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) {
                                if (u3()) {
                                    TLRPC.Message message10 = this.k;
                                    if (message10.action.user_id == message10.from_id.user_id) {
                                        if (S3()) {
                                            this.v = on6.L0(2131754487);
                                        } else {
                                            this.v = K5(on6.L0(2131754598), "un1", tLObject3);
                                        }
                                    }
                                }
                                TLRPC.User g212 = g2(abstractMap, cu6Var, this.k.action.user_id);
                                if (S3()) {
                                    this.v = K5(on6.L0(2131754488), "un2", g212);
                                } else if (this.k.action.user_id == ztc.h(i2).e()) {
                                    this.v = K5(on6.L0(2131754599), "un1", tLObject3);
                                } else {
                                    CharSequence K57 = K5(on6.L0(2131754600), "un2", g212);
                                    this.v = K57;
                                    this.v = K5(K57, "un1", tLObject3);
                                }
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentRefunded) {
                                TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded = (TLRPC.TL_messageActionPaymentRefunded) messageAction;
                                long n = gl3.n(tL_messageActionPaymentRefunded.peer);
                                TLObject g213 = n >= 0 ? g2(abstractMap, cu6Var, n) : w0(abstractMap2, cu6Var2, -n);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(tL_messageActionPaymentRefunded.currency);
                                sb2.append(" ");
                                this.v = fhb.b1(K5(on6.Z(2131754573, ny6.k(tL_messageActionPaymentRefunded.total_amount, ',', sb2)), "un1", g213));
                            } else {
                                boolean g = vbc.g(messageAction, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class);
                                TLRPC.Message message11 = this.k;
                                kk kkVar = kk.b;
                                if (g) {
                                    String h = lw4.h(i2, gl3.n(message11.peer_id));
                                    if (h == null) {
                                        TLRPC.Chat w04 = w0(abstractMap2, cu6Var2, -gl3.n(this.k.peer_id));
                                        if (w04 != null) {
                                            long j4 = w04.linked_monoforum_id;
                                            if (j4 != 0 && (w03 = w0(abstractMap2, cu6Var2, j4)) != null) {
                                                w04 = w03;
                                            }
                                        }
                                        h = gl3.G(null, null, w04);
                                    }
                                    String l = gl3.l(g2(abstractMap, cu6Var, gl3.n(this.k.saved_peer_id)));
                                    ij7 y5 = y5();
                                    TLRPC.MessageAction messageAction2 = this.k.action;
                                    if (messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostRefund) {
                                        boolean z12 = ((TLRPC.TL_messageActionSuggestedPostRefund) messageAction2).payer_initiated;
                                        if (y5 == null || (jkVar2 = y5.a) == null) {
                                            this.v = on6.Z(z12 ? 2131743898 : 2131743900, l, h);
                                        } else {
                                            this.v = fhb.d1(on6.Z(z12 ? 2131743899 : 2131743901, l, h, jkVar2.b()), jkVar2.a == kkVar);
                                        }
                                    } else if (messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostSuccess) {
                                        if (y5 == null || (jkVar = y5.a) == null) {
                                            this.v = on6.Z(2131743903, h);
                                        } else {
                                            this.v = fhb.d1(on6.Z(2131743904, h, jkVar.b()), jkVar.a == kkVar);
                                        }
                                    }
                                } else {
                                    TLRPC.MessageAction messageAction3 = message11.action;
                                    if (messageAction3 instanceof TLRPC.TL_messageActionChatAddUser) {
                                        long j5 = messageAction3.user_id;
                                        if (j5 == 0 && messageAction3.users.size() == 1) {
                                            j5 = this.k.action.users.get(0).longValue();
                                        }
                                        if (j5 != 0) {
                                            TLRPC.User g214 = g2(abstractMap, cu6Var, j5);
                                            long j6 = this.k.peer_id.channel_id;
                                            TLRPC.Chat w05 = j6 != 0 ? w0(abstractMap2, cu6Var2, j6) : null;
                                            TLRPC.Peer peer4 = this.k.from_id;
                                            if (peer4 == null || j5 != peer4.user_id) {
                                                if (S3()) {
                                                    this.v = K5(on6.L0(2131754493), "un2", g214);
                                                } else if (j5 != ztc.h(i2).e()) {
                                                    CharSequence K58 = K5(on6.L0(2131754687), "un2", g214);
                                                    this.v = K58;
                                                    this.v = K5(K58, "un1", tLObject3);
                                                } else if (this.k.peer_id.channel_id == 0) {
                                                    this.v = K5(on6.L0(2131754683), "un1", tLObject3);
                                                } else if (w05 == null || !w05.megagroup) {
                                                    this.v = K5(on6.L0(2131752495), "un1", tLObject3);
                                                } else {
                                                    this.v = K5(on6.L0(2131748328), "un1", tLObject3);
                                                }
                                            } else if (dg2.T(w05) && !w05.megagroup) {
                                                this.h1 = true;
                                                this.v = on6.L0(2131752357);
                                            } else if (this.k.peer_id.channel_id != 0) {
                                                if (j5 == ztc.h(i2).e()) {
                                                    this.v = on6.L0(2131752346);
                                                } else {
                                                    this.v = K5(on6.L0(2131754685), "un1", tLObject3);
                                                }
                                            } else if (S3()) {
                                                this.v = on6.L0(2131754684);
                                            } else {
                                                this.v = K5(on6.L0(2131754686), "un1", tLObject3);
                                            }
                                        } else if (S3()) {
                                            this.v = L5(on6.L0(2131754493), this.k.action.users, abstractMap, cu6Var);
                                        } else {
                                            CharSequence L52 = L5(on6.L0(2131754687), this.k.action.users, abstractMap, cu6Var);
                                            this.v = L52;
                                            this.v = K5(L52, "un1", tLObject3);
                                        }
                                    } else if (messageAction3 instanceof TLRPC.TL_messageActionChatJoinedViaCommunity) {
                                        TLRPC.Chat w06 = w0(abstractMap2, cu6Var2, ((TLRPC.TL_messageActionChatJoinedViaCommunity) messageAction3).community_id);
                                        boolean V3 = dg2.V(w0(abstractMap2, cu6Var2, -gl3.n(this.k.peer_id)));
                                        if (S3()) {
                                            this.v = K5(on6.L0(V3 ? 2131754601 : 2131754602), "un1", w06);
                                        } else {
                                            CharSequence K59 = K5(on6.L0(2131754603), "un1", w06);
                                            this.v = K59;
                                            this.v = K5(K59, "un2", tLObject3);
                                        }
                                    } else if (messageAction3 instanceof TLRPC.TL_messageActionChatJoinedByLink) {
                                        if (S3()) {
                                            this.v = on6.L0(2131754604);
                                        } else {
                                            this.v = K5(on6.L0(2131754606), "un1", tLObject3);
                                        }
                                    } else if (messageAction3 instanceof TLRPC.TL_messageActionGiveawayLaunch) {
                                        TLRPC.TL_messageActionGiveawayLaunch tL_messageActionGiveawayLaunch = (TLRPC.TL_messageActionGiveawayLaunch) messageAction3;
                                        TLRPC.Peer peer5 = message11.peer_id;
                                        if (peer5 != null) {
                                            long j7 = peer5.channel_id;
                                            if (j7 != 0) {
                                                chat8 = w0(abstractMap2, cu6Var2, j7);
                                                boolean V4 = dg2.V(chat8);
                                                if ((tL_messageActionGiveawayLaunch.flags & 1) == 0) {
                                                    this.v = on6.J((int) tL_messageActionGiveawayLaunch.stars, V4 ? "BoostingStarsGiveawayJustStarted" : "BoostingStarsGiveawayJustStartedGroup", chat8 != null ? chat8.title : "");
                                                } else {
                                                    this.v = on6.Z(V4 ? 2131753417 : 2131753416, chat8 != null ? chat8.title : "");
                                                }
                                            }
                                        }
                                        chat8 = null;
                                        boolean V42 = dg2.V(chat8);
                                        if ((tL_messageActionGiveawayLaunch.flags & 1) == 0) {
                                        }
                                    } else if (messageAction3 instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                                        TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction3;
                                        boolean isEmpty = TextUtils.isEmpty(tL_messageActionWalletTonConnectRequest.dapp_name);
                                        boolean z13 = tL_messageActionWalletTonConnectRequest.declined;
                                        if (isEmpty) {
                                            this.v = on6.L0(z13 ? 2131742430 : tL_messageActionWalletTonConnectRequest.accepted ? 2131742427 : tL_messageActionWalletTonConnectRequest.expires <= ConnectionsManager.getInstance(i2).getCurrentTime() ? 2131742429 : 2131742428);
                                        } else {
                                            this.v = on6.Z(z13 ? 2131742434 : tL_messageActionWalletTonConnectRequest.accepted ? 2131742431 : tL_messageActionWalletTonConnectRequest.expires <= ConnectionsManager.getInstance(i2).getCurrentTime() ? 2131742433 : 2131742432, tL_messageActionWalletTonConnectRequest.dapp_name);
                                        }
                                    } else if (messageAction3 instanceof TLRPC.TL_messageActionBoostApply) {
                                        TLRPC.Peer peer6 = message11.peer_id;
                                        if (peer6 != null) {
                                            long j8 = peer6.channel_id;
                                            if (j8 != 0) {
                                                chat7 = w0(abstractMap2, cu6Var2, j8);
                                                boolean V5 = dg2.V(chat7);
                                                TLRPC.TL_messageActionBoostApply tL_messageActionBoostApply = (TLRPC.TL_messageActionBoostApply) this.k.action;
                                                if (tLObject3 instanceof TLRPC.User) {
                                                    str6 = tLObject3 instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject3).title : "";
                                                    z3 = false;
                                                } else {
                                                    TLRPC.User user2 = (TLRPC.User) tLObject3;
                                                    z3 = muc.D(user2);
                                                    str6 = muc.j(user2);
                                                }
                                                if (z3) {
                                                    int i9 = tL_messageActionBoostApply.boosts;
                                                    if (i9 <= 1) {
                                                        this.v = on6.Z(V5 ? 2131753567 : 2131753555, str6);
                                                    } else {
                                                        this.v = on6.G(i9, V5 ? "BoostingBoostsChannelByUserServiceMsgCount" : "BoostingBoostsGroupByUserServiceMsgCount", str6);
                                                    }
                                                } else {
                                                    int i10 = tL_messageActionBoostApply.boosts;
                                                    if (i10 <= 1) {
                                                        this.v = on6.L0(V5 ? 2131753564 : 2131753552);
                                                    } else {
                                                        this.v = on6.G(i10, V5 ? "BoostingBoostsChannelByYouServiceMsgCount" : "BoostingBoostsGroupByYouServiceMsgCount", new Object[0]);
                                                    }
                                                }
                                            }
                                        }
                                        chat7 = null;
                                        boolean V52 = dg2.V(chat7);
                                        TLRPC.TL_messageActionBoostApply tL_messageActionBoostApply2 = (TLRPC.TL_messageActionBoostApply) this.k.action;
                                        if (tLObject3 instanceof TLRPC.User) {
                                        }
                                        if (z3) {
                                        }
                                    } else if (messageAction3 instanceof TLRPC.TL_messageActionGiveawayResults) {
                                        TLRPC.Peer peer7 = message11.peer_id;
                                        if (peer7 != null) {
                                            long j9 = peer7.channel_id;
                                            if (j9 != 0) {
                                                chat6 = w0(abstractMap2, cu6Var2, j9);
                                                boolean V6 = dg2.V(chat6);
                                                TLRPC.TL_messageActionGiveawayResults tL_messageActionGiveawayResults = (TLRPC.TL_messageActionGiveawayResults) this.k.action;
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                z2 = tL_messageActionGiveawayResults.stars;
                                                int i11 = tL_messageActionGiveawayResults.winners_count;
                                                if (z2) {
                                                    spannableStringBuilder.append((CharSequence) on6.G(i11, "BoostingGiveawayServiceWinnersSelected", new Object[0]));
                                                    if (tL_messageActionGiveawayResults.unclaimed_count > 0) {
                                                        spannableStringBuilder.append((CharSequence) "\n");
                                                        spannableStringBuilder.append((CharSequence) on6.G(tL_messageActionGiveawayResults.unclaimed_count, V6 ? "BoostingGiveawayServiceUndistributed" : "BoostingGiveawayServiceUndistributedGroup", new Object[0]));
                                                    }
                                                } else {
                                                    spannableStringBuilder.append((CharSequence) on6.I(i11, "BoostingStarsGiveawayServiceWinnersSelected"));
                                                    if (tL_messageActionGiveawayResults.unclaimed_count > 0) {
                                                        spannableStringBuilder.append((CharSequence) "\n");
                                                        spannableStringBuilder.append((CharSequence) on6.G(tL_messageActionGiveawayResults.unclaimed_count, V6 ? "BoostingStarsGiveawayServiceUndistributed" : "BoostingStarsGiveawayServiceUndistributedGroup", new Object[0]));
                                                    }
                                                }
                                                this.v = spannableStringBuilder;
                                            }
                                        }
                                        chat6 = null;
                                        boolean V62 = dg2.V(chat6);
                                        TLRPC.TL_messageActionGiveawayResults tL_messageActionGiveawayResults2 = (TLRPC.TL_messageActionGiveawayResults) this.k.action;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        z2 = tL_messageActionGiveawayResults2.stars;
                                        int i112 = tL_messageActionGiveawayResults2.winners_count;
                                        if (z2) {
                                        }
                                        this.v = spannableStringBuilder2;
                                    } else if (messageAction3 instanceof TLRPC.TL_messageActionPrizeStars) {
                                        TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) messageAction3;
                                        this.v = K5(cm.V2(on6.I((int) tL_messageActionPrizeStars.stars, "ActionStarGiveawayPrize")), "un1", w0(abstractMap2, cu6Var2, -gl3.n(tL_messageActionPrizeStars.boost_peer)));
                                    } else if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction3;
                                        if (tL_messageActionStarGift.prepaid_upgrade) {
                                            i = (int) tL_messageActionStarGift.upgrade_stars;
                                        } else {
                                            TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                                            i = starGift != null ? (int) starGift.stars : 0;
                                            if (!tL_messageActionStarGift.upgrade_separate) {
                                                i += (int) tL_messageActionStarGift.upgrade_stars;
                                            }
                                        }
                                        TLRPC.Peer peer8 = tL_messageActionStarGift.peer;
                                        boolean z14 = peer8 != null && gl3.n(peer8) < 0;
                                        TLRPC.User g215 = g2(abstractMap, cu6Var, this.k.peer_id.user_id);
                                        if (!tL_messageActionStarGift.prepaid_upgrade && (peer = tL_messageActionStarGift.from_id) != null) {
                                            long n2 = gl3.n(peer);
                                            tLObject3 = n2 >= 0 ? g2(abstractMap, cu6Var, n2) : w0(abstractMap2, cu6Var2, -n2);
                                        }
                                        TLRPC.Peer peer9 = tL_messageActionStarGift.peer;
                                        if (peer9 != null) {
                                            long n3 = gl3.n(peer9);
                                            tLObject2 = n3 >= 0 ? g2(abstractMap, cu6Var, n3) : w0(abstractMap2, cu6Var2, -n3);
                                        } else {
                                            tLObject2 = null;
                                        }
                                        if (!tL_messageActionStarGift.prepaid_upgrade) {
                                            if (muc.C(A0()) && tL_messageActionStarGift.from_id == null) {
                                                this.v = cm.V2(on6.L0(tL_messageActionStarGift.auction_acquired ? 2131754640 : 2131754625));
                                                this.w = on6.L0(2131754549);
                                            } else if (z14) {
                                                SpannableStringBuilder V22 = cm.V2(on6.I(i, "ActionGiftChannel"));
                                                this.v = V22;
                                                CharSequence K510 = K5(V22, "un1", tLObject3);
                                                this.v = K510;
                                                this.v = K5(K510, "un2", tLObject2);
                                                this.w = on6.L0(2131754549);
                                            } else if (muc.D(g215)) {
                                                this.v = cm.V2(on6.L0(tL_messageActionStarGift.auction_acquired ? 2131754640 : 2131754626));
                                                this.w = on6.L0(2131754549);
                                            } else {
                                                boolean z15 = tLObject3 instanceof TLRPC.User;
                                                if (z15 && ((TLRPC.User) tLObject3).self && !tL_messageActionStarGift.forceIn) {
                                                    this.v = K5(cm.V2(on6.L0(2131754635)), "un1", g215);
                                                    TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageActionStarGift.message;
                                                    if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                                        this.w = on6.L0(2131754549);
                                                    } else {
                                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(tL_messageActionStarGift.message.text);
                                                        a(spannableStringBuilder3, tL_messageActionStarGift.message.entities, T3());
                                                        this.w = spannableStringBuilder3;
                                                    }
                                                } else if (z15 && muc.C(((TLRPC.User) tLObject3).id)) {
                                                    this.v = TextUtils.replace(cm.V2(on6.L0(2131754636)), new String[]{"un1"}, new CharSequence[]{on6.L0(2131744449)});
                                                } else {
                                                    this.v = K5(cm.V2(on6.L0(2131754636)), "un1", tLObject3);
                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageActionStarGift.message;
                                                    if (tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) {
                                                        this.w = on6.L0(2131754549);
                                                    } else {
                                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(tL_messageActionStarGift.message.text);
                                                        a(spannableStringBuilder4, tL_messageActionStarGift.message.entities, T3());
                                                        this.w = spannableStringBuilder4;
                                                    }
                                                }
                                            }
                                        } else if ((tLObject3 instanceof TLRPC.User) && ((TLRPC.User) tLObject3).self && !tL_messageActionStarGift.forceIn) {
                                            this.v = K5(cm.V2(on6.L0(2131754576)), "un1", g215);
                                        } else {
                                            this.v = K5(cm.V2(on6.L0(2131754577)), "un1", tLObject3);
                                        }
                                        int indexOf2 = this.v.toString().indexOf("un2");
                                        if (indexOf2 != -1) {
                                            this.v = SpannableStringBuilder.valueOf(this.v).replace(indexOf2, indexOf2 + 3, (CharSequence) on6.I(i, "Gift2StarsCount"));
                                        }
                                    } else if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                                        TLRPC.User g216 = g2(abstractMap, cu6Var, A0());
                                        TL_stars.StarsAmount starsAmount = tL_messageActionStarGiftUnique.resale_amount;
                                        if (starsAmount != null) {
                                            jk n4 = jk.n(starsAmount);
                                            long A0 = A0();
                                            TLRPC.Peer peer10 = tL_messageActionStarGiftUnique.from_id;
                                            if (peer10 != null) {
                                                A0 = gl3.n(peer10);
                                            }
                                            TLObject g217 = A0 >= 0 ? g2(abstractMap, cu6Var, A0) : w0(abstractMap2, cu6Var2, -A0);
                                            if (tL_messageActionStarGiftUnique.craft) {
                                                this.v = cm.V2(on6.L0(2131754526));
                                            } else {
                                                TLRPC.Peer peer11 = tL_messageActionStarGiftUnique.peer;
                                                if (peer11 != null) {
                                                    long n5 = gl3.n(peer11);
                                                    TLObject g218 = n5 >= 0 ? g2(abstractMap, cu6Var, n5) : w0(abstractMap2, cu6Var2, -n5);
                                                    if (n4.a == kkVar) {
                                                        V2 = cm.V2(on6.Z(2131754516, n4.d()));
                                                        this.v = V2;
                                                    } else {
                                                        V2 = cm.V2(on6.I((int) n4.a(), "ActionUniqueGiftResaleService"));
                                                        this.v = V2;
                                                    }
                                                    CharSequence K511 = K5(V2, "un1", g217);
                                                    this.v = K511;
                                                    this.v = K5(K511, "un2", g218);
                                                } else {
                                                    if (tL_messageActionStarGiftUnique.from_offer) {
                                                        boolean z16 = T3() && A0() != ztc.h(i2).e();
                                                        if (n4.a == kkVar) {
                                                            this.v = cm.V2(on6.Z(z16 ? 2131754512 : 2131754520, n4.d()));
                                                        } else {
                                                            this.v = cm.V2(on6.I((int) n4.a(), z16 ? "ActionUniqueGiftResaleSoldOutbound" : "ActionUniqueGiftResaleOutbound"));
                                                        }
                                                    } else if (n4.a == kkVar) {
                                                        this.v = K5(cm.V2(on6.Z(T3() ? 2131754520 : 2131754524, n4.d())), "un1", g217);
                                                    } else {
                                                        this.v = K5(cm.V2(on6.I((int) n4.a(), T3() ? "ActionUniqueGiftResaleOutbound" : "ActionUniqueGiftResaleInbound")), "un1", g217);
                                                    }
                                                }
                                            }
                                        } else if (tL_messageActionStarGiftUnique.upgrade) {
                                            TLRPC.Peer peer12 = tL_messageActionStarGiftUnique.peer;
                                            if (peer12 != null) {
                                                long n6 = gl3.n(peer12);
                                                this.v = K5(cm.V2(on6.L0(2131754504)), "un1", n6 >= 0 ? g2(abstractMap, cu6Var, n6) : w0(abstractMap2, cu6Var2, -n6));
                                            } else if (muc.D(g216)) {
                                                this.v = cm.V2(on6.L0(2131754502));
                                            } else {
                                                this.v = K5(cm.V2(on6.L0(T3() ? 2131754503 : 2131754505)), "un1", g216);
                                            }
                                        } else {
                                            long A02 = A0();
                                            TLRPC.Peer peer13 = tL_messageActionStarGiftUnique.from_id;
                                            if (peer13 != null) {
                                                A02 = gl3.n(peer13);
                                            }
                                            TLObject g219 = A02 >= 0 ? g2(abstractMap, cu6Var, A02) : w0(abstractMap2, cu6Var2, -A02);
                                            if (tL_messageActionStarGiftUnique.craft) {
                                                this.v = cm.V2(on6.L0(2131754526));
                                            } else {
                                                TLRPC.Peer peer14 = tL_messageActionStarGiftUnique.peer;
                                                if (peer14 != null) {
                                                    long n7 = gl3.n(peer14);
                                                    TLObject g220 = n7 >= 0 ? g2(abstractMap, cu6Var, n7) : w0(abstractMap2, cu6Var2, -n7);
                                                    SpannableStringBuilder V23 = cm.V2(on6.L0(2131754506));
                                                    this.v = V23;
                                                    CharSequence K512 = K5(V23, "un1", g219);
                                                    this.v = K512;
                                                    this.v = K5(K512, "un2", g220);
                                                } else if (tL_messageActionStarGiftUnique.assigned) {
                                                    StringBuilder sb3 = new StringBuilder();
                                                    sb3.append(tL_messageActionStarGiftUnique.gift.title);
                                                    sb3.append(" #");
                                                    this.v = K5(cm.V2(on6.Z(2131754507, ny6.k(tL_messageActionStarGiftUnique.gift.num, ',', sb3))), "un1", g219);
                                                } else {
                                                    this.v = K5(cm.V2(on6.L0(T3() ? 2131754508 : 2131754509)), "un1", g219);
                                                }
                                            }
                                        }
                                    } else {
                                        TLRPC.Chat chat10 = w0;
                                        if (messageAction3 instanceof TLRPC.TL_messageActionGiftStars) {
                                            if (tLObject3 instanceof TLRPC.User) {
                                                TLRPC.User user3 = (TLRPC.User) tLObject3;
                                                if (user3.self) {
                                                    K5 = K5(cm.V2(on6.L0(2131754635)), "un1", g2(abstractMap, cu6Var, message11.peer_id.user_id));
                                                    this.v = K5;
                                                } else if (muc.C(user3.id)) {
                                                    K5 = TextUtils.replace(cm.V2(on6.L0(2131754636)), new String[]{"un1"}, new CharSequence[]{on6.L0(2131744449)});
                                                    this.v = K5;
                                                }
                                                indexOf = K5.toString().indexOf("un2");
                                                if (indexOf != -1) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(this.v);
                                                    yj0 h2 = yj0.h();
                                                    TLRPC.MessageAction messageAction4 = this.k.action;
                                                    String e2 = h2.e(messageAction4.amount, messageAction4.currency);
                                                    if ((this.k.action.flags & 1) != 0) {
                                                        e2 = String.format("%.2f", Double.valueOf(r4.cryptoAmount * 1.0E-9d)) + " " + this.k.action.cryptoCurrency + " (~ " + ((Object) e2) + ")";
                                                    }
                                                    this.v = valueOf.replace(indexOf, indexOf + 3, (CharSequence) e2);
                                                }
                                            }
                                            K5 = K5(cm.V2(on6.L0(2131754636)), "un1", tLObject3);
                                            this.v = K5;
                                            indexOf = K5.toString().indexOf("un2");
                                            if (indexOf != -1) {
                                            }
                                        } else if ((messageAction3 instanceof TLRPC.TL_messageActionGiftCode) && ((TLRPC.TL_messageActionGiftCode) messageAction3).boost_peer != null) {
                                            this.v = on6.L0(2131753297);
                                        } else if (vbc.g(messageAction3, TLRPC.TL_messageActionGiftPremium.class, TLRPC.TL_messageActionGiftCode.class, TLRPC.TL_messageActionGiftTon.class)) {
                                            if ((tLObject3 instanceof TLRPC.User) && ((TLRPC.User) tLObject3).self) {
                                                this.v = K5(cm.V2(on6.L0(2131754635)), "un1", g2(abstractMap, cu6Var, this.k.peer_id.user_id));
                                            } else if (this.k.action instanceof TLRPC.TL_messageActionGiftTon) {
                                                this.v = cm.V2(on6.L0(2131754618));
                                            } else {
                                                this.v = K5(cm.V2(on6.L0(2131754636)), "un1", tLObject3);
                                            }
                                            int indexOf3 = this.v.toString().indexOf("un2");
                                            if (indexOf3 != -1) {
                                                SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(this.v);
                                                yj0 h3 = yj0.h();
                                                TLRPC.MessageAction messageAction5 = this.k.action;
                                                String e3 = h3.e(messageAction5.amount, messageAction5.currency);
                                                if ((this.k.action.flags & 1) != 0) {
                                                    e3 = String.format("%.2f", Double.valueOf(r4.cryptoAmount * 1.0E-9d)) + " " + this.k.action.cryptoCurrency + " (~ " + ((Object) e3) + ")";
                                                }
                                                this.v = valueOf2.replace(indexOf3, indexOf3 + 3, (CharSequence) e3);
                                            }
                                            this.v = fhb.b1(this.v);
                                        } else {
                                            TLRPC.Message message12 = this.k;
                                            TLRPC.MessageAction messageAction6 = message12.action;
                                            if (messageAction6 instanceof TLRPC.TL_messageActionSuggestBirthday) {
                                                if (T3()) {
                                                    this.v = on6.L0(2131754483);
                                                } else {
                                                    this.v = K5(cm.V2(on6.L0(2131754543)), "un1", tLObject3);
                                                }
                                            } else if (messageAction6 instanceof TLRPC.TL_messageActionSuggestProfilePhoto) {
                                                TLRPC.Photo photo = messageAction6.photo;
                                                if (photo == null || (arrayList = photo.video_sizes) == null || arrayList.isEmpty()) {
                                                    this.v = on6.L0(2131754540);
                                                } else {
                                                    this.v = on6.L0(2131754536);
                                                }
                                            } else if (messageAction6 instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                                TLRPC.Peer peer15 = message12.peer_id;
                                                if (peer15 != null) {
                                                    long j10 = peer15.channel_id;
                                                    if (j10 != 0) {
                                                        chat5 = w0(abstractMap2, cu6Var2, j10);
                                                        if (dg2.T(chat5) || chat5.megagroup) {
                                                            if (S3()) {
                                                                if (N4()) {
                                                                    this.v = K5(on6.L0(2131754658), "un1", tLObject3);
                                                                } else {
                                                                    this.v = K5(on6.L0(2131754660), "un1", tLObject3);
                                                                }
                                                            } else if (N4()) {
                                                                this.v = on6.L0(2131754490);
                                                            } else {
                                                                this.v = on6.L0(2131754492);
                                                            }
                                                        } else if (N4()) {
                                                            this.v = on6.L0(2131754652);
                                                        } else {
                                                            this.v = on6.L0(2131754654);
                                                        }
                                                    }
                                                }
                                                chat5 = null;
                                                if (dg2.T(chat5)) {
                                                }
                                                if (S3()) {
                                                }
                                            } else if (messageAction6 instanceof TLRPC.TL_messageActionChatEditTitle) {
                                                TLRPC.Peer peer16 = message12.peer_id;
                                                if (peer16 != null) {
                                                    long j11 = peer16.channel_id;
                                                    if (j11 != 0) {
                                                        chat4 = w0(abstractMap2, cu6Var2, j11);
                                                        if (!dg2.T(chat4) && !chat4.megagroup) {
                                                            this.v = on6.L0(2131754653).replace("un2", this.k.action.title);
                                                        } else if (S3()) {
                                                            this.v = K5(on6.L0(2131754659).replace("un2", this.k.action.title), "un1", tLObject3);
                                                        } else {
                                                            this.v = on6.L0(2131754491).replace("un2", this.k.action.title);
                                                        }
                                                    }
                                                }
                                                chat4 = null;
                                                if (!dg2.T(chat4)) {
                                                }
                                                if (S3()) {
                                                }
                                            } else if (messageAction6 instanceof TLRPC.TL_messageActionChatDeletePhoto) {
                                                TLRPC.Peer peer17 = message12.peer_id;
                                                if (peer17 != null) {
                                                    long j12 = peer17.channel_id;
                                                    if (j12 != 0) {
                                                        chat3 = w0(abstractMap2, cu6Var2, j12);
                                                        if (!dg2.T(chat3) && !chat3.megagroup) {
                                                            this.v = on6.L0(2131754651);
                                                        } else if (S3()) {
                                                            this.v = K5(on6.L0(2131754572), "un1", tLObject3);
                                                        } else {
                                                            this.v = on6.L0(2131754486);
                                                        }
                                                    }
                                                }
                                                chat3 = null;
                                                if (!dg2.T(chat3)) {
                                                }
                                                if (S3()) {
                                                }
                                            } else if (!(messageAction6 instanceof TLRPC.TL_messageActionTTLChange)) {
                                                String str9 = ", ";
                                                if (messageAction6 instanceof TLRPC.TL_messageActionRequestedPeer) {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    ArrayList<TLRPC.Peer> arrayList5 = ((TLRPC.TL_messageActionRequestedPeer) this.k.action).peers;
                                                    int size2 = arrayList5.size();
                                                    int i12 = 0;
                                                    int i13 = 0;
                                                    int i14 = 0;
                                                    int i15 = 0;
                                                    while (i15 < size2) {
                                                        TLRPC.Peer peer18 = arrayList5.get(i15);
                                                        i15++;
                                                        TLRPC.Peer peer19 = peer18;
                                                        ArrayList<TLRPC.Peer> arrayList6 = arrayList5;
                                                        boolean z17 = peer19 instanceof TLRPC.TL_peerUser;
                                                        if (z17) {
                                                            str4 = str9;
                                                            str5 = str8;
                                                            tLObject = ep7.s1(i2).X1(Long.valueOf(peer19.user_id));
                                                            if (tLObject == null) {
                                                                tLObject = g2(abstractMap, cu6Var, peer19.user_id);
                                                            }
                                                        } else {
                                                            str4 = str9;
                                                            str5 = str8;
                                                            if (peer19 instanceof TLRPC.TL_peerChat) {
                                                                tLObject = ep7.s1(i2).M0(Long.valueOf(peer19.chat_id));
                                                                if (tLObject == null) {
                                                                    tLObject = w0(abstractMap2, cu6Var2, peer19.chat_id);
                                                                }
                                                            } else if (peer19 instanceof TLRPC.TL_peerChannel) {
                                                                tLObject = ep7.s1(i2).M0(Long.valueOf(peer19.channel_id));
                                                                if (tLObject == null) {
                                                                    tLObject = w0(abstractMap2, cu6Var2, peer19.channel_id);
                                                                }
                                                            } else {
                                                                tLObject = null;
                                                            }
                                                        }
                                                        if (z17) {
                                                            i12++;
                                                        } else if (peer19 instanceof TLRPC.TL_peerChat) {
                                                            i14++;
                                                        } else {
                                                            i13++;
                                                        }
                                                        if (tLObject != null) {
                                                            arrayList4.add(tLObject);
                                                        }
                                                        arrayList5 = arrayList6;
                                                        str8 = str5;
                                                        str9 = str4;
                                                    }
                                                    String str10 = str9;
                                                    String str11 = str8;
                                                    if (i12 > 0 && i12 != arrayList4.size()) {
                                                        this.v = on6.J0(i12, "ActionRequestedPeerUserPlural");
                                                    } else if (i13 > 0 && i13 != arrayList4.size()) {
                                                        this.v = on6.J0(i13, "ActionRequestedPeerChannelPlural");
                                                    } else if (i14 <= 0 || i14 == arrayList4.size()) {
                                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                                        int i16 = 0;
                                                        while (i16 < arrayList4.size()) {
                                                            String str12 = str11;
                                                            spannableStringBuilder5.append(K5(str12, str12, (TLObject) arrayList4.get(i16)));
                                                            String str13 = str10;
                                                            if (i16 < arrayList4.size() - 1) {
                                                                spannableStringBuilder5.append((CharSequence) str13);
                                                            }
                                                            i16++;
                                                            str11 = str12;
                                                            str10 = str13;
                                                        }
                                                        this.v = cm.J2(on6.L0(2131754571), spannableStringBuilder5, str11);
                                                    } else {
                                                        this.v = on6.J0(i14, "ActionRequestedPeerChatPlural");
                                                    }
                                                    TLRPC.User X13 = ep7.s1(i2).X1(Long.valueOf(A0()));
                                                    if (X13 == null) {
                                                        X13 = g2(abstractMap, cu6Var, A0());
                                                    }
                                                    this.v = K5(this.v, "un2", X13);
                                                } else if (messageAction6 instanceof TLRPC.TL_messageActionSetMessagesTTL) {
                                                    TLRPC.TL_messageActionSetMessagesTTL tL_messageActionSetMessagesTTL = (TLRPC.TL_messageActionSetMessagesTTL) messageAction6;
                                                    TLRPC.Peer peer20 = message12.peer_id;
                                                    if (peer20 != null) {
                                                        long j13 = peer20.channel_id;
                                                        if (j13 != 0) {
                                                            chat2 = w0(abstractMap2, cu6Var2, j13);
                                                            if (chat2 != null || chat2.megagroup) {
                                                                j = tL_messageActionSetMessagesTTL.auto_setting_from;
                                                                if (j == 0) {
                                                                    this.s2 = true;
                                                                    if (j == ztc.h(i2).n) {
                                                                        this.v = cm.V2(on6.Z(2131753845, on6.c0(tL_messageActionSetMessagesTTL.period)));
                                                                    } else {
                                                                        TLObject tLObject4 = cu6Var != null ? (TLObject) cu6Var.f(tL_messageActionSetMessagesTTL.auto_setting_from) : null;
                                                                        if (tLObject4 == null && abstractMap != null) {
                                                                            tLObject4 = (TLObject) abstractMap.get(Long.valueOf(tL_messageActionSetMessagesTTL.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 == null && abstractMap2 != null) {
                                                                            tLObject4 = (TLObject) abstractMap2.get(Long.valueOf(tL_messageActionSetMessagesTTL.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 == null) {
                                                                            tLObject4 = tL_messageActionSetMessagesTTL.auto_setting_from > 0 ? ep7.s1(i2).X1(Long.valueOf(tL_messageActionSetMessagesTTL.auto_setting_from)) : ep7.s1(i2).M0(Long.valueOf(-tL_messageActionSetMessagesTTL.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 != null) {
                                                                            tLObject3 = tLObject4;
                                                                        }
                                                                        this.v = K5(cm.V2(on6.Z(2131753846, on6.c0(tL_messageActionSetMessagesTTL.period))), "un1", tLObject3);
                                                                    }
                                                                } else if (tL_messageActionSetMessagesTTL.period != 0) {
                                                                    boolean S3 = S3();
                                                                    int i17 = tL_messageActionSetMessagesTTL.period;
                                                                    if (S3) {
                                                                        this.v = on6.Z(2131754530, on6.c0(i17));
                                                                    } else {
                                                                        this.v = K5(on6.Z(2131754534, on6.c0(i17)), "un1", tLObject3);
                                                                    }
                                                                } else if (S3()) {
                                                                    this.v = on6.L0(2131754529);
                                                                } else {
                                                                    this.v = K5(on6.L0(2131754531), "un1", tLObject3);
                                                                }
                                                            } else {
                                                                int i18 = tL_messageActionSetMessagesTTL.period;
                                                                if (i18 != 0) {
                                                                    this.v = on6.Z(2131754533, on6.c0(i18));
                                                                } else {
                                                                    this.v = on6.L0(2131754532);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    chat2 = null;
                                                    if (chat2 != null) {
                                                    }
                                                    j = tL_messageActionSetMessagesTTL.auto_setting_from;
                                                    if (j == 0) {
                                                    }
                                                } else if (messageAction6 instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                                                    long j14 = message12.date * 1000;
                                                    String valueOf3 = (on6.D0().o0() == null || on6.D0().B0() == null) ? String.valueOf(this.k.date) : on6.Z(2131742202, on6.D0().B0().format(j14), on6.D0().o0().format(j14));
                                                    TLRPC.User f = ztc.h(i2).f();
                                                    if (f == null) {
                                                        f = g2(abstractMap, cu6Var, this.k.peer_id.user_id);
                                                    }
                                                    String j15 = f != null ? muc.j(f) : "";
                                                    TLRPC.MessageAction messageAction7 = this.k.action;
                                                    this.v = on6.Z(2131747533, j15, valueOf3, messageAction7.title, messageAction7.address);
                                                } else if ((messageAction6 instanceof TLRPC.TL_messageActionUserJoined) || (messageAction6 instanceof TLRPC.TL_messageActionContactSignUp)) {
                                                    str = "";
                                                    this.v = on6.Z(2131747653, muc.r(user));
                                                } else if (messageAction6 instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                                                    this.v = on6.Z(2131747652, muc.r(user));
                                                } else if (messageAction6 instanceof TLRPC.TL_messageEncryptedAction) {
                                                    TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction6.encryptedAction;
                                                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                                                        if (S3()) {
                                                            this.v = on6.L0(2131754527);
                                                        } else {
                                                            this.v = K5(on6.L0(2131754528), "un1", tLObject3);
                                                        }
                                                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                                                        TLRPC.TL_decryptedMessageActionSetMessageTTL tL_decryptedMessageActionSetMessageTTL = (TLRPC.TL_decryptedMessageActionSetMessageTTL) decryptedMessageAction;
                                                        if (tL_decryptedMessageActionSetMessageTTL.ttl_seconds != 0) {
                                                            if (S3()) {
                                                                this.v = on6.Z(2131748267, on6.c0(tL_decryptedMessageActionSetMessageTTL.ttl_seconds));
                                                            } else {
                                                                this.v = on6.Z(2131748268, muc.j(user), on6.c0(tL_decryptedMessageActionSetMessageTTL.ttl_seconds));
                                                            }
                                                        } else if (S3()) {
                                                            this.v = on6.L0(2131748265);
                                                        } else {
                                                            this.v = on6.Z(2131748266, muc.j(user));
                                                        }
                                                    }
                                                } else if (messageAction6 instanceof TLRPC.TL_messageActionScreenshotTaken) {
                                                    if (S3()) {
                                                        this.v = on6.L0(2131754527);
                                                    } else {
                                                        this.v = K5(on6.L0(2131754528), "un1", tLObject3);
                                                    }
                                                } else if (messageAction6 instanceof TLRPC.TL_messageActionCreatedBroadcastList) {
                                                    this.v = on6.L0(2131742257);
                                                } else if (messageAction6 instanceof TLRPC.TL_messageActionChannelCreate) {
                                                    TLRPC.Peer peer21 = message12.peer_id;
                                                    if (peer21 != null) {
                                                        long j16 = peer21.channel_id;
                                                        if (j16 != 0) {
                                                            chat = w0(abstractMap2, cu6Var2, j16);
                                                            if (dg2.T(chat) || !chat.megagroup) {
                                                                this.v = on6.L0(2131754650);
                                                            } else {
                                                                this.v = on6.L0(2131754648);
                                                            }
                                                        }
                                                    }
                                                    chat = null;
                                                    if (dg2.T(chat)) {
                                                    }
                                                    this.v = on6.L0(2131754650);
                                                } else if (messageAction6 instanceof TLRPC.TL_messageActionChatMigrateTo) {
                                                    this.v = on6.L0(2131754596);
                                                } else if (messageAction6 instanceof TLRPC.TL_messageActionChannelMigrateFrom) {
                                                    this.v = on6.L0(2131754596);
                                                } else if (messageAction6 instanceof TLRPC.TL_messageActionPinMessage) {
                                                    q0(user == null ? w0(abstractMap2, cu6Var2, message12.peer_id.channel_id) : null, user);
                                                } else if (messageAction6 instanceof TLRPC.TL_messageActionHistoryClear) {
                                                    this.v = on6.L0(2131748979);
                                                } else if (messageAction6 instanceof TLRPC.TL_messageActionTopicCreate) {
                                                    this.v = on6.L0(2131743545);
                                                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = (TLRPC.TL_messageActionTopicCreate) this.k.action;
                                                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                                    tL_forumTopic.icon_emoji_id = tL_messageActionTopicCreate.icon_emoji_id;
                                                    tL_forumTopic.title = tL_messageActionTopicCreate.title;
                                                    tL_forumTopic.icon_color = tL_messageActionTopicCreate.icon_color;
                                                    this.w = cm.J2(on6.L0(2131743523), lw4.j(tL_forumTopic, null, null), "%s");
                                                } else if (messageAction6 instanceof TLRPC.TL_messageActionTopicEdit) {
                                                    TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction6;
                                                    if (user != null) {
                                                        str3 = gz2.n(user.first_name, user.last_name);
                                                    } else if (chat10 != null) {
                                                        str3 = chat10.title;
                                                        user = chat10;
                                                    } else {
                                                        str3 = null;
                                                        user = null;
                                                    }
                                                    String trim = str3 != null ? str3.trim() : "DELETED";
                                                    TLRPC.MessageAction messageAction8 = this.k.action;
                                                    int i19 = messageAction8.flags;
                                                    if ((i19 & 8) > 0) {
                                                        if (((TLRPC.TL_messageActionTopicEdit) messageAction8).hidden) {
                                                            this.v = K5(on6.L0(2131743541), "%s", user);
                                                            this.w = on6.L0(2131743542);
                                                        } else {
                                                            this.v = K5(on6.L0(2131743527), "%s", user);
                                                            this.w = on6.L0(2131743528);
                                                        }
                                                    } else if ((i19 & 4) > 0) {
                                                        if (((TLRPC.TL_messageActionTopicEdit) messageAction8).closed) {
                                                            this.v = K5(on6.L0(2131743548), "%s", user);
                                                            this.w = on6.L0(2131743549);
                                                        } else {
                                                            this.v = K5(on6.L0(2131743529), "%s", user);
                                                            this.w = on6.L0(2131743530);
                                                        }
                                                    } else if ((i19 & 2) != 0) {
                                                        int i20 = i19 & 1;
                                                        Drawable[] drawableArr = this.i2;
                                                        if (i20 != 0) {
                                                            TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                                            tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                                            tL_forumTopic2.title = tL_messageActionTopicEdit.title;
                                                            tL_forumTopic2.icon_color = iw4.k[0];
                                                            CharSequence j17 = lw4.j(tL_forumTopic2, null, drawableArr);
                                                            this.v = cm.J2(cm.J2(on6.L0(2131743551), trim, "%1$s"), j17, "%2$s");
                                                            this.w = on6.L0(2131743533);
                                                            this.x = cm.J2(on6.L0(2131743550), j17, "%s");
                                                        } else {
                                                            TLRPC.TL_forumTopic tL_forumTopic3 = new TLRPC.TL_forumTopic();
                                                            tL_forumTopic3.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                                            str = "";
                                                            tL_forumTopic3.title = str;
                                                            tL_forumTopic3.icon_color = iw4.k[0];
                                                            CharSequence j18 = lw4.j(tL_forumTopic3, null, drawableArr);
                                                            this.v = cm.J2(cm.J2(on6.L0(2131743539), trim, "%1$s"), j18, "%2$s");
                                                            this.w = on6.L0(2131743540);
                                                            this.x = cm.J2(on6.L0(2131743538), j18, "%s");
                                                        }
                                                    } else {
                                                        str = "";
                                                        if ((i19 & 1) != 0) {
                                                            this.v = cm.J2(cm.J2(on6.L0(2131743532), trim, "%1$s"), tL_messageActionTopicEdit.title, "%2$s");
                                                            this.w = on6.L0(2131743533);
                                                            this.x = cm.J2(on6.L0(2131743531), tL_messageActionTopicEdit.title, "%s");
                                                        }
                                                    }
                                                } else {
                                                    str = "";
                                                    if (messageAction6 instanceof TLRPC.TL_messageActionGameScore) {
                                                        m0(user);
                                                    } else if (messageAction6 instanceof TLRPC.TL_messageActionConferenceCall) {
                                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction6;
                                                        if (T3()) {
                                                            this.v = on6.L0(2131751785);
                                                        } else if (tL_messageActionConferenceCall.missed) {
                                                            this.v = on6.L0(2131751789);
                                                        } else {
                                                            this.v = on6.L0(2131751790);
                                                        }
                                                        int i21 = tL_messageActionConferenceCall.duration;
                                                        if (i21 > 0) {
                                                            String o = on6.o(i21);
                                                            String Z = on6.Z(2131752582, this.v, o);
                                                            this.v = Z;
                                                            String str14 = Z.toString();
                                                            int indexOf4 = str14.indexOf(o);
                                                            if (indexOf4 != -1) {
                                                                SpannableString spannableString4 = new SpannableString(this.v);
                                                                int length = o.length() + indexOf4;
                                                                if (indexOf4 > 0 && str14.charAt(indexOf4 - 1) == '(') {
                                                                    indexOf4--;
                                                                }
                                                                if (length < str14.length() && str14.charAt(length) == ')') {
                                                                    length++;
                                                                }
                                                                spannableString4.setSpan(new wqc(Typeface.DEFAULT), indexOf4, length, 0);
                                                                this.v = spannableString4;
                                                            }
                                                        }
                                                    } else if (messageAction6 instanceof TLRPC.TL_messageActionPhoneCall) {
                                                        TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall = (TLRPC.TL_messageActionPhoneCall) messageAction6;
                                                        boolean z18 = tL_messageActionPhoneCall.reason instanceof TLRPC.TL_phoneCallDiscardReasonMissed;
                                                        if (u3() && this.k.from_id.user_id == ztc.h(i2).e()) {
                                                            boolean z19 = tL_messageActionPhoneCall.video;
                                                            if (z18) {
                                                                if (z19) {
                                                                    this.v = on6.L0(2131752583);
                                                                } else {
                                                                    this.v = on6.L0(2131752590);
                                                                }
                                                            } else if (z19) {
                                                                this.v = on6.L0(2131752584);
                                                            } else {
                                                                this.v = on6.L0(2131752591);
                                                            }
                                                        } else if (!z18) {
                                                            boolean z20 = tL_messageActionPhoneCall.reason instanceof TLRPC.TL_phoneCallDiscardReasonBusy;
                                                            boolean z21 = tL_messageActionPhoneCall.video;
                                                            if (z20) {
                                                                if (z21) {
                                                                    this.v = on6.L0(2131752586);
                                                                } else {
                                                                    this.v = on6.L0(2131752593);
                                                                }
                                                            } else if (z21) {
                                                                this.v = on6.L0(2131752588);
                                                            } else {
                                                                this.v = on6.L0(2131752595);
                                                            }
                                                        } else if (tL_messageActionPhoneCall.video) {
                                                            this.v = on6.L0(2131752585);
                                                        } else {
                                                            this.v = on6.L0(2131752592);
                                                        }
                                                        int i22 = tL_messageActionPhoneCall.duration;
                                                        if (i22 > 0) {
                                                            String o2 = on6.o(i22);
                                                            String Z2 = on6.Z(2131752582, this.v, o2);
                                                            this.v = Z2;
                                                            String str15 = Z2.toString();
                                                            int indexOf5 = str15.indexOf(o2);
                                                            if (indexOf5 != -1) {
                                                                SpannableString spannableString5 = new SpannableString(this.v);
                                                                int length2 = o2.length() + indexOf5;
                                                                if (indexOf5 > 0 && str15.charAt(indexOf5 - 1) == '(') {
                                                                    indexOf5--;
                                                                }
                                                                if (length2 < str15.length() && str15.charAt(length2) == ')') {
                                                                    length2++;
                                                                }
                                                                spannableString5.setSpan(new wqc(Typeface.DEFAULT), indexOf5, length2, 0);
                                                                this.v = spannableString5;
                                                            }
                                                        }
                                                    } else if (messageAction6 instanceof TLRPC.TL_messageActionPaymentSent) {
                                                        p0(g2(abstractMap, cu6Var, A0()), false);
                                                    } else if (messageAction6 instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                                        p0(g2(abstractMap, cu6Var, A0()), true);
                                                    } else {
                                                        boolean z22 = messageAction6 instanceof TLRPC.TL_messageActionBotAllowed;
                                                        if (z22) {
                                                            TLRPC.TL_messageActionBotAllowed tL_messageActionBotAllowed = (TLRPC.TL_messageActionBotAllowed) messageAction6;
                                                            String str16 = tL_messageActionBotAllowed.domain;
                                                            TLRPC.BotApp botApp = tL_messageActionBotAllowed.app;
                                                            if (tL_messageActionBotAllowed.from_request) {
                                                                this.v = on6.L0(2131754679);
                                                            } else if (botApp != null) {
                                                                String str17 = botApp.title;
                                                                if (str17 == null) {
                                                                    str17 = str;
                                                                }
                                                                String L05 = on6.L0(2131754680);
                                                                int indexOf6 = L05.indexOf("%1$s");
                                                                SpannableString spannableString6 = new SpannableString(String.format(L05, str17));
                                                                TLRPC.User g221 = g2(abstractMap, cu6Var, A0());
                                                                if (indexOf6 >= 0 && g221 != null && (p2 = muc.p(g221)) != null) {
                                                                    StringBuilder sb4 = new StringBuilder("https://");
                                                                    ny6.v(sb4, ep7.s1(i2).S2, "/", p2, "/");
                                                                    sb4.append(botApp.short_name);
                                                                    spannableString6.setSpan(new erc(sb4.toString()), indexOf6, str17.length() + indexOf6, 33);
                                                                }
                                                                this.v = spannableString6;
                                                            } else {
                                                                if (str16 == null) {
                                                                    str16 = str;
                                                                }
                                                                String L06 = on6.L0(2131754681);
                                                                int indexOf7 = L06.indexOf("%1$s");
                                                                SpannableString spannableString7 = new SpannableString(String.format(L06, str16));
                                                                if (indexOf7 >= 0 && !TextUtils.isEmpty(str16)) {
                                                                    spannableString7.setSpan(new erc("http://".concat(str16)), indexOf7, str16.length() + indexOf7, 33);
                                                                }
                                                                this.v = spannableString7;
                                                            }
                                                        } else if ((messageAction6 instanceof TLRPC.TL_messageActionAttachMenuBotAllowed) || (z22 && ((TLRPC.TL_messageActionBotAllowed) messageAction6).attach_menu)) {
                                                            this.v = on6.L0(2131754682);
                                                        } else if (messageAction6 instanceof TLRPC.TL_messageActionSecureValuesSent) {
                                                            TLRPC.TL_messageActionSecureValuesSent tL_messageActionSecureValuesSent = (TLRPC.TL_messageActionSecureValuesSent) messageAction6;
                                                            StringBuilder sb5 = new StringBuilder();
                                                            int size3 = tL_messageActionSecureValuesSent.types.size();
                                                            for (int i23 = 0; i23 < size3; i23++) {
                                                                TLRPC.SecureValueType secureValueType = tL_messageActionSecureValuesSent.types.get(i23);
                                                                if (sb5.length() > 0) {
                                                                    sb5.append(", ");
                                                                }
                                                                if (secureValueType instanceof TLRPC.TL_secureValueTypePhone) {
                                                                    sb5.append(on6.L0(2131754669));
                                                                } else if (secureValueType instanceof TLRPC.TL_secureValueTypeEmail) {
                                                                    sb5.append(on6.L0(2131754675));
                                                                } else if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                                                                    sb5.append(on6.L0(2131754678));
                                                                } else if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                                                                    sb5.append(on6.L0(2131754674));
                                                                } else if (secureValueType instanceof TLRPC.TL_secureValueTypePassport) {
                                                                    sb5.append(on6.L0(2131754671));
                                                                } else if (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                                                    sb5.append(on6.L0(2131754676));
                                                                } else if (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                                                    sb5.append(on6.L0(2131754673));
                                                                } else if (secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                                                    sb5.append(on6.L0(2131754666));
                                                                } else if (secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                                                    sb5.append(on6.L0(2131754677));
                                                                } else if (secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                                                    sb5.append(on6.L0(2131754668));
                                                                } else if (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                                                    sb5.append(on6.L0(2131754672));
                                                                } else if (secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                                                    sb5.append(on6.L0(2131754670));
                                                                } else if (secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                                                    sb5.append(on6.L0(2131754667));
                                                                }
                                                            }
                                                            TLRPC.Peer peer22 = this.k.peer_id;
                                                            this.v = on6.Z(2131754665, muc.j(peer22 != null ? g2(abstractMap, cu6Var, peer22.user_id) : null), sb5.toString());
                                                        } else if (messageAction6 instanceof TLRPC.TL_messageActionWebViewDataSent) {
                                                            this.v = on6.Z(2131754662, ((TLRPC.TL_messageActionWebViewDataSent) messageAction6).text);
                                                        } else if (messageAction6 instanceof TLRPC.TL_messageActionSetChatTheme) {
                                                            TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction6).theme;
                                                            CharSequence f2 = vbc.f(chatTheme);
                                                            if (f2 != null && (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift)) {
                                                                CharSequence spannableStringBuilder6 = new SpannableStringBuilder(f2);
                                                                vbc.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
                                                                f2 = spannableStringBuilder6;
                                                            }
                                                            String j19 = muc.j(user);
                                                            boolean z23 = user == null && chat10 != null;
                                                            if (z23) {
                                                                j19 = chat10.title;
                                                            }
                                                            boolean D = muc.D(user);
                                                            if (TextUtils.isEmpty(f2)) {
                                                                this.v = D ? on6.U(2131752160, new Object[0]) : on6.U(z23 ? 2131752246 : 2131752161, j19, f2);
                                                            } else {
                                                                this.v = D ? on6.U(2131752163, f2) : on6.U(z23 ? 2131752247 : 2131752164, j19, f2);
                                                            }
                                                        } else if (messageAction6 instanceof TLRPC.TL_messageActionChatJoinedByRequest) {
                                                            if (muc.D(user)) {
                                                                this.v = dg2.U(i2, this.k.peer_id.channel_id) ? on6.L0(2131745777) : on6.L0(2131745773);
                                                            } else {
                                                                this.v = K5(on6.L0(2131743293), "un1", tLObject3);
                                                            }
                                                        } else if (messageAction6 instanceof TLRPC.TL_messageActionPaidMessagesPrice) {
                                                            TLRPC.TL_messageActionPaidMessagesPrice tL_messageActionPaidMessagesPrice = (TLRPC.TL_messageActionPaidMessagesPrice) messageAction6;
                                                            if (!dg2.T(chat10) || chat10 == null || !chat10.broadcast) {
                                                                boolean T3 = T3();
                                                                long j20 = tL_messageActionPaidMessagesPrice.stars;
                                                                if (T3) {
                                                                    this.v = on6.I((int) j20, "PaidMessagesPriceUpdatedOut");
                                                                } else {
                                                                    this.v = K5(on6.I((int) j20, "PaidMessagesPriceUpdated"), "un1", tLObject3);
                                                                }
                                                            } else if ((tL_messageActionPaidMessagesPrice.flags & 1) != 0) {
                                                                long j21 = tL_messageActionPaidMessagesPrice.stars;
                                                                if (j21 > 0) {
                                                                    this.v = K5(on6.I((int) j21, "PostSuggestionsPriceUpdated"), "un1", tLObject3);
                                                                } else {
                                                                    this.v = K5(on6.L0(2131746696), "un1", tLObject3);
                                                                }
                                                            } else {
                                                                this.v = K5(on6.L0(2131746697), "un1", tLObject3);
                                                            }
                                                        } else if (messageAction6 instanceof TLRPC.TL_messageActionNoPaidMessagesTokenUsed) {
                                                            if (T3()) {
                                                                TLRPC.Message message13 = this.k;
                                                                TLRPC.Peer peer23 = message13.saved_peer_id;
                                                                this.v = K5(on6.L0(2131747792), "un1", peer23 != null ? g2(abstractMap, cu6Var, gl3.n(peer23)) : g2(abstractMap, cu6Var, gl3.n(message13.peer_id)));
                                                            } else {
                                                                this.v = K5(on6.L0(2131747793), "un1", tLObject3);
                                                            }
                                                        } else if (messageAction6 instanceof TLRPC.TL_messageActionPaidMessagesRefunded) {
                                                            TLRPC.TL_messageActionPaidMessagesRefunded tL_messageActionPaidMessagesRefunded = (TLRPC.TL_messageActionPaidMessagesRefunded) messageAction6;
                                                            if (T3()) {
                                                                TLRPC.Message message14 = this.k;
                                                                TLRPC.Peer peer24 = message14.saved_peer_id;
                                                                this.v = K5(on6.I((int) tL_messageActionPaidMessagesRefunded.stars, "PaidMessagesRefundedOut"), "un1", peer24 != null ? g2(abstractMap, cu6Var, gl3.n(peer24)) : g2(abstractMap, cu6Var, gl3.n(message14.peer_id)));
                                                            } else {
                                                                this.v = K5(on6.I((int) tL_messageActionPaidMessagesRefunded.stars, "PaidMessagesRefunded"), "un1", tLObject3);
                                                            }
                                                        } else if (messageAction6 instanceof TLRPC.TL_messageActionTodoCompletions) {
                                                            TLRPC.TL_messageActionTodoCompletions tL_messageActionTodoCompletions = (TLRPC.TL_messageActionTodoCompletions) messageAction6;
                                                            boolean isEmpty2 = tL_messageActionTodoCompletions.completed.isEmpty();
                                                            int intValue = !tL_messageActionTodoCompletions.completed.isEmpty() ? tL_messageActionTodoCompletions.completed.get(0).intValue() : !tL_messageActionTodoCompletions.incompleted.isEmpty() ? tL_messageActionTodoCompletions.incompleted.get(0).intValue() : 0;
                                                            ug7 ug7Var = this.C;
                                                            if (ug7Var != null && (o1(ug7Var.k) instanceof TLRPC.TL_messageMediaToDo)) {
                                                                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) o1(this.C.k);
                                                                for (int i24 = 0; i24 < tL_messageMediaToDo2.todo.list.size(); i24++) {
                                                                    todoItem = tL_messageMediaToDo2.todo.list.get(i24);
                                                                    if (todoItem.id == intValue) {
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            todoItem = null;
                                                            if (todoItem != null) {
                                                                j6c.L();
                                                                Spannable g0 = g0(todoItem);
                                                                if (T3()) {
                                                                    this.v = on6.U(!isEmpty2 ? 2131743582 : 2131743578, g0);
                                                                } else {
                                                                    this.v = K5(on6.U(!isEmpty2 ? 2131743583 : 2131743579, g0), "un1", tLObject3);
                                                                }
                                                            } else if (T3()) {
                                                                this.v = on6.L0(!isEmpty2 ? 2131743581 : 2131743577);
                                                            } else {
                                                                this.v = K5(on6.L0(!isEmpty2 ? 2131743580 : 2131743576), "un1", tLObject3);
                                                            }
                                                        } else if (messageAction6 instanceof TLRPC.TL_messageActionTodoAppendTasks) {
                                                            TLRPC.TL_messageActionTodoAppendTasks tL_messageActionTodoAppendTasks = (TLRPC.TL_messageActionTodoAppendTasks) messageAction6;
                                                            boolean T32 = T3();
                                                            ArrayList<TLRPC.TodoItem> arrayList7 = tL_messageActionTodoAppendTasks.list;
                                                            if (T32) {
                                                                int size4 = arrayList7.size();
                                                                ArrayList<TLRPC.TodoItem> arrayList8 = tL_messageActionTodoAppendTasks.list;
                                                                if (size4 == 1) {
                                                                    this.v = on6.U(2131743618, g0(arrayList8.get(0)));
                                                                } else {
                                                                    int size5 = arrayList8.size();
                                                                    ArrayList<TLRPC.TodoItem> arrayList9 = tL_messageActionTodoAppendTasks.list;
                                                                    if (size5 == 2) {
                                                                        this.v = on6.U(2131743614, g0(arrayList9.get(0)), g0(tL_messageActionTodoAppendTasks.list.get(1)));
                                                                    } else {
                                                                        int size6 = arrayList9.size();
                                                                        ArrayList<TLRPC.TodoItem> arrayList10 = tL_messageActionTodoAppendTasks.list;
                                                                        if (size6 == 3) {
                                                                            this.v = on6.U(2131743616, g0(arrayList10.get(0)), g0(tL_messageActionTodoAppendTasks.list.get(1)), g0(tL_messageActionTodoAppendTasks.list.get(2)));
                                                                        } else if (arrayList10.size() >= 4) {
                                                                            this.v = on6.F("TodoAddedMoreTasksOut", tL_messageActionTodoAppendTasks.list.size() - 3, g0(tL_messageActionTodoAppendTasks.list.get(0)), g0(tL_messageActionTodoAppendTasks.list.get(1)), g0(tL_messageActionTodoAppendTasks.list.get(2)));
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                int size7 = arrayList7.size();
                                                                ArrayList<TLRPC.TodoItem> arrayList11 = tL_messageActionTodoAppendTasks.list;
                                                                if (size7 == 1) {
                                                                    this.v = K5(on6.U(2131743619, g0(arrayList11.get(0))), "un1", tLObject3);
                                                                } else {
                                                                    int size8 = arrayList11.size();
                                                                    ArrayList<TLRPC.TodoItem> arrayList12 = tL_messageActionTodoAppendTasks.list;
                                                                    if (size8 == 2) {
                                                                        this.v = K5(on6.U(2131743615, g0(arrayList12.get(0)), g0(tL_messageActionTodoAppendTasks.list.get(1))), "un1", tLObject3);
                                                                    } else {
                                                                        int size9 = arrayList12.size();
                                                                        ArrayList<TLRPC.TodoItem> arrayList13 = tL_messageActionTodoAppendTasks.list;
                                                                        if (size9 == 3) {
                                                                            this.v = K5(on6.U(2131743617, g0(arrayList13.get(0)), g0(tL_messageActionTodoAppendTasks.list.get(1)), g0(tL_messageActionTodoAppendTasks.list.get(2))), "un1", tLObject3);
                                                                        } else if (arrayList13.size() >= 4) {
                                                                            this.v = K5(on6.F("TodoAddedMoreTasks", tL_messageActionTodoAppendTasks.list.size() - 3, g0(tL_messageActionTodoAppendTasks.list.get(0)), g0(tL_messageActionTodoAppendTasks.list.get(1)), g0(tL_messageActionTodoAppendTasks.list.get(2))), "un1", tLObject3);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else if (messageAction6 instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                                                            String h4 = lw4.h(i2, gl3.n(message12.peer_id));
                                                            if (h4 == null) {
                                                                TLRPC.Chat w07 = w0(abstractMap2, cu6Var2, -gl3.n(this.k.peer_id));
                                                                if (w07 != null) {
                                                                    long j22 = w07.linked_monoforum_id;
                                                                    if (j22 != 0 && (w02 = w0(abstractMap2, cu6Var2, j22)) != null) {
                                                                        w07 = w02;
                                                                    }
                                                                }
                                                                h4 = gl3.G(null, null, w07);
                                                            }
                                                            this.v = s0(h4, gl3.l(g2(abstractMap, cu6Var, gl3.n(this.k.saved_peer_id))));
                                                        } else if (messageAction6 instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                                                            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction6;
                                                            this.v = r78.o(message12) ? r78.q(tL_messageActionStarGiftOnchainOffer) : r78.t(tL_messageActionStarGiftOnchainOffer);
                                                        } else {
                                                            boolean z24 = messageAction6 instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer;
                                                            kk kkVar2 = kk.a;
                                                            if (z24) {
                                                                TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction6;
                                                                jk n8 = jk.n(tL_messageActionStarGiftPurchaseOffer.price);
                                                                StringBuilder sb6 = new StringBuilder();
                                                                sb6.append(tL_messageActionStarGiftPurchaseOffer.gift.title);
                                                                sb6.append(" #");
                                                                String k = ny6.k(tL_messageActionStarGiftPurchaseOffer.gift.num, ',', sb6);
                                                                String t = gl3.t(g2(abstractMap, cu6Var, gl3.n(this.k.peer_id)));
                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                                                spannableStringBuilder7.append((CharSequence) cm.V2(on6.Z(n8.a == kkVar2 ? S3() ? 2131749612 : 2131749615 : S3() ? 2131749606 : 2131749609, t, n8.d(), k)));
                                                                this.v = spannableStringBuilder7;
                                                            } else if (messageAction6 instanceof TLRPC.TL_messageActionChangeCommunity) {
                                                                TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) messageAction6;
                                                                long n9 = gl3.n(message12.peer_id);
                                                                long n10 = gl3.n(this.k.from_id);
                                                                boolean z25 = n9 < 0 && dg2.V(w0(abstractMap2, cu6Var2, -n9));
                                                                boolean z26 = n9 > 0;
                                                                String t2 = gl3.t(w0(abstractMap2, cu6Var2, tL_messageActionChangeCommunity.community_id));
                                                                String t4 = n10 > 0 ? gl3.t(g2(abstractMap, cu6Var, n10)) : gl3.t(w0(abstractMap2, cu6Var2, -n10));
                                                                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                                spannableStringBuilder8.append((CharSequence) ws2.a(this, t2, t4, z25, z26));
                                                                this.v = spannableStringBuilder8;
                                                            } else if (messageAction6 instanceof TLRPC.TL_messageActionStarGiftPurchaseOfferDeclined) {
                                                                TLRPC.TL_messageActionStarGiftPurchaseOfferDeclined tL_messageActionStarGiftPurchaseOfferDeclined = (TLRPC.TL_messageActionStarGiftPurchaseOfferDeclined) messageAction6;
                                                                jk n11 = jk.n(tL_messageActionStarGiftPurchaseOfferDeclined.price);
                                                                StringBuilder sb7 = new StringBuilder();
                                                                sb7.append(tL_messageActionStarGiftPurchaseOfferDeclined.gift.title);
                                                                sb7.append(" #");
                                                                String k2 = ny6.k(tL_messageActionStarGiftPurchaseOfferDeclined.gift.num, ',', sb7);
                                                                String t5 = gl3.t(g2(abstractMap, cu6Var, gl3.n(this.k.peer_id)));
                                                                String d = n11.d();
                                                                boolean z27 = tL_messageActionStarGiftPurchaseOfferDeclined.expired;
                                                                kk kkVar3 = n11.a;
                                                                this.v = cm.V2(on6.Z(z27 ? kkVar3 == kkVar2 ? S3() ? 2131749613 : 2131749614 : S3() ? 2131749607 : 2131749608 : kkVar3 == kkVar2 ? S3() ? 2131749610 : 2131749611 : S3() ? 2131749604 : 2131749605, t5, d, k2));
                                                            } else if (messageAction6 instanceof TLRPC.TL_messageActionPollAppendAnswer) {
                                                                TLRPC.TL_messageActionPollAppendAnswer tL_messageActionPollAppendAnswer = (TLRPC.TL_messageActionPollAppendAnswer) messageAction6;
                                                                if (S3()) {
                                                                    this.v = on6.U(2131746785, h0(tL_messageActionPollAppendAnswer.answer.text, T3()));
                                                                } else {
                                                                    this.v = on6.U(2131746786, gl3.t(g2(abstractMap, cu6Var, gl3.n(this.k.from_id))), h0(tL_messageActionPollAppendAnswer.answer.text, T3()));
                                                                }
                                                            } else if (messageAction6 instanceof TLRPC.TL_messageActionPollDeleteAnswer) {
                                                                TLRPC.TL_messageActionPollDeleteAnswer tL_messageActionPollDeleteAnswer = (TLRPC.TL_messageActionPollDeleteAnswer) messageAction6;
                                                                if (S3()) {
                                                                    this.v = on6.U(2131746768, h0(tL_messageActionPollDeleteAnswer.answer.text, T3()));
                                                                } else {
                                                                    this.v = on6.U(2131746769, gl3.t(g2(abstractMap, cu6Var, gl3.n(this.k.from_id))), h0(tL_messageActionPollDeleteAnswer.answer.text, T3()));
                                                                }
                                                            } else if (messageAction6 instanceof TLRPC.TL_messageActionNoForwardsToggle) {
                                                                TLRPC.TL_messageActionNoForwardsToggle tL_messageActionNoForwardsToggle = (TLRPC.TL_messageActionNoForwardsToggle) messageAction6;
                                                                boolean z28 = tL_messageActionNoForwardsToggle.new_value;
                                                                if (z28 == tL_messageActionNoForwardsToggle.prev_value) {
                                                                    this.v = on6.L0(z28 ? 2131751385 : 2131751384);
                                                                } else if (S3()) {
                                                                    this.v = on6.L0(tL_messageActionNoForwardsToggle.new_value ? 2131751383 : 2131751107);
                                                                } else {
                                                                    this.v = on6.Z(tL_messageActionNoForwardsToggle.new_value ? 2131751386 : 2131751108, gl3.t(g2(abstractMap, cu6Var, gl3.n(this.k.peer_id))));
                                                                }
                                                            } else if (messageAction6 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                                                String t6 = gl3.t(g2(abstractMap, cu6Var, gl3.n(message12.peer_id)));
                                                                if (((TLRPC.TL_messageActionNoForwardsRequest) messageAction6).new_value) {
                                                                    this.v = S3() ? on6.L0(2131744979) : cm.V2(on6.Z(2131744980, t6));
                                                                } else {
                                                                    this.v = S3() ? on6.L0(2131744968) : cm.V2(on6.Z(2131744969, t6));
                                                                }
                                                            } else if (messageAction6 instanceof TLRPC.TL_messageActionGramTransfer) {
                                                                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction6;
                                                                TLRPC.User g222 = g2(abstractMap, cu6Var, gl3.n(message12.peer_id));
                                                                if (S3()) {
                                                                    this.v = K5(cm.V2(on6.Z(2131742726, c.v(tL_messageActionGramTransfer.amount))), "un1", g222);
                                                                } else if (!muc.C(gl3.n(this.k.peer_id)) || TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name)) {
                                                                    boolean C2 = muc.C(gl3.n(this.k.peer_id));
                                                                    long j23 = tL_messageActionGramTransfer.amount;
                                                                    if (C2) {
                                                                        this.v = cm.V2(on6.Z(2131742727, c.v(j23)));
                                                                    } else {
                                                                        this.v = K5(cm.V2(on6.Z(2131742729, c.v(j23))), "un1", tLObject3);
                                                                    }
                                                                } else {
                                                                    this.v = cm.V2(on6.Z(2131742728, c.v(tL_messageActionGramTransfer.amount), q83.d(tL_messageActionGramTransfer.onramp_provider_name, Locale.getDefault())));
                                                                }
                                                                if (S3()) {
                                                                    this.w = cm.V2(on6.Z(2131742725, c.v(tL_messageActionGramTransfer.amount)));
                                                                } else if (!muc.C(gl3.n(this.k.peer_id)) || TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name)) {
                                                                    boolean C3 = muc.C(gl3.n(this.k.peer_id));
                                                                    long j24 = tL_messageActionGramTransfer.amount;
                                                                    if (C3) {
                                                                        this.w = cm.V2(on6.Z(2131742727, c.v(j24)));
                                                                    } else {
                                                                        this.w = cm.V2(on6.Z(2131742729, c.v(j24)).replace("un1", str).trim());
                                                                    }
                                                                } else {
                                                                    this.w = cm.V2(on6.Z(2131742728, c.v(tL_messageActionGramTransfer.amount), q83.d(tL_messageActionGramTransfer.onramp_provider_name, Locale.getDefault())));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (messageAction6.ttl != 0) {
                                                if (S3()) {
                                                    this.v = on6.Z(2131748267, on6.c0(this.k.action.ttl));
                                                } else {
                                                    this.v = on6.Z(2131748268, muc.j(user), on6.c0(this.k.action.ttl));
                                                }
                                            } else if (S3()) {
                                                this.v = on6.L0(2131748265);
                                            } else {
                                                this.v = on6.Z(2131748266, muc.j(user));
                                            }
                                        }
                                    }
                                }
                            }
                            str = "";
                        }
                    }
                    str = "";
                }
                if (this.v == null) {
                    this.v = str;
                }
                this.U2 = null;
                this.o3 = null;
                this.p3 = null;
            }
            user = null;
        }
        w0 = null;
        if (user == null) {
        }
        this.s2 = false;
        this.h1 = false;
        TLRPC.Message message15 = this.k;
        z = message15 instanceof TLRPC.TL_messageService;
        int i25 = this.K1;
        if (z) {
        }
        if (this.v == null) {
        }
        this.U2 = null;
        this.o3 = null;
        this.p3 = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
    
        if (r9.k.send_state == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        if (r9.k.id >= 0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        boolean z;
        boolean Z5;
        o0();
        b6();
        if (!(this.k.send_state != 0 ? false : !P0().isEmpty())) {
            if (this.T == 0) {
                TLRPC.Message message = this.k;
                if (!(message instanceof TLRPC.TL_message_old)) {
                    if (!(message instanceof TLRPC.TL_message_old2)) {
                        if (!(message instanceof TLRPC.TL_message_old3)) {
                            if (!(message instanceof TLRPC.TL_message_old4)) {
                                if (!(message instanceof TLRPC.TL_messageForwarded_old)) {
                                    if (!(message instanceof TLRPC.TL_messageForwarded_old2)) {
                                        if (!(message instanceof TLRPC.TL_message_secret)) {
                                            if (!(o1(message) instanceof TLRPC.TL_messageMediaInvoice)) {
                                                if (S3()) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            z = true;
            if (z) {
                e(T3(), this.v, true, true, false);
            }
            if (j5()) {
                m();
            } else {
                h(T3(), this.v, false, 3, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
            }
            if (!(this.v instanceof Spannable)) {
                this.v = new SpannableStringBuilder(this.v);
            }
            c(this.v, false, z);
            Z5 = Z5();
            this.O2 = Z5;
            if (Z5) {
                return;
            }
            F5(this.v);
            return;
        }
        z = false;
        if (z) {
        }
        if (j5()) {
        }
        if (!(this.v instanceof Spannable)) {
        }
        c(this.v, false, z);
        Z5 = Z5();
        this.O2 = Z5;
        if (Z5) {
        }
    }

    public final TL_videomessage.TL_videoMessageDisplayMetadata j2() {
        TLRPC.TL_documentAttributeVideo Q1;
        if (l4() && (Q1 = Q1(F0())) != null) {
            return Q1.display_metadata;
        }
        return null;
    }

    public final boolean j4() {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        ug7 ug7Var = this.C;
        return ((ug7Var != null && (ug7Var.k instanceof TLRPC.TL_messageEmpty)) || (messageReplyHeader = (message = this.k).reply_to) == null || messageReplyHeader.story_id == 0 || (message.flags & 8) == 0) ? false : true;
    }

    public final boolean j5() {
        return (o1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && o1(this.k).webpage != null && !TextUtils.isEmpty(o1(this.k).webpage.embed_url) && "YouTube".equals(o1(this.k).webpage.site_name);
    }

    public final void k(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        TLRPC.User X1 = u3() ? ep7.s1(this.K1).X1(Long.valueOf(this.k.from_id.user_id)) : null;
        this.v = charSequence;
        ArrayList P0 = P0();
        TextPaint textPaint = o1(this.k) instanceof TLRPC.TL_messageMediaGame ? j6c.r2 : j6c.i2;
        int[] iArr = i() ? new int[1] : null;
        CharSequence m = m14.m(this.v, textPaint.getFontMetricsInt(), false, iArr, 0);
        this.v = m;
        Spannable H5 = H5(m, P0, textPaint.getFontMetricsInt(), false);
        this.v = H5;
        if (iArr != null && iArr[0] > 1) {
            J5(H5, iArr);
        }
        H(iArr);
        n0(X1);
        S5();
    }

    public final void k0() {
        boolean z;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        TL_stories.StoryItem storyItem;
        boolean z2;
        if (l4()) {
            return;
        }
        if (D2(this.k)) {
            this.z = null;
            return;
        }
        boolean Z5 = Z5();
        if (this.z != null) {
            if (this.L2) {
                TLRPC.Message message = this.k;
                if (message.translatedText != null || (this.M2 && message.translatedSummaryText != null)) {
                    z2 = true;
                    if (z2 == this.Q2 && this.M2 == this.S2 && Z5 == this.R2) {
                        return;
                    }
                }
            }
            z2 = false;
            if (z2 == this.Q2) {
                return;
            }
        }
        this.R2 = Z5;
        TLRPC.Message message2 = this.k;
        String str = message2.message;
        ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
        if (this.D == 23) {
            TLRPC.MessageMedia messageMedia = message2.media;
            if (messageMedia != null && (storyItem = messageMedia.storyItem) != null) {
                str = storyItem.caption;
                arrayList = storyItem.entities;
                z = true;
                TLRPC.Message message3 = this.k;
                tL_textWithEntities = message3.translatedSummaryText;
                if (tL_textWithEntities == null && this.M2 && this.L2) {
                    this.S2 = true;
                    this.Q2 = true;
                    str = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                } else {
                    tL_textWithEntities2 = message3.summaryText;
                    if (tL_textWithEntities2 == null && this.M2) {
                        this.S2 = true;
                        this.Q2 = false;
                        str = tL_textWithEntities2.text;
                        arrayList = tL_textWithEntities2.entities;
                    } else {
                        tL_textWithEntities3 = message3.translatedText;
                        if (tL_textWithEntities3 == null && this.L2) {
                            this.S2 = false;
                            this.Q2 = true;
                            str = tL_textWithEntities3.text;
                            arrayList = tL_textWithEntities3.entities;
                        } else {
                            this.S2 = false;
                            this.Q2 = false;
                        }
                    }
                }
                if (!K3() || (o1(this.k) instanceof TLRPC.TL_messageMediaGame) || TextUtils.isEmpty(str)) {
                    return;
                }
                CharSequence m = m14.m(str, j6c.i2.getFontMetricsInt(), false, null, 0);
                this.z = m;
                this.z = H5(m, arrayList, j6c.i2.getFontMetricsInt(), false);
                boolean z3 = z || (!(this.k.send_state != 0 ? false : arrayList.isEmpty() ^ true) && (this.T != 0 || (o1(this.k) instanceof TLRPC.TL_messageMediaPhoto_old) || (o1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer68) || (o1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer74) || (o1(this.k) instanceof TLRPC.TL_messageMediaDocument_old) || (o1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer68) || (o1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer74) || ((S3() && this.k.send_state != 0) || this.k.id < 0)));
                if (z3) {
                    if (M(this.z)) {
                        try {
                            cm.c((Spannable) this.z, 5, false, true);
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                    }
                    h(T3(), this.z, true, 0, 0, true);
                }
                c(this.z, false, z3);
                this.z = hw4.a(this.z, true);
                if (Q4(this.k)) {
                    h(T3(), this.z, true, 3, (int) M0(), false);
                } else if (N3() || W4(this.k)) {
                    h(T3(), this.z, true, 4, (int) M0(), false);
                }
                n(this.z);
                if (this.R2) {
                    F5(this.z);
                    return;
                }
                return;
            }
            arrayList = new ArrayList<>();
            str = "";
        } else if (t2()) {
            TLRPC.Message message4 = this.k;
            str = message4.media.description;
            message4.message = str;
        }
        z = false;
        TLRPC.Message message32 = this.k;
        tL_textWithEntities = message32.translatedSummaryText;
        if (tL_textWithEntities == null) {
        }
        tL_textWithEntities2 = message32.summaryText;
        if (tL_textWithEntities2 == null) {
        }
        tL_textWithEntities3 = message32.translatedText;
        if (tL_textWithEntities3 == null) {
        }
        this.S2 = false;
        this.Q2 = false;
        if (K3()) {
        }
    }

    public final int k2() {
        String str;
        Integer num = this.o3;
        if (num != null) {
            return num.intValue();
        }
        if (!Q4(this.k)) {
            this.o3 = -1;
            return -1;
        }
        TLRPC.MessageMedia n1 = n1(this);
        int i = n1.video_timestamp;
        if (i != 0) {
            return i;
        }
        TLRPC.WebPage webPage = n1.webpage;
        if (webPage != null && (str = webPage.url) != null) {
            try {
                int U = LaunchActivity.U(Uri.parse(str));
                this.o3 = Integer.valueOf(U);
                return U;
            } catch (Exception unused) {
            }
        }
        this.o3 = -1;
        return -1;
    }

    public final boolean k4() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        return l4() && (message = this.k) != null && (messageMedia = message.media) != null && messageMedia.ttl_seconds == Integer.MAX_VALUE;
    }

    public final void l(int i, String str) {
        TLRPC.Message message = this.k;
        if (message == null) {
            return;
        }
        if (i != 0) {
            message.flags |= TLObject.FLAG_30;
            message.quick_reply_shortcut_id = i;
            TLRPC.TL_inputQuickReplyShortcutId tL_inputQuickReplyShortcutId = new TLRPC.TL_inputQuickReplyShortcutId();
            tL_inputQuickReplyShortcutId.shortcut_id = i;
            this.k.quick_reply_shortcut = tL_inputQuickReplyShortcutId;
            return;
        }
        if (str != null) {
            TLRPC.TL_inputQuickReplyShortcut tL_inputQuickReplyShortcut = new TLRPC.TL_inputQuickReplyShortcut();
            tL_inputQuickReplyShortcut.shortcut = str;
            this.k.quick_reply_shortcut = tL_inputQuickReplyShortcut;
        } else {
            message.flags &= -1073741825;
            message.quick_reply_shortcut_id = 0;
            message.quick_reply_shortcut = null;
        }
    }

    public final void l0() {
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.PollResults pollResults;
        if (this.D != 17) {
            return;
        }
        TLRPC.MessageMedia o1 = o1(this.k);
        if (!(o1 instanceof TLRPC.TL_messageMediaPoll) || (pollResults = ((TLRPC.TL_messageMediaPoll) o1).results) == null) {
            str = null;
            arrayList = null;
        } else {
            str = pollResults.solution;
            arrayList = pollResults.solution_entities;
        }
        if (str == null) {
            this.A = null;
            return;
        }
        CharSequence m = m14.m(str, j6c.V2.getFontMetricsInt(), false, null, 0);
        this.A = m;
        Spannable H5 = H5(m, arrayList, j6c.V2.getFontMetricsInt(), false);
        this.A = H5;
        b(H5, arrayList, T3(), true, false, false, 0);
    }

    public final int l1() {
        d1a d1aVar = this.y2;
        if (d1aVar == null) {
            return this.u2;
        }
        ArrayList arrayList = d1aVar.h;
        ArrayList arrayList2 = d1aVar.g;
        if (arrayList2.isEmpty() || d1aVar.d || d1aVar.H()) {
            return d1aVar.C;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((vz9) obj).b >= arrayList2.size() - 1) {
                    return d1aVar.C;
                }
            }
        }
        yz9 yz9Var = (yz9) y40.g(1, arrayList2);
        return yz9Var.w() ? d1aVar.C : yz9Var.K();
    }

    public final boolean l3() {
        int i = this.D;
        return (i == 23 || i == 24) && (this.k.media.storyItem instanceof TL_stories.TL_storyItemDeleted);
    }

    public final boolean l4() {
        byte b = this.S;
        if (b == 0) {
            b = (this.D == 5 || n4(this.k)) ? (byte) 1 : (byte) 2;
            this.S = b;
        }
        return b == 1;
    }

    public final void l5() {
        if (this.n != null || this.o == null || this.t) {
            return;
        }
        this.t = true;
        rm.g(this.K1).b(this.o.longValue(), new jg7(this, (byte) 0));
    }

    public final void l6(boolean z) {
        ArrayList arrayList = this.i3;
        if (arrayList == null) {
            this.m3 = null;
            I2(z);
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((yzc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((a0d) obj2).e(z);
            }
        }
        this.k3 = b0d.a0(this.i3);
        this.l3 = b0d.b0(this.i3);
        this.m3 = b0d.O(this.i3);
    }

    public final void m() {
        n(this.v);
    }

    public final void m0(TLRPC.User user) {
        int i = this.K1;
        if (user == null && u3()) {
            user = ep7.s1(i).X1(Long.valueOf(this.k.from_id.user_id));
        }
        ug7 ug7Var = this.C;
        TLRPC.TL_game tL_game = (ug7Var == null || n1(ug7Var) == null || n1(this.C).game == null) ? null : n1(this.C).game;
        if (tL_game == null) {
            if (user == null || user.id != ztc.h(i).e()) {
                this.v = K5(on6.a0("ActionUserScored", null, 2131754499, on6.G(this.k.action.score, "Points", new Object[0])), "un1", user);
                return;
            } else {
                this.v = on6.a0("ActionYouScored", null, 2131754485, on6.G(this.k.action.score, "Points", new Object[0]));
                return;
            }
        }
        if (user == null || user.id != ztc.h(i).e()) {
            this.v = K5(on6.a0("ActionUserScoredInGame", null, 2131754498, on6.G(this.k.action.score, "Points", new Object[0])), "un1", user);
        } else {
            this.v = on6.a0("ActionYouScoredInGame", null, 2131754484, on6.G(this.k.action.score, "Points", new Object[0]));
        }
        this.v = K5(this.v, "un2", tL_game);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m1() {
        int M;
        Uri parse;
        String lastPathSegment;
        int M2;
        int M3;
        if (!cm.R1() || this.T == 0) {
            this.T1 = B1();
        } else {
            this.T1 = cm.M(530.0f);
        }
        this.U1 = cm.p;
        TextPaint textPaint = j6c.i2;
        this.W1 = textPaint != null ? textPaint.getTextSize() : 0.0f;
        boolean U2 = U2();
        this.V1 = U2;
        boolean z = U2 && !T3();
        int M4 = this.V2 ? cm.M(71.0f) : 0;
        if (this.C2 && !this.n2) {
            M = this.T1 - cm.M(60.0f);
            if (z) {
                M = ny6.y(32.0f, this.T1, M4);
            } else {
                if (this.V2) {
                    M3 = cm.M(64.0f);
                } else if (s5() && !T3() && !this.k.isThreadMessage) {
                    M3 = cm.M(52.0f);
                }
                M -= M3;
            }
        } else if ((o1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && o1(this.k).webpage != null && "telegram_background".equals(o1(this.k).webpage.type)) {
            try {
                parse = Uri.parse(o1(this.k).webpage.url);
                lastPathSegment = parse.getLastPathSegment();
            } catch (Exception unused) {
            }
            if (parse.getQueryParameter("bg_color") != null) {
                M = cm.M(220.0f);
            } else {
                if (lastPathSegment.length() == 6 || (lastPathSegment.length() == 13 && lastPathSegment.charAt(6) == '-')) {
                    M = cm.M(200.0f);
                }
                M = 0;
            }
        } else {
            if (o1(this.k) != null && o1(this.k).webpage != null && !o1(this.k).webpage.attributes.isEmpty()) {
                int size = o1(this.k).webpage.attributes.size();
                loop0: for (int i = 0; i < size; i++) {
                    TLRPC.WebPageAttribute webPageAttribute = o1(this.k).webpage.attributes.get(i);
                    if (webPageAttribute instanceof TLRPC.TL_webPageAttributeTheme) {
                        TLRPC.TL_webPageAttributeTheme tL_webPageAttributeTheme = (TLRPC.TL_webPageAttributeTheme) webPageAttribute;
                        ArrayList<TLRPC.Document> arrayList = tL_webPageAttributeTheme.documents;
                        int size2 = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size2) {
                                if ("application/x-tgtheme-android".equals(arrayList.get(i2).mime_type)) {
                                    break loop0;
                                }
                                i2++;
                            } else if (tL_webPageAttributeTheme.settings != null) {
                            }
                        }
                        M = cm.M(200.0f);
                        break loop0;
                    }
                }
            }
            M = 0;
        }
        if (M == 0) {
            if (z) {
                int y = ny6.y(32.0f, this.T1, M4);
                M = o1(this.k) instanceof TLRPC.TL_messageMediaGame ? y - cm.M(10.0f) : y;
            } else {
                boolean s5 = s5();
                int M5 = this.T1 - cm.M(this.D == 36 ? 40.0f : 80.0f);
                if (this.V2) {
                    M2 = cm.M(this.D == 36 ? 75.0f : 64.0f);
                } else {
                    if (s5 && !T3() && !this.k.isThreadMessage) {
                        M2 = cm.M(52.0f);
                    }
                    if (v5() && (this.n2 || !T3())) {
                        M5 -= cm.M((this.n2 || !T3()) ? 14.0f : 40.0f);
                    }
                    M = !(o1(this.k) instanceof TLRPC.TL_messageMediaGame) ? M5 - cm.M(10.0f) : M5;
                }
                M5 -= M2;
                if (v5()) {
                    M5 -= cm.M((this.n2 || !T3()) ? 14.0f : 40.0f);
                }
                if (!(o1(this.k) instanceof TLRPC.TL_messageMediaGame)) {
                }
            }
        }
        int i3 = this.P1;
        if (i3 < 1) {
            return M;
        }
        int i4 = this.R1;
        if (i4 <= 100) {
            return i3 - i4 < (hwa.o() < 2 ? 50 : 100) ? (G2() || q3(this.k)) ? Math.min(M, (int) (this.T1 * 0.65f)) : M : M;
        }
        return M;
    }

    public final CharSequence m2() {
        String str;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message = this.k;
        if (message == null || (str = message.voiceTranscription) == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            String str2 = (!this.L2 || (tL_textWithEntities = this.k.translatedVoiceTranscription) == null) ? this.k.voiceTranscription : tL_textWithEntities.text;
            return !TextUtils.isEmpty(str2) ? m14.m(str2, j6c.i2.getFontMetricsInt(), false, null, 0) : str2;
        }
        SpannableString spannableString = new SpannableString(on6.M0(2131747738, null));
        spannableString.setSpan(new nf7((byte) 1), 0, spannableString.length(), 33);
        return spannableString;
    }

    public final boolean m3() {
        if (f1() < 0 || v4()) {
            return false;
        }
        int i = this.D;
        return i == 0 || i == 2 || i == 1 || i == 3 || i == 8 || i == 9;
    }

    public final void n(CharSequence charSequence) {
        TLRPC.Message message;
        ug7 ug7Var = this.C;
        if (ug7Var != null) {
            if (ug7Var.j5()) {
                h(T3(), charSequence, false, 3, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                return;
            }
            if (Q4(ug7Var.k)) {
                h(T3(), charSequence, false, 3, (int) ug7Var.M0(), false);
                return;
            }
            if (ug7Var.N3() || W4(ug7Var.k)) {
                h(T3(), charSequence, false, 4, (int) ug7Var.M0(), false);
            }
            if (charSequence != this.v || (message = this.k) == null) {
                return;
            }
            TLRPC.MessageAction messageAction = message.action;
            if ((messageAction instanceof TLRPC.TL_messageActionTodoCompletions) || (messageAction instanceof TLRPC.TL_messageActionTodoAppendTasks)) {
                h6();
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:287|(3:288|289|290)|291|(1:293)(12:324|(1:326)|295|296|297|(1:299)(1:321)|300|301|(2:303|(3:305|(5:308|309|(1:314)|311|312)|313))(1:320)|319|(1:318)(5:308|309|(0)|311|312)|313)|294|295|296|297|(0)(0)|300|301|(0)(0)|319|(0)(0)|313) */
    /* JADX WARN: Can't wrap try/catch for region: R(48:172|(1:174)|175|(1:177)(1:453)|178|(1:180)(1:452)|181|(1:183)|(1:185)|(1:451)(1:190)|191|(1:450)(1:198)|199|(4:201|(1:(2:204|205))(1:424)|423|205)(2:425|(1:(5:428|(1:430)(1:436)|431|(1:433)(1:435)|434)(7:437|(1:439)(1:449)|440|(1:442)(1:448)|443|(1:445)(1:447)|446)))|206|(2:208|(1:210)(2:418|(1:420)(1:421)))(1:422)|211|(1:213)(2:414|(1:416)(29:417|215|(4:217|(1:391)(7:223|(1:225)(1:390)|226|(1:228)(1:389)|229|(1:231)(1:388)|232)|233|(2:235|(2:237|(2:239|(1:241))(1:242))(1:243)))(3:392|(2:394|395)(8:396|397|398|(1:409)(1:402)|403|(1:405)(1:408)|406|407)|353)|244|245|246|(1:250)|251|252|253|254|(1:256)(18:377|(1:379)|258|259|(1:261)|262|(1:264)|265|(3:267|(7:269|270|271|272|273|275|276)|282)|283|(6:285|(17:287|288|289|290|291|(1:293)(12:324|(1:326)|295|296|297|(1:299)(1:321)|300|301|(2:303|(3:305|(5:308|309|(1:314)|311|312)|313))(1:320)|319|(1:318)(5:308|309|(0)|311|312)|313)|294|295|296|297|(0)(0)|300|301|(0)(0)|319|(0)(0)|313)|329|330|(1:(1:333))(2:(1:362)|363)|334)(3:364|(5:366|(1:368)(1:375)|369|(1:371)(1:374)|372)(1:376)|373)|335|(1:337)(2:354|(3:356|(1:358)(1:360)|359))|338|(5:342|(1:344)(4:348|(1:350)|346|347)|345|346|347)|351|352|353)|257|258|259|(0)|262|(0)|265|(0)|283|(0)(0)|335|(0)(0)|338|(6:340|342|(0)(0)|345|346|347)|351|352|353))|214|215|(0)(0)|244|245|246|(2:248|250)|251|252|253|254|(0)(0)|257|258|259|(0)|262|(0)|265|(0)|283|(0)(0)|335|(0)(0)|338|(0)|351|352|353|170) */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0689, code lost:
    
        r2 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x05e8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x05e9, code lost:
    
        pj4.g(r0, true);
        r0 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x05d3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x05d4, code lost:
    
        if (r6 == 0) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x05d6, code lost:
    
        r37.x2 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x05da, code lost:
    
        pj4.g(r0, true);
        r7 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x013a, code lost:
    
        if (r8.length <= 0) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x06d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x06de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x06de A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x07ba  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x072e  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void n0(TLRPC.User user) {
        int M;
        boolean z;
        float f;
        CharSequence charSequence;
        int i;
        int M2;
        boolean z2;
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z3;
        boolean z4;
        TextPaint textPaint;
        int i6;
        int c;
        boolean z5;
        TextPaint textPaint2;
        CharSequence charSequence2;
        ArrayList arrayList2;
        int lineCount;
        int c2;
        int ceil;
        int i7;
        int ceil2;
        StaticLayout staticLayout;
        int i8;
        int max;
        int c3;
        float f2;
        int c4;
        float f3;
        StaticLayout staticLayout2;
        float f4;
        ArrayList arrayList3;
        int i9;
        int i10;
        float lineLeft;
        boolean z6;
        CharSequence charSequence3;
        View view;
        int i11 = this.D;
        if (i11 == 36) {
            int m1 = m1();
            d1a d1aVar = this.y2;
            if (d1aVar == null || (this.k != null && d1aVar.K(E0(), m1))) {
                d1a d1aVar2 = this.y2;
                this.y2 = new d1a(this, m1, d1aVar2);
                if (d1aVar2 == null || (view = d1aVar2.Q) == null) {
                    return;
                }
                d1aVar2.f(view);
                return;
            }
            return;
        }
        if ((i11 != 0 && i11 != 19 && i11 != 24) || this.k.peer_id == null) {
            return;
        }
        if (TextUtils.isEmpty(this.v) && !this.Y1) {
            return;
        }
        j();
        TLRPC.Message message = this.k;
        boolean z7 = false;
        boolean z8 = message != null && message.noforwards;
        if (!z8) {
            z8 = ep7.s1(this.K1).E2(B0(message));
        }
        this.B2 = new ArrayList();
        this.v2 = 0;
        CharSequence charSequence4 = this.v;
        this.C2 = (charSequence4 instanceof Spanned) && ((xn2[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), xn2.class)).length > 0;
        CharSequence charSequence5 = this.v;
        this.G2 = (charSequence5 instanceof Spanned) && ((qh9[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), qh9.class)).length > 0;
        this.H2 = false;
        this.I2 = false;
        CharSequence a = hw4.a(this.v, true);
        this.v = a;
        if (a instanceof Spanned) {
            Spanned spanned = (Spanned) a;
            rh9[] rh9VarArr = (rh9[]) spanned.getSpans(0, spanned.length(), rh9.class);
            for (rh9 rh9Var : rh9VarArr) {
                rh9Var.b = false;
            }
            this.H2 = rh9VarArr.length == 1 && spanned.getSpanStart(rh9VarArr[0]) == 0 && spanned.getSpanEnd(rh9VarArr[0]) == spanned.length();
            xn2[] xn2VarArr = (xn2[]) spanned.getSpans(0, spanned.length(), xn2.class);
            this.I2 = xn2VarArr.length == 1 && spanned.getSpanStart(xn2VarArr[0]) == 0 && spanned.getSpanEnd(xn2VarArr[0]) == spanned.length();
        }
        if (this.Y1) {
            CharSequence charSequence6 = this.v;
            if ((charSequence6 instanceof Spannable) && (r8 = (ur0[]) ((Spannable) charSequence6).getSpans(0, charSequence6.length(), ur0.class)) != null) {
                charSequence3 = charSequence6;
            }
            SpannableStringBuilder spannableStringBuilder = charSequence6 instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence6 : new SpannableStringBuilder(charSequence6);
            xqc xqcVar = new xqc(true);
            xqcVar.b(-1);
            xqcVar.d();
            ur0 ur0Var = new ur0(1, xqcVar);
            ur0Var.a(j6c.Pc);
            ur0Var.n = -cm.M(10.0f);
            spannableStringBuilder.append((CharSequence) " _");
            spannableStringBuilder.setSpan(ur0Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            charSequence3 = spannableStringBuilder;
            this.v = charSequence3;
        }
        int m12 = m1();
        boolean z9 = U2() && !T3();
        try {
            if (!this.H2) {
                if (this.I2) {
                    M = cm.M(15.0f);
                }
                TextPaint textPaint3 = !(o1(this.k) instanceof TLRPC.TL_messageMediaGame) ? j6c.r2 : j6c.i2;
                CharSequence charSequence7 = this.v;
                StaticLayout n5 = n5(charSequence7, textPaint3, m12, this.R1 < 4 ? -1.0f : 0.0f, this.P1 <= 0);
                if (this.j2) {
                    int i12 = this.D != 0 ? E2() ? 7 : 12 : 22;
                    if (e5()) {
                        i12 -= 8;
                    }
                    if (n5.getLineCount() > i12) {
                        String M0 = on6.M0(2131745977, null);
                        f = 0.0f;
                        boolean z10 = true;
                        z = z8;
                        int ceil3 = (int) Math.ceil(textPaint3.measureText("… ".concat(M0)) + cm.M(1.0f));
                        int i13 = 0;
                        float f5 = 0.0f;
                        while (true) {
                            z6 = z10;
                            if (i13 >= i12) {
                                break;
                            }
                            f5 = Math.max(f5, n5.getLineRight(i13));
                            i13++;
                            z10 = z6;
                        }
                        int i14 = i12 - 1;
                        int lineStart = n5.getLineStart(i14);
                        int lineEnd = n5.getLineEnd(i14) - 1;
                        while (lineEnd >= lineStart && n5.getPrimaryHorizontal(lineEnd) >= f5 - ceil3) {
                            lineEnd--;
                        }
                        while (lineEnd >= lineStart && !Character.isWhitespace(charSequence7.charAt(lineEnd))) {
                            lineEnd--;
                        }
                        SpannableStringBuilder append = new SpannableStringBuilder(charSequence7.subSequence(0, lineEnd)).append((CharSequence) "… ").append((CharSequence) M0);
                        append.setSpan(new lg7(), append.length() - M0.length(), append.length(), 33);
                        try {
                            n5 = n5(append, textPaint3, m12, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0 ? z6 : false);
                            charSequence = append;
                            if (this.H2) {
                                M2 = cm.M(32.0f);
                            } else {
                                if (!this.I2) {
                                    i = m12;
                                    int lineCount2 = n5.getLineCount();
                                    int i15 = this.R1;
                                    int i16 = i15 < 50 ? 5 : 10;
                                    z2 = Build.VERSION.SDK_INT < 24 && i15 < 50;
                                    int ceil4 = !z2 ? 1 : (int) Math.ceil(lineCount2 / i16);
                                    arrayList = new ArrayList();
                                    if (!(charSequence instanceof Spanned) && (this.G2 || this.C2)) {
                                        R((Spanned) charSequence, arrayList);
                                    } else {
                                        if (!z2 || ceil4 == 1) {
                                            i2 = m12;
                                            z7 = false;
                                            arrayList.add(new tg7(0, n5.getText().length()));
                                            int size = arrayList.size();
                                            this.E2 = z7;
                                            this.F2 = z7;
                                            this.J2 = z7;
                                            this.H2 = z7;
                                            this.I2 = z7;
                                            int i17 = i2;
                                            i5 = 0;
                                            CharSequence charSequence8 = charSequence;
                                            while (i5 < arrayList.size()) {
                                                rg7 rg7Var = new rg7();
                                                tg7 tg7Var = (tg7) arrayList.get(i5);
                                                boolean z11 = tg7Var.d;
                                                int i18 = tg7Var.a;
                                                int i19 = tg7Var.b;
                                                String str = tg7Var.f;
                                                rg7Var.L = z11;
                                                rg7Var.M = tg7Var.c;
                                                boolean z12 = tg7Var.e;
                                                rg7Var.N = z12;
                                                if (z12) {
                                                    rg7Var.I = this;
                                                }
                                                rg7Var.c = i5;
                                                rg7Var.a = i5 == 0;
                                                boolean z13 = i5 == arrayList.size() - 1;
                                                rg7Var.b = z13;
                                                boolean z14 = rg7Var.a;
                                                boolean z15 = z13;
                                                if (z14) {
                                                    this.E2 = rg7Var.L;
                                                }
                                                if (z15) {
                                                    this.J2 = rg7Var.M;
                                                    this.F2 = rg7Var.L;
                                                }
                                                this.H2 = z14 && z15 && rg7Var.M;
                                                this.I2 = z14 && z15 && !rg7Var.M && rg7Var.L;
                                                float f6 = 8.0f;
                                                if (rg7Var.M) {
                                                    if (!z14) {
                                                        f6 = 6.0f;
                                                    } else if (z15) {
                                                        int M3 = cm.M(6.0f);
                                                        rg7Var.h = M3;
                                                        rg7Var.f = M3;
                                                        z4 = z;
                                                    }
                                                    rg7Var.f = cm.M(f6);
                                                    rg7Var.h = cm.M(7.0f);
                                                    z4 = z;
                                                } else {
                                                    z4 = z;
                                                    if (rg7Var.L) {
                                                        if (z9) {
                                                            rg7Var.p(str, z4);
                                                            rg7Var.f = rg7Var.i() + (rg7Var.a ? 0 : cm.M(8.0f));
                                                            rg7Var.h = cm.M(12.0f) + (rg7Var.b ? 0 : cm.M(8.0f));
                                                        } else {
                                                            rg7Var.o(i19 - i18, str, z4);
                                                            rg7Var.f = cm.M(4.0f) + rg7Var.Q + (rg7Var.a ? 0 : cm.M(5.0f));
                                                            rg7Var.h = cm.M(4.0f) + (rg7Var.b ? 0 : cm.M(7.0f)) + (rg7Var.R ? cm.M(38.0f) : 0);
                                                        }
                                                    }
                                                }
                                                if (rg7Var.L) {
                                                    int i20 = i19 - i18;
                                                    z = z4;
                                                    textPaint = i20 > 220 ? j6c.l2 : i20 > 80 ? j6c.k2 : j6c.j2;
                                                } else {
                                                    z = z4;
                                                    textPaint = textPaint3;
                                                }
                                                CharSequence subSequence = charSequence8.subSequence(i18, i19);
                                                if (rg7Var.M) {
                                                    c = cm.M(24.0f);
                                                } else if (rg7Var.L) {
                                                    c = rg7Var.c();
                                                } else {
                                                    i6 = i;
                                                    int i21 = i6;
                                                    if (size != 1) {
                                                        if (rg7Var.L && !rg7Var.M && (n5.getText() instanceof Spannable)) {
                                                            SpannableString b = !TextUtils.isEmpty(str) ? ao2.b(subSequence.toString(), str) : new SpannableString(subSequence.toString());
                                                            rg7Var.s = i21;
                                                            n5 = n5(b, textPaint, i21, this.R1 >= 4 ? -1.0f : f, this.P1 > 0);
                                                            i17 = i21;
                                                        } else {
                                                            rg7Var.s = i17;
                                                        }
                                                        rg7Var.e = n5;
                                                        rg7Var.n = 0;
                                                        rg7Var.r = n5.getText().length();
                                                        rg7Var.w = n5.getHeight();
                                                        rg7Var.J = (int) Math.min(textPaint3.getTextSize() * 1.4f * 3.0f, rg7Var.w);
                                                        int i22 = this.P1;
                                                        if (i22 != 0) {
                                                            if (i22 == 1) {
                                                                rg7Var.f -= cm.M(5.3f);
                                                            } else if (i22 == 2) {
                                                                rg7Var.f -= cm.M(4.5f);
                                                            } else if (i22 == 3) {
                                                                rg7Var.f -= cm.M(4.2f);
                                                            }
                                                        }
                                                    } else {
                                                        if (i19 < i18) {
                                                            z5 = z9;
                                                            textPaint2 = textPaint3;
                                                            charSequence2 = charSequence8;
                                                            arrayList2 = arrayList;
                                                        } else {
                                                            rg7Var.n = i18;
                                                            rg7Var.r = i19;
                                                            try {
                                                                SpannableString valueOf = (!rg7Var.L || rg7Var.M) ? SpannableString.valueOf(subSequence) : ao2.b(subSequence.toString(), str);
                                                                rg7Var.s = i21;
                                                                StaticLayout n52 = n5(valueOf, textPaint, i21, this.R1 >= 4 ? -1.0f : f, false);
                                                                rg7Var.e = n52;
                                                                rg7Var.w = n52.getHeight();
                                                                rg7Var.J = (int) Math.min(textPaint3.getTextSize() * 1.4f * 3.0f, rg7Var.w);
                                                            } catch (Exception e) {
                                                                z5 = z9;
                                                                textPaint2 = textPaint3;
                                                                charSequence2 = charSequence8;
                                                                arrayList2 = arrayList;
                                                                pj4.g(e, true);
                                                            }
                                                        }
                                                        i5++;
                                                        z9 = z5;
                                                        textPaint3 = textPaint2;
                                                        charSequence8 = charSequence2;
                                                        arrayList = arrayList2;
                                                    }
                                                    this.B2.add(rg7Var);
                                                    lineCount = rg7Var.e.getLineCount();
                                                    lineLeft = rg7Var.e.getLineLeft(lineCount - 1);
                                                    if (i5 == 0 && lineLeft >= f) {
                                                        this.x2 = lineLeft;
                                                    }
                                                    float f7 = lineLeft;
                                                    float f8 = rg7Var.e.getLineWidth(lineCount - 1);
                                                    if (rg7Var.M) {
                                                        if (rg7Var.L) {
                                                            c2 = rg7Var.c();
                                                        }
                                                        ArrayList arrayList4 = arrayList;
                                                        ceil = (int) Math.ceil(f8);
                                                        if (ceil > i + 80) {
                                                            ceil = i;
                                                        }
                                                        i7 = size - 1;
                                                        if (i5 == i7) {
                                                            this.u2 = ceil;
                                                        }
                                                        float f9 = ceil;
                                                        int i23 = i17;
                                                        z5 = z9;
                                                        textPaint2 = textPaint3;
                                                        ceil2 = (int) Math.ceil(Math.max(0.0f, f7) + f9);
                                                        if (rg7Var.M) {
                                                            rg7Var.H = 0.0f;
                                                            int i24 = 0;
                                                            while (i24 < lineCount) {
                                                                try {
                                                                    i10 = ceil;
                                                                    try {
                                                                        rg7Var.H = Math.max(rg7Var.H, rg7Var.e.getLineRight(i24));
                                                                    } catch (Exception unused) {
                                                                        rg7Var.H = this.v2;
                                                                        i24++;
                                                                        ceil = i10;
                                                                    }
                                                                } catch (Exception unused2) {
                                                                    i10 = ceil;
                                                                }
                                                                i24++;
                                                                ceil = i10;
                                                            }
                                                        }
                                                        int i25 = ceil;
                                                        if (lineCount > 1) {
                                                            int i26 = ceil2;
                                                            int i27 = i25;
                                                            int i28 = 0;
                                                            float f10 = 0.0f;
                                                            float f11 = 0.0f;
                                                            boolean z16 = false;
                                                            CharSequence charSequence9 = charSequence8;
                                                            while (i28 < lineCount) {
                                                                int i29 = lineCount;
                                                                try {
                                                                    f2 = rg7Var.e.getLineWidth(i28);
                                                                } catch (Exception unused3) {
                                                                    f2 = 0.0f;
                                                                }
                                                                if (rg7Var.M) {
                                                                    c4 = cm.M(32.0f);
                                                                } else {
                                                                    if (rg7Var.L) {
                                                                        c4 = rg7Var.c();
                                                                    }
                                                                    float f12 = rg7Var.e.getLineLeft(i28);
                                                                    float f13 = f12;
                                                                    if (f2 <= i + 20) {
                                                                        f3 = i;
                                                                        staticLayout2 = n5;
                                                                        f4 = 0.0f;
                                                                    } else {
                                                                        f3 = f2;
                                                                        staticLayout2 = n5;
                                                                        f4 = f13;
                                                                    }
                                                                    CharSequence charSequence10 = charSequence9;
                                                                    if (f4 > 0.0f) {
                                                                        arrayList3 = arrayList4;
                                                                        if (rg7Var.e.getParagraphDirection(i28) != -1) {
                                                                            rg7Var.x = (byte) (rg7Var.x | 2);
                                                                            i9 = 1;
                                                                            if (z16 && f4 == 0.0f) {
                                                                                try {
                                                                                    if (rg7Var.e.getParagraphDirection(i28) != i9) {
                                                                                    }
                                                                                } catch (Exception unused4) {
                                                                                }
                                                                                z16 = true;
                                                                            }
                                                                            f11 = Math.max(f11, f3);
                                                                            float f14 = f4 + f3;
                                                                            float max2 = Math.max(f10, f14);
                                                                            i27 = Math.max(i27, (int) Math.ceil(f3));
                                                                            i26 = Math.max(i26, (int) Math.ceil(f14));
                                                                            i28++;
                                                                            f10 = max2;
                                                                            lineCount = i29;
                                                                            n5 = staticLayout2;
                                                                            charSequence9 = charSequence10;
                                                                            arrayList4 = arrayList3;
                                                                        }
                                                                    } else {
                                                                        arrayList3 = arrayList4;
                                                                    }
                                                                    this.x2 = Math.min(this.x2, f4);
                                                                    i9 = 1;
                                                                    rg7Var.x = (byte) (rg7Var.x | 1);
                                                                    this.w2 = true;
                                                                    if (z16) {
                                                                        if (rg7Var.e.getParagraphDirection(i28) != i9) {
                                                                        }
                                                                        z16 = true;
                                                                    }
                                                                    f11 = Math.max(f11, f3);
                                                                    float f142 = f4 + f3;
                                                                    float max22 = Math.max(f10, f142);
                                                                    i27 = Math.max(i27, (int) Math.ceil(f3));
                                                                    i26 = Math.max(i26, (int) Math.ceil(f142));
                                                                    i28++;
                                                                    f10 = max22;
                                                                    lineCount = i29;
                                                                    n5 = staticLayout2;
                                                                    charSequence9 = charSequence10;
                                                                    arrayList4 = arrayList3;
                                                                }
                                                                f2 += c4;
                                                                float f122 = rg7Var.e.getLineLeft(i28);
                                                                float f132 = f122;
                                                                if (f2 <= i + 20) {
                                                                }
                                                                CharSequence charSequence102 = charSequence9;
                                                                if (f4 > 0.0f) {
                                                                }
                                                                this.x2 = Math.min(this.x2, f4);
                                                                i9 = 1;
                                                                rg7Var.x = (byte) (rg7Var.x | 1);
                                                                this.w2 = true;
                                                                if (z16) {
                                                                }
                                                                f11 = Math.max(f11, f3);
                                                                float f1422 = f4 + f3;
                                                                float max222 = Math.max(f10, f1422);
                                                                i27 = Math.max(i27, (int) Math.ceil(f3));
                                                                i26 = Math.max(i26, (int) Math.ceil(f1422));
                                                                i28++;
                                                                f10 = max222;
                                                                lineCount = i29;
                                                                n5 = staticLayout2;
                                                                charSequence9 = charSequence102;
                                                                arrayList4 = arrayList3;
                                                            }
                                                            staticLayout = n5;
                                                            charSequence2 = charSequence9;
                                                            arrayList2 = arrayList4;
                                                            if (!z16) {
                                                                if (i5 == i7) {
                                                                    this.u2 = i27;
                                                                }
                                                                f10 = f11;
                                                            } else if (i5 == i7) {
                                                                this.u2 = ceil2;
                                                            }
                                                            max = Math.max(this.v2, (int) Math.ceil(f10));
                                                            this.v2 = max;
                                                            ceil2 = i26;
                                                            f = 0.0f;
                                                        } else {
                                                            staticLayout = n5;
                                                            charSequence2 = charSequence8;
                                                            arrayList2 = arrayList4;
                                                            f = 0.0f;
                                                            if (f7 > 0.0f) {
                                                                float min = Math.min(this.x2, f7);
                                                                this.x2 = min;
                                                                i8 = min == 0.0f ? (int) (f9 + f7) : i25;
                                                                this.w2 = size != 1;
                                                                rg7Var.x = (byte) (rg7Var.x | 1);
                                                            } else {
                                                                rg7Var.x = (byte) (rg7Var.x | 2);
                                                                i8 = i25;
                                                            }
                                                            max = Math.max(this.v2, Math.min(i, i8));
                                                            this.v2 = max;
                                                        }
                                                        if (rg7Var.Y) {
                                                            this.v2 = Math.max(max, i);
                                                        } else {
                                                            y2c y2cVar = rg7Var.P;
                                                            if (y2cVar != null) {
                                                                this.v2 = (int) Math.max(max, Math.min(y2cVar.c + cm.M(15.0f), rg7Var.e == null ? f : r8.getWidth()));
                                                            }
                                                        }
                                                        rg7Var.y.clear();
                                                        if (!this.N0 && !this.K2) {
                                                            if (rg7Var.M) {
                                                                if (rg7Var.L) {
                                                                    c3 = rg7Var.c();
                                                                }
                                                                b7b.b(null, rg7Var.e, -1, ceil2, null, rg7Var.y);
                                                            } else {
                                                                c3 = cm.M(32.0f);
                                                            }
                                                            ceil2 -= c3;
                                                            b7b.b(null, rg7Var.e, -1, ceil2, null, rg7Var.y);
                                                        }
                                                        i17 = i23;
                                                        n5 = staticLayout;
                                                        i5++;
                                                        z9 = z5;
                                                        textPaint3 = textPaint2;
                                                        charSequence8 = charSequence2;
                                                        arrayList = arrayList2;
                                                    } else {
                                                        c2 = cm.M(32.0f);
                                                    }
                                                    f8 += c2;
                                                    ArrayList arrayList42 = arrayList;
                                                    ceil = (int) Math.ceil(f8);
                                                    if (ceil > i + 80) {
                                                    }
                                                    i7 = size - 1;
                                                    if (i5 == i7) {
                                                    }
                                                    float f92 = ceil;
                                                    int i232 = i17;
                                                    z5 = z9;
                                                    textPaint2 = textPaint3;
                                                    ceil2 = (int) Math.ceil(Math.max(0.0f, f7) + f92);
                                                    if (rg7Var.M) {
                                                    }
                                                    int i252 = ceil;
                                                    if (lineCount > 1) {
                                                    }
                                                    if (rg7Var.Y) {
                                                    }
                                                    rg7Var.y.clear();
                                                    if (!this.N0) {
                                                        if (rg7Var.M) {
                                                        }
                                                        ceil2 -= c3;
                                                        b7b.b(null, rg7Var.e, -1, ceil2, null, rg7Var.y);
                                                    }
                                                    i17 = i232;
                                                    n5 = staticLayout;
                                                    i5++;
                                                    z9 = z5;
                                                    textPaint3 = textPaint2;
                                                    charSequence8 = charSequence2;
                                                    arrayList = arrayList2;
                                                }
                                                i6 = i - c;
                                                int i212 = i6;
                                                if (size != 1) {
                                                }
                                                this.B2.add(rg7Var);
                                                lineCount = rg7Var.e.getLineCount();
                                                lineLeft = rg7Var.e.getLineLeft(lineCount - 1);
                                                if (i5 == 0) {
                                                    this.x2 = lineLeft;
                                                }
                                                float f72 = lineLeft;
                                                float f82 = rg7Var.e.getLineWidth(lineCount - 1);
                                                if (rg7Var.M) {
                                                }
                                                f82 += c2;
                                                ArrayList arrayList422 = arrayList;
                                                ceil = (int) Math.ceil(f82);
                                                if (ceil > i + 80) {
                                                }
                                                i7 = size - 1;
                                                if (i5 == i7) {
                                                }
                                                float f922 = ceil;
                                                int i2322 = i17;
                                                z5 = z9;
                                                textPaint2 = textPaint3;
                                                ceil2 = (int) Math.ceil(Math.max(0.0f, f72) + f922);
                                                if (rg7Var.M) {
                                                }
                                                int i2522 = ceil;
                                                if (lineCount > 1) {
                                                }
                                                if (rg7Var.Y) {
                                                }
                                                rg7Var.y.clear();
                                                if (!this.N0) {
                                                }
                                                i17 = i2322;
                                                n5 = staticLayout;
                                                i5++;
                                                z9 = z5;
                                                textPaint3 = textPaint2;
                                                charSequence8 = charSequence2;
                                                arrayList = arrayList2;
                                            }
                                            if (this.C2) {
                                                if (this.v2 > this.T1 - cm.M(80 + ((!s5() || T3() || this.k.isThreadMessage) ? 0 : 52))) {
                                                    z3 = true;
                                                    this.D2 = z3;
                                                    return;
                                                }
                                            }
                                            z3 = false;
                                            this.D2 = z3;
                                            return;
                                        }
                                        int i30 = 0;
                                        int i31 = 0;
                                        while (i31 < ceil4) {
                                            int min2 = z2 ? lineCount2 : Math.min(i16, lineCount2 - i30);
                                            int lineStart2 = n5.getLineStart(i30);
                                            int i32 = min2 + i30;
                                            int i33 = m12;
                                            int lineEnd2 = n5.getLineEnd(i32 - 1);
                                            int i34 = lineEnd2 - 1;
                                            if (i34 >= 0) {
                                                i3 = i30;
                                                if (i34 < n5.getText().length() && n5.getText().charAt(i34) == '\n') {
                                                    i4 = lineEnd2 - 1;
                                                    if (i4 >= lineStart2) {
                                                        i30 = i3;
                                                    } else {
                                                        arrayList.add(new tg7(lineStart2, i4));
                                                        i30 = i32;
                                                    }
                                                    i31++;
                                                    m12 = i33;
                                                    z7 = false;
                                                }
                                            } else {
                                                i3 = i30;
                                            }
                                            i4 = lineEnd2;
                                            if (i4 >= lineStart2) {
                                            }
                                            i31++;
                                            m12 = i33;
                                            z7 = false;
                                        }
                                    }
                                    i2 = m12;
                                    int size2 = arrayList.size();
                                    this.E2 = z7;
                                    this.F2 = z7;
                                    this.J2 = z7;
                                    this.H2 = z7;
                                    this.I2 = z7;
                                    int i172 = i2;
                                    i5 = 0;
                                    CharSequence charSequence82 = charSequence;
                                    while (i5 < arrayList.size()) {
                                    }
                                    if (this.C2) {
                                    }
                                    z3 = false;
                                    this.D2 = z3;
                                    return;
                                }
                                M2 = cm.M(15.0f);
                            }
                            i = M2 + m12;
                            int lineCount22 = n5.getLineCount();
                            int i152 = this.R1;
                            if (i152 < 50) {
                            }
                            if (Build.VERSION.SDK_INT < 24) {
                            }
                            if (!z2) {
                            }
                            arrayList = new ArrayList();
                            if (!(charSequence instanceof Spanned)) {
                            }
                            if (z2) {
                            }
                            i2 = m12;
                            z7 = false;
                            arrayList.add(new tg7(0, n5.getText().length()));
                            int size22 = arrayList.size();
                            this.E2 = z7;
                            this.F2 = z7;
                            this.J2 = z7;
                            this.H2 = z7;
                            this.I2 = z7;
                            int i1722 = i2;
                            i5 = 0;
                            CharSequence charSequence822 = charSequence;
                            while (i5 < arrayList.size()) {
                            }
                            if (this.C2) {
                            }
                            z3 = false;
                            this.D2 = z3;
                            return;
                        } catch (Exception e2) {
                            pj4.g(e2, z6);
                            return;
                        }
                    }
                }
                z = z8;
                f = 0.0f;
                charSequence = charSequence7;
                if (this.H2) {
                }
                i = M2 + m12;
                int lineCount222 = n5.getLineCount();
                int i1522 = this.R1;
                if (i1522 < 50) {
                }
                if (Build.VERSION.SDK_INT < 24) {
                }
                if (!z2) {
                }
                arrayList = new ArrayList();
                if (!(charSequence instanceof Spanned)) {
                }
                if (z2) {
                }
                i2 = m12;
                z7 = false;
                arrayList.add(new tg7(0, n5.getText().length()));
                int size222 = arrayList.size();
                this.E2 = z7;
                this.F2 = z7;
                this.J2 = z7;
                this.H2 = z7;
                this.I2 = z7;
                int i17222 = i2;
                i5 = 0;
                CharSequence charSequence8222 = charSequence;
                while (i5 < arrayList.size()) {
                }
                if (this.C2) {
                }
                z3 = false;
                this.D2 = z3;
                return;
            }
            M = cm.M(32.0f);
            StaticLayout n53 = n5(charSequence7, textPaint3, m12, this.R1 < 4 ? -1.0f : 0.0f, this.P1 <= 0);
            if (this.j2) {
            }
            z = z8;
            f = 0.0f;
            charSequence = charSequence7;
            if (this.H2) {
            }
            i = M2 + m12;
            int lineCount2222 = n53.getLineCount();
            int i15222 = this.R1;
            if (i15222 < 50) {
            }
            if (Build.VERSION.SDK_INT < 24) {
            }
            if (!z2) {
            }
            arrayList = new ArrayList();
            if (!(charSequence instanceof Spanned)) {
            }
            if (z2) {
            }
            i2 = m12;
            z7 = false;
            arrayList.add(new tg7(0, n53.getText().length()));
            int size2222 = arrayList.size();
            this.E2 = z7;
            this.F2 = z7;
            this.J2 = z7;
            this.H2 = z7;
            this.I2 = z7;
            int i172222 = i2;
            i5 = 0;
            CharSequence charSequence82222 = charSequence;
            while (i5 < arrayList.size()) {
            }
            if (this.C2) {
            }
            z3 = false;
            this.D2 = z3;
            return;
        } catch (Exception e3) {
            pj4.g(e3, true);
            return;
        }
        m12 -= M;
        if (!(o1(this.k) instanceof TLRPC.TL_messageMediaGame)) {
        }
        CharSequence charSequence72 = this.v;
    }

    public final boolean n3() {
        return this.a != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e5, code lost:
    
        if (r4.translatedRichMessage == null) goto L100;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n6(boolean z) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ug7 ug7Var = this.C;
        boolean z2 = (ug7Var == null || ug7Var == this || !ug7Var.n6(z)) ? false : true;
        boc bocVar = ep7.s1(this.K1).o4;
        TLRPC.Message message = this.k;
        TLRPC.TL_textWithEntities tL_textWithEntities2 = message != null ? message.voiceTranscriptionOpen ? message.translatedVoiceTranscription : message.translatedText : null;
        TLRPC.TL_textWithEntities tL_textWithEntities3 = (message == null || !message.summarizedOpen) ? null : message.summaryText;
        TLRPC.TL_textWithEntities tL_textWithEntities4 = (message == null || !message.summarizedOpen) ? null : message.translatedSummaryText;
        if (tL_textWithEntities4 == null || message == null || !message.summarizedOpen || !boc.x(this) || !boc.y(this) || !bocVar.B(B0(this.k)) || bocVar.z(B0(this.k)) || !TextUtils.equals(bocVar.m(B0(this.k)), this.k.translatedSummaryLanguage)) {
            TLRPC.Message message2 = this.k;
            if (message2 == null || !message2.summarizedOpen || !boc.x(this) || tL_textWithEntities3 == null) {
                if (this.k != null && boc.y(this) && bocVar.B(B0(this.k)) && !bocVar.z(B0(this.k))) {
                    if (tL_textWithEntities2 == null) {
                        TLRPC.Message message3 = this.k;
                        if (message3.translatedPoll == null) {
                        }
                    }
                    if (TextUtils.equals(bocVar.m(B0(this.k)), this.k.translatedToLanguage)) {
                        TLRPC.Message message4 = this.k;
                        TLRPC.TL_textWithEntities tL_textWithEntities5 = message4.translatedText;
                        if (tL_textWithEntities5 != null) {
                            synchronized (bocVar.w) {
                                unc uncVar = (unc) bocVar.w.get(B0(message4) + "_" + message4.id);
                                tL_textWithEntities = uncVar == null ? null : uncVar.d;
                            }
                            if (tL_textWithEntities5 == tL_textWithEntities) {
                                Log.d("NEWSTR", "show " + B0(this.k) + "_" + f1() + " translated=" + this.L2 + " type=" + this.D + " obj=" + System.identityHashCode(this));
                            }
                        }
                        if (!this.L2 || this.M2) {
                            this.L2 = true;
                            this.M2 = false;
                            if (this.D == 36) {
                                n0(null);
                                return true;
                            }
                            if (tL_textWithEntities2 != null) {
                                k(tL_textWithEntities2.text);
                                k0();
                            }
                            return true;
                        }
                    }
                }
                TLRPC.Message message5 = this.k;
                if (message5 != null && (z || this.L2 || this.M2)) {
                    this.L2 = false;
                    this.M2 = false;
                    if (this.D == 36) {
                        n0(null);
                        return true;
                    }
                    k(message5.message);
                    k0();
                    return true;
                }
            } else if (!this.M2 || this.L2) {
                this.M2 = true;
                this.L2 = false;
                k(tL_textWithEntities3.text);
                k0();
                return true;
            }
        } else if (!this.M2 || !this.L2) {
            this.M2 = true;
            this.L2 = true;
            k(tL_textWithEntities4.text);
            k0();
            return true;
        }
        return z2;
    }

    public final boolean o() {
        TLRPC.MessageMedia o1 = o1(this.k);
        if (!(o1 instanceof TLRPC.TL_messageMediaToDo) || q3(this.k)) {
            return false;
        }
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) o1;
        if (tL_messageMediaToDo.todo.list.size() >= ep7.s1(this.K1).q4.H3.f()) {
            return false;
        }
        if (T3()) {
            return true;
        }
        TLRPC.TodoList todoList = tL_messageMediaToDo.todo;
        return todoList.others_can_complete && todoList.others_can_append;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0() {
        boolean z;
        int i;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        if (this.y != null) {
            return;
        }
        TLRPC.WebPage webPage = this.f3;
        if (webPage == null) {
            webPage = o1(this.k) instanceof TLRPC.TL_messageMediaWebPage ? ((TLRPC.TL_messageMediaWebPage) o1(this.k)).webpage : null;
        }
        if (webPage != null) {
            for (int i2 = 0; i2 < webPage.attributes.size(); i2++) {
                TLRPC.WebPageAttribute webPageAttribute = webPage.attributes.get(i2);
                if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem) != null && storyItem.caption != null) {
                    this.y = new SpannableStringBuilder(tL_webPageAttributeStory.storyItem.caption);
                    this.B1 = tL_webPageAttributeStory.storyItem.entities;
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (this.y == null) {
            if ((o1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && (o1(this.k).webpage instanceof TLRPC.TL_webPage) && o1(this.k).webpage.description != null) {
                this.y = Spannable.Factory.getInstance().newSpannable(o1(this.k).webpage.description);
                String str = o1(this.k).webpage.site_name;
                if (str != null) {
                    str = str.toLowerCase();
                }
                i = "instagram".equals(str) ? 1 : "twitter".equals(str) ? 2 : 0;
                if (TextUtils.isEmpty(this.y)) {
                    if (M(this.y)) {
                        try {
                            cm.c((Spannable) this.y, 1, false, true);
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                    }
                    CharSequence m = m14.m(this.y, j6c.i2.getFontMetricsInt(), false, null, 0);
                    this.y = m;
                    ArrayList arrayList = this.B1;
                    if (arrayList != null) {
                        b(m, arrayList, S3(), z, false, !z, 0);
                        H5(this.y, this.B1, j6c.i2.getFontMetricsInt(), false);
                    }
                    if (i != 0) {
                        if (!(this.y instanceof Spannable)) {
                            this.y = new SpannableStringBuilder(this.y);
                        }
                        h(T3(), this.y, false, i, 0, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if ((o1(this.k) instanceof TLRPC.TL_messageMediaGame) && o1(this.k).game.description != null) {
                this.y = Spannable.Factory.getInstance().newSpannable(o1(this.k).game.description);
            } else if ((o1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && o1(this.k).description != null) {
                this.y = Spannable.Factory.getInstance().newSpannable(o1(this.k).description);
            }
        }
        i = 0;
        if (TextUtils.isEmpty(this.y)) {
        }
    }

    public final boolean o3() {
        return q3(this.k);
    }

    public final boolean o4() {
        TLRPC.Peer peer;
        TLRPC.MessageFwdHeader messageFwdHeader = this.k.fwd_from;
        if (messageFwdHeader == null || (peer = messageFwdHeader.saved_from_peer) == null || peer.channel_id == 0) {
            return false;
        }
        return dg2.n0(ep7.s1(this.K1).M0(Long.valueOf(this.k.fwd_from.saved_from_peer.channel_id)));
    }

    public final void o5() {
        TLRPC.TL_messageReactions tL_messageReactions = this.k.reactions;
        if (tL_messageReactions == null || tL_messageReactions.recent_reactions == null) {
            return;
        }
        boolean z = false;
        for (int i = 0; i < this.k.reactions.recent_reactions.size(); i++) {
            if (this.k.reactions.recent_reactions.get(i).unread) {
                this.k.reactions.recent_reactions.get(i).unread = false;
                z = true;
            }
        }
        if (z) {
            int i2 = this.K1;
            sr7 a0 = sr7.a0(i2);
            TLRPC.Message message = this.k;
            a0.J(new lq7(a0, message.dialog_id, e2(i2, message, false, false), this.k.id, (byte) 7));
        }
    }

    public final void p0(TLRPC.User user, boolean z) {
        String str;
        String a0;
        if (user == null) {
            user = ep7.s1(this.K1).X1(Long.valueOf(B0(this.k)));
        }
        String k = user != null ? muc.k(user, true) : "";
        try {
            if ("XTR".equals(this.k.action.currency)) {
                str = "XTR " + this.k.action.total_amount;
            } else {
                on6 D0 = on6.D0();
                TLRPC.MessageAction messageAction = this.k.action;
                str = D0.p(messageAction.total_amount, messageAction.currency);
            }
        } catch (Exception e) {
            pj4.g(e, true);
            str = "<error>";
        }
        ug7 ug7Var = this.C;
        if (ug7Var == null || !(n1(ug7Var) instanceof TLRPC.TL_messageMediaInvoice)) {
            TLRPC.MessageAction messageAction2 = this.k.action;
            int i = messageAction2.subscription_until_date;
            if (i != 0) {
                long j = i;
                if (z) {
                    a0 = on6.a0(null, null, 2131746971, k, str, on6.x(j, false));
                    this.v = a0;
                } else {
                    a0 = on6.a0(null, null, 2131746965, str, k, on6.x(j, false));
                    this.v = a0;
                }
            } else if (!messageAction2.recurring_init || z) {
                a0 = on6.a0(null, null, 2131746969, str, k);
                this.v = a0;
            } else {
                a0 = on6.a0(null, null, 2131746968, str, k);
                this.v = a0;
            }
        } else {
            TLRPC.MessageAction messageAction3 = this.k.action;
            if (messageAction3.subscription_until_date != 0) {
                ug7 ug7Var2 = this.C;
                if (z) {
                    a0 = on6.a0(null, null, 2131746970, k, str, n1(ug7Var2).title, on6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                } else {
                    a0 = on6.a0(null, null, 2131746966, str, k, n1(ug7Var2).title, on6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                }
            } else if (!messageAction3.recurring_init || z) {
                a0 = on6.a0(null, null, 2131746972, str, k, n1(this.C).title);
                this.v = a0;
            } else {
                a0 = on6.a0(null, null, 2131746967, str, k, n1(this.C).title);
                this.v = a0;
            }
        }
        this.v = fhb.b1(a0);
    }

    public final int p1() {
        boolean z = this.y0;
        return this.z0 ? (z ? 1 : 0) | 2 : z ? 1 : 0;
    }

    public final ArrayList p2() {
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        ArrayList arrayList = new ArrayList();
        if (o1(this.k) != null && o1(this.k).webpage != null && (page = (webPage = o1(this.k).webpage).cached_page) != null) {
            ArrayList<TL_iv.PageBlock> arrayList2 = page.blocks;
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_iv.PageBlock pageBlock = arrayList2.get(i);
                if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                    for (int i2 = 0; i2 < pageblockslideshow.items.size(); i2++) {
                        arrayList.add(s1(webPage, pageblockslideshow.items.get(i2)));
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                    for (int i3 = 0; i3 < pageblockcollage.items.size(); i3++) {
                        arrayList.add(s1(webPage, pageblockcollage.items.get(i3)));
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean p3() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Message message = this.k;
        TLRPC.Peer peer = message.from_id;
        if (!(peer instanceof TLRPC.TL_peerChannel) || (messageFwdHeader = message.fwd_from) == null || messageFwdHeader.channel_post == 0) {
            return false;
        }
        TLRPC.Peer peer2 = messageFwdHeader.saved_from_peer;
        return (peer2 instanceof TLRPC.TL_peerChannel) && peer.channel_id == peer2.channel_id;
    }

    public final boolean p4() {
        int i;
        TLRPC.Message message = this.k;
        return message instanceof TLRPC.TL_message_secret ? (((o1(message) instanceof TLRPC.TL_messageMediaPhoto) || y3(this.k)) && (i = this.k.ttl) > 0 && i <= 60) || W4(this.k) || l4() || Q4(this.k) : (message instanceof TLRPC.TL_message) && o1(message) != null && o1(this.k).ttl_seconds != 0 && ((o1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || (o1(this.k) instanceof TLRPC.TL_messageMediaDocument));
    }

    public final void p5() {
        int i;
        TLRPC.TL_messageReactions tL_messageReactions;
        CharSequence m;
        TLRPC.SuggestedPost suggestedPost;
        TLRPC.Message message;
        if (this.G0) {
            return;
        }
        this.x0 = 0;
        this.q2 = null;
        ArrayList arrayList = new ArrayList();
        boolean Z5 = Z5();
        this.N2 = Z5;
        if (!Z5 && (message = this.k) != null) {
            TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                if (tL_replyInlineMarkup.rows != null) {
                    for (int i2 = 0; i2 < tL_replyInlineMarkup.rows.size(); i2++) {
                        ArrayList<TL_keyboard.KeyboardInlineButton> arrayList2 = tL_replyInlineMarkup.rows.get(i2).buttons;
                        gs0[] gs0VarArr = new gs0[arrayList2.size()];
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            gs0VarArr[i3] = new gs0(arrayList2.get(i3));
                        }
                        arrayList.add(gs0VarArr);
                    }
                }
            }
        }
        TLRPC.Message message2 = this.k;
        boolean z = (message2 == null || (suggestedPost = message2.suggested_post) == null || suggestedPost.rejected || suggestedPost.accepted || r4() || s4()) ? false : true;
        if (z) {
            long e = ztc.h(this.K1).e();
            long n = gl3.n(this.k.saved_peer_id);
            long n2 = gl3.n(this.k.from_id);
            boolean z2 = e == n;
            boolean z3 = n == n2;
            if (!z2 ? !z3 : z3) {
                z = false;
            }
        }
        byte b = 2;
        if (z) {
            i = !arrayList.isEmpty() ? 1 << (arrayList.size() - 1) : 0;
            arrayList.add(new fs0[]{new hs0(1, 2131746694, R.drawable.filled_bot_decline_24), new hs0(2, 2131746695, R.drawable.filled_bot_approve_24)});
            arrayList.add(new fs0[]{new hs0(3, 2131746693, R.drawable.filled_bot_suggest_24)});
        } else {
            i = 0;
        }
        if (!arrayList.isEmpty()) {
            this.q2 = new rd((fs0[][]) arrayList.toArray(new fs0[arrayList.size()][]), i, b);
        }
        rd rdVar = this.q2;
        if ((rdVar != null && !t2()) || ((tL_messageReactions = this.k.reactions) != null && !tL_messageReactions.results.isEmpty())) {
            j6c.M();
            StringBuilder sb = this.F0;
            if (sb == null) {
                this.F0 = new StringBuilder();
            } else {
                sb.setLength(0);
            }
        }
        if (rdVar != null) {
            fs0[][] fs0VarArr = (fs0[][]) rdVar.c;
            if (t2()) {
                return;
            }
            for (int i4 = 0; i4 < fs0VarArr.length; i4++) {
                int length = fs0VarArr[i4].length;
                int i5 = 0;
                for (int i6 = 0; i6 < length; i6++) {
                    fs0 fs0Var = fs0VarArr[i4][i6];
                    StringBuilder sb2 = this.F0;
                    sb2.append(i4);
                    sb2.append(i6);
                    if ((fs0Var instanceof gs0) && nzb.c(((gs0) fs0Var).a, TL_keyboard.TL_inlineButtonTypeBuy.class) && (o1(this.k).flags & 4) != 0) {
                        m = on6.M0(2131746988, null);
                    } else {
                        String d = fs0Var.d();
                        if (d == null) {
                            d = "";
                        }
                        m = m14.m(d, j6c.q2.getFontMetricsInt(), false, null, 0);
                    }
                    StaticLayout staticLayout = new StaticLayout(m, j6c.q2, cm.M(2000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    if (staticLayout.getLineCount() > 0) {
                        float lineWidth = staticLayout.getLineWidth(0);
                        float lineLeft = staticLayout.getLineLeft(0);
                        if (lineLeft < lineWidth) {
                            lineWidth -= lineLeft;
                        }
                        if (fs0Var.c() != 0) {
                            lineWidth += cm.M(36.0f);
                        }
                        if (fs0Var.b() != 0) {
                            lineWidth += cm.M(36.0f);
                        }
                        i5 = ny6.c(4.0f, (int) Math.ceil(lineWidth), i5);
                    }
                }
                this.x0 = Math.max(this.x0, ((length - 1) * cm.M(5.0f)) + ((cm.M(12.0f) + i5) * length));
            }
        }
    }

    public final boolean q() {
        TLRPC.MessageMedia o1 = o1(this.k);
        if ((o1 instanceof TLRPC.TL_messageMediaToDo) && !q3(this.k)) {
            return T3() || ((TLRPC.TL_messageMediaToDo) o1).todo.others_can_complete;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r10v1, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    public final void q0(TLRPC.Chat chat, TLRPC.User user) {
        boolean z;
        if (user == 0 && chat == null) {
            boolean u32 = u3();
            int i = this.K1;
            user = user;
            if (u32) {
                user = ep7.s1(i).X1(Long.valueOf(this.k.from_id.user_id));
            }
            if (user == 0) {
                TLRPC.Peer peer = this.k.peer_id;
                if (peer instanceof TLRPC.TL_peerChannel) {
                    chat = ep7.s1(i).M0(Long.valueOf(this.k.peer_id.channel_id));
                } else if (peer instanceof TLRPC.TL_peerChat) {
                    chat = ep7.s1(i).M0(Long.valueOf(this.k.peer_id.chat_id));
                }
            }
        }
        ug7 ug7Var = this.C;
        if (ug7Var != null) {
            TLRPC.Message message = ug7Var.k;
            if (!(message instanceof TLRPC.TL_messageEmpty) && !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                if (ug7Var.N3()) {
                    String M0 = on6.M0(2131754587, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = K5(M0, "un1", chat);
                    return;
                }
                if (Q4(this.C.k)) {
                    String M02 = on6.M0(2131754579, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = K5(M02, "un1", chat);
                    return;
                }
                if (y3(this.C.k)) {
                    String M03 = on6.M0(2131754588, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = K5(M03, "un1", chat);
                    return;
                }
                if (W4(this.C.k)) {
                    String M04 = on6.M0(2131754578, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = K5(M04, "un1", chat);
                    return;
                }
                if (this.C.l4()) {
                    String M05 = on6.M0(2131754582, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = K5(M05, "un1", chat);
                    return;
                }
                if ((this.C.x4() || this.C.O2()) && !this.C.L2()) {
                    String M06 = on6.M0(2131754581, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = K5(M06, "un1", chat);
                    return;
                }
                if (n1(this.C) instanceof TLRPC.TL_messageMediaDocument) {
                    String M07 = on6.M0(2131754592, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = K5(M07, "un1", chat);
                    return;
                }
                if (n1(this.C) instanceof TLRPC.TL_messageMediaGeo) {
                    String M08 = on6.M0(2131754590, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = K5(M08, "un1", chat);
                    return;
                }
                if (n1(this.C) instanceof TLRPC.TL_messageMediaGeoLive) {
                    String M09 = on6.M0(2131754589, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = K5(M09, "un1", chat);
                    return;
                }
                if (n1(this.C) instanceof TLRPC.TL_messageMediaContact) {
                    String M010 = on6.M0(2131754593, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = K5(M010, "un1", chat);
                    return;
                }
                boolean z2 = n1(this.C) instanceof TLRPC.TL_messageMediaPoll;
                ug7 ug7Var2 = this.C;
                if (z2) {
                    if (((TLRPC.TL_messageMediaPoll) n1(ug7Var2)).poll.quiz) {
                        String M011 = on6.M0(2131754583, null);
                        if (user != 0) {
                            chat = user;
                        }
                        this.v = K5(M011, "un1", chat);
                        return;
                    }
                    String M012 = on6.M0(2131754584, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = K5(M012, "un1", chat);
                    return;
                }
                if (n1(ug7Var2) instanceof TLRPC.TL_messageMediaPhoto) {
                    String M013 = on6.M0(2131754585, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = K5(M013, "un1", chat);
                    return;
                }
                boolean z3 = n1(this.C) instanceof TLRPC.TL_messageMediaPaidMedia;
                ug7 ug7Var3 = this.C;
                if (z3) {
                    this.v = on6.G((int) ((TLRPC.TL_messageMediaPaidMedia) n1(ug7Var3)).stars_amount, "NotificationPinnedPaidMedia", chat != null ? chat.title : muc.r(user));
                    return;
                }
                boolean z4 = n1(ug7Var3) instanceof TLRPC.TL_messageMediaGame;
                ug7 ug7Var4 = this.C;
                if (z4) {
                    String a0 = on6.a0("ActionPinnedGame", null, 2131754591, "🎮 " + n1(ug7Var4).game.title);
                    if (user != 0) {
                        chat = user;
                    }
                    CharSequence K5 = K5(a0, "un1", chat);
                    this.v = K5;
                    this.v = m14.m(K5, j6c.i2.getFontMetricsInt(), false, null, 0);
                    return;
                }
                CharSequence charSequence = ug7Var4.v;
                if (charSequence == null || charSequence.length() <= 0) {
                    String M014 = on6.M0(2131754586, null);
                    if (user != 0) {
                        chat = user;
                    }
                    this.v = K5(M014, "un1", chat);
                    return;
                }
                CharSequence cloneSpans = cn.cloneSpans(this.C.v);
                if (cloneSpans.length() > 20) {
                    cloneSpans = cloneSpans.subSequence(0, 20);
                    z = true;
                } else {
                    z = false;
                }
                CharSequence m = m14.m(cloneSpans, j6c.i2.getFontMetricsInt(), true, null, 0);
                ug7 ug7Var5 = this.C;
                if (ug7Var5 != null && ug7Var5.k != null) {
                    m = ug7Var5.G5(m, j6c.i2.getFontMetricsInt());
                }
                l47.g(this.C, (Spannable) m);
                if (z) {
                    if (m instanceof SpannableStringBuilder) {
                        ((SpannableStringBuilder) m).append((CharSequence) "...");
                    } else if (m != null) {
                        m = new SpannableStringBuilder(m).append((CharSequence) "...");
                    }
                }
                SpannableStringBuilder n0 = cm.n0(on6.M0(2131754580, null), m);
                if (user != 0) {
                    chat = user;
                }
                this.v = K5(n0, "un1", chat);
                return;
            }
        }
        String M015 = on6.M0(2131754586, null);
        if (user != 0) {
            chat = user;
        }
        this.v = K5(M015, "un1", chat);
    }

    public final boolean q5() {
        a0d a0dVar;
        return (!I2(true) || (a0dVar = this.k3) == null) ? this.z0 : a0dVar.b();
    }

    public final void r0(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        TL_iv.RichMessage richMessage;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        boolean u2 = u2();
        TLRPC.Message message = this.k;
        if (u2) {
            TLRPC.TL_messageExtendedMediaPreview tL_messageExtendedMediaPreview = (TLRPC.TL_messageExtendedMediaPreview) message.media.extended_media.get(0);
            if (z) {
                j6(this.p0, Collections.singletonList(tL_messageExtendedMediaPreview.thumb));
            } else {
                this.p0 = new ArrayList(Collections.singletonList(tL_messageExtendedMediaPreview.thumb));
            }
            this.n0 = this.k;
            if (this.I1 == null) {
                Q();
                return;
            }
            return;
        }
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionChatEditPhoto) {
                TLRPC.Photo photo = messageAction.photo;
                if (z) {
                    ArrayList arrayList12 = this.p0;
                    if (arrayList12 != null && !arrayList12.isEmpty()) {
                        for (int i = 0; i < this.p0.size(); i++) {
                            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.p0.get(i);
                            int i2 = 0;
                            while (true) {
                                if (i2 < photo.sizes.size()) {
                                    TLRPC.PhotoSize photoSize2 = photo.sizes.get(i2);
                                    if (!(photoSize2 instanceof TLRPC.TL_photoSizeEmpty) && photoSize2.type.equals(photoSize.type)) {
                                        photoSize.location = photoSize2.location;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        }
                    }
                } else {
                    this.p0 = new ArrayList(photo.sizes);
                }
                if (photo.dc_id != 0 && (arrayList11 = this.p0) != null) {
                    int size = arrayList11.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) this.p0.get(i3)).location;
                        if (fileLocation != null) {
                            fileLocation.dc_id = photo.dc_id;
                            fileLocation.file_reference = photo.file_reference;
                        }
                    }
                }
                this.n0 = this.k.action.photo;
                return;
            }
            return;
        }
        if (this.n != null || this.o != null) {
            if (TextUtils.isEmpty(this.u) && b3(this.n)) {
                if (!z || (arrayList = this.p0) == null) {
                    ArrayList arrayList13 = new ArrayList();
                    this.p0 = arrayList13;
                    arrayList13.addAll(this.n.thumbs);
                } else if (!arrayList.isEmpty()) {
                    j6(this.p0, this.n.thumbs);
                }
                this.n0 = this.n;
                return;
            }
            return;
        }
        if (o1(message) == null || (o1(this.k) instanceof TLRPC.TL_messageMediaEmpty)) {
            TLRPC.Message message2 = this.k;
            if (message2 != null && (richMessage = message2.rich_message) != null) {
                TLRPC.Document a0 = a0(TL_iv.pageBlockGroup.unwrap(richMessage.blocks), richMessage);
                TL_iv.RichMessage richMessage2 = this.k.rich_message;
                TLRPC.Photo W = richMessage2 != null ? W(TL_iv.pageBlockGroup.unwrap(richMessage2.blocks), richMessage2) : null;
                if (a0 != null) {
                    if (b3(a0)) {
                        if (z) {
                            ArrayList arrayList14 = this.p0;
                            if (arrayList14 != null && !arrayList14.isEmpty()) {
                                j6(this.p0, a0.thumbs);
                            }
                        } else {
                            ArrayList arrayList15 = new ArrayList();
                            this.p0 = arrayList15;
                            arrayList15.addAll(a0.thumbs);
                        }
                        this.n0 = a0;
                        return;
                    }
                    return;
                }
                if (W != null) {
                    if (!z || (arrayList4 = this.p0) == null) {
                        this.p0 = new ArrayList(W.sizes);
                    } else if (!arrayList4.isEmpty()) {
                        j6(this.p0, W.sizes);
                    }
                    this.n0 = W;
                    if (this.I1 == null) {
                        Q();
                        return;
                    }
                    return;
                }
                return;
            }
            TLRPC.MessageMedia messageMedia = this.a1;
            if (messageMedia == null) {
                if (this.V0 != null) {
                    if (!z || (arrayList2 = this.p0) == null) {
                        this.p0 = new ArrayList(this.V0.sizes);
                    } else if (!arrayList2.isEmpty()) {
                        j6(this.p0, this.V0.sizes);
                    }
                    this.n0 = this.V0;
                    if (this.I1 == null) {
                        Q();
                        return;
                    }
                    return;
                }
                return;
            }
            TLRPC.Photo photo2 = messageMedia.photo;
            TLRPC.Document document = messageMedia.document;
            if (photo2 != null) {
                if (!z || (arrayList3 = this.p0) == null) {
                    this.p0 = new ArrayList(photo2.sizes);
                } else if (!arrayList3.isEmpty()) {
                    j6(this.p0, photo2.sizes);
                }
                this.n0 = photo2;
                return;
            }
            if (document == null || !b3(document)) {
                return;
            }
            if (z) {
                ArrayList arrayList16 = this.p0;
                if (arrayList16 != null && !arrayList16.isEmpty()) {
                    j6(this.p0, document.thumbs);
                }
            } else {
                ArrayList arrayList17 = new ArrayList();
                this.p0 = arrayList17;
                arrayList17.addAll(document.thumbs);
            }
            this.n0 = document;
            return;
        }
        boolean z2 = o1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message3 = this.k;
        if (z2) {
            TLRPC.Photo photo3 = o1(message3).photo;
            if (z && ((arrayList10 = this.p0) == null || arrayList10.size() == photo3.sizes.size())) {
                ArrayList arrayList18 = this.p0;
                if (arrayList18 != null && !arrayList18.isEmpty()) {
                    for (int i4 = 0; i4 < this.p0.size(); i4++) {
                        TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) this.p0.get(i4);
                        if (photoSize3 != null) {
                            int i5 = 0;
                            while (true) {
                                if (i5 >= photo3.sizes.size()) {
                                    break;
                                }
                                TLRPC.PhotoSize photoSize4 = photo3.sizes.get(i5);
                                if (photoSize4 != null && !(photoSize4 instanceof TLRPC.TL_photoSizeEmpty)) {
                                    if (photoSize4.type.equals(photoSize3.type)) {
                                        photoSize3.location = photoSize4.location;
                                        break;
                                    } else if ("s".equals(photoSize3.type) && (photoSize4 instanceof TLRPC.TL_photoStrippedSize)) {
                                        this.p0.set(i4, photoSize4);
                                        break;
                                    }
                                }
                                i5++;
                            }
                        }
                    }
                }
            } else {
                this.p0 = new ArrayList(photo3.sizes);
            }
            this.n0 = o1(this.k).photo;
            return;
        }
        boolean z3 = o1(message3) instanceof TLRPC.TL_messageMediaDocument;
        TLRPC.Message message4 = this.k;
        if (z3) {
            TLRPC.Photo photo4 = ((TLRPC.TL_messageMediaDocument) o1(message4)).video_cover;
            if (photo4 == null) {
                TLRPC.Document I0 = I0();
                if (b3(I0)) {
                    if (!z || (arrayList8 = this.p0) == null) {
                        ArrayList arrayList19 = new ArrayList();
                        this.p0 = arrayList19;
                        arrayList19.addAll(I0.thumbs);
                    } else if (!arrayList8.isEmpty()) {
                        j6(this.p0, I0.thumbs);
                    }
                    this.n0 = I0;
                    return;
                }
                return;
            }
            if (z && ((arrayList9 = this.p0) == null || arrayList9.size() == photo4.sizes.size())) {
                ArrayList arrayList20 = this.p0;
                if (arrayList20 != null && !arrayList20.isEmpty()) {
                    for (int i6 = 0; i6 < this.p0.size(); i6++) {
                        TLRPC.PhotoSize photoSize5 = (TLRPC.PhotoSize) this.p0.get(i6);
                        if (photoSize5 != null) {
                            int i7 = 0;
                            while (true) {
                                if (i7 >= photo4.sizes.size()) {
                                    break;
                                }
                                TLRPC.PhotoSize photoSize6 = photo4.sizes.get(i7);
                                if (photoSize6 != null && !(photoSize6 instanceof TLRPC.TL_photoSizeEmpty)) {
                                    if (photoSize6.type.equals(photoSize5.type)) {
                                        photoSize5.location = photoSize6.location;
                                        break;
                                    } else if ("s".equals(photoSize5.type) && (photoSize6 instanceof TLRPC.TL_photoStrippedSize)) {
                                        this.p0.set(i6, photoSize6);
                                        break;
                                    }
                                }
                                i7++;
                            }
                        }
                    }
                }
            } else {
                this.p0 = new ArrayList(photo4.sizes);
            }
            this.n0 = photo4;
            return;
        }
        boolean z4 = o1(message4) instanceof TLRPC.TL_messageMediaGame;
        TLRPC.Message message5 = this.k;
        if (!z4) {
            if (o1(message5) instanceof TLRPC.TL_messageMediaWebPage) {
                TLRPC.Photo photo5 = o1(this.k).webpage.photo;
                TLRPC.Document document2 = o1(this.k).webpage.document;
                if (photo5 != null) {
                    if (!z || (arrayList5 = this.p0) == null) {
                        this.p0 = new ArrayList(photo5.sizes);
                    } else if (!arrayList5.isEmpty()) {
                        j6(this.p0, photo5.sizes);
                    }
                    this.n0 = photo5;
                    return;
                }
                if (document2 == null || !b3(document2)) {
                    return;
                }
                if (z) {
                    ArrayList arrayList21 = this.p0;
                    if (arrayList21 != null && !arrayList21.isEmpty()) {
                        j6(this.p0, document2.thumbs);
                    }
                } else {
                    ArrayList arrayList22 = new ArrayList();
                    this.p0 = arrayList22;
                    arrayList22.addAll(document2.thumbs);
                }
                this.n0 = document2;
                return;
            }
            return;
        }
        TLRPC.Document document3 = o1(message5).game.document;
        if (document3 != null && b3(document3)) {
            if (z) {
                ArrayList arrayList23 = this.p0;
                if (arrayList23 != null && !arrayList23.isEmpty()) {
                    j6(this.p0, document3.thumbs);
                }
            } else {
                ArrayList arrayList24 = new ArrayList();
                this.p0 = arrayList24;
                arrayList24.addAll(document3.thumbs);
            }
            this.n0 = document3;
        }
        TLRPC.Photo photo6 = o1(this.k).game.photo;
        if (photo6 != null) {
            if (!z || (arrayList7 = this.q0) == null) {
                this.q0 = new ArrayList(photo6.sizes);
            } else if (!arrayList7.isEmpty()) {
                j6(this.q0, photo6.sizes);
            }
            this.o0 = photo6;
        }
        if (this.p0 != null || (arrayList6 = this.q0) == null) {
            return;
        }
        this.p0 = arrayList6;
        this.q0 = null;
        this.n0 = this.o0;
        this.o0 = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x01ab, code lost:
    
        if (r0 != null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01af, code lost:
    
        if (r10.ttl_seconds == 0) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x011e, code lost:
    
        if (P4(r6.document) != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012d, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x012b, code lost:
    
        if ((((org.telegram.tgnet.TLRPC.TL_messageExtendedMediaPreview) r7).flags & 4) != 0) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence r1(TLRPC.MessageMedia messageMedia) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String p;
        String str = null;
        if (messageMedia instanceof TLRPC.TL_messageMediaGiveaway) {
            return on6.M0(2131753479, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults) {
            return on6.M0(2131753379, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
            if (!messageMedia.via_mention) {
                return on6.M0(2131750497, null);
            }
            int i = this.K1;
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(messageMedia.user_id));
            if (X1 != null && (p = muc.p(X1)) != null) {
                StringBuilder sb = new StringBuilder();
                ny6.v(sb, ep7.s1(i).S2, "/", p, "/s/");
                sb.append(messageMedia.id);
                str = sb.toString();
            }
            if (str == null) {
                return "";
            }
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new frc("https://".concat(str), new a5c()), 0, spannableString.length(), 33);
            return spannableString;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaDice) {
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) messageMedia;
            return TextUtils.isEmpty(tL_messageMediaDice.emoticon) ? "🎲" : tL_messageMediaDice.emoticon.replace("️", "");
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
            return ((TLRPC.TL_messageMediaPoll) messageMedia).poll.quiz ? on6.M0(2131746051, null) : on6.M0(2131746791, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TLRPC.TodoList todoList = tL_messageMediaToDo.todo;
            return (todoList == null || (tL_textWithEntities = todoList.title) == null || tL_textWithEntities.text.isEmpty()) ? on6.M0(2131748144, null) : on6.V(null, null, 2131748142, h0(tL_messageMediaToDo.todo.title, T3()));
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
            int size = tL_messageMediaPaidMedia.extended_media.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i2);
                if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
                    TLRPC.MessageMedia messageMedia2 = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
                    if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    }
                    z = false;
                } else if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
                }
                if (z) {
                    break;
                }
            }
            return fhb.b1(on6.a0(null, null, 2131753934, size == 1 ? on6.M0(z ? 2131753918 : 2131753933, null) : on6.G(size, z ? "Media" : "Photos", new Object[0])));
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            return (messageMedia.ttl_seconds == 0 || (this.k instanceof TLRPC.TL_message_secret)) ? d1() != 0 ? on6.M0(2131754290, null) : I3() ? on6.M0(2131753947, null) : on6.M0(2131753933, null) : on6.M0(2131753962, null);
        }
        if (messageMedia != null) {
            if (!P4(messageMedia.document)) {
                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.Document document = messageMedia.document;
                    if (!(document instanceof TLRPC.TL_documentEmpty)) {
                    }
                }
            }
            return (messageMedia.ttl_seconds == 0 || (this.k instanceof TLRPC.TL_message_secret)) ? on6.M0(2131753918, null) : messageMedia.voice ? on6.M0(2131753914, null) : messageMedia.round ? on6.M0(2131753925, null) : on6.M0(2131753961, null);
        }
        if (messageMedia != null) {
            if (V4(messageMedia.document)) {
                return on6.M0(2131753967, null);
            }
            if (m4(messageMedia.document)) {
                return on6.M0(2131753926, null);
            }
        }
        if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
            return on6.M0(2131753946, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaGeoLive) {
            return on6.M0(2131753951, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaContact) {
            return on6.M0(2131753964, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            return this.k.message;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
            return messageMedia.description;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaUnsupported) {
            return on6.M0(2131743351, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaWidget) {
            return TextUtils.isEmpty(this.k.message) ? on6.M0(2131753911, null) : this.k.message;
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
            return null;
        }
        if (y4(messageMedia.document) || P2(messageMedia.document, true)) {
            String X12 = X1();
            return (X12 == null || X12.length() <= 0) ? on6.M0(2131753921, null) : ny6.m(X12, " ", on6.M0(2131753921, null));
        }
        if (N3()) {
            return on6.M0(2131753937, null);
        }
        if (y3(this.k)) {
            return on6.M0(2131753956, null);
        }
        String C = kj4.C(messageMedia.document);
        return !TextUtils.isEmpty(C) ? C : on6.M0(2131753960, null);
    }

    public final void r2(ArrayList arrayList, String[] strArr, boolean z, boolean z2) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z3 = false;
        for (int i = 0; i < arrayList.size(); i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= strArr.length) {
                    break;
                }
                if (((String) arrayList.get(i)).contains(strArr[i2])) {
                    z3 = true;
                    break;
                }
                i2++;
            }
            if (z3) {
                break;
            }
        }
        if (z3) {
            int i3 = 0;
            while (i3 < arrayList.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= strArr.length) {
                        arrayList.remove(i3);
                        i3--;
                        break;
                    } else if (!((String) arrayList.get(i3)).contains(strArr[i4])) {
                        i4++;
                    }
                }
                i3++;
            }
            if (arrayList.size() > 0) {
                Collections.sort(arrayList, new al6((byte) 13));
                String str = (String) arrayList.get(0);
                arrayList.clear();
                arrayList.add(str);
            }
        }
        this.a2 = arrayList;
        if (this.k.message != null) {
            j();
            CharSequence L2 = cm.L2(!TextUtils.isEmpty(this.z) ? this.z : D2(this.k) ? this.k.message : this.v, " ", "\n");
            if (z && (message = this.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.quote_text != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.k.reply_to.quote_text);
                b(spannableStringBuilder, this.k.reply_to.quote_entities, T3(), false, false, false, 0);
                SpannableString spannableString = new SpannableString("q ");
                mq2 mq2Var = new mq2(R.drawable.mini_quote, 0);
                mq2Var.y = j6c.v0(null, j6c.k6, false);
                spannableString.setSpan(mq2Var, 0, 1, 33);
                L2 = new SpannableStringBuilder(spannableString).append((CharSequence) spannableStringBuilder).append('\n').append(L2);
            }
            String charSequence = L2.toString();
            int length = charSequence.length();
            int indexOf = charSequence.toLowerCase().indexOf((String) arrayList.get(0));
            if (indexOf < 0) {
                indexOf = 0;
            }
            if (length > 120 && z2) {
                int max = Math.max(0, indexOf - 12);
                int min = Math.min(length, (indexOf - max) + indexOf + v18.s1);
                if (max > 0) {
                    while (max < indexOf && !Character.isWhitespace(charSequence.charAt(max))) {
                        max++;
                    }
                    while (max < indexOf && Character.isWhitespace(charSequence.charAt(max))) {
                        max++;
                    }
                }
                L2 = L2.subSequence(max, min);
                if (max > 0) {
                    L2 = new SpannableStringBuilder("…").append(L2);
                }
            }
            this.c2 = L2;
            this.b2 = z2;
        }
    }

    public final boolean r4() {
        TLRPC.Message message = this.k;
        if (message.send_state == 2 && message.id < 0) {
            return true;
        }
        if (!this.r1 || message.id <= 0) {
            return false;
        }
        return message.date < ConnectionsManager.getInstance(this.K1).getCurrentTime() - (this.k.video_processing_pending ? v18.W4 : 60);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r0.signature_profiles != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005d, code lost:
    
        if (B0(r9.k) == 489000) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean r5() {
        boolean z;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (this.D != 27) {
            if (!this.j2 && !this.n2 && !this.l2 && this.m2 == null && this.p2 == 0) {
                if (B0(this.k) < 0) {
                    TLRPC.Chat M0 = ep7.s1(this.K1).M0(Long.valueOf(-B0(this.k)));
                    if (!h3(this.k) || !dg2.V(M0)) {
                        if (M0 != null) {
                        }
                        z = false;
                    }
                }
                if (v4() || (!u3() && !t3() && !z && this.T == 0 && ((messageFwdHeader = this.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
                }
            }
            return true;
        }
        return false;
    }

    public boolean s(TLRPC.Chat chat, boolean z) {
        TLRPC.Message message;
        boolean B4 = B4();
        int i = this.K1;
        if (B4 && (message = this.k) != null && message.dialog_id == ztc.h(i).e()) {
            return true;
        }
        return (this.T == 0 && this.R0 == null && r(i, z, this.k, chat)) || h3(this.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SpannableStringBuilder s0(String str, String str2) {
        TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval;
        boolean z;
        boolean z2;
        TLRPC.Message message;
        TLRPC.Message message2 = this.k;
        if (message2 != null) {
            TLRPC.MessageAction messageAction = message2.action;
            if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction;
                if (tL_messageActionSuggestedPostApproval != null) {
                    return null;
                }
                jk m = jk.m(tL_messageActionSuggestedPostApproval.price);
                long n = gl3.n(this.k.peer_id);
                int i = this.K1;
                boolean z3 = dg2.z(i, 24, n);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                boolean z4 = false;
                if (tL_messageActionSuggestedPostApproval.balance_too_low) {
                    ny6.t(null, null, 2131743887, new Object[]{str2}, spannableStringBuilder);
                    return spannableStringBuilder;
                }
                byte b = 2;
                if (tL_messageActionSuggestedPostApproval.rejected) {
                    ug7 ug7Var = this.C;
                    if (ug7Var == null || (message = ug7Var.k) == null) {
                        z = false;
                        z2 = true;
                    } else {
                        long n2 = gl3.n(message.from_id);
                        z2 = n2 == gl3.n(this.C.k.saved_peer_id);
                        z = n2 == ztc.h(i).e();
                    }
                    ny6.t(null, null, TextUtils.isEmpty(tL_messageActionSuggestedPostApproval.reject_comment) ? z ? 2131743889 : 2131743891 : z ? 2131743888 : 2131743890, new Object[]{z2 ? str : str2}, spannableStringBuilder);
                    if (!TextUtils.isEmpty(tL_messageActionSuggestedPostApproval.reject_comment)) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.8f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        int length = spannableStringBuilder.length();
                        spannableStringBuilder.append('\"');
                        spannableStringBuilder.append((CharSequence) tL_messageActionSuggestedPostApproval.reject_comment);
                        spannableStringBuilder.append('\"');
                        spannableStringBuilder.setSpan(new nl(b, v18.t3, z4), length, spannableStringBuilder.length(), 33);
                        return spannableStringBuilder;
                    }
                } else {
                    int g = (int) ep7.s1(i).q4.h.g(TimeUnit.HOURS);
                    int i2 = tL_messageActionSuggestedPostApproval.schedule_date;
                    if (i2 > 0) {
                        ny6.t(null, null, tL_messageActionSuggestedPostApproval.schedule_date > ConnectionsManager.getInstance(i).getCurrentTime() ? z3 ? 2131743885 : 2131743877 : z3 ? 2131743884 : 2131743876, new Object[]{str, on6.x(i2, true)}, spannableStringBuilder);
                    } else {
                        ny6.t(null, null, z3 ? 2131743883 : 2131743875, new Object[]{str}, spannableStringBuilder);
                    }
                    if (m != null) {
                        kk kkVar = m.a;
                        if (!m.l()) {
                            kk kkVar2 = kk.b;
                            boolean z5 = kkVar == kkVar2;
                            String a0 = z3 ? on6.a0(null, null, 2131743882, str2, m.b()) : on6.a0(null, null, 2131743874, m.b());
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) fhb.d1(cm.V2(a0), kkVar == kkVar2));
                            int i3 = z5 ? z3 ? 2131743880 : 2131743872 : z3 ? 2131743881 : 2131743873;
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            ny6.t(null, null, i3, new Object[]{str, Integer.valueOf(g)}, spannableStringBuilder);
                            int i4 = z5 ? z3 ? 2131743878 : 2131743870 : z3 ? 2131743879 : 2131743871;
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            ny6.t(null, null, i4, new Object[]{str, Integer.valueOf(g)}, spannableStringBuilder);
                        }
                    }
                }
                return spannableStringBuilder;
            }
        }
        tL_messageActionSuggestedPostApproval = null;
        if (tL_messageActionSuggestedPostApproval != null) {
        }
    }

    public final ug7 s1(TLRPC.WebPage webPage, TL_iv.PageBlock pageBlock) {
        TLRPC.TL_message tL_message = null;
        r2 = null;
        TLRPC.Photo photo = null;
        if (!(pageBlock instanceof TL_iv.pageBlockPhoto)) {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                if (L0(webPage, pageblockvideo.video_id) != webPage.document) {
                    tL_message = new TLRPC.TL_message();
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.document = L0(webPage, pageblockvideo.video_id);
                }
                return this;
            }
            tL_message.message = "";
            tL_message.realId = f1();
            tL_message.id = Utilities.b.nextInt();
            TLRPC.Message message = this.k;
            tL_message.date = message.date;
            tL_message.peer_id = message.peer_id;
            tL_message.out = message.out;
            tL_message.from_id = message.from_id;
            return new ug7(this.K1, tL_message, false, true);
        }
        long j = ((TL_iv.pageBlockPhoto) pageBlock).photo_id;
        if (webPage.cached_page != null) {
            TLRPC.Photo photo2 = webPage.photo;
            if (photo2 == null || photo2.id != j) {
                int i = 0;
                while (true) {
                    if (i >= webPage.cached_page.photos.size()) {
                        break;
                    }
                    TLRPC.Photo photo3 = webPage.cached_page.photos.get(i);
                    if (photo3.id == j) {
                        photo = photo3;
                        break;
                    }
                    i++;
                }
            } else {
                photo = photo2;
            }
        }
        if (photo != webPage.photo) {
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
            tL_message2.media = tL_messageMediaPhoto;
            tL_messageMediaPhoto.photo = photo;
            tL_message = tL_message2;
            tL_message.message = "";
            tL_message.realId = f1();
            tL_message.id = Utilities.b.nextInt();
            TLRPC.Message message2 = this.k;
            tL_message.date = message2.date;
            tL_message.peer_id = message2.peer_id;
            tL_message.out = message2.out;
            tL_message.from_id = message2.from_id;
            return new ug7(this.K1, tL_message, false, true);
        }
        return this;
    }

    public final boolean s2() {
        boolean z = o1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message = this.k;
        if (z) {
            return o1(message).photo != null && o1(this.k).photo.has_stickers;
        }
        if (o1(message) instanceof TLRPC.TL_messageMediaDocument) {
            return a3(o1(this.k).document);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s3() {
        TLRPC.Chat chat;
        TLRPC.Peer peer;
        TLRPC.Peer peer2 = this.k.peer_id;
        TLRPC.Chat chat2 = null;
        if (peer2 != null) {
            long j = peer2.channel_id;
            if (j != 0) {
                chat = w0(null, null, j);
                if (!(this.k.peer_id instanceof TLRPC.TL_peerChannel) && dg2.V(chat)) {
                    return true;
                }
                peer = this.k.from_id;
                if (peer != null) {
                    long j2 = peer.channel_id;
                    if (j2 != 0) {
                        chat2 = w0(null, null, j2);
                    }
                }
                return (this.k.from_id instanceof TLRPC.TL_peerChannel) && dg2.V(chat2);
            }
        }
        chat = null;
        if (!(this.k.peer_id instanceof TLRPC.TL_peerChannel)) {
        }
        peer = this.k.from_id;
        if (peer != null) {
        }
        if (this.k.from_id instanceof TLRPC.TL_peerChannel) {
            return false;
        }
    }

    public final boolean s4() {
        TLRPC.Message message = this.k;
        return message.send_state == 1 && message.id < 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
    
        if (r0.signature_profiles != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
    
        if (r6.megagroup != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a9, code lost:
    
        if (r6.megagroup != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00af, code lost:
    
        if (u3() == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x005d, code lost:
    
        if (B0(r10.k) == 489000) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s5() {
        TLRPC.Message message;
        boolean z;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!this.j2 && !this.n2 && !this.l2 && this.m2 == null && (((message = this.k) == null || message.guestchat_via_from == null) && this.p2 == 0)) {
            long B0 = B0(message);
            int i = this.K1;
            if (B0 < 0) {
                TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-B0(this.k)));
                if (!h3(this.k) || !dg2.V(M0)) {
                    if (M0 != null) {
                    }
                    z = false;
                }
                return false;
            }
            if (!v4()) {
                if (B0(this.k) != ztc.h(i).n) {
                    TLRPC.Peer peer = this.k.peer_id;
                    TLRPC.Chat chat = null;
                    if (peer != null) {
                        long j = peer.channel_id;
                        if (j != 0) {
                            chat = w0(null, null, j);
                        }
                    }
                    if (dg2.T(chat)) {
                    }
                    TLRPC.Peer peer2 = this.k.peer_id;
                    if (peer2 != null) {
                        if (peer2.chat_id == 0) {
                            if (peer2.channel_id != 0) {
                                if (chat != null) {
                                }
                            }
                        }
                    }
                    if (t3() || z || this.T != 0 || ((messageFwdHeader = this.k.fwd_from) != null && messageFwdHeader.saved_from_peer != null)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean t() {
        if (!p4() && !j3(this.k)) {
            if (o1(this.k) instanceof TLRPC.TL_messageMediaPhoto) {
                return true;
            }
            if (o1(this.k) instanceof TLRPC.TL_messageMediaDocument) {
                return (W4(this.k) || x4() || O2() || l4()) ? false : true;
            }
            if (K3()) {
                return true;
            }
        }
        return false;
    }

    public final CharSequence t1(pg7 pg7Var, int[] iArr) {
        if (this.L2 || this.G0) {
            return null;
        }
        if (this.M2) {
            return this.v;
        }
        int i = this.D;
        if (i == 19 || i == 15 || i == 13) {
            return null;
        }
        CharSequence c7 = zw1.c7(this, pg7Var, iArr);
        if (c7 == null && X3()) {
            try {
                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) this.k.media).poll;
                StringBuilder sb = new StringBuilder(poll.question.text);
                sb.append("\n");
                ArrayList<TLRPC.PollAnswer> arrayList = poll.answers;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.PollAnswer pollAnswer = arrayList.get(i2);
                    i2++;
                    sb.append("\n🔘 ");
                    TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                    sb.append(tL_textWithEntities == null ? "" : tL_textWithEntities.text);
                }
                c7 = sb.toString();
            } catch (Exception unused) {
            }
        }
        if (c7 == null && L3(this.k, true)) {
            c7 = zw1.e7(0L, this, false);
        }
        if (c7 == null || !m14.d(c7)) {
            return c7;
        }
        return null;
    }

    public final boolean t2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        return (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty()) ? false : true;
    }

    public final boolean t3() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        TLRPC.Peer peer = message.peer_id;
        TLRPC.Chat chat = null;
        if (peer != null) {
            long j = peer.channel_id;
            if (j != 0) {
                chat = w0(null, null, j);
            }
        }
        return (this.k.from_id instanceof TLRPC.TL_peerChannel) && dg2.T(chat) && chat.megagroup;
    }

    public final boolean t4() {
        int i;
        TLRPC.Chat M0;
        Boolean bool = this.t2;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.k != null && (((i = this.D) == 1 || i == 3 || i == 9 || i == 8 || i == 5) && !this.B0 && !this.j2 && !T3())) {
            TLRPC.Message message = this.k;
            if (message.send_state == 0) {
                if (!message.restriction_reason.isEmpty()) {
                    for (int i2 = 0; i2 < this.k.restriction_reason.size(); i2++) {
                        TLRPC.RestrictionReason restrictionReason = this.k.restriction_reason.get(i2);
                        if ("sensitive".equals(restrictionReason.reason)) {
                            if (!"all".equals(restrictionReason.platform)) {
                                if ("android".equals(restrictionReason.platform) || "android-ios".equals(restrictionReason.platform) || "ios-android".equals(restrictionReason.platform)) {
                                    a.t();
                                    if (!g31.a()) {
                                    }
                                }
                                if ("android-all".equals(restrictionReason.platform)) {
                                }
                            }
                            this.t2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                if (B0(this.k) < 0 && (M0 = ep7.s1(this.K1).M0(Long.valueOf(-B0(this.k)))) != null && M0.restriction_reason != null) {
                    for (int i3 = 0; i3 < M0.restriction_reason.size(); i3++) {
                        TLRPC.RestrictionReason restrictionReason2 = M0.restriction_reason.get(i3);
                        if ("sensitive".equals(restrictionReason2.reason)) {
                            if (!"all".equals(restrictionReason2.platform)) {
                                if ("android".equals(restrictionReason2.platform) || "android-ios".equals(restrictionReason2.platform) || "ios-android".equals(restrictionReason2.platform)) {
                                    a.t();
                                    if (!g31.a()) {
                                    }
                                }
                                if ("android-all".equals(restrictionReason2.platform)) {
                                }
                            }
                            this.t2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                this.t2 = Boolean.FALSE;
            }
        }
        return false;
    }

    public final boolean t5() {
        if (this.j2) {
            return false;
        }
        if (u2()) {
            return true;
        }
        TLRPC.Message message = this.k;
        if (message instanceof TLRPC.TL_message_secret) {
            int max = Math.max(message.ttl, o1(message).ttl_seconds);
            if (max > 0) {
                return (((o1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || Q4(this.k) || y3(this.k)) && max <= 60) || l4();
            }
            return false;
        }
        if (!(message instanceof TLRPC.TL_message) || o1(message) == null || o1(this.k).ttl_seconds == 0) {
            return false;
        }
        return (o1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || (o1(this.k) instanceof TLRPC.TL_messageMediaDocument);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b9, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.TLRPC.TL_messageMediaContact) == false) goto L175;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(TLRPC.Chat chat) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        if (j3(this.k)) {
            return false;
        }
        TLRPC.Message message = this.k;
        boolean z = this.r1;
        int i = this.K1;
        if (z && message.date < ConnectionsManager.getInstance(i).getCurrentTime() - 60) {
            return false;
        }
        if ((chat != null && ((chat.left || chat.kicked) && (!chat.megagroup || !chat.has_link))) || message == null || message.peer_id == null) {
            return false;
        }
        TLRPC.MessageAction messageAction = message.action;
        if ((messageAction != null && !(messageAction instanceof TLRPC.TL_messageActionEmpty)) || q3(message) || message.via_bot_id != 0 || message.id < 0) {
            return false;
        }
        TLRPC.MessageMedia o1 = o1(message);
        if ((o1 != null && message.rich_message == null && (m4(o1.document) || y4(o1.document) || P2(o1.document, true) || (o1(message) instanceof TLRPC.TL_messageMediaGeo) || (o1(message) instanceof TLRPC.TL_messageMediaGeoLive) || (o1(message) instanceof TLRPC.TL_messageMediaVenue))) || message.paid_suggested_post_stars || message.paid_suggested_post_ton) {
            return false;
        }
        TLRPC.Peer peer = message.from_id;
        if (peer instanceof TLRPC.TL_peerUser) {
            long j = peer.user_id;
            if (j == message.peer_id.user_id) {
                if (j == ztc.h(i).e()) {
                    if (!(o1(message) instanceof TLRPC.TL_messageMediaGeoLive)) {
                    }
                }
            }
        }
        if (chat == null && message.peer_id.channel_id != 0 && (chat = ep7.s1(i).M0(Long.valueOf(message.peer_id.channel_id))) == null) {
            return false;
        }
        if (o1 != null && message.rich_message == null && !(o1 instanceof TLRPC.TL_messageMediaEmpty) && !(o1 instanceof TLRPC.TL_messageMediaPhoto) && !(o1 instanceof TLRPC.TL_messageMediaDocument) && !(o1 instanceof TLRPC.TL_messageMediaWebPage) && !(o1 instanceof TLRPC.TL_messageMediaPaidMedia) && !(o1 instanceof TLRPC.TL_messageMediaToDo)) {
            return false;
        }
        if ((!dg2.T(chat) || chat.megagroup || (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.edit_messages))) && (!message.out || chat == null || !chat.megagroup || (!chat.creator && (((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.pin_messages) && ((tL_chatBannedRights = chat.default_banned_rights) == null || tL_chatBannedRights.pin_messages))))) {
            if (!z && Math.abs(message.date - ConnectionsManager.getInstance(i).getCurrentTime()) > ep7.s1(i).W2) {
                return false;
            }
            if (message.peer_id.channel_id == 0) {
                if (!message.out) {
                    TLRPC.Peer peer2 = message.from_id;
                    if (!(peer2 instanceof TLRPC.TL_peerUser) || peer2.user_id != ztc.h(i).e()) {
                        return false;
                    }
                }
                if (message.rich_message == null && !(o1 instanceof TLRPC.TL_messageMediaPhoto) && ((!(o1 instanceof TLRPC.TL_messageMediaDocument) || A4(message) || Q2(message)) && !(o1 instanceof TLRPC.TL_messageMediaEmpty) && !(o1 instanceof TLRPC.TL_messageMediaWebPage) && !(o1 instanceof TLRPC.TL_messageMediaPaidMedia) && !(o1 instanceof TLRPC.TL_messageMediaToDo) && o1 != null)) {
                    return false;
                }
            } else {
                if (chat == null || !chat.megagroup || !message.out) {
                    if (chat == null || chat.megagroup) {
                        return false;
                    }
                    if (!chat.creator) {
                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = chat.admin_rights;
                        if (tL_chatAdminRights3 == null) {
                            return false;
                        }
                        if (!tL_chatAdminRights3.edit_messages && (!message.out || !tL_chatAdminRights3.post_messages)) {
                            return false;
                        }
                    }
                    if (!message.post) {
                        return false;
                    }
                }
                if (message.rich_message == null && !(o1 instanceof TLRPC.TL_messageMediaPhoto) && ((!(o1 instanceof TLRPC.TL_messageMediaDocument) || A4(message) || Q2(message)) && !(o1 instanceof TLRPC.TL_messageMediaEmpty) && !(o1 instanceof TLRPC.TL_messageMediaWebPage) && !(o1 instanceof TLRPC.TL_messageMediaPaidMedia) && !(o1 instanceof TLRPC.TL_messageMediaToDo) && o1 != null)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final String u0(boolean z) {
        return t0(I0(), z);
    }

    public final String u1() {
        TLRPC.Document I0 = I0();
        if (I0 != null) {
            return I0.mime_type;
        }
        boolean z = o1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
        TLRPC.Message message = this.k;
        if (!z) {
            return o1(message) instanceof TLRPC.TL_messageMediaPhoto ? "image/jpeg" : (!(o1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || o1(this.k).webpage.photo == null) ? "" : "image/jpeg";
        }
        TLRPC.WebDocument webDocument = ((TLRPC.TL_messageMediaInvoice) o1(message)).webPhoto;
        return webDocument != null ? webDocument.mime_type : "";
    }

    public final boolean u2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        return (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMediaPreview)) ? false : true;
    }

    public final boolean u3() {
        TLRPC.Message message = this.k;
        return (message.from_id instanceof TLRPC.TL_peerUser) && !message.post;
    }

    public final boolean u4() {
        TLRPC.Message message = this.k;
        return message.send_state == 0 || message.id > 0;
    }

    public boolean u5() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (this.D == 23 && !l3()) {
            return true;
        }
        if (B0(this.k) == 489000) {
            return false;
        }
        boolean z = this.n2;
        TLRPC.Message message = this.k;
        int i = this.K1;
        if (z) {
            if (message == null || message.fwd_from == null) {
                return false;
            }
            long e = ztc.h(i).e();
            long T1 = T1(e, this.k);
            long n = gl3.n(this.k.fwd_from.saved_from_peer);
            if (n >= 0) {
                n = gl3.n(this.k.fwd_from.from_id);
            }
            return n == 0 ? T1 >= 0 && T1 != 2666000 : (T1 == n || n == e) ? false : true;
        }
        if (((message.flags & 4) == 0 && !(n1(this) instanceof TLRPC.TL_messageMediaPaidMedia)) || (messageFwdHeader = this.k.fwd_from) == null || messageFwdHeader.imported) {
            return false;
        }
        TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
        if (peer != null) {
            TLRPC.Peer peer2 = messageFwdHeader.from_id;
            if ((peer2 instanceof TLRPC.TL_peerChannel) && peer.channel_id == peer2.channel_id) {
                return false;
            }
        }
        return ztc.h(i).e() != B0(this.k);
    }

    public final boolean v(TLRPC.Chat chat) {
        TLRPC.Message message = this.k;
        if (message.video_processing_pending) {
            return false;
        }
        if (chat == null && message.peer_id.channel_id != 0 && (chat = ep7.s1(this.K1).M0(Long.valueOf(message.peer_id.channel_id))) == null) {
            return false;
        }
        if (!dg2.T(chat) || chat.megagroup || chat.creator) {
            return true;
        }
        TLRPC.TL_chatAdminRights tL_chatAdminRights = chat.admin_rights;
        if (tL_chatAdminRights != null) {
            return tL_chatAdminRights.edit_messages || message.out;
        }
        return false;
    }

    public final boolean v2() {
        ArrayList arrayList = this.a2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final boolean v3() {
        return y3(this.k);
    }

    public final boolean v4() {
        return this.R0 != null;
    }

    public boolean v5() {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (this.j2 || this.V2 || B0(this.k) == 489000) {
            return false;
        }
        boolean z = this.n2;
        int i = this.K1;
        if (z) {
            long j = ztc.h(i).n;
            long T1 = T1(j, this.k);
            if (T1 == j || T1 == 2666000 || (message = this.k) == null || (messageFwdHeader = message.fwd_from) == null) {
                return false;
            }
            return (messageFwdHeader.from_id == null && messageFwdHeader.saved_from_id == null) ? false : true;
        }
        if (this.D == 27 || v4() || this.C2 || this.t1 || this.r1 || this.T != 0) {
            return false;
        }
        if (this.p2 == 2) {
            return true;
        }
        TLRPC.Message message2 = this.k;
        if (message2.noforwards) {
            return false;
        }
        if (message2.fwd_from != null && !T3()) {
            TLRPC.Message message3 = this.k;
            if (message3.fwd_from.saved_from_peer != null && B0(message3) == ztc.h(i).e()) {
                return true;
            }
        }
        int i2 = this.D;
        if (i2 == 13 || i2 == 15 || i2 == 19) {
            return false;
        }
        TLRPC.MessageFwdHeader messageFwdHeader2 = this.k.fwd_from;
        if (messageFwdHeader2 != null && (messageFwdHeader2.from_id instanceof TLRPC.TL_peerChannel) && !T3()) {
            return true;
        }
        if (!u3()) {
            TLRPC.Message message4 = this.k;
            if (!(message4.from_id instanceof TLRPC.TL_peerChannel) && !message4.post) {
                return false;
            }
            if ((o1(message4) instanceof TLRPC.TL_messageMediaWebPage) && !T3()) {
                return true;
            }
            if (E4()) {
                return false;
            }
            TLRPC.Message message5 = this.k;
            if (message5.peer_id.channel_id == 0) {
                return false;
            }
            if (message5.via_bot_id == 0 && message5.reply_to == null) {
                return true;
            }
            int i3 = this.D;
            return (i3 == 13 || i3 == 15) ? false : true;
        }
        TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(this.k.from_id.user_id));
        if (X1 != null && X1.bot && ("reviews_bot".equals(muc.p(X1)) || "ReviewInsightsBot".equals(muc.p(X1)))) {
            return true;
        }
        if ((o1(this.k) instanceof TLRPC.TL_messageMediaEmpty) || o1(this.k) == null) {
            return false;
        }
        if ((o1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && !(o1(this.k).webpage instanceof TLRPC.TL_webPage)) {
            return false;
        }
        if (X1 != null && X1.bot && !t2()) {
            return true;
        }
        if (S3()) {
            return false;
        }
        if (o1(this.k) instanceof TLRPC.TL_messageMediaGame) {
            return true;
        }
        if (((o1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && !t2()) || (o1(this.k) instanceof TLRPC.TL_messageMediaWebPage)) {
            return true;
        }
        TLRPC.Peer peer = this.k.peer_id;
        TLRPC.Chat chat = null;
        if (peer != null) {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                chat = w0(null, null, j2);
            }
        }
        return dg2.T(chat) && chat.megagroup && dg2.t0(chat) && !(o1(this.k) instanceof TLRPC.TL_messageMediaContact) && !(o1(this.k) instanceof TLRPC.TL_messageMediaGeo);
    }

    public final boolean w() {
        int i;
        return (f4(this.k) || (i = this.D) == 30 || i == 31 || i == 32 || i == 33 || i == 35 || i == 37 || (this.k instanceof TLRPC.TL_message_secret) || t5() || H3() || this.D == 16 || v4() || this.k.noforwards) ? false : true;
    }

    public final TLRPC.Chat w0(AbstractMap abstractMap, cu6 cu6Var, long j) {
        TLRPC.Chat chat = abstractMap != null ? (TLRPC.Chat) abstractMap.get(Long.valueOf(j)) : cu6Var != null ? (TLRPC.Chat) cu6Var.f(j) : null;
        return chat == null ? ep7.s1(this.K1).M0(Long.valueOf(j)) : chat;
    }

    public final boolean w2() {
        TLRPC.Message message;
        if (this.G0 || this.j2 || (message = this.k) == null) {
            return false;
        }
        if (!this.N2) {
            TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
            if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                return true;
            }
        }
        return this.q2 != null;
    }

    public final boolean w4() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        TLRPC.MessageAction messageAction = message.action;
        return (messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique);
    }

    public final boolean w5() {
        long B0 = B0(this.k);
        int i = this.K1;
        return (!dg2.o0(i, B0) || a1() == ztc.h(i).e() || T3()) ? false : true;
    }

    public final boolean x() {
        return y(F0());
    }

    public final long x0() {
        TLRPC.Peer peer = this.k.peer_id;
        if (peer instanceof TLRPC.TL_peerChat) {
            return peer.chat_id;
        }
        if (peer instanceof TLRPC.TL_peerChannel) {
            return peer.channel_id;
        }
        return 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x003a, code lost:
    
        if (r5.round_message != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0137 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String x1(boolean z) {
        TLRPC.User X1;
        TLRPC.Chat M0;
        TLRPC.Chat chat;
        TLRPC.Document I0 = I0();
        if (I0 != null) {
            boolean z2 = false;
            for (int i = 0; i < I0.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i);
                if (!(documentAttribute instanceof TLRPC.TL_documentAttributeAudio)) {
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    }
                    if (z2) {
                        if (!z) {
                            return null;
                        }
                        if (!T3()) {
                            TLRPC.MessageFwdHeader messageFwdHeader = this.k.fwd_from;
                            int i2 = this.K1;
                            if (messageFwdHeader != null) {
                                TLRPC.Peer peer = messageFwdHeader.from_id;
                                if ((peer instanceof TLRPC.TL_peerUser) && peer.user_id == ztc.h(i2).e()) {
                                }
                            }
                            TLRPC.Message message = this.k;
                            TLRPC.MessageFwdHeader messageFwdHeader2 = message.fwd_from;
                            if (messageFwdHeader2 != null) {
                                TLRPC.Peer peer2 = messageFwdHeader2.from_id;
                                if (peer2 instanceof TLRPC.TL_peerChannel) {
                                    M0 = ep7.s1(i2).M0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
                                } else if (peer2 instanceof TLRPC.TL_peerChat) {
                                    M0 = ep7.s1(i2).M0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
                                } else if (peer2 instanceof TLRPC.TL_peerUser) {
                                    X1 = ep7.s1(i2).X1(Long.valueOf(this.k.fwd_from.from_id.user_id));
                                    chat = null;
                                    if (X1 == null) {
                                        return muc.r(X1);
                                    }
                                    if (chat != null) {
                                        return chat.title;
                                    }
                                } else {
                                    String str = messageFwdHeader2.from_name;
                                    if (str != null) {
                                        return str;
                                    }
                                }
                                chat = M0;
                                X1 = null;
                                if (X1 == null) {
                                }
                            }
                            TLRPC.Peer peer3 = message.from_id;
                            if (peer3 instanceof TLRPC.TL_peerChat) {
                                M0 = ep7.s1(i2).M0(Long.valueOf(this.k.from_id.chat_id));
                            } else if (peer3 instanceof TLRPC.TL_peerChannel) {
                                M0 = ep7.s1(i2).M0(Long.valueOf(this.k.from_id.channel_id));
                            } else if (peer3 != null || message.peer_id.channel_id == 0) {
                                X1 = ep7.s1(i2).X1(Long.valueOf(this.k.from_id.user_id));
                                chat = null;
                                if (X1 == null) {
                                }
                            } else {
                                M0 = ep7.s1(i2).M0(Long.valueOf(this.k.peer_id.channel_id));
                            }
                            chat = M0;
                            X1 = null;
                            if (X1 == null) {
                            }
                        }
                        return on6.M0(2131750430, null);
                    }
                } else if (!documentAttribute.voice) {
                    String str2 = documentAttribute.performer;
                    return (TextUtils.isEmpty(str2) && z) ? on6.M0(2131753886, null) : str2;
                }
                z2 = true;
                if (z2) {
                }
            }
        }
        return on6.M0(2131753886, null);
    }

    public final boolean x2() {
        TLRPC.MessageMedia messageMedia;
        return (!this.j2 && (((messageMedia = this.k.media) != null && messageMedia.spoiler) || t5())) || C3();
    }

    public final boolean x4() {
        int i = this.D;
        if (i != 1000) {
            return i == 13;
        }
        TLRPC.Document I0 = I0();
        return y4(I0) || S4(I0);
    }

    public final ArrayList y0() {
        ArrayList arrayList = new ArrayList();
        if (this.k.reactions != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (this.k.reactions.results.get(i).chosen) {
                    arrayList.add(vk9.d(this.k.reactions.results.get(i).reaction));
                }
            }
        }
        return arrayList;
    }

    public final boolean y2() {
        TLRPC.Message message = this.k;
        if (message != null && message.entities != null) {
            for (int i = 0; i < this.k.entities.size(); i++) {
                if (!(this.k.entities.get(i) instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final ij7 y5() {
        TLRPC.Message message;
        ug7 ug7Var = this.C;
        if (ug7Var != null && (message = ug7Var.k) != null) {
            TLRPC.SuggestedPost suggestedPost = message.suggested_post;
            if (suggestedPost != null) {
                return ij7.b(suggestedPost);
            }
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                return new ij7(jk.m(((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).price), r3.schedule_date);
            }
        }
        return null;
    }

    public final boolean z() {
        if (h3(this.k)) {
            return false;
        }
        TLRPC.Message message = this.k;
        if (message instanceof TLRPC.TL_messageService) {
            return message.reactions_are_possible;
        }
        return true;
    }

    public final String z1(boolean z) {
        TLRPC.Document I0 = I0();
        if (I0 != null) {
            for (int i = 0; i < I0.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    if (documentAttribute.voice) {
                        if (z) {
                            return on6.s(this.k.date, true);
                        }
                        return null;
                    }
                    String str = documentAttribute.title;
                    if (str != null && str.length() != 0) {
                        return str;
                    }
                    String C = kj4.C(I0);
                    return (TextUtils.isEmpty(C) && z) ? on6.M0(2131753885, null) : C;
                }
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && documentAttribute.round_message) {
                    boolean f4 = f4(this.k);
                    TLRPC.Message message = this.k;
                    if (!f4) {
                        return on6.s(message.date, true);
                    }
                    StringBuilder sb = new StringBuilder("/");
                    String K1 = K1(message);
                    if (K1 == null) {
                        ah9 c = bh9.f(this.K1).c(J1(this.k));
                        K1 = c != null ? c.b : "";
                    }
                    sb.append(K1);
                    return on6.a0(null, null, 2131752701, sb.toString());
                }
            }
            String C2 = kj4.C(I0);
            if (!TextUtils.isEmpty(C2)) {
                return C2;
            }
        }
        return on6.M0(2131753885, null);
    }

    public final boolean z2(vk9 vk9Var) {
        if (A2() && vk9Var != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (vk9Var.f(this.k.reactions.results.get(i).reaction)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean z3() {
        return this.D == 26;
    }

    public ug7(int i, TLRPC.Message message, String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4) {
        this.D = 1000;
        this.U = ed2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.b2 = true;
        this.i2 = new Drawable[1];
        this.K2 = false;
        this.L2 = false;
        this.M2 = false;
        this.a = z ? (byte) 2 : (byte) 1;
        this.K1 = i;
        this.b = str2;
        this.c = str3;
        this.v = str;
        this.k = message;
        this.f = z2;
        this.g = z3;
        this.i = z4;
    }

    public ug7(int i, TLRPC.Message message, boolean z, boolean z2) {
        this(i, message, null, null, null, null, null, z, z2, 0L);
    }

    public ug7(int i, TLRPC.Message message, ug7 ug7Var, boolean z, boolean z2) {
        this(i, message, ug7Var, null, null, null, null, z, z2, 0L);
    }

    public ug7(int i, TLRPC.Message message, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2) {
        this(i, message, abstractMap, abstractMap2, z, z2, 0L);
    }

    public ug7(int i, TLRPC.Message message, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2, long j) {
        this(i, message, null, abstractMap, abstractMap2, null, null, z, z2, j);
    }

    public ug7(int i, TLRPC.Message message, cu6 cu6Var, cu6 cu6Var2, boolean z, boolean z2) {
        this(i, message, null, null, null, cu6Var, cu6Var2, z, z2, 0L, false, false, false, 0);
    }

    public ug7(int i, TLRPC.Message message, ug7 ug7Var, AbstractMap abstractMap, AbstractMap abstractMap2, cu6 cu6Var, cu6 cu6Var2, boolean z, boolean z2, long j) {
        this(i, message, ug7Var, abstractMap, abstractMap2, cu6Var, cu6Var2, z, z2, j, false, false, false, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public ug7(int i, TLRPC.Message message, ug7 ug7Var, AbstractMap abstractMap, AbstractMap abstractMap2, cu6 cu6Var, cu6 cu6Var2, boolean z, boolean z2, long j, boolean z3, boolean z4, boolean z5, int i2) {
        AbstractMap abstractMap3;
        cu6 cu6Var3;
        ?? r5;
        TextPaint textPaint;
        this.D = 1000;
        this.U = ed2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.b2 = true;
        this.i2 = new Drawable[1];
        this.K2 = false;
        this.L2 = false;
        this.M2 = false;
        j6c.M();
        this.j2 = z3;
        this.k2 = z4;
        this.n2 = z5 || B0(message) == ztc.h(i).e();
        this.p2 = i2;
        this.K1 = i;
        this.k = message;
        this.C = ug7Var;
        this.T = j;
        this.n1 = !message.out && message.unread;
        TLRPC.Message message2 = message.replyMessage;
        if (message2 != null) {
            abstractMap3 = abstractMap;
            cu6Var3 = cu6Var;
            this.C = new ug7(i, message2, null, abstractMap3, abstractMap2, cu6Var3, cu6Var2, false, z2, j);
        } else {
            abstractMap3 = abstractMap;
            cu6Var3 = cu6Var;
        }
        TLRPC.Peer peer = message.from_id;
        if (peer instanceof TLRPC.TL_peerUser) {
            g2(abstractMap3, cu6Var3, peer.user_id);
        }
        if (D2(message) && (!message.voiceTranscriptionLocal || message.voiceTranscription == null)) {
            if (message.message.equals(message.voiceTranscription) && message.voiceTranscriptionFinal) {
                if (message.voiceTranscriptionWords == null) {
                    message.voiceTranscriptionWords = N5(message);
                }
            } else {
                boolean z6 = message.voiceTranscription == null;
                message.voiceTranscription = message.message;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionRated = true;
                message.voiceTranscriptionWords = N5(message);
                if (z6 && !message.voiceTranscriptionExpanded) {
                    message.voiceTranscriptionOpen = true;
                }
            }
        }
        i6(abstractMap3, abstractMap2, cu6Var3, cu6Var2);
        S5();
        if (z) {
            ep7.s1(i).o4.a(this.k);
            r5 = 0;
            n6(false);
        } else {
            r5 = 0;
        }
        p5();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(this.k.date * 1000);
        int i3 = gregorianCalendar.get(6);
        int i4 = gregorianCalendar.get(1);
        int i5 = gregorianCalendar.get(2);
        Integer valueOf = Integer.valueOf(i4);
        Integer valueOf2 = Integer.valueOf(i5);
        Integer valueOf3 = Integer.valueOf(i3);
        Object[] objArr = new Object[3];
        objArr[r5] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = valueOf3;
        this.W = String.format("%d_%02d_%02d", objArr);
        this.X = (i3 * 1000000) + (i5 * 10000) + i4;
        Integer valueOf4 = Integer.valueOf(i4);
        Integer valueOf5 = Integer.valueOf(i5);
        Object[] objArr2 = new Object[2];
        objArr2[r5] = valueOf4;
        objArr2[1] = valueOf5;
        this.Y = String.format("%d_%02d", objArr2);
        P(r5);
        k0();
        if (z) {
            if (o1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                textPaint = j6c.r2;
            } else {
                textPaint = j6c.i2;
            }
            int[] iArr = i() ? new int[1] : null;
            CharSequence m = m14.m(this.v, textPaint.getFontMetricsInt(), r5, iArr, r5);
            this.v = m;
            Spannable G5 = G5(m, textPaint.getFontMetricsInt());
            this.v = G5;
            if (iArr != null && iArr[r5] > 1) {
                J5(G5, iArr);
            }
            H(iArr);
            G();
            S5();
            TLRPC.Document I0 = I0();
            if (I0 != null) {
                this.H1 = av3.f(I0, j6c.Wc, 1.0f, null);
            }
        }
        this.S1 = z;
        r0(r5);
        if (z2) {
            K(true);
        }
    }

    public ug7(int i, TL_stories.StoryItem storyItem) {
        this.D = 1000;
        this.U = ed2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.b2 = true;
        this.i2 = new Drawable[1];
        this.K2 = false;
        this.L2 = false;
        this.M2 = false;
        this.K1 = i;
        this.l = storyItem;
        if (storyItem != null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            this.k = tL_message;
            tL_message.id = storyItem.messageId;
            tL_message.realId = storyItem.id;
            tL_message.date = storyItem.date;
            tL_message.dialog_id = storyItem.dialogId;
            tL_message.message = storyItem.caption;
            tL_message.entities = storyItem.entities;
            tL_message.media = storyItem.media;
            tL_message.attachPath = storyItem.attachPath;
        }
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
    }
}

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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class dc7 {
    public static CharSequence[] A3;
    public static SpannableStringBuilder B3;
    public static SpannableStringBuilder C3;
    public static Pattern v3;
    public static Pattern w3;
    public static Pattern x3;
    public static final String[] y3 = {" vs. ", " vs ", " versus ", " ft. ", " ft ", " featuring ", " feat. ", " feat ", " presents ", " pres. ", " pres ", " and ", " & ", " . "};
    public static Pattern z3;
    public CharSequence A;
    public bw6 A0;
    public boolean A1;
    public qoc A2;
    public SpannableString B;
    public boolean B0;
    public ArrayList B1;
    public boolean B2;
    public dc7 C;
    public boolean C0;
    public String C1;
    public ArrayList C2;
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
    public final tqb H1;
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
    public final lub L1;
    public boolean L2;
    public boolean M;
    public boolean M0;
    public boolean M1;
    public boolean M2;
    public boolean N;
    public boolean N0;
    public yb7 N1;
    public boolean N2;
    public boolean O;
    public boolean O0;
    public boolean O1;
    public TLRPC.TL_textWithEntities O2;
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
    public vb2 U;
    public boolean U0;
    public float U1;
    public boolean U2;
    public final int V;
    public TLRPC.Photo V0;
    public boolean V1;
    public boolean V2;
    public final String W;
    public String W0;
    public int W1;
    public boolean W2;
    public final int X;
    public String X0;
    public float X1;
    public Boolean X2;
    public final String Y;
    public String Y0;
    public boolean Y1;
    public boolean Y2;
    public boolean Z;
    public TLRPC.PeerColor Z0;
    public boolean Z1;
    public byte Z2;
    public byte a;
    public boolean a0;
    public TLRPC.MessageMedia a1;
    public StringBuilder a2;
    public byte a3;
    public final String b;
    public float b0;
    public boolean b1;
    public ArrayList b2;
    public byte b3;
    public String c;
    public float c0;
    public boolean c1;
    public boolean c2;
    public Integer c3;
    public long d;
    public int d0;
    public boolean d1;
    public CharSequence d2;
    public Boolean d3;
    public long e;
    public long e0;
    public int e1;
    public int e2;
    public SpannableString e3;
    public final boolean f;
    public long f0;
    public long f1;
    public au5 f2;
    public SpannableString f3;
    public final boolean g;
    public float g0;
    public TLRPC.TL_peerColorCollectible g1;
    public au5 g2;
    public Integer g3;
    public Boolean h;
    public float h0;
    public boolean h1;
    public boolean h2;
    public qz9 h3;
    public final boolean i;
    public int i0;
    public boolean i1;
    public ukc i2;
    public b4d i3;
    public jfb j;
    public int j0;
    public TLRPC.TL_forumTopic j1;
    public final Drawable[] j2;
    public int j3;
    public TLRPC.Message k;
    public double k0;
    public boolean k1;
    public final boolean k2;
    public e5d k3;
    public final TL_stories.StoryItem l;
    public boolean l0;
    public boolean l1;
    public final boolean l2;
    public boolean l3;
    public wfb m;
    public boolean m0;
    public int m1;
    public boolean m2;
    public Boolean m3;
    public TLRPC.Document n;
    public TLObject n0;
    public boolean n1;
    public Drawable n2;
    public ArrayList n3;
    public Long o;
    public TLRPC.Photo o0;
    public boolean o1;
    public boolean o2;
    public TLRPC.Document o3;
    public boolean p;
    public ArrayList p0;
    public boolean p1;
    public boolean p2;
    public xff p3;
    public boolean q;
    public ArrayList q0;
    public boolean q1;
    public final int q2;
    public xff q3;
    public boolean r;
    public ydf r0;
    public boolean r1;
    public ne r2;
    public xff r3;
    public TLRPC.VideoSize s;
    public ArrayList s0;
    public boolean s1;
    public byte[] s2;
    public boolean s3;
    public boolean t;
    public boolean t0;
    public boolean t1;
    public boolean t2;
    public Integer t3;
    public String u;
    public boolean u0;
    public boolean u1;
    public Boolean u2;
    public Float u3;
    public CharSequence v;
    public boolean v0;
    public boolean v1;
    public int v2;
    public CharSequence w;
    public long w0;
    public boolean w1;
    public int w2;
    public SpannableStringBuilder x;
    public int x0;
    public ArrayList x1;
    public boolean x2;
    public CharSequence y;
    public boolean y0;
    public CharSequence y1;
    public float y2;
    public CharSequence z;
    public boolean z0;
    public ArrayList z1;
    public xu9 z2;

    /* JADX WARN: Code restructure failed: missing block: B:416:0x046c, code lost:
    
        if (r10.until_date != r15.until_date) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x1cb0  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x1cff  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x1d04  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x1d99  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x04e5 A[LOOP:0: B:421:0x04a3->B:435:0x04e5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x04fe A[EDGE_INSN: B:436:0x04fe->B:437:0x04fe BREAK  A[LOOP:0: B:421:0x04a3->B:435:0x04e5], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x1d90  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x1d01  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x0cd8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dc7(int i, lub lubVar, ArrayList arrayList, HashMap hashMap, bxb bxbVar, int[] iArr, boolean z) {
        k2d k2dVar;
        String str;
        TLRPC.ChannelParticipant channelParticipant;
        TLRPC.ChannelParticipant channelParticipant2;
        bxb bxbVar2;
        StringBuilder sb;
        SpannableString spannableString;
        SpannableString spannableString2;
        SpannableString spannableString3;
        boolean z2;
        SpannableString spannableString4;
        int i2;
        CharSequence T5;
        TLRPC.Message message;
        char c;
        String G;
        CharSequence T52;
        ArrayList<TLRPC.MessageEntity> arrayList2;
        d5d d5dVar;
        TLRPC.Message message2;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        int i3;
        boolean z4;
        boolean z5;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        ukc ukcVar;
        String str2;
        zhc zhcVar;
        k2d k2dVar2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        StringBuilder sb2;
        boolean z6;
        char c2;
        int i4;
        String G2;
        int i5;
        boolean z7;
        char c3;
        TLRPC.Message message3;
        TLRPC.Message message4;
        String str3;
        int[] iArr2;
        int i6;
        lub lubVar2 = lubVar;
        this.D = 1000;
        this.U = vb2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        this.L1 = lubVar2;
        this.K1 = i;
        k2d b2 = lubVar2.user_id > 0 ? mk7.w1(i).b2(Long.valueOf(lubVar2.user_id)) : null;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(lubVar2.date * 1000);
        int i7 = gregorianCalendar.get(6);
        int i8 = gregorianCalendar.get(1);
        int i9 = gregorianCalendar.get(2);
        this.W = String.format("%d_%02d_%02d", Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i7));
        this.X = (i7 * 100000) + (i9 * 1000) + i8;
        this.Y = String.format("%d_%02d", Integer.valueOf(i8), Integer.valueOf(i9));
        hlc hlcVar = new hlc();
        hlcVar.channel_id = bxbVar.id;
        mub mubVar = lubVar2.action;
        if (mubVar instanceof avb) {
            String str4 = ((avb) mubVar).new_value;
            if (bxbVar.megagroup) {
                this.v = T5(fj6.Y(2131750941, "EventLogEditedGroupTitle", str4), "un1", b2);
            } else {
                this.v = T5(fj6.Y(2131750946, "EventLogEditedChannelTitle", str4), "un1", b2);
            }
        } else if (mubVar instanceof xub) {
            xub xubVar = (xub) mubVar;
            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
            this.k = tL_messageService;
            if (xubVar.new_photo instanceof TLRPC.TL_photoEmpty) {
                tL_messageService.action = new nec();
                if (bxbVar.megagroup) {
                    this.v = T5(fj6.L0(2131750851), "un1", b2);
                } else {
                    this.v = T5(fj6.L0(2131750858), "un1", b2);
                }
            } else {
                tL_messageService.action = new qec();
                this.k.action.photo = xubVar.new_photo;
                if (bxbVar.megagroup) {
                    if (W4()) {
                        this.v = T5(fj6.L0(2131750940), "un1", b2);
                    } else {
                        this.v = T5(fj6.L0(2131750943), "un1", b2);
                    }
                } else if (W4()) {
                    this.v = T5(fj6.L0(2131750945), "un1", b2);
                } else {
                    this.v = T5(fj6.L0(2131750948), "un1", b2);
                }
            }
        } else if (mubVar instanceof qvb) {
            if (bxbVar.megagroup) {
                this.v = T5(fj6.L0(2131750901), "un1", b2);
            } else {
                this.v = T5(fj6.L0(2131750969), "un1", b2);
            }
        } else if (mubVar instanceof tvb) {
            TLRPC.TL_messageService tL_messageService2 = new TLRPC.TL_messageService();
            this.k = tL_messageService2;
            tL_messageService2.action = new oec();
            this.k.action.user_id = lubVar2.user_id;
            if (bxbVar.megagroup) {
                this.v = T5(fj6.L0(2131750896), "un1", b2);
            } else {
                this.v = T5(fj6.L0(2131750897), "un1", b2);
            }
        } else if (mubVar instanceof pvb) {
            TLRPC.TL_messageService tL_messageService3 = new TLRPC.TL_messageService();
            this.k = tL_messageService3;
            tL_messageService3.action = new jec();
            long G1 = G1(((pvb) mubVar).participant.peer);
            TLObject b22 = G1 > 0 ? mk7.w1(i).b2(Long.valueOf(G1)) : mk7.w1(i).O0(Long.valueOf(-G1));
            ukc ukcVar2 = this.k.from_id;
            if (!(ukcVar2 instanceof llc) || G1 != ukcVar2.user_id) {
                CharSequence T53 = T5(fj6.L0(2131751000), "un2", b22);
                this.v = T53;
                this.v = T5(T53, "un1", b2);
            } else if (bxbVar.megagroup) {
                this.v = T5(fj6.L0(2131750901), "un1", b2);
            } else {
                this.v = T5(fj6.L0(2131750969), "un1", b2);
            }
        } else {
            if (mubVar instanceof wvb) {
                k2dVar = b2;
                str = "";
                wvb wvbVar = (wvb) mubVar;
                channelParticipant = wvbVar.prev_participant;
                channelParticipant2 = wvbVar.new_participant;
            } else {
                boolean z8 = mubVar instanceof xvb;
                if (z8) {
                    xvb xvbVar = (xvb) mubVar;
                    if ((xvbVar.prev_participant instanceof TLRPC.TL_channelParticipantAdmin) && (xvbVar.new_participant instanceof TLRPC.TL_channelParticipant)) {
                        xvb xvbVar2 = (xvb) mubVar;
                        channelParticipant = xvbVar2.prev_participant;
                        channelParticipant2 = xvbVar2.new_participant;
                        k2dVar = b2;
                        str = "";
                    }
                }
                if (mubVar instanceof fvb) {
                    fvb fvbVar = (fvb) mubVar;
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    this.k = tL_message;
                    tL_message.realId = -1;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = fvbVar.prev_banned_rights;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = fvbVar.new_banned_rights;
                    StringBuilder sb3 = new StringBuilder(fj6.L0(2131750963));
                    tL_chatBannedRights2 = tL_chatBannedRights2 == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights2;
                    tL_chatBannedRights3 = tL_chatBannedRights3 == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights3;
                    if (tL_chatBannedRights2.send_messages != tL_chatBannedRights3.send_messages) {
                        sb3.append("\n\n");
                        zt6.w(sb3, !tL_chatBannedRights3.send_messages ? '+' : '-', ' ', 2131750840);
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (tL_chatBannedRights2.send_stickers == tL_chatBannedRights3.send_stickers && tL_chatBannedRights2.send_inline == tL_chatBannedRights3.send_inline && tL_chatBannedRights2.send_gifs == tL_chatBannedRights3.send_gifs && tL_chatBannedRights2.send_games == tL_chatBannedRights3.send_games) {
                        c3 = '\n';
                    } else {
                        c3 = '\n';
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        zt6.w(sb3, !tL_chatBannedRights3.send_stickers ? '+' : '-', ' ', 2131750837);
                    }
                    if (tL_chatBannedRights2.send_media != tL_chatBannedRights3.send_media) {
                        if (!z7) {
                            sb3.append(c3);
                            z7 = true;
                        }
                        sb3.append(c3);
                        zt6.w(sb3, !tL_chatBannedRights3.send_media ? '+' : '-', ' ', 2131750841);
                    }
                    if (tL_chatBannedRights2.send_polls != tL_chatBannedRights3.send_polls) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        zt6.w(sb3, !tL_chatBannedRights3.send_polls ? '+' : '-', ' ', 2131750839);
                    }
                    if (tL_chatBannedRights2.embed_links != tL_chatBannedRights3.embed_links) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        zt6.w(sb3, !tL_chatBannedRights3.embed_links ? '+' : '-', ' ', 2131750842);
                    }
                    if (tL_chatBannedRights2.change_info != tL_chatBannedRights3.change_info) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        zt6.w(sb3, !tL_chatBannedRights3.change_info ? '+' : '-', ' ', 2131750847);
                    }
                    if (tL_chatBannedRights2.invite_users != tL_chatBannedRights3.invite_users) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        zt6.w(sb3, !tL_chatBannedRights3.invite_users ? '+' : '-', ' ', 2131750845);
                    }
                    if (tL_chatBannedRights2.pin_messages != tL_chatBannedRights3.pin_messages) {
                        if (!z7) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        zt6.w(sb3, !tL_chatBannedRights3.pin_messages ? '+' : '-', ' ', 2131750844);
                    }
                    if (tL_chatBannedRights2.edit_rank != tL_chatBannedRights3.edit_rank) {
                        if (!z7) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        zt6.w(sb3, !tL_chatBannedRights3.edit_rank ? '+' : '-', ' ', 2131750846);
                    }
                    if (tL_chatBannedRights2.send_reactions != tL_chatBannedRights3.send_reactions) {
                        if (!z7) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        zt6.w(sb3, !tL_chatBannedRights3.send_reactions ? '+' : '-', ' ', 2131750838);
                    }
                    this.v = sb3.toString();
                } else {
                    if (z8) {
                        xvb xvbVar3 = (xvb) mubVar;
                        TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                        this.k = tL_message2;
                        tL_message2.realId = -1;
                        long G12 = G1(xvbVar3.prev_participant.peer);
                        TLObject b23 = G12 > 0 ? mk7.w1(i).b2(Long.valueOf(G12)) : mk7.w1(i).O0(Long.valueOf(-G12));
                        TLRPC.TL_chatBannedRights tL_chatBannedRights4 = xvbVar3.prev_participant.banned_rights;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights5 = xvbVar3.new_participant.banned_rights;
                        if (bxbVar.megagroup) {
                            if (tL_chatBannedRights5 != null && tL_chatBannedRights5.view_messages) {
                                if (tL_chatBannedRights4 != null) {
                                }
                            }
                            if (tL_chatBannedRights5 == null || nm.F1(tL_chatBannedRights5)) {
                                k2dVar2 = b2;
                                str = "";
                                tL_chatBannedRights = tL_chatBannedRights4;
                                sb2 = new StringBuilder(fj6.L0(2131743099));
                            } else {
                                sb2 = new StringBuilder();
                                int i10 = tL_chatBannedRights5.until_date - lubVar2.date;
                                int i11 = ((i10 / 60) / 60) / 24;
                                int i12 = i10 - (i11 * 86400);
                                tL_chatBannedRights = tL_chatBannedRights4;
                                int i13 = (i12 / 60) / 60;
                                str = "";
                                int i14 = (i12 - (i13 * 3600)) / 60;
                                int i15 = 0;
                                int i16 = 0;
                                while (true) {
                                    k2dVar2 = b2;
                                    if (i15 >= 3) {
                                        break;
                                    }
                                    if (i15 == 0) {
                                        if (i11 != 0) {
                                            G2 = fj6.G(i11, "Days", new Object[0]);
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
                                            b2 = k2dVar2;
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
                                                G2 = fj6.G(i13, "Hours", new Object[0]);
                                                i4 = i16 + 1;
                                                i5 = i4;
                                                if (G2 != null) {
                                                }
                                                if (i5 == 2) {
                                                }
                                            }
                                        } else if (i14 != 0) {
                                            i4 = i16 + 1;
                                            G2 = fj6.G(i14, "Minutes", new Object[0]);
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
                            String L0 = fj6.L0(2131750836);
                            StringBuilder sb4 = new StringBuilder(String.format(L0, n2(b23, this.k.entities, L0.indexOf("%1$s")), sb2.toString()));
                            TLRPC.TL_chatBannedRights tL_chatBannedRights6 = tL_chatBannedRights == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights;
                            tL_chatBannedRights5 = tL_chatBannedRights5 == null ? new TLRPC.TL_chatBannedRights() : tL_chatBannedRights5;
                            if (tL_chatBannedRights6.view_messages != tL_chatBannedRights5.view_messages) {
                                sb4.append("\n\n");
                                zt6.w(sb4, !tL_chatBannedRights5.view_messages ? '+' : '-', ' ', 2131750843);
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (tL_chatBannedRights6.send_messages != tL_chatBannedRights5.send_messages) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                zt6.w(sb4, !tL_chatBannedRights5.send_messages ? '+' : '-', ' ', 2131750840);
                            }
                            if (tL_chatBannedRights6.send_stickers == tL_chatBannedRights5.send_stickers && tL_chatBannedRights6.send_inline == tL_chatBannedRights5.send_inline && tL_chatBannedRights6.send_gifs == tL_chatBannedRights5.send_gifs && tL_chatBannedRights6.send_games == tL_chatBannedRights5.send_games) {
                                c2 = '\n';
                            } else {
                                c2 = '\n';
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                zt6.w(sb4, !tL_chatBannedRights5.send_stickers ? '+' : '-', ' ', 2131750837);
                            }
                            if (tL_chatBannedRights6.send_media != tL_chatBannedRights5.send_media) {
                                if (!z6) {
                                    sb4.append(c2);
                                    z6 = true;
                                }
                                sb4.append(c2);
                                zt6.w(sb4, !tL_chatBannedRights5.send_media ? '+' : '-', ' ', 2131750841);
                            }
                            if (tL_chatBannedRights6.send_polls != tL_chatBannedRights5.send_polls) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                zt6.w(sb4, !tL_chatBannedRights5.send_polls ? '+' : '-', ' ', 2131750839);
                            }
                            if (tL_chatBannedRights6.embed_links != tL_chatBannedRights5.embed_links) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                zt6.w(sb4, !tL_chatBannedRights5.embed_links ? '+' : '-', ' ', 2131750842);
                            }
                            if (tL_chatBannedRights6.change_info != tL_chatBannedRights5.change_info) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                zt6.w(sb4, !tL_chatBannedRights5.change_info ? '+' : '-', ' ', 2131750847);
                            }
                            if (tL_chatBannedRights6.invite_users != tL_chatBannedRights5.invite_users) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                zt6.w(sb4, !tL_chatBannedRights5.invite_users ? '+' : '-', ' ', 2131750845);
                            }
                            if (tL_chatBannedRights6.pin_messages != tL_chatBannedRights5.pin_messages) {
                                if (!z6) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                zt6.w(sb4, !tL_chatBannedRights5.pin_messages ? '+' : '-', ' ', 2131750844);
                            }
                            if (tL_chatBannedRights6.edit_rank != tL_chatBannedRights5.edit_rank) {
                                if (!z6) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                zt6.w(sb4, !tL_chatBannedRights5.edit_rank ? '+' : '-', ' ', 2131750846);
                            }
                            if (tL_chatBannedRights6.send_reactions != tL_chatBannedRights5.send_reactions) {
                                if (!z6) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                zt6.w(sb4, !tL_chatBannedRights5.send_reactions ? '+' : '-', ' ', 2131750838);
                            }
                            this.v = sb4.toString();
                            lubVar2 = lubVar;
                            bxbVar2 = bxbVar;
                            k2dVar = k2dVar2;
                        }
                        k2dVar2 = b2;
                        str = "";
                        String L02 = (tL_chatBannedRights5 == null || !(tL_chatBannedRights4 == null || tL_chatBannedRights5.view_messages)) ? fj6.L0(2131750967) : fj6.L0(2131750968);
                        this.v = String.format(L02, n2(b23, this.k.entities, L02.indexOf("%1$s")));
                        lubVar2 = lubVar;
                        bxbVar2 = bxbVar;
                        k2dVar = k2dVar2;
                    } else {
                        k2d k2dVar3 = b2;
                        str = "";
                        if (mubVar instanceof owb) {
                            owb owbVar = (owb) mubVar;
                            message2 = owbVar.message;
                            k2dVar = k2dVar3;
                            if (k2dVar3 != null && k2dVar.id == 136817688 && (zhcVar = message2.fwd_from) != null && (zhcVar.from_id instanceof hlc)) {
                                bxb O0 = mk7.w1(i).O0(Long.valueOf(owbVar.message.fwd_from.from_id.channel_id));
                                TLRPC.Message message5 = owbVar.message;
                                if ((message5 instanceof TLRPC.TL_messageEmpty) || !message5.pinned) {
                                    this.v = T5(fj6.L0(2131750813), "un1", O0);
                                } else {
                                    this.v = T5(fj6.L0(2131750891), "un1", O0);
                                }
                            } else if ((message2 instanceof TLRPC.TL_messageEmpty) || !message2.pinned) {
                                this.v = T5(fj6.L0(2131750813), "un1", k2dVar);
                            } else {
                                this.v = T5(fj6.L0(2131750891), "un1", k2dVar);
                            }
                        } else {
                            k2dVar = k2dVar3;
                            if (mubVar instanceof dwb) {
                                message2 = ((dwb) mubVar).message;
                                if ((s1(message2) instanceof TLRPC.TL_messageMediaPoll) && ((TLRPC.TL_messageMediaPoll) s1(message2)).poll.quiz) {
                                    this.v = T5(fj6.L0(2131750830), "un1", k2dVar);
                                } else {
                                    this.v = T5(fj6.L0(2131750831), "un1", k2dVar);
                                }
                            } else {
                                if (mubVar instanceof mwb) {
                                    if (((mwb) mubVar).new_value) {
                                        this.v = T5(fj6.L0(2131750819), "un1", k2dVar);
                                    } else {
                                        this.v = T5(fj6.L0(2131750820), "un1", k2dVar);
                                    }
                                } else if (mubVar instanceof vvb) {
                                    this.v = T5(fj6.L0(2131750829), "un1", k2dVar);
                                } else if (mubVar instanceof lwb) {
                                    if (((lwb) mubVar).value) {
                                        this.v = T5(fj6.L0(2131750817), "un1", k2dVar);
                                    } else {
                                        this.v = T5(fj6.L0(2131750818), "un1", k2dVar);
                                    }
                                } else if (mubVar instanceof iwb) {
                                    if (((iwb) mubVar).new_value) {
                                        this.v = T5(fj6.L0(2131750821), "un1", k2dVar);
                                    } else {
                                        this.v = T5(fj6.L0(2131750822), "un1", k2dVar);
                                    }
                                } else if (mubVar instanceof gvb) {
                                    message2 = ((gvb) mubVar).message;
                                    if (k2dVar == null || k2dVar.id != mk7.w1(i).R3) {
                                        this.v = T5(fj6.L0(2131750961), "un1", k2dVar);
                                    } else {
                                        this.v = fj6.L0(2131750961).replace("un1", faf.r(k2dVar));
                                    }
                                } else {
                                    if (mubVar instanceof uub) {
                                        uub uubVar = (uub) mubVar;
                                        long j = uubVar.new_value;
                                        long j2 = uubVar.prev_value;
                                        bxbVar2 = bxbVar;
                                        if (bxbVar2.megagroup) {
                                            if (j == 0) {
                                                bxb O02 = mk7.w1(i).O0(Long.valueOf(j2));
                                                CharSequence T54 = T5(fj6.L0(2131750855), "un1", k2dVar);
                                                this.v = T54;
                                                this.v = T5(T54, "un2", O02);
                                            } else {
                                                bxb O03 = mk7.w1(i).O0(Long.valueOf(j));
                                                CharSequence T55 = T5(fj6.L0(2131750980), "un1", k2dVar);
                                                this.v = T55;
                                                this.v = T5(T55, "un2", O03);
                                            }
                                        } else if (j == 0) {
                                            bxb O04 = mk7.w1(i).O0(Long.valueOf(j2));
                                            CharSequence T56 = T5(fj6.L0(2131750854), "un1", k2dVar);
                                            this.v = T56;
                                            this.v = T5(T56, "un2", O04);
                                        } else {
                                            bxb O05 = mk7.w1(i).O0(Long.valueOf(j));
                                            CharSequence T57 = T5(fj6.L0(2131750979), "un1", k2dVar);
                                            this.v = T57;
                                            this.v = T5(T57, "un2", O05);
                                        }
                                    } else {
                                        bxbVar2 = bxbVar;
                                        if (!(mubVar instanceof kwb)) {
                                            if (mubVar instanceof nub) {
                                                this.v = T5(fj6.L0(bxbVar2.megagroup ? 2131750944 : 2131750949), "un1", k2dVar);
                                                message2 = new TLRPC.TL_message();
                                                message2.out = false;
                                                message2.unread = false;
                                                llc llcVar = new llc();
                                                message2.from_id = llcVar;
                                                llcVar.user_id = lubVar.user_id;
                                                message2.peer_id = hlcVar;
                                                message2.date = lubVar.date;
                                                nub nubVar = (nub) lubVar.action;
                                                message2.message = nubVar.new_value;
                                                if (TextUtils.isEmpty(nubVar.prev_value)) {
                                                    str2 = str;
                                                    message2.media = new TLRPC.TL_messageMediaEmpty();
                                                } else {
                                                    TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                                                    message2.media = tL_messageMediaWebPage;
                                                    tL_messageMediaWebPage.webpage = new e5d();
                                                    d5d d5dVar2 = message2.media.webpage;
                                                    d5dVar2.flags = 10;
                                                    str2 = str;
                                                    d5dVar2.display_url = str2;
                                                    d5dVar2.url = str2;
                                                    d5dVar2.site_name = fj6.L0(2131750890);
                                                    message2.media.webpage.description = ((nub) lubVar.action).prev_value;
                                                }
                                                lubVar2 = lubVar;
                                                str = str2;
                                            } else {
                                                if (mubVar instanceof TLRPC.TL_channelAdminLogEventActionChangeTheme) {
                                                    this.v = T5(fj6.L0(bxbVar2.megagroup ? 2131750942 : 2131750947), "un1", k2dVar);
                                                    message = new TLRPC.TL_message();
                                                    message.out = false;
                                                    message.unread = false;
                                                    llc llcVar2 = new llc();
                                                    message.from_id = llcVar2;
                                                    llcVar2.user_id = lubVar.user_id;
                                                    message.peer_id = hlcVar;
                                                    message.date = lubVar.date;
                                                    TLRPC.TL_channelAdminLogEventActionChangeTheme tL_channelAdminLogEventActionChangeTheme = (TLRPC.TL_channelAdminLogEventActionChangeTheme) lubVar.action;
                                                    message.message = tL_channelAdminLogEventActionChangeTheme.new_value;
                                                    if (TextUtils.isEmpty(tL_channelAdminLogEventActionChangeTheme.prev_value)) {
                                                        message.media = new TLRPC.TL_messageMediaEmpty();
                                                    } else {
                                                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage2 = new TLRPC.TL_messageMediaWebPage();
                                                        message.media = tL_messageMediaWebPage2;
                                                        tL_messageMediaWebPage2.webpage = new e5d();
                                                        d5d d5dVar3 = message.media.webpage;
                                                        d5dVar3.flags = 10;
                                                        d5dVar3.display_url = str;
                                                        d5dVar3.url = str;
                                                        d5dVar3.site_name = fj6.L0(2131750889);
                                                        message.media.webpage.description = ((TLRPC.TL_channelAdminLogEventActionChangeTheme) lubVar.action).prev_value;
                                                    }
                                                } else if (mubVar instanceof bvb) {
                                                    String str5 = ((bvb) mubVar).new_value;
                                                    boolean isEmpty = TextUtils.isEmpty(str5);
                                                    boolean z9 = bxbVar2.megagroup;
                                                    if (isEmpty) {
                                                        this.v = T5(fj6.L0(z9 ? 2131750856 : 2131750859), "un1", k2dVar);
                                                    } else {
                                                        this.v = T5(fj6.L0(z9 ? 2131750981 : 2131750995), "un1", k2dVar);
                                                    }
                                                    TLRPC.Message tL_message3 = new TLRPC.TL_message();
                                                    tL_message3.out = false;
                                                    tL_message3.unread = false;
                                                    llc llcVar3 = new llc();
                                                    tL_message3.from_id = llcVar3;
                                                    llcVar3.user_id = lubVar.user_id;
                                                    tL_message3.peer_id = hlcVar;
                                                    tL_message3.date = lubVar.date;
                                                    if (TextUtils.isEmpty(str5)) {
                                                        tL_message3.message = str;
                                                    } else {
                                                        tL_message3.message = zt6.q(mk7.w1(i).S2, "/", str5, new StringBuilder("https://"));
                                                    }
                                                    TLRPC.TL_messageEntityUrl tL_messageEntityUrl = new TLRPC.TL_messageEntityUrl();
                                                    tL_messageEntityUrl.offset = 0;
                                                    tL_messageEntityUrl.length = tL_message3.message.length();
                                                    tL_message3.entities.add(tL_messageEntityUrl);
                                                    if (TextUtils.isEmpty(((bvb) lubVar.action).prev_value)) {
                                                        tL_message3.media = new TLRPC.TL_messageMediaEmpty();
                                                    } else {
                                                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage3 = new TLRPC.TL_messageMediaWebPage();
                                                        tL_message3.media = tL_messageMediaWebPage3;
                                                        tL_messageMediaWebPage3.webpage = new e5d();
                                                        d5d d5dVar4 = tL_message3.media.webpage;
                                                        d5dVar4.flags = 10;
                                                        d5dVar4.display_url = str;
                                                        d5dVar4.url = str;
                                                        d5dVar4.site_name = fj6.L0(2131750888);
                                                        tL_message3.media.webpage.description = "https://" + mk7.w1(i).S2 + "/" + ((bvb) lubVar.action).prev_value;
                                                    }
                                                    str = str;
                                                    lubVar2 = lubVar;
                                                    message2 = tL_message3;
                                                } else {
                                                    if (mubVar instanceof jvb) {
                                                        TLRPC.Message tL_message4 = new TLRPC.TL_message();
                                                        tL_message4.out = false;
                                                        tL_message4.unread = false;
                                                        tL_message4.peer_id = hlcVar;
                                                        tL_message4.date = lubVar.date;
                                                        jvb jvbVar = (jvb) lubVar.action;
                                                        TLRPC.Message message6 = jvbVar.new_message;
                                                        TLRPC.Message message7 = jvbVar.prev_message;
                                                        if (message7 != null) {
                                                            tL_message4.reply_to = message7.reply_to;
                                                            tL_message4.id = message7.id;
                                                        } else if (message6 != null) {
                                                            tL_message4.reply_to = message6.reply_to;
                                                            tL_message4.id = message6.id;
                                                        }
                                                        if (message6 == null || (ukcVar = message6.from_id) == null) {
                                                            llc llcVar4 = new llc();
                                                            tL_message4.from_id = llcVar4;
                                                            llcVar4.user_id = lubVar.user_id;
                                                        } else {
                                                            tL_message4.from_id = ukcVar;
                                                        }
                                                        if (s1(message6) == null || (s1(message6) instanceof TLRPC.TL_messageMediaEmpty) || (s1(message6) instanceof TLRPC.TL_messageMediaWebPage)) {
                                                            this.v = T5(fj6.L0(2131750937), "un1", k2dVar);
                                                            if (message6.action instanceof ofc) {
                                                                message6.media = new TLRPC.TL_messageMediaEmpty();
                                                                tL_message4 = message6;
                                                            } else {
                                                                tL_message4.message = message6.message;
                                                                tL_message4.entities = message6.entities;
                                                                TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage4 = new TLRPC.TL_messageMediaWebPage();
                                                                tL_message4.media = tL_messageMediaWebPage4;
                                                                tL_messageMediaWebPage4.webpage = new e5d();
                                                                tL_message4.media.webpage.site_name = fj6.L0(2131750893);
                                                                boolean isEmpty2 = TextUtils.isEmpty(message7.message);
                                                                TLRPC.MessageMedia messageMedia2 = tL_message4.media;
                                                                if (isEmpty2) {
                                                                    messageMedia2.webpage.description = fj6.L0(2131750894);
                                                                } else {
                                                                    messageMedia2.webpage.description = message7.message;
                                                                    arrayList2 = message7.entities;
                                                                    tL_message4.reply_markup = message6.reply_markup;
                                                                    d5dVar = tL_message4.media.webpage;
                                                                    if (d5dVar != null) {
                                                                        d5dVar.flags = 10;
                                                                        d5dVar.display_url = str;
                                                                        d5dVar.url = str;
                                                                    }
                                                                    str = str;
                                                                    message2 = tL_message4;
                                                                    lubVar2 = lubVar;
                                                                    arrayList3 = arrayList2;
                                                                }
                                                            }
                                                            arrayList2 = null;
                                                            tL_message4.reply_markup = message6.reply_markup;
                                                            d5dVar = tL_message4.media.webpage;
                                                            if (d5dVar != null) {
                                                            }
                                                            str = str;
                                                            message2 = tL_message4;
                                                            lubVar2 = lubVar;
                                                            arrayList3 = arrayList2;
                                                        } else {
                                                            boolean equals = TextUtils.equals(message6.message, message7.message);
                                                            TLRPC.MessageMedia s1 = s1(message6);
                                                            TLRPC.MessageMedia s12 = s1(message7);
                                                            if (s12 == null) {
                                                                i3 = 2131750894;
                                                                z4 = false;
                                                                z5 = true;
                                                            } else {
                                                                if (s1.getClass() == s12.getClass()) {
                                                                    TLRPC.Photo photo2 = s1.photo;
                                                                    if (photo2 == null || (photo = s12.photo) == null) {
                                                                        i3 = 2131750894;
                                                                        messageMedia = s1;
                                                                    } else {
                                                                        i3 = 2131750894;
                                                                        messageMedia = photo2.id == photo.id ? s1 : messageMedia;
                                                                    }
                                                                    if (messageMedia.document == null || s12.document == null || s1(message6).document.id == s12.document.id) {
                                                                        z4 = false;
                                                                        z5 = false;
                                                                    }
                                                                } else {
                                                                    i3 = 2131750894;
                                                                }
                                                                z4 = true;
                                                                z5 = false;
                                                            }
                                                            if (z5) {
                                                                this.v = T5(fj6.L0(2131750999), "un1", k2dVar);
                                                            } else if (z4 && !equals) {
                                                                this.v = T5(fj6.L0(2131750938), "un1", k2dVar);
                                                            } else if (equals) {
                                                                this.v = T5(fj6.L0(2131750939), "un1", k2dVar);
                                                            } else {
                                                                this.v = T5(fj6.L0(2131750950), "un1", k2dVar);
                                                            }
                                                            TLRPC.MessageMedia s13 = s1(message6);
                                                            tL_message4.media = s13;
                                                            if (!equals) {
                                                                s13.webpage = new e5d();
                                                                tL_message4.media.webpage.site_name = fj6.L0(2131750895);
                                                                boolean isEmpty3 = TextUtils.isEmpty(message7.message);
                                                                TLRPC.MessageMedia messageMedia3 = tL_message4.media;
                                                                if (isEmpty3) {
                                                                    messageMedia3.webpage.description = fj6.L0(i3);
                                                                } else {
                                                                    messageMedia3.webpage.description = message7.message;
                                                                    arrayList2 = message7.entities;
                                                                    tL_message4.reply_markup = message6.reply_markup;
                                                                    d5dVar = tL_message4.media.webpage;
                                                                    if (d5dVar != null) {
                                                                    }
                                                                    str = str;
                                                                    message2 = tL_message4;
                                                                    lubVar2 = lubVar;
                                                                    arrayList3 = arrayList2;
                                                                }
                                                            }
                                                            arrayList2 = null;
                                                            tL_message4.reply_markup = message6.reply_markup;
                                                            d5dVar = tL_message4.media.webpage;
                                                            if (d5dVar != null) {
                                                            }
                                                            str = str;
                                                            message2 = tL_message4;
                                                            lubVar2 = lubVar;
                                                            arrayList3 = arrayList2;
                                                        }
                                                        message3 = this.k;
                                                        if (message3 == null) {
                                                            message3 = new TLRPC.TL_messageService();
                                                            this.k = message3;
                                                        }
                                                        message3.message = this.v.toString();
                                                        this.k.from_id = new llc();
                                                        TLRPC.Message message8 = this.k;
                                                        message8.from_id.user_id = lubVar2.user_id;
                                                        message8.date = lubVar2.date;
                                                        int i17 = iArr[0];
                                                        iArr[0] = i17 + 1;
                                                        message8.id = i17;
                                                        this.T = lubVar2.id;
                                                        message8.out = false;
                                                        message8.peer_id = new hlc();
                                                        TLRPC.Message message9 = this.k;
                                                        message9.peer_id.channel_id = bxbVar2.id;
                                                        message9.unread = false;
                                                        MediaController x = MediaController.x();
                                                        this.d3 = null;
                                                        message4 = !(message2 instanceof TLRPC.TL_messageEmpty) ? null : message2;
                                                        if (message4 == null) {
                                                            message4.out = false;
                                                            message4.realId = message4.id;
                                                            int i18 = iArr[0];
                                                            iArr[0] = i18 + 1;
                                                            message4.id = i18;
                                                            message4.flags &= -32769;
                                                            message4.dialog_id = -bxbVar2.id;
                                                            if (lubVar2.action instanceof gvb) {
                                                                i6 = message4.date;
                                                                message4.date = lubVar2.date;
                                                            } else {
                                                                i6 = 0;
                                                            }
                                                            dc7 dc7Var = new dc7(this.K1, message4, (AbstractMap) null, (AbstractMap) null, true, true, this.T);
                                                            dc7Var.V = i6;
                                                            dc7Var.L1 = lubVar2;
                                                            vb2 vb2Var = dc7Var.U;
                                                            vb2 vb2Var2 = vb2.y;
                                                            if (vb2Var != vb2Var2) {
                                                                if (x.H(dc7Var)) {
                                                                    dc7 dc7Var2 = x.y0;
                                                                    dc7Var.b0 = dc7Var2.b0;
                                                                    dc7Var.i0 = dc7Var2.i0;
                                                                }
                                                                str3 = str;
                                                                P(this.K1, lubVar2, arrayList, hashMap, z);
                                                                if (z) {
                                                                    arrayList.add(0, dc7Var);
                                                                } else {
                                                                    arrayList.add(arrayList.size() - 1, dc7Var);
                                                                }
                                                            } else {
                                                                str3 = str;
                                                                this.U = vb2Var2;
                                                            }
                                                            if (arrayList3 != null) {
                                                                dc7Var.B1 = arrayList3;
                                                                iArr2 = null;
                                                                dc7Var.y = null;
                                                                dc7Var.p0();
                                                                if ((lubVar2.action instanceof gvb) || this.U == vb2.y) {
                                                                    return;
                                                                }
                                                                P(this.K1, lubVar2, arrayList, hashMap, z);
                                                                if (z) {
                                                                    arrayList.add(0, this);
                                                                } else {
                                                                    arrayList.add(arrayList.size() - 1, this);
                                                                }
                                                                if (this.v == null) {
                                                                    this.v = str3;
                                                                }
                                                                TextPaint textPaint = s1(this.k) instanceof TLRPC.TL_messageMediaGame ? yle.r2 : yle.i2;
                                                                int[] iArr3 = i() ? new int[1] : iArr2;
                                                                CharSequence o = oz3.o(this.v, textPaint.getFontMetricsInt(), iArr3);
                                                                this.v = o;
                                                                Spannable P5 = P5(o, textPaint.getFontMetricsInt());
                                                                this.v = P5;
                                                                if (iArr3 != null && iArr3[0] > 1) {
                                                                    S5(P5, iArr3);
                                                                }
                                                                I(iArr3);
                                                                b6();
                                                                y5();
                                                                l0();
                                                                if (x.H(this)) {
                                                                    dc7 dc7Var3 = x.y0;
                                                                    this.b0 = dc7Var3.b0;
                                                                    this.i0 = dc7Var3.i0;
                                                                }
                                                                o0(k2dVar);
                                                                this.S1 = true;
                                                                s0(false);
                                                                K();
                                                                return;
                                                            }
                                                        } else {
                                                            str3 = str;
                                                        }
                                                        iArr2 = null;
                                                        if (lubVar2.action instanceof gvb) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    if (mubVar instanceof sub) {
                                                        oac oacVar = ((sub) mubVar).new_stickerset;
                                                        if (oacVar == null || (oacVar instanceof vac)) {
                                                            this.v = T5(fj6.L0(2131750857), "un1", k2dVar);
                                                        } else {
                                                            this.v = T5(fj6.L0(2131750990), "un1", k2dVar);
                                                        }
                                                    } else if (mubVar instanceof zub) {
                                                        oac oacVar2 = ((zub) mubVar).new_stickerset;
                                                        if (oacVar2 == null || (oacVar2 instanceof vac)) {
                                                            this.v = T5(fj6.L0(2131750852), "un1", k2dVar);
                                                        } else {
                                                            this.v = T5(fj6.L0(2131750972), "un1", k2dVar);
                                                        }
                                                    } else if (mubVar instanceof vub) {
                                                        qwb qwbVar = ((vub) mubVar).new_value;
                                                        if (qwbVar instanceof swb) {
                                                            this.v = T5(fj6.L0(2131750853), "un1", k2dVar);
                                                        } else {
                                                            this.v = T5(fj6.Y(2131750978, "EventLogChangedLocation", ((rwb) qwbVar).address), "un1", k2dVar);
                                                        }
                                                    } else if (mubVar instanceof nwb) {
                                                        int i19 = ((nwb) mubVar).new_value;
                                                        if (i19 == 0) {
                                                            this.v = T5(fj6.L0(2131750816), "un1", k2dVar);
                                                        } else {
                                                            this.v = T5(fj6.Z(2131750815, i19 < 60 ? fj6.G(i19, "Seconds", new Object[0]) : i19 < 3600 ? fj6.G(i19 / 60, "Minutes", new Object[0]) : fj6.G((i19 / 60) / 60, "Hours", new Object[0])), "un1", k2dVar);
                                                        }
                                                    } else if (mubVar instanceof fwb) {
                                                        this.v = T5(fj6.L0(((fwb) mubVar).new_value ? 2131750825 : 2131750826), "un1", k2dVar);
                                                    } else if (mubVar instanceof cwb) {
                                                        if (!qe2.T(bxbVar2) || (bxbVar2.megagroup && !bxbVar2.gigagroup)) {
                                                            this.v = T5(fj6.L0(2131750832), "un1", k2dVar);
                                                        } else {
                                                            this.v = T5(fj6.L0(2131750833), "un1", k2dVar);
                                                        }
                                                    } else if (mubVar instanceof ivb) {
                                                        if (!qe2.T(bxbVar2) || (bxbVar2.megagroup && !bxbVar2.gigagroup)) {
                                                            this.v = T5(fj6.L0(2131750931), "un1", k2dVar);
                                                        } else {
                                                            this.v = T5(fj6.L0(2131750932), "un1", k2dVar);
                                                        }
                                                    } else if (mubVar instanceof uvb) {
                                                        long G13 = G1(((uvb) mubVar).participant.peer);
                                                        TLObject b24 = G13 > 0 ? mk7.w1(i).b2(Long.valueOf(G13)) : mk7.w1(i).O0(Long.valueOf(-G13));
                                                        CharSequence T58 = T5(fj6.L0(2131750811), "un1", k2dVar);
                                                        this.v = T58;
                                                        this.v = T5(T58, "un2", b24);
                                                    } else if (mubVar instanceof yvb) {
                                                        long G14 = G1(((yvb) mubVar).participant.peer);
                                                        TLObject b25 = G14 > 0 ? mk7.w1(i).b2(Long.valueOf(G14)) : mk7.w1(i).O0(Long.valueOf(-G14));
                                                        CharSequence T59 = T5(fj6.L0(2131750809), "un1", k2dVar);
                                                        this.v = T59;
                                                        this.v = T5(T59, "un2", b25);
                                                    } else if (mubVar instanceof hwb) {
                                                        if (((hwb) mubVar).join_muted) {
                                                            this.v = T5(fj6.L0(2131750810), "un1", k2dVar);
                                                        } else {
                                                            this.v = T5(fj6.L0(2131750812), "un1", k2dVar);
                                                        }
                                                    } else if (mubVar instanceof rvb) {
                                                        rvb rvbVar = (rvb) mubVar;
                                                        if (rvbVar.via_chatlist) {
                                                            this.v = T5(fj6.L0(qe2.V(bxbVar2) ? 2131754607 : 2131754605), "un1", k2dVar);
                                                        } else {
                                                            this.v = T5(fj6.L0(qe2.V(bxbVar2) ? 2131754608 : 2131754606), "un1", k2dVar);
                                                        }
                                                        o2c o2cVar = rvbVar.invite;
                                                        if (o2cVar != null && !TextUtils.isEmpty(o2cVar.link)) {
                                                            this.v = TextUtils.concat(this.v, " ", rvbVar.invite.link);
                                                        }
                                                    } else if (mubVar instanceof jwb) {
                                                        jwb jwbVar = (jwb) mubVar;
                                                        boolean z10 = qe2.T(bxbVar2) && !bxbVar2.megagroup;
                                                        if (jwbVar.new_value) {
                                                            if (z10) {
                                                                this.v = T5(fj6.L0(2131754642), "un1", k2dVar);
                                                            } else {
                                                                this.v = T5(fj6.L0(2131754641), "un1", k2dVar);
                                                            }
                                                        } else if (z10) {
                                                            this.v = T5(fj6.L0(2131754644), "un1", k2dVar);
                                                        } else {
                                                            this.v = T5(fj6.L0(2131754643), "un1", k2dVar);
                                                        }
                                                    } else if (mubVar instanceof lvb) {
                                                        CharSequence T510 = T5(fj6.Z(2131754647, new Object[0]), "un1", k2dVar);
                                                        this.v = T510;
                                                        this.v = T5(T510, "un2", ((lvb) mubVar).invite);
                                                    } else if (mubVar instanceof nvb) {
                                                        nvb nvbVar = (nvb) mubVar;
                                                        CharSequence T511 = T5(fj6.Z(2131754561, nvbVar.invite.link), "un1", k2dVar);
                                                        this.v = T511;
                                                        this.v = T5(T511, "un2", nvbVar.invite);
                                                    } else if (mubVar instanceof mvb) {
                                                        mvb mvbVar = (mvb) mubVar;
                                                        String str6 = mvbVar.prev_invite.link;
                                                        if (str6 == null || !str6.equals(mvbVar.new_invite.link)) {
                                                            T52 = T5(fj6.Z(2131754646, new Object[0]), "un1", k2dVar);
                                                            this.v = T52;
                                                        } else {
                                                            T52 = T5(fj6.Z(2131754645, new Object[0]), "un1", k2dVar);
                                                            this.v = T52;
                                                        }
                                                        CharSequence T512 = T5(T52, "un2", mvbVar.prev_invite);
                                                        this.v = T512;
                                                        this.v = T5(T512, "un3", mvbVar.new_invite);
                                                    } else if (mubVar instanceof zvb) {
                                                        long G15 = G1(((zvb) mubVar).participant.peer);
                                                        TLObject b26 = G15 > 0 ? mk7.w1(i).b2(Long.valueOf(G15)) : mk7.w1(i).O0(Long.valueOf(-G15));
                                                        double H = qe2.H(r10.participant) / 100.0d;
                                                        CharSequence T513 = T5(fj6.Y(2131754494, "ActionVolumeChanged", Integer.valueOf((int) (H > 0.0d ? Math.max(H, 1.0d) : 0.0d))), "un1", k2dVar);
                                                        this.v = T513;
                                                        this.v = T5(T513, "un2", b26);
                                                    } else if (mubVar instanceof tub) {
                                                        boolean z11 = bxbVar2.megagroup;
                                                        int i20 = ((tub) mubVar).new_value;
                                                        if (z11) {
                                                            if (i20 == 0) {
                                                                this.v = T5(fj6.L0(2131754531), "un1", k2dVar);
                                                            } else {
                                                                if (i20 > 86400) {
                                                                    c = 0;
                                                                    G = fj6.G(i20 / 86400, "Days", new Object[0]);
                                                                } else {
                                                                    c = 0;
                                                                    G = i20 >= 3600 ? fj6.G(i20 / 3600, "Hours", new Object[0]) : i20 >= 60 ? fj6.G(i20 / 60, "Minutes", new Object[0]) : fj6.G(i20, "Seconds", new Object[0]);
                                                                }
                                                                Object[] objArr = new Object[1];
                                                                objArr[c] = G;
                                                                this.v = T5(fj6.Z(2131754534, objArr), "un1", k2dVar);
                                                            }
                                                        } else if (i20 != 0) {
                                                            this.v = fj6.Y(2131754533, "ActionTTLChannelChanged", fj6.c0(i20));
                                                        } else {
                                                            this.v = fj6.L0(2131754532);
                                                        }
                                                    } else if (mubVar instanceof svb) {
                                                        svb svbVar = (svb) mubVar;
                                                        o2c o2cVar2 = svbVar.invite;
                                                        if ((o2cVar2 == null || !"https://t.me/+PublicChat".equals(o2cVar2.link)) && !(svbVar.invite instanceof r2c)) {
                                                            CharSequence T514 = T5(fj6.L0(2131748710), "un1", k2dVar);
                                                            this.v = T514;
                                                            CharSequence T515 = T5(T514, "un2", svbVar.invite);
                                                            this.v = T515;
                                                            this.v = T5(T515, "un3", mk7.w1(i).b2(Long.valueOf(svbVar.approved_by)));
                                                        } else {
                                                            CharSequence T516 = T5(fj6.L0(2131748709), "un1", k2dVar);
                                                            this.v = T516;
                                                            this.v = T5(T516, "un2", mk7.w1(i).b2(Long.valueOf(svbVar.approved_by)));
                                                        }
                                                    } else if (mubVar instanceof bwb) {
                                                        message = ((bwb) mubVar).message;
                                                        this.v = T5(fj6.L0(2131750834), "un1", k2dVar);
                                                    } else if (mubVar instanceof ovb) {
                                                        ovb ovbVar = (ovb) mubVar;
                                                        if (ovbVar.user_id != lubVar.user_id) {
                                                            k2d b27 = mk7.w1(i).b2(Long.valueOf(ovbVar.user_id));
                                                            if (!TextUtils.isEmpty(ovbVar.prev_rank) && !TextUtils.isEmpty(ovbVar.new_rank)) {
                                                                String Z = fj6.Z(2131750864, ovbVar.prev_rank, ovbVar.new_rank);
                                                                this.v = Z;
                                                                CharSequence T517 = T5(Z, "un1", k2dVar);
                                                                this.v = T517;
                                                                this.v = T5(T517, "un2", b27);
                                                            } else if (!TextUtils.isEmpty(ovbVar.prev_rank) || TextUtils.isEmpty(ovbVar.new_rank)) {
                                                                String Z2 = fj6.Z(2131750863, ovbVar.prev_rank);
                                                                this.v = Z2;
                                                                CharSequence T518 = T5(Z2, "un1", k2dVar);
                                                                this.v = T518;
                                                                this.v = T5(T518, "un2", b27);
                                                            } else {
                                                                String Z3 = fj6.Z(2131750865, ovbVar.new_rank);
                                                                this.v = Z3;
                                                                CharSequence T519 = T5(Z3, "un1", k2dVar);
                                                                this.v = T519;
                                                                this.v = T5(T519, "un2", b27);
                                                            }
                                                        } else if (!TextUtils.isEmpty(ovbVar.prev_rank) && !TextUtils.isEmpty(ovbVar.new_rank)) {
                                                            String Z4 = fj6.Z(2131750861, ovbVar.prev_rank, ovbVar.new_rank);
                                                            this.v = Z4;
                                                            this.v = T5(Z4, "un1", k2dVar);
                                                        } else if (!TextUtils.isEmpty(ovbVar.prev_rank) || TextUtils.isEmpty(ovbVar.new_rank)) {
                                                            String Z5 = fj6.Z(2131750860, ovbVar.prev_rank);
                                                            this.v = Z5;
                                                            this.v = T5(Z5, "un1", k2dVar);
                                                        } else {
                                                            String Z6 = fj6.Z(2131750862, ovbVar.new_rank);
                                                            this.v = Z6;
                                                            this.v = T5(Z6, "un1", k2dVar);
                                                        }
                                                    } else if (mubVar instanceof oub) {
                                                        oub oubVar = (oub) mubVar;
                                                        boolean z12 = (oubVar.prev_value instanceof bzb) && (oubVar.new_value instanceof bzb);
                                                        CharSequence f2 = f2(oubVar.new_value);
                                                        if (z12) {
                                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(T5(fj6.Z(2131754574, "**new**"), "un1", k2dVar));
                                                            int indexOf = spannableStringBuilder.toString().indexOf("**new**");
                                                            if (indexOf > 0) {
                                                                spannableStringBuilder.replace(indexOf, indexOf + 7, f2);
                                                            }
                                                            this.v = spannableStringBuilder;
                                                        } else {
                                                            CharSequence f22 = f2(oubVar.prev_value);
                                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(T5(fj6.Z(2131754575, "**old**", "**new**"), "un1", k2dVar));
                                                            int indexOf2 = spannableStringBuilder2.toString().indexOf("**old**");
                                                            if (indexOf2 > 0) {
                                                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 7, f22);
                                                            }
                                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("**new**");
                                                            if (indexOf3 > 0) {
                                                                spannableStringBuilder2.replace(indexOf3, indexOf3 + 7, f2);
                                                            }
                                                            this.v = spannableStringBuilder2;
                                                        }
                                                    } else if (mubVar instanceof cvb) {
                                                        cvb cvbVar = (cvb) mubVar;
                                                        ArrayList<String> arrayList4 = cvbVar.prev_value;
                                                        ArrayList<String> arrayList5 = cvbVar.new_value;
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
                                                                    this.v = T5(fj6.Y(2131750964, "EventLogDeactivatedUsername", "@".concat(str7)), "un1", k2dVar);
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
                                                                    this.v = T5(fj6.Y(2131751001, "EventLogActivatedUsername", "@".concat(str9)), "un1", k2dVar);
                                                                }
                                                            }
                                                        }
                                                        if (this.v == null) {
                                                            this.v = T5(fj6.Y(2131750996, "EventLogChangeUsernames", o2(arrayList4), o2(arrayList5)), "un1", k2dVar);
                                                        }
                                                    } else if (mubVar instanceof gwb) {
                                                        if (((gwb) mubVar).new_value) {
                                                            this.v = T5(fj6.Y(2131750828, "EventLogSwitchToForum", new Object[0]), "un1", k2dVar);
                                                        } else {
                                                            this.v = T5(fj6.Y(2131750827, "EventLogSwitchToGroup", new Object[0]), "un1", k2dVar);
                                                        }
                                                    } else if (mubVar instanceof evb) {
                                                        CharSequence T520 = T5(fj6.Y(2131750965, "EventLogCreateTopic", new Object[0]), "un1", k2dVar);
                                                        this.v = T520;
                                                        this.v = T5(T520, "un2", ((evb) mubVar).topic);
                                                    } else if (mubVar instanceof kvb) {
                                                        kvb kvbVar = (kvb) mubVar;
                                                        TLRPC.ForumTopic forumTopic = kvbVar.prev_topic;
                                                        boolean z13 = forumTopic instanceof TLRPC.TL_forumTopic;
                                                        if (z13) {
                                                            TLRPC.ForumTopic forumTopic2 = kvbVar.new_topic;
                                                            if (forumTopic2 instanceof TLRPC.TL_forumTopic) {
                                                                boolean z14 = ((TLRPC.TL_forumTopic) forumTopic).hidden;
                                                                boolean z15 = ((TLRPC.TL_forumTopic) forumTopic2).hidden;
                                                                if (z14 != z15) {
                                                                    this.v = T5(fj6.L0(z15 ? 2131743434 : 2131743420), "%s", k2dVar);
                                                                }
                                                            }
                                                        }
                                                        if (z13) {
                                                            TLRPC.ForumTopic forumTopic3 = kvbVar.new_topic;
                                                            if (forumTopic3 instanceof TLRPC.TL_forumTopic) {
                                                                boolean z16 = ((TLRPC.TL_forumTopic) forumTopic).closed;
                                                                boolean z17 = ((TLRPC.TL_forumTopic) forumTopic3).closed;
                                                                if (z16 != z17) {
                                                                    if (z17) {
                                                                        T5 = T5(fj6.L0(2131750966), "%s", k2dVar);
                                                                        this.v = T5;
                                                                    } else {
                                                                        T5 = T5(fj6.L0(2131750848), "%s", k2dVar);
                                                                        this.v = T5;
                                                                    }
                                                                    this.v = T5(T5, "un2", kvbVar.new_topic);
                                                                }
                                                            }
                                                        }
                                                        CharSequence T521 = T5(fj6.L0(2131750951), "un1", k2dVar);
                                                        this.v = T521;
                                                        CharSequence T522 = T5(T521, "un2", kvbVar.prev_topic);
                                                        this.v = T522;
                                                        this.v = T5(T522, "un3", kvbVar.new_topic);
                                                    } else if (mubVar instanceof hvb) {
                                                        CharSequence T523 = T5(fj6.L0(2131750962), "un1", k2dVar);
                                                        this.v = T523;
                                                        this.v = T5(T523, "un2", ((hvb) mubVar).topic);
                                                    } else if (mubVar instanceof awb) {
                                                        awb awbVar = (awb) mubVar;
                                                        TLRPC.ForumTopic forumTopic4 = awbVar.new_topic;
                                                        if ((forumTopic4 instanceof TLRPC.TL_forumTopic) && ((TLRPC.TL_forumTopic) forumTopic4).pinned) {
                                                            CharSequence T524 = T5(fj6.Y(2131750892, "EventLogPinTopic", new Object[0]), "un1", k2dVar);
                                                            this.v = T524;
                                                            this.v = T5(T524, "un2", awbVar.new_topic);
                                                        } else {
                                                            CharSequence T525 = T5(fj6.Y(2131750814, "EventLogUnpinTopic", new Object[0]), "un1", k2dVar);
                                                            this.v = T525;
                                                            this.v = T5(T525, "un2", awbVar.new_topic);
                                                        }
                                                    } else if (mubVar instanceof ewb) {
                                                        this.v = T5(((ewb) mubVar).new_value ? fj6.L0(2131750933) : fj6.L0(2131750952), "un1", k2dVar);
                                                    } else if (mubVar instanceof qub) {
                                                        boolean V = qe2.V(bxbVar2);
                                                        qub qubVar = (qub) lubVar.action;
                                                        int i23 = V ? 2131750994 : 2131750993;
                                                        int i24 = qubVar.prev_value;
                                                        int[][] iArr4 = sd0.L;
                                                        this.v = T5(fj6.Z(i23, fj6.M0(new int[]{2131751935, 2131751940, 2131751931, 2131751941, 2131751942, 2131751943, 2131751936}[i24 % 7], null).toLowerCase(), fj6.M0(new int[]{2131751935, 2131751940, 2131751931, 2131751941, 2131751942, 2131751943, 2131751936}[qubVar.new_value % 7], null).toLowerCase()), "un1", k2dVar);
                                                    } else if (mubVar instanceof wub) {
                                                        boolean V2 = qe2.V(bxbVar2);
                                                        wub wubVar = (wub) lubVar.action;
                                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(fj6.L0(V2 ? 2131750976 : 2131750975));
                                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                                                        if ((wubVar.prev_value.flags & 1) != 0) {
                                                            spannableStringBuilder4.append((CharSequence) "c");
                                                            str = str;
                                                            i2 = i;
                                                            je8 je8Var = new je8(false, i2, wubVar.prev_value.color);
                                                            je8Var.a(nm.M(18.0f));
                                                            spannableStringBuilder4.setSpan(je8Var, spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                                        } else {
                                                            str = str;
                                                            i2 = i;
                                                        }
                                                        if ((wubVar.prev_value.flags & 2) != 0) {
                                                            if (spannableStringBuilder4.length() > 0) {
                                                                spannableStringBuilder4.append((CharSequence) ", ");
                                                            }
                                                            spannableStringBuilder4.append((CharSequence) "e");
                                                            spannableStringBuilder4.setSpan(new nn(wubVar.prev_value.background_emoji_id, yle.m2.getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                                        }
                                                        if (spannableStringBuilder4.length() == 0) {
                                                            spannableStringBuilder4.append((CharSequence) fj6.L0(2131750936));
                                                        }
                                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                                        if ((wubVar.new_value.flags & 1) != 0) {
                                                            spannableStringBuilder5.append((CharSequence) "c");
                                                            je8 je8Var2 = new je8(false, i2, wubVar.new_value.color);
                                                            je8Var2.a(nm.M(18.0f));
                                                            spannableStringBuilder5.setSpan(je8Var2, spannableStringBuilder5.length() - 1, spannableStringBuilder5.length(), 33);
                                                        }
                                                        if ((wubVar.new_value.flags & 2) != 0) {
                                                            if (spannableStringBuilder5.length() > 0) {
                                                                spannableStringBuilder5.append((CharSequence) ", ");
                                                            }
                                                            spannableStringBuilder5.append((CharSequence) "e");
                                                            spannableStringBuilder5.setSpan(new nn(wubVar.new_value.background_emoji_id, yle.m2.getFontMetricsInt()), spannableStringBuilder5.length() - 1, spannableStringBuilder5.length(), 33);
                                                        }
                                                        if (spannableStringBuilder5.length() == 0) {
                                                            spannableStringBuilder5.append((CharSequence) fj6.L0(2131750936));
                                                        }
                                                        this.v = T5(nm.L2(nm.L2(spannableStringBuilder3, spannableStringBuilder4, "%1$s"), spannableStringBuilder5, "%2$s"), "un1", k2dVar);
                                                    } else {
                                                        str = str;
                                                        if (mubVar instanceof yub) {
                                                            boolean V3 = qe2.V(bxbVar);
                                                            yub yubVar = (yub) lubVar.action;
                                                            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(fj6.L0(V3 ? 2131750974 : 2131750973));
                                                            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                                            if ((yubVar.prev_value.flags & 1) != 0) {
                                                                spannableStringBuilder7.append((CharSequence) "c");
                                                                je8 je8Var3 = new je8(true, i, yubVar.prev_value.color);
                                                                je8Var3.a(nm.M(18.0f));
                                                                spannableStringBuilder7.setSpan(je8Var3, spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                                            }
                                                            if ((yubVar.prev_value.flags & 2) != 0) {
                                                                if (spannableStringBuilder7.length() > 0) {
                                                                    spannableStringBuilder7.append((CharSequence) ", ");
                                                                }
                                                                spannableStringBuilder7.append((CharSequence) "e");
                                                                spannableStringBuilder7.setSpan(new nn(yubVar.prev_value.background_emoji_id, yle.m2.getFontMetricsInt()), spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                                            }
                                                            if (spannableStringBuilder7.length() == 0) {
                                                                spannableStringBuilder7.append((CharSequence) fj6.L0(2131750936));
                                                            }
                                                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                            if ((yubVar.new_value.flags & 1) != 0) {
                                                                spannableStringBuilder8.append((CharSequence) "c");
                                                                je8 je8Var4 = new je8(true, i, yubVar.new_value.color);
                                                                je8Var4.a(nm.M(18.0f));
                                                                spannableStringBuilder8.setSpan(je8Var4, spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                            }
                                                            if ((yubVar.new_value.flags & 2) != 0) {
                                                                if (spannableStringBuilder8.length() > 0) {
                                                                    spannableStringBuilder8.append((CharSequence) ", ");
                                                                }
                                                                spannableStringBuilder8.append((CharSequence) "e");
                                                                spannableStringBuilder8.setSpan(new nn(yubVar.new_value.background_emoji_id, yle.m2.getFontMetricsInt()), spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                            }
                                                            if (spannableStringBuilder8.length() == 0) {
                                                                spannableStringBuilder8.append((CharSequence) fj6.L0(2131750936));
                                                            }
                                                            this.v = T5(nm.L2(nm.L2(spannableStringBuilder6, spannableStringBuilder7, "%1$s"), spannableStringBuilder8, "%2$s"), "un1", k2dVar);
                                                        } else {
                                                            if (mubVar instanceof rub) {
                                                                boolean V4 = qe2.V(bxbVar);
                                                                lubVar2 = lubVar;
                                                                rub rubVar = (rub) lubVar2.action;
                                                                if (rubVar.prev_value instanceof TLRPC.TL_emojiStatusEmpty) {
                                                                    spannableString3 = new SpannableString(fj6.L0(2131750936));
                                                                    z2 = true;
                                                                } else {
                                                                    spannableString3 = new SpannableString("e");
                                                                    spannableString3.setSpan(new nn(gj3.f(rubVar.prev_value), yle.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    z2 = false;
                                                                }
                                                                int g = gj3.g(rubVar.new_value);
                                                                if (rubVar.new_value instanceof TLRPC.TL_emojiStatusEmpty) {
                                                                    spannableString4 = new SpannableString(fj6.L0(2131750936));
                                                                } else {
                                                                    SpannableString spannableString5 = new SpannableString("e");
                                                                    spannableString5.setSpan(new nn(gj3.f(rubVar.new_value), yle.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    spannableString4 = spannableString5;
                                                                }
                                                                SpannableStringBuilder L2 = nm.L2(nm.L2(new SpannableStringBuilder(fj6.L0(z2 ? g != 0 ? V4 ? 2131750988 : 2131750987 : V4 ? 2131750989 : 2131750982 : g != 0 ? V4 ? 2131750985 : 2131750984 : V4 ? 2131750986 : 2131750983)), spannableString3, "%1$s"), spannableString4, "%2$s");
                                                                this.v = T5(g != 0 ? nm.L2(L2, fj6.c0((int) ((g - lubVar2.date) * 1.05f)), "%3$s") : L2, "un1", k2dVar);
                                                            } else {
                                                                lubVar2 = lubVar;
                                                                if (mubVar instanceof dvb) {
                                                                    dvb dvbVar = (dvb) mubVar;
                                                                    boolean V5 = qe2.V(bxbVar);
                                                                    m4d m4dVar = dvbVar.new_value;
                                                                    if ((m4dVar instanceof r4d) && m4dVar.id == 0 && m4dVar.settings == null) {
                                                                        this.v = T5(fj6.L0(V5 ? 2131750850 : 2131750849), "un1", k2dVar);
                                                                    } else {
                                                                        ArrayList arrayList6 = new ArrayList();
                                                                        this.p0 = arrayList6;
                                                                        TLRPC.Document document = dvbVar.new_value.document;
                                                                        if (document != null) {
                                                                            arrayList6.addAll(document.thumbs);
                                                                            this.n0 = dvbVar.new_value.document;
                                                                        }
                                                                        this.v = T5(fj6.L0(V5 ? 2131750971 : 2131750970), "un1", k2dVar);
                                                                    }
                                                                } else if (mubVar instanceof pub) {
                                                                    boolean V6 = qe2.V(bxbVar);
                                                                    pub pubVar = (pub) lubVar2.action;
                                                                    this.v = T5(fj6.L0(V6 ? 2131750992 : 2131750991), "un1", k2dVar);
                                                                    if (pubVar.prev_value == 0) {
                                                                        spannableString = new SpannableString(fj6.L0(2131750936));
                                                                    } else {
                                                                        spannableString = new SpannableString("e");
                                                                        spannableString.setSpan(new nn(pubVar.prev_value, yle.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    }
                                                                    this.v = nm.L2(this.v, spannableString, "%1$s");
                                                                    if (pubVar.new_value == 0) {
                                                                        spannableString2 = new SpannableString(fj6.L0(2131750936));
                                                                    } else {
                                                                        spannableString2 = new SpannableString("e");
                                                                        spannableString2.setSpan(new nn(pubVar.new_value, yle.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    }
                                                                    this.v = nm.L2(this.v, spannableString2, "%2$s");
                                                                } else {
                                                                    this.v = "unsupported " + lubVar2.action;
                                                                }
                                                            }
                                                            bxbVar2 = bxbVar;
                                                        }
                                                    }
                                                    str = str;
                                                    lubVar2 = lubVar;
                                                }
                                                str = str;
                                                message2 = message;
                                                lubVar2 = lubVar;
                                            }
                                            arrayList3 = null;
                                            message3 = this.k;
                                            if (message3 == null) {
                                            }
                                            message3.message = this.v.toString();
                                            this.k.from_id = new llc();
                                            TLRPC.Message message82 = this.k;
                                            message82.from_id.user_id = lubVar2.user_id;
                                            message82.date = lubVar2.date;
                                            int i172 = iArr[0];
                                            iArr[0] = i172 + 1;
                                            message82.id = i172;
                                            this.T = lubVar2.id;
                                            message82.out = false;
                                            message82.peer_id = new hlc();
                                            TLRPC.Message message92 = this.k;
                                            message92.peer_id.channel_id = bxbVar2.id;
                                            message92.unread = false;
                                            MediaController x2 = MediaController.x();
                                            this.d3 = null;
                                            if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                                            }
                                            if (message4 == null) {
                                            }
                                            iArr2 = null;
                                            if (lubVar2.action instanceof gvb) {
                                            }
                                        } else if (((kwb) mubVar).new_value) {
                                            this.v = T5(fj6.L0(2131750824), "un1", k2dVar);
                                        } else {
                                            this.v = T5(fj6.L0(2131750823), "un1", k2dVar);
                                        }
                                    }
                                    lubVar2 = lubVar;
                                }
                                lubVar2 = lubVar;
                                bxbVar2 = bxbVar;
                            }
                        }
                        lubVar2 = lubVar;
                        bxbVar2 = bxbVar;
                        arrayList3 = null;
                        message3 = this.k;
                        if (message3 == null) {
                        }
                        message3.message = this.v.toString();
                        this.k.from_id = new llc();
                        TLRPC.Message message822 = this.k;
                        message822.from_id.user_id = lubVar2.user_id;
                        message822.date = lubVar2.date;
                        int i1722 = iArr[0];
                        iArr[0] = i1722 + 1;
                        message822.id = i1722;
                        this.T = lubVar2.id;
                        message822.out = false;
                        message822.peer_id = new hlc();
                        TLRPC.Message message922 = this.k;
                        message922.peer_id.channel_id = bxbVar2.id;
                        message922.unread = false;
                        MediaController x22 = MediaController.x();
                        this.d3 = null;
                        if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                        }
                        if (message4 == null) {
                        }
                        iArr2 = null;
                        if (lubVar2.action instanceof gvb) {
                        }
                    }
                    message2 = null;
                    arrayList3 = null;
                    message3 = this.k;
                    if (message3 == null) {
                    }
                    message3.message = this.v.toString();
                    this.k.from_id = new llc();
                    TLRPC.Message message8222 = this.k;
                    message8222.from_id.user_id = lubVar2.user_id;
                    message8222.date = lubVar2.date;
                    int i17222 = iArr[0];
                    iArr[0] = i17222 + 1;
                    message8222.id = i17222;
                    this.T = lubVar2.id;
                    message8222.out = false;
                    message8222.peer_id = new hlc();
                    TLRPC.Message message9222 = this.k;
                    message9222.peer_id.channel_id = bxbVar2.id;
                    message9222.unread = false;
                    MediaController x222 = MediaController.x();
                    this.d3 = null;
                    if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                    }
                    if (message4 == null) {
                    }
                    iArr2 = null;
                    if (lubVar2.action instanceof gvb) {
                    }
                }
            }
            TLRPC.TL_message tL_message5 = new TLRPC.TL_message();
            this.k = tL_message5;
            tL_message5.realId = -1;
            long G16 = G1(channelParticipant.peer);
            k2d b28 = G16 > 0 ? mk7.w1(i).b2(Long.valueOf(G16)) : mk7.w1(i).b2(Long.valueOf(-G16));
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantCreator) || !(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                TLRPC.TL_chatAdminRights tL_chatAdminRights = channelParticipant.admin_rights;
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                tL_chatAdminRights = tL_chatAdminRights == null ? new TLRPC.TL_chatAdminRights() : tL_chatAdminRights;
                tL_chatAdminRights2 = tL_chatAdminRights2 == null ? new TLRPC.TL_chatAdminRights() : tL_chatAdminRights2;
                String L03 = tL_chatAdminRights2.other ? fj6.L0(2131750872) : fj6.L0(2131750887);
                StringBuilder sb5 = new StringBuilder(String.format(L03, n2(b28, this.k.entities, L03.indexOf("%1$s"))));
                sb5.append("\n");
                if (!TextUtils.equals(channelParticipant.rank, channelParticipant2.rank)) {
                    if (TextUtils.isEmpty(channelParticipant2.rank)) {
                        sb5.append("\n- ");
                        sb5.append(fj6.L0(2131750868));
                    } else {
                        sb5.append("\n+ ");
                        sb5.append(fj6.Y(2131750866, "EventLogPromotedTitle", channelParticipant2.rank));
                    }
                }
                if (tL_chatAdminRights.change_info != tL_chatAdminRights2.change_info) {
                    sb5.append('\n');
                    sb5.append(tL_chatAdminRights2.change_info ? '+' : '-');
                    sb5.append(' ');
                    bxbVar2 = bxbVar;
                    sb5.append(fj6.L0(bxbVar2.megagroup ? 2131750882 : 2131750883));
                } else {
                    bxbVar2 = bxbVar;
                }
                if (!bxbVar2.megagroup) {
                    if (tL_chatAdminRights.post_messages != tL_chatAdminRights2.post_messages) {
                        sb5.append('\n');
                        zt6.w(sb5, tL_chatAdminRights2.post_messages ? '+' : '-', ' ', 2131750870);
                    }
                    if (tL_chatAdminRights.edit_messages != tL_chatAdminRights2.edit_messages) {
                        sb5.append('\n');
                        zt6.w(sb5, tL_chatAdminRights2.edit_messages ? '+' : '-', ' ', 2131750879);
                    }
                }
                if (tL_chatAdminRights.post_stories != tL_chatAdminRights2.post_stories) {
                    sb5.append('\n');
                    zt6.w(sb5, tL_chatAdminRights2.post_stories ? '+' : '-', ' ', 2131750869);
                }
                if (tL_chatAdminRights.edit_stories != tL_chatAdminRights2.edit_stories) {
                    sb5.append('\n');
                    zt6.w(sb5, tL_chatAdminRights2.edit_stories ? '+' : '-', ' ', 2131750877);
                }
                if (tL_chatAdminRights.delete_stories != tL_chatAdminRights2.delete_stories) {
                    sb5.append('\n');
                    zt6.w(sb5, tL_chatAdminRights2.delete_stories ? '+' : '-', ' ', 2131750880);
                }
                if (tL_chatAdminRights.delete_messages != tL_chatAdminRights2.delete_messages) {
                    sb5.append('\n');
                    zt6.w(sb5, tL_chatAdminRights2.delete_messages ? '+' : '-', ' ', 2131750881);
                }
                if (tL_chatAdminRights.add_admins != tL_chatAdminRights2.add_admins) {
                    sb5.append('\n');
                    zt6.w(sb5, tL_chatAdminRights2.add_admins ? '+' : '-', ' ', 2131750886);
                }
                if (tL_chatAdminRights.anonymous != tL_chatAdminRights2.anonymous) {
                    sb5.append('\n');
                    zt6.w(sb5, tL_chatAdminRights2.anonymous ? '+' : '-', ' ', 2131750867);
                }
                if (bxbVar2.megagroup) {
                    if (tL_chatAdminRights.ban_users != tL_chatAdminRights2.ban_users) {
                        sb5.append('\n');
                        zt6.w(sb5, tL_chatAdminRights2.ban_users ? '+' : '-', ' ', 2131750884);
                    }
                    if (tL_chatAdminRights.manage_call != tL_chatAdminRights2.manage_call) {
                        sb5.append('\n');
                        zt6.w(sb5, tL_chatAdminRights2.manage_call ? '+' : '-', ' ', 2131750876);
                    }
                }
                if (tL_chatAdminRights.invite_users != tL_chatAdminRights2.invite_users) {
                    sb5.append('\n');
                    zt6.w(sb5, tL_chatAdminRights2.invite_users ? '+' : '-', ' ', 2131750885);
                }
                if (bxbVar2.megagroup) {
                    if (tL_chatAdminRights.pin_messages != tL_chatAdminRights2.pin_messages) {
                        sb5.append('\n');
                        zt6.w(sb5, tL_chatAdminRights2.pin_messages ? '+' : '-', ' ', 2131750871);
                    }
                    if (tL_chatAdminRights.manage_ranks != tL_chatAdminRights2.manage_ranks) {
                        sb5.append('\n');
                        zt6.w(sb5, tL_chatAdminRights2.manage_ranks ? '+' : '-', ' ', 2131750878);
                    }
                    if (tL_chatAdminRights.manage_topics != tL_chatAdminRights2.manage_topics) {
                        sb5.append('\n');
                        zt6.w(sb5, tL_chatAdminRights2.manage_topics ? '+' : '-', ' ', 2131750874);
                    }
                }
                if (tL_chatAdminRights.manage_direct_messages != tL_chatAdminRights2.manage_direct_messages) {
                    sb5.append('\n');
                    zt6.w(sb5, tL_chatAdminRights2.manage_direct_messages ? '+' : '-', ' ', 2131750875);
                }
                if (tL_chatAdminRights.manage_welcome_messages != tL_chatAdminRights2.manage_welcome_messages) {
                    sb5.append('\n');
                    zt6.w(sb5, tL_chatAdminRights2.manage_welcome_messages ? '+' : '-', ' ', 2131750873);
                }
                sb = sb5;
            } else {
                String L04 = fj6.L0(2131750977);
                sb = new StringBuilder(String.format(L04, n2(b28, this.k.entities, L04.indexOf("%1$s"))));
                bxbVar2 = bxbVar;
            }
            this.v = sb.toString();
            message2 = null;
            arrayList3 = null;
            message3 = this.k;
            if (message3 == null) {
            }
            message3.message = this.v.toString();
            this.k.from_id = new llc();
            TLRPC.Message message82222 = this.k;
            message82222.from_id.user_id = lubVar2.user_id;
            message82222.date = lubVar2.date;
            int i172222 = iArr[0];
            iArr[0] = i172222 + 1;
            message82222.id = i172222;
            this.T = lubVar2.id;
            message82222.out = false;
            message82222.peer_id = new hlc();
            TLRPC.Message message92222 = this.k;
            message92222.peer_id.channel_id = bxbVar2.id;
            message92222.unread = false;
            MediaController x2222 = MediaController.x();
            this.d3 = null;
            if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
            }
            if (message4 == null) {
            }
            iArr2 = null;
            if (lubVar2.action instanceof gvb) {
            }
        }
        k2dVar = b2;
        str = "";
        bxbVar2 = bxbVar;
        message2 = null;
        arrayList3 = null;
        message3 = this.k;
        if (message3 == null) {
        }
        message3.message = this.v.toString();
        this.k.from_id = new llc();
        TLRPC.Message message822222 = this.k;
        message822222.from_id.user_id = lubVar2.user_id;
        message822222.date = lubVar2.date;
        int i1722222 = iArr[0];
        iArr[0] = i1722222 + 1;
        message822222.id = i1722222;
        this.T = lubVar2.id;
        message822222.out = false;
        message822222.peer_id = new hlc();
        TLRPC.Message message922222 = this.k;
        message922222.peer_id.channel_id = bxbVar2.id;
        message922222.unread = false;
        MediaController x22222 = MediaController.x();
        this.d3 = null;
        if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
        }
        if (message4 == null) {
        }
        iArr2 = null;
        if (lubVar2.action instanceof gvb) {
        }
    }

    public static boolean A(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        jmc jmcVar = tL_messageMediaPoll.results;
        if (jmcVar == null || jmcVar.results.isEmpty()) {
            return false;
        }
        gmc gmcVar = tL_messageMediaPoll.poll;
        if (!gmcVar.public_voters) {
            return false;
        }
        if (gmcVar.closed || gmcVar.creator) {
            return true;
        }
        return k5(tL_messageMediaPoll) && !tL_messageMediaPoll.poll.hide_results_until_close;
    }

    public static String A1(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof TLRPC.TL_documentAttributeAudio) && !u0cVar.voice) {
                    String str = u0cVar.performer;
                    return TextUtils.isEmpty(str) ? fj6.M0(2131753854, null) : str;
                }
            }
        }
        return fj6.M0(2131753854, null);
    }

    public static boolean A3(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = document.attributes.get(i);
            if (u0cVar instanceof w0c) {
                return ((w0c) u0cVar).free;
            }
        }
        return false;
    }

    public static int C0(TLRPC.TL_messageMediaToDo tL_messageMediaToDo) {
        hvc hvcVar = tL_messageMediaToDo.todo;
        if (hvcVar == null || hvcVar.list == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < tL_messageMediaToDo.completions.size(); i2++) {
            evc evcVar = tL_messageMediaToDo.completions.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= tL_messageMediaToDo.todo.list.size()) {
                    break;
                }
                if (tL_messageMediaToDo.todo.list.get(i3).id == evcVar.id) {
                    i++;
                    break;
                }
                i3++;
            }
        }
        return i;
    }

    public static String C1(TLRPC.Document document) {
        if (document == null) {
            return fj6.M0(2131753853, null);
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            u0c u0cVar = document.attributes.get(i);
            if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                String str = u0cVar.title;
                if (str != null && !str.isEmpty()) {
                    return str;
                }
                String D = pg4.D(document);
                return TextUtils.isEmpty(D) ? fj6.M0(2131753853, null) : D;
            }
        }
        String D2 = pg4.D(document);
        return !TextUtils.isEmpty(D2) ? D2 : fj6.M0(2131753853, null);
    }

    public static boolean E(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        jmc jmcVar = tL_messageMediaPoll.results;
        if (jmcVar != null && !jmcVar.results.isEmpty() && !tL_messageMediaPoll.poll.revoting_disabled) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long E0(TLRPC.Message message) {
        ukc ukcVar;
        long j = message.dialog_id;
        if (j != 0 || (ukcVar = message.peer_id) == null) {
            return j;
        }
        long j2 = ukcVar.chat_id;
        if (j2 != 0) {
            long j3 = -j2;
            message.dialog_id = j3;
            return j3;
        }
        long j4 = ukcVar.channel_id;
        if (j4 != 0) {
            long j5 = -j4;
            message.dialog_id = j5;
            return j5;
        }
        ukc ukcVar2 = message.from_id;
        if (ukcVar2 == null || message.out || message.guestchat_via_from != null) {
            long j6 = ukcVar.user_id;
            message.dialog_id = j6;
            return j6;
        }
        long j7 = ukcVar2.user_id;
        message.dialog_id = j7;
        return j7;
    }

    public static boolean F3(wyf wyfVar) {
        if (wyfVar != null) {
            if (wyfVar.e.equals("image/gif")) {
                return true;
            }
            if ("video/mp4".equals(wyfVar.e)) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < wyfVar.c.size(); i3++) {
                    u0c u0cVar = (u0c) wyfVar.c.get(i3);
                    if (!(u0cVar instanceof v0c) && (u0cVar instanceof b1c)) {
                        i = u0cVar.w;
                        i2 = u0cVar.h;
                    }
                }
                if (i <= 1280 && i2 <= 1280) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence G() {
        if (C3 == null) {
            C3 = new SpannableStringBuilder("c");
            to2 to2Var = new to2(R.drawable.msg_folders_channels, 0);
            to2Var.L = 0.7f;
            to2Var.M = 0.7f;
            C3.setSpan(to2Var, 0, 1, 33);
        }
        return C3;
    }

    public static long G1(ukc ukcVar) {
        long j;
        if (ukcVar == null) {
            return 0L;
        }
        if (ukcVar instanceof jlc) {
            j = ukcVar.chat_id;
        } else {
            if (!(ukcVar instanceof hlc)) {
                return ukcVar.user_id;
            }
            j = ukcVar.channel_id;
        }
        return -j;
    }

    public static boolean G3(TLRPC.Document document, boolean z) {
        String str;
        if (document == null || (str = document.mime_type) == null) {
            return false;
        }
        return (str.equals("image/gif") && !z) || a4(document);
    }

    public static void G5(TLRPC.Message message) {
        ukc ukcVar = message.from_id;
        if (ukcVar == null) {
            message.flags &= -257;
        }
        if (ukcVar == null) {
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

    public static TLRPC.Photo H1(TLRPC.Message message) {
        qoc qocVar;
        if (message != null && (qocVar = message.rich_message) != null) {
            return X(qocVar, TL_iv.pageBlockGroup.unwrap(qocVar.blocks));
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return s1(message).webpage.photo;
        }
        if (s1(message) != null) {
            return s1(message).photo;
        }
        return null;
    }

    public static boolean H3(TLRPC.Message message) {
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return G3(s1(message).webpage.document, false);
        }
        if (s1(message) != null) {
            if (G3(s1(message).document, message.grouped_id != 0)) {
                return true;
            }
        }
        return false;
    }

    public static boolean H4(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof a1c) {
                    return "image/webp".equals(document.mime_type) || "video/webm".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    public static boolean I4(TLRPC.Document document) {
        oac oacVar;
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof a1c) && (oacVar = u0cVar.stickerset) != null && !(oacVar instanceof vac)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence I5(int i, long j) {
        if (j >= 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
            return b2 != null ? nm.E2(faf.r(b2)) : "";
        }
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            return new SpannableStringBuilder(qe2.V(O0) ? G() : w2()).append((CharSequence) " ").append((CharSequence) nm.E2(O0.title));
        }
        return "";
    }

    public static TLRPC.Document J0(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        qoc qocVar;
        if (message != null && (qocVar = message.rich_message) != null) {
            return b0(qocVar, TL_iv.pageBlockGroup.unwrap(qocVar.blocks));
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return s1(message).webpage.document;
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaGame) {
            return s1(message).game.document;
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaStory) {
            TL_stories.StoryItem storyItem = ((TLRPC.TL_messageMediaStory) s1(message)).storyItem;
            if (storyItem != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                return document;
            }
        } else if (s1(message) instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) s1(message);
            if (tL_messageMediaPaidMedia.extended_media.size() == 1 && (tL_messageMediaPaidMedia.extended_media.get(0) instanceof xhc)) {
                return ((xhc) tL_messageMediaPaidMedia.extended_media.get(0)).media.document;
            }
        }
        if (s1(message) != null) {
            return s1(message).document;
        }
        return null;
    }

    public static hmc J1(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, byte[] bArr) {
        jmc jmcVar = tL_messageMediaPoll.results;
        if (jmcVar == null || jmcVar.results.isEmpty()) {
            return null;
        }
        int size = tL_messageMediaPoll.results.results.size();
        for (int i = 0; i < size; i++) {
            hmc hmcVar = tL_messageMediaPoll.results.results.get(i);
            if (Arrays.equals(hmcVar.option, bArr)) {
                return hmcVar;
            }
        }
        return null;
    }

    public static boolean J4(TLRPC.Message message) {
        return s1(message) != null && H4(s1(message).document);
    }

    public static CharSequence J5(int i, ukc ukcVar, boolean z) {
        bxb O0;
        if (ukcVar instanceof llc) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(ukcVar.user_id));
            return b2 != null ? z ? new SpannableStringBuilder(x6()).append((CharSequence) " ").append((CharSequence) faf.r(b2)) : faf.r(b2) : "";
        }
        if (ukcVar instanceof jlc) {
            bxb O02 = mk7.w1(i).O0(Long.valueOf(ukcVar.chat_id));
            if (O02 == null) {
                return "";
            }
            if (z) {
                return new SpannableStringBuilder(qe2.V(O02) ? G() : w2()).append((CharSequence) " ").append((CharSequence) O02.title);
            }
            return O02.title;
        }
        if (!(ukcVar instanceof hlc) || (O0 = mk7.w1(i).O0(Long.valueOf(ukcVar.channel_id))) == null) {
            return "";
        }
        if (z) {
            return new SpannableStringBuilder(qe2.V(O0) ? G() : w2()).append((CharSequence) " ").append((CharSequence) O0.title);
        }
        return O0.title;
    }

    public static double K0(TLRPC.Document document) {
        if (document == null) {
            return 0.0d;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = document.attributes.get(i);
            if (u0cVar instanceof b1c) {
                return u0cVar.duration;
            }
            if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                return u0cVar.duration;
            }
        }
        return 0.0d;
    }

    public static TLRPC.VideoSize K1(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return document.video_thumbs.get(i);
                }
            }
        }
        return null;
    }

    public static boolean K2(TLRPC.Message message) {
        if (message == null || !message.transcribed || TextUtils.isEmpty(message.message)) {
            return false;
        }
        return f5(message) || w4(message);
    }

    public static boolean K5(g8c g8cVar, g8c g8cVar2) {
        if (g8cVar == null) {
            if (g8cVar2 == null) {
                return true;
            }
        } else if (g8cVar2 != null) {
            return ((g8cVar instanceof m8c) && (g8cVar2 instanceof m8c)) ? g8cVar.chat_id == g8cVar2.chat_id : ((g8cVar instanceof i8c) && (g8cVar2 instanceof i8c)) ? g8cVar.channel_id == g8cVar2.channel_id : ((g8cVar instanceof q8c) && (g8cVar2 instanceof q8c)) ? g8cVar.user_id == g8cVar2.user_id : (g8cVar instanceof p8c) && (g8cVar2 instanceof p8c);
        }
        return false;
    }

    public static boolean L5(ukc ukcVar, ukc ukcVar2) {
        if (ukcVar == null) {
            if (ukcVar2 == null) {
                return true;
            }
        } else if (ukcVar2 != null) {
            return ((ukcVar instanceof jlc) && (ukcVar2 instanceof jlc)) ? ukcVar.chat_id == ukcVar2.chat_id : ((ukcVar instanceof hlc) && (ukcVar2 instanceof hlc)) ? ukcVar.channel_id == ukcVar2.channel_id : (ukcVar instanceof llc) && (ukcVar2 instanceof llc) && ukcVar.user_id == ukcVar2.user_id;
        }
        return false;
    }

    public static SpannableStringBuilder M(boolean z) {
        String str;
        int i;
        if (z) {
            str = "✅";
            i = R.drawable.iv_checkbox_on;
        } else {
            str = "☑️";
            i = R.drawable.iv_checkbox_off;
        }
        return j6(i, str);
    }

    public static int M1(int i, TLRPC.Message message) {
        ib9 d;
        if (message == null) {
            return 0;
        }
        if ((message.flags & TLObject.FLAG_30) != 0) {
            return message.quick_reply_shortcut_id;
        }
        h9c h9cVar = message.quick_reply_shortcut;
        if (h9cVar instanceof j9c) {
            return ((j9c) h9cVar).shortcut_id;
        }
        String O1 = O1(message);
        if (O1 == null || (d = jb9.f(i).d(O1)) == null) {
            return 0;
        }
        return d.a;
    }

    public static boolean N(CharSequence charSequence) {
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

    public static TLRPC.VideoSize N0(TLRPC.Document document) {
        if (document == null || document.video_thumbs.isEmpty()) {
            return null;
        }
        return document.video_thumbs.get(0);
    }

    public static int N1(TLRPC.Message message) {
        if (message == null) {
            return 0;
        }
        if ((message.flags & TLObject.FLAG_30) != 0) {
            return message.quick_reply_shortcut_id;
        }
        h9c h9cVar = message.quick_reply_shortcut;
        if (h9cVar instanceof j9c) {
            return ((j9c) h9cVar).shortcut_id;
        }
        return 0;
    }

    public static TLRPC.TL_textWithEntities N5(TLRPC.TL_textWithEntities tL_textWithEntities) {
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

    public static TLRPC.Document O0(d5d d5dVar, long j) {
        if (d5dVar.cached_page == null) {
            return null;
        }
        TLRPC.Document document = d5dVar.document;
        if (document != null && document.id == j) {
            return document;
        }
        for (int i = 0; i < d5dVar.cached_page.documents.size(); i++) {
            TLRPC.Document document2 = d5dVar.cached_page.documents.get(i);
            if (document2.id == j) {
                return document2;
            }
        }
        return null;
    }

    public static String O1(TLRPC.Message message) {
        if (message == null) {
            return null;
        }
        h9c h9cVar = message.quick_reply_shortcut;
        if (h9cVar instanceof i9c) {
            return ((i9c) h9cVar).shortcut;
        }
        return null;
    }

    public static boolean O4(dc7 dc7Var) {
        if (dc7Var == null) {
            return false;
        }
        TLRPC.Message message = dc7Var.k;
        return (message instanceof TLRPC.TL_messageService) && (((TLRPC.TL_messageService) message).action instanceof zec);
    }

    public static void O5(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
                if (!(uRLSpan instanceof ht4)) {
                    spannable.removeSpan(uRLSpan);
                }
            }
        }
    }

    public static boolean P4(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        n1(document);
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = document.attributes.get(i);
            if (u0cVar instanceof w0c) {
                oac oacVar = u0cVar.stickerset;
                if ((oacVar instanceof wac) && oacVar.id == 1269403972611866647L) {
                    return true;
                }
                return ((w0c) u0cVar).text_color;
            }
        }
        return false;
    }

    public static Spannable Q5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z) {
        return R5(charSequence, arrayList, fontMetricsInt, z, 1.2f, 0);
    }

    public static boolean R4(dc7 dc7Var) {
        TLRPC.Message message;
        if (dc7Var == null || (message = dc7Var.k) == null) {
            return false;
        }
        aec aecVar = message.action;
        return (aecVar instanceof qhc) || (aecVar instanceof rhc);
    }

    public static Spannable R5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z, float f, int i) {
        lz3 lz3Var;
        lz3 lz3Var2;
        lz3 lz3Var3 = null;
        if (charSequence == null) {
            return null;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
        if (arrayList != null) {
            int i2 = (apa.o() >= 2 ? 100 : 50) - i;
            lz3[] lz3VarArr = (lz3[]) spannableString.getSpans(0, spannableString.length(), lz3.class);
            int i3 = 0;
            while (i3 < arrayList.size() && i2 > 0) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i3);
                if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                    int i4 = 0;
                    while (i4 < lz3VarArr.length) {
                        lz3 lz3Var4 = lz3VarArr[i4];
                        if (lz3Var4 != null) {
                            int spanStart = spannableString.getSpanStart(lz3Var4);
                            int spanEnd = spannableString.getSpanEnd(lz3Var4);
                            int i5 = tL_messageEntityCustomEmoji.offset;
                            lz3Var2 = lz3Var3;
                            if (nm.D1(i5, tL_messageEntityCustomEmoji.length + i5, spanStart, spanEnd)) {
                                spannableString.removeSpan(lz3Var4);
                                lz3VarArr[i4] = lz3Var2;
                            }
                        } else {
                            lz3Var2 = lz3Var3;
                        }
                        i4++;
                        lz3Var3 = lz3Var2;
                    }
                    lz3Var = lz3Var3;
                    if (messageEntity.offset + messageEntity.length <= spannableString.length()) {
                        int i6 = messageEntity.offset;
                        nn[] nnVarArr = (nn[]) spannableString.getSpans(i6, messageEntity.length + i6, nn.class);
                        if (nnVarArr != null && nnVarArr.length > 0) {
                            for (nn nnVar : nnVarArr) {
                                spannableString.removeSpan(nnVar);
                            }
                        }
                        nn nnVar2 = tL_messageEntityCustomEmoji.document != null ? new nn(tL_messageEntityCustomEmoji.document, f, fontMetricsInt) : new nn(tL_messageEntityCustomEmoji.document_id, f, fontMetricsInt);
                        nnVar2.top = z;
                        int i7 = messageEntity.offset;
                        spannableString.setSpan(nnVar2, i7, messageEntity.length + i7, 33);
                        i2--;
                    }
                } else {
                    lz3Var = lz3Var3;
                }
                i3++;
                lz3Var3 = lz3Var;
            }
        }
        return spannableString;
    }

    public static void S(Spanned spanned, ArrayList arrayList) {
        String str;
        int i;
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        xb9[] xb9VarArr = (xb9[]) spanned.getSpans(0, spanned.length(), xb9.class);
        int i2 = 0;
        while (true) {
            if (i2 >= xb9VarArr.length) {
                break;
            }
            xb9 xb9Var = xb9VarArr[i2];
            xb9Var.a.b = false;
            int spanStart = spanned.getSpanStart(xb9Var);
            int spanEnd = spanned.getSpanEnd(xb9VarArr[i2]);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (xb9VarArr[i2].a.e ? 16 : 1)));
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
        dm2[] dm2VarArr = (dm2[]) spanned.getSpans(0, spanned.length(), dm2.class);
        for (int i3 = 0; i3 < dm2VarArr.length; i3++) {
            int spanStart2 = spanned.getSpanStart(dm2VarArr[i3]);
            int spanEnd2 = spanned.getSpanEnd(dm2VarArr[i3]);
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
                if ((intValue4 & 8) == 0 || i5 >= dm2VarArr.length) {
                    str = null;
                } else {
                    str = dm2VarArr[i5].a;
                    i5++;
                }
                int i10 = i5;
                arrayList.add(new bc7(i6, i9, i4 > 0, i7 > 0, z, str));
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
            arrayList.add(new bc7(i6, spanned.length(), i4 > 0, i7 > 0, z, null));
        }
    }

    public static boolean S3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof a1c) && u0cVar.mask) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int T(int i) {
        return t3(i) ? i & (-1879048193) : i;
    }

    public static boolean T2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            if (document.attributes.get(i) instanceof w0c) {
                return true;
            }
        }
        return false;
    }

    public static CharSequence T5(CharSequence charSequence, String str, TLObject tLObject) {
        CharSequence charSequence2;
        String str2;
        String str3;
        TLObject tLObject2;
        int indexOf = TextUtils.indexOf(charSequence, str);
        if (indexOf < 0) {
            return charSequence;
        }
        TLObject tLObject3 = null;
        if (tLObject instanceof k2d) {
            k2d k2dVar = (k2d) tLObject;
            charSequence2 = faf.r(k2dVar).replace('\n', ' ');
            str2 = String.valueOf(k2dVar.id);
        } else if (tLObject instanceof bxb) {
            bxb bxbVar = (bxb) tLObject;
            charSequence2 = bxbVar.title.replace('\n', ' ');
            str2 = String.valueOf(-bxbVar.id);
        } else if (tLObject instanceof j3c) {
            charSequence2 = ((j3c) tLObject).title.replace('\n', ' ');
            str2 = "game";
        } else {
            if (tLObject instanceof o2c) {
                o2c o2cVar = (o2c) tLObject;
                charSequence2 = o2cVar.link.replace('\n', ' ');
                str3 = "invite";
                tLObject2 = o2cVar;
            } else if (tLObject instanceof TLRPC.ForumTopic) {
                charSequence2 = lt4.j((TLRPC.ForumTopic) tLObject, null, null);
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
        a7f a7fVar = new a7f(str2);
        a7fVar.c = tLObject3;
        spannableStringBuilder.setSpan(a7fVar, indexOf, charSequence2.length() + indexOf, 33);
        return spannableStringBuilder;
    }

    public static boolean U3(TLRPC.Message message, boolean z) {
        if (message == null || s1(message) == null || (s1(message) instanceof TLRPC.TL_messageMediaEmpty)) {
            return true;
        }
        return z && (s1(message) instanceof TLRPC.TL_messageMediaWebPage);
    }

    public static String V(TLRPC.Document document) {
        return W(document, "😀", null);
    }

    public static b1c V1(TLRPC.Document document) {
        if (document != null && document.attributes != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof b1c) && u0cVar.round_message) {
                    return (b1c) u0cVar;
                }
            }
        }
        return null;
    }

    public static String W(TLRPC.Document document, String str, Integer num) {
        if (document != null) {
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof w0c) || (u0cVar instanceof a1c)) {
                    if (num != null) {
                        TLRPC.TL_messages_stickerSet o0 = zz6.e0(num.intValue()).o0(u0cVar.stickerset, true);
                        StringBuilder sb = new StringBuilder("");
                        if (o0 != null && o0.packs != null) {
                            for (int i2 = 0; i2 < o0.packs.size(); i2++) {
                                iuc iucVar = o0.packs.get(i2);
                                if (iucVar.documents.contains(Long.valueOf(document.id))) {
                                    sb.append(iucVar.emoticon);
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(sb)) {
                            return sb.toString();
                        }
                    }
                    return u0cVar.alt;
                }
            }
        }
        return str;
    }

    public static boolean W2(TLRPC.Document document, boolean z) {
        if (document != null && (("application/x-tgsticker".equals(document.mime_type) && !document.thumbs.isEmpty()) || "application/x-tgsdice".equals(document.mime_type))) {
            if (z) {
                return true;
            }
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                u0c u0cVar = document.attributes.get(i);
                if (u0cVar instanceof a1c) {
                    return u0cVar.stickerset instanceof yac;
                }
                if (u0cVar instanceof w0c) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int[] W5(TLRPC.Message message) {
        int i;
        int i2;
        ArrayList<qvc> arrayList = message.transcription_timestamps;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        String str = message.message;
        int length = str.length();
        while (length > 0 && Character.isWhitespace(str.charAt(length - 1))) {
            length--;
        }
        int size = arrayList.size() << 2;
        int[] iArr = new int[size];
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            qvc qvcVar = arrayList.get(i6);
            if (qvcVar != null && (i = qvcVar.offset) >= 0 && (i2 = qvcVar.time_ms) >= i3 && i2 >= 0) {
                while (i < length && Character.isWhitespace(str.charAt(i))) {
                    i++;
                }
                if (i > i4 && i < length) {
                    if (i5 > 0) {
                        int i7 = i;
                        while (i7 > i4 + 1 && Character.isWhitespace(str.charAt(i7 - 1))) {
                            i7--;
                        }
                        iArr[i5 - 3] = i7;
                        iArr[i5 - 1] = qvcVar.time_ms;
                    }
                    iArr[i5] = i;
                    iArr[i5 + 1] = length;
                    int i8 = i5 + 3;
                    int i9 = qvcVar.time_ms;
                    iArr[i5 + 2] = i9;
                    i5 += 4;
                    iArr[i8] = i9 + 600;
                    i3 = i9;
                    i4 = i;
                }
            }
        }
        if (i5 == 0) {
            return null;
        }
        return i5 == size ? iArr : Arrays.copyOf(iArr, i5);
    }

    public static TLRPC.Photo X(qoc qocVar, ArrayList arrayList) {
        if (arrayList != null && qocVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                    ArrayList<TLRPC.Photo> arrayList2 = qocVar.photos;
                    long j = ((TL_iv.pageBlockPhoto) pageBlock).photo_id;
                    Typeface typeface = nm.a;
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
                    return X(qocVar, ((TL_iv.pageBlockCollage) pageBlock).items);
                }
                if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    return X(qocVar, ((TL_iv.pageBlockSlideshow) pageBlock).items);
                }
            }
        }
        return null;
    }

    public static String X0(TLRPC.Message message) {
        TLRPC.PhotoSize y;
        if (s1(message) instanceof TLRPC.TL_messageMediaDocument) {
            return pg4.t(null, J0(message));
        }
        if (!(s1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
            return (!(s1(message) instanceof TLRPC.TL_messageMediaWebPage) || s1(message).webpage == null) ? "" : pg4.t(null, s1(message).webpage.document);
        }
        ArrayList<TLRPC.PhotoSize> arrayList = s1(message).photo.sizes;
        return (arrayList.size() <= 0 || (y = pg4.y(arrayList, nm.b1(false), false, null, false)) == null) ? "" : pg4.t(null, y);
    }

    public static boolean X2(TLRPC.Message message) {
        boolean B = gj3.B(message.dialog_id);
        if ((!B || message.stickerVerified == 1) && s1(message) != null) {
            if (W2(s1(message).document, !B || message.out)) {
                return true;
            }
        }
        return false;
    }

    public static boolean X3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeAudio) {
                    return !r2.voice;
                }
            }
            if (!TextUtils.isEmpty(document.mime_type)) {
                String lowerCase = document.mime_type.toLowerCase();
                if (lowerCase.equals("audio/flac") || lowerCase.equals("audio/ogg") || lowerCase.equals("audio/opus") || lowerCase.equals("audio/x-opus+ogg") || (lowerCase.equals("application/octet-stream") && pg4.D(document).endsWith(".opus"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TLRPC.PollAnswer Y(dc7 dc7Var, byte[] bArr) {
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        gmc gmcVar;
        TLRPC.MessageMedia r1 = r1(dc7Var);
        if ((r1 instanceof TLRPC.TL_messageMediaPoll) && (gmcVar = (tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1).poll) != null && gmcVar.answers != null) {
            for (int i = 0; i < tL_messageMediaPoll.poll.answers.size(); i++) {
                TLRPC.PollAnswer pollAnswer = tL_messageMediaPoll.poll.answers.get(i);
                if (Arrays.equals(pollAnswer.option, bArr)) {
                    return pollAnswer;
                }
            }
        }
        return null;
    }

    public static String Y0(TLRPC.MessageMedia messageMedia) {
        d5d d5dVar;
        TLRPC.PhotoSize y;
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            return pg4.t(null, messageMedia.document);
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
            return (!(messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (d5dVar = messageMedia.webpage) == null) ? "" : pg4.t(null, d5dVar.document);
        }
        ArrayList<TLRPC.PhotoSize> arrayList = messageMedia.photo.sizes;
        return (arrayList.size() <= 0 || (y = pg4.y(arrayList, nm.b1(false), false, null, false)) == null) ? "" : pg4.t(null, y);
    }

    public static long Y1(long j, TLRPC.Message message) {
        ukc ukcVar;
        ukc ukcVar2 = message.saved_peer_id;
        if (ukcVar2 != null) {
            long j2 = ukcVar2.chat_id;
            if (j2 == 0) {
                j2 = ukcVar2.channel_id;
                if (j2 == 0) {
                    return ukcVar2.user_id;
                }
            }
            return -j2;
        }
        if (message.from_id.user_id != j) {
            return 0L;
        }
        zhc zhcVar = message.fwd_from;
        if (zhcVar != null && (ukcVar = zhcVar.saved_from_peer) != null) {
            return gj3.n(ukcVar);
        }
        if ((zhcVar == null || zhcVar.from_id == null) && zhcVar != null) {
            return 2666000L;
        }
        return j;
    }

    public static boolean Y3(TLRPC.Message message) {
        return s1(message) instanceof TLRPC.TL_messageMediaWebPage ? X3(s1(message).webpage.document) : s1(message) != null && X3(s1(message).document);
    }

    public static boolean Y4(TLRPC.Document document) {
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
                    if (apa.x0 && !z2 && "video/x-matroska".equals(document.mime_type)) {
                        z2 = true;
                    }
                    if (!z2 || z) {
                        break;
                    }
                    return true;
                }
                u0c u0cVar = document.attributes.get(i);
                if (u0cVar instanceof b1c) {
                    if (u0cVar.round_message) {
                        break;
                    }
                    i2 = u0cVar.w;
                    i3 = u0cVar.h;
                    z2 = true;
                } else if (u0cVar instanceof v0c) {
                    z = true;
                } else if (u0cVar instanceof x0c) {
                    str = u0cVar.file_name;
                }
                i++;
            }
        }
        return false;
    }

    public static int Z(int i, String str, String str2) {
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

    public static boolean Z2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = document.attributes.get(i);
            if ((u0cVar instanceof a1c) || (u0cVar instanceof w0c)) {
                return true;
            }
        }
        return false;
    }

    public static boolean Z4(TLRPC.Message message) {
        qoc qocVar;
        if (message != null && (qocVar = message.rich_message) != null) {
            return Y4(b0(qocVar, TL_iv.pageBlockGroup.unwrap(qocVar.blocks)));
        }
        if (s1(message) == null || !b5(s1(message).document)) {
            return s1(message) instanceof TLRPC.TL_messageMediaWebPage ? Y4(s1(message).webpage.document) : s1(message) != null && Y4(s1(message).document);
        }
        return false;
    }

    public static void a(Spannable spannable, ArrayList arrayList, boolean z) {
        b(spannable, arrayList, z, false, false, false, 0);
    }

    public static gvc a0(int i, dc7 dc7Var) {
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        hvc hvcVar;
        TLRPC.MessageMedia r1 = r1(dc7Var);
        if ((r1 instanceof TLRPC.TL_messageMediaToDo) && (hvcVar = (tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) r1).todo) != null && hvcVar.list != null) {
            for (int i2 = 0; i2 < tL_messageMediaToDo.todo.list.size(); i2++) {
                gvc gvcVar = tL_messageMediaToDo.todo.list.get(i2);
                if (gvcVar.id == i) {
                    return gvcVar;
                }
            }
        }
        return null;
    }

    public static boolean a3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockTable) || (pageBlock instanceof TL_iv.pageBlockMath) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow);
    }

    public static boolean a4(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                u0c u0cVar = document.attributes.get(i3);
                if (u0cVar instanceof v0c) {
                    z = true;
                } else if (u0cVar instanceof b1c) {
                    i = u0cVar.w;
                    i2 = u0cVar.h;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x01bc, code lost:
    
        if (r14.contains("domain=telegrampassport") == false) goto L146;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b(CharSequence charSequence, ArrayList arrayList, boolean z, boolean z2, boolean z4, boolean z5, int i) {
        int i2;
        CharSequence charSequence2;
        Spannable spannable;
        byte b;
        int i3;
        String str;
        int i4;
        boolean z6;
        int i5;
        int i6;
        String str2;
        int i7;
        if (!(charSequence instanceof Spannable)) {
            return false;
        }
        CharSequence a = ht4.a(charSequence, false);
        Spannable spannable2 = (Spannable) a;
        URLSpan[] uRLSpanArr = (URLSpan[]) spannable2.getSpans(0, a.length(), URLSpan.class);
        boolean z7 = uRLSpanArr != null && uRLSpanArr.length > 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            byte b2 = z4 ? (byte) 2 : z ? (byte) 1 : (byte) 0;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(arrayList);
            Collections.sort(arrayList3, new wf6((byte) 16));
            int size = arrayList3.size();
            int i8 = 0;
            while (i8 < size) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList3.get(i8);
                if (messageEntity.length > 0 && (i6 = messageEntity.offset) >= 0 && i6 < a.length()) {
                    if (messageEntity.offset + messageEntity.length > a.length()) {
                        messageEntity.length = a.length() - messageEntity.offset;
                    }
                    if ((!z5 || (messageEntity instanceof TLRPC.TL_messageEntityBold) || (messageEntity instanceof TLRPC.TL_messageEntityItalic) || (messageEntity instanceof TLRPC.TL_messageEntityStrike) || (messageEntity instanceof TLRPC.TL_messageEntityUnderline) || (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) || (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) || (messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityPre) || (messageEntity instanceof TLRPC.TL_messageEntityMentionName) || (messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) || (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) || (messageEntity instanceof TLRPC.TL_messageEntityDiffInsert) || (messageEntity instanceof TLRPC.TL_messageEntityDiffReplace) || (messageEntity instanceof TLRPC.TL_messageEntityDiffDelete)) && uRLSpanArr != null && uRLSpanArr.length > 0) {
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
                        oke okeVar = new oke();
                        int i11 = messageEntity.offset;
                        okeVar.b = i11;
                        okeVar.c = i11 + messageEntity.length;
                        if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                            okeVar.a = 256;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                            okeVar.a = 8;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityDiffDelete) {
                            okeVar.a = TLObject.FLAG_13;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                            okeVar.a = 16;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                            okeVar.a = 1;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                            okeVar.a = 2;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            okeVar.a = 4;
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityDiffInsert) {
                            okeVar.a = TLObject.FLAG_12;
                        } else {
                            if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                                if (z2) {
                                    okeVar.a = 64;
                                    okeVar.d = messageEntity;
                                }
                            } else if (messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                if (z2) {
                                    okeVar.a = 64;
                                    okeVar.d = messageEntity;
                                }
                            } else if (!z5 || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate)) {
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
                                    okeVar.a = 128;
                                    okeVar.d = messageEntity;
                                    if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                        okeVar.a = 1152;
                                    }
                                }
                            }
                            i8++;
                            size = i5;
                        }
                        int size2 = arrayList2.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            oke okeVar2 = (oke) arrayList2.get(i12);
                            if ((okeVar2.a & 256) == 0 || okeVar.b < okeVar2.b || okeVar.c > okeVar2.c) {
                                int i13 = okeVar.b;
                                int i14 = okeVar2.b;
                                if (i13 > i14) {
                                    int i15 = okeVar2.c;
                                    if (i13 < i15) {
                                        if (okeVar.c < i15) {
                                            oke okeVar3 = new oke(okeVar);
                                            okeVar3.c(okeVar2);
                                            arrayList2.add(i12 + 1, okeVar3);
                                            oke okeVar4 = new oke(okeVar2);
                                            okeVar4.b = okeVar.c;
                                            i12 += 2;
                                            size2 += 2;
                                            arrayList2.add(i12, okeVar4);
                                        } else {
                                            oke okeVar5 = new oke(okeVar);
                                            okeVar5.c(okeVar2);
                                            okeVar5.c = okeVar2.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, okeVar5);
                                        }
                                        int i16 = okeVar.b;
                                        okeVar.b = okeVar2.c;
                                        okeVar2.c = i16;
                                    }
                                } else {
                                    int i17 = okeVar.c;
                                    if (i14 < i17) {
                                        i7 = size;
                                        int i18 = okeVar2.c;
                                        if (i17 == i18) {
                                            okeVar2.c(okeVar);
                                        } else if (i17 < i18) {
                                            oke okeVar6 = new oke(okeVar2);
                                            okeVar6.c(okeVar);
                                            okeVar6.c = okeVar.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, okeVar6);
                                            okeVar2.b = okeVar.c;
                                        } else {
                                            oke okeVar7 = new oke(okeVar);
                                            okeVar7.b = okeVar2.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, okeVar7);
                                            okeVar2.c(okeVar);
                                        }
                                        okeVar.c = i14;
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
                        if (okeVar.b < okeVar.c) {
                            arrayList2.add(okeVar);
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
                oke okeVar8 = (oke) arrayList2.get(i19);
                int i22 = okeVar8.b;
                if (i22 >= 0 && i22 < (i3 = okeVar8.c) && i3 <= a.length() && (i != 1 || (okeVar8.d instanceof TLRPC.TL_messageEntityHashtag))) {
                    TLRPC.MessageEntity messageEntity2 = okeVar8.d;
                    if (messageEntity2 != null) {
                        int i23 = messageEntity2.offset;
                        str = TextUtils.substring(a, i23, messageEntity2.length + i23);
                    } else {
                        str = null;
                    }
                    TLRPC.MessageEntity messageEntity3 = okeVar8.d;
                    if (!(messageEntity3 instanceof TLRPC.TL_messageEntityBotCommand)) {
                        if ((messageEntity3 instanceof TLRPC.TL_messageEntityHashtag) || (messageEntity3 instanceof TLRPC.TL_messageEntityMention)) {
                            charSequence2 = a;
                            spannable = spannable2;
                            b = b2;
                            i4 = ex7.Y3;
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
                                        boolean z8 = hx0.U0;
                                        str = (hx0.n(Uri.parse(str)) ? "tonsite://" : "http://").concat(str);
                                    }
                                    String replaceAll = str.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                                    if (f21.l(replaceAll)) {
                                        spannable = spannable2;
                                        b = b2;
                                        z7 = true;
                                        i19++;
                                        spannable2 = spannable;
                                        b2 = b;
                                        a = charSequence2;
                                    } else {
                                        spannable2.setSpan(new x6f(replaceAll, okeVar8), okeVar8.b, okeVar8.c, 33);
                                        spannable = spannable2;
                                        b = b2;
                                        z6 = false;
                                        z7 = true;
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
                                    spannable2.setSpan(new ht4(str, okeVar8, (TLRPC.TL_messageEntityFormattedDate) okeVar8.d), okeVar8.b, okeVar8.c, 33);
                                    spannable = spannable2;
                                    b = b2;
                                    z6 = false;
                                }
                                spannable = spannable2;
                                b = b2;
                                i19++;
                                spannable2 = spannable;
                                b2 = b;
                                a = charSequence2;
                            } else {
                                if (messageEntity3 instanceof TLRPC.TL_messageEntityTonAddress) {
                                    spannable2.setSpan(new z6f(h50.i("tonaddress:", str), okeVar8), okeVar8.b, okeVar8.c, 33);
                                } else if (messageEntity3 instanceof TLRPC.TL_messageEntityBankCard) {
                                    spannable2.setSpan(new z6f(h50.i("card:", str), okeVar8), okeVar8.b, okeVar8.c, 33);
                                } else if (messageEntity3 instanceof TLRPC.TL_messageEntityPhone) {
                                    String i24 = kh8.i(str, false);
                                    if (str.startsWith("+")) {
                                        i24 = h50.i("+", i24);
                                    }
                                    spannable2.setSpan(new z6f(h50.i("tel:", i24), okeVar8), okeVar8.b, okeVar8.c, 33);
                                } else {
                                    if (messageEntity3 instanceof TLRPC.TL_messageEntityTextUrl) {
                                        if (i20 < 250) {
                                            i20++;
                                            String str3 = messageEntity3.url;
                                            if (str3 != null) {
                                                str3 = str3.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                                            }
                                            if (!f21.l(str3)) {
                                                spannable2.setSpan(new b7f(str3, okeVar8), okeVar8.b, okeVar8.c, 33);
                                            }
                                        }
                                        spannable = spannable2;
                                        b = b2;
                                        i19++;
                                        spannable2 = spannable;
                                        b2 = b;
                                        a = charSequence2;
                                    } else if (messageEntity3 instanceof TLRPC.TL_messageEntityMentionName) {
                                        spannable2.setSpan(new c7f(String.valueOf(((TLRPC.TL_messageEntityMentionName) okeVar8.d).user_id), b2, okeVar8), okeVar8.b, okeVar8.c, 33);
                                    } else if (messageEntity3 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                        spannable2.setSpan(new c7f(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) okeVar8.d).user_id.user_id), b2, okeVar8), okeVar8.b, okeVar8.c, 33);
                                    } else if ((okeVar8.a & 4) != 0) {
                                        Spannable spannable3 = spannable2;
                                        byte b3 = b2;
                                        spannable = spannable3;
                                        b = b3;
                                        spannable.setSpan(new y6f(spannable3, okeVar8.b, okeVar8.c, b3, okeVar8), okeVar8.b, okeVar8.c, 33);
                                        z6 = false;
                                    } else {
                                        spannable = spannable2;
                                        b = b2;
                                        spannable.setSpan(new pke(okeVar8, 0), okeVar8.b, okeVar8.c, 33);
                                        z6 = true;
                                    }
                                    spannable = spannable2;
                                    b = b2;
                                    z6 = false;
                                }
                                spannable = spannable2;
                                b = b2;
                                z6 = false;
                                z7 = true;
                            }
                        } else if (i20 < 250) {
                            i20++;
                            spannable2.setSpan(new b7f(h50.i("mailto:", str), okeVar8), okeVar8.b, okeVar8.c, 33);
                            charSequence2 = a;
                            spannable = spannable2;
                            b = b2;
                            z6 = false;
                        }
                        if (i20 < i4) {
                            i20++;
                            spannable.setSpan(new z6f(str, okeVar8), okeVar8.b, okeVar8.c, 33);
                            z6 = false;
                        } else {
                            i19++;
                            spannable2 = spannable;
                            b2 = b;
                            a = charSequence2;
                        }
                    } else if (i20 < 250) {
                        i20++;
                        spannable2.setSpan(new w6f(str, b2, okeVar8), okeVar8.b, okeVar8.c, 33);
                        charSequence2 = a;
                        spannable = spannable2;
                        b = b2;
                        z6 = false;
                    }
                    if (!z6 && (okeVar8.a & 256) != 0 && i21 < 100) {
                        i21++;
                        spannable.setSpan(new pke(okeVar8, 0), okeVar8.b, okeVar8.c, 33);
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
                        yb9.d(spannable4, i27, messageEntity4.length + i27, messageEntity4.collapsed);
                    } else if (messageEntity4 instanceof TLRPC.TL_messageEntityPre) {
                        if (i25 < 50) {
                            i25++;
                            int i28 = messageEntity4.offset;
                            int i29 = messageEntity4.length + i28;
                            spannable4.setSpan(new dm2(messageEntity4.language, spannable4.subSequence(i28, i29).toString(), true), i28, i29, 33);
                        }
                    } else if (messageEntity4 instanceof TLRPC.TL_messageEntityDiffReplace) {
                        int i30 = messageEntity4.offset;
                        spannable4.setSpan(new uza(), i30, messageEntity4.length + i30, 33);
                    }
                }
            }
        }
        return z7;
    }

    public static TLRPC.Document b0(qoc qocVar, ArrayList arrayList) {
        if (arrayList != null && qocVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return nm.a0(((TL_iv.pageBlockVideo) pageBlock).video_id, qocVar.documents);
                }
                if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    return b0(qocVar, ((TL_iv.pageBlockCollage) pageBlock).items);
                }
                if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    return b0(qocVar, ((TL_iv.pageBlockSlideshow) pageBlock).items);
                }
            }
        }
        return null;
    }

    public static boolean b5(TLRPC.Document document) {
        return document != null && c5(document);
    }

    public static void c0(ArrayList arrayList, long j) {
        if (arrayList == null || arrayList.isEmpty() || j == 0) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            if (message instanceof TLRPC.TL_messageEmpty) {
                hlc hlcVar = new hlc();
                message.peer_id = hlcVar;
                hlcVar.channel_id = j;
            }
        }
    }

    public static boolean c5(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof a1c) || (u0cVar instanceof w0c)) {
                    return "video/webm".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    public static void c6(int i, TLRPC.Message message) {
        message.unread = (i & 1) == 0;
        message.media_unread = (i & 2) == 0;
    }

    public static void d(CharSequence charSequence, boolean z) {
        e(z, charSequence, true, false, false);
    }

    public static void d0(TL_iv.PageBlock pageBlock, int i, SpannableStringBuilder spannableStringBuilder, qoc qocVar) {
        if ((pageBlock instanceof TL_iv.pageBlockTitle) || (pageBlock instanceof TL_iv.pageBlockHeader) || (pageBlock instanceof TL_iv.pageBlockSubheader) || (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote)) {
            g0(pageBlock.text, i, spannableStringBuilder, 1);
            return;
        }
        int i2 = 0;
        if ((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockFooter) || (pageBlock instanceof TL_iv.pageBlockKicker)) {
            g0(pageBlock.text, i, spannableStringBuilder, 0);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
            TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
            while (i2 < pageblockblockquoteblocks.blocks.size()) {
                if (i2 > 0) {
                    spannableStringBuilder.append("  ");
                }
                d0(pageblockblockquoteblocks.blocks.get(i2), i, spannableStringBuilder, qocVar);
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
            g0(((TL_iv.pageBlockDetails) pageBlock).title, i, spannableStringBuilder, 0);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockAuthorDate) {
            g0(((TL_iv.pageBlockAuthorDate) pageBlock).author, i, spannableStringBuilder, 0);
            return;
        }
        TLRPC.Document document = null;
        if (pageBlock instanceof TL_iv.pageBlockMath) {
            spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_formula, "fx")).append(" ").append((CharSequence) fj6.M0(2131754859, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockMap) {
            spannableStringBuilder.append((CharSequence) fj6.M0(2131748296, null));
            yjc yjcVar = pageBlock.caption;
            if (yjcVar == null || (yjcVar.text instanceof TL_iv.textEmpty)) {
                return;
            }
            spannableStringBuilder.append("  ");
            g0(pageBlock.caption.text, i, spannableStringBuilder, 0);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
            g0(pageBlock.text, i, spannableStringBuilder, 4);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockList) {
            TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
            for (int i3 = 0; i3 < pageblocklist.items.size(); i3++) {
                if (i3 > 0) {
                    spannableStringBuilder.append("  ");
                }
                zjc zjcVar = pageblocklist.items.get(i3);
                if (zjcVar instanceof ckc) {
                    ckc ckcVar = (ckc) zjcVar;
                    if (ckcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(ckcVar.checked)).append(" ");
                    } else {
                        spannableStringBuilder.append("• ");
                    }
                    g0(ckcVar.text, i, spannableStringBuilder, 0);
                } else if (zjcVar instanceof akc) {
                    akc akcVar = (akc) zjcVar;
                    if (akcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(akcVar.checked)).append(" ");
                    } else {
                        spannableStringBuilder.append("• ");
                    }
                    for (int i4 = 0; i4 < akcVar.blocks.size(); i4++) {
                        if (i4 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        d0(akcVar.blocks.get(i4), i, spannableStringBuilder, qocVar);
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
                ekc ekcVar = pageblockorderedlist.items.get(i5);
                if (ekcVar instanceof gkc) {
                    gkc gkcVar = (gkc) ekcVar;
                    spannableStringBuilder.append((CharSequence) gkcVar.num);
                    spannableStringBuilder.append(". ");
                    if (gkcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(gkcVar.checked)).append(" ");
                    }
                    g0(gkcVar.text, i, spannableStringBuilder, 0);
                } else if (ekcVar instanceof fkc) {
                    fkc fkcVar = (fkc) ekcVar;
                    spannableStringBuilder.append((CharSequence) fkcVar.num);
                    spannableStringBuilder.append(". ");
                    if (fkcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(fkcVar.checked)).append(" ");
                    }
                    for (int i6 = 0; i6 < fkcVar.blocks.size(); i6++) {
                        if (i6 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        d0(fkcVar.blocks.get(i6), i, spannableStringBuilder, qocVar);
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
            spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_preview_table, "⊞")).append(" ");
            TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
            if (richText == null || (richText instanceof TL_iv.textEmpty)) {
                spannableStringBuilder.append((CharSequence) fj6.M0(2131754850, null));
                return;
            } else {
                g0(richText, i, spannableStringBuilder, 0);
                return;
            }
        }
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
            while (true) {
                if (i2 >= qocVar.documents.size()) {
                    break;
                }
                if (qocVar.documents.get(i2).id == pageblockaudio.audio_id) {
                    document = qocVar.documents.get(i2);
                    break;
                }
                i2++;
            }
            if (document != null) {
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) nm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes);
                x0c x0cVar = (x0c) nm.W(x0c.class, document.attributes);
                if (tL_documentAttributeAudio == null) {
                    if (x0cVar == null || x0cVar.file_name == null) {
                        return;
                    }
                    spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) x0cVar.file_name);
                    return;
                }
                if (!TextUtils.isEmpty(tL_documentAttributeAudio.title) && !TextUtils.isEmpty(tL_documentAttributeAudio.performer)) {
                    spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.performer).append(" – ").append((CharSequence) tL_documentAttributeAudio.title);
                    return;
                }
                if (!TextUtils.isEmpty(tL_documentAttributeAudio.title)) {
                    spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.title);
                    return;
                } else {
                    if (x0cVar == null || x0cVar.file_name == null) {
                        return;
                    }
                    spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) x0cVar.file_name);
                    return;
                }
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document a0 = nm.a0(((TL_iv.pageBlockDocument) pageBlock).document_id, qocVar.documents);
            if (a0 != null) {
                String D = pg4.D(a0);
                SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) j6(R.drawable.msg_filled_data_files, "📎")).append(" ");
                if (TextUtils.isEmpty(D)) {
                    D = fj6.M0(2131753928, null);
                }
                append.append((CharSequence) D);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockCover) {
            d0(((TL_iv.pageBlockCover) pageBlock).cover, i, spannableStringBuilder, qocVar);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            spannableStringBuilder.append((CharSequence) fj6.M0(2131753901, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            spannableStringBuilder.append((CharSequence) fj6.M0(2131753886, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            spannableStringBuilder.append((CharSequence) fj6.M0(2131754891, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            spannableStringBuilder.append((CharSequence) fj6.M0(2131754851, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
            spannableStringBuilder.append((CharSequence) fj6.M0(2131743248, null));
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
            TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
            for (int i7 = 0; i7 < pageblockbuttonrow.buttons.size(); i7++) {
                if (i7 > 0) {
                    spannableStringBuilder.append("  ");
                }
                g0(pageblockbuttonrow.buttons.get(i7).text, i, spannableStringBuilder, 0);
            }
        }
    }

    public static void e(boolean z, CharSequence charSequence, boolean z2, boolean z4, boolean z5) {
        if ((charSequence instanceof Spannable) && N(charSequence)) {
            try {
                nm.c((Spannable) charSequence, 1, z5, false);
            } catch (Exception e) {
                ug4.g(e, true);
            }
            h(z, charSequence, z2, 0, 0, z4);
        }
    }

    public static SpannableStringBuilder e0(qoc qocVar) {
        return f0(qocVar, 1024);
    }

    public static long e1(TLRPC.Message message) {
        return G1(message.from_id);
    }

    public static boolean e3(int i, dc7 dc7Var) {
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        hvc hvcVar;
        TLRPC.MessageMedia r1 = r1(dc7Var);
        if ((r1 instanceof TLRPC.TL_messageMediaToDo) && (hvcVar = (tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) r1).todo) != null && hvcVar.list != null) {
            for (int i2 = 0; i2 < tL_messageMediaToDo.completions.size(); i2++) {
                if (tL_messageMediaToDo.completions.get(i2).id == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e5(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                    return u0cVar.voice;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder f0(qoc qocVar, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (qocVar != null) {
            ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(qocVar.blocks);
            for (int i2 = 0; i2 < unwrap.size(); i2++) {
                TL_iv.PageBlock pageBlock = unwrap.get(i2);
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) "  ");
                }
                d0(pageBlock, i, spannableStringBuilder, qocVar);
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append((CharSequence) "…");
                    return spannableStringBuilder;
                }
            }
        }
        return spannableStringBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CharSequence f2(yyb yybVar) {
        String str;
        if (yybVar instanceof zyb) {
            return fj6.M0(2131754244, null);
        }
        if (!(yybVar instanceof bzb)) {
            return fj6.M0(2131747711, null);
        }
        bzb bzbVar = (bzb) yybVar;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < bzbVar.reactions.size(); i++) {
            if (i != 0) {
                spannableStringBuilder.append((CharSequence) " ");
            }
            TLRPC.Reaction reaction = bzbVar.reactions.get(i);
            if (reaction instanceof TLRPC.TL_reactionEmoji) {
                str = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            } else if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d");
                spannableStringBuilder2.setSpan(new nn(((TLRPC.TL_reactionCustomEmoji) reaction).document_id, (Paint.FontMetricsInt) null), 0, 1, 0);
                str = spannableStringBuilder2;
            } else {
                str = "";
            }
            spannableStringBuilder.append(oz3.m(str, null, false, null, 0));
        }
        return spannableStringBuilder;
    }

    public static boolean f4(TLRPC.Message message) {
        TLRPC.Photo photo;
        qoc qocVar;
        if (message != null && (qocVar = message.rich_message) != null) {
            return X(qocVar, TL_iv.pageBlockGroup.unwrap(qocVar.blocks)) != null;
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return (s1(message).webpage.photo instanceof TLRPC.TL_photo) && !(s1(message).webpage.document instanceof TLRPC.TL_document);
        }
        aec aecVar = message.action;
        return (aecVar == null || (photo = aecVar.photo) == null) ? s1(message) instanceof TLRPC.TL_messageMediaPhoto : photo instanceof TLRPC.TL_photo;
    }

    public static boolean f5(TLRPC.Message message) {
        return s1(message) instanceof TLRPC.TL_messageMediaWebPage ? e5(s1(message).webpage.document) : s1(message) != null && e5(s1(message).document);
    }

    public static void g(int i, iic iicVar, int i2, long j, boolean z) {
        lic licVar = null;
        TLRPC.ReactionCount reactionCount = null;
        for (int i3 = 0; i3 < iicVar.results.size(); i3++) {
            if (iicVar.results.get(i3).reaction instanceof TLRPC.TL_reactionPaid) {
                reactionCount = iicVar.results.get(i3);
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 >= iicVar.top_reactors.size()) {
                break;
            }
            if (iicVar.top_reactors.get(i4).my) {
                licVar = iicVar.top_reactors.get(i4);
                break;
            }
            i4++;
        }
        if (reactionCount == null && i2 > 0) {
            reactionCount = new TLRPC.TL_reactionCount();
            reactionCount.reaction = new TLRPC.TL_reactionPaid();
            iicVar.results.add(0, reactionCount);
        }
        if (reactionCount != null) {
            reactionCount.chosen = z;
            int max = Math.max(0, reactionCount.count + i2);
            reactionCount.count = max;
            if (max <= 0) {
                iicVar.results.remove(reactionCount);
            }
        }
        if (licVar == null && i2 > 0) {
            licVar = new mic();
            licVar.my = true;
            iicVar.top_reactors.add(licVar);
        }
        if (licVar != null) {
            licVar.count = Math.max(0, licVar.count + i2);
            licVar.anonymous = j == 2666000;
            if (j == 0 || j == 2666000) {
                licVar.peer_id = mk7.w1(i).C1(t9f.h(i).e());
            } else {
                licVar.peer_id = mk7.w1(i).C1(j);
            }
            if (licVar.count <= 0) {
                iicVar.top_reactors.remove(licVar);
            }
        }
    }

    public static void g0(TL_iv.RichText richText, int i, SpannableStringBuilder spannableStringBuilder, int i2) {
        if (richText != null) {
            int length = spannableStringBuilder.length();
            if (richText instanceof TL_iv.textPlain) {
                spannableStringBuilder.append((CharSequence) ((TL_iv.textPlain) richText).text);
            } else if (richText instanceof TL_iv.textButton) {
                g0(richText.text, i, spannableStringBuilder, i2);
            } else if (richText instanceof TL_iv.textBold) {
                g0(richText.text, i, spannableStringBuilder, i2 | 1);
            } else if (richText instanceof TL_iv.textItalic) {
                g0(richText.text, i, spannableStringBuilder, i2 | 2);
            } else if (richText instanceof TL_iv.textUnderline) {
                g0(richText.text, i, spannableStringBuilder, i2 | 16);
            } else if (richText instanceof TL_iv.textStrike) {
                g0(richText.text, i, spannableStringBuilder, i2 | 8);
            } else if (richText instanceof TL_iv.textFixed) {
                g0(richText.text, i, spannableStringBuilder, i2 | 4);
            } else if (richText instanceof TL_iv.textSpoiler) {
                g0(richText.text, i, spannableStringBuilder, i2 | 256);
            } else if (richText instanceof TL_iv.textUrl) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    oke okeVar = new oke();
                    okeVar.a = i2;
                    spannableStringBuilder.setSpan(new x6f(richText.url, okeVar), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textEmail) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    oke okeVar2 = new oke();
                    okeVar2.a = i2;
                    spannableStringBuilder.setSpan(new b7f("mailto:" + richText.email, okeVar2), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textMath) {
                spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_formula, "fx")).append(" ").append((CharSequence) fj6.M0(2131754859, null));
            } else if (richText instanceof TL_iv.textPhone) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i3 = kh8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i3 = h50.i("+", i3);
                    }
                    oke okeVar3 = new oke();
                    okeVar3.a = i2;
                    spannableStringBuilder.setSpan(new z6f(h50.i("tel:", i3), okeVar3), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textConcat) {
                ArrayList<TL_iv.RichText> arrayList = ((TL_iv.textConcat) richText).texts;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    TL_iv.RichText richText2 = arrayList.get(i4);
                    i4++;
                    g0(richText2, i, spannableStringBuilder, i2);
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
            oke okeVar4 = new oke();
            okeVar4.a = i2;
            spannableStringBuilder.setSpan(new pke(okeVar4, 0), length, spannableStringBuilder.length(), 33);
        }
    }

    public static int g1(aec aecVar) {
        return Math.round(aecVar.days / 30.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0230  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void h(boolean z, CharSequence charSequence, boolean z2, int i, int i2, boolean z4) {
        boolean z5;
        Matcher matcher;
        int i3;
        int i4;
        int i5;
        z6f z6fVar;
        Object[] objArr;
        z6f w6fVar;
        if (charSequence == null) {
            return;
        }
        int i6 = 3;
        int i7 = 1;
        try {
            if (i == 3 || i == 4) {
                try {
                    Pattern pattern = x3;
                    if (pattern == null) {
                        pattern = Pattern.compile("\\b(?:(\\d{1,2}):)?(\\d{1,3}):([0-5][0-9])\\b(?: - |)([^\\n]*)");
                        x3 = pattern;
                    }
                    matcher = pattern.matcher(charSequence);
                } catch (Exception e) {
                    e = e;
                    z5 = 1;
                    ug4.g(e, z5);
                    return;
                }
            } else if (i == 1) {
                Pattern pattern2 = w3;
                if (pattern2 == null) {
                    pattern2 = Pattern.compile("(^|\\s|\\()@[a-zA-Z\\d_.]{1,32}|(^|\\s|\\()#[\\w.]+");
                    w3 = pattern2;
                }
                matcher = pattern2.matcher(charSequence);
            } else {
                Pattern pattern3 = v3;
                if (pattern3 == null) {
                    pattern3 = Pattern.compile("(^|\\s)/[a-zA-Z@\\d_]{1,255}|(^|\\s|\\()@[a-zA-Z\\d_]{1,32}|(^|\\s|\\()#[^0-9][\\w.]+(@[^0-9][\\w.]+)?|(^|\\s|\\()\\$[^0-9][\\w.]+(@[^0-9][\\w.]+)?|(^|\\s)\\$[A-Z]{3,8}([ ,.]|$)");
                    v3 = pattern3;
                }
                matcher = pattern3.matcher(charSequence);
            }
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                int i8 = 0;
                while (matcher.find() && i8 < 100) {
                    int start = matcher.start();
                    int end = matcher.end();
                    z6f z6fVar2 = null;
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
                        int intValue = Utilities.A(charSequence.subSequence(start3, end3)).intValue();
                        int intValue2 = Utilities.A(charSequence.subSequence(start4, end4)).intValue();
                        int intValue3 = (start2 < 0 || end2 < 0) ? -1 : Utilities.A(charSequence.subSequence(start2, end2)).intValue();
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
                                    z6fVar = new z6f("video?" + i9, (oke) null);
                                } else {
                                    z6fVar = new z6f("audio?" + i9, (oke) null);
                                }
                                z6fVar2 = z6fVar;
                                z6fVar2.d = charSequence2;
                                if (z6fVar2 == null) {
                                    if (z4 && (objArr = (ClickableSpan[]) spannable.getSpans(start, end, ClickableSpan.class)) != null && objArr.length > 0) {
                                        spannable.removeSpan(objArr[i3]);
                                    }
                                    spannable.setSpan(z6fVar2, start, end, i3);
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
                                w6fVar = new z6f("https://instagram.com/" + charSequence.subSequence(start + 1, end).toString(), (oke) null);
                            } else {
                                w6fVar = new z6f("https://www.instagram.com/explore/tags/" + charSequence.subSequence(start + 1, end).toString(), (oke) null);
                            }
                        } else if (i == 2) {
                            if (charAt == '@') {
                                w6fVar = new z6f("https://twitter.com/" + charSequence.subSequence(start + 1, end).toString(), (oke) null);
                            } else {
                                w6fVar = new z6f("https://twitter.com/hashtag/" + charSequence.subSequence(start + 1, end).toString(), (oke) null);
                            }
                        } else if (charSequence.charAt(start) != '/') {
                            String charSequence3 = charSequence.subSequence(start, end).toString();
                            if (charSequence3 != null) {
                                charSequence3 = charSequence3.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                            }
                            i5 = i6;
                            i4 = i8;
                            z6fVar2 = new z6f(charSequence3, (oke) null);
                            if (z6fVar2 == null) {
                            }
                            i6 = i5;
                        } else if (z2) {
                            w6fVar = new w6f(charSequence.subSequence(start, end).toString(), z ? 1 : 0, null);
                        } else {
                            i5 = i6;
                            i4 = i8;
                            if (z6fVar2 == null) {
                            }
                            i6 = i5;
                        }
                        i5 = i6;
                        z6fVar2 = w6fVar;
                        i4 = i8;
                        if (z6fVar2 == null) {
                        }
                        i6 = i5;
                    }
                    i7 = 1;
                }
            }
        } catch (Exception e2) {
            e = e2;
            z5 = i7;
        }
    }

    public static long h2(int i, TLRPC.Message message, int i2) {
        long j2 = j2(i, message, uvg.a(i2, 1), uvg.a(i2, 4));
        if (j2 == 0 && uvg.a(i2, 8)) {
            return -1L;
        }
        return j2;
    }

    public static boolean h4(juc jucVar) {
        TLRPC.StickerSet stickerSet;
        if (jucVar != null && (stickerSet = jucVar.set) != null && !stickerSet.emojis) {
            return false;
        }
        ArrayList<TLRPC.Document> arrayList = jucVar instanceof luc ? ((luc) jucVar).documents : jucVar.covers;
        if (jucVar != null && arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (!A3(arrayList.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h6(TLRPC.Message message) {
        int i;
        if ((message == null || message.media == null || !((e5(J0(message)) || w4(message)) && message.media.ttl_seconds == Integer.MAX_VALUE)) && !(s1(message) instanceof TLRPC.TL_messageMediaPaidMedia)) {
            return message instanceof TLRPC.TL_message_secret ? ((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || Z4(message)) && (i = message.ttl) > 0 && i <= 60 : ((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || (s1(message) instanceof TLRPC.TL_messageMediaDocument)) && s1(message).ttl_seconds != 0;
        }
        return true;
    }

    public static CharSequence i0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        yle.M();
        TextPaint textPaint = yle.m2;
        if (textPaint == null) {
            textPaint = new TextPaint(1);
            textPaint.setTypeface(nm.o());
            textPaint.setTextSize(nm.M(Math.max(16, apa.S0) - 2));
        }
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static long i2(int i, TLRPC.Message message, boolean z) {
        return j2(i, message, z, false);
    }

    public static boolean i4(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.StickerSet stickerSet;
        if ((tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) && tL_messages_stickerSet != null && tL_messages_stickerSet.documents != null) {
            for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                if (!A3(tL_messages_stickerSet.documents.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i5(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        jmc jmcVar;
        if (tL_messageMediaPoll != null && (jmcVar = tL_messageMediaPoll.results) != null && !jmcVar.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).voters > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence j0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, TextPaint textPaint) {
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static long j2(int i, TLRPC.Message message, boolean z, boolean z2) {
        int i2;
        long e = t9f.h(i).e();
        if (z2) {
            return z1(message);
        }
        if ((message.flags & TLObject.FLAG_30) != 0 && gj3.n(message.peer_id) == e) {
            i2 = message.quick_reply_shortcut_id;
        } else {
            if (!z && i >= 0 && gj3.n(message.peer_id) == e) {
                return Y1(e, message);
            }
            aec aecVar = message.action;
            if (aecVar instanceof qhc) {
                i2 = message.id;
            } else {
                TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                if (messageReplyHeader == null || !messageReplyHeader.forum_topic) {
                    return z ? 1L : 0L;
                }
                if (!(message instanceof TLRPC.TL_messageService) || (aecVar instanceof hgc)) {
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

    public static boolean j3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof y0c) {
                    return true;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder j6(int i, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new to2(i, 0), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static CharSequence k0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, boolean z2, TextPaint textPaint) {
        if (tL_textWithEntities == null || tL_textWithEntities.text == null) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
        b(spannableStringBuilder, tL_textWithEntities.entities, z, false, z2, false, 0);
        return Q5(oz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
    }

    public static int k1(ntb ntbVar) {
        int t2 = (int) t2(ntbVar.content);
        return t2 == 0 ? (int) t2(ntbVar.thumb) : t2;
    }

    public static int k2(TLRPC.Message message) {
        int i = !message.unread ? 1 : 0;
        return !message.media_unread ? i | 2 : i;
    }

    public static boolean k3(TLRPC.Document document) {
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

    public static boolean k4(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean k5(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        jmc jmcVar;
        if (tL_messageMediaPoll != null && (jmcVar = tL_messageMediaPoll.results) != null && !jmcVar.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int[] l1(ntb ntbVar) {
        int[] u2 = u2(ntbVar.content);
        if (u2 != null) {
            return u2;
        }
        int[] u22 = u2(ntbVar.thumb);
        return u22 == null ? new int[]{0, 0} : u22;
    }

    public static oac n1(TLRPC.Document document) {
        if (document == null) {
            return null;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = document.attributes.get(i);
            if ((u0cVar instanceof a1c) || (u0cVar instanceof w0c)) {
                oac oacVar = u0cVar.stickerset;
                if (oacVar instanceof vac) {
                    return null;
                }
                return oacVar;
            }
        }
        return null;
    }

    public static String n2(TLObject tLObject, ArrayList arrayList, int i) {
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
            if (tLObject instanceof k2d) {
                k2d k2dVar = (k2d) tLObject;
                str = k2dVar.deleted ? fj6.M0(2131748970, null) : jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                K = faf.p(k2dVar);
                j = k2dVar.id;
            } else {
                bxb bxbVar = (bxb) tLObject;
                str = bxbVar.title;
                K = qe2.K(bxbVar, false);
                j = -bxbVar.id;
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

    public static oac o1(TLRPC.Message message) {
        TLRPC.Document J0 = J0(message);
        if (J0 != null) {
            return n1(J0);
        }
        return null;
    }

    public static String o2(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return fj6.M0(2131743076, null).toLowerCase();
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

    public static boolean o4(TLRPC.Message message) {
        if (message != null) {
            return ((message.flags & TLObject.FLAG_30) == 0 && message.quick_reply_shortcut == null) ? false : true;
        }
        return false;
    }

    public static boolean p(TLRPC.Document document) {
        return (W2(document, true) || c5(document)) && tuh.e(1);
    }

    public static void p6(int i, long j, TLRPC.TL_messageMediaToDo tL_messageMediaToDo, int i2, boolean z, int i3) {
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
            fvc fvcVar = new fvc();
            fvcVar.id = i2;
            fvcVar.completed_by = mk7.w1(i).C1(j);
            fvcVar.date = i3;
            tL_messageMediaToDo.flags |= 1;
            tL_messageMediaToDo.completions.add(fvcVar);
        }
    }

    public static boolean q3(TLRPC.Message message) {
        if (message != null) {
            return t3(message.id) || message.ephemeralReceiverBotId != 0;
        }
        return false;
    }

    public static boolean r(int i, boolean z, TLRPC.Message message, bxb bxbVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ukc ukcVar;
        if (message == null) {
            return false;
        }
        if (qe2.V(bxbVar) && (message.action instanceof uec)) {
            return false;
        }
        if (message.id >= 0) {
            if (bxbVar == null && (ukcVar = message.peer_id) != null && ukcVar.channel_id != 0) {
                bxbVar = mk7.w1(i).O0(Long.valueOf(message.peer_id.channel_id));
            }
            if (qe2.T(bxbVar)) {
                if (!z || bxbVar.megagroup) {
                    boolean z2 = message.out;
                    if (z2 && (message instanceof TLRPC.TL_messageService)) {
                        if (message.id == 1 || !qe2.y(13, bxbVar)) {
                            return false;
                        }
                    } else if (!z) {
                        if (message.id == 1) {
                            return false;
                        }
                        if (!bxbVar.creator && (((tL_chatAdminRights = bxbVar.admin_rights) == null || (!tL_chatAdminRights.delete_messages && (!z2 || (!bxbVar.megagroup && !tL_chatAdminRights.post_messages)))) && (!bxbVar.megagroup || !z2))) {
                            return false;
                        }
                    }
                } else if (!bxbVar.creator) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = bxbVar.admin_rights;
                    if (tL_chatAdminRights2 == null) {
                        return false;
                    }
                    if (!tL_chatAdminRights2.delete_messages && !message.out) {
                        return false;
                    }
                }
            } else if (!z && !message.out && qe2.T(bxbVar)) {
                return false;
            }
        }
        return true;
    }

    public static TLRPC.MessageMedia r1(dc7 dc7Var) {
        TLRPC.Message message;
        if (dc7Var == null || (message = dc7Var.k) == null) {
            return null;
        }
        TLRPC.MessageMedia messageMedia = dc7Var.a1;
        return messageMedia != null ? messageMedia : s1(message);
    }

    public static int r2(TLRPC.TL_document tL_document) {
        if (tL_document != null) {
            int size = tL_document.attributes.size();
            for (int i = 0; i < size; i++) {
                u0c u0cVar = tL_document.attributes.get(i);
                if (u0cVar instanceof b1c) {
                    return u0cVar.w;
                }
            }
        }
        return 0;
    }

    public static boolean r5(TLRPC.Message message) {
        if (q3(message)) {
            return message.ephemeralReceiverBotId == -1 || message.ephemeralAnchorMsgId != 0;
        }
        return false;
    }

    public static TLRPC.MessageMedia s1(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia = message.media;
        return (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(message.media.extended_media.get(0) instanceof xhc)) ? message.media : ((xhc) message.media.extended_media.get(0)).media;
    }

    public static boolean s3(TLRPC.Message message) {
        return q3(message) && !r5(message);
    }

    public static void s6(ArrayList arrayList, List list) {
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

    public static double t2(z4d z4dVar) {
        if (z4dVar == null) {
            return 0.0d;
        }
        int size = z4dVar.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = z4dVar.attributes.get(i);
            if (u0cVar instanceof b1c) {
                return u0cVar.duration;
            }
            if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                return u0cVar.duration;
            }
        }
        return 0.0d;
    }

    public static boolean t3(int i) {
        return (i & 1879048192) == 1610612736;
    }

    public static void t5(TLRPC.Message message, TLRPC.Message message2) {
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

    public static void t6(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, jmc jmcVar) {
        gmc gmcVar;
        ArrayList<hmc> arrayList;
        ArrayList arrayList2;
        byte[] bArr;
        ArrayList<hmc> arrayList3;
        if (tL_messageMediaPoll == null || jmcVar == null) {
            return;
        }
        int i = jmcVar.flags & 2;
        boolean z = jmcVar.min;
        if (i != 0) {
            if (!z || (arrayList3 = tL_messageMediaPoll.results.results) == null) {
                arrayList2 = null;
                bArr = null;
            } else {
                int size = arrayList3.size();
                arrayList2 = null;
                bArr = null;
                for (int i2 = 0; i2 < size; i2++) {
                    hmc hmcVar = tL_messageMediaPoll.results.results.get(i2);
                    if (hmcVar.chosen) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(hmcVar.option);
                    }
                    if (hmcVar.correct) {
                        bArr = hmcVar.option;
                    }
                }
            }
            jmc jmcVar2 = tL_messageMediaPoll.results;
            ArrayList<hmc> arrayList4 = jmcVar.results;
            jmcVar2.results = arrayList4;
            if (arrayList2 != null || bArr != null) {
                int size2 = arrayList4.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    hmc hmcVar2 = tL_messageMediaPoll.results.results.get(i3);
                    if (arrayList2 != null) {
                        int size3 = arrayList2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size3) {
                                break;
                            }
                            if (Arrays.equals(hmcVar2.option, (byte[]) arrayList2.get(i4))) {
                                hmcVar2.chosen = true;
                                arrayList2.remove(i4);
                                break;
                            }
                            i4++;
                        }
                        if (arrayList2.isEmpty()) {
                            arrayList2 = null;
                        }
                    }
                    if (bArr != null && Arrays.equals(hmcVar2.option, bArr)) {
                        hmcVar2.correct = true;
                        bArr = null;
                    }
                    if (arrayList2 == null && bArr == null) {
                        break;
                    }
                }
            }
            tL_messageMediaPoll.results.flags |= 2;
        } else if (!z && (gmcVar = tL_messageMediaPoll.poll) != null && gmcVar.hide_results_until_close && ((arrayList = jmcVar.results) == null || arrayList.isEmpty())) {
            tL_messageMediaPoll.results.results = new ArrayList<>();
            jmc jmcVar3 = tL_messageMediaPoll.results;
            jmcVar3.flags = uvg.b(jmcVar3.flags, 2, false);
        }
        if ((jmcVar.flags & 4) != 0) {
            jmc jmcVar4 = tL_messageMediaPoll.results;
            jmcVar4.total_voters = jmcVar.total_voters;
            jmcVar4.flags |= 4;
        }
        if ((jmcVar.flags & 8) != 0) {
            jmc jmcVar5 = tL_messageMediaPoll.results;
            jmcVar5.recent_voters = jmcVar.recent_voters;
            jmcVar5.flags |= 8;
        }
        if ((jmcVar.flags & 16) != 0) {
            jmc jmcVar6 = tL_messageMediaPoll.results;
            jmcVar6.solution = jmcVar.solution;
            jmcVar6.solution_entities = jmcVar.solution_entities;
            jmcVar6.flags |= 16;
        }
        if (jmcVar.min) {
            return;
        }
        jmc jmcVar7 = tL_messageMediaPoll.results;
        jmcVar7.has_unread_votes = jmcVar.has_unread_votes;
        jmcVar7.can_view_stats = jmcVar.can_view_stats;
    }

    public static String u0(TLRPC.Document document, boolean z) {
        if (document == null || "audio/ogg".equals(document.mime_type)) {
            return null;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = document.attributes.get(i);
            if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                if (u0cVar.voice) {
                    return null;
                }
                String str = u0cVar.performer;
                String str2 = u0cVar.title;
                if (!TextUtils.isEmpty(str)) {
                    for (int i2 = 0; i2 < 14; i2++) {
                        str = str.replace(y3[i2], " ");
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

    public static long u1(TLRPC.MessageMedia messageMedia) {
        d5d d5dVar;
        TLRPC.Document document = (!(messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (d5dVar = messageMedia.webpage) == null) ? messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game.document : messageMedia != null ? messageMedia.document : null : d5dVar.document;
        if (document != null) {
            return document.size;
        }
        return 0L;
    }

    public static int[] u2(z4d z4dVar) {
        if (z4dVar == null) {
            return null;
        }
        int size = z4dVar.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = z4dVar.attributes.get(i);
            if (u0cVar instanceof z0c) {
                return new int[]{u0cVar.w, u0cVar.h};
            }
            if (u0cVar instanceof b1c) {
                return new int[]{u0cVar.w, u0cVar.h};
            }
        }
        return null;
    }

    public static boolean v4(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                u0c u0cVar = document.attributes.get(i3);
                if (u0cVar instanceof b1c) {
                    i = u0cVar.w;
                    i2 = u0cVar.h;
                    z = u0cVar.round_message;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static StaticLayout v5(CharSequence charSequence, TextPaint textPaint, int i, float f, float f2, boolean z, Layout.Alignment alignment, boolean z2) {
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

    public static void v6(TLRPC.Message message, iic iicVar) {
        if (message == null || iicVar == null) {
            return;
        }
        iic iicVar2 = message.reactions;
        if (iicVar2 != null) {
            int size = iicVar2.results.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                TLRPC.ReactionCount reactionCount = message.reactions.results.get(i);
                int size2 = iicVar.results.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    TLRPC.ReactionCount reactionCount2 = iicVar.results.get(i2);
                    if (bf9.g(reactionCount.reaction, reactionCount2.reaction)) {
                        if (!z && iicVar.min && reactionCount.chosen) {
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
        message.reactions = iicVar;
        message.flags |= TLObject.FLAG_20;
    }

    public static long w0(TLRPC.Message message) {
        ukc ukcVar = message.peer_id;
        if (ukcVar != null) {
            return ukcVar.channel_id;
        }
        return 0L;
    }

    public static CharSequence w2() {
        if (B3 == null) {
            B3 = new SpannableStringBuilder("g");
            to2 to2Var = new to2(R.drawable.msg_folders_groups, 0);
            to2Var.L = 0.7f;
            to2Var.M = 0.7f;
            B3.setSpan(to2Var, 0, 1, 33);
        }
        return B3;
    }

    public static boolean w4(TLRPC.Message message) {
        return (!(s1(message) instanceof TLRPC.TL_messageMediaWebPage) || s1(message).webpage == null) ? s1(message) != null && v4(s1(message).document) : v4(s1(message).webpage.document);
    }

    public static StaticLayout w5(CharSequence charSequence, TextPaint textPaint, int i, float f, boolean z) {
        return v5(charSequence, textPaint, i, 1.0f, f, z, Layout.Alignment.ALIGN_NORMAL, false);
    }

    public static CharSequence x6() {
        CharSequence[] charSequenceArr = A3;
        if (charSequenceArr == null) {
            charSequenceArr = new CharSequence[2];
            A3 = charSequenceArr;
        }
        if (charSequenceArr[0] == null) {
            charSequenceArr[0] = new SpannableStringBuilder("u");
            to2 to2Var = new to2(R.drawable.mini_reply_user, 0);
            to2Var.K = 0.9f;
            float M = nm.M(1.0f);
            to2Var.r = 0.0f;
            to2Var.s = M;
            ((SpannableStringBuilder) A3[0]).setSpan(to2Var, 0, 1, 33);
        }
        return A3[0];
    }

    public static boolean y(TLRPC.Document document) {
        String str;
        if (document != null && (str = document.mime_type) != null) {
            if (!(k3(document) && (str.equalsIgnoreCase("image/png") || str.equalsIgnoreCase("image/jpg") || str.equalsIgnoreCase("image/jpeg"))) && (Build.VERSION.SDK_INT < 26 || !str.equalsIgnoreCase("image/heic"))) {
                boolean z = z21.a;
            } else {
                for (int i = 0; i < document.attributes.size(); i++) {
                    u0c u0cVar = document.attributes.get(i);
                    if (u0cVar instanceof z0c) {
                        z0c z0cVar = (z0c) u0cVar;
                        return z0cVar.w < 6000 && z0cVar.h < 6000;
                    }
                }
            }
        }
        return false;
    }

    public static long z1(TLRPC.Message message) {
        ukc ukcVar;
        if (message == null || (ukcVar = message.saved_peer_id) == null) {
            return 0L;
        }
        long j = ukcVar.chat_id;
        if (j == 0) {
            j = ukcVar.channel_id;
            if (j == 0) {
                return ukcVar.user_id;
            }
        }
        return -j;
    }

    public static boolean z3(TLRPC.Message message) {
        return ((message.flags & 4) == 0 || message.fwd_from == null) ? false : true;
    }

    public static boolean z4(TLRPC.Message message) {
        if (message instanceof TLRPC.TL_message_secret) {
            return ((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || w4(message) || Z4(message)) && s1(message).ttl_seconds != 0;
        }
        if (message instanceof TLRPC.TL_message) {
            return ((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || (s1(message) instanceof TLRPC.TL_messageMediaDocument)) && s1(message).ttl_seconds != 0;
        }
        return false;
    }

    public final int A0() {
        if (z2()) {
            return nm.M(52.0f);
        }
        return 0;
    }

    public final boolean A2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        return (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty()) ? false : true;
    }

    public final boolean A4() {
        TLRPC.Message message = this.k;
        if (message.send_state == 2 && message.id < 0) {
            return true;
        }
        if (!this.r1 || message.id <= 0) {
            return false;
        }
        return message.date < ConnectionsManager.getInstance(this.K1).getCurrentTime() - (this.k.video_processing_pending ? ex7.W4 : 60);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r0.signature_profiles != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005d, code lost:
    
        if (E0(r9.k) == 489000) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A5() {
        boolean z;
        zhc zhcVar;
        if (this.D != 27) {
            if (!this.k2 && !this.o2 && !this.m2 && this.n2 == null && this.q2 == 0) {
                if (E0(this.k) < 0) {
                    bxb O0 = mk7.w1(this.K1).O0(Long.valueOf(-E0(this.k)));
                    if (!q3(this.k) || !qe2.V(O0)) {
                        if (O0 != null) {
                        }
                        z = false;
                    }
                }
                if (E4() || (!D3() && !C3() && !z && this.T == 0 && ((zhcVar = this.k.fwd_from) == null || zhcVar.saved_from_peer == null))) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean B() {
        if (P2(true)) {
            return true;
        }
        TLRPC.Document I0 = I0();
        if (I0 != null && !(I0 instanceof TLRPC.TL_documentEncrypted)) {
            if (apa.w0) {
                return true;
            }
            for (int i = 0; i < I0.attributes.size(); i++) {
                u0c u0cVar = I0.attributes.get(i);
                if (u0cVar instanceof b1c) {
                    return u0cVar.supports_streaming;
                }
            }
            if (apa.x0 && "video/x-matroska".equals(I0.mime_type)) {
                return true;
            }
        }
        return false;
    }

    public final int B0() {
        if (apa.B0 && !c4() && d3()) {
            return nm.M(3.0f);
        }
        return 0;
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
    public final String B1(boolean z) {
        k2d b2;
        bxb O0;
        bxb bxbVar;
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            boolean z2 = false;
            for (int i = 0; i < L0.attributes.size(); i++) {
                u0c u0cVar = L0.attributes.get(i);
                if (!(u0cVar instanceof TLRPC.TL_documentAttributeAudio)) {
                    if (u0cVar instanceof b1c) {
                    }
                    if (z2) {
                        if (!z) {
                            return null;
                        }
                        if (!c4()) {
                            zhc zhcVar = this.k.fwd_from;
                            int i2 = this.K1;
                            if (zhcVar != null) {
                                ukc ukcVar = zhcVar.from_id;
                                if ((ukcVar instanceof llc) && ukcVar.user_id == t9f.h(i2).e()) {
                                }
                            }
                            TLRPC.Message message = this.k;
                            zhc zhcVar2 = message.fwd_from;
                            if (zhcVar2 != null) {
                                ukc ukcVar2 = zhcVar2.from_id;
                                if (ukcVar2 instanceof hlc) {
                                    O0 = mk7.w1(i2).O0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
                                } else if (ukcVar2 instanceof jlc) {
                                    O0 = mk7.w1(i2).O0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
                                } else if (ukcVar2 instanceof llc) {
                                    b2 = mk7.w1(i2).b2(Long.valueOf(this.k.fwd_from.from_id.user_id));
                                    bxbVar = null;
                                    if (b2 == null) {
                                        return faf.r(b2);
                                    }
                                    if (bxbVar != null) {
                                        return bxbVar.title;
                                    }
                                } else {
                                    String str = zhcVar2.from_name;
                                    if (str != null) {
                                        return str;
                                    }
                                }
                                bxbVar = O0;
                                b2 = null;
                                if (b2 == null) {
                                }
                            }
                            ukc ukcVar3 = message.from_id;
                            if (ukcVar3 instanceof jlc) {
                                O0 = mk7.w1(i2).O0(Long.valueOf(this.k.from_id.chat_id));
                            } else if (ukcVar3 instanceof hlc) {
                                O0 = mk7.w1(i2).O0(Long.valueOf(this.k.from_id.channel_id));
                            } else if (ukcVar3 != null || message.peer_id.channel_id == 0) {
                                b2 = mk7.w1(i2).b2(Long.valueOf(this.k.from_id.user_id));
                                bxbVar = null;
                                if (b2 == null) {
                                }
                            } else {
                                O0 = mk7.w1(i2).O0(Long.valueOf(this.k.peer_id.channel_id));
                            }
                            bxbVar = O0;
                            b2 = null;
                            if (b2 == null) {
                            }
                        }
                        return fj6.M0(2131750383, null);
                    }
                } else if (!u0cVar.voice) {
                    String str2 = u0cVar.performer;
                    return (TextUtils.isEmpty(str2) && z) ? fj6.M0(2131753854, null) : str2;
                }
                z2 = true;
                if (z2) {
                }
            }
        }
        return fj6.M0(2131753854, null);
    }

    public final boolean B2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        return (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof yhc)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B3() {
        bxb bxbVar;
        ukc ukcVar;
        ukc ukcVar2 = this.k.peer_id;
        bxb bxbVar2 = null;
        if (ukcVar2 != null) {
            long j = ukcVar2.channel_id;
            if (j != 0) {
                bxbVar = x0(null, null, j);
                if (!(this.k.peer_id instanceof hlc) && qe2.V(bxbVar)) {
                    return true;
                }
                ukcVar = this.k.from_id;
                if (ukcVar != null) {
                    long j2 = ukcVar.channel_id;
                    if (j2 != 0) {
                        bxbVar2 = x0(null, null, j2);
                    }
                }
                return (this.k.from_id instanceof hlc) && qe2.V(bxbVar2);
            }
        }
        bxbVar = null;
        if (!(this.k.peer_id instanceof hlc)) {
        }
        ukcVar = this.k.from_id;
        if (ukcVar != null) {
        }
        if (this.k.from_id instanceof hlc) {
            return false;
        }
    }

    public final boolean B4() {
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
    
        if (D3() == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x005d, code lost:
    
        if (E0(r10.k) == 489000) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B5() {
        TLRPC.Message message;
        boolean z;
        zhc zhcVar;
        if (!this.k2 && !this.o2 && !this.m2 && this.n2 == null && (((message = this.k) == null || message.guestchat_via_from == null) && this.q2 == 0)) {
            long E0 = E0(message);
            int i = this.K1;
            if (E0 < 0) {
                bxb O0 = mk7.w1(i).O0(Long.valueOf(-E0(this.k)));
                if (!q3(this.k) || !qe2.V(O0)) {
                    if (O0 != null) {
                    }
                    z = false;
                }
                return false;
            }
            if (!E4()) {
                if (E0(this.k) != t9f.h(i).n) {
                    ukc ukcVar = this.k.peer_id;
                    bxb bxbVar = null;
                    if (ukcVar != null) {
                        long j = ukcVar.channel_id;
                        if (j != 0) {
                            bxbVar = x0(null, null, j);
                        }
                    }
                    if (qe2.T(bxbVar)) {
                    }
                    ukc ukcVar2 = this.k.peer_id;
                    if (ukcVar2 != null) {
                        if (ukcVar2.chat_id == 0) {
                            if (ukcVar2.channel_id != 0) {
                                if (bxbVar != null) {
                                }
                            }
                        }
                    }
                    if (C3() || z || this.T != 0 || ((zhcVar = this.k.fwd_from) != null && zhcVar.saved_from_peer != null)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean C() {
        if (this.k == null || this.R2 || this.M2 || !h5()) {
            return false;
        }
        TLRPC.Message message = this.k;
        return message.voiceTranscriptionFinal && !TextUtils.isEmpty(message.voiceTranscription);
    }

    public final boolean C2() {
        ArrayList arrayList = this.b2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final boolean C3() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        ukc ukcVar = message.peer_id;
        bxb bxbVar = null;
        if (ukcVar != null) {
            long j = ukcVar.channel_id;
            if (j != 0) {
                bxbVar = x0(null, null, j);
            }
        }
        return (this.k.from_id instanceof hlc) && qe2.T(bxbVar) && bxbVar.megagroup;
    }

    public final boolean C4() {
        int i;
        bxb O0;
        Boolean bool = this.u2;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.k != null && (((i = this.D) == 1 || i == 3 || i == 9 || i == 8 || i == 5) && !this.B0 && !this.k2 && !c4())) {
            TLRPC.Message message = this.k;
            if (message.send_state == 0) {
                if (!message.restriction_reason.isEmpty()) {
                    for (int i2 = 0; i2 < this.k.restriction_reason.size(); i2++) {
                        ooc oocVar = this.k.restriction_reason.get(i2);
                        if ("sensitive".equals(oocVar.reason)) {
                            if (!"all".equals(oocVar.platform)) {
                                if ("android".equals(oocVar.platform) || "android-ios".equals(oocVar.platform) || "ios-android".equals(oocVar.platform)) {
                                    a.t();
                                    if (!z21.a()) {
                                    }
                                }
                                if ("android-all".equals(oocVar.platform)) {
                                }
                            }
                            this.u2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                if (E0(this.k) < 0 && (O0 = mk7.w1(this.K1).O0(Long.valueOf(-E0(this.k)))) != null && O0.restriction_reason != null) {
                    for (int i3 = 0; i3 < O0.restriction_reason.size(); i3++) {
                        ooc oocVar2 = O0.restriction_reason.get(i3);
                        if ("sensitive".equals(oocVar2.reason)) {
                            if (!"all".equals(oocVar2.platform)) {
                                if ("android".equals(oocVar2.platform) || "android-ios".equals(oocVar2.platform) || "ios-android".equals(oocVar2.platform)) {
                                    a.t();
                                    if (!z21.a()) {
                                    }
                                }
                                if ("android-all".equals(oocVar2.platform)) {
                                }
                            }
                            this.u2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                this.u2 = Boolean.FALSE;
            }
        }
        return false;
    }

    public final boolean C5() {
        if (this.k2) {
            return false;
        }
        if (B2()) {
            return true;
        }
        TLRPC.Message message = this.k;
        if (message instanceof TLRPC.TL_message_secret) {
            int max = Math.max(message.ttl, s1(message).ttl_seconds);
            if (max > 0) {
                return (((s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || Z4(this.k) || H3(this.k)) && max <= 60) || u4();
            }
            return false;
        }
        if (!(message instanceof TLRPC.TL_message) || s1(message) == null || s1(this.k).ttl_seconds == 0) {
            return false;
        }
        return (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument);
    }

    public final boolean D() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return E((TLRPC.TL_messageMediaPoll) s1);
        }
        return false;
    }

    public final long D0() {
        return E0(this.k);
    }

    public final String D1(boolean z) {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            for (int i = 0; i < L0.attributes.size(); i++) {
                u0c u0cVar = L0.attributes.get(i);
                if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                    if (u0cVar.voice) {
                        if (z) {
                            return fj6.s(this.k.date, true);
                        }
                        return null;
                    }
                    String str = u0cVar.title;
                    if (str != null && str.length() != 0) {
                        return str;
                    }
                    String D = pg4.D(L0);
                    return (TextUtils.isEmpty(D) && z) ? fj6.M0(2131753853, null) : D;
                }
                if ((u0cVar instanceof b1c) && u0cVar.round_message) {
                    boolean o4 = o4(this.k);
                    TLRPC.Message message = this.k;
                    if (!o4) {
                        return fj6.s(message.date, true);
                    }
                    StringBuilder sb = new StringBuilder("/");
                    String O1 = O1(message);
                    if (O1 == null) {
                        ib9 c = jb9.f(this.K1).c(N1(this.k));
                        O1 = c != null ? c.b : "";
                    }
                    sb.append(O1);
                    return fj6.a0(null, null, 2131752669, sb.toString());
                }
            }
            String D2 = pg4.D(L0);
            if (!TextUtils.isEmpty(D2)) {
                return D2;
            }
        }
        return fj6.M0(2131753853, null);
    }

    public final boolean D2() {
        TLRPC.Message message;
        if (this.G0 || this.k2 || (message = this.k) == null) {
            return false;
        }
        if (!this.P2) {
            TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
            if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                return true;
            }
        }
        return this.r2 != null;
    }

    public final boolean D3() {
        TLRPC.Message message = this.k;
        return (message.from_id instanceof llc) && !message.post;
    }

    public final boolean D4() {
        TLRPC.Message message = this.k;
        return message.send_state == 0 || message.id > 0;
    }

    public boolean D5() {
        zhc zhcVar;
        if (this.D == 23 && !u3()) {
            return true;
        }
        if (E0(this.k) == 489000) {
            return false;
        }
        boolean z = this.o2;
        TLRPC.Message message = this.k;
        int i = this.K1;
        if (z) {
            if (message == null || message.fwd_from == null) {
                return false;
            }
            long e = t9f.h(i).e();
            long Y1 = Y1(e, this.k);
            long n = gj3.n(this.k.fwd_from.saved_from_peer);
            if (n >= 0) {
                n = gj3.n(this.k.fwd_from.from_id);
            }
            return n == 0 ? Y1 >= 0 && Y1 != 2666000 : (Y1 == n || n == e) ? false : true;
        }
        if (((message.flags & 4) == 0 && !(r1(this) instanceof TLRPC.TL_messageMediaPaidMedia)) || (zhcVar = this.k.fwd_from) == null || zhcVar.imported) {
            return false;
        }
        ukc ukcVar = zhcVar.saved_from_peer;
        if (ukcVar != null) {
            ukc ukcVar2 = zhcVar.from_id;
            if ((ukcVar2 instanceof hlc) && ukcVar.channel_id == ukcVar2.channel_id) {
                return false;
            }
        }
        return t9f.h(i).e() != E0(this.k);
    }

    public final Long E1() {
        iic iicVar;
        ArrayList<lic> arrayList;
        TLRPC.Message message = this.k;
        if (message == null || (iicVar = message.reactions) == null || (arrayList = iicVar.top_reactors) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            lic licVar = arrayList.get(i);
            i++;
            lic licVar2 = licVar;
            if (licVar2 != null && licVar2.my) {
                if (licVar2.anonymous) {
                    return 2666000L;
                }
                ukc ukcVar = licVar2.peer_id;
                if (ukcVar != null) {
                    return Long.valueOf(gj3.n(ukcVar));
                }
            }
        }
        return null;
    }

    public final boolean E2() {
        TLRPC.MessageMedia messageMedia;
        return (!this.k2 && (((messageMedia = this.k.media) != null && messageMedia.spoiler) || C5())) || L3();
    }

    public final boolean E3() {
        return H3(this.k);
    }

    public final boolean E4() {
        return this.R0 != null;
    }

    public boolean E5() {
        TLRPC.Message message;
        zhc zhcVar;
        if (this.k2 || this.Y2 || E0(this.k) == 489000) {
            return false;
        }
        boolean z = this.o2;
        int i = this.K1;
        if (z) {
            long j = t9f.h(i).n;
            long Y1 = Y1(j, this.k);
            if (Y1 == j || Y1 == 2666000 || (message = this.k) == null || (zhcVar = message.fwd_from) == null) {
                return false;
            }
            return (zhcVar.from_id == null && zhcVar.saved_from_id == null) ? false : true;
        }
        if (this.D == 27 || E4() || this.D2 || this.t1 || this.r1 || this.T != 0) {
            return false;
        }
        if (this.q2 == 2) {
            return true;
        }
        TLRPC.Message message2 = this.k;
        if (message2.noforwards) {
            return false;
        }
        if (message2.fwd_from != null && !c4()) {
            TLRPC.Message message3 = this.k;
            if (message3.fwd_from.saved_from_peer != null && E0(message3) == t9f.h(i).e()) {
                return true;
            }
        }
        int i2 = this.D;
        if (i2 == 13 || i2 == 15 || i2 == 19) {
            return false;
        }
        zhc zhcVar2 = this.k.fwd_from;
        if (zhcVar2 != null && (zhcVar2.from_id instanceof hlc) && !c4()) {
            return true;
        }
        if (!D3()) {
            TLRPC.Message message4 = this.k;
            if (!(message4.from_id instanceof hlc) && !message4.post) {
                return false;
            }
            if ((s1(message4) instanceof TLRPC.TL_messageMediaWebPage) && !c4()) {
                return true;
            }
            if (N4()) {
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
        k2d b2 = mk7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        if (b2 != null && b2.bot && ("reviews_bot".equals(faf.p(b2)) || "ReviewInsightsBot".equals(faf.p(b2)))) {
            return true;
        }
        if ((s1(this.k) instanceof TLRPC.TL_messageMediaEmpty) || s1(this.k) == null) {
            return false;
        }
        if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && !(s1(this.k).webpage instanceof e5d)) {
            return false;
        }
        if (b2 != null && b2.bot && !A2()) {
            return true;
        }
        if (b4()) {
            return false;
        }
        if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
            return true;
        }
        if (((s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && !A2()) || (s1(this.k) instanceof TLRPC.TL_messageMediaWebPage)) {
            return true;
        }
        ukc ukcVar = this.k.peer_id;
        bxb bxbVar = null;
        if (ukcVar != null) {
            long j2 = ukcVar.channel_id;
            if (j2 != 0) {
                bxbVar = x0(null, null, j2);
            }
        }
        return qe2.T(bxbVar) && bxbVar.megagroup && qe2.t0(bxbVar) && !(s1(this.k) instanceof TLRPC.TL_messageMediaContact) && !(s1(this.k) instanceof TLRPC.TL_messageMediaGeo);
    }

    public final boolean F() {
        if (this.k.action == null) {
            if (I2()) {
                return true;
            }
            dc7 dc7Var = this.C;
            if (dc7Var != null && dc7Var.k.replies != null) {
                return true;
            }
            TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
            if ((messageReplyHeader != null ? messageReplyHeader.reply_to_top_id : 0) != 0) {
                return true;
            }
        }
        return false;
    }

    public final String F0() {
        if (!h3()) {
            return null;
        }
        TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) s1(this.k);
        return TextUtils.isEmpty(tL_messageMediaDice.emoticon) ? "🎲" : tL_messageMediaDice.emoticon.replace("️", "");
    }

    public final int F1() {
        int i;
        int M;
        int i2;
        if (this.t1 && (i2 = this.e2) > 0) {
            return i2;
        }
        if (!nm.S1()) {
            Point point = nm.q;
            i = point.x;
            if (i <= point.y) {
                return i;
            }
            M = nm.M(50.0f);
        } else {
            if (this.D != 36) {
                return nm.S0();
            }
            Point point2 = nm.q;
            i = point2.x;
            if (nm.E) {
                return i;
            }
            if (nm.R1() && i <= point2.y) {
                return i;
            }
            M = nm.o1(i, 0, 0);
        }
        return i - M;
    }

    public final boolean F2() {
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

    public final boolean F4() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        aec aecVar = message.action;
        return (aecVar instanceof ugc) || (aecVar instanceof ygc);
    }

    public final boolean F5() {
        long E0 = E0(this.k);
        int i = this.K1;
        return (!qe2.o0(i, E0) || d1() == t9f.h(i).e() || c4()) ? false : true;
    }

    public final int G0() {
        if (s1(this.k) instanceof TLRPC.TL_messageMediaDice) {
            return ((TLRPC.TL_messageMediaDice) s1(this.k)).value;
        }
        return -1;
    }

    public final boolean G2(af9 af9Var) {
        if (H2() && af9Var != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (af9Var.f(this.k.reactions.results.get(i).reaction)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean G4() {
        int i = this.D;
        if (i != 1000) {
            return i == 13;
        }
        TLRPC.Document L0 = L0();
        return H4(L0) || b5(L0);
    }

    public final void H() {
        nn[] nnVarArr;
        int i;
        this.n = null;
        this.o = null;
        if (this.P1 == 1 && !(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && !(s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && ((s1(this.k) instanceof TLRPC.TL_messageMediaEmpty) || s1(this.k) == null)) {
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
                    if (TextUtils.isEmpty(this.u) || g14.k.contains(charSequence.toString())) {
                        this.n = zz6.e0(i2).W(charSequence);
                    }
                } else if (this.k.entities.size() == 1 && (this.k.entities.get(0) instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                    try {
                        Long valueOf = Long.valueOf(((TLRPC.TL_messageEntityCustomEmoji) this.k.entities.get(0)).document_id);
                        this.o = valueOf;
                        TLRPC.Document e = cn.e(i2, valueOf.longValue());
                        this.n = e;
                        if (e == null) {
                            CharSequence charSequence3 = this.v;
                            if ((charSequence3 instanceof Spanned) && (nnVarArr = (nn[]) ((Spanned) charSequence3).getSpans(0, charSequence3.length(), nn.class)) != null && nnVarArr.length == 1) {
                                this.n = nnVarArr[0].document;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (this.n == null && this.o == null) {
            o0(null);
            return;
        }
        if (G4()) {
            this.D = 13;
        } else if (V2()) {
            this.D = 15;
        } else {
            this.D = 1000;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0093, code lost:
    
        if (r10 > 0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qoc H0() {
        w1g w1gVar;
        long j;
        qoc qocVar;
        TLRPC.Message message = this.k;
        if (message == null) {
            return null;
        }
        if (this.M2 && (qocVar = message.translatedRichMessage) != null) {
            return qocVar;
        }
        if (message.rich_message != null || !(s1(message) instanceof TLRPC.TL_messageMediaWidget)) {
            return this.k.rich_message;
        }
        qoc qocVar2 = this.A2;
        if (qocVar2 != null) {
            return qocVar2;
        }
        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) s1(this.k);
        ConcurrentHashMap concurrentHashMap = z1g.a;
        String str = "tg-widget:" + this.K1 + "/" + E0(this.k) + "/" + this.k.id + "/" + Arrays.hashCode(tL_messageMediaWidget.payload);
        ConcurrentHashMap concurrentHashMap2 = z1g.a;
        w1g w1gVar2 = (w1g) concurrentHashMap2.get(str);
        if (w1gVar2 == null) {
            int i = this.K1;
            long E0 = E0(this.k);
            TLRPC.Message message2 = this.k;
            int i2 = message2.id;
            long j2 = message2.via_bot_id;
            if (j2 == 0) {
                zhc zhcVar = message2.fwd_from;
                if (zhcVar != null) {
                    ukc ukcVar = zhcVar.from_id;
                    if (ukcVar instanceof llc) {
                        j2 = ukcVar.user_id;
                    }
                    j = 0;
                } else {
                    j2 = d1();
                }
                w1gVar = new w1g(str, i, E0, i2, j, tL_messageMediaWidget, false);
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
                if (((w1g) concurrentHashMap2.putIfAbsent(str, w1gVar)) == null) {
                    cn7 c0 = cn7.c0(w1gVar.b);
                    c0.a.b(new jxf(c0, w1gVar, (byte) 15));
                }
            }
            j = j2;
            w1gVar = new w1g(str, i, E0, i2, j, tL_messageMediaWidget, false);
            if (!z.a()) {
            }
            if (((w1g) concurrentHashMap2.putIfAbsent(str, w1gVar)) == null) {
            }
        } else if (w1gVar2.t != tL_messageMediaWidget) {
            nm.h3(new jxf(w1gVar2, tL_messageMediaWidget, (byte) 14));
        }
        qoc n = z1g.n(str);
        this.A2 = n;
        return n;
    }

    public final boolean H2() {
        iic iicVar = this.k.reactions;
        return (iicVar == null || iicVar.results.isEmpty()) ? false : true;
    }

    public final ne7 H5() {
        TLRPC.Message message;
        dc7 dc7Var = this.C;
        if (dc7Var != null && (message = dc7Var.k) != null) {
            zuc zucVar = message.suggested_post;
            if (zucVar != null) {
                return ne7.b(zucVar);
            }
            aec aecVar = message.action;
            if (aecVar instanceof lhc) {
                return new ne7(uk.m(((lhc) aecVar).price), r3.schedule_date);
            }
        }
        return null;
    }

    public final void I(int[] iArr) {
        TextPaint textPaint;
        Integer valueOf = iArr == null ? null : Integer.valueOf(iArr[0]);
        if (valueOf == null || valueOf.intValue() < 1 || this.k == null || F2()) {
            CharSequence charSequence = this.v;
            nn[] nnVarArr = (nn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), nn.class);
            if (nnVarArr == null || nnVarArr.length <= 0) {
                this.R1 = 0;
                return;
            }
            this.R1 = nnVarArr.length;
            for (int i = 0; i < nnVarArr.length; i++) {
                nnVarArr[i].replaceFontMetrics(yle.i2.getFontMetricsInt(), (int) (yle.i2.getTextSize() + nm.M(4.0f)), -1);
                nnVarArr[i].full = false;
            }
            return;
        }
        CharSequence charSequence2 = this.v;
        lz3[] lz3VarArr = (lz3[]) ((Spannable) charSequence2).getSpans(0, charSequence2.length(), lz3.class);
        CharSequence charSequence3 = this.v;
        nn[] nnVarArr2 = (nn[]) ((Spannable) charSequence3).getSpans(0, charSequence3.length(), nn.class);
        this.P1 = Math.max(valueOf.intValue(), (lz3VarArr == null ? 0 : lz3VarArr.length) + (nnVarArr2 == null ? 0 : nnVarArr2.length));
        this.R1 = nnVarArr2 == null ? 0 : nnVarArr2.length;
        this.Q1 = 0;
        if (nnVarArr2 != null) {
            for (nn nnVar : nnVarArr2) {
                if (!nnVar.standard) {
                    this.Q1++;
                }
            }
        }
        int i2 = this.P1;
        boolean z = (i2 - (lz3VarArr == null ? 0 : lz3VarArr.length)) - (nnVarArr2 == null ? 0 : nnVarArr2.length) > 0;
        this.O1 = z;
        if (i2 == 0 || z) {
            if (nnVarArr2 == null || nnVarArr2.length <= 0) {
                return;
            }
            for (int i3 = 0; i3 < nnVarArr2.length; i3++) {
                nnVarArr2[i3].replaceFontMetrics(yle.i2.getFontMetricsInt(), (int) (yle.i2.getTextSize() + nm.M(4.0f)), -1);
                nnVarArr2[i3].full = false;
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
                TextPaint[] textPaintArr = yle.s2;
                textPaint = z2 ? textPaintArr[0] : textPaintArr[2];
                i5 = 1;
                break;
            case 3:
                TextPaint[] textPaintArr2 = yle.s2;
                textPaint = z2 ? textPaintArr2[1] : textPaintArr2[3];
                i5 = 1;
                break;
            case 4:
                TextPaint[] textPaintArr3 = yle.s2;
                textPaint = z2 ? textPaintArr3[2] : textPaintArr3[4];
                i5 = 1;
                break;
            case 5:
                TextPaint[] textPaintArr4 = yle.s2;
                if (z2) {
                    textPaint = textPaintArr4[3];
                    break;
                } else {
                    textPaint = textPaintArr4[5];
                    break;
                }
            case 6:
                TextPaint[] textPaintArr5 = yle.s2;
                if (z2) {
                    textPaint = textPaintArr5[4];
                    break;
                } else {
                    textPaint = textPaintArr5[5];
                    break;
                }
            default:
                int i6 = this.P1 > 9 ? 0 : -1;
                textPaint = yle.s2[5];
                i5 = i6;
                break;
        }
        int textSize = (int) (textPaint.getTextSize() + nm.M(4.0f));
        if (lz3VarArr != null && lz3VarArr.length > 0) {
            for (lz3 lz3Var : lz3VarArr) {
                lz3Var.a = textPaint.getFontMetricsInt();
                lz3Var.c = textSize;
            }
        }
        if (nnVarArr2 == null || nnVarArr2.length <= 0) {
            return;
        }
        for (int i7 = 0; i7 < nnVarArr2.length; i7++) {
            nnVarArr2[i7].replaceFontMetrics(textPaint.getFontMetricsInt(), textSize, i5);
            nnVarArr2[i7].full = true;
        }
    }

    public final TLRPC.Document I0() {
        xff xffVar;
        TLRPC.Document document = this.n;
        return document != null ? document : (!P2(true) || (xffVar = this.p3) == null) ? J0(this.k) : xffVar.g;
    }

    public final long I1() {
        if (this.D != 17) {
            return 0L;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return ((TLRPC.TL_messageMediaPoll) s1).poll.id;
        }
        return 0L;
    }

    public final boolean I2() {
        nic nicVar = this.k.replies;
        return nicVar != null && nicVar.replies > 0;
    }

    public final boolean I3() {
        return this.D == 26;
    }

    public final boolean J() {
        CharSequence charSequence;
        int i = this.D;
        if ((i == 0 || i == 19 || i == 36) && this.k.peer_id != null && (charSequence = this.v) != null && (charSequence.length() != 0 || this.Z1)) {
            if (this.S1) {
                int F1 = (!nm.S1() || this.T == 0) ? F1() : nm.M(530.0f);
                TextPaint textPaint = yle.i2;
                float textSize = textPaint != null ? textPaint.getTextSize() : 0.0f;
                if (Math.abs(this.T1 - F1) > (this.D == 36 ? 0 : nm.M(52.0f)) || this.U1 != nm.p || this.X1 != textSize || this.V1 != apa.B0 || this.W1 != A0()) {
                    this.S1 = false;
                }
            }
            if (!this.S1) {
                this.S1 = true;
                k2d b2 = D3() ? mk7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id)) : null;
                TextPaint textPaint2 = s1(this.k) instanceof TLRPC.TL_messageMediaGame ? yle.r2 : yle.i2;
                int[] iArr = i() ? new int[1] : null;
                CharSequence m = oz3.m(this.v, textPaint2.getFontMetricsInt(), false, iArr, 0);
                this.v = m;
                Spannable P5 = P5(m, textPaint2.getFontMetricsInt());
                this.v = P5;
                if (iArr != null && iArr[0] > 1) {
                    S5(P5, iArr);
                }
                I(iArr);
                H();
                b6();
                o0(b2);
                if (this.z != null) {
                    this.z = null;
                    l0();
                }
                return true;
            }
        }
        return false;
    }

    public final boolean J2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        return (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof xhc)) ? false : true;
    }

    public final boolean J3() {
        return I3() || K3();
    }

    public final void K() {
        L(true);
    }

    public final boolean K3() {
        return this.D == 28;
    }

    public final boolean K4() {
        return this.l != null;
    }

    public final void L(boolean z) {
        int i;
        xff xffVar;
        File P;
        this.y0 = false;
        this.z0 = false;
        int i2 = this.D;
        int i3 = this.K1;
        if (i2 == 20) {
            yhc yhcVar = (yhc) this.k.media.extended_media.get(0);
            if (yhcVar.thumb != null) {
                pg4.I(i3);
                File M = pg4.M(yhcVar.thumb, null, z, true);
                if (!this.z0) {
                    this.z0 = ch4.e(M) || (yhcVar.thumb instanceof TLRPC.TL_photoStrippedSize);
                }
            }
        } else if (i2 == 1 && pg4.y(this.p0, nm.b1(true), false, null, false) != null) {
            pg4.I(i3);
            File P2 = pg4.P(this.k, false, z);
            if (C5()) {
                this.z0 = ch4.e(new File(P2.getAbsolutePath() + ".enc"));
            }
            if (!this.z0) {
                this.z0 = ch4.e(P2);
            }
        }
        if ((!this.z0 && this.D == 8) || (i = this.D) == 3 || i == 9 || i == 2 || i == 14 || i == 5) {
            String str = this.k.attachPath;
            if (str != null && str.length() > 0) {
                this.y0 = ch4.e(new File(this.k.attachPath));
            }
            if (!this.y0) {
                if (this.D == 3 && C5() && R3() && L0() != null) {
                    pg4.I(i3);
                    P = pg4.M(L0(), null, true, z);
                } else {
                    pg4.I(i3);
                    P = pg4.P(this.k, false, z);
                }
                if ((this.D == 3 && C5()) || g5() || t4()) {
                    this.z0 = ch4.e(new File(P.getAbsolutePath() + ".enc"));
                }
                if (!this.z0) {
                    this.z0 = ch4.e(P);
                }
            }
        }
        if (!this.z0) {
            TLRPC.Document L0 = L0();
            if (L0 == null) {
                int i4 = this.D;
                if (i4 == 0) {
                    TLRPC.PhotoSize y = pg4.y(this.p0, nm.b1(false), false, null, false);
                    if (y == null) {
                        return;
                    }
                    pg4.I(i3);
                    this.z0 = ch4.e(pg4.M(y, null, true, z));
                } else if (i4 == 11) {
                    TLRPC.Photo photo = this.k.action.photo;
                    if (photo == null || photo.video_sizes.isEmpty()) {
                        return;
                    }
                    pg4.I(i3);
                    this.z0 = ch4.e(pg4.M(photo.video_sizes.get(0), null, true, z));
                }
            } else if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && s1(this.k).webpage != null && "telegram_background".equals(s1(this.k).webpage.type)) {
                pg4.I(i3);
                this.z0 = ch4.e(pg4.M(L0, null, true, z));
            } else {
                pg4.I(i3);
                this.z0 = ch4.e(pg4.M(L0, null, false, z));
            }
        }
        u6(z);
        if (this.z0 || !Boolean.TRUE.equals(this.m3) || (xffVar = this.p3) == null) {
            return;
        }
        this.z0 = xffVar.b();
    }

    public final TLRPC.Document L0() {
        TLRPC.Document document = this.n;
        return document != null ? document : J0(this.k);
    }

    public float L1() {
        return 0.0f;
    }

    public final boolean L2() {
        int i;
        if (h1() == 0) {
            return false;
        }
        ArrayList arrayList = this.p0;
        return !(arrayList == null || arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || W3() || i3();
    }

    public final boolean L3() {
        return C4() && !mk7.w1(this.K1).l5();
    }

    public final boolean L4() {
        TLRPC.Message message = this.k;
        return message != null && (message.media instanceof TLRPC.TL_messageMediaStory);
    }

    public final String M0() {
        return pg4.D(L0());
    }

    public final boolean M2() {
        int i;
        if (h1() == 0) {
            return false;
        }
        ArrayList arrayList = this.p0;
        return !(arrayList == null || arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || i == 14 || i == 9;
    }

    public final boolean M3() {
        zhc zhcVar = this.k.fwd_from;
        return zhcVar != null && zhcVar.imported;
    }

    public final boolean M4() {
        return this.D == 24 && !u3();
    }

    public final boolean M5() {
        if (!g5() && I0() != null && ow9.i.contains(I0().mime_type) && I0().size < (mk7.w1(this.K1).r4.j1.f() << 1)) {
            for (int i = 0; i < I0().attributes.size(); i++) {
                u0c u0cVar = I0().attributes.get(i);
                if ((u0cVar instanceof TLRPC.TL_documentAttributeAudio) && u0cVar.duration < 5.0d) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean N2() {
        dc7 dc7Var;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.Message message = this.k;
        if ((message == null || (messageReplyHeader = message.reply_to) == null || !messageReplyHeader.forum_topic || messageReplyHeader.reply_to_msg_id != messageReplyHeader.reply_to_top_id) && (dc7Var = this.C) != null) {
            TLRPC.Message message2 = dc7Var.k;
            if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                aec aecVar = message2.action;
                if (!(aecVar instanceof qfc) && !(aecVar instanceof qhc)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean N3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
    }

    public final boolean N4() {
        if (this.g) {
            return true;
        }
        Boolean bool = this.h;
        if (bool != null) {
            return bool.booleanValue();
        }
        ukc ukcVar = this.k.peer_id;
        if (ukcVar != null) {
            long j = ukcVar.channel_id;
            if (j != 0) {
                bxb x0 = x0(null, null, j);
                if (x0 == null) {
                    return false;
                }
                boolean z = x0.megagroup;
                this.h = Boolean.valueOf(z);
                return z;
            }
        }
        this.h = Boolean.FALSE;
        return false;
    }

    public final void O(dc7 dc7Var) {
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.ReactionCount> arrayList2;
        iic iicVar;
        this.m1 = dc7Var.m1;
        TLRPC.Message message = this.k;
        message.premiumEffectWasPlayed = dc7Var.k.premiumEffectWasPlayed;
        this.R = dc7Var.R;
        this.Y1 = dc7Var.Y1;
        iic iicVar2 = message.reactions;
        int i = 0;
        if (iicVar2 != null && (arrayList2 = iicVar2.results) != null && !arrayList2.isEmpty() && (iicVar = dc7Var.k.reactions) != null && iicVar.results != null) {
            for (int i2 = 0; i2 < this.k.reactions.results.size(); i2++) {
                TLRPC.ReactionCount reactionCount = this.k.reactions.results.get(i2);
                for (int i3 = 0; i3 < dc7Var.k.reactions.results.size(); i3++) {
                    TLRPC.ReactionCount reactionCount2 = dc7Var.k.reactions.results.get(i3);
                    if (bf9.g(reactionCount.reaction, reactionCount2.reaction)) {
                        reactionCount.lastDrawnPosition = reactionCount2.lastDrawnPosition;
                    }
                }
            }
        }
        boolean z = dc7Var.N0;
        this.N0 = z;
        TLRPC.Message message2 = this.k;
        TLRPC.Message message3 = dc7Var.k;
        message2.replyStory = message3.replyStory;
        TLRPC.MessageMedia messageMedia2 = message2.media;
        if (messageMedia2 != null && (messageMedia = message3.media) != null) {
            messageMedia2.storyItem = messageMedia.storyItem;
        }
        if (!z || (arrayList = this.C2) == null) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zb7) obj).y.clear();
        }
    }

    public final boolean O2() {
        return P2(true);
    }

    public final boolean O3() {
        d5d d5dVar = (this.G0 || this.P2 || !(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || !(s1(this.k).webpage instanceof e5d)) ? null : s1(this.k).webpage;
        String str = d5dVar != null ? d5dVar.type : null;
        if (d5dVar != null && TextUtils.isEmpty(d5dVar.description) && TextUtils.isEmpty(d5dVar.title)) {
            return false;
        }
        return "app".equals(str) || "profile".equals(str) || "article".equals(str) || "telegram_bot".equals(str) || "telegram_botinvite".equals(str) || "telegram_user".equals(str) || "telegram_channel".equals(str) || "telegram_megagroup".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str);
    }

    public final void P(int i, lub lubVar, ArrayList arrayList, HashMap hashMap, boolean z) {
        String str = this.W;
        if (((ArrayList) hashMap.get(str)) == null) {
            hashMap.put(str, new ArrayList());
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = fj6.u(lubVar.date, false);
            tL_message.id = 0;
            tL_message.date = lubVar.date;
            dc7 dc7Var = new dc7(i, tL_message, false, false);
            dc7Var.D = 10;
            dc7Var.U = vb2.b;
            dc7Var.l0 = true;
            if (z) {
                arrayList.add(0, dc7Var);
            } else {
                arrayList.add(dc7Var);
            }
        }
    }

    public final double P0() {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        double d = this.k0;
        if (d > 0.0d) {
            return d;
        }
        TLRPC.Document L0 = L0();
        if (L0 == null && this.D == 23 && (storyItem = s1(this.k).storyItem) != null && (messageMedia = storyItem.media) != null) {
            L0 = messageMedia.document;
        }
        if (L0 == null) {
            return 0.0d;
        }
        int i = this.j0;
        if (i > 0) {
            return i;
        }
        for (int i2 = 0; i2 < L0.attributes.size(); i2++) {
            u0c u0cVar = L0.attributes.get(i2);
            if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                double d2 = u0cVar.duration;
                this.k0 = d2;
                return d2;
            }
            if (u0cVar instanceof b1c) {
                double d3 = u0cVar.duration;
                this.k0 = d3;
                return d3;
            }
        }
        return this.j0;
    }

    public final cic P1() {
        ArrayList<cic> arrayList;
        iic iicVar = this.k.reactions;
        if (iicVar == null || (arrayList = iicVar.recent_reactions) == null || arrayList.isEmpty()) {
            return null;
        }
        return this.k.reactions.recent_reactions.get(0);
    }

    public final boolean P2(boolean z) {
        TLRPC.MessageMedia messageMedia;
        ArrayList X;
        if (this.m3 == null) {
            try {
                TLRPC.Message message = this.k;
                if (message == null || (messageMedia = message.media) == null || messageMedia.document == null || messageMedia.alt_documents.isEmpty()) {
                    this.m3 = Boolean.FALSE;
                    return false;
                }
                int i = this.K1;
                TLRPC.Message message2 = this.k;
                TLRPC.MessageMedia messageMedia2 = message2 != null ? message2.media : null;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    X = yff.X(i, messageMedia2.document, messageMedia2.alt_documents, 0, z);
                } else {
                    int i2 = yff.s0;
                    X = new ArrayList();
                }
                this.n3 = X;
                this.m3 = Boolean.valueOf(X.size() > 1);
                this.p3 = yff.a0(this.n3);
                this.q3 = yff.b0(this.n3);
                this.r3 = yff.O(this.n3);
            } catch (Exception e) {
                ug4.g(e, true);
                this.m3 = Boolean.FALSE;
            }
        }
        return this.m3.booleanValue();
    }

    public final boolean P3(long j) {
        nic nicVar = this.k.replies;
        if (nicVar != null) {
            return j == 0 || nicVar.channel_id == j;
        }
        return false;
    }

    public final Spannable P5(CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        return Q5(charSequence, S0(), fontMetricsInt, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        if (Y4(r6.document) != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
    
        if ((((yhc) r6).flags & 4) != 0) goto L42;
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
    public final void Q(boolean z) {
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
        ydf ydfVar = this.r0;
        boolean z4 = ydfVar != null && ydfVar.P;
        TLRPC.Message message2 = this.k;
        if (message2.message == null) {
            return;
        }
        if ((message2.id >= 0 && !m3()) || this.k.params == null) {
            return;
        }
        TLRPC.MessageMedia r1 = r1(this);
        if (!z && !Z4(this.k) && !Z3() && !u4() && !a5()) {
            if ((r1 instanceof TLRPC.TL_messageMediaPaidMedia) && r1.extended_media.size() == 1) {
                whc whcVar = r1.extended_media.get(0);
                if (whcVar instanceof xhc) {
                    TLRPC.MessageMedia messageMedia = ((xhc) whcVar).media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    }
                } else if (whcVar instanceof yhc) {
                }
                if (!z2 && (r1 instanceof TLRPC.TL_messageMediaPoll)) {
                    str5 = this.k.params.get("pollMediaIndex");
                    if (str5 != null) {
                        try {
                            parseInt = Integer.parseInt(str5);
                        } catch (Throwable unused) {
                        }
                        f = mr8.f((TLRPC.TL_messageMediaPoll) r1, parseInt);
                        if (f != null && Y4(f.document)) {
                            z2 = true;
                        }
                    }
                    parseInt = -1;
                    f = mr8.f((TLRPC.TL_messageMediaPoll) r1, parseInt);
                    if (f != null) {
                        z2 = true;
                    }
                }
                str = this.k.params.get("ve");
                if (str != null && z2) {
                    ydf ydfVar2 = new ydf();
                    this.r0 = ydfVar2;
                    if (str.length() >= 6) {
                        try {
                            String[] split = str.split("_");
                            if (split.length >= 12) {
                                ydfVar2.a = Long.parseLong(split[1]);
                                ydfVar2.b = Long.parseLong(split[2]);
                                ydfVar2.g = Integer.parseInt(split[3]);
                                ydfVar2.h = Integer.parseInt(split[4]);
                                ydfVar2.i = Integer.parseInt(split[5]);
                                ydfVar2.m = Integer.parseInt(split[6]);
                                ydfVar2.k = Integer.parseInt(split[7]);
                                ydfVar2.l = Integer.parseInt(split[8]);
                                ydfVar2.w = Long.parseLong(split[9]);
                                ydfVar2.n = Integer.parseInt(split[10]);
                                ydfVar2.p = Long.parseLong(split[11]);
                                ydfVar2.u = ydfVar2.m == -1;
                                if (split[12].startsWith("-")) {
                                    String substring = split[12].substring(1);
                                    if (substring.length() > 0) {
                                        SerializedData serializedData = new SerializedData(Utilities.w(substring));
                                        int readInt32 = serializedData.readInt32(false);
                                        if (readInt32 >= 3) {
                                            str3 = "_";
                                            ydfVar2.c = serializedData.readInt64(false);
                                            ydfVar2.j = serializedData.readInt32(false);
                                        } else {
                                            str3 = "_";
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            dw6 dw6Var = new dw6();
                                            ydfVar2.B = dw6Var;
                                            dw6Var.a = serializedData.readFloat(false);
                                            if (readInt32 >= 5) {
                                                ydfVar2.B.b = serializedData.readFloat(false);
                                            }
                                            ydfVar2.B.c = serializedData.readFloat(false);
                                            ydfVar2.B.d = serializedData.readFloat(false);
                                            ydfVar2.B.e = serializedData.readFloat(false);
                                            ydfVar2.B.f = serializedData.readFloat(false);
                                            ydfVar2.B.g = serializedData.readFloat(false);
                                            ydfVar2.B.h = serializedData.readInt32(false);
                                            ydfVar2.B.i = serializedData.readInt32(false);
                                            ydfVar2.B.j = serializedData.readFloat(false);
                                            ydfVar2.B.k = serializedData.readFloat(false);
                                            ydfVar2.B.l = serializedData.readFloat(false);
                                            ydfVar2.B.m = serializedData.readFloat(false);
                                            ydfVar2.B.n = serializedData.readInt32(false);
                                            ydfVar2.B.o = serializedData.readFloat(false);
                                            ydfVar2.B.q = serializedData.readFloat(false);
                                            ydfVar2.B.r = new PointF(serializedData.readFloat(false), serializedData.readFloat(false));
                                            ydfVar2.B.s = serializedData.readFloat(false);
                                            ydfVar2.B.t = serializedData.readFloat(false);
                                            int i2 = 0;
                                            while (i2 < 4) {
                                                dw6 dw6Var2 = ydfVar2.B;
                                                zi8 zi8Var = i2 == 0 ? (zi8) dw6Var2.p.b : i2 == 1 ? (zi8) dw6Var2.p.c : i2 == 2 ? (zi8) dw6Var2.p.d : (zi8) dw6Var2.p.e;
                                                zi8Var.a = serializedData.readFloat(false);
                                                zi8Var.b = serializedData.readFloat(false);
                                                zi8Var.c = serializedData.readFloat(false);
                                                zi8Var.d = serializedData.readFloat(false);
                                                zi8Var.e = serializedData.readFloat(false);
                                                i2++;
                                            }
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            ydfVar2.C = new String(serializedData.readByteArray(false));
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            int readInt322 = serializedData.readInt32(false);
                                            ydfVar2.H = new ArrayList(readInt322);
                                            for (int i3 = 0; i3 < readInt322; i3++) {
                                                ydfVar2.H.add(new wdf(serializedData, false, false));
                                            }
                                            ydfVar2.J = serializedData.readByte(false) == 1;
                                        }
                                        if (readInt32 >= 2 && serializedData.readByte(false) != 0) {
                                            tv6 tv6Var = new tv6();
                                            ydfVar2.I = tv6Var;
                                            tv6Var.a = serializedData.readFloat(false);
                                            ydfVar2.I.b = serializedData.readFloat(false);
                                            ydfVar2.I.e = serializedData.readFloat(false);
                                            ydfVar2.I.f = serializedData.readFloat(false);
                                            ydfVar2.I.c = serializedData.readFloat(false);
                                            ydfVar2.I.d = serializedData.readFloat(false);
                                            ydfVar2.I.i = serializedData.readInt32(false);
                                            ydfVar2.I.j = serializedData.readInt32(false);
                                            ydfVar2.I.k = serializedData.readInt32(false);
                                            if (readInt32 >= 4) {
                                                ydfVar2.I.l = serializedData.readBool(false);
                                            }
                                        }
                                        if (readInt32 >= 6) {
                                            serializedData.readInt32(false);
                                        }
                                        if (readInt32 >= 7) {
                                            ydfVar2.K = serializedData.readBool(false);
                                            ydfVar2.a0 = serializedData.readBool(false);
                                        }
                                        if (readInt32 >= 8 && serializedData.readByte(false) != 0) {
                                            ydfVar2.D = new String(serializedData.readByteArray(false));
                                        }
                                        if (readInt32 >= 9) {
                                            ydfVar2.v = serializedData.readFloat(false);
                                        }
                                        if (readInt32 >= 10) {
                                            ydfVar2.O = serializedData.readBool(false);
                                        }
                                        if (readInt32 >= 11 && serializedData.readInt32(false) == -559038737) {
                                            ydfVar2.M = new vm2(serializedData.readString(false));
                                            ydfVar2.N = new ArrayList();
                                            for (int i4 = 0; i4 < ydfVar2.M.e.size(); i4++) {
                                                xdf xdfVar = new xdf();
                                                xdfVar.r = (um2) ydfVar2.M.e.get(i4);
                                                xdfVar.readParams(serializedData, false);
                                                ydfVar2.N.add(xdfVar);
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
                                    if (ydfVar2.o == null) {
                                        ydfVar2.o = split[i];
                                        str4 = str3;
                                    } else {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(ydfVar2.o);
                                        str4 = str3;
                                        sb.append(str4);
                                        sb.append(split[i]);
                                        ydfVar2.o = sb.toString();
                                    }
                                    i++;
                                    str3 = str4;
                                }
                            }
                            this.r0.s = u4();
                            this.r0.P = z4;
                        } catch (Exception e) {
                            ug4.g(e, true);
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
                f = mr8.f((TLRPC.TL_messageMediaPoll) r1, parseInt);
                if (f != null) {
                }
            }
            str = this.k.params.get("ve");
            if (str != null) {
                ydf ydfVar22 = new ydf();
                this.r0 = ydfVar22;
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

    public final ksb Q0() {
        TLRPC.Message message = this.k;
        if (message == null || (message.flags2 & 4) == 0) {
            return null;
        }
        return mk7.w1(this.K1).b1(this.k.effect);
    }

    public final int Q1() {
        TLRPC.Message message = this.k;
        int i = message.realId;
        return i != 0 ? i : message.id;
    }

    public final boolean Q2() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return i5((TLRPC.TL_messageMediaPoll) s1);
        }
        return false;
    }

    public final boolean Q3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaGeoLive;
    }

    public final boolean Q4() {
        return this.D == 17 && (s1(this.k) instanceof TLRPC.TL_messageMediaToDo);
    }

    public final void R() {
        if (this.p0 != null) {
            if ((apa.o() == 2 || B2()) && this.I1 == null) {
                try {
                    String str = u4() ? "br" : "b";
                    int size = this.p0.size();
                    for (int i = 0; i < size; i++) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.p0.get(i);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            this.I1 = new BitmapDrawable(a.b.getResources(), zt5.B(str, photoSize.bytes));
                            return;
                        }
                    }
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
            }
        }
    }

    public final long R0() {
        TLRPC.Message message = this.k;
        if (message == null || (message.flags2 & 4) == 0) {
            return 0L;
        }
        return message.effect;
    }

    public final int R1() {
        nic nicVar = this.k.replies;
        if (nicVar != null) {
            return nicVar.replies;
        }
        return 0;
    }

    public final boolean R2() {
        return S2() && T2(I0());
    }

    public final boolean R3() {
        TLRPC.MessageMedia r1 = r1(this);
        return r1 != null && r1.live_photo;
    }

    public final ArrayList S0() {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message = this.k;
        if (message == null) {
            return null;
        }
        boolean z = this.N2;
        boolean z2 = this.M2;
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

    public final int S1() {
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader != null) {
            return messageReplyHeader.reply_to_msg_id;
        }
        return 0;
    }

    public final boolean S2() {
        return (this.n == null && this.o == null) ? false : true;
    }

    public final boolean S4() {
        return C() && !this.k.voiceTranscriptionExpanded;
    }

    public final void S5(Spannable spannable, int[] iArr) {
        boolean z;
        CharSequence charSequence;
        if (nu8.B(spannable)) {
            lz3[] lz3VarArr = (lz3[]) spannable.getSpans(0, spannable.length(), lz3.class);
            nn[] nnVarArr = (nn[]) spannable.getSpans(0, spannable.length(), nn.class);
            if (lz3VarArr != null) {
                if ((iArr[0] - lz3VarArr.length) - (nnVarArr == null ? 0 : nnVarArr.length) <= 0) {
                    for (int i = 0; i < lz3VarArr.length; i++) {
                        String str = lz3VarArr[i].d;
                        if (oz3.b(str)) {
                            z = true;
                            charSequence = str.subSequence(0, str.length() - 2);
                        } else {
                            z = false;
                            charSequence = str;
                        }
                        TLRPC.Document W = zz6.e0(this.K1).W(charSequence);
                        if (W != null) {
                            int spanStart = spannable.getSpanStart(lz3VarArr[i]);
                            int spanEnd = spannable.getSpanEnd(lz3VarArr[i]);
                            spannable.removeSpan(lz3VarArr[i]);
                            nn nnVar = new nn(W, lz3VarArr[i].a);
                            nnVar.standard = true;
                            nnVar.invert = z;
                            spannable.setSpan(nnVar, spanStart, spanEnd, 33);
                        }
                    }
                }
            }
        }
    }

    public final int T0() {
        if (q3(this.k)) {
            return T(this.k.id);
        }
        return 0;
    }

    public final CharSequence T1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence J5;
        TLRPC.Message message = this.k;
        if (message == null) {
            return "";
        }
        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
        int i = this.K1;
        if (messageReplyHeader == null) {
            boolean y = gj3.y(E0(message));
            TLRPC.Message message2 = this.k;
            if (y) {
                J5 = I5(i, E0(message2));
                charSequence2 = J5;
                charSequence = null;
            } else {
                charSequence = I5(i, E0(message2));
                charSequence2 = null;
            }
        } else {
            if (messageReplyHeader.reply_from != null) {
                ukc ukcVar = messageReplyHeader.reply_to_peer_id;
                boolean z = ukcVar == null || gj3.n(ukcVar) != E0(this.k);
                zhc zhcVar = this.k.reply_to.reply_from;
                ukc ukcVar2 = zhcVar.from_id;
                if (ukcVar2 == null) {
                    ukc ukcVar3 = zhcVar.saved_from_peer;
                    if (ukcVar3 != null) {
                        if (ukcVar3 instanceof llc) {
                            charSequence = J5(i, ukcVar3, z);
                        } else {
                            J5 = J5(i, ukcVar3, z);
                            charSequence2 = J5;
                            charSequence = null;
                        }
                    } else if (!TextUtils.isEmpty(zhcVar.from_name)) {
                        charSequence = z ? new SpannableStringBuilder(x6()).append((CharSequence) " ").append((CharSequence) this.k.reply_to.reply_from.from_name) : new SpannableStringBuilder(this.k.reply_to.reply_from.from_name);
                    }
                    charSequence2 = null;
                } else if (ukcVar2 instanceof llc) {
                    charSequence = J5(i, ukcVar2, z);
                    charSequence2 = null;
                } else {
                    J5 = J5(i, ukcVar2, z);
                    charSequence2 = J5;
                    charSequence = null;
                }
            }
            charSequence = null;
            charSequence2 = null;
        }
        ukc ukcVar4 = this.k.reply_to.reply_to_peer_id;
        if (ukcVar4 != null && gj3.n(ukcVar4) != E0(this.k)) {
            ukc ukcVar5 = this.k.reply_to.reply_to_peer_id;
            boolean z2 = ukcVar5 instanceof llc;
            if (z2) {
                charSequence = J5(i, ukcVar5, true);
            } else {
                charSequence2 = J5(i, ukcVar5, !z2);
            }
        }
        dc7 dc7Var = this.C;
        if (dc7Var != null) {
            if (gj3.y(dc7Var.Z1())) {
                if (charSequence2 == null) {
                    charSequence2 = I5(i, this.C.Z1());
                }
            } else if (charSequence == null) {
                charSequence = I5(i, this.C.Z1());
            }
        }
        return charSequence2 != null ? charSequence != null ? new SpannableStringBuilder(charSequence).append((CharSequence) " ").append(charSequence2) : charSequence2 : charSequence != null ? charSequence : fj6.M0(2131748415, null);
    }

    public final boolean T3() {
        return U3(this.k, true);
    }

    public final boolean T4() {
        TLRPC.Message message = this.k;
        return message != null && message.unread;
    }

    public final boolean U(dc7 dc7Var) {
        return dc7Var != null && j1() == dc7Var.j1() && E0(this.k) == E0(dc7Var.k);
    }

    public final String U0() {
        String W0 = W0();
        int lastIndexOf = W0.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? W0.substring(lastIndexOf + 1) : null;
        if (substring == null || substring.length() == 0) {
            substring = I0().mime_type;
        }
        if (substring == null) {
            substring = "";
        }
        return substring.toUpperCase();
    }

    public final int U1(boolean z) {
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader == null) {
            return 0;
        }
        if (z && (messageReplyHeader.flags & 2) > 0 && messageReplyHeader.reply_to_top_id == 0) {
            return 1;
        }
        return messageReplyHeader.reply_to_top_id;
    }

    public final boolean U2() {
        return this.D == 19;
    }

    public final boolean U4() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaUnsupported;
    }

    public final CharSequence U5(String str, ArrayList arrayList, AbstractMap abstractMap, sp6 sp6Var) {
        if (TextUtils.indexOf(str, "un2") < 0) {
            return str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        for (int i = 0; i < arrayList.size(); i++) {
            k2d k2dVar = abstractMap != null ? (k2d) abstractMap.get(arrayList.get(i)) : sp6Var != null ? (k2d) sp6Var.f(((Long) arrayList.get(i)).longValue()) : null;
            if (k2dVar == null) {
                k2dVar = mk7.w1(this.K1).b2((Long) arrayList.get(i));
            }
            if (k2dVar != null) {
                String r = faf.r(k2dVar);
                int length = spannableStringBuilder.length();
                if (spannableStringBuilder.length() != 0) {
                    spannableStringBuilder.append((CharSequence) ", ");
                }
                spannableStringBuilder.append((CharSequence) r);
                spannableStringBuilder.setSpan(new a7f(String.valueOf(k2dVar.id)), length, r.length() + length, 33);
            }
        }
        return TextUtils.replace(str, new String[]{"un2"}, new CharSequence[]{spannableStringBuilder});
    }

    public final x2c V0() {
        x2c x2cVar;
        jc4 b = jc4.b(this.K1);
        LongSparseArray longSparseArray = b.c;
        LongSparseArray longSparseArray2 = b.b;
        TLRPC.Message message = this.k;
        if (message == null || (x2cVar = message.factcheck) == null) {
            return null;
        }
        if (!x2cVar.need_check) {
            if (longSparseArray2.get(x2cVar.hash) == null) {
                x2c x2cVar2 = this.k.factcheck;
                longSparseArray2.put(x2cVar2.hash, x2cVar2);
                x2c x2cVar3 = this.k.factcheck;
                int i = b.a;
                if (x2cVar3 != null) {
                    cn7 c0 = cn7.c0(i);
                    c0.a.b(new c04(c0, x2cVar3, (byte) 14));
                    if (!b.f) {
                        b.f = true;
                        cn7 c02 = cn7.c0(i);
                        c02.a.b(new rk7(c02, (byte) 9));
                    }
                }
            }
            return this.k.factcheck;
        }
        long E0 = E0(message);
        int j1 = j1();
        long j = this.k.factcheck.hash;
        ic4 ic4Var = new ic4(E0, j1, j);
        if (j1 < 0) {
            return null;
        }
        x2c x2cVar4 = (x2c) longSparseArray2.get(j);
        if (x2cVar4 != null) {
            this.k.factcheck = x2cVar4;
            return x2cVar4;
        }
        if (b.d.contains(ic4Var)) {
            return this.k.factcheck;
        }
        HashMap hashMap = (HashMap) longSparseArray.get(E0);
        if (hashMap == null) {
            hashMap = new HashMap();
            longSparseArray.put(E0, hashMap);
        }
        if (!hashMap.containsKey(ic4Var)) {
            hashMap.put(ic4Var, new xi7(b, ic4Var, this, (byte) 19));
            xy3 xy3Var = b.e;
            nm.r(xy3Var);
            nm.i3(xy3Var, 80L);
        }
        return this.k.factcheck;
    }

    public final boolean V2() {
        int i = this.D;
        if (i != 1000) {
            return i == 15;
        }
        boolean B = gj3.B(E0(this.k));
        if (B && this.k.stickerVerified != 1) {
            return false;
        }
        if (this.o == null || this.n != null) {
            return W2(L0(), (this.n == null && B && !b4()) ? false : true);
        }
        return true;
    }

    public final boolean V3() {
        TLRPC.Message message = this.k;
        return message == null || s1(message) == null || (s1(message) instanceof TLRPC.TL_messageMediaEmpty);
    }

    public final boolean V4() {
        return Z4(this.k);
    }

    public final void V5() {
        this.b0 = 0.0f;
        this.i0 = 0;
        this.g0 = 0.0f;
    }

    public final String W0() {
        return I0() != null ? pg4.t(null, I0()) : X0(this.k);
    }

    public final qz9 W1(int i) {
        b4d p2 = p2();
        if (p2 == null) {
            return null;
        }
        if (i <= 0) {
            i = 30;
        }
        if (this.i3 != p2 || this.j3 != i) {
            this.i3 = p2;
            this.j3 = i;
            b1c V1 = V1(I0());
            this.h3 = V1 != null ? qz9.c(p2, V1.w, V1.h, i) : null;
        }
        return this.h3;
    }

    public final boolean W3() {
        return (!Y3(this.k) || Z4(this.k) || u4()) ? false : true;
    }

    public final boolean W4() {
        TLRPC.Photo photo;
        aec aecVar = this.k.action;
        return (aecVar == null || (photo = aecVar.photo) == null || photo.video_sizes.isEmpty()) ? false : true;
    }

    public final long X1() {
        return Y1(t9f.h(this.K1).e(), this.k);
    }

    public final boolean X4() {
        aec aecVar = this.k.action;
        if ((aecVar instanceof ggc) && aecVar.video) {
            return true;
        }
        return (aecVar instanceof yec) && aecVar.video;
    }

    public final boolean X5(af9 af9Var, boolean z) {
        ukc llcVar;
        ukc llcVar2;
        int i;
        iic iicVar;
        TLRPC.Message message = this.k;
        iic iicVar2 = message.reactions;
        int i2 = this.K1;
        if (iicVar2 == null) {
            message.reactions = new jic();
            TLRPC.Message message2 = this.k;
            message2.reactions.reactions_as_tags = E0(message2) == t9f.h(i2).e();
            this.k.reactions.can_see_list = C3() || D3();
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
                String str = af9Var.f;
                if (str != null) {
                    if (((TLRPC.TL_reactionEmoji) reaction).emoticon.equals(str)) {
                        reactionCount = this.k.reactions.results.get(i4);
                    }
                }
            }
            if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                long j = af9Var.g;
                if (j != 0 && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == j) {
                    reactionCount = this.k.reactions.results.get(i4);
                }
            }
        }
        if (!arrayList.isEmpty() && arrayList.contains(reactionCount) && z) {
            return true;
        }
        mk7 w1 = mk7.w1(i2);
        boolean p = w1.getUserConfig().p();
        ss ssVar = w1.r4;
        int f = (p ? ssVar.F1 : ssVar.E1).f();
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
                    if (G1(this.k.reactions.recent_reactions.get(i7).peer_id) == t9f.h(i2).e() && df9.c(this.k.reactions.recent_reactions.get(i7).reaction, af9Var)) {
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
                    if (G1(this.k.reactions.recent_reactions.get(i11).peer_id) == t9f.h(i2).e() && df9.c(this.k.reactions.recent_reactions.get(i11).reaction, af9Var)) {
                        this.k.reactions.recent_reactions.remove(i11);
                        i11--;
                    }
                    i11++;
                }
            }
        }
        if (reactionCount == null) {
            int Q0 = mk7.w1(i2).Q0(E0(this.k));
            TLRPC.Message message3 = this.k;
            if (message3 == null || (iicVar = message3.reactions) == null) {
                i = 0;
            } else {
                ArrayList<TLRPC.ReactionCount> arrayList2 = iicVar.results;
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
            if (i + 1 > Q0) {
                return false;
            }
            reactionCount = new TLRPC.TL_reactionCount();
            reactionCount.reaction = af9Var.g();
            this.k.reactions.results.add(reactionCount);
        }
        reactionCount.chosen = true;
        reactionCount.count++;
        reactionCount.chosen_order = i3 + 1;
        TLRPC.Message message4 = this.k;
        if (message4.reactions.can_see_list || (message4.dialog_id > 0 && f > 1)) {
            dic dicVar = new dic();
            TLRPC.Message message5 = this.k;
            if (!message5.isThreadMessage || message5.fwd_from == null) {
                mk7 w12 = mk7.w1(i2);
                dxb P0 = w12.P0(-E0(this.k));
                if (P0 == null || (llcVar = P0.default_send_as) == null) {
                    llcVar = new llc();
                    llcVar.user_id = t9f.h(w12.getAccountInstance().a).n;
                }
                dicVar.peer_id = llcVar;
            } else {
                mk7 w13 = mk7.w1(i2);
                dxb P02 = w13.P0(-d1());
                if (P02 == null || (llcVar2 = P02.default_send_as) == null) {
                    llcVar2 = new llc();
                    llcVar2.user_id = t9f.h(w13.getAccountInstance().a).n;
                }
                dicVar.peer_id = llcVar2;
            }
            this.k.reactions.recent_reactions.add(0, dicVar);
            if (af9Var.f != null) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                dicVar.reaction = tL_reactionEmoji;
                tL_reactionEmoji.emoticon = af9Var.f;
            } else {
                TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
                dicVar.reaction = tL_reactionCustomEmoji;
                tL_reactionCustomEmoji.document_id = af9Var.g;
            }
        }
        this.H = true;
        return true;
    }

    public final boolean Y2() {
        int i = this.D;
        return i == 13 || i == 15 || i == 19;
    }

    public final void Y5() {
        this.k.unread = false;
    }

    public final String Z0() {
        return L0() != null ? pg4.t(null, L0()) : X0(this.k);
    }

    public final long Z1() {
        ukc ukcVar;
        TLRPC.Message message = this.k;
        zhc zhcVar = message.fwd_from;
        if (zhcVar == null || (ukcVar = zhcVar.saved_from_peer) == null) {
            ukc ukcVar2 = message.from_id;
            if (ukcVar2 instanceof llc) {
                return ukcVar2.user_id;
            }
            if (ukcVar2 instanceof hlc) {
                return -ukcVar2.channel_id;
            }
            if (ukcVar2 instanceof jlc) {
                return -ukcVar2.chat_id;
            }
            if (message.post) {
                return message.peer_id.channel_id;
            }
        } else {
            long j = ukcVar.user_id;
            if (j != 0) {
                ukc ukcVar3 = zhcVar.from_id;
                return ukcVar3 instanceof llc ? ukcVar3.user_id : j;
            }
            if (ukcVar.channel_id != 0) {
                if (x4()) {
                    ukc ukcVar4 = this.k.fwd_from.from_id;
                    if (ukcVar4 instanceof llc) {
                        return ukcVar4.user_id;
                    }
                }
                zhc zhcVar2 = this.k.fwd_from;
                ukc ukcVar5 = zhcVar2.from_id;
                return ukcVar5 instanceof hlc ? -ukcVar5.channel_id : ukcVar5 instanceof jlc ? -ukcVar5.chat_id : -zhcVar2.saved_from_peer.channel_id;
            }
            long j2 = ukcVar.chat_id;
            if (j2 != 0) {
                ukc ukcVar6 = zhcVar.from_id;
                return ukcVar6 instanceof llc ? ukcVar6.user_id : ukcVar6 instanceof hlc ? -ukcVar6.channel_id : ukcVar6 instanceof jlc ? -ukcVar6.chat_id : -j2;
            }
        }
        return 0L;
    }

    public final boolean Z3() {
        return s1(this.k) != null && a4(L0());
    }

    public final void Z5(long j) {
        iic iicVar;
        ArrayList<lic> arrayList;
        TLRPC.Message message = this.k;
        if (message == null || (iicVar = message.reactions) == null || (arrayList = iicVar.top_reactors) == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            lic licVar = arrayList.get(i);
            i++;
            lic licVar2 = licVar;
            if (licVar2 != null && licVar2.my) {
                boolean z = j == 2666000;
                licVar2.anonymous = z;
                int i2 = licVar2.flags;
                if (z) {
                    licVar2.flags = i2 & (-9);
                    licVar2.peer_id = null;
                } else {
                    licVar2.flags = i2 | 8;
                    licVar2.peer_id = mk7.w1(this.K1).C1(j);
                }
            }
        }
    }

    public final Long a1() {
        zhc zhcVar;
        ukc ukcVar;
        TLRPC.Message message = this.k;
        if (message == null || (zhcVar = message.fwd_from) == null || (ukcVar = zhcVar.from_id) == null) {
            return null;
        }
        return Long.valueOf(gj3.n(ukcVar));
    }

    public final long a2() {
        xff xffVar = this.p3;
        if (xffVar != null) {
            return xffVar.g.size;
        }
        xff xffVar2 = this.q3;
        if (xffVar2 != null) {
            return xffVar2.g.size;
        }
        xff xffVar3 = this.r3;
        return xffVar3 != null ? xffVar3.g.size : u1(s1(this.k));
    }

    public final boolean a5() {
        return I0() != null && c5(I0());
    }

    public final void a6(String str, boolean z) {
        String str2;
        int indexOf;
        if (TextUtils.isEmpty(str)) {
            this.b2 = null;
            this.d2 = null;
            this.c2 = true;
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
                x2(arrayList, split, true, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase2.split("[^\\p{L}#$]+")));
        }
        if (!TextUtils.isEmpty(this.k.message)) {
            String lowerCase3 = this.k.message.trim().toLowerCase();
            if (lowerCase3.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                x2(arrayList, split, false, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase3.split("[^\\p{L}#$]+")));
        }
        if (I0() != null) {
            String lowerCase4 = pg4.D(I0()).toLowerCase();
            if (lowerCase4.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
            arrayList2.addAll(Arrays.asList(lowerCase4.split("[^\\p{L}#$]+")));
        }
        if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && (s1(this.k).webpage instanceof e5d)) {
            d5d d5dVar = s1(this.k).webpage;
            String str3 = d5dVar.title;
            if (str3 == null) {
                str3 = d5dVar.site_name;
            }
            if (str3 != null) {
                String lowerCase5 = str3.toLowerCase();
                if (lowerCase5.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                    arrayList.add(lowerCase);
                }
                arrayList2.addAll(Arrays.asList(lowerCase5.split("[^\\p{L}#$]+")));
            }
        }
        String B1 = B1(true);
        if (B1 != null) {
            String lowerCase6 = B1.toLowerCase();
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
        x2(arrayList, split, false, z);
    }

    public final TLObject b1() {
        Long a1 = a1();
        if (a1 == null) {
            return null;
        }
        return mk7.w1(this.K1).f2(a1.longValue());
    }

    public final long b2() {
        ged gedVar;
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaDice) || (gedVar = ((TLRPC.TL_messageMediaDice) s1).game_outcome) == null) {
            return 0L;
        }
        long j = gedVar.ton_amount;
        return j > 0 ? j : -gedVar.stake_ton_amount;
    }

    public final boolean b3() {
        byte b = this.Z2;
        if (b == 0) {
            k2d b2 = E0(this.k) > 0 ? mk7.w1(this.K1).b2(Long.valueOf(E0(this.k))) : null;
            b = (b2 == null || !b2.bot) ? (byte) 1 : (byte) 2;
            this.Z2 = b;
        }
        return b == 2;
    }

    public boolean b4() {
        return this.k.out;
    }

    public final void b6() {
        int i;
        int i2 = this.D;
        this.D = 1000;
        this.S = (byte) 0;
        boolean E4 = E4();
        int i3 = this.K1;
        if (E4) {
            this.D = 0;
        } else {
            if (this.h1) {
                this.U = vb2.a;
                this.D = 27;
                this.i1 = mk7.w1(i3).d4.getBoolean("c" + E0(this.k) + "_rec", true);
            } else {
                TLRPC.Message message = this.k;
                if (!(message instanceof TLRPC.TL_message) && !(message instanceof TLRPC.TL_messageForwarded_old2)) {
                    lub lubVar = this.L1;
                    if (lubVar != null) {
                        mub mubVar = lubVar.action;
                        if (mubVar instanceof dvb) {
                            dvb dvbVar = (dvb) mubVar;
                            this.U = vb2.b;
                            m4d m4dVar = dvbVar.new_value;
                            if ((m4dVar instanceof r4d) && m4dVar.id == 0 && m4dVar.settings == null) {
                                this.D = 10;
                            } else {
                                this.D = 22;
                                ArrayList arrayList = new ArrayList();
                                this.p0 = arrayList;
                                TLRPC.Document document = dvbVar.new_value.document;
                                if (document != null) {
                                    arrayList.addAll(document.thumbs);
                                    this.n0 = dvbVar.new_value.document;
                                }
                            }
                        }
                    }
                    if (message instanceof TLRPC.TL_messageService) {
                        aec aecVar = message.action;
                        if ((aecVar instanceof fec) || (aecVar instanceof ufc) || (aecVar instanceof tfc)) {
                            this.U = vb2.b;
                            this.D = 10;
                        } else if (aecVar instanceof TLRPC.TL_messageActionSetSameChatWallPaper) {
                            this.U = vb2.b;
                            this.D = 10;
                        } else if (aecVar instanceof qgc) {
                            this.U = vb2.b;
                            this.D = 22;
                            qgc qgcVar = (qgc) aecVar;
                            ArrayList arrayList2 = new ArrayList();
                            this.p0 = arrayList2;
                            TLRPC.Document document2 = qgcVar.wallpaper.document;
                            if (document2 != null) {
                                arrayList2.addAll(document2.thumbs);
                                this.n0 = qgcVar.wallpaper.document;
                            }
                        } else if (aecVar instanceof khc) {
                            this.U = vb2.b;
                            this.D = 21;
                            ArrayList arrayList3 = new ArrayList();
                            this.p0 = arrayList3;
                            arrayList3.addAll(this.k.action.photo.sizes);
                            this.n0 = this.k.action.photo;
                        } else if (aecVar instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                            this.D = 0;
                        } else {
                            boolean z = aecVar instanceof efc;
                            if (z && ((efc) aecVar).boost_peer != null) {
                                this.U = vb2.b;
                                this.D = 25;
                            } else if ((aecVar instanceof ffc) || z) {
                                this.U = vb2.b;
                                this.D = 18;
                            } else if ((aecVar instanceof gfc) || (aecVar instanceof ugc) || (aecVar instanceof kgc) || (((aecVar instanceof ygc) && ((ygc) aecVar).refunded) || (aecVar instanceof hfc))) {
                                this.U = vb2.b;
                                this.D = 30;
                            } else if ((aecVar instanceof qec) || (aecVar instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                this.U = vb2.b;
                                this.D = 11;
                            } else if (aecVar instanceof TLRPC.TL_messageEncryptedAction) {
                                TLRPC.DecryptedMessageAction decryptedMessageAction = aecVar.encryptedAction;
                                if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                                    this.U = vb2.b;
                                    this.D = 10;
                                } else {
                                    this.U = vb2.y;
                                    this.D = -1;
                                }
                            } else if (aecVar instanceof qfc) {
                                this.U = vb2.y;
                                this.D = -1;
                            } else if ((aecVar instanceof ggc) || (aecVar instanceof yec)) {
                                this.D = 16;
                            } else if ((aecVar instanceof ogc) && (((ogc) aecVar).theme instanceof ezb)) {
                                this.D = 31;
                                this.U = vb2.b;
                            } else if (d38.o(message)) {
                                this.D = 10;
                                this.U = vb2.b;
                            } else {
                                aec aecVar2 = this.k.action;
                                if ((aecVar2 instanceof wgc) || (aecVar2 instanceof vgc)) {
                                    this.D = 33;
                                    this.U = vb2.b;
                                } else if ((aecVar2 instanceof eec) && ((eec) aecVar2).community_id != 0) {
                                    this.D = 37;
                                    this.U = vb2.b;
                                } else if (aecVar2 instanceof xgc) {
                                    this.D = 34;
                                    this.U = vb2.b;
                                } else if (aecVar2 instanceof jhc) {
                                    this.D = 32;
                                    this.U = vb2.b;
                                } else if (aecVar2 instanceof vfc) {
                                    this.D = 35;
                                    this.U = vb2.b;
                                } else {
                                    this.U = vb2.b;
                                    this.D = 10;
                                }
                            }
                        }
                    }
                } else if (s1(message) instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.U = vb2.s;
                    this.D = 38;
                } else if (this.G0) {
                    this.D = 0;
                } else {
                    TLRPC.Message message2 = this.k;
                    if (message2.rich_message != null || (s1(message2) instanceof TLRPC.TL_messageMediaWidget)) {
                        this.D = 36;
                    } else if (this.n == null && this.o == null) {
                        TLRPC.Message message3 = this.k;
                        if (message3.media instanceof TLRPC.TL_messageMediaPaidMedia) {
                            this.D = 29;
                        } else if (U3(message3, false) && !h3() && !E4() && this.P1 >= 1 && !this.O1 && this.k != null && !F2()) {
                            this.D = 19;
                        } else if (T3()) {
                            this.D = 0;
                            if (TextUtils.isEmpty(this.v) && this.T == 0) {
                                this.v = "";
                            }
                        } else if (B2()) {
                            this.D = 20;
                        } else if (s1(this.k).ttl_seconds != 0 && ((s1(this.k).photo instanceof TLRPC.TL_photoEmpty) || (L0() instanceof TLRPC.TL_documentEmpty) || (((s1(this.k) instanceof TLRPC.TL_messageMediaDocument) && L0() == null) || this.I0))) {
                            this.U = vb2.b;
                            this.D = 10;
                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGiveaway) {
                            this.D = 26;
                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGiveawayResults) {
                            this.D = 28;
                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaDice) {
                            this.D = 15;
                            if (s1(this.k).document == null) {
                                s1(this.k).document = new TLRPC.TL_document();
                                s1(this.k).document.file_reference = new byte[0];
                                s1(this.k).document.mime_type = "application/x-tgsdice";
                                s1(this.k).document.dc_id = TLObject.FLAG_31;
                                s1(this.k).document.id = -2147483648L;
                                z0c z0cVar = new z0c();
                                z0cVar.w = 512;
                                z0cVar.h = 512;
                                s1(this.k).document.attributes.add(z0cVar);
                            }
                        } else {
                            boolean z2 = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
                            TLRPC.Message message4 = this.k;
                            if (z2) {
                                this.D = Z4(message4) ? 3 : 1;
                            } else if ((s1(message4) instanceof TLRPC.TL_messageMediaGeo) || (s1(this.k) instanceof TLRPC.TL_messageMediaVenue) || (s1(this.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                                this.D = 4;
                            } else if (u4()) {
                                this.D = 5;
                            } else if (Z4(this.k)) {
                                this.D = 3;
                            } else if (f5(this.k)) {
                                this.D = 2;
                            } else if (W3()) {
                                this.D = 14;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaContact) {
                                this.D = 12;
                            } else if ((s1(this.k) instanceof TLRPC.TL_messageMediaPoll) || (s1(this.k) instanceof TLRPC.TL_messageMediaToDo)) {
                                this.D = 17;
                                this.x1 = new ArrayList();
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaUnsupported) {
                                this.D = 0;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaDocument) {
                                TLRPC.Document L0 = L0();
                                if (L0 == null || L0.mime_type == null) {
                                    this.D = 9;
                                } else if (G3(L0, L2())) {
                                    this.D = 8;
                                } else if (G4()) {
                                    this.D = 13;
                                } else if (V2()) {
                                    this.D = 15;
                                } else {
                                    this.D = 9;
                                }
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                                this.D = 0;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                this.D = 0;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaStory) {
                                int i4 = s1(this.k).via_mention ? 24 : 23;
                                this.D = i4;
                                if (i4 == 24) {
                                    this.U = vb2.b;
                                }
                            }
                        }
                    } else if (G4()) {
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
        r6(mk7.w1(i3).d, mk7.w1(i3).b, null, null);
        s0(false);
    }

    public final boolean c(CharSequence charSequence, boolean z, boolean z2) {
        if (charSequence == null) {
            return false;
        }
        if (!this.G0 && !(s1(this.k) instanceof TLRPC.TL_messageMediaUnsupported)) {
            return b(charSequence, S0(), c4(), true, z, z2, 0);
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityItalic tL_messageEntityItalic = new TLRPC.TL_messageEntityItalic();
        tL_messageEntityItalic.offset = 0;
        tL_messageEntityItalic.length = charSequence.length();
        arrayList.add(tL_messageEntityItalic);
        return b(charSequence, arrayList, c4(), true, z, z2, 0);
    }

    public final String c1() {
        zhc zhcVar = this.k.fwd_from;
        if (zhcVar == null) {
            return null;
        }
        ukc ukcVar = zhcVar.from_id;
        boolean z = ukcVar instanceof hlc;
        int i = this.K1;
        if (z) {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
            if (O0 != null) {
                return O0.title;
            }
            return null;
        }
        if (ukcVar instanceof jlc) {
            bxb O02 = mk7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
            if (O02 != null) {
                return O02.title;
            }
            return null;
        }
        if (ukcVar instanceof llc) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(this.k.fwd_from.from_id.user_id));
            if (b2 != null) {
                return faf.r(b2);
            }
            return null;
        }
        String str = zhcVar.from_name;
        if (str != null) {
            return str;
        }
        return null;
    }

    public final String c2() {
        TLRPC.Document L0 = L0();
        if (L0 == null) {
            return null;
        }
        ArrayList<u0c> arrayList = L0.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            u0c u0cVar = arrayList.get(i);
            i++;
            u0c u0cVar2 = u0cVar;
            if (u0cVar2 instanceof a1c) {
                return u0cVar2.alt;
            }
        }
        return null;
    }

    public final boolean c3() {
        byte b = this.a3;
        if (b == 0) {
            b = (E0(this.k) >= 0 || !qe2.V(mk7.w1(this.K1).O0(Long.valueOf(-E0(this.k))))) ? (byte) 1 : (byte) 2;
            this.a3 = b;
        }
        return b == 2;
    }

    public boolean c4() {
        boolean z = true;
        if (this.u1) {
            return true;
        }
        Boolean bool = this.d3;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (r5(this.k) && !p5()) {
            this.d3 = Boolean.FALSE;
            return false;
        }
        long e = t9f.h(this.K1).e();
        if (this.o2 || E0(this.k) == e) {
            zhc zhcVar = this.k.fwd_from;
            if (zhcVar == null) {
                this.d3 = Boolean.TRUE;
                return true;
            }
            ukc ukcVar = zhcVar.from_id;
            if ((ukcVar == null || ukcVar.user_id != e) && !zhcVar.saved_out) {
                z = false;
            }
            this.d3 = Boolean.valueOf(z);
            return z;
        }
        ukc ukcVar2 = this.k.peer_id;
        bxb bxbVar = null;
        if (ukcVar2 != null) {
            long j = ukcVar2.channel_id;
            if (j != 0) {
                bxbVar = x0(null, null, j);
            }
        }
        TLRPC.Message message = this.k;
        if (message.out) {
            ukc ukcVar3 = message.from_id;
            if ((ukcVar3 instanceof llc) || ((ukcVar3 instanceof hlc) && !qe2.V(bxbVar))) {
                TLRPC.Message message2 = this.k;
                if (!message2.post) {
                    zhc zhcVar2 = message2.fwd_from;
                    if (zhcVar2 == null) {
                        this.d3 = Boolean.TRUE;
                        return true;
                    }
                    ukc ukcVar4 = zhcVar2.saved_from_peer;
                    if (ukcVar4 != null && ukcVar4.user_id != e) {
                        z = false;
                    }
                    this.d3 = Boolean.valueOf(z);
                    return z;
                }
            }
        }
        this.d3 = Boolean.FALSE;
        return false;
    }

    public final long d1() {
        return G1(this.k.from_id);
    }

    public final String d2() {
        TLRPC.Document I0 = I0();
        if (I0 == null) {
            return null;
        }
        for (int i = 0; i < I0.attributes.size(); i++) {
            u0c u0cVar = I0.attributes.get(i);
            if ((u0cVar instanceof a1c) || (u0cVar instanceof w0c)) {
                String str = u0cVar.alt;
                if (str != null && str.length() > 0) {
                    return u0cVar.alt;
                }
                return null;
            }
        }
        return null;
    }

    public final boolean d3() {
        if (c3()) {
            return true;
        }
        return b3() && !c4();
    }

    public final boolean d4() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        if (!message.paid_suggested_post_stars && !message.paid_suggested_post_ton) {
            return false;
        }
        int i = this.K1;
        return ((long) (ConnectionsManager.getInstance(i).getCurrentTime() - this.k.date)) < mk7.w1(i).r4.h.g(TimeUnit.SECONDS);
    }

    public final boolean d5() {
        return f5(this.k);
    }

    public final boolean d6() {
        if (!this.Y1) {
            return false;
        }
        if (this.D == 5 || f5(this.k)) {
            return true;
        }
        if (!Y2() || this.N1 == null) {
            return (this.v == null || this.N1 == null) ? false : true;
        }
        return true;
    }

    public final d5d e2() {
        if (!M4()) {
            return null;
        }
        e5d e5dVar = this.k3;
        if (e5dVar != null) {
            return e5dVar;
        }
        e5d e5dVar2 = new e5d();
        e5dVar2.type = "telegram_story";
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory = new TLRPC.TL_webPageAttributeStory();
        tL_webPageAttributeStory.id = this.k.media.id;
        tL_webPageAttributeStory.peer = mk7.w1(this.K1).C1(this.k.media.user_id);
        TL_stories.StoryItem storyItem = this.k.media.storyItem;
        if (storyItem != null) {
            tL_webPageAttributeStory.flags |= 1;
            tL_webPageAttributeStory.storyItem = storyItem;
        }
        e5dVar2.attributes.add(tL_webPageAttributeStory);
        this.k3 = e5dVar2;
        return e5dVar2;
    }

    public final boolean e4() {
        return f4(this.k);
    }

    public final boolean e6() {
        return !this.k2;
    }

    public final void f(int i, long j, boolean z) {
        TLRPC.Message message = this.k;
        if (message.reactions == null) {
            message.reactions = new jic();
            TLRPC.Message message2 = this.k;
            message2.reactions.reactions_as_tags = E0(message2) == t9f.h(this.K1).e();
            this.k.reactions.can_see_list = C3() || D3();
        }
        g(this.K1, this.k.reactions, i, j, z);
    }

    public final TLObject f1() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return null;
        }
        ukc ukcVar = message.from_id;
        boolean z = ukcVar instanceof hlc;
        int i = this.K1;
        if (z) {
            return mk7.w1(i).O0(Long.valueOf(this.k.from_id.channel_id));
        }
        if (ukcVar instanceof llc) {
            return mk7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        }
        if (ukcVar instanceof jlc) {
            return mk7.w1(i).O0(Long.valueOf(this.k.from_id.chat_id));
        }
        return null;
    }

    public final boolean f3() {
        return this.k.media_unread;
    }

    public final boolean f6() {
        if (E4()) {
            return false;
        }
        int i = this.D;
        return i == 13 || i == 15 || i == 5 || i == 19 || u3();
    }

    public final long g2() {
        int i = this.K1;
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-E0(this.k)));
        return h2(i, this.k, uvg.b(uvg.b(uvg.b(0, 1, qe2.c0(O0)), 4, qe2.p0(O0)), 8, faf.w(mk7.w1(i).b2(Long.valueOf(E0(this.k))))));
    }

    public final boolean g3() {
        TLRPC.Message message;
        aec aecVar;
        l2d c2;
        m4d m4dVar;
        return (!l5() || (message = this.k) == null || (aecVar = message.action) == null || aecVar.wallpaper == null || (c2 = mk7.w1(this.K1).c2(E0(this.k))) == null || (m4dVar = c2.wallpaper) == null || !c2.wallpaper_overridden || this.k.action.wallpaper.id != m4dVar.id) ? false : true;
    }

    public final boolean g4() {
        return this.D == 17 && (s1(this.k) instanceof TLRPC.TL_messageMediaPoll);
    }

    public final boolean g5() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        return f5(this.k) && (message = this.k) != null && (messageMedia = message.media) != null && messageMedia.ttl_seconds == Integer.MAX_VALUE;
    }

    public final boolean g6() {
        return h6(this.k);
    }

    public final Spannable h0(gvc gvcVar) {
        CharSequence i0 = i0(gvcVar.title, c4());
        if (!(i0 instanceof Spannable)) {
            i0 = new SpannableStringBuilder(i0);
        }
        Spannable spannable = (Spannable) i0;
        spannable.setSpan(new z6f("task?" + gvcVar.id, 0), 0, i0.length(), 33);
        return spannable;
    }

    public final long h1() {
        long j = this.d;
        return j != 0 ? j : i1();
    }

    public final boolean h3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaDice;
    }

    public final boolean h5() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        if (!f5(message) && (!u4() || !a1f.p(this))) {
            return false;
        }
        TLRPC.Message message2 = this.k;
        if (!message2.voiceTranscriptionOpen || message2.voiceTranscription == null) {
            return false;
        }
        return message2.voiceTranscriptionFinal || a1f.o(this);
    }

    public final boolean i() {
        ukc ukcVar;
        if (!apa.P0) {
            return false;
        }
        TLRPC.Message message = this.k;
        if (message != null && (ukcVar = message.peer_id) != null && (ukcVar.channel_id != 0 || ukcVar.chat_id != 0)) {
            mk7 w1 = mk7.w1(this.K1);
            ukc ukcVar2 = this.k.peer_id;
            long j = ukcVar2.channel_id;
            if (j == 0) {
                j = ukcVar2.chat_id;
            }
            bxb O0 = w1.O0(Long.valueOf(j));
            if ((O0 == null || !O0.gigagroup) && O0 != null && ((qe2.C(O0.banned_rights, 8) || qe2.C(O0.default_banned_rights, 8)) && !qe2.N(O0))) {
                return false;
            }
        }
        return true;
    }

    public final long i1() {
        long j = this.e;
        return j != 0 ? j : this.k.grouped_id;
    }

    public final boolean i3() {
        return (L0() == null || Z4(this.k) || W3() || f5(this.k) || Y2()) ? false : true;
    }

    public final boolean i6() {
        TLRPC.Message message = this.k;
        return (message == null || message.peer_id == null || b4() || E4() || !mk7.w1(this.K1).Q2(E0(this.k))) ? false : true;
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
        boolean i6;
        p0();
        k6();
        if (!(this.k.send_state != 0 ? false : !S0().isEmpty())) {
            if (this.T == 0) {
                TLRPC.Message message = this.k;
                if (!(message instanceof TLRPC.TL_message_old)) {
                    if (!(message instanceof TLRPC.TL_message_old2)) {
                        if (!(message instanceof TLRPC.TL_message_old3)) {
                            if (!(message instanceof TLRPC.TL_message_old4)) {
                                if (!(message instanceof TLRPC.TL_messageForwarded_old)) {
                                    if (!(message instanceof TLRPC.TL_messageForwarded_old2)) {
                                        if (!(message instanceof TLRPC.TL_message_secret)) {
                                            if (!(s1(message) instanceof TLRPC.TL_messageMediaInvoice)) {
                                                if (b4()) {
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
                e(c4(), this.v, true, true, false);
            }
            if (s5()) {
                m();
            } else {
                h(c4(), this.v, false, 3, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
            }
            if (!(this.v instanceof Spannable)) {
                this.v = new SpannableStringBuilder(this.v);
            }
            c(this.v, false, z);
            i6 = i6();
            this.Q2 = i6;
            if (i6) {
                return;
            }
            O5(this.v);
            return;
        }
        z = false;
        if (z) {
        }
        if (s5()) {
        }
        if (!(this.v instanceof Spannable)) {
        }
        c(this.v, false, z);
        i6 = i6();
        this.Q2 = i6;
        if (i6) {
        }
    }

    public final int j1() {
        TLRPC.Message message = this.k;
        int i = message.ephemeralAnchorMsgId;
        return i != 0 ? i : message.id;
    }

    public final boolean j4() {
        if (s1(this.k) == null || !s1(this.k).nopremium) {
            return k4(I0());
        }
        return false;
    }

    public final boolean j5() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return k5((TLRPC.TL_messageMediaPoll) s1);
        }
        return false;
    }

    public final void k(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        k2d b2 = D3() ? mk7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id)) : null;
        this.v = charSequence;
        ArrayList S0 = S0();
        TextPaint textPaint = s1(this.k) instanceof TLRPC.TL_messageMediaGame ? yle.r2 : yle.i2;
        int[] iArr = i() ? new int[1] : null;
        CharSequence m = oz3.m(this.v, textPaint.getFontMetricsInt(), false, iArr, 0);
        this.v = m;
        Spannable Q5 = Q5(m, S0, textPaint.getFontMetricsInt(), false);
        this.v = Q5;
        if (iArr != null && iArr[0] > 1) {
            S5(Q5, iArr);
        }
        I(iArr);
        o0(b2);
        b6();
    }

    public final void k6() {
        TLRPC.Message message;
        if (this.L2 || this.v == null || (message = this.k) == null || message.entities == null) {
            return;
        }
        ukc ukcVar = message.from_id;
        if (ukcVar instanceof llc) {
            long j = ukcVar.user_id;
            if (j == 777000 || j == 489000) {
                Pattern pattern = z3;
                if (pattern == null) {
                    pattern = Pattern.compile("[\\d\\-]{5,8}");
                    z3 = pattern;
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
                    ug4.g(e, false);
                }
                this.L2 = true;
            }
        }
    }

    public final void l(int i, String str) {
        TLRPC.Message message = this.k;
        if (message == null) {
            return;
        }
        if (i != 0) {
            message.flags |= TLObject.FLAG_30;
            message.quick_reply_shortcut_id = i;
            j9c j9cVar = new j9c();
            j9cVar.shortcut_id = i;
            this.k.quick_reply_shortcut = j9cVar;
            return;
        }
        if (str != null) {
            i9c i9cVar = new i9c();
            i9cVar.shortcut = str;
            this.k.quick_reply_shortcut = i9cVar;
        } else {
            message.flags &= -1073741825;
            message.quick_reply_shortcut_id = 0;
            message.quick_reply_shortcut = null;
        }
    }

    public final void l0() {
        boolean z;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        TL_stories.StoryItem storyItem;
        boolean z2;
        if (u4()) {
            return;
        }
        if (K2(this.k)) {
            this.z = null;
            return;
        }
        boolean i6 = i6();
        if (this.z != null) {
            if (this.M2) {
                TLRPC.Message message = this.k;
                if (message.translatedText != null || (this.N2 && message.translatedSummaryText != null)) {
                    z2 = true;
                    if (z2 == this.T2 && this.N2 == this.V2 && i6 == this.U2) {
                        return;
                    }
                }
            }
            z2 = false;
            if (z2 == this.T2) {
                return;
            }
        }
        this.U2 = i6;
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
                if (tL_textWithEntities == null && this.N2 && this.M2) {
                    this.V2 = true;
                    this.T2 = true;
                    str = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                } else {
                    tL_textWithEntities2 = message3.summaryText;
                    if (tL_textWithEntities2 == null && this.N2) {
                        this.V2 = true;
                        this.T2 = false;
                        str = tL_textWithEntities2.text;
                        arrayList = tL_textWithEntities2.entities;
                    } else {
                        tL_textWithEntities3 = message3.translatedText;
                        if (tL_textWithEntities3 == null && this.M2) {
                            this.V2 = false;
                            this.T2 = true;
                            str = tL_textWithEntities3.text;
                            arrayList = tL_textWithEntities3.entities;
                        } else {
                            this.V2 = false;
                            this.T2 = false;
                        }
                    }
                }
                if (!T3() || (s1(this.k) instanceof TLRPC.TL_messageMediaGame) || TextUtils.isEmpty(str)) {
                    return;
                }
                CharSequence m = oz3.m(str, yle.i2.getFontMetricsInt(), false, null, 0);
                this.z = m;
                this.z = Q5(m, arrayList, yle.i2.getFontMetricsInt(), false);
                boolean z4 = z || (!(this.k.send_state != 0 ? false : arrayList.isEmpty() ^ true) && (this.T != 0 || (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_old) || (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer68) || (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer74) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument_old) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer68) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer74) || ((b4() && this.k.send_state != 0) || this.k.id < 0)));
                if (z4) {
                    if (N(this.z)) {
                        try {
                            nm.c((Spannable) this.z, 5, false, true);
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                    }
                    h(c4(), this.z, true, 0, 0, true);
                }
                c(this.z, false, z4);
                this.z = ht4.a(this.z, true);
                if (Z4(this.k)) {
                    h(c4(), this.z, true, 3, (int) P0(), false);
                } else if (W3() || f5(this.k)) {
                    h(c4(), this.z, true, 4, (int) P0(), false);
                }
                n(this.z);
                if (this.U2) {
                    O5(this.z);
                    return;
                }
                return;
            }
            arrayList = new ArrayList<>();
            str = "";
        } else if (A2()) {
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
        this.V2 = false;
        this.T2 = false;
        if (T3()) {
        }
    }

    public final int l2() {
        TLRPC.Message message;
        if (!this.M2 || this.N2 || (message = this.k) == null || message.voiceTranscriptionOpen || message.translatedText == null) {
            return -1;
        }
        return message.translatedUntranslatedStart;
    }

    public final boolean l3() {
        TLRPC.Message message = this.k;
        return (message == null || (message.flags & 32768) == 0 || message.edit_date == 0 || message.edit_hide) ? false : true;
    }

    public final boolean l4() {
        zhc zhcVar = this.k.fwd_from;
        return (zhcVar == null || TextUtils.isEmpty(zhcVar.from_name)) ? false : true;
    }

    public final boolean l5() {
        if (this.D == 22) {
            return true;
        }
        TLRPC.Message message = this.k;
        return message != null && (message.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper);
    }

    public final int l6() {
        xu9 xu9Var = this.z2;
        if (xu9Var != null) {
            return xu9Var.t();
        }
        if (this.C2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            int i3 = ((zb7) this.C2.get(i2)).f;
            zb7 zb7Var = (zb7) this.C2.get(i2);
            i += ((zb7Var.N && zb7Var.h()) ? zb7Var.J : zb7Var.w) + i3 + ((zb7) this.C2.get(i2)).h;
        }
        return i;
    }

    public final void m() {
        n(this.v);
    }

    public final void m0() {
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        jmc jmcVar;
        if (this.D != 17) {
            return;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll) || (jmcVar = ((TLRPC.TL_messageMediaPoll) s1).results) == null) {
            str = null;
            arrayList = null;
        } else {
            str = jmcVar.solution;
            arrayList = jmcVar.solution_entities;
        }
        if (str == null) {
            this.A = null;
            return;
        }
        CharSequence m = oz3.m(str, yle.V2.getFontMetricsInt(), false, null, 0);
        this.A = m;
        Spannable Q5 = Q5(m, arrayList, yle.V2.getFontMetricsInt(), false);
        this.A = Q5;
        b(Q5, arrayList, c4(), true, false, false, 0);
    }

    public final oac m1() {
        return o1(this.k);
    }

    public final k2d m2(AbstractMap abstractMap, sp6 sp6Var, long j) {
        k2d k2dVar = abstractMap != null ? (k2d) abstractMap.get(Long.valueOf(j)) : sp6Var != null ? (k2d) sp6Var.f(j) : null;
        return k2dVar == null ? mk7.w1(this.K1).b2(Long.valueOf(j)) : k2dVar;
    }

    public final boolean m3() {
        TLRPC.Message message = this.k;
        return message.send_state == 3 && message.id > 0;
    }

    public final boolean m4() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return ((TLRPC.TL_messageMediaPoll) s1).poll.public_voters;
        }
        return false;
    }

    public final boolean m5() {
        TLRPC.Message message;
        if (!l5() || (message = this.k) == null) {
            return false;
        }
        aec aecVar = message.action;
        return (aecVar instanceof qgc) && ((qgc) aecVar).for_both;
    }

    public final int m6(wd2 wd2Var) {
        if (this.C2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            i += ((zb7) this.C2.get(i2)).m(wd2Var) + ((zb7) this.C2.get(i2)).f + ((zb7) this.C2.get(i2)).h;
        }
        return i;
    }

    public final void n(CharSequence charSequence) {
        TLRPC.Message message;
        dc7 dc7Var = this.C;
        if (dc7Var != null) {
            if (dc7Var.s5()) {
                h(c4(), charSequence, false, 3, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                return;
            }
            if (Z4(dc7Var.k)) {
                h(c4(), charSequence, false, 3, (int) dc7Var.P0(), false);
                return;
            }
            if (dc7Var.W3() || f5(dc7Var.k)) {
                h(c4(), charSequence, false, 4, (int) dc7Var.P0(), false);
            }
            if (charSequence != this.v || (message = this.k) == null) {
                return;
            }
            aec aecVar = message.action;
            if ((aecVar instanceof phc) || (aecVar instanceof ohc)) {
                q6();
            }
        }
    }

    public final void n0(k2d k2dVar) {
        int i = this.K1;
        if (k2dVar == null && D3()) {
            k2dVar = mk7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        }
        dc7 dc7Var = this.C;
        j3c j3cVar = (dc7Var == null || r1(dc7Var) == null || r1(this.C).game == null) ? null : r1(this.C).game;
        if (j3cVar == null) {
            if (k2dVar == null || k2dVar.id != t9f.h(i).e()) {
                this.v = T5(fj6.a0("ActionUserScored", null, 2131754499, fj6.G(this.k.action.score, "Points", new Object[0])), "un1", k2dVar);
                return;
            } else {
                this.v = fj6.a0("ActionYouScored", null, 2131754485, fj6.G(this.k.action.score, "Points", new Object[0]));
                return;
            }
        }
        if (k2dVar == null || k2dVar.id != t9f.h(i).e()) {
            this.v = T5(fj6.a0("ActionUserScoredInGame", null, 2131754498, fj6.G(this.k.action.score, "Points", new Object[0])), "un1", k2dVar);
        } else {
            this.v = fj6.a0("ActionYouScoredInGame", null, 2131754484, fj6.G(this.k.action.score, "Points", new Object[0]));
        }
        this.v = T5(this.v, "un2", j3cVar);
    }

    public final boolean n3() {
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message = this.k;
        return z ? s1(message).photo.id == 0 : (s1(message) instanceof TLRPC.TL_messageMediaDocument) && s1(this.k).document.dc_id == 0;
    }

    public final boolean n4() {
        return o4(this.k);
    }

    public final boolean n5() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaWebPage;
    }

    public final int n6() {
        xu9 xu9Var = this.z2;
        if (xu9Var != null) {
            return xu9Var.t();
        }
        Integer num = this.c3;
        if (num != null) {
            return num.intValue();
        }
        if (this.C2 == null) {
            this.c3 = 0;
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            int i3 = ((zb7) this.C2.get(i2)).f;
            zb7 zb7Var = (zb7) this.C2.get(i2);
            i += i3 + (zb7Var.N ? zb7Var.J : zb7Var.w) + ((zb7) this.C2.get(i2)).h;
        }
        this.c3 = Integer.valueOf(i);
        return i;
    }

    public final boolean o() {
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaToDo) || z3(this.k)) {
            return false;
        }
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) s1;
        if (tL_messageMediaToDo.todo.list.size() >= mk7.w1(this.K1).r4.P3.f()) {
            return false;
        }
        if (c4()) {
            return true;
        }
        hvc hvcVar = tL_messageMediaToDo.todo;
        return hvcVar.others_can_complete && hvcVar.others_can_append;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:312|(3:313|314|315)|316|(1:318)(14:348|(1:350)|320|321|322|(1:324)(1:345)|325|326|(2:328|(5:330|(3:333|334|(1:336))|341|342|340))(1:344)|343|(3:333|334|(0))|341|342|340)|319|320|321|322|(0)(0)|325|326|(0)(0)|343|(0)|341|342|340) */
    /* JADX WARN: Can't wrap try/catch for region: R(47:197|(1:199)|200|(1:202)(1:476)|203|(1:205)(1:475)|206|(1:208)|(1:210)|(1:474)(1:215)|216|(1:473)(1:223)|224|(3:226|(1:(1:229))(1:447)|446)(2:448|(1:(5:451|(1:453)(1:459)|454|(1:456)(1:458)|457)(7:460|(1:462)(1:472)|463|(1:465)(1:471)|466|(1:468)(1:470)|469)))|230|(2:232|(1:234)(2:441|(1:443)(1:444)))(1:445)|235|(1:237)(2:437|(1:439)(28:440|239|(6:241|(1:415)(7:247|(1:249)(1:414)|250|(1:252)(1:413)|253|(1:255)(1:412)|256)|257|258|(2:260|(2:262|(2:264|(1:266))(1:267))(1:268))|269)(2:(2:417|418)(8:419|420|421|(1:432)(1:425)|426|(1:428)(1:431)|429|430)|377)|270|271|272|(1:276)|277|278|279|(1:281)(18:401|(1:403)|283|284|(1:286)|287|(1:289)|290|(3:292|(7:294|295|296|297|298|300|301)|307)|308|(6:310|(19:312|313|314|315|316|(1:318)(14:348|(1:350)|320|321|322|(1:324)(1:345)|325|326|(2:328|(5:330|(3:333|334|(1:336))|341|342|340))(1:344)|343|(3:333|334|(0))|341|342|340)|319|320|321|322|(0)(0)|325|326|(0)(0)|343|(0)|341|342|340)|353|354|(1:(1:357))(2:(1:386)|387)|358)(3:388|(5:390|(1:392)(1:399)|393|(1:395)(1:398)|396)(1:400)|397)|359|(1:361)(2:378|(3:380|(1:382)(1:384)|383))|362|(5:366|(1:368)(4:372|(1:374)|370|371)|369|370|371)|375|376|377)|282|283|284|(0)|287|(0)|290|(0)|308|(0)(0)|359|(0)(0)|362|(6:364|366|(0)(0)|369|370|371)|375|376|377))|238|239|(0)(0)|270|271|272|(2:274|276)|277|278|279|(0)(0)|282|283|284|(0)|287|(0)|290|(0)|308|(0)(0)|359|(0)(0)|362|(0)|375|376|377|195) */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01fa, code lost:
    
        if (r6.contains(x3f.I(r33)) != false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x06f5, code lost:
    
        r4 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x0657, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x0658, code lost:
    
        ug4.g(r0, true);
        r0 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0642, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x0643, code lost:
    
        if (r3 == 0) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0645, code lost:
    
        r33.y2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x0649, code lost:
    
        ug4.g(r0, true);
        r14 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x013a, code lost:
    
        if (r9.length <= 0) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0343 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0747 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x03c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:520:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o0(k2d k2dVar) {
        boolean z;
        int M;
        float f;
        boolean z2;
        CharSequence charSequence;
        int i;
        int M2;
        boolean z4;
        boolean z5;
        int ceil;
        ArrayList arrayList;
        StaticLayout staticLayout;
        boolean z6;
        int i2;
        int i3;
        int i4;
        boolean z7;
        TextPaint textPaint;
        int i5;
        int c;
        int i6;
        CharSequence charSequence2;
        TextPaint textPaint2;
        boolean z8;
        int lineCount;
        float f2;
        int c2;
        int ceil2;
        int i7;
        int ceil3;
        int i8;
        int i9;
        int max;
        int c3;
        float f3;
        int c4;
        int i10;
        TextPaint textPaint3;
        int i11;
        float f4;
        float f5;
        boolean z9;
        boolean z10;
        int i12;
        int i13;
        CharSequence charSequence3;
        View view;
        int i14 = this.D;
        if (i14 == 36) {
            int q1 = q1();
            xu9 xu9Var = this.z2;
            if (xu9Var == null || (this.k != null && xu9Var.K(H0(), q1))) {
                xu9 xu9Var2 = this.z2;
                this.z2 = new xu9(this, q1, xu9Var2);
                if (xu9Var2 == null || (view = xu9Var2.Q) == null) {
                    return;
                }
                xu9Var2.f(view);
                return;
            }
            return;
        }
        if ((i14 != 0 && i14 != 19 && i14 != 24) || this.k.peer_id == null) {
            return;
        }
        if (TextUtils.isEmpty(this.v) && !this.Z1) {
            return;
        }
        j();
        TLRPC.Message message = this.k;
        boolean z11 = message != null && message.noforwards;
        int i15 = this.K1;
        if (!z11) {
            z11 = mk7.w1(i15).I2(E0(message));
        }
        this.C2 = new ArrayList();
        this.w2 = 0;
        CharSequence charSequence4 = this.v;
        this.D2 = (charSequence4 instanceof Spanned) && ((dm2[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), dm2.class)).length > 0;
        CharSequence charSequence5 = this.v;
        this.H2 = (charSequence5 instanceof Spanned) && ((xb9[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), xb9.class)).length > 0;
        this.I2 = false;
        this.J2 = false;
        CharSequence a = ht4.a(this.v, true);
        this.v = a;
        if (a instanceof Spanned) {
            Spanned spanned = (Spanned) a;
            yb9[] yb9VarArr = (yb9[]) spanned.getSpans(0, spanned.length(), yb9.class);
            for (yb9 yb9Var : yb9VarArr) {
                yb9Var.b = false;
            }
            this.I2 = yb9VarArr.length == 1 && spanned.getSpanStart(yb9VarArr[0]) == 0 && spanned.getSpanEnd(yb9VarArr[0]) == spanned.length();
            dm2[] dm2VarArr = (dm2[]) spanned.getSpans(0, spanned.length(), dm2.class);
            this.J2 = dm2VarArr.length == 1 && spanned.getSpanStart(dm2VarArr[0]) == 0 && spanned.getSpanEnd(dm2VarArr[0]) == spanned.length();
        }
        if (this.Z1) {
            CharSequence charSequence6 = this.v;
            if ((charSequence6 instanceof Spannable) && (r9 = (rr0[]) ((Spannable) charSequence6).getSpans(0, charSequence6.length(), rr0.class)) != null) {
                charSequence3 = charSequence6;
            }
            SpannableStringBuilder spannableStringBuilder = charSequence6 instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence6 : new SpannableStringBuilder(charSequence6);
            t6f t6fVar = new t6f(true);
            t6fVar.b(-1);
            t6fVar.d();
            rr0 rr0Var = new rr0(1, t6fVar);
            rr0Var.a(yle.Pc);
            rr0Var.n = -nm.M(10.0f);
            spannableStringBuilder.append((CharSequence) " _");
            spannableStringBuilder.setSpan(rr0Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            charSequence3 = spannableStringBuilder;
            this.v = charSequence3;
        }
        if (l2() >= 0 && !(this.v instanceof Spannable)) {
            this.v = new SpannableStringBuilder(this.v);
        }
        CharSequence charSequence7 = this.v;
        int l2 = l2();
        int i16 = e9f.b;
        if (charSequence7 instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence7;
            for (e9f e9fVar : (e9f[]) spannable.getSpans(0, spannable.length(), e9f.class)) {
                spannable.removeSpan(e9fVar);
            }
            if (l2 >= 0 && l2 < spannable.length()) {
                spannable.setSpan(new e9f(), l2, spannable.length(), 33);
            }
        }
        int q12 = q1();
        boolean z12 = apa.B0 && !c4();
        try {
            if (l2() < 0) {
                if (this.M2) {
                    HashSet hashSet = mk7.w1(i15).o4.O;
                    if (!hashSet.isEmpty()) {
                    }
                }
                z = false;
                if (this.I2) {
                    if (this.J2) {
                        M = nm.M(15.0f);
                    }
                    int i17 = q12;
                    TextPaint textPaint4 = s1(this.k) instanceof TLRPC.TL_messageMediaGame ? yle.r2 : yle.i2;
                    CharSequence charSequence8 = this.v;
                    StaticLayout v5 = v5(charSequence8, textPaint4, i17, 1.0f, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0, Layout.Alignment.ALIGN_NORMAL, z);
                    if (this.k2) {
                        int i18 = this.D != 0 ? L2() ? 7 : 12 : 22;
                        if (n5()) {
                            i18 -= 8;
                        }
                        if (v5.getLineCount() > i18) {
                            f = 0.0f;
                            String M0 = fj6.M0(2131745902, null);
                            z2 = z12;
                            int ceil4 = (int) Math.ceil(textPaint4.measureText("… ".concat(M0)) + nm.M(1.0f));
                            float f6 = 0.0f;
                            for (int i19 = 0; i19 < i18; i19++) {
                                f6 = Math.max(f6, v5.getLineRight(i19));
                            }
                            int i20 = i18 - 1;
                            int lineStart = v5.getLineStart(i20);
                            int lineEnd = v5.getLineEnd(i20) - 1;
                            while (lineEnd >= lineStart && v5.getPrimaryHorizontal(lineEnd) >= f6 - ceil4) {
                                lineEnd--;
                            }
                            while (lineEnd >= lineStart && !Character.isWhitespace(charSequence8.charAt(lineEnd))) {
                                lineEnd--;
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(charSequence8.subSequence(0, lineEnd)).append((CharSequence) "… ").append((CharSequence) M0);
                            append.setSpan(new zv4((byte) 3), append.length() - M0.length(), append.length(), 33);
                            try {
                                v5 = v5(append, textPaint4, i17, 1.0f, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0, Layout.Alignment.ALIGN_NORMAL, z);
                                charSequence = append;
                                if (!this.I2) {
                                    M2 = nm.M(32.0f);
                                } else {
                                    if (!this.J2) {
                                        i = i17;
                                        int lineCount2 = v5.getLineCount();
                                        int i21 = this.R1;
                                        int i22 = i21 >= 50 ? 5 : 10;
                                        z4 = Build.VERSION.SDK_INT < 24 && i21 < 50;
                                        if (z4) {
                                            z5 = z2;
                                            ceil = 1;
                                        } else {
                                            z5 = z2;
                                            ceil = (int) Math.ceil(lineCount2 / i22);
                                        }
                                        arrayList = new ArrayList();
                                        if (!(charSequence instanceof Spanned) && (this.H2 || this.D2)) {
                                            S((Spanned) charSequence, arrayList);
                                        } else {
                                            if (!z4 || ceil == 1) {
                                                staticLayout = v5;
                                                z6 = false;
                                                arrayList.add(new bc7(0, staticLayout.getText().length()));
                                                int size = arrayList.size();
                                                this.F2 = z6;
                                                this.G2 = z6;
                                                this.K2 = z6;
                                                this.I2 = z6;
                                                this.J2 = z6;
                                                i4 = 0;
                                                CharSequence charSequence9 = charSequence;
                                                while (i4 < arrayList.size()) {
                                                    zb7 zb7Var = new zb7();
                                                    bc7 bc7Var = (bc7) arrayList.get(i4);
                                                    boolean z13 = bc7Var.d;
                                                    int i23 = bc7Var.a;
                                                    int i24 = bc7Var.b;
                                                    String str = bc7Var.f;
                                                    zb7Var.L = z13;
                                                    zb7Var.M = bc7Var.c;
                                                    boolean z14 = bc7Var.e;
                                                    zb7Var.N = z14;
                                                    if (z14) {
                                                        zb7Var.I = this;
                                                    }
                                                    zb7Var.c = i4;
                                                    zb7Var.a = i4 == 0;
                                                    boolean z15 = i4 == arrayList.size() + (-1);
                                                    zb7Var.b = z15;
                                                    boolean z16 = zb7Var.a;
                                                    boolean z17 = z15;
                                                    if (z16) {
                                                        this.F2 = zb7Var.L;
                                                    }
                                                    if (z17) {
                                                        this.K2 = zb7Var.M;
                                                        this.G2 = zb7Var.L;
                                                    }
                                                    this.I2 = z16 && z17 && zb7Var.M;
                                                    this.J2 = z16 && z17 && !zb7Var.M && zb7Var.L;
                                                    float f7 = 8.0f;
                                                    if (zb7Var.M) {
                                                        if (!z16) {
                                                            f7 = 6.0f;
                                                        } else if (z17) {
                                                            int M3 = nm.M(6.0f);
                                                            zb7Var.h = M3;
                                                            zb7Var.f = M3;
                                                        }
                                                        zb7Var.f = nm.M(f7);
                                                        zb7Var.h = nm.M(7.0f);
                                                    } else if (zb7Var.L) {
                                                        if (z5) {
                                                            zb7Var.q(str, z11);
                                                            zb7Var.f = zb7Var.i() + (zb7Var.a ? 0 : nm.M(8.0f));
                                                            zb7Var.h = nm.M(12.0f) + (zb7Var.b ? 0 : nm.M(8.0f));
                                                        } else {
                                                            zb7Var.p(i24 - i23, str, z11);
                                                            zb7Var.f = nm.M(4.0f) + zb7Var.Q + (zb7Var.a ? 0 : nm.M(5.0f));
                                                            zb7Var.h = nm.M(4.0f) + (zb7Var.b ? 0 : nm.M(7.0f)) + (zb7Var.R ? nm.M(38.0f) : 0);
                                                        }
                                                    }
                                                    if (zb7Var.L) {
                                                        int i25 = i24 - i23;
                                                        textPaint = i25 > 220 ? yle.l2 : i25 > 80 ? yle.k2 : yle.j2;
                                                    } else {
                                                        textPaint = textPaint4;
                                                    }
                                                    CharSequence subSequence = charSequence9.subSequence(i23, i24);
                                                    ArrayList arrayList2 = arrayList;
                                                    if (zb7Var.M) {
                                                        c = nm.M(24.0f);
                                                    } else if (zb7Var.L) {
                                                        c = zb7Var.c();
                                                    } else {
                                                        i5 = i;
                                                        boolean z18 = z11;
                                                        if (size != 1) {
                                                            if (zb7Var.L && !zb7Var.M && (staticLayout.getText() instanceof Spannable)) {
                                                                SpannableString b = !TextUtils.isEmpty(str) ? gm2.b(subSequence.toString(), str) : new SpannableString(subSequence.toString());
                                                                zb7Var.s = i5;
                                                                staticLayout = w5(b, textPaint, i5, this.R1 >= 4 ? -1.0f : f, this.P1 > 0);
                                                                i17 = i5;
                                                            } else {
                                                                zb7Var.s = i17;
                                                            }
                                                            StaticLayout staticLayout2 = staticLayout;
                                                            zb7Var.e = staticLayout2;
                                                            zb7Var.n = 0;
                                                            zb7Var.r = staticLayout2.getText().length();
                                                            zb7Var.w = staticLayout2.getHeight();
                                                            zb7Var.J = (int) Math.min(textPaint4.getTextSize() * 1.4f * 3.0f, zb7Var.w);
                                                            int i26 = this.P1;
                                                            if (i26 != 0) {
                                                                if (i26 == 1) {
                                                                    zb7Var.f -= nm.M(5.3f);
                                                                } else if (i26 == 2) {
                                                                    zb7Var.f -= nm.M(4.5f);
                                                                } else if (i26 == 3) {
                                                                    zb7Var.f -= nm.M(4.2f);
                                                                }
                                                            }
                                                            staticLayout = staticLayout2;
                                                        } else {
                                                            if (i24 < i23) {
                                                                i6 = i;
                                                                charSequence2 = charSequence9;
                                                                textPaint2 = textPaint4;
                                                                z8 = z5;
                                                            } else {
                                                                zb7Var.n = i23;
                                                                zb7Var.r = i24;
                                                                try {
                                                                    SpannableString valueOf = (!zb7Var.L || zb7Var.M) ? SpannableString.valueOf(subSequence) : gm2.b(subSequence.toString(), str);
                                                                    zb7Var.s = i5;
                                                                    StaticLayout w5 = w5(valueOf, textPaint, i5, this.R1 >= 4 ? -1.0f : f, false);
                                                                    zb7Var.e = w5;
                                                                    zb7Var.w = w5.getHeight();
                                                                    zb7Var.J = (int) Math.min(textPaint4.getTextSize() * 1.4f * 3.0f, zb7Var.w);
                                                                } catch (Exception e) {
                                                                    i6 = i;
                                                                    charSequence2 = charSequence9;
                                                                    textPaint2 = textPaint4;
                                                                    z8 = z5;
                                                                    ug4.g(e, true);
                                                                }
                                                            }
                                                            i4++;
                                                            i = i6;
                                                            arrayList = arrayList2;
                                                            textPaint4 = textPaint2;
                                                            z11 = z18;
                                                            charSequence9 = charSequence2;
                                                            z5 = z8;
                                                        }
                                                        this.C2.add(zb7Var);
                                                        lineCount = zb7Var.e.getLineCount();
                                                        f2 = zb7Var.e.getLineLeft(lineCount - 1);
                                                        if (i4 == 0 && f2 >= f) {
                                                            this.y2 = f2;
                                                        }
                                                        float f8 = zb7Var.e.getLineWidth(lineCount - 1);
                                                        if (zb7Var.M) {
                                                            if (zb7Var.L) {
                                                                c2 = zb7Var.c();
                                                            }
                                                            CharSequence charSequence10 = charSequence9;
                                                            ceil2 = (int) Math.ceil(f8);
                                                            if (ceil2 > i + 80) {
                                                                ceil2 = i;
                                                            }
                                                            i7 = size - 1;
                                                            if (i4 == i7) {
                                                                this.v2 = ceil2;
                                                            }
                                                            float f9 = ceil2;
                                                            int i27 = i;
                                                            ceil3 = (int) Math.ceil(Math.max(0.0f, f2) + f9);
                                                            if (zb7Var.M) {
                                                                zb7Var.H = 0.0f;
                                                                int i28 = 0;
                                                                while (i28 < lineCount) {
                                                                    try {
                                                                        i13 = ceil2;
                                                                        try {
                                                                            zb7Var.H = Math.max(zb7Var.H, zb7Var.e.getLineRight(i28));
                                                                        } catch (Exception unused) {
                                                                            zb7Var.H = this.w2;
                                                                            i28++;
                                                                            ceil2 = i13;
                                                                        }
                                                                    } catch (Exception unused2) {
                                                                        i13 = ceil2;
                                                                    }
                                                                    i28++;
                                                                    ceil2 = i13;
                                                                }
                                                            }
                                                            int i29 = ceil2;
                                                            charSequence2 = charSequence10;
                                                            if (lineCount > 1) {
                                                                int i30 = i29;
                                                                float f10 = 0.0f;
                                                                int i31 = 0;
                                                                boolean z19 = false;
                                                                float f11 = 0.0f;
                                                                int i32 = ceil3;
                                                                while (i31 < lineCount) {
                                                                    int i33 = lineCount;
                                                                    try {
                                                                        f3 = zb7Var.e.getLineWidth(i31);
                                                                    } catch (Exception unused3) {
                                                                        f3 = 0.0f;
                                                                    }
                                                                    if (zb7Var.M) {
                                                                        c4 = nm.M(32.0f);
                                                                    } else {
                                                                        if (zb7Var.L) {
                                                                            c4 = zb7Var.c();
                                                                        }
                                                                        float f12 = zb7Var.e.getLineLeft(i31);
                                                                        float f13 = f12;
                                                                        if (f3 <= i27 + 20) {
                                                                            i10 = i27;
                                                                            textPaint3 = textPaint4;
                                                                            f5 = i10;
                                                                            i11 = i17;
                                                                            f4 = 0.0f;
                                                                        } else {
                                                                            i10 = i27;
                                                                            textPaint3 = textPaint4;
                                                                            i11 = i17;
                                                                            f4 = f13;
                                                                            f5 = f3;
                                                                        }
                                                                        z9 = z19;
                                                                        if (f4 > 0.0f) {
                                                                            z10 = z5;
                                                                            if (zb7Var.e.getParagraphDirection(i31) != -1) {
                                                                                zb7Var.x = (byte) (zb7Var.x | 2);
                                                                                i12 = 1;
                                                                                if (!z9 && f4 == 0.0f) {
                                                                                    try {
                                                                                        if (zb7Var.e.getParagraphDirection(i31) == i12) {
                                                                                            z9 = true;
                                                                                        }
                                                                                    } catch (Exception unused4) {
                                                                                        z19 = true;
                                                                                    }
                                                                                }
                                                                                z19 = z9;
                                                                                f10 = Math.max(f10, f5);
                                                                                float f14 = f4 + f5;
                                                                                f11 = Math.max(f11, f14);
                                                                                i30 = Math.max(i30, (int) Math.ceil(f5));
                                                                                i32 = Math.max(i32, (int) Math.ceil(f14));
                                                                                i31++;
                                                                                textPaint4 = textPaint3;
                                                                                i17 = i11;
                                                                                z5 = z10;
                                                                                i27 = i10;
                                                                                lineCount = i33;
                                                                            }
                                                                        } else {
                                                                            z10 = z5;
                                                                        }
                                                                        this.y2 = Math.min(this.y2, f4);
                                                                        i12 = 1;
                                                                        zb7Var.x = (byte) (zb7Var.x | 1);
                                                                        this.x2 = true;
                                                                        if (!z9) {
                                                                            if (zb7Var.e.getParagraphDirection(i31) == i12) {
                                                                            }
                                                                        }
                                                                        z19 = z9;
                                                                        f10 = Math.max(f10, f5);
                                                                        float f142 = f4 + f5;
                                                                        f11 = Math.max(f11, f142);
                                                                        i30 = Math.max(i30, (int) Math.ceil(f5));
                                                                        i32 = Math.max(i32, (int) Math.ceil(f142));
                                                                        i31++;
                                                                        textPaint4 = textPaint3;
                                                                        i17 = i11;
                                                                        z5 = z10;
                                                                        i27 = i10;
                                                                        lineCount = i33;
                                                                    }
                                                                    f3 += c4;
                                                                    float f122 = zb7Var.e.getLineLeft(i31);
                                                                    float f132 = f122;
                                                                    if (f3 <= i27 + 20) {
                                                                    }
                                                                    z9 = z19;
                                                                    if (f4 > 0.0f) {
                                                                    }
                                                                    this.y2 = Math.min(this.y2, f4);
                                                                    i12 = 1;
                                                                    zb7Var.x = (byte) (zb7Var.x | 1);
                                                                    this.x2 = true;
                                                                    if (!z9) {
                                                                    }
                                                                    z19 = z9;
                                                                    f10 = Math.max(f10, f5);
                                                                    float f1422 = f4 + f5;
                                                                    f11 = Math.max(f11, f1422);
                                                                    i30 = Math.max(i30, (int) Math.ceil(f5));
                                                                    i32 = Math.max(i32, (int) Math.ceil(f1422));
                                                                    i31++;
                                                                    textPaint4 = textPaint3;
                                                                    i17 = i11;
                                                                    z5 = z10;
                                                                    i27 = i10;
                                                                    lineCount = i33;
                                                                }
                                                                i8 = i17;
                                                                z8 = z5;
                                                                i6 = i27;
                                                                textPaint2 = textPaint4;
                                                                if (!z19) {
                                                                    if (i4 == i7) {
                                                                        this.v2 = i30;
                                                                    }
                                                                    f11 = f10;
                                                                } else if (i4 == i7) {
                                                                    this.v2 = ceil3;
                                                                }
                                                                max = Math.max(this.w2, (int) Math.ceil(f11));
                                                                this.w2 = max;
                                                                ceil3 = i32;
                                                                f = 0.0f;
                                                            } else {
                                                                i8 = i17;
                                                                z8 = z5;
                                                                i6 = i27;
                                                                f = 0.0f;
                                                                textPaint2 = textPaint4;
                                                                if (f2 > 0.0f) {
                                                                    float min = Math.min(this.y2, f2);
                                                                    this.y2 = min;
                                                                    i9 = min == 0.0f ? (int) (f9 + f2) : i29;
                                                                    this.x2 = size != 1;
                                                                    zb7Var.x = (byte) (zb7Var.x | 1);
                                                                } else {
                                                                    zb7Var.x = (byte) (zb7Var.x | 2);
                                                                    i9 = i29;
                                                                }
                                                                max = Math.max(this.w2, Math.min(i6, i9));
                                                                this.w2 = max;
                                                            }
                                                            if (zb7Var.Y) {
                                                                this.w2 = Math.max(max, i6);
                                                            } else {
                                                                mie mieVar = zb7Var.P;
                                                                if (mieVar != null) {
                                                                    this.w2 = (int) Math.max(max, Math.min(mieVar.c + nm.M(15.0f), zb7Var.e == null ? f : r7.getWidth()));
                                                                }
                                                            }
                                                            zb7Var.y.clear();
                                                            if (!this.N0 && !this.L2) {
                                                                if (zb7Var.M) {
                                                                    if (zb7Var.L) {
                                                                        c3 = zb7Var.c();
                                                                    }
                                                                    kza.b(null, zb7Var.e, -1, ceil3, null, zb7Var.y);
                                                                } else {
                                                                    c3 = nm.M(32.0f);
                                                                }
                                                                ceil3 -= c3;
                                                                kza.b(null, zb7Var.e, -1, ceil3, null, zb7Var.y);
                                                            }
                                                            i17 = i8;
                                                            i4++;
                                                            i = i6;
                                                            arrayList = arrayList2;
                                                            textPaint4 = textPaint2;
                                                            z11 = z18;
                                                            charSequence9 = charSequence2;
                                                            z5 = z8;
                                                        } else {
                                                            c2 = nm.M(32.0f);
                                                        }
                                                        f8 += c2;
                                                        CharSequence charSequence102 = charSequence9;
                                                        ceil2 = (int) Math.ceil(f8);
                                                        if (ceil2 > i + 80) {
                                                        }
                                                        i7 = size - 1;
                                                        if (i4 == i7) {
                                                        }
                                                        float f92 = ceil2;
                                                        int i272 = i;
                                                        ceil3 = (int) Math.ceil(Math.max(0.0f, f2) + f92);
                                                        if (zb7Var.M) {
                                                        }
                                                        int i292 = ceil2;
                                                        charSequence2 = charSequence102;
                                                        if (lineCount > 1) {
                                                        }
                                                        if (zb7Var.Y) {
                                                        }
                                                        zb7Var.y.clear();
                                                        if (!this.N0) {
                                                            if (zb7Var.M) {
                                                            }
                                                            ceil3 -= c3;
                                                            kza.b(null, zb7Var.e, -1, ceil3, null, zb7Var.y);
                                                        }
                                                        i17 = i8;
                                                        i4++;
                                                        i = i6;
                                                        arrayList = arrayList2;
                                                        textPaint4 = textPaint2;
                                                        z11 = z18;
                                                        charSequence9 = charSequence2;
                                                        z5 = z8;
                                                    }
                                                    i5 = i - c;
                                                    boolean z182 = z11;
                                                    if (size != 1) {
                                                    }
                                                    this.C2.add(zb7Var);
                                                    lineCount = zb7Var.e.getLineCount();
                                                    f2 = zb7Var.e.getLineLeft(lineCount - 1);
                                                    if (i4 == 0) {
                                                        this.y2 = f2;
                                                    }
                                                    float f82 = zb7Var.e.getLineWidth(lineCount - 1);
                                                    if (zb7Var.M) {
                                                    }
                                                    f82 += c2;
                                                    CharSequence charSequence1022 = charSequence9;
                                                    ceil2 = (int) Math.ceil(f82);
                                                    if (ceil2 > i + 80) {
                                                    }
                                                    i7 = size - 1;
                                                    if (i4 == i7) {
                                                    }
                                                    float f922 = ceil2;
                                                    int i2722 = i;
                                                    ceil3 = (int) Math.ceil(Math.max(0.0f, f2) + f922);
                                                    if (zb7Var.M) {
                                                    }
                                                    int i2922 = ceil2;
                                                    charSequence2 = charSequence1022;
                                                    if (lineCount > 1) {
                                                    }
                                                    if (zb7Var.Y) {
                                                    }
                                                    zb7Var.y.clear();
                                                    if (!this.N0) {
                                                    }
                                                    i17 = i8;
                                                    i4++;
                                                    i = i6;
                                                    arrayList = arrayList2;
                                                    textPaint4 = textPaint2;
                                                    z11 = z182;
                                                    charSequence9 = charSequence2;
                                                    z5 = z8;
                                                }
                                                if (this.D2) {
                                                    if (this.w2 > this.T1 - nm.M(80 + ((!B5() || c4() || this.k.isThreadMessage) ? 0 : 52))) {
                                                        z7 = true;
                                                        this.E2 = z7;
                                                        return;
                                                    }
                                                }
                                                z7 = false;
                                                this.E2 = z7;
                                                return;
                                            }
                                            int i34 = 0;
                                            int i35 = 0;
                                            while (i34 < ceil) {
                                                int min2 = z4 ? lineCount2 : Math.min(i22, lineCount2 - i35);
                                                boolean z20 = z4;
                                                int lineStart2 = v5.getLineStart(i35);
                                                int i36 = min2 + i35;
                                                int i37 = ceil;
                                                int lineEnd2 = v5.getLineEnd(i36 - 1);
                                                StaticLayout staticLayout3 = v5;
                                                int i38 = lineEnd2 - 1;
                                                if (i38 >= 0) {
                                                    i2 = lineEnd2;
                                                    if (i38 < staticLayout3.getText().length() && staticLayout3.getText().charAt(i38) == '\n') {
                                                        i3 = i2 - 1;
                                                        if (i3 < lineStart2) {
                                                            arrayList.add(new bc7(lineStart2, i3));
                                                            i35 = i36;
                                                        }
                                                        i34++;
                                                        z4 = z20;
                                                        ceil = i37;
                                                        v5 = staticLayout3;
                                                    }
                                                } else {
                                                    i2 = lineEnd2;
                                                }
                                                i3 = i2;
                                                if (i3 < lineStart2) {
                                                }
                                                i34++;
                                                z4 = z20;
                                                ceil = i37;
                                                v5 = staticLayout3;
                                            }
                                        }
                                        staticLayout = v5;
                                        z6 = false;
                                        int size2 = arrayList.size();
                                        this.F2 = z6;
                                        this.G2 = z6;
                                        this.K2 = z6;
                                        this.I2 = z6;
                                        this.J2 = z6;
                                        i4 = 0;
                                        CharSequence charSequence92 = charSequence;
                                        while (i4 < arrayList.size()) {
                                        }
                                        if (this.D2) {
                                        }
                                        z7 = false;
                                        this.E2 = z7;
                                        return;
                                    }
                                    M2 = nm.M(15.0f);
                                }
                                i = M2 + i17;
                                int lineCount22 = v5.getLineCount();
                                int i212 = this.R1;
                                if (i212 >= 50) {
                                }
                                if (Build.VERSION.SDK_INT < 24) {
                                }
                                if (z4) {
                                }
                                arrayList = new ArrayList();
                                if (!(charSequence instanceof Spanned)) {
                                }
                                if (z4) {
                                }
                                staticLayout = v5;
                                z6 = false;
                                arrayList.add(new bc7(0, staticLayout.getText().length()));
                                int size22 = arrayList.size();
                                this.F2 = z6;
                                this.G2 = z6;
                                this.K2 = z6;
                                this.I2 = z6;
                                this.J2 = z6;
                                i4 = 0;
                                CharSequence charSequence922 = charSequence;
                                while (i4 < arrayList.size()) {
                                }
                                if (this.D2) {
                                }
                                z7 = false;
                                this.E2 = z7;
                                return;
                            } catch (Exception e2) {
                                ug4.g(e2, true);
                                return;
                            }
                        }
                    }
                    f = 0.0f;
                    z2 = z12;
                    charSequence = charSequence8;
                    if (!this.I2) {
                    }
                    i = M2 + i17;
                    int lineCount222 = v5.getLineCount();
                    int i2122 = this.R1;
                    if (i2122 >= 50) {
                    }
                    if (Build.VERSION.SDK_INT < 24) {
                    }
                    if (z4) {
                    }
                    arrayList = new ArrayList();
                    if (!(charSequence instanceof Spanned)) {
                    }
                    if (z4) {
                    }
                    staticLayout = v5;
                    z6 = false;
                    arrayList.add(new bc7(0, staticLayout.getText().length()));
                    int size222 = arrayList.size();
                    this.F2 = z6;
                    this.G2 = z6;
                    this.K2 = z6;
                    this.I2 = z6;
                    this.J2 = z6;
                    i4 = 0;
                    CharSequence charSequence9222 = charSequence;
                    while (i4 < arrayList.size()) {
                    }
                    if (this.D2) {
                    }
                    z7 = false;
                    this.E2 = z7;
                    return;
                }
                M = nm.M(32.0f);
                q12 -= M;
                int i172 = q12;
                TextPaint textPaint42 = s1(this.k) instanceof TLRPC.TL_messageMediaGame ? yle.r2 : yle.i2;
                CharSequence charSequence82 = this.v;
                StaticLayout v52 = v5(charSequence82, textPaint42, i172, 1.0f, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0, Layout.Alignment.ALIGN_NORMAL, z);
                if (this.k2) {
                }
                f = 0.0f;
                z2 = z12;
                charSequence = charSequence82;
                if (!this.I2) {
                }
                i = M2 + i172;
                int lineCount2222 = v52.getLineCount();
                int i21222 = this.R1;
                if (i21222 >= 50) {
                }
                if (Build.VERSION.SDK_INT < 24) {
                }
                if (z4) {
                }
                arrayList = new ArrayList();
                if (!(charSequence instanceof Spanned)) {
                }
                if (z4) {
                }
                staticLayout = v52;
                z6 = false;
                arrayList.add(new bc7(0, staticLayout.getText().length()));
                int size2222 = arrayList.size();
                this.F2 = z6;
                this.G2 = z6;
                this.K2 = z6;
                this.I2 = z6;
                this.J2 = z6;
                i4 = 0;
                CharSequence charSequence92222 = charSequence;
                while (i4 < arrayList.size()) {
                }
                if (this.D2) {
                }
                z7 = false;
                this.E2 = z7;
                return;
            }
            StaticLayout v522 = v5(charSequence82, textPaint42, i172, 1.0f, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0, Layout.Alignment.ALIGN_NORMAL, z);
            if (this.k2) {
            }
            f = 0.0f;
            z2 = z12;
            charSequence = charSequence82;
            if (!this.I2) {
            }
            i = M2 + i172;
            int lineCount22222 = v522.getLineCount();
            int i212222 = this.R1;
            if (i212222 >= 50) {
            }
            if (Build.VERSION.SDK_INT < 24) {
            }
            if (z4) {
            }
            arrayList = new ArrayList();
            if (!(charSequence instanceof Spanned)) {
            }
            if (z4) {
            }
            staticLayout = v522;
            z6 = false;
            arrayList.add(new bc7(0, staticLayout.getText().length()));
            int size22222 = arrayList.size();
            this.F2 = z6;
            this.G2 = z6;
            this.K2 = z6;
            this.I2 = z6;
            this.J2 = z6;
            i4 = 0;
            CharSequence charSequence922222 = charSequence;
            while (i4 < arrayList.size()) {
            }
            if (this.D2) {
            }
            z7 = false;
            this.E2 = z7;
            return;
        } catch (Exception e3) {
            ug4.g(e3, true);
            return;
        }
        z = true;
        if (this.I2) {
        }
        q12 -= M;
        int i1722 = q12;
        TextPaint textPaint422 = s1(this.k) instanceof TLRPC.TL_messageMediaGame ? yle.r2 : yle.i2;
        CharSequence charSequence822 = this.v;
    }

    public final boolean o3() {
        TLRPC.MessageMedia messageMedia;
        d5d d5dVar;
        TLRPC.MessageMedia messageMedia2;
        Boolean bool = this.X2;
        TLRPC.Message message = this.k;
        boolean z = false;
        if (bool != null) {
            return (message == null || (messageMedia2 = message.media) == null || messageMedia2.webpage == null || !bool.booleanValue()) ? false : true;
        }
        if (message != null && (messageMedia = message.media) != null && (d5dVar = messageMedia.webpage) != null && !TextUtils.isEmpty(vzf.e(d5dVar.url))) {
            z = true;
        }
        this.X2 = Boolean.valueOf(z);
        return z;
    }

    public final boolean o5() {
        return (!(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || s1(this.k).webpage.document == null || G3(s1(this.k).webpage.document, false)) ? false : true;
    }

    public final void o6() {
        boolean z = !this.i1;
        SharedPreferences.Editor edit = mk7.w1(this.K1).d4.edit();
        String str = "c" + E0(this.k) + "_rec";
        this.i1 = z;
        edit.putBoolean(str, z).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0() {
        boolean z;
        int i;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        if (this.y != null) {
            return;
        }
        d5d d5dVar = this.k3;
        if (d5dVar == null) {
            d5dVar = s1(this.k) instanceof TLRPC.TL_messageMediaWebPage ? ((TLRPC.TL_messageMediaWebPage) s1(this.k)).webpage : null;
        }
        if (d5dVar != null) {
            for (int i2 = 0; i2 < d5dVar.attributes.size(); i2++) {
                TLRPC.WebPageAttribute webPageAttribute = d5dVar.attributes.get(i2);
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
            if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && (s1(this.k).webpage instanceof e5d) && s1(this.k).webpage.description != null) {
                this.y = Spannable.Factory.getInstance().newSpannable(s1(this.k).webpage.description);
                String str = s1(this.k).webpage.site_name;
                if (str != null) {
                    str = str.toLowerCase();
                }
                i = "instagram".equals(str) ? 1 : "twitter".equals(str) ? 2 : 0;
                if (TextUtils.isEmpty(this.y)) {
                    if (N(this.y)) {
                        try {
                            nm.c((Spannable) this.y, 1, false, true);
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                    }
                    CharSequence m = oz3.m(this.y, yle.i2.getFontMetricsInt(), false, null, 0);
                    this.y = m;
                    ArrayList arrayList = this.B1;
                    if (arrayList != null) {
                        b(m, arrayList, b4(), z, false, !z, 0);
                        Q5(this.y, this.B1, yle.i2.getFontMetricsInt(), false);
                    }
                    if (i != 0) {
                        if (!(this.y instanceof Spannable)) {
                            this.y = new SpannableStringBuilder(this.y);
                        }
                        h(c4(), this.y, false, i, 0, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if ((s1(this.k) instanceof TLRPC.TL_messageMediaGame) && s1(this.k).game.description != null) {
                this.y = Spannable.Factory.getInstance().newSpannable(s1(this.k).game.description);
            } else if ((s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && s1(this.k).description != null) {
                this.y = Spannable.Factory.getInstance().newSpannable(s1(this.k).description);
            }
        }
        i = 0;
        if (TextUtils.isEmpty(this.y)) {
        }
    }

    public final int p1() {
        xu9 xu9Var = this.z2;
        if (xu9Var == null) {
            return this.v2;
        }
        ArrayList arrayList = xu9Var.h;
        ArrayList arrayList2 = xu9Var.g;
        if (arrayList2.isEmpty() || xu9Var.d || xu9Var.H()) {
            return xu9Var.C;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((qt9) obj).b >= arrayList2.size() - 1) {
                    return xu9Var.C;
                }
            }
        }
        tt9 tt9Var = (tt9) h50.g(1, arrayList2);
        return tt9Var.w() ? xu9Var.C : tt9Var.K();
    }

    public final b4d p2() {
        b1c V1;
        if (u4() && (V1 = V1(I0())) != null) {
            return V1.display_metadata;
        }
        return null;
    }

    public final boolean p3() {
        return q3(this.k);
    }

    public final boolean p4() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return ((TLRPC.TL_messageMediaPoll) s1).poll.quiz;
        }
        return false;
    }

    public final boolean p5() {
        TLRPC.Message message = this.k;
        return q3(message) && message.ephemeralAnchorMsgId != 0;
    }

    public final boolean q() {
        TLRPC.MessageMedia s1 = s1(this.k);
        if ((s1 instanceof TLRPC.TL_messageMediaToDo) && !z3(this.k)) {
            return c4() || ((TLRPC.TL_messageMediaToDo) s1).todo.others_can_complete;
        }
        return false;
    }

    public final void q0(k2d k2dVar, boolean z) {
        String str;
        String a0;
        if (k2dVar == null) {
            k2dVar = mk7.w1(this.K1).b2(Long.valueOf(E0(this.k)));
        }
        String k = k2dVar != null ? faf.k(k2dVar, true) : "";
        try {
            if ("XTR".equals(this.k.action.currency)) {
                str = "XTR " + this.k.action.total_amount;
            } else {
                fj6 D0 = fj6.D0();
                aec aecVar = this.k.action;
                str = D0.p(aecVar.total_amount, aecVar.currency);
            }
        } catch (Exception e) {
            ug4.g(e, true);
            str = "<error>";
        }
        dc7 dc7Var = this.C;
        if (dc7Var == null || !(r1(dc7Var) instanceof TLRPC.TL_messageMediaInvoice)) {
            aec aecVar2 = this.k.action;
            int i = aecVar2.subscription_until_date;
            if (i != 0) {
                long j = i;
                if (z) {
                    a0 = fj6.a0(null, null, 2131746897, k, str, fj6.x(j, false));
                    this.v = a0;
                } else {
                    a0 = fj6.a0(null, null, 2131746891, str, k, fj6.x(j, false));
                    this.v = a0;
                }
            } else if (!aecVar2.recurring_init || z) {
                a0 = fj6.a0(null, null, 2131746895, str, k);
                this.v = a0;
            } else {
                a0 = fj6.a0(null, null, 2131746894, str, k);
                this.v = a0;
            }
        } else {
            aec aecVar3 = this.k.action;
            if (aecVar3.subscription_until_date != 0) {
                dc7 dc7Var2 = this.C;
                if (z) {
                    a0 = fj6.a0(null, null, 2131746896, k, str, r1(dc7Var2).title, fj6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                } else {
                    a0 = fj6.a0(null, null, 2131746892, str, k, r1(dc7Var2).title, fj6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                }
            } else if (!aecVar3.recurring_init || z) {
                a0 = fj6.a0(null, null, 2131746898, str, k, r1(this.C).title);
                this.v = a0;
            } else {
                a0 = fj6.a0(null, null, 2131746893, str, k, r1(this.C).title);
                this.v = a0;
            }
        }
        this.v = l9b.b1(a0);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0211  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int q1() {
        int M;
        Uri parse;
        String lastPathSegment;
        int M2;
        int M3;
        if (!nm.S1() || this.T == 0) {
            this.T1 = F1();
        } else {
            this.T1 = nm.M(530.0f);
        }
        this.U1 = nm.p;
        TextPaint textPaint = yle.i2;
        this.X1 = textPaint != null ? textPaint.getTextSize() : 0.0f;
        this.V1 = apa.B0;
        this.W1 = A0();
        boolean z = this.V1 && !c4();
        int M4 = this.Y2 ? nm.M(71.0f) : 0;
        if (this.D2 && !this.o2) {
            M = this.T1 - nm.M(60.0f);
            if (z) {
                M = zt6.A(24.0f, this.T1, M4) - A0();
                M3 = B0() << 1;
            } else if (this.Y2) {
                M3 = nm.M(64.0f);
            } else if (B5() && !c4() && !this.k.isThreadMessage) {
                M3 = nm.M(52.0f);
            }
            M -= M3;
        } else if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && s1(this.k).webpage != null && "telegram_background".equals(s1(this.k).webpage.type)) {
            try {
                parse = Uri.parse(s1(this.k).webpage.url);
                lastPathSegment = parse.getLastPathSegment();
            } catch (Exception unused) {
            }
            if (parse.getQueryParameter("bg_color") != null) {
                M = nm.M(220.0f);
            } else {
                if (lastPathSegment.length() == 6 || (lastPathSegment.length() == 13 && lastPathSegment.charAt(6) == '-')) {
                    M = nm.M(200.0f);
                }
                M = 0;
            }
        } else {
            if (s1(this.k) != null && s1(this.k).webpage != null && !s1(this.k).webpage.attributes.isEmpty()) {
                int size = s1(this.k).webpage.attributes.size();
                loop0: for (int i = 0; i < size; i++) {
                    TLRPC.WebPageAttribute webPageAttribute = s1(this.k).webpage.attributes.get(i);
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
                        M = nm.M(200.0f);
                        break loop0;
                    }
                }
            }
            M = 0;
        }
        if (M == 0) {
            if (z) {
                int A = (zt6.A(24.0f, this.T1, M4) - A0()) - (B0() << 1);
                M = s1(this.k) instanceof TLRPC.TL_messageMediaGame ? A - nm.M(10.0f) : A;
            } else {
                boolean B5 = B5();
                int M5 = this.T1 - nm.M(this.D == 36 ? 40.0f : 80.0f);
                if (this.Y2) {
                    M2 = nm.M(this.D == 36 ? 75.0f : 64.0f);
                } else {
                    if (B5 && !c4() && !this.k.isThreadMessage) {
                        M2 = nm.M(52.0f);
                    }
                    if (E5() && (this.o2 || !c4())) {
                        M5 -= nm.M((this.o2 || !c4()) ? 14.0f : 40.0f);
                    }
                    M = !(s1(this.k) instanceof TLRPC.TL_messageMediaGame) ? M5 - nm.M(10.0f) : M5;
                }
                M5 -= M2;
                if (E5()) {
                    M5 -= nm.M((this.o2 || !c4()) ? 14.0f : 40.0f);
                }
                if (!(s1(this.k) instanceof TLRPC.TL_messageMediaGame)) {
                }
            }
        }
        int i3 = this.P1;
        if (i3 < 1) {
            return M;
        }
        int i4 = this.R1;
        if (i4 <= 100) {
            return i3 - i4 < (apa.o() < 2 ? 50 : 100) ? (N2() || z3(this.k)) ? Math.min(M, (int) (this.T1 * 0.65f)) : M : M;
        }
        return M;
    }

    public final int q2() {
        String str;
        Integer num = this.t3;
        if (num != null) {
            return num.intValue();
        }
        if (!Z4(this.k)) {
            this.t3 = -1;
            return -1;
        }
        TLRPC.MessageMedia r1 = r1(this);
        int i = r1.video_timestamp;
        if (i != 0) {
            return i;
        }
        d5d d5dVar = r1.webpage;
        if (d5dVar != null && (str = d5dVar.url) != null) {
            try {
                int V = LaunchActivity.V(Uri.parse(str));
                this.t3 = Integer.valueOf(V);
                return V;
            } catch (Exception unused) {
            }
        }
        this.t3 = -1;
        return -1;
    }

    public final boolean q4() {
        return (m3() || E4() || !D4() || q3(this.k) || u3() || !z()) ? false : true;
    }

    public final boolean q5() {
        return r5(this.k);
    }

    public final void q6() {
        int i = this.K1;
        r6(mk7.w1(i).d, mk7.w1(i).b, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [k2d] */
    /* JADX WARN: Type inference failed for: r10v1, types: [k2d] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    public final void r0(bxb bxbVar, k2d k2dVar) {
        boolean z;
        if (k2dVar == 0 && bxbVar == null) {
            boolean D3 = D3();
            int i = this.K1;
            k2dVar = k2dVar;
            if (D3) {
                k2dVar = mk7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
            }
            if (k2dVar == 0) {
                ukc ukcVar = this.k.peer_id;
                if (ukcVar instanceof hlc) {
                    bxbVar = mk7.w1(i).O0(Long.valueOf(this.k.peer_id.channel_id));
                } else if (ukcVar instanceof jlc) {
                    bxbVar = mk7.w1(i).O0(Long.valueOf(this.k.peer_id.chat_id));
                }
            }
        }
        dc7 dc7Var = this.C;
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            if (!(message instanceof TLRPC.TL_messageEmpty) && !(message.action instanceof qfc)) {
                if (dc7Var.W3()) {
                    String M0 = fj6.M0(2131754587, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M0, "un1", bxbVar);
                    return;
                }
                if (Z4(this.C.k)) {
                    String M02 = fj6.M0(2131754579, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M02, "un1", bxbVar);
                    return;
                }
                if (H3(this.C.k)) {
                    String M03 = fj6.M0(2131754588, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M03, "un1", bxbVar);
                    return;
                }
                if (f5(this.C.k)) {
                    String M04 = fj6.M0(2131754578, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M04, "un1", bxbVar);
                    return;
                }
                if (this.C.u4()) {
                    String M05 = fj6.M0(2131754582, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M05, "un1", bxbVar);
                    return;
                }
                if ((this.C.G4() || this.C.V2()) && !this.C.S2()) {
                    String M06 = fj6.M0(2131754581, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M06, "un1", bxbVar);
                    return;
                }
                if (r1(this.C) instanceof TLRPC.TL_messageMediaDocument) {
                    String M07 = fj6.M0(2131754592, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M07, "un1", bxbVar);
                    return;
                }
                if (r1(this.C) instanceof TLRPC.TL_messageMediaGeo) {
                    String M08 = fj6.M0(2131754590, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M08, "un1", bxbVar);
                    return;
                }
                if (r1(this.C) instanceof TLRPC.TL_messageMediaGeoLive) {
                    String M09 = fj6.M0(2131754589, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M09, "un1", bxbVar);
                    return;
                }
                if (r1(this.C) instanceof TLRPC.TL_messageMediaContact) {
                    String M010 = fj6.M0(2131754593, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M010, "un1", bxbVar);
                    return;
                }
                boolean z2 = r1(this.C) instanceof TLRPC.TL_messageMediaPoll;
                dc7 dc7Var2 = this.C;
                if (z2) {
                    if (((TLRPC.TL_messageMediaPoll) r1(dc7Var2)).poll.quiz) {
                        String M011 = fj6.M0(2131754583, null);
                        if (k2dVar != 0) {
                            bxbVar = k2dVar;
                        }
                        this.v = T5(M011, "un1", bxbVar);
                        return;
                    }
                    String M012 = fj6.M0(2131754584, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M012, "un1", bxbVar);
                    return;
                }
                if (r1(dc7Var2) instanceof TLRPC.TL_messageMediaPhoto) {
                    String M013 = fj6.M0(2131754585, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M013, "un1", bxbVar);
                    return;
                }
                boolean z4 = r1(this.C) instanceof TLRPC.TL_messageMediaPaidMedia;
                dc7 dc7Var3 = this.C;
                if (z4) {
                    this.v = fj6.G((int) ((TLRPC.TL_messageMediaPaidMedia) r1(dc7Var3)).stars_amount, "NotificationPinnedPaidMedia", bxbVar != null ? bxbVar.title : faf.r(k2dVar));
                    return;
                }
                boolean z5 = r1(dc7Var3) instanceof TLRPC.TL_messageMediaGame;
                dc7 dc7Var4 = this.C;
                if (z5) {
                    String a0 = fj6.a0("ActionPinnedGame", null, 2131754591, "🎮 " + r1(dc7Var4).game.title);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    CharSequence T5 = T5(a0, "un1", bxbVar);
                    this.v = T5;
                    this.v = oz3.m(T5, yle.i2.getFontMetricsInt(), false, null, 0);
                    return;
                }
                CharSequence charSequence = dc7Var4.v;
                if (charSequence == null || charSequence.length() <= 0) {
                    String M014 = fj6.M0(2131754586, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M014, "un1", bxbVar);
                    return;
                }
                CharSequence cloneSpans = nn.cloneSpans(this.C.v);
                if (cloneSpans.length() > 20) {
                    cloneSpans = cloneSpans.subSequence(0, 20);
                    z = true;
                } else {
                    z = false;
                }
                CharSequence m = oz3.m(cloneSpans, yle.i2.getFontMetricsInt(), true, null, 0);
                dc7 dc7Var5 = this.C;
                if (dc7Var5 != null && dc7Var5.k != null) {
                    m = dc7Var5.P5(m, yle.i2.getFontMetricsInt());
                }
                zz6.g(this.C, (Spannable) m);
                if (z) {
                    if (m instanceof SpannableStringBuilder) {
                        ((SpannableStringBuilder) m).append((CharSequence) "...");
                    } else if (m != null) {
                        m = new SpannableStringBuilder(m).append((CharSequence) "...");
                    }
                }
                SpannableStringBuilder n0 = nm.n0(fj6.M0(2131754580, null), m);
                if (k2dVar != 0) {
                    bxbVar = k2dVar;
                }
                this.v = T5(n0, "un1", bxbVar);
                return;
            }
        }
        String M015 = fj6.M0(2131754586, null);
        if (k2dVar != 0) {
            bxbVar = k2dVar;
        }
        this.v = T5(M015, "un1", bxbVar);
    }

    public final boolean r3() {
        return s3(this.k);
    }

    public final boolean r4() {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        dc7 dc7Var = this.C;
        if ((dc7Var == null || !(dc7Var.k instanceof TLRPC.TL_messageEmpty)) && (messageReplyHeader = (message = this.k).reply_to) != null) {
            return ((messageReplyHeader.reply_to_msg_id == 0 && messageReplyHeader.reply_to_random_id == 0) || (message.flags & 8) == 0) ? false : true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:1507:0x279f, code lost:
    
        if (Y4(r4.document) != false) goto L1490;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1508:0x27b0, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1528:0x27ae, code lost:
    
        if ((((yhc) r5).flags & 4) != 0) goto L1490;
     */
    /* JADX WARN: Removed duplicated region for block: B:1434:0x25ae  */
    /* JADX WARN: Removed duplicated region for block: B:1452:0x2619  */
    /* JADX WARN: Removed duplicated region for block: B:1454:0x261d  */
    /* JADX WARN: Removed duplicated region for block: B:1634:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x09bd  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x09e6  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0a42  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0a66  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0f58  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x1132  */
    /* JADX WARN: Removed duplicated region for block: B:684:0x114e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:703:0x11ab  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x11c0  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x1208  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x1213  */
    /* JADX WARN: Removed duplicated region for block: B:811:0x1419  */
    /* JADX WARN: Removed duplicated region for block: B:831:0x14b8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x2a56  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r6(AbstractMap abstractMap, AbstractMap abstractMap2, sp6 sp6Var, sp6 sp6Var2) {
        k2d k2dVar;
        bxb x0;
        boolean z;
        String str;
        char c;
        String G;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String str2;
        String p;
        boolean V;
        bxb x02;
        gvc gvcVar;
        String p2;
        String str3;
        bxb bxbVar;
        bxb bxbVar2;
        long j;
        String str4;
        String str5;
        TLObject tLObject;
        bxb bxbVar3;
        bxb bxbVar4;
        bxb bxbVar5;
        ArrayList<TLRPC.VideoSize> arrayList;
        CharSequence T5;
        int indexOf;
        SpannableStringBuilder X2;
        int i;
        TLObject tLObject2;
        ukc ukcVar;
        bxb bxbVar6;
        boolean z2;
        bxb bxbVar7;
        String str6;
        boolean z4;
        bxb bxbVar8;
        uk ukVar;
        uk ukVar2;
        bxb x03;
        char c2;
        String G2;
        String L0;
        ukc ukcVar2 = this.k.from_id;
        if (ukcVar2 instanceof llc) {
            k2dVar = m2(abstractMap, sp6Var, ukcVar2.user_id);
        } else {
            if (ukcVar2 instanceof hlc) {
                x0 = x0(abstractMap2, sp6Var2, ukcVar2.channel_id);
                k2dVar = null;
                TLObject tLObject3 = k2dVar == null ? k2dVar : x0;
                this.t2 = false;
                this.h1 = false;
                TLRPC.Message message = this.k;
                z = message instanceof TLRPC.TL_messageService;
                int i2 = this.K1;
                if (z) {
                    bxb bxbVar9 = x0;
                    str = "";
                    this.G0 = false;
                    String I1 = mk7.w1(i2).I1(this.k.restriction_reason);
                    if (TextUtils.isEmpty(I1)) {
                        qoc qocVar = this.k.rich_message;
                        if (qocVar != null) {
                            c4();
                            SpannableStringBuilder e0 = e0(qocVar);
                            this.v = e0;
                            this.v = nm.O2(e0);
                        } else if (T3() || E4()) {
                            String str7 = this.k.message;
                            if (str7 != null) {
                                try {
                                    if (str7.length() > 200) {
                                        this.v = nm.V.matcher(this.k.message).replaceAll("\u200c");
                                    } else {
                                        this.v = nm.U.matcher(this.k.message).replaceAll("\u200c");
                                    }
                                } catch (Throwable unused) {
                                    this.v = this.k.message;
                                }
                            } else {
                                this.v = str7;
                            }
                        } else {
                            boolean z5 = s1(this.k) instanceof TLRPC.TL_messageMediaGiveaway;
                            TLRPC.Message message2 = this.k;
                            if (z5) {
                                zhc zhcVar = message2.fwd_from;
                                if (zhcVar != null) {
                                    ukc ukcVar3 = zhcVar.from_id;
                                    if (ukcVar3 instanceof hlc) {
                                        V = qe2.V(x0(abstractMap2, sp6Var2, ukcVar3.channel_id));
                                        this.v = fj6.L0(!V ? 2131753437 : 2131753431);
                                    }
                                }
                                V = qe2.V(bxbVar9);
                                this.v = fj6.L0(!V ? 2131753437 : 2131753431);
                            } else if (s1(message2) instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                this.v = fj6.L0(2131753347);
                            } else {
                                boolean z6 = s1(this.k) instanceof TLRPC.TL_messageMediaStory;
                                TLRPC.Message message3 = this.k;
                                if (z6) {
                                    if (s1(message3).via_mention) {
                                        k2d b2 = mk7.w1(i2).b2(Long.valueOf(s1(this.k).user_id));
                                        if (b2 == null || (p = faf.p(b2)) == null) {
                                            str2 = null;
                                        } else {
                                            StringBuilder sb = new StringBuilder();
                                            zt6.x(sb, mk7.w1(i2).S2, "/", p, "/s/");
                                            sb.append(s1(this.k).id);
                                            str2 = sb.toString();
                                        }
                                        if (str2 != null) {
                                            SpannableString spannableString = new SpannableString(str2);
                                            this.v = spannableString;
                                            spannableString.setSpan(new b7f("https://".concat(str2), new oke()), 0, this.v.length(), 33);
                                        } else {
                                            this.v = str;
                                        }
                                    } else {
                                        this.v = fj6.L0(2131750461);
                                    }
                                } else if (s1(message3) instanceof TLRPC.TL_messageMediaDice) {
                                    this.v = F0();
                                } else {
                                    boolean z7 = s1(this.k) instanceof TLRPC.TL_messageMediaPoll;
                                    TLRPC.Message message4 = this.k;
                                    if (z7) {
                                        if (((TLRPC.TL_messageMediaPoll) s1(message4)).poll.quiz) {
                                            this.v = fj6.L0(2131745976);
                                        } else {
                                            this.v = fj6.L0(2131746716);
                                        }
                                    } else if (s1(message4) instanceof TLRPC.TL_messageMediaToDo) {
                                        TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) s1(this.k);
                                        hvc hvcVar = tL_messageMediaToDo.todo;
                                        if (hvcVar == null || (tL_textWithEntities = hvcVar.title) == null || tL_textWithEntities.text.isEmpty()) {
                                            this.v = fj6.L0(2131748070);
                                        } else {
                                            this.v = fj6.U(2131748068, i0(tL_messageMediaToDo.todo.title, c4()));
                                        }
                                    } else if (g5()) {
                                        this.v = fj6.L0(2131753904);
                                    } else if (t4()) {
                                        this.v = fj6.L0(2131753903);
                                    } else {
                                        boolean z8 = s1(this.k) instanceof TLRPC.TL_messageMediaPaidMedia;
                                        TLRPC.Message message5 = this.k;
                                        if (z8) {
                                            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) s1(message5);
                                            int size = tL_messageMediaPaidMedia.extended_media.size();
                                            boolean z9 = false;
                                            for (int i3 = 0; i3 < size; i3++) {
                                                whc whcVar = tL_messageMediaPaidMedia.extended_media.get(i3);
                                                if (whcVar instanceof xhc) {
                                                    TLRPC.MessageMedia messageMedia = ((xhc) whcVar).media;
                                                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                                    }
                                                    z9 = false;
                                                } else if (whcVar instanceof yhc) {
                                                }
                                                if (z9) {
                                                    break;
                                                }
                                            }
                                            if (size == 1) {
                                                G = fj6.L0(z9 ? 2131753886 : 2131753901);
                                                c = 0;
                                            } else {
                                                c = 0;
                                                G = fj6.G(size, z9 ? "Media" : "Photos", new Object[0]);
                                            }
                                            this.v = G;
                                            Object[] objArr = new Object[1];
                                            objArr[c] = G;
                                            this.v = l9b.b1(fj6.Z(2131753902, objArr));
                                        } else if (s1(message5) instanceof TLRPC.TL_messageMediaPhoto) {
                                            if (s1(this.k).ttl_seconds != 0 && !(this.k instanceof TLRPC.TL_message_secret)) {
                                                this.v = fj6.L0(2131753930);
                                            } else if (h1() != 0) {
                                                this.v = fj6.L0(2131754258);
                                            } else if (R3()) {
                                                this.v = fj6.L0(2131753915);
                                            } else {
                                                this.v = fj6.L0(2131753901);
                                            }
                                        } else if (V4() || ((s1(this.k) instanceof TLRPC.TL_messageMediaDocument) && (((L0() instanceof TLRPC.TL_documentEmpty) || L0() == null) && s1(this.k).ttl_seconds != 0))) {
                                            if (s1(this.k).ttl_seconds != 0) {
                                                TLRPC.Message message6 = this.k;
                                                if (!(message6 instanceof TLRPC.TL_message_secret)) {
                                                    if (s1(message6).voice) {
                                                        this.v = fj6.L0(2131753882);
                                                    } else if (s1(this.k).round) {
                                                        this.v = fj6.L0(2131753893);
                                                    } else {
                                                        this.v = fj6.L0(2131753929);
                                                    }
                                                }
                                            }
                                            this.v = fj6.L0(2131753886);
                                        } else if (d5()) {
                                            this.v = fj6.L0(2131753935);
                                        } else if (u4()) {
                                            this.v = fj6.L0(2131753894);
                                        } else if ((s1(this.k) instanceof TLRPC.TL_messageMediaGeo) || (s1(this.k) instanceof TLRPC.TL_messageMediaVenue)) {
                                            this.v = fj6.L0(2131753914);
                                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                                            this.v = fj6.L0(2131753919);
                                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaContact) {
                                            this.v = fj6.L0(2131753932);
                                            if (!TextUtils.isEmpty(s1(this.k).vcard)) {
                                                this.a2 = cc7.M(s1(this.k).vcard);
                                            }
                                        } else {
                                            boolean z10 = s1(this.k) instanceof TLRPC.TL_messageMediaGame;
                                            TLRPC.Message message7 = this.k;
                                            if (z10) {
                                                this.v = message7.message;
                                            } else {
                                                boolean z11 = s1(message7) instanceof TLRPC.TL_messageMediaInvoice;
                                                TLRPC.Message message8 = this.k;
                                                if (z11) {
                                                    this.v = s1(message8).description;
                                                } else if (s1(message8) instanceof TLRPC.TL_messageMediaUnsupported) {
                                                    this.v = fj6.L0(2131743244);
                                                } else {
                                                    boolean z12 = s1(this.k) instanceof TLRPC.TL_messageMediaWidget;
                                                    TLRPC.Message message9 = this.k;
                                                    if (z12) {
                                                        this.v = TextUtils.isEmpty(message9.message) ? fj6.L0(2131753879) : this.k.message;
                                                    } else if (s1(message9) instanceof TLRPC.TL_messageMediaDocument) {
                                                        if (G4() || W2(L0(), true)) {
                                                            String c22 = c2();
                                                            if (c22 == null || c22.length() <= 0) {
                                                                this.v = fj6.L0(2131753889);
                                                            } else {
                                                                this.v = zt6.o(c22, " ", fj6.L0(2131753889));
                                                            }
                                                        } else if (W3()) {
                                                            this.v = fj6.L0(2131753905);
                                                        } else if (E3()) {
                                                            this.v = fj6.L0(2131753924);
                                                        } else {
                                                            String D = pg4.D(L0());
                                                            if (TextUtils.isEmpty(D)) {
                                                                this.v = fj6.L0(2131753928);
                                                            } else {
                                                                this.v = D;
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
                        this.v = I1;
                        this.G0 = true;
                    }
                } else {
                    aec aecVar = message.action;
                    if (aecVar != null) {
                        String str8 = "un1";
                        if (aecVar instanceof ufc) {
                            k2d m2 = m2(abstractMap, sp6Var, ((ufc) aecVar).new_creator_id);
                            String L02 = fj6.L0(2131754594);
                            this.v = L02;
                            CharSequence T52 = T5(L02, "un1", m2);
                            this.v = T52;
                            this.v = T5(T52, "un2", tLObject3);
                        } else if (aecVar instanceof fec) {
                            k2d m22 = m2(abstractMap, sp6Var, ((fec) aecVar).new_creator_id);
                            String L03 = fj6.L0(2131754661);
                            this.v = L03;
                            CharSequence T53 = T5(L03, "un1", tLObject3);
                            this.v = T53;
                            this.v = T5(T53, "un2", m22);
                        } else if (aecVar instanceof tfc) {
                            k2d m23 = m2(abstractMap, sp6Var, ((tfc) aecVar).bot_id);
                            k2d m24 = m2(abstractMap, sp6Var, this.k.peer_id.user_id);
                            String L04 = fj6.L0(2131754597);
                            this.v = L04;
                            CharSequence T54 = T5(L04, "un1", m23);
                            this.v = T54;
                            this.v = T5(T54, "un2", m24);
                        } else if (aecVar instanceof dec) {
                            long j2 = ((dec) aecVar).inviter_id;
                            k2d m25 = j2 != 0 ? m2(abstractMap, sp6Var, j2) : null;
                            if (m25 == null || faf.D(m25)) {
                                this.v = fj6.L0(2131754663);
                            } else {
                                this.v = T5(fj6.L0(2131754664), "un1", m25);
                            }
                        } else if (aecVar instanceof TLRPC.TL_messageActionSetSameChatWallPaper) {
                            this.U = vb2.b;
                            this.D = 10;
                            TLRPC.TL_messageActionSetSameChatWallPaper tL_messageActionSetSameChatWallPaper = (TLRPC.TL_messageActionSetSameChatWallPaper) aecVar;
                            k2d m26 = m2(abstractMap, sp6Var, c4() ? 0L : D0());
                            ArrayList arrayList2 = new ArrayList();
                            this.p0 = arrayList2;
                            TLRPC.Document document = tL_messageActionSetSameChatWallPaper.wallpaper.document;
                            if (document != null) {
                                arrayList2.addAll(document.thumbs);
                                this.n0 = tL_messageActionSetSameChatWallPaper.wallpaper.document;
                            }
                            if (m26 != null) {
                                if (m26.id == t9f.h(i2).n) {
                                    this.v = fj6.Z(2131754559, new Object[0]);
                                } else {
                                    this.v = fj6.Z(2131754560, m26.first_name);
                                }
                            } else if (x0 != null) {
                                this.v = fj6.L0(qe2.V(x0) ? 2131754558 : 2131754553);
                            } else if (k2dVar != null) {
                                this.v = fj6.Z(2131754552, faf.j(k2dVar));
                            }
                        } else if (aecVar instanceof qgc) {
                            this.U = vb2.b;
                            qgc qgcVar = (qgc) aecVar;
                            this.D = 22;
                            ArrayList arrayList3 = new ArrayList();
                            this.p0 = arrayList3;
                            TLRPC.Document document2 = qgcVar.wallpaper.document;
                            if (document2 != null) {
                                arrayList3.addAll(document2.thumbs);
                                this.n0 = qgcVar.wallpaper.document;
                            }
                            k2d m27 = m2(abstractMap, sp6Var, c4() ? 0L : D0());
                            k2d m28 = m2(abstractMap, sp6Var, D0());
                            if (m27 != null) {
                                if (m27.id != t9f.h(i2).n) {
                                    SpannableString spannableString2 = new SpannableString(faf.j(m27));
                                    spannableString2.setSpan(new s6f(nm.o()), 0, spannableString2.length(), 33);
                                    if (qgcVar.same) {
                                        this.D = 10;
                                        L0 = fj6.L0(2131754560);
                                        this.v = L0;
                                    } else if (qgcVar.for_both) {
                                        L0 = fj6.L0(2131754556);
                                        this.v = L0;
                                    } else {
                                        L0 = fj6.L0(2131754557);
                                        this.v = L0;
                                    }
                                    this.v = nm.L2(L0, spannableString2, "%s");
                                } else if (qgcVar.same) {
                                    this.D = 10;
                                    this.v = fj6.Z(2131754559, new Object[0]);
                                } else if (!qgcVar.for_both || m28 == null) {
                                    this.v = fj6.L0(2131754555);
                                } else {
                                    this.v = fj6.L0(2131754554);
                                    SpannableString spannableString3 = new SpannableString(faf.j(m28));
                                    spannableString3.setSpan(new s6f(nm.o()), 0, spannableString3.length(), 33);
                                    this.v = nm.L2(this.v, spannableString3, "%s");
                                }
                            } else if (x0 != null) {
                                this.v = fj6.L0(qe2.V(x0) ? 2131754558 : 2131754553);
                            } else if (k2dVar != null) {
                                this.v = fj6.Z(2131754552, faf.j(k2dVar));
                            }
                        } else {
                            if (aecVar instanceof pfc) {
                                pfc pfcVar = (pfc) aecVar;
                                if ((message.peer_id instanceof jlc) || N4()) {
                                    this.v = fj6.Z(2131754612, fj6.W(3, pfcVar.schedule_date, false));
                                } else {
                                    this.v = fj6.Z(2131754655, fj6.W(3, pfcVar.schedule_date, false));
                                }
                            } else if (aecVar instanceof ofc) {
                                int i4 = aecVar.duration;
                                if (i4 != 0) {
                                    int i5 = i4 / 86400;
                                    if (i5 > 0) {
                                        c2 = 0;
                                        G2 = fj6.G(i5, "Days", new Object[0]);
                                    } else {
                                        c2 = 0;
                                        int i6 = i4 / 3600;
                                        if (i6 > 0) {
                                            G2 = fj6.G(i6, "Hours", new Object[0]);
                                        } else {
                                            int i7 = i4 / 60;
                                            G2 = i7 > 0 ? fj6.G(i7, "Minutes", new Object[0]) : fj6.G(i4, "Seconds", new Object[0]);
                                        }
                                    }
                                    if (!(this.k.peer_id instanceof jlc) && !N4()) {
                                        Object[] objArr2 = new Object[1];
                                        objArr2[c2] = G2;
                                        this.v = fj6.Z(2131754657, objArr2);
                                    } else if (b4()) {
                                        Object[] objArr3 = new Object[1];
                                        objArr3[c2] = G2;
                                        this.v = fj6.Z(2131754615, objArr3);
                                    } else {
                                        Object[] objArr4 = new Object[1];
                                        objArr4[c2] = G2;
                                        this.v = T5(fj6.Z(2131754616, objArr4), "un1", tLObject3);
                                    }
                                } else if (!(message.peer_id instanceof jlc) && !N4()) {
                                    this.v = fj6.L0(2131754656);
                                } else if (b4()) {
                                    this.v = fj6.L0(2131754610);
                                } else {
                                    this.v = T5(fj6.L0(2131754611), "un1", tLObject3);
                                }
                            } else if (aecVar instanceof rfc) {
                                long j3 = aecVar.user_id;
                                if (j3 == 0 && aecVar.users.size() == 1) {
                                    j3 = this.k.action.users.get(0).longValue();
                                }
                                if (j3 != 0) {
                                    k2d m29 = m2(abstractMap, sp6Var, j3);
                                    if (b4()) {
                                        this.v = T5(fj6.L0(2131754609), "un2", m29);
                                    } else if (j3 == t9f.h(i2).e()) {
                                        this.v = T5(fj6.L0(2131754613), "un1", tLObject3);
                                    } else {
                                        CharSequence T55 = T5(fj6.L0(2131754614), "un2", m29);
                                        this.v = T55;
                                        this.v = T5(T55, "un1", tLObject3);
                                    }
                                } else if (b4()) {
                                    this.v = U5(fj6.L0(2131754609), this.k.action.users, abstractMap, sp6Var);
                                } else {
                                    CharSequence U5 = U5(fj6.L0(2131754614), this.k.action.users, abstractMap, sp6Var);
                                    this.v = U5;
                                    this.v = T5(U5, "un1", tLObject3);
                                }
                            } else if (aecVar instanceof dfc) {
                                dfc dfcVar = (dfc) aecVar;
                                long G1 = G1(dfcVar.from_id);
                                TLObject m210 = G1 > 0 ? m2(abstractMap, sp6Var, G1) : x0(abstractMap2, sp6Var2, -G1);
                                long G12 = G1(dfcVar.to_id);
                                long e = t9f.h(i2).e();
                                if (G12 == e) {
                                    this.v = T5(fj6.Z(2131754496, fj6.y(dfcVar.distance, 2, null)), "un1", m210);
                                } else {
                                    TLObject m211 = G12 > 0 ? m2(abstractMap, sp6Var, G12) : x0(abstractMap2, sp6Var2, -G12);
                                    int i8 = dfcVar.distance;
                                    if (G1 == e) {
                                        this.v = T5(fj6.Z(2131754495, fj6.y(i8, 2, null)), "un1", m211);
                                    } else {
                                        CharSequence T56 = T5(fj6.Z(2131754497, fj6.y(i8, 2, null)), "un2", m211);
                                        this.v = T56;
                                        this.v = T5(T56, "un1", m210);
                                    }
                                }
                            } else if (aecVar instanceof afc) {
                                this.v = ((afc) aecVar).message;
                            } else if (aecVar instanceof lec) {
                                if (b4()) {
                                    this.v = fj6.L0(2131754489);
                                } else {
                                    this.v = T5(fj6.L0(2131754649), "un1", tLObject3);
                                }
                            } else if (aecVar instanceof oec) {
                                if (D3()) {
                                    TLRPC.Message message10 = this.k;
                                    if (message10.action.user_id == message10.from_id.user_id) {
                                        if (b4()) {
                                            this.v = fj6.L0(2131754487);
                                        } else {
                                            this.v = T5(fj6.L0(2131754598), "un1", tLObject3);
                                        }
                                    }
                                }
                                k2d m212 = m2(abstractMap, sp6Var, this.k.action.user_id);
                                if (b4()) {
                                    this.v = T5(fj6.L0(2131754488), "un2", m212);
                                } else if (this.k.action.user_id == t9f.h(i2).e()) {
                                    this.v = T5(fj6.L0(2131754599), "un1", tLObject3);
                                } else {
                                    CharSequence T57 = T5(fj6.L0(2131754600), "un2", m212);
                                    this.v = T57;
                                    this.v = T5(T57, "un1", tLObject3);
                                }
                            } else if (aecVar instanceof bgc) {
                                bgc bgcVar = (bgc) aecVar;
                                long n = gj3.n(bgcVar.peer);
                                TLObject m213 = n >= 0 ? m2(abstractMap, sp6Var, n) : x0(abstractMap2, sp6Var2, -n);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(bgcVar.currency);
                                sb2.append(" ");
                                this.v = l9b.b1(T5(fj6.Z(2131754573, zt6.m(bgcVar.total_amount, ',', sb2)), "un1", m213));
                            } else {
                                boolean g = hre.g(aecVar, mhc.class, nhc.class);
                                TLRPC.Message message11 = this.k;
                                vk vkVar = vk.b;
                                if (g) {
                                    String h = lt4.h(i2, gj3.n(message11.peer_id));
                                    if (h == null) {
                                        bxb x04 = x0(abstractMap2, sp6Var2, -gj3.n(this.k.peer_id));
                                        if (x04 != null) {
                                            long j4 = x04.linked_monoforum_id;
                                            if (j4 != 0 && (x03 = x0(abstractMap2, sp6Var2, j4)) != null) {
                                                x04 = x03;
                                            }
                                        }
                                        h = gj3.G(null, null, x04);
                                    }
                                    String l = gj3.l(m2(abstractMap, sp6Var, gj3.n(this.k.saved_peer_id)));
                                    ne7 H5 = H5();
                                    aec aecVar2 = this.k.action;
                                    if (aecVar2 instanceof mhc) {
                                        boolean z13 = ((mhc) aecVar2).payer_initiated;
                                        if (H5 == null || (ukVar2 = H5.a) == null) {
                                            this.v = fj6.Z(z13 ? 2131743793 : 2131743795, l, h);
                                        } else {
                                            this.v = l9b.d1(fj6.Z(z13 ? 2131743794 : 2131743796, l, h, ukVar2.b()), ukVar2.a == vkVar);
                                        }
                                    } else if (aecVar2 instanceof nhc) {
                                        if (H5 == null || (ukVar = H5.a) == null) {
                                            this.v = fj6.Z(2131743798, h);
                                        } else {
                                            this.v = l9b.d1(fj6.Z(2131743799, h, ukVar.b()), ukVar.a == vkVar);
                                        }
                                    }
                                } else {
                                    aec aecVar3 = message11.action;
                                    if (aecVar3 instanceof jec) {
                                        long j5 = aecVar3.user_id;
                                        if (j5 == 0 && aecVar3.users.size() == 1) {
                                            j5 = this.k.action.users.get(0).longValue();
                                        }
                                        if (j5 != 0) {
                                            k2d m214 = m2(abstractMap, sp6Var, j5);
                                            long j6 = this.k.peer_id.channel_id;
                                            bxb x05 = j6 != 0 ? x0(abstractMap2, sp6Var2, j6) : null;
                                            ukc ukcVar4 = this.k.from_id;
                                            if (ukcVar4 == null || j5 != ukcVar4.user_id) {
                                                if (b4()) {
                                                    this.v = T5(fj6.L0(2131754493), "un2", m214);
                                                } else if (j5 != t9f.h(i2).e()) {
                                                    CharSequence T58 = T5(fj6.L0(2131754687), "un2", m214);
                                                    this.v = T58;
                                                    this.v = T5(T58, "un1", tLObject3);
                                                } else if (this.k.peer_id.channel_id == 0) {
                                                    this.v = T5(fj6.L0(2131754683), "un1", tLObject3);
                                                } else if (x05 == null || !x05.megagroup) {
                                                    this.v = T5(fj6.L0(2131752463), "un1", tLObject3);
                                                } else {
                                                    this.v = T5(fj6.L0(2131748252), "un1", tLObject3);
                                                }
                                            } else if (qe2.T(x05) && !x05.megagroup) {
                                                this.h1 = true;
                                                this.v = fj6.L0(2131752322);
                                            } else if (this.k.peer_id.channel_id != 0) {
                                                if (j5 == t9f.h(i2).e()) {
                                                    this.v = fj6.L0(2131752311);
                                                } else {
                                                    this.v = T5(fj6.L0(2131754685), "un1", tLObject3);
                                                }
                                            } else if (b4()) {
                                                this.v = fj6.L0(2131754684);
                                            } else {
                                                this.v = T5(fj6.L0(2131754686), "un1", tLObject3);
                                            }
                                        } else if (b4()) {
                                            this.v = U5(fj6.L0(2131754493), this.k.action.users, abstractMap, sp6Var);
                                        } else {
                                            CharSequence U52 = U5(fj6.L0(2131754687), this.k.action.users, abstractMap, sp6Var);
                                            this.v = U52;
                                            this.v = T5(U52, "un1", tLObject3);
                                        }
                                    } else if (aecVar3 instanceof vec) {
                                        bxb x06 = x0(abstractMap2, sp6Var2, ((vec) aecVar3).community_id);
                                        boolean V2 = qe2.V(x0(abstractMap2, sp6Var2, -gj3.n(this.k.peer_id)));
                                        if (b4()) {
                                            this.v = T5(fj6.L0(V2 ? 2131754601 : 2131754602), "un1", x06);
                                        } else {
                                            CharSequence T59 = T5(fj6.L0(2131754603), "un1", x06);
                                            this.v = T59;
                                            this.v = T5(T59, "un2", tLObject3);
                                        }
                                    } else if (aecVar3 instanceof sec) {
                                        if (b4()) {
                                            this.v = fj6.L0(2131754604);
                                        } else {
                                            this.v = T5(fj6.L0(2131754606), "un1", tLObject3);
                                        }
                                    } else if (aecVar3 instanceof ifc) {
                                        ifc ifcVar = (ifc) aecVar3;
                                        ukc ukcVar5 = message11.peer_id;
                                        if (ukcVar5 != null) {
                                            long j7 = ukcVar5.channel_id;
                                            if (j7 != 0) {
                                                bxbVar8 = x0(abstractMap2, sp6Var2, j7);
                                                boolean V3 = qe2.V(bxbVar8);
                                                if ((ifcVar.flags & 1) == 0) {
                                                    this.v = fj6.J((int) ifcVar.stars, V3 ? "BoostingStarsGiveawayJustStarted" : "BoostingStarsGiveawayJustStartedGroup", bxbVar8 != null ? bxbVar8.title : "");
                                                } else {
                                                    this.v = fj6.Z(V3 ? 2131753385 : 2131753384, bxbVar8 != null ? bxbVar8.title : "");
                                                }
                                            }
                                        }
                                        bxbVar8 = null;
                                        boolean V32 = qe2.V(bxbVar8);
                                        if ((ifcVar.flags & 1) == 0) {
                                        }
                                    } else if (aecVar3 instanceof thc) {
                                        thc thcVar = (thc) aecVar3;
                                        boolean isEmpty = TextUtils.isEmpty(thcVar.dapp_name);
                                        boolean z14 = thcVar.declined;
                                        if (isEmpty) {
                                            this.v = fj6.L0(z14 ? 2131742322 : thcVar.accepted ? 2131742319 : thcVar.expires <= ConnectionsManager.getInstance(i2).getCurrentTime() ? 2131742321 : 2131742320);
                                        } else {
                                            this.v = fj6.Z(z14 ? 2131742326 : thcVar.accepted ? 2131742323 : thcVar.expires <= ConnectionsManager.getInstance(i2).getCurrentTime() ? 2131742325 : 2131742324, thcVar.dapp_name);
                                        }
                                    } else if (aecVar3 instanceof bec) {
                                        ukc ukcVar6 = message11.peer_id;
                                        if (ukcVar6 != null) {
                                            long j8 = ukcVar6.channel_id;
                                            if (j8 != 0) {
                                                bxbVar7 = x0(abstractMap2, sp6Var2, j8);
                                                boolean V4 = qe2.V(bxbVar7);
                                                bec becVar = (bec) this.k.action;
                                                if (tLObject3 instanceof k2d) {
                                                    str6 = tLObject3 instanceof bxb ? ((bxb) tLObject3).title : "";
                                                    z4 = false;
                                                } else {
                                                    k2d k2dVar2 = (k2d) tLObject3;
                                                    z4 = faf.D(k2dVar2);
                                                    str6 = faf.j(k2dVar2);
                                                }
                                                if (z4) {
                                                    int i9 = becVar.boosts;
                                                    if (i9 <= 1) {
                                                        this.v = fj6.Z(V4 ? 2131753535 : 2131753523, str6);
                                                    } else {
                                                        this.v = fj6.G(i9, V4 ? "BoostingBoostsChannelByUserServiceMsgCount" : "BoostingBoostsGroupByUserServiceMsgCount", str6);
                                                    }
                                                } else {
                                                    int i10 = becVar.boosts;
                                                    if (i10 <= 1) {
                                                        this.v = fj6.L0(V4 ? 2131753532 : 2131753520);
                                                    } else {
                                                        this.v = fj6.G(i10, V4 ? "BoostingBoostsChannelByYouServiceMsgCount" : "BoostingBoostsGroupByYouServiceMsgCount", new Object[0]);
                                                    }
                                                }
                                            }
                                        }
                                        bxbVar7 = null;
                                        boolean V42 = qe2.V(bxbVar7);
                                        bec becVar2 = (bec) this.k.action;
                                        if (tLObject3 instanceof k2d) {
                                        }
                                        if (z4) {
                                        }
                                    } else if (aecVar3 instanceof kfc) {
                                        ukc ukcVar7 = message11.peer_id;
                                        if (ukcVar7 != null) {
                                            long j9 = ukcVar7.channel_id;
                                            if (j9 != 0) {
                                                bxbVar6 = x0(abstractMap2, sp6Var2, j9);
                                                boolean V5 = qe2.V(bxbVar6);
                                                kfc kfcVar = (kfc) this.k.action;
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                z2 = kfcVar.stars;
                                                int i11 = kfcVar.winners_count;
                                                if (z2) {
                                                    spannableStringBuilder.append((CharSequence) fj6.G(i11, "BoostingGiveawayServiceWinnersSelected", new Object[0]));
                                                    if (kfcVar.unclaimed_count > 0) {
                                                        spannableStringBuilder.append((CharSequence) "\n");
                                                        spannableStringBuilder.append((CharSequence) fj6.G(kfcVar.unclaimed_count, V5 ? "BoostingGiveawayServiceUndistributed" : "BoostingGiveawayServiceUndistributedGroup", new Object[0]));
                                                    }
                                                } else {
                                                    spannableStringBuilder.append((CharSequence) fj6.I(i11, "BoostingStarsGiveawayServiceWinnersSelected"));
                                                    if (kfcVar.unclaimed_count > 0) {
                                                        spannableStringBuilder.append((CharSequence) "\n");
                                                        spannableStringBuilder.append((CharSequence) fj6.G(kfcVar.unclaimed_count, V5 ? "BoostingStarsGiveawayServiceUndistributed" : "BoostingStarsGiveawayServiceUndistributedGroup", new Object[0]));
                                                    }
                                                }
                                                this.v = spannableStringBuilder;
                                            }
                                        }
                                        bxbVar6 = null;
                                        boolean V52 = qe2.V(bxbVar6);
                                        kfc kfcVar2 = (kfc) this.k.action;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        z2 = kfcVar2.stars;
                                        int i112 = kfcVar2.winners_count;
                                        if (z2) {
                                        }
                                        this.v = spannableStringBuilder2;
                                    } else if (aecVar3 instanceof kgc) {
                                        kgc kgcVar = (kgc) aecVar3;
                                        this.v = T5(nm.X2(fj6.I((int) kgcVar.stars, "ActionStarGiveawayPrize")), "un1", x0(abstractMap2, sp6Var2, -gj3.n(kgcVar.boost_peer)));
                                    } else if (aecVar3 instanceof ugc) {
                                        ugc ugcVar = (ugc) aecVar3;
                                        if (ugcVar.prepaid_upgrade) {
                                            i = (int) ugcVar.upgrade_stars;
                                        } else {
                                            TL_stars.StarGift starGift = ugcVar.gift;
                                            i = starGift != null ? (int) starGift.stars : 0;
                                            if (!ugcVar.upgrade_separate) {
                                                i += (int) ugcVar.upgrade_stars;
                                            }
                                        }
                                        ukc ukcVar8 = ugcVar.peer;
                                        boolean z15 = ukcVar8 != null && gj3.n(ukcVar8) < 0;
                                        k2d m215 = m2(abstractMap, sp6Var, this.k.peer_id.user_id);
                                        if (!ugcVar.prepaid_upgrade && (ukcVar = ugcVar.from_id) != null) {
                                            long n2 = gj3.n(ukcVar);
                                            tLObject3 = n2 >= 0 ? m2(abstractMap, sp6Var, n2) : x0(abstractMap2, sp6Var2, -n2);
                                        }
                                        ukc ukcVar9 = ugcVar.peer;
                                        if (ukcVar9 != null) {
                                            long n3 = gj3.n(ukcVar9);
                                            tLObject2 = n3 >= 0 ? m2(abstractMap, sp6Var, n3) : x0(abstractMap2, sp6Var2, -n3);
                                        } else {
                                            tLObject2 = null;
                                        }
                                        if (!ugcVar.prepaid_upgrade) {
                                            if (faf.C(D0()) && ugcVar.from_id == null) {
                                                this.v = nm.X2(fj6.L0(ugcVar.auction_acquired ? 2131754640 : 2131754625));
                                                this.w = fj6.L0(2131754549);
                                            } else if (z15) {
                                                SpannableStringBuilder X22 = nm.X2(fj6.I(i, "ActionGiftChannel"));
                                                this.v = X22;
                                                CharSequence T510 = T5(X22, "un1", tLObject3);
                                                this.v = T510;
                                                this.v = T5(T510, "un2", tLObject2);
                                                this.w = fj6.L0(2131754549);
                                            } else if (faf.D(m215)) {
                                                this.v = nm.X2(fj6.L0(ugcVar.auction_acquired ? 2131754640 : 2131754626));
                                                this.w = fj6.L0(2131754549);
                                            } else {
                                                boolean z16 = tLObject3 instanceof k2d;
                                                if (z16 && ((k2d) tLObject3).self && !ugcVar.forceIn) {
                                                    this.v = T5(nm.X2(fj6.L0(2131754635)), "un1", m215);
                                                    TLRPC.TL_textWithEntities tL_textWithEntities2 = ugcVar.message;
                                                    if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                                        this.w = fj6.L0(2131754549);
                                                    } else {
                                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ugcVar.message.text);
                                                        a(spannableStringBuilder3, ugcVar.message.entities, c4());
                                                        this.w = spannableStringBuilder3;
                                                    }
                                                } else if (z16 && faf.C(((k2d) tLObject3).id)) {
                                                    this.v = TextUtils.replace(nm.X2(fj6.L0(2131754636)), new String[]{"un1"}, new CharSequence[]{fj6.L0(2131744345)});
                                                } else {
                                                    this.v = T5(nm.X2(fj6.L0(2131754636)), "un1", tLObject3);
                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = ugcVar.message;
                                                    if (tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) {
                                                        this.w = fj6.L0(2131754549);
                                                    } else {
                                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(ugcVar.message.text);
                                                        a(spannableStringBuilder4, ugcVar.message.entities, c4());
                                                        this.w = spannableStringBuilder4;
                                                    }
                                                }
                                            }
                                        } else if ((tLObject3 instanceof k2d) && ((k2d) tLObject3).self && !ugcVar.forceIn) {
                                            this.v = T5(nm.X2(fj6.L0(2131754576)), "un1", m215);
                                        } else {
                                            this.v = T5(nm.X2(fj6.L0(2131754577)), "un1", tLObject3);
                                        }
                                        int indexOf2 = this.v.toString().indexOf("un2");
                                        if (indexOf2 != -1) {
                                            this.v = SpannableStringBuilder.valueOf(this.v).replace(indexOf2, indexOf2 + 3, (CharSequence) fj6.I(i, "Gift2StarsCount"));
                                        }
                                    } else if (aecVar3 instanceof ygc) {
                                        ygc ygcVar = (ygc) aecVar3;
                                        k2d m216 = m2(abstractMap, sp6Var, D0());
                                        TL_stars.StarsAmount starsAmount = ygcVar.resale_amount;
                                        if (starsAmount != null) {
                                            uk n4 = uk.n(starsAmount);
                                            long D0 = D0();
                                            ukc ukcVar10 = ygcVar.from_id;
                                            if (ukcVar10 != null) {
                                                D0 = gj3.n(ukcVar10);
                                            }
                                            TLObject m217 = D0 >= 0 ? m2(abstractMap, sp6Var, D0) : x0(abstractMap2, sp6Var2, -D0);
                                            if (ygcVar.craft) {
                                                this.v = nm.X2(fj6.L0(2131754526));
                                            } else {
                                                ukc ukcVar11 = ygcVar.peer;
                                                if (ukcVar11 != null) {
                                                    long n5 = gj3.n(ukcVar11);
                                                    TLObject m218 = n5 >= 0 ? m2(abstractMap, sp6Var, n5) : x0(abstractMap2, sp6Var2, -n5);
                                                    if (n4.a == vkVar) {
                                                        X2 = nm.X2(fj6.Z(2131754516, n4.d()));
                                                        this.v = X2;
                                                    } else {
                                                        X2 = nm.X2(fj6.I((int) n4.a(), "ActionUniqueGiftResaleService"));
                                                        this.v = X2;
                                                    }
                                                    CharSequence T511 = T5(X2, "un1", m217);
                                                    this.v = T511;
                                                    this.v = T5(T511, "un2", m218);
                                                } else {
                                                    if (ygcVar.from_offer) {
                                                        boolean z17 = c4() && D0() != t9f.h(i2).e();
                                                        if (n4.a == vkVar) {
                                                            this.v = nm.X2(fj6.Z(z17 ? 2131754512 : 2131754520, n4.d()));
                                                        } else {
                                                            this.v = nm.X2(fj6.I((int) n4.a(), z17 ? "ActionUniqueGiftResaleSoldOutbound" : "ActionUniqueGiftResaleOutbound"));
                                                        }
                                                    } else if (n4.a == vkVar) {
                                                        this.v = T5(nm.X2(fj6.Z(c4() ? 2131754520 : 2131754524, n4.d())), "un1", m217);
                                                    } else {
                                                        this.v = T5(nm.X2(fj6.I((int) n4.a(), c4() ? "ActionUniqueGiftResaleOutbound" : "ActionUniqueGiftResaleInbound")), "un1", m217);
                                                    }
                                                }
                                            }
                                        } else if (ygcVar.upgrade) {
                                            ukc ukcVar12 = ygcVar.peer;
                                            if (ukcVar12 != null) {
                                                long n6 = gj3.n(ukcVar12);
                                                this.v = T5(nm.X2(fj6.L0(2131754504)), "un1", n6 >= 0 ? m2(abstractMap, sp6Var, n6) : x0(abstractMap2, sp6Var2, -n6));
                                            } else if (faf.D(m216)) {
                                                this.v = nm.X2(fj6.L0(2131754502));
                                            } else {
                                                this.v = T5(nm.X2(fj6.L0(c4() ? 2131754503 : 2131754505)), "un1", m216);
                                            }
                                        } else {
                                            long D02 = D0();
                                            ukc ukcVar13 = ygcVar.from_id;
                                            if (ukcVar13 != null) {
                                                D02 = gj3.n(ukcVar13);
                                            }
                                            TLObject m219 = D02 >= 0 ? m2(abstractMap, sp6Var, D02) : x0(abstractMap2, sp6Var2, -D02);
                                            if (ygcVar.craft) {
                                                this.v = nm.X2(fj6.L0(2131754526));
                                            } else {
                                                ukc ukcVar14 = ygcVar.peer;
                                                if (ukcVar14 != null) {
                                                    long n7 = gj3.n(ukcVar14);
                                                    TLObject m220 = n7 >= 0 ? m2(abstractMap, sp6Var, n7) : x0(abstractMap2, sp6Var2, -n7);
                                                    SpannableStringBuilder X23 = nm.X2(fj6.L0(2131754506));
                                                    this.v = X23;
                                                    CharSequence T512 = T5(X23, "un1", m219);
                                                    this.v = T512;
                                                    this.v = T5(T512, "un2", m220);
                                                } else if (ygcVar.assigned) {
                                                    StringBuilder sb3 = new StringBuilder();
                                                    sb3.append(ygcVar.gift.title);
                                                    sb3.append(" #");
                                                    this.v = T5(nm.X2(fj6.Z(2131754507, zt6.m(ygcVar.gift.num, ',', sb3))), "un1", m219);
                                                } else {
                                                    this.v = T5(nm.X2(fj6.L0(c4() ? 2131754508 : 2131754509)), "un1", m219);
                                                }
                                            }
                                        }
                                    } else {
                                        bxb bxbVar10 = x0;
                                        if (aecVar3 instanceof gfc) {
                                            if (tLObject3 instanceof k2d) {
                                                k2d k2dVar3 = (k2d) tLObject3;
                                                if (k2dVar3.self) {
                                                    T5 = T5(nm.X2(fj6.L0(2131754635)), "un1", m2(abstractMap, sp6Var, message11.peer_id.user_id));
                                                    this.v = T5;
                                                } else if (faf.C(k2dVar3.id)) {
                                                    T5 = TextUtils.replace(nm.X2(fj6.L0(2131754636)), new String[]{"un1"}, new CharSequence[]{fj6.L0(2131744345)});
                                                    this.v = T5;
                                                }
                                                indexOf = T5.toString().indexOf("un2");
                                                if (indexOf != -1) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(this.v);
                                                    ck0 h2 = ck0.h();
                                                    aec aecVar4 = this.k.action;
                                                    String e2 = h2.e(aecVar4.amount, aecVar4.currency);
                                                    if ((this.k.action.flags & 1) != 0) {
                                                        e2 = String.format("%.2f", Double.valueOf(r4.cryptoAmount * 1.0E-9d)) + " " + this.k.action.cryptoCurrency + " (~ " + ((Object) e2) + ")";
                                                    }
                                                    this.v = valueOf.replace(indexOf, indexOf + 3, (CharSequence) e2);
                                                }
                                            }
                                            T5 = T5(nm.X2(fj6.L0(2131754636)), "un1", tLObject3);
                                            this.v = T5;
                                            indexOf = T5.toString().indexOf("un2");
                                            if (indexOf != -1) {
                                            }
                                        } else if ((aecVar3 instanceof efc) && ((efc) aecVar3).boost_peer != null) {
                                            this.v = fj6.L0(2131753265);
                                        } else if (hre.g(aecVar3, ffc.class, efc.class, hfc.class)) {
                                            if ((tLObject3 instanceof k2d) && ((k2d) tLObject3).self) {
                                                this.v = T5(nm.X2(fj6.L0(2131754635)), "un1", m2(abstractMap, sp6Var, this.k.peer_id.user_id));
                                            } else if (this.k.action instanceof hfc) {
                                                this.v = nm.X2(fj6.L0(2131754618));
                                            } else {
                                                this.v = T5(nm.X2(fj6.L0(2131754636)), "un1", tLObject3);
                                            }
                                            int indexOf3 = this.v.toString().indexOf("un2");
                                            if (indexOf3 != -1) {
                                                SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(this.v);
                                                ck0 h3 = ck0.h();
                                                aec aecVar5 = this.k.action;
                                                String e3 = h3.e(aecVar5.amount, aecVar5.currency);
                                                if ((this.k.action.flags & 1) != 0) {
                                                    e3 = String.format("%.2f", Double.valueOf(r4.cryptoAmount * 1.0E-9d)) + " " + this.k.action.cryptoCurrency + " (~ " + ((Object) e3) + ")";
                                                }
                                                this.v = valueOf2.replace(indexOf3, indexOf3 + 3, (CharSequence) e3);
                                            }
                                            this.v = l9b.b1(this.v);
                                        } else {
                                            TLRPC.Message message12 = this.k;
                                            aec aecVar6 = message12.action;
                                            if (aecVar6 instanceof jhc) {
                                                if (c4()) {
                                                    this.v = fj6.L0(2131754483);
                                                } else {
                                                    this.v = T5(nm.X2(fj6.L0(2131754543)), "un1", tLObject3);
                                                }
                                            } else if (aecVar6 instanceof khc) {
                                                TLRPC.Photo photo = aecVar6.photo;
                                                if (photo == null || (arrayList = photo.video_sizes) == null || arrayList.isEmpty()) {
                                                    this.v = fj6.L0(2131754540);
                                                } else {
                                                    this.v = fj6.L0(2131754536);
                                                }
                                            } else if (aecVar6 instanceof qec) {
                                                ukc ukcVar15 = message12.peer_id;
                                                if (ukcVar15 != null) {
                                                    long j10 = ukcVar15.channel_id;
                                                    if (j10 != 0) {
                                                        bxbVar5 = x0(abstractMap2, sp6Var2, j10);
                                                        if (qe2.T(bxbVar5) || bxbVar5.megagroup) {
                                                            if (b4()) {
                                                                if (W4()) {
                                                                    this.v = T5(fj6.L0(2131754658), "un1", tLObject3);
                                                                } else {
                                                                    this.v = T5(fj6.L0(2131754660), "un1", tLObject3);
                                                                }
                                                            } else if (W4()) {
                                                                this.v = fj6.L0(2131754490);
                                                            } else {
                                                                this.v = fj6.L0(2131754492);
                                                            }
                                                        } else if (W4()) {
                                                            this.v = fj6.L0(2131754652);
                                                        } else {
                                                            this.v = fj6.L0(2131754654);
                                                        }
                                                    }
                                                }
                                                bxbVar5 = null;
                                                if (qe2.T(bxbVar5)) {
                                                }
                                                if (b4()) {
                                                }
                                            } else if (aecVar6 instanceof rec) {
                                                ukc ukcVar16 = message12.peer_id;
                                                if (ukcVar16 != null) {
                                                    long j11 = ukcVar16.channel_id;
                                                    if (j11 != 0) {
                                                        bxbVar4 = x0(abstractMap2, sp6Var2, j11);
                                                        if (!qe2.T(bxbVar4) && !bxbVar4.megagroup) {
                                                            this.v = fj6.L0(2131754653).replace("un2", this.k.action.title);
                                                        } else if (b4()) {
                                                            this.v = T5(fj6.L0(2131754659).replace("un2", this.k.action.title), "un1", tLObject3);
                                                        } else {
                                                            this.v = fj6.L0(2131754491).replace("un2", this.k.action.title);
                                                        }
                                                    }
                                                }
                                                bxbVar4 = null;
                                                if (!qe2.T(bxbVar4)) {
                                                }
                                                if (b4()) {
                                                }
                                            } else if (aecVar6 instanceof nec) {
                                                ukc ukcVar17 = message12.peer_id;
                                                if (ukcVar17 != null) {
                                                    long j12 = ukcVar17.channel_id;
                                                    if (j12 != 0) {
                                                        bxbVar3 = x0(abstractMap2, sp6Var2, j12);
                                                        if (!qe2.T(bxbVar3) && !bxbVar3.megagroup) {
                                                            this.v = fj6.L0(2131754651);
                                                        } else if (b4()) {
                                                            this.v = T5(fj6.L0(2131754572), "un1", tLObject3);
                                                        } else {
                                                            this.v = fj6.L0(2131754486);
                                                        }
                                                    }
                                                }
                                                bxbVar3 = null;
                                                if (!qe2.T(bxbVar3)) {
                                                }
                                                if (b4()) {
                                                }
                                            } else if (!(aecVar6 instanceof TLRPC.TL_messageActionTTLChange)) {
                                                String str9 = ", ";
                                                if (aecVar6 instanceof lgc) {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    ArrayList<ukc> arrayList5 = ((lgc) this.k.action).peers;
                                                    int size2 = arrayList5.size();
                                                    int i12 = 0;
                                                    int i13 = 0;
                                                    int i14 = 0;
                                                    int i15 = 0;
                                                    while (i15 < size2) {
                                                        ukc ukcVar18 = arrayList5.get(i15);
                                                        i15++;
                                                        ukc ukcVar19 = ukcVar18;
                                                        ArrayList<ukc> arrayList6 = arrayList5;
                                                        boolean z18 = ukcVar19 instanceof llc;
                                                        if (z18) {
                                                            str4 = str9;
                                                            str5 = str8;
                                                            tLObject = mk7.w1(i2).b2(Long.valueOf(ukcVar19.user_id));
                                                            if (tLObject == null) {
                                                                tLObject = m2(abstractMap, sp6Var, ukcVar19.user_id);
                                                            }
                                                        } else {
                                                            str4 = str9;
                                                            str5 = str8;
                                                            if (ukcVar19 instanceof jlc) {
                                                                tLObject = mk7.w1(i2).O0(Long.valueOf(ukcVar19.chat_id));
                                                                if (tLObject == null) {
                                                                    tLObject = x0(abstractMap2, sp6Var2, ukcVar19.chat_id);
                                                                }
                                                            } else if (ukcVar19 instanceof hlc) {
                                                                tLObject = mk7.w1(i2).O0(Long.valueOf(ukcVar19.channel_id));
                                                                if (tLObject == null) {
                                                                    tLObject = x0(abstractMap2, sp6Var2, ukcVar19.channel_id);
                                                                }
                                                            } else {
                                                                tLObject = null;
                                                            }
                                                        }
                                                        if (z18) {
                                                            i12++;
                                                        } else if (ukcVar19 instanceof jlc) {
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
                                                        this.v = fj6.J0(i12, "ActionRequestedPeerUserPlural");
                                                    } else if (i13 > 0 && i13 != arrayList4.size()) {
                                                        this.v = fj6.J0(i13, "ActionRequestedPeerChannelPlural");
                                                    } else if (i14 <= 0 || i14 == arrayList4.size()) {
                                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                                        int i16 = 0;
                                                        while (i16 < arrayList4.size()) {
                                                            String str12 = str11;
                                                            spannableStringBuilder5.append(T5(str12, str12, (TLObject) arrayList4.get(i16)));
                                                            String str13 = str10;
                                                            if (i16 < arrayList4.size() - 1) {
                                                                spannableStringBuilder5.append((CharSequence) str13);
                                                            }
                                                            i16++;
                                                            str11 = str12;
                                                            str10 = str13;
                                                        }
                                                        this.v = nm.L2(fj6.L0(2131754571), spannableStringBuilder5, str11);
                                                    } else {
                                                        this.v = fj6.J0(i14, "ActionRequestedPeerChatPlural");
                                                    }
                                                    k2d b22 = mk7.w1(i2).b2(Long.valueOf(D0()));
                                                    if (b22 == null) {
                                                        b22 = m2(abstractMap, sp6Var, D0());
                                                    }
                                                    this.v = T5(this.v, "un2", b22);
                                                } else if (aecVar6 instanceof sgc) {
                                                    sgc sgcVar = (sgc) aecVar6;
                                                    ukc ukcVar20 = message12.peer_id;
                                                    if (ukcVar20 != null) {
                                                        long j13 = ukcVar20.channel_id;
                                                        if (j13 != 0) {
                                                            bxbVar2 = x0(abstractMap2, sp6Var2, j13);
                                                            if (bxbVar2 != null || bxbVar2.megagroup) {
                                                                j = sgcVar.auto_setting_from;
                                                                if (j == 0) {
                                                                    this.t2 = true;
                                                                    if (j == t9f.h(i2).n) {
                                                                        this.v = nm.X2(fj6.Z(2131753813, fj6.c0(sgcVar.period)));
                                                                    } else {
                                                                        TLObject tLObject4 = sp6Var != null ? (TLObject) sp6Var.f(sgcVar.auto_setting_from) : null;
                                                                        if (tLObject4 == null && abstractMap != null) {
                                                                            tLObject4 = (TLObject) abstractMap.get(Long.valueOf(sgcVar.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 == null && abstractMap2 != null) {
                                                                            tLObject4 = (TLObject) abstractMap2.get(Long.valueOf(sgcVar.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 == null) {
                                                                            tLObject4 = sgcVar.auto_setting_from > 0 ? mk7.w1(i2).b2(Long.valueOf(sgcVar.auto_setting_from)) : mk7.w1(i2).O0(Long.valueOf(-sgcVar.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 != null) {
                                                                            tLObject3 = tLObject4;
                                                                        }
                                                                        this.v = T5(nm.X2(fj6.Z(2131753814, fj6.c0(sgcVar.period))), "un1", tLObject3);
                                                                    }
                                                                } else if (sgcVar.period != 0) {
                                                                    boolean b4 = b4();
                                                                    int i17 = sgcVar.period;
                                                                    if (b4) {
                                                                        this.v = fj6.Z(2131754530, fj6.c0(i17));
                                                                    } else {
                                                                        this.v = T5(fj6.Z(2131754534, fj6.c0(i17)), "un1", tLObject3);
                                                                    }
                                                                } else if (b4()) {
                                                                    this.v = fj6.L0(2131754529);
                                                                } else {
                                                                    this.v = T5(fj6.L0(2131754531), "un1", tLObject3);
                                                                }
                                                            } else {
                                                                int i18 = sgcVar.period;
                                                                if (i18 != 0) {
                                                                    this.v = fj6.Z(2131754533, fj6.c0(i18));
                                                                } else {
                                                                    this.v = fj6.L0(2131754532);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    bxbVar2 = null;
                                                    if (bxbVar2 != null) {
                                                    }
                                                    j = sgcVar.auto_setting_from;
                                                    if (j == 0) {
                                                    }
                                                } else if (aecVar6 instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                                                    long j14 = message12.date * 1000;
                                                    String valueOf3 = (fj6.D0().o0() == null || fj6.D0().B0() == null) ? String.valueOf(this.k.date) : fj6.Z(2131742094, fj6.D0().B0().format(j14), fj6.D0().o0().format(j14));
                                                    k2d f = t9f.h(i2).f();
                                                    if (f == null) {
                                                        f = m2(abstractMap, sp6Var, this.k.peer_id.user_id);
                                                    }
                                                    String j15 = f != null ? faf.j(f) : "";
                                                    aec aecVar7 = this.k.action;
                                                    this.v = fj6.Z(2131747459, j15, valueOf3, aecVar7.title, aecVar7.address);
                                                } else if ((aecVar6 instanceof TLRPC.TL_messageActionUserJoined) || (aecVar6 instanceof zec)) {
                                                    str = "";
                                                    this.v = fj6.Z(2131747579, faf.r(k2dVar));
                                                } else if (aecVar6 instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                                                    this.v = fj6.Z(2131747578, faf.r(k2dVar));
                                                } else if (aecVar6 instanceof TLRPC.TL_messageEncryptedAction) {
                                                    TLRPC.DecryptedMessageAction decryptedMessageAction = aecVar6.encryptedAction;
                                                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                                                        if (b4()) {
                                                            this.v = fj6.L0(2131754527);
                                                        } else {
                                                            this.v = T5(fj6.L0(2131754528), "un1", tLObject3);
                                                        }
                                                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                                                        TLRPC.TL_decryptedMessageActionSetMessageTTL tL_decryptedMessageActionSetMessageTTL = (TLRPC.TL_decryptedMessageActionSetMessageTTL) decryptedMessageAction;
                                                        if (tL_decryptedMessageActionSetMessageTTL.ttl_seconds != 0) {
                                                            if (b4()) {
                                                                this.v = fj6.Z(2131748191, fj6.c0(tL_decryptedMessageActionSetMessageTTL.ttl_seconds));
                                                            } else {
                                                                this.v = fj6.Z(2131748192, faf.j(k2dVar), fj6.c0(tL_decryptedMessageActionSetMessageTTL.ttl_seconds));
                                                            }
                                                        } else if (b4()) {
                                                            this.v = fj6.L0(2131748189);
                                                        } else {
                                                            this.v = fj6.Z(2131748190, faf.j(k2dVar));
                                                        }
                                                    }
                                                } else if (aecVar6 instanceof mgc) {
                                                    if (b4()) {
                                                        this.v = fj6.L0(2131754527);
                                                    } else {
                                                        this.v = T5(fj6.L0(2131754528), "un1", tLObject3);
                                                    }
                                                } else if (aecVar6 instanceof TLRPC.TL_messageActionCreatedBroadcastList) {
                                                    this.v = fj6.L0(2131742149);
                                                } else if (aecVar6 instanceof gec) {
                                                    ukc ukcVar21 = message12.peer_id;
                                                    if (ukcVar21 != null) {
                                                        long j16 = ukcVar21.channel_id;
                                                        if (j16 != 0) {
                                                            bxbVar = x0(abstractMap2, sp6Var2, j16);
                                                            if (qe2.T(bxbVar) || !bxbVar.megagroup) {
                                                                this.v = fj6.L0(2131754650);
                                                            } else {
                                                                this.v = fj6.L0(2131754648);
                                                            }
                                                        }
                                                    }
                                                    bxbVar = null;
                                                    if (qe2.T(bxbVar)) {
                                                    }
                                                    this.v = fj6.L0(2131754650);
                                                } else if (aecVar6 instanceof wec) {
                                                    this.v = fj6.L0(2131754596);
                                                } else if (aecVar6 instanceof hec) {
                                                    this.v = fj6.L0(2131754596);
                                                } else if (aecVar6 instanceof hgc) {
                                                    r0(k2dVar == null ? x0(abstractMap2, sp6Var2, message12.peer_id.channel_id) : null, k2dVar);
                                                } else if (aecVar6 instanceof qfc) {
                                                    this.v = fj6.L0(2131748936);
                                                } else if (aecVar6 instanceof qhc) {
                                                    this.v = fj6.L0(2131743438);
                                                    qhc qhcVar = (qhc) this.k.action;
                                                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                                    tL_forumTopic.icon_emoji_id = qhcVar.icon_emoji_id;
                                                    tL_forumTopic.title = qhcVar.title;
                                                    tL_forumTopic.icon_color = qhcVar.icon_color;
                                                    this.w = nm.L2(fj6.L0(2131743416), lt4.j(tL_forumTopic, null, null), "%s");
                                                } else if (aecVar6 instanceof rhc) {
                                                    rhc rhcVar = (rhc) aecVar6;
                                                    if (k2dVar != null) {
                                                        str3 = jx2.o(k2dVar.first_name, k2dVar.last_name);
                                                    } else if (bxbVar10 != null) {
                                                        str3 = bxbVar10.title;
                                                        k2dVar = bxbVar10;
                                                    } else {
                                                        str3 = null;
                                                        k2dVar = null;
                                                    }
                                                    String trim = str3 != null ? str3.trim() : "DELETED";
                                                    aec aecVar8 = this.k.action;
                                                    int i19 = aecVar8.flags;
                                                    if ((i19 & 8) > 0) {
                                                        if (((rhc) aecVar8).hidden) {
                                                            this.v = T5(fj6.L0(2131743434), "%s", k2dVar);
                                                            this.w = fj6.L0(2131743435);
                                                        } else {
                                                            this.v = T5(fj6.L0(2131743420), "%s", k2dVar);
                                                            this.w = fj6.L0(2131743421);
                                                        }
                                                    } else if ((i19 & 4) > 0) {
                                                        if (((rhc) aecVar8).closed) {
                                                            this.v = T5(fj6.L0(2131743441), "%s", k2dVar);
                                                            this.w = fj6.L0(2131743442);
                                                        } else {
                                                            this.v = T5(fj6.L0(2131743422), "%s", k2dVar);
                                                            this.w = fj6.L0(2131743423);
                                                        }
                                                    } else if ((i19 & 2) != 0) {
                                                        int i20 = i19 & 1;
                                                        Drawable[] drawableArr = this.j2;
                                                        if (i20 != 0) {
                                                            TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                                            tL_forumTopic2.icon_emoji_id = rhcVar.icon_emoji_id;
                                                            tL_forumTopic2.title = rhcVar.title;
                                                            tL_forumTopic2.icon_color = it4.k[0];
                                                            CharSequence j17 = lt4.j(tL_forumTopic2, null, drawableArr);
                                                            this.v = nm.L2(nm.L2(fj6.L0(2131743444), trim, "%1$s"), j17, "%2$s");
                                                            this.w = fj6.L0(2131743426);
                                                            this.x = nm.L2(fj6.L0(2131743443), j17, "%s");
                                                        } else {
                                                            TLRPC.TL_forumTopic tL_forumTopic3 = new TLRPC.TL_forumTopic();
                                                            tL_forumTopic3.icon_emoji_id = rhcVar.icon_emoji_id;
                                                            str = "";
                                                            tL_forumTopic3.title = str;
                                                            tL_forumTopic3.icon_color = it4.k[0];
                                                            CharSequence j18 = lt4.j(tL_forumTopic3, null, drawableArr);
                                                            this.v = nm.L2(nm.L2(fj6.L0(2131743432), trim, "%1$s"), j18, "%2$s");
                                                            this.w = fj6.L0(2131743433);
                                                            this.x = nm.L2(fj6.L0(2131743431), j18, "%s");
                                                        }
                                                    } else {
                                                        str = "";
                                                        if ((i19 & 1) != 0) {
                                                            this.v = nm.L2(nm.L2(fj6.L0(2131743425), trim, "%1$s"), rhcVar.title, "%2$s");
                                                            this.w = fj6.L0(2131743426);
                                                            this.x = nm.L2(fj6.L0(2131743424), rhcVar.title, "%s");
                                                        }
                                                    }
                                                } else {
                                                    str = "";
                                                    if (aecVar6 instanceof cfc) {
                                                        n0(k2dVar);
                                                    } else if (aecVar6 instanceof yec) {
                                                        yec yecVar = (yec) aecVar6;
                                                        if (c4()) {
                                                            this.v = fj6.L0(2131751749);
                                                        } else if (yecVar.missed) {
                                                            this.v = fj6.L0(2131751753);
                                                        } else {
                                                            this.v = fj6.L0(2131751754);
                                                        }
                                                        int i21 = yecVar.duration;
                                                        if (i21 > 0) {
                                                            String o = fj6.o(i21);
                                                            String Z = fj6.Z(2131752550, this.v, o);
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
                                                                spannableString4.setSpan(new s6f(Typeface.DEFAULT), indexOf4, length, 0);
                                                                this.v = spannableString4;
                                                            }
                                                        }
                                                    } else if (aecVar6 instanceof ggc) {
                                                        ggc ggcVar = (ggc) aecVar6;
                                                        boolean z19 = ggcVar.reason instanceof tlc;
                                                        if (D3() && this.k.from_id.user_id == t9f.h(i2).e()) {
                                                            boolean z20 = ggcVar.video;
                                                            if (z19) {
                                                                if (z20) {
                                                                    this.v = fj6.L0(2131752551);
                                                                } else {
                                                                    this.v = fj6.L0(2131752558);
                                                                }
                                                            } else if (z20) {
                                                                this.v = fj6.L0(2131752552);
                                                            } else {
                                                                this.v = fj6.L0(2131752559);
                                                            }
                                                        } else if (!z19) {
                                                            boolean z21 = ggcVar.reason instanceof qlc;
                                                            boolean z22 = ggcVar.video;
                                                            if (z21) {
                                                                if (z22) {
                                                                    this.v = fj6.L0(2131752554);
                                                                } else {
                                                                    this.v = fj6.L0(2131752561);
                                                                }
                                                            } else if (z22) {
                                                                this.v = fj6.L0(2131752556);
                                                            } else {
                                                                this.v = fj6.L0(2131752563);
                                                            }
                                                        } else if (ggcVar.video) {
                                                            this.v = fj6.L0(2131752553);
                                                        } else {
                                                            this.v = fj6.L0(2131752560);
                                                        }
                                                        int i22 = ggcVar.duration;
                                                        if (i22 > 0) {
                                                            String o2 = fj6.o(i22);
                                                            String Z2 = fj6.Z(2131752550, this.v, o2);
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
                                                                spannableString5.setSpan(new s6f(Typeface.DEFAULT), indexOf5, length2, 0);
                                                                this.v = spannableString5;
                                                            }
                                                        }
                                                    } else if (aecVar6 instanceof cgc) {
                                                        q0(m2(abstractMap, sp6Var, D0()), false);
                                                    } else if (aecVar6 instanceof dgc) {
                                                        q0(m2(abstractMap, sp6Var, D0()), true);
                                                    } else {
                                                        boolean z23 = aecVar6 instanceof cec;
                                                        if (z23) {
                                                            cec cecVar = (cec) aecVar6;
                                                            String str16 = cecVar.domain;
                                                            qsb qsbVar = cecVar.app;
                                                            if (cecVar.from_request) {
                                                                this.v = fj6.L0(2131754679);
                                                            } else if (qsbVar != null) {
                                                                String str17 = qsbVar.title;
                                                                if (str17 == null) {
                                                                    str17 = str;
                                                                }
                                                                String L05 = fj6.L0(2131754680);
                                                                int indexOf6 = L05.indexOf("%1$s");
                                                                SpannableString spannableString6 = new SpannableString(String.format(L05, str17));
                                                                k2d m221 = m2(abstractMap, sp6Var, D0());
                                                                if (indexOf6 >= 0 && m221 != null && (p2 = faf.p(m221)) != null) {
                                                                    StringBuilder sb4 = new StringBuilder("https://");
                                                                    zt6.x(sb4, mk7.w1(i2).S2, "/", p2, "/");
                                                                    sb4.append(qsbVar.short_name);
                                                                    spannableString6.setSpan(new a7f(sb4.toString()), indexOf6, str17.length() + indexOf6, 33);
                                                                }
                                                                this.v = spannableString6;
                                                            } else {
                                                                if (str16 == null) {
                                                                    str16 = str;
                                                                }
                                                                String L06 = fj6.L0(2131754681);
                                                                int indexOf7 = L06.indexOf("%1$s");
                                                                SpannableString spannableString7 = new SpannableString(String.format(L06, str16));
                                                                if (indexOf7 >= 0 && !TextUtils.isEmpty(str16)) {
                                                                    spannableString7.setSpan(new a7f("http://".concat(str16)), indexOf7, str16.length() + indexOf7, 33);
                                                                }
                                                                this.v = spannableString7;
                                                            }
                                                        } else if ((aecVar6 instanceof TLRPC.TL_messageActionAttachMenuBotAllowed) || (z23 && ((cec) aecVar6).attach_menu)) {
                                                            this.v = fj6.L0(2131754682);
                                                        } else if (aecVar6 instanceof ngc) {
                                                            ngc ngcVar = (ngc) aecVar6;
                                                            StringBuilder sb5 = new StringBuilder();
                                                            int size3 = ngcVar.types.size();
                                                            for (int i23 = 0; i23 < size3; i23++) {
                                                                jqc jqcVar = ngcVar.types.get(i23);
                                                                if (sb5.length() > 0) {
                                                                    sb5.append(", ");
                                                                }
                                                                if (jqcVar == jqc.s) {
                                                                    sb5.append(fj6.L0(2131754669));
                                                                } else if (jqcVar == jqc.d) {
                                                                    sb5.append(fj6.L0(2131754675));
                                                                } else if (jqcVar == jqc.a) {
                                                                    sb5.append(fj6.L0(2131754678));
                                                                } else if (jqcVar == jqc.r) {
                                                                    sb5.append(fj6.L0(2131754674));
                                                                } else if (jqcVar == jqc.h) {
                                                                    sb5.append(fj6.L0(2131754671));
                                                                } else if (jqcVar == jqc.c) {
                                                                    sb5.append(fj6.L0(2131754676));
                                                                } else if (jqcVar == jqc.e) {
                                                                    sb5.append(fj6.L0(2131754673));
                                                                } else if (jqcVar == jqc.y) {
                                                                    sb5.append(fj6.L0(2131754666));
                                                                } else if (jqcVar == jqc.b) {
                                                                    sb5.append(fj6.L0(2131754677));
                                                                } else if (jqcVar == jqc.w) {
                                                                    sb5.append(fj6.L0(2131754668));
                                                                } else if (jqcVar == jqc.f) {
                                                                    sb5.append(fj6.L0(2131754672));
                                                                } else if (jqcVar == jqc.n) {
                                                                    sb5.append(fj6.L0(2131754670));
                                                                } else if (jqcVar == jqc.x) {
                                                                    sb5.append(fj6.L0(2131754667));
                                                                }
                                                            }
                                                            ukc ukcVar22 = this.k.peer_id;
                                                            this.v = fj6.Z(2131754665, faf.j(ukcVar22 != null ? m2(abstractMap, sp6Var, ukcVar22.user_id) : null), sb5.toString());
                                                        } else if (aecVar6 instanceof uhc) {
                                                            this.v = fj6.Z(2131754662, ((uhc) aecVar6).text);
                                                        } else if (aecVar6 instanceof ogc) {
                                                            czb czbVar = ((ogc) aecVar6).theme;
                                                            CharSequence f2 = hre.f(czbVar);
                                                            if (f2 != null && (czbVar instanceof ezb)) {
                                                                CharSequence spannableStringBuilder6 = new SpannableStringBuilder(f2);
                                                                hre.e(((ezb) czbVar).gift);
                                                                f2 = spannableStringBuilder6;
                                                            }
                                                            String j19 = faf.j(k2dVar);
                                                            boolean z24 = k2dVar == null && bxbVar10 != null;
                                                            if (z24) {
                                                                j19 = bxbVar10.title;
                                                            }
                                                            boolean D2 = faf.D(k2dVar);
                                                            if (TextUtils.isEmpty(f2)) {
                                                                this.v = D2 ? fj6.U(2131752124, new Object[0]) : fj6.U(z24 ? 2131752211 : 2131752125, j19, f2);
                                                            } else {
                                                                this.v = D2 ? fj6.U(2131752127, f2) : fj6.U(z24 ? 2131752212 : 2131752128, j19, f2);
                                                            }
                                                        } else if (aecVar6 instanceof uec) {
                                                            if (faf.D(k2dVar)) {
                                                                this.v = qe2.U(i2, this.k.peer_id.channel_id) ? fj6.L0(2131745702) : fj6.L0(2131745698);
                                                            } else {
                                                                this.v = T5(fj6.L0(2131743186), "un1", tLObject3);
                                                            }
                                                        } else if (aecVar6 instanceof yfc) {
                                                            yfc yfcVar = (yfc) aecVar6;
                                                            if (!qe2.T(bxbVar10) || bxbVar10 == null || !bxbVar10.broadcast) {
                                                                boolean c4 = c4();
                                                                long j20 = yfcVar.stars;
                                                                if (c4) {
                                                                    this.v = fj6.I((int) j20, "PaidMessagesPriceUpdatedOut");
                                                                } else {
                                                                    this.v = T5(fj6.I((int) j20, "PaidMessagesPriceUpdated"), "un1", tLObject3);
                                                                }
                                                            } else if ((yfcVar.flags & 1) != 0) {
                                                                long j21 = yfcVar.stars;
                                                                if (j21 > 0) {
                                                                    this.v = T5(fj6.I((int) j21, "PostSuggestionsPriceUpdated"), "un1", tLObject3);
                                                                } else {
                                                                    this.v = T5(fj6.L0(2131746621), "un1", tLObject3);
                                                                }
                                                            } else {
                                                                this.v = T5(fj6.L0(2131746622), "un1", tLObject3);
                                                            }
                                                        } else if (aecVar6 instanceof xfc) {
                                                            if (c4()) {
                                                                TLRPC.Message message13 = this.k;
                                                                ukc ukcVar23 = message13.saved_peer_id;
                                                                this.v = T5(fj6.L0(2131747718), "un1", ukcVar23 != null ? m2(abstractMap, sp6Var, gj3.n(ukcVar23)) : m2(abstractMap, sp6Var, gj3.n(message13.peer_id)));
                                                            } else {
                                                                this.v = T5(fj6.L0(2131747719), "un1", tLObject3);
                                                            }
                                                        } else if (aecVar6 instanceof agc) {
                                                            agc agcVar = (agc) aecVar6;
                                                            if (c4()) {
                                                                TLRPC.Message message14 = this.k;
                                                                ukc ukcVar24 = message14.saved_peer_id;
                                                                this.v = T5(fj6.I((int) agcVar.stars, "PaidMessagesRefundedOut"), "un1", ukcVar24 != null ? m2(abstractMap, sp6Var, gj3.n(ukcVar24)) : m2(abstractMap, sp6Var, gj3.n(message14.peer_id)));
                                                            } else {
                                                                this.v = T5(fj6.I((int) agcVar.stars, "PaidMessagesRefunded"), "un1", tLObject3);
                                                            }
                                                        } else if (aecVar6 instanceof phc) {
                                                            phc phcVar = (phc) aecVar6;
                                                            boolean isEmpty2 = phcVar.completed.isEmpty();
                                                            int intValue = !phcVar.completed.isEmpty() ? phcVar.completed.get(0).intValue() : !phcVar.incompleted.isEmpty() ? phcVar.incompleted.get(0).intValue() : 0;
                                                            dc7 dc7Var = this.C;
                                                            if (dc7Var != null && (s1(dc7Var.k) instanceof TLRPC.TL_messageMediaToDo)) {
                                                                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) s1(this.C.k);
                                                                for (int i24 = 0; i24 < tL_messageMediaToDo2.todo.list.size(); i24++) {
                                                                    gvcVar = tL_messageMediaToDo2.todo.list.get(i24);
                                                                    if (gvcVar.id == intValue) {
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            gvcVar = null;
                                                            if (gvcVar != null) {
                                                                yle.M();
                                                                Spannable h0 = h0(gvcVar);
                                                                if (c4()) {
                                                                    this.v = fj6.U(!isEmpty2 ? 2131743475 : 2131743471, h0);
                                                                } else {
                                                                    this.v = T5(fj6.U(!isEmpty2 ? 2131743476 : 2131743472, h0), "un1", tLObject3);
                                                                }
                                                            } else if (c4()) {
                                                                this.v = fj6.L0(!isEmpty2 ? 2131743474 : 2131743470);
                                                            } else {
                                                                this.v = T5(fj6.L0(!isEmpty2 ? 2131743473 : 2131743469), "un1", tLObject3);
                                                            }
                                                        } else if (aecVar6 instanceof ohc) {
                                                            ohc ohcVar = (ohc) aecVar6;
                                                            boolean c42 = c4();
                                                            ArrayList<gvc> arrayList7 = ohcVar.list;
                                                            if (c42) {
                                                                int size4 = arrayList7.size();
                                                                ArrayList<gvc> arrayList8 = ohcVar.list;
                                                                if (size4 == 1) {
                                                                    this.v = fj6.U(2131743511, h0(arrayList8.get(0)));
                                                                } else {
                                                                    int size5 = arrayList8.size();
                                                                    ArrayList<gvc> arrayList9 = ohcVar.list;
                                                                    if (size5 == 2) {
                                                                        this.v = fj6.U(2131743507, h0(arrayList9.get(0)), h0(ohcVar.list.get(1)));
                                                                    } else {
                                                                        int size6 = arrayList9.size();
                                                                        ArrayList<gvc> arrayList10 = ohcVar.list;
                                                                        if (size6 == 3) {
                                                                            this.v = fj6.U(2131743509, h0(arrayList10.get(0)), h0(ohcVar.list.get(1)), h0(ohcVar.list.get(2)));
                                                                        } else if (arrayList10.size() >= 4) {
                                                                            this.v = fj6.F("TodoAddedMoreTasksOut", ohcVar.list.size() - 3, h0(ohcVar.list.get(0)), h0(ohcVar.list.get(1)), h0(ohcVar.list.get(2)));
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                int size7 = arrayList7.size();
                                                                ArrayList<gvc> arrayList11 = ohcVar.list;
                                                                if (size7 == 1) {
                                                                    this.v = T5(fj6.U(2131743512, h0(arrayList11.get(0))), "un1", tLObject3);
                                                                } else {
                                                                    int size8 = arrayList11.size();
                                                                    ArrayList<gvc> arrayList12 = ohcVar.list;
                                                                    if (size8 == 2) {
                                                                        this.v = T5(fj6.U(2131743508, h0(arrayList12.get(0)), h0(ohcVar.list.get(1))), "un1", tLObject3);
                                                                    } else {
                                                                        int size9 = arrayList12.size();
                                                                        ArrayList<gvc> arrayList13 = ohcVar.list;
                                                                        if (size9 == 3) {
                                                                            this.v = T5(fj6.U(2131743510, h0(arrayList13.get(0)), h0(ohcVar.list.get(1)), h0(ohcVar.list.get(2))), "un1", tLObject3);
                                                                        } else if (arrayList13.size() >= 4) {
                                                                            this.v = T5(fj6.F("TodoAddedMoreTasks", ohcVar.list.size() - 3, h0(ohcVar.list.get(0)), h0(ohcVar.list.get(1)), h0(ohcVar.list.get(2))), "un1", tLObject3);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else if (aecVar6 instanceof lhc) {
                                                            String h4 = lt4.h(i2, gj3.n(message12.peer_id));
                                                            if (h4 == null) {
                                                                bxb x07 = x0(abstractMap2, sp6Var2, -gj3.n(this.k.peer_id));
                                                                if (x07 != null) {
                                                                    long j22 = x07.linked_monoforum_id;
                                                                    if (j22 != 0 && (x02 = x0(abstractMap2, sp6Var2, j22)) != null) {
                                                                        x07 = x02;
                                                                    }
                                                                }
                                                                h4 = gj3.G(null, null, x07);
                                                            }
                                                            this.v = t0(h4, gj3.l(m2(abstractMap, sp6Var, gj3.n(this.k.saved_peer_id))));
                                                        } else if (aecVar6 instanceof vgc) {
                                                            vgc vgcVar = (vgc) aecVar6;
                                                            this.v = d38.o(message12) ? d38.q(vgcVar) : d38.t(vgcVar);
                                                        } else {
                                                            boolean z25 = aecVar6 instanceof wgc;
                                                            vk vkVar2 = vk.a;
                                                            if (z25) {
                                                                wgc wgcVar = (wgc) aecVar6;
                                                                uk n8 = uk.n(wgcVar.price);
                                                                StringBuilder sb6 = new StringBuilder();
                                                                sb6.append(wgcVar.gift.title);
                                                                sb6.append(" #");
                                                                String m = zt6.m(wgcVar.gift.num, ',', sb6);
                                                                String t = gj3.t(m2(abstractMap, sp6Var, gj3.n(this.k.peer_id)));
                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                                                spannableStringBuilder7.append((CharSequence) nm.X2(fj6.Z(n8.a == vkVar2 ? b4() ? 2131749569 : 2131749572 : b4() ? 2131749563 : 2131749566, t, n8.d(), m)));
                                                                this.v = spannableStringBuilder7;
                                                            } else if (aecVar6 instanceof eec) {
                                                                eec eecVar = (eec) aecVar6;
                                                                long n9 = gj3.n(message12.peer_id);
                                                                long n10 = gj3.n(this.k.from_id);
                                                                boolean z26 = n9 < 0 && qe2.V(x0(abstractMap2, sp6Var2, -n9));
                                                                boolean z27 = n9 > 0;
                                                                String t2 = gj3.t(x0(abstractMap2, sp6Var2, eecVar.community_id));
                                                                String t3 = n10 > 0 ? gj3.t(m2(abstractMap, sp6Var, n10)) : gj3.t(x0(abstractMap2, sp6Var2, -n10));
                                                                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                                spannableStringBuilder8.append((CharSequence) dr2.a(this, t2, t3, z26, z27));
                                                                this.v = spannableStringBuilder8;
                                                            } else if (aecVar6 instanceof xgc) {
                                                                xgc xgcVar = (xgc) aecVar6;
                                                                uk n11 = uk.n(xgcVar.price);
                                                                StringBuilder sb7 = new StringBuilder();
                                                                sb7.append(xgcVar.gift.title);
                                                                sb7.append(" #");
                                                                String m3 = zt6.m(xgcVar.gift.num, ',', sb7);
                                                                String t4 = gj3.t(m2(abstractMap, sp6Var, gj3.n(this.k.peer_id)));
                                                                String d = n11.d();
                                                                boolean z28 = xgcVar.expired;
                                                                vk vkVar3 = n11.a;
                                                                this.v = nm.X2(fj6.Z(z28 ? vkVar3 == vkVar2 ? b4() ? 2131749570 : 2131749571 : b4() ? 2131749564 : 2131749565 : vkVar3 == vkVar2 ? b4() ? 2131749567 : 2131749568 : b4() ? 2131749561 : 2131749562, t4, d, m3));
                                                            } else if (aecVar6 instanceof igc) {
                                                                igc igcVar = (igc) aecVar6;
                                                                if (b4()) {
                                                                    this.v = fj6.U(2131746710, i0(igcVar.answer.text, c4()));
                                                                } else {
                                                                    this.v = fj6.U(2131746711, gj3.t(m2(abstractMap, sp6Var, gj3.n(this.k.from_id))), i0(igcVar.answer.text, c4()));
                                                                }
                                                            } else if (aecVar6 instanceof jgc) {
                                                                jgc jgcVar = (jgc) aecVar6;
                                                                if (b4()) {
                                                                    this.v = fj6.U(2131746693, i0(jgcVar.answer.text, c4()));
                                                                } else {
                                                                    this.v = fj6.U(2131746694, gj3.t(m2(abstractMap, sp6Var, gj3.n(this.k.from_id))), i0(jgcVar.answer.text, c4()));
                                                                }
                                                            } else if (aecVar6 instanceof wfc) {
                                                                wfc wfcVar = (wfc) aecVar6;
                                                                boolean z29 = wfcVar.new_value;
                                                                if (z29 == wfcVar.prev_value) {
                                                                    this.v = fj6.L0(z29 ? 2131751349 : 2131751348);
                                                                } else if (b4()) {
                                                                    this.v = fj6.L0(wfcVar.new_value ? 2131751347 : 2131751071);
                                                                } else {
                                                                    this.v = fj6.Z(wfcVar.new_value ? 2131751350 : 2131751072, gj3.t(m2(abstractMap, sp6Var, gj3.n(this.k.peer_id))));
                                                                }
                                                            } else if (aecVar6 instanceof vfc) {
                                                                String t5 = gj3.t(m2(abstractMap, sp6Var, gj3.n(message12.peer_id)));
                                                                if (((vfc) aecVar6).new_value) {
                                                                    this.v = b4() ? fj6.L0(2131744904) : nm.X2(fj6.Z(2131744905, t5));
                                                                } else {
                                                                    this.v = b4() ? fj6.L0(2131744893) : nm.X2(fj6.Z(2131744894, t5));
                                                                }
                                                            } else if (aecVar6 instanceof mfc) {
                                                                mfc mfcVar = (mfc) aecVar6;
                                                                k2d m222 = m2(abstractMap, sp6Var, gj3.n(message12.peer_id));
                                                                if (b4()) {
                                                                    this.v = T5(nm.X2(fj6.Z(2131742618, c.x(mfcVar.amount))), "un1", m222);
                                                                } else if (!faf.C(gj3.n(this.k.peer_id)) || TextUtils.isEmpty(mfcVar.onramp_provider_name)) {
                                                                    boolean C = faf.C(gj3.n(this.k.peer_id));
                                                                    long j23 = mfcVar.amount;
                                                                    if (C) {
                                                                        this.v = nm.X2(fj6.Z(2131742619, c.x(j23)));
                                                                    } else {
                                                                        this.v = T5(nm.X2(fj6.Z(2131742621, c.x(j23))), "un1", tLObject3);
                                                                    }
                                                                } else {
                                                                    this.v = nm.X2(fj6.Z(2131742620, c.x(mfcVar.amount), q63.d(mfcVar.onramp_provider_name, Locale.getDefault())));
                                                                }
                                                                if (b4()) {
                                                                    this.w = nm.X2(fj6.Z(2131742617, c.x(mfcVar.amount)));
                                                                } else if (!faf.C(gj3.n(this.k.peer_id)) || TextUtils.isEmpty(mfcVar.onramp_provider_name)) {
                                                                    boolean C2 = faf.C(gj3.n(this.k.peer_id));
                                                                    long j24 = mfcVar.amount;
                                                                    if (C2) {
                                                                        this.w = nm.X2(fj6.Z(2131742619, c.x(j24)));
                                                                    } else {
                                                                        this.w = nm.X2(fj6.Z(2131742621, c.x(j24)).replace("un1", str).trim());
                                                                    }
                                                                } else {
                                                                    this.w = nm.X2(fj6.Z(2131742620, c.x(mfcVar.amount), q63.d(mfcVar.onramp_provider_name, Locale.getDefault())));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (aecVar6.ttl != 0) {
                                                if (b4()) {
                                                    this.v = fj6.Z(2131748191, fj6.c0(this.k.action.ttl));
                                                } else {
                                                    this.v = fj6.Z(2131748192, faf.j(k2dVar), fj6.c0(this.k.action.ttl));
                                                }
                                            } else if (b4()) {
                                                this.v = fj6.L0(2131748189);
                                            } else {
                                                this.v = fj6.Z(2131748190, faf.j(k2dVar));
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
                this.X2 = null;
                this.t3 = null;
                this.u3 = null;
            }
            k2dVar = null;
        }
        x0 = null;
        if (k2dVar == null) {
        }
        this.t2 = false;
        this.h1 = false;
        TLRPC.Message message15 = this.k;
        z = message15 instanceof TLRPC.TL_messageService;
        int i25 = this.K1;
        if (z) {
        }
        if (this.v == null) {
        }
        this.X2 = null;
        this.t3 = null;
        this.u3 = null;
    }

    public boolean s(bxb bxbVar, boolean z) {
        TLRPC.Message message;
        boolean K4 = K4();
        int i = this.K1;
        if (K4 && (message = this.k) != null && message.dialog_id == t9f.h(i).e()) {
            return true;
        }
        return (this.T == 0 && this.R0 == null && r(i, z, this.k, bxbVar)) || q3(this.k);
    }

    public final void s0(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        qoc qocVar;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        boolean B2 = B2();
        TLRPC.Message message = this.k;
        if (B2) {
            yhc yhcVar = (yhc) message.media.extended_media.get(0);
            if (z) {
                s6(this.p0, Collections.singletonList(yhcVar.thumb));
            } else {
                this.p0 = new ArrayList(Collections.singletonList(yhcVar.thumb));
            }
            this.n0 = this.k;
            if (this.I1 == null) {
                R();
                return;
            }
            return;
        }
        if (message instanceof TLRPC.TL_messageService) {
            aec aecVar = message.action;
            if (aecVar instanceof qec) {
                TLRPC.Photo photo = aecVar.photo;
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
            if (TextUtils.isEmpty(this.u) && k3(this.n)) {
                if (!z || (arrayList = this.p0) == null) {
                    ArrayList arrayList13 = new ArrayList();
                    this.p0 = arrayList13;
                    arrayList13.addAll(this.n.thumbs);
                } else if (!arrayList.isEmpty()) {
                    s6(this.p0, this.n.thumbs);
                }
                this.n0 = this.n;
                return;
            }
            return;
        }
        if (s1(message) == null || (s1(this.k) instanceof TLRPC.TL_messageMediaEmpty)) {
            TLRPC.Message message2 = this.k;
            if (message2 != null && (qocVar = message2.rich_message) != null) {
                TLRPC.Document b0 = b0(qocVar, TL_iv.pageBlockGroup.unwrap(qocVar.blocks));
                qoc qocVar2 = this.k.rich_message;
                TLRPC.Photo X = qocVar2 != null ? X(qocVar2, TL_iv.pageBlockGroup.unwrap(qocVar2.blocks)) : null;
                if (b0 != null) {
                    if (k3(b0)) {
                        if (z) {
                            ArrayList arrayList14 = this.p0;
                            if (arrayList14 != null && !arrayList14.isEmpty()) {
                                s6(this.p0, b0.thumbs);
                            }
                        } else {
                            ArrayList arrayList15 = new ArrayList();
                            this.p0 = arrayList15;
                            arrayList15.addAll(b0.thumbs);
                        }
                        this.n0 = b0;
                        return;
                    }
                    return;
                }
                if (X != null) {
                    if (!z || (arrayList4 = this.p0) == null) {
                        this.p0 = new ArrayList(X.sizes);
                    } else if (!arrayList4.isEmpty()) {
                        s6(this.p0, X.sizes);
                    }
                    this.n0 = X;
                    if (this.I1 == null) {
                        R();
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
                        s6(this.p0, this.V0.sizes);
                    }
                    this.n0 = this.V0;
                    if (this.I1 == null) {
                        R();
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
                    s6(this.p0, photo2.sizes);
                }
                this.n0 = photo2;
                return;
            }
            if (document == null || !k3(document)) {
                return;
            }
            if (z) {
                ArrayList arrayList16 = this.p0;
                if (arrayList16 != null && !arrayList16.isEmpty()) {
                    s6(this.p0, document.thumbs);
                }
            } else {
                ArrayList arrayList17 = new ArrayList();
                this.p0 = arrayList17;
                arrayList17.addAll(document.thumbs);
            }
            this.n0 = document;
            return;
        }
        boolean z2 = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message3 = this.k;
        if (z2) {
            TLRPC.Photo photo3 = s1(message3).photo;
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
            this.n0 = s1(this.k).photo;
            return;
        }
        boolean z4 = s1(message3) instanceof TLRPC.TL_messageMediaDocument;
        TLRPC.Message message4 = this.k;
        if (z4) {
            TLRPC.Photo photo4 = ((TLRPC.TL_messageMediaDocument) s1(message4)).video_cover;
            if (photo4 == null) {
                TLRPC.Document L0 = L0();
                if (k3(L0)) {
                    if (!z || (arrayList8 = this.p0) == null) {
                        ArrayList arrayList19 = new ArrayList();
                        this.p0 = arrayList19;
                        arrayList19.addAll(L0.thumbs);
                    } else if (!arrayList8.isEmpty()) {
                        s6(this.p0, L0.thumbs);
                    }
                    this.n0 = L0;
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
        boolean z5 = s1(message4) instanceof TLRPC.TL_messageMediaGame;
        TLRPC.Message message5 = this.k;
        if (!z5) {
            if (s1(message5) instanceof TLRPC.TL_messageMediaWebPage) {
                TLRPC.Photo photo5 = s1(this.k).webpage.photo;
                TLRPC.Document document2 = s1(this.k).webpage.document;
                if (photo5 != null) {
                    if (!z || (arrayList5 = this.p0) == null) {
                        this.p0 = new ArrayList(photo5.sizes);
                    } else if (!arrayList5.isEmpty()) {
                        s6(this.p0, photo5.sizes);
                    }
                    this.n0 = photo5;
                    return;
                }
                if (document2 == null || !k3(document2)) {
                    return;
                }
                if (z) {
                    ArrayList arrayList21 = this.p0;
                    if (arrayList21 != null && !arrayList21.isEmpty()) {
                        s6(this.p0, document2.thumbs);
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
        TLRPC.Document document3 = s1(message5).game.document;
        if (document3 != null && k3(document3)) {
            if (z) {
                ArrayList arrayList23 = this.p0;
                if (arrayList23 != null && !arrayList23.isEmpty()) {
                    s6(this.p0, document3.thumbs);
                }
            } else {
                ArrayList arrayList24 = new ArrayList();
                this.p0 = arrayList24;
                arrayList24.addAll(document3.thumbs);
            }
            this.n0 = document3;
        }
        TLRPC.Photo photo6 = s1(this.k).game.photo;
        if (photo6 != null) {
            if (!z || (arrayList7 = this.q0) == null) {
                this.q0 = new ArrayList(photo6.sizes);
            } else if (!arrayList7.isEmpty()) {
                s6(this.q0, photo6.sizes);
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

    public final CharSequence s2() {
        String str;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message = this.k;
        if (message == null || (str = message.voiceTranscription) == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            String str2 = (!this.M2 || (tL_textWithEntities = this.k.translatedVoiceTranscription) == null) ? this.k.voiceTranscription : tL_textWithEntities.text;
            return !TextUtils.isEmpty(str2) ? oz3.m(str2, yle.i2.getFontMetricsInt(), false, null, 0) : str2;
        }
        SpannableString spannableString = new SpannableString(fj6.M0(2131747664, null));
        spannableString.setSpan(new zv4((byte) 2), 0, spannableString.length(), 33);
        return spannableString;
    }

    public final boolean s4() {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        dc7 dc7Var = this.C;
        return ((dc7Var != null && (dc7Var.k instanceof TLRPC.TL_messageEmpty)) || (messageReplyHeader = (message = this.k).reply_to) == null || messageReplyHeader.story_id == 0 || (message.flags & 8) == 0) ? false : true;
    }

    public final boolean s5() {
        return (s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && s1(this.k).webpage != null && !TextUtils.isEmpty(s1(this.k).webpage.embed_url) && "YouTube".equals(s1(this.k).webpage.site_name);
    }

    public final boolean t() {
        if (!y4() && !s3(this.k)) {
            if (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) {
                return true;
            }
            if (s1(this.k) instanceof TLRPC.TL_messageMediaDocument) {
                return (f5(this.k) || G4() || V2() || u4()) ? false : true;
            }
            if (T3()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SpannableStringBuilder t0(String str, String str2) {
        lhc lhcVar;
        boolean z;
        boolean z2;
        TLRPC.Message message;
        TLRPC.Message message2 = this.k;
        if (message2 != null) {
            aec aecVar = message2.action;
            if (aecVar instanceof lhc) {
                lhcVar = (lhc) aecVar;
                if (lhcVar != null) {
                    return null;
                }
                uk m = uk.m(lhcVar.price);
                long n = gj3.n(this.k.peer_id);
                int i = this.K1;
                boolean z4 = qe2.z(i, 24, n);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                boolean z5 = false;
                if (lhcVar.balance_too_low) {
                    zt6.v(null, null, 2131743782, new Object[]{str2}, spannableStringBuilder);
                    return spannableStringBuilder;
                }
                byte b = 2;
                if (lhcVar.rejected) {
                    dc7 dc7Var = this.C;
                    if (dc7Var == null || (message = dc7Var.k) == null) {
                        z = false;
                        z2 = true;
                    } else {
                        long n2 = gj3.n(message.from_id);
                        z2 = n2 == gj3.n(this.C.k.saved_peer_id);
                        z = n2 == t9f.h(i).e();
                    }
                    zt6.v(null, null, TextUtils.isEmpty(lhcVar.reject_comment) ? z ? 2131743784 : 2131743786 : z ? 2131743783 : 2131743785, new Object[]{z2 ? str : str2}, spannableStringBuilder);
                    if (!TextUtils.isEmpty(lhcVar.reject_comment)) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.8f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        int length = spannableStringBuilder.length();
                        spannableStringBuilder.append('\"');
                        spannableStringBuilder.append((CharSequence) lhcVar.reject_comment);
                        spannableStringBuilder.append('\"');
                        spannableStringBuilder.setSpan(new yl(b, ex7.t3, z5), length, spannableStringBuilder.length(), 33);
                        return spannableStringBuilder;
                    }
                } else {
                    int g = (int) mk7.w1(i).r4.h.g(TimeUnit.HOURS);
                    int i2 = lhcVar.schedule_date;
                    if (i2 > 0) {
                        zt6.v(null, null, lhcVar.schedule_date > ConnectionsManager.getInstance(i).getCurrentTime() ? z4 ? 2131743780 : 2131743772 : z4 ? 2131743779 : 2131743771, new Object[]{str, fj6.x(i2, true)}, spannableStringBuilder);
                    } else {
                        zt6.v(null, null, z4 ? 2131743778 : 2131743770, new Object[]{str}, spannableStringBuilder);
                    }
                    if (m != null) {
                        vk vkVar = m.a;
                        if (!m.l()) {
                            vk vkVar2 = vk.b;
                            boolean z6 = vkVar == vkVar2;
                            String a0 = z4 ? fj6.a0(null, null, 2131743777, str2, m.b()) : fj6.a0(null, null, 2131743769, m.b());
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) l9b.d1(nm.X2(a0), vkVar == vkVar2));
                            int i3 = z6 ? z4 ? 2131743775 : 2131743767 : z4 ? 2131743776 : 2131743768;
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            zt6.v(null, null, i3, new Object[]{str, Integer.valueOf(g)}, spannableStringBuilder);
                            int i4 = z6 ? z4 ? 2131743773 : 2131743765 : z4 ? 2131743774 : 2131743766;
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            zt6.v(null, null, i4, new Object[]{str, Integer.valueOf(g)}, spannableStringBuilder);
                        }
                    }
                }
                return spannableStringBuilder;
            }
        }
        lhcVar = null;
        if (lhcVar != null) {
        }
    }

    public final int t1() {
        boolean z = this.y0;
        return this.z0 ? (z ? 1 : 0) | 2 : z ? 1 : 0;
    }

    public final boolean t4() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        return u4() && (message = this.k) != null && (messageMedia = message.media) != null && messageMedia.ttl_seconds == Integer.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b9, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.TLRPC.TL_messageMediaContact) == false) goto L175;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(bxb bxbVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        if (s3(this.k)) {
            return false;
        }
        TLRPC.Message message = this.k;
        boolean z = this.r1;
        int i = this.K1;
        if (z && message.date < ConnectionsManager.getInstance(i).getCurrentTime() - 60) {
            return false;
        }
        if ((bxbVar != null && ((bxbVar.left || bxbVar.kicked) && (!bxbVar.megagroup || !bxbVar.has_link))) || message == null || message.peer_id == null) {
            return false;
        }
        aec aecVar = message.action;
        if ((aecVar != null && !(aecVar instanceof bfc)) || z3(message) || message.via_bot_id != 0 || message.id < 0) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(message);
        if ((s1 != null && message.rich_message == null && (v4(s1.document) || H4(s1.document) || W2(s1.document, true) || (s1(message) instanceof TLRPC.TL_messageMediaGeo) || (s1(message) instanceof TLRPC.TL_messageMediaGeoLive) || (s1(message) instanceof TLRPC.TL_messageMediaVenue))) || message.paid_suggested_post_stars || message.paid_suggested_post_ton) {
            return false;
        }
        ukc ukcVar = message.from_id;
        if (ukcVar instanceof llc) {
            long j = ukcVar.user_id;
            if (j == message.peer_id.user_id) {
                if (j == t9f.h(i).e()) {
                    if (!(s1(message) instanceof TLRPC.TL_messageMediaGeoLive)) {
                    }
                }
            }
        }
        if (bxbVar == null && message.peer_id.channel_id != 0 && (bxbVar = mk7.w1(i).O0(Long.valueOf(message.peer_id.channel_id))) == null) {
            return false;
        }
        if (s1 != null && message.rich_message == null && !(s1 instanceof TLRPC.TL_messageMediaEmpty) && !(s1 instanceof TLRPC.TL_messageMediaPhoto) && !(s1 instanceof TLRPC.TL_messageMediaDocument) && !(s1 instanceof TLRPC.TL_messageMediaWebPage) && !(s1 instanceof TLRPC.TL_messageMediaPaidMedia) && !(s1 instanceof TLRPC.TL_messageMediaToDo)) {
            return false;
        }
        if ((!qe2.T(bxbVar) || bxbVar.megagroup || (!bxbVar.creator && ((tL_chatAdminRights2 = bxbVar.admin_rights) == null || !tL_chatAdminRights2.edit_messages))) && (!message.out || bxbVar == null || !bxbVar.megagroup || (!bxbVar.creator && (((tL_chatAdminRights = bxbVar.admin_rights) == null || !tL_chatAdminRights.pin_messages) && ((tL_chatBannedRights = bxbVar.default_banned_rights) == null || tL_chatBannedRights.pin_messages))))) {
            if (!z && Math.abs(message.date - ConnectionsManager.getInstance(i).getCurrentTime()) > mk7.w1(i).W2) {
                return false;
            }
            if (message.peer_id.channel_id == 0) {
                if (!message.out) {
                    ukc ukcVar2 = message.from_id;
                    if (!(ukcVar2 instanceof llc) || ukcVar2.user_id != t9f.h(i).e()) {
                        return false;
                    }
                }
                if (message.rich_message == null && !(s1 instanceof TLRPC.TL_messageMediaPhoto) && ((!(s1 instanceof TLRPC.TL_messageMediaDocument) || J4(message) || X2(message)) && !(s1 instanceof TLRPC.TL_messageMediaEmpty) && !(s1 instanceof TLRPC.TL_messageMediaWebPage) && !(s1 instanceof TLRPC.TL_messageMediaPaidMedia) && !(s1 instanceof TLRPC.TL_messageMediaToDo) && s1 != null)) {
                    return false;
                }
            } else {
                if (bxbVar == null || !bxbVar.megagroup || !message.out) {
                    if (bxbVar == null || bxbVar.megagroup) {
                        return false;
                    }
                    if (!bxbVar.creator) {
                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = bxbVar.admin_rights;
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
                if (message.rich_message == null && !(s1 instanceof TLRPC.TL_messageMediaPhoto) && ((!(s1 instanceof TLRPC.TL_messageMediaDocument) || J4(message) || X2(message)) && !(s1 instanceof TLRPC.TL_messageMediaEmpty) && !(s1 instanceof TLRPC.TL_messageMediaWebPage) && !(s1 instanceof TLRPC.TL_messageMediaPaidMedia) && !(s1 instanceof TLRPC.TL_messageMediaToDo) && s1 != null)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean u3() {
        int i = this.D;
        return (i == 23 || i == 24) && (this.k.media.storyItem instanceof TL_stories.TL_storyItemDeleted);
    }

    public final boolean u4() {
        byte b = this.S;
        if (b == 0) {
            b = (this.D == 5 || w4(this.k)) ? (byte) 1 : (byte) 2;
            this.S = b;
        }
        return b == 1;
    }

    public final void u5() {
        if (this.n != null || this.o == null || this.t) {
            return;
        }
        this.t = true;
        cn.g(this.K1).b(this.o.longValue(), new tb7(this, (byte) 0));
    }

    public final void u6(boolean z) {
        ArrayList arrayList = this.n3;
        if (arrayList == null) {
            this.r3 = null;
            P2(z);
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((vff) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((xff) obj2).e(z);
            }
        }
        this.p3 = yff.a0(this.n3);
        this.q3 = yff.b0(this.n3);
        this.r3 = yff.O(this.n3);
    }

    public final boolean v(bxb bxbVar) {
        TLRPC.Message message = this.k;
        if (message.video_processing_pending) {
            return false;
        }
        if (bxbVar == null && message.peer_id.channel_id != 0 && (bxbVar = mk7.w1(this.K1).O0(Long.valueOf(message.peer_id.channel_id))) == null) {
            return false;
        }
        if (!qe2.T(bxbVar) || bxbVar.megagroup || bxbVar.creator) {
            return true;
        }
        TLRPC.TL_chatAdminRights tL_chatAdminRights = bxbVar.admin_rights;
        if (tL_chatAdminRights != null) {
            return tL_chatAdminRights.edit_messages || message.out;
        }
        return false;
    }

    public final String v0(boolean z) {
        return u0(L0(), z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x01ab, code lost:
    
        if (r0 != null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01af, code lost:
    
        if (r10.ttl_seconds == 0) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x011e, code lost:
    
        if (Y4(r6.document) != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012d, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x012b, code lost:
    
        if ((((yhc) r7).flags & 4) != 0) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence v1(TLRPC.MessageMedia messageMedia) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String p;
        String str = null;
        if (messageMedia instanceof TLRPC.TL_messageMediaGiveaway) {
            return fj6.M0(2131753447, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults) {
            return fj6.M0(2131753347, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
            if (!messageMedia.via_mention) {
                return fj6.M0(2131750461, null);
            }
            int i = this.K1;
            k2d b2 = mk7.w1(i).b2(Long.valueOf(messageMedia.user_id));
            if (b2 != null && (p = faf.p(b2)) != null) {
                StringBuilder sb = new StringBuilder();
                zt6.x(sb, mk7.w1(i).S2, "/", p, "/s/");
                sb.append(messageMedia.id);
                str = sb.toString();
            }
            if (str == null) {
                return "";
            }
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new b7f("https://".concat(str), new oke()), 0, spannableString.length(), 33);
            return spannableString;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaDice) {
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) messageMedia;
            return TextUtils.isEmpty(tL_messageMediaDice.emoticon) ? "🎲" : tL_messageMediaDice.emoticon.replace("️", "");
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
            return ((TLRPC.TL_messageMediaPoll) messageMedia).poll.quiz ? fj6.M0(2131745976, null) : fj6.M0(2131746716, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            hvc hvcVar = tL_messageMediaToDo.todo;
            return (hvcVar == null || (tL_textWithEntities = hvcVar.title) == null || tL_textWithEntities.text.isEmpty()) ? fj6.M0(2131748070, null) : fj6.V(null, null, 2131748068, i0(tL_messageMediaToDo.todo.title, c4()));
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
            int size = tL_messageMediaPaidMedia.extended_media.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                whc whcVar = tL_messageMediaPaidMedia.extended_media.get(i2);
                if (whcVar instanceof xhc) {
                    TLRPC.MessageMedia messageMedia2 = ((xhc) whcVar).media;
                    if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    }
                    z = false;
                } else if (whcVar instanceof yhc) {
                }
                if (z) {
                    break;
                }
            }
            return l9b.b1(fj6.a0(null, null, 2131753902, size == 1 ? fj6.M0(z ? 2131753886 : 2131753901, null) : fj6.G(size, z ? "Media" : "Photos", new Object[0])));
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            return (messageMedia.ttl_seconds == 0 || (this.k instanceof TLRPC.TL_message_secret)) ? h1() != 0 ? fj6.M0(2131754258, null) : R3() ? fj6.M0(2131753915, null) : fj6.M0(2131753901, null) : fj6.M0(2131753930, null);
        }
        if (messageMedia != null) {
            if (!Y4(messageMedia.document)) {
                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.Document document = messageMedia.document;
                    if (!(document instanceof TLRPC.TL_documentEmpty)) {
                    }
                }
            }
            return (messageMedia.ttl_seconds == 0 || (this.k instanceof TLRPC.TL_message_secret)) ? fj6.M0(2131753886, null) : messageMedia.voice ? fj6.M0(2131753882, null) : messageMedia.round ? fj6.M0(2131753893, null) : fj6.M0(2131753929, null);
        }
        if (messageMedia != null) {
            if (e5(messageMedia.document)) {
                return fj6.M0(2131753935, null);
            }
            if (v4(messageMedia.document)) {
                return fj6.M0(2131753894, null);
            }
        }
        if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
            return fj6.M0(2131753914, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaGeoLive) {
            return fj6.M0(2131753919, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaContact) {
            return fj6.M0(2131753932, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            return this.k.message;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
            return messageMedia.description;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaUnsupported) {
            return fj6.M0(2131743244, null);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaWidget) {
            return TextUtils.isEmpty(this.k.message) ? fj6.M0(2131753879, null) : this.k.message;
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
            return null;
        }
        if (H4(messageMedia.document) || W2(messageMedia.document, true)) {
            String c2 = c2();
            return (c2 == null || c2.length() <= 0) ? fj6.M0(2131753889, null) : zt6.o(c2, " ", fj6.M0(2131753889, null));
        }
        if (W3()) {
            return fj6.M0(2131753905, null);
        }
        if (H3(this.k)) {
            return fj6.M0(2131753924, null);
        }
        String D = pg4.D(messageMedia.document);
        return !TextUtils.isEmpty(D) ? D : fj6.M0(2131753928, null);
    }

    public final ArrayList v2() {
        d5d d5dVar;
        xjc xjcVar;
        ArrayList arrayList = new ArrayList();
        if (s1(this.k) != null && s1(this.k).webpage != null && (xjcVar = (d5dVar = s1(this.k).webpage).cached_page) != null) {
            ArrayList<TL_iv.PageBlock> arrayList2 = xjcVar.blocks;
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_iv.PageBlock pageBlock = arrayList2.get(i);
                if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                    for (int i2 = 0; i2 < pageblockslideshow.items.size(); i2++) {
                        arrayList.add(w1(d5dVar, pageblockslideshow.items.get(i2)));
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                    for (int i3 = 0; i3 < pageblockcollage.items.size(); i3++) {
                        arrayList.add(w1(d5dVar, pageblockcollage.items.get(i3)));
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean v3() {
        if (j1() < 0 || E4()) {
            return false;
        }
        int i = this.D;
        return i == 0 || i == 2 || i == 1 || i == 3 || i == 8 || i == 9;
    }

    public final boolean w() {
        int i;
        return (o4(this.k) || (i = this.D) == 30 || i == 31 || i == 32 || i == 33 || i == 35 || i == 37 || (this.k instanceof TLRPC.TL_message_secret) || C5() || Q3() || this.D == 16 || E4() || this.k.noforwards) ? false : true;
    }

    public final dc7 w1(d5d d5dVar, TL_iv.PageBlock pageBlock) {
        TLRPC.TL_message tL_message = null;
        r2 = null;
        TLRPC.Photo photo = null;
        if (!(pageBlock instanceof TL_iv.pageBlockPhoto)) {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                if (O0(d5dVar, pageblockvideo.video_id) != d5dVar.document) {
                    tL_message = new TLRPC.TL_message();
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.document = O0(d5dVar, pageblockvideo.video_id);
                }
                return this;
            }
            tL_message.message = "";
            tL_message.realId = j1();
            tL_message.id = Utilities.b.nextInt();
            TLRPC.Message message = this.k;
            tL_message.date = message.date;
            tL_message.peer_id = message.peer_id;
            tL_message.out = message.out;
            tL_message.from_id = message.from_id;
            return new dc7(this.K1, tL_message, false, true);
        }
        long j = ((TL_iv.pageBlockPhoto) pageBlock).photo_id;
        if (d5dVar.cached_page != null) {
            TLRPC.Photo photo2 = d5dVar.photo;
            if (photo2 == null || photo2.id != j) {
                int i = 0;
                while (true) {
                    if (i >= d5dVar.cached_page.photos.size()) {
                        break;
                    }
                    TLRPC.Photo photo3 = d5dVar.cached_page.photos.get(i);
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
        if (photo != d5dVar.photo) {
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
            tL_message2.media = tL_messageMediaPhoto;
            tL_messageMediaPhoto.photo = photo;
            tL_message = tL_message2;
            tL_message.message = "";
            tL_message.realId = j1();
            tL_message.id = Utilities.b.nextInt();
            TLRPC.Message message2 = this.k;
            tL_message.date = message2.date;
            tL_message.peer_id = message2.peer_id;
            tL_message.out = message2.out;
            tL_message.from_id = message2.from_id;
            return new dc7(this.K1, tL_message, false, true);
        }
        return this;
    }

    public final boolean w3() {
        return this.a != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e5, code lost:
    
        if (r4.translatedRichMessage == null) goto L102;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w6(boolean z) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        dc7 dc7Var = this.C;
        boolean z2 = (dc7Var == null || dc7Var == this || !dc7Var.w6(z)) ? false : true;
        x3f x3fVar = mk7.w1(this.K1).o4;
        TLRPC.Message message = this.k;
        TLRPC.TL_textWithEntities tL_textWithEntities2 = message != null ? message.voiceTranscriptionOpen ? message.translatedVoiceTranscription : message.translatedText : null;
        TLRPC.TL_textWithEntities tL_textWithEntities3 = (message == null || !message.summarizedOpen) ? null : message.summaryText;
        TLRPC.TL_textWithEntities tL_textWithEntities4 = (message == null || !message.summarizedOpen) ? null : message.translatedSummaryText;
        if (tL_textWithEntities4 == null || message == null || !message.summarizedOpen || !x3f.B(this) || !x3f.C(this) || !x3fVar.F(E0(this.k)) || x3fVar.D(E0(this.k)) || !TextUtils.equals(x3fVar.o(E0(this.k)), this.k.translatedSummaryLanguage)) {
            TLRPC.Message message2 = this.k;
            if (message2 == null || !message2.summarizedOpen || !x3f.B(this) || tL_textWithEntities3 == null) {
                if (this.k != null && x3f.C(this) && x3fVar.F(E0(this.k)) && !x3fVar.D(E0(this.k))) {
                    if (tL_textWithEntities2 == null) {
                        TLRPC.Message message3 = this.k;
                        if (message3.translatedPoll == null) {
                        }
                    }
                    if (TextUtils.equals(x3fVar.o(E0(this.k)), this.k.translatedToLanguage)) {
                        TLRPC.Message message4 = this.k;
                        TLRPC.TL_textWithEntities tL_textWithEntities5 = message4.translatedText;
                        if (tL_textWithEntities5 != null) {
                            synchronized (x3fVar.w) {
                                q3f q3fVar = (q3f) x3fVar.w.get(E0(message4) + "_" + message4.id);
                                tL_textWithEntities = q3fVar == null ? null : q3fVar.d;
                            }
                            if (tL_textWithEntities5 == tL_textWithEntities) {
                                Log.d("NEWSTR", "show " + E0(this.k) + "_" + j1() + " translated=" + this.M2 + " type=" + this.D + " obj=" + System.identityHashCode(this));
                            }
                        }
                        if (!this.M2 || this.N2 || this.O2 != tL_textWithEntities2) {
                            this.M2 = true;
                            this.N2 = false;
                            this.O2 = tL_textWithEntities2;
                            if (this.D == 36) {
                                o0(null);
                                return true;
                            }
                            if (tL_textWithEntities2 != null) {
                                k(tL_textWithEntities2.text);
                                l0();
                            }
                            return true;
                        }
                    }
                }
                TLRPC.Message message5 = this.k;
                if (message5 != null && (z || this.M2 || this.N2)) {
                    this.M2 = false;
                    this.N2 = false;
                    this.O2 = null;
                    if (this.D == 36) {
                        o0(null);
                        return true;
                    }
                    k(message5.message);
                    l0();
                    return true;
                }
            } else if (!this.N2 || this.M2) {
                this.N2 = true;
                this.M2 = false;
                k(tL_textWithEntities3.text);
                l0();
                return true;
            }
        } else if (!this.N2 || !this.M2) {
            this.N2 = true;
            this.M2 = true;
            k(tL_textWithEntities4.text);
            l0();
            return true;
        }
        return z2;
    }

    public final boolean x() {
        return y(I0());
    }

    public final bxb x0(AbstractMap abstractMap, sp6 sp6Var, long j) {
        bxb bxbVar = abstractMap != null ? (bxb) abstractMap.get(Long.valueOf(j)) : sp6Var != null ? (bxb) sp6Var.f(j) : null;
        return bxbVar == null ? mk7.w1(this.K1).O0(Long.valueOf(j)) : bxbVar;
    }

    public final CharSequence x1(xb7 xb7Var, int[] iArr) {
        if (this.M2 || this.G0) {
            return null;
        }
        if (this.N2) {
            return this.v;
        }
        int i = this.D;
        if (i == 19 || i == 15 || i == 13) {
            return null;
        }
        CharSequence g7 = yv1.g7(this, xb7Var, iArr);
        if (g7 == null && g4()) {
            try {
                gmc gmcVar = ((TLRPC.TL_messageMediaPoll) this.k.media).poll;
                StringBuilder sb = new StringBuilder(gmcVar.question.text);
                sb.append("\n");
                ArrayList<TLRPC.PollAnswer> arrayList = gmcVar.answers;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.PollAnswer pollAnswer = arrayList.get(i2);
                    i2++;
                    sb.append("\n🔘 ");
                    TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                    sb.append(tL_textWithEntities == null ? "" : tL_textWithEntities.text);
                }
                g7 = sb.toString();
            } catch (Exception unused) {
            }
        }
        if (g7 == null && U3(this.k, true)) {
            g7 = yv1.i7(0L, this, false);
        }
        if (g7 == null || !oz3.d(g7)) {
            return g7;
        }
        return null;
    }

    public final void x2(ArrayList arrayList, String[] strArr, boolean z, boolean z2) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z4 = false;
        for (int i = 0; i < arrayList.size(); i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= strArr.length) {
                    break;
                }
                if (((String) arrayList.get(i)).contains(strArr[i2])) {
                    z4 = true;
                    break;
                }
                i2++;
            }
            if (z4) {
                break;
            }
        }
        if (z4) {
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
                Collections.sort(arrayList, new wf6((byte) 17));
                String str = (String) arrayList.get(0);
                arrayList.clear();
                arrayList.add(str);
            }
        }
        this.b2 = arrayList;
        if (this.k.message != null) {
            j();
            CharSequence N2 = nm.N2(!TextUtils.isEmpty(this.z) ? this.z : K2(this.k) ? this.k.message : this.v, " ", "\n");
            if (z && (message = this.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.quote_text != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.k.reply_to.quote_text);
                b(spannableStringBuilder, this.k.reply_to.quote_entities, c4(), false, false, false, 0);
                SpannableString spannableString = new SpannableString("q ");
                to2 to2Var = new to2(R.drawable.mini_quote, 0);
                to2Var.y = yle.v0(null, yle.k6, false);
                spannableString.setSpan(to2Var, 0, 1, 33);
                N2 = new SpannableStringBuilder(spannableString).append((CharSequence) spannableStringBuilder).append('\n').append(N2);
            }
            String charSequence = N2.toString();
            int length = charSequence.length();
            int indexOf = charSequence.toLowerCase().indexOf((String) arrayList.get(0));
            if (indexOf < 0) {
                indexOf = 0;
            }
            if (length > 120 && z2) {
                int max = Math.max(0, indexOf - 12);
                int min = Math.min(length, (indexOf - max) + indexOf + ex7.s1);
                if (max > 0) {
                    while (max < indexOf && !Character.isWhitespace(charSequence.charAt(max))) {
                        max++;
                    }
                    while (max < indexOf && Character.isWhitespace(charSequence.charAt(max))) {
                        max++;
                    }
                }
                N2 = N2.subSequence(max, min);
                if (max > 0) {
                    N2 = new SpannableStringBuilder("…").append(N2);
                }
            }
            this.d2 = N2;
            this.c2 = z2;
        }
    }

    public final boolean x3() {
        return z3(this.k);
    }

    public final boolean x4() {
        ukc ukcVar;
        zhc zhcVar = this.k.fwd_from;
        if (zhcVar == null || (ukcVar = zhcVar.saved_from_peer) == null || ukcVar.channel_id == 0) {
            return false;
        }
        return qe2.n0(mk7.w1(this.K1).O0(Long.valueOf(this.k.fwd_from.saved_from_peer.channel_id)));
    }

    public final void x5() {
        iic iicVar = this.k.reactions;
        if (iicVar == null || iicVar.recent_reactions == null) {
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
            cn7 c0 = cn7.c0(i2);
            TLRPC.Message message = this.k;
            c0.L(new ql7(c0, message.dialog_id, j2(i2, message, false, false), this.k.id, (byte) 7));
        }
    }

    public final long y0() {
        ukc ukcVar = this.k.peer_id;
        if (ukcVar instanceof jlc) {
            return ukcVar.chat_id;
        }
        if (ukcVar instanceof hlc) {
            return ukcVar.channel_id;
        }
        return 0L;
    }

    public final String y1() {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            return L0.mime_type;
        }
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
        TLRPC.Message message = this.k;
        if (!z) {
            return s1(message) instanceof TLRPC.TL_messageMediaPhoto ? "image/jpeg" : (!(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || s1(this.k).webpage.photo == null) ? "" : "image/jpeg";
        }
        z4d z4dVar = ((TLRPC.TL_messageMediaInvoice) s1(message)).webPhoto;
        return z4dVar != null ? z4dVar.mime_type : "";
    }

    public final boolean y2() {
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message = this.k;
        if (z) {
            return s1(message).photo != null && s1(this.k).photo.has_stickers;
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaDocument) {
            return j3(s1(this.k).document);
        }
        return false;
    }

    public final boolean y3() {
        zhc zhcVar;
        TLRPC.Message message = this.k;
        ukc ukcVar = message.from_id;
        if (!(ukcVar instanceof hlc) || (zhcVar = message.fwd_from) == null || zhcVar.channel_post == 0) {
            return false;
        }
        ukc ukcVar2 = zhcVar.saved_from_peer;
        return (ukcVar2 instanceof hlc) && ukcVar.channel_id == ukcVar2.channel_id;
    }

    public final boolean y4() {
        int i;
        TLRPC.Message message = this.k;
        return message instanceof TLRPC.TL_message_secret ? (((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || H3(this.k)) && (i = this.k.ttl) > 0 && i <= 60) || f5(this.k) || u4() || Z4(this.k) : (message instanceof TLRPC.TL_message) && s1(message) != null && s1(this.k).ttl_seconds != 0 && ((s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument));
    }

    public final void y5() {
        int i;
        iic iicVar;
        CharSequence m;
        zuc zucVar;
        TLRPC.Message message;
        if (this.G0) {
            return;
        }
        this.x0 = 0;
        this.r2 = null;
        ArrayList arrayList = new ArrayList();
        boolean i6 = i6();
        this.P2 = i6;
        if (!i6 && (message = this.k) != null) {
            TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                if (tL_replyInlineMarkup.rows != null) {
                    for (int i2 = 0; i2 < tL_replyInlineMarkup.rows.size(); i2++) {
                        ArrayList<TL_keyboard.KeyboardInlineButton> arrayList2 = tL_replyInlineMarkup.rows.get(i2).buttons;
                        ds0[] ds0VarArr = new ds0[arrayList2.size()];
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            ds0VarArr[i3] = new ds0(arrayList2.get(i3));
                        }
                        arrayList.add(ds0VarArr);
                    }
                }
            }
        }
        TLRPC.Message message2 = this.k;
        boolean z = (message2 == null || (zucVar = message2.suggested_post) == null || zucVar.rejected || zucVar.accepted || A4() || B4()) ? false : true;
        if (z) {
            long e = t9f.h(this.K1).e();
            long n = gj3.n(this.k.saved_peer_id);
            long n2 = gj3.n(this.k.from_id);
            boolean z2 = e == n;
            boolean z4 = n == n2;
            if (!z2 ? !z4 : z4) {
                z = false;
            }
        }
        byte b = 2;
        if (z) {
            i = !arrayList.isEmpty() ? 1 << (arrayList.size() - 1) : 0;
            arrayList.add(new cs0[]{new es0(1, 2131746619, R.drawable.filled_bot_decline_24), new es0(2, 2131746620, R.drawable.filled_bot_approve_24)});
            arrayList.add(new cs0[]{new es0(3, 2131746618, R.drawable.filled_bot_suggest_24)});
        } else {
            i = 0;
        }
        if (!arrayList.isEmpty()) {
            this.r2 = new ne((cs0[][]) arrayList.toArray(new cs0[arrayList.size()][]), i, b);
        }
        ne neVar = this.r2;
        if ((neVar != null && !A2()) || ((iicVar = this.k.reactions) != null && !iicVar.results.isEmpty())) {
            yle.N();
            StringBuilder sb = this.F0;
            if (sb == null) {
                this.F0 = new StringBuilder();
            } else {
                sb.setLength(0);
            }
        }
        if (neVar != null) {
            cs0[][] cs0VarArr = (cs0[][]) neVar.c;
            if (A2()) {
                return;
            }
            for (int i4 = 0; i4 < cs0VarArr.length; i4++) {
                int length = cs0VarArr[i4].length;
                int i5 = 0;
                for (int i7 = 0; i7 < length; i7++) {
                    cs0 cs0Var = cs0VarArr[i4][i7];
                    StringBuilder sb2 = this.F0;
                    sb2.append(i4);
                    sb2.append(i7);
                    if ((cs0Var instanceof ds0) && hmd.c(((ds0) cs0Var).a, TL_keyboard.TL_inlineButtonTypeBuy.class) && (s1(this.k).flags & 4) != 0) {
                        m = fj6.M0(2131746914, null);
                    } else {
                        String d = cs0Var.d();
                        if (d == null) {
                            d = "";
                        }
                        m = oz3.m(d, yle.q2.getFontMetricsInt(), false, null, 0);
                    }
                    StaticLayout staticLayout = new StaticLayout(m, yle.q2, nm.M(2000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    if (staticLayout.getLineCount() > 0) {
                        float lineWidth = staticLayout.getLineWidth(0);
                        float lineLeft = staticLayout.getLineLeft(0);
                        if (lineLeft < lineWidth) {
                            lineWidth -= lineLeft;
                        }
                        if (cs0Var.c() != 0) {
                            lineWidth += nm.M(36.0f);
                        }
                        if (cs0Var.b() != 0) {
                            lineWidth += nm.M(36.0f);
                        }
                        i5 = zt6.e(4.0f, (int) Math.ceil(lineWidth), i5);
                    }
                }
                this.x0 = Math.max(this.x0, ((length - 1) * nm.M(5.0f)) + ((nm.M(12.0f) + i5) * length));
            }
        }
    }

    public final boolean z() {
        if (q3(this.k)) {
            return false;
        }
        TLRPC.Message message = this.k;
        if (message instanceof TLRPC.TL_messageService) {
            return message.reactions_are_possible;
        }
        return true;
    }

    public final ArrayList z0() {
        ArrayList arrayList = new ArrayList();
        if (this.k.reactions != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (this.k.reactions.results.get(i).chosen) {
                    arrayList.add(af9.e(this.k.reactions.results.get(i).reaction));
                }
            }
        }
        return arrayList;
    }

    public final boolean z2() {
        TLRPC.Message message;
        if (!apa.B0 || c4() || this.Y2 || this.D == 27 || E4() || (message = this.k) == null || message.isThreadMessage) {
            return false;
        }
        byte b = this.b3;
        if (b == 0) {
            b = B5() ? (byte) 2 : (byte) 1;
            this.b3 = b;
        }
        if ((b == 2 || E0(this.k) > 0) && !d3()) {
            return (this.G == null && d1() == 0 && !this.k.post) ? false : true;
        }
        return false;
    }

    public final boolean z5() {
        xff xffVar;
        return (!P2(true) || (xffVar = this.p3) == null) ? this.z0 : xffVar.b();
    }

    public dc7(int i, TLRPC.Message message, String str, String str2, String str3, boolean z, boolean z2, boolean z4, boolean z5) {
        this.D = 1000;
        this.U = vb2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        this.a = z ? (byte) 2 : (byte) 1;
        this.K1 = i;
        this.b = str2;
        this.c = str3;
        this.v = str;
        this.k = message;
        this.f = z2;
        this.g = z4;
        this.i = z5;
    }

    public dc7(int i, TLRPC.Message message, boolean z, boolean z2) {
        this(i, message, null, null, null, null, null, z, z2, 0L);
    }

    public dc7(int i, TLRPC.Message message, dc7 dc7Var, boolean z, boolean z2) {
        this(i, message, dc7Var, null, null, null, null, z, z2, 0L);
    }

    public dc7(int i, TLRPC.Message message, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2) {
        this(i, message, abstractMap, abstractMap2, z, z2, 0L);
    }

    public dc7(int i, TLRPC.Message message, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2, long j) {
        this(i, message, null, abstractMap, abstractMap2, null, null, z, z2, j);
    }

    public dc7(int i, TLRPC.Message message, sp6 sp6Var, sp6 sp6Var2, boolean z, boolean z2) {
        this(i, message, null, null, null, sp6Var, sp6Var2, z, z2, 0L, false, false, false, 0);
    }

    public dc7(int i, TLRPC.Message message, dc7 dc7Var, AbstractMap abstractMap, AbstractMap abstractMap2, sp6 sp6Var, sp6 sp6Var2, boolean z, boolean z2, long j) {
        this(i, message, dc7Var, abstractMap, abstractMap2, sp6Var, sp6Var2, z, z2, j, false, false, false, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    public dc7(int i, TLRPC.Message message, dc7 dc7Var, AbstractMap abstractMap, AbstractMap abstractMap2, sp6 sp6Var, sp6 sp6Var2, boolean z, boolean z2, long j, boolean z4, boolean z5, boolean z6, int i2) {
        AbstractMap abstractMap3;
        sp6 sp6Var3;
        ?? r15;
        TextPaint textPaint;
        this.D = 1000;
        this.U = vb2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        yle.N();
        this.k2 = z4;
        this.l2 = z5;
        this.o2 = z6 || E0(message) == t9f.h(i).e();
        this.q2 = i2;
        this.K1 = i;
        this.k = message;
        this.C = dc7Var;
        this.T = j;
        this.n1 = !message.out && message.unread;
        TLRPC.Message message2 = message.replyMessage;
        if (message2 != null) {
            sp6Var3 = sp6Var;
            r15 = 0;
            abstractMap3 = abstractMap;
            this.C = new dc7(i, message2, null, abstractMap3, abstractMap2, sp6Var3, sp6Var2, false, z2, j);
        } else {
            abstractMap3 = abstractMap;
            sp6Var3 = sp6Var;
            r15 = 0;
        }
        ukc ukcVar = message.from_id;
        if (ukcVar instanceof llc) {
            m2(abstractMap3, sp6Var3, ukcVar.user_id);
        }
        if (!K2(message)) {
            if (message.voiceTranscription != null && !message.voiceTranscriptionLocal && message.voiceTranscriptionId == 0 && message.voiceTranscriptionFinal && message.voiceTranscriptionRated) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionOpen = r15;
                message.voiceTranscriptionFinal = r15;
                message.voiceTranscriptionRated = r15;
                message.voiceTranscriptionExpanded = r15;
            }
        } else if (!message.voiceTranscriptionLocal || message.voiceTranscription == null) {
            if (message.message.equals(message.voiceTranscription) && message.voiceTranscriptionFinal) {
                message.voiceTranscriptionWords = W5(message);
            } else {
                boolean z7 = message.voiceTranscription == null ? true : r15;
                message.voiceTranscription = message.message;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionRated = true;
                message.voiceTranscriptionId = 0L;
                message.voiceTranscriptionWords = W5(message);
                if (z7 && !message.voiceTranscriptionExpanded) {
                    message.voiceTranscriptionOpen = true;
                }
            }
        }
        r6(abstractMap3, abstractMap2, sp6Var3, sp6Var2);
        b6();
        if (z) {
            mk7.w1(i).o4.b(this.k);
            w6(r15);
        }
        y5();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(this.k.date * 1000);
        int i3 = gregorianCalendar.get(6);
        int i4 = gregorianCalendar.get(1);
        int i5 = gregorianCalendar.get(2);
        Integer valueOf = Integer.valueOf(i4);
        Integer valueOf2 = Integer.valueOf(i5);
        Integer valueOf3 = Integer.valueOf(i3);
        Object[] objArr = new Object[3];
        objArr[r15] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = valueOf3;
        this.W = String.format("%d_%02d_%02d", objArr);
        this.X = (i3 * 1000000) + (i5 * 10000) + i4;
        Integer valueOf4 = Integer.valueOf(i4);
        Integer valueOf5 = Integer.valueOf(i5);
        Object[] objArr2 = new Object[2];
        objArr2[r15] = valueOf4;
        objArr2[1] = valueOf5;
        this.Y = String.format("%d_%02d", objArr2);
        Q(r15);
        l0();
        if (z) {
            if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                textPaint = yle.r2;
            } else {
                textPaint = yle.i2;
            }
            int[] iArr = i() ? new int[1] : null;
            CharSequence m = oz3.m(this.v, textPaint.getFontMetricsInt(), r15, iArr, r15);
            this.v = m;
            Spannable P5 = P5(m, textPaint.getFontMetricsInt());
            this.v = P5;
            if (iArr != null && iArr[r15] > 1) {
                S5(P5, iArr);
            }
            I(iArr);
            H();
            b6();
            TLRPC.Document L0 = L0();
            if (L0 != null) {
                this.H1 = bt3.f(L0, yle.Wc, 1.0f, null);
            }
        }
        this.S1 = z;
        s0(r15);
        if (z2) {
            L(true);
        }
    }

    public dc7(int i, TL_stories.StoryItem storyItem) {
        this.D = 1000;
        this.U = vb2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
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

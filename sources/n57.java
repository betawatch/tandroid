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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class n57 {
    public static CharSequence[] A3;
    public static SpannableStringBuilder B3;
    public static SpannableStringBuilder C3;
    public static Pattern v3;
    public static Pattern w3;
    public static Pattern x3;
    public static final String[] y3 = {" vs. ", " vs ", " versus ", " ft. ", " ft ", " featuring ", " feat. ", " feat ", " presents ", " pres. ", " pres ", " and ", " & ", " . "};
    public static Pattern z3;
    public CharSequence A;
    public vp6 A0;
    public boolean A1;
    public prc A2;
    public SpannableString B;
    public boolean B0;
    public ArrayList B1;
    public boolean B2;
    public n57 C;
    public boolean C0;
    public String C1;
    public ArrayList C2;
    public int D;
    public String D0;
    public fec D1;
    public boolean D2;
    public long E;
    public boolean E0;
    public rsb E1;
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
    public final aeb H1;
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
    public final rib L1;
    public boolean L2;
    public boolean M;
    public boolean M0;
    public boolean M1;
    public boolean M2;
    public boolean N;
    public boolean N0;
    public j57 N1;
    public boolean N2;
    public boolean O;
    public boolean O0;
    public boolean O1;
    public h1d O2;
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
    public s92 U;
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
    public amc Z0;
    public boolean Z1;
    public byte Z2;
    public byte a;
    public boolean a0;
    public fec a1;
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
    public vo5 f2;
    public SpannableString f3;
    public final boolean g;
    public float g0;
    public dmc g1;
    public vo5 g2;
    public Integer g3;
    public Boolean h;
    public float h0;
    public boolean h1;
    public boolean h2;
    public jp9 h3;
    public final boolean i;
    public int i0;
    public boolean i1;
    public ylc i2;
    public xad i3;
    public a3b j;
    public int j0;
    public xvb j1;
    public final Drawable[] j2;
    public int j3;
    public a9c k;
    public double k0;
    public boolean k1;
    public final boolean k2;
    public hdd k3;
    public final i0d l;
    public boolean l0;
    public boolean l1;
    public final boolean l2;
    public boolean l3;
    public n3b m;
    public boolean m0;
    public int m1;
    public boolean m2;
    public Boolean m3;
    public dsb n;
    public TLObject n0;
    public boolean n1;
    public Drawable n2;
    public ArrayList n3;
    public Long o;
    public TLRPC.Photo o0;
    public boolean o1;
    public boolean o2;
    public dsb o3;
    public boolean p;
    public ArrayList p0;
    public boolean p1;
    public boolean p2;
    public znf p3;
    public boolean q;
    public ArrayList q0;
    public boolean q1;
    public final int q2;
    public znf q3;
    public boolean r;
    public bmf r0;
    public boolean r1;
    public pe r2;
    public znf r3;
    public hbd s;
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
    public al9 z2;

    /* JADX WARN: Code restructure failed: missing block: B:416:0x046c, code lost:
    
        if (r10.until_date != r15.until_date) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x1cbd  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x1d0c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x1d11  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x1da6  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x04e5 A[LOOP:0: B:421:0x04a3->B:435:0x04e5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x04fe A[EDGE_INSN: B:436:0x04fe->B:437:0x04fe BREAK  A[LOOP:0: B:421:0x04a3->B:435:0x04e5], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x1d9d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x1d0e  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x0cd8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n57(int i, rib ribVar, ArrayList arrayList, HashMap hashMap, jlb jlbVar, int[] iArr, boolean z) {
        w8d w8dVar;
        String str;
        TLRPC.ChannelParticipant channelParticipant;
        TLRPC.ChannelParticipant channelParticipant2;
        jlb jlbVar2;
        StringBuilder sb;
        SpannableString spannableString;
        SpannableString spannableString2;
        SpannableString spannableString3;
        boolean z2;
        SpannableString spannableString4;
        int i2;
        CharSequence T5;
        a9c a9cVar;
        char c;
        String G;
        CharSequence T52;
        ArrayList<wcc> arrayList2;
        xcd xcdVar;
        a9c a9cVar2;
        ArrayList<wcc> arrayList3;
        int i3;
        boolean z4;
        boolean z5;
        fec fecVar;
        TLRPC.Photo photo;
        ylc ylcVar;
        String str2;
        cec cecVar;
        w8d w8dVar2;
        mlb mlbVar;
        StringBuilder sb2;
        boolean z6;
        char c2;
        int i4;
        String G2;
        int i5;
        boolean z7;
        char c3;
        a9c a9cVar3;
        a9c a9cVar4;
        String str3;
        int[] iArr2;
        int i6;
        rib ribVar2 = ribVar;
        this.D = 1000;
        this.U = s92.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        this.L1 = ribVar2;
        this.K1 = i;
        w8d b2 = ribVar2.user_id > 0 ? rd7.w1(i).b2(Long.valueOf(ribVar2.user_id)) : null;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(ribVar2.date * 1000);
        int i7 = gregorianCalendar.get(6);
        int i8 = gregorianCalendar.get(1);
        int i9 = gregorianCalendar.get(2);
        this.W = String.format("%d_%02d_%02d", Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i7));
        this.X = (i7 * 100000) + (i9 * 1000) + i8;
        this.Y = String.format("%d_%02d", Integer.valueOf(i8), Integer.valueOf(i9));
        qmc qmcVar = new qmc();
        qmcVar.channel_id = jlbVar.id;
        sib sibVar = ribVar2.action;
        if (sibVar instanceof gjb) {
            String str4 = ((gjb) sibVar).new_value;
            if (jlbVar.megagroup) {
                this.v = T5(md6.Y(2131750941, "EventLogEditedGroupTitle", str4), "un1", b2);
            } else {
                this.v = T5(md6.Y(2131750946, "EventLogEditedChannelTitle", str4), "un1", b2);
            }
        } else if (sibVar instanceof djb) {
            djb djbVar = (djb) sibVar;
            ogc ogcVar = new ogc();
            this.k = ogcVar;
            if (djbVar.new_photo instanceof TLRPC.TL_photoEmpty) {
                ogcVar.action = new q9c();
                if (jlbVar.megagroup) {
                    this.v = T5(md6.L0(2131750851), "un1", b2);
                } else {
                    this.v = T5(md6.L0(2131750858), "un1", b2);
                }
            } else {
                ogcVar.action = new t9c();
                this.k.action.photo = djbVar.new_photo;
                if (jlbVar.megagroup) {
                    if (W4()) {
                        this.v = T5(md6.L0(2131750940), "un1", b2);
                    } else {
                        this.v = T5(md6.L0(2131750943), "un1", b2);
                    }
                } else if (W4()) {
                    this.v = T5(md6.L0(2131750945), "un1", b2);
                } else {
                    this.v = T5(md6.L0(2131750948), "un1", b2);
                }
            }
        } else if (sibVar instanceof wjb) {
            if (jlbVar.megagroup) {
                this.v = T5(md6.L0(2131750901), "un1", b2);
            } else {
                this.v = T5(md6.L0(2131750969), "un1", b2);
            }
        } else if (sibVar instanceof zjb) {
            ogc ogcVar2 = new ogc();
            this.k = ogcVar2;
            ogcVar2.action = new r9c();
            this.k.action.user_id = ribVar2.user_id;
            if (jlbVar.megagroup) {
                this.v = T5(md6.L0(2131750896), "un1", b2);
            } else {
                this.v = T5(md6.L0(2131750897), "un1", b2);
            }
        } else if (sibVar instanceof vjb) {
            ogc ogcVar3 = new ogc();
            this.k = ogcVar3;
            ogcVar3.action = new m9c();
            long G1 = G1(((vjb) sibVar).participant.peer);
            TLObject b22 = G1 > 0 ? rd7.w1(i).b2(Long.valueOf(G1)) : rd7.w1(i).O0(Long.valueOf(-G1));
            ylc ylcVar2 = this.k.from_id;
            if (!(ylcVar2 instanceof umc) || G1 != ylcVar2.user_id) {
                CharSequence T53 = T5(md6.L0(2131751000), "un2", b22);
                this.v = T53;
                this.v = T5(T53, "un1", b2);
            } else if (jlbVar.megagroup) {
                this.v = T5(md6.L0(2131750901), "un1", b2);
            } else {
                this.v = T5(md6.L0(2131750969), "un1", b2);
            }
        } else {
            if (sibVar instanceof ckb) {
                w8dVar = b2;
                str = "";
                ckb ckbVar = (ckb) sibVar;
                channelParticipant = ckbVar.prev_participant;
                channelParticipant2 = ckbVar.new_participant;
            } else {
                boolean z8 = sibVar instanceof dkb;
                if (z8) {
                    dkb dkbVar = (dkb) sibVar;
                    if ((dkbVar.prev_participant instanceof TLRPC.TL_channelParticipantAdmin) && (dkbVar.new_participant instanceof TLRPC.TL_channelParticipant)) {
                        dkb dkbVar2 = (dkb) sibVar;
                        channelParticipant = dkbVar2.prev_participant;
                        channelParticipant2 = dkbVar2.new_participant;
                        w8dVar = b2;
                        str = "";
                    }
                }
                if (sibVar instanceof ljb) {
                    ljb ljbVar = (ljb) sibVar;
                    lgc lgcVar = new lgc();
                    this.k = lgcVar;
                    lgcVar.realId = -1;
                    mlb mlbVar2 = ljbVar.prev_banned_rights;
                    mlb mlbVar3 = ljbVar.new_banned_rights;
                    StringBuilder sb3 = new StringBuilder(md6.L0(2131750963));
                    mlbVar2 = mlbVar2 == null ? new mlb() : mlbVar2;
                    mlbVar3 = mlbVar3 == null ? new mlb() : mlbVar3;
                    if (mlbVar2.send_messages != mlbVar3.send_messages) {
                        sb3.append("\n\n");
                        tm6.x(sb3, !mlbVar3.send_messages ? '+' : '-', ' ', 2131750840);
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mlbVar2.send_stickers == mlbVar3.send_stickers && mlbVar2.send_inline == mlbVar3.send_inline && mlbVar2.send_gifs == mlbVar3.send_gifs && mlbVar2.send_games == mlbVar3.send_games) {
                        c3 = '\n';
                    } else {
                        c3 = '\n';
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        tm6.x(sb3, !mlbVar3.send_stickers ? '+' : '-', ' ', 2131750837);
                    }
                    if (mlbVar2.send_media != mlbVar3.send_media) {
                        if (!z7) {
                            sb3.append(c3);
                            z7 = true;
                        }
                        sb3.append(c3);
                        tm6.x(sb3, !mlbVar3.send_media ? '+' : '-', ' ', 2131750841);
                    }
                    if (mlbVar2.send_polls != mlbVar3.send_polls) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        tm6.x(sb3, !mlbVar3.send_polls ? '+' : '-', ' ', 2131750839);
                    }
                    if (mlbVar2.embed_links != mlbVar3.embed_links) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        tm6.x(sb3, !mlbVar3.embed_links ? '+' : '-', ' ', 2131750842);
                    }
                    if (mlbVar2.change_info != mlbVar3.change_info) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        tm6.x(sb3, !mlbVar3.change_info ? '+' : '-', ' ', 2131750847);
                    }
                    if (mlbVar2.invite_users != mlbVar3.invite_users) {
                        if (!z7) {
                            sb3.append('\n');
                            z7 = true;
                        }
                        sb3.append('\n');
                        tm6.x(sb3, !mlbVar3.invite_users ? '+' : '-', ' ', 2131750845);
                    }
                    if (mlbVar2.pin_messages != mlbVar3.pin_messages) {
                        if (!z7) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        tm6.x(sb3, !mlbVar3.pin_messages ? '+' : '-', ' ', 2131750844);
                    }
                    if (mlbVar2.edit_rank != mlbVar3.edit_rank) {
                        if (!z7) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        tm6.x(sb3, !mlbVar3.edit_rank ? '+' : '-', ' ', 2131750846);
                    }
                    if (mlbVar2.send_reactions != mlbVar3.send_reactions) {
                        if (!z7) {
                            sb3.append('\n');
                        }
                        sb3.append('\n');
                        tm6.x(sb3, !mlbVar3.send_reactions ? '+' : '-', ' ', 2131750838);
                    }
                    this.v = sb3.toString();
                } else {
                    if (z8) {
                        dkb dkbVar3 = (dkb) sibVar;
                        lgc lgcVar2 = new lgc();
                        this.k = lgcVar2;
                        lgcVar2.realId = -1;
                        long G12 = G1(dkbVar3.prev_participant.peer);
                        TLObject b23 = G12 > 0 ? rd7.w1(i).b2(Long.valueOf(G12)) : rd7.w1(i).O0(Long.valueOf(-G12));
                        mlb mlbVar4 = dkbVar3.prev_participant.banned_rights;
                        mlb mlbVar5 = dkbVar3.new_participant.banned_rights;
                        if (jlbVar.megagroup) {
                            if (mlbVar5 != null && mlbVar5.view_messages) {
                                if (mlbVar4 != null) {
                                }
                            }
                            if (mlbVar5 == null || pm.F1(mlbVar5)) {
                                w8dVar2 = b2;
                                str = "";
                                mlbVar = mlbVar4;
                                sb2 = new StringBuilder(md6.L0(2131743035));
                            } else {
                                sb2 = new StringBuilder();
                                int i10 = mlbVar5.until_date - ribVar2.date;
                                int i11 = ((i10 / 60) / 60) / 24;
                                int i12 = i10 - (i11 * 86400);
                                mlbVar = mlbVar4;
                                int i13 = (i12 / 60) / 60;
                                str = "";
                                int i14 = (i12 - (i13 * 3600)) / 60;
                                int i15 = 0;
                                int i16 = 0;
                                while (true) {
                                    w8dVar2 = b2;
                                    if (i15 >= 3) {
                                        break;
                                    }
                                    if (i15 == 0) {
                                        if (i11 != 0) {
                                            G2 = md6.G(i11, "Days", new Object[0]);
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
                                            b2 = w8dVar2;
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
                                                G2 = md6.G(i13, "Hours", new Object[0]);
                                                i4 = i16 + 1;
                                                i5 = i4;
                                                if (G2 != null) {
                                                }
                                                if (i5 == 2) {
                                                }
                                            }
                                        } else if (i14 != 0) {
                                            i4 = i16 + 1;
                                            G2 = md6.G(i14, "Minutes", new Object[0]);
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
                            String L0 = md6.L0(2131750836);
                            StringBuilder sb4 = new StringBuilder(String.format(L0, n2(b23, this.k.entities, L0.indexOf("%1$s")), sb2.toString()));
                            mlb mlbVar6 = mlbVar == null ? new mlb() : mlbVar;
                            mlbVar5 = mlbVar5 == null ? new mlb() : mlbVar5;
                            if (mlbVar6.view_messages != mlbVar5.view_messages) {
                                sb4.append("\n\n");
                                tm6.x(sb4, !mlbVar5.view_messages ? '+' : '-', ' ', 2131750843);
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (mlbVar6.send_messages != mlbVar5.send_messages) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                tm6.x(sb4, !mlbVar5.send_messages ? '+' : '-', ' ', 2131750840);
                            }
                            if (mlbVar6.send_stickers == mlbVar5.send_stickers && mlbVar6.send_inline == mlbVar5.send_inline && mlbVar6.send_gifs == mlbVar5.send_gifs && mlbVar6.send_games == mlbVar5.send_games) {
                                c2 = '\n';
                            } else {
                                c2 = '\n';
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                tm6.x(sb4, !mlbVar5.send_stickers ? '+' : '-', ' ', 2131750837);
                            }
                            if (mlbVar6.send_media != mlbVar5.send_media) {
                                if (!z6) {
                                    sb4.append(c2);
                                    z6 = true;
                                }
                                sb4.append(c2);
                                tm6.x(sb4, !mlbVar5.send_media ? '+' : '-', ' ', 2131750841);
                            }
                            if (mlbVar6.send_polls != mlbVar5.send_polls) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                tm6.x(sb4, !mlbVar5.send_polls ? '+' : '-', ' ', 2131750839);
                            }
                            if (mlbVar6.embed_links != mlbVar5.embed_links) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                tm6.x(sb4, !mlbVar5.embed_links ? '+' : '-', ' ', 2131750842);
                            }
                            if (mlbVar6.change_info != mlbVar5.change_info) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                tm6.x(sb4, !mlbVar5.change_info ? '+' : '-', ' ', 2131750847);
                            }
                            if (mlbVar6.invite_users != mlbVar5.invite_users) {
                                if (!z6) {
                                    sb4.append('\n');
                                    z6 = true;
                                }
                                sb4.append('\n');
                                tm6.x(sb4, !mlbVar5.invite_users ? '+' : '-', ' ', 2131750845);
                            }
                            if (mlbVar6.pin_messages != mlbVar5.pin_messages) {
                                if (!z6) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                tm6.x(sb4, !mlbVar5.pin_messages ? '+' : '-', ' ', 2131750844);
                            }
                            if (mlbVar6.edit_rank != mlbVar5.edit_rank) {
                                if (!z6) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                tm6.x(sb4, !mlbVar5.edit_rank ? '+' : '-', ' ', 2131750846);
                            }
                            if (mlbVar6.send_reactions != mlbVar5.send_reactions) {
                                if (!z6) {
                                    sb4.append('\n');
                                }
                                sb4.append('\n');
                                tm6.x(sb4, !mlbVar5.send_reactions ? '+' : '-', ' ', 2131750838);
                            }
                            this.v = sb4.toString();
                            ribVar2 = ribVar;
                            jlbVar2 = jlbVar;
                            w8dVar = w8dVar2;
                        }
                        w8dVar2 = b2;
                        str = "";
                        String L02 = (mlbVar5 == null || !(mlbVar4 == null || mlbVar5.view_messages)) ? md6.L0(2131750967) : md6.L0(2131750968);
                        this.v = String.format(L02, n2(b23, this.k.entities, L02.indexOf("%1$s")));
                        ribVar2 = ribVar;
                        jlbVar2 = jlbVar;
                        w8dVar = w8dVar2;
                    } else {
                        w8d w8dVar3 = b2;
                        str = "";
                        if (sibVar instanceof ukb) {
                            ukb ukbVar = (ukb) sibVar;
                            a9cVar2 = ukbVar.message;
                            w8dVar = w8dVar3;
                            if (w8dVar3 != null && w8dVar.id == 136817688 && (cecVar = a9cVar2.fwd_from) != null && (cecVar.from_id instanceof qmc)) {
                                jlb O0 = rd7.w1(i).O0(Long.valueOf(ukbVar.message.fwd_from.from_id.channel_id));
                                a9c a9cVar5 = ukbVar.message;
                                if ((a9cVar5 instanceof mgc) || !a9cVar5.pinned) {
                                    this.v = T5(md6.L0(2131750813), "un1", O0);
                                } else {
                                    this.v = T5(md6.L0(2131750891), "un1", O0);
                                }
                            } else if ((a9cVar2 instanceof mgc) || !a9cVar2.pinned) {
                                this.v = T5(md6.L0(2131750813), "un1", w8dVar);
                            } else {
                                this.v = T5(md6.L0(2131750891), "un1", w8dVar);
                            }
                        } else {
                            w8dVar = w8dVar3;
                            if (sibVar instanceof jkb) {
                                a9cVar2 = ((jkb) sibVar).message;
                                if ((s1(a9cVar2) instanceof bfc) && ((bfc) s1(a9cVar2)).poll.quiz) {
                                    this.v = T5(md6.L0(2131750830), "un1", w8dVar);
                                } else {
                                    this.v = T5(md6.L0(2131750831), "un1", w8dVar);
                                }
                            } else {
                                if (sibVar instanceof skb) {
                                    if (((skb) sibVar).new_value) {
                                        this.v = T5(md6.L0(2131750819), "un1", w8dVar);
                                    } else {
                                        this.v = T5(md6.L0(2131750820), "un1", w8dVar);
                                    }
                                } else if (sibVar instanceof bkb) {
                                    this.v = T5(md6.L0(2131750829), "un1", w8dVar);
                                } else if (sibVar instanceof rkb) {
                                    if (((rkb) sibVar).value) {
                                        this.v = T5(md6.L0(2131750817), "un1", w8dVar);
                                    } else {
                                        this.v = T5(md6.L0(2131750818), "un1", w8dVar);
                                    }
                                } else if (sibVar instanceof okb) {
                                    if (((okb) sibVar).new_value) {
                                        this.v = T5(md6.L0(2131750821), "un1", w8dVar);
                                    } else {
                                        this.v = T5(md6.L0(2131750822), "un1", w8dVar);
                                    }
                                } else if (sibVar instanceof mjb) {
                                    a9cVar2 = ((mjb) sibVar).message;
                                    if (w8dVar == null || w8dVar.id != rd7.w1(i).R3) {
                                        this.v = T5(md6.L0(2131750961), "un1", w8dVar);
                                    } else {
                                        this.v = md6.L0(2131750961).replace("un1", hif.r(w8dVar));
                                    }
                                } else {
                                    if (sibVar instanceof ajb) {
                                        ajb ajbVar = (ajb) sibVar;
                                        long j = ajbVar.new_value;
                                        long j2 = ajbVar.prev_value;
                                        jlbVar2 = jlbVar;
                                        if (jlbVar2.megagroup) {
                                            if (j == 0) {
                                                jlb O02 = rd7.w1(i).O0(Long.valueOf(j2));
                                                CharSequence T54 = T5(md6.L0(2131750855), "un1", w8dVar);
                                                this.v = T54;
                                                this.v = T5(T54, "un2", O02);
                                            } else {
                                                jlb O03 = rd7.w1(i).O0(Long.valueOf(j));
                                                CharSequence T55 = T5(md6.L0(2131750980), "un1", w8dVar);
                                                this.v = T55;
                                                this.v = T5(T55, "un2", O03);
                                            }
                                        } else if (j == 0) {
                                            jlb O04 = rd7.w1(i).O0(Long.valueOf(j2));
                                            CharSequence T56 = T5(md6.L0(2131750854), "un1", w8dVar);
                                            this.v = T56;
                                            this.v = T5(T56, "un2", O04);
                                        } else {
                                            jlb O05 = rd7.w1(i).O0(Long.valueOf(j));
                                            CharSequence T57 = T5(md6.L0(2131750979), "un1", w8dVar);
                                            this.v = T57;
                                            this.v = T5(T57, "un2", O05);
                                        }
                                    } else {
                                        jlbVar2 = jlbVar;
                                        if (!(sibVar instanceof qkb)) {
                                            if (sibVar instanceof tib) {
                                                this.v = T5(md6.L0(jlbVar2.megagroup ? 2131750944 : 2131750949), "un1", w8dVar);
                                                a9cVar2 = new lgc();
                                                a9cVar2.out = false;
                                                a9cVar2.unread = false;
                                                umc umcVar = new umc();
                                                a9cVar2.from_id = umcVar;
                                                umcVar.user_id = ribVar.user_id;
                                                a9cVar2.peer_id = qmcVar;
                                                a9cVar2.date = ribVar.date;
                                                tib tibVar = (tib) ribVar.action;
                                                a9cVar2.message = tibVar.new_value;
                                                if (TextUtils.isEmpty(tibVar.prev_value)) {
                                                    str2 = str;
                                                    a9cVar2.media = new nec();
                                                } else {
                                                    ifc ifcVar = new ifc();
                                                    a9cVar2.media = ifcVar;
                                                    ifcVar.webpage = new hdd();
                                                    xcd xcdVar2 = a9cVar2.media.webpage;
                                                    xcdVar2.flags = 10;
                                                    str2 = str;
                                                    xcdVar2.display_url = str2;
                                                    xcdVar2.url = str2;
                                                    xcdVar2.site_name = md6.L0(2131750890);
                                                    a9cVar2.media.webpage.description = ((tib) ribVar.action).prev_value;
                                                }
                                                ribVar2 = ribVar;
                                                str = str2;
                                            } else {
                                                if (sibVar instanceof TLRPC.TL_channelAdminLogEventActionChangeTheme) {
                                                    this.v = T5(md6.L0(jlbVar2.megagroup ? 2131750942 : 2131750947), "un1", w8dVar);
                                                    a9cVar = new lgc();
                                                    a9cVar.out = false;
                                                    a9cVar.unread = false;
                                                    umc umcVar2 = new umc();
                                                    a9cVar.from_id = umcVar2;
                                                    umcVar2.user_id = ribVar.user_id;
                                                    a9cVar.peer_id = qmcVar;
                                                    a9cVar.date = ribVar.date;
                                                    TLRPC.TL_channelAdminLogEventActionChangeTheme tL_channelAdminLogEventActionChangeTheme = (TLRPC.TL_channelAdminLogEventActionChangeTheme) ribVar.action;
                                                    a9cVar.message = tL_channelAdminLogEventActionChangeTheme.new_value;
                                                    if (TextUtils.isEmpty(tL_channelAdminLogEventActionChangeTheme.prev_value)) {
                                                        a9cVar.media = new nec();
                                                    } else {
                                                        ifc ifcVar2 = new ifc();
                                                        a9cVar.media = ifcVar2;
                                                        ifcVar2.webpage = new hdd();
                                                        xcd xcdVar3 = a9cVar.media.webpage;
                                                        xcdVar3.flags = 10;
                                                        xcdVar3.display_url = str;
                                                        xcdVar3.url = str;
                                                        xcdVar3.site_name = md6.L0(2131750889);
                                                        a9cVar.media.webpage.description = ((TLRPC.TL_channelAdminLogEventActionChangeTheme) ribVar.action).prev_value;
                                                    }
                                                } else if (sibVar instanceof hjb) {
                                                    String str5 = ((hjb) sibVar).new_value;
                                                    boolean isEmpty = TextUtils.isEmpty(str5);
                                                    boolean z9 = jlbVar2.megagroup;
                                                    if (isEmpty) {
                                                        this.v = T5(md6.L0(z9 ? 2131750856 : 2131750859), "un1", w8dVar);
                                                    } else {
                                                        this.v = T5(md6.L0(z9 ? 2131750981 : 2131750995), "un1", w8dVar);
                                                    }
                                                    a9c lgcVar3 = new lgc();
                                                    lgcVar3.out = false;
                                                    lgcVar3.unread = false;
                                                    umc umcVar3 = new umc();
                                                    lgcVar3.from_id = umcVar3;
                                                    umcVar3.user_id = ribVar.user_id;
                                                    lgcVar3.peer_id = qmcVar;
                                                    lgcVar3.date = ribVar.date;
                                                    if (TextUtils.isEmpty(str5)) {
                                                        lgcVar3.message = str;
                                                    } else {
                                                        lgcVar3.message = tm6.r(rd7.w1(i).S2, "/", str5, new StringBuilder("https://"));
                                                    }
                                                    ydc ydcVar = new ydc();
                                                    ydcVar.offset = 0;
                                                    ydcVar.length = lgcVar3.message.length();
                                                    lgcVar3.entities.add(ydcVar);
                                                    if (TextUtils.isEmpty(((hjb) ribVar.action).prev_value)) {
                                                        lgcVar3.media = new nec();
                                                    } else {
                                                        ifc ifcVar3 = new ifc();
                                                        lgcVar3.media = ifcVar3;
                                                        ifcVar3.webpage = new hdd();
                                                        xcd xcdVar4 = lgcVar3.media.webpage;
                                                        xcdVar4.flags = 10;
                                                        xcdVar4.display_url = str;
                                                        xcdVar4.url = str;
                                                        xcdVar4.site_name = md6.L0(2131750888);
                                                        lgcVar3.media.webpage.description = "https://" + rd7.w1(i).S2 + "/" + ((hjb) ribVar.action).prev_value;
                                                    }
                                                    str = str;
                                                    ribVar2 = ribVar;
                                                    a9cVar2 = lgcVar3;
                                                } else {
                                                    if (sibVar instanceof pjb) {
                                                        a9c lgcVar4 = new lgc();
                                                        lgcVar4.out = false;
                                                        lgcVar4.unread = false;
                                                        lgcVar4.peer_id = qmcVar;
                                                        lgcVar4.date = ribVar.date;
                                                        pjb pjbVar = (pjb) ribVar.action;
                                                        a9c a9cVar6 = pjbVar.new_message;
                                                        a9c a9cVar7 = pjbVar.prev_message;
                                                        if (a9cVar7 != null) {
                                                            lgcVar4.reply_to = a9cVar7.reply_to;
                                                            lgcVar4.id = a9cVar7.id;
                                                        } else if (a9cVar6 != null) {
                                                            lgcVar4.reply_to = a9cVar6.reply_to;
                                                            lgcVar4.id = a9cVar6.id;
                                                        }
                                                        if (a9cVar6 == null || (ylcVar = a9cVar6.from_id) == null) {
                                                            umc umcVar4 = new umc();
                                                            lgcVar4.from_id = umcVar4;
                                                            umcVar4.user_id = ribVar.user_id;
                                                        } else {
                                                            lgcVar4.from_id = ylcVar;
                                                        }
                                                        if (s1(a9cVar6) == null || (s1(a9cVar6) instanceof nec) || (s1(a9cVar6) instanceof ifc)) {
                                                            this.v = T5(md6.L0(2131750937), "un1", w8dVar);
                                                            if (a9cVar6.action instanceof tac) {
                                                                a9cVar6.media = new nec();
                                                                lgcVar4 = a9cVar6;
                                                            } else {
                                                                lgcVar4.message = a9cVar6.message;
                                                                lgcVar4.entities = a9cVar6.entities;
                                                                ifc ifcVar4 = new ifc();
                                                                lgcVar4.media = ifcVar4;
                                                                ifcVar4.webpage = new hdd();
                                                                lgcVar4.media.webpage.site_name = md6.L0(2131750893);
                                                                boolean isEmpty2 = TextUtils.isEmpty(a9cVar7.message);
                                                                fec fecVar2 = lgcVar4.media;
                                                                if (isEmpty2) {
                                                                    fecVar2.webpage.description = md6.L0(2131750894);
                                                                } else {
                                                                    fecVar2.webpage.description = a9cVar7.message;
                                                                    arrayList2 = a9cVar7.entities;
                                                                    lgcVar4.reply_markup = a9cVar6.reply_markup;
                                                                    xcdVar = lgcVar4.media.webpage;
                                                                    if (xcdVar != null) {
                                                                        xcdVar.flags = 10;
                                                                        xcdVar.display_url = str;
                                                                        xcdVar.url = str;
                                                                    }
                                                                    str = str;
                                                                    a9cVar2 = lgcVar4;
                                                                    ribVar2 = ribVar;
                                                                    arrayList3 = arrayList2;
                                                                }
                                                            }
                                                            arrayList2 = null;
                                                            lgcVar4.reply_markup = a9cVar6.reply_markup;
                                                            xcdVar = lgcVar4.media.webpage;
                                                            if (xcdVar != null) {
                                                            }
                                                            str = str;
                                                            a9cVar2 = lgcVar4;
                                                            ribVar2 = ribVar;
                                                            arrayList3 = arrayList2;
                                                        } else {
                                                            boolean equals = TextUtils.equals(a9cVar6.message, a9cVar7.message);
                                                            fec s1 = s1(a9cVar6);
                                                            fec s12 = s1(a9cVar7);
                                                            if (s12 == null) {
                                                                i3 = 2131750894;
                                                                z4 = false;
                                                                z5 = true;
                                                            } else {
                                                                if (s1.getClass() == s12.getClass()) {
                                                                    TLRPC.Photo photo2 = s1.photo;
                                                                    if (photo2 == null || (photo = s12.photo) == null) {
                                                                        i3 = 2131750894;
                                                                        fecVar = s1;
                                                                    } else {
                                                                        i3 = 2131750894;
                                                                        fecVar = photo2.id == photo.id ? s1 : fecVar;
                                                                    }
                                                                    if (fecVar.document == null || s12.document == null || s1(a9cVar6).document.id == s12.document.id) {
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
                                                                this.v = T5(md6.L0(2131750999), "un1", w8dVar);
                                                            } else if (z4 && !equals) {
                                                                this.v = T5(md6.L0(2131750938), "un1", w8dVar);
                                                            } else if (equals) {
                                                                this.v = T5(md6.L0(2131750939), "un1", w8dVar);
                                                            } else {
                                                                this.v = T5(md6.L0(2131750950), "un1", w8dVar);
                                                            }
                                                            fec s13 = s1(a9cVar6);
                                                            lgcVar4.media = s13;
                                                            if (!equals) {
                                                                s13.webpage = new hdd();
                                                                lgcVar4.media.webpage.site_name = md6.L0(2131750895);
                                                                boolean isEmpty3 = TextUtils.isEmpty(a9cVar7.message);
                                                                fec fecVar3 = lgcVar4.media;
                                                                if (isEmpty3) {
                                                                    fecVar3.webpage.description = md6.L0(i3);
                                                                } else {
                                                                    fecVar3.webpage.description = a9cVar7.message;
                                                                    arrayList2 = a9cVar7.entities;
                                                                    lgcVar4.reply_markup = a9cVar6.reply_markup;
                                                                    xcdVar = lgcVar4.media.webpage;
                                                                    if (xcdVar != null) {
                                                                    }
                                                                    str = str;
                                                                    a9cVar2 = lgcVar4;
                                                                    ribVar2 = ribVar;
                                                                    arrayList3 = arrayList2;
                                                                }
                                                            }
                                                            arrayList2 = null;
                                                            lgcVar4.reply_markup = a9cVar6.reply_markup;
                                                            xcdVar = lgcVar4.media.webpage;
                                                            if (xcdVar != null) {
                                                            }
                                                            str = str;
                                                            a9cVar2 = lgcVar4;
                                                            ribVar2 = ribVar;
                                                            arrayList3 = arrayList2;
                                                        }
                                                        a9cVar3 = this.k;
                                                        if (a9cVar3 == null) {
                                                            a9cVar3 = new ogc();
                                                            this.k = a9cVar3;
                                                        }
                                                        a9cVar3.message = this.v.toString();
                                                        this.k.from_id = new umc();
                                                        a9c a9cVar8 = this.k;
                                                        a9cVar8.from_id.user_id = ribVar2.user_id;
                                                        a9cVar8.date = ribVar2.date;
                                                        int i17 = iArr[0];
                                                        iArr[0] = i17 + 1;
                                                        a9cVar8.id = i17;
                                                        this.T = ribVar2.id;
                                                        a9cVar8.out = false;
                                                        a9cVar8.peer_id = new qmc();
                                                        a9c a9cVar9 = this.k;
                                                        a9cVar9.peer_id.channel_id = jlbVar2.id;
                                                        a9cVar9.unread = false;
                                                        MediaController x = MediaController.x();
                                                        this.d3 = null;
                                                        a9cVar4 = !(a9cVar2 instanceof mgc) ? null : a9cVar2;
                                                        if (a9cVar4 == null) {
                                                            a9cVar4.out = false;
                                                            a9cVar4.realId = a9cVar4.id;
                                                            int i18 = iArr[0];
                                                            iArr[0] = i18 + 1;
                                                            a9cVar4.id = i18;
                                                            a9cVar4.flags &= -32769;
                                                            a9cVar4.dialog_id = -jlbVar2.id;
                                                            if (ribVar2.action instanceof mjb) {
                                                                i6 = a9cVar4.date;
                                                                a9cVar4.date = ribVar2.date;
                                                            } else {
                                                                i6 = 0;
                                                            }
                                                            n57 n57Var = new n57(this.K1, a9cVar4, (AbstractMap) null, (AbstractMap) null, true, true, this.T);
                                                            n57Var.V = i6;
                                                            n57Var.L1 = ribVar2;
                                                            s92 s92Var = n57Var.U;
                                                            s92 s92Var2 = s92.y;
                                                            if (s92Var != s92Var2) {
                                                                if (x.H(n57Var)) {
                                                                    n57 n57Var2 = x.y0;
                                                                    n57Var.b0 = n57Var2.b0;
                                                                    n57Var.i0 = n57Var2.i0;
                                                                }
                                                                str3 = str;
                                                                P(this.K1, ribVar2, arrayList, hashMap, z);
                                                                if (z) {
                                                                    arrayList.add(0, n57Var);
                                                                } else {
                                                                    arrayList.add(arrayList.size() - 1, n57Var);
                                                                }
                                                            } else {
                                                                str3 = str;
                                                                this.U = s92Var2;
                                                            }
                                                            if (arrayList3 != null) {
                                                                n57Var.B1 = arrayList3;
                                                                iArr2 = null;
                                                                n57Var.y = null;
                                                                n57Var.p0();
                                                                if ((ribVar2.action instanceof mjb) || this.U == s92.y) {
                                                                    return;
                                                                }
                                                                P(this.K1, ribVar2, arrayList, hashMap, z);
                                                                if (z) {
                                                                    arrayList.add(0, this);
                                                                } else {
                                                                    arrayList.add(arrayList.size() - 1, this);
                                                                }
                                                                if (this.v == null) {
                                                                    this.v = str3;
                                                                }
                                                                TextPaint textPaint = s1(this.k) instanceof oec ? eve.r2 : eve.i2;
                                                                int[] iArr3 = i() ? new int[1] : iArr2;
                                                                CharSequence o = lw3.o(this.v, textPaint.getFontMetricsInt(), iArr3);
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
                                                                    n57 n57Var3 = x.y0;
                                                                    this.b0 = n57Var3.b0;
                                                                    this.i0 = n57Var3.i0;
                                                                }
                                                                o0(w8dVar);
                                                                this.S1 = true;
                                                                s0(false);
                                                                K();
                                                                return;
                                                            }
                                                        } else {
                                                            str3 = str;
                                                        }
                                                        iArr2 = null;
                                                        if (ribVar2.action instanceof mjb) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    if (sibVar instanceof yib) {
                                                        a5c a5cVar = ((yib) sibVar).new_stickerset;
                                                        if (a5cVar == null || (a5cVar instanceof j5c)) {
                                                            this.v = T5(md6.L0(2131750857), "un1", w8dVar);
                                                        } else {
                                                            this.v = T5(md6.L0(2131750990), "un1", w8dVar);
                                                        }
                                                    } else if (sibVar instanceof fjb) {
                                                        a5c a5cVar2 = ((fjb) sibVar).new_stickerset;
                                                        if (a5cVar2 == null || (a5cVar2 instanceof j5c)) {
                                                            this.v = T5(md6.L0(2131750852), "un1", w8dVar);
                                                        } else {
                                                            this.v = T5(md6.L0(2131750972), "un1", w8dVar);
                                                        }
                                                    } else if (sibVar instanceof bjb) {
                                                        ykb ykbVar = ((bjb) sibVar).new_value;
                                                        if (ykbVar instanceof alb) {
                                                            this.v = T5(md6.L0(2131750853), "un1", w8dVar);
                                                        } else {
                                                            this.v = T5(md6.Y(2131750978, "EventLogChangedLocation", ((zkb) ykbVar).address), "un1", w8dVar);
                                                        }
                                                    } else if (sibVar instanceof tkb) {
                                                        int i19 = ((tkb) sibVar).new_value;
                                                        if (i19 == 0) {
                                                            this.v = T5(md6.L0(2131750816), "un1", w8dVar);
                                                        } else {
                                                            this.v = T5(md6.Z(2131750815, i19 < 60 ? md6.G(i19, "Seconds", new Object[0]) : i19 < 3600 ? md6.G(i19 / 60, "Minutes", new Object[0]) : md6.G((i19 / 60) / 60, "Hours", new Object[0])), "un1", w8dVar);
                                                        }
                                                    } else if (sibVar instanceof lkb) {
                                                        this.v = T5(md6.L0(((lkb) sibVar).new_value ? 2131750825 : 2131750826), "un1", w8dVar);
                                                    } else if (sibVar instanceof ikb) {
                                                        if (!lc2.T(jlbVar2) || (jlbVar2.megagroup && !jlbVar2.gigagroup)) {
                                                            this.v = T5(md6.L0(2131750832), "un1", w8dVar);
                                                        } else {
                                                            this.v = T5(md6.L0(2131750833), "un1", w8dVar);
                                                        }
                                                    } else if (sibVar instanceof ojb) {
                                                        if (!lc2.T(jlbVar2) || (jlbVar2.megagroup && !jlbVar2.gigagroup)) {
                                                            this.v = T5(md6.L0(2131750931), "un1", w8dVar);
                                                        } else {
                                                            this.v = T5(md6.L0(2131750932), "un1", w8dVar);
                                                        }
                                                    } else if (sibVar instanceof akb) {
                                                        long G13 = G1(((akb) sibVar).participant.peer);
                                                        TLObject b24 = G13 > 0 ? rd7.w1(i).b2(Long.valueOf(G13)) : rd7.w1(i).O0(Long.valueOf(-G13));
                                                        CharSequence T58 = T5(md6.L0(2131750811), "un1", w8dVar);
                                                        this.v = T58;
                                                        this.v = T5(T58, "un2", b24);
                                                    } else if (sibVar instanceof ekb) {
                                                        long G14 = G1(((ekb) sibVar).participant.peer);
                                                        TLObject b25 = G14 > 0 ? rd7.w1(i).b2(Long.valueOf(G14)) : rd7.w1(i).O0(Long.valueOf(-G14));
                                                        CharSequence T59 = T5(md6.L0(2131750809), "un1", w8dVar);
                                                        this.v = T59;
                                                        this.v = T5(T59, "un2", b25);
                                                    } else if (sibVar instanceof nkb) {
                                                        if (((nkb) sibVar).join_muted) {
                                                            this.v = T5(md6.L0(2131750810), "un1", w8dVar);
                                                        } else {
                                                            this.v = T5(md6.L0(2131750812), "un1", w8dVar);
                                                        }
                                                    } else if (sibVar instanceof xjb) {
                                                        xjb xjbVar = (xjb) sibVar;
                                                        if (xjbVar.via_chatlist) {
                                                            this.v = T5(md6.L0(lc2.V(jlbVar2) ? 2131754607 : 2131754605), "un1", w8dVar);
                                                        } else {
                                                            this.v = T5(md6.L0(lc2.V(jlbVar2) ? 2131754608 : 2131754606), "un1", w8dVar);
                                                        }
                                                        cvb cvbVar = xjbVar.invite;
                                                        if (cvbVar != null && !TextUtils.isEmpty(cvbVar.link)) {
                                                            this.v = TextUtils.concat(this.v, " ", xjbVar.invite.link);
                                                        }
                                                    } else if (sibVar instanceof pkb) {
                                                        pkb pkbVar = (pkb) sibVar;
                                                        boolean z10 = lc2.T(jlbVar2) && !jlbVar2.megagroup;
                                                        if (pkbVar.new_value) {
                                                            if (z10) {
                                                                this.v = T5(md6.L0(2131754642), "un1", w8dVar);
                                                            } else {
                                                                this.v = T5(md6.L0(2131754641), "un1", w8dVar);
                                                            }
                                                        } else if (z10) {
                                                            this.v = T5(md6.L0(2131754644), "un1", w8dVar);
                                                        } else {
                                                            this.v = T5(md6.L0(2131754643), "un1", w8dVar);
                                                        }
                                                    } else if (sibVar instanceof rjb) {
                                                        CharSequence T510 = T5(md6.Z(2131754647, new Object[0]), "un1", w8dVar);
                                                        this.v = T510;
                                                        this.v = T5(T510, "un2", ((rjb) sibVar).invite);
                                                    } else if (sibVar instanceof tjb) {
                                                        tjb tjbVar = (tjb) sibVar;
                                                        CharSequence T511 = T5(md6.Z(2131754561, tjbVar.invite.link), "un1", w8dVar);
                                                        this.v = T511;
                                                        this.v = T5(T511, "un2", tjbVar.invite);
                                                    } else if (sibVar instanceof sjb) {
                                                        sjb sjbVar = (sjb) sibVar;
                                                        String str6 = sjbVar.prev_invite.link;
                                                        if (str6 == null || !str6.equals(sjbVar.new_invite.link)) {
                                                            T52 = T5(md6.Z(2131754646, new Object[0]), "un1", w8dVar);
                                                            this.v = T52;
                                                        } else {
                                                            T52 = T5(md6.Z(2131754645, new Object[0]), "un1", w8dVar);
                                                            this.v = T52;
                                                        }
                                                        CharSequence T512 = T5(T52, "un2", sjbVar.prev_invite);
                                                        this.v = T512;
                                                        this.v = T5(T512, "un3", sjbVar.new_invite);
                                                    } else if (sibVar instanceof fkb) {
                                                        long G15 = G1(((fkb) sibVar).participant.peer);
                                                        TLObject b26 = G15 > 0 ? rd7.w1(i).b2(Long.valueOf(G15)) : rd7.w1(i).O0(Long.valueOf(-G15));
                                                        double H = lc2.H(r10.participant) / 100.0d;
                                                        CharSequence T513 = T5(md6.Y(2131754494, "ActionVolumeChanged", Integer.valueOf((int) (H > 0.0d ? Math.max(H, 1.0d) : 0.0d))), "un1", w8dVar);
                                                        this.v = T513;
                                                        this.v = T5(T513, "un2", b26);
                                                    } else if (sibVar instanceof zib) {
                                                        boolean z11 = jlbVar2.megagroup;
                                                        int i20 = ((zib) sibVar).new_value;
                                                        if (z11) {
                                                            if (i20 == 0) {
                                                                this.v = T5(md6.L0(2131754531), "un1", w8dVar);
                                                            } else {
                                                                if (i20 > 86400) {
                                                                    c = 0;
                                                                    G = md6.G(i20 / 86400, "Days", new Object[0]);
                                                                } else {
                                                                    c = 0;
                                                                    G = i20 >= 3600 ? md6.G(i20 / 3600, "Hours", new Object[0]) : i20 >= 60 ? md6.G(i20 / 60, "Minutes", new Object[0]) : md6.G(i20, "Seconds", new Object[0]);
                                                                }
                                                                Object[] objArr = new Object[1];
                                                                objArr[c] = G;
                                                                this.v = T5(md6.Z(2131754534, objArr), "un1", w8dVar);
                                                            }
                                                        } else if (i20 != 0) {
                                                            this.v = md6.Y(2131754533, "ActionTTLChannelChanged", md6.c0(i20));
                                                        } else {
                                                            this.v = md6.L0(2131754532);
                                                        }
                                                    } else if (sibVar instanceof yjb) {
                                                        yjb yjbVar = (yjb) sibVar;
                                                        cvb cvbVar2 = yjbVar.invite;
                                                        if ((cvbVar2 == null || !"https://t.me/+PublicChat".equals(cvbVar2.link)) && !(yjbVar.invite instanceof gvb)) {
                                                            CharSequence T514 = T5(md6.L0(2131748710), "un1", w8dVar);
                                                            this.v = T514;
                                                            CharSequence T515 = T5(T514, "un2", yjbVar.invite);
                                                            this.v = T515;
                                                            this.v = T5(T515, "un3", rd7.w1(i).b2(Long.valueOf(yjbVar.approved_by)));
                                                        } else {
                                                            CharSequence T516 = T5(md6.L0(2131748709), "un1", w8dVar);
                                                            this.v = T516;
                                                            this.v = T5(T516, "un2", rd7.w1(i).b2(Long.valueOf(yjbVar.approved_by)));
                                                        }
                                                    } else if (sibVar instanceof hkb) {
                                                        a9cVar = ((hkb) sibVar).message;
                                                        this.v = T5(md6.L0(2131750834), "un1", w8dVar);
                                                    } else if (sibVar instanceof ujb) {
                                                        ujb ujbVar = (ujb) sibVar;
                                                        if (ujbVar.user_id != ribVar.user_id) {
                                                            w8d b27 = rd7.w1(i).b2(Long.valueOf(ujbVar.user_id));
                                                            if (!TextUtils.isEmpty(ujbVar.prev_rank) && !TextUtils.isEmpty(ujbVar.new_rank)) {
                                                                String Z = md6.Z(2131750864, ujbVar.prev_rank, ujbVar.new_rank);
                                                                this.v = Z;
                                                                CharSequence T517 = T5(Z, "un1", w8dVar);
                                                                this.v = T517;
                                                                this.v = T5(T517, "un2", b27);
                                                            } else if (!TextUtils.isEmpty(ujbVar.prev_rank) || TextUtils.isEmpty(ujbVar.new_rank)) {
                                                                String Z2 = md6.Z(2131750863, ujbVar.prev_rank);
                                                                this.v = Z2;
                                                                CharSequence T518 = T5(Z2, "un1", w8dVar);
                                                                this.v = T518;
                                                                this.v = T5(T518, "un2", b27);
                                                            } else {
                                                                String Z3 = md6.Z(2131750865, ujbVar.new_rank);
                                                                this.v = Z3;
                                                                CharSequence T519 = T5(Z3, "un1", w8dVar);
                                                                this.v = T519;
                                                                this.v = T5(T519, "un2", b27);
                                                            }
                                                        } else if (!TextUtils.isEmpty(ujbVar.prev_rank) && !TextUtils.isEmpty(ujbVar.new_rank)) {
                                                            String Z4 = md6.Z(2131750861, ujbVar.prev_rank, ujbVar.new_rank);
                                                            this.v = Z4;
                                                            this.v = T5(Z4, "un1", w8dVar);
                                                        } else if (!TextUtils.isEmpty(ujbVar.prev_rank) || TextUtils.isEmpty(ujbVar.new_rank)) {
                                                            String Z5 = md6.Z(2131750860, ujbVar.prev_rank);
                                                            this.v = Z5;
                                                            this.v = T5(Z5, "un1", w8dVar);
                                                        } else {
                                                            String Z6 = md6.Z(2131750862, ujbVar.new_rank);
                                                            this.v = Z6;
                                                            this.v = T5(Z6, "un1", w8dVar);
                                                        }
                                                    } else if (sibVar instanceof uib) {
                                                        uib uibVar = (uib) sibVar;
                                                        boolean z12 = (uibVar.prev_value instanceof iob) && (uibVar.new_value instanceof iob);
                                                        CharSequence f2 = f2(uibVar.new_value);
                                                        if (z12) {
                                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(T5(md6.Z(2131754574, "**new**"), "un1", w8dVar));
                                                            int indexOf = spannableStringBuilder.toString().indexOf("**new**");
                                                            if (indexOf > 0) {
                                                                spannableStringBuilder.replace(indexOf, indexOf + 7, f2);
                                                            }
                                                            this.v = spannableStringBuilder;
                                                        } else {
                                                            CharSequence f22 = f2(uibVar.prev_value);
                                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(T5(md6.Z(2131754575, "**old**", "**new**"), "un1", w8dVar));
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
                                                    } else if (sibVar instanceof ijb) {
                                                        ijb ijbVar = (ijb) sibVar;
                                                        ArrayList<String> arrayList4 = ijbVar.prev_value;
                                                        ArrayList<String> arrayList5 = ijbVar.new_value;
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
                                                                    this.v = T5(md6.Y(2131750964, "EventLogDeactivatedUsername", "@".concat(str7)), "un1", w8dVar);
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
                                                                    this.v = T5(md6.Y(2131751001, "EventLogActivatedUsername", "@".concat(str9)), "un1", w8dVar);
                                                                }
                                                            }
                                                        }
                                                        if (this.v == null) {
                                                            this.v = T5(md6.Y(2131750996, "EventLogChangeUsernames", o2(arrayList4), o2(arrayList5)), "un1", w8dVar);
                                                        }
                                                    } else if (sibVar instanceof mkb) {
                                                        if (((mkb) sibVar).new_value) {
                                                            this.v = T5(md6.Y(2131750828, "EventLogSwitchToForum", new Object[0]), "un1", w8dVar);
                                                        } else {
                                                            this.v = T5(md6.Y(2131750827, "EventLogSwitchToGroup", new Object[0]), "un1", w8dVar);
                                                        }
                                                    } else if (sibVar instanceof kjb) {
                                                        CharSequence T520 = T5(md6.Y(2131750965, "EventLogCreateTopic", new Object[0]), "un1", w8dVar);
                                                        this.v = T520;
                                                        this.v = T5(T520, "un2", ((kjb) sibVar).topic);
                                                    } else if (sibVar instanceof qjb) {
                                                        qjb qjbVar = (qjb) sibVar;
                                                        if (tm6.y(qjbVar.prev_topic) && tm6.y(qjbVar.new_topic)) {
                                                            boolean z13 = qjbVar.prev_topic.hidden;
                                                            boolean z14 = qjbVar.new_topic.hidden;
                                                            if (z13 != z14) {
                                                                this.v = T5(md6.L0(z14 ? 2131743370 : 2131743356), "%s", w8dVar);
                                                            }
                                                        }
                                                        if (tm6.y(qjbVar.prev_topic) && tm6.y(qjbVar.new_topic)) {
                                                            boolean z15 = qjbVar.prev_topic.closed;
                                                            boolean z16 = qjbVar.new_topic.closed;
                                                            if (z15 != z16) {
                                                                if (z16) {
                                                                    T5 = T5(md6.L0(2131750966), "%s", w8dVar);
                                                                    this.v = T5;
                                                                } else {
                                                                    T5 = T5(md6.L0(2131750848), "%s", w8dVar);
                                                                    this.v = T5;
                                                                }
                                                                this.v = T5(T5, "un2", qjbVar.new_topic);
                                                            }
                                                        }
                                                        CharSequence T521 = T5(md6.L0(2131750951), "un1", w8dVar);
                                                        this.v = T521;
                                                        CharSequence T522 = T5(T521, "un2", qjbVar.prev_topic);
                                                        this.v = T522;
                                                        this.v = T5(T522, "un3", qjbVar.new_topic);
                                                    } else if (sibVar instanceof njb) {
                                                        CharSequence T523 = T5(md6.L0(2131750962), "un1", w8dVar);
                                                        this.v = T523;
                                                        this.v = T5(T523, "un2", ((njb) sibVar).topic);
                                                    } else if (sibVar instanceof gkb) {
                                                        gkb gkbVar = (gkb) sibVar;
                                                        if (tm6.y(gkbVar.new_topic) && gkbVar.new_topic.pinned) {
                                                            CharSequence T524 = T5(md6.Y(2131750892, "EventLogPinTopic", new Object[0]), "un1", w8dVar);
                                                            this.v = T524;
                                                            this.v = T5(T524, "un2", gkbVar.new_topic);
                                                        } else {
                                                            CharSequence T525 = T5(md6.Y(2131750814, "EventLogUnpinTopic", new Object[0]), "un1", w8dVar);
                                                            this.v = T525;
                                                            this.v = T5(T525, "un2", gkbVar.new_topic);
                                                        }
                                                    } else if (sibVar instanceof kkb) {
                                                        this.v = T5(((kkb) sibVar).new_value ? md6.L0(2131750933) : md6.L0(2131750952), "un1", w8dVar);
                                                    } else if (sibVar instanceof wib) {
                                                        boolean V = lc2.V(jlbVar2);
                                                        wib wibVar = (wib) ribVar.action;
                                                        int i23 = V ? 2131750994 : 2131750993;
                                                        int i24 = wibVar.prev_value;
                                                        int[][] iArr4 = md0.L;
                                                        this.v = T5(md6.Z(i23, md6.M0(new int[]{2131751935, 2131751940, 2131751931, 2131751941, 2131751942, 2131751943, 2131751936}[i24 % 7], null).toLowerCase(), md6.M0(new int[]{2131751935, 2131751940, 2131751931, 2131751941, 2131751942, 2131751943, 2131751936}[wibVar.new_value % 7], null).toLowerCase()), "un1", w8dVar);
                                                    } else if (sibVar instanceof cjb) {
                                                        boolean V2 = lc2.V(jlbVar2);
                                                        cjb cjbVar = (cjb) ribVar.action;
                                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(md6.L0(V2 ? 2131750976 : 2131750975));
                                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                                                        if ((cjbVar.prev_value.flags & 1) != 0) {
                                                            spannableStringBuilder4.append((CharSequence) "c");
                                                            str = str;
                                                            i2 = i;
                                                            z68 z68Var = new z68(false, i2, cjbVar.prev_value.color);
                                                            z68Var.a(pm.M(18.0f));
                                                            spannableStringBuilder4.setSpan(z68Var, spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                                        } else {
                                                            str = str;
                                                            i2 = i;
                                                        }
                                                        if ((cjbVar.prev_value.flags & 2) != 0) {
                                                            if (spannableStringBuilder4.length() > 0) {
                                                                spannableStringBuilder4.append((CharSequence) ", ");
                                                            }
                                                            spannableStringBuilder4.append((CharSequence) "e");
                                                            spannableStringBuilder4.setSpan(new pn(cjbVar.prev_value.background_emoji_id, eve.m2.getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                                        }
                                                        if (spannableStringBuilder4.length() == 0) {
                                                            spannableStringBuilder4.append((CharSequence) md6.L0(2131750936));
                                                        }
                                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                                        if ((cjbVar.new_value.flags & 1) != 0) {
                                                            spannableStringBuilder5.append((CharSequence) "c");
                                                            z68 z68Var2 = new z68(false, i2, cjbVar.new_value.color);
                                                            z68Var2.a(pm.M(18.0f));
                                                            spannableStringBuilder5.setSpan(z68Var2, spannableStringBuilder5.length() - 1, spannableStringBuilder5.length(), 33);
                                                        }
                                                        if ((cjbVar.new_value.flags & 2) != 0) {
                                                            if (spannableStringBuilder5.length() > 0) {
                                                                spannableStringBuilder5.append((CharSequence) ", ");
                                                            }
                                                            spannableStringBuilder5.append((CharSequence) "e");
                                                            spannableStringBuilder5.setSpan(new pn(cjbVar.new_value.background_emoji_id, eve.m2.getFontMetricsInt()), spannableStringBuilder5.length() - 1, spannableStringBuilder5.length(), 33);
                                                        }
                                                        if (spannableStringBuilder5.length() == 0) {
                                                            spannableStringBuilder5.append((CharSequence) md6.L0(2131750936));
                                                        }
                                                        this.v = T5(pm.L2(pm.L2(spannableStringBuilder3, spannableStringBuilder4, "%1$s"), spannableStringBuilder5, "%2$s"), "un1", w8dVar);
                                                    } else {
                                                        str = str;
                                                        if (sibVar instanceof ejb) {
                                                            boolean V3 = lc2.V(jlbVar);
                                                            ejb ejbVar = (ejb) ribVar.action;
                                                            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(md6.L0(V3 ? 2131750974 : 2131750973));
                                                            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                                            if ((ejbVar.prev_value.flags & 1) != 0) {
                                                                spannableStringBuilder7.append((CharSequence) "c");
                                                                z68 z68Var3 = new z68(true, i, ejbVar.prev_value.color);
                                                                z68Var3.a(pm.M(18.0f));
                                                                spannableStringBuilder7.setSpan(z68Var3, spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                                            }
                                                            if ((ejbVar.prev_value.flags & 2) != 0) {
                                                                if (spannableStringBuilder7.length() > 0) {
                                                                    spannableStringBuilder7.append((CharSequence) ", ");
                                                                }
                                                                spannableStringBuilder7.append((CharSequence) "e");
                                                                spannableStringBuilder7.setSpan(new pn(ejbVar.prev_value.background_emoji_id, eve.m2.getFontMetricsInt()), spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                                            }
                                                            if (spannableStringBuilder7.length() == 0) {
                                                                spannableStringBuilder7.append((CharSequence) md6.L0(2131750936));
                                                            }
                                                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                            if ((ejbVar.new_value.flags & 1) != 0) {
                                                                spannableStringBuilder8.append((CharSequence) "c");
                                                                z68 z68Var4 = new z68(true, i, ejbVar.new_value.color);
                                                                z68Var4.a(pm.M(18.0f));
                                                                spannableStringBuilder8.setSpan(z68Var4, spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                            }
                                                            if ((ejbVar.new_value.flags & 2) != 0) {
                                                                if (spannableStringBuilder8.length() > 0) {
                                                                    spannableStringBuilder8.append((CharSequence) ", ");
                                                                }
                                                                spannableStringBuilder8.append((CharSequence) "e");
                                                                spannableStringBuilder8.setSpan(new pn(ejbVar.new_value.background_emoji_id, eve.m2.getFontMetricsInt()), spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                            }
                                                            if (spannableStringBuilder8.length() == 0) {
                                                                spannableStringBuilder8.append((CharSequence) md6.L0(2131750936));
                                                            }
                                                            this.v = T5(pm.L2(pm.L2(spannableStringBuilder6, spannableStringBuilder7, "%1$s"), spannableStringBuilder8, "%2$s"), "un1", w8dVar);
                                                        } else {
                                                            if (sibVar instanceof xib) {
                                                                boolean V4 = lc2.V(jlbVar);
                                                                ribVar2 = ribVar;
                                                                xib xibVar = (xib) ribVar2.action;
                                                                if (xibVar.prev_value instanceof aub) {
                                                                    spannableString3 = new SpannableString(md6.L0(2131750936));
                                                                    z2 = true;
                                                                } else {
                                                                    spannableString3 = new SpannableString("e");
                                                                    spannableString3.setSpan(new pn(pth.f(xibVar.prev_value), eve.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    z2 = false;
                                                                }
                                                                int g = pth.g(xibVar.new_value);
                                                                if (xibVar.new_value instanceof aub) {
                                                                    spannableString4 = new SpannableString(md6.L0(2131750936));
                                                                } else {
                                                                    SpannableString spannableString5 = new SpannableString("e");
                                                                    spannableString5.setSpan(new pn(pth.f(xibVar.new_value), eve.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    spannableString4 = spannableString5;
                                                                }
                                                                SpannableStringBuilder L2 = pm.L2(pm.L2(new SpannableStringBuilder(md6.L0(z2 ? g != 0 ? V4 ? 2131750988 : 2131750987 : V4 ? 2131750989 : 2131750982 : g != 0 ? V4 ? 2131750985 : 2131750984 : V4 ? 2131750986 : 2131750983)), spannableString3, "%1$s"), spannableString4, "%2$s");
                                                                this.v = T5(g != 0 ? pm.L2(L2, md6.c0((int) ((g - ribVar2.date) * 1.05f)), "%3$s") : L2, "un1", w8dVar);
                                                            } else {
                                                                ribVar2 = ribVar;
                                                                if (sibVar instanceof jjb) {
                                                                    jjb jjbVar = (jjb) sibVar;
                                                                    boolean V5 = lc2.V(jlbVar);
                                                                    mbd mbdVar = jjbVar.new_value;
                                                                    if ((mbdVar instanceof rbd) && mbdVar.id == 0 && mbdVar.settings == null) {
                                                                        this.v = T5(md6.L0(V5 ? 2131750850 : 2131750849), "un1", w8dVar);
                                                                    } else {
                                                                        ArrayList arrayList6 = new ArrayList();
                                                                        this.p0 = arrayList6;
                                                                        dsb dsbVar = jjbVar.new_value.document;
                                                                        if (dsbVar != null) {
                                                                            arrayList6.addAll(dsbVar.thumbs);
                                                                            this.n0 = jjbVar.new_value.document;
                                                                        }
                                                                        this.v = T5(md6.L0(V5 ? 2131750971 : 2131750970), "un1", w8dVar);
                                                                    }
                                                                } else if (sibVar instanceof vib) {
                                                                    boolean V6 = lc2.V(jlbVar);
                                                                    vib vibVar = (vib) ribVar2.action;
                                                                    this.v = T5(md6.L0(V6 ? 2131750992 : 2131750991), "un1", w8dVar);
                                                                    if (vibVar.prev_value == 0) {
                                                                        spannableString = new SpannableString(md6.L0(2131750936));
                                                                    } else {
                                                                        spannableString = new SpannableString("e");
                                                                        spannableString.setSpan(new pn(vibVar.prev_value, eve.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    }
                                                                    this.v = pm.L2(this.v, spannableString, "%1$s");
                                                                    if (vibVar.new_value == 0) {
                                                                        spannableString2 = new SpannableString(md6.L0(2131750936));
                                                                    } else {
                                                                        spannableString2 = new SpannableString("e");
                                                                        spannableString2.setSpan(new pn(vibVar.new_value, eve.m2.getFontMetricsInt()), 0, 1, 33);
                                                                    }
                                                                    this.v = pm.L2(this.v, spannableString2, "%2$s");
                                                                } else {
                                                                    this.v = "unsupported " + ribVar2.action;
                                                                }
                                                            }
                                                            jlbVar2 = jlbVar;
                                                        }
                                                    }
                                                    str = str;
                                                    ribVar2 = ribVar;
                                                }
                                                str = str;
                                                a9cVar2 = a9cVar;
                                                ribVar2 = ribVar;
                                            }
                                            arrayList3 = null;
                                            a9cVar3 = this.k;
                                            if (a9cVar3 == null) {
                                            }
                                            a9cVar3.message = this.v.toString();
                                            this.k.from_id = new umc();
                                            a9c a9cVar82 = this.k;
                                            a9cVar82.from_id.user_id = ribVar2.user_id;
                                            a9cVar82.date = ribVar2.date;
                                            int i172 = iArr[0];
                                            iArr[0] = i172 + 1;
                                            a9cVar82.id = i172;
                                            this.T = ribVar2.id;
                                            a9cVar82.out = false;
                                            a9cVar82.peer_id = new qmc();
                                            a9c a9cVar92 = this.k;
                                            a9cVar92.peer_id.channel_id = jlbVar2.id;
                                            a9cVar92.unread = false;
                                            MediaController x2 = MediaController.x();
                                            this.d3 = null;
                                            if (!(a9cVar2 instanceof mgc)) {
                                            }
                                            if (a9cVar4 == null) {
                                            }
                                            iArr2 = null;
                                            if (ribVar2.action instanceof mjb) {
                                            }
                                        } else if (((qkb) sibVar).new_value) {
                                            this.v = T5(md6.L0(2131750824), "un1", w8dVar);
                                        } else {
                                            this.v = T5(md6.L0(2131750823), "un1", w8dVar);
                                        }
                                    }
                                    ribVar2 = ribVar;
                                }
                                ribVar2 = ribVar;
                                jlbVar2 = jlbVar;
                            }
                        }
                        ribVar2 = ribVar;
                        jlbVar2 = jlbVar;
                        arrayList3 = null;
                        a9cVar3 = this.k;
                        if (a9cVar3 == null) {
                        }
                        a9cVar3.message = this.v.toString();
                        this.k.from_id = new umc();
                        a9c a9cVar822 = this.k;
                        a9cVar822.from_id.user_id = ribVar2.user_id;
                        a9cVar822.date = ribVar2.date;
                        int i1722 = iArr[0];
                        iArr[0] = i1722 + 1;
                        a9cVar822.id = i1722;
                        this.T = ribVar2.id;
                        a9cVar822.out = false;
                        a9cVar822.peer_id = new qmc();
                        a9c a9cVar922 = this.k;
                        a9cVar922.peer_id.channel_id = jlbVar2.id;
                        a9cVar922.unread = false;
                        MediaController x22 = MediaController.x();
                        this.d3 = null;
                        if (!(a9cVar2 instanceof mgc)) {
                        }
                        if (a9cVar4 == null) {
                        }
                        iArr2 = null;
                        if (ribVar2.action instanceof mjb) {
                        }
                    }
                    a9cVar2 = null;
                    arrayList3 = null;
                    a9cVar3 = this.k;
                    if (a9cVar3 == null) {
                    }
                    a9cVar3.message = this.v.toString();
                    this.k.from_id = new umc();
                    a9c a9cVar8222 = this.k;
                    a9cVar8222.from_id.user_id = ribVar2.user_id;
                    a9cVar8222.date = ribVar2.date;
                    int i17222 = iArr[0];
                    iArr[0] = i17222 + 1;
                    a9cVar8222.id = i17222;
                    this.T = ribVar2.id;
                    a9cVar8222.out = false;
                    a9cVar8222.peer_id = new qmc();
                    a9c a9cVar9222 = this.k;
                    a9cVar9222.peer_id.channel_id = jlbVar2.id;
                    a9cVar9222.unread = false;
                    MediaController x222 = MediaController.x();
                    this.d3 = null;
                    if (!(a9cVar2 instanceof mgc)) {
                    }
                    if (a9cVar4 == null) {
                    }
                    iArr2 = null;
                    if (ribVar2.action instanceof mjb) {
                    }
                }
            }
            lgc lgcVar5 = new lgc();
            this.k = lgcVar5;
            lgcVar5.realId = -1;
            long G16 = G1(channelParticipant.peer);
            w8d b28 = G16 > 0 ? rd7.w1(i).b2(Long.valueOf(G16)) : rd7.w1(i).b2(Long.valueOf(-G16));
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantCreator) || !(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                klb klbVar = channelParticipant.admin_rights;
                klb klbVar2 = channelParticipant2.admin_rights;
                klbVar = klbVar == null ? new klb() : klbVar;
                klbVar2 = klbVar2 == null ? new klb() : klbVar2;
                String L03 = klbVar2.other ? md6.L0(2131750872) : md6.L0(2131750887);
                StringBuilder sb5 = new StringBuilder(String.format(L03, n2(b28, this.k.entities, L03.indexOf("%1$s"))));
                sb5.append("\n");
                if (!TextUtils.equals(channelParticipant.rank, channelParticipant2.rank)) {
                    if (TextUtils.isEmpty(channelParticipant2.rank)) {
                        sb5.append("\n- ");
                        sb5.append(md6.L0(2131750868));
                    } else {
                        sb5.append("\n+ ");
                        sb5.append(md6.Y(2131750866, "EventLogPromotedTitle", channelParticipant2.rank));
                    }
                }
                if (klbVar.change_info != klbVar2.change_info) {
                    sb5.append('\n');
                    sb5.append(klbVar2.change_info ? '+' : '-');
                    sb5.append(' ');
                    jlbVar2 = jlbVar;
                    sb5.append(md6.L0(jlbVar2.megagroup ? 2131750882 : 2131750883));
                } else {
                    jlbVar2 = jlbVar;
                }
                if (!jlbVar2.megagroup) {
                    if (klbVar.post_messages != klbVar2.post_messages) {
                        sb5.append('\n');
                        tm6.x(sb5, klbVar2.post_messages ? '+' : '-', ' ', 2131750870);
                    }
                    if (klbVar.edit_messages != klbVar2.edit_messages) {
                        sb5.append('\n');
                        tm6.x(sb5, klbVar2.edit_messages ? '+' : '-', ' ', 2131750879);
                    }
                }
                if (klbVar.post_stories != klbVar2.post_stories) {
                    sb5.append('\n');
                    tm6.x(sb5, klbVar2.post_stories ? '+' : '-', ' ', 2131750869);
                }
                if (klbVar.edit_stories != klbVar2.edit_stories) {
                    sb5.append('\n');
                    tm6.x(sb5, klbVar2.edit_stories ? '+' : '-', ' ', 2131750877);
                }
                if (klbVar.delete_stories != klbVar2.delete_stories) {
                    sb5.append('\n');
                    tm6.x(sb5, klbVar2.delete_stories ? '+' : '-', ' ', 2131750880);
                }
                if (klbVar.delete_messages != klbVar2.delete_messages) {
                    sb5.append('\n');
                    tm6.x(sb5, klbVar2.delete_messages ? '+' : '-', ' ', 2131750881);
                }
                if (klbVar.add_admins != klbVar2.add_admins) {
                    sb5.append('\n');
                    tm6.x(sb5, klbVar2.add_admins ? '+' : '-', ' ', 2131750886);
                }
                if (klbVar.anonymous != klbVar2.anonymous) {
                    sb5.append('\n');
                    tm6.x(sb5, klbVar2.anonymous ? '+' : '-', ' ', 2131750867);
                }
                if (jlbVar2.megagroup) {
                    if (klbVar.ban_users != klbVar2.ban_users) {
                        sb5.append('\n');
                        tm6.x(sb5, klbVar2.ban_users ? '+' : '-', ' ', 2131750884);
                    }
                    if (klbVar.manage_call != klbVar2.manage_call) {
                        sb5.append('\n');
                        tm6.x(sb5, klbVar2.manage_call ? '+' : '-', ' ', 2131750876);
                    }
                }
                if (klbVar.invite_users != klbVar2.invite_users) {
                    sb5.append('\n');
                    tm6.x(sb5, klbVar2.invite_users ? '+' : '-', ' ', 2131750885);
                }
                if (jlbVar2.megagroup) {
                    if (klbVar.pin_messages != klbVar2.pin_messages) {
                        sb5.append('\n');
                        tm6.x(sb5, klbVar2.pin_messages ? '+' : '-', ' ', 2131750871);
                    }
                    if (klbVar.manage_ranks != klbVar2.manage_ranks) {
                        sb5.append('\n');
                        tm6.x(sb5, klbVar2.manage_ranks ? '+' : '-', ' ', 2131750878);
                    }
                    if (klbVar.manage_topics != klbVar2.manage_topics) {
                        sb5.append('\n');
                        tm6.x(sb5, klbVar2.manage_topics ? '+' : '-', ' ', 2131750874);
                    }
                }
                if (klbVar.manage_direct_messages != klbVar2.manage_direct_messages) {
                    sb5.append('\n');
                    tm6.x(sb5, klbVar2.manage_direct_messages ? '+' : '-', ' ', 2131750875);
                }
                if (klbVar.manage_welcome_messages != klbVar2.manage_welcome_messages) {
                    sb5.append('\n');
                    tm6.x(sb5, klbVar2.manage_welcome_messages ? '+' : '-', ' ', 2131750873);
                }
                sb = sb5;
            } else {
                String L04 = md6.L0(2131750977);
                sb = new StringBuilder(String.format(L04, n2(b28, this.k.entities, L04.indexOf("%1$s"))));
                jlbVar2 = jlbVar;
            }
            this.v = sb.toString();
            a9cVar2 = null;
            arrayList3 = null;
            a9cVar3 = this.k;
            if (a9cVar3 == null) {
            }
            a9cVar3.message = this.v.toString();
            this.k.from_id = new umc();
            a9c a9cVar82222 = this.k;
            a9cVar82222.from_id.user_id = ribVar2.user_id;
            a9cVar82222.date = ribVar2.date;
            int i172222 = iArr[0];
            iArr[0] = i172222 + 1;
            a9cVar82222.id = i172222;
            this.T = ribVar2.id;
            a9cVar82222.out = false;
            a9cVar82222.peer_id = new qmc();
            a9c a9cVar92222 = this.k;
            a9cVar92222.peer_id.channel_id = jlbVar2.id;
            a9cVar92222.unread = false;
            MediaController x2222 = MediaController.x();
            this.d3 = null;
            if (!(a9cVar2 instanceof mgc)) {
            }
            if (a9cVar4 == null) {
            }
            iArr2 = null;
            if (ribVar2.action instanceof mjb) {
            }
        }
        w8dVar = b2;
        str = "";
        jlbVar2 = jlbVar;
        a9cVar2 = null;
        arrayList3 = null;
        a9cVar3 = this.k;
        if (a9cVar3 == null) {
        }
        a9cVar3.message = this.v.toString();
        this.k.from_id = new umc();
        a9c a9cVar822222 = this.k;
        a9cVar822222.from_id.user_id = ribVar2.user_id;
        a9cVar822222.date = ribVar2.date;
        int i1722222 = iArr[0];
        iArr[0] = i1722222 + 1;
        a9cVar822222.id = i1722222;
        this.T = ribVar2.id;
        a9cVar822222.out = false;
        a9cVar822222.peer_id = new qmc();
        a9c a9cVar922222 = this.k;
        a9cVar922222.peer_id.channel_id = jlbVar2.id;
        a9cVar922222.unread = false;
        MediaController x22222 = MediaController.x();
        this.d3 = null;
        if (!(a9cVar2 instanceof mgc)) {
        }
        if (a9cVar4 == null) {
        }
        iArr2 = null;
        if (ribVar2.action instanceof mjb) {
        }
    }

    public static boolean A(bfc bfcVar) {
        ioc iocVar = bfcVar.results;
        if (iocVar == null || iocVar.results.isEmpty()) {
            return false;
        }
        aoc aocVar = bfcVar.poll;
        if (!aocVar.public_voters) {
            return false;
        }
        if (aocVar.closed || aocVar.creator) {
            return true;
        }
        return k5(bfcVar) && !bfcVar.poll.hide_results_until_close;
    }

    public static String A1(dsb dsbVar) {
        if (dsbVar != null) {
            for (int i = 0; i < dsbVar.attributes.size(); i++) {
                esb esbVar = dsbVar.attributes.get(i);
                if ((esbVar instanceof gsb) && !esbVar.voice) {
                    String str = esbVar.performer;
                    return TextUtils.isEmpty(str) ? md6.M0(2131753854, null) : str;
                }
            }
        }
        return md6.M0(2131753854, null);
    }

    public static boolean A3(dsb dsbVar) {
        if (dsbVar == null) {
            return false;
        }
        int size = dsbVar.attributes.size();
        for (int i = 0; i < size; i++) {
            esb esbVar = dsbVar.attributes.get(i);
            if (esbVar instanceof isb) {
                return ((isb) esbVar).free;
            }
        }
        return false;
    }

    public static int C0(efc efcVar) {
        u1d u1dVar = efcVar.todo;
        if (u1dVar == null || u1dVar.list == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < efcVar.completions.size(); i2++) {
            q1d q1dVar = efcVar.completions.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= efcVar.todo.list.size()) {
                    break;
                }
                if (efcVar.todo.list.get(i3).id == q1dVar.id) {
                    i++;
                    break;
                }
                i3++;
            }
        }
        return i;
    }

    public static String C1(dsb dsbVar) {
        if (dsbVar == null) {
            return md6.M0(2131753853, null);
        }
        for (int i = 0; i < dsbVar.attributes.size(); i++) {
            esb esbVar = dsbVar.attributes.get(i);
            if (esbVar instanceof gsb) {
                String str = esbVar.title;
                if (str != null && !str.isEmpty()) {
                    return str;
                }
                String D = sc4.D(dsbVar);
                return TextUtils.isEmpty(D) ? md6.M0(2131753853, null) : D;
            }
        }
        String D2 = sc4.D(dsbVar);
        return !TextUtils.isEmpty(D2) ? D2 : md6.M0(2131753853, null);
    }

    public static boolean E(bfc bfcVar) {
        ioc iocVar = bfcVar.results;
        if (iocVar != null && !iocVar.results.isEmpty() && !bfcVar.poll.revoting_disabled) {
            int size = bfcVar.results.results.size();
            for (int i = 0; i < size; i++) {
                if (bfcVar.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long E0(a9c a9cVar) {
        ylc ylcVar;
        long j = a9cVar.dialog_id;
        if (j != 0 || (ylcVar = a9cVar.peer_id) == null) {
            return j;
        }
        long j2 = ylcVar.chat_id;
        if (j2 != 0) {
            long j3 = -j2;
            a9cVar.dialog_id = j3;
            return j3;
        }
        long j4 = ylcVar.channel_id;
        if (j4 != 0) {
            long j5 = -j4;
            a9cVar.dialog_id = j5;
            return j5;
        }
        ylc ylcVar2 = a9cVar.from_id;
        if (ylcVar2 == null || a9cVar.out || a9cVar.guestchat_via_from != null) {
            long j6 = ylcVar.user_id;
            a9cVar.dialog_id = j6;
            return j6;
        }
        long j7 = ylcVar2.user_id;
        a9cVar.dialog_id = j7;
        return j7;
    }

    public static boolean F3(dsb dsbVar, boolean z) {
        String str;
        if (dsbVar == null || (str = dsbVar.mime_type) == null) {
            return false;
        }
        return (str.equals("image/gif") && !z) || a4(dsbVar);
    }

    public static CharSequence G() {
        if (C3 == null) {
            C3 = new SpannableStringBuilder("c");
            jm2 jm2Var = new jm2(R.drawable.msg_folders_channels, 0);
            jm2Var.L = 0.7f;
            jm2Var.M = 0.7f;
            C3.setSpan(jm2Var, 0, 1, 33);
        }
        return C3;
    }

    public static long G1(ylc ylcVar) {
        long j;
        if (ylcVar == null) {
            return 0L;
        }
        if (ylcVar instanceof smc) {
            j = ylcVar.chat_id;
        } else {
            if (!(ylcVar instanceof qmc)) {
                return ylcVar.user_id;
            }
            j = ylcVar.channel_id;
        }
        return -j;
    }

    public static boolean G3(k6g k6gVar) {
        if (k6gVar != null) {
            if (k6gVar.e.equals("image/gif")) {
                return true;
            }
            if ("video/mp4".equals(k6gVar.e)) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < k6gVar.c.size(); i3++) {
                    esb esbVar = (esb) k6gVar.c.get(i3);
                    if (!(esbVar instanceof fsb) && (esbVar instanceof psb)) {
                        i = esbVar.w;
                        i2 = esbVar.h;
                    }
                }
                if (i <= 1280 && i2 <= 1280) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void G5(a9c a9cVar) {
        ylc ylcVar = a9cVar.from_id;
        if (ylcVar == null) {
            a9cVar.flags &= -257;
        }
        if (ylcVar == null) {
            a9cVar.flags &= -5;
        }
        if (a9cVar.reply_to == null) {
            a9cVar.flags &= -9;
        }
        if (a9cVar.media == null) {
            a9cVar.flags &= -513;
        }
        if (a9cVar.reply_markup == null) {
            a9cVar.flags &= -65;
        }
        if (a9cVar.replies == null) {
            a9cVar.flags &= -8388609;
        }
        if (a9cVar.reactions == null) {
            a9cVar.flags &= -1048577;
        }
    }

    public static TLRPC.Photo H1(a9c a9cVar) {
        prc prcVar;
        if (a9cVar != null && (prcVar = a9cVar.rich_message) != null) {
            return X(prcVar, voe.b(prcVar.blocks));
        }
        if (s1(a9cVar) instanceof ifc) {
            return s1(a9cVar).webpage.photo;
        }
        if (s1(a9cVar) != null) {
            return s1(a9cVar).photo;
        }
        return null;
    }

    public static boolean H3(a9c a9cVar) {
        if (s1(a9cVar) instanceof ifc) {
            return F3(s1(a9cVar).webpage.document, false);
        }
        if (s1(a9cVar) != null) {
            if (F3(s1(a9cVar).document, a9cVar.grouped_id != 0)) {
                return true;
            }
        }
        return false;
    }

    public static boolean H4(dsb dsbVar) {
        if (dsbVar != null) {
            for (int i = 0; i < dsbVar.attributes.size(); i++) {
                if (dsbVar.attributes.get(i) instanceof msb) {
                    return "image/webp".equals(dsbVar.mime_type) || "video/webm".equals(dsbVar.mime_type);
                }
            }
        }
        return false;
    }

    public static boolean I4(dsb dsbVar) {
        a5c a5cVar;
        if (dsbVar != null) {
            for (int i = 0; i < dsbVar.attributes.size(); i++) {
                esb esbVar = dsbVar.attributes.get(i);
                if ((esbVar instanceof msb) && (a5cVar = esbVar.stickerset) != null && !(a5cVar instanceof j5c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence I5(int i, long j) {
        if (j >= 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
            return b2 != null ? pm.E2(hif.r(b2)) : "";
        }
        jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            return new SpannableStringBuilder(lc2.V(O0) ? G() : w2()).append((CharSequence) " ").append((CharSequence) pm.E2(O0.title));
        }
        return "";
    }

    public static dsb J0(a9c a9cVar) {
        prc prcVar;
        if (a9cVar != null && (prcVar = a9cVar.rich_message) != null) {
            return b0(prcVar, voe.b(prcVar.blocks));
        }
        if (s1(a9cVar) instanceof ifc) {
            return s1(a9cVar).webpage.document;
        }
        if (s1(a9cVar) instanceof oec) {
            return s1(a9cVar).game.document;
        }
        if (s1(a9cVar) instanceof dfc) {
            dfc dfcVar = (dfc) s1(a9cVar);
            i0d i0dVar = dfcVar.storyItem;
            if (i0dVar != null && kdi.a(i0dVar) != null && kdi.a(dfcVar.storyItem).document != null) {
                return kdi.a(dfcVar.storyItem).document;
            }
        } else if (s1(a9cVar) instanceof yec) {
            yec yecVar = (yec) s1(a9cVar);
            if (yecVar.extended_media.size() == 1 && (yecVar.extended_media.get(0) instanceof aec)) {
                return ((aec) yecVar.extended_media.get(0)).media.document;
            }
        }
        if (s1(a9cVar) != null) {
            return s1(a9cVar).document;
        }
        return null;
    }

    public static coc J1(bfc bfcVar, byte[] bArr) {
        ioc iocVar = bfcVar.results;
        if (iocVar == null || iocVar.results.isEmpty()) {
            return null;
        }
        int size = bfcVar.results.results.size();
        for (int i = 0; i < size; i++) {
            coc cocVar = bfcVar.results.results.get(i);
            if (Arrays.equals(cocVar.option, bArr)) {
                return cocVar;
            }
        }
        return null;
    }

    public static boolean J4(a9c a9cVar) {
        return s1(a9cVar) != null && H4(s1(a9cVar).document);
    }

    public static CharSequence J5(int i, ylc ylcVar, boolean z) {
        jlb O0;
        if (ylcVar instanceof umc) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(ylcVar.user_id));
            return b2 != null ? z ? new SpannableStringBuilder(x6()).append((CharSequence) " ").append((CharSequence) hif.r(b2)) : hif.r(b2) : "";
        }
        if (ylcVar instanceof smc) {
            jlb O02 = rd7.w1(i).O0(Long.valueOf(ylcVar.chat_id));
            if (O02 == null) {
                return "";
            }
            if (z) {
                return new SpannableStringBuilder(lc2.V(O02) ? G() : w2()).append((CharSequence) " ").append((CharSequence) O02.title);
            }
            return O02.title;
        }
        if (!(ylcVar instanceof qmc) || (O0 = rd7.w1(i).O0(Long.valueOf(ylcVar.channel_id))) == null) {
            return "";
        }
        if (z) {
            return new SpannableStringBuilder(lc2.V(O0) ? G() : w2()).append((CharSequence) " ").append((CharSequence) O0.title);
        }
        return O0.title;
    }

    public static double K0(dsb dsbVar) {
        if (dsbVar == null) {
            return 0.0d;
        }
        int size = dsbVar.attributes.size();
        for (int i = 0; i < size; i++) {
            esb esbVar = dsbVar.attributes.get(i);
            if (esbVar instanceof psb) {
                return esbVar.duration;
            }
            if (esbVar instanceof gsb) {
                return esbVar.duration;
            }
        }
        return 0.0d;
    }

    public static hbd K1(dsb dsbVar) {
        if (dsbVar != null && dsbVar.thumbs != null) {
            for (int i = 0; i < dsbVar.video_thumbs.size(); i++) {
                if ("f".equals(dsbVar.video_thumbs.get(i).type)) {
                    return dsbVar.video_thumbs.get(i);
                }
            }
        }
        return null;
    }

    public static boolean K2(a9c a9cVar) {
        if (a9cVar == null || !a9cVar.transcribed || TextUtils.isEmpty(a9cVar.message)) {
            return false;
        }
        return f5(a9cVar) || w4(a9cVar);
    }

    public static boolean K5(r2c r2cVar, r2c r2cVar2) {
        if (r2cVar == null) {
            if (r2cVar2 == null) {
                return true;
            }
        } else if (r2cVar2 != null) {
            return ((r2cVar instanceof x2c) && (r2cVar2 instanceof x2c)) ? r2cVar.chat_id == r2cVar2.chat_id : ((r2cVar instanceof t2c) && (r2cVar2 instanceof t2c)) ? r2cVar.channel_id == r2cVar2.channel_id : ((r2cVar instanceof b3c) && (r2cVar2 instanceof b3c)) ? r2cVar.user_id == r2cVar2.user_id : (r2cVar instanceof a3c) && (r2cVar2 instanceof a3c);
        }
        return false;
    }

    public static boolean L5(ylc ylcVar, ylc ylcVar2) {
        if (ylcVar == null) {
            if (ylcVar2 == null) {
                return true;
            }
        } else if (ylcVar2 != null) {
            return ((ylcVar instanceof smc) && (ylcVar2 instanceof smc)) ? ylcVar.chat_id == ylcVar2.chat_id : ((ylcVar instanceof qmc) && (ylcVar2 instanceof qmc)) ? ylcVar.channel_id == ylcVar2.channel_id : (ylcVar instanceof umc) && (ylcVar2 instanceof umc) && ylcVar.user_id == ylcVar2.user_id;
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

    public static int M1(int i, a9c a9cVar) {
        o29 d;
        if (a9cVar == null) {
            return 0;
        }
        if ((a9cVar.flags & TLObject.FLAG_30) != 0) {
            return a9cVar.quick_reply_shortcut_id;
        }
        s3c s3cVar = a9cVar.quick_reply_shortcut;
        if (s3cVar instanceof u3c) {
            return ((u3c) s3cVar).shortcut_id;
        }
        String O1 = O1(a9cVar);
        if (O1 == null || (d = p29.f(i).d(O1)) == null) {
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

    public static hbd N0(dsb dsbVar) {
        if (dsbVar == null || dsbVar.video_thumbs.isEmpty()) {
            return null;
        }
        return dsbVar.video_thumbs.get(0);
    }

    public static int N1(a9c a9cVar) {
        if (a9cVar == null) {
            return 0;
        }
        if ((a9cVar.flags & TLObject.FLAG_30) != 0) {
            return a9cVar.quick_reply_shortcut_id;
        }
        s3c s3cVar = a9cVar.quick_reply_shortcut;
        if (s3cVar instanceof u3c) {
            return ((u3c) s3cVar).shortcut_id;
        }
        return 0;
    }

    public static h1d N5(h1d h1dVar) {
        if (h1dVar == null) {
            return null;
        }
        h1d h1dVar2 = new h1d();
        h1dVar2.text = h1dVar.text;
        for (int i = 0; i < h1dVar.entities.size(); i++) {
            wcc wccVar = h1dVar.entities.get(i);
            if (!(wccVar instanceof ydc) && !(wccVar instanceof udc)) {
                h1dVar2.entities.add(wccVar);
            }
        }
        return h1dVar2;
    }

    public static dsb O0(xcd xcdVar, long j) {
        if (xcdVar.cached_page == null) {
            return null;
        }
        dsb dsbVar = xcdVar.document;
        if (dsbVar != null && dsbVar.id == j) {
            return dsbVar;
        }
        for (int i = 0; i < xcdVar.cached_page.documents.size(); i++) {
            dsb dsbVar2 = xcdVar.cached_page.documents.get(i);
            if (dsbVar2.id == j) {
                return dsbVar2;
            }
        }
        return null;
    }

    public static String O1(a9c a9cVar) {
        if (a9cVar == null) {
            return null;
        }
        s3c s3cVar = a9cVar.quick_reply_shortcut;
        if (s3cVar instanceof t3c) {
            return ((t3c) s3cVar).shortcut;
        }
        return null;
    }

    public static boolean O4(n57 n57Var) {
        if (n57Var == null) {
            return false;
        }
        a9c a9cVar = n57Var.k;
        return (a9cVar instanceof ogc) && (((ogc) a9cVar).action instanceof cac);
    }

    public static void O5(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
                if (!(uRLSpan instanceof zo4)) {
                    spannable.removeSpan(uRLSpan);
                }
            }
        }
    }

    public static boolean P4(dsb dsbVar) {
        if (dsbVar == null) {
            return false;
        }
        n1(dsbVar);
        int size = dsbVar.attributes.size();
        for (int i = 0; i < size; i++) {
            esb esbVar = dsbVar.attributes.get(i);
            if (esbVar instanceof isb) {
                a5c a5cVar = esbVar.stickerset;
                if ((a5cVar instanceof k5c) && a5cVar.id == 1269403972611866647L) {
                    return true;
                }
                return ((isb) esbVar).text_color;
            }
        }
        return false;
    }

    public static Spannable Q5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z) {
        return R5(charSequence, arrayList, fontMetricsInt, z, 1.2f, 0);
    }

    public static boolean R4(n57 n57Var) {
        a9c a9cVar;
        if (n57Var == null || (a9cVar = n57Var.k) == null) {
            return false;
        }
        b9c b9cVar = a9cVar.action;
        return (b9cVar instanceof qcc) || (b9cVar instanceof rcc);
    }

    public static Spannable R5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z, float f, int i) {
        iw3 iw3Var;
        iw3 iw3Var2;
        iw3 iw3Var3 = null;
        if (charSequence == null) {
            return null;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
        if (arrayList != null) {
            int i2 = (yda.o() >= 2 ? 100 : 50) - i;
            iw3[] iw3VarArr = (iw3[]) spannableString.getSpans(0, spannableString.length(), iw3.class);
            int i3 = 0;
            while (i3 < arrayList.size() && i2 > 0) {
                wcc wccVar = (wcc) arrayList.get(i3);
                if (wccVar instanceof fdc) {
                    fdc fdcVar = (fdc) wccVar;
                    int i4 = 0;
                    while (i4 < iw3VarArr.length) {
                        iw3 iw3Var4 = iw3VarArr[i4];
                        if (iw3Var4 != null) {
                            int spanStart = spannableString.getSpanStart(iw3Var4);
                            int spanEnd = spannableString.getSpanEnd(iw3Var4);
                            int i5 = fdcVar.offset;
                            iw3Var2 = iw3Var3;
                            if (pm.D1(i5, fdcVar.length + i5, spanStart, spanEnd)) {
                                spannableString.removeSpan(iw3Var4);
                                iw3VarArr[i4] = iw3Var2;
                            }
                        } else {
                            iw3Var2 = iw3Var3;
                        }
                        i4++;
                        iw3Var3 = iw3Var2;
                    }
                    iw3Var = iw3Var3;
                    if (wccVar.offset + wccVar.length <= spannableString.length()) {
                        int i6 = wccVar.offset;
                        pn[] pnVarArr = (pn[]) spannableString.getSpans(i6, wccVar.length + i6, pn.class);
                        if (pnVarArr != null && pnVarArr.length > 0) {
                            for (pn pnVar : pnVarArr) {
                                spannableString.removeSpan(pnVar);
                            }
                        }
                        pn pnVar2 = fdcVar.document != null ? new pn(fdcVar.document, f, fontMetricsInt) : new pn(fdcVar.document_id, f, fontMetricsInt);
                        pnVar2.top = z;
                        int i7 = wccVar.offset;
                        spannableString.setSpan(pnVar2, i7, wccVar.length + i7, 33);
                        i2--;
                    }
                } else {
                    iw3Var = iw3Var3;
                }
                i3++;
                iw3Var3 = iw3Var;
            }
        }
        return spannableString;
    }

    public static void S(Spanned spanned, ArrayList arrayList) {
        String str;
        int i;
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        c39[] c39VarArr = (c39[]) spanned.getSpans(0, spanned.length(), c39.class);
        int i2 = 0;
        while (true) {
            if (i2 >= c39VarArr.length) {
                break;
            }
            c39 c39Var = c39VarArr[i2];
            c39Var.a.b = false;
            int spanStart = spanned.getSpanStart(c39Var);
            int spanEnd = spanned.getSpanEnd(c39VarArr[i2]);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (c39VarArr[i2].a.e ? 16 : 1)));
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
        uj2[] uj2VarArr = (uj2[]) spanned.getSpans(0, spanned.length(), uj2.class);
        for (int i3 = 0; i3 < uj2VarArr.length; i3++) {
            int spanStart2 = spanned.getSpanStart(uj2VarArr[i3]);
            int spanEnd2 = spanned.getSpanEnd(uj2VarArr[i3]);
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
                if ((intValue4 & 8) == 0 || i5 >= uj2VarArr.length) {
                    str = null;
                } else {
                    str = uj2VarArr[i5].a;
                    i5++;
                }
                int i10 = i5;
                arrayList.add(new m57(i6, i9, i4 > 0, i7 > 0, z, str));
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
            arrayList.add(new m57(i6, spanned.length(), i4 > 0, i7 > 0, z, null));
        }
    }

    public static boolean S3(dsb dsbVar) {
        if (dsbVar != null) {
            for (int i = 0; i < dsbVar.attributes.size(); i++) {
                esb esbVar = dsbVar.attributes.get(i);
                if ((esbVar instanceof msb) && ((msb) esbVar).mask) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int T(int i) {
        return t3(i) ? i & (-1879048193) : i;
    }

    public static boolean T2(dsb dsbVar) {
        if (dsbVar == null) {
            return false;
        }
        int size = dsbVar.attributes.size();
        for (int i = 0; i < size; i++) {
            if (dsbVar.attributes.get(i) instanceof isb) {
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
        if (tLObject instanceof w8d) {
            w8d w8dVar = (w8d) tLObject;
            charSequence2 = hif.r(w8dVar).replace('\n', ' ');
            str2 = String.valueOf(w8dVar.id);
        } else if (tLObject instanceof jlb) {
            jlb jlbVar = (jlb) tLObject;
            charSequence2 = jlbVar.title.replace('\n', ' ');
            str2 = String.valueOf(-jlbVar.id);
        } else if (tLObject instanceof cwb) {
            charSequence2 = ((cwb) tLObject).title.replace('\n', ' ');
            str2 = "game";
        } else {
            if (tLObject instanceof cvb) {
                cvb cvbVar = (cvb) tLObject;
                charSequence2 = cvbVar.link.replace('\n', ' ');
                str3 = "invite";
                tLObject2 = cvbVar;
            } else if (tLObject instanceof xvb) {
                charSequence2 = dp4.j((xvb) tLObject, null, null);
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
        eff effVar = new eff(str2);
        effVar.c = tLObject3;
        spannableStringBuilder.setSpan(effVar, indexOf, charSequence2.length() + indexOf, 33);
        return spannableStringBuilder;
    }

    public static boolean U3(a9c a9cVar, boolean z) {
        if (a9cVar == null || s1(a9cVar) == null || (s1(a9cVar) instanceof nec)) {
            return true;
        }
        return z && (s1(a9cVar) instanceof ifc);
    }

    public static String V(dsb dsbVar) {
        return W(dsbVar, "😀", null);
    }

    public static psb V1(dsb dsbVar) {
        if (dsbVar != null && dsbVar.attributes != null) {
            for (int i = 0; i < dsbVar.attributes.size(); i++) {
                esb esbVar = dsbVar.attributes.get(i);
                if ((esbVar instanceof psb) && esbVar.round_message) {
                    return (psb) esbVar;
                }
            }
        }
        return null;
    }

    public static String W(dsb dsbVar, String str, Integer num) {
        if (dsbVar != null) {
            int size = dsbVar.attributes.size();
            for (int i = 0; i < size; i++) {
                esb esbVar = dsbVar.attributes.get(i);
                if ((esbVar instanceof isb) || (esbVar instanceof msb)) {
                    if (num != null) {
                        jpd o0 = ut6.e0(num.intValue()).o0(esbVar.stickerset, true);
                        StringBuilder sb = new StringBuilder("");
                        if (o0 != null && o0.packs != null) {
                            for (int i2 = 0; i2 < o0.packs.size(); i2++) {
                                tzc tzcVar = o0.packs.get(i2);
                                if (tzcVar.documents.contains(Long.valueOf(dsbVar.id))) {
                                    sb.append(tzcVar.emoticon);
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(sb)) {
                            return sb.toString();
                        }
                    }
                    return esbVar.alt;
                }
            }
        }
        return str;
    }

    public static boolean W2(dsb dsbVar, boolean z) {
        if (dsbVar != null && (("application/x-tgsticker".equals(dsbVar.mime_type) && !dsbVar.thumbs.isEmpty()) || "application/x-tgsdice".equals(dsbVar.mime_type))) {
            if (z) {
                return true;
            }
            int size = dsbVar.attributes.size();
            for (int i = 0; i < size; i++) {
                esb esbVar = dsbVar.attributes.get(i);
                if (esbVar instanceof msb) {
                    return esbVar.stickerset instanceof m5c;
                }
                if (esbVar instanceof isb) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int[] W5(a9c a9cVar) {
        int i;
        int i2;
        ArrayList<d2d> arrayList = a9cVar.transcription_timestamps;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        String str = a9cVar.message;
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
            d2d d2dVar = arrayList.get(i6);
            if (d2dVar != null && (i = d2dVar.offset) >= 0 && (i2 = d2dVar.time_ms) >= i3 && i2 >= 0) {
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
                        iArr[i5 - 1] = d2dVar.time_ms;
                    }
                    iArr[i5] = i;
                    iArr[i5 + 1] = length;
                    int i8 = i5 + 3;
                    int i9 = d2dVar.time_ms;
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

    public static TLRPC.Photo X(prc prcVar, ArrayList arrayList) {
        if (arrayList != null && prcVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oic oicVar = (oic) obj;
                if (oicVar instanceof bkc) {
                    ArrayList<TLRPC.Photo> arrayList2 = prcVar.photos;
                    long j = ((bkc) oicVar).photo_id;
                    Typeface typeface = pm.a;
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
                if (oicVar instanceof bjc) {
                    return X(prcVar, ((bjc) oicVar).items);
                }
                if (oicVar instanceof gkc) {
                    return X(prcVar, ((gkc) oicVar).items);
                }
            }
        }
        return null;
    }

    public static String X0(a9c a9cVar) {
        qnc y;
        if (s1(a9cVar) instanceof kec) {
            return sc4.t(null, J0(a9cVar));
        }
        if (!(s1(a9cVar) instanceof zec)) {
            return (!(s1(a9cVar) instanceof ifc) || s1(a9cVar).webpage == null) ? "" : sc4.t(null, s1(a9cVar).webpage.document);
        }
        ArrayList<qnc> arrayList = s1(a9cVar).photo.sizes;
        return (arrayList.size() <= 0 || (y = sc4.y(arrayList, pm.b1(false), false, null, false)) == null) ? "" : sc4.t(null, y);
    }

    public static boolean X2(a9c a9cVar) {
        boolean B = pth.B(a9cVar.dialog_id);
        if ((!B || a9cVar.stickerVerified == 1) && s1(a9cVar) != null) {
            if (W2(s1(a9cVar).document, !B || a9cVar.out)) {
                return true;
            }
        }
        return false;
    }

    public static boolean X3(dsb dsbVar) {
        if (dsbVar != null) {
            for (int i = 0; i < dsbVar.attributes.size(); i++) {
                if (dsbVar.attributes.get(i) instanceof gsb) {
                    return !r2.voice;
                }
            }
            if (!TextUtils.isEmpty(dsbVar.mime_type)) {
                String lowerCase = dsbVar.mime_type.toLowerCase();
                if (lowerCase.equals("audio/flac") || lowerCase.equals("audio/ogg") || lowerCase.equals("audio/opus") || lowerCase.equals("audio/x-opus+ogg") || (lowerCase.equals("application/octet-stream") && sc4.D(dsbVar).endsWith(".opus"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boc Y(n57 n57Var, byte[] bArr) {
        bfc bfcVar;
        aoc aocVar;
        fec r1 = r1(n57Var);
        if ((r1 instanceof bfc) && (aocVar = (bfcVar = (bfc) r1).poll) != null && aocVar.answers != null) {
            for (int i = 0; i < bfcVar.poll.answers.size(); i++) {
                boc bocVar = bfcVar.poll.answers.get(i);
                if (Arrays.equals(bocVar.option, bArr)) {
                    return bocVar;
                }
            }
        }
        return null;
    }

    public static String Y0(fec fecVar) {
        xcd xcdVar;
        qnc y;
        if (fecVar instanceof kec) {
            return sc4.t(null, fecVar.document);
        }
        if (!(fecVar instanceof zec)) {
            return (!(fecVar instanceof ifc) || (xcdVar = fecVar.webpage) == null) ? "" : sc4.t(null, xcdVar.document);
        }
        ArrayList<qnc> arrayList = fecVar.photo.sizes;
        return (arrayList.size() <= 0 || (y = sc4.y(arrayList, pm.b1(false), false, null, false)) == null) ? "" : sc4.t(null, y);
    }

    public static long Y1(long j, a9c a9cVar) {
        ylc ylcVar;
        ylc ylcVar2 = a9cVar.saved_peer_id;
        if (ylcVar2 != null) {
            long j2 = ylcVar2.chat_id;
            if (j2 == 0) {
                j2 = ylcVar2.channel_id;
                if (j2 == 0) {
                    return ylcVar2.user_id;
                }
            }
            return -j2;
        }
        if (a9cVar.from_id.user_id != j) {
            return 0L;
        }
        cec cecVar = a9cVar.fwd_from;
        if (cecVar != null && (ylcVar = cecVar.saved_from_peer) != null) {
            return pth.n(ylcVar);
        }
        if ((cecVar == null || cecVar.from_id == null) && cecVar != null) {
            return 2666000L;
        }
        return j;
    }

    public static boolean Y3(a9c a9cVar) {
        return s1(a9cVar) instanceof ifc ? X3(s1(a9cVar).webpage.document) : s1(a9cVar) != null && X3(s1(a9cVar).document);
    }

    public static boolean Y4(dsb dsbVar) {
        int lastIndexOf;
        if (dsbVar != null) {
            String str = null;
            int i = 0;
            boolean z = false;
            int i2 = 0;
            int i3 = 0;
            boolean z2 = false;
            while (true) {
                if (i >= dsbVar.attributes.size()) {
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
                    if (yda.x0 && !z2 && "video/x-matroska".equals(dsbVar.mime_type)) {
                        z2 = true;
                    }
                    if (!z2 || z) {
                        break;
                    }
                    return true;
                }
                esb esbVar = dsbVar.attributes.get(i);
                if (esbVar instanceof psb) {
                    if (esbVar.round_message) {
                        break;
                    }
                    i2 = esbVar.w;
                    i3 = esbVar.h;
                    z2 = true;
                } else if (esbVar instanceof fsb) {
                    z = true;
                } else if (esbVar instanceof jsb) {
                    str = ((jsb) esbVar).file_name;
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

    public static boolean Z2(dsb dsbVar) {
        if (dsbVar == null) {
            return false;
        }
        int size = dsbVar.attributes.size();
        for (int i = 0; i < size; i++) {
            esb esbVar = dsbVar.attributes.get(i);
            if ((esbVar instanceof msb) || (esbVar instanceof isb)) {
                return true;
            }
        }
        return false;
    }

    public static boolean Z4(a9c a9cVar) {
        prc prcVar;
        if (a9cVar != null && (prcVar = a9cVar.rich_message) != null) {
            return Y4(b0(prcVar, voe.b(prcVar.blocks)));
        }
        if (s1(a9cVar) == null || !b5(s1(a9cVar).document)) {
            return s1(a9cVar) instanceof ifc ? Y4(s1(a9cVar).webpage.document) : s1(a9cVar) != null && Y4(s1(a9cVar).document);
        }
        return false;
    }

    public static void a(Spannable spannable, ArrayList arrayList, boolean z) {
        b(spannable, arrayList, z, false, false, false, 0);
    }

    public static t1d a0(int i, n57 n57Var) {
        efc efcVar;
        u1d u1dVar;
        fec r1 = r1(n57Var);
        if ((r1 instanceof efc) && (u1dVar = (efcVar = (efc) r1).todo) != null && u1dVar.list != null) {
            for (int i2 = 0; i2 < efcVar.todo.list.size(); i2++) {
                t1d t1dVar = efcVar.todo.list.get(i2);
                if (t1dVar.id == i) {
                    return t1dVar;
                }
            }
        }
        return null;
    }

    public static boolean a3(oic oicVar) {
        return (oicVar instanceof kkc) || (oicVar instanceof xjc) || (oicVar instanceof ric) || (oicVar instanceof gjc) || (oicVar instanceof wjc) || (oicVar instanceof bkc) || (oicVar instanceof okc) || (oicVar instanceof bjc) || (oicVar instanceof gkc);
    }

    public static boolean a4(dsb dsbVar) {
        if (dsbVar != null && "video/mp4".equals(dsbVar.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < dsbVar.attributes.size(); i3++) {
                esb esbVar = dsbVar.attributes.get(i3);
                if (esbVar instanceof fsb) {
                    z = true;
                } else if (esbVar instanceof psb) {
                    i = esbVar.w;
                    i2 = esbVar.h;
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
        CharSequence a = zo4.a(charSequence, false);
        Spannable spannable2 = (Spannable) a;
        URLSpan[] uRLSpanArr = (URLSpan[]) spannable2.getSpans(0, a.length(), URLSpan.class);
        boolean z7 = uRLSpanArr != null && uRLSpanArr.length > 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            byte b2 = z4 ? (byte) 2 : z ? (byte) 1 : (byte) 0;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(arrayList);
            Collections.sort(arrayList3, new ia6((byte) 16));
            int size = arrayList3.size();
            int i8 = 0;
            while (i8 < size) {
                wcc wccVar = (wcc) arrayList3.get(i8);
                if (wccVar.length > 0 && (i6 = wccVar.offset) >= 0 && i6 < a.length()) {
                    if (wccVar.offset + wccVar.length > a.length()) {
                        wccVar.length = a.length() - wccVar.offset;
                    }
                    if ((!z5 || (wccVar instanceof bdc) || (wccVar instanceof mdc) || (wccVar instanceof tdc) || (wccVar instanceof wdc) || (wccVar instanceof zcc) || (wccVar instanceof kdc) || (wccVar instanceof edc) || (wccVar instanceof rdc) || (wccVar instanceof odc) || (wccVar instanceof xcc) || (wccVar instanceof udc) || (wccVar instanceof sdc) || (wccVar instanceof fdc) || (wccVar instanceof hdc) || (wccVar instanceof idc) || (wccVar instanceof gdc)) && uRLSpanArr != null && uRLSpanArr.length > 0) {
                        for (int i9 = 0; i9 < uRLSpanArr.length; i9++) {
                            URLSpan uRLSpan = uRLSpanArr[i9];
                            if (uRLSpan != null) {
                                int spanStart = spannable2.getSpanStart(uRLSpan);
                                int spanEnd = spannable2.getSpanEnd(uRLSpanArr[i9]);
                                int i10 = wccVar.offset;
                                if ((i10 <= spanStart && wccVar.length + i10 >= spanStart) || (i10 <= spanEnd && i10 + wccVar.length >= spanEnd)) {
                                    spannable2.removeSpan(uRLSpanArr[i9]);
                                    uRLSpanArr[i9] = null;
                                }
                            }
                        }
                    }
                    if ((i != 1 || (wccVar instanceof ldc)) && !(wccVar instanceof fdc) && !(wccVar instanceof zcc) && !(wccVar instanceof rdc) && !(wccVar instanceof idc)) {
                        ute uteVar = new ute();
                        int i11 = wccVar.offset;
                        uteVar.b = i11;
                        uteVar.c = i11 + wccVar.length;
                        if (wccVar instanceof sdc) {
                            uteVar.a = 256;
                        } else if (wccVar instanceof tdc) {
                            uteVar.a = 8;
                        } else if (wccVar instanceof gdc) {
                            uteVar.a = TLObject.FLAG_13;
                        } else if (wccVar instanceof wdc) {
                            uteVar.a = 16;
                        } else if (wccVar instanceof bdc) {
                            uteVar.a = 1;
                        } else if (wccVar instanceof mdc) {
                            uteVar.a = 2;
                        } else if (wccVar instanceof edc) {
                            uteVar.a = 4;
                        } else if (wccVar instanceof hdc) {
                            uteVar.a = TLObject.FLAG_12;
                        } else {
                            if (wccVar instanceof odc) {
                                if (z2) {
                                    uteVar.a = 64;
                                    uteVar.d = wccVar;
                                }
                            } else if (wccVar instanceof xcc) {
                                if (z2) {
                                    uteVar.a = 64;
                                    uteVar.d = wccVar;
                                }
                            } else if (!z5 || (wccVar instanceof udc) || (wccVar instanceof kdc)) {
                                if (((wccVar instanceof ydc) || (wccVar instanceof udc)) && (str2 = wccVar.url) != null) {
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
                                if (!(wccVar instanceof ndc) || z2) {
                                    uteVar.a = 128;
                                    uteVar.d = wccVar;
                                    if (wccVar instanceof udc) {
                                        uteVar.a = 1152;
                                    }
                                }
                            }
                            i8++;
                            size = i5;
                        }
                        int size2 = arrayList2.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            ute uteVar2 = (ute) arrayList2.get(i12);
                            if ((uteVar2.a & 256) == 0 || uteVar.b < uteVar2.b || uteVar.c > uteVar2.c) {
                                int i13 = uteVar.b;
                                int i14 = uteVar2.b;
                                if (i13 > i14) {
                                    int i15 = uteVar2.c;
                                    if (i13 < i15) {
                                        if (uteVar.c < i15) {
                                            ute uteVar3 = new ute(uteVar);
                                            uteVar3.c(uteVar2);
                                            arrayList2.add(i12 + 1, uteVar3);
                                            ute uteVar4 = new ute(uteVar2);
                                            uteVar4.b = uteVar.c;
                                            i12 += 2;
                                            size2 += 2;
                                            arrayList2.add(i12, uteVar4);
                                        } else {
                                            ute uteVar5 = new ute(uteVar);
                                            uteVar5.c(uteVar2);
                                            uteVar5.c = uteVar2.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, uteVar5);
                                        }
                                        int i16 = uteVar.b;
                                        uteVar.b = uteVar2.c;
                                        uteVar2.c = i16;
                                    }
                                } else {
                                    int i17 = uteVar.c;
                                    if (i14 < i17) {
                                        i7 = size;
                                        int i18 = uteVar2.c;
                                        if (i17 == i18) {
                                            uteVar2.c(uteVar);
                                        } else if (i17 < i18) {
                                            ute uteVar6 = new ute(uteVar2);
                                            uteVar6.c(uteVar);
                                            uteVar6.c = uteVar.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, uteVar6);
                                            uteVar2.b = uteVar.c;
                                        } else {
                                            ute uteVar7 = new ute(uteVar);
                                            uteVar7.b = uteVar2.c;
                                            i12++;
                                            size2++;
                                            arrayList2.add(i12, uteVar7);
                                            uteVar2.c(uteVar);
                                        }
                                        uteVar.c = i14;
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
                        if (uteVar.b < uteVar.c) {
                            arrayList2.add(uteVar);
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
                ute uteVar8 = (ute) arrayList2.get(i19);
                int i22 = uteVar8.b;
                if (i22 >= 0 && i22 < (i3 = uteVar8.c) && i3 <= a.length() && (i != 1 || (uteVar8.d instanceof ldc))) {
                    wcc wccVar2 = uteVar8.d;
                    if (wccVar2 != null) {
                        int i23 = wccVar2.offset;
                        str = TextUtils.substring(a, i23, wccVar2.length + i23);
                    } else {
                        str = null;
                    }
                    wcc wccVar3 = uteVar8.d;
                    if (!(wccVar3 instanceof cdc)) {
                        if ((wccVar3 instanceof ldc) || (wccVar3 instanceof ndc)) {
                            charSequence2 = a;
                            spannable = spannable2;
                            b = b2;
                            i4 = jq7.Y3;
                        } else if (wccVar3 instanceof ddc) {
                            charSequence2 = a;
                            spannable = spannable2;
                            i4 = 250;
                            b = b2;
                        } else if (!(wccVar3 instanceof jdc)) {
                            charSequence2 = a;
                            if (wccVar3 instanceof ydc) {
                                if (i20 < 250) {
                                    i20++;
                                    if (!str.toLowerCase().contains("://")) {
                                        boolean z8 = sw0.U0;
                                        str = (sw0.n(Uri.parse(str)) ? "tonsite://" : "http://").concat(str);
                                    }
                                    String replaceAll = str.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                                    if (i4h.l(replaceAll)) {
                                        spannable = spannable2;
                                        b = b2;
                                        z7 = true;
                                        i19++;
                                        spannable2 = spannable;
                                        b2 = b;
                                        a = charSequence2;
                                    } else {
                                        spannable2.setSpan(new bff(replaceAll, uteVar8), uteVar8.b, uteVar8.c, 33);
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
                            } else if (wccVar3 instanceof kdc) {
                                if (i20 < 250) {
                                    i20++;
                                    spannable2.setSpan(new zo4(str, uteVar8, (kdc) uteVar8.d), uteVar8.b, uteVar8.c, 33);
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
                                if (wccVar3 instanceof vdc) {
                                    spannable2.setSpan(new dff(b50.i("tonaddress:", str), uteVar8), uteVar8.b, uteVar8.c, 33);
                                } else if (wccVar3 instanceof ycc) {
                                    spannable2.setSpan(new dff(b50.i("card:", str), uteVar8), uteVar8.b, uteVar8.c, 33);
                                } else if (wccVar3 instanceof qdc) {
                                    String i24 = x98.i(str, false);
                                    if (str.startsWith("+")) {
                                        i24 = b50.i("+", i24);
                                    }
                                    spannable2.setSpan(new dff(b50.i("tel:", i24), uteVar8), uteVar8.b, uteVar8.c, 33);
                                } else {
                                    if (wccVar3 instanceof udc) {
                                        if (i20 < 250) {
                                            i20++;
                                            String str3 = wccVar3.url;
                                            if (str3 != null) {
                                                str3 = str3.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                                            }
                                            if (!i4h.l(str3)) {
                                                spannable2.setSpan(new fff(str3, uteVar8), uteVar8.b, uteVar8.c, 33);
                                            }
                                        }
                                        spannable = spannable2;
                                        b = b2;
                                        i19++;
                                        spannable2 = spannable;
                                        b2 = b;
                                        a = charSequence2;
                                    } else if (wccVar3 instanceof odc) {
                                        spannable2.setSpan(new gff(String.valueOf(((odc) uteVar8.d).user_id), b2, uteVar8), uteVar8.b, uteVar8.c, 33);
                                    } else if (wccVar3 instanceof xcc) {
                                        spannable2.setSpan(new gff(String.valueOf(((xcc) uteVar8.d).user_id.user_id), b2, uteVar8), uteVar8.b, uteVar8.c, 33);
                                    } else if ((uteVar8.a & 4) != 0) {
                                        Spannable spannable3 = spannable2;
                                        byte b3 = b2;
                                        spannable = spannable3;
                                        b = b3;
                                        spannable.setSpan(new cff(spannable3, uteVar8.b, uteVar8.c, b3, uteVar8), uteVar8.b, uteVar8.c, 33);
                                        z6 = false;
                                    } else {
                                        spannable = spannable2;
                                        b = b2;
                                        spannable.setSpan(new vte(uteVar8, 0), uteVar8.b, uteVar8.c, 33);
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
                            spannable2.setSpan(new fff(b50.i("mailto:", str), uteVar8), uteVar8.b, uteVar8.c, 33);
                            charSequence2 = a;
                            spannable = spannable2;
                            b = b2;
                            z6 = false;
                        }
                        if (i20 < i4) {
                            i20++;
                            spannable.setSpan(new dff(str, uteVar8), uteVar8.b, uteVar8.c, 33);
                            z6 = false;
                        } else {
                            i19++;
                            spannable2 = spannable;
                            b2 = b;
                            a = charSequence2;
                        }
                    } else if (i20 < 250) {
                        i20++;
                        spannable2.setSpan(new aff(str, b2, uteVar8), uteVar8.b, uteVar8.c, 33);
                        charSequence2 = a;
                        spannable = spannable2;
                        b = b2;
                        z6 = false;
                    }
                    if (!z6 && (uteVar8.a & 256) != 0 && i21 < 100) {
                        i21++;
                        spannable.setSpan(new vte(uteVar8, 0), uteVar8.b, uteVar8.c, 33);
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
                wcc wccVar4 = (wcc) arrayList3.get(i26);
                if (wccVar4.length > 0 && (i2 = wccVar4.offset) >= 0 && i2 < charSequence3.length()) {
                    if (wccVar4.offset + wccVar4.length > charSequence3.length()) {
                        wccVar4.length = charSequence3.length() - wccVar4.offset;
                    }
                    if (wccVar4 instanceof zcc) {
                        int i27 = wccVar4.offset;
                        d39.d(spannable4, i27, wccVar4.length + i27, wccVar4.collapsed);
                    } else if (wccVar4 instanceof rdc) {
                        if (i25 < 50) {
                            i25++;
                            int i28 = wccVar4.offset;
                            int i29 = wccVar4.length + i28;
                            spannable4.setSpan(new uj2(wccVar4.language, spannable4.subSequence(i28, i29).toString(), true), i28, i29, 33);
                        }
                    } else if (wccVar4 instanceof idc) {
                        int i30 = wccVar4.offset;
                        spannable4.setSpan(new goa(), i30, wccVar4.length + i30, 33);
                    }
                }
            }
        }
        return z7;
    }

    public static dsb b0(prc prcVar, ArrayList arrayList) {
        if (arrayList != null && prcVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oic oicVar = (oic) obj;
                if (oicVar instanceof okc) {
                    return pm.a0(((okc) oicVar).video_id, prcVar.documents);
                }
                if (oicVar instanceof bjc) {
                    return b0(prcVar, ((bjc) oicVar).items);
                }
                if (oicVar instanceof gkc) {
                    return b0(prcVar, ((gkc) oicVar).items);
                }
            }
        }
        return null;
    }

    public static boolean b5(dsb dsbVar) {
        return dsbVar != null && c5(dsbVar);
    }

    public static void c0(ArrayList arrayList, long j) {
        if (arrayList == null || arrayList.isEmpty() || j == 0) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            a9c a9cVar = (a9c) arrayList.get(i);
            if (a9cVar instanceof mgc) {
                qmc qmcVar = new qmc();
                a9cVar.peer_id = qmcVar;
                qmcVar.channel_id = j;
            }
        }
    }

    public static boolean c5(dsb dsbVar) {
        if (dsbVar != null) {
            for (int i = 0; i < dsbVar.attributes.size(); i++) {
                esb esbVar = dsbVar.attributes.get(i);
                if ((esbVar instanceof msb) || (esbVar instanceof isb)) {
                    return "video/webm".equals(dsbVar.mime_type);
                }
            }
        }
        return false;
    }

    public static void c6(int i, a9c a9cVar) {
        a9cVar.unread = (i & 1) == 0;
        a9cVar.media_unread = (i & 2) == 0;
    }

    public static void d(CharSequence charSequence, boolean z) {
        e(z, charSequence, true, false, false);
    }

    public static void d0(oic oicVar, int i, SpannableStringBuilder spannableStringBuilder, prc prcVar) {
        if ((oicVar instanceof mkc) || (oicVar instanceof njc) || (oicVar instanceof ikc) || (oicVar instanceof ojc) || (oicVar instanceof pjc) || (oicVar instanceof qjc) || (oicVar instanceof rjc) || (oicVar instanceof sjc) || (oicVar instanceof tjc) || (oicVar instanceof vic) || (oicVar instanceof ekc)) {
            g0(oicVar.text, i, spannableStringBuilder, 1);
            return;
        }
        int i2 = 0;
        if ((oicVar instanceof akc) || (oicVar instanceof ljc) || (oicVar instanceof ujc)) {
            g0(oicVar.text, i, spannableStringBuilder, 0);
            return;
        }
        if (oicVar instanceof wic) {
            wic wicVar = (wic) oicVar;
            while (i2 < wicVar.blocks.size()) {
                if (i2 > 0) {
                    spannableStringBuilder.append("  ");
                }
                d0(wicVar.blocks.get(i2), i, spannableStringBuilder, prcVar);
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append("…");
                    return;
                }
                i2++;
            }
            return;
        }
        if (oicVar instanceof ejc) {
            g0(((ejc) oicVar).title, i, spannableStringBuilder, 0);
            return;
        }
        if (oicVar instanceof tic) {
            g0(((tic) oicVar).author, i, spannableStringBuilder, 0);
            return;
        }
        dsb dsbVar = null;
        if (oicVar instanceof xjc) {
            spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_formula, "fx")).append(" ").append((CharSequence) md6.M0(2131754859, null));
            return;
        }
        if (oicVar instanceof wjc) {
            spannableStringBuilder.append((CharSequence) md6.M0(2131748296, null));
            rkc rkcVar = oicVar.caption;
            if (rkcVar == null || (rkcVar.text instanceof fsc)) {
                return;
            }
            spannableStringBuilder.append("  ");
            g0(oicVar.caption.text, i, spannableStringBuilder, 0);
            return;
        }
        if (oicVar instanceof dkc) {
            g0(oicVar.text, i, spannableStringBuilder, 4);
            return;
        }
        if (oicVar instanceof vjc) {
            vjc vjcVar = (vjc) oicVar;
            for (int i3 = 0; i3 < vjcVar.items.size(); i3++) {
                if (i3 > 0) {
                    spannableStringBuilder.append("  ");
                }
                skc skcVar = vjcVar.items.get(i3);
                if (skcVar instanceof vkc) {
                    vkc vkcVar = (vkc) skcVar;
                    if (vkcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(vkcVar.checked)).append(" ");
                    } else {
                        spannableStringBuilder.append("• ");
                    }
                    g0(vkcVar.text, i, spannableStringBuilder, 0);
                } else if (skcVar instanceof tkc) {
                    tkc tkcVar = (tkc) skcVar;
                    if (tkcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(tkcVar.checked)).append(" ");
                    } else {
                        spannableStringBuilder.append("• ");
                    }
                    for (int i4 = 0; i4 < tkcVar.blocks.size(); i4++) {
                        if (i4 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        d0(tkcVar.blocks.get(i4), i, spannableStringBuilder, prcVar);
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
        if (oicVar instanceof yjc) {
            yjc yjcVar = (yjc) oicVar;
            for (int i5 = 0; i5 < yjcVar.items.size(); i5++) {
                if (i5 > 0) {
                    spannableStringBuilder.append("  ");
                }
                xkc xkcVar = yjcVar.items.get(i5);
                if (xkcVar instanceof alc) {
                    alc alcVar = (alc) xkcVar;
                    spannableStringBuilder.append((CharSequence) alcVar.num);
                    spannableStringBuilder.append(". ");
                    if (alcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(alcVar.checked)).append(" ");
                    }
                    g0(alcVar.text, i, spannableStringBuilder, 0);
                } else if (xkcVar instanceof ykc) {
                    ykc ykcVar = (ykc) xkcVar;
                    spannableStringBuilder.append((CharSequence) ykcVar.num);
                    spannableStringBuilder.append(". ");
                    if (ykcVar.checkbox) {
                        spannableStringBuilder.append((CharSequence) M(ykcVar.checked)).append(" ");
                    }
                    for (int i6 = 0; i6 < ykcVar.blocks.size(); i6++) {
                        if (i6 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        d0(ykcVar.blocks.get(i6), i, spannableStringBuilder, prcVar);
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
        if (oicVar instanceof kkc) {
            spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_preview_table, "⊞")).append(" ");
            qrc qrcVar = ((kkc) oicVar).title;
            if (qrcVar == null || (qrcVar instanceof fsc)) {
                spannableStringBuilder.append((CharSequence) md6.M0(2131754850, null));
                return;
            } else {
                g0(qrcVar, i, spannableStringBuilder, 0);
                return;
            }
        }
        if (oicVar instanceof ric) {
            ric ricVar = (ric) oicVar;
            while (true) {
                if (i2 >= prcVar.documents.size()) {
                    break;
                }
                if (prcVar.documents.get(i2).id == ricVar.audio_id) {
                    dsbVar = prcVar.documents.get(i2);
                    break;
                }
                i2++;
            }
            if (dsbVar != null) {
                gsb gsbVar = (gsb) pm.W(gsb.class, dsbVar.attributes);
                jsb jsbVar = (jsb) pm.W(jsb.class, dsbVar.attributes);
                if (gsbVar == null) {
                    if (jsbVar == null || jsbVar.file_name == null) {
                        return;
                    }
                    spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) jsbVar.file_name);
                    return;
                }
                if (!TextUtils.isEmpty(gsbVar.title) && !TextUtils.isEmpty(gsbVar.performer)) {
                    spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) gsbVar.performer).append(" – ").append((CharSequence) gsbVar.title);
                    return;
                }
                if (!TextUtils.isEmpty(gsbVar.title)) {
                    spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) gsbVar.title);
                    return;
                } else {
                    if (jsbVar == null || jsbVar.file_name == null) {
                        return;
                    }
                    spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_audio_preview, "🎵")).append(" ").append((CharSequence) jsbVar.file_name);
                    return;
                }
            }
            return;
        }
        if (oicVar instanceof gjc) {
            dsb a0 = pm.a0(((gjc) oicVar).document_id, prcVar.documents);
            if (a0 != null) {
                String D = sc4.D(a0);
                SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) j6(R.drawable.msg_filled_data_files, "📎")).append(" ");
                if (TextUtils.isEmpty(D)) {
                    D = md6.M0(2131753928, null);
                }
                append.append((CharSequence) D);
                return;
            }
            return;
        }
        if (oicVar instanceof djc) {
            d0(((djc) oicVar).cover, i, spannableStringBuilder, prcVar);
            return;
        }
        if (oicVar instanceof bkc) {
            spannableStringBuilder.append((CharSequence) md6.M0(2131753901, null));
            return;
        }
        if (oicVar instanceof okc) {
            spannableStringBuilder.append((CharSequence) md6.M0(2131753886, null));
            return;
        }
        if (oicVar instanceof bjc) {
            spannableStringBuilder.append((CharSequence) md6.M0(2131754891, null));
            return;
        }
        if (oicVar instanceof gkc) {
            spannableStringBuilder.append((CharSequence) md6.M0(2131754851, null));
            return;
        }
        if (oicVar instanceof nkc) {
            spannableStringBuilder.append((CharSequence) md6.M0(2131743184, null));
            return;
        }
        if (oicVar instanceof zic) {
            zic zicVar = (zic) oicVar;
            for (int i7 = 0; i7 < zicVar.buttons.size(); i7++) {
                if (i7 > 0) {
                    spannableStringBuilder.append("  ");
                }
                g0(zicVar.buttons.get(i7).text, i, spannableStringBuilder, 0);
            }
        }
    }

    public static void e(boolean z, CharSequence charSequence, boolean z2, boolean z4, boolean z5) {
        if ((charSequence instanceof Spannable) && N(charSequence)) {
            try {
                pm.c((Spannable) charSequence, 1, z5, false);
            } catch (Exception e) {
                xc4.g(e, true);
            }
            h(z, charSequence, z2, 0, 0, z4);
        }
    }

    public static SpannableStringBuilder e0(prc prcVar) {
        return f0(prcVar, 1024);
    }

    public static long e1(a9c a9cVar) {
        return G1(a9cVar.from_id);
    }

    public static boolean e3(int i, n57 n57Var) {
        efc efcVar;
        u1d u1dVar;
        fec r1 = r1(n57Var);
        if ((r1 instanceof efc) && (u1dVar = (efcVar = (efc) r1).todo) != null && u1dVar.list != null) {
            for (int i2 = 0; i2 < efcVar.completions.size(); i2++) {
                if (efcVar.completions.get(i2).id == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e5(dsb dsbVar) {
        if (dsbVar != null) {
            for (int i = 0; i < dsbVar.attributes.size(); i++) {
                esb esbVar = dsbVar.attributes.get(i);
                if (esbVar instanceof gsb) {
                    return esbVar.voice;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder f0(prc prcVar, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (prcVar != null) {
            ArrayList b = voe.b(prcVar.blocks);
            for (int i2 = 0; i2 < b.size(); i2++) {
                oic oicVar = (oic) b.get(i2);
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) "  ");
                }
                d0(oicVar, i, spannableStringBuilder, prcVar);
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
    public static CharSequence f2(fob fobVar) {
        String str;
        if (fobVar instanceof gob) {
            return md6.M0(2131754244, null);
        }
        if (!(fobVar instanceof iob)) {
            return md6.M0(2131747711, null);
        }
        iob iobVar = (iob) fobVar;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < iobVar.reactions.size(); i++) {
            if (i != 0) {
                spannableStringBuilder.append((CharSequence) " ");
            }
            zpc zpcVar = iobVar.reactions.get(i);
            if (zpcVar instanceof eqc) {
                str = ((eqc) zpcVar).emoticon;
            } else if (zpcVar instanceof dqc) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d");
                spannableStringBuilder2.setSpan(new pn(((dqc) zpcVar).document_id, (Paint.FontMetricsInt) null), 0, 1, 0);
                str = spannableStringBuilder2;
            } else {
                str = "";
            }
            spannableStringBuilder.append(lw3.m(str, null, false, null, 0));
        }
        return spannableStringBuilder;
    }

    public static boolean f4(a9c a9cVar) {
        TLRPC.Photo photo;
        prc prcVar;
        if (a9cVar != null && (prcVar = a9cVar.rich_message) != null) {
            return X(prcVar, voe.b(prcVar.blocks)) != null;
        }
        if (s1(a9cVar) instanceof ifc) {
            return (s1(a9cVar).webpage.photo instanceof TLRPC.TL_photo) && !(s1(a9cVar).webpage.document instanceof rsb);
        }
        b9c b9cVar = a9cVar.action;
        return (b9cVar == null || (photo = b9cVar.photo) == null) ? s1(a9cVar) instanceof zec : photo instanceof TLRPC.TL_photo;
    }

    public static boolean f5(a9c a9cVar) {
        return s1(a9cVar) instanceof ifc ? e5(s1(a9cVar).webpage.document) : s1(a9cVar) != null && e5(s1(a9cVar).document);
    }

    public static void g(int i, sfc sfcVar, int i2, long j, boolean z) {
        wfc wfcVar = null;
        aqc aqcVar = null;
        for (int i3 = 0; i3 < sfcVar.results.size(); i3++) {
            if (sfcVar.results.get(i3).reaction instanceof gqc) {
                aqcVar = sfcVar.results.get(i3);
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 >= sfcVar.top_reactors.size()) {
                break;
            }
            if (sfcVar.top_reactors.get(i4).my) {
                wfcVar = sfcVar.top_reactors.get(i4);
                break;
            }
            i4++;
        }
        if (aqcVar == null && i2 > 0) {
            aqcVar = new bqc();
            aqcVar.reaction = new gqc();
            sfcVar.results.add(0, aqcVar);
        }
        if (aqcVar != null) {
            aqcVar.chosen = z;
            int max = Math.max(0, aqcVar.count + i2);
            aqcVar.count = max;
            if (max <= 0) {
                sfcVar.results.remove(aqcVar);
            }
        }
        if (wfcVar == null && i2 > 0) {
            wfcVar = new wfc();
            wfcVar.my = true;
            sfcVar.top_reactors.add(wfcVar);
        }
        if (wfcVar != null) {
            wfcVar.count = Math.max(0, wfcVar.count + i2);
            wfcVar.anonymous = j == 2666000;
            if (j == 0 || j == 2666000) {
                wfcVar.peer_id = rd7.w1(i).C1(yhf.h(i).e());
            } else {
                wfcVar.peer_id = rd7.w1(i).C1(j);
            }
            if (wfcVar.count <= 0) {
                sfcVar.top_reactors.remove(wfcVar);
            }
        }
    }

    public static void g0(qrc qrcVar, int i, SpannableStringBuilder spannableStringBuilder, int i2) {
        if (qrcVar != null) {
            int length = spannableStringBuilder.length();
            if (qrcVar instanceof psc) {
                spannableStringBuilder.append((CharSequence) ((psc) qrcVar).text_plain);
            } else if (qrcVar instanceof yrc) {
                g0(qrcVar.text, i, spannableStringBuilder, i2);
            } else if (qrcVar instanceof wrc) {
                g0(qrcVar.text, i, spannableStringBuilder, i2 | 1);
            } else if (qrcVar instanceof jsc) {
                g0(qrcVar.text, i, spannableStringBuilder, i2 | 2);
            } else if (qrcVar instanceof vsc) {
                g0(qrcVar.text, i, spannableStringBuilder, i2 | 16);
            } else if (qrcVar instanceof rsc) {
                g0(qrcVar.text, i, spannableStringBuilder, i2 | 8);
            } else if (qrcVar instanceof gsc) {
                g0(qrcVar.text, i, spannableStringBuilder, i2 | 4);
            } else if (qrcVar instanceof qsc) {
                g0(qrcVar.text, i, spannableStringBuilder, i2 | 256);
            } else if (qrcVar instanceof wsc) {
                g0(qrcVar.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    ute uteVar = new ute();
                    uteVar.a = i2;
                    spannableStringBuilder.setSpan(new bff(((wsc) qrcVar).url, uteVar), length, spannableStringBuilder.length(), 33);
                }
            } else if (qrcVar instanceof esc) {
                g0(qrcVar.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    ute uteVar2 = new ute();
                    uteVar2.a = i2;
                    spannableStringBuilder.setSpan(new fff("mailto:" + ((esc) qrcVar).email, uteVar2), length, spannableStringBuilder.length(), 33);
                }
            } else if (qrcVar instanceof lsc) {
                spannableStringBuilder.append((CharSequence) j6(R.drawable.iv_formula, "fx")).append(" ").append((CharSequence) md6.M0(2131754859, null));
            } else if (qrcVar instanceof osc) {
                g0(qrcVar.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    osc oscVar = (osc) qrcVar;
                    String i3 = x98.i(oscVar.phone, false);
                    if (oscVar.phone.startsWith("+")) {
                        i3 = b50.i("+", i3);
                    }
                    ute uteVar3 = new ute();
                    uteVar3.a = i2;
                    spannableStringBuilder.setSpan(new dff(b50.i("tel:", i3), uteVar3), length, spannableStringBuilder.length(), 33);
                }
            } else if (qrcVar instanceof asc) {
                ArrayList<qrc> arrayList = ((asc) qrcVar).texts;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    qrc qrcVar2 = arrayList.get(i4);
                    i4++;
                    g0(qrcVar2, i, spannableStringBuilder, i2);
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
            ute uteVar4 = new ute();
            uteVar4.a = i2;
            spannableStringBuilder.setSpan(new vte(uteVar4, 0), length, spannableStringBuilder.length(), 33);
        }
    }

    public static int g1(b9c b9cVar) {
        return Math.round(b9cVar.days / 30.0f);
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
        dff dffVar;
        Object[] objArr;
        dff affVar;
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
                    xc4.g(e, z5);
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
                    dff dffVar2 = null;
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
                                    dffVar = new dff("video?" + i9, (ute) null);
                                } else {
                                    dffVar = new dff("audio?" + i9, (ute) null);
                                }
                                dffVar2 = dffVar;
                                dffVar2.d = charSequence2;
                                if (dffVar2 == null) {
                                    if (z4 && (objArr = (ClickableSpan[]) spannable.getSpans(start, end, ClickableSpan.class)) != null && objArr.length > 0) {
                                        spannable.removeSpan(objArr[i3]);
                                    }
                                    spannable.setSpan(dffVar2, start, end, i3);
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
                                affVar = new dff("https://instagram.com/" + charSequence.subSequence(start + 1, end).toString(), (ute) null);
                            } else {
                                affVar = new dff("https://www.instagram.com/explore/tags/" + charSequence.subSequence(start + 1, end).toString(), (ute) null);
                            }
                        } else if (i == 2) {
                            if (charAt == '@') {
                                affVar = new dff("https://twitter.com/" + charSequence.subSequence(start + 1, end).toString(), (ute) null);
                            } else {
                                affVar = new dff("https://twitter.com/hashtag/" + charSequence.subSequence(start + 1, end).toString(), (ute) null);
                            }
                        } else if (charSequence.charAt(start) != '/') {
                            String charSequence3 = charSequence.subSequence(start, end).toString();
                            if (charSequence3 != null) {
                                charSequence3 = charSequence3.replaceAll("∕|⁄|%E2%81%84|%E2%88%95", "/");
                            }
                            i5 = i6;
                            i4 = i8;
                            dffVar2 = new dff(charSequence3, (ute) null);
                            if (dffVar2 == null) {
                            }
                            i6 = i5;
                        } else if (z2) {
                            affVar = new aff(charSequence.subSequence(start, end).toString(), z ? 1 : 0, null);
                        } else {
                            i5 = i6;
                            i4 = i8;
                            if (dffVar2 == null) {
                            }
                            i6 = i5;
                        }
                        i5 = i6;
                        dffVar2 = affVar;
                        i4 = i8;
                        if (dffVar2 == null) {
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

    public static long h2(int i, a9c a9cVar, int i2) {
        long j2 = j2(i, a9cVar, h3h.a(i2, 1), h3h.a(i2, 4));
        if (j2 == 0 && h3h.a(i2, 8)) {
            return -1L;
        }
        return j2;
    }

    public static boolean h4(vzc vzcVar) {
        uzc uzcVar;
        if (vzcVar != null && (uzcVar = vzcVar.set) != null && !uzcVar.emojis) {
            return false;
        }
        ArrayList<dsb> arrayList = vzcVar instanceof xzc ? ((xzc) vzcVar).documents : vzcVar.covers;
        if (vzcVar != null && arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (!A3(arrayList.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h6(a9c a9cVar) {
        int i;
        if ((a9cVar == null || a9cVar.media == null || !((e5(J0(a9cVar)) || w4(a9cVar)) && a9cVar.media.ttl_seconds == Integer.MAX_VALUE)) && !(s1(a9cVar) instanceof yec)) {
            return a9cVar instanceof TLRPC.TL_message_secret ? ((s1(a9cVar) instanceof zec) || Z4(a9cVar)) && (i = a9cVar.ttl) > 0 && i <= 60 : ((s1(a9cVar) instanceof zec) || (s1(a9cVar) instanceof kec)) && s1(a9cVar).ttl_seconds != 0;
        }
        return true;
    }

    public static CharSequence i0(h1d h1dVar, boolean z) {
        eve.M();
        TextPaint textPaint = eve.m2;
        if (textPaint == null) {
            textPaint = new TextPaint(1);
            textPaint.setTypeface(pm.o());
            textPaint.setTextSize(pm.M(Math.max(16, yda.S0) - 2));
        }
        return k0(h1dVar, z, false, textPaint);
    }

    public static long i2(int i, a9c a9cVar, boolean z) {
        return j2(i, a9cVar, z, false);
    }

    public static boolean i4(jpd jpdVar) {
        uzc uzcVar;
        if ((jpdVar == null || (uzcVar = jpdVar.set) == null || uzcVar.emojis) && jpdVar != null && jpdVar.documents != null) {
            for (int i = 0; i < jpdVar.documents.size(); i++) {
                if (!A3(jpdVar.documents.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i5(bfc bfcVar) {
        ioc iocVar;
        if (bfcVar != null && (iocVar = bfcVar.results) != null && !iocVar.results.isEmpty()) {
            int size = bfcVar.results.results.size();
            for (int i = 0; i < size; i++) {
                if (bfcVar.results.results.get(i).voters > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence j0(h1d h1dVar, boolean z, TextPaint textPaint) {
        return k0(h1dVar, z, false, textPaint);
    }

    public static long j2(int i, a9c a9cVar, boolean z, boolean z2) {
        int i2;
        long e = yhf.h(i).e();
        if (z2) {
            return z1(a9cVar);
        }
        if ((a9cVar.flags & TLObject.FLAG_30) != 0 && pth.n(a9cVar.peer_id) == e) {
            i2 = a9cVar.quick_reply_shortcut_id;
        } else {
            if (!z && i >= 0 && pth.n(a9cVar.peer_id) == e) {
                return Y1(e, a9cVar);
            }
            b9c b9cVar = a9cVar.action;
            if (b9cVar instanceof qcc) {
                i2 = a9cVar.id;
            } else {
                agc agcVar = a9cVar.reply_to;
                if (agcVar == null || !agcVar.forum_topic) {
                    return z ? 1L : 0L;
                }
                if (!(a9cVar instanceof ogc) || (b9cVar instanceof mbc)) {
                    i2 = agcVar.reply_to_top_id;
                    if (i2 == 0) {
                        i2 = agcVar.reply_to_msg_id;
                    }
                } else {
                    i2 = agcVar.reply_to_msg_id;
                    if (i2 == 0) {
                        i2 = agcVar.reply_to_top_id;
                    }
                }
            }
        }
        return i2;
    }

    public static boolean j3(dsb dsbVar) {
        if (dsbVar != null) {
            for (int i = 0; i < dsbVar.attributes.size(); i++) {
                if (dsbVar.attributes.get(i) instanceof ksb) {
                    return true;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder j6(int i, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new jm2(i, 0), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static CharSequence k0(h1d h1dVar, boolean z, boolean z2, TextPaint textPaint) {
        if (h1dVar == null || h1dVar.text == null) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(h1dVar.text);
        b(spannableStringBuilder, h1dVar.entities, z, false, z2, false, 0);
        return Q5(lw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), h1dVar.entities, textPaint.getFontMetricsInt(), false);
    }

    public static int k1(ghb ghbVar) {
        int t2 = (int) t2(ghbVar.content);
        return t2 == 0 ? (int) t2(ghbVar.thumb) : t2;
    }

    public static int k2(a9c a9cVar) {
        int i = !a9cVar.unread ? 1 : 0;
        return !a9cVar.media_unread ? i | 2 : i;
    }

    public static boolean k3(dsb dsbVar) {
        if (dsbVar != null && !dsbVar.thumbs.isEmpty()) {
            int size = dsbVar.thumbs.size();
            for (int i = 0; i < size; i++) {
                qnc qncVar = dsbVar.thumbs.get(i);
                if (qncVar != null && !(qncVar instanceof vnc) && (!(qncVar.location instanceof TLRPC.TL_fileLocationUnavailable) || qncVar.bytes != null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean k4(dsb dsbVar) {
        if (dsbVar != null && dsbVar.thumbs != null) {
            for (int i = 0; i < dsbVar.video_thumbs.size(); i++) {
                if ("f".equals(dsbVar.video_thumbs.get(i).type)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean k5(bfc bfcVar) {
        ioc iocVar;
        if (bfcVar != null && (iocVar = bfcVar.results) != null && !iocVar.results.isEmpty()) {
            int size = bfcVar.results.results.size();
            for (int i = 0; i < size; i++) {
                if (bfcVar.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int[] l1(ghb ghbVar) {
        int[] u2 = u2(ghbVar.content);
        if (u2 != null) {
            return u2;
        }
        int[] u22 = u2(ghbVar.thumb);
        return u22 == null ? new int[]{0, 0} : u22;
    }

    public static a5c n1(dsb dsbVar) {
        if (dsbVar == null) {
            return null;
        }
        int size = dsbVar.attributes.size();
        for (int i = 0; i < size; i++) {
            esb esbVar = dsbVar.attributes.get(i);
            if ((esbVar instanceof msb) || (esbVar instanceof isb)) {
                a5c a5cVar = esbVar.stickerset;
                if (a5cVar instanceof j5c) {
                    return null;
                }
                return a5cVar;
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
            if (tLObject instanceof w8d) {
                w8d w8dVar = (w8d) tLObject;
                str = w8dVar.deleted ? md6.M0(2131748970, null) : wu2.m(0, w8dVar.first_name, w8dVar.last_name);
                K = hif.p(w8dVar);
                j = w8dVar.id;
            } else {
                jlb jlbVar = (jlb) tLObject;
                str = jlbVar.title;
                K = lc2.K(false, jlbVar);
                j = -jlbVar.id;
            }
            str2 = str;
            str3 = K;
            j2 = j;
        }
        if (i >= 0) {
            odc odcVar = new odc();
            odcVar.user_id = j2;
            odcVar.offset = i;
            odcVar.length = str2.length();
            arrayList.add(odcVar);
        }
        if (TextUtils.isEmpty(str3)) {
            return str2;
        }
        if (i >= 0) {
            odc odcVar2 = new odc();
            odcVar2.user_id = j2;
            odcVar2.offset = str2.length() + i + 2;
            odcVar2.length = str3.length() + 1;
            arrayList.add(odcVar2);
        }
        return String.format("%1$s (@%2$s)", str2, str3);
    }

    public static a5c o1(a9c a9cVar) {
        dsb J0 = J0(a9cVar);
        if (J0 != null) {
            return n1(J0);
        }
        return null;
    }

    public static String o2(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return md6.M0(2131743012, null).toLowerCase();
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

    public static boolean o4(a9c a9cVar) {
        if (a9cVar != null) {
            return ((a9cVar.flags & TLObject.FLAG_30) == 0 && a9cVar.quick_reply_shortcut == null) ? false : true;
        }
        return false;
    }

    public static boolean p(dsb dsbVar) {
        return (W2(dsbVar, true) || c5(dsbVar)) && a3i.e(1);
    }

    public static void p6(int i, long j, efc efcVar, int i2, boolean z, int i3) {
        int i4 = 0;
        while (i4 < efcVar.completions.size()) {
            if (efcVar.completions.get(i4).id == i2) {
                efcVar.completions.remove(i4);
                if (efcVar.completions.isEmpty()) {
                    efcVar.flags &= -2;
                }
                i4--;
            }
            i4++;
        }
        if (z) {
            r1d r1dVar = new r1d();
            r1dVar.id = i2;
            r1dVar.completed_by = rd7.w1(i).C1(j);
            r1dVar.date = i3;
            efcVar.flags |= 1;
            efcVar.completions.add(r1dVar);
        }
    }

    public static boolean q3(a9c a9cVar) {
        if (a9cVar != null) {
            return t3(a9cVar.id) || a9cVar.ephemeralReceiverBotId != 0;
        }
        return false;
    }

    public static boolean r(int i, boolean z, a9c a9cVar, jlb jlbVar) {
        klb klbVar;
        ylc ylcVar;
        if (a9cVar == null) {
            return false;
        }
        if (lc2.V(jlbVar) && (a9cVar.action instanceof x9c)) {
            return false;
        }
        if (a9cVar.id >= 0) {
            if (jlbVar == null && (ylcVar = a9cVar.peer_id) != null && ylcVar.channel_id != 0) {
                jlbVar = rd7.w1(i).O0(Long.valueOf(a9cVar.peer_id.channel_id));
            }
            if (lc2.T(jlbVar)) {
                if (!z || jlbVar.megagroup) {
                    boolean z2 = a9cVar.out;
                    if (z2 && (a9cVar instanceof ogc)) {
                        if (a9cVar.id == 1 || !lc2.y(13, jlbVar)) {
                            return false;
                        }
                    } else if (!z) {
                        if (a9cVar.id == 1) {
                            return false;
                        }
                        if (!jlbVar.creator && (((klbVar = jlbVar.admin_rights) == null || (!klbVar.delete_messages && (!z2 || (!jlbVar.megagroup && !klbVar.post_messages)))) && (!jlbVar.megagroup || !z2))) {
                            return false;
                        }
                    }
                } else if (!jlbVar.creator) {
                    klb klbVar2 = jlbVar.admin_rights;
                    if (klbVar2 == null) {
                        return false;
                    }
                    if (!klbVar2.delete_messages && !a9cVar.out) {
                        return false;
                    }
                }
            } else if (!z && !a9cVar.out && lc2.T(jlbVar)) {
                return false;
            }
        }
        return true;
    }

    public static fec r1(n57 n57Var) {
        a9c a9cVar;
        if (n57Var == null || (a9cVar = n57Var.k) == null) {
            return null;
        }
        fec fecVar = n57Var.a1;
        return fecVar != null ? fecVar : s1(a9cVar);
    }

    public static int r2(rsb rsbVar) {
        if (rsbVar != null) {
            int size = rsbVar.attributes.size();
            for (int i = 0; i < size; i++) {
                esb esbVar = rsbVar.attributes.get(i);
                if (esbVar instanceof psb) {
                    return esbVar.w;
                }
            }
        }
        return 0;
    }

    public static boolean r5(a9c a9cVar) {
        if (q3(a9cVar)) {
            return a9cVar.ephemeralReceiverBotId == -1 || a9cVar.ephemeralAnchorMsgId != 0;
        }
        return false;
    }

    public static fec s1(a9c a9cVar) {
        fec fecVar = a9cVar.media;
        return (fecVar == null || (fecVar instanceof yec) || fecVar.extended_media.isEmpty() || !(a9cVar.media.extended_media.get(0) instanceof aec)) ? a9cVar.media : ((aec) a9cVar.media.extended_media.get(0)).media;
    }

    public static boolean s3(a9c a9cVar) {
        return q3(a9cVar) && !r5(a9cVar);
    }

    public static void s6(ArrayList arrayList, List list) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qnc qncVar = (qnc) arrayList.get(i);
            if (qncVar != null) {
                int size2 = list.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size2) {
                        qnc qncVar2 = (qnc) list.get(i2);
                        if (!(qncVar2 instanceof vnc) && !(qncVar2 instanceof rnc) && qncVar2 != null && qncVar2.type.equals(qncVar.type)) {
                            qncVar.location = qncVar2.location;
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
    }

    public static double t2(scd scdVar) {
        if (scdVar == null) {
            return 0.0d;
        }
        int size = scdVar.attributes.size();
        for (int i = 0; i < size; i++) {
            esb esbVar = scdVar.attributes.get(i);
            if (esbVar instanceof psb) {
                return esbVar.duration;
            }
            if (esbVar instanceof gsb) {
                return esbVar.duration;
            }
        }
        return 0.0d;
    }

    public static boolean t3(int i) {
        return (i & 1879048192) == 1610612736;
    }

    public static void t5(a9c a9cVar, a9c a9cVar2) {
        if (a9cVar == null || a9cVar2 == null) {
            return;
        }
        a9cVar2.via_bot_id = a9cVar.via_bot_id;
        a9cVar2.via_bot_name = a9cVar.via_bot_name;
        int i = a9cVar.flags & 2048;
        int i2 = a9cVar2.flags;
        if (i != 0) {
            a9cVar2.flags = i2 | 2048;
        } else {
            a9cVar2.flags = i2 & (-2049);
        }
    }

    public static void t6(bfc bfcVar, ioc iocVar) {
        aoc aocVar;
        ArrayList<coc> arrayList;
        ArrayList arrayList2;
        byte[] bArr;
        ArrayList<coc> arrayList3;
        if (bfcVar == null || iocVar == null) {
            return;
        }
        int i = iocVar.flags & 2;
        boolean z = iocVar.min;
        if (i != 0) {
            if (!z || (arrayList3 = bfcVar.results.results) == null) {
                arrayList2 = null;
                bArr = null;
            } else {
                int size = arrayList3.size();
                arrayList2 = null;
                bArr = null;
                for (int i2 = 0; i2 < size; i2++) {
                    coc cocVar = bfcVar.results.results.get(i2);
                    if (cocVar.chosen) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(cocVar.option);
                    }
                    if (cocVar.correct) {
                        bArr = cocVar.option;
                    }
                }
            }
            ioc iocVar2 = bfcVar.results;
            ArrayList<coc> arrayList4 = iocVar.results;
            iocVar2.results = arrayList4;
            if (arrayList2 != null || bArr != null) {
                int size2 = arrayList4.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    coc cocVar2 = bfcVar.results.results.get(i3);
                    if (arrayList2 != null) {
                        int size3 = arrayList2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size3) {
                                break;
                            }
                            if (Arrays.equals(cocVar2.option, (byte[]) arrayList2.get(i4))) {
                                cocVar2.chosen = true;
                                arrayList2.remove(i4);
                                break;
                            }
                            i4++;
                        }
                        if (arrayList2.isEmpty()) {
                            arrayList2 = null;
                        }
                    }
                    if (bArr != null && Arrays.equals(cocVar2.option, bArr)) {
                        cocVar2.correct = true;
                        bArr = null;
                    }
                    if (arrayList2 == null && bArr == null) {
                        break;
                    }
                }
            }
            bfcVar.results.flags |= 2;
        } else if (!z && (aocVar = bfcVar.poll) != null && aocVar.hide_results_until_close && ((arrayList = iocVar.results) == null || arrayList.isEmpty())) {
            bfcVar.results.results = new ArrayList<>();
            ioc iocVar3 = bfcVar.results;
            iocVar3.flags = h3h.b(iocVar3.flags, 2, false);
        }
        if ((iocVar.flags & 4) != 0) {
            ioc iocVar4 = bfcVar.results;
            iocVar4.total_voters = iocVar.total_voters;
            iocVar4.flags |= 4;
        }
        if ((iocVar.flags & 8) != 0) {
            ioc iocVar5 = bfcVar.results;
            iocVar5.recent_voters = iocVar.recent_voters;
            iocVar5.flags |= 8;
        }
        if ((iocVar.flags & 16) != 0) {
            ioc iocVar6 = bfcVar.results;
            iocVar6.solution = iocVar.solution;
            iocVar6.solution_entities = iocVar.solution_entities;
            iocVar6.flags |= 16;
        }
        if (iocVar.min) {
            return;
        }
        ioc iocVar7 = bfcVar.results;
        iocVar7.has_unread_votes = iocVar.has_unread_votes;
        iocVar7.can_view_stats = iocVar.can_view_stats;
    }

    public static String u0(dsb dsbVar, boolean z) {
        if (dsbVar == null || "audio/ogg".equals(dsbVar.mime_type)) {
            return null;
        }
        int size = dsbVar.attributes.size();
        for (int i = 0; i < size; i++) {
            esb esbVar = dsbVar.attributes.get(i);
            if (esbVar instanceof gsb) {
                if (esbVar.voice) {
                    return null;
                }
                String str = esbVar.performer;
                String str2 = esbVar.title;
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

    public static long u1(fec fecVar) {
        xcd xcdVar;
        dsb dsbVar = (!(fecVar instanceof ifc) || (xcdVar = fecVar.webpage) == null) ? fecVar instanceof oec ? fecVar.game.document : fecVar != null ? fecVar.document : null : xcdVar.document;
        if (dsbVar != null) {
            return dsbVar.size;
        }
        return 0L;
    }

    public static int[] u2(scd scdVar) {
        if (scdVar == null) {
            return null;
        }
        int size = scdVar.attributes.size();
        for (int i = 0; i < size; i++) {
            esb esbVar = scdVar.attributes.get(i);
            if (esbVar instanceof lsb) {
                return new int[]{esbVar.w, esbVar.h};
            }
            if (esbVar instanceof psb) {
                return new int[]{esbVar.w, esbVar.h};
            }
        }
        return null;
    }

    public static boolean v4(dsb dsbVar) {
        if (dsbVar != null && "video/mp4".equals(dsbVar.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < dsbVar.attributes.size(); i3++) {
                esb esbVar = dsbVar.attributes.get(i3);
                if (esbVar instanceof psb) {
                    i = esbVar.w;
                    i2 = esbVar.h;
                    z = esbVar.round_message;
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

    public static void v6(a9c a9cVar, sfc sfcVar) {
        if (a9cVar == null || sfcVar == null) {
            return;
        }
        sfc sfcVar2 = a9cVar.reactions;
        if (sfcVar2 != null) {
            int size = sfcVar2.results.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                aqc aqcVar = a9cVar.reactions.results.get(i);
                int size2 = sfcVar.results.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    aqc aqcVar2 = sfcVar.results.get(i2);
                    if (b69.g(aqcVar.reaction, aqcVar2.reaction)) {
                        if (!z && sfcVar.min && aqcVar.chosen) {
                            aqcVar2.chosen = true;
                            z = true;
                        }
                        aqcVar2.lastDrawnPosition = aqcVar.lastDrawnPosition;
                    }
                }
                if (aqcVar.chosen) {
                    z = true;
                }
            }
        }
        a9cVar.reactions = sfcVar;
        a9cVar.flags |= TLObject.FLAG_20;
    }

    public static long w0(a9c a9cVar) {
        ylc ylcVar = a9cVar.peer_id;
        if (ylcVar != null) {
            return ylcVar.channel_id;
        }
        return 0L;
    }

    public static CharSequence w2() {
        if (B3 == null) {
            B3 = new SpannableStringBuilder("g");
            jm2 jm2Var = new jm2(R.drawable.msg_folders_groups, 0);
            jm2Var.L = 0.7f;
            jm2Var.M = 0.7f;
            B3.setSpan(jm2Var, 0, 1, 33);
        }
        return B3;
    }

    public static boolean w4(a9c a9cVar) {
        return (!(s1(a9cVar) instanceof ifc) || s1(a9cVar).webpage == null) ? s1(a9cVar) != null && v4(s1(a9cVar).document) : v4(s1(a9cVar).webpage.document);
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
            jm2 jm2Var = new jm2(R.drawable.mini_reply_user, 0);
            jm2Var.K = 0.9f;
            float M = pm.M(1.0f);
            jm2Var.r = 0.0f;
            jm2Var.s = M;
            ((SpannableStringBuilder) A3[0]).setSpan(jm2Var, 0, 1, 33);
        }
        return A3[0];
    }

    public static boolean y(dsb dsbVar) {
        String str;
        if (dsbVar != null && (str = dsbVar.mime_type) != null) {
            if (!(k3(dsbVar) && (str.equalsIgnoreCase("image/png") || str.equalsIgnoreCase("image/jpg") || str.equalsIgnoreCase("image/jpeg"))) && (Build.VERSION.SDK_INT < 26 || !str.equalsIgnoreCase("image/heic"))) {
                boolean z = i21.a;
            } else {
                for (int i = 0; i < dsbVar.attributes.size(); i++) {
                    esb esbVar = dsbVar.attributes.get(i);
                    if (esbVar instanceof lsb) {
                        lsb lsbVar = (lsb) esbVar;
                        return lsbVar.w < 6000 && lsbVar.h < 6000;
                    }
                }
            }
        }
        return false;
    }

    public static long z1(a9c a9cVar) {
        ylc ylcVar;
        if (a9cVar == null || (ylcVar = a9cVar.saved_peer_id) == null) {
            return 0L;
        }
        long j = ylcVar.chat_id;
        if (j == 0) {
            j = ylcVar.channel_id;
            if (j == 0) {
                return ylcVar.user_id;
            }
        }
        return -j;
    }

    public static boolean z3(a9c a9cVar) {
        return ((a9cVar.flags & 4) == 0 || a9cVar.fwd_from == null) ? false : true;
    }

    public static boolean z4(a9c a9cVar) {
        if (a9cVar instanceof TLRPC.TL_message_secret) {
            return ((s1(a9cVar) instanceof zec) || w4(a9cVar) || Z4(a9cVar)) && s1(a9cVar).ttl_seconds != 0;
        }
        if (a9cVar instanceof lgc) {
            return ((s1(a9cVar) instanceof zec) || (s1(a9cVar) instanceof kec)) && s1(a9cVar).ttl_seconds != 0;
        }
        return false;
    }

    public final int A0() {
        if (z2()) {
            return pm.M(52.0f);
        }
        return 0;
    }

    public final boolean A2() {
        fec fecVar = this.k.media;
        return (fecVar == null || (fecVar instanceof yec) || fecVar.extended_media.isEmpty()) ? false : true;
    }

    public final boolean A4() {
        a9c a9cVar = this.k;
        if (a9cVar.send_state == 2 && a9cVar.id < 0) {
            return true;
        }
        if (!this.r1 || a9cVar.id <= 0) {
            return false;
        }
        return a9cVar.date < ConnectionsManager.getInstance(this.K1).getCurrentTime() - (this.k.video_processing_pending ? jq7.W4 : 60);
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
        cec cecVar;
        if (this.D != 27) {
            if (!this.k2 && !this.o2 && !this.m2 && this.n2 == null && this.q2 == 0) {
                if (E0(this.k) < 0) {
                    jlb O0 = rd7.w1(this.K1).O0(Long.valueOf(-E0(this.k)));
                    if (!q3(this.k) || !lc2.V(O0)) {
                        if (O0 != null) {
                        }
                        z = false;
                    }
                }
                if (E4() || (!D3() && !C3() && !z && this.T == 0 && ((cecVar = this.k.fwd_from) == null || cecVar.saved_from_peer == null))) {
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
        dsb I0 = I0();
        if (I0 != null && !(I0 instanceof TLRPC.TL_documentEncrypted)) {
            if (yda.w0) {
                return true;
            }
            for (int i = 0; i < I0.attributes.size(); i++) {
                esb esbVar = I0.attributes.get(i);
                if (esbVar instanceof psb) {
                    return ((psb) esbVar).supports_streaming;
                }
            }
            if (yda.x0 && "video/x-matroska".equals(I0.mime_type)) {
                return true;
            }
        }
        return false;
    }

    public final int B0() {
        if (yda.B0 && !c4() && d3()) {
            return pm.M(3.0f);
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
        w8d b2;
        jlb O0;
        jlb jlbVar;
        dsb L0 = L0();
        if (L0 != null) {
            boolean z2 = false;
            for (int i = 0; i < L0.attributes.size(); i++) {
                esb esbVar = L0.attributes.get(i);
                if (!(esbVar instanceof gsb)) {
                    if (esbVar instanceof psb) {
                    }
                    if (z2) {
                        if (!z) {
                            return null;
                        }
                        if (!c4()) {
                            cec cecVar = this.k.fwd_from;
                            int i2 = this.K1;
                            if (cecVar != null) {
                                ylc ylcVar = cecVar.from_id;
                                if ((ylcVar instanceof umc) && ylcVar.user_id == yhf.h(i2).e()) {
                                }
                            }
                            a9c a9cVar = this.k;
                            cec cecVar2 = a9cVar.fwd_from;
                            if (cecVar2 != null) {
                                ylc ylcVar2 = cecVar2.from_id;
                                if (ylcVar2 instanceof qmc) {
                                    O0 = rd7.w1(i2).O0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
                                } else if (ylcVar2 instanceof smc) {
                                    O0 = rd7.w1(i2).O0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
                                } else if (ylcVar2 instanceof umc) {
                                    b2 = rd7.w1(i2).b2(Long.valueOf(this.k.fwd_from.from_id.user_id));
                                    jlbVar = null;
                                    if (b2 == null) {
                                        return hif.r(b2);
                                    }
                                    if (jlbVar != null) {
                                        return jlbVar.title;
                                    }
                                } else {
                                    String str = cecVar2.from_name;
                                    if (str != null) {
                                        return str;
                                    }
                                }
                                jlbVar = O0;
                                b2 = null;
                                if (b2 == null) {
                                }
                            }
                            ylc ylcVar3 = a9cVar.from_id;
                            if (ylcVar3 instanceof smc) {
                                O0 = rd7.w1(i2).O0(Long.valueOf(this.k.from_id.chat_id));
                            } else if (ylcVar3 instanceof qmc) {
                                O0 = rd7.w1(i2).O0(Long.valueOf(this.k.from_id.channel_id));
                            } else if (ylcVar3 != null || a9cVar.peer_id.channel_id == 0) {
                                b2 = rd7.w1(i2).b2(Long.valueOf(this.k.from_id.user_id));
                                jlbVar = null;
                                if (b2 == null) {
                                }
                            } else {
                                O0 = rd7.w1(i2).O0(Long.valueOf(this.k.peer_id.channel_id));
                            }
                            jlbVar = O0;
                            b2 = null;
                            if (b2 == null) {
                            }
                        }
                        return md6.M0(2131750383, null);
                    }
                } else if (!esbVar.voice) {
                    String str2 = esbVar.performer;
                    return (TextUtils.isEmpty(str2) && z) ? md6.M0(2131753854, null) : str2;
                }
                z2 = true;
                if (z2) {
                }
            }
        }
        return md6.M0(2131753854, null);
    }

    public final boolean B2() {
        fec fecVar = this.k.media;
        return (fecVar == null || (fecVar instanceof yec) || fecVar.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof bec)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B3() {
        jlb jlbVar;
        ylc ylcVar;
        ylc ylcVar2 = this.k.peer_id;
        jlb jlbVar2 = null;
        if (ylcVar2 != null) {
            long j = ylcVar2.channel_id;
            if (j != 0) {
                jlbVar = x0(null, null, j);
                if (!(this.k.peer_id instanceof qmc) && lc2.V(jlbVar)) {
                    return true;
                }
                ylcVar = this.k.from_id;
                if (ylcVar != null) {
                    long j2 = ylcVar.channel_id;
                    if (j2 != 0) {
                        jlbVar2 = x0(null, null, j2);
                    }
                }
                return (this.k.from_id instanceof qmc) && lc2.V(jlbVar2);
            }
        }
        jlbVar = null;
        if (!(this.k.peer_id instanceof qmc)) {
        }
        ylcVar = this.k.from_id;
        if (ylcVar != null) {
        }
        if (this.k.from_id instanceof qmc) {
            return false;
        }
    }

    public final boolean B4() {
        a9c a9cVar = this.k;
        return a9cVar.send_state == 1 && a9cVar.id < 0;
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
        a9c a9cVar;
        boolean z;
        cec cecVar;
        if (!this.k2 && !this.o2 && !this.m2 && this.n2 == null && (((a9cVar = this.k) == null || a9cVar.guestchat_via_from == null) && this.q2 == 0)) {
            long E0 = E0(a9cVar);
            int i = this.K1;
            if (E0 < 0) {
                jlb O0 = rd7.w1(i).O0(Long.valueOf(-E0(this.k)));
                if (!q3(this.k) || !lc2.V(O0)) {
                    if (O0 != null) {
                    }
                    z = false;
                }
                return false;
            }
            if (!E4()) {
                if (E0(this.k) != yhf.h(i).n) {
                    ylc ylcVar = this.k.peer_id;
                    jlb jlbVar = null;
                    if (ylcVar != null) {
                        long j = ylcVar.channel_id;
                        if (j != 0) {
                            jlbVar = x0(null, null, j);
                        }
                    }
                    if (lc2.T(jlbVar)) {
                    }
                    ylc ylcVar2 = this.k.peer_id;
                    if (ylcVar2 != null) {
                        if (ylcVar2.chat_id == 0) {
                            if (ylcVar2.channel_id != 0) {
                                if (jlbVar != null) {
                                }
                            }
                        }
                    }
                    if (C3() || z || this.T != 0 || ((cecVar = this.k.fwd_from) != null && cecVar.saved_from_peer != null)) {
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
        a9c a9cVar = this.k;
        return a9cVar.voiceTranscriptionFinal && !TextUtils.isEmpty(a9cVar.voiceTranscription);
    }

    public final boolean C2() {
        ArrayList arrayList = this.b2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final boolean C3() {
        a9c a9cVar = this.k;
        if (a9cVar == null) {
            return false;
        }
        ylc ylcVar = a9cVar.peer_id;
        jlb jlbVar = null;
        if (ylcVar != null) {
            long j = ylcVar.channel_id;
            if (j != 0) {
                jlbVar = x0(null, null, j);
            }
        }
        return (this.k.from_id instanceof qmc) && lc2.T(jlbVar) && jlbVar.megagroup;
    }

    public final boolean C4() {
        int i;
        jlb O0;
        Boolean bool = this.u2;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.k != null && (((i = this.D) == 1 || i == 3 || i == 9 || i == 8 || i == 5) && !this.B0 && !this.k2 && !c4())) {
            a9c a9cVar = this.k;
            if (a9cVar.send_state == 0) {
                if (!a9cVar.restriction_reason.isEmpty()) {
                    for (int i2 = 0; i2 < this.k.restriction_reason.size(); i2++) {
                        nrc nrcVar = this.k.restriction_reason.get(i2);
                        if ("sensitive".equals(nrcVar.reason)) {
                            if (!"all".equals(nrcVar.platform)) {
                                if ("android".equals(nrcVar.platform) || "android-ios".equals(nrcVar.platform) || "ios-android".equals(nrcVar.platform)) {
                                    a.t();
                                    if (!i21.a()) {
                                    }
                                }
                                if ("android-all".equals(nrcVar.platform)) {
                                }
                            }
                            this.u2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                if (E0(this.k) < 0 && (O0 = rd7.w1(this.K1).O0(Long.valueOf(-E0(this.k)))) != null && O0.restriction_reason != null) {
                    for (int i3 = 0; i3 < O0.restriction_reason.size(); i3++) {
                        nrc nrcVar2 = O0.restriction_reason.get(i3);
                        if ("sensitive".equals(nrcVar2.reason)) {
                            if (!"all".equals(nrcVar2.platform)) {
                                if ("android".equals(nrcVar2.platform) || "android-ios".equals(nrcVar2.platform) || "ios-android".equals(nrcVar2.platform)) {
                                    a.t();
                                    if (!i21.a()) {
                                    }
                                }
                                if ("android-all".equals(nrcVar2.platform)) {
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
        a9c a9cVar = this.k;
        if (a9cVar instanceof TLRPC.TL_message_secret) {
            int max = Math.max(a9cVar.ttl, s1(a9cVar).ttl_seconds);
            if (max > 0) {
                return (((s1(this.k) instanceof zec) || Z4(this.k) || H3(this.k)) && max <= 60) || u4();
            }
            return false;
        }
        if (!(a9cVar instanceof lgc) || s1(a9cVar) == null || s1(this.k).ttl_seconds == 0) {
            return false;
        }
        return (s1(this.k) instanceof zec) || (s1(this.k) instanceof kec);
    }

    public final boolean D() {
        if (this.D != 17) {
            return false;
        }
        fec s1 = s1(this.k);
        if (s1 instanceof bfc) {
            return E((bfc) s1);
        }
        return false;
    }

    public final long D0() {
        return E0(this.k);
    }

    public final String D1(boolean z) {
        dsb L0 = L0();
        if (L0 != null) {
            for (int i = 0; i < L0.attributes.size(); i++) {
                esb esbVar = L0.attributes.get(i);
                if (esbVar instanceof gsb) {
                    if (esbVar.voice) {
                        if (z) {
                            return md6.s(this.k.date, true);
                        }
                        return null;
                    }
                    String str = esbVar.title;
                    if (str != null && str.length() != 0) {
                        return str;
                    }
                    String D = sc4.D(L0);
                    return (TextUtils.isEmpty(D) && z) ? md6.M0(2131753853, null) : D;
                }
                if ((esbVar instanceof psb) && esbVar.round_message) {
                    boolean o4 = o4(this.k);
                    a9c a9cVar = this.k;
                    if (!o4) {
                        return md6.s(a9cVar.date, true);
                    }
                    StringBuilder sb = new StringBuilder("/");
                    String O1 = O1(a9cVar);
                    if (O1 == null) {
                        o29 c = p29.f(this.K1).c(N1(this.k));
                        O1 = c != null ? c.b : "";
                    }
                    sb.append(O1);
                    return md6.a0(null, null, 2131752669, sb.toString());
                }
            }
            String D2 = sc4.D(L0);
            if (!TextUtils.isEmpty(D2)) {
                return D2;
            }
        }
        return md6.M0(2131753853, null);
    }

    public final boolean D2() {
        a9c a9cVar;
        if (this.G0 || this.k2 || (a9cVar = this.k) == null) {
            return false;
        }
        if (!this.P2) {
            rqc rqcVar = a9cVar.reply_markup;
            if ((rqcVar instanceof sqc) && !((sqc) rqcVar).rows.isEmpty()) {
                return true;
            }
        }
        return this.r2 != null;
    }

    public final boolean D3() {
        a9c a9cVar = this.k;
        return (a9cVar.from_id instanceof umc) && !a9cVar.post;
    }

    public final boolean D4() {
        a9c a9cVar = this.k;
        return a9cVar.send_state == 0 || a9cVar.id > 0;
    }

    public boolean D5() {
        cec cecVar;
        if (this.D == 23 && !u3()) {
            return true;
        }
        if (E0(this.k) == 489000) {
            return false;
        }
        boolean z = this.o2;
        a9c a9cVar = this.k;
        int i = this.K1;
        if (z) {
            if (a9cVar == null || a9cVar.fwd_from == null) {
                return false;
            }
            long e = yhf.h(i).e();
            long Y1 = Y1(e, this.k);
            long n = pth.n(this.k.fwd_from.saved_from_peer);
            if (n >= 0) {
                n = pth.n(this.k.fwd_from.from_id);
            }
            return n == 0 ? Y1 >= 0 && Y1 != 2666000 : (Y1 == n || n == e) ? false : true;
        }
        if (((a9cVar.flags & 4) == 0 && !(r1(this) instanceof yec)) || (cecVar = this.k.fwd_from) == null || cecVar.imported) {
            return false;
        }
        ylc ylcVar = cecVar.saved_from_peer;
        if (ylcVar != null) {
            ylc ylcVar2 = cecVar.from_id;
            if ((ylcVar2 instanceof qmc) && ylcVar.channel_id == ylcVar2.channel_id) {
                return false;
            }
        }
        return yhf.h(i).e() != E0(this.k);
    }

    public final Long E1() {
        sfc sfcVar;
        ArrayList<wfc> arrayList;
        a9c a9cVar = this.k;
        if (a9cVar == null || (sfcVar = a9cVar.reactions) == null || (arrayList = sfcVar.top_reactors) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            wfc wfcVar = arrayList.get(i);
            i++;
            wfc wfcVar2 = wfcVar;
            if (wfcVar2 != null && wfcVar2.my) {
                if (wfcVar2.anonymous) {
                    return 2666000L;
                }
                ylc ylcVar = wfcVar2.peer_id;
                if (ylcVar != null) {
                    return Long.valueOf(pth.n(ylcVar));
                }
            }
        }
        return null;
    }

    public final boolean E2() {
        fec fecVar;
        return (!this.k2 && (((fecVar = this.k.media) != null && fecVar.spoiler) || C5())) || L3();
    }

    public final boolean E3() {
        return H3(this.k);
    }

    public final boolean E4() {
        return this.R0 != null;
    }

    public boolean E5() {
        a9c a9cVar;
        cec cecVar;
        if (this.k2 || this.Y2 || E0(this.k) == 489000) {
            return false;
        }
        boolean z = this.o2;
        int i = this.K1;
        if (z) {
            long j = yhf.h(i).n;
            long Y1 = Y1(j, this.k);
            if (Y1 == j || Y1 == 2666000 || (a9cVar = this.k) == null || (cecVar = a9cVar.fwd_from) == null) {
                return false;
            }
            return (cecVar.from_id == null && cecVar.saved_from_id == null) ? false : true;
        }
        if (this.D == 27 || E4() || this.D2 || this.t1 || this.r1 || this.T != 0) {
            return false;
        }
        if (this.q2 == 2) {
            return true;
        }
        a9c a9cVar2 = this.k;
        if (a9cVar2.noforwards) {
            return false;
        }
        if (a9cVar2.fwd_from != null && !c4()) {
            a9c a9cVar3 = this.k;
            if (a9cVar3.fwd_from.saved_from_peer != null && E0(a9cVar3) == yhf.h(i).e()) {
                return true;
            }
        }
        int i2 = this.D;
        if (i2 == 13 || i2 == 15 || i2 == 19) {
            return false;
        }
        cec cecVar2 = this.k.fwd_from;
        if (cecVar2 != null && (cecVar2.from_id instanceof qmc) && !c4()) {
            return true;
        }
        if (!D3()) {
            a9c a9cVar4 = this.k;
            if (!(a9cVar4.from_id instanceof qmc) && !a9cVar4.post) {
                return false;
            }
            if ((s1(a9cVar4) instanceof ifc) && !c4()) {
                return true;
            }
            if (N4()) {
                return false;
            }
            a9c a9cVar5 = this.k;
            if (a9cVar5.peer_id.channel_id == 0) {
                return false;
            }
            if (a9cVar5.via_bot_id == 0 && a9cVar5.reply_to == null) {
                return true;
            }
            int i3 = this.D;
            return (i3 == 13 || i3 == 15) ? false : true;
        }
        w8d b2 = rd7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        if (b2 != null && b2.bot && ("reviews_bot".equals(hif.p(b2)) || "ReviewInsightsBot".equals(hif.p(b2)))) {
            return true;
        }
        if ((s1(this.k) instanceof nec) || s1(this.k) == null) {
            return false;
        }
        if ((s1(this.k) instanceof ifc) && !(s1(this.k).webpage instanceof hdd)) {
            return false;
        }
        if (b2 != null && b2.bot && !A2()) {
            return true;
        }
        if (b4()) {
            return false;
        }
        if (s1(this.k) instanceof oec) {
            return true;
        }
        if (((s1(this.k) instanceof wec) && !A2()) || (s1(this.k) instanceof ifc)) {
            return true;
        }
        ylc ylcVar = this.k.peer_id;
        jlb jlbVar = null;
        if (ylcVar != null) {
            long j2 = ylcVar.channel_id;
            if (j2 != 0) {
                jlbVar = x0(null, null, j2);
            }
        }
        return lc2.T(jlbVar) && jlbVar.megagroup && lc2.t0(jlbVar) && !(s1(this.k) instanceof gec) && !(s1(this.k) instanceof pec);
    }

    public final boolean F() {
        if (this.k.action == null) {
            if (I2()) {
                return true;
            }
            n57 n57Var = this.C;
            if (n57Var != null && n57Var.k.replies != null) {
                return true;
            }
            agc agcVar = this.k.reply_to;
            if ((agcVar != null ? agcVar.reply_to_top_id : 0) != 0) {
                return true;
            }
        }
        return false;
    }

    public final String F0() {
        if (!h3()) {
            return null;
        }
        iec iecVar = (iec) s1(this.k);
        return TextUtils.isEmpty(iecVar.emoticon) ? "🎲" : iecVar.emoticon.replace("️", "");
    }

    public final int F1() {
        int i;
        int M;
        int i2;
        if (this.t1 && (i2 = this.e2) > 0) {
            return i2;
        }
        if (!pm.S1()) {
            Point point = pm.q;
            i = point.x;
            if (i <= point.y) {
                return i;
            }
            M = pm.M(50.0f);
        } else {
            if (this.D != 36) {
                return pm.S0();
            }
            Point point2 = pm.q;
            i = point2.x;
            if (pm.E) {
                return i;
            }
            if (pm.R1() && i <= point2.y) {
                return i;
            }
            M = pm.o1(i, 0, 0);
        }
        return i - M;
    }

    public final boolean F2() {
        a9c a9cVar = this.k;
        if (a9cVar != null && a9cVar.entities != null) {
            for (int i = 0; i < this.k.entities.size(); i++) {
                if (!(this.k.entities.get(i) instanceof fdc)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean F4() {
        a9c a9cVar = this.k;
        if (a9cVar == null) {
            return false;
        }
        b9c b9cVar = a9cVar.action;
        return (b9cVar instanceof ccc) || (b9cVar instanceof gcc);
    }

    public final boolean F5() {
        long E0 = E0(this.k);
        int i = this.K1;
        return (!lc2.o0(i, E0) || d1() == yhf.h(i).e() || c4()) ? false : true;
    }

    public final int G0() {
        if (s1(this.k) instanceof iec) {
            return ((iec) s1(this.k)).value;
        }
        return -1;
    }

    public final boolean G2(a69 a69Var) {
        if (H2() && a69Var != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (a69Var.f(this.k.reactions.results.get(i).reaction)) {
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
        dsb L0 = L0();
        return H4(L0) || b5(L0);
    }

    public final void H() {
        pn[] pnVarArr;
        int i;
        this.n = null;
        this.o = null;
        if (this.P1 == 1 && !(s1(this.k) instanceof ifc) && !(s1(this.k) instanceof wec) && ((s1(this.k) instanceof nec) || s1(this.k) == null)) {
            a9c a9cVar = this.k;
            if (a9cVar.grouped_id == 0) {
                boolean isEmpty = a9cVar.entities.isEmpty();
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
                    if (TextUtils.isEmpty(this.u) || cy3.k.contains(charSequence.toString())) {
                        this.n = ut6.e0(i2).W(charSequence);
                    }
                } else if (this.k.entities.size() == 1 && (this.k.entities.get(0) instanceof fdc)) {
                    try {
                        Long valueOf = Long.valueOf(((fdc) this.k.entities.get(0)).document_id);
                        this.o = valueOf;
                        dsb e = en.e(i2, valueOf.longValue());
                        this.n = e;
                        if (e == null) {
                            CharSequence charSequence3 = this.v;
                            if ((charSequence3 instanceof Spanned) && (pnVarArr = (pn[]) ((Spanned) charSequence3).getSpans(0, charSequence3.length(), pn.class)) != null && pnVarArr.length == 1) {
                                this.n = pnVarArr[0].document;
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
    public prc H0() {
        i9g i9gVar;
        long j;
        prc prcVar;
        a9c a9cVar = this.k;
        if (a9cVar == null) {
            return null;
        }
        if (this.M2 && (prcVar = a9cVar.translatedRichMessage) != null) {
            return prcVar;
        }
        if (a9cVar.rich_message != null || !(s1(a9cVar) instanceof kfc)) {
            return this.k.rich_message;
        }
        prc prcVar2 = this.A2;
        if (prcVar2 != null) {
            return prcVar2;
        }
        kfc kfcVar = (kfc) s1(this.k);
        ConcurrentHashMap concurrentHashMap = l9g.a;
        String str = "tg-widget:" + this.K1 + "/" + E0(this.k) + "/" + this.k.id + "/" + Arrays.hashCode(kfcVar.payload);
        ConcurrentHashMap concurrentHashMap2 = l9g.a;
        i9g i9gVar2 = (i9g) concurrentHashMap2.get(str);
        if (i9gVar2 == null) {
            int i = this.K1;
            long E0 = E0(this.k);
            a9c a9cVar2 = this.k;
            int i2 = a9cVar2.id;
            long j2 = a9cVar2.via_bot_id;
            if (j2 == 0) {
                cec cecVar = a9cVar2.fwd_from;
                if (cecVar != null) {
                    ylc ylcVar = cecVar.from_id;
                    if (ylcVar instanceof umc) {
                        j2 = ylcVar.user_id;
                    }
                    j = 0;
                } else {
                    j2 = d1();
                }
                i9gVar = new i9g(str, i, E0, i2, j, kfcVar, false);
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
                if (((i9g) concurrentHashMap2.putIfAbsent(str, i9gVar)) == null) {
                    hg7 c0 = hg7.c0(i9gVar.b);
                    c0.a.b(new i2g(c0, i9gVar, (byte) 17));
                }
            }
            j = j2;
            i9gVar = new i9g(str, i, E0, i2, j, kfcVar, false);
            if (!z.a()) {
            }
            if (((i9g) concurrentHashMap2.putIfAbsent(str, i9gVar)) == null) {
            }
        } else if (i9gVar2.t != kfcVar) {
            pm.h3(new i2g(i9gVar2, kfcVar, (byte) 16));
        }
        prc n = l9g.n(str);
        this.A2 = n;
        return n;
    }

    public final boolean H2() {
        sfc sfcVar = this.k.reactions;
        return (sfcVar == null || sfcVar.results.isEmpty()) ? false : true;
    }

    public final s77 H5() {
        a9c a9cVar;
        n57 n57Var = this.C;
        if (n57Var != null && (a9cVar = n57Var.k) != null) {
            g1d g1dVar = a9cVar.suggested_post;
            if (g1dVar != null) {
                return s77.b(g1dVar);
            }
            b9c b9cVar = a9cVar.action;
            if (b9cVar instanceof lcc) {
                return new s77(wk.m(((lcc) b9cVar).price), r3.schedule_date);
            }
        }
        return null;
    }

    public final void I(int[] iArr) {
        TextPaint textPaint;
        Integer valueOf = iArr == null ? null : Integer.valueOf(iArr[0]);
        if (valueOf == null || valueOf.intValue() < 1 || this.k == null || F2()) {
            CharSequence charSequence = this.v;
            pn[] pnVarArr = (pn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), pn.class);
            if (pnVarArr == null || pnVarArr.length <= 0) {
                this.R1 = 0;
                return;
            }
            this.R1 = pnVarArr.length;
            for (int i = 0; i < pnVarArr.length; i++) {
                pnVarArr[i].replaceFontMetrics(eve.i2.getFontMetricsInt(), (int) (eve.i2.getTextSize() + pm.M(4.0f)), -1);
                pnVarArr[i].full = false;
            }
            return;
        }
        CharSequence charSequence2 = this.v;
        iw3[] iw3VarArr = (iw3[]) ((Spannable) charSequence2).getSpans(0, charSequence2.length(), iw3.class);
        CharSequence charSequence3 = this.v;
        pn[] pnVarArr2 = (pn[]) ((Spannable) charSequence3).getSpans(0, charSequence3.length(), pn.class);
        this.P1 = Math.max(valueOf.intValue(), (iw3VarArr == null ? 0 : iw3VarArr.length) + (pnVarArr2 == null ? 0 : pnVarArr2.length));
        this.R1 = pnVarArr2 == null ? 0 : pnVarArr2.length;
        this.Q1 = 0;
        if (pnVarArr2 != null) {
            for (pn pnVar : pnVarArr2) {
                if (!pnVar.standard) {
                    this.Q1++;
                }
            }
        }
        int i2 = this.P1;
        boolean z = (i2 - (iw3VarArr == null ? 0 : iw3VarArr.length)) - (pnVarArr2 == null ? 0 : pnVarArr2.length) > 0;
        this.O1 = z;
        if (i2 == 0 || z) {
            if (pnVarArr2 == null || pnVarArr2.length <= 0) {
                return;
            }
            for (int i3 = 0; i3 < pnVarArr2.length; i3++) {
                pnVarArr2[i3].replaceFontMetrics(eve.i2.getFontMetricsInt(), (int) (eve.i2.getTextSize() + pm.M(4.0f)), -1);
                pnVarArr2[i3].full = false;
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
                TextPaint[] textPaintArr = eve.s2;
                textPaint = z2 ? textPaintArr[0] : textPaintArr[2];
                i5 = 1;
                break;
            case 3:
                TextPaint[] textPaintArr2 = eve.s2;
                textPaint = z2 ? textPaintArr2[1] : textPaintArr2[3];
                i5 = 1;
                break;
            case 4:
                TextPaint[] textPaintArr3 = eve.s2;
                textPaint = z2 ? textPaintArr3[2] : textPaintArr3[4];
                i5 = 1;
                break;
            case 5:
                TextPaint[] textPaintArr4 = eve.s2;
                if (z2) {
                    textPaint = textPaintArr4[3];
                    break;
                } else {
                    textPaint = textPaintArr4[5];
                    break;
                }
            case 6:
                TextPaint[] textPaintArr5 = eve.s2;
                if (z2) {
                    textPaint = textPaintArr5[4];
                    break;
                } else {
                    textPaint = textPaintArr5[5];
                    break;
                }
            default:
                int i6 = this.P1 > 9 ? 0 : -1;
                textPaint = eve.s2[5];
                i5 = i6;
                break;
        }
        int textSize = (int) (textPaint.getTextSize() + pm.M(4.0f));
        if (iw3VarArr != null && iw3VarArr.length > 0) {
            for (iw3 iw3Var : iw3VarArr) {
                iw3Var.a = textPaint.getFontMetricsInt();
                iw3Var.c = textSize;
            }
        }
        if (pnVarArr2 == null || pnVarArr2.length <= 0) {
            return;
        }
        for (int i7 = 0; i7 < pnVarArr2.length; i7++) {
            pnVarArr2[i7].replaceFontMetrics(textPaint.getFontMetricsInt(), textSize, i5);
            pnVarArr2[i7].full = true;
        }
    }

    public final dsb I0() {
        znf znfVar;
        dsb dsbVar = this.n;
        return dsbVar != null ? dsbVar : (!P2(true) || (znfVar = this.p3) == null) ? J0(this.k) : znfVar.g;
    }

    public final long I1() {
        if (this.D != 17) {
            return 0L;
        }
        fec s1 = s1(this.k);
        if (s1 instanceof bfc) {
            return ((bfc) s1).poll.id;
        }
        return 0L;
    }

    public final boolean I2() {
        xfc xfcVar = this.k.replies;
        return xfcVar != null && xfcVar.replies > 0;
    }

    public final boolean I3() {
        return this.D == 26;
    }

    public final boolean J() {
        CharSequence charSequence;
        int i = this.D;
        if ((i == 0 || i == 19 || i == 36) && this.k.peer_id != null && (charSequence = this.v) != null && (charSequence.length() != 0 || this.Z1)) {
            if (this.S1) {
                int F1 = (!pm.S1() || this.T == 0) ? F1() : pm.M(530.0f);
                TextPaint textPaint = eve.i2;
                float textSize = textPaint != null ? textPaint.getTextSize() : 0.0f;
                if (Math.abs(this.T1 - F1) > (this.D == 36 ? 0 : pm.M(52.0f)) || this.U1 != pm.p || this.X1 != textSize || this.V1 != yda.B0 || this.W1 != A0()) {
                    this.S1 = false;
                }
            }
            if (!this.S1) {
                this.S1 = true;
                w8d b2 = D3() ? rd7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id)) : null;
                TextPaint textPaint2 = s1(this.k) instanceof oec ? eve.r2 : eve.i2;
                int[] iArr = i() ? new int[1] : null;
                CharSequence m = lw3.m(this.v, textPaint2.getFontMetricsInt(), false, iArr, 0);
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
        fec fecVar = this.k.media;
        return (fecVar == null || (fecVar instanceof yec) || fecVar.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof aec)) ? false : true;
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
        znf znfVar;
        File P;
        this.y0 = false;
        this.z0 = false;
        int i2 = this.D;
        int i3 = this.K1;
        if (i2 == 20) {
            bec becVar = (bec) this.k.media.extended_media.get(0);
            if (becVar.thumb != null) {
                sc4.I(i3);
                File M = sc4.M(becVar.thumb, null, z, true);
                if (!this.z0) {
                    this.z0 = fd4.e(M) || (becVar.thumb instanceof znc);
                }
            }
        } else if (i2 == 1 && sc4.y(this.p0, pm.b1(true), false, null, false) != null) {
            sc4.I(i3);
            File P2 = sc4.P(this.k, false, z);
            if (C5()) {
                this.z0 = fd4.e(new File(P2.getAbsolutePath() + ".enc"));
            }
            if (!this.z0) {
                this.z0 = fd4.e(P2);
            }
        }
        if ((!this.z0 && this.D == 8) || (i = this.D) == 3 || i == 9 || i == 2 || i == 14 || i == 5) {
            String str = this.k.attachPath;
            if (str != null && str.length() > 0) {
                this.y0 = fd4.e(new File(this.k.attachPath));
            }
            if (!this.y0) {
                if (this.D == 3 && C5() && R3() && L0() != null) {
                    sc4.I(i3);
                    P = sc4.M(L0(), null, true, z);
                } else {
                    sc4.I(i3);
                    P = sc4.P(this.k, false, z);
                }
                if ((this.D == 3 && C5()) || g5() || t4()) {
                    this.z0 = fd4.e(new File(P.getAbsolutePath() + ".enc"));
                }
                if (!this.z0) {
                    this.z0 = fd4.e(P);
                }
            }
        }
        if (!this.z0) {
            dsb L0 = L0();
            if (L0 == null) {
                int i4 = this.D;
                if (i4 == 0) {
                    qnc y = sc4.y(this.p0, pm.b1(false), false, null, false);
                    if (y == null) {
                        return;
                    }
                    sc4.I(i3);
                    this.z0 = fd4.e(sc4.M(y, null, true, z));
                } else if (i4 == 11) {
                    TLRPC.Photo photo = this.k.action.photo;
                    if (photo == null || photo.video_sizes.isEmpty()) {
                        return;
                    }
                    sc4.I(i3);
                    this.z0 = fd4.e(sc4.M(photo.video_sizes.get(0), null, true, z));
                }
            } else if ((s1(this.k) instanceof ifc) && s1(this.k).webpage != null && "telegram_background".equals(s1(this.k).webpage.type)) {
                sc4.I(i3);
                this.z0 = fd4.e(sc4.M(L0, null, true, z));
            } else {
                sc4.I(i3);
                this.z0 = fd4.e(sc4.M(L0, null, false, z));
            }
        }
        u6(z);
        if (this.z0 || !Boolean.TRUE.equals(this.m3) || (znfVar = this.p3) == null) {
            return;
        }
        this.z0 = znfVar.b();
    }

    public final dsb L0() {
        dsb dsbVar = this.n;
        return dsbVar != null ? dsbVar : J0(this.k);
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
        return C4() && !rd7.w1(this.K1).l5();
    }

    public final boolean L4() {
        a9c a9cVar = this.k;
        return a9cVar != null && (a9cVar.media instanceof dfc);
    }

    public final String M0() {
        return sc4.D(L0());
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
        cec cecVar = this.k.fwd_from;
        return cecVar != null && cecVar.imported;
    }

    public final boolean M4() {
        return this.D == 24 && !u3();
    }

    public final boolean M5() {
        if (!g5() && I0() != null && im9.i.contains(I0().mime_type) && I0().size < (rd7.w1(this.K1).r4.j1.f() << 1)) {
            for (int i = 0; i < I0().attributes.size(); i++) {
                esb esbVar = I0().attributes.get(i);
                if ((esbVar instanceof gsb) && esbVar.duration < 5.0d) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean N2() {
        n57 n57Var;
        agc agcVar;
        a9c a9cVar = this.k;
        if ((a9cVar == null || (agcVar = a9cVar.reply_to) == null || !agcVar.forum_topic || agcVar.reply_to_msg_id != agcVar.reply_to_top_id) && (n57Var = this.C) != null) {
            a9c a9cVar2 = n57Var.k;
            if (!(a9cVar2 instanceof mgc)) {
                b9c b9cVar = a9cVar2.action;
                if (!(b9cVar instanceof vac) && !(b9cVar instanceof qcc)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean N3() {
        return s1(this.k) instanceof wec;
    }

    public final boolean N4() {
        if (this.g) {
            return true;
        }
        Boolean bool = this.h;
        if (bool != null) {
            return bool.booleanValue();
        }
        ylc ylcVar = this.k.peer_id;
        if (ylcVar != null) {
            long j = ylcVar.channel_id;
            if (j != 0) {
                jlb x0 = x0(null, null, j);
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

    public final void O(n57 n57Var) {
        ArrayList arrayList;
        fec fecVar;
        ArrayList<aqc> arrayList2;
        sfc sfcVar;
        this.m1 = n57Var.m1;
        a9c a9cVar = this.k;
        a9cVar.premiumEffectWasPlayed = n57Var.k.premiumEffectWasPlayed;
        this.R = n57Var.R;
        this.Y1 = n57Var.Y1;
        sfc sfcVar2 = a9cVar.reactions;
        int i = 0;
        if (sfcVar2 != null && (arrayList2 = sfcVar2.results) != null && !arrayList2.isEmpty() && (sfcVar = n57Var.k.reactions) != null && sfcVar.results != null) {
            for (int i2 = 0; i2 < this.k.reactions.results.size(); i2++) {
                aqc aqcVar = this.k.reactions.results.get(i2);
                for (int i3 = 0; i3 < n57Var.k.reactions.results.size(); i3++) {
                    aqc aqcVar2 = n57Var.k.reactions.results.get(i3);
                    if (b69.g(aqcVar.reaction, aqcVar2.reaction)) {
                        aqcVar.lastDrawnPosition = aqcVar2.lastDrawnPosition;
                    }
                }
            }
        }
        boolean z = n57Var.N0;
        this.N0 = z;
        a9c a9cVar2 = this.k;
        a9c a9cVar3 = n57Var.k;
        a9cVar2.replyStory = a9cVar3.replyStory;
        fec fecVar2 = a9cVar2.media;
        if (fecVar2 != null && (fecVar = a9cVar3.media) != null) {
            fecVar2.storyItem = fecVar.storyItem;
        }
        if (!z || (arrayList = this.C2) == null) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((k57) obj).y.clear();
        }
    }

    public final boolean O2() {
        return P2(true);
    }

    public final boolean O3() {
        xcd xcdVar = (this.G0 || this.P2 || !(s1(this.k) instanceof ifc) || !(s1(this.k).webpage instanceof hdd)) ? null : s1(this.k).webpage;
        String str = xcdVar != null ? xcdVar.type : null;
        if (xcdVar != null && TextUtils.isEmpty(xcdVar.description) && TextUtils.isEmpty(xcdVar.title)) {
            return false;
        }
        return "app".equals(str) || "profile".equals(str) || "article".equals(str) || "telegram_bot".equals(str) || "telegram_botinvite".equals(str) || "telegram_user".equals(str) || "telegram_channel".equals(str) || "telegram_megagroup".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str);
    }

    public final void P(int i, rib ribVar, ArrayList arrayList, HashMap hashMap, boolean z) {
        String str = this.W;
        if (((ArrayList) hashMap.get(str)) == null) {
            hashMap.put(str, new ArrayList());
            lgc lgcVar = new lgc();
            lgcVar.message = md6.u(ribVar.date, false);
            lgcVar.id = 0;
            lgcVar.date = ribVar.date;
            n57 n57Var = new n57(i, lgcVar, false, false);
            n57Var.D = 10;
            n57Var.U = s92.b;
            n57Var.l0 = true;
            if (z) {
                arrayList.add(0, n57Var);
            } else {
                arrayList.add(n57Var);
            }
        }
    }

    public final double P0() {
        i0d i0dVar;
        double d = this.k0;
        if (d > 0.0d) {
            return d;
        }
        dsb L0 = L0();
        if (L0 == null && this.D == 23 && (i0dVar = s1(this.k).storyItem) != null && kdi.a(i0dVar) != null) {
            L0 = kdi.a(i0dVar).document;
        }
        if (L0 == null) {
            return 0.0d;
        }
        int i = this.j0;
        if (i > 0) {
            return i;
        }
        for (int i2 = 0; i2 < L0.attributes.size(); i2++) {
            esb esbVar = L0.attributes.get(i2);
            if (esbVar instanceof gsb) {
                double d2 = esbVar.duration;
                this.k0 = d2;
                return d2;
            }
            if (esbVar instanceof psb) {
                double d3 = esbVar.duration;
                this.k0 = d3;
                return d3;
            }
        }
        return this.j0;
    }

    public final lfc P1() {
        ArrayList<lfc> arrayList;
        sfc sfcVar = this.k.reactions;
        if (sfcVar == null || (arrayList = sfcVar.recent_reactions) == null || arrayList.isEmpty()) {
            return null;
        }
        return this.k.reactions.recent_reactions.get(0);
    }

    public final boolean P2(boolean z) {
        fec fecVar;
        ArrayList X;
        if (this.m3 == null) {
            try {
                a9c a9cVar = this.k;
                if (a9cVar == null || (fecVar = a9cVar.media) == null || fecVar.document == null || fecVar.alt_documents.isEmpty()) {
                    this.m3 = Boolean.FALSE;
                    return false;
                }
                int i = this.K1;
                a9c a9cVar2 = this.k;
                fec fecVar2 = a9cVar2 != null ? a9cVar2.media : null;
                if (fecVar2 instanceof kec) {
                    X = aof.X(i, fecVar2.document, fecVar2.alt_documents, 0, z);
                } else {
                    int i2 = aof.s0;
                    X = new ArrayList();
                }
                this.n3 = X;
                this.m3 = Boolean.valueOf(X.size() > 1);
                this.p3 = aof.a0(this.n3);
                this.q3 = aof.b0(this.n3);
                this.r3 = aof.O(this.n3);
            } catch (Exception e) {
                xc4.g(e, true);
                this.m3 = Boolean.FALSE;
            }
        }
        return this.m3.booleanValue();
    }

    public final boolean P3(long j) {
        xfc xfcVar = this.k.replies;
        if (xfcVar != null) {
            return j == 0 || xfcVar.channel_id == j;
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
    
        if ((((bec) r6).flags & 4) != 0) goto L42;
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
        a9c a9cVar;
        String str2;
        String str3;
        int i;
        String str4;
        String str5;
        int parseInt;
        fec d0;
        bmf bmfVar = this.r0;
        boolean z4 = bmfVar != null && bmfVar.P;
        a9c a9cVar2 = this.k;
        if (a9cVar2.message == null) {
            return;
        }
        if ((a9cVar2.id >= 0 && !m3()) || this.k.params == null) {
            return;
        }
        fec r1 = r1(this);
        if (!z && !Z4(this.k) && !Z3() && !u4() && !a5()) {
            if ((r1 instanceof yec) && r1.extended_media.size() == 1) {
                zdc zdcVar = r1.extended_media.get(0);
                if (zdcVar instanceof aec) {
                    fec fecVar = ((aec) zdcVar).media;
                    if (fecVar instanceof kec) {
                    }
                } else if (zdcVar instanceof bec) {
                }
                if (!z2 && (r1 instanceof bfc)) {
                    str5 = this.k.params.get("pollMediaIndex");
                    if (str5 != null) {
                        try {
                            parseInt = Integer.parseInt(str5);
                        } catch (Throwable unused) {
                        }
                        d0 = i88.d0((bfc) r1, parseInt);
                        if (d0 != null && Y4(d0.document)) {
                            z2 = true;
                        }
                    }
                    parseInt = -1;
                    d0 = i88.d0((bfc) r1, parseInt);
                    if (d0 != null) {
                        z2 = true;
                    }
                }
                str = this.k.params.get("ve");
                if (str != null && z2) {
                    bmf bmfVar2 = new bmf();
                    this.r0 = bmfVar2;
                    if (str.length() >= 6) {
                        try {
                            String[] split = str.split("_");
                            if (split.length >= 12) {
                                bmfVar2.a = Long.parseLong(split[1]);
                                bmfVar2.b = Long.parseLong(split[2]);
                                bmfVar2.g = Integer.parseInt(split[3]);
                                bmfVar2.h = Integer.parseInt(split[4]);
                                bmfVar2.i = Integer.parseInt(split[5]);
                                bmfVar2.m = Integer.parseInt(split[6]);
                                bmfVar2.k = Integer.parseInt(split[7]);
                                bmfVar2.l = Integer.parseInt(split[8]);
                                bmfVar2.w = Long.parseLong(split[9]);
                                bmfVar2.n = Integer.parseInt(split[10]);
                                bmfVar2.p = Long.parseLong(split[11]);
                                bmfVar2.u = bmfVar2.m == -1;
                                if (split[12].startsWith("-")) {
                                    String substring = split[12].substring(1);
                                    if (substring.length() > 0) {
                                        SerializedData serializedData = new SerializedData(Utilities.w(substring));
                                        int readInt32 = serializedData.readInt32(false);
                                        if (readInt32 >= 3) {
                                            str3 = "_";
                                            bmfVar2.c = serializedData.readInt64(false);
                                            bmfVar2.j = serializedData.readInt32(false);
                                        } else {
                                            str3 = "_";
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            xp6 xp6Var = new xp6();
                                            bmfVar2.B = xp6Var;
                                            xp6Var.a = serializedData.readFloat(false);
                                            if (readInt32 >= 5) {
                                                bmfVar2.B.b = serializedData.readFloat(false);
                                            }
                                            bmfVar2.B.c = serializedData.readFloat(false);
                                            bmfVar2.B.d = serializedData.readFloat(false);
                                            bmfVar2.B.e = serializedData.readFloat(false);
                                            bmfVar2.B.f = serializedData.readFloat(false);
                                            bmfVar2.B.g = serializedData.readFloat(false);
                                            bmfVar2.B.h = serializedData.readInt32(false);
                                            bmfVar2.B.i = serializedData.readInt32(false);
                                            bmfVar2.B.j = serializedData.readFloat(false);
                                            bmfVar2.B.k = serializedData.readFloat(false);
                                            bmfVar2.B.l = serializedData.readFloat(false);
                                            bmfVar2.B.m = serializedData.readFloat(false);
                                            bmfVar2.B.n = serializedData.readInt32(false);
                                            bmfVar2.B.o = serializedData.readFloat(false);
                                            bmfVar2.B.q = serializedData.readFloat(false);
                                            bmfVar2.B.r = new PointF(serializedData.readFloat(false), serializedData.readFloat(false));
                                            bmfVar2.B.s = serializedData.readFloat(false);
                                            bmfVar2.B.t = serializedData.readFloat(false);
                                            int i2 = 0;
                                            while (i2 < 4) {
                                                xp6 xp6Var2 = bmfVar2.B;
                                                lb8 lb8Var = i2 == 0 ? (lb8) xp6Var2.p.b : i2 == 1 ? (lb8) xp6Var2.p.c : i2 == 2 ? (lb8) xp6Var2.p.d : (lb8) xp6Var2.p.e;
                                                lb8Var.a = serializedData.readFloat(false);
                                                lb8Var.b = serializedData.readFloat(false);
                                                lb8Var.c = serializedData.readFloat(false);
                                                lb8Var.d = serializedData.readFloat(false);
                                                lb8Var.e = serializedData.readFloat(false);
                                                i2++;
                                            }
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            bmfVar2.C = new String(serializedData.readByteArray(false));
                                        }
                                        if (serializedData.readByte(false) != 0) {
                                            int readInt322 = serializedData.readInt32(false);
                                            bmfVar2.H = new ArrayList(readInt322);
                                            for (int i3 = 0; i3 < readInt322; i3++) {
                                                bmfVar2.H.add(new zlf(serializedData, false, false));
                                            }
                                            bmfVar2.J = serializedData.readByte(false) == 1;
                                        }
                                        if (readInt32 >= 2 && serializedData.readByte(false) != 0) {
                                            op6 op6Var = new op6();
                                            bmfVar2.I = op6Var;
                                            op6Var.a = serializedData.readFloat(false);
                                            bmfVar2.I.b = serializedData.readFloat(false);
                                            bmfVar2.I.e = serializedData.readFloat(false);
                                            bmfVar2.I.f = serializedData.readFloat(false);
                                            bmfVar2.I.c = serializedData.readFloat(false);
                                            bmfVar2.I.d = serializedData.readFloat(false);
                                            bmfVar2.I.i = serializedData.readInt32(false);
                                            bmfVar2.I.j = serializedData.readInt32(false);
                                            bmfVar2.I.k = serializedData.readInt32(false);
                                            if (readInt32 >= 4) {
                                                bmfVar2.I.l = serializedData.readBool(false);
                                            }
                                        }
                                        if (readInt32 >= 6) {
                                            serializedData.readInt32(false);
                                        }
                                        if (readInt32 >= 7) {
                                            bmfVar2.K = serializedData.readBool(false);
                                            bmfVar2.a0 = serializedData.readBool(false);
                                        }
                                        if (readInt32 >= 8 && serializedData.readByte(false) != 0) {
                                            bmfVar2.D = new String(serializedData.readByteArray(false));
                                        }
                                        if (readInt32 >= 9) {
                                            bmfVar2.v = serializedData.readFloat(false);
                                        }
                                        if (readInt32 >= 10) {
                                            bmfVar2.O = serializedData.readBool(false);
                                        }
                                        if (readInt32 >= 11 && serializedData.readInt32(false) == -559038737) {
                                            bmfVar2.M = new mk2(serializedData.readString(false));
                                            bmfVar2.N = new ArrayList();
                                            for (int i4 = 0; i4 < bmfVar2.M.e.size(); i4++) {
                                                amf amfVar = new amf();
                                                amfVar.r = (lk2) bmfVar2.M.e.get(i4);
                                                amfVar.readParams(serializedData, false);
                                                bmfVar2.N.add(amfVar);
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
                                    if (bmfVar2.o == null) {
                                        bmfVar2.o = split[i];
                                        str4 = str3;
                                    } else {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(bmfVar2.o);
                                        str4 = str3;
                                        sb.append(str4);
                                        sb.append(split[i]);
                                        bmfVar2.o = sb.toString();
                                    }
                                    i++;
                                    str3 = str4;
                                }
                            }
                            this.r0.s = u4();
                            this.r0.P = z4;
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                    }
                    this.r0 = null;
                }
                a9cVar = this.k;
                if (a9cVar.send_state != 3 || (str2 = a9cVar.params.get("prevMedia")) == null) {
                    return;
                }
                SerializedData serializedData2 = new SerializedData(Base64.decode(str2, 0));
                this.D1 = fec.TLdeserialize(serializedData2, serializedData2.readInt32(false), false);
                this.C1 = serializedData2.readString(false);
                this.G1 = serializedData2.readString(false);
                int readInt323 = serializedData2.readInt32(false);
                this.F1 = new ArrayList(readInt323);
                for (int i5 = 0; i5 < readInt323; i5++) {
                    this.F1.add(wcc.a(serializedData2, serializedData2.readInt32(false), false));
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
                d0 = i88.d0((bfc) r1, parseInt);
                if (d0 != null) {
                }
            }
            str = this.k.params.get("ve");
            if (str != null) {
                bmf bmfVar22 = new bmf();
                this.r0 = bmfVar22;
                if (str.length() >= 6) {
                }
                this.r0 = null;
            }
            a9cVar = this.k;
            if (a9cVar.send_state != 3) {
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
        a9cVar = this.k;
        if (a9cVar.send_state != 3) {
        }
    }

    public final sfb Q0() {
        a9c a9cVar = this.k;
        if (a9cVar == null || (a9cVar.flags2 & 4) == 0) {
            return null;
        }
        return rd7.w1(this.K1).b1(this.k.effect);
    }

    public final int Q1() {
        a9c a9cVar = this.k;
        int i = a9cVar.realId;
        return i != 0 ? i : a9cVar.id;
    }

    public final boolean Q2() {
        if (this.D != 17) {
            return false;
        }
        fec s1 = s1(this.k);
        if (s1 instanceof bfc) {
            return i5((bfc) s1);
        }
        return false;
    }

    public final boolean Q3() {
        return s1(this.k) instanceof qec;
    }

    public final boolean Q4() {
        return this.D == 17 && (s1(this.k) instanceof efc);
    }

    public final void R() {
        if (this.p0 != null) {
            if ((yda.o() == 2 || B2()) && this.I1 == null) {
                try {
                    String str = u4() ? "br" : "b";
                    int size = this.p0.size();
                    for (int i = 0; i < size; i++) {
                        qnc qncVar = (qnc) this.p0.get(i);
                        if (qncVar instanceof znc) {
                            this.I1 = new BitmapDrawable(a.b.getResources(), uo5.B(str, qncVar.bytes));
                            return;
                        }
                    }
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
            }
        }
    }

    public final long R0() {
        a9c a9cVar = this.k;
        if (a9cVar == null || (a9cVar.flags2 & 4) == 0) {
            return 0L;
        }
        return a9cVar.effect;
    }

    public final int R1() {
        xfc xfcVar = this.k.replies;
        if (xfcVar != null) {
            return xfcVar.replies;
        }
        return 0;
    }

    public final boolean R2() {
        return S2() && T2(I0());
    }

    public final boolean R3() {
        fec r1 = r1(this);
        return r1 != null && r1.live_photo;
    }

    public final ArrayList S0() {
        h1d h1dVar;
        a9c a9cVar = this.k;
        if (a9cVar == null) {
            return null;
        }
        boolean z = this.N2;
        boolean z2 = this.M2;
        if (z) {
            if (z2 && (h1dVar = a9cVar.translatedSummaryText) != null) {
                return h1dVar.entities;
            }
            h1d h1dVar2 = a9cVar.summaryText;
            if (h1dVar2 != null) {
                return h1dVar2.entities;
            }
            return null;
        }
        if (!z2) {
            return a9cVar.entities;
        }
        if (a9cVar.voiceTranscriptionOpen) {
            h1d h1dVar3 = a9cVar.translatedVoiceTranscription;
            if (h1dVar3 != null) {
                return h1dVar3.entities;
            }
            return null;
        }
        h1d h1dVar4 = a9cVar.translatedText;
        if (h1dVar4 != null) {
            return h1dVar4.entities;
        }
        return null;
    }

    public final int S1() {
        agc agcVar = this.k.reply_to;
        if (agcVar != null) {
            return agcVar.reply_to_msg_id;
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
        if (qm8.B(spannable)) {
            iw3[] iw3VarArr = (iw3[]) spannable.getSpans(0, spannable.length(), iw3.class);
            pn[] pnVarArr = (pn[]) spannable.getSpans(0, spannable.length(), pn.class);
            if (iw3VarArr != null) {
                if ((iArr[0] - iw3VarArr.length) - (pnVarArr == null ? 0 : pnVarArr.length) <= 0) {
                    for (int i = 0; i < iw3VarArr.length; i++) {
                        String str = iw3VarArr[i].d;
                        if (lw3.b(str)) {
                            z = true;
                            charSequence = str.subSequence(0, str.length() - 2);
                        } else {
                            z = false;
                            charSequence = str;
                        }
                        dsb W = ut6.e0(this.K1).W(charSequence);
                        if (W != null) {
                            int spanStart = spannable.getSpanStart(iw3VarArr[i]);
                            int spanEnd = spannable.getSpanEnd(iw3VarArr[i]);
                            spannable.removeSpan(iw3VarArr[i]);
                            pn pnVar = new pn(W, iw3VarArr[i].a);
                            pnVar.standard = true;
                            pnVar.invert = z;
                            spannable.setSpan(pnVar, spanStart, spanEnd, 33);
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
        a9c a9cVar = this.k;
        if (a9cVar == null) {
            return "";
        }
        agc agcVar = a9cVar.reply_to;
        int i = this.K1;
        if (agcVar == null) {
            boolean y = pth.y(E0(a9cVar));
            a9c a9cVar2 = this.k;
            if (y) {
                J5 = I5(i, E0(a9cVar2));
                charSequence2 = J5;
                charSequence = null;
            } else {
                charSequence = I5(i, E0(a9cVar2));
                charSequence2 = null;
            }
        } else {
            if (agcVar.reply_from != null) {
                ylc ylcVar = agcVar.reply_to_peer_id;
                boolean z = ylcVar == null || pth.n(ylcVar) != E0(this.k);
                cec cecVar = this.k.reply_to.reply_from;
                ylc ylcVar2 = cecVar.from_id;
                if (ylcVar2 == null) {
                    ylc ylcVar3 = cecVar.saved_from_peer;
                    if (ylcVar3 != null) {
                        if (ylcVar3 instanceof umc) {
                            charSequence = J5(i, ylcVar3, z);
                        } else {
                            J5 = J5(i, ylcVar3, z);
                            charSequence2 = J5;
                            charSequence = null;
                        }
                    } else if (!TextUtils.isEmpty(cecVar.from_name)) {
                        charSequence = z ? new SpannableStringBuilder(x6()).append((CharSequence) " ").append((CharSequence) this.k.reply_to.reply_from.from_name) : new SpannableStringBuilder(this.k.reply_to.reply_from.from_name);
                    }
                    charSequence2 = null;
                } else if (ylcVar2 instanceof umc) {
                    charSequence = J5(i, ylcVar2, z);
                    charSequence2 = null;
                } else {
                    J5 = J5(i, ylcVar2, z);
                    charSequence2 = J5;
                    charSequence = null;
                }
            }
            charSequence = null;
            charSequence2 = null;
        }
        ylc ylcVar4 = this.k.reply_to.reply_to_peer_id;
        if (ylcVar4 != null && pth.n(ylcVar4) != E0(this.k)) {
            ylc ylcVar5 = this.k.reply_to.reply_to_peer_id;
            boolean z2 = ylcVar5 instanceof umc;
            if (z2) {
                charSequence = J5(i, ylcVar5, true);
            } else {
                charSequence2 = J5(i, ylcVar5, !z2);
            }
        }
        n57 n57Var = this.C;
        if (n57Var != null) {
            if (pth.y(n57Var.Z1())) {
                if (charSequence2 == null) {
                    charSequence2 = I5(i, this.C.Z1());
                }
            } else if (charSequence == null) {
                charSequence = I5(i, this.C.Z1());
            }
        }
        return charSequence2 != null ? charSequence != null ? new SpannableStringBuilder(charSequence).append((CharSequence) " ").append(charSequence2) : charSequence2 : charSequence != null ? charSequence : md6.M0(2131748415, null);
    }

    public final boolean T3() {
        return U3(this.k, true);
    }

    public final boolean T4() {
        a9c a9cVar = this.k;
        return a9cVar != null && a9cVar.unread;
    }

    public final boolean U(n57 n57Var) {
        return n57Var != null && j1() == n57Var.j1() && E0(this.k) == E0(n57Var.k);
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
        agc agcVar = this.k.reply_to;
        if (agcVar == null) {
            return 0;
        }
        if (z && (agcVar.flags & 2) > 0 && agcVar.reply_to_top_id == 0) {
            return 1;
        }
        return agcVar.reply_to_top_id;
    }

    public final boolean U2() {
        return this.D == 19;
    }

    public final boolean U4() {
        return s1(this.k) instanceof ffc;
    }

    public final CharSequence U5(String str, ArrayList arrayList, AbstractMap abstractMap, xj6 xj6Var) {
        if (TextUtils.indexOf(str, "un2") < 0) {
            return str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        for (int i = 0; i < arrayList.size(); i++) {
            w8d w8dVar = abstractMap != null ? (w8d) abstractMap.get(arrayList.get(i)) : xj6Var != null ? (w8d) xj6Var.f(((Long) arrayList.get(i)).longValue()) : null;
            if (w8dVar == null) {
                w8dVar = rd7.w1(this.K1).b2((Long) arrayList.get(i));
            }
            if (w8dVar != null) {
                String r = hif.r(w8dVar);
                int length = spannableStringBuilder.length();
                if (spannableStringBuilder.length() != 0) {
                    spannableStringBuilder.append((CharSequence) ", ");
                }
                spannableStringBuilder.append((CharSequence) r);
                spannableStringBuilder.setSpan(new eff(String.valueOf(w8dVar.id)), length, r.length() + length, 33);
            }
        }
        return TextUtils.replace(str, new String[]{"un2"}, new CharSequence[]{spannableStringBuilder});
    }

    public final mvb V0() {
        mvb mvbVar;
        q84 b = q84.b(this.K1);
        LongSparseArray longSparseArray = b.c;
        LongSparseArray longSparseArray2 = b.b;
        a9c a9cVar = this.k;
        if (a9cVar == null || (mvbVar = a9cVar.factcheck) == null) {
            return null;
        }
        if (!mvbVar.need_check) {
            if (longSparseArray2.get(mvbVar.hash) == null) {
                mvb mvbVar2 = this.k.factcheck;
                longSparseArray2.put(mvbVar2.hash, mvbVar2);
                mvb mvbVar3 = this.k.factcheck;
                int i = b.a;
                if (mvbVar3 != null) {
                    hg7 c0 = hg7.c0(i);
                    c0.a.b(new yw3(c0, mvbVar3, (byte) 14));
                    if (!b.f) {
                        b.f = true;
                        hg7 c02 = hg7.c0(i);
                        c02.a.b(new de7(c02, (byte) 9));
                    }
                }
            }
            return this.k.factcheck;
        }
        long E0 = E0(a9cVar);
        int j1 = j1();
        long j = this.k.factcheck.hash;
        p84 p84Var = new p84(E0, j1, j);
        if (j1 < 0) {
            return null;
        }
        mvb mvbVar4 = (mvb) longSparseArray2.get(j);
        if (mvbVar4 != null) {
            this.k.factcheck = mvbVar4;
            return mvbVar4;
        }
        if (b.d.contains(p84Var)) {
            return this.k.factcheck;
        }
        HashMap hashMap = (HashMap) longSparseArray.get(E0);
        if (hashMap == null) {
            hashMap = new HashMap();
            longSparseArray.put(E0, hashMap);
        }
        if (!hashMap.containsKey(p84Var)) {
            hashMap.put(p84Var, new ec7(b, p84Var, this, (byte) 19));
            mw3 mw3Var = b.e;
            pm.r(mw3Var);
            pm.i3(mw3Var, 80L);
        }
        return this.k.factcheck;
    }

    public final boolean V2() {
        int i = this.D;
        if (i != 1000) {
            return i == 15;
        }
        boolean B = pth.B(E0(this.k));
        if (B && this.k.stickerVerified != 1) {
            return false;
        }
        if (this.o == null || this.n != null) {
            return W2(L0(), (this.n == null && B && !b4()) ? false : true);
        }
        return true;
    }

    public final boolean V3() {
        a9c a9cVar = this.k;
        return a9cVar == null || s1(a9cVar) == null || (s1(a9cVar) instanceof nec);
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
        return I0() != null ? sc4.t(null, I0()) : X0(this.k);
    }

    public final jp9 W1(int i) {
        xad p2 = p2();
        if (p2 == null) {
            return null;
        }
        if (i <= 0) {
            i = 30;
        }
        if (this.i3 != p2 || this.j3 != i) {
            this.i3 = p2;
            this.j3 = i;
            psb V1 = V1(I0());
            this.h3 = V1 != null ? jp9.c(p2, V1.w, V1.h, i) : null;
        }
        return this.h3;
    }

    public final boolean W3() {
        return (!Y3(this.k) || Z4(this.k) || u4()) ? false : true;
    }

    public final boolean W4() {
        TLRPC.Photo photo;
        b9c b9cVar = this.k.action;
        return (b9cVar == null || (photo = b9cVar.photo) == null || photo.video_sizes.isEmpty()) ? false : true;
    }

    public final long X1() {
        return Y1(yhf.h(this.K1).e(), this.k);
    }

    public final boolean X4() {
        b9c b9cVar = this.k.action;
        if ((b9cVar instanceof lbc) && b9cVar.video) {
            return true;
        }
        return (b9cVar instanceof bac) && b9cVar.video;
    }

    public final boolean X5(a69 a69Var, boolean z) {
        ylc umcVar;
        ylc umcVar2;
        int i;
        sfc sfcVar;
        a9c a9cVar = this.k;
        sfc sfcVar2 = a9cVar.reactions;
        int i2 = this.K1;
        if (sfcVar2 == null) {
            a9cVar.reactions = new tfc();
            a9c a9cVar2 = this.k;
            a9cVar2.reactions.reactions_as_tags = E0(a9cVar2) == yhf.h(i2).e();
            this.k.reactions.can_see_list = C3() || D3();
        }
        ArrayList arrayList = new ArrayList();
        aqc aqcVar = null;
        int i3 = 0;
        for (int i4 = 0; i4 < this.k.reactions.results.size(); i4++) {
            aqc aqcVar2 = this.k.reactions.results.get(i4);
            if (aqcVar2.chosen && !(aqcVar2.reaction instanceof gqc)) {
                arrayList.add(aqcVar2);
                int i5 = aqcVar2.chosen_order;
                if (i5 > i3) {
                    i3 = i5;
                }
            }
            zpc zpcVar = this.k.reactions.results.get(i4).reaction;
            if (zpcVar instanceof eqc) {
                String str = a69Var.f;
                if (str != null) {
                    if (((eqc) zpcVar).emoticon.equals(str)) {
                        aqcVar = this.k.reactions.results.get(i4);
                    }
                }
            }
            if (zpcVar instanceof dqc) {
                long j = a69Var.g;
                if (j != 0 && ((dqc) zpcVar).document_id == j) {
                    aqcVar = this.k.reactions.results.get(i4);
                }
            }
        }
        if (!arrayList.isEmpty() && arrayList.contains(aqcVar) && z) {
            return true;
        }
        rd7 w1 = rd7.w1(i2);
        boolean p = w1.getUserConfig().p();
        us usVar = w1.r4;
        int f = (p ? usVar.F1 : usVar.E1).f();
        if (!arrayList.isEmpty() && arrayList.contains(aqcVar)) {
            if (aqcVar != null) {
                aqcVar.chosen = false;
                int i6 = aqcVar.count - 1;
                aqcVar.count = i6;
                if (i6 <= 0) {
                    this.k.reactions.results.remove(aqcVar);
                }
            }
            if (this.k.reactions.can_see_list) {
                int i7 = 0;
                while (i7 < this.k.reactions.recent_reactions.size()) {
                    if (G1(this.k.reactions.recent_reactions.get(i7).peer_id) == yhf.h(i2).e() && w7i.c(this.k.reactions.recent_reactions.get(i7).reaction, a69Var)) {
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
                if (!(((aqc) arrayList.get(i9)).reaction instanceof gqc) && ((aqc) arrayList.get(i9)).chosen_order < ((aqc) arrayList.get(i8)).chosen_order) {
                    i8 = i9;
                }
            }
            aqc aqcVar3 = (aqc) arrayList.get(i8);
            aqcVar3.chosen = false;
            int i10 = aqcVar3.count - 1;
            aqcVar3.count = i10;
            if (i10 <= 0) {
                this.k.reactions.results.remove(aqcVar3);
            }
            arrayList.remove(aqcVar3);
            if (this.k.reactions.can_see_list) {
                int i11 = 0;
                while (i11 < this.k.reactions.recent_reactions.size()) {
                    if (G1(this.k.reactions.recent_reactions.get(i11).peer_id) == yhf.h(i2).e() && w7i.c(this.k.reactions.recent_reactions.get(i11).reaction, a69Var)) {
                        this.k.reactions.recent_reactions.remove(i11);
                        i11--;
                    }
                    i11++;
                }
            }
        }
        if (aqcVar == null) {
            int Q0 = rd7.w1(i2).Q0(E0(this.k));
            a9c a9cVar3 = this.k;
            if (a9cVar3 == null || (sfcVar = a9cVar3.reactions) == null) {
                i = 0;
            } else {
                ArrayList<aqc> arrayList2 = sfcVar.results;
                int size = arrayList2.size();
                i = 0;
                int i12 = 0;
                while (i12 < size) {
                    aqc aqcVar4 = arrayList2.get(i12);
                    i12++;
                    if (!(aqcVar4.reaction instanceof gqc)) {
                        i++;
                    }
                }
            }
            if (i + 1 > Q0) {
                return false;
            }
            aqcVar = new bqc();
            aqcVar.reaction = a69Var.g();
            this.k.reactions.results.add(aqcVar);
        }
        aqcVar.chosen = true;
        aqcVar.count++;
        aqcVar.chosen_order = i3 + 1;
        a9c a9cVar4 = this.k;
        if (a9cVar4.reactions.can_see_list || (a9cVar4.dialog_id > 0 && f > 1)) {
            mfc mfcVar = new mfc();
            a9c a9cVar5 = this.k;
            if (!a9cVar5.isThreadMessage || a9cVar5.fwd_from == null) {
                rd7 w12 = rd7.w1(i2);
                nlb P0 = w12.P0(-E0(this.k));
                if (P0 == null || (umcVar = P0.default_send_as) == null) {
                    umcVar = new umc();
                    umcVar.user_id = yhf.h(w12.getAccountInstance().a).n;
                }
                mfcVar.peer_id = umcVar;
            } else {
                rd7 w13 = rd7.w1(i2);
                nlb P02 = w13.P0(-d1());
                if (P02 == null || (umcVar2 = P02.default_send_as) == null) {
                    umcVar2 = new umc();
                    umcVar2.user_id = yhf.h(w13.getAccountInstance().a).n;
                }
                mfcVar.peer_id = umcVar2;
            }
            this.k.reactions.recent_reactions.add(0, mfcVar);
            if (a69Var.f != null) {
                eqc eqcVar = new eqc();
                mfcVar.reaction = eqcVar;
                eqcVar.emoticon = a69Var.f;
            } else {
                dqc dqcVar = new dqc();
                mfcVar.reaction = dqcVar;
                dqcVar.document_id = a69Var.g;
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
        return L0() != null ? sc4.t(null, L0()) : X0(this.k);
    }

    public final long Z1() {
        ylc ylcVar;
        a9c a9cVar = this.k;
        cec cecVar = a9cVar.fwd_from;
        if (cecVar == null || (ylcVar = cecVar.saved_from_peer) == null) {
            ylc ylcVar2 = a9cVar.from_id;
            if (ylcVar2 instanceof umc) {
                return ylcVar2.user_id;
            }
            if (ylcVar2 instanceof qmc) {
                return -ylcVar2.channel_id;
            }
            if (ylcVar2 instanceof smc) {
                return -ylcVar2.chat_id;
            }
            if (a9cVar.post) {
                return a9cVar.peer_id.channel_id;
            }
        } else {
            long j = ylcVar.user_id;
            if (j != 0) {
                ylc ylcVar3 = cecVar.from_id;
                return ylcVar3 instanceof umc ? ylcVar3.user_id : j;
            }
            if (ylcVar.channel_id != 0) {
                if (x4()) {
                    ylc ylcVar4 = this.k.fwd_from.from_id;
                    if (ylcVar4 instanceof umc) {
                        return ylcVar4.user_id;
                    }
                }
                cec cecVar2 = this.k.fwd_from;
                ylc ylcVar5 = cecVar2.from_id;
                return ylcVar5 instanceof qmc ? -ylcVar5.channel_id : ylcVar5 instanceof smc ? -ylcVar5.chat_id : -cecVar2.saved_from_peer.channel_id;
            }
            long j2 = ylcVar.chat_id;
            if (j2 != 0) {
                ylc ylcVar6 = cecVar.from_id;
                return ylcVar6 instanceof umc ? ylcVar6.user_id : ylcVar6 instanceof qmc ? -ylcVar6.channel_id : ylcVar6 instanceof smc ? -ylcVar6.chat_id : -j2;
            }
        }
        return 0L;
    }

    public final boolean Z3() {
        return s1(this.k) != null && a4(L0());
    }

    public final void Z5(long j) {
        sfc sfcVar;
        ArrayList<wfc> arrayList;
        a9c a9cVar = this.k;
        if (a9cVar == null || (sfcVar = a9cVar.reactions) == null || (arrayList = sfcVar.top_reactors) == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            wfc wfcVar = arrayList.get(i);
            i++;
            wfc wfcVar2 = wfcVar;
            if (wfcVar2 != null && wfcVar2.my) {
                boolean z = j == 2666000;
                wfcVar2.anonymous = z;
                if (z) {
                    wfcVar2.peer_id = null;
                } else {
                    wfcVar2.peer_id = rd7.w1(this.K1).C1(j);
                }
            }
        }
    }

    public final Long a1() {
        cec cecVar;
        ylc ylcVar;
        a9c a9cVar = this.k;
        if (a9cVar == null || (cecVar = a9cVar.fwd_from) == null || (ylcVar = cecVar.from_id) == null) {
            return null;
        }
        return Long.valueOf(pth.n(ylcVar));
    }

    public final long a2() {
        znf znfVar = this.p3;
        if (znfVar != null) {
            return znfVar.g.size;
        }
        znf znfVar2 = this.q3;
        if (znfVar2 != null) {
            return znfVar2.g.size;
        }
        znf znfVar3 = this.r3;
        return znfVar3 != null ? znfVar3.g.size : u1(s1(this.k));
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
        agc agcVar = this.k.reply_to;
        if (agcVar != null && !TextUtils.isEmpty(agcVar.quote_text)) {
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
            String lowerCase4 = sc4.D(I0()).toLowerCase();
            if (lowerCase4.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
            arrayList2.addAll(Arrays.asList(lowerCase4.split("[^\\p{L}#$]+")));
        }
        if ((s1(this.k) instanceof ifc) && (s1(this.k).webpage instanceof hdd)) {
            xcd xcdVar = s1(this.k).webpage;
            String str3 = xcdVar.title;
            if (str3 == null) {
                str3 = xcdVar.site_name;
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
        return rd7.w1(this.K1).f2(a1.longValue());
    }

    public final long b2() {
        smd smdVar;
        fec s1 = s1(this.k);
        if (!(s1 instanceof iec) || (smdVar = ((iec) s1).game_outcome) == null) {
            return 0L;
        }
        long j = smdVar.ton_amount;
        return j > 0 ? j : -smdVar.stake_ton_amount;
    }

    public final boolean b3() {
        byte b = this.Z2;
        if (b == 0) {
            w8d b2 = E0(this.k) > 0 ? rd7.w1(this.K1).b2(Long.valueOf(E0(this.k))) : null;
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
                this.U = s92.a;
                this.D = 27;
                this.i1 = rd7.w1(i3).d4.getBoolean("c" + E0(this.k) + "_rec", true);
            } else {
                a9c a9cVar = this.k;
                if (!(a9cVar instanceof lgc) && !(a9cVar instanceof TLRPC.TL_messageForwarded_old2)) {
                    rib ribVar = this.L1;
                    if (ribVar != null) {
                        sib sibVar = ribVar.action;
                        if (sibVar instanceof jjb) {
                            jjb jjbVar = (jjb) sibVar;
                            this.U = s92.b;
                            mbd mbdVar = jjbVar.new_value;
                            if ((mbdVar instanceof rbd) && mbdVar.id == 0 && mbdVar.settings == null) {
                                this.D = 10;
                            } else {
                                this.D = 22;
                                ArrayList arrayList = new ArrayList();
                                this.p0 = arrayList;
                                dsb dsbVar = jjbVar.new_value.document;
                                if (dsbVar != null) {
                                    arrayList.addAll(dsbVar.thumbs);
                                    this.n0 = jjbVar.new_value.document;
                                }
                            }
                        }
                    }
                    if (a9cVar instanceof ogc) {
                        b9c b9cVar = a9cVar.action;
                        if ((b9cVar instanceof i9c) || (b9cVar instanceof zac) || (b9cVar instanceof yac)) {
                            this.U = s92.b;
                            this.D = 10;
                        } else if (b9cVar instanceof bcc) {
                            this.U = s92.b;
                            this.D = 10;
                        } else if (b9cVar instanceof xbc) {
                            this.U = s92.b;
                            this.D = 22;
                            xbc xbcVar = (xbc) b9cVar;
                            ArrayList arrayList2 = new ArrayList();
                            this.p0 = arrayList2;
                            dsb dsbVar2 = xbcVar.wallpaper.document;
                            if (dsbVar2 != null) {
                                arrayList2.addAll(dsbVar2.thumbs);
                                this.n0 = xbcVar.wallpaper.document;
                            }
                        } else if (b9cVar instanceof kcc) {
                            this.U = s92.b;
                            this.D = 21;
                            ArrayList arrayList3 = new ArrayList();
                            this.p0 = arrayList3;
                            arrayList3.addAll(this.k.action.photo.sizes);
                            this.n0 = this.k.action.photo;
                        } else if (b9cVar instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                            this.D = 0;
                        } else {
                            boolean z = b9cVar instanceof hac;
                            if (z && ((hac) b9cVar).boost_peer != null) {
                                this.U = s92.b;
                                this.D = 25;
                            } else if ((b9cVar instanceof jac) || z) {
                                this.U = s92.b;
                                this.D = 18;
                            } else if ((b9cVar instanceof lac) || (b9cVar instanceof ccc) || (b9cVar instanceof pbc) || (((b9cVar instanceof gcc) && ((gcc) b9cVar).refunded) || (b9cVar instanceof mac))) {
                                this.U = s92.b;
                                this.D = 30;
                            } else if ((b9cVar instanceof t9c) || (b9cVar instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                this.U = s92.b;
                                this.D = 11;
                            } else if (b9cVar instanceof TLRPC.TL_messageEncryptedAction) {
                                ypb ypbVar = b9cVar.encryptedAction;
                                if ((ypbVar instanceof jqb) || (ypbVar instanceof kqb)) {
                                    this.U = s92.b;
                                    this.D = 10;
                                } else {
                                    this.U = s92.y;
                                    this.D = -1;
                                }
                            } else if (b9cVar instanceof vac) {
                                this.U = s92.y;
                                this.D = -1;
                            } else if ((b9cVar instanceof lbc) || (b9cVar instanceof bac)) {
                                this.D = 16;
                            } else if ((b9cVar instanceof vbc) && (((vbc) b9cVar).theme instanceof lob)) {
                                this.D = 31;
                                this.U = s92.b;
                            } else if (ew7.o(a9cVar)) {
                                this.D = 10;
                                this.U = s92.b;
                            } else {
                                b9c b9cVar2 = this.k.action;
                                if ((b9cVar2 instanceof ecc) || (b9cVar2 instanceof dcc)) {
                                    this.D = 33;
                                    this.U = s92.b;
                                } else if ((b9cVar2 instanceof h9c) && ((h9c) b9cVar2).community_id != 0) {
                                    this.D = 37;
                                    this.U = s92.b;
                                } else if (b9cVar2 instanceof fcc) {
                                    this.D = 34;
                                    this.U = s92.b;
                                } else if (b9cVar2 instanceof jcc) {
                                    this.D = 32;
                                    this.U = s92.b;
                                } else if (b9cVar2 instanceof abc) {
                                    this.D = 35;
                                    this.U = s92.b;
                                } else {
                                    this.U = s92.b;
                                    this.D = 10;
                                }
                            }
                        }
                    }
                } else if (s1(a9cVar) instanceof ffc) {
                    this.U = s92.s;
                    this.D = 38;
                } else if (this.G0) {
                    this.D = 0;
                } else {
                    a9c a9cVar2 = this.k;
                    if (a9cVar2.rich_message != null || (s1(a9cVar2) instanceof kfc)) {
                        this.D = 36;
                    } else if (this.n == null && this.o == null) {
                        a9c a9cVar3 = this.k;
                        if (a9cVar3.media instanceof yec) {
                            this.D = 29;
                        } else if (U3(a9cVar3, false) && !h3() && !E4() && this.P1 >= 1 && !this.O1 && this.k != null && !F2()) {
                            this.D = 19;
                        } else if (T3()) {
                            this.D = 0;
                            if (TextUtils.isEmpty(this.v) && this.T == 0) {
                                this.v = "";
                            }
                        } else if (B2()) {
                            this.D = 20;
                        } else if (s1(this.k).ttl_seconds != 0 && ((s1(this.k).photo instanceof TLRPC.TL_photoEmpty) || (L0() instanceof ssb) || (((s1(this.k) instanceof kec) && L0() == null) || this.I0))) {
                            this.U = s92.b;
                            this.D = 10;
                        } else if (s1(this.k) instanceof sec) {
                            this.D = 26;
                        } else if (s1(this.k) instanceof tec) {
                            this.D = 28;
                        } else if (s1(this.k) instanceof iec) {
                            this.D = 15;
                            if (s1(this.k).document == null) {
                                s1(this.k).document = new rsb();
                                s1(this.k).document.file_reference = new byte[0];
                                s1(this.k).document.mime_type = "application/x-tgsdice";
                                s1(this.k).document.dc_id = TLObject.FLAG_31;
                                s1(this.k).document.id = -2147483648L;
                                lsb lsbVar = new lsb();
                                lsbVar.w = 512;
                                lsbVar.h = 512;
                                s1(this.k).document.attributes.add(lsbVar);
                            }
                        } else {
                            boolean z2 = s1(this.k) instanceof zec;
                            a9c a9cVar4 = this.k;
                            if (z2) {
                                this.D = Z4(a9cVar4) ? 3 : 1;
                            } else if ((s1(a9cVar4) instanceof pec) || (s1(this.k) instanceof gfc) || (s1(this.k) instanceof qec)) {
                                this.D = 4;
                            } else if (u4()) {
                                this.D = 5;
                            } else if (Z4(this.k)) {
                                this.D = 3;
                            } else if (f5(this.k)) {
                                this.D = 2;
                            } else if (W3()) {
                                this.D = 14;
                            } else if (s1(this.k) instanceof gec) {
                                this.D = 12;
                            } else if ((s1(this.k) instanceof bfc) || (s1(this.k) instanceof efc)) {
                                this.D = 17;
                                this.x1 = new ArrayList();
                            } else if (s1(this.k) instanceof ffc) {
                                this.D = 0;
                            } else if (s1(this.k) instanceof kec) {
                                dsb L0 = L0();
                                if (L0 == null || L0.mime_type == null) {
                                    this.D = 9;
                                } else if (F3(L0, L2())) {
                                    this.D = 8;
                                } else if (G4()) {
                                    this.D = 13;
                                } else if (V2()) {
                                    this.D = 15;
                                } else {
                                    this.D = 9;
                                }
                            } else if (s1(this.k) instanceof oec) {
                                this.D = 0;
                            } else if (s1(this.k) instanceof wec) {
                                this.D = 0;
                            } else if (s1(this.k) instanceof dfc) {
                                int i4 = s1(this.k).via_mention ? 24 : 23;
                                this.D = i4;
                                if (i4 == 24) {
                                    this.U = s92.b;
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
        r6(rd7.w1(i3).d, rd7.w1(i3).b, null, null);
        s0(false);
    }

    public final boolean c(CharSequence charSequence, boolean z, boolean z2) {
        if (charSequence == null) {
            return false;
        }
        if (!this.G0 && !(s1(this.k) instanceof ffc)) {
            return b(charSequence, S0(), c4(), true, z, z2, 0);
        }
        ArrayList arrayList = new ArrayList();
        mdc mdcVar = new mdc();
        mdcVar.offset = 0;
        mdcVar.length = charSequence.length();
        arrayList.add(mdcVar);
        return b(charSequence, arrayList, c4(), true, z, z2, 0);
    }

    public final String c1() {
        cec cecVar = this.k.fwd_from;
        if (cecVar == null) {
            return null;
        }
        ylc ylcVar = cecVar.from_id;
        boolean z = ylcVar instanceof qmc;
        int i = this.K1;
        if (z) {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
            if (O0 != null) {
                return O0.title;
            }
            return null;
        }
        if (ylcVar instanceof smc) {
            jlb O02 = rd7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
            if (O02 != null) {
                return O02.title;
            }
            return null;
        }
        if (ylcVar instanceof umc) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(this.k.fwd_from.from_id.user_id));
            if (b2 != null) {
                return hif.r(b2);
            }
            return null;
        }
        String str = cecVar.from_name;
        if (str != null) {
            return str;
        }
        return null;
    }

    public final String c2() {
        dsb L0 = L0();
        if (L0 == null) {
            return null;
        }
        ArrayList<esb> arrayList = L0.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            esb esbVar = arrayList.get(i);
            i++;
            esb esbVar2 = esbVar;
            if (esbVar2 instanceof msb) {
                return esbVar2.alt;
            }
        }
        return null;
    }

    public final boolean c3() {
        byte b = this.a3;
        if (b == 0) {
            b = (E0(this.k) >= 0 || !lc2.V(rd7.w1(this.K1).O0(Long.valueOf(-E0(this.k))))) ? (byte) 1 : (byte) 2;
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
        long e = yhf.h(this.K1).e();
        if (this.o2 || E0(this.k) == e) {
            cec cecVar = this.k.fwd_from;
            if (cecVar == null) {
                this.d3 = Boolean.TRUE;
                return true;
            }
            ylc ylcVar = cecVar.from_id;
            if ((ylcVar == null || ylcVar.user_id != e) && !cecVar.saved_out) {
                z = false;
            }
            this.d3 = Boolean.valueOf(z);
            return z;
        }
        ylc ylcVar2 = this.k.peer_id;
        jlb jlbVar = null;
        if (ylcVar2 != null) {
            long j = ylcVar2.channel_id;
            if (j != 0) {
                jlbVar = x0(null, null, j);
            }
        }
        a9c a9cVar = this.k;
        if (a9cVar.out) {
            ylc ylcVar3 = a9cVar.from_id;
            if ((ylcVar3 instanceof umc) || ((ylcVar3 instanceof qmc) && !lc2.V(jlbVar))) {
                a9c a9cVar2 = this.k;
                if (!a9cVar2.post) {
                    cec cecVar2 = a9cVar2.fwd_from;
                    if (cecVar2 == null) {
                        this.d3 = Boolean.TRUE;
                        return true;
                    }
                    ylc ylcVar4 = cecVar2.saved_from_peer;
                    if (ylcVar4 != null && ylcVar4.user_id != e) {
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
        dsb I0 = I0();
        if (I0 == null) {
            return null;
        }
        for (int i = 0; i < I0.attributes.size(); i++) {
            esb esbVar = I0.attributes.get(i);
            if ((esbVar instanceof msb) || (esbVar instanceof isb)) {
                String str = esbVar.alt;
                if (str != null && str.length() > 0) {
                    return esbVar.alt;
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
        a9c a9cVar = this.k;
        if (a9cVar == null) {
            return false;
        }
        if (!a9cVar.paid_suggested_post_stars && !a9cVar.paid_suggested_post_ton) {
            return false;
        }
        int i = this.K1;
        return ((long) (ConnectionsManager.getInstance(i).getCurrentTime() - this.k.date)) < rd7.w1(i).r4.h.g(TimeUnit.SECONDS);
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

    public final xcd e2() {
        if (!M4()) {
            return null;
        }
        hdd hddVar = this.k3;
        if (hddVar != null) {
            return hddVar;
        }
        hdd hddVar2 = new hdd();
        hddVar2.type = "telegram_story";
        ddd dddVar = new ddd();
        dddVar.id = this.k.media.id;
        dddVar.peer = rd7.w1(this.K1).C1(this.k.media.user_id);
        i0d i0dVar = this.k.media.storyItem;
        if (i0dVar != null) {
            dddVar.flags |= 1;
            dddVar.storyItem = i0dVar;
        }
        hddVar2.attributes.add(dddVar);
        this.k3 = hddVar2;
        return hddVar2;
    }

    public final boolean e4() {
        return f4(this.k);
    }

    public final boolean e6() {
        return !this.k2;
    }

    public final void f(int i, long j, boolean z) {
        a9c a9cVar = this.k;
        if (a9cVar.reactions == null) {
            a9cVar.reactions = new tfc();
            a9c a9cVar2 = this.k;
            a9cVar2.reactions.reactions_as_tags = E0(a9cVar2) == yhf.h(this.K1).e();
            this.k.reactions.can_see_list = C3() || D3();
        }
        g(this.K1, this.k.reactions, i, j, z);
    }

    public final TLObject f1() {
        a9c a9cVar = this.k;
        if (a9cVar == null) {
            return null;
        }
        ylc ylcVar = a9cVar.from_id;
        boolean z = ylcVar instanceof qmc;
        int i = this.K1;
        if (z) {
            return rd7.w1(i).O0(Long.valueOf(this.k.from_id.channel_id));
        }
        if (ylcVar instanceof umc) {
            return rd7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        }
        if (ylcVar instanceof smc) {
            return rd7.w1(i).O0(Long.valueOf(this.k.from_id.chat_id));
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
        jlb O0 = rd7.w1(i).O0(Long.valueOf(-E0(this.k)));
        return h2(i, this.k, h3h.b(h3h.b(h3h.b(0, 1, lc2.c0(O0)), 4, lc2.p0(O0)), 8, hif.w(rd7.w1(i).b2(Long.valueOf(E0(this.k))))));
    }

    public final boolean g3() {
        a9c a9cVar;
        b9c b9cVar;
        x8d c2;
        mbd mbdVar;
        return (!l5() || (a9cVar = this.k) == null || (b9cVar = a9cVar.action) == null || b9cVar.wallpaper == null || (c2 = rd7.w1(this.K1).c2(E0(this.k))) == null || (mbdVar = c2.wallpaper) == null || !c2.wallpaper_overridden || this.k.action.wallpaper.id != mbdVar.id) ? false : true;
    }

    public final boolean g4() {
        return this.D == 17 && (s1(this.k) instanceof bfc);
    }

    public final boolean g5() {
        a9c a9cVar;
        fec fecVar;
        return f5(this.k) && (a9cVar = this.k) != null && (fecVar = a9cVar.media) != null && fecVar.ttl_seconds == Integer.MAX_VALUE;
    }

    public final boolean g6() {
        return h6(this.k);
    }

    public final Spannable h0(t1d t1dVar) {
        CharSequence i0 = i0(t1dVar.title, c4());
        if (!(i0 instanceof Spannable)) {
            i0 = new SpannableStringBuilder(i0);
        }
        Spannable spannable = (Spannable) i0;
        spannable.setSpan(new dff("task?" + t1dVar.id, 0), 0, i0.length(), 33);
        return spannable;
    }

    public final long h1() {
        long j = this.d;
        return j != 0 ? j : i1();
    }

    public final boolean h3() {
        return s1(this.k) instanceof iec;
    }

    public final boolean h5() {
        a9c a9cVar = this.k;
        if (a9cVar == null) {
            return false;
        }
        if (!f5(a9cVar) && (!u4() || !l9f.p(this))) {
            return false;
        }
        a9c a9cVar2 = this.k;
        if (!a9cVar2.voiceTranscriptionOpen || a9cVar2.voiceTranscription == null) {
            return false;
        }
        return a9cVar2.voiceTranscriptionFinal || l9f.o(this);
    }

    public final boolean i() {
        ylc ylcVar;
        if (!yda.P0) {
            return false;
        }
        a9c a9cVar = this.k;
        if (a9cVar != null && (ylcVar = a9cVar.peer_id) != null && (ylcVar.channel_id != 0 || ylcVar.chat_id != 0)) {
            rd7 w1 = rd7.w1(this.K1);
            ylc ylcVar2 = this.k.peer_id;
            long j = ylcVar2.channel_id;
            if (j == 0) {
                j = ylcVar2.chat_id;
            }
            jlb O0 = w1.O0(Long.valueOf(j));
            if ((O0 == null || !O0.gigagroup) && O0 != null && ((lc2.C(O0.banned_rights, 8) || lc2.C(O0.default_banned_rights, 8)) && !lc2.N(O0))) {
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
        a9c a9cVar = this.k;
        return (a9cVar == null || a9cVar.peer_id == null || b4() || E4() || !rd7.w1(this.K1).Q2(E0(this.k))) ? false : true;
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
                a9c a9cVar = this.k;
                if (!(a9cVar instanceof TLRPC.TL_message_old)) {
                    if (!(a9cVar instanceof TLRPC.TL_message_old2)) {
                        if (!(a9cVar instanceof TLRPC.TL_message_old3)) {
                            if (!(a9cVar instanceof TLRPC.TL_message_old4)) {
                                if (!(a9cVar instanceof TLRPC.TL_messageForwarded_old)) {
                                    if (!(a9cVar instanceof TLRPC.TL_messageForwarded_old2)) {
                                        if (!(a9cVar instanceof TLRPC.TL_message_secret)) {
                                            if (!(s1(a9cVar) instanceof wec)) {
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
        a9c a9cVar = this.k;
        int i = a9cVar.ephemeralAnchorMsgId;
        return i != 0 ? i : a9cVar.id;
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
        fec s1 = s1(this.k);
        if (s1 instanceof bfc) {
            return k5((bfc) s1);
        }
        return false;
    }

    public final void k(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        w8d b2 = D3() ? rd7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id)) : null;
        this.v = charSequence;
        ArrayList S0 = S0();
        TextPaint textPaint = s1(this.k) instanceof oec ? eve.r2 : eve.i2;
        int[] iArr = i() ? new int[1] : null;
        CharSequence m = lw3.m(this.v, textPaint.getFontMetricsInt(), false, iArr, 0);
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
        a9c a9cVar;
        if (this.L2 || this.v == null || (a9cVar = this.k) == null || a9cVar.entities == null) {
            return;
        }
        ylc ylcVar = a9cVar.from_id;
        if (ylcVar instanceof umc) {
            long j = ylcVar.user_id;
            if (j == 777000 || j == 489000) {
                Pattern pattern = z3;
                if (pattern == null) {
                    pattern = Pattern.compile("[\\d\\-]{5,8}");
                    z3 = pattern;
                }
                try {
                    Matcher matcher = pattern.matcher(this.v);
                    if (matcher.find()) {
                        sdc sdcVar = new sdc();
                        sdcVar.offset = matcher.start();
                        sdcVar.length = matcher.end() - sdcVar.offset;
                        this.k.entities.add(sdcVar);
                    }
                } catch (Exception e) {
                    xc4.g(e, false);
                }
                this.L2 = true;
            }
        }
    }

    public final void l(int i, String str) {
        a9c a9cVar = this.k;
        if (a9cVar == null) {
            return;
        }
        if (i != 0) {
            a9cVar.flags |= TLObject.FLAG_30;
            a9cVar.quick_reply_shortcut_id = i;
            u3c u3cVar = new u3c();
            u3cVar.shortcut_id = i;
            this.k.quick_reply_shortcut = u3cVar;
            return;
        }
        if (str != null) {
            t3c t3cVar = new t3c();
            t3cVar.shortcut = str;
            this.k.quick_reply_shortcut = t3cVar;
        } else {
            a9cVar.flags &= -1073741825;
            a9cVar.quick_reply_shortcut_id = 0;
            a9cVar.quick_reply_shortcut = null;
        }
    }

    public final void l0() {
        boolean z;
        h1d h1dVar;
        h1d h1dVar2;
        h1d h1dVar3;
        i0d i0dVar;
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
                a9c a9cVar = this.k;
                if (a9cVar.translatedText != null || (this.N2 && a9cVar.translatedSummaryText != null)) {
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
        a9c a9cVar2 = this.k;
        String str = a9cVar2.message;
        ArrayList<wcc> arrayList = a9cVar2.entities;
        if (this.D == 23) {
            fec fecVar = a9cVar2.media;
            if (fecVar != null && (i0dVar = fecVar.storyItem) != null) {
                str = i0dVar.caption;
                arrayList = i0dVar.entities;
                z = true;
                a9c a9cVar3 = this.k;
                h1dVar = a9cVar3.translatedSummaryText;
                if (h1dVar == null && this.N2 && this.M2) {
                    this.V2 = true;
                    this.T2 = true;
                    str = h1dVar.text;
                    arrayList = h1dVar.entities;
                } else {
                    h1dVar2 = a9cVar3.summaryText;
                    if (h1dVar2 == null && this.N2) {
                        this.V2 = true;
                        this.T2 = false;
                        str = h1dVar2.text;
                        arrayList = h1dVar2.entities;
                    } else {
                        h1dVar3 = a9cVar3.translatedText;
                        if (h1dVar3 == null && this.M2) {
                            this.V2 = false;
                            this.T2 = true;
                            str = h1dVar3.text;
                            arrayList = h1dVar3.entities;
                        } else {
                            this.V2 = false;
                            this.T2 = false;
                        }
                    }
                }
                if (!T3() || (s1(this.k) instanceof oec) || TextUtils.isEmpty(str)) {
                    return;
                }
                CharSequence m = lw3.m(str, eve.i2.getFontMetricsInt(), false, null, 0);
                this.z = m;
                this.z = Q5(m, arrayList, eve.i2.getFontMetricsInt(), false);
                boolean z4 = z || (!(this.k.send_state != 0 ? false : arrayList.isEmpty() ^ true) && (this.T != 0 || (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_old) || (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer68) || (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer74) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument_old) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer68) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer74) || ((b4() && this.k.send_state != 0) || this.k.id < 0)));
                if (z4) {
                    if (N(this.z)) {
                        try {
                            pm.c((Spannable) this.z, 5, false, true);
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                    }
                    h(c4(), this.z, true, 0, 0, true);
                }
                c(this.z, false, z4);
                this.z = zo4.a(this.z, true);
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
            a9c a9cVar4 = this.k;
            str = a9cVar4.media.description;
            a9cVar4.message = str;
        }
        z = false;
        a9c a9cVar32 = this.k;
        h1dVar = a9cVar32.translatedSummaryText;
        if (h1dVar == null) {
        }
        h1dVar2 = a9cVar32.summaryText;
        if (h1dVar2 == null) {
        }
        h1dVar3 = a9cVar32.translatedText;
        if (h1dVar3 == null) {
        }
        this.V2 = false;
        this.T2 = false;
        if (T3()) {
        }
    }

    public final int l2() {
        a9c a9cVar;
        if (!this.M2 || this.N2 || (a9cVar = this.k) == null || a9cVar.voiceTranscriptionOpen || a9cVar.translatedText == null) {
            return -1;
        }
        return a9cVar.translatedUntranslatedStart;
    }

    public final boolean l3() {
        a9c a9cVar = this.k;
        return (a9cVar == null || (a9cVar.flags & 32768) == 0 || a9cVar.edit_date == 0 || a9cVar.edit_hide) ? false : true;
    }

    public final boolean l4() {
        cec cecVar = this.k.fwd_from;
        return (cecVar == null || TextUtils.isEmpty(cecVar.from_name)) ? false : true;
    }

    public final boolean l5() {
        if (this.D == 22) {
            return true;
        }
        a9c a9cVar = this.k;
        return a9cVar != null && (a9cVar.action instanceof bcc);
    }

    public final int l6() {
        al9 al9Var = this.z2;
        if (al9Var != null) {
            return al9Var.t();
        }
        if (this.C2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            int i3 = ((k57) this.C2.get(i2)).f;
            k57 k57Var = (k57) this.C2.get(i2);
            i += ((k57Var.N && k57Var.f()) ? k57Var.J : k57Var.w) + i3 + ((k57) this.C2.get(i2)).h;
        }
        return i;
    }

    public final void m() {
        n(this.v);
    }

    public final void m0() {
        String str;
        ArrayList<wcc> arrayList;
        ioc iocVar;
        if (this.D != 17) {
            return;
        }
        fec s1 = s1(this.k);
        if (!(s1 instanceof bfc) || (iocVar = ((bfc) s1).results) == null) {
            str = null;
            arrayList = null;
        } else {
            str = iocVar.solution;
            arrayList = iocVar.solution_entities;
        }
        if (str == null) {
            this.A = null;
            return;
        }
        CharSequence m = lw3.m(str, eve.V2.getFontMetricsInt(), false, null, 0);
        this.A = m;
        Spannable Q5 = Q5(m, arrayList, eve.V2.getFontMetricsInt(), false);
        this.A = Q5;
        b(Q5, arrayList, c4(), true, false, false, 0);
    }

    public final a5c m1() {
        return o1(this.k);
    }

    public final w8d m2(AbstractMap abstractMap, xj6 xj6Var, long j) {
        w8d w8dVar = abstractMap != null ? (w8d) abstractMap.get(Long.valueOf(j)) : xj6Var != null ? (w8d) xj6Var.f(j) : null;
        return w8dVar == null ? rd7.w1(this.K1).b2(Long.valueOf(j)) : w8dVar;
    }

    public final boolean m3() {
        a9c a9cVar = this.k;
        return a9cVar.send_state == 3 && a9cVar.id > 0;
    }

    public final boolean m4() {
        if (this.D != 17) {
            return false;
        }
        fec s1 = s1(this.k);
        if (s1 instanceof bfc) {
            return ((bfc) s1).poll.public_voters;
        }
        return false;
    }

    public final boolean m5() {
        a9c a9cVar;
        if (!l5() || (a9cVar = this.k) == null) {
            return false;
        }
        b9c b9cVar = a9cVar.action;
        return (b9cVar instanceof xbc) && ((xbc) b9cVar).for_both;
    }

    public final int m6(tb2 tb2Var) {
        if (this.C2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            i += ((k57) this.C2.get(i2)).n(tb2Var) + ((k57) this.C2.get(i2)).f + ((k57) this.C2.get(i2)).h;
        }
        return i;
    }

    public final void n(CharSequence charSequence) {
        a9c a9cVar;
        n57 n57Var = this.C;
        if (n57Var != null) {
            if (n57Var.s5()) {
                h(c4(), charSequence, false, 3, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                return;
            }
            if (Z4(n57Var.k)) {
                h(c4(), charSequence, false, 3, (int) n57Var.P0(), false);
                return;
            }
            if (n57Var.W3() || f5(n57Var.k)) {
                h(c4(), charSequence, false, 4, (int) n57Var.P0(), false);
            }
            if (charSequence != this.v || (a9cVar = this.k) == null) {
                return;
            }
            b9c b9cVar = a9cVar.action;
            if ((b9cVar instanceof pcc) || (b9cVar instanceof occ)) {
                q6();
            }
        }
    }

    public final void n0(w8d w8dVar) {
        int i = this.K1;
        if (w8dVar == null && D3()) {
            w8dVar = rd7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        }
        n57 n57Var = this.C;
        cwb cwbVar = (n57Var == null || r1(n57Var) == null || r1(this.C).game == null) ? null : r1(this.C).game;
        if (cwbVar == null) {
            if (w8dVar == null || w8dVar.id != yhf.h(i).e()) {
                this.v = T5(md6.a0("ActionUserScored", null, 2131754499, md6.G(this.k.action.score, "Points", new Object[0])), "un1", w8dVar);
                return;
            } else {
                this.v = md6.a0("ActionYouScored", null, 2131754485, md6.G(this.k.action.score, "Points", new Object[0]));
                return;
            }
        }
        if (w8dVar == null || w8dVar.id != yhf.h(i).e()) {
            this.v = T5(md6.a0("ActionUserScoredInGame", null, 2131754498, md6.G(this.k.action.score, "Points", new Object[0])), "un1", w8dVar);
        } else {
            this.v = md6.a0("ActionYouScoredInGame", null, 2131754484, md6.G(this.k.action.score, "Points", new Object[0]));
        }
        this.v = T5(this.v, "un2", cwbVar);
    }

    public final boolean n3() {
        boolean z = s1(this.k) instanceof zec;
        a9c a9cVar = this.k;
        return z ? s1(a9cVar).photo.id == 0 : (s1(a9cVar) instanceof kec) && s1(this.k).document.dc_id == 0;
    }

    public final boolean n4() {
        return o4(this.k);
    }

    public final boolean n5() {
        return s1(this.k) instanceof ifc;
    }

    public final int n6() {
        al9 al9Var = this.z2;
        if (al9Var != null) {
            return al9Var.t();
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
            int i3 = ((k57) this.C2.get(i2)).f;
            k57 k57Var = (k57) this.C2.get(i2);
            i += i3 + (k57Var.N ? k57Var.J : k57Var.w) + ((k57) this.C2.get(i2)).h;
        }
        this.c3 = Integer.valueOf(i);
        return i;
    }

    public final boolean o() {
        fec s1 = s1(this.k);
        if (!(s1 instanceof efc) || z3(this.k)) {
            return false;
        }
        efc efcVar = (efc) s1;
        if (efcVar.todo.list.size() >= rd7.w1(this.K1).r4.P3.f()) {
            return false;
        }
        if (c4()) {
            return true;
        }
        u1d u1dVar = efcVar.todo;
        return u1dVar.others_can_complete && u1dVar.others_can_append;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:314|(3:315|316|317)|318|(1:320)(12:351|(1:353)|322|323|324|(1:326)(1:348)|327|328|(2:330|(3:332|(5:335|336|(1:341)|338|339)|340))(1:347)|346|(1:345)(5:335|336|(0)|338|339)|340)|321|322|323|324|(0)(0)|327|328|(0)(0)|346|(0)(0)|340) */
    /* JADX WARN: Can't wrap try/catch for region: R(49:198|(1:200)|201|(1:203)(1:485)|204|(1:206)(1:484)|207|(1:209)|(1:211)|(1:483)(1:216)|217|(1:482)(1:224)|225|(4:227|(1:(2:230|231))(1:456)|455|231)(2:457|(1:(5:460|(1:462)(1:468)|463|(1:465)(1:467)|466)(7:469|(1:471)(1:481)|472|(1:474)(1:480)|475|(1:477)(1:479)|478)))|232|(2:234|(1:236)(2:450|(1:452)(1:453)))(1:454)|237|(1:239)(2:446|(1:448)(30:449|241|(6:243|(1:423)(7:249|(1:251)(1:422)|252|(1:254)(1:421)|255|(1:257)(1:420)|258)|259|260|(2:262|(2:264|(2:266|(1:268))(1:269))(1:270))|271)(3:424|(2:426|427)(8:428|429|430|(1:441)(1:434)|435|(1:437)(1:440)|438|439)|385)|272|273|274|(1:278)|279|280|281|282|(1:284)(19:409|(1:411)|286|(1:288)|289|(1:291)|292|(3:294|(7:296|297|298|299|300|302|303)|309)|310|(6:312|(17:314|315|316|317|318|(1:320)(12:351|(1:353)|322|323|324|(1:326)(1:348)|327|328|(2:330|(3:332|(5:335|336|(1:341)|338|339)|340))(1:347)|346|(1:345)(5:335|336|(0)|338|339)|340)|321|322|323|324|(0)(0)|327|328|(0)(0)|346|(0)(0)|340)|356|357|(1:(1:360))(2:(1:394)|395)|361)(3:396|(5:398|(1:400)(1:407)|401|(1:403)(1:406)|404)(1:408)|405)|362|(1:364)(2:386|(3:388|(1:390)(1:392)|391))|365|(1:369)|370|(5:374|(1:376)(4:380|(1:382)|378|379)|377|378|379)|383|384|385)|285|286|(0)|289|(0)|292|(0)|310|(0)(0)|362|(0)(0)|365|(2:367|369)|370|(6:372|374|(0)(0)|377|378|379)|383|384|385))|240|241|(0)(0)|272|273|274|(2:276|278)|279|280|281|282|(0)(0)|285|286|(0)|289|(0)|292|(0)|310|(0)(0)|362|(0)(0)|365|(0)|370|(0)|383|384|385|196) */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01fa, code lost:
    
        if (r6.contains(fcf.I(r34)) != false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x06fe, code lost:
    
        r2 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x065e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x065f, code lost:
    
        xc4.g(r0, true);
        r0 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x0649, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x064a, code lost:
    
        if (r3 == 0) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x064c, code lost:
    
        r34.y2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x0650, code lost:
    
        xc4.g(r0, true);
        r8 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x013a, code lost:
    
        if (r9.length <= 0) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x034a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0747 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0753 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0753 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x03c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o0(w8d w8dVar) {
        boolean z;
        int M;
        boolean z2;
        float f;
        CharSequence charSequence;
        int i;
        int M2;
        boolean z4;
        boolean z5;
        int ceil;
        ArrayList arrayList;
        StaticLayout staticLayout;
        int i2;
        int i3;
        int i4;
        boolean z6;
        boolean z7;
        TextPaint textPaint;
        int i5;
        int c;
        ArrayList arrayList2;
        CharSequence charSequence2;
        TextPaint textPaint2;
        boolean z8;
        int lineCount;
        int c2;
        int ceil2;
        int i6;
        int ceil3;
        int i7;
        int i8;
        int max;
        int c3;
        float f2;
        int c4;
        float f3;
        TextPaint textPaint3;
        float f4;
        boolean z9;
        int i9;
        int i10;
        float lineLeft;
        boolean z10;
        CharSequence charSequence3;
        View view;
        int i11 = this.D;
        if (i11 == 36) {
            int q1 = q1();
            al9 al9Var = this.z2;
            if (al9Var == null || (this.k != null && al9Var.K(H0(), q1))) {
                al9 al9Var2 = this.z2;
                this.z2 = new al9(this, q1, al9Var2);
                if (al9Var2 == null || (view = al9Var2.Q) == null) {
                    return;
                }
                al9Var2.f(view);
                return;
            }
            return;
        }
        if ((i11 != 0 && i11 != 19 && i11 != 24) || this.k.peer_id == null) {
            return;
        }
        if (TextUtils.isEmpty(this.v) && !this.Z1) {
            return;
        }
        j();
        a9c a9cVar = this.k;
        boolean z11 = false;
        boolean z12 = a9cVar != null && a9cVar.noforwards;
        int i12 = this.K1;
        if (!z12) {
            z12 = rd7.w1(i12).I2(E0(a9cVar));
        }
        this.C2 = new ArrayList();
        this.w2 = 0;
        CharSequence charSequence4 = this.v;
        this.D2 = (charSequence4 instanceof Spanned) && ((uj2[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), uj2.class)).length > 0;
        CharSequence charSequence5 = this.v;
        this.H2 = (charSequence5 instanceof Spanned) && ((c39[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), c39.class)).length > 0;
        this.I2 = false;
        this.J2 = false;
        CharSequence a = zo4.a(this.v, true);
        this.v = a;
        if (a instanceof Spanned) {
            Spanned spanned = (Spanned) a;
            d39[] d39VarArr = (d39[]) spanned.getSpans(0, spanned.length(), d39.class);
            for (d39 d39Var : d39VarArr) {
                d39Var.b = false;
            }
            this.I2 = d39VarArr.length == 1 && spanned.getSpanStart(d39VarArr[0]) == 0 && spanned.getSpanEnd(d39VarArr[0]) == spanned.length();
            uj2[] uj2VarArr = (uj2[]) spanned.getSpans(0, spanned.length(), uj2.class);
            this.J2 = uj2VarArr.length == 1 && spanned.getSpanStart(uj2VarArr[0]) == 0 && spanned.getSpanEnd(uj2VarArr[0]) == spanned.length();
        }
        if (this.Z1) {
            CharSequence charSequence6 = this.v;
            if ((charSequence6 instanceof Spannable) && (r9 = (gr0[]) ((Spannable) charSequence6).getSpans(0, charSequence6.length(), gr0.class)) != null) {
                charSequence3 = charSequence6;
            }
            SpannableStringBuilder spannableStringBuilder = charSequence6 instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence6 : new SpannableStringBuilder(charSequence6);
            xef xefVar = new xef(true);
            xefVar.b(-1);
            xefVar.d();
            gr0 gr0Var = new gr0(1, xefVar);
            gr0Var.a(eve.Pc);
            gr0Var.n = -pm.M(10.0f);
            spannableStringBuilder.append((CharSequence) " _");
            spannableStringBuilder.setSpan(gr0Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            charSequence3 = spannableStringBuilder;
            this.v = charSequence3;
        }
        if (l2() >= 0 && !(this.v instanceof Spannable)) {
            this.v = new SpannableStringBuilder(this.v);
        }
        CharSequence charSequence7 = this.v;
        int l2 = l2();
        int i13 = hhf.b;
        if (charSequence7 instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence7;
            for (hhf hhfVar : (hhf[]) spannable.getSpans(0, spannable.length(), hhf.class)) {
                spannable.removeSpan(hhfVar);
            }
            if (l2 >= 0 && l2 < spannable.length()) {
                spannable.setSpan(new hhf(), l2, spannable.length(), 33);
            }
        }
        int q12 = q1();
        boolean z13 = yda.B0 && !c4();
        try {
            if (l2() < 0) {
                if (this.M2) {
                    HashSet hashSet = rd7.w1(i12).o4.O;
                    if (!hashSet.isEmpty()) {
                    }
                }
                z = false;
                if (this.I2) {
                    if (this.J2) {
                        M = pm.M(15.0f);
                    }
                    int i14 = q12;
                    TextPaint textPaint4 = s1(this.k) instanceof oec ? eve.r2 : eve.i2;
                    CharSequence charSequence8 = this.v;
                    byte b = 4;
                    StaticLayout v5 = v5(charSequence8, textPaint4, i14, 1.0f, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0, Layout.Alignment.ALIGN_NORMAL, z);
                    if (this.k2) {
                        int i15 = this.D != 0 ? L2() ? 7 : 12 : 22;
                        if (n5()) {
                            i15 -= 8;
                        }
                        if (v5.getLineCount() > i15) {
                            String M0 = md6.M0(2131745902, null);
                            f = 0.0f;
                            boolean z14 = true;
                            z2 = z12;
                            int ceil4 = (int) Math.ceil(textPaint4.measureText("… ".concat(M0)) + pm.M(1.0f));
                            int i16 = 0;
                            float f5 = 0.0f;
                            while (true) {
                                z10 = z14;
                                if (i16 >= i15) {
                                    break;
                                }
                                f5 = Math.max(f5, v5.getLineRight(i16));
                                i16++;
                                z14 = z10;
                            }
                            int i17 = i15 - 1;
                            int lineStart = v5.getLineStart(i17);
                            int lineEnd = v5.getLineEnd(i17) - 1;
                            while (lineEnd >= lineStart && v5.getPrimaryHorizontal(lineEnd) >= f5 - ceil4) {
                                lineEnd--;
                            }
                            while (lineEnd >= lineStart && !Character.isWhitespace(charSequence8.charAt(lineEnd))) {
                                lineEnd--;
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(charSequence8.subSequence(0, lineEnd)).append((CharSequence) "… ").append((CharSequence) M0);
                            append.setSpan(new yk2(b), append.length() - M0.length(), append.length(), 33);
                            try {
                                v5 = v5(append, textPaint4, i14, 1.0f, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0 ? z10 : false, Layout.Alignment.ALIGN_NORMAL, z);
                                charSequence = append;
                                if (!this.I2) {
                                    M2 = pm.M(32.0f);
                                } else {
                                    if (!this.J2) {
                                        i = i14;
                                        int lineCount2 = v5.getLineCount();
                                        int i18 = this.R1;
                                        int i19 = i18 >= 50 ? 5 : 10;
                                        z4 = Build.VERSION.SDK_INT < 24 && i18 < 50;
                                        if (z4) {
                                            z5 = z13;
                                            ceil = 1;
                                        } else {
                                            z5 = z13;
                                            ceil = (int) Math.ceil(lineCount2 / i19);
                                        }
                                        arrayList = new ArrayList();
                                        if (!(charSequence instanceof Spanned) && (this.H2 || this.D2)) {
                                            S((Spanned) charSequence, arrayList);
                                        } else {
                                            if (!z4 || ceil == 1) {
                                                staticLayout = v5;
                                                z11 = false;
                                                arrayList.add(new m57(0, staticLayout.getText().length()));
                                                int size = arrayList.size();
                                                this.F2 = z11;
                                                this.G2 = z11;
                                                this.K2 = z11;
                                                this.I2 = z11;
                                                this.J2 = z11;
                                                i4 = 0;
                                                CharSequence charSequence9 = charSequence;
                                                while (i4 < arrayList.size()) {
                                                    k57 k57Var = new k57();
                                                    m57 m57Var = (m57) arrayList.get(i4);
                                                    boolean z15 = m57Var.d;
                                                    int i20 = m57Var.a;
                                                    int i21 = m57Var.b;
                                                    String str = m57Var.f;
                                                    k57Var.L = z15;
                                                    k57Var.M = m57Var.c;
                                                    boolean z16 = m57Var.e;
                                                    k57Var.N = z16;
                                                    if (z16) {
                                                        k57Var.I = this;
                                                    }
                                                    k57Var.c = i4;
                                                    k57Var.a = i4 == 0;
                                                    boolean z17 = i4 == arrayList.size() - 1;
                                                    k57Var.b = z17;
                                                    boolean z18 = k57Var.a;
                                                    if (z18) {
                                                        this.F2 = k57Var.L;
                                                    }
                                                    if (z17) {
                                                        this.K2 = k57Var.M;
                                                        this.G2 = k57Var.L;
                                                    }
                                                    this.I2 = z18 && z17 && k57Var.M;
                                                    this.J2 = z18 && z17 && !k57Var.M && k57Var.L;
                                                    float f6 = 8.0f;
                                                    if (k57Var.M) {
                                                        if (!z18) {
                                                            f6 = 6.0f;
                                                        } else if (z17) {
                                                            int M3 = pm.M(6.0f);
                                                            k57Var.h = M3;
                                                            k57Var.f = M3;
                                                            z7 = z2;
                                                        }
                                                        k57Var.f = pm.M(f6);
                                                        k57Var.h = pm.M(7.0f);
                                                        z7 = z2;
                                                    } else {
                                                        z7 = z2;
                                                        if (k57Var.L) {
                                                            if (z5) {
                                                                k57Var.r(str, z7);
                                                                k57Var.f = k57Var.i() + (k57Var.a ? 0 : pm.M(8.0f));
                                                                k57Var.h = pm.M(12.0f) + (k57Var.b ? 0 : pm.M(8.0f));
                                                            } else {
                                                                k57Var.q(i21 - i20, str, z7);
                                                                k57Var.f = pm.M(4.0f) + k57Var.Q + (k57Var.a ? 0 : pm.M(5.0f));
                                                                k57Var.h = pm.M(4.0f) + (k57Var.b ? 0 : pm.M(7.0f)) + (k57Var.R ? pm.M(38.0f) : 0);
                                                            }
                                                        }
                                                    }
                                                    if (k57Var.L) {
                                                        int i22 = i21 - i20;
                                                        textPaint = i22 > 220 ? eve.l2 : i22 > 80 ? eve.k2 : eve.j2;
                                                    } else {
                                                        textPaint = textPaint4;
                                                    }
                                                    CharSequence subSequence = charSequence9.subSequence(i20, i21);
                                                    if (k57Var.M) {
                                                        c = pm.M(24.0f);
                                                    } else if (k57Var.L) {
                                                        c = k57Var.c();
                                                    } else {
                                                        i5 = i;
                                                        int i23 = i5;
                                                        if (size != 1) {
                                                            if (k57Var.L && !k57Var.M && (staticLayout.getText() instanceof Spannable)) {
                                                                SpannableString b2 = !TextUtils.isEmpty(str) ? xj2.b(subSequence.toString(), str) : new SpannableString(subSequence.toString());
                                                                k57Var.s = i23;
                                                                staticLayout = w5(b2, textPaint, i23, this.R1 >= 4 ? -1.0f : f, this.P1 > 0);
                                                                i14 = i23;
                                                            } else {
                                                                k57Var.s = i14;
                                                            }
                                                            StaticLayout staticLayout2 = staticLayout;
                                                            k57Var.e = staticLayout2;
                                                            k57Var.n = 0;
                                                            k57Var.r = staticLayout2.getText().length();
                                                            k57Var.w = staticLayout2.getHeight();
                                                            k57Var.J = (int) Math.min(textPaint4.getTextSize() * 1.4f * 3.0f, k57Var.w);
                                                            int i24 = this.P1;
                                                            if (i24 != 0) {
                                                                if (i24 == 1) {
                                                                    k57Var.f -= pm.M(5.3f);
                                                                } else if (i24 == 2) {
                                                                    k57Var.f -= pm.M(4.5f);
                                                                } else if (i24 == 3) {
                                                                    k57Var.f -= pm.M(4.2f);
                                                                }
                                                            }
                                                            staticLayout = staticLayout2;
                                                        } else {
                                                            if (i21 < i20) {
                                                                z2 = z7;
                                                                arrayList2 = arrayList;
                                                                charSequence2 = charSequence9;
                                                                textPaint2 = textPaint4;
                                                                z8 = z5;
                                                            } else {
                                                                k57Var.n = i20;
                                                                k57Var.r = i21;
                                                                try {
                                                                    SpannableString valueOf = (!k57Var.L || k57Var.M) ? SpannableString.valueOf(subSequence) : xj2.b(subSequence.toString(), str);
                                                                    k57Var.s = i23;
                                                                    StaticLayout w5 = w5(valueOf, textPaint, i23, this.R1 >= 4 ? -1.0f : f, false);
                                                                    k57Var.e = w5;
                                                                    k57Var.w = w5.getHeight();
                                                                    k57Var.J = (int) Math.min(textPaint4.getTextSize() * 1.4f * 3.0f, k57Var.w);
                                                                } catch (Exception e) {
                                                                    z2 = z7;
                                                                    arrayList2 = arrayList;
                                                                    charSequence2 = charSequence9;
                                                                    textPaint2 = textPaint4;
                                                                    z8 = z5;
                                                                    xc4.g(e, true);
                                                                }
                                                            }
                                                            i4++;
                                                            charSequence9 = charSequence2;
                                                            arrayList = arrayList2;
                                                            textPaint4 = textPaint2;
                                                            z5 = z8;
                                                        }
                                                        this.C2.add(k57Var);
                                                        lineCount = k57Var.e.getLineCount();
                                                        lineLeft = k57Var.e.getLineLeft(lineCount - 1);
                                                        if (i4 == 0 && lineLeft >= f) {
                                                            this.y2 = lineLeft;
                                                        }
                                                        float f7 = lineLeft;
                                                        float f8 = k57Var.e.getLineWidth(lineCount - 1);
                                                        if (k57Var.M) {
                                                            if (k57Var.L) {
                                                                c2 = k57Var.c();
                                                            }
                                                            ceil2 = (int) Math.ceil(f8);
                                                            if (ceil2 > i + 80) {
                                                                ceil2 = i;
                                                            }
                                                            i6 = size - 1;
                                                            if (i4 == i6) {
                                                                this.v2 = ceil2;
                                                            }
                                                            float f9 = ceil2;
                                                            z2 = z7;
                                                            arrayList2 = arrayList;
                                                            charSequence2 = charSequence9;
                                                            ceil3 = (int) Math.ceil(Math.max(0.0f, f7) + f9);
                                                            if (k57Var.M) {
                                                                k57Var.H = 0.0f;
                                                                int i25 = 0;
                                                                while (i25 < lineCount) {
                                                                    try {
                                                                        i10 = ceil2;
                                                                        try {
                                                                            k57Var.H = Math.max(k57Var.H, k57Var.e.getLineRight(i25));
                                                                        } catch (Exception unused) {
                                                                            k57Var.H = this.w2;
                                                                            i25++;
                                                                            ceil2 = i10;
                                                                        }
                                                                    } catch (Exception unused2) {
                                                                        i10 = ceil2;
                                                                    }
                                                                    i25++;
                                                                    ceil2 = i10;
                                                                }
                                                            }
                                                            int i26 = ceil2;
                                                            if (lineCount > 1) {
                                                                int i27 = ceil3;
                                                                int i28 = i26;
                                                                int i29 = 0;
                                                                float f10 = 0.0f;
                                                                float f11 = 0.0f;
                                                                boolean z19 = false;
                                                                while (i29 < lineCount) {
                                                                    int i30 = lineCount;
                                                                    try {
                                                                        f2 = k57Var.e.getLineWidth(i29);
                                                                    } catch (Exception unused3) {
                                                                        f2 = 0.0f;
                                                                    }
                                                                    if (k57Var.M) {
                                                                        c4 = pm.M(32.0f);
                                                                    } else {
                                                                        if (k57Var.L) {
                                                                            c4 = k57Var.c();
                                                                        }
                                                                        float f12 = k57Var.e.getLineLeft(i29);
                                                                        float f13 = f12;
                                                                        if (f2 <= i + 20) {
                                                                            f3 = i;
                                                                            textPaint3 = textPaint4;
                                                                            f4 = 0.0f;
                                                                        } else {
                                                                            f3 = f2;
                                                                            textPaint3 = textPaint4;
                                                                            f4 = f13;
                                                                        }
                                                                        int i31 = i14;
                                                                        if (f4 > 0.0f) {
                                                                            z9 = z5;
                                                                            if (k57Var.e.getParagraphDirection(i29) != -1) {
                                                                                k57Var.x = (byte) (k57Var.x | 2);
                                                                                i9 = 1;
                                                                                if (z19 && f4 == 0.0f) {
                                                                                    try {
                                                                                        if (k57Var.e.getParagraphDirection(i29) != i9) {
                                                                                        }
                                                                                    } catch (Exception unused4) {
                                                                                    }
                                                                                    z19 = true;
                                                                                }
                                                                                f11 = Math.max(f11, f3);
                                                                                float f14 = f4 + f3;
                                                                                f10 = Math.max(f10, f14);
                                                                                i28 = Math.max(i28, (int) Math.ceil(f3));
                                                                                i27 = Math.max(i27, (int) Math.ceil(f14));
                                                                                i29++;
                                                                                lineCount = i30;
                                                                                textPaint4 = textPaint3;
                                                                                i14 = i31;
                                                                                z5 = z9;
                                                                            }
                                                                        } else {
                                                                            z9 = z5;
                                                                        }
                                                                        this.y2 = Math.min(this.y2, f4);
                                                                        i9 = 1;
                                                                        k57Var.x = (byte) (k57Var.x | 1);
                                                                        this.x2 = true;
                                                                        if (z19) {
                                                                            if (k57Var.e.getParagraphDirection(i29) != i9) {
                                                                            }
                                                                            z19 = true;
                                                                        }
                                                                        f11 = Math.max(f11, f3);
                                                                        float f142 = f4 + f3;
                                                                        f10 = Math.max(f10, f142);
                                                                        i28 = Math.max(i28, (int) Math.ceil(f3));
                                                                        i27 = Math.max(i27, (int) Math.ceil(f142));
                                                                        i29++;
                                                                        lineCount = i30;
                                                                        textPaint4 = textPaint3;
                                                                        i14 = i31;
                                                                        z5 = z9;
                                                                    }
                                                                    f2 += c4;
                                                                    float f122 = k57Var.e.getLineLeft(i29);
                                                                    float f132 = f122;
                                                                    if (f2 <= i + 20) {
                                                                    }
                                                                    int i312 = i14;
                                                                    if (f4 > 0.0f) {
                                                                    }
                                                                    this.y2 = Math.min(this.y2, f4);
                                                                    i9 = 1;
                                                                    k57Var.x = (byte) (k57Var.x | 1);
                                                                    this.x2 = true;
                                                                    if (z19) {
                                                                    }
                                                                    f11 = Math.max(f11, f3);
                                                                    float f1422 = f4 + f3;
                                                                    f10 = Math.max(f10, f1422);
                                                                    i28 = Math.max(i28, (int) Math.ceil(f3));
                                                                    i27 = Math.max(i27, (int) Math.ceil(f1422));
                                                                    i29++;
                                                                    lineCount = i30;
                                                                    textPaint4 = textPaint3;
                                                                    i14 = i312;
                                                                    z5 = z9;
                                                                }
                                                                textPaint2 = textPaint4;
                                                                i7 = i14;
                                                                z8 = z5;
                                                                if (!z19) {
                                                                    if (i4 == i6) {
                                                                        this.v2 = i28;
                                                                    }
                                                                    f10 = f11;
                                                                } else if (i4 == i6) {
                                                                    this.v2 = ceil3;
                                                                }
                                                                max = Math.max(this.w2, (int) Math.ceil(f10));
                                                                this.w2 = max;
                                                                ceil3 = i27;
                                                                f = 0.0f;
                                                            } else {
                                                                textPaint2 = textPaint4;
                                                                i7 = i14;
                                                                z8 = z5;
                                                                f = 0.0f;
                                                                if (f7 > 0.0f) {
                                                                    float min = Math.min(this.y2, f7);
                                                                    this.y2 = min;
                                                                    i8 = min == 0.0f ? (int) (f9 + f7) : i26;
                                                                    this.x2 = size != 1;
                                                                    k57Var.x = (byte) (k57Var.x | 1);
                                                                } else {
                                                                    k57Var.x = (byte) (k57Var.x | 2);
                                                                    i8 = i26;
                                                                }
                                                                max = Math.max(this.w2, Math.min(i, i8));
                                                                this.w2 = max;
                                                            }
                                                            if (k57Var.Y) {
                                                                max = Math.max(max, i);
                                                                this.w2 = max;
                                                            } else {
                                                                tre treVar = k57Var.P;
                                                                if (treVar != null) {
                                                                    max = (int) Math.max(max, Math.min(treVar.c + pm.M(15.0f), k57Var.e == null ? f : r9.getWidth()));
                                                                    this.w2 = max;
                                                                }
                                                            }
                                                            if (!k57Var.Y && k57Var.R) {
                                                                this.w2 = Math.max(max, Math.min(i, k57Var.k()));
                                                            }
                                                            k57Var.y.clear();
                                                            if (!this.N0 && !this.L2) {
                                                                if (k57Var.M) {
                                                                    if (k57Var.L) {
                                                                        c3 = k57Var.c();
                                                                    }
                                                                    wna.b(null, k57Var.e, -1, ceil3, null, k57Var.y);
                                                                } else {
                                                                    c3 = pm.M(32.0f);
                                                                }
                                                                ceil3 -= c3;
                                                                wna.b(null, k57Var.e, -1, ceil3, null, k57Var.y);
                                                            }
                                                            i14 = i7;
                                                            i4++;
                                                            charSequence9 = charSequence2;
                                                            arrayList = arrayList2;
                                                            textPaint4 = textPaint2;
                                                            z5 = z8;
                                                        } else {
                                                            c2 = pm.M(32.0f);
                                                        }
                                                        f8 += c2;
                                                        ceil2 = (int) Math.ceil(f8);
                                                        if (ceil2 > i + 80) {
                                                        }
                                                        i6 = size - 1;
                                                        if (i4 == i6) {
                                                        }
                                                        float f92 = ceil2;
                                                        z2 = z7;
                                                        arrayList2 = arrayList;
                                                        charSequence2 = charSequence9;
                                                        ceil3 = (int) Math.ceil(Math.max(0.0f, f7) + f92);
                                                        if (k57Var.M) {
                                                        }
                                                        int i262 = ceil2;
                                                        if (lineCount > 1) {
                                                        }
                                                        if (k57Var.Y) {
                                                        }
                                                        if (!k57Var.Y) {
                                                            this.w2 = Math.max(max, Math.min(i, k57Var.k()));
                                                        }
                                                        k57Var.y.clear();
                                                        if (!this.N0) {
                                                            if (k57Var.M) {
                                                            }
                                                            ceil3 -= c3;
                                                            wna.b(null, k57Var.e, -1, ceil3, null, k57Var.y);
                                                        }
                                                        i14 = i7;
                                                        i4++;
                                                        charSequence9 = charSequence2;
                                                        arrayList = arrayList2;
                                                        textPaint4 = textPaint2;
                                                        z5 = z8;
                                                    }
                                                    i5 = i - c;
                                                    int i232 = i5;
                                                    if (size != 1) {
                                                    }
                                                    this.C2.add(k57Var);
                                                    lineCount = k57Var.e.getLineCount();
                                                    lineLeft = k57Var.e.getLineLeft(lineCount - 1);
                                                    if (i4 == 0) {
                                                        this.y2 = lineLeft;
                                                    }
                                                    float f72 = lineLeft;
                                                    float f82 = k57Var.e.getLineWidth(lineCount - 1);
                                                    if (k57Var.M) {
                                                    }
                                                    f82 += c2;
                                                    ceil2 = (int) Math.ceil(f82);
                                                    if (ceil2 > i + 80) {
                                                    }
                                                    i6 = size - 1;
                                                    if (i4 == i6) {
                                                    }
                                                    float f922 = ceil2;
                                                    z2 = z7;
                                                    arrayList2 = arrayList;
                                                    charSequence2 = charSequence9;
                                                    ceil3 = (int) Math.ceil(Math.max(0.0f, f72) + f922);
                                                    if (k57Var.M) {
                                                    }
                                                    int i2622 = ceil2;
                                                    if (lineCount > 1) {
                                                    }
                                                    if (k57Var.Y) {
                                                    }
                                                    if (!k57Var.Y) {
                                                    }
                                                    k57Var.y.clear();
                                                    if (!this.N0) {
                                                    }
                                                    i14 = i7;
                                                    i4++;
                                                    charSequence9 = charSequence2;
                                                    arrayList = arrayList2;
                                                    textPaint4 = textPaint2;
                                                    z5 = z8;
                                                }
                                                if (this.D2) {
                                                    if (this.w2 > this.T1 - pm.M(80 + ((!B5() || c4() || this.k.isThreadMessage) ? 0 : 52))) {
                                                        z6 = true;
                                                        this.E2 = z6;
                                                        return;
                                                    }
                                                }
                                                z6 = false;
                                                this.E2 = z6;
                                                return;
                                            }
                                            int i32 = 0;
                                            int i33 = 0;
                                            while (i32 < ceil) {
                                                int min2 = z4 ? lineCount2 : Math.min(i19, lineCount2 - i33);
                                                int lineStart2 = v5.getLineStart(i33);
                                                int i34 = min2 + i33;
                                                int i35 = i32;
                                                int lineEnd2 = v5.getLineEnd(i34 - 1);
                                                StaticLayout staticLayout3 = v5;
                                                int i36 = lineEnd2 - 1;
                                                if (i36 >= 0) {
                                                    i2 = lineEnd2;
                                                    if (i36 < staticLayout3.getText().length() && staticLayout3.getText().charAt(i36) == '\n') {
                                                        i3 = i2 - 1;
                                                        if (i3 < lineStart2) {
                                                            arrayList.add(new m57(lineStart2, i3));
                                                            i33 = i34;
                                                        }
                                                        i32 = i35 + 1;
                                                        v5 = staticLayout3;
                                                        z11 = false;
                                                    }
                                                } else {
                                                    i2 = lineEnd2;
                                                }
                                                i3 = i2;
                                                if (i3 < lineStart2) {
                                                }
                                                i32 = i35 + 1;
                                                v5 = staticLayout3;
                                                z11 = false;
                                            }
                                        }
                                        staticLayout = v5;
                                        int size2 = arrayList.size();
                                        this.F2 = z11;
                                        this.G2 = z11;
                                        this.K2 = z11;
                                        this.I2 = z11;
                                        this.J2 = z11;
                                        i4 = 0;
                                        CharSequence charSequence92 = charSequence;
                                        while (i4 < arrayList.size()) {
                                        }
                                        if (this.D2) {
                                        }
                                        z6 = false;
                                        this.E2 = z6;
                                        return;
                                    }
                                    M2 = pm.M(15.0f);
                                }
                                i = M2 + i14;
                                int lineCount22 = v5.getLineCount();
                                int i182 = this.R1;
                                if (i182 >= 50) {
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
                                z11 = false;
                                arrayList.add(new m57(0, staticLayout.getText().length()));
                                int size22 = arrayList.size();
                                this.F2 = z11;
                                this.G2 = z11;
                                this.K2 = z11;
                                this.I2 = z11;
                                this.J2 = z11;
                                i4 = 0;
                                CharSequence charSequence922 = charSequence;
                                while (i4 < arrayList.size()) {
                                }
                                if (this.D2) {
                                }
                                z6 = false;
                                this.E2 = z6;
                                return;
                            } catch (Exception e2) {
                                xc4.g(e2, z10);
                                return;
                            }
                        }
                    }
                    z2 = z12;
                    f = 0.0f;
                    charSequence = charSequence8;
                    if (!this.I2) {
                    }
                    i = M2 + i14;
                    int lineCount222 = v5.getLineCount();
                    int i1822 = this.R1;
                    if (i1822 >= 50) {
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
                    z11 = false;
                    arrayList.add(new m57(0, staticLayout.getText().length()));
                    int size222 = arrayList.size();
                    this.F2 = z11;
                    this.G2 = z11;
                    this.K2 = z11;
                    this.I2 = z11;
                    this.J2 = z11;
                    i4 = 0;
                    CharSequence charSequence9222 = charSequence;
                    while (i4 < arrayList.size()) {
                    }
                    if (this.D2) {
                    }
                    z6 = false;
                    this.E2 = z6;
                    return;
                }
                M = pm.M(32.0f);
                q12 -= M;
                int i142 = q12;
                TextPaint textPaint42 = s1(this.k) instanceof oec ? eve.r2 : eve.i2;
                CharSequence charSequence82 = this.v;
                byte b3 = 4;
                StaticLayout v52 = v5(charSequence82, textPaint42, i142, 1.0f, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0, Layout.Alignment.ALIGN_NORMAL, z);
                if (this.k2) {
                }
                z2 = z12;
                f = 0.0f;
                charSequence = charSequence82;
                if (!this.I2) {
                }
                i = M2 + i142;
                int lineCount2222 = v52.getLineCount();
                int i18222 = this.R1;
                if (i18222 >= 50) {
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
                z11 = false;
                arrayList.add(new m57(0, staticLayout.getText().length()));
                int size2222 = arrayList.size();
                this.F2 = z11;
                this.G2 = z11;
                this.K2 = z11;
                this.I2 = z11;
                this.J2 = z11;
                i4 = 0;
                CharSequence charSequence92222 = charSequence;
                while (i4 < arrayList.size()) {
                }
                if (this.D2) {
                }
                z6 = false;
                this.E2 = z6;
                return;
            }
            byte b32 = 4;
            StaticLayout v522 = v5(charSequence82, textPaint42, i142, 1.0f, this.R1 >= 4 ? -1.0f : 0.0f, this.P1 > 0, Layout.Alignment.ALIGN_NORMAL, z);
            if (this.k2) {
            }
            z2 = z12;
            f = 0.0f;
            charSequence = charSequence82;
            if (!this.I2) {
            }
            i = M2 + i142;
            int lineCount22222 = v522.getLineCount();
            int i182222 = this.R1;
            if (i182222 >= 50) {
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
            z11 = false;
            arrayList.add(new m57(0, staticLayout.getText().length()));
            int size22222 = arrayList.size();
            this.F2 = z11;
            this.G2 = z11;
            this.K2 = z11;
            this.I2 = z11;
            this.J2 = z11;
            i4 = 0;
            CharSequence charSequence922222 = charSequence;
            while (i4 < arrayList.size()) {
            }
            if (this.D2) {
            }
            z6 = false;
            this.E2 = z6;
            return;
        } catch (Exception e3) {
            xc4.g(e3, true);
            return;
        }
        z = true;
        if (this.I2) {
        }
        q12 -= M;
        int i1422 = q12;
        TextPaint textPaint422 = s1(this.k) instanceof oec ? eve.r2 : eve.i2;
        CharSequence charSequence822 = this.v;
    }

    public final boolean o3() {
        fec fecVar;
        xcd xcdVar;
        fec fecVar2;
        Boolean bool = this.X2;
        a9c a9cVar = this.k;
        boolean z = false;
        if (bool != null) {
            return (a9cVar == null || (fecVar2 = a9cVar.media) == null || fecVar2.webpage == null || !bool.booleanValue()) ? false : true;
        }
        if (a9cVar != null && (fecVar = a9cVar.media) != null && (xcdVar = fecVar.webpage) != null && !TextUtils.isEmpty(i7g.e(xcdVar.url))) {
            z = true;
        }
        this.X2 = Boolean.valueOf(z);
        return z;
    }

    public final boolean o5() {
        return (!(s1(this.k) instanceof ifc) || s1(this.k).webpage.document == null || F3(s1(this.k).webpage.document, false)) ? false : true;
    }

    public final void o6() {
        boolean z = !this.i1;
        SharedPreferences.Editor edit = rd7.w1(this.K1).d4.edit();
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
        ddd dddVar;
        i0d i0dVar;
        if (this.y != null) {
            return;
        }
        xcd xcdVar = this.k3;
        if (xcdVar == null) {
            xcdVar = s1(this.k) instanceof ifc ? ((ifc) s1(this.k)).webpage : null;
        }
        if (xcdVar != null) {
            for (int i2 = 0; i2 < xcdVar.attributes.size(); i2++) {
                ycd ycdVar = xcdVar.attributes.get(i2);
                if ((ycdVar instanceof ddd) && (i0dVar = (dddVar = (ddd) ycdVar).storyItem) != null && i0dVar.caption != null) {
                    this.y = new SpannableStringBuilder(dddVar.storyItem.caption);
                    this.B1 = dddVar.storyItem.entities;
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (this.y == null) {
            if ((s1(this.k) instanceof ifc) && (s1(this.k).webpage instanceof hdd) && s1(this.k).webpage.description != null) {
                this.y = Spannable.Factory.getInstance().newSpannable(s1(this.k).webpage.description);
                String str = s1(this.k).webpage.site_name;
                if (str != null) {
                    str = str.toLowerCase();
                }
                i = "instagram".equals(str) ? 1 : "twitter".equals(str) ? 2 : 0;
                if (TextUtils.isEmpty(this.y)) {
                    if (N(this.y)) {
                        try {
                            pm.c((Spannable) this.y, 1, false, true);
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                    }
                    CharSequence m = lw3.m(this.y, eve.i2.getFontMetricsInt(), false, null, 0);
                    this.y = m;
                    ArrayList arrayList = this.B1;
                    if (arrayList != null) {
                        b(m, arrayList, b4(), z, false, !z, 0);
                        Q5(this.y, this.B1, eve.i2.getFontMetricsInt(), false);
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
            if ((s1(this.k) instanceof oec) && s1(this.k).game.description != null) {
                this.y = Spannable.Factory.getInstance().newSpannable(s1(this.k).game.description);
            } else if ((s1(this.k) instanceof wec) && s1(this.k).description != null) {
                this.y = Spannable.Factory.getInstance().newSpannable(s1(this.k).description);
            }
        }
        i = 0;
        if (TextUtils.isEmpty(this.y)) {
        }
    }

    public final int p1() {
        al9 al9Var = this.z2;
        if (al9Var == null) {
            return this.v2;
        }
        ArrayList arrayList = al9Var.h;
        ArrayList arrayList2 = al9Var.g;
        if (arrayList2.isEmpty() || al9Var.d || al9Var.H()) {
            return al9Var.C;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((tj9) obj).b >= arrayList2.size() - 1) {
                    return al9Var.C;
                }
            }
        }
        wj9 wj9Var = (wj9) b50.g(1, arrayList2);
        return wj9Var.w() ? al9Var.C : wj9Var.K();
    }

    public final xad p2() {
        psb V1;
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
        fec s1 = s1(this.k);
        if (s1 instanceof bfc) {
            return ((bfc) s1).poll.quiz;
        }
        return false;
    }

    public final boolean p5() {
        a9c a9cVar = this.k;
        return q3(a9cVar) && a9cVar.ephemeralAnchorMsgId != 0;
    }

    public final boolean q() {
        fec s1 = s1(this.k);
        if ((s1 instanceof efc) && !z3(this.k)) {
            return c4() || ((efc) s1).todo.others_can_complete;
        }
        return false;
    }

    public final void q0(w8d w8dVar, boolean z) {
        String str;
        String a0;
        if (w8dVar == null) {
            w8dVar = rd7.w1(this.K1).b2(Long.valueOf(E0(this.k)));
        }
        String k = w8dVar != null ? hif.k(w8dVar, true) : "";
        try {
            if ("XTR".equals(this.k.action.currency)) {
                str = "XTR " + this.k.action.total_amount;
            } else {
                md6 D0 = md6.D0();
                b9c b9cVar = this.k.action;
                str = D0.p(b9cVar.total_amount, b9cVar.currency);
            }
        } catch (Exception e) {
            xc4.g(e, true);
            str = "<error>";
        }
        n57 n57Var = this.C;
        if (n57Var == null || !(r1(n57Var) instanceof wec)) {
            b9c b9cVar2 = this.k.action;
            int i = b9cVar2.subscription_until_date;
            if (i != 0) {
                long j = i;
                if (z) {
                    a0 = md6.a0(null, null, 2131746897, k, str, md6.x(j, false));
                    this.v = a0;
                } else {
                    a0 = md6.a0(null, null, 2131746891, str, k, md6.x(j, false));
                    this.v = a0;
                }
            } else if (!b9cVar2.recurring_init || z) {
                a0 = md6.a0(null, null, 2131746895, str, k);
                this.v = a0;
            } else {
                a0 = md6.a0(null, null, 2131746894, str, k);
                this.v = a0;
            }
        } else {
            b9c b9cVar3 = this.k.action;
            if (b9cVar3.subscription_until_date != 0) {
                n57 n57Var2 = this.C;
                if (z) {
                    a0 = md6.a0(null, null, 2131746896, k, str, r1(n57Var2).title, md6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                } else {
                    a0 = md6.a0(null, null, 2131746892, str, k, r1(n57Var2).title, md6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                }
            } else if (!b9cVar3.recurring_init || z) {
                a0 = md6.a0(null, null, 2131746898, str, k, r1(this.C).title);
                this.v = a0;
            } else {
                a0 = md6.a0(null, null, 2131746893, str, k, r1(this.C).title);
                this.v = a0;
            }
        }
        this.v = oxa.c1(a0);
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
        if (!pm.S1() || this.T == 0) {
            this.T1 = F1();
        } else {
            this.T1 = pm.M(530.0f);
        }
        this.U1 = pm.p;
        TextPaint textPaint = eve.i2;
        this.X1 = textPaint != null ? textPaint.getTextSize() : 0.0f;
        this.V1 = yda.B0;
        this.W1 = A0();
        boolean z = this.V1 && !c4();
        int M4 = this.Y2 ? pm.M(71.0f) : 0;
        if (this.D2 && !this.o2) {
            M = this.T1 - pm.M(60.0f);
            if (z) {
                M = tm6.B(24.0f, this.T1, M4) - A0();
                M3 = B0() << 1;
            } else if (this.Y2) {
                M3 = pm.M(64.0f);
            } else if (B5() && !c4() && !this.k.isThreadMessage) {
                M3 = pm.M(52.0f);
            }
            M -= M3;
        } else if ((s1(this.k) instanceof ifc) && s1(this.k).webpage != null && "telegram_background".equals(s1(this.k).webpage.type)) {
            try {
                parse = Uri.parse(s1(this.k).webpage.url);
                lastPathSegment = parse.getLastPathSegment();
            } catch (Exception unused) {
            }
            if (parse.getQueryParameter("bg_color") != null) {
                M = pm.M(220.0f);
            } else {
                if (lastPathSegment.length() == 6 || (lastPathSegment.length() == 13 && lastPathSegment.charAt(6) == '-')) {
                    M = pm.M(200.0f);
                }
                M = 0;
            }
        } else {
            if (s1(this.k) != null && s1(this.k).webpage != null && !s1(this.k).webpage.attributes.isEmpty()) {
                int size = s1(this.k).webpage.attributes.size();
                loop0: for (int i = 0; i < size; i++) {
                    ycd ycdVar = s1(this.k).webpage.attributes.get(i);
                    if (ycdVar instanceof fdd) {
                        fdd fddVar = (fdd) ycdVar;
                        ArrayList<dsb> arrayList = fddVar.documents;
                        int size2 = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size2) {
                                if ("application/x-tgtheme-android".equals(arrayList.get(i2).mime_type)) {
                                    break loop0;
                                }
                                i2++;
                            } else if (fddVar.settings != null) {
                            }
                        }
                        M = pm.M(200.0f);
                        break loop0;
                    }
                }
            }
            M = 0;
        }
        if (M == 0) {
            if (z) {
                int B = (tm6.B(24.0f, this.T1, M4) - A0()) - (B0() << 1);
                M = s1(this.k) instanceof oec ? B - pm.M(10.0f) : B;
            } else {
                boolean B5 = B5();
                int M5 = this.T1 - pm.M(this.D == 36 ? 40.0f : 80.0f);
                if (this.Y2) {
                    M2 = pm.M(this.D == 36 ? 75.0f : 64.0f);
                } else {
                    if (B5 && !c4() && !this.k.isThreadMessage) {
                        M2 = pm.M(52.0f);
                    }
                    if (E5() && (this.o2 || !c4())) {
                        M5 -= pm.M((this.o2 || !c4()) ? 14.0f : 40.0f);
                    }
                    M = !(s1(this.k) instanceof oec) ? M5 - pm.M(10.0f) : M5;
                }
                M5 -= M2;
                if (E5()) {
                    M5 -= pm.M((this.o2 || !c4()) ? 14.0f : 40.0f);
                }
                if (!(s1(this.k) instanceof oec)) {
                }
            }
        }
        int i3 = this.P1;
        if (i3 < 1) {
            return M;
        }
        int i4 = this.R1;
        if (i4 <= 100) {
            return i3 - i4 < (yda.o() < 2 ? 50 : 100) ? (N2() || z3(this.k)) ? Math.min(M, (int) (this.T1 * 0.65f)) : M : M;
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
        fec r1 = r1(this);
        int i = r1.video_timestamp;
        if (i != 0) {
            return i;
        }
        xcd xcdVar = r1.webpage;
        if (xcdVar != null && (str = xcdVar.url) != null) {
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
        r6(rd7.w1(i).d, rd7.w1(i).b, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [w8d] */
    /* JADX WARN: Type inference failed for: r10v1, types: [w8d] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    public final void r0(jlb jlbVar, w8d w8dVar) {
        boolean z;
        if (w8dVar == 0 && jlbVar == null) {
            boolean D3 = D3();
            int i = this.K1;
            w8dVar = w8dVar;
            if (D3) {
                w8dVar = rd7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
            }
            if (w8dVar == 0) {
                ylc ylcVar = this.k.peer_id;
                if (ylcVar instanceof qmc) {
                    jlbVar = rd7.w1(i).O0(Long.valueOf(this.k.peer_id.channel_id));
                } else if (ylcVar instanceof smc) {
                    jlbVar = rd7.w1(i).O0(Long.valueOf(this.k.peer_id.chat_id));
                }
            }
        }
        n57 n57Var = this.C;
        if (n57Var != null) {
            a9c a9cVar = n57Var.k;
            if (!(a9cVar instanceof mgc) && !(a9cVar.action instanceof vac)) {
                if (n57Var.W3()) {
                    String M0 = md6.M0(2131754587, null);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    this.v = T5(M0, "un1", jlbVar);
                    return;
                }
                if (Z4(this.C.k)) {
                    String M02 = md6.M0(2131754579, null);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    this.v = T5(M02, "un1", jlbVar);
                    return;
                }
                if (H3(this.C.k)) {
                    String M03 = md6.M0(2131754588, null);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    this.v = T5(M03, "un1", jlbVar);
                    return;
                }
                if (f5(this.C.k)) {
                    String M04 = md6.M0(2131754578, null);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    this.v = T5(M04, "un1", jlbVar);
                    return;
                }
                if (this.C.u4()) {
                    String M05 = md6.M0(2131754582, null);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    this.v = T5(M05, "un1", jlbVar);
                    return;
                }
                if ((this.C.G4() || this.C.V2()) && !this.C.S2()) {
                    String M06 = md6.M0(2131754581, null);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    this.v = T5(M06, "un1", jlbVar);
                    return;
                }
                if (r1(this.C) instanceof kec) {
                    String M07 = md6.M0(2131754592, null);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    this.v = T5(M07, "un1", jlbVar);
                    return;
                }
                if (r1(this.C) instanceof pec) {
                    String M08 = md6.M0(2131754590, null);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    this.v = T5(M08, "un1", jlbVar);
                    return;
                }
                if (r1(this.C) instanceof qec) {
                    String M09 = md6.M0(2131754589, null);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    this.v = T5(M09, "un1", jlbVar);
                    return;
                }
                if (r1(this.C) instanceof gec) {
                    String M010 = md6.M0(2131754593, null);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    this.v = T5(M010, "un1", jlbVar);
                    return;
                }
                boolean z2 = r1(this.C) instanceof bfc;
                n57 n57Var2 = this.C;
                if (z2) {
                    if (((bfc) r1(n57Var2)).poll.quiz) {
                        String M011 = md6.M0(2131754583, null);
                        if (w8dVar != 0) {
                            jlbVar = w8dVar;
                        }
                        this.v = T5(M011, "un1", jlbVar);
                        return;
                    }
                    String M012 = md6.M0(2131754584, null);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    this.v = T5(M012, "un1", jlbVar);
                    return;
                }
                if (r1(n57Var2) instanceof zec) {
                    String M013 = md6.M0(2131754585, null);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    this.v = T5(M013, "un1", jlbVar);
                    return;
                }
                boolean z4 = r1(this.C) instanceof yec;
                n57 n57Var3 = this.C;
                if (z4) {
                    this.v = md6.G((int) ((yec) r1(n57Var3)).stars_amount, "NotificationPinnedPaidMedia", jlbVar != null ? jlbVar.title : hif.r(w8dVar));
                    return;
                }
                boolean z5 = r1(n57Var3) instanceof oec;
                n57 n57Var4 = this.C;
                if (z5) {
                    String a0 = md6.a0("ActionPinnedGame", null, 2131754591, "🎮 " + r1(n57Var4).game.title);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    CharSequence T5 = T5(a0, "un1", jlbVar);
                    this.v = T5;
                    this.v = lw3.m(T5, eve.i2.getFontMetricsInt(), false, null, 0);
                    return;
                }
                CharSequence charSequence = n57Var4.v;
                if (charSequence == null || charSequence.length() <= 0) {
                    String M014 = md6.M0(2131754586, null);
                    if (w8dVar != 0) {
                        jlbVar = w8dVar;
                    }
                    this.v = T5(M014, "un1", jlbVar);
                    return;
                }
                CharSequence cloneSpans = pn.cloneSpans(this.C.v);
                if (cloneSpans.length() > 20) {
                    cloneSpans = cloneSpans.subSequence(0, 20);
                    z = true;
                } else {
                    z = false;
                }
                CharSequence m = lw3.m(cloneSpans, eve.i2.getFontMetricsInt(), true, null, 0);
                n57 n57Var5 = this.C;
                if (n57Var5 != null && n57Var5.k != null) {
                    m = n57Var5.P5(m, eve.i2.getFontMetricsInt());
                }
                ut6.g(this.C, (Spannable) m);
                if (z) {
                    if (m instanceof SpannableStringBuilder) {
                        ((SpannableStringBuilder) m).append((CharSequence) "...");
                    } else if (m != null) {
                        m = new SpannableStringBuilder(m).append((CharSequence) "...");
                    }
                }
                SpannableStringBuilder n0 = pm.n0(md6.M0(2131754580, null), m);
                if (w8dVar != 0) {
                    jlbVar = w8dVar;
                }
                this.v = T5(n0, "un1", jlbVar);
                return;
            }
        }
        String M015 = md6.M0(2131754586, null);
        if (w8dVar != 0) {
            jlbVar = w8dVar;
        }
        this.v = T5(M015, "un1", jlbVar);
    }

    public final boolean r3() {
        return s3(this.k);
    }

    public final boolean r4() {
        a9c a9cVar;
        agc agcVar;
        n57 n57Var = this.C;
        if ((n57Var == null || !(n57Var.k instanceof mgc)) && (agcVar = (a9cVar = this.k).reply_to) != null) {
            return ((agcVar.reply_to_msg_id == 0 && agcVar.reply_to_random_id == 0) || (a9cVar.flags & 8) == 0) ? false : true;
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
    
        if ((((bec) r5).flags & 4) != 0) goto L1490;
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
    public final void r6(AbstractMap abstractMap, AbstractMap abstractMap2, xj6 xj6Var, xj6 xj6Var2) {
        w8d w8dVar;
        jlb x0;
        boolean z;
        String str;
        char c;
        String G;
        h1d h1dVar;
        String str2;
        String p;
        boolean V;
        jlb x02;
        t1d t1dVar;
        String p2;
        String str3;
        jlb jlbVar;
        jlb jlbVar2;
        long j;
        String str4;
        String str5;
        TLObject tLObject;
        jlb jlbVar3;
        jlb jlbVar4;
        jlb jlbVar5;
        ArrayList<hbd> arrayList;
        CharSequence T5;
        int indexOf;
        SpannableStringBuilder X2;
        int i;
        TLObject tLObject2;
        ylc ylcVar;
        jlb jlbVar6;
        boolean z2;
        jlb jlbVar7;
        String str6;
        boolean z4;
        jlb jlbVar8;
        wk wkVar;
        wk wkVar2;
        jlb x03;
        char c2;
        String G2;
        String L0;
        ylc ylcVar2 = this.k.from_id;
        if (ylcVar2 instanceof umc) {
            w8dVar = m2(abstractMap, xj6Var, ylcVar2.user_id);
        } else {
            if (ylcVar2 instanceof qmc) {
                x0 = x0(abstractMap2, xj6Var2, ylcVar2.channel_id);
                w8dVar = null;
                TLObject tLObject3 = w8dVar == null ? w8dVar : x0;
                this.t2 = false;
                this.h1 = false;
                a9c a9cVar = this.k;
                z = a9cVar instanceof ogc;
                int i2 = this.K1;
                if (z) {
                    jlb jlbVar9 = x0;
                    str = "";
                    this.G0 = false;
                    String I1 = rd7.w1(i2).I1(this.k.restriction_reason);
                    if (TextUtils.isEmpty(I1)) {
                        prc prcVar = this.k.rich_message;
                        if (prcVar != null) {
                            c4();
                            SpannableStringBuilder e0 = e0(prcVar);
                            this.v = e0;
                            this.v = pm.O2(e0);
                        } else if (T3() || E4()) {
                            String str7 = this.k.message;
                            if (str7 != null) {
                                try {
                                    if (str7.length() > 200) {
                                        this.v = pm.V.matcher(this.k.message).replaceAll("\u200c");
                                    } else {
                                        this.v = pm.U.matcher(this.k.message).replaceAll("\u200c");
                                    }
                                } catch (Throwable unused) {
                                    this.v = this.k.message;
                                }
                            } else {
                                this.v = str7;
                            }
                        } else {
                            boolean z5 = s1(this.k) instanceof sec;
                            a9c a9cVar2 = this.k;
                            if (z5) {
                                cec cecVar = a9cVar2.fwd_from;
                                if (cecVar != null) {
                                    ylc ylcVar3 = cecVar.from_id;
                                    if (ylcVar3 instanceof qmc) {
                                        V = lc2.V(x0(abstractMap2, xj6Var2, ylcVar3.channel_id));
                                        this.v = md6.L0(!V ? 2131753437 : 2131753431);
                                    }
                                }
                                V = lc2.V(jlbVar9);
                                this.v = md6.L0(!V ? 2131753437 : 2131753431);
                            } else if (s1(a9cVar2) instanceof tec) {
                                this.v = md6.L0(2131753347);
                            } else {
                                boolean z6 = s1(this.k) instanceof dfc;
                                a9c a9cVar3 = this.k;
                                if (z6) {
                                    if (s1(a9cVar3).via_mention) {
                                        w8d b2 = rd7.w1(i2).b2(Long.valueOf(s1(this.k).user_id));
                                        if (b2 == null || (p = hif.p(b2)) == null) {
                                            str2 = null;
                                        } else {
                                            StringBuilder sb = new StringBuilder();
                                            s98.r(sb, rd7.w1(i2).S2, "/", p, "/s/");
                                            sb.append(s1(this.k).id);
                                            str2 = sb.toString();
                                        }
                                        if (str2 != null) {
                                            SpannableString spannableString = new SpannableString(str2);
                                            this.v = spannableString;
                                            spannableString.setSpan(new fff("https://".concat(str2), new ute()), 0, this.v.length(), 33);
                                        } else {
                                            this.v = str;
                                        }
                                    } else {
                                        this.v = md6.L0(2131750461);
                                    }
                                } else if (s1(a9cVar3) instanceof iec) {
                                    this.v = F0();
                                } else {
                                    boolean z7 = s1(this.k) instanceof bfc;
                                    a9c a9cVar4 = this.k;
                                    if (z7) {
                                        if (((bfc) s1(a9cVar4)).poll.quiz) {
                                            this.v = md6.L0(2131745976);
                                        } else {
                                            this.v = md6.L0(2131746716);
                                        }
                                    } else if (s1(a9cVar4) instanceof efc) {
                                        efc efcVar = (efc) s1(this.k);
                                        u1d u1dVar = efcVar.todo;
                                        if (u1dVar == null || (h1dVar = u1dVar.title) == null || h1dVar.text.isEmpty()) {
                                            this.v = md6.L0(2131748070);
                                        } else {
                                            this.v = md6.U(2131748068, i0(efcVar.todo.title, c4()));
                                        }
                                    } else if (g5()) {
                                        this.v = md6.L0(2131753904);
                                    } else if (t4()) {
                                        this.v = md6.L0(2131753903);
                                    } else {
                                        boolean z8 = s1(this.k) instanceof yec;
                                        a9c a9cVar5 = this.k;
                                        if (z8) {
                                            yec yecVar = (yec) s1(a9cVar5);
                                            int size = yecVar.extended_media.size();
                                            boolean z9 = false;
                                            for (int i3 = 0; i3 < size; i3++) {
                                                zdc zdcVar = yecVar.extended_media.get(i3);
                                                if (zdcVar instanceof aec) {
                                                    fec fecVar = ((aec) zdcVar).media;
                                                    if (fecVar instanceof kec) {
                                                    }
                                                    z9 = false;
                                                } else if (zdcVar instanceof bec) {
                                                }
                                                if (z9) {
                                                    break;
                                                }
                                            }
                                            if (size == 1) {
                                                G = md6.L0(z9 ? 2131753886 : 2131753901);
                                                c = 0;
                                            } else {
                                                c = 0;
                                                G = md6.G(size, z9 ? "Media" : "Photos", new Object[0]);
                                            }
                                            this.v = G;
                                            Object[] objArr = new Object[1];
                                            objArr[c] = G;
                                            this.v = oxa.c1(md6.Z(2131753902, objArr));
                                        } else if (s1(a9cVar5) instanceof zec) {
                                            if (s1(this.k).ttl_seconds != 0 && !(this.k instanceof TLRPC.TL_message_secret)) {
                                                this.v = md6.L0(2131753930);
                                            } else if (h1() != 0) {
                                                this.v = md6.L0(2131754258);
                                            } else if (R3()) {
                                                this.v = md6.L0(2131753915);
                                            } else {
                                                this.v = md6.L0(2131753901);
                                            }
                                        } else if (V4() || ((s1(this.k) instanceof kec) && (((L0() instanceof ssb) || L0() == null) && s1(this.k).ttl_seconds != 0))) {
                                            if (s1(this.k).ttl_seconds != 0) {
                                                a9c a9cVar6 = this.k;
                                                if (!(a9cVar6 instanceof TLRPC.TL_message_secret)) {
                                                    if (s1(a9cVar6).voice) {
                                                        this.v = md6.L0(2131753882);
                                                    } else if (s1(this.k).round) {
                                                        this.v = md6.L0(2131753893);
                                                    } else {
                                                        this.v = md6.L0(2131753929);
                                                    }
                                                }
                                            }
                                            this.v = md6.L0(2131753886);
                                        } else if (d5()) {
                                            this.v = md6.L0(2131753935);
                                        } else if (u4()) {
                                            this.v = md6.L0(2131753894);
                                        } else if ((s1(this.k) instanceof pec) || (s1(this.k) instanceof gfc)) {
                                            this.v = md6.L0(2131753914);
                                        } else if (s1(this.k) instanceof qec) {
                                            this.v = md6.L0(2131753919);
                                        } else if (s1(this.k) instanceof gec) {
                                            this.v = md6.L0(2131753932);
                                            if (!TextUtils.isEmpty(s1(this.k).vcard)) {
                                                this.a2 = lu6.K0(s1(this.k).vcard);
                                            }
                                        } else {
                                            boolean z10 = s1(this.k) instanceof oec;
                                            a9c a9cVar7 = this.k;
                                            if (z10) {
                                                this.v = a9cVar7.message;
                                            } else {
                                                boolean z11 = s1(a9cVar7) instanceof wec;
                                                a9c a9cVar8 = this.k;
                                                if (z11) {
                                                    this.v = s1(a9cVar8).description;
                                                } else if (s1(a9cVar8) instanceof ffc) {
                                                    this.v = md6.L0(2131743180);
                                                } else {
                                                    boolean z12 = s1(this.k) instanceof kfc;
                                                    a9c a9cVar9 = this.k;
                                                    if (z12) {
                                                        this.v = TextUtils.isEmpty(a9cVar9.message) ? md6.L0(2131753879) : this.k.message;
                                                    } else if (s1(a9cVar9) instanceof kec) {
                                                        if (G4() || W2(L0(), true)) {
                                                            String c22 = c2();
                                                            if (c22 == null || c22.length() <= 0) {
                                                                this.v = md6.L0(2131753889);
                                                            } else {
                                                                this.v = tm6.p(c22, " ", md6.L0(2131753889));
                                                            }
                                                        } else if (W3()) {
                                                            this.v = md6.L0(2131753905);
                                                        } else if (E3()) {
                                                            this.v = md6.L0(2131753924);
                                                        } else {
                                                            String D = sc4.D(L0());
                                                            if (TextUtils.isEmpty(D)) {
                                                                this.v = md6.L0(2131753928);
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
                    b9c b9cVar = a9cVar.action;
                    if (b9cVar != null) {
                        String str8 = "un1";
                        if (b9cVar instanceof zac) {
                            w8d m2 = m2(abstractMap, xj6Var, ((zac) b9cVar).new_creator_id);
                            String L02 = md6.L0(2131754594);
                            this.v = L02;
                            CharSequence T52 = T5(L02, "un1", m2);
                            this.v = T52;
                            this.v = T5(T52, "un2", tLObject3);
                        } else if (b9cVar instanceof i9c) {
                            w8d m22 = m2(abstractMap, xj6Var, ((i9c) b9cVar).new_creator_id);
                            String L03 = md6.L0(2131754661);
                            this.v = L03;
                            CharSequence T53 = T5(L03, "un1", tLObject3);
                            this.v = T53;
                            this.v = T5(T53, "un2", m22);
                        } else if (b9cVar instanceof yac) {
                            w8d m23 = m2(abstractMap, xj6Var, ((yac) b9cVar).bot_id);
                            w8d m24 = m2(abstractMap, xj6Var, this.k.peer_id.user_id);
                            String L04 = md6.L0(2131754597);
                            this.v = L04;
                            CharSequence T54 = T5(L04, "un1", m23);
                            this.v = T54;
                            this.v = T5(T54, "un2", m24);
                        } else if (b9cVar instanceof g9c) {
                            long j2 = ((g9c) b9cVar).inviter_id;
                            w8d m25 = j2 != 0 ? m2(abstractMap, xj6Var, j2) : null;
                            if (m25 == null || hif.D(m25)) {
                                this.v = md6.L0(2131754663);
                            } else {
                                this.v = T5(md6.L0(2131754664), "un1", m25);
                            }
                        } else if (b9cVar instanceof bcc) {
                            this.U = s92.b;
                            this.D = 10;
                            bcc bccVar = (bcc) b9cVar;
                            w8d m26 = m2(abstractMap, xj6Var, c4() ? 0L : D0());
                            ArrayList arrayList2 = new ArrayList();
                            this.p0 = arrayList2;
                            dsb dsbVar = bccVar.wallpaper.document;
                            if (dsbVar != null) {
                                arrayList2.addAll(dsbVar.thumbs);
                                this.n0 = bccVar.wallpaper.document;
                            }
                            if (m26 != null) {
                                if (m26.id == yhf.h(i2).n) {
                                    this.v = md6.Z(2131754559, new Object[0]);
                                } else {
                                    this.v = md6.Z(2131754560, m26.first_name);
                                }
                            } else if (x0 != null) {
                                this.v = md6.L0(lc2.V(x0) ? 2131754558 : 2131754553);
                            } else if (w8dVar != null) {
                                this.v = md6.Z(2131754552, hif.j(w8dVar));
                            }
                        } else if (b9cVar instanceof xbc) {
                            this.U = s92.b;
                            xbc xbcVar = (xbc) b9cVar;
                            this.D = 22;
                            ArrayList arrayList3 = new ArrayList();
                            this.p0 = arrayList3;
                            dsb dsbVar2 = xbcVar.wallpaper.document;
                            if (dsbVar2 != null) {
                                arrayList3.addAll(dsbVar2.thumbs);
                                this.n0 = xbcVar.wallpaper.document;
                            }
                            w8d m27 = m2(abstractMap, xj6Var, c4() ? 0L : D0());
                            w8d m28 = m2(abstractMap, xj6Var, D0());
                            if (m27 != null) {
                                if (m27.id != yhf.h(i2).n) {
                                    SpannableString spannableString2 = new SpannableString(hif.j(m27));
                                    spannableString2.setSpan(new wef(pm.o()), 0, spannableString2.length(), 33);
                                    if (xbcVar.same) {
                                        this.D = 10;
                                        L0 = md6.L0(2131754560);
                                        this.v = L0;
                                    } else if (xbcVar.for_both) {
                                        L0 = md6.L0(2131754556);
                                        this.v = L0;
                                    } else {
                                        L0 = md6.L0(2131754557);
                                        this.v = L0;
                                    }
                                    this.v = pm.L2(L0, spannableString2, "%s");
                                } else if (xbcVar.same) {
                                    this.D = 10;
                                    this.v = md6.Z(2131754559, new Object[0]);
                                } else if (!xbcVar.for_both || m28 == null) {
                                    this.v = md6.L0(2131754555);
                                } else {
                                    this.v = md6.L0(2131754554);
                                    SpannableString spannableString3 = new SpannableString(hif.j(m28));
                                    spannableString3.setSpan(new wef(pm.o()), 0, spannableString3.length(), 33);
                                    this.v = pm.L2(this.v, spannableString3, "%s");
                                }
                            } else if (x0 != null) {
                                this.v = md6.L0(lc2.V(x0) ? 2131754558 : 2131754553);
                            } else if (w8dVar != null) {
                                this.v = md6.Z(2131754552, hif.j(w8dVar));
                            }
                        } else {
                            if (b9cVar instanceof uac) {
                                uac uacVar = (uac) b9cVar;
                                if ((a9cVar.peer_id instanceof smc) || N4()) {
                                    this.v = md6.Z(2131754612, md6.W(3, uacVar.schedule_date, false));
                                } else {
                                    this.v = md6.Z(2131754655, md6.W(3, uacVar.schedule_date, false));
                                }
                            } else if (b9cVar instanceof tac) {
                                int i4 = b9cVar.duration;
                                if (i4 != 0) {
                                    int i5 = i4 / 86400;
                                    if (i5 > 0) {
                                        c2 = 0;
                                        G2 = md6.G(i5, "Days", new Object[0]);
                                    } else {
                                        c2 = 0;
                                        int i6 = i4 / 3600;
                                        if (i6 > 0) {
                                            G2 = md6.G(i6, "Hours", new Object[0]);
                                        } else {
                                            int i7 = i4 / 60;
                                            G2 = i7 > 0 ? md6.G(i7, "Minutes", new Object[0]) : md6.G(i4, "Seconds", new Object[0]);
                                        }
                                    }
                                    if (!(this.k.peer_id instanceof smc) && !N4()) {
                                        Object[] objArr2 = new Object[1];
                                        objArr2[c2] = G2;
                                        this.v = md6.Z(2131754657, objArr2);
                                    } else if (b4()) {
                                        Object[] objArr3 = new Object[1];
                                        objArr3[c2] = G2;
                                        this.v = md6.Z(2131754615, objArr3);
                                    } else {
                                        Object[] objArr4 = new Object[1];
                                        objArr4[c2] = G2;
                                        this.v = T5(md6.Z(2131754616, objArr4), "un1", tLObject3);
                                    }
                                } else if (!(a9cVar.peer_id instanceof smc) && !N4()) {
                                    this.v = md6.L0(2131754656);
                                } else if (b4()) {
                                    this.v = md6.L0(2131754610);
                                } else {
                                    this.v = T5(md6.L0(2131754611), "un1", tLObject3);
                                }
                            } else if (b9cVar instanceof wac) {
                                long j3 = b9cVar.user_id;
                                if (j3 == 0 && b9cVar.users.size() == 1) {
                                    j3 = this.k.action.users.get(0).longValue();
                                }
                                if (j3 != 0) {
                                    w8d m29 = m2(abstractMap, xj6Var, j3);
                                    if (b4()) {
                                        this.v = T5(md6.L0(2131754609), "un2", m29);
                                    } else if (j3 == yhf.h(i2).e()) {
                                        this.v = T5(md6.L0(2131754613), "un1", tLObject3);
                                    } else {
                                        CharSequence T55 = T5(md6.L0(2131754614), "un2", m29);
                                        this.v = T55;
                                        this.v = T5(T55, "un1", tLObject3);
                                    }
                                } else if (b4()) {
                                    this.v = U5(md6.L0(2131754609), this.k.action.users, abstractMap, xj6Var);
                                } else {
                                    CharSequence U5 = U5(md6.L0(2131754614), this.k.action.users, abstractMap, xj6Var);
                                    this.v = U5;
                                    this.v = T5(U5, "un1", tLObject3);
                                }
                            } else if (b9cVar instanceof gac) {
                                gac gacVar = (gac) b9cVar;
                                long G1 = G1(gacVar.from_id);
                                TLObject m210 = G1 > 0 ? m2(abstractMap, xj6Var, G1) : x0(abstractMap2, xj6Var2, -G1);
                                long G12 = G1(gacVar.to_id);
                                long e = yhf.h(i2).e();
                                if (G12 == e) {
                                    this.v = T5(md6.Z(2131754496, md6.y(gacVar.distance, 2, null)), "un1", m210);
                                } else {
                                    TLObject m211 = G12 > 0 ? m2(abstractMap, xj6Var, G12) : x0(abstractMap2, xj6Var2, -G12);
                                    int i8 = gacVar.distance;
                                    if (G1 == e) {
                                        this.v = T5(md6.Z(2131754495, md6.y(i8, 2, null)), "un1", m211);
                                    } else {
                                        CharSequence T56 = T5(md6.Z(2131754497, md6.y(i8, 2, null)), "un2", m211);
                                        this.v = T56;
                                        this.v = T5(T56, "un1", m210);
                                    }
                                }
                            } else if (b9cVar instanceof dac) {
                                this.v = ((dac) b9cVar).message;
                            } else if (b9cVar instanceof o9c) {
                                if (b4()) {
                                    this.v = md6.L0(2131754489);
                                } else {
                                    this.v = T5(md6.L0(2131754649), "un1", tLObject3);
                                }
                            } else if (b9cVar instanceof r9c) {
                                if (D3()) {
                                    a9c a9cVar10 = this.k;
                                    if (a9cVar10.action.user_id == a9cVar10.from_id.user_id) {
                                        if (b4()) {
                                            this.v = md6.L0(2131754487);
                                        } else {
                                            this.v = T5(md6.L0(2131754598), "un1", tLObject3);
                                        }
                                    }
                                }
                                w8d m212 = m2(abstractMap, xj6Var, this.k.action.user_id);
                                if (b4()) {
                                    this.v = T5(md6.L0(2131754488), "un2", m212);
                                } else if (this.k.action.user_id == yhf.h(i2).e()) {
                                    this.v = T5(md6.L0(2131754599), "un1", tLObject3);
                                } else {
                                    CharSequence T57 = T5(md6.L0(2131754600), "un2", m212);
                                    this.v = T57;
                                    this.v = T5(T57, "un1", tLObject3);
                                }
                            } else if (b9cVar instanceof gbc) {
                                gbc gbcVar = (gbc) b9cVar;
                                long n = pth.n(gbcVar.peer);
                                TLObject m213 = n >= 0 ? m2(abstractMap, xj6Var, n) : x0(abstractMap2, xj6Var2, -n);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(gbcVar.currency);
                                sb2.append(" ");
                                this.v = oxa.c1(T5(md6.Z(2131754573, tm6.n(gbcVar.total_amount, ',', sb2)), "un1", m213));
                            } else {
                                boolean r = dj0.r(b9cVar, mcc.class, ncc.class);
                                a9c a9cVar11 = this.k;
                                xk xkVar = xk.b;
                                if (r) {
                                    String h = dp4.h(i2, pth.n(a9cVar11.peer_id));
                                    if (h == null) {
                                        jlb x04 = x0(abstractMap2, xj6Var2, -pth.n(this.k.peer_id));
                                        if (x04 != null) {
                                            long j4 = x04.linked_monoforum_id;
                                            if (j4 != 0 && (x03 = x0(abstractMap2, xj6Var2, j4)) != null) {
                                                x04 = x03;
                                            }
                                        }
                                        h = pth.G(null, null, x04);
                                    }
                                    String l = pth.l(m2(abstractMap, xj6Var, pth.n(this.k.saved_peer_id)));
                                    s77 H5 = H5();
                                    b9c b9cVar2 = this.k.action;
                                    if (b9cVar2 instanceof mcc) {
                                        boolean z13 = ((mcc) b9cVar2).payer_initiated;
                                        if (H5 == null || (wkVar2 = H5.a) == null) {
                                            this.v = md6.Z(z13 ? 2131743729 : 2131743731, l, h);
                                        } else {
                                            this.v = oxa.e1(md6.Z(z13 ? 2131743730 : 2131743732, l, h, wkVar2.b()), wkVar2.a == xkVar);
                                        }
                                    } else if (b9cVar2 instanceof ncc) {
                                        if (H5 == null || (wkVar = H5.a) == null) {
                                            this.v = md6.Z(2131743734, h);
                                        } else {
                                            this.v = oxa.e1(md6.Z(2131743735, h, wkVar.b()), wkVar.a == xkVar);
                                        }
                                    }
                                } else {
                                    b9c b9cVar3 = a9cVar11.action;
                                    if (b9cVar3 instanceof m9c) {
                                        long j5 = b9cVar3.user_id;
                                        if (j5 == 0 && b9cVar3.users.size() == 1) {
                                            j5 = this.k.action.users.get(0).longValue();
                                        }
                                        if (j5 != 0) {
                                            w8d m214 = m2(abstractMap, xj6Var, j5);
                                            long j6 = this.k.peer_id.channel_id;
                                            jlb x05 = j6 != 0 ? x0(abstractMap2, xj6Var2, j6) : null;
                                            ylc ylcVar4 = this.k.from_id;
                                            if (ylcVar4 == null || j5 != ylcVar4.user_id) {
                                                if (b4()) {
                                                    this.v = T5(md6.L0(2131754493), "un2", m214);
                                                } else if (j5 != yhf.h(i2).e()) {
                                                    CharSequence T58 = T5(md6.L0(2131754687), "un2", m214);
                                                    this.v = T58;
                                                    this.v = T5(T58, "un1", tLObject3);
                                                } else if (this.k.peer_id.channel_id == 0) {
                                                    this.v = T5(md6.L0(2131754683), "un1", tLObject3);
                                                } else if (x05 == null || !x05.megagroup) {
                                                    this.v = T5(md6.L0(2131752463), "un1", tLObject3);
                                                } else {
                                                    this.v = T5(md6.L0(2131748252), "un1", tLObject3);
                                                }
                                            } else if (lc2.T(x05) && !x05.megagroup) {
                                                this.h1 = true;
                                                this.v = md6.L0(2131752322);
                                            } else if (this.k.peer_id.channel_id != 0) {
                                                if (j5 == yhf.h(i2).e()) {
                                                    this.v = md6.L0(2131752311);
                                                } else {
                                                    this.v = T5(md6.L0(2131754685), "un1", tLObject3);
                                                }
                                            } else if (b4()) {
                                                this.v = md6.L0(2131754684);
                                            } else {
                                                this.v = T5(md6.L0(2131754686), "un1", tLObject3);
                                            }
                                        } else if (b4()) {
                                            this.v = U5(md6.L0(2131754493), this.k.action.users, abstractMap, xj6Var);
                                        } else {
                                            CharSequence U52 = U5(md6.L0(2131754687), this.k.action.users, abstractMap, xj6Var);
                                            this.v = U52;
                                            this.v = T5(U52, "un1", tLObject3);
                                        }
                                    } else if (b9cVar3 instanceof y9c) {
                                        jlb x06 = x0(abstractMap2, xj6Var2, ((y9c) b9cVar3).community_id);
                                        boolean V2 = lc2.V(x0(abstractMap2, xj6Var2, -pth.n(this.k.peer_id)));
                                        if (b4()) {
                                            this.v = T5(md6.L0(V2 ? 2131754601 : 2131754602), "un1", x06);
                                        } else {
                                            CharSequence T59 = T5(md6.L0(2131754603), "un1", x06);
                                            this.v = T59;
                                            this.v = T5(T59, "un2", tLObject3);
                                        }
                                    } else if (b9cVar3 instanceof v9c) {
                                        if (b4()) {
                                            this.v = md6.L0(2131754604);
                                        } else {
                                            this.v = T5(md6.L0(2131754606), "un1", tLObject3);
                                        }
                                    } else if (b9cVar3 instanceof nac) {
                                        nac nacVar = (nac) b9cVar3;
                                        ylc ylcVar5 = a9cVar11.peer_id;
                                        if (ylcVar5 != null) {
                                            long j7 = ylcVar5.channel_id;
                                            if (j7 != 0) {
                                                jlbVar8 = x0(abstractMap2, xj6Var2, j7);
                                                boolean V3 = lc2.V(jlbVar8);
                                                if ((nacVar.flags & 1) == 0) {
                                                    this.v = md6.J((int) nacVar.stars, V3 ? "BoostingStarsGiveawayJustStarted" : "BoostingStarsGiveawayJustStartedGroup", jlbVar8 != null ? jlbVar8.title : "");
                                                } else {
                                                    this.v = md6.Z(V3 ? 2131753385 : 2131753384, jlbVar8 != null ? jlbVar8.title : "");
                                                }
                                            }
                                        }
                                        jlbVar8 = null;
                                        boolean V32 = lc2.V(jlbVar8);
                                        if ((nacVar.flags & 1) == 0) {
                                        }
                                    } else if (b9cVar3 instanceof tcc) {
                                        tcc tccVar = (tcc) b9cVar3;
                                        boolean isEmpty = TextUtils.isEmpty(tccVar.dapp_name);
                                        boolean z14 = tccVar.declined;
                                        if (isEmpty) {
                                            this.v = md6.L0(z14 ? 2131742258 : tccVar.accepted ? 2131742255 : tccVar.expires <= ConnectionsManager.getInstance(i2).getCurrentTime() ? 2131742257 : 2131742256);
                                        } else {
                                            this.v = md6.Z(z14 ? 2131742262 : tccVar.accepted ? 2131742259 : tccVar.expires <= ConnectionsManager.getInstance(i2).getCurrentTime() ? 2131742261 : 2131742260, tccVar.dapp_name);
                                        }
                                    } else if (b9cVar3 instanceof d9c) {
                                        ylc ylcVar6 = a9cVar11.peer_id;
                                        if (ylcVar6 != null) {
                                            long j8 = ylcVar6.channel_id;
                                            if (j8 != 0) {
                                                jlbVar7 = x0(abstractMap2, xj6Var2, j8);
                                                boolean V4 = lc2.V(jlbVar7);
                                                d9c d9cVar = (d9c) this.k.action;
                                                if (tLObject3 instanceof w8d) {
                                                    str6 = tLObject3 instanceof jlb ? ((jlb) tLObject3).title : "";
                                                    z4 = false;
                                                } else {
                                                    w8d w8dVar2 = (w8d) tLObject3;
                                                    z4 = hif.D(w8dVar2);
                                                    str6 = hif.j(w8dVar2);
                                                }
                                                if (z4) {
                                                    int i9 = d9cVar.boosts;
                                                    if (i9 <= 1) {
                                                        this.v = md6.Z(V4 ? 2131753535 : 2131753523, str6);
                                                    } else {
                                                        this.v = md6.G(i9, V4 ? "BoostingBoostsChannelByUserServiceMsgCount" : "BoostingBoostsGroupByUserServiceMsgCount", str6);
                                                    }
                                                } else {
                                                    int i10 = d9cVar.boosts;
                                                    if (i10 <= 1) {
                                                        this.v = md6.L0(V4 ? 2131753532 : 2131753520);
                                                    } else {
                                                        this.v = md6.G(i10, V4 ? "BoostingBoostsChannelByYouServiceMsgCount" : "BoostingBoostsGroupByYouServiceMsgCount", new Object[0]);
                                                    }
                                                }
                                            }
                                        }
                                        jlbVar7 = null;
                                        boolean V42 = lc2.V(jlbVar7);
                                        d9c d9cVar2 = (d9c) this.k.action;
                                        if (tLObject3 instanceof w8d) {
                                        }
                                        if (z4) {
                                        }
                                    } else if (b9cVar3 instanceof pac) {
                                        ylc ylcVar7 = a9cVar11.peer_id;
                                        if (ylcVar7 != null) {
                                            long j9 = ylcVar7.channel_id;
                                            if (j9 != 0) {
                                                jlbVar6 = x0(abstractMap2, xj6Var2, j9);
                                                boolean V5 = lc2.V(jlbVar6);
                                                pac pacVar = (pac) this.k.action;
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                z2 = pacVar.stars;
                                                int i11 = pacVar.winners_count;
                                                if (z2) {
                                                    spannableStringBuilder.append((CharSequence) md6.G(i11, "BoostingGiveawayServiceWinnersSelected", new Object[0]));
                                                    if (pacVar.unclaimed_count > 0) {
                                                        spannableStringBuilder.append((CharSequence) "\n");
                                                        spannableStringBuilder.append((CharSequence) md6.G(pacVar.unclaimed_count, V5 ? "BoostingGiveawayServiceUndistributed" : "BoostingGiveawayServiceUndistributedGroup", new Object[0]));
                                                    }
                                                } else {
                                                    spannableStringBuilder.append((CharSequence) md6.I(i11, "BoostingStarsGiveawayServiceWinnersSelected"));
                                                    if (pacVar.unclaimed_count > 0) {
                                                        spannableStringBuilder.append((CharSequence) "\n");
                                                        spannableStringBuilder.append((CharSequence) md6.G(pacVar.unclaimed_count, V5 ? "BoostingStarsGiveawayServiceUndistributed" : "BoostingStarsGiveawayServiceUndistributedGroup", new Object[0]));
                                                    }
                                                }
                                                this.v = spannableStringBuilder;
                                            }
                                        }
                                        jlbVar6 = null;
                                        boolean V52 = lc2.V(jlbVar6);
                                        pac pacVar2 = (pac) this.k.action;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        z2 = pacVar2.stars;
                                        int i112 = pacVar2.winners_count;
                                        if (z2) {
                                        }
                                        this.v = spannableStringBuilder2;
                                    } else if (b9cVar3 instanceof pbc) {
                                        pbc pbcVar = (pbc) b9cVar3;
                                        this.v = T5(pm.X2(md6.I((int) pbcVar.stars, "ActionStarGiveawayPrize")), "un1", x0(abstractMap2, xj6Var2, -pth.n(pbcVar.boost_peer)));
                                    } else if (b9cVar3 instanceof ccc) {
                                        ccc cccVar = (ccc) b9cVar3;
                                        if (cccVar.prepaid_upgrade) {
                                            i = (int) cccVar.upgrade_stars;
                                        } else {
                                            cwc cwcVar = cccVar.gift;
                                            i = cwcVar != null ? (int) cwcVar.stars : 0;
                                            if (!cccVar.upgrade_separate) {
                                                i += (int) cccVar.upgrade_stars;
                                            }
                                        }
                                        ylc ylcVar8 = cccVar.peer;
                                        boolean z15 = ylcVar8 != null && pth.n(ylcVar8) < 0;
                                        w8d m215 = m2(abstractMap, xj6Var, this.k.peer_id.user_id);
                                        if (!cccVar.prepaid_upgrade && (ylcVar = cccVar.from_id) != null) {
                                            long n2 = pth.n(ylcVar);
                                            tLObject3 = n2 >= 0 ? m2(abstractMap, xj6Var, n2) : x0(abstractMap2, xj6Var2, -n2);
                                        }
                                        ylc ylcVar9 = cccVar.peer;
                                        if (ylcVar9 != null) {
                                            long n3 = pth.n(ylcVar9);
                                            tLObject2 = n3 >= 0 ? m2(abstractMap, xj6Var, n3) : x0(abstractMap2, xj6Var2, -n3);
                                        } else {
                                            tLObject2 = null;
                                        }
                                        if (!cccVar.prepaid_upgrade) {
                                            if (hif.C(D0()) && cccVar.from_id == null) {
                                                this.v = pm.X2(md6.L0(cccVar.auction_acquired ? 2131754640 : 2131754625));
                                                this.w = md6.L0(2131754549);
                                            } else if (z15) {
                                                SpannableStringBuilder X22 = pm.X2(md6.I(i, "ActionGiftChannel"));
                                                this.v = X22;
                                                CharSequence T510 = T5(X22, "un1", tLObject3);
                                                this.v = T510;
                                                this.v = T5(T510, "un2", tLObject2);
                                                this.w = md6.L0(2131754549);
                                            } else if (hif.D(m215)) {
                                                this.v = pm.X2(md6.L0(cccVar.auction_acquired ? 2131754640 : 2131754626));
                                                this.w = md6.L0(2131754549);
                                            } else {
                                                boolean z16 = tLObject3 instanceof w8d;
                                                if (z16 && ((w8d) tLObject3).self && !cccVar.forceIn) {
                                                    this.v = T5(pm.X2(md6.L0(2131754635)), "un1", m215);
                                                    h1d h1dVar2 = cccVar.message;
                                                    if (h1dVar2 == null || TextUtils.isEmpty(h1dVar2.text)) {
                                                        this.w = md6.L0(2131754549);
                                                    } else {
                                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(cccVar.message.text);
                                                        a(spannableStringBuilder3, cccVar.message.entities, c4());
                                                        this.w = spannableStringBuilder3;
                                                    }
                                                } else if (z16 && hif.C(((w8d) tLObject3).id)) {
                                                    this.v = TextUtils.replace(pm.X2(md6.L0(2131754636)), new String[]{"un1"}, new CharSequence[]{md6.L0(2131744334)});
                                                } else {
                                                    this.v = T5(pm.X2(md6.L0(2131754636)), "un1", tLObject3);
                                                    h1d h1dVar3 = cccVar.message;
                                                    if (h1dVar3 == null || TextUtils.isEmpty(h1dVar3.text)) {
                                                        this.w = md6.L0(2131754549);
                                                    } else {
                                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(cccVar.message.text);
                                                        a(spannableStringBuilder4, cccVar.message.entities, c4());
                                                        this.w = spannableStringBuilder4;
                                                    }
                                                }
                                            }
                                        } else if ((tLObject3 instanceof w8d) && ((w8d) tLObject3).self && !cccVar.forceIn) {
                                            this.v = T5(pm.X2(md6.L0(2131754576)), "un1", m215);
                                        } else {
                                            this.v = T5(pm.X2(md6.L0(2131754577)), "un1", tLObject3);
                                        }
                                        int indexOf2 = this.v.toString().indexOf("un2");
                                        if (indexOf2 != -1) {
                                            this.v = SpannableStringBuilder.valueOf(this.v).replace(indexOf2, indexOf2 + 3, (CharSequence) md6.I(i, "Gift2StarsCount"));
                                        }
                                    } else if (b9cVar3 instanceof gcc) {
                                        gcc gccVar = (gcc) b9cVar3;
                                        w8d m216 = m2(abstractMap, xj6Var, D0());
                                        ayc aycVar = gccVar.resale_amount;
                                        if (aycVar != null) {
                                            wk n4 = wk.n(aycVar);
                                            long D0 = D0();
                                            ylc ylcVar10 = gccVar.from_id;
                                            if (ylcVar10 != null) {
                                                D0 = pth.n(ylcVar10);
                                            }
                                            TLObject m217 = D0 >= 0 ? m2(abstractMap, xj6Var, D0) : x0(abstractMap2, xj6Var2, -D0);
                                            if (gccVar.craft) {
                                                this.v = pm.X2(md6.L0(2131754526));
                                            } else {
                                                ylc ylcVar11 = gccVar.peer;
                                                if (ylcVar11 != null) {
                                                    long n5 = pth.n(ylcVar11);
                                                    TLObject m218 = n5 >= 0 ? m2(abstractMap, xj6Var, n5) : x0(abstractMap2, xj6Var2, -n5);
                                                    if (n4.a == xkVar) {
                                                        X2 = pm.X2(md6.Z(2131754516, n4.d()));
                                                        this.v = X2;
                                                    } else {
                                                        X2 = pm.X2(md6.I((int) n4.a(), "ActionUniqueGiftResaleService"));
                                                        this.v = X2;
                                                    }
                                                    CharSequence T511 = T5(X2, "un1", m217);
                                                    this.v = T511;
                                                    this.v = T5(T511, "un2", m218);
                                                } else {
                                                    if (gccVar.from_offer) {
                                                        boolean z17 = c4() && D0() != yhf.h(i2).e();
                                                        if (n4.a == xkVar) {
                                                            this.v = pm.X2(md6.Z(z17 ? 2131754512 : 2131754520, n4.d()));
                                                        } else {
                                                            this.v = pm.X2(md6.I((int) n4.a(), z17 ? "ActionUniqueGiftResaleSoldOutbound" : "ActionUniqueGiftResaleOutbound"));
                                                        }
                                                    } else if (n4.a == xkVar) {
                                                        this.v = T5(pm.X2(md6.Z(c4() ? 2131754520 : 2131754524, n4.d())), "un1", m217);
                                                    } else {
                                                        this.v = T5(pm.X2(md6.I((int) n4.a(), c4() ? "ActionUniqueGiftResaleOutbound" : "ActionUniqueGiftResaleInbound")), "un1", m217);
                                                    }
                                                }
                                            }
                                        } else if (gccVar.upgrade) {
                                            ylc ylcVar12 = gccVar.peer;
                                            if (ylcVar12 != null) {
                                                long n6 = pth.n(ylcVar12);
                                                this.v = T5(pm.X2(md6.L0(2131754504)), "un1", n6 >= 0 ? m2(abstractMap, xj6Var, n6) : x0(abstractMap2, xj6Var2, -n6));
                                            } else if (hif.D(m216)) {
                                                this.v = pm.X2(md6.L0(2131754502));
                                            } else {
                                                this.v = T5(pm.X2(md6.L0(c4() ? 2131754503 : 2131754505)), "un1", m216);
                                            }
                                        } else {
                                            long D02 = D0();
                                            ylc ylcVar13 = gccVar.from_id;
                                            if (ylcVar13 != null) {
                                                D02 = pth.n(ylcVar13);
                                            }
                                            TLObject m219 = D02 >= 0 ? m2(abstractMap, xj6Var, D02) : x0(abstractMap2, xj6Var2, -D02);
                                            if (gccVar.craft) {
                                                this.v = pm.X2(md6.L0(2131754526));
                                            } else {
                                                ylc ylcVar14 = gccVar.peer;
                                                if (ylcVar14 != null) {
                                                    long n7 = pth.n(ylcVar14);
                                                    TLObject m220 = n7 >= 0 ? m2(abstractMap, xj6Var, n7) : x0(abstractMap2, xj6Var2, -n7);
                                                    SpannableStringBuilder X23 = pm.X2(md6.L0(2131754506));
                                                    this.v = X23;
                                                    CharSequence T512 = T5(X23, "un1", m219);
                                                    this.v = T512;
                                                    this.v = T5(T512, "un2", m220);
                                                } else if (gccVar.assigned) {
                                                    StringBuilder sb3 = new StringBuilder();
                                                    sb3.append(gccVar.gift.title);
                                                    sb3.append(" #");
                                                    this.v = T5(pm.X2(md6.Z(2131754507, tm6.n(gccVar.gift.num, ',', sb3))), "un1", m219);
                                                } else {
                                                    this.v = T5(pm.X2(md6.L0(c4() ? 2131754508 : 2131754509)), "un1", m219);
                                                }
                                            }
                                        }
                                    } else {
                                        jlb jlbVar10 = x0;
                                        if (b9cVar3 instanceof lac) {
                                            if (tLObject3 instanceof w8d) {
                                                w8d w8dVar3 = (w8d) tLObject3;
                                                if (w8dVar3.self) {
                                                    T5 = T5(pm.X2(md6.L0(2131754635)), "un1", m2(abstractMap, xj6Var, a9cVar11.peer_id.user_id));
                                                    this.v = T5;
                                                } else if (hif.C(w8dVar3.id)) {
                                                    T5 = TextUtils.replace(pm.X2(md6.L0(2131754636)), new String[]{"un1"}, new CharSequence[]{md6.L0(2131744334)});
                                                    this.v = T5;
                                                }
                                                indexOf = T5.toString().indexOf("un2");
                                                if (indexOf != -1) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(this.v);
                                                    vj0 h2 = vj0.h();
                                                    b9c b9cVar4 = this.k.action;
                                                    String e2 = h2.e(b9cVar4.amount, b9cVar4.currency);
                                                    if ((this.k.action.flags & 1) != 0) {
                                                        e2 = String.format("%.2f", Double.valueOf(r4.cryptoAmount * 1.0E-9d)) + " " + this.k.action.cryptoCurrency + " (~ " + ((Object) e2) + ")";
                                                    }
                                                    this.v = valueOf.replace(indexOf, indexOf + 3, (CharSequence) e2);
                                                }
                                            }
                                            T5 = T5(pm.X2(md6.L0(2131754636)), "un1", tLObject3);
                                            this.v = T5;
                                            indexOf = T5.toString().indexOf("un2");
                                            if (indexOf != -1) {
                                            }
                                        } else if ((b9cVar3 instanceof hac) && ((hac) b9cVar3).boost_peer != null) {
                                            this.v = md6.L0(2131753265);
                                        } else if (dj0.r(b9cVar3, jac.class, hac.class, mac.class)) {
                                            if ((tLObject3 instanceof w8d) && ((w8d) tLObject3).self) {
                                                this.v = T5(pm.X2(md6.L0(2131754635)), "un1", m2(abstractMap, xj6Var, this.k.peer_id.user_id));
                                            } else if (this.k.action instanceof mac) {
                                                this.v = pm.X2(md6.L0(2131754618));
                                            } else {
                                                this.v = T5(pm.X2(md6.L0(2131754636)), "un1", tLObject3);
                                            }
                                            int indexOf3 = this.v.toString().indexOf("un2");
                                            if (indexOf3 != -1) {
                                                SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(this.v);
                                                vj0 h3 = vj0.h();
                                                b9c b9cVar5 = this.k.action;
                                                String e3 = h3.e(b9cVar5.amount, b9cVar5.currency);
                                                if ((this.k.action.flags & 1) != 0) {
                                                    e3 = String.format("%.2f", Double.valueOf(r4.cryptoAmount * 1.0E-9d)) + " " + this.k.action.cryptoCurrency + " (~ " + ((Object) e3) + ")";
                                                }
                                                this.v = valueOf2.replace(indexOf3, indexOf3 + 3, (CharSequence) e3);
                                            }
                                            this.v = oxa.c1(this.v);
                                        } else {
                                            a9c a9cVar12 = this.k;
                                            b9c b9cVar6 = a9cVar12.action;
                                            if (b9cVar6 instanceof jcc) {
                                                if (c4()) {
                                                    this.v = md6.L0(2131754483);
                                                } else {
                                                    this.v = T5(pm.X2(md6.L0(2131754543)), "un1", tLObject3);
                                                }
                                            } else if (b9cVar6 instanceof kcc) {
                                                TLRPC.Photo photo = b9cVar6.photo;
                                                if (photo == null || (arrayList = photo.video_sizes) == null || arrayList.isEmpty()) {
                                                    this.v = md6.L0(2131754540);
                                                } else {
                                                    this.v = md6.L0(2131754536);
                                                }
                                            } else if (b9cVar6 instanceof t9c) {
                                                ylc ylcVar15 = a9cVar12.peer_id;
                                                if (ylcVar15 != null) {
                                                    long j10 = ylcVar15.channel_id;
                                                    if (j10 != 0) {
                                                        jlbVar5 = x0(abstractMap2, xj6Var2, j10);
                                                        if (lc2.T(jlbVar5) || jlbVar5.megagroup) {
                                                            if (b4()) {
                                                                if (W4()) {
                                                                    this.v = T5(md6.L0(2131754658), "un1", tLObject3);
                                                                } else {
                                                                    this.v = T5(md6.L0(2131754660), "un1", tLObject3);
                                                                }
                                                            } else if (W4()) {
                                                                this.v = md6.L0(2131754490);
                                                            } else {
                                                                this.v = md6.L0(2131754492);
                                                            }
                                                        } else if (W4()) {
                                                            this.v = md6.L0(2131754652);
                                                        } else {
                                                            this.v = md6.L0(2131754654);
                                                        }
                                                    }
                                                }
                                                jlbVar5 = null;
                                                if (lc2.T(jlbVar5)) {
                                                }
                                                if (b4()) {
                                                }
                                            } else if (b9cVar6 instanceof u9c) {
                                                ylc ylcVar16 = a9cVar12.peer_id;
                                                if (ylcVar16 != null) {
                                                    long j11 = ylcVar16.channel_id;
                                                    if (j11 != 0) {
                                                        jlbVar4 = x0(abstractMap2, xj6Var2, j11);
                                                        if (!lc2.T(jlbVar4) && !jlbVar4.megagroup) {
                                                            this.v = md6.L0(2131754653).replace("un2", this.k.action.title);
                                                        } else if (b4()) {
                                                            this.v = T5(md6.L0(2131754659).replace("un2", this.k.action.title), "un1", tLObject3);
                                                        } else {
                                                            this.v = md6.L0(2131754491).replace("un2", this.k.action.title);
                                                        }
                                                    }
                                                }
                                                jlbVar4 = null;
                                                if (!lc2.T(jlbVar4)) {
                                                }
                                                if (b4()) {
                                                }
                                            } else if (b9cVar6 instanceof q9c) {
                                                ylc ylcVar17 = a9cVar12.peer_id;
                                                if (ylcVar17 != null) {
                                                    long j12 = ylcVar17.channel_id;
                                                    if (j12 != 0) {
                                                        jlbVar3 = x0(abstractMap2, xj6Var2, j12);
                                                        if (!lc2.T(jlbVar3) && !jlbVar3.megagroup) {
                                                            this.v = md6.L0(2131754651);
                                                        } else if (b4()) {
                                                            this.v = T5(md6.L0(2131754572), "un1", tLObject3);
                                                        } else {
                                                            this.v = md6.L0(2131754486);
                                                        }
                                                    }
                                                }
                                                jlbVar3 = null;
                                                if (!lc2.T(jlbVar3)) {
                                                }
                                                if (b4()) {
                                                }
                                            } else if (!(b9cVar6 instanceof TLRPC.TL_messageActionTTLChange)) {
                                                String str9 = ", ";
                                                if (b9cVar6 instanceof qbc) {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    ArrayList<ylc> arrayList5 = ((qbc) this.k.action).peers;
                                                    int size2 = arrayList5.size();
                                                    int i12 = 0;
                                                    int i13 = 0;
                                                    int i14 = 0;
                                                    int i15 = 0;
                                                    while (i15 < size2) {
                                                        ylc ylcVar18 = arrayList5.get(i15);
                                                        i15++;
                                                        ylc ylcVar19 = ylcVar18;
                                                        ArrayList<ylc> arrayList6 = arrayList5;
                                                        boolean z18 = ylcVar19 instanceof umc;
                                                        if (z18) {
                                                            str4 = str9;
                                                            str5 = str8;
                                                            tLObject = rd7.w1(i2).b2(Long.valueOf(ylcVar19.user_id));
                                                            if (tLObject == null) {
                                                                tLObject = m2(abstractMap, xj6Var, ylcVar19.user_id);
                                                            }
                                                        } else {
                                                            str4 = str9;
                                                            str5 = str8;
                                                            if (ylcVar19 instanceof smc) {
                                                                tLObject = rd7.w1(i2).O0(Long.valueOf(ylcVar19.chat_id));
                                                                if (tLObject == null) {
                                                                    tLObject = x0(abstractMap2, xj6Var2, ylcVar19.chat_id);
                                                                }
                                                            } else if (ylcVar19 instanceof qmc) {
                                                                tLObject = rd7.w1(i2).O0(Long.valueOf(ylcVar19.channel_id));
                                                                if (tLObject == null) {
                                                                    tLObject = x0(abstractMap2, xj6Var2, ylcVar19.channel_id);
                                                                }
                                                            } else {
                                                                tLObject = null;
                                                            }
                                                        }
                                                        if (z18) {
                                                            i12++;
                                                        } else if (ylcVar19 instanceof smc) {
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
                                                        this.v = md6.J0(i12, "ActionRequestedPeerUserPlural");
                                                    } else if (i13 > 0 && i13 != arrayList4.size()) {
                                                        this.v = md6.J0(i13, "ActionRequestedPeerChannelPlural");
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
                                                        this.v = pm.L2(md6.L0(2131754571), spannableStringBuilder5, str11);
                                                    } else {
                                                        this.v = md6.J0(i14, "ActionRequestedPeerChatPlural");
                                                    }
                                                    w8d b22 = rd7.w1(i2).b2(Long.valueOf(D0()));
                                                    if (b22 == null) {
                                                        b22 = m2(abstractMap, xj6Var, D0());
                                                    }
                                                    this.v = T5(this.v, "un2", b22);
                                                } else if (b9cVar6 instanceof zbc) {
                                                    zbc zbcVar = (zbc) b9cVar6;
                                                    ylc ylcVar20 = a9cVar12.peer_id;
                                                    if (ylcVar20 != null) {
                                                        long j13 = ylcVar20.channel_id;
                                                        if (j13 != 0) {
                                                            jlbVar2 = x0(abstractMap2, xj6Var2, j13);
                                                            if (jlbVar2 != null || jlbVar2.megagroup) {
                                                                j = zbcVar.auto_setting_from;
                                                                if (j == 0) {
                                                                    this.t2 = true;
                                                                    if (j == yhf.h(i2).n) {
                                                                        this.v = pm.X2(md6.Z(2131753813, md6.c0(zbcVar.period)));
                                                                    } else {
                                                                        TLObject tLObject4 = xj6Var != null ? (TLObject) xj6Var.f(zbcVar.auto_setting_from) : null;
                                                                        if (tLObject4 == null && abstractMap != null) {
                                                                            tLObject4 = (TLObject) abstractMap.get(Long.valueOf(zbcVar.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 == null && abstractMap2 != null) {
                                                                            tLObject4 = (TLObject) abstractMap2.get(Long.valueOf(zbcVar.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 == null) {
                                                                            tLObject4 = zbcVar.auto_setting_from > 0 ? rd7.w1(i2).b2(Long.valueOf(zbcVar.auto_setting_from)) : rd7.w1(i2).O0(Long.valueOf(-zbcVar.auto_setting_from));
                                                                        }
                                                                        if (tLObject4 != null) {
                                                                            tLObject3 = tLObject4;
                                                                        }
                                                                        this.v = T5(pm.X2(md6.Z(2131753814, md6.c0(zbcVar.period))), "un1", tLObject3);
                                                                    }
                                                                } else if (zbcVar.period != 0) {
                                                                    boolean b4 = b4();
                                                                    int i17 = zbcVar.period;
                                                                    if (b4) {
                                                                        this.v = md6.Z(2131754530, md6.c0(i17));
                                                                    } else {
                                                                        this.v = T5(md6.Z(2131754534, md6.c0(i17)), "un1", tLObject3);
                                                                    }
                                                                } else if (b4()) {
                                                                    this.v = md6.L0(2131754529);
                                                                } else {
                                                                    this.v = T5(md6.L0(2131754531), "un1", tLObject3);
                                                                }
                                                            } else {
                                                                int i18 = zbcVar.period;
                                                                if (i18 != 0) {
                                                                    this.v = md6.Z(2131754533, md6.c0(i18));
                                                                } else {
                                                                    this.v = md6.L0(2131754532);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    jlbVar2 = null;
                                                    if (jlbVar2 != null) {
                                                    }
                                                    j = zbcVar.auto_setting_from;
                                                    if (j == 0) {
                                                    }
                                                } else if (b9cVar6 instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                                                    long j14 = a9cVar12.date * 1000;
                                                    String valueOf3 = (md6.D0().o0() == null || md6.D0().B0() == null) ? String.valueOf(this.k.date) : md6.Z(2131742030, md6.D0().B0().format(j14), md6.D0().o0().format(j14));
                                                    w8d f = yhf.h(i2).f();
                                                    if (f == null) {
                                                        f = m2(abstractMap, xj6Var, this.k.peer_id.user_id);
                                                    }
                                                    String j15 = f != null ? hif.j(f) : "";
                                                    b9c b9cVar7 = this.k.action;
                                                    this.v = md6.Z(2131747459, j15, valueOf3, b9cVar7.title, b9cVar7.address);
                                                } else if ((b9cVar6 instanceof TLRPC.TL_messageActionUserJoined) || (b9cVar6 instanceof cac)) {
                                                    str = "";
                                                    this.v = md6.Z(2131747579, hif.r(w8dVar));
                                                } else if (b9cVar6 instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                                                    this.v = md6.Z(2131747578, hif.r(w8dVar));
                                                } else if (b9cVar6 instanceof TLRPC.TL_messageEncryptedAction) {
                                                    ypb ypbVar = b9cVar6.encryptedAction;
                                                    if (ypbVar instanceof jqb) {
                                                        if (b4()) {
                                                            this.v = md6.L0(2131754527);
                                                        } else {
                                                            this.v = T5(md6.L0(2131754528), "un1", tLObject3);
                                                        }
                                                    } else if (ypbVar instanceof kqb) {
                                                        kqb kqbVar = (kqb) ypbVar;
                                                        if (kqbVar.ttl_seconds != 0) {
                                                            if (b4()) {
                                                                this.v = md6.Z(2131748191, md6.c0(kqbVar.ttl_seconds));
                                                            } else {
                                                                this.v = md6.Z(2131748192, hif.j(w8dVar), md6.c0(kqbVar.ttl_seconds));
                                                            }
                                                        } else if (b4()) {
                                                            this.v = md6.L0(2131748189);
                                                        } else {
                                                            this.v = md6.Z(2131748190, hif.j(w8dVar));
                                                        }
                                                    }
                                                } else if (b9cVar6 instanceof sbc) {
                                                    if (b4()) {
                                                        this.v = md6.L0(2131754527);
                                                    } else {
                                                        this.v = T5(md6.L0(2131754528), "un1", tLObject3);
                                                    }
                                                } else if (b9cVar6 instanceof TLRPC.TL_messageActionCreatedBroadcastList) {
                                                    this.v = md6.L0(2131742085);
                                                } else if (b9cVar6 instanceof j9c) {
                                                    ylc ylcVar21 = a9cVar12.peer_id;
                                                    if (ylcVar21 != null) {
                                                        long j16 = ylcVar21.channel_id;
                                                        if (j16 != 0) {
                                                            jlbVar = x0(abstractMap2, xj6Var2, j16);
                                                            if (lc2.T(jlbVar) || !jlbVar.megagroup) {
                                                                this.v = md6.L0(2131754650);
                                                            } else {
                                                                this.v = md6.L0(2131754648);
                                                            }
                                                        }
                                                    }
                                                    jlbVar = null;
                                                    if (lc2.T(jlbVar)) {
                                                    }
                                                    this.v = md6.L0(2131754650);
                                                } else if (b9cVar6 instanceof z9c) {
                                                    this.v = md6.L0(2131754596);
                                                } else if (b9cVar6 instanceof k9c) {
                                                    this.v = md6.L0(2131754596);
                                                } else if (b9cVar6 instanceof mbc) {
                                                    r0(w8dVar == null ? x0(abstractMap2, xj6Var2, a9cVar12.peer_id.channel_id) : null, w8dVar);
                                                } else if (b9cVar6 instanceof vac) {
                                                    this.v = md6.L0(2131748936);
                                                } else if (b9cVar6 instanceof qcc) {
                                                    this.v = md6.L0(2131743374);
                                                    qcc qccVar = (qcc) this.k.action;
                                                    yvb yvbVar = new yvb();
                                                    yvbVar.icon_emoji_id = qccVar.icon_emoji_id;
                                                    yvbVar.title = qccVar.title;
                                                    yvbVar.icon_color = qccVar.icon_color;
                                                    this.w = pm.L2(md6.L0(2131743352), dp4.j(yvbVar, null, null), "%s");
                                                } else if (b9cVar6 instanceof rcc) {
                                                    rcc rccVar = (rcc) b9cVar6;
                                                    if (w8dVar != null) {
                                                        str3 = wu2.o(w8dVar.first_name, w8dVar.last_name);
                                                    } else if (jlbVar10 != null) {
                                                        str3 = jlbVar10.title;
                                                        w8dVar = jlbVar10;
                                                    } else {
                                                        str3 = null;
                                                        w8dVar = null;
                                                    }
                                                    String trim = str3 != null ? str3.trim() : "DELETED";
                                                    b9c b9cVar8 = this.k.action;
                                                    int i19 = b9cVar8.flags;
                                                    if ((i19 & 8) > 0) {
                                                        if (((rcc) b9cVar8).hidden) {
                                                            this.v = T5(md6.L0(2131743370), "%s", w8dVar);
                                                            this.w = md6.L0(2131743371);
                                                        } else {
                                                            this.v = T5(md6.L0(2131743356), "%s", w8dVar);
                                                            this.w = md6.L0(2131743357);
                                                        }
                                                    } else if ((i19 & 4) > 0) {
                                                        if (((rcc) b9cVar8).closed) {
                                                            this.v = T5(md6.L0(2131743377), "%s", w8dVar);
                                                            this.w = md6.L0(2131743378);
                                                        } else {
                                                            this.v = T5(md6.L0(2131743358), "%s", w8dVar);
                                                            this.w = md6.L0(2131743359);
                                                        }
                                                    } else if ((i19 & 2) != 0) {
                                                        int i20 = i19 & 1;
                                                        Drawable[] drawableArr = this.j2;
                                                        if (i20 != 0) {
                                                            yvb yvbVar2 = new yvb();
                                                            yvbVar2.icon_emoji_id = rccVar.icon_emoji_id;
                                                            yvbVar2.title = rccVar.title;
                                                            yvbVar2.icon_color = ap4.k[0];
                                                            CharSequence j17 = dp4.j(yvbVar2, null, drawableArr);
                                                            this.v = pm.L2(pm.L2(md6.L0(2131743380), trim, "%1$s"), j17, "%2$s");
                                                            this.w = md6.L0(2131743362);
                                                            this.x = pm.L2(md6.L0(2131743379), j17, "%s");
                                                        } else {
                                                            yvb yvbVar3 = new yvb();
                                                            yvbVar3.icon_emoji_id = rccVar.icon_emoji_id;
                                                            str = "";
                                                            yvbVar3.title = str;
                                                            yvbVar3.icon_color = ap4.k[0];
                                                            CharSequence j18 = dp4.j(yvbVar3, null, drawableArr);
                                                            this.v = pm.L2(pm.L2(md6.L0(2131743368), trim, "%1$s"), j18, "%2$s");
                                                            this.w = md6.L0(2131743369);
                                                            this.x = pm.L2(md6.L0(2131743367), j18, "%s");
                                                        }
                                                    } else {
                                                        str = "";
                                                        if ((i19 & 1) != 0) {
                                                            this.v = pm.L2(pm.L2(md6.L0(2131743361), trim, "%1$s"), rccVar.title, "%2$s");
                                                            this.w = md6.L0(2131743362);
                                                            this.x = pm.L2(md6.L0(2131743360), rccVar.title, "%s");
                                                        }
                                                    }
                                                } else {
                                                    str = "";
                                                    if (b9cVar6 instanceof fac) {
                                                        n0(w8dVar);
                                                    } else if (b9cVar6 instanceof bac) {
                                                        bac bacVar = (bac) b9cVar6;
                                                        if (c4()) {
                                                            this.v = md6.L0(2131751749);
                                                        } else if (bacVar.missed) {
                                                            this.v = md6.L0(2131751753);
                                                        } else {
                                                            this.v = md6.L0(2131751754);
                                                        }
                                                        int i21 = bacVar.duration;
                                                        if (i21 > 0) {
                                                            String o = md6.o(i21);
                                                            String Z = md6.Z(2131752550, this.v, o);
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
                                                                spannableString4.setSpan(new wef(Typeface.DEFAULT), indexOf4, length, 0);
                                                                this.v = spannableString4;
                                                            }
                                                        }
                                                    } else if (b9cVar6 instanceof lbc) {
                                                        lbc lbcVar = (lbc) b9cVar6;
                                                        boolean z19 = lbcVar.reason instanceof cnc;
                                                        if (D3() && this.k.from_id.user_id == yhf.h(i2).e()) {
                                                            boolean z20 = lbcVar.video;
                                                            if (z19) {
                                                                if (z20) {
                                                                    this.v = md6.L0(2131752551);
                                                                } else {
                                                                    this.v = md6.L0(2131752558);
                                                                }
                                                            } else if (z20) {
                                                                this.v = md6.L0(2131752552);
                                                            } else {
                                                                this.v = md6.L0(2131752559);
                                                            }
                                                        } else if (!z19) {
                                                            boolean z21 = lbcVar.reason instanceof zmc;
                                                            boolean z22 = lbcVar.video;
                                                            if (z21) {
                                                                if (z22) {
                                                                    this.v = md6.L0(2131752554);
                                                                } else {
                                                                    this.v = md6.L0(2131752561);
                                                                }
                                                            } else if (z22) {
                                                                this.v = md6.L0(2131752556);
                                                            } else {
                                                                this.v = md6.L0(2131752563);
                                                            }
                                                        } else if (lbcVar.video) {
                                                            this.v = md6.L0(2131752553);
                                                        } else {
                                                            this.v = md6.L0(2131752560);
                                                        }
                                                        int i22 = lbcVar.duration;
                                                        if (i22 > 0) {
                                                            String o2 = md6.o(i22);
                                                            String Z2 = md6.Z(2131752550, this.v, o2);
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
                                                                spannableString5.setSpan(new wef(Typeface.DEFAULT), indexOf5, length2, 0);
                                                                this.v = spannableString5;
                                                            }
                                                        }
                                                    } else if (b9cVar6 instanceof hbc) {
                                                        q0(m2(abstractMap, xj6Var, D0()), false);
                                                    } else if (b9cVar6 instanceof ibc) {
                                                        q0(m2(abstractMap, xj6Var, D0()), true);
                                                    } else {
                                                        boolean z23 = b9cVar6 instanceof e9c;
                                                        if (z23) {
                                                            e9c e9cVar = (e9c) b9cVar6;
                                                            String str16 = e9cVar.domain;
                                                            bgb bgbVar = e9cVar.app;
                                                            if (e9cVar.from_request) {
                                                                this.v = md6.L0(2131754679);
                                                            } else if (bgbVar != null) {
                                                                String str17 = bgbVar.title;
                                                                if (str17 == null) {
                                                                    str17 = str;
                                                                }
                                                                String L05 = md6.L0(2131754680);
                                                                int indexOf6 = L05.indexOf("%1$s");
                                                                SpannableString spannableString6 = new SpannableString(String.format(L05, str17));
                                                                w8d m221 = m2(abstractMap, xj6Var, D0());
                                                                if (indexOf6 >= 0 && m221 != null && (p2 = hif.p(m221)) != null) {
                                                                    StringBuilder sb4 = new StringBuilder("https://");
                                                                    s98.r(sb4, rd7.w1(i2).S2, "/", p2, "/");
                                                                    sb4.append(bgbVar.short_name);
                                                                    spannableString6.setSpan(new eff(sb4.toString()), indexOf6, str17.length() + indexOf6, 33);
                                                                }
                                                                this.v = spannableString6;
                                                            } else {
                                                                if (str16 == null) {
                                                                    str16 = str;
                                                                }
                                                                String L06 = md6.L0(2131754681);
                                                                int indexOf7 = L06.indexOf("%1$s");
                                                                SpannableString spannableString7 = new SpannableString(String.format(L06, str16));
                                                                if (indexOf7 >= 0 && !TextUtils.isEmpty(str16)) {
                                                                    spannableString7.setSpan(new eff("http://".concat(str16)), indexOf7, str16.length() + indexOf7, 33);
                                                                }
                                                                this.v = spannableString7;
                                                            }
                                                        } else if ((b9cVar6 instanceof c9c) || (z23 && ((e9c) b9cVar6).attach_menu)) {
                                                            this.v = md6.L0(2131754682);
                                                        } else if (b9cVar6 instanceof ubc) {
                                                            ubc ubcVar = (ubc) b9cVar6;
                                                            StringBuilder sb5 = new StringBuilder();
                                                            int size3 = ubcVar.types.size();
                                                            for (int i23 = 0; i23 < size3; i23++) {
                                                                kuc kucVar = ubcVar.types.get(i23);
                                                                if (sb5.length() > 0) {
                                                                    sb5.append(", ");
                                                                }
                                                                if (kucVar == kuc.s) {
                                                                    sb5.append(md6.L0(2131754669));
                                                                } else if (kucVar == kuc.d) {
                                                                    sb5.append(md6.L0(2131754675));
                                                                } else if (kucVar == kuc.a) {
                                                                    sb5.append(md6.L0(2131754678));
                                                                } else if (kucVar == kuc.r) {
                                                                    sb5.append(md6.L0(2131754674));
                                                                } else if (kucVar == kuc.h) {
                                                                    sb5.append(md6.L0(2131754671));
                                                                } else if (kucVar == kuc.c) {
                                                                    sb5.append(md6.L0(2131754676));
                                                                } else if (kucVar == kuc.e) {
                                                                    sb5.append(md6.L0(2131754673));
                                                                } else if (kucVar == kuc.y) {
                                                                    sb5.append(md6.L0(2131754666));
                                                                } else if (kucVar == kuc.b) {
                                                                    sb5.append(md6.L0(2131754677));
                                                                } else if (kucVar == kuc.w) {
                                                                    sb5.append(md6.L0(2131754668));
                                                                } else if (kucVar == kuc.f) {
                                                                    sb5.append(md6.L0(2131754672));
                                                                } else if (kucVar == kuc.n) {
                                                                    sb5.append(md6.L0(2131754670));
                                                                } else if (kucVar == kuc.x) {
                                                                    sb5.append(md6.L0(2131754667));
                                                                }
                                                            }
                                                            ylc ylcVar22 = this.k.peer_id;
                                                            this.v = md6.Z(2131754665, hif.j(ylcVar22 != null ? m2(abstractMap, xj6Var, ylcVar22.user_id) : null), sb5.toString());
                                                        } else if (b9cVar6 instanceof ucc) {
                                                            this.v = md6.Z(2131754662, ((ucc) b9cVar6).text);
                                                        } else if (b9cVar6 instanceof vbc) {
                                                            job jobVar = ((vbc) b9cVar6).theme;
                                                            CharSequence q = dj0.q(jobVar);
                                                            if (q != null && (jobVar instanceof lob)) {
                                                                CharSequence spannableStringBuilder6 = new SpannableStringBuilder(q);
                                                                dj0.n(((lob) jobVar).gift);
                                                                q = spannableStringBuilder6;
                                                            }
                                                            String j19 = hif.j(w8dVar);
                                                            boolean z24 = w8dVar == null && jlbVar10 != null;
                                                            if (z24) {
                                                                j19 = jlbVar10.title;
                                                            }
                                                            boolean D2 = hif.D(w8dVar);
                                                            if (TextUtils.isEmpty(q)) {
                                                                this.v = D2 ? md6.U(2131752124, new Object[0]) : md6.U(z24 ? 2131752211 : 2131752125, j19, q);
                                                            } else {
                                                                this.v = D2 ? md6.U(2131752127, q) : md6.U(z24 ? 2131752212 : 2131752128, j19, q);
                                                            }
                                                        } else if (b9cVar6 instanceof x9c) {
                                                            if (hif.D(w8dVar)) {
                                                                this.v = lc2.U(i2, this.k.peer_id.channel_id) ? md6.L0(2131745702) : md6.L0(2131745698);
                                                            } else {
                                                                this.v = T5(md6.L0(2131743122), "un1", tLObject3);
                                                            }
                                                        } else if (b9cVar6 instanceof dbc) {
                                                            dbc dbcVar = (dbc) b9cVar6;
                                                            if (!lc2.T(jlbVar10) || jlbVar10 == null || !jlbVar10.broadcast) {
                                                                boolean c4 = c4();
                                                                long j20 = dbcVar.stars;
                                                                if (c4) {
                                                                    this.v = md6.I((int) j20, "PaidMessagesPriceUpdatedOut");
                                                                } else {
                                                                    this.v = T5(md6.I((int) j20, "PaidMessagesPriceUpdated"), "un1", tLObject3);
                                                                }
                                                            } else if ((dbcVar.flags & 1) != 0) {
                                                                long j21 = dbcVar.stars;
                                                                if (j21 > 0) {
                                                                    this.v = T5(md6.I((int) j21, "PostSuggestionsPriceUpdated"), "un1", tLObject3);
                                                                } else {
                                                                    this.v = T5(md6.L0(2131746621), "un1", tLObject3);
                                                                }
                                                            } else {
                                                                this.v = T5(md6.L0(2131746622), "un1", tLObject3);
                                                            }
                                                        } else if (b9cVar6 instanceof cbc) {
                                                            if (c4()) {
                                                                a9c a9cVar13 = this.k;
                                                                ylc ylcVar23 = a9cVar13.saved_peer_id;
                                                                this.v = T5(md6.L0(2131747718), "un1", ylcVar23 != null ? m2(abstractMap, xj6Var, pth.n(ylcVar23)) : m2(abstractMap, xj6Var, pth.n(a9cVar13.peer_id)));
                                                            } else {
                                                                this.v = T5(md6.L0(2131747719), "un1", tLObject3);
                                                            }
                                                        } else if (b9cVar6 instanceof fbc) {
                                                            fbc fbcVar = (fbc) b9cVar6;
                                                            if (c4()) {
                                                                a9c a9cVar14 = this.k;
                                                                ylc ylcVar24 = a9cVar14.saved_peer_id;
                                                                this.v = T5(md6.I((int) fbcVar.stars, "PaidMessagesRefundedOut"), "un1", ylcVar24 != null ? m2(abstractMap, xj6Var, pth.n(ylcVar24)) : m2(abstractMap, xj6Var, pth.n(a9cVar14.peer_id)));
                                                            } else {
                                                                this.v = T5(md6.I((int) fbcVar.stars, "PaidMessagesRefunded"), "un1", tLObject3);
                                                            }
                                                        } else if (b9cVar6 instanceof pcc) {
                                                            pcc pccVar = (pcc) b9cVar6;
                                                            boolean isEmpty2 = pccVar.completed.isEmpty();
                                                            int intValue = !pccVar.completed.isEmpty() ? pccVar.completed.get(0).intValue() : !pccVar.incompleted.isEmpty() ? pccVar.incompleted.get(0).intValue() : 0;
                                                            n57 n57Var = this.C;
                                                            if (n57Var != null && (s1(n57Var.k) instanceof efc)) {
                                                                efc efcVar2 = (efc) s1(this.C.k);
                                                                for (int i24 = 0; i24 < efcVar2.todo.list.size(); i24++) {
                                                                    t1dVar = efcVar2.todo.list.get(i24);
                                                                    if (t1dVar.id == intValue) {
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            t1dVar = null;
                                                            if (t1dVar != null) {
                                                                eve.M();
                                                                Spannable h0 = h0(t1dVar);
                                                                if (c4()) {
                                                                    this.v = md6.U(!isEmpty2 ? 2131743411 : 2131743407, h0);
                                                                } else {
                                                                    this.v = T5(md6.U(!isEmpty2 ? 2131743412 : 2131743408, h0), "un1", tLObject3);
                                                                }
                                                            } else if (c4()) {
                                                                this.v = md6.L0(!isEmpty2 ? 2131743410 : 2131743406);
                                                            } else {
                                                                this.v = T5(md6.L0(!isEmpty2 ? 2131743409 : 2131743405), "un1", tLObject3);
                                                            }
                                                        } else if (b9cVar6 instanceof occ) {
                                                            occ occVar = (occ) b9cVar6;
                                                            boolean c42 = c4();
                                                            ArrayList<t1d> arrayList7 = occVar.list;
                                                            if (c42) {
                                                                int size4 = arrayList7.size();
                                                                ArrayList<t1d> arrayList8 = occVar.list;
                                                                if (size4 == 1) {
                                                                    this.v = md6.U(2131743447, h0(arrayList8.get(0)));
                                                                } else {
                                                                    int size5 = arrayList8.size();
                                                                    ArrayList<t1d> arrayList9 = occVar.list;
                                                                    if (size5 == 2) {
                                                                        this.v = md6.U(2131743443, h0(arrayList9.get(0)), h0(occVar.list.get(1)));
                                                                    } else {
                                                                        int size6 = arrayList9.size();
                                                                        ArrayList<t1d> arrayList10 = occVar.list;
                                                                        if (size6 == 3) {
                                                                            this.v = md6.U(2131743445, h0(arrayList10.get(0)), h0(occVar.list.get(1)), h0(occVar.list.get(2)));
                                                                        } else if (arrayList10.size() >= 4) {
                                                                            this.v = md6.F("TodoAddedMoreTasksOut", occVar.list.size() - 3, h0(occVar.list.get(0)), h0(occVar.list.get(1)), h0(occVar.list.get(2)));
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                int size7 = arrayList7.size();
                                                                ArrayList<t1d> arrayList11 = occVar.list;
                                                                if (size7 == 1) {
                                                                    this.v = T5(md6.U(2131743448, h0(arrayList11.get(0))), "un1", tLObject3);
                                                                } else {
                                                                    int size8 = arrayList11.size();
                                                                    ArrayList<t1d> arrayList12 = occVar.list;
                                                                    if (size8 == 2) {
                                                                        this.v = T5(md6.U(2131743444, h0(arrayList12.get(0)), h0(occVar.list.get(1))), "un1", tLObject3);
                                                                    } else {
                                                                        int size9 = arrayList12.size();
                                                                        ArrayList<t1d> arrayList13 = occVar.list;
                                                                        if (size9 == 3) {
                                                                            this.v = T5(md6.U(2131743446, h0(arrayList13.get(0)), h0(occVar.list.get(1)), h0(occVar.list.get(2))), "un1", tLObject3);
                                                                        } else if (arrayList13.size() >= 4) {
                                                                            this.v = T5(md6.F("TodoAddedMoreTasks", occVar.list.size() - 3, h0(occVar.list.get(0)), h0(occVar.list.get(1)), h0(occVar.list.get(2))), "un1", tLObject3);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else if (b9cVar6 instanceof lcc) {
                                                            String h4 = dp4.h(i2, pth.n(a9cVar12.peer_id));
                                                            if (h4 == null) {
                                                                jlb x07 = x0(abstractMap2, xj6Var2, -pth.n(this.k.peer_id));
                                                                if (x07 != null) {
                                                                    long j22 = x07.linked_monoforum_id;
                                                                    if (j22 != 0 && (x02 = x0(abstractMap2, xj6Var2, j22)) != null) {
                                                                        x07 = x02;
                                                                    }
                                                                }
                                                                h4 = pth.G(null, null, x07);
                                                            }
                                                            this.v = t0(h4, pth.l(m2(abstractMap, xj6Var, pth.n(this.k.saved_peer_id))));
                                                        } else if (b9cVar6 instanceof dcc) {
                                                            dcc dccVar = (dcc) b9cVar6;
                                                            this.v = ew7.o(a9cVar12) ? ew7.q(dccVar) : ew7.t(dccVar);
                                                        } else {
                                                            boolean z25 = b9cVar6 instanceof ecc;
                                                            xk xkVar2 = xk.a;
                                                            if (z25) {
                                                                ecc eccVar = (ecc) b9cVar6;
                                                                wk n8 = wk.n(eccVar.price);
                                                                StringBuilder sb6 = new StringBuilder();
                                                                sb6.append(eccVar.gift.title);
                                                                sb6.append(" #");
                                                                String n9 = tm6.n(eccVar.gift.num, ',', sb6);
                                                                String t = pth.t(m2(abstractMap, xj6Var, pth.n(this.k.peer_id)));
                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                                                spannableStringBuilder7.append((CharSequence) pm.X2(md6.Z(n8.a == xkVar2 ? b4() ? 2131749569 : 2131749572 : b4() ? 2131749563 : 2131749566, t, n8.d(), n9)));
                                                                this.v = spannableStringBuilder7;
                                                            } else if (b9cVar6 instanceof h9c) {
                                                                h9c h9cVar = (h9c) b9cVar6;
                                                                long n10 = pth.n(a9cVar12.peer_id);
                                                                long n11 = pth.n(this.k.from_id);
                                                                boolean z26 = n10 < 0 && lc2.V(x0(abstractMap2, xj6Var2, -n10));
                                                                boolean z27 = n10 > 0;
                                                                String t2 = pth.t(x0(abstractMap2, xj6Var2, h9cVar.community_id));
                                                                String t3 = n11 > 0 ? pth.t(m2(abstractMap, xj6Var, n11)) : pth.t(x0(abstractMap2, xj6Var2, -n11));
                                                                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                                spannableStringBuilder8.append((CharSequence) noh.a(this, t2, t3, z26, z27));
                                                                this.v = spannableStringBuilder8;
                                                            } else if (b9cVar6 instanceof fcc) {
                                                                fcc fccVar = (fcc) b9cVar6;
                                                                wk n12 = wk.n(fccVar.price);
                                                                StringBuilder sb7 = new StringBuilder();
                                                                sb7.append(fccVar.gift.title);
                                                                sb7.append(" #");
                                                                String n13 = tm6.n(fccVar.gift.num, ',', sb7);
                                                                String t4 = pth.t(m2(abstractMap, xj6Var, pth.n(this.k.peer_id)));
                                                                String d = n12.d();
                                                                boolean z28 = fccVar.expired;
                                                                xk xkVar3 = n12.a;
                                                                this.v = pm.X2(md6.Z(z28 ? xkVar3 == xkVar2 ? b4() ? 2131749570 : 2131749571 : b4() ? 2131749564 : 2131749565 : xkVar3 == xkVar2 ? b4() ? 2131749567 : 2131749568 : b4() ? 2131749561 : 2131749562, t4, d, n13));
                                                            } else if (b9cVar6 instanceof nbc) {
                                                                nbc nbcVar = (nbc) b9cVar6;
                                                                if (b4()) {
                                                                    this.v = md6.U(2131746710, i0(nbcVar.answer.text, c4()));
                                                                } else {
                                                                    this.v = md6.U(2131746711, pth.t(m2(abstractMap, xj6Var, pth.n(this.k.from_id))), i0(nbcVar.answer.text, c4()));
                                                                }
                                                            } else if (b9cVar6 instanceof obc) {
                                                                obc obcVar = (obc) b9cVar6;
                                                                if (b4()) {
                                                                    this.v = md6.U(2131746693, i0(obcVar.answer.text, c4()));
                                                                } else {
                                                                    this.v = md6.U(2131746694, pth.t(m2(abstractMap, xj6Var, pth.n(this.k.from_id))), i0(obcVar.answer.text, c4()));
                                                                }
                                                            } else if (b9cVar6 instanceof bbc) {
                                                                bbc bbcVar = (bbc) b9cVar6;
                                                                boolean z29 = bbcVar.new_value;
                                                                if (z29 == bbcVar.prev_value) {
                                                                    this.v = md6.L0(z29 ? 2131751349 : 2131751348);
                                                                } else if (b4()) {
                                                                    this.v = md6.L0(bbcVar.new_value ? 2131751347 : 2131751071);
                                                                } else {
                                                                    this.v = md6.Z(bbcVar.new_value ? 2131751350 : 2131751072, pth.t(m2(abstractMap, xj6Var, pth.n(this.k.peer_id))));
                                                                }
                                                            } else if (b9cVar6 instanceof abc) {
                                                                String t5 = pth.t(m2(abstractMap, xj6Var, pth.n(a9cVar12.peer_id)));
                                                                if (((abc) b9cVar6).new_value) {
                                                                    this.v = b4() ? md6.L0(2131744904) : pm.X2(md6.Z(2131744905, t5));
                                                                } else {
                                                                    this.v = b4() ? md6.L0(2131744893) : pm.X2(md6.Z(2131744894, t5));
                                                                }
                                                            } else if (b9cVar6 instanceof rac) {
                                                                rac racVar = (rac) b9cVar6;
                                                                w8d m222 = m2(abstractMap, xj6Var, pth.n(a9cVar12.peer_id));
                                                                if (b4()) {
                                                                    this.v = T5(pm.X2(md6.Z(2131742554, c.x(racVar.amount))), "un1", m222);
                                                                } else if (!hif.C(pth.n(this.k.peer_id)) || TextUtils.isEmpty(racVar.onramp_provider_name)) {
                                                                    boolean C = hif.C(pth.n(this.k.peer_id));
                                                                    long j23 = racVar.amount;
                                                                    if (C) {
                                                                        this.v = pm.X2(md6.Z(2131742555, c.x(j23)));
                                                                    } else {
                                                                        this.v = T5(pm.X2(md6.Z(2131742557, c.x(j23))), "un1", tLObject3);
                                                                    }
                                                                } else {
                                                                    this.v = pm.X2(md6.Z(2131742556, c.x(racVar.amount), y33.d(racVar.onramp_provider_name, Locale.getDefault())));
                                                                }
                                                                if (b4()) {
                                                                    this.w = pm.X2(md6.Z(2131742553, c.x(racVar.amount)));
                                                                } else if (!hif.C(pth.n(this.k.peer_id)) || TextUtils.isEmpty(racVar.onramp_provider_name)) {
                                                                    boolean C2 = hif.C(pth.n(this.k.peer_id));
                                                                    long j24 = racVar.amount;
                                                                    if (C2) {
                                                                        this.w = pm.X2(md6.Z(2131742555, c.x(j24)));
                                                                    } else {
                                                                        this.w = pm.X2(md6.Z(2131742557, c.x(j24)).replace("un1", str).trim());
                                                                    }
                                                                } else {
                                                                    this.w = pm.X2(md6.Z(2131742556, c.x(racVar.amount), y33.d(racVar.onramp_provider_name, Locale.getDefault())));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (b9cVar6.ttl != 0) {
                                                if (b4()) {
                                                    this.v = md6.Z(2131748191, md6.c0(this.k.action.ttl));
                                                } else {
                                                    this.v = md6.Z(2131748192, hif.j(w8dVar), md6.c0(this.k.action.ttl));
                                                }
                                            } else if (b4()) {
                                                this.v = md6.L0(2131748189);
                                            } else {
                                                this.v = md6.Z(2131748190, hif.j(w8dVar));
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
            w8dVar = null;
        }
        x0 = null;
        if (w8dVar == null) {
        }
        this.t2 = false;
        this.h1 = false;
        a9c a9cVar15 = this.k;
        z = a9cVar15 instanceof ogc;
        int i25 = this.K1;
        if (z) {
        }
        if (this.v == null) {
        }
        this.X2 = null;
        this.t3 = null;
        this.u3 = null;
    }

    public boolean s(boolean z, jlb jlbVar) {
        a9c a9cVar;
        boolean K4 = K4();
        int i = this.K1;
        if (K4 && (a9cVar = this.k) != null && a9cVar.dialog_id == yhf.h(i).e()) {
            return true;
        }
        return (this.T == 0 && this.R0 == null && r(i, z, this.k, jlbVar)) || q3(this.k);
    }

    public final void s0(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        prc prcVar;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        boolean B2 = B2();
        a9c a9cVar = this.k;
        if (B2) {
            bec becVar = (bec) a9cVar.media.extended_media.get(0);
            if (z) {
                s6(this.p0, Collections.singletonList(becVar.thumb));
            } else {
                this.p0 = new ArrayList(Collections.singletonList(becVar.thumb));
            }
            this.n0 = this.k;
            if (this.I1 == null) {
                R();
                return;
            }
            return;
        }
        if (a9cVar instanceof ogc) {
            b9c b9cVar = a9cVar.action;
            if (b9cVar instanceof t9c) {
                TLRPC.Photo photo = b9cVar.photo;
                if (z) {
                    ArrayList arrayList12 = this.p0;
                    if (arrayList12 != null && !arrayList12.isEmpty()) {
                        for (int i = 0; i < this.p0.size(); i++) {
                            qnc qncVar = (qnc) this.p0.get(i);
                            int i2 = 0;
                            while (true) {
                                if (i2 < photo.sizes.size()) {
                                    qnc qncVar2 = photo.sizes.get(i2);
                                    if (!(qncVar2 instanceof vnc) && qncVar2.type.equals(qncVar.type)) {
                                        qncVar.location = qncVar2.location;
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
                        TLRPC.FileLocation fileLocation = ((qnc) this.p0.get(i3)).location;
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
        if (s1(a9cVar) == null || (s1(this.k) instanceof nec)) {
            a9c a9cVar2 = this.k;
            if (a9cVar2 != null && (prcVar = a9cVar2.rich_message) != null) {
                dsb b0 = b0(prcVar, voe.b(prcVar.blocks));
                prc prcVar2 = this.k.rich_message;
                TLRPC.Photo X = prcVar2 != null ? X(prcVar2, voe.b(prcVar2.blocks)) : null;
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
            fec fecVar = this.a1;
            if (fecVar == null) {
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
            TLRPC.Photo photo2 = fecVar.photo;
            dsb dsbVar = fecVar.document;
            if (photo2 != null) {
                if (!z || (arrayList3 = this.p0) == null) {
                    this.p0 = new ArrayList(photo2.sizes);
                } else if (!arrayList3.isEmpty()) {
                    s6(this.p0, photo2.sizes);
                }
                this.n0 = photo2;
                return;
            }
            if (dsbVar == null || !k3(dsbVar)) {
                return;
            }
            if (z) {
                ArrayList arrayList16 = this.p0;
                if (arrayList16 != null && !arrayList16.isEmpty()) {
                    s6(this.p0, dsbVar.thumbs);
                }
            } else {
                ArrayList arrayList17 = new ArrayList();
                this.p0 = arrayList17;
                arrayList17.addAll(dsbVar.thumbs);
            }
            this.n0 = dsbVar;
            return;
        }
        boolean z2 = s1(this.k) instanceof zec;
        a9c a9cVar3 = this.k;
        if (z2) {
            TLRPC.Photo photo3 = s1(a9cVar3).photo;
            if (z && ((arrayList10 = this.p0) == null || arrayList10.size() == photo3.sizes.size())) {
                ArrayList arrayList18 = this.p0;
                if (arrayList18 != null && !arrayList18.isEmpty()) {
                    for (int i4 = 0; i4 < this.p0.size(); i4++) {
                        qnc qncVar3 = (qnc) this.p0.get(i4);
                        if (qncVar3 != null) {
                            int i5 = 0;
                            while (true) {
                                if (i5 >= photo3.sizes.size()) {
                                    break;
                                }
                                qnc qncVar4 = photo3.sizes.get(i5);
                                if (qncVar4 != null && !(qncVar4 instanceof vnc)) {
                                    if (qncVar4.type.equals(qncVar3.type)) {
                                        qncVar3.location = qncVar4.location;
                                        break;
                                    } else if ("s".equals(qncVar3.type) && (qncVar4 instanceof znc)) {
                                        this.p0.set(i4, qncVar4);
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
        boolean z4 = s1(a9cVar3) instanceof kec;
        a9c a9cVar4 = this.k;
        if (z4) {
            TLRPC.Photo photo4 = ((kec) s1(a9cVar4)).video_cover;
            if (photo4 == null) {
                dsb L0 = L0();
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
                        qnc qncVar5 = (qnc) this.p0.get(i6);
                        if (qncVar5 != null) {
                            int i7 = 0;
                            while (true) {
                                if (i7 >= photo4.sizes.size()) {
                                    break;
                                }
                                qnc qncVar6 = photo4.sizes.get(i7);
                                if (qncVar6 != null && !(qncVar6 instanceof vnc)) {
                                    if (qncVar6.type.equals(qncVar5.type)) {
                                        qncVar5.location = qncVar6.location;
                                        break;
                                    } else if ("s".equals(qncVar5.type) && (qncVar6 instanceof znc)) {
                                        this.p0.set(i6, qncVar6);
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
        boolean z5 = s1(a9cVar4) instanceof oec;
        a9c a9cVar5 = this.k;
        if (!z5) {
            if (s1(a9cVar5) instanceof ifc) {
                TLRPC.Photo photo5 = s1(this.k).webpage.photo;
                dsb dsbVar2 = s1(this.k).webpage.document;
                if (photo5 != null) {
                    if (!z || (arrayList5 = this.p0) == null) {
                        this.p0 = new ArrayList(photo5.sizes);
                    } else if (!arrayList5.isEmpty()) {
                        s6(this.p0, photo5.sizes);
                    }
                    this.n0 = photo5;
                    return;
                }
                if (dsbVar2 == null || !k3(dsbVar2)) {
                    return;
                }
                if (z) {
                    ArrayList arrayList21 = this.p0;
                    if (arrayList21 != null && !arrayList21.isEmpty()) {
                        s6(this.p0, dsbVar2.thumbs);
                    }
                } else {
                    ArrayList arrayList22 = new ArrayList();
                    this.p0 = arrayList22;
                    arrayList22.addAll(dsbVar2.thumbs);
                }
                this.n0 = dsbVar2;
                return;
            }
            return;
        }
        dsb dsbVar3 = s1(a9cVar5).game.document;
        if (dsbVar3 != null && k3(dsbVar3)) {
            if (z) {
                ArrayList arrayList23 = this.p0;
                if (arrayList23 != null && !arrayList23.isEmpty()) {
                    s6(this.p0, dsbVar3.thumbs);
                }
            } else {
                ArrayList arrayList24 = new ArrayList();
                this.p0 = arrayList24;
                arrayList24.addAll(dsbVar3.thumbs);
            }
            this.n0 = dsbVar3;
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
        h1d h1dVar;
        a9c a9cVar = this.k;
        if (a9cVar == null || (str = a9cVar.voiceTranscription) == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            String str2 = (!this.M2 || (h1dVar = this.k.translatedVoiceTranscription) == null) ? this.k.voiceTranscription : h1dVar.text;
            return !TextUtils.isEmpty(str2) ? lw3.m(str2, eve.i2.getFontMetricsInt(), false, null, 0) : str2;
        }
        SpannableString spannableString = new SpannableString(md6.M0(2131747664, null));
        spannableString.setSpan(new yk2((byte) 3), 0, spannableString.length(), 33);
        return spannableString;
    }

    public final boolean s4() {
        a9c a9cVar;
        agc agcVar;
        n57 n57Var = this.C;
        return ((n57Var != null && (n57Var.k instanceof mgc)) || (agcVar = (a9cVar = this.k).reply_to) == null || agcVar.story_id == 0 || (a9cVar.flags & 8) == 0) ? false : true;
    }

    public final boolean s5() {
        return (s1(this.k) instanceof ifc) && s1(this.k).webpage != null && !TextUtils.isEmpty(s1(this.k).webpage.embed_url) && "YouTube".equals(s1(this.k).webpage.site_name);
    }

    public final boolean t() {
        if (!y4() && !s3(this.k)) {
            if (s1(this.k) instanceof zec) {
                return true;
            }
            if (s1(this.k) instanceof kec) {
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
        lcc lccVar;
        boolean z;
        boolean z2;
        a9c a9cVar;
        a9c a9cVar2 = this.k;
        if (a9cVar2 != null) {
            b9c b9cVar = a9cVar2.action;
            if (b9cVar instanceof lcc) {
                lccVar = (lcc) b9cVar;
                if (lccVar != null) {
                    return null;
                }
                wk m = wk.m(lccVar.price);
                long n = pth.n(this.k.peer_id);
                int i = this.K1;
                boolean z4 = lc2.z(i, 24, n);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                boolean z5 = false;
                if (lccVar.balance_too_low) {
                    tm6.w(null, null, 2131743718, new Object[]{str2}, spannableStringBuilder);
                    return spannableStringBuilder;
                }
                byte b = 2;
                if (lccVar.rejected) {
                    n57 n57Var = this.C;
                    if (n57Var == null || (a9cVar = n57Var.k) == null) {
                        z = false;
                        z2 = true;
                    } else {
                        long n2 = pth.n(a9cVar.from_id);
                        z2 = n2 == pth.n(this.C.k.saved_peer_id);
                        z = n2 == yhf.h(i).e();
                    }
                    tm6.w(null, null, TextUtils.isEmpty(lccVar.reject_comment) ? z ? 2131743720 : 2131743722 : z ? 2131743719 : 2131743721, new Object[]{z2 ? str : str2}, spannableStringBuilder);
                    if (!TextUtils.isEmpty(lccVar.reject_comment)) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.8f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        int length = spannableStringBuilder.length();
                        spannableStringBuilder.append('\"');
                        spannableStringBuilder.append((CharSequence) lccVar.reject_comment);
                        spannableStringBuilder.append('\"');
                        spannableStringBuilder.setSpan(new am(b, jq7.t3, z5), length, spannableStringBuilder.length(), 33);
                        return spannableStringBuilder;
                    }
                } else {
                    int g = (int) rd7.w1(i).r4.h.g(TimeUnit.HOURS);
                    int i2 = lccVar.schedule_date;
                    if (i2 > 0) {
                        tm6.w(null, null, lccVar.schedule_date > ConnectionsManager.getInstance(i).getCurrentTime() ? z4 ? 2131743716 : 2131743708 : z4 ? 2131743715 : 2131743707, new Object[]{str, md6.x(i2, true)}, spannableStringBuilder);
                    } else {
                        tm6.w(null, null, z4 ? 2131743714 : 2131743706, new Object[]{str}, spannableStringBuilder);
                    }
                    if (m != null) {
                        xk xkVar = m.a;
                        if (!m.l()) {
                            xk xkVar2 = xk.b;
                            boolean z6 = xkVar == xkVar2;
                            String a0 = z4 ? md6.a0(null, null, 2131743713, str2, m.b()) : md6.a0(null, null, 2131743705, m.b());
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) oxa.e1(pm.X2(a0), xkVar == xkVar2));
                            int i3 = z6 ? z4 ? 2131743711 : 2131743703 : z4 ? 2131743712 : 2131743704;
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            tm6.w(null, null, i3, new Object[]{str, Integer.valueOf(g)}, spannableStringBuilder);
                            int i4 = z6 ? z4 ? 2131743709 : 2131743701 : z4 ? 2131743710 : 2131743702;
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            tm6.w(null, null, i4, new Object[]{str, Integer.valueOf(g)}, spannableStringBuilder);
                        }
                    }
                }
                return spannableStringBuilder;
            }
        }
        lccVar = null;
        if (lccVar != null) {
        }
    }

    public final int t1() {
        boolean z = this.y0;
        return this.z0 ? (z ? 1 : 0) | 2 : z ? 1 : 0;
    }

    public final boolean t4() {
        a9c a9cVar;
        fec fecVar;
        return u4() && (a9cVar = this.k) != null && (fecVar = a9cVar.media) != null && fecVar.ttl_seconds == Integer.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b9, code lost:
    
        if ((r2 instanceof gec) == false) goto L175;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(jlb jlbVar) {
        klb klbVar;
        mlb mlbVar;
        klb klbVar2;
        if (s3(this.k)) {
            return false;
        }
        a9c a9cVar = this.k;
        boolean z = this.r1;
        int i = this.K1;
        if (z && a9cVar.date < ConnectionsManager.getInstance(i).getCurrentTime() - 60) {
            return false;
        }
        if ((jlbVar != null && ((jlbVar.left || jlbVar.kicked) && (!jlbVar.megagroup || !jlbVar.has_link))) || a9cVar == null || a9cVar.peer_id == null) {
            return false;
        }
        b9c b9cVar = a9cVar.action;
        if ((b9cVar != null && !(b9cVar instanceof eac)) || z3(a9cVar) || a9cVar.via_bot_id != 0 || a9cVar.id < 0) {
            return false;
        }
        fec s1 = s1(a9cVar);
        if ((s1 != null && a9cVar.rich_message == null && (v4(s1.document) || H4(s1.document) || W2(s1.document, true) || (s1(a9cVar) instanceof pec) || (s1(a9cVar) instanceof qec) || (s1(a9cVar) instanceof gfc))) || a9cVar.paid_suggested_post_stars || a9cVar.paid_suggested_post_ton) {
            return false;
        }
        ylc ylcVar = a9cVar.from_id;
        if (ylcVar instanceof umc) {
            long j = ylcVar.user_id;
            if (j == a9cVar.peer_id.user_id) {
                if (j == yhf.h(i).e()) {
                    if (!(s1(a9cVar) instanceof qec)) {
                    }
                }
            }
        }
        if (jlbVar == null && a9cVar.peer_id.channel_id != 0 && (jlbVar = rd7.w1(i).O0(Long.valueOf(a9cVar.peer_id.channel_id))) == null) {
            return false;
        }
        if (s1 != null && a9cVar.rich_message == null && !(s1 instanceof nec) && !(s1 instanceof zec) && !(s1 instanceof kec) && !(s1 instanceof ifc) && !(s1 instanceof yec) && !(s1 instanceof efc)) {
            return false;
        }
        if ((!lc2.T(jlbVar) || jlbVar.megagroup || (!jlbVar.creator && ((klbVar2 = jlbVar.admin_rights) == null || !klbVar2.edit_messages))) && (!a9cVar.out || jlbVar == null || !jlbVar.megagroup || (!jlbVar.creator && (((klbVar = jlbVar.admin_rights) == null || !klbVar.pin_messages) && ((mlbVar = jlbVar.default_banned_rights) == null || mlbVar.pin_messages))))) {
            if (!z && Math.abs(a9cVar.date - ConnectionsManager.getInstance(i).getCurrentTime()) > rd7.w1(i).W2) {
                return false;
            }
            if (a9cVar.peer_id.channel_id == 0) {
                if (!a9cVar.out) {
                    ylc ylcVar2 = a9cVar.from_id;
                    if (!(ylcVar2 instanceof umc) || ylcVar2.user_id != yhf.h(i).e()) {
                        return false;
                    }
                }
                if (a9cVar.rich_message == null && !(s1 instanceof zec) && ((!(s1 instanceof kec) || J4(a9cVar) || X2(a9cVar)) && !(s1 instanceof nec) && !(s1 instanceof ifc) && !(s1 instanceof yec) && !(s1 instanceof efc) && s1 != null)) {
                    return false;
                }
            } else {
                if (jlbVar == null || !jlbVar.megagroup || !a9cVar.out) {
                    if (jlbVar == null || jlbVar.megagroup) {
                        return false;
                    }
                    if (!jlbVar.creator) {
                        klb klbVar3 = jlbVar.admin_rights;
                        if (klbVar3 == null) {
                            return false;
                        }
                        if (!klbVar3.edit_messages && (!a9cVar.out || !klbVar3.post_messages)) {
                            return false;
                        }
                    }
                    if (!a9cVar.post) {
                        return false;
                    }
                }
                if (a9cVar.rich_message == null && !(s1 instanceof zec) && ((!(s1 instanceof kec) || J4(a9cVar) || X2(a9cVar)) && !(s1 instanceof nec) && !(s1 instanceof ifc) && !(s1 instanceof yec) && !(s1 instanceof efc) && s1 != null)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean u3() {
        int i = this.D;
        return (i == 23 || i == 24) && (this.k.media.storyItem instanceof l0d);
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
        en.g(this.K1).b(this.o.longValue(), new e57(this, (byte) 0));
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
            ArrayList arrayList2 = ((xnf) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((znf) obj2).e(z);
            }
        }
        this.p3 = aof.a0(this.n3);
        this.q3 = aof.b0(this.n3);
        this.r3 = aof.O(this.n3);
    }

    public final boolean v(jlb jlbVar) {
        a9c a9cVar = this.k;
        if (a9cVar.video_processing_pending) {
            return false;
        }
        if (jlbVar == null && a9cVar.peer_id.channel_id != 0 && (jlbVar = rd7.w1(this.K1).O0(Long.valueOf(a9cVar.peer_id.channel_id))) == null) {
            return false;
        }
        if (!lc2.T(jlbVar) || jlbVar.megagroup || jlbVar.creator) {
            return true;
        }
        klb klbVar = jlbVar.admin_rights;
        if (klbVar != null) {
            return klbVar.edit_messages || a9cVar.out;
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
    
        if ((((bec) r7).flags & 4) != 0) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence v1(fec fecVar) {
        h1d h1dVar;
        String p;
        String str = null;
        if (fecVar instanceof sec) {
            return md6.M0(2131753447, null);
        }
        if (fecVar instanceof tec) {
            return md6.M0(2131753347, null);
        }
        if (fecVar instanceof dfc) {
            if (!fecVar.via_mention) {
                return md6.M0(2131750461, null);
            }
            int i = this.K1;
            w8d b2 = rd7.w1(i).b2(Long.valueOf(fecVar.user_id));
            if (b2 != null && (p = hif.p(b2)) != null) {
                StringBuilder sb = new StringBuilder();
                s98.r(sb, rd7.w1(i).S2, "/", p, "/s/");
                sb.append(fecVar.id);
                str = sb.toString();
            }
            if (str == null) {
                return "";
            }
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new fff("https://".concat(str), new ute()), 0, spannableString.length(), 33);
            return spannableString;
        }
        if (fecVar instanceof iec) {
            iec iecVar = (iec) fecVar;
            return TextUtils.isEmpty(iecVar.emoticon) ? "🎲" : iecVar.emoticon.replace("️", "");
        }
        if (fecVar instanceof bfc) {
            return ((bfc) fecVar).poll.quiz ? md6.M0(2131745976, null) : md6.M0(2131746716, null);
        }
        if (fecVar instanceof efc) {
            efc efcVar = (efc) fecVar;
            u1d u1dVar = efcVar.todo;
            return (u1dVar == null || (h1dVar = u1dVar.title) == null || h1dVar.text.isEmpty()) ? md6.M0(2131748070, null) : md6.V(null, null, 2131748068, i0(efcVar.todo.title, c4()));
        }
        if (fecVar instanceof yec) {
            yec yecVar = (yec) fecVar;
            int size = yecVar.extended_media.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                zdc zdcVar = yecVar.extended_media.get(i2);
                if (zdcVar instanceof aec) {
                    fec fecVar2 = ((aec) zdcVar).media;
                    if (fecVar2 instanceof kec) {
                    }
                    z = false;
                } else if (zdcVar instanceof bec) {
                }
                if (z) {
                    break;
                }
            }
            return oxa.c1(md6.a0(null, null, 2131753902, size == 1 ? md6.M0(z ? 2131753886 : 2131753901, null) : md6.G(size, z ? "Media" : "Photos", new Object[0])));
        }
        if (fecVar instanceof zec) {
            return (fecVar.ttl_seconds == 0 || (this.k instanceof TLRPC.TL_message_secret)) ? h1() != 0 ? md6.M0(2131754258, null) : R3() ? md6.M0(2131753915, null) : md6.M0(2131753901, null) : md6.M0(2131753930, null);
        }
        if (fecVar != null) {
            if (!Y4(fecVar.document)) {
                if (fecVar instanceof kec) {
                    dsb dsbVar = fecVar.document;
                    if (!(dsbVar instanceof ssb)) {
                    }
                }
            }
            return (fecVar.ttl_seconds == 0 || (this.k instanceof TLRPC.TL_message_secret)) ? md6.M0(2131753886, null) : fecVar.voice ? md6.M0(2131753882, null) : fecVar.round ? md6.M0(2131753893, null) : md6.M0(2131753929, null);
        }
        if (fecVar != null) {
            if (e5(fecVar.document)) {
                return md6.M0(2131753935, null);
            }
            if (v4(fecVar.document)) {
                return md6.M0(2131753894, null);
            }
        }
        if ((fecVar instanceof pec) || (fecVar instanceof gfc)) {
            return md6.M0(2131753914, null);
        }
        if (fecVar instanceof qec) {
            return md6.M0(2131753919, null);
        }
        if (fecVar instanceof gec) {
            return md6.M0(2131753932, null);
        }
        if (fecVar instanceof oec) {
            return this.k.message;
        }
        if (fecVar instanceof wec) {
            return fecVar.description;
        }
        if (fecVar instanceof ffc) {
            return md6.M0(2131743180, null);
        }
        if (fecVar instanceof kfc) {
            return TextUtils.isEmpty(this.k.message) ? md6.M0(2131753879, null) : this.k.message;
        }
        if (!(fecVar instanceof kec)) {
            return null;
        }
        if (H4(fecVar.document) || W2(fecVar.document, true)) {
            String c2 = c2();
            return (c2 == null || c2.length() <= 0) ? md6.M0(2131753889, null) : tm6.p(c2, " ", md6.M0(2131753889, null));
        }
        if (W3()) {
            return md6.M0(2131753905, null);
        }
        if (H3(this.k)) {
            return md6.M0(2131753924, null);
        }
        String D = sc4.D(fecVar.document);
        return !TextUtils.isEmpty(D) ? D : md6.M0(2131753928, null);
    }

    public final ArrayList v2() {
        xcd xcdVar;
        nic nicVar;
        ArrayList arrayList = new ArrayList();
        if (s1(this.k) != null && s1(this.k).webpage != null && (nicVar = (xcdVar = s1(this.k).webpage).cached_page) != null) {
            ArrayList<oic> arrayList2 = nicVar.blocks;
            for (int i = 0; i < arrayList2.size(); i++) {
                oic oicVar = arrayList2.get(i);
                if (oicVar instanceof gkc) {
                    gkc gkcVar = (gkc) oicVar;
                    for (int i2 = 0; i2 < gkcVar.items.size(); i2++) {
                        arrayList.add(w1(xcdVar, gkcVar.items.get(i2)));
                    }
                } else if (oicVar instanceof bjc) {
                    bjc bjcVar = (bjc) oicVar;
                    for (int i3 = 0; i3 < bjcVar.items.size(); i3++) {
                        arrayList.add(w1(xcdVar, bjcVar.items.get(i3)));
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

    public final n57 w1(xcd xcdVar, oic oicVar) {
        lgc lgcVar = null;
        r2 = null;
        TLRPC.Photo photo = null;
        if (!(oicVar instanceof bkc)) {
            if (oicVar instanceof okc) {
                okc okcVar = (okc) oicVar;
                if (O0(xcdVar, okcVar.video_id) != xcdVar.document) {
                    lgcVar = new lgc();
                    kec kecVar = new kec();
                    lgcVar.media = kecVar;
                    kecVar.document = O0(xcdVar, okcVar.video_id);
                }
                return this;
            }
            lgcVar.message = "";
            lgcVar.realId = j1();
            lgcVar.id = Utilities.b.nextInt();
            a9c a9cVar = this.k;
            lgcVar.date = a9cVar.date;
            lgcVar.peer_id = a9cVar.peer_id;
            lgcVar.out = a9cVar.out;
            lgcVar.from_id = a9cVar.from_id;
            return new n57(this.K1, lgcVar, false, true);
        }
        long j = ((bkc) oicVar).photo_id;
        if (xcdVar.cached_page != null) {
            TLRPC.Photo photo2 = xcdVar.photo;
            if (photo2 == null || photo2.id != j) {
                int i = 0;
                while (true) {
                    if (i >= xcdVar.cached_page.photos.size()) {
                        break;
                    }
                    TLRPC.Photo photo3 = xcdVar.cached_page.photos.get(i);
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
        if (photo != xcdVar.photo) {
            lgc lgcVar2 = new lgc();
            zec zecVar = new zec();
            lgcVar2.media = zecVar;
            zecVar.photo = photo;
            lgcVar = lgcVar2;
            lgcVar.message = "";
            lgcVar.realId = j1();
            lgcVar.id = Utilities.b.nextInt();
            a9c a9cVar2 = this.k;
            lgcVar.date = a9cVar2.date;
            lgcVar.peer_id = a9cVar2.peer_id;
            lgcVar.out = a9cVar2.out;
            lgcVar.from_id = a9cVar2.from_id;
            return new n57(this.K1, lgcVar, false, true);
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
        h1d h1dVar;
        n57 n57Var = this.C;
        boolean z2 = (n57Var == null || n57Var == this || !n57Var.w6(z)) ? false : true;
        fcf fcfVar = rd7.w1(this.K1).o4;
        a9c a9cVar = this.k;
        h1d h1dVar2 = a9cVar != null ? a9cVar.voiceTranscriptionOpen ? a9cVar.translatedVoiceTranscription : a9cVar.translatedText : null;
        h1d h1dVar3 = (a9cVar == null || !a9cVar.summarizedOpen) ? null : a9cVar.summaryText;
        h1d h1dVar4 = (a9cVar == null || !a9cVar.summarizedOpen) ? null : a9cVar.translatedSummaryText;
        if (h1dVar4 == null || a9cVar == null || !a9cVar.summarizedOpen || !fcf.B(this) || !fcf.C(this) || !fcfVar.F(E0(this.k)) || fcfVar.D(E0(this.k)) || !TextUtils.equals(fcfVar.o(E0(this.k)), this.k.translatedSummaryLanguage)) {
            a9c a9cVar2 = this.k;
            if (a9cVar2 == null || !a9cVar2.summarizedOpen || !fcf.B(this) || h1dVar3 == null) {
                if (this.k != null && fcf.C(this) && fcfVar.F(E0(this.k)) && !fcfVar.D(E0(this.k))) {
                    if (h1dVar2 == null) {
                        a9c a9cVar3 = this.k;
                        if (a9cVar3.translatedPoll == null) {
                        }
                    }
                    if (TextUtils.equals(fcfVar.o(E0(this.k)), this.k.translatedToLanguage)) {
                        a9c a9cVar4 = this.k;
                        h1d h1dVar5 = a9cVar4.translatedText;
                        if (h1dVar5 != null) {
                            synchronized (fcfVar.w) {
                                zbf zbfVar = (zbf) fcfVar.w.get(E0(a9cVar4) + "_" + a9cVar4.id);
                                h1dVar = zbfVar == null ? null : zbfVar.d;
                            }
                            if (h1dVar5 == h1dVar) {
                                Log.d("NEWSTR", "show " + E0(this.k) + "_" + j1() + " translated=" + this.M2 + " type=" + this.D + " obj=" + System.identityHashCode(this));
                            }
                        }
                        if (!this.M2 || this.N2 || this.O2 != h1dVar2) {
                            this.M2 = true;
                            this.N2 = false;
                            this.O2 = h1dVar2;
                            if (this.D == 36) {
                                o0(null);
                                return true;
                            }
                            if (h1dVar2 != null) {
                                k(h1dVar2.text);
                                l0();
                            }
                            return true;
                        }
                    }
                }
                a9c a9cVar5 = this.k;
                if (a9cVar5 != null && (z || this.M2 || this.N2)) {
                    this.M2 = false;
                    this.N2 = false;
                    this.O2 = null;
                    if (this.D == 36) {
                        o0(null);
                        return true;
                    }
                    k(a9cVar5.message);
                    l0();
                    return true;
                }
            } else if (!this.N2 || this.M2) {
                this.N2 = true;
                this.M2 = false;
                k(h1dVar3.text);
                l0();
                return true;
            }
        } else if (!this.N2 || !this.M2) {
            this.N2 = true;
            this.M2 = true;
            k(h1dVar4.text);
            l0();
            return true;
        }
        return z2;
    }

    public final boolean x() {
        return y(I0());
    }

    public final jlb x0(AbstractMap abstractMap, xj6 xj6Var, long j) {
        jlb jlbVar = abstractMap != null ? (jlb) abstractMap.get(Long.valueOf(j)) : xj6Var != null ? (jlb) xj6Var.f(j) : null;
        return jlbVar == null ? rd7.w1(this.K1).O0(Long.valueOf(j)) : jlbVar;
    }

    public final CharSequence x1(i57 i57Var, int[] iArr) {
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
        CharSequence g7 = ku1.g7(this, i57Var, iArr);
        if (g7 == null && g4()) {
            try {
                aoc aocVar = ((bfc) this.k.media).poll;
                StringBuilder sb = new StringBuilder(aocVar.question.text);
                sb.append("\n");
                ArrayList<boc> arrayList = aocVar.answers;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    boc bocVar = arrayList.get(i2);
                    i2++;
                    sb.append("\n🔘 ");
                    h1d h1dVar = bocVar.text;
                    sb.append(h1dVar == null ? "" : h1dVar.text);
                }
                g7 = sb.toString();
            } catch (Exception unused) {
            }
        }
        if (g7 == null && U3(this.k, true)) {
            g7 = ku1.i7(0L, this, false);
        }
        if (g7 == null || !lw3.d(g7)) {
            return g7;
        }
        return null;
    }

    public final void x2(ArrayList arrayList, String[] strArr, boolean z, boolean z2) {
        a9c a9cVar;
        agc agcVar;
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
                Collections.sort(arrayList, new ia6((byte) 17));
                String str = (String) arrayList.get(0);
                arrayList.clear();
                arrayList.add(str);
            }
        }
        this.b2 = arrayList;
        if (this.k.message != null) {
            j();
            CharSequence N2 = pm.N2(!TextUtils.isEmpty(this.z) ? this.z : K2(this.k) ? this.k.message : this.v, " ", "\n");
            if (z && (a9cVar = this.k) != null && (agcVar = a9cVar.reply_to) != null && agcVar.quote_text != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.k.reply_to.quote_text);
                b(spannableStringBuilder, this.k.reply_to.quote_entities, c4(), false, false, false, 0);
                SpannableString spannableString = new SpannableString("q ");
                jm2 jm2Var = new jm2(R.drawable.mini_quote, 0);
                jm2Var.y = eve.v0(null, eve.k6, false);
                spannableString.setSpan(jm2Var, 0, 1, 33);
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
                int min = Math.min(length, (indexOf - max) + indexOf + jq7.s1);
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
        ylc ylcVar;
        cec cecVar = this.k.fwd_from;
        if (cecVar == null || (ylcVar = cecVar.saved_from_peer) == null || ylcVar.channel_id == 0) {
            return false;
        }
        return lc2.n0(rd7.w1(this.K1).O0(Long.valueOf(this.k.fwd_from.saved_from_peer.channel_id)));
    }

    public final void x5() {
        sfc sfcVar = this.k.reactions;
        if (sfcVar == null || sfcVar.recent_reactions == null) {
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
            hg7 c0 = hg7.c0(i2);
            a9c a9cVar = this.k;
            c0.L(new xe7(c0, a9cVar.dialog_id, j2(i2, a9cVar, false, false), this.k.id, (byte) 7));
        }
    }

    public final long y0() {
        ylc ylcVar = this.k.peer_id;
        if (ylcVar instanceof smc) {
            return ylcVar.chat_id;
        }
        if (ylcVar instanceof qmc) {
            return ylcVar.channel_id;
        }
        return 0L;
    }

    public final String y1() {
        dsb L0 = L0();
        if (L0 != null) {
            return L0.mime_type;
        }
        boolean z = s1(this.k) instanceof wec;
        a9c a9cVar = this.k;
        if (!z) {
            return s1(a9cVar) instanceof zec ? "image/jpeg" : (!(s1(this.k) instanceof ifc) || s1(this.k).webpage.photo == null) ? "" : "image/jpeg";
        }
        scd scdVar = ((wec) s1(a9cVar)).webPhoto;
        return scdVar != null ? scdVar.mime_type : "";
    }

    public final boolean y2() {
        boolean z = s1(this.k) instanceof zec;
        a9c a9cVar = this.k;
        if (z) {
            return s1(a9cVar).photo != null && s1(this.k).photo.has_stickers;
        }
        if (s1(a9cVar) instanceof kec) {
            return j3(s1(this.k).document);
        }
        return false;
    }

    public final boolean y3() {
        cec cecVar;
        a9c a9cVar = this.k;
        ylc ylcVar = a9cVar.from_id;
        if (!(ylcVar instanceof qmc) || (cecVar = a9cVar.fwd_from) == null || cecVar.channel_post == 0) {
            return false;
        }
        ylc ylcVar2 = cecVar.saved_from_peer;
        return (ylcVar2 instanceof qmc) && ylcVar.channel_id == ylcVar2.channel_id;
    }

    public final boolean y4() {
        int i;
        a9c a9cVar = this.k;
        return a9cVar instanceof TLRPC.TL_message_secret ? (((s1(a9cVar) instanceof zec) || H3(this.k)) && (i = this.k.ttl) > 0 && i <= 60) || f5(this.k) || u4() || Z4(this.k) : (a9cVar instanceof lgc) && s1(a9cVar) != null && s1(this.k).ttl_seconds != 0 && ((s1(this.k) instanceof zec) || (s1(this.k) instanceof kec));
    }

    public final void y5() {
        int i;
        sfc sfcVar;
        CharSequence m;
        g1d g1dVar;
        a9c a9cVar;
        if (this.G0) {
            return;
        }
        this.x0 = 0;
        this.r2 = null;
        ArrayList arrayList = new ArrayList();
        boolean i6 = i6();
        this.P2 = i6;
        if (!i6 && (a9cVar = this.k) != null) {
            rqc rqcVar = a9cVar.reply_markup;
            if (rqcVar instanceof sqc) {
                sqc sqcVar = (sqc) rqcVar;
                if (sqcVar.rows != null) {
                    for (int i2 = 0; i2 < sqcVar.rows.size(); i2++) {
                        ArrayList<v7c> arrayList2 = sqcVar.rows.get(i2).buttons;
                        sr0[] sr0VarArr = new sr0[arrayList2.size()];
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            sr0VarArr[i3] = new sr0(arrayList2.get(i3));
                        }
                        arrayList.add(sr0VarArr);
                    }
                }
            }
        }
        a9c a9cVar2 = this.k;
        boolean z = (a9cVar2 == null || (g1dVar = a9cVar2.suggested_post) == null || g1dVar.rejected || g1dVar.accepted || A4() || B4()) ? false : true;
        if (z) {
            long e = yhf.h(this.K1).e();
            long n = pth.n(this.k.saved_peer_id);
            long n2 = pth.n(this.k.from_id);
            boolean z2 = e == n;
            boolean z4 = n == n2;
            if (!z2 ? !z4 : z4) {
                z = false;
            }
        }
        byte b = 2;
        if (z) {
            i = !arrayList.isEmpty() ? 1 << (arrayList.size() - 1) : 0;
            arrayList.add(new rr0[]{new tr0(1, 2131746619, R.drawable.filled_bot_decline_24), new tr0(2, 2131746620, R.drawable.filled_bot_approve_24)});
            arrayList.add(new rr0[]{new tr0(3, 2131746618, R.drawable.filled_bot_suggest_24)});
        } else {
            i = 0;
        }
        if (!arrayList.isEmpty()) {
            this.r2 = new pe((rr0[][]) arrayList.toArray(new rr0[arrayList.size()][]), i, b);
        }
        pe peVar = this.r2;
        if ((peVar != null && !A2()) || ((sfcVar = this.k.reactions) != null && !sfcVar.results.isEmpty())) {
            eve.N();
            StringBuilder sb = this.F0;
            if (sb == null) {
                this.F0 = new StringBuilder();
            } else {
                sb.setLength(0);
            }
        }
        if (peVar != null) {
            rr0[][] rr0VarArr = (rr0[][]) peVar.c;
            if (A2()) {
                return;
            }
            for (int i4 = 0; i4 < rr0VarArr.length; i4++) {
                int length = rr0VarArr[i4].length;
                int i5 = 0;
                for (int i7 = 0; i7 < length; i7++) {
                    rr0 rr0Var = rr0VarArr[i4][i7];
                    StringBuilder sb2 = this.F0;
                    sb2.append(i4);
                    sb2.append(i7);
                    if ((rr0Var instanceof sr0) && ovd.d(((sr0) rr0Var).a, cxb.class) && (s1(this.k).flags & 4) != 0) {
                        m = md6.M0(2131746914, null);
                    } else {
                        String d = rr0Var.d();
                        if (d == null) {
                            d = "";
                        }
                        m = lw3.m(d, eve.q2.getFontMetricsInt(), false, null, 0);
                    }
                    StaticLayout staticLayout = new StaticLayout(m, eve.q2, pm.M(2000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    if (staticLayout.getLineCount() > 0) {
                        float lineWidth = staticLayout.getLineWidth(0);
                        float lineLeft = staticLayout.getLineLeft(0);
                        if (lineLeft < lineWidth) {
                            lineWidth -= lineLeft;
                        }
                        if (rr0Var.c() != 0) {
                            lineWidth += pm.M(36.0f);
                        }
                        if (rr0Var.b() != 0) {
                            lineWidth += pm.M(36.0f);
                        }
                        i5 = tm6.g(4.0f, (int) Math.ceil(lineWidth), i5);
                    }
                }
                this.x0 = Math.max(this.x0, ((length - 1) * pm.M(5.0f)) + ((pm.M(12.0f) + i5) * length));
            }
        }
    }

    public final boolean z() {
        if (q3(this.k)) {
            return false;
        }
        a9c a9cVar = this.k;
        if (a9cVar instanceof ogc) {
            return a9cVar.reactions_are_possible;
        }
        return true;
    }

    public final ArrayList z0() {
        ArrayList arrayList = new ArrayList();
        if (this.k.reactions != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (this.k.reactions.results.get(i).chosen) {
                    arrayList.add(a69.e(this.k.reactions.results.get(i).reaction));
                }
            }
        }
        return arrayList;
    }

    public final boolean z2() {
        a9c a9cVar;
        if (!yda.B0 || c4() || this.Y2 || this.D == 27 || E4() || (a9cVar = this.k) == null || a9cVar.isThreadMessage) {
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
        znf znfVar;
        return (!P2(true) || (znfVar = this.p3) == null) ? this.z0 : znfVar.b();
    }

    public n57(int i, a9c a9cVar, String str, String str2, String str3, boolean z, boolean z2, boolean z4, boolean z5) {
        this.D = 1000;
        this.U = s92.a;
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
        this.k = a9cVar;
        this.f = z2;
        this.g = z4;
        this.i = z5;
    }

    public n57(int i, a9c a9cVar, boolean z, boolean z2) {
        this(i, a9cVar, null, null, null, null, null, z, z2, 0L);
    }

    public n57(int i, a9c a9cVar, n57 n57Var, boolean z, boolean z2) {
        this(i, a9cVar, n57Var, null, null, null, null, z, z2, 0L);
    }

    public n57(int i, a9c a9cVar, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2) {
        this(i, a9cVar, abstractMap, abstractMap2, z, z2, 0L);
    }

    public n57(int i, a9c a9cVar, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2, long j) {
        this(i, a9cVar, null, abstractMap, abstractMap2, null, null, z, z2, j);
    }

    public n57(int i, a9c a9cVar, xj6 xj6Var, xj6 xj6Var2, boolean z, boolean z2) {
        this(i, a9cVar, null, null, null, xj6Var, xj6Var2, z, z2, 0L, false, false, false, 0);
    }

    public n57(int i, a9c a9cVar, n57 n57Var, AbstractMap abstractMap, AbstractMap abstractMap2, xj6 xj6Var, xj6 xj6Var2, boolean z, boolean z2, long j) {
        this(i, a9cVar, n57Var, abstractMap, abstractMap2, xj6Var, xj6Var2, z, z2, j, false, false, false, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    public n57(int i, a9c a9cVar, n57 n57Var, AbstractMap abstractMap, AbstractMap abstractMap2, xj6 xj6Var, xj6 xj6Var2, boolean z, boolean z2, long j, boolean z4, boolean z5, boolean z6, int i2) {
        AbstractMap abstractMap3;
        xj6 xj6Var3;
        ?? r15;
        TextPaint textPaint;
        this.D = 1000;
        this.U = s92.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        eve.N();
        this.k2 = z4;
        this.l2 = z5;
        this.o2 = z6 || E0(a9cVar) == yhf.h(i).e();
        this.q2 = i2;
        this.K1 = i;
        this.k = a9cVar;
        this.C = n57Var;
        this.T = j;
        this.n1 = !a9cVar.out && a9cVar.unread;
        a9c a9cVar2 = a9cVar.replyMessage;
        if (a9cVar2 != null) {
            xj6Var3 = xj6Var;
            r15 = 0;
            abstractMap3 = abstractMap;
            this.C = new n57(i, a9cVar2, null, abstractMap3, abstractMap2, xj6Var3, xj6Var2, false, z2, j);
        } else {
            abstractMap3 = abstractMap;
            xj6Var3 = xj6Var;
            r15 = 0;
        }
        ylc ylcVar = a9cVar.from_id;
        if (ylcVar instanceof umc) {
            m2(abstractMap3, xj6Var3, ylcVar.user_id);
        }
        if (!K2(a9cVar)) {
            if (a9cVar.voiceTranscription != null && !a9cVar.voiceTranscriptionLocal && a9cVar.voiceTranscriptionId == 0 && a9cVar.voiceTranscriptionFinal && a9cVar.voiceTranscriptionRated) {
                a9cVar.voiceTranscription = null;
                a9cVar.voiceTranscriptionWords = null;
                a9cVar.voiceTranscriptionOpen = r15;
                a9cVar.voiceTranscriptionFinal = r15;
                a9cVar.voiceTranscriptionRated = r15;
                a9cVar.voiceTranscriptionExpanded = r15;
            }
        } else if (!a9cVar.voiceTranscriptionLocal || a9cVar.voiceTranscription == null) {
            if (a9cVar.message.equals(a9cVar.voiceTranscription) && a9cVar.voiceTranscriptionFinal) {
                a9cVar.voiceTranscriptionWords = W5(a9cVar);
            } else {
                boolean z7 = a9cVar.voiceTranscription == null ? true : r15;
                a9cVar.voiceTranscription = a9cVar.message;
                a9cVar.voiceTranscriptionFinal = true;
                a9cVar.voiceTranscriptionRated = true;
                a9cVar.voiceTranscriptionId = 0L;
                a9cVar.voiceTranscriptionWords = W5(a9cVar);
                if (z7 && !a9cVar.voiceTranscriptionExpanded) {
                    a9cVar.voiceTranscriptionOpen = true;
                }
            }
        }
        r6(abstractMap3, abstractMap2, xj6Var3, xj6Var2);
        b6();
        if (z) {
            rd7.w1(i).o4.b(this.k);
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
            if (s1(this.k) instanceof oec) {
                textPaint = eve.r2;
            } else {
                textPaint = eve.i2;
            }
            int[] iArr = i() ? new int[1] : null;
            CharSequence m = lw3.m(this.v, textPaint.getFontMetricsInt(), r15, iArr, r15);
            this.v = m;
            Spannable P5 = P5(m, textPaint.getFontMetricsInt());
            this.v = P5;
            if (iArr != null && iArr[r15] > 1) {
                S5(P5, iArr);
            }
            I(iArr);
            H();
            b6();
            dsb L0 = L0();
            if (L0 != null) {
                this.H1 = iuh.e(L0, eve.Wc, 1.0f, null);
            }
        }
        this.S1 = z;
        s0(r15);
        if (z2) {
            L(true);
        }
    }

    public n57(int i, i0d i0dVar) {
        this.D = 1000;
        this.U = s92.a;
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
        this.l = i0dVar;
        if (i0dVar != null) {
            lgc lgcVar = new lgc();
            this.k = lgcVar;
            lgcVar.id = i0dVar.messageId;
            lgcVar.realId = i0dVar.id;
            lgcVar.date = i0dVar.date;
            lgcVar.dialog_id = i0dVar.dialogId;
            lgcVar.message = i0dVar.caption;
            lgcVar.entities = i0dVar.entities;
            lgcVar.media = kdi.a(i0dVar);
            this.k.attachPath = i0dVar.attachPath;
        }
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
    }
}

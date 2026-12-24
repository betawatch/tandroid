// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Pair;
import android.util.Property;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_getSearchResultsPositions;
import org.telegram.tlgen.TLMethod_stories_deleteAlbum;
import org.telegram.tlgen.TLMethod_stories_togglePinnedToTop;
import org.telegram.tlgen.TLMethod_stories_updateAlbum;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class a2b extends FrameLayout implements e8c, f38, yl3, oo9 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final mm3 j2 = new mm3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = cn.M(7.0f);
    public static final int m2 = cn.M(7.0f) + cn.M(14.0f);
    public final wza A0;
    public final y4b A1;
    public final fo1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final hya D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final jq3 G0;
    public long G1;
    public final r0b H;
    public final FrameLayout H0;
    public boolean H1;
    public final p0b I;
    public final vza I0;
    public int I1;
    public final n0b J;
    public final int J0;
    public final f0b J1;
    public final l1b K;
    public final Paint K0;
    public mpb K1;
    public final m1b L;
    public boolean L0;
    public float L1;
    public final i0b M;
    public boolean M0;
    public boolean M1;
    public final cza N;
    public pm9 N0;
    public SpannableStringBuilder N1;
    public final dza O;
    public final int[] O0;
    public int O1;
    public final gza P;
    public int P0;
    public ko0 P1;
    public final o0b Q;
    public int Q0;
    public no0 Q1;
    public final m76 R;
    public boolean R0;
    public boolean R1;
    public final k0b S;
    public final SparseArray[] S0;
    public int S1;
    public final m0b T;
    public int T0;
    public int T1;
    public final x0b U;
    public boolean U0;
    public int U1;
    public final x0b V;
    public long V0;
    public int V1;
    public final x0b W;
    public TLRPC.ChatFull W0;
    public ka5 W1;
    public TLRPC.UserFull X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final u0b a0;
    public boolean a1;
    public int a2;
    public final pt4 b;
    public final w0b[] b0;
    public boolean b1;
    public final HashMap b2;
    public final boolean c;
    public final t7 c0;
    public final long c1;
    public final HashMap c2;
    public final long d;
    public final t7 d0;
    public boolean d1;
    public int d2;
    public final a e;
    public final t7 e0;
    public boolean e1;
    public int e2;
    public final v4b f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final nza g1;
    public int g2;
    public final c5b h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final p1b[] i1;
    public final yj9 j0;
    public final s1b j1;
    public final t7 k0;
    public final e k1;
    public final t7 l0;
    public int l1;
    public final t7 m0;
    public boolean m1;
    public final u1b n;
    public final t7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final o1b r;
    public final NumberTextView r0;
    public boolean r1;
    public final n1b s;
    public final LinearLayout s0;
    public final q0b s1;
    public final ImageView t0;
    public ws5 t1;
    public final ag0 u0;
    public final h8c u1;
    public final ArrayList v0;
    public final hb5 v1;
    public final n1b w;
    public final ArrayList w0;
    public final qra w1;
    public final n1b x;
    public final ArrayList x0;
    public boolean x1;
    public final j1b y;
    public final ArrayList y0;
    public ArrayList y1;
    public final yza z0;
    public s89 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x027b, code lost:
    
        r1.P0 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0767  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x079d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x08bb  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0912  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0aa6  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0aaf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0b97 A[EDGE_INSN: B:189:0x0b97->B:190:0x0b97 BREAK  A[LOOP:3: B:159:0x08b6->B:185:0x0aaf], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0b9b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0c06  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0c29  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0dbb  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0dab  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02ec A[EDGE_INSN: B:49:0x02ec->B:50:0x02ec BREAK  A[LOOP:0: B:31:0x0293->B:44:0x02e9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03f2 A[LOOP:2: B:79:0x03f0->B:80:0x03f2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0414  */
    /* JADX WARN: Type inference failed for: r14v16, types: [int] */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v54 */
    /* JADX WARN: Type inference failed for: r14v55 */
    /* JADX WARN: Type inference failed for: r1v0, types: [a2b, android.view.View, android.view.ViewGroup, f38, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [a2b] */
    /* JADX WARN: Type inference failed for: r1v2, types: [a2b, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, android.view.ViewGroup, jq3, lo] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.view.View, uea, wza] */
    /* JADX WARN: Type inference failed for: r4v23, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r55v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v37, types: [bo9] */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [ko0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a2b(Context context, long j, s1b s1bVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i3, int i4, e eVar, q0b q0bVar, int i5, h8c h8cVar, ko0 ko0Var) {
        super(context);
        int[] iArr;
        TLRPC.ProfileTab profileTab;
        int i6;
        p1b[] p1bVarArr;
        int i7;
        wza wzaVar;
        int i8;
        l1b l1bVar;
        float f;
        float f2;
        c5b c5bVar;
        t7 t7Var;
        boolean o0;
        v4b v4bVar;
        boolean z;
        ?? r8;
        int i9;
        int i10;
        ?? r14;
        w0b[] w0bVarArr;
        gza gzaVar;
        ?? r142;
        ?? r1;
        gza gzaVar2;
        boolean z2;
        int i11;
        int i12;
        w0b w0bVar;
        iza izaVar;
        t7 a;
        int i13;
        char c;
        int i14;
        int[] iArr2;
        int i15;
        int i16;
        int i17;
        int i18;
        TL_bots.BotInfo botInfo;
        ?? r12 = this;
        Context context2 = context;
        long j3 = j;
        TLRPC.ChatFull chatFull2 = chatFull;
        h8c h8cVar2 = h8cVar;
        r12.b0 = new w0b[2];
        r12.v0 = new ArrayList(10);
        r12.w0 = new ArrayList(10);
        r12.x0 = new ArrayList(10);
        r12.y0 = new ArrayList(10);
        r12.D0 = new hya(r12, (byte) 15);
        r12.E0 = new ArrayList();
        r12.K0 = new Paint();
        r12.Q0 = -1;
        r12.S0 = new SparseArray[]{new SparseArray(), new SparseArray()};
        r12.d1 = false;
        r12.e1 = false;
        r12.f1 = new int[]{3, 3};
        r12.g1 = new nza(r12);
        r12.h1 = -5.0f;
        r12.i1 = new p1b[9];
        r12.F1 = new SparseArray();
        r12.I1 = -1;
        r12.J1 = new f0b(r12);
        r12.L1 = 0.0f;
        r12.V1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        r12.Y1 = new RectF();
        r12.a2 = -1;
        r12.b2 = new HashMap();
        r12.c2 = new HashMap();
        r12.f2 = true;
        hb5 hb5Var = new hb5();
        r12.v1 = hb5Var;
        hb5Var.a(r12.d0(l8c.X5));
        ko0 ko0Var2 = ko0Var == null ? new ko0(hb5Var, hb5Var, hb5Var) : ko0Var;
        r12.c = i5;
        r12.u1 = h8cVar2;
        pt4 pt4Var = new pt4(context2, h8cVar2);
        r12.b = pt4Var;
        pt4Var.setIsSingleCell(true);
        TLRPC.User a2 = eVar.getMessagesController().a2(Long.valueOf(j3));
        r12.j1 = s1bVar;
        r12.s1 = q0bVar;
        int[] iArr3 = s1bVar.c;
        long j4 = s1bVar.s;
        r12.d = j4;
        int[] iArr4 = {iArr3[0], iArr3[1], iArr3[2], iArr3[3], iArr3[4], iArr3[5], j4 == 0 ? i : 0, iArr3[7], iArr3[8]};
        r12.O0 = iArr4;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            if (chatFull2 == null) {
                iArr = iArr4;
                profileTab = null;
                ko0 ko0Var3 = ko0Var2;
                if (i3 != 14 || i3 == 10 || i3 == 11 || i3 == 6) {
                    r12.P0 = i3;
                } else if (a2 != null && a2.bot && a2.bot_has_main_app && a2.bot_can_edit) {
                    r12.P0 = 13;
                } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                    r12.P0 = 8;
                } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || r12.y0()))) {
                    r12.P0 = 8;
                } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
                    if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                        int i19 = iArr[1];
                        i13 = -1;
                        if (i19 == -1 || i19 > 0) {
                            r12.P0 = 1;
                        }
                    } else {
                        i13 = -1;
                    }
                    if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i18 = iArr[5]) == i13 || i18 > 0)) {
                        r12.P0 = 5;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i17 = iArr[3]) == i13 || i17 > 0)) {
                        r12.P0 = 3;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i16 = iArr[4]) == i13 || i16 > 0)) {
                        r12.P0 = 4;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i15 = iArr[2]) == i13 || i15 > 0)) {
                        r12.P0 = 2;
                    } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || r12.y0())) {
                        r12.P0 = r12.getInitialTab();
                    } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                        int i20 = -1;
                        if (i3 == -1 || j4 != 0) {
                            int i21 = 0;
                            while (true) {
                                int[] iArr5 = r12.O0;
                                if (i21 >= iArr5.length) {
                                    break;
                                }
                                int i22 = iArr5[i21];
                                if (i22 == i20 || i22 > 0) {
                                    break;
                                }
                                i21++;
                                i20 = -1;
                            }
                        } else {
                            r12.P0 = i3;
                        }
                    } else {
                        if (hh2.V(eVar.getMessagesController().N0(Long.valueOf(-j3)))) {
                            int[] iArr6 = r12.O0;
                            if (iArr6[0] != 0) {
                                i14 = 0;
                            } else if (r12.j1.f) {
                                i14 = 12;
                            } else {
                                c = 1;
                                if (iArr6[1] != 0) {
                                    i14 = 1;
                                    r12.P0 = i14;
                                    iArr2 = s1bVar.a;
                                    if (iArr2[0] >= 0 && iArr2[c] >= 0) {
                                        i14 = -1;
                                    }
                                    r12.Q0 = i14;
                                }
                            }
                            c = 1;
                            r12.P0 = i14;
                            iArr2 = s1bVar.a;
                            if (iArr2[0] >= 0) {
                                i14 = -1;
                            }
                            r12.Q0 = i14;
                        } else {
                            c = 1;
                        }
                        i14 = 14;
                        r12.P0 = i14;
                        iArr2 = s1bVar.a;
                        if (iArr2[0] >= 0) {
                        }
                        r12.Q0 = i14;
                    }
                } else {
                    r12.P0 = 14;
                }
                r12.Z0(i3);
                r12.W0 = chatFull2;
                r12.X0 = userFull;
                if (chatFull2 != null) {
                    r12.V0 = -chatFull2.migrated_from_chat_id;
                }
                r12.c1 = j3;
                i6 = 0;
                while (true) {
                    p1bVarArr = r12.i1;
                    if (i6 < p1bVarArr.length) {
                        break;
                    }
                    p1bVarArr[i6] = new p1b();
                    r12.i1[i6].j[0] = km3.B(r12.c1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
                    r12.i1[i6].j[1] = Integer.MAX_VALUE;
                    r12.L(i6);
                    if (r12.V0 != 0 && r12.W0 != null && r12.i1[i6].b[1].size() == 0) {
                        p1b p1bVar = r12.i1[i6];
                        p1bVar.j[1] = r12.W0.migrated_from_max_id;
                        p1bVar.i[1] = false;
                    }
                    i6++;
                }
                r12.k1 = eVar;
                r12.e = eVar.getActionBar();
                r12.f = eVar.getSimpleActionBar();
                int[] iArr7 = r12.f1;
                int f1 = r12.f1() > 0 ? yxa.p1 : r12.f1();
                iArr7[0] = f1 > 6 ? Math.max(1, f1) : f1 == 7 ? 6 : 9;
                int[] iArr8 = r12.f1;
                int f12 = r12.f1() > 0 ? yxa.q1 : r12.f1();
                iArr8[1] = f12 > 6 ? Math.max(1, f12) : f12 == 7 ? 6 : 9;
                j38 notificationCenter = eVar.getNotificationCenter();
                notificationCenter.getClass();
                qra qraVar = new qra(notificationCenter, (f38) r12);
                qraVar.b(j38.X);
                qraVar.b(j38.v);
                qraVar.b(1);
                qraVar.b(j38.J);
                qraVar.b(j38.h2);
                qraVar.b(j38.i2);
                qraVar.b(j38.j2);
                qraVar.b(j38.G5);
                qraVar.b(j38.E5);
                qraVar.b(j38.l3);
                qraVar.b(j38.m3);
                qraVar.b(j38.r);
                qraVar.b(j38.M3);
                qraVar.b(j38.d4);
                qraVar.b(j38.h1);
                r12.w1 = qraVar;
                for (i7 = 0; i7 < 10; i7++) {
                    if (i3 == 4) {
                        xza xzaVar = new xza(r12, context2, h8cVar2);
                        xzaVar.a0.b();
                        r12.x0.add(xzaVar);
                    }
                }
                r12.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
                r12.M0 = false;
                r12.N0 = null;
                wzaVar = r12.A0;
                if (wzaVar != null) {
                    wzaVar.g(false);
                }
                r12.L0 = false;
                Drawable drawable = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
                r12.p0 = drawable;
                n9c.x(r12, drawable, l8c.V6, h8cVar2, PorterDuff.Mode.MULTIPLY);
                yza yzaVar = r12.z0;
                int currentTabId = yzaVar == null ? yzaVar.getCurrentTabId() : i3;
                r12.z0 = H(context);
                for (i8 = 1; i8 >= 0; i8--) {
                    r12.S0[i8].clear();
                }
                r12.T0 = 0;
                r12.E0.clear();
                l1bVar = r12.K;
                if (l1bVar != null) {
                    l1bVar.x.clear();
                }
                if (r12 instanceof cr5) {
                    v4b v4bVar2 = r12.f;
                    if (v4bVar2 != null) {
                        b5b E = v4bVar2.E();
                        a = E.a(0, R.drawable.outline_header_search);
                        if (!r12.n0() && !r12.w0()) {
                            c5b a3 = E.a(0, R.drawable.ic_ab_other);
                            r12.h = a3;
                            a3.setContentDescription(xo6.L0(2131754834));
                            a3.Y(false, false);
                        }
                        f = 10.0f;
                    } else {
                        s6 y = r12.e.y();
                        y.addOnLayoutChangeListener(new e0b(r12));
                        f = 10.0f;
                        if (r12.c1 == r12.k1.getUserConfig().e() && (r12.k1 instanceof f07) && r12.q()) {
                            r12.d0 = y.a(11, R.drawable.outline_header_search);
                        }
                        a = y.a(0, 0);
                    }
                    t7 K = a.M().K(new h0b(r12));
                    r12.e0 = K;
                    wza wzaVar2 = r12.A0;
                    K.setSearchFieldHint(xo6.L0((wzaVar2 != null && wzaVar2.a() && r12.getSelectedTab() == 11) ? 2131745427 : 2131745395));
                    K.setContentDescription(xo6.M0(2131745395, "Search"));
                    if (r12.f != null) {
                        ((c5b) K).Y(false, false);
                    } else {
                        K.setTranslationY(cn.M(f));
                        r12.setSearchItemVisibility(r12.y0() ? 8 : 4);
                    }
                } else {
                    f = 10.0f;
                }
                ImageView imageView = new ImageView(context2);
                r12.i0 = imageView;
                imageView.setContentDescription(xo6.M0(2131754834, "AccDescrMoreOptions"));
                imageView.setTranslationY(cn.M(f));
                imageView.setVisibility(4);
                if (r12.f == null || r12.n0() || r12.w0()) {
                    f2 = 2.0f;
                } else {
                    f2 = 2.0f;
                    r12.e.addView(imageView, mgf.e(48, 56, 85));
                    yj9 yj9Var = new yj9(context2);
                    r12.j0 = yj9Var;
                    yj9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    yj9Var.e(R.raw.options_to_search, 24, 24);
                    yj9Var.getAnimatedDrawable().J *= 2.0f;
                    yj9Var.getAnimatedDrawable().h = true;
                    n9c.s(yj9Var, l8c.s8, h8cVar2, PorterDuff.Mode.SRC_IN);
                    yj9Var.setVisibility(8);
                    r12.e.addView(yj9Var, mgf.e(48, 56, 85));
                }
                imageView.setOnClickListener(new gya(r12, (byte) 0));
                c5bVar = r12.h;
                if (c5bVar != null) {
                    c5bVar.setOnClickListener(new gya(r12, (byte) 1));
                }
                t7Var = r12.e0;
                if (t7Var != null && r12.f == null) {
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    int i23 = l8c.A6;
                    n9c.X(searchField, i23, h8cVar2);
                    n9c.D(searchField, l8c.Bj, h8cVar2);
                    n9c.v(searchField, i23, h8cVar2);
                }
                r12.o0 = (byte) 0;
                ?? linearLayout = new LinearLayout(context2);
                r12.s0 = linearLayout;
                linearLayout.setAlpha(0.0f);
                linearLayout.setClickable(true);
                linearLayout.setVisibility(4);
                ImageView imageView2 = new ImageView(context2);
                r12.t0 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                ag0 ag0Var = new ag0(true);
                r12.u0 = ag0Var;
                imageView2.setImageDrawable(ag0Var);
                int i24 = l8c.s8;
                ag0Var.a(r12.d0(i24));
                int i25 = l8c.t8;
                n9c.R(imageView2, l8c.c0(r12.d0(i25), 1), null, n9c.M(i25), h8cVar2);
                imageView2.setContentDescription(xo6.M0(2131751964, "Close"));
                linearLayout.addView(imageView2, new LinearLayout.LayoutParams(cn.M(54.0f), -1));
                r12.E0.add(imageView2);
                imageView2.setOnClickListener(new gya(r12, (byte) 2));
                NumberTextView numberTextView = new NumberTextView(context2);
                r12.r0 = numberTextView;
                numberTextView.setTextSize(18);
                numberTextView.setTypeface(cn.o());
                numberTextView.setTextColor(r12.d0(i24));
                linearLayout.addView(numberTextView, mgf.m(1.0f, 0, -1, 18, 0, 0));
                r12.E0.add(numberTextView);
                if (!km3.B(r12.c1)) {
                    if (!r12.y0()) {
                        r12.l0 = r12.F(context2, j38.m1, R.drawable.msg_message, xo6.L0(2131754873));
                        r12.k0 = r12.F(context2, 100, R.drawable.msg_forward, xo6.L0(2131750505));
                    }
                    t7 F = r12.F(context2, j38.n1, R.drawable.msg_pin, xo6.L0(2131746806));
                    r12.m0 = F;
                    F.setVisibility(8);
                    t7 F2 = r12.F(context2, j38.o1, R.drawable.msg_unpin, xo6.L0(2131743290));
                    r12.n0 = F2;
                    F2.setVisibility(8);
                    r12.I1();
                }
                r12.c0 = r12.F(context2, 101, R.drawable.msg_delete, xo6.M0(2131751521, "Delete"));
                r12.n = new u1b(r12, context2);
                r12.s = new n1b(r12, context2, 1);
                r12.w = new n1b(r12, context2, 2);
                r12.x = new n1b(r12, context2, 4);
                r12.y = new j1b(r12, context2, r12.k1.getCurrentAccount(), r12.k1.getResourceProvider());
                r12.H = new r0b(r12, context2);
                r12.U = new x0b(r12, context2, 1);
                r12.V = new x0b(r12, context2, 4);
                r12.W = new x0b(r12, context2, 3);
                r12.a0 = new u0b(r12, context2);
                r12.I = new p0b(r12, context2);
                r12.J = new n0b(r12, context2);
                r12.K = new l1b(r12, context2);
                r12.L = new m1b(r12, context2);
                if (!r12.y0() && !r12.k0() && r12.d == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", r12.k1.getUserConfig().e());
                    bundle.putInt("chatMode", 3);
                    i0b i0bVar = new i0b(r12, context2, r12.k1.getParentLayout(), bundle);
                    r12.M = i0bVar;
                    long j5 = r12.c1;
                    gy1 gy1Var = i0bVar.a;
                    gy1Var.w4 = j5;
                    gy1Var.yb = true;
                    i0bVar.setClipToOutline(true);
                    i0bVar.setOutlineProvider(new j0b());
                }
                o0b o0bVar = new o0b(r12, context2);
                r12.Q = o0bVar;
                if (r12.d == 0) {
                    o0bVar.e = arrayList;
                    o0bVar.d = currentTabId != 7 ? null : chatFull2;
                }
                r12.S = new k0b(r12, context2);
                r12.R = new m76(new l0b(r12));
                r12.T = new m0b(r12, context2);
                r12.r = new o1b(r12, context2);
                o0 = r12.o0();
                e eVar2 = r12.k1;
                if (!o0) {
                    r12.N = new cza(r12, context2, eVar2, r12.c1);
                } else if ((eVar2 instanceof ProfileActivity) && (v4bVar = r12.f) != null) {
                    y4b D = v4bVar.D(1592593678, xo6.L0(2131745505), null, null);
                    r12.A1 = D;
                    D.a(true, false);
                    D.c(false, false);
                }
                if ((r12.k1 instanceof ProfileActivity) || r12.h0 != null || r12.A1 != null || r12.e == null) {
                    z = true;
                } else {
                    TextView textView = new TextView(context2);
                    r12.h0 = textView;
                    textView.setText(xo6.L0(2131745505).toUpperCase());
                    textView.setTypeface(cn.o());
                    int i26 = l8c.xi;
                    n9c.X(textView, i26, h8cVar2);
                    z = true;
                    textView.setTextSize(1, 15.0f);
                    textView.setGravity(17);
                    n9c.R(textView, l8c.c0(l8c.q1(0.15f, r12.d0(i26)), 3), null, n9c.K(0.15f, i26), h8cVar2);
                    textView.setPadding(cn.M(19.0f), 0, cn.M(19.0f), 0);
                    r12.e.addView(textView, mgf.e(-2, 56, 85));
                    textView.setOnClickListener(new gya(r12, (byte) 3));
                    textView.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setScaleX(0.4f);
                    textView.setScaleY(0.4f);
                }
                if (r12.k1 instanceof ProfileActivity) {
                    r8 = ko0Var3;
                } else {
                    e eVar3 = r12.k1;
                    ko0 ko0Var4 = ko0Var3;
                    dza dzaVar = new dza(r12, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) r12.k1).a(), h8cVar2, ko0Var4);
                    h8cVar2 = h8cVar2;
                    r12.O = dzaVar;
                    ko0 ko0Var5 = r12.P1;
                    if (ko0Var5 != null) {
                        dzaVar.k(ko0Var5, r12.Q1);
                    }
                    r12.J1();
                    r12.P = new gza(r12, context2, r12.getStoriesController().A(r12.c1, z), new fza(r12, context2, eVar, h8cVar2), h8cVar2);
                    r8 = ko0Var4;
                }
                r12.setWillNotDraw(false);
                int i27 = 0;
                i9 = -1;
                i10 = 0;
                r14 = z;
                while (true) {
                    w0bVarArr = r12.b0;
                    if (i10 < w0bVarArr.length) {
                        break;
                    }
                    if (i10 == 0 && (w0bVar = w0bVarArr[i10]) != null && (izaVar = w0bVar.s) != null) {
                        i9 = izaVar.K0();
                        if (i9 != r12.b0[i10].s.A() - r14) {
                            eo9 eo9Var = (eo9) r12.b0[i10].h.N(i9);
                            if (eo9Var != null) {
                                i27 = eo9Var.a.getTop();
                            } else {
                                i9 = -1;
                            }
                        } else {
                            i11 = i27;
                            i9 = -1;
                            hza hzaVar = new hza(r12, context2);
                            r12.addView(hzaVar, mgf.d(-1, -1.0f, 51, 0.0f, r12.O0(), 0.0f, 0.0f));
                            if (i10 == r14) {
                                hzaVar.setTranslationX(cn.q.x);
                            }
                            r12.b0[i10] = hzaVar;
                            hzaVar.R = h8cVar2;
                            iza izaVar2 = new iza(r12, hzaVar);
                            hzaVar.s = izaVar2;
                            izaVar2.O = new jza(r12, hzaVar);
                            r12.b0[i10].d = new th3();
                            i12 = i11;
                            r12.b0[i10].d.n(280L);
                            r12.b0[i10].d.o(m93.h);
                            w0b w0bVar2 = r12.b0[i10];
                            w0bVar2.d.m = false;
                            kza kzaVar = new kza(r12, context2, h8cVar2, hzaVar, izaVar2);
                            int i28 = i9;
                            w0bVar2.h = kzaVar;
                            r12.b0[i10].h.setFastScrollEnabled(1);
                            r12.b0[i10].h.setScrollingTouchSlop(1);
                            r12.b0[i10].h.setPinnedSectionOffsetY(-cn.M(f2));
                            r12.b0[i10].h.setPadding(0, cn.M(54.0f), 0, 0);
                            r12.b0[i10].h.setItemAnimator(null);
                            r12.b0[i10].h.setClipToPadding(false);
                            r12.b0[i10].h.setSectionsType(2);
                            r12.b0[i10].h.setLayoutManager(izaVar2);
                            w0b w0bVar3 = r12.b0[i10];
                            w0bVar3.addView(w0bVar3.h, mgf.c(-1.0f, -1));
                            r12.b0[i10].h.i(new lza(r12, hzaVar));
                            xh8 xh8Var = new xh8((a2b) r12, hzaVar);
                            gi5 gi5Var = new gi5(hzaVar.h, xh8Var, k2);
                            hzaVar.O = gi5Var;
                            kza kzaVar2 = hzaVar.h;
                            ki5 ki5Var = new ki5(kzaVar2, gi5Var, xh8Var);
                            kzaVar2.s3 = gi5Var;
                            kzaVar2.t3 = ki5Var;
                            hzaVar.h.k(hzaVar.O.d);
                            h8cVar2 = h8cVar;
                            context2 = context;
                            r12.b0[i10].h.setOnItemClickListener(new rr1(r12, hzaVar, context2, j3, h8cVar2, (byte) 2));
                            r12.b0[i10].h.setOnScrollListener(new pza(r12, hzaVar, izaVar2));
                            r12.b0[i10].h.setOnItemLongClickListener(new qza(r12, hzaVar));
                            if (i10 == 0 || i28 == -1) {
                                i27 = i12;
                            } else {
                                i27 = i12;
                                izaVar2.g1(i28, i27);
                            }
                            w0b w0bVar4 = r12.b0[i10];
                            w0bVar4.w = new rza(context2, w0bVar4.h);
                            r12.b0[i10].w.setVisibility(8);
                            w0b w0bVar5 = r12.b0[i10];
                            w0bVar5.h.K0(w0bVar5.w, mgf.c(-1.0f, -1));
                            r12.b0[i10].n = new sza(r12, context2, h8cVar2, hzaVar);
                            w0b[] w0bVarArr2 = r12.b0;
                            w0bVarArr2[i10].n.x = false;
                            w0bVarArr2[i10].n.setClipToOutline(true);
                            r12.b0[i10].n.setOutlineProvider(new tza());
                            if (i10 == 0) {
                                r12.b0[i10].setVisibility(8);
                            }
                            w0b w0bVar6 = r12.b0[i10];
                            w0bVar6.r = new uza(r12, context2, w0bVar6.n, h8cVar2);
                            r12.b0[i10].r.d(8, false);
                            r12.b0[i10].r.setAnimateLayoutChange(true);
                            r12.b0[i10].r.a.addOnLayoutChangeListener(new vn1(r12, (byte) 11));
                            w0b w0bVar7 = r12.b0[i10];
                            w0bVar7.addView(w0bVar7.r, mgf.c(-1.0f, -1));
                            r12.b0[i10].r.setOnTouchListener(new x72((byte) 21));
                            r12.b0[i10].r.e(true, false);
                            r12.b0[i10].r.d.setText(xo6.M0(2131747733, "NoResult"));
                            r12.b0[i10].r.f.setVisibility(8);
                            r12.b0[i10].r.e.setText(xo6.L0(2131745366));
                            r12.b0[i10].r.f.setVisibility(8);
                            w0b w0bVar8 = r12.b0[i10];
                            w0bVar8.r.addView(w0bVar8.n, mgf.d(-1, -1.0f, j38.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                            w0b w0bVar9 = r12.b0[i10];
                            w0bVar9.h.setEmptyView(w0bVar9.r);
                            r12.b0[i10].h.x1(0, true);
                            w0b w0bVar10 = r12.b0[i10];
                            w0bVar10.x = new r97(w0bVar10.h, w0bVar10.s);
                            i10++;
                            i9 = i28;
                            r14 = 1;
                            j3 = j;
                        }
                    }
                    i11 = i27;
                    hza hzaVar2 = new hza(r12, context2);
                    r12.addView(hzaVar2, mgf.d(-1, -1.0f, 51, 0.0f, r12.O0(), 0.0f, 0.0f));
                    if (i10 == r14) {
                    }
                    r12.b0[i10] = hzaVar2;
                    hzaVar2.R = h8cVar2;
                    iza izaVar22 = new iza(r12, hzaVar2);
                    hzaVar2.s = izaVar22;
                    izaVar22.O = new jza(r12, hzaVar2);
                    r12.b0[i10].d = new th3();
                    i12 = i11;
                    r12.b0[i10].d.n(280L);
                    r12.b0[i10].d.o(m93.h);
                    w0b w0bVar22 = r12.b0[i10];
                    w0bVar22.d.m = false;
                    kza kzaVar3 = new kza(r12, context2, h8cVar2, hzaVar2, izaVar22);
                    int i282 = i9;
                    w0bVar22.h = kzaVar3;
                    r12.b0[i10].h.setFastScrollEnabled(1);
                    r12.b0[i10].h.setScrollingTouchSlop(1);
                    r12.b0[i10].h.setPinnedSectionOffsetY(-cn.M(f2));
                    r12.b0[i10].h.setPadding(0, cn.M(54.0f), 0, 0);
                    r12.b0[i10].h.setItemAnimator(null);
                    r12.b0[i10].h.setClipToPadding(false);
                    r12.b0[i10].h.setSectionsType(2);
                    r12.b0[i10].h.setLayoutManager(izaVar22);
                    w0b w0bVar32 = r12.b0[i10];
                    w0bVar32.addView(w0bVar32.h, mgf.c(-1.0f, -1));
                    r12.b0[i10].h.i(new lza(r12, hzaVar2));
                    xh8 xh8Var2 = new xh8((a2b) r12, hzaVar2);
                    gi5 gi5Var2 = new gi5(hzaVar2.h, xh8Var2, k2);
                    hzaVar2.O = gi5Var2;
                    kza kzaVar22 = hzaVar2.h;
                    ki5 ki5Var2 = new ki5(kzaVar22, gi5Var2, xh8Var2);
                    kzaVar22.s3 = gi5Var2;
                    kzaVar22.t3 = ki5Var2;
                    hzaVar2.h.k(hzaVar2.O.d);
                    h8cVar2 = h8cVar;
                    context2 = context;
                    r12.b0[i10].h.setOnItemClickListener(new rr1(r12, hzaVar2, context2, j3, h8cVar2, (byte) 2));
                    r12.b0[i10].h.setOnScrollListener(new pza(r12, hzaVar2, izaVar22));
                    r12.b0[i10].h.setOnItemLongClickListener(new qza(r12, hzaVar2));
                    if (i10 == 0) {
                    }
                    i27 = i12;
                    w0b w0bVar42 = r12.b0[i10];
                    w0bVar42.w = new rza(context2, w0bVar42.h);
                    r12.b0[i10].w.setVisibility(8);
                    w0b w0bVar52 = r12.b0[i10];
                    w0bVar52.h.K0(w0bVar52.w, mgf.c(-1.0f, -1));
                    r12.b0[i10].n = new sza(r12, context2, h8cVar2, hzaVar2);
                    w0b[] w0bVarArr22 = r12.b0;
                    w0bVarArr22[i10].n.x = false;
                    w0bVarArr22[i10].n.setClipToOutline(true);
                    r12.b0[i10].n.setOutlineProvider(new tza());
                    if (i10 == 0) {
                    }
                    w0b w0bVar62 = r12.b0[i10];
                    w0bVar62.r = new uza(r12, context2, w0bVar62.n, h8cVar2);
                    r12.b0[i10].r.d(8, false);
                    r12.b0[i10].r.setAnimateLayoutChange(true);
                    r12.b0[i10].r.a.addOnLayoutChangeListener(new vn1(r12, (byte) 11));
                    w0b w0bVar72 = r12.b0[i10];
                    w0bVar72.addView(w0bVar72.r, mgf.c(-1.0f, -1));
                    r12.b0[i10].r.setOnTouchListener(new x72((byte) 21));
                    r12.b0[i10].r.e(true, false);
                    r12.b0[i10].r.d.setText(xo6.M0(2131747733, "NoResult"));
                    r12.b0[i10].r.f.setVisibility(8);
                    r12.b0[i10].r.e.setText(xo6.L0(2131745366));
                    r12.b0[i10].r.f.setVisibility(8);
                    w0b w0bVar82 = r12.b0[i10];
                    w0bVar82.r.addView(w0bVar82.n, mgf.d(-1, -1.0f, j38.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    w0b w0bVar92 = r12.b0[i10];
                    w0bVar92.h.setEmptyView(w0bVar92.r);
                    r12.b0[i10].h.x1(0, true);
                    w0b w0bVar102 = r12.b0[i10];
                    w0bVar102.x = new r97(w0bVar102.h, w0bVar102.s);
                    i10++;
                    i9 = i282;
                    r14 = 1;
                    j3 = j;
                }
                gzaVar = r12.P;
                if (gzaVar != null) {
                    r12.addView(gzaVar, mgf.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
                }
                fo1 fo1Var = new fo1(context2);
                r12.B0 = fo1Var;
                fo1Var.b0((int) (System.currentTimeMillis() / 1000), false, false);
                fo1Var.setAlpha(0.0f);
                fo1Var.setOverrideBackgroundColor(l8c.hd);
                fo1Var.setTranslationY(-cn.M(48.0f));
                r12.addView(fo1Var, mgf.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
                for (w0b w0bVar11 : r12.b0) {
                    ?? fastScroll = w0bVar11.h.getFastScroll();
                    if (fastScroll != 0) {
                        fastScroll.a(r8, r12.f != null ? fie.m(h8cVar2) : fie.o(h8cVar2));
                    }
                }
                if (r12.I()) {
                    no0 m = r12.f != null ? fie.m(h8cVar2) : fie.o(h8cVar2);
                    ?? jq3Var = new jq3(context2);
                    r12.G0 = jq3Var;
                    int M = cn.M(11.0f);
                    int i29 = m2;
                    jq3Var.setPadding(M, i29, cn.M(11.0f), i29);
                    io0 b = r8.b(jq3Var, m);
                    b.s(cn.M(24.0f));
                    b.r(cn.M(7.0f));
                    jq3Var.setBlurredBackground(b);
                    FrameLayout frameLayout = new FrameLayout(context2);
                    r12.H0 = frameLayout;
                    jq3Var.addView(frameLayout);
                    jq3Var.j(frameLayout, true, false);
                    jq3Var.setOnAnimatedHeightChangedListener(new hya(r12, (byte) 0));
                    vza vzaVar = new vza(r12, context2, eVar, this, h8cVar2);
                    r12.I0 = vzaVar;
                    frameLayout.addView(vzaVar);
                    jq3Var.setCallFragmentContextView(vzaVar);
                    r12.addView(jq3Var, mgf.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
                    vzaVar.setDelegate(new iya(r12));
                    io0 b2 = r8.b(r12.z0, m);
                    j19.s(b2, cn.M(18.0f), 6.666f);
                    r12.z0.setPadding(0, cn.M(7.0f), 0, cn.M(7.0f));
                    r12.z0.setClipToPadding(false);
                    r12.z0.setBackground(null);
                    r12.z0.setBlurredBackground(b2);
                    r12.z0.setOpen(false);
                    r12.addView(r12.z0, mgf.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
                    Context context3 = r12.getContext();
                    e eVar4 = r12.k1;
                    ?? wzaVar3 = new wza(r12, context3, eVar4, eVar4.getCurrentAccount(), r12.k0() ? 0L : r12.c1, h8cVar);
                    ?? r13 = r12;
                    r13.A0 = wzaVar3;
                    wzaVar3.d(r8, m);
                    wzaVar3.setShown(0.0f);
                    r13.addView(wzaVar3, mgf.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
                    if (r13.f == null) {
                        io0 b3 = r8.b(r13.s0, m);
                        j19.s(b3, cn.M(18.0f), 6.666f);
                        r13.s0.setBackground(b3);
                        z2 = false;
                        r13.s0.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                        r13.addView(r13.s0, mgf.e(-1, 50, 51));
                    } else {
                        z2 = false;
                    }
                    r13.n();
                    r1 = r13;
                    r142 = z2;
                } else {
                    r142 = 0;
                    r1 = r12;
                }
                r1.S1(r142);
                r1.D1(r142);
                r1.B(r142, r142);
                if (r1.O0[r142] >= 0) {
                    r1.M0(r142);
                }
                gzaVar2 = r1.P;
                if (gzaVar2 != null || i4 <= 0) {
                }
                gzaVar2.setInitialTabId(i4);
                return;
            }
            profileTab = chatFull2.main_tab;
        }
        iArr = iArr4;
        ko0 ko0Var32 = ko0Var2;
        if (i3 != 14) {
        }
        r12.P0 = i3;
        r12.Z0(i3);
        r12.W0 = chatFull2;
        r12.X0 = userFull;
        if (chatFull2 != null) {
        }
        r12.c1 = j3;
        i6 = 0;
        while (true) {
            p1bVarArr = r12.i1;
            if (i6 < p1bVarArr.length) {
            }
            i6++;
        }
        r12.k1 = eVar;
        r12.e = eVar.getActionBar();
        r12.f = eVar.getSimpleActionBar();
        int[] iArr72 = r12.f1;
        if (r12.f1() > 0) {
        }
        iArr72[0] = f1 > 6 ? Math.max(1, f1) : f1 == 7 ? 6 : 9;
        int[] iArr82 = r12.f1;
        if (r12.f1() > 0) {
        }
        iArr82[1] = f12 > 6 ? Math.max(1, f12) : f12 == 7 ? 6 : 9;
        j38 notificationCenter2 = eVar.getNotificationCenter();
        notificationCenter2.getClass();
        qra qraVar2 = new qra(notificationCenter2, (f38) r12);
        qraVar2.b(j38.X);
        qraVar2.b(j38.v);
        qraVar2.b(1);
        qraVar2.b(j38.J);
        qraVar2.b(j38.h2);
        qraVar2.b(j38.i2);
        qraVar2.b(j38.j2);
        qraVar2.b(j38.G5);
        qraVar2.b(j38.E5);
        qraVar2.b(j38.l3);
        qraVar2.b(j38.m3);
        qraVar2.b(j38.r);
        qraVar2.b(j38.M3);
        qraVar2.b(j38.d4);
        qraVar2.b(j38.h1);
        r12.w1 = qraVar2;
        while (i7 < 10) {
        }
        r12.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        r12.M0 = false;
        r12.N0 = null;
        wzaVar = r12.A0;
        if (wzaVar != null) {
        }
        r12.L0 = false;
        Drawable drawable2 = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
        r12.p0 = drawable2;
        n9c.x(r12, drawable2, l8c.V6, h8cVar2, PorterDuff.Mode.MULTIPLY);
        yza yzaVar2 = r12.z0;
        if (yzaVar2 == null) {
        }
        r12.z0 = H(context);
        while (i8 >= 0) {
        }
        r12.T0 = 0;
        r12.E0.clear();
        l1bVar = r12.K;
        if (l1bVar != null) {
        }
        if (r12 instanceof cr5) {
        }
        ImageView imageView3 = new ImageView(context2);
        r12.i0 = imageView3;
        imageView3.setContentDescription(xo6.M0(2131754834, "AccDescrMoreOptions"));
        imageView3.setTranslationY(cn.M(f));
        imageView3.setVisibility(4);
        if (r12.f == null) {
        }
        f2 = 2.0f;
        imageView3.setOnClickListener(new gya(r12, (byte) 0));
        c5bVar = r12.h;
        if (c5bVar != null) {
        }
        t7Var = r12.e0;
        if (t7Var != null) {
            EditTextBoldCursor searchField2 = t7Var.getSearchField();
            int i232 = l8c.A6;
            n9c.X(searchField2, i232, h8cVar2);
            n9c.D(searchField2, l8c.Bj, h8cVar2);
            n9c.v(searchField2, i232, h8cVar2);
        }
        r12.o0 = (byte) 0;
        ?? linearLayout2 = new LinearLayout(context2);
        r12.s0 = linearLayout2;
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setClickable(true);
        linearLayout2.setVisibility(4);
        ImageView imageView22 = new ImageView(context2);
        r12.t0 = imageView22;
        imageView22.setScaleType(ImageView.ScaleType.CENTER);
        ag0 ag0Var2 = new ag0(true);
        r12.u0 = ag0Var2;
        imageView22.setImageDrawable(ag0Var2);
        int i242 = l8c.s8;
        ag0Var2.a(r12.d0(i242));
        int i252 = l8c.t8;
        n9c.R(imageView22, l8c.c0(r12.d0(i252), 1), null, n9c.M(i252), h8cVar2);
        imageView22.setContentDescription(xo6.M0(2131751964, "Close"));
        linearLayout2.addView(imageView22, new LinearLayout.LayoutParams(cn.M(54.0f), -1));
        r12.E0.add(imageView22);
        imageView22.setOnClickListener(new gya(r12, (byte) 2));
        NumberTextView numberTextView2 = new NumberTextView(context2);
        r12.r0 = numberTextView2;
        numberTextView2.setTextSize(18);
        numberTextView2.setTypeface(cn.o());
        numberTextView2.setTextColor(r12.d0(i242));
        linearLayout2.addView(numberTextView2, mgf.m(1.0f, 0, -1, 18, 0, 0));
        r12.E0.add(numberTextView2);
        if (!km3.B(r12.c1)) {
        }
        r12.c0 = r12.F(context2, 101, R.drawable.msg_delete, xo6.M0(2131751521, "Delete"));
        r12.n = new u1b(r12, context2);
        r12.s = new n1b(r12, context2, 1);
        r12.w = new n1b(r12, context2, 2);
        r12.x = new n1b(r12, context2, 4);
        r12.y = new j1b(r12, context2, r12.k1.getCurrentAccount(), r12.k1.getResourceProvider());
        r12.H = new r0b(r12, context2);
        r12.U = new x0b(r12, context2, 1);
        r12.V = new x0b(r12, context2, 4);
        r12.W = new x0b(r12, context2, 3);
        r12.a0 = new u0b(r12, context2);
        r12.I = new p0b(r12, context2);
        r12.J = new n0b(r12, context2);
        r12.K = new l1b(r12, context2);
        r12.L = new m1b(r12, context2);
        if (!r12.y0()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", r12.k1.getUserConfig().e());
            bundle2.putInt("chatMode", 3);
            i0b i0bVar2 = new i0b(r12, context2, r12.k1.getParentLayout(), bundle2);
            r12.M = i0bVar2;
            long j52 = r12.c1;
            gy1 gy1Var2 = i0bVar2.a;
            gy1Var2.w4 = j52;
            gy1Var2.yb = true;
            i0bVar2.setClipToOutline(true);
            i0bVar2.setOutlineProvider(new j0b());
        }
        o0b o0bVar2 = new o0b(r12, context2);
        r12.Q = o0bVar2;
        if (r12.d == 0) {
        }
        r12.S = new k0b(r12, context2);
        r12.R = new m76(new l0b(r12));
        r12.T = new m0b(r12, context2);
        r12.r = new o1b(r12, context2);
        o0 = r12.o0();
        e eVar22 = r12.k1;
        if (!o0) {
        }
        if (r12.k1 instanceof ProfileActivity) {
        }
        z = true;
        if (r12.k1 instanceof ProfileActivity) {
        }
        r12.setWillNotDraw(false);
        int i272 = 0;
        i9 = -1;
        i10 = 0;
        r14 = z;
        while (true) {
            w0bVarArr = r12.b0;
            if (i10 < w0bVarArr.length) {
            }
            w0b w0bVar622 = r12.b0[i10];
            w0bVar622.r = new uza(r12, context2, w0bVar622.n, h8cVar2);
            r12.b0[i10].r.d(8, false);
            r12.b0[i10].r.setAnimateLayoutChange(true);
            r12.b0[i10].r.a.addOnLayoutChangeListener(new vn1(r12, (byte) 11));
            w0b w0bVar722 = r12.b0[i10];
            w0bVar722.addView(w0bVar722.r, mgf.c(-1.0f, -1));
            r12.b0[i10].r.setOnTouchListener(new x72((byte) 21));
            r12.b0[i10].r.e(true, false);
            r12.b0[i10].r.d.setText(xo6.M0(2131747733, "NoResult"));
            r12.b0[i10].r.f.setVisibility(8);
            r12.b0[i10].r.e.setText(xo6.L0(2131745366));
            r12.b0[i10].r.f.setVisibility(8);
            w0b w0bVar822 = r12.b0[i10];
            w0bVar822.r.addView(w0bVar822.n, mgf.d(-1, -1.0f, j38.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            w0b w0bVar922 = r12.b0[i10];
            w0bVar922.h.setEmptyView(w0bVar922.r);
            r12.b0[i10].h.x1(0, true);
            w0b w0bVar1022 = r12.b0[i10];
            w0bVar1022.x = new r97(w0bVar1022.h, w0bVar1022.s);
            i10++;
            i9 = i282;
            r14 = 1;
            j3 = j;
        }
        gzaVar = r12.P;
        if (gzaVar != null) {
        }
        fo1 fo1Var2 = new fo1(context2);
        r12.B0 = fo1Var2;
        fo1Var2.b0((int) (System.currentTimeMillis() / 1000), false, false);
        fo1Var2.setAlpha(0.0f);
        fo1Var2.setOverrideBackgroundColor(l8c.hd);
        fo1Var2.setTranslationY(-cn.M(48.0f));
        r12.addView(fo1Var2, mgf.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        while (r4 < r2) {
        }
        if (r12.I()) {
        }
        r1.S1(r142);
        r1.D1(r142);
        r1.B(r142, r142);
        if (r1.O0[r142] >= 0) {
        }
        gzaVar2 = r1.P;
        if (gzaVar2 != null) {
        }
    }

    public static xj G(int i, long j, h8c h8cVar, Context context) {
        xj xjVar = new xj(context, h8cVar);
        ImageView imageView = (ImageView) xjVar.d;
        TextView textView = (TextView) xjVar.c;
        if (i == 0) {
            if (km3.B(j)) {
                textView.setText(xo6.M0(2131747762, null));
                return xjVar;
            }
            textView.setText(xo6.M0(2131747764, null));
            return xjVar;
        }
        if (i == 1) {
            if (km3.B(j)) {
                textView.setText(xo6.M0(2131747723, null));
                return xjVar;
            }
            textView.setText(xo6.M0(2131747724, null));
            return xjVar;
        }
        if (i == 2) {
            if (km3.B(j)) {
                textView.setText(xo6.M0(2131747718, null));
                return xjVar;
            }
            textView.setText(xo6.M0(2131747719, null));
            return xjVar;
        }
        if (i == 3) {
            if (km3.B(j)) {
                textView.setText(xo6.M0(2131747720, null));
                return xjVar;
            }
            textView.setText(xo6.M0(2131747721, null));
            return xjVar;
        }
        if (i == 4) {
            if (km3.B(j)) {
                textView.setText(xo6.M0(2131747725, null));
                return xjVar;
            }
            textView.setText(xo6.M0(2131747726, null));
            return xjVar;
        }
        if (i == 5) {
            if (km3.B(j)) {
                textView.setText(xo6.M0(2131747722, null));
                return xjVar;
            }
            textView.setText(xo6.M0(2131747774, null));
            return xjVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(xo6.M0(2131747772, null));
            return xjVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return xjVar;
    }

    public static void K1(hza hzaVar, int i) {
        int i3;
        int i4;
        if (!r0(hzaVar) || i <= 0) {
            i3 = 0;
            i4 = 0;
        } else {
            iza izaVar = hzaVar.s;
            w42 w42Var = hzaVar.N;
            int i5 = izaVar.J;
            w42Var.b(i, e0(i5), i5, e0(i5));
            i3 = w42Var.d;
            i4 = w42Var.e;
        }
        if (hzaVar.h.getPaddingLeft() == i3 && hzaVar.h.getPaddingRight() == i4) {
            return;
        }
        kza kzaVar = hzaVar.h;
        kzaVar.setPadding(i3, kzaVar.getPaddingTop(), i4, hzaVar.h.getPaddingBottom());
    }

    public static int R(View view) {
        if (view instanceof d2b) {
            return ((d2b) view).getMessageId();
        }
        if (view instanceof aya) {
            return ((aya) view).getMessage().i1();
        }
        if (view instanceof wxa) {
            return ((wxa) view).getMessage().i1();
        }
        return 0;
    }

    public static TLRPC.ProfileTab Z(int i, boolean z) {
        if (i != 8 && i != 14 && !z) {
            return null;
        }
        if (i == 0) {
            return new TLRPC.TL_profileTabMedia();
        }
        if (i == 1) {
            return new TLRPC.TL_profileTabFiles();
        }
        if (i == 2) {
            return new TLRPC.TL_profileTabVoice();
        }
        if (i == 3) {
            return new TLRPC.TL_profileTabLinks();
        }
        if (i == 4) {
            return new TLRPC.TL_profileTabMusic();
        }
        if (i == 5) {
            return new TLRPC.TL_profileTabGifs();
        }
        if (i == 8) {
            return new TLRPC.TL_profileTabPosts();
        }
        if (i != 14) {
            return null;
        }
        return new TLRPC.TL_profileTabGifts();
    }

    public static int a0(TLRPC.ProfileTab profileTab) {
        if (profileTab instanceof TLRPC.TL_profileTabPosts) {
            return 8;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMedia) {
            return 0;
        }
        if (profileTab instanceof TLRPC.TL_profileTabGifts) {
            return 14;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMusic) {
            return 4;
        }
        if (profileTab instanceof TLRPC.TL_profileTabVoice) {
            return 2;
        }
        if (profileTab instanceof TLRPC.TL_profileTabLinks) {
            return 3;
        }
        if (profileTab instanceof TLRPC.TL_profileTabFiles) {
            return 1;
        }
        return profileTab instanceof TLRPC.TL_profileTabGifs ? 5 : -1;
    }

    public static int e0(int i) {
        return cn.M(i >= 9 ? 1.0f : 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getPlaylistTopicId() {
        if (hh2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private x1b getReorderingAlbumAdapter() {
        return z1(y1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public upb getStoriesController() {
        return pq7.v1(this.k1.getCurrentAccount()).R1();
    }

    public static int k1(uo9 uo9Var) {
        int i = 0;
        if (uo9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = uo9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof d2b) {
            uo9Var.getLayoutManager().getClass();
            i = ((hp9) childAt.getLayoutParams()).b.bottom;
        }
        return measuredHeight + i;
    }

    public static boolean m0(int i) {
        return i == 8 || i == 9 || z0(i);
    }

    public static void q1(int i, View view) {
        if (view == null || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.topMargin != i) {
            marginLayoutParams.topMargin = i;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static boolean r0(w0b w0bVar) {
        kza kzaVar;
        return (w0bVar == null || (kzaVar = w0bVar.h) == null || !(kzaVar.getAdapter() instanceof u1b)) ? false : true;
    }

    public static void s1(w0b w0bVar, p1b[] p1bVarArr, boolean z) {
        aha ahaVar;
        if (!z) {
            if (w0bVar.H == null || (ahaVar = w0bVar.I) == null) {
                return;
            }
            cn.r(ahaVar);
            w0bVar.I.run();
            w0bVar.I = null;
            w0bVar.H = null;
            return;
        }
        if (yxa.r1 <= 0 || w0bVar.H != null || w0bVar.J || w0bVar.h.getFastScroll() == null || !w0bVar.h.getFastScroll().e0 || w0bVar.h.getFastScroll().getVisibility() != 0 || p1bVarArr[0].c() < 50) {
            return;
        }
        int i = yxa.r1;
        int i3 = i - 1;
        if (i != i3) {
            yxa.r1 = i3;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", yxa.r1).apply();
        }
        w0bVar.J = true;
        Context context = w0bVar.getContext();
        p89 p89Var = new p89(context, (byte) 6);
        TextView textView = new TextView(context);
        rl4.u(14.0f, 2131744961, 1, textView, null);
        textView.setMaxLines(3);
        int i4 = l8c.ag;
        n9c.X(textView, i4, null);
        int M = cn.M(6.0f);
        int i5 = l8c.bg;
        ShapeDrawable Z = l8c.Z(M, l8c.v0(null, i5, false));
        j9c M2 = n9c.M(i5);
        p89Var.setBackground(Z);
        n9c.j(p89Var, Z, M2, null, null);
        p89Var.addView(textView, mgf.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        eya eyaVar = new eya(context);
        eyaVar.a = new Random();
        Paint paint = new Paint(1);
        eyaVar.b = paint;
        Paint paint2 = new Paint(1);
        eyaVar.c = paint2;
        eyaVar.f = 1.0f;
        eyaVar.h = 0.0f;
        paint.setColor(or2.p(l8c.v0(null, i4, false), 76));
        paint2.setColor(l8c.v0(null, i4, false));
        Paint paint3 = new Paint();
        eyaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, cn.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        eyaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        p89Var.addView(eyaVar, mgf.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        w0bVar.H = p89Var;
        w0bVar.addView(p89Var, mgf.c(-2.0f, -2));
        w0bVar.H.setAlpha(0.0f);
        w0bVar.H.setScaleX(0.8f);
        w0bVar.H.setScaleY(0.8f);
        w0bVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        w0bVar.invalidate();
        aha ahaVar2 = new aha((Object) w0bVar, (Object) p89Var, (byte) 15);
        w0bVar.I = ahaVar2;
        cn.h3(ahaVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        v4b v4bVar = this.f;
        if (v4bVar != null) {
            v4bVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(v0b v0bVar) {
        if (!this.R1 || v0bVar == null) {
            return;
        }
        v0bVar.m3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v0bVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i3 = -this.T1;
            if (i == i3 && marginLayoutParams.bottomMargin == (-this.U1)) {
                return;
            }
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = -this.U1;
            v0bVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        y4b y4bVar = this.A1;
        if (y4bVar != null) {
            y4bVar.c(z, true);
            return;
        }
        TextView textView = this.h0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new rya(this, z, b)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSearchItemVisibility(int i) {
        t7 t7Var = this.e0;
        if (t7Var == null) {
            return;
        }
        if (this.f != null) {
            B(true, true);
        } else {
            t7Var.setVisibility(i);
        }
    }

    public static boolean z0(int i) {
        return (i & (-65536)) == 65536;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(w0b w0bVar, uo9 uo9Var, di6 di6Var) {
        int i;
        int i3;
        boolean[] zArr;
        vp9 N;
        kza kzaVar;
        mpb mpbVar;
        if (this.z1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (uo9Var.getFastScroll() == null || !uo9Var.getFastScroll().n || currentTimeMillis - w0bVar.a >= 300) {
                w0bVar.a = currentTimeMillis;
                if (this.M0 && this.L0 && w0bVar.y != 11) {
                    return;
                }
                int i4 = 7;
                if (w0bVar.y != 7) {
                    int K0 = di6Var.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(di6Var.M0() - K0) + 1;
                    int b = uo9Var.getAdapter() == null ? 0 : uo9Var.getAdapter().b();
                    int i5 = w0bVar.y;
                    int[] iArr = this.f1;
                    p1b[] p1bVarArr = this.i1;
                    if (i5 == 0 || i5 == 1 || i5 == 2 || i5 == 4) {
                        p1b p1bVar = p1bVarArr[i5];
                        b = p1bVar.a.size() + p1bVar.m;
                        p1b p1bVar2 = p1bVarArr[i5];
                        if (p1bVar2.h && p1bVar2.e.size() > 2 && w0bVar.y == 0 && p1bVarArr[i5].a.size() != 0) {
                            float f = i5 == 0 ? iArr[0] : 1;
                            int measuredHeight = (int) ((uo9Var.getMeasuredHeight() / (uo9Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((a1b) p1bVarArr[i5].e.get(1)).b) {
                                measuredHeight = ((a1b) p1bVarArr[i5].e.get(1)).b;
                            }
                            if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < p1bVarArr[i5].m && p1bVarArr[0].m - i > measuredHeight)) {
                                s89 s89Var = new s89((Object) this, i5, (Object) uo9Var, (byte) 9);
                                this.z1 = s89Var;
                                cn.g3(s89Var);
                                return;
                            }
                        }
                    }
                    int i6 = w0bVar.y;
                    if (i6 != 7) {
                        boolean m0 = m0(i6);
                        int i7 = w0bVar.y;
                        if (m0) {
                            x1b B1 = B1(i7);
                            if (B1 == null || (mpbVar = B1.s) == null || K0 + abs <= mpbVar.i() - iArr[1]) {
                                return;
                            }
                            B1.Q();
                            return;
                        }
                        int i8 = 6;
                        if (i7 == 6) {
                            if (abs > 0) {
                                p0b p0bVar = this.I;
                                boolean z = p0bVar.h;
                                ArrayList arrayList = p0bVar.d;
                                if (z || p0bVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                                    return;
                                }
                                p0bVar.E(((TLRPC.Chat) y50.g(1, arrayList)).id);
                                return;
                            }
                            return;
                        }
                        e eVar = this.k1;
                        if (i7 == 11) {
                            int i9 = 0;
                            int i10 = -1;
                            while (true) {
                                int childCount = w0bVar.h.getChildCount();
                                kzaVar = w0bVar.h;
                                if (i9 >= childCount) {
                                    break;
                                }
                                View childAt = kzaVar.getChildAt(i9);
                                w0bVar.h.getClass();
                                i10 = Math.max(RecyclerView.U(childAt), i10);
                                i9++;
                            }
                            zo9 adapter = kzaVar.getAdapter();
                            m1b m1bVar = this.L;
                            int i11 = i10 + 1;
                            if (adapter != m1bVar) {
                                if (i11 >= eVar.getMessagesController().I1().i.size()) {
                                    eVar.getMessagesController().I1().g(false);
                                    return;
                                }
                                return;
                            } else {
                                if (i11 < m1bVar.h.size() + m1bVar.e.size() || m1bVar.s || m1bVar.r) {
                                    return;
                                }
                                m1bVar.r = true;
                                m1bVar.F();
                                return;
                            }
                        }
                        if (i7 == 10 || i7 == 12 || i7 == 13 || i7 == 14) {
                            return;
                        }
                        int i12 = i7 == 0 ? 3 : i7 == 5 ? 10 : 6;
                        int i13 = i7 == 15 ? 8 : i7;
                        if (abs + K0 > b - i12 || p1bVarArr[i13].o) {
                            p1b p1bVar3 = p1bVarArr[i13];
                            if (!p1bVar3.g) {
                                if (i7 == 0) {
                                    byte b2 = p1bVarArr[0].q;
                                    if (b2 != 1) {
                                        if (b2 != 2) {
                                            i3 = 0;
                                            zArr = p1bVar3.i;
                                            if (zArr[0]) {
                                                p1bVar3.g = true;
                                                eVar.getMediaDataController().R0(this.c1, 50, p1bVarArr[i13].j[0], 0, i3, this.d, 1, eVar.getClassGuid(), p1bVarArr[i13].p, null, null);
                                            } else if (this.V0 != 0 && !zArr[1]) {
                                                p1bVar3.g = true;
                                                eVar.getMediaDataController().R0(this.V0, 50, p1bVarArr[i13].j[1], 0, i3, this.d, 1, eVar.getClassGuid(), p1bVarArr[i13].p, null, null);
                                            }
                                        }
                                        i3 = i4;
                                        zArr = p1bVar3.i;
                                        if (zArr[0]) {
                                        }
                                    }
                                    i3 = i8;
                                    zArr = p1bVar3.i;
                                    if (zArr[0]) {
                                    }
                                } else {
                                    i8 = 2;
                                    if (i7 == 1) {
                                        i3 = 1;
                                    } else {
                                        if (i7 != 2) {
                                            i4 = 4;
                                            if (i7 != 4) {
                                                i3 = i7 == 5 ? 5 : i7 == 15 ? 8 : 3;
                                            }
                                            i3 = i4;
                                        }
                                        i3 = i8;
                                    }
                                    zArr = p1bVar3.i;
                                    if (zArr[0]) {
                                    }
                                }
                            }
                        }
                        int i14 = p1bVarArr[i13].m;
                        if (i13 == 0) {
                            i14 = this.n.L(0);
                        }
                        if (K0 - i14 < i12 + 1) {
                            p1b p1bVar4 = p1bVarArr[i13];
                            if (!p1bVar4.g && !p1bVar4.l && !p1bVar4.o) {
                                N0(w0bVar.y);
                            }
                        }
                        w0b w0bVar2 = this.b0[0];
                        if (w0bVar2.h == uo9Var) {
                            int i15 = w0bVar2.y;
                            if ((i15 != 0 && i15 != 5) || K0 == -1 || (N = uo9Var.N(K0)) == null) {
                                return;
                            }
                            int i16 = N.f;
                            if (i16 == 0 || i16 == 12) {
                                View view = N.a;
                                boolean z2 = view instanceof e2b;
                                fo1 fo1Var = this.B0;
                                if (!z2) {
                                    if (view instanceof t13) {
                                        fo1Var.b0(((t13) view).getDate(), false, true);
                                    }
                                } else {
                                    e2b e2bVar = (e2b) view;
                                    fi7 fi7Var = e2bVar.e <= 0 ? null : e2bVar.b[0];
                                    if (fi7Var != null) {
                                        fo1Var.b0(fi7Var.k.date, false, true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean A0() {
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || z0(getClosestTab())) && this.r1)) {
            return false;
        }
        dza dzaVar = this.O;
        if (dzaVar != null && dzaVar.h()) {
            return false;
        }
        gza gzaVar = this.P;
        return ((gzaVar != null && gzaVar.f) || s0() || this.Z0) ? false : true;
    }

    public final z1b A1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (z1b) this.b2.get(num);
    }

    public final void B(boolean z, boolean z2) {
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.f2 && !u0();
            t7 t7Var = this.e0;
            if (t7Var != null) {
                ((c5b) t7Var).Y(z4 && q() && (v0(closestTab) || (closestTab == 11 && k0())), z);
            }
            c5b c5bVar = this.h;
            if (c5bVar != null) {
                if (z4 && q() && !n0() && h0(closestTab)) {
                    z3 = true;
                }
                c5bVar.Y(z3, z2);
            }
        }
    }

    public final void B0(int i, int i3, int i4, boolean z) {
        w();
        p1b[] p1bVarArr = this.i1;
        p1bVarArr[i].a.clear();
        p1bVarArr[i].b[0].clear();
        p1bVarArr[i].b[1].clear();
        p1b p1bVar = p1bVarArr[i];
        p1bVar.j[0] = i3;
        p1bVar.i[0] = false;
        p1bVar.l = false;
        p1bVar.m = i4;
        p1bVar.n = (p1bVar.c() - i4) - 1;
        p1b p1bVar2 = p1bVarArr[i];
        if (p1bVar2.n < 0) {
            p1bVar2.n = 0;
        }
        p1bVar2.k = i3;
        p1bVar2.o = true;
        p1bVar2.g = false;
        p1bVar2.p++;
        w0b Q = Q(i);
        if (Q != null && Q.h.getAdapter() != null) {
            Q.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        w();
        int i5 = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i5 >= w0bVarArr.length) {
                return;
            }
            w0b w0bVar = w0bVarArr[i5];
            if (w0bVar.y == i) {
                w0bVar.s.g1(Math.min(p1bVarArr[i].c() - 1, p1bVarArr[i].m), 0);
            }
            i5++;
        }
    }

    public final x1b B1(int i) {
        z1b A1;
        if (i == 8) {
            return this.S;
        }
        if (i == 9) {
            return this.T;
        }
        if (!z0(i) || (A1 = A1(i)) == null) {
            return null;
        }
        return A1.c;
    }

    public final void C() {
        float abs;
        float measuredWidth;
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[0];
        if (w0bVar == null || w0bVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        gza gzaVar = this.P;
        if (gzaVar != null) {
            char c = (!m0(w0bVar.y) || w0bVarArr[0].y == 9) ? (char) 0 : (char) 1;
            if (c == (w0bVarArr[1].getVisibility() == 0 ? (!m0(w0bVarArr[1].y) || w0bVarArr[1].y == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = w0bVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                gzaVar.setTranslationX(measuredWidth);
            } else {
                gzaVar.setTranslationX(w0bVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(gzaVar.getTranslationX()) / gzaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < w0bVarArr.length; i++) {
                if (w0bVarArr[i].getVisibility() == 0) {
                    kza kzaVar = w0bVarArr[i].h;
                    View childAt = kzaVar.getChildCount() == 0 ? null : kzaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (w0bVarArr[i].getTranslationX() / w0bVarArr[i].getMeasuredWidth())) * (w0bVarArr[i].e() ? Math.max(-cn.M(48.0f), w0bVarArr[i].d() - kzaVar.getPaddingTop()) : (childAt == null ? -1 : RecyclerView.U(childAt)) == 0 ? childAt.getY() - kzaVar.getPaddingTop() : kzaVar.getChildCount() == 0 ? 0.0f : -cn.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / cn.O(48.0f)));
            float V1 = cn.V1(0.9f, 1.0f, l);
            gzaVar.setAlpha(l);
            gzaVar.setScaleX(V1);
            gzaVar.setScaleY(V1);
            gzaVar.setTranslationY(this.B1 + f2);
            f = abs;
        }
        jq3 jq3Var = this.G0;
        if (jq3Var != null) {
            jq3Var.setTranslationY(this.B1);
        }
        if (this.L1 != f) {
            this.L1 = f;
            invalidate();
        }
    }

    public final /* synthetic */ void C0(String str) {
        getStoriesController().q(this.c1, str, new zya(this, (byte) 0));
    }

    public final int C1(zo9 zo9Var) {
        if (zo9Var == this.S) {
            return 8;
        }
        if (zo9Var == this.T) {
            return 9;
        }
        for (z1b z1bVar : this.b2.values()) {
            if (z1bVar.c == zo9Var) {
                return z1bVar.a;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D() {
        AnimatorSet animatorSet;
        if (!this.Z0) {
            return false;
        }
        boolean z = this.b1;
        w0b[] w0bVarArr = this.b0;
        if (!z) {
            if (Math.abs(w0bVarArr[1].getTranslationX()) < 1.0f) {
                w0bVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.a1 ? -1 : 1));
                w0bVarArr[1].setTranslationX(0.0f);
                animatorSet = this.Y0;
                if (animatorSet != null) {
                }
                this.Z0 = false;
            }
            Z0(getTabProgress());
            return this.Z0;
        }
        if (Math.abs(w0bVarArr[0].getTranslationX()) < 1.0f) {
            w0bVarArr[0].setTranslationX(0.0f);
            w0bVarArr[1].setTranslationX(w0bVarArr[0].getMeasuredWidth() * (this.a1 ? 1 : -1));
            animatorSet = this.Y0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Y0 = null;
            }
            this.Z0 = false;
        }
        Z0(getTabProgress());
        return this.Z0;
    }

    public final void D0(TL_stories.StoryItem storyItem, npb npbVar) {
        getStoriesController().b(npbVar.a, this.c1, storyItem);
        cn.h3(new aha((Object) this, (Object) npbVar, (byte) 17), 100L);
    }

    public final void D1(boolean z) {
        w0b[] w0bVarArr;
        w0b[] w0bVarArr2;
        t7 t7Var;
        np9 np9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        np9 np9Var2;
        int i;
        byte b;
        int i3;
        boolean z5;
        np9 np9Var3;
        int i4;
        int i5;
        boolean z6;
        np9 np9Var4;
        w();
        dza dzaVar = this.O;
        if (dzaVar != null) {
            dzaVar.j();
        }
        int i6 = 0;
        while (true) {
            w0bVarArr = this.b0;
            if (i6 >= w0bVarArr.length) {
                break;
            }
            w0bVarArr[i6].h.I0();
            i6++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w0bVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = cn.M(O0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        zo9 adapter = w0bVarArr[z ? 1 : 0].h.getAdapter();
        zo9 zo9Var = this.S;
        m76 m76Var = this.R;
        if (adapter == zo9Var) {
            m76Var.h(null);
        }
        boolean z7 = this.M0;
        v4b v4bVar = this.f;
        q0b q0bVar = this.s1;
        a aVar = this.e;
        j1b j1bVar = this.y;
        t7 t7Var2 = this.e0;
        int i7 = 100;
        if (z7 && this.L0) {
            w0b w0bVar = w0bVarArr[z ? 1 : 0];
            if (w0bVar.f == null) {
                w0bVar.f = new np9();
            }
            w0b w0bVar2 = w0bVarArr[z ? 1 : 0];
            np9 np9Var5 = w0bVar2.f;
            m1b m1bVar = this.L;
            u0b u0bVar = this.a0;
            x0b x0bVar = this.V;
            x0b x0bVar2 = this.W;
            x0b x0bVar3 = this.U;
            if (z) {
                int i8 = w0bVar2.y;
                if (i8 != 0) {
                    np9Var4 = np9Var5;
                    if (i8 != 2 && i8 != 5 && i8 != 6 && (i8 != 7 || q0bVar.e0())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i9 = w0bVarArr[z ? 1 : 0].y;
                        if (i9 == 1) {
                            if (x0bVar3 != null) {
                                x0bVar3.G(obj, false);
                                if (adapter != x0bVar3) {
                                    j1(adapter);
                                    w0bVarArr[z ? 1 : 0].h.setAdapter(x0bVar3);
                                }
                            }
                        } else if (i9 == 3) {
                            if (x0bVar2 != null) {
                                x0bVar2.G(obj, false);
                                if (adapter != x0bVar2) {
                                    j1(adapter);
                                    w0bVarArr[z ? 1 : 0].h.setAdapter(x0bVar2);
                                }
                            }
                        } else if (i9 == 4) {
                            if (x0bVar != null) {
                                x0bVar.G(obj, false);
                                if (adapter != x0bVar) {
                                    j1(adapter);
                                    w0bVarArr[z ? 1 : 0].h.setAdapter(x0bVar);
                                }
                            }
                        } else if (i9 == 7) {
                            if (u0bVar != null) {
                                u0bVar.F(obj, false);
                                if (adapter != u0bVar) {
                                    j1(adapter);
                                    w0bVarArr[z ? 1 : 0].h.setAdapter(u0bVar);
                                }
                            }
                        } else if (i9 == 11) {
                            if (m1bVar != null) {
                                m1bVar.E(this.N0, obj);
                                if (adapter != m1bVar) {
                                    j1(adapter);
                                    w0bVarArr[z ? 1 : 0].h.setAdapter(m1bVar);
                                }
                            }
                        } else if (i9 == 15 && j1bVar != null && adapter != j1bVar) {
                            j1(adapter);
                            kza kzaVar = w0bVarArr[z ? 1 : 0].h;
                            j1bVar.r = kzaVar;
                            kzaVar.setAdapter(j1bVar);
                        }
                    }
                }
                this.M0 = false;
                wza wzaVar = this.A0;
                if (wzaVar != null) {
                    wzaVar.g(false);
                }
                this.L0 = false;
                D1(true);
                return;
            }
            np9Var4 = np9Var5;
            if (w0bVar2.h != null) {
                int i10 = w0bVar2.y;
                if (i10 == 1) {
                    if (adapter != x0bVar3) {
                        j1(adapter);
                        w0bVarArr[z ? 1 : 0].h.setAdapter(x0bVar3);
                    }
                    x0bVar3.f();
                } else if (i10 == 3) {
                    if (adapter != x0bVar2) {
                        j1(adapter);
                        w0bVarArr[z ? 1 : 0].h.setAdapter(x0bVar2);
                    }
                    x0bVar2.f();
                } else if (i10 == 4) {
                    if (adapter != x0bVar) {
                        j1(adapter);
                        w0bVarArr[z ? 1 : 0].h.setAdapter(x0bVar);
                    }
                    x0bVar.f();
                } else if (i10 == 7) {
                    if (adapter != u0bVar) {
                        j1(adapter);
                        w0bVarArr[z ? 1 : 0].h.setAdapter(u0bVar);
                    }
                    u0bVar.f();
                } else if (i10 == 11) {
                    if (adapter != m1bVar) {
                        j1(adapter);
                        w0bVarArr[z ? 1 : 0].h.setAdapter(m1bVar);
                    }
                    m1bVar.f();
                }
            }
            w0bVarArr2 = w0bVarArr;
            t7Var = t7Var2;
            np9Var3 = np9Var4;
            b = 4;
            z4 = false;
            z5 = false;
            i3 = 8;
        } else {
            w0b w0bVar3 = w0bVarArr[z ? 1 : 0];
            if (w0bVar3.e == null) {
                w0bVar3.e = new np9();
            }
            w0b w0bVar4 = w0bVarArr[z ? 1 : 0];
            np9 np9Var6 = w0bVar4.e;
            w0bVar4.h.setPinnedHeaderShadowDrawable(null);
            int i11 = w0bVarArr[z ? 1 : 0].y;
            if (i11 == 8 || z0(i11)) {
                layoutParams.topMargin = cn.M(O0());
            }
            kza kzaVar2 = w0bVarArr[z ? 1 : 0].h;
            int paddingLeft = kzaVar2.getPaddingLeft();
            w0b w0bVar5 = w0bVarArr[z ? 1 : 0];
            w0bVarArr2 = w0bVarArr;
            kza kzaVar3 = w0bVar5.h;
            int U = U(w0bVar5.y);
            kzaVar3.k3 = U;
            int paddingRight = w0bVarArr2[z ? 1 : 0].h.getPaddingRight();
            kza kzaVar4 = w0bVarArr2[z ? 1 : 0].h;
            int T = T(y0());
            kzaVar4.l3 = T;
            kzaVar2.setPadding(paddingLeft, U, paddingRight, T);
            int i12 = w0bVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            zo9 zo9Var2 = this.s;
            p0b p0bVar = this.I;
            l1b l1bVar = this.K;
            View view = this.N;
            i0b i0bVar = this.M;
            t7Var = t7Var2;
            p1b[] p1bVarArr = this.i1;
            if (i12 == 0) {
                zo9 zo9Var3 = this.n;
                if (adapter != zo9Var3) {
                    j1(adapter);
                    w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var3);
                }
                int i13 = -cn.M(1.0f);
                layoutParams.rightMargin = i13;
                layoutParams.leftMargin = i13;
                p1b p1bVar = p1bVarArr[0];
                boolean z8 = p1bVar.h && !p1bVar.e.isEmpty();
                i7 = iArr[0];
                w0bVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                np9Var = p1bVarArr[0].t;
                z4 = z8;
                z2 = false;
            } else {
                if (i12 == 1) {
                    p1b p1bVar2 = p1bVarArr[1];
                    z3 = p1bVar2.h && !p1bVar2.e.isEmpty();
                    if (adapter != zo9Var2) {
                        j1(adapter);
                        w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var2);
                    }
                } else if (i12 == 2) {
                    p1b p1bVar3 = p1bVarArr[2];
                    z3 = p1bVar3.h && !p1bVar3.e.isEmpty();
                    zo9 zo9Var4 = this.w;
                    if (adapter != zo9Var4) {
                        j1(adapter);
                        w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var4);
                    }
                } else {
                    if (i12 == 3) {
                        zo9 zo9Var5 = this.r;
                        if (adapter != zo9Var5) {
                            j1(adapter);
                            w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var5);
                        }
                    } else if (i12 == 4) {
                        p1b p1bVar4 = p1bVarArr[4];
                        z3 = p1bVar4.h && !p1bVar4.e.isEmpty();
                        zo9 zo9Var6 = this.x;
                        if (adapter != zo9Var6) {
                            j1(adapter);
                            w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var6);
                        }
                    } else {
                        if (i12 == 5) {
                            zo9 zo9Var7 = this.H;
                            if (adapter != zo9Var7) {
                                j1(adapter);
                                w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var7);
                            }
                        } else if (i12 == 15) {
                            if (adapter != j1bVar) {
                                j1(adapter);
                                kza kzaVar5 = w0bVarArr2[z ? 1 : 0].h;
                                j1bVar.r = kzaVar5;
                                kzaVar5.setAdapter(j1bVar);
                            }
                        } else if (i12 == 6) {
                            if (adapter != p0bVar) {
                                j1(adapter);
                                w0bVarArr2[z ? 1 : 0].h.setAdapter(p0bVar);
                            }
                        } else if (i12 == 7) {
                            zo9 zo9Var8 = this.Q;
                            if (adapter != zo9Var8) {
                                j1(adapter);
                                w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var8);
                            }
                        } else if (m0(i12)) {
                            zo9 B1 = B1(w0bVarArr2[z ? 1 : 0].y);
                            if (adapter != B1) {
                                j1(adapter);
                                w0bVarArr2[z ? 1 : 0].h.setAdapter(B1);
                                w0bVarArr2[z ? 1 : 0].h.getClass();
                            }
                            w0b w0bVar6 = w0bVarArr2[z ? 1 : 0];
                            if (w0bVar6.y != 9) {
                                m76Var.h(w0bVar6.h);
                            }
                            i7 = iArr[1];
                        } else {
                            int i14 = w0bVarArr2[z ? 1 : 0].y;
                            if (i14 == 10) {
                                zo9 zo9Var9 = this.J;
                                if (adapter != zo9Var9) {
                                    j1(adapter);
                                    w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var9);
                                }
                            } else if (i14 == 11) {
                                if (adapter != l1bVar) {
                                    j1(adapter);
                                    w0bVarArr2[z ? 1 : 0].h.setAdapter(l1bVar);
                                    m76 m76Var2 = l1bVar.w;
                                    kza kzaVar6 = w0bVarArr2[z ? 1 : 0].h;
                                    l1bVar.s = kzaVar6;
                                    m76Var2.h(kzaVar6);
                                }
                                np9Var = l1bVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i14 == 12) {
                                if (adapter != null) {
                                    j1(adapter);
                                    w0bVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (i0bVar.getParent() != w0bVarArr2[z ? 1 : 0]) {
                                    cn.F2(i0bVar);
                                    w0bVarArr2[z ? 1 : 0].addView(i0bVar, mgf.d(-1, -1.0f, j38.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    q1(cn.M(56.0f) + this.S1, i0bVar);
                                }
                            } else if (i14 == 13) {
                                if (adapter != null) {
                                    j1(adapter);
                                    w0bVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != w0bVarArr2[z ? 1 : 0]) {
                                    cn.F2(view);
                                    w0bVarArr2[z ? 1 : 0].addView(view);
                                    q1(this.S1, view);
                                }
                            } else if (i14 == 14) {
                                if (adapter != null) {
                                    j1(adapter);
                                    w0bVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (dzaVar != null && dzaVar.getParent() != w0bVarArr2[z ? 1 : 0]) {
                                    cn.F2(dzaVar);
                                    w0bVarArr2[z ? 1 : 0].addView(dzaVar);
                                    w0bVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        np9Var = np9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    np9Var = np9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                np9Var = np9Var6;
                z2 = true;
            }
            N1(w0bVarArr2[z ? 1 : 0]);
            if (z2) {
                w0bVarArr2[z ? 1 : 0].h.setSections(false);
                np9Var2 = np9Var;
            } else {
                kza kzaVar7 = w0bVarArr2[z ? 1 : 0].h;
                kzaVar7.getClass();
                np9Var2 = np9Var;
                n9c.l(kzaVar7, 20, l8c.c6, kzaVar7.r2);
                kzaVar7.X2 = false;
                kzaVar7.L2 = null;
                kzaVar7.M2 = null;
                kzaVar7.P2 = 0.0f;
                kzaVar7.Q2 = null;
                kzaVar7.R2 = null;
                kzaVar7.N2 = null;
                go9 go9Var = kzaVar7.K2;
                if (go9Var != null) {
                    kzaVar7.v0(go9Var);
                    kzaVar7.K2 = null;
                }
                vm0 vm0Var = kzaVar7.V2;
                if (vm0Var != null) {
                    kzaVar7.v0(vm0Var);
                    kzaVar7.V2 = null;
                }
            }
            M1(w0bVarArr2[z ? 1 : 0]);
            w0b w0bVar7 = w0bVarArr2[z ? 1 : 0];
            int i15 = w0bVar7.y;
            kza kzaVar8 = w0bVar7.h;
            if (i15 == 11) {
                kzaVar8.setItemAnimator(w0bVar7.d);
            } else {
                kzaVar8.setItemAnimator(null);
                if (l1bVar != null && w0bVarArr2[z ? 1 : 0].h == l1bVar.s) {
                    m76 m76Var3 = l1bVar.w;
                    l1bVar.s = null;
                    m76Var3.h(null);
                }
            }
            if (i0bVar != null && w0bVarArr2[z ? 1 : 0].y != 12 && i0bVar.getParent() == w0bVarArr2[z ? 1 : 0]) {
                i0bVar.a.onRemoveFromParent();
                w0bVarArr2[z ? 1 : 0].removeView(i0bVar);
            }
            if (view != null && w0bVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                w0b w0bVar8 = w0bVarArr2[z ? 1 : 0];
                if (parent == w0bVar8) {
                    w0bVar8.removeView(view);
                }
            }
            if (dzaVar != null && w0bVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = dzaVar.getParent();
                w0b w0bVar9 = w0bVarArr2[z ? 1 : 0];
                if (parent2 == w0bVar9) {
                    w0bVar9.removeView(dzaVar);
                }
            }
            int i16 = w0bVarArr2[z ? 1 : 0].y;
            if (i16 != 0 && i16 != 11 && !m0(i16) && (i4 = w0bVarArr2[z ? 1 : 0].y) != 2 && i4 != 5 && i4 != 6 && ((i4 != 7 || q0bVar.e0()) && (i5 = w0bVarArr2[z ? 1 : 0].y) != 10 && i5 != 13 && i5 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (!(v4bVar != null ? v4bVar.Q : aVar.r0)) {
                            if (q()) {
                                this.o0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                setSearchItemVisibility(y0() ? 8 : 4);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.f0 = W(f);
                            P1(1.0f - f);
                            z6 = false;
                        }
                    }
                    z6 = false;
                    this.o0 = (byte) 0;
                    this.f0 = 1.0f;
                } else {
                    z6 = false;
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (q()) {
                            this.o0 = (byte) 0;
                            this.f0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            setSearchItemVisibility(y0() ? 8 : 4);
                            this.f0 = 0.0f;
                        }
                    }
                }
                L1(z6);
            } else if (z) {
                this.o0 = (byte) 2;
            } else {
                this.o0 = (byte) 0;
                if (t7Var != null) {
                    setSearchItemVisibility((y0() || this.M0) ? 8 : 4);
                }
            }
            int i17 = w0bVarArr2[z ? 1 : 0].y;
            if (i17 == 6) {
                if (!p0bVar.e && !p0bVar.h && p0bVar.d.isEmpty()) {
                    p0bVar.E(0L);
                }
            } else if (i17 != 7) {
                if (m0(i17)) {
                    x1b B12 = B1(w0bVarArr2[z ? 1 : 0].y);
                    if (B12 != null) {
                        mpb mpbVar = B12.s;
                        B12.Q();
                        w0bVarArr2[z ? 1 : 0].r.e(mpbVar != null && (mpbVar.k() || (f0() && mpbVar.g() > 0)), z);
                        z4 = (mpbVar == null || mpbVar.g() <= 0 || w0()) ? false : true;
                    }
                } else {
                    int i18 = w0bVarArr2[z ? 1 : 0].y;
                    if (i18 != 10 && i18 != 11 && i18 != 12 && i18 != 13 && i18 != 14) {
                        if (i18 == 15) {
                            i18 = 8;
                        }
                        p1b p1bVar5 = p1bVarArr[i18];
                        if (!p1bVar5.g && !p1bVar5.i[0] && p1bVar5.a.isEmpty()) {
                            p1bVarArr[i18].g = true;
                            zo9Var2.f();
                            if (i18 == 0) {
                                byte b2 = p1bVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i, this.d, 1, eVar.getClassGuid(), p1bVarArr[i].p, null, null);
                            }
                            i = i18;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i, this.d, 1, eVar2.getClassGuid(), p1bVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i19 = w0bVarArr2[z ? 1 : 0].y;
            if (i19 == 8 || z0(i19)) {
                b = 4;
                w0b w0bVar10 = w0bVarArr2[z ? 1 : 0];
                uza uzaVar = w0bVar10.r;
                boolean z0 = z0(w0bVar10.y);
                int y1 = y1(w0bVarArr2[z ? 1 : 0].y);
                yg0 yg0Var = uzaVar.b;
                f81 f81Var = uzaVar.f;
                yg0Var.setVisibility((z0 || x0() || o0()) ? 8 : 0);
                if (z0) {
                    f81Var.setVisibility(0);
                    f81Var.h(xo6.M0(2131744255, null), false);
                    i3 = 8;
                } else if (x0()) {
                    i3 = 8;
                    f81Var.setVisibility(8);
                } else {
                    i3 = 8;
                    uzaVar.setStickerType(11);
                    f81Var.setVisibility(!w0() ? 0 : 8);
                    f81Var.h(g(), false);
                }
                e9b e9bVar = uzaVar.d;
                if (z0) {
                    e9bVar.setText(xo6.M0(2131744233, null));
                    uzaVar.e.setText(xo6.M0(2131744234, null));
                } else {
                    e9bVar.setText(xo6.M0(!w0() ? y0() ? 2131747742 : 2131747713 : 2131747770, null));
                    uzaVar.e.setText(y0() ? xo6.M0(2131747714, null) : "");
                }
                f81Var.setOnClickListener(new za9(this, z0, y1, (byte) 1));
            } else {
                w0b w0bVar11 = w0bVarArr2[z ? 1 : 0];
                if (w0bVar11.y == 9) {
                    if (x0()) {
                        w0bVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        w0bVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        w0bVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        w0bVarArr2[z ? 1 : 0].r.setStickerType(11);
                        w0bVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        w0bVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    w0bVarArr2[z ? 1 : 0].r.d.setText(xo6.M0(2131747812, null));
                    w0bVarArr2[z ? 1 : 0].r.e.setText(y0() ? xo6.M0(2131747813, null) : "");
                    b = 4;
                    w0bVarArr2[z ? 1 : 0].r.f.setOnClickListener(new gya(this, b));
                    i3 = 8;
                } else {
                    b = 4;
                    w0bVar11.r.b.setVisibility(0);
                    w0bVarArr2[z ? 1 : 0].r.setStickerType(1);
                    w0bVarArr2[z ? 1 : 0].r.d.setText(xo6.M0(2131747733, null));
                    w0bVarArr2[z ? 1 : 0].r.e.setText(xo6.M0(2131745366, null));
                    i3 = 8;
                    w0bVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            }
            z5 = false;
            w0bVarArr2[z ? 1 : 0].h.setVisibility(0);
            np9Var3 = np9Var2;
        }
        int i20 = i7;
        w0b w0bVar12 = w0bVarArr2[z ? 1 : 0];
        w0bVar12.b = z4;
        H1(w0bVar12, z5);
        w0bVarArr2[z ? 1 : 0].s.x1(i20);
        w0bVarArr2[z ? 1 : 0].h.e0();
        if (np9Var3 != null) {
            w0bVarArr2[z ? 1 : 0].h.setRecycledViewPool(np9Var3);
        }
        if (this.o0 == 2) {
            if (v4bVar != null ? v4bVar.Q : aVar.r0) {
                this.q0 = true;
                if (v4bVar != null) {
                    v4bVar.y(true);
                } else {
                    aVar.s(true);
                }
                this.o0 = (byte) 0;
                this.f0 = 0.0f;
                if (t7Var != null) {
                    setSearchItemVisibility(y0() ? i3 : b);
                }
                L1(false);
            }
        }
    }

    public final boolean E(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.r1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.S0;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.T0 = 0;
        P0(sparseArrayArr[0]);
        cza czaVar = this.N;
        if (czaVar != null) {
            czaVar.h();
            czaVar.j();
        }
        r1(false);
        O1(z);
        l1b l1bVar = this.K;
        if (l1bVar != null) {
            l1bVar.x.clear();
        }
        return true;
    }

    public final /* synthetic */ void E0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.c1, str, new vh9(this, storyItem, (byte) 12));
    }

    public final void E1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.x1) {
            return;
        }
        if (c8Var2.getCheckView().a.q || !c8Var.getCheckView().a.q) {
            c8Var.setChecked(!c8Var.getCheckView().a.q);
            runnable.run();
        } else {
            float f = -this.h1;
            this.h1 = f;
            cn.E3(f, c8Var, null);
        }
    }

    public final t7 F(Context context, int i, int i3, String str) {
        t7 t7Var;
        v4b v4bVar = this.f;
        if (v4bVar != null) {
            t7Var = v4bVar.B().a(i, i3);
        } else {
            int i4 = l8c.t8;
            int d0 = d0(i4);
            int i5 = l8c.s8;
            t7 t7Var2 = new t7(context, null, d0, d0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(t7Var2, new LinearLayout.LayoutParams(cn.M(54.0f), -1));
            this.E0.add(t7Var2);
            yj9 iconView = t7Var2.getIconView();
            h8c h8cVar = this.u1;
            if (iconView != null) {
                n9c.s(t7Var2.getIconView(), i5, h8cVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                j9c M = n9c.M(i4);
                t7Var2.setBackground(background);
                n9c.j(t7Var2, background, null, M, h8cVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void F0(HashSet hashSet, TL_stories.StoryItem storyItem, g76 g76Var, npb npbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(npbVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(npbVar.a, j, storyItem);
            a0 = xo6.a0(null, null, 2131744181, npbVar.b);
        } else {
            upb storiesController = getStoriesController();
            int i = npbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = xo6.a0(null, null, 2131743941, npbVar.b);
        }
        d61.b0(this.k1).Q(R.raw.contact_check, 36, cn.W2(a0)).j();
        g76Var.v();
    }

    public final void F1() {
        if (this.f == null) {
            try {
                int d0 = d0(l8c.s8);
                int d02 = d0(l8c.t8);
                if (d0 == this.g2 && d02 == this.h2) {
                    return;
                }
                this.g2 = d0;
                this.h2 = d02;
                t7[] t7VarArr = {this.l0, this.k0, this.m0, this.n0, this.c0};
                for (int i = 0; i < 5; i++) {
                    t7 t7Var = t7VarArr[i];
                    if (t7Var != null) {
                        t7Var.setIconColor(d0);
                        if (t7Var.getBackground() != null) {
                            l8c.G1(t7Var.getBackground(), d02, true);
                        }
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public final /* synthetic */ void G0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.c1, storyItem);
    }

    public final void G1() {
        kza kzaVar;
        int i = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i >= w0bVarArr.length) {
                u1b u1bVar = this.n;
                if (u1bVar != null) {
                    u1bVar.f();
                }
                n1b n1bVar = this.s;
                if (n1bVar != null) {
                    n1bVar.f();
                }
                n1b n1bVar2 = this.w;
                if (n1bVar2 != null) {
                    n1bVar2.f();
                }
                o1b o1bVar = this.r;
                if (o1bVar != null) {
                    o1bVar.X(false);
                }
                n1b n1bVar3 = this.x;
                if (n1bVar3 != null) {
                    n1bVar3.f();
                }
                j1b j1bVar = this.y;
                if (j1bVar != null) {
                    j1bVar.f();
                }
                r0b r0bVar = this.H;
                if (r0bVar != null) {
                    r0bVar.f();
                }
                k0b k0bVar = this.S;
                if (k0bVar != null) {
                    k0bVar.f();
                }
                Iterator it = this.b2.values().iterator();
                while (it.hasNext()) {
                    ((z1b) it.next()).c.f();
                }
                return;
            }
            w0b w0bVar = w0bVarArr[i];
            if (w0bVar != null && (kzaVar = w0bVar.h) != null && kzaVar.g0()) {
                post(new hya(this, (byte) 13));
                return;
            }
            i++;
        }
    }

    public final yza H(Context context) {
        yza yzaVar = new yza(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            yzaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        yzaVar.f0 = (short) 320;
        int i3 = l8c.oi;
        int i4 = l8c.ni;
        yzaVar.P = i3;
        yzaVar.Q = i4;
        yzaVar.updateColors();
        yzaVar.setUseMinimalWidth(true);
        yzaVar.setDelegate(new zza(this));
        return yzaVar;
    }

    public final void H0(int i, TL_stories.StoryItem storyItem, String str) {
        s89 s89Var = new s89((Object) this, i, (Object) storyItem, (byte) 10);
        upb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.c1, arrayList);
        d61.b0(this.k1).K(R.raw.chats_archived, cn.W2(xo6.G(1, "StoryRemovedFromAlbumTitle", str)), xo6.M0(2131743331, null), s89Var).j();
    }

    public final void H1(w0b w0bVar, boolean z) {
        boolean z2 = w0bVar.b && this.a && !w0bVar.e();
        bo9 fastScroll = w0bVar.h.getFastScroll();
        ObjectAnimator objectAnimator = w0bVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            w0bVar.c.cancel();
        }
        if (!z) {
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setVisibility(z2 ? 0 : 8);
            fastScroll.setTag(z2 ? 1 : null);
            fastScroll.setAlpha(1.0f);
            fastScroll.setScaleX(1.0f);
            fastScroll.setScaleY(1.0f);
            return;
        }
        Property property = View.ALPHA;
        if (!z2) {
            if (fastScroll.getTag() != null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<bo9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new yp4(fastScroll));
                w0bVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.animate().setListener(null).cancel();
                fastScroll.setTag(null);
                return;
            }
            return;
        }
        if (fastScroll.getTag() == null) {
            fastScroll.animate().setListener(null).cancel();
            if (fastScroll.getVisibility() != 0) {
                fastScroll.setVisibility(0);
                fastScroll.setAlpha(0.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<bo9, Float>) property, fastScroll.getAlpha(), 1.0f);
            w0bVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public boolean I() {
        return this instanceof cr5;
    }

    public final /* synthetic */ void I0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        d61.b0(this.k1).G(R.raw.chats_archived, 5000, xo6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void I1() {
        t7 t7Var = this.k0;
        if (t7Var != null) {
            boolean z = this.k1.getMessagesController().H2(this.c1) || g0();
            t7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (t7Var.getBackground() != null) {
                    t7Var.setBackground(null);
                }
            } else if (t7Var.getBackground() == null) {
                int i = l8c.t8;
                l4a d0 = l8c.d0(d0(i), 5, -1);
                j9c M = n9c.M(i);
                t7Var.setBackground(d0);
                n9c.j(t7Var, d0, null, M, this.u1);
            }
        }
    }

    public final void J() {
        dza dzaVar = this.O;
        if (dzaVar != null && dzaVar.h()) {
            ob9 currentPage = dzaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            dzaVar.m(false, false);
        }
        gza gzaVar = this.P;
        if (gzaVar == null || !gzaVar.f) {
            return;
        }
        w1(false);
    }

    public final /* synthetic */ void J0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void J1() {
        dza dzaVar = this.O;
        if (dzaVar != null) {
            int M = cn.M(48.0f) + this.S1;
            jq3 jq3Var = this.G0;
            dzaVar.setPaddingTop(M + (jq3Var != null ? (int) jq3Var.c(cn.M(7.0f)) : 0));
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        w0b[] w0bVarArr = this.b0;
        motionEvent.offsetLocation(x - w0bVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - w0bVarArr[0].getY()) - w0bVarArr[0].h.getFastScroll().getY());
        return w0bVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(int i, long j) {
        ipb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        npb npbVar = (npb) A.h.remove(c);
        TLMethod_stories_deleteAlbum tLMethod_stories_deleteAlbum = new TLMethod_stories_deleteAlbum();
        tLMethod_stories_deleteAlbum.peer = pq7.v1(i3).m1(A.b);
        tLMethod_stories_deleteAlbum.album_id = npbVar.a;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_stories_deleteAlbum, null);
        A.g(true);
    }

    public final boolean L(int i) {
        p1b[] p1bVarArr = this.j1.n;
        if (p1bVarArr == null) {
            return false;
        }
        p1b[] p1bVarArr2 = this.i1;
        if (i == 0) {
            p1b p1bVar = p1bVarArr2[i];
            if (!p1bVar.h) {
                int[] iArr = p1bVar.f;
                int[] iArr2 = p1bVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = p1bVarArr2[i].f;
            int[] iArr4 = p1bVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        p1bVarArr2[i].a.addAll(p1bVarArr[i].a);
        p1bVarArr2[i].c.addAll(p1bVarArr[i].c);
        for (Map.Entry entry : p1bVarArr[i].d.entrySet()) {
            p1bVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            p1bVarArr2[i].b[i3] = p1bVarArr[i].b[i3].clone();
            p1b p1bVar2 = p1bVarArr2[i];
            int[] iArr5 = p1bVar2.j;
            p1b p1bVar3 = p1bVarArr[i];
            iArr5[i3] = p1bVar3.j[i3];
            p1bVar2.i[i3] = p1bVar3.i[i3];
        }
        p1bVarArr2[i].e.addAll(p1bVarArr[i].e);
        return !p1bVarArr[i].a.isEmpty();
    }

    public final void L0(int i, String str, long j) {
        ipb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((npb) A.h.get(c)).b = str;
        TLMethod_stories_updateAlbum tLMethod_stories_updateAlbum = new TLMethod_stories_updateAlbum();
        tLMethod_stories_updateAlbum.peer = pq7.v1(i3).m1(A.b);
        tLMethod_stories_updateAlbum.album_id = i;
        tLMethod_stories_updateAlbum.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_stories_updateAlbum, null);
        A.g(true);
    }

    public final void L1(boolean z) {
        dza dzaVar;
        gza gzaVar;
        B(true, true);
        yj9 yj9Var = this.j0;
        if (yj9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((dzaVar = this.O) == null || !dzaVar.h()) && ((gzaVar = this.P) == null || !gzaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        yj9Var.setAlpha(f);
        if (z) {
            m(V(1.0f) > 0.5f);
        } else if (this.o0 == 2) {
            m(this.g0 > 0.1f);
        } else {
            m(this.f0 < 0.1f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final boolean M(int i, z0b z0bVar) {
        final ?? r15;
        z0b z0bVar2;
        z0b z0bVar3;
        mpb mpbVar;
        TLRPC.Chat N0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        cza czaVar;
        cza czaVar2;
        ?? r11;
        byte b;
        String str;
        c8 c8Var;
        boolean z;
        z0b z0bVar4;
        c8 c8Var2;
        c8 c8Var3;
        z1b A1;
        boolean m0 = m0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        pq7 v1 = pq7.v1(currentAccount);
        long j = this.c1;
        TLRPC.User a2 = v1.a2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b2 = 3;
        byte b3 = 2;
        final byte b4 = 0;
        if (z0(i) && h && (A1 = A1(i)) != null) {
            int i3 = A1.b;
            z0bVar.X1(R.drawable.menu_add_stories, new lya(this, i3, b4), xo6.M0(2131744248, null), false, true);
            h(z0bVar, eVar, this.c1, i3);
            z0bVar.X1(R.drawable.tabs_reorder, new lya(this, i3, b3), xo6.M0(2131744240, null), false, true);
            z0bVar.X1(R.drawable.msg_delete, new lya(this, i3, b2), xo6.M0(2131744246, null), true, true);
            z0bVar.z0();
            i(z0bVar);
            return true;
        }
        byte b5 = 11;
        byte b6 = 8;
        if (i == 14) {
            dza dzaVar = this.O;
            if (dzaVar != null) {
                ob9 currentPage = dzaVar.getCurrentPage();
                pgb pgbVar = currentPage == null ? null : currentPage.e;
                if (pgbVar != null) {
                    long j3 = dzaVar.c;
                    int i4 = dzaVar.b;
                    boolean w = j3 == hwc.h(i4).e() ? true : j3 >= 0 ? false : hh2.w(5, pq7.v1(i4).N0(Long.valueOf(-j3)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (pgbVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = z0bVar.X1(R.drawable.menu_sort_value, new aha((Object) pgbVar, (Object) runnableArr, (byte) 16), xo6.M0(2131750076, null), false, false);
                        z = true;
                    }
                    if (dzaVar.b()) {
                        z0bVar.X1(R.drawable.menu_folder_add, new hya(this, b5), xo6.M0(2131749977, str), false, true);
                        z = true;
                    }
                    if (dzaVar.e.h()) {
                        if (!pgbVar.i().isEmpty() || currentPage.d) {
                            z0bVar.X1(R.drawable.tabs_reorder, new hya(this, (byte) 12), xo6.M0(2131749911, str), false, true);
                            z0bVar4 = z0bVar;
                        } else {
                            z0bVar4 = z0bVar;
                        }
                        z = true;
                    } else {
                        z0bVar4 = z0bVar;
                    }
                    if (z) {
                        z0bVar4.z0();
                    }
                    c8 D0 = z0bVar4.D0(xo6.M0(2131750074, str));
                    c8 D02 = z0bVar4.D0(xo6.M0(2131750078, str));
                    c8 D03 = z0bVar4.D0(xo6.M0(2131750073, str));
                    c8 D04 = z0bVar4.D0(xo6.M0(2131750075, str));
                    if (w) {
                        z0bVar4.z0();
                        c8 D05 = z0bVar4.D0(xo6.M0(2131750080, str));
                        c8Var3 = z0bVar4.D0(xo6.M0(2131750079, str));
                        c8Var2 = D05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    pgb pgbVar2 = pgbVar;
                    rka rkaVar = new rka(c8Var, pgbVar2, D0, D02, D03, D04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = rkaVar;
                    rkaVar.run();
                    sb9.l(D0, pgbVar2, runnableArr[0], 1);
                    sb9.l(D02, pgbVar2, runnableArr[0], 2);
                    sb9.l(D03, pgbVar2, runnableArr[0], 4);
                    sb9.l(D04, pgbVar2, runnableArr[0], 8);
                    if (w) {
                        sb9.l(c8Var4, pgbVar2, runnableArr[0], 256);
                        sb9.l(c8Var5, pgbVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || a2 == null || !a2.bot || !a2.bot_has_main_app || !a2.bot_can_edit || (czaVar = this.N) == null) {
            if (i == 11) {
                z0bVar.X1(R.drawable.msg_discussion, new hya(this, b6), xo6.M0(2131745423, null), false, true);
                z0bVar.z0();
                z0bVar.X1(R.drawable.msg_home, new hya(this, (byte) 9), xo6.M0(2131754383, null), false, true);
                z0bVar.X1(R.drawable.msg_delete, new hya(this, (byte) 10), xo6.M0(2131751513, null), false, true);
                return true;
            }
            if ((i == 8 || z0(i)) && h) {
                r15 = 1;
                z0bVar2 = z0bVar;
                z0bVar2.X1(R.drawable.menu_album_add, new hya(this, b3), xo6.M0(2131744257, null), false, true);
                z0bVar2.z0();
            } else {
                z0bVar2 = z0bVar;
                r15 = 1;
            }
            i(z0bVar2);
            if (km3.B(j)) {
                return r15;
            }
            if (a2 != null && a2.bot) {
                return r15;
            }
            z0bVar2.X1(R.drawable.msg_calendar2, new lya(this, i, r15), xo6.M0(2131752585, null), false, true);
            if (this.W0 == null || y0() || (N0 = pq7.v1(currentAccount).N0(Long.valueOf(this.W0.id))) == null || (tL_chatAdminRights = N0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                z0bVar3 = z0bVar;
            } else {
                z0bVar3 = z0bVar;
                z0bVar3.X1(R.drawable.msg_archive, new hya(this, (byte) 3), xo6.M0(2131747372, null), false, true);
            }
            p1b[] p1bVarArr = this.i1;
            if (!m0) {
                p1b p1bVar = p1bVarArr[0];
                if (!p1bVar.s || !p1bVar.r) {
                    boolean[] zArr = p1bVar.i;
                    if (zArr[0] && zArr[r15] && p1bVar.l) {
                        return r15;
                    }
                }
            }
            z0bVar3.z0();
            final c8 D06 = z0bVar3.D0(xo6.M0(2131748289, null));
            final c8 D07 = z0bVar3.D0(xo6.M0(2131748288, null));
            if (!m0) {
                byte b7 = p1bVarArr[0].q;
                D06.setChecked((b7 == 0 || b7 == r15) ? r15 : false);
                byte b8 = p1bVarArr[0].q;
                D07.setChecked((b8 == 0 || b8 == 2) ? r15 : false);
                D06.setOnClickListener(new View.OnClickListener(this) { // from class: nya
                    public final /* synthetic */ a2b b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b9 = b4;
                        final c8 c8Var6 = D07;
                        final c8 c8Var7 = D06;
                        final a2b a2bVar = this.b;
                        switch (b9) {
                            case 0:
                                final byte b10 = 0;
                                a2bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: qya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b11 = b10;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        a2b a2bVar2 = a2bVar;
                                        switch (b11) {
                                            case 0:
                                                a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                a2bVar2.y();
                                                break;
                                            default:
                                                a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                a2bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b11 = 1;
                                a2bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: qya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b112 = b11;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        a2b a2bVar2 = a2bVar;
                                        switch (b112) {
                                            case 0:
                                                a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                a2bVar2.y();
                                                break;
                                            default:
                                                a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                a2bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                D07.setOnClickListener(new View.OnClickListener(this) { // from class: nya
                    public final /* synthetic */ a2b b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b9 = r15;
                        final c8 c8Var6 = D06;
                        final c8 c8Var7 = D07;
                        final a2b a2bVar = this.b;
                        switch (b9) {
                            case 0:
                                final byte b10 = 0;
                                a2bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: qya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b112 = b10;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        a2b a2bVar2 = a2bVar;
                                        switch (b112) {
                                            case 0:
                                                a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                a2bVar2.y();
                                                break;
                                            default:
                                                a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                a2bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b11 = 1;
                                a2bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: qya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b112 = b11;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        a2b a2bVar2 = a2bVar;
                                        switch (b112) {
                                            case 0:
                                                a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                a2bVar2.y();
                                                break;
                                            default:
                                                a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                a2bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return r15;
            }
            final x1b B1 = B1(i);
            if (B1 != null && (mpbVar = B1.s) != null) {
                D06.setChecked(mpbVar.n);
                D07.setChecked(B1.s.o);
            }
            final byte b9 = 0;
            D06.setOnClickListener(new View.OnClickListener(this) { // from class: mya
                public final /* synthetic */ a2b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b10 = b9;
                    final x1b x1bVar = B1;
                    final c8 c8Var6 = D07;
                    final c8 c8Var7 = D06;
                    a2b a2bVar = this.b;
                    switch (b10) {
                        case 0:
                            final byte b11 = 0;
                            a2bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: oya
                                @Override // java.lang.Runnable
                                public final void run() {
                                    mpb mpbVar2;
                                    mpb mpbVar3;
                                    byte b12 = b11;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    x1b x1bVar2 = x1bVar;
                                    switch (b12) {
                                        case 0:
                                            if (x1bVar2 != null && (mpbVar2 = x1bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                mpbVar2.n = z2;
                                                mpbVar2.o = z3;
                                                mpbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (x1bVar2 != null && (mpbVar3 = x1bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                mpbVar3.n = z4;
                                                mpbVar3.o = z5;
                                                mpbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b12 = 1;
                            a2bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: oya
                                @Override // java.lang.Runnable
                                public final void run() {
                                    mpb mpbVar2;
                                    mpb mpbVar3;
                                    byte b122 = b12;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    x1b x1bVar2 = x1bVar;
                                    switch (b122) {
                                        case 0:
                                            if (x1bVar2 != null && (mpbVar2 = x1bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                mpbVar2.n = z2;
                                                mpbVar2.o = z3;
                                                mpbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (x1bVar2 != null && (mpbVar3 = x1bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                mpbVar3.n = z4;
                                                mpbVar3.o = z5;
                                                mpbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            final byte b10 = 1;
            D07.setOnClickListener(new View.OnClickListener(this) { // from class: mya
                public final /* synthetic */ a2b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b102 = b10;
                    final x1b x1bVar = B1;
                    final c8 c8Var6 = D06;
                    final c8 c8Var7 = D07;
                    a2b a2bVar = this.b;
                    switch (b102) {
                        case 0:
                            final byte b11 = 0;
                            a2bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: oya
                                @Override // java.lang.Runnable
                                public final void run() {
                                    mpb mpbVar2;
                                    mpb mpbVar3;
                                    byte b122 = b11;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    x1b x1bVar2 = x1bVar;
                                    switch (b122) {
                                        case 0:
                                            if (x1bVar2 != null && (mpbVar2 = x1bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                mpbVar2.n = z2;
                                                mpbVar2.o = z3;
                                                mpbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (x1bVar2 != null && (mpbVar3 = x1bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                mpbVar3.n = z4;
                                                mpbVar3.o = z5;
                                                mpbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b12 = 1;
                            a2bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: oya
                                @Override // java.lang.Runnable
                                public final void run() {
                                    mpb mpbVar2;
                                    mpb mpbVar3;
                                    byte b122 = b12;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    x1b x1bVar2 = x1bVar;
                                    switch (b122) {
                                        case 0:
                                            if (x1bVar2 != null && (mpbVar2 = x1bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                mpbVar2.n = z2;
                                                mpbVar2.o = z3;
                                                mpbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (x1bVar2 != null && (mpbVar3 = x1bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                mpbVar3.n = z4;
                                                mpbVar3.o = z5;
                                                mpbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            return r15;
        }
        int itemsCount = czaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().r4.H2.f()) {
            r11 = 0;
            czaVar2 = czaVar;
            b = 5;
            z0bVar.X1(R.drawable.msg_addbot, new hya(this, (byte) 4), xo6.M0(2131746278, null), false, true);
        } else {
            czaVar2 = czaVar;
            r11 = 0;
            b = 5;
        }
        if (itemsCount > 1 && !czaVar2.d()) {
            z0bVar.X1(R.drawable.tabs_reorder, new hya(this, b), xo6.M0(2131746251, r11), false, true);
        }
        if (itemsCount > 0) {
            z0bVar.X1(R.drawable.msg_select, new hya(this, (byte) 6), xo6.M0(czaVar2.d() ? 2131746249 : 2131746250, r11), false, true);
        }
        if (!TextUtils.isEmpty(czaVar2.getCurrentLang())) {
            z0bVar.X1(R.drawable.msg_delete, new hya(this, (byte) 7), xo6.a0(r11, r11, 2131746252, voc.G0(czaVar2.getCurrentLang(), r11, r11)), true, true);
            return true;
        }
        return true;
    }

    public final void M0(boolean z) {
        long j = this.d;
        if (j != 0 || w0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i3 = i2[i];
            p1b[] p1bVarArr = this.i1;
            if (p1bVarArr[i3].h && !z) {
                return;
            }
            long j3 = this.c1;
            if (km3.B(j3)) {
                return;
            }
            p1bVarArr[i3].h = false;
            TLMethod_messages_getSearchResultsPositions tLMethod_messages_getSearchResultsPositions = new TLMethod_messages_getSearchResultsPositions();
            byte b = 2;
            if (i3 == 0) {
                byte b2 = p1bVarArr[i3].q;
                if (b2 == 1) {
                    tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                } else if (b2 == 2) {
                    tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterVideo();
                } else {
                    tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                }
            } else if (i3 == 1) {
                tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterDocument();
            } else if (i3 == 2) {
                tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
            } else {
                tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterMusic();
            }
            tLMethod_messages_getSearchResultsPositions.limit = 100;
            e eVar = this.k1;
            tLMethod_messages_getSearchResultsPositions.peer = eVar.getMessagesController().m1(j3);
            if (j != 0 && eVar.getUserConfig().e() == j3) {
                tLMethod_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().m1(j);
            }
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tLMethod_messages_getSearchResultsPositions, new i17(this, p1bVarArr[i3].p, i3, b)), eVar.getClassGuid());
        }
    }

    public final void M1(w0b w0bVar) {
        boolean h1 = w0bVar.h.h1();
        if (h1) {
            w0bVar.h.setSectionsDrawBackground(this.R1);
        }
        byte b = 15;
        w0bVar.setDrawPageBackground((!this.R1 || h1 || w0bVar.y == 15) ? false : true);
        if (w0bVar.y != 15) {
            w0bVar.setClipToOutline(false);
            w0bVar.setBackground(null);
            w0bVar.setWallpaper(null);
            return;
        }
        Drawable drawable = w0bVar.S;
        if (drawable == null) {
            drawable = w0bVar.getBackground();
        }
        Drawable d = s39.d(drawable, this.k1.getCurrentAccount(), this.c1, l8c.I.o());
        if (this.R1) {
            w0bVar.setBackground(null);
            w0bVar.setClipToOutline(false);
            w0bVar.setWallpaper(d);
        } else {
            w0bVar.setWallpaper(null);
            w0bVar.setBackground(d);
            w0bVar.setOutlineProvider(new tk(b));
            w0bVar.setClipToOutline(true);
        }
    }

    public final void N(int i, uo9 uo9Var, boolean z) {
        a1b a1bVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((di6) uo9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    a1bVar = null;
                    break;
                } else {
                    if (K0 <= ((a1b) arrayList.get(i3)).b) {
                        a1bVar = (a1b) arrayList.get(i3);
                        break;
                    }
                    i3++;
                }
            }
            if (a1bVar == null) {
                a1bVar = (a1b) y50.g(1, arrayList);
            }
            if (a1bVar != null) {
                B0(i, a1bVar.d, a1bVar.b + 1, z);
            }
        }
    }

    public final void N0(int i) {
        int i3;
        int i4 = 2;
        p1b[] p1bVarArr = this.i1;
        if (i == 0) {
            byte b = p1bVarArr[0].q;
            if (b == 1) {
                i4 = 6;
            } else if (b == 2) {
                i4 = 7;
            } else {
                i3 = 0;
            }
            i3 = i4;
        } else if (i == 1) {
            i3 = 1;
        } else {
            if (i != 2) {
                i4 = 4;
                if (i != 4) {
                    i4 = 5;
                    if (i != 5) {
                        i4 = 3;
                    }
                }
            }
            i3 = i4;
        }
        p1bVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, p1bVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), p1bVarArr[i].p, null, null);
    }

    public final void N1(w0b w0bVar) {
        int i = w0bVar.y;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = mgf.d(-1, -1.0f, j38.D1, f, f2, f3, f3);
        d.topMargin = Y(w0bVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = w0bVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        w0bVar.n.setLayoutParams(d);
    }

    public final void O(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (cn.S1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
                this.r0.setTextSize(20);
            } else {
                this.r0.setTextSize(18);
            }
        }
        if (i == 0) {
            this.n.f();
        }
    }

    public int O0() {
        return 0;
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i >= w0bVarArr.length) {
                return;
            }
            int childCount = w0bVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = w0bVarArr[i].h.getChildAt(i3);
                if (childAt instanceof aya) {
                    ((aya) childAt).b(false, z);
                } else if (childAt instanceof d2b) {
                    ((d2b) childAt).j(false, z);
                } else if (childAt instanceof dya) {
                    ((dya) childAt).f(false, z);
                } else if (childAt instanceof wxa) {
                    ((wxa) childAt).e(false, z);
                } else if (childAt instanceof t13) {
                    ((t13) childAt).c(false, z);
                } else if (childAt instanceof cm3) {
                    ((cm3) childAt).a0(false, z);
                }
            }
            i++;
        }
    }

    public final String P(boolean z) {
        int i;
        int i3;
        TLRPC.MessageMedia messageMedia;
        cza czaVar;
        if (!o0()) {
            return xo6.M0(2131752960, null);
        }
        if (z && (czaVar = this.N) != null) {
            return czaVar.getBotPreviewsSubtitle();
        }
        k0b k0bVar = this.S;
        if (k0bVar == null || k0bVar.s == null) {
            i = 0;
            i3 = 0;
        } else {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < k0bVar.s.i.size(); i4++) {
                fi7 fi7Var = (fi7) k0bVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = fi7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (fi7.W4(messageMedia.document)) {
                        i3++;
                    } else if (fi7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i3 == 0) {
            return xo6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(xo6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(xo6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void P1(float f) {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[1];
        float f2 = 0.0f;
        if (w0bVar != null && w0bVar.y == 11) {
            f2 = 0.0f + f;
        }
        w0b w0bVar2 = w0bVarArr[0];
        if (w0bVar2 != null && w0bVar2.y == 11) {
            f2 += 1.0f - f;
        }
        t7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        t7Var.setScaleX(f3);
        t7Var.setScaleY(f3);
        t7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final w0b Q(int i) {
        int i3 = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i3 >= w0bVarArr.length) {
                return null;
            }
            w0b w0bVar = w0bVarArr[i3];
            if (w0bVar != null && w0bVar.y == i) {
                return w0bVar;
            }
            i3++;
        }
    }

    public final void Q1() {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        w0b w0bVar = this.b0[1];
        byte b = 0;
        boolean z = w0bVar != null && w0bVar.y == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new rya(this, z, b)).setDuration(420L).setInterpolator(m93.h).start();
    }

    public final void R0() {
        mpb mpbVar;
        mpb mpbVar2;
        this.w1.a();
        k0b k0bVar = this.S;
        if (k0bVar != null && (mpbVar2 = k0bVar.s) != null && mpbVar2 != null) {
            mpbVar2.z(k0bVar.w);
        }
        m0b m0bVar = this.T;
        if (m0bVar != null && (mpbVar = m0bVar.s) != null && mpbVar != null) {
            mpbVar.z(m0bVar.w);
        }
        Iterator it = this.b2.values().iterator();
        while (it.hasNext()) {
            y1b y1bVar = ((z1b) it.next()).c;
            mpb mpbVar3 = y1bVar.s;
            if (mpbVar3 != null && mpbVar3 != null) {
                mpbVar3.z(y1bVar.w);
            }
        }
    }

    public final void R1() {
        boolean z;
        mpb mpbVar;
        boolean o0 = o0();
        t7 t7Var = this.n0;
        t7 t7Var2 = this.m0;
        if (o0) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
                return;
            }
            return;
        }
        if (getClosestTab() == 9) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
                return;
            }
            return;
        }
        if (getClosestTab() != 8) {
            if (z0(getClosestTab())) {
                if (t7Var2 != null) {
                    t7Var2.setVisibility(8);
                }
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        int i = 0;
        while (true) {
            SparseArray[] sparseArrayArr = this.S0;
            if (i >= sparseArrayArr[0].size()) {
                z = false;
                break;
            }
            fi7 fi7Var = (fi7) sparseArrayArr[0].valueAt(i);
            k0b k0bVar = this.S;
            if (k0bVar != null && (mpbVar = k0bVar.s) != null && !mpbVar.m(fi7Var.i1())) {
                z = true;
                break;
            }
            i++;
        }
        if (t7Var2 != null) {
            t7Var2.setVisibility(z ? 0 : 8);
        }
        if (t7Var != null) {
            t7Var.setVisibility(z ? 8 : 0);
        }
    }

    public final int S(int i, int i3, boolean z) {
        int i4 = i3 + (!z ? 1 : -1);
        if (i4 > 6) {
            i4 = !z ? 9 : 6;
        }
        return Utilities.j(i4, 9, (this.d1 && i == 1) ? 1 : 2);
    }

    public final void S0(int i, View view, fi7 fi7Var, int i3) {
        String str;
        if (fi7Var == null || s0()) {
            return;
        }
        gza gzaVar = this.P;
        if (gzaVar == null || !gzaVar.f) {
            int i4 = 0;
            i4 = 0;
            if (this.r1) {
                int i5 = 8;
                if (i3 == 8 && !p()) {
                    return;
                }
                char c = fi7.E0(fi7Var.k) == this.c1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.S0;
                if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0) {
                    sparseArrayArr[c].remove(fi7Var.i1());
                    if (!fi7Var.s(null, false)) {
                        this.T0--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(fi7Var.i1(), fi7Var);
                    if (!fi7Var.s(null, false)) {
                        this.T0++;
                    }
                }
                P0(sparseArrayArr[0]);
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    r1(false);
                } else {
                    p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    this.c0.setVisibility(this.T0 == 0 ? 0 : 8);
                    t7 t7Var = this.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14 || sparseArrayArr[0].size() != 1) ? 8 : 0);
                    }
                    t7 t7Var2 = this.k0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i5 = 0;
                        }
                        t7Var2.setVisibility(i5);
                    }
                    R1();
                }
                this.U0 = false;
                if (view instanceof aya) {
                    ((aya) view).b(sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0, true);
                } else if (view instanceof e2b) {
                    ((e2b) view).b(0, sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0, true);
                } else if (view instanceof dya) {
                    ((dya) view).f(sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0, true);
                } else if (view instanceof wxa) {
                    ((wxa) view).e(sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0, true);
                } else if (view instanceof t13) {
                    ((t13) view).c(sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0, true);
                } else if (view instanceof d2b) {
                    ((d2b) view).j(sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0, true);
                }
            } else {
                nza nzaVar = this.g1;
                p1b[] p1bVarArr = this.i1;
                e eVar = this.k1;
                if (i3 == 0) {
                    p1b p1bVar = p1bVarArr[i3];
                    int i6 = i - p1bVar.m;
                    if (i6 >= 0 && i6 < p1bVar.a.size()) {
                        PhotoViewer.r0().U1(null, eVar, null);
                        PhotoViewer.r0().o1(p1bVarArr[i3].a, i6, this.c1, this.V0, this.d, nzaVar);
                    }
                } else {
                    if (i3 != 2) {
                        byte b = 4;
                        if (i3 != 4) {
                            if (i3 == 5) {
                                PhotoViewer.r0().U1(null, eVar, null);
                                int indexOf = p1bVarArr[i3].a.indexOf(fi7Var);
                                if (indexOf < 0) {
                                    PhotoViewer.r0().o1(yz6.r(fi7Var), 0, 0L, 0L, 0L, nzaVar);
                                } else {
                                    PhotoViewer.r0().o1(p1bVarArr[i3].a, indexOf, this.c1, this.V0, this.d, nzaVar);
                                }
                            } else if (i3 == 1) {
                                if (view instanceof aya) {
                                    aya ayaVar = (aya) view;
                                    TLRPC.Document I0 = fi7Var.I0();
                                    if (ayaVar.K) {
                                        if (fi7Var.x()) {
                                            PhotoViewer.r0().U1(null, eVar, null);
                                            int indexOf2 = p1bVarArr[i3].a.indexOf(fi7Var);
                                            if (indexOf2 < 0) {
                                                PhotoViewer.r0().o1(yz6.r(fi7Var), 0, 0L, 0L, 0L, nzaVar);
                                                return;
                                            } else {
                                                PhotoViewer.r0().o1(p1bVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, nzaVar);
                                                return;
                                            }
                                        }
                                        cn.u2(fi7Var, eVar.getParentActivity(), eVar);
                                    } else if (ayaVar.J) {
                                        eVar.getFileLoader().g(I0);
                                        ayaVar.f(true);
                                    } else {
                                        fi7 message = ayaVar.getMessage();
                                        message.P = true;
                                        eVar.getFileLoader().a0(I0, message, 0, 0);
                                        ayaVar.f(true);
                                    }
                                }
                            } else if (i3 == 3) {
                                try {
                                    TLRPC.WebPage webPage = fi7.r1(fi7Var.k) != null ? fi7.r1(fi7Var.k).webpage : null;
                                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                                        str = null;
                                    } else {
                                        if (webPage.cached_page != null) {
                                            LaunchActivity launchActivity = LaunchActivity.O1;
                                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.O1.P().k(fi7Var) == null) {
                                                eVar.createArticleViewer(false).L(fi7Var, null, null, null);
                                                return;
                                            }
                                            return;
                                        }
                                        String str2 = webPage.embed_url;
                                        if (str2 != null && str2.length() != 0) {
                                            n24.E0(eVar, fi7Var, this.g1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                            return;
                                        }
                                        str = webPage.url;
                                    }
                                    if (str == null) {
                                        ArrayList arrayList = ((dya) view).I;
                                        str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                                    }
                                    if (str != null) {
                                        e1(str);
                                    }
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                }
                            } else if (m0(i3)) {
                                x1b B1 = B1(i3);
                                mpb mpbVar = B1 != null ? B1.s : null;
                                if (mpbVar == null) {
                                    return;
                                }
                                lwb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int i1 = fi7Var.i1();
                                cqb a = cqb.a(this.b0[0].h);
                                a.e = new wka(mpbVar, b);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                                    i4 = cn.M(68.0f);
                                }
                                a.s += i4;
                                orCreateStoryViewer.G(context, i1, mpbVar, a);
                            }
                        }
                    }
                    if (view instanceof wxa) {
                        ((wxa) view).a();
                    }
                }
            }
            I1();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01ee, code lost:
    
        if ((r9[8] <= 0) == r8.e(15)) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0205, code lost:
    
        r6 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0202, code lost:
    
        r6 = r37 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x0200, code lost:
    
        if ((r9[4] <= 0) == r8.e(4)) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void S1(boolean z) {
        int i;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.ProfileTab profileTab;
        TLRPC.ProfileTab profileTab2;
        int i3;
        boolean y0;
        boolean z2;
        boolean z3;
        boolean z4;
        int selectedTab;
        int[] iArr;
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        TLRPC.UserFull userFull2;
        TLRPC.ChatFull chatFull2;
        SparseArray sparseArray;
        Integer num;
        int i4;
        boolean z8;
        Pair pair;
        int i5;
        int size;
        int i6;
        SparseArray sparseArray2;
        Boolean bool;
        String M0;
        String str2;
        String M02;
        String str3;
        String str4;
        String str5;
        String str6;
        dza dzaVar;
        char c;
        int i7;
        int i8;
        Object obj;
        boolean z9;
        int i9;
        int i10;
        boolean z10;
        int i11;
        int i12;
        TLRPC.UserFull userFull3;
        TLRPC.ChatFull chatFull3;
        TLRPC.UserFull userFull4;
        TL_bots.BotInfo botInfo;
        s1b s1bVar;
        yza yzaVar = this.z0;
        if (yzaVar == null) {
            return;
        }
        boolean z11 = !this.s1.x() ? false : z;
        boolean z12 = (this.M == null || (s1bVar = this.j1) == null || !s1bVar.f) ? false : true;
        long j = this.c1;
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e eVar = this.k1;
        if (i13 <= 0 || eVar == null) {
            i = 1;
            user = null;
        } else {
            i = 1;
            user = eVar.getMessagesController().a2(Long.valueOf(j));
        }
        boolean z13 = (user != null && user.bot && user.bot_has_main_app && user.bot_can_edit) ? i : false;
        int i14 = (user == null || !user.bot || user.bot_can_edit || (userFull4 = this.X0) == null || (botInfo = userFull4.bot_info) == null || !botInfo.has_preview_medias || z13) ? 0 : i;
        int i15 = ((km3.D(j) || km3.y(j)) && !km3.B(j) && (((userFull = this.X0) != null && userFull.stories_pinned_available) || (((chatFull = this.W0) != null && chatFull.stories_pinned_available) || y0())) && l0()) ? i : 0;
        dza dzaVar2 = this.O;
        int i16 = i14;
        boolean z14 = (dzaVar2 == null || (((userFull3 = this.X0) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.W0) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i17 = i15;
        TLRPC.ChatFull chatFull4 = this.W0;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.X0;
            if (userFull5 == null) {
                profileTab = null;
                boolean z15 = z11;
                int i18 = this.H1 == yzaVar.s0 ? i : 0;
                boolean z16 = (i17 == 0 || i16 != 0) ? i : false;
                int i19 = i18;
                i3 = z16 == yzaVar.e(8) ? i19 + 1 : i19;
                if (z13 != yzaVar.e(13)) {
                    i3++;
                }
                if (w0() != yzaVar.e(8)) {
                    i3++;
                }
                if (z14 == yzaVar.e(14) || (dzaVar2 != null && z14 && this.G1 != dzaVar2.getLastEmojisHash())) {
                    i3++;
                }
                y0 = y0();
                int i20 = 14;
                o0b o0bVar = this.Q;
                int[] iArr2 = this.O0;
                if (y0) {
                    z2 = z14;
                    int i21 = i3;
                    int i22 = (o0bVar.d == null ? i : false) == yzaVar.e(7) ? i21 + 1 : i21;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i9 = 0;
                    } else {
                        z9 = false;
                        i9 = 0;
                    }
                    int i23 = i22;
                    int i24 = z9 == yzaVar.e(i9) ? i23 + 1 : i23;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i10 = z10;
                    } else {
                        i10 = i;
                        z10 = false;
                    }
                    int i25 = i24;
                    int i26 = z10 == yzaVar.e(i10) ? i25 + 1 : i25;
                    if (km3.B(j)) {
                        i11 = i26;
                    } else {
                        int i27 = i26;
                        int i28 = (iArr2[3] <= 0) == yzaVar.e(3) ? i27 + 1 : i27;
                        i11 = (iArr2[4] <= 0) == yzaVar.e(4) ? i28 + 1 : i28;
                    }
                    int i29 = i12;
                    int i30 = (iArr2[2] <= 0) == yzaVar.e(2) ? i29 + 1 : i29;
                    int i31 = (iArr2[5] <= 0) == yzaVar.e(5) ? i30 + 1 : i30;
                    int i32 = (iArr2[6] <= 0) == yzaVar.e(6) ? i31 + 1 : i31;
                    boolean z17 = !this.J.d.isEmpty();
                    int i33 = i32;
                    i3 = z17 != yzaVar.e(10) ? i33 + 1 : i33;
                    z3 = k0() && !eVar.getMessagesController().I1().b && eVar.getMessagesController().I1().e();
                    z4 = z17;
                    if (z3 != yzaVar.e(11)) {
                        i3++;
                    }
                    if (z12 != yzaVar.e(12)) {
                        i3++;
                    }
                } else {
                    z2 = z14;
                    z3 = false;
                    z4 = false;
                }
                if (i3 > 0) {
                    if (z15) {
                        TransitionSet transitionSet = new TransitionSet();
                        transitionSet.setOrdering(0);
                        iArr = iArr2;
                        transitionSet.addTransition(new j7((byte) 3));
                        z5 = z12;
                        transitionSet.setDuration(200L);
                        TransitionManager.beginDelayedTransition(yzaVar.getTabsContainer(), transitionSet);
                        yzaVar.b0 = yzaVar.w;
                        yzaVar.c0 = yzaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray g = yzaVar.g();
                    if (i3 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (w0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, xo6.M0(2131746196, null)));
                        yzaVar.f0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i16 != 0) {
                        arrayList.add(new Pair(8, xo6.M0(2131746253, str)));
                    } else if ((km3.D(j) || km3.y(j)) && !km3.B(j) && ((((userFull2 = this.X0) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.W0) != null && chatFull2.stories_pinned_available) || y0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, xo6.M0(2131746288, null)));
                            yzaVar.f0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, xo6.M0(2131746196, null)));
                            if (y0()) {
                                arrayList.add(new Pair(9, xo6.M0(2131746288, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M03 = xo6.M0(2131746237, null);
                        HashMap hashMap = sb9.d0;
                        pgb pgbVar = dzaVar2.d;
                        Object obj2 = "";
                        if (pgbVar == null) {
                            dzaVar = dzaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M03;
                            i4 = i13;
                        } else {
                            ArrayList arrayList2 = pgbVar.l;
                            str6 = M03;
                            i4 = i13;
                            sparseArray = g;
                            num = 4;
                            Pair pair2 = new Pair(Integer.valueOf(hwc.w0), Long.valueOf(dzaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (pgbVar.i && (obj = (CharSequence) hashMap.get(pair2)) != null) {
                                    obj2 = obj;
                                }
                                dzaVar = dzaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i34 = 0;
                                while (true) {
                                    dzaVar = dzaVar2;
                                    if (arrayList3.size() >= 3 || i34 >= arrayList2.size()) {
                                        break;
                                    }
                                    TLRPC.Document document = ((TL_stars.SavedStarGift) arrayList2.get(i34)).gift.getDocument();
                                    boolean z18 = z5;
                                    if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                        hashSet.add(Long.valueOf(document.id));
                                        arrayList3.add(document);
                                    }
                                    i34++;
                                    dzaVar2 = dzaVar;
                                    z5 = z18;
                                }
                                z8 = z5;
                                if (!arrayList3.isEmpty()) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                                    int i35 = 0;
                                    while (i35 < arrayList3.size()) {
                                        TLRPC.Document document2 = (TLRPC.Document) arrayList3.get(i35);
                                        String str7 = "😀";
                                        if (document2 == null) {
                                            i8 = i35;
                                        } else {
                                            i8 = i35;
                                            TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) cn.W(TLRPC.TL_documentAttributeCustomEmoji.class, document2.attributes);
                                            if (tL_documentAttributeCustomEmoji == null || TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt)) {
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = (TLRPC.TL_documentAttributeSticker) cn.W(TLRPC.TL_documentAttributeSticker.class, document2.attributes);
                                                if (tL_documentAttributeSticker != null && !TextUtils.isEmpty(tL_documentAttributeSticker.alt)) {
                                                    str7 = tL_documentAttributeSticker.alt;
                                                }
                                            } else {
                                                str7 = tL_documentAttributeCustomEmoji.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new co(document2, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
                                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                                        i35 = i8 + 1;
                                    }
                                    c = 0;
                                    hashMap.put(pair2, spannableStringBuilder);
                                    obj2 = spannableStringBuilder;
                                    i7 = 2;
                                    CharSequence[] charSequenceArr = new CharSequence[i7];
                                    charSequenceArr[c] = str6;
                                    charSequenceArr[1] = obj2;
                                    pair = new Pair(14, TextUtils.concat(charSequenceArr));
                                    this.G1 = dzaVar.getLastEmojisHash();
                                }
                                i7 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i7];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                pair = new Pair(14, TextUtils.concat(charSequenceArr2));
                                this.G1 = dzaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i7 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i7];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        pair = new Pair(14, TextUtils.concat(charSequenceArr22));
                        this.G1 = dzaVar.getLastEmojisHash();
                    } else {
                        sparseArray = g;
                        num = 4;
                        i4 = i13;
                        z8 = z5;
                        pair = null;
                    }
                    boolean z19 = !y0() && p0();
                    if (pair != null && !z19) {
                        arrayList.add(pair);
                    }
                    if (z6) {
                        arrayList.add(new Pair(13, xo6.M0(2131746253, null)));
                    }
                    if (!y0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, xo6.M0(2131745466, null)));
                        } else {
                            str3 = null;
                        }
                        if (o0bVar.d != null) {
                            arrayList.add(new Pair(7, xo6.M0(2131749068, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && o0bVar.d == null) {
                                arrayList.add(new Pair(0, xo6.M0(2131744959, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, xo6.M0(2131744960, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, xo6.M0(2131745452, str4)));
                                    pq7.f1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] > 0) {
                                    arrayList.add(new Pair(1, xo6.M0(2131744967, null)));
                                }
                                if (pair != null && z19) {
                                    arrayList.add(pair);
                                }
                                if (km3.B(j)) {
                                    if (iArr[3] > 0) {
                                        str5 = null;
                                        arrayList.add(new Pair(3, xo6.M0(2131744963, null)));
                                    } else {
                                        str5 = null;
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, xo6.M0(2131744958, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, xo6.M0(2131744956, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    str5 = null;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, xo6.M0(2131744958, null)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, xo6.M0(2131744955, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, xo6.M0(2131744966, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, xo6.M0(2131744965, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, xo6.M0(i4 > 0 ? 2131744842 : 2131744838, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z8) {
                        }
                        if (iArr[1] > 0) {
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                        if (km3.B(j)) {
                        }
                        if (iArr[2] > 0) {
                        }
                        if (iArr[5] > 0) {
                        }
                        if (iArr[6] > 0) {
                        }
                        if (z4) {
                        }
                    }
                    if (yzaVar.s0) {
                        boolean p0 = p0();
                        int i36 = 0;
                        while (i36 < 15) {
                            if (Z(i36, p0) != null) {
                                Integer valueOf = Integer.valueOf(i36);
                                int i37 = 0;
                                while (true) {
                                    if (i37 >= arrayList.size()) {
                                        bool = Boolean.FALSE;
                                        break;
                                    } else {
                                        if (((Pair) arrayList.get(i37)).first == valueOf) {
                                            bool = Boolean.TRUE;
                                            break;
                                        }
                                        i37++;
                                    }
                                }
                                if (!bool.booleanValue()) {
                                    Integer valueOf2 = Integer.valueOf(i36);
                                    if (i36 == 0) {
                                        M0 = xo6.M0(2131744959, null);
                                    } else if (i36 == 1) {
                                        M0 = xo6.M0(2131744967, null);
                                    } else if (i36 == 2) {
                                        M0 = xo6.M0(2131744955, null);
                                    } else if (i36 == 3) {
                                        M0 = xo6.M0(2131744963, null);
                                    } else if (i36 == 4) {
                                        M0 = xo6.M0(2131744958, null);
                                    } else if (i36 != 5) {
                                        if (i36 == 8) {
                                            M02 = xo6.M0(2131746196, null);
                                        } else if (i36 != i20) {
                                            str2 = null;
                                            arrayList.add(new Pair(valueOf2, str2));
                                        } else {
                                            M02 = xo6.M0(2131746237, null);
                                        }
                                        str2 = M02;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = xo6.M0(2131744966, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i20 = 14;
                        }
                    }
                    if (profileTab != null) {
                        int a0 = a0(profileTab);
                        int i38 = 0;
                        while (true) {
                            if (i38 >= arrayList.size()) {
                                i38 = -1;
                                break;
                            } else if (((Integer) ((Pair) arrayList.get(i38)).first).intValue() == a0) {
                                break;
                            } else {
                                i38++;
                            }
                        }
                        if (i38 >= 0) {
                            i5 = 0;
                            arrayList.add(0, (Pair) arrayList.remove(i38));
                            if (!arrayList.isEmpty()) {
                                this.I1 = ((Integer) ((Pair) arrayList.get(i5)).first).intValue();
                            }
                            size = arrayList.size();
                            i6 = 0;
                            while (i6 < size) {
                                Object obj3 = arrayList.get(i6);
                                i6++;
                                Pair pair3 = (Pair) obj3;
                                if (yzaVar.e(((Integer) pair3.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    yzaVar.a(((Integer) pair3.first).intValue(), (CharSequence) pair3.second, sparseArray2);
                                }
                                sparseArray = sparseArray2;
                            }
                        }
                    }
                    i5 = 0;
                    if (!arrayList.isEmpty()) {
                    }
                    size = arrayList.size();
                    i6 = 0;
                    while (i6 < size) {
                    }
                }
                selectedTab = getSelectedTab();
                if (selectedTab >= 0) {
                    this.b0[0].y = selectedTab;
                }
                this.H1 = yzaVar.s0;
                yzaVar.c();
                Y0();
                C();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z152 = z11;
        if (this.H1 == yzaVar.s0) {
        }
        if (i17 == 0) {
        }
        int i192 = i18;
        if (z16 == yzaVar.e(8)) {
        }
        if (z13 != yzaVar.e(13)) {
        }
        if (w0() != yzaVar.e(8)) {
        }
        if (z14 == yzaVar.e(14)) {
        }
        i3++;
        y0 = y0();
        int i202 = 14;
        o0b o0bVar2 = this.Q;
        int[] iArr22 = this.O0;
        if (y0) {
        }
        if (i3 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.H1 = yzaVar.s0;
        yzaVar.c();
        Y0();
        C();
    }

    public final int T(boolean z) {
        return this.O1 + this.U1 + (z ? cn.M(52.0f) : 0);
    }

    public final boolean T0(fi7 fi7Var, View view, int i, boolean z) {
        gza gzaVar;
        final TL_stories.StoryItem storyItem;
        k0b k0bVar;
        mpb mpbVar;
        final byte b = 0;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && fi7Var != null && ((gzaVar = this.P) == null || !gzaVar.f)) {
                cn.x1(eVar.getParentActivity().getCurrentFocus());
                final byte b2 = 2;
                long j = this.c1;
                final byte b3 = 1;
                if (!z || (!(z0(getClosestTab()) || getClosestTab() == 8) || this.r1)) {
                    char c = fi7.E0(fi7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(fi7Var.i1(), fi7Var);
                    if (!fi7Var.s(null, false)) {
                        this.T0++;
                    }
                    this.c0.setVisibility(this.T0 == 0 ? 0 : 8);
                    t7 t7Var = this.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    t7 t7Var2 = this.k0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    p1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.E0;
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        View view2 = (View) arrayList2.get(i3);
                        cn.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i3++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.U0 = false;
                    if (view instanceof aya) {
                        ((aya) view).b(true, true);
                    } else if (view instanceof e2b) {
                        ((e2b) view).b(i, true, true);
                    } else if (view instanceof dya) {
                        ((dya) view).f(true, true);
                    } else if (view instanceof wxa) {
                        ((wxa) view).e(true, true);
                    } else if (view instanceof t13) {
                        ((t13) view).c(true, true);
                    } else if (view instanceof d2b) {
                        ((d2b) view).j(true, true);
                    }
                    if (!this.r1) {
                        r1(true);
                    }
                    P0(sparseArrayArr[0]);
                    I1();
                    return true;
                }
                if (view instanceof d2b) {
                    d2b d2bVar = (d2b) view;
                    d2bVar.k(d2bVar.r, d2bVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = fi7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean z0 = z0(getClosestTab());
                    g76 L = g76.L(eVar, view);
                    g76 M = L.M();
                    M.b(R.drawable.ic_ab_back, xo6.M0(2131753710, null), new yq1(L, b), false);
                    M.k();
                    g76.e(M, getStoriesController().A(j, true), hashSet, true, new sta(this, storyItem2, L, b2), new gx0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, xo6.M0(2131744255, null), new u30(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, xo6.M0(2131744239, null), new qxa((Object) this, (Object) fi7Var, (Object) view, i, (byte) 2), false);
                    final byte b4 = 3;
                    if (z0) {
                        int y1 = y1(getClosestTab());
                        String v = getStoriesController().v(y1, j);
                        L.b(R.drawable.tabs_reorder, xo6.M0(2131744240, null), new lya(this, y1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, xo6.M0(2131744241, null), new qxa((Object) this, y1, (Object) storyItem, (Object) v, (byte) 3), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (k0bVar = this.S) != null && (mpbVar = k0bVar.s) != null) {
                            if (mpbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, xo6.M0(2131744237, null), new Runnable(this) { // from class: tya
                                    public final /* synthetic */ a2b b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        a2b a2bVar = this.b;
                                        switch (b5) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a2bVar.u1, a2bVar.getContext());
                                                String M0 = xo6.M0(2131751410, null);
                                                ef efVar = alertDialog$Builder.a;
                                                efVar.V = M0;
                                                efVar.X = xo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(xo6.M0(2131751521, null), new yya(a2bVar, storyItem3));
                                                alertDialog$Builder.g(xo6.M0(2131752532, null), new vga((byte) 11));
                                                efVar.show();
                                                efVar.i();
                                                break;
                                            case 1:
                                                a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                a2bVar.I0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                L.b(R.drawable.chats_pin, xo6.M0(2131744242, null), new Runnable(this) { // from class: tya
                                    public final /* synthetic */ a2b b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        a2b a2bVar = this.b;
                                        switch (b5) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a2bVar.u1, a2bVar.getContext());
                                                String M0 = xo6.M0(2131751410, null);
                                                ef efVar = alertDialog$Builder.a;
                                                efVar.V = M0;
                                                efVar.X = xo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(xo6.M0(2131751521, null), new yya(a2bVar, storyItem3));
                                                alertDialog$Builder.g(xo6.M0(2131752532, null), new vga((byte) 11));
                                                efVar.show();
                                                efVar.i();
                                                break;
                                            case 1:
                                                a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                a2bVar.I0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, xo6.M0(2131744247, null), new Runnable(this) { // from class: tya
                            public final /* synthetic */ a2b b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                a2b a2bVar = this.b;
                                switch (b5) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a2bVar.u1, a2bVar.getContext());
                                        String M0 = xo6.M0(2131751410, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M0;
                                        efVar.X = xo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(xo6.M0(2131751521, null), new yya(a2bVar, storyItem3));
                                        alertDialog$Builder.g(xo6.M0(2131752532, null), new vga((byte) 11));
                                        efVar.show();
                                        efVar.i();
                                        break;
                                    case 1:
                                        a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        a2bVar.I0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, xo6.M0(2131751521, null), new Runnable(this) { // from class: tya
                        public final /* synthetic */ a2b b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            a2b a2bVar = this.b;
                            switch (b5) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a2bVar.u1, a2bVar.getContext());
                                    String M0 = xo6.M0(2131751410, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = xo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(xo6.M0(2131751521, null), new yya(a2bVar, storyItem3));
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), new vga((byte) 11));
                                    efVar.show();
                                    efVar.i();
                                    break;
                                case 1:
                                    a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    a2bVar.I0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = (byte) 3;
                    L.u = true;
                    L.v = true;
                    L.S = true;
                    L.T = (byte) 3;
                    Point point = cn.q;
                    int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                    L.U = min;
                    L.V = (min << 2) / 3;
                    L.t = true;
                    L.g0 = true;
                    L.o0 = true;
                    L.c0();
                    return true;
                }
            }
        }
        return false;
    }

    public final void T1(int i, int i3) {
        w0b w0bVar = this.b0[0];
        if (r0(w0bVar)) {
            gi5 gi5Var = w0bVar.O;
            fi5 fi5Var = gi5Var.b;
            uo9 uo9Var = gi5Var.a;
            if (gi5Var.e == 0 && gi5Var.c.g(i3) >= 0 && uo9Var.getWidth() > 0 && uo9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(uo9Var.getHeight(), fi5Var.M()));
                float height = uo9Var.getHeight() - uo9Var.getPaddingBottom();
                float width = uo9Var.getWidth() / 2.0f;
                float height2 = height > max ? (max + height) / 2.0f : uo9Var.getHeight() / 2.0f;
                if (fi5Var.x(height2)) {
                    hi5 hi5Var = gi5Var.d;
                    if (hi5Var.e == 2) {
                        hi5Var.e = (byte) 3;
                        hi5Var.g = -1;
                        hi5Var.f = -1;
                    }
                    if (gi5Var.b(width, height2)) {
                        gi5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (r0(w0bVar)) {
            w0bVar.s.x1(i3);
            w0bVar.h.e0();
            cn.Z3(w0bVar.h);
        }
    }

    public final int U(int i) {
        return Y(i) + cn.M(54.0f) + this.S1 + this.T1 + this.e2 + (i == 9 ? cn.M(64.0f) : 0) + ((i == 0 || m0(i)) ? cn.M(2.0f) : 0);
    }

    public boolean U0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean U1(View view, View view2) {
        if (s0()) {
            return null;
        }
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[0];
        if (w0bVar == null) {
            return null;
        }
        boolean m0 = m0(w0bVar.y);
        int[] iArr = this.f1;
        int S = S(m0 ? 1 : 0, iArr[m0 ? 1 : 0], true);
        if (view != null && S == S(m0 ? 1 : 0, S, true)) {
            view.setEnabled(false);
            view.animate().alpha(0.5f).start();
        }
        if (iArr[m0 ? 1 : 0] != S) {
            if (view2 != null && !view2.isEnabled()) {
                view2.setEnabled(true);
                view2.animate().alpha(1.0f).start();
            }
            if (!m0) {
                yxa.C(S);
            } else if (X(w0bVarArr[0].y) >= 5 || z0(w0bVarArr[0].y)) {
                yxa.G(S);
            }
            T1(m0 ? 1 : 0, S);
        }
        return Boolean.valueOf(S != S(m0 ? 1 : 0, S, true));
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[1];
        if (w0bVar != null && h0(w0bVar.y)) {
            f2 = 0.0f + f;
        }
        w0b w0bVar2 = w0bVarArr[0];
        return (w0bVar2 == null || !h0(w0bVar2.y)) ? f2 : (1.0f - f) + f2;
    }

    public final void V0(float f) {
        w0b[] w0bVarArr = this.b0;
        if (f != 1.0f || w0bVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                w0bVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                w0bVarArr[1].setTranslationX(w0bVarArr[0].getMeasuredWidth() - (w0bVarArr[0].getMeasuredWidth() * f));
            } else {
                w0bVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                w0bVarArr[1].setTranslationX((w0bVarArr[0].getMeasuredWidth() * f) - w0bVarArr[0].getMeasuredWidth());
            }
            Z0(getTabProgress());
            float V = V(f);
            this.g0 = V;
            this.i0.setVisibility((V == 0.0f || !q() || n0()) ? 4 : 0);
            t7 t7Var = this.e0;
            if (t7Var == null || q()) {
                this.f0 = W(f);
                Q1();
            } else {
                setSearchItemVisibility(y0() ? 8 : 4);
                this.f0 = 0.0f;
            }
            L1(false);
            if (f == 1.0f) {
                w0b w0bVar = w0bVarArr[0];
                w0bVarArr[0] = w0bVarArr[1];
                w0bVarArr[1] = w0bVar;
                w0bVar.setVisibility(8);
                if (t7Var != null && this.o0 == 2) {
                    setSearchItemVisibility(y0() ? 8 : 4);
                }
                this.o0 = (byte) 0;
                v1();
            }
        }
    }

    public final Boolean V1(View view, View view2) {
        if (s0()) {
            return null;
        }
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[0];
        if (w0bVar == null) {
            return null;
        }
        if (this.d1 && m0(w0bVar.y)) {
            return null;
        }
        boolean m0 = m0(w0bVarArr[0].y);
        int[] iArr = this.f1;
        int S = S(m0 ? 1 : 0, iArr[m0 ? 1 : 0], false);
        if (view2 != null && S == S(m0 ? 1 : 0, S, false)) {
            view2.setEnabled(false);
            view2.animate().alpha(0.5f).start();
        }
        if (iArr[m0 ? 1 : 0] != S) {
            if (view != null && !view.isEnabled()) {
                view.setEnabled(true);
                view.animate().alpha(1.0f).start();
            }
            if (!m0) {
                yxa.C(S);
            } else if (X(w0bVarArr[0].y) >= 5 || z0(w0bVarArr[0].y)) {
                yxa.G(S);
            }
            T1(m0 ? 1 : 0, S);
        }
        return Boolean.valueOf(S != S(m0 ? 1 : 0, S, false));
    }

    public final float W(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[1];
        if (w0bVar != null && v0(w0bVar.y) && w0bVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        w0b w0bVar2 = w0bVarArr[0];
        return (w0bVar2 == null || !v0(w0bVar2.y) || w0bVarArr[0].y == 11) ? f2 : (1.0f - f) + f2;
    }

    public final int X(int i) {
        x1b B1;
        mpb mpbVar;
        if (!m0(i) || (B1 = B1(i)) == null || (mpbVar = B1.s) == null) {
            return 0;
        }
        return mpbVar.g();
    }

    public final int Y(int i) {
        gza gzaVar = this.P;
        return (int) ((gzaVar == null || !(z0(i) || i == 8)) ? 0.0f : gzaVar.getVisibilityFactor() * cn.M(40.0f));
    }

    public void Y0() {
        boolean z = y0() || n0();
        v1b v1bVar = this.T.x;
        if (v1bVar != null) {
            v1bVar.b(z && getClosestTab() == 9);
        }
        v1b v1bVar2 = this.S.x;
        if (v1bVar2 != null) {
            v1bVar2.b(z && getClosestTab() == 8);
        }
        for (z1b z1bVar : this.b2.values()) {
            y1b y1bVar = z1bVar.c;
            if (y1bVar.s != null) {
                y1bVar.x.b(z && getClosestTab() == z1bVar.a);
            }
        }
        t7 t7Var = this.e0;
        if (t7Var != null) {
            wza wzaVar = this.A0;
            t7Var.setSearchFieldHint(xo6.M0((wzaVar != null && wzaVar.a() && getSelectedTab() == 11) ? 2131745427 : 2131745395, null));
        }
        C();
        B(true, true);
    }

    public void Z0(float f) {
        Q0();
    }

    public final void a1(int i, long j, e eVar) {
        new xka(eVar, j, this.f1[1], new g18(this, j, i, (byte) 2)).show();
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.ui));
        hashSet.add(Integer.valueOf(l8c.X5));
        hashSet.add(Integer.valueOf(l8c.si));
        hashSet.add(Integer.valueOf(l8c.ti));
        hashSet.add(Integer.valueOf(l8c.E6));
        hashSet.add(Integer.valueOf(l8c.D6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.kj));
        hashSet.add(Integer.valueOf(l8c.ri));
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.T8));
        hashSet.add(Integer.valueOf(l8c.R8));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.di));
        hashSet.add(Integer.valueOf(l8c.Y6));
        hashSet.add(Integer.valueOf(l8c.Z6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.r7));
        hashSet.add(Integer.valueOf(l8c.n7));
        hashSet.add(Integer.valueOf(l8c.q7));
        hashSet.add(Integer.valueOf(l8c.Vd));
        hashSet.add(Integer.valueOf(l8c.hd));
    }

    public final float b0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i3 >= w0bVarArr.length) {
                break;
            }
            w0b w0bVar = w0bVarArr[i3];
            if (w0bVar != null) {
                int i5 = w0bVar.y;
                if ((z && i == 8 && z0(i5)) || i5 == i) {
                    i4++;
                    width = w0bVarArr[i3].getTranslationX();
                }
            }
            i3++;
        }
        if (i4 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void b1(int i, long j, e eVar) {
        el.s0(eVar, xo6.M0(2131751521, null), cn.W2(xo6.a0(null, null, 2131744245, getStoriesController().v(i, j))), xo6.M0(2131751521, null), true, new i12((Object) this, j, i, (byte) 6));
    }

    public final float c0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i3 >= w0bVarArr.length) {
                return f;
            }
            w0b w0bVar = w0bVarArr[i3];
            if (w0bVar != null) {
                int i4 = w0bVar.y;
                if ((z && i == 8 && z0(i4)) || i4 == i) {
                    f = (1.0f - Math.abs(w0bVarArr[i3].getTranslationX() / getWidth())) + f;
                }
            }
            i3++;
        }
    }

    public final void c1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        h8c resourceProvider = eVar.getResourceProvider();
        gh ghVar = new gh((Object) this, j, i, (byte) 6);
        Pattern pattern = el.a;
        el.O(context, eVar, xo6.M0(2131744232, null), xo6.M0(2131744231, null), xo6.M0(2131744230, null), v, 12, xo6.M0(2131745839, null), resourceProvider, ghVar);
    }

    public final int d0(int i) {
        h8c h8cVar = this.u1;
        return h8cVar != null ? h8cVar.h(i) : l8c.v0(null, i, false);
    }

    public final void d1(int i, boolean z) {
        w0b[] w0bVarArr = this.b0;
        if (w0bVarArr[0].y == i) {
            return;
        }
        w0b w0bVar = w0bVarArr[1];
        w0bVar.y = i;
        w0bVar.setVisibility(0);
        j0();
        D1(true);
        this.a1 = z;
        Y0();
        m(!v0(i));
        L1(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x045c  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v8 */
    @Override // f38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i3, Object... objArr) {
        kza kzaVar;
        fi7 fi7Var;
        TL_stories.StoryItem storyItem;
        TL_stories.StoryViews storyViews;
        int i4;
        ArrayList arrayList;
        u1b u1bVar;
        int i5;
        int size;
        int i6;
        boolean z;
        kza kzaVar2;
        int i7;
        int i8;
        kza kzaVar3;
        int i9;
        int i10;
        kza kzaVar4;
        int i11 = j38.X;
        zo9 zo9Var = this.H;
        zo9 zo9Var2 = this.x;
        o1b o1bVar = this.r;
        zo9 zo9Var3 = this.w;
        zo9 zo9Var4 = this.s;
        e eVar = this.k1;
        j1b j1bVar = this.y;
        u1b u1bVar2 = this.n;
        long j = this.c1;
        w0b[] w0bVarArr = this.b0;
        p1b[] p1bVarArr = this.i1;
        if (i == i11) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != p1bVarArr[intValue3].p) {
                if (this.j1 == null || !p1bVarArr[intValue3].a.isEmpty() || p1bVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    zo9Var = u1bVar2;
                } else if (intValue3 == 1) {
                    zo9Var = zo9Var4;
                } else if (intValue3 == 2) {
                    zo9Var = zo9Var3;
                } else if (intValue3 == 3) {
                    zo9Var = o1bVar;
                } else if (intValue3 == 4) {
                    zo9Var = zo9Var2;
                } else if (intValue3 != 5) {
                    zo9Var = intValue3 == 15 ? j1bVar : null;
                }
                if (zo9Var != null) {
                    for (int i12 = 0; i12 < w0bVarArr.length; i12++) {
                        w0b w0bVar = w0bVarArr[i12];
                        if (w0bVar != null && (kzaVar2 = w0bVar.h) != null && kzaVar2.getAdapter() == zo9Var) {
                            w0bVarArr[i12].h.I0();
                        }
                    }
                    zo9Var.f();
                }
                this.U0 = true;
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[2];
            boolean B = km3.B(j);
            int i13 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                p1bVarArr[intValue3].f[i13] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                zo9Var = u1bVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                zo9Var = zo9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                zo9Var = zo9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                zo9Var = o1bVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                zo9Var = zo9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                zo9Var = j1bVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                zo9Var = null;
            }
            int size2 = p1bVarArr[i7].a.size();
            if (zo9Var != null) {
                i8 = zo9Var.b();
                if (zo9Var instanceof po9) {
                    ((po9) zo9Var).L();
                }
            } else {
                i8 = 0;
            }
            p1bVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r11 = 1;
                int size3 = arrayList2.size() - 1;
                while (size3 >= 0) {
                    fi7 fi7Var2 = (fi7) arrayList2.get(size3);
                    if (p1bVarArr[i7].a(fi7Var2, i13, r11, B)) {
                        sparseBooleanArray.put(fi7Var2.i1(), r11);
                        p1b p1bVar = p1bVarArr[i7];
                        int i14 = p1bVar.m - r11;
                        p1bVar.m = i14;
                        if (i14 < 0) {
                            p1bVar.m = 0;
                        }
                    }
                    size3--;
                    r11 = 1;
                }
                p1bVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                p1b p1bVar2 = p1bVarArr[i7];
                if (p1bVar2.l) {
                    p1bVar2.m = 0;
                }
            } else {
                ?? r10 = 0;
                int i15 = 0;
                while (i15 < arrayList2.size()) {
                    fi7 fi7Var3 = (fi7) arrayList2.get(i15);
                    if (p1bVarArr[i7].a(fi7Var3, i13, r10, B)) {
                        sparseBooleanArray.put(fi7Var3.i1(), true);
                        p1b p1bVar3 = p1bVarArr[i7];
                        int i16 = p1bVar3.n - 1;
                        p1bVar3.n = i16;
                        if (i16 < 0) {
                            p1bVar3.n = r10;
                        }
                    }
                    i15++;
                    r10 = 0;
                }
                p1b p1bVar4 = p1bVarArr[i7];
                if (p1bVar4.o && p1bVar4.a.size() > 0) {
                    p1b p1bVar5 = p1bVarArr[i7];
                    p1bVar5.k = ((fi7) p1bVar5.a.get(0)).i1();
                }
                p1bVarArr[i7].i[i13] = ((Boolean) objArr[5]).booleanValue();
                p1b p1bVar6 = p1bVarArr[i7];
                if (p1bVar6.i[i13]) {
                    int size4 = p1bVar6.b[i13].size();
                    if (i13 == 0) {
                        size4 += p1bVarArr[i7].m;
                    }
                    p1bVarArr[i7].f[i13] = size4;
                }
            }
            if (!booleanValue && i13 == 0) {
                p1b p1bVar7 = p1bVarArr[i7];
                if (p1bVar7.i[i13] && this.V0 != 0) {
                    p1bVar7.g = true;
                    eVar.getMediaDataController().R0(this.V0, 50, p1bVarArr[i7].j[1], 0, i7, this.d, 1, eVar.getClassGuid(), p1bVarArr[i7].p, null, null);
                }
            }
            int i17 = i7;
            if (zo9Var != null) {
                kza kzaVar5 = null;
                for (int i18 = 0; i18 < w0bVarArr.length; i18++) {
                    w0b w0bVar2 = w0bVarArr[i18];
                    if (w0bVar2 != null && (kzaVar4 = w0bVar2.h) != null && kzaVar4.getAdapter() == zo9Var) {
                        kza kzaVar6 = w0bVarArr[i18].h;
                        kzaVar6.I0();
                        kzaVar5 = kzaVar6;
                    }
                }
                int b = zo9Var.b();
                if (zo9Var != u1bVar2) {
                    try {
                        zo9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (u1bVar2.b() == i8) {
                    cn.Z3(kzaVar5);
                } else {
                    u1bVar2.f();
                }
                if (!p1bVarArr[i17].a.isEmpty() || p1bVarArr[i17].g) {
                    if (kzaVar5 != null && (zo9Var == u1bVar2 || b >= i8)) {
                        j(kzaVar5, i8, sparseBooleanArray);
                    }
                } else if (kzaVar5 != null) {
                    j(kzaVar5, i8, sparseBooleanArray);
                }
                if (kzaVar5 != null && !p1bVarArr[i17].o) {
                    if (size2 == 0) {
                        for (int i19 = 0; i19 < 2; i19++) {
                            if (w0bVarArr[i19].y == 0) {
                                int L = u1bVar2.L(0);
                                w();
                                ((di6) kzaVar5.getLayoutManager()).g1(L, 0);
                            }
                        }
                    } else {
                        for (int i20 = 0; i20 < w0bVarArr.length; i20++) {
                            if (!w0bVarArr[i20].e() && (kzaVar3 = w0bVarArr[i20].h) != null) {
                                int i21 = 0;
                                int i22 = 0;
                                for (int i23 = 0; i23 < kzaVar3.getChildCount(); i23++) {
                                    View childAt = kzaVar3.getChildAt(i23);
                                    if (childAt instanceof d2b) {
                                        d2b d2bVar = (d2b) childAt;
                                        int messageId = d2bVar.getMessageId();
                                        i22 = d2bVar.getTop();
                                        i21 = messageId;
                                    }
                                    if (childAt instanceof aya) {
                                        aya ayaVar = (aya) childAt;
                                        int i1 = ayaVar.getMessage().i1();
                                        i22 = ayaVar.getTop();
                                        i21 = i1;
                                    }
                                    if (childAt instanceof wxa) {
                                        wxa wxaVar = (wxa) childAt;
                                        i21 = wxaVar.getMessage().i1();
                                        i22 = wxaVar.getTop();
                                    }
                                    if (i21 != 0) {
                                        break;
                                    }
                                }
                                if (i21 != 0) {
                                    int i24 = w0bVarArr[i20].y;
                                    if (m0(i24)) {
                                        x1b B1 = B1(i24);
                                        if (B1 != null && B1.s != null) {
                                            i9 = 0;
                                            while (i9 < B1.s.i.size()) {
                                                if (i21 == ((fi7) B1.s.i.get(i9)).i1()) {
                                                    break;
                                                } else {
                                                    i9++;
                                                }
                                            }
                                        }
                                        i9 = -1;
                                        i10 = i9;
                                    } else if (i24 >= 0 && i24 < p1bVarArr.length) {
                                        i9 = 0;
                                        while (true) {
                                            if (i9 >= p1bVarArr[i24].a.size()) {
                                                i9 = -1;
                                                break;
                                            } else if (i21 == ((fi7) p1bVarArr[i24].a.get(i9)).i1()) {
                                                break;
                                            } else {
                                                i9++;
                                            }
                                        }
                                        i10 = p1bVarArr[i24].m + i9;
                                    }
                                    if (i9 >= 0) {
                                        w();
                                        ((di6) kzaVar3.getLayoutManager()).g1(i10, (-w0bVarArr[i20].h.getPaddingTop()) + i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            p1b p1bVar8 = p1bVarArr[i17];
            if (p1bVar8.o) {
                if (p1bVar8.a.size() == 0) {
                    N0(i17);
                } else {
                    p1bVarArr[i17].o = false;
                }
            }
            this.U0 = true;
            return;
        }
        u1b u1bVar3 = u1bVar2;
        if (i == j38.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat N0 = km3.y(j) ? eVar.getMessagesController().N0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (hh2.T(N0)) {
                if (longValue2 == 0 && this.V0 != 0) {
                    i5 = 1;
                    ArrayList arrayList3 = (ArrayList) objArr[0];
                    size = arrayList3.size();
                    i6 = 0;
                    z = false;
                    int i25 = -1;
                    while (i6 < size) {
                        int i26 = size;
                        int i27 = 0;
                        while (i27 < p1bVarArr.length) {
                            ArrayList arrayList4 = arrayList3;
                            if (p1bVarArr[i27].b(((Integer) arrayList3.get(i6)).intValue(), i5) != null) {
                                i25 = i27;
                                z = true;
                            }
                            i27++;
                            arrayList3 = arrayList4;
                        }
                        i6++;
                        size = i26;
                    }
                    if (z) {
                        this.U0 = true;
                        if (u1bVar3 != null) {
                            u1bVar3.f();
                        }
                        if (zo9Var4 != null) {
                            zo9Var4.f();
                        }
                        if (zo9Var3 != null) {
                            zo9Var3.f();
                        }
                        if (o1bVar != null) {
                            o1bVar.X(false);
                        }
                        if (zo9Var2 != null) {
                            zo9Var2.f();
                        }
                        if (j1bVar != null) {
                            j1bVar.f();
                        }
                        if (zo9Var != null) {
                            zo9Var.f();
                        }
                        if (i25 == 0 || i25 == 1 || i25 == 2 || i25 == 4) {
                            M0(true);
                        }
                    }
                    Q(i25);
                    return;
                }
                if (longValue2 != N0.id) {
                    return;
                }
            } else if (longValue2 != 0) {
                return;
            }
            i5 = 0;
            ArrayList arrayList32 = (ArrayList) objArr[0];
            size = arrayList32.size();
            i6 = 0;
            z = false;
            int i252 = -1;
            while (i6 < size) {
            }
            if (z) {
            }
            Q(i252);
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != j) {
                return;
            }
            ArrayList arrayList5 = (ArrayList) objArr[1];
            boolean B2 = km3.B(j);
            int i28 = 0;
            boolean z2 = false;
            while (i28 < arrayList5.size()) {
                fi7 fi7Var4 = (fi7) arrayList5.get(i28);
                if (fi7.r1(fi7Var4.k) == null || fi7Var4.A5()) {
                    arrayList = arrayList5;
                    u1bVar = u1bVar3;
                } else {
                    int i0 = x57.i0(fi7Var4.k);
                    u1bVar = u1bVar3;
                    if (i0 == -1) {
                        return;
                    }
                    p1b p1bVar9 = p1bVarArr[i0];
                    arrayList = arrayList5;
                    if (p1bVar9.l) {
                        if (p1bVar9.a(fi7Var4, fi7.E0(fi7Var4.k) == j ? 0 : 1, true, B2)) {
                            this.O0[i0] = 1;
                            z2 = true;
                        }
                    }
                }
                i28++;
                arrayList5 = arrayList;
                u1bVar3 = u1bVar;
            }
            u1b u1bVar4 = u1bVar3;
            boolean z3 = true;
            if (z2) {
                this.U0 = true;
                int i29 = 0;
                while (i29 < w0bVarArr.length) {
                    int i30 = w0bVarArr[i29].y;
                    zo9 zo9Var5 = i30 == 0 ? u1bVar4 : i30 == z3 ? zo9Var4 : i30 == 2 ? zo9Var3 : i30 == 3 ? o1bVar : i30 == 4 ? zo9Var2 : i30 == 5 ? zo9Var : i30 == 15 ? j1bVar : null;
                    if (zo9Var5 != null) {
                        zo9Var5.b();
                        u1bVar4.f();
                        zo9Var4.f();
                        zo9Var3.f();
                        o1bVar.X(false);
                        zo9Var2.f();
                        j1bVar.f();
                        zo9Var.f();
                    }
                    i29++;
                    z3 = true;
                }
                S1(z3);
                return;
            }
            return;
        }
        if (i == j38.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.V0) {
                int i31 = l.longValue() == j ? 0 : 1;
                for (p1b p1bVar10 : p1bVarArr) {
                    p1bVar10.d(i31, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i32 = j38.j2;
        int i33 = j38.h2;
        int i34 = j38.i2;
        if (i == i32 || i == i34 || i == i33) {
            if (i != i33 && i != i34) {
                if (((fi7) objArr[0]).T == 0) {
                    for (int i35 = 0; i35 < w0bVarArr.length; i35++) {
                        int childCount = w0bVarArr[i35].h.getChildCount();
                        for (int i36 = 0; i36 < childCount; i36++) {
                            View childAt2 = w0bVarArr[i35].h.getChildAt(i36);
                            if (childAt2 instanceof wxa) {
                                wxa wxaVar2 = (wxa) childAt2;
                                if (wxaVar2.getMessage() != null) {
                                    wxaVar2.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i37 = 0; i37 < w0bVarArr.length; i37++) {
                w0b w0bVar3 = w0bVarArr[i37];
                if (w0bVar3 != null && (kzaVar = w0bVar3.h) != null) {
                    int childCount2 = kzaVar.getChildCount();
                    for (int i38 = 0; i38 < childCount2; i38++) {
                        View childAt3 = w0bVarArr[i37].h.getChildAt(i38);
                        if (childAt3 instanceof wxa) {
                            wxa wxaVar3 = (wxa) childAt3;
                            if (wxaVar3.getMessage() != null) {
                                wxaVar3.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == j38.G5) {
            mpb mpbVar = (mpb) objArr[0];
            k0b k0bVar = this.S;
            if (k0bVar == null || mpbVar != k0bVar.s) {
                m0b m0bVar = this.T;
                if (m0bVar == null || mpbVar != m0bVar.s) {
                    Iterator it = this.b2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        z1b z1bVar = (z1b) it.next();
                        if (z1bVar.c.s == mpbVar) {
                            i4 = z1bVar.a;
                            break;
                        }
                    }
                } else {
                    i4 = 9;
                }
            } else {
                i4 = 8;
            }
            w0b Q = Q(i4);
            if (Q != null) {
                if (Q.b != (mpbVar.g() > 0)) {
                    Q.b = mpbVar.g() > 0;
                    H1(Q, true);
                }
            }
            if (Q != null) {
                cn.t2(Q.h);
                if (Q.h.getLayoutManager() instanceof di6) {
                    uo9 uo9Var = Q.h;
                    A(Q, uo9Var, (di6) uo9Var.getLayoutManager());
                }
            }
            q0b q0bVar = this.s1;
            if (q0bVar != null) {
                q0bVar.c0();
                return;
            }
            return;
        }
        if (i == j38.E5) {
            for (w0b w0bVar4 : w0bVarArr) {
                if (w0bVar4 != null && w0bVar4.h != null && m0(w0bVar4.y)) {
                    if (!o0() || w0bVar4.h.getAdapter() == null) {
                        for (int i39 = 0; i39 < w0bVar4.h.getChildCount(); i39++) {
                            View childAt4 = w0bVar4.h.getChildAt(i39);
                            if (childAt4 instanceof d2b) {
                                d2b d2bVar2 = (d2b) childAt4;
                                jp jpVar = d2bVar2.T;
                                if (!d2bVar2.h0 || (fi7Var = d2bVar2.n) == null || (storyItem = fi7Var.l) == null || (storyViews = storyItem.views) == null) {
                                    d2bVar2.R = false;
                                    jpVar.t("", false, true);
                                } else {
                                    int i40 = storyViews.views_count;
                                    d2bVar2.R = i40 > 0;
                                    jpVar.t(cn.p0(i40, 0), true, true);
                                }
                            }
                        }
                    } else {
                        cn.t2(w0bVar4.h);
                    }
                }
            }
            return;
        }
        if (i == j38.l3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.J.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i41 = j38.m3;
        l1b l1bVar = this.K;
        if (i == i41) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                l1bVar.F(true);
                S1(true);
                z();
                Y0();
                return;
            }
            return;
        }
        if (i == j38.r) {
            l1bVar.F(true);
            return;
        }
        if (i == j38.M3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == j38.d4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                o0b o0bVar = this.Q;
                if (o0bVar != null) {
                    TLRPC.ChatFull chatFull = o0bVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i42 = 0; i42 < o0bVar.d.participants.participants.size(); i42++) {
                            o0bVar.d.participants.participants.get(i42).setRank(longValue4, str);
                        }
                    }
                    for (w0b w0bVar5 : w0bVarArr) {
                        if (w0bVar5.y == 7) {
                            cn.Z3(w0bVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == j38.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i43 = 0; i43 < w0bVarArr.length; i43++) {
                if (w0bVarArr[i43].h.getAdapter() == j1bVar) {
                    kza kzaVar7 = w0bVarArr[i43].h;
                    ArrayList arrayList6 = j1bVar.n;
                    for (int i44 = 0; i44 < arrayList6.size(); i44++) {
                        fi7 fi7Var5 = (fi7) arrayList6.get(i44);
                        if (fi7Var5 != null && fi7Var5.H1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = fi7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                fi7.r6(tL_messageMediaPoll, pollResults);
                                j1bVar.g(i44);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yza yzaVar = this.z0;
        if (yzaVar != null) {
            canvas.save();
            canvas.translate(yzaVar.getX(), yzaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        vza vzaVar = this.I0;
        if (vzaVar != null) {
            int i = vzaVar.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(vzaVar.getX(), vzaVar.getY());
                vzaVar.setDrawOverlay(true);
                vzaVar.draw(canvas);
                vzaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof w0b) && this.V1 < this.T1) {
            canvas.save();
            canvas.clipRect(0, -this.V1, getWidth(), getHeight() + this.U1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != this.I0 || this.G0 != null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        w0b[] w0bVarArr = this.b0;
        float top = w0bVarArr[0].getTop();
        gza gzaVar = this.P;
        if (gzaVar != null && ((i = w0bVarArr[0].y) == 8 || z0(i))) {
            top -= gzaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + cn.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final void e1(String str) {
        boolean H3 = cn.H3(str);
        e eVar = this.k1;
        if (H3) {
            el.n0(eVar, str, true, true);
        } else {
            m31.u(eVar.getParentActivity(), str);
        }
    }

    public final void f(View view) {
        w0b[] w0bVarArr = this.b0;
        addView(view, Math.max(indexOfChild(w0bVarArr[0]), indexOfChild(w0bVarArr[1])) + 1, mgf.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        return this.k1.getConnectionsManager().getConnectionState() == 3;
    }

    public int f1() {
        return -1;
    }

    public final SpannableStringBuilder g() {
        if (this.N1 == null) {
            this.N1 = new SpannableStringBuilder();
            boolean o0 = o0();
            SpannableStringBuilder spannableStringBuilder = this.N1;
            if (o0) {
                spannableStringBuilder.append((CharSequence) xo6.M0(2131746263, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new pr2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) xo6.M0(2131744259, null));
            }
        }
        return this.N1;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        fi7 fi7Var;
        TLRPC.Message message;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (true) {
                sparseArrayArr = this.S0;
                if (i3 >= sparseArrayArr[i].size()) {
                    break;
                }
                arrayList.add(Integer.valueOf(sparseArrayArr[i].keyAt(i3)));
                i3++;
            }
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                Object obj = arrayList.get(i4);
                i4++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0 && (fi7Var = (fi7) sparseArrayArr[i].get(num.intValue())) != null && (message = fi7Var.k) != null && message.noforwards) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return z;
            }
        }
        return z;
    }

    public final void g1(ArrayList arrayList, boolean z) {
        k0b k0bVar = this.S;
        if (k0bVar == null || k0bVar.s == null) {
            return;
        }
        e eVar = this.k1;
        if (z && arrayList.size() > eVar.getMessagesController().r4.E2.f()) {
            y50.w(xo6.G(eVar.getMessagesController().r4.E2.f(), "StoriesPinLimit", new Object[0]), d61.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        mpb mpbVar = k0bVar.s;
        int i = mpbVar.c;
        ArrayList arrayList2 = mpbVar.g;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        boolean z2 = true;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Integer num = (Integer) arrayList.get(size);
            num.getClass();
            if (z) {
                if (!arrayList3.contains(num)) {
                    arrayList3.add(0, num);
                }
            } else if (arrayList3.contains(num)) {
                arrayList3.remove(num);
            }
        }
        boolean z3 = arrayList3.size() > pq7.v1(i).r4.E2.f();
        if (!z3) {
            boolean z4 = arrayList2.size() != arrayList3.size();
            if (!z4) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        break;
                    }
                    if (arrayList2.get(i3) != arrayList3.get(i3)) {
                        z4 = true;
                        break;
                    }
                    i3++;
                }
            }
            if (z4) {
                arrayList2.clear();
                arrayList2.addAll(arrayList3);
                mpbVar.d(true);
                TLMethod_stories_togglePinnedToTop tLMethod_stories_togglePinnedToTop = new TLMethod_stories_togglePinnedToTop();
                tLMethod_stories_togglePinnedToTop.id.addAll(arrayList2);
                tLMethod_stories_togglePinnedToTop.peer = pq7.v1(i).m1(mpbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_togglePinnedToTop, new lj2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            y50.w(xo6.G(eVar.getMessagesController().r4.E2.f(), "StoriesPinLimit", new Object[0]), d61.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            d61.b0(eVar).I(R.raw.ic_pin, cn.W2(xo6.G(arrayList.size(), "StoriesPinned", new Object[0])), xo6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            y50.w(xo6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), d61.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public SparseArray<fi7> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        w0b w0bVar;
        w0b w0bVar2;
        mpb mpbVar;
        mpb mpbVar2;
        float f = 1.0f;
        w0b[] w0bVarArr = this.b0;
        if (w0bVarArr != null && (w0bVar = w0bVarArr[0]) != null && (w0bVar2 = w0bVarArr[1]) != null && w0bVar.r != null && w0bVar2.r != null) {
            int i = w0bVar.y;
            int i3 = w0bVar2.y;
            boolean z = z0(i) || i == 8;
            boolean z2 = z0(i3) || i3 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - w0bVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - w0bVarArr[1].r.getVisibilityFactor();
                x1b B1 = B1(w0bVarArr[0].y);
                if (i == 8 || (B1 != null && (mpbVar2 = B1.s) != null && mpbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                x1b B12 = B1(i3);
                if (i3 != 8 && (B12 == null || (mpbVar = B12.s) == null || mpbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return cn.V1(visibilityFactor, f, Math.abs(w0bVarArr[0].getTranslationX() / w0bVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[1];
        if (w0bVar != null && w0bVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return w0bVarArr[1].y;
            }
            if (Math.abs(w0bVarArr[1].getTranslationX()) < w0bVarArr[1].getMeasuredWidth() / 2.0f) {
                return w0bVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public uo9 getCurrentListView() {
        i0b i0bVar;
        w0b w0bVar = this.b0[0];
        int i = w0bVar.y;
        return i == 13 ? this.N.getCurrentListView() : i == 14 ? this.O.getCurrentListView() : (i != 12 || (i0bVar = this.M) == null) ? w0bVar.h : i0bVar.a.E0;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.i1[0].q;
    }

    public TextView getSaveItem() {
        return this.h0;
    }

    public t7 getSearchItem() {
        return this.e0;
    }

    public yj9 getSearchOptionsItem() {
        return this.j0;
    }

    public int getSectionContentAboveTop() {
        if (this.R1) {
            return Math.min(this.V1, this.T1);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.z0.getCurrentTabId();
        gza gzaVar = this.P;
        if (gzaVar != null && currentTabId == 8) {
            int currentAlbumId = gzaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return z1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public TL_stories.MediaArea getStoriesArea() {
        return null;
    }

    public String getStoriesHashtag() {
        return null;
    }

    public String getStoriesHashtagUsername() {
        return null;
    }

    @Deprecated
    public float getTabProgress() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i >= w0bVarArr.length) {
                return f;
            }
            w0b w0bVar = w0bVarArr[i];
            if (w0bVar != null) {
                f = ((1.0f - Math.abs(w0bVar.getTranslationX() / getWidth())) * w0bVar.y) + f;
            }
            i++;
        }
    }

    public ArrayList<p9c> getThemeDescriptions() {
        ArrayList<p9c> arrayList = new ArrayList<>();
        arrayList.add(new p9c(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.t6));
        int i = l8c.t8;
        arrayList.add(new p9c(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        t7 t7Var = this.l0;
        if (t7Var != null) {
            arrayList.add(new p9c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        }
        t7 t7Var2 = this.k0;
        if (t7Var2 != null) {
            arrayList.add(new p9c(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = l8c.s8;
        ImageView imageView = this.t0;
        arrayList.add(new p9c(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (o9c) null, i3));
        arrayList.add(new p9c(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (o9c) null, l8c.pi));
        yza yzaVar = this.z0;
        arrayList.add(new p9c(yzaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.oi));
        arrayList.add(new p9c(yzaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.ni));
        arrayList.add(new p9c(yzaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.qi));
        vza vzaVar = this.I0;
        if (vzaVar != null) {
            arrayList.add(new p9c(vzaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (o9c) null, l8c.p7));
            arrayList.add(new p9c(vzaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (o9c) null, l8c.o7));
            arrayList.add(new p9c(vzaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (o9c) null, l8c.s7));
            arrayList.add(new p9c(vzaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (o9c) null, l8c.u7));
        }
        final int i4 = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i4 >= w0bVarArr.length) {
                return arrayList;
            }
            o9c o9cVar = new o9c() { // from class: uya
                @Override // o9c
                public final void b() {
                    w0b[] w0bVarArr2 = a2b.this.b0;
                    int i5 = i4;
                    kza kzaVar = w0bVarArr2[i5].h;
                    if (kzaVar != null) {
                        int childCount = kzaVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = w0bVarArr2[i5].h.getChildAt(i6);
                            if (childAt instanceof e2b) {
                                e2b e2bVar = (e2b) childAt;
                                for (int i7 = 0; i7 < 6; i7++) {
                                    e2bVar.a[i7].e.invalidate();
                                }
                            } else if (childAt instanceof tc9) {
                                ((tc9) childAt).x(0);
                            } else if (childAt instanceof ewc) {
                                ((ewc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // o9c
                public final void a(float f) {
                }
            };
            arrayList.add(new p9c(w0bVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.m8));
            arrayList.add(new p9c(w0bVarArr[i4].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.c6));
            arrayList.add(new p9c(w0bVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.W6));
            int i5 = l8c.b6;
            arrayList.add(new p9c(w0bVarArr[i4].h, 0, new Class[]{co6.class}, new String[]{"progressBar"}, (Drawable[]) null, (o9c) null, i5));
            arrayList.add(new p9c(w0bVarArr[i4].h, 0, new Class[]{ewc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, o9cVar, l8c.h6));
            arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.I7));
            arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.J7));
            arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.K7));
            arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.L7));
            arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.M7));
            arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.N7));
            arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.O7));
            int i6 = l8c.c7;
            arrayList.add(new p9c(w0bVarArr[i4].h, TLObject.FLAG_13, new Class[]{aya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i6));
            int i7 = l8c.e7;
            arrayList.add(new p9c(w0bVarArr[i4].h, TLObject.FLAG_14, new Class[]{aya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i7));
            arrayList.add(new p9c(w0bVarArr[i4].h, 8, new Class[]{aya.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (o9c) null, l8c.ij));
            arrayList.add(new p9c(w0bVarArr[i4].h, 0, new Class[]{co6.class}, new String[]{"progressBar"}, (Drawable[]) null, (o9c) null, i5));
            arrayList.add(new p9c(w0bVarArr[i4].h, TLObject.FLAG_13, new Class[]{wxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i6));
            arrayList.add(new p9c(w0bVarArr[i4].h, TLObject.FLAG_14, new Class[]{wxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i7));
            arrayList.add(new p9c(w0bVarArr[i4].h, TLObject.FLAG_13, new Class[]{dya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i6));
            arrayList.add(new p9c(w0bVarArr[i4].h, TLObject.FLAG_14, new Class[]{dya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i7));
            arrayList.add(new p9c(w0bVarArr[i4].h, TLObject.FLAG_13, new Class[]{e2b.class}, (Paint) null, (Drawable[]) null, o9cVar, i6));
            arrayList.add(new p9c(w0bVarArr[i4].h, TLObject.FLAG_14, new Class[]{e2b.class}, (Paint) null, (Drawable[]) null, o9cVar, i7));
            arrayList.add(new p9c(w0bVarArr[i4].h, 0, new Class[]{t13.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (o9c) null, l8c.ui));
            arrayList.add(new p9c(w0bVarArr[i4].h, TLObject.FLAG_13, new Class[]{t13.class}, (Paint) null, (Drawable[]) null, o9cVar, i6));
            arrayList.add(new p9c(w0bVarArr[i4].h, TLObject.FLAG_14, new Class[]{t13.class}, (Paint) null, (Drawable[]) null, o9cVar, i7));
            arrayList.add(new p9c(w0bVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (o9c) null, l8c.V6));
            arrayList.add(new p9c(w0bVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A6));
            arrayList.add(new p9c(w0bVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.s6));
            i4++;
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(z0b z0bVar, e eVar, long j, int i) {
        String p = j > 0 ? uwc.p(pq7.v1(eVar.getCurrentAccount()).a2(Long.valueOf(j))) : hh2.K(pq7.v1(eVar.getCurrentAccount()).N0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        yz6.v(sb, pq7.v1(eVar.getCurrentAccount()).S2, "/", p, "/a/");
        sb.append(i);
        z0bVar.X1(R.drawable.media_share, new sta((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 1), xo6.M0(2131744238, null), false, true);
    }

    public final boolean h0(int i) {
        if (i == 0) {
            return true;
        }
        if (((i == 8 || z0(i)) && TextUtils.isEmpty(getStoriesHashtag())) || i == 9 || i == 11 || i == 13) {
            return true;
        }
        return i == 14 && this.O != null;
    }

    public final boolean h1(MotionEvent motionEvent, boolean z) {
        w0b w0bVar;
        cza czaVar;
        int closestTab = getClosestTab();
        yza yzaVar = this.z0;
        int i = -1;
        int i3 = yzaVar.S.get(yzaVar.n + (z ? 1 : -1), -1);
        gza gzaVar = this.P;
        if (gzaVar != null) {
            if (z0(closestTab) || closestTab == 8) {
                y5d y5dVar = gzaVar.b;
                i = y5dVar.f0.get(y5dVar.J + (z ? 1 : -1), -1);
            } else if (z0(i3) || i3 == 8) {
                i = gzaVar.getCurrentAlbumId();
            }
            if (i == 0) {
                i3 = 8;
            } else if (i > 0) {
                i3 = z1(i).a;
            }
        }
        if (i3 >= 0) {
            if (this.e0 == null || q()) {
                this.f0 = W(0.0f);
                P1(0.0f);
            } else {
                setSearchItemVisibility(y0() ? 8 : 4);
                this.f0 = 0.0f;
            }
            if ((!this.M0 || getSelectedTab() != 11) && (!p() || !this.r1 || (getClosestTab() != 8 && !z0(getClosestTab())))) {
                w0b[] w0bVarArr = this.b0;
                w0b w0bVar2 = w0bVarArr[0];
                if (w0bVar2 != null && w0bVar2.y == 13 && (czaVar = this.N) != null) {
                    tt0 tt0Var = czaVar.n;
                    if (!z) {
                    }
                }
                w0b w0bVar3 = w0bVarArr[0];
                dza dzaVar = this.O;
                if (w0bVar3 != null && w0bVar3.y == 14 && dzaVar != null) {
                    tt0 tt0Var2 = dzaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (w0bVar = w0bVarArr[0]) == null || w0bVar.y != 13) && ((dzaVar == null || !dzaVar.h()) && (gzaVar == null || !gzaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    yzaVar.setEnabled(false);
                    w0b w0bVar4 = w0bVarArr[1];
                    w0bVar4.y = i3;
                    w0bVar4.setVisibility(0);
                    this.a1 = z;
                    D1(true);
                    if (z) {
                        w0bVarArr[1].setTranslationX(w0bVarArr[0].getMeasuredWidth());
                    } else {
                        w0bVarArr[1].setTranslationX(-w0bVarArr[0].getMeasuredWidth());
                    }
                    Z0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void i(z0b z0bVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = z0bVar.X1(R.drawable.msg_zoomin, new Runnable(this) { // from class: pya
            public final /* synthetic */ a2b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                a2b a2bVar = this.b;
                switch (b2) {
                    case 0:
                        a2bVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        a2bVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, xo6.M0(2131748286, null), false, false);
        final byte b2 = 1;
        viewArr[1] = z0bVar.X1(R.drawable.msg_zoomout, new Runnable(this) { // from class: pya
            public final /* synthetic */ a2b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                a2b a2bVar = this.b;
                switch (b22) {
                    case 0:
                        a2bVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        a2bVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, xo6.M0(2131748285, null), false, false);
        View view = viewArr[0];
        if (view != null) {
            view.setEnabled(s());
            viewArr[0].setAlpha(s() ? 1.0f : 0.5f);
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            view2.setEnabled(t());
            viewArr[1].setAlpha(t() ? 1.0f : 0.5f);
        }
    }

    public final boolean i0() {
        ArrayList arrayList;
        dza dzaVar = this.O;
        if (dzaVar != null && dzaVar.h()) {
            return dzaVar.g();
        }
        gza gzaVar = this.P;
        if (gzaVar == null || !gzaVar.f) {
            return false;
        }
        if (gzaVar.a()) {
            return true;
        }
        x1b reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.y1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void j(kza kzaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = kzaVar.getChildCount();
        View view = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = kzaVar.getChildAt(i3);
            if (childAt instanceof pt4) {
                view = childAt;
            }
        }
        if (view != null) {
            kzaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new c0b(this, kzaVar, sparseBooleanArray, (pt4) view, i));
    }

    public final void j0() {
        cn.r(this.D0);
        fo1 fo1Var = this.B0;
        if (fo1Var.getTag() == null) {
            return;
        }
        fo1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(fo1Var, (Property<fo1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(fo1Var, (Property<fo1, Float>) View.TRANSLATION_Y, (-cn.M(48.0f)) + this.F0));
        this.C0.setInterpolator(m93.g);
        this.C0.addListener(new a0b(this, (byte) 0));
        this.C0.start();
    }

    public final void j1(zo9 zo9Var) {
        if (zo9Var instanceof u1b) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (zo9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        j1b j1bVar = this.y;
        if (zo9Var == j1bVar) {
            j1bVar.r = null;
        }
    }

    @Override // yl3
    public final void k(cm3 cm3Var) {
        e eVar = this.k1;
        if (eVar == null || !eVar.getMessagesController().R1().J(cm3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        lwb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = cm3Var.getDialogId();
        cqb a = cqb.a((uo9) cm3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) ? cn.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    @Override // yl3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof cr5);
    }

    public final void l1(int i) {
        yza yzaVar;
        if (this.C1 || (yzaVar = this.z0) == null) {
            return;
        }
        this.R0 = true;
        yzaVar.h(null, i, yzaVar.T.get(i));
    }

    public final void m(boolean z) {
        yj9 yj9Var = this.j0;
        if (yj9Var == null || this.M1 == z) {
            return;
        }
        this.M1 = z;
        if (z || yj9Var.getAnimatedDrawable().e0 >= 20) {
            yj9Var.getAnimatedDrawable().L(this.M1 ? 50 : 100);
        } else {
            yj9Var.getAnimatedDrawable().L(0);
        }
        yj9Var.getAnimatedDrawable().start();
    }

    public final void m1(float f, int i) {
        yza yzaVar = this.z0;
        if (yzaVar != null) {
            yzaVar.j(f, z0(i) ? 8 : i);
        }
        gza gzaVar = this.P;
        if (gzaVar != null) {
            y5d y5dVar = gzaVar.b;
            if (z0(i)) {
                y5dVar.h(f, y1(i));
            } else if (i == 8) {
                y5dVar.h(f, 0);
            }
        }
    }

    public final void n() {
        int i = this.S1;
        int i3 = this.e2;
        q1((cn.M(6.666f) + i) - m2, this.G0);
        int i4 = i + i3;
        q1(i4, this.z0);
        q1(i4, this.s0);
        q1(cn.M(52.0f) + i + i3, this.B0);
        q1(cn.M(4.0f) + i + i3, this.A0);
        q1(cn.M(48.0f) + i + i3, this.P);
        if (this.a2 != i3) {
            this.a2 = i3;
            Runnable runnable = this.Z1;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public boolean n0() {
        return false;
    }

    public final void n1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i >= w0bVarArr.length) {
                if (this.d == 0) {
                    o0b o0bVar = this.Q;
                    o0bVar.d = chatFull;
                    o0bVar.e = arrayList;
                }
                S1(true);
                for (int i3 = 0; i3 < w0bVarArr.length; i3++) {
                    w0b w0bVar = w0bVarArr[i3];
                    if (w0bVar.y == 7 && w0bVar.h.getAdapter() != null) {
                        cn.t2(w0bVarArr[i3].h);
                    }
                }
                return;
            }
            w0b w0bVar2 = w0bVarArr[i];
            if (w0bVar2.y == 7 && w0bVar2.h.getAdapter() != null && w0bVarArr[i].h.getAdapter().b() != 0 && this.k1.getMessagesController().R1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean o0() {
        TLRPC.User a2;
        long j = this.c1;
        return j > 0 && (a2 = pq7.v1(this.k1.getCurrentAccount()).a2(Long.valueOf(j))) != null && a2.bot;
    }

    public final void o1(int i, int i3, int i4, int i5) {
        byte b = 1;
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        n();
        dza dzaVar = this.O;
        if (dzaVar != null) {
            if (dzaVar.Q != i3 || dzaVar.R != i4) {
                dzaVar.Q = i3;
                dzaVar.R = i4;
                dzaVar.setClipChildren(i3 == 0 && i4 == 0);
                dzaVar.h.setClipChildren(i3 == 0 && i4 == 0);
                dzaVar.q();
            }
            J1();
        }
        for (w0b w0bVar : this.b0) {
            if (w0bVar != null) {
                w0bVar.setClipChildren(false);
                M1(w0bVar);
                setPageOverscan(w0bVar.h);
                int paddingTop = w0bVar.h.getPaddingTop();
                kza kzaVar = w0bVar.h;
                int paddingLeft = kzaVar.getPaddingLeft();
                kza kzaVar2 = w0bVar.h;
                int U = U(w0bVar.y);
                kzaVar2.k3 = U;
                int paddingRight = w0bVar.h.getPaddingRight();
                kza kzaVar3 = w0bVar.h;
                int T = T(y0());
                kzaVar3.l3 = T;
                kzaVar.setPadding(paddingLeft, U, paddingRight, T);
                int paddingTop2 = paddingTop - w0bVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    cn.K(w0bVar.h, new kya(w0bVar, paddingTop2, b));
                }
                w0bVar.r.setPadding(0, i, 0, i5);
                i0b i0bVar = this.M;
                if (i0bVar != null && i0bVar.getParent() == w0bVar) {
                    q1(cn.M(56.0f) + i, i0bVar);
                }
                cza czaVar = this.N;
                if (czaVar != null && czaVar.getParent() == w0bVar) {
                    q1(i, czaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i >= w0bVarArr.length) {
                return;
            }
            kza kzaVar = w0bVarArr[i].h;
            if (kzaVar != null) {
                kzaVar.getViewTreeObserver().addOnPreDrawListener(new d0b(this, i, b));
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return D() || this.z0.L || onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        a2b a2bVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        q0b q0bVar = this.s1;
        int i6 = 0;
        int height = q0bVar.d() != null ? q0bVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i3);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt == null || childAt.getVisibility() == 8) {
                a2bVar = this;
                i4 = i;
            } else if (childAt instanceof w0b) {
                a2bVar = this;
                i4 = i;
                a2bVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                kza kzaVar = ((w0b) childAt).h;
                kzaVar.setPadding(kzaVar.getPaddingLeft(), kzaVar.i3, kzaVar.getPaddingRight(), kzaVar.j3);
            } else {
                a2bVar = this;
                i4 = i;
                i5 = i3;
                a2bVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                i6++;
                this = a2bVar;
                i = i4;
                i3 = i5;
            }
            i5 = i3;
            i6++;
            this = a2bVar;
            i = i4;
            i3 = i5;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.C1) {
            e eVar = this.k1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).i() && !D() && !s0()) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.q1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.q1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    ws5 ws5Var = this.t1;
                    if (ws5Var != null) {
                        ws5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.m1 && !this.n1) {
                    if (motionEvent.getY() >= cn.M(90.0f) + this.S1) {
                        this.l1 = motionEvent.getPointerId(0);
                        this.n1 = true;
                        this.o1 = (int) motionEvent.getX();
                        this.p1 = (int) motionEvent.getY();
                        this.q1.clear();
                        return this.m1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.l1) {
                    int x = (int) (motionEvent.getX() - this.o1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.p1);
                    boolean z = this.m1;
                    w0b[] w0bVarArr = this.b0;
                    if (z && (!this.a1 ? x < 0 : x > 0)) {
                        if (!h1(motionEvent, x < 0)) {
                            this.n1 = true;
                            this.m1 = false;
                            w0bVarArr[0].setTranslationX(0.0f);
                            w0bVarArr[1].setTranslationX(this.a1 ? w0bVarArr[0].getMeasuredWidth() : -w0bVarArr[0].getMeasuredWidth());
                            m1(0.0f, w0bVarArr[1].y);
                            Z0(getTabProgress());
                        }
                    }
                    if (this.n1 && !this.m1) {
                        if (Math.abs(x) >= cn.d1(true, 0.3f) && Math.abs(x) > abs) {
                            h1(motionEvent, x < 0);
                        }
                    } else if (this.m1) {
                        w0bVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            w0bVarArr[1].setTranslationX(w0bVarArr[0].getMeasuredWidth() + x);
                        } else {
                            w0bVarArr[1].setTranslationX(x - w0bVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / w0bVarArr[0].getMeasuredWidth();
                        if (q()) {
                            this.f0 = W(abs2);
                            P1(abs2);
                            float V = V(abs2);
                            this.g0 = V;
                            this.i0.setVisibility((V == 0.0f || !q() || n0()) ? 4 : 0);
                        } else {
                            this.f0 = 0.0f;
                        }
                        L1(false);
                        m1(abs2, w0bVarArr[1].y);
                        Z0(getTabProgress());
                        Y0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.l1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    x1(motionEvent);
                }
                return this.m1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean o0 = o0();
        long j = this.c1;
        e eVar = this.k1;
        if (o0) {
            TLRPC.User a2 = pq7.v1(eVar.getCurrentAccount()).a2(Long.valueOf(j));
            return a2 != null && a2.bot && a2.bot_can_edit;
        }
        if (y0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().R1().g(j);
    }

    public final boolean p0() {
        e eVar;
        if (this.W0 == null || (eVar = this.k1) == null) {
            return false;
        }
        return hh2.V(eVar.getMessagesController().N0(Long.valueOf(this.W0.id)));
    }

    public final void p1(int i, boolean z) {
        this.r0.a(i, z);
        v4b v4bVar = this.f;
        if (v4bVar != null) {
            v4bVar.Y(i, z);
        }
    }

    public boolean q() {
        return !(this instanceof cr5);
    }

    public final boolean q0() {
        if (u0()) {
            return true;
        }
        int closestTab = getClosestTab();
        if (p() && this.r1) {
            return closestTab == 8 || closestTab == 13 || z0(closestTab);
        }
        return false;
    }

    public void r1(boolean z) {
        if (this.r1 != z) {
            this.r1 = z;
            W0();
            byte b = 1;
            v4b v4bVar = this.f;
            if (v4bVar != null) {
                if (z) {
                    R1();
                    v4bVar.f0();
                } else {
                    v4bVar.L();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.E1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.s0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.E1 = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.E1.setDuration(180L);
            this.E1.addListener(new kua(b, this, z));
            this.E1.start();
            if (z) {
                R1();
            }
        }
    }

    public final boolean s() {
        w0b w0bVar;
        w0b[] w0bVarArr = this.b0;
        if (w0bVarArr != null && (w0bVar = w0bVarArr[0]) != null) {
            boolean m0 = m0(w0bVar.y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean s0() {
        w0b[] w0bVarArr = this.b0;
        if (w0bVarArr == null) {
            return false;
        }
        for (w0b w0bVar : w0bVarArr) {
            if (w0bVar != null && w0bVar.e()) {
                return true;
            }
        }
        return false;
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        TLRPC.ChatFull chatFull2 = this.W0;
        boolean z = chatFull2 != null && chatFull2.stories_pinned_available;
        this.W0 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.V0 == 0) {
                this.V0 = -j;
                int i = 0;
                while (true) {
                    p1b[] p1bVarArr = this.i1;
                    if (i >= p1bVarArr.length) {
                        break;
                    }
                    if (p1bVarArr[i].b[1].size() == 0) {
                        p1b p1bVar = p1bVarArr[i];
                        p1bVar.j[1] = this.W0.migrated_from_max_id;
                        p1bVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.W0;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        yza yzaVar = this.z0;
        if (yzaVar != null) {
            yzaVar.setInitialTabId(n0() ? 9 : 8);
        }
        S1(true);
        D1(false);
    }

    public void setCommonGroupsCount(int i) {
        if (this.d == 0) {
            this.O0[6] = i;
        }
        S1(true);
        z();
    }

    public void setForwardRestrictedHint(ws5 ws5Var) {
        this.t1 = ws5Var;
    }

    public void setMergeDialogId(long j) {
        this.V0 = j;
    }

    public void setNewMediaCounts(int[] iArr) {
        int[] iArr2;
        int i = 0;
        while (true) {
            iArr2 = this.O0;
            if (i > 6 || iArr2[i] >= 0) {
                break;
            } else {
                i++;
            }
        }
        System.arraycopy(iArr, 0, iArr2, 0, 6);
        S1(true);
        z();
        if (this.Q0 != -1) {
            int[] iArr3 = this.j1.a;
            if (iArr3[0] >= 0 && iArr3[1] >= 0) {
                yza yzaVar = this.z0;
                int currentTabId = yzaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && p0() && currentTabId != yzaVar.getFirstTabId()) {
                    int firstTabId = yzaVar.getFirstTabId();
                    yzaVar.setInitialTabId(firstTabId);
                    this.b0[0].y = firstTabId;
                    D1(false);
                }
                this.Q0 = -1;
            }
        }
        if (iArr2[0] >= 0) {
            M0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.Z1 = runnable;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i3, int i4, int i5) {
        this.B1 = i3;
        int i6 = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i6 >= w0bVarArr.length) {
                break;
            }
            w0bVarArr[i6].setTranslationY(this.B1);
            i6++;
        }
        jq3 jq3Var = this.G0;
        if (jq3Var == null) {
            vza vzaVar = this.I0;
            if (vzaVar != null) {
                vzaVar.setTranslationY(cn.M(48.0f) + i3);
            }
        } else if (jq3Var != null) {
            jq3Var.setTranslationY(this.B1);
        }
        this.F0 = i3;
        fo1 fo1Var = this.B0;
        fo1Var.setTranslationY((fo1Var.getTag() == null ? -cn.M(48.0f) : 0) + this.F0);
    }

    public void setPagesGlassEngine(ka5 ka5Var) {
        this.W1 = ka5Var;
        dza dzaVar = this.O;
        if (dzaVar != null) {
            dzaVar.setGlassEngine(ka5Var);
        }
        for (w0b w0bVar : this.b0) {
            if (w0bVar != null) {
                w0bVar.h.setCaptureSectionsDecoratorAllowed(true);
                ka5Var.b(w0bVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            w0b[] w0bVarArr = this.b0;
            if (w0bVarArr != null) {
                for (w0b w0bVar : w0bVarArr) {
                    if (w0bVar != null) {
                        kza kzaVar = w0bVar.h;
                        int paddingLeft = kzaVar.getPaddingLeft();
                        kza kzaVar2 = w0bVar.h;
                        int i3 = kzaVar2.i3;
                        int paddingRight = kzaVar2.getPaddingRight();
                        kza kzaVar3 = w0bVar.h;
                        int T = T(y0());
                        kzaVar3.l3 = T;
                        kzaVar.setPadding(paddingLeft, i3, paddingRight, T);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.V1 != i) {
            this.V1 = i;
            invalidate();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setPinnedToTop(boolean z) {
        if (this.a == z) {
            return;
        }
        w();
        this.a = z;
        int i = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i >= w0bVarArr.length) {
                return;
            }
            H1(w0bVarArr[i], true);
            i++;
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        TLRPC.UserFull userFull2 = this.X0;
        boolean z = userFull2 != null && userFull2.stories_pinned_available;
        this.X0 = userFull;
        S1(true);
        if (userFull == null || z == userFull.stories_pinned_available) {
            return;
        }
        l1(8);
    }

    public void setVisibleHeight(int i) {
        int M;
        this.D1 = i;
        int i3 = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i3 >= w0bVarArr.length) {
                break;
            }
            uza uzaVar = w0bVarArr[i3].r;
            int measuredHeight = getMeasuredHeight();
            w0b w0bVar = w0bVarArr[i3];
            uza uzaVar2 = w0bVar.r;
            int i4 = w0bVar.y;
            boolean z = i4 == 8 || z0(i4);
            int M2 = cn.M(12.0f) + cn.M(48.0f) + this.S1 + (z ? cn.M(42.0f) : 0);
            if (uzaVar2.a.getMeasuredHeight() > 0) {
                M = uzaVar2.a.getMeasuredHeight();
            } else {
                M = cn.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, cn.M(30.0f) + (((M2 << 1) + M) - (uzaVar2.getPaddingTop() - uzaVar2.getPaddingBottom()))))) / 2.0f;
            uzaVar.setTranslationY(f);
            w0bVarArr[i3].n.setTranslationY(-f);
            i3++;
        }
        cza czaVar = this.N;
        if (czaVar != null) {
            czaVar.setVisibleHeight(i);
        }
        dza dzaVar = this.O;
        if (dzaVar != null) {
            dzaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        w0b w0bVar;
        w0b[] w0bVarArr = this.b0;
        if (w0bVarArr != null && (w0bVar = w0bVarArr[0]) != null && (!this.d1 || !m0(w0bVar.y))) {
            boolean m0 = m0(w0bVarArr[0].y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[0];
        return (w0bVar == null || w0bVar.h.getFastScroll() == null || !w0bVarArr[0].h.getFastScroll().n) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t1(int i, boolean z) {
        int i3;
        w0b Q;
        a1b a1bVar;
        if (z && getY() != 0.0f && this.c) {
            return;
        }
        if (z && m0(i) && X(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.c1);
        bundle.putLong("topic_id", this.d);
        p1b[] p1bVarArr = this.i1;
        if (z && (Q = Q(0)) != null) {
            ArrayList arrayList = p1bVarArr[0].e;
            int K0 = Q.s.K0();
            if (K0 >= 0) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        a1bVar = null;
                        break;
                    } else {
                        if (K0 <= ((a1b) arrayList.get(i4)).b) {
                            a1bVar = (a1b) arrayList.get(i4);
                            break;
                        }
                        i4++;
                    }
                }
                if (a1bVar == null) {
                    a1bVar = (a1b) y50.g(1, arrayList);
                }
                if (a1bVar != null) {
                    i3 = a1bVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    ob1 ob1Var = new ob1(p1bVarArr[0].q, i3, bundle);
                    ob1Var.Q = new r39((Object) this, (byte) 13);
                    this.k1.presentFragment(ob1Var);
                }
            }
        }
        i3 = 0;
        if (i != 9) {
        }
        ob1 ob1Var2 = new ob1(p1bVarArr[0].q, i3, bundle);
        ob1Var2.Q = new r39((Object) this, (byte) 13);
        this.k1.presentFragment(ob1Var2);
    }

    public final boolean u0() {
        dza dzaVar = this.O;
        if (dzaVar != null && dzaVar.h()) {
            return true;
        }
        gza gzaVar = this.P;
        return gzaVar != null && gzaVar.f;
    }

    public final void u1(int i) {
        int y1 = y1(getClosestTab());
        gza gzaVar = this.P;
        if (y1 != i) {
            if (gzaVar != null) {
                gzaVar.b.f(i, gzaVar.d.i(i));
                return;
            }
            return;
        }
        gzaVar.setReorderingAlbums(true);
        z1b z1 = z1(i);
        y1b y1bVar = z1.c;
        w0b Q = Q(z1.a);
        if (Q == null) {
            return;
        }
        kza kzaVar = Q.h;
        for (int i3 = 0; i3 < kzaVar.getChildCount(); i3++) {
            View childAt = kzaVar.getChildAt(i3);
            if (childAt instanceof d2b) {
                ((d2b) childAt).l(true, true);
            }
        }
        if (y1bVar != null) {
            if (!y1bVar.y) {
                y1bVar.y = true;
            }
            this.y1 = y1bVar.P();
        }
        L1(true);
    }

    @Override // e8c
    public final void updateColors() {
        try {
            this.v1.a(d0(l8c.X5));
            ag0 ag0Var = this.u0;
            if (ag0Var != null) {
                ag0Var.a(d0(l8c.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(d0(l8c.s8));
            }
            F1();
            invalidate();
            for (w0b w0bVar : this.b0) {
                if (w0bVar != null && w0bVar.P) {
                    w0bVar.invalidate();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final boolean v0(int i) {
        return i == 7 ? this.s1.e0() : (w0() || i == 0 || m0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    public final void v1() {
        int i = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i >= w0bVarArr.length) {
                return;
            }
            int childCount = w0bVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = w0bVarArr[i].h.getChildAt(i3);
                if (childAt instanceof t13) {
                    ImageReceiver photoImage = ((t13) childAt).getPhotoImage();
                    if (i == 0) {
                        photoImage.x0 = true;
                        photoImage.v0(false);
                    } else {
                        photoImage.x0 = false;
                        photoImage.w0();
                    }
                }
            }
            i++;
        }
    }

    public final void w() {
        gi5 gi5Var;
        View[] viewPages;
        cza czaVar = this.N;
        if (czaVar != null && (viewPages = czaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof du0) {
                    ((du0) view).h.c();
                }
            }
        }
        w0b[] w0bVarArr = this.b0;
        if (w0bVarArr != null) {
            for (w0b w0bVar : w0bVarArr) {
                if (w0bVar != null && (gi5Var = w0bVar.O) != null) {
                    gi5Var.c();
                }
            }
        }
    }

    public boolean w0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void w1(boolean z) {
        z1b z1 = z1(y1(getClosestTab()));
        y1b y1bVar = z1.c;
        if (y1bVar != null && y1bVar.s != null) {
            ArrayList P = y1bVar.P();
            ArrayList arrayList = this.y1;
            boolean z2 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.y1 == null || z2) {
                    y1bVar.s.C(P, true);
                }
            } else if (z2) {
                y1bVar.s.C(this.y1, false);
                y1bVar.f();
            }
        }
        this.y1 = null;
        gza gzaVar = this.P;
        if (z) {
            gzaVar.setReorderingAlbums(false);
        } else {
            gzaVar.d(false, false);
        }
        w0b Q = Q(z1.a);
        if (Q != null) {
            kza kzaVar = Q.h;
            for (int i = 0; i < kzaVar.getChildCount(); i++) {
                View childAt = kzaVar.getChildAt(i);
                if (childAt instanceof d2b) {
                    ((d2b) childAt).l(false, true);
                }
            }
        }
        if (y1bVar == null || !y1bVar.y) {
            return;
        }
        y1bVar.y = false;
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        cza czaVar;
        i0b i0bVar;
        dza dzaVar;
        w0b[] w0bVarArr = this.b0;
        int length = w0bVarArr.length;
        for (int i = 0; i < length; i++) {
            w0b w0bVar = w0bVarArr[i];
            if (w0bVar != null && w0bVar.getVisibility() == 0) {
                if (w0bVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (c6d.c(w0bVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        w0bVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (w0bVar.y == 14 && (dzaVar = this.O) != null && dzaVar.getParent() == w0bVar) {
                    for (View view : dzaVar.h.getViewPages()) {
                        if ((view instanceof ob9) && view.getVisibility() == 0) {
                            za zaVar = ((ob9) view).f;
                            vn0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    uo9 currentListView = (w0bVar.y == 12 && (i0bVar = this.M) != null && i0bVar.getParent() == w0bVar) ? i0bVar.a.E0 : (w0bVar.y == 13 && (czaVar = this.N) != null && czaVar.getParent() == w0bVar) ? czaVar.getCurrentListView() : w0bVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        vn0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public boolean x0() {
        return false;
    }

    public final void x1(MotionEvent motionEvent) {
        float f;
        float f2;
        float measuredWidth;
        VelocityTracker velocityTracker = this.q1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.J0);
            byte b = 1;
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.q1.getXVelocity();
                f2 = this.q1.getYVelocity();
                if (!this.m1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    h1(motionEvent, f < 0.0f);
                }
            }
            if (this.m1) {
                w0b[] w0bVarArr = this.b0;
                float x = w0bVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                this.b1 = Math.abs(x) < ((float) w0bVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new mia(this, (byte) 10));
                boolean z = this.b1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(w0bVarArr[0], (Property<w0b, Float>) property, 0.0f), ObjectAnimator.ofFloat(w0bVarArr[1], (Property<w0b, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(w0bVarArr[0], (Property<w0b, Float>) property, 0.0f), ObjectAnimator.ofFloat(w0bVarArr[1], (Property<w0b, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = w0bVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(w0bVarArr[0], (Property<w0b, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(w0bVarArr[1], (Property<w0b, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(w0bVarArr[0], (Property<w0b, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(w0bVarArr[1], (Property<w0b, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.Y0.setInterpolator(j2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (cn.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.Y0.setDuration(Math.max(j38.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.Y0.addListener(new a0b(this, b));
                this.Y0.start();
                this.Z0 = true;
                this.m1 = false;
                Y0();
            } else {
                this.n1 = false;
                setHeaderEnabled(true);
                this.z0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.q1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.q1 = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y() {
        a2b a2bVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        w0b Q = Q(0);
        if (Q != null && Q.getMeasuredHeight() > 0 && Q.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(Q.getMeasuredWidth(), Q.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                tk4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.x1 = true;
                Q.h.draw(new Canvas(bitmap2));
                View view = new View(Q.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                Q.addView(view);
                a2bVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new f42(a2bVar, view, Q, bitmap2, (byte) 5)).start();
                Q.h.setAlpha(0.0f);
                Q.h.animate().alpha(1.0f).setUpdateListener(new mia(Q, (byte) 11)).setDuration(200L).start();
                s1b s1bVar = a2bVar.j1;
                int[] iArr = s1bVar.c;
                arrayList = s1bVar.n[0].a;
                p1b[] p1bVarArr = a2bVar.i1;
                p1b p1bVar = p1bVarArr[0];
                int[] iArr2 = p1bVar.f;
                iArr2[1] = 0;
                b = p1bVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                p1bVar.h = false;
                long j = a2bVar.c1;
                a2bVar.B0(0, !km3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                a2bVar.M0(false);
                a2bVar.s1.c0();
                boolean B = km3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    fi7 fi7Var = (fi7) arrayList.get(i);
                    p1b p1bVar2 = p1bVarArr[0];
                    byte b2 = p1bVar2.q;
                    if (b2 == 0) {
                        p1bVar2.a(fi7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (fi7.d4(fi7Var.k)) {
                            p1bVarArr[0].a(fi7Var, 0, false, B);
                        }
                    } else if (!fi7.d4(fi7Var.k)) {
                        p1bVarArr[0].a(fi7Var, 0, false, B);
                    }
                }
            }
        }
        a2bVar = this;
        s1b s1bVar2 = a2bVar.j1;
        int[] iArr3 = s1bVar2.c;
        arrayList = s1bVar2.n[0].a;
        p1b[] p1bVarArr2 = a2bVar.i1;
        p1b p1bVar3 = p1bVarArr2[0];
        int[] iArr22 = p1bVar3.f;
        iArr22[1] = 0;
        b = p1bVar3.q;
        if (b != 0) {
        }
        p1bVar3.h = false;
        long j3 = a2bVar.c1;
        a2bVar.B0(0, !km3.B(j3) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        a2bVar.M0(false);
        a2bVar.s1.c0();
        boolean B2 = km3.B(j3);
        while (i < arrayList.size()) {
        }
    }

    public boolean y0() {
        return false;
    }

    public final int y1(int i) {
        z1b A1 = A1(i);
        if (A1 == null) {
            return -1;
        }
        return A1.b;
    }

    public final void z() {
        yza yzaVar = this.z0;
        if (yzaVar.e(yzaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = yzaVar.getFirstTabId();
        yzaVar.setInitialTabId(firstTabId);
        this.b0[0].y = firstTabId;
        D1(false);
        int[] iArr = this.j1.a;
        this.Q0 = (iArr[0] < 0 || iArr[1] < 0) ? yzaVar.getCurrentTabId() : -1;
    }

    public final z1b z1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        z1b z1bVar = (z1b) hashMap.get(valueOf);
        if (z1bVar != null) {
            return z1bVar;
        }
        z1b z1bVar2 = new z1b(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), z1bVar2);
        this.c2.put(Integer.valueOf(z1bVar2.a), Integer.valueOf(i));
        return z1bVar2;
    }

    public void Q0() {
    }

    public void W0() {
    }

    @Override // yl3
    public final void r() {
    }

    public void P0(SparseArray sparseArray) {
    }

    public void X0(boolean z) {
    }

    public int i1(int i) {
        return i;
    }

    @Override // yl3
    public final void o(cm3 cm3Var) {
    }

    @Override // yl3
    public final void u(cm3 cm3Var) {
    }

    @Override // yl3
    public final void v(cm3 cm3Var) {
    }
}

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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class kua extends FrameLayout implements h0c, tw7, ei3, vh9 {
    public static final int[] f2 = {0, 1, 2, 4};
    public static final si3 g2 = new si3((byte) 3);
    public static final int[] h2 = {2, 3, 4, 5, 6, 9};
    public static final int i2 = bm.M(7.0f);
    public static final int j2 = bm.M(7.0f) + bm.M(14.0f);
    public final qqa A0;
    public int A1;
    public final ArrayList B0;
    public AnimatorSet B1;
    public float C0;
    public final SparseArray C1;
    public final rm3 D0;
    public long D1;
    public final bta E;
    public final FrameLayout E0;
    public boolean E1;
    public final zsa F;
    public final esa F0;
    public int F1;
    public final xsa G;
    public final int G0;
    public final osa G1;
    public final vta H;
    public final Paint H0;
    public rhb H1;
    public final wta I;
    public boolean I0;
    public float I1;
    public final rsa J;
    public boolean J0;
    public boolean J1;
    public final lra K;
    public vf9 K0;
    public SpannableStringBuilder K1;
    public final mra L;
    public final int[] L0;
    public int L1;
    public final pra M;
    public int M0;
    public sm0 M1;
    public final ysa N;
    public int N0;
    public vm0 N1;
    public final m16 O;
    public boolean O0;
    public boolean O1;
    public final tsa P;
    public final SparseArray[] P0;
    public int P1;
    public final vsa Q;
    public int Q0;
    public int Q1;
    public final hta R;
    public boolean R0;
    public int R1;
    public final hta S;
    public long S0;
    public int S1;
    public final hta T;
    public TLRPC.ChatFull T0;
    public x45 T1;
    public final eta U;
    public TLRPC.UserFull U0;
    public float U1;
    public final gta[] V;
    public AnimatorSet V0;
    public final RectF V1;
    public final t7 W;
    public boolean W0;
    public Runnable W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final HashMap Y1;
    public final long Z0;
    public final HashMap Z1;
    public boolean a;
    public final t7 a0;
    public boolean a1;
    public int a2;
    public final po4 b;
    public final t7 b0;
    public boolean b1;
    public int b2;
    public final boolean c;
    public float c0;
    public final int[] c1;
    public boolean c2;
    public final long d;
    public float d0;
    public final wra d1;
    public int d2;
    public final a e;
    public final TextView e0;
    public float e1;
    public int e2;
    public final dxa f;
    public final ImageView f0;
    public final zta[] f1;
    public final fd9 g0;
    public final cua g1;
    public final kxa h;
    public final t7 h0;
    public final e h1;
    public final t7 i0;
    public int i1;
    public final t7 j0;
    public boolean j1;
    public final t7 k0;
    public boolean k1;
    public byte l0;
    public int l1;
    public final Drawable m0;
    public int m1;
    public final eua n;
    public boolean n0;
    public VelocityTracker n1;
    public final NumberTextView o0;
    public boolean o1;
    public final LinearLayout p0;
    public final ata p1;
    public final ImageView q0;
    public in5 q1;
    public final yta r;
    public final pe0 r0;
    public final k0c r1;
    public final xta s;
    public final ArrayList s0;
    public final u55 s1;
    public final ArrayList t0;
    public final xcd t1;
    public final ArrayList u0;
    public boolean u1;
    public final ArrayList v0;
    public ArrayList v1;
    public final xta w;
    public final hsa w0;
    public b29 w1;
    public final xta x;
    public final fsa x0;
    public final gxa x1;
    public final tta y;
    public final im1 y0;
    public int y1;
    public AnimatorSet z0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x027b, code lost:
    
        r1.M0 = r0;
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
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, android.view.ViewGroup, java.lang.Object, kua, tw7] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kua] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewGroup, kua] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, android.view.ViewGroup, jn, rm3] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.view.View, fsa, k7a] */
    /* JADX WARN: Type inference failed for: r4v23, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r55v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v37, types: [ih9] */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [sm0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kua(Context context, long j, cua cuaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i3, int i4, e eVar, ata ataVar, int i5, k0c k0cVar, sm0 sm0Var) {
        super(context);
        int[] iArr;
        TLRPC.ProfileTab profileTab;
        int i6;
        zta[] ztaVarArr;
        int i7;
        fsa fsaVar;
        int i8;
        vta vtaVar;
        float f;
        float f3;
        kxa kxaVar;
        t7 t7Var;
        boolean o0;
        dxa dxaVar;
        boolean z;
        ?? r8;
        int i9;
        int i10;
        ?? r14;
        gta[] gtaVarArr;
        pra praVar;
        ?? r142;
        ?? r1;
        pra praVar2;
        boolean z2;
        int i11;
        int i12;
        gta gtaVar;
        rra rraVar;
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
        k0c k0cVar2 = k0cVar;
        r12.V = new gta[2];
        r12.s0 = new ArrayList(10);
        r12.t0 = new ArrayList(10);
        r12.u0 = new ArrayList(10);
        r12.v0 = new ArrayList(10);
        r12.A0 = new qqa(r12, (byte) 15);
        r12.B0 = new ArrayList();
        r12.H0 = new Paint();
        r12.N0 = -1;
        r12.P0 = new SparseArray[]{new SparseArray(), new SparseArray()};
        r12.a1 = false;
        r12.b1 = false;
        r12.c1 = new int[]{3, 3};
        r12.d1 = new wra(r12);
        r12.e1 = -5.0f;
        r12.f1 = new zta[9];
        r12.C1 = new SparseArray();
        r12.F1 = -1;
        r12.G1 = new osa(r12);
        r12.I1 = 0.0f;
        r12.S1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        r12.V1 = new RectF();
        r12.X1 = -1;
        r12.Y1 = new HashMap();
        r12.Z1 = new HashMap();
        r12.c2 = true;
        u55 u55Var = new u55();
        r12.s1 = u55Var;
        u55Var.a(r12.d0(p0c.X5));
        sm0 sm0Var2 = sm0Var == null ? new sm0(u55Var, u55Var, u55Var) : sm0Var;
        r12.c = i5;
        r12.r1 = k0cVar2;
        po4 po4Var = new po4(context2, k0cVar2);
        r12.b = po4Var;
        po4Var.setIsSingleCell(true);
        TLRPC.User Z1 = eVar.getMessagesController().Z1(Long.valueOf(j3));
        r12.g1 = cuaVar;
        r12.p1 = ataVar;
        int[] iArr3 = cuaVar.c;
        long j4 = cuaVar.s;
        r12.d = j4;
        int[] iArr4 = {iArr3[0], iArr3[1], iArr3[2], iArr3[3], iArr3[4], iArr3[5], j4 == 0 ? i : 0, iArr3[7], iArr3[8]};
        r12.L0 = iArr4;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            if (chatFull2 == null) {
                iArr = iArr4;
                profileTab = null;
                sm0 sm0Var3 = sm0Var2;
                if (i3 != 14 || i3 == 10 || i3 == 11 || i3 == 6) {
                    r12.M0 = i3;
                } else if (Z1 != null && Z1.bot && Z1.bot_has_main_app && Z1.bot_can_edit) {
                    r12.M0 = 13;
                } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                    r12.M0 = 8;
                } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || r12.y0()))) {
                    r12.M0 = 8;
                } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
                    if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                        int i19 = iArr[1];
                        i13 = -1;
                        if (i19 == -1 || i19 > 0) {
                            r12.M0 = 1;
                        }
                    } else {
                        i13 = -1;
                    }
                    if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i18 = iArr[5]) == i13 || i18 > 0)) {
                        r12.M0 = 5;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i17 = iArr[3]) == i13 || i17 > 0)) {
                        r12.M0 = 3;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i16 = iArr[4]) == i13 || i16 > 0)) {
                        r12.M0 = 4;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i15 = iArr[2]) == i13 || i15 > 0)) {
                        r12.M0 = 2;
                    } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || r12.y0())) {
                        r12.M0 = r12.getInitialTab();
                    } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                        int i20 = -1;
                        if (i3 == -1 || j4 != 0) {
                            int i21 = 0;
                            while (true) {
                                int[] iArr5 = r12.L0;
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
                            r12.M0 = i3;
                        }
                    } else {
                        if (bf2.V(eVar.getMessagesController().M0(Long.valueOf(-j3)))) {
                            int[] iArr6 = r12.L0;
                            if (iArr6[0] != 0) {
                                i14 = 0;
                            } else if (r12.g1.f) {
                                i14 = 12;
                            } else {
                                c = 1;
                                if (iArr6[1] != 0) {
                                    i14 = 1;
                                    r12.M0 = i14;
                                    iArr2 = cuaVar.a;
                                    if (iArr2[0] >= 0 && iArr2[c] >= 0) {
                                        i14 = -1;
                                    }
                                    r12.N0 = i14;
                                }
                            }
                            c = 1;
                            r12.M0 = i14;
                            iArr2 = cuaVar.a;
                            if (iArr2[0] >= 0) {
                                i14 = -1;
                            }
                            r12.N0 = i14;
                        } else {
                            c = 1;
                        }
                        i14 = 14;
                        r12.M0 = i14;
                        iArr2 = cuaVar.a;
                        if (iArr2[0] >= 0) {
                        }
                        r12.N0 = i14;
                    }
                } else {
                    r12.M0 = 14;
                }
                r12.Z0(i3);
                r12.T0 = chatFull2;
                r12.U0 = userFull;
                if (chatFull2 != null) {
                    r12.S0 = -chatFull2.migrated_from_chat_id;
                }
                r12.Z0 = j3;
                i6 = 0;
                while (true) {
                    ztaVarArr = r12.f1;
                    if (i6 < ztaVarArr.length) {
                        break;
                    }
                    ztaVarArr[i6] = new zta();
                    r12.f1[i6].j[0] = qi3.B(r12.Z0) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
                    r12.f1[i6].j[1] = Integer.MAX_VALUE;
                    r12.L(i6);
                    if (r12.S0 != 0 && r12.T0 != null && r12.f1[i6].b[1].size() == 0) {
                        zta ztaVar = r12.f1[i6];
                        ztaVar.j[1] = r12.T0.migrated_from_max_id;
                        ztaVar.i[1] = false;
                    }
                    i6++;
                }
                r12.h1 = eVar;
                r12.e = eVar.getActionBar();
                r12.f = eVar.getSimpleActionBar();
                int[] iArr7 = r12.c1;
                int f1 = r12.f1() > 0 ? hqa.q1 : r12.f1();
                iArr7[0] = f1 > 6 ? Math.max(1, f1) : f1 == 7 ? 6 : 9;
                int[] iArr8 = r12.c1;
                int f12 = r12.f1() > 0 ? hqa.r1 : r12.f1();
                iArr8[1] = f12 > 6 ? Math.max(1, f12) : f12 == 7 ? 6 : 9;
                xw7 notificationCenter = eVar.getNotificationCenter();
                notificationCenter.getClass();
                xcd xcdVar = new xcd(notificationCenter, (tw7) r12);
                xcdVar.b(xw7.X);
                xcdVar.b(xw7.v);
                xcdVar.b(1);
                xcdVar.b(xw7.J);
                xcdVar.b(xw7.h2);
                xcdVar.b(xw7.i2);
                xcdVar.b(xw7.j2);
                xcdVar.b(xw7.F5);
                xcdVar.b(xw7.D5);
                xcdVar.b(xw7.l3);
                xcdVar.b(xw7.m3);
                xcdVar.b(xw7.r);
                xcdVar.b(xw7.M3);
                xcdVar.b(xw7.d4);
                xcdVar.b(xw7.h1);
                r12.t1 = xcdVar;
                for (i7 = 0; i7 < 10; i7++) {
                    if (i3 == 4) {
                        gsa gsaVar = new gsa(r12, context2, k0cVar2);
                        gsaVar.U.b();
                        r12.u0.add(gsaVar);
                    }
                }
                r12.G0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
                r12.J0 = false;
                r12.K0 = null;
                fsaVar = r12.x0;
                if (fsaVar != null) {
                    fsaVar.g(false);
                }
                r12.I0 = false;
                Drawable drawable = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
                r12.m0 = drawable;
                r1c.x(r12, drawable, p0c.V6, k0cVar2, PorterDuff.Mode.MULTIPLY);
                hsa hsaVar = r12.w0;
                int currentTabId = hsaVar == null ? hsaVar.getCurrentTabId() : i3;
                r12.w0 = H(context);
                for (i8 = 1; i8 >= 0; i8--) {
                    r12.P0[i8].clear();
                }
                r12.Q0 = 0;
                r12.B0.clear();
                vtaVar = r12.H;
                if (vtaVar != null) {
                    vtaVar.x.clear();
                }
                if (r12 instanceof ol5) {
                    dxa dxaVar2 = r12.f;
                    if (dxaVar2 != null) {
                        jxa D = dxaVar2.D();
                        a = D.a(0, R.drawable.outline_header_search);
                        if (!r12.n0() && !r12.w0()) {
                            kxa a2 = D.a(0, R.drawable.ic_ab_other);
                            r12.h = a2;
                            a2.setContentDescription(wi6.L0(2131754834));
                            a2.Y(false, false);
                        }
                        f = 10.0f;
                    } else {
                        s6 w = r12.e.w();
                        w.addOnLayoutChangeListener(new nsa(r12));
                        f = 10.0f;
                        if (r12.Z0 == r12.h1.getUserConfig().e() && (r12.h1 instanceof bu6) && r12.q()) {
                            r12.a0 = w.a(11, R.drawable.outline_header_search);
                        }
                        a = w.a(0, 0);
                    }
                    t7 K = a.M().K(new qsa(r12));
                    r12.b0 = K;
                    fsa fsaVar2 = r12.x0;
                    K.setSearchFieldHint(wi6.L0((fsaVar2 != null && fsaVar2.a() && r12.getSelectedTab() == 11) ? 2131745458 : 2131745426));
                    K.setContentDescription(wi6.M0(2131745426, "Search"));
                    if (r12.f != null) {
                        ((kxa) K).Y(false, false);
                    } else {
                        K.setTranslationY(bm.M(f));
                        r12.setSearchItemVisibility(r12.y0() ? 8 : 4);
                    }
                } else {
                    f = 10.0f;
                }
                ImageView imageView = new ImageView(context2);
                r12.f0 = imageView;
                imageView.setContentDescription(wi6.M0(2131754834, "AccDescrMoreOptions"));
                imageView.setTranslationY(bm.M(f));
                imageView.setVisibility(4);
                if (r12.f == null || r12.n0() || r12.w0()) {
                    f3 = 2.0f;
                } else {
                    f3 = 2.0f;
                    r12.e.addView(imageView, o6f.e(48, 56, 85));
                    fd9 fd9Var = new fd9(context2);
                    r12.g0 = fd9Var;
                    fd9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    fd9Var.e(R.raw.options_to_search, 24, 24);
                    fd9Var.getAnimatedDrawable().G *= 2.0f;
                    fd9Var.getAnimatedDrawable().h = true;
                    r1c.s(fd9Var, p0c.s8, k0cVar2, PorterDuff.Mode.SRC_IN);
                    fd9Var.setVisibility(8);
                    r12.e.addView(fd9Var, o6f.e(48, 56, 85));
                }
                imageView.setOnClickListener(new pqa(r12, (byte) 0));
                kxaVar = r12.h;
                if (kxaVar != null) {
                    kxaVar.setOnClickListener(new pqa(r12, (byte) 1));
                }
                t7Var = r12.b0;
                if (t7Var != null && r12.f == null) {
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    int i23 = p0c.A6;
                    r1c.X(searchField, i23, k0cVar2);
                    r1c.D(searchField, p0c.Bj, k0cVar2);
                    r1c.v(searchField, i23, k0cVar2);
                }
                r12.l0 = (byte) 0;
                ?? linearLayout = new LinearLayout(context2);
                r12.p0 = linearLayout;
                linearLayout.setAlpha(0.0f);
                linearLayout.setClickable(true);
                linearLayout.setVisibility(4);
                ImageView imageView2 = new ImageView(context2);
                r12.q0 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                pe0 pe0Var = new pe0(true);
                r12.r0 = pe0Var;
                imageView2.setImageDrawable(pe0Var);
                int i24 = p0c.s8;
                pe0Var.a(r12.d0(i24));
                int i25 = p0c.t8;
                r1c.R(imageView2, p0c.c0(r12.d0(i25), 1), null, r1c.M(i25), k0cVar2);
                imageView2.setContentDescription(wi6.M0(2131751997, "Close"));
                linearLayout.addView(imageView2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
                r12.B0.add(imageView2);
                imageView2.setOnClickListener(new pqa(r12, (byte) 2));
                NumberTextView numberTextView = new NumberTextView(context2);
                r12.o0 = numberTextView;
                numberTextView.setTextSize(18);
                numberTextView.setTypeface(bm.o());
                numberTextView.setTextColor(r12.d0(i24));
                linearLayout.addView(numberTextView, o6f.m(1.0f, 0, -1, 18, 0, 0));
                r12.B0.add(numberTextView);
                if (!qi3.B(r12.Z0)) {
                    if (!r12.y0()) {
                        r12.i0 = r12.F(context2, xw7.m1, R.drawable.msg_message, wi6.L0(2131754873));
                        r12.h0 = r12.F(context2, 100, R.drawable.msg_forward, wi6.L0(2131750538));
                    }
                    t7 F = r12.F(context2, xw7.n1, R.drawable.msg_pin, wi6.L0(2131746837));
                    r12.j0 = F;
                    F.setVisibility(8);
                    t7 F2 = r12.F(context2, xw7.o1, R.drawable.msg_unpin, wi6.L0(2131743321));
                    r12.k0 = F2;
                    F2.setVisibility(8);
                    r12.I1();
                }
                r12.W = r12.F(context2, 101, R.drawable.msg_delete, wi6.M0(2131751554, "Delete"));
                r12.n = new eua(r12, context2);
                r12.s = new xta(r12, context2, 1);
                r12.w = new xta(r12, context2, 2);
                r12.x = new xta(r12, context2, 4);
                r12.y = new tta(r12, context2, r12.h1.getCurrentAccount(), r12.h1.getResourceProvider());
                r12.E = new bta(r12, context2);
                r12.R = new hta(r12, context2, 1);
                r12.S = new hta(r12, context2, 4);
                r12.T = new hta(r12, context2, 3);
                r12.U = new eta(r12, context2);
                r12.F = new zsa(r12, context2);
                r12.G = new xsa(r12, context2);
                r12.H = new vta(r12, context2);
                r12.I = new wta(r12, context2);
                if (!r12.y0() && !r12.k0() && r12.d == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", r12.h1.getUserConfig().e());
                    bundle.putInt("chatMode", 3);
                    rsa rsaVar = new rsa(r12, context2, r12.h1.getParentLayout(), bundle);
                    r12.J = rsaVar;
                    long j5 = r12.Z0;
                    hw1 hw1Var = rsaVar.a;
                    hw1Var.t4 = j5;
                    hw1Var.ub = true;
                    rsaVar.setClipToOutline(true);
                    rsaVar.setOutlineProvider(new ssa());
                }
                ysa ysaVar = new ysa(r12, context2);
                r12.N = ysaVar;
                if (r12.d == 0) {
                    ysaVar.e = arrayList;
                    ysaVar.d = currentTabId != 7 ? null : chatFull2;
                }
                r12.P = new tsa(r12, context2);
                r12.O = new m16(new usa(r12));
                r12.Q = new vsa(r12, context2);
                r12.r = new yta(r12, context2);
                o0 = r12.o0();
                e eVar2 = r12.h1;
                if (!o0) {
                    r12.K = new lra(r12, context2, eVar2, r12.Z0);
                } else if ((eVar2 instanceof ProfileActivity) && (dxaVar = r12.f) != null) {
                    gxa C = dxaVar.C(1592593678, wi6.L0(2131745536), null, null);
                    r12.x1 = C;
                    C.a(true, false);
                    C.c(false, false);
                }
                if ((r12.h1 instanceof ProfileActivity) || r12.e0 != null || r12.x1 != null || r12.e == null) {
                    z = true;
                } else {
                    TextView textView = new TextView(context2);
                    r12.e0 = textView;
                    textView.setText(wi6.L0(2131745536).toUpperCase());
                    textView.setTypeface(bm.o());
                    int i26 = p0c.xi;
                    r1c.X(textView, i26, k0cVar2);
                    z = true;
                    textView.setTextSize(1, 15.0f);
                    textView.setGravity(17);
                    r1c.R(textView, p0c.c0(p0c.p1(0.15f, r12.d0(i26)), 3), null, r1c.K(0.15f, i26), k0cVar2);
                    textView.setPadding(bm.M(19.0f), 0, bm.M(19.0f), 0);
                    r12.e.addView(textView, o6f.e(-2, 56, 85));
                    textView.setOnClickListener(new pqa(r12, (byte) 3));
                    textView.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setScaleX(0.4f);
                    textView.setScaleY(0.4f);
                }
                if (r12.h1 instanceof ProfileActivity) {
                    r8 = sm0Var3;
                } else {
                    e eVar3 = r12.h1;
                    sm0 sm0Var4 = sm0Var3;
                    mra mraVar = new mra(r12, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) r12.h1).a(), k0cVar2, sm0Var4);
                    k0cVar2 = k0cVar2;
                    r12.L = mraVar;
                    sm0 sm0Var5 = r12.M1;
                    if (sm0Var5 != null) {
                        mraVar.k(sm0Var5, r12.N1);
                    }
                    r12.J1();
                    r12.M = new pra(r12, context2, r12.getStoriesController().A(r12.Z0, z), new ora(r12, context2, eVar, k0cVar2), k0cVar2);
                    r8 = sm0Var4;
                }
                r12.setWillNotDraw(false);
                int i27 = 0;
                i9 = -1;
                i10 = 0;
                r14 = z;
                while (true) {
                    gtaVarArr = r12.V;
                    if (i10 < gtaVarArr.length) {
                        break;
                    }
                    if (i10 == 0 && (gtaVar = gtaVarArr[i10]) != null && (rraVar = gtaVar.s) != null) {
                        i9 = rraVar.K0();
                        if (i9 != r12.V[i10].s.A() - r14) {
                            lh9 lh9Var = (lh9) r12.V[i10].h.N(i9);
                            if (lh9Var != null) {
                                i27 = lh9Var.a.getTop();
                            } else {
                                i9 = -1;
                            }
                        } else {
                            i11 = i27;
                            i9 = -1;
                            qra qraVar = new qra(r12, context2);
                            r12.addView(qraVar, o6f.d(-1, -1.0f, 51, 0.0f, r12.O0(), 0.0f, 0.0f));
                            if (i10 == r14) {
                                qraVar.setTranslationX(bm.q.x);
                            }
                            r12.V[i10] = qraVar;
                            qraVar.O = k0cVar2;
                            rra rraVar2 = new rra(r12, qraVar);
                            qraVar.s = rraVar2;
                            rraVar2.O = new sra(r12, qraVar);
                            r12.V[i10].d = new qe3();
                            i12 = i11;
                            r12.V[i10].d.n(280L);
                            r12.V[i10].d.o(a73.h);
                            gta gtaVar2 = r12.V[i10];
                            gtaVar2.d.m = false;
                            tra traVar = new tra(r12, context2, k0cVar2, qraVar, rraVar2);
                            int i28 = i9;
                            gtaVar2.h = traVar;
                            r12.V[i10].h.setFastScrollEnabled(1);
                            r12.V[i10].h.setScrollingTouchSlop(1);
                            r12.V[i10].h.setPinnedSectionOffsetY(-bm.M(f3));
                            r12.V[i10].h.setPadding(0, bm.M(54.0f), 0, 0);
                            r12.V[i10].h.setItemAnimator(null);
                            r12.V[i10].h.setClipToPadding(false);
                            r12.V[i10].h.setSectionsType(2);
                            r12.V[i10].h.setLayoutManager(rraVar2);
                            gta gtaVar3 = r12.V[i10];
                            gtaVar3.addView(gtaVar3.h, o6f.c(-1.0f, -1));
                            r12.V[i10].h.i(new ura(r12, qraVar));
                            on9 on9Var = new on9((kua) r12, qraVar);
                            pc5 pc5Var = new pc5(qraVar.h, on9Var, h2);
                            qraVar.L = pc5Var;
                            tra traVar2 = qraVar.h;
                            tc5 tc5Var = new tc5(traVar2, pc5Var, on9Var);
                            traVar2.p3 = pc5Var;
                            traVar2.q3 = tc5Var;
                            qraVar.h.k(qraVar.L.d);
                            k0cVar2 = k0cVar;
                            context2 = context;
                            r12.V[i10].h.setOnItemClickListener(new up1(r12, qraVar, context2, j3, k0cVar2, (byte) 2));
                            r12.V[i10].h.setOnScrollListener(new yra(r12, qraVar, rraVar2));
                            r12.V[i10].h.setOnItemLongClickListener(new zra(r12, qraVar));
                            if (i10 == 0 || i28 == -1) {
                                i27 = i12;
                            } else {
                                i27 = i12;
                                rraVar2.g1(i28, i27);
                            }
                            gta gtaVar4 = r12.V[i10];
                            gtaVar4.w = new asa(context2, gtaVar4.h);
                            r12.V[i10].w.setVisibility(8);
                            gta gtaVar5 = r12.V[i10];
                            gtaVar5.h.K0(gtaVar5.w, o6f.c(-1.0f, -1));
                            r12.V[i10].n = new bsa(r12, context2, k0cVar2, qraVar);
                            gta[] gtaVarArr2 = r12.V;
                            gtaVarArr2[i10].n.x = false;
                            gtaVarArr2[i10].n.setClipToOutline(true);
                            r12.V[i10].n.setOutlineProvider(new csa());
                            if (i10 == 0) {
                                r12.V[i10].setVisibility(8);
                            }
                            gta gtaVar6 = r12.V[i10];
                            gtaVar6.r = new dsa(r12, context2, gtaVar6.n, k0cVar2);
                            r12.V[i10].r.d(8, false);
                            r12.V[i10].r.setAnimateLayoutChange(true);
                            r12.V[i10].r.a.addOnLayoutChangeListener(new yl1(r12, (byte) 11));
                            gta gtaVar7 = r12.V[i10];
                            gtaVar7.addView(gtaVar7.r, o6f.c(-1.0f, -1));
                            r12.V[i10].r.setOnTouchListener(new s52((byte) 21));
                            r12.V[i10].r.e(true, false);
                            r12.V[i10].r.d.setText(wi6.M0(2131747764, "NoResult"));
                            r12.V[i10].r.f.setVisibility(8);
                            r12.V[i10].r.e.setText(wi6.L0(2131745397));
                            r12.V[i10].r.f.setVisibility(8);
                            gta gtaVar8 = r12.V[i10];
                            gtaVar8.r.addView(gtaVar8.n, o6f.d(-1, -1.0f, xw7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                            gta gtaVar9 = r12.V[i10];
                            gtaVar9.h.setEmptyView(gtaVar9.r);
                            r12.V[i10].h.x1(0, true);
                            gta gtaVar10 = r12.V[i10];
                            gtaVar10.x = new q37(gtaVar10.h, gtaVar10.s);
                            i10++;
                            i9 = i28;
                            r14 = 1;
                            j3 = j;
                        }
                    }
                    i11 = i27;
                    qra qraVar2 = new qra(r12, context2);
                    r12.addView(qraVar2, o6f.d(-1, -1.0f, 51, 0.0f, r12.O0(), 0.0f, 0.0f));
                    if (i10 == r14) {
                    }
                    r12.V[i10] = qraVar2;
                    qraVar2.O = k0cVar2;
                    rra rraVar22 = new rra(r12, qraVar2);
                    qraVar2.s = rraVar22;
                    rraVar22.O = new sra(r12, qraVar2);
                    r12.V[i10].d = new qe3();
                    i12 = i11;
                    r12.V[i10].d.n(280L);
                    r12.V[i10].d.o(a73.h);
                    gta gtaVar22 = r12.V[i10];
                    gtaVar22.d.m = false;
                    tra traVar3 = new tra(r12, context2, k0cVar2, qraVar2, rraVar22);
                    int i282 = i9;
                    gtaVar22.h = traVar3;
                    r12.V[i10].h.setFastScrollEnabled(1);
                    r12.V[i10].h.setScrollingTouchSlop(1);
                    r12.V[i10].h.setPinnedSectionOffsetY(-bm.M(f3));
                    r12.V[i10].h.setPadding(0, bm.M(54.0f), 0, 0);
                    r12.V[i10].h.setItemAnimator(null);
                    r12.V[i10].h.setClipToPadding(false);
                    r12.V[i10].h.setSectionsType(2);
                    r12.V[i10].h.setLayoutManager(rraVar22);
                    gta gtaVar32 = r12.V[i10];
                    gtaVar32.addView(gtaVar32.h, o6f.c(-1.0f, -1));
                    r12.V[i10].h.i(new ura(r12, qraVar2));
                    on9 on9Var2 = new on9((kua) r12, qraVar2);
                    pc5 pc5Var2 = new pc5(qraVar2.h, on9Var2, h2);
                    qraVar2.L = pc5Var2;
                    tra traVar22 = qraVar2.h;
                    tc5 tc5Var2 = new tc5(traVar22, pc5Var2, on9Var2);
                    traVar22.p3 = pc5Var2;
                    traVar22.q3 = tc5Var2;
                    qraVar2.h.k(qraVar2.L.d);
                    k0cVar2 = k0cVar;
                    context2 = context;
                    r12.V[i10].h.setOnItemClickListener(new up1(r12, qraVar2, context2, j3, k0cVar2, (byte) 2));
                    r12.V[i10].h.setOnScrollListener(new yra(r12, qraVar2, rraVar22));
                    r12.V[i10].h.setOnItemLongClickListener(new zra(r12, qraVar2));
                    if (i10 == 0) {
                    }
                    i27 = i12;
                    gta gtaVar42 = r12.V[i10];
                    gtaVar42.w = new asa(context2, gtaVar42.h);
                    r12.V[i10].w.setVisibility(8);
                    gta gtaVar52 = r12.V[i10];
                    gtaVar52.h.K0(gtaVar52.w, o6f.c(-1.0f, -1));
                    r12.V[i10].n = new bsa(r12, context2, k0cVar2, qraVar2);
                    gta[] gtaVarArr22 = r12.V;
                    gtaVarArr22[i10].n.x = false;
                    gtaVarArr22[i10].n.setClipToOutline(true);
                    r12.V[i10].n.setOutlineProvider(new csa());
                    if (i10 == 0) {
                    }
                    gta gtaVar62 = r12.V[i10];
                    gtaVar62.r = new dsa(r12, context2, gtaVar62.n, k0cVar2);
                    r12.V[i10].r.d(8, false);
                    r12.V[i10].r.setAnimateLayoutChange(true);
                    r12.V[i10].r.a.addOnLayoutChangeListener(new yl1(r12, (byte) 11));
                    gta gtaVar72 = r12.V[i10];
                    gtaVar72.addView(gtaVar72.r, o6f.c(-1.0f, -1));
                    r12.V[i10].r.setOnTouchListener(new s52((byte) 21));
                    r12.V[i10].r.e(true, false);
                    r12.V[i10].r.d.setText(wi6.M0(2131747764, "NoResult"));
                    r12.V[i10].r.f.setVisibility(8);
                    r12.V[i10].r.e.setText(wi6.L0(2131745397));
                    r12.V[i10].r.f.setVisibility(8);
                    gta gtaVar82 = r12.V[i10];
                    gtaVar82.r.addView(gtaVar82.n, o6f.d(-1, -1.0f, xw7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    gta gtaVar92 = r12.V[i10];
                    gtaVar92.h.setEmptyView(gtaVar92.r);
                    r12.V[i10].h.x1(0, true);
                    gta gtaVar102 = r12.V[i10];
                    gtaVar102.x = new q37(gtaVar102.h, gtaVar102.s);
                    i10++;
                    i9 = i282;
                    r14 = 1;
                    j3 = j;
                }
                praVar = r12.M;
                if (praVar != null) {
                    r12.addView(praVar, o6f.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
                }
                im1 im1Var = new im1(context2);
                r12.y0 = im1Var;
                im1Var.c0((int) (System.currentTimeMillis() / 1000), false, false);
                im1Var.setAlpha(0.0f);
                im1Var.setOverrideBackgroundColor(p0c.hd);
                im1Var.setTranslationY(-bm.M(48.0f));
                r12.addView(im1Var, o6f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
                for (gta gtaVar11 : r12.V) {
                    ?? fastScroll = gtaVar11.h.getFastScroll();
                    if (fastScroll != 0) {
                        fastScroll.a(r8, r12.f != null ? v7e.m(k0cVar2) : v7e.o(k0cVar2));
                    }
                }
                if (r12.I()) {
                    vm0 m = r12.f != null ? v7e.m(k0cVar2) : v7e.o(k0cVar2);
                    ?? rm3Var = new rm3(context2);
                    r12.D0 = rm3Var;
                    int M = bm.M(11.0f);
                    int i29 = j2;
                    rm3Var.setPadding(M, i29, bm.M(11.0f), i29);
                    qm0 b = r8.b(rm3Var, m);
                    b.s(bm.M(24.0f));
                    b.r(bm.M(7.0f));
                    rm3Var.setBlurredBackground(b);
                    FrameLayout frameLayout = new FrameLayout(context2);
                    r12.E0 = frameLayout;
                    rm3Var.addView(frameLayout);
                    rm3Var.j(frameLayout, true, false);
                    rm3Var.setOnAnimatedHeightChangedListener(new qqa(r12, (byte) 0));
                    esa esaVar = new esa(r12, context2, eVar, this, k0cVar2);
                    r12.F0 = esaVar;
                    frameLayout.addView(esaVar);
                    rm3Var.setCallFragmentContextView(esaVar);
                    r12.addView(rm3Var, o6f.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
                    esaVar.setDelegate(new rqa(r12));
                    qm0 b2 = r8.b(r12.w0, m);
                    vu8.s(b2, bm.M(18.0f), 6.666f);
                    r12.w0.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
                    r12.w0.setClipToPadding(false);
                    r12.w0.setBackground(null);
                    r12.w0.setBlurredBackground(b2);
                    r12.w0.setOpen(false);
                    r12.addView(r12.w0, o6f.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
                    Context context3 = r12.getContext();
                    e eVar4 = r12.h1;
                    ?? fsaVar3 = new fsa(r12, context3, eVar4, eVar4.getCurrentAccount(), r12.k0() ? 0L : r12.Z0, k0cVar);
                    ?? r13 = r12;
                    r13.x0 = fsaVar3;
                    fsaVar3.d(r8, m);
                    fsaVar3.setShown(0.0f);
                    r13.addView(fsaVar3, o6f.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
                    if (r13.f == null) {
                        qm0 b3 = r8.b(r13.p0, m);
                        vu8.s(b3, bm.M(18.0f), 6.666f);
                        r13.p0.setBackground(b3);
                        z2 = false;
                        r13.p0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                        r13.addView(r13.p0, o6f.e(-1, 50, 51));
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
                if (r1.L0[r142] >= 0) {
                    r1.M0(r142);
                }
                praVar2 = r1.M;
                if (praVar2 != null || i4 <= 0) {
                }
                praVar2.setInitialTabId(i4);
                return;
            }
            profileTab = chatFull2.main_tab;
        }
        iArr = iArr4;
        sm0 sm0Var32 = sm0Var2;
        if (i3 != 14) {
        }
        r12.M0 = i3;
        r12.Z0(i3);
        r12.T0 = chatFull2;
        r12.U0 = userFull;
        if (chatFull2 != null) {
        }
        r12.Z0 = j3;
        i6 = 0;
        while (true) {
            ztaVarArr = r12.f1;
            if (i6 < ztaVarArr.length) {
            }
            i6++;
        }
        r12.h1 = eVar;
        r12.e = eVar.getActionBar();
        r12.f = eVar.getSimpleActionBar();
        int[] iArr72 = r12.c1;
        if (r12.f1() > 0) {
        }
        iArr72[0] = f1 > 6 ? Math.max(1, f1) : f1 == 7 ? 6 : 9;
        int[] iArr82 = r12.c1;
        if (r12.f1() > 0) {
        }
        iArr82[1] = f12 > 6 ? Math.max(1, f12) : f12 == 7 ? 6 : 9;
        xw7 notificationCenter2 = eVar.getNotificationCenter();
        notificationCenter2.getClass();
        xcd xcdVar2 = new xcd(notificationCenter2, (tw7) r12);
        xcdVar2.b(xw7.X);
        xcdVar2.b(xw7.v);
        xcdVar2.b(1);
        xcdVar2.b(xw7.J);
        xcdVar2.b(xw7.h2);
        xcdVar2.b(xw7.i2);
        xcdVar2.b(xw7.j2);
        xcdVar2.b(xw7.F5);
        xcdVar2.b(xw7.D5);
        xcdVar2.b(xw7.l3);
        xcdVar2.b(xw7.m3);
        xcdVar2.b(xw7.r);
        xcdVar2.b(xw7.M3);
        xcdVar2.b(xw7.d4);
        xcdVar2.b(xw7.h1);
        r12.t1 = xcdVar2;
        while (i7 < 10) {
        }
        r12.G0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        r12.J0 = false;
        r12.K0 = null;
        fsaVar = r12.x0;
        if (fsaVar != null) {
        }
        r12.I0 = false;
        Drawable drawable2 = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
        r12.m0 = drawable2;
        r1c.x(r12, drawable2, p0c.V6, k0cVar2, PorterDuff.Mode.MULTIPLY);
        hsa hsaVar2 = r12.w0;
        if (hsaVar2 == null) {
        }
        r12.w0 = H(context);
        while (i8 >= 0) {
        }
        r12.Q0 = 0;
        r12.B0.clear();
        vtaVar = r12.H;
        if (vtaVar != null) {
        }
        if (r12 instanceof ol5) {
        }
        ImageView imageView3 = new ImageView(context2);
        r12.f0 = imageView3;
        imageView3.setContentDescription(wi6.M0(2131754834, "AccDescrMoreOptions"));
        imageView3.setTranslationY(bm.M(f));
        imageView3.setVisibility(4);
        if (r12.f == null) {
        }
        f3 = 2.0f;
        imageView3.setOnClickListener(new pqa(r12, (byte) 0));
        kxaVar = r12.h;
        if (kxaVar != null) {
        }
        t7Var = r12.b0;
        if (t7Var != null) {
            EditTextBoldCursor searchField2 = t7Var.getSearchField();
            int i232 = p0c.A6;
            r1c.X(searchField2, i232, k0cVar2);
            r1c.D(searchField2, p0c.Bj, k0cVar2);
            r1c.v(searchField2, i232, k0cVar2);
        }
        r12.l0 = (byte) 0;
        ?? linearLayout2 = new LinearLayout(context2);
        r12.p0 = linearLayout2;
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setClickable(true);
        linearLayout2.setVisibility(4);
        ImageView imageView22 = new ImageView(context2);
        r12.q0 = imageView22;
        imageView22.setScaleType(ImageView.ScaleType.CENTER);
        pe0 pe0Var2 = new pe0(true);
        r12.r0 = pe0Var2;
        imageView22.setImageDrawable(pe0Var2);
        int i242 = p0c.s8;
        pe0Var2.a(r12.d0(i242));
        int i252 = p0c.t8;
        r1c.R(imageView22, p0c.c0(r12.d0(i252), 1), null, r1c.M(i252), k0cVar2);
        imageView22.setContentDescription(wi6.M0(2131751997, "Close"));
        linearLayout2.addView(imageView22, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
        r12.B0.add(imageView22);
        imageView22.setOnClickListener(new pqa(r12, (byte) 2));
        NumberTextView numberTextView2 = new NumberTextView(context2);
        r12.o0 = numberTextView2;
        numberTextView2.setTextSize(18);
        numberTextView2.setTypeface(bm.o());
        numberTextView2.setTextColor(r12.d0(i242));
        linearLayout2.addView(numberTextView2, o6f.m(1.0f, 0, -1, 18, 0, 0));
        r12.B0.add(numberTextView2);
        if (!qi3.B(r12.Z0)) {
        }
        r12.W = r12.F(context2, 101, R.drawable.msg_delete, wi6.M0(2131751554, "Delete"));
        r12.n = new eua(r12, context2);
        r12.s = new xta(r12, context2, 1);
        r12.w = new xta(r12, context2, 2);
        r12.x = new xta(r12, context2, 4);
        r12.y = new tta(r12, context2, r12.h1.getCurrentAccount(), r12.h1.getResourceProvider());
        r12.E = new bta(r12, context2);
        r12.R = new hta(r12, context2, 1);
        r12.S = new hta(r12, context2, 4);
        r12.T = new hta(r12, context2, 3);
        r12.U = new eta(r12, context2);
        r12.F = new zsa(r12, context2);
        r12.G = new xsa(r12, context2);
        r12.H = new vta(r12, context2);
        r12.I = new wta(r12, context2);
        if (!r12.y0()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", r12.h1.getUserConfig().e());
            bundle2.putInt("chatMode", 3);
            rsa rsaVar2 = new rsa(r12, context2, r12.h1.getParentLayout(), bundle2);
            r12.J = rsaVar2;
            long j52 = r12.Z0;
            hw1 hw1Var2 = rsaVar2.a;
            hw1Var2.t4 = j52;
            hw1Var2.ub = true;
            rsaVar2.setClipToOutline(true);
            rsaVar2.setOutlineProvider(new ssa());
        }
        ysa ysaVar2 = new ysa(r12, context2);
        r12.N = ysaVar2;
        if (r12.d == 0) {
        }
        r12.P = new tsa(r12, context2);
        r12.O = new m16(new usa(r12));
        r12.Q = new vsa(r12, context2);
        r12.r = new yta(r12, context2);
        o0 = r12.o0();
        e eVar22 = r12.h1;
        if (!o0) {
        }
        if (r12.h1 instanceof ProfileActivity) {
        }
        z = true;
        if (r12.h1 instanceof ProfileActivity) {
        }
        r12.setWillNotDraw(false);
        int i272 = 0;
        i9 = -1;
        i10 = 0;
        r14 = z;
        while (true) {
            gtaVarArr = r12.V;
            if (i10 < gtaVarArr.length) {
            }
            gta gtaVar622 = r12.V[i10];
            gtaVar622.r = new dsa(r12, context2, gtaVar622.n, k0cVar2);
            r12.V[i10].r.d(8, false);
            r12.V[i10].r.setAnimateLayoutChange(true);
            r12.V[i10].r.a.addOnLayoutChangeListener(new yl1(r12, (byte) 11));
            gta gtaVar722 = r12.V[i10];
            gtaVar722.addView(gtaVar722.r, o6f.c(-1.0f, -1));
            r12.V[i10].r.setOnTouchListener(new s52((byte) 21));
            r12.V[i10].r.e(true, false);
            r12.V[i10].r.d.setText(wi6.M0(2131747764, "NoResult"));
            r12.V[i10].r.f.setVisibility(8);
            r12.V[i10].r.e.setText(wi6.L0(2131745397));
            r12.V[i10].r.f.setVisibility(8);
            gta gtaVar822 = r12.V[i10];
            gtaVar822.r.addView(gtaVar822.n, o6f.d(-1, -1.0f, xw7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            gta gtaVar922 = r12.V[i10];
            gtaVar922.h.setEmptyView(gtaVar922.r);
            r12.V[i10].h.x1(0, true);
            gta gtaVar1022 = r12.V[i10];
            gtaVar1022.x = new q37(gtaVar1022.h, gtaVar1022.s);
            i10++;
            i9 = i282;
            r14 = 1;
            j3 = j;
        }
        praVar = r12.M;
        if (praVar != null) {
        }
        im1 im1Var2 = new im1(context2);
        r12.y0 = im1Var2;
        im1Var2.c0((int) (System.currentTimeMillis() / 1000), false, false);
        im1Var2.setAlpha(0.0f);
        im1Var2.setOverrideBackgroundColor(p0c.hd);
        im1Var2.setTranslationY(-bm.M(48.0f));
        r12.addView(im1Var2, o6f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        while (r4 < r2) {
        }
        if (r12.I()) {
        }
        r1.S1(r142);
        r1.D1(r142);
        r1.B(r142, r142);
        if (r1.L0[r142] >= 0) {
        }
        praVar2 = r1.M;
        if (praVar2 != null) {
        }
    }

    public static wi G(int i, long j, k0c k0cVar, Context context) {
        wi wiVar = new wi(context, k0cVar);
        ImageView imageView = (ImageView) wiVar.d;
        TextView textView = (TextView) wiVar.c;
        if (i == 0) {
            if (qi3.B(j)) {
                textView.setText(wi6.M0(2131747793, null));
                return wiVar;
            }
            textView.setText(wi6.M0(2131747795, null));
            return wiVar;
        }
        if (i == 1) {
            if (qi3.B(j)) {
                textView.setText(wi6.M0(2131747754, null));
                return wiVar;
            }
            textView.setText(wi6.M0(2131747755, null));
            return wiVar;
        }
        if (i == 2) {
            if (qi3.B(j)) {
                textView.setText(wi6.M0(2131747749, null));
                return wiVar;
            }
            textView.setText(wi6.M0(2131747750, null));
            return wiVar;
        }
        if (i == 3) {
            if (qi3.B(j)) {
                textView.setText(wi6.M0(2131747751, null));
                return wiVar;
            }
            textView.setText(wi6.M0(2131747752, null));
            return wiVar;
        }
        if (i == 4) {
            if (qi3.B(j)) {
                textView.setText(wi6.M0(2131747756, null));
                return wiVar;
            }
            textView.setText(wi6.M0(2131747757, null));
            return wiVar;
        }
        if (i == 5) {
            if (qi3.B(j)) {
                textView.setText(wi6.M0(2131747753, null));
                return wiVar;
            }
            textView.setText(wi6.M0(2131747805, null));
            return wiVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(wi6.M0(2131747803, null));
            return wiVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return wiVar;
    }

    public static void K1(qra qraVar, int i) {
        int i3;
        int i4;
        if (!r0(qraVar) || i <= 0) {
            i3 = 0;
            i4 = 0;
        } else {
            rra rraVar = qraVar.s;
            q22 q22Var = qraVar.K;
            int i5 = rraVar.J;
            q22Var.b(i, e0(i5), i5, e0(i5));
            i3 = q22Var.d;
            i4 = q22Var.e;
        }
        if (qraVar.h.getPaddingLeft() == i3 && qraVar.h.getPaddingRight() == i4) {
            return;
        }
        tra traVar = qraVar.h;
        traVar.setPadding(i3, traVar.getPaddingTop(), i4, qraVar.h.getPaddingBottom());
    }

    public static int R(View view) {
        if (view instanceof nua) {
            return ((nua) view).getMessageId();
        }
        if (view instanceof jqa) {
            return ((jqa) view).getMessage().i1();
        }
        if (view instanceof fqa) {
            return ((fqa) view).getMessage().i1();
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
        return bm.M(i >= 9 ? 1.0f : 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getPlaylistTopicId() {
        if (bf2.b0(this.h1.getCurrentAccount(), this.Z0)) {
            return this.d;
        }
        return 0L;
    }

    private hua getReorderingAlbumAdapter() {
        return z1(y1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public yhb getStoriesController() {
        return pk7.u1(this.h1.getCurrentAccount()).Q1();
    }

    public static int k1(bi9 bi9Var) {
        int i = 0;
        if (bi9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = bi9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof nua) {
            bi9Var.getLayoutManager().getClass();
            i = ((oi9) childAt.getLayoutParams()).b.bottom;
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

    public static boolean r0(gta gtaVar) {
        tra traVar;
        return (gtaVar == null || (traVar = gtaVar.h) == null || !(traVar.getAdapter() instanceof eua)) ? false : true;
    }

    public static void s1(gta gtaVar, zta[] ztaVarArr, boolean z) {
        qma qmaVar;
        if (!z) {
            if (gtaVar.E == null || (qmaVar = gtaVar.F) == null) {
                return;
            }
            bm.r(qmaVar);
            gtaVar.F.run();
            gtaVar.F = null;
            gtaVar.E = null;
            return;
        }
        if (hqa.s1 <= 0 || gtaVar.E != null || gtaVar.G || gtaVar.h.getFastScroll() == null || !gtaVar.h.getFastScroll().b0 || gtaVar.h.getFastScroll().getVisibility() != 0 || ztaVarArr[0].c() < 50) {
            return;
        }
        int i = hqa.s1;
        int i3 = i - 1;
        if (i != i3) {
            hqa.s1 = i3;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", hqa.s1).apply();
        }
        gtaVar.G = true;
        Context context = gtaVar.getContext();
        y19 y19Var = new y19(context, (byte) 6);
        TextView textView = new TextView(context);
        ho4.u(14.0f, 2131744992, 1, textView, null);
        textView.setMaxLines(3);
        int i4 = p0c.ag;
        r1c.X(textView, i4, null);
        int M = bm.M(6.0f);
        int i5 = p0c.bg;
        ShapeDrawable Z = p0c.Z(M, p0c.v0(null, i5, false));
        n1c M2 = r1c.M(i5);
        y19Var.setBackground(Z);
        r1c.j(y19Var, Z, M2, null, null);
        y19Var.addView(textView, o6f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        nqa nqaVar = new nqa(context);
        nqaVar.a = new Random();
        Paint paint = new Paint(1);
        nqaVar.b = paint;
        Paint paint2 = new Paint(1);
        nqaVar.c = paint2;
        nqaVar.f = 1.0f;
        nqaVar.h = 0.0f;
        paint.setColor(fp2.p(p0c.v0(null, i4, false), 76));
        paint2.setColor(p0c.v0(null, i4, false));
        Paint paint3 = new Paint();
        nqaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, bm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        nqaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        y19Var.addView(nqaVar, o6f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        gtaVar.E = y19Var;
        gtaVar.addView(y19Var, o6f.c(-2.0f, -2));
        gtaVar.E.setAlpha(0.0f);
        gtaVar.E.setScaleX(0.8f);
        gtaVar.E.setScaleY(0.8f);
        gtaVar.E.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        gtaVar.invalidate();
        qma qmaVar2 = new qma((Object) gtaVar, (Object) y19Var, (byte) 2);
        gtaVar.F = qmaVar2;
        bm.h3(qmaVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        dxa dxaVar = this.f;
        if (dxaVar != null) {
            dxaVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(fta ftaVar) {
        if (!this.O1 || ftaVar == null) {
            return;
        }
        ftaVar.j3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ftaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i3 = -this.Q1;
            if (i == i3 && marginLayoutParams.bottomMargin == (-this.R1)) {
                return;
            }
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = -this.R1;
            ftaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        gxa gxaVar = this.x1;
        if (gxaVar != null) {
            gxaVar.c(z, true);
            return;
        }
        TextView textView = this.e0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new ara(this, z, b)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSearchItemVisibility(int i) {
        t7 t7Var = this.b0;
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
    public final void A(gta gtaVar, bi9 bi9Var, cc6 cc6Var) {
        int i;
        int i3;
        boolean[] zArr;
        cj9 N;
        tra traVar;
        rhb rhbVar;
        if (this.w1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (bi9Var.getFastScroll() == null || !bi9Var.getFastScroll().n || currentTimeMillis - gtaVar.a >= 300) {
                gtaVar.a = currentTimeMillis;
                if (this.J0 && this.I0 && gtaVar.y != 11) {
                    return;
                }
                int i4 = 7;
                if (gtaVar.y != 7) {
                    int K0 = cc6Var.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(cc6Var.M0() - K0) + 1;
                    int b = bi9Var.getAdapter() == null ? 0 : bi9Var.getAdapter().b();
                    int i5 = gtaVar.y;
                    int[] iArr = this.c1;
                    zta[] ztaVarArr = this.f1;
                    if (i5 == 0 || i5 == 1 || i5 == 2 || i5 == 4) {
                        zta ztaVar = ztaVarArr[i5];
                        b = ztaVar.a.size() + ztaVar.m;
                        zta ztaVar2 = ztaVarArr[i5];
                        if (ztaVar2.h && ztaVar2.e.size() > 2 && gtaVar.y == 0 && ztaVarArr[i5].a.size() != 0) {
                            float f = i5 == 0 ? iArr[0] : 1;
                            int measuredHeight = (int) ((bi9Var.getMeasuredHeight() / (bi9Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((kta) ztaVarArr[i5].e.get(1)).b) {
                                measuredHeight = ((kta) ztaVarArr[i5].e.get(1)).b;
                            }
                            if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < ztaVarArr[i5].m && ztaVarArr[0].m - i > measuredHeight)) {
                                b29 b29Var = new b29((Object) this, i5, (Object) bi9Var, (byte) 9);
                                this.w1 = b29Var;
                                bm.g3(b29Var);
                                return;
                            }
                        }
                    }
                    int i6 = gtaVar.y;
                    if (i6 != 7) {
                        boolean m0 = m0(i6);
                        int i7 = gtaVar.y;
                        if (m0) {
                            hua B1 = B1(i7);
                            if (B1 == null || (rhbVar = B1.s) == null || K0 + abs <= rhbVar.i() - iArr[1]) {
                                return;
                            }
                            B1.Q();
                            return;
                        }
                        int i8 = 6;
                        if (i7 == 6) {
                            if (abs > 0) {
                                zsa zsaVar = this.F;
                                boolean z = zsaVar.h;
                                ArrayList arrayList = zsaVar.d;
                                if (z || zsaVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                                    return;
                                }
                                zsaVar.E(((TLRPC.Chat) o40.h(1, arrayList)).id);
                                return;
                            }
                            return;
                        }
                        e eVar = this.h1;
                        if (i7 == 11) {
                            int i9 = 0;
                            int i10 = -1;
                            while (true) {
                                int childCount = gtaVar.h.getChildCount();
                                traVar = gtaVar.h;
                                if (i9 >= childCount) {
                                    break;
                                }
                                View childAt = traVar.getChildAt(i9);
                                gtaVar.h.getClass();
                                i10 = Math.max(RecyclerView.U(childAt), i10);
                                i9++;
                            }
                            gi9 adapter = traVar.getAdapter();
                            wta wtaVar = this.I;
                            int i11 = i10 + 1;
                            if (adapter != wtaVar) {
                                if (i11 >= eVar.getMessagesController().H1().i.size()) {
                                    eVar.getMessagesController().H1().g(false);
                                    return;
                                }
                                return;
                            } else {
                                if (i11 < wtaVar.h.size() + wtaVar.e.size() || wtaVar.s || wtaVar.r) {
                                    return;
                                }
                                wtaVar.r = true;
                                wtaVar.F();
                                return;
                            }
                        }
                        if (i7 == 10 || i7 == 12 || i7 == 13 || i7 == 14) {
                            return;
                        }
                        int i12 = i7 == 0 ? 3 : i7 == 5 ? 10 : 6;
                        int i13 = i7 == 15 ? 8 : i7;
                        if (abs + K0 > b - i12 || ztaVarArr[i13].o) {
                            zta ztaVar3 = ztaVarArr[i13];
                            if (!ztaVar3.g) {
                                if (i7 == 0) {
                                    byte b2 = ztaVarArr[0].q;
                                    if (b2 != 1) {
                                        if (b2 != 2) {
                                            i3 = 0;
                                            zArr = ztaVar3.i;
                                            if (zArr[0]) {
                                                ztaVar3.g = true;
                                                eVar.getMediaDataController().R0(this.Z0, 50, ztaVarArr[i13].j[0], 0, i3, this.d, 1, eVar.getClassGuid(), ztaVarArr[i13].p, null, null);
                                            } else if (this.S0 != 0 && !zArr[1]) {
                                                ztaVar3.g = true;
                                                eVar.getMediaDataController().R0(this.S0, 50, ztaVarArr[i13].j[1], 0, i3, this.d, 1, eVar.getClassGuid(), ztaVarArr[i13].p, null, null);
                                            }
                                        }
                                        i3 = i4;
                                        zArr = ztaVar3.i;
                                        if (zArr[0]) {
                                        }
                                    }
                                    i3 = i8;
                                    zArr = ztaVar3.i;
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
                                    zArr = ztaVar3.i;
                                    if (zArr[0]) {
                                    }
                                }
                            }
                        }
                        int i14 = ztaVarArr[i13].m;
                        if (i13 == 0) {
                            i14 = this.n.L(0);
                        }
                        if (K0 - i14 < i12 + 1) {
                            zta ztaVar4 = ztaVarArr[i13];
                            if (!ztaVar4.g && !ztaVar4.l && !ztaVar4.o) {
                                N0(gtaVar.y);
                            }
                        }
                        gta gtaVar2 = this.V[0];
                        if (gtaVar2.h == bi9Var) {
                            int i15 = gtaVar2.y;
                            if ((i15 != 0 && i15 != 5) || K0 == -1 || (N = bi9Var.N(K0)) == null) {
                                return;
                            }
                            int i16 = N.f;
                            if (i16 == 0 || i16 == 12) {
                                View view = N.a;
                                boolean z2 = view instanceof oua;
                                im1 im1Var = this.y0;
                                if (!z2) {
                                    if (view instanceof jz2) {
                                        im1Var.c0(((jz2) view).getDate(), false, true);
                                    }
                                } else {
                                    oua ouaVar = (oua) view;
                                    fc7 fc7Var = ouaVar.e <= 0 ? null : ouaVar.b[0];
                                    if (fc7Var != null) {
                                        im1Var.c0(fc7Var.k.date, false, true);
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
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || z0(getClosestTab())) && this.o1)) {
            return false;
        }
        mra mraVar = this.L;
        if (mraVar != null && mraVar.h()) {
            return false;
        }
        pra praVar = this.M;
        return ((praVar != null && praVar.f) || s0() || this.W0) ? false : true;
    }

    public final jua A1(int i) {
        Integer num = (Integer) this.Z1.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (jua) this.Y1.get(num);
    }

    public final void B(boolean z, boolean z2) {
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.c2 && !u0();
            t7 t7Var = this.b0;
            if (t7Var != null) {
                ((kxa) t7Var).Y(z4 && q() && (v0(closestTab) || (closestTab == 11 && k0())), z);
            }
            kxa kxaVar = this.h;
            if (kxaVar != null) {
                if (z4 && q() && !n0() && h0(closestTab)) {
                    z3 = true;
                }
                kxaVar.Y(z3, z2);
            }
        }
    }

    public final void B0(int i, int i3, int i4, boolean z) {
        w();
        zta[] ztaVarArr = this.f1;
        ztaVarArr[i].a.clear();
        ztaVarArr[i].b[0].clear();
        ztaVarArr[i].b[1].clear();
        zta ztaVar = ztaVarArr[i];
        ztaVar.j[0] = i3;
        ztaVar.i[0] = false;
        ztaVar.l = false;
        ztaVar.m = i4;
        ztaVar.n = (ztaVar.c() - i4) - 1;
        zta ztaVar2 = ztaVarArr[i];
        if (ztaVar2.n < 0) {
            ztaVar2.n = 0;
        }
        ztaVar2.k = i3;
        ztaVar2.o = true;
        ztaVar2.g = false;
        ztaVar2.p++;
        gta Q = Q(i);
        if (Q != null && Q.h.getAdapter() != null) {
            Q.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        w();
        int i5 = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i5 >= gtaVarArr.length) {
                return;
            }
            gta gtaVar = gtaVarArr[i5];
            if (gtaVar.y == i) {
                gtaVar.s.g1(Math.min(ztaVarArr[i].c() - 1, ztaVarArr[i].m), 0);
            }
            i5++;
        }
    }

    public final hua B1(int i) {
        jua A1;
        if (i == 8) {
            return this.P;
        }
        if (i == 9) {
            return this.Q;
        }
        if (!z0(i) || (A1 = A1(i)) == null) {
            return null;
        }
        return A1.c;
    }

    public final void C() {
        float abs;
        float measuredWidth;
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[0];
        if (gtaVar == null || gtaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        pra praVar = this.M;
        if (praVar != null) {
            char c = (!m0(gtaVar.y) || gtaVarArr[0].y == 9) ? (char) 0 : (char) 1;
            if (c == (gtaVarArr[1].getVisibility() == 0 ? (!m0(gtaVarArr[1].y) || gtaVarArr[1].y == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = gtaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                praVar.setTranslationX(measuredWidth);
            } else {
                praVar.setTranslationX(gtaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(praVar.getTranslationX()) / praVar.getMeasuredWidth());
            }
            float f3 = 0.0f;
            for (int i = 0; i < gtaVarArr.length; i++) {
                if (gtaVarArr[i].getVisibility() == 0) {
                    tra traVar = gtaVarArr[i].h;
                    View childAt = traVar.getChildCount() == 0 ? null : traVar.getChildAt(0);
                    f3 += Utilities.l(1.0f - (gtaVarArr[i].getTranslationX() / gtaVarArr[i].getMeasuredWidth())) * (gtaVarArr[i].e() ? Math.max(-bm.M(48.0f), gtaVarArr[i].d() - traVar.getPaddingTop()) : (childAt == null ? -1 : RecyclerView.U(childAt)) == 0 ? childAt.getY() - traVar.getPaddingTop() : traVar.getChildCount() == 0 ? 0.0f : -bm.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f3) / bm.O(48.0f)));
            float V1 = bm.V1(0.9f, 1.0f, l);
            praVar.setAlpha(l);
            praVar.setScaleX(V1);
            praVar.setScaleY(V1);
            praVar.setTranslationY(this.y1 + f3);
            f = abs;
        }
        rm3 rm3Var = this.D0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(this.y1);
        }
        if (this.I1 != f) {
            this.I1 = f;
            invalidate();
        }
    }

    public final /* synthetic */ void C0(String str) {
        getStoriesController().q(this.Z0, str, new ira(this, (byte) 0));
    }

    public final int C1(gi9 gi9Var) {
        if (gi9Var == this.P) {
            return 8;
        }
        if (gi9Var == this.Q) {
            return 9;
        }
        for (jua juaVar : this.Y1.values()) {
            if (juaVar.c == gi9Var) {
                return juaVar.a;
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
        if (!this.W0) {
            return false;
        }
        boolean z = this.Y0;
        gta[] gtaVarArr = this.V;
        if (!z) {
            if (Math.abs(gtaVarArr[1].getTranslationX()) < 1.0f) {
                gtaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.X0 ? -1 : 1));
                gtaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.V0;
                if (animatorSet != null) {
                }
                this.W0 = false;
            }
            Z0(getTabProgress());
            return this.W0;
        }
        if (Math.abs(gtaVarArr[0].getTranslationX()) < 1.0f) {
            gtaVarArr[0].setTranslationX(0.0f);
            gtaVarArr[1].setTranslationX(gtaVarArr[0].getMeasuredWidth() * (this.X0 ? 1 : -1));
            animatorSet = this.V0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.V0 = null;
            }
            this.W0 = false;
        }
        Z0(getTabProgress());
        return this.W0;
    }

    public final void D0(TL_stories.StoryItem storyItem, shb shbVar) {
        getStoriesController().b(shbVar.a, this.Z0, storyItem);
        bm.h3(new qma((Object) this, (Object) shbVar, (byte) 4), 100L);
    }

    public final void D1(boolean z) {
        gta[] gtaVarArr;
        gta[] gtaVarArr2;
        t7 t7Var;
        ui9 ui9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        ui9 ui9Var2;
        int i;
        byte b;
        int i3;
        boolean z5;
        ui9 ui9Var3;
        int i4;
        int i5;
        boolean z6;
        ui9 ui9Var4;
        w();
        mra mraVar = this.L;
        if (mraVar != null) {
            mraVar.j();
        }
        int i6 = 0;
        while (true) {
            gtaVarArr = this.V;
            if (i6 >= gtaVarArr.length) {
                break;
            }
            gtaVarArr[i6].h.I0();
            i6++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gtaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = bm.M(O0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        gi9 adapter = gtaVarArr[z ? 1 : 0].h.getAdapter();
        gi9 gi9Var = this.P;
        m16 m16Var = this.O;
        if (adapter == gi9Var) {
            m16Var.h(null);
        }
        boolean z7 = this.J0;
        dxa dxaVar = this.f;
        ata ataVar = this.p1;
        a aVar = this.e;
        tta ttaVar = this.y;
        t7 t7Var2 = this.b0;
        int i7 = 100;
        if (z7 && this.I0) {
            gta gtaVar = gtaVarArr[z ? 1 : 0];
            if (gtaVar.f == null) {
                gtaVar.f = new ui9();
            }
            gta gtaVar2 = gtaVarArr[z ? 1 : 0];
            ui9 ui9Var5 = gtaVar2.f;
            wta wtaVar = this.I;
            eta etaVar = this.U;
            hta htaVar = this.S;
            hta htaVar2 = this.T;
            hta htaVar3 = this.R;
            if (z) {
                int i8 = gtaVar2.y;
                if (i8 != 0) {
                    ui9Var4 = ui9Var5;
                    if (i8 != 2 && i8 != 5 && i8 != 6 && (i8 != 7 || ataVar.X())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i9 = gtaVarArr[z ? 1 : 0].y;
                        if (i9 == 1) {
                            if (htaVar3 != null) {
                                htaVar3.G(obj, false);
                                if (adapter != htaVar3) {
                                    j1(adapter);
                                    gtaVarArr[z ? 1 : 0].h.setAdapter(htaVar3);
                                }
                            }
                        } else if (i9 == 3) {
                            if (htaVar2 != null) {
                                htaVar2.G(obj, false);
                                if (adapter != htaVar2) {
                                    j1(adapter);
                                    gtaVarArr[z ? 1 : 0].h.setAdapter(htaVar2);
                                }
                            }
                        } else if (i9 == 4) {
                            if (htaVar != null) {
                                htaVar.G(obj, false);
                                if (adapter != htaVar) {
                                    j1(adapter);
                                    gtaVarArr[z ? 1 : 0].h.setAdapter(htaVar);
                                }
                            }
                        } else if (i9 == 7) {
                            if (etaVar != null) {
                                etaVar.F(obj, false);
                                if (adapter != etaVar) {
                                    j1(adapter);
                                    gtaVarArr[z ? 1 : 0].h.setAdapter(etaVar);
                                }
                            }
                        } else if (i9 == 11) {
                            if (wtaVar != null) {
                                wtaVar.E(this.K0, obj);
                                if (adapter != wtaVar) {
                                    j1(adapter);
                                    gtaVarArr[z ? 1 : 0].h.setAdapter(wtaVar);
                                }
                            }
                        } else if (i9 == 15 && ttaVar != null && adapter != ttaVar) {
                            j1(adapter);
                            tra traVar = gtaVarArr[z ? 1 : 0].h;
                            ttaVar.r = traVar;
                            traVar.setAdapter(ttaVar);
                        }
                    }
                }
                this.J0 = false;
                fsa fsaVar = this.x0;
                if (fsaVar != null) {
                    fsaVar.g(false);
                }
                this.I0 = false;
                D1(true);
                return;
            }
            ui9Var4 = ui9Var5;
            if (gtaVar2.h != null) {
                int i10 = gtaVar2.y;
                if (i10 == 1) {
                    if (adapter != htaVar3) {
                        j1(adapter);
                        gtaVarArr[z ? 1 : 0].h.setAdapter(htaVar3);
                    }
                    htaVar3.f();
                } else if (i10 == 3) {
                    if (adapter != htaVar2) {
                        j1(adapter);
                        gtaVarArr[z ? 1 : 0].h.setAdapter(htaVar2);
                    }
                    htaVar2.f();
                } else if (i10 == 4) {
                    if (adapter != htaVar) {
                        j1(adapter);
                        gtaVarArr[z ? 1 : 0].h.setAdapter(htaVar);
                    }
                    htaVar.f();
                } else if (i10 == 7) {
                    if (adapter != etaVar) {
                        j1(adapter);
                        gtaVarArr[z ? 1 : 0].h.setAdapter(etaVar);
                    }
                    etaVar.f();
                } else if (i10 == 11) {
                    if (adapter != wtaVar) {
                        j1(adapter);
                        gtaVarArr[z ? 1 : 0].h.setAdapter(wtaVar);
                    }
                    wtaVar.f();
                }
            }
            gtaVarArr2 = gtaVarArr;
            t7Var = t7Var2;
            ui9Var3 = ui9Var4;
            b = 4;
            z4 = false;
            z5 = false;
            i3 = 8;
        } else {
            gta gtaVar3 = gtaVarArr[z ? 1 : 0];
            if (gtaVar3.e == null) {
                gtaVar3.e = new ui9();
            }
            gta gtaVar4 = gtaVarArr[z ? 1 : 0];
            ui9 ui9Var6 = gtaVar4.e;
            gtaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i11 = gtaVarArr[z ? 1 : 0].y;
            if (i11 == 8 || z0(i11)) {
                layoutParams.topMargin = bm.M(O0());
            }
            tra traVar2 = gtaVarArr[z ? 1 : 0].h;
            int paddingLeft = traVar2.getPaddingLeft();
            gta gtaVar5 = gtaVarArr[z ? 1 : 0];
            gtaVarArr2 = gtaVarArr;
            tra traVar3 = gtaVar5.h;
            int U = U(gtaVar5.y);
            traVar3.h3 = U;
            int paddingRight = gtaVarArr2[z ? 1 : 0].h.getPaddingRight();
            tra traVar4 = gtaVarArr2[z ? 1 : 0].h;
            int T = T(y0());
            traVar4.i3 = T;
            traVar2.setPadding(paddingLeft, U, paddingRight, T);
            int i12 = gtaVarArr2[z ? 1 : 0].y;
            int[] iArr = this.c1;
            gi9 gi9Var2 = this.s;
            zsa zsaVar = this.F;
            vta vtaVar = this.H;
            View view = this.K;
            rsa rsaVar = this.J;
            t7Var = t7Var2;
            zta[] ztaVarArr = this.f1;
            if (i12 == 0) {
                gi9 gi9Var3 = this.n;
                if (adapter != gi9Var3) {
                    j1(adapter);
                    gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var3);
                }
                int i13 = -bm.M(1.0f);
                layoutParams.rightMargin = i13;
                layoutParams.leftMargin = i13;
                zta ztaVar = ztaVarArr[0];
                boolean z8 = ztaVar.h && !ztaVar.e.isEmpty();
                i7 = iArr[0];
                gtaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.m0);
                ui9Var = ztaVarArr[0].t;
                z4 = z8;
                z2 = false;
            } else {
                if (i12 == 1) {
                    zta ztaVar2 = ztaVarArr[1];
                    z3 = ztaVar2.h && !ztaVar2.e.isEmpty();
                    if (adapter != gi9Var2) {
                        j1(adapter);
                        gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var2);
                    }
                } else if (i12 == 2) {
                    zta ztaVar3 = ztaVarArr[2];
                    z3 = ztaVar3.h && !ztaVar3.e.isEmpty();
                    gi9 gi9Var4 = this.w;
                    if (adapter != gi9Var4) {
                        j1(adapter);
                        gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var4);
                    }
                } else {
                    if (i12 == 3) {
                        gi9 gi9Var5 = this.r;
                        if (adapter != gi9Var5) {
                            j1(adapter);
                            gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var5);
                        }
                    } else if (i12 == 4) {
                        zta ztaVar4 = ztaVarArr[4];
                        z3 = ztaVar4.h && !ztaVar4.e.isEmpty();
                        gi9 gi9Var6 = this.x;
                        if (adapter != gi9Var6) {
                            j1(adapter);
                            gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var6);
                        }
                    } else {
                        if (i12 == 5) {
                            gi9 gi9Var7 = this.E;
                            if (adapter != gi9Var7) {
                                j1(adapter);
                                gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var7);
                            }
                        } else if (i12 == 15) {
                            if (adapter != ttaVar) {
                                j1(adapter);
                                tra traVar5 = gtaVarArr2[z ? 1 : 0].h;
                                ttaVar.r = traVar5;
                                traVar5.setAdapter(ttaVar);
                            }
                        } else if (i12 == 6) {
                            if (adapter != zsaVar) {
                                j1(adapter);
                                gtaVarArr2[z ? 1 : 0].h.setAdapter(zsaVar);
                            }
                        } else if (i12 == 7) {
                            gi9 gi9Var8 = this.N;
                            if (adapter != gi9Var8) {
                                j1(adapter);
                                gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var8);
                            }
                        } else if (m0(i12)) {
                            gi9 B1 = B1(gtaVarArr2[z ? 1 : 0].y);
                            if (adapter != B1) {
                                j1(adapter);
                                gtaVarArr2[z ? 1 : 0].h.setAdapter(B1);
                                gtaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            gta gtaVar6 = gtaVarArr2[z ? 1 : 0];
                            if (gtaVar6.y != 9) {
                                m16Var.h(gtaVar6.h);
                            }
                            i7 = iArr[1];
                        } else {
                            int i14 = gtaVarArr2[z ? 1 : 0].y;
                            if (i14 == 10) {
                                gi9 gi9Var9 = this.G;
                                if (adapter != gi9Var9) {
                                    j1(adapter);
                                    gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var9);
                                }
                            } else if (i14 == 11) {
                                if (adapter != vtaVar) {
                                    j1(adapter);
                                    gtaVarArr2[z ? 1 : 0].h.setAdapter(vtaVar);
                                    m16 m16Var2 = vtaVar.w;
                                    tra traVar6 = gtaVarArr2[z ? 1 : 0].h;
                                    vtaVar.s = traVar6;
                                    m16Var2.h(traVar6);
                                }
                                ui9Var = vtaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i14 == 12) {
                                if (adapter != null) {
                                    j1(adapter);
                                    gtaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (rsaVar.getParent() != gtaVarArr2[z ? 1 : 0]) {
                                    bm.F2(rsaVar);
                                    gtaVarArr2[z ? 1 : 0].addView(rsaVar, o6f.d(-1, -1.0f, xw7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    q1(bm.M(56.0f) + this.P1, rsaVar);
                                }
                            } else if (i14 == 13) {
                                if (adapter != null) {
                                    j1(adapter);
                                    gtaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != gtaVarArr2[z ? 1 : 0]) {
                                    bm.F2(view);
                                    gtaVarArr2[z ? 1 : 0].addView(view);
                                    q1(this.P1, view);
                                }
                            } else if (i14 == 14) {
                                if (adapter != null) {
                                    j1(adapter);
                                    gtaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (mraVar != null && mraVar.getParent() != gtaVarArr2[z ? 1 : 0]) {
                                    bm.F2(mraVar);
                                    gtaVarArr2[z ? 1 : 0].addView(mraVar);
                                    gtaVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        ui9Var = ui9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    ui9Var = ui9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                ui9Var = ui9Var6;
                z2 = true;
            }
            N1(gtaVarArr2[z ? 1 : 0]);
            if (z2) {
                gtaVarArr2[z ? 1 : 0].h.setSections(false);
                ui9Var2 = ui9Var;
            } else {
                tra traVar7 = gtaVarArr2[z ? 1 : 0].h;
                traVar7.getClass();
                ui9Var2 = ui9Var;
                r1c.l(traVar7, 20, p0c.c6, traVar7.o2);
                traVar7.U2 = false;
                traVar7.I2 = null;
                traVar7.J2 = null;
                traVar7.M2 = 0.0f;
                traVar7.N2 = null;
                traVar7.O2 = null;
                traVar7.K2 = null;
                nh9 nh9Var = traVar7.H2;
                if (nh9Var != null) {
                    traVar7.v0(nh9Var);
                    traVar7.H2 = null;
                }
                il0 il0Var = traVar7.S2;
                if (il0Var != null) {
                    traVar7.v0(il0Var);
                    traVar7.S2 = null;
                }
            }
            M1(gtaVarArr2[z ? 1 : 0]);
            gta gtaVar7 = gtaVarArr2[z ? 1 : 0];
            int i15 = gtaVar7.y;
            tra traVar8 = gtaVar7.h;
            if (i15 == 11) {
                traVar8.setItemAnimator(gtaVar7.d);
            } else {
                traVar8.setItemAnimator(null);
                if (vtaVar != null && gtaVarArr2[z ? 1 : 0].h == vtaVar.s) {
                    m16 m16Var3 = vtaVar.w;
                    vtaVar.s = null;
                    m16Var3.h(null);
                }
            }
            if (rsaVar != null && gtaVarArr2[z ? 1 : 0].y != 12 && rsaVar.getParent() == gtaVarArr2[z ? 1 : 0]) {
                rsaVar.a.onRemoveFromParent();
                gtaVarArr2[z ? 1 : 0].removeView(rsaVar);
            }
            if (view != null && gtaVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                gta gtaVar8 = gtaVarArr2[z ? 1 : 0];
                if (parent == gtaVar8) {
                    gtaVar8.removeView(view);
                }
            }
            if (mraVar != null && gtaVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = mraVar.getParent();
                gta gtaVar9 = gtaVarArr2[z ? 1 : 0];
                if (parent2 == gtaVar9) {
                    gtaVar9.removeView(mraVar);
                }
            }
            int i16 = gtaVarArr2[z ? 1 : 0].y;
            if (i16 != 0 && i16 != 11 && !m0(i16) && (i4 = gtaVarArr2[z ? 1 : 0].y) != 2 && i4 != 5 && i4 != 6 && ((i4 != 7 || ataVar.X()) && (i5 = gtaVarArr2[z ? 1 : 0].y) != 10 && i5 != 13 && i5 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (!(dxaVar != null ? dxaVar.N : aVar.o0)) {
                            if (q()) {
                                this.l0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                setSearchItemVisibility(y0() ? 8 : 4);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.c0 = W(f);
                            P1(1.0f - f);
                            z6 = false;
                        }
                    }
                    z6 = false;
                    this.l0 = (byte) 0;
                    this.c0 = 1.0f;
                } else {
                    z6 = false;
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (q()) {
                            this.l0 = (byte) 0;
                            this.c0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            setSearchItemVisibility(y0() ? 8 : 4);
                            this.c0 = 0.0f;
                        }
                    }
                }
                L1(z6);
            } else if (z) {
                this.l0 = (byte) 2;
            } else {
                this.l0 = (byte) 0;
                if (t7Var != null) {
                    setSearchItemVisibility((y0() || this.J0) ? 8 : 4);
                }
            }
            int i17 = gtaVarArr2[z ? 1 : 0].y;
            if (i17 == 6) {
                if (!zsaVar.e && !zsaVar.h && zsaVar.d.isEmpty()) {
                    zsaVar.E(0L);
                }
            } else if (i17 != 7) {
                if (m0(i17)) {
                    hua B12 = B1(gtaVarArr2[z ? 1 : 0].y);
                    if (B12 != null) {
                        rhb rhbVar = B12.s;
                        B12.Q();
                        gtaVarArr2[z ? 1 : 0].r.e(rhbVar != null && (rhbVar.k() || (f0() && rhbVar.g() > 0)), z);
                        z4 = (rhbVar == null || rhbVar.g() <= 0 || w0()) ? false : true;
                    }
                } else {
                    int i18 = gtaVarArr2[z ? 1 : 0].y;
                    if (i18 != 10 && i18 != 11 && i18 != 12 && i18 != 13 && i18 != 14) {
                        if (i18 == 15) {
                            i18 = 8;
                        }
                        zta ztaVar5 = ztaVarArr[i18];
                        if (!ztaVar5.g && !ztaVar5.i[0] && ztaVar5.a.isEmpty()) {
                            ztaVarArr[i18].g = true;
                            gi9Var2.f();
                            if (i18 == 0) {
                                byte b2 = ztaVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.h1;
                                eVar.getMediaDataController().R0(this.Z0, 50, 0, 0, i, this.d, 1, eVar.getClassGuid(), ztaVarArr[i].p, null, null);
                            }
                            i = i18;
                            e eVar2 = this.h1;
                            eVar2.getMediaDataController().R0(this.Z0, 50, 0, 0, i, this.d, 1, eVar2.getClassGuid(), ztaVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i19 = gtaVarArr2[z ? 1 : 0].y;
            if (i19 == 8 || z0(i19)) {
                b = 4;
                gta gtaVar10 = gtaVarArr2[z ? 1 : 0];
                dsa dsaVar = gtaVar10.r;
                boolean z0 = z0(gtaVar10.y);
                int y1 = y1(gtaVarArr2[z ? 1 : 0].y);
                mf0 mf0Var = dsaVar.b;
                l61 l61Var = dsaVar.f;
                mf0Var.setVisibility((z0 || x0() || o0()) ? 8 : 0);
                if (z0) {
                    l61Var.setVisibility(0);
                    l61Var.h(wi6.M0(2131744286, null), false);
                    i3 = 8;
                } else if (x0()) {
                    i3 = 8;
                    l61Var.setVisibility(8);
                } else {
                    i3 = 8;
                    dsaVar.setStickerType(11);
                    l61Var.setVisibility(!w0() ? 0 : 8);
                    l61Var.h(g(), false);
                }
                j1b j1bVar = dsaVar.d;
                if (z0) {
                    j1bVar.setText(wi6.M0(2131744264, null));
                    dsaVar.e.setText(wi6.M0(2131744265, null));
                } else {
                    j1bVar.setText(wi6.M0(!w0() ? y0() ? 2131747773 : 2131747744 : 2131747801, null));
                    dsaVar.e.setText(y0() ? wi6.M0(2131747745, null) : "");
                }
                l61Var.setOnClickListener(new i49(this, z0, y1, (byte) 1));
            } else {
                gta gtaVar11 = gtaVarArr2[z ? 1 : 0];
                if (gtaVar11.y == 9) {
                    if (x0()) {
                        gtaVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        gtaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        gtaVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        gtaVarArr2[z ? 1 : 0].r.setStickerType(11);
                        gtaVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        gtaVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    gtaVarArr2[z ? 1 : 0].r.d.setText(wi6.M0(2131747843, null));
                    gtaVarArr2[z ? 1 : 0].r.e.setText(y0() ? wi6.M0(2131747844, null) : "");
                    b = 4;
                    gtaVarArr2[z ? 1 : 0].r.f.setOnClickListener(new pqa(this, b));
                    i3 = 8;
                } else {
                    b = 4;
                    gtaVar11.r.b.setVisibility(0);
                    gtaVarArr2[z ? 1 : 0].r.setStickerType(1);
                    gtaVarArr2[z ? 1 : 0].r.d.setText(wi6.M0(2131747764, null));
                    gtaVarArr2[z ? 1 : 0].r.e.setText(wi6.M0(2131745397, null));
                    i3 = 8;
                    gtaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            }
            z5 = false;
            gtaVarArr2[z ? 1 : 0].h.setVisibility(0);
            ui9Var3 = ui9Var2;
        }
        int i20 = i7;
        gta gtaVar12 = gtaVarArr2[z ? 1 : 0];
        gtaVar12.b = z4;
        H1(gtaVar12, z5);
        gtaVarArr2[z ? 1 : 0].s.x1(i20);
        gtaVarArr2[z ? 1 : 0].h.e0();
        if (ui9Var3 != null) {
            gtaVarArr2[z ? 1 : 0].h.setRecycledViewPool(ui9Var3);
        }
        if (this.l0 == 2) {
            if (dxaVar != null ? dxaVar.N : aVar.o0) {
                this.n0 = true;
                if (dxaVar != null) {
                    dxaVar.w(true);
                } else {
                    aVar.r(true);
                }
                this.l0 = (byte) 0;
                this.c0 = 0.0f;
                if (t7Var != null) {
                    setSearchItemVisibility(y0() ? i3 : b);
                }
                L1(false);
            }
        }
    }

    public final boolean E(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.o1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.P0;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.Q0 = 0;
        P0(sparseArrayArr[0]);
        lra lraVar = this.K;
        if (lraVar != null) {
            lraVar.h();
            lraVar.j();
        }
        r1(false);
        O1(z);
        vta vtaVar = this.H;
        if (vtaVar != null) {
            vtaVar.x.clear();
        }
        return true;
    }

    public final /* synthetic */ void E0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.Z0, str, new co9(this, storyItem, (byte) 11));
    }

    public final void E1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.u1) {
            return;
        }
        if (c8Var2.getCheckView().a.q || !c8Var.getCheckView().a.q) {
            c8Var.setChecked(!c8Var.getCheckView().a.q);
            runnable.run();
        } else {
            float f = -this.e1;
            this.e1 = f;
            bm.E3(f, c8Var, null);
        }
    }

    public final t7 F(Context context, int i, int i3, String str) {
        t7 t7Var;
        dxa dxaVar = this.f;
        if (dxaVar != null) {
            t7Var = dxaVar.A().a(i, i3);
        } else {
            int i4 = p0c.t8;
            int d0 = d0(i4);
            int i5 = p0c.s8;
            t7 t7Var2 = new t7(context, null, d0, d0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.p0.addView(t7Var2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
            this.B0.add(t7Var2);
            fd9 iconView = t7Var2.getIconView();
            k0c k0cVar = this.r1;
            if (iconView != null) {
                r1c.s(t7Var2.getIconView(), i5, k0cVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                n1c M = r1c.M(i4);
                t7Var2.setBackground(background);
                r1c.j(t7Var2, background, null, M, k0cVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void F0(HashSet hashSet, TL_stories.StoryItem storyItem, g16 g16Var, shb shbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(shbVar.a));
        long j = this.Z0;
        if (contains) {
            getStoriesController().b(shbVar.a, j, storyItem);
            a0 = wi6.a0(null, null, 2131744212, shbVar.b);
        } else {
            yhb storiesController = getStoriesController();
            int i = shbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = wi6.a0(null, null, 2131743972, shbVar.b);
        }
        j41.b0(this.h1).Q(R.raw.contact_check, 36, bm.W2(a0)).j();
        g16Var.v();
    }

    public final void F1() {
        if (this.f == null) {
            try {
                int d0 = d0(p0c.s8);
                int d02 = d0(p0c.t8);
                if (d0 == this.d2 && d02 == this.e2) {
                    return;
                }
                this.d2 = d0;
                this.e2 = d02;
                t7[] t7VarArr = {this.i0, this.h0, this.j0, this.k0, this.W};
                for (int i = 0; i < 5; i++) {
                    t7 t7Var = t7VarArr[i];
                    if (t7Var != null) {
                        t7Var.setIconColor(d0);
                        if (t7Var.getBackground() != null) {
                            p0c.F1(t7Var.getBackground(), d02, true);
                        }
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final /* synthetic */ void G0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.Z0, storyItem);
    }

    public final void G1() {
        tra traVar;
        int i = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i >= gtaVarArr.length) {
                eua euaVar = this.n;
                if (euaVar != null) {
                    euaVar.f();
                }
                xta xtaVar = this.s;
                if (xtaVar != null) {
                    xtaVar.f();
                }
                xta xtaVar2 = this.w;
                if (xtaVar2 != null) {
                    xtaVar2.f();
                }
                yta ytaVar = this.r;
                if (ytaVar != null) {
                    ytaVar.X(false);
                }
                xta xtaVar3 = this.x;
                if (xtaVar3 != null) {
                    xtaVar3.f();
                }
                tta ttaVar = this.y;
                if (ttaVar != null) {
                    ttaVar.f();
                }
                bta btaVar = this.E;
                if (btaVar != null) {
                    btaVar.f();
                }
                tsa tsaVar = this.P;
                if (tsaVar != null) {
                    tsaVar.f();
                }
                Iterator it = this.Y1.values().iterator();
                while (it.hasNext()) {
                    ((jua) it.next()).c.f();
                }
                return;
            }
            gta gtaVar = gtaVarArr[i];
            if (gtaVar != null && (traVar = gtaVar.h) != null && traVar.g0()) {
                post(new qqa(this, (byte) 13));
                return;
            }
            i++;
        }
    }

    public final hsa H(Context context) {
        hsa hsaVar = new hsa(this, context, this.r1);
        int i = this.M0;
        if (i != -1) {
            hsaVar.setInitialTabId(i);
            this.M0 = -1;
        }
        hsaVar.c0 = (short) 320;
        int i3 = p0c.oi;
        int i4 = p0c.ni;
        hsaVar.M = i3;
        hsaVar.N = i4;
        hsaVar.updateColors();
        hsaVar.setUseMinimalWidth(true);
        hsaVar.setDelegate(new isa(this));
        return hsaVar;
    }

    public final void H0(int i, TL_stories.StoryItem storyItem, String str) {
        b29 b29Var = new b29((Object) this, i, (Object) storyItem, (byte) 10);
        yhb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.Z0, arrayList);
        j41.b0(this.h1).K(R.raw.chats_archived, bm.W2(wi6.G(1, "StoryRemovedFromAlbumTitle", str)), wi6.M0(2131743362, null), b29Var).j();
    }

    public final void H1(gta gtaVar, boolean z) {
        boolean z2 = gtaVar.b && this.a && !gtaVar.e();
        ih9 fastScroll = gtaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = gtaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            gtaVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<ih9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new xk4(fastScroll));
                gtaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<ih9, Float>) property, fastScroll.getAlpha(), 1.0f);
            gtaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public boolean I() {
        return this instanceof ol5;
    }

    public final /* synthetic */ void I0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.Z0, new ArrayList(Collections.singletonList(storyItem)), false, null);
        j41.b0(this.h1).G(R.raw.chats_archived, 5000, wi6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void I1() {
        t7 t7Var = this.h0;
        if (t7Var != null) {
            boolean z = this.h1.getMessagesController().F2(this.Z0) || g0();
            t7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (t7Var.getBackground() != null) {
                    t7Var.setBackground(null);
                }
            } else if (t7Var.getBackground() == null) {
                int i = p0c.t8;
                tx9 d0 = p0c.d0(d0(i), 5, -1);
                n1c M = r1c.M(i);
                t7Var.setBackground(d0);
                r1c.j(t7Var, d0, null, M, this.r1);
            }
        }
    }

    public final void J() {
        mra mraVar = this.L;
        if (mraVar != null && mraVar.h()) {
            x49 currentPage = mraVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            mraVar.m(false, false);
        }
        pra praVar = this.M;
        if (praVar == null || !praVar.f) {
            return;
        }
        w1(false);
    }

    public final /* synthetic */ void J0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void J1() {
        mra mraVar = this.L;
        if (mraVar != null) {
            int M = bm.M(48.0f) + this.P1;
            rm3 rm3Var = this.D0;
            mraVar.setPaddingTop(M + (rm3Var != null ? (int) rm3Var.c(bm.M(7.0f)) : 0));
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        gta[] gtaVarArr = this.V;
        motionEvent.offsetLocation(x - gtaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - gtaVarArr[0].getY()) - gtaVarArr[0].h.getFastScroll().getY());
        return gtaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(int i, long j) {
        nhb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        shb shbVar = (shb) A.h.remove(c);
        TLMethod_stories_deleteAlbum tLMethod_stories_deleteAlbum = new TLMethod_stories_deleteAlbum();
        tLMethod_stories_deleteAlbum.peer = pk7.u1(i3).l1(A.b);
        tLMethod_stories_deleteAlbum.album_id = shbVar.a;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_stories_deleteAlbum, null);
        A.g(true);
    }

    public final boolean L(int i) {
        zta[] ztaVarArr = this.g1.n;
        if (ztaVarArr == null) {
            return false;
        }
        zta[] ztaVarArr2 = this.f1;
        if (i == 0) {
            zta ztaVar = ztaVarArr2[i];
            if (!ztaVar.h) {
                int[] iArr = ztaVar.f;
                int[] iArr2 = ztaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = ztaVarArr2[i].f;
            int[] iArr4 = ztaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        ztaVarArr2[i].a.addAll(ztaVarArr[i].a);
        ztaVarArr2[i].c.addAll(ztaVarArr[i].c);
        for (Map.Entry entry : ztaVarArr[i].d.entrySet()) {
            ztaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            ztaVarArr2[i].b[i3] = ztaVarArr[i].b[i3].clone();
            zta ztaVar2 = ztaVarArr2[i];
            int[] iArr5 = ztaVar2.j;
            zta ztaVar3 = ztaVarArr[i];
            iArr5[i3] = ztaVar3.j[i3];
            ztaVar2.i[i3] = ztaVar3.i[i3];
        }
        ztaVarArr2[i].e.addAll(ztaVarArr[i].e);
        return !ztaVarArr[i].a.isEmpty();
    }

    public final void L0(int i, String str, long j) {
        nhb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((shb) A.h.get(c)).b = str;
        TLMethod_stories_updateAlbum tLMethod_stories_updateAlbum = new TLMethod_stories_updateAlbum();
        tLMethod_stories_updateAlbum.peer = pk7.u1(i3).l1(A.b);
        tLMethod_stories_updateAlbum.album_id = i;
        tLMethod_stories_updateAlbum.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_stories_updateAlbum, null);
        A.g(true);
    }

    public final void L1(boolean z) {
        mra mraVar;
        pra praVar;
        B(true, true);
        fd9 fd9Var = this.g0;
        if (fd9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.J0 && (((mraVar = this.L) == null || !mraVar.h()) && ((praVar = this.M) == null || !praVar.f))) {
            f = Utilities.i(this.c0 + this.d0, 1.0f, 0.0f);
        }
        fd9Var.setAlpha(f);
        if (z) {
            m(V(1.0f) > 0.5f);
        } else if (this.l0 == 2) {
            m(this.d0 > 0.1f);
        } else {
            m(this.c0 < 0.1f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v4 */
    public final boolean M(int i, jta jtaVar) {
        final ?? r14;
        jta jtaVar2;
        jta jtaVar3;
        rhb rhbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        lra lraVar;
        lra lraVar2;
        ?? r11;
        byte b;
        String str;
        c8 c8Var;
        boolean z;
        jta jtaVar4;
        c8 c8Var2;
        c8 c8Var3;
        jua A1;
        boolean m0 = m0(i);
        e eVar = this.h1;
        int currentAccount = eVar.getCurrentAccount();
        pk7 u1 = pk7.u1(currentAccount);
        long j = this.Z0;
        TLRPC.User Z1 = u1.Z1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b2 = 3;
        byte b3 = 2;
        final byte b4 = 0;
        if (z0(i) && h && (A1 = A1(i)) != null) {
            int i3 = A1.b;
            jtaVar.m2(R.drawable.menu_add_stories, new uqa(this, i3, b4), wi6.M0(2131744279, null), false, true);
            h(jtaVar, eVar, this.Z0, i3);
            jtaVar.m2(R.drawable.tabs_reorder, new uqa(this, i3, b3), wi6.M0(2131744271, null), false, true);
            jtaVar.m2(R.drawable.msg_delete, new uqa(this, i3, b2), wi6.M0(2131744277, null), true, true);
            jtaVar.I0();
            i(jtaVar);
            return true;
        }
        byte b5 = 11;
        byte b6 = 8;
        if (i == 14) {
            mra mraVar = this.L;
            if (mraVar != null) {
                x49 currentPage = mraVar.getCurrentPage();
                r8b r8bVar = currentPage == null ? null : currentPage.e;
                if (r8bVar != null) {
                    long j3 = mraVar.c;
                    int i4 = mraVar.b;
                    boolean w = j3 == znc.h(i4).e() ? true : j3 >= 0 ? false : bf2.w(5, pk7.u1(i4).M0(Long.valueOf(-j3)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (r8bVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = jtaVar.m2(R.drawable.menu_sort_value, new qma(r8bVar, runnableArr, b2), wi6.M0(2131750109, null), false, false);
                        z = true;
                    }
                    if (mraVar.b()) {
                        jtaVar.m2(R.drawable.menu_folder_add, new qqa(this, b5), wi6.M0(2131750010, str), false, true);
                        z = true;
                    }
                    if (mraVar.e.h()) {
                        if (!r8bVar.i().isEmpty() || currentPage.d) {
                            jtaVar.m2(R.drawable.tabs_reorder, new qqa(this, (byte) 12), wi6.M0(2131749944, str), false, true);
                            jtaVar4 = jtaVar;
                        } else {
                            jtaVar4 = jtaVar;
                        }
                        z = true;
                    } else {
                        jtaVar4 = jtaVar;
                    }
                    if (z) {
                        jtaVar4.I0();
                    }
                    c8 M02 = jtaVar4.M0(wi6.M0(2131750107, str));
                    c8 M03 = jtaVar4.M0(wi6.M0(2131750111, str));
                    c8 M04 = jtaVar4.M0(wi6.M0(2131750106, str));
                    c8 M05 = jtaVar4.M0(wi6.M0(2131750108, str));
                    if (w) {
                        jtaVar4.I0();
                        c8 M06 = jtaVar4.M0(wi6.M0(2131750113, str));
                        c8Var3 = jtaVar4.M0(wi6.M0(2131750112, str));
                        c8Var2 = M06;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    r8b r8bVar2 = r8bVar;
                    bda bdaVar = new bda(c8Var, r8bVar2, M02, M03, M04, M05, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = bdaVar;
                    bdaVar.run();
                    b59.l(M02, r8bVar2, runnableArr[0], 1);
                    b59.l(M03, r8bVar2, runnableArr[0], 2);
                    b59.l(M04, r8bVar2, runnableArr[0], 4);
                    b59.l(M05, r8bVar2, runnableArr[0], 8);
                    if (w) {
                        b59.l(c8Var4, r8bVar2, runnableArr[0], 256);
                        b59.l(c8Var5, r8bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || Z1 == null || !Z1.bot || !Z1.bot_has_main_app || !Z1.bot_can_edit || (lraVar = this.K) == null) {
            if (i == 11) {
                jtaVar.m2(R.drawable.msg_discussion, new qqa(this, b6), wi6.M0(2131745454, null), false, true);
                jtaVar.I0();
                jtaVar.m2(R.drawable.msg_home, new qqa(this, (byte) 9), wi6.M0(2131754383, null), false, true);
                jtaVar.m2(R.drawable.msg_delete, new qqa(this, (byte) 10), wi6.M0(2131751546, null), false, true);
                return true;
            }
            if ((i == 8 || z0(i)) && h) {
                r14 = 1;
                jtaVar2 = jtaVar;
                jtaVar2.m2(R.drawable.menu_album_add, new qqa(this, (byte) 2), wi6.M0(2131744288, null), false, true);
                jtaVar2.I0();
            } else {
                jtaVar2 = jtaVar;
                r14 = 1;
            }
            i(jtaVar2);
            if (qi3.B(j)) {
                return r14;
            }
            if (Z1 != null && Z1.bot) {
                return r14;
            }
            jtaVar2.m2(R.drawable.msg_calendar2, new uqa(this, i, r14), wi6.M0(2131752617, null), false, true);
            if (this.T0 == null || y0() || (M0 = pk7.u1(currentAccount).M0(Long.valueOf(this.T0.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                jtaVar3 = jtaVar;
            } else {
                jtaVar3 = jtaVar;
                jtaVar3.m2(R.drawable.msg_archive, new qqa(this, b2), wi6.M0(2131747403, null), false, true);
            }
            zta[] ztaVarArr = this.f1;
            if (!m0) {
                zta ztaVar = ztaVarArr[0];
                if (!ztaVar.s || !ztaVar.r) {
                    boolean[] zArr = ztaVar.i;
                    if (zArr[0] && zArr[r14] && ztaVar.l) {
                        return r14;
                    }
                }
            }
            jtaVar3.I0();
            final c8 M07 = jtaVar3.M0(wi6.M0(2131748322, null));
            final c8 M08 = jtaVar3.M0(wi6.M0(2131748321, null));
            if (!m0) {
                byte b7 = ztaVarArr[0].q;
                M07.setChecked((b7 == 0 || b7 == r14) ? r14 : false);
                byte b8 = ztaVarArr[0].q;
                M08.setChecked((b8 == 0 || b8 == 2) ? r14 : false);
                M07.setOnClickListener(new View.OnClickListener(this) { // from class: wqa
                    public final /* synthetic */ kua b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b9 = b4;
                        final c8 c8Var6 = M08;
                        final c8 c8Var7 = M07;
                        final kua kuaVar = this.b;
                        switch (b9) {
                            case 0:
                                final byte b10 = 0;
                                kuaVar.E1(c8Var7, c8Var6, new Runnable() { // from class: zqa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b11 = b10;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        kua kuaVar2 = kuaVar;
                                        switch (b11) {
                                            case 0:
                                                kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                kuaVar2.y();
                                                break;
                                            default:
                                                kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                kuaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b11 = 1;
                                kuaVar.E1(c8Var7, c8Var6, new Runnable() { // from class: zqa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b112 = b11;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        kua kuaVar2 = kuaVar;
                                        switch (b112) {
                                            case 0:
                                                kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                kuaVar2.y();
                                                break;
                                            default:
                                                kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                kuaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                M08.setOnClickListener(new View.OnClickListener(this) { // from class: wqa
                    public final /* synthetic */ kua b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b9 = r14;
                        final c8 c8Var6 = M07;
                        final c8 c8Var7 = M08;
                        final kua kuaVar = this.b;
                        switch (b9) {
                            case 0:
                                final byte b10 = 0;
                                kuaVar.E1(c8Var7, c8Var6, new Runnable() { // from class: zqa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b112 = b10;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        kua kuaVar2 = kuaVar;
                                        switch (b112) {
                                            case 0:
                                                kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                kuaVar2.y();
                                                break;
                                            default:
                                                kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                kuaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b11 = 1;
                                kuaVar.E1(c8Var7, c8Var6, new Runnable() { // from class: zqa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b112 = b11;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        kua kuaVar2 = kuaVar;
                                        switch (b112) {
                                            case 0:
                                                kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                kuaVar2.y();
                                                break;
                                            default:
                                                kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                kuaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return r14;
            }
            final hua B1 = B1(i);
            if (B1 != null && (rhbVar = B1.s) != null) {
                M07.setChecked(rhbVar.n);
                M08.setChecked(B1.s.o);
            }
            final byte b9 = 0;
            M07.setOnClickListener(new View.OnClickListener(this) { // from class: vqa
                public final /* synthetic */ kua b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b10 = b9;
                    final hua huaVar = B1;
                    final c8 c8Var6 = M08;
                    final c8 c8Var7 = M07;
                    kua kuaVar = this.b;
                    switch (b10) {
                        case 0:
                            final byte b11 = 0;
                            kuaVar.E1(c8Var7, c8Var6, new Runnable() { // from class: xqa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rhb rhbVar2;
                                    rhb rhbVar3;
                                    byte b12 = b11;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    hua huaVar2 = huaVar;
                                    switch (b12) {
                                        case 0:
                                            if (huaVar2 != null && (rhbVar2 = huaVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                rhbVar2.n = z2;
                                                rhbVar2.o = z3;
                                                rhbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (huaVar2 != null && (rhbVar3 = huaVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                rhbVar3.n = z4;
                                                rhbVar3.o = z5;
                                                rhbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b12 = 1;
                            kuaVar.E1(c8Var7, c8Var6, new Runnable() { // from class: xqa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rhb rhbVar2;
                                    rhb rhbVar3;
                                    byte b122 = b12;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    hua huaVar2 = huaVar;
                                    switch (b122) {
                                        case 0:
                                            if (huaVar2 != null && (rhbVar2 = huaVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                rhbVar2.n = z2;
                                                rhbVar2.o = z3;
                                                rhbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (huaVar2 != null && (rhbVar3 = huaVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                rhbVar3.n = z4;
                                                rhbVar3.o = z5;
                                                rhbVar3.d(true);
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
            M08.setOnClickListener(new View.OnClickListener(this) { // from class: vqa
                public final /* synthetic */ kua b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b102 = b10;
                    final hua huaVar = B1;
                    final c8 c8Var6 = M07;
                    final c8 c8Var7 = M08;
                    kua kuaVar = this.b;
                    switch (b102) {
                        case 0:
                            final byte b11 = 0;
                            kuaVar.E1(c8Var7, c8Var6, new Runnable() { // from class: xqa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rhb rhbVar2;
                                    rhb rhbVar3;
                                    byte b122 = b11;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    hua huaVar2 = huaVar;
                                    switch (b122) {
                                        case 0:
                                            if (huaVar2 != null && (rhbVar2 = huaVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                rhbVar2.n = z2;
                                                rhbVar2.o = z3;
                                                rhbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (huaVar2 != null && (rhbVar3 = huaVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                rhbVar3.n = z4;
                                                rhbVar3.o = z5;
                                                rhbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b12 = 1;
                            kuaVar.E1(c8Var7, c8Var6, new Runnable() { // from class: xqa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rhb rhbVar2;
                                    rhb rhbVar3;
                                    byte b122 = b12;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    hua huaVar2 = huaVar;
                                    switch (b122) {
                                        case 0:
                                            if (huaVar2 != null && (rhbVar2 = huaVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                rhbVar2.n = z2;
                                                rhbVar2.o = z3;
                                                rhbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (huaVar2 != null && (rhbVar3 = huaVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                rhbVar3.n = z4;
                                                rhbVar3.o = z5;
                                                rhbVar3.d(true);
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
            return r14;
        }
        int itemsCount = lraVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().n4.H2.f()) {
            r11 = 0;
            lraVar2 = lraVar;
            b = 5;
            jtaVar.m2(R.drawable.msg_addbot, new qqa(this, (byte) 4), wi6.M0(2131746309, null), false, true);
        } else {
            lraVar2 = lraVar;
            r11 = 0;
            b = 5;
        }
        if (itemsCount > 1 && !lraVar2.d()) {
            jtaVar.m2(R.drawable.tabs_reorder, new qqa(this, b), wi6.M0(2131746282, r11), false, true);
        }
        if (itemsCount > 0) {
            jtaVar.m2(R.drawable.msg_select, new qqa(this, (byte) 6), wi6.M0(lraVar2.d() ? 2131746280 : 2131746281, r11), false, true);
        }
        if (!TextUtils.isEmpty(lraVar2.getCurrentLang())) {
            jtaVar.m2(R.drawable.msg_delete, new qqa(this, (byte) 7), wi6.a0(r11, r11, 2131746283, qgc.G0(lraVar2.getCurrentLang(), r11, r11)), true, true);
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
            int i3 = f2[i];
            zta[] ztaVarArr = this.f1;
            if (ztaVarArr[i3].h && !z) {
                return;
            }
            long j3 = this.Z0;
            if (qi3.B(j3)) {
                return;
            }
            ztaVarArr[i3].h = false;
            TLMethod_messages_getSearchResultsPositions tLMethod_messages_getSearchResultsPositions = new TLMethod_messages_getSearchResultsPositions();
            byte b = 2;
            if (i3 == 0) {
                byte b2 = ztaVarArr[i3].q;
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
            e eVar = this.h1;
            tLMethod_messages_getSearchResultsPositions.peer = eVar.getMessagesController().l1(j3);
            if (j != 0 && eVar.getUserConfig().e() == j3) {
                tLMethod_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().l1(j);
            }
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tLMethod_messages_getSearchResultsPositions, new dv6(this, ztaVarArr[i3].p, i3, b)), eVar.getClassGuid());
        }
    }

    public final void M1(gta gtaVar) {
        boolean h1 = gtaVar.h.h1();
        if (h1) {
            gtaVar.h.setSectionsDrawBackground(this.O1);
        }
        gtaVar.setDrawPageBackground((!this.O1 || h1 || gtaVar.y == 15) ? false : true);
        if (gtaVar.y != 15) {
            gtaVar.setClipToOutline(false);
            gtaVar.setBackground(null);
            gtaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = gtaVar.P;
        if (drawable == null) {
            drawable = gtaVar.getBackground();
        }
        Drawable d = cx8.d(drawable, this.h1.getCurrentAccount(), this.Z0, p0c.I.o());
        if (this.O1) {
            gtaVar.setBackground(null);
            gtaVar.setClipToOutline(false);
            gtaVar.setWallpaper(d);
        } else {
            gtaVar.setWallpaper(null);
            gtaVar.setBackground(d);
            gtaVar.setOutlineProvider(new sj((byte) 17));
            gtaVar.setClipToOutline(true);
        }
    }

    public final void N(int i, bi9 bi9Var, boolean z) {
        kta ktaVar;
        ArrayList arrayList = this.f1[i].e;
        int K0 = ((cc6) bi9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    ktaVar = null;
                    break;
                } else {
                    if (K0 <= ((kta) arrayList.get(i3)).b) {
                        ktaVar = (kta) arrayList.get(i3);
                        break;
                    }
                    i3++;
                }
            }
            if (ktaVar == null) {
                ktaVar = (kta) o40.h(1, arrayList);
            }
            if (ktaVar != null) {
                B0(i, ktaVar.d, ktaVar.b + 1, z);
            }
        }
    }

    public final void N0(int i) {
        int i3;
        int i4 = 2;
        zta[] ztaVarArr = this.f1;
        if (i == 0) {
            byte b = ztaVarArr[0].q;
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
        ztaVarArr[i].g = true;
        e eVar = this.h1;
        eVar.getMediaDataController().R0(this.Z0, 50, 0, ztaVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), ztaVarArr[i].p, null, null);
    }

    public final void N1(gta gtaVar) {
        int i = gtaVar.y;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f3 = (z ? 8 : 12) + 48;
        float f4 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = o6f.d(-1, -1.0f, xw7.D1, f, f3, f4, f4);
        d.topMargin = Y(gtaVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = gtaVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        gtaVar.n.setLayoutParams(d);
    }

    public final void O(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (bm.S1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
                this.o0.setTextSize(20);
            } else {
                this.o0.setTextSize(18);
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
            gta[] gtaVarArr = this.V;
            if (i >= gtaVarArr.length) {
                return;
            }
            int childCount = gtaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = gtaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof jqa) {
                    ((jqa) childAt).b(false, z);
                } else if (childAt instanceof nua) {
                    ((nua) childAt).j(false, z);
                } else if (childAt instanceof mqa) {
                    ((mqa) childAt).f(false, z);
                } else if (childAt instanceof fqa) {
                    ((fqa) childAt).e(false, z);
                } else if (childAt instanceof jz2) {
                    ((jz2) childAt).c(false, z);
                } else if (childAt instanceof ii3) {
                    ((ii3) childAt).b0(false, z);
                }
            }
            i++;
        }
    }

    public final String P(boolean z) {
        int i;
        int i3;
        TLRPC.MessageMedia messageMedia;
        lra lraVar;
        if (!o0()) {
            return wi6.M0(2131752992, null);
        }
        if (z && (lraVar = this.K) != null) {
            return lraVar.getBotPreviewsSubtitle();
        }
        tsa tsaVar = this.P;
        if (tsaVar == null || tsaVar.s == null) {
            i = 0;
            i3 = 0;
        } else {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < tsaVar.s.i.size(); i4++) {
                fc7 fc7Var = (fc7) tsaVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = fc7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (fc7.U4(messageMedia.document)) {
                        i3++;
                    } else if (fc7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i3 == 0) {
            return wi6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(wi6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(wi6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void P1(float f) {
        t7 t7Var = this.a0;
        if (t7Var == null) {
            return;
        }
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[1];
        float f3 = 0.0f;
        if (gtaVar != null && gtaVar.y == 11) {
            f3 = 0.0f + f;
        }
        gta gtaVar2 = gtaVarArr[0];
        if (gtaVar2 != null && gtaVar2.y == 11) {
            f3 += 1.0f - f;
        }
        t7Var.setAlpha(f3);
        float f4 = (0.15f * f3) + 0.85f;
        t7Var.setScaleX(f4);
        t7Var.setScaleY(f4);
        t7Var.setVisibility(f3 <= 0.01f ? 8 : 0);
    }

    public final gta Q(int i) {
        int i3 = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i3 >= gtaVarArr.length) {
                return null;
            }
            gta gtaVar = gtaVarArr[i3];
            if (gtaVar != null && gtaVar.y == i) {
                return gtaVar;
            }
            i3++;
        }
    }

    public final void Q1() {
        t7 t7Var = this.a0;
        if (t7Var == null) {
            return;
        }
        gta gtaVar = this.V[1];
        byte b = 0;
        boolean z = gtaVar != null && gtaVar.y == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new ara(this, z, b)).setDuration(420L).setInterpolator(a73.h).start();
    }

    public final void R0() {
        rhb rhbVar;
        rhb rhbVar2;
        this.t1.a();
        tsa tsaVar = this.P;
        if (tsaVar != null && (rhbVar2 = tsaVar.s) != null && rhbVar2 != null) {
            rhbVar2.z(tsaVar.w);
        }
        vsa vsaVar = this.Q;
        if (vsaVar != null && (rhbVar = vsaVar.s) != null && rhbVar != null) {
            rhbVar.z(vsaVar.w);
        }
        Iterator it = this.Y1.values().iterator();
        while (it.hasNext()) {
            iua iuaVar = ((jua) it.next()).c;
            rhb rhbVar3 = iuaVar.s;
            if (rhbVar3 != null && rhbVar3 != null) {
                rhbVar3.z(iuaVar.w);
            }
        }
    }

    public final void R1() {
        boolean z;
        rhb rhbVar;
        boolean o0 = o0();
        t7 t7Var = this.k0;
        t7 t7Var2 = this.j0;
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
            SparseArray[] sparseArrayArr = this.P0;
            if (i >= sparseArrayArr[0].size()) {
                z = false;
                break;
            }
            fc7 fc7Var = (fc7) sparseArrayArr[0].valueAt(i);
            tsa tsaVar = this.P;
            if (tsaVar != null && (rhbVar = tsaVar.s) != null && !rhbVar.m(fc7Var.i1())) {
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
        return Utilities.j(i4, 9, (this.a1 && i == 1) ? 1 : 2);
    }

    public final void S0(int i, View view, fc7 fc7Var, int i3) {
        String str;
        if (fc7Var == null || s0()) {
            return;
        }
        pra praVar = this.M;
        if (praVar == null || !praVar.f) {
            int i4 = 0;
            i4 = 0;
            if (this.o1) {
                int i5 = 8;
                if (i3 == 8 && !p()) {
                    return;
                }
                char c = fc7.E0(fc7Var.k) == this.Z0 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.P0;
                if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0) {
                    sparseArrayArr[c].remove(fc7Var.i1());
                    if (!fc7Var.s(null, false)) {
                        this.Q0--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(fc7Var.i1(), fc7Var);
                    if (!fc7Var.s(null, false)) {
                        this.Q0++;
                    }
                }
                P0(sparseArrayArr[0]);
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    r1(false);
                } else {
                    p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    this.W.setVisibility(this.Q0 == 0 ? 0 : 8);
                    t7 t7Var = this.i0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14 || sparseArrayArr[0].size() != 1) ? 8 : 0);
                    }
                    t7 t7Var2 = this.h0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i5 = 0;
                        }
                        t7Var2.setVisibility(i5);
                    }
                    R1();
                }
                this.R0 = false;
                if (view instanceof jqa) {
                    ((jqa) view).b(sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0, true);
                } else if (view instanceof oua) {
                    ((oua) view).b(0, sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0, true);
                } else if (view instanceof mqa) {
                    ((mqa) view).f(sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0, true);
                } else if (view instanceof fqa) {
                    ((fqa) view).e(sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0, true);
                } else if (view instanceof jz2) {
                    ((jz2) view).c(sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0, true);
                } else if (view instanceof nua) {
                    ((nua) view).j(sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0, true);
                }
            } else {
                wra wraVar = this.d1;
                zta[] ztaVarArr = this.f1;
                e eVar = this.h1;
                if (i3 == 0) {
                    zta ztaVar = ztaVarArr[i3];
                    int i6 = i - ztaVar.m;
                    if (i6 >= 0 && i6 < ztaVar.a.size()) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(ztaVarArr[i3].a, i6, this.Z0, this.S0, this.d, wraVar);
                    }
                } else {
                    byte b = 2;
                    if (i3 == 2 || i3 == 4) {
                        if (view instanceof fqa) {
                            ((fqa) view).a();
                        }
                    } else if (i3 == 5) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        int indexOf = ztaVarArr[i3].a.indexOf(fc7Var);
                        if (indexOf < 0) {
                            PhotoViewer.s0().o1(ho4.t(fc7Var), 0, 0L, 0L, 0L, wraVar);
                        } else {
                            PhotoViewer.s0().o1(ztaVarArr[i3].a, indexOf, this.Z0, this.S0, this.d, wraVar);
                        }
                    } else if (i3 == 1) {
                        if (view instanceof jqa) {
                            jqa jqaVar = (jqa) view;
                            TLRPC.Document I0 = fc7Var.I0();
                            if (jqaVar.H) {
                                if (fc7Var.x()) {
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    int indexOf2 = ztaVarArr[i3].a.indexOf(fc7Var);
                                    if (indexOf2 < 0) {
                                        PhotoViewer.s0().o1(ho4.t(fc7Var), 0, 0L, 0L, 0L, wraVar);
                                        return;
                                    } else {
                                        PhotoViewer.s0().o1(ztaVarArr[i3].a, indexOf2, this.Z0, this.S0, this.d, wraVar);
                                        return;
                                    }
                                }
                                bm.u2(fc7Var, eVar.getParentActivity(), eVar);
                            } else if (jqaVar.G) {
                                eVar.getFileLoader().g(I0);
                                jqaVar.f(true);
                            } else {
                                fc7 message = jqaVar.getMessage();
                                message.P = true;
                                eVar.getFileLoader().a0(I0, message, 0, 0);
                                jqaVar.f(true);
                            }
                        }
                    } else if (i3 == 3) {
                        try {
                            TLRPC.WebPage webPage = fc7.r1(fc7Var.k) != null ? fc7.r1(fc7Var.k).webpage : null;
                            if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                                str = null;
                            } else {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.L1.P().k(fc7Var) == null) {
                                        eVar.createArticleViewer(false).L(fc7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str2 = webPage.embed_url;
                                if (str2 != null && str2.length() != 0) {
                                    ly3.E0(eVar, fc7Var, this.d1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            }
                            if (str == null) {
                                ArrayList arrayList = ((mqa) view).F;
                                str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                            }
                            if (str != null) {
                                e1(str);
                            }
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                    } else if (m0(i3)) {
                        hua B1 = B1(i3);
                        rhb rhbVar = B1 != null ? B1.s : null;
                        if (rhbVar == null) {
                            return;
                        }
                        qob orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = getContext();
                        int i1 = fc7Var.i1();
                        gib a = gib.a(this.V[0].h);
                        a.e = new eea(rhbVar, b);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                            i4 = bm.M(68.0f);
                        }
                        a.s += i4;
                        orCreateStoryViewer.G(context, i1, rhbVar, a);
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
        mra mraVar;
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
        cua cuaVar;
        hsa hsaVar = this.w0;
        if (hsaVar == null) {
            return;
        }
        boolean z11 = !this.p1.u() ? false : z;
        boolean z12 = (this.J == null || (cuaVar = this.g1) == null || !cuaVar.f) ? false : true;
        long j = this.Z0;
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e eVar = this.h1;
        if (i13 <= 0 || eVar == null) {
            i = 1;
            user = null;
        } else {
            i = 1;
            user = eVar.getMessagesController().Z1(Long.valueOf(j));
        }
        boolean z13 = (user != null && user.bot && user.bot_has_main_app && user.bot_can_edit) ? i : false;
        int i14 = (user == null || !user.bot || user.bot_can_edit || (userFull4 = this.U0) == null || (botInfo = userFull4.bot_info) == null || !botInfo.has_preview_medias || z13) ? 0 : i;
        int i15 = ((qi3.D(j) || qi3.y(j)) && !qi3.B(j) && (((userFull = this.U0) != null && userFull.stories_pinned_available) || (((chatFull = this.T0) != null && chatFull.stories_pinned_available) || y0())) && l0()) ? i : 0;
        mra mraVar2 = this.L;
        int i16 = i14;
        boolean z14 = (mraVar2 == null || (((userFull3 = this.U0) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.T0) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i17 = i15;
        TLRPC.ChatFull chatFull4 = this.T0;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.U0;
            if (userFull5 == null) {
                profileTab = null;
                boolean z15 = z11;
                int i18 = this.E1 == hsaVar.p0 ? i : 0;
                boolean z16 = (i17 == 0 || i16 != 0) ? i : false;
                int i19 = i18;
                i3 = z16 == hsaVar.e(8) ? i19 + 1 : i19;
                if (z13 != hsaVar.e(13)) {
                    i3++;
                }
                if (w0() != hsaVar.e(8)) {
                    i3++;
                }
                if (z14 == hsaVar.e(14) || (mraVar2 != null && z14 && this.D1 != mraVar2.getLastEmojisHash())) {
                    i3++;
                }
                y0 = y0();
                int i20 = 14;
                ysa ysaVar = this.N;
                int[] iArr2 = this.L0;
                if (y0) {
                    z2 = z14;
                    int i21 = i3;
                    int i22 = (ysaVar.d == null ? i : false) == hsaVar.e(7) ? i21 + 1 : i21;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i9 = 0;
                    } else {
                        z9 = false;
                        i9 = 0;
                    }
                    int i23 = i22;
                    int i24 = z9 == hsaVar.e(i9) ? i23 + 1 : i23;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i10 = z10;
                    } else {
                        i10 = i;
                        z10 = false;
                    }
                    int i25 = i24;
                    int i26 = z10 == hsaVar.e(i10) ? i25 + 1 : i25;
                    if (qi3.B(j)) {
                        i11 = i26;
                    } else {
                        int i27 = i26;
                        int i28 = (iArr2[3] <= 0) == hsaVar.e(3) ? i27 + 1 : i27;
                        i11 = (iArr2[4] <= 0) == hsaVar.e(4) ? i28 + 1 : i28;
                    }
                    int i29 = i12;
                    int i30 = (iArr2[2] <= 0) == hsaVar.e(2) ? i29 + 1 : i29;
                    int i31 = (iArr2[5] <= 0) == hsaVar.e(5) ? i30 + 1 : i30;
                    int i32 = (iArr2[6] <= 0) == hsaVar.e(6) ? i31 + 1 : i31;
                    boolean z17 = !this.G.d.isEmpty();
                    int i33 = i32;
                    i3 = z17 != hsaVar.e(10) ? i33 + 1 : i33;
                    z3 = k0() && !eVar.getMessagesController().H1().b && eVar.getMessagesController().H1().e();
                    z4 = z17;
                    if (z3 != hsaVar.e(11)) {
                        i3++;
                    }
                    if (z12 != hsaVar.e(12)) {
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
                        TransitionManager.beginDelayedTransition(hsaVar.getTabsContainer(), transitionSet);
                        hsaVar.V = hsaVar.w;
                        hsaVar.W = hsaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray g = hsaVar.g();
                    if (i3 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (w0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, wi6.M0(2131746227, null)));
                        hsaVar.c0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i16 != 0) {
                        arrayList.add(new Pair(8, wi6.M0(2131746284, str)));
                    } else if ((qi3.D(j) || qi3.y(j)) && !qi3.B(j) && ((((userFull2 = this.U0) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.T0) != null && chatFull2.stories_pinned_available) || y0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, wi6.M0(2131746319, null)));
                            hsaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, wi6.M0(2131746227, null)));
                            if (y0()) {
                                arrayList.add(new Pair(9, wi6.M0(2131746319, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M03 = wi6.M0(2131746268, null);
                        HashMap hashMap = b59.a0;
                        r8b r8bVar = mraVar2.d;
                        Object obj2 = "";
                        if (r8bVar == null) {
                            mraVar = mraVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M03;
                            i4 = i13;
                        } else {
                            ArrayList arrayList2 = r8bVar.l;
                            str6 = M03;
                            i4 = i13;
                            sparseArray = g;
                            num = 4;
                            Pair pair2 = new Pair(Integer.valueOf(znc.t0), Long.valueOf(mraVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (r8bVar.i && (obj = (CharSequence) hashMap.get(pair2)) != null) {
                                    obj2 = obj;
                                }
                                mraVar = mraVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i34 = 0;
                                while (true) {
                                    mraVar = mraVar2;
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
                                    mraVar2 = mraVar;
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
                                            TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) bm.W(TLRPC.TL_documentAttributeCustomEmoji.class, document2.attributes);
                                            if (tL_documentAttributeCustomEmoji == null || TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt)) {
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = (TLRPC.TL_documentAttributeSticker) bm.W(TLRPC.TL_documentAttributeSticker.class, document2.attributes);
                                                if (tL_documentAttributeSticker != null && !TextUtils.isEmpty(tL_documentAttributeSticker.alt)) {
                                                    str7 = tL_documentAttributeSticker.alt;
                                                }
                                            } else {
                                                str7 = tL_documentAttributeCustomEmoji.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new bn(document2, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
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
                                    this.D1 = mraVar.getLastEmojisHash();
                                }
                                i7 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i7];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                pair = new Pair(14, TextUtils.concat(charSequenceArr2));
                                this.D1 = mraVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i7 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i7];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        pair = new Pair(14, TextUtils.concat(charSequenceArr22));
                        this.D1 = mraVar.getLastEmojisHash();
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
                        arrayList.add(new Pair(13, wi6.M0(2131746284, null)));
                    }
                    if (!y0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, wi6.M0(2131745497, null)));
                        } else {
                            str3 = null;
                        }
                        if (ysaVar.d != null) {
                            arrayList.add(new Pair(7, wi6.M0(2131749101, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && ysaVar.d == null) {
                                arrayList.add(new Pair(0, wi6.M0(2131744990, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, wi6.M0(2131744991, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, wi6.M0(2131745483, str4)));
                                    pk7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] > 0) {
                                    arrayList.add(new Pair(1, wi6.M0(2131744998, null)));
                                }
                                if (pair != null && z19) {
                                    arrayList.add(pair);
                                }
                                if (qi3.B(j)) {
                                    if (iArr[3] > 0) {
                                        str5 = null;
                                        arrayList.add(new Pair(3, wi6.M0(2131744994, null)));
                                    } else {
                                        str5 = null;
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, wi6.M0(2131744989, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, wi6.M0(2131744987, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    str5 = null;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, wi6.M0(2131744989, null)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, wi6.M0(2131744986, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, wi6.M0(2131744997, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, wi6.M0(2131744996, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, wi6.M0(i4 > 0 ? 2131744873 : 2131744869, null)));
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
                        if (qi3.B(j)) {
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
                    if (hsaVar.p0) {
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
                                        M0 = wi6.M0(2131744990, null);
                                    } else if (i36 == 1) {
                                        M0 = wi6.M0(2131744998, null);
                                    } else if (i36 == 2) {
                                        M0 = wi6.M0(2131744986, null);
                                    } else if (i36 == 3) {
                                        M0 = wi6.M0(2131744994, null);
                                    } else if (i36 == 4) {
                                        M0 = wi6.M0(2131744989, null);
                                    } else if (i36 != 5) {
                                        if (i36 == 8) {
                                            M02 = wi6.M0(2131746227, null);
                                        } else if (i36 != i20) {
                                            str2 = null;
                                            arrayList.add(new Pair(valueOf2, str2));
                                        } else {
                                            M02 = wi6.M0(2131746268, null);
                                        }
                                        str2 = M02;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = wi6.M0(2131744997, null);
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
                                this.F1 = ((Integer) ((Pair) arrayList.get(i5)).first).intValue();
                            }
                            size = arrayList.size();
                            i6 = 0;
                            while (i6 < size) {
                                Object obj3 = arrayList.get(i6);
                                i6++;
                                Pair pair3 = (Pair) obj3;
                                if (hsaVar.e(((Integer) pair3.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    hsaVar.a(((Integer) pair3.first).intValue(), (CharSequence) pair3.second, sparseArray2);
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
                    this.V[0].y = selectedTab;
                }
                this.E1 = hsaVar.p0;
                hsaVar.c();
                Y0();
                C();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z152 = z11;
        if (this.E1 == hsaVar.p0) {
        }
        if (i17 == 0) {
        }
        int i192 = i18;
        if (z16 == hsaVar.e(8)) {
        }
        if (z13 != hsaVar.e(13)) {
        }
        if (w0() != hsaVar.e(8)) {
        }
        if (z14 == hsaVar.e(14)) {
        }
        i3++;
        y0 = y0();
        int i202 = 14;
        ysa ysaVar2 = this.N;
        int[] iArr22 = this.L0;
        if (y0) {
        }
        if (i3 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.E1 = hsaVar.p0;
        hsaVar.c();
        Y0();
        C();
    }

    public final int T(boolean z) {
        return this.L1 + this.R1 + (z ? bm.M(52.0f) : 0);
    }

    public final boolean T0(fc7 fc7Var, View view, int i, boolean z) {
        pra praVar;
        final TL_stories.StoryItem storyItem;
        tsa tsaVar;
        rhb rhbVar;
        final byte b = 0;
        if (!this.o1) {
            e eVar = this.h1;
            if (eVar.getParentActivity() != null && fc7Var != null && ((praVar = this.M) == null || !praVar.f)) {
                bm.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.Z0;
                int i3 = 8;
                final byte b2 = 1;
                if (!z || (!(z0(getClosestTab()) || getClosestTab() == 8) || this.o1)) {
                    char c = fc7.E0(fc7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.P0;
                    sparseArrayArr[c].put(fc7Var.i1(), fc7Var);
                    if (!fc7Var.s(null, false)) {
                        this.Q0++;
                    }
                    this.W.setVisibility(this.Q0 == 0 ? 0 : 8);
                    t7 t7Var = this.i0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    t7 t7Var2 = this.h0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i3 = 0;
                        }
                        t7Var2.setVisibility(i3);
                    }
                    p1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.B0;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        View view2 = (View) arrayList2.get(i4);
                        bm.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i4++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.R0 = false;
                    if (view instanceof jqa) {
                        ((jqa) view).b(true, true);
                    } else if (view instanceof oua) {
                        ((oua) view).b(i, true, true);
                    } else if (view instanceof mqa) {
                        ((mqa) view).f(true, true);
                    } else if (view instanceof fqa) {
                        ((fqa) view).e(true, true);
                    } else if (view instanceof jz2) {
                        ((jz2) view).c(true, true);
                    } else if (view instanceof nua) {
                        ((nua) view).j(true, true);
                    }
                    if (!this.o1) {
                        r1(true);
                    }
                    P0(sparseArrayArr[0]);
                    I1();
                    return true;
                }
                if (view instanceof nua) {
                    nua nuaVar = (nua) view;
                    nuaVar.k(nuaVar.r, nuaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = fc7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean z0 = z0(getClosestTab());
                    g16 L = g16.L(eVar, view);
                    g16 M = L.M();
                    M.b(R.drawable.ic_ab_back, wi6.M0(2131753742, null), new mo1(L, b), false);
                    M.k();
                    g16.e(M, getStoriesController().A(j, true), hashSet, true, new dra(this, storyItem2, L, b), new pv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, wi6.M0(2131744286, null), new j20(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, wi6.M0(2131744270, null), new aqa((Object) this, (Object) fc7Var, (Object) view, i, (byte) 2), false);
                    final byte b3 = 3;
                    if (z0) {
                        int y1 = y1(getClosestTab());
                        String v = getStoriesController().v(y1, j);
                        L.b(R.drawable.tabs_reorder, wi6.M0(2131744271, null), new uqa(this, y1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, wi6.M0(2131744272, null), new aqa((Object) this, y1, (Object) storyItem, (Object) v, (byte) 3), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (tsaVar = this.P) != null && (rhbVar = tsaVar.s) != null) {
                            if (rhbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, wi6.M0(2131744268, null), new Runnable(this) { // from class: cra
                                    public final /* synthetic */ kua b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        kua kuaVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kuaVar.r1, kuaVar.getContext());
                                                String M0 = wi6.M0(2131751443, null);
                                                de deVar = alertDialog$Builder.a;
                                                deVar.S = M0;
                                                deVar.U = wi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(wi6.M0(2131751554, null), new hra(kuaVar, storyItem3));
                                                alertDialog$Builder.g(wi6.M0(2131752564, null), new ila((byte) 6));
                                                deVar.show();
                                                deVar.i();
                                                break;
                                            case 1:
                                                kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                kuaVar.I0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, wi6.M0(2131744273, null), new Runnable(this) { // from class: cra
                                    public final /* synthetic */ kua b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        kua kuaVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kuaVar.r1, kuaVar.getContext());
                                                String M0 = wi6.M0(2131751443, null);
                                                de deVar = alertDialog$Builder.a;
                                                deVar.S = M0;
                                                deVar.U = wi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(wi6.M0(2131751554, null), new hra(kuaVar, storyItem3));
                                                alertDialog$Builder.g(wi6.M0(2131752564, null), new ila((byte) 6));
                                                deVar.show();
                                                deVar.i();
                                                break;
                                            case 1:
                                                kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                kuaVar.I0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, wi6.M0(2131744278, null), new Runnable(this) { // from class: cra
                            public final /* synthetic */ kua b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                kua kuaVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kuaVar.r1, kuaVar.getContext());
                                        String M0 = wi6.M0(2131751443, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = wi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(wi6.M0(2131751554, null), new hra(kuaVar, storyItem3));
                                        alertDialog$Builder.g(wi6.M0(2131752564, null), new ila((byte) 6));
                                        deVar.show();
                                        deVar.i();
                                        break;
                                    case 1:
                                        kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        kuaVar.I0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, wi6.M0(2131751554, null), new Runnable(this) { // from class: cra
                        public final /* synthetic */ kua b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            kua kuaVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kuaVar.r1, kuaVar.getContext());
                                    String M0 = wi6.M0(2131751443, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = wi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(wi6.M0(2131751554, null), new hra(kuaVar, storyItem3));
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), new ila((byte) 6));
                                    deVar.show();
                                    deVar.i();
                                    break;
                                case 1:
                                    kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    kuaVar.I0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = (byte) 3;
                    L.u = true;
                    L.v = true;
                    L.S = true;
                    L.T = (byte) 3;
                    Point point = bm.q;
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
        gta gtaVar = this.V[0];
        if (r0(gtaVar)) {
            pc5 pc5Var = gtaVar.L;
            oc5 oc5Var = pc5Var.b;
            bi9 bi9Var = pc5Var.a;
            if (pc5Var.e == 0 && pc5Var.c.g(i3) >= 0 && bi9Var.getWidth() > 0 && bi9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(bi9Var.getHeight(), oc5Var.T()));
                float height = bi9Var.getHeight() - bi9Var.getPaddingBottom();
                float width = bi9Var.getWidth() / 2.0f;
                float height2 = height > max ? (max + height) / 2.0f : bi9Var.getHeight() / 2.0f;
                if (oc5Var.B(height2)) {
                    qc5 qc5Var = pc5Var.d;
                    if (qc5Var.e == 2) {
                        qc5Var.e = (byte) 3;
                        qc5Var.g = -1;
                        qc5Var.f = -1;
                    }
                    if (pc5Var.b(width, height2)) {
                        pc5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.c1[i] = i3;
        if (r0(gtaVar)) {
            gtaVar.s.x1(i3);
            gtaVar.h.e0();
            bm.Z3(gtaVar.h);
        }
    }

    public final int U(int i) {
        return Y(i) + bm.M(54.0f) + this.P1 + this.Q1 + this.b2 + (i == 9 ? bm.M(64.0f) : 0) + ((i == 0 || m0(i)) ? bm.M(2.0f) : 0);
    }

    public boolean U0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean U1(View view, View view2) {
        if (s0()) {
            return null;
        }
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[0];
        if (gtaVar == null) {
            return null;
        }
        boolean m0 = m0(gtaVar.y);
        int[] iArr = this.c1;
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
                hqa.C(S);
            } else if (X(gtaVarArr[0].y) >= 5 || z0(gtaVarArr[0].y)) {
                hqa.G(S);
            }
            T1(m0 ? 1 : 0, S);
        }
        return Boolean.valueOf(S != S(m0 ? 1 : 0, S, true));
    }

    public final float V(float f) {
        float f3 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[1];
        if (gtaVar != null && h0(gtaVar.y)) {
            f3 = 0.0f + f;
        }
        gta gtaVar2 = gtaVarArr[0];
        return (gtaVar2 == null || !h0(gtaVar2.y)) ? f3 : (1.0f - f) + f3;
    }

    public final void V0(float f) {
        gta[] gtaVarArr = this.V;
        if (f != 1.0f || gtaVarArr[1].getVisibility() == 0) {
            if (this.X0) {
                gtaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                gtaVarArr[1].setTranslationX(gtaVarArr[0].getMeasuredWidth() - (gtaVarArr[0].getMeasuredWidth() * f));
            } else {
                gtaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                gtaVarArr[1].setTranslationX((gtaVarArr[0].getMeasuredWidth() * f) - gtaVarArr[0].getMeasuredWidth());
            }
            Z0(getTabProgress());
            float V = V(f);
            this.d0 = V;
            this.f0.setVisibility((V == 0.0f || !q() || n0()) ? 4 : 0);
            t7 t7Var = this.b0;
            if (t7Var == null || q()) {
                this.c0 = W(f);
                Q1();
            } else {
                setSearchItemVisibility(y0() ? 8 : 4);
                this.c0 = 0.0f;
            }
            L1(false);
            if (f == 1.0f) {
                gta gtaVar = gtaVarArr[0];
                gtaVarArr[0] = gtaVarArr[1];
                gtaVarArr[1] = gtaVar;
                gtaVar.setVisibility(8);
                if (t7Var != null && this.l0 == 2) {
                    setSearchItemVisibility(y0() ? 8 : 4);
                }
                this.l0 = (byte) 0;
                v1();
            }
        }
    }

    public final Boolean V1(View view, View view2) {
        if (s0()) {
            return null;
        }
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[0];
        if (gtaVar == null) {
            return null;
        }
        if (this.a1 && m0(gtaVar.y)) {
            return null;
        }
        boolean m0 = m0(gtaVarArr[0].y);
        int[] iArr = this.c1;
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
                hqa.C(S);
            } else if (X(gtaVarArr[0].y) >= 5 || z0(gtaVarArr[0].y)) {
                hqa.G(S);
            }
            T1(m0 ? 1 : 0, S);
        }
        return Boolean.valueOf(S != S(m0 ? 1 : 0, S, false));
    }

    public final float W(float f) {
        float f3 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[1];
        if (gtaVar != null && v0(gtaVar.y) && gtaVarArr[1].y != 11) {
            f3 = 0.0f + f;
        }
        gta gtaVar2 = gtaVarArr[0];
        return (gtaVar2 == null || !v0(gtaVar2.y) || gtaVarArr[0].y == 11) ? f3 : (1.0f - f) + f3;
    }

    public final int X(int i) {
        hua B1;
        rhb rhbVar;
        if (!m0(i) || (B1 = B1(i)) == null || (rhbVar = B1.s) == null) {
            return 0;
        }
        return rhbVar.g();
    }

    public final int Y(int i) {
        pra praVar = this.M;
        return (int) ((praVar == null || !(z0(i) || i == 8)) ? 0.0f : praVar.getVisibilityFactor() * bm.M(40.0f));
    }

    public void Y0() {
        boolean z = y0() || n0();
        fua fuaVar = this.Q.x;
        if (fuaVar != null) {
            fuaVar.b(z && getClosestTab() == 9);
        }
        fua fuaVar2 = this.P.x;
        if (fuaVar2 != null) {
            fuaVar2.b(z && getClosestTab() == 8);
        }
        for (jua juaVar : this.Y1.values()) {
            iua iuaVar = juaVar.c;
            if (iuaVar.s != null) {
                iuaVar.x.b(z && getClosestTab() == juaVar.a);
            }
        }
        t7 t7Var = this.b0;
        if (t7Var != null) {
            fsa fsaVar = this.x0;
            t7Var.setSearchFieldHint(wi6.M0((fsaVar != null && fsaVar.a() && getSelectedTab() == 11) ? 2131745458 : 2131745426, null));
        }
        C();
        B(true, true);
    }

    public void Z0(float f) {
        Q0();
    }

    public final void a1(int i, long j, e eVar) {
        new gda(eVar, j, this.c1[1], new wu7(this, j, i, (byte) 2)).show();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.ui));
        hashSet.add(Integer.valueOf(p0c.X5));
        hashSet.add(Integer.valueOf(p0c.si));
        hashSet.add(Integer.valueOf(p0c.ti));
        hashSet.add(Integer.valueOf(p0c.E6));
        hashSet.add(Integer.valueOf(p0c.D6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.kj));
        hashSet.add(Integer.valueOf(p0c.ri));
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.T8));
        hashSet.add(Integer.valueOf(p0c.R8));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.di));
        hashSet.add(Integer.valueOf(p0c.Y6));
        hashSet.add(Integer.valueOf(p0c.Z6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.r7));
        hashSet.add(Integer.valueOf(p0c.n7));
        hashSet.add(Integer.valueOf(p0c.q7));
        hashSet.add(Integer.valueOf(p0c.Vd));
        hashSet.add(Integer.valueOf(p0c.hd));
    }

    public final float b0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i3 >= gtaVarArr.length) {
                break;
            }
            gta gtaVar = gtaVarArr[i3];
            if (gtaVar != null) {
                int i5 = gtaVar.y;
                if ((z && i == 8 && z0(i5)) || i5 == i) {
                    i4++;
                    width = gtaVarArr[i3].getTranslationX();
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
        dk.s0(eVar, wi6.M0(2131751554, null), bm.W2(wi6.a0(null, null, 2131744276, getStoriesController().v(i, j))), wi6.M0(2131751554, null), true, new kd2((Object) this, j, i, (byte) 5));
    }

    public final float c0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i3 >= gtaVarArr.length) {
                return f;
            }
            gta gtaVar = gtaVarArr[i3];
            if (gtaVar != null) {
                int i4 = gtaVar.y;
                if ((z && i == 8 && z0(i4)) || i4 == i) {
                    f = (1.0f - Math.abs(gtaVarArr[i3].getTranslationX() / getWidth())) + f;
                }
            }
            i3++;
        }
    }

    public final void c1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        k0c resourceProvider = eVar.getResourceProvider();
        fg fgVar = new fg((Object) this, j, i, (byte) 6);
        Pattern pattern = dk.a;
        dk.O(context, eVar, wi6.M0(2131744263, null), wi6.M0(2131744262, null), wi6.M0(2131744261, null), v, 12, wi6.M0(2131745870, null), resourceProvider, fgVar);
    }

    public final int d0(int i) {
        k0c k0cVar = this.r1;
        return k0cVar != null ? k0cVar.h(i) : p0c.v0(null, i, false);
    }

    public final void d1(int i, boolean z) {
        gta[] gtaVarArr = this.V;
        if (gtaVarArr[0].y == i) {
            return;
        }
        gta gtaVar = gtaVarArr[1];
        gtaVar.y = i;
        gtaVar.setVisibility(0);
        j0();
        D1(true);
        this.X0 = z;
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
    @Override // tw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i3, Object... objArr) {
        tra traVar;
        fc7 fc7Var;
        TL_stories.StoryItem storyItem;
        TL_stories.StoryViews storyViews;
        int i4;
        ArrayList arrayList;
        eua euaVar;
        int i5;
        int size;
        int i6;
        boolean z;
        tra traVar2;
        int i7;
        int i8;
        tra traVar3;
        int i9;
        int i10;
        tra traVar4;
        int i11 = xw7.X;
        ai9 ai9Var = this.E;
        ai9 ai9Var2 = this.x;
        yta ytaVar = this.r;
        ai9 ai9Var3 = this.w;
        ai9 ai9Var4 = this.s;
        e eVar = this.h1;
        tta ttaVar = this.y;
        eua euaVar2 = this.n;
        long j = this.Z0;
        gta[] gtaVarArr = this.V;
        zta[] ztaVarArr = this.f1;
        if (i == i11) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != ztaVarArr[intValue3].p) {
                if (this.g1 == null || !ztaVarArr[intValue3].a.isEmpty() || ztaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    ai9Var = euaVar2;
                } else if (intValue3 == 1) {
                    ai9Var = ai9Var4;
                } else if (intValue3 == 2) {
                    ai9Var = ai9Var3;
                } else if (intValue3 == 3) {
                    ai9Var = ytaVar;
                } else if (intValue3 == 4) {
                    ai9Var = ai9Var2;
                } else if (intValue3 != 5) {
                    ai9Var = intValue3 == 15 ? ttaVar : null;
                }
                if (ai9Var != null) {
                    for (int i12 = 0; i12 < gtaVarArr.length; i12++) {
                        gta gtaVar = gtaVarArr[i12];
                        if (gtaVar != null && (traVar2 = gtaVar.h) != null && traVar2.getAdapter() == ai9Var) {
                            gtaVarArr[i12].h.I0();
                        }
                    }
                    ai9Var.f();
                }
                this.R0 = true;
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[2];
            boolean B = qi3.B(j);
            int i13 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                ztaVarArr[intValue3].f[i13] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                ai9Var = euaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                ai9Var = ai9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                ai9Var = ai9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                ai9Var = ytaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                ai9Var = ai9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                ai9Var = ttaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                ai9Var = null;
            }
            int size2 = ztaVarArr[i7].a.size();
            if (ai9Var != null) {
                i8 = ai9Var.b();
                if (ai9Var instanceof wh9) {
                    ((wh9) ai9Var).L();
                }
            } else {
                i8 = 0;
            }
            ztaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r11 = 1;
                int size3 = arrayList2.size() - 1;
                while (size3 >= 0) {
                    fc7 fc7Var2 = (fc7) arrayList2.get(size3);
                    if (ztaVarArr[i7].a(fc7Var2, i13, r11, B)) {
                        sparseBooleanArray.put(fc7Var2.i1(), r11);
                        zta ztaVar = ztaVarArr[i7];
                        int i14 = ztaVar.m - r11;
                        ztaVar.m = i14;
                        if (i14 < 0) {
                            ztaVar.m = 0;
                        }
                    }
                    size3--;
                    r11 = 1;
                }
                ztaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                zta ztaVar2 = ztaVarArr[i7];
                if (ztaVar2.l) {
                    ztaVar2.m = 0;
                }
            } else {
                ?? r10 = 0;
                int i15 = 0;
                while (i15 < arrayList2.size()) {
                    fc7 fc7Var3 = (fc7) arrayList2.get(i15);
                    if (ztaVarArr[i7].a(fc7Var3, i13, r10, B)) {
                        sparseBooleanArray.put(fc7Var3.i1(), true);
                        zta ztaVar3 = ztaVarArr[i7];
                        int i16 = ztaVar3.n - 1;
                        ztaVar3.n = i16;
                        if (i16 < 0) {
                            ztaVar3.n = r10;
                        }
                    }
                    i15++;
                    r10 = 0;
                }
                zta ztaVar4 = ztaVarArr[i7];
                if (ztaVar4.o && ztaVar4.a.size() > 0) {
                    zta ztaVar5 = ztaVarArr[i7];
                    ztaVar5.k = ((fc7) ztaVar5.a.get(0)).i1();
                }
                ztaVarArr[i7].i[i13] = ((Boolean) objArr[5]).booleanValue();
                zta ztaVar6 = ztaVarArr[i7];
                if (ztaVar6.i[i13]) {
                    int size4 = ztaVar6.b[i13].size();
                    if (i13 == 0) {
                        size4 += ztaVarArr[i7].m;
                    }
                    ztaVarArr[i7].f[i13] = size4;
                }
            }
            if (!booleanValue && i13 == 0) {
                zta ztaVar7 = ztaVarArr[i7];
                if (ztaVar7.i[i13] && this.S0 != 0) {
                    ztaVar7.g = true;
                    eVar.getMediaDataController().R0(this.S0, 50, ztaVarArr[i7].j[1], 0, i7, this.d, 1, eVar.getClassGuid(), ztaVarArr[i7].p, null, null);
                }
            }
            int i17 = i7;
            if (ai9Var != null) {
                tra traVar5 = null;
                for (int i18 = 0; i18 < gtaVarArr.length; i18++) {
                    gta gtaVar2 = gtaVarArr[i18];
                    if (gtaVar2 != null && (traVar4 = gtaVar2.h) != null && traVar4.getAdapter() == ai9Var) {
                        tra traVar6 = gtaVarArr[i18].h;
                        traVar6.I0();
                        traVar5 = traVar6;
                    }
                }
                int b = ai9Var.b();
                if (ai9Var != euaVar2) {
                    try {
                        ai9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (euaVar2.b() == i8) {
                    bm.Z3(traVar5);
                } else {
                    euaVar2.f();
                }
                if (!ztaVarArr[i17].a.isEmpty() || ztaVarArr[i17].g) {
                    if (traVar5 != null && (ai9Var == euaVar2 || b >= i8)) {
                        j(traVar5, i8, sparseBooleanArray);
                    }
                } else if (traVar5 != null) {
                    j(traVar5, i8, sparseBooleanArray);
                }
                if (traVar5 != null && !ztaVarArr[i17].o) {
                    if (size2 == 0) {
                        for (int i19 = 0; i19 < 2; i19++) {
                            if (gtaVarArr[i19].y == 0) {
                                int L = euaVar2.L(0);
                                w();
                                ((cc6) traVar5.getLayoutManager()).g1(L, 0);
                            }
                        }
                    } else {
                        for (int i20 = 0; i20 < gtaVarArr.length; i20++) {
                            if (!gtaVarArr[i20].e() && (traVar3 = gtaVarArr[i20].h) != null) {
                                int i21 = 0;
                                int i22 = 0;
                                for (int i23 = 0; i23 < traVar3.getChildCount(); i23++) {
                                    View childAt = traVar3.getChildAt(i23);
                                    if (childAt instanceof nua) {
                                        nua nuaVar = (nua) childAt;
                                        int messageId = nuaVar.getMessageId();
                                        i22 = nuaVar.getTop();
                                        i21 = messageId;
                                    }
                                    if (childAt instanceof jqa) {
                                        jqa jqaVar = (jqa) childAt;
                                        int i1 = jqaVar.getMessage().i1();
                                        i22 = jqaVar.getTop();
                                        i21 = i1;
                                    }
                                    if (childAt instanceof fqa) {
                                        fqa fqaVar = (fqa) childAt;
                                        i21 = fqaVar.getMessage().i1();
                                        i22 = fqaVar.getTop();
                                    }
                                    if (i21 != 0) {
                                        break;
                                    }
                                }
                                if (i21 != 0) {
                                    int i24 = gtaVarArr[i20].y;
                                    if (m0(i24)) {
                                        hua B1 = B1(i24);
                                        if (B1 != null && B1.s != null) {
                                            i9 = 0;
                                            while (i9 < B1.s.i.size()) {
                                                if (i21 == ((fc7) B1.s.i.get(i9)).i1()) {
                                                    break;
                                                } else {
                                                    i9++;
                                                }
                                            }
                                        }
                                        i9 = -1;
                                        i10 = i9;
                                    } else if (i24 >= 0 && i24 < ztaVarArr.length) {
                                        i9 = 0;
                                        while (true) {
                                            if (i9 >= ztaVarArr[i24].a.size()) {
                                                i9 = -1;
                                                break;
                                            } else if (i21 == ((fc7) ztaVarArr[i24].a.get(i9)).i1()) {
                                                break;
                                            } else {
                                                i9++;
                                            }
                                        }
                                        i10 = ztaVarArr[i24].m + i9;
                                    }
                                    if (i9 >= 0) {
                                        w();
                                        ((cc6) traVar3.getLayoutManager()).g1(i10, (-gtaVarArr[i20].h.getPaddingTop()) + i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            zta ztaVar8 = ztaVarArr[i17];
            if (ztaVar8.o) {
                if (ztaVar8.a.size() == 0) {
                    N0(i17);
                } else {
                    ztaVarArr[i17].o = false;
                }
            }
            this.R0 = true;
            return;
        }
        eua euaVar3 = euaVar2;
        if (i == xw7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat M0 = qi3.y(j) ? eVar.getMessagesController().M0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (bf2.T(M0)) {
                if (longValue2 == 0 && this.S0 != 0) {
                    i5 = 1;
                    ArrayList arrayList3 = (ArrayList) objArr[0];
                    size = arrayList3.size();
                    i6 = 0;
                    z = false;
                    int i25 = -1;
                    while (i6 < size) {
                        int i26 = size;
                        int i27 = 0;
                        while (i27 < ztaVarArr.length) {
                            ArrayList arrayList4 = arrayList3;
                            if (ztaVarArr[i27].b(((Integer) arrayList3.get(i6)).intValue(), i5) != null) {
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
                        this.R0 = true;
                        if (euaVar3 != null) {
                            euaVar3.f();
                        }
                        if (ai9Var4 != null) {
                            ai9Var4.f();
                        }
                        if (ai9Var3 != null) {
                            ai9Var3.f();
                        }
                        if (ytaVar != null) {
                            ytaVar.X(false);
                        }
                        if (ai9Var2 != null) {
                            ai9Var2.f();
                        }
                        if (ttaVar != null) {
                            ttaVar.f();
                        }
                        if (ai9Var != null) {
                            ai9Var.f();
                        }
                        if (i25 == 0 || i25 == 1 || i25 == 2 || i25 == 4) {
                            M0(true);
                        }
                    }
                    Q(i25);
                    return;
                }
                if (longValue2 != M0.id) {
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
            boolean B2 = qi3.B(j);
            int i28 = 0;
            boolean z2 = false;
            while (i28 < arrayList5.size()) {
                fc7 fc7Var4 = (fc7) arrayList5.get(i28);
                if (fc7.r1(fc7Var4.k) == null || fc7Var4.y5()) {
                    arrayList = arrayList5;
                    euaVar = euaVar3;
                } else {
                    int i0 = uz6.i0(fc7Var4.k);
                    euaVar = euaVar3;
                    if (i0 == -1) {
                        return;
                    }
                    zta ztaVar9 = ztaVarArr[i0];
                    arrayList = arrayList5;
                    if (ztaVar9.l) {
                        if (ztaVar9.a(fc7Var4, fc7.E0(fc7Var4.k) == j ? 0 : 1, true, B2)) {
                            this.L0[i0] = 1;
                            z2 = true;
                        }
                    }
                }
                i28++;
                arrayList5 = arrayList;
                euaVar3 = euaVar;
            }
            eua euaVar4 = euaVar3;
            boolean z3 = true;
            if (z2) {
                this.R0 = true;
                int i29 = 0;
                while (i29 < gtaVarArr.length) {
                    int i30 = gtaVarArr[i29].y;
                    ai9 ai9Var5 = i30 == 0 ? euaVar4 : i30 == z3 ? ai9Var4 : i30 == 2 ? ai9Var3 : i30 == 3 ? ytaVar : i30 == 4 ? ai9Var2 : i30 == 5 ? ai9Var : i30 == 15 ? ttaVar : null;
                    if (ai9Var5 != null) {
                        ai9Var5.b();
                        euaVar4.f();
                        ai9Var4.f();
                        ai9Var3.f();
                        ytaVar.X(false);
                        ai9Var2.f();
                        ttaVar.f();
                        ai9Var.f();
                    }
                    i29++;
                    z3 = true;
                }
                S1(z3);
                return;
            }
            return;
        }
        if (i == xw7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.S0) {
                int i31 = l.longValue() == j ? 0 : 1;
                for (zta ztaVar10 : ztaVarArr) {
                    ztaVar10.d(i31, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i32 = xw7.j2;
        int i33 = xw7.h2;
        int i34 = xw7.i2;
        if (i == i32 || i == i34 || i == i33) {
            if (i != i33 && i != i34) {
                if (((fc7) objArr[0]).T == 0) {
                    for (int i35 = 0; i35 < gtaVarArr.length; i35++) {
                        int childCount = gtaVarArr[i35].h.getChildCount();
                        for (int i36 = 0; i36 < childCount; i36++) {
                            View childAt2 = gtaVarArr[i35].h.getChildAt(i36);
                            if (childAt2 instanceof fqa) {
                                fqa fqaVar2 = (fqa) childAt2;
                                if (fqaVar2.getMessage() != null) {
                                    fqaVar2.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i37 = 0; i37 < gtaVarArr.length; i37++) {
                gta gtaVar3 = gtaVarArr[i37];
                if (gtaVar3 != null && (traVar = gtaVar3.h) != null) {
                    int childCount2 = traVar.getChildCount();
                    for (int i38 = 0; i38 < childCount2; i38++) {
                        View childAt3 = gtaVarArr[i37].h.getChildAt(i38);
                        if (childAt3 instanceof fqa) {
                            fqa fqaVar3 = (fqa) childAt3;
                            if (fqaVar3.getMessage() != null) {
                                fqaVar3.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == xw7.F5) {
            rhb rhbVar = (rhb) objArr[0];
            tsa tsaVar = this.P;
            if (tsaVar == null || rhbVar != tsaVar.s) {
                vsa vsaVar = this.Q;
                if (vsaVar == null || rhbVar != vsaVar.s) {
                    Iterator it = this.Y1.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        jua juaVar = (jua) it.next();
                        if (juaVar.c.s == rhbVar) {
                            i4 = juaVar.a;
                            break;
                        }
                    }
                } else {
                    i4 = 9;
                }
            } else {
                i4 = 8;
            }
            gta Q = Q(i4);
            if (Q != null) {
                if (Q.b != (rhbVar.g() > 0)) {
                    Q.b = rhbVar.g() > 0;
                    H1(Q, true);
                }
            }
            if (Q != null) {
                bm.t2(Q.h);
                if (Q.h.getLayoutManager() instanceof cc6) {
                    bi9 bi9Var = Q.h;
                    A(Q, bi9Var, (cc6) bi9Var.getLayoutManager());
                }
            }
            ata ataVar = this.p1;
            if (ataVar != null) {
                ataVar.V();
                return;
            }
            return;
        }
        if (i == xw7.D5) {
            for (gta gtaVar4 : gtaVarArr) {
                if (gtaVar4 != null && gtaVar4.h != null && m0(gtaVar4.y)) {
                    if (!o0() || gtaVar4.h.getAdapter() == null) {
                        for (int i39 = 0; i39 < gtaVar4.h.getChildCount(); i39++) {
                            View childAt4 = gtaVar4.h.getChildAt(i39);
                            if (childAt4 instanceof nua) {
                                nua nuaVar2 = (nua) childAt4;
                                io ioVar = nuaVar2.Q;
                                if (!nuaVar2.e0 || (fc7Var = nuaVar2.n) == null || (storyItem = fc7Var.l) == null || (storyViews = storyItem.views) == null) {
                                    nuaVar2.O = false;
                                    ioVar.t("", false, true);
                                } else {
                                    int i40 = storyViews.views_count;
                                    nuaVar2.O = i40 > 0;
                                    ioVar.t(bm.p0(i40, 0), true, true);
                                }
                            }
                        }
                    } else {
                        bm.t2(gtaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == xw7.l3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.G.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i41 = xw7.m3;
        vta vtaVar = this.H;
        if (i == i41) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                vtaVar.F(true);
                S1(true);
                z();
                Y0();
                return;
            }
            return;
        }
        if (i == xw7.r) {
            vtaVar.F(true);
            return;
        }
        if (i == xw7.M3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == xw7.d4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                ysa ysaVar = this.N;
                if (ysaVar != null) {
                    TLRPC.ChatFull chatFull = ysaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i42 = 0; i42 < ysaVar.d.participants.participants.size(); i42++) {
                            ysaVar.d.participants.participants.get(i42).setRank(longValue4, str);
                        }
                    }
                    for (gta gtaVar5 : gtaVarArr) {
                        if (gtaVar5.y == 7) {
                            bm.Z3(gtaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == xw7.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i43 = 0; i43 < gtaVarArr.length; i43++) {
                if (gtaVarArr[i43].h.getAdapter() == ttaVar) {
                    tra traVar7 = gtaVarArr[i43].h;
                    ArrayList arrayList6 = ttaVar.n;
                    for (int i44 = 0; i44 < arrayList6.size(); i44++) {
                        fc7 fc7Var5 = (fc7) arrayList6.get(i44);
                        if (fc7Var5 != null && fc7Var5.H1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = fc7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                fc7.p6(tL_messageMediaPoll, pollResults);
                                ttaVar.g(i44);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hsa hsaVar = this.w0;
        if (hsaVar != null) {
            canvas.save();
            canvas.translate(hsaVar.getX(), hsaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        esa esaVar = this.F0;
        if (esaVar != null) {
            int i = esaVar.U;
            if ((i == 3 || i == 1) && this.D0 == null) {
                canvas.save();
                canvas.translate(esaVar.getX(), esaVar.getY());
                esaVar.setDrawOverlay(true);
                esaVar.draw(canvas);
                esaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.O1 && (view instanceof gta) && this.S1 < this.Q1) {
            canvas.save();
            canvas.clipRect(0, -this.S1, getWidth(), getHeight() + this.R1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != this.F0 || this.D0 != null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        gta[] gtaVarArr = this.V;
        float top = gtaVarArr[0].getTop();
        pra praVar = this.M;
        if (praVar != null && ((i = gtaVarArr[0].y) == 8 || z0(i))) {
            top -= praVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + bm.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final void e1(String str) {
        boolean H3 = bm.H3(str);
        e eVar = this.h1;
        if (H3) {
            dk.n0(eVar, str, true, true);
        } else {
            s11.u(eVar.getParentActivity(), str);
        }
    }

    public final void f(View view) {
        gta[] gtaVarArr = this.V;
        addView(view, Math.max(indexOfChild(gtaVarArr[0]), indexOfChild(gtaVarArr[1])) + 1, o6f.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        return this.h1.getConnectionsManager().getConnectionState() == 3;
    }

    public int f1() {
        return -1;
    }

    public final SpannableStringBuilder g() {
        if (this.K1 == null) {
            this.K1 = new SpannableStringBuilder();
            boolean o0 = o0();
            SpannableStringBuilder spannableStringBuilder = this.K1;
            if (o0) {
                spannableStringBuilder.append((CharSequence) wi6.M0(2131746294, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.K1.setSpan(new gp2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.K1.append((CharSequence) "  ").append((CharSequence) wi6.M0(2131744290, null));
            }
        }
        return this.K1;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        fc7 fc7Var;
        TLRPC.Message message;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (true) {
                sparseArrayArr = this.P0;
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
                if (num.intValue() > 0 && (fc7Var = (fc7) sparseArrayArr[i].get(num.intValue())) != null && (message = fc7Var.k) != null && message.noforwards) {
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
        tsa tsaVar = this.P;
        if (tsaVar == null || tsaVar.s == null) {
            return;
        }
        e eVar = this.h1;
        if (z && arrayList.size() > eVar.getMessagesController().n4.E2.f()) {
            o40.w(wi6.G(eVar.getMessagesController().n4.E2.f(), "StoriesPinLimit", new Object[0]), j41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        rhb rhbVar = tsaVar.s;
        int i = rhbVar.c;
        ArrayList arrayList2 = rhbVar.g;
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
        boolean z3 = arrayList3.size() > pk7.u1(i).n4.E2.f();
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
                rhbVar.d(true);
                TLMethod_stories_togglePinnedToTop tLMethod_stories_togglePinnedToTop = new TLMethod_stories_togglePinnedToTop();
                tLMethod_stories_togglePinnedToTop.id.addAll(arrayList2);
                tLMethod_stories_togglePinnedToTop.peer = pk7.u1(i).l1(rhbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_togglePinnedToTop, new eh2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            o40.w(wi6.G(eVar.getMessagesController().n4.E2.f(), "StoriesPinLimit", new Object[0]), j41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            j41.b0(eVar).I(R.raw.ic_pin, bm.W2(wi6.G(arrayList.size(), "StoriesPinned", new Object[0])), wi6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            o40.w(wi6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), j41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public SparseArray<fc7> getActionModeSelected() {
        return this.P0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        gta gtaVar;
        gta gtaVar2;
        rhb rhbVar;
        rhb rhbVar2;
        float f = 1.0f;
        gta[] gtaVarArr = this.V;
        if (gtaVarArr != null && (gtaVar = gtaVarArr[0]) != null && (gtaVar2 = gtaVarArr[1]) != null && gtaVar.r != null && gtaVar2.r != null) {
            int i = gtaVar.y;
            int i3 = gtaVar2.y;
            boolean z = z0(i) || i == 8;
            boolean z2 = z0(i3) || i3 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - gtaVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - gtaVarArr[1].r.getVisibilityFactor();
                hua B1 = B1(gtaVarArr[0].y);
                if (i == 8 || (B1 != null && (rhbVar2 = B1.s) != null && rhbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                hua B12 = B1(i3);
                if (i3 != 8 && (B12 == null || (rhbVar = B12.s) == null || rhbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return bm.V1(visibilityFactor, f, Math.abs(gtaVarArr[0].getTranslationX() / gtaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[1];
        if (gtaVar != null && gtaVar.getVisibility() == 0) {
            if (this.W0 && !this.Y0) {
                return gtaVarArr[1].y;
            }
            if (Math.abs(gtaVarArr[1].getTranslationX()) < gtaVarArr[1].getMeasuredWidth() / 2.0f) {
                return gtaVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public bi9 getCurrentListView() {
        rsa rsaVar;
        gta gtaVar = this.V[0];
        int i = gtaVar.y;
        return i == 13 ? this.K.getCurrentListView() : i == 14 ? this.L.getCurrentListView() : (i != 12 || (rsaVar = this.J) == null) ? gtaVar.h : rsaVar.a.B0;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.f1[0].q;
    }

    public TextView getSaveItem() {
        return this.e0;
    }

    public t7 getSearchItem() {
        return this.b0;
    }

    public fd9 getSearchOptionsItem() {
        return this.g0;
    }

    public int getSectionContentAboveTop() {
        if (this.O1) {
            return Math.min(this.S1, this.Q1);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.w0.getCurrentTabId();
        pra praVar = this.M;
        if (praVar != null && currentTabId == 8) {
            int currentAlbumId = praVar.getCurrentAlbumId();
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
            gta[] gtaVarArr = this.V;
            if (i >= gtaVarArr.length) {
                return f;
            }
            gta gtaVar = gtaVarArr[i];
            if (gtaVar != null) {
                f = ((1.0f - Math.abs(gtaVar.getTranslationX() / getWidth())) * gtaVar.y) + f;
            }
            i++;
        }
    }

    public ArrayList<t1c> getThemeDescriptions() {
        ArrayList<t1c> arrayList = new ArrayList<>();
        arrayList.add(new t1c(this.o0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.t6));
        int i = p0c.t8;
        arrayList.add(new t1c(this.W, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        t7 t7Var = this.i0;
        if (t7Var != null) {
            arrayList.add(new t1c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        }
        t7 t7Var2 = this.h0;
        if (t7Var2 != null) {
            arrayList.add(new t1c(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        }
        Drawable[] drawableArr = {this.r0};
        int i3 = p0c.s8;
        ImageView imageView = this.q0;
        arrayList.add(new t1c(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (s1c) null, i3));
        arrayList.add(new t1c(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.p0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.w0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (s1c) null, p0c.pi));
        hsa hsaVar = this.w0;
        arrayList.add(new t1c(hsaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.oi));
        arrayList.add(new t1c(hsaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.ni));
        arrayList.add(new t1c(hsaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.qi));
        esa esaVar = this.F0;
        if (esaVar != null) {
            arrayList.add(new t1c(esaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (s1c) null, p0c.p7));
            arrayList.add(new t1c(esaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (s1c) null, p0c.o7));
            arrayList.add(new t1c(esaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (s1c) null, p0c.s7));
            arrayList.add(new t1c(esaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (s1c) null, p0c.u7));
        }
        final int i4 = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i4 >= gtaVarArr.length) {
                return arrayList;
            }
            s1c s1cVar = new s1c() { // from class: era
                @Override // s1c
                public final void b() {
                    gta[] gtaVarArr2 = kua.this.V;
                    int i5 = i4;
                    tra traVar = gtaVarArr2[i5].h;
                    if (traVar != null) {
                        int childCount = traVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = gtaVarArr2[i5].h.getChildAt(i6);
                            if (childAt instanceof oua) {
                                oua ouaVar = (oua) childAt;
                                for (int i7 = 0; i7 < 6; i7++) {
                                    ouaVar.a[i7].e.invalidate();
                                }
                            } else if (childAt instanceof d69) {
                                ((d69) childAt).z(0);
                            } else if (childAt instanceof wnc) {
                                ((wnc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // s1c
                public final void a(float f) {
                }
            };
            arrayList.add(new t1c(gtaVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.m8));
            arrayList.add(new t1c(gtaVarArr[i4].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.c6));
            arrayList.add(new t1c(gtaVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
            int i5 = p0c.b6;
            arrayList.add(new t1c(gtaVarArr[i4].h, 0, new Class[]{bi6.class}, new String[]{"progressBar"}, (Drawable[]) null, (s1c) null, i5));
            arrayList.add(new t1c(gtaVarArr[i4].h, 0, new Class[]{wnc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, s1cVar, p0c.h6));
            arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.I7));
            arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.J7));
            arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.K7));
            arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.L7));
            arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.M7));
            arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.N7));
            arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.O7));
            int i6 = p0c.c7;
            arrayList.add(new t1c(gtaVarArr[i4].h, TLObject.FLAG_13, new Class[]{jqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i6));
            int i7 = p0c.e7;
            arrayList.add(new t1c(gtaVarArr[i4].h, TLObject.FLAG_14, new Class[]{jqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i7));
            arrayList.add(new t1c(gtaVarArr[i4].h, 8, new Class[]{jqa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (s1c) null, p0c.ij));
            arrayList.add(new t1c(gtaVarArr[i4].h, 0, new Class[]{bi6.class}, new String[]{"progressBar"}, (Drawable[]) null, (s1c) null, i5));
            arrayList.add(new t1c(gtaVarArr[i4].h, TLObject.FLAG_13, new Class[]{fqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i6));
            arrayList.add(new t1c(gtaVarArr[i4].h, TLObject.FLAG_14, new Class[]{fqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i7));
            arrayList.add(new t1c(gtaVarArr[i4].h, TLObject.FLAG_13, new Class[]{mqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i6));
            arrayList.add(new t1c(gtaVarArr[i4].h, TLObject.FLAG_14, new Class[]{mqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i7));
            arrayList.add(new t1c(gtaVarArr[i4].h, TLObject.FLAG_13, new Class[]{oua.class}, (Paint) null, (Drawable[]) null, s1cVar, i6));
            arrayList.add(new t1c(gtaVarArr[i4].h, TLObject.FLAG_14, new Class[]{oua.class}, (Paint) null, (Drawable[]) null, s1cVar, i7));
            arrayList.add(new t1c(gtaVarArr[i4].h, 0, new Class[]{jz2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (s1c) null, p0c.ui));
            arrayList.add(new t1c(gtaVarArr[i4].h, TLObject.FLAG_13, new Class[]{jz2.class}, (Paint) null, (Drawable[]) null, s1cVar, i6));
            arrayList.add(new t1c(gtaVarArr[i4].h, TLObject.FLAG_14, new Class[]{jz2.class}, (Paint) null, (Drawable[]) null, s1cVar, i7));
            arrayList.add(new t1c(gtaVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.m0}, (s1c) null, p0c.V6));
            arrayList.add(new t1c(gtaVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A6));
            arrayList.add(new t1c(gtaVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.s6));
            i4++;
        }
    }

    public int getTopPanelShift() {
        return this.b2;
    }

    public final void h(jta jtaVar, e eVar, long j, int i) {
        String p = j > 0 ? moc.p(pk7.u1(eVar.getCurrentAccount()).Z1(Long.valueOf(j))) : bf2.K(pk7.u1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        j47.u(sb, pk7.u1(eVar.getCurrentAccount()).P2, "/", p, "/a/");
        sb.append(i);
        jtaVar.m2(R.drawable.media_share, new za9(this, sb.toString(), eVar, (byte) 29), wi6.M0(2131744269, null), false, true);
    }

    public final boolean h0(int i) {
        if (i == 0) {
            return true;
        }
        if (((i == 8 || z0(i)) && TextUtils.isEmpty(getStoriesHashtag())) || i == 9 || i == 11 || i == 13) {
            return true;
        }
        return i == 14 && this.L != null;
    }

    public final boolean h1(MotionEvent motionEvent, boolean z) {
        gta gtaVar;
        lra lraVar;
        int closestTab = getClosestTab();
        hsa hsaVar = this.w0;
        int i = -1;
        int i3 = hsaVar.P.get(hsaVar.n + (z ? 1 : -1), -1);
        pra praVar = this.M;
        if (praVar != null) {
            if (z0(closestTab) || closestTab == 8) {
                nwc nwcVar = praVar.b;
                i = nwcVar.c0.get(nwcVar.G + (z ? 1 : -1), -1);
            } else if (z0(i3) || i3 == 8) {
                i = praVar.getCurrentAlbumId();
            }
            if (i == 0) {
                i3 = 8;
            } else if (i > 0) {
                i3 = z1(i).a;
            }
        }
        if (i3 >= 0) {
            if (this.b0 == null || q()) {
                this.c0 = W(0.0f);
                P1(0.0f);
            } else {
                setSearchItemVisibility(y0() ? 8 : 4);
                this.c0 = 0.0f;
            }
            if ((!this.J0 || getSelectedTab() != 11) && (!p() || !this.o1 || (getClosestTab() != 8 && !z0(getClosestTab())))) {
                gta[] gtaVarArr = this.V;
                gta gtaVar2 = gtaVarArr[0];
                if (gtaVar2 != null && gtaVar2.y == 13 && (lraVar = this.K) != null) {
                    bs0 bs0Var = lraVar.n;
                    if (!z) {
                    }
                }
                gta gtaVar3 = gtaVarArr[0];
                mra mraVar = this.L;
                if (gtaVar3 != null && gtaVar3.y == 14 && mraVar != null) {
                    bs0 bs0Var2 = mraVar.h;
                    if (!z) {
                    }
                }
                if ((!this.o1 || (gtaVar = gtaVarArr[0]) == null || gtaVar.y != 13) && ((mraVar == null || !mraVar.h()) && (praVar == null || !praVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.k1 = false;
                    this.j1 = true;
                    this.l1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    hsaVar.setEnabled(false);
                    gta gtaVar4 = gtaVarArr[1];
                    gtaVar4.y = i3;
                    gtaVar4.setVisibility(0);
                    this.X0 = z;
                    D1(true);
                    if (z) {
                        gtaVarArr[1].setTranslationX(gtaVarArr[0].getMeasuredWidth());
                    } else {
                        gtaVarArr[1].setTranslationX(-gtaVarArr[0].getMeasuredWidth());
                    }
                    Z0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void i(jta jtaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = jtaVar.m2(R.drawable.msg_zoomin, new Runnable(this) { // from class: yqa
            public final /* synthetic */ kua b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                kua kuaVar = this.b;
                switch (b2) {
                    case 0:
                        kuaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        kuaVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, wi6.M0(2131748319, null), false, false);
        final byte b2 = 1;
        viewArr[1] = jtaVar.m2(R.drawable.msg_zoomout, new Runnable(this) { // from class: yqa
            public final /* synthetic */ kua b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                kua kuaVar = this.b;
                switch (b22) {
                    case 0:
                        kuaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        kuaVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, wi6.M0(2131748318, null), false, false);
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
        mra mraVar = this.L;
        if (mraVar != null && mraVar.h()) {
            return mraVar.g();
        }
        pra praVar = this.M;
        if (praVar == null || !praVar.f) {
            return false;
        }
        if (praVar.a()) {
            return true;
        }
        hua reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.v1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void j(tra traVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = traVar.getChildCount();
        View view = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = traVar.getChildAt(i3);
            if (childAt instanceof po4) {
                view = childAt;
            }
        }
        if (view != null) {
            traVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new lsa(this, traVar, sparseBooleanArray, (po4) view, i));
    }

    public final void j0() {
        bm.r(this.A0);
        im1 im1Var = this.y0;
        if (im1Var.getTag() == null) {
            return;
        }
        im1Var.setTag(null);
        AnimatorSet animatorSet = this.z0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.z0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.z0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.z0.playTogether(ObjectAnimator.ofFloat(im1Var, (Property<im1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(im1Var, (Property<im1, Float>) View.TRANSLATION_Y, (-bm.M(48.0f)) + this.C0));
        this.z0.setInterpolator(a73.g);
        this.z0.addListener(new jsa(this, (byte) 0));
        this.z0.start();
    }

    public final void j1(gi9 gi9Var) {
        if (gi9Var instanceof eua) {
            ArrayList arrayList = this.s0;
            ArrayList arrayList2 = this.t0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (gi9Var == this.x) {
            ArrayList arrayList3 = this.u0;
            ArrayList arrayList4 = this.v0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        tta ttaVar = this.y;
        if (gi9Var == ttaVar) {
            ttaVar.r = null;
        }
    }

    @Override // ei3
    public final void k(ii3 ii3Var) {
        e eVar = this.h1;
        if (eVar == null || !eVar.getMessagesController().Q1().J(ii3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        qob orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = ii3Var.getDialogId();
        gib a = gib.a((bi9) ii3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? bm.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    @Override // ei3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof ol5);
    }

    public final void l1(int i) {
        hsa hsaVar;
        if (this.z1 || (hsaVar = this.w0) == null) {
            return;
        }
        this.O0 = true;
        hsaVar.h(null, i, hsaVar.Q.get(i));
    }

    public final void m(boolean z) {
        fd9 fd9Var = this.g0;
        if (fd9Var == null || this.J1 == z) {
            return;
        }
        this.J1 = z;
        if (z || fd9Var.getAnimatedDrawable().b0 >= 20) {
            fd9Var.getAnimatedDrawable().L(this.J1 ? 50 : 100);
        } else {
            fd9Var.getAnimatedDrawable().L(0);
        }
        fd9Var.getAnimatedDrawable().start();
    }

    public final void m1(float f, int i) {
        hsa hsaVar = this.w0;
        if (hsaVar != null) {
            hsaVar.j(f, z0(i) ? 8 : i);
        }
        pra praVar = this.M;
        if (praVar != null) {
            nwc nwcVar = praVar.b;
            if (z0(i)) {
                nwcVar.h(f, y1(i));
            } else if (i == 8) {
                nwcVar.h(f, 0);
            }
        }
    }

    public final void n() {
        int i = this.P1;
        int i3 = this.b2;
        q1((bm.M(6.666f) + i) - j2, this.D0);
        int i4 = i + i3;
        q1(i4, this.w0);
        q1(i4, this.p0);
        q1(bm.M(52.0f) + i + i3, this.y0);
        q1(bm.M(4.0f) + i + i3, this.x0);
        q1(bm.M(48.0f) + i + i3, this.M);
        if (this.X1 != i3) {
            this.X1 = i3;
            Runnable runnable = this.W1;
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
            gta[] gtaVarArr = this.V;
            if (i >= gtaVarArr.length) {
                if (this.d == 0) {
                    ysa ysaVar = this.N;
                    ysaVar.d = chatFull;
                    ysaVar.e = arrayList;
                }
                S1(true);
                for (int i3 = 0; i3 < gtaVarArr.length; i3++) {
                    gta gtaVar = gtaVarArr[i3];
                    if (gtaVar.y == 7 && gtaVar.h.getAdapter() != null) {
                        bm.t2(gtaVarArr[i3].h);
                    }
                }
                return;
            }
            gta gtaVar2 = gtaVarArr[i];
            if (gtaVar2.y == 7 && gtaVar2.h.getAdapter() != null && gtaVarArr[i].h.getAdapter().b() != 0 && this.h1.getMessagesController().Q1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean o0() {
        TLRPC.User Z1;
        long j = this.Z0;
        return j > 0 && (Z1 = pk7.u1(this.h1.getCurrentAccount()).Z1(Long.valueOf(j))) != null && Z1.bot;
    }

    public final void o1(int i, int i3, int i4, int i5) {
        byte b = 1;
        this.O1 = true;
        this.P1 = i;
        this.Q1 = i3;
        this.R1 = i4;
        this.L1 = i5;
        n();
        mra mraVar = this.L;
        if (mraVar != null) {
            if (mraVar.N != i3 || mraVar.O != i4) {
                mraVar.N = i3;
                mraVar.O = i4;
                mraVar.setClipChildren(i3 == 0 && i4 == 0);
                mraVar.h.setClipChildren(i3 == 0 && i4 == 0);
                mraVar.q();
            }
            J1();
        }
        for (gta gtaVar : this.V) {
            if (gtaVar != null) {
                gtaVar.setClipChildren(false);
                M1(gtaVar);
                setPageOverscan(gtaVar.h);
                int paddingTop = gtaVar.h.getPaddingTop();
                tra traVar = gtaVar.h;
                int paddingLeft = traVar.getPaddingLeft();
                tra traVar2 = gtaVar.h;
                int U = U(gtaVar.y);
                traVar2.h3 = U;
                int paddingRight = gtaVar.h.getPaddingRight();
                tra traVar3 = gtaVar.h;
                int T = T(y0());
                traVar3.i3 = T;
                traVar.setPadding(paddingLeft, U, paddingRight, T);
                int paddingTop2 = paddingTop - gtaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(gtaVar.h, new tqa(gtaVar, paddingTop2, b));
                }
                gtaVar.r.setPadding(0, i, 0, i5);
                rsa rsaVar = this.J;
                if (rsaVar != null && rsaVar.getParent() == gtaVar) {
                    q1(bm.M(56.0f) + i, rsaVar);
                }
                lra lraVar = this.K;
                if (lraVar != null && lraVar.getParent() == gtaVar) {
                    q1(i, lraVar);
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
            gta[] gtaVarArr = this.V;
            if (i >= gtaVarArr.length) {
                return;
            }
            tra traVar = gtaVarArr[i].h;
            if (traVar != null) {
                traVar.getViewTreeObserver().addOnPreDrawListener(new msa(this, i, b));
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return D() || this.w0.I || onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        kua kuaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        ata ataVar = this.p1;
        int i6 = 0;
        int height = ataVar.e() != null ? ataVar.e().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i3);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt == null || childAt.getVisibility() == 8) {
                kuaVar = this;
                i4 = i;
            } else if (childAt instanceof gta) {
                kuaVar = this;
                i4 = i;
                kuaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                tra traVar = ((gta) childAt).h;
                traVar.setPadding(traVar.getPaddingLeft(), traVar.f3, traVar.getPaddingRight(), traVar.g3);
            } else {
                kuaVar = this;
                i4 = i;
                i5 = i3;
                kuaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                i6++;
                this = kuaVar;
                i = i4;
                i3 = i5;
            }
            i5 = i3;
            i6++;
            this = kuaVar;
            i = i4;
            i3 = i5;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.z1) {
            e eVar = this.h1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).h() && !D() && !s0()) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.n1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.n1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    in5 in5Var = this.q1;
                    if (in5Var != null) {
                        in5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.j1 && !this.k1) {
                    if (motionEvent.getY() >= bm.M(90.0f) + this.P1) {
                        this.i1 = motionEvent.getPointerId(0);
                        this.k1 = true;
                        this.l1 = (int) motionEvent.getX();
                        this.m1 = (int) motionEvent.getY();
                        this.n1.clear();
                        return this.j1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.i1) {
                    int x = (int) (motionEvent.getX() - this.l1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.m1);
                    boolean z = this.j1;
                    gta[] gtaVarArr = this.V;
                    if (z && (!this.X0 ? x < 0 : x > 0)) {
                        if (!h1(motionEvent, x < 0)) {
                            this.k1 = true;
                            this.j1 = false;
                            gtaVarArr[0].setTranslationX(0.0f);
                            gtaVarArr[1].setTranslationX(this.X0 ? gtaVarArr[0].getMeasuredWidth() : -gtaVarArr[0].getMeasuredWidth());
                            m1(0.0f, gtaVarArr[1].y);
                            Z0(getTabProgress());
                        }
                    }
                    if (this.k1 && !this.j1) {
                        if (Math.abs(x) >= bm.d1(true, 0.3f) && Math.abs(x) > abs) {
                            h1(motionEvent, x < 0);
                        }
                    } else if (this.j1) {
                        gtaVarArr[0].setTranslationX(x);
                        if (this.X0) {
                            gtaVarArr[1].setTranslationX(gtaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            gtaVarArr[1].setTranslationX(x - gtaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / gtaVarArr[0].getMeasuredWidth();
                        if (q()) {
                            this.c0 = W(abs2);
                            P1(abs2);
                            float V = V(abs2);
                            this.d0 = V;
                            this.f0.setVisibility((V == 0.0f || !q() || n0()) ? 4 : 0);
                        } else {
                            this.c0 = 0.0f;
                        }
                        L1(false);
                        m1(abs2, gtaVarArr[1].y);
                        Z0(getTabProgress());
                        Y0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.i1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    x1(motionEvent);
                }
                return this.j1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean o0 = o0();
        long j = this.Z0;
        e eVar = this.h1;
        if (o0) {
            TLRPC.User Z1 = pk7.u1(eVar.getCurrentAccount()).Z1(Long.valueOf(j));
            return Z1 != null && Z1.bot && Z1.bot_can_edit;
        }
        if (y0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().Q1().g(j);
    }

    public final boolean p0() {
        e eVar;
        if (this.T0 == null || (eVar = this.h1) == null) {
            return false;
        }
        return bf2.V(eVar.getMessagesController().M0(Long.valueOf(this.T0.id)));
    }

    public final void p1(int i, boolean z) {
        this.o0.a(i, z);
        dxa dxaVar = this.f;
        if (dxaVar != null) {
            dxaVar.X(i, z);
        }
    }

    public boolean q() {
        return !(this instanceof ol5);
    }

    public final boolean q0() {
        if (u0()) {
            return true;
        }
        int closestTab = getClosestTab();
        if (p() && this.o1) {
            return closestTab == 8 || closestTab == 13 || z0(closestTab);
        }
        return false;
    }

    public void r1(boolean z) {
        if (this.o1 != z) {
            this.o1 = z;
            W0();
            byte b = 1;
            dxa dxaVar = this.f;
            if (dxaVar != null) {
                if (z) {
                    R1();
                    dxaVar.e0();
                } else {
                    dxaVar.K();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.p0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.B1 = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.B1.setDuration(180L);
            this.B1.addListener(new uma(b, this, z));
            this.B1.start();
            if (z) {
                R1();
            }
        }
    }

    public final boolean s() {
        gta gtaVar;
        gta[] gtaVarArr = this.V;
        if (gtaVarArr != null && (gtaVar = gtaVarArr[0]) != null) {
            boolean m0 = m0(gtaVar.y);
            int i = this.c1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean s0() {
        gta[] gtaVarArr = this.V;
        if (gtaVarArr == null) {
            return false;
        }
        for (gta gtaVar : gtaVarArr) {
            if (gtaVar != null && gtaVar.e()) {
                return true;
            }
        }
        return false;
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        TLRPC.ChatFull chatFull2 = this.T0;
        boolean z = chatFull2 != null && chatFull2.stories_pinned_available;
        this.T0 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.S0 == 0) {
                this.S0 = -j;
                int i = 0;
                while (true) {
                    zta[] ztaVarArr = this.f1;
                    if (i >= ztaVarArr.length) {
                        break;
                    }
                    if (ztaVarArr[i].b[1].size() == 0) {
                        zta ztaVar = ztaVarArr[i];
                        ztaVar.j[1] = this.T0.migrated_from_max_id;
                        ztaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.T0;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        hsa hsaVar = this.w0;
        if (hsaVar != null) {
            hsaVar.setInitialTabId(n0() ? 9 : 8);
        }
        S1(true);
        D1(false);
    }

    public void setCommonGroupsCount(int i) {
        if (this.d == 0) {
            this.L0[6] = i;
        }
        S1(true);
        z();
    }

    public void setForwardRestrictedHint(in5 in5Var) {
        this.q1 = in5Var;
    }

    public void setMergeDialogId(long j) {
        this.S0 = j;
    }

    public void setNewMediaCounts(int[] iArr) {
        int[] iArr2;
        int i = 0;
        while (true) {
            iArr2 = this.L0;
            if (i > 6 || iArr2[i] >= 0) {
                break;
            } else {
                i++;
            }
        }
        System.arraycopy(iArr, 0, iArr2, 0, 6);
        S1(true);
        z();
        if (this.N0 != -1) {
            int[] iArr3 = this.g1.a;
            if (iArr3[0] >= 0 && iArr3[1] >= 0) {
                hsa hsaVar = this.w0;
                int currentTabId = hsaVar.getCurrentTabId();
                if (currentTabId == this.N0 && !this.O0 && p0() && currentTabId != hsaVar.getFirstTabId()) {
                    int firstTabId = hsaVar.getFirstTabId();
                    hsaVar.setInitialTabId(firstTabId);
                    this.V[0].y = firstTabId;
                    D1(false);
                }
                this.N0 = -1;
            }
        }
        if (iArr2[0] >= 0) {
            M0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.W1 = runnable;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i3, int i4, int i5) {
        this.y1 = i3;
        int i6 = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i6 >= gtaVarArr.length) {
                break;
            }
            gtaVarArr[i6].setTranslationY(this.y1);
            i6++;
        }
        rm3 rm3Var = this.D0;
        if (rm3Var == null) {
            esa esaVar = this.F0;
            if (esaVar != null) {
                esaVar.setTranslationY(bm.M(48.0f) + i3);
            }
        } else if (rm3Var != null) {
            rm3Var.setTranslationY(this.y1);
        }
        this.C0 = i3;
        im1 im1Var = this.y0;
        im1Var.setTranslationY((im1Var.getTag() == null ? -bm.M(48.0f) : 0) + this.C0);
    }

    public void setPagesGlassEngine(x45 x45Var) {
        this.T1 = x45Var;
        mra mraVar = this.L;
        if (mraVar != null) {
            mraVar.setGlassEngine(x45Var);
        }
        for (gta gtaVar : this.V) {
            if (gtaVar != null) {
                gtaVar.h.setCaptureSectionsDecoratorAllowed(true);
                x45Var.b(gtaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.L1 != i) {
            this.L1 = i;
            gta[] gtaVarArr = this.V;
            if (gtaVarArr != null) {
                for (gta gtaVar : gtaVarArr) {
                    if (gtaVar != null) {
                        tra traVar = gtaVar.h;
                        int paddingLeft = traVar.getPaddingLeft();
                        tra traVar2 = gtaVar.h;
                        int i3 = traVar2.f3;
                        int paddingRight = traVar2.getPaddingRight();
                        tra traVar3 = gtaVar.h;
                        int T = T(y0());
                        traVar3.i3 = T;
                        traVar.setPadding(paddingLeft, i3, paddingRight, T);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.S1 != i) {
            this.S1 = i;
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
            gta[] gtaVarArr = this.V;
            if (i >= gtaVarArr.length) {
                return;
            }
            H1(gtaVarArr[i], true);
            i++;
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        TLRPC.UserFull userFull2 = this.U0;
        boolean z = userFull2 != null && userFull2.stories_pinned_available;
        this.U0 = userFull;
        S1(true);
        if (userFull == null || z == userFull.stories_pinned_available) {
            return;
        }
        l1(8);
    }

    public void setVisibleHeight(int i) {
        int M;
        this.A1 = i;
        int i3 = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i3 >= gtaVarArr.length) {
                break;
            }
            dsa dsaVar = gtaVarArr[i3].r;
            int measuredHeight = getMeasuredHeight();
            gta gtaVar = gtaVarArr[i3];
            dsa dsaVar2 = gtaVar.r;
            int i4 = gtaVar.y;
            boolean z = i4 == 8 || z0(i4);
            int M2 = bm.M(12.0f) + bm.M(48.0f) + this.P1 + (z ? bm.M(42.0f) : 0);
            if (dsaVar2.a.getMeasuredHeight() > 0) {
                M = dsaVar2.a.getMeasuredHeight();
            } else {
                M = bm.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, bm.M(30.0f) + (((M2 << 1) + M) - (dsaVar2.getPaddingTop() - dsaVar2.getPaddingBottom()))))) / 2.0f;
            dsaVar.setTranslationY(f);
            gtaVarArr[i3].n.setTranslationY(-f);
            i3++;
        }
        lra lraVar = this.K;
        if (lraVar != null) {
            lraVar.setVisibleHeight(i);
        }
        mra mraVar = this.L;
        if (mraVar != null) {
            mraVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        gta gtaVar;
        gta[] gtaVarArr = this.V;
        if (gtaVarArr != null && (gtaVar = gtaVarArr[0]) != null && (!this.a1 || !m0(gtaVar.y))) {
            boolean m0 = m0(gtaVarArr[0].y);
            int i = this.c1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[0];
        return (gtaVar == null || gtaVar.h.getFastScroll() == null || !gtaVarArr[0].h.getFastScroll().n) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t1(int i, boolean z) {
        int i3;
        gta Q;
        kta ktaVar;
        if (z && getY() != 0.0f && this.c) {
            return;
        }
        if (z && m0(i) && X(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.Z0);
        bundle.putLong("topic_id", this.d);
        zta[] ztaVarArr = this.f1;
        if (z && (Q = Q(0)) != null) {
            ArrayList arrayList = ztaVarArr[0].e;
            int K0 = Q.s.K0();
            if (K0 >= 0) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        ktaVar = null;
                        break;
                    } else {
                        if (K0 <= ((kta) arrayList.get(i4)).b) {
                            ktaVar = (kta) arrayList.get(i4);
                            break;
                        }
                        i4++;
                    }
                }
                if (ktaVar == null) {
                    ktaVar = (kta) o40.h(1, arrayList);
                }
                if (ktaVar != null) {
                    i3 = ktaVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    v91 v91Var = new v91(ztaVarArr[0].q, i3, bundle);
                    v91Var.N = new oq9((Object) this, (byte) 6);
                    this.h1.presentFragment(v91Var);
                }
            }
        }
        i3 = 0;
        if (i != 9) {
        }
        v91 v91Var2 = new v91(ztaVarArr[0].q, i3, bundle);
        v91Var2.N = new oq9((Object) this, (byte) 6);
        this.h1.presentFragment(v91Var2);
    }

    public final boolean u0() {
        mra mraVar = this.L;
        if (mraVar != null && mraVar.h()) {
            return true;
        }
        pra praVar = this.M;
        return praVar != null && praVar.f;
    }

    public final void u1(int i) {
        int y1 = y1(getClosestTab());
        pra praVar = this.M;
        if (y1 != i) {
            if (praVar != null) {
                praVar.b.f(i, praVar.d.i(i));
                return;
            }
            return;
        }
        praVar.setReorderingAlbums(true);
        jua z1 = z1(i);
        iua iuaVar = z1.c;
        gta Q = Q(z1.a);
        if (Q == null) {
            return;
        }
        tra traVar = Q.h;
        for (int i3 = 0; i3 < traVar.getChildCount(); i3++) {
            View childAt = traVar.getChildAt(i3);
            if (childAt instanceof nua) {
                ((nua) childAt).l(true, true);
            }
        }
        if (iuaVar != null) {
            if (!iuaVar.y) {
                iuaVar.y = true;
            }
            this.v1 = iuaVar.P();
        }
        L1(true);
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.s1.a(d0(p0c.X5));
            pe0 pe0Var = this.r0;
            if (pe0Var != null) {
                pe0Var.a(d0(p0c.s8));
            }
            NumberTextView numberTextView = this.o0;
            if (numberTextView != null) {
                numberTextView.setTextColor(d0(p0c.s8));
            }
            F1();
            invalidate();
            for (gta gtaVar : this.V) {
                if (gtaVar != null && gtaVar.M) {
                    gtaVar.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final boolean v0(int i) {
        return i == 7 ? this.p1.X() : (w0() || i == 0 || m0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    public final void v1() {
        int i = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i >= gtaVarArr.length) {
                return;
            }
            int childCount = gtaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = gtaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof jz2) {
                    ImageReceiver photoImage = ((jz2) childAt).getPhotoImage();
                    if (i == 0) {
                        photoImage.u0 = true;
                        photoImage.u0(false);
                    } else {
                        photoImage.u0 = false;
                        photoImage.v0();
                    }
                }
            }
            i++;
        }
    }

    public final void w() {
        pc5 pc5Var;
        View[] viewPages;
        lra lraVar = this.K;
        if (lraVar != null && (viewPages = lraVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof ls0) {
                    ((ls0) view).h.c();
                }
            }
        }
        gta[] gtaVarArr = this.V;
        if (gtaVarArr != null) {
            for (gta gtaVar : gtaVarArr) {
                if (gtaVar != null && (pc5Var = gtaVar.L) != null) {
                    pc5Var.c();
                }
            }
        }
    }

    public boolean w0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void w1(boolean z) {
        jua z1 = z1(y1(getClosestTab()));
        iua iuaVar = z1.c;
        if (iuaVar != null && iuaVar.s != null) {
            ArrayList P = iuaVar.P();
            ArrayList arrayList = this.v1;
            boolean z2 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.v1 == null || z2) {
                    iuaVar.s.C(P, true);
                }
            } else if (z2) {
                iuaVar.s.C(this.v1, false);
                iuaVar.f();
            }
        }
        this.v1 = null;
        pra praVar = this.M;
        if (z) {
            praVar.setReorderingAlbums(false);
        } else {
            praVar.d(false, false);
        }
        gta Q = Q(z1.a);
        if (Q != null) {
            tra traVar = Q.h;
            for (int i = 0; i < traVar.getChildCount(); i++) {
                View childAt = traVar.getChildAt(i);
                if (childAt instanceof nua) {
                    ((nua) childAt).l(false, true);
                }
            }
        }
        if (iuaVar == null || !iuaVar.y) {
            return;
        }
        iuaVar.y = false;
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        lra lraVar;
        rsa rsaVar;
        mra mraVar;
        gta[] gtaVarArr = this.V;
        int length = gtaVarArr.length;
        for (int i = 0; i < length; i++) {
            gta gtaVar = gtaVarArr[i];
            if (gtaVar != null && gtaVar.getVisibility() == 0) {
                if (gtaVar.P != null) {
                    RectF rectF2 = this.V1;
                    if (rwc.c(gtaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        gtaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (gtaVar.y == 14 && (mraVar = this.L) != null && mraVar.getParent() == gtaVar) {
                    for (View view : mraVar.h.getViewPages()) {
                        if ((view instanceof x49) && view.getVisibility() == 0) {
                            za zaVar = ((x49) view).f;
                            dm0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    bi9 currentListView = (gtaVar.y == 12 && (rsaVar = this.J) != null && rsaVar.getParent() == gtaVar) ? rsaVar.a.B0 : (gtaVar.y == 13 && (lraVar = this.K) != null && lraVar.getParent() == gtaVar) ? lraVar.getCurrentListView() : gtaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        dm0.a(currentListView, canvas, rectF, currentListView, viewGroup);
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
        float f3;
        float measuredWidth;
        VelocityTracker velocityTracker = this.n1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.G0);
            byte b = 1;
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f3 = 0.0f;
            } else {
                f = this.n1.getXVelocity();
                f3 = this.n1.getYVelocity();
                if (!this.j1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f3)) {
                    h1(motionEvent, f < 0.0f);
                }
            }
            if (this.j1) {
                gta[] gtaVarArr = this.V;
                float x = gtaVarArr[0].getX();
                this.V0 = new AnimatorSet();
                this.Y0 = Math.abs(x) < ((float) gtaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f3));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new bca(this, (byte) 8));
                boolean z = this.Y0;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.X0;
                    AnimatorSet animatorSet = this.V0;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(gtaVarArr[0], (Property<gta, Float>) property, 0.0f), ObjectAnimator.ofFloat(gtaVarArr[1], (Property<gta, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(gtaVarArr[0], (Property<gta, Float>) property, 0.0f), ObjectAnimator.ofFloat(gtaVarArr[1], (Property<gta, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = gtaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.X0;
                    AnimatorSet animatorSet2 = this.V0;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gtaVarArr[0], (Property<gta, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(gtaVarArr[1], (Property<gta, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gtaVarArr[0], (Property<gta, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(gtaVarArr[1], (Property<gta, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.V0.setInterpolator(g2);
                int measuredWidth2 = getMeasuredWidth();
                float f4 = measuredWidth2 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                this.V0.setDuration(Math.max(xw7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.V0.addListener(new jsa(this, b));
                this.V0.start();
                this.W0 = true;
                this.j1 = false;
                Y0();
            } else {
                this.k1 = false;
                setHeaderEnabled(true);
                this.w0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.n1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.n1 = null;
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
        kua kuaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        gta Q = Q(0);
        if (Q != null && Q.getMeasuredHeight() > 0 && Q.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(Q.getMeasuredWidth(), Q.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                zf4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.u1 = true;
                Q.h.draw(new Canvas(bitmap2));
                View view = new View(Q.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                Q.addView(view);
                kuaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new z12(kuaVar, view, Q, bitmap2, (byte) 5)).start();
                Q.h.setAlpha(0.0f);
                Q.h.animate().alpha(1.0f).setUpdateListener(new bca(Q, (byte) 9)).setDuration(200L).start();
                cua cuaVar = kuaVar.g1;
                int[] iArr = cuaVar.c;
                arrayList = cuaVar.n[0].a;
                zta[] ztaVarArr = kuaVar.f1;
                zta ztaVar = ztaVarArr[0];
                int[] iArr2 = ztaVar.f;
                iArr2[1] = 0;
                b = ztaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                ztaVar.h = false;
                long j = kuaVar.Z0;
                kuaVar.B0(0, !qi3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                kuaVar.M0(false);
                kuaVar.p1.V();
                boolean B = qi3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    fc7 fc7Var = (fc7) arrayList.get(i);
                    zta ztaVar2 = ztaVarArr[0];
                    byte b2 = ztaVar2.q;
                    if (b2 == 0) {
                        ztaVar2.a(fc7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (fc7.b4(fc7Var.k)) {
                            ztaVarArr[0].a(fc7Var, 0, false, B);
                        }
                    } else if (!fc7.b4(fc7Var.k)) {
                        ztaVarArr[0].a(fc7Var, 0, false, B);
                    }
                }
            }
        }
        kuaVar = this;
        cua cuaVar2 = kuaVar.g1;
        int[] iArr3 = cuaVar2.c;
        arrayList = cuaVar2.n[0].a;
        zta[] ztaVarArr2 = kuaVar.f1;
        zta ztaVar3 = ztaVarArr2[0];
        int[] iArr22 = ztaVar3.f;
        iArr22[1] = 0;
        b = ztaVar3.q;
        if (b != 0) {
        }
        ztaVar3.h = false;
        long j3 = kuaVar.Z0;
        kuaVar.B0(0, !qi3.B(j3) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        kuaVar.M0(false);
        kuaVar.p1.V();
        boolean B2 = qi3.B(j3);
        while (i < arrayList.size()) {
        }
    }

    public boolean y0() {
        return false;
    }

    public final int y1(int i) {
        jua A1 = A1(i);
        if (A1 == null) {
            return -1;
        }
        return A1.b;
    }

    public final void z() {
        hsa hsaVar = this.w0;
        if (hsaVar.e(hsaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = hsaVar.getFirstTabId();
        hsaVar.setInitialTabId(firstTabId);
        this.V[0].y = firstTabId;
        D1(false);
        int[] iArr = this.g1.a;
        this.N0 = (iArr[0] < 0 || iArr[1] < 0) ? hsaVar.getCurrentTabId() : -1;
    }

    public final jua z1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.Y1;
        jua juaVar = (jua) hashMap.get(valueOf);
        if (juaVar != null) {
            return juaVar;
        }
        jua juaVar2 = new jua(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), juaVar2);
        this.Z1.put(Integer.valueOf(juaVar2.a), Integer.valueOf(i));
        return juaVar2;
    }

    public void Q0() {
    }

    public void W0() {
    }

    @Override // ei3
    public final void r() {
    }

    public void P0(SparseArray sparseArray) {
    }

    public void X0(boolean z) {
    }

    public int i1(int i) {
        return i;
    }

    @Override // ei3
    public final void o(ii3 ii3Var) {
    }

    @Override // ei3
    public final void u(ii3 ii3Var) {
    }

    @Override // ei3
    public final void v(ii3 ii3Var) {
    }
}

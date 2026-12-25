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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class a1b extends FrameLayout implements w6c, r28, wl3, on9 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final km3 j2 = new km3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = cn.M(7.0f);
    public static final int m2 = cn.M(7.0f) + cn.M(14.0f);
    public final wya A0;
    public final y3b A1;
    public final do1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final gxa D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final hq3 G0;
    public long G1;
    public final rza H;
    public final FrameLayout H0;
    public boolean H1;
    public final pza I;
    public final vya I0;
    public int I1;
    public final nza J;
    public final int J0;
    public final fza J1;
    public final l0b K;
    public final Paint K0;
    public nob K1;
    public final m0b L;
    public boolean L0;
    public float L1;
    public final iza M;
    public boolean M0;
    public boolean M1;
    public final cya N;
    public pl9 N0;
    public SpannableStringBuilder N1;
    public final dya O;
    public final int[] O0;
    public int O1;
    public final gya P;
    public int P0;
    public jo0 P1;
    public final oza Q;
    public int Q0;
    public mo0 Q1;
    public final j76 R;
    public boolean R0;
    public boolean R1;
    public final kza S;
    public final SparseArray[] S0;
    public int S1;
    public final mza T;
    public int T0;
    public int T1;
    public final xza U;
    public boolean U0;
    public int U1;
    public final xza V;
    public long V0;
    public int V1;
    public final xza W;
    public TLRPC.ChatFull W0;
    public ia5 W1;
    public TLRPC.UserFull X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final uza a0;
    public boolean a1;
    public int a2;
    public final nt4 b;
    public final wza[] b0;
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
    public final v3b f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final nya g1;
    public int g2;
    public final c4b h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final p0b[] i1;
    public final yi9 j0;
    public final s0b j1;
    public final t7 k0;
    public final e k1;
    public final t7 l0;
    public int l1;
    public final t7 m0;
    public boolean m1;
    public final u0b n;
    public final t7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final o0b r;
    public final NumberTextView r0;
    public boolean r1;
    public final n0b s;
    public final LinearLayout s0;
    public final qza s1;
    public final ImageView t0;
    public ss5 t1;
    public final ag0 u0;
    public final z6c u1;
    public final ArrayList v0;
    public final fb5 v1;
    public final n0b w;
    public final ArrayList w0;
    public final qqa w1;
    public final n0b x;
    public final ArrayList x0;
    public boolean x1;
    public final j0b y;
    public final ArrayList y0;
    public ArrayList y1;
    public final yya z0;
    public v79 z1;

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
    /* JADX WARN: Type inference failed for: r1v0, types: [a1b, android.view.View, android.view.ViewGroup, java.lang.Object, r28] */
    /* JADX WARN: Type inference failed for: r1v1, types: [a1b] */
    /* JADX WARN: Type inference failed for: r1v2, types: [a1b, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, android.view.ViewGroup, hq3, lo] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.view.View, uda, wya] */
    /* JADX WARN: Type inference failed for: r4v23, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r55v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v37, types: [bn9] */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [jo0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a1b(Context context, long j, s0b s0bVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i3, int i4, e eVar, qza qzaVar, int i5, z6c z6cVar, jo0 jo0Var) {
        super(context);
        int[] iArr;
        TLRPC.ProfileTab profileTab;
        int i6;
        p0b[] p0bVarArr;
        int i7;
        wya wyaVar;
        int i8;
        l0b l0bVar;
        float f;
        float f2;
        c4b c4bVar;
        t7 t7Var;
        boolean o0;
        v3b v3bVar;
        boolean z;
        ?? r8;
        int i9;
        int i10;
        ?? r14;
        wza[] wzaVarArr;
        gya gyaVar;
        ?? r142;
        ?? r1;
        gya gyaVar2;
        boolean z2;
        int i11;
        int i12;
        wza wzaVar;
        iya iyaVar;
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
        z6c z6cVar2 = z6cVar;
        r12.b0 = new wza[2];
        r12.v0 = new ArrayList(10);
        r12.w0 = new ArrayList(10);
        r12.x0 = new ArrayList(10);
        r12.y0 = new ArrayList(10);
        r12.D0 = new gxa(r12, (byte) 15);
        r12.E0 = new ArrayList();
        r12.K0 = new Paint();
        r12.Q0 = -1;
        r12.S0 = new SparseArray[]{new SparseArray(), new SparseArray()};
        r12.d1 = false;
        r12.e1 = false;
        r12.f1 = new int[]{3, 3};
        r12.g1 = new nya(r12);
        r12.h1 = -5.0f;
        r12.i1 = new p0b[9];
        r12.F1 = new SparseArray();
        r12.I1 = -1;
        r12.J1 = new fza(r12);
        r12.L1 = 0.0f;
        r12.V1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        r12.Y1 = new RectF();
        r12.a2 = -1;
        r12.b2 = new HashMap();
        r12.c2 = new HashMap();
        r12.f2 = true;
        fb5 fb5Var = new fb5();
        r12.v1 = fb5Var;
        fb5Var.a(r12.d0(d7c.X5));
        jo0 jo0Var2 = jo0Var == null ? new jo0(fb5Var, fb5Var, fb5Var) : jo0Var;
        r12.c = i5;
        r12.u1 = z6cVar2;
        nt4 nt4Var = new nt4(context2, z6cVar2);
        r12.b = nt4Var;
        nt4Var.setIsSingleCell(true);
        TLRPC.User b2 = eVar.getMessagesController().b2(Long.valueOf(j3));
        r12.j1 = s0bVar;
        r12.s1 = qzaVar;
        int[] iArr3 = s0bVar.c;
        long j4 = s0bVar.s;
        r12.d = j4;
        int[] iArr4 = {iArr3[0], iArr3[1], iArr3[2], iArr3[3], iArr3[4], iArr3[5], j4 == 0 ? i : 0, iArr3[7], iArr3[8]};
        r12.O0 = iArr4;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            if (chatFull2 == null) {
                iArr = iArr4;
                profileTab = null;
                jo0 jo0Var3 = jo0Var2;
                if (i3 != 14 || i3 == 10 || i3 == 11 || i3 == 6) {
                    r12.P0 = i3;
                } else if (b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit) {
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
                        if (fh2.V(eVar.getMessagesController().O0(Long.valueOf(-j3)))) {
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
                                    iArr2 = s0bVar.a;
                                    if (iArr2[0] >= 0 && iArr2[c] >= 0) {
                                        i14 = -1;
                                    }
                                    r12.Q0 = i14;
                                }
                            }
                            c = 1;
                            r12.P0 = i14;
                            iArr2 = s0bVar.a;
                            if (iArr2[0] >= 0) {
                                i14 = -1;
                            }
                            r12.Q0 = i14;
                        } else {
                            c = 1;
                        }
                        i14 = 14;
                        r12.P0 = i14;
                        iArr2 = s0bVar.a;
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
                    p0bVarArr = r12.i1;
                    if (i6 < p0bVarArr.length) {
                        break;
                    }
                    p0bVarArr[i6] = new p0b();
                    r12.i1[i6].j[0] = im3.B(r12.c1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
                    r12.i1[i6].j[1] = Integer.MAX_VALUE;
                    r12.L(i6);
                    if (r12.V0 != 0 && r12.W0 != null && r12.i1[i6].b[1].size() == 0) {
                        p0b p0bVar = r12.i1[i6];
                        p0bVar.j[1] = r12.W0.migrated_from_max_id;
                        p0bVar.i[1] = false;
                    }
                    i6++;
                }
                r12.k1 = eVar;
                r12.e = eVar.getActionBar();
                r12.f = eVar.getSimpleActionBar();
                int[] iArr7 = r12.f1;
                int f1 = r12.f1() > 0 ? xwa.p1 : r12.f1();
                iArr7[0] = f1 > 6 ? Math.max(1, f1) : f1 == 7 ? 6 : 9;
                int[] iArr8 = r12.f1;
                int f12 = r12.f1() > 0 ? xwa.q1 : r12.f1();
                iArr8[1] = f12 > 6 ? Math.max(1, f12) : f12 == 7 ? 6 : 9;
                v28 notificationCenter = eVar.getNotificationCenter();
                notificationCenter.getClass();
                qqa qqaVar = new qqa(notificationCenter, (r28) r12);
                qqaVar.b(v28.X);
                qqaVar.b(v28.v);
                qqaVar.b(1);
                qqaVar.b(v28.J);
                qqaVar.b(v28.h2);
                qqaVar.b(v28.i2);
                qqaVar.b(v28.j2);
                qqaVar.b(v28.G5);
                qqaVar.b(v28.E5);
                qqaVar.b(v28.l3);
                qqaVar.b(v28.m3);
                qqaVar.b(v28.r);
                qqaVar.b(v28.M3);
                qqaVar.b(v28.d4);
                qqaVar.b(v28.h1);
                r12.w1 = qqaVar;
                for (i7 = 0; i7 < 10; i7++) {
                    if (i3 == 4) {
                        xya xyaVar = new xya(r12, context2, z6cVar2);
                        xyaVar.a0.b();
                        r12.x0.add(xyaVar);
                    }
                }
                r12.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
                r12.M0 = false;
                r12.N0 = null;
                wyaVar = r12.A0;
                if (wyaVar != null) {
                    wyaVar.g(false);
                }
                r12.L0 = false;
                Drawable drawable = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
                r12.p0 = drawable;
                f8c.x(r12, drawable, d7c.V6, z6cVar2, PorterDuff.Mode.MULTIPLY);
                yya yyaVar = r12.z0;
                int currentTabId = yyaVar == null ? yyaVar.getCurrentTabId() : i3;
                r12.z0 = H(context);
                for (i8 = 1; i8 >= 0; i8--) {
                    r12.S0[i8].clear();
                }
                r12.T0 = 0;
                r12.E0.clear();
                l0bVar = r12.K;
                if (l0bVar != null) {
                    l0bVar.x.clear();
                }
                if (r12 instanceof yq5) {
                    v3b v3bVar2 = r12.f;
                    if (v3bVar2 != null) {
                        b4b F = v3bVar2.F();
                        a = F.a(0, R.drawable.outline_header_search);
                        if (!r12.n0() && !r12.w0()) {
                            c4b a2 = F.a(0, R.drawable.ic_ab_other);
                            r12.h = a2;
                            a2.setContentDescription(uo6.L0(2131754834));
                            a2.Y(false, false);
                        }
                        f = 10.0f;
                    } else {
                        s6 z3 = r12.e.z();
                        z3.addOnLayoutChangeListener(new eza(r12));
                        f = 10.0f;
                        if (r12.c1 == r12.k1.getUserConfig().e() && (r12.k1 instanceof qz6) && r12.q()) {
                            r12.d0 = z3.a(11, R.drawable.outline_header_search);
                        }
                        a = z3.a(0, 0);
                    }
                    t7 K = a.M().K(new hza(r12));
                    r12.e0 = K;
                    wya wyaVar2 = r12.A0;
                    K.setSearchFieldHint(uo6.L0((wyaVar2 != null && wyaVar2.a() && r12.getSelectedTab() == 11) ? 2131745430 : 2131745398));
                    K.setContentDescription(uo6.M0(2131745398, "Search"));
                    if (r12.f != null) {
                        ((c4b) K).Y(false, false);
                    } else {
                        K.setTranslationY(cn.M(f));
                        r12.setSearchItemVisibility(r12.y0() ? 8 : 4);
                    }
                } else {
                    f = 10.0f;
                }
                ImageView imageView = new ImageView(context2);
                r12.i0 = imageView;
                imageView.setContentDescription(uo6.M0(2131754834, "AccDescrMoreOptions"));
                imageView.setTranslationY(cn.M(f));
                imageView.setVisibility(4);
                if (r12.f == null || r12.n0() || r12.w0()) {
                    f2 = 2.0f;
                } else {
                    f2 = 2.0f;
                    r12.e.addView(imageView, eff.e(48, 56, 85));
                    yi9 yi9Var = new yi9(context2);
                    r12.j0 = yi9Var;
                    yi9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    yi9Var.e(R.raw.options_to_search, 24, 24);
                    yi9Var.getAnimatedDrawable().J *= 2.0f;
                    yi9Var.getAnimatedDrawable().h = true;
                    f8c.s(yi9Var, d7c.s8, z6cVar2, PorterDuff.Mode.SRC_IN);
                    yi9Var.setVisibility(8);
                    r12.e.addView(yi9Var, eff.e(48, 56, 85));
                }
                imageView.setOnClickListener(new fxa(r12, (byte) 0));
                c4bVar = r12.h;
                if (c4bVar != null) {
                    c4bVar.setOnClickListener(new fxa(r12, (byte) 1));
                }
                t7Var = r12.e0;
                if (t7Var != null && r12.f == null) {
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    int i23 = d7c.A6;
                    f8c.X(searchField, i23, z6cVar2);
                    f8c.D(searchField, d7c.Bj, z6cVar2);
                    f8c.v(searchField, i23, z6cVar2);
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
                int i24 = d7c.s8;
                ag0Var.a(r12.d0(i24));
                int i25 = d7c.t8;
                f8c.R(imageView2, d7c.c0(r12.d0(i25), 1), null, f8c.M(i25), z6cVar2);
                imageView2.setContentDescription(uo6.M0(2131751964, "Close"));
                linearLayout.addView(imageView2, new LinearLayout.LayoutParams(cn.M(54.0f), -1));
                r12.E0.add(imageView2);
                imageView2.setOnClickListener(new fxa(r12, (byte) 2));
                NumberTextView numberTextView = new NumberTextView(context2);
                r12.r0 = numberTextView;
                numberTextView.setTextSize(18);
                numberTextView.setTypeface(cn.o());
                numberTextView.setTextColor(r12.d0(i24));
                linearLayout.addView(numberTextView, eff.m(1.0f, 0, -1, 18, 0, 0));
                r12.E0.add(numberTextView);
                if (!im3.B(r12.c1)) {
                    if (!r12.y0()) {
                        r12.l0 = r12.F(context2, v28.m1, R.drawable.msg_message, uo6.L0(2131754873));
                        r12.k0 = r12.F(context2, 100, R.drawable.msg_forward, uo6.L0(2131750505));
                    }
                    t7 F2 = r12.F(context2, v28.n1, R.drawable.msg_pin, uo6.L0(2131746809));
                    r12.m0 = F2;
                    F2.setVisibility(8);
                    t7 F3 = r12.F(context2, v28.o1, R.drawable.msg_unpin, uo6.L0(2131743293));
                    r12.n0 = F3;
                    F3.setVisibility(8);
                    r12.I1();
                }
                r12.c0 = r12.F(context2, 101, R.drawable.msg_delete, uo6.M0(2131751521, "Delete"));
                r12.n = new u0b(r12, context2);
                r12.s = new n0b(r12, context2, 1);
                r12.w = new n0b(r12, context2, 2);
                r12.x = new n0b(r12, context2, 4);
                r12.y = new j0b(r12, context2, r12.k1.getCurrentAccount(), r12.k1.getResourceProvider());
                r12.H = new rza(r12, context2);
                r12.U = new xza(r12, context2, 1);
                r12.V = new xza(r12, context2, 4);
                r12.W = new xza(r12, context2, 3);
                r12.a0 = new uza(r12, context2);
                r12.I = new pza(r12, context2);
                r12.J = new nza(r12, context2);
                r12.K = new l0b(r12, context2);
                r12.L = new m0b(r12, context2);
                if (!r12.y0() && !r12.k0() && r12.d == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", r12.k1.getUserConfig().e());
                    bundle.putInt("chatMode", 3);
                    iza izaVar = new iza(r12, context2, r12.k1.getParentLayout(), bundle);
                    r12.M = izaVar;
                    long j5 = r12.c1;
                    ey1 ey1Var = izaVar.a;
                    ey1Var.w4 = j5;
                    ey1Var.yb = true;
                    izaVar.setClipToOutline(true);
                    izaVar.setOutlineProvider(new jza());
                }
                oza ozaVar = new oza(r12, context2);
                r12.Q = ozaVar;
                if (r12.d == 0) {
                    ozaVar.e = arrayList;
                    ozaVar.d = currentTabId != 7 ? null : chatFull2;
                }
                r12.S = new kza(r12, context2);
                r12.R = new j76(new lza(r12));
                r12.T = new mza(r12, context2);
                r12.r = new o0b(r12, context2);
                o0 = r12.o0();
                e eVar2 = r12.k1;
                if (!o0) {
                    r12.N = new cya(r12, context2, eVar2, r12.c1);
                } else if ((eVar2 instanceof ProfileActivity) && (v3bVar = r12.f) != null) {
                    y3b E = v3bVar.E(1592593678, uo6.L0(2131745508), null, null);
                    r12.A1 = E;
                    E.a(true, false);
                    E.c(false, false);
                }
                if ((r12.k1 instanceof ProfileActivity) || r12.h0 != null || r12.A1 != null || r12.e == null) {
                    z = true;
                } else {
                    TextView textView = new TextView(context2);
                    r12.h0 = textView;
                    textView.setText(uo6.L0(2131745508).toUpperCase());
                    textView.setTypeface(cn.o());
                    int i26 = d7c.xi;
                    f8c.X(textView, i26, z6cVar2);
                    z = true;
                    textView.setTextSize(1, 15.0f);
                    textView.setGravity(17);
                    f8c.R(textView, d7c.c0(d7c.q1(0.15f, r12.d0(i26)), 3), null, f8c.K(0.15f, i26), z6cVar2);
                    textView.setPadding(cn.M(19.0f), 0, cn.M(19.0f), 0);
                    r12.e.addView(textView, eff.e(-2, 56, 85));
                    textView.setOnClickListener(new fxa(r12, (byte) 3));
                    textView.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setScaleX(0.4f);
                    textView.setScaleY(0.4f);
                }
                if (r12.k1 instanceof ProfileActivity) {
                    r8 = jo0Var3;
                } else {
                    e eVar3 = r12.k1;
                    jo0 jo0Var4 = jo0Var3;
                    dya dyaVar = new dya(r12, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) r12.k1).a(), z6cVar2, jo0Var4);
                    z6cVar2 = z6cVar2;
                    r12.O = dyaVar;
                    jo0 jo0Var5 = r12.P1;
                    if (jo0Var5 != null) {
                        dyaVar.k(jo0Var5, r12.Q1);
                    }
                    r12.J1();
                    r12.P = new gya(r12, context2, r12.getStoriesController().A(r12.c1, z), new fya(r12, context2, eVar, z6cVar2), z6cVar2);
                    r8 = jo0Var4;
                }
                r12.setWillNotDraw(false);
                int i27 = 0;
                i9 = -1;
                i10 = 0;
                r14 = z;
                while (true) {
                    wzaVarArr = r12.b0;
                    if (i10 < wzaVarArr.length) {
                        break;
                    }
                    if (i10 == 0 && (wzaVar = wzaVarArr[i10]) != null && (iyaVar = wzaVar.s) != null) {
                        i9 = iyaVar.K0();
                        if (i9 != r12.b0[i10].s.A() - r14) {
                            en9 en9Var = (en9) r12.b0[i10].h.N(i9);
                            if (en9Var != null) {
                                i27 = en9Var.a.getTop();
                            } else {
                                i9 = -1;
                            }
                        } else {
                            i11 = i27;
                            i9 = -1;
                            hya hyaVar = new hya(r12, context2);
                            r12.addView(hyaVar, eff.d(-1, -1.0f, 51, 0.0f, r12.O0(), 0.0f, 0.0f));
                            if (i10 == r14) {
                                hyaVar.setTranslationX(cn.q.x);
                            }
                            r12.b0[i10] = hyaVar;
                            hyaVar.R = z6cVar2;
                            iya iyaVar2 = new iya(r12, hyaVar);
                            hyaVar.s = iyaVar2;
                            iyaVar2.O = new jya(r12, hyaVar);
                            r12.b0[i10].d = new rh3();
                            i12 = i11;
                            r12.b0[i10].d.n(280L);
                            r12.b0[i10].d.o(k93.h);
                            wza wzaVar2 = r12.b0[i10];
                            wzaVar2.d.m = false;
                            kya kyaVar = new kya(r12, context2, z6cVar2, hyaVar, iyaVar2);
                            int i28 = i9;
                            wzaVar2.h = kyaVar;
                            r12.b0[i10].h.setFastScrollEnabled(1);
                            r12.b0[i10].h.setScrollingTouchSlop(1);
                            r12.b0[i10].h.setPinnedSectionOffsetY(-cn.M(f2));
                            r12.b0[i10].h.setPadding(0, cn.M(54.0f), 0, 0);
                            r12.b0[i10].h.setItemAnimator(null);
                            r12.b0[i10].h.setClipToPadding(false);
                            r12.b0[i10].h.setSectionsType(2);
                            r12.b0[i10].h.setLayoutManager(iyaVar2);
                            wza wzaVar3 = r12.b0[i10];
                            wzaVar3.addView(wzaVar3.h, eff.c(-1.0f, -1));
                            r12.b0[i10].h.i(new lya(r12, hyaVar));
                            xg8 xg8Var = new xg8((a1b) r12, hyaVar);
                            ci5 ci5Var = new ci5(hyaVar.h, xg8Var, k2);
                            hyaVar.O = ci5Var;
                            kya kyaVar2 = hyaVar.h;
                            gi5 gi5Var = new gi5(kyaVar2, ci5Var, xg8Var);
                            kyaVar2.s3 = ci5Var;
                            kyaVar2.t3 = gi5Var;
                            hyaVar.h.k(hyaVar.O.d);
                            z6cVar2 = z6cVar;
                            context2 = context;
                            r12.b0[i10].h.setOnItemClickListener(new pr1(r12, hyaVar, context2, j3, z6cVar2, (byte) 2));
                            r12.b0[i10].h.setOnScrollListener(new pya(r12, hyaVar, iyaVar2));
                            r12.b0[i10].h.setOnItemLongClickListener(new qya(r12, hyaVar));
                            if (i10 == 0 || i28 == -1) {
                                i27 = i12;
                            } else {
                                i27 = i12;
                                iyaVar2.g1(i28, i27);
                            }
                            wza wzaVar4 = r12.b0[i10];
                            wzaVar4.w = new rya(context2, wzaVar4.h);
                            r12.b0[i10].w.setVisibility(8);
                            wza wzaVar5 = r12.b0[i10];
                            wzaVar5.h.K0(wzaVar5.w, eff.c(-1.0f, -1));
                            r12.b0[i10].n = new sya(r12, context2, z6cVar2, hyaVar);
                            wza[] wzaVarArr2 = r12.b0;
                            wzaVarArr2[i10].n.x = false;
                            wzaVarArr2[i10].n.setClipToOutline(true);
                            r12.b0[i10].n.setOutlineProvider(new tya());
                            if (i10 == 0) {
                                r12.b0[i10].setVisibility(8);
                            }
                            wza wzaVar6 = r12.b0[i10];
                            wzaVar6.r = new uya(r12, context2, wzaVar6.n, z6cVar2);
                            r12.b0[i10].r.d(8, false);
                            r12.b0[i10].r.setAnimateLayoutChange(true);
                            r12.b0[i10].r.a.addOnLayoutChangeListener(new tn1(r12, (byte) 11));
                            wza wzaVar7 = r12.b0[i10];
                            wzaVar7.addView(wzaVar7.r, eff.c(-1.0f, -1));
                            r12.b0[i10].r.setOnTouchListener(new v72((byte) 21));
                            r12.b0[i10].r.e(true, false);
                            r12.b0[i10].r.d.setText(uo6.M0(2131747736, "NoResult"));
                            r12.b0[i10].r.f.setVisibility(8);
                            r12.b0[i10].r.e.setText(uo6.L0(2131745369));
                            r12.b0[i10].r.f.setVisibility(8);
                            wza wzaVar8 = r12.b0[i10];
                            wzaVar8.r.addView(wzaVar8.n, eff.d(-1, -1.0f, v28.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                            wza wzaVar9 = r12.b0[i10];
                            wzaVar9.h.setEmptyView(wzaVar9.r);
                            r12.b0[i10].h.x1(0, true);
                            wza wzaVar10 = r12.b0[i10];
                            wzaVar10.x = new c97(wzaVar10.h, wzaVar10.s);
                            i10++;
                            i9 = i28;
                            r14 = 1;
                            j3 = j;
                        }
                    }
                    i11 = i27;
                    hya hyaVar2 = new hya(r12, context2);
                    r12.addView(hyaVar2, eff.d(-1, -1.0f, 51, 0.0f, r12.O0(), 0.0f, 0.0f));
                    if (i10 == r14) {
                    }
                    r12.b0[i10] = hyaVar2;
                    hyaVar2.R = z6cVar2;
                    iya iyaVar22 = new iya(r12, hyaVar2);
                    hyaVar2.s = iyaVar22;
                    iyaVar22.O = new jya(r12, hyaVar2);
                    r12.b0[i10].d = new rh3();
                    i12 = i11;
                    r12.b0[i10].d.n(280L);
                    r12.b0[i10].d.o(k93.h);
                    wza wzaVar22 = r12.b0[i10];
                    wzaVar22.d.m = false;
                    kya kyaVar3 = new kya(r12, context2, z6cVar2, hyaVar2, iyaVar22);
                    int i282 = i9;
                    wzaVar22.h = kyaVar3;
                    r12.b0[i10].h.setFastScrollEnabled(1);
                    r12.b0[i10].h.setScrollingTouchSlop(1);
                    r12.b0[i10].h.setPinnedSectionOffsetY(-cn.M(f2));
                    r12.b0[i10].h.setPadding(0, cn.M(54.0f), 0, 0);
                    r12.b0[i10].h.setItemAnimator(null);
                    r12.b0[i10].h.setClipToPadding(false);
                    r12.b0[i10].h.setSectionsType(2);
                    r12.b0[i10].h.setLayoutManager(iyaVar22);
                    wza wzaVar32 = r12.b0[i10];
                    wzaVar32.addView(wzaVar32.h, eff.c(-1.0f, -1));
                    r12.b0[i10].h.i(new lya(r12, hyaVar2));
                    xg8 xg8Var2 = new xg8((a1b) r12, hyaVar2);
                    ci5 ci5Var2 = new ci5(hyaVar2.h, xg8Var2, k2);
                    hyaVar2.O = ci5Var2;
                    kya kyaVar22 = hyaVar2.h;
                    gi5 gi5Var2 = new gi5(kyaVar22, ci5Var2, xg8Var2);
                    kyaVar22.s3 = ci5Var2;
                    kyaVar22.t3 = gi5Var2;
                    hyaVar2.h.k(hyaVar2.O.d);
                    z6cVar2 = z6cVar;
                    context2 = context;
                    r12.b0[i10].h.setOnItemClickListener(new pr1(r12, hyaVar2, context2, j3, z6cVar2, (byte) 2));
                    r12.b0[i10].h.setOnScrollListener(new pya(r12, hyaVar2, iyaVar22));
                    r12.b0[i10].h.setOnItemLongClickListener(new qya(r12, hyaVar2));
                    if (i10 == 0) {
                    }
                    i27 = i12;
                    wza wzaVar42 = r12.b0[i10];
                    wzaVar42.w = new rya(context2, wzaVar42.h);
                    r12.b0[i10].w.setVisibility(8);
                    wza wzaVar52 = r12.b0[i10];
                    wzaVar52.h.K0(wzaVar52.w, eff.c(-1.0f, -1));
                    r12.b0[i10].n = new sya(r12, context2, z6cVar2, hyaVar2);
                    wza[] wzaVarArr22 = r12.b0;
                    wzaVarArr22[i10].n.x = false;
                    wzaVarArr22[i10].n.setClipToOutline(true);
                    r12.b0[i10].n.setOutlineProvider(new tya());
                    if (i10 == 0) {
                    }
                    wza wzaVar62 = r12.b0[i10];
                    wzaVar62.r = new uya(r12, context2, wzaVar62.n, z6cVar2);
                    r12.b0[i10].r.d(8, false);
                    r12.b0[i10].r.setAnimateLayoutChange(true);
                    r12.b0[i10].r.a.addOnLayoutChangeListener(new tn1(r12, (byte) 11));
                    wza wzaVar72 = r12.b0[i10];
                    wzaVar72.addView(wzaVar72.r, eff.c(-1.0f, -1));
                    r12.b0[i10].r.setOnTouchListener(new v72((byte) 21));
                    r12.b0[i10].r.e(true, false);
                    r12.b0[i10].r.d.setText(uo6.M0(2131747736, "NoResult"));
                    r12.b0[i10].r.f.setVisibility(8);
                    r12.b0[i10].r.e.setText(uo6.L0(2131745369));
                    r12.b0[i10].r.f.setVisibility(8);
                    wza wzaVar82 = r12.b0[i10];
                    wzaVar82.r.addView(wzaVar82.n, eff.d(-1, -1.0f, v28.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    wza wzaVar92 = r12.b0[i10];
                    wzaVar92.h.setEmptyView(wzaVar92.r);
                    r12.b0[i10].h.x1(0, true);
                    wza wzaVar102 = r12.b0[i10];
                    wzaVar102.x = new c97(wzaVar102.h, wzaVar102.s);
                    i10++;
                    i9 = i282;
                    r14 = 1;
                    j3 = j;
                }
                gyaVar = r12.P;
                if (gyaVar != null) {
                    r12.addView(gyaVar, eff.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
                }
                do1 do1Var = new do1(context2);
                r12.B0 = do1Var;
                do1Var.b0((int) (System.currentTimeMillis() / 1000), false, false);
                do1Var.setAlpha(0.0f);
                do1Var.setOverrideBackgroundColor(d7c.hd);
                do1Var.setTranslationY(-cn.M(48.0f));
                r12.addView(do1Var, eff.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
                for (wza wzaVar11 : r12.b0) {
                    ?? fastScroll = wzaVar11.h.getFastScroll();
                    if (fastScroll != 0) {
                        fastScroll.a(r8, r12.f != null ? che.m(z6cVar2) : che.o(z6cVar2));
                    }
                }
                if (r12.I()) {
                    mo0 m = r12.f != null ? che.m(z6cVar2) : che.o(z6cVar2);
                    ?? hq3Var = new hq3(context2);
                    r12.G0 = hq3Var;
                    int M = cn.M(11.0f);
                    int i29 = m2;
                    hq3Var.setPadding(M, i29, cn.M(11.0f), i29);
                    ho0 b = r8.b(hq3Var, m);
                    b.s(cn.M(24.0f));
                    b.r(cn.M(7.0f));
                    hq3Var.setBlurredBackground(b);
                    FrameLayout frameLayout = new FrameLayout(context2);
                    r12.H0 = frameLayout;
                    hq3Var.addView(frameLayout);
                    hq3Var.j(frameLayout, true, false);
                    hq3Var.setOnAnimatedHeightChangedListener(new gxa(r12, (byte) 0));
                    vya vyaVar = new vya(r12, context2, eVar, this, z6cVar2);
                    r12.I0 = vyaVar;
                    frameLayout.addView(vyaVar);
                    hq3Var.setCallFragmentContextView(vyaVar);
                    r12.addView(hq3Var, eff.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
                    vyaVar.setDelegate(new hxa(r12));
                    ho0 b3 = r8.b(r12.z0, m);
                    k09.s(b3, cn.M(18.0f), 6.666f);
                    r12.z0.setPadding(0, cn.M(7.0f), 0, cn.M(7.0f));
                    r12.z0.setClipToPadding(false);
                    r12.z0.setBackground(null);
                    r12.z0.setBlurredBackground(b3);
                    r12.z0.setOpen(false);
                    r12.addView(r12.z0, eff.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
                    Context context3 = r12.getContext();
                    e eVar4 = r12.k1;
                    ?? wyaVar3 = new wya(r12, context3, eVar4, eVar4.getCurrentAccount(), r12.k0() ? 0L : r12.c1, z6cVar);
                    ?? r13 = r12;
                    r13.A0 = wyaVar3;
                    wyaVar3.d(r8, m);
                    wyaVar3.setShown(0.0f);
                    r13.addView(wyaVar3, eff.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
                    if (r13.f == null) {
                        ho0 b4 = r8.b(r13.s0, m);
                        k09.s(b4, cn.M(18.0f), 6.666f);
                        r13.s0.setBackground(b4);
                        z2 = false;
                        r13.s0.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                        r13.addView(r13.s0, eff.e(-1, 50, 51));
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
                gyaVar2 = r1.P;
                if (gyaVar2 != null || i4 <= 0) {
                }
                gyaVar2.setInitialTabId(i4);
                return;
            }
            profileTab = chatFull2.main_tab;
        }
        iArr = iArr4;
        jo0 jo0Var32 = jo0Var2;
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
            p0bVarArr = r12.i1;
            if (i6 < p0bVarArr.length) {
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
        v28 notificationCenter2 = eVar.getNotificationCenter();
        notificationCenter2.getClass();
        qqa qqaVar2 = new qqa(notificationCenter2, (r28) r12);
        qqaVar2.b(v28.X);
        qqaVar2.b(v28.v);
        qqaVar2.b(1);
        qqaVar2.b(v28.J);
        qqaVar2.b(v28.h2);
        qqaVar2.b(v28.i2);
        qqaVar2.b(v28.j2);
        qqaVar2.b(v28.G5);
        qqaVar2.b(v28.E5);
        qqaVar2.b(v28.l3);
        qqaVar2.b(v28.m3);
        qqaVar2.b(v28.r);
        qqaVar2.b(v28.M3);
        qqaVar2.b(v28.d4);
        qqaVar2.b(v28.h1);
        r12.w1 = qqaVar2;
        while (i7 < 10) {
        }
        r12.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        r12.M0 = false;
        r12.N0 = null;
        wyaVar = r12.A0;
        if (wyaVar != null) {
        }
        r12.L0 = false;
        Drawable drawable2 = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
        r12.p0 = drawable2;
        f8c.x(r12, drawable2, d7c.V6, z6cVar2, PorterDuff.Mode.MULTIPLY);
        yya yyaVar2 = r12.z0;
        if (yyaVar2 == null) {
        }
        r12.z0 = H(context);
        while (i8 >= 0) {
        }
        r12.T0 = 0;
        r12.E0.clear();
        l0bVar = r12.K;
        if (l0bVar != null) {
        }
        if (r12 instanceof yq5) {
        }
        ImageView imageView3 = new ImageView(context2);
        r12.i0 = imageView3;
        imageView3.setContentDescription(uo6.M0(2131754834, "AccDescrMoreOptions"));
        imageView3.setTranslationY(cn.M(f));
        imageView3.setVisibility(4);
        if (r12.f == null) {
        }
        f2 = 2.0f;
        imageView3.setOnClickListener(new fxa(r12, (byte) 0));
        c4bVar = r12.h;
        if (c4bVar != null) {
        }
        t7Var = r12.e0;
        if (t7Var != null) {
            EditTextBoldCursor searchField2 = t7Var.getSearchField();
            int i232 = d7c.A6;
            f8c.X(searchField2, i232, z6cVar2);
            f8c.D(searchField2, d7c.Bj, z6cVar2);
            f8c.v(searchField2, i232, z6cVar2);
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
        int i242 = d7c.s8;
        ag0Var2.a(r12.d0(i242));
        int i252 = d7c.t8;
        f8c.R(imageView22, d7c.c0(r12.d0(i252), 1), null, f8c.M(i252), z6cVar2);
        imageView22.setContentDescription(uo6.M0(2131751964, "Close"));
        linearLayout2.addView(imageView22, new LinearLayout.LayoutParams(cn.M(54.0f), -1));
        r12.E0.add(imageView22);
        imageView22.setOnClickListener(new fxa(r12, (byte) 2));
        NumberTextView numberTextView2 = new NumberTextView(context2);
        r12.r0 = numberTextView2;
        numberTextView2.setTextSize(18);
        numberTextView2.setTypeface(cn.o());
        numberTextView2.setTextColor(r12.d0(i242));
        linearLayout2.addView(numberTextView2, eff.m(1.0f, 0, -1, 18, 0, 0));
        r12.E0.add(numberTextView2);
        if (!im3.B(r12.c1)) {
        }
        r12.c0 = r12.F(context2, 101, R.drawable.msg_delete, uo6.M0(2131751521, "Delete"));
        r12.n = new u0b(r12, context2);
        r12.s = new n0b(r12, context2, 1);
        r12.w = new n0b(r12, context2, 2);
        r12.x = new n0b(r12, context2, 4);
        r12.y = new j0b(r12, context2, r12.k1.getCurrentAccount(), r12.k1.getResourceProvider());
        r12.H = new rza(r12, context2);
        r12.U = new xza(r12, context2, 1);
        r12.V = new xza(r12, context2, 4);
        r12.W = new xza(r12, context2, 3);
        r12.a0 = new uza(r12, context2);
        r12.I = new pza(r12, context2);
        r12.J = new nza(r12, context2);
        r12.K = new l0b(r12, context2);
        r12.L = new m0b(r12, context2);
        if (!r12.y0()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", r12.k1.getUserConfig().e());
            bundle2.putInt("chatMode", 3);
            iza izaVar2 = new iza(r12, context2, r12.k1.getParentLayout(), bundle2);
            r12.M = izaVar2;
            long j52 = r12.c1;
            ey1 ey1Var2 = izaVar2.a;
            ey1Var2.w4 = j52;
            ey1Var2.yb = true;
            izaVar2.setClipToOutline(true);
            izaVar2.setOutlineProvider(new jza());
        }
        oza ozaVar2 = new oza(r12, context2);
        r12.Q = ozaVar2;
        if (r12.d == 0) {
        }
        r12.S = new kza(r12, context2);
        r12.R = new j76(new lza(r12));
        r12.T = new mza(r12, context2);
        r12.r = new o0b(r12, context2);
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
            wzaVarArr = r12.b0;
            if (i10 < wzaVarArr.length) {
            }
            wza wzaVar622 = r12.b0[i10];
            wzaVar622.r = new uya(r12, context2, wzaVar622.n, z6cVar2);
            r12.b0[i10].r.d(8, false);
            r12.b0[i10].r.setAnimateLayoutChange(true);
            r12.b0[i10].r.a.addOnLayoutChangeListener(new tn1(r12, (byte) 11));
            wza wzaVar722 = r12.b0[i10];
            wzaVar722.addView(wzaVar722.r, eff.c(-1.0f, -1));
            r12.b0[i10].r.setOnTouchListener(new v72((byte) 21));
            r12.b0[i10].r.e(true, false);
            r12.b0[i10].r.d.setText(uo6.M0(2131747736, "NoResult"));
            r12.b0[i10].r.f.setVisibility(8);
            r12.b0[i10].r.e.setText(uo6.L0(2131745369));
            r12.b0[i10].r.f.setVisibility(8);
            wza wzaVar822 = r12.b0[i10];
            wzaVar822.r.addView(wzaVar822.n, eff.d(-1, -1.0f, v28.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            wza wzaVar922 = r12.b0[i10];
            wzaVar922.h.setEmptyView(wzaVar922.r);
            r12.b0[i10].h.x1(0, true);
            wza wzaVar1022 = r12.b0[i10];
            wzaVar1022.x = new c97(wzaVar1022.h, wzaVar1022.s);
            i10++;
            i9 = i282;
            r14 = 1;
            j3 = j;
        }
        gyaVar = r12.P;
        if (gyaVar != null) {
        }
        do1 do1Var2 = new do1(context2);
        r12.B0 = do1Var2;
        do1Var2.b0((int) (System.currentTimeMillis() / 1000), false, false);
        do1Var2.setAlpha(0.0f);
        do1Var2.setOverrideBackgroundColor(d7c.hd);
        do1Var2.setTranslationY(-cn.M(48.0f));
        r12.addView(do1Var2, eff.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        while (r4 < r2) {
        }
        if (r12.I()) {
        }
        r1.S1(r142);
        r1.D1(r142);
        r1.B(r142, r142);
        if (r1.O0[r142] >= 0) {
        }
        gyaVar2 = r1.P;
        if (gyaVar2 != null) {
        }
    }

    public static xj G(int i, long j, z6c z6cVar, Context context) {
        xj xjVar = new xj(context, z6cVar);
        ImageView imageView = (ImageView) xjVar.d;
        TextView textView = (TextView) xjVar.c;
        if (i == 0) {
            if (im3.B(j)) {
                textView.setText(uo6.M0(2131747765, null));
                return xjVar;
            }
            textView.setText(uo6.M0(2131747767, null));
            return xjVar;
        }
        if (i == 1) {
            if (im3.B(j)) {
                textView.setText(uo6.M0(2131747726, null));
                return xjVar;
            }
            textView.setText(uo6.M0(2131747727, null));
            return xjVar;
        }
        if (i == 2) {
            if (im3.B(j)) {
                textView.setText(uo6.M0(2131747721, null));
                return xjVar;
            }
            textView.setText(uo6.M0(2131747722, null));
            return xjVar;
        }
        if (i == 3) {
            if (im3.B(j)) {
                textView.setText(uo6.M0(2131747723, null));
                return xjVar;
            }
            textView.setText(uo6.M0(2131747724, null));
            return xjVar;
        }
        if (i == 4) {
            if (im3.B(j)) {
                textView.setText(uo6.M0(2131747728, null));
                return xjVar;
            }
            textView.setText(uo6.M0(2131747729, null));
            return xjVar;
        }
        if (i == 5) {
            if (im3.B(j)) {
                textView.setText(uo6.M0(2131747725, null));
                return xjVar;
            }
            textView.setText(uo6.M0(2131747777, null));
            return xjVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(uo6.M0(2131747775, null));
            return xjVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return xjVar;
    }

    public static void K1(hya hyaVar, int i) {
        int i3;
        int i4;
        if (!r0(hyaVar) || i <= 0) {
            i3 = 0;
            i4 = 0;
        } else {
            iya iyaVar = hyaVar.s;
            u42 u42Var = hyaVar.N;
            int i5 = iyaVar.J;
            u42Var.b(i, e0(i5), i5, e0(i5));
            i3 = u42Var.d;
            i4 = u42Var.e;
        }
        if (hyaVar.h.getPaddingLeft() == i3 && hyaVar.h.getPaddingRight() == i4) {
            return;
        }
        kya kyaVar = hyaVar.h;
        kyaVar.setPadding(i3, kyaVar.getPaddingTop(), i4, hyaVar.h.getPaddingBottom());
    }

    public static int R(View view) {
        if (view instanceof d1b) {
            return ((d1b) view).getMessageId();
        }
        if (view instanceof zwa) {
            return ((zwa) view).getMessage().i1();
        }
        if (view instanceof vwa) {
            return ((vwa) view).getMessage().i1();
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
        if (fh2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private x0b getReorderingAlbumAdapter() {
        return z1(y1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public uob getStoriesController() {
        return cq7.w1(this.k1.getCurrentAccount()).S1();
    }

    public static int k1(un9 un9Var) {
        int i = 0;
        if (un9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = un9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof d1b) {
            un9Var.getLayoutManager().getClass();
            i = ((ho9) childAt.getLayoutParams()).b.bottom;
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

    public static boolean r0(wza wzaVar) {
        kya kyaVar;
        return (wzaVar == null || (kyaVar = wzaVar.h) == null || !(kyaVar.getAdapter() instanceof u0b)) ? false : true;
    }

    public static void s1(wza wzaVar, p0b[] p0bVarArr, boolean z) {
        yka ykaVar;
        if (!z) {
            if (wzaVar.H == null || (ykaVar = wzaVar.I) == null) {
                return;
            }
            cn.r(ykaVar);
            wzaVar.I.run();
            wzaVar.I = null;
            wzaVar.H = null;
            return;
        }
        if (xwa.r1 <= 0 || wzaVar.H != null || wzaVar.J || wzaVar.h.getFastScroll() == null || !wzaVar.h.getFastScroll().e0 || wzaVar.h.getFastScroll().getVisibility() != 0 || p0bVarArr[0].c() < 50) {
            return;
        }
        int i = xwa.r1;
        int i3 = i - 1;
        if (i != i3) {
            xwa.r1 = i3;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", xwa.r1).apply();
        }
        wzaVar.J = true;
        Context context = wzaVar.getContext();
        s79 s79Var = new s79(context, (byte) 6);
        TextView textView = new TextView(context);
        pl4.u(14.0f, 2131744964, 1, textView, null);
        textView.setMaxLines(3);
        int i4 = d7c.ag;
        f8c.X(textView, i4, null);
        int M = cn.M(6.0f);
        int i5 = d7c.bg;
        ShapeDrawable Z = d7c.Z(M, d7c.v0(null, i5, false));
        b8c M2 = f8c.M(i5);
        s79Var.setBackground(Z);
        f8c.j(s79Var, Z, M2, null, null);
        s79Var.addView(textView, eff.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        dxa dxaVar = new dxa(context);
        dxaVar.a = new Random();
        Paint paint = new Paint(1);
        dxaVar.b = paint;
        Paint paint2 = new Paint(1);
        dxaVar.c = paint2;
        dxaVar.f = 1.0f;
        dxaVar.h = 0.0f;
        paint.setColor(mr2.p(d7c.v0(null, i4, false), 76));
        paint2.setColor(d7c.v0(null, i4, false));
        Paint paint3 = new Paint();
        dxaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, cn.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        dxaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        s79Var.addView(dxaVar, eff.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        wzaVar.H = s79Var;
        wzaVar.addView(s79Var, eff.c(-2.0f, -2));
        wzaVar.H.setAlpha(0.0f);
        wzaVar.H.setScaleX(0.8f);
        wzaVar.H.setScaleY(0.8f);
        wzaVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        wzaVar.invalidate();
        yka ykaVar2 = new yka((Object) wzaVar, (Object) s79Var, (byte) 11);
        wzaVar.I = ykaVar2;
        cn.h3(ykaVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        v3b v3bVar = this.f;
        if (v3bVar != null) {
            v3bVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(vza vzaVar) {
        if (!this.R1 || vzaVar == null) {
            return;
        }
        vzaVar.m3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vzaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i3 = -this.T1;
            if (i == i3 && marginLayoutParams.bottomMargin == (-this.U1)) {
                return;
            }
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = -this.U1;
            vzaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        y3b y3bVar = this.A1;
        if (y3bVar != null) {
            y3bVar.c(z, true);
            return;
        }
        TextView textView = this.h0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new rxa(this, z, b)).start();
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
    public final void A(wza wzaVar, un9 un9Var, bi6 bi6Var) {
        int i;
        int i3;
        boolean[] zArr;
        vo9 N;
        kya kyaVar;
        nob nobVar;
        if (this.z1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (un9Var.getFastScroll() == null || !un9Var.getFastScroll().n || currentTimeMillis - wzaVar.a >= 300) {
                wzaVar.a = currentTimeMillis;
                if (this.M0 && this.L0 && wzaVar.y != 11) {
                    return;
                }
                int i4 = 7;
                if (wzaVar.y != 7) {
                    int K0 = bi6Var.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(bi6Var.M0() - K0) + 1;
                    int b = un9Var.getAdapter() == null ? 0 : un9Var.getAdapter().b();
                    int i5 = wzaVar.y;
                    int[] iArr = this.f1;
                    p0b[] p0bVarArr = this.i1;
                    if (i5 == 0 || i5 == 1 || i5 == 2 || i5 == 4) {
                        p0b p0bVar = p0bVarArr[i5];
                        b = p0bVar.a.size() + p0bVar.m;
                        p0b p0bVar2 = p0bVarArr[i5];
                        if (p0bVar2.h && p0bVar2.e.size() > 2 && wzaVar.y == 0 && p0bVarArr[i5].a.size() != 0) {
                            float f = i5 == 0 ? iArr[0] : 1;
                            int measuredHeight = (int) ((un9Var.getMeasuredHeight() / (un9Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((a0b) p0bVarArr[i5].e.get(1)).b) {
                                measuredHeight = ((a0b) p0bVarArr[i5].e.get(1)).b;
                            }
                            if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < p0bVarArr[i5].m && p0bVarArr[0].m - i > measuredHeight)) {
                                v79 v79Var = new v79((Object) this, i5, (Object) un9Var, (byte) 9);
                                this.z1 = v79Var;
                                cn.g3(v79Var);
                                return;
                            }
                        }
                    }
                    int i6 = wzaVar.y;
                    if (i6 != 7) {
                        boolean m0 = m0(i6);
                        int i7 = wzaVar.y;
                        if (m0) {
                            x0b B1 = B1(i7);
                            if (B1 == null || (nobVar = B1.s) == null || K0 + abs <= nobVar.i() - iArr[1]) {
                                return;
                            }
                            B1.Q();
                            return;
                        }
                        int i8 = 6;
                        if (i7 == 6) {
                            if (abs > 0) {
                                pza pzaVar = this.I;
                                boolean z = pzaVar.h;
                                ArrayList arrayList = pzaVar.d;
                                if (z || pzaVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                                    return;
                                }
                                pzaVar.E(((TLRPC.Chat) y50.g(1, arrayList)).id);
                                return;
                            }
                            return;
                        }
                        e eVar = this.k1;
                        if (i7 == 11) {
                            int i9 = 0;
                            int i10 = -1;
                            while (true) {
                                int childCount = wzaVar.h.getChildCount();
                                kyaVar = wzaVar.h;
                                if (i9 >= childCount) {
                                    break;
                                }
                                View childAt = kyaVar.getChildAt(i9);
                                wzaVar.h.getClass();
                                i10 = Math.max(RecyclerView.U(childAt), i10);
                                i9++;
                            }
                            zn9 adapter = kyaVar.getAdapter();
                            m0b m0bVar = this.L;
                            int i11 = i10 + 1;
                            if (adapter != m0bVar) {
                                if (i11 >= eVar.getMessagesController().J1().i.size()) {
                                    eVar.getMessagesController().J1().g(false);
                                    return;
                                }
                                return;
                            } else {
                                if (i11 < m0bVar.h.size() + m0bVar.e.size() || m0bVar.s || m0bVar.r) {
                                    return;
                                }
                                m0bVar.r = true;
                                m0bVar.F();
                                return;
                            }
                        }
                        if (i7 == 10 || i7 == 12 || i7 == 13 || i7 == 14) {
                            return;
                        }
                        int i12 = i7 == 0 ? 3 : i7 == 5 ? 10 : 6;
                        int i13 = i7 == 15 ? 8 : i7;
                        if (abs + K0 > b - i12 || p0bVarArr[i13].o) {
                            p0b p0bVar3 = p0bVarArr[i13];
                            if (!p0bVar3.g) {
                                if (i7 == 0) {
                                    byte b2 = p0bVarArr[0].q;
                                    if (b2 != 1) {
                                        if (b2 != 2) {
                                            i3 = 0;
                                            zArr = p0bVar3.i;
                                            if (zArr[0]) {
                                                p0bVar3.g = true;
                                                eVar.getMediaDataController().R0(this.c1, 50, p0bVarArr[i13].j[0], 0, i3, this.d, 1, eVar.getClassGuid(), p0bVarArr[i13].p, null, null);
                                            } else if (this.V0 != 0 && !zArr[1]) {
                                                p0bVar3.g = true;
                                                eVar.getMediaDataController().R0(this.V0, 50, p0bVarArr[i13].j[1], 0, i3, this.d, 1, eVar.getClassGuid(), p0bVarArr[i13].p, null, null);
                                            }
                                        }
                                        i3 = i4;
                                        zArr = p0bVar3.i;
                                        if (zArr[0]) {
                                        }
                                    }
                                    i3 = i8;
                                    zArr = p0bVar3.i;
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
                                    zArr = p0bVar3.i;
                                    if (zArr[0]) {
                                    }
                                }
                            }
                        }
                        int i14 = p0bVarArr[i13].m;
                        if (i13 == 0) {
                            i14 = this.n.L(0);
                        }
                        if (K0 - i14 < i12 + 1) {
                            p0b p0bVar4 = p0bVarArr[i13];
                            if (!p0bVar4.g && !p0bVar4.l && !p0bVar4.o) {
                                N0(wzaVar.y);
                            }
                        }
                        wza wzaVar2 = this.b0[0];
                        if (wzaVar2.h == un9Var) {
                            int i15 = wzaVar2.y;
                            if ((i15 != 0 && i15 != 5) || K0 == -1 || (N = un9Var.N(K0)) == null) {
                                return;
                            }
                            int i16 = N.f;
                            if (i16 == 0 || i16 == 12) {
                                View view = N.a;
                                boolean z2 = view instanceof e1b;
                                do1 do1Var = this.B0;
                                if (!z2) {
                                    if (view instanceof r13) {
                                        do1Var.b0(((r13) view).getDate(), false, true);
                                    }
                                } else {
                                    e1b e1bVar = (e1b) view;
                                    qh7 qh7Var = e1bVar.e <= 0 ? null : e1bVar.b[0];
                                    if (qh7Var != null) {
                                        do1Var.b0(qh7Var.k.date, false, true);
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
        dya dyaVar = this.O;
        if (dyaVar != null && dyaVar.h()) {
            return false;
        }
        gya gyaVar = this.P;
        return ((gyaVar != null && gyaVar.f) || s0() || this.Z0) ? false : true;
    }

    public final z0b A1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (z0b) this.b2.get(num);
    }

    public final void B(boolean z, boolean z2) {
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.f2 && !u0();
            t7 t7Var = this.e0;
            if (t7Var != null) {
                ((c4b) t7Var).Y(z4 && q() && (v0(closestTab) || (closestTab == 11 && k0())), z);
            }
            c4b c4bVar = this.h;
            if (c4bVar != null) {
                if (z4 && q() && !n0() && h0(closestTab)) {
                    z3 = true;
                }
                c4bVar.Y(z3, z2);
            }
        }
    }

    public final void B0(int i, int i3, int i4, boolean z) {
        w();
        p0b[] p0bVarArr = this.i1;
        p0bVarArr[i].a.clear();
        p0bVarArr[i].b[0].clear();
        p0bVarArr[i].b[1].clear();
        p0b p0bVar = p0bVarArr[i];
        p0bVar.j[0] = i3;
        p0bVar.i[0] = false;
        p0bVar.l = false;
        p0bVar.m = i4;
        p0bVar.n = (p0bVar.c() - i4) - 1;
        p0b p0bVar2 = p0bVarArr[i];
        if (p0bVar2.n < 0) {
            p0bVar2.n = 0;
        }
        p0bVar2.k = i3;
        p0bVar2.o = true;
        p0bVar2.g = false;
        p0bVar2.p++;
        wza Q = Q(i);
        if (Q != null && Q.h.getAdapter() != null) {
            Q.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        w();
        int i5 = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i5 >= wzaVarArr.length) {
                return;
            }
            wza wzaVar = wzaVarArr[i5];
            if (wzaVar.y == i) {
                wzaVar.s.g1(Math.min(p0bVarArr[i].c() - 1, p0bVarArr[i].m), 0);
            }
            i5++;
        }
    }

    public final x0b B1(int i) {
        z0b A1;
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
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[0];
        if (wzaVar == null || wzaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        gya gyaVar = this.P;
        if (gyaVar != null) {
            char c = (!m0(wzaVar.y) || wzaVarArr[0].y == 9) ? (char) 0 : (char) 1;
            if (c == (wzaVarArr[1].getVisibility() == 0 ? (!m0(wzaVarArr[1].y) || wzaVarArr[1].y == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = wzaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                gyaVar.setTranslationX(measuredWidth);
            } else {
                gyaVar.setTranslationX(wzaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(gyaVar.getTranslationX()) / gyaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < wzaVarArr.length; i++) {
                if (wzaVarArr[i].getVisibility() == 0) {
                    kya kyaVar = wzaVarArr[i].h;
                    View childAt = kyaVar.getChildCount() == 0 ? null : kyaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (wzaVarArr[i].getTranslationX() / wzaVarArr[i].getMeasuredWidth())) * (wzaVarArr[i].e() ? Math.max(-cn.M(48.0f), wzaVarArr[i].d() - kyaVar.getPaddingTop()) : (childAt == null ? -1 : RecyclerView.U(childAt)) == 0 ? childAt.getY() - kyaVar.getPaddingTop() : kyaVar.getChildCount() == 0 ? 0.0f : -cn.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / cn.O(48.0f)));
            float V1 = cn.V1(0.9f, 1.0f, l);
            gyaVar.setAlpha(l);
            gyaVar.setScaleX(V1);
            gyaVar.setScaleY(V1);
            gyaVar.setTranslationY(this.B1 + f2);
            f = abs;
        }
        hq3 hq3Var = this.G0;
        if (hq3Var != null) {
            hq3Var.setTranslationY(this.B1);
        }
        if (this.L1 != f) {
            this.L1 = f;
            invalidate();
        }
    }

    public final /* synthetic */ void C0(String str) {
        getStoriesController().q(this.c1, str, new zxa(this, (byte) 0));
    }

    public final int C1(zn9 zn9Var) {
        if (zn9Var == this.S) {
            return 8;
        }
        if (zn9Var == this.T) {
            return 9;
        }
        for (z0b z0bVar : this.b2.values()) {
            if (z0bVar.c == zn9Var) {
                return z0bVar.a;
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
        wza[] wzaVarArr = this.b0;
        if (!z) {
            if (Math.abs(wzaVarArr[1].getTranslationX()) < 1.0f) {
                wzaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.a1 ? -1 : 1));
                wzaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.Y0;
                if (animatorSet != null) {
                }
                this.Z0 = false;
            }
            Z0(getTabProgress());
            return this.Z0;
        }
        if (Math.abs(wzaVarArr[0].getTranslationX()) < 1.0f) {
            wzaVarArr[0].setTranslationX(0.0f);
            wzaVarArr[1].setTranslationX(wzaVarArr[0].getMeasuredWidth() * (this.a1 ? 1 : -1));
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

    public final void D0(TL_stories.StoryItem storyItem, oob oobVar) {
        getStoriesController().b(oobVar.a, this.c1, storyItem);
        cn.h3(new yka((Object) this, (Object) oobVar, (byte) 13), 100L);
    }

    public final void D1(boolean z) {
        wza[] wzaVarArr;
        wza[] wzaVarArr2;
        t7 t7Var;
        no9 no9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        no9 no9Var2;
        int i;
        byte b;
        int i3;
        boolean z5;
        no9 no9Var3;
        int i4;
        int i5;
        boolean z6;
        no9 no9Var4;
        w();
        dya dyaVar = this.O;
        if (dyaVar != null) {
            dyaVar.j();
        }
        int i6 = 0;
        while (true) {
            wzaVarArr = this.b0;
            if (i6 >= wzaVarArr.length) {
                break;
            }
            wzaVarArr[i6].h.I0();
            i6++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wzaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = cn.M(O0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        zn9 adapter = wzaVarArr[z ? 1 : 0].h.getAdapter();
        zn9 zn9Var = this.S;
        j76 j76Var = this.R;
        if (adapter == zn9Var) {
            j76Var.h(null);
        }
        boolean z7 = this.M0;
        v3b v3bVar = this.f;
        qza qzaVar = this.s1;
        a aVar = this.e;
        j0b j0bVar = this.y;
        t7 t7Var2 = this.e0;
        int i7 = 100;
        if (z7 && this.L0) {
            wza wzaVar = wzaVarArr[z ? 1 : 0];
            if (wzaVar.f == null) {
                wzaVar.f = new no9();
            }
            wza wzaVar2 = wzaVarArr[z ? 1 : 0];
            no9 no9Var5 = wzaVar2.f;
            m0b m0bVar = this.L;
            uza uzaVar = this.a0;
            xza xzaVar = this.V;
            xza xzaVar2 = this.W;
            xza xzaVar3 = this.U;
            if (z) {
                int i8 = wzaVar2.y;
                if (i8 != 0) {
                    no9Var4 = no9Var5;
                    if (i8 != 2 && i8 != 5 && i8 != 6 && (i8 != 7 || qzaVar.e0())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i9 = wzaVarArr[z ? 1 : 0].y;
                        if (i9 == 1) {
                            if (xzaVar3 != null) {
                                xzaVar3.G(obj, false);
                                if (adapter != xzaVar3) {
                                    j1(adapter);
                                    wzaVarArr[z ? 1 : 0].h.setAdapter(xzaVar3);
                                }
                            }
                        } else if (i9 == 3) {
                            if (xzaVar2 != null) {
                                xzaVar2.G(obj, false);
                                if (adapter != xzaVar2) {
                                    j1(adapter);
                                    wzaVarArr[z ? 1 : 0].h.setAdapter(xzaVar2);
                                }
                            }
                        } else if (i9 == 4) {
                            if (xzaVar != null) {
                                xzaVar.G(obj, false);
                                if (adapter != xzaVar) {
                                    j1(adapter);
                                    wzaVarArr[z ? 1 : 0].h.setAdapter(xzaVar);
                                }
                            }
                        } else if (i9 == 7) {
                            if (uzaVar != null) {
                                uzaVar.F(obj, false);
                                if (adapter != uzaVar) {
                                    j1(adapter);
                                    wzaVarArr[z ? 1 : 0].h.setAdapter(uzaVar);
                                }
                            }
                        } else if (i9 == 11) {
                            if (m0bVar != null) {
                                m0bVar.E(this.N0, obj);
                                if (adapter != m0bVar) {
                                    j1(adapter);
                                    wzaVarArr[z ? 1 : 0].h.setAdapter(m0bVar);
                                }
                            }
                        } else if (i9 == 15 && j0bVar != null && adapter != j0bVar) {
                            j1(adapter);
                            kya kyaVar = wzaVarArr[z ? 1 : 0].h;
                            j0bVar.r = kyaVar;
                            kyaVar.setAdapter(j0bVar);
                        }
                    }
                }
                this.M0 = false;
                wya wyaVar = this.A0;
                if (wyaVar != null) {
                    wyaVar.g(false);
                }
                this.L0 = false;
                D1(true);
                return;
            }
            no9Var4 = no9Var5;
            if (wzaVar2.h != null) {
                int i10 = wzaVar2.y;
                if (i10 == 1) {
                    if (adapter != xzaVar3) {
                        j1(adapter);
                        wzaVarArr[z ? 1 : 0].h.setAdapter(xzaVar3);
                    }
                    xzaVar3.f();
                } else if (i10 == 3) {
                    if (adapter != xzaVar2) {
                        j1(adapter);
                        wzaVarArr[z ? 1 : 0].h.setAdapter(xzaVar2);
                    }
                    xzaVar2.f();
                } else if (i10 == 4) {
                    if (adapter != xzaVar) {
                        j1(adapter);
                        wzaVarArr[z ? 1 : 0].h.setAdapter(xzaVar);
                    }
                    xzaVar.f();
                } else if (i10 == 7) {
                    if (adapter != uzaVar) {
                        j1(adapter);
                        wzaVarArr[z ? 1 : 0].h.setAdapter(uzaVar);
                    }
                    uzaVar.f();
                } else if (i10 == 11) {
                    if (adapter != m0bVar) {
                        j1(adapter);
                        wzaVarArr[z ? 1 : 0].h.setAdapter(m0bVar);
                    }
                    m0bVar.f();
                }
            }
            wzaVarArr2 = wzaVarArr;
            t7Var = t7Var2;
            no9Var3 = no9Var4;
            b = 4;
            z4 = false;
            z5 = false;
            i3 = 8;
        } else {
            wza wzaVar3 = wzaVarArr[z ? 1 : 0];
            if (wzaVar3.e == null) {
                wzaVar3.e = new no9();
            }
            wza wzaVar4 = wzaVarArr[z ? 1 : 0];
            no9 no9Var6 = wzaVar4.e;
            wzaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i11 = wzaVarArr[z ? 1 : 0].y;
            if (i11 == 8 || z0(i11)) {
                layoutParams.topMargin = cn.M(O0());
            }
            kya kyaVar2 = wzaVarArr[z ? 1 : 0].h;
            int paddingLeft = kyaVar2.getPaddingLeft();
            wza wzaVar5 = wzaVarArr[z ? 1 : 0];
            wzaVarArr2 = wzaVarArr;
            kya kyaVar3 = wzaVar5.h;
            int U = U(wzaVar5.y);
            kyaVar3.k3 = U;
            int paddingRight = wzaVarArr2[z ? 1 : 0].h.getPaddingRight();
            kya kyaVar4 = wzaVarArr2[z ? 1 : 0].h;
            int T = T(y0());
            kyaVar4.l3 = T;
            kyaVar2.setPadding(paddingLeft, U, paddingRight, T);
            int i12 = wzaVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            zn9 zn9Var2 = this.s;
            pza pzaVar = this.I;
            l0b l0bVar = this.K;
            View view = this.N;
            iza izaVar = this.M;
            t7Var = t7Var2;
            p0b[] p0bVarArr = this.i1;
            if (i12 == 0) {
                zn9 zn9Var3 = this.n;
                if (adapter != zn9Var3) {
                    j1(adapter);
                    wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var3);
                }
                int i13 = -cn.M(1.0f);
                layoutParams.rightMargin = i13;
                layoutParams.leftMargin = i13;
                p0b p0bVar = p0bVarArr[0];
                boolean z8 = p0bVar.h && !p0bVar.e.isEmpty();
                i7 = iArr[0];
                wzaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                no9Var = p0bVarArr[0].t;
                z4 = z8;
                z2 = false;
            } else {
                if (i12 == 1) {
                    p0b p0bVar2 = p0bVarArr[1];
                    z3 = p0bVar2.h && !p0bVar2.e.isEmpty();
                    if (adapter != zn9Var2) {
                        j1(adapter);
                        wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var2);
                    }
                } else if (i12 == 2) {
                    p0b p0bVar3 = p0bVarArr[2];
                    z3 = p0bVar3.h && !p0bVar3.e.isEmpty();
                    zn9 zn9Var4 = this.w;
                    if (adapter != zn9Var4) {
                        j1(adapter);
                        wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var4);
                    }
                } else {
                    if (i12 == 3) {
                        zn9 zn9Var5 = this.r;
                        if (adapter != zn9Var5) {
                            j1(adapter);
                            wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var5);
                        }
                    } else if (i12 == 4) {
                        p0b p0bVar4 = p0bVarArr[4];
                        z3 = p0bVar4.h && !p0bVar4.e.isEmpty();
                        zn9 zn9Var6 = this.x;
                        if (adapter != zn9Var6) {
                            j1(adapter);
                            wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var6);
                        }
                    } else {
                        if (i12 == 5) {
                            zn9 zn9Var7 = this.H;
                            if (adapter != zn9Var7) {
                                j1(adapter);
                                wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var7);
                            }
                        } else if (i12 == 15) {
                            if (adapter != j0bVar) {
                                j1(adapter);
                                kya kyaVar5 = wzaVarArr2[z ? 1 : 0].h;
                                j0bVar.r = kyaVar5;
                                kyaVar5.setAdapter(j0bVar);
                            }
                        } else if (i12 == 6) {
                            if (adapter != pzaVar) {
                                j1(adapter);
                                wzaVarArr2[z ? 1 : 0].h.setAdapter(pzaVar);
                            }
                        } else if (i12 == 7) {
                            zn9 zn9Var8 = this.Q;
                            if (adapter != zn9Var8) {
                                j1(adapter);
                                wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var8);
                            }
                        } else if (m0(i12)) {
                            zn9 B1 = B1(wzaVarArr2[z ? 1 : 0].y);
                            if (adapter != B1) {
                                j1(adapter);
                                wzaVarArr2[z ? 1 : 0].h.setAdapter(B1);
                                wzaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            wza wzaVar6 = wzaVarArr2[z ? 1 : 0];
                            if (wzaVar6.y != 9) {
                                j76Var.h(wzaVar6.h);
                            }
                            i7 = iArr[1];
                        } else {
                            int i14 = wzaVarArr2[z ? 1 : 0].y;
                            if (i14 == 10) {
                                zn9 zn9Var9 = this.J;
                                if (adapter != zn9Var9) {
                                    j1(adapter);
                                    wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var9);
                                }
                            } else if (i14 == 11) {
                                if (adapter != l0bVar) {
                                    j1(adapter);
                                    wzaVarArr2[z ? 1 : 0].h.setAdapter(l0bVar);
                                    j76 j76Var2 = l0bVar.w;
                                    kya kyaVar6 = wzaVarArr2[z ? 1 : 0].h;
                                    l0bVar.s = kyaVar6;
                                    j76Var2.h(kyaVar6);
                                }
                                no9Var = l0bVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i14 == 12) {
                                if (adapter != null) {
                                    j1(adapter);
                                    wzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (izaVar.getParent() != wzaVarArr2[z ? 1 : 0]) {
                                    cn.F2(izaVar);
                                    wzaVarArr2[z ? 1 : 0].addView(izaVar, eff.d(-1, -1.0f, v28.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    q1(cn.M(56.0f) + this.S1, izaVar);
                                }
                            } else if (i14 == 13) {
                                if (adapter != null) {
                                    j1(adapter);
                                    wzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != wzaVarArr2[z ? 1 : 0]) {
                                    cn.F2(view);
                                    wzaVarArr2[z ? 1 : 0].addView(view);
                                    q1(this.S1, view);
                                }
                            } else if (i14 == 14) {
                                if (adapter != null) {
                                    j1(adapter);
                                    wzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (dyaVar != null && dyaVar.getParent() != wzaVarArr2[z ? 1 : 0]) {
                                    cn.F2(dyaVar);
                                    wzaVarArr2[z ? 1 : 0].addView(dyaVar);
                                    wzaVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        no9Var = no9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    no9Var = no9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                no9Var = no9Var6;
                z2 = true;
            }
            N1(wzaVarArr2[z ? 1 : 0]);
            if (z2) {
                wzaVarArr2[z ? 1 : 0].h.setSections(false);
                no9Var2 = no9Var;
            } else {
                kya kyaVar7 = wzaVarArr2[z ? 1 : 0].h;
                kyaVar7.getClass();
                no9Var2 = no9Var;
                f8c.l(kyaVar7, 20, d7c.c6, kyaVar7.r2);
                kyaVar7.X2 = false;
                kyaVar7.L2 = null;
                kyaVar7.M2 = null;
                kyaVar7.P2 = 0.0f;
                kyaVar7.Q2 = null;
                kyaVar7.R2 = null;
                kyaVar7.N2 = null;
                gn9 gn9Var = kyaVar7.K2;
                if (gn9Var != null) {
                    kyaVar7.v0(gn9Var);
                    kyaVar7.K2 = null;
                }
                um0 um0Var = kyaVar7.V2;
                if (um0Var != null) {
                    kyaVar7.v0(um0Var);
                    kyaVar7.V2 = null;
                }
            }
            M1(wzaVarArr2[z ? 1 : 0]);
            wza wzaVar7 = wzaVarArr2[z ? 1 : 0];
            int i15 = wzaVar7.y;
            kya kyaVar8 = wzaVar7.h;
            if (i15 == 11) {
                kyaVar8.setItemAnimator(wzaVar7.d);
            } else {
                kyaVar8.setItemAnimator(null);
                if (l0bVar != null && wzaVarArr2[z ? 1 : 0].h == l0bVar.s) {
                    j76 j76Var3 = l0bVar.w;
                    l0bVar.s = null;
                    j76Var3.h(null);
                }
            }
            if (izaVar != null && wzaVarArr2[z ? 1 : 0].y != 12 && izaVar.getParent() == wzaVarArr2[z ? 1 : 0]) {
                izaVar.a.onRemoveFromParent();
                wzaVarArr2[z ? 1 : 0].removeView(izaVar);
            }
            if (view != null && wzaVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                wza wzaVar8 = wzaVarArr2[z ? 1 : 0];
                if (parent == wzaVar8) {
                    wzaVar8.removeView(view);
                }
            }
            if (dyaVar != null && wzaVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = dyaVar.getParent();
                wza wzaVar9 = wzaVarArr2[z ? 1 : 0];
                if (parent2 == wzaVar9) {
                    wzaVar9.removeView(dyaVar);
                }
            }
            int i16 = wzaVarArr2[z ? 1 : 0].y;
            if (i16 != 0 && i16 != 11 && !m0(i16) && (i4 = wzaVarArr2[z ? 1 : 0].y) != 2 && i4 != 5 && i4 != 6 && ((i4 != 7 || qzaVar.e0()) && (i5 = wzaVarArr2[z ? 1 : 0].y) != 10 && i5 != 13 && i5 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (!(v3bVar != null ? v3bVar.Q : aVar.r0)) {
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
            int i17 = wzaVarArr2[z ? 1 : 0].y;
            if (i17 == 6) {
                if (!pzaVar.e && !pzaVar.h && pzaVar.d.isEmpty()) {
                    pzaVar.E(0L);
                }
            } else if (i17 != 7) {
                if (m0(i17)) {
                    x0b B12 = B1(wzaVarArr2[z ? 1 : 0].y);
                    if (B12 != null) {
                        nob nobVar = B12.s;
                        B12.Q();
                        wzaVarArr2[z ? 1 : 0].r.e(nobVar != null && (nobVar.k() || (f0() && nobVar.g() > 0)), z);
                        z4 = (nobVar == null || nobVar.g() <= 0 || w0()) ? false : true;
                    }
                } else {
                    int i18 = wzaVarArr2[z ? 1 : 0].y;
                    if (i18 != 10 && i18 != 11 && i18 != 12 && i18 != 13 && i18 != 14) {
                        if (i18 == 15) {
                            i18 = 8;
                        }
                        p0b p0bVar5 = p0bVarArr[i18];
                        if (!p0bVar5.g && !p0bVar5.i[0] && p0bVar5.a.isEmpty()) {
                            p0bVarArr[i18].g = true;
                            zn9Var2.f();
                            if (i18 == 0) {
                                byte b2 = p0bVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i, this.d, 1, eVar.getClassGuid(), p0bVarArr[i].p, null, null);
                            }
                            i = i18;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i, this.d, 1, eVar2.getClassGuid(), p0bVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i19 = wzaVarArr2[z ? 1 : 0].y;
            if (i19 == 8 || z0(i19)) {
                b = 4;
                wza wzaVar10 = wzaVarArr2[z ? 1 : 0];
                uya uyaVar = wzaVar10.r;
                boolean z0 = z0(wzaVar10.y);
                int y1 = y1(wzaVarArr2[z ? 1 : 0].y);
                yg0 yg0Var = uyaVar.b;
                d81 d81Var = uyaVar.f;
                yg0Var.setVisibility((z0 || x0() || o0()) ? 8 : 0);
                if (z0) {
                    d81Var.setVisibility(0);
                    d81Var.h(uo6.M0(2131744258, null), false);
                    i3 = 8;
                } else if (x0()) {
                    i3 = 8;
                    d81Var.setVisibility(8);
                } else {
                    i3 = 8;
                    uyaVar.setStickerType(11);
                    d81Var.setVisibility(!w0() ? 0 : 8);
                    d81Var.h(g(), false);
                }
                f8b f8bVar = uyaVar.d;
                if (z0) {
                    f8bVar.setText(uo6.M0(2131744236, null));
                    uyaVar.e.setText(uo6.M0(2131744237, null));
                } else {
                    f8bVar.setText(uo6.M0(!w0() ? y0() ? 2131747745 : 2131747716 : 2131747773, null));
                    uyaVar.e.setText(y0() ? uo6.M0(2131747717, null) : "");
                }
                d81Var.setOnClickListener(new aa9(this, z0, y1, (byte) 1));
            } else {
                wza wzaVar11 = wzaVarArr2[z ? 1 : 0];
                if (wzaVar11.y == 9) {
                    if (x0()) {
                        wzaVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        wzaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        wzaVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        wzaVarArr2[z ? 1 : 0].r.setStickerType(11);
                        wzaVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        wzaVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    wzaVarArr2[z ? 1 : 0].r.d.setText(uo6.M0(2131747815, null));
                    wzaVarArr2[z ? 1 : 0].r.e.setText(y0() ? uo6.M0(2131747816, null) : "");
                    b = 4;
                    wzaVarArr2[z ? 1 : 0].r.f.setOnClickListener(new fxa(this, b));
                    i3 = 8;
                } else {
                    b = 4;
                    wzaVar11.r.b.setVisibility(0);
                    wzaVarArr2[z ? 1 : 0].r.setStickerType(1);
                    wzaVarArr2[z ? 1 : 0].r.d.setText(uo6.M0(2131747736, null));
                    wzaVarArr2[z ? 1 : 0].r.e.setText(uo6.M0(2131745369, null));
                    i3 = 8;
                    wzaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            }
            z5 = false;
            wzaVarArr2[z ? 1 : 0].h.setVisibility(0);
            no9Var3 = no9Var2;
        }
        int i20 = i7;
        wza wzaVar12 = wzaVarArr2[z ? 1 : 0];
        wzaVar12.b = z4;
        H1(wzaVar12, z5);
        wzaVarArr2[z ? 1 : 0].s.x1(i20);
        wzaVarArr2[z ? 1 : 0].h.e0();
        if (no9Var3 != null) {
            wzaVarArr2[z ? 1 : 0].h.setRecycledViewPool(no9Var3);
        }
        if (this.o0 == 2) {
            if (v3bVar != null ? v3bVar.Q : aVar.r0) {
                this.q0 = true;
                if (v3bVar != null) {
                    v3bVar.z(true);
                } else {
                    aVar.t(true);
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
        cya cyaVar = this.N;
        if (cyaVar != null) {
            cyaVar.h();
            cyaVar.j();
        }
        r1(false);
        O1(z);
        l0b l0bVar = this.K;
        if (l0bVar != null) {
            l0bVar.x.clear();
        }
        return true;
    }

    public final /* synthetic */ void E0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.c1, str, new ut9(this, storyItem, (byte) 11));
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
        v3b v3bVar = this.f;
        if (v3bVar != null) {
            t7Var = v3bVar.C().a(i, i3);
        } else {
            int i4 = d7c.t8;
            int d0 = d0(i4);
            int i5 = d7c.s8;
            t7 t7Var2 = new t7(context, null, d0, d0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(t7Var2, new LinearLayout.LayoutParams(cn.M(54.0f), -1));
            this.E0.add(t7Var2);
            yi9 iconView = t7Var2.getIconView();
            z6c z6cVar = this.u1;
            if (iconView != null) {
                f8c.s(t7Var2.getIconView(), i5, z6cVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                b8c M = f8c.M(i4);
                t7Var2.setBackground(background);
                f8c.j(t7Var2, background, null, M, z6cVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void F0(HashSet hashSet, TL_stories.StoryItem storyItem, d76 d76Var, oob oobVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(oobVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(oobVar.a, j, storyItem);
            a0 = uo6.a0(null, null, 2131744184, oobVar.b);
        } else {
            uob storiesController = getStoriesController();
            int i = oobVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = uo6.a0(null, null, 2131743944, oobVar.b);
        }
        b61.b0(this.k1).Q(R.raw.contact_check, 36, cn.W2(a0)).j();
        d76Var.v();
    }

    public final void F1() {
        if (this.f == null) {
            try {
                int d0 = d0(d7c.s8);
                int d02 = d0(d7c.t8);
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
                            d7c.G1(t7Var.getBackground(), d02, true);
                        }
                    }
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public final /* synthetic */ void G0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.c1, storyItem);
    }

    public final void G1() {
        kya kyaVar;
        int i = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i >= wzaVarArr.length) {
                u0b u0bVar = this.n;
                if (u0bVar != null) {
                    u0bVar.f();
                }
                n0b n0bVar = this.s;
                if (n0bVar != null) {
                    n0bVar.f();
                }
                n0b n0bVar2 = this.w;
                if (n0bVar2 != null) {
                    n0bVar2.f();
                }
                o0b o0bVar = this.r;
                if (o0bVar != null) {
                    o0bVar.X(false);
                }
                n0b n0bVar3 = this.x;
                if (n0bVar3 != null) {
                    n0bVar3.f();
                }
                j0b j0bVar = this.y;
                if (j0bVar != null) {
                    j0bVar.f();
                }
                rza rzaVar = this.H;
                if (rzaVar != null) {
                    rzaVar.f();
                }
                kza kzaVar = this.S;
                if (kzaVar != null) {
                    kzaVar.f();
                }
                Iterator it = this.b2.values().iterator();
                while (it.hasNext()) {
                    ((z0b) it.next()).c.f();
                }
                return;
            }
            wza wzaVar = wzaVarArr[i];
            if (wzaVar != null && (kyaVar = wzaVar.h) != null && kyaVar.g0()) {
                post(new gxa(this, (byte) 13));
                return;
            }
            i++;
        }
    }

    public final yya H(Context context) {
        yya yyaVar = new yya(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            yyaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        yyaVar.f0 = (short) 320;
        int i3 = d7c.oi;
        int i4 = d7c.ni;
        yyaVar.P = i3;
        yyaVar.Q = i4;
        yyaVar.updateColors();
        yyaVar.setUseMinimalWidth(true);
        yyaVar.setDelegate(new zya(this));
        return yyaVar;
    }

    public final void H0(int i, TL_stories.StoryItem storyItem, String str) {
        v79 v79Var = new v79((Object) this, i, (Object) storyItem, (byte) 10);
        uob storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.c1, arrayList);
        b61.b0(this.k1).K(R.raw.chats_archived, cn.W2(uo6.G(1, "StoryRemovedFromAlbumTitle", str)), uo6.M0(2131743334, null), v79Var).j();
    }

    public final void H1(wza wzaVar, boolean z) {
        boolean z2 = wzaVar.b && this.a && !wzaVar.e();
        bn9 fastScroll = wzaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = wzaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            wzaVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<bn9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new wp4(fastScroll));
                wzaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<bn9, Float>) property, fastScroll.getAlpha(), 1.0f);
            wzaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public boolean I() {
        return this instanceof yq5;
    }

    public final /* synthetic */ void I0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        b61.b0(this.k1).G(R.raw.chats_archived, 5000, uo6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void I1() {
        t7 t7Var = this.k0;
        if (t7Var != null) {
            boolean z = this.k1.getMessagesController().I2(this.c1) || g0();
            t7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (t7Var.getBackground() != null) {
                    t7Var.setBackground(null);
                }
            } else if (t7Var.getBackground() == null) {
                int i = d7c.t8;
                k3a d0 = d7c.d0(d0(i), 5, -1);
                b8c M = f8c.M(i);
                t7Var.setBackground(d0);
                f8c.j(t7Var, d0, null, M, this.u1);
            }
        }
    }

    public final void J() {
        dya dyaVar = this.O;
        if (dyaVar != null && dyaVar.h()) {
            pa9 currentPage = dyaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            dyaVar.m(false, false);
        }
        gya gyaVar = this.P;
        if (gyaVar == null || !gyaVar.f) {
            return;
        }
        w1(false);
    }

    public final /* synthetic */ void J0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void J1() {
        dya dyaVar = this.O;
        if (dyaVar != null) {
            int M = cn.M(48.0f) + this.S1;
            hq3 hq3Var = this.G0;
            dyaVar.setPaddingTop(M + (hq3Var != null ? (int) hq3Var.c(cn.M(7.0f)) : 0));
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        wza[] wzaVarArr = this.b0;
        motionEvent.offsetLocation(x - wzaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - wzaVarArr[0].getY()) - wzaVarArr[0].h.getFastScroll().getY());
        return wzaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(int i, long j) {
        job A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        oob oobVar = (oob) A.h.remove(c);
        TLMethod_stories_deleteAlbum tLMethod_stories_deleteAlbum = new TLMethod_stories_deleteAlbum();
        tLMethod_stories_deleteAlbum.peer = cq7.w1(i3).n1(A.b);
        tLMethod_stories_deleteAlbum.album_id = oobVar.a;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_stories_deleteAlbum, null);
        A.g(true);
    }

    public final boolean L(int i) {
        p0b[] p0bVarArr = this.j1.n;
        if (p0bVarArr == null) {
            return false;
        }
        p0b[] p0bVarArr2 = this.i1;
        if (i == 0) {
            p0b p0bVar = p0bVarArr2[i];
            if (!p0bVar.h) {
                int[] iArr = p0bVar.f;
                int[] iArr2 = p0bVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = p0bVarArr2[i].f;
            int[] iArr4 = p0bVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        p0bVarArr2[i].a.addAll(p0bVarArr[i].a);
        p0bVarArr2[i].c.addAll(p0bVarArr[i].c);
        for (Map.Entry entry : p0bVarArr[i].d.entrySet()) {
            p0bVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            p0bVarArr2[i].b[i3] = p0bVarArr[i].b[i3].clone();
            p0b p0bVar2 = p0bVarArr2[i];
            int[] iArr5 = p0bVar2.j;
            p0b p0bVar3 = p0bVarArr[i];
            iArr5[i3] = p0bVar3.j[i3];
            p0bVar2.i[i3] = p0bVar3.i[i3];
        }
        p0bVarArr2[i].e.addAll(p0bVarArr[i].e);
        return !p0bVarArr[i].a.isEmpty();
    }

    public final void L0(int i, String str, long j) {
        job A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((oob) A.h.get(c)).b = str;
        TLMethod_stories_updateAlbum tLMethod_stories_updateAlbum = new TLMethod_stories_updateAlbum();
        tLMethod_stories_updateAlbum.peer = cq7.w1(i3).n1(A.b);
        tLMethod_stories_updateAlbum.album_id = i;
        tLMethod_stories_updateAlbum.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_stories_updateAlbum, null);
        A.g(true);
    }

    public final void L1(boolean z) {
        dya dyaVar;
        gya gyaVar;
        B(true, true);
        yi9 yi9Var = this.j0;
        if (yi9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((dyaVar = this.O) == null || !dyaVar.h()) && ((gyaVar = this.P) == null || !gyaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        yi9Var.setAlpha(f);
        if (z) {
            m(V(1.0f) > 0.5f);
        } else if (this.o0 == 2) {
            m(this.g0 > 0.1f);
        } else {
            m(this.f0 < 0.1f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r13v4 */
    public final boolean M(int i, zza zzaVar) {
        final ?? r13;
        zza zzaVar2;
        zza zzaVar3;
        nob nobVar;
        TLRPC.Chat O0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        cya cyaVar;
        byte b;
        cya cyaVar2;
        String str;
        c8 c8Var;
        boolean z;
        zza zzaVar4;
        c8 c8Var2;
        c8 c8Var3;
        z0b A1;
        boolean m0 = m0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        cq7 w1 = cq7.w1(currentAccount);
        long j = this.c1;
        TLRPC.User b2 = w1.b2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b3 = 3;
        byte b4 = 2;
        final byte b5 = 0;
        if (z0(i) && h && (A1 = A1(i)) != null) {
            int i3 = A1.b;
            zzaVar.X1(R.drawable.menu_add_stories, new kxa(this, i3, b5), uo6.M0(2131744251, null), false, true);
            h(zzaVar, eVar, this.c1, i3);
            zzaVar.X1(R.drawable.tabs_reorder, new kxa(this, i3, b4), uo6.M0(2131744243, null), false, true);
            zzaVar.X1(R.drawable.msg_delete, new kxa(this, i3, b3), uo6.M0(2131744249, null), true, true);
            zzaVar.y0();
            i(zzaVar);
            return true;
        }
        byte b6 = 11;
        if (i == 14) {
            dya dyaVar = this.O;
            if (dyaVar != null) {
                pa9 currentPage = dyaVar.getCurrentPage();
                qfb qfbVar = currentPage == null ? null : currentPage.e;
                if (qfbVar != null) {
                    long j3 = dyaVar.c;
                    int i4 = dyaVar.b;
                    boolean w = j3 == yuc.h(i4).e() ? true : j3 >= 0 ? false : fh2.w(5, cq7.w1(i4).O0(Long.valueOf(-j3)));
                    Runnable[] runnableArr = new Runnable[1];
                    byte b7 = 12;
                    if (qfbVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = zzaVar.X1(R.drawable.menu_sort_value, new yka(qfbVar, runnableArr, b7), uo6.M0(2131750075, null), false, false);
                        z = true;
                    }
                    if (dyaVar.b()) {
                        zzaVar.X1(R.drawable.menu_folder_add, new gxa(this, b6), uo6.M0(2131749976, str), false, true);
                        z = true;
                    }
                    if (dyaVar.e.h()) {
                        if (!qfbVar.i().isEmpty() || currentPage.d) {
                            zzaVar.X1(R.drawable.tabs_reorder, new gxa(this, b7), uo6.M0(2131749910, str), false, true);
                            zzaVar4 = zzaVar;
                        } else {
                            zzaVar4 = zzaVar;
                        }
                        z = true;
                    } else {
                        zzaVar4 = zzaVar;
                    }
                    if (z) {
                        zzaVar4.y0();
                    }
                    c8 C0 = zzaVar4.C0(uo6.M0(2131750073, str));
                    c8 C02 = zzaVar4.C0(uo6.M0(2131750077, str));
                    c8 C03 = zzaVar4.C0(uo6.M0(2131750072, str));
                    c8 C04 = zzaVar4.C0(uo6.M0(2131750074, str));
                    if (w) {
                        zzaVar4.y0();
                        c8 C05 = zzaVar4.C0(uo6.M0(2131750079, str));
                        c8Var3 = zzaVar4.C0(uo6.M0(2131750078, str));
                        c8Var2 = C05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    qfb qfbVar2 = qfbVar;
                    qja qjaVar = new qja(c8Var, qfbVar2, C0, C02, C03, C04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = qjaVar;
                    qjaVar.run();
                    ta9.l(C0, qfbVar2, runnableArr[0], 1);
                    ta9.l(C02, qfbVar2, runnableArr[0], 2);
                    ta9.l(C03, qfbVar2, runnableArr[0], 4);
                    ta9.l(C04, qfbVar2, runnableArr[0], 8);
                    if (w) {
                        ta9.l(c8Var4, qfbVar2, runnableArr[0], 256);
                        ta9.l(c8Var5, qfbVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || b2 == null || !b2.bot || !b2.bot_has_main_app || !b2.bot_can_edit || (cyaVar = this.N) == null) {
            if (i == 11) {
                zzaVar.X1(R.drawable.msg_discussion, new gxa(this, (byte) 8), uo6.M0(2131745426, null), false, true);
                zzaVar.y0();
                zzaVar.X1(R.drawable.msg_home, new gxa(this, (byte) 9), uo6.M0(2131754383, null), false, true);
                zzaVar.X1(R.drawable.msg_delete, new gxa(this, (byte) 10), uo6.M0(2131751513, null), false, true);
                return true;
            }
            if ((i == 8 || z0(i)) && h) {
                r13 = 1;
                zzaVar2 = zzaVar;
                zzaVar2.X1(R.drawable.menu_album_add, new gxa(this, b4), uo6.M0(2131744260, null), false, true);
                zzaVar2.y0();
            } else {
                zzaVar2 = zzaVar;
                r13 = 1;
            }
            i(zzaVar2);
            if (im3.B(j)) {
                return r13;
            }
            if (b2 != null && b2.bot) {
                return r13;
            }
            zzaVar2.X1(R.drawable.msg_calendar2, new kxa(this, i, r13), uo6.M0(2131752585, null), false, true);
            if (this.W0 == null || y0() || (O0 = cq7.w1(currentAccount).O0(Long.valueOf(this.W0.id))) == null || (tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                zzaVar3 = zzaVar;
            } else {
                zzaVar3 = zzaVar;
                zzaVar3.X1(R.drawable.msg_archive, new gxa(this, (byte) 3), uo6.M0(2131747375, null), false, true);
            }
            p0b[] p0bVarArr = this.i1;
            if (!m0) {
                p0b p0bVar = p0bVarArr[0];
                if (!p0bVar.s || !p0bVar.r) {
                    boolean[] zArr = p0bVar.i;
                    if (zArr[0] && zArr[r13] && p0bVar.l) {
                        return r13;
                    }
                }
            }
            zzaVar3.y0();
            final c8 C06 = zzaVar3.C0(uo6.M0(2131748292, null));
            final c8 C07 = zzaVar3.C0(uo6.M0(2131748291, null));
            if (!m0) {
                byte b8 = p0bVarArr[0].q;
                C06.setChecked((b8 == 0 || b8 == r13) ? r13 : false);
                byte b9 = p0bVarArr[0].q;
                C07.setChecked((b9 == 0 || b9 == 2) ? r13 : false);
                C06.setOnClickListener(new View.OnClickListener(this) { // from class: mxa
                    public final /* synthetic */ a1b b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = b5;
                        final c8 c8Var6 = C07;
                        final c8 c8Var7 = C06;
                        final a1b a1bVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                a1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: qxa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b12 = b11;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        a1b a1bVar2 = a1bVar;
                                        switch (b12) {
                                            case 0:
                                                a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                a1bVar2.y();
                                                break;
                                            default:
                                                a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                a1bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                a1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: qxa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        a1b a1bVar2 = a1bVar;
                                        switch (b122) {
                                            case 0:
                                                a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                a1bVar2.y();
                                                break;
                                            default:
                                                a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                a1bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                C07.setOnClickListener(new View.OnClickListener(this) { // from class: mxa
                    public final /* synthetic */ a1b b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = r13;
                        final c8 c8Var6 = C06;
                        final c8 c8Var7 = C07;
                        final a1b a1bVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                a1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: qxa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b11;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        a1b a1bVar2 = a1bVar;
                                        switch (b122) {
                                            case 0:
                                                a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                a1bVar2.y();
                                                break;
                                            default:
                                                a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                a1bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                a1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: qxa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        a1b a1bVar2 = a1bVar;
                                        switch (b122) {
                                            case 0:
                                                a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                a1bVar2.y();
                                                break;
                                            default:
                                                a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                a1bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return r13;
            }
            final x0b B1 = B1(i);
            if (B1 != null && (nobVar = B1.s) != null) {
                C06.setChecked(nobVar.n);
                C07.setChecked(B1.s.o);
            }
            final byte b10 = 0;
            C06.setOnClickListener(new View.OnClickListener(this) { // from class: lxa
                public final /* synthetic */ a1b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b11 = b10;
                    final x0b x0bVar = B1;
                    final c8 c8Var6 = C07;
                    final c8 c8Var7 = C06;
                    a1b a1bVar = this.b;
                    switch (b11) {
                        case 0:
                            final byte b12 = 0;
                            a1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: nxa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    nob nobVar2;
                                    nob nobVar3;
                                    byte b13 = b12;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    x0b x0bVar2 = x0bVar;
                                    switch (b13) {
                                        case 0:
                                            if (x0bVar2 != null && (nobVar2 = x0bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                nobVar2.n = z2;
                                                nobVar2.o = z3;
                                                nobVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (x0bVar2 != null && (nobVar3 = x0bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                nobVar3.n = z4;
                                                nobVar3.o = z5;
                                                nobVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 1;
                            a1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: nxa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    nob nobVar2;
                                    nob nobVar3;
                                    byte b132 = b13;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    x0b x0bVar2 = x0bVar;
                                    switch (b132) {
                                        case 0:
                                            if (x0bVar2 != null && (nobVar2 = x0bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                nobVar2.n = z2;
                                                nobVar2.o = z3;
                                                nobVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (x0bVar2 != null && (nobVar3 = x0bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                nobVar3.n = z4;
                                                nobVar3.o = z5;
                                                nobVar3.d(true);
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
            final byte b11 = 1;
            C07.setOnClickListener(new View.OnClickListener(this) { // from class: lxa
                public final /* synthetic */ a1b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b112 = b11;
                    final x0b x0bVar = B1;
                    final c8 c8Var6 = C06;
                    final c8 c8Var7 = C07;
                    a1b a1bVar = this.b;
                    switch (b112) {
                        case 0:
                            final byte b12 = 0;
                            a1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: nxa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    nob nobVar2;
                                    nob nobVar3;
                                    byte b132 = b12;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    x0b x0bVar2 = x0bVar;
                                    switch (b132) {
                                        case 0:
                                            if (x0bVar2 != null && (nobVar2 = x0bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                nobVar2.n = z2;
                                                nobVar2.o = z3;
                                                nobVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (x0bVar2 != null && (nobVar3 = x0bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                nobVar3.n = z4;
                                                nobVar3.o = z5;
                                                nobVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 1;
                            a1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: nxa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    nob nobVar2;
                                    nob nobVar3;
                                    byte b132 = b13;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    x0b x0bVar2 = x0bVar;
                                    switch (b132) {
                                        case 0:
                                            if (x0bVar2 != null && (nobVar2 = x0bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                nobVar2.n = z2;
                                                nobVar2.o = z3;
                                                nobVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (x0bVar2 != null && (nobVar3 = x0bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                nobVar3.n = z4;
                                                nobVar3.o = z5;
                                                nobVar3.d(true);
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
            return r13;
        }
        int itemsCount = cyaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().r4.H2.f()) {
            b = 5;
            cyaVar2 = cyaVar;
            zzaVar.X1(R.drawable.msg_addbot, new gxa(this, (byte) 4), uo6.M0(2131746281, null), false, true);
        } else {
            b = 5;
            cyaVar2 = cyaVar;
        }
        if (itemsCount > 1 && !cyaVar2.d()) {
            zzaVar.X1(R.drawable.tabs_reorder, new gxa(this, b), uo6.M0(2131746254, null), false, true);
        }
        if (itemsCount > 0) {
            zzaVar.X1(R.drawable.msg_select, new gxa(this, (byte) 6), uo6.M0(cyaVar2.d() ? 2131746252 : 2131746253, null), false, true);
        }
        if (!TextUtils.isEmpty(cyaVar2.getCurrentLang())) {
            zzaVar.X1(R.drawable.msg_delete, new gxa(this, (byte) 7), uo6.a0(null, null, 2131746255, onc.G0(cyaVar2.getCurrentLang(), null, null)), true, true);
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
            p0b[] p0bVarArr = this.i1;
            if (p0bVarArr[i3].h && !z) {
                return;
            }
            long j3 = this.c1;
            if (im3.B(j3)) {
                return;
            }
            p0bVarArr[i3].h = false;
            TLMethod_messages_getSearchResultsPositions tLMethod_messages_getSearchResultsPositions = new TLMethod_messages_getSearchResultsPositions();
            byte b = 2;
            if (i3 == 0) {
                byte b2 = p0bVarArr[i3].q;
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
            tLMethod_messages_getSearchResultsPositions.peer = eVar.getMessagesController().n1(j3);
            if (j != 0 && eVar.getUserConfig().e() == j3) {
                tLMethod_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().n1(j);
            }
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tLMethod_messages_getSearchResultsPositions, new t07(this, p0bVarArr[i3].p, i3, b)), eVar.getClassGuid());
        }
    }

    public final void M1(wza wzaVar) {
        boolean h1 = wzaVar.h.h1();
        if (h1) {
            wzaVar.h.setSectionsDrawBackground(this.R1);
        }
        byte b = 15;
        wzaVar.setDrawPageBackground((!this.R1 || h1 || wzaVar.y == 15) ? false : true);
        if (wzaVar.y != 15) {
            wzaVar.setClipToOutline(false);
            wzaVar.setBackground(null);
            wzaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = wzaVar.S;
        if (drawable == null) {
            drawable = wzaVar.getBackground();
        }
        Drawable d = s29.d(drawable, this.k1.getCurrentAccount(), this.c1, d7c.I.o());
        if (this.R1) {
            wzaVar.setBackground(null);
            wzaVar.setClipToOutline(false);
            wzaVar.setWallpaper(d);
        } else {
            wzaVar.setWallpaper(null);
            wzaVar.setBackground(d);
            wzaVar.setOutlineProvider(new tk(b));
            wzaVar.setClipToOutline(true);
        }
    }

    public final void N(int i, un9 un9Var, boolean z) {
        a0b a0bVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((bi6) un9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    a0bVar = null;
                    break;
                } else {
                    if (K0 <= ((a0b) arrayList.get(i3)).b) {
                        a0bVar = (a0b) arrayList.get(i3);
                        break;
                    }
                    i3++;
                }
            }
            if (a0bVar == null) {
                a0bVar = (a0b) y50.g(1, arrayList);
            }
            if (a0bVar != null) {
                B0(i, a0bVar.d, a0bVar.b + 1, z);
            }
        }
    }

    public final void N0(int i) {
        int i3;
        int i4 = 2;
        p0b[] p0bVarArr = this.i1;
        if (i == 0) {
            byte b = p0bVarArr[0].q;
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
        p0bVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, p0bVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), p0bVarArr[i].p, null, null);
    }

    public final void N1(wza wzaVar) {
        int i = wzaVar.y;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = eff.d(-1, -1.0f, v28.D1, f, f2, f3, f3);
        d.topMargin = Y(wzaVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = wzaVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        wzaVar.n.setLayoutParams(d);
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
            wza[] wzaVarArr = this.b0;
            if (i >= wzaVarArr.length) {
                return;
            }
            int childCount = wzaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = wzaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof zwa) {
                    ((zwa) childAt).b(false, z);
                } else if (childAt instanceof d1b) {
                    ((d1b) childAt).j(false, z);
                } else if (childAt instanceof cxa) {
                    ((cxa) childAt).f(false, z);
                } else if (childAt instanceof vwa) {
                    ((vwa) childAt).e(false, z);
                } else if (childAt instanceof r13) {
                    ((r13) childAt).c(false, z);
                } else if (childAt instanceof am3) {
                    ((am3) childAt).a0(false, z);
                }
            }
            i++;
        }
    }

    public final String P(boolean z) {
        int i;
        int i3;
        TLRPC.MessageMedia messageMedia;
        cya cyaVar;
        if (!o0()) {
            return uo6.M0(2131752960, null);
        }
        if (z && (cyaVar = this.N) != null) {
            return cyaVar.getBotPreviewsSubtitle();
        }
        kza kzaVar = this.S;
        if (kzaVar == null || kzaVar.s == null) {
            i = 0;
            i3 = 0;
        } else {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < kzaVar.s.i.size(); i4++) {
                qh7 qh7Var = (qh7) kzaVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = qh7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (qh7.W4(messageMedia.document)) {
                        i3++;
                    } else if (qh7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i3 == 0) {
            return uo6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(uo6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(uo6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void P1(float f) {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[1];
        float f2 = 0.0f;
        if (wzaVar != null && wzaVar.y == 11) {
            f2 = 0.0f + f;
        }
        wza wzaVar2 = wzaVarArr[0];
        if (wzaVar2 != null && wzaVar2.y == 11) {
            f2 += 1.0f - f;
        }
        t7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        t7Var.setScaleX(f3);
        t7Var.setScaleY(f3);
        t7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final wza Q(int i) {
        int i3 = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i3 >= wzaVarArr.length) {
                return null;
            }
            wza wzaVar = wzaVarArr[i3];
            if (wzaVar != null && wzaVar.y == i) {
                return wzaVar;
            }
            i3++;
        }
    }

    public final void Q1() {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        wza wzaVar = this.b0[1];
        byte b = 0;
        boolean z = wzaVar != null && wzaVar.y == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new rxa(this, z, b)).setDuration(420L).setInterpolator(k93.h).start();
    }

    public final void R0() {
        nob nobVar;
        nob nobVar2;
        this.w1.a();
        kza kzaVar = this.S;
        if (kzaVar != null && (nobVar2 = kzaVar.s) != null && nobVar2 != null) {
            nobVar2.z(kzaVar.w);
        }
        mza mzaVar = this.T;
        if (mzaVar != null && (nobVar = mzaVar.s) != null && nobVar != null) {
            nobVar.z(mzaVar.w);
        }
        Iterator it = this.b2.values().iterator();
        while (it.hasNext()) {
            y0b y0bVar = ((z0b) it.next()).c;
            nob nobVar3 = y0bVar.s;
            if (nobVar3 != null && nobVar3 != null) {
                nobVar3.z(y0bVar.w);
            }
        }
    }

    public final void R1() {
        boolean z;
        nob nobVar;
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
            qh7 qh7Var = (qh7) sparseArrayArr[0].valueAt(i);
            kza kzaVar = this.S;
            if (kzaVar != null && (nobVar = kzaVar.s) != null && !nobVar.m(qh7Var.i1())) {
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

    public final void S0(int i, View view, qh7 qh7Var, int i3) {
        String str;
        if (qh7Var == null || s0()) {
            return;
        }
        gya gyaVar = this.P;
        if (gyaVar == null || !gyaVar.f) {
            int i4 = 0;
            i4 = 0;
            if (this.r1) {
                int i5 = 8;
                if (i3 == 8 && !p()) {
                    return;
                }
                char c = qh7.E0(qh7Var.k) == this.c1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.S0;
                if (sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0) {
                    sparseArrayArr[c].remove(qh7Var.i1());
                    if (!qh7Var.s(null, false)) {
                        this.T0--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(qh7Var.i1(), qh7Var);
                    if (!qh7Var.s(null, false)) {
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
                if (view instanceof zwa) {
                    ((zwa) view).b(sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0, true);
                } else if (view instanceof e1b) {
                    ((e1b) view).b(0, sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0, true);
                } else if (view instanceof cxa) {
                    ((cxa) view).f(sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0, true);
                } else if (view instanceof vwa) {
                    ((vwa) view).e(sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0, true);
                } else if (view instanceof r13) {
                    ((r13) view).c(sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0, true);
                } else if (view instanceof d1b) {
                    ((d1b) view).j(sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0, true);
                }
            } else {
                nya nyaVar = this.g1;
                p0b[] p0bVarArr = this.i1;
                e eVar = this.k1;
                if (i3 == 0) {
                    p0b p0bVar = p0bVarArr[i3];
                    int i6 = i - p0bVar.m;
                    if (i6 >= 0 && i6 < p0bVar.a.size()) {
                        PhotoViewer.r0().U1(null, eVar, null);
                        PhotoViewer.r0().o1(p0bVarArr[i3].a, i6, this.c1, this.V0, this.d, nyaVar);
                    }
                } else if (i3 == 2 || i3 == 4) {
                    if (view instanceof vwa) {
                        ((vwa) view).a();
                    }
                } else if (i3 == 5) {
                    PhotoViewer.r0().U1(null, eVar, null);
                    int indexOf = p0bVarArr[i3].a.indexOf(qh7Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().o1(jz6.s(qh7Var), 0, 0L, 0L, 0L, nyaVar);
                    } else {
                        PhotoViewer.r0().o1(p0bVarArr[i3].a, indexOf, this.c1, this.V0, this.d, nyaVar);
                    }
                } else if (i3 != 1) {
                    byte b = 3;
                    if (i3 == 3) {
                        try {
                            TLRPC.WebPage webPage = qh7.r1(qh7Var.k) != null ? qh7.r1(qh7Var.k).webpage : null;
                            if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                                str = null;
                            } else {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(qh7Var) == null) {
                                        eVar.createArticleViewer(false).L(qh7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str2 = webPage.embed_url;
                                if (str2 != null && str2.length() != 0) {
                                    l24.E0(eVar, qh7Var, this.g1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            }
                            if (str == null) {
                                ArrayList arrayList = ((cxa) view).I;
                                str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                            }
                            if (str != null) {
                                e1(str);
                            }
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                    } else if (m0(i3)) {
                        x0b B1 = B1(i3);
                        nob nobVar = B1 != null ? B1.s : null;
                        if (nobVar == null) {
                            return;
                        }
                        nvb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = getContext();
                        int i1 = qh7Var.i1();
                        cpb a = cpb.a(this.b0[0].h);
                        a.e = new cka(nobVar, b);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                            i4 = cn.M(68.0f);
                        }
                        a.s += i4;
                        orCreateStoryViewer.G(context, i1, nobVar, a);
                    }
                } else if (view instanceof zwa) {
                    zwa zwaVar = (zwa) view;
                    TLRPC.Document I0 = qh7Var.I0();
                    if (zwaVar.K) {
                        if (qh7Var.x()) {
                            PhotoViewer.r0().U1(null, eVar, null);
                            int indexOf2 = p0bVarArr[i3].a.indexOf(qh7Var);
                            if (indexOf2 < 0) {
                                PhotoViewer.r0().o1(jz6.s(qh7Var), 0, 0L, 0L, 0L, nyaVar);
                                return;
                            } else {
                                PhotoViewer.r0().o1(p0bVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, nyaVar);
                                return;
                            }
                        }
                        cn.u2(qh7Var, eVar.getParentActivity(), eVar);
                    } else if (zwaVar.J) {
                        eVar.getFileLoader().g(I0);
                        zwaVar.f(true);
                    } else {
                        qh7 message = zwaVar.getMessage();
                        message.P = true;
                        eVar.getFileLoader().a0(I0, message, 0, 0);
                        zwaVar.f(true);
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
        dya dyaVar;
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
        s0b s0bVar;
        yya yyaVar = this.z0;
        if (yyaVar == null) {
            return;
        }
        boolean z11 = !this.s1.x() ? false : z;
        boolean z12 = (this.M == null || (s0bVar = this.j1) == null || !s0bVar.f) ? false : true;
        long j = this.c1;
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e eVar = this.k1;
        if (i13 <= 0 || eVar == null) {
            i = 1;
            user = null;
        } else {
            i = 1;
            user = eVar.getMessagesController().b2(Long.valueOf(j));
        }
        boolean z13 = (user != null && user.bot && user.bot_has_main_app && user.bot_can_edit) ? i : false;
        int i14 = (user == null || !user.bot || user.bot_can_edit || (userFull4 = this.X0) == null || (botInfo = userFull4.bot_info) == null || !botInfo.has_preview_medias || z13) ? 0 : i;
        int i15 = ((im3.D(j) || im3.y(j)) && !im3.B(j) && (((userFull = this.X0) != null && userFull.stories_pinned_available) || (((chatFull = this.W0) != null && chatFull.stories_pinned_available) || y0())) && l0()) ? i : 0;
        dya dyaVar2 = this.O;
        int i16 = i14;
        boolean z14 = (dyaVar2 == null || (((userFull3 = this.X0) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.W0) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i17 = i15;
        TLRPC.ChatFull chatFull4 = this.W0;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.X0;
            if (userFull5 == null) {
                profileTab = null;
                boolean z15 = z11;
                int i18 = this.H1 == yyaVar.s0 ? i : 0;
                boolean z16 = (i17 == 0 || i16 != 0) ? i : false;
                int i19 = i18;
                i3 = z16 == yyaVar.e(8) ? i19 + 1 : i19;
                if (z13 != yyaVar.e(13)) {
                    i3++;
                }
                if (w0() != yyaVar.e(8)) {
                    i3++;
                }
                if (z14 == yyaVar.e(14) || (dyaVar2 != null && z14 && this.G1 != dyaVar2.getLastEmojisHash())) {
                    i3++;
                }
                y0 = y0();
                int i20 = 14;
                oza ozaVar = this.Q;
                int[] iArr2 = this.O0;
                if (y0) {
                    z2 = z14;
                    int i21 = i3;
                    int i22 = (ozaVar.d == null ? i : false) == yyaVar.e(7) ? i21 + 1 : i21;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i9 = 0;
                    } else {
                        z9 = false;
                        i9 = 0;
                    }
                    int i23 = i22;
                    int i24 = z9 == yyaVar.e(i9) ? i23 + 1 : i23;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i10 = z10;
                    } else {
                        i10 = i;
                        z10 = false;
                    }
                    int i25 = i24;
                    int i26 = z10 == yyaVar.e(i10) ? i25 + 1 : i25;
                    if (im3.B(j)) {
                        i11 = i26;
                    } else {
                        int i27 = i26;
                        int i28 = (iArr2[3] <= 0) == yyaVar.e(3) ? i27 + 1 : i27;
                        i11 = (iArr2[4] <= 0) == yyaVar.e(4) ? i28 + 1 : i28;
                    }
                    int i29 = i12;
                    int i30 = (iArr2[2] <= 0) == yyaVar.e(2) ? i29 + 1 : i29;
                    int i31 = (iArr2[5] <= 0) == yyaVar.e(5) ? i30 + 1 : i30;
                    int i32 = (iArr2[6] <= 0) == yyaVar.e(6) ? i31 + 1 : i31;
                    boolean z17 = !this.J.d.isEmpty();
                    int i33 = i32;
                    i3 = z17 != yyaVar.e(10) ? i33 + 1 : i33;
                    z3 = k0() && !eVar.getMessagesController().J1().b && eVar.getMessagesController().J1().e();
                    z4 = z17;
                    if (z3 != yyaVar.e(11)) {
                        i3++;
                    }
                    if (z12 != yyaVar.e(12)) {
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
                        TransitionManager.beginDelayedTransition(yyaVar.getTabsContainer(), transitionSet);
                        yyaVar.b0 = yyaVar.w;
                        yyaVar.c0 = yyaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray g = yyaVar.g();
                    if (i3 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (w0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, uo6.M0(2131746199, null)));
                        yyaVar.f0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i16 != 0) {
                        arrayList.add(new Pair(8, uo6.M0(2131746256, str)));
                    } else if ((im3.D(j) || im3.y(j)) && !im3.B(j) && ((((userFull2 = this.X0) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.W0) != null && chatFull2.stories_pinned_available) || y0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, uo6.M0(2131746291, null)));
                            yyaVar.f0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, uo6.M0(2131746199, null)));
                            if (y0()) {
                                arrayList.add(new Pair(9, uo6.M0(2131746291, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M03 = uo6.M0(2131746240, null);
                        HashMap hashMap = ta9.d0;
                        qfb qfbVar = dyaVar2.d;
                        Object obj2 = "";
                        if (qfbVar == null) {
                            dyaVar = dyaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M03;
                            i4 = i13;
                        } else {
                            ArrayList arrayList2 = qfbVar.l;
                            str6 = M03;
                            i4 = i13;
                            sparseArray = g;
                            num = 4;
                            Pair pair2 = new Pair(Integer.valueOf(yuc.w0), Long.valueOf(dyaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (qfbVar.i && (obj = (CharSequence) hashMap.get(pair2)) != null) {
                                    obj2 = obj;
                                }
                                dyaVar = dyaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i34 = 0;
                                while (true) {
                                    dyaVar = dyaVar2;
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
                                    dyaVar2 = dyaVar;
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
                                    this.G1 = dyaVar.getLastEmojisHash();
                                }
                                i7 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i7];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                pair = new Pair(14, TextUtils.concat(charSequenceArr2));
                                this.G1 = dyaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i7 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i7];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        pair = new Pair(14, TextUtils.concat(charSequenceArr22));
                        this.G1 = dyaVar.getLastEmojisHash();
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
                        arrayList.add(new Pair(13, uo6.M0(2131746256, null)));
                    }
                    if (!y0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, uo6.M0(2131745469, null)));
                        } else {
                            str3 = null;
                        }
                        if (ozaVar.d != null) {
                            arrayList.add(new Pair(7, uo6.M0(2131749071, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && ozaVar.d == null) {
                                arrayList.add(new Pair(0, uo6.M0(2131744962, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, uo6.M0(2131744963, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, uo6.M0(2131745455, str4)));
                                    cq7.g1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] > 0) {
                                    arrayList.add(new Pair(1, uo6.M0(2131744970, null)));
                                }
                                if (pair != null && z19) {
                                    arrayList.add(pair);
                                }
                                if (im3.B(j)) {
                                    if (iArr[3] > 0) {
                                        str5 = null;
                                        arrayList.add(new Pair(3, uo6.M0(2131744966, null)));
                                    } else {
                                        str5 = null;
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, uo6.M0(2131744961, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, uo6.M0(2131744959, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    str5 = null;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, uo6.M0(2131744961, null)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, uo6.M0(2131744958, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, uo6.M0(2131744969, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, uo6.M0(2131744968, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, uo6.M0(i4 > 0 ? 2131744845 : 2131744841, null)));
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
                        if (im3.B(j)) {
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
                    if (yyaVar.s0) {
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
                                        M0 = uo6.M0(2131744962, null);
                                    } else if (i36 == 1) {
                                        M0 = uo6.M0(2131744970, null);
                                    } else if (i36 == 2) {
                                        M0 = uo6.M0(2131744958, null);
                                    } else if (i36 == 3) {
                                        M0 = uo6.M0(2131744966, null);
                                    } else if (i36 == 4) {
                                        M0 = uo6.M0(2131744961, null);
                                    } else if (i36 != 5) {
                                        if (i36 == 8) {
                                            M02 = uo6.M0(2131746199, null);
                                        } else if (i36 != i20) {
                                            str2 = null;
                                            arrayList.add(new Pair(valueOf2, str2));
                                        } else {
                                            M02 = uo6.M0(2131746240, null);
                                        }
                                        str2 = M02;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = uo6.M0(2131744969, null);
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
                                if (yyaVar.e(((Integer) pair3.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    yyaVar.a(((Integer) pair3.first).intValue(), (CharSequence) pair3.second, sparseArray2);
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
                this.H1 = yyaVar.s0;
                yyaVar.c();
                Y0();
                C();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z152 = z11;
        if (this.H1 == yyaVar.s0) {
        }
        if (i17 == 0) {
        }
        int i192 = i18;
        if (z16 == yyaVar.e(8)) {
        }
        if (z13 != yyaVar.e(13)) {
        }
        if (w0() != yyaVar.e(8)) {
        }
        if (z14 == yyaVar.e(14)) {
        }
        i3++;
        y0 = y0();
        int i202 = 14;
        oza ozaVar2 = this.Q;
        int[] iArr22 = this.O0;
        if (y0) {
        }
        if (i3 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.H1 = yyaVar.s0;
        yyaVar.c();
        Y0();
        C();
    }

    public final int T(boolean z) {
        return this.O1 + this.U1 + (z ? cn.M(52.0f) : 0);
    }

    public final boolean T0(qh7 qh7Var, View view, int i, boolean z) {
        gya gyaVar;
        final TL_stories.StoryItem storyItem;
        kza kzaVar;
        nob nobVar;
        final byte b = 0;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && qh7Var != null && ((gyaVar = this.P) == null || !gyaVar.f)) {
                cn.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.c1;
                int i3 = 8;
                final byte b2 = 1;
                if (!z || (!(z0(getClosestTab()) || getClosestTab() == 8) || this.r1)) {
                    char c = qh7.E0(qh7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(qh7Var.i1(), qh7Var);
                    if (!qh7Var.s(null, false)) {
                        this.T0++;
                    }
                    this.c0.setVisibility(this.T0 == 0 ? 0 : 8);
                    t7 t7Var = this.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    t7 t7Var2 = this.k0;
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
                        ArrayList arrayList2 = this.E0;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        View view2 = (View) arrayList2.get(i4);
                        cn.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i4++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.U0 = false;
                    if (view instanceof zwa) {
                        ((zwa) view).b(true, true);
                    } else if (view instanceof e1b) {
                        ((e1b) view).b(i, true, true);
                    } else if (view instanceof cxa) {
                        ((cxa) view).f(true, true);
                    } else if (view instanceof vwa) {
                        ((vwa) view).e(true, true);
                    } else if (view instanceof r13) {
                        ((r13) view).c(true, true);
                    } else if (view instanceof d1b) {
                        ((d1b) view).j(true, true);
                    }
                    if (!this.r1) {
                        r1(true);
                    }
                    P0(sparseArrayArr[0]);
                    I1();
                    return true;
                }
                if (view instanceof d1b) {
                    d1b d1bVar = (d1b) view;
                    d1bVar.k(d1bVar.r, d1bVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = qh7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean z0 = z0(getClosestTab());
                    d76 L = d76.L(eVar, view);
                    d76 M = L.M();
                    M.b(R.drawable.ic_ab_back, uo6.M0(2131753710, null), new wq1(L, b), false);
                    M.k();
                    d76.e(M, getStoriesController().A(j, true), hashSet, true, new pxa(this, storyItem2, L, b2), new fx0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, uo6.M0(2131744258, null), new u30(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, uo6.M0(2131744242, null), new qwa((Object) this, (Object) qh7Var, (Object) view, i, (byte) 2), false);
                    final byte b3 = 3;
                    if (z0) {
                        int y1 = y1(getClosestTab());
                        String v = getStoriesController().v(y1, j);
                        L.b(R.drawable.tabs_reorder, uo6.M0(2131744243, null), new kxa(this, y1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, uo6.M0(2131744244, null), new qwa((Object) this, y1, (Object) storyItem, (Object) v, (byte) 3), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (kzaVar = this.S) != null && (nobVar = kzaVar.s) != null) {
                            if (nobVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, uo6.M0(2131744240, null), new Runnable(this) { // from class: txa
                                    public final /* synthetic */ a1b b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        a1b a1bVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a1bVar.u1, a1bVar.getContext());
                                                String M0 = uo6.M0(2131751410, null);
                                                ef efVar = alertDialog$Builder.a;
                                                efVar.V = M0;
                                                efVar.X = uo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(uo6.M0(2131751521, null), new yxa(a1bVar, storyItem3));
                                                alertDialog$Builder.g(uo6.M0(2131752532, null), new wfa((byte) 11));
                                                efVar.show();
                                                efVar.i();
                                                break;
                                            case 1:
                                                a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                a1bVar.I0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, uo6.M0(2131744245, null), new Runnable(this) { // from class: txa
                                    public final /* synthetic */ a1b b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        a1b a1bVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a1bVar.u1, a1bVar.getContext());
                                                String M0 = uo6.M0(2131751410, null);
                                                ef efVar = alertDialog$Builder.a;
                                                efVar.V = M0;
                                                efVar.X = uo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(uo6.M0(2131751521, null), new yxa(a1bVar, storyItem3));
                                                alertDialog$Builder.g(uo6.M0(2131752532, null), new wfa((byte) 11));
                                                efVar.show();
                                                efVar.i();
                                                break;
                                            case 1:
                                                a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                a1bVar.I0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, uo6.M0(2131744250, null), new Runnable(this) { // from class: txa
                            public final /* synthetic */ a1b b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                a1b a1bVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a1bVar.u1, a1bVar.getContext());
                                        String M0 = uo6.M0(2131751410, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M0;
                                        efVar.X = uo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(uo6.M0(2131751521, null), new yxa(a1bVar, storyItem3));
                                        alertDialog$Builder.g(uo6.M0(2131752532, null), new wfa((byte) 11));
                                        efVar.show();
                                        efVar.i();
                                        break;
                                    case 1:
                                        a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        a1bVar.I0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, uo6.M0(2131751521, null), new Runnable(this) { // from class: txa
                        public final /* synthetic */ a1b b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            a1b a1bVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a1bVar.u1, a1bVar.getContext());
                                    String M0 = uo6.M0(2131751410, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = uo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(uo6.M0(2131751521, null), new yxa(a1bVar, storyItem3));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), new wfa((byte) 11));
                                    efVar.show();
                                    efVar.i();
                                    break;
                                case 1:
                                    a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    a1bVar.I0(storyItem3);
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
        wza wzaVar = this.b0[0];
        if (r0(wzaVar)) {
            ci5 ci5Var = wzaVar.O;
            bi5 bi5Var = ci5Var.b;
            un9 un9Var = ci5Var.a;
            if (ci5Var.e == 0 && ci5Var.c.g(i3) >= 0 && un9Var.getWidth() > 0 && un9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(un9Var.getHeight(), bi5Var.M()));
                float height = un9Var.getHeight() - un9Var.getPaddingBottom();
                float width = un9Var.getWidth() / 2.0f;
                float height2 = height > max ? (max + height) / 2.0f : un9Var.getHeight() / 2.0f;
                if (bi5Var.x(height2)) {
                    di5 di5Var = ci5Var.d;
                    if (di5Var.e == 2) {
                        di5Var.e = (byte) 3;
                        di5Var.g = -1;
                        di5Var.f = -1;
                    }
                    if (ci5Var.b(width, height2)) {
                        ci5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (r0(wzaVar)) {
            wzaVar.s.x1(i3);
            wzaVar.h.e0();
            cn.Z3(wzaVar.h);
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
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[0];
        if (wzaVar == null) {
            return null;
        }
        boolean m0 = m0(wzaVar.y);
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
                xwa.C(S);
            } else if (X(wzaVarArr[0].y) >= 5 || z0(wzaVarArr[0].y)) {
                xwa.G(S);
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
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[1];
        if (wzaVar != null && h0(wzaVar.y)) {
            f2 = 0.0f + f;
        }
        wza wzaVar2 = wzaVarArr[0];
        return (wzaVar2 == null || !h0(wzaVar2.y)) ? f2 : (1.0f - f) + f2;
    }

    public final void V0(float f) {
        wza[] wzaVarArr = this.b0;
        if (f != 1.0f || wzaVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                wzaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                wzaVarArr[1].setTranslationX(wzaVarArr[0].getMeasuredWidth() - (wzaVarArr[0].getMeasuredWidth() * f));
            } else {
                wzaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                wzaVarArr[1].setTranslationX((wzaVarArr[0].getMeasuredWidth() * f) - wzaVarArr[0].getMeasuredWidth());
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
                wza wzaVar = wzaVarArr[0];
                wzaVarArr[0] = wzaVarArr[1];
                wzaVarArr[1] = wzaVar;
                wzaVar.setVisibility(8);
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
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[0];
        if (wzaVar == null) {
            return null;
        }
        if (this.d1 && m0(wzaVar.y)) {
            return null;
        }
        boolean m0 = m0(wzaVarArr[0].y);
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
                xwa.C(S);
            } else if (X(wzaVarArr[0].y) >= 5 || z0(wzaVarArr[0].y)) {
                xwa.G(S);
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
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[1];
        if (wzaVar != null && v0(wzaVar.y) && wzaVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        wza wzaVar2 = wzaVarArr[0];
        return (wzaVar2 == null || !v0(wzaVar2.y) || wzaVarArr[0].y == 11) ? f2 : (1.0f - f) + f2;
    }

    public final int X(int i) {
        x0b B1;
        nob nobVar;
        if (!m0(i) || (B1 = B1(i)) == null || (nobVar = B1.s) == null) {
            return 0;
        }
        return nobVar.g();
    }

    public final int Y(int i) {
        gya gyaVar = this.P;
        return (int) ((gyaVar == null || !(z0(i) || i == 8)) ? 0.0f : gyaVar.getVisibilityFactor() * cn.M(40.0f));
    }

    public void Y0() {
        boolean z = y0() || n0();
        v0b v0bVar = this.T.x;
        if (v0bVar != null) {
            v0bVar.b(z && getClosestTab() == 9);
        }
        v0b v0bVar2 = this.S.x;
        if (v0bVar2 != null) {
            v0bVar2.b(z && getClosestTab() == 8);
        }
        for (z0b z0bVar : this.b2.values()) {
            y0b y0bVar = z0bVar.c;
            if (y0bVar.s != null) {
                y0bVar.x.b(z && getClosestTab() == z0bVar.a);
            }
        }
        t7 t7Var = this.e0;
        if (t7Var != null) {
            wya wyaVar = this.A0;
            t7Var.setSearchFieldHint(uo6.M0((wyaVar != null && wyaVar.a() && getSelectedTab() == 11) ? 2131745430 : 2131745398, null));
        }
        C();
        B(true, true);
    }

    public void Z0(float f) {
        Q0();
    }

    public final void a1(int i, long j, e eVar) {
        new vja(eVar, j, this.f1[1], new s08(this, j, i, (byte) 2)).show();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.ui));
        hashSet.add(Integer.valueOf(d7c.X5));
        hashSet.add(Integer.valueOf(d7c.si));
        hashSet.add(Integer.valueOf(d7c.ti));
        hashSet.add(Integer.valueOf(d7c.E6));
        hashSet.add(Integer.valueOf(d7c.D6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.kj));
        hashSet.add(Integer.valueOf(d7c.ri));
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.T8));
        hashSet.add(Integer.valueOf(d7c.R8));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.di));
        hashSet.add(Integer.valueOf(d7c.Y6));
        hashSet.add(Integer.valueOf(d7c.Z6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.r7));
        hashSet.add(Integer.valueOf(d7c.n7));
        hashSet.add(Integer.valueOf(d7c.q7));
        hashSet.add(Integer.valueOf(d7c.Vd));
        hashSet.add(Integer.valueOf(d7c.hd));
    }

    public final float b0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i3 >= wzaVarArr.length) {
                break;
            }
            wza wzaVar = wzaVarArr[i3];
            if (wzaVar != null) {
                int i5 = wzaVar.y;
                if ((z && i == 8 && z0(i5)) || i5 == i) {
                    i4++;
                    width = wzaVarArr[i3].getTranslationX();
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
        el.s0(eVar, uo6.M0(2131751521, null), cn.W2(uo6.a0(null, null, 2131744248, getStoriesController().v(i, j))), uo6.M0(2131751521, null), true, new g12((Object) this, j, i, (byte) 6));
    }

    public final float c0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i3 >= wzaVarArr.length) {
                return f;
            }
            wza wzaVar = wzaVarArr[i3];
            if (wzaVar != null) {
                int i4 = wzaVar.y;
                if ((z && i == 8 && z0(i4)) || i4 == i) {
                    f = (1.0f - Math.abs(wzaVarArr[i3].getTranslationX() / getWidth())) + f;
                }
            }
            i3++;
        }
    }

    public final void c1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        z6c resourceProvider = eVar.getResourceProvider();
        gh ghVar = new gh((Object) this, j, i, (byte) 6);
        Pattern pattern = el.a;
        el.O(context, eVar, uo6.M0(2131744235, null), uo6.M0(2131744234, null), uo6.M0(2131744233, null), v, 12, uo6.M0(2131745842, null), resourceProvider, ghVar);
    }

    public final int d0(int i) {
        z6c z6cVar = this.u1;
        return z6cVar != null ? z6cVar.h(i) : d7c.v0(null, i, false);
    }

    public final void d1(int i, boolean z) {
        wza[] wzaVarArr = this.b0;
        if (wzaVarArr[0].y == i) {
            return;
        }
        wza wzaVar = wzaVarArr[1];
        wzaVar.y = i;
        wzaVar.setVisibility(0);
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
    @Override // r28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i3, Object... objArr) {
        kya kyaVar;
        qh7 qh7Var;
        TL_stories.StoryItem storyItem;
        TL_stories.StoryViews storyViews;
        int i4;
        ArrayList arrayList;
        u0b u0bVar;
        int i5;
        int size;
        int i6;
        boolean z;
        kya kyaVar2;
        int i7;
        int i8;
        kya kyaVar3;
        int i9;
        int i10;
        kya kyaVar4;
        int i11 = v28.X;
        zn9 zn9Var = this.H;
        zn9 zn9Var2 = this.x;
        o0b o0bVar = this.r;
        zn9 zn9Var3 = this.w;
        zn9 zn9Var4 = this.s;
        e eVar = this.k1;
        j0b j0bVar = this.y;
        u0b u0bVar2 = this.n;
        long j = this.c1;
        wza[] wzaVarArr = this.b0;
        p0b[] p0bVarArr = this.i1;
        if (i == i11) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != p0bVarArr[intValue3].p) {
                if (this.j1 == null || !p0bVarArr[intValue3].a.isEmpty() || p0bVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    zn9Var = u0bVar2;
                } else if (intValue3 == 1) {
                    zn9Var = zn9Var4;
                } else if (intValue3 == 2) {
                    zn9Var = zn9Var3;
                } else if (intValue3 == 3) {
                    zn9Var = o0bVar;
                } else if (intValue3 == 4) {
                    zn9Var = zn9Var2;
                } else if (intValue3 != 5) {
                    zn9Var = intValue3 == 15 ? j0bVar : null;
                }
                if (zn9Var != null) {
                    for (int i12 = 0; i12 < wzaVarArr.length; i12++) {
                        wza wzaVar = wzaVarArr[i12];
                        if (wzaVar != null && (kyaVar2 = wzaVar.h) != null && kyaVar2.getAdapter() == zn9Var) {
                            wzaVarArr[i12].h.I0();
                        }
                    }
                    zn9Var.f();
                }
                this.U0 = true;
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[2];
            boolean B = im3.B(j);
            int i13 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                p0bVarArr[intValue3].f[i13] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                zn9Var = u0bVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                zn9Var = zn9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                zn9Var = zn9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                zn9Var = o0bVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                zn9Var = zn9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                zn9Var = j0bVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                zn9Var = null;
            }
            int size2 = p0bVarArr[i7].a.size();
            if (zn9Var != null) {
                i8 = zn9Var.b();
                if (zn9Var instanceof pn9) {
                    ((pn9) zn9Var).L();
                }
            } else {
                i8 = 0;
            }
            p0bVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r11 = 1;
                int size3 = arrayList2.size() - 1;
                while (size3 >= 0) {
                    qh7 qh7Var2 = (qh7) arrayList2.get(size3);
                    if (p0bVarArr[i7].a(qh7Var2, i13, r11, B)) {
                        sparseBooleanArray.put(qh7Var2.i1(), r11);
                        p0b p0bVar = p0bVarArr[i7];
                        int i14 = p0bVar.m - r11;
                        p0bVar.m = i14;
                        if (i14 < 0) {
                            p0bVar.m = 0;
                        }
                    }
                    size3--;
                    r11 = 1;
                }
                p0bVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                p0b p0bVar2 = p0bVarArr[i7];
                if (p0bVar2.l) {
                    p0bVar2.m = 0;
                }
            } else {
                ?? r10 = 0;
                int i15 = 0;
                while (i15 < arrayList2.size()) {
                    qh7 qh7Var3 = (qh7) arrayList2.get(i15);
                    if (p0bVarArr[i7].a(qh7Var3, i13, r10, B)) {
                        sparseBooleanArray.put(qh7Var3.i1(), true);
                        p0b p0bVar3 = p0bVarArr[i7];
                        int i16 = p0bVar3.n - 1;
                        p0bVar3.n = i16;
                        if (i16 < 0) {
                            p0bVar3.n = r10;
                        }
                    }
                    i15++;
                    r10 = 0;
                }
                p0b p0bVar4 = p0bVarArr[i7];
                if (p0bVar4.o && p0bVar4.a.size() > 0) {
                    p0b p0bVar5 = p0bVarArr[i7];
                    p0bVar5.k = ((qh7) p0bVar5.a.get(0)).i1();
                }
                p0bVarArr[i7].i[i13] = ((Boolean) objArr[5]).booleanValue();
                p0b p0bVar6 = p0bVarArr[i7];
                if (p0bVar6.i[i13]) {
                    int size4 = p0bVar6.b[i13].size();
                    if (i13 == 0) {
                        size4 += p0bVarArr[i7].m;
                    }
                    p0bVarArr[i7].f[i13] = size4;
                }
            }
            if (!booleanValue && i13 == 0) {
                p0b p0bVar7 = p0bVarArr[i7];
                if (p0bVar7.i[i13] && this.V0 != 0) {
                    p0bVar7.g = true;
                    eVar.getMediaDataController().R0(this.V0, 50, p0bVarArr[i7].j[1], 0, i7, this.d, 1, eVar.getClassGuid(), p0bVarArr[i7].p, null, null);
                }
            }
            int i17 = i7;
            if (zn9Var != null) {
                kya kyaVar5 = null;
                for (int i18 = 0; i18 < wzaVarArr.length; i18++) {
                    wza wzaVar2 = wzaVarArr[i18];
                    if (wzaVar2 != null && (kyaVar4 = wzaVar2.h) != null && kyaVar4.getAdapter() == zn9Var) {
                        kya kyaVar6 = wzaVarArr[i18].h;
                        kyaVar6.I0();
                        kyaVar5 = kyaVar6;
                    }
                }
                int b = zn9Var.b();
                if (zn9Var != u0bVar2) {
                    try {
                        zn9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (u0bVar2.b() == i8) {
                    cn.Z3(kyaVar5);
                } else {
                    u0bVar2.f();
                }
                if (!p0bVarArr[i17].a.isEmpty() || p0bVarArr[i17].g) {
                    if (kyaVar5 != null && (zn9Var == u0bVar2 || b >= i8)) {
                        j(kyaVar5, i8, sparseBooleanArray);
                    }
                } else if (kyaVar5 != null) {
                    j(kyaVar5, i8, sparseBooleanArray);
                }
                if (kyaVar5 != null && !p0bVarArr[i17].o) {
                    if (size2 == 0) {
                        for (int i19 = 0; i19 < 2; i19++) {
                            if (wzaVarArr[i19].y == 0) {
                                int L = u0bVar2.L(0);
                                w();
                                ((bi6) kyaVar5.getLayoutManager()).g1(L, 0);
                            }
                        }
                    } else {
                        for (int i20 = 0; i20 < wzaVarArr.length; i20++) {
                            if (!wzaVarArr[i20].e() && (kyaVar3 = wzaVarArr[i20].h) != null) {
                                int i21 = 0;
                                int i22 = 0;
                                for (int i23 = 0; i23 < kyaVar3.getChildCount(); i23++) {
                                    View childAt = kyaVar3.getChildAt(i23);
                                    if (childAt instanceof d1b) {
                                        d1b d1bVar = (d1b) childAt;
                                        int messageId = d1bVar.getMessageId();
                                        i22 = d1bVar.getTop();
                                        i21 = messageId;
                                    }
                                    if (childAt instanceof zwa) {
                                        zwa zwaVar = (zwa) childAt;
                                        int i1 = zwaVar.getMessage().i1();
                                        i22 = zwaVar.getTop();
                                        i21 = i1;
                                    }
                                    if (childAt instanceof vwa) {
                                        vwa vwaVar = (vwa) childAt;
                                        i21 = vwaVar.getMessage().i1();
                                        i22 = vwaVar.getTop();
                                    }
                                    if (i21 != 0) {
                                        break;
                                    }
                                }
                                if (i21 != 0) {
                                    int i24 = wzaVarArr[i20].y;
                                    if (m0(i24)) {
                                        x0b B1 = B1(i24);
                                        if (B1 != null && B1.s != null) {
                                            i9 = 0;
                                            while (i9 < B1.s.i.size()) {
                                                if (i21 == ((qh7) B1.s.i.get(i9)).i1()) {
                                                    break;
                                                } else {
                                                    i9++;
                                                }
                                            }
                                        }
                                        i9 = -1;
                                        i10 = i9;
                                    } else if (i24 >= 0 && i24 < p0bVarArr.length) {
                                        i9 = 0;
                                        while (true) {
                                            if (i9 >= p0bVarArr[i24].a.size()) {
                                                i9 = -1;
                                                break;
                                            } else if (i21 == ((qh7) p0bVarArr[i24].a.get(i9)).i1()) {
                                                break;
                                            } else {
                                                i9++;
                                            }
                                        }
                                        i10 = p0bVarArr[i24].m + i9;
                                    }
                                    if (i9 >= 0) {
                                        w();
                                        ((bi6) kyaVar3.getLayoutManager()).g1(i10, (-wzaVarArr[i20].h.getPaddingTop()) + i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            p0b p0bVar8 = p0bVarArr[i17];
            if (p0bVar8.o) {
                if (p0bVar8.a.size() == 0) {
                    N0(i17);
                } else {
                    p0bVarArr[i17].o = false;
                }
            }
            this.U0 = true;
            return;
        }
        u0b u0bVar3 = u0bVar2;
        if (i == v28.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat O0 = im3.y(j) ? eVar.getMessagesController().O0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (fh2.T(O0)) {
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
                        while (i27 < p0bVarArr.length) {
                            ArrayList arrayList4 = arrayList3;
                            if (p0bVarArr[i27].b(((Integer) arrayList3.get(i6)).intValue(), i5) != null) {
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
                        if (u0bVar3 != null) {
                            u0bVar3.f();
                        }
                        if (zn9Var4 != null) {
                            zn9Var4.f();
                        }
                        if (zn9Var3 != null) {
                            zn9Var3.f();
                        }
                        if (o0bVar != null) {
                            o0bVar.X(false);
                        }
                        if (zn9Var2 != null) {
                            zn9Var2.f();
                        }
                        if (j0bVar != null) {
                            j0bVar.f();
                        }
                        if (zn9Var != null) {
                            zn9Var.f();
                        }
                        if (i25 == 0 || i25 == 1 || i25 == 2 || i25 == 4) {
                            M0(true);
                        }
                    }
                    Q(i25);
                    return;
                }
                if (longValue2 != O0.id) {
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
            boolean B2 = im3.B(j);
            int i28 = 0;
            boolean z2 = false;
            while (i28 < arrayList5.size()) {
                qh7 qh7Var4 = (qh7) arrayList5.get(i28);
                if (qh7.r1(qh7Var4.k) == null || qh7Var4.A5()) {
                    arrayList = arrayList5;
                    u0bVar = u0bVar3;
                } else {
                    int i0 = i57.i0(qh7Var4.k);
                    u0bVar = u0bVar3;
                    if (i0 == -1) {
                        return;
                    }
                    p0b p0bVar9 = p0bVarArr[i0];
                    arrayList = arrayList5;
                    if (p0bVar9.l) {
                        if (p0bVar9.a(qh7Var4, qh7.E0(qh7Var4.k) == j ? 0 : 1, true, B2)) {
                            this.O0[i0] = 1;
                            z2 = true;
                        }
                    }
                }
                i28++;
                arrayList5 = arrayList;
                u0bVar3 = u0bVar;
            }
            u0b u0bVar4 = u0bVar3;
            boolean z3 = true;
            if (z2) {
                this.U0 = true;
                int i29 = 0;
                while (i29 < wzaVarArr.length) {
                    int i30 = wzaVarArr[i29].y;
                    zn9 zn9Var5 = i30 == 0 ? u0bVar4 : i30 == z3 ? zn9Var4 : i30 == 2 ? zn9Var3 : i30 == 3 ? o0bVar : i30 == 4 ? zn9Var2 : i30 == 5 ? zn9Var : i30 == 15 ? j0bVar : null;
                    if (zn9Var5 != null) {
                        zn9Var5.b();
                        u0bVar4.f();
                        zn9Var4.f();
                        zn9Var3.f();
                        o0bVar.X(false);
                        zn9Var2.f();
                        j0bVar.f();
                        zn9Var.f();
                    }
                    i29++;
                    z3 = true;
                }
                S1(z3);
                return;
            }
            return;
        }
        if (i == v28.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.V0) {
                int i31 = l.longValue() == j ? 0 : 1;
                for (p0b p0bVar10 : p0bVarArr) {
                    p0bVar10.d(i31, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i32 = v28.j2;
        int i33 = v28.h2;
        int i34 = v28.i2;
        if (i == i32 || i == i34 || i == i33) {
            if (i != i33 && i != i34) {
                if (((qh7) objArr[0]).T == 0) {
                    for (int i35 = 0; i35 < wzaVarArr.length; i35++) {
                        int childCount = wzaVarArr[i35].h.getChildCount();
                        for (int i36 = 0; i36 < childCount; i36++) {
                            View childAt2 = wzaVarArr[i35].h.getChildAt(i36);
                            if (childAt2 instanceof vwa) {
                                vwa vwaVar2 = (vwa) childAt2;
                                if (vwaVar2.getMessage() != null) {
                                    vwaVar2.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i37 = 0; i37 < wzaVarArr.length; i37++) {
                wza wzaVar3 = wzaVarArr[i37];
                if (wzaVar3 != null && (kyaVar = wzaVar3.h) != null) {
                    int childCount2 = kyaVar.getChildCount();
                    for (int i38 = 0; i38 < childCount2; i38++) {
                        View childAt3 = wzaVarArr[i37].h.getChildAt(i38);
                        if (childAt3 instanceof vwa) {
                            vwa vwaVar3 = (vwa) childAt3;
                            if (vwaVar3.getMessage() != null) {
                                vwaVar3.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == v28.G5) {
            nob nobVar = (nob) objArr[0];
            kza kzaVar = this.S;
            if (kzaVar == null || nobVar != kzaVar.s) {
                mza mzaVar = this.T;
                if (mzaVar == null || nobVar != mzaVar.s) {
                    Iterator it = this.b2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        z0b z0bVar = (z0b) it.next();
                        if (z0bVar.c.s == nobVar) {
                            i4 = z0bVar.a;
                            break;
                        }
                    }
                } else {
                    i4 = 9;
                }
            } else {
                i4 = 8;
            }
            wza Q = Q(i4);
            if (Q != null) {
                if (Q.b != (nobVar.g() > 0)) {
                    Q.b = nobVar.g() > 0;
                    H1(Q, true);
                }
            }
            if (Q != null) {
                cn.t2(Q.h);
                if (Q.h.getLayoutManager() instanceof bi6) {
                    un9 un9Var = Q.h;
                    A(Q, un9Var, (bi6) un9Var.getLayoutManager());
                }
            }
            qza qzaVar = this.s1;
            if (qzaVar != null) {
                qzaVar.c0();
                return;
            }
            return;
        }
        if (i == v28.E5) {
            for (wza wzaVar4 : wzaVarArr) {
                if (wzaVar4 != null && wzaVar4.h != null && m0(wzaVar4.y)) {
                    if (!o0() || wzaVar4.h.getAdapter() == null) {
                        for (int i39 = 0; i39 < wzaVar4.h.getChildCount(); i39++) {
                            View childAt4 = wzaVar4.h.getChildAt(i39);
                            if (childAt4 instanceof d1b) {
                                d1b d1bVar2 = (d1b) childAt4;
                                jp jpVar = d1bVar2.T;
                                if (!d1bVar2.h0 || (qh7Var = d1bVar2.n) == null || (storyItem = qh7Var.l) == null || (storyViews = storyItem.views) == null) {
                                    d1bVar2.R = false;
                                    jpVar.t("", false, true);
                                } else {
                                    int i40 = storyViews.views_count;
                                    d1bVar2.R = i40 > 0;
                                    jpVar.t(cn.p0(i40, 0), true, true);
                                }
                            }
                        }
                    } else {
                        cn.t2(wzaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == v28.l3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.J.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i41 = v28.m3;
        l0b l0bVar = this.K;
        if (i == i41) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                l0bVar.F(true);
                S1(true);
                z();
                Y0();
                return;
            }
            return;
        }
        if (i == v28.r) {
            l0bVar.F(true);
            return;
        }
        if (i == v28.M3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == v28.d4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                oza ozaVar = this.Q;
                if (ozaVar != null) {
                    TLRPC.ChatFull chatFull = ozaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i42 = 0; i42 < ozaVar.d.participants.participants.size(); i42++) {
                            ozaVar.d.participants.participants.get(i42).setRank(longValue4, str);
                        }
                    }
                    for (wza wzaVar5 : wzaVarArr) {
                        if (wzaVar5.y == 7) {
                            cn.Z3(wzaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == v28.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i43 = 0; i43 < wzaVarArr.length; i43++) {
                if (wzaVarArr[i43].h.getAdapter() == j0bVar) {
                    kya kyaVar7 = wzaVarArr[i43].h;
                    ArrayList arrayList6 = j0bVar.n;
                    for (int i44 = 0; i44 < arrayList6.size(); i44++) {
                        qh7 qh7Var5 = (qh7) arrayList6.get(i44);
                        if (qh7Var5 != null && qh7Var5.H1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = qh7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                qh7.r6(tL_messageMediaPoll, pollResults);
                                j0bVar.g(i44);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yya yyaVar = this.z0;
        if (yyaVar != null) {
            canvas.save();
            canvas.translate(yyaVar.getX(), yyaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        vya vyaVar = this.I0;
        if (vyaVar != null) {
            int i = vyaVar.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(vyaVar.getX(), vyaVar.getY());
                vyaVar.setDrawOverlay(true);
                vyaVar.draw(canvas);
                vyaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof wza) && this.V1 < this.T1) {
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
        wza[] wzaVarArr = this.b0;
        float top = wzaVarArr[0].getTop();
        gya gyaVar = this.P;
        if (gyaVar != null && ((i = wzaVarArr[0].y) == 8 || z0(i))) {
            top -= gyaVar.getVisualHeight();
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
            k31.u(eVar.getParentActivity(), str);
        }
    }

    public final void f(View view) {
        wza[] wzaVarArr = this.b0;
        addView(view, Math.max(indexOfChild(wzaVarArr[0]), indexOfChild(wzaVarArr[1])) + 1, eff.e(-1, 0, 48));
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
                spannableStringBuilder.append((CharSequence) uo6.M0(2131746266, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new nr2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) uo6.M0(2131744262, null));
            }
        }
        return this.N1;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        qh7 qh7Var;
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
                if (num.intValue() > 0 && (qh7Var = (qh7) sparseArrayArr[i].get(num.intValue())) != null && (message = qh7Var.k) != null && message.noforwards) {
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
        kza kzaVar = this.S;
        if (kzaVar == null || kzaVar.s == null) {
            return;
        }
        e eVar = this.k1;
        if (z && arrayList.size() > eVar.getMessagesController().r4.E2.f()) {
            y50.w(uo6.G(eVar.getMessagesController().r4.E2.f(), "StoriesPinLimit", new Object[0]), b61.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        nob nobVar = kzaVar.s;
        int i = nobVar.c;
        ArrayList arrayList2 = nobVar.g;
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
        boolean z3 = arrayList3.size() > cq7.w1(i).r4.E2.f();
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
                nobVar.d(true);
                TLMethod_stories_togglePinnedToTop tLMethod_stories_togglePinnedToTop = new TLMethod_stories_togglePinnedToTop();
                tLMethod_stories_togglePinnedToTop.id.addAll(arrayList2);
                tLMethod_stories_togglePinnedToTop.peer = cq7.w1(i).n1(nobVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_togglePinnedToTop, new jj2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            y50.w(uo6.G(eVar.getMessagesController().r4.E2.f(), "StoriesPinLimit", new Object[0]), b61.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            b61.b0(eVar).I(R.raw.ic_pin, cn.W2(uo6.G(arrayList.size(), "StoriesPinned", new Object[0])), uo6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            y50.w(uo6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), b61.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public SparseArray<qh7> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        wza wzaVar;
        wza wzaVar2;
        nob nobVar;
        nob nobVar2;
        float f = 1.0f;
        wza[] wzaVarArr = this.b0;
        if (wzaVarArr != null && (wzaVar = wzaVarArr[0]) != null && (wzaVar2 = wzaVarArr[1]) != null && wzaVar.r != null && wzaVar2.r != null) {
            int i = wzaVar.y;
            int i3 = wzaVar2.y;
            boolean z = z0(i) || i == 8;
            boolean z2 = z0(i3) || i3 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - wzaVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - wzaVarArr[1].r.getVisibilityFactor();
                x0b B1 = B1(wzaVarArr[0].y);
                if (i == 8 || (B1 != null && (nobVar2 = B1.s) != null && nobVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                x0b B12 = B1(i3);
                if (i3 != 8 && (B12 == null || (nobVar = B12.s) == null || nobVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return cn.V1(visibilityFactor, f, Math.abs(wzaVarArr[0].getTranslationX() / wzaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[1];
        if (wzaVar != null && wzaVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return wzaVarArr[1].y;
            }
            if (Math.abs(wzaVarArr[1].getTranslationX()) < wzaVarArr[1].getMeasuredWidth() / 2.0f) {
                return wzaVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public un9 getCurrentListView() {
        iza izaVar;
        wza wzaVar = this.b0[0];
        int i = wzaVar.y;
        return i == 13 ? this.N.getCurrentListView() : i == 14 ? this.O.getCurrentListView() : (i != 12 || (izaVar = this.M) == null) ? wzaVar.h : izaVar.a.E0;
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

    public yi9 getSearchOptionsItem() {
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
        gya gyaVar = this.P;
        if (gyaVar != null && currentTabId == 8) {
            int currentAlbumId = gyaVar.getCurrentAlbumId();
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
            wza[] wzaVarArr = this.b0;
            if (i >= wzaVarArr.length) {
                return f;
            }
            wza wzaVar = wzaVarArr[i];
            if (wzaVar != null) {
                f = ((1.0f - Math.abs(wzaVar.getTranslationX() / getWidth())) * wzaVar.y) + f;
            }
            i++;
        }
    }

    public ArrayList<h8c> getThemeDescriptions() {
        ArrayList<h8c> arrayList = new ArrayList<>();
        arrayList.add(new h8c(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.t6));
        int i = d7c.t8;
        arrayList.add(new h8c(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        t7 t7Var = this.l0;
        if (t7Var != null) {
            arrayList.add(new h8c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        }
        t7 t7Var2 = this.k0;
        if (t7Var2 != null) {
            arrayList.add(new h8c(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = d7c.s8;
        ImageView imageView = this.t0;
        arrayList.add(new h8c(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (g8c) null, i3));
        arrayList.add(new h8c(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (g8c) null, d7c.pi));
        yya yyaVar = this.z0;
        arrayList.add(new h8c(yyaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.oi));
        arrayList.add(new h8c(yyaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.ni));
        arrayList.add(new h8c(yyaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.qi));
        vya vyaVar = this.I0;
        if (vyaVar != null) {
            arrayList.add(new h8c(vyaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (g8c) null, d7c.p7));
            arrayList.add(new h8c(vyaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (g8c) null, d7c.o7));
            arrayList.add(new h8c(vyaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (g8c) null, d7c.s7));
            arrayList.add(new h8c(vyaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (g8c) null, d7c.u7));
        }
        final int i4 = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i4 >= wzaVarArr.length) {
                return arrayList;
            }
            g8c g8cVar = new g8c() { // from class: uxa
                @Override // g8c
                public final void b() {
                    wza[] wzaVarArr2 = a1b.this.b0;
                    int i5 = i4;
                    kya kyaVar = wzaVarArr2[i5].h;
                    if (kyaVar != null) {
                        int childCount = kyaVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = wzaVarArr2[i5].h.getChildAt(i6);
                            if (childAt instanceof e1b) {
                                e1b e1bVar = (e1b) childAt;
                                for (int i7 = 0; i7 < 6; i7++) {
                                    e1bVar.a[i7].e.invalidate();
                                }
                            } else if (childAt instanceof ub9) {
                                ((ub9) childAt).x(0);
                            } else if (childAt instanceof vuc) {
                                ((vuc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // g8c
                public final void a(float f) {
                }
            };
            arrayList.add(new h8c(wzaVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m8));
            arrayList.add(new h8c(wzaVarArr[i4].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.c6));
            arrayList.add(new h8c(wzaVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
            int i5 = d7c.b6;
            arrayList.add(new h8c(wzaVarArr[i4].h, 0, new Class[]{zn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (g8c) null, i5));
            arrayList.add(new h8c(wzaVarArr[i4].h, 0, new Class[]{vuc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, g8cVar, d7c.h6));
            arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.I7));
            arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.J7));
            arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.K7));
            arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.L7));
            arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.M7));
            arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.N7));
            arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.O7));
            int i6 = d7c.c7;
            arrayList.add(new h8c(wzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{zwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i6));
            int i7 = d7c.e7;
            arrayList.add(new h8c(wzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{zwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i7));
            arrayList.add(new h8c(wzaVarArr[i4].h, 8, new Class[]{zwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (g8c) null, d7c.ij));
            arrayList.add(new h8c(wzaVarArr[i4].h, 0, new Class[]{zn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (g8c) null, i5));
            arrayList.add(new h8c(wzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{vwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i6));
            arrayList.add(new h8c(wzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{vwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i7));
            arrayList.add(new h8c(wzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{cxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i6));
            arrayList.add(new h8c(wzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{cxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i7));
            arrayList.add(new h8c(wzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{e1b.class}, (Paint) null, (Drawable[]) null, g8cVar, i6));
            arrayList.add(new h8c(wzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{e1b.class}, (Paint) null, (Drawable[]) null, g8cVar, i7));
            arrayList.add(new h8c(wzaVarArr[i4].h, 0, new Class[]{r13.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (g8c) null, d7c.ui));
            arrayList.add(new h8c(wzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{r13.class}, (Paint) null, (Drawable[]) null, g8cVar, i6));
            arrayList.add(new h8c(wzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{r13.class}, (Paint) null, (Drawable[]) null, g8cVar, i7));
            arrayList.add(new h8c(wzaVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (g8c) null, d7c.V6));
            arrayList.add(new h8c(wzaVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A6));
            arrayList.add(new h8c(wzaVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.s6));
            i4++;
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(zza zzaVar, e eVar, long j, int i) {
        byte b = 0;
        String p = j > 0 ? lvc.p(cq7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j))) : fh2.K(cq7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        jz6.w(sb, cq7.w1(eVar.getCurrentAccount()).S2, "/", p, "/a/");
        sb.append(i);
        zzaVar.X1(R.drawable.media_share, new pxa(this, sb.toString(), eVar, b), uo6.M0(2131744241, null), false, true);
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
        wza wzaVar;
        cya cyaVar;
        int closestTab = getClosestTab();
        yya yyaVar = this.z0;
        int i = -1;
        int i3 = yyaVar.S.get(yyaVar.n + (z ? 1 : -1), -1);
        gya gyaVar = this.P;
        if (gyaVar != null) {
            if (z0(closestTab) || closestTab == 8) {
                n4d n4dVar = gyaVar.b;
                i = n4dVar.f0.get(n4dVar.J + (z ? 1 : -1), -1);
            } else if (z0(i3) || i3 == 8) {
                i = gyaVar.getCurrentAlbumId();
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
                wza[] wzaVarArr = this.b0;
                wza wzaVar2 = wzaVarArr[0];
                if (wzaVar2 != null && wzaVar2.y == 13 && (cyaVar = this.N) != null) {
                    st0 st0Var = cyaVar.n;
                    if (!z) {
                    }
                }
                wza wzaVar3 = wzaVarArr[0];
                dya dyaVar = this.O;
                if (wzaVar3 != null && wzaVar3.y == 14 && dyaVar != null) {
                    st0 st0Var2 = dyaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (wzaVar = wzaVarArr[0]) == null || wzaVar.y != 13) && ((dyaVar == null || !dyaVar.h()) && (gyaVar == null || !gyaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    yyaVar.setEnabled(false);
                    wza wzaVar4 = wzaVarArr[1];
                    wzaVar4.y = i3;
                    wzaVar4.setVisibility(0);
                    this.a1 = z;
                    D1(true);
                    if (z) {
                        wzaVarArr[1].setTranslationX(wzaVarArr[0].getMeasuredWidth());
                    } else {
                        wzaVarArr[1].setTranslationX(-wzaVarArr[0].getMeasuredWidth());
                    }
                    Z0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void i(zza zzaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = zzaVar.X1(R.drawable.msg_zoomin, new Runnable(this) { // from class: oxa
            public final /* synthetic */ a1b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                a1b a1bVar = this.b;
                switch (b2) {
                    case 0:
                        a1bVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        a1bVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, uo6.M0(2131748289, null), false, false);
        final byte b2 = 1;
        viewArr[1] = zzaVar.X1(R.drawable.msg_zoomout, new Runnable(this) { // from class: oxa
            public final /* synthetic */ a1b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                a1b a1bVar = this.b;
                switch (b22) {
                    case 0:
                        a1bVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        a1bVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, uo6.M0(2131748288, null), false, false);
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
        dya dyaVar = this.O;
        if (dyaVar != null && dyaVar.h()) {
            return dyaVar.g();
        }
        gya gyaVar = this.P;
        if (gyaVar == null || !gyaVar.f) {
            return false;
        }
        if (gyaVar.a()) {
            return true;
        }
        x0b reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.y1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void j(kya kyaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = kyaVar.getChildCount();
        View view = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = kyaVar.getChildAt(i3);
            if (childAt instanceof nt4) {
                view = childAt;
            }
        }
        if (view != null) {
            kyaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new cza(this, kyaVar, sparseBooleanArray, (nt4) view, i));
    }

    public final void j0() {
        cn.r(this.D0);
        do1 do1Var = this.B0;
        if (do1Var.getTag() == null) {
            return;
        }
        do1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(do1Var, (Property<do1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(do1Var, (Property<do1, Float>) View.TRANSLATION_Y, (-cn.M(48.0f)) + this.F0));
        this.C0.setInterpolator(k93.g);
        this.C0.addListener(new aza(this, (byte) 0));
        this.C0.start();
    }

    public final void j1(zn9 zn9Var) {
        if (zn9Var instanceof u0b) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (zn9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        j0b j0bVar = this.y;
        if (zn9Var == j0bVar) {
            j0bVar.r = null;
        }
    }

    @Override // wl3
    public final void k(am3 am3Var) {
        e eVar = this.k1;
        if (eVar == null || !eVar.getMessagesController().S1().J(am3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        nvb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = am3Var.getDialogId();
        cpb a = cpb.a((un9) am3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) ? cn.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    @Override // wl3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof yq5);
    }

    public final void l1(int i) {
        yya yyaVar;
        if (this.C1 || (yyaVar = this.z0) == null) {
            return;
        }
        this.R0 = true;
        yyaVar.h(null, i, yyaVar.T.get(i));
    }

    public final void m(boolean z) {
        yi9 yi9Var = this.j0;
        if (yi9Var == null || this.M1 == z) {
            return;
        }
        this.M1 = z;
        if (z || yi9Var.getAnimatedDrawable().e0 >= 20) {
            yi9Var.getAnimatedDrawable().L(this.M1 ? 50 : 100);
        } else {
            yi9Var.getAnimatedDrawable().L(0);
        }
        yi9Var.getAnimatedDrawable().start();
    }

    public final void m1(float f, int i) {
        yya yyaVar = this.z0;
        if (yyaVar != null) {
            yyaVar.j(f, z0(i) ? 8 : i);
        }
        gya gyaVar = this.P;
        if (gyaVar != null) {
            n4d n4dVar = gyaVar.b;
            if (z0(i)) {
                n4dVar.h(f, y1(i));
            } else if (i == 8) {
                n4dVar.h(f, 0);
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
            wza[] wzaVarArr = this.b0;
            if (i >= wzaVarArr.length) {
                if (this.d == 0) {
                    oza ozaVar = this.Q;
                    ozaVar.d = chatFull;
                    ozaVar.e = arrayList;
                }
                S1(true);
                for (int i3 = 0; i3 < wzaVarArr.length; i3++) {
                    wza wzaVar = wzaVarArr[i3];
                    if (wzaVar.y == 7 && wzaVar.h.getAdapter() != null) {
                        cn.t2(wzaVarArr[i3].h);
                    }
                }
                return;
            }
            wza wzaVar2 = wzaVarArr[i];
            if (wzaVar2.y == 7 && wzaVar2.h.getAdapter() != null && wzaVarArr[i].h.getAdapter().b() != 0 && this.k1.getMessagesController().S1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean o0() {
        TLRPC.User b2;
        long j = this.c1;
        return j > 0 && (b2 = cq7.w1(this.k1.getCurrentAccount()).b2(Long.valueOf(j))) != null && b2.bot;
    }

    public final void o1(int i, int i3, int i4, int i5) {
        byte b = 1;
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        n();
        dya dyaVar = this.O;
        if (dyaVar != null) {
            if (dyaVar.Q != i3 || dyaVar.R != i4) {
                dyaVar.Q = i3;
                dyaVar.R = i4;
                dyaVar.setClipChildren(i3 == 0 && i4 == 0);
                dyaVar.h.setClipChildren(i3 == 0 && i4 == 0);
                dyaVar.q();
            }
            J1();
        }
        for (wza wzaVar : this.b0) {
            if (wzaVar != null) {
                wzaVar.setClipChildren(false);
                M1(wzaVar);
                setPageOverscan(wzaVar.h);
                int paddingTop = wzaVar.h.getPaddingTop();
                kya kyaVar = wzaVar.h;
                int paddingLeft = kyaVar.getPaddingLeft();
                kya kyaVar2 = wzaVar.h;
                int U = U(wzaVar.y);
                kyaVar2.k3 = U;
                int paddingRight = wzaVar.h.getPaddingRight();
                kya kyaVar3 = wzaVar.h;
                int T = T(y0());
                kyaVar3.l3 = T;
                kyaVar.setPadding(paddingLeft, U, paddingRight, T);
                int paddingTop2 = paddingTop - wzaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    cn.K(wzaVar.h, new jxa(wzaVar, paddingTop2, b));
                }
                wzaVar.r.setPadding(0, i, 0, i5);
                iza izaVar = this.M;
                if (izaVar != null && izaVar.getParent() == wzaVar) {
                    q1(cn.M(56.0f) + i, izaVar);
                }
                cya cyaVar = this.N;
                if (cyaVar != null && cyaVar.getParent() == wzaVar) {
                    q1(i, cyaVar);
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
            wza[] wzaVarArr = this.b0;
            if (i >= wzaVarArr.length) {
                return;
            }
            kya kyaVar = wzaVarArr[i].h;
            if (kyaVar != null) {
                kyaVar.getViewTreeObserver().addOnPreDrawListener(new dza(this, i, b));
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
        a1b a1bVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        qza qzaVar = this.s1;
        int i6 = 0;
        int height = qzaVar.d() != null ? qzaVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i3);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt == null || childAt.getVisibility() == 8) {
                a1bVar = this;
                i4 = i;
            } else if (childAt instanceof wza) {
                a1bVar = this;
                i4 = i;
                a1bVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                kya kyaVar = ((wza) childAt).h;
                kyaVar.setPadding(kyaVar.getPaddingLeft(), kyaVar.i3, kyaVar.getPaddingRight(), kyaVar.j3);
            } else {
                a1bVar = this;
                i4 = i;
                i5 = i3;
                a1bVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                i6++;
                this = a1bVar;
                i = i4;
                i3 = i5;
            }
            i5 = i3;
            i6++;
            this = a1bVar;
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
                    ss5 ss5Var = this.t1;
                    if (ss5Var != null) {
                        ss5Var.f(true);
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
                    wza[] wzaVarArr = this.b0;
                    if (z && (!this.a1 ? x < 0 : x > 0)) {
                        if (!h1(motionEvent, x < 0)) {
                            this.n1 = true;
                            this.m1 = false;
                            wzaVarArr[0].setTranslationX(0.0f);
                            wzaVarArr[1].setTranslationX(this.a1 ? wzaVarArr[0].getMeasuredWidth() : -wzaVarArr[0].getMeasuredWidth());
                            m1(0.0f, wzaVarArr[1].y);
                            Z0(getTabProgress());
                        }
                    }
                    if (this.n1 && !this.m1) {
                        if (Math.abs(x) >= cn.d1(true, 0.3f) && Math.abs(x) > abs) {
                            h1(motionEvent, x < 0);
                        }
                    } else if (this.m1) {
                        wzaVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            wzaVarArr[1].setTranslationX(wzaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            wzaVarArr[1].setTranslationX(x - wzaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / wzaVarArr[0].getMeasuredWidth();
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
                        m1(abs2, wzaVarArr[1].y);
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
            TLRPC.User b2 = cq7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j));
            return b2 != null && b2.bot && b2.bot_can_edit;
        }
        if (y0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().S1().g(j);
    }

    public final boolean p0() {
        e eVar;
        if (this.W0 == null || (eVar = this.k1) == null) {
            return false;
        }
        return fh2.V(eVar.getMessagesController().O0(Long.valueOf(this.W0.id)));
    }

    public final void p1(int i, boolean z) {
        this.r0.a(i, z);
        v3b v3bVar = this.f;
        if (v3bVar != null) {
            v3bVar.Z(i, z);
        }
    }

    public boolean q() {
        return !(this instanceof yq5);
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
            v3b v3bVar = this.f;
            if (v3bVar != null) {
                if (z) {
                    R1();
                    v3bVar.g0();
                } else {
                    v3bVar.M();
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
            this.E1.addListener(new kta(b, this, z));
            this.E1.start();
            if (z) {
                R1();
            }
        }
    }

    public final boolean s() {
        wza wzaVar;
        wza[] wzaVarArr = this.b0;
        if (wzaVarArr != null && (wzaVar = wzaVarArr[0]) != null) {
            boolean m0 = m0(wzaVar.y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean s0() {
        wza[] wzaVarArr = this.b0;
        if (wzaVarArr == null) {
            return false;
        }
        for (wza wzaVar : wzaVarArr) {
            if (wzaVar != null && wzaVar.e()) {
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
                    p0b[] p0bVarArr = this.i1;
                    if (i >= p0bVarArr.length) {
                        break;
                    }
                    if (p0bVarArr[i].b[1].size() == 0) {
                        p0b p0bVar = p0bVarArr[i];
                        p0bVar.j[1] = this.W0.migrated_from_max_id;
                        p0bVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.W0;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        yya yyaVar = this.z0;
        if (yyaVar != null) {
            yyaVar.setInitialTabId(n0() ? 9 : 8);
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

    public void setForwardRestrictedHint(ss5 ss5Var) {
        this.t1 = ss5Var;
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
                yya yyaVar = this.z0;
                int currentTabId = yyaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && p0() && currentTabId != yyaVar.getFirstTabId()) {
                    int firstTabId = yyaVar.getFirstTabId();
                    yyaVar.setInitialTabId(firstTabId);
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
            wza[] wzaVarArr = this.b0;
            if (i6 >= wzaVarArr.length) {
                break;
            }
            wzaVarArr[i6].setTranslationY(this.B1);
            i6++;
        }
        hq3 hq3Var = this.G0;
        if (hq3Var == null) {
            vya vyaVar = this.I0;
            if (vyaVar != null) {
                vyaVar.setTranslationY(cn.M(48.0f) + i3);
            }
        } else if (hq3Var != null) {
            hq3Var.setTranslationY(this.B1);
        }
        this.F0 = i3;
        do1 do1Var = this.B0;
        do1Var.setTranslationY((do1Var.getTag() == null ? -cn.M(48.0f) : 0) + this.F0);
    }

    public void setPagesGlassEngine(ia5 ia5Var) {
        this.W1 = ia5Var;
        dya dyaVar = this.O;
        if (dyaVar != null) {
            dyaVar.setGlassEngine(ia5Var);
        }
        for (wza wzaVar : this.b0) {
            if (wzaVar != null) {
                wzaVar.h.setCaptureSectionsDecoratorAllowed(true);
                ia5Var.b(wzaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            wza[] wzaVarArr = this.b0;
            if (wzaVarArr != null) {
                for (wza wzaVar : wzaVarArr) {
                    if (wzaVar != null) {
                        kya kyaVar = wzaVar.h;
                        int paddingLeft = kyaVar.getPaddingLeft();
                        kya kyaVar2 = wzaVar.h;
                        int i3 = kyaVar2.i3;
                        int paddingRight = kyaVar2.getPaddingRight();
                        kya kyaVar3 = wzaVar.h;
                        int T = T(y0());
                        kyaVar3.l3 = T;
                        kyaVar.setPadding(paddingLeft, i3, paddingRight, T);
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
            wza[] wzaVarArr = this.b0;
            if (i >= wzaVarArr.length) {
                return;
            }
            H1(wzaVarArr[i], true);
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
            wza[] wzaVarArr = this.b0;
            if (i3 >= wzaVarArr.length) {
                break;
            }
            uya uyaVar = wzaVarArr[i3].r;
            int measuredHeight = getMeasuredHeight();
            wza wzaVar = wzaVarArr[i3];
            uya uyaVar2 = wzaVar.r;
            int i4 = wzaVar.y;
            boolean z = i4 == 8 || z0(i4);
            int M2 = cn.M(12.0f) + cn.M(48.0f) + this.S1 + (z ? cn.M(42.0f) : 0);
            if (uyaVar2.a.getMeasuredHeight() > 0) {
                M = uyaVar2.a.getMeasuredHeight();
            } else {
                M = cn.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, cn.M(30.0f) + (((M2 << 1) + M) - (uyaVar2.getPaddingTop() - uyaVar2.getPaddingBottom()))))) / 2.0f;
            uyaVar.setTranslationY(f);
            wzaVarArr[i3].n.setTranslationY(-f);
            i3++;
        }
        cya cyaVar = this.N;
        if (cyaVar != null) {
            cyaVar.setVisibleHeight(i);
        }
        dya dyaVar = this.O;
        if (dyaVar != null) {
            dyaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        wza wzaVar;
        wza[] wzaVarArr = this.b0;
        if (wzaVarArr != null && (wzaVar = wzaVarArr[0]) != null && (!this.d1 || !m0(wzaVar.y))) {
            boolean m0 = m0(wzaVarArr[0].y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[0];
        return (wzaVar == null || wzaVar.h.getFastScroll() == null || !wzaVarArr[0].h.getFastScroll().n) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t1(int i, boolean z) {
        int i3;
        wza Q;
        a0b a0bVar;
        if (z && getY() != 0.0f && this.c) {
            return;
        }
        if (z && m0(i) && X(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.c1);
        bundle.putLong("topic_id", this.d);
        p0b[] p0bVarArr = this.i1;
        if (z && (Q = Q(0)) != null) {
            ArrayList arrayList = p0bVarArr[0].e;
            int K0 = Q.s.K0();
            if (K0 >= 0) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        a0bVar = null;
                        break;
                    } else {
                        if (K0 <= ((a0b) arrayList.get(i4)).b) {
                            a0bVar = (a0b) arrayList.get(i4);
                            break;
                        }
                        i4++;
                    }
                }
                if (a0bVar == null) {
                    a0bVar = (a0b) y50.g(1, arrayList);
                }
                if (a0bVar != null) {
                    i3 = a0bVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    mb1 mb1Var = new mb1(p0bVarArr[0].q, i3, bundle);
                    mb1Var.Q = new r29((Object) this, (byte) 13);
                    this.k1.presentFragment(mb1Var);
                }
            }
        }
        i3 = 0;
        if (i != 9) {
        }
        mb1 mb1Var2 = new mb1(p0bVarArr[0].q, i3, bundle);
        mb1Var2.Q = new r29((Object) this, (byte) 13);
        this.k1.presentFragment(mb1Var2);
    }

    public final boolean u0() {
        dya dyaVar = this.O;
        if (dyaVar != null && dyaVar.h()) {
            return true;
        }
        gya gyaVar = this.P;
        return gyaVar != null && gyaVar.f;
    }

    public final void u1(int i) {
        int y1 = y1(getClosestTab());
        gya gyaVar = this.P;
        if (y1 != i) {
            if (gyaVar != null) {
                gyaVar.b.f(i, gyaVar.d.i(i));
                return;
            }
            return;
        }
        gyaVar.setReorderingAlbums(true);
        z0b z1 = z1(i);
        y0b y0bVar = z1.c;
        wza Q = Q(z1.a);
        if (Q == null) {
            return;
        }
        kya kyaVar = Q.h;
        for (int i3 = 0; i3 < kyaVar.getChildCount(); i3++) {
            View childAt = kyaVar.getChildAt(i3);
            if (childAt instanceof d1b) {
                ((d1b) childAt).l(true, true);
            }
        }
        if (y0bVar != null) {
            if (!y0bVar.y) {
                y0bVar.y = true;
            }
            this.y1 = y0bVar.P();
        }
        L1(true);
    }

    @Override // w6c
    public final void updateColors() {
        try {
            this.v1.a(d0(d7c.X5));
            ag0 ag0Var = this.u0;
            if (ag0Var != null) {
                ag0Var.a(d0(d7c.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(d0(d7c.s8));
            }
            F1();
            invalidate();
            for (wza wzaVar : this.b0) {
                if (wzaVar != null && wzaVar.P) {
                    wzaVar.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final boolean v0(int i) {
        return i == 7 ? this.s1.e0() : (w0() || i == 0 || m0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    public final void v1() {
        int i = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i >= wzaVarArr.length) {
                return;
            }
            int childCount = wzaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = wzaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof r13) {
                    ImageReceiver photoImage = ((r13) childAt).getPhotoImage();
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
        ci5 ci5Var;
        View[] viewPages;
        cya cyaVar = this.N;
        if (cyaVar != null && (viewPages = cyaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof cu0) {
                    ((cu0) view).h.c();
                }
            }
        }
        wza[] wzaVarArr = this.b0;
        if (wzaVarArr != null) {
            for (wza wzaVar : wzaVarArr) {
                if (wzaVar != null && (ci5Var = wzaVar.O) != null) {
                    ci5Var.c();
                }
            }
        }
    }

    public boolean w0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void w1(boolean z) {
        z0b z1 = z1(y1(getClosestTab()));
        y0b y0bVar = z1.c;
        if (y0bVar != null && y0bVar.s != null) {
            ArrayList P = y0bVar.P();
            ArrayList arrayList = this.y1;
            boolean z2 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.y1 == null || z2) {
                    y0bVar.s.C(P, true);
                }
            } else if (z2) {
                y0bVar.s.C(this.y1, false);
                y0bVar.f();
            }
        }
        this.y1 = null;
        gya gyaVar = this.P;
        if (z) {
            gyaVar.setReorderingAlbums(false);
        } else {
            gyaVar.d(false, false);
        }
        wza Q = Q(z1.a);
        if (Q != null) {
            kya kyaVar = Q.h;
            for (int i = 0; i < kyaVar.getChildCount(); i++) {
                View childAt = kyaVar.getChildAt(i);
                if (childAt instanceof d1b) {
                    ((d1b) childAt).l(false, true);
                }
            }
        }
        if (y0bVar == null || !y0bVar.y) {
            return;
        }
        y0bVar.y = false;
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        cya cyaVar;
        iza izaVar;
        dya dyaVar;
        wza[] wzaVarArr = this.b0;
        int length = wzaVarArr.length;
        for (int i = 0; i < length; i++) {
            wza wzaVar = wzaVarArr[i];
            if (wzaVar != null && wzaVar.getVisibility() == 0) {
                if (wzaVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (r4d.c(wzaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        wzaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (wzaVar.y == 14 && (dyaVar = this.O) != null && dyaVar.getParent() == wzaVar) {
                    for (View view : dyaVar.h.getViewPages()) {
                        if ((view instanceof pa9) && view.getVisibility() == 0) {
                            za zaVar = ((pa9) view).f;
                            un0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    un9 currentListView = (wzaVar.y == 12 && (izaVar = this.M) != null && izaVar.getParent() == wzaVar) ? izaVar.a.E0 : (wzaVar.y == 13 && (cyaVar = this.N) != null && cyaVar.getParent() == wzaVar) ? cyaVar.getCurrentListView() : wzaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        un0.a(currentListView, canvas, rectF, currentListView, viewGroup);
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
                wza[] wzaVarArr = this.b0;
                float x = wzaVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                this.b1 = Math.abs(x) < ((float) wzaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new nfa(this, (byte) 11));
                boolean z = this.b1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(wzaVarArr[0], (Property<wza, Float>) property, 0.0f), ObjectAnimator.ofFloat(wzaVarArr[1], (Property<wza, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(wzaVarArr[0], (Property<wza, Float>) property, 0.0f), ObjectAnimator.ofFloat(wzaVarArr[1], (Property<wza, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = wzaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(wzaVarArr[0], (Property<wza, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(wzaVarArr[1], (Property<wza, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(wzaVarArr[0], (Property<wza, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(wzaVarArr[1], (Property<wza, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.Y0.setInterpolator(j2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (cn.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.Y0.setDuration(Math.max(v28.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.Y0.addListener(new aza(this, b));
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
        a1b a1bVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        wza Q = Q(0);
        if (Q != null && Q.getMeasuredHeight() > 0 && Q.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(Q.getMeasuredWidth(), Q.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                rk4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.x1 = true;
                Q.h.draw(new Canvas(bitmap2));
                View view = new View(Q.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                Q.addView(view);
                a1bVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new d42(a1bVar, view, Q, bitmap2, (byte) 5)).start();
                Q.h.setAlpha(0.0f);
                Q.h.animate().alpha(1.0f).setUpdateListener(new nfa(Q, (byte) 12)).setDuration(200L).start();
                s0b s0bVar = a1bVar.j1;
                int[] iArr = s0bVar.c;
                arrayList = s0bVar.n[0].a;
                p0b[] p0bVarArr = a1bVar.i1;
                p0b p0bVar = p0bVarArr[0];
                int[] iArr2 = p0bVar.f;
                iArr2[1] = 0;
                b = p0bVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                p0bVar.h = false;
                long j = a1bVar.c1;
                a1bVar.B0(0, !im3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                a1bVar.M0(false);
                a1bVar.s1.c0();
                boolean B = im3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    qh7 qh7Var = (qh7) arrayList.get(i);
                    p0b p0bVar2 = p0bVarArr[0];
                    byte b2 = p0bVar2.q;
                    if (b2 == 0) {
                        p0bVar2.a(qh7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (qh7.d4(qh7Var.k)) {
                            p0bVarArr[0].a(qh7Var, 0, false, B);
                        }
                    } else if (!qh7.d4(qh7Var.k)) {
                        p0bVarArr[0].a(qh7Var, 0, false, B);
                    }
                }
            }
        }
        a1bVar = this;
        s0b s0bVar2 = a1bVar.j1;
        int[] iArr3 = s0bVar2.c;
        arrayList = s0bVar2.n[0].a;
        p0b[] p0bVarArr2 = a1bVar.i1;
        p0b p0bVar3 = p0bVarArr2[0];
        int[] iArr22 = p0bVar3.f;
        iArr22[1] = 0;
        b = p0bVar3.q;
        if (b != 0) {
        }
        p0bVar3.h = false;
        long j3 = a1bVar.c1;
        a1bVar.B0(0, !im3.B(j3) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        a1bVar.M0(false);
        a1bVar.s1.c0();
        boolean B2 = im3.B(j3);
        while (i < arrayList.size()) {
        }
    }

    public boolean y0() {
        return false;
    }

    public final int y1(int i) {
        z0b A1 = A1(i);
        if (A1 == null) {
            return -1;
        }
        return A1.b;
    }

    public final void z() {
        yya yyaVar = this.z0;
        if (yyaVar.e(yyaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = yyaVar.getFirstTabId();
        yyaVar.setInitialTabId(firstTabId);
        this.b0[0].y = firstTabId;
        D1(false);
        int[] iArr = this.j1.a;
        this.Q0 = (iArr[0] < 0 || iArr[1] < 0) ? yyaVar.getCurrentTabId() : -1;
    }

    public final z0b z1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        z0b z0bVar = (z0b) hashMap.get(valueOf);
        if (z0bVar != null) {
            return z0bVar;
        }
        z0b z0bVar2 = new z0b(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), z0bVar2);
        this.c2.put(Integer.valueOf(z0bVar2.a), Integer.valueOf(i));
        return z0bVar2;
    }

    public void Q0() {
    }

    public void W0() {
    }

    @Override // wl3
    public final void r() {
    }

    public void P0(SparseArray sparseArray) {
    }

    public void X0(boolean z) {
    }

    public int i1(int i) {
        return i;
    }

    @Override // wl3
    public final void o(am3 am3Var) {
    }

    @Override // wl3
    public final void u(am3 am3Var) {
    }

    @Override // wl3
    public final void v(am3 am3Var) {
    }
}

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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class m0b extends FrameLayout implements c6c, r18, uk3, vm9 {
    public static final int[] h2 = {0, 1, 2, 4};
    public static final il3 i2 = new il3((byte) 3);
    public static final int[] j2 = {2, 3, 4, 5, 6, 9};
    public static final int k2 = cm.M(7.0f);
    public static final int l2 = cm.M(7.0f) + cm.M(14.0f);
    public final fya A0;
    public boolean A1;
    public final hn1 B0;
    public int B1;
    public AnimatorSet C0;
    public AnimatorSet C1;
    public final pwa D0;
    public final SparseArray D1;
    public final ArrayList E0;
    public long E1;
    public float F0;
    public boolean F1;
    public final ep3 G0;
    public int G1;
    public final bza H;
    public final FrameLayout H0;
    public final oya H1;
    public final zya I;
    public final eya I0;
    public onb I1;
    public final xya J;
    public final int J0;
    public float J1;
    public final xza K;
    public final Paint K0;
    public boolean K1;
    public final yza L;
    public boolean L0;
    public SpannableStringBuilder L1;
    public final rya M;
    public boolean M0;
    public int M1;
    public final lxa N;
    public vk9 N0;
    public lza N1;
    public final mxa O;
    public final int[] O0;
    public jn0 O1;
    public final pxa P;
    public int P0;
    public m69 P1;
    public final yya Q;
    public final SparseArray[] Q0;
    public boolean Q1;
    public final e66 R;
    public int R0;
    public int R1;
    public final tya S;
    public boolean S0;
    public int S1;
    public final vya T;
    public long T0;
    public int T1;
    public final iza U;
    public TLRPC.ChatFull U0;
    public int U1;
    public final iza V;
    public TLRPC.UserFull V0;
    public b95 V1;
    public final iza W;
    public AnimatorSet W0;
    public float W1;
    public boolean X0;
    public final RectF X1;
    public boolean Y0;
    public Runnable Y1;
    public boolean Z0;
    public int Z1;
    public boolean a;
    public final fza a0;
    public final long a1;
    public final HashMap a2;
    public final js4 b;
    public final hza[] b0;
    public boolean b1;
    public final HashMap b2;
    public final boolean c;
    public final t7 c0;
    public boolean c1;
    public int c2;
    public final long d;
    public final t7 d0;
    public final int[] d1;
    public int d2;
    public final a e;
    public final t7 e0;
    public final wxa e1;
    public boolean e2;
    public final z2b f;
    public float f0;
    public float f1;
    public int f2;
    public float g0;
    public final b0b[] g1;
    public int g2;
    public final g3b h;
    public final TextView h0;
    public final e0b h1;
    public final ImageView i0;
    public final e i1;
    public final ei9 j0;
    public int j1;
    public final t7 k0;
    public boolean k1;
    public final t7 l0;
    public boolean l1;
    public final t7 m0;
    public int m1;
    public final g0b n;
    public final t7 n0;
    public int n1;
    public byte o0;
    public VelocityTracker o1;
    public final Drawable p0;
    public boolean p1;
    public boolean q0;
    public final aza q1;
    public final a0b r;
    public final NumberTextView r0;
    public pr5 r1;
    public final zza s;
    public final LinearLayout s0;
    public final f6c s1;
    public final ImageView t0;
    public final y95 t1;
    public final af0 u0;
    public final zpa u1;
    public final ArrayList v0;
    public boolean v1;
    public final zza w;
    public final ArrayList w0;
    public ArrayList w1;
    public final zza x;
    public final ArrayList x0;
    public e59 x1;
    public final vza y;
    public final ArrayList y0;
    public final c3b y1;
    public final hya z0;
    public int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0899  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0a56  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0a92  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0a9b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0b83 A[EDGE_INSN: B:193:0x0b83->B:194:0x0b83 BREAK  A[LOOP:3: B:161:0x0894->B:190:0x0a9b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0b87  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0bf2  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0c15  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0da7  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0d97  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0298 A[EDGE_INSN: B:48:0x0298->B:49:0x0298 BREAK  A[LOOP:0: B:30:0x023f->B:43:0x0295], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03c8 A[LOOP:2: B:81:0x03c6->B:82:0x03c8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03ea  */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m0b(Context context, long j, e0b e0bVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i3, int i4, e eVar, aza azaVar, int i5, f6c f6cVar, jn0 jn0Var) {
        super(context);
        int i6;
        TLRPC.ProfileTab profileTab;
        long j3;
        int i7;
        b0b[] b0bVarArr;
        int i8;
        fya fyaVar;
        int i9;
        int i10;
        xza xzaVar;
        float f;
        float f2;
        f6c f6cVar2;
        g3b g3bVar;
        t7 t7Var;
        jn0 jn0Var2;
        boolean n0;
        z2b z2bVar;
        f6c f6cVar3;
        int i11;
        int i12;
        int i13;
        hza[] hzaVarArr;
        View view;
        ?? r9;
        m0b m0bVar;
        pxa pxaVar;
        boolean z;
        int i14;
        rxa rxaVar;
        int i15;
        la6 la6Var;
        hza hzaVar;
        rxa rxaVar2;
        t7 a;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        TL_bots.BotInfo botInfo;
        m0b m0bVar2 = this;
        Context context2 = context;
        TLRPC.ChatFull chatFull2 = chatFull;
        m0bVar2.b0 = new hza[2];
        m0bVar2.v0 = new ArrayList(10);
        m0bVar2.w0 = new ArrayList(10);
        m0bVar2.x0 = new ArrayList(10);
        m0bVar2.y0 = new ArrayList(10);
        m0bVar2.D0 = new pwa(m0bVar2, (byte) 0);
        m0bVar2.E0 = new ArrayList();
        m0bVar2.K0 = new Paint();
        m0bVar2.Q0 = new SparseArray[]{new SparseArray(), new SparseArray()};
        m0bVar2.b1 = false;
        m0bVar2.c1 = false;
        m0bVar2.d1 = new int[]{3, 3};
        m0bVar2.e1 = new wxa(m0bVar2);
        m0bVar2.f1 = -5.0f;
        m0bVar2.g1 = new b0b[9];
        m0bVar2.D1 = new SparseArray();
        m0bVar2.G1 = -1;
        m0bVar2.H1 = new oya(m0bVar2);
        m0bVar2.J1 = 0.0f;
        m0bVar2.U1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        m0bVar2.X1 = new RectF();
        m0bVar2.Z1 = -1;
        m0bVar2.a2 = new HashMap();
        m0bVar2.b2 = new HashMap();
        m0bVar2.e2 = true;
        y95 y95Var = new y95();
        m0bVar2.t1 = y95Var;
        y95Var.a(m0bVar2.c0(j6c.X5));
        jn0 jn0Var3 = jn0Var == null ? new jn0(y95Var, y95Var, y95Var) : jn0Var;
        m0bVar2.c = i5;
        m0bVar2.s1 = f6cVar;
        js4 js4Var = new js4(context2, f6cVar);
        m0bVar2.b = js4Var;
        js4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        m0bVar2.h1 = e0bVar;
        m0bVar2.q1 = azaVar;
        int[] iArr = e0bVar.c;
        long j4 = e0bVar.s;
        m0bVar2.d = j4;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j4 == 0 ? i : 0, iArr[7], iArr[8]};
        m0bVar2.O0 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            if (chatFull2 == null) {
                i6 = 5;
                profileTab = null;
                if (i3 != 14 || i3 == 10 || i3 == 11 || i3 == 6) {
                    m0bVar2.P0 = i3;
                } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    m0bVar2.P0 = 13;
                } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                    m0bVar2.P0 = 8;
                } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || m0bVar2.x0()))) {
                    m0bVar2.P0 = 8;
                } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
                    if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                        int i21 = iArr2[1];
                        i16 = -1;
                        if (i21 == -1 || i21 > 0) {
                            m0bVar2.P0 = 1;
                        }
                    } else {
                        i16 = -1;
                    }
                    if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i20 = iArr2[i6]) == i16 || i20 > 0)) {
                        m0bVar2.P0 = i6;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i19 = iArr2[3]) == i16 || i19 > 0)) {
                        m0bVar2.P0 = 3;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i18 = iArr2[4]) == i16 || i18 > 0)) {
                        m0bVar2.P0 = 4;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i17 = iArr2[2]) == i16 || i17 > 0)) {
                        m0bVar2.P0 = 2;
                    } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || m0bVar2.x0())) {
                        m0bVar2.P0 = m0bVar2.getInitialTab();
                    } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                        int i22 = -1;
                        if (i3 == -1 || j4 != 0) {
                            int i23 = 0;
                            while (true) {
                                int[] iArr3 = m0bVar2.O0;
                                if (i23 >= iArr3.length) {
                                    break;
                                }
                                int i24 = iArr3[i23];
                                if (i24 == i22 || i24 > 0) {
                                    break;
                                }
                                i23++;
                                i22 = -1;
                            }
                            m0bVar2.P0 = i23;
                        } else {
                            m0bVar2.P0 = i3;
                        }
                    } else {
                        m0bVar2.P0 = 14;
                    }
                } else {
                    m0bVar2.P0 = 14;
                }
                m0bVar2.Y0(i3);
                m0bVar2.U0 = chatFull2;
                m0bVar2.V0 = userFull;
                if (chatFull2 != null) {
                    m0bVar2.T0 = -chatFull2.migrated_from_chat_id;
                }
                j3 = j;
                m0bVar2.a1 = j3;
                i7 = 0;
                while (true) {
                    b0bVarArr = m0bVar2.g1;
                    if (i7 < b0bVarArr.length) {
                        break;
                    }
                    b0bVarArr[i7] = new b0b();
                    m0bVar2.g1[i7].j[0] = gl3.B(m0bVar2.a1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
                    m0bVar2.g1[i7].j[1] = Integer.MAX_VALUE;
                    m0bVar2.K(i7);
                    if (m0bVar2.T0 != 0 && m0bVar2.U0 != null && m0bVar2.g1[i7].b[1].size() == 0) {
                        b0b b0bVar = m0bVar2.g1[i7];
                        b0bVar.j[1] = m0bVar2.U0.migrated_from_max_id;
                        b0bVar.i[1] = false;
                    }
                    i7++;
                }
                m0bVar2.i1 = eVar;
                m0bVar2.e = eVar.getActionBar();
                m0bVar2.f = eVar.getSimpleActionBar();
                int[] iArr4 = m0bVar2.d1;
                int e1 = m0bVar2.e1() > 0 ? hwa.p1 : m0bVar2.e1();
                iArr4[0] = e1 > 6 ? Math.max(1, e1) : e1 == 7 ? 6 : 9;
                int[] iArr5 = m0bVar2.d1;
                int e12 = m0bVar2.e1() > 0 ? hwa.q1 : m0bVar2.e1();
                iArr5[1] = e12 > 6 ? Math.max(1, e12) : e12 == 7 ? 6 : 9;
                v18 notificationCenter = eVar.getNotificationCenter();
                notificationCenter.getClass();
                zpa zpaVar = new zpa(notificationCenter, m0bVar2);
                zpaVar.c(v18.X);
                zpaVar.c(v18.v);
                zpaVar.c(1);
                zpaVar.c(v18.J);
                zpaVar.c(v18.h2);
                zpaVar.c(v18.i2);
                zpaVar.c(v18.j2);
                zpaVar.c(v18.C5);
                zpaVar.c(v18.A5);
                zpaVar.c(v18.i3);
                zpaVar.c(v18.j3);
                zpaVar.c(v18.r);
                zpaVar.c(v18.J3);
                zpaVar.c(v18.a4);
                zpaVar.c(v18.h1);
                m0bVar2.u1 = zpaVar;
                for (i8 = 0; i8 < 10; i8++) {
                    if (i3 == 4) {
                        gya gyaVar = new gya(m0bVar2, context2, f6cVar);
                        gyaVar.a0.b();
                        m0bVar2.x0.add(gyaVar);
                    }
                }
                m0bVar2.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
                m0bVar2.M0 = false;
                m0bVar2.N0 = null;
                fyaVar = m0bVar2.A0;
                if (fyaVar != null) {
                    fyaVar.g(false);
                }
                m0bVar2.L0 = false;
                Drawable drawable = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
                m0bVar2.p0 = drawable;
                m7c.x(m0bVar2, drawable, j6c.V6, f6cVar, PorterDuff.Mode.MULTIPLY);
                hya hyaVar = m0bVar2.z0;
                int currentTabId = hyaVar == null ? hyaVar.getCurrentTabId() : i3;
                hya hyaVar2 = new hya(m0bVar2, context2, m0bVar2.s1);
                i9 = m0bVar2.P0;
                if (i9 != -1) {
                    hyaVar2.setInitialTabId(i9);
                    m0bVar2.P0 = -1;
                }
                hyaVar2.f0 = (short) 320;
                int i25 = j6c.oi;
                int i26 = j6c.ni;
                hyaVar2.P = i25;
                hyaVar2.Q = i26;
                hyaVar2.updateColors();
                hyaVar2.setUseMinimalWidth(true);
                hyaVar2.setDelegate(new iya(m0bVar2));
                m0bVar2.z0 = hyaVar2;
                for (i10 = 1; i10 >= 0; i10--) {
                    m0bVar2.Q0[i10].clear();
                }
                m0bVar2.R0 = 0;
                m0bVar2.E0.clear();
                xzaVar = m0bVar2.K;
                if (xzaVar != null) {
                    xzaVar.x.clear();
                }
                if (m0bVar2 instanceof vp5) {
                    z2b z2bVar2 = m0bVar2.f;
                    if (z2bVar2 != null) {
                        f3b C = z2bVar2.C();
                        a = C.a(0, R.drawable.outline_header_search);
                        if (!m0bVar2.m0() && !m0bVar2.v0()) {
                            g3b a2 = C.a(0, R.drawable.ic_ab_other);
                            m0bVar2.h = a2;
                            a2.setContentDescription(on6.L0(2131754834));
                            a2.Y(false, false);
                        }
                        f = 10.0f;
                    } else {
                        s6 w = m0bVar2.e.w();
                        w.addOnLayoutChangeListener(new nya(m0bVar2));
                        f = 10.0f;
                        if (m0bVar2.a1 == m0bVar2.i1.getUserConfig().e() && (m0bVar2.i1 instanceof uy6) && m0bVar2.q()) {
                            m0bVar2.d0 = w.a(11, R.drawable.outline_header_search);
                        }
                        a = w.a(0, 0);
                    }
                    t7 K = a.M().K(new qya(m0bVar2));
                    m0bVar2.e0 = K;
                    fya fyaVar2 = m0bVar2.A0;
                    K.setSearchFieldHint(on6.L0((fyaVar2 != null && fyaVar2.a() && m0bVar2.getSelectedTab() == 11) ? 2131745472 : 2131745440));
                    K.setContentDescription(on6.M0(2131745440, "Search"));
                    if (m0bVar2.f != null) {
                        ((g3b) K).Y(false, false);
                    } else {
                        K.setTranslationY(cm.M(f));
                        m0bVar2.setSearchItemVisibility(m0bVar2.x0() ? 8 : 4);
                    }
                } else {
                    f = 10.0f;
                }
                ImageView imageView = new ImageView(context2);
                m0bVar2.i0 = imageView;
                imageView.setContentDescription(on6.M0(2131754834, "AccDescrMoreOptions"));
                imageView.setTranslationY(cm.M(f));
                imageView.setVisibility(4);
                if (m0bVar2.f == null || m0bVar2.m0() || m0bVar2.v0()) {
                    f2 = 2.0f;
                    f6cVar2 = f6cVar;
                } else {
                    m0bVar2.e.addView(imageView, zdf.e(48, 56, 85));
                    ei9 ei9Var = new ei9(context2);
                    m0bVar2.j0 = ei9Var;
                    ei9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ei9Var.e(R.raw.options_to_search, 24, 24);
                    ei9Var.getAnimatedDrawable().J *= 2.0f;
                    ei9Var.getAnimatedDrawable().h = true;
                    f2 = 2.0f;
                    f6cVar2 = f6cVar;
                    m7c.s(ei9Var, j6c.s8, f6cVar2, PorterDuff.Mode.SRC_IN);
                    ei9Var.setVisibility(8);
                    m0bVar2.e.addView(ei9Var, zdf.e(48, 56, 85));
                }
                imageView.setOnClickListener(new qwa(m0bVar2, (byte) 0));
                g3bVar = m0bVar2.h;
                if (g3bVar != null) {
                    g3bVar.setOnClickListener(new qwa(m0bVar2, (byte) 1));
                }
                t7Var = m0bVar2.e0;
                if (t7Var != null && m0bVar2.f == null) {
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    int i27 = j6c.A6;
                    m7c.X(searchField, i27, f6cVar2);
                    m7c.D(searchField, j6c.Bj, f6cVar2);
                    m7c.v(searchField, i27, f6cVar2);
                }
                m0bVar2.o0 = (byte) 0;
                LinearLayout linearLayout = new LinearLayout(context2);
                m0bVar2.s0 = linearLayout;
                linearLayout.setAlpha(0.0f);
                linearLayout.setClickable(true);
                linearLayout.setVisibility(4);
                ImageView imageView2 = new ImageView(context2);
                m0bVar2.t0 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                af0 af0Var = new af0(true);
                m0bVar2.u0 = af0Var;
                imageView2.setImageDrawable(af0Var);
                int i28 = j6c.s8;
                af0Var.a(m0bVar2.c0(i28));
                int i29 = j6c.t8;
                m7c.R(imageView2, j6c.b0(m0bVar2.c0(i29), 1), null, m7c.M(i29), f6cVar2);
                imageView2.setContentDescription(on6.M0(2131752000, "Close"));
                linearLayout.addView(imageView2, new LinearLayout.LayoutParams(cm.M(54.0f), -1));
                m0bVar2.E0.add(imageView2);
                imageView2.setOnClickListener(new qwa(m0bVar2, (byte) 2));
                NumberTextView numberTextView = new NumberTextView(context2);
                m0bVar2.r0 = numberTextView;
                numberTextView.setTextSize(18);
                numberTextView.setTypeface(cm.o());
                numberTextView.setTextColor(m0bVar2.c0(i28));
                linearLayout.addView(numberTextView, zdf.m(1.0f, 0, -1, 18, 0, 0));
                m0bVar2.E0.add(numberTextView);
                if (!gl3.B(m0bVar2.a1)) {
                    if (!m0bVar2.x0()) {
                        m0bVar2.l0 = m0bVar2.F(context2, v18.m1, R.drawable.msg_message, on6.L0(2131754873));
                        m0bVar2.k0 = m0bVar2.F(context2, 100, R.drawable.msg_forward, on6.L0(2131750541));
                    }
                    t7 F = m0bVar2.F(context2, v18.n1, R.drawable.msg_pin, on6.L0(2131746851));
                    m0bVar2.m0 = F;
                    F.setVisibility(8);
                    t7 F2 = m0bVar2.F(context2, v18.o1, R.drawable.msg_unpin, on6.L0(2131743366));
                    m0bVar2.n0 = F2;
                    F2.setVisibility(8);
                    m0bVar2.H1();
                }
                m0bVar2.c0 = m0bVar2.F(context2, 101, R.drawable.msg_delete, on6.M0(2131751557, "Delete"));
                m0bVar2.n = new g0b(m0bVar2, context2);
                m0bVar2.s = new zza(m0bVar2, context2, 1);
                m0bVar2.w = new zza(m0bVar2, context2, 2);
                m0bVar2.x = new zza(m0bVar2, context2, 4);
                m0bVar2.y = new vza(m0bVar2, context2, m0bVar2.i1.getCurrentAccount(), m0bVar2.i1.getResourceProvider());
                m0bVar2.H = new bza(m0bVar2, context2);
                m0bVar2.U = new iza(m0bVar2, context2, 1);
                m0bVar2.V = new iza(m0bVar2, context2, 4);
                m0bVar2.W = new iza(m0bVar2, context2, 3);
                m0bVar2.a0 = new fza(m0bVar2, context2);
                m0bVar2.I = new zya(m0bVar2, context2);
                m0bVar2.J = new xya(m0bVar2, context2);
                m0bVar2.K = new xza(m0bVar2, context2);
                m0bVar2.L = new yza(m0bVar2, context2);
                if (m0bVar2.x0() && !m0bVar2.j0() && m0bVar2.d == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", m0bVar2.i1.getUserConfig().e());
                    bundle.putInt("chatMode", 3);
                    rya ryaVar = new rya(m0bVar2, context2, m0bVar2.i1.getParentLayout(), bundle);
                    m0bVar2.M = ryaVar;
                    jn0Var2 = jn0Var3;
                    long j5 = m0bVar2.a1;
                    hx1 hx1Var = ryaVar.a;
                    hx1Var.v4 = j5;
                    hx1Var.wb = true;
                    ryaVar.setClipToOutline(true);
                    ryaVar.setOutlineProvider(new sya());
                } else {
                    jn0Var2 = jn0Var3;
                }
                yya yyaVar = new yya(m0bVar2, context2);
                m0bVar2.Q = yyaVar;
                if (m0bVar2.d == 0) {
                    yyaVar.e = arrayList;
                    yyaVar.d = currentTabId != 7 ? null : chatFull2;
                }
                m0bVar2.S = new tya(m0bVar2, context2);
                m0bVar2.R = new e66(new uya(m0bVar2));
                m0bVar2.T = new vya(m0bVar2, context2);
                m0bVar2.r = new a0b(m0bVar2, context2);
                n0 = m0bVar2.n0();
                e eVar2 = m0bVar2.i1;
                if (!n0) {
                    m0bVar2.N = new lxa(m0bVar2, context2, eVar2, m0bVar2.a1);
                } else if ((eVar2 instanceof ProfileActivity) && (z2bVar = m0bVar2.f) != null) {
                    c3b B = z2bVar.B(1592593678, on6.L0(2131745550), null, null);
                    m0bVar2.y1 = B;
                    B.a(true, false);
                    B.c(false, false);
                }
                if ((m0bVar2.i1 instanceof ProfileActivity) && m0bVar2.h0 == null && m0bVar2.y1 == null && m0bVar2.e != null) {
                    TextView textView = new TextView(context2);
                    m0bVar2.h0 = textView;
                    textView.setText(on6.L0(2131745550).toUpperCase());
                    textView.setTypeface(cm.o());
                    int i30 = j6c.xi;
                    m7c.X(textView, i30, f6cVar2);
                    textView.setTextSize(1, 15.0f);
                    textView.setGravity(17);
                    m7c.R(textView, j6c.b0(j6c.p1(0.15f, m0bVar2.c0(i30)), 3), null, m7c.K(0.15f, i30), f6cVar2);
                    textView.setPadding(cm.M(19.0f), 0, cm.M(19.0f), 0);
                    m0bVar2.e.addView(textView, zdf.e(-2, 56, 85));
                    textView.setOnClickListener(new qwa(m0bVar2, (byte) 3));
                    textView.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setScaleX(0.4f);
                    textView.setScaleY(0.4f);
                }
                if (m0bVar2.i1 instanceof ProfileActivity) {
                    f6cVar3 = f6cVar2;
                } else {
                    e eVar3 = m0bVar2.i1;
                    f6c f6cVar4 = f6cVar2;
                    mxa mxaVar = new mxa(m0bVar2, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) m0bVar2.i1).a(), f6cVar4, jn0Var2);
                    f6cVar3 = f6cVar4;
                    m0bVar2.O = mxaVar;
                    jn0 jn0Var4 = m0bVar2.O1;
                    if (jn0Var4 != null) {
                        mxaVar.k(jn0Var4, m0bVar2.P1);
                    }
                    m0bVar2.I1();
                    m0bVar2.P = new pxa(m0bVar2, context2, m0bVar2.getStoriesController().A(m0bVar2.a1, true), new oxa(m0bVar2, context2, eVar, f6cVar3), f6cVar3);
                }
                m0bVar2.setWillNotDraw(false);
                i11 = 0;
                i12 = -1;
                i13 = 0;
                while (true) {
                    hzaVarArr = m0bVar2.b0;
                    if (i13 < hzaVarArr.length) {
                        break;
                    }
                    if (i13 == 0 && (hzaVar = hzaVarArr[i13]) != null && (rxaVar2 = hzaVar.s) != null) {
                        i12 = rxaVar2.K0();
                        if (i12 != m0bVar2.b0[i13].s.A() - 1) {
                            lm9 lm9Var = (lm9) m0bVar2.b0[i13].h.N(i12);
                            if (lm9Var != null) {
                                i11 = lm9Var.a.getTop();
                            } else {
                                i12 = -1;
                            }
                        } else {
                            i14 = i11;
                            i12 = -1;
                            qxa qxaVar = new qxa(m0bVar2, context2);
                            m0bVar2.addView(qxaVar, zdf.d(-1, -1.0f, 51, 0.0f, m0bVar2.N0(), 0.0f, 0.0f));
                            if (i13 == 1) {
                                qxaVar.setTranslationX(cm.q.x);
                            }
                            m0bVar2.b0[i13] = qxaVar;
                            qxaVar.R = f6cVar3;
                            rxaVar = new rxa(m0bVar2, qxaVar);
                            qxaVar.s = rxaVar;
                            rxaVar.O = new sxa(m0bVar2, qxaVar);
                            m0bVar2.b0[i13].d = new pg3();
                            m0bVar2.b0[i13].d.n(280L);
                            m0bVar2.b0[i13].d.o(i83.h);
                            hza hzaVar2 = m0bVar2.b0[i13];
                            hzaVar2.d.m = false;
                            txa txaVar = new txa(m0bVar2, context2, f6cVar3, qxaVar, rxaVar);
                            i15 = i12;
                            hzaVar2.h = txaVar;
                            m0bVar2.b0[i13].h.setFastScrollEnabled(1);
                            m0bVar2.b0[i13].h.setScrollingTouchSlop(1);
                            m0bVar2.b0[i13].h.setPinnedSectionOffsetY(-cm.M(f2));
                            m0bVar2.b0[i13].h.setPadding(0, cm.M(54.0f), 0, 0);
                            m0bVar2.b0[i13].h.setItemAnimator(null);
                            m0bVar2.b0[i13].h.setClipToPadding(false);
                            m0bVar2.b0[i13].h.setSectionsType(2);
                            m0bVar2.b0[i13].h.setLayoutManager(rxaVar);
                            hza hzaVar3 = m0bVar2.b0[i13];
                            hzaVar3.addView(hzaVar3.h, zdf.c(-1.0f, -1));
                            m0bVar2.b0[i13].h.i(new uxa(m0bVar2, qxaVar));
                            e29 e29Var = new e29(m0bVar2, qxaVar);
                            zg5 zg5Var = new zg5(qxaVar.h, e29Var, j2);
                            qxaVar.O = zg5Var;
                            txa txaVar2 = qxaVar.h;
                            dh5 dh5Var = new dh5(txaVar2, zg5Var, e29Var);
                            txaVar2.t3 = zg5Var;
                            txaVar2.u3 = dh5Var;
                            qxaVar.h.k(qxaVar.O.d);
                            f6cVar3 = f6cVar;
                            context2 = context;
                            m0bVar2.b0[i13].h.setOnItemClickListener(new tq1(m0bVar2, qxaVar, context2, j3, f6cVar3, (byte) 2));
                            m0bVar2.b0[i13].h.setOnScrollListener(new yxa(m0bVar2, qxaVar, rxaVar));
                            m0bVar2.b0[i13].h.setOnItemLongClickListener(new zxa(m0bVar2, qxaVar));
                            if (i13 == 0 && i15 != -1) {
                                rxaVar.g1(i15, i14);
                            }
                            hza hzaVar4 = m0bVar2.b0[i13];
                            hzaVar4.w = new aya(context2, hzaVar4.h);
                            m0bVar2.b0[i13].w.setVisibility(8);
                            hza hzaVar5 = m0bVar2.b0[i13];
                            txa txaVar3 = hzaVar5.h;
                            aya ayaVar = hzaVar5.w;
                            FrameLayout.LayoutParams c = zdf.c(-1.0f, -1);
                            la6Var = txaVar3.f1;
                            if (la6Var == null) {
                                la6Var = new la6((byte) 18, txaVar3.getContext(), txaVar3);
                                txaVar3.f1 = la6Var;
                            }
                            la6Var.addView(ayaVar, c);
                            m0bVar2.b0[i13].n = new bya(m0bVar2, context2, f6cVar3, qxaVar);
                            hza[] hzaVarArr2 = m0bVar2.b0;
                            hzaVarArr2[i13].n.x = false;
                            hzaVarArr2[i13].n.setClipToOutline(true);
                            m0bVar2.b0[i13].n.setOutlineProvider(new cya());
                            if (i13 == 0) {
                                m0bVar2.b0[i13].setVisibility(8);
                            }
                            hza hzaVar6 = m0bVar2.b0[i13];
                            hzaVar6.r = new dya(m0bVar2, context2, hzaVar6.n, f6cVar3);
                            m0bVar2.b0[i13].r.d(8, false);
                            m0bVar2.b0[i13].r.setAnimateLayoutChange(true);
                            m0bVar2.b0[i13].r.a.addOnLayoutChangeListener(new xm1(m0bVar2, (byte) 11));
                            hza hzaVar7 = m0bVar2.b0[i13];
                            hzaVar7.addView(hzaVar7.r, zdf.c(-1.0f, -1));
                            m0bVar2.b0[i13].r.setOnTouchListener(new a72((byte) 21));
                            m0bVar2.b0[i13].r.e(true, false);
                            m0bVar2.b0[i13].r.d.setText(on6.M0(2131747777, "NoResult"));
                            m0bVar2.b0[i13].r.f.setVisibility(8);
                            m0bVar2.b0[i13].r.e.setText(on6.L0(2131745411));
                            m0bVar2.b0[i13].r.f.setVisibility(8);
                            hza hzaVar8 = m0bVar2.b0[i13];
                            hzaVar8.r.addView(hzaVar8.n, zdf.d(-1, -1.0f, v18.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                            hza hzaVar9 = m0bVar2.b0[i13];
                            hzaVar9.h.setEmptyView(hzaVar9.r);
                            m0bVar2.b0[i13].h.w1(0, true);
                            hza hzaVar10 = m0bVar2.b0[i13];
                            hzaVar10.x = new f87(hzaVar10.h, hzaVar10.s);
                            i13++;
                            i11 = i14;
                            i12 = i15;
                            j3 = j;
                        }
                    }
                    i14 = i11;
                    qxa qxaVar2 = new qxa(m0bVar2, context2);
                    m0bVar2.addView(qxaVar2, zdf.d(-1, -1.0f, 51, 0.0f, m0bVar2.N0(), 0.0f, 0.0f));
                    if (i13 == 1) {
                    }
                    m0bVar2.b0[i13] = qxaVar2;
                    qxaVar2.R = f6cVar3;
                    rxaVar = new rxa(m0bVar2, qxaVar2);
                    qxaVar2.s = rxaVar;
                    rxaVar.O = new sxa(m0bVar2, qxaVar2);
                    m0bVar2.b0[i13].d = new pg3();
                    m0bVar2.b0[i13].d.n(280L);
                    m0bVar2.b0[i13].d.o(i83.h);
                    hza hzaVar22 = m0bVar2.b0[i13];
                    hzaVar22.d.m = false;
                    txa txaVar4 = new txa(m0bVar2, context2, f6cVar3, qxaVar2, rxaVar);
                    i15 = i12;
                    hzaVar22.h = txaVar4;
                    m0bVar2.b0[i13].h.setFastScrollEnabled(1);
                    m0bVar2.b0[i13].h.setScrollingTouchSlop(1);
                    m0bVar2.b0[i13].h.setPinnedSectionOffsetY(-cm.M(f2));
                    m0bVar2.b0[i13].h.setPadding(0, cm.M(54.0f), 0, 0);
                    m0bVar2.b0[i13].h.setItemAnimator(null);
                    m0bVar2.b0[i13].h.setClipToPadding(false);
                    m0bVar2.b0[i13].h.setSectionsType(2);
                    m0bVar2.b0[i13].h.setLayoutManager(rxaVar);
                    hza hzaVar32 = m0bVar2.b0[i13];
                    hzaVar32.addView(hzaVar32.h, zdf.c(-1.0f, -1));
                    m0bVar2.b0[i13].h.i(new uxa(m0bVar2, qxaVar2));
                    e29 e29Var2 = new e29(m0bVar2, qxaVar2);
                    zg5 zg5Var2 = new zg5(qxaVar2.h, e29Var2, j2);
                    qxaVar2.O = zg5Var2;
                    txa txaVar22 = qxaVar2.h;
                    dh5 dh5Var2 = new dh5(txaVar22, zg5Var2, e29Var2);
                    txaVar22.t3 = zg5Var2;
                    txaVar22.u3 = dh5Var2;
                    qxaVar2.h.k(qxaVar2.O.d);
                    f6cVar3 = f6cVar;
                    context2 = context;
                    m0bVar2.b0[i13].h.setOnItemClickListener(new tq1(m0bVar2, qxaVar2, context2, j3, f6cVar3, (byte) 2));
                    m0bVar2.b0[i13].h.setOnScrollListener(new yxa(m0bVar2, qxaVar2, rxaVar));
                    m0bVar2.b0[i13].h.setOnItemLongClickListener(new zxa(m0bVar2, qxaVar2));
                    if (i13 == 0) {
                        rxaVar.g1(i15, i14);
                    }
                    hza hzaVar42 = m0bVar2.b0[i13];
                    hzaVar42.w = new aya(context2, hzaVar42.h);
                    m0bVar2.b0[i13].w.setVisibility(8);
                    hza hzaVar52 = m0bVar2.b0[i13];
                    txa txaVar32 = hzaVar52.h;
                    aya ayaVar2 = hzaVar52.w;
                    FrameLayout.LayoutParams c2 = zdf.c(-1.0f, -1);
                    la6Var = txaVar32.f1;
                    if (la6Var == null) {
                    }
                    la6Var.addView(ayaVar2, c2);
                    m0bVar2.b0[i13].n = new bya(m0bVar2, context2, f6cVar3, qxaVar2);
                    hza[] hzaVarArr22 = m0bVar2.b0;
                    hzaVarArr22[i13].n.x = false;
                    hzaVarArr22[i13].n.setClipToOutline(true);
                    m0bVar2.b0[i13].n.setOutlineProvider(new cya());
                    if (i13 == 0) {
                    }
                    hza hzaVar62 = m0bVar2.b0[i13];
                    hzaVar62.r = new dya(m0bVar2, context2, hzaVar62.n, f6cVar3);
                    m0bVar2.b0[i13].r.d(8, false);
                    m0bVar2.b0[i13].r.setAnimateLayoutChange(true);
                    m0bVar2.b0[i13].r.a.addOnLayoutChangeListener(new xm1(m0bVar2, (byte) 11));
                    hza hzaVar72 = m0bVar2.b0[i13];
                    hzaVar72.addView(hzaVar72.r, zdf.c(-1.0f, -1));
                    m0bVar2.b0[i13].r.setOnTouchListener(new a72((byte) 21));
                    m0bVar2.b0[i13].r.e(true, false);
                    m0bVar2.b0[i13].r.d.setText(on6.M0(2131747777, "NoResult"));
                    m0bVar2.b0[i13].r.f.setVisibility(8);
                    m0bVar2.b0[i13].r.e.setText(on6.L0(2131745411));
                    m0bVar2.b0[i13].r.f.setVisibility(8);
                    hza hzaVar82 = m0bVar2.b0[i13];
                    hzaVar82.r.addView(hzaVar82.n, zdf.d(-1, -1.0f, v18.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    hza hzaVar92 = m0bVar2.b0[i13];
                    hzaVar92.h.setEmptyView(hzaVar92.r);
                    m0bVar2.b0[i13].h.w1(0, true);
                    hza hzaVar102 = m0bVar2.b0[i13];
                    hzaVar102.x = new f87(hzaVar102.h, hzaVar102.s);
                    i13++;
                    i11 = i14;
                    i12 = i15;
                    j3 = j;
                }
                view = m0bVar2.P;
                if (view != null) {
                    m0bVar2.addView(view, zdf.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
                }
                hn1 hn1Var = new hn1(context2);
                m0bVar2.B0 = hn1Var;
                hn1Var.c0((int) (System.currentTimeMillis() / 1000), false, false);
                hn1Var.setAlpha(0.0f);
                hn1Var.setOverrideBackgroundColor(j6c.hd);
                hn1Var.setTranslationY(-cm.M(48.0f));
                m0bVar2.addView(hn1Var, zdf.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
                for (hza hzaVar11 : m0bVar2.b0) {
                    im9 fastScroll = hzaVar11.h.getFastScroll();
                    if (fastScroll != null) {
                        fastScroll.a(jn0Var2, m0bVar2.f != null ? pfe.l(f6cVar3) : pfe.n(f6cVar3));
                    }
                }
                if (m0bVar2.H()) {
                    nn0 l = m0bVar2.f != null ? pfe.l(f6cVar3) : pfe.n(f6cVar3);
                    ep3 ep3Var = new ep3(context2);
                    m0bVar2.G0 = ep3Var;
                    int M = cm.M(11.0f);
                    int i31 = l2;
                    ep3Var.setPadding(M, i31, cm.M(11.0f), i31);
                    hn0 b = jn0Var2.b(ep3Var, l);
                    b.s(cm.M(24.0f));
                    b.r(cm.M(7.0f));
                    ep3Var.setBlurredBackground(b);
                    FrameLayout frameLayout = new FrameLayout(context2);
                    m0bVar2.H0 = frameLayout;
                    ep3Var.addView(frameLayout);
                    ep3Var.j(frameLayout, true, false);
                    ep3Var.setOnAnimatedHeightChangedListener(new pwa(m0bVar2, (byte) 1));
                    eya eyaVar = new eya(m0bVar2, context2, eVar, this, f6cVar3);
                    m0bVar2.I0 = eyaVar;
                    frameLayout.addView(eyaVar);
                    ep3Var.setCallFragmentContextView(eyaVar);
                    m0bVar2.addView(ep3Var, zdf.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
                    eyaVar.setDelegate(new rwa(m0bVar2));
                    hn0 b2 = jn0Var2.b(m0bVar2.z0, l);
                    wz8.s(b2, cm.M(18.0f), 6.666f);
                    m0bVar2.z0.setPadding(0, cm.M(7.0f), 0, cm.M(7.0f));
                    m0bVar2.z0.setClipToPadding(false);
                    m0bVar2.z0.setBackground(null);
                    m0bVar2.z0.setBlurredBackground(b2);
                    m0bVar2.z0.setOpen(false);
                    m0bVar2.addView(m0bVar2.z0, zdf.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
                    Context context3 = m0bVar2.getContext();
                    e eVar4 = m0bVar2.i1;
                    fya fyaVar3 = new fya(m0bVar2, context3, eVar4, eVar4.getCurrentAccount(), m0bVar2.j0() ? 0L : m0bVar2.a1, f6cVar);
                    m0b m0bVar3 = m0bVar2;
                    m0bVar3.A0 = fyaVar3;
                    fyaVar3.d(jn0Var2, l);
                    fyaVar3.setShown(0.0f);
                    m0bVar3.addView(fyaVar3, zdf.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
                    if (m0bVar3.f == null) {
                        hn0 b3 = jn0Var2.b(m0bVar3.s0, l);
                        wz8.s(b3, cm.M(18.0f), 6.666f);
                        m0bVar3.s0.setBackground(b3);
                        z = false;
                        m0bVar3.s0.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                        m0bVar3.addView(m0bVar3.s0, zdf.e(-1, 50, 51));
                    } else {
                        z = false;
                    }
                    m0bVar3.n();
                    m0bVar = m0bVar3;
                    r9 = z;
                } else {
                    r9 = 0;
                    m0bVar = m0bVar2;
                }
                m0bVar.R1(r9);
                m0bVar.C1(r9);
                m0bVar.B(r9, r9);
                if (m0bVar.O0[r9] >= 0) {
                    m0bVar.L0(r9);
                }
                pxaVar = m0bVar.P;
                if (pxaVar != null || i4 <= 0) {
                }
                pxaVar.setInitialTabId(i4);
                return;
            }
            profileTab = chatFull2.main_tab;
        }
        i6 = 5;
        if (i3 != 14) {
        }
        m0bVar2.P0 = i3;
        m0bVar2.Y0(i3);
        m0bVar2.U0 = chatFull2;
        m0bVar2.V0 = userFull;
        if (chatFull2 != null) {
        }
        j3 = j;
        m0bVar2.a1 = j3;
        i7 = 0;
        while (true) {
            b0bVarArr = m0bVar2.g1;
            if (i7 < b0bVarArr.length) {
            }
            i7++;
        }
        m0bVar2.i1 = eVar;
        m0bVar2.e = eVar.getActionBar();
        m0bVar2.f = eVar.getSimpleActionBar();
        int[] iArr42 = m0bVar2.d1;
        if (m0bVar2.e1() > 0) {
        }
        iArr42[0] = e1 > 6 ? Math.max(1, e1) : e1 == 7 ? 6 : 9;
        int[] iArr52 = m0bVar2.d1;
        if (m0bVar2.e1() > 0) {
        }
        iArr52[1] = e12 > 6 ? Math.max(1, e12) : e12 == 7 ? 6 : 9;
        v18 notificationCenter2 = eVar.getNotificationCenter();
        notificationCenter2.getClass();
        zpa zpaVar2 = new zpa(notificationCenter2, m0bVar2);
        zpaVar2.c(v18.X);
        zpaVar2.c(v18.v);
        zpaVar2.c(1);
        zpaVar2.c(v18.J);
        zpaVar2.c(v18.h2);
        zpaVar2.c(v18.i2);
        zpaVar2.c(v18.j2);
        zpaVar2.c(v18.C5);
        zpaVar2.c(v18.A5);
        zpaVar2.c(v18.i3);
        zpaVar2.c(v18.j3);
        zpaVar2.c(v18.r);
        zpaVar2.c(v18.J3);
        zpaVar2.c(v18.a4);
        zpaVar2.c(v18.h1);
        m0bVar2.u1 = zpaVar2;
        while (i8 < 10) {
        }
        m0bVar2.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        m0bVar2.M0 = false;
        m0bVar2.N0 = null;
        fyaVar = m0bVar2.A0;
        if (fyaVar != null) {
        }
        m0bVar2.L0 = false;
        Drawable drawable2 = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
        m0bVar2.p0 = drawable2;
        m7c.x(m0bVar2, drawable2, j6c.V6, f6cVar, PorterDuff.Mode.MULTIPLY);
        hya hyaVar3 = m0bVar2.z0;
        if (hyaVar3 == null) {
        }
        hya hyaVar22 = new hya(m0bVar2, context2, m0bVar2.s1);
        i9 = m0bVar2.P0;
        if (i9 != -1) {
        }
        hyaVar22.f0 = (short) 320;
        int i252 = j6c.oi;
        int i262 = j6c.ni;
        hyaVar22.P = i252;
        hyaVar22.Q = i262;
        hyaVar22.updateColors();
        hyaVar22.setUseMinimalWidth(true);
        hyaVar22.setDelegate(new iya(m0bVar2));
        m0bVar2.z0 = hyaVar22;
        while (i10 >= 0) {
        }
        m0bVar2.R0 = 0;
        m0bVar2.E0.clear();
        xzaVar = m0bVar2.K;
        if (xzaVar != null) {
        }
        if (m0bVar2 instanceof vp5) {
        }
        ImageView imageView3 = new ImageView(context2);
        m0bVar2.i0 = imageView3;
        imageView3.setContentDescription(on6.M0(2131754834, "AccDescrMoreOptions"));
        imageView3.setTranslationY(cm.M(f));
        imageView3.setVisibility(4);
        if (m0bVar2.f == null) {
        }
        f2 = 2.0f;
        f6cVar2 = f6cVar;
        imageView3.setOnClickListener(new qwa(m0bVar2, (byte) 0));
        g3bVar = m0bVar2.h;
        if (g3bVar != null) {
        }
        t7Var = m0bVar2.e0;
        if (t7Var != null) {
            EditTextBoldCursor searchField2 = t7Var.getSearchField();
            int i272 = j6c.A6;
            m7c.X(searchField2, i272, f6cVar2);
            m7c.D(searchField2, j6c.Bj, f6cVar2);
            m7c.v(searchField2, i272, f6cVar2);
        }
        m0bVar2.o0 = (byte) 0;
        LinearLayout linearLayout2 = new LinearLayout(context2);
        m0bVar2.s0 = linearLayout2;
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setClickable(true);
        linearLayout2.setVisibility(4);
        ImageView imageView22 = new ImageView(context2);
        m0bVar2.t0 = imageView22;
        imageView22.setScaleType(ImageView.ScaleType.CENTER);
        af0 af0Var2 = new af0(true);
        m0bVar2.u0 = af0Var2;
        imageView22.setImageDrawable(af0Var2);
        int i282 = j6c.s8;
        af0Var2.a(m0bVar2.c0(i282));
        int i292 = j6c.t8;
        m7c.R(imageView22, j6c.b0(m0bVar2.c0(i292), 1), null, m7c.M(i292), f6cVar2);
        imageView22.setContentDescription(on6.M0(2131752000, "Close"));
        linearLayout2.addView(imageView22, new LinearLayout.LayoutParams(cm.M(54.0f), -1));
        m0bVar2.E0.add(imageView22);
        imageView22.setOnClickListener(new qwa(m0bVar2, (byte) 2));
        NumberTextView numberTextView2 = new NumberTextView(context2);
        m0bVar2.r0 = numberTextView2;
        numberTextView2.setTextSize(18);
        numberTextView2.setTypeface(cm.o());
        numberTextView2.setTextColor(m0bVar2.c0(i282));
        linearLayout2.addView(numberTextView2, zdf.m(1.0f, 0, -1, 18, 0, 0));
        m0bVar2.E0.add(numberTextView2);
        if (!gl3.B(m0bVar2.a1)) {
        }
        m0bVar2.c0 = m0bVar2.F(context2, 101, R.drawable.msg_delete, on6.M0(2131751557, "Delete"));
        m0bVar2.n = new g0b(m0bVar2, context2);
        m0bVar2.s = new zza(m0bVar2, context2, 1);
        m0bVar2.w = new zza(m0bVar2, context2, 2);
        m0bVar2.x = new zza(m0bVar2, context2, 4);
        m0bVar2.y = new vza(m0bVar2, context2, m0bVar2.i1.getCurrentAccount(), m0bVar2.i1.getResourceProvider());
        m0bVar2.H = new bza(m0bVar2, context2);
        m0bVar2.U = new iza(m0bVar2, context2, 1);
        m0bVar2.V = new iza(m0bVar2, context2, 4);
        m0bVar2.W = new iza(m0bVar2, context2, 3);
        m0bVar2.a0 = new fza(m0bVar2, context2);
        m0bVar2.I = new zya(m0bVar2, context2);
        m0bVar2.J = new xya(m0bVar2, context2);
        m0bVar2.K = new xza(m0bVar2, context2);
        m0bVar2.L = new yza(m0bVar2, context2);
        if (m0bVar2.x0()) {
        }
        jn0Var2 = jn0Var3;
        yya yyaVar2 = new yya(m0bVar2, context2);
        m0bVar2.Q = yyaVar2;
        if (m0bVar2.d == 0) {
        }
        m0bVar2.S = new tya(m0bVar2, context2);
        m0bVar2.R = new e66(new uya(m0bVar2));
        m0bVar2.T = new vya(m0bVar2, context2);
        m0bVar2.r = new a0b(m0bVar2, context2);
        n0 = m0bVar2.n0();
        e eVar22 = m0bVar2.i1;
        if (!n0) {
        }
        if (m0bVar2.i1 instanceof ProfileActivity) {
            TextView textView2 = new TextView(context2);
            m0bVar2.h0 = textView2;
            textView2.setText(on6.L0(2131745550).toUpperCase());
            textView2.setTypeface(cm.o());
            int i302 = j6c.xi;
            m7c.X(textView2, i302, f6cVar2);
            textView2.setTextSize(1, 15.0f);
            textView2.setGravity(17);
            m7c.R(textView2, j6c.b0(j6c.p1(0.15f, m0bVar2.c0(i302)), 3), null, m7c.K(0.15f, i302), f6cVar2);
            textView2.setPadding(cm.M(19.0f), 0, cm.M(19.0f), 0);
            m0bVar2.e.addView(textView2, zdf.e(-2, 56, 85));
            textView2.setOnClickListener(new qwa(m0bVar2, (byte) 3));
            textView2.setVisibility(8);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.4f);
            textView2.setScaleY(0.4f);
        }
        if (m0bVar2.i1 instanceof ProfileActivity) {
        }
        m0bVar2.setWillNotDraw(false);
        i11 = 0;
        i12 = -1;
        i13 = 0;
        while (true) {
            hzaVarArr = m0bVar2.b0;
            if (i13 < hzaVarArr.length) {
            }
            hza hzaVar622 = m0bVar2.b0[i13];
            hzaVar622.r = new dya(m0bVar2, context2, hzaVar622.n, f6cVar3);
            m0bVar2.b0[i13].r.d(8, false);
            m0bVar2.b0[i13].r.setAnimateLayoutChange(true);
            m0bVar2.b0[i13].r.a.addOnLayoutChangeListener(new xm1(m0bVar2, (byte) 11));
            hza hzaVar722 = m0bVar2.b0[i13];
            hzaVar722.addView(hzaVar722.r, zdf.c(-1.0f, -1));
            m0bVar2.b0[i13].r.setOnTouchListener(new a72((byte) 21));
            m0bVar2.b0[i13].r.e(true, false);
            m0bVar2.b0[i13].r.d.setText(on6.M0(2131747777, "NoResult"));
            m0bVar2.b0[i13].r.f.setVisibility(8);
            m0bVar2.b0[i13].r.e.setText(on6.L0(2131745411));
            m0bVar2.b0[i13].r.f.setVisibility(8);
            hza hzaVar822 = m0bVar2.b0[i13];
            hzaVar822.r.addView(hzaVar822.n, zdf.d(-1, -1.0f, v18.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            hza hzaVar922 = m0bVar2.b0[i13];
            hzaVar922.h.setEmptyView(hzaVar922.r);
            m0bVar2.b0[i13].h.w1(0, true);
            hza hzaVar1022 = m0bVar2.b0[i13];
            hzaVar1022.x = new f87(hzaVar1022.h, hzaVar1022.s);
            i13++;
            i11 = i14;
            i12 = i15;
            j3 = j;
        }
        view = m0bVar2.P;
        if (view != null) {
        }
        hn1 hn1Var2 = new hn1(context2);
        m0bVar2.B0 = hn1Var2;
        hn1Var2.c0((int) (System.currentTimeMillis() / 1000), false, false);
        hn1Var2.setAlpha(0.0f);
        hn1Var2.setOverrideBackgroundColor(j6c.hd);
        hn1Var2.setTranslationY(-cm.M(48.0f));
        m0bVar2.addView(hn1Var2, zdf.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        while (r4 < r2) {
        }
        if (m0bVar2.H()) {
        }
        m0bVar.R1(r9);
        m0bVar.C1(r9);
        m0bVar.B(r9, r9);
        if (m0bVar.O0[r9] >= 0) {
        }
        pxaVar = m0bVar.P;
        if (pxaVar != null) {
        }
    }

    public static xi G(int i, long j, f6c f6cVar, Context context) {
        xi xiVar = new xi(context, f6cVar);
        ImageView imageView = (ImageView) xiVar.d;
        TextView textView = (TextView) xiVar.c;
        if (i == 0) {
            if (gl3.B(j)) {
                textView.setText(on6.M0(2131747806, null));
                return xiVar;
            }
            textView.setText(on6.M0(2131747808, null));
            return xiVar;
        }
        if (i == 1) {
            if (gl3.B(j)) {
                textView.setText(on6.M0(2131747767, null));
                return xiVar;
            }
            textView.setText(on6.M0(2131747768, null));
            return xiVar;
        }
        if (i == 2) {
            if (gl3.B(j)) {
                textView.setText(on6.M0(2131747762, null));
                return xiVar;
            }
            textView.setText(on6.M0(2131747763, null));
            return xiVar;
        }
        if (i == 3) {
            if (gl3.B(j)) {
                textView.setText(on6.M0(2131747764, null));
                return xiVar;
            }
            textView.setText(on6.M0(2131747765, null));
            return xiVar;
        }
        if (i == 4) {
            if (gl3.B(j)) {
                textView.setText(on6.M0(2131747769, null));
                return xiVar;
            }
            textView.setText(on6.M0(2131747770, null));
            return xiVar;
        }
        if (i == 5) {
            if (gl3.B(j)) {
                textView.setText(on6.M0(2131747766, null));
                return xiVar;
            }
            textView.setText(on6.M0(2131747818, null));
            return xiVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(on6.M0(2131747816, null));
            return xiVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return xiVar;
    }

    public static void J1(qxa qxaVar, int i) {
        int i3;
        int i4;
        if (!q0(qxaVar) || i <= 0) {
            i3 = 0;
            i4 = 0;
        } else {
            rxa rxaVar = qxaVar.s;
            z32 z32Var = qxaVar.N;
            int i5 = rxaVar.J;
            z32Var.b(i, d0(i5), i5, d0(i5));
            i3 = z32Var.d;
            i4 = z32Var.e;
        }
        if (qxaVar.h.getPaddingLeft() == i3 && qxaVar.h.getPaddingRight() == i4) {
            return;
        }
        txa txaVar = qxaVar.h;
        txaVar.setPadding(i3, txaVar.getPaddingTop(), i4, qxaVar.h.getPaddingBottom());
    }

    public static int Q(View view) {
        if (view instanceof p0b) {
            return ((p0b) view).getMessageId();
        }
        if (view instanceof jwa) {
            return ((jwa) view).getMessage().f1();
        }
        if (view instanceof fwa) {
            return ((fwa) view).getMessage().f1();
        }
        return 0;
    }

    public static TLRPC.ProfileTab Y(int i, boolean z) {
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

    public static int Z(TLRPC.ProfileTab profileTab) {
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

    public static int d0(int i) {
        return cm.M(i >= 9 ? 1.0f : 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getPlaylistTopicId() {
        if (dg2.b0(this.i1.getCurrentAccount(), this.a1)) {
            return this.d;
        }
        return 0L;
    }

    private j0b getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public vnb getStoriesController() {
        return ep7.s1(this.i1.getCurrentAccount()).O1();
    }

    public static int j1(bn9 bn9Var) {
        int i = 0;
        if (bn9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = bn9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof p0b) {
            bn9Var.getLayoutManager().getClass();
            i = ((on9) childAt.getLayoutParams()).b.bottom;
        }
        return measuredHeight + i;
    }

    public static boolean l0(int i) {
        return i == 8 || i == 9 || y0(i);
    }

    public static void p1(int i, View view) {
        if (view == null || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.topMargin != i) {
            marginLayoutParams.topMargin = i;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static boolean q0(hza hzaVar) {
        txa txaVar;
        return (hzaVar == null || (txaVar = hzaVar.h) == null || !(txaVar.getAdapter() instanceof g0b)) ? false : true;
    }

    public static void r1(hza hzaVar, b0b[] b0bVarArr, boolean z) {
        gka gkaVar;
        if (!z) {
            if (hzaVar.H == null || (gkaVar = hzaVar.I) == null) {
                return;
            }
            cm.r(gkaVar);
            hzaVar.I.run();
            hzaVar.I = null;
            hzaVar.H = null;
            return;
        }
        if (hwa.r1 <= 0 || hzaVar.H != null || hzaVar.J || hzaVar.h.getFastScroll() == null || !hzaVar.h.getFastScroll().e0 || hzaVar.h.getFastScroll().getVisibility() != 0 || b0bVarArr[0].c() < 50) {
            return;
        }
        int i = hwa.r1;
        int i3 = i - 1;
        if (i != i3) {
            hwa.r1 = i3;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", hwa.r1).apply();
        }
        hzaVar.J = true;
        Context context = hzaVar.getContext();
        d79 d79Var = new d79(context, (byte) 6);
        TextView textView = new TextView(context);
        nk4.u(14.0f, 2131745006, 1, textView, null);
        textView.setMaxLines(3);
        int i4 = j6c.ag;
        m7c.X(textView, i4, null);
        int M = cm.M(6.0f);
        int i5 = j6c.bg;
        ShapeDrawable Y = j6c.Y(M, j6c.v0(null, i5, false));
        i7c M2 = m7c.M(i5);
        d79Var.setBackground(Y);
        m7c.j(d79Var, Y, M2, null, null);
        d79Var.addView(textView, zdf.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        nwa nwaVar = new nwa(context);
        nwaVar.a = new Random();
        Paint paint = new Paint(1);
        nwaVar.b = paint;
        Paint paint2 = new Paint(1);
        nwaVar.c = paint2;
        nwaVar.f = 1.0f;
        nwaVar.h = 0.0f;
        paint.setColor(lq2.o(j6c.v0(null, i4, false), 76));
        paint2.setColor(j6c.v0(null, i4, false));
        Paint paint3 = new Paint();
        nwaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, cm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        nwaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        d79Var.addView(nwaVar, zdf.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        hzaVar.H = d79Var;
        hzaVar.addView(d79Var, zdf.c(-2.0f, -2));
        hzaVar.H.setAlpha(0.0f);
        hzaVar.H.setScaleX(0.8f);
        hzaVar.H.setScaleY(0.8f);
        hzaVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        hzaVar.invalidate();
        gka gkaVar2 = new gka((Object) hzaVar, (Object) d79Var, (byte) 11);
        hzaVar.I = gkaVar2;
        cm.g3(gkaVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        z2b z2bVar = this.f;
        if (z2bVar != null) {
            z2bVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(gza gzaVar) {
        if (!this.Q1 || gzaVar == null) {
            return;
        }
        gzaVar.n3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gzaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i3 = -this.S1;
            if (i == i3 && marginLayoutParams.bottomMargin == (-this.T1)) {
                return;
            }
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = -this.T1;
            gzaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        c3b c3bVar = this.y1;
        if (c3bVar != null) {
            c3bVar.c(z, true);
            return;
        }
        TextView textView = this.h0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new axa(this, z, b)).start();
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

    public static boolean y0(int i) {
        return (i & (-65536)) == 65536;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x023c  */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, txa] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(hza hzaVar, bn9 bn9Var, ug6 ug6Var) {
        boolean z;
        int i;
        int i3;
        boolean[] zArr;
        co9 N;
        boolean z2;
        ug7 ug7Var;
        ?? r4;
        onb onbVar;
        if (this.x1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (bn9Var.getFastScroll() == null || !bn9Var.getFastScroll().n || currentTimeMillis - hzaVar.a >= 300) {
                hzaVar.a = currentTimeMillis;
                if ((this.M0 && this.L0 && hzaVar.y != 11) || hzaVar.y == 7) {
                    return;
                }
                int K0 = ug6Var.K0();
                int abs = K0 == -1 ? 0 : Math.abs(ug6Var.M0() - K0) + 1;
                int b = bn9Var.getAdapter() == null ? 0 : bn9Var.getAdapter().b();
                int i4 = hzaVar.y;
                byte b2 = 10;
                int[] iArr = this.d1;
                b0b[] b0bVarArr = this.g1;
                if (i4 == 0 || i4 == 1 || i4 == 2 || i4 == 4) {
                    b0b b0bVar = b0bVarArr[i4];
                    b = b0bVar.a.size() + b0bVar.m;
                    b0b b0bVar2 = b0bVarArr[i4];
                    z = false;
                    if (b0bVar2.h && b0bVar2.e.size() > 2 && hzaVar.y == 0 && b0bVarArr[i4].a.size() != 0) {
                        float f = i4 == 0 ? iArr[0] : 1;
                        int measuredHeight = (int) ((bn9Var.getMeasuredHeight() / (bn9Var.getMeasuredWidth() / f)) * f * 1.5f);
                        if (measuredHeight < 100) {
                            measuredHeight = 100;
                        }
                        if (measuredHeight < ((mza) b0bVarArr[i4].e.get(1)).b) {
                            measuredHeight = ((mza) b0bVarArr[i4].e.get(1)).b;
                        }
                        if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < b0bVarArr[i4].m && b0bVarArr[0].m - i > measuredHeight)) {
                            e59 e59Var = new e59(this, i4, bn9Var, b2);
                            this.x1 = e59Var;
                            cm.f3(e59Var);
                            return;
                        }
                    }
                } else {
                    z = false;
                }
                int i5 = hzaVar.y;
                if (i5 != 7) {
                    boolean l0 = l0(i5);
                    int i6 = hzaVar.y;
                    if (l0) {
                        j0b A1 = A1(i6);
                        if (A1 == null || (onbVar = A1.s) == null || K0 + abs <= onbVar.i() - iArr[1]) {
                            return;
                        }
                        A1.Q();
                        return;
                    }
                    int i7 = 6;
                    if (i6 == 6) {
                        if (abs > 0) {
                            zya zyaVar = this.I;
                            boolean z3 = zyaVar.h;
                            ArrayList arrayList = zyaVar.d;
                            if (z3 || zyaVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                                return;
                            }
                            zyaVar.E(((TLRPC.Chat) y40.g(1, arrayList)).id);
                            return;
                        }
                        return;
                    }
                    e eVar = this.i1;
                    if (i6 == 11) {
                        ?? r2 = z;
                        int i8 = -1;
                        while (true) {
                            int childCount = hzaVar.h.getChildCount();
                            r4 = hzaVar.h;
                            if (r2 >= childCount) {
                                break;
                            }
                            View childAt = r4.getChildAt(r2);
                            hzaVar.h.getClass();
                            i8 = Math.max(RecyclerView.U(childAt), i8);
                            r2++;
                        }
                        gn9 adapter = r4.getAdapter();
                        yza yzaVar = this.L;
                        int i9 = i8 + 1;
                        if (adapter != yzaVar) {
                            if (i9 >= eVar.getMessagesController().F1().i.size()) {
                                eVar.getMessagesController().F1().g(z);
                                return;
                            }
                            return;
                        } else {
                            if (i9 < yzaVar.h.size() + yzaVar.e.size() || yzaVar.s || yzaVar.r) {
                                return;
                            }
                            yzaVar.r = true;
                            yzaVar.F();
                            return;
                        }
                    }
                    if (i6 == 10 || i6 == 12 || i6 == 13 || i6 == 14) {
                        return;
                    }
                    if (i6 == 0) {
                        b2 = 3;
                    } else if (i6 != 5) {
                        b2 = 6;
                    }
                    int i10 = i6 == 15 ? 8 : i6;
                    if (abs + K0 > b - b2 || b0bVarArr[i10].o) {
                        b0b b0bVar3 = b0bVarArr[i10];
                        if (!b0bVar3.g) {
                            if (i6 == 0) {
                                byte b3 = b0bVarArr[0].q;
                                if (b3 != 1) {
                                    i3 = b3 == 2 ? 7 : 0;
                                    zArr = b0bVar3.i;
                                    if (!zArr[0]) {
                                        b0bVar3.g = true;
                                        eVar.getMediaDataController().Q0(this.a1, 50, b0bVarArr[i10].j[0], 0, i3, this.d, 1, eVar.getClassGuid(), b0bVarArr[i10].p, null, null);
                                    } else if (this.T0 != 0 && !zArr[1]) {
                                        b0bVar3.g = true;
                                        eVar.getMediaDataController().Q0(this.T0, 50, b0bVarArr[i10].j[1], 0, i3, this.d, 1, eVar.getClassGuid(), b0bVarArr[i10].p, null, null);
                                    }
                                }
                                i3 = i7;
                                zArr = b0bVar3.i;
                                if (!zArr[0]) {
                                }
                            } else {
                                i7 = 2;
                                if (i6 == 1) {
                                    i3 = 1;
                                } else {
                                    if (i6 != 2) {
                                        i7 = 4;
                                        if (i6 != 4) {
                                            i3 = i6 == 5 ? 5 : i6 == 15 ? 8 : 3;
                                        }
                                    }
                                    i3 = i7;
                                }
                                zArr = b0bVar3.i;
                                if (!zArr[0]) {
                                }
                            }
                        }
                    }
                    int i11 = b0bVarArr[i10].m;
                    if (i10 == 0) {
                        i11 = this.n.L(0);
                    }
                    if (K0 - i11 < b2 + 1) {
                        b0b b0bVar4 = b0bVarArr[i10];
                        if (!b0bVar4.g && !b0bVar4.l && !b0bVar4.o) {
                            M0(hzaVar.y);
                        }
                    }
                    hza hzaVar2 = this.b0[0];
                    if (hzaVar2.h == bn9Var) {
                        int i12 = hzaVar2.y;
                        if ((i12 != 0 && i12 != 5) || K0 == -1 || (N = bn9Var.N(K0)) == null) {
                            return;
                        }
                        int i13 = N.f;
                        if (i13 == 0 || i13 == 12) {
                            View view = N.a;
                            boolean z4 = view instanceof q0b;
                            hn1 hn1Var = this.B0;
                            if (!z4) {
                                if (view instanceof r03) {
                                    hn1Var.c0(((r03) view).getDate(), false, true);
                                    return;
                                }
                                return;
                            }
                            q0b q0bVar = (q0b) view;
                            if (q0bVar.e <= 0) {
                                ug7Var = null;
                                z2 = false;
                            } else {
                                z2 = false;
                                ug7Var = q0bVar.b[0];
                            }
                            if (ug7Var != null) {
                                hn1Var.c0(ug7Var.k.date, z2, true);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void A0(int i, int i3, int i4, boolean z) {
        w();
        b0b[] b0bVarArr = this.g1;
        b0bVarArr[i].a.clear();
        b0bVarArr[i].b[0].clear();
        b0bVarArr[i].b[1].clear();
        b0b b0bVar = b0bVarArr[i];
        b0bVar.j[0] = i3;
        b0bVar.i[0] = false;
        b0bVar.l = false;
        b0bVar.m = i4;
        b0bVar.n = (b0bVar.c() - i4) - 1;
        b0b b0bVar2 = b0bVarArr[i];
        if (b0bVar2.n < 0) {
            b0bVar2.n = 0;
        }
        b0bVar2.k = i3;
        b0bVar2.o = true;
        b0bVar2.g = false;
        b0bVar2.p++;
        hza P = P(i);
        if (P != null && P.h.getAdapter() != null) {
            P.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        w();
        int i5 = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i5 >= hzaVarArr.length) {
                return;
            }
            hza hzaVar = hzaVarArr[i5];
            if (hzaVar.y == i) {
                hzaVar.s.g1(Math.min(b0bVarArr[i].c() - 1, b0bVarArr[i].m), 0);
            }
            i5++;
        }
    }

    public final j0b A1(int i) {
        l0b z1;
        if (i == 8) {
            return this.S;
        }
        if (i == 9) {
            return this.T;
        }
        if (!y0(i) || (z1 = z1(i)) == null) {
            return null;
        }
        return z1.c;
    }

    public final void B(boolean z, boolean z2) {
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.e2 && !t0();
            t7 t7Var = this.e0;
            if (t7Var != null) {
                ((g3b) t7Var).Y(z4 && q() && (u0(closestTab) || (closestTab == 11 && j0())), z);
            }
            g3b g3bVar = this.h;
            if (g3bVar != null) {
                if (z4 && q() && !m0() && g0(closestTab)) {
                    z3 = true;
                }
                g3bVar.Y(z3, z2);
            }
        }
    }

    public final /* synthetic */ void B0(String str) {
        getStoriesController().q(this.a1, str, new jxa(this, (byte) 0));
    }

    public final int B1(gn9 gn9Var) {
        if (gn9Var == this.S) {
            return 8;
        }
        if (gn9Var == this.T) {
            return 9;
        }
        for (l0b l0bVar : this.a2.values()) {
            if (l0bVar.c == gn9Var) {
                return l0bVar.a;
            }
        }
        return -1;
    }

    public final void C() {
        float abs;
        float measuredWidth;
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[0];
        if (hzaVar == null || hzaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        pxa pxaVar = this.P;
        if (pxaVar != null) {
            char c = (!l0(hzaVar.y) || hzaVarArr[0].y == 9) ? (char) 0 : (char) 1;
            if (c == (hzaVarArr[1].getVisibility() == 0 ? (!l0(hzaVarArr[1].y) || hzaVarArr[1].y == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = hzaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                pxaVar.setTranslationX(measuredWidth);
            } else {
                pxaVar.setTranslationX(hzaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(pxaVar.getTranslationX()) / pxaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < hzaVarArr.length; i++) {
                if (hzaVarArr[i].getVisibility() == 0) {
                    txa txaVar = hzaVarArr[i].h;
                    View childAt = txaVar.getChildCount() == 0 ? null : txaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (hzaVarArr[i].getTranslationX() / hzaVarArr[i].getMeasuredWidth())) * (hzaVarArr[i].e() ? Math.max(-cm.M(48.0f), hzaVarArr[i].d() - txaVar.getPaddingTop()) : (childAt == null ? -1 : RecyclerView.U(childAt)) == 0 ? childAt.getY() - txaVar.getPaddingTop() : txaVar.getChildCount() == 0 ? 0.0f : -cm.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / cm.O(48.0f)));
            float U1 = cm.U1(0.9f, 1.0f, l);
            pxaVar.setAlpha(l);
            pxaVar.setScaleX(U1);
            pxaVar.setScaleY(U1);
            pxaVar.setTranslationY(this.z1 + f2);
            f = abs;
        }
        ep3 ep3Var = this.G0;
        if (ep3Var != null) {
            ep3Var.setTranslationY(this.z1);
        }
        if (this.J1 != f) {
            this.J1 = f;
            invalidate();
        }
    }

    public final void C0(TL_stories.StoryItem storyItem, pnb pnbVar) {
        getStoriesController().b(pnbVar.a, this.a1, storyItem);
        cm.g3(new gka((Object) this, (Object) pnbVar, (byte) 13), 100L);
    }

    public final void C1(boolean z) {
        hza[] hzaVarArr;
        hza[] hzaVarArr2;
        t7 t7Var;
        un9 un9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        un9 un9Var2;
        int i;
        byte b;
        int i3;
        boolean z5;
        un9 un9Var3;
        int i4;
        int i5;
        boolean z6;
        un9 un9Var4;
        w();
        mxa mxaVar = this.O;
        if (mxaVar != null) {
            mxaVar.j();
        }
        int i6 = 0;
        while (true) {
            hzaVarArr = this.b0;
            if (i6 >= hzaVarArr.length) {
                break;
            }
            hzaVarArr[i6].h.I0();
            i6++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hzaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = cm.M(N0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        gn9 adapter = hzaVarArr[z ? 1 : 0].h.getAdapter();
        gn9 gn9Var = this.S;
        e66 e66Var = this.R;
        if (adapter == gn9Var) {
            e66Var.h(null);
        }
        boolean z7 = this.M0;
        z2b z2bVar = this.f;
        aza azaVar = this.q1;
        a aVar = this.e;
        vza vzaVar = this.y;
        t7 t7Var2 = this.e0;
        int i7 = 100;
        if (z7 && this.L0) {
            hza hzaVar = hzaVarArr[z ? 1 : 0];
            if (hzaVar.f == null) {
                hzaVar.f = new un9();
            }
            hza hzaVar2 = hzaVarArr[z ? 1 : 0];
            un9 un9Var5 = hzaVar2.f;
            yza yzaVar = this.L;
            fza fzaVar = this.a0;
            iza izaVar = this.V;
            iza izaVar2 = this.W;
            iza izaVar3 = this.U;
            if (z) {
                int i8 = hzaVar2.y;
                if (i8 != 0) {
                    un9Var4 = un9Var5;
                    if (i8 != 2 && i8 != 5 && i8 != 6 && (i8 != 7 || azaVar.e0())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i9 = hzaVarArr[z ? 1 : 0].y;
                        if (i9 == 1) {
                            if (izaVar3 != null) {
                                izaVar3.G(obj, false);
                                if (adapter != izaVar3) {
                                    i1(adapter);
                                    hzaVarArr[z ? 1 : 0].h.setAdapter(izaVar3);
                                }
                            }
                        } else if (i9 == 3) {
                            if (izaVar2 != null) {
                                izaVar2.G(obj, false);
                                if (adapter != izaVar2) {
                                    i1(adapter);
                                    hzaVarArr[z ? 1 : 0].h.setAdapter(izaVar2);
                                }
                            }
                        } else if (i9 == 4) {
                            if (izaVar != null) {
                                izaVar.G(obj, false);
                                if (adapter != izaVar) {
                                    i1(adapter);
                                    hzaVarArr[z ? 1 : 0].h.setAdapter(izaVar);
                                }
                            }
                        } else if (i9 == 7) {
                            if (fzaVar != null) {
                                fzaVar.F(obj, false);
                                if (adapter != fzaVar) {
                                    i1(adapter);
                                    hzaVarArr[z ? 1 : 0].h.setAdapter(fzaVar);
                                }
                            }
                        } else if (i9 == 11) {
                            if (yzaVar != null) {
                                yzaVar.E(this.N0, obj);
                                if (adapter != yzaVar) {
                                    i1(adapter);
                                    hzaVarArr[z ? 1 : 0].h.setAdapter(yzaVar);
                                }
                            }
                        } else if (i9 == 15 && vzaVar != null && adapter != vzaVar) {
                            i1(adapter);
                            txa txaVar = hzaVarArr[z ? 1 : 0].h;
                            vzaVar.r = txaVar;
                            txaVar.setAdapter(vzaVar);
                        }
                    }
                }
                this.M0 = false;
                fya fyaVar = this.A0;
                if (fyaVar != null) {
                    fyaVar.g(false);
                }
                this.L0 = false;
                C1(true);
                return;
            }
            un9Var4 = un9Var5;
            if (hzaVar2.h != null) {
                int i10 = hzaVar2.y;
                if (i10 == 1) {
                    if (adapter != izaVar3) {
                        i1(adapter);
                        hzaVarArr[z ? 1 : 0].h.setAdapter(izaVar3);
                    }
                    izaVar3.f();
                } else if (i10 == 3) {
                    if (adapter != izaVar2) {
                        i1(adapter);
                        hzaVarArr[z ? 1 : 0].h.setAdapter(izaVar2);
                    }
                    izaVar2.f();
                } else if (i10 == 4) {
                    if (adapter != izaVar) {
                        i1(adapter);
                        hzaVarArr[z ? 1 : 0].h.setAdapter(izaVar);
                    }
                    izaVar.f();
                } else if (i10 == 7) {
                    if (adapter != fzaVar) {
                        i1(adapter);
                        hzaVarArr[z ? 1 : 0].h.setAdapter(fzaVar);
                    }
                    fzaVar.f();
                } else if (i10 == 11) {
                    if (adapter != yzaVar) {
                        i1(adapter);
                        hzaVarArr[z ? 1 : 0].h.setAdapter(yzaVar);
                    }
                    yzaVar.f();
                }
            }
            hzaVarArr2 = hzaVarArr;
            t7Var = t7Var2;
            un9Var3 = un9Var4;
            b = 4;
            z4 = false;
            z5 = false;
            i3 = 8;
        } else {
            hza hzaVar3 = hzaVarArr[z ? 1 : 0];
            if (hzaVar3.e == null) {
                hzaVar3.e = new un9();
            }
            hza hzaVar4 = hzaVarArr[z ? 1 : 0];
            un9 un9Var6 = hzaVar4.e;
            hzaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i11 = hzaVarArr[z ? 1 : 0].y;
            if (i11 == 8 || y0(i11)) {
                layoutParams.topMargin = cm.M(N0());
            }
            txa txaVar2 = hzaVarArr[z ? 1 : 0].h;
            int paddingLeft = txaVar2.getPaddingLeft();
            hza hzaVar5 = hzaVarArr[z ? 1 : 0];
            hzaVarArr2 = hzaVarArr;
            txa txaVar3 = hzaVar5.h;
            int T = T(hzaVar5.y);
            txaVar3.l3 = T;
            int paddingRight = hzaVarArr2[z ? 1 : 0].h.getPaddingRight();
            txa txaVar4 = hzaVarArr2[z ? 1 : 0].h;
            int S = S(x0());
            txaVar4.m3 = S;
            txaVar2.setPadding(paddingLeft, T, paddingRight, S);
            int i12 = hzaVarArr2[z ? 1 : 0].y;
            int[] iArr = this.d1;
            gn9 gn9Var2 = this.s;
            zya zyaVar = this.I;
            xza xzaVar = this.K;
            View view = this.N;
            rya ryaVar = this.M;
            t7Var = t7Var2;
            b0b[] b0bVarArr = this.g1;
            if (i12 == 0) {
                gn9 gn9Var3 = this.n;
                if (adapter != gn9Var3) {
                    i1(adapter);
                    hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var3);
                }
                int i13 = -cm.M(1.0f);
                layoutParams.rightMargin = i13;
                layoutParams.leftMargin = i13;
                b0b b0bVar = b0bVarArr[0];
                boolean z8 = b0bVar.h && !b0bVar.e.isEmpty();
                i7 = iArr[0];
                hzaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                un9Var = b0bVarArr[0].t;
                z4 = z8;
                z2 = false;
            } else {
                if (i12 == 1) {
                    b0b b0bVar2 = b0bVarArr[1];
                    z3 = b0bVar2.h && !b0bVar2.e.isEmpty();
                    if (adapter != gn9Var2) {
                        i1(adapter);
                        hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var2);
                    }
                } else if (i12 == 2) {
                    b0b b0bVar3 = b0bVarArr[2];
                    z3 = b0bVar3.h && !b0bVar3.e.isEmpty();
                    gn9 gn9Var4 = this.w;
                    if (adapter != gn9Var4) {
                        i1(adapter);
                        hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var4);
                    }
                } else {
                    if (i12 == 3) {
                        gn9 gn9Var5 = this.r;
                        if (adapter != gn9Var5) {
                            i1(adapter);
                            hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var5);
                        }
                    } else if (i12 == 4) {
                        b0b b0bVar4 = b0bVarArr[4];
                        z3 = b0bVar4.h && !b0bVar4.e.isEmpty();
                        gn9 gn9Var6 = this.x;
                        if (adapter != gn9Var6) {
                            i1(adapter);
                            hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var6);
                        }
                    } else {
                        if (i12 == 5) {
                            gn9 gn9Var7 = this.H;
                            if (adapter != gn9Var7) {
                                i1(adapter);
                                hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var7);
                            }
                        } else if (i12 == 15) {
                            if (adapter != vzaVar) {
                                i1(adapter);
                                txa txaVar5 = hzaVarArr2[z ? 1 : 0].h;
                                vzaVar.r = txaVar5;
                                txaVar5.setAdapter(vzaVar);
                            }
                        } else if (i12 == 6) {
                            if (adapter != zyaVar) {
                                i1(adapter);
                                hzaVarArr2[z ? 1 : 0].h.setAdapter(zyaVar);
                            }
                        } else if (i12 == 7) {
                            gn9 gn9Var8 = this.Q;
                            if (adapter != gn9Var8) {
                                i1(adapter);
                                hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var8);
                            }
                        } else if (l0(i12)) {
                            gn9 A1 = A1(hzaVarArr2[z ? 1 : 0].y);
                            if (adapter != A1) {
                                i1(adapter);
                                hzaVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                hzaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            hza hzaVar6 = hzaVarArr2[z ? 1 : 0];
                            if (hzaVar6.y != 9) {
                                e66Var.h(hzaVar6.h);
                            }
                            i7 = iArr[1];
                        } else {
                            int i14 = hzaVarArr2[z ? 1 : 0].y;
                            if (i14 == 10) {
                                gn9 gn9Var9 = this.J;
                                if (adapter != gn9Var9) {
                                    i1(adapter);
                                    hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var9);
                                }
                            } else if (i14 == 11) {
                                if (adapter != xzaVar) {
                                    i1(adapter);
                                    hzaVarArr2[z ? 1 : 0].h.setAdapter(xzaVar);
                                    e66 e66Var2 = xzaVar.w;
                                    txa txaVar6 = hzaVarArr2[z ? 1 : 0].h;
                                    xzaVar.s = txaVar6;
                                    e66Var2.h(txaVar6);
                                }
                                un9Var = xzaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i14 == 12) {
                                if (adapter != null) {
                                    i1(adapter);
                                    hzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (ryaVar.getParent() != hzaVarArr2[z ? 1 : 0]) {
                                    cm.E2(ryaVar);
                                    hzaVarArr2[z ? 1 : 0].addView(ryaVar, zdf.d(-1, -1.0f, v18.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    p1(cm.M(56.0f) + this.R1, ryaVar);
                                }
                            } else if (i14 == 13) {
                                if (adapter != null) {
                                    i1(adapter);
                                    hzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != hzaVarArr2[z ? 1 : 0]) {
                                    cm.E2(view);
                                    hzaVarArr2[z ? 1 : 0].addView(view);
                                    p1(this.R1, view);
                                }
                            } else if (i14 == 14) {
                                if (adapter != null) {
                                    i1(adapter);
                                    hzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (mxaVar != null && mxaVar.getParent() != hzaVarArr2[z ? 1 : 0]) {
                                    cm.E2(mxaVar);
                                    hzaVarArr2[z ? 1 : 0].addView(mxaVar);
                                    hzaVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        un9Var = un9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    un9Var = un9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                un9Var = un9Var6;
                z2 = true;
            }
            M1(hzaVarArr2[z ? 1 : 0]);
            if (z2) {
                hzaVarArr2[z ? 1 : 0].h.setSections(false);
                un9Var2 = un9Var;
            } else {
                txa txaVar7 = hzaVarArr2[z ? 1 : 0].h;
                txaVar7.getClass();
                un9Var2 = un9Var;
                m7c.l(txaVar7, 20, j6c.c6, txaVar7.r2);
                txaVar7.X2 = false;
                txaVar7.L2 = null;
                txaVar7.M2 = null;
                txaVar7.P2 = 0.0f;
                txaVar7.Q2 = null;
                txaVar7.R2 = null;
                txaVar7.N2 = null;
                nm9 nm9Var = txaVar7.K2;
                if (nm9Var != null) {
                    txaVar7.v0(nm9Var);
                    txaVar7.K2 = null;
                }
                ul0 ul0Var = txaVar7.V2;
                if (ul0Var != null) {
                    txaVar7.v0(ul0Var);
                    txaVar7.V2 = null;
                }
            }
            L1(hzaVarArr2[z ? 1 : 0]);
            hza hzaVar7 = hzaVarArr2[z ? 1 : 0];
            int i15 = hzaVar7.y;
            txa txaVar8 = hzaVar7.h;
            if (i15 == 11) {
                txaVar8.setItemAnimator(hzaVar7.d);
            } else {
                txaVar8.setItemAnimator(null);
                if (xzaVar != null && hzaVarArr2[z ? 1 : 0].h == xzaVar.s) {
                    e66 e66Var3 = xzaVar.w;
                    xzaVar.s = null;
                    e66Var3.h(null);
                }
            }
            if (ryaVar != null && hzaVarArr2[z ? 1 : 0].y != 12 && ryaVar.getParent() == hzaVarArr2[z ? 1 : 0]) {
                ryaVar.a.onRemoveFromParent();
                hzaVarArr2[z ? 1 : 0].removeView(ryaVar);
            }
            if (view != null && hzaVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                hza hzaVar8 = hzaVarArr2[z ? 1 : 0];
                if (parent == hzaVar8) {
                    hzaVar8.removeView(view);
                }
            }
            if (mxaVar != null && hzaVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = mxaVar.getParent();
                hza hzaVar9 = hzaVarArr2[z ? 1 : 0];
                if (parent2 == hzaVar9) {
                    hzaVar9.removeView(mxaVar);
                }
            }
            int i16 = hzaVarArr2[z ? 1 : 0].y;
            if (i16 != 0 && i16 != 11 && !l0(i16) && (i4 = hzaVarArr2[z ? 1 : 0].y) != 2 && i4 != 5 && i4 != 6 && ((i4 != 7 || azaVar.e0()) && (i5 = hzaVarArr2[z ? 1 : 0].y) != 10 && i5 != 13 && i5 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (!(z2bVar != null ? z2bVar.Q : aVar.r0)) {
                            if (q()) {
                                this.o0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                setSearchItemVisibility(x0() ? 8 : 4);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.f0 = V(f);
                            O1(1.0f - f);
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
                            setSearchItemVisibility(x0() ? 8 : 4);
                            this.f0 = 0.0f;
                        }
                    }
                }
                K1(z6);
            } else if (z) {
                this.o0 = (byte) 2;
            } else {
                this.o0 = (byte) 0;
                if (t7Var != null) {
                    setSearchItemVisibility((x0() || this.M0) ? 8 : 4);
                }
            }
            int i17 = hzaVarArr2[z ? 1 : 0].y;
            if (i17 == 6) {
                if (!zyaVar.e && !zyaVar.h && zyaVar.d.isEmpty()) {
                    zyaVar.E(0L);
                }
            } else if (i17 != 7) {
                if (l0(i17)) {
                    j0b A12 = A1(hzaVarArr2[z ? 1 : 0].y);
                    if (A12 != null) {
                        onb onbVar = A12.s;
                        A12.Q();
                        hzaVarArr2[z ? 1 : 0].r.e(onbVar != null && (onbVar.k() || (e0() && onbVar.g() > 0)), z);
                        z4 = (onbVar == null || onbVar.g() <= 0 || v0()) ? false : true;
                    }
                } else {
                    int i18 = hzaVarArr2[z ? 1 : 0].y;
                    if (i18 != 10 && i18 != 11 && i18 != 12 && i18 != 13 && i18 != 14) {
                        if (i18 == 15) {
                            i18 = 8;
                        }
                        b0b b0bVar5 = b0bVarArr[i18];
                        if (!b0bVar5.g && !b0bVar5.i[0] && b0bVar5.a.isEmpty()) {
                            b0bVarArr[i18].g = true;
                            gn9Var2.f();
                            if (i18 == 0) {
                                byte b2 = b0bVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.i1;
                                eVar.getMediaDataController().Q0(this.a1, 50, 0, 0, i, this.d, 1, eVar.getClassGuid(), b0bVarArr[i].p, null, null);
                            }
                            i = i18;
                            e eVar2 = this.i1;
                            eVar2.getMediaDataController().Q0(this.a1, 50, 0, 0, i, this.d, 1, eVar2.getClassGuid(), b0bVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i19 = hzaVarArr2[z ? 1 : 0].y;
            if (i19 == 8 || y0(i19)) {
                b = 4;
                hza hzaVar10 = hzaVarArr2[z ? 1 : 0];
                dya dyaVar = hzaVar10.r;
                boolean y0 = y0(hzaVar10.y);
                int x1 = x1(hzaVarArr2[z ? 1 : 0].y);
                xf0 xf0Var = dyaVar.b;
                f71 f71Var = dyaVar.f;
                xf0Var.setVisibility((y0 || w0() || n0()) ? 8 : 0);
                if (y0) {
                    f71Var.setVisibility(0);
                    f71Var.h(on6.M0(2131744329, null), false);
                    i3 = 8;
                } else if (w0()) {
                    i3 = 8;
                    f71Var.setVisibility(8);
                } else {
                    i3 = 8;
                    dyaVar.setStickerType(11);
                    f71Var.setVisibility(!v0() ? 0 : 8);
                    f71Var.h(g(), false);
                }
                h7b h7bVar = dyaVar.d;
                if (y0) {
                    h7bVar.setText(on6.M0(2131744307, null));
                    dyaVar.e.setText(on6.M0(2131744308, null));
                } else {
                    h7bVar.setText(on6.M0(!v0() ? x0() ? 2131747786 : 2131747757 : 2131747814, null));
                    dyaVar.e.setText(x0() ? on6.M0(2131747758, null) : "");
                }
                f71Var.setOnClickListener(new l99(this, y0, x1, (byte) 1));
            } else {
                hza hzaVar11 = hzaVarArr2[z ? 1 : 0];
                if (hzaVar11.y == 9) {
                    if (w0()) {
                        hzaVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        hzaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        hzaVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        hzaVarArr2[z ? 1 : 0].r.setStickerType(11);
                        hzaVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        hzaVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    hzaVarArr2[z ? 1 : 0].r.d.setText(on6.M0(2131747856, null));
                    hzaVarArr2[z ? 1 : 0].r.e.setText(x0() ? on6.M0(2131747857, null) : "");
                    b = 4;
                    hzaVarArr2[z ? 1 : 0].r.f.setOnClickListener(new qwa(this, b));
                    i3 = 8;
                } else {
                    b = 4;
                    hzaVar11.r.b.setVisibility(0);
                    hzaVarArr2[z ? 1 : 0].r.setStickerType(1);
                    hzaVarArr2[z ? 1 : 0].r.d.setText(on6.M0(2131747777, null));
                    hzaVarArr2[z ? 1 : 0].r.e.setText(on6.M0(2131745411, null));
                    i3 = 8;
                    hzaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            }
            z5 = false;
            hzaVarArr2[z ? 1 : 0].h.setVisibility(0);
            un9Var3 = un9Var2;
        }
        int i20 = i7;
        hza hzaVar12 = hzaVarArr2[z ? 1 : 0];
        hzaVar12.b = z4;
        G1(hzaVar12, z5);
        hzaVarArr2[z ? 1 : 0].s.x1(i20);
        hzaVarArr2[z ? 1 : 0].h.e0();
        if (un9Var3 != null) {
            hzaVarArr2[z ? 1 : 0].h.setRecycledViewPool(un9Var3);
        }
        if (this.o0 == 2) {
            if (z2bVar != null ? z2bVar.Q : aVar.r0) {
                this.q0 = true;
                if (z2bVar != null) {
                    z2bVar.w(true);
                } else {
                    aVar.r(true);
                }
                this.o0 = (byte) 0;
                this.f0 = 0.0f;
                if (t7Var != null) {
                    setSearchItemVisibility(x0() ? i3 : b);
                }
                K1(false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D() {
        AnimatorSet animatorSet;
        if (!this.X0) {
            return false;
        }
        boolean z = this.Z0;
        hza[] hzaVarArr = this.b0;
        if (!z) {
            if (Math.abs(hzaVarArr[1].getTranslationX()) < 1.0f) {
                hzaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.Y0 ? -1 : 1));
                hzaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.W0;
                if (animatorSet != null) {
                }
                this.X0 = false;
            }
            Y0(getTabProgress());
            return this.X0;
        }
        if (Math.abs(hzaVarArr[0].getTranslationX()) < 1.0f) {
            hzaVarArr[0].setTranslationX(0.0f);
            hzaVarArr[1].setTranslationX(hzaVarArr[0].getMeasuredWidth() * (this.Y0 ? 1 : -1));
            animatorSet = this.W0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.W0 = null;
            }
            this.X0 = false;
        }
        Y0(getTabProgress());
        return this.X0;
    }

    public final /* synthetic */ void D0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.a1, str, new tv9(this, storyItem, (byte) 9));
    }

    public final void D1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.v1) {
            return;
        }
        if (c8Var2.getCheckView().a.q || !c8Var.getCheckView().a.q) {
            c8Var.setChecked(!c8Var.getCheckView().a.q);
            runnable.run();
        } else {
            float f = -this.f1;
            this.f1 = f;
            cm.D3(f, c8Var, null);
        }
    }

    public final boolean E(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.p1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.Q0;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.R0 = 0;
        O0(sparseArrayArr[0]);
        lxa lxaVar = this.N;
        if (lxaVar != null) {
            lxaVar.h();
            lxaVar.j();
        }
        q1(false);
        N1(z);
        xza xzaVar = this.K;
        if (xzaVar != null) {
            xzaVar.x.clear();
        }
        return true;
    }

    public final void E0(HashSet hashSet, TL_stories.StoryItem storyItem, y56 y56Var, pnb pnbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(pnbVar.a));
        long j = this.a1;
        if (contains) {
            getStoriesController().b(pnbVar.a, j, storyItem);
            a0 = on6.a0(null, null, 2131744255, pnbVar.b);
        } else {
            vnb storiesController = getStoriesController();
            int i = pnbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = on6.a0(null, null, 2131744015, pnbVar.b);
        }
        d51.b0(this.i1).Q(R.raw.contact_check, 36, cm.V2(a0)).j();
        y56Var.v();
    }

    public final void E1() {
        if (this.f == null) {
            try {
                int c0 = c0(j6c.s8);
                int c02 = c0(j6c.t8);
                if (c0 == this.f2 && c02 == this.g2) {
                    return;
                }
                this.f2 = c0;
                this.g2 = c02;
                t7[] t7VarArr = {this.l0, this.k0, this.m0, this.n0, this.c0};
                for (int i = 0; i < 5; i++) {
                    t7 t7Var = t7VarArr[i];
                    if (t7Var != null) {
                        t7Var.setIconColor(c0);
                        if (t7Var.getBackground() != null) {
                            j6c.F1(t7Var.getBackground(), c02, true);
                        }
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final t7 F(Context context, int i, int i3, String str) {
        t7 t7Var;
        z2b z2bVar = this.f;
        if (z2bVar != null) {
            t7Var = z2bVar.z().a(i, i3);
        } else {
            int i4 = j6c.t8;
            int c0 = c0(i4);
            int i5 = j6c.s8;
            t7 t7Var2 = new t7(context, null, c0, c0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(t7Var2, new LinearLayout.LayoutParams(cm.M(54.0f), -1));
            this.E0.add(t7Var2);
            ei9 iconView = t7Var2.getIconView();
            f6c f6cVar = this.s1;
            if (iconView != null) {
                m7c.s(t7Var2.getIconView(), i5, f6cVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                i7c M = m7c.M(i4);
                t7Var2.setBackground(background);
                m7c.j(t7Var2, background, null, M, f6cVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final /* synthetic */ void F0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.a1, storyItem);
    }

    public final void F1() {
        txa txaVar;
        int i = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i >= hzaVarArr.length) {
                g0b g0bVar = this.n;
                if (g0bVar != null) {
                    g0bVar.f();
                }
                zza zzaVar = this.s;
                if (zzaVar != null) {
                    zzaVar.f();
                }
                zza zzaVar2 = this.w;
                if (zzaVar2 != null) {
                    zzaVar2.f();
                }
                a0b a0bVar = this.r;
                if (a0bVar != null) {
                    a0bVar.X(false);
                }
                zza zzaVar3 = this.x;
                if (zzaVar3 != null) {
                    zzaVar3.f();
                }
                vza vzaVar = this.y;
                if (vzaVar != null) {
                    vzaVar.f();
                }
                bza bzaVar = this.H;
                if (bzaVar != null) {
                    bzaVar.f();
                }
                tya tyaVar = this.S;
                if (tyaVar != null) {
                    tyaVar.f();
                }
                Iterator it = this.a2.values().iterator();
                while (it.hasNext()) {
                    ((l0b) it.next()).c.f();
                }
                return;
            }
            hza hzaVar = hzaVarArr[i];
            if (hzaVar != null && (txaVar = hzaVar.h) != null && txaVar.g0()) {
                post(new pwa(this, (byte) 14));
                return;
            }
            i++;
        }
    }

    public final void G0(int i, TL_stories.StoryItem storyItem, String str) {
        e59 e59Var = new e59((Object) this, i, (Object) storyItem, (byte) 11);
        vnb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.a1, arrayList);
        d51.b0(this.i1).K(R.raw.chats_archived, cm.V2(on6.G(1, "StoryRemovedFromAlbumTitle", str)), on6.M0(2131743407, null), e59Var).j();
    }

    public final void G1(hza hzaVar, boolean z) {
        boolean z2 = hzaVar.b && this.a && !hzaVar.e();
        im9 fastScroll = hzaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = hzaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            hzaVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<im9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new ro4(fastScroll));
                hzaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<im9, Float>) property, fastScroll.getAlpha(), 1.0f);
            hzaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public boolean H() {
        return this instanceof vp5;
    }

    public final /* synthetic */ void H0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.a1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        d51.b0(this.i1).G(R.raw.chats_archived, 5000, on6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void H1() {
        t7 t7Var = this.k0;
        if (t7Var != null) {
            boolean z = this.i1.getMessagesController().E2(this.a1) || f0();
            t7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (t7Var.getBackground() != null) {
                    t7Var.setBackground(null);
                }
            } else if (t7Var.getBackground() == null) {
                int i = j6c.t8;
                w2a c0 = j6c.c0(c0(i), 5, -1);
                i7c M = m7c.M(i);
                t7Var.setBackground(c0);
                m7c.j(t7Var, c0, null, M, this.s1);
            }
        }
    }

    public final void I() {
        mxa mxaVar = this.O;
        if (mxaVar != null && mxaVar.h()) {
            aa9 currentPage = mxaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            mxaVar.m(false, false);
        }
        pxa pxaVar = this.P;
        if (pxaVar == null || !pxaVar.f) {
            return;
        }
        v1(false);
    }

    public final /* synthetic */ void I0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void I1() {
        mxa mxaVar = this.O;
        if (mxaVar != null) {
            int M = cm.M(48.0f) + this.R1;
            ep3 ep3Var = this.G0;
            mxaVar.setPaddingTop(M + (ep3Var != null ? (int) ep3Var.c(cm.M(7.0f)) : 0));
        }
    }

    public final boolean J(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        hza[] hzaVarArr = this.b0;
        motionEvent.offsetLocation(x - hzaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - hzaVarArr[0].getY()) - hzaVarArr[0].h.getFastScroll().getY());
        return hzaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void J0(int i, long j) {
        knb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        pnb pnbVar = (pnb) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = ep7.s1(i3).j1(A.b);
        tL_deleteAlbum.album_id = pnbVar.a;
        ConnectionsManager.getInstance(i3).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final boolean K(int i) {
        b0b[] b0bVarArr = this.h1.n;
        if (b0bVarArr == null) {
            return false;
        }
        b0b[] b0bVarArr2 = this.g1;
        if (i == 0) {
            b0b b0bVar = b0bVarArr2[i];
            if (!b0bVar.h) {
                int[] iArr = b0bVar.f;
                int[] iArr2 = b0bVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = b0bVarArr2[i].f;
            int[] iArr4 = b0bVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        b0bVarArr2[i].a.addAll(b0bVarArr[i].a);
        b0bVarArr2[i].c.addAll(b0bVarArr[i].c);
        for (Map.Entry entry : b0bVarArr[i].d.entrySet()) {
            b0bVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            b0bVarArr2[i].b[i3] = b0bVarArr[i].b[i3].clone();
            b0b b0bVar2 = b0bVarArr2[i];
            int[] iArr5 = b0bVar2.j;
            b0b b0bVar3 = b0bVarArr[i];
            iArr5[i3] = b0bVar3.j[i3];
            b0bVar2.i[i3] = b0bVar3.i[i3];
        }
        b0bVarArr2[i].e.addAll(b0bVarArr[i].e);
        return !b0bVarArr[i].a.isEmpty();
    }

    public final void K0(int i, String str, long j) {
        knb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((pnb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = ep7.s1(i3).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(tL_updateAlbum, null);
        A.g(true);
    }

    public final void K1(boolean z) {
        mxa mxaVar;
        pxa pxaVar;
        B(true, true);
        ei9 ei9Var = this.j0;
        if (ei9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((mxaVar = this.O) == null || !mxaVar.h()) && ((pxaVar = this.P) == null || !pxaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        ei9Var.setAlpha(f);
        if (z) {
            m(U(1.0f) > 0.5f);
        } else if (this.o0 == 2) {
            m(this.g0 > 0.1f);
        } else {
            m(this.f0 < 0.1f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v4 */
    public final boolean L(int i, kza kzaVar) {
        final ?? r14;
        kza kzaVar2;
        kza kzaVar3;
        onb onbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        lxa lxaVar;
        ?? r13;
        String str;
        c8 c8Var;
        boolean z;
        kza kzaVar4;
        c8 c8Var2;
        c8 c8Var3;
        l0b z1;
        boolean l0 = l0(i);
        e eVar = this.i1;
        int currentAccount = eVar.getCurrentAccount();
        ep7 s1 = ep7.s1(currentAccount);
        long j = this.a1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b = 3;
        byte b2 = 2;
        byte b3 = 0;
        if (y0(i) && h && (z1 = z1(i)) != null) {
            int i3 = z1.b;
            kzaVar.x1(R.drawable.menu_add_stories, new uwa(this, i3, b3), on6.M0(2131744322, null), false, true);
            h(kzaVar, eVar, this.a1, i3);
            kzaVar.x1(R.drawable.tabs_reorder, new uwa(this, i3, b2), on6.M0(2131744314, null), false, true);
            kzaVar.x1(R.drawable.msg_delete, new uwa(this, i3, b), on6.M0(2131744320, null), true, true);
            kzaVar.A0();
            i(kzaVar);
            return true;
        }
        byte b4 = 13;
        byte b5 = 5;
        byte b6 = 8;
        if (i == 14) {
            mxa mxaVar = this.O;
            if (mxaVar != null) {
                aa9 currentPage = mxaVar.getCurrentPage();
                reb rebVar = currentPage == null ? null : currentPage.e;
                if (rebVar != null) {
                    long j3 = mxaVar.c;
                    int i4 = mxaVar.b;
                    boolean w = j3 == ztc.h(i4).e() ? true : j3 >= 0 ? false : dg2.w(5, ep7.s1(i4).M0(Long.valueOf(-j3)));
                    Runnable[] runnableArr = new Runnable[1];
                    byte b7 = 12;
                    if (rebVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = kzaVar.x1(R.drawable.menu_sort_value, new gka(rebVar, runnableArr, b7), on6.M0(2131750122, null), false, false);
                        z = true;
                    }
                    if (mxaVar.b()) {
                        kzaVar.x1(R.drawable.menu_folder_add, new pwa(this, b7), on6.M0(2131750023, str), false, true);
                        z = true;
                    }
                    if (mxaVar.e.h()) {
                        if (!rebVar.i().isEmpty() || currentPage.d) {
                            kzaVar.x1(R.drawable.tabs_reorder, new pwa(this, b4), on6.M0(2131749957, str), false, true);
                            kzaVar4 = kzaVar;
                        } else {
                            kzaVar4 = kzaVar;
                        }
                        z = true;
                    } else {
                        kzaVar4 = kzaVar;
                    }
                    if (z) {
                        kzaVar4.A0();
                    }
                    c8 E0 = kzaVar4.E0(on6.M0(2131750120, str));
                    c8 E02 = kzaVar4.E0(on6.M0(2131750124, str));
                    c8 E03 = kzaVar4.E0(on6.M0(2131750119, str));
                    c8 E04 = kzaVar4.E0(on6.M0(2131750121, str));
                    if (w) {
                        kzaVar4.A0();
                        c8 E05 = kzaVar4.E0(on6.M0(2131750126, str));
                        c8Var3 = kzaVar4.E0(on6.M0(2131750125, str));
                        c8Var2 = E05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    reb rebVar2 = rebVar;
                    zia ziaVar = new zia(c8Var, rebVar2, E0, E02, E03, E04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = ziaVar;
                    ziaVar.run();
                    ea9.l(E0, rebVar2, runnableArr[0], 1);
                    ea9.l(E02, rebVar2, runnableArr[0], 2);
                    ea9.l(E03, rebVar2, runnableArr[0], 4);
                    ea9.l(E04, rebVar2, runnableArr[0], 8);
                    if (w) {
                        ea9.l(c8Var4, rebVar2, runnableArr[0], 256);
                        ea9.l(c8Var5, rebVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (lxaVar = this.N) == null) {
            byte b8 = 11;
            if (i == 11) {
                kzaVar.x1(R.drawable.msg_discussion, new pwa(this, (byte) 9), on6.M0(2131745468, null), false, true);
                kzaVar.A0();
                kzaVar.x1(R.drawable.msg_home, new pwa(this, (byte) 10), on6.M0(2131754383, null), false, true);
                kzaVar.x1(R.drawable.msg_delete, new pwa(this, b8), on6.M0(2131751549, null), false, true);
                return true;
            }
            if ((i == 8 || y0(i)) && h) {
                r14 = 1;
                kzaVar2 = kzaVar;
                kzaVar2.x1(R.drawable.menu_album_add, new pwa(this, (byte) 3), on6.M0(2131744331, null), false, true);
                kzaVar2.A0();
            } else {
                kzaVar2 = kzaVar;
                r14 = 1;
            }
            i(kzaVar2);
            if (gl3.B(j)) {
                return r14;
            }
            if (X1 != null && X1.bot) {
                return r14;
            }
            kzaVar2.x1(R.drawable.msg_calendar2, new uwa(this, i, r14), on6.M0(2131752617, null), false, true);
            if (this.U0 == null || x0() || (M0 = ep7.s1(currentAccount).M0(Long.valueOf(this.U0.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                kzaVar3 = kzaVar;
            } else {
                kzaVar3 = kzaVar;
                kzaVar3.x1(R.drawable.msg_archive, new pwa(this, (byte) 4), on6.M0(2131747416, null), false, true);
            }
            b0b[] b0bVarArr = this.g1;
            if (!l0) {
                b0b b0bVar = b0bVarArr[0];
                if (!b0bVar.s || !b0bVar.r) {
                    boolean[] zArr = b0bVar.i;
                    if (zArr[0] && zArr[r14] && b0bVar.l) {
                        return r14;
                    }
                }
            }
            kzaVar3.A0();
            final c8 E06 = kzaVar3.E0(on6.M0(2131748335, null));
            final c8 E07 = kzaVar3.E0(on6.M0(2131748334, null));
            if (!l0) {
                final byte b9 = 0;
                byte b10 = b0bVarArr[0].q;
                E06.setChecked((b10 == 0 || b10 == r14) ? r14 : false);
                byte b11 = b0bVarArr[0].q;
                E07.setChecked((b11 == 0 || b11 == 2) ? r14 : false);
                E06.setOnClickListener(new View.OnClickListener(this) { // from class: wwa
                    public final /* synthetic */ m0b b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b12 = b9;
                        final c8 c8Var6 = E07;
                        final c8 c8Var7 = E06;
                        final m0b m0bVar = this.b;
                        switch (b12) {
                            case 0:
                                final byte b13 = 1;
                                m0bVar.D1(c8Var7, c8Var6, new Runnable() { // from class: zwa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b14 = b13;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        m0b m0bVar2 = m0bVar;
                                        switch (b14) {
                                            case 0:
                                                m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                m0bVar2.y();
                                                break;
                                            default:
                                                m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                m0bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b14 = 0;
                                m0bVar.D1(c8Var7, c8Var6, new Runnable() { // from class: zwa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b142 = b14;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        m0b m0bVar2 = m0bVar;
                                        switch (b142) {
                                            case 0:
                                                m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                m0bVar2.y();
                                                break;
                                            default:
                                                m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                m0bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                E07.setOnClickListener(new View.OnClickListener(this) { // from class: wwa
                    public final /* synthetic */ m0b b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b12 = r14;
                        final c8 c8Var6 = E06;
                        final c8 c8Var7 = E07;
                        final m0b m0bVar = this.b;
                        switch (b12) {
                            case 0:
                                final byte b13 = 1;
                                m0bVar.D1(c8Var7, c8Var6, new Runnable() { // from class: zwa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b142 = b13;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        m0b m0bVar2 = m0bVar;
                                        switch (b142) {
                                            case 0:
                                                m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                m0bVar2.y();
                                                break;
                                            default:
                                                m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                m0bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b14 = 0;
                                m0bVar.D1(c8Var7, c8Var6, new Runnable() { // from class: zwa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b142 = b14;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        m0b m0bVar2 = m0bVar;
                                        switch (b142) {
                                            case 0:
                                                m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                m0bVar2.y();
                                                break;
                                            default:
                                                m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                m0bVar2.y();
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
            final j0b A1 = A1(i);
            if (A1 != null && (onbVar = A1.s) != null) {
                E06.setChecked(onbVar.n);
                E07.setChecked(A1.s.o);
            }
            final byte b12 = 0;
            E06.setOnClickListener(new View.OnClickListener(this) { // from class: vwa
                public final /* synthetic */ m0b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b13 = b12;
                    final j0b j0bVar = A1;
                    final c8 c8Var6 = E07;
                    final c8 c8Var7 = E06;
                    m0b m0bVar = this.b;
                    switch (b13) {
                        case 0:
                            final byte b14 = 0;
                            m0bVar.D1(c8Var7, c8Var6, new Runnable() { // from class: xwa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    onb onbVar2;
                                    onb onbVar3;
                                    byte b15 = b14;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    j0b j0bVar2 = j0bVar;
                                    switch (b15) {
                                        case 0:
                                            if (j0bVar2 != null && (onbVar2 = j0bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                onbVar2.n = z2;
                                                onbVar2.o = z3;
                                                onbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j0bVar2 != null && (onbVar3 = j0bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                onbVar3.n = z4;
                                                onbVar3.o = z5;
                                                onbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b15 = 1;
                            m0bVar.D1(c8Var7, c8Var6, new Runnable() { // from class: xwa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    onb onbVar2;
                                    onb onbVar3;
                                    byte b152 = b15;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    j0b j0bVar2 = j0bVar;
                                    switch (b152) {
                                        case 0:
                                            if (j0bVar2 != null && (onbVar2 = j0bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                onbVar2.n = z2;
                                                onbVar2.o = z3;
                                                onbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j0bVar2 != null && (onbVar3 = j0bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                onbVar3.n = z4;
                                                onbVar3.o = z5;
                                                onbVar3.d(true);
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
            final byte b13 = 1;
            E07.setOnClickListener(new View.OnClickListener(this) { // from class: vwa
                public final /* synthetic */ m0b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b132 = b13;
                    final j0b j0bVar = A1;
                    final c8 c8Var6 = E06;
                    final c8 c8Var7 = E07;
                    m0b m0bVar = this.b;
                    switch (b132) {
                        case 0:
                            final byte b14 = 0;
                            m0bVar.D1(c8Var7, c8Var6, new Runnable() { // from class: xwa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    onb onbVar2;
                                    onb onbVar3;
                                    byte b152 = b14;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    j0b j0bVar2 = j0bVar;
                                    switch (b152) {
                                        case 0:
                                            if (j0bVar2 != null && (onbVar2 = j0bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                onbVar2.n = z2;
                                                onbVar2.o = z3;
                                                onbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j0bVar2 != null && (onbVar3 = j0bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                onbVar3.n = z4;
                                                onbVar3.o = z5;
                                                onbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b15 = 1;
                            m0bVar.D1(c8Var7, c8Var6, new Runnable() { // from class: xwa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    onb onbVar2;
                                    onb onbVar3;
                                    byte b152 = b15;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    j0b j0bVar2 = j0bVar;
                                    switch (b152) {
                                        case 0:
                                            if (j0bVar2 != null && (onbVar2 = j0bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                onbVar2.n = z2;
                                                onbVar2.o = z3;
                                                onbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j0bVar2 != null && (onbVar3 = j0bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                onbVar3.n = z4;
                                                onbVar3.o = z5;
                                                onbVar3.d(true);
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
        int itemsCount = lxaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().q4.C2.f()) {
            String M02 = on6.M0(2131746323, null);
            pwa pwaVar = new pwa(this, b5);
            r13 = 0;
            kzaVar.x1(R.drawable.msg_addbot, pwaVar, M02, false, true);
        } else {
            r13 = 0;
        }
        if (itemsCount > 1 && !lxaVar.d()) {
            kzaVar.x1(R.drawable.tabs_reorder, new pwa(this, (byte) 6), on6.M0(2131746296, r13), false, true);
        }
        if (itemsCount > 0) {
            kzaVar.x1(R.drawable.msg_select, new pwa(this, (byte) 7), on6.M0(lxaVar.d() ? 2131746294 : 2131746295, r13), false, true);
        }
        if (!TextUtils.isEmpty(lxaVar.getCurrentLang())) {
            kzaVar.x1(R.drawable.msg_delete, new pwa(this, b6), on6.a0(r13, r13, 2131746297, rmc.F0(lxaVar.getCurrentLang(), r13, r13, false)), true, true);
            return true;
        }
        return true;
    }

    public final void L0(boolean z) {
        long j = this.d;
        if (j != 0 || v0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i3 = h2[i];
            b0b[] b0bVarArr = this.g1;
            if (b0bVarArr[i3].h && !z) {
                return;
            }
            long j3 = this.a1;
            if (gl3.B(j3)) {
                return;
            }
            b0bVarArr[i3].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i3 == 0) {
                byte b2 = b0bVarArr[i3].q;
                if (b2 == 1) {
                    tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                } else if (b2 == 2) {
                    tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterVideo();
                } else {
                    tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                }
            } else if (i3 == 1) {
                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterDocument();
            } else if (i3 == 2) {
                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
            } else {
                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterMusic();
            }
            tL_messages_getSearchResultsPositions.limit = 100;
            e eVar = this.i1;
            tL_messages_getSearchResultsPositions.peer = eVar.getMessagesController().j1(j3);
            if (j != 0 && eVar.getUserConfig().e() == j3) {
                tL_messages_getSearchResultsPositions.flags |= 4;
                tL_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().j1(j);
            }
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new xz6(this, b0bVarArr[i3].p, i3, b)), eVar.getClassGuid());
        }
    }

    public final void L1(hza hzaVar) {
        boolean g1 = hzaVar.h.g1();
        byte b = 15;
        if (this.N1 != null) {
            if (g1) {
                hzaVar.h.setSectionsDrawBackground(false);
                txa txaVar = hzaVar.h;
                txaVar.setSectionsBackgroundDrawer(new g8a((Object) this, (Object) txaVar, (byte) 7));
            }
            hzaVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                hzaVar.h.setSectionsDrawBackground(this.Q1);
            }
            hzaVar.setDrawPageBackground((!this.Q1 || g1 || hzaVar.y == 15) ? false : true);
        }
        if (hzaVar.y != 15) {
            hzaVar.setClipToOutline(false);
            hzaVar.setBackground(null);
            hzaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = hzaVar.S;
        if (drawable == null) {
            drawable = hzaVar.getBackground();
        }
        Drawable d = f29.d(drawable, this.i1.getCurrentAccount(), this.a1, j6c.I.o());
        if (this.Q1) {
            hzaVar.setBackground(null);
            hzaVar.setClipToOutline(false);
            hzaVar.setWallpaper(d);
        } else {
            hzaVar.setWallpaper(null);
            hzaVar.setBackground(d);
            hzaVar.setOutlineProvider(new tj(b));
            hzaVar.setClipToOutline(true);
        }
    }

    public final void M(int i, bn9 bn9Var, boolean z) {
        mza mzaVar;
        ArrayList arrayList = this.g1[i].e;
        int K0 = ((ug6) bn9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    mzaVar = null;
                    break;
                } else {
                    if (K0 <= ((mza) arrayList.get(i3)).b) {
                        mzaVar = (mza) arrayList.get(i3);
                        break;
                    }
                    i3++;
                }
            }
            if (mzaVar == null) {
                mzaVar = (mza) y40.g(1, arrayList);
            }
            if (mzaVar != null) {
                A0(i, mzaVar.d, mzaVar.b + 1, z);
            }
        }
    }

    public final void M0(int i) {
        int i3;
        int i4 = 2;
        b0b[] b0bVarArr = this.g1;
        if (i == 0) {
            byte b = b0bVarArr[0].q;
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
        b0bVarArr[i].g = true;
        e eVar = this.i1;
        eVar.getMediaDataController().Q0(this.a1, 50, 0, b0bVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), b0bVarArr[i].p, null, null);
    }

    public final void M1(hza hzaVar) {
        int i = hzaVar.y;
        boolean z = i == 0 || l0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = zdf.d(-1, -1.0f, v18.D1, f, f2, f3, f3);
        d.topMargin = X(hzaVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = hzaVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        hzaVar.n.setLayoutParams(d);
    }

    public final void N(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (cm.R1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
                this.r0.setTextSize(20);
            } else {
                this.r0.setTextSize(18);
            }
        }
        if (i == 0) {
            this.n.f();
        }
    }

    public int N0() {
        return 0;
    }

    public final void N1(boolean z) {
        int i = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i >= hzaVarArr.length) {
                return;
            }
            int childCount = hzaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = hzaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof jwa) {
                    ((jwa) childAt).b(false, z);
                } else if (childAt instanceof p0b) {
                    ((p0b) childAt).j(false, z);
                } else if (childAt instanceof mwa) {
                    ((mwa) childAt).f(false, z);
                } else if (childAt instanceof fwa) {
                    ((fwa) childAt).e(false, z);
                } else if (childAt instanceof r03) {
                    ((r03) childAt).c(false, z);
                } else if (childAt instanceof yk3) {
                    ((yk3) childAt).b0(false, z);
                }
            }
            i++;
        }
    }

    public final String O(boolean z) {
        int i;
        int i3;
        TLRPC.MessageMedia messageMedia;
        lxa lxaVar;
        if (!n0()) {
            return on6.M0(2131752992, null);
        }
        if (z && (lxaVar = this.N) != null) {
            return lxaVar.getBotPreviewsSubtitle();
        }
        tya tyaVar = this.S;
        if (tyaVar == null || tyaVar.s == null) {
            i = 0;
            i3 = 0;
        } else {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < tyaVar.s.i.size(); i4++) {
                ug7 ug7Var = (ug7) tyaVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = ug7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (ug7.P4(messageMedia.document)) {
                        i3++;
                    } else if (ug7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i3 == 0) {
            return on6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(on6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(on6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void O1(float f) {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[1];
        float f2 = 0.0f;
        if (hzaVar != null && hzaVar.y == 11) {
            f2 = 0.0f + f;
        }
        hza hzaVar2 = hzaVarArr[0];
        if (hzaVar2 != null && hzaVar2.y == 11) {
            f2 += 1.0f - f;
        }
        t7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        t7Var.setScaleX(f3);
        t7Var.setScaleY(f3);
        t7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final hza P(int i) {
        int i3 = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i3 >= hzaVarArr.length) {
                return null;
            }
            hza hzaVar = hzaVarArr[i3];
            if (hzaVar != null && hzaVar.y == i) {
                return hzaVar;
            }
            i3++;
        }
    }

    public final void P1() {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        hza hzaVar = this.b0[1];
        byte b = 0;
        boolean z = hzaVar != null && hzaVar.y == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new axa(this, z, b)).setDuration(420L).setInterpolator(i83.h).start();
    }

    public final void Q0() {
        onb onbVar;
        onb onbVar2;
        this.u1.a();
        tya tyaVar = this.S;
        if (tyaVar != null && (onbVar2 = tyaVar.s) != null && onbVar2 != null) {
            onbVar2.z(tyaVar.w);
        }
        vya vyaVar = this.T;
        if (vyaVar != null && (onbVar = vyaVar.s) != null && onbVar != null) {
            onbVar.z(vyaVar.w);
        }
        Iterator it = this.a2.values().iterator();
        while (it.hasNext()) {
            k0b k0bVar = ((l0b) it.next()).c;
            onb onbVar3 = k0bVar.s;
            if (onbVar3 != null && onbVar3 != null) {
                onbVar3.z(k0bVar.w);
            }
        }
    }

    public final void Q1() {
        boolean z;
        onb onbVar;
        boolean n0 = n0();
        t7 t7Var = this.n0;
        t7 t7Var2 = this.m0;
        if (n0) {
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
            if (y0(getClosestTab())) {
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
            SparseArray[] sparseArrayArr = this.Q0;
            if (i >= sparseArrayArr[0].size()) {
                z = false;
                break;
            }
            ug7 ug7Var = (ug7) sparseArrayArr[0].valueAt(i);
            tya tyaVar = this.S;
            if (tyaVar != null && (onbVar = tyaVar.s) != null && !onbVar.m(ug7Var.f1())) {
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

    public final int R(int i, int i3, boolean z) {
        int i4 = i3 + (!z ? 1 : -1);
        if (i4 > 6) {
            i4 = !z ? 9 : 6;
        }
        return Utilities.j(i4, 9, (this.b1 && i == 1) ? 1 : 2);
    }

    public final void R0(int i, View view, ug7 ug7Var, int i3) {
        String str;
        if (ug7Var == null || r0()) {
            return;
        }
        pxa pxaVar = this.P;
        if (pxaVar == null || !pxaVar.f) {
            int i4 = 0;
            i4 = 0;
            byte b = 1;
            if (this.p1) {
                int i5 = 8;
                if (i3 == 8 && !p()) {
                    return;
                }
                char c = ug7.B0(ug7Var.k) == this.a1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.Q0;
                if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0) {
                    sparseArrayArr[c].remove(ug7Var.f1());
                    if (!ug7Var.s(null, false)) {
                        this.R0--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(ug7Var.f1(), ug7Var);
                    if (!ug7Var.s(null, false)) {
                        this.R0++;
                    }
                }
                O0(sparseArrayArr[0]);
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    q1(false);
                } else {
                    o1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    this.c0.setVisibility(this.R0 == 0 ? 0 : 8);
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
                    Q1();
                }
                this.S0 = false;
                if (view instanceof jwa) {
                    ((jwa) view).b(sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0, true);
                } else if (view instanceof q0b) {
                    ((q0b) view).b(0, sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0, true);
                } else if (view instanceof mwa) {
                    ((mwa) view).f(sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0, true);
                } else if (view instanceof fwa) {
                    ((fwa) view).e(sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0, true);
                } else if (view instanceof r03) {
                    ((r03) view).c(sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0, true);
                } else if (view instanceof p0b) {
                    ((p0b) view).j(sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0, true);
                }
            } else {
                wxa wxaVar = this.e1;
                b0b[] b0bVarArr = this.g1;
                e eVar = this.i1;
                if (i3 == 0) {
                    b0b b0bVar = b0bVarArr[i3];
                    int i6 = i - b0bVar.m;
                    if (i6 >= 0 && i6 < b0bVar.a.size()) {
                        PhotoViewer.q0().T1(null, eVar, null);
                        PhotoViewer.q0().n1(b0bVarArr[i3].a, i6, this.a1, this.T0, this.d, wxaVar);
                    }
                } else if (i3 == 2 || i3 == 4) {
                    if (view instanceof fwa) {
                        ((fwa) view).a();
                    }
                } else if (i3 == 5) {
                    PhotoViewer.q0().T1(null, eVar, null);
                    int indexOf = b0bVarArr[i3].a.indexOf(ug7Var);
                    if (indexOf < 0) {
                        PhotoViewer.q0().n1(ny6.r(ug7Var), 0, 0L, 0L, 0L, wxaVar);
                    } else {
                        PhotoViewer.q0().n1(b0bVarArr[i3].a, indexOf, this.a1, this.T0, this.d, wxaVar);
                    }
                } else if (i3 == 1) {
                    if (view instanceof jwa) {
                        jwa jwaVar = (jwa) view;
                        TLRPC.Document F0 = ug7Var.F0();
                        if (jwaVar.K) {
                            if (ug7Var.x()) {
                                PhotoViewer.q0().T1(null, eVar, null);
                                int indexOf2 = b0bVarArr[i3].a.indexOf(ug7Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.q0().n1(ny6.r(ug7Var), 0, 0L, 0L, 0L, wxaVar);
                                    return;
                                } else {
                                    PhotoViewer.q0().n1(b0bVarArr[i3].a, indexOf2, this.a1, this.T0, this.d, wxaVar);
                                    return;
                                }
                            }
                            cm.t2(ug7Var, eVar.getParentActivity(), eVar);
                        } else if (jwaVar.J) {
                            eVar.getFileLoader().g(F0);
                            jwaVar.f(true);
                        } else {
                            ug7 message = jwaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Z(F0, message, 0, 0);
                            jwaVar.f(true);
                        }
                    }
                } else if (i3 == 3) {
                    try {
                        TLRPC.WebPage webPage = ug7.o1(ug7Var.k) != null ? ug7.o1(ug7Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.L1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.L1.O().k(ug7Var) == null) {
                                    eVar.createArticleViewer(false).L(ug7Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                f14.D0(eVar, ug7Var, this.e1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((mwa) view).I;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            d1(str);
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                } else if (l0(i3)) {
                    j0b A1 = A1(i3);
                    onb onbVar = A1 != null ? A1.s : null;
                    if (onbVar == null) {
                        return;
                    }
                    kub orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int f1 = ug7Var.f1();
                    dob a = dob.a(this.b0[0].h);
                    a.e = new uva(onbVar, b);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                        i4 = cm.M(68.0f);
                    }
                    a.s += i4;
                    orCreateStoryViewer.G(context, f1, onbVar, a);
                }
            }
            H1();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01ee, code lost:
    
        if ((r9[8] <= 0) == r8.e(15)) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0205, code lost:
    
        r6 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0202, code lost:
    
        r6 = r37 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0200, code lost:
    
        if ((r9[4] <= 0) == r8.e(4)) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void R1(boolean z) {
        int i;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.ProfileTab profileTab;
        TLRPC.ProfileTab profileTab2;
        int i3;
        boolean x0;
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
        int i5;
        int size;
        int i6;
        SparseArray sparseArray2;
        Boolean bool;
        String M0;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        mxa mxaVar;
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
        e0b e0bVar;
        hya hyaVar = this.z0;
        if (hyaVar == null) {
            return;
        }
        boolean z11 = !this.q1.w() ? false : z;
        boolean z12 = (this.M == null || (e0bVar = this.h1) == null || !e0bVar.f) ? false : true;
        long j = this.a1;
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e eVar = this.i1;
        if (i13 <= 0 || eVar == null) {
            i = 1;
            user = null;
        } else {
            i = 1;
            user = eVar.getMessagesController().X1(Long.valueOf(j));
        }
        boolean z13 = (user != null && user.bot && user.bot_has_main_app && user.bot_can_edit) ? i : false;
        int i14 = (user == null || !user.bot || user.bot_can_edit || (userFull4 = this.V0) == null || (botInfo = userFull4.bot_info) == null || !botInfo.has_preview_medias || z13) ? 0 : i;
        int i15 = ((gl3.D(j) || gl3.y(j)) && !gl3.B(j) && (((userFull = this.V0) != null && userFull.stories_pinned_available) || (((chatFull = this.U0) != null && chatFull.stories_pinned_available) || x0())) && k0()) ? i : 0;
        mxa mxaVar2 = this.O;
        int i16 = i14;
        boolean z14 = (mxaVar2 == null || (((userFull3 = this.V0) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.U0) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i17 = i15;
        TLRPC.ChatFull chatFull4 = this.U0;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.V0;
            if (userFull5 == null) {
                profileTab = null;
                boolean z15 = z11;
                int i18 = this.F1 == hyaVar.s0 ? i : 0;
                boolean z16 = (i17 == 0 || i16 != 0) ? i : false;
                int i19 = i18;
                i3 = z16 == hyaVar.e(8) ? i19 + 1 : i19;
                if (z13 != hyaVar.e(13)) {
                    i3++;
                }
                if (v0() != hyaVar.e(8)) {
                    i3++;
                }
                if (z14 == hyaVar.e(14) || (mxaVar2 != null && z14 && this.E1 != mxaVar2.getLastEmojisHash())) {
                    i3++;
                }
                x0 = x0();
                int i20 = 14;
                yya yyaVar = this.Q;
                int[] iArr2 = this.O0;
                if (x0) {
                    z2 = z14;
                    int i21 = i3;
                    int i22 = (yyaVar.d == null ? i : false) == hyaVar.e(7) ? i21 + 1 : i21;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i9 = 0;
                    } else {
                        z9 = false;
                        i9 = 0;
                    }
                    int i23 = i22;
                    int i24 = z9 == hyaVar.e(i9) ? i23 + 1 : i23;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i10 = z10;
                    } else {
                        i10 = i;
                        z10 = false;
                    }
                    int i25 = i24;
                    int i26 = z10 == hyaVar.e(i10) ? i25 + 1 : i25;
                    if (gl3.B(j)) {
                        i11 = i26;
                    } else {
                        int i27 = i26;
                        int i28 = (iArr2[3] <= 0) == hyaVar.e(3) ? i27 + 1 : i27;
                        i11 = (iArr2[4] <= 0) == hyaVar.e(4) ? i28 + 1 : i28;
                    }
                    int i29 = i12;
                    int i30 = (iArr2[2] <= 0) == hyaVar.e(2) ? i29 + 1 : i29;
                    int i31 = (iArr2[5] <= 0) == hyaVar.e(5) ? i30 + 1 : i30;
                    int i32 = (iArr2[6] <= 0) == hyaVar.e(6) ? i31 + 1 : i31;
                    boolean z17 = !this.J.d.isEmpty();
                    int i33 = i32;
                    i3 = z17 != hyaVar.e(10) ? i33 + 1 : i33;
                    z3 = j0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z4 = z17;
                    if (z3 != hyaVar.e(11)) {
                        i3++;
                    }
                    if (z12 != hyaVar.e(12)) {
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
                        TransitionManager.beginDelayedTransition(hyaVar.getTabsContainer(), transitionSet);
                        hyaVar.b0 = hyaVar.w;
                        hyaVar.c0 = hyaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray g = hyaVar.g();
                    if (i3 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (v0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, on6.M0(2131746241, null)));
                        hyaVar.f0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i16 != 0) {
                        arrayList.add(new Pair(8, on6.M0(2131746298, str)));
                    } else if ((gl3.D(j) || gl3.y(j)) && !gl3.B(j) && ((((userFull2 = this.V0) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.U0) != null && chatFull2.stories_pinned_available) || x0())) && k0())) {
                        if (m0()) {
                            arrayList.add(new Pair(9, on6.M0(2131746333, null)));
                            hyaVar.f0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, on6.M0(2131746241, null)));
                            if (x0()) {
                                arrayList.add(new Pair(9, on6.M0(2131746333, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M02 = on6.M0(2131746282, null);
                        HashMap hashMap = ea9.d0;
                        reb rebVar = mxaVar2.d;
                        Object obj2 = "";
                        if (rebVar == null) {
                            mxaVar = mxaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M02;
                            i4 = i13;
                        } else {
                            ArrayList arrayList2 = rebVar.l;
                            str6 = M02;
                            i4 = i13;
                            sparseArray = g;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(ztc.w0), Long.valueOf(mxaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (rebVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                mxaVar = mxaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i34 = 0;
                                while (true) {
                                    mxaVar = mxaVar2;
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
                                    mxaVar2 = mxaVar;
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
                                            TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) cm.W(TLRPC.TL_documentAttributeCustomEmoji.class, document2.attributes);
                                            if (tL_documentAttributeCustomEmoji == null || TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt)) {
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = (TLRPC.TL_documentAttributeSticker) cm.W(TLRPC.TL_documentAttributeSticker.class, document2.attributes);
                                                if (tL_documentAttributeSticker != null && !TextUtils.isEmpty(tL_documentAttributeSticker.alt)) {
                                                    str7 = tL_documentAttributeSticker.alt;
                                                }
                                            } else {
                                                str7 = tL_documentAttributeCustomEmoji.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new cn(document2, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
                                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                                        i35 = i8 + 1;
                                    }
                                    c = 0;
                                    hashMap.put(pair, spannableStringBuilder);
                                    obj2 = spannableStringBuilder;
                                    i7 = 2;
                                    CharSequence[] charSequenceArr = new CharSequence[i7];
                                    charSequenceArr[c] = str6;
                                    charSequenceArr[1] = obj2;
                                    arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr)));
                                    this.E1 = mxaVar.getLastEmojisHash();
                                }
                                i7 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i7];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.E1 = mxaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i7 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i7];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.E1 = mxaVar.getLastEmojisHash();
                    } else {
                        sparseArray = g;
                        num = 4;
                        i4 = i13;
                        z8 = z5;
                    }
                    if (z6) {
                        arrayList.add(new Pair(13, on6.M0(2131746298, null)));
                    }
                    int i36 = 2131745011;
                    if (!x0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, on6.M0(2131745511, null)));
                        } else {
                            str3 = null;
                        }
                        if (yyaVar.d != null) {
                            arrayList.add(new Pair(7, on6.M0(2131749114, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && yyaVar.d == null) {
                                arrayList.add(new Pair(0, on6.M0(2131745004, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, on6.M0(2131745005, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, on6.M0(2131745497, str4)));
                                    ep7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, on6.M0(2131745012, null)));
                                } else {
                                    str5 = null;
                                }
                                if (gl3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, on6.M0(2131745008, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, on6.M0(2131745003, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, on6.M0(2131745001, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, on6.M0(2131745003, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, on6.M0(2131745000, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, on6.M0(2131745011, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, on6.M0(2131745010, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, on6.M0(i4 > 0 ? 2131744916 : 2131744912, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z8) {
                        }
                        if (iArr[1] <= 0) {
                        }
                        if (gl3.B(j)) {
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
                    if (hyaVar.s0) {
                        boolean o0 = o0();
                        int i37 = 0;
                        while (i37 < 15) {
                            if (Y(i37, o0) != null) {
                                Integer valueOf = Integer.valueOf(i37);
                                int i38 = 0;
                                while (true) {
                                    if (i38 >= arrayList.size()) {
                                        bool = Boolean.FALSE;
                                        break;
                                    } else {
                                        if (((Pair) arrayList.get(i38)).first == valueOf) {
                                            bool = Boolean.TRUE;
                                            break;
                                        }
                                        i38++;
                                    }
                                }
                                if (!bool.booleanValue()) {
                                    Integer valueOf2 = Integer.valueOf(i37);
                                    if (i37 == 0) {
                                        M0 = on6.M0(2131745004, null);
                                    } else if (i37 == 1) {
                                        M0 = on6.M0(2131745012, null);
                                    } else if (i37 == 2) {
                                        M0 = on6.M0(2131745000, null);
                                    } else if (i37 == 3) {
                                        M0 = on6.M0(2131745008, null);
                                    } else if (i37 == 4) {
                                        M0 = on6.M0(2131745003, null);
                                    } else if (i37 == 5) {
                                        M0 = on6.M0(i36, null);
                                    } else if (i37 == 8) {
                                        M0 = on6.M0(2131746241, null);
                                    } else if (i37 != i20) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = on6.M0(2131746282, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i37++;
                            i36 = 2131745011;
                            i20 = 14;
                        }
                    }
                    if (profileTab != null) {
                        int Z = Z(profileTab);
                        int i39 = 0;
                        while (true) {
                            if (i39 >= arrayList.size()) {
                                i39 = -1;
                                break;
                            } else if (((Integer) ((Pair) arrayList.get(i39)).first).intValue() == Z) {
                                break;
                            } else {
                                i39++;
                            }
                        }
                        if (i39 >= 0) {
                            i5 = 0;
                            arrayList.add(0, (Pair) arrayList.remove(i39));
                            if (!arrayList.isEmpty()) {
                                this.G1 = ((Integer) ((Pair) arrayList.get(i5)).first).intValue();
                            }
                            size = arrayList.size();
                            i6 = 0;
                            while (i6 < size) {
                                Object obj3 = arrayList.get(i6);
                                i6++;
                                Pair pair2 = (Pair) obj3;
                                if (hyaVar.e(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    hyaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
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
                this.F1 = hyaVar.s0;
                hyaVar.c();
                X0();
                C();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z152 = z11;
        if (this.F1 == hyaVar.s0) {
        }
        if (i17 == 0) {
        }
        int i192 = i18;
        if (z16 == hyaVar.e(8)) {
        }
        if (z13 != hyaVar.e(13)) {
        }
        if (v0() != hyaVar.e(8)) {
        }
        if (z14 == hyaVar.e(14)) {
        }
        i3++;
        x0 = x0();
        int i202 = 14;
        yya yyaVar2 = this.Q;
        int[] iArr22 = this.O0;
        if (x0) {
        }
        if (i3 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.F1 = hyaVar.s0;
        hyaVar.c();
        X0();
        C();
    }

    public final int S(boolean z) {
        return this.M1 + this.T1 + (z ? cm.M(52.0f) : 0);
    }

    public final boolean S0(ug7 ug7Var, View view, int i, boolean z) {
        pxa pxaVar;
        final TL_stories.StoryItem storyItem;
        tya tyaVar;
        onb onbVar;
        final byte b = 0;
        if (!this.p1) {
            e eVar = this.i1;
            if (eVar.getParentActivity() != null && ug7Var != null && ((pxaVar = this.P) == null || !pxaVar.f)) {
                cm.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.a1;
                int i3 = 8;
                final byte b2 = 1;
                if (!z || (!(y0(getClosestTab()) || getClosestTab() == 8) || this.p1)) {
                    char c = ug7.B0(ug7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.Q0;
                    sparseArrayArr[c].put(ug7Var.f1(), ug7Var);
                    if (!ug7Var.s(null, false)) {
                        this.R0++;
                    }
                    this.c0.setVisibility(this.R0 == 0 ? 0 : 8);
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
                    o1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.E0;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        View view2 = (View) arrayList2.get(i4);
                        cm.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i4++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.S0 = false;
                    if (view instanceof jwa) {
                        ((jwa) view).b(true, true);
                    } else if (view instanceof q0b) {
                        ((q0b) view).b(i, true, true);
                    } else if (view instanceof mwa) {
                        ((mwa) view).f(true, true);
                    } else if (view instanceof fwa) {
                        ((fwa) view).e(true, true);
                    } else if (view instanceof r03) {
                        ((r03) view).c(true, true);
                    } else if (view instanceof p0b) {
                        ((p0b) view).j(true, true);
                    }
                    if (!this.p1) {
                        q1(true);
                    }
                    O0(sparseArrayArr[0]);
                    H1();
                    return true;
                }
                if (view instanceof p0b) {
                    p0b p0bVar = (p0b) view;
                    p0bVar.k(p0bVar.r, p0bVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = ug7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean y0 = y0(getClosestTab());
                    y56 L = y56.L(eVar, view);
                    y56 M = L.M();
                    M.b(R.drawable.ic_ab_back, on6.M0(2131753742, null), new aq1(L, b), false);
                    M.k();
                    y56.e(M, getStoriesController().A(j, true), hashSet, true, new es9(this, storyItem2, L, (byte) 27), new hw0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, on6.M0(2131744329, null), new t20(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, on6.M0(2131744313, null), new qta((Object) this, (Object) ug7Var, (Object) view, i, (byte) 4), false);
                    final byte b3 = 3;
                    if (y0) {
                        int x1 = x1(getClosestTab());
                        String v = getStoriesController().v(x1, j);
                        L.b(R.drawable.tabs_reorder, on6.M0(2131744314, null), new uwa(this, x1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, on6.M0(2131744315, null), new qta((Object) this, x1, (Object) storyItem, (Object) v, (byte) 5), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (tyaVar = this.S) != null && (onbVar = tyaVar.s) != null) {
                            if (onbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, on6.M0(2131744311, null), new Runnable(this) { // from class: cxa
                                    public final /* synthetic */ m0b b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        m0b m0bVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m0bVar.s1, m0bVar.getContext());
                                                String M0 = on6.M0(2131751446, null);
                                                ee eeVar = alertDialog$Builder.a;
                                                eeVar.V = M0;
                                                eeVar.X = on6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(on6.M0(2131751557, null), new hxa(m0bVar, storyItem3));
                                                alertDialog$Builder.g(on6.M0(2131752564, null), new ffa((byte) 11));
                                                eeVar.show();
                                                eeVar.i();
                                                break;
                                            case 1:
                                                m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                m0bVar.H0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, on6.M0(2131744316, null), new Runnable(this) { // from class: cxa
                                    public final /* synthetic */ m0b b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        m0b m0bVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m0bVar.s1, m0bVar.getContext());
                                                String M0 = on6.M0(2131751446, null);
                                                ee eeVar = alertDialog$Builder.a;
                                                eeVar.V = M0;
                                                eeVar.X = on6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(on6.M0(2131751557, null), new hxa(m0bVar, storyItem3));
                                                alertDialog$Builder.g(on6.M0(2131752564, null), new ffa((byte) 11));
                                                eeVar.show();
                                                eeVar.i();
                                                break;
                                            case 1:
                                                m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                m0bVar.H0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, on6.M0(2131744321, null), new Runnable(this) { // from class: cxa
                            public final /* synthetic */ m0b b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                m0b m0bVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m0bVar.s1, m0bVar.getContext());
                                        String M0 = on6.M0(2131751446, null);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.V = M0;
                                        eeVar.X = on6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(on6.M0(2131751557, null), new hxa(m0bVar, storyItem3));
                                        alertDialog$Builder.g(on6.M0(2131752564, null), new ffa((byte) 11));
                                        eeVar.show();
                                        eeVar.i();
                                        break;
                                    case 1:
                                        m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        m0bVar.H0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, on6.M0(2131751557, null), new Runnable(this) { // from class: cxa
                        public final /* synthetic */ m0b b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            m0b m0bVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m0bVar.s1, m0bVar.getContext());
                                    String M0 = on6.M0(2131751446, null);
                                    ee eeVar = alertDialog$Builder.a;
                                    eeVar.V = M0;
                                    eeVar.X = on6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(on6.M0(2131751557, null), new hxa(m0bVar, storyItem3));
                                    alertDialog$Builder.g(on6.M0(2131752564, null), new ffa((byte) 11));
                                    eeVar.show();
                                    eeVar.i();
                                    break;
                                case 1:
                                    m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    m0bVar.H0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = (byte) 3;
                    L.u = true;
                    L.v = true;
                    L.S = true;
                    L.T = (byte) 3;
                    Point point = cm.q;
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

    public final void S1(int i, int i3) {
        hza hzaVar = this.b0[0];
        if (q0(hzaVar)) {
            zg5 zg5Var = hzaVar.O;
            yg5 yg5Var = zg5Var.b;
            bn9 bn9Var = zg5Var.a;
            if (zg5Var.e == 0 && zg5Var.c.g(i3) >= 0 && bn9Var.getWidth() > 0 && bn9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(bn9Var.getHeight(), yg5Var.N()));
                float height = bn9Var.getHeight() - bn9Var.getPaddingBottom();
                float width = bn9Var.getWidth() / 2.0f;
                float height2 = height > max ? (max + height) / 2.0f : bn9Var.getHeight() / 2.0f;
                if (yg5Var.x(height2)) {
                    ah5 ah5Var = zg5Var.d;
                    if (ah5Var.e == 2) {
                        ah5Var.e = (byte) 3;
                        ah5Var.g = -1;
                        ah5Var.f = -1;
                    }
                    if (zg5Var.b(width, height2)) {
                        zg5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.d1[i] = i3;
        if (q0(hzaVar)) {
            hzaVar.s.x1(i3);
            hzaVar.h.e0();
            cm.Y3(hzaVar.h);
        }
    }

    public final int T(int i) {
        return X(i) + cm.M(54.0f) + this.R1 + this.S1 + this.d2 + (i == 9 ? cm.M(64.0f) : 0) + ((i == 0 || l0(i)) ? cm.M(2.0f) : 0);
    }

    public boolean T0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean T1(View view, View view2) {
        if (r0()) {
            return null;
        }
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[0];
        if (hzaVar == null) {
            return null;
        }
        boolean l0 = l0(hzaVar.y);
        int[] iArr = this.d1;
        int R = R(l0 ? 1 : 0, iArr[l0 ? 1 : 0], true);
        if (view != null && R == R(l0 ? 1 : 0, R, true)) {
            view.setEnabled(false);
            view.animate().alpha(0.5f).start();
        }
        if (iArr[l0 ? 1 : 0] != R) {
            if (view2 != null && !view2.isEnabled()) {
                view2.setEnabled(true);
                view2.animate().alpha(1.0f).start();
            }
            if (!l0) {
                hwa.A(R);
            } else if (W(hzaVarArr[0].y) >= 5 || y0(hzaVarArr[0].y)) {
                hwa.E(R);
            }
            S1(l0 ? 1 : 0, R);
        }
        return Boolean.valueOf(R != R(l0 ? 1 : 0, R, true));
    }

    public final float U(float f) {
        float f2 = 0.0f;
        if (m0()) {
            return 0.0f;
        }
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[1];
        if (hzaVar != null && g0(hzaVar.y)) {
            f2 = 0.0f + f;
        }
        hza hzaVar2 = hzaVarArr[0];
        return (hzaVar2 == null || !g0(hzaVar2.y)) ? f2 : (1.0f - f) + f2;
    }

    public final void U0(float f) {
        hza[] hzaVarArr = this.b0;
        if (f != 1.0f || hzaVarArr[1].getVisibility() == 0) {
            if (this.Y0) {
                hzaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                hzaVarArr[1].setTranslationX(hzaVarArr[0].getMeasuredWidth() - (hzaVarArr[0].getMeasuredWidth() * f));
            } else {
                hzaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                hzaVarArr[1].setTranslationX((hzaVarArr[0].getMeasuredWidth() * f) - hzaVarArr[0].getMeasuredWidth());
            }
            Y0(getTabProgress());
            float U = U(f);
            this.g0 = U;
            this.i0.setVisibility((U == 0.0f || !q() || m0()) ? 4 : 0);
            t7 t7Var = this.e0;
            if (t7Var == null || q()) {
                this.f0 = V(f);
                P1();
            } else {
                setSearchItemVisibility(x0() ? 8 : 4);
                this.f0 = 0.0f;
            }
            K1(false);
            if (f == 1.0f) {
                hza hzaVar = hzaVarArr[0];
                hzaVarArr[0] = hzaVarArr[1];
                hzaVarArr[1] = hzaVar;
                hzaVar.setVisibility(8);
                if (t7Var != null && this.o0 == 2) {
                    setSearchItemVisibility(x0() ? 8 : 4);
                }
                this.o0 = (byte) 0;
                u1();
            }
        }
    }

    public final Boolean U1(View view, View view2) {
        if (r0()) {
            return null;
        }
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[0];
        if (hzaVar == null) {
            return null;
        }
        if (this.b1 && l0(hzaVar.y)) {
            return null;
        }
        boolean l0 = l0(hzaVarArr[0].y);
        int[] iArr = this.d1;
        int R = R(l0 ? 1 : 0, iArr[l0 ? 1 : 0], false);
        if (view2 != null && R == R(l0 ? 1 : 0, R, false)) {
            view2.setEnabled(false);
            view2.animate().alpha(0.5f).start();
        }
        if (iArr[l0 ? 1 : 0] != R) {
            if (view != null && !view.isEnabled()) {
                view.setEnabled(true);
                view.animate().alpha(1.0f).start();
            }
            if (!l0) {
                hwa.A(R);
            } else if (W(hzaVarArr[0].y) >= 5 || y0(hzaVarArr[0].y)) {
                hwa.E(R);
            }
            S1(l0 ? 1 : 0, R);
        }
        return Boolean.valueOf(R != R(l0 ? 1 : 0, R, false));
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (m0()) {
            return 0.0f;
        }
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[1];
        if (hzaVar != null && u0(hzaVar.y) && hzaVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        hza hzaVar2 = hzaVarArr[0];
        return (hzaVar2 == null || !u0(hzaVar2.y) || hzaVarArr[0].y == 11) ? f2 : (1.0f - f) + f2;
    }

    public final int W(int i) {
        j0b A1;
        onb onbVar;
        if (!l0(i) || (A1 = A1(i)) == null || (onbVar = A1.s) == null) {
            return 0;
        }
        return onbVar.g();
    }

    public final int X(int i) {
        pxa pxaVar = this.P;
        return (int) ((pxaVar == null || !(y0(i) || i == 8)) ? 0.0f : pxaVar.getVisibilityFactor() * cm.M(40.0f));
    }

    public void X0() {
        boolean z = x0() || m0();
        h0b h0bVar = this.T.x;
        if (h0bVar != null) {
            h0bVar.b(z && getClosestTab() == 9);
        }
        h0b h0bVar2 = this.S.x;
        if (h0bVar2 != null) {
            h0bVar2.b(z && getClosestTab() == 8);
        }
        for (l0b l0bVar : this.a2.values()) {
            k0b k0bVar = l0bVar.c;
            if (k0bVar.s != null) {
                k0bVar.x.b(z && getClosestTab() == l0bVar.a);
            }
        }
        t7 t7Var = this.e0;
        if (t7Var != null) {
            fya fyaVar = this.A0;
            t7Var.setSearchFieldHint(on6.M0((fyaVar != null && fyaVar.a() && getSelectedTab() == 11) ? 2131745472 : 2131745440, null));
        }
        C();
        B(true, true);
    }

    public void Y0(float f) {
        P0();
    }

    public final void Z0(int i, long j, e eVar) {
        new eja(eVar, j, this.d1[1], new tz7(this, j, i, (byte) 2)).show();
    }

    public final float a0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i3 >= hzaVarArr.length) {
                break;
            }
            hza hzaVar = hzaVarArr[i3];
            if (hzaVar != null) {
                int i5 = hzaVar.y;
                if ((z && i == 8 && y0(i5)) || i5 == i) {
                    i4++;
                    width = hzaVarArr[i3].getTranslationX();
                }
            }
            i3++;
        }
        if (i4 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void a1(int i, long j, e eVar) {
        ek.s0(eVar, on6.M0(2131751557, null), cm.V2(on6.a0(null, null, 2131744319, getStoriesController().v(i, j))), on6.M0(2131751557, null), true, new k02((Object) this, j, i, (byte) 6));
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.ui));
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.si));
        hashSet.add(Integer.valueOf(j6c.ti));
        hashSet.add(Integer.valueOf(j6c.E6));
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.kj));
        hashSet.add(Integer.valueOf(j6c.ri));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.T8));
        hashSet.add(Integer.valueOf(j6c.R8));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.di));
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.Z6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.r7));
        hashSet.add(Integer.valueOf(j6c.n7));
        hashSet.add(Integer.valueOf(j6c.q7));
        hashSet.add(Integer.valueOf(j6c.Vd));
        hashSet.add(Integer.valueOf(j6c.hd));
    }

    public final float b0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i3 >= hzaVarArr.length) {
                return f;
            }
            hza hzaVar = hzaVarArr[i3];
            if (hzaVar != null) {
                int i4 = hzaVar.y;
                if ((z && i == 8 && y0(i4)) || i4 == i) {
                    f = (1.0f - Math.abs(hzaVarArr[i3].getTranslationX() / getWidth())) + f;
                }
            }
            i3++;
        }
    }

    public final void b1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        f6c resourceProvider = eVar.getResourceProvider();
        gg ggVar = new gg((Object) this, j, i, (byte) 6);
        Pattern pattern = ek.a;
        ek.O(context, eVar, on6.M0(2131744306, null), on6.M0(2131744305, null), on6.M0(2131744304, null), v, 12, on6.M0(2131745884, null), resourceProvider, ggVar);
    }

    public final int c0(int i) {
        f6c f6cVar = this.s1;
        return f6cVar != null ? f6cVar.i(i) : j6c.v0(null, i, false);
    }

    public final void c1(int i, boolean z) {
        hza[] hzaVarArr = this.b0;
        if (hzaVarArr[0].y == i) {
            return;
        }
        hza hzaVar = hzaVarArr[1];
        hzaVar.y = i;
        hzaVar.setVisibility(0);
        i0();
        C1(true);
        this.Y0 = z;
        X0();
        m(!u0(i));
        K1(true);
    }

    public final void d1(String str) {
        boolean G3 = cm.G3(str);
        e eVar = this.i1;
        if (G3) {
            ek.n0(eVar, str, true, true);
        } else {
            l21.u(eVar.getParentActivity(), str);
        }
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
    @Override // r18
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i3, Object... objArr) {
        txa txaVar;
        ug7 ug7Var;
        TL_stories.StoryItem storyItem;
        TL_stories.StoryViews storyViews;
        int i4;
        ArrayList arrayList;
        g0b g0bVar;
        int i5;
        int size;
        int i6;
        boolean z;
        txa txaVar2;
        int i7;
        int i8;
        txa txaVar3;
        int i9;
        int i10;
        txa txaVar4;
        int i11 = v18.X;
        gn9 gn9Var = this.H;
        gn9 gn9Var2 = this.x;
        a0b a0bVar = this.r;
        gn9 gn9Var3 = this.w;
        gn9 gn9Var4 = this.s;
        e eVar = this.i1;
        vza vzaVar = this.y;
        g0b g0bVar2 = this.n;
        long j = this.a1;
        hza[] hzaVarArr = this.b0;
        b0b[] b0bVarArr = this.g1;
        if (i == i11) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != b0bVarArr[intValue3].p) {
                if (this.h1 == null || !b0bVarArr[intValue3].a.isEmpty() || b0bVarArr[intValue3].o || !K(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    gn9Var = g0bVar2;
                } else if (intValue3 == 1) {
                    gn9Var = gn9Var4;
                } else if (intValue3 == 2) {
                    gn9Var = gn9Var3;
                } else if (intValue3 == 3) {
                    gn9Var = a0bVar;
                } else if (intValue3 == 4) {
                    gn9Var = gn9Var2;
                } else if (intValue3 != 5) {
                    gn9Var = intValue3 == 15 ? vzaVar : null;
                }
                if (gn9Var != null) {
                    for (int i12 = 0; i12 < hzaVarArr.length; i12++) {
                        hza hzaVar = hzaVarArr[i12];
                        if (hzaVar != null && (txaVar2 = hzaVar.h) != null && txaVar2.getAdapter() == gn9Var) {
                            hzaVarArr[i12].h.I0();
                        }
                    }
                    gn9Var.f();
                }
                this.S0 = true;
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[2];
            boolean B = gl3.B(j);
            int i13 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                b0bVarArr[intValue3].f[i13] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                gn9Var = g0bVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                gn9Var = gn9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                gn9Var = gn9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                gn9Var = a0bVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                gn9Var = gn9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                gn9Var = vzaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                gn9Var = null;
            }
            int size2 = b0bVarArr[i7].a.size();
            if (gn9Var != null) {
                i8 = gn9Var.b();
                if (gn9Var instanceof wm9) {
                    ((wm9) gn9Var).L();
                }
            } else {
                i8 = 0;
            }
            b0bVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r11 = 1;
                int size3 = arrayList2.size() - 1;
                while (size3 >= 0) {
                    ug7 ug7Var2 = (ug7) arrayList2.get(size3);
                    if (b0bVarArr[i7].a(ug7Var2, i13, r11, B)) {
                        sparseBooleanArray.put(ug7Var2.f1(), r11);
                        b0b b0bVar = b0bVarArr[i7];
                        int i14 = b0bVar.m - r11;
                        b0bVar.m = i14;
                        if (i14 < 0) {
                            b0bVar.m = 0;
                        }
                    }
                    size3--;
                    r11 = 1;
                }
                b0bVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                b0b b0bVar2 = b0bVarArr[i7];
                if (b0bVar2.l) {
                    b0bVar2.m = 0;
                }
            } else {
                ?? r10 = 0;
                int i15 = 0;
                while (i15 < arrayList2.size()) {
                    ug7 ug7Var3 = (ug7) arrayList2.get(i15);
                    if (b0bVarArr[i7].a(ug7Var3, i13, r10, B)) {
                        sparseBooleanArray.put(ug7Var3.f1(), true);
                        b0b b0bVar3 = b0bVarArr[i7];
                        int i16 = b0bVar3.n - 1;
                        b0bVar3.n = i16;
                        if (i16 < 0) {
                            b0bVar3.n = r10;
                        }
                    }
                    i15++;
                    r10 = 0;
                }
                b0b b0bVar4 = b0bVarArr[i7];
                if (b0bVar4.o && b0bVar4.a.size() > 0) {
                    b0b b0bVar5 = b0bVarArr[i7];
                    b0bVar5.k = ((ug7) b0bVar5.a.get(0)).f1();
                }
                b0bVarArr[i7].i[i13] = ((Boolean) objArr[5]).booleanValue();
                b0b b0bVar6 = b0bVarArr[i7];
                if (b0bVar6.i[i13]) {
                    int size4 = b0bVar6.b[i13].size();
                    if (i13 == 0) {
                        size4 += b0bVarArr[i7].m;
                    }
                    b0bVarArr[i7].f[i13] = size4;
                }
            }
            if (!booleanValue && i13 == 0) {
                b0b b0bVar7 = b0bVarArr[i7];
                if (b0bVar7.i[i13] && this.T0 != 0) {
                    b0bVar7.g = true;
                    eVar.getMediaDataController().Q0(this.T0, 50, b0bVarArr[i7].j[1], 0, i7, this.d, 1, eVar.getClassGuid(), b0bVarArr[i7].p, null, null);
                }
            }
            int i17 = i7;
            if (gn9Var != null) {
                txa txaVar5 = null;
                for (int i18 = 0; i18 < hzaVarArr.length; i18++) {
                    hza hzaVar2 = hzaVarArr[i18];
                    if (hzaVar2 != null && (txaVar4 = hzaVar2.h) != null && txaVar4.getAdapter() == gn9Var) {
                        txa txaVar6 = hzaVarArr[i18].h;
                        txaVar6.I0();
                        txaVar5 = txaVar6;
                    }
                }
                int b = gn9Var.b();
                if (gn9Var != g0bVar2) {
                    try {
                        gn9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (g0bVar2.b() == i8) {
                    cm.Y3(txaVar5);
                } else {
                    g0bVar2.f();
                }
                if (!b0bVarArr[i17].a.isEmpty() || b0bVarArr[i17].g) {
                    if (txaVar5 != null && (gn9Var == g0bVar2 || b >= i8)) {
                        j(txaVar5, i8, sparseBooleanArray);
                    }
                } else if (txaVar5 != null) {
                    j(txaVar5, i8, sparseBooleanArray);
                }
                if (txaVar5 != null && !b0bVarArr[i17].o) {
                    if (size2 == 0) {
                        for (int i19 = 0; i19 < 2; i19++) {
                            if (hzaVarArr[i19].y == 0) {
                                int L = g0bVar2.L(0);
                                w();
                                ((ug6) txaVar5.getLayoutManager()).g1(L, 0);
                            }
                        }
                    } else {
                        for (int i20 = 0; i20 < hzaVarArr.length; i20++) {
                            if (!hzaVarArr[i20].e() && (txaVar3 = hzaVarArr[i20].h) != null) {
                                int i21 = 0;
                                int i22 = 0;
                                for (int i23 = 0; i23 < txaVar3.getChildCount(); i23++) {
                                    View childAt = txaVar3.getChildAt(i23);
                                    if (childAt instanceof p0b) {
                                        p0b p0bVar = (p0b) childAt;
                                        int messageId = p0bVar.getMessageId();
                                        i22 = p0bVar.getTop();
                                        i21 = messageId;
                                    }
                                    if (childAt instanceof jwa) {
                                        jwa jwaVar = (jwa) childAt;
                                        int f1 = jwaVar.getMessage().f1();
                                        i22 = jwaVar.getTop();
                                        i21 = f1;
                                    }
                                    if (childAt instanceof fwa) {
                                        fwa fwaVar = (fwa) childAt;
                                        i21 = fwaVar.getMessage().f1();
                                        i22 = fwaVar.getTop();
                                    }
                                    if (i21 != 0) {
                                        break;
                                    }
                                }
                                if (i21 != 0) {
                                    int i24 = hzaVarArr[i20].y;
                                    if (l0(i24)) {
                                        j0b A1 = A1(i24);
                                        if (A1 != null && A1.s != null) {
                                            i9 = 0;
                                            while (i9 < A1.s.i.size()) {
                                                if (i21 == ((ug7) A1.s.i.get(i9)).f1()) {
                                                    break;
                                                } else {
                                                    i9++;
                                                }
                                            }
                                        }
                                        i9 = -1;
                                        i10 = i9;
                                    } else if (i24 >= 0 && i24 < b0bVarArr.length) {
                                        i9 = 0;
                                        while (true) {
                                            if (i9 >= b0bVarArr[i24].a.size()) {
                                                i9 = -1;
                                                break;
                                            } else if (i21 == ((ug7) b0bVarArr[i24].a.get(i9)).f1()) {
                                                break;
                                            } else {
                                                i9++;
                                            }
                                        }
                                        i10 = b0bVarArr[i24].m + i9;
                                    }
                                    if (i9 >= 0) {
                                        w();
                                        ((ug6) txaVar3.getLayoutManager()).g1(i10, (-hzaVarArr[i20].h.getPaddingTop()) + i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            b0b b0bVar8 = b0bVarArr[i17];
            if (b0bVar8.o) {
                if (b0bVar8.a.size() == 0) {
                    M0(i17);
                } else {
                    b0bVarArr[i17].o = false;
                }
            }
            this.S0 = true;
            return;
        }
        g0b g0bVar3 = g0bVar2;
        if (i == v18.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat M0 = gl3.y(j) ? eVar.getMessagesController().M0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (dg2.T(M0)) {
                if (longValue2 == 0 && this.T0 != 0) {
                    i5 = 1;
                    ArrayList arrayList3 = (ArrayList) objArr[0];
                    size = arrayList3.size();
                    i6 = 0;
                    z = false;
                    int i25 = -1;
                    while (i6 < size) {
                        int i26 = size;
                        int i27 = 0;
                        while (i27 < b0bVarArr.length) {
                            ArrayList arrayList4 = arrayList3;
                            if (b0bVarArr[i27].b(((Integer) arrayList3.get(i6)).intValue(), i5) != null) {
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
                        this.S0 = true;
                        if (g0bVar3 != null) {
                            g0bVar3.f();
                        }
                        if (gn9Var4 != null) {
                            gn9Var4.f();
                        }
                        if (gn9Var3 != null) {
                            gn9Var3.f();
                        }
                        if (a0bVar != null) {
                            a0bVar.X(false);
                        }
                        if (gn9Var2 != null) {
                            gn9Var2.f();
                        }
                        if (vzaVar != null) {
                            vzaVar.f();
                        }
                        if (gn9Var != null) {
                            gn9Var.f();
                        }
                        if (i25 == 0 || i25 == 1 || i25 == 2 || i25 == 4) {
                            L0(true);
                        }
                    }
                    P(i25);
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
            P(i252);
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != j) {
                return;
            }
            ArrayList arrayList5 = (ArrayList) objArr[1];
            boolean B2 = gl3.B(j);
            int i28 = 0;
            boolean z2 = false;
            while (i28 < arrayList5.size()) {
                ug7 ug7Var4 = (ug7) arrayList5.get(i28);
                if (ug7.o1(ug7Var4.k) == null || ug7Var4.t5()) {
                    arrayList = arrayList5;
                    g0bVar = g0bVar3;
                } else {
                    int h0 = l47.h0(ug7Var4.k);
                    g0bVar = g0bVar3;
                    if (h0 == -1) {
                        return;
                    }
                    b0b b0bVar9 = b0bVarArr[h0];
                    arrayList = arrayList5;
                    if (b0bVar9.l) {
                        if (b0bVar9.a(ug7Var4, ug7.B0(ug7Var4.k) == j ? 0 : 1, true, B2)) {
                            this.O0[h0] = 1;
                            z2 = true;
                        }
                    }
                }
                i28++;
                arrayList5 = arrayList;
                g0bVar3 = g0bVar;
            }
            g0b g0bVar4 = g0bVar3;
            boolean z3 = true;
            if (z2) {
                this.S0 = true;
                int i29 = 0;
                while (i29 < hzaVarArr.length) {
                    int i30 = hzaVarArr[i29].y;
                    gn9 gn9Var5 = i30 == 0 ? g0bVar4 : i30 == z3 ? gn9Var4 : i30 == 2 ? gn9Var3 : i30 == 3 ? a0bVar : i30 == 4 ? gn9Var2 : i30 == 5 ? gn9Var : i30 == 15 ? vzaVar : null;
                    if (gn9Var5 != null) {
                        gn9Var5.b();
                        g0bVar4.f();
                        gn9Var4.f();
                        gn9Var3.f();
                        a0bVar.X(false);
                        gn9Var2.f();
                        vzaVar.f();
                        gn9Var.f();
                    }
                    i29++;
                    z3 = true;
                }
                R1(z3);
                return;
            }
            return;
        }
        if (i == v18.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.T0) {
                int i31 = l.longValue() == j ? 0 : 1;
                for (b0b b0bVar10 : b0bVarArr) {
                    b0bVar10.d(i31, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i32 = v18.j2;
        int i33 = v18.h2;
        int i34 = v18.i2;
        if (i == i32 || i == i34 || i == i33) {
            if (i != i33 && i != i34) {
                if (((ug7) objArr[0]).T == 0) {
                    for (int i35 = 0; i35 < hzaVarArr.length; i35++) {
                        int childCount = hzaVarArr[i35].h.getChildCount();
                        for (int i36 = 0; i36 < childCount; i36++) {
                            View childAt2 = hzaVarArr[i35].h.getChildAt(i36);
                            if (childAt2 instanceof fwa) {
                                fwa fwaVar2 = (fwa) childAt2;
                                if (fwaVar2.getMessage() != null) {
                                    fwaVar2.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i37 = 0; i37 < hzaVarArr.length; i37++) {
                hza hzaVar3 = hzaVarArr[i37];
                if (hzaVar3 != null && (txaVar = hzaVar3.h) != null) {
                    int childCount2 = txaVar.getChildCount();
                    for (int i38 = 0; i38 < childCount2; i38++) {
                        View childAt3 = hzaVarArr[i37].h.getChildAt(i38);
                        if (childAt3 instanceof fwa) {
                            fwa fwaVar3 = (fwa) childAt3;
                            if (fwaVar3.getMessage() != null) {
                                fwaVar3.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == v18.C5) {
            onb onbVar = (onb) objArr[0];
            tya tyaVar = this.S;
            if (tyaVar == null || onbVar != tyaVar.s) {
                vya vyaVar = this.T;
                if (vyaVar == null || onbVar != vyaVar.s) {
                    Iterator it = this.a2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        l0b l0bVar = (l0b) it.next();
                        if (l0bVar.c.s == onbVar) {
                            i4 = l0bVar.a;
                            break;
                        }
                    }
                } else {
                    i4 = 9;
                }
            } else {
                i4 = 8;
            }
            hza P = P(i4);
            if (P != null) {
                if (P.b != (onbVar.g() > 0)) {
                    P.b = onbVar.g() > 0;
                    G1(P, true);
                }
            }
            if (P != null) {
                cm.s2(P.h);
                if (P.h.getLayoutManager() instanceof ug6) {
                    bn9 bn9Var = P.h;
                    A(P, bn9Var, (ug6) bn9Var.getLayoutManager());
                }
            }
            aza azaVar = this.q1;
            if (azaVar != null) {
                azaVar.c0();
                return;
            }
            return;
        }
        if (i == v18.A5) {
            for (hza hzaVar4 : hzaVarArr) {
                if (hzaVar4 != null && hzaVar4.h != null && l0(hzaVar4.y)) {
                    if (!n0() || hzaVar4.h.getAdapter() == null) {
                        for (int i39 = 0; i39 < hzaVar4.h.getChildCount(); i39++) {
                            View childAt4 = hzaVar4.h.getChildAt(i39);
                            if (childAt4 instanceof p0b) {
                                p0b p0bVar2 = (p0b) childAt4;
                                jo joVar = p0bVar2.T;
                                if (!p0bVar2.h0 || (ug7Var = p0bVar2.n) == null || (storyItem = ug7Var.l) == null || (storyViews = storyItem.views) == null) {
                                    p0bVar2.R = false;
                                    joVar.t("", false, true);
                                } else {
                                    int i40 = storyViews.views_count;
                                    p0bVar2.R = i40 > 0;
                                    joVar.t(cm.p0(i40, 0), true, true);
                                }
                            }
                        }
                    } else {
                        cm.s2(hzaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == v18.i3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.J.E(true);
                R1(true);
                z();
                return;
            }
            return;
        }
        int i41 = v18.j3;
        xza xzaVar = this.K;
        if (i == i41) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                xzaVar.F(true);
                R1(true);
                z();
                X0();
                return;
            }
            return;
        }
        if (i == v18.r) {
            xzaVar.F(true);
            return;
        }
        if (i == v18.J3) {
            if (((Long) objArr[0]).longValue() == j) {
                R1(true);
                return;
            }
            return;
        }
        if (i == v18.a4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                yya yyaVar = this.Q;
                if (yyaVar != null) {
                    TLRPC.ChatFull chatFull = yyaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i42 = 0; i42 < yyaVar.d.participants.participants.size(); i42++) {
                            yyaVar.d.participants.participants.get(i42).setRank(longValue4, str);
                        }
                    }
                    for (hza hzaVar5 : hzaVarArr) {
                        if (hzaVar5.y == 7) {
                            cm.Y3(hzaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == v18.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i43 = 0; i43 < hzaVarArr.length; i43++) {
                if (hzaVarArr[i43].h.getAdapter() == vzaVar) {
                    txa txaVar7 = hzaVarArr[i43].h;
                    ArrayList arrayList6 = vzaVar.n;
                    for (int i44 = 0; i44 < arrayList6.size(); i44++) {
                        ug7 ug7Var5 = (ug7) arrayList6.get(i44);
                        if (ug7Var5 != null && ug7Var5.E1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = ug7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                ug7.k6(tL_messageMediaPoll, pollResults);
                                vzaVar.g(i44);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hya hyaVar = this.z0;
        if (hyaVar != null) {
            canvas.save();
            canvas.translate(hyaVar.getX(), hyaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        eya eyaVar = this.I0;
        if (eyaVar != null) {
            int i = eyaVar.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(eyaVar.getX(), eyaVar.getY());
                eyaVar.setDrawOverlay(true);
                eyaVar.draw(canvas);
                eyaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.Q1 && (view instanceof hza) && this.U1 < this.S1) {
            canvas.save();
            canvas.clipRect(0, -this.U1, getWidth(), getHeight() + this.T1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != this.I0 || this.G0 != null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        hza[] hzaVarArr = this.b0;
        float top = hzaVarArr[0].getTop();
        pxa pxaVar = this.P;
        if (pxaVar != null && ((i = hzaVarArr[0].y) == 8 || y0(i))) {
            top -= pxaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + cm.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final boolean e0() {
        return this.i1.getConnectionsManager().getConnectionState() == 3;
    }

    public int e1() {
        return -1;
    }

    public final void f(View view) {
        hza[] hzaVarArr = this.b0;
        addView(view, Math.max(indexOfChild(hzaVarArr[0]), indexOfChild(hzaVarArr[1])) + 1, zdf.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        SparseArray[] sparseArrayArr;
        ug7 ug7Var;
        TLRPC.Message message;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (true) {
                sparseArrayArr = this.Q0;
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
                if (num.intValue() > 0 && (ug7Var = (ug7) sparseArrayArr[i].get(num.intValue())) != null && (message = ug7Var.k) != null && message.noforwards) {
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

    public final void f1(ArrayList arrayList, boolean z) {
        tya tyaVar = this.S;
        if (tyaVar == null || tyaVar.s == null) {
            return;
        }
        e eVar = this.i1;
        if (z && arrayList.size() > eVar.getMessagesController().q4.z2.f()) {
            y40.w(on6.G(eVar.getMessagesController().q4.z2.f(), "StoriesPinLimit", new Object[0]), d51.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        onb onbVar = tyaVar.s;
        int i = onbVar.c;
        ArrayList arrayList2 = onbVar.g;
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
        boolean z3 = arrayList3.size() > ep7.s1(i).q4.z2.f();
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
                onbVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = ep7.s1(i).j1(onbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new hi2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            y40.w(on6.G(eVar.getMessagesController().q4.z2.f(), "StoriesPinLimit", new Object[0]), d51.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            d51.b0(eVar).I(R.raw.ic_pin, cm.V2(on6.G(arrayList.size(), "StoriesPinned", new Object[0])), on6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            y40.w(on6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), d51.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final SpannableStringBuilder g() {
        if (this.L1 == null) {
            this.L1 = new SpannableStringBuilder();
            boolean n0 = n0();
            SpannableStringBuilder spannableStringBuilder = this.L1;
            if (n0) {
                spannableStringBuilder.append((CharSequence) on6.M0(2131746308, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.L1.setSpan(new mq2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.L1.append((CharSequence) "  ").append((CharSequence) on6.M0(2131744333, null));
            }
        }
        return this.L1;
    }

    public final boolean g0(int i) {
        if (i == 0) {
            return true;
        }
        if (((i == 8 || y0(i)) && TextUtils.isEmpty(getStoriesHashtag())) || i == 9 || i == 11 || i == 13) {
            return true;
        }
        return i == 14 && this.O != null;
    }

    public final boolean g1(MotionEvent motionEvent, boolean z) {
        hza hzaVar;
        lxa lxaVar;
        int closestTab = getClosestTab();
        hya hyaVar = this.z0;
        int i = -1;
        int i3 = hyaVar.S.get(hyaVar.n + (z ? 1 : -1), -1);
        pxa pxaVar = this.P;
        if (pxaVar != null) {
            if (y0(closestTab) || closestTab == 8) {
                o3d o3dVar = pxaVar.b;
                i = o3dVar.f0.get(o3dVar.J + (z ? 1 : -1), -1);
            } else if (y0(i3) || i3 == 8) {
                i = pxaVar.getCurrentAlbumId();
            }
            if (i == 0) {
                i3 = 8;
            } else if (i > 0) {
                i3 = y1(i).a;
            }
        }
        if (i3 >= 0) {
            if (this.e0 == null || q()) {
                this.f0 = V(0.0f);
                O1(0.0f);
            } else {
                setSearchItemVisibility(x0() ? 8 : 4);
                this.f0 = 0.0f;
            }
            if ((!this.M0 || getSelectedTab() != 11) && (!p() || !this.p1 || (getClosestTab() != 8 && !y0(getClosestTab())))) {
                hza[] hzaVarArr = this.b0;
                hza hzaVar2 = hzaVarArr[0];
                if (hzaVar2 != null && hzaVar2.y == 13 && (lxaVar = this.N) != null) {
                    ts0 ts0Var = lxaVar.n;
                    if (!z) {
                    }
                }
                hza hzaVar3 = hzaVarArr[0];
                mxa mxaVar = this.O;
                if (hzaVar3 != null && hzaVar3.y == 14 && mxaVar != null) {
                    ts0 ts0Var2 = mxaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.p1 || (hzaVar = hzaVarArr[0]) == null || hzaVar.y != 13) && ((mxaVar == null || !mxaVar.h()) && (pxaVar == null || !pxaVar.f))) {
                    K1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    i0();
                    this.l1 = false;
                    this.k1 = true;
                    this.m1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    hyaVar.setEnabled(false);
                    hza hzaVar4 = hzaVarArr[1];
                    hzaVar4.y = i3;
                    hzaVar4.setVisibility(0);
                    this.Y0 = z;
                    C1(true);
                    if (z) {
                        hzaVarArr[1].setTranslationX(hzaVarArr[0].getMeasuredWidth());
                    } else {
                        hzaVarArr[1].setTranslationX(-hzaVarArr[0].getMeasuredWidth());
                    }
                    Y0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public SparseArray<ug7> getActionModeSelected() {
        return this.Q0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        hza hzaVar;
        hza hzaVar2;
        onb onbVar;
        onb onbVar2;
        float f = 1.0f;
        hza[] hzaVarArr = this.b0;
        if (hzaVarArr != null && (hzaVar = hzaVarArr[0]) != null && (hzaVar2 = hzaVarArr[1]) != null && hzaVar.r != null && hzaVar2.r != null) {
            int i = hzaVar.y;
            int i3 = hzaVar2.y;
            boolean z = y0(i) || i == 8;
            boolean z2 = y0(i3) || i3 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - hzaVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - hzaVarArr[1].r.getVisibilityFactor();
                j0b A1 = A1(hzaVarArr[0].y);
                if (i == 8 || (A1 != null && (onbVar2 = A1.s) != null && onbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                j0b A12 = A1(i3);
                if (i3 != 8 && (A12 == null || (onbVar = A12.s) == null || onbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return cm.U1(visibilityFactor, f, Math.abs(hzaVarArr[0].getTranslationX() / hzaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[1];
        if (hzaVar != null && hzaVar.getVisibility() == 0) {
            if (this.X0 && !this.Z0) {
                return hzaVarArr[1].y;
            }
            if (Math.abs(hzaVarArr[1].getTranslationX()) < hzaVarArr[1].getMeasuredWidth() / 2.0f) {
                return hzaVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public bn9 getCurrentListView() {
        rya ryaVar;
        hza hzaVar = this.b0[0];
        int i = hzaVar.y;
        return i == 13 ? this.N.getCurrentListView() : i == 14 ? this.O.getCurrentListView() : (i != 12 || (ryaVar = this.M) == null) ? hzaVar.h : ryaVar.a.D0;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.g1[0].q;
    }

    public TextView getSaveItem() {
        return this.h0;
    }

    public t7 getSearchItem() {
        return this.e0;
    }

    public ei9 getSearchOptionsItem() {
        return this.j0;
    }

    public int getSectionContentAboveTop() {
        if (this.Q1) {
            return Math.min(this.U1, this.S1);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.z0.getCurrentTabId();
        pxa pxaVar = this.P;
        if (pxaVar != null && currentTabId == 8) {
            int currentAlbumId = pxaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return y1(currentAlbumId).a;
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
            hza[] hzaVarArr = this.b0;
            if (i >= hzaVarArr.length) {
                return f;
            }
            hza hzaVar = hzaVarArr[i];
            if (hzaVar != null) {
                f = ((1.0f - Math.abs(hzaVar.getTranslationX() / getWidth())) * hzaVar.y) + f;
            }
            i++;
        }
    }

    public ArrayList<o7c> getThemeDescriptions() {
        ArrayList<o7c> arrayList = new ArrayList<>();
        arrayList.add(new o7c(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.t6));
        int i = j6c.t8;
        arrayList.add(new o7c(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        t7 t7Var = this.l0;
        if (t7Var != null) {
            arrayList.add(new o7c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        }
        t7 t7Var2 = this.k0;
        if (t7Var2 != null) {
            arrayList.add(new o7c(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = j6c.s8;
        ImageView imageView = this.t0;
        arrayList.add(new o7c(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (n7c) null, i3));
        arrayList.add(new o7c(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (n7c) null, j6c.pi));
        hya hyaVar = this.z0;
        arrayList.add(new o7c(hyaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.oi));
        arrayList.add(new o7c(hyaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.ni));
        arrayList.add(new o7c(hyaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.qi));
        eya eyaVar = this.I0;
        if (eyaVar != null) {
            arrayList.add(new o7c(eyaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (n7c) null, j6c.p7));
            arrayList.add(new o7c(eyaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (n7c) null, j6c.o7));
            arrayList.add(new o7c(eyaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (n7c) null, j6c.s7));
            arrayList.add(new o7c(eyaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (n7c) null, j6c.u7));
        }
        final int i4 = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i4 >= hzaVarArr.length) {
                return arrayList;
            }
            n7c n7cVar = new n7c() { // from class: gxa
                @Override // n7c
                public final void b() {
                    hza[] hzaVarArr2 = m0b.this.b0;
                    int i5 = i4;
                    txa txaVar = hzaVarArr2[i5].h;
                    if (txaVar != null) {
                        int childCount = txaVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = hzaVarArr2[i5].h.getChildAt(i6);
                            if (childAt instanceof q0b) {
                                q0b q0bVar = (q0b) childAt;
                                for (int i7 = 0; i7 < 6; i7++) {
                                    q0bVar.a[i7].e.invalidate();
                                }
                            } else if (childAt instanceof cb9) {
                                ((cb9) childAt).y(0);
                            } else if (childAt instanceof wtc) {
                                ((wtc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // n7c
                public final void a(float f) {
                }
            };
            arrayList.add(new o7c(hzaVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m8));
            arrayList.add(new o7c(hzaVarArr[i4].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.c6));
            arrayList.add(new o7c(hzaVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
            int i5 = j6c.b6;
            arrayList.add(new o7c(hzaVarArr[i4].h, 0, new Class[]{tm6.class}, new String[]{"progressBar"}, (Drawable[]) null, (n7c) null, i5));
            arrayList.add(new o7c(hzaVarArr[i4].h, 0, new Class[]{wtc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, n7cVar, j6c.h6));
            arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.I7));
            arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.J7));
            arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.K7));
            arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.L7));
            arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.M7));
            arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.N7));
            arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.O7));
            int i6 = j6c.c7;
            arrayList.add(new o7c(hzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{jwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i6));
            int i7 = j6c.e7;
            arrayList.add(new o7c(hzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{jwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i7));
            arrayList.add(new o7c(hzaVarArr[i4].h, 8, new Class[]{jwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (n7c) null, j6c.ij));
            arrayList.add(new o7c(hzaVarArr[i4].h, 0, new Class[]{tm6.class}, new String[]{"progressBar"}, (Drawable[]) null, (n7c) null, i5));
            arrayList.add(new o7c(hzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{fwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i6));
            arrayList.add(new o7c(hzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{fwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i7));
            arrayList.add(new o7c(hzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{mwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i6));
            arrayList.add(new o7c(hzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{mwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i7));
            arrayList.add(new o7c(hzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{q0b.class}, (Paint) null, (Drawable[]) null, n7cVar, i6));
            arrayList.add(new o7c(hzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{q0b.class}, (Paint) null, (Drawable[]) null, n7cVar, i7));
            arrayList.add(new o7c(hzaVarArr[i4].h, 0, new Class[]{r03.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (n7c) null, j6c.ui));
            arrayList.add(new o7c(hzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{r03.class}, (Paint) null, (Drawable[]) null, n7cVar, i6));
            arrayList.add(new o7c(hzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{r03.class}, (Paint) null, (Drawable[]) null, n7cVar, i7));
            arrayList.add(new o7c(hzaVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (n7c) null, j6c.V6));
            arrayList.add(new o7c(hzaVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A6));
            arrayList.add(new o7c(hzaVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.s6));
            i4++;
        }
    }

    public int getTopPanelShift() {
        return this.d2;
    }

    public final void h(kza kzaVar, e eVar, long j, int i) {
        String p = j > 0 ? muc.p(ep7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : dg2.K(ep7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        ny6.v(sb, ep7.s1(eVar.getCurrentAccount()).S2, "/", p, "/a/");
        sb.append(i);
        kzaVar.x1(R.drawable.media_share, new es9(this, sb.toString(), eVar, (byte) 26), on6.M0(2131744312, null), false, true);
    }

    public final boolean h0() {
        ArrayList arrayList;
        mxa mxaVar = this.O;
        if (mxaVar != null && mxaVar.h()) {
            return mxaVar.g();
        }
        pxa pxaVar = this.P;
        if (pxaVar == null || !pxaVar.f) {
            return false;
        }
        if (pxaVar.a()) {
            return true;
        }
        j0b reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.w1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void i(kza kzaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = kzaVar.x1(R.drawable.msg_zoomin, new Runnable(this) { // from class: ywa
            public final /* synthetic */ m0b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                m0b m0bVar = this.b;
                switch (b2) {
                    case 0:
                        m0bVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        m0bVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, on6.M0(2131748332, null), false, false);
        final byte b2 = 1;
        viewArr[1] = kzaVar.x1(R.drawable.msg_zoomout, new Runnable(this) { // from class: ywa
            public final /* synthetic */ m0b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                m0b m0bVar = this.b;
                switch (b22) {
                    case 0:
                        m0bVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        m0bVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, on6.M0(2131748331, null), false, false);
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

    public final void i0() {
        cm.r(this.D0);
        hn1 hn1Var = this.B0;
        if (hn1Var.getTag() == null) {
            return;
        }
        hn1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(hn1Var, (Property<hn1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(hn1Var, (Property<hn1, Float>) View.TRANSLATION_Y, (-cm.M(48.0f)) + this.F0));
        this.C0.setInterpolator(i83.g);
        this.C0.addListener(new jya(this, (byte) 0));
        this.C0.start();
    }

    public final void i1(gn9 gn9Var) {
        if (gn9Var instanceof g0b) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (gn9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        vza vzaVar = this.y;
        if (gn9Var == vzaVar) {
            vzaVar.r = null;
        }
    }

    public final void j(txa txaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = txaVar.getChildCount();
        View view = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = txaVar.getChildAt(i3);
            if (childAt instanceof js4) {
                view = childAt;
            }
        }
        if (view != null) {
            txaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new lya(this, txaVar, sparseBooleanArray, (js4) view, i));
    }

    public boolean j0() {
        return false;
    }

    @Override // uk3
    public final void k(yk3 yk3Var) {
        e eVar = this.i1;
        if (eVar == null || !eVar.getMessagesController().O1().J(yk3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        kub orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = yk3Var.getDialogId();
        dob a = dob.a((bn9) yk3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) ? cm.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return !(this instanceof vp5);
    }

    public final void k1(int i) {
        hya hyaVar;
        if (this.A1 || (hyaVar = this.z0) == null) {
            return;
        }
        hyaVar.h(null, i, hyaVar.T.get(i));
    }

    @Override // uk3
    public final boolean l() {
        return false;
    }

    public final void l1(float f, int i) {
        hya hyaVar = this.z0;
        if (hyaVar != null) {
            hyaVar.j(f, y0(i) ? 8 : i);
        }
        pxa pxaVar = this.P;
        if (pxaVar != null) {
            o3d o3dVar = pxaVar.b;
            if (y0(i)) {
                o3dVar.h(f, x1(i));
            } else if (i == 8) {
                o3dVar.h(f, 0);
            }
        }
    }

    public final void m(boolean z) {
        ei9 ei9Var = this.j0;
        if (ei9Var == null || this.K1 == z) {
            return;
        }
        this.K1 = z;
        if (z || ei9Var.getAnimatedDrawable().e0 >= 20) {
            ei9Var.getAnimatedDrawable().L(this.K1 ? 50 : 100);
        } else {
            ei9Var.getAnimatedDrawable().L(0);
        }
        ei9Var.getAnimatedDrawable().start();
    }

    public boolean m0() {
        return false;
    }

    public final void m1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i >= hzaVarArr.length) {
                if (this.d == 0) {
                    yya yyaVar = this.Q;
                    yyaVar.d = chatFull;
                    yyaVar.e = arrayList;
                }
                R1(true);
                for (int i3 = 0; i3 < hzaVarArr.length; i3++) {
                    hza hzaVar = hzaVarArr[i3];
                    if (hzaVar.y == 7 && hzaVar.h.getAdapter() != null) {
                        cm.s2(hzaVarArr[i3].h);
                    }
                }
                return;
            }
            hza hzaVar2 = hzaVarArr[i];
            if (hzaVar2.y == 7 && hzaVar2.h.getAdapter() != null && hzaVarArr[i].h.getAdapter().b() != 0 && this.i1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void n() {
        int i = this.R1;
        int i3 = this.d2;
        p1((cm.M(6.666f) + i) - l2, this.G0);
        int i4 = i + i3;
        p1(i4, this.z0);
        p1(i4, this.s0);
        p1(cm.M(52.0f) + i + i3, this.B0);
        p1(cm.M(4.0f) + i + i3, this.A0);
        p1(cm.M(48.0f) + i + i3, this.P);
        if (this.Z1 != i3) {
            this.Z1 = i3;
            Runnable runnable = this.Y1;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final boolean n0() {
        TLRPC.User X1;
        long j = this.a1;
        return j > 0 && (X1 = ep7.s1(this.i1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    public final void n1(int i, int i3, int i4, int i5) {
        byte b = 1;
        this.Q1 = true;
        this.R1 = i;
        this.S1 = i3;
        this.T1 = i4;
        this.M1 = i5;
        n();
        mxa mxaVar = this.O;
        if (mxaVar != null) {
            if (mxaVar.Q != i3 || mxaVar.R != i4) {
                mxaVar.Q = i3;
                mxaVar.R = i4;
                mxaVar.setClipChildren(i3 == 0 && i4 == 0);
                mxaVar.h.setClipChildren(i3 == 0 && i4 == 0);
                mxaVar.q();
            }
            I1();
        }
        for (hza hzaVar : this.b0) {
            if (hzaVar != null) {
                hzaVar.setClipChildren(false);
                L1(hzaVar);
                setPageOverscan(hzaVar.h);
                int paddingTop = hzaVar.h.getPaddingTop();
                txa txaVar = hzaVar.h;
                int paddingLeft = txaVar.getPaddingLeft();
                txa txaVar2 = hzaVar.h;
                int T = T(hzaVar.y);
                txaVar2.l3 = T;
                int paddingRight = hzaVar.h.getPaddingRight();
                txa txaVar3 = hzaVar.h;
                int S = S(x0());
                txaVar3.m3 = S;
                txaVar.setPadding(paddingLeft, T, paddingRight, S);
                int paddingTop2 = paddingTop - hzaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    cm.K(hzaVar.h, new twa(hzaVar, paddingTop2, b));
                }
                hzaVar.r.setPadding(0, i, 0, i5);
                rya ryaVar = this.M;
                if (ryaVar != null && ryaVar.getParent() == hzaVar) {
                    p1(cm.M(56.0f) + i, ryaVar);
                }
                lxa lxaVar = this.N;
                if (lxaVar != null && lxaVar.getParent() == hzaVar) {
                    p1(i, lxaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final boolean o0() {
        e eVar;
        if (this.U0 == null || (eVar = this.i1) == null) {
            return false;
        }
        return dg2.V(eVar.getMessagesController().M0(Long.valueOf(this.U0.id)));
    }

    public final void o1(int i, boolean z) {
        this.r0.a(i, z);
        z2b z2bVar = this.f;
        if (z2bVar != null) {
            z2bVar.X(i, z);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i >= hzaVarArr.length) {
                return;
            }
            txa txaVar = hzaVarArr[i].h;
            if (txaVar != null) {
                txaVar.getViewTreeObserver().addOnPreDrawListener(new mya(this, i, b));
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
        m0b m0bVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        aza azaVar = this.q1;
        int i6 = 0;
        int height = azaVar.d() != null ? azaVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i3);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt == null || childAt.getVisibility() == 8) {
                m0bVar = this;
                i4 = i;
            } else if (childAt instanceof hza) {
                m0bVar = this;
                i4 = i;
                m0bVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                txa txaVar = ((hza) childAt).h;
                txaVar.setPadding(txaVar.getPaddingLeft(), txaVar.j3, txaVar.getPaddingRight(), txaVar.k3);
            } else {
                m0bVar = this;
                i4 = i;
                i5 = i3;
                m0bVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                i6++;
                this = m0bVar;
                i = i4;
                i3 = i5;
            }
            i5 = i3;
            i6++;
            this = m0bVar;
            i = i4;
            i3 = i5;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.A1) {
            e eVar = this.i1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).h() && !D() && !r0()) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.o1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.o1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    pr5 pr5Var = this.r1;
                    if (pr5Var != null) {
                        pr5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.k1 && !this.l1) {
                    if (motionEvent.getY() >= cm.M(90.0f) + this.R1) {
                        this.j1 = motionEvent.getPointerId(0);
                        this.l1 = true;
                        this.m1 = (int) motionEvent.getX();
                        this.n1 = (int) motionEvent.getY();
                        this.o1.clear();
                        return this.k1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.j1) {
                    int x = (int) (motionEvent.getX() - this.m1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.n1);
                    boolean z = this.k1;
                    hza[] hzaVarArr = this.b0;
                    if (z && (!this.Y0 ? x < 0 : x > 0)) {
                        if (!g1(motionEvent, x < 0)) {
                            this.l1 = true;
                            this.k1 = false;
                            hzaVarArr[0].setTranslationX(0.0f);
                            hzaVarArr[1].setTranslationX(this.Y0 ? hzaVarArr[0].getMeasuredWidth() : -hzaVarArr[0].getMeasuredWidth());
                            l1(0.0f, hzaVarArr[1].y);
                            Y0(getTabProgress());
                        }
                    }
                    if (this.l1 && !this.k1) {
                        if (Math.abs(x) >= cm.c1(true, 0.3f) && Math.abs(x) > abs) {
                            g1(motionEvent, x < 0);
                        }
                    } else if (this.k1) {
                        hzaVarArr[0].setTranslationX(x);
                        if (this.Y0) {
                            hzaVarArr[1].setTranslationX(hzaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            hzaVarArr[1].setTranslationX(x - hzaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / hzaVarArr[0].getMeasuredWidth();
                        if (q()) {
                            this.f0 = V(abs2);
                            O1(abs2);
                            float U = U(abs2);
                            this.g0 = U;
                            this.i0.setVisibility((U == 0.0f || !q() || m0()) ? 4 : 0);
                        } else {
                            this.f0 = 0.0f;
                        }
                        K1(false);
                        l1(abs2, hzaVarArr[1].y);
                        Y0(getTabProgress());
                        X0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.j1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    w1(motionEvent);
                }
                return this.k1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean n0 = n0();
        long j = this.a1;
        e eVar = this.i1;
        if (n0) {
            TLRPC.User X1 = ep7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
            return X1 != null && X1.bot && X1.bot_can_edit;
        }
        if (x0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().O1().g(j);
    }

    public final boolean p0() {
        if (t0()) {
            return true;
        }
        int closestTab = getClosestTab();
        if (p() && this.p1) {
            return closestTab == 8 || closestTab == 13 || y0(closestTab);
        }
        return false;
    }

    public boolean q() {
        return !(this instanceof vp5);
    }

    public void q1(boolean z) {
        if (this.p1 != z) {
            this.p1 = z;
            V0();
            byte b = 1;
            z2b z2bVar = this.f;
            if (z2bVar != null) {
                if (z) {
                    Q1();
                    z2bVar.e0();
                } else {
                    z2bVar.J();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.C1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.s0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.C1 = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.C1.setDuration(180L);
            this.C1.addListener(new tsa(b, this, z));
            this.C1.start();
            if (z) {
                Q1();
            }
        }
    }

    public final boolean r0() {
        hza[] hzaVarArr = this.b0;
        if (hzaVarArr == null) {
            return false;
        }
        for (hza hzaVar : hzaVarArr) {
            if (hzaVar != null && hzaVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final boolean s() {
        hza hzaVar;
        hza[] hzaVarArr = this.b0;
        if (hzaVarArr != null && (hzaVar = hzaVarArr[0]) != null) {
            boolean l0 = l0(hzaVar.y);
            int i = this.d1[l0 ? 1 : 0];
            if (i != R(l0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean s0() {
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[0];
        return (hzaVar == null || hzaVar.h.getFastScroll() == null || !hzaVarArr[0].h.getFastScroll().n) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s1(int i, boolean z) {
        int i3;
        hza P;
        mza mzaVar;
        if (z && getY() != 0.0f && this.c) {
            return;
        }
        if (z && l0(i) && W(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.a1);
        bundle.putLong("topic_id", this.d);
        b0b[] b0bVarArr = this.g1;
        if (z && (P = P(0)) != null) {
            ArrayList arrayList = b0bVarArr[0].e;
            int K0 = P.s.K0();
            if (K0 >= 0) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        mzaVar = null;
                        break;
                    } else {
                        if (K0 <= ((mza) arrayList.get(i4)).b) {
                            mzaVar = (mza) arrayList.get(i4);
                            break;
                        }
                        i4++;
                    }
                }
                if (mzaVar == null) {
                    mzaVar = (mza) y40.g(1, arrayList);
                }
                if (mzaVar != null) {
                    i3 = mzaVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    pa1 pa1Var = new pa1(b0bVarArr[0].q, i3, bundle);
                    pa1Var.Q = new d99((Object) this, (byte) 11);
                    this.i1.presentFragment(pa1Var);
                }
            }
        }
        i3 = 0;
        if (i != 9) {
        }
        pa1 pa1Var2 = new pa1(b0bVarArr[0].q, i3, bundle);
        pa1Var2.Q = new d99((Object) this, (byte) 11);
        this.i1.presentFragment(pa1Var2);
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        TLRPC.ChatFull chatFull2 = this.U0;
        boolean z = chatFull2 != null && chatFull2.stories_pinned_available;
        this.U0 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.T0 == 0) {
                this.T0 = -j;
                int i = 0;
                while (true) {
                    b0b[] b0bVarArr = this.g1;
                    if (i >= b0bVarArr.length) {
                        break;
                    }
                    if (b0bVarArr[i].b[1].size() == 0) {
                        b0b b0bVar = b0bVarArr[i];
                        b0bVar.j[1] = this.U0.migrated_from_max_id;
                        b0bVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.U0;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        hya hyaVar = this.z0;
        if (hyaVar != null) {
            hyaVar.setInitialTabId(m0() ? 9 : 8);
        }
        R1(true);
        C1(false);
    }

    public void setCommonGroupsCount(int i) {
        if (this.d == 0) {
            this.O0[6] = i;
        }
        R1(true);
        z();
    }

    public void setForwardRestrictedHint(pr5 pr5Var) {
        this.r1 = pr5Var;
    }

    public void setMergeDialogId(long j) {
        this.T0 = j;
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
        R1(true);
        z();
        if (iArr2[0] >= 0) {
            L0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.Y1 = runnable;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i3, int i4, int i5) {
        this.z1 = i3;
        int i6 = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i6 >= hzaVarArr.length) {
                break;
            }
            hzaVarArr[i6].setTranslationY(this.z1);
            i6++;
        }
        ep3 ep3Var = this.G0;
        if (ep3Var == null) {
            eya eyaVar = this.I0;
            if (eyaVar != null) {
                eyaVar.setTranslationY(cm.M(48.0f) + i3);
            }
        } else if (ep3Var != null) {
            ep3Var.setTranslationY(this.z1);
        }
        this.F0 = i3;
        hn1 hn1Var = this.B0;
        hn1Var.setTranslationY((hn1Var.getTag() == null ? -cm.M(48.0f) : 0) + this.F0);
    }

    public void setPagesBackground(lza lzaVar) {
        this.N1 = lzaVar;
        for (hza hzaVar : this.b0) {
            if (hzaVar != null) {
                L1(hzaVar);
                hzaVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(b95 b95Var) {
        this.V1 = b95Var;
        mxa mxaVar = this.O;
        if (mxaVar != null) {
            mxaVar.setGlassEngine(b95Var);
        }
        for (hza hzaVar : this.b0) {
            if (hzaVar != null) {
                hzaVar.h.setCaptureSectionsDecoratorAllowed(true);
                b95Var.b(hzaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.M1 != i) {
            this.M1 = i;
            hza[] hzaVarArr = this.b0;
            if (hzaVarArr != null) {
                for (hza hzaVar : hzaVarArr) {
                    if (hzaVar != null) {
                        txa txaVar = hzaVar.h;
                        int paddingLeft = txaVar.getPaddingLeft();
                        txa txaVar2 = hzaVar.h;
                        int i3 = txaVar2.j3;
                        int paddingRight = txaVar2.getPaddingRight();
                        txa txaVar3 = hzaVar.h;
                        int S = S(x0());
                        txaVar3.m3 = S;
                        txaVar.setPadding(paddingLeft, i3, paddingRight, S);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.U1 != i) {
            this.U1 = i;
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
            hza[] hzaVarArr = this.b0;
            if (i >= hzaVarArr.length) {
                return;
            }
            G1(hzaVarArr[i], true);
            i++;
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        TLRPC.UserFull userFull2 = this.V0;
        boolean z = userFull2 != null && userFull2.stories_pinned_available;
        this.V0 = userFull;
        R1(true);
        if (userFull == null || z == userFull.stories_pinned_available) {
            return;
        }
        k1(8);
    }

    public void setVisibleHeight(int i) {
        int M;
        this.B1 = i;
        int i3 = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i3 >= hzaVarArr.length) {
                break;
            }
            dya dyaVar = hzaVarArr[i3].r;
            int measuredHeight = getMeasuredHeight();
            hza hzaVar = hzaVarArr[i3];
            dya dyaVar2 = hzaVar.r;
            int i4 = hzaVar.y;
            boolean z = i4 == 8 || y0(i4);
            int M2 = cm.M(12.0f) + cm.M(48.0f) + this.R1 + (z ? cm.M(42.0f) : 0);
            if (dyaVar2.a.getMeasuredHeight() > 0) {
                M = dyaVar2.a.getMeasuredHeight();
            } else {
                M = cm.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, cm.M(30.0f) + (((M2 << 1) + M) - (dyaVar2.getPaddingTop() - dyaVar2.getPaddingBottom()))))) / 2.0f;
            dyaVar.setTranslationY(f);
            hzaVarArr[i3].n.setTranslationY(-f);
            i3++;
        }
        lxa lxaVar = this.N;
        if (lxaVar != null) {
            lxaVar.setVisibleHeight(i);
        }
        mxa mxaVar = this.O;
        if (mxaVar != null) {
            mxaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        hza hzaVar;
        hza[] hzaVarArr = this.b0;
        if (hzaVarArr != null && (hzaVar = hzaVarArr[0]) != null && (!this.b1 || !l0(hzaVar.y))) {
            boolean l0 = l0(hzaVarArr[0].y);
            int i = this.d1[l0 ? 1 : 0];
            if (i != R(l0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        mxa mxaVar = this.O;
        if (mxaVar != null && mxaVar.h()) {
            return true;
        }
        pxa pxaVar = this.P;
        return pxaVar != null && pxaVar.f;
    }

    public final void t1(int i) {
        int x1 = x1(getClosestTab());
        pxa pxaVar = this.P;
        if (x1 != i) {
            if (pxaVar != null) {
                pxaVar.b.f(i, pxaVar.d.i(i));
                return;
            }
            return;
        }
        pxaVar.setReorderingAlbums(true);
        l0b y1 = y1(i);
        k0b k0bVar = y1.c;
        hza P = P(y1.a);
        if (P == null) {
            return;
        }
        txa txaVar = P.h;
        for (int i3 = 0; i3 < txaVar.getChildCount(); i3++) {
            View childAt = txaVar.getChildAt(i3);
            if (childAt instanceof p0b) {
                ((p0b) childAt).l(true, true);
            }
        }
        if (k0bVar != null) {
            if (!k0bVar.y) {
                k0bVar.y = true;
            }
            this.w1 = k0bVar.P();
        }
        K1(true);
    }

    public final boolean u0(int i) {
        return i == 7 ? this.q1.e0() : (v0() || i == 0 || l0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    public final void u1() {
        int i = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i >= hzaVarArr.length) {
                return;
            }
            int childCount = hzaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = hzaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof r03) {
                    ImageReceiver photoImage = ((r03) childAt).getPhotoImage();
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

    @Override // c6c
    public final void updateColors() {
        try {
            this.t1.a(c0(j6c.X5));
            af0 af0Var = this.u0;
            if (af0Var != null) {
                af0Var.a(c0(j6c.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(j6c.s8));
            }
            E1();
            invalidate();
            for (hza hzaVar : this.b0) {
                if (hzaVar != null && hzaVar.P) {
                    hzaVar.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public boolean v0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void v1(boolean z) {
        l0b y1 = y1(x1(getClosestTab()));
        k0b k0bVar = y1.c;
        if (k0bVar != null && k0bVar.s != null) {
            ArrayList P = k0bVar.P();
            ArrayList arrayList = this.w1;
            boolean z2 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.w1 == null || z2) {
                    k0bVar.s.C(P, true);
                }
            } else if (z2) {
                k0bVar.s.C(this.w1, false);
                k0bVar.f();
            }
        }
        this.w1 = null;
        pxa pxaVar = this.P;
        if (z) {
            pxaVar.setReorderingAlbums(false);
        } else {
            pxaVar.d(false, false);
        }
        hza P2 = P(y1.a);
        if (P2 != null) {
            txa txaVar = P2.h;
            for (int i = 0; i < txaVar.getChildCount(); i++) {
                View childAt = txaVar.getChildAt(i);
                if (childAt instanceof p0b) {
                    ((p0b) childAt).l(false, true);
                }
            }
        }
        if (k0bVar == null || !k0bVar.y) {
            return;
        }
        k0bVar.y = false;
    }

    public final void w() {
        zg5 zg5Var;
        View[] viewPages;
        lxa lxaVar = this.N;
        if (lxaVar != null && (viewPages = lxaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof dt0) {
                    ((dt0) view).h.c();
                }
            }
        }
        hza[] hzaVarArr = this.b0;
        if (hzaVarArr != null) {
            for (hza hzaVar : hzaVarArr) {
                if (hzaVar != null && (zg5Var = hzaVar.O) != null) {
                    zg5Var.c();
                }
            }
        }
    }

    public boolean w0() {
        return false;
    }

    public final void w1(MotionEvent motionEvent) {
        float f;
        float f2;
        float measuredWidth;
        VelocityTracker velocityTracker = this.o1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.J0);
            byte b = 1;
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.o1.getXVelocity();
                f2 = this.o1.getYVelocity();
                if (!this.k1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    g1(motionEvent, f < 0.0f);
                }
            }
            if (this.k1) {
                hza[] hzaVarArr = this.b0;
                float x = hzaVarArr[0].getX();
                this.W0 = new AnimatorSet();
                this.Z0 = Math.abs(x) < ((float) hzaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new vha(this, (byte) 9));
                boolean z = this.Z0;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.Y0;
                    AnimatorSet animatorSet = this.W0;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(hzaVarArr[0], (Property<hza, Float>) property, 0.0f), ObjectAnimator.ofFloat(hzaVarArr[1], (Property<hza, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(hzaVarArr[0], (Property<hza, Float>) property, 0.0f), ObjectAnimator.ofFloat(hzaVarArr[1], (Property<hza, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = hzaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.Y0;
                    AnimatorSet animatorSet2 = this.W0;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(hzaVarArr[0], (Property<hza, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(hzaVarArr[1], (Property<hza, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(hzaVarArr[0], (Property<hza, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(hzaVarArr[1], (Property<hza, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.W0.setInterpolator(i2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (cm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.W0.setDuration(Math.max(v18.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.W0.addListener(new jya(this, b));
                this.W0.start();
                this.X0 = true;
                this.k1 = false;
                X0();
            } else {
                this.l1 = false;
                setHeaderEnabled(true);
                this.z0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.o1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.o1 = null;
            }
        }
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        lxa lxaVar;
        rya ryaVar;
        mxa mxaVar;
        hza[] hzaVarArr = this.b0;
        int length = hzaVarArr.length;
        for (int i = 0; i < length; i++) {
            hza hzaVar = hzaVarArr[i];
            if (hzaVar != null && hzaVar.getVisibility() == 0) {
                if (hzaVar.S != null) {
                    RectF rectF2 = this.X1;
                    if (s3d.c(hzaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        hzaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (hzaVar.y == 14 && (mxaVar = this.O) != null && mxaVar.getParent() == hzaVar) {
                    for (View view : mxaVar.h.getViewPages()) {
                        if ((view instanceof aa9) && view.getVisibility() == 0) {
                            za zaVar = ((aa9) view).f;
                            um0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    bn9 currentListView = (hzaVar.y == 12 && (ryaVar = this.M) != null && ryaVar.getParent() == hzaVar) ? ryaVar.a.D0 : (hzaVar.y == 13 && (lxaVar = this.N) != null && lxaVar.getParent() == hzaVar) ? lxaVar.getCurrentListView() : hzaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        um0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public boolean x0() {
        return false;
    }

    public final int x1(int i) {
        l0b z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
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
        m0b m0bVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        hza P = P(0);
        if (P != null && P.getMeasuredHeight() > 0 && P.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(P.getMeasuredWidth(), P.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                pj4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.v1 = true;
                P.h.draw(new Canvas(bitmap2));
                View view = new View(P.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                P.addView(view);
                m0bVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new i32(m0bVar, view, P, bitmap2, (byte) 5)).start();
                P.h.setAlpha(0.0f);
                P.h.animate().alpha(1.0f).setUpdateListener(new vha(P, (byte) 10)).setDuration(200L).start();
                e0b e0bVar = m0bVar.h1;
                int[] iArr = e0bVar.c;
                arrayList = e0bVar.n[0].a;
                b0b[] b0bVarArr = m0bVar.g1;
                b0b b0bVar = b0bVarArr[0];
                int[] iArr2 = b0bVar.f;
                iArr2[1] = 0;
                b = b0bVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                b0bVar.h = false;
                long j = m0bVar.a1;
                m0bVar.A0(0, !gl3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                m0bVar.L0(false);
                m0bVar.q1.c0();
                boolean B = gl3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    ug7 ug7Var = (ug7) arrayList.get(i);
                    b0b b0bVar2 = b0bVarArr[0];
                    byte b2 = b0bVar2.q;
                    if (b2 == 0) {
                        b0bVar2.a(ug7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (ug7.W3(ug7Var.k)) {
                            b0bVarArr[0].a(ug7Var, 0, false, B);
                        }
                    } else if (!ug7.W3(ug7Var.k)) {
                        b0bVarArr[0].a(ug7Var, 0, false, B);
                    }
                }
            }
        }
        m0bVar = this;
        e0b e0bVar2 = m0bVar.h1;
        int[] iArr3 = e0bVar2.c;
        arrayList = e0bVar2.n[0].a;
        b0b[] b0bVarArr2 = m0bVar.g1;
        b0b b0bVar3 = b0bVarArr2[0];
        int[] iArr22 = b0bVar3.f;
        iArr22[1] = 0;
        b = b0bVar3.q;
        if (b != 0) {
        }
        b0bVar3.h = false;
        long j3 = m0bVar.a1;
        m0bVar.A0(0, !gl3.B(j3) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        m0bVar.L0(false);
        m0bVar.q1.c0();
        boolean B2 = gl3.B(j3);
        while (i < arrayList.size()) {
        }
    }

    public final l0b y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.a2;
        l0b l0bVar = (l0b) hashMap.get(valueOf);
        if (l0bVar != null) {
            return l0bVar;
        }
        l0b l0bVar2 = new l0b(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), l0bVar2);
        this.b2.put(Integer.valueOf(l0bVar2.a), Integer.valueOf(i));
        return l0bVar2;
    }

    public final void z() {
        hya hyaVar = this.z0;
        if (hyaVar.e(hyaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = hyaVar.getFirstTabId();
        hyaVar.setInitialTabId(firstTabId);
        this.b0[0].y = firstTabId;
        C1(false);
    }

    public final boolean z0() {
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || y0(getClosestTab())) && this.p1)) {
            return false;
        }
        mxa mxaVar = this.O;
        if (mxaVar != null && mxaVar.h()) {
            return false;
        }
        pxa pxaVar = this.P;
        return ((pxaVar != null && pxaVar.f) || r0() || this.X0) ? false : true;
    }

    public final l0b z1(int i) {
        Integer num = (Integer) this.b2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (l0b) this.a2.get(num);
    }

    public void P0() {
    }

    public void V0() {
    }

    @Override // uk3
    public final void r() {
    }

    public void O0(SparseArray sparseArray) {
    }

    public void W0(boolean z) {
    }

    public int h1(int i) {
        return i;
    }

    @Override // uk3
    public final void o(yk3 yk3Var) {
    }

    @Override // uk3
    public final void u(yk3 yk3Var) {
    }

    @Override // uk3
    public final void v(yk3 yk3Var) {
    }
}

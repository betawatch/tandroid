package org.telegram.ui;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.Dialog;
import android.app.KeyguardManager;
import android.app.PictureInPictureUiState;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.StrictMode;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.gms.common.api.Status;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.l;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class LaunchActivity extends ti0 implements fr5, uv7, tm3 {
    public static final String I1 = UUID.randomUUID().toString();
    public static final Pattern J1 = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");
    public static boolean K1;
    public static int L1;
    public static boolean M1;
    public static LaunchActivity N1;
    public static Pattern O1;
    public static ju P1;
    public static LaunchActivity Q1;
    public xz0 A0;
    public ze A1;
    public uu3 B0;
    public ze B1;
    public c88 C0;
    public boolean C1;
    public long D1;
    public nfe E0;
    public int[] E1;
    public tm0 F0;
    public ValueAnimator F1;
    public onb G1;
    public ze H0;
    public int H1;
    public View I0;
    public ze J0;
    public boolean K0;
    public HashMap L0;
    public HashMap M0;
    public Intent N0;
    public boolean O0;
    public boolean P0;
    public boolean Q0;
    public boolean R0;
    public String S0;
    public String T0;
    public boolean U;
    public w1d U0;
    public String V;
    public zie V0;
    public String W;
    public TLRPC.TL_theme W0;
    public CharSequence X;
    public boolean X0;
    public ArrayList Y;
    public ze Y0;
    public ArrayList Z;
    public ArrayList a0;
    public boolean a1;
    public Uri b0;
    public uca b1;
    public String c0;
    public qu3 c1;
    public ArrayList d0;
    public ArrayList e0;
    public Uri f0;
    public int g0;
    public h64 h1;
    public gl i1;
    public ezf j1;
    public dc5 k0;
    public boolean k1;
    public ArrayList l0;
    public nw4 l1;
    public ArrayList m0;
    public w86 m1;
    public String n0;
    public x86 n1;
    public ActionMode o0;
    public boolean o1;
    public boolean p0;
    public Dialog p1;
    public vle q0;
    public u51 r0;
    public boolean r1;
    public ActionBarLayout s0;
    public fha s1;
    public ActionBarLayout t0;
    public fha t1;
    public ActionBarLayout u0;
    public y86 v0;
    public h86 v1;
    public FrameLayout w0;
    public mg2 w1;
    public pa1 x0;
    public boolean x1;
    public sx5 y0;
    public ViewGroup y1;
    public u86 z0;
    public final a38 z1;
    public final ArrayList T = new ArrayList();
    public final ArrayList h0 = new ArrayList();
    public final ArrayList i0 = new ArrayList();
    public final ArrayList j0 = new ArrayList();
    public final ArrayList D0 = new ArrayList();
    public final ArrayList G0 = new ArrayList();
    public boolean Z0 = false;
    public final ArrayList d1 = new ArrayList();
    public final SparseIntArray e1 = new SparseIntArray();
    public int f1 = 5934;
    public final s86 g1 = new s86();
    public int q1 = -1;
    public boolean u1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.z1 = new a38(this);
        this.H1 = 0;
    }

    public static void D0(j5 j5Var, zm3 zm3Var, CharSequence charSequence, long j, xa7 xa7Var, long j2, boolean z, int i, int i2) {
        ana anaVar;
        ana anaVar2;
        int i3 = j5Var.a;
        boolean z2 = zm3Var == null || (anaVar2 = zm3Var.L2) == null || anaVar2.n;
        j2d j2dVar = null;
        if (z2 && zm3Var != null && (anaVar = zm3Var.L2) != null) {
            j2dVar = anaVar.getLoadedWebPage();
        }
        j2d j2dVar2 = j2dVar;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        if (j2dVar2 == null && z2) {
            vfa.Z(j5Var, charSequence, j, j2, z, i, i2);
            return;
        }
        CharSequence G = vfa.G(charSequence);
        if (G == null || G.length() == 0) {
            return;
        }
        CharSequence[] charSequenceArr = {G};
        vfa.B(i3).q0(tfa.c(charSequenceArr[0].toString(), j, xa7Var, xa7Var, j2dVar2, z2, sy6.e0(i3).Z(charSequenceArr, true, true), null, null, z, i, i2, null, false));
    }

    public static void E(int i) {
        LaunchActivity launchActivity = Q1;
        if (launchActivity != null) {
            launchActivity.D(i);
        }
    }

    public static void H0(LaunchActivity launchActivity, int i, ppb ppbVar, String str, boolean z) {
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            long j = ppbVar.bot_id;
            zwf b = zwf.b(i, j, j, ppbVar.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.P() == null || launchActivity.P().m(b) == null) {
                qzc b2 = gj7.w1(i).b2(Long.valueOf(ppbVar.bot_id));
                String I12 = b2 == null ? null : gj7.w1(i).I1(b2.restriction_reason);
                if (!TextUtils.isEmpty(I12)) {
                    gj7.w1(i);
                    gj7.m5(I12, R);
                    return;
                }
                ny0 ny0Var = new ny0(launchActivity, R.getResourceProvider());
                ny0Var.F0 = false;
                ny0Var.B(z);
                ny0Var.p0 = launchActivity;
                ny0Var.x(R, b);
                ny0Var.show();
            }
        }
    }

    public static void L() {
        ArrayList<zh0> arrayList;
        org.telegram.ui.ActionBar.e T = T();
        if (T != null) {
            x54 v = T.getParentLayout() instanceof ActionBarLayout ? ((ActionBarLayout) T.getParentLayout()).v() : null;
            if (v != null && (arrayList = v.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    v.sheetsStack.get(size).a(true);
                }
            }
            ArrayList<zh0> arrayList2 = T.sheetsStack;
            if (arrayList2 != null) {
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    T.sheetsStack.get(size2).a(true);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = ny0.e1.iterator();
            while (it.hasNext()) {
                arrayList3.add((ny0) it.next());
            }
            int size3 = arrayList3.size();
            int i = 0;
            while (i < size3) {
                Object obj = arrayList3.get(i);
                i++;
                ((ny0) obj).m(true);
            }
        }
    }

    public static org.telegram.ui.ActionBar.e N() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.e0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.W) != null) {
            return actionBarLayout.r();
        }
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && !launchActivity.T.isEmpty()) {
            return ((ActionBarLayout) ((jr5) h50.g(1, N1.T))).r();
        }
        LaunchActivity launchActivity2 = N1;
        if (launchActivity2 == null || launchActivity2.O() == null) {
            return null;
        }
        return ((ActionBarLayout) N1.O()).r();
    }

    public static org.telegram.ui.ActionBar.e R() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.e0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.W) != null) {
            return actionBarLayout.getLastFragment();
        }
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && !launchActivity.T.isEmpty()) {
            return ((jr5) h50.g(1, N1.T)).getLastFragment();
        }
        LaunchActivity launchActivity2 = N1;
        if (launchActivity2 == null || launchActivity2.O() == null) {
            return null;
        }
        return N1.O().getLastFragment();
    }

    public static org.telegram.ui.ActionBar.e T() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.e0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.W) != null) {
            return actionBarLayout.getSafeLastFragment();
        }
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && !launchActivity.T.isEmpty()) {
            return ((jr5) h50.g(1, N1.T)).getSafeLastFragment();
        }
        LaunchActivity launchActivity2 = N1;
        if (launchActivity2 == null || launchActivity2.O() == null) {
            return null;
        }
        return N1.O().getSafeLastFragment();
    }

    public static String U(int i, String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        return str2 == null ? ki6.M0(i, str) : str2;
    }

    public static int V(Uri uri) {
        String query = uri.getPathSegments().contains(MediaStreamTrack.VIDEO_TRACK_KIND) ? uri.getQuery() : uri.getQueryParameter("t") != null ? uri.getQueryParameter("t") : null;
        if (TextUtils.isEmpty(query)) {
            return -1;
        }
        Pattern pattern = O1;
        if (pattern == null) {
            pattern = Pattern.compile("^\\??(?:(\\d+)[dD])?(?:(\\d+)h)?(?:(\\d+)[mM])?(?:(\\d+)[sS])?$");
            O1 = pattern;
        }
        try {
            Matcher matcher = pattern.matcher(query);
            if (matcher.matches()) {
                String group = matcher.group(1);
                String group2 = matcher.group(2);
                String group3 = matcher.group(3);
                String group4 = matcher.group(4);
                return ((TextUtils.isEmpty(group) ? 0 : Integer.parseInt(group)) * 86400) + ((TextUtils.isEmpty(group2) ? 0 : Integer.parseInt(group2)) * 3600) + ((TextUtils.isEmpty(group3) ? 0 : Integer.parseInt(group3)) * 60) + (TextUtils.isEmpty(group4) ? 0 : Integer.parseInt(group4));
            }
        } catch (Throwable unused) {
        }
        try {
            return Integer.parseInt(query);
        } catch (Throwable unused2) {
            if (!query.contains(":")) {
                return -1;
            }
            String[] split = query.split(":");
            String str = split.length - 1 < 0 ? "0" : split[split.length - 1];
            String str2 = split.length - 2 < 0 ? "0" : split[split.length - 2];
            try {
                return (Integer.parseInt(split.length - 4 >= 0 ? split[split.length - 4] : "0") * 86400) + (Integer.parseInt(split.length - 3 < 0 ? "0" : split[split.length - 3]) * 3600) + (Integer.parseInt(str2) * 60) + Integer.parseInt(str);
            } catch (Exception e) {
                tg4.g(e, true);
                return -1;
            }
        }
    }

    public static void Z(View view) {
        if (view.getLayerType() != 0) {
            view.invalidate();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Z(viewGroup.getChildAt(i));
            }
        }
    }

    public static void b0(float f, float f2, float f3) {
        View decorView;
        onb onbVar;
        LaunchActivity launchActivity = N1;
        if (launchActivity == null || (decorView = launchActivity.getWindow().getDecorView()) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33 && ((onbVar = launchActivity.G1) == null || ((View) onbVar.a) != decorView)) {
            launchActivity.G1 = new onb(decorView);
        }
        onb onbVar2 = launchActivity.G1;
        if (onbVar2 != null) {
            View view = (View) onbVar2.a;
            ArrayList arrayList = onbVar2.b;
            if (arrayList.size() < 7) {
                float max = (Math.max(Math.max(srh.a(0.0f, 0.0f, f, f2), srh.a(view.getWidth(), 0.0f, f, f2)), Math.max(srh.a(0.0f, view.getHeight(), f, f2), srh.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (nm.p * 1200.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                nnb nnbVar = new nnb(f, f2, f3);
                ofFloat.addUpdateListener(new bdb(onbVar2, nnbVar, (byte) 1));
                ofFloat.addListener(new e98((Object) onbVar2, (Object) nnbVar, (byte) 22));
                ofFloat.setInterpolator(h63.g);
                ofFloat.setDuration((long) (max * 1000.0f));
                arrayList.add(nnbVar);
                onbVar2.i();
                ofFloat.start();
            }
        }
    }

    public static z86 d0() {
        LaunchActivity launchActivity = N1;
        if (launchActivity != null) {
            return new z86(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = y21.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        oj0 e = oj0.e();
        String str = e.a;
        lj0 lj0Var = (str == null || (i = e.b) == 0) ? null : new lj0(str, i, e.c);
        boolean z3 = this.u1;
        this.u1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        eg7 eg7Var = new eg7((Object) this, z3, (Object) lj0Var, (byte) 28);
        ((ApplicationLoaderImpl) aVar).getClass();
        oj0.e().a(eg7Var, z);
    }

    public final int A0(final int i, final j66 j66Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final tub tubVar, final Runnable runnable, final String str, final int i2, final int i3) {
        if (tubVar == null) {
            return 0;
        }
        final byd bydVar = new byd();
        bydVar.peer = gj7.o1(tubVar);
        bydVar.msg_id = num2 != null ? num.intValue() : (int) l.longValue();
        return ConnectionsManager.getInstance(i).sendRequest(bydVar, new RequestDelegate() { // from class: z66
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.I1;
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i4 = i;
                final tub tubVar2 = tubVar;
                final Long l2 = l;
                final Integer num4 = num2;
                final Integer num5 = num;
                final Runnable runnable2 = runnable;
                final String str3 = str;
                final Integer num6 = num3;
                final byte[] bArr2 = bArr;
                final int i5 = i2;
                final int i6 = i3;
                final byd bydVar2 = bydVar;
                final j66 j66Var2 = j66Var;
                nm.h3(new Runnable() { // from class: j76
                    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(5:3|(1:5)|6|7|(5:14|(3:16|(1:18)|19)(3:33|(1:(1:36)(1:(1:39)(1:40)))(1:(1:(1:43)(1:(1:45)(1:46))))|37)|20|(2:31|32)|(2:23|29)(1:30)))|47|48|(1:50)|20|(0)|(0)(0)|(1:(0))) */
                    /* JADX WARN: Code restructure failed: missing block: B:52:0x0141, code lost:
                    
                        r0 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:53:0x0142, code lost:
                    
                        tg4.g(r0, true);
                     */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x014e A[Catch: Exception -> 0x0152, TRY_LEAVE, TryCatch #0 {Exception -> 0x0152, blocks: (B:32:0x0149, B:23:0x014e), top: B:31:0x0149 }] */
                    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:31:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        j66 j66Var3;
                        String str4 = LaunchActivity.I1;
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.h0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof ibd;
                        Runnable runnable3 = runnable2;
                        if (z) {
                            ibd ibdVar = (ibd) tLObject2;
                            int i7 = i4;
                            gj7.w1(i7).q4(ibdVar.users, false);
                            gj7.w1(i7).j4(ibdVar.chats, false);
                            ArrayList arrayList2 = new ArrayList();
                            int size = ibdVar.messages.size();
                            for (int i8 = 0; i8 < size; i8++) {
                                arrayList2.add(new xa7(b6f.w0, ibdVar.messages.get(i8), true, true));
                            }
                            boolean isEmpty = arrayList2.isEmpty();
                            tub tubVar3 = tubVar2;
                            Long l3 = l2;
                            if (!isEmpty || (tubVar3.forum && l3 != null && l3.longValue() == 1)) {
                                boolean z2 = tubVar3.forum;
                                Integer num7 = num4;
                                Integer num8 = num5;
                                String str5 = str3;
                                Integer num9 = num6;
                                byte[] bArr3 = bArr2;
                                int i9 = i6;
                                if (z2) {
                                    int longValue = (int) l3.longValue();
                                    if (num7 == null) {
                                        num7 = num8;
                                    }
                                    launchActivity2.t0(i7, longValue, tubVar3, num7.intValue(), null, runnable3, str5, num9, bArr3, i5, arrayList2, i9);
                                } else {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", -xa7.E0(((xa7) arrayList2.get(0)).k));
                                    bundle.putInt("message_id", Math.max(1, num8.intValue()));
                                    yv1 yv1Var = new yv1(bundle);
                                    yv1Var.cc(arrayList2, tubVar3, bydVar2.msg_id, ibdVar.read_inbox_max_id, ibdVar.read_outbox_max_id, null);
                                    if (num7 != null) {
                                        if (bArr3 != null) {
                                            yv1Var.q8 = bArr3;
                                            yv1Var.k8 = num7.intValue();
                                        } else if (str5 != null) {
                                            yv1Var.Yb(num7.intValue(), i9, str5);
                                        } else {
                                            yv1Var.p8 = num9;
                                            yv1Var.k8 = num7.intValue();
                                        }
                                    } else if (l3 != null) {
                                        if (bArr3 != null) {
                                            yv1Var.q8 = bArr3;
                                            yv1Var.k8 = num8.intValue();
                                        } else if (str5 != null) {
                                            yv1Var.Yb(num8.intValue(), i9, str5);
                                        } else {
                                            yv1Var.p8 = num9;
                                            yv1Var.k8 = num8.intValue();
                                        }
                                    }
                                    launchActivity2.u0(yv1Var);
                                }
                                j66Var3 = j66Var2;
                                if (j66Var3 != null) {
                                    try {
                                        j66Var3.run();
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                        return;
                                    }
                                }
                                if (runnable3 == null) {
                                    runnable3.run();
                                    return;
                                }
                                return;
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            u41.b0((e) arrayList.get(arrayList.size() - 1)).t(ki6.M0(2131752259, null), null).j();
                        }
                        j66Var3 = j66Var2;
                        if (j66Var3 != null) {
                        }
                        if (runnable3 == null) {
                        }
                    }
                });
            }
        });
    }

    public final void B() {
        if (this.S != b6f.w0 || this.s1 == null) {
            fha fhaVar = this.s1;
            if (fhaVar != null) {
                fhaVar.a();
                this.s1 = null;
            }
            int i = b6f.w0;
            this.S = i;
            fha fhaVar2 = new fha(yv7.f(i), this);
            fhaVar2.b(yv7.t3);
            fhaVar2.b(yv7.J2);
            fhaVar2.b(yv7.l0);
            fhaVar2.b(yv7.f5);
            fhaVar2.b(yv7.V1);
            fhaVar2.b(yv7.O0);
            fhaVar2.b(yv7.h3);
            fhaVar2.b(yv7.i3);
            fhaVar2.b(yv7.j3);
            fhaVar2.b(yv7.T0);
            fhaVar2.b(yv7.e1);
            fhaVar2.b(yv7.P);
            fhaVar2.b(yv7.P0);
            fhaVar2.b(yv7.a2);
            fhaVar2.b(yv7.b2);
            fhaVar2.b(yv7.x1);
            fhaVar2.b(yv7.x2);
            fhaVar2.b(yv7.z1);
            fhaVar2.b(yv7.r5);
            fhaVar2.b(yv7.o5);
            fhaVar2.b(yv7.A5);
            fhaVar2.b(yv7.Z5);
            this.s1 = fhaVar2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        r9 = new java.io.BufferedReader(new java.io.InputStreamReader(r6));
        r10 = new java.lang.StringBuilder();
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        r12 = r9.readLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (r12 == null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006f, code lost:
    
        if (r11 >= 100) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        r10.append(r12);
        r10.append('\n');
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        r3 = r10.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        r6.closeEntry();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00d1, code lost:
    
        if (r6 != null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00df, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00e3, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00e4, code lost:
    
        tg4.g(r6, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00dd, code lost:
    
        if (r6 == null) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(Uri uri) {
        InputStream inputStream;
        int i = b6f.w0;
        InputStream inputStream2 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        String str = null;
        ze zeVar = new ze(3, null, this);
        byte b = 1;
        int[] iArr = {0};
        String s = og4.s(MediaController.w(uri));
        if (s == null || !s.endsWith(".zip")) {
            try {
                inputStream = getContentResolver().openInputStream(uri);
                try {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null || i2 >= 100) {
                                break;
                            }
                            sb.append(readLine);
                            sb.append('\n');
                            i2++;
                        }
                        str = sb.toString();
                    } catch (Exception e) {
                        e = e;
                        tg4.g(e, true);
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                inputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                }
                throw th;
            }
        } else {
            try {
                ZipInputStream zipInputStream = new ZipInputStream(getContentResolver().openInputStream(uri));
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    while (true) {
                        if (nextEntry == null) {
                            break;
                        }
                        String name = nextEntry.getName();
                        if (name == null) {
                            nextEntry = zipInputStream.getNextEntry();
                        } else {
                            int lastIndexOf = name.lastIndexOf("/");
                            if (lastIndexOf >= 0) {
                                name = name.substring(lastIndexOf + 1);
                            }
                            if (name.endsWith(".txt")) {
                                try {
                                    break;
                                } catch (Exception e4) {
                                    tg4.g(e4, true);
                                }
                            } else {
                                nextEntry = zipInputStream.getNextEntry();
                            }
                        }
                    }
                    zipInputStream.close();
                } finally {
                }
            } catch (Exception e5) {
                try {
                    tg4.g(e5, true);
                } catch (Exception e6) {
                    tg4.g(e6, true);
                }
            }
        }
        if (str != null) {
            rvd rvdVar = new rvd();
            rvdVar.import_head = str;
            iArr[0] = ConnectionsManager.getInstance(i).sendRequest(rvdVar, new vi(this, uri, i, zeVar));
            zeVar.setOnCancelListener(new qb4(b, i, iArr));
            try {
                zeVar.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            nw4 nw4Var = this.l1;
            if (nw4Var == null && fna.n) {
                nw4Var = nw4.a(this, this.y0);
                this.l1 = nw4Var;
            }
            if (nw4Var == null || fna.n) {
                return;
            }
            nw4Var.b();
            this.l1 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final w1d w1dVar, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, final String str26, final String str27, final d21 d21Var, final boolean z3, final int i4, final boolean z4, final int i5, final int i6, final String str28, final String str29, final boolean z5, final String str30, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final String str31, final Integer num3, final boolean z11, final byte[] bArr) {
        j66 j66Var;
        final byte b;
        ze zeVar;
        int[] iArr;
        final int i7;
        e24 e24Var;
        tcb tcbVar;
        tub tubVar;
        if (i2 == 0 && b6f.c() >= 2 && hashMap != null) {
            qk.i(this, new mk() { // from class: j86
                @Override // mk
                public final void a(int i8) {
                    String str32 = LaunchActivity.I1;
                    LaunchActivity launchActivity = LaunchActivity.this;
                    if (i8 != i) {
                        launchActivity.P0(i8);
                    }
                    launchActivity.C0(i8, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, z, num, l, l2, num2, str13, hashMap, str14, str15, str16, str17, w1dVar, str18, str19, str20, str21, z2, str22, 1, i3, str23, str24, str25, str26, str27, d21Var, z3, i4, z4, i5, i6, str28, str29, z5, str30, z6, z7, z8, z9, z10, str31, num3, z11, bArr);
                }
            }).show();
            return;
        }
        final d21 d21Var2 = d21Var;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        final byte b2 = 0;
        if (str16 != null) {
            SparseArray sparseArray = yv7.e().a;
            int i8 = yv7.p4;
            if (sparseArray.indexOfKey(i8) >= 0) {
                yv7.e().k(i8, str16);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            String M0 = ki6.M0(R.string.AppName, null);
            ze zeVar2 = alertDialog$Builder.a;
            zeVar2.V = M0;
            zeVar2.X = nm.X2(ki6.a0(null, null, 2131747332, str16));
            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
            G0(alertDialog$Builder);
            return;
        }
        if (str17 != null) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            String M02 = ki6.M0(2131753848, null);
            ze zeVar3 = alertDialog$Builder2.a;
            zeVar3.V = M02;
            zeVar3.X = ki6.M0(2131753838, null);
            alertDialog$Builder2.j(ki6.M0(2131747396, null), null);
            G0(alertDialog$Builder2);
            return;
        }
        ze zeVar4 = new ze(3, null, this);
        final j66 j66Var2 = new j66(d21Var2, zeVar4, (byte) 9);
        final int[] iArr2 = {0};
        if (str10 != null) {
            ktd ktdVar = new ktd();
            ktdVar.token = str10;
            final byte b3 = 0;
            iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(ktdVar, new RequestDelegate(this) { // from class: l86
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            String str32 = LaunchActivity.I1;
                            nm.h3(new y66(this.b, tLObject, i, str10, tL_error, j66Var2));
                            break;
                        case 1:
                            String str33 = LaunchActivity.I1;
                            nm.h3(new qd7((Object) this.b, (Object) tLObject, i, (Object) str10, (Object) j66Var2, (byte) 19));
                            break;
                        default:
                            String str34 = LaunchActivity.I1;
                            nm.h3(new y66(this.b, tL_error, tLObject, i, str10, j66Var2));
                            break;
                    }
                }
            });
        } else if (str11 != null) {
            fsd fsdVar = new fsd();
            fsdVar.slug = str11;
            final byte b4 = 1;
            iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(fsdVar, new RequestDelegate(this) { // from class: l86
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b4) {
                        case 0:
                            String str32 = LaunchActivity.I1;
                            nm.h3(new y66(this.b, tLObject, i, str11, tL_error, j66Var2));
                            break;
                        case 1:
                            String str33 = LaunchActivity.I1;
                            nm.h3(new qd7((Object) this.b, (Object) tLObject, i, (Object) str11, (Object) j66Var2, (byte) 19));
                            break;
                        default:
                            String str34 = LaunchActivity.I1;
                            nm.h3(new y66(this.b, tL_error, tLObject, i, str11, j66Var2));
                            break;
                    }
                }
            });
        } else {
            byte b5 = 15;
            if (str29 != null) {
                g15 c5 = g15.c(this.S);
                w7f w7fVar = new w7f(this) { // from class: m86
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // w7f
                    public final void a(Object obj, Object obj2) {
                        c15 b6;
                        byte b7 = b2;
                        j66 j66Var3 = j66Var2;
                        switch (b7) {
                            case 0:
                                nfd nfdVar = (nfd) obj;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                String str32 = LaunchActivity.I1;
                                LaunchActivity launchActivity = this.b;
                                if (tL_error != null) {
                                    du2.v(null, 2131749682, u41.b0((e) h50.g(1, launchActivity.h0)), R.raw.error, 36);
                                } else if (nfdVar != null && (b6 = g15.c(launchActivity.S).b(nfdVar.gift.id)) != null) {
                                    new gza(launchActivity, null, launchActivity.S, b6.d.title, b6.h, false).show();
                                }
                                try {
                                    j66Var3.run();
                                    break;
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                    return;
                                }
                                break;
                            default:
                                nfd nfdVar2 = (nfd) obj;
                                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                String str33 = LaunchActivity.I1;
                                LaunchActivity launchActivity2 = this.b;
                                if (tL_error2 != null) {
                                    du2.v(null, 2131749682, u41.b0((e) h50.g(1, launchActivity2.h0)), R.raw.error, 36);
                                } else if (nfdVar2 != null) {
                                    e10.V0(launchActivity2, null, launchActivity2.S, 0L, nfdVar2.gift.id, null);
                                }
                                try {
                                    j66Var3.run();
                                    break;
                                } catch (Exception e2) {
                                    tg4.g(e2, true);
                                }
                        }
                    }
                };
                w7c w7cVar = new w7c();
                w7cVar.slug = str29;
                z5e z5eVar = new z5e();
                z5eVar.auction = w7cVar;
                z5eVar.version = 0;
                iArr2[0] = c5.getConnectionsManager().sendRequestTyped(z5eVar, new lc(b2), new jg2(c5, w7fVar, b5));
            } else if (str28 != null) {
                g15 c6 = g15.c(this.S);
                final char c7 = c4 == true ? 1 : 0;
                w7f w7fVar2 = new w7f(this) { // from class: m86
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // w7f
                    public final void a(Object obj, Object obj2) {
                        c15 b6;
                        byte b7 = c7;
                        j66 j66Var3 = j66Var2;
                        switch (b7) {
                            case 0:
                                nfd nfdVar = (nfd) obj;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                String str32 = LaunchActivity.I1;
                                LaunchActivity launchActivity = this.b;
                                if (tL_error != null) {
                                    du2.v(null, 2131749682, u41.b0((e) h50.g(1, launchActivity.h0)), R.raw.error, 36);
                                } else if (nfdVar != null && (b6 = g15.c(launchActivity.S).b(nfdVar.gift.id)) != null) {
                                    new gza(launchActivity, null, launchActivity.S, b6.d.title, b6.h, false).show();
                                }
                                try {
                                    j66Var3.run();
                                    break;
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                    return;
                                }
                                break;
                            default:
                                nfd nfdVar2 = (nfd) obj;
                                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                String str33 = LaunchActivity.I1;
                                LaunchActivity launchActivity2 = this.b;
                                if (tL_error2 != null) {
                                    du2.v(null, 2131749682, u41.b0((e) h50.g(1, launchActivity2.h0)), R.raw.error, 36);
                                } else if (nfdVar2 != null) {
                                    e10.V0(launchActivity2, null, launchActivity2.S, 0L, nfdVar2.gift.id, null);
                                }
                                try {
                                    j66Var3.run();
                                    break;
                                } catch (Exception e2) {
                                    tg4.g(e2, true);
                                }
                        }
                    }
                };
                w7c w7cVar2 = new w7c();
                w7cVar2.slug = str28;
                z5e z5eVar2 = new z5e();
                z5eVar2.auction = w7cVar2;
                z5eVar2.version = 0;
                iArr2[0] = c6.getConnectionsManager().sendRequestTyped(z5eVar2, new lc(b2), new jg2(c6, w7fVar2, b5));
            } else if (str19 != null) {
                p6e p6eVar = new p6e();
                p6eVar.slug = str19;
                final byte b6 = 2;
                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(p6eVar, new RequestDelegate(this) { // from class: l86
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (b6) {
                            case 0:
                                String str32 = LaunchActivity.I1;
                                nm.h3(new y66(this.b, tLObject, i, str19, tL_error, j66Var2));
                                break;
                            case 1:
                                String str33 = LaunchActivity.I1;
                                nm.h3(new qd7((Object) this.b, (Object) tLObject, i, (Object) str19, (Object) j66Var2, (byte) 19));
                                break;
                            default:
                                String str34 = LaunchActivity.I1;
                                nm.h3(new y66(this.b, tL_error, tLObject, i, str19, j66Var2));
                                break;
                        }
                    }
                });
            } else if (str18 != null) {
                q5e q5eVar = new q5e();
                r4c r4cVar = new r4c();
                r4cVar.slug = str18;
                q5eVar.invoice = r4cVar;
                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(q5eVar, new vv0(this, (Object) r4cVar, (Object) j66Var2, i, str18, (byte) 6));
            } else {
                if (str == null) {
                    String str32 = str3;
                    if (str2 == null) {
                        j66Var = null;
                        ArrayList arrayList = this.h0;
                        if (str32 != null) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            h8c h8cVar = new h8c();
                            h8cVar.short_name = str32;
                            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList);
                            if (eVar instanceof yv1) {
                                yv1 yv1Var = (yv1) eVar;
                                tcbVar = new tcb(this, eVar, h8cVar, null, (yv1Var.h1.getVisibility() == 0 || !((tubVar = yv1Var.e) == null || pe2.t(tubVar))) ? null : yv1Var.e0, yv1Var.getResourceProvider());
                                boolean g8 = yv1Var.g8();
                                tcbVar.j0 = g8;
                                tcbVar.h = g8;
                            } else {
                                tcbVar = new tcb(this, eVar, h8cVar, null, null, null);
                            }
                            tcbVar.J1 = str4 != null;
                            eVar.showDialog(tcbVar);
                            return;
                        }
                        if (str4 != null) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            h8c h8cVar2 = new h8c();
                            if (str32 == null) {
                                str32 = str4;
                            }
                            h8cVar2.short_name = str32;
                            ArrayList arrayList2 = new ArrayList(1);
                            arrayList2.add(h8cVar2);
                            org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList);
                            if (eVar2 instanceof yv1) {
                                yv1 yv1Var2 = (yv1) eVar2;
                                e24Var = new e24(eVar2, this, yv1Var2.getResourceProvider(), arrayList2);
                                boolean g82 = yv1Var2.g8();
                                e24Var.j0 = g82;
                                e24Var.h = g82;
                            } else {
                                e24Var = new e24(eVar2, this, null, arrayList2);
                            }
                            eVar2.showDialog(e24Var);
                            return;
                        }
                        if (str9 != null) {
                            zm3 zm3Var = new zm3(rh4.k(3, "onlySelect", "dialogsType", true));
                            zm3Var.H2 = new jo1(this, z, i, str9);
                            b = 0;
                            v0(zm3Var, false, true);
                            i7 = i;
                        } else {
                            b = 0;
                            if (hashMap != null) {
                                long longValue = Utilities.B((String) hashMap.get("bot_id")).longValue();
                                if (longValue == 0) {
                                    return;
                                }
                                String str33 = (String) hashMap.get("payload");
                                String str34 = (String) hashMap.get("nonce");
                                String str35 = (String) hashMap.get("callback_url");
                                lkd lkdVar = new lkd();
                                lkdVar.bot_id = longValue;
                                lkdVar.scope = (String) hashMap.get("scope");
                                lkdVar.public_key = (String) hashMap.get("public_key");
                                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(lkdVar, new x66(this, iArr2, i, j66Var2, lkdVar, str33, str34, str35, (byte) 1));
                            } else if (str15 != null) {
                                xud xudVar = new xud();
                                xudVar.path = str15;
                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(xudVar, new RequestDelegate(this) { // from class: k86
                                    public final /* synthetic */ LaunchActivity b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // org.telegram.tgnet.RequestDelegate
                                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                        switch (b) {
                                            case 0:
                                                String str36 = LaunchActivity.I1;
                                                nm.h3(new oz5((Object) this.b, (Object) j66Var2, (Object) tLObject, (byte) 6));
                                                break;
                                            default:
                                                String str37 = LaunchActivity.I1;
                                                nm.h3(new ke5((Object) this.b, (Object) j66Var2, (Object) tLObject, (Object) tL_error, (byte) 9));
                                                break;
                                        }
                                    }
                                });
                            } else if (str14 != null) {
                                ivd ivdVar = new ivd();
                                ivdVar.lang_code = str14;
                                ivdVar.lang_pack = "android";
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.S);
                                final char c8 = c2 == true ? 1 : 0;
                                iArr2[0] = connectionsManager.sendRequest(ivdVar, new RequestDelegate(this) { // from class: k86
                                    public final /* synthetic */ LaunchActivity b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // org.telegram.tgnet.RequestDelegate
                                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                        switch (c8) {
                                            case 0:
                                                String str36 = LaunchActivity.I1;
                                                nm.h3(new oz5((Object) this.b, (Object) j66Var2, (Object) tLObject, (byte) 6));
                                                break;
                                            default:
                                                String str37 = LaunchActivity.I1;
                                                nm.h3(new ke5((Object) this.b, (Object) j66Var2, (Object) tLObject, (Object) tL_error, (byte) 9));
                                                break;
                                        }
                                    }
                                });
                            } else if (w1dVar != null) {
                                if (TextUtils.isEmpty(w1dVar.slug)) {
                                    try {
                                        t1d t1dVar = w1dVar.settings;
                                        int i9 = t1dVar.third_background_color;
                                        nm.h3(new j66(this, new ple(i9 != 0 ? new qtf(t1dVar.background_color, t1dVar.second_background_color, i9, t1dVar.fourth_background_color, "c") : new qtf(t1dVar.background_color, t1dVar.second_background_color, nm.u1(t1dVar.rotation, false), "c"), null, true), (byte) 7));
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                }
                                gld gldVar = new gld();
                                l9c l9cVar = new l9c();
                                l9cVar.slug = w1dVar.slug;
                                gldVar.wallpaper = l9cVar;
                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(gldVar, new me5(this, j66Var2, w1dVar, (byte) 3));
                            } else {
                                if (str20 != null) {
                                    j66 j66Var3 = new j66(this, d21Var2, (byte) 8);
                                    cld cldVar = new cld();
                                    cldVar.format = "android";
                                    z8c z8cVar = new z8c();
                                    z8cVar.slug = str20;
                                    cldVar.theme = z8cVar;
                                    zeVar = zeVar4;
                                    iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(cldVar, new me5(this, zeVar, j66Var2, (byte) 4));
                                    i7 = i;
                                    j66Var = j66Var3;
                                } else {
                                    zeVar = zeVar4;
                                    if (l == null || (num == null && !z5)) {
                                        iArr = iArr2;
                                        i7 = i;
                                        if (str30 != null) {
                                            zld zldVar = new zld();
                                            zldVar.slug = str30;
                                            ConnectionsManager.getInstance(this.S).sendRequest(zldVar, new z76(this, c == true ? 1 : 0));
                                        }
                                    } else {
                                        if (l2 != null) {
                                            tub O0 = gj7.w1(i).O0(l);
                                            if (O0 != null) {
                                                iArr2[0] = A0(i, j66Var2, num, num2, l2, num3, null, O0, null, null, 0, -1);
                                            } else {
                                                uqd uqdVar = new uqd();
                                                i2c i2cVar = new i2c();
                                                i2cVar.channel_id = l.longValue();
                                                uqdVar.id.add(i2cVar);
                                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(uqdVar, new x66(this, iArr2, i, j66Var2, num, num2, l2, num3, (byte) 2));
                                            }
                                        } else {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", l.longValue());
                                            if (num != null) {
                                                bundle.putInt("message_id", num.intValue());
                                            }
                                            if (num3 != null) {
                                                bundle.putInt("task_id", num3.intValue());
                                            }
                                            if (bArr != null) {
                                                bundle.putByteArray("poll_option_id", bArr);
                                            }
                                            tub O02 = gj7.w1(this.S).O0(l);
                                            if (O02 != null && pe2.R(O02) && z5) {
                                                x0(Long.valueOf(-l.longValue()), j66Var2, d21Var2, null);
                                            } else if (O02 == null || !O02.forum) {
                                                org.telegram.ui.ActionBar.e eVar3 = !arrayList.isEmpty() ? (org.telegram.ui.ActionBar.e) h50.g(1, arrayList) : null;
                                                if (eVar3 == null || gj7.w1(i).C(bundle, eVar3, null, null)) {
                                                    iArr = iArr2;
                                                    i7 = i;
                                                    nm.h3(new f76(this, bundle, l, iArr2, j66Var2, z5, d21Var2, l2, num, num3, bArr, eVar3, i));
                                                }
                                            } else {
                                                m0(-l.longValue(), num, null, num3, bArr, new w66(j66Var2, (byte) 2), 0, -1);
                                            }
                                        }
                                        i7 = i;
                                    }
                                }
                                iArr = iArr2;
                            }
                            i7 = i;
                        }
                        iArr = iArr2;
                        zeVar = zeVar4;
                    } else if (i2 == 0) {
                        qvd qvdVar = new qvd();
                        qvdVar.hash = str2;
                        iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(qvdVar, new vv0(this, i, zeVar4, j66Var2, str2), 2);
                        i7 = i;
                        iArr = iArr2;
                        zeVar = zeVar4;
                        b = 0;
                    } else {
                        if (i2 == 1) {
                            v0e v0eVar = new v0e();
                            v0eVar.hash = str2;
                            j66Var = null;
                            ConnectionsManager.getInstance(i).sendRequestTyped(v0eVar, null, new wo1((Object) this, (Object) j66Var2, i, (byte) (c3 == true ? 1 : 0)), 2);
                        } else {
                            j66Var = null;
                        }
                        i7 = i;
                        iArr = iArr2;
                        zeVar = zeVar4;
                        b = 0;
                    }
                    if (iArr[b] != 0) {
                        zeVar.setOnCancelListener(new wg(i7, iArr, j66Var));
                        try {
                            if (d21Var2 != null) {
                                d21Var2.b = new lb5(i7, iArr, j66Var);
                                d21Var2.d();
                            } else {
                                zeVar.r(300L);
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                if (d21Var2 != null) {
                    d21Var2.d();
                }
                m6f e2 = gj7.w1(i).e2();
                i7 = i;
                d8f d8fVar = new d8f() { // from class: n86
                    /* JADX WARN: Can't wrap try/catch for region: R(7:59|(4:(11:63|(3:(1:369)|(1:372)|(1:375))|66|(3:68|(2:70|(5:72|(2:74|(2:76|77))(1:81)|78|79|80)(1:82))(1:366)|83)(1:367)|84|(2:86|(2:88|89))(1:365)|(3:91|(1:95)|96)(4:(5:118|(1:(2:358|(2:360|(1:362)(1:363)))(3:122|123|(11:125|(3:127|(1:158)(1:131)|132)(2:159|(1:164)(1:163))|133|(2:148|(2:153|(1:157))(1:152))(1:137)|138|(1:140)|141|(1:143)|144|(1:146)|147)(1:(2:326|(3:348|349|(2:351|352)(1:354))(7:332|(1:334)(1:347)|335|(1:337)(1:346)|338|(2:340|(1:342)(1:344))(1:345)|343))(17:167|(4:169|(2:171|(2:173|(2:175|176)(2:177|178)))|318|178)(3:319|(3:321|(1:323)|324)|325)|(1:317)(1:183)|184|(1:186)|(3:188|(1:190)|(1:192))|193|(1:195)|196|(1:198)|(1:200)|(1:202)|(1:204)(1:316)|(1:206)(1:315)|207|(1:314)(1:210)|(3:214|(1:313)(1:218)|(1:(2:253|(5:288|289|290|291|(8:293|(1:295)(1:308)|(2:297|(1:299))|(1:301)(1:307)|302|(1:304)|305|306)(1:309))(1:(4:282|(1:284)(1:287)|285|286)(2:(1:281)(1:261)|(8:267|(1:269)|270|(1:272)|273|274|275|277)(2:265|266))))(1:252))(12:221|(1:223)|224|(1:231)|232|(1:234)|235|236|(3:238|(3:240|241|242)(1:244)|243)|245|246|(1:248)(1:249)))))))|364|123|(0)(0))(4:107|(1:117)(2:111|(2:113|114)(1:115))|116|114)|98|99|101)|97|98|99|101)|98|99|101)|379|380|381|(7:383|(1:385)|386|387|388|389|(1:391)(1:392))|97) */
                    /* JADX WARN: Code restructure failed: missing block: B:370:0x0187, code lost:
                    
                        if (r3.longValue() > 0) goto L65;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:373:0x0191, code lost:
                    
                        if (r3.longValue() < 0) goto L65;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:376:0x019b, code lost:
                    
                        if (r3.longValue() < 0) goto L65;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:395:0x0a8a, code lost:
                    
                        r0 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:396:0x0a88, code lost:
                    
                        r7 = true;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:397:0x0a8c, code lost:
                    
                        tg4.g(r0, true);
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:125:0x0503  */
                    /* JADX WARN: Removed duplicated region for block: B:165:0x0613  */
                    /* JADX WARN: Type inference failed for: r13v23 */
                    /* JADX WARN: Type inference failed for: r13v24, types: [java.lang.String, wie] */
                    /* JADX WARN: Type inference failed for: r13v25 */
                    @Override // d8f
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj) {
                        j66 j66Var4;
                        boolean z12;
                        boolean z13;
                        String str36;
                        final String str37;
                        String str38;
                        d21 d21Var3;
                        final String str39;
                        String str40;
                        String str41;
                        String str42;
                        String str43;
                        String str44;
                        LaunchActivity launchActivity;
                        final boolean z14;
                        final String str45;
                        String str46;
                        int i10;
                        j66 j66Var5;
                        int i11;
                        String str47;
                        j66 j66Var6;
                        LaunchActivity launchActivity2;
                        Integer num4;
                        final Long l3;
                        int i12;
                        Long l4;
                        String str48;
                        final Integer num5;
                        String str49;
                        int i13;
                        int i14;
                        byte[] bArr2;
                        LaunchActivity launchActivity3;
                        int i15;
                        String str50;
                        long j;
                        boolean z15;
                        String str51;
                        boolean z16;
                        x54 v;
                        ArrayList<zh0> arrayList3;
                        boolean z17;
                        boolean z18;
                        boolean z19;
                        ?? r13;
                        u41 b0;
                        int i16;
                        final String str52;
                        final String str53;
                        final Long l5 = (Long) obj;
                        String str54 = LaunchActivity.I1;
                        final LaunchActivity launchActivity4 = LaunchActivity.this;
                        ArrayList arrayList4 = launchActivity4.h0;
                        final j66 j66Var7 = j66Var2;
                        Object[] objArr = 0;
                        byte b7 = 1;
                        if (l5 != null && l5.longValue() == Long.MAX_VALUE) {
                            try {
                                j66Var7.run();
                            } catch (Exception e3) {
                                tg4.g(e3, true);
                            }
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, null, launchActivity4);
                            String M03 = ki6.M0(2131754333, null);
                            ze zeVar5 = alertDialog$Builder3.a;
                            zeVar5.V = M03;
                            zeVar5.X = ki6.M0(2131754334, null);
                            vs8.z(null, 2131747396, alertDialog$Builder3, null);
                            return;
                        }
                        if (launchActivity4.isFinishing()) {
                            return;
                        }
                        final boolean z20 = z4;
                        if (z20 && l5 != null) {
                            deb S1 = gj7.w1(launchActivity4.S).S1();
                            long longValue2 = l5.longValue();
                            r66 r66Var = new r66(launchActivity4, j66Var7, l5, objArr == true ? 1 : 0);
                            int i17 = S1.a;
                            nic x = S1.x(longValue2);
                            if (x != null) {
                                for (int i18 = 0; i18 < x.stories.size(); i18++) {
                                    if ((x.stories.get(i18).media instanceof TLRPC.TL_messageMediaVideoStream) && !(x.stories.get(i18) instanceof TL_stories.TL_storyItemSkipped)) {
                                        r66Var.a(x.stories.get(i18));
                                        return;
                                    }
                                }
                            }
                            long j2 = ((-93321425) + longValue2) << 12;
                            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) S1.E.f(j2);
                            if (storyItem != null) {
                                r66Var.a(storyItem);
                                return;
                            }
                            kae kaeVar = new kae();
                            kaeVar.peer = gj7.w1(i17).n1(longValue2);
                            ConnectionsManager.getInstance(i17).sendRequest(kaeVar, new mdb(S1, j2, r66Var));
                            return;
                        }
                        final int i19 = i4;
                        if (i19 != 0 && l5 != null) {
                            gj7.w1(launchActivity4.S).S1().f0(i19, l5.longValue(), new r66(launchActivity4, j66Var7, l5, b7));
                            return;
                        }
                        final int i20 = i5;
                        if (i20 != 0 && l5 != null) {
                            deb S12 = gj7.w1(launchActivity4.S).S1();
                            long longValue3 = l5.longValue();
                            vq2 vq2Var = new vq2((Object) launchActivity4, (Object) j66Var7, (Object) l5, i20, (byte) 3);
                            int i21 = S12.a;
                            sdb A = S12.A(longValue3, false);
                            if (A != null) {
                                xdb b8 = A.b(i20);
                                if (b8 != null) {
                                    xrc xrcVar = new xrc();
                                    xrcVar.album_id = b8.a;
                                    xrcVar.title = b8.b;
                                    xrcVar.icon_photo = b8.c;
                                    xrcVar.icon_video = b8.d;
                                    vq2Var.a(xrcVar);
                                    return;
                                }
                                if (A.f) {
                                    vq2Var.a(null);
                                    return;
                                }
                            }
                            hae haeVar = new hae();
                            haeVar.peer = gj7.w1(i21).n1(longValue3);
                            ConnectionsManager.getInstance(i21).sendRequest(haeVar, new i32(i20, vq2Var));
                            return;
                        }
                        final String str55 = str;
                        try {
                            if (l5 != null && launchActivity4.s0 != null) {
                                final String str56 = str13;
                                final String str57 = str21;
                                final boolean z21 = z2;
                                final String str58 = str22;
                                if (str56 != null ? l5.longValue() <= 0 : str57 != null) {
                                    if (str57 != null) {
                                    }
                                    if (z21) {
                                    }
                                    if (str58 != null) {
                                    }
                                }
                                final String str59 = str26;
                                boolean isEmpty = TextUtils.isEmpty(str59);
                                final int i22 = i7;
                                String str60 = str2;
                                String str61 = str3;
                                final String str62 = str4;
                                final String str63 = str5;
                                final String str64 = str6;
                                final String str65 = str7;
                                final String str66 = str8;
                                final String str67 = str9;
                                final String str68 = str10;
                                final String str69 = str11;
                                final String str70 = str12;
                                final boolean z22 = z;
                                final Integer num6 = num;
                                final Long l6 = l;
                                final Long l7 = l2;
                                final Integer num7 = num2;
                                final HashMap hashMap2 = hashMap;
                                final String str71 = str14;
                                final String str72 = str15;
                                final String str73 = str16;
                                final String str74 = str17;
                                final w1d w1dVar2 = w1dVar;
                                final String str75 = str18;
                                final String str76 = str19;
                                final String str77 = str20;
                                boolean z23 = i2;
                                final int i23 = i3;
                                final String str78 = str23;
                                final String str79 = str24;
                                final String str80 = str25;
                                final d21 d21Var4 = d21Var2;
                                final boolean z24 = z3;
                                final int i24 = i6;
                                final String str81 = str28;
                                final String str82 = str29;
                                final boolean z25 = z5;
                                final String str83 = str30;
                                final boolean z26 = z6;
                                final boolean z27 = z7;
                                final boolean z28 = z8;
                                final boolean z29 = z9;
                                final boolean z30 = z10;
                                final String str84 = str31;
                                final Integer num8 = num3;
                                final boolean z31 = z11;
                                final byte[] bArr3 = bArr;
                                final String str85 = str27;
                                if (isEmpty) {
                                    str36 = str61;
                                    str37 = str67;
                                    str38 = str70;
                                    d21Var3 = d21Var4;
                                    str39 = str64;
                                    str40 = str66;
                                    str41 = str63;
                                    str42 = str60;
                                    str43 = str56;
                                    str44 = str85;
                                    launchActivity = launchActivity4;
                                    z14 = z22;
                                    str45 = str65;
                                    str46 = str62;
                                    i10 = i22;
                                    j66Var5 = j66Var7;
                                } else {
                                    final qzc b22 = gj7.w1(i22).b2(l5);
                                    if (b22 == null) {
                                        str36 = str61;
                                        str38 = str70;
                                        launchActivity = launchActivity4;
                                        str39 = str64;
                                        str40 = str66;
                                        z14 = z22;
                                        str41 = str63;
                                        str45 = str65;
                                        str42 = str60;
                                        str46 = str62;
                                        str43 = str56;
                                        i10 = i22;
                                        str44 = str85;
                                        j66Var5 = j66Var7;
                                    } else {
                                        if (b22.bot) {
                                            if (b22.bot_attach_menu) {
                                                sy6 e0 = sy6.e0(i22);
                                                str52 = str60;
                                                str53 = str61;
                                                if (!e0.m(b22.id)) {
                                                    kxd kxdVar = new kxd();
                                                    gj7 w1 = gj7.w1(i22);
                                                    kxdVar.bot = w1.u1(w1.b2(l5));
                                                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i22);
                                                    final int i25 = z23 ? 1 : 0;
                                                    connectionsManager2.sendRequest(kxdVar, new RequestDelegate() { // from class: s66
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                            String str86 = LaunchActivity.I1;
                                                            final LaunchActivity launchActivity5 = LaunchActivity.this;
                                                            final int i26 = i22;
                                                            final String str87 = str55;
                                                            final String str88 = str52;
                                                            final String str89 = str53;
                                                            final String str90 = str62;
                                                            final String str91 = str63;
                                                            final String str92 = str64;
                                                            final String str93 = str65;
                                                            final String str94 = str66;
                                                            final String str95 = str67;
                                                            final String str96 = str68;
                                                            final String str97 = str69;
                                                            final String str98 = str70;
                                                            final boolean z32 = z22;
                                                            final Integer num9 = num6;
                                                            final Long l8 = l6;
                                                            final Long l9 = l7;
                                                            final Integer num10 = num7;
                                                            final String str99 = str56;
                                                            final HashMap hashMap3 = hashMap2;
                                                            final String str100 = str71;
                                                            final String str101 = str72;
                                                            final String str102 = str73;
                                                            final String str103 = str74;
                                                            final w1d w1dVar3 = w1dVar2;
                                                            final String str104 = str75;
                                                            final String str105 = str76;
                                                            final String str106 = str77;
                                                            final String str107 = str57;
                                                            final boolean z33 = z21;
                                                            final String str108 = str58;
                                                            boolean z34 = i25;
                                                            final int i27 = i23;
                                                            final String str109 = str78;
                                                            final String str110 = str79;
                                                            final String str111 = str80;
                                                            final d21 d21Var5 = d21Var4;
                                                            final boolean z35 = z24;
                                                            final int i28 = i19;
                                                            final boolean z36 = z20;
                                                            final int i29 = i20;
                                                            final int i30 = i24;
                                                            final String str112 = str81;
                                                            final String str113 = str82;
                                                            final boolean z37 = z25;
                                                            final String str114 = str83;
                                                            final boolean z38 = z26;
                                                            final boolean z39 = z27;
                                                            final boolean z40 = z28;
                                                            final boolean z41 = z29;
                                                            final boolean z42 = z30;
                                                            final String str115 = str84;
                                                            final Integer num11 = num8;
                                                            final boolean z43 = z31;
                                                            final byte[] bArr4 = bArr3;
                                                            final Long l10 = l5;
                                                            final String str116 = str59;
                                                            final String str117 = str85;
                                                            final qzc qzcVar = b22;
                                                            final j66 j66Var8 = j66Var7;
                                                            final int i31 = z34 ? 1 : 0;
                                                            nm.h3(new Runnable() { // from class: e76
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    d21 d21Var6;
                                                                    qzc qzcVar2;
                                                                    final String str118;
                                                                    final boolean z44;
                                                                    final int i32;
                                                                    final int i33;
                                                                    String str119 = LaunchActivity.I1;
                                                                    final LaunchActivity launchActivity6 = LaunchActivity.this;
                                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                                    final int i34 = i26;
                                                                    final String str120 = str87;
                                                                    final String str121 = str88;
                                                                    final String str122 = str89;
                                                                    final String str123 = str90;
                                                                    final String str124 = str91;
                                                                    final String str125 = str92;
                                                                    final String str126 = str93;
                                                                    final String str127 = str94;
                                                                    final String str128 = str95;
                                                                    final String str129 = str96;
                                                                    final String str130 = str97;
                                                                    final String str131 = str98;
                                                                    final boolean z45 = z32;
                                                                    final Integer num12 = num9;
                                                                    final Long l11 = l8;
                                                                    final Long l12 = l9;
                                                                    final Integer num13 = num10;
                                                                    final String str132 = str99;
                                                                    final HashMap hashMap4 = hashMap3;
                                                                    final String str133 = str100;
                                                                    final String str134 = str101;
                                                                    final String str135 = str102;
                                                                    final String str136 = str103;
                                                                    final w1d w1dVar4 = w1dVar3;
                                                                    final String str137 = str104;
                                                                    final String str138 = str105;
                                                                    final String str139 = str106;
                                                                    final String str140 = str107;
                                                                    final boolean z46 = z33;
                                                                    final String str141 = str108;
                                                                    boolean z47 = i31;
                                                                    final int i35 = i27;
                                                                    final String str142 = str109;
                                                                    final String str143 = str110;
                                                                    final String str144 = str111;
                                                                    final d21 d21Var7 = d21Var5;
                                                                    final boolean z48 = z35;
                                                                    final int i36 = i28;
                                                                    final int i37 = i29;
                                                                    final int i38 = i30;
                                                                    final boolean z49 = z37;
                                                                    final String str145 = str114;
                                                                    final boolean z50 = z38;
                                                                    final boolean z51 = z39;
                                                                    final boolean z52 = z40;
                                                                    final boolean z53 = z41;
                                                                    final boolean z54 = z42;
                                                                    final String str146 = str115;
                                                                    final boolean z55 = z43;
                                                                    if (tL_error2 != null) {
                                                                        final boolean z56 = z36;
                                                                        final String str147 = str112;
                                                                        final String str148 = str113;
                                                                        final Integer num14 = num11;
                                                                        final byte[] bArr5 = bArr4;
                                                                        final int i39 = z47 ? 1 : 0;
                                                                        nm.h3(new Runnable() { // from class: n76
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                String str149 = LaunchActivity.I1;
                                                                                LaunchActivity launchActivity7 = LaunchActivity.this;
                                                                                int i40 = i34;
                                                                                String str150 = str120;
                                                                                String str151 = str121;
                                                                                String str152 = str122;
                                                                                String str153 = str123;
                                                                                String str154 = str124;
                                                                                String str155 = str125;
                                                                                String str156 = str126;
                                                                                String str157 = str127;
                                                                                String str158 = str128;
                                                                                String str159 = str129;
                                                                                String str160 = str130;
                                                                                String str161 = str131;
                                                                                boolean z57 = z45;
                                                                                Integer num15 = num12;
                                                                                Long l13 = l11;
                                                                                Long l14 = l12;
                                                                                Integer num16 = num13;
                                                                                String str162 = str132;
                                                                                HashMap hashMap5 = hashMap4;
                                                                                String str163 = str133;
                                                                                String str164 = str134;
                                                                                String str165 = str135;
                                                                                String str166 = str136;
                                                                                w1d w1dVar5 = w1dVar4;
                                                                                String str167 = str137;
                                                                                String str168 = str138;
                                                                                String str169 = str139;
                                                                                String str170 = str140;
                                                                                boolean z58 = z46;
                                                                                String str171 = str141;
                                                                                boolean z59 = i39;
                                                                                launchActivity7.C0(i40, str150, str151, str152, str153, str154, str155, str156, str157, str158, str159, str160, str161, z57, num15, l13, l14, num16, str162, hashMap5, str163, str164, str165, str166, w1dVar5, str167, str168, str169, str170, z58, str171, z59 ? 1 : 0, i35, str142, str143, str144, null, null, d21Var7, z48, i36, z56, i37, i38, str147, str148, z49, str145, z50, z51, z52, z53, z54, str146, num14, z55, bArr5);
                                                                            }
                                                                        });
                                                                        return;
                                                                    }
                                                                    TLObject tLObject2 = tLObject;
                                                                    if (tLObject2 instanceof vpb) {
                                                                        final ppb ppbVar = ((vpb) tLObject2).bot;
                                                                        boolean z57 = ppbVar != null && (ppbVar.show_in_side_menu || ppbVar.show_in_attach_menu);
                                                                        boolean z58 = ppbVar.inactive;
                                                                        final boolean z59 = z57;
                                                                        final Long l13 = l10;
                                                                        final String str149 = str116;
                                                                        final String str150 = str117;
                                                                        final qzc qzcVar3 = qzcVar;
                                                                        final j66 j66Var9 = j66Var8;
                                                                        if ((z58 || ppbVar.side_menu_disclaimer_needed) && z59) {
                                                                            final int i40 = z47 ? 1 : 0;
                                                                            wa7.U(launchActivity6, new d8f() { // from class: o76
                                                                                @Override // d8f
                                                                                public final void a(Object obj2) {
                                                                                    String str151 = LaunchActivity.I1;
                                                                                    ppb ppbVar2 = ppbVar;
                                                                                    ppbVar2.inactive = false;
                                                                                    ppbVar2.request_write_access = false;
                                                                                    r3e r3eVar = new r3e();
                                                                                    int i41 = i34;
                                                                                    gj7 w12 = gj7.w1(i41);
                                                                                    r3eVar.bot = w12.u1(w12.b2(l13));
                                                                                    r3eVar.enabled = true;
                                                                                    r3eVar.write_allowed = true;
                                                                                    ConnectionsManager.getInstance(i41).sendRequest(r3eVar, new vx0(i41, (byte) 1), 66);
                                                                                    LaunchActivity launchActivity7 = LaunchActivity.this;
                                                                                    String str152 = str120;
                                                                                    String str153 = str121;
                                                                                    String str154 = str122;
                                                                                    String str155 = str123;
                                                                                    String str156 = str124;
                                                                                    String str157 = str125;
                                                                                    String str158 = str126;
                                                                                    String str159 = str127;
                                                                                    String str160 = str128;
                                                                                    String str161 = str129;
                                                                                    String str162 = str130;
                                                                                    String str163 = str131;
                                                                                    boolean z60 = z45;
                                                                                    Integer num15 = num12;
                                                                                    Long l14 = l11;
                                                                                    Long l15 = l12;
                                                                                    Integer num16 = num13;
                                                                                    String str164 = str132;
                                                                                    HashMap hashMap5 = hashMap4;
                                                                                    String str165 = str133;
                                                                                    String str166 = str134;
                                                                                    String str167 = str135;
                                                                                    String str168 = str136;
                                                                                    w1d w1dVar5 = w1dVar4;
                                                                                    String str169 = str137;
                                                                                    String str170 = str138;
                                                                                    String str171 = str139;
                                                                                    String str172 = str140;
                                                                                    boolean z61 = z46;
                                                                                    String str173 = str141;
                                                                                    boolean z62 = i40;
                                                                                    launchActivity7.y0(i41, str152, str153, str154, str155, str156, str157, str158, str159, str160, str161, str162, str163, z60, num15, l14, l15, num16, str164, hashMap5, str165, str166, str167, str168, w1dVar5, str169, str170, str171, str172, z61, str173, z62 ? 1 : 0, i35, str142, str143, str144, str149, str150, d21Var7, z48, i36, i37, i38, z49, str145, qzcVar3, j66Var9, z59, true, z50, z51, z52, z53, z54, str146, z55);
                                                                                }
                                                                            }, d21Var7 != null ? new xy5(d21Var7, (byte) 7) : null);
                                                                            return;
                                                                        }
                                                                        if (ppbVar.request_write_access) {
                                                                            d21Var6 = d21Var7;
                                                                            qzcVar2 = qzcVar3;
                                                                            str118 = str145;
                                                                            z44 = z49;
                                                                            i32 = i38;
                                                                            i33 = i37;
                                                                        } else {
                                                                            if (!z48) {
                                                                                launchActivity6.y0(i34, str120, str121, str122, str123, str124, str125, str126, str127, str128, str129, str130, str131, z45, num12, l11, l12, num13, str132, hashMap4, str133, str134, str135, str136, w1dVar4, str137, str138, str139, str140, z46, str141, z47 ? 1 : 0, i35, str142, str143, str144, str149, str150, d21Var7, z48, i36, i37, i38, z49, str145, qzcVar3, j66Var9, false, false, z50, z51, z52, z53, z54, str146, z55);
                                                                                return;
                                                                            }
                                                                            d21Var6 = d21Var7;
                                                                            qzcVar2 = qzcVar3;
                                                                            str118 = str145;
                                                                            z44 = z49;
                                                                            i32 = i38;
                                                                            i33 = i37;
                                                                        }
                                                                        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                                                                        e R = LaunchActivity.R();
                                                                        final qzc qzcVar4 = qzcVar2;
                                                                        final d21 d21Var8 = d21Var6;
                                                                        final int i41 = z47 ? 1 : 0;
                                                                        qk.n(R, atomicBoolean, qzcVar4, new Runnable() { // from class: p76
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                String str151 = LaunchActivity.I1;
                                                                                LaunchActivity launchActivity7 = LaunchActivity.this;
                                                                                int i42 = launchActivity7.S;
                                                                                Long l14 = l13;
                                                                                nxh.c(i42, l14.longValue());
                                                                                ppb ppbVar2 = ppbVar;
                                                                                ppbVar2.inactive = false;
                                                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                                                ppbVar2.request_write_access = !atomicBoolean2.get();
                                                                                r3e r3eVar = new r3e();
                                                                                int i43 = i34;
                                                                                gj7 w12 = gj7.w1(i43);
                                                                                r3eVar.bot = w12.u1(w12.b2(l14));
                                                                                r3eVar.write_allowed = atomicBoolean2.get();
                                                                                ConnectionsManager.getInstance(i43).sendRequest(r3eVar, new vx0(i43, (byte) 2), 66);
                                                                                launchActivity7.y0(i43, str120, str121, str122, str123, str124, str125, str126, str127, str128, str129, str130, str131, z45, num12, l11, l12, num13, str132, hashMap4, str133, str134, str135, str136, w1dVar4, str137, str138, str139, str140, z46, str141, i41 ? 1 : 0, i35, str142, str143, str144, str149, str150, d21Var8, z48, i36, i33, i32, z44, str118, qzcVar4, j66Var9, false, false, z50, z51, z52, z53, z54, str146, z55);
                                                                            }
                                                                        });
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else {
                                                str52 = str60;
                                                str53 = str61;
                                            }
                                            launchActivity4.y0(i22, str55, str52, str53, str62, str63, str64, str65, str66, str67, str68, str69, str70, z22, num6, l6, l7, num7, str56, hashMap2, str71, str72, str73, str74, w1dVar2, str75, str76, str77, str57, z21, str58, z23 ? 1 : 0, i23, str78, str79, str80, str59, str85, d21Var4, z24, i19, i20, i24, z25, str83, b22, j66Var7, false, false, z26, z27, z28, z29, z30, str84, z31);
                                            return;
                                        }
                                        str36 = str61;
                                        str38 = str70;
                                        launchActivity = launchActivity4;
                                        j66Var5 = j66Var7;
                                        str39 = str64;
                                        str40 = str66;
                                        z14 = z22;
                                        str41 = str63;
                                        str45 = str65;
                                        str42 = str60;
                                        str46 = str62;
                                        str43 = str56;
                                        i10 = i22;
                                        str44 = str85;
                                    }
                                    str37 = str67;
                                    d21Var3 = d21Var4;
                                }
                                final String str86 = str38;
                                if (z25) {
                                    i11 = i10;
                                    str47 = str42;
                                    if (pe2.R(gj7.w1(i10).O0(Long.valueOf(-l5.longValue())))) {
                                        launchActivity.x0(l5, j66Var5, d21Var3, null);
                                        return;
                                    }
                                } else {
                                    i11 = i10;
                                    str47 = str42;
                                }
                                if (str44 == null) {
                                    if (str78 == null || str79 != null) {
                                        final String str87 = str43;
                                        LaunchActivity launchActivity5 = launchActivity;
                                        if (num6 != null) {
                                            if (num7 == null && l7 == null) {
                                                launchActivity2 = launchActivity5;
                                                num4 = num6;
                                                l3 = l7;
                                                i12 = i11;
                                                j66Var6 = j66Var5;
                                                final j66 j66Var8 = j66Var6;
                                                if (str87 == null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putBoolean("onlySelect", true);
                                                    bundle2.putBoolean("cantSendToChannels", true);
                                                    bundle2.putInt("dialogsType", 1);
                                                    bundle2.putString("selectAlertString", ki6.M0(2131745180, null));
                                                    bundle2.putString("selectAlertStringGroup", ki6.M0(2131745181, null));
                                                    zm3 zm3Var2 = new zm3(bundle2);
                                                    zm3Var2.H2 = new t66(launchActivity2, str87, i12, gj7.w1(i12).b2(l5));
                                                    if (nm.S1()) {
                                                        z18 = !launchActivity2.t0.getFragmentStack().isEmpty() && (launchActivity2.t0.getFragmentStack().get(launchActivity2.t0.getFragmentStack().size() + (-1)) instanceof dq6);
                                                        z17 = true;
                                                    } else {
                                                        z17 = true;
                                                        z18 = launchActivity2.s0.getFragmentStack().size() > 1 && (launchActivity2.s0.getFragmentStack().get(launchActivity2.s0.getFragmentStack().size() - 1) instanceof dq6);
                                                    }
                                                    ((ActionBarLayout) launchActivity2.O()).U(zm3Var2, z18, z17);
                                                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                                                        SecretMediaViewer.d().c(false, false);
                                                    } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                                                        PhotoViewer.s0().A(false, true);
                                                    } else if (l.F() && l.u().Z) {
                                                        l.u().l(false, true);
                                                    }
                                                    xjb.w();
                                                    mg5 mg5Var = mg5.r5;
                                                    if (mg5Var != null) {
                                                        mg5Var.dismiss();
                                                    }
                                                    kz9 kz9Var = kz9.T0;
                                                    if (kz9Var != null) {
                                                        kz9Var.dismiss();
                                                    }
                                                    if (nm.S1()) {
                                                        launchActivity2.s0.W(true, true);
                                                        launchActivity2.u0.W(true, true);
                                                    }
                                                    j66Var4 = j66Var8;
                                                } else if (str39 == null && str45 == null) {
                                                    Bundle bundle3 = new Bundle();
                                                    qzc b23 = gj7.w1(i12).b2(l5);
                                                    final LaunchActivity launchActivity6 = launchActivity2;
                                                    if (l5.longValue() < 0) {
                                                        final int i26 = i12;
                                                        num5 = num4;
                                                        final String str88 = str40;
                                                        final tub O03 = gj7.w1(i26).O0(Long.valueOf(-l5.longValue()));
                                                        if (z31) {
                                                            final String str89 = str46;
                                                            if (O03.linked_monoforum_id != 0) {
                                                                final String str90 = str41;
                                                                if (gj7.w1(i26).O0(Long.valueOf(O03.linked_monoforum_id)) == null) {
                                                                    vqd vqdVar = new vqd();
                                                                    vqdVar.channel = gj7.k1(O03);
                                                                    ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(i26);
                                                                    final String str91 = str44;
                                                                    final String str92 = str47;
                                                                    final d21 d21Var5 = d21Var3;
                                                                    final String str93 = str36;
                                                                    final int i27 = z23 ? 1 : 0;
                                                                    connectionsManager3.sendRequest(vqdVar, new RequestDelegate() { // from class: v66
                                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                                        public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                                            String str94 = LaunchActivity.I1;
                                                                            final LaunchActivity launchActivity7 = LaunchActivity.this;
                                                                            final int i28 = i26;
                                                                            final tub tubVar2 = O03;
                                                                            final j66 j66Var9 = j66Var8;
                                                                            final String str95 = str55;
                                                                            final String str96 = str92;
                                                                            final String str97 = str93;
                                                                            final String str98 = str89;
                                                                            final String str99 = str90;
                                                                            final String str100 = str39;
                                                                            final String str101 = str45;
                                                                            final String str102 = str88;
                                                                            final String str103 = str37;
                                                                            final String str104 = str68;
                                                                            final String str105 = str69;
                                                                            final String str106 = str86;
                                                                            final boolean z32 = z14;
                                                                            final Integer num9 = num5;
                                                                            final Long l8 = l6;
                                                                            final Long l9 = l3;
                                                                            final Integer num10 = num7;
                                                                            final String str107 = str87;
                                                                            final HashMap hashMap3 = hashMap2;
                                                                            final String str108 = str71;
                                                                            final String str109 = str72;
                                                                            final String str110 = str73;
                                                                            final String str111 = str74;
                                                                            final w1d w1dVar3 = w1dVar2;
                                                                            final String str112 = str75;
                                                                            final String str113 = str76;
                                                                            final String str114 = str77;
                                                                            final String str115 = str57;
                                                                            final boolean z33 = z21;
                                                                            final String str116 = str58;
                                                                            boolean z34 = i27;
                                                                            final int i29 = i23;
                                                                            final String str117 = str78;
                                                                            final String str118 = str79;
                                                                            final String str119 = str80;
                                                                            final String str120 = str59;
                                                                            final String str121 = str91;
                                                                            final d21 d21Var6 = d21Var5;
                                                                            final boolean z35 = z24;
                                                                            final int i30 = i19;
                                                                            final boolean z36 = z20;
                                                                            final int i31 = i20;
                                                                            final int i32 = i24;
                                                                            final String str122 = str81;
                                                                            final String str123 = str82;
                                                                            final boolean z37 = z25;
                                                                            final String str124 = str83;
                                                                            final boolean z38 = z26;
                                                                            final boolean z39 = z27;
                                                                            final boolean z40 = z28;
                                                                            final boolean z41 = z29;
                                                                            final boolean z42 = z30;
                                                                            final String str125 = str84;
                                                                            final Integer num11 = num8;
                                                                            final boolean z43 = z31;
                                                                            final byte[] bArr4 = bArr3;
                                                                            final int i33 = z34 ? 1 : 0;
                                                                            nm.h3(new Runnable() { // from class: g76
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    String str126 = LaunchActivity.I1;
                                                                                    TLObject tLObject2 = tLObject;
                                                                                    boolean z44 = tLObject2 instanceof pad;
                                                                                    j66 j66Var10 = j66Var9;
                                                                                    if (!z44) {
                                                                                        try {
                                                                                            j66Var10.run();
                                                                                            return;
                                                                                        } catch (Exception e4) {
                                                                                            tg4.g(e4, true);
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                    pad padVar = (pad) tLObject2;
                                                                                    int i34 = i28;
                                                                                    gj7.w1(i34).q4(padVar.users, false);
                                                                                    gj7.w1(i34).j4(padVar.chats, false);
                                                                                    xl7.b0(i34).r1(padVar.users, padVar.chats, false, true);
                                                                                    if (gj7.w1(i34).O0(Long.valueOf(tubVar2.linked_monoforum_id)) == null) {
                                                                                        try {
                                                                                            j66Var10.run();
                                                                                            return;
                                                                                        } catch (Exception e5) {
                                                                                            tg4.g(e5, true);
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                    LaunchActivity launchActivity8 = LaunchActivity.this;
                                                                                    String str127 = str95;
                                                                                    String str128 = str96;
                                                                                    String str129 = str97;
                                                                                    String str130 = str98;
                                                                                    String str131 = str99;
                                                                                    String str132 = str100;
                                                                                    String str133 = str101;
                                                                                    String str134 = str102;
                                                                                    String str135 = str103;
                                                                                    String str136 = str104;
                                                                                    String str137 = str105;
                                                                                    String str138 = str106;
                                                                                    boolean z45 = z32;
                                                                                    Integer num12 = num9;
                                                                                    Long l10 = l8;
                                                                                    Long l11 = l9;
                                                                                    Integer num13 = num10;
                                                                                    String str139 = str107;
                                                                                    HashMap hashMap4 = hashMap3;
                                                                                    String str140 = str108;
                                                                                    String str141 = str109;
                                                                                    String str142 = str110;
                                                                                    String str143 = str111;
                                                                                    w1d w1dVar4 = w1dVar3;
                                                                                    String str144 = str112;
                                                                                    String str145 = str113;
                                                                                    String str146 = str114;
                                                                                    String str147 = str115;
                                                                                    boolean z46 = z33;
                                                                                    String str148 = str116;
                                                                                    boolean z47 = i33;
                                                                                    launchActivity8.C0(i34, str127, str128, str129, str130, str131, str132, str133, str134, str135, str136, str137, str138, z45, num12, l10, l11, num13, str139, hashMap4, str140, str141, str142, str143, w1dVar4, str144, str145, str146, str147, z46, str148, z47 ? 1 : 0, i29, str117, str118, str119, str120, str121, d21Var6, z35, i30, z36, i31, i32, str122, str123, z37, str124, z38, z39, z40, z41, z42, str125, num11, z43, bArr4);
                                                                                }
                                                                            });
                                                                        }
                                                                    });
                                                                    return;
                                                                }
                                                                l4 = l5;
                                                                j66Var4 = j66Var8;
                                                                str50 = str57;
                                                                str49 = str58;
                                                                i13 = i23;
                                                                i14 = i24;
                                                                bArr2 = bArr3;
                                                                launchActivity3 = launchActivity6;
                                                                str41 = str90;
                                                                i15 = i26;
                                                                bundle3.putLong("chat_id", O03.linked_monoforum_id);
                                                                j = -O03.linked_monoforum_id;
                                                                str48 = "chat_id";
                                                            }
                                                        }
                                                        l4 = l5;
                                                        j66Var4 = j66Var8;
                                                        str50 = str57;
                                                        str49 = str58;
                                                        i13 = i23;
                                                        i14 = i24;
                                                        bArr2 = bArr3;
                                                        launchActivity3 = launchActivity6;
                                                        i15 = i26;
                                                        bundle3.putLong("chat_id", -l4.longValue());
                                                        j = l4.longValue();
                                                        str48 = "chat_id";
                                                    } else {
                                                        l4 = l5;
                                                        str48 = "chat_id";
                                                        num5 = num4;
                                                        j66Var4 = j66Var8;
                                                        str49 = str58;
                                                        i13 = i23;
                                                        i14 = i24;
                                                        String str94 = str86;
                                                        bArr2 = bArr3;
                                                        launchActivity3 = launchActivity6;
                                                        i15 = i12;
                                                        str50 = str57;
                                                        bundle3.putLong("user_id", l4.longValue());
                                                        long longValue4 = l4.longValue();
                                                        if (str94 != null) {
                                                            if (str94.startsWith("@")) {
                                                                str94 = " ".concat(str94);
                                                            }
                                                            bundle3.putString("start_text", str94);
                                                        }
                                                        j = longValue4;
                                                    }
                                                    if (str41 == null || b23 == null || !b23.bot) {
                                                        z15 = false;
                                                    } else {
                                                        bundle3.putString("botUser", str41);
                                                        z15 = true;
                                                    }
                                                    if (launchActivity3.a1) {
                                                        launchActivity3.a1 = false;
                                                        bundle3.putBoolean("premium_bot", true);
                                                    }
                                                    if (num5 != null) {
                                                        bundle3.putInt("message_id", num5.intValue());
                                                        if (num8 != null) {
                                                            bundle3.putInt("task_id", num8.intValue());
                                                        }
                                                        if (bArr2 != null) {
                                                            bundle3.putByteArray("poll_option_id", bArr2);
                                                        }
                                                    }
                                                    if (str50 != null) {
                                                        bundle3.putString("voicechat", str50);
                                                    }
                                                    byte[] bArr4 = bArr2;
                                                    if (z21) {
                                                        bundle3.putBoolean("videochat", true);
                                                    }
                                                    if (str49 != null) {
                                                        bundle3.putString("livestream", str49);
                                                    }
                                                    if (i13 >= 0) {
                                                        bundle3.putInt("video_timestamp", i13);
                                                    }
                                                    if (str79 != null) {
                                                        str51 = str79;
                                                        bundle3.putString("attach_bot", str51);
                                                    } else {
                                                        str51 = str79;
                                                    }
                                                    if (str78 != null) {
                                                        z16 = z15;
                                                        bundle3.putString("attach_bot_start_command", str78);
                                                    } else {
                                                        z16 = z15;
                                                    }
                                                    e eVar4 = (arrayList4.isEmpty() || str50 != null) ? null : (e) h50.g(1, arrayList4);
                                                    if (eVar4 == null || gj7.w1(i15).C(bundle3, eVar4, null, null)) {
                                                        boolean z32 = (eVar4 instanceof yv1) && ((yv1) eVar4).a() == j;
                                                        if (z16 && z32) {
                                                            ArrayList arrayList5 = new ArrayList();
                                                            ArrayList<zh0> arrayList6 = eVar4.sheetsStack;
                                                            if (arrayList6 != null) {
                                                                arrayList5.addAll(arrayList6);
                                                            }
                                                            if ((eVar4.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar4.getParentLayout()).v()) != null && v != eVar4 && (arrayList3 = v.sheetsStack) != null) {
                                                                arrayList5.addAll(arrayList3);
                                                            }
                                                            int size = arrayList5.size();
                                                            int i28 = 0;
                                                            while (i28 < size) {
                                                                Object obj2 = arrayList5.get(i28);
                                                                i28++;
                                                            }
                                                            ArrayList arrayList7 = new ArrayList(ny0.e1);
                                                            int size2 = arrayList7.size();
                                                            int i29 = 0;
                                                            while (i29 < size2) {
                                                                Object obj3 = arrayList7.get(i29);
                                                                i29++;
                                                                ny0 ny0Var = (ny0) obj3;
                                                                if (ny0Var.M == j) {
                                                                    ny0Var.m(true);
                                                                }
                                                            }
                                                            yv1 yv1Var3 = (yv1) eVar4;
                                                            if (yv1Var3.E8 != 0) {
                                                                yv1Var3.getMessagesController().T4(yv1Var3.f, str41);
                                                            } else {
                                                                yv1Var3.j7 = true;
                                                                gj7 messagesController = yv1Var3.getMessagesController();
                                                                qzc qzcVar = yv1Var3.f;
                                                                yv1Var3.D8 = str41;
                                                                messagesController.T4(qzcVar, str41);
                                                                yv1Var3.fd(false);
                                                            }
                                                        } else {
                                                            if (str51 == null || !z32) {
                                                                long j3 = -j;
                                                                tub O04 = gj7.w1(launchActivity3.S).O0(Long.valueOf(j3));
                                                                if (z29 || i14 > 0) {
                                                                    String str95 = str48;
                                                                    try {
                                                                        j66Var4.run();
                                                                    } catch (Exception e4) {
                                                                        tg4.g(e4, true);
                                                                    }
                                                                    if (launchActivity3.isFinishing()) {
                                                                        return;
                                                                    }
                                                                    Bundle bundle4 = new Bundle();
                                                                    if (l4.longValue() < 0) {
                                                                        bundle4.putLong(str95, -l4.longValue());
                                                                    } else {
                                                                        bundle4.putLong("user_id", l4.longValue());
                                                                    }
                                                                    if (i14 > 0) {
                                                                        bundle4.putBoolean("open_gifts", true);
                                                                        bundle4.putInt("open_gifts_collection", i14);
                                                                        if (l4.longValue() == b6f.h(launchActivity3.S).e()) {
                                                                            bundle4.putBoolean("my_profile", true);
                                                                        }
                                                                    }
                                                                    e n0 = i14 > 0 ? null : kt0.n0(launchActivity3.S, l4.longValue());
                                                                    jr5 O = launchActivity3.O();
                                                                    if (n0 == null) {
                                                                        n0 = new ProfileActivity(bundle4, null);
                                                                    }
                                                                    ((ActionBarLayout) O).S(n0);
                                                                    return;
                                                                }
                                                                if (O04 == null || !O04.forum) {
                                                                    long j4 = j;
                                                                    Integer num9 = num5;
                                                                    gj7 w12 = gj7.w1(i15);
                                                                    int intValue = num9 == null ? 0 : num9.intValue();
                                                                    ag2 ag2Var = new ag2();
                                                                    ag2Var.h = launchActivity3;
                                                                    ag2Var.b = j66Var4;
                                                                    ag2Var.c = str49;
                                                                    ag2Var.d = eVar4;
                                                                    ag2Var.a = j4;
                                                                    ag2Var.e = num9;
                                                                    ag2Var.f = bundle3;
                                                                    w12.s0(j4, intValue, ag2Var);
                                                                    return;
                                                                }
                                                                Long valueOf = (l3 != null || num5 == null) ? l3 : Long.valueOf(num5.intValue());
                                                                if (valueOf != null && valueOf.longValue() != 0) {
                                                                    launchActivity3.m0(j, num5, null, num8, bArr4, new w66(j66Var4, (byte) 0), 0, -1);
                                                                    return;
                                                                }
                                                                Bundle k = ss6.k(j3, str48);
                                                                if (str50 != null) {
                                                                    k.putString("voicechat", str50);
                                                                }
                                                                if (z21) {
                                                                    k.putBoolean("videochat", true);
                                                                }
                                                                launchActivity3.u0(uue.O0(launchActivity3, k));
                                                                try {
                                                                    j66Var4.run();
                                                                    return;
                                                                } catch (Exception e5) {
                                                                    tg4.g(e5, true);
                                                                    return;
                                                                }
                                                            }
                                                            yv1 yv1Var4 = (yv1) eVar4;
                                                            yv1Var4.getClass();
                                                            qtd qtdVar = new qtd();
                                                            qtdVar.username = str51;
                                                            yv1Var4.getConnectionsManager().sendRequest(qtdVar, new ho1(yv1Var4, (byte) 5));
                                                        }
                                                    }
                                                } else {
                                                    int i30 = i12;
                                                    String str96 = str40;
                                                    j66Var4 = j66Var8;
                                                    LaunchActivity launchActivity7 = launchActivity2;
                                                    qzc b24 = gj7.w1(i30).b2(l5);
                                                    if (b24 == null || (b24.bot && b24.bot_nochats)) {
                                                        try {
                                                            if (arrayList4.isEmpty()) {
                                                                return;
                                                            }
                                                            u41.b0((e) arrayList4.get(arrayList4.size() - 1)).t(ki6.M0(2131753063, null), null).j();
                                                            return;
                                                        } catch (Exception e6) {
                                                            tg4.g(e6, true);
                                                            return;
                                                        }
                                                    }
                                                    Bundle k2 = rh4.k(2, "onlySelect", "dialogsType", true);
                                                    k2.putBoolean("resetDelegate", false);
                                                    k2.putBoolean("closeFragment", false);
                                                    k2.putBoolean("allowGroups", str39 != null);
                                                    k2.putBoolean("allowChannels", str45 != null);
                                                    String str97 = TextUtils.isEmpty(str39) ? TextUtils.isEmpty(str45) ? null : str45 : str39;
                                                    zm3 zm3Var3 = new zm3(k2);
                                                    zm3Var3.H2 = new u66(launchActivity7, i30, b24, str96, str97, zm3Var3);
                                                    launchActivity7.u0(zm3Var3);
                                                }
                                            } else if (l5.longValue() < 0) {
                                                j66 j66Var9 = j66Var5;
                                                int A0 = launchActivity5.A0(i11, j66Var9, num6, num7, l7, null, null, gj7.w1(i11).O0(Long.valueOf(-l5.longValue())), null, null, 0, -1);
                                                iArr2[0] = A0;
                                                if (A0 != 0) {
                                                    return;
                                                }
                                                z12 = true;
                                                j66Var4 = j66Var9;
                                            }
                                        }
                                        j66Var6 = j66Var5;
                                        launchActivity2 = launchActivity5;
                                        num4 = num6;
                                        l3 = l7;
                                        i12 = i11;
                                        final j66 j66Var82 = j66Var6;
                                        if (str87 == null) {
                                        }
                                    } else {
                                        qzc b25 = gj7.w1(i11).b2(l5);
                                        if (b25 == null || !b25.bot) {
                                            z19 = true;
                                            r13 = 0;
                                            b0 = u41.b0((e) h50.g(1, arrayList4));
                                            i16 = 2131752929;
                                        } else if (b25.bot_attach_menu) {
                                            long longValue5 = l5.longValue();
                                            kxd kxdVar2 = new kxd();
                                            gj7 w13 = gj7.w1(i11);
                                            kxdVar2.bot = w13.u1(w13.b2(l5));
                                            ConnectionsManager.getInstance(i11).sendRequest(kxdVar2, new rt0(launchActivity, i11, str44, str80, b25, str78, longValue5));
                                            z19 = true;
                                            j66Var4 = j66Var5;
                                            z12 = z19;
                                        } else {
                                            z19 = true;
                                            b0 = u41.b0((e) h50.g(1, arrayList4));
                                            i16 = 2131753064;
                                            r13 = 0;
                                        }
                                        emb.w(r13, i16, b0, r13);
                                        j66Var4 = j66Var5;
                                        z12 = z19;
                                    }
                                    j66Var4.run();
                                    return;
                                }
                                qzc b26 = gj7.w1(i11).b2(l5);
                                if (b26 != null && b26.bot) {
                                    gj7.w1(i11).N3(null, b26, str44, 0, d21Var3, z26, z27);
                                }
                                j66Var4 = j66Var5;
                                z12 = true;
                                j66Var4.run();
                                return;
                            }
                            j66Var4.run();
                            return;
                        } catch (Exception e7) {
                            tg4.g(e7, z12);
                            return;
                        }
                        j66Var4 = j66Var7;
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (R instanceof yv1) {
                                ((yv1) R).ec();
                            }
                            Typeface typeface = nm.a;
                            try {
                                Double.parseDouble(str55);
                                z13 = true;
                            } catch (NumberFormatException unused2) {
                                z13 = false;
                            }
                            if (z13) {
                                u41.b0(R).t(ki6.M0(2131747750, null), null).j();
                            } else {
                                u41.b0(R).t(ki6.M0(2131747703, null), null).j();
                            }
                        }
                        z12 = true;
                    }
                };
                d21Var2 = d21Var2;
                e2.a(str, str31, d8fVar);
                iArr = iArr2;
                zeVar = zeVar4;
                b = 0;
                j66Var = null;
                if (iArr[b] != 0) {
                }
            }
        }
        i7 = i;
        b = 0;
        iArr = iArr2;
        j66Var = null;
        zeVar = zeVar4;
        if (iArr[b] != 0) {
        }
    }

    public final void D(int i) {
        Q1 = this;
        Set set = v80.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - fna.F) >= 86400) {
            fna.F = currentTimeMillis;
            Utilities.f.b(new xe(currentTimeMillis, (Object) og4.k(4), (byte) 6));
        }
        if (y21.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - fna.G) >= 3600) {
                fna.G = currentTimeMillis2;
                Utilities.f.b(new wx0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT < 26 || i != 0) && !this.C1) {
            Utilities.e.c(new jx1(this, i, (byte) 2), 2000L);
        }
    }

    public final void E0(int i) {
        this.B0.setInternalNavigationBarColor(i);
        oz0 P = P();
        if (P != null) {
            P.setNavigationBarColor(i);
        }
    }

    public final void F() {
        if (!nm.S1() || this.u0 == null) {
            return;
        }
        Boolean bool = nm.L;
        if (bool != null) {
            if (bool.booleanValue() != (org.telegram.messenger.a.b != null && org.telegram.messenger.a.b.getResources().getBoolean(R.bool.isTablet))) {
                return;
            }
        }
        if (nm.E || (nm.R1() && getResources().getConfiguration().orientation != 2)) {
            this.Q0 = true;
            List<org.telegram.ui.ActionBar.e> fragmentStack = this.u0.getFragmentStack();
            if (!fragmentStack.isEmpty()) {
                while (fragmentStack.size() > 0) {
                    org.telegram.ui.ActionBar.e eVar = fragmentStack.get(0);
                    if (eVar instanceof yv1) {
                        yv1 yv1Var = (yv1) eVar;
                        yv1Var.r5 = true;
                        yv1Var.s5 = true;
                    }
                    eVar.onPause();
                    eVar.onFragmentDestroy();
                    eVar.setParentLayout(null);
                    fragmentStack.remove(eVar);
                    this.s0.b(-1, eVar);
                }
                c88 c88Var = this.C0;
                if (c88Var == null || c88Var.b.getVisibility() != 0) {
                    this.s0.W(true, true);
                }
            }
            this.u0.getView().setVisibility(8);
            this.x0.setVisibility(this.s0.getFragmentStack().isEmpty() ? 0 : 8);
            return;
        }
        this.Q0 = false;
        List<org.telegram.ui.ActionBar.e> fragmentStack2 = this.s0.getFragmentStack();
        if (fragmentStack2.size() >= 2) {
            while (1 < fragmentStack2.size()) {
                org.telegram.ui.ActionBar.e eVar2 = fragmentStack2.get(1);
                if (eVar2 instanceof yv1) {
                    yv1 yv1Var2 = (yv1) eVar2;
                    yv1Var2.r5 = true;
                    yv1Var2.s5 = true;
                }
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                eVar2.setParentLayout(null);
                fragmentStack2.remove(eVar2);
                this.u0.b(-1, eVar2);
            }
            c88 c88Var2 = this.C0;
            if (c88Var2 == null || c88Var2.b.getVisibility() != 0) {
                this.s0.W(true, true);
                this.u0.W(true, true);
            }
        }
        this.u0.getView().setVisibility(this.u0.getFragmentStack().isEmpty() ? 8 : 0);
        this.x0.setVisibility(this.u0.getFragmentStack().isEmpty() ? 0 : 8);
    }

    public final void F0() {
        int indexOfChild = this.B0.indexOfChild(this.B0.indexOfChild(this.v0) != -1 ? this.v0 : this.s0.getView());
        if (indexOfChild != -1) {
            this.B0.removeViewAt(indexOfChild);
        }
        if (nm.S1()) {
            getWindow().setSoftInputMode(16);
            y86 y86Var = new y86(this, this);
            this.v0 = y86Var;
            uu3 uu3Var = this.B0;
            if (indexOfChild != -1) {
                uu3Var.addView(y86Var, indexOfChild, nqh.c(-1.0f, -1));
            } else {
                uu3Var.addView(y86Var, nqh.c(-1.0f, -1));
            }
            pa1 pa1Var = new pa1(this, null);
            this.x0 = pa1Var;
            pa1Var.setOccupyStatusBar(false);
            this.x0.O(aje.q0());
            this.v0.addView(this.x0, nqh.w(-1, -1));
            ViewGroup viewGroup = (ViewGroup) this.s0.getView().getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.s0.getView());
            }
            this.v0.addView(this.s0.getView());
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.u0 = actionBarLayout;
            actionBarLayout.X0 = true;
            actionBarLayout.setFragmentStack(this.j0);
            this.u0.setDelegate(this);
            this.v0.addView(this.u0.getView());
            FrameLayout frameLayout = new FrameLayout(this);
            this.w0 = frameLayout;
            ArrayList arrayList = this.i0;
            frameLayout.setVisibility(arrayList.isEmpty() ? 8 : 0);
            this.w0.setBackgroundColor(1056964608);
            this.v0.addView(this.w0);
            this.w0.setOnTouchListener(new b7(this, r5));
            this.w0.setOnClickListener(new z20((byte) 9));
            ActionBarLayout actionBarLayout2 = new ActionBarLayout(this, false);
            this.t0 = actionBarLayout2;
            actionBarLayout2.W0 = true;
            actionBarLayout2.setRemoveActionBarExtraHeight(true);
            this.t0.setBackgroundView(this.w0);
            this.t0.setUseAlphaAnimations(true);
            this.t0.setFragmentStack(arrayList);
            this.t0.setDelegate(this);
            this.t0.setDrawerLayoutContainer(this.B0);
            ViewGroup view = this.t0.getView();
            view.setVisibility(arrayList.isEmpty() ? (byte) 8 : (byte) 0);
            this.v0.addView(view);
        } else {
            ViewGroup viewGroup2 = (ViewGroup) this.s0.getView().getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.s0.getView());
            }
            this.s0.setFragmentStack(this.h0);
            uu3 uu3Var2 = this.B0;
            ActionBarLayout actionBarLayout3 = this.s0;
            if (indexOfChild != -1) {
                uu3Var2.addView(actionBarLayout3.getView(), indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                uu3Var2.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        dlh.a(this, fna.t1, false);
    }

    public final void G() {
        ActionBarLayout actionBarLayout;
        if (this.s0 == null || this.o1 || !b6f.h(this.S).o()) {
            return;
        }
        boolean z = eta.n(this.S).a;
        List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
        boolean z2 = !fragmentStack.isEmpty() && (fragmentStack.get(0) instanceof ysa);
        if (!z2 && nm.S1() && (actionBarLayout = this.t0) != null) {
            List<org.telegram.ui.ActionBar.e> fragmentStack2 = actionBarLayout.getFragmentStack();
            z2 = fragmentStack.isEmpty() && !fragmentStack2.isEmpty() && (fragmentStack2.get(0) instanceof ysa);
        }
        if (z != z2) {
            if (nm.S1()) {
                this.t0.Z();
                this.u0.Z();
                if (!this.Q0) {
                    if (this.u0.getFragmentStack().isEmpty()) {
                        this.x0.setVisibility(0);
                    }
                    this.u0.getView().setVisibility(8);
                }
                this.t0.getView().setVisibility(8);
            }
            this.s0.Z();
            this.s0.b(-3, z ? new ysa(null) : new dq6());
            this.s0.W(true, true);
            if (nm.S1()) {
                this.t0.W(true, true);
                this.u0.W(true, true);
            }
        }
    }

    public final ze G0(AlertDialog$Builder alertDialog$Builder) {
        try {
            ze o = alertDialog$Builder.o();
            o.setCanceledOnTouchOutside(true);
            o.setOnDismissListener(new yg(this, o, (byte) 10));
            this.G0.add(o);
            return o;
        } catch (Exception e) {
            tg4.g(e, true);
            return null;
        }
    }

    public final void H(boolean z, boolean z2, boolean z3) {
        wv1 wv1Var;
        boolean z4;
        ArrayList arrayList = this.h0;
        boolean z5 = true;
        org.telegram.ui.ActionBar.e eVar = !arrayList.isEmpty() ? (org.telegram.ui.ActionBar.e) h50.g(1, arrayList) : null;
        char c = 2;
        if (eVar != null && (eVar.isRemovingFromStack() || eVar.isInPreviewMode())) {
            eVar = arrayList.size() > 1 ? (org.telegram.ui.ActionBar.e) h50.g(2, arrayList) : null;
        }
        if (eVar != null) {
            eVar.hasForceLightStatusBar();
        }
        if (z2) {
            if (eVar != null) {
                z4 = eVar.isLightStatusBar();
                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                    ActionBarLayout actionBarLayout = (ActionBarLayout) eVar.getParentLayout();
                    if (actionBarLayout.v() == null || actionBarLayout.v().getLastSheet() == null) {
                        ArrayList<zh0> arrayList2 = eVar.sheetsStack;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            zh0 zh0Var = (zh0) h50.g(1, eVar.sheetsStack);
                            if (zh0Var.s()) {
                                z4 = zh0Var.f();
                            }
                        }
                    } else {
                        zh0 lastSheet = actionBarLayout.v().getLastSheet();
                        if (lastSheet.s()) {
                            z4 = lastSheet.f();
                        }
                    }
                }
            } else {
                z4 = ro2.h(aje.v0(null, aje.m8, true)) > 0.699999988079071d;
            }
            nm.p3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            int v0 = (eVar == null || !z) ? aje.v0(null, aje.U6, true) : eVar.getNavigationBarColor();
            if (eVar instanceof yv1) {
                yv1 yv1Var = (yv1) eVar;
                if (!yv1Var.Oc || (yv1Var.w.s != 1 && ((wv1Var = yv1Var.Na) == null || !wv1Var.j))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (P() != null && P().L > 0) {
                c = 0;
            }
            if (this.s0.v() != null) {
                x54 v = this.s0.v();
                if (v.sheetsStack != null) {
                    for (int i = 0; i < v.sheetsStack.size(); i++) {
                        zh0 zh0Var2 = v.sheetsStack.get(i);
                        if (zh0Var2.w()) {
                            v0 = zh0Var2.e(v0);
                            c = 0;
                        }
                    }
                }
            }
            Iterator it = ny0.e1.iterator();
            while (it.hasNext()) {
                v0 = ((ny0) it.next()).e(v0);
                c = 0;
            }
            E0(v0);
            if ((c != 0 || nm.B(v0) < 0.721f) && c != 1) {
                z5 = false;
            }
            nm.m3(this, z5);
        }
        if (z2) {
            getWindow().setStatusBarColor(0);
        }
    }

    public final void I(boolean z) {
        ne2 ne2Var;
        long j;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = false;
        if (sharedInstance == null || (ne2Var = sharedInstance.groupCall) == null) {
            this.p0 = false;
            return;
        }
        boolean z3 = this.p0;
        p5c groupCallPeer = sharedInstance.getGroupCallPeer();
        if (groupCallPeer != null) {
            j = groupCallPeer.user_id;
            if (j == 0) {
                long j2 = groupCallPeer.chat_id;
                if (j2 == 0) {
                    j2 = groupCallPeer.channel_id;
                }
                j = -j2;
            }
        } else {
            j = b6f.h(this.S).n;
        }
        d1c d1cVar = (d1c) ne2Var.d.f(j);
        boolean z4 = (d1cVar == null || d1cVar.can_self_unmute || !d1cVar.muted) ? false : true;
        if (z4 && d1cVar.raise_hand_rating != 0) {
            z2 = true;
        }
        this.p0 = z2;
        if (z || !z3 || z2 || z4 || mg5.r5 != null) {
            return;
        }
        O0(38);
    }

    public final void I0(tx4 tx4Var) {
        org.telegram.ui.ActionBar.e eVar;
        ArrayList arrayList = this.i0;
        if (arrayList.isEmpty()) {
            ArrayList arrayList2 = this.j0;
            if (arrayList2.isEmpty()) {
                ArrayList arrayList3 = this.h0;
                eVar = !arrayList3.isEmpty() ? (org.telegram.ui.ActionBar.e) h50.g(1, arrayList3) : null;
            } else {
                eVar = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList2);
            }
        } else {
            eVar = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList);
        }
        if (u41.a(eVar)) {
            tx4Var.a(u41.b0(eVar)).j();
        }
    }

    public final void J() {
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((org.telegram.ui.ActionBar.e) obj).onFragmentDestroy();
        }
        arrayList.clear();
        if (nm.S1()) {
            ArrayList arrayList2 = this.i0;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                ((org.telegram.ui.ActionBar.e) obj2).onFragmentDestroy();
            }
            arrayList2.clear();
            ArrayList arrayList3 = this.j0;
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                ((org.telegram.ui.ActionBar.e) obj3).onFragmentDestroy();
            }
            arrayList3.clear();
        }
    }

    public final void J0() {
        boolean z;
        byte b;
        boolean z2;
        hi6 hi6Var;
        if (!b6f.h(this.S).o()) {
            return;
        }
        try {
            if (this.K0 || org.telegram.messenger.a.x) {
                return;
            }
            String string = gj7.g1().getString("language_showed2", "");
            final String str = gj7.w1(this.S).y3;
            if (string.equals(str)) {
                if (y21.a) {
                    tg4.b("alert already showed for ".concat(string));
                    return;
                }
                return;
            }
            final hi6[] hi6VarArr = new hi6[2];
            byte b2 = 0;
            String str2 = str.contains("-") ? str.split("-")[0] : str;
            String str3 = "in".equals(str2) ? "id" : "iw".equals(str2) ? "he" : "jw".equals(str2) ? "jv" : null;
            int i = 0;
            while (true) {
                if (i >= ki6.D0().J.size()) {
                    b = b2;
                    z2 = true;
                    break;
                }
                try {
                    hi6 hi6Var2 = (hi6) ki6.D0().J.get(i);
                    b = b2;
                    z2 = true;
                    z2 = true;
                    try {
                        if (hi6Var2.c.equals("en")) {
                            hi6VarArr[b] = hi6Var2;
                        }
                        if (hi6Var2.c.replace("_", "-").equals(str) || hi6Var2.c.equals(str2) || hi6Var2.c.equals(str3)) {
                            hi6VarArr[1] = hi6Var2;
                        }
                        if (hi6VarArr[b] != null && hi6VarArr[1] != null) {
                            break;
                        }
                        i++;
                        b2 = b;
                    } catch (Exception e) {
                        e = e;
                        z = z2;
                        tg4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                    z = z2;
                    tg4.g(e, z);
                    return;
                }
            }
            hi6 hi6Var3 = hi6VarArr[b];
            if (hi6Var3 == null || (hi6Var = hi6VarArr[z2 ? 1 : 0]) == null || hi6Var3 == hi6Var) {
                return;
            }
            if (y21.a) {
                tg4.b("show lang alert for " + hi6VarArr[b].b() + " and " + hi6VarArr[z2 ? 1 : 0].b());
            }
            this.L0 = null;
            this.M0 = null;
            boolean z3 = z2 ? 1 : 0;
            this.K0 = z3;
            kvd kvdVar = new kvd();
            kvdVar.lang_pack = "android";
            kvdVar.lang_code = hi6VarArr[z3 ? 1 : 0].c();
            kvdVar.keys.add("English");
            kvdVar.keys.add("ChooseYourLanguage");
            kvdVar.keys.add("ChooseYourLanguageOther");
            kvdVar.keys.add("ChangeLanguageLater");
            final byte b3 = b;
            ConnectionsManager.getInstance(this.S).sendRequest(kvdVar, new RequestDelegate(this) { // from class: a86
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    int i2 = 0;
                    switch (b3) {
                        case 0:
                            String str4 = LaunchActivity.I1;
                            final HashMap hashMap = new HashMap();
                            if (tLObject instanceof Vector) {
                                Vector vector = (Vector) tLObject;
                                while (i2 < vector.objects.size()) {
                                    pac pacVar = (pac) vector.objects.get(i2);
                                    hashMap.put(pacVar.key, pacVar.value);
                                    i2++;
                                }
                            }
                            final byte b4 = 1;
                            final LaunchActivity launchActivity = this.b;
                            final hi6[] hi6VarArr2 = hi6VarArr;
                            final String str5 = str;
                            nm.h3(new Runnable() { // from class: o86
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    String str6 = str5;
                                    hi6[] hi6VarArr3 = hi6VarArr2;
                                    HashMap hashMap2 = hashMap;
                                    LaunchActivity launchActivity2 = launchActivity;
                                    switch (b5) {
                                        case 0:
                                            String str7 = LaunchActivity.I1;
                                            launchActivity2.M0 = hashMap2;
                                            if (launchActivity2.L0 != null) {
                                                launchActivity2.K0(hi6VarArr3[1], hi6VarArr3[0], str6);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity2.L0 = hashMap2;
                                            if (launchActivity2.M0 != null) {
                                                launchActivity2.K0(hi6VarArr3[1], hi6VarArr3[0], str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            String str6 = LaunchActivity.I1;
                            final HashMap hashMap2 = new HashMap();
                            if (tLObject instanceof Vector) {
                                Vector vector2 = (Vector) tLObject;
                                while (i2 < vector2.objects.size()) {
                                    pac pacVar2 = (pac) vector2.objects.get(i2);
                                    hashMap2.put(pacVar2.key, pacVar2.value);
                                    i2++;
                                }
                            }
                            final byte b5 = 0;
                            final LaunchActivity launchActivity2 = this.b;
                            final hi6[] hi6VarArr3 = hi6VarArr;
                            final String str7 = str;
                            nm.h3(new Runnable() { // from class: o86
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    String str62 = str7;
                                    hi6[] hi6VarArr32 = hi6VarArr3;
                                    HashMap hashMap22 = hashMap2;
                                    LaunchActivity launchActivity22 = launchActivity2;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(hi6VarArr32[1], hi6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(hi6VarArr32[1], hi6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            }, 8);
            kvd kvdVar2 = new kvd();
            kvdVar2.lang_pack = "android";
            kvdVar2.lang_code = hi6VarArr[b3].c();
            kvdVar2.keys.add("English");
            kvdVar2.keys.add("ChooseYourLanguage");
            kvdVar2.keys.add("ChooseYourLanguageOther");
            kvdVar2.keys.add("ChangeLanguageLater");
            final byte b4 = 1;
            ConnectionsManager.getInstance(this.S).sendRequest(kvdVar2, new RequestDelegate(this) { // from class: a86
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    int i2 = 0;
                    switch (b4) {
                        case 0:
                            String str4 = LaunchActivity.I1;
                            final HashMap hashMap = new HashMap();
                            if (tLObject instanceof Vector) {
                                Vector vector = (Vector) tLObject;
                                while (i2 < vector.objects.size()) {
                                    pac pacVar = (pac) vector.objects.get(i2);
                                    hashMap.put(pacVar.key, pacVar.value);
                                    i2++;
                                }
                            }
                            final byte b42 = 1;
                            final LaunchActivity launchActivity = this.b;
                            final hi6[] hi6VarArr2 = hi6VarArr;
                            final String str5 = str;
                            nm.h3(new Runnable() { // from class: o86
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b42;
                                    String str62 = str5;
                                    hi6[] hi6VarArr32 = hi6VarArr2;
                                    HashMap hashMap22 = hashMap;
                                    LaunchActivity launchActivity22 = launchActivity;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(hi6VarArr32[1], hi6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(hi6VarArr32[1], hi6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            String str6 = LaunchActivity.I1;
                            final HashMap hashMap2 = new HashMap();
                            if (tLObject instanceof Vector) {
                                Vector vector2 = (Vector) tLObject;
                                while (i2 < vector2.objects.size()) {
                                    pac pacVar2 = (pac) vector2.objects.get(i2);
                                    hashMap2.put(pacVar2.key, pacVar2.value);
                                    i2++;
                                }
                            }
                            final byte b5 = 0;
                            final LaunchActivity launchActivity2 = this.b;
                            final hi6[] hi6VarArr3 = hi6VarArr;
                            final String str7 = str;
                            nm.h3(new Runnable() { // from class: o86
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    String str62 = str7;
                                    hi6[] hi6VarArr32 = hi6VarArr3;
                                    HashMap hashMap22 = hashMap2;
                                    LaunchActivity launchActivity22 = launchActivity2;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(hi6VarArr32[1], hi6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(hi6VarArr32[1], hi6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            }, 8);
        } catch (Exception e3) {
            e = e3;
            z = true;
        }
    }

    @Override // tm3
    public final boolean K() {
        ArrayList arrayList = this.Y;
        return (arrayList != null && arrayList.size() == 1) || this.V != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006f A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:3:0x0008, B:6:0x0024, B:9:0x005d, B:12:0x0067, B:15:0x006f, B:18:0x0081, B:21:0x008a, B:25:0x00be, B:28:0x0088, B:31:0x00e0), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(hi6 hi6Var, hi6 hi6Var2, String str) {
        boolean z;
        boolean z2;
        int i;
        hi6 hi6Var3;
        hi6 hi6Var4;
        int i2;
        boolean z3 = true;
        try {
            this.K0 = false;
            hi6 hi6Var5 = hi6Var;
            if (!hi6Var5.j) {
                try {
                    if (!ki6.D0().B.h()) {
                        z2 = false;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = U(2131752031, "ChooseYourLanguage", this.L0);
                        zeVar.W = U(2131752031, "ChooseYourLanguage", this.M0);
                        LinearLayout linearLayout = new LinearLayout(this);
                        linearLayout.setOrientation(1);
                        z56[] z56VarArr = new z56[2];
                        String U = U(2131751050, "English", this.L0);
                        if (z2) {
                            hi6Var3 = hi6Var2;
                            hi6Var4 = hi6Var5;
                        } else {
                            hi6Var4 = hi6Var2;
                            hi6Var3 = hi6Var5;
                        }
                        hi6[] hi6VarArr = {hi6Var3, hi6Var4};
                        if (!z2) {
                            hi6Var5 = hi6Var2;
                        }
                        hi6[] hi6VarArr2 = {hi6Var5};
                        i2 = 0;
                        for (i = 2; i2 < i; i = 2) {
                            z56 z56Var = new z56(this);
                            z56VarArr[i2] = z56Var;
                            hi6 hi6Var6 = hi6VarArr[i2];
                            String str2 = hi6Var6 == hi6Var2 ? U : null;
                            z56Var.b.setText(str2 != null ? str2 : hi6Var6.a);
                            z56Var.c.setText(hi6Var6.b);
                            z56Var.e = hi6Var6;
                            z56Var.d = z3;
                            z56VarArr[i2].setTag(Integer.valueOf(i2));
                            z56 z56Var2 = z56VarArr[i2];
                            int i3 = aje.C5;
                            cke.R(z56Var2, aje.d0(aje.v0(null, i3, false), 2, -1), null, cke.M(i3), null);
                            z56VarArr[i2].a.a(i2 == 0, false);
                            linearLayout.addView(z56VarArr[i2], nqh.o(-1, 50));
                            z56VarArr[i2].setOnClickListener(new vy5(hi6VarArr2, z56VarArr, (byte) 5));
                            i2++;
                            z3 = true;
                        }
                        z56 z56Var3 = new z56(this);
                        String U2 = U(2131752030, "ChooseYourLanguageOther", this.L0);
                        String U3 = U(2131752030, "ChooseYourLanguageOther", this.M0);
                        z56Var3.b.setText(U2);
                        z56Var3.c.setText(U3);
                        z56Var3.a.a(false, false);
                        z56Var3.e = null;
                        z56Var3.d = false;
                        int i4 = aje.C5;
                        wu9 d0 = aje.d0(aje.v0(null, i4, false), 2, -1);
                        yje M = cke.M(i4);
                        z56Var3.setBackground(d0);
                        cke.j(z56Var3, d0, null, M, null);
                        z56Var3.setOnClickListener(new s35(this, (byte) 22));
                        linearLayout.addView(z56Var3, nqh.o(-1, 50));
                        alertDialog$Builder.n(linearLayout);
                        alertDialog$Builder.g(ki6.M0(2131747396, null), new ix3(this, hi6VarArr2, (byte) 17));
                        this.J0 = G0(alertDialog$Builder);
                        gj7.g1().edit().putString("language_showed2", str).commit();
                    }
                } catch (Exception e) {
                    e = e;
                    z = true;
                    tg4.g(e, z);
                    return;
                }
            }
            z2 = true;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            ze zeVar2 = alertDialog$Builder2.a;
            zeVar2.V = U(2131752031, "ChooseYourLanguage", this.L0);
            zeVar2.W = U(2131752031, "ChooseYourLanguage", this.M0);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(1);
            z56[] z56VarArr2 = new z56[2];
            String U4 = U(2131751050, "English", this.L0);
            if (z2) {
            }
            hi6[] hi6VarArr3 = {hi6Var3, hi6Var4};
            if (!z2) {
            }
            hi6[] hi6VarArr22 = {hi6Var5};
            i2 = 0;
            while (i2 < i) {
            }
            z56 z56Var32 = new z56(this);
            String U22 = U(2131752030, "ChooseYourLanguageOther", this.L0);
            String U32 = U(2131752030, "ChooseYourLanguageOther", this.M0);
            z56Var32.b.setText(U22);
            z56Var32.c.setText(U32);
            z56Var32.a.a(false, false);
            z56Var32.e = null;
            z56Var32.d = false;
            int i42 = aje.C5;
            wu9 d02 = aje.d0(aje.v0(null, i42, false), 2, -1);
            yje M2 = cke.M(i42);
            z56Var32.setBackground(d02);
            cke.j(z56Var32, d02, null, M2, null);
            z56Var32.setOnClickListener(new s35(this, (byte) 22));
            linearLayout2.addView(z56Var32, nqh.o(-1, 50));
            alertDialog$Builder2.n(linearLayout2);
            alertDialog$Builder2.g(ki6.M0(2131747396, null), new ix3(this, hi6VarArr22, (byte) 17));
            this.J0 = G0(alertDialog$Builder2);
            gj7.g1().edit().putString("language_showed2", str).commit();
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    public final void L0(boolean z, boolean z2, int i, int i2, ed3 ed3Var) {
        if (this.B0 == null || isFinishing()) {
            return;
        }
        if (this.C0 == null) {
            this.C0 = new c88(this);
        }
        fna.v = true;
        int i3 = 0;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(false, true);
        } else if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        xjb.w();
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null && xa7Var.t4()) {
            MediaController.x().l(true, true, false, false);
        }
        this.C0.show();
        b88 b88Var = this.C0.b;
        ArrayList arrayList = this.D0;
        arrayList.isEmpty();
        b88Var.m(z2, i, i2, new j66(this, ed3Var, (byte) 5));
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            a88 a88Var = (a88) arrayList.get(i4);
            if (z) {
                arrayList.size();
            }
            a88Var.m(z2, i, i2, null);
        }
        fna.A = true;
        gf gfVar = new gf(this, (byte) 4);
        this.C0.b.setDelegate(gfVar);
        int size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((a88) obj).setDelegate(gfVar);
        }
        try {
            xx7.n(b6f.w0).Y();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Type inference failed for: r13v3, types: [ki6] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList M(String str, String str2) {
        String str3;
        String lowerCase;
        qzc b2;
        gj7 w1 = gj7.w1(this.S);
        hx2 r = hx2.r(this.S);
        ArrayList arrayList = new ArrayList(r.i0);
        ArrayList arrayList2 = new ArrayList();
        String str4 = null;
        boolean z = false;
        if (str2 != null) {
            String i = sf8.i(str2, false);
            rxb rxbVar = (rxb) r.o0.get(i);
            if (rxbVar == null) {
                rxbVar = (rxb) r.p0.get(i.substring(Math.max(0, i.length() - 7)));
            }
            if (rxbVar != null) {
                qzc b22 = w1.b2(Long.valueOf(rxbVar.user_id));
                if (b22 == null || b22.self) {
                    str3 = null;
                    if (arrayList2.isEmpty() && str3 != null) {
                        lowerCase = str3.trim().toLowerCase();
                        if (!TextUtils.isEmpty(lowerCase)) {
                            ?? r7 = 1;
                            String S0 = ki6.D0().S0(lowerCase, true, false);
                            if (lowerCase.equals(S0) || S0.length() == 0) {
                                S0 = null;
                            }
                            String[] strArr = {lowerCase, S0};
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                rxb rxbVar2 = (rxb) arrayList.get(i2);
                                if (rxbVar2 != null && (b2 = w1.b2(Long.valueOf(rxbVar2.user_id))) != null && !b2.self) {
                                    char c = 3;
                                    String[] strArr2 = new String[3];
                                    strArr2[z ? 1 : 0] = hx2.m(z ? 1 : 0, b2.first_name, b2.last_name).toLowerCase();
                                    String S02 = ki6.D0().S0(strArr2[z ? 1 : 0], r7, z);
                                    strArr2[r7] = S02;
                                    if (strArr2[z ? 1 : 0].equals(S02)) {
                                        strArr2[r7] = str4;
                                    }
                                    if (n6f.B(b2)) {
                                        strArr2[2] = ki6.M0(2131745828, str4).toLowerCase();
                                    } else if (b2.self) {
                                        strArr2[2] = ki6.M0(2131745463, str4).toLowerCase();
                                    }
                                    int i3 = z ? 1 : 0;
                                    int i4 = i3;
                                    boolean z2 = z;
                                    while (true) {
                                        if (i3 < 2) {
                                            String str5 = strArr[i3];
                                            if (str5 != null) {
                                                for (?? r6 = z2; r6 < c; r6++) {
                                                    String str6 = strArr2[r6];
                                                    if (str6 != null && (str6.startsWith(str5) || str6.contains(" ".concat(str5)))) {
                                                        i4 = 1;
                                                        break;
                                                    }
                                                    c = 3;
                                                }
                                                String p = n6f.p(b2);
                                                if (i4 == 0 && p != null && p.startsWith(str5)) {
                                                    i4 = 1;
                                                }
                                                if (i4 != 0) {
                                                    arrayList2.add(rxbVar2);
                                                    break;
                                                }
                                            }
                                            i3++;
                                            z2 = false;
                                            c = 3;
                                        }
                                    }
                                }
                                i2++;
                                str4 = null;
                                z = false;
                                r7 = 1;
                            }
                        }
                    }
                    return arrayList2;
                }
                arrayList2.add(rxbVar);
            }
        }
        str3 = str;
        if (arrayList2.isEmpty()) {
            lowerCase = str3.trim().toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
            }
        }
        return arrayList2;
    }

    public final void M0() {
        Dialog showDialog;
        Dialog dialog = this.p1;
        if ((dialog == null || !dialog.isShowing()) && !fna.A) {
            int i = this.S;
            eta n = eta.n(i);
            org.telegram.ui.ActionBar.e T = T();
            if (T == null || T.getParentActivity() == null || (T instanceof ysa)) {
                return;
            }
            qzc f = b6f.h(i).f();
            String l = (f == null || TextUtils.isEmpty(f.phone)) ? "" : emb.l(new StringBuilder("+"), f.phone, sf8.g());
            byte b = 1;
            if (n.p() && !this.r1) {
                this.r1 = true;
                this.p1 = ysa.k0(T);
                return;
            }
            int B = n.B();
            if (B == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(T.getParentActivity());
                alertDialog$Builder.a.V = ki6.M0(2131744865, null);
                alertDialog$Builder.a.X = nm.X2(ki6.a0(null, null, 2131744866, l));
                alertDialog$Builder.j(ki6.M0(2131744867, null), new d86(this, i, b));
                alertDialog$Builder.g(ki6.M0(2131744872, null), null);
                showDialog = T.showDialog(alertDialog$Builder.a);
                this.p1 = showDialog;
            } else {
                if (B != 1) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(T.getParentActivity());
                alertDialog$Builder2.a.V = ki6.M0(2131744856, null);
                alertDialog$Builder2.a.X = ki6.M0(2131744857, null);
                alertDialog$Builder2.j(ki6.M0(2131744852, null), new h6(T, (byte) 4));
                alertDialog$Builder2.g(ki6.M0(2131744872, null), null);
                showDialog = T.showDialog(alertDialog$Builder2.a);
                this.p1 = showDialog;
            }
            if (showDialog != null) {
                n.M = false;
                n.z().edit().putInt("simb_prompted", n.getConnectionsManager().getCurrentTime()).apply();
                Utilities.d.b(new zsa(n, (byte) 12));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(int i, o9d o9dVar) {
        Object[] objArr = 0;
        if (this.E0 == null) {
            final nfe nfeVar = new nfe(this);
            cke.h(aje.X5, null, nfeVar);
            LinearLayout linearLayout = new LinearLayout(this);
            final byte b = 1;
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(R.drawable.logo_middle);
            linearLayout.addView(imageView, nqh.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i2 = aje.A6;
            rh4.w(textView, i2, null, 1, 17.0f);
            textView.setText(ki6.M0(2131746348, null));
            linearLayout.addView(textView, nqh.t(-2, -2, 3, 0, 20, 0, 0));
            kd6 kd6Var = new kd6(this, null);
            nfeVar.a = kd6Var;
            cke.X(kd6Var, i2, null);
            cke.G(kd6Var, aje.D6, null);
            kd6Var.setTextSize(1, 15.0f);
            kd6Var.setOnLinkPressListener(new tt8(nfeVar, b));
            kd6Var.setGravity(51);
            kd6Var.setLineSpacing(nm.M(2.0f), 1.0f);
            linearLayout.addView(kd6Var, nqh.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            nfeVar.d = scrollView;
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            nfeVar.addView(scrollView, nqh.c(-1.0f, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            nfeVar.addView(linearLayout2, nqh.e(-1, -2, 80));
            v61 v61Var = new v61(null, this, true);
            v61Var.e();
            v61Var.setRoundRadius(24);
            v61Var.i(ki6.M0(2131751527, null), false, true);
            linearLayout2.addView(v61Var, nqh.m(1.0f, 0, 48, 0, 8, 0));
            final Object[] objArr2 = objArr == true ? 1 : 0;
            v61Var.setOnClickListener(new View.OnClickListener() { // from class: kfe
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr2;
                    nfe nfeVar2 = nfeVar;
                    byte b3 = 0;
                    switch (b2) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = ki6.M0(2131743647, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            alertDialog$Builder.j(ki6.M0(2131751525, null), new lfe(nfeVar2, b3));
                            alertDialog$Builder.g(ki6.M0(2131753710, null), null);
                            zeVar.X = ki6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            break;
                        default:
                            if (nfeVar2.c.min_age_confirm == 0) {
                                nfeVar2.a();
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = ki6.M0(2131743427, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                alertDialog$Builder2.j(ki6.M0(2131754259, null), new lfe(nfeVar2, (byte) 1));
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                zeVar2.X = ki6.a0("TosAgeText", null, 2131743428, ki6.G(nfeVar2.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                break;
                            }
                    }
                }
            });
            v61 v61Var2 = new v61(null, this, true);
            v61Var2.setRoundRadius(24);
            v61Var2.i(ki6.M0(2131754712, null), false, true);
            linearLayout2.addView(v61Var2, nqh.m(1.0f, 0, 48, 8, 0, 0));
            v61Var2.setOnClickListener(new View.OnClickListener() { // from class: kfe
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    nfe nfeVar2 = nfeVar;
                    byte b3 = 0;
                    switch (b2) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = ki6.M0(2131743647, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            alertDialog$Builder.j(ki6.M0(2131751525, null), new lfe(nfeVar2, b3));
                            alertDialog$Builder.g(ki6.M0(2131753710, null), null);
                            zeVar.X = ki6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            break;
                        default:
                            if (nfeVar2.c.min_age_confirm == 0) {
                                nfeVar2.a();
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = ki6.M0(2131743427, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                alertDialog$Builder2.j(ki6.M0(2131754259, null), new lfe(nfeVar2, (byte) 1));
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                zeVar2.X = ki6.a0("TosAgeText", null, 2131743428, ki6.G(nfeVar2.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                break;
                            }
                    }
                }
            });
            View view = new View(this);
            cke.h(aje.X6, null, view);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.gravity = 80;
            nfeVar.addView(view, layoutParams);
            yu yuVar = new yu((Object) nfeVar, (Object) linearLayout2, (Object) layoutParams, (Object) view, (byte) 26);
            WeakHashMap weakHashMap = fef.a;
            xdf.i(nfeVar, yuVar);
            this.E0 = nfeVar;
            nfeVar.setAlpha(0.0f);
            this.B0.addView(this.E0, nqh.c(-1.0f, -1));
            this.E0.setDelegate(new ae3((Object) this, (byte) 17));
        }
        o9d o9dVar2 = b6f.h(i).d0;
        if (o9dVar2 != o9dVar && (o9dVar2 == null || !o9dVar2.id.data.equals(o9dVar.id.data))) {
            b6f.h(i).d0 = o9dVar;
            b6f.h(i).u(false);
        }
        nfe nfeVar2 = this.E0;
        if (nfeVar2.getVisibility() != 0) {
            nfeVar2.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(o9dVar.text);
        xa7.b(spannableStringBuilder, o9dVar.entities, false, false, false, false, 0);
        int M = nm.M(10.0f);
        int M2 = nm.M(4.0f);
        int length = spannableStringBuilder.length() - 2;
        for (int i3 = 0; i3 < length; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n') {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i4) == '-') {
                    int i5 = i3 + 2;
                    if (spannableStringBuilder.charAt(i5) == ' ') {
                        a31 a31Var = new a31(M, M2);
                        spannableStringBuilder.replace(i4, i3 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(a31Var, i4, i5, 33);
                    }
                }
            }
        }
        nfeVar2.a.setText(spannableStringBuilder);
        nfeVar2.c = o9dVar;
        nfeVar2.e = i;
        this.E0.animate().alpha(1.0f).setDuration(150L).setInterpolator(nm.F).setListener(null).start();
    }

    public final jr5 O() {
        ActionBarLayout actionBarLayout = this.s0;
        ArrayList arrayList = this.T;
        return !arrayList.isEmpty() ? (jr5) h50.g(1, arrayList) : actionBarLayout;
    }

    public final void O0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || this.h0.isEmpty() || sharedInstance.groupCall == null) {
            return;
        }
        tub chat = sharedInstance.getChat();
        org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
        if (eVar instanceof dq6) {
            eVar = ((dq6) eVar).k0();
        }
        UndoView undoView = null;
        if (eVar instanceof yv1) {
            yv1 yv1Var = (yv1) eVar;
            if (chat != null && yv1Var.a() == (-chat.id)) {
                chat = null;
            }
            yv1Var.o6();
            undoView = yv1Var.R3;
        } else if (eVar instanceof zm3) {
            undoView = ((zm3) eVar).D3();
        } else if (eVar instanceof ProfileActivity) {
            undoView = ((ProfileActivity) eVar).P;
        }
        if (undoView != null) {
            undoView.m(0L, chat, i);
        }
        if (i != 38 || VoIPService.getSharedInstance() == null) {
            return;
        }
        VoIPService.getSharedInstance().playAllowTalkSound();
    }

    public final oz0 P() {
        ActionBarLayout actionBarLayout = this.u0;
        if (actionBarLayout != null && actionBarLayout.getBottomSheetTabs() != null) {
            return this.u0.getBottomSheetTabs();
        }
        ActionBarLayout actionBarLayout2 = this.s0;
        if (actionBarLayout2 == null || actionBarLayout2.getBottomSheetTabs() == null) {
            return null;
        }
        return this.s0.getBottomSheetTabs();
    }

    public final void P0(int i) {
        Q0(i, new ua5((byte) 22));
    }

    public final org.telegram.ui.ActionBar.e Q() {
        return po6.N1(this.S, false).getInt("currentViewNum", 0) != 0 ? new po6() : new az5();
    }

    public final void Q0(int i, f05 f05Var) {
        if (i == b6f.w0 || !b6f.q(i)) {
            return;
        }
        this.o1 = true;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        b6f.w0 = i;
        b6f.h(0).u(false);
        B();
        yv7.e().k(yv7.l4, Integer.valueOf(i));
        if (nm.S1()) {
            this.t0.Z();
            this.u0.Z();
            if (!this.Q0) {
                if (this.u0.getFragmentStack().isEmpty()) {
                    this.x0.setVisibility(0);
                }
                this.u0.getView().setVisibility(8);
            }
            this.t0.getView().setVisibility(8);
        }
        this.s0.Z();
        this.s0.b(-3, (dq6) f05Var.k(null));
        this.s0.W(true, true);
        if (nm.S1()) {
            this.t0.W(true, true);
            this.u0.W(true, true);
        }
        if (!org.telegram.messenger.a.x) {
            ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        }
        if (b6f.h(i).d0 != null) {
            N0(i, b6f.h(i).d0);
        }
        R0();
        this.o1 = false;
        G();
        M0();
    }

    public final void R0() {
        int i;
        String str;
        if (this.s0 != null) {
            int connectionState = ConnectionsManager.getInstance(this.S).getConnectionState();
            this.g0 = connectionState;
            if (connectionState == 2) {
                str = "WaitingForNetwork";
                i = 2131742657;
            } else if (connectionState == 5) {
                str = "Updating";
                i = 2131743259;
            } else if (connectionState == 4) {
                str = "ConnectingToProxyWithDots";
                i = 2131751728;
            } else if (connectionState == 1) {
                str = "Connecting";
                i = 2131751732;
            } else {
                i = 0;
                str = null;
            }
            q66 q66Var = (connectionState == 1 || connectionState == 4) ? new q66(this, (byte) 8) : null;
            ActionBarLayout actionBarLayout = this.s0;
            actionBarLayout.Q0 = str;
            actionBarLayout.R0 = i;
            actionBarLayout.S0 = q66Var;
            for (int i2 = 0; i2 < actionBarLayout.Y0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.Y0.get(i2)).setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, q66Var);
            }
        }
    }

    public final int S() {
        return this.h0.size();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final boolean W(android.content.Intent r130, boolean r131, boolean r132, boolean r133, d21 r134, boolean r135, boolean r136) {
        /*
            Method dump skipped, instructions count: 17152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.W(android.content.Intent, boolean, boolean, boolean, d21, boolean, boolean):boolean");
    }

    public final void X() {
        ActionMode actionMode = this.o0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void Y(int i, qzc qzcVar, String str, d21 d21Var) {
        gj7 w1 = gj7.w1(i);
        mtd mtdVar = new mtd();
        mtdVar.user_id = w1.u1(qzcVar);
        mtdVar.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(mtdVar, new lc((byte) 0), new yb5(this, d21Var, w1, i, qzcVar));
    }

    @Override // fr5
    public final void a(float f) {
        if (l.F() && l.u().Z) {
            l u = l.u();
            u.Q();
            l.e0(u);
            if (u.j0 != null) {
                u.y0[0].b.n1();
                u.y0[1].b.n1();
                u.j0.invalidate();
                u.u0.invalidate();
                if (f == 1.0f) {
                    u.y0[0].c.f();
                    u.y0[1].c.f();
                }
            }
        }
        if (PhotoViewer.D0()) {
            PhotoViewer.s0().H2();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0090 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0() {
        long j;
        long j2;
        long j3;
        Boolean bool = nm.L;
        if (bool != null) {
            nm.L = null;
            if (bool.booleanValue() != nm.S1()) {
                boolean booleanValue = bool.booleanValue();
                ArrayList arrayList = this.i0;
                ArrayList arrayList2 = this.j0;
                ArrayList arrayList3 = this.h0;
                if (booleanValue) {
                    arrayList3.addAll(arrayList2);
                    arrayList3.addAll(arrayList);
                    arrayList2.clear();
                    arrayList.clear();
                    j2 = 0;
                    j = 0;
                } else {
                    ArrayList arrayList4 = new ArrayList(arrayList3);
                    arrayList3.clear();
                    arrayList2.clear();
                    arrayList.clear();
                    int size = arrayList4.size();
                    long j4 = 0;
                    j = 0;
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj;
                        if (!(eVar instanceof dq6)) {
                            if (eVar instanceof zm3) {
                                zm3 zm3Var = (zm3) eVar;
                                if (zm3Var.R3() && !zm3Var.N3()) {
                                    j3 = 0;
                                    if (zm3Var.d3 != 0) {
                                        if (!(eVar instanceof yv1)) {
                                            yv1 yv1Var = (yv1) eVar;
                                            if (!yv1Var.f8()) {
                                                arrayList2.add(eVar);
                                                if (j4 == j3) {
                                                    j4 = yv1Var.a();
                                                    j = yv1Var.b();
                                                }
                                            }
                                        }
                                        arrayList.add(eVar);
                                    }
                                }
                            }
                            j3 = 0;
                            if (!(eVar instanceof yv1)) {
                            }
                            arrayList.add(eVar);
                        }
                        arrayList3.add(eVar);
                    }
                    j2 = j4;
                }
                F0();
                this.s0.W(true, true);
                if (nm.S1()) {
                    this.u0.W(true, true);
                    this.t0.W(true, true);
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        Object obj3 = (org.telegram.ui.ActionBar.e) obj2;
                        if (obj3 instanceof dq6) {
                            obj3 = ((dq6) obj3).Q;
                        }
                        if (obj3 instanceof zm3) {
                            zm3 zm3Var2 = (zm3) obj3;
                            if (zm3Var2.R3()) {
                                wl7 wl7Var = zm3Var2.u2;
                                wl7Var.a = j2;
                                wl7Var.b = j;
                                ym3[] ym3VarArr = zm3Var2.i0;
                                if (ym3VarArr != null) {
                                    for (ym3 ym3Var : ym3VarArr) {
                                        if (ym3Var.a() && nm.S1()) {
                                            ym3Var.d.s = wl7Var.a;
                                        }
                                    }
                                    int i3 = gj7.A5;
                                    zm3Var2.O5(512, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // fr5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (nm.S1() && actionBarLayout == this.t0) {
            this.u0.W(z, z);
            this.s0.W(z, z);
        }
    }

    public final void c0() {
        jr5[] jr5VarArr = {this.s0, this.t0, this.u0};
        for (int i = 0; i < 3; i++) {
            jr5 jr5Var = jr5VarArr[i];
            if (jr5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) jr5Var).C();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:267:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0643  */
    /* JADX WARN: Type inference failed for: r4v105 */
    /* JADX WARN: Type inference failed for: r4v106 */
    /* JADX WARN: Type inference failed for: r4v50, types: [boolean] */
    @Override // uv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String[] strArr;
        char c;
        org.telegram.ui.ActionBar.e eVar;
        kz9 kz9Var;
        mg5 mg5Var;
        char c2;
        char c3;
        ?? r4;
        ActionBarLayout actionBarLayout;
        Runnable runnable;
        char c4;
        boolean z;
        boolean z2;
        char c5;
        boolean z3;
        Bitmap bitmap;
        byte b = 4;
        byte b2 = 0;
        r8 = false;
        r8 = false;
        boolean z4 = false;
        if (i == yv7.J2) {
            while (true) {
                if (b2 >= 4) {
                    b2 = -1;
                    break;
                } else if (b6f.h(b2 == true ? 1 : 0).o()) {
                    break;
                } else {
                    b2 = (b2 == true ? 1 : 0) + 1;
                }
            }
            nfe nfeVar = this.E0;
            if (nfeVar != null) {
                nfeVar.setVisibility(8);
            }
            if (b2 != -1) {
                P0(b2);
                return;
            }
            gm9.h0(true);
            J();
            this.s0.Y();
            if (nm.S1()) {
                this.t0.Y();
                this.u0.Y();
            }
            az5 az5Var = new az5();
            az5Var.R = true;
            u0(az5Var);
            return;
        }
        if (i == yv7.h3 || i == yv7.i3) {
            G();
            return;
        }
        if (i == yv7.j3) {
            M0();
            return;
        }
        if (i == yv7.t3) {
            Long l = (Long) objArr[0];
            l.getClass();
            x0(l, null, null, objArr.length > 1 ? (od2) objArr[1] : null);
            return;
        }
        if (i == yv7.t4) {
            if (objArr[0] != this) {
                f0();
                finish();
                return;
            }
            return;
        }
        if (i == yv7.V1) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.g0 != connectionState) {
                if (y21.a) {
                    tg4.b("switch to state " + connectionState);
                }
                this.g0 = connectionState;
                R0();
                return;
            }
            return;
        }
        if (i == yv7.l0 || i == yv7.f5) {
            return;
        }
        byte b3 = 3;
        byte b4 = 2;
        if (i == yv7.O0) {
            Integer num = (Integer) objArr[0];
            if (num.intValue() != 6) {
                if (num.intValue() != 3 || this.H0 == null) {
                    if (num.intValue() == 4) {
                        N0(i2, (o9d) objArr[1]);
                        return;
                    }
                    org.telegram.ui.ActionBar.e eVar2 = !this.h0.isEmpty() ? (org.telegram.ui.ActionBar.e) h50.g(1, this.h0) : null;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    alertDialog$Builder.a.V = ki6.M0(R.string.AppName, null);
                    if (eVar2 != null) {
                        HashMap hashMap = new HashMap();
                        int i4 = aje.F5;
                        hashMap.put("info1", Integer.valueOf(eVar2.getThemedColor(i4)));
                        hashMap.put("info2", Integer.valueOf(eVar2.getThemedColor(i4)));
                        alertDialog$Builder.l(R.raw.not_available, 52, eVar2.getThemedColor(i4), hashMap);
                        alertDialog$Builder.m(i4, eVar2.getResourceProvider());
                        alertDialog$Builder.a.a0 = true;
                    }
                    if (num.intValue() != 2 && num.intValue() != 3) {
                        alertDialog$Builder.g(ki6.M0(2131747965, null), new d86(this, i2, b2));
                    }
                    if (num.intValue() == 5) {
                        alertDialog$Builder.a.X = ki6.M0(2131747694, null);
                        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                    } else if (num.intValue() == 0) {
                        alertDialog$Builder.a.X = ki6.M0(2131747696, null);
                        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                    } else if (num.intValue() == 1) {
                        alertDialog$Builder.f(ki6.M0(2131747695, null));
                        alertDialog$Builder.j(ki6.L0(2131747396), null);
                    } else if (num.intValue() == 2) {
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf((String) objArr[1]);
                        String str = (String) objArr[2];
                        if (str.startsWith("PREMIUM_GIFT_SELF_REQUIRED_")) {
                            String str2 = (String) objArr[1];
                            int indexOf = str2.indexOf(42);
                            int i5 = indexOf + 1;
                            int indexOf2 = str2.indexOf(42, i5);
                            if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
                                valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) str2.substring(i5, indexOf2));
                                valueOf.setSpan(new r41(this, (byte) 7), indexOf, indexOf2 - 1, 33);
                            }
                        }
                        alertDialog$Builder.f(valueOf);
                        if (str.startsWith("AUTH_KEY_DROP_")) {
                            alertDialog$Builder.j(ki6.L0(2131752532), null);
                            alertDialog$Builder.g(ki6.L0(2131748382), new gf(this, b3));
                        } else if (str.startsWith("PREMIUM_")) {
                            alertDialog$Builder.k(ki6.L0(2131743680));
                            alertDialog$Builder.j(ki6.L0(2131747396), null);
                        } else {
                            alertDialog$Builder.j(ki6.L0(2131747396), null);
                        }
                    } else if (num.intValue() == 3) {
                        alertDialog$Builder.k(ki6.L0(2131746175));
                        alertDialog$Builder.f(ki6.L0(2131743227));
                        alertDialog$Builder.j(ki6.L0(2131747396), null);
                        this.H0 = G0(alertDialog$Builder);
                        return;
                    }
                    alertDialog$Builder.o();
                    return;
                }
                return;
            }
            return;
        }
        if (i == yv7.T0) {
            HashMap hashMap2 = (HashMap) objArr[0];
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            alertDialog$Builder2.k(ki6.L0(R.string.AppName));
            alertDialog$Builder2.j(ki6.L0(2131747396), null);
            alertDialog$Builder2.g(ki6.L0(2131744977), new tg((Object) this, (Object) hashMap2, i2, (byte) 7));
            alertDialog$Builder2.f(ki6.L0(2131744978));
            if (this.h0.isEmpty()) {
                return;
            }
            ((org.telegram.ui.ActionBar.e) h50.g(1, this.h0)).showDialog(alertDialog$Builder2.a);
            return;
        }
        if (i == yv7.I4) {
            pa1 pa1Var = this.x0;
            if (pa1Var != null) {
                pa1Var.O(aje.q0());
                return;
            }
            return;
        }
        if (i == yv7.p0) {
            this.h1.k();
            return;
        }
        if (i == yv7.G4) {
            boolean z5 = this.h0.size() > 1 && (h50.g(1, this.h0) instanceof ProfileActivity);
            z0((!z5 || ((ProfileActivity) h50.g(1, this.h0)).N2()) ? z5 : false);
            return;
        }
        if (i == yv7.H4) {
            J0();
            return;
        }
        if (i == yv7.e1) {
            if (this.h0.isEmpty()) {
                return;
            }
            LaunchActivity launchActivity = N1;
            if (launchActivity == null || launchActivity.P() == null || N1.P().l((k2d) objArr[0]) == null) {
                ((org.telegram.ui.ActionBar.e) h50.g(1, this.h0)).createArticleViewer(false).L(null, (k2d) objArr[0], (String) objArr[1], null);
                return;
            }
            return;
        }
        if (i == yv7.P) {
            ActionBarLayout actionBarLayout2 = this.s0;
            if (actionBarLayout2 == null || actionBarLayout2.getFragmentStack().isEmpty()) {
                return;
            }
            ((Integer) objArr[0]).getClass();
            HashMap hashMap3 = (HashMap) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[3]).booleanValue();
            org.telegram.ui.ActionBar.e eVar3 = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(this);
            int i6 = aje.F5;
            alertDialog$Builder3.l(R.raw.permission_request_contacts, 72, aje.t0(i6), null);
            alertDialog$Builder3.m(i6, null);
            alertDialog$Builder3.k(ki6.L0(2131743267));
            alertDialog$Builder3.f(ki6.L0(2131743268));
            alertDialog$Builder3.j(ki6.L0(2131747396), new e86(i2, hashMap3, booleanValue, booleanValue2, (byte) 0));
            alertDialog$Builder3.g(ki6.L0(2131752532), new e86(i2, hashMap3, booleanValue, booleanValue2, (byte) 1));
            alertDialog$Builder3.a.A0 = new e86(i2, hashMap3, booleanValue, booleanValue2, (byte) 2);
            ze zeVar = alertDialog$Builder3.a;
            eVar3.showDialog(zeVar);
            zeVar.setCanceledOnTouchOutside(false);
            return;
        }
        if (i == yv7.w4) {
            cke.b0(null, true);
            c0();
            if (!((Boolean) objArr[0]).booleanValue()) {
                try {
                    setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, aje.t0(aje.m8) | (-16777216)));
                } catch (Exception unused) {
                }
            }
            boolean booleanValue3 = objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : true;
            boolean z6 = objArr.length > 2 && ((Boolean) objArr[2]).booleanValue();
            if (booleanValue3 && !this.Z0 && !this.s0.z()) {
                z4 = true;
            }
            H(z6, true, z4);
            return;
        }
        if (i != yv7.C4) {
            if (i == yv7.P0) {
                try {
                    ((Status) objArr[0]).d(this, yv7.V1);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            }
            if (i == yv7.a2) {
                String str3 = (String) objArr[0];
                String str4 = this.S0;
                if (str4 == null) {
                    String str5 = this.T0;
                    if (str5 == null || !str5.equals(str3)) {
                        return;
                    }
                    this.T0 = null;
                    File file = (File) objArr[1];
                    if (!this.X0) {
                        Utilities.e.b(new oz5((Object) this, (Object) this.V0, (Object) file, (byte) 11));
                        return;
                    } else {
                        s0(this.W0, this.U0, this.V0);
                        j0();
                        return;
                    }
                }
                if (str4.equals(str3)) {
                    this.S0 = null;
                    File file2 = new File(org.telegram.messenger.a.h(), ss6.r(new StringBuilder("remote"), this.W0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = this.W0;
                    zie j0 = aje.j0(file2, tL_theme.title, tL_theme);
                    if (j0 != null) {
                        if (j0.c != null && !new File(j0.c).exists()) {
                            gld gldVar = new gld();
                            l9c l9cVar = new l9c();
                            l9cVar.slug = j0.e;
                            gldVar.wallpaper = l9cVar;
                            ConnectionsManager.getInstance(j0.I).sendRequest(gldVar, new i04(this, j0, (byte) 15));
                            return;
                        }
                        TLRPC.TL_theme tL_theme2 = this.W0;
                        zie r = aje.r(file2, tL_theme2.title, tL_theme2, true);
                        if (r != null) {
                            u0(new ple(r, true, 0, false, false));
                        }
                    }
                    j0();
                    return;
                }
                return;
            }
            if (i == yv7.b2) {
                String str6 = (String) objArr[0];
                if (str6.equals(this.S0) || str6.equals(this.T0)) {
                    j0();
                    return;
                }
                return;
            }
            if (i == yv7.T4) {
                if (org.telegram.messenger.a.x) {
                    return;
                }
                if (org.telegram.messenger.a.w) {
                    i0();
                    return;
                } else {
                    h0();
                    return;
                }
            }
            if (i == yv7.A4) {
                H(objArr.length > 0 && ((Boolean) objArr[0]).booleanValue(), true, !this.Z0);
                return;
            }
            if (i == yv7.x1) {
                if (objArr.length <= 1 || this.h0.isEmpty()) {
                    return;
                }
                qk.c0(this.S, (TLRPC.TL_error) objArr[2], (org.telegram.ui.ActionBar.e) h50.g(1, this.h0), (TLObject) objArr[1], new Object[0]);
                return;
            }
            if (i == yv7.t5) {
                qk.c0(this.S, (TLRPC.TL_error) objArr[1], (org.telegram.ui.ActionBar.e) h50.g(1, this.h0), (TLObject) objArr[0], new Object[0]);
                return;
            }
            if (i == yv7.z1) {
                sy6.e0(i2).j2(this, (TLObject) objArr[0], 2, !this.h0.isEmpty() ? (org.telegram.ui.ActionBar.e) h50.g(1, this.h0) : null, false, true);
                return;
            }
            if (i == yv7.Y4) {
                if (this.h0.isEmpty()) {
                    return;
                }
                int intValue = ((Integer) objArr[0]).intValue();
                FrameLayout frameLayout = (!mg5.s5 || (mg5Var = mg5.r5) == null) ? null : mg5Var.c;
                if (mg5.s5 && (kz9Var = kz9.T0) != null) {
                    frameLayout = kz9Var.f;
                }
                FrameLayout frameLayout2 = frameLayout;
                if (frameLayout2 == null) {
                    c = 1;
                    eVar = (org.telegram.ui.ActionBar.e) h50.g(1, this.h0);
                } else {
                    c = 1;
                    eVar = null;
                }
                switch (intValue) {
                    case 0:
                        TLRPC.Document document = (TLRPC.Document) objArr[c];
                        int intValue2 = ((Integer) objArr[2]).intValue();
                        nbb nbbVar = new nbb(this, null, 1, intValue2, document, null);
                        int i7 = (intValue2 == 6 || intValue2 == 7) ? 3500 : 1500;
                        if (eVar == null) {
                            n41.f(frameLayout2, nbbVar, i7).j();
                            break;
                        } else {
                            n41.g(eVar, nbbVar, i7).j();
                            break;
                        }
                        break;
                    case 1:
                        if (eVar == null) {
                            u41.a0(frameLayout2, null).t((String) objArr[1], null).j();
                            break;
                        } else {
                            u41.b0(eVar).t((String) objArr[1], null).j();
                            break;
                        }
                    case 2:
                        (frameLayout2 != null ? u41.a0(frameLayout2, null) : u41.b0(eVar)).t(ki6.L0(((Long) objArr[c]).longValue() > 0 ? 2131742174 : 2131752349), null).j();
                        break;
                    case 3:
                        (frameLayout2 != null ? u41.a0(frameLayout2, null) : u41.b0(eVar)).t(ki6.L0(((Long) objArr[c]).longValue() > 0 ? 2131742155 : 2131752210), null).j();
                        break;
                    case 4:
                        if (eVar == null) {
                            u41.a0(frameLayout2, null).u((String) objArr[1], (String) objArr[2], null).j();
                            break;
                        } else {
                            u41.b0(eVar).u((String) objArr[1], (String) objArr[2], eVar.getResourceProvider()).j();
                            break;
                        }
                    case 5:
                        ts tsVar = new ts(this, (b96) objArr[c]);
                        if (eVar == null) {
                            n41.f(frameLayout2, tsVar, 1500).j();
                            break;
                        } else {
                            n41.g(eVar, tsVar, 1500).j();
                            break;
                        }
                    case 6:
                        if (eVar == null) {
                            u41.a0(frameLayout2, null).T((String) objArr[c]).j();
                            break;
                        } else {
                            u41.b0(eVar).T((String) objArr[c]).j();
                            break;
                        }
                }
                return;
            }
            if (i == yv7.x2) {
                I(false);
                return;
            }
            if (i == yv7.r5) {
                if (this.h0.isEmpty()) {
                    return;
                }
                org.telegram.ui.ActionBar.e eVar4 = (org.telegram.ui.ActionBar.e) h50.g(1, this.h0);
                if (eVar4.getParentActivity() != null) {
                    eVar4.showDialog(new gb6(((Integer) objArr[0]).intValue(), this.S, null, eVar4.getParentActivity(), eVar4));
                    return;
                }
                return;
            }
            if (i == yv7.o5) {
                gj7.w1(this.S).d4.edit().remove("transcribeButtonPressed").apply();
                return;
            }
            if (i == yv7.w5) {
                int intValue3 = ((Integer) objArr[0]).intValue();
                if (intValue3 != 0 || Build.VERSION.SDK_INT < 31) {
                    i3 = 1;
                    strArr = null;
                } else {
                    i3 = 1;
                    strArr = new String[]{"android.permission.BLUETOOTH_CONNECT"};
                }
                if (strArr != null) {
                    int i8 = this.f1 + i3;
                    this.f1 = i8;
                    this.e1.put(i8, intValue3);
                    o9.F(this, strArr, this.f1);
                    return;
                }
                return;
            }
            if (i == yv7.A5) {
                long longValue = ((Long) objArr[0]).longValue();
                if (((Boolean) objArr[1]).booleanValue()) {
                    kt4.q(longValue, this.s0);
                    return;
                }
                return;
            }
            if (i == yv7.V5) {
                if (this.A1 == null) {
                    TLParseException tLParseException = (TLParseException) objArr[0];
                    StringBuilder sb = new StringBuilder();
                    sb.append(tLParseException.getMessage());
                    sb.append("\n\n");
                    sb.append(nm.E0());
                    StringBuilder sb2 = new StringBuilder();
                    StringWriter stringWriter = new StringWriter();
                    tLParseException.printStackTrace(new PrintWriter(stringWriter));
                    sb2.append(nm.E0());
                    sb2.append("\n\n");
                    sb2.append(stringWriter);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(this, null);
                    alertDialog$Builder4.k("TL Error");
                    alertDialog$Builder4.f(sb);
                    alertDialog$Builder4.g(ki6.L0(2131751690), new s15((Object) sb2, (byte) 27));
                    alertDialog$Builder4.j(ki6.L0(2131747396), null);
                    alertDialog$Builder4.i(new a76(this, (byte) 1));
                    ze o = alertDialog$Builder4.o();
                    this.A1 = o;
                    o.setCanceledOnTouchOutside(true);
                    return;
                }
                return;
            }
            if (i != yv7.W5) {
                if (i == yv7.Z5) {
                    wr0 wr0Var = (wr0) objArr[0];
                    org.telegram.ui.ActionBar.e R = R();
                    u41 b0 = R instanceof yv1 ? u41.b0(R) : u41.Y();
                    String r2 = fj3.r(this.S, wr0Var.a);
                    fac facVar = wr0Var.b;
                    nm.i3(new j66(this, facVar instanceof gac ? b0.H(R.raw.contact_check, nm.X2(ki6.Z(2131749016, r2))) : facVar instanceof hac ? b0.H(R.raw.e_hand_2, nm.X2(ki6.Z(2131749015, r2))) : facVar instanceof iac ? b0.Q(R.raw.timer_toast, 24, nm.X2(ki6.Z(2131749014, r2))) : null, b), 400L);
                    return;
                }
                return;
            }
            if (this.B1 == null) {
                Class cls = (Class) objArr[0];
                int intValue4 = ((Integer) objArr[1]).intValue();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(cls.toString());
                sb3.append('\n');
                sb3.append(intValue4);
                sb3.append('\n');
                sb3.append(nm.E0());
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(this, null);
                alertDialog$Builder5.k("Memory Leak Found");
                alertDialog$Builder5.f(sb3);
                alertDialog$Builder5.j(ki6.L0(2131747396), null);
                alertDialog$Builder5.i(new a76(this, b4));
                ze o2 = alertDialog$Builder5.o();
                this.B1 = o2;
                o2.setCanceledOnTouchOutside(true);
                return;
            }
            return;
        }
        if (objArr[2] == null || this.q0.getVisibility() == 0) {
            boolean z7 = true;
            char c6 = 3;
            z = z7;
            c4 = c6;
            if (objArr[2] == null) {
                c2 = 0;
                zm3.I4 = false;
                r4 = z7;
                c3 = c6;
                zie zieVar = (zie) objArr[c2];
                boolean booleanValue4 = ((Boolean) objArr[r4]).booleanValue();
                int intValue5 = ((Integer) objArr[c3]).intValue();
                Runnable runnable2 = objArr.length > 7 ? (Runnable) objArr[7] : null;
                actionBarLayout = this.s0;
                if (actionBarLayout != null) {
                    actionBarLayout.e(new ir5(zieVar, intValue5, booleanValue4, r4), runnable2);
                    if (nm.S1()) {
                        ActionBarLayout actionBarLayout3 = this.t0;
                        if (actionBarLayout3 != null) {
                            runnable = null;
                            actionBarLayout3.e(new ir5(zieVar, intValue5, booleanValue4, r4), null);
                        } else {
                            runnable = null;
                        }
                        ActionBarLayout actionBarLayout4 = this.u0;
                        if (actionBarLayout4 != null) {
                            actionBarLayout4.e(new ir5(zieVar, intValue5, booleanValue4, r4), runnable);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        } else {
            try {
                int[] iArr = (int[]) objArr[2];
                boolean booleanValue5 = ((Boolean) objArr[4]).booleanValue();
                sa9 sa9Var = (sa9) objArr[5];
                if (objArr.length > 8) {
                    ((Boolean) objArr[8]).getClass();
                }
                int measuredWidth = this.B0.getMeasuredWidth();
                int measuredHeight = this.B0.getMeasuredHeight();
                this.I0 = null;
                if (objArr.length > 6) {
                    this.I0 = (View) objArr[6];
                }
                this.Z0 = true;
                Z(this.B0);
                View view = this.I0;
                if (view != null && view.getBackground() != null) {
                    this.I0.getBackground().setAlpha(0);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    bitmap = nm.C0(getWindow());
                    z3 = bitmap != null;
                } else {
                    z3 = false;
                    bitmap = null;
                }
                if (bitmap == null) {
                    bitmap = nm.M3(this.B0);
                }
                if (bitmap != null && sa9Var != null) {
                    vle.a(bitmap, z3 ? null : this.B0, sa9Var);
                }
                View view2 = this.I0;
                if (view2 != null && view2.getBackground() != null) {
                    this.I0.getBackground().setAlpha(yv7.d4);
                }
                this.y0.removeView(this.q0);
                this.q0 = new vle(this);
                pa9 animatedDrawable = sa9Var != null ? sa9Var.getAnimatedDrawable() : null;
                c5 = 3;
                try {
                    this.y0.addView(this.q0, 1, nqh.c(-1.0f, -1));
                    this.r0.setVisibility(8);
                    if (sa9Var != null) {
                        vle vleVar = this.q0;
                        ColorFilter colorFilter = animatedDrawable != null ? animatedDrawable.getColorFilter() : null;
                        vleVar.n = sa9Var;
                        vleVar.r = colorFilter;
                    }
                    this.q0.setImageBitmap(bitmap);
                    this.q0.setVisibility(0);
                    int i9 = measuredWidth - iArr[0];
                    int i10 = measuredHeight - iArr[1];
                    double sqrt = Math.sqrt((i10 * i10) + (i9 * i9));
                    int i11 = iArr[0];
                    int i12 = i11 * i11;
                    int i13 = measuredHeight - iArr[1];
                    int i14 = (i13 * i13) + i12;
                    z2 = true;
                    try {
                        float max = (float) Math.max(sqrt, Math.sqrt(i14));
                        int i15 = measuredWidth - iArr[0];
                        int i16 = iArr[1];
                        double sqrt2 = Math.sqrt((i16 * i16) + (i15 * i15));
                        int i17 = iArr[0];
                        int i18 = iArr[1];
                        float max2 = Math.max(max, (float) Math.max(sqrt2, Math.sqrt((i18 * i18) + (i17 * i17))));
                        this.q0.b(iArr[0], iArr[1], booleanValue5);
                        float f = max2 / 0.6f;
                        vle vleVar2 = this.q0;
                        qy1 qy1Var = vle.x;
                        float f2 = 0.0f;
                        if (!booleanValue5) {
                            f2 = f;
                            f = 0.0f;
                        }
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vleVar2, qy1Var, f2, f);
                        ofFloat.setDuration(450L);
                        ofFloat.setInterpolator(sw3.e);
                        ofFloat.addListener(new i8(this, sa9Var, animatedDrawable, (byte) 10));
                        if (this.I0 != null) {
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat2.addUpdateListener(new f86(this, b2));
                            ofFloat2.setDuration(ofFloat.getDuration());
                            ofFloat2.start();
                        }
                        nm.i3(new q66(this, (byte) 7), booleanValue5 ? (measuredHeight - iArr[1]) / nm.M(2.25f) : 50L);
                        ofFloat.start();
                        z = z2;
                        c4 = c5;
                    } catch (Throwable th) {
                        th = th;
                        tg4.f(th);
                        try {
                            this.q0.setImageDrawable(null);
                            this.y0.removeView(this.q0);
                            zm3.I4 = false;
                            z = z2;
                            c4 = c5;
                        } catch (Exception e) {
                            tg4.f(e);
                            z = z2;
                            c4 = c5;
                        }
                        c2 = 0;
                        r4 = z;
                        c3 = c4;
                        zie zieVar2 = (zie) objArr[c2];
                        boolean booleanValue42 = ((Boolean) objArr[r4]).booleanValue();
                        int intValue52 = ((Integer) objArr[c3]).intValue();
                        if (objArr.length > 7) {
                        }
                        actionBarLayout = this.s0;
                        if (actionBarLayout != null) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z2 = true;
                }
            } catch (Throwable th3) {
                th = th3;
                z2 = true;
                c5 = 3;
            }
        }
        c2 = 0;
        r4 = z;
        c3 = c4;
        zie zieVar22 = (zie) objArr[c2];
        boolean booleanValue422 = ((Boolean) objArr[r4]).booleanValue();
        int intValue522 = ((Integer) objArr[c3]).intValue();
        if (objArr.length > 7) {
        }
        actionBarLayout = this.s0;
        if (actionBarLayout != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e3, code lost:
    
        if (((yv1) r0).ma() != false) goto L62;
     */
    @Override // ks2, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        org.telegram.ui.ActionBar.e R;
        keyEvent.getKeyCode();
        if ((keyEvent.getKeyCode() != 24 && keyEvent.getKeyCode() != 25) || (R = R()) == null || R.getLastStoryViewer() == null) {
            if (keyEvent.getAction() == 0 && (keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25)) {
                if (VoIPService.getSharedInstance() == null) {
                    ArrayList arrayList = this.h0;
                    if (!arrayList.isEmpty() && ((!PhotoViewer.D0() || !PhotoViewer.s0().W0()) && keyEvent.getRepeatCount() == 0)) {
                        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList);
                        if (!(eVar instanceof yv1) || org.telegram.ui.ActionBar.e.hasSheets(eVar) || !((yv1) eVar).ma()) {
                            if (nm.S1()) {
                                ArrayList arrayList2 = this.j0;
                                if (!arrayList2.isEmpty()) {
                                    org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList2);
                                    if (eVar2 instanceof yv1) {
                                        if (!org.telegram.ui.ActionBar.e.hasSheets(eVar2)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (Build.VERSION.SDK_INT >= 32) {
                    boolean isSpeakerMuted = CallAudioDevice.isSpeakerMuted();
                    AudioManager audioManager = (AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    boolean z = audioManager.getStreamVolume(0) == audioManager.getStreamMinVolume(0) && keyEvent.getKeyCode() == 25;
                    CallAudioDevice.setSpeakerMute(z);
                    if (isSpeakerMuted != CallAudioDevice.isSpeakerMuted()) {
                        O0(z ? 42 : 43);
                    }
                }
            }
            try {
                return super.dispatchKeyEvent(keyEvent);
            } catch (Exception e) {
                tg4.g(e, true);
                return false;
            }
        }
        qkb lastStoryViewer = R.getLastStoryViewer();
        lastStoryViewer.getClass();
        if (keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) {
            lastStoryViewer.r(keyEvent);
            return true;
        }
        return true;
    }

    public final boolean e0(boolean z) {
        boolean z2;
        cq4 cq4Var = dlh.a;
        if (cq4Var != null) {
            if (cq4Var.s) {
                if (z) {
                    cq4Var.c(false);
                }
            }
            return false;
        }
        c88 c88Var = this.C0;
        if (c88Var == null || c88Var.b.getVisibility() != 0) {
            xz0 xz0Var = this.A0;
            if (xz0Var == null || !(z2 = xz0Var.b0)) {
                ze zeVar = r4a.L;
                if (zeVar != null) {
                    if (z) {
                        zeVar.dismiss();
                        r4a.L = null;
                        return false;
                    }
                } else if (my2.g0 == null || !my2.e().E) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        if (z) {
                            SecretMediaViewer.d().c(true, false);
                            return false;
                        }
                    } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                        if (z) {
                            PhotoViewer.s0().A(true, false);
                            return false;
                        }
                    } else {
                        if (!l.F() || !l.u().Z) {
                            return true;
                        }
                        if (z) {
                            l.u().l(true, false);
                        }
                    }
                } else if (z) {
                    my2.e().c();
                    return false;
                }
            } else if (z && z2) {
                xz0Var.a(false);
                return false;
            }
        } else if (z) {
            finish();
            return false;
        }
        return false;
    }

    public final void f0() {
        HashSet hashSet;
        qu3 qu3Var = this.c1;
        if (qu3Var != null) {
            nm.r(qu3Var);
            this.c1 = null;
        }
        if (this.U) {
            return;
        }
        this.U = true;
        fha fhaVar = this.s1;
        if (fhaVar != null) {
            fhaVar.a();
            this.s1 = null;
        }
        fha fhaVar2 = this.t1;
        if (fhaVar2 != null) {
            fhaVar2.a();
            this.t1 = null;
        }
        h86 h86Var = this.v1;
        if (h86Var == null || (hashSet = crh.n) == null) {
            return;
        }
        hashSet.remove(h86Var);
    }

    public final void g0(Intent intent, d21 d21Var) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, d21Var, true, false);
    }

    @Override // fr5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        if (nm.S1()) {
            boolean z = eVar instanceof zm3;
            if (z || (eVar instanceof dq6)) {
                boolean z2 = actionBarLayout != this.s0;
                if (z2 && z && !((zm3) eVar).R3()) {
                    z2 = false;
                }
                if (z2) {
                    this.s0.Z();
                    this.s0.b(-1, eVar);
                    this.t0.Z();
                    this.t0.getView().setVisibility(8);
                    if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                        this.x0.setVisibility(0);
                    }
                    return false;
                }
            } else if (!(eVar instanceof yv1) || ((yv1) eVar).f8()) {
                ActionBarLayout actionBarLayout2 = this.t0;
                if (actionBarLayout != actionBarLayout2) {
                    actionBarLayout2.getView().setVisibility(0);
                    int i = 0;
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                            break;
                        }
                        if (b6f.h(i).o()) {
                            break;
                        }
                        i++;
                    }
                    if ((eVar instanceof po6) && i == -1) {
                        this.x0.setVisibility(0);
                        this.w0.setBackgroundColor(0);
                    } else {
                        this.w0.setBackgroundColor(2130706432);
                    }
                    this.t0.b(-1, eVar);
                    return false;
                }
            } else if (this.Q0) {
                ActionBarLayout actionBarLayout3 = this.s0;
                if (actionBarLayout != actionBarLayout3) {
                    actionBarLayout3.b(-1, eVar);
                    if (!this.t0.getFragmentStack().isEmpty()) {
                        while (true) {
                            int size = this.t0.getFragmentStack().size() - 1;
                            ActionBarLayout actionBarLayout4 = this.t0;
                            if (size <= 0) {
                                actionBarLayout4.k(true, false);
                                return false;
                            }
                            actionBarLayout4.c0(actionBarLayout4.getFragmentStack().get(0), false);
                        }
                    }
                    return false;
                }
            } else {
                ActionBarLayout actionBarLayout5 = this.u0;
                if (actionBarLayout != actionBarLayout5) {
                    actionBarLayout5.getView().setVisibility(0);
                    this.x0.setVisibility(8);
                    this.u0.Z();
                    this.u0.b(-1, eVar);
                    if (!this.t0.getFragmentStack().isEmpty()) {
                        while (true) {
                            int size2 = this.t0.getFragmentStack().size() - 1;
                            ActionBarLayout actionBarLayout6 = this.t0;
                            if (size2 <= 0) {
                                actionBarLayout6.k(true, false);
                                return false;
                            }
                            actionBarLayout6.c0(actionBarLayout6.getFragmentStack().get(0), false);
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void h0() {
        if (this.c1 != null) {
            if (y21.a) {
                tg4.b("cancel lockRunnable onPasscodePause");
            }
            nm.r(this.c1);
            this.c1 = null;
        }
        if (fna.q.length() != 0) {
            fna.z = (int) (SystemClock.elapsedRealtime() / 1000);
            qu3 qu3Var = new qu3(this, (byte) 24);
            this.c1 = qu3Var;
            if (fna.v) {
                nm.i3(qu3Var, 1000L);
                if (y21.a) {
                    tg4.b("schedule app lock in 1000");
                }
            } else if (fna.w != 0) {
                if (y21.a) {
                    tg4.b("schedule app lock in " + ((fna.w * 1000) + 1000));
                }
                nm.i3(this.c1, (fna.w * 1000) + 1000);
            }
        } else {
            fna.z = 0;
        }
        fna.z();
    }

    public final void i0() {
        if (this.c1 != null) {
            if (y21.a) {
                tg4.b("cancel lockRunnable onPasscodeResume");
            }
            nm.r(this.c1);
            this.c1 = null;
        }
        if (nm.r2(true)) {
            L0(true, false, -1, -1, null);
        }
        if (fna.z != 0) {
            fna.z = 0;
            fna.z();
            if (y21.a) {
                tg4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    @Override // fr5
    public final boolean j() {
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(true, false);
            return true;
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(true, false);
            return true;
        }
        if (!l.F() || !l.u().Z) {
            return false;
        }
        l.u().l(true, false);
        return true;
    }

    public final void j0() {
        ze zeVar = this.Y0;
        if (zeVar != null) {
            try {
                zeVar.dismiss();
            } finally {
                this.Y0 = null;
            }
        }
        this.T0 = null;
        this.U0 = null;
        this.V0 = null;
        this.S0 = null;
        this.W0 = null;
    }

    @Override // fr5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (nm.S1()) {
            if (actionBarLayout == this.s0 && actionBarLayout.getFragmentStack().size() <= 1 && !this.o1) {
                f0();
                finish();
                return false;
            }
            if (actionBarLayout == this.u0) {
                if (!this.Q0) {
                    this.x0.setVisibility(0);
                    return true;
                }
            } else if (actionBarLayout == this.t0 && this.s0.getFragmentStack().isEmpty() && this.t0.getFragmentStack().size() == 1) {
                f0();
                finish();
                return false;
            }
        } else if (actionBarLayout.getFragmentStack().size() <= 1) {
            f0();
            finish();
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0(boolean z) {
        ActionBarLayout actionBarLayout;
        ArrayList arrayList;
        String str;
        Matcher matcher;
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("canSelectTopics", true);
        bundle.putInt("dialogsType", 3);
        bundle.putBoolean("allowSwitchAccount", true);
        ArrayList arrayList2 = this.e0;
        if (arrayList2 == null) {
            bundle.putString("selectAlertString", ki6.M0(2131745149, null));
            bundle.putString("selectAlertStringGroup", ki6.M0(2131745150, null));
        } else if (arrayList2.size() != 1) {
            bundle.putString("selectAlertString", ki6.M0(2131745149, null));
            bundle.putString("selectAlertStringGroup", ki6.M0(2131745187, null));
        }
        zm3 zm3Var = new zm3(bundle);
        zm3Var.H2 = this;
        if (this.V != null || ((arrayList = this.Y) != null && !arrayList.isEmpty())) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.Y;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                arrayList3.addAll(yv1.c6(this.Y, false, null));
            }
            String str2 = this.V;
            if (str2 != null) {
                arrayList3.add(new uu6(0, str2, 0, true, 0, 0));
            }
            if (!arrayList3.isEmpty()) {
                if (!TextUtils.isEmpty(this.X)) {
                    ((uu6) arrayList3.get(0)).a = this.X;
                }
                CharSequence charSequence = this.X;
                if (arrayList3.isEmpty()) {
                    zm3Var.I2 = null;
                } else {
                    zm3Var.I2 = arrayList3;
                    zm3Var.J2 = null;
                    zm3Var.R2 = false;
                    if (zm3Var.G1 != null) {
                        zm3Var.K2(charSequence);
                    } else {
                        zm3Var.e4 = charSequence;
                    }
                }
            }
        } else if (!TextUtils.isEmpty(this.X)) {
            CharSequence charSequence2 = this.X;
            int i = ana.M;
            if (charSequence2 != null && charSequence2.length() != 0) {
                try {
                    matcher = nm.S.matcher(charSequence2);
                } catch (Exception unused) {
                }
                if (matcher.find()) {
                    str = charSequence2.subSequence(matcher.start(), matcher.end()).toString();
                    CharSequence charSequence3 = this.X;
                    if (str == null) {
                        zm3Var.g5(charSequence3, str);
                    } else if (charSequence3 == null || charSequence3.length() == 0) {
                        zm3Var.K2 = null;
                    } else {
                        zm3Var.K2 = charSequence3;
                        zm3Var.J2 = null;
                        zm3Var.I2 = null;
                        if (zm3Var.G1 != null) {
                            zm3Var.K2(charSequence3);
                        } else {
                            zm3Var.e4 = charSequence3;
                        }
                    }
                }
            }
            str = null;
            CharSequence charSequence32 = this.X;
            if (str == null) {
            }
        }
        ((ActionBarLayout) O()).U(zm3Var, !nm.S1() || (actionBarLayout = this.t0) == null ? !(this.s0.getFragmentStack().size() <= 1 || !(this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1) instanceof dq6)) : !(actionBarLayout.getFragmentStack().isEmpty() || !(this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1) instanceof dq6)), !z);
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(false, true);
        } else if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        xjb.w();
        mg5 mg5Var = mg5.r5;
        if (mg5Var != null) {
            mg5Var.dismiss();
        }
        kz9 kz9Var = kz9.T0;
        if (kz9Var != null) {
            kz9Var.dismiss();
        }
        if (z || !nm.S1()) {
            return;
        }
        this.s0.W(true, true);
        this.u0.W(true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x00ce, code lost:
    
        if (r3.getArguments().getLong("community_id", 0) != 0) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x019d, code lost:
    
        if (r13 == r12.s0) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0118 A[SYNTHETIC] */
    @Override // fr5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(ActionBarLayout actionBarLayout, gr5 gr5Var) {
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        ActionBarLayout actionBarLayout4;
        int i;
        ActionBarLayout actionBarLayout5;
        ActionBarLayout actionBarLayout6;
        ActionBarLayout actionBarLayout7;
        ActionBarLayout actionBarLayout8;
        org.telegram.ui.ActionBar.e eVar = gr5Var.a;
        boolean z = gr5Var.b;
        boolean z2 = gr5Var.c;
        if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        if (nm.S1()) {
            if (eVar instanceof dq6) {
                ActionBarLayout actionBarLayout9 = this.s0;
                if (actionBarLayout != actionBarLayout9) {
                    actionBarLayout9.Z();
                    jr5 O = O();
                    gr5Var.b = z;
                    gr5Var.c = z2;
                    gr5Var.d = false;
                    ((ActionBarLayout) O).R(gr5Var);
                    this.t0.Z();
                    this.t0.getView().setVisibility(8);
                    if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                        this.x0.setVisibility(0);
                        return false;
                    }
                    return false;
                }
                if ((!(eVar instanceof yv1) && !((yv1) eVar).f8()) || gr5Var.g || (actionBarLayout == (actionBarLayout3 = this.u0) && (actionBarLayout3.getFragmentStack().size() > 1 || !(this.u0.getLastFragment() instanceof yv1)))) {
                    boolean z3 = this.Q0;
                    if (!z3) {
                        ActionBarLayout actionBarLayout10 = this.u0;
                        if (actionBarLayout != actionBarLayout10) {
                            if (actionBarLayout != actionBarLayout10 && actionBarLayout10 != null) {
                                if (actionBarLayout10.getView() != null) {
                                    this.u0.getView().setVisibility(0);
                                }
                                this.x0.setVisibility(8);
                                this.u0.Z();
                                ActionBarLayout actionBarLayout11 = this.u0;
                                gr5Var.c = true;
                                gr5Var.b = z;
                                gr5Var.d = false;
                                actionBarLayout11.R(gr5Var);
                                if (!this.t0.getFragmentStack().isEmpty()) {
                                    while (true) {
                                        int size = this.t0.getFragmentStack().size() - 1;
                                        ActionBarLayout actionBarLayout12 = this.t0;
                                        if (size <= 0) {
                                            actionBarLayout12.k(!z2, false);
                                            return false;
                                        }
                                        actionBarLayout12.c0(actionBarLayout12.getFragmentStack().get(0), false);
                                    }
                                }
                            }
                            if (!z3 || actionBarLayout == this.s0) {
                                ActionBarLayout actionBarLayout13 = this.t0;
                                if (actionBarLayout13 != null && actionBarLayout13.getFragmentStack() != null && !this.t0.getFragmentStack().isEmpty()) {
                                    while (true) {
                                        int size2 = this.t0.getFragmentStack().size() - 1;
                                        actionBarLayout7 = this.t0;
                                        if (size2 <= 0) {
                                            break;
                                        }
                                        actionBarLayout7.c0(actionBarLayout7.getFragmentStack().get(0), false);
                                    }
                                    actionBarLayout7.k(!z2, false);
                                }
                                jr5 O2 = O();
                                gr5Var.b = this.s0.getFragmentStack().size() > 1;
                                gr5Var.c = z2;
                                gr5Var.d = false;
                                ((ActionBarLayout) O2).R(gr5Var);
                                return false;
                            }
                            jr5 O3 = O();
                            gr5Var.b = this.s0.getFragmentStack().size() > 1;
                            gr5Var.c = z2;
                            gr5Var.d = false;
                            ((ActionBarLayout) O3).R(gr5Var);
                            if (!this.t0.getFragmentStack().isEmpty()) {
                                while (true) {
                                    int size3 = this.t0.getFragmentStack().size() - 1;
                                    actionBarLayout8 = this.t0;
                                    if (size3 <= 0) {
                                        break;
                                    }
                                    actionBarLayout8.c0(actionBarLayout8.getFragmentStack().get(0), false);
                                }
                                actionBarLayout8.k(!z2, false);
                            }
                        }
                        ActionBarLayout actionBarLayout14 = this.u0;
                        if (actionBarLayout == actionBarLayout14) {
                            if (actionBarLayout14.getView() != null) {
                                this.u0.getView().setVisibility(0);
                            }
                            this.x0.setVisibility(8);
                        }
                        boolean z4 = (this.Q0 && actionBarLayout == (actionBarLayout6 = this.s0) && actionBarLayout6.getFragmentStack().size() == 1) ? false : true;
                        if (!this.t0.getFragmentStack().isEmpty()) {
                            while (true) {
                                int size4 = this.t0.getFragmentStack().size() - 1;
                                actionBarLayout5 = this.t0;
                                if (size4 <= 0) {
                                    break;
                                }
                                actionBarLayout5.c0(actionBarLayout5.getFragmentStack().get(0), false);
                            }
                            actionBarLayout5.k(!z2, false);
                        }
                        if (!z4) {
                            jr5 O4 = O();
                            gr5Var.c = z2;
                            gr5Var.d = false;
                            ((ActionBarLayout) O4).R(gr5Var);
                        }
                        return z4;
                    }
                    return false;
                }
                actionBarLayout4 = this.t0;
                if (actionBarLayout4 != null && actionBarLayout != actionBarLayout4) {
                    actionBarLayout4.getView().setVisibility(0);
                    i = 0;
                    while (true) {
                        if (i < 4) {
                            i = -1;
                            break;
                        }
                        if (b6f.h(i).o()) {
                            break;
                        }
                        i++;
                    }
                    if ((eVar instanceof po6) || i != -1) {
                        this.w0.setBackgroundColor(2130706432);
                    } else {
                        this.x0.setVisibility(0);
                        this.w0.setBackgroundColor(0);
                    }
                    ActionBarLayout actionBarLayout15 = this.t0;
                    gr5Var.b = z;
                    gr5Var.c = z2;
                    gr5Var.d = false;
                    actionBarLayout15.R(gr5Var);
                    return false;
                }
            } else {
                if (eVar instanceof zm3) {
                    zm3 zm3Var = (zm3) eVar;
                    if (zm3Var.R3() && actionBarLayout != (actionBarLayout2 = this.s0)) {
                        actionBarLayout2.Z();
                        jr5 O5 = O();
                        gr5Var.b = z;
                        gr5Var.c = z2;
                        gr5Var.d = false;
                        ((ActionBarLayout) O5).R(gr5Var);
                        this.t0.Z();
                        this.t0.getView().setVisibility(8);
                        if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                            this.x0.setVisibility(0);
                            return false;
                        }
                        return false;
                    }
                    if (actionBarLayout == this.s0) {
                        if (zm3Var.getArguments() != null) {
                            if (zm3Var.getArguments().getInt("folderId", 0) != 1) {
                            }
                        }
                    }
                }
                if (!(eVar instanceof yv1)) {
                }
                actionBarLayout4 = this.t0;
                if (actionBarLayout4 != null) {
                    actionBarLayout4.getView().setVisibility(0);
                    i = 0;
                    while (true) {
                        if (i < 4) {
                        }
                        i++;
                    }
                    if (eVar instanceof po6) {
                    }
                    this.w0.setBackgroundColor(2130706432);
                    ActionBarLayout actionBarLayout152 = this.t0;
                    gr5Var.b = z;
                    gr5Var.c = z2;
                    gr5Var.d = false;
                    actionBarLayout152.R(gr5Var);
                    return false;
                }
            }
        }
        return true;
    }

    public final void l0(p3d p3dVar) {
        String str;
        po6 po6Var = new po6();
        q66 q66Var = new q66(this, (byte) 3);
        po6Var.J = (byte) 3;
        po6Var.a = 12;
        po6Var.j0 = q66Var;
        if (p3dVar == null || (str = p3dVar.login_email_pattern) == null) {
            u0(po6Var);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
        int indexOf = p3dVar.login_email_pattern.indexOf(42);
        int lastIndexOf = p3dVar.login_email_pattern.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            she sheVar = new she();
            sheVar.a |= 256;
            sheVar.b = indexOf;
            int i = lastIndexOf + 1;
            sheVar.c = i;
            valueOf.setSpan(new the(sheVar, 0), indexOf, i, 0);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = valueOf;
        zeVar.X = ki6.M0(2131751124, null);
        alertDialog$Builder.j(ki6.M0(2131752491, null), new ix3(this, po6Var, (byte) 16));
        vs8.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void m0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num != null) {
            xqd xqdVar = new xqd();
            xqdVar.channel = gj7.w1(this.S).j1(-j);
            xqdVar.id.add(gj7.l1(num.intValue()));
            ConnectionsManager.getInstance(this.S).sendRequest(xqdVar, new RequestDelegate() { // from class: p86
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    String str2 = LaunchActivity.I1;
                    nm.h3(new k76(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
                }
            });
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -j);
        u0(uue.O0(this, bundle));
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n0(int i, long j, TLRPC.TL_error tL_error) {
        yv1 yv1Var = new yv1(ss6.k(j, "user_id"));
        u0(yv1Var);
        nm.i3(new oz5((Object) tL_error, (Object) yv1Var, gj7.w1(i).b2(Long.valueOf(j)), (byte) 8), 300L);
    }

    public final void o0(int i, String str, String str2, d21 d21Var) {
        if (d21Var != null) {
            d21Var.d();
        }
        gj7 w1 = gj7.w1(i);
        ktd ktdVar = new ktd();
        ktdVar.token = str;
        ConnectionsManager.getInstance(i).sendRequest(ktdVar, new vv0(this, (Object) d21Var, (Object) w1, i, str2, (byte) 5));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        super.onActionModeFinished(actionMode);
        if (this.o0 == actionMode) {
            this.o0 = null;
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.s0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.H;
            if (aVar != null) {
                aVar.setVisibility(0);
            }
            actionBarLayout.G0 = false;
            if (nm.S1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                org.telegram.ui.ActionBar.a aVar2 = actionBarLayout2.H;
                if (aVar2 != null) {
                    aVar2.setVisibility(0);
                }
                actionBarLayout2.G0 = false;
                ActionBarLayout actionBarLayout3 = this.t0;
                org.telegram.ui.ActionBar.a aVar3 = actionBarLayout3.H;
                if (aVar3 != null) {
                    aVar3.setVisibility(0);
                }
                actionBarLayout3.G0 = false;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        super.onActionModeStarted(actionMode);
        this.o0 = actionMode;
        try {
            Menu menu = actionMode.getMenu();
            if (menu != null && !this.s0.q(menu) && nm.S1() && !this.u0.q(menu)) {
                this.t0.q(menu);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.s0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.H;
            if (aVar != null) {
                aVar.setVisibility(8);
            }
            actionBarLayout.G0 = true;
            if (nm.S1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                org.telegram.ui.ActionBar.a aVar2 = actionBarLayout2.H;
                if (aVar2 != null) {
                    aVar2.setVisibility(8);
                }
                actionBarLayout2.G0 = true;
                ActionBarLayout actionBarLayout3 = this.t0;
                org.telegram.ui.ActionBar.a aVar3 = actionBarLayout3.H;
                if (aVar3 != null) {
                    aVar3.setVisibility(8);
                }
                actionBarLayout3.G0 = true;
            }
        }
    }

    @Override // cu4, ls2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        bf8 currentPeerView;
        un2 un2Var;
        VoIPService sharedInstance;
        if (fna.q.length() != 0 && fna.z != 0) {
            fna.z = 0;
            if (y21.a) {
                tg4.b("reset lastPauseTime onActivityResult");
            }
            b6f.h(this.S).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.J = canDrawOverlays;
            if (canDrawOverlays) {
                mg5 mg5Var = mg5.r5;
                if (mg5Var != null) {
                    mg5Var.C();
                }
                kz9 kz9Var = kz9.T0;
                if (kz9Var != null) {
                    kz9Var.e();
                }
                nm.i3(new q66(this, (byte) 5), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i >= 22336 && i <= 22399) {
            ib5 ib5Var = zmh.b;
            if (ib5Var != null && ib5Var.e == this && ib5Var.f && ib5Var.g == i) {
                ib5Var.c(i2 != -1 ? "AUTH_CANCELED" : null);
                return;
            }
            return;
        }
        if (i == 520) {
            if (i2 != -1 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
                return;
            }
            VideoCapturerDevice.mediaProjectionPermissionResultData = intent;
            sharedInstance.createCaptureDevice(true);
            return;
        }
        if (i == 140) {
            Utilities.d.b(new a6f(ek6.f(this.S), i2 == -1, (byte) 25));
            return;
        }
        if (i == 521) {
            mg2 mg2Var = this.w1;
            if (mg2Var != null) {
                mg2Var.a(Boolean.valueOf(i2 == -1));
                this.w1 = null;
                return;
            }
            return;
        }
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (un2Var = themeEditorView.m) != null) {
            un2Var.x(i, i2, intent);
        }
        ActionBarLayout actionBarLayout = this.s0;
        if (actionBarLayout != null && actionBarLayout.getFragmentStack().size() != 0) {
            org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            eVar.onActivityResultFragment(i, i2, intent);
            if (eVar.getLastStoryViewer() != null && (currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView()) != null && i2 == -1) {
                if (i == 0 || i == 2) {
                    currentPeerView.d0();
                    w51 w51Var = currentPeerView.m2;
                    if (w51Var != null) {
                        w51Var.s1.F0(i, intent, null);
                    }
                } else if (i == 21) {
                    if (intent == null) {
                        currentPeerView.O0();
                    } else {
                        if (intent.getData() != null) {
                            currentPeerView.H0(intent.getData());
                        } else if (intent.getClipData() != null) {
                            ClipData clipData = intent.getClipData();
                            for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
                                currentPeerView.H0(clipData.getItemAt(i3).getUri());
                            }
                        } else {
                            currentPeerView.O0();
                        }
                        w51 w51Var2 = currentPeerView.m2;
                        if (w51Var2 != null) {
                            w51Var2.dismiss();
                        }
                        currentPeerView.U(true);
                    }
                }
            }
        }
        if (nm.S1()) {
            ActionBarLayout actionBarLayout2 = this.u0;
            if (actionBarLayout2 != null && actionBarLayout2.getFragmentStack().size() != 0) {
                this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
            }
            ActionBarLayout actionBarLayout3 = this.t0;
            if (actionBarLayout3 != null && actionBarLayout3.getFragmentStack().size() != 0) {
                this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
            }
        }
        yv7.e().k(yv7.l5, Integer.valueOf(i), Integer.valueOf(i2), intent);
    }

    @Override // ls2, android.app.Activity
    public final void onBackPressed() {
        if (e0(true)) {
            if (!nm.S1()) {
                this.s0.F();
                return;
            }
            ActionBarLayout actionBarLayout = this.t0;
            if (actionBarLayout != null && actionBarLayout.getView().getVisibility() == 0) {
                this.t0.F();
                return;
            }
            ActionBarLayout actionBarLayout2 = this.u0;
            if (actionBarLayout2 == null || actionBarLayout2.getView().getVisibility() != 0 || this.u0.getFragmentStack().isEmpty()) {
                this.s0.F();
                return;
            }
            org.telegram.ui.ActionBar.e eVar = this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1);
            if (eVar.onBackPressed(true)) {
                eVar.finishFragment();
            }
        }
    }

    @Override // ls2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        int j;
        nm.v(this, configuration);
        this.z1.a();
        nm.w3(getWindow());
        super.onConfigurationChanged(configuration);
        we3 b = we3.b();
        ArrayList arrayList = (ArrayList) b.c;
        LaunchActivity launchActivity = (LaunchActivity) b.f;
        if (launchActivity == null || !nm.J1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                oq4 oq4Var = ((xm8) arrayList.get(i2)).e;
                if (oq4Var != null) {
                    boolean z = oq4Var.d;
                    if (oq4Var.k != null && !oq4Var.O) {
                        Activity activity = oq4Var.c;
                        nm.v(activity, activity.getResources().getConfiguration());
                        lq4.b = null;
                        lq4.c = null;
                        if (z) {
                            oq4Var.E = 1.0f;
                            i = oq4Var.B;
                            j = oq4Var.C;
                        } else {
                            Point point = nm.q;
                            oq4Var.E = (Math.min(point.x, point.y) - (oq4.n() * 2.0f)) / oq4Var.i();
                            i = (int) (oq4Var.i() * oq4Var.D);
                            um8 um8Var = oq4Var.b;
                            int L = um8Var.L();
                            int Z = um8Var.Z();
                            float f = (L <= 0 || Z <= 0) ? 0.5625f : Z / L;
                            j = (int) (((int) (oq4.j(f) * f)) * oq4Var.D);
                        }
                        if (oq4Var.B != i || oq4Var.C != j) {
                            WindowManager.LayoutParams layoutParams = oq4Var.g;
                            oq4Var.B = i;
                            layoutParams.width = i;
                            oq4Var.C = j;
                            layoutParams.height = j;
                            oq4Var.v();
                        }
                        xxa xxaVar = oq4Var.H;
                        xxaVar.b = oq4Var.F;
                        xxaVar.c = true;
                        xxaVar.m.i = oq4.p(r6, oq4Var.B);
                        oq4Var.H.h();
                        xxa xxaVar2 = oq4Var.I;
                        xxaVar2.b = oq4Var.G;
                        xxaVar2.c = true;
                        xxaVar2.m.i = oq4.e(r6, oq4Var.C);
                        oq4Var.I.h();
                    }
                }
            }
        }
        nm.d3();
        a0();
        F();
        nm.h3(new q66(this, (byte) 6));
        gz3 gz3Var = gz3.Q1;
        if (gz3Var != null) {
            gz3Var.W(configuration);
        }
        bp0 bp0Var = bp0.n1;
        if (bp0Var != null) {
            bp0Var.W(configuration);
        }
        Drawable[] drawableArr = PhotoViewer.i9;
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null) {
            int i3 = themeEditorView.l.getInt("sidex", 1);
            int i4 = themeEditorView.l.getInt("sidey", 0);
            float f2 = themeEditorView.l.getFloat("px", 0.0f);
            float f3 = themeEditorView.l.getFloat("py", 0.0f);
            themeEditorView.i.x = ThemeEditorView.b(f2, i3, themeEditorView.g, true);
            themeEditorView.i.y = ThemeEditorView.b(f3, i4, themeEditorView.h, false);
            try {
                if (themeEditorView.c.getParent() != null) {
                    themeEditorView.j.updateViewLayout(themeEditorView.c, themeEditorView.i);
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        if (aje.o == 3) {
            aje.B(false);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v7, types: [android.app.AppOpsManager$OnOpChangedListener, wm8] */
    @Override // cu4, ls2, ks2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String valueOf;
        gn4 gn4Var;
        String str;
        String str2;
        ActionBarLayout actionBarLayout;
        Intent intent;
        Uri data;
        byte b = 1;
        K1 = true;
        L1++;
        boolean z = y21.a;
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(StrictMode.getVmPolicy()).detectLeakedClosableObjects().penaltyLog().build());
        N1 = this;
        org.telegram.messenger.a.v();
        nm.v(this, getResources().getConfiguration());
        this.S = b6f.w0;
        this.i1 = new gl(this, (byte) 6);
        IntentFilter intentFilter = new IntentFilter("org.telegram.messenger.DEBUG_THEME");
        int i = Build.VERSION.SDK_INT;
        gl glVar = this.i1;
        if (i >= 33) {
            registerReceiver(glVar, intentFilter, 2);
        } else {
            registerReceiver(glVar, intentFilter);
        }
        if (!b6f.h(this.S).o() && (intent = getIntent()) != null && intent.getAction() != null) {
            if ("android.intent.action.SEND".equals(intent.getAction()) || "android.intent.action.SEND_MULTIPLE".equals(intent.getAction())) {
                super.onCreate(bundle);
                finish();
                return;
            } else if ("android.intent.action.VIEW".equals(intent.getAction()) && (data = intent.getData()) != null) {
                String lowerCase = data.toString().toLowerCase();
                if (!lowerCase.startsWith("tg:proxy") && !lowerCase.startsWith("tg://proxy") && !lowerCase.startsWith("tg:webproxy") && !lowerCase.startsWith("tg://webproxy") && !lowerCase.startsWith("tg:socks")) {
                    lowerCase.startsWith("tg://socks");
                }
            }
        }
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        Object[] objArr = 0;
        try {
            setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, aje.v0(null, aje.m8, false) | (-16777216)));
        } catch (Throwable unused) {
        }
        getWindow().setBackgroundDrawable(new z9((byte) 0));
        getWindow().setFormat(-1);
        h64 h64Var = new h64(getWindow(), new ua5((byte) 23));
        this.h1 = h64Var;
        h64Var.a();
        super.onCreate(bundle);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            nm.E = isInMultiWindowMode();
        }
        aje.M();
        aje.Q(this);
        if (fna.q.length() != 0 && fna.v) {
            fna.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = nm.a;
        this.s0 = new ActionBarLayout(this, true);
        sx5 sx5Var = new sx5((byte) 3, this, this);
        this.y0 = sx5Var;
        sx5Var.setClipToPadding(false);
        this.y0.setClipChildren(false);
        setContentView(this.y0);
        this.j1 = new ezf(this.y0);
        we3 b2 = we3.b();
        z86 z86Var = new z86(this, false);
        LaunchActivity launchActivity = (LaunchActivity) b2.f;
        if (launchActivity != null && launchActivity != this) {
            ((epb) b2.e).c();
        }
        b2.f = this;
        b2.a = false;
        b2.b = false;
        epb epbVar = (epb) b2.e;
        epbVar.b = this;
        epbVar.d = z86Var;
        epbVar.n = null;
        epbVar.c = new hpb(this);
        ((ViewGroup) getWindow().getDecorView()).addView(epbVar.c);
        Context context = org.telegram.messenger.a.b;
        final hh8 hh8Var = new hh8(b2, (byte) 17);
        if (ruh.a == null) {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            final String packageName = context.getPackageName();
            ?? r14 = new AppOpsManager.OnOpChangedListener() { // from class: wm8
                @Override // android.app.AppOpsManager.OnOpChangedListener
                public final void onOpChanged(String str3, String str4) {
                    if (packageName.equals(str4)) {
                        nm.h3(hh8Var);
                    }
                }
            };
            ruh.a = r14;
            try {
                appOpsManager.startWatchingMode("android:system_alert_window", packageName, r14);
                if (i2 >= 26) {
                    appOpsManager.startWatchingMode("android:picture_in_picture", packageName, ruh.a);
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        vle vleVar = new vle(this);
        this.q0 = vleVar;
        vleVar.setVisibility(8);
        uu3 uu3Var = new uu3(this);
        this.B0 = uu3Var;
        uu3Var.setActionBarLayout(this.s0);
        this.B0.addOnLayoutChangeListener(new t86());
        this.B0.setClipChildren(false);
        this.B0.setClipToPadding(false);
        this.y0.addView(this.B0, nqh.c(-1.0f, -1));
        u51 u51Var = new u51((Context) this, (byte) 4);
        this.r0 = u51Var;
        u51Var.setScaleType(ImageView.ScaleType.CENTER);
        this.y0.addView(this.r0, nqh.c(48.0f, 48));
        this.r0.setVisibility(8);
        sx5 sx5Var2 = this.y0;
        xz0 xz0Var = new xz0(this);
        this.A0 = xz0Var;
        sx5Var2.addView(xz0Var);
        sx5 sx5Var3 = this.y0;
        u86 u86Var = new u86(this);
        u86Var.setVisibility(8);
        this.z0 = u86Var;
        sx5Var3.addView(u86Var);
        F0();
        this.B0.setParentActionBarLayout(this.s0);
        this.s0.setDrawerLayoutContainer(this.B0);
        this.s0.setFragmentStack(this.h0);
        this.s0.setFragmentStackChangedListener(new q66(this, (byte) 9));
        this.s0.setDelegate(this);
        aje.n1(true);
        B();
        R0();
        yv7 e2 = yv7.e();
        int i3 = yv7.t4;
        e2.k(i3, this);
        this.g0 = ConnectionsManager.getInstance(this.S).getConnectionState();
        fha fhaVar = this.t1;
        if (fhaVar != null) {
            fhaVar.a();
            this.t1 = null;
        }
        fha fhaVar2 = new fha(yv7.e(), this);
        fhaVar2.b(yv7.O0);
        fhaVar2.b(yv7.G4);
        fhaVar2.b(yv7.H4);
        fhaVar2.b(yv7.w4);
        fhaVar2.b(yv7.C4);
        fhaVar2.b(yv7.A4);
        fhaVar2.b(i3);
        fhaVar2.b(yv7.p0);
        fhaVar2.b(yv7.I4);
        fhaVar2.b(yv7.T4);
        fhaVar2.b(yv7.Y4);
        fhaVar2.b(yv7.w5);
        fhaVar2.b(yv7.t5);
        fhaVar2.b(yv7.V5);
        fhaVar2.b(yv7.W5);
        this.t1 = fhaVar2;
        h86 h86Var = new h86(this, b);
        this.v1 = h86Var;
        crh.a(h86Var);
        if (this.s0.getFragmentStack().isEmpty() && ((actionBarLayout = this.t0) == null || actionBarLayout.getFragmentStack().isEmpty())) {
            if (b6f.h(this.S).o()) {
                this.s0.b(-1, new dq6());
            } else {
                this.s0.b(-1, Q());
            }
            if (bundle != null) {
                try {
                    String string = bundle.getString("fragment");
                    if (string != null) {
                        Bundle bundle2 = bundle.getBundle("args");
                        switch (string.hashCode()) {
                            case -1529105743:
                                if (string.equals("wallpapers")) {
                                    WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(0);
                                    this.s0.b(-1, wallpapersListActivity);
                                    wallpapersListActivity.restoreSelfArgs(bundle);
                                    break;
                                }
                                break;
                            case -1349522494:
                                if (string.equals("chat_profile") && bundle2 != null) {
                                    ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                    if (this.s0.b(-1, profileActivity)) {
                                        profileActivity.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 3052376:
                                if (string.equals("chat") && bundle2 != null) {
                                    yv1 yv1Var = new yv1(bundle2);
                                    long j = bundle.getLong("topic_id");
                                    long j2 = bundle2.getLong("chat_id");
                                    if (j != 0 && j2 != 0) {
                                        tub O0 = gj7.w1(this.S).O0(Long.valueOf(j2));
                                        if (pe2.c0(O0) && !pe2.a(O0) && !pe2.u0(O0)) {
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("chat_id", j2);
                                            org.telegram.ui.ActionBar.e O02 = uue.O0(this, bundle3);
                                            if (O02 instanceof uue) {
                                                this.s0.b(-1, O02);
                                            }
                                        }
                                        kt4.a(yv1Var, wl7.a(-j2, j));
                                    }
                                    if (this.s0.b(-1, yv1Var)) {
                                        yv1Var.u8 = bundle.getString("path");
                                        break;
                                    }
                                }
                                break;
                            case 98629247:
                                if (string.equals("group") && bundle2 != null) {
                                    nj5 nj5Var = new nj5(bundle2);
                                    if (this.s0.b(-1, nj5Var)) {
                                        nj5Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 738950403:
                                if (string.equals("channel") && bundle2 != null) {
                                    uj1 uj1Var = new uj1(bundle2);
                                    if (this.s0.b(-1, uj1Var)) {
                                        uj1Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 1434631203:
                                if (string.equals("settings")) {
                                    bundle2.putLong("user_id", b6f.h(this.S).n);
                                    ProfileActivity profileActivity2 = new ProfileActivity(bundle2, null);
                                    this.s0.b(-1, profileActivity2);
                                    profileActivity2.restoreSelfArgs(bundle);
                                    break;
                                }
                                break;
                            case 1523894383:
                                if (string.equals("settings2")) {
                                    this.s0.b(-1, new zja(null));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
            }
        }
        F();
        H(false, true, !this.Z0);
        W(getIntent(), false, bundle != null, false, null, true, true);
        try {
            String str3 = Build.DISPLAY;
            String str4 = Build.USER;
            String lowerCase2 = str3 != null ? str3.toLowerCase() : "";
            String lowerCase3 = str4 != null ? lowerCase2.toLowerCase() : "";
            if (y21.a) {
                tg4.b("OS name " + lowerCase2 + " " + lowerCase3);
            }
            if ((lowerCase2.contains("flyme") || lowerCase3.contains("flyme")) && Build.VERSION.SDK_INT <= 24) {
                nm.y = true;
                View rootView = getWindow().getDecorView().getRootView();
                ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                dc5 dc5Var = new dc5(rootView, (byte) 2);
                this.k0 = dc5Var;
                viewTreeObserver.addOnGlobalLayoutListener(dc5Var);
            }
        } catch (Exception e4) {
            tg4.g(e4, true);
        }
        MediaController.x().N0 = this;
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        try {
            boolean z2 = y21.a;
            valueOf = String.valueOf(b6f.h(b6f.w0).n);
            if (b6f.h(b6f.w0).f() != null) {
                String p = n6f.p(b6f.h(b6f.w0).f());
                if (!TextUtils.isEmpty(p)) {
                    valueOf = "@" + p;
                }
            }
            if (ConnectionsManager.getInstance(b6f.w0).isTestBackend()) {
                valueOf = valueOf.concat(" [TEST SERVER]");
            }
            gn4Var = (gn4) dn4.c().b(gn4.class);
        } catch (Throwable th) {
            tg4.g(th, true);
        }
        if (gn4Var == null) {
            throw new NullPointerException("FirebaseCrashlytics component is not present.");
        }
        pe1 pe1Var = gn4Var.a;
        ((d23) ((w37) pe1Var.n).b).a(new yw2((Object) pe1Var, (Object) valueOf, (byte) 6));
        gn4Var.b("version", "public");
        gn4Var.b("model", Build.MODEL);
        gn4Var.b("manufacturer", Build.MANUFACTURER);
        if (Build.VERSION.SDK_INT >= 31) {
            str = Build.SOC_MODEL;
            gn4Var.b("soc_model", str);
            str2 = Build.SOC_MANUFACTURER;
            gn4Var.b("soc_manufacturer", str2);
        }
        gn4Var.b("device", Build.DEVICE);
        gn4Var.b("product", Build.PRODUCT);
        gn4Var.b("hardware", Build.HARDWARE);
        gn4Var.b("user", Build.USER);
        gn4Var.a();
        ykh.b(true);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28 && ((ActivityManager) getSystemService("activity")).isBackgroundRestricted() && System.currentTimeMillis() - mxh.a.getLong("last_checked", 0L) >= 86400000 && mxh.a.getInt("dismissed_count", 0) < 3) {
            Pattern pattern = qk.a;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            alertDialog$Builder.a.V = ki6.M0(2131754236, null);
            alertDialog$Builder.a.X = nm.X2(ki6.M0(vth.a() ? i4 >= 31 ? 2131754234 : 2131754233 : 2131754235, null));
            int i5 = aje.F5;
            alertDialog$Builder.l(R.raw.permission_request_apk, 72, aje.v0(null, i5, false), null);
            alertDialog$Builder.m(i5, null);
            alertDialog$Builder.j(ki6.M0(2131746865, null), new gf(this, objArr == true ? 1 : 0));
            alertDialog$Builder.g(ki6.M0(2131751695, null), null);
            alertDialog$Builder.a.setOnDismissListener(new h5((byte) 2));
            alertDialog$Builder.a.show();
            mxh.a.edit().putLong("last_checked", System.currentTimeMillis()).apply();
        }
        if (i4 >= 31) {
            getWindow().getDecorView().addOnAttachStateChangeListener(new v86(this));
        }
        n41.a(this.y0, new o00((byte) 8));
        getWindow().getDecorView().setSystemUiVisibility(1792);
        Window window = getWindow();
        try {
            nm.T(window);
            if (i4 >= 28) {
                window.setNavigationBarDividerColor(0);
            }
        } catch (Throwable th2) {
            tg4.g(th2, true);
        }
        BackupAgent.a();
        gm9.h0(false);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            if (this.m1 == null) {
                this.m1 = new w86(this);
            }
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.m1);
        } else if (i6 >= 33) {
            if (this.n1 == null) {
                this.n1 = new x86(this);
            }
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.n1);
        }
        C();
    }

    @Override // cu4, android.app.Activity
    public final void onDestroy() {
        nw4 nw4Var;
        ArrayList arrayList;
        sx5 sx5Var;
        ib5 ib5Var = zmh.b;
        if (ib5Var != null && ib5Var.e == this) {
            ib5Var.c("AUTH_CANCELED");
            zmh.b.e();
        }
        we3 b = we3.b();
        ArrayList arrayList2 = (ArrayList) b.c;
        if (((LaunchActivity) b.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((xm8) arrayList2.get(size)).b();
            }
            ((epb) b.e).c();
            b.f = null;
            ((ArrayList) b.d).clear();
        }
        int i = 0;
        K1 = false;
        L1--;
        gl glVar = this.i1;
        if (glVar != null) {
            unregisterReceiver(glVar);
            this.i1 = null;
        }
        if (L1 == 0) {
            if (PhotoViewer.p9 != null) {
                PhotoViewer.p9.L();
            }
            if (PhotoViewer.D0()) {
                PhotoViewer.s0().L();
            }
            if (SecretMediaViewer.e()) {
                SecretMediaViewer d = SecretMediaViewer.d();
                Runnable runnable = d.r1;
                if (runnable != null) {
                    runnable.run();
                    d.r1 = null;
                }
                z86 z86Var = d.n1;
                if (z86Var != null) {
                    z86Var.a();
                    d.n1 = null;
                }
                yv7.f(d.a).n(d, yv7.v);
                yv7.f(d.a).n(d, yv7.n0);
                yv7.f(d.a).n(d, yv7.k0);
                d.s = false;
                d.P = null;
                au5 au5Var = d.k0;
                if (au5Var != null) {
                    au5Var.a();
                    d.k0 = null;
                }
                d.j();
                if (d.b != null && (sx5Var = d.d) != null) {
                    try {
                        if (sx5Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                SecretMediaViewer.z1 = null;
            }
            if (l.F()) {
                l.u().q();
            }
            if (my2.g0 != null) {
                my2 e2 = my2.e();
                e2.E = false;
                e2.l = null;
                e2.W = null;
                e2.Y = null;
                e2.a0 = null;
                if (e2.w != null && e2.y != null) {
                    Bitmap bitmap = e2.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        e2.v = null;
                    }
                    e2.M = 0.0f;
                    e2.K = false;
                    try {
                        if (e2.y.getParent() != null) {
                            ((WindowManager) e2.w.getSystemService("window")).removeViewImmediate(e2.y);
                        }
                        e2.y = null;
                    } catch (Exception e3) {
                        tg4.g(e3, true);
                    }
                    my2.g0 = null;
                    yv7.e().k(yv7.m1, 8);
                }
            }
            mg5 mg5Var = mg5.r5;
            if (mg5Var != null) {
                mg5Var.C();
            }
            kz9 kz9Var = kz9.T0;
            if (kz9Var != null) {
                kz9Var.e();
            }
            int i2 = aje.a;
            gz3 gz3Var = gz3.Q1;
            if (gz3Var != null) {
                gz3Var.A0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            cq4 cq4Var = dlh.a;
            if (cq4Var != null) {
                cq4Var.e.edit().putFloat("x", (float) cq4Var.c.m.i).putFloat("y", (float) cq4Var.d.m.i).commit();
            }
            dlh.a = null;
            SparseArray sparseArray = cn.r;
            if (sparseArray != null) {
                sparseArray.clear();
            }
        }
        MediaController x = MediaController.x();
        if (x.N0 == this) {
            x.N0 = null;
        }
        MediaController x2 = MediaController.x();
        if (x2.O0 == this.y1) {
            x2.O0 = null;
        }
        while (true) {
            try {
                int size2 = this.G0.size();
                arrayList = this.G0;
                if (i >= size2) {
                    break;
                }
                if (((Dialog) arrayList.get(i)).isShowing()) {
                    ((Dialog) this.G0.get(i)).dismiss();
                }
                i++;
            } catch (Exception e4) {
                tg4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.k0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.k0);
            }
        } catch (Exception e5) {
            tg4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.m1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.m1);
            }
        } else if (i3 >= 33 && this.m1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n1);
        }
        n41.h(this.y0);
        VideoAds.dropCache();
        J();
        super.onDestroy();
        f0();
        h64 h64Var = this.h1;
        if (h64Var != null) {
            h64Var.g();
        }
        if (i3 < 24 || (nw4Var = this.l1) == null) {
            return;
        }
        nw4Var.b();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !fna.A) {
            if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                return super.onKeyUp(i, keyEvent);
            }
            if (l.F() && l.u().Z) {
                return super.onKeyUp(i, keyEvent);
            }
            if (!nm.S1()) {
                this.s0.getView().onKeyUp(i, keyEvent);
            } else if (this.t0.getView().getVisibility() == 0 && !this.t0.getFragmentStack().isEmpty()) {
                this.t0.getView().onKeyUp(i, keyEvent);
            } else if (this.u0.getView().getVisibility() != 0 || this.u0.getFragmentStack().isEmpty()) {
                this.s0.getView().onKeyUp(i, keyEvent);
            } else {
                this.u0.getView().onKeyUp(i, keyEvent);
            }
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        ActionBarLayout actionBarLayout = this.s0;
        if (actionBarLayout != null) {
            actionBarLayout.K();
            if (nm.S1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                if (actionBarLayout2 != null) {
                    actionBarLayout2.K();
                }
                ActionBarLayout actionBarLayout3 = this.t0;
                if (actionBarLayout3 != null) {
                    actionBarLayout3.K();
                }
            }
        }
    }

    @Override // ls2, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        nm.E = z;
        this.z1.a();
        F();
        super.onMultiWindowModeChanged(z);
    }

    @Override // ls2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, null, true, true);
    }

    @Override // cu4, android.app.Activity
    public final void onPause() {
        VoIPService sharedInstance;
        oq4 oq4Var;
        ym8 ym8Var;
        super.onPause();
        M1 = false;
        fyf.q(true);
        we3 b = we3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.b = false;
            epb epbVar = (epb) b.e;
            LaunchActivity launchActivity = epbVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && epbVar.f == null && epbVar.e != null && nm.J1(launchActivity)) {
                epbVar.i(epbVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                xm8 xm8Var = (xm8) arrayList.get(i);
                if (xm8Var.c == 1 && (oq4Var = xm8Var.e) != null && !oq4Var.h && (ym8Var = oq4Var.m) != null && oq4Var.o != null && ym8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = oq4Var.m.getBitmap();
                        if (bitmap != null) {
                            oq4Var.o.setImageBitmap(bitmap);
                            oq4Var.o.setVisibility(0);
                            oq4Var.m.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        tg4.g(th, true);
                    }
                }
            }
        }
        yv7.e().k(yv7.l1, Integer.valueOf(TLObject.FLAG_12));
        org.telegram.messenger.a.x = true;
        Utilities.d.b(new wx0(this.S, (byte) 5));
        h0();
        this.s0.M();
        if (nm.S1()) {
            ActionBarLayout actionBarLayout = this.u0;
            if (actionBarLayout != null) {
                actionBarLayout.M();
            }
            ActionBarLayout actionBarLayout2 = this.t0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.M();
            }
        }
        c88 c88Var = this.C0;
        if (c88Var != null) {
            c88Var.b.k();
        }
        ArrayList arrayList2 = this.D0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((a88) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            if (s0.n2 != null) {
                s0.A(false, false);
            } else {
                ccf ccfVar = s0.J2;
                if (ccfVar != null && s0.c3) {
                    ccfVar.r0(nm.J1(s0.H));
                }
            }
        }
        xjb xjbVar = xjb.K2;
        if (xjbVar != null) {
            xjbVar.u(false);
            njb njbVar = xjbVar.g1;
            if (njbVar != null) {
                njbVar.f.u();
            }
            mjb mjbVar = xjbVar.b1;
            if (mjbVar != null) {
                mjbVar.x(0, true);
            }
        }
        eif.a(this);
        lhf lhfVar = lhf.p1;
        if (lhfVar != null) {
            boolean isInteractive = ((PowerManager) lhfVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(lhfVar.b);
            boolean z = canDrawOverlays || ruh.a(lhfVar.b);
            if (lhfVar.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = lhf.p1.x0.getMeasuredHeight();
                lhf lhfVar2 = lhf.p1;
                eif.f(lhfVar2.b, lhfVar2.a, lhfVar2.x0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = lhf.p1.u0;
                if (windowInsets != null) {
                    eif.Z = windowInsets.getSystemWindowInsetTop();
                    lhf.p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (lhfVar.q0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (eif.d() != null) {
                eif.d().e();
            }
        } else if (eif.d() != null) {
            eif.d().e();
        }
        HashMap hashMap = oxa.n;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                nxa nxaVar = ((oxa) it.next()).f;
                if (nxaVar != null) {
                    nxaVar.b = true;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r7.f != null) goto L10;
     */
    @Override // ls2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        xm8 xm8Var;
        View view;
        xm8 xm8Var2;
        super.onPictureInPictureModeChanged(z, configuration);
        epb epbVar = (epb) we3.b().e;
        if (epbVar.f == null) {
            if (z && (xm8Var2 = epbVar.e) != null) {
                epbVar.i(xm8Var2);
            }
        }
        if (z) {
            we3.e("system: complete enter");
            epbVar.i = true;
            if (epbVar.o && (xm8Var = epbVar.f) != null && (view = epbVar.h) != null) {
                xm8Var.a.F(view);
            }
            if (epbVar.o) {
                epbVar.o = false;
                xm8 xm8Var3 = epbVar.f;
                if (xm8Var3 != null && Build.VERSION.SDK_INT >= 26) {
                    epbVar.a(xm8Var3);
                }
            }
            z86 z86Var = epbVar.d;
            if (z86Var != null) {
                z86Var.b(true);
            }
            View view2 = epbVar.h;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            hpb hpbVar = epbVar.c;
            if (hpbVar != null) {
                hpbVar.requestLayout();
            }
        } else if (epbVar.a.a) {
            epbVar.d();
        } else {
            we3.e("system: closed by the user");
            epbVar.i = false;
            epbVar.o = false;
            z86 z86Var2 = epbVar.d;
            if (z86Var2 != null) {
                z86Var2.b(false);
            }
            xm8 xm8Var4 = epbVar.f;
            if (xm8Var4 != null) {
                xm8Var4.b();
            }
        }
        if (z || this.x1) {
            return;
        }
        if (PhotoViewer.p9 != null) {
            PhotoViewer.p9.L();
        }
        if (PhotoViewer.D0()) {
            PhotoViewer.s0().A(false, false);
        }
    }

    @Override // android.app.Activity
    public final boolean onPictureInPictureRequested() {
        ((epb) we3.b().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((epb) we3.b().e).f(pictureInPictureUiState);
    }

    @Override // cu4, ls2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z = false;
        z = false;
        byte b = 1;
        if (i == 240) {
            int i2 = this.q1;
            if (i2 >= 0) {
                eta n = eta.n(i2);
                if (iArr.length > 0 && iArr[0] == 0) {
                    z = true;
                }
                Utilities.d.b(new dc8((Object) n, z, (byte) 10));
                this.q1 = -1;
                return;
            }
            return;
        }
        if (v(i, strArr, iArr)) {
            org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
            if (this.s0.getFragmentStack().size() != 0) {
                this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            if (nm.S1()) {
                if (this.u0.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
                if (this.t0.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
            }
            lhf.h(iArr, i);
            xjb xjbVar = xjb.K2;
            if (xjbVar != null) {
                x73 x73Var = xjbVar.a;
                Activity activity = xjbVar.b;
                boolean z2 = iArr != null && iArr.length == 1 && iArr[0] == 0;
                if (i == 111) {
                    xjbVar.w2 = !z2;
                    if (z2 && xjbVar.j0 == 0) {
                        xjbVar.E0.setCameraThumb(null);
                        if (CameraController.getInstance().isCameraInitied()) {
                            xjbVar.q();
                        } else {
                            CameraController.getInstance().initCamera(new gib(xjbVar, z ? (byte) 1 : (byte) 0));
                        }
                    }
                } else if (i == 114) {
                    if (z2) {
                        MediaController.M();
                        xjbVar.d(true);
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, x73Var, activity);
                        int i3 = aje.F5;
                        alertDialog$Builder.l(R.raw.permission_request_folder, 72, aje.v0(null, i3, false), null);
                        alertDialog$Builder.m(i3, null);
                        alertDialog$Builder.a.X = nm.X2(ki6.M0(2131746864, null));
                        alertDialog$Builder.j(ki6.M0(2131746865, null), new nib(xjbVar, b));
                        alertDialog$Builder.g(ki6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                    }
                } else if (i == 112) {
                    if (!z2) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, x73Var, activity);
                        int i4 = aje.F5;
                        alertDialog$Builder2.l(R.raw.permission_request_camera, 72, aje.v0(null, i4, false), null);
                        alertDialog$Builder2.m(i4, null);
                        alertDialog$Builder2.a.X = nm.X2(ki6.M0(2131746874, null));
                        alertDialog$Builder2.j(ki6.M0(2131746865, null), new nib(xjbVar, (byte) 3));
                        alertDialog$Builder2.g(ki6.M0(2131751695, null), null);
                        alertDialog$Builder2.a.show();
                    }
                } else if (i == 115) {
                    if (z2) {
                        k23 k23Var = xjbVar.C2;
                        if (k23Var != null) {
                            k23Var.run();
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, x73Var, activity);
                        int i5 = aje.F5;
                        alertDialog$Builder3.l(R.raw.permission_request_folder, 72, aje.v0(null, i5, false), null);
                        alertDialog$Builder3.m(i5, null);
                        alertDialog$Builder3.a.X = nm.X2(ki6.M0(2131746878, null));
                        alertDialog$Builder3.j(ki6.M0(2131746865, null), new nib(xjbVar, (byte) 6));
                        alertDialog$Builder3.g(ki6.M0(2131751695, null), null);
                        alertDialog$Builder3.a.show();
                    }
                    xjbVar.C2 = null;
                }
            }
            yv7.e().k(yv7.m5, Integer.valueOf(i), strArr, iArr);
            if (this.e1.get(i, -1) >= 0) {
                int i6 = this.e1.get(i, -1);
                this.e1.delete(i);
                yv7.e().k(yv7.x5, Integer.valueOf(i6));
            }
            yv7.e().k(yv7.y5, Integer.valueOf(i), strArr, iArr);
        }
    }

    @Override // cu4, android.app.Activity
    public final void onResume() {
        si9 si9Var;
        LaunchActivity launchActivity;
        super.onResume();
        byte b = 0;
        fyf.q(false);
        M1 = true;
        we3 b2 = we3.b();
        ArrayList arrayList = (ArrayList) b2.c;
        ArrayList arrayList2 = (ArrayList) b2.d;
        if (this == ((LaunchActivity) b2.f)) {
            b2.b = true;
            epb epbVar = (epb) b2.e;
            if (epbVar.f != null && (launchActivity = epbVar.b) != null && !nm.J1(launchActivity)) {
                epbVar.d();
            }
            for (int i = 0; i < arrayList.size(); i++) {
                xm8 xm8Var = (xm8) arrayList.get(i);
                oq4 oq4Var = xm8Var.e;
                if (oq4Var != null && xm8Var.c == 1 && oq4Var.i && !oq4Var.O) {
                    if ((!oq4Var.d && oq4Var.b.u() && Settings.canDrawOverlays(oq4Var.c)) != oq4Var.h) {
                        oq4Var.m();
                        oq4Var.a();
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
            }
            b2.d();
        }
        byte b3 = 3;
        if (aje.o == 3) {
            aje.B(false);
        }
        ek6[] ek6VarArr = ek6.S;
        int i3 = 0;
        while (true) {
            if (i3 >= 4) {
                break;
            }
            if (b6f.h(i3).o() && !ek6.f(i3).M.isEmpty()) {
                ek6.q();
                break;
            }
            i3++;
        }
        I(true);
        yv7.e().k(yv7.m1, Integer.valueOf(TLObject.FLAG_12));
        MediaController x = MediaController.x();
        ViewGroup view = this.s0.getView();
        this.y1 = view;
        x.O0 = view;
        org.telegram.messenger.a.x = false;
        gj7.w1(this.S).o5(null);
        J0();
        Utilities.d.b(new wq3((byte) 19));
        D(0);
        rz4 rz4Var = rz4.n;
        if (rz4Var != null) {
            h01 h01Var = rz4Var.l;
            if (rz4Var.e) {
                nm.r(rz4Var.k);
                int i4 = (rz4Var.i || h01Var.a >= 0) ? 1 : 0;
                h01Var.a = -1L;
                rz4Var.i = false;
                rz4Var.d(i4, 0);
            }
        }
        i0();
        c88 c88Var = this.C0;
        if (c88Var == null || c88Var.b.getVisibility() != 0) {
            this.s0.N();
            if (nm.S1()) {
                ActionBarLayout actionBarLayout = this.u0;
                if (actionBarLayout != null) {
                    actionBarLayout.N();
                }
                ActionBarLayout actionBarLayout2 = this.t0;
                if (actionBarLayout2 != null) {
                    actionBarLayout2.N();
                }
            }
        } else {
            this.s0.m();
            if (nm.S1()) {
                ActionBarLayout actionBarLayout3 = this.u0;
                if (actionBarLayout3 != null) {
                    actionBarLayout3.m();
                }
                ActionBarLayout actionBarLayout4 = this.t0;
                if (actionBarLayout4 != null) {
                    actionBarLayout4.m();
                }
            }
            this.C0.b.l();
            ArrayList arrayList4 = this.D0;
            int size2 = arrayList4.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList4.get(i5);
                i5++;
                ((a88) obj2).l();
            }
        }
        ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        R0();
        byte b4 = 9;
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            jl8 jl8Var = s0.i0;
            if (jl8Var != null) {
                jl8Var.invalidate();
                nm.i3(new sk7(s0, b, b4), 100L);
            }
            ccf ccfVar = s0.J2;
            if (ccfVar != null) {
                ccfVar.o0(ccfVar.S() + 1);
                if (s0.c3) {
                    s0.J2.r0(true);
                }
            }
            rk8 rk8Var = s0.P1;
            if (rk8Var != null && (si9Var = rk8Var.A0.d) != null) {
                si9Var.postRunnable(si9Var.x);
            }
        }
        xjb xjbVar = xjb.K2;
        if (xjbVar != null) {
            xjbVar.P();
        }
        G();
        if (b6f.h(b6f.w0).d0 != null) {
            int i6 = b6f.w0;
            N0(i6, b6f.h(i6).d0);
        } else {
            o8d o8dVar = fna.f1;
            if (o8dVar != null && o8dVar.can_not_skip) {
                int i7 = b6f.w0;
                if (this.F0 == null) {
                    tm0 tm0Var = new tm0(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = aje.X5;
                    tm0Var.x = new GradientDrawable(orientation, new int[]{aje.v0(null, i8, false), 0});
                    tm0Var.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{aje.v0(null, i8, false), 0});
                    cke.h(i8, null, tm0Var);
                    int i9 = (int) (nm.m / nm.p);
                    FrameLayout frameLayout = new FrameLayout(this);
                    tm0Var.addView(frameLayout, new FrameLayout.LayoutParams(-1, nm.M(176.0f) + nm.m));
                    sa9 sa9Var = new sa9(this);
                    sa9Var.f(R.raw.qr_code_logo, yv7.s1, yv7.s1, null);
                    sa9Var.d();
                    sa9Var.getAnimatedDrawable().G(1);
                    sa9Var.setScaleType(ImageView.ScaleType.CENTER);
                    sa9Var.setPadding(0, 0, 0, nm.M(14.0f));
                    frameLayout.addView(sa9Var, nqh.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    sa9Var.setOnClickListener(new sm0(tm0Var));
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    tm0Var.f = scrollView;
                    nm.z3(scrollView, aje.v0(null, aje.m8, false));
                    scrollView.setPadding(0, nm.M(16.0f), 0, nm.M(16.0f));
                    scrollView.setClipToPadding(false);
                    tm0Var.addView(scrollView, nqh.d(-1, -1.0f, 51, 27.0f, i9 + yv7.H2, 27.0f, 130.0f));
                    scrollView.addView(frameLayout2);
                    TextView textView = new TextView(this);
                    int i10 = aje.A6;
                    cke.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(nm.o());
                    textView.setText(ki6.M0(2131743265, null));
                    frameLayout2.addView(textView, nqh.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    tm0Var.a = textView2;
                    cke.X(textView2, i10, null);
                    cke.G(textView2, aje.D6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new jm(b));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                    frameLayout2.addView(textView2, nqh.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    ie ieVar = new ie(this, b3);
                    tm0Var.d = ieVar;
                    ieVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    ieVar.setBackgroundDrawable(sie.f(aje.xi, 4.0f));
                    ieVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    tm0Var.addView(ieVar, nqh.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    ieVar.setOnClickListener(new sm0(tm0Var, this));
                    TextView textView3 = new TextView(this);
                    tm0Var.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(nm.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    ieVar.addView(textView3, nqh.e(-2, -2, 17));
                    ie ieVar2 = new ie((byte) 4, (Context) this, (Object) tm0Var);
                    tm0Var.c = ieVar2;
                    ieVar2.setWillNotDraw(false);
                    ieVar2.setAlpha(0.0f);
                    ieVar2.setScaleX(0.1f);
                    ieVar2.setScaleY(0.1f);
                    ieVar2.setVisibility(4);
                    ua9 ua9Var = new ua9(ieVar2);
                    tm0Var.e = ua9Var;
                    ua9Var.d(null, true, false);
                    ua9Var.o = -1;
                    ieVar.addView(ieVar2, nqh.e(36, 36, 17));
                    this.F0 = tm0Var;
                    this.B0.addView(tm0Var, nqh.c(-1.0f, -1));
                }
                tm0 tm0Var2 = this.F0;
                tm0Var2.w = 0;
                tm0Var2.n = o8dVar;
                tm0Var2.s = i7;
                TLRPC.Document document = o8dVar.document;
                if (document instanceof TLRPC.TL_document) {
                    tm0Var2.r = og4.t(null, document);
                }
                if (tm0Var2.getVisibility() != 0) {
                    tm0Var2.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(o8dVar.text);
                xa7.b(spannableStringBuilder, o8dVar.entities, false, false, false, false, 0);
                tm0Var2.a.setText(spannableStringBuilder);
                boolean z = o8dVar.document instanceof TLRPC.TL_document;
                TextView textView4 = tm0Var2.b;
                if (z) {
                    textView4.setText(ki6.M0(2131743271, null).concat(String.format(Locale.US, " (%1$s)", nm.j0(o8dVar.document.size, false, false))));
                } else {
                    textView4.setText(ki6.M0(2131743271, null));
                }
                yv7.f(tm0Var2.s).b(tm0Var2, yv7.a2);
                yv7.f(tm0Var2.s).b(tm0Var2, yv7.b2);
                yv7.f(tm0Var2.s).b(tm0Var2, yv7.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.J = Settings.canDrawOverlays(this);
        eif.a(this);
        lhf lhfVar = lhf.p1;
        if (lhfVar != null) {
            if (eif.d() != null) {
                eif.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                lhfVar.y();
            } else if (VoIPService.getSharedState() == null) {
                lhfVar.x0.b();
            }
            lhfVar.M0 = ((KeyguardManager) lhfVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (eif.d() != null) {
                eif.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (eif.d() != null) {
            eif.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        a0();
        HashMap hashMap = oxa.n;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                nxa nxaVar = ((oxa) it.next()).f;
                if (nxaVar != null) {
                    nxaVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ju juVar = P1;
        if (juVar != null) {
            juVar.run();
            P1 = null;
        }
        gj7 w1 = gj7.w1(this.S);
        if (w1.A3.contains("SETUP_LOGIN_EMAIL") || w1.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            Utilities.d.b(new yg7(gj7.w1(this.S), (byte) 9));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a1 A[Catch: Exception -> 0x012f, TRY_LEAVE, TryCatch #0 {Exception -> 0x012f, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x000e, B:9:0x0018, B:11:0x00a1, B:15:0x00af, B:17:0x00be, B:19:0x00c2, B:20:0x012b, B:24:0x00cc, B:27:0x00d2, B:28:0x00db, B:30:0x00df, B:31:0x00e5, B:33:0x00e9, B:35:0x00f2, B:36:0x00f8, B:39:0x0102, B:40:0x010b, B:43:0x0111, B:45:0x0119, B:46:0x0122, B:48:0x0126, B:50:0x0030, B:52:0x0034, B:54:0x003e, B:55:0x0056, B:57:0x0062, B:59:0x007a, B:61:0x0086), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // ls2, ks2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSaveInstanceState(Bundle bundle) {
        org.telegram.ui.ActionBar.e eVar;
        try {
            super.onSaveInstanceState(bundle);
            if (nm.S1()) {
                ActionBarLayout actionBarLayout = this.t0;
                if (actionBarLayout == null || actionBarLayout.getFragmentStack().isEmpty()) {
                    ActionBarLayout actionBarLayout2 = this.u0;
                    if (actionBarLayout2 == null || actionBarLayout2.getFragmentStack().isEmpty()) {
                        if (!this.s0.getFragmentStack().isEmpty()) {
                            eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
                        }
                        eVar = null;
                    } else {
                        eVar = this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1);
                    }
                } else {
                    eVar = this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1);
                }
                if (eVar != null) {
                    Bundle arguments = eVar.getArguments();
                    if ((eVar instanceof yv1) && arguments != null) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "chat");
                        yv1 yv1Var = (yv1) eVar;
                        if (yv1Var.B4 && yv1Var.k4 == 0) {
                            bundle.putLong("topic_id", yv1Var.b());
                        }
                    } else if ((eVar instanceof nj5) && arguments != null) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "group");
                    } else if (eVar instanceof WallpapersListActivity) {
                        bundle.putString("fragment", "wallpapers");
                    } else if (eVar instanceof ProfileActivity) {
                        ProfileActivity profileActivity = (ProfileActivity) eVar;
                        if (profileActivity.N2()) {
                            bundle.putString("fragment", "settings");
                        } else if (profileActivity.i1 != 0 && arguments != null) {
                            bundle.putBundle("args", arguments);
                            bundle.putString("fragment", "chat_profile");
                        }
                    } else if ((eVar instanceof uj1) && arguments != null && arguments.getInt("step") == 0) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "channel");
                    } else if (eVar instanceof zja) {
                        bundle.putString("fragment", "settings2");
                    }
                    eVar.saveSelfArgs(bundle);
                    return;
                }
                return;
            }
            if (!this.s0.getFragmentStack().isEmpty()) {
                eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
                if (eVar != null) {
                }
            }
            eVar = null;
            if (eVar != null) {
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r1 != null) goto L31;
     */
    @Override // cu4, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStart() {
        oq4 oq4Var;
        ym8 ym8Var;
        super.onStart();
        this.x1 = true;
        we3 b = we3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.a = true;
            for (int i = 0; i < arrayList.size(); i++) {
                xm8 xm8Var = (xm8) arrayList.get(i);
                if (xm8Var.c == 1 && (oq4Var = xm8Var.e) != null && !oq4Var.h && (ym8Var = oq4Var.m) != null) {
                    ym8Var.post(new mj4(oq4Var, ym8Var, (byte) 15));
                }
            }
        }
        WeakReference weakReference = e21.e;
        Activity activity = weakReference == null ? null : (Activity) weakReference.get();
        if (activity != null && activity != this) {
            e21.z(activity);
        }
        if (e21.b == null) {
            e21.e = new WeakReference(this);
            try {
                if (TextUtils.isEmpty(e21.d)) {
                    String a = zfh.a(this);
                    e21.d = a;
                }
                c21 c21Var = new c21();
                cha chaVar = new cha();
                chaVar.b = new WeakReference(c21Var);
                e21.c = chaVar;
                String str = e21.d;
                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                if (!TextUtils.isEmpty(str)) {
                    intent.setPackage(str);
                }
                if (!bindService(intent, chaVar, 33)) {
                    e21.c = null;
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        org.telegram.messenger.a.y = false;
        rh5.k(this);
        mg5 mg5Var = mg5.r5;
        if (mg5Var != null) {
            mg5Var.j1();
        }
        kz9 kz9Var = kz9.T0;
        if (kz9Var != null) {
            kz9Var.L0 = false;
            kz9Var.v();
        }
    }

    @Override // cu4, android.app.Activity
    public final void onStop() {
        oq4 oq4Var;
        super.onStop();
        ib5 ib5Var = zmh.b;
        if (ib5Var != null && ib5Var.e == this && Build.VERSION.SDK_INT < 30) {
            ib5 ib5Var2 = zmh.b;
            if (!ib5Var2.f) {
                ib5Var2.c("AUTH_CANCELED");
                zmh.b.e();
            }
        }
        this.x1 = false;
        we3 b = we3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.a = false;
            ((epb) b.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                xm8 xm8Var = (xm8) arrayList.get(i);
                byte b2 = xm8Var.c;
                um8 um8Var = xm8Var.a;
                if (b2 == 1 && (oq4Var = xm8Var.e) != null && !oq4Var.h && um8Var.j0()) {
                    um8Var.b();
                    xm8Var.e();
                }
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().h1();
        }
        e21.z(this);
        org.telegram.messenger.a.y = true;
        rh5.k(this);
        mg5 mg5Var = mg5.r5;
        if (mg5Var != null) {
            mg5Var.i1();
        }
        kz9 kz9Var = kz9.T0;
        if (kz9Var != null) {
            kz9Var.L0 = true;
            kz9Var.v();
        }
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.k1 = false;
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        ((epb) we3.b().e).g();
        ArrayList arrayList = this.d1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        ActionBarLayout actionBarLayout = this.s0;
        if (actionBarLayout != null) {
            if (!actionBarLayout.Y0.isEmpty()) {
                ((org.telegram.ui.ActionBar.e) mq1.n(1, actionBarLayout.Y0)).onUserLeaveHint();
            }
            k6 k6Var = actionBarLayout.K;
            if (k6Var != null) {
                k6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(int i, String str, String str2, d21 d21Var) {
        if (d21Var != null) {
            d21Var.d();
        }
        gj7 w1 = gj7.w1(i);
        w1.e2().a(str, null, new i86((byte) 0, i, this, w1, d21Var, str2));
    }

    public final void q0(long[] jArr, boolean z) {
        boolean z2;
        leb a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i >= jArr2.length) {
                z2 = true;
                break;
            }
            qzc b2 = gj7.w1(this.S).b2(Long.valueOf(jArr2[i]));
            if (b2 != null && !b2.stories_hidden) {
                z2 = false;
                break;
            }
            i++;
        }
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            deb S1 = gj7.w1(this.S).S1();
            ArrayList arrayList = new ArrayList(z2 ? S1.h : S1.g);
            boolean z3 = z2;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (!z3) {
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < jArr2.length; i2++) {
                    qzc b22 = gj7.w1(this.S).b2(Long.valueOf(jArr2[i2]));
                    if (b22 == null || !b22.stories_hidden) {
                        arrayList4.add(Long.valueOf(jArr2[i2]));
                    }
                }
                Object[] array = arrayList4.toArray();
                int length = array.length;
                long[] jArr3 = new long[length];
                for (int i3 = 0; i3 < length; i3++) {
                    Object obj = array[i3];
                    obj.getClass();
                    jArr3[i3] = ((Number) obj).longValue();
                }
                jArr2 = jArr3;
            }
            int i4 = 0;
            if (z) {
                while (i4 < jArr2.length) {
                    i4 = fhg.f(i4, 1, jArr2[i4], arrayList3);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = fhg.f(i4, 1, jArr2[i4], arrayList2);
                }
            }
            if (!arrayList3.isEmpty() && z) {
                gj7 w1 = gj7.w1(this.S);
                int[] iArr = {arrayList3.size()};
                oz5 oz5Var = new oz5((Object) this, (Object) iArr, (Object) jArr2, (byte) 10);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    long longValue = ((Long) arrayList3.get(i5)).longValue();
                    kae kaeVar = new kae();
                    p5c n1 = w1.n1(longValue);
                    kaeVar.peer = n1;
                    if (n1 instanceof x5c) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.S).sendRequest(kaeVar, new xe7((Object) w1, longValue, (Object) oz5Var, (byte) 3));
                    }
                }
                return;
            }
            long e = b6f.h(this.S).e();
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                long n = fj3.n(((nic) arrayList.get(i6)).peer);
                if (n != e && !arrayList2.contains(Long.valueOf(n)) && S1.K(n)) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            if (R instanceof zm3) {
                try {
                    a = leb.a(((zm3) R).I0.h);
                } catch (Exception unused) {
                }
                leb lebVar = a;
                R.getOrCreateStoryViewer().z();
                R.getOrCreateStoryViewer().K(this, null, arrayList2, 0, null, null, lebVar, false);
            }
            a = null;
            leb lebVar2 = a;
            R.getOrCreateStoryViewer().z();
            R.getOrCreateStoryViewer().K(this, null, arrayList2, 0, null, null, lebVar2, false);
        }
    }

    public final void r0(int i, long j, boolean z) {
        TL_stories.StoryItem storyItem;
        wdb wdbVar;
        wdb z2;
        xa7 f;
        xa7 f2;
        TL_stories.StoryItem storyItem2;
        deb S1 = gj7.w1(this.S).S1();
        nic x = S1.x(j);
        leb lebVar = null;
        if (x != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= x.stories.size()) {
                    storyItem2 = null;
                    break;
                } else {
                    if (x.stories.get(i2).id == i) {
                        storyItem2 = x.stories.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (storyItem2 != null) {
                storyItem2.dialogId = j;
                org.telegram.ui.ActionBar.e R = R();
                if (R != null) {
                    if (R instanceof zm3) {
                        try {
                            lebVar = leb.a(((zm3) R).I0.h);
                        } catch (Exception unused) {
                        }
                    }
                    leb lebVar2 = lebVar;
                    R.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem2.dialogId));
                    if (z) {
                        R.getOrCreateStoryViewer().z1 = true;
                    }
                    R.getOrCreateStoryViewer().K(this, storyItem2, arrayList, 0, null, x, lebVar2, false);
                    return;
                }
                return;
            }
            storyItem = storyItem2;
        } else {
            storyItem = null;
        }
        if (storyItem == null) {
            wdb z3 = S1.z(0, -1, j, true);
            if (z3 == null || (f2 = z3.f(i)) == null) {
                z3 = null;
            } else {
                storyItem = f2.l;
            }
            if (storyItem != null || (z2 = S1.z(1, -1, j, true)) == null || (f = z2.f(i)) == null) {
                wdbVar = z3;
            } else {
                storyItem = f.l;
                wdbVar = z2;
            }
            if (storyItem != null && wdbVar != null) {
                storyItem.dialogId = j;
                org.telegram.ui.ActionBar.e R2 = R();
                if (R2 == null) {
                    return;
                }
                if (R2 instanceof zm3) {
                    try {
                        lebVar = leb.a(((zm3) R2).I0.h);
                    } catch (Exception unused2) {
                    }
                }
                leb lebVar3 = lebVar;
                R2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(storyItem.dialogId));
                if (z) {
                    R2.getOrCreateStoryViewer().z1 = true;
                }
                R2.getOrCreateStoryViewer().K(this, storyItem, arrayList2, 0, wdbVar, null, lebVar3, false);
                return;
            }
        }
        nae naeVar = new nae();
        naeVar.peer = gj7.w1(this.S).n1(j);
        naeVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.S).sendRequest(naeVar, new g86(this, i, j, z));
    }

    public final void s0(TLRPC.TL_theme tL_theme, w1d w1dVar, zie zieVar) {
        int i = zieVar.j0;
        yie d = zieVar.d(tL_theme, this.S, 0);
        zieVar.d0 = zieVar.c0;
        zieVar.u(d.a);
        d.s = w1dVar;
        u0(new ple(zieVar, i != zieVar.j0, 0, false, false));
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i) {
        nm.g = -10;
        nm.h = -10;
        nm.i = null;
        super.setRequestedOrientation(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06c0 A[LOOP:4: B:211:0x06b8->B:213:0x06c0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04bd  */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v23, types: [android.net.Uri, java.lang.CharSequence, java.lang.String, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v24 */
    @Override // tm3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(zm3 zm3Var, ArrayList arrayList, final CharSequence charSequence, boolean z, boolean z2, int i, final int i2, uue uueVar) {
        yv1 yv1Var;
        final yv1 yv1Var2;
        CharSequence charSequence2;
        boolean z3;
        xa7 xa7Var;
        yv1 yv1Var3;
        long j;
        long j2;
        j5 j5Var;
        int i3;
        boolean z4;
        boolean z5;
        boolean z6;
        CharSequence charSequence3;
        CharSequence charSequence4;
        CharSequence charSequence5;
        int size;
        ArrayList arrayList2;
        int i4;
        CharSequence charSequence6;
        LaunchActivity launchActivity;
        int i5;
        ArrayList arrayList3;
        LaunchActivity launchActivity2;
        CharSequence charSequence7;
        int i6;
        boolean z7;
        boolean z8;
        CharSequence charSequence8;
        CharSequence charSequence9;
        CharSequence charSequence10;
        boolean z9;
        ArrayList arrayList4;
        TLRPC.Message message;
        String str;
        LaunchActivity launchActivity3;
        ?? r10;
        final LaunchActivity launchActivity4 = this;
        final ArrayList arrayList5 = arrayList;
        final int currentAccount = zm3Var != null ? zm3Var.getCurrentAccount() : launchActivity4.S;
        Uri uri = launchActivity4.b0;
        boolean z10 = true;
        boolean z11 = false;
        if (uri != null) {
            ArrayList arrayList6 = launchActivity4.a0 != null ? new ArrayList(launchActivity4.a0) : null;
            ze zeVar = new ze(3, null, launchActivity4);
            vfa.B(currentAccount).P(((wl7) arrayList5.get(0)).a, launchActivity4.b0, launchActivity4.a0, new b86(launchActivity4, currentAccount, zm3Var, z, arrayList6, uri, zeVar));
            try {
                zeVar.r(300L);
            } catch (Exception unused) {
            }
            launchActivity3 = launchActivity4;
            r10 = 0;
        } else {
            zm3 zm3Var2 = zm3Var;
            final boolean z12 = zm3Var2 == null || zm3Var2.O2 || z2;
            int i7 = i != 0 ? i : zm3Var2 == null ? 0 : zm3Var2.P2;
            boolean z13 = zm3Var2 != null && zm3Var2.R2;
            if (arrayList5.size() <= 1) {
                long j3 = ((wl7) arrayList5.get(0)).a;
                Bundle m = du2.m("scrollToTopOnResume", true);
                if (!nm.S1()) {
                    yv7.f(currentAccount).k(yv7.s, new Object[0]);
                }
                if (fj3.B(j3)) {
                    m.putInt("enc_id", (int) (j3 & 4294967295L));
                } else if (fj3.D(j3)) {
                    m.putLong("user_id", j3);
                } else {
                    m.putLong("chat_id", -j3);
                }
                if (gj7.w1(currentAccount).C(m, zm3Var2, null, null)) {
                    yv1 yv1Var4 = new yv1(m);
                    kt4.a(yv1Var4, (wl7) arrayList5.get(0));
                    yv1Var = yv1Var4;
                }
                return false;
            }
            yv1Var = null;
            ArrayList arrayList7 = launchActivity4.e0;
            int size2 = arrayList7 != null ? arrayList7.size() : 0;
            if (launchActivity4.V != null) {
                size2++;
            }
            if (launchActivity4.W != null) {
                size2++;
            }
            ArrayList arrayList8 = launchActivity4.Y;
            if (arrayList8 != null) {
                size2 += arrayList8.size();
            }
            ArrayList arrayList9 = launchActivity4.Z;
            if (arrayList9 != null) {
                size2 += arrayList9.size();
            }
            ArrayList arrayList10 = launchActivity4.a0;
            if (arrayList10 != null) {
                size2 += arrayList10.size();
            }
            if (launchActivity4.V == null && launchActivity4.W == null && launchActivity4.Y == null && launchActivity4.Z == null && launchActivity4.a0 == null && launchActivity4.X != null) {
                size2++;
            }
            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                if (qk.h(launchActivity4, launchActivity4.S, ((wl7) arrayList5.get(i8)).a, size2 > 1)) {
                    return false;
                }
            }
            if (uueVar != null) {
                uueVar.removeSelfFromStack();
            }
            ArrayList arrayList11 = launchActivity4.e0;
            if (arrayList11 != null && arrayList11.size() == 1) {
                ArrayList arrayList12 = launchActivity4.h0;
                if (!arrayList12.isEmpty()) {
                    zf8 zf8Var = new zf8((org.telegram.ui.ActionBar.e) h50.g(1, arrayList12), null, null, launchActivity4.f0, null, null, null, null, null);
                    yv1Var2 = yv1Var;
                    final int i9 = i7;
                    zf8Var.D1 = new z32() { // from class: c86
                        @Override // z32
                        public final void R0(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z14, int i10, long j4) {
                            xa7 xa7Var2;
                            TLRPC.TL_forumTopic g;
                            TLRPC.Message message2;
                            String str2 = LaunchActivity.I1;
                            yv1 yv1Var5 = yv1Var2;
                            if (yv1Var5 != null) {
                                ((ActionBarLayout) LaunchActivity.this.O()).U(yv1Var5, true, false);
                            }
                            j5 a = j5.a(b6f.w0);
                            int i11 = a.a;
                            int i12 = 0;
                            while (true) {
                                ArrayList arrayList13 = arrayList5;
                                if (i12 >= arrayList13.size()) {
                                    return;
                                }
                                long j5 = ((wl7) arrayList13.get(i12)).a;
                                long j6 = ((wl7) arrayList13.get(i12)).b;
                                if (j6 == 0 || (g = gj7.w1(i11).m4.g(-j5, j6)) == null || (message2 = g.topicStartMessage) == null) {
                                    xa7Var2 = null;
                                } else {
                                    xa7Var2 = new xa7(i11, message2, false, false);
                                    xa7Var2.p = true;
                                }
                                xa7 xa7Var3 = xa7Var2;
                                int i13 = i9;
                                int i14 = i10 != 0 ? i10 : i13;
                                int i15 = i2;
                                tfa b = tfa.b(tL_userContact_old2, j5, xa7Var3, xa7Var3, null, null, z14, i14, i15);
                                CharSequence charSequence11 = charSequence;
                                if (TextUtils.isEmpty(charSequence11)) {
                                    b.Q = 0L;
                                }
                                b.L = false;
                                vfa.B(currentAccount).q0(b);
                                if (!TextUtils.isEmpty(charSequence11)) {
                                    vfa.Z(a, charSequence11, j5, 0L, z12, i10 != 0 ? i10 : i13, i15);
                                }
                                i12++;
                            }
                        }

                        @Override // z32
                        public final void p0(ArrayList arrayList13, String str2, boolean z14, int i10, long j4, boolean z15) {
                        }
                    };
                    ((org.telegram.ui.ActionBar.e) h50.g(1, arrayList12)).showDialog(zf8Var);
                    launchActivity3 = launchActivity4;
                    yv1 yv1Var5 = yv1Var2;
                    if (zm3Var != null && yv1Var5 == null && !z10) {
                        zm3Var.finishFragment();
                    }
                    r10 = 0;
                }
            }
            yv1Var2 = yv1Var;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence2 = charSequence;
            } else {
                launchActivity4.X = charSequence;
                charSequence2 = null;
            }
            Object[] objArr = zm3Var2 != null && zm3Var2.G3();
            if (objArr != false) {
                ArrayList arrayList13 = zm3Var2.I2;
                ArrayList arrayList14 = new ArrayList();
                if (arrayList13 != null) {
                    int size3 = arrayList13.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj = arrayList13.get(i10);
                        i10++;
                        uu6 uu6Var = (uu6) obj;
                        ufa ufaVar = new ufa();
                        boolean z14 = uu6Var.b;
                        if (z14 || (str = uu6Var.h) == null) {
                            String str2 = uu6Var.I;
                            if (str2 != null) {
                                ufaVar.c = str2;
                            }
                        } else {
                            ufaVar.c = str;
                        }
                        ufaVar.e = uu6Var.c;
                        ufaVar.f = uu6Var.g;
                        ufaVar.o = z14;
                        ufaVar.p = uu6Var.d();
                        ufaVar.q = uu6Var.i();
                        boolean z15 = z11;
                        ufaVar.z = uu6Var.m;
                        ufaVar.A = uu6Var.P;
                        CharSequence charSequence11 = uu6Var.a;
                        ufaVar.d = charSequence11 != null ? charSequence11.toString() : null;
                        ufaVar.i = uu6Var.n;
                        ufaVar.j = uu6Var.r;
                        ufaVar.h = uu6Var.x;
                        ufaVar.k = uu6Var.s;
                        ufaVar.r = uu6Var.L;
                        ufaVar.x = uu6Var.c();
                        arrayList14.add(ufaVar);
                        z11 = z15;
                    }
                }
                boolean z16 = z11;
                launchActivity4.Y = arrayList14;
                if (!arrayList14.isEmpty()) {
                    CharSequence charSequence12 = launchActivity4.X;
                    if (charSequence12 == null) {
                        charSequence12 = "";
                    }
                    CharSequence[] charSequenceArr = new CharSequence[1];
                    charSequenceArr[z16 ? 1 : 0] = charSequence12;
                    ArrayList Z = sy6.e0(launchActivity4.S).Z(charSequenceArr, z16, true);
                    CharSequence charSequence13 = charSequenceArr[z16 ? 1 : 0];
                    String charSequence14 = charSequence13 == null ? null : charSequence13.toString();
                    for (int i11 = 0; i11 < launchActivity4.Y.size(); i11++) {
                        ufa ufaVar2 = (ufa) launchActivity4.Y.get(i11);
                        if (i11 == 0) {
                            ufaVar2.d = charSequence14;
                            ufaVar2.i = Z;
                        } else {
                            ufaVar2.d = null;
                            ufaVar2.i = null;
                        }
                    }
                }
                launchActivity4.V = null;
                launchActivity4.X = null;
            }
            boolean z17 = false;
            CharSequence charSequence15 = null;
            int i12 = 0;
            while (i12 < arrayList5.size()) {
                long j4 = ((wl7) arrayList5.get(i12)).a;
                long j5 = ((wl7) arrayList5.get(i12)).b;
                j5 a = j5.a(b6f.w0);
                int i13 = a.a;
                if (j5 != 0) {
                    z3 = z17;
                    TLRPC.TL_forumTopic g = gj7.w1(i13).m4.g(-j4, j5);
                    if (g != null && (message = g.topicStartMessage) != null) {
                        xa7 xa7Var2 = new xa7(i13, message, false, false);
                        xa7Var2.p = true;
                        xa7Var = xa7Var2;
                        if (yv1Var2 == null) {
                            ((ActionBarLayout) launchActivity4.O()).U(yv1Var2, zm3Var2 != null, zm3Var2 == null || launchActivity4.V != null || ((arrayList4 = launchActivity4.Y) != null && arrayList4.size() > 0));
                            boolean z18 = zm3Var2 != null;
                            String str3 = launchActivity4.V;
                            if (str3 == null || j5 != 0 || objArr == true) {
                                ArrayList arrayList15 = launchActivity4.Y;
                                if (arrayList15 == null || arrayList15.size() <= 0 || j5 != 0 || objArr == true) {
                                    boolean z19 = z13;
                                    z3 = z18;
                                    CharSequence charSequence16 = charSequence15;
                                    i3 = i13;
                                    yv1Var3 = yv1Var2;
                                    j = j5;
                                    if (launchActivity4.V != null) {
                                        CharSequence charSequence17 = launchActivity4.X;
                                        if (charSequence17 == null || charSequence17.length() > 1024) {
                                            charSequence8 = charSequence16;
                                        } else {
                                            CharSequence charSequence18 = launchActivity4.X;
                                            launchActivity4.X = null;
                                            charSequence8 = charSequence18;
                                        }
                                        ArrayList arrayList16 = new ArrayList();
                                        arrayList16.add(launchActivity4.V);
                                        j2 = j4;
                                        j5Var = a;
                                        vfa.V(j5Var, arrayList16, arrayList16, null, charSequence8, null, j2, xa7Var, xa7Var, z12, i7);
                                        z13 = z19;
                                        charSequence15 = charSequence8;
                                    } else {
                                        j2 = j4;
                                        j5Var = a;
                                        ArrayList arrayList17 = launchActivity4.Y;
                                        if (arrayList17 == null || arrayList17.size() <= 0) {
                                            z13 = z19;
                                        } else {
                                            CharSequence charSequence19 = launchActivity4.X;
                                            if (charSequence19 != null && charSequence19.length() <= 1024) {
                                                CharSequence[] charSequenceArr2 = {launchActivity4.X};
                                                ((ufa) launchActivity4.Y.get(0)).i = sy6.e0(launchActivity4.S).Z(charSequenceArr2, false, true);
                                                ((ufa) launchActivity4.Y.get(0)).d = charSequenceArr2[0].toString();
                                                launchActivity4.X = null;
                                            }
                                            ArrayList arrayList18 = launchActivity4.Y;
                                            int i14 = i7;
                                            xa7 xa7Var3 = xa7Var;
                                            vfa.W(j5Var, arrayList18, j2, xa7Var3, xa7Var, null, null, z19, arrayList18.size() > 1, null, null, z12, i14, i2, false, null, null, 0L, false, 0L, 0L, null, null, false);
                                            j2 = j2;
                                            z13 = z19;
                                            i7 = i14;
                                            xa7Var = xa7Var3;
                                        }
                                        charSequence15 = charSequence16;
                                    }
                                    z7 = false;
                                    z8 = false;
                                } else {
                                    ArrayList arrayList19 = launchActivity4.Y;
                                    CharSequence charSequence20 = (charSequence2 == null || charSequence2.length() == 0) ? launchActivity4.X : charSequence2;
                                    boolean z20 = z13;
                                    ArrayList c6 = yv1.c6(arrayList19, yv1Var2.C(), charSequence20);
                                    if (c6.isEmpty()) {
                                        z3 = z18;
                                        charSequence9 = charSequence15;
                                        i3 = i13;
                                        z9 = false;
                                        yv1Var3 = yv1Var2;
                                        j = j5;
                                        charSequence10 = null;
                                    } else {
                                        if (yv1Var2.getParentActivity() != null) {
                                            boolean[] zArr = new boolean[c6.size()];
                                            Arrays.fill(zArr, true);
                                            z3 = z18;
                                            charSequence9 = charSequence15;
                                            PhotoViewer.s0().U1(null, yv1Var2, yv1Var2.Na);
                                            PhotoViewer s0 = PhotoViewer.s0();
                                            ArrayList arrayList20 = new ArrayList(c6);
                                            int size4 = c6.size() - 1;
                                            wt1 wt1Var = new wt1(yv1Var2, c6, zArr);
                                            i3 = i13;
                                            yv1 yv1Var6 = yv1Var2;
                                            j = j5;
                                            s0.p1(arrayList20, size4, 0, false, wt1Var, yv1Var6);
                                            yv1Var3 = yv1Var6;
                                            charSequence10 = null;
                                        } else {
                                            z3 = z18;
                                            charSequence9 = charSequence15;
                                            i3 = i13;
                                            yv1Var3 = yv1Var2;
                                            j = j5;
                                            charSequence10 = null;
                                            yv1Var3.N6(charSequence20, null);
                                            yv1Var3.Nb(0, c6, false, false);
                                            yv1Var3.K4();
                                        }
                                        z9 = true;
                                    }
                                    if (z9) {
                                        launchActivity4.X = charSequence10;
                                    }
                                    charSequence15 = charSequence9;
                                    j2 = j4;
                                    j5Var = a;
                                    z7 = false;
                                    z8 = z9;
                                    z13 = z20;
                                }
                            } else {
                                yv1Var2.Qa(launchActivity4.X, str3);
                                launchActivity4.X = null;
                                z3 = z18;
                                j2 = j4;
                                i3 = i13;
                                z7 = true;
                                z8 = false;
                                yv1Var3 = yv1Var2;
                                j5Var = a;
                                j = j5;
                            }
                            z4 = z13;
                            z6 = z7;
                            z5 = z8;
                        } else {
                            yv1Var3 = yv1Var2;
                            j = j5;
                            CharSequence charSequence21 = charSequence15;
                            j2 = j4;
                            j5Var = a;
                            i3 = i13;
                            if (launchActivity4.V != null) {
                                CharSequence charSequence22 = launchActivity4.X;
                                if (charSequence22 == null || charSequence22.length() > 1024) {
                                    charSequence3 = charSequence21;
                                } else {
                                    CharSequence charSequence23 = launchActivity4.X;
                                    launchActivity4.X = null;
                                    charSequence3 = charSequence23;
                                }
                                ArrayList arrayList21 = new ArrayList();
                                arrayList21.add(launchActivity4.V);
                                vfa.V(j5Var, arrayList21, arrayList21, null, charSequence3, null, j2, xa7Var, xa7Var, z12, i7);
                                charSequence15 = charSequence3;
                            } else {
                                charSequence15 = charSequence21;
                            }
                            if (launchActivity4.Y != null) {
                                CharSequence charSequence24 = launchActivity4.X;
                                if (charSequence24 != null && charSequence24.length() <= 1024) {
                                    CharSequence[] charSequenceArr3 = {launchActivity4.X};
                                    ((ufa) launchActivity4.Y.get(0)).i = sy6.e0(launchActivity4.S).Z(charSequenceArr3, false, true);
                                    ((ufa) launchActivity4.Y.get(0)).d = charSequenceArr3[0].toString();
                                    launchActivity4.X = null;
                                }
                                ArrayList arrayList22 = launchActivity4.Y;
                                int i15 = i7;
                                xa7 xa7Var4 = xa7Var;
                                boolean z21 = z13;
                                vfa.W(j5Var, arrayList22, j2, xa7Var4, xa7Var, null, null, z21, arrayList22.size() > 1, null, null, z12, i15, i2, false, null, null, 0L, false, 0L, 0L, null, null, false);
                                j2 = j2;
                                z4 = z21;
                                i7 = i15;
                                xa7Var = xa7Var4;
                            } else {
                                z4 = z13;
                            }
                            z5 = false;
                            z6 = false;
                        }
                        boolean z22 = z3;
                        if (launchActivity4.Z == null || launchActivity4.a0 != null) {
                            charSequence4 = launchActivity4.X;
                            if (charSequence4 != null && charSequence4.length() <= 1024) {
                                ArrayList arrayList23 = launchActivity4.Z;
                                size = arrayList23 == null ? arrayList23.size() : 0;
                                arrayList2 = launchActivity4.a0;
                                if (size + (arrayList2 == null ? arrayList2.size() : 0) == 1) {
                                    charSequence15 = launchActivity4.X;
                                    launchActivity4.X = null;
                                }
                            }
                            CharSequence charSequence25 = charSequence15;
                            vfa.V(j5Var, launchActivity4.Z, launchActivity4.d0, launchActivity4.a0, charSequence25, launchActivity4.c0, j2, xa7Var, xa7Var, z12, i7);
                            charSequence5 = charSequence25;
                        } else {
                            charSequence5 = charSequence15;
                        }
                        j5 j5Var2 = j5Var;
                        if (launchActivity4.W != null) {
                            File file = new File(launchActivity4.W);
                            if (file.exists()) {
                                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                                tL_document.file_reference = new byte[0];
                                tL_document.dc_id = TLObject.FLAG_31;
                                tL_document.id = fna.p();
                                tL_document.user_id = b6f.h(i3).e();
                                tL_document.mime_type = "audio/ogg";
                                tL_document.date = ConnectionsManager.getInstance(i3).getCurrentTime();
                                tL_document.size = (int) file.length();
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.voice = true;
                                byte[] waveform = MediaController.getWaveform(file.getAbsolutePath());
                                tL_documentAttributeAudio.waveform = waveform;
                                if (waveform != null) {
                                    tL_documentAttributeAudio.flags |= 4;
                                }
                                tL_document.attributes.add(tL_documentAttributeAudio);
                                i4 = 0;
                                CharSequence[] charSequenceArr4 = {launchActivity4.X};
                                ArrayList Z2 = sy6.e0(launchActivity4.S).Z(charSequenceArr4, false, true);
                                vfa B = vfa.B(i3);
                                String absolutePath = file.getAbsolutePath();
                                CharSequence charSequence26 = charSequenceArr4[0];
                                long j6 = j2;
                                xa7 xa7Var5 = xa7Var;
                                int i16 = i7;
                                tfa g2 = tfa.g(tL_document, null, absolutePath, j6, xa7Var5, xa7Var, charSequence26 == null ? null : charSequence26.toString(), Z2, null, null, z12, i16, i2, 0, null, null, false);
                                j2 = j6;
                                xa7Var = xa7Var5;
                                i7 = i16;
                                B.q0(g2);
                                if (launchActivity4.X != null) {
                                    launchActivity4.X = null;
                                }
                                long j7 = j;
                                charSequence6 = launchActivity4.X;
                                launchActivity = launchActivity4;
                                if (charSequence6 != null) {
                                    i5 = i4;
                                    D0(j5Var2, zm3Var2, charSequence6, j2, xa7Var, j7, z12, i7, i2);
                                } else {
                                    i5 = i4;
                                }
                                arrayList3 = launchActivity.e0;
                                if (arrayList3 != null && !arrayList3.isEmpty()) {
                                    i6 = i5;
                                    while (i6 < launchActivity.e0.size()) {
                                        qzc qzcVar = (qzc) launchActivity.e0.get(i6);
                                        vfa B2 = vfa.B(currentAccount);
                                        long j8 = j2;
                                        xa7 xa7Var6 = xa7Var;
                                        tfa b = tfa.b(qzcVar, j8, xa7Var6, xa7Var, null, null, z12, i7, i2);
                                        j2 = j8;
                                        xa7Var = xa7Var6;
                                        B2.q0(b);
                                        i6++;
                                        launchActivity = this;
                                    }
                                }
                                if (!TextUtils.isEmpty(charSequence2) || z6 || z5) {
                                    launchActivity2 = this;
                                    charSequence7 = charSequence2;
                                } else {
                                    launchActivity2 = this;
                                    charSequence7 = charSequence2;
                                    D0(j5Var2, zm3Var, charSequence7, j2, xa7Var, j7, z12, i7, i2);
                                }
                                i12++;
                                zm3Var2 = zm3Var;
                                arrayList5 = arrayList;
                                charSequence2 = charSequence7;
                                yv1Var2 = yv1Var3;
                                launchActivity4 = launchActivity2;
                                z13 = z4;
                                z17 = z22;
                                charSequence15 = charSequence5;
                            }
                        }
                        i4 = 0;
                        long j72 = j;
                        charSequence6 = launchActivity4.X;
                        launchActivity = launchActivity4;
                        if (charSequence6 != null) {
                        }
                        arrayList3 = launchActivity.e0;
                        if (arrayList3 != null) {
                            i6 = i5;
                            while (i6 < launchActivity.e0.size()) {
                            }
                        }
                        if (TextUtils.isEmpty(charSequence2)) {
                        }
                        launchActivity2 = this;
                        charSequence7 = charSequence2;
                        i12++;
                        zm3Var2 = zm3Var;
                        arrayList5 = arrayList;
                        charSequence2 = charSequence7;
                        yv1Var2 = yv1Var3;
                        launchActivity4 = launchActivity2;
                        z13 = z4;
                        z17 = z22;
                        charSequence15 = charSequence5;
                    }
                } else {
                    z3 = z17;
                }
                xa7Var = null;
                if (yv1Var2 == null) {
                }
                boolean z222 = z3;
                if (launchActivity4.Z == null) {
                }
                charSequence4 = launchActivity4.X;
                if (charSequence4 != null) {
                    ArrayList arrayList232 = launchActivity4.Z;
                    if (arrayList232 == null) {
                    }
                    arrayList2 = launchActivity4.a0;
                    if (size + (arrayList2 == null ? arrayList2.size() : 0) == 1) {
                    }
                }
                CharSequence charSequence252 = charSequence15;
                vfa.V(j5Var, launchActivity4.Z, launchActivity4.d0, launchActivity4.a0, charSequence252, launchActivity4.c0, j2, xa7Var, xa7Var, z12, i7);
                charSequence5 = charSequence252;
                j5 j5Var22 = j5Var;
                if (launchActivity4.W != null) {
                }
                i4 = 0;
                long j722 = j;
                charSequence6 = launchActivity4.X;
                launchActivity = launchActivity4;
                if (charSequence6 != null) {
                }
                arrayList3 = launchActivity.e0;
                if (arrayList3 != null) {
                }
                if (TextUtils.isEmpty(charSequence2)) {
                }
                launchActivity2 = this;
                charSequence7 = charSequence2;
                i12++;
                zm3Var2 = zm3Var;
                arrayList5 = arrayList;
                charSequence2 = charSequence7;
                yv1Var2 = yv1Var3;
                launchActivity4 = launchActivity2;
                z13 = z4;
                z17 = z222;
                charSequence15 = charSequence5;
            }
            z10 = z17;
            launchActivity3 = launchActivity4;
            yv1 yv1Var52 = yv1Var2;
            if (zm3Var != null) {
                zm3Var.finishFragment();
            }
            r10 = 0;
        }
        launchActivity3.Y = r10;
        launchActivity3.V = r10;
        launchActivity3.W = r10;
        launchActivity3.X = r10;
        launchActivity3.Z = r10;
        launchActivity3.d0 = r10;
        launchActivity3.e0 = r10;
        launchActivity3.f0 = r10;
        launchActivity3.b0 = r10;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0(final int i, int i2, final tub tubVar, final int i3, TLRPC.TL_forumTopic tL_forumTopic, final Runnable runnable, final String str, final Integer num, final byte[] bArr, final int i4, final ArrayList arrayList, final int i5) {
        final int i6;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ArrayList arrayList2;
        if (tL_forumTopic == null) {
            i6 = i2;
            tL_forumTopic2 = gj7.w1(i).m4.g(tubVar.id, i6);
        } else {
            i6 = i2;
            tL_forumTopic2 = tL_forumTopic;
        }
        if (tL_forumTopic2 == null) {
            syd sydVar = new syd();
            sydVar.peer = gj7.w1(this.S).n1(-tubVar.id);
            sydVar.topics.add(Integer.valueOf(i6));
            ConnectionsManager.getInstance(i).sendRequest(sydVar, new RequestDelegate() { // from class: r76
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    String str2 = LaunchActivity.I1;
                    final LaunchActivity launchActivity = LaunchActivity.this;
                    final int i7 = i;
                    final tub tubVar2 = tubVar;
                    final int i8 = i6;
                    final int i9 = i3;
                    final Runnable runnable2 = runnable;
                    final String str3 = str;
                    final Integer num2 = num;
                    final byte[] bArr2 = bArr;
                    final int i10 = i4;
                    final ArrayList arrayList3 = arrayList;
                    final int i11 = i5;
                    nm.h3(new Runnable() { // from class: t76
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str4 = LaunchActivity.I1;
                            if (tL_error == null) {
                                acd acdVar = (acd) tLObject;
                                xo6 xo6Var = new xo6();
                                for (int i12 = 0; i12 < acdVar.messages.size(); i12++) {
                                    xo6Var.k(acdVar.messages.get(i12).id, acdVar.messages.get(i12));
                                }
                                int i13 = i7;
                                gj7.w1(i13).q4(acdVar.users, false);
                                gj7.w1(i13).j4(acdVar.chats, false);
                                tte tteVar = gj7.w1(i13).m4;
                                tub tubVar3 = tubVar2;
                                tteVar.v(tubVar3.id, acdVar.topics, xo6Var, false, 2, -1);
                                tte tteVar2 = gj7.w1(i13).m4;
                                long j = tubVar3.id;
                                int i14 = i8;
                                LaunchActivity.this.t0(i13, i14, tubVar3, i9, tteVar2.g(j, i14), runnable2, str3, num2, bArr2, i10, arrayList3, i11);
                            }
                        }
                    });
                }
            });
            return;
        }
        ArrayList arrayList3 = this.h0;
        org.telegram.ui.ActionBar.e eVar = !arrayList3.isEmpty() ? (org.telegram.ui.ActionBar.e) h50.g(1, arrayList3) : null;
        if (eVar instanceof yv1) {
            yv1 yv1Var = (yv1) eVar;
            if (yv1Var.a() == (-tubVar.id) && yv1Var.B4 && yv1Var.b() == tL_forumTopic2.id) {
                if (str != null) {
                    yv1Var.Yb(i3, i5, str);
                }
                yv1Var.p8 = num;
                yv1Var.Eb(i3, i4, true, 0, true, 0, null, null, null);
                if (runnable == null) {
                    runnable.run();
                    return;
                }
                return;
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", tubVar.id);
        if (i3 != tL_forumTopic2.id) {
            bundle.putInt("message_id", Math.max(1, i3));
        }
        if (num != null) {
            bundle.putInt("task_id", num.intValue());
        }
        yv1 yv1Var2 = new yv1(bundle);
        if (arrayList.isEmpty()) {
            TLRPC.Message message = new TLRPC.Message();
            message.id = 1;
            message.action = new pbc();
            arrayList2 = arrayList;
            arrayList2.add(new xa7(i, message, false, false));
        } else {
            arrayList2 = arrayList;
        }
        yv1Var2.cc(arrayList2, tubVar, i3, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i3 != tL_forumTopic2.id) {
            if (str != null) {
                yv1Var2.Yb(i3, i5, str);
            } else {
                yv1Var2.p8 = num;
                yv1Var2.k8 = i3;
            }
            yv1Var2.Eb(i3, i4, true, 0, true, 0, null, null, null);
        }
        u0(yv1Var2);
        if (runnable == null) {
        }
    }

    public final void u0(org.telegram.ui.ActionBar.e eVar) {
        ((ActionBarLayout) O()).S(eVar);
    }

    public final boolean v0(org.telegram.ui.ActionBar.e eVar, boolean z, boolean z2) {
        return ((ActionBarLayout) O()).U(eVar, z, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
    
        if (r7 == null) goto L28;
     */
    @Override // tm3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w(zm3 zm3Var) {
        kgb l;
        FileOutputStream fileOutputStream;
        ArrayList arrayList = this.Y;
        if (arrayList == null || arrayList.isEmpty()) {
            String str = this.V;
            if (str != null) {
                uu6 uu6Var = new uu6(0, str, 0, true, 0, 0);
                try {
                    Bitmap q = vfa.q(1, str);
                    File file = new File(og4.B(4), "-2147483648_" + fna.p() + ".jpg");
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            q.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                            uu6Var.c = file.getAbsolutePath();
                        } catch (Throwable th) {
                            th = th;
                            try {
                                tg4.g(th, true);
                            } catch (Throwable th2) {
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Throwable unused) {
                                    }
                                }
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                    }
                    fileOutputStream.close();
                } catch (Throwable unused2) {
                }
                l = kgb.l(uu6Var);
            }
            l = null;
        } else {
            ArrayList c6 = yv1.c6(this.Y, false, null);
            if (!c6.isEmpty()) {
                l = kgb.l((uu6) c6.get(0));
            }
            l = null;
        }
        if (l == null) {
            return false;
        }
        iz n = gj7.w1(this.S).S1().n();
        if (n != null && n.a(this.S, 1)) {
            zm3Var.showDialog(new gb6(n.b(), this.S, null, this, zm3Var));
            return false;
        }
        l.o = true;
        l.M = false;
        xjb.D(this, this.S).S(null, l, 0L);
        zm3Var.finishFragment();
        this.Y = null;
        this.V = null;
        this.W = null;
        this.X = null;
        this.Z = null;
        this.d0 = null;
        this.e0 = null;
        this.f0 = null;
        this.b0 = null;
        return true;
    }

    public final void w0(long j) {
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i >= arrayList.size()) {
                org.telegram.ui.ActionBar.e T = T();
                if (T != null && T.sheetsStack != null) {
                    for (int i2 = 0; i2 < T.sheetsStack.size(); i2++) {
                        if (T.sheetsStack.get(i2).s()) {
                            T.sheetsStack.get(i2);
                        }
                    }
                }
                x54 v = this.s0.v();
                if (v != null && v.sheetsStack != null) {
                    for (int i3 = 0; i3 < v.sheetsStack.size(); i3++) {
                        if (v.sheetsStack.get(i3).s()) {
                            v.sheetsStack.get(i3);
                        }
                    }
                }
                h86 h86Var = new h86(this, b);
                qzc b2 = gj7.w1(this.S).b2(Long.valueOf(j));
                if (b2 != null) {
                    h86Var.a(b2);
                    return;
                } else {
                    xl7.b0(this.S).a.b(new ng2((Object) this, j, (Object) h86Var, (byte) 29));
                    return;
                }
            }
            if (arrayList.get(i) instanceof ny0) {
                ny0 ny0Var = (ny0) arrayList.get(i);
                if (ny0Var.isShowing() && ny0Var.M == j) {
                    return;
                }
            }
            i++;
        }
    }

    public final void x0(Long l, j66 j66Var, d21 d21Var, od2 od2Var) {
        ki1 I0 = gj7.w1(this.S).I0();
        if (d21Var != null) {
            d21Var.d();
        }
        I0.a(l.longValue(), new gc5(this, d21Var, j66Var, I0, l, od2Var, (byte) 2));
    }

    public final void y0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final w1d w1dVar, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final d21 d21Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final qzc qzcVar, final j66 j66Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        pxd pxdVar = new pxd();
        z1c z1cVar = new z1c();
        z1cVar.bot_id = gj7.w1(i).u1(qzcVar);
        z1cVar.short_name = str26;
        pxdVar.app = z1cVar;
        ConnectionsManager.getInstance(i).sendRequest(pxdVar, new RequestDelegate() { // from class: d76
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str30 = LaunchActivity.I1;
                final d21 d21Var2 = d21Var;
                if (d21Var2 != null) {
                    d21Var2.b();
                }
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i7 = i;
                final boolean z13 = z3;
                final boolean z14 = z7;
                final boolean z15 = z8;
                final boolean z16 = z9;
                if (tL_error == null) {
                    final iad iadVar = (iad) tLObject;
                    final j66 j66Var2 = j66Var;
                    final qzc qzcVar2 = qzcVar;
                    final String str31 = str27;
                    final boolean z17 = z6;
                    final boolean z18 = z5;
                    nm.h3(new Runnable() { // from class: m76
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str32 = LaunchActivity.I1;
                            j66Var2.run();
                            AtomicBoolean atomicBoolean = new AtomicBoolean();
                            LaunchActivity launchActivity2 = LaunchActivity.this;
                            ArrayList arrayList = launchActivity2.h0;
                            e eVar = (arrayList == null || arrayList.isEmpty()) ? null : (e) h50.g(1, arrayList);
                            int i8 = i7;
                            qzc qzcVar3 = qzcVar2;
                            iad iadVar2 = iadVar;
                            String str33 = str31;
                            boolean z19 = z14;
                            boolean z20 = z15;
                            boolean z21 = z16;
                            boolean z22 = z13;
                            v76 v76Var = new v76(launchActivity2, eVar, i8, qzcVar3, iadVar2, atomicBoolean, str33, z19, z20, z21, z22);
                            if (z17) {
                                v76Var.run();
                                return;
                            }
                            if (iadVar2.inactive && z18) {
                                en3 en3Var = new en3(v76Var, (byte) 22);
                                d21 d21Var3 = d21Var2;
                                wa7.U(launchActivity2, en3Var, d21Var3 != null ? new xy5(d21Var3, (byte) 7) : null);
                            } else if (iadVar2.request_write_access || z22) {
                                qk.n(eVar, atomicBoolean, qzcVar3, v76Var);
                            } else {
                                v76Var.run();
                            }
                        }
                    });
                    return;
                }
                final String str32 = str;
                final String str33 = str2;
                final String str34 = str3;
                final String str35 = str4;
                final String str36 = str5;
                final String str37 = str6;
                final String str38 = str7;
                final String str39 = str8;
                final String str40 = str9;
                final String str41 = str10;
                final String str42 = str11;
                final String str43 = str12;
                final boolean z19 = z;
                final Integer num3 = num;
                final Long l3 = l;
                final Long l4 = l2;
                final Integer num4 = num2;
                final String str44 = str13;
                final HashMap hashMap2 = hashMap;
                final String str45 = str14;
                final String str46 = str15;
                final String str47 = str16;
                final String str48 = str17;
                final w1d w1dVar2 = w1dVar;
                final String str49 = str18;
                final String str50 = str19;
                final String str51 = str20;
                final String str52 = str21;
                final boolean z20 = z2;
                final String str53 = str22;
                boolean z21 = i2;
                final int i8 = i3;
                final String str54 = str23;
                final String str55 = str24;
                final String str56 = str25;
                final int i9 = i4;
                final int i10 = i5;
                final int i11 = i6;
                final boolean z22 = z4;
                final String str57 = str28;
                final boolean z23 = z10;
                final boolean z24 = z11;
                final String str58 = str29;
                final boolean z25 = z12;
                final int i12 = z21 ? 1 : 0;
                nm.h3(new Runnable() { // from class: l76
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str59 = LaunchActivity.I1;
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        int i13 = i7;
                        String str60 = str32;
                        String str61 = str33;
                        String str62 = str34;
                        String str63 = str35;
                        String str64 = str36;
                        String str65 = str37;
                        String str66 = str38;
                        String str67 = str39;
                        String str68 = str40;
                        String str69 = str41;
                        String str70 = str42;
                        String str71 = str43;
                        boolean z26 = z19;
                        Integer num5 = num3;
                        Long l5 = l3;
                        Long l6 = l4;
                        Integer num6 = num4;
                        String str72 = str44;
                        HashMap hashMap3 = hashMap2;
                        String str73 = str45;
                        String str74 = str46;
                        String str75 = str47;
                        String str76 = str48;
                        w1d w1dVar3 = w1dVar2;
                        String str77 = str49;
                        String str78 = str50;
                        String str79 = str51;
                        String str80 = str52;
                        boolean z27 = z20;
                        String str81 = str53;
                        boolean z28 = i12;
                        launchActivity2.C0(i13, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, str71, z26, num5, l5, l6, num6, str72, hashMap3, str73, str74, str75, str76, w1dVar3, str77, str78, str79, str80, z27, str81, z28 ? 1 : 0, i8, str54, str55, str56, null, null, d21Var2, z13, i9, false, i10, i11, null, null, z22, str57, z14, z15, z16, z23, z24, str58, null, z25, null);
                    }
                });
            }
        });
    }

    public final void z(int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            return;
        }
        ValueAnimator valueAnimator = this.F1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F1 = null;
        }
        ValueAnimator ofArgb = ValueAnimator.ofArgb(i2 >= 26 ? getWindow().getNavigationBarColor() : 0, i);
        this.F1 = ofArgb;
        ofArgb.addUpdateListener(new f86(this, (byte) 1));
        this.F1.addListener(new qo(this, i, (byte) 5));
        this.F1.setInterpolator(h63.h);
        this.F1.setDuration(320L);
        this.F1.start();
    }

    public final void z0(boolean z) {
        ActionBarLayout actionBarLayout = this.t0;
        if (actionBarLayout != null) {
            actionBarLayout.W(z, z);
        } else {
            this.s0.W(z, z);
        }
    }

    @Override // fr5
    public final void e(int[] iArr) {
    }
}

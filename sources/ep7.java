// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ep7 extends e implements nl6, hq7, x5d {
    public static final hb4 j0 = new hb4(null, 0, null);
    public float E;
    public ValueAnimator F;
    public int G;
    public xu8 H;
    public d51 I;
    public Boolean J;
    public vo7 K;
    public kpa L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public String Q;
    public ko7 R;
    public jpa S;
    public boolean T;
    public final cp7 U;
    public final HashMap V;
    public final HashMap W;
    public final yo7[] X;
    public final fb4[] Y;
    public final ko7 Z;
    public g15 a;
    public final pb4 a0;
    public final bp7[] b;
    public String b0;
    public final ArrayList c;
    public boolean c0;
    public final HashSet d;
    public final gp7[] d0;
    public final HashSet e;
    public p59 e0;
    public boolean f;
    public p59 f0;
    public final HashMap g0;
    public boolean h;
    public final int[] h0;
    public tb i0;
    public boolean n;
    public boolean r;
    public boolean s;
    public kr1 w;
    public uo7 x;
    public sj3 y;

    public ep7() {
        super(null);
        byte b = 0;
        byte b2 = 2;
        this.b = new bp7[]{new bp7(), new bp7(), new bp7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.Q = "";
        boolean z = ef7.e1().getBoolean("news_expanded", false);
        this.T = z;
        float f = z ? 1.0f : 0.0f;
        this.U = new cp7(this, f, f);
        this.V = new HashMap();
        this.W = new HashMap();
        this.X = new yo7[3];
        this.Y = new fb4[3];
        this.Z = new ko7(this, b2);
        this.a0 = new pb4(new js3((byte) 23), new ab4(gb4.i(this.currentAccount), b));
        this.d0 = new gp7[2];
        this.g0 = new HashMap();
        this.h0 = new int[]{-1, -1, -1};
    }

    public static String N0(int i, a77 a77Var) {
        return i + "_" + a77.B0(a77Var.k) + "_" + a77Var.e1();
    }

    public static String Q0(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(a77.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void a1(bp7 bp7Var) {
        ap7 ap7Var = bp7Var.f;
        if (ap7Var != null) {
            ap7Var.g3.O(true);
        }
    }

    public static void g0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(v43.h).withEndAction(z ? null : new qg7(viewGroup, (byte) 7)).start();
    }

    public static void h0(bp7 bp7Var, List list, hb4 hb4Var) {
        HashMap hashMap = bp7Var.d;
        if (hb4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(Q0(message))) {
                    hashMap.put(Q0(message), hb4Var);
                }
            }
        }
    }

    public static float w0(View view, float f) {
        int height;
        if (view instanceof ra4) {
            ra4 ra4Var = (ra4) view;
            if (f < 0.0f) {
                f = ra4Var.getProgress();
            }
            height = hl.V1(Math.max(0.0f, Math.min(1.0f, f)), ra4Var.V, ra4Var.W);
        } else {
            if (view instanceof ca4) {
                ca4 ca4Var = (ca4) view;
                if (f < 0.0f) {
                    f = ca4Var.getProgress();
                }
                return (1.0f - ca4Var.g0) * hl.V1(Math.max(0.0f, Math.min(1.0f, f)), ca4Var.S.p, ca4Var.T.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public final boolean A0(int i, a77 a77Var) {
        cp7 cp7Var = (cp7) this.V.get(N0(i, a77Var));
        return (cp7Var != null ? cp7Var.b : this.U.b) > 0.5f;
    }

    public final boolean B0(boolean z) {
        ap7 ap7Var;
        bp7 bp7Var;
        if (xd6.a0 != z) {
            return false;
        }
        boolean z2 = this.N;
        bp7[] bp7VarArr = this.b;
        if (z2) {
            bp7Var = bp7VarArr[2];
        } else {
            kr1 kr1Var = this.w;
            if (kr1Var == null) {
                ap7Var = null;
                return tn8.A(ap7Var) && ap7Var.o3;
            }
            bp7Var = bp7VarArr[kr1Var.getCurrentPosition()];
        }
        ap7Var = bp7Var.f;
        if (tn8.A(ap7Var)) {
            return false;
        }
    }

    public final void C0(int i, bp7 bp7Var, acc accVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof ca4) {
            ca4 ca4Var = (ca4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = ca4Var.Q;
            z94 z94Var = ca4Var.S;
            float f4 = z94Var.i;
            z94 z94Var2 = ca4Var.T;
            float S1 = hl.S1(f4, z94Var2.i, f3);
            float S12 = hl.S1(z94Var.j, z94Var2.j, f3);
            RectF rectF = ca4Var.y;
            rectF.set(S1 - hl.M(8.0f), S12 - hl.M(16.0f), S1 + ca4Var.b0 + hl.M(8.0f), S12 + hl.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && ca4Var.K.b != 4) {
                ca4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!ca4Var.a() || ca4Var.K.b != 3 || !ca4Var.h0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = z94Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        ca4.l(f3, rectF, z94Var.e[i3], rectFArr[i3]);
                        if (rectF.contains(floatValue, floatValue2)) {
                            i2 = i3 + 10;
                            break;
                        }
                        i3++;
                    }
                } else {
                    i2 = 2;
                }
            }
            if (i2 == 1) {
                Z0(ca4Var);
                return;
            }
            if (i2 == 1) {
                zf5.a1(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            fp7 ad = ca4Var.getAd();
            if (ad != null) {
                L0(ad);
                return;
            }
            return;
        }
        Object obj = accVar.H;
        int i4 = -1;
        if (!(obj instanceof a77)) {
            int i5 = accVar.d;
            if (i5 == -1) {
                I0(i, bp7Var.q);
                return;
            } else {
                if (i5 == -2) {
                    H0();
                    return;
                }
                return;
            }
        }
        a77 a77Var = (a77) obj;
        ra4 ra4Var = view instanceof ra4 ? (ra4) view : null;
        if (ra4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            ka4 ka4Var = ra4Var.y;
            if (ra4Var.S >= 1.0f && ka4Var.getVisibility() == 0 && floatValue4 >= ka4Var.getTop() && floatValue4 <= ka4Var.getBottom()) {
                float scrollX = (floatValue3 + ka4Var.getScrollX()) - ra4.h();
                int i6 = 0;
                while (true) {
                    int[] iArr = ra4Var.e0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + ra4Var.f0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(ra4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = gb4.f((a77) arrayList.get(i4));
            a77 message = ra4Var.getMessage();
            jb4 p0 = f5 != null ? p0(i, message, "open_media", f5) : null;
            a77 a77Var2 = (a77) arrayList.get(0);
            PhotoViewer.r0().T1(null, this, null);
            if (!PhotoViewer.r0().n1(arrayList, i4, a77.B0(a77Var2.k), 0L, 0L, new to7(this, i, message)) || p0 == null) {
                return;
            }
            i0(p0, true, null);
            return;
        }
        if (ra4Var != null && ra4Var.S > 0.5f && ra4Var.M && ra4Var.b0 > ra4Var.c0 && ra4Var.T < 1.0f) {
            String N0 = N0(i, a77Var);
            HashMap hashMap = this.W;
            cp7 cp7Var = (cp7) hashMap.get(N0);
            if (cp7Var == null || cp7Var.b < 1.0f) {
                R0(p0(i, a77Var, "expand", null));
            }
            if (cp7Var == null) {
                cp7Var = new cp7(this, 0.0f, 0.0f);
                hashMap.put(N0, cp7Var);
            }
            cp7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = a77.B0(a77Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", a77Var.e1());
        bundle.putBoolean("from_news", true);
        bundle.putBoolean("for_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            cv1 cv1Var = new cv1(bundle);
            cv1Var.vb = a77Var;
            this.a0.b();
            P0(cv1Var, i, a77Var);
            presentFragment(cv1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean D0(final int i, acc accVar, View view) {
        jw5 jw5Var;
        boolean z;
        boolean z2;
        final ep7 ep7Var = this;
        final byte b = 1;
        final byte b2 = 0;
        if (view instanceof ca4) {
            ep7Var.Z0((ca4) view);
        } else {
            Object obj = accVar.H;
            if (!(obj instanceof a77) || !(view instanceof ra4)) {
                return Boolean.FALSE;
            }
            ra4 ra4Var = (ra4) view;
            final a77 a77Var = (a77) obj;
            ArrayList arrayList = (ArrayList) accVar.I;
            cp7 cp7Var = (cp7) ep7Var.V.get(N0(i, a77Var));
            if (cp7Var == null) {
                cp7Var = ep7Var.U;
            }
            if (!cp7Var.b() && ep7Var.fragmentView != null) {
                boolean z3 = i != 1;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(a77Var));
                }
                ArrayList arrayList2 = arrayList;
                if (ep7Var.A0(i, a77Var)) {
                    final jw5 K = jw5.K(ep7Var, ra4Var);
                    if (z3) {
                        final byte b3 = 0;
                        Runnable runnable = new Runnable(ep7Var) { // from class: no7
                            public final /* synthetic */ ep7 b;

                            {
                                this.b = ep7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                a77 a77Var2 = a77Var;
                                int i2 = i;
                                jw5 jw5Var2 = K;
                                ep7 ep7Var2 = this.b;
                                ep7Var2.getClass();
                                switch (b4) {
                                    case 0:
                                        jw5Var2.v();
                                        ep7Var2.W0(i2, a77Var2, true);
                                        break;
                                    default:
                                        jw5Var2.v();
                                        ep7Var2.W0(i2, a77Var2, false);
                                        break;
                                }
                            }
                        };
                        final byte b4 = 1;
                        ep7Var = this;
                        Runnable runnable2 = new Runnable(ep7Var) { // from class: no7
                            public final /* synthetic */ ep7 b;

                            {
                                this.b = ep7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                a77 a77Var2 = a77Var;
                                int i2 = i;
                                jw5 jw5Var2 = K;
                                ep7 ep7Var2 = this.b;
                                ep7Var2.getClass();
                                switch (b42) {
                                    case 0:
                                        jw5Var2.v();
                                        ep7Var2.W0(i2, a77Var2, true);
                                        break;
                                    default:
                                        jw5Var2.v();
                                        ep7Var2.W0(i2, a77Var2, false);
                                        break;
                                }
                            }
                        };
                        jw5Var = K;
                        a77Var = a77Var;
                        jw5Var.q(ep7Var.q0(22, runnable, runnable2));
                        jw5Var.k();
                    } else {
                        jw5Var = K;
                    }
                    jw5Var.b(R.drawable.msg_share, xd6.M0(2131745179, null), new oo7(ep7Var, i, a77Var, arrayList2, (byte) 0), false);
                    int M = hl.M(16.0f) + hl.M(48.0f) + (z3 ? hl.M(72.0f) : 0);
                    int[] iArr = new int[2];
                    ep7Var.fragmentView.getLocationInWindow(iArr);
                    int s0 = ep7Var.s0() + iArr[1];
                    int M2 = hl.M(72.0f) + ((ep7Var.fragmentView.getRootView().getHeight() - iArr[1]) - ep7Var.fragmentView.getHeight()) + ep7Var.G;
                    int height = (ep7Var.fragmentView.getRootView().getHeight() - s0) - M2;
                    float x = uv6.x((height - M) - hl.M(16.0f), ra4Var.getHeight(), (r5 - hl.M(16.0f)) / ra4Var.getWidth(), 0.3f);
                    float M3 = hl.M(22.0f) / x;
                    jw5Var.Z(new zo7(M3, x, ep7Var.getThemedColor(xrb.d6)));
                    jw5Var.A = hl.M(22.0f);
                    z = true;
                    jw5Var.x = true;
                    jw5Var.y = true;
                    jw5Var.B = 0.5f;
                    jw5Var.l = (int) M3;
                    jw5Var.k = 0;
                    jw5Var.u = true;
                    jw5Var.v = true;
                    jw5Var.Q = true;
                    jw5Var.Z = x;
                    jw5Var.Y = true;
                    jw5Var.U = s0;
                    jw5Var.V = M2;
                    jw5Var.h0 = true;
                    jw5Var.a0 = true;
                    jw5Var.c0();
                } else if (ep7Var.getParentActivity() != null) {
                    Point point = hl.q;
                    if (point.x <= point.y) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -a77.B0(a77Var.k));
                        bundle.putInt("message_id", a77Var.e1());
                        if (ep7Var.getMessagesController().C(bundle, ep7Var, null, null)) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, ep7Var.resourceProvider, ep7Var.getParentActivity());
                            byte b5 = 12;
                            if (z3) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(ep7Var.q0(12, new Runnable(ep7Var) { // from class: ro7
                                    public final /* synthetic */ ep7 b;

                                    {
                                        this.b = ep7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b2;
                                        a77 a77Var2 = a77Var;
                                        int i2 = i;
                                        ep7 ep7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                ep7Var2.finishPreviewFragment();
                                                ep7Var2.W0(i2, a77Var2, true);
                                                break;
                                            default:
                                                ep7Var2.finishPreviewFragment();
                                                ep7Var2.W0(i2, a77Var2, false);
                                                break;
                                        }
                                    }
                                }, new Runnable(ep7Var) { // from class: ro7
                                    public final /* synthetic */ ep7 b;

                                    {
                                        this.b = ep7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b;
                                        a77 a77Var2 = a77Var;
                                        int i2 = i;
                                        ep7 ep7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                ep7Var2.finishPreviewFragment();
                                                ep7Var2.W0(i2, a77Var2, true);
                                                break;
                                            default:
                                                ep7Var2.finishPreviewFragment();
                                                ep7Var2.W0(i2, a77Var2, false);
                                                break;
                                        }
                                    }
                                }), rwe.o(-1, 64));
                                z2 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(ep7Var.getParentActivity(), ep7Var.resourceProvider), rwe.o(-1, 8));
                            } else {
                                z2 = true;
                            }
                            String M0 = xd6.M0(2131745179, null);
                            oo7 oo7Var = new oo7(ep7Var, i, a77Var, arrayList2, (byte) 1);
                            a8 a8Var = new a8(0, ep7Var.resourceProvider, ep7Var.getParentActivity(), !z3, true);
                            a8Var.j(M0, R.drawable.msg_share, null);
                            a8Var.setMinimumWidth(lq7.p2);
                            a8Var.setOnClickListener(new yx5(ep7Var, oo7Var, b5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                            ep7Var.v0();
                            View view2 = ep7Var.fragmentView;
                            if (view2 != null && view2.getWidth() != 0) {
                                if (ep7Var.i0 == null) {
                                    tb tbVar = new tb((byte) 22, ep7Var.getParentActivity(), ep7Var);
                                    ep7Var.i0 = tbVar;
                                    tbVar.setForeground(new ColorDrawable(fn2.o(ep7Var.getThemedColor(xrb.d6), 100)));
                                    ep7Var.i0.setImportantForAccessibility(2);
                                    ep7Var.i0.setOnClickListener(new so7(ep7Var, (byte) 0));
                                    ((FrameLayout) ep7Var.fragmentView).addView(ep7Var.i0, rwe.c(-1.0f, -1));
                                }
                                int measuredWidth = (int) (ep7Var.fragmentView.getMeasuredWidth() / 9.0f);
                                int measuredHeight = (int) (ep7Var.fragmentView.getMeasuredHeight() / 9.0f);
                                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(ep7Var.getThemedColor(xrb.d6));
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.scale(0.11111111f, 0.11111111f);
                                ep7Var.i0.setVisibility(8);
                                ep7Var.fragmentView.draw(canvas);
                                Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / lq7.J2));
                                ep7Var.i0.setBackground(new BitmapDrawable(ep7Var.getParentActivity().getResources(), createBitmap));
                                ep7Var.i0.setAlpha(0.0f);
                                ep7Var.i0.setVisibility(0);
                                ep7Var.i0.bringToFront();
                                ep7Var.X0(false);
                            }
                            cv1 cv1Var = new cv1(bundle);
                            if (ep7Var.presentFragmentAsPreviewWithMenu(cv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout)) {
                                boolean z4 = z2;
                                cv1Var.ia = z4;
                                z = z4;
                            } else {
                                ep7Var.x0();
                                z = true;
                            }
                        }
                    }
                }
                if (view.getParent() instanceof ap7) {
                    ap7 ap7Var = (ap7) view.getParent();
                    ap7Var.t3 = z;
                    ap7Var.u3 = false;
                    ap7Var.F0();
                    if (ap7Var.getParent() != null) {
                        ap7Var.getParent().requestDisallowInterceptTouchEvent(z);
                    }
                }
                return Boolean.TRUE;
            }
        }
        z = true;
        if (view.getParent() instanceof ap7) {
        }
        return Boolean.TRUE;
    }

    public final void E0() {
        zf5.a1(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void F0(jw5 jw5Var, fp7 fp7Var) {
        jw5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = fp7Var.b;
            e31 b0 = e31.b0(this);
            trb trbVar = this.resourceProvider;
            ko7 ko7Var = new ko7(this, (byte) 5);
            qo7 qo7Var = new qo7(this, fp7Var, (byte) 3);
            int i2 = ef9.v1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new i35(parentActivity, trbVar, 0L, bArr, qo7Var, b0, ko7Var, i));
        }
    }

    public final /* synthetic */ void G0() {
        this.glassEngine.g();
    }

    public final void H0() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new lo7(this, (byte) 0)), this.classGuid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        ya4 ya4Var;
        bp7 bp7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (bp7Var.k) {
            bp7Var.o |= z;
            return;
        }
        if (z || !bp7Var.m) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.Q)) {
                    return;
                }
                if (!z && (this.R != null || !bp7Var.l)) {
                    return;
                }
            }
            String str = this.Q;
            bp7Var.p = z;
            bp7Var.q = z;
            if (z && (ya4Var = bp7Var.h) != null) {
                ya4Var.setRefreshing(true);
            }
            bp7Var.k = true;
            bp7Var.n = false;
            a1(bp7Var);
            if (z) {
                S0(i);
            }
            if (i == 0 || i == 2) {
                TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                tL_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tL_feed_getForYou2.query = str;
                }
                tL_feed_getForYou = tL_feed_getForYou2;
            } else {
                TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                tL_feed_getFeed.limit = 30;
                tL_feed_getFeed.offset_position = z ? null : bp7Var.r;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new ad7(this, bp7Var, i, str, z)), this.classGuid);
        }
    }

    public final void J0(bp7 bp7Var) {
        ap7 ap7Var;
        int i;
        int i2;
        int i3;
        if (this.h || (ap7Var = bp7Var.f) == null) {
            return;
        }
        int K0 = ap7Var.f3.K0();
        int M0 = bp7Var.f.f3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                acc G = bp7Var.f.g3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof a77) {
                        TLRPC.Message message2 = ((a77) obj).k;
                        if (message == null || (i2 = message2.date) > (i3 = message.date) || (i2 == i3 && message2.id > message.id)) {
                            message = message2;
                        }
                    }
                }
                K0++;
            }
            if (message != null) {
                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                int i4 = message.date;
                feedPosition.date = i4;
                feedPosition.peer = message.peer_id;
                int i5 = message.id;
                feedPosition.id = i5;
                TL_feed.FeedPosition feedPosition2 = bp7Var.s;
                if (feedPosition2 == null || i4 > (i = feedPosition2.date) || (i4 == i && i5 > feedPosition2.id)) {
                    bp7Var.s = feedPosition;
                    mo7 mo7Var = bp7Var.t;
                    if (mo7Var != null) {
                        hl.r(mo7Var);
                    }
                    mo7 mo7Var2 = new mo7(this, bp7Var, (byte) 1);
                    bp7Var.t = mo7Var2;
                    hl.e3(mo7Var2, 500L);
                }
            }
        }
    }

    public final void K0() {
        View m;
        int i = 0;
        while (true) {
            bp7[] bp7VarArr = this.b;
            if (i >= bp7VarArr.length) {
                return;
            }
            ap7 ap7Var = bp7VarArr[i].f;
            if (ap7Var != null) {
                for (int i2 = 0; i2 < ap7Var.getChildCount(); i2++) {
                    View childAt = ap7Var.getChildAt(i2);
                    if (childAt instanceof ra4) {
                        ((ra4) childAt).r();
                    } else if (childAt instanceof ca4) {
                        ((ca4) childAt).p();
                    }
                }
                yo7 yo7Var = this.X[i];
                ap7 ap7Var2 = bp7VarArr[i].f;
                if (yo7Var != null && ap7Var2 != null && (m = ap7Var2.f3.m(yo7Var.e)) != null) {
                    if (!yo7Var.d) {
                        yo7Var.b = Math.round(r5) - ((yo7Var.f + yo7Var.g) - (w0(m, this.U.b) / 2.0f));
                        yo7Var.d = true;
                    }
                    float w0 = ((yo7Var.f + yo7Var.g) - (w0(m, -1.0f) / 2.0f)) + yo7Var.b;
                    yo7Var.a = w0;
                    yo7Var.c = true;
                    ap7Var2.f3.g1(yo7Var.e, Math.round(w0));
                }
            }
            i++;
        }
    }

    public final void L0(fp7 fp7Var) {
        gp7 gp7Var;
        if (TextUtils.isEmpty(fp7Var.f) || getParentActivity() == null) {
            return;
        }
        gp7[] gp7VarArr = this.d0;
        int length = gp7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                gp7Var = null;
                break;
            }
            gp7Var = gp7VarArr[i];
            if (gp7Var != null && (gp7Var.d.contains(fp7Var) || gp7Var.c.contains(fp7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (gp7Var != null) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = fp7Var.b.random_id;
            tL_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(gp7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
        }
        n01.t(getParentActivity(), Uri.parse(fp7Var.f), true, false, false, null, null, false, getMessagesController().l4.J2.f, false, false);
    }

    public final void M0(int i) {
        ap7 ap7Var;
        int height;
        int i2;
        int i3;
        View view;
        Integer num;
        gp7 e0 = e0(i);
        bp7 bp7Var = this.b[i];
        if (e0 != null) {
            ArrayList arrayList = e0.d;
            ArrayList arrayList2 = e0.c;
            if (this.h) {
                return;
            }
            ap7 ap7Var2 = bp7Var.f;
            HashMap hashMap = bp7Var.u;
            if (ap7Var2 == null || !bp7Var.l) {
                return;
            }
            if ((bp7Var.k && bp7Var.p) || bp7Var.n || z0() || (height = (ap7Var = bp7Var.f).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < ap7Var.getChildCount(); i4++) {
                View childAt = ap7Var.getChildAt(i4);
                if (childAt instanceof ra4) {
                    ra4 ra4Var = (ra4) childAt;
                    if (ra4Var.getMessage() != null) {
                        String Q0 = Q0(ra4Var.getMessage().k);
                        hashMap2.put(Q0, childAt);
                        hashMap.put(Q0, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = bp7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof a77) {
                    arrayList3.add(Q0(((a77) obj).k));
                }
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            int i6 = 1;
            int i7 = -1;
            for (int size2 = arrayList3.size() - 1; size2 >= 0 && i7 < 0; size2--) {
                if (hashMap2.containsKey(arrayList3.get(size2))) {
                    i7 = size2;
                }
            }
            float f = 0.0f;
            while (hashMap.values().iterator().hasNext()) {
                f += ((Integer) r10.next()).intValue();
            }
            float size3 = hashMap.isEmpty() ? height / 4.0f : f / hashMap.size();
            int i8 = 0;
            while (true) {
                if (arrayList2.isEmpty()) {
                    break;
                }
                fp7 fp7Var = arrayList.isEmpty() ? null : (fp7) b00.g(i6, arrayList);
                int indexOf = fp7Var == null ? -1 : arrayList3.indexOf(fp7Var.i);
                if (fp7Var == null) {
                    i2 = i6;
                    i3 = e0.e;
                } else {
                    if (indexOf < 0) {
                        break;
                    }
                    i2 = i6;
                    i3 = e0.f;
                }
                int i9 = i3 + indexOf;
                int size4 = (fp7Var == null || !bp7Var.m) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (i10 < size4) {
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && fp7Var != null) {
                        break;
                    }
                    if (view2 != null) {
                        view = view2;
                        num = Integer.valueOf(view2.getHeight());
                    } else {
                        view = view2;
                        num = (Integer) hashMap.get(arrayList3.get(i10));
                    }
                    f2 += num != null ? num.intValue() : size3;
                    if (i10 >= i9 && (fp7Var == null || f2 >= (height << 1))) {
                        if (view != null) {
                            if (view.getBottom() >= height) {
                                break;
                            }
                        } else {
                            if (i11 != 0) {
                                break;
                            }
                        }
                    }
                    i10++;
                }
                i10 = -1;
                if (i10 < 0 && fp7Var == null && bp7Var.m) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                fp7 fp7Var2 = (fp7) arrayList2.remove(0);
                fp7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(fp7Var2);
                i6 = i2;
                i8 = i6;
            }
            i2 = i6;
            if (i8 != 0) {
                a1(bp7Var);
            }
            fp7 fp7Var3 = arrayList.isEmpty() ? null : (fp7) b00.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (fp7Var3 == null || (arrayList3.indexOf(fp7Var3.i) <= i7 && !bp7Var.m)) {
                    S0(i);
                }
            }
        }
    }

    @Override // x5d
    public final void O() {
        int i = this.P;
        if (this.O == i) {
            return;
        }
        this.O = i;
        b1(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x009f, code lost:
    
        if (r10 != false) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0(int i) {
        jdc jdcVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<a77> arrayList;
        TLRPC.PhotoSize x;
        qa4 qa4Var;
        if (this.h || i < 0) {
            return;
        }
        bp7[] bp7VarArr = this.b;
        if (i < bp7VarArr.length) {
            bp7 bp7Var = bp7VarArr[i];
            ap7 ap7Var = bp7Var.f;
            ArrayList arrayList2 = bp7Var.a;
            if (ap7Var == null || (jdcVar = ap7Var.g3) == null || arrayList2.isEmpty() || (M0 = ap7Var.f3.M0()) < 0) {
                return;
            }
            int[] iArr = this.h0;
            if (M0 != iArr[i]) {
                iArr[i] = M0;
                while (true) {
                    z = false;
                    if (M0 < 0) {
                        break;
                    }
                    acc G = jdcVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof a77) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= arrayList2.size()) {
                                    i3 = -1;
                                    break;
                                } else if (arrayList2.get(i3) == obj) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (i3 >= 0) {
                                i2 = i3 + 1;
                            }
                        }
                    }
                    M0--;
                }
                i2 = 0;
                zc4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof a77) {
                        i4++;
                        a77 a77Var = (a77) obj2;
                        ArrayList arrayList3 = (ArrayList) bp7Var.c.get(a77Var);
                        cp7 cp7Var = (cp7) this.V.get(N0(i, a77Var));
                        if (cp7Var == null) {
                            cp7Var = this.U;
                        }
                        boolean z2 = cp7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(a77Var);
                        ?? r9 = z;
                        for (a77 a77Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = ra4.p0;
                                int Z0 = z2 ? hl.Z0(z) : hl.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo m = ra4.m(a77Var2);
                                bp7 bp7Var2 = bp7Var;
                                if (m != null) {
                                    TLRPC.PhotoSize x2 = zc4.x(m.sizes, Z0, z3, null, true);
                                    if (x2 != null && x2.location != null) {
                                        qa4Var = new qa4(mp5.i(x2, m), x2);
                                    }
                                    qa4Var = null;
                                } else {
                                    TLRPC.Document F0 = a77Var2.F0();
                                    if (F0 != null && (x = zc4.x(F0.thumbs, Z0, z3, null, true)) != null && x.location != null) {
                                        qa4Var = new qa4(mp5.c(x, F0), x);
                                    }
                                    qa4Var = null;
                                }
                                if (qa4Var == null) {
                                    bp7Var = bp7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = qa4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String s = zc4.s(null, photoSize);
                                    if (!TextUtils.isEmpty(s)) {
                                        HashMap hashMap = this.g0;
                                        if (!hashMap.containsKey(s)) {
                                            fileLoader.getClass();
                                            if (!zc4.K(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(s, new dp7(a77Var, photoSize, i));
                                                fileLoader.W(qa4Var.a, a77Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    bp7Var = bp7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    bp7Var = bp7Var;
                    z = false;
                }
            }
        }
    }

    public final void P0(cv1 cv1Var, int i, a77 a77Var) {
        jb4 p0 = p0(i, a77Var, "open_post", null);
        hb4 hb4Var = p0.f;
        if (hb4Var != null) {
            cv1Var.Cb = new uy0(hb4Var, new int[]{p0.d}, a77Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        cv1Var.Db = p0;
    }

    @Override // x5d
    public final View Q() {
        return this.fragmentView;
    }

    public final void R0(jb4 jb4Var) {
        this.a0.b();
        String i = gb4.i(this.currentAccount);
        if (i != null) {
            gb4.e.postRunnable(new za4(i, jb4Var, (byte) 0));
        }
    }

    public final void S0(int i) {
        gp7 e0 = e0(i);
        if (e0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        byte b = 0;
        io7 io7Var = new io7(this, i, b);
        if (e0.g || e0.h || !e0.c.isEmpty()) {
            return;
        }
        e0.g = true;
        TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
        tL_feed_getSponsoredMessages.for_you = e0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(e0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new ic(b), new sc7(e0, io7Var, (byte) 3));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void T0() {
        if (this.f) {
            return;
        }
        HashSet hashSet = this.d;
        if (hashSet.isEmpty() || hashSet.equals(this.e)) {
            return;
        }
        this.f = true;
        b1(true);
        TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
        tL_feed_setInterestCategories.category_ids.addAll(hashSet);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new bo7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
    }

    public final void U0(String str) {
        if (str.equals(this.Q)) {
            return;
        }
        this.Q = str;
        bp7[] bp7VarArr = this.b;
        bp7 bp7Var = bp7VarArr[2];
        ko7 ko7Var = this.R;
        if (ko7Var != null) {
            hl.r(ko7Var);
        }
        this.R = null;
        bp7Var.a.clear();
        bp7Var.b.clear();
        bp7Var.c.clear();
        bp7Var.d.clear();
        j0(2);
        bp7Var.e.clear();
        bp7Var.i = null;
        byte b = 0;
        bp7Var.l = false;
        bp7Var.n = false;
        bp7Var.m = false;
        bp7Var.o = false;
        a1(bp7Var);
        boolean z = this.M && !TextUtils.isEmpty(this.Q);
        if (this.N != z) {
            this.N = z;
            ap7 ap7Var = bp7VarArr[2].f;
            g0(this.w, !z);
            g0(ap7Var, z);
            if (z) {
                ap7Var.y0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new jo7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ko7 ko7Var2 = new ko7(this, b);
        this.R = ko7Var2;
        hl.e3(ko7Var2, 500L);
    }

    @Override // org.telegram.ui.ActionBar.e, nl6
    public final boolean V(MotionEvent motionEvent, boolean z) {
        if (B0(z)) {
            return false;
        }
        if (!this.N) {
            kr1 kr1Var = this.w;
            if (kr1Var == null || kr1Var.s()) {
                return false;
            }
            this.simpleActionBar.getLocationOnScreen(new int[2]);
            if (motionEvent.getRawY() >= this.simpleActionBar.getHeight() + r0[1] && !z && this.w.getCurrentPosition() > 0) {
                return false;
            }
        }
        return true;
    }

    public final float V0(int i) {
        ap7 ap7Var;
        View m;
        int M = hl.M(48.0f);
        if (i < 0 || i >= 2 || (ap7Var = this.b[i].f) == null || ap7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (ap7Var.f3.K0() > 0 || (m = ap7Var.f3.m(0)) == null) ? M : Math.max(0, Math.min(M, ap7Var.getPaddingTop() - m.getTop()));
    }

    public final void W0(int i, a77 a77Var, boolean z) {
        R0(p0(i, a77Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            ls2.u(null, 2131747982, e31.b0(this), R.raw.news_thumb_up, 36);
        } else {
            hl.e3(new qf7((Object) this, (Object) this.b[i], (Object) a77Var, (byte) 11), 420L);
            ls2.u(null, 2131747977, e31.b0(this), R.raw.news_thumb_down, 36);
        }
    }

    public final void X0(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof ol6) {
                    ((ol6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final void Y0(boolean z) {
        if (this.M == z) {
            return;
        }
        this.M = z;
        if (!z) {
            U0("");
        }
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new jo7(this, (byte) 0));
        this.F.setDuration(350L);
        this.F.setInterpolator(v43.h);
        this.F.start();
    }

    public final void Z0(ca4 ca4Var) {
        final fp7 ad = ca4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final jw5 L = jw5.L(this, ca4Var);
                jw5 M = L.M();
                a8 a8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, xd6.M0(2131753741, null), new xn1(L, b), false);
                M.k();
                byte b2 = 3;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = n01.x(parse, null, null, n01.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: po7
                        public final /* synthetic */ ep7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            fp7 fp7Var = ad;
                            jw5 jw5Var = L;
                            ep7 ep7Var = this.b;
                            switch (b3) {
                                case 0:
                                    jw5Var.v();
                                    ep7Var.L0(fp7Var);
                                    break;
                                default:
                                    ep7Var.F0(jw5Var, fp7Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof a8) {
                        a8 a8Var2 = (a8) C;
                        a8Var2.setMultiline(false);
                        gm textView = a8Var2.getTextView();
                        textView.setMaxWidth(hl.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, b2));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new qo7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new qo7(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, xd6.M0(2131744897, null), new b10(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, xd6.M0(2131751724, null), new qo7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, xd6.M0(2131754939, null), new ko7(this, b2), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, xd6.M0(2131745949, null), new Runnable(this) { // from class: po7
                        public final /* synthetic */ ep7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            fp7 fp7Var = ad;
                            jw5 jw5Var = L;
                            ep7 ep7Var = this.b;
                            switch (b32) {
                                case 0:
                                    jw5Var.v();
                                    ep7Var.L0(fp7Var);
                                    break;
                                default:
                                    ep7Var.F0(jw5Var, fp7Var);
                                    break;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.G;
                if (linearLayout != null) {
                    a8 a8Var3 = null;
                    for (int i = 0; i < linearLayout.getChildCount(); i++) {
                        if (linearLayout.getChildAt(i) instanceof a8) {
                            if (a8Var == null) {
                                a8Var = (a8) linearLayout.getChildAt(i);
                            }
                            a8Var3 = (a8) linearLayout.getChildAt(i);
                        }
                    }
                    if (a8Var != null) {
                        a8Var.m(12, true, a8Var == a8Var3);
                    }
                    if (a8Var3 != null && a8Var3 != a8Var) {
                        a8Var3.m(12, false, true);
                    }
                }
                int M2 = hl.M(16.0f) + hl.M(8.0f) + (hl.M(48.0f) * (tL_sponsoredMessage.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int s0 = s0() + iArr[1];
                int M3 = hl.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.G;
                int height = (this.fragmentView.getRootView().getHeight() - s0) - M3;
                int width = ca4Var.getWidth();
                int height2 = ca4Var.getHeight();
                float M4 = width - hl.M(16.0f);
                float f = width;
                float x = uv6.x((height - M2) - hl.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = hl.M(22.0f) / x;
                v0();
                L.Z(new zo7(M5, x, getThemedColor(xrb.d6)));
                L.x = true;
                L.y = true;
                L.B = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.Q = true;
                L.Z = x;
                L.Y = true;
                L.U = s0;
                L.V = M3;
                L.h0 = true;
                L.a0 = true;
                L.R = (byte) 3;
                L.d0(((1.0f - x) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void b1(boolean z) {
        int t0;
        boolean y0 = y0();
        if (this.H != null) {
            Boolean bool = this.J;
            if (bool == null || bool.booleanValue() != y0) {
                this.J = Boolean.valueOf(y0);
                this.H.animate().cancel();
                xu8 xu8Var = this.H;
                if (!z) {
                    xu8Var.setAlpha(y0 ? 1.0f : 0.0f);
                    this.H.setScaleX(y0 ? 1.0f : 0.7f);
                    this.H.setScaleY(y0 ? 1.0f : 0.7f);
                    this.H.setTranslationY(y0 ? 0.0f : hl.M(10.0f));
                    this.H.setVisibility(y0 ? 0 : 8);
                } else if (y0) {
                    if (xu8Var.getVisibility() != 0) {
                        this.H.setAlpha(0.0f);
                        this.H.setScaleX(0.7f);
                        this.H.setScaleY(0.7f);
                        this.H.setTranslationY(hl.M(10.0f));
                    }
                    this.H.setVisibility(0);
                    this.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(v43.h).withEndAction(null).start();
                } else {
                    xu8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(hl.M(10.0f)).setDuration(320L).setInterpolator(v43.h).withEndAction(new ko7(this, (byte) 4)).start();
                }
            }
            this.H.setEnabled(!this.f);
            this.I.setLoading(this.f);
            d51 d51Var = this.I;
            HashSet hashSet = this.d;
            d51Var.c(hashSet.size(), z);
            this.H.setContentDescription(xd6.M0(2131747975, null) + ", " + hashSet.size());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.H.getLayoutParams();
            layoutParams.bottomMargin = hl.M(72.0f) + this.G;
            this.H.setLayoutParams(layoutParams);
        }
        int i = 0;
        while (true) {
            bp7[] bp7VarArr = this.b;
            if (i >= bp7VarArr.length) {
                return;
            }
            bp7 bp7Var = bp7VarArr[i];
            if (bp7Var.f != null && bp7Var.f.getPaddingBottom() != (t0 = t0(i))) {
                ap7 ap7Var = bp7Var.f;
                ap7Var.setPadding(0, ap7Var.getPaddingTop(), 0, t0);
                ViewGroup viewGroup = bp7Var.i;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i++;
        }
    }

    public final void c1(boolean z) {
        kpa kpaVar = this.L;
        if (kpaVar != null) {
            kpaVar.setContentDescription(xd6.M0(this.T ? 2131747988 : 2131747985, null));
            s59 iconView = this.L.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.e0 == null) {
                p59 p59Var = new p59(R.raw.media_shrink, hl.M(24.0f), hl.M(24.0f));
                p59Var.M(iconView);
                p59Var.E(true);
                p59Var.h = true;
                p59Var.F(0);
                this.e0 = p59Var;
                p59 p59Var2 = new p59(R.raw.media_enlarge, hl.M(24.0f), hl.M(24.0f));
                p59Var2.M(iconView);
                p59Var2.E(true);
                p59Var2.h = true;
                p59Var2.F(0);
                this.f0 = p59Var2;
            }
            p59 p59Var3 = this.T ? this.f0 : this.e0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                p59Var3.stop();
                p59Var3.I(p59Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(p59Var3);
            } else {
                this.e0.H(0);
                this.f0.H(0);
                iconView.setImageDrawable(p59Var3);
                p59Var3.start();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.N = false;
        this.M = false;
        this.Q = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 12));
        jpa u = this.simpleActionBar.u();
        this.S = u;
        byte b = 1;
        this.L = u.a(1, this.T ? R.drawable.news_compact : R.drawable.news_expanded);
        c1(false);
        i46 i46Var = new i46((byte) 5, context, this);
        fp6 fp6Var = new fp6(this, (byte) 17);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(i46Var, fp6Var);
        int i = xrb.d6;
        vsb.h(i, getResourceProvider(), i46Var);
        this.fragmentView = i46Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        kr1 kr1Var = new kr1((byte) 4, context, this);
        this.w = kr1Var;
        kr1Var.setAllowDisallowInterceptTouch(false);
        byte b2 = 3;
        this.w.setAdapter(new bn0(b2, context, this));
        i46Var.addView(this.w, rwe.e(-1, -1, lq7.D1));
        bp7[] bp7VarArr = this.b;
        bp7VarArr[2].f = o0(context, 2);
        bp7VarArr[2].f.setAlpha(0.0f);
        bp7VarArr[2].f.setVisibility(8);
        i46Var.addView(bp7VarArr[2].f, rwe.c(-1.0f, -1));
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        kr1 kr1Var2 = this.w;
        cpa cpaVar = this.simpleActionBar;
        trb trbVar = this.resourceProvider;
        baseSimpleGlass.m = i46Var;
        baseSimpleGlass.n = kr1Var2;
        baseSimpleGlass.a.c(kr1Var2);
        baseSimpleGlass.j(i46Var, cpaVar, trbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(cyd.n(this.resourceProvider));
        getBaseSimpleGlass().o = new dg0(this, i46Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        vo7 vo7Var = new vo7(this, context);
        this.K = vo7Var;
        vo7Var.setImportantForAccessibility(2);
        i46Var.addView(this.K, i46Var.indexOfChild(this.simpleActionBar), rwe.e(-1, 0, 48));
        sj3 sj3Var = new sj3(context, this.resourceProvider, b);
        sj3Var.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        sj3Var.setPivotX(0.0f);
        sj3Var.setPivotY(0.0f);
        String M0 = xd6.M0(2131745556, null);
        l7 l7Var = sj3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(xd6.M0(2131745556, null));
        jl0 c = getBaseSimpleGlass().c.c(sj3Var, null, false);
        c.q(cyd.n(this.resourceProvider));
        sj3Var.setupBlurredBackground(c);
        sj3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new ts0(this, (byte) 15));
        sj3Var.setCloseButtonOnClickListener(new ko7(this, (byte) 6));
        sj3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new xj6(this, b2));
        this.y = sj3Var;
        i46Var.addView(sj3Var, i46Var.indexOfChild(this.K), rwe.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        uo7 uo7Var = new uo7(context, this.resourceProvider);
        jl0 c2 = getBaseSimpleGlass().c.c(uo7Var, null, false);
        c2.q(cyd.r(this.resourceProvider));
        c2.s(hl.M(18.0f));
        c2.r(hl.M(6.666f));
        uo7Var.setBlurredBackground(c2);
        uo7Var.setPadding(0, hl.M(7.0f), 0, hl.M(7.0f));
        uo7Var.setDelegate(new yj3((Object) this, (byte) 23));
        uo7Var.a(0, 0, xd6.M0(2131747984, null));
        uo7Var.a(1, 1, xd6.M0(2131754355, null));
        uo7Var.G.setItemAnimator(null);
        uo7Var.J.f();
        uo7Var.j(1.0f, 0);
        this.x = uo7Var;
        this.simpleActionBar.addView(uo7Var, rwe.e(-2, -2, 1));
        g15 g15Var = new g15();
        this.a = g15Var;
        g15Var.a(getThemedColor(i));
        ll0 ll0Var = new ll0(g15Var, g15Var, g15Var);
        xu8 xu8Var = new xu8(context);
        this.H = xu8Var;
        jl0 c3 = ll0Var.c(xu8Var, new cl0(i, this.resourceProvider), false);
        c3.r(hl.M(8.0f));
        c3.s(hl.M(22.0f));
        this.H.setBackground(c3);
        c3f.b(this.H, 0.02f, 1.2f);
        d51 d51Var = new d51(this.resourceProvider, context, true);
        this.I = d51Var;
        d51Var.setUseWrapContent(true);
        this.I.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        this.I.setRoundRadius(19);
        this.I.i(xd6.M0(2131747975, null), false, true);
        this.I.setShowZero(true);
        this.I.setStateListAnimator(null);
        this.H.addView(this.I, rwe.e(-2, -1, 17));
        this.H.setOnClickListener(new so7(this, b));
        i46Var.addView(this.H, rwe.e(-2, 60, 81));
        b1(false);
        H0();
        setBulletinDelegate(new s10(this, (byte) 13));
        return i46Var;
    }

    public final void d1(int i) {
        bp7 bp7Var;
        String str;
        bp7 bp7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        ap7 ap7Var = bp7Var2.f;
        int i2 = 0;
        while (ap7Var != null && i2 < ap7Var.getChildCount()) {
            View childAt = ap7Var.getChildAt(i2);
            if (childAt instanceof ra4) {
                ra4 ra4Var = (ra4) childAt;
                if (ra4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    a77 message = ra4Var.getMessage();
                    float y = childAt.getY() + ap7Var.getTranslationY();
                    hb4 hb4Var = (hb4) bp7Var2.d.get(Q0(message.k));
                    long B0 = a77.B0(message.k);
                    Integer num = (Integer) bp7Var2.e.get(Q0(message.k));
                    int intValue = num != null ? num.intValue() : message.e1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = ap7Var.getPaddingTop();
                    bp7Var = bp7Var2;
                    float height2 = ap7Var.getHeight() - Math.max(ap7Var.getPaddingBottom(), this.O);
                    if (hb4Var == null) {
                        hb4Var = j0;
                    }
                    a77 message2 = ra4Var.getMessage();
                    if (A0(i, message2)) {
                        cp7 cp7Var = (cp7) this.W.get(N0(i, message2));
                        str = (!ra4Var.M || ra4Var.b0 <= ra4Var.c0 || (cp7Var != null && cp7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    ib4 a = tpe.a(B0, intValue, j, y, height, paddingTop, height2, new hb4(hb4Var.a, hb4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    bp7Var2 = bp7Var;
                }
            }
            bp7Var = bp7Var2;
            i2++;
            bp7Var2 = bp7Var;
        }
        this.Y[i].a.d(arrayList);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.Q) {
            I0(1, true);
            return;
        }
        if (i == 1) {
            long longValue = ((Long) objArr[0]).longValue();
            if (((Boolean) objArr[2]).booleanValue() || ((Integer) objArr[3]).intValue() != 0 || longValue >= 0) {
                return;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
            if (!gd2.V(M0) || gd2.r0(M0)) {
                return;
            }
            bp7 bp7Var = this.b[1];
            if (bp7Var.l) {
                if (bp7Var.k && bp7Var.p) {
                    return;
                }
                ArrayList arrayList = (ArrayList) objArr[1];
                ap7 ap7Var = bp7Var.f;
                boolean z = (ap7Var == null || ap7Var.canScrollVertically(-1)) ? false : true;
                int size = arrayList.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    TLRPC.Message message = ((a77) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && f0(bp7Var, message, 0)) {
                        i3++;
                    }
                }
                if (i3 > 0) {
                    a1(bp7Var);
                    if (z) {
                        bp7Var.f.y0(0);
                    }
                }
            }
        }
    }

    public final gp7 e0(int i) {
        if (i < 0) {
            return null;
        }
        gp7[] gp7VarArr = this.d0;
        if (i >= gp7VarArr.length) {
            return null;
        }
        if (gp7VarArr[i] == null) {
            gp7VarArr[i] = new gp7(this.currentAccount, i == 0);
        }
        return gp7VarArr[i];
    }

    public final void e1() {
        kr1 kr1Var;
        if (this.y == null || (kr1Var = this.w) == null) {
            return;
        }
        int currentPosition = kr1Var.getCurrentPosition();
        float positionAnimated = this.w.getPositionAnimated();
        float f = currentPosition;
        float S1 = hl.S1(V0(currentPosition), V0(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = hl.M(48.0f);
        float s0 = (s0() - hl.M(9.0f)) - S1;
        float u0 = u0();
        this.y.setTranslationY(hl.S1(s0, u0, this.E));
        this.w.setTranslationY((u0 - s0) * this.E);
        float S12 = hl.S1(1.0f - (S1 / M), 1.0f, this.E);
        this.y.setAlpha(S12);
        this.y.setVisibility(S12 > 0.0f ? 0 : 4);
        this.y.setBlurredBackgroundVisibility(this.E);
        this.y.setTranslationZ(this.E > 0.0f ? hl.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.E;
        uo7 uo7Var = this.x;
        if (uo7Var != null) {
            uo7Var.setAlpha(f2);
        }
        jpa jpaVar = this.S;
        if (jpaVar != null) {
            jpaVar.setAlpha(f2);
            this.S.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.setMenuPillAlpha(f2);
        }
    }

    public final boolean f0(bp7 bp7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = a77.B0(message) + ":" + message.id;
            HashSet hashSet = bp7Var.b;
            ArrayList arrayList = bp7Var.a;
            if (hashSet.add(str)) {
                a77 a77Var = new a77(this.currentAccount, message, false, false);
                if (bp7Var == this.b[2]) {
                    a77Var.J5(this.Q, true);
                }
                HashMap hashMap = bp7Var.e;
                String Q0 = Q0(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(Q0);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(Q0, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = a77.B0(a77Var.k);
                    long j = a77Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = bp7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof a77) {
                            a77 a77Var2 = (a77) obj;
                            TLRPC.Message message2 = a77Var2.k;
                            if (message2.grouped_id == j && a77.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(a77Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = se4.u(a77Var2);
                                }
                                arrayList2.add(a77Var);
                                Collections.sort(arrayList2, new lb6((byte) 29));
                                if (!TextUtils.isEmpty(a77Var2.k.message) || TextUtils.isEmpty(a77Var.k.message)) {
                                    a77Var = a77Var2;
                                } else {
                                    identityHashMap.remove(a77Var2);
                                    arrayList.set(i2, a77Var);
                                }
                                identityHashMap.put(a77Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(a77Var);
                    return true;
                }
                arrayList.add(i, a77Var);
                return true;
            }
        }
        return false;
    }

    public final void i0(jb4 jb4Var, boolean z, String str) {
        this.a0.a(jb4Var, z, PhotoViewer.C0() && PhotoViewer.r0().V0());
        gb4.c(this.currentAccount, jb4Var, str);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // nl6
    public final j15 j() {
        return getBaseSimpleGlass().c();
    }

    public final void j0(int i) {
        this.h0[i] = -1;
        bp7 bp7Var = this.b[i];
        Iterator it = this.g0.entrySet().iterator();
        while (it.hasNext()) {
            dp7 dp7Var = (dp7) ((Map.Entry) it.next()).getValue();
            if (dp7Var.c == i) {
                ArrayList arrayList = bp7Var.a;
                a77 a77Var = dp7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == a77Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(dp7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void k0() {
        sj3 sj3Var = this.y;
        if (sj3Var == null || !this.M) {
            return;
        }
        sj3Var.post(new qg7(sj3Var, (byte) 8));
        this.y.r.getText().clear();
        hl.u1(this.y.r);
        this.y.r.clearFocus();
        this.y.setCloseButtonVisible(false);
        Y0(false);
    }

    public final void l0(String str) {
        if (hl.g(str)) {
            e31.b0(this).i(xd6.M0(2131743839, null)).j();
        }
    }

    public final FrameLayout m0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(hl.M(24.0f), hl.M(24.0f), hl.M(24.0f), hl.M(24.0f));
        frameLayout.addView(linearLayout, rwe.e(-1, -2, 17));
        de0 de0Var = new de0(context);
        linearLayout.addView(de0Var, rwe.r(lq7.N1, lq7.N1, 1));
        qu6.d0(this.currentAccount).f2(de0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(i == 1 ? 2131747990 : i == 2 ? 2131747991 : 2131747992, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(hl.o());
        vsb.X(textView, xrb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = tn8.m(linearLayout, textView, rwe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(xd6.M0(i == 1 ? 2131747993 : i == 2 ? 2131747994 : 2131747995, null));
        m.setTextSize(14.0f);
        vsb.X(m, xrb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, rwe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final bh2 n0(Context context) {
        s59 s59Var = new s59(context);
        s59Var.f(R.raw.utyan_empty, lq7.N1, lq7.N1, null);
        s59Var.d();
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131745520, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(hl.o());
        vsb.X(textView, xrb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(xd6.M0(2131745527, null));
        textView2.setTextSize(14.0f);
        vsb.X(textView2, xrb.y6, getResourceProvider());
        textView2.setGravity(17);
        bh2 bh2Var = new bh2(context, textView, textView2, s59Var);
        bh2Var.setOrientation(1);
        bh2Var.setGravity(17);
        bh2Var.setPadding(hl.M(24.0f), hl.M(12.0f), hl.M(24.0f), hl.M(12.0f));
        bh2Var.addView(s59Var, rwe.t(lq7.N1, lq7.N1, 1, 0, 0, 0, 16));
        bh2Var.addView(textView, rwe.o(-1, -2));
        bh2Var.addView(textView2, rwe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return bh2Var;
    }

    @Override // x5d
    public final void o(a7d a7dVar) {
        int i = a7dVar.a.f(8).d;
        if (this.O == i) {
            return;
        }
        this.O = i;
        b1(false);
    }

    public final ap7 o0(Context context, int i) {
        bp7 bp7Var = this.b[i];
        ap7 ap7Var = new ap7(this, context, i, new f((Object) this, i, (Object) bp7Var, (Object) context, (byte) 7), new bf((Object) this, i, (Object) bp7Var, (byte) 10), new wg((Object) this, i, (byte) 16));
        ap7Var.setClipToPadding(false);
        ap7Var.setPadding(0, s0(), 0, t0(i));
        ap7Var.j(new wo7(this, i, ap7Var, bp7Var));
        this.glassEngine.b(ap7Var);
        return ap7Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.M) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        k0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, lq7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        while (true) {
            fb4[] fb4VarArr = this.Y;
            if (i >= fb4VarArr.length) {
                break;
            }
            fb4VarArr[i] = new fb4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        hl.e3(this.Z, 100L);
        String i2 = gb4.i(this.currentAccount);
        if (i2 != null) {
            gb4.e.postRunnable(new bv2(i2, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.g0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((dp7) it.next()).b);
        }
        hashMap.clear();
        x0();
        this.h = true;
        hl.r(this.Z);
        pb4 pb4Var = this.a0;
        pb4Var.e &= pb4Var.d;
        pb4Var.b();
        for (fb4 fb4Var : this.Y) {
            fb4Var.a.b(false);
            fb4Var.a();
        }
        pta ptaVar = this.U.c;
        if (ptaVar != null) {
            ptaVar.d();
        }
        Iterator it2 = this.V.values().iterator();
        while (it2.hasNext()) {
            pta ptaVar2 = ((cp7) it2.next()).c;
            if (ptaVar2 != null) {
                ptaVar2.d();
            }
        }
        Iterator it3 = this.W.values().iterator();
        while (it3.hasNext()) {
            pta ptaVar3 = ((cp7) it3.next()).c;
            if (ptaVar3 != null) {
                ptaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        ko7 ko7Var = this.R;
        if (ko7Var != null) {
            hl.r(ko7Var);
        }
        getNotificationCenter().n(this, lq7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (bp7 bp7Var : this.b) {
            mo7 mo7Var = bp7Var.t;
            if (mo7Var != null) {
                hl.r(mo7Var);
                bp7Var.t.run();
            }
            bp7Var.f = null;
            bp7Var.g = null;
            bp7Var.h = null;
            bp7Var.i = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            g15 g15Var = this.a;
            if (g15Var != null) {
                g15Var.a(getThemedColor(xrb.d6));
            }
            sj3 sj3Var = this.y;
            if (sj3Var != null) {
                sj3Var.updateColors();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            x0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        tb tbVar = this.i0;
        if (tbVar == null || tbVar.getVisibility() != 0) {
            return;
        }
        tb tbVar2 = this.i0;
        if (z) {
            f = 1.0f - f;
        }
        tbVar2.setAlpha(f);
    }

    public final jb4 p0(int i, a77 a77Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-a77.B0(a77Var.k)));
        long B0 = a77.B0(a77Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        bp7[] bp7VarArr = this.b;
        Integer num = (Integer) bp7VarArr[i].e.get(Q0(a77Var.k));
        return new jb4(B0, j, num != null ? num.intValue() : a77Var.e1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (hb4) bp7VarArr[i].d.get(Q0(a77Var.k)), gb4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout q0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(hl.M(220.0f));
        linearLayout.setMinimumHeight(hl.M(64.0f));
        int themedColor = getThemedColor(xrb.F8);
        int themedColor2 = getThemedColor(xrb.E8);
        int themedColor3 = getThemedColor(xrb.I5);
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 2) {
                return linearLayout;
            }
            boolean z = i2 == 0;
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(17);
            ImageView imageView = new ImageView(getParentActivity());
            imageView.setImageResource(z ? R.drawable.msg_rate_up : R.drawable.msg_rate_down);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, rwe.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(xd6.M0(z ? 2131747983 : 2131747978, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, rwe.t(-2, -2, 1, 0, 3, 0, 0));
            float M = hl.M(i);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            float[] fArr = new float[8];
            if (z) {
                fArr[0] = M;
                fArr[1] = M;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            } else {
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = M;
                fArr[3] = M;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            }
            gradientDrawable.setCornerRadii(fArr);
            linearLayout2.setBackground(new RippleDrawable(ColorStateList.valueOf(themedColor3), null, gradientDrawable));
            linearLayout2.setOnClickListener(new sw2(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, rwe.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void r0(int i, a77 a77Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-a77.B0(a77Var.k)));
        if (TextUtils.isEmpty(gd2.K(M0, false))) {
            sb = null;
        } else {
            String K = gd2.K(getMessagesController().M0(Long.valueOf(-a77.B0(a77Var.k))), false);
            String k = b00.k(new StringBuilder("https://"), getMessagesController().N2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = b00.l(k, "c/");
                l.append(-a77.B0(a77Var.k));
                l.append("/");
                l.append(a77Var.e1());
                sb = l.toString();
            } else {
                StringBuilder p = tn8.p(k, K, "/");
                p.append(a77Var.e1());
                sb = p.toString();
            }
        }
        dia diaVar = new dia(getParentActivity(), arrayList, null, gd2.V(M0), sb, false, this.resourceProvider);
        diaVar.n2 = new kp((Object) this, i, (Object) a77Var, (byte) 11);
        showDialog(diaVar);
    }

    public final int s0() {
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (cpaVar.getOccupyStatusBar() ? hl.m : 0);
    }

    public final int t0(int i) {
        int M = hl.M((y0() ? 60 : 0) + 72) + this.G;
        return i == 2 ? Math.max(M, this.O) : M;
    }

    @Override // nl6
    public final void u() {
        int currentPosition;
        bp7 bp7Var;
        ap7 ap7Var;
        if (this.N) {
            currentPosition = 2;
        } else {
            kr1 kr1Var = this.w;
            currentPosition = kr1Var != null ? kr1Var.getCurrentPosition() : -1;
        }
        if (currentPosition < 0 || (ap7Var = (bp7Var = this.b[currentPosition]).f) == null) {
            return;
        }
        if (ap7Var.f3.K0() < 2) {
            bp7Var.f.B0(0);
            return;
        }
        this.X[currentPosition] = null;
        my6 my6Var = bp7Var.g;
        if (my6Var == null) {
            ap7 ap7Var2 = bp7Var.f;
            my6Var = new my6(ap7Var2, ap7Var2.f3);
            bp7Var.g = my6Var;
        }
        my6Var.l(1);
        bp7Var.g.k(0, 0, false, false);
    }

    public final int u0() {
        cpa cpaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - hl.M(48.0f)) / 2) + ((cpaVar == null || !cpaVar.getOccupyStatusBar()) ? 0 : hl.m);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void x0() {
        tb tbVar = this.i0;
        if (tbVar == null || tbVar.getVisibility() != 0) {
            return;
        }
        this.i0.setVisibility(8);
        this.i0.setBackground(null);
        X0(true);
    }

    public final boolean y0() {
        if (this.f) {
            return true;
        }
        HashSet hashSet = this.d;
        return (hashSet.isEmpty() || hashSet.equals(this.e)) ? false : true;
    }

    @Override // nl6
    public final j15 z() {
        return getBaseSimpleGlass().d();
    }

    public final boolean z0() {
        if (this.U.b()) {
            return true;
        }
        Iterator it = this.V.values().iterator();
        while (it.hasNext()) {
            if (((cp7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.W.values().iterator();
        while (it2.hasNext()) {
            if (((cp7) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }

    @Override // x5d
    public final void v() {
    }
}

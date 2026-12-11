// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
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
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ms7 extends e implements ap6, nu7, had {
    public static final od4 F0 = new od4(null, 0, null);
    public final HashMap A0;
    public final int[] B0;
    public vb C0;
    public final hl4[] D0;
    public nl3 E;
    public tm0 E0;
    public float F;
    public ValueAnimator G;
    public int H;
    public dz8 I;
    public l61 J;
    public Boolean K;
    public cs7 L;
    public xta M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public mr7 S;
    public wta T;
    public boolean U;
    public final js7 V;
    public final HashMap W;
    public final HashMap X;
    public final es7[] Y;
    public final md4[] Z;
    public s45 a;
    public final mr7 a0;
    public final is7[] b;
    public final wd4 b0;
    public final ArrayList c;
    public String c0;
    public final HashSet d;
    public boolean d0;
    public final HashSet e;
    public int e0;
    public boolean f;
    public int f0;
    public boolean g0;
    public boolean h;
    public boolean h0;
    public byte i0;
    public final HashSet j0;
    public final HashSet k0;
    public int l0;
    public boolean m0;
    public boolean n;
    public HashSet n0;
    public final tt7 o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final HashSet r0;
    public boolean s;
    public final os7[] s0;
    public z99 t0;
    public z99 u0;
    public int v0;
    public int w;
    public boolean w0;
    public rs1 x;
    public boolean x0;
    public as7 y;
    public int y0;
    public xl5 z0;

    public ms7() {
        super(null);
        byte b = 0;
        this.b = new is7[]{new is7(), new is7(), new is7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = uma.R0;
        this.R = "";
        boolean z = li7.e1().getBoolean("news_expanded", false);
        this.U = z;
        float f = z ? 1.0f : 0.0f;
        this.V = new js7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new es7[3];
        this.Z = new md4[3];
        this.a0 = new mr7(this, (byte) 9);
        this.b0 = new wd4(new fu3((byte) 23), new hd4(nd4.i(this.currentAccount), b));
        this.e0 = -1;
        this.j0 = new HashSet();
        this.k0 = new HashSet();
        this.l0 = 1;
        this.o0 = new tt7(this.currentAccount, new nr7(this, (byte) 6));
        this.r0 = new HashSet();
        this.s0 = new os7[2];
        this.v0 = -1;
        this.y0 = -1;
        this.A0 = new HashMap();
        this.B0 = new int[]{-1, -1, -1};
        this.D0 = new hl4[2];
    }

    public static TLRPC.Message C1(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TLRPC.Message message = (TLRPC.Message) obj;
            if (message != null && !TextUtils.isEmpty(message.message)) {
                return message;
            }
        }
        return (TLRPC.Message) arrayList.get(0);
    }

    public static String E1(int i, ca7 ca7Var) {
        return i + "_" + ca7.B0(ca7Var.k) + "_" + ca7Var.f1();
    }

    public static String I1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(ca7.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void J0(int i, hl4 hl4Var, uk7 uk7Var, ArrayList arrayList) {
        if (uk7Var != null) {
            ArrayList arrayList2 = uk7Var.c;
            ArrayList arrayList3 = uk7Var.b;
            if (!arrayList3.isEmpty()) {
                li7.s1(i).k4(arrayList3, true);
            }
            if (!arrayList2.isEmpty()) {
                li7.s1(i).d4(arrayList2, true);
            }
        }
        hl4Var.b = uk7Var;
        hl4Var.c = arrayList;
        hl4Var.a = true;
        yb5 yb5Var = (yb5) hl4Var.d;
        hl4Var.d = null;
        if (yb5Var != null) {
            yb5Var.run();
        }
    }

    public static boolean S0(is7 is7Var) {
        ArrayList arrayList = is7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof TL_feed.TL_feedItemInterestCategories) {
                return true;
            }
        }
        return false;
    }

    public static boolean T0(is7 is7Var) {
        ArrayList arrayList = is7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof ca7) {
                return true;
            }
        }
        return false;
    }

    public static float V0(View view, float f) {
        int height;
        if (view instanceof oc4) {
            oc4 oc4Var = (oc4) view;
            if (f < 0.0f) {
                f = oc4Var.getProgress();
            }
            height = am.X1(Math.max(0.0f, Math.min(1.0f, f)), oc4Var.g0, oc4Var.h0);
        } else {
            if (view instanceof yb4) {
                yb4 yb4Var = (yb4) view;
                if (f < 0.0f) {
                    f = yb4Var.getProgress();
                }
                return (1.0f - yb4Var.g0) * am.X1(Math.max(0.0f, Math.min(1.0f, f)), yb4Var.S.p, yb4Var.T.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static boolean Z0(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
        int i;
        int i2;
        if (feedPosition2 == null || (i = feedPosition.date) > (i2 = feedPosition2.date)) {
            return true;
        }
        return i == i2 && feedPosition.id > feedPosition2.id;
    }

    public static void Z1(is7 is7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = is7Var.a;
            HashSet hashSet = is7Var.b;
            if (i >= arrayList.size()) {
                return;
            }
            if ((arrayList.get(i) instanceof ca7) && (i2 = i2 + 1) > 300) {
                int i3 = i - 1;
                ca7 ca7Var = (ca7) arrayList.remove(i);
                ArrayList arrayList2 = (ArrayList) is7Var.c.remove(ca7Var);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        ca7 ca7Var2 = (ca7) obj;
                        if (ca7Var2 != null && ca7Var2.k != null) {
                            hashSet.remove(ca7.B0(ca7Var2.k) + ":" + ca7Var2.k.id);
                        }
                    }
                } else if (ca7Var.k != null) {
                    hashSet.remove(ca7.B0(ca7Var.k) + ":" + ca7Var.k.id);
                }
                i = i3;
            }
            i++;
        }
    }

    public static void i0(cd4 cd4Var, int i, HashSet hashSet) {
        ArrayList arrayList = cd4Var.i;
        String l = tt7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = tt7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = hdc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = tt7.i(((zcc) obj).a);
            if (!i4.isEmpty() && !i4.equals(l2) && !arrayList3.contains(i4)) {
                arrayList3.add(i4);
            }
        }
        String language = Locale.getDefault().getLanguage();
        String lowerCase = TextUtils.isEmpty(language) ? "en" : language.toLowerCase();
        if (!lowerCase.equals(l2) && !arrayList3.contains(lowerCase)) {
            arrayList3.add(0, lowerCase);
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            String str = (String) obj2;
            if (!arrayList2.contains(str)) {
                arrayList2.add(str);
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!arrayList2.contains(str2)) {
                arrayList2.add(str2);
            }
        }
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            String str3 = (String) obj3;
            String A0 = xbc.A0(xbc.F0(str3, null, null, true));
            if (A0 == null) {
                A0 = str3;
            }
            arrayList.add(new ad4(A0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                cd4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131747923, null).concat(" ￼"));
        wo2 wo2Var = new wo2(R.drawable.news_chevron_down, 2);
        wo2Var.c(am.M(12.0f));
        spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new ad4(spannableStringBuilder, "more", null));
    }

    public static void l0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(r63.h).withEndAction(z ? null : new qa7(viewGroup, (byte) 13)).start();
    }

    public static void r0(is7 is7Var, List list, od4 od4Var) {
        HashMap hashMap = is7Var.d;
        if (od4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(I1(message))) {
                    hashMap.put(I1(message), od4Var);
                }
            }
        }
    }

    public final FrameLayout A0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(am.M(24.0f), am.M(24.0f), am.M(24.0f), am.M(24.0f));
        frameLayout.addView(linearLayout, b1f.e(-1, -2, 17));
        lf0 lf0Var = new lf0(context);
        linearLayout.addView(lf0Var, b1f.r(ru7.N1, ru7.N1, 1));
        rx6.d0(this.currentAccount).f2(lf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(i == 1 ? 2131747971 : i == 2 ? 2131747972 : 2131747973, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(am.o());
        hxb.X(textView, jwb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = zr8.m(linearLayout, textView, b1f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(jh6.M0(i == 1 ? 2131747974 : i == 2 ? 2131747975 : 2131747976, null));
        m.setTextSize(14.0f);
        hxb.X(m, jwb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, b1f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void A1(int i) {
        if (i == 0 || i == 1) {
            is7 is7Var = this.b[i];
            if (i == 1 && is7Var.E) {
                is7Var.E = false;
                d2(1, true);
                u1(1, true);
            } else {
                is7Var.f.clear();
                d2(i, true);
                M1(i);
            }
        }
    }

    @Override // ap6
    public final v45 B() {
        return getBaseSimpleGlass().f();
    }

    public final qi2 B0(Context context) {
        ca9 ca9Var = new ca9(context);
        ca9Var.f(R.raw.utyan_empty, ru7.N1, ru7.N1, null);
        ca9Var.d();
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131745456, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(am.o());
        hxb.X(textView, jwb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(jh6.M0(2131745463, null));
        textView2.setTextSize(14.0f);
        hxb.X(textView2, jwb.y6, getResourceProvider());
        textView2.setGravity(17);
        qi2 qi2Var = new qi2(context, textView, textView2, ca9Var);
        qi2Var.setOrientation(1);
        qi2Var.setGravity(17);
        qi2Var.setPadding(am.M(24.0f), am.M(12.0f), am.M(24.0f), am.M(12.0f));
        qi2Var.addView(ca9Var, b1f.t(ru7.N1, ru7.N1, 1, 0, 0, 0, 16));
        qi2Var.addView(textView, b1f.o(-1, -2));
        qi2Var.addView(textView2, b1f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return qi2Var;
    }

    public final void B1(ns7 ns7Var) {
        os7 os7Var;
        if (TextUtils.isEmpty(ns7Var.f) || getParentActivity() == null) {
            return;
        }
        os7[] os7VarArr = this.s0;
        int length = os7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                os7Var = null;
                break;
            }
            os7Var = os7VarArr[i];
            if (os7Var != null && (os7Var.d.contains(ns7Var) || os7Var.c.contains(ns7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (os7Var != null) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = ns7Var.b.random_id;
            tL_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(os7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
        }
        v11.t(getParentActivity(), Uri.parse(ns7Var.f), true, false, false, null, null, false, getMessagesController().n4.K2.f, false, false);
    }

    public final hs7 C0(Context context, int i) {
        is7 is7Var = this.b[i];
        hs7 hs7Var = new hs7(this, context, i, new f((Object) this, i, (Object) is7Var, (Object) context, (byte) 7), new vf((Object) this, i, (Object) is7Var, (byte) 10), new ph((Object) this, i, (byte) 16));
        hs7Var.setClipToPadding(false);
        hs7Var.setPadding(0, N0(), 0, O0(i));
        hs7Var.j(new ds7(this, i, hs7Var, is7Var));
        this.glassEngine.b(hs7Var);
        return hs7Var;
    }

    public final void D0(Context context, int i) {
        is7 is7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        ks7 ks7Var = new ks7(context);
        tm0 tm0Var = this.E0;
        tm0 tm0Var2 = tm0Var;
        if (tm0Var == null) {
            s45 s45Var = new s45();
            this.a = s45Var;
            s45Var.a(getThemedColor(jwb.d6));
            tm0 tm0Var3 = new tm0(s45Var, s45Var, s45Var);
            this.E0 = tm0Var3;
            tm0Var2 = tm0Var3;
        }
        rm0 c = tm0Var2.c(ks7Var, new km0(jwb.d6, this.resourceProvider), false);
        c.r(am.M(8.0f));
        c.s(am.M(22.0f));
        ks7Var.setBackground(c);
        ks7Var.setPadding(am.M(11.0f), am.M(11.0f), am.M(11.0f), am.M(11.0f));
        n7f.b(ks7Var, 0.02f, 1.2f);
        int i2 = jwb.Hi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(am.M(14.0f), 0, am.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = am.M(19.0f);
        int themedColor2 = getThemedColor(jwb.Di);
        int r1 = jwb.r1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(jwb.i0(M, M, M, M, themedColor2, r1, r1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, b1f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(am.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(jh6.M0(2131747958, null));
        linearLayout.addView(textView, b1f.t(-2, -2, 16, 5, 0, 0, 0));
        ks7Var.addView(linearLayout, b1f.e(-2, -1, 17));
        ks7Var.setOnClickListener(new w0(this, i, (byte) 14));
        ks7Var.setVisibility(4);
        ks7Var.setAlpha(0.0f);
        frameLayout.addView(ks7Var, b1f.e(-2, -1, 17));
        is7Var.j = frameLayout;
        is7Var.k = ks7Var;
        is7Var.l = linearLayout;
        is7Var.m = imageView;
        is7Var.n = textView;
        is7Var.o = Boolean.FALSE;
    }

    public final void D1(int i) {
        hs7 hs7Var;
        int height;
        int i2;
        int i3;
        os7 os7Var;
        View view;
        Integer num;
        os7 h0 = h0(i);
        is7 is7Var = this.b[i];
        if (h0 != null) {
            ArrayList arrayList = h0.d;
            ArrayList arrayList2 = h0.c;
            if (this.h) {
                return;
            }
            hs7 hs7Var2 = is7Var.g;
            HashMap hashMap = is7Var.J;
            if (hs7Var2 == null || !is7Var.t) {
                return;
            }
            if ((is7Var.s && is7Var.x) || is7Var.v || Y0() || (height = (hs7Var = is7Var.g).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < hs7Var.getChildCount(); i4++) {
                View childAt = hs7Var.getChildAt(i4);
                if (childAt instanceof oc4) {
                    oc4 oc4Var = (oc4) childAt;
                    if (oc4Var.getMessage() != null) {
                        String I1 = I1(oc4Var.getMessage().k);
                        hashMap2.put(I1, childAt);
                        hashMap.put(I1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = is7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof ca7) {
                    arrayList3.add(I1(((ca7) obj).k));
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
                ns7 ns7Var = arrayList.isEmpty() ? null : (ns7) j10.g(i6, arrayList);
                int indexOf = ns7Var == null ? -1 : arrayList3.indexOf(ns7Var.i);
                if (ns7Var == null) {
                    i2 = i6;
                    i3 = h0.e;
                } else {
                    if (indexOf < 0) {
                        break;
                    }
                    i2 = i6;
                    i3 = h0.f;
                }
                int i9 = i3 + indexOf;
                int size4 = (ns7Var == null || !is7Var.u) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    os7Var = h0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && ns7Var != null) {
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
                    if (i10 >= i9 && (ns7Var == null || f2 >= (height << 1))) {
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
                    h0 = os7Var;
                }
                i10 = -1;
                if (i10 < 0 && ns7Var == null && is7Var.u) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                ns7 ns7Var2 = (ns7) arrayList2.remove(0);
                ns7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(ns7Var2);
                i6 = i2;
                i8 = i6;
                h0 = os7Var;
            }
            i2 = i6;
            if (i8 != 0) {
                a2(is7Var);
            }
            ns7 ns7Var3 = arrayList.isEmpty() ? null : (ns7) j10.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (ns7Var3 == null || (arrayList3.indexOf(ns7Var3.i) <= i7 && !is7Var.u)) {
                    K1(i);
                }
            }
        }
    }

    public final void E0(String str) {
        HashSet g = et7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            et7.o(this.currentAccount, g);
            et7.k(this.currentAccount, null);
        }
        q0();
        boolean[] zArr = new boolean[1];
        m41.b0(this).K(R.raw.msg_translate, xbc.z0(am.V2(jh6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, xbc.F0(str, zArr, null, true)))), jh6.M0(2131745145, null), new mr7(this, (byte) 14)).j();
    }

    public final String F0(int i, ca7 ca7Var) {
        String j;
        if (i == 0 && ca7Var != null && tt7.f(this.currentAccount)) {
            TLRPC.Message message = ca7Var.k;
            tt7 tt7Var = this.o0;
            if (tt7Var.k(message) != 0 && (j = tt7Var.j(ca7Var.k)) != null && !"?".equals(j) && xbc.F0(j, null, null, false) != null) {
                return j;
            }
        }
        return null;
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
    public final void F1(int i) {
        rhc rhcVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<ca7> arrayList;
        TLRPC.PhotoSize x;
        mc4 mc4Var;
        if (this.h || i < 0) {
            return;
        }
        is7[] is7VarArr = this.b;
        if (i < is7VarArr.length) {
            is7 is7Var = is7VarArr[i];
            hs7 hs7Var = is7Var.g;
            ArrayList arrayList2 = is7Var.a;
            if (hs7Var == null || (rhcVar = hs7Var.h3) == null || arrayList2.isEmpty() || (M0 = hs7Var.g3.M0()) < 0) {
                return;
            }
            int[] iArr = this.B0;
            if (M0 != iArr[i]) {
                iArr[i] = M0;
                while (true) {
                    z = false;
                    if (M0 < 0) {
                        break;
                    }
                    ggc G = rhcVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof ca7) {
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
                gf4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof ca7) {
                        i4++;
                        ca7 ca7Var = (ca7) obj2;
                        ArrayList arrayList3 = (ArrayList) is7Var.c.get(ca7Var);
                        js7 js7Var = (js7) this.W.get(E1(i, ca7Var));
                        if (js7Var == null) {
                            js7Var = this.V;
                        }
                        boolean z2 = js7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(ca7Var);
                        ?? r9 = z;
                        for (ca7 ca7Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = oc4.R0;
                                int a1 = z2 ? am.a1(z) : am.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = oc4.s(ca7Var2);
                                is7 is7Var2 = is7Var;
                                if (s != null) {
                                    TLRPC.PhotoSize x2 = gf4.x(s.sizes, a1, z3, null, true);
                                    if (x2 != null && x2.location != null) {
                                        mc4Var = new mc4(vs5.i(x2, s), x2);
                                    }
                                    mc4Var = null;
                                } else {
                                    TLRPC.Document F02 = ca7Var2.F0();
                                    if (F02 != null && (x = gf4.x(F02.thumbs, a1, z3, null, true)) != null && x.location != null) {
                                        mc4Var = new mc4(vs5.c(x, F02), x);
                                    }
                                    mc4Var = null;
                                }
                                if (mc4Var == null) {
                                    is7Var = is7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = mc4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String s2 = gf4.s(null, photoSize);
                                    if (!TextUtils.isEmpty(s2)) {
                                        HashMap hashMap = this.A0;
                                        if (!hashMap.containsKey(s2)) {
                                            fileLoader.getClass();
                                            if (!gf4.L(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(s2, new ls7(ca7Var, photoSize, i));
                                                fileLoader.X(mc4Var.a, ca7Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    is7Var = is7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    is7Var = is7Var;
                    z = false;
                }
            }
        }
    }

    @Override // ap6
    public final void G() {
        x0();
        rs1 rs1Var = this.x;
        if (rs1Var != null) {
            x1(rs1Var.getCurrentPosition());
        }
    }

    public final qd4 G0(int i, ca7 ca7Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-ca7.B0(ca7Var.k)));
        long B0 = ca7.B0(ca7Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        is7[] is7VarArr = this.b;
        Integer num = (Integer) is7VarArr[i].e.get(I1(ca7Var.k));
        return new qd4(B0, j, num != null ? num.intValue() : ca7Var.f1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (od4) is7VarArr[i].d.get(I1(ca7Var.k)), nd4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final void G1(hw1 hw1Var, int i, ca7 ca7Var) {
        qd4 G0 = G0(i, ca7Var, "open_post", null);
        od4 od4Var = G0.f;
        if (od4Var != null) {
            hw1Var.Lb = new c01(od4Var, new int[]{G0.d}, ca7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        hw1Var.Mb = G0;
    }

    public final LinearLayout H0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(am.M(220.0f));
        linearLayout.setMinimumHeight(am.M(64.0f));
        int themedColor = getThemedColor(jwb.F8);
        int themedColor2 = getThemedColor(jwb.E8);
        int themedColor3 = getThemedColor(jwb.I5);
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
            linearLayout2.addView(imageView, b1f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(jh6.M0(z ? 2131747963 : 2131747956, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, b1f.t(-2, -2, 1, 0, 3, 0, 0));
            float M = am.M(i);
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
            linearLayout2.setOnClickListener(new ly2(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, b1f.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final c8 H1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(ru7.p2);
        c8Var.setOnClickListener(new gx5(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final int I0(int i) {
        is7 is7Var = this.b[i];
        hs7 hs7Var = is7Var.g;
        int i2 = -1;
        if (hs7Var != null && hs7Var.getChildCount() != 0) {
            int round = Math.round(P0(i));
            for (int i3 = 0; i3 < is7Var.g.getChildCount(); i3++) {
                View childAt = is7Var.g.getChildAt(i3);
                is7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > am.M(1.0f) + round && (i2 < 0 || S < i2)) {
                    i2 = S;
                }
            }
        }
        return i2;
    }

    public final void J1(qd4 qd4Var) {
        this.b0.b();
        String i = nd4.i(this.currentAccount);
        if (i != null) {
            nd4.e.postRunnable(new gd4(i, qd4Var, (byte) 0));
        }
    }

    public final void K0() {
        if (li7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        li7.s1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.w0 = true;
        this.x0 = this.V.b > 0.5f;
        is7[] is7VarArr = this.b;
        a2(is7VarArr[0]);
        a2(is7VarArr[1]);
    }

    public final void K1(int i) {
        os7 h0 = h0(i);
        if (h0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        lr7 lr7Var = new lr7(this, i, (byte) 1);
        if (h0.g || h0.h || !h0.c.isEmpty()) {
            return;
        }
        h0.g = true;
        TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
        tL_feed_getSponsoredMessages.for_you = h0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(h0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new sc((byte) 0), new yf7(h0, lr7Var, (byte) 3));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r0.equals(r4.e) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int L0() {
        if (!this.N) {
            rs1 rs1Var = this.x;
            int currentPosition = rs1Var != null ? rs1Var.getCurrentPosition() : 0;
            if (currentPosition == 0) {
                if (!this.f) {
                    if (S0(this.b[0]) && !this.c.isEmpty()) {
                        HashSet hashSet = this.d;
                        if (!hashSet.isEmpty()) {
                        }
                    }
                    if (this.p0 && !this.q0) {
                        return 3;
                    }
                }
                return 1;
            }
            if (currentPosition == 1 && this.i0 == 0 && this.m0 && V1() == 2 && !this.j0.equals(this.k0)) {
                return 2;
            }
        }
        return 0;
    }

    public final void L1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            is7 is7Var = this.b[i];
            zk7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = is7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof ca7) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    ca7 ca7Var = (ca7) obj;
                    ArrayList arrayList3 = (ArrayList) is7Var.c.get(ca7Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = ca7Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            ca7 ca7Var2 = (ca7) obj2;
                            if (ca7Var2 != null && (message = ca7Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            TL_feed.FeedPosition feedPosition = is7Var.G;
            TL_feed.FeedPosition feedPosition2 = is7Var.H;
            messagesStorage.getClass();
            messagesStorage.a.b(new ad7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) feedPosition, (Object) feedPosition2, (byte) 23));
        }
    }

    public final void M0(int i, ca7 ca7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-ca7.B0(ca7Var.k)));
        if (TextUtils.isEmpty(ve2.K(M0, false))) {
            sb = null;
        } else {
            String K = ve2.K(getMessagesController().M0(Long.valueOf(-ca7.B0(ca7Var.k))), false);
            String k = j10.k(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = j10.l(k, "c/");
                l.append(-ca7.B0(ca7Var.k));
                l.append("/");
                l.append(ca7Var.f1());
                sb = l.toString();
            } else {
                StringBuilder p = zr8.p(k, K, "/");
                p.append(ca7Var.f1());
                sb = p.toString();
            }
        }
        gma gmaVar = new gma(getParentActivity(), arrayList, null, ve2.V(M0), sb, false, this.resourceProvider);
        gmaVar.j2 = new jq((Object) this, i, (Object) ca7Var, (byte) 10);
        showDialog(gmaVar);
    }

    public final void M1(int i) {
        is7 is7Var;
        hs7 hs7Var;
        if (i >= 0) {
            is7[] is7VarArr = this.b;
            if (i >= is7VarArr.length || (hs7Var = (is7Var = is7VarArr[i]).g) == null) {
                return;
            }
            if (hs7Var.g3.K0() < 2) {
                is7Var.g.C0(0);
                return;
            }
            this.Y[i] = null;
            n17 n17Var = is7Var.h;
            if (n17Var == null) {
                hs7 hs7Var2 = is7Var.g;
                n17Var = new n17(hs7Var2, hs7Var2.g3);
                is7Var.h = n17Var;
                n17Var.h = new jr7(this);
                n17Var.i = new ly3(this, (byte) 1);
            }
            n17Var.e(1);
            is7Var.h.d(0, 0, false, false);
        }
    }

    public final int N0() {
        qta qtaVar = this.simpleActionBar;
        if (qtaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (qtaVar.getOccupyStatusBar() ? am.m : 0);
    }

    public final void N1(String str) {
        if (str.equals(this.R)) {
            return;
        }
        this.R = str;
        is7[] is7VarArr = this.b;
        is7 is7Var = is7VarArr[2];
        mr7 mr7Var = this.S;
        if (mr7Var != null) {
            am.r(mr7Var);
        }
        this.S = null;
        is7Var.a.clear();
        is7Var.b.clear();
        is7Var.c.clear();
        is7Var.d.clear();
        u0(2);
        is7Var.e.clear();
        is7Var.p = null;
        is7Var.t = false;
        is7Var.v = false;
        is7Var.u = false;
        is7Var.w = false;
        a2(is7Var);
        byte b = 1;
        boolean z = this.N && !TextUtils.isEmpty(this.R);
        if (this.O != z) {
            this.O = z;
            hs7 hs7Var = is7VarArr[2].g;
            l0(this.x, !z);
            l0(hs7Var, z);
            if (z) {
                hs7Var.z0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new pr7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        mr7 mr7Var2 = new mr7(this, b);
        this.S = mr7Var2;
        am.g3(mr7Var2, 500L);
    }

    public final int O0(int i) {
        int M = am.M((L0() != 0 ? 60 : 0) + 72) + this.H;
        return i == 2 ? Math.max(M, this.P) : M;
    }

    public final float O1(int i) {
        hs7 hs7Var;
        View m;
        int M = am.M(48.0f);
        if (i < 0 || i >= 2 || (hs7Var = this.b[i].g) == null || hs7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (hs7Var.g3.K0() > 0 || (m = hs7Var.g3.m(0)) == null || (hs7Var.W1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, hs7Var.getPaddingTop() - m.getY()));
    }

    public final float P0(int i) {
        return Math.max(N0(), ((am.M(48.0f) + (N0() - am.M(9.0f))) - am.M(4.0f)) - O1(i));
    }

    public final void P1(int i, ca7 ca7Var, boolean z) {
        J1(G0(i, ca7Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            ku2.u(null, 2131747962, m41.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        et7.m(this.currentAccount, -ca7.B0(ca7Var.k), new nr7(this, (byte) 4), true);
        is7 is7Var = this.b[i];
        if (is7Var.a.remove(ca7Var)) {
            is7Var.c.remove(ca7Var);
            a2(is7Var);
        }
        ku2.u(null, 2131747955, m41.b0(this), R.raw.news_thumb_down, 36);
    }

    @Override // had
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        b2(false);
    }

    public final int Q0() {
        qta qtaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - am.M(48.0f)) / 2) + ((qtaVar == null || !qtaVar.getOccupyStatusBar()) ? 0 : am.m);
    }

    public final void Q1(boolean z, boolean z2) {
        is7[] is7VarArr;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.B0, -1);
            c2(true);
            li7.e1().edit().putBoolean("news_expanded", z).apply();
            R0();
            int i = 0;
            while (true) {
                is7VarArr = this.b;
                if (i >= is7VarArr.length) {
                    break;
                }
                es7[] es7VarArr = this.Y;
                if (z2) {
                    es7 es7Var = es7VarArr[i];
                    if (es7Var != null) {
                        es7Var.d = false;
                    }
                } else {
                    es7VarArr[i] = v0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.W.values().iterator();
            while (it.hasNext()) {
                ((js7) it.next()).a(f);
            }
            this.V.a(f);
            if (li7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) || this.w0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                a2(is7VarArr[i2]);
            }
        }
    }

    public final void R0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void R1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof bp6) {
                    ((bp6) eVar).F.a(z, true);
                }
            }
        }
    }

    @Override // had
    public final View S() {
        return this.fragmentView;
    }

    public final void S1(boolean z) {
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            N1("");
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new pr7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(r63.h);
        this.G.start();
        d2(0, true);
        d2(1, true);
        b2(true);
    }

    public final void T1(yb4 yb4Var) {
        final ns7 ad = yb4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final uz5 L = uz5.L(this, yb4Var);
                uz5 M = L.M();
                c8 c8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, jh6.M0(2131753742, null), new vo1(L, b), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = v11.x(parse, null, null, v11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: vr7
                        public final /* synthetic */ ms7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            ns7 ns7Var = ad;
                            uz5 uz5Var = L;
                            ms7 ms7Var = this.b;
                            switch (b2) {
                                case 0:
                                    uz5Var.v();
                                    ms7Var.B1(ns7Var);
                                    break;
                                default:
                                    ms7Var.o1(uz5Var, ns7Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        zm textView = c8Var2.getTextView();
                        textView.setMaxWidth(am.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, (byte) 5));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new wr7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b2 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new wr7(this, ad, b2), false);
                }
                L.b(R.drawable.msg_channel, jh6.M0(2131744824, null), new j20(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, jh6.M0(2131751726, null), new wr7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, jh6.M0(2131754939, null), new mr7(this, (byte) 4), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, jh6.M0(2131745886, null), new Runnable(this) { // from class: vr7
                        public final /* synthetic */ ms7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            ns7 ns7Var = ad;
                            uz5 uz5Var = L;
                            ms7 ms7Var = this.b;
                            switch (b22) {
                                case 0:
                                    uz5Var.v();
                                    ms7Var.B1(ns7Var);
                                    break;
                                default:
                                    ms7Var.o1(uz5Var, ns7Var);
                                    break;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.I;
                if (linearLayout != null) {
                    c8 c8Var3 = null;
                    for (int i = 0; i < linearLayout.getChildCount(); i++) {
                        if (linearLayout.getChildAt(i) instanceof c8) {
                            if (c8Var == null) {
                                c8Var = (c8) linearLayout.getChildAt(i);
                            }
                            c8Var3 = (c8) linearLayout.getChildAt(i);
                        }
                    }
                    if (c8Var != null) {
                        c8Var.n(12, true, c8Var == c8Var3);
                    }
                    if (c8Var3 != null && c8Var3 != c8Var) {
                        c8Var3.n(12, false, true);
                    }
                }
                int M2 = am.M(16.0f) + am.M(8.0f) + (am.M(48.0f) * (tL_sponsoredMessage.can_report ? (byte) 4 : (byte) 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int N0 = N0() + iArr[1];
                int M3 = am.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int height = (this.fragmentView.getRootView().getHeight() - N0) - M3;
                int width = yb4Var.getWidth();
                int height2 = yb4Var.getHeight();
                float M4 = width - am.M(16.0f);
                float f = width;
                float w = xz6.w((height - M2) - am.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = am.M(22.0f) / w;
                R0();
                L.Z(new fs7(M5, w, getThemedColor(jwb.d6)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = w;
                L.a0 = true;
                L.W = N0;
                L.X = M3;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - w) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final xm0 U0(boolean z) {
        xm0 xm0Var = new xm0(this.resourceProvider);
        xm0Var.e = new k47((byte) 29);
        xm0Var.d(285212672, 117440511);
        xm0Var.c(TLObject.FLAG_29, 301989887);
        xm0Var.b(TLObject.FLAG_29, 83886079);
        float O = am.O(z ? 1.75f : 2.667f);
        float O2 = am.O(z ? 0.6f : 0.85f);
        xm0Var.n = O;
        xm0Var.r = O2;
        float O3 = am.O(0.4f);
        float O4 = am.O(0.4f);
        xm0Var.f = O3;
        xm0Var.h = O4;
        return xm0Var;
    }

    public final void U1() {
        qta qtaVar;
        View backButton;
        hs7 hs7Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (qtaVar = this.simpleActionBar) == null || (backButton = qtaVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        xl5 xl5Var = this.z0;
        if (xl5Var != null) {
            xl5Var.f(true);
        }
        xl5 xl5Var2 = new xl5(getParentActivity(), 1);
        xl5Var2.q(true);
        xl5Var2.d = 3500L;
        xl5Var2.U = true;
        xl5Var2.e = true;
        xl5Var2.r(12.0f);
        xl5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
        xl5Var2.v(14.0f);
        xl5Var2.g1 = am.O(16.0f);
        xl5Var2.E = am.O(7.0f);
        xl5Var2.F = am.O(6.0f);
        xl5Var2.h1 = am.O(2.5f);
        xl5Var2.i1 = am.O(4.0f);
        this.z0 = xl5Var2;
        xl5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, am.M(8.0f), 0);
        rs1 rs1Var = this.x;
        is7 is7Var = this.b[rs1Var != null ? rs1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (hs7Var = is7Var.g) == null) {
            xl5Var2.l(getBaseSimpleGlass().c);
        } else {
            xl5Var2.V0 = hs7Var;
            xl5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131747940, null));
        spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) jh6.M0(2131747939, null));
        xl5Var2.u(spannableStringBuilder);
        xl5Var2.r0 = new fk7(this, xl5Var2, (byte) 9);
        ((FrameLayout) this.fragmentView).addView(xl5Var2, b1f.e(-1, ru7.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        xl5Var2.p(0.0f, scaleX - xl5Var2.getPaddingLeft());
        xl5Var2.setTranslationY((height - am.O(1.67f)) + am.M(4.0f));
        xl5Var2.w();
    }

    public final int V1() {
        byte b = this.i0;
        if (b != 0) {
            return b;
        }
        if (li7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) || et7.b(this.currentAccount) <= 0) {
            return (li7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || et7.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    public final void W0() {
        vb vbVar = this.C0;
        if (vbVar == null || vbVar.getVisibility() != 0) {
            return;
        }
        this.C0.setVisibility(8);
        this.C0.setBackground(null);
        R1(true);
    }

    public final HashSet W1() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof ca7) {
                long B0 = ca7.B0(((ca7) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && et7.h(this.currentAccount, B0)) {
                    hashSet.add(Long.valueOf(B0));
                }
            }
        }
        return hashSet;
    }

    @Override // org.telegram.ui.ActionBar.e, ap6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (c1(z) || a1() || motionEvent.getPointerCount() > 1) {
            return false;
        }
        if (!this.O) {
            rs1 rs1Var = this.x;
            if (rs1Var == null || this.simpleActionBar == null || rs1Var.p()) {
                return false;
            }
            this.simpleActionBar.getLocationOnScreen(new int[2]);
            if (motionEvent.getRawY() >= this.simpleActionBar.getHeight() + r0[1] && !z && this.x.getCurrentPosition() > 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean X0(int i) {
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return false;
        }
        is7 is7Var = this.b[i];
        if ((i != 2 && !is7Var.B) || !is7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !is7Var.x) {
            return is7Var.s || !is7Var.t;
        }
        return false;
    }

    public final void X1(int i) {
        hs7 hs7Var;
        if (this.h || this.N) {
            return;
        }
        if (i == 0 || i == 1) {
            rs1 rs1Var = this.x;
            if (rs1Var == null || rs1Var.getCurrentPosition() == i) {
                is7 is7Var = this.b[i];
                HashSet hashSet = is7Var.f;
                if (hashSet.isEmpty() || (hs7Var = is7Var.g) == null || hs7Var.getChildCount() == 0) {
                    return;
                }
                hs7 hs7Var2 = is7Var.g;
                int round = Math.round(P0(i));
                int height = hs7Var2.getHeight() - hs7Var2.getPaddingBottom();
                View m = hs7Var2.g3.m(0);
                if (m == null || m.getTop() < round - am.M(1.0f)) {
                    int i2 = -1;
                    if (hs7Var2.canScrollVertically(-1)) {
                        for (int i3 = 0; i3 < hs7Var2.getChildCount(); i3++) {
                            View childAt = hs7Var2.getChildAt(i3);
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && childAt.getTop() >= round - am.M(1.0f) && childAt.getBottom() <= am.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                i2 = S;
                            }
                        }
                        if (i2 >= 0) {
                            HashSet hashSet2 = new HashSet();
                            for (int i4 = 0; i4 < i2; i4++) {
                                ggc G = hs7Var2.h3.G(i4);
                                if (G != null) {
                                    Object obj = G.H;
                                    if (obj instanceof ca7) {
                                        String I1 = I1(((ca7) obj).k);
                                        if (hashSet.contains(I1)) {
                                            hashSet2.add(I1);
                                        }
                                    }
                                }
                            }
                            hashSet.retainAll(hashSet2);
                            return;
                        }
                        return;
                    }
                }
                hashSet.clear();
            }
        }
    }

    public final boolean Y0() {
        if (this.V.b()) {
            return true;
        }
        Iterator it = this.W.values().iterator();
        while (it.hasNext()) {
            if (((js7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            if (((js7) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }

    public final void Y1(int i) {
        is7 is7Var;
        hs7 hs7Var;
        tt7 tt7Var;
        if (i != 0 || !tt7.f(this.currentAccount) || (hs7Var = (is7Var = this.b[i]).g) == null || hs7Var.h3 == null) {
            return;
        }
        int K0 = hs7Var.g3.K0();
        int M0 = is7Var.g.g3.M0();
        if (K0 >= 0) {
            int size = is7Var.g.h3.E.size();
            while (true) {
                tt7Var = this.o0;
                byte b = 1;
                if (K0 > M0 || K0 >= size) {
                    break;
                }
                ggc G = is7Var.g.h3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof ca7) {
                        TLRPC.Message message = ((ca7) obj).k;
                        int i2 = tt7Var.a;
                        if (tt7.d(message) && tt7.f(i2) && !tt7Var.l) {
                            rt7.b(i2).c(new ot7(tt7Var, message, b));
                        }
                    }
                }
                K0++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                ggc G2 = is7Var.g.h3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof ca7) {
                        TLRPC.Message message2 = ((ca7) obj2).k;
                        int i5 = tt7Var.a;
                        if (tt7.d(message2) && tt7.f(i5) && !tt7Var.l) {
                            String g = tt7.g(message2);
                            if (!tt7Var.c.containsKey(g) && !tt7Var.d.containsKey(g)) {
                                rt7.b(i5).c(new ot7(tt7Var, message2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final boolean a1() {
        for (is7 is7Var : this.b) {
            hs7 hs7Var = is7Var.g;
            if (hs7Var != null && hs7Var.v3) {
                return true;
            }
        }
        return false;
    }

    public final void a2(is7 is7Var) {
        hs7 hs7Var = is7Var.g;
        if (hs7Var != null) {
            hs7Var.h3.O(true);
        }
        if (is7Var.g == null || !tt7.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            is7[] is7VarArr = this.b;
            if (i >= is7VarArr.length) {
                i = -1;
                break;
            } else if (is7VarArr[i] == is7Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            is7Var.g.post(new lr7(this, i, b));
        }
    }

    public final boolean b1(int i, ca7 ca7Var) {
        js7 js7Var = (js7) this.W.get(E1(i, ca7Var));
        return (js7Var != null ? js7Var.b : this.V.b) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        if (r12.I.getVisibility() != (r0 ? 0 : 8)) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b2(boolean z) {
        int O0;
        int L0;
        boolean z2 = L0() != 0;
        if (this.I != null) {
            Boolean bool = this.K;
            boolean z3 = bool == null || bool.booleanValue() != z2;
            if (!z3) {
                if (!z) {
                }
                this.I.setEnabled((z2 || this.f) ? false : true);
                this.J.setLoading(this.f);
                L0 = L0();
                if (L0 != 0) {
                    this.l0 = L0;
                }
                int i = this.l0;
                int size = (i != 2 ? this.j0 : i == 3 ? this.r0 : this.d).size();
                int i2 = this.l0;
                String M0 = jh6.M0((i2 != 2 || i2 == 3) ? 2131747927 : 2131747951, null);
                this.J.i(M0, z, true);
                this.J.c(size, z);
                this.I.setContentDescription(M0 + ", " + size);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I.getLayoutParams();
                layoutParams.bottomMargin = am.M(72.0f) + this.H;
                this.I.setLayoutParams(layoutParams);
            }
            this.K = Boolean.valueOf(z2);
            this.I.animate().cancel();
            if (z && z3) {
                dz8 dz8Var = this.I;
                if (z2) {
                    if (dz8Var.getVisibility() != 0) {
                        this.I.setAlpha(0.0f);
                        this.I.setScaleX(0.7f);
                        this.I.setScaleY(0.7f);
                        this.I.setTranslationY(am.M(10.0f));
                    }
                    this.I.setVisibility(0);
                    this.I.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(r63.h).withEndAction(null).start();
                } else {
                    dz8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(am.M(10.0f)).setDuration(320L).setInterpolator(r63.h).withEndAction(new mr7(this, (byte) 18)).start();
                }
            } else {
                this.I.setAlpha(z2 ? 1.0f : 0.0f);
                this.I.setScaleX(z2 ? 1.0f : 0.7f);
                this.I.setScaleY(z2 ? 1.0f : 0.7f);
                this.I.setTranslationY(z2 ? 0.0f : am.M(10.0f));
                this.I.setVisibility(z2 ? 0 : 8);
            }
            this.I.setEnabled((z2 || this.f) ? false : true);
            this.J.setLoading(this.f);
            L0 = L0();
            if (L0 != 0) {
            }
            int i3 = this.l0;
            int size2 = (i3 != 2 ? this.j0 : i3 == 3 ? this.r0 : this.d).size();
            int i22 = this.l0;
            String M02 = jh6.M0((i22 != 2 || i22 == 3) ? 2131747927 : 2131747951, null);
            this.J.i(M02, z, true);
            this.J.c(size2, z);
            this.I.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams2.bottomMargin = am.M(72.0f) + this.H;
            this.I.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            is7[] is7VarArr = this.b;
            if (i4 >= is7VarArr.length) {
                return;
            }
            is7 is7Var = is7VarArr[i4];
            if (is7Var.g != null && is7Var.g.getPaddingBottom() != (O0 = O0(i4))) {
                hs7 hs7Var = is7Var.g;
                hs7Var.setPadding(0, hs7Var.getPaddingTop(), 0, O0);
                ViewGroup viewGroup = is7Var.p;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i4++;
        }
    }

    public final boolean c1(boolean z) {
        hs7 hs7Var;
        is7 is7Var;
        if (jh6.a0 != z) {
            return false;
        }
        boolean z2 = this.O;
        is7[] is7VarArr = this.b;
        if (z2) {
            is7Var = is7VarArr[2];
        } else {
            rs1 rs1Var = this.x;
            if (rs1Var == null) {
                hs7Var = null;
                return zr8.A(hs7Var) && hs7Var.p3;
            }
            is7Var = is7VarArr[rs1Var.getCurrentPosition()];
        }
        hs7Var = is7Var.g;
        if (zr8.A(hs7Var)) {
            return false;
        }
    }

    public final void c2(boolean z) {
        xta xtaVar = this.M;
        if (xtaVar != null) {
            xtaVar.setContentDescription(jh6.M0(this.U ? 2131747969 : 2131747966, null));
            ca9 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.t0 == null) {
                z99 z99Var = new z99(R.raw.media_shrink, am.M(24.0f), am.M(24.0f));
                z99Var.N(iconView);
                z99Var.F(true);
                z99Var.h = true;
                z99Var.G(0);
                this.t0 = z99Var;
                z99 z99Var2 = new z99(R.raw.media_enlarge, am.M(24.0f), am.M(24.0f));
                z99Var2.N(iconView);
                z99Var2.F(true);
                z99Var2.h = true;
                z99Var2.G(0);
                this.u0 = z99Var2;
            }
            z99 z99Var3 = this.U ? this.u0 : this.t0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                z99Var3.stop();
                z99Var3.J(z99Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(z99Var3);
            } else {
                this.t0.I(0);
                this.u0.I(0);
                iconView.setImageDrawable(z99Var3);
                z99Var3.start();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.O = false;
        this.N = false;
        this.R = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 11));
        wta D = this.simpleActionBar.D();
        this.T = D;
        byte b2 = 1;
        this.M = D.a(1, this.U ? R.drawable.news_compact : R.drawable.news_expanded);
        c2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(jh6.M0(2131747950, null));
        byte b3 = 5;
        u76 u76Var = new u76(b3, context, this);
        jr7 jr7Var = new jr7(this);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(u76Var, jr7Var);
        int i = jwb.d6;
        hxb.h(i, getResourceProvider(), u76Var);
        this.fragmentView = u76Var;
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        rs1 rs1Var = new rs1((byte) 4, context, this);
        this.x = rs1Var;
        rs1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new ko0((byte) 3, context, this));
        u76Var.addView(this.x, b1f.e(-1, -1, ru7.D1));
        is7[] is7VarArr = this.b;
        is7VarArr[2].g = C0(context, 2);
        is7VarArr[2].g.setAlpha(0.0f);
        is7VarArr[2].g.setVisibility(8);
        u76Var.addView(is7VarArr[2].g, b1f.c(-1.0f, -1));
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        rs1 rs1Var2 = this.x;
        qta qtaVar = this.simpleActionBar;
        ewb ewbVar = this.resourceProvider;
        baseSimpleGlass.n = u76Var;
        baseSimpleGlass.o = rs1Var2;
        baseSimpleGlass.a.c(rs1Var2);
        baseSimpleGlass.l(u76Var, qtaVar, ewbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(U0(false));
        getBaseSimpleGlass().p = new nh0(this, u76Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        cs7 cs7Var = new cs7(this, context);
        this.L = cs7Var;
        cs7Var.setImportantForAccessibility(2);
        u76Var.addView(this.L, u76Var.indexOfChild(this.simpleActionBar), b1f.e(-1, 0, 48));
        nl3 nl3Var = new nl3(context, this.resourceProvider, b2);
        nl3Var.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        nl3Var.setPivotX(0.0f);
        nl3Var.setPivotY(0.0f);
        String M0 = jh6.M0(2131745492, null);
        n7 n7Var = nl3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(jh6.M0(2131745492, null));
        rm0 c = getBaseSimpleGlass().c.c(nl3Var, null, false);
        c.q(U0(false));
        nl3Var.setupBlurredBackground(c);
        nl3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new cu0(this, (byte) 15));
        nl3Var.setCloseButtonOnClickListener(new mr7(this, b));
        nl3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new rl6(this, b3));
        this.E = nl3Var;
        u76Var.addView(nl3Var, u76Var.indexOfChild(this.L), b1f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        as7 as7Var = new as7(context, this.resourceProvider);
        rm0 c2 = getBaseSimpleGlass().c.c(as7Var, null, false);
        c2.q(U0(true));
        c2.s(am.M(18.0f));
        c2.r(am.M(6.666f));
        as7Var.setBlurredBackground(c2);
        as7Var.setPadding(0, am.M(7.0f), 0, am.M(7.0f));
        as7Var.setDelegate(new av4(this));
        as7Var.a(0, 0, jh6.M0(2131747965, null));
        as7Var.a(1, 1, jh6.M0(2131754355, null));
        as7Var.G.setItemAnimator(null);
        as7Var.J.f();
        as7Var.j(1.0f, 0);
        this.y = as7Var;
        this.simpleActionBar.addView(as7Var, b1f.e(-2, -2, 1));
        tm0 tm0Var = this.E0;
        if (tm0Var == null) {
            s45 s45Var = new s45();
            this.a = s45Var;
            s45Var.a(getThemedColor(i));
            tm0 tm0Var2 = new tm0(s45Var, s45Var, s45Var);
            this.E0 = tm0Var2;
            tm0Var = tm0Var2;
        }
        dz8 dz8Var = new dz8(context);
        this.I = dz8Var;
        rm0 c3 = tm0Var.c(dz8Var, new km0(i, this.resourceProvider), false);
        c3.r(am.M(8.0f));
        c3.s(am.M(22.0f));
        this.I.setBackground(c3);
        n7f.b(this.I, 0.02f, 1.2f);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.J = l61Var;
        l61Var.setUseWrapContent(true);
        this.J.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(jh6.M0(2131747951, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, b1f.e(-2, -1, 17));
        this.I.setOnClickListener(new kr7(this, b));
        u76Var.addView(this.I, b1f.e(-2, 60, 81));
        this.K = null;
        b2(false);
        t1();
        setBulletinDelegate(new cz(this, (byte) 14));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.f0;
        if (currentPosition != i2) {
            this.g0 = true;
            this.x.setPosition(i2);
            this.g0 = false;
        }
        return u76Var;
    }

    public final /* synthetic */ void d1(hs7 hs7Var) {
        this.n0 = null;
        if (this.b[1].g != hs7Var) {
            return;
        }
        hs7Var.h3.O(false);
        hs7Var.z0(0);
        hs7Var.setTranslationY(am.M(12.0f));
        hs7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(r63.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d2(int i, boolean z) {
        String str;
        boolean z2;
        Boolean bool;
        int I0;
        int I02;
        if (i != 0 && i != 1) {
            return;
        }
        is7 is7Var = this.b[i];
        ks7 ks7Var = is7Var.k;
        HashSet hashSet = is7Var.f;
        if (ks7Var == null) {
            return;
        }
        if (!this.N) {
            if (i == 0) {
                if (!hashSet.isEmpty() && is7Var.g != null && (I02 = I0(0)) > 0) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < I02; i3++) {
                        ggc G = is7Var.g.h3.G(i3);
                        if (G != null) {
                            Object obj = G.H;
                            if ((obj instanceof ca7) && hashSet.contains(I1(((ca7) obj).k))) {
                                i2++;
                            }
                        }
                    }
                    if (i2 > 0) {
                        str = jh6.M0(2131747958, null);
                    }
                }
            } else if (is7Var.E) {
                str = jh6.M0(2131747958, null);
            } else if (is7Var.g != null && (I0 = I0(1)) > 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < I0; i5++) {
                    ggc G2 = is7Var.g.h3.G(i5);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof ca7) {
                            TLRPC.Message message = ((ca7) obj2).k;
                            if (is7Var.H != null) {
                                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                                feedPosition.date = message.date;
                                feedPosition.id = message.id;
                                if (!Z0(feedPosition, is7Var.H)) {
                                }
                                i4++;
                            } else {
                                if (!hashSet.contains(I1(message))) {
                                }
                                i4++;
                            }
                        }
                    }
                }
                if (i4 > 0) {
                    str = jh6.a0(null, null, 2131747957, Integer.valueOf(i4));
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = is7Var.n;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    is7Var.n.setText(str);
                    ks7 ks7Var2 = is7Var.k;
                    if (ks7Var2.isInLayout()) {
                        ks7Var2.post(new qa7(ks7Var2, (byte) 12));
                    }
                }
                is7Var.k.setContentDescription(str);
            }
            bool = is7Var.o;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            is7Var.o = Boolean.valueOf(z2);
            is7Var.k.animate().cancel();
            ks7 ks7Var3 = is7Var.k;
            if (z) {
                ks7Var3.setAlpha(z2 ? 1.0f : 0.0f);
                is7Var.k.setScaleX(z2 ? 1.0f : 0.7f);
                is7Var.k.setScaleY(z2 ? 1.0f : 0.7f);
                is7Var.k.setTranslationY(z2 ? 0.0f : -am.M(10.0f));
                is7Var.k.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                ks7Var3.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-am.M(10.0f)).setDuration(320L).setInterpolator(r63.h).withEndAction(new qa7(is7Var, (byte) 14)).start();
                return;
            }
            if (ks7Var3.getVisibility() != 0) {
                is7Var.k.setAlpha(0.0f);
                is7Var.k.setScaleX(0.7f);
                is7Var.k.setScaleY(0.7f);
                is7Var.k.setTranslationY(-am.M(10.0f));
            }
            is7Var.k.setVisibility(0);
            is7Var.k.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(r63.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = is7Var.o;
        if (bool == null) {
        }
        is7Var.o = Boolean.valueOf(z2);
        is7Var.k.animate().cancel();
        ks7 ks7Var32 = is7Var.k;
        if (z) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0138  */
    @Override // nu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        hs7 hs7Var;
        hs7 hs7Var2;
        TL_feed.FeedPosition feedPosition;
        if (i == ru7.Q) {
            u1(1, true);
            return;
        }
        int i7 = ru7.R;
        is7[] is7VarArr = this.b;
        if (i == i7) {
            a2(is7VarArr[0]);
            a2(is7VarArr[1]);
            q0();
            boolean z = et7.e(this.currentAccount).c;
            if (this.h0 || this.d0 || z == this.f0) {
                return;
            }
            this.f0 = z ? 1 : 0;
            rs1 rs1Var = this.x;
            if (rs1Var == null || rs1Var.getCurrentPosition() == z) {
                return;
            }
            this.g0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.g0 = false;
            return;
        }
        if (i == ru7.S) {
            TL_update.TL_updateReadFeed tL_updateReadFeed = (TL_update.TL_updateReadFeed) objArr[0];
            if (tL_updateReadFeed.filter_id != 0 || (feedPosition = tL_updateReadFeed.max_position) == null) {
                return;
            }
            is7 is7Var = is7VarArr[1];
            if (Z0(feedPosition, is7Var.H)) {
                is7Var.H = tL_updateReadFeed.max_position;
                zk7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new fi7(messagesStorage, is7Var.G, is7Var.H, (byte) 5));
                d2(1, true);
                return;
            }
            return;
        }
        if (i == ru7.r) {
            if (li7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = et7.b(this.currentAccount);
            if (b != this.v0) {
                this.v0 = b;
                a2(is7VarArr[1]);
            }
            s1();
            return;
        }
        if (i != 1) {
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (((Boolean) objArr[2]).booleanValue() || ((Integer) objArr[3]).intValue() != 0 || longValue >= 0) {
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
        if (!ve2.V(M0) || ve2.r0(M0)) {
            return;
        }
        is7 is7Var2 = is7VarArr[1];
        boolean z2 = is7Var2.t;
        ArrayList arrayList = is7Var2.a;
        if (!z2) {
            return;
        }
        if (is7Var2.s && is7Var2.x) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (hs7Var2 = is7Var2.g) == null || hs7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = is7Var2.g.g3.K0();
            View m = i3 >= 0 ? is7Var2.g.g3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - is7Var2.g.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((ca7) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && k0(is7Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && is7Var2.H == null) {
                            is7Var2.f.add(I1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (hs7Var = is7Var2.g) == null) {
                        a2(is7Var2);
                    } else {
                        hs7Var.h3.O(false);
                        if (i3 >= 0) {
                            is7Var2.g.g3.g1(i3 + size3, i4);
                        }
                        g2();
                        d2(1, true);
                    }
                    Z1(is7Var2);
                    L1(1);
                    return;
                }
                return;
            }
        }
        i4 = 0;
        int size22 = arrayList.size();
        size = arrayList2.size();
        i5 = 0;
        i6 = 0;
        while (i6 < size) {
        }
        if (i5 <= 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0390, code lost:
    
        if (r7.booleanValue() != false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x04ff, code lost:
    
        if (r29 != 2) goto L224;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e1(int i, is7 is7Var, Context context, ArrayList arrayList) {
        boolean z;
        cd4 cd4Var;
        cd4 cd4Var2;
        cd4 cd4Var3;
        cd4 cd4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        cd4 cd4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return;
        }
        os7 h0 = h0(i);
        boolean z4 = h0 != null;
        HashMap hashMap = new HashMap();
        if (h0 != null) {
            ArrayList arrayList2 = h0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                ns7 ns7Var = (ns7) obj;
                if (!ns7Var.j && (str = ns7Var.i) != null) {
                    hashMap.put(str, ns7Var);
                }
            }
        }
        xb4 xb4Var = new xb4();
        xb4Var.a = z4;
        xb4Var.c = tod.c[0];
        xb4Var.d = false;
        xb4Var.b = (byte) 4;
        boolean z5 = T0(is7Var) && !X0(i);
        if (i == 1 && z5) {
            int V1 = V1();
            if (V1 == 0) {
                z = z4;
                cd4Var = null;
            } else {
                if (V1 == 1) {
                    cd4Var = new cd4("news_sources", "archive");
                    int max = Math.max(1, et7.b(this.currentAccount));
                    cd4Var.c = jh6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    yc4 yc4Var = new yc4(new mr7(this, (byte) 15), jh6.M0(2131747925, null), true);
                    ArrayList arrayList3 = cd4Var.l;
                    arrayList3.add(yc4Var);
                    arrayList3.add(new yc4(new mr7(this, (byte) 16), jh6.M0(2131747926, null), false));
                    z = z4;
                } else {
                    cd4Var = new cd4("news_sources", "folders");
                    cd4Var.c = jh6.M0(2131747928, null);
                    ArrayList d = et7.d(this.currentAccount);
                    boolean z6 = this.m0;
                    HashSet hashSet3 = this.j0;
                    if (!z6) {
                        this.m0 = true;
                        hashSet3.clear();
                        if (li7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(et7.e(this.currentAccount).b));
                        }
                        HashSet hashSet4 = this.k0;
                        hashSet4.clear();
                        hashSet4.addAll(hashSet3);
                    }
                    int size2 = d.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = d.get(i5);
                        i5++;
                        qh7 qh7Var = (qh7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        cd4Var.i.add(new ad4(qh7Var.b, String.valueOf(qh7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(qh7Var.a))) {
                            cd4Var.j.add(String.valueOf(qh7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    cd4Var.k = new nr7(this, (byte) 5);
                }
                if (this.i0 != 0) {
                    cd4Var.m = new mr7(this, (byte) 17);
                }
            }
        } else {
            z = z4;
            cd4Var = null;
        }
        if (cd4Var != null) {
            arrayList.add(bd4.i(cd4Var));
        }
        if (!z5 || i == 2 || (li7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.w0)) {
            cd4Var2 = null;
        } else {
            boolean z8 = this.w0 ? this.x0 : this.V.b > 0.5f;
            cd4Var2 = new cd4("news_pinch", "hint");
            cd4Var2.c = jh6.M0(z8 ? 2131747954 : 2131747953, null);
            cd4Var2.g = "pinch";
            cd4Var2.f = Boolean.valueOf(!z8);
            cd4Var2.e = new yr7(this, z8);
            cd4Var2.h = new mr7(this, (byte) 8);
            if (this.w0) {
                cd4Var2.m = new mr7(this, (byte) 10);
            }
        }
        if (cd4Var2 != null && this.y0 < 0) {
            this.y0 = this.U ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(et7.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!li7.s1(this.currentAccount).a4.getBoolean("news_tr_answered", false) || this.q0) && (this.q0 || getUserConfig().p()))) {
            cd4Var4 = new cd4("news_translate", !this.p0 ? "ask" : "languages");
            if (this.p0) {
                cd4Var3 = cd4Var2;
                cd4Var4.c = jh6.M0(2131747919, null);
                i0(cd4Var4, this.currentAccount, this.r0);
                cd4Var4.k = new nr7(this, (byte) 3);
            } else {
                String l = tt7.l(this.currentAccount);
                String A0 = xbc.A0(xbc.F0(l, null, null, true));
                if (A0 != null) {
                    l = A0;
                }
                cd4Var4.c = jh6.a0(null, null, 2131747921, l);
                cd4Var3 = cd4Var2;
                yc4 yc4Var2 = new yc4(new mr7(this, (byte) 11), jh6.M0(2131747918, null), true);
                ArrayList arrayList5 = cd4Var4.l;
                arrayList5.add(yc4Var2);
                arrayList5.add(new yc4(new mr7(this, (byte) 12), jh6.M0(2131747922, null), false));
            }
            if (this.q0) {
                cd4Var4.m = new mr7(this, (byte) 13);
            }
        } else {
            cd4Var3 = cd4Var2;
            cd4Var4 = null;
        }
        ArrayList arrayList6 = is7Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof ca7) {
                ca7 ca7Var = (ca7) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-ca7.B0(ca7Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (cd4Var3 != null && i7 == this.y0) {
                    arrayList.add(bd4.i(cd4Var3));
                    cd4Var3 = null;
                }
                if (cd4Var4 != null && i7 == 3) {
                    arrayList.add(bd4.i(cd4Var4));
                    cd4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.n0;
                    TLRPC.Message message = ca7Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(ca7.B0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(ca7.B0(ca7Var.k));
                            hashSet2 = hashSet5;
                            z3 = z5;
                            cd4Var5 = cd4Var4;
                            Boolean valueOf2 = Boolean.valueOf(et7.h(this.currentAccount, ca7.B0(ca7Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            z3 = z5;
                            cd4Var5 = cd4Var4;
                        }
                    } else if (hashSet6.contains(Long.valueOf(ca7.B0(message)))) {
                        hashSet2 = hashSet5;
                        z3 = z5;
                        cd4Var5 = cd4Var4;
                    }
                    cd4Var4 = cd4Var5;
                }
                hashSet2 = hashSet5;
                z3 = z5;
                cd4Var5 = cd4Var4;
                ArrayList arrayList8 = (ArrayList) is7Var.c.get(ca7Var);
                int i9 = hc4.b;
                ggc L = ggc.L(hc4.class);
                L.H = ca7Var;
                L.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                L.d = ca7Var.f1();
                L.C = ca7.B0(ca7Var.k);
                arrayList.add(L);
                i7++;
                ns7 ns7Var2 = (!z || hashMap.isEmpty()) ? null : (ns7) hashMap.get(I1(ca7Var.k));
                if (ns7Var2 != null) {
                    int i10 = ub4.b;
                    ggc L2 = ggc.L(ub4.class);
                    L2.H = ns7Var2;
                    L2.I = xb4Var;
                    L2.d = (int) (-(ns7Var2.a + 1000));
                    arrayList.add(L2);
                }
                cd4Var4 = cd4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = et7.j(arrayList9);
                    nr7 nr7Var = new nr7(this, (byte) 2);
                    int i11 = zb4.b;
                    ggc L3 = ggc.L(zb4.class);
                    L3.H = new ac4(j, this.d, nr7Var);
                    arrayList.add(L3);
                } else if (this.r) {
                    arrayList.add(ggc.e(-2, jh6.M0(2131745707, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (X0(i)) {
            if (is7Var.q == null) {
                ao4 ao4Var = new ao4(context, this.resourceProvider);
                is7Var.q = ao4Var;
                ao4Var.setViewType(39);
                z2 = false;
                is7Var.q.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(ggc.r(is7Var.q, z2));
        } else if ((i == 2 || (!is7Var.x && is7Var.B)) && (is7Var.s || !is7Var.t)) {
            arrayList.add(ggc.q(-10, 39));
        } else if (is7Var.v) {
            ViewGroup viewGroup = is7Var.p;
            if (viewGroup == null) {
                viewGroup = i == 2 ? B0(context) : A0(context, is7Var.r);
                is7Var.p = viewGroup;
            }
            arrayList.add(ggc.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !is7Var.s && is7Var.t) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((ggc) obj4).H instanceof ca7) {
                    }
                }
                ViewGroup viewGroup2 = is7Var.p;
                if (viewGroup2 == null) {
                    viewGroup2 = A0(context, is7Var.r);
                    is7Var.p = viewGroup2;
                }
                ggc ggcVar = new ggc(-1);
                ggcVar.c = viewGroup2;
                ggcVar.A = -2;
                arrayList.add(ggcVar);
            }
            if (!is7Var.s && is7Var.t) {
                if (!arrayList.isEmpty()) {
                    i2 = is7Var.u ? 2 : 2;
                }
                if (is7Var.p == null) {
                    is7Var.p = i == i2 ? B0(context) : A0(context, is7Var.r);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(ggc.r(is7Var.p, true));
                } else {
                    ((ggc) j10.g(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = is7Var.p;
                    ggc ggcVar2 = new ggc(-1);
                    ggcVar2.c = viewGroup3;
                    ggcVar2.A = -2;
                    arrayList.add(ggcVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((ggc) j10.g(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((ggc) obj5).H;
                if (obj6 instanceof ca7) {
                    hashSet7.add(tt7.g(((ca7) obj6).k));
                }
            }
            tt7 tt7Var = this.o0;
            HashSet hashSet8 = tt7Var.e;
            ArrayList arrayList10 = tt7Var.g;
            int i14 = tt7Var.a;
            String l2 = tt7.l(i14);
            ArrayList arrayList11 = tt7Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(tt7.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(tt7.a(message2, l2));
                    int i15 = tt7Var.k;
                    String str2 = message2.message;
                    tt7Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                tt7Var.k = 0;
                qa7 qa7Var = tt7Var.j;
                if (qa7Var != null) {
                    am.r(qa7Var);
                    tt7Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                pt7 pt7Var = (pt7) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = pt7Var.a;
                    hashSet = pt7Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = pt7Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(tt7.g((TLRPC.Message) pt7Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    pt7Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(pt7Var.d, true);
                }
            }
        }
    }

    public final void e2(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].j) != null) {
            frameLayout.setTranslationY(P0(i) - am.M(4.0f));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d0, code lost:
    
        if (r2 >= r5.getPaddingTop()) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f1(int i, is7 is7Var, ggc ggcVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof yb4) {
            yb4 yb4Var = (yb4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = yb4Var.Q;
            vb4 vb4Var = yb4Var.S;
            float f4 = vb4Var.i;
            vb4 vb4Var2 = yb4Var.T;
            float U1 = am.U1(f4, vb4Var2.i, f3);
            float U12 = am.U1(vb4Var.j, vb4Var2.j, f3);
            RectF rectF = yb4Var.y;
            rectF.set(U1 - am.M(8.0f), U12 - am.M(16.0f), U1 + yb4Var.b0 + am.M(8.0f), U12 + am.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && yb4Var.K.b != 4) {
                yb4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!yb4Var.a() || yb4Var.K.b != 3 || !yb4Var.h0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = vb4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        yb4.l(f3, rectF, vb4Var.e[i3], rectFArr[i3]);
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
                T1(yb4Var);
                return;
            }
            if (i2 == 1) {
                jj5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            ns7 ad = yb4Var.getAd();
            if (ad != null) {
                B1(ad);
                return;
            }
            return;
        }
        Object obj = ggcVar.H;
        int i4 = -1;
        if (!(obj instanceof ca7)) {
            int i5 = ggcVar.d;
            if (i5 == -1) {
                u1(i, is7Var.y);
                return;
            } else {
                if (i5 == -2) {
                    t1();
                    return;
                }
                return;
            }
        }
        ca7 ca7Var = (ca7) obj;
        oc4 oc4Var = view instanceof oc4 ? (oc4) view : null;
        if (oc4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            fc4 fc4Var = oc4Var.K;
            if (oc4Var.d0 >= 1.0f && fc4Var.getVisibility() == 0 && floatValue4 >= fc4Var.getTop() && floatValue4 <= fc4Var.getBottom()) {
                float scrollX = (floatValue3 + fc4Var.getScrollX()) - oc4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = oc4Var.G0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + oc4Var.H0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(oc4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = nd4.f((ca7) arrayList.get(i4));
            ca7 message = oc4Var.getMessage();
            qd4 G0 = f5 != null ? G0(i, message, "open_media", f5) : null;
            ca7 ca7Var2 = (ca7) arrayList.get(0);
            PhotoViewer.r0().T1(null, this, null);
            if (!PhotoViewer.r0().n1(arrayList, i4, ca7.B0(ca7Var2.k), 0L, 0L, new zr7(this, i, message)) || G0 == null) {
                return;
            }
            s0(G0, true, null);
            return;
        }
        if (oc4Var != null && oc4Var.d0 > 0.5f && oc4Var.U && oc4Var.C0 > oc4Var.D0 && oc4Var.e0 < 1.0f) {
            if (oc4Var.getParent() instanceof View) {
                View view2 = (View) oc4Var.getParent();
                float showMoreBottom = oc4Var.getShowMoreBottom() + oc4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String E1 = E1(i, ca7Var);
            HashMap hashMap = this.X;
            js7 js7Var = (js7) hashMap.get(E1);
            if (js7Var == null || js7Var.b < 1.0f) {
                J1(G0(i, ca7Var, "expand", null));
            }
            if (js7Var == null) {
                js7Var = new js7(this, 0.0f, 0.0f);
                hashMap.put(E1, js7Var);
            }
            js7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = ca7.B0(ca7Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", ca7Var.f1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            w0(i, ca7Var);
            hw1 hw1Var = new hw1(bundle);
            hw1Var.Eb = ca7Var;
            this.b0.b();
            G1(hw1Var, i, ca7Var);
            presentFragment(hw1Var);
        }
    }

    public final void f2(int i) {
        is7 is7Var;
        String str;
        is7 is7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        hs7 hs7Var = is7Var2.g;
        int i2 = 0;
        while (hs7Var != null && i2 < hs7Var.getChildCount()) {
            View childAt = hs7Var.getChildAt(i2);
            if (childAt instanceof oc4) {
                oc4 oc4Var = (oc4) childAt;
                if (oc4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    ca7 message = oc4Var.getMessage();
                    float y = childAt.getY() + hs7Var.getTranslationY();
                    od4 od4Var = (od4) is7Var2.d.get(I1(message.k));
                    long B0 = ca7.B0(message.k);
                    Integer num = (Integer) is7Var2.e.get(I1(message.k));
                    int intValue = num != null ? num.intValue() : message.f1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = hs7Var.getPaddingTop();
                    is7Var = is7Var2;
                    float height2 = hs7Var.getHeight() - Math.max(hs7Var.getPaddingBottom(), this.P);
                    if (od4Var == null) {
                        od4Var = F0;
                    }
                    ca7 message2 = oc4Var.getMessage();
                    if (b1(i, message2)) {
                        js7 js7Var = (js7) this.X.get(E1(i, message2));
                        str = (!oc4Var.U || oc4Var.C0 <= oc4Var.D0 || (js7Var != null && js7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    pd4 a = due.a(B0, intValue, j, y, height, paddingTop, height2, new od4(od4Var.a, od4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    is7Var2 = is7Var;
                }
            }
            is7Var = is7Var2;
            i2++;
            is7Var2 = is7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0319  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean g1(final int i, ggc ggcVar, View view) {
        final ca7 ca7Var;
        uz5 uz5Var;
        final int i2;
        boolean z;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final ms7 ms7Var = this;
        final byte b = 1;
        final byte b2 = 0;
        if (view instanceof yb4) {
            ms7Var.T1((yb4) view);
        } else {
            Object obj = ggcVar.H;
            if (!(obj instanceof ca7) || !(view instanceof oc4)) {
                return Boolean.FALSE;
            }
            oc4 oc4Var = (oc4) view;
            final ca7 ca7Var2 = (ca7) obj;
            ArrayList arrayList = (ArrayList) ggcVar.I;
            js7 js7Var = (js7) ms7Var.W.get(E1(i, ca7Var2));
            if (js7Var == null) {
                js7Var = ms7Var.V;
            }
            if (!js7Var.b() && ms7Var.fragmentView != null) {
                boolean z2 = i != 1;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(ca7Var2));
                }
                final ArrayList arrayList2 = arrayList;
                if (ms7Var.b1(i, ca7Var2)) {
                    final uz5 K = uz5.K(ms7Var, oc4Var);
                    if (z2) {
                        final byte b3 = 0;
                        Runnable runnable = new Runnable(ms7Var) { // from class: rr7
                            public final /* synthetic */ ms7 b;

                            {
                                this.b = ms7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                ca7 ca7Var3 = ca7Var2;
                                int i4 = i;
                                uz5 uz5Var2 = K;
                                ms7 ms7Var2 = this.b;
                                ms7Var2.getClass();
                                switch (b4) {
                                    case 0:
                                        uz5Var2.v();
                                        ms7Var2.P1(i4, ca7Var3, true);
                                        break;
                                    default:
                                        uz5Var2.B = true;
                                        uz5Var2.v();
                                        ms7Var2.P1(i4, ca7Var3, false);
                                        break;
                                }
                            }
                        };
                        final byte b4 = 1;
                        ms7Var = this;
                        Runnable runnable2 = new Runnable(ms7Var) { // from class: rr7
                            public final /* synthetic */ ms7 b;

                            {
                                this.b = ms7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                ca7 ca7Var3 = ca7Var2;
                                int i4 = i;
                                uz5 uz5Var2 = K;
                                ms7 ms7Var2 = this.b;
                                ms7Var2.getClass();
                                switch (b42) {
                                    case 0:
                                        uz5Var2.v();
                                        ms7Var2.P1(i4, ca7Var3, true);
                                        break;
                                    default:
                                        uz5Var2.B = true;
                                        uz5Var2.v();
                                        ms7Var2.P1(i4, ca7Var3, false);
                                        break;
                                }
                            }
                        };
                        uz5Var = K;
                        i2 = i;
                        ca7Var = ca7Var2;
                        uz5Var.q(ms7Var.H0(22, runnable, runnable2));
                        uz5Var.k();
                    } else {
                        ca7Var = ca7Var2;
                        uz5Var = K;
                        i2 = i;
                    }
                    final String F02 = ms7Var.F0(i2, ca7Var);
                    if (F02 != null) {
                        boolean[] zArr = new boolean[1];
                        uz5Var.b(R.drawable.msg_block2, jh6.a0(null, null, zArr[0] ? 2131751316 : 2131751315, xbc.F0(F02, zArr, null, true)), new Runnable(ms7Var) { // from class: sr7
                            public final /* synthetic */ ms7 b;

                            {
                                this.b = ms7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b2;
                                String str2 = F02;
                                ms7 ms7Var2 = this.b;
                                switch (b5) {
                                    case 0:
                                        ms7Var2.E0(str2);
                                        break;
                                    default:
                                        ms7Var2.E0(str2);
                                        break;
                                }
                            }
                        }, false);
                        uz5Var.H();
                    }
                    final byte b5 = 0;
                    uz5Var.b(R.drawable.msg_share, jh6.M0(2131745109, null), new Runnable(ms7Var) { // from class: tr7
                        public final /* synthetic */ ms7 b;

                        {
                            this.b = ms7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b5) {
                                case 0:
                                    this.b.M0(i2, ca7Var, arrayList2);
                                    break;
                                default:
                                    this.b.M0(i2, ca7Var, arrayList2);
                                    break;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    ms7Var.fragmentView.getLocationInWindow(iArr);
                    int N0 = ms7Var.N0() + iArr[1];
                    int M = am.M(72.0f) + ((ms7Var.fragmentView.getRootView().getHeight() - iArr[1]) - ms7Var.fragmentView.getHeight()) + ms7Var.H;
                    float M2 = (r2 - am.M(16.0f)) / oc4Var.getWidth();
                    float M3 = am.M(22.0f) / M2;
                    uz5Var.Z(new fs7(M3, M2, ms7Var.getThemedColor(jwb.d6)));
                    uz5Var.C = am.M(22.0f);
                    z = true;
                    uz5Var.y = true;
                    uz5Var.z = true;
                    uz5Var.D = 0.5f;
                    uz5Var.l = (int) M3;
                    uz5Var.k = 0;
                    uz5Var.u = true;
                    uz5Var.v = true;
                    uz5Var.S = true;
                    uz5Var.b0 = M2;
                    uz5Var.c0 = true;
                    uz5Var.a0 = true;
                    uz5Var.W = N0;
                    uz5Var.X = M;
                    uz5Var.o0 = true;
                    uz5Var.g0 = true;
                    uz5Var.c0();
                } else if (ms7Var.getParentActivity() != null) {
                    Point point = am.q;
                    if (point.x <= point.y) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", -ca7.B0(ca7Var2.k));
                        bundle2.putInt("message_id", ca7Var2.f1());
                        if (ms7Var.getMessagesController().C(bundle2, ms7Var, null, null)) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, ms7Var.resourceProvider, ms7Var.getParentActivity());
                            if (z2) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(ms7Var.H0(12, new Runnable(ms7Var) { // from class: xr7
                                    public final /* synthetic */ ms7 b;

                                    {
                                        this.b = ms7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b2;
                                        ca7 ca7Var3 = ca7Var2;
                                        int i4 = i;
                                        ms7 ms7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                ms7Var2.finishPreviewFragment();
                                                ms7Var2.P1(i4, ca7Var3, true);
                                                break;
                                            default:
                                                ms7Var2.finishPreviewFragment();
                                                ms7Var2.P1(i4, ca7Var3, false);
                                                break;
                                        }
                                    }
                                }, new Runnable(ms7Var) { // from class: xr7
                                    public final /* synthetic */ ms7 b;

                                    {
                                        this.b = ms7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b;
                                        ca7 ca7Var3 = ca7Var2;
                                        int i4 = i;
                                        ms7 ms7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                ms7Var2.finishPreviewFragment();
                                                ms7Var2.P1(i4, ca7Var3, true);
                                                break;
                                            default:
                                                ms7Var2.finishPreviewFragment();
                                                ms7Var2.P1(i4, ca7Var3, false);
                                                break;
                                        }
                                    }
                                }), b1f.o(-1, 64));
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(ms7Var.getParentActivity(), ms7Var.resourceProvider), b1f.o(-1, 8));
                            }
                            final String F03 = ms7Var.F0(i, ca7Var2);
                            if (F03 != null) {
                                boolean z3 = !z2;
                                boolean[] zArr2 = new boolean[1];
                                String a0 = jh6.a0(null, null, zArr2[0] ? 2131751316 : 2131751315, xbc.F0(F03, zArr2, null, true));
                                Runnable runnable3 = new Runnable(ms7Var) { // from class: sr7
                                    public final /* synthetic */ ms7 b;

                                    {
                                        this.b = ms7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b;
                                        String str2 = F03;
                                        ms7 ms7Var2 = this.b;
                                        switch (b52) {
                                            case 0:
                                                ms7Var2.E0(str2);
                                                break;
                                            default:
                                                ms7Var2.E0(str2);
                                                break;
                                        }
                                    }
                                };
                                i3 = 2131745109;
                                bundle = bundle2;
                                str = null;
                                c8 H1 = H1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z3, false, R.drawable.msg_block2, a0, runnable3);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                H1.setMultiline(false);
                            } else {
                                bundle = bundle2;
                                str = null;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                i3 = 2131745109;
                            }
                            final byte b6 = 1;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            H1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z2 && F03 == null, true, R.drawable.msg_share, jh6.M0(i3, str), new Runnable(this) { // from class: tr7
                                public final /* synthetic */ ms7 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (b6) {
                                        case 0:
                                            this.b.M0(i, ca7Var2, arrayList2);
                                            break;
                                        default:
                                            this.b.M0(i, ca7Var2, arrayList2);
                                            break;
                                    }
                                }
                            });
                            R0();
                            View view2 = this.fragmentView;
                            if (view2 != null && view2.getWidth() != 0) {
                                if (this.C0 == null) {
                                    vb vbVar = new vb((byte) 22, getParentActivity(), this);
                                    this.C0 = vbVar;
                                    vbVar.setForeground(new ColorDrawable(vo2.o(getThemedColor(jwb.d6), 100)));
                                    this.C0.setImportantForAccessibility(2);
                                    this.C0.setOnClickListener(new kr7(this, (byte) 1));
                                    ((FrameLayout) this.fragmentView).addView(this.C0, b1f.c(-1.0f, -1));
                                }
                                int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(getThemedColor(jwb.d6));
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.scale(0.11111111f, 0.11111111f);
                                this.C0.setVisibility(8);
                                this.fragmentView.draw(canvas);
                                Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / ru7.J2));
                                this.C0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                                this.C0.setAlpha(0.0f);
                                this.C0.setVisibility(0);
                                this.C0.bringToFront();
                                R1(false);
                            }
                            w0(i, ca7Var2);
                            hw1 hw1Var = new hw1(bundle);
                            if (presentFragmentAsPreviewWithMenu(hw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                                hw1Var.ma = true;
                                z = true;
                            } else {
                                W0();
                                z = true;
                            }
                        }
                    }
                }
                if (view.getParent() instanceof hs7) {
                    hs7 hs7Var = (hs7) view.getParent();
                    hs7Var.D3 = z;
                    hs7Var.E3 = false;
                    hs7Var.G0();
                    if (hs7Var.getParent() != null) {
                        hs7Var.getParent().requestDisallowInterceptTouchEvent(z);
                    }
                }
                return Boolean.TRUE;
            }
        }
        z = true;
        if (view.getParent() instanceof hs7) {
        }
        return Boolean.TRUE;
    }

    public final void g2() {
        rs1 rs1Var;
        if (this.E == null || (rs1Var = this.x) == null) {
            return;
        }
        int currentPosition = rs1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float U1 = am.U1(O1(currentPosition), O1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = am.M(48.0f);
        float N0 = (N0() - am.M(9.0f)) - U1;
        float Q0 = Q0();
        this.E.setTranslationY(am.U1(N0, Q0, this.F));
        this.x.setTranslationY((Q0 - N0) * this.F);
        float U12 = am.U1(1.0f - (U1 / M), 1.0f, this.F);
        this.E.setAlpha(U12);
        this.E.setVisibility(U12 > 0.0f ? 0 : 4);
        this.E.setBlurredBackgroundVisibility(this.F);
        this.E.setTranslationZ(this.F > 0.0f ? am.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.F;
        as7 as7Var = this.y;
        if (as7Var != null) {
            as7Var.setAlpha(f2);
        }
        wta wtaVar = this.T;
        if (wtaVar != null) {
            wtaVar.setAlpha(f2);
            this.T.setVisibility(f2 > 0.0f ? 0 : 4);
            qta qtaVar = this.simpleActionBar;
            if (qtaVar != null) {
                qtaVar.setMenuPillAlpha(f2);
            }
        }
        qta qtaVar2 = this.simpleActionBar;
        View backButton = qtaVar2 != null ? qtaVar2.getBackButton() : null;
        if (backButton != null) {
            backButton.setAlpha(f2);
            backButton.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.invalidate();
        }
        e2(0);
        e2(1);
    }

    public final os7 h0(int i) {
        if (i < 0) {
            return null;
        }
        os7[] os7VarArr = this.s0;
        if (i >= os7VarArr.length) {
            return null;
        }
        if (os7VarArr[i] == null) {
            os7VarArr[i] = new os7(this.currentAccount, i == 0);
        }
        return os7VarArr[i];
    }

    public final void h1() {
        int L0 = L0();
        byte b = 1;
        if (L0 != 2) {
            if (L0 == 3) {
                n0(true);
                return;
            }
            if (this.f) {
                return;
            }
            HashSet hashSet = this.d;
            if (hashSet.isEmpty() || hashSet.equals(this.e)) {
                return;
            }
            this.f = true;
            b2(true);
            TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
            tL_feed_setInterestCategories.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new dr7(this, tL_feed_setInterestCategories, b)), this.classGuid);
            return;
        }
        if (this.i0 == 0) {
            if (this.n0 == null) {
                this.n0 = W1();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = et7.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((qh7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.j0);
            hashSet3.retainAll(hashSet2);
            et7.n(this.currentAccount, hashSet2, hashSet3);
            this.i0 = (byte) 2;
            a2(this.b[1]);
            b2(true);
            et7.l(this.currentAccount, new nr7(this, b));
        }
    }

    public final void i1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        is7[] is7VarArr = this.b;
        if (!z) {
            this.r = true;
            a2(is7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        et7 e = et7.e(i);
        e.i = true;
        e.h = tL_interestCategories;
        e.r(i);
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(tL_interestCategories.categories);
        if (!this.f) {
            HashSet hashSet = this.d;
            HashSet hashSet2 = this.e;
            if (hashSet.equals(hashSet2)) {
                hashSet.clear();
                hashSet.addAll(tL_interestCategories.selected);
                hashSet2.clear();
                hashSet2.addAll(tL_interestCategories.selected);
            }
        }
        b2(false);
        a2(is7VarArr[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ap6
    public final v45 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(is7 is7Var, ca7 ca7Var, int i) {
        TLRPC.Message message = ca7Var.k;
        byte b = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = ca7.B0(message) + ":" + message.id;
            HashSet hashSet = is7Var.b;
            ArrayList arrayList = is7Var.a;
            if (hashSet.add(str)) {
                if (is7Var == this.b[2]) {
                    ca7Var.M5(this.R, true);
                }
                HashMap hashMap = is7Var.e;
                String I1 = I1(message);
                int i2 = message.id;
                Integer num = (Integer) hashMap.get(I1);
                if (num == null || i2 < num.intValue()) {
                    hashMap.put(I1, Integer.valueOf(i2));
                }
                if (message.grouped_id != 0) {
                    long B0 = ca7.B0(ca7Var.k);
                    long j = ca7Var.k.grouped_id;
                    int i3 = 0;
                    while (true) {
                        IdentityHashMap identityHashMap = is7Var.c;
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i3);
                        if (obj instanceof ca7) {
                            ca7 ca7Var2 = (ca7) obj;
                            TLRPC.Message message2 = ca7Var2.k;
                            if (message2.grouped_id == j && ca7.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(ca7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = ah4.t(ca7Var2);
                                }
                                arrayList2.add(ca7Var);
                                Collections.sort(arrayList2, new or7(b));
                                if (!TextUtils.isEmpty(ca7Var2.k.message) || TextUtils.isEmpty(ca7Var.k.message)) {
                                    ca7Var = ca7Var2;
                                } else {
                                    identityHashMap.remove(ca7Var2);
                                    arrayList.set(i3, ca7Var);
                                }
                                identityHashMap.put(ca7Var, arrayList2);
                                return true;
                            }
                        }
                        i3++;
                    }
                }
                if (i < 0) {
                    arrayList.add(ca7Var);
                    return true;
                }
                arrayList.add(i, ca7Var);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d6, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j1(TLObject tLObject, is7 is7Var, int i, String str, boolean z) {
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z2;
        hs7 hs7Var;
        bs7 bs7Var;
        hs7 hs7Var2;
        hs7 hs7Var3;
        ArrayList<TL_feed.FeedItem> arrayList;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            et7.a(this.currentAccount, et7.p((TL_feed.FeedMessages) tLObject));
        }
        is7Var.s = false;
        ArrayList arrayList2 = is7Var.a;
        if (is7Var.w) {
            is7Var.w = false;
            u1(i, true);
            return;
        }
        if (i == 2 && !str.equals(this.R)) {
            if (TextUtils.isEmpty(this.R) || this.S != null) {
                a2(is7Var);
                return;
            } else {
                u1(i, true);
                return;
            }
        }
        boolean z3 = z || !is7Var.t;
        is7Var.t = true;
        is7Var.x = false;
        if (z && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
            arrayList2.clear();
            is7Var.b.clear();
            is7Var.c.clear();
            is7Var.d.clear();
            is7Var.e.clear();
            is7Var.p = null;
            is7Var.r = Utilities.b.nextInt(3);
            is7Var.G = null;
            is7Var.u = false;
            is7Var.J.clear();
            os7 h0 = h0(i);
            if (h0 != null) {
                h0.d.clear();
            }
        }
        if (tLObject instanceof TL_feed.ForYouFeed) {
            TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
            Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
            t0(forYouFeed.users, forYouFeed.chats);
            i2 = forYouFeed.items.size();
            ArrayList<TL_feed.FeedItem> arrayList3 = forYouFeed.items;
            int size = arrayList3.size();
            int i5 = 0;
            int i6 = 0;
            i3 = 0;
            while (i5 < size) {
                TL_feed.FeedItem feedItem = arrayList3.get(i5);
                i5++;
                TL_feed.FeedItem feedItem2 = feedItem;
                if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                    TL_feed.TL_feedItemMessage tL_feedItemMessage = (TL_feed.TL_feedItemMessage) feedItem2;
                    i6++;
                    r0(is7Var, Collections.singletonList(tL_feedItemMessage.message), new od4(valueOf, i6, "preview"));
                    if (k0(is7Var, tL_feedItemMessage.message, -1)) {
                        i3++;
                    }
                } else if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                    ArrayList<TLRPC.Message> arrayList4 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                    if (arrayList4 != null) {
                        i6++;
                        r0(is7Var, arrayList4, new od4(valueOf, i6, "preview"));
                    }
                    TLRPC.Message C1 = C1(arrayList4);
                    if (k0(is7Var, C1, -1)) {
                        i3++;
                    }
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            TLRPC.Message message = arrayList4.get(i7);
                            i7++;
                            ArrayList<TL_feed.FeedItem> arrayList5 = arrayList3;
                            TLRPC.Message message2 = message;
                            ArrayList<TLRPC.Message> arrayList6 = arrayList4;
                            if (message2 != C1) {
                                k0(is7Var, message2, -1);
                            }
                            arrayList3 = arrayList5;
                            arrayList4 = arrayList6;
                        }
                    }
                } else {
                    arrayList = arrayList3;
                    if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i == 0 && !this.s && !S0(is7Var)) {
                        arrayList2.add(feedItem2);
                    }
                    arrayList3 = arrayList;
                }
                arrayList = arrayList3;
                arrayList3 = arrayList;
            }
        } else if (tLObject instanceof TL_feed.TL_feedMessages) {
            TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
            t0(tL_feedMessages.users, tL_feedMessages.chats);
            TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
            if (feedPosition != null && Z0(feedPosition, is7Var.H)) {
                is7Var.H = tL_feedMessages.read_max_position;
            }
            i2 = tL_feedMessages.messages.size();
            ArrayList<TLRPC.Message> arrayList7 = tL_feedMessages.messages;
            int size3 = arrayList7.size();
            int i8 = 0;
            i3 = 0;
            while (i8 < size3) {
                TLRPC.Message message3 = arrayList7.get(i8);
                i8++;
                if (k0(is7Var, message3, -1)) {
                    i3++;
                }
            }
            TL_feed.FeedPosition feedPosition2 = tL_feedMessages.min_position;
            if (feedPosition2 != null) {
                is7Var.G = feedPosition2;
            } else if (!tL_feedMessages.messages.isEmpty()) {
                TLRPC.Message message4 = (TLRPC.Message) j10.g(1, tL_feedMessages.messages);
                TL_feed.FeedPosition feedPosition3 = new TL_feed.FeedPosition();
                is7Var.G = feedPosition3;
                feedPosition3.date = message4.date;
                feedPosition3.peer = message4.peer_id;
                feedPosition3.id = message4.id;
            }
        } else {
            if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                is7Var.v = true;
            }
            i2 = 0;
            i3 = 0;
        }
        if (!is7Var.v) {
            if (i != 2) {
                if (i == 0) {
                }
                is7Var.u = r1;
                if (i != 0 || i == 1) {
                    L1(i);
                }
            }
            boolean z4 = true;
            is7Var.u = z4;
            if (i != 0) {
            }
            L1(i);
        }
        boolean z5 = z3 & ((is7Var.v || is7Var.g == null) ? false : true);
        if (z5) {
            i4 = 0;
            is7Var.g.h3.O(false);
        } else {
            i4 = 0;
            a2(is7Var);
        }
        if (z && !is7Var.v && (hs7Var3 = is7Var.g) != null) {
            hs7Var3.z0(i4);
        }
        if (z5 && (hs7Var2 = is7Var.g) != null) {
            hs7Var2.getViewTreeObserver().addOnPreDrawListener(new ib(hs7Var2, (byte) 6));
            hs7Var2.invalidate();
        }
        if (!z || (bs7Var = is7Var.i) == null) {
            b = 0;
        } else {
            b = 0;
            bs7Var.setRefreshing(false);
        }
        if (i == 1 && (hs7Var = is7Var.g) != null) {
            hs7Var.post(new ur7(this, is7Var, b));
        }
        if (i == 0) {
            if (z && !this.f && !S0(is7Var)) {
                HashSet hashSet = this.d;
                hashSet.clear();
                hashSet.addAll(this.e);
            }
            z2 = true;
            b2(true);
        } else {
            z2 = true;
        }
        if (i == 0 || i == z2) {
            d2(i, z2);
        }
        if (z) {
            u0(i);
        }
        hs7 hs7Var4 = is7Var.g;
        if (hs7Var4 != null) {
            hs7Var4.post(new lr7(this, i, (byte) 3));
        }
    }

    public final boolean k0(is7 is7Var, TLRPC.Message message, int i) {
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            if (!is7Var.b.contains(ca7.B0(message) + ":" + message.id)) {
                return j0(is7Var, new ca7(this.currentAccount, message, false, false), i);
            }
        }
        return false;
    }

    public final /* synthetic */ void k1(TLObject tLObject, is7 is7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        hs7 hs7Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            et7.a(this.currentAccount, et7.p((TL_feed.FeedMessages) tLObject));
        }
        is7Var.C = false;
        HashSet hashSet = is7Var.f;
        ArrayList arrayList2 = is7Var.a;
        if (is7Var.s && is7Var.x) {
            return;
        }
        boolean T0 = T0(is7Var);
        if (T0 && (hs7Var = is7Var.g) != null) {
            if (hs7Var.getChildCount() > 0) {
                i2 = is7Var.g.g3.K0();
                View m = i2 >= 0 ? is7Var.g.g3.m(i2) : null;
                if (m != null) {
                    i3 = m.getTop() - is7Var.g.getPaddingTop();
                }
            } else {
                i2 = 0;
                i3 = 0;
            }
            if (i == 0 || !(tLObject instanceof TL_feed.ForYouFeed)) {
                if (i == 1 || !(tLObject instanceof TL_feed.TL_feedMessages)) {
                }
                TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                t0(tL_feedMessages.users, tL_feedMessages.chats);
                TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                if (feedPosition != null && Z0(feedPosition, is7Var.H)) {
                    is7Var.H = tL_feedMessages.read_max_position;
                }
                ArrayList<TLRPC.Message> arrayList3 = tL_feedMessages.messages;
                int size = arrayList3.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        z = false;
                        break;
                    }
                    TLRPC.Message message = arrayList3.get(i4);
                    i4++;
                    TLRPC.Message message2 = message;
                    if (message2 != null && message2.peer_id != null) {
                        if (is7Var.b.contains(ca7.B0(message2) + ":" + message2.id)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (T0 && !z && tL_feedMessages.messages.size() >= 30) {
                    is7Var.E = true;
                    d2(1, true);
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                ArrayList<TLRPC.Message> arrayList5 = tL_feedMessages.messages;
                int size2 = arrayList5.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size2) {
                    TLRPC.Message message3 = arrayList5.get(i6);
                    i6++;
                    TLRPC.Message message4 = message3;
                    int size3 = arrayList2.size();
                    if (k0(is7Var, message4, i5)) {
                        if (arrayList2.size() > size3) {
                            i5++;
                        }
                        arrayList4.add(I1(message4));
                    }
                }
                if (i5 <= 0) {
                    d2(1, true);
                    return;
                }
                if (T0 && is7Var.H == null) {
                    hashSet.addAll(arrayList4);
                }
                Z1(is7Var);
                L1(1);
                hs7 hs7Var2 = is7Var.g;
                if (hs7Var2 != null) {
                    hs7Var2.h3.O(false);
                    if (T0 && i2 >= 0) {
                        is7Var.g.g3.g1(i2 + i5, i3);
                    }
                    is7Var.g.post(new mr7(this, (byte) 6));
                    return;
                }
                return;
            }
            TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
            Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
            t0(forYouFeed.users, forYouFeed.chats);
            ArrayList arrayList6 = new ArrayList();
            ArrayList<TL_feed.FeedItem> arrayList7 = forYouFeed.items;
            int size4 = arrayList7.size();
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i9 < size4) {
                TL_feed.FeedItem feedItem = arrayList7.get(i9);
                i9++;
                TL_feed.FeedItem feedItem2 = feedItem;
                ArrayList<TL_feed.FeedItem> arrayList8 = arrayList7;
                if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                    TLRPC.Message message5 = ((TL_feed.TL_feedItemMessage) feedItem2).message;
                    arrayList = arrayList2;
                    i8++;
                    r0(is7Var, Collections.singletonList(message5), new od4(valueOf, i8, "preview"));
                    int size5 = arrayList.size();
                    if (k0(is7Var, message5, i7)) {
                        if (arrayList.size() > size5) {
                            i7++;
                        }
                        arrayList6.add(I1(message5));
                    }
                } else {
                    arrayList = arrayList2;
                    if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                        ArrayList<TLRPC.Message> arrayList9 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                        if (arrayList9 != null) {
                            i8++;
                            r0(is7Var, arrayList9, new od4(valueOf, i8, "preview"));
                        }
                        TLRPC.Message C1 = C1(arrayList9);
                        int size6 = arrayList.size();
                        if (k0(is7Var, C1, i7)) {
                            if (arrayList.size() > size6) {
                                i7++;
                            }
                            if (C1 != null) {
                                arrayList6.add(I1(C1));
                            }
                        }
                        if (arrayList9 != null) {
                            int size7 = arrayList9.size();
                            int i10 = 0;
                            while (i10 < size7) {
                                TLRPC.Message message6 = arrayList9.get(i10);
                                i10++;
                                ArrayList<TLRPC.Message> arrayList10 = arrayList9;
                                TLRPC.Message message7 = message6;
                                if (message7 != C1) {
                                    k0(is7Var, message7, i7);
                                }
                                arrayList9 = arrayList10;
                            }
                        }
                    }
                }
                arrayList7 = arrayList8;
                arrayList2 = arrayList;
            }
            if (i7 > 0) {
                if (T0) {
                    hashSet.addAll(arrayList6);
                }
                Z1(is7Var);
                L1(0);
                hs7 hs7Var3 = is7Var.g;
                if (hs7Var3 != null) {
                    hs7Var3.h3.O(false);
                    if (T0 && i2 >= 0) {
                        is7Var.g.g3.g1(i2 + i7, i3);
                    }
                    is7Var.g.post(new mr7(this, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        i2 = -1;
        i3 = 0;
        if (i == 0) {
        }
        if (i == 1) {
        }
    }

    public final /* synthetic */ pc4 l1(Context context, boolean z) {
        return new pc4(this.resourceProvider, context, !z);
    }

    public final void m0(boolean z) {
        if (this.i0 != 0) {
            return;
        }
        if (this.n0 == null) {
            this.n0 = W1();
        }
        int i = this.currentAccount;
        byte b = 1;
        if (!li7.s1(i).a4.getBoolean("news_src_archive_answered", false)) {
            li7.s1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        et7 e = et7.e(i);
        e.a = z;
        e.q(i);
        if (V1() != 2) {
            this.i0 = (byte) 1;
        }
        this.m0 = false;
        a2(this.b[1]);
        et7.l(this.currentAccount, new nr7(this, b));
    }

    public final void m1(TLObject tLObject, TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(tL_feed_setInterestCategories.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = tL_feed_setInterestCategories.category_ids;
            TL_feed.TL_interestCategories f = et7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                et7.e(i).r(i);
            }
            this.s = true;
            is7[] is7VarArr = this.b;
            for (int size = is7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (is7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    is7VarArr[0].a.remove(size);
                }
            }
            a2(is7VarArr[0]);
            e41 Q = m41.b0(this).Q(R.raw.contact_check, 36, jh6.M0(2131747959, null));
            i31 i31Var = Q.e;
            Q.l = true;
            i31Var.pillStyle = true;
            i31Var.f();
            if (i31Var instanceof l31) {
                int themedColor = getThemedColor(jwb.wj);
                ((l31) i31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            gwb.x(null, 2131747960, m41.b0(this), null);
        }
        b2(true);
    }

    public final void n0(boolean z) {
        if (this.q0) {
            return;
        }
        if (z) {
            et7.o(this.currentAccount, this.r0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!li7.s1(i).a4.getBoolean("news_tr_answered", false)) {
            li7.s1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        et7 e = et7.e(i);
        e.d = z;
        e.q(i);
        this.q0 = true;
        a2(this.b[0]);
        b2(true);
        if (z) {
            et7.k(this.currentAccount, new nr7(this, b));
        } else {
            am.g3(new mr7(this, (byte) 3), 420L);
        }
        q0();
    }

    public final void n1() {
        jj5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void o0(int i) {
        View m;
        float V0;
        es7 es7Var = this.Y[i];
        hs7 hs7Var = this.b[i].g;
        if (es7Var == null || hs7Var == null || (m = hs7Var.g3.m(es7Var.e)) == null) {
            return;
        }
        boolean z = es7Var.h;
        js7 js7Var = this.V;
        if (z) {
            float V02 = V0(m, -1.0f);
            float f = es7Var.i - (es7Var.j * V02);
            float f2 = es7Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (js7Var.a - f2) / (1.0f - f2)));
            float f3 = es7Var.n;
            float f4 = 1.0f - max;
            V0 = f3 - (Math.max(0.0f, f3 - es7Var.l) * f4);
            float f5 = es7Var.o;
            float max2 = (Math.max(0.0f, es7Var.m - f5) * f4) + f5;
            if (f + V02 > max2) {
                f = max2 - V02;
            }
            if (f >= V0) {
                V0 = f;
            }
        } else {
            if (!es7Var.d) {
                es7Var.b = Math.round(r2) - ((es7Var.f + es7Var.g) - (V0(m, js7Var.b) / 2.0f));
                es7Var.d = true;
            }
            V0 = ((es7Var.f + es7Var.g) - (V0(m, -1.0f) / 2.0f)) + es7Var.b;
        }
        es7Var.a = V0;
        es7Var.c = true;
        hs7Var.g3.g1(es7Var.e, Math.round(V0) - hs7Var.getPaddingTop());
    }

    public final void o1(uz5 uz5Var, ns7 ns7Var) {
        uz5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ns7Var.b;
            m41 b0 = m41.b0(this);
            ewb ewbVar = this.resourceProvider;
            mr7 mr7Var = new mr7(this, (byte) 7);
            wr7 wr7Var = new wr7(this, ns7Var, (byte) 3);
            int i2 = kj9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new t65(parentActivity, ewbVar, 0L, bArr, wr7Var, b0, mr7Var, i));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.N) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        y0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        iq5 iq5Var = this.parentLayout;
        if (iq5Var == null || !((ActionBarLayout) iq5Var).v()) {
            W0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, ru7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, ru7.R);
        getNotificationCenter().b(this, ru7.S);
        getNotificationCenter().b(this, ru7.r);
        boolean z = et7.e(this.currentAccount).c;
        this.f0 = z ? 1 : 0;
        byte b2 = 3;
        if (!z || z) {
            hl4[] hl4VarArr = this.D0;
            if (hl4VarArr[z ? 1 : 0] == null) {
                is7 is7Var = this.b[z ? 1 : 0];
                if (!is7Var.A && !is7Var.B) {
                    int i2 = this.currentAccount;
                    hl4 hl4Var = new hl4();
                    zk7 a0 = zk7.a0(i2);
                    a0.a.b(new yb5((Object) a0, z ? 1 : 0, (Object) new sr0(i2, hl4Var, b2), (byte) 15));
                    hl4VarArr[z ? 1 : 0] = hl4Var;
                }
            }
        }
        if (tt7.f(this.currentAccount)) {
            Utilities.e.b(new po3((byte) 21));
        }
        s1();
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new nx0(i3, b2));
        while (true) {
            md4[] md4VarArr = this.Z;
            if (i >= md4VarArr.length) {
                break;
            }
            md4VarArr[i] = new md4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        am.g3(this.a0, 100L);
        String i4 = nd4.i(this.currentAccount);
        if (i4 != null) {
            nd4.e.postRunnable(new vw2(i4, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.A0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((ls7) it.next()).b);
        }
        hashMap.clear();
        W0();
        this.h = true;
        am.r(this.a0);
        wd4 wd4Var = this.b0;
        wd4Var.e &= wd4Var.d;
        wd4Var.b();
        for (md4 md4Var : this.Z) {
            md4Var.a.b(false);
            md4Var.a();
        }
        zxa zxaVar = this.V.c;
        if (zxaVar != null) {
            zxaVar.d();
        }
        Iterator it2 = this.W.values().iterator();
        while (it2.hasNext()) {
            zxa zxaVar2 = ((js7) it2.next()).c;
            if (zxaVar2 != null) {
                zxaVar2.d();
            }
        }
        Iterator it3 = this.X.values().iterator();
        while (it3.hasNext()) {
            zxa zxaVar3 = ((js7) it3.next()).c;
            if (zxaVar3 != null) {
                zxaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        mr7 mr7Var = this.S;
        if (mr7Var != null) {
            am.r(mr7Var);
        }
        getNotificationCenter().n(this, ru7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ru7.R);
        getNotificationCenter().n(this, ru7.S);
        getNotificationCenter().n(this, ru7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (is7 is7Var : this.b) {
            ur7 ur7Var = is7Var.I;
            if (ur7Var != null) {
                am.r(ur7Var);
                is7Var.I.run();
            }
            is7Var.g = null;
            is7Var.h = null;
            is7Var.i = null;
            is7Var.j = null;
            is7Var.k = null;
            is7Var.l = null;
            is7Var.m = null;
            is7Var.n = null;
            is7Var.o = null;
            is7Var.p = null;
            is7Var.q = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        rs1 rs1Var;
        super.onResume();
        iq5 iq5Var = this.parentLayout;
        if (iq5Var == null || !((ActionBarLayout) iq5Var).v()) {
            W0();
        }
        x0();
        if (!this.d0 || (rs1Var = this.x) == null) {
            return;
        }
        x1(rs1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            s45 s45Var = this.a;
            if (s45Var != null) {
                s45Var.a(getThemedColor(jwb.d6));
            }
            nl3 nl3Var = this.E;
            if (nl3Var != null) {
                nl3Var.updateColors();
            }
            getThemedColor(jwb.n6);
            for (int i = 0; i < 2; i++) {
                is7 is7Var = this.b[i];
                int i2 = jwb.Hi;
                int themedColor = getThemedColor(i2);
                TextView textView = is7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = is7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = is7Var.l;
                if (linearLayout != null) {
                    int M = am.M(19.0f);
                    int themedColor2 = getThemedColor(jwb.Di);
                    int r1 = jwb.r1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(jwb.i0(M, M, M, M, themedColor2, r1, r1));
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            W0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        vb vbVar = this.C0;
        if (vbVar == null || vbVar.getVisibility() != 0) {
            return;
        }
        vb vbVar2 = this.C0;
        if (z) {
            f = 1.0f - f;
        }
        vbVar2.setAlpha(f);
    }

    @Override // had
    public final void p(kbd kbdVar) {
        int i = kbdVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        b2(false);
    }

    public final void p0(int i, hl4 hl4Var) {
        if (this.h) {
            return;
        }
        is7 is7Var = this.b[i];
        is7Var.A = false;
        is7Var.B = true;
        uk7 uk7Var = (uk7) hl4Var.b;
        if (uk7Var == null || ((ArrayList) hl4Var.c) == null || !is7Var.a.isEmpty() || ((ArrayList) hl4Var.c).isEmpty()) {
            if (!is7Var.t) {
                u1(i, false);
                return;
            } else {
                if (is7Var.D) {
                    x1(i);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = (ArrayList) hl4Var.c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            j0(is7Var, (ca7) obj, -1);
        }
        is7Var.G = uk7Var.d;
        is7Var.H = uk7Var.e;
        is7Var.t = true;
        hs7 hs7Var = is7Var.g;
        if (hs7Var != null) {
            hs7Var.h3.O(false);
            is7Var.g.post(new lr7(this, i, (byte) 4));
        }
        x1(i);
    }

    public final /* synthetic */ void p1() {
        if (this.q0) {
            return;
        }
        this.p0 = true;
        HashSet hashSet = this.r0;
        hashSet.clear();
        HashSet g = et7.g(this.currentAccount);
        if (g == null) {
            g = et7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(tt7.l(this.currentAccount));
        a2(this.b[0]);
        b2(true);
    }

    public final void q0() {
        for (is7 is7Var : this.b) {
            if (is7Var.g != null) {
                for (int i = 0; i < is7Var.g.getChildCount(); i++) {
                    View childAt = is7Var.g.getChildAt(i);
                    if (childAt instanceof oc4) {
                        ((oc4) childAt).D(true);
                    }
                }
            }
        }
        Y1(0);
    }

    public final void q1(String str) {
        if (str.equals(tt7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.r0;
        if (equals) {
            p3f.b(this, ed4.P, tt7.l(this.currentAccount), new HashSet(hashSet), null, new nr7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        a2(this.b[0]);
        b2(true);
    }

    public final /* synthetic */ void r1() {
        this.glassEngine.g();
    }

    public final void s0(qd4 qd4Var, boolean z, String str) {
        this.b0.a(qd4Var, z, PhotoViewer.C0() && PhotoViewer.r0().V0());
        nd4.c(this.currentAccount, qd4Var, str);
    }

    public final void s1() {
        if (this.h || li7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        li7 messagesController = getMessagesController();
        if (messagesController.V1.get(1) || messagesController.W0(1).size() >= 1000) {
            return;
        }
        boolean z = messagesController.W1.get(1);
        boolean z2 = !z;
        if (z && messagesController.X1.get(1)) {
            return;
        }
        messagesController.d3(1, -1, 100, z2, null);
    }

    public final void t0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().o1(arrayList, arrayList2, true, true);
    }

    public final void t1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new qr7(this, (byte) 0)), this.classGuid);
    }

    public final void u0(int i) {
        this.B0[i] = -1;
        is7 is7Var = this.b[i];
        Iterator it = this.A0.entrySet().iterator();
        while (it.hasNext()) {
            ls7 ls7Var = (ls7) ((Map.Entry) it.next()).getValue();
            if (ls7Var.c == i) {
                ArrayList arrayList = is7Var.a;
                ca7 ca7Var = ls7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == ca7Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(ls7Var.b);
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        bs7 bs7Var;
        is7 is7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (is7Var.s) {
            is7Var.w |= z;
            return;
        }
        if (z || !is7Var.u) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.R)) {
                    return;
                }
                if (!z && (this.S != null || !is7Var.t)) {
                    return;
                }
            }
            String str = this.R;
            is7Var.x = z;
            is7Var.y = z;
            if (z) {
                is7Var.f.clear();
                is7Var.E = false;
                if (i == 0 || i == 1) {
                    is7Var.F = System.currentTimeMillis();
                    d2(i, true);
                }
            } else if (!is7Var.t && (i == 0 || i == 1)) {
                is7Var.F = System.currentTimeMillis();
            }
            if (z && (bs7Var = is7Var.i) != null) {
                bs7Var.setRefreshing(true);
            }
            is7Var.s = true;
            is7Var.v = false;
            a2(is7Var);
            if (z) {
                K1(i);
            }
            if (i == 0 || i == 2) {
                TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                tL_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tL_feed_getForYou2.query = str;
                }
                tL_feed_getForYou2.refresh = i == 0 && z && is7Var.z;
                is7Var.z = false;
                tL_feed_getForYou = tL_feed_getForYou2;
            } else {
                TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                tL_feed_getFeed.limit = 30;
                tL_feed_getFeed.offset_position = z ? null : is7Var.G;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new bg7(this, is7Var, i, str, z)), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final es7 v0(int i) {
        int S;
        hs7 hs7Var = this.b[i].g;
        if (hs7Var == null || hs7Var.getChildCount() == 0 || !hs7Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (hs7Var.getHeight() - hs7Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < hs7Var.getChildCount(); i2++) {
            View childAt = hs7Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (S = RecyclerView.S(childAt)) != -1) {
                es7 es7Var = new es7();
                es7Var.e = S;
                es7Var.f = height;
                es7Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return es7Var;
            }
        }
        return null;
    }

    public final void v1(int i) {
        if (i == 0 || i == 1) {
            is7 is7Var = this.b[i];
            if (is7Var.A || is7Var.B || this.h) {
                return;
            }
            is7Var.A = true;
            hl4[] hl4VarArr = this.D0;
            hl4 hl4Var = hl4VarArr[i];
            hl4VarArr[i] = null;
            if (hl4Var == null) {
                int i2 = this.currentAccount;
                hl4Var = new hl4();
                zk7 a0 = zk7.a0(i2);
                a0.a.b(new yb5((Object) a0, i, (Object) new sr0(i2, (Object) hl4Var, (byte) 3), (byte) 15));
            }
            if (hl4Var.a) {
                p0(i, hl4Var);
            } else {
                hl4Var.d = new yb5((Object) this, i, (Object) hl4Var, (byte) 18);
            }
        }
    }

    @Override // ap6
    public final void w() {
        int currentPosition;
        if (this.O) {
            currentPosition = 2;
        } else {
            rs1 rs1Var = this.x;
            currentPosition = rs1Var != null ? rs1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            is7[] is7VarArr = this.b;
            if (is7VarArr[currentPosition].g != null) {
                if (currentPosition == 1 && is7VarArr[1].E) {
                    A1(1);
                } else {
                    M1(currentPosition);
                }
            }
        }
    }

    public final void w0(int i, ca7 ca7Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        tt7 tt7Var = this.o0;
        if (i != 0 || ca7Var == null || tt7Var.k(ca7Var.k) != 2 || (j = tt7Var.j(ca7Var.k)) == null || "?".equals(j)) {
            return;
        }
        hdc hdcVar = getMessagesController().l4;
        String l = tt7.l(this.currentAccount);
        hdcVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (ca7Var == null) {
            str = null;
        } else {
            str = ca7.B0(ca7Var.k) + "_" + ca7Var.f1();
        }
        xz6.u(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((ca7Var == null || ca7Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(ca7Var != null ? ca7Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(ca7Var == null ? 0 : ca7Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (ca7Var == null || ca7Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = ca7Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long B0 = ca7.B0(ca7Var.k);
        adc adcVar = new adc();
        adcVar.a = message.edit_date;
        adcVar.b = j;
        adcVar.c = l;
        adcVar.d = message.translatedText;
        synchronized (hdcVar.w) {
            hdcVar.w.put(B0 + "_" + message.id, adcVar);
        }
        Log.d("NEWSTR", "premium=" + hdcVar.getUserConfig().p() + " chatTr=" + hdcVar.r() + " avail=" + hdcVar.v(B0) + " hasSetting=" + hdcVar.a.indexOfKey(B0) + " hidden=" + hdcVar.z(B0) + " restricted=" + hdcVar.w(j) + " chatTo=" + hdcVar.m(B0));
        if (!hdcVar.getUserConfig().p() || !hdcVar.r() || !hdcVar.v(B0) || hdcVar.a.indexOfKey(B0) >= 0 || hdcVar.z(B0) || hdcVar.w(j)) {
            return;
        }
        synchronized (hdcVar) {
            hdcVar.b.add(Long.valueOf(B0));
            hdcVar.e.put(Long.valueOf(B0), j);
            if (!l.equals(hdcVar.m(B0))) {
                hdcVar.d.put(Long.valueOf(B0), l);
            }
            hdcVar.a.put(B0, Boolean.TRUE);
        }
        hdcVar.I();
        ArrayList arrayList = (ArrayList) hdcVar.n.U.f(B0);
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ca7 ca7Var2 = (ca7) obj;
                if (ca7Var2 != null && hdcVar.a(ca7Var2.k) && ca7Var2.i6(false)) {
                    ru7.f(hdcVar.currentAccount).k(2, 0);
                }
            }
        }
        ru7.f(hdcVar.currentAccount).k(ru7.R1, Long.valueOf(B0), Boolean.TRUE);
    }

    public final void w1(is7 is7Var) {
        hs7 hs7Var;
        int i;
        int i2;
        if (this.h || (hs7Var = is7Var.g) == null) {
            return;
        }
        int K0 = hs7Var.g3.K0();
        int M0 = is7Var.g.g3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                ggc G = is7Var.g.h3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof ca7) {
                        TLRPC.Message message2 = ((ca7) obj).k;
                        if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                            message = message2;
                        }
                    }
                }
                K0++;
            }
            if (message != null) {
                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                feedPosition.date = message.date;
                feedPosition.peer = message.peer_id;
                feedPosition.id = message.id;
                if (Z0(feedPosition, is7Var.H)) {
                    is7Var.H = feedPosition;
                    zk7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new fi7(messagesStorage, is7Var.G, is7Var.H, (byte) 5));
                    byte b = 1;
                    d2(1, true);
                    ur7 ur7Var = is7Var.I;
                    if (ur7Var != null) {
                        am.r(ur7Var);
                    }
                    ur7 ur7Var2 = new ur7(this, is7Var, b);
                    is7Var.I = ur7Var2;
                    am.g3(ur7Var2, 500L);
                }
            }
        }
    }

    public final void x0() {
        int i = this.w;
        int i2 = uma.R0;
        if (i != i2) {
            this.w = i2;
            for (is7 is7Var : this.b) {
                hs7 hs7Var = is7Var.g;
                if (hs7Var != null) {
                    hs7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < is7Var.g.getChildCount(); i3++) {
                        View childAt = is7Var.g.getChildAt(i3);
                        if (childAt instanceof oc4) {
                            oc4 oc4Var = (oc4) childAt;
                            if (oc4Var.F0 != uma.R0) {
                                ca7 ca7Var = oc4Var.Q;
                                if (ca7Var != null) {
                                    oc4Var.x(ca7Var, oc4Var.R);
                                } else {
                                    oc4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (this.h) {
            return;
        }
        if (i == 0 || i == 1) {
            is7[] is7VarArr = this.b;
            is7 is7Var = is7VarArr[i];
            if (!is7Var.B) {
                is7Var.D = true;
                return;
            }
            if (!T0(is7Var)) {
                is7Var.D = false;
                is7Var.F = System.currentTimeMillis();
                return;
            }
            if (is7Var.s || is7Var.C) {
                is7Var.D = false;
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (i == 0) {
                long j = is7Var.F;
                if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                    is7Var.D = false;
                    return;
                }
            }
            is7Var.D = false;
            is7Var.F = currentTimeMillis;
            if (this.h) {
                return;
            }
            if (i == 0 || i == 1) {
                is7 is7Var2 = is7VarArr[i];
                if (is7Var2.C || is7Var2.s) {
                    return;
                }
                is7Var2.C = true;
                if (i == 0) {
                    TL_feed.TL_feed_getForYou tL_feed_getForYou = new TL_feed.TL_feed_getForYou();
                    tL_feed_getForYou.limit = 30;
                    tL_feed_getFeed = tL_feed_getForYou;
                } else {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed2 = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed2.limit = 30;
                    tL_feed_getFeed2.offset_position = null;
                    tL_feed_getFeed = tL_feed_getFeed2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new wg7(this, is7Var2, i)), this.classGuid);
            }
        }
    }

    public final void y0() {
        nl3 nl3Var = this.E;
        if (nl3Var == null || !this.N) {
            return;
        }
        nl3Var.post(new qa7(nl3Var, (byte) 15));
        this.E.r.getText().clear();
        am.w1(this.E.r);
        this.E.r.clearFocus();
        this.E.setCloseButtonVisible(false);
        S1(false);
    }

    public final void y1() {
        if (this.h) {
            return;
        }
        z1();
        js7 js7Var = this.V;
        if (js7Var.b()) {
            return;
        }
        Iterator it = this.W.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            js7 js7Var2 = (js7) it.next();
            if (js7Var2.b()) {
                z = true;
            } else if (js7Var2.b == js7Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            z |= ((js7) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.Y, (Object) null);
        is7[] is7VarArr = this.b;
        for (is7 is7Var : is7VarArr) {
            hs7 hs7Var = is7Var.g;
            if (zr8.A(hs7Var)) {
                int i = hs7.G3;
                hs7Var.S1();
            }
        }
        for (int i2 = 0; i2 < is7VarArr.length; i2++) {
            F1(i2);
            D1(i2);
        }
    }

    public final void z0(String str) {
        if (am.g(str)) {
            m41.b0(this).i(jh6.M0(2131743766, null)).j();
        }
    }

    public final void z1() {
        int i = 0;
        while (true) {
            is7[] is7VarArr = this.b;
            if (i >= is7VarArr.length) {
                return;
            }
            hs7 hs7Var = is7VarArr[i].g;
            if (hs7Var != null) {
                for (int i2 = 0; i2 < hs7Var.getChildCount(); i2++) {
                    View childAt = hs7Var.getChildAt(i2);
                    if (childAt instanceof oc4) {
                        ((oc4) childAt).B();
                    } else if (childAt instanceof yb4) {
                        ((yb4) childAt).p();
                    }
                }
                o0(i);
            }
            i++;
        }
    }

    @Override // had
    public final void x() {
    }
}

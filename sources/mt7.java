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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mt7 extends e implements xp6, nv7, kcd {
    public static final ee4 F0 = new ee4(null, 0, null);
    public final HashMap A0;
    public final int[] B0;
    public wb C0;
    public final vl4[] D0;
    public bm3 E;
    public tm0 E0;
    public float F;
    public ValueAnimator G;
    public int H;
    public j09 I;
    public o61 J;
    public Boolean K;
    public ct7 L;
    public iva M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public ls7 S;
    public hva T;
    public boolean U;
    public final jt7 V;
    public final HashMap W;
    public final HashMap X;
    public final et7[] Y;
    public final ce4[] Z;
    public i55 a;
    public final ls7 a0;
    public final it7[] b;
    public final me4 b0;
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
    public final su7 o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final HashSet r0;
    public boolean s;
    public final ot7[] s0;
    public db9 t0;
    public db9 u0;
    public int v0;
    public int w;
    public boolean w0;
    public rs1 x;
    public boolean x0;
    public at7 y;
    public int y0;
    public um5 z0;

    public mt7() {
        super(null);
        byte b = 0;
        this.b = new it7[]{new it7(), new it7(), new it7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = goa.S0;
        this.R = "";
        boolean z = lj7.e1().getBoolean("news_expanded", false);
        this.U = z;
        float f = z ? 1.0f : 0.0f;
        this.V = new jt7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new et7[3];
        this.Z = new ce4[3];
        this.a0 = new ls7(this, (byte) 9);
        this.b0 = new me4(new vu3((byte) 23), new xd4(de4.i(this.currentAccount), b));
        this.e0 = -1;
        this.j0 = new HashSet();
        this.k0 = new HashSet();
        this.l0 = 1;
        this.o0 = new su7(this.currentAccount, new ms7(this, (byte) 6));
        this.r0 = new HashSet();
        this.s0 = new ot7[2];
        this.v0 = -1;
        this.y0 = -1;
        this.A0 = new HashMap();
        this.B0 = new int[]{-1, -1, -1};
        this.D0 = new vl4[2];
    }

    public static TLRPC.Message B1(ArrayList arrayList) {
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

    public static String D1(int i, ab7 ab7Var) {
        return i + "_" + ab7.B0(ab7Var.k) + "_" + ab7Var.f1();
    }

    public static String H1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(ab7.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void J0(int i, vl4 vl4Var, ul7 ul7Var, ArrayList arrayList) {
        if (ul7Var != null) {
            ArrayList arrayList2 = ul7Var.c;
            ArrayList arrayList3 = ul7Var.b;
            if (!arrayList3.isEmpty()) {
                lj7.s1(i).k4(arrayList3, true);
            }
            if (!arrayList2.isEmpty()) {
                lj7.s1(i).d4(arrayList2, true);
            }
        }
        vl4Var.b = ul7Var;
        vl4Var.c = arrayList;
        vl4Var.a = true;
        vc5 vc5Var = (vc5) vl4Var.d;
        vl4Var.d = null;
        if (vc5Var != null) {
            vc5Var.run();
        }
    }

    public static boolean S0(it7 it7Var) {
        ArrayList arrayList = it7Var.a;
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

    public static boolean T0(it7 it7Var) {
        ArrayList arrayList = it7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof ab7) {
                return true;
            }
        }
        return false;
    }

    public static float V0(View view, float f) {
        int height;
        if (view instanceof ed4) {
            ed4 ed4Var = (ed4) view;
            if (f < 0.0f) {
                f = ed4Var.getProgress();
            }
            height = bm.X1(Math.max(0.0f, Math.min(1.0f, f)), ed4Var.g0, ed4Var.h0);
        } else {
            if (view instanceof oc4) {
                oc4 oc4Var = (oc4) view;
                if (f < 0.0f) {
                    f = oc4Var.getProgress();
                }
                return (1.0f - oc4Var.g0) * bm.X1(Math.max(0.0f, Math.min(1.0f, f)), oc4Var.S.p, oc4Var.T.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static void Y1(it7 it7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = it7Var.a;
            HashSet hashSet = it7Var.b;
            if (i >= arrayList.size()) {
                return;
            }
            if ((arrayList.get(i) instanceof ab7) && (i2 = i2 + 1) > 300) {
                int i3 = i - 1;
                ab7 ab7Var = (ab7) arrayList.remove(i);
                ArrayList arrayList2 = (ArrayList) it7Var.c.remove(ab7Var);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        ab7 ab7Var2 = (ab7) obj;
                        if (ab7Var2 != null && ab7Var2.k != null) {
                            hashSet.remove(ab7.B0(ab7Var2.k) + ":" + ab7Var2.k.id);
                        }
                    }
                } else if (ab7Var.k != null) {
                    hashSet.remove(ab7.B0(ab7Var.k) + ":" + ab7Var.k.id);
                }
                i = i3;
            }
            i++;
        }
    }

    public static boolean Z0(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
        int i;
        int i2;
        if (feedPosition2 == null || (i = feedPosition.date) > (i2 = feedPosition2.date)) {
            return true;
        }
        return i == i2 && feedPosition.id > feedPosition2.id;
    }

    public static void i0(sd4 sd4Var, int i, HashSet hashSet) {
        ArrayList arrayList = sd4Var.i;
        String l = su7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = su7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = hfc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = su7.i(((zec) obj).a);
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
            String A0 = xdc.A0(xdc.F0(str3, null, null, true));
            if (A0 == null) {
                A0 = str3;
            }
            arrayList.add(new qd4(A0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                sd4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131747907, null).concat(" ￼"));
        ip2 ip2Var = new ip2(R.drawable.news_chevron_down, 2);
        ip2Var.c(bm.M(12.0f));
        spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new qd4(spannableStringBuilder, "more", null));
    }

    public static void l0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(f73.h).withEndAction(z ? null : new ca7(viewGroup, (byte) 14)).start();
    }

    public static void r0(it7 it7Var, List list, ee4 ee4Var) {
        HashMap hashMap = it7Var.d;
        if (ee4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(H1(message))) {
                    hashMap.put(H1(message), ee4Var);
                }
            }
        }
    }

    public final FrameLayout A0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(bm.M(24.0f), bm.M(24.0f), bm.M(24.0f), bm.M(24.0f));
        frameLayout.addView(linearLayout, h3f.e(-1, -2, 17));
        mf0 mf0Var = new mf0(context);
        linearLayout.addView(mf0Var, h3f.r(rv7.N1, rv7.N1, 1));
        py6.d0(this.currentAccount).f2(mf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(hi6.M0(i == 1 ? 2131747955 : i == 2 ? 2131747956 : 2131747957, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        ezb.X(textView, cyb.A6, getResourceProvider());
        textView.setGravity(17);
        TextView m = ct8.m(linearLayout, textView, h3f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(hi6.M0(i == 1 ? 2131747958 : i == 2 ? 2131747959 : 2131747960, null));
        m.setTextSize(14.0f);
        ezb.X(m, cyb.s6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, h3f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void A1(nt7 nt7Var) {
        ot7 ot7Var;
        if (TextUtils.isEmpty(nt7Var.f) || getParentActivity() == null) {
            return;
        }
        ot7[] ot7VarArr = this.s0;
        int length = ot7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                ot7Var = null;
                break;
            }
            ot7Var = ot7VarArr[i];
            if (ot7Var != null && (ot7Var.d.contains(nt7Var) || ot7Var.c.contains(nt7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (ot7Var != null) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = nt7Var.b.random_id;
            tL_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(ot7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
        }
        v11.t(getParentActivity(), Uri.parse(nt7Var.f), true, false, false, null, null, false, getMessagesController().n4.J2.f, false, false);
    }

    @Override // xp6
    public final m55 B() {
        return getBaseSimpleGlass().f();
    }

    public final cj2 B0(Context context) {
        gb9 gb9Var = new gb9(context);
        gb9Var.f(R.raw.utyan_empty, rv7.N1, rv7.N1, null);
        gb9Var.d();
        TextView textView = new TextView(context);
        textView.setText(hi6.M0(2131745440, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        ezb.X(textView, cyb.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(hi6.M0(2131745447, null));
        textView2.setTextSize(14.0f);
        ezb.X(textView2, cyb.s6, getResourceProvider());
        textView2.setGravity(17);
        cj2 cj2Var = new cj2(context, textView, textView2, gb9Var);
        cj2Var.setOrientation(1);
        cj2Var.setGravity(17);
        cj2Var.setPadding(bm.M(24.0f), bm.M(12.0f), bm.M(24.0f), bm.M(12.0f));
        cj2Var.addView(gb9Var, h3f.t(rv7.N1, rv7.N1, 1, 0, 0, 0, 16));
        cj2Var.addView(textView, h3f.o(-1, -2));
        cj2Var.addView(textView2, h3f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return cj2Var;
    }

    public final ht7 C0(Context context, int i) {
        it7 it7Var = this.b[i];
        ht7 ht7Var = new ht7(this, context, i, new f((Object) this, i, (Object) it7Var, (Object) context, (byte) 7), new wf((Object) this, i, (Object) it7Var, (byte) 10), new qh((Object) this, i, (byte) 15));
        ht7Var.setClipToPadding(false);
        ht7Var.setPadding(0, N0(), 0, O0(i));
        ht7Var.k(new dt7(this, i, ht7Var, it7Var));
        this.glassEngine.b(ht7Var);
        return ht7Var;
    }

    public final void C1(int i) {
        ht7 ht7Var;
        int height;
        int i2;
        int i3;
        ot7 ot7Var;
        View view;
        Integer num;
        ot7 h0 = h0(i);
        it7 it7Var = this.b[i];
        if (h0 != null) {
            ArrayList arrayList = h0.d;
            ArrayList arrayList2 = h0.c;
            if (this.h) {
                return;
            }
            ht7 ht7Var2 = it7Var.g;
            HashMap hashMap = it7Var.J;
            if (ht7Var2 == null || !it7Var.t) {
                return;
            }
            if ((it7Var.s && it7Var.x) || it7Var.v || Y0() || (height = (ht7Var = it7Var.g).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < ht7Var.getChildCount(); i4++) {
                View childAt = ht7Var.getChildAt(i4);
                if (childAt instanceof ed4) {
                    ed4 ed4Var = (ed4) childAt;
                    if (ed4Var.getMessage() != null) {
                        String H1 = H1(ed4Var.getMessage().k);
                        hashMap2.put(H1, childAt);
                        hashMap.put(H1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = it7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof ab7) {
                    arrayList3.add(H1(((ab7) obj).k));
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
                nt7 nt7Var = arrayList.isEmpty() ? null : (nt7) o40.h(i6, arrayList);
                int indexOf = nt7Var == null ? -1 : arrayList3.indexOf(nt7Var.i);
                if (nt7Var == null) {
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
                int size4 = (nt7Var == null || !it7Var.u) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    ot7Var = h0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && nt7Var != null) {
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
                    if (i10 >= i9 && (nt7Var == null || f2 >= (height << 1))) {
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
                    h0 = ot7Var;
                }
                i10 = -1;
                if (i10 < 0 && nt7Var == null && it7Var.u) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                nt7 nt7Var2 = (nt7) arrayList2.remove(0);
                nt7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(nt7Var2);
                i6 = i2;
                i8 = i6;
                h0 = ot7Var;
            }
            i2 = i6;
            if (i8 != 0) {
                Z1(it7Var);
            }
            nt7 nt7Var3 = arrayList.isEmpty() ? null : (nt7) o40.h(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (nt7Var3 == null || (arrayList3.indexOf(nt7Var3.i) <= i7 && !it7Var.u)) {
                    J1(i);
                }
            }
        }
    }

    public final void D0(Context context, int i) {
        it7 it7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        kt7 kt7Var = new kt7(context);
        tm0 tm0Var = this.E0;
        tm0 tm0Var2 = tm0Var;
        if (tm0Var == null) {
            i55 i55Var = new i55();
            this.a = i55Var;
            i55Var.a(getThemedColor(cyb.X5));
            tm0 tm0Var3 = new tm0(i55Var, i55Var, i55Var);
            this.E0 = tm0Var3;
            tm0Var2 = tm0Var3;
        }
        rm0 c = tm0Var2.c(kt7Var, new km0(cyb.X5, this.resourceProvider), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        kt7Var.setBackground(c);
        kt7Var.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), bm.M(11.0f));
        r9f.b(kt7Var, 0.02f, 1.2f);
        int i2 = cyb.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = bm.M(19.0f);
        int themedColor2 = getThemedColor(cyb.xi);
        int p1 = cyb.p1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(cyb.g0(M, M, M, M, themedColor2, p1, p1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, h3f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(hi6.M0(2131747942, null));
        linearLayout.addView(textView, h3f.t(-2, -2, 16, 5, 0, 0, 0));
        kt7Var.addView(linearLayout, h3f.e(-2, -1, 17));
        kt7Var.setOnClickListener(new w0(this, i, (byte) 14));
        kt7Var.setVisibility(4);
        kt7Var.setAlpha(0.0f);
        frameLayout.addView(kt7Var, h3f.e(-2, -1, 17));
        it7Var.j = frameLayout;
        it7Var.k = kt7Var;
        it7Var.l = linearLayout;
        it7Var.m = imageView;
        it7Var.n = textView;
        it7Var.o = Boolean.FALSE;
    }

    public final void E0(String str) {
        HashSet g = eu7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            eu7.o(this.currentAccount, g);
            eu7.k(this.currentAccount, null);
        }
        q0();
        boolean[] zArr = new boolean[1];
        m41.b0(this).K(R.raw.msg_translate, xdc.z0(bm.V2(hi6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, xdc.F0(str, zArr, null, true)))), hi6.M0(2131745129, null), new ls7(this, (byte) 14)).j();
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
    public final void E1(int i) {
        rjc rjcVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<ab7> arrayList;
        TLRPC.PhotoSize x;
        cd4 cd4Var;
        if (this.h || i < 0) {
            return;
        }
        it7[] it7VarArr = this.b;
        if (i < it7VarArr.length) {
            it7 it7Var = it7VarArr[i];
            ht7 ht7Var = it7Var.g;
            ArrayList arrayList2 = it7Var.a;
            if (ht7Var == null || (rjcVar = ht7Var.h3) == null || arrayList2.isEmpty() || (M0 = ht7Var.g3.M0()) < 0) {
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
                    gic G = rjcVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof ab7) {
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
                wf4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof ab7) {
                        i4++;
                        ab7 ab7Var = (ab7) obj2;
                        ArrayList arrayList3 = (ArrayList) it7Var.c.get(ab7Var);
                        jt7 jt7Var = (jt7) this.W.get(D1(i, ab7Var));
                        if (jt7Var == null) {
                            jt7Var = this.V;
                        }
                        boolean z2 = jt7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(ab7Var);
                        ?? r9 = z;
                        for (ab7 ab7Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = ed4.R0;
                                int a1 = z2 ? bm.a1(z) : bm.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = ed4.s(ab7Var2);
                                it7 it7Var2 = it7Var;
                                if (s != null) {
                                    TLRPC.PhotoSize x2 = wf4.x(s.sizes, a1, z3, null, true);
                                    if (x2 != null && x2.location != null) {
                                        cd4Var = new cd4(st5.i(x2, s), x2);
                                    }
                                    cd4Var = null;
                                } else {
                                    TLRPC.Document F02 = ab7Var2.F0();
                                    if (F02 != null && (x = wf4.x(F02.thumbs, a1, z3, null, true)) != null && x.location != null) {
                                        cd4Var = new cd4(st5.c(x, F02), x);
                                    }
                                    cd4Var = null;
                                }
                                if (cd4Var == null) {
                                    it7Var = it7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = cd4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String s2 = wf4.s(null, photoSize);
                                    if (!TextUtils.isEmpty(s2)) {
                                        HashMap hashMap = this.A0;
                                        if (!hashMap.containsKey(s2)) {
                                            fileLoader.getClass();
                                            if (!wf4.L(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(s2, new lt7(ab7Var, photoSize, i));
                                                fileLoader.X(cd4Var.a, ab7Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    it7Var = it7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    it7Var = it7Var;
                    z = false;
                }
            }
        }
    }

    public final String F0(int i, ab7 ab7Var) {
        String j;
        if (i == 0 && ab7Var != null && su7.f(this.currentAccount)) {
            TLRPC.Message message = ab7Var.k;
            su7 su7Var = this.o0;
            if (su7Var.k(message) != 0 && (j = su7Var.j(ab7Var.k)) != null && !"?".equals(j) && xdc.F0(j, null, null, false) != null) {
                return j;
            }
        }
        return null;
    }

    public final void F1(gw1 gw1Var, int i, ab7 ab7Var) {
        ge4 G0 = G0(i, ab7Var, "open_post", null);
        ee4 ee4Var = G0.f;
        if (ee4Var != null) {
            gw1Var.Kb = new c01(ee4Var, new int[]{G0.d}, ab7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        gw1Var.Lb = G0;
    }

    public final ge4 G0(int i, ab7 ab7Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-ab7.B0(ab7Var.k)));
        long B0 = ab7.B0(ab7Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        it7[] it7VarArr = this.b;
        Integer num = (Integer) it7VarArr[i].e.get(H1(ab7Var.k));
        return new ge4(B0, j, num != null ? num.intValue() : ab7Var.f1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (ee4) it7VarArr[i].d.get(H1(ab7Var.k)), de4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final c8 G1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(rv7.p2);
        c8Var.setOnClickListener(new ey5(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    @Override // xp6
    public final void H() {
        x0();
        rs1 rs1Var = this.x;
        if (rs1Var != null) {
            w1(rs1Var.getCurrentPosition());
        }
    }

    public final LinearLayout H0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(bm.M(220.0f));
        linearLayout.setMinimumHeight(bm.M(64.0f));
        int themedColor = getThemedColor(cyb.z8);
        int themedColor2 = getThemedColor(cyb.y8);
        int themedColor3 = getThemedColor(cyb.C5);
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
            linearLayout2.addView(imageView, h3f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(hi6.M0(z ? 2131747947 : 2131747940, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, h3f.t(-2, -2, 1, 0, 3, 0, 0));
            float M = bm.M(i);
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
            linearLayout2.setOnClickListener(new yy2(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, h3f.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final int I0(int i) {
        it7 it7Var = this.b[i];
        ht7 ht7Var = it7Var.g;
        int i2 = -1;
        if (ht7Var != null && ht7Var.getChildCount() != 0) {
            int round = Math.round(P0(i));
            for (int i3 = 0; i3 < it7Var.g.getChildCount(); i3++) {
                View childAt = it7Var.g.getChildAt(i3);
                it7Var.g.getClass();
                int T = RecyclerView.T(childAt);
                if (T >= 0 && childAt.getBottom() > bm.M(1.0f) + round && (i2 < 0 || T < i2)) {
                    i2 = T;
                }
            }
        }
        return i2;
    }

    public final void I1(ge4 ge4Var) {
        this.b0.b();
        String i = de4.i(this.currentAccount);
        if (i != null) {
            de4.e.postRunnable(new wd4(i, ge4Var, (byte) 0));
        }
    }

    public final void J1(int i) {
        ot7 h0 = h0(i);
        if (h0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        ks7 ks7Var = new ks7(this, i, (byte) 1);
        if (h0.g || h0.h || !h0.c.isEmpty()) {
            return;
        }
        h0.g = true;
        TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
        tL_feed_getSponsoredMessages.for_you = h0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(h0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new tc((byte) 0), new bh7(h0, ks7Var, (byte) 2));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void K0() {
        if (lj7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        lj7.s1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.w0 = true;
        this.x0 = this.V.b > 0.5f;
        it7[] it7VarArr = this.b;
        Z1(it7VarArr[0]);
        Z1(it7VarArr[1]);
    }

    public final void K1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            it7 it7Var = this.b[i];
            zl7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = it7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof ab7) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    ab7 ab7Var = (ab7) obj;
                    ArrayList arrayList3 = (ArrayList) it7Var.c.get(ab7Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = ab7Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            ab7 ab7Var2 = (ab7) obj2;
                            if (ab7Var2 != null && (message = ab7Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            TL_feed.FeedPosition feedPosition = it7Var.G;
            TL_feed.FeedPosition feedPosition2 = it7Var.H;
            messagesStorage.getClass();
            messagesStorage.a.b(new ae7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) feedPosition, (Object) feedPosition2, (byte) 23));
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
            if (currentPosition == 1 && this.i0 == 0 && this.m0 && U1() == 2 && !this.j0.equals(this.k0)) {
                return 2;
            }
        }
        return 0;
    }

    public final void L1(int i) {
        it7 it7Var;
        ht7 ht7Var;
        if (i >= 0) {
            it7[] it7VarArr = this.b;
            if (i >= it7VarArr.length || (ht7Var = (it7Var = it7VarArr[i]).g) == null) {
                return;
            }
            if (ht7Var.g3.K0() < 2) {
                it7Var.g.D0(0);
                return;
            }
            this.Y[i] = null;
            k27 k27Var = it7Var.h;
            if (k27Var == null) {
                ht7 ht7Var2 = it7Var.g;
                k27Var = new k27(ht7Var2, ht7Var2.g3);
                it7Var.h = k27Var;
                k27Var.h = new is7(this);
                k27Var.i = new bz3(this, (byte) 1);
            }
            k27Var.e(1);
            it7Var.h.d(0, 0, false, false);
        }
    }

    public final void M0(int i, ab7 ab7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-ab7.B0(ab7Var.k)));
        if (TextUtils.isEmpty(bf2.K(M0, false))) {
            sb = null;
        } else {
            String K = bf2.K(getMessagesController().M0(Long.valueOf(-ab7.B0(ab7Var.k))), false);
            String l = o40.l(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder m = o40.m(l, "c/");
                m.append(-ab7.B0(ab7Var.k));
                m.append("/");
                m.append(ab7Var.f1());
                sb = m.toString();
            } else {
                StringBuilder p = ct8.p(l, K, "/");
                p.append(ab7Var.f1());
                sb = p.toString();
            }
        }
        tna tnaVar = new tna(getParentActivity(), arrayList, null, bf2.V(M0), sb, false, this.resourceProvider);
        tnaVar.j2 = new kq((Object) this, i, (Object) ab7Var, (byte) 10);
        showDialog(tnaVar);
    }

    public final void M1(String str) {
        if (str.equals(this.R)) {
            return;
        }
        this.R = str;
        it7[] it7VarArr = this.b;
        it7 it7Var = it7VarArr[2];
        ls7 ls7Var = this.S;
        if (ls7Var != null) {
            bm.r(ls7Var);
        }
        this.S = null;
        it7Var.a.clear();
        it7Var.b.clear();
        it7Var.c.clear();
        it7Var.d.clear();
        u0(2);
        it7Var.e.clear();
        it7Var.p = null;
        it7Var.t = false;
        it7Var.v = false;
        it7Var.u = false;
        it7Var.w = false;
        Z1(it7Var);
        byte b = 1;
        boolean z = this.N && !TextUtils.isEmpty(this.R);
        if (this.O != z) {
            this.O = z;
            ht7 ht7Var = it7VarArr[2].g;
            l0(this.x, !z);
            l0(ht7Var, z);
            if (z) {
                ht7Var.A0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new os7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ls7 ls7Var2 = new ls7(this, b);
        this.S = ls7Var2;
        bm.g3(ls7Var2, 500L);
    }

    public final int N0() {
        bva bvaVar = this.simpleActionBar;
        if (bvaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (bvaVar.getOccupyStatusBar() ? bm.m : 0);
    }

    public final float N1(int i) {
        ht7 ht7Var;
        View m;
        int M = bm.M(48.0f);
        if (i < 0 || i >= 2 || (ht7Var = this.b[i].g) == null || ht7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (ht7Var.g3.K0() > 0 || (m = ht7Var.g3.m(0)) == null || (ht7Var.W1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, ht7Var.getPaddingTop() - m.getY()));
    }

    public final int O0(int i) {
        int M = bm.M((L0() != 0 ? 60 : 0) + 72) + this.H;
        return i == 2 ? Math.max(M, this.P) : M;
    }

    public final void O1(int i, ab7 ab7Var, boolean z) {
        I1(G0(i, ab7Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            zu2.u(null, 2131747946, m41.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        eu7.m(this.currentAccount, -ab7.B0(ab7Var.k), new ms7(this, (byte) 4), true);
        it7 it7Var = this.b[i];
        if (it7Var.a.remove(ab7Var)) {
            it7Var.c.remove(ab7Var);
            Z1(it7Var);
        }
        zu2.u(null, 2131747939, m41.b0(this), R.raw.news_thumb_down, 36);
    }

    public final float P0(int i) {
        return Math.max(N0(), ((bm.M(48.0f) + (N0() - bm.M(9.0f))) - bm.M(4.0f)) - N1(i));
    }

    public final void P1(boolean z, boolean z2) {
        it7[] it7VarArr;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.B0, -1);
            b2(true);
            lj7.e1().edit().putBoolean("news_expanded", z).apply();
            R0();
            int i = 0;
            while (true) {
                it7VarArr = this.b;
                if (i >= it7VarArr.length) {
                    break;
                }
                et7[] et7VarArr = this.Y;
                if (z2) {
                    et7 et7Var = et7VarArr[i];
                    if (et7Var != null) {
                        et7Var.d = false;
                    }
                } else {
                    et7VarArr[i] = v0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.W.values().iterator();
            while (it.hasNext()) {
                ((jt7) it.next()).a(f);
            }
            this.V.a(f);
            if (lj7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) || this.w0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                Z1(it7VarArr[i2]);
            }
        }
    }

    @Override // kcd
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        a2(false);
    }

    public final int Q0() {
        bva bvaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - bm.M(48.0f)) / 2) + ((bvaVar == null || !bvaVar.getOccupyStatusBar()) ? 0 : bm.m);
    }

    public final void Q1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof yp6) {
                    ((yp6) eVar).F.a(z, true);
                }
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
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            M1("");
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new os7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(f73.h);
        this.G.start();
        c2(0, true);
        c2(1, true);
        a2(true);
    }

    @Override // kcd
    public final View S() {
        return this.fragmentView;
    }

    public final void S1(oc4 oc4Var) {
        final nt7 ad = oc4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final s06 L = s06.L(this, oc4Var);
                s06 M = L.M();
                c8 c8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, hi6.M0(2131753742, null), new uo1(L, b), false);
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
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: vs7
                        public final /* synthetic */ mt7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            nt7 nt7Var = ad;
                            s06 s06Var = L;
                            mt7 mt7Var = this.b;
                            switch (b2) {
                                case 0:
                                    s06Var.v();
                                    mt7Var.A1(nt7Var);
                                    break;
                                default:
                                    mt7Var.n1(s06Var, nt7Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        an textView = c8Var2.getTextView();
                        textView.setMaxWidth(bm.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, (byte) 5));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new ws7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b2 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new ws7(this, ad, b2), false);
                }
                L.b(R.drawable.msg_channel, hi6.M0(2131744808, null), new j20(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, hi6.M0(2131751726, null), new ws7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, hi6.M0(2131754939, null), new ls7(this, (byte) 4), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, hi6.M0(2131745870, null), new Runnable(this) { // from class: vs7
                        public final /* synthetic */ mt7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            nt7 nt7Var = ad;
                            s06 s06Var = L;
                            mt7 mt7Var = this.b;
                            switch (b22) {
                                case 0:
                                    s06Var.v();
                                    mt7Var.A1(nt7Var);
                                    break;
                                default:
                                    mt7Var.n1(s06Var, nt7Var);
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
                int M2 = bm.M(16.0f) + bm.M(8.0f) + (bm.M(48.0f) * (tL_sponsoredMessage.can_report ? (byte) 4 : (byte) 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int N0 = N0() + iArr[1];
                int M3 = bm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int height = (this.fragmentView.getRootView().getHeight() - N0) - M3;
                int width = oc4Var.getWidth();
                int height2 = oc4Var.getHeight();
                float M4 = width - bm.M(16.0f);
                float f = width;
                float d = d37.d((height - M2) - bm.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = bm.M(22.0f) / d;
                R0();
                L.Z(new ft7(M5, d, getThemedColor(cyb.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = d;
                L.a0 = true;
                L.W = N0;
                L.X = M3;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - d) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void T1() {
        bva bvaVar;
        View backButton;
        ht7 ht7Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (bvaVar = this.simpleActionBar) == null || (backButton = bvaVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        um5 um5Var = this.z0;
        if (um5Var != null) {
            um5Var.f(true);
        }
        um5 um5Var2 = new um5(getParentActivity(), 1);
        um5Var2.q(true);
        um5Var2.d = 3500L;
        um5Var2.U = true;
        um5Var2.e = true;
        um5Var2.r(12.0f);
        um5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
        um5Var2.v(14.0f);
        um5Var2.g1 = bm.O(16.0f);
        um5Var2.E = bm.O(7.0f);
        um5Var2.F = bm.O(6.0f);
        um5Var2.h1 = bm.O(2.5f);
        um5Var2.i1 = bm.O(4.0f);
        this.z0 = um5Var2;
        um5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, bm.M(8.0f), 0);
        rs1 rs1Var = this.x;
        it7 it7Var = this.b[rs1Var != null ? rs1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (ht7Var = it7Var.g) == null) {
            um5Var2.l(getBaseSimpleGlass().c);
        } else {
            um5Var2.V0 = ht7Var;
            um5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131747924, null));
        spannableStringBuilder.setSpan(new dic(bm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) hi6.M0(2131747923, null));
        um5Var2.u(spannableStringBuilder);
        um5Var2.r0 = new fl7(this, um5Var2, (byte) 9);
        ((FrameLayout) this.fragmentView).addView(um5Var2, h3f.e(-1, rv7.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        um5Var2.p(0.0f, scaleX - um5Var2.getPaddingLeft());
        um5Var2.setTranslationY((height - bm.O(1.67f)) + bm.M(4.0f));
        um5Var2.w();
    }

    public final xm0 U0(boolean z) {
        xm0 xm0Var = new xm0(this.resourceProvider);
        xm0Var.e = new ps7((byte) 0);
        xm0Var.d(285212672, 117440511);
        xm0Var.c(TLObject.FLAG_29, 301989887);
        xm0Var.b(TLObject.FLAG_29, 83886079);
        float O = bm.O(z ? 1.75f : 2.667f);
        float O2 = bm.O(z ? 0.6f : 0.85f);
        xm0Var.n = O;
        xm0Var.r = O2;
        float O3 = bm.O(0.4f);
        float O4 = bm.O(0.4f);
        xm0Var.f = O3;
        xm0Var.h = O4;
        return xm0Var;
    }

    public final int U1() {
        byte b = this.i0;
        if (b != 0) {
            return b;
        }
        if (lj7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) || eu7.b(this.currentAccount) <= 0) {
            return (lj7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || eu7.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    public final HashSet V1() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof ab7) {
                long B0 = ab7.B0(((ab7) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && eu7.h(this.currentAccount, B0)) {
                    hashSet.add(Long.valueOf(B0));
                }
            }
        }
        return hashSet;
    }

    public final void W0() {
        wb wbVar = this.C0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        this.C0.setVisibility(8);
        this.C0.setBackground(null);
        Q1(true);
    }

    public final void W1(int i) {
        ht7 ht7Var;
        if (this.h || this.N) {
            return;
        }
        if (i == 0 || i == 1) {
            rs1 rs1Var = this.x;
            if (rs1Var == null || rs1Var.getCurrentPosition() == i) {
                it7 it7Var = this.b[i];
                HashSet hashSet = it7Var.f;
                if (hashSet.isEmpty() || (ht7Var = it7Var.g) == null || ht7Var.getChildCount() == 0) {
                    return;
                }
                ht7 ht7Var2 = it7Var.g;
                int round = Math.round(P0(i));
                int height = ht7Var2.getHeight() - ht7Var2.getPaddingBottom();
                View m = ht7Var2.g3.m(0);
                if (m == null || m.getTop() < round - bm.M(1.0f)) {
                    int i2 = -1;
                    if (ht7Var2.canScrollVertically(-1)) {
                        for (int i3 = 0; i3 < ht7Var2.getChildCount(); i3++) {
                            View childAt = ht7Var2.getChildAt(i3);
                            int T = RecyclerView.T(childAt);
                            if (T >= 0 && childAt.getTop() >= round - bm.M(1.0f) && childAt.getBottom() <= bm.M(1.0f) + height && (i2 < 0 || T < i2)) {
                                i2 = T;
                            }
                        }
                        if (i2 >= 0) {
                            HashSet hashSet2 = new HashSet();
                            for (int i4 = 0; i4 < i2; i4++) {
                                gic G = ht7Var2.h3.G(i4);
                                if (G != null) {
                                    Object obj = G.H;
                                    if (obj instanceof ab7) {
                                        String H1 = H1(((ab7) obj).k);
                                        if (hashSet.contains(H1)) {
                                            hashSet2.add(H1);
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

    @Override // org.telegram.ui.ActionBar.e, xp6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (!b1(z)) {
            it7[] it7VarArr = this.b;
            int length = it7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    ht7 ht7Var = it7VarArr[i].g;
                    if (ct8.B(ht7Var) && ht7Var.v3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.O) {
                        rs1 rs1Var = this.x;
                        if (rs1Var != null && this.simpleActionBar != null && !rs1Var.r()) {
                            this.simpleActionBar.getLocationOnScreen(new int[2]);
                            if (motionEvent.getRawY() < this.simpleActionBar.getHeight() + r0[1] || z || this.x.getCurrentPosition() <= 0) {
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean X0(int i) {
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return false;
        }
        it7 it7Var = this.b[i];
        if ((i != 2 && !it7Var.B) || !it7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !it7Var.x) {
            return it7Var.s || !it7Var.t;
        }
        return false;
    }

    public final void X1(int i) {
        it7 it7Var;
        ht7 ht7Var;
        su7 su7Var;
        if (i != 0 || !su7.f(this.currentAccount) || (ht7Var = (it7Var = this.b[i]).g) == null || ht7Var.h3 == null) {
            return;
        }
        int K0 = ht7Var.g3.K0();
        int M0 = it7Var.g.g3.M0();
        if (K0 >= 0) {
            int size = it7Var.g.h3.E.size();
            while (true) {
                su7Var = this.o0;
                byte b = 1;
                if (K0 > M0 || K0 >= size) {
                    break;
                }
                gic G = it7Var.g.h3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof ab7) {
                        TLRPC.Message message = ((ab7) obj).k;
                        int i2 = su7Var.a;
                        if (su7.d(message) && su7.f(i2) && !su7Var.l) {
                            qu7.b(i2).c(new nu7(su7Var, message, b));
                        }
                    }
                }
                K0++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                gic G2 = it7Var.g.h3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof ab7) {
                        TLRPC.Message message2 = ((ab7) obj2).k;
                        int i5 = su7Var.a;
                        if (su7.d(message2) && su7.f(i5) && !su7Var.l) {
                            String g = su7.g(message2);
                            if (!su7Var.c.containsKey(g) && !su7Var.d.containsKey(g)) {
                                qu7.b(i5).c(new nu7(su7Var, message2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final boolean Y0() {
        if (this.V.b()) {
            return true;
        }
        Iterator it = this.W.values().iterator();
        while (it.hasNext()) {
            if (((jt7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            if (((jt7) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }

    public final void Z1(it7 it7Var) {
        ht7 ht7Var = it7Var.g;
        if (ht7Var != null) {
            ht7Var.h3.O(true);
        }
        if (it7Var.g == null || !su7.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            it7[] it7VarArr = this.b;
            if (i >= it7VarArr.length) {
                i = -1;
                break;
            } else if (it7VarArr[i] == it7Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            it7Var.g.post(new ks7(this, i, b));
        }
    }

    public final boolean a1(int i, ab7 ab7Var) {
        jt7 jt7Var = (jt7) this.W.get(D1(i, ab7Var));
        return (jt7Var != null ? jt7Var.b : this.V.b) > 0.5f;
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
    public final void a2(boolean z) {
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
                String M0 = hi6.M0((i2 != 2 || i2 == 3) ? 2131747911 : 2131747935, null);
                this.J.i(M0, z, true);
                this.J.c(size, z);
                this.I.setContentDescription(M0 + ", " + size);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I.getLayoutParams();
                layoutParams.bottomMargin = bm.M(72.0f) + this.H;
                this.I.setLayoutParams(layoutParams);
            }
            this.K = Boolean.valueOf(z2);
            this.I.animate().cancel();
            if (z && z3) {
                j09 j09Var = this.I;
                if (z2) {
                    if (j09Var.getVisibility() != 0) {
                        this.I.setAlpha(0.0f);
                        this.I.setScaleX(0.7f);
                        this.I.setScaleY(0.7f);
                        this.I.setTranslationY(bm.M(10.0f));
                    }
                    this.I.setVisibility(0);
                    this.I.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(f73.h).withEndAction(null).start();
                } else {
                    j09Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(bm.M(10.0f)).setDuration(320L).setInterpolator(f73.h).withEndAction(new ls7(this, (byte) 18)).start();
                }
            } else {
                this.I.setAlpha(z2 ? 1.0f : 0.0f);
                this.I.setScaleX(z2 ? 1.0f : 0.7f);
                this.I.setScaleY(z2 ? 1.0f : 0.7f);
                this.I.setTranslationY(z2 ? 0.0f : bm.M(10.0f));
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
            String M02 = hi6.M0((i22 != 2 || i22 == 3) ? 2131747911 : 2131747935, null);
            this.J.i(M02, z, true);
            this.J.c(size2, z);
            this.I.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams2.bottomMargin = bm.M(72.0f) + this.H;
            this.I.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            it7[] it7VarArr = this.b;
            if (i4 >= it7VarArr.length) {
                return;
            }
            it7 it7Var = it7VarArr[i4];
            if (it7Var.g != null && it7Var.g.getPaddingBottom() != (O0 = O0(i4))) {
                ht7 ht7Var = it7Var.g;
                ht7Var.setPadding(0, ht7Var.getPaddingTop(), 0, O0);
                ViewGroup viewGroup = it7Var.p;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i4++;
        }
    }

    public final boolean b1(boolean z) {
        ht7 ht7Var;
        it7 it7Var;
        if (hi6.a0 != z) {
            return false;
        }
        boolean z2 = this.O;
        it7[] it7VarArr = this.b;
        if (z2) {
            it7Var = it7VarArr[2];
        } else {
            rs1 rs1Var = this.x;
            if (rs1Var == null) {
                ht7Var = null;
                return ct8.B(ht7Var) && ht7Var.p3;
            }
            it7Var = it7VarArr[rs1Var.getCurrentPosition()];
        }
        ht7Var = it7Var.g;
        if (ct8.B(ht7Var)) {
            return false;
        }
    }

    public final void b2(boolean z) {
        iva ivaVar = this.M;
        if (ivaVar != null) {
            ivaVar.setContentDescription(hi6.M0(this.U ? 2131747953 : 2131747950, null));
            gb9 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.t0 == null) {
                db9 db9Var = new db9(R.raw.media_shrink, bm.M(24.0f), bm.M(24.0f));
                db9Var.N(iconView);
                db9Var.F(true);
                db9Var.h = true;
                db9Var.G(0);
                this.t0 = db9Var;
                db9 db9Var2 = new db9(R.raw.media_enlarge, bm.M(24.0f), bm.M(24.0f));
                db9Var2.N(iconView);
                db9Var2.F(true);
                db9Var2.h = true;
                db9Var2.G(0);
                this.u0 = db9Var2;
            }
            db9 db9Var3 = this.U ? this.u0 : this.t0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                db9Var3.stop();
                db9Var3.J(db9Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(db9Var3);
            } else {
                this.t0.I(0);
                this.u0.I(0);
                iconView.setImageDrawable(db9Var3);
                db9Var3.start();
            }
        }
    }

    public final /* synthetic */ void c1(ht7 ht7Var) {
        this.n0 = null;
        if (this.b[1].g != ht7Var) {
            return;
        }
        ht7Var.h3.O(false);
        ht7Var.A0(0);
        ht7Var.setTranslationY(bm.M(12.0f));
        ht7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(f73.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c2(int i, boolean z) {
        String str;
        boolean z2;
        Boolean bool;
        int I0;
        int I02;
        if (i != 0 && i != 1) {
            return;
        }
        it7 it7Var = this.b[i];
        kt7 kt7Var = it7Var.k;
        HashSet hashSet = it7Var.f;
        if (kt7Var == null) {
            return;
        }
        if (!this.N) {
            if (i == 0) {
                if (!hashSet.isEmpty() && it7Var.g != null && (I02 = I0(0)) > 0) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < I02; i3++) {
                        gic G = it7Var.g.h3.G(i3);
                        if (G != null) {
                            Object obj = G.H;
                            if ((obj instanceof ab7) && hashSet.contains(H1(((ab7) obj).k))) {
                                i2++;
                            }
                        }
                    }
                    if (i2 > 0) {
                        str = hi6.M0(2131747942, null);
                    }
                }
            } else if (it7Var.E) {
                str = hi6.M0(2131747942, null);
            } else if (it7Var.g != null && (I0 = I0(1)) > 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < I0; i5++) {
                    gic G2 = it7Var.g.h3.G(i5);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof ab7) {
                            TLRPC.Message message = ((ab7) obj2).k;
                            if (it7Var.H != null) {
                                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                                feedPosition.date = message.date;
                                feedPosition.id = message.id;
                                if (!Z0(feedPosition, it7Var.H)) {
                                }
                                i4++;
                            } else {
                                if (!hashSet.contains(H1(message))) {
                                }
                                i4++;
                            }
                        }
                    }
                }
                if (i4 > 0) {
                    str = hi6.a0(null, null, 2131747941, Integer.valueOf(i4));
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = it7Var.n;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    it7Var.n.setText(str);
                    kt7 kt7Var2 = it7Var.k;
                    if (kt7Var2.isInLayout()) {
                        kt7Var2.post(new ca7(kt7Var2, (byte) 13));
                    }
                }
                it7Var.k.setContentDescription(str);
            }
            bool = it7Var.o;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            it7Var.o = Boolean.valueOf(z2);
            it7Var.k.animate().cancel();
            kt7 kt7Var3 = it7Var.k;
            if (z) {
                kt7Var3.setAlpha(z2 ? 1.0f : 0.0f);
                it7Var.k.setScaleX(z2 ? 1.0f : 0.7f);
                it7Var.k.setScaleY(z2 ? 1.0f : 0.7f);
                it7Var.k.setTranslationY(z2 ? 0.0f : -bm.M(10.0f));
                it7Var.k.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                kt7Var3.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-bm.M(10.0f)).setDuration(320L).setInterpolator(f73.h).withEndAction(new ca7(it7Var, (byte) 15)).start();
                return;
            }
            if (kt7Var3.getVisibility() != 0) {
                it7Var.k.setAlpha(0.0f);
                it7Var.k.setScaleX(0.7f);
                it7Var.k.setScaleY(0.7f);
                it7Var.k.setTranslationY(-bm.M(10.0f));
            }
            it7Var.k.setVisibility(0);
            it7Var.k.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(f73.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = it7Var.o;
        if (bool == null) {
        }
        it7Var.o = Boolean.valueOf(z2);
        it7Var.k.animate().cancel();
        kt7 kt7Var32 = it7Var.k;
        if (z) {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new ny5(this, (byte) 11));
        hva D = this.simpleActionBar.D();
        this.T = D;
        byte b2 = 1;
        this.M = D.a(1, this.U ? R.drawable.news_compact : R.drawable.news_expanded);
        b2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(hi6.M0(2131747934, null));
        byte b3 = 5;
        s86 s86Var = new s86(b3, context, this);
        is7 is7Var = new is7(this);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(s86Var, is7Var);
        int i = cyb.X5;
        ezb.h(i, getResourceProvider(), s86Var);
        this.fragmentView = s86Var;
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        rs1 rs1Var = new rs1((byte) 4, context, this);
        this.x = rs1Var;
        rs1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new ko0((byte) 3, context, this));
        s86Var.addView(this.x, h3f.e(-1, -1, rv7.D1));
        it7[] it7VarArr = this.b;
        it7VarArr[2].g = C0(context, 2);
        it7VarArr[2].g.setAlpha(0.0f);
        it7VarArr[2].g.setVisibility(8);
        s86Var.addView(it7VarArr[2].g, h3f.c(-1.0f, -1));
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        rs1 rs1Var2 = this.x;
        bva bvaVar = this.simpleActionBar;
        yxb yxbVar = this.resourceProvider;
        baseSimpleGlass.n = s86Var;
        baseSimpleGlass.o = rs1Var2;
        baseSimpleGlass.a.c(rs1Var2);
        baseSimpleGlass.l(s86Var, bvaVar, yxbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(U0(false));
        getBaseSimpleGlass().p = new nh0(this, s86Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        ct7 ct7Var = new ct7(this, context);
        this.L = ct7Var;
        ct7Var.setImportantForAccessibility(2);
        s86Var.addView(this.L, s86Var.indexOfChild(this.simpleActionBar), h3f.e(-1, 0, 48));
        bm3 bm3Var = new bm3(context, this.resourceProvider, b2);
        bm3Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        bm3Var.setPivotX(0.0f);
        bm3Var.setPivotY(0.0f);
        String M0 = hi6.M0(2131745476, null);
        n7 n7Var = bm3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(hi6.M0(2131745476, null));
        rm0 c = getBaseSimpleGlass().c.c(bm3Var, null, false);
        c.q(U0(false));
        bm3Var.setupBlurredBackground(c);
        bm3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new cu0(this, (byte) 15));
        bm3Var.setCloseButtonOnClickListener(new ls7(this, b));
        bm3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new pm6(this, b3));
        this.E = bm3Var;
        s86Var.addView(bm3Var, s86Var.indexOfChild(this.L), h3f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        at7 at7Var = new at7(context, this.resourceProvider);
        rm0 c2 = getBaseSimpleGlass().c.c(at7Var, null, false);
        c2.q(U0(true));
        c2.s(bm.M(18.0f));
        c2.r(bm.M(6.666f));
        at7Var.setBlurredBackground(c2);
        at7Var.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
        at7Var.setDelegate(new v64(this));
        at7Var.a(0, 0, hi6.M0(2131747949, null));
        at7Var.a(1, 1, hi6.M0(2131754355, null));
        at7Var.G.setItemAnimator(null);
        at7Var.J.f();
        at7Var.j(1.0f, 0);
        this.y = at7Var;
        this.simpleActionBar.addView(at7Var, h3f.e(-2, -2, 1));
        tm0 tm0Var = this.E0;
        if (tm0Var == null) {
            i55 i55Var = new i55();
            this.a = i55Var;
            i55Var.a(getThemedColor(i));
            tm0 tm0Var2 = new tm0(i55Var, i55Var, i55Var);
            this.E0 = tm0Var2;
            tm0Var = tm0Var2;
        }
        j09 j09Var = new j09(context);
        this.I = j09Var;
        rm0 c3 = tm0Var.c(j09Var, new km0(i, this.resourceProvider), false);
        c3.r(bm.M(8.0f));
        c3.s(bm.M(22.0f));
        this.I.setBackground(c3);
        r9f.b(this.I, 0.02f, 1.2f);
        o61 o61Var = new o61(this.resourceProvider, context, true);
        this.J = o61Var;
        o61Var.setUseWrapContent(true);
        this.J.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(hi6.M0(2131747935, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, h3f.e(-2, -1, 17));
        this.I.setOnClickListener(new js7(this, b));
        s86Var.addView(this.I, h3f.e(-2, 60, 81));
        this.K = null;
        a2(false);
        s1();
        setBulletinDelegate(new dz(this, (byte) 14));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.f0;
        if (currentPosition != i2) {
            this.g0 = true;
            this.x.setPosition(i2);
            this.g0 = false;
        }
        return s86Var;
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
    public final void d1(int i, it7 it7Var, Context context, ArrayList arrayList) {
        boolean z;
        sd4 sd4Var;
        sd4 sd4Var2;
        sd4 sd4Var3;
        sd4 sd4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        sd4 sd4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return;
        }
        ot7 h0 = h0(i);
        boolean z4 = h0 != null;
        HashMap hashMap = new HashMap();
        if (h0 != null) {
            ArrayList arrayList2 = h0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                nt7 nt7Var = (nt7) obj;
                if (!nt7Var.j && (str = nt7Var.i) != null) {
                    hashMap.put(str, nt7Var);
                }
            }
        }
        nc4 nc4Var = new nc4();
        nc4Var.a = z4;
        nc4Var.c = vqd.c[0];
        nc4Var.d = false;
        nc4Var.b = (byte) 4;
        boolean z5 = T0(it7Var) && !X0(i);
        if (i == 1 && z5) {
            int U1 = U1();
            if (U1 == 0) {
                z = z4;
                sd4Var = null;
            } else {
                if (U1 == 1) {
                    sd4Var = new sd4("news_sources", "archive");
                    int max = Math.max(1, eu7.b(this.currentAccount));
                    sd4Var.c = hi6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    od4 od4Var = new od4(new ls7(this, (byte) 15), hi6.M0(2131747909, null), true);
                    ArrayList arrayList3 = sd4Var.l;
                    arrayList3.add(od4Var);
                    arrayList3.add(new od4(new ls7(this, (byte) 16), hi6.M0(2131747910, null), false));
                    z = z4;
                } else {
                    sd4Var = new sd4("news_sources", "folders");
                    sd4Var.c = hi6.M0(2131747912, null);
                    ArrayList d = eu7.d(this.currentAccount);
                    boolean z6 = this.m0;
                    HashSet hashSet3 = this.j0;
                    if (!z6) {
                        this.m0 = true;
                        hashSet3.clear();
                        if (lj7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(eu7.e(this.currentAccount).b));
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
                        qi7 qi7Var = (qi7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        sd4Var.i.add(new qd4(qi7Var.b, String.valueOf(qi7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(qi7Var.a))) {
                            sd4Var.j.add(String.valueOf(qi7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    sd4Var.k = new ms7(this, (byte) 5);
                }
                if (this.i0 != 0) {
                    sd4Var.m = new ls7(this, (byte) 17);
                }
            }
        } else {
            z = z4;
            sd4Var = null;
        }
        if (sd4Var != null) {
            arrayList.add(rd4.i(sd4Var));
        }
        if (!z5 || i == 2 || (lj7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.w0)) {
            sd4Var2 = null;
        } else {
            boolean z8 = this.w0 ? this.x0 : this.V.b > 0.5f;
            sd4Var2 = new sd4("news_pinch", "hint");
            sd4Var2.c = hi6.M0(z8 ? 2131747938 : 2131747937, null);
            sd4Var2.g = "pinch";
            sd4Var2.f = Boolean.valueOf(!z8);
            sd4Var2.e = new ys7(this, z8);
            sd4Var2.h = new ls7(this, (byte) 8);
            if (this.w0) {
                sd4Var2.m = new ls7(this, (byte) 10);
            }
        }
        if (sd4Var2 != null && this.y0 < 0) {
            this.y0 = this.U ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(eu7.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!lj7.s1(this.currentAccount).a4.getBoolean("news_tr_answered", false) || this.q0) && (this.q0 || getUserConfig().p()))) {
            sd4Var4 = new sd4("news_translate", !this.p0 ? "ask" : "languages");
            if (this.p0) {
                sd4Var3 = sd4Var2;
                sd4Var4.c = hi6.M0(2131747903, null);
                i0(sd4Var4, this.currentAccount, this.r0);
                sd4Var4.k = new ms7(this, (byte) 3);
            } else {
                String l = su7.l(this.currentAccount);
                String A0 = xdc.A0(xdc.F0(l, null, null, true));
                if (A0 != null) {
                    l = A0;
                }
                sd4Var4.c = hi6.a0(null, null, 2131747905, l);
                sd4Var3 = sd4Var2;
                od4 od4Var2 = new od4(new ls7(this, (byte) 11), hi6.M0(2131747902, null), true);
                ArrayList arrayList5 = sd4Var4.l;
                arrayList5.add(od4Var2);
                arrayList5.add(new od4(new ls7(this, (byte) 12), hi6.M0(2131747906, null), false));
            }
            if (this.q0) {
                sd4Var4.m = new ls7(this, (byte) 13);
            }
        } else {
            sd4Var3 = sd4Var2;
            sd4Var4 = null;
        }
        ArrayList arrayList6 = it7Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof ab7) {
                ab7 ab7Var = (ab7) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-ab7.B0(ab7Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (sd4Var3 != null && i7 == this.y0) {
                    arrayList.add(rd4.i(sd4Var3));
                    sd4Var3 = null;
                }
                if (sd4Var4 != null && i7 == 3) {
                    arrayList.add(rd4.i(sd4Var4));
                    sd4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.n0;
                    TLRPC.Message message = ab7Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(ab7.B0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(ab7.B0(ab7Var.k));
                            hashSet2 = hashSet5;
                            z3 = z5;
                            sd4Var5 = sd4Var4;
                            Boolean valueOf2 = Boolean.valueOf(eu7.h(this.currentAccount, ab7.B0(ab7Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            z3 = z5;
                            sd4Var5 = sd4Var4;
                        }
                    } else if (hashSet6.contains(Long.valueOf(ab7.B0(message)))) {
                        hashSet2 = hashSet5;
                        z3 = z5;
                        sd4Var5 = sd4Var4;
                    }
                    sd4Var4 = sd4Var5;
                }
                hashSet2 = hashSet5;
                z3 = z5;
                sd4Var5 = sd4Var4;
                ArrayList arrayList8 = (ArrayList) it7Var.c.get(ab7Var);
                int i9 = xc4.b;
                gic M = gic.M(xc4.class);
                M.H = ab7Var;
                M.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                M.d = ab7Var.f1();
                M.C = ab7.B0(ab7Var.k);
                arrayList.add(M);
                i7++;
                nt7 nt7Var2 = (!z || hashMap.isEmpty()) ? null : (nt7) hashMap.get(H1(ab7Var.k));
                if (nt7Var2 != null) {
                    int i10 = kc4.b;
                    gic M2 = gic.M(kc4.class);
                    M2.H = nt7Var2;
                    M2.I = nc4Var;
                    M2.d = (int) (-(nt7Var2.a + 1000));
                    arrayList.add(M2);
                }
                sd4Var4 = sd4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = eu7.j(arrayList9);
                    ms7 ms7Var = new ms7(this, (byte) 2);
                    int i11 = pc4.b;
                    gic M3 = gic.M(pc4.class);
                    M3.H = new qc4(j, this.d, ms7Var);
                    arrayList.add(M3);
                } else if (this.r) {
                    arrayList.add(gic.e(-2, hi6.M0(2131745691, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (X0(i)) {
            if (it7Var.q == null) {
                qo4 qo4Var = new qo4(context, this.resourceProvider);
                it7Var.q = qo4Var;
                qo4Var.setViewType(39);
                z2 = false;
                it7Var.q.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(gic.r(it7Var.q, z2));
        } else if ((i == 2 || (!it7Var.x && it7Var.B)) && (it7Var.s || !it7Var.t)) {
            arrayList.add(gic.q(-10, 39));
        } else if (it7Var.v) {
            ViewGroup viewGroup = it7Var.p;
            if (viewGroup == null) {
                viewGroup = i == 2 ? B0(context) : A0(context, it7Var.r);
                it7Var.p = viewGroup;
            }
            arrayList.add(gic.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !it7Var.s && it7Var.t) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((gic) obj4).H instanceof ab7) {
                    }
                }
                ViewGroup viewGroup2 = it7Var.p;
                if (viewGroup2 == null) {
                    viewGroup2 = A0(context, it7Var.r);
                    it7Var.p = viewGroup2;
                }
                gic gicVar = new gic(-1);
                gicVar.c = viewGroup2;
                gicVar.A = -2;
                arrayList.add(gicVar);
            }
            if (!it7Var.s && it7Var.t) {
                if (!arrayList.isEmpty()) {
                    i2 = it7Var.u ? 2 : 2;
                }
                if (it7Var.p == null) {
                    it7Var.p = i == i2 ? B0(context) : A0(context, it7Var.r);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(gic.r(it7Var.p, true));
                } else {
                    ((gic) o40.h(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = it7Var.p;
                    gic gicVar2 = new gic(-1);
                    gicVar2.c = viewGroup3;
                    gicVar2.A = -2;
                    arrayList.add(gicVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((gic) o40.h(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((gic) obj5).H;
                if (obj6 instanceof ab7) {
                    hashSet7.add(su7.g(((ab7) obj6).k));
                }
            }
            su7 su7Var = this.o0;
            HashSet hashSet8 = su7Var.e;
            ArrayList arrayList10 = su7Var.g;
            int i14 = su7Var.a;
            String l2 = su7.l(i14);
            ArrayList arrayList11 = su7Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(su7.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(su7.a(message2, l2));
                    int i15 = su7Var.k;
                    String str2 = message2.message;
                    su7Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                su7Var.k = 0;
                ca7 ca7Var = su7Var.j;
                if (ca7Var != null) {
                    bm.r(ca7Var);
                    su7Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                ou7 ou7Var = (ou7) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = ou7Var.a;
                    hashSet = ou7Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = ou7Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(su7.g((TLRPC.Message) ou7Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    ou7Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(ou7Var.d, true);
                }
            }
        }
    }

    public final void d2(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].j) != null) {
            frameLayout.setTranslationY(P0(i) - bm.M(4.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0138  */
    @Override // nv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        ht7 ht7Var;
        ht7 ht7Var2;
        TL_feed.FeedPosition feedPosition;
        if (i == rv7.Q) {
            t1(1, true);
            return;
        }
        int i7 = rv7.R;
        it7[] it7VarArr = this.b;
        if (i == i7) {
            Z1(it7VarArr[0]);
            Z1(it7VarArr[1]);
            q0();
            boolean z = eu7.e(this.currentAccount).c;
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
        if (i == rv7.S) {
            TL_update.TL_updateReadFeed tL_updateReadFeed = (TL_update.TL_updateReadFeed) objArr[0];
            if (tL_updateReadFeed.filter_id != 0 || (feedPosition = tL_updateReadFeed.max_position) == null) {
                return;
            }
            it7 it7Var = it7VarArr[1];
            if (Z0(feedPosition, it7Var.H)) {
                it7Var.H = tL_updateReadFeed.max_position;
                zl7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new fj7(messagesStorage, it7Var.G, it7Var.H, (byte) 5));
                c2(1, true);
                return;
            }
            return;
        }
        if (i == rv7.r) {
            if (lj7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = eu7.b(this.currentAccount);
            if (b != this.v0) {
                this.v0 = b;
                Z1(it7VarArr[1]);
            }
            r1();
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
        if (!bf2.V(M0) || bf2.r0(M0)) {
            return;
        }
        it7 it7Var2 = it7VarArr[1];
        boolean z2 = it7Var2.t;
        ArrayList arrayList = it7Var2.a;
        if (!z2) {
            return;
        }
        if (it7Var2.s && it7Var2.x) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (ht7Var2 = it7Var2.g) == null || ht7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = it7Var2.g.g3.K0();
            View m = i3 >= 0 ? it7Var2.g.g3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - it7Var2.g.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((ab7) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && k0(it7Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && it7Var2.H == null) {
                            it7Var2.f.add(H1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (ht7Var = it7Var2.g) == null) {
                        Z1(it7Var2);
                    } else {
                        ht7Var.h3.O(false);
                        if (i3 >= 0) {
                            it7Var2.g.g3.g1(i3 + size3, i4);
                        }
                        f2();
                        c2(1, true);
                    }
                    Y1(it7Var2);
                    K1(1);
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

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d0, code lost:
    
        if (r2 >= r5.getPaddingTop()) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e1(int i, it7 it7Var, gic gicVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof oc4) {
            oc4 oc4Var = (oc4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = oc4Var.Q;
            lc4 lc4Var = oc4Var.S;
            float f4 = lc4Var.i;
            lc4 lc4Var2 = oc4Var.T;
            float U1 = bm.U1(f4, lc4Var2.i, f3);
            float U12 = bm.U1(lc4Var.j, lc4Var2.j, f3);
            RectF rectF = oc4Var.y;
            rectF.set(U1 - bm.M(8.0f), U12 - bm.M(16.0f), U1 + oc4Var.b0 + bm.M(8.0f), U12 + bm.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && oc4Var.K.b != 4) {
                oc4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!oc4Var.a() || oc4Var.K.b != 3 || !oc4Var.h0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = lc4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        oc4.l(f3, rectF, lc4Var.e[i3], rectFArr[i3]);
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
                S1(oc4Var);
                return;
            }
            if (i2 == 1) {
                gk5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            nt7 ad = oc4Var.getAd();
            if (ad != null) {
                A1(ad);
                return;
            }
            return;
        }
        Object obj = gicVar.H;
        int i4 = -1;
        if (!(obj instanceof ab7)) {
            int i5 = gicVar.d;
            if (i5 == -1) {
                t1(i, it7Var.y);
                return;
            } else {
                if (i5 == -2) {
                    s1();
                    return;
                }
                return;
            }
        }
        ab7 ab7Var = (ab7) obj;
        ed4 ed4Var = view instanceof ed4 ? (ed4) view : null;
        if (ed4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            vc4 vc4Var = ed4Var.K;
            if (ed4Var.d0 >= 1.0f && vc4Var.getVisibility() == 0 && floatValue4 >= vc4Var.getTop() && floatValue4 <= vc4Var.getBottom()) {
                float scrollX = (floatValue3 + vc4Var.getScrollX()) - ed4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = ed4Var.G0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + ed4Var.H0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(ed4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = de4.f((ab7) arrayList.get(i4));
            ab7 message = ed4Var.getMessage();
            ge4 G0 = f5 != null ? G0(i, message, "open_media", f5) : null;
            ab7 ab7Var2 = (ab7) arrayList.get(0);
            PhotoViewer.r0().T1(null, this, null);
            if (!PhotoViewer.r0().n1(arrayList, i4, ab7.B0(ab7Var2.k), 0L, 0L, new zs7(this, i, message)) || G0 == null) {
                return;
            }
            s0(G0, true, null);
            return;
        }
        if (ed4Var != null && ed4Var.d0 > 0.5f && ed4Var.U && ed4Var.C0 > ed4Var.D0 && ed4Var.e0 < 1.0f) {
            if (ed4Var.getParent() instanceof View) {
                View view2 = (View) ed4Var.getParent();
                float showMoreBottom = ed4Var.getShowMoreBottom() + ed4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String D1 = D1(i, ab7Var);
            HashMap hashMap = this.X;
            jt7 jt7Var = (jt7) hashMap.get(D1);
            if (jt7Var == null || jt7Var.b < 1.0f) {
                I1(G0(i, ab7Var, "expand", null));
            }
            if (jt7Var == null) {
                jt7Var = new jt7(this, 0.0f, 0.0f);
                hashMap.put(D1, jt7Var);
            }
            jt7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = ab7.B0(ab7Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", ab7Var.f1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            w0(i, ab7Var);
            gw1 gw1Var = new gw1(bundle);
            gw1Var.Db = ab7Var;
            this.b0.b();
            F1(gw1Var, i, ab7Var);
            presentFragment(gw1Var);
        }
    }

    public final void e2(int i) {
        it7 it7Var;
        String str;
        it7 it7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        ht7 ht7Var = it7Var2.g;
        int i2 = 0;
        while (ht7Var != null && i2 < ht7Var.getChildCount()) {
            View childAt = ht7Var.getChildAt(i2);
            if (childAt instanceof ed4) {
                ed4 ed4Var = (ed4) childAt;
                if (ed4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    ab7 message = ed4Var.getMessage();
                    float y = childAt.getY() + ht7Var.getTranslationY();
                    ee4 ee4Var = (ee4) it7Var2.d.get(H1(message.k));
                    long B0 = ab7.B0(message.k);
                    Integer num = (Integer) it7Var2.e.get(H1(message.k));
                    int intValue = num != null ? num.intValue() : message.f1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = ht7Var.getPaddingTop();
                    it7Var = it7Var2;
                    float height2 = ht7Var.getHeight() - Math.max(ht7Var.getPaddingBottom(), this.P);
                    if (ee4Var == null) {
                        ee4Var = F0;
                    }
                    ab7 message2 = ed4Var.getMessage();
                    if (a1(i, message2)) {
                        jt7 jt7Var = (jt7) this.X.get(D1(i, message2));
                        str = (!ed4Var.U || ed4Var.C0 <= ed4Var.D0 || (jt7Var != null && jt7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    fe4 a = kwe.a(B0, intValue, j, y, height, paddingTop, height2, new ee4(ee4Var.a, ee4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    it7Var2 = it7Var;
                }
            }
            it7Var = it7Var2;
            i2++;
            it7Var2 = it7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0319  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean f1(final int i, gic gicVar, View view) {
        final ab7 ab7Var;
        s06 s06Var;
        final int i2;
        boolean z;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final mt7 mt7Var = this;
        final byte b = 1;
        final byte b2 = 0;
        if (view instanceof oc4) {
            mt7Var.S1((oc4) view);
        } else {
            Object obj = gicVar.H;
            if (!(obj instanceof ab7) || !(view instanceof ed4)) {
                return Boolean.FALSE;
            }
            ed4 ed4Var = (ed4) view;
            final ab7 ab7Var2 = (ab7) obj;
            ArrayList arrayList = (ArrayList) gicVar.I;
            jt7 jt7Var = (jt7) mt7Var.W.get(D1(i, ab7Var2));
            if (jt7Var == null) {
                jt7Var = mt7Var.V;
            }
            if (!jt7Var.b() && mt7Var.fragmentView != null) {
                boolean z2 = i != 1;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(ab7Var2));
                }
                final ArrayList arrayList2 = arrayList;
                if (mt7Var.a1(i, ab7Var2)) {
                    final s06 K = s06.K(mt7Var, ed4Var);
                    if (z2) {
                        final byte b3 = 0;
                        Runnable runnable = new Runnable(mt7Var) { // from class: rs7
                            public final /* synthetic */ mt7 b;

                            {
                                this.b = mt7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                ab7 ab7Var3 = ab7Var2;
                                int i4 = i;
                                s06 s06Var2 = K;
                                mt7 mt7Var2 = this.b;
                                mt7Var2.getClass();
                                switch (b4) {
                                    case 0:
                                        s06Var2.v();
                                        mt7Var2.O1(i4, ab7Var3, true);
                                        break;
                                    default:
                                        s06Var2.B = true;
                                        s06Var2.v();
                                        mt7Var2.O1(i4, ab7Var3, false);
                                        break;
                                }
                            }
                        };
                        final byte b4 = 1;
                        mt7Var = this;
                        Runnable runnable2 = new Runnable(mt7Var) { // from class: rs7
                            public final /* synthetic */ mt7 b;

                            {
                                this.b = mt7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                ab7 ab7Var3 = ab7Var2;
                                int i4 = i;
                                s06 s06Var2 = K;
                                mt7 mt7Var2 = this.b;
                                mt7Var2.getClass();
                                switch (b42) {
                                    case 0:
                                        s06Var2.v();
                                        mt7Var2.O1(i4, ab7Var3, true);
                                        break;
                                    default:
                                        s06Var2.B = true;
                                        s06Var2.v();
                                        mt7Var2.O1(i4, ab7Var3, false);
                                        break;
                                }
                            }
                        };
                        s06Var = K;
                        i2 = i;
                        ab7Var = ab7Var2;
                        s06Var.q(mt7Var.H0(22, runnable, runnable2));
                        s06Var.k();
                    } else {
                        ab7Var = ab7Var2;
                        s06Var = K;
                        i2 = i;
                    }
                    final String F02 = mt7Var.F0(i2, ab7Var);
                    if (F02 != null) {
                        boolean[] zArr = new boolean[1];
                        s06Var.b(R.drawable.msg_block2, hi6.a0(null, null, zArr[0] ? 2131751316 : 2131751315, xdc.F0(F02, zArr, null, true)), new Runnable(mt7Var) { // from class: ss7
                            public final /* synthetic */ mt7 b;

                            {
                                this.b = mt7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b2;
                                String str2 = F02;
                                mt7 mt7Var2 = this.b;
                                switch (b5) {
                                    case 0:
                                        mt7Var2.E0(str2);
                                        break;
                                    default:
                                        mt7Var2.E0(str2);
                                        break;
                                }
                            }
                        }, false);
                        s06Var.H();
                    }
                    final byte b5 = 0;
                    s06Var.b(R.drawable.msg_share, hi6.M0(2131745093, null), new Runnable(mt7Var) { // from class: ts7
                        public final /* synthetic */ mt7 b;

                        {
                            this.b = mt7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b5) {
                                case 0:
                                    this.b.M0(i2, ab7Var, arrayList2);
                                    break;
                                default:
                                    this.b.M0(i2, ab7Var, arrayList2);
                                    break;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    mt7Var.fragmentView.getLocationInWindow(iArr);
                    int N0 = mt7Var.N0() + iArr[1];
                    int M = bm.M(72.0f) + ((mt7Var.fragmentView.getRootView().getHeight() - iArr[1]) - mt7Var.fragmentView.getHeight()) + mt7Var.H;
                    float M2 = (r2 - bm.M(16.0f)) / ed4Var.getWidth();
                    float M3 = bm.M(22.0f) / M2;
                    s06Var.Z(new ft7(M3, M2, mt7Var.getThemedColor(cyb.X5)));
                    s06Var.C = bm.M(22.0f);
                    z = true;
                    s06Var.y = true;
                    s06Var.z = true;
                    s06Var.D = 0.5f;
                    s06Var.l = (int) M3;
                    s06Var.k = 0;
                    s06Var.u = true;
                    s06Var.v = true;
                    s06Var.S = true;
                    s06Var.b0 = M2;
                    s06Var.c0 = true;
                    s06Var.a0 = true;
                    s06Var.W = N0;
                    s06Var.X = M;
                    s06Var.o0 = true;
                    s06Var.g0 = true;
                    s06Var.c0();
                } else if (mt7Var.getParentActivity() != null) {
                    Point point = bm.q;
                    if (point.x <= point.y) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", -ab7.B0(ab7Var2.k));
                        bundle2.putInt("message_id", ab7Var2.f1());
                        if (mt7Var.getMessagesController().C(bundle2, mt7Var, null, null)) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, mt7Var.resourceProvider, mt7Var.getParentActivity());
                            if (z2) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(mt7Var.H0(12, new Runnable(mt7Var) { // from class: xs7
                                    public final /* synthetic */ mt7 b;

                                    {
                                        this.b = mt7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b2;
                                        ab7 ab7Var3 = ab7Var2;
                                        int i4 = i;
                                        mt7 mt7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                mt7Var2.finishPreviewFragment();
                                                mt7Var2.O1(i4, ab7Var3, true);
                                                break;
                                            default:
                                                mt7Var2.finishPreviewFragment();
                                                mt7Var2.O1(i4, ab7Var3, false);
                                                break;
                                        }
                                    }
                                }, new Runnable(mt7Var) { // from class: xs7
                                    public final /* synthetic */ mt7 b;

                                    {
                                        this.b = mt7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b;
                                        ab7 ab7Var3 = ab7Var2;
                                        int i4 = i;
                                        mt7 mt7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                mt7Var2.finishPreviewFragment();
                                                mt7Var2.O1(i4, ab7Var3, true);
                                                break;
                                            default:
                                                mt7Var2.finishPreviewFragment();
                                                mt7Var2.O1(i4, ab7Var3, false);
                                                break;
                                        }
                                    }
                                }), h3f.o(-1, 64));
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(mt7Var.getParentActivity(), mt7Var.resourceProvider), h3f.o(-1, 8));
                            }
                            final String F03 = mt7Var.F0(i, ab7Var2);
                            if (F03 != null) {
                                boolean z3 = !z2;
                                boolean[] zArr2 = new boolean[1];
                                String a0 = hi6.a0(null, null, zArr2[0] ? 2131751316 : 2131751315, xdc.F0(F03, zArr2, null, true));
                                Runnable runnable3 = new Runnable(mt7Var) { // from class: ss7
                                    public final /* synthetic */ mt7 b;

                                    {
                                        this.b = mt7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b;
                                        String str2 = F03;
                                        mt7 mt7Var2 = this.b;
                                        switch (b52) {
                                            case 0:
                                                mt7Var2.E0(str2);
                                                break;
                                            default:
                                                mt7Var2.E0(str2);
                                                break;
                                        }
                                    }
                                };
                                i3 = 2131745093;
                                bundle = bundle2;
                                str = null;
                                c8 G1 = G1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z3, false, R.drawable.msg_block2, a0, runnable3);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                G1.setMultiline(false);
                            } else {
                                bundle = bundle2;
                                str = null;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                i3 = 2131745093;
                            }
                            final byte b6 = 1;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            G1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z2 && F03 == null, true, R.drawable.msg_share, hi6.M0(i3, str), new Runnable(this) { // from class: ts7
                                public final /* synthetic */ mt7 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (b6) {
                                        case 0:
                                            this.b.M0(i, ab7Var2, arrayList2);
                                            break;
                                        default:
                                            this.b.M0(i, ab7Var2, arrayList2);
                                            break;
                                    }
                                }
                            });
                            R0();
                            View view2 = this.fragmentView;
                            if (view2 != null && view2.getWidth() != 0) {
                                if (this.C0 == null) {
                                    wb wbVar = new wb((byte) 22, getParentActivity(), this);
                                    this.C0 = wbVar;
                                    wbVar.setForeground(new ColorDrawable(hp2.o(getThemedColor(cyb.X5), 100)));
                                    this.C0.setImportantForAccessibility(2);
                                    this.C0.setOnClickListener(new js7(this, (byte) 1));
                                    ((FrameLayout) this.fragmentView).addView(this.C0, h3f.c(-1.0f, -1));
                                }
                                int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(getThemedColor(cyb.X5));
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.scale(0.11111111f, 0.11111111f);
                                this.C0.setVisibility(8);
                                this.fragmentView.draw(canvas);
                                Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / rv7.J2));
                                this.C0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                                this.C0.setAlpha(0.0f);
                                this.C0.setVisibility(0);
                                this.C0.bringToFront();
                                Q1(false);
                            }
                            w0(i, ab7Var2);
                            gw1 gw1Var = new gw1(bundle);
                            if (presentFragmentAsPreviewWithMenu(gw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                                gw1Var.la = true;
                                z = true;
                            } else {
                                W0();
                                z = true;
                            }
                        }
                    }
                }
                if (view.getParent() instanceof ht7) {
                    ht7 ht7Var = (ht7) view.getParent();
                    ht7Var.D3 = z;
                    ht7Var.E3 = false;
                    ht7Var.H0();
                    if (ht7Var.getParent() != null) {
                        ht7Var.getParent().requestDisallowInterceptTouchEvent(z);
                    }
                }
                return Boolean.TRUE;
            }
        }
        z = true;
        if (view.getParent() instanceof ht7) {
        }
        return Boolean.TRUE;
    }

    public final void f2() {
        rs1 rs1Var;
        if (this.E == null || (rs1Var = this.x) == null) {
            return;
        }
        int currentPosition = rs1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float U1 = bm.U1(N1(currentPosition), N1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = bm.M(48.0f);
        float N0 = (N0() - bm.M(9.0f)) - U1;
        float Q0 = Q0();
        this.E.setTranslationY(bm.U1(N0, Q0, this.F));
        this.x.setTranslationY((Q0 - N0) * this.F);
        float U12 = bm.U1(1.0f - (U1 / M), 1.0f, this.F);
        this.E.setAlpha(U12);
        this.E.setVisibility(U12 > 0.0f ? 0 : 4);
        this.E.setBlurredBackgroundVisibility(this.F);
        this.E.setTranslationZ(this.F > 0.0f ? bm.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.F;
        at7 at7Var = this.y;
        if (at7Var != null) {
            at7Var.setAlpha(f2);
        }
        hva hvaVar = this.T;
        if (hvaVar != null) {
            hvaVar.setAlpha(f2);
            this.T.setVisibility(f2 > 0.0f ? 0 : 4);
            bva bvaVar = this.simpleActionBar;
            if (bvaVar != null) {
                bvaVar.setMenuPillAlpha(f2);
            }
        }
        bva bvaVar2 = this.simpleActionBar;
        View backButton = bvaVar2 != null ? bvaVar2.getBackButton() : null;
        if (backButton != null) {
            backButton.setAlpha(f2);
            backButton.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.invalidate();
        }
        d2(0);
        d2(1);
    }

    public final void g1() {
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
            a2(true);
            TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
            tL_feed_setInterestCategories.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new cs7(this, tL_feed_setInterestCategories, b)), this.classGuid);
            return;
        }
        if (this.i0 == 0) {
            if (this.n0 == null) {
                this.n0 = V1();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = eu7.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((qi7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.j0);
            hashSet3.retainAll(hashSet2);
            eu7.n(this.currentAccount, hashSet2, hashSet3);
            this.i0 = (byte) 2;
            Z1(this.b[1]);
            a2(true);
            eu7.l(this.currentAccount, new ms7(this, b));
        }
    }

    public final ot7 h0(int i) {
        if (i < 0) {
            return null;
        }
        ot7[] ot7VarArr = this.s0;
        if (i >= ot7VarArr.length) {
            return null;
        }
        if (ot7VarArr[i] == null) {
            ot7VarArr[i] = new ot7(this.currentAccount, i == 0);
        }
        return ot7VarArr[i];
    }

    public final void h1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        it7[] it7VarArr = this.b;
        if (!z) {
            this.r = true;
            Z1(it7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        eu7 e = eu7.e(i);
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
        a2(false);
        Z1(it7VarArr[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d6, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i1(TLObject tLObject, it7 it7Var, int i, String str, boolean z) {
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z2;
        ht7 ht7Var;
        bt7 bt7Var;
        ht7 ht7Var2;
        ht7 ht7Var3;
        ArrayList<TL_feed.FeedItem> arrayList;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            eu7.a(this.currentAccount, eu7.p((TL_feed.FeedMessages) tLObject));
        }
        it7Var.s = false;
        ArrayList arrayList2 = it7Var.a;
        if (it7Var.w) {
            it7Var.w = false;
            t1(i, true);
            return;
        }
        if (i == 2 && !str.equals(this.R)) {
            if (TextUtils.isEmpty(this.R) || this.S != null) {
                Z1(it7Var);
                return;
            } else {
                t1(i, true);
                return;
            }
        }
        boolean z3 = z || !it7Var.t;
        it7Var.t = true;
        it7Var.x = false;
        if (z && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
            arrayList2.clear();
            it7Var.b.clear();
            it7Var.c.clear();
            it7Var.d.clear();
            it7Var.e.clear();
            it7Var.p = null;
            it7Var.r = Utilities.b.nextInt(3);
            it7Var.G = null;
            it7Var.u = false;
            it7Var.J.clear();
            ot7 h0 = h0(i);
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
                    r0(it7Var, Collections.singletonList(tL_feedItemMessage.message), new ee4(valueOf, i6, "preview"));
                    if (k0(it7Var, tL_feedItemMessage.message, -1)) {
                        i3++;
                    }
                } else if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                    ArrayList<TLRPC.Message> arrayList4 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                    if (arrayList4 != null) {
                        i6++;
                        r0(it7Var, arrayList4, new ee4(valueOf, i6, "preview"));
                    }
                    TLRPC.Message B1 = B1(arrayList4);
                    if (k0(it7Var, B1, -1)) {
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
                            if (message2 != B1) {
                                k0(it7Var, message2, -1);
                            }
                            arrayList3 = arrayList5;
                            arrayList4 = arrayList6;
                        }
                    }
                } else {
                    arrayList = arrayList3;
                    if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i == 0 && !this.s && !S0(it7Var)) {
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
            if (feedPosition != null && Z0(feedPosition, it7Var.H)) {
                it7Var.H = tL_feedMessages.read_max_position;
            }
            i2 = tL_feedMessages.messages.size();
            ArrayList<TLRPC.Message> arrayList7 = tL_feedMessages.messages;
            int size3 = arrayList7.size();
            int i8 = 0;
            i3 = 0;
            while (i8 < size3) {
                TLRPC.Message message3 = arrayList7.get(i8);
                i8++;
                if (k0(it7Var, message3, -1)) {
                    i3++;
                }
            }
            TL_feed.FeedPosition feedPosition2 = tL_feedMessages.min_position;
            if (feedPosition2 != null) {
                it7Var.G = feedPosition2;
            } else if (!tL_feedMessages.messages.isEmpty()) {
                TLRPC.Message message4 = (TLRPC.Message) o40.h(1, tL_feedMessages.messages);
                TL_feed.FeedPosition feedPosition3 = new TL_feed.FeedPosition();
                it7Var.G = feedPosition3;
                feedPosition3.date = message4.date;
                feedPosition3.peer = message4.peer_id;
                feedPosition3.id = message4.id;
            }
        } else {
            if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                it7Var.v = true;
            }
            i2 = 0;
            i3 = 0;
        }
        if (!it7Var.v) {
            if (i != 2) {
                if (i == 0) {
                }
                it7Var.u = r1;
                if (i != 0 || i == 1) {
                    K1(i);
                }
            }
            boolean z4 = true;
            it7Var.u = z4;
            if (i != 0) {
            }
            K1(i);
        }
        boolean z5 = z3 & ((it7Var.v || it7Var.g == null) ? false : true);
        if (z5) {
            i4 = 0;
            it7Var.g.h3.O(false);
        } else {
            i4 = 0;
            Z1(it7Var);
        }
        if (z && !it7Var.v && (ht7Var3 = it7Var.g) != null) {
            ht7Var3.A0(i4);
        }
        if (z5 && (ht7Var2 = it7Var.g) != null) {
            ht7Var2.getViewTreeObserver().addOnPreDrawListener(new jb(ht7Var2, (byte) 6));
            ht7Var2.invalidate();
        }
        if (!z || (bt7Var = it7Var.i) == null) {
            b = 0;
        } else {
            b = 0;
            bt7Var.setRefreshing(false);
        }
        if (i == 1 && (ht7Var = it7Var.g) != null) {
            ht7Var.post(new us7(this, it7Var, b));
        }
        if (i == 0) {
            if (z && !this.f && !S0(it7Var)) {
                HashSet hashSet = this.d;
                hashSet.clear();
                hashSet.addAll(this.e);
            }
            z2 = true;
            a2(true);
        } else {
            z2 = true;
        }
        if (i == 0 || i == z2) {
            c2(i, z2);
        }
        if (z) {
            u0(i);
        }
        ht7 ht7Var4 = it7Var.g;
        if (ht7Var4 != null) {
            ht7Var4.post(new ks7(this, i, (byte) 3));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // xp6
    public final m55 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(it7 it7Var, ab7 ab7Var, int i) {
        TLRPC.Message message = ab7Var.k;
        byte b = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = ab7.B0(message) + ":" + message.id;
            HashSet hashSet = it7Var.b;
            ArrayList arrayList = it7Var.a;
            if (hashSet.add(str)) {
                if (it7Var == this.b[2]) {
                    ab7Var.O5(this.R, true);
                }
                HashMap hashMap = it7Var.e;
                String H1 = H1(message);
                int i2 = message.id;
                Integer num = (Integer) hashMap.get(H1);
                if (num == null || i2 < num.intValue()) {
                    hashMap.put(H1, Integer.valueOf(i2));
                }
                if (message.grouped_id != 0) {
                    long B0 = ab7.B0(ab7Var.k);
                    long j = ab7Var.k.grouped_id;
                    int i3 = 0;
                    while (true) {
                        IdentityHashMap identityHashMap = it7Var.c;
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i3);
                        if (obj instanceof ab7) {
                            ab7 ab7Var2 = (ab7) obj;
                            TLRPC.Message message2 = ab7Var2.k;
                            if (message2.grouped_id == j && ab7.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(ab7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = io4.t(ab7Var2);
                                }
                                arrayList2.add(ab7Var);
                                Collections.sort(arrayList2, new ns7(b));
                                if (!TextUtils.isEmpty(ab7Var2.k.message) || TextUtils.isEmpty(ab7Var.k.message)) {
                                    ab7Var = ab7Var2;
                                } else {
                                    identityHashMap.remove(ab7Var2);
                                    arrayList.set(i3, ab7Var);
                                }
                                identityHashMap.put(ab7Var, arrayList2);
                                return true;
                            }
                        }
                        i3++;
                    }
                }
                if (i < 0) {
                    arrayList.add(ab7Var);
                    return true;
                }
                arrayList.add(i, ab7Var);
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ void j1(TLObject tLObject, it7 it7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        ht7 ht7Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            eu7.a(this.currentAccount, eu7.p((TL_feed.FeedMessages) tLObject));
        }
        it7Var.C = false;
        HashSet hashSet = it7Var.f;
        ArrayList arrayList2 = it7Var.a;
        if (it7Var.s && it7Var.x) {
            return;
        }
        boolean T0 = T0(it7Var);
        if (T0 && (ht7Var = it7Var.g) != null) {
            if (ht7Var.getChildCount() > 0) {
                i2 = it7Var.g.g3.K0();
                View m = i2 >= 0 ? it7Var.g.g3.m(i2) : null;
                if (m != null) {
                    i3 = m.getTop() - it7Var.g.getPaddingTop();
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
                if (feedPosition != null && Z0(feedPosition, it7Var.H)) {
                    it7Var.H = tL_feedMessages.read_max_position;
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
                        if (it7Var.b.contains(ab7.B0(message2) + ":" + message2.id)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (T0 && !z && tL_feedMessages.messages.size() >= 30) {
                    it7Var.E = true;
                    c2(1, true);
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
                    if (k0(it7Var, message4, i5)) {
                        if (arrayList2.size() > size3) {
                            i5++;
                        }
                        arrayList4.add(H1(message4));
                    }
                }
                if (i5 <= 0) {
                    c2(1, true);
                    return;
                }
                if (T0 && it7Var.H == null) {
                    hashSet.addAll(arrayList4);
                }
                Y1(it7Var);
                K1(1);
                ht7 ht7Var2 = it7Var.g;
                if (ht7Var2 != null) {
                    ht7Var2.h3.O(false);
                    if (T0 && i2 >= 0) {
                        it7Var.g.g3.g1(i2 + i5, i3);
                    }
                    it7Var.g.post(new ls7(this, (byte) 6));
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
                    r0(it7Var, Collections.singletonList(message5), new ee4(valueOf, i8, "preview"));
                    int size5 = arrayList.size();
                    if (k0(it7Var, message5, i7)) {
                        if (arrayList.size() > size5) {
                            i7++;
                        }
                        arrayList6.add(H1(message5));
                    }
                } else {
                    arrayList = arrayList2;
                    if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                        ArrayList<TLRPC.Message> arrayList9 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                        if (arrayList9 != null) {
                            i8++;
                            r0(it7Var, arrayList9, new ee4(valueOf, i8, "preview"));
                        }
                        TLRPC.Message B1 = B1(arrayList9);
                        int size6 = arrayList.size();
                        if (k0(it7Var, B1, i7)) {
                            if (arrayList.size() > size6) {
                                i7++;
                            }
                            if (B1 != null) {
                                arrayList6.add(H1(B1));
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
                                if (message7 != B1) {
                                    k0(it7Var, message7, i7);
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
                Y1(it7Var);
                K1(0);
                ht7 ht7Var3 = it7Var.g;
                if (ht7Var3 != null) {
                    ht7Var3.h3.O(false);
                    if (T0 && i2 >= 0) {
                        it7Var.g.g3.g1(i2 + i7, i3);
                    }
                    it7Var.g.post(new ls7(this, (byte) 5));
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

    public final boolean k0(it7 it7Var, TLRPC.Message message, int i) {
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            if (!it7Var.b.contains(ab7.B0(message) + ":" + message.id)) {
                return j0(it7Var, new ab7(this.currentAccount, message, false, false), i);
            }
        }
        return false;
    }

    public final /* synthetic */ fd4 k1(Context context, boolean z) {
        return new fd4(this.resourceProvider, context, !z);
    }

    public final void l1(TLObject tLObject, TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories) {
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
            TL_feed.TL_interestCategories f = eu7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                eu7.e(i).r(i);
            }
            this.s = true;
            it7[] it7VarArr = this.b;
            for (int size = it7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (it7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    it7VarArr[0].a.remove(size);
                }
            }
            Z1(it7VarArr[0]);
            e41 Q = m41.b0(this).Q(R.raw.contact_check, 36, hi6.M0(2131747943, null));
            i31 i31Var = Q.e;
            Q.l = true;
            i31Var.pillStyle = true;
            i31Var.f();
            if (i31Var instanceof l31) {
                int themedColor = getThemedColor(cyb.qj);
                ((l31) i31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            j4c.x(null, 2131747944, m41.b0(this), null);
        }
        a2(true);
    }

    public final void m0(boolean z) {
        if (this.i0 != 0) {
            return;
        }
        if (this.n0 == null) {
            this.n0 = V1();
        }
        int i = this.currentAccount;
        byte b = 1;
        if (!lj7.s1(i).a4.getBoolean("news_src_archive_answered", false)) {
            lj7.s1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        eu7 e = eu7.e(i);
        e.a = z;
        e.q(i);
        if (U1() != 2) {
            this.i0 = (byte) 1;
        }
        this.m0 = false;
        Z1(this.b[1]);
        eu7.l(this.currentAccount, new ms7(this, b));
    }

    public final void m1() {
        gk5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void n0(boolean z) {
        if (this.q0) {
            return;
        }
        if (z) {
            eu7.o(this.currentAccount, this.r0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!lj7.s1(i).a4.getBoolean("news_tr_answered", false)) {
            lj7.s1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        eu7 e = eu7.e(i);
        e.d = z;
        e.q(i);
        this.q0 = true;
        Z1(this.b[0]);
        a2(true);
        if (z) {
            eu7.k(this.currentAccount, new ms7(this, b));
        } else {
            bm.g3(new ls7(this, (byte) 3), 420L);
        }
        q0();
    }

    public final void n1(s06 s06Var, nt7 nt7Var) {
        s06Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = nt7Var.b;
            m41 b0 = m41.b0(this);
            yxb yxbVar = this.resourceProvider;
            ls7 ls7Var = new ls7(this, (byte) 7);
            ws7 ws7Var = new ws7(this, nt7Var, (byte) 3);
            int i2 = ok9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new l75(parentActivity, yxbVar, 0L, bArr, ws7Var, b0, ls7Var, i));
        }
    }

    public final void o0(int i) {
        View m;
        float V0;
        et7 et7Var = this.Y[i];
        ht7 ht7Var = this.b[i].g;
        if (et7Var == null || ht7Var == null || (m = ht7Var.g3.m(et7Var.e)) == null) {
            return;
        }
        boolean z = et7Var.h;
        jt7 jt7Var = this.V;
        if (z) {
            float V02 = V0(m, -1.0f);
            float f = et7Var.i - (et7Var.j * V02);
            float f2 = et7Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (jt7Var.a - f2) / (1.0f - f2)));
            float f3 = et7Var.n;
            float f4 = 1.0f - max;
            V0 = f3 - (Math.max(0.0f, f3 - et7Var.l) * f4);
            float f5 = et7Var.o;
            float max2 = (Math.max(0.0f, et7Var.m - f5) * f4) + f5;
            if (f + V02 > max2) {
                f = max2 - V02;
            }
            if (f >= V0) {
                V0 = f;
            }
        } else {
            if (!et7Var.d) {
                et7Var.b = Math.round(r2) - ((et7Var.f + et7Var.g) - (V0(m, jt7Var.b) / 2.0f));
                et7Var.d = true;
            }
            V0 = ((et7Var.f + et7Var.g) - (V0(m, -1.0f) / 2.0f)) + et7Var.b;
        }
        et7Var.a = V0;
        et7Var.c = true;
        ht7Var.g3.g1(et7Var.e, Math.round(V0) - ht7Var.getPaddingTop());
    }

    public final /* synthetic */ void o1() {
        if (this.q0) {
            return;
        }
        this.p0 = true;
        HashSet hashSet = this.r0;
        hashSet.clear();
        HashSet g = eu7.g(this.currentAccount);
        if (g == null) {
            g = eu7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(su7.l(this.currentAccount));
        Z1(this.b[0]);
        a2(true);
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
        fr5 fr5Var = this.parentLayout;
        if (fr5Var == null || !((ActionBarLayout) fr5Var).v()) {
            W0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, rv7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, rv7.R);
        getNotificationCenter().b(this, rv7.S);
        getNotificationCenter().b(this, rv7.r);
        boolean z = eu7.e(this.currentAccount).c;
        this.f0 = z ? 1 : 0;
        byte b2 = 3;
        if (!z || z) {
            vl4[] vl4VarArr = this.D0;
            if (vl4VarArr[z ? 1 : 0] == null) {
                it7 it7Var = this.b[z ? 1 : 0];
                if (!it7Var.A && !it7Var.B) {
                    int i2 = this.currentAccount;
                    vl4 vl4Var = new vl4();
                    zl7 a0 = zl7.a0(i2);
                    a0.a.b(new vc5((Object) a0, z ? 1 : 0, (Object) new sr0(i2, vl4Var, b2), (byte) 16));
                    vl4VarArr[z ? 1 : 0] = vl4Var;
                }
            }
        }
        if (su7.f(this.currentAccount)) {
            Utilities.e.b(new fp3((byte) 20));
        }
        r1();
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new nx0(i3, b2));
        while (true) {
            ce4[] ce4VarArr = this.Z;
            if (i >= ce4VarArr.length) {
                break;
            }
            ce4VarArr[i] = new ce4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        bm.g3(this.a0, 100L);
        String i4 = de4.i(this.currentAccount);
        if (i4 != null) {
            de4.e.postRunnable(new ix2(i4, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.A0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((lt7) it.next()).b);
        }
        hashMap.clear();
        W0();
        this.h = true;
        bm.r(this.a0);
        me4 me4Var = this.b0;
        me4Var.e &= me4Var.d;
        me4Var.b();
        for (ce4 ce4Var : this.Z) {
            ce4Var.a.b(false);
            ce4Var.a();
        }
        mza mzaVar = this.V.c;
        if (mzaVar != null) {
            mzaVar.d();
        }
        Iterator it2 = this.W.values().iterator();
        while (it2.hasNext()) {
            mza mzaVar2 = ((jt7) it2.next()).c;
            if (mzaVar2 != null) {
                mzaVar2.d();
            }
        }
        Iterator it3 = this.X.values().iterator();
        while (it3.hasNext()) {
            mza mzaVar3 = ((jt7) it3.next()).c;
            if (mzaVar3 != null) {
                mzaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        ls7 ls7Var = this.S;
        if (ls7Var != null) {
            bm.r(ls7Var);
        }
        getNotificationCenter().n(this, rv7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, rv7.R);
        getNotificationCenter().n(this, rv7.S);
        getNotificationCenter().n(this, rv7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (it7 it7Var : this.b) {
            us7 us7Var = it7Var.I;
            if (us7Var != null) {
                bm.r(us7Var);
                it7Var.I.run();
            }
            it7Var.g = null;
            it7Var.h = null;
            it7Var.i = null;
            it7Var.j = null;
            it7Var.k = null;
            it7Var.l = null;
            it7Var.m = null;
            it7Var.n = null;
            it7Var.o = null;
            it7Var.p = null;
            it7Var.q = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        rs1 rs1Var;
        super.onResume();
        fr5 fr5Var = this.parentLayout;
        if (fr5Var == null || !((ActionBarLayout) fr5Var).v()) {
            W0();
        }
        x0();
        if (!this.d0 || (rs1Var = this.x) == null) {
            return;
        }
        w1(rs1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            i55 i55Var = this.a;
            if (i55Var != null) {
                i55Var.a(getThemedColor(cyb.X5));
            }
            bm3 bm3Var = this.E;
            if (bm3Var != null) {
                bm3Var.updateColors();
            }
            getThemedColor(cyb.h6);
            for (int i = 0; i < 2; i++) {
                it7 it7Var = this.b[i];
                int i2 = cyb.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = it7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = it7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = it7Var.l;
                if (linearLayout != null) {
                    int M = bm.M(19.0f);
                    int themedColor2 = getThemedColor(cyb.xi);
                    int p1 = cyb.p1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(cyb.g0(M, M, M, M, themedColor2, p1, p1));
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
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
        wb wbVar = this.C0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        wb wbVar2 = this.C0;
        if (z) {
            f = 1.0f - f;
        }
        wbVar2.setAlpha(f);
    }

    @Override // kcd
    public final void p(ndd nddVar) {
        int i = nddVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        a2(false);
    }

    public final void p0(int i, vl4 vl4Var) {
        if (this.h) {
            return;
        }
        it7 it7Var = this.b[i];
        it7Var.A = false;
        it7Var.B = true;
        ul7 ul7Var = (ul7) vl4Var.b;
        if (ul7Var == null || ((ArrayList) vl4Var.c) == null || !it7Var.a.isEmpty() || ((ArrayList) vl4Var.c).isEmpty()) {
            if (!it7Var.t) {
                t1(i, false);
                return;
            } else {
                if (it7Var.D) {
                    w1(i);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = (ArrayList) vl4Var.c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            j0(it7Var, (ab7) obj, -1);
        }
        it7Var.G = ul7Var.d;
        it7Var.H = ul7Var.e;
        it7Var.t = true;
        ht7 ht7Var = it7Var.g;
        if (ht7Var != null) {
            ht7Var.h3.O(false);
            it7Var.g.post(new ks7(this, i, (byte) 4));
        }
        w1(i);
    }

    public final void p1(String str) {
        if (str.equals(su7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.r0;
        if (equals) {
            u5f.b(this, ud4.P, su7.l(this.currentAccount), new HashSet(hashSet), null, new ms7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        Z1(this.b[0]);
        a2(true);
    }

    public final void q0() {
        for (it7 it7Var : this.b) {
            if (it7Var.g != null) {
                for (int i = 0; i < it7Var.g.getChildCount(); i++) {
                    View childAt = it7Var.g.getChildAt(i);
                    if (childAt instanceof ed4) {
                        ((ed4) childAt).D(true);
                    }
                }
            }
        }
        X1(0);
    }

    public final /* synthetic */ void q1() {
        this.glassEngine.g();
    }

    public final void r1() {
        if (this.h || lj7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        lj7 messagesController = getMessagesController();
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

    public final void s0(ge4 ge4Var, boolean z, String str) {
        this.b0.a(ge4Var, z, PhotoViewer.C0() && PhotoViewer.r0().V0());
        de4.c(this.currentAccount, ge4Var, str);
    }

    public final void s1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new qs7(this, (byte) 0)), this.classGuid);
    }

    public final void t0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().q1(arrayList, arrayList2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        bt7 bt7Var;
        it7 it7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (it7Var.s) {
            it7Var.w |= z;
            return;
        }
        if (z || !it7Var.u) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.R)) {
                    return;
                }
                if (!z && (this.S != null || !it7Var.t)) {
                    return;
                }
            }
            String str = this.R;
            it7Var.x = z;
            it7Var.y = z;
            if (z) {
                it7Var.f.clear();
                it7Var.E = false;
                if (i == 0 || i == 1) {
                    it7Var.F = System.currentTimeMillis();
                    c2(i, true);
                }
            } else if (!it7Var.t && (i == 0 || i == 1)) {
                it7Var.F = System.currentTimeMillis();
            }
            if (z && (bt7Var = it7Var.i) != null) {
                bt7Var.setRefreshing(true);
            }
            it7Var.s = true;
            it7Var.v = false;
            Z1(it7Var);
            if (z) {
                J1(i);
            }
            if (i == 0 || i == 2) {
                TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                tL_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tL_feed_getForYou2.query = str;
                }
                tL_feed_getForYou2.refresh = i == 0 && z && it7Var.z;
                it7Var.z = false;
                tL_feed_getForYou = tL_feed_getForYou2;
            } else {
                TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                tL_feed_getFeed.limit = 30;
                tL_feed_getFeed.offset_position = z ? null : it7Var.G;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new ah7(this, it7Var, i, str, z)), this.classGuid);
        }
    }

    public final void u0(int i) {
        this.B0[i] = -1;
        it7 it7Var = this.b[i];
        Iterator it = this.A0.entrySet().iterator();
        while (it.hasNext()) {
            lt7 lt7Var = (lt7) ((Map.Entry) it.next()).getValue();
            if (lt7Var.c == i) {
                ArrayList arrayList = it7Var.a;
                ab7 ab7Var = lt7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == ab7Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(lt7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void u1(int i) {
        if (i == 0 || i == 1) {
            it7 it7Var = this.b[i];
            if (it7Var.A || it7Var.B || this.h) {
                return;
            }
            it7Var.A = true;
            vl4[] vl4VarArr = this.D0;
            vl4 vl4Var = vl4VarArr[i];
            vl4VarArr[i] = null;
            if (vl4Var == null) {
                int i2 = this.currentAccount;
                vl4Var = new vl4();
                zl7 a0 = zl7.a0(i2);
                a0.a.b(new vc5((Object) a0, i, (Object) new sr0(i2, (Object) vl4Var, (byte) 3), (byte) 16));
            }
            if (vl4Var.a) {
                p0(i, vl4Var);
            } else {
                vl4Var.d = new vc5((Object) this, i, (Object) vl4Var, (byte) 19);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final et7 v0(int i) {
        int T;
        ht7 ht7Var = this.b[i].g;
        if (ht7Var == null || ht7Var.getChildCount() == 0 || !ht7Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (ht7Var.getHeight() - ht7Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < ht7Var.getChildCount(); i2++) {
            View childAt = ht7Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (T = RecyclerView.T(childAt)) != -1) {
                et7 et7Var = new et7();
                et7Var.e = T;
                et7Var.f = height;
                et7Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return et7Var;
            }
        }
        return null;
    }

    public final void v1(it7 it7Var) {
        ht7 ht7Var;
        int i;
        int i2;
        if (this.h || (ht7Var = it7Var.g) == null) {
            return;
        }
        int K0 = ht7Var.g3.K0();
        int M0 = it7Var.g.g3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                gic G = it7Var.g.h3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof ab7) {
                        TLRPC.Message message2 = ((ab7) obj).k;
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
                if (Z0(feedPosition, it7Var.H)) {
                    it7Var.H = feedPosition;
                    zl7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new fj7(messagesStorage, it7Var.G, it7Var.H, (byte) 5));
                    byte b = 1;
                    c2(1, true);
                    us7 us7Var = it7Var.I;
                    if (us7Var != null) {
                        bm.r(us7Var);
                    }
                    us7 us7Var2 = new us7(this, it7Var, b);
                    it7Var.I = us7Var2;
                    bm.g3(us7Var2, 500L);
                }
            }
        }
    }

    @Override // xp6
    public final void w() {
        int currentPosition;
        if (this.O) {
            currentPosition = 2;
        } else {
            rs1 rs1Var = this.x;
            currentPosition = rs1Var != null ? rs1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            it7[] it7VarArr = this.b;
            if (it7VarArr[currentPosition].g != null) {
                if (currentPosition == 1 && it7VarArr[1].E) {
                    z1(1);
                } else {
                    L1(currentPosition);
                }
            }
        }
    }

    public final void w0(int i, ab7 ab7Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        su7 su7Var = this.o0;
        if (i != 0 || ab7Var == null || su7Var.k(ab7Var.k) != 2 || (j = su7Var.j(ab7Var.k)) == null || "?".equals(j)) {
            return;
        }
        hfc hfcVar = getMessagesController().l4;
        String l = su7.l(this.currentAccount);
        hfcVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (ab7Var == null) {
            str = null;
        } else {
            str = ab7.B0(ab7Var.k) + "_" + ab7Var.f1();
        }
        d37.u(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((ab7Var == null || ab7Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(ab7Var != null ? ab7Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(ab7Var == null ? 0 : ab7Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (ab7Var == null || ab7Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = ab7Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long B0 = ab7.B0(ab7Var.k);
        afc afcVar = new afc();
        afcVar.a = message.edit_date;
        afcVar.b = j;
        afcVar.c = l;
        afcVar.d = message.translatedText;
        synchronized (hfcVar.w) {
            hfcVar.w.put(B0 + "_" + message.id, afcVar);
        }
        Log.d("NEWSTR", "premium=" + hfcVar.getUserConfig().p() + " chatTr=" + hfcVar.r() + " avail=" + hfcVar.v(B0) + " hasSetting=" + hfcVar.a.indexOfKey(B0) + " hidden=" + hfcVar.z(B0) + " restricted=" + hfcVar.w(j) + " chatTo=" + hfcVar.m(B0));
        if (!hfcVar.getUserConfig().p() || !hfcVar.r() || !hfcVar.v(B0) || hfcVar.a.indexOfKey(B0) >= 0 || hfcVar.z(B0) || hfcVar.w(j)) {
            return;
        }
        synchronized (hfcVar) {
            hfcVar.b.add(Long.valueOf(B0));
            hfcVar.e.put(Long.valueOf(B0), j);
            if (!l.equals(hfcVar.m(B0))) {
                hfcVar.d.put(Long.valueOf(B0), l);
            }
            hfcVar.a.put(B0, Boolean.TRUE);
        }
        hfcVar.I();
        ArrayList arrayList = (ArrayList) hfcVar.n.U.f(B0);
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ab7 ab7Var2 = (ab7) obj;
                if (ab7Var2 != null && hfcVar.a(ab7Var2.k) && ab7Var2.k6(false)) {
                    rv7.f(hfcVar.currentAccount).k(2, 0);
                }
            }
        }
        rv7.f(hfcVar.currentAccount).k(rv7.R1, Long.valueOf(B0), Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (this.h) {
            return;
        }
        if (i == 0 || i == 1) {
            it7[] it7VarArr = this.b;
            it7 it7Var = it7VarArr[i];
            if (!it7Var.B) {
                it7Var.D = true;
                return;
            }
            if (!T0(it7Var)) {
                it7Var.D = false;
                it7Var.F = System.currentTimeMillis();
                return;
            }
            if (it7Var.s || it7Var.C) {
                it7Var.D = false;
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (i == 0) {
                long j = it7Var.F;
                if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                    it7Var.D = false;
                    return;
                }
            }
            it7Var.D = false;
            it7Var.F = currentTimeMillis;
            if (this.h) {
                return;
            }
            if (i == 0 || i == 1) {
                it7 it7Var2 = it7VarArr[i];
                if (it7Var2.C || it7Var2.s) {
                    return;
                }
                it7Var2.C = true;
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new wh7(this, it7Var2, i)), this.classGuid);
            }
        }
    }

    public final void x0() {
        int i = this.w;
        int i2 = goa.S0;
        if (i != i2) {
            this.w = i2;
            for (it7 it7Var : this.b) {
                ht7 ht7Var = it7Var.g;
                if (ht7Var != null) {
                    ht7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < it7Var.g.getChildCount(); i3++) {
                        View childAt = it7Var.g.getChildAt(i3);
                        if (childAt instanceof ed4) {
                            ed4 ed4Var = (ed4) childAt;
                            if (ed4Var.F0 != goa.S0) {
                                ab7 ab7Var = ed4Var.Q;
                                if (ab7Var != null) {
                                    ed4Var.x(ab7Var, ed4Var.R);
                                } else {
                                    ed4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void x1() {
        if (this.h) {
            return;
        }
        y1();
        jt7 jt7Var = this.V;
        if (jt7Var.b()) {
            return;
        }
        Iterator it = this.W.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            jt7 jt7Var2 = (jt7) it.next();
            if (jt7Var2.b()) {
                z = true;
            } else if (jt7Var2.b == jt7Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            z |= ((jt7) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.Y, (Object) null);
        it7[] it7VarArr = this.b;
        for (it7 it7Var : it7VarArr) {
            ht7 ht7Var = it7Var.g;
            if (ct8.B(ht7Var)) {
                int i = ht7.G3;
                ht7Var.S1();
            }
        }
        for (int i2 = 0; i2 < it7VarArr.length; i2++) {
            E1(i2);
            C1(i2);
        }
    }

    public final void y0() {
        bm3 bm3Var = this.E;
        if (bm3Var == null || !this.N) {
            return;
        }
        bm3Var.post(new ca7(bm3Var, (byte) 16));
        this.E.r.getText().clear();
        bm.w1(this.E.r);
        this.E.r.clearFocus();
        this.E.setCloseButtonVisible(false);
        R1(false);
    }

    public final void y1() {
        int i = 0;
        while (true) {
            it7[] it7VarArr = this.b;
            if (i >= it7VarArr.length) {
                return;
            }
            ht7 ht7Var = it7VarArr[i].g;
            if (ht7Var != null) {
                for (int i2 = 0; i2 < ht7Var.getChildCount(); i2++) {
                    View childAt = ht7Var.getChildAt(i2);
                    if (childAt instanceof ed4) {
                        ((ed4) childAt).B();
                    } else if (childAt instanceof oc4) {
                        ((oc4) childAt).p();
                    }
                }
                o0(i);
            }
            i++;
        }
    }

    public final void z0(String str) {
        if (bm.g(str)) {
            m41.b0(this).i(hi6.M0(2131743750, null)).j();
        }
    }

    public final void z1(int i) {
        if (i == 0 || i == 1) {
            it7 it7Var = this.b[i];
            if (i == 1 && it7Var.E) {
                it7Var.E = false;
                c2(1, true);
                t1(1, true);
            } else {
                it7Var.f.clear();
                c2(i, true);
                L1(i);
            }
        }
    }

    @Override // kcd
    public final void x() {
    }
}

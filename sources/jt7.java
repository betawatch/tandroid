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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jt7 extends e implements vp6, kv7, bcd {
    public static final ce4 F0 = new ce4(null, 0, null);
    public final HashMap A0;
    public final int[] B0;
    public wb C0;
    public final tl4[] D0;
    public am3 E;
    public tm0 E0;
    public float F;
    public ValueAnimator G;
    public int H;
    public e09 I;
    public o61 J;
    public Boolean K;
    public zs7 L;
    public fva M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public is7 S;
    public eva T;
    public boolean U;
    public final gt7 V;
    public final HashMap W;
    public final HashMap X;
    public final bt7[] Y;
    public final ae4[] Z;
    public g55 a;
    public final is7 a0;
    public final ft7[] b;
    public final ke4 b0;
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
    public final pu7 o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final HashSet r0;
    public boolean s;
    public final lt7[] s0;
    public ab9 t0;
    public ab9 u0;
    public int v0;
    public int w;
    public boolean w0;
    public rs1 x;
    public boolean x0;
    public xs7 y;
    public int y0;
    public sm5 z0;

    public jt7() {
        super(null);
        byte b = 0;
        this.b = new ft7[]{new ft7(), new ft7(), new ft7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = doa.S0;
        this.R = "";
        boolean z = ij7.e1().getBoolean("news_expanded", false);
        this.U = z;
        float f = z ? 1.0f : 0.0f;
        this.V = new gt7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new bt7[3];
        this.Z = new ae4[3];
        this.a0 = new is7(this, (byte) 9);
        this.b0 = new ke4(new tu3((byte) 23), new vd4(be4.i(this.currentAccount), b));
        this.e0 = -1;
        this.j0 = new HashSet();
        this.k0 = new HashSet();
        this.l0 = 1;
        this.o0 = new pu7(this.currentAccount, new js7(this, (byte) 6));
        this.r0 = new HashSet();
        this.s0 = new lt7[2];
        this.v0 = -1;
        this.y0 = -1;
        this.A0 = new HashMap();
        this.B0 = new int[]{-1, -1, -1};
        this.D0 = new tl4[2];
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

    public static String D1(int i, xa7 xa7Var) {
        return i + "_" + xa7.B0(xa7Var.k) + "_" + xa7Var.f1();
    }

    public static String H1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(xa7.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void J0(int i, tl4 tl4Var, rl7 rl7Var, ArrayList arrayList) {
        if (rl7Var != null) {
            ArrayList arrayList2 = rl7Var.c;
            ArrayList arrayList3 = rl7Var.b;
            if (!arrayList3.isEmpty()) {
                ij7.s1(i).k4(arrayList3, true);
            }
            if (!arrayList2.isEmpty()) {
                ij7.s1(i).d4(arrayList2, true);
            }
        }
        tl4Var.b = rl7Var;
        tl4Var.c = arrayList;
        tl4Var.a = true;
        tc5 tc5Var = (tc5) tl4Var.d;
        tl4Var.d = null;
        if (tc5Var != null) {
            tc5Var.run();
        }
    }

    public static boolean S0(ft7 ft7Var) {
        ArrayList arrayList = ft7Var.a;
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

    public static boolean T0(ft7 ft7Var) {
        ArrayList arrayList = ft7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof xa7) {
                return true;
            }
        }
        return false;
    }

    public static float V0(View view, float f) {
        int height;
        if (view instanceof cd4) {
            cd4 cd4Var = (cd4) view;
            if (f < 0.0f) {
                f = cd4Var.getProgress();
            }
            height = bm.X1(Math.max(0.0f, Math.min(1.0f, f)), cd4Var.g0, cd4Var.h0);
        } else {
            if (view instanceof mc4) {
                mc4 mc4Var = (mc4) view;
                if (f < 0.0f) {
                    f = mc4Var.getProgress();
                }
                return (1.0f - mc4Var.g0) * bm.X1(Math.max(0.0f, Math.min(1.0f, f)), mc4Var.S.p, mc4Var.T.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static void Y1(ft7 ft7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = ft7Var.a;
            HashSet hashSet = ft7Var.b;
            if (i >= arrayList.size()) {
                return;
            }
            if ((arrayList.get(i) instanceof xa7) && (i2 = i2 + 1) > 300) {
                int i3 = i - 1;
                xa7 xa7Var = (xa7) arrayList.remove(i);
                ArrayList arrayList2 = (ArrayList) ft7Var.c.remove(xa7Var);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        xa7 xa7Var2 = (xa7) obj;
                        if (xa7Var2 != null && xa7Var2.k != null) {
                            hashSet.remove(xa7.B0(xa7Var2.k) + ":" + xa7Var2.k.id);
                        }
                    }
                } else if (xa7Var.k != null) {
                    hashSet.remove(xa7.B0(xa7Var.k) + ":" + xa7Var.k.id);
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

    public static void i0(qd4 qd4Var, int i, HashSet hashSet) {
        ArrayList arrayList = qd4Var.i;
        String l = pu7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = pu7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = afc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = pu7.i(((sec) obj).a);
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
            String A0 = qdc.A0(qdc.F0(str3, null, null, true));
            if (A0 == null) {
                A0 = str3;
            }
            arrayList.add(new od4(A0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                qd4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131747907, null).concat(" ￼"));
        ip2 ip2Var = new ip2(R.drawable.news_chevron_down, 2);
        ip2Var.c(bm.M(12.0f));
        spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new od4(spannableStringBuilder, "more", null));
    }

    public static void l0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(f73.h).withEndAction(z ? null : new z97(viewGroup, (byte) 14)).start();
    }

    public static void r0(ft7 ft7Var, List list, ce4 ce4Var) {
        HashMap hashMap = ft7Var.d;
        if (ce4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(H1(message))) {
                    hashMap.put(H1(message), ce4Var);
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
        frameLayout.addView(linearLayout, x2f.e(-1, -2, 17));
        mf0 mf0Var = new mf0(context);
        linearLayout.addView(mf0Var, x2f.r(ov7.N1, ov7.N1, 1));
        my6.d0(this.currentAccount).f2(mf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(fi6.M0(i == 1 ? 2131747955 : i == 2 ? 2131747956 : 2131747957, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        xyb.X(textView, vxb.A6, getResourceProvider());
        textView.setGravity(17);
        TextView m = zs8.m(linearLayout, textView, x2f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(fi6.M0(i == 1 ? 2131747958 : i == 2 ? 2131747959 : 2131747960, null));
        m.setTextSize(14.0f);
        xyb.X(m, vxb.s6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, x2f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void A1(kt7 kt7Var) {
        lt7 lt7Var;
        if (TextUtils.isEmpty(kt7Var.f) || getParentActivity() == null) {
            return;
        }
        lt7[] lt7VarArr = this.s0;
        int length = lt7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                lt7Var = null;
                break;
            }
            lt7Var = lt7VarArr[i];
            if (lt7Var != null && (lt7Var.d.contains(kt7Var) || lt7Var.c.contains(kt7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (lt7Var != null) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = kt7Var.b.random_id;
            tL_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(lt7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
        }
        v11.t(getParentActivity(), Uri.parse(kt7Var.f), true, false, false, null, null, false, getMessagesController().n4.J2.f, false, false);
    }

    @Override // vp6
    public final k55 B() {
        return getBaseSimpleGlass().f();
    }

    public final cj2 B0(Context context) {
        db9 db9Var = new db9(context);
        db9Var.f(R.raw.utyan_empty, ov7.N1, ov7.N1, null);
        db9Var.d();
        TextView textView = new TextView(context);
        textView.setText(fi6.M0(2131745440, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        xyb.X(textView, vxb.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(fi6.M0(2131745447, null));
        textView2.setTextSize(14.0f);
        xyb.X(textView2, vxb.s6, getResourceProvider());
        textView2.setGravity(17);
        cj2 cj2Var = new cj2(context, textView, textView2, db9Var);
        cj2Var.setOrientation(1);
        cj2Var.setGravity(17);
        cj2Var.setPadding(bm.M(24.0f), bm.M(12.0f), bm.M(24.0f), bm.M(12.0f));
        cj2Var.addView(db9Var, x2f.t(ov7.N1, ov7.N1, 1, 0, 0, 0, 16));
        cj2Var.addView(textView, x2f.o(-1, -2));
        cj2Var.addView(textView2, x2f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return cj2Var;
    }

    public final et7 C0(Context context, int i) {
        ft7 ft7Var = this.b[i];
        et7 et7Var = new et7(this, context, i, new f((Object) this, i, (Object) ft7Var, (Object) context, (byte) 7), new wf((Object) this, i, (Object) ft7Var, (byte) 10), new qh((Object) this, i, (byte) 15));
        et7Var.setClipToPadding(false);
        et7Var.setPadding(0, N0(), 0, O0(i));
        et7Var.k(new at7(this, i, et7Var, ft7Var));
        this.glassEngine.b(et7Var);
        return et7Var;
    }

    public final void C1(int i) {
        et7 et7Var;
        int height;
        int i2;
        int i3;
        lt7 lt7Var;
        View view;
        Integer num;
        lt7 h0 = h0(i);
        ft7 ft7Var = this.b[i];
        if (h0 != null) {
            ArrayList arrayList = h0.d;
            ArrayList arrayList2 = h0.c;
            if (this.h) {
                return;
            }
            et7 et7Var2 = ft7Var.g;
            HashMap hashMap = ft7Var.J;
            if (et7Var2 == null || !ft7Var.t) {
                return;
            }
            if ((ft7Var.s && ft7Var.x) || ft7Var.v || Y0() || (height = (et7Var = ft7Var.g).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < et7Var.getChildCount(); i4++) {
                View childAt = et7Var.getChildAt(i4);
                if (childAt instanceof cd4) {
                    cd4 cd4Var = (cd4) childAt;
                    if (cd4Var.getMessage() != null) {
                        String H1 = H1(cd4Var.getMessage().k);
                        hashMap2.put(H1, childAt);
                        hashMap.put(H1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = ft7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof xa7) {
                    arrayList3.add(H1(((xa7) obj).k));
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
                kt7 kt7Var = arrayList.isEmpty() ? null : (kt7) o40.h(i6, arrayList);
                int indexOf = kt7Var == null ? -1 : arrayList3.indexOf(kt7Var.i);
                if (kt7Var == null) {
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
                int size4 = (kt7Var == null || !ft7Var.u) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    lt7Var = h0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && kt7Var != null) {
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
                    if (i10 >= i9 && (kt7Var == null || f2 >= (height << 1))) {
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
                    h0 = lt7Var;
                }
                i10 = -1;
                if (i10 < 0 && kt7Var == null && ft7Var.u) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                kt7 kt7Var2 = (kt7) arrayList2.remove(0);
                kt7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(kt7Var2);
                i6 = i2;
                i8 = i6;
                h0 = lt7Var;
            }
            i2 = i6;
            if (i8 != 0) {
                Z1(ft7Var);
            }
            kt7 kt7Var3 = arrayList.isEmpty() ? null : (kt7) o40.h(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (kt7Var3 == null || (arrayList3.indexOf(kt7Var3.i) <= i7 && !ft7Var.u)) {
                    J1(i);
                }
            }
        }
    }

    public final void D0(Context context, int i) {
        ft7 ft7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        ht7 ht7Var = new ht7(context);
        tm0 tm0Var = this.E0;
        tm0 tm0Var2 = tm0Var;
        if (tm0Var == null) {
            g55 g55Var = new g55();
            this.a = g55Var;
            g55Var.a(getThemedColor(vxb.X5));
            tm0 tm0Var3 = new tm0(g55Var, g55Var, g55Var);
            this.E0 = tm0Var3;
            tm0Var2 = tm0Var3;
        }
        rm0 c = tm0Var2.c(ht7Var, new km0(vxb.X5, this.resourceProvider), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        ht7Var.setBackground(c);
        ht7Var.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), bm.M(11.0f));
        h9f.b(ht7Var, 0.02f, 1.2f);
        int i2 = vxb.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = bm.M(19.0f);
        int themedColor2 = getThemedColor(vxb.xi);
        int p1 = vxb.p1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(vxb.g0(M, M, M, M, themedColor2, p1, p1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, x2f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(fi6.M0(2131747942, null));
        linearLayout.addView(textView, x2f.t(-2, -2, 16, 5, 0, 0, 0));
        ht7Var.addView(linearLayout, x2f.e(-2, -1, 17));
        ht7Var.setOnClickListener(new w0(this, i, (byte) 14));
        ht7Var.setVisibility(4);
        ht7Var.setAlpha(0.0f);
        frameLayout.addView(ht7Var, x2f.e(-2, -1, 17));
        ft7Var.j = frameLayout;
        ft7Var.k = ht7Var;
        ft7Var.l = linearLayout;
        ft7Var.m = imageView;
        ft7Var.n = textView;
        ft7Var.o = Boolean.FALSE;
    }

    public final void E0(String str) {
        HashSet g = bu7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            bu7.o(this.currentAccount, g);
            bu7.k(this.currentAccount, null);
        }
        q0();
        boolean[] zArr = new boolean[1];
        m41.b0(this).K(R.raw.msg_translate, qdc.z0(bm.V2(fi6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, qdc.F0(str, zArr, null, true)))), fi6.M0(2131745129, null), new is7(this, (byte) 14)).j();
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
        kjc kjcVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<xa7> arrayList;
        TLRPC.PhotoSize x;
        ad4 ad4Var;
        if (this.h || i < 0) {
            return;
        }
        ft7[] ft7VarArr = this.b;
        if (i < ft7VarArr.length) {
            ft7 ft7Var = ft7VarArr[i];
            et7 et7Var = ft7Var.g;
            ArrayList arrayList2 = ft7Var.a;
            if (et7Var == null || (kjcVar = et7Var.h3) == null || arrayList2.isEmpty() || (M0 = et7Var.g3.M0()) < 0) {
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
                    zhc G = kjcVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof xa7) {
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
                uf4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof xa7) {
                        i4++;
                        xa7 xa7Var = (xa7) obj2;
                        ArrayList arrayList3 = (ArrayList) ft7Var.c.get(xa7Var);
                        gt7 gt7Var = (gt7) this.W.get(D1(i, xa7Var));
                        if (gt7Var == null) {
                            gt7Var = this.V;
                        }
                        boolean z2 = gt7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(xa7Var);
                        ?? r9 = z;
                        for (xa7 xa7Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = cd4.R0;
                                int a1 = z2 ? bm.a1(z) : bm.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = cd4.s(xa7Var2);
                                ft7 ft7Var2 = ft7Var;
                                if (s != null) {
                                    TLRPC.PhotoSize x2 = uf4.x(s.sizes, a1, z3, null, true);
                                    if (x2 != null && x2.location != null) {
                                        ad4Var = new ad4(qt5.i(x2, s), x2);
                                    }
                                    ad4Var = null;
                                } else {
                                    TLRPC.Document F02 = xa7Var2.F0();
                                    if (F02 != null && (x = uf4.x(F02.thumbs, a1, z3, null, true)) != null && x.location != null) {
                                        ad4Var = new ad4(qt5.c(x, F02), x);
                                    }
                                    ad4Var = null;
                                }
                                if (ad4Var == null) {
                                    ft7Var = ft7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = ad4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String s2 = uf4.s(null, photoSize);
                                    if (!TextUtils.isEmpty(s2)) {
                                        HashMap hashMap = this.A0;
                                        if (!hashMap.containsKey(s2)) {
                                            fileLoader.getClass();
                                            if (!uf4.L(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(s2, new it7(xa7Var, photoSize, i));
                                                fileLoader.X(ad4Var.a, xa7Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    ft7Var = ft7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    ft7Var = ft7Var;
                    z = false;
                }
            }
        }
    }

    public final String F0(int i, xa7 xa7Var) {
        String j;
        if (i == 0 && xa7Var != null && pu7.f(this.currentAccount)) {
            TLRPC.Message message = xa7Var.k;
            pu7 pu7Var = this.o0;
            if (pu7Var.k(message) != 0 && (j = pu7Var.j(xa7Var.k)) != null && !"?".equals(j) && qdc.F0(j, null, null, false) != null) {
                return j;
            }
        }
        return null;
    }

    public final void F1(gw1 gw1Var, int i, xa7 xa7Var) {
        ee4 G0 = G0(i, xa7Var, "open_post", null);
        ce4 ce4Var = G0.f;
        if (ce4Var != null) {
            gw1Var.Kb = new c01(ce4Var, new int[]{G0.d}, xa7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        gw1Var.Lb = G0;
    }

    public final ee4 G0(int i, xa7 xa7Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-xa7.B0(xa7Var.k)));
        long B0 = xa7.B0(xa7Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        ft7[] ft7VarArr = this.b;
        Integer num = (Integer) ft7VarArr[i].e.get(H1(xa7Var.k));
        return new ee4(B0, j, num != null ? num.intValue() : xa7Var.f1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (ce4) ft7VarArr[i].d.get(H1(xa7Var.k)), be4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final c8 G1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(ov7.p2);
        c8Var.setOnClickListener(new cy5(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    @Override // vp6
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
        int themedColor = getThemedColor(vxb.z8);
        int themedColor2 = getThemedColor(vxb.y8);
        int themedColor3 = getThemedColor(vxb.C5);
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
            linearLayout2.addView(imageView, x2f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(fi6.M0(z ? 2131747947 : 2131747940, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, x2f.t(-2, -2, 1, 0, 3, 0, 0));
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
            linearLayout.addView(linearLayout2, x2f.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final int I0(int i) {
        ft7 ft7Var = this.b[i];
        et7 et7Var = ft7Var.g;
        int i2 = -1;
        if (et7Var != null && et7Var.getChildCount() != 0) {
            int round = Math.round(P0(i));
            for (int i3 = 0; i3 < ft7Var.g.getChildCount(); i3++) {
                View childAt = ft7Var.g.getChildAt(i3);
                ft7Var.g.getClass();
                int T = RecyclerView.T(childAt);
                if (T >= 0 && childAt.getBottom() > bm.M(1.0f) + round && (i2 < 0 || T < i2)) {
                    i2 = T;
                }
            }
        }
        return i2;
    }

    public final void I1(ee4 ee4Var) {
        this.b0.b();
        String i = be4.i(this.currentAccount);
        if (i != null) {
            be4.e.postRunnable(new ud4(i, ee4Var, (byte) 0));
        }
    }

    public final void J1(int i) {
        lt7 h0 = h0(i);
        if (h0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        hs7 hs7Var = new hs7(this, i, (byte) 1);
        if (h0.g || h0.h || !h0.c.isEmpty()) {
            return;
        }
        h0.g = true;
        TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
        tL_feed_getSponsoredMessages.for_you = h0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(h0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new tc((byte) 0), new yg7(h0, hs7Var, (byte) 2));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void K0() {
        if (ij7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        ij7.s1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.w0 = true;
        this.x0 = this.V.b > 0.5f;
        ft7[] ft7VarArr = this.b;
        Z1(ft7VarArr[0]);
        Z1(ft7VarArr[1]);
    }

    public final void K1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            ft7 ft7Var = this.b[i];
            wl7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = ft7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof xa7) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    xa7 xa7Var = (xa7) obj;
                    ArrayList arrayList3 = (ArrayList) ft7Var.c.get(xa7Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = xa7Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            xa7 xa7Var2 = (xa7) obj2;
                            if (xa7Var2 != null && (message = xa7Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            TL_feed.FeedPosition feedPosition = ft7Var.G;
            TL_feed.FeedPosition feedPosition2 = ft7Var.H;
            messagesStorage.getClass();
            messagesStorage.a.b(new xd7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) feedPosition, (Object) feedPosition2, (byte) 23));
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
        ft7 ft7Var;
        et7 et7Var;
        if (i >= 0) {
            ft7[] ft7VarArr = this.b;
            if (i >= ft7VarArr.length || (et7Var = (ft7Var = ft7VarArr[i]).g) == null) {
                return;
            }
            if (et7Var.g3.K0() < 2) {
                ft7Var.g.D0(0);
                return;
            }
            this.Y[i] = null;
            h27 h27Var = ft7Var.h;
            if (h27Var == null) {
                et7 et7Var2 = ft7Var.g;
                h27Var = new h27(et7Var2, et7Var2.g3);
                ft7Var.h = h27Var;
                h27Var.h = new fs7(this);
                h27Var.i = new zy3(this, (byte) 1);
            }
            h27Var.e(1);
            ft7Var.h.d(0, 0, false, false);
        }
    }

    public final void M0(int i, xa7 xa7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-xa7.B0(xa7Var.k)));
        if (TextUtils.isEmpty(bf2.K(M0, false))) {
            sb = null;
        } else {
            String K = bf2.K(getMessagesController().M0(Long.valueOf(-xa7.B0(xa7Var.k))), false);
            String l = o40.l(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder m = o40.m(l, "c/");
                m.append(-xa7.B0(xa7Var.k));
                m.append("/");
                m.append(xa7Var.f1());
                sb = m.toString();
            } else {
                StringBuilder p = zs8.p(l, K, "/");
                p.append(xa7Var.f1());
                sb = p.toString();
            }
        }
        qna qnaVar = new qna(getParentActivity(), arrayList, null, bf2.V(M0), sb, false, this.resourceProvider);
        qnaVar.j2 = new kq((Object) this, i, (Object) xa7Var, (byte) 10);
        showDialog(qnaVar);
    }

    public final void M1(String str) {
        if (str.equals(this.R)) {
            return;
        }
        this.R = str;
        ft7[] ft7VarArr = this.b;
        ft7 ft7Var = ft7VarArr[2];
        is7 is7Var = this.S;
        if (is7Var != null) {
            bm.r(is7Var);
        }
        this.S = null;
        ft7Var.a.clear();
        ft7Var.b.clear();
        ft7Var.c.clear();
        ft7Var.d.clear();
        u0(2);
        ft7Var.e.clear();
        ft7Var.p = null;
        ft7Var.t = false;
        ft7Var.v = false;
        ft7Var.u = false;
        ft7Var.w = false;
        Z1(ft7Var);
        byte b = 1;
        boolean z = this.N && !TextUtils.isEmpty(this.R);
        if (this.O != z) {
            this.O = z;
            et7 et7Var = ft7VarArr[2].g;
            l0(this.x, !z);
            l0(et7Var, z);
            if (z) {
                et7Var.A0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new ls7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        is7 is7Var2 = new is7(this, b);
        this.S = is7Var2;
        bm.g3(is7Var2, 500L);
    }

    public final int N0() {
        yua yuaVar = this.simpleActionBar;
        if (yuaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (yuaVar.getOccupyStatusBar() ? bm.m : 0);
    }

    public final float N1(int i) {
        et7 et7Var;
        View m;
        int M = bm.M(48.0f);
        if (i < 0 || i >= 2 || (et7Var = this.b[i].g) == null || et7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (et7Var.g3.K0() > 0 || (m = et7Var.g3.m(0)) == null || (et7Var.W1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, et7Var.getPaddingTop() - m.getY()));
    }

    public final int O0(int i) {
        int M = bm.M((L0() != 0 ? 60 : 0) + 72) + this.H;
        return i == 2 ? Math.max(M, this.P) : M;
    }

    public final void O1(int i, xa7 xa7Var, boolean z) {
        I1(G0(i, xa7Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            zu2.u(null, 2131747946, m41.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        bu7.m(this.currentAccount, -xa7.B0(xa7Var.k), new js7(this, (byte) 4), true);
        ft7 ft7Var = this.b[i];
        if (ft7Var.a.remove(xa7Var)) {
            ft7Var.c.remove(xa7Var);
            Z1(ft7Var);
        }
        zu2.u(null, 2131747939, m41.b0(this), R.raw.news_thumb_down, 36);
    }

    public final float P0(int i) {
        return Math.max(N0(), ((bm.M(48.0f) + (N0() - bm.M(9.0f))) - bm.M(4.0f)) - N1(i));
    }

    public final void P1(boolean z, boolean z2) {
        ft7[] ft7VarArr;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.B0, -1);
            b2(true);
            ij7.e1().edit().putBoolean("news_expanded", z).apply();
            R0();
            int i = 0;
            while (true) {
                ft7VarArr = this.b;
                if (i >= ft7VarArr.length) {
                    break;
                }
                bt7[] bt7VarArr = this.Y;
                if (z2) {
                    bt7 bt7Var = bt7VarArr[i];
                    if (bt7Var != null) {
                        bt7Var.d = false;
                    }
                } else {
                    bt7VarArr[i] = v0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.W.values().iterator();
            while (it.hasNext()) {
                ((gt7) it.next()).a(f);
            }
            this.V.a(f);
            if (ij7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) || this.w0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                Z1(ft7VarArr[i2]);
            }
        }
    }

    @Override // bcd
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        a2(false);
    }

    public final int Q0() {
        yua yuaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - bm.M(48.0f)) / 2) + ((yuaVar == null || !yuaVar.getOccupyStatusBar()) ? 0 : bm.m);
    }

    public final void Q1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof wp6) {
                    ((wp6) eVar).F.a(z, true);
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
        ofFloat.addUpdateListener(new ls7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(f73.h);
        this.G.start();
        c2(0, true);
        c2(1, true);
        a2(true);
    }

    @Override // bcd
    public final View S() {
        return this.fragmentView;
    }

    public final void S1(mc4 mc4Var) {
        final kt7 ad = mc4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final q06 L = q06.L(this, mc4Var);
                q06 M = L.M();
                c8 c8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, fi6.M0(2131753742, null), new uo1(L, b), false);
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
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: ss7
                        public final /* synthetic */ jt7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            kt7 kt7Var = ad;
                            q06 q06Var = L;
                            jt7 jt7Var = this.b;
                            switch (b2) {
                                case 0:
                                    q06Var.v();
                                    jt7Var.A1(kt7Var);
                                    break;
                                default:
                                    jt7Var.n1(q06Var, kt7Var);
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
                    M.b(R.drawable.msg_channel, str3, new ts7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b2 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new ts7(this, ad, b2), false);
                }
                L.b(R.drawable.msg_channel, fi6.M0(2131744808, null), new j20(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, fi6.M0(2131751726, null), new ts7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, fi6.M0(2131754939, null), new is7(this, (byte) 4), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, fi6.M0(2131745870, null), new Runnable(this) { // from class: ss7
                        public final /* synthetic */ jt7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            kt7 kt7Var = ad;
                            q06 q06Var = L;
                            jt7 jt7Var = this.b;
                            switch (b22) {
                                case 0:
                                    q06Var.v();
                                    jt7Var.A1(kt7Var);
                                    break;
                                default:
                                    jt7Var.n1(q06Var, kt7Var);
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
                int width = mc4Var.getWidth();
                int height2 = mc4Var.getHeight();
                float M4 = width - bm.M(16.0f);
                float f = width;
                float d = a37.d((height - M2) - bm.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = bm.M(22.0f) / d;
                R0();
                L.Z(new ct7(M5, d, getThemedColor(vxb.X5)));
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
        yua yuaVar;
        View backButton;
        et7 et7Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (yuaVar = this.simpleActionBar) == null || (backButton = yuaVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        sm5 sm5Var = this.z0;
        if (sm5Var != null) {
            sm5Var.f(true);
        }
        sm5 sm5Var2 = new sm5(getParentActivity(), 1);
        sm5Var2.q(true);
        sm5Var2.d = 3500L;
        sm5Var2.U = true;
        sm5Var2.e = true;
        sm5Var2.r(12.0f);
        sm5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
        sm5Var2.v(14.0f);
        sm5Var2.g1 = bm.O(16.0f);
        sm5Var2.E = bm.O(7.0f);
        sm5Var2.F = bm.O(6.0f);
        sm5Var2.h1 = bm.O(2.5f);
        sm5Var2.i1 = bm.O(4.0f);
        this.z0 = sm5Var2;
        sm5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, bm.M(8.0f), 0);
        rs1 rs1Var = this.x;
        ft7 ft7Var = this.b[rs1Var != null ? rs1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (et7Var = ft7Var.g) == null) {
            sm5Var2.l(getBaseSimpleGlass().c);
        } else {
            sm5Var2.V0 = et7Var;
            sm5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131747924, null));
        spannableStringBuilder.setSpan(new whc(bm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) fi6.M0(2131747923, null));
        sm5Var2.u(spannableStringBuilder);
        sm5Var2.r0 = new cl7(this, sm5Var2, (byte) 8);
        ((FrameLayout) this.fragmentView).addView(sm5Var2, x2f.e(-1, ov7.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        sm5Var2.p(0.0f, scaleX - sm5Var2.getPaddingLeft());
        sm5Var2.setTranslationY((height - bm.O(1.67f)) + bm.M(4.0f));
        sm5Var2.w();
    }

    public final xm0 U0(boolean z) {
        xm0 xm0Var = new xm0(this.resourceProvider);
        xm0Var.e = new ms7((byte) 0);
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
        if (ij7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) || bu7.b(this.currentAccount) <= 0) {
            return (ij7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || bu7.d(this.currentAccount).isEmpty()) ? 0 : 2;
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
            if (obj instanceof xa7) {
                long B0 = xa7.B0(((xa7) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && bu7.h(this.currentAccount, B0)) {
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
        et7 et7Var;
        if (this.h || this.N) {
            return;
        }
        if (i == 0 || i == 1) {
            rs1 rs1Var = this.x;
            if (rs1Var == null || rs1Var.getCurrentPosition() == i) {
                ft7 ft7Var = this.b[i];
                HashSet hashSet = ft7Var.f;
                if (hashSet.isEmpty() || (et7Var = ft7Var.g) == null || et7Var.getChildCount() == 0) {
                    return;
                }
                et7 et7Var2 = ft7Var.g;
                int round = Math.round(P0(i));
                int height = et7Var2.getHeight() - et7Var2.getPaddingBottom();
                View m = et7Var2.g3.m(0);
                if (m == null || m.getTop() < round - bm.M(1.0f)) {
                    int i2 = -1;
                    if (et7Var2.canScrollVertically(-1)) {
                        for (int i3 = 0; i3 < et7Var2.getChildCount(); i3++) {
                            View childAt = et7Var2.getChildAt(i3);
                            int T = RecyclerView.T(childAt);
                            if (T >= 0 && childAt.getTop() >= round - bm.M(1.0f) && childAt.getBottom() <= bm.M(1.0f) + height && (i2 < 0 || T < i2)) {
                                i2 = T;
                            }
                        }
                        if (i2 >= 0) {
                            HashSet hashSet2 = new HashSet();
                            for (int i4 = 0; i4 < i2; i4++) {
                                zhc G = et7Var2.h3.G(i4);
                                if (G != null) {
                                    Object obj = G.H;
                                    if (obj instanceof xa7) {
                                        String H1 = H1(((xa7) obj).k);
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

    @Override // org.telegram.ui.ActionBar.e, vp6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (!b1(z)) {
            ft7[] ft7VarArr = this.b;
            int length = ft7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    et7 et7Var = ft7VarArr[i].g;
                    if (zs8.B(et7Var) && et7Var.v3) {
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
        ft7 ft7Var = this.b[i];
        if ((i != 2 && !ft7Var.B) || !ft7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !ft7Var.x) {
            return ft7Var.s || !ft7Var.t;
        }
        return false;
    }

    public final void X1(int i) {
        ft7 ft7Var;
        et7 et7Var;
        pu7 pu7Var;
        if (i != 0 || !pu7.f(this.currentAccount) || (et7Var = (ft7Var = this.b[i]).g) == null || et7Var.h3 == null) {
            return;
        }
        int K0 = et7Var.g3.K0();
        int M0 = ft7Var.g.g3.M0();
        if (K0 >= 0) {
            int size = ft7Var.g.h3.E.size();
            while (true) {
                pu7Var = this.o0;
                byte b = 1;
                if (K0 > M0 || K0 >= size) {
                    break;
                }
                zhc G = ft7Var.g.h3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof xa7) {
                        TLRPC.Message message = ((xa7) obj).k;
                        int i2 = pu7Var.a;
                        if (pu7.d(message) && pu7.f(i2) && !pu7Var.l) {
                            nu7.b(i2).c(new ku7(pu7Var, message, b));
                        }
                    }
                }
                K0++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                zhc G2 = ft7Var.g.h3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof xa7) {
                        TLRPC.Message message2 = ((xa7) obj2).k;
                        int i5 = pu7Var.a;
                        if (pu7.d(message2) && pu7.f(i5) && !pu7Var.l) {
                            String g = pu7.g(message2);
                            if (!pu7Var.c.containsKey(g) && !pu7Var.d.containsKey(g)) {
                                nu7.b(i5).c(new ku7(pu7Var, message2, b2));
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
            if (((gt7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            if (((gt7) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }

    public final void Z1(ft7 ft7Var) {
        et7 et7Var = ft7Var.g;
        if (et7Var != null) {
            et7Var.h3.O(true);
        }
        if (ft7Var.g == null || !pu7.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            ft7[] ft7VarArr = this.b;
            if (i >= ft7VarArr.length) {
                i = -1;
                break;
            } else if (ft7VarArr[i] == ft7Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            ft7Var.g.post(new hs7(this, i, b));
        }
    }

    public final boolean a1(int i, xa7 xa7Var) {
        gt7 gt7Var = (gt7) this.W.get(D1(i, xa7Var));
        return (gt7Var != null ? gt7Var.b : this.V.b) > 0.5f;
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
                String M0 = fi6.M0((i2 != 2 || i2 == 3) ? 2131747911 : 2131747935, null);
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
                e09 e09Var = this.I;
                if (z2) {
                    if (e09Var.getVisibility() != 0) {
                        this.I.setAlpha(0.0f);
                        this.I.setScaleX(0.7f);
                        this.I.setScaleY(0.7f);
                        this.I.setTranslationY(bm.M(10.0f));
                    }
                    this.I.setVisibility(0);
                    this.I.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(f73.h).withEndAction(null).start();
                } else {
                    e09Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(bm.M(10.0f)).setDuration(320L).setInterpolator(f73.h).withEndAction(new is7(this, (byte) 18)).start();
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
            String M02 = fi6.M0((i22 != 2 || i22 == 3) ? 2131747911 : 2131747935, null);
            this.J.i(M02, z, true);
            this.J.c(size2, z);
            this.I.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams2.bottomMargin = bm.M(72.0f) + this.H;
            this.I.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            ft7[] ft7VarArr = this.b;
            if (i4 >= ft7VarArr.length) {
                return;
            }
            ft7 ft7Var = ft7VarArr[i4];
            if (ft7Var.g != null && ft7Var.g.getPaddingBottom() != (O0 = O0(i4))) {
                et7 et7Var = ft7Var.g;
                et7Var.setPadding(0, et7Var.getPaddingTop(), 0, O0);
                ViewGroup viewGroup = ft7Var.p;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i4++;
        }
    }

    public final boolean b1(boolean z) {
        et7 et7Var;
        ft7 ft7Var;
        if (fi6.a0 != z) {
            return false;
        }
        boolean z2 = this.O;
        ft7[] ft7VarArr = this.b;
        if (z2) {
            ft7Var = ft7VarArr[2];
        } else {
            rs1 rs1Var = this.x;
            if (rs1Var == null) {
                et7Var = null;
                return zs8.B(et7Var) && et7Var.p3;
            }
            ft7Var = ft7VarArr[rs1Var.getCurrentPosition()];
        }
        et7Var = ft7Var.g;
        if (zs8.B(et7Var)) {
            return false;
        }
    }

    public final void b2(boolean z) {
        fva fvaVar = this.M;
        if (fvaVar != null) {
            fvaVar.setContentDescription(fi6.M0(this.U ? 2131747953 : 2131747950, null));
            db9 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.t0 == null) {
                ab9 ab9Var = new ab9(R.raw.media_shrink, bm.M(24.0f), bm.M(24.0f));
                ab9Var.N(iconView);
                ab9Var.F(true);
                ab9Var.h = true;
                ab9Var.G(0);
                this.t0 = ab9Var;
                ab9 ab9Var2 = new ab9(R.raw.media_enlarge, bm.M(24.0f), bm.M(24.0f));
                ab9Var2.N(iconView);
                ab9Var2.F(true);
                ab9Var2.h = true;
                ab9Var2.G(0);
                this.u0 = ab9Var2;
            }
            ab9 ab9Var3 = this.U ? this.u0 : this.t0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                ab9Var3.stop();
                ab9Var3.J(ab9Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(ab9Var3);
            } else {
                this.t0.I(0);
                this.u0.I(0);
                iconView.setImageDrawable(ab9Var3);
                ab9Var3.start();
            }
        }
    }

    public final /* synthetic */ void c1(et7 et7Var) {
        this.n0 = null;
        if (this.b[1].g != et7Var) {
            return;
        }
        et7Var.h3.O(false);
        et7Var.A0(0);
        et7Var.setTranslationY(bm.M(12.0f));
        et7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(f73.h).withEndAction(null).start();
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
        ft7 ft7Var = this.b[i];
        ht7 ht7Var = ft7Var.k;
        HashSet hashSet = ft7Var.f;
        if (ht7Var == null) {
            return;
        }
        if (!this.N) {
            if (i == 0) {
                if (!hashSet.isEmpty() && ft7Var.g != null && (I02 = I0(0)) > 0) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < I02; i3++) {
                        zhc G = ft7Var.g.h3.G(i3);
                        if (G != null) {
                            Object obj = G.H;
                            if ((obj instanceof xa7) && hashSet.contains(H1(((xa7) obj).k))) {
                                i2++;
                            }
                        }
                    }
                    if (i2 > 0) {
                        str = fi6.M0(2131747942, null);
                    }
                }
            } else if (ft7Var.E) {
                str = fi6.M0(2131747942, null);
            } else if (ft7Var.g != null && (I0 = I0(1)) > 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < I0; i5++) {
                    zhc G2 = ft7Var.g.h3.G(i5);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof xa7) {
                            TLRPC.Message message = ((xa7) obj2).k;
                            if (ft7Var.H != null) {
                                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                                feedPosition.date = message.date;
                                feedPosition.id = message.id;
                                if (!Z0(feedPosition, ft7Var.H)) {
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
                    str = fi6.a0(null, null, 2131747941, Integer.valueOf(i4));
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = ft7Var.n;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    ft7Var.n.setText(str);
                    ht7 ht7Var2 = ft7Var.k;
                    if (ht7Var2.isInLayout()) {
                        ht7Var2.post(new z97(ht7Var2, (byte) 13));
                    }
                }
                ft7Var.k.setContentDescription(str);
            }
            bool = ft7Var.o;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            ft7Var.o = Boolean.valueOf(z2);
            ft7Var.k.animate().cancel();
            ht7 ht7Var3 = ft7Var.k;
            if (z) {
                ht7Var3.setAlpha(z2 ? 1.0f : 0.0f);
                ft7Var.k.setScaleX(z2 ? 1.0f : 0.7f);
                ft7Var.k.setScaleY(z2 ? 1.0f : 0.7f);
                ft7Var.k.setTranslationY(z2 ? 0.0f : -bm.M(10.0f));
                ft7Var.k.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                ht7Var3.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-bm.M(10.0f)).setDuration(320L).setInterpolator(f73.h).withEndAction(new z97(ft7Var, (byte) 15)).start();
                return;
            }
            if (ht7Var3.getVisibility() != 0) {
                ft7Var.k.setAlpha(0.0f);
                ft7Var.k.setScaleX(0.7f);
                ft7Var.k.setScaleY(0.7f);
                ft7Var.k.setTranslationY(-bm.M(10.0f));
            }
            ft7Var.k.setVisibility(0);
            ft7Var.k.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(f73.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = ft7Var.o;
        if (bool == null) {
        }
        ft7Var.o = Boolean.valueOf(z2);
        ft7Var.k.animate().cancel();
        ht7 ht7Var32 = ft7Var.k;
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 11));
        eva D = this.simpleActionBar.D();
        this.T = D;
        byte b2 = 1;
        this.M = D.a(1, this.U ? R.drawable.news_compact : R.drawable.news_expanded);
        b2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(fi6.M0(2131747934, null));
        byte b3 = 5;
        q86 q86Var = new q86(b3, context, this);
        fs7 fs7Var = new fs7(this);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(q86Var, fs7Var);
        int i = vxb.X5;
        xyb.h(i, getResourceProvider(), q86Var);
        this.fragmentView = q86Var;
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        rs1 rs1Var = new rs1((byte) 4, context, this);
        this.x = rs1Var;
        rs1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new ko0((byte) 3, context, this));
        q86Var.addView(this.x, x2f.e(-1, -1, ov7.D1));
        ft7[] ft7VarArr = this.b;
        ft7VarArr[2].g = C0(context, 2);
        ft7VarArr[2].g.setAlpha(0.0f);
        ft7VarArr[2].g.setVisibility(8);
        q86Var.addView(ft7VarArr[2].g, x2f.c(-1.0f, -1));
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        rs1 rs1Var2 = this.x;
        yua yuaVar = this.simpleActionBar;
        rxb rxbVar = this.resourceProvider;
        baseSimpleGlass.n = q86Var;
        baseSimpleGlass.o = rs1Var2;
        baseSimpleGlass.a.c(rs1Var2);
        baseSimpleGlass.l(q86Var, yuaVar, rxbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(U0(false));
        getBaseSimpleGlass().p = new nh0(this, q86Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        zs7 zs7Var = new zs7(this, context);
        this.L = zs7Var;
        zs7Var.setImportantForAccessibility(2);
        q86Var.addView(this.L, q86Var.indexOfChild(this.simpleActionBar), x2f.e(-1, 0, 48));
        am3 am3Var = new am3(context, this.resourceProvider, b2);
        am3Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        am3Var.setPivotX(0.0f);
        am3Var.setPivotY(0.0f);
        String M0 = fi6.M0(2131745476, null);
        n7 n7Var = am3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(fi6.M0(2131745476, null));
        rm0 c = getBaseSimpleGlass().c.c(am3Var, null, false);
        c.q(U0(false));
        am3Var.setupBlurredBackground(c);
        am3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new cu0(this, (byte) 15));
        am3Var.setCloseButtonOnClickListener(new is7(this, b));
        am3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new nm6(this, b3));
        this.E = am3Var;
        q86Var.addView(am3Var, q86Var.indexOfChild(this.L), x2f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        xs7 xs7Var = new xs7(context, this.resourceProvider);
        rm0 c2 = getBaseSimpleGlass().c.c(xs7Var, null, false);
        c2.q(U0(true));
        c2.s(bm.M(18.0f));
        c2.r(bm.M(6.666f));
        xs7Var.setBlurredBackground(c2);
        xs7Var.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
        xs7Var.setDelegate(new t64(this));
        xs7Var.a(0, 0, fi6.M0(2131747949, null));
        xs7Var.a(1, 1, fi6.M0(2131754355, null));
        xs7Var.G.setItemAnimator(null);
        xs7Var.J.f();
        xs7Var.j(1.0f, 0);
        this.y = xs7Var;
        this.simpleActionBar.addView(xs7Var, x2f.e(-2, -2, 1));
        tm0 tm0Var = this.E0;
        if (tm0Var == null) {
            g55 g55Var = new g55();
            this.a = g55Var;
            g55Var.a(getThemedColor(i));
            tm0 tm0Var2 = new tm0(g55Var, g55Var, g55Var);
            this.E0 = tm0Var2;
            tm0Var = tm0Var2;
        }
        e09 e09Var = new e09(context);
        this.I = e09Var;
        rm0 c3 = tm0Var.c(e09Var, new km0(i, this.resourceProvider), false);
        c3.r(bm.M(8.0f));
        c3.s(bm.M(22.0f));
        this.I.setBackground(c3);
        h9f.b(this.I, 0.02f, 1.2f);
        o61 o61Var = new o61(this.resourceProvider, context, true);
        this.J = o61Var;
        o61Var.setUseWrapContent(true);
        this.J.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(fi6.M0(2131747935, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, x2f.e(-2, -1, 17));
        this.I.setOnClickListener(new gs7(this, b));
        q86Var.addView(this.I, x2f.e(-2, 60, 81));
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
        return q86Var;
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
    public final void d1(int i, ft7 ft7Var, Context context, ArrayList arrayList) {
        boolean z;
        qd4 qd4Var;
        qd4 qd4Var2;
        qd4 qd4Var3;
        qd4 qd4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        qd4 qd4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return;
        }
        lt7 h0 = h0(i);
        boolean z4 = h0 != null;
        HashMap hashMap = new HashMap();
        if (h0 != null) {
            ArrayList arrayList2 = h0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                kt7 kt7Var = (kt7) obj;
                if (!kt7Var.j && (str = kt7Var.i) != null) {
                    hashMap.put(str, kt7Var);
                }
            }
        }
        lc4 lc4Var = new lc4();
        lc4Var.a = z4;
        lc4Var.c = lqd.c[0];
        lc4Var.d = false;
        lc4Var.b = (byte) 4;
        boolean z5 = T0(ft7Var) && !X0(i);
        if (i == 1 && z5) {
            int U1 = U1();
            if (U1 == 0) {
                z = z4;
                qd4Var = null;
            } else {
                if (U1 == 1) {
                    qd4Var = new qd4("news_sources", "archive");
                    int max = Math.max(1, bu7.b(this.currentAccount));
                    qd4Var.c = fi6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    md4 md4Var = new md4(new is7(this, (byte) 15), fi6.M0(2131747909, null), true);
                    ArrayList arrayList3 = qd4Var.l;
                    arrayList3.add(md4Var);
                    arrayList3.add(new md4(new is7(this, (byte) 16), fi6.M0(2131747910, null), false));
                    z = z4;
                } else {
                    qd4Var = new qd4("news_sources", "folders");
                    qd4Var.c = fi6.M0(2131747912, null);
                    ArrayList d = bu7.d(this.currentAccount);
                    boolean z6 = this.m0;
                    HashSet hashSet3 = this.j0;
                    if (!z6) {
                        this.m0 = true;
                        hashSet3.clear();
                        if (ij7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(bu7.e(this.currentAccount).b));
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
                        ni7 ni7Var = (ni7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        qd4Var.i.add(new od4(ni7Var.b, String.valueOf(ni7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(ni7Var.a))) {
                            qd4Var.j.add(String.valueOf(ni7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    qd4Var.k = new js7(this, (byte) 5);
                }
                if (this.i0 != 0) {
                    qd4Var.m = new is7(this, (byte) 17);
                }
            }
        } else {
            z = z4;
            qd4Var = null;
        }
        if (qd4Var != null) {
            arrayList.add(pd4.i(qd4Var));
        }
        if (!z5 || i == 2 || (ij7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.w0)) {
            qd4Var2 = null;
        } else {
            boolean z8 = this.w0 ? this.x0 : this.V.b > 0.5f;
            qd4Var2 = new qd4("news_pinch", "hint");
            qd4Var2.c = fi6.M0(z8 ? 2131747938 : 2131747937, null);
            qd4Var2.g = "pinch";
            qd4Var2.f = Boolean.valueOf(!z8);
            qd4Var2.e = new vs7(this, z8);
            qd4Var2.h = new is7(this, (byte) 8);
            if (this.w0) {
                qd4Var2.m = new is7(this, (byte) 10);
            }
        }
        if (qd4Var2 != null && this.y0 < 0) {
            this.y0 = this.U ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(bu7.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!ij7.s1(this.currentAccount).a4.getBoolean("news_tr_answered", false) || this.q0) && (this.q0 || getUserConfig().p()))) {
            qd4Var4 = new qd4("news_translate", !this.p0 ? "ask" : "languages");
            if (this.p0) {
                qd4Var3 = qd4Var2;
                qd4Var4.c = fi6.M0(2131747903, null);
                i0(qd4Var4, this.currentAccount, this.r0);
                qd4Var4.k = new js7(this, (byte) 3);
            } else {
                String l = pu7.l(this.currentAccount);
                String A0 = qdc.A0(qdc.F0(l, null, null, true));
                if (A0 != null) {
                    l = A0;
                }
                qd4Var4.c = fi6.a0(null, null, 2131747905, l);
                qd4Var3 = qd4Var2;
                md4 md4Var2 = new md4(new is7(this, (byte) 11), fi6.M0(2131747902, null), true);
                ArrayList arrayList5 = qd4Var4.l;
                arrayList5.add(md4Var2);
                arrayList5.add(new md4(new is7(this, (byte) 12), fi6.M0(2131747906, null), false));
            }
            if (this.q0) {
                qd4Var4.m = new is7(this, (byte) 13);
            }
        } else {
            qd4Var3 = qd4Var2;
            qd4Var4 = null;
        }
        ArrayList arrayList6 = ft7Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof xa7) {
                xa7 xa7Var = (xa7) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-xa7.B0(xa7Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (qd4Var3 != null && i7 == this.y0) {
                    arrayList.add(pd4.i(qd4Var3));
                    qd4Var3 = null;
                }
                if (qd4Var4 != null && i7 == 3) {
                    arrayList.add(pd4.i(qd4Var4));
                    qd4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.n0;
                    TLRPC.Message message = xa7Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(xa7.B0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(xa7.B0(xa7Var.k));
                            hashSet2 = hashSet5;
                            z3 = z5;
                            qd4Var5 = qd4Var4;
                            Boolean valueOf2 = Boolean.valueOf(bu7.h(this.currentAccount, xa7.B0(xa7Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            z3 = z5;
                            qd4Var5 = qd4Var4;
                        }
                    } else if (hashSet6.contains(Long.valueOf(xa7.B0(message)))) {
                        hashSet2 = hashSet5;
                        z3 = z5;
                        qd4Var5 = qd4Var4;
                    }
                    qd4Var4 = qd4Var5;
                }
                hashSet2 = hashSet5;
                z3 = z5;
                qd4Var5 = qd4Var4;
                ArrayList arrayList8 = (ArrayList) ft7Var.c.get(xa7Var);
                int i9 = vc4.b;
                zhc M = zhc.M(vc4.class);
                M.H = xa7Var;
                M.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                M.d = xa7Var.f1();
                M.C = xa7.B0(xa7Var.k);
                arrayList.add(M);
                i7++;
                kt7 kt7Var2 = (!z || hashMap.isEmpty()) ? null : (kt7) hashMap.get(H1(xa7Var.k));
                if (kt7Var2 != null) {
                    int i10 = ic4.b;
                    zhc M2 = zhc.M(ic4.class);
                    M2.H = kt7Var2;
                    M2.I = lc4Var;
                    M2.d = (int) (-(kt7Var2.a + 1000));
                    arrayList.add(M2);
                }
                qd4Var4 = qd4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = bu7.j(arrayList9);
                    js7 js7Var = new js7(this, (byte) 2);
                    int i11 = nc4.b;
                    zhc M3 = zhc.M(nc4.class);
                    M3.H = new oc4(j, this.d, js7Var);
                    arrayList.add(M3);
                } else if (this.r) {
                    arrayList.add(zhc.e(-2, fi6.M0(2131745691, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (X0(i)) {
            if (ft7Var.q == null) {
                oo4 oo4Var = new oo4(context, this.resourceProvider);
                ft7Var.q = oo4Var;
                oo4Var.setViewType(39);
                z2 = false;
                ft7Var.q.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(zhc.r(ft7Var.q, z2));
        } else if ((i == 2 || (!ft7Var.x && ft7Var.B)) && (ft7Var.s || !ft7Var.t)) {
            arrayList.add(zhc.q(-10, 39));
        } else if (ft7Var.v) {
            ViewGroup viewGroup = ft7Var.p;
            if (viewGroup == null) {
                viewGroup = i == 2 ? B0(context) : A0(context, ft7Var.r);
                ft7Var.p = viewGroup;
            }
            arrayList.add(zhc.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !ft7Var.s && ft7Var.t) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((zhc) obj4).H instanceof xa7) {
                    }
                }
                ViewGroup viewGroup2 = ft7Var.p;
                if (viewGroup2 == null) {
                    viewGroup2 = A0(context, ft7Var.r);
                    ft7Var.p = viewGroup2;
                }
                zhc zhcVar = new zhc(-1);
                zhcVar.c = viewGroup2;
                zhcVar.A = -2;
                arrayList.add(zhcVar);
            }
            if (!ft7Var.s && ft7Var.t) {
                if (!arrayList.isEmpty()) {
                    i2 = ft7Var.u ? 2 : 2;
                }
                if (ft7Var.p == null) {
                    ft7Var.p = i == i2 ? B0(context) : A0(context, ft7Var.r);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(zhc.r(ft7Var.p, true));
                } else {
                    ((zhc) o40.h(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = ft7Var.p;
                    zhc zhcVar2 = new zhc(-1);
                    zhcVar2.c = viewGroup3;
                    zhcVar2.A = -2;
                    arrayList.add(zhcVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((zhc) o40.h(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((zhc) obj5).H;
                if (obj6 instanceof xa7) {
                    hashSet7.add(pu7.g(((xa7) obj6).k));
                }
            }
            pu7 pu7Var = this.o0;
            HashSet hashSet8 = pu7Var.e;
            ArrayList arrayList10 = pu7Var.g;
            int i14 = pu7Var.a;
            String l2 = pu7.l(i14);
            ArrayList arrayList11 = pu7Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(pu7.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(pu7.a(message2, l2));
                    int i15 = pu7Var.k;
                    String str2 = message2.message;
                    pu7Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                pu7Var.k = 0;
                z97 z97Var = pu7Var.j;
                if (z97Var != null) {
                    bm.r(z97Var);
                    pu7Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                lu7 lu7Var = (lu7) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = lu7Var.a;
                    hashSet = lu7Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = lu7Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(pu7.g((TLRPC.Message) lu7Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    lu7Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(lu7Var.d, true);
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
    @Override // kv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        et7 et7Var;
        et7 et7Var2;
        TL_feed.FeedPosition feedPosition;
        if (i == ov7.Q) {
            t1(1, true);
            return;
        }
        int i7 = ov7.R;
        ft7[] ft7VarArr = this.b;
        if (i == i7) {
            Z1(ft7VarArr[0]);
            Z1(ft7VarArr[1]);
            q0();
            boolean z = bu7.e(this.currentAccount).c;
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
        if (i == ov7.S) {
            TL_update.TL_updateReadFeed tL_updateReadFeed = (TL_update.TL_updateReadFeed) objArr[0];
            if (tL_updateReadFeed.filter_id != 0 || (feedPosition = tL_updateReadFeed.max_position) == null) {
                return;
            }
            ft7 ft7Var = ft7VarArr[1];
            if (Z0(feedPosition, ft7Var.H)) {
                ft7Var.H = tL_updateReadFeed.max_position;
                wl7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new cj7(messagesStorage, ft7Var.G, ft7Var.H, (byte) 5));
                c2(1, true);
                return;
            }
            return;
        }
        if (i == ov7.r) {
            if (ij7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = bu7.b(this.currentAccount);
            if (b != this.v0) {
                this.v0 = b;
                Z1(ft7VarArr[1]);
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
        ft7 ft7Var2 = ft7VarArr[1];
        boolean z2 = ft7Var2.t;
        ArrayList arrayList = ft7Var2.a;
        if (!z2) {
            return;
        }
        if (ft7Var2.s && ft7Var2.x) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (et7Var2 = ft7Var2.g) == null || et7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = ft7Var2.g.g3.K0();
            View m = i3 >= 0 ? ft7Var2.g.g3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - ft7Var2.g.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((xa7) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && k0(ft7Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && ft7Var2.H == null) {
                            ft7Var2.f.add(H1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (et7Var = ft7Var2.g) == null) {
                        Z1(ft7Var2);
                    } else {
                        et7Var.h3.O(false);
                        if (i3 >= 0) {
                            ft7Var2.g.g3.g1(i3 + size3, i4);
                        }
                        f2();
                        c2(1, true);
                    }
                    Y1(ft7Var2);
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
    public final void e1(int i, ft7 ft7Var, zhc zhcVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof mc4) {
            mc4 mc4Var = (mc4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = mc4Var.Q;
            jc4 jc4Var = mc4Var.S;
            float f4 = jc4Var.i;
            jc4 jc4Var2 = mc4Var.T;
            float U1 = bm.U1(f4, jc4Var2.i, f3);
            float U12 = bm.U1(jc4Var.j, jc4Var2.j, f3);
            RectF rectF = mc4Var.y;
            rectF.set(U1 - bm.M(8.0f), U12 - bm.M(16.0f), U1 + mc4Var.b0 + bm.M(8.0f), U12 + bm.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && mc4Var.K.b != 4) {
                mc4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!mc4Var.a() || mc4Var.K.b != 3 || !mc4Var.h0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = jc4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        mc4.l(f3, rectF, jc4Var.e[i3], rectFArr[i3]);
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
                S1(mc4Var);
                return;
            }
            if (i2 == 1) {
                ek5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            kt7 ad = mc4Var.getAd();
            if (ad != null) {
                A1(ad);
                return;
            }
            return;
        }
        Object obj = zhcVar.H;
        int i4 = -1;
        if (!(obj instanceof xa7)) {
            int i5 = zhcVar.d;
            if (i5 == -1) {
                t1(i, ft7Var.y);
                return;
            } else {
                if (i5 == -2) {
                    s1();
                    return;
                }
                return;
            }
        }
        xa7 xa7Var = (xa7) obj;
        cd4 cd4Var = view instanceof cd4 ? (cd4) view : null;
        if (cd4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            tc4 tc4Var = cd4Var.K;
            if (cd4Var.d0 >= 1.0f && tc4Var.getVisibility() == 0 && floatValue4 >= tc4Var.getTop() && floatValue4 <= tc4Var.getBottom()) {
                float scrollX = (floatValue3 + tc4Var.getScrollX()) - cd4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = cd4Var.G0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + cd4Var.H0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(cd4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = be4.f((xa7) arrayList.get(i4));
            xa7 message = cd4Var.getMessage();
            ee4 G0 = f5 != null ? G0(i, message, "open_media", f5) : null;
            xa7 xa7Var2 = (xa7) arrayList.get(0);
            PhotoViewer.r0().T1(null, this, null);
            if (!PhotoViewer.r0().n1(arrayList, i4, xa7.B0(xa7Var2.k), 0L, 0L, new ws7(this, i, message)) || G0 == null) {
                return;
            }
            s0(G0, true, null);
            return;
        }
        if (cd4Var != null && cd4Var.d0 > 0.5f && cd4Var.U && cd4Var.C0 > cd4Var.D0 && cd4Var.e0 < 1.0f) {
            if (cd4Var.getParent() instanceof View) {
                View view2 = (View) cd4Var.getParent();
                float showMoreBottom = cd4Var.getShowMoreBottom() + cd4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String D1 = D1(i, xa7Var);
            HashMap hashMap = this.X;
            gt7 gt7Var = (gt7) hashMap.get(D1);
            if (gt7Var == null || gt7Var.b < 1.0f) {
                I1(G0(i, xa7Var, "expand", null));
            }
            if (gt7Var == null) {
                gt7Var = new gt7(this, 0.0f, 0.0f);
                hashMap.put(D1, gt7Var);
            }
            gt7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = xa7.B0(xa7Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", xa7Var.f1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            w0(i, xa7Var);
            gw1 gw1Var = new gw1(bundle);
            gw1Var.Db = xa7Var;
            this.b0.b();
            F1(gw1Var, i, xa7Var);
            presentFragment(gw1Var);
        }
    }

    public final void e2(int i) {
        ft7 ft7Var;
        String str;
        ft7 ft7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        et7 et7Var = ft7Var2.g;
        int i2 = 0;
        while (et7Var != null && i2 < et7Var.getChildCount()) {
            View childAt = et7Var.getChildAt(i2);
            if (childAt instanceof cd4) {
                cd4 cd4Var = (cd4) childAt;
                if (cd4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    xa7 message = cd4Var.getMessage();
                    float y = childAt.getY() + et7Var.getTranslationY();
                    ce4 ce4Var = (ce4) ft7Var2.d.get(H1(message.k));
                    long B0 = xa7.B0(message.k);
                    Integer num = (Integer) ft7Var2.e.get(H1(message.k));
                    int intValue = num != null ? num.intValue() : message.f1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = et7Var.getPaddingTop();
                    ft7Var = ft7Var2;
                    float height2 = et7Var.getHeight() - Math.max(et7Var.getPaddingBottom(), this.P);
                    if (ce4Var == null) {
                        ce4Var = F0;
                    }
                    xa7 message2 = cd4Var.getMessage();
                    if (a1(i, message2)) {
                        gt7 gt7Var = (gt7) this.X.get(D1(i, message2));
                        str = (!cd4Var.U || cd4Var.C0 <= cd4Var.D0 || (gt7Var != null && gt7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    de4 a = awe.a(B0, intValue, j, y, height, paddingTop, height2, new ce4(ce4Var.a, ce4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    ft7Var2 = ft7Var;
                }
            }
            ft7Var = ft7Var2;
            i2++;
            ft7Var2 = ft7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0319  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean f1(final int i, zhc zhcVar, View view) {
        final xa7 xa7Var;
        q06 q06Var;
        final int i2;
        boolean z;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final jt7 jt7Var = this;
        final byte b = 1;
        final byte b2 = 0;
        if (view instanceof mc4) {
            jt7Var.S1((mc4) view);
        } else {
            Object obj = zhcVar.H;
            if (!(obj instanceof xa7) || !(view instanceof cd4)) {
                return Boolean.FALSE;
            }
            cd4 cd4Var = (cd4) view;
            final xa7 xa7Var2 = (xa7) obj;
            ArrayList arrayList = (ArrayList) zhcVar.I;
            gt7 gt7Var = (gt7) jt7Var.W.get(D1(i, xa7Var2));
            if (gt7Var == null) {
                gt7Var = jt7Var.V;
            }
            if (!gt7Var.b() && jt7Var.fragmentView != null) {
                boolean z2 = i != 1;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(xa7Var2));
                }
                final ArrayList arrayList2 = arrayList;
                if (jt7Var.a1(i, xa7Var2)) {
                    final q06 K = q06.K(jt7Var, cd4Var);
                    if (z2) {
                        final byte b3 = 0;
                        Runnable runnable = new Runnable(jt7Var) { // from class: os7
                            public final /* synthetic */ jt7 b;

                            {
                                this.b = jt7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                xa7 xa7Var3 = xa7Var2;
                                int i4 = i;
                                q06 q06Var2 = K;
                                jt7 jt7Var2 = this.b;
                                jt7Var2.getClass();
                                switch (b4) {
                                    case 0:
                                        q06Var2.v();
                                        jt7Var2.O1(i4, xa7Var3, true);
                                        break;
                                    default:
                                        q06Var2.B = true;
                                        q06Var2.v();
                                        jt7Var2.O1(i4, xa7Var3, false);
                                        break;
                                }
                            }
                        };
                        final byte b4 = 1;
                        jt7Var = this;
                        Runnable runnable2 = new Runnable(jt7Var) { // from class: os7
                            public final /* synthetic */ jt7 b;

                            {
                                this.b = jt7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                xa7 xa7Var3 = xa7Var2;
                                int i4 = i;
                                q06 q06Var2 = K;
                                jt7 jt7Var2 = this.b;
                                jt7Var2.getClass();
                                switch (b42) {
                                    case 0:
                                        q06Var2.v();
                                        jt7Var2.O1(i4, xa7Var3, true);
                                        break;
                                    default:
                                        q06Var2.B = true;
                                        q06Var2.v();
                                        jt7Var2.O1(i4, xa7Var3, false);
                                        break;
                                }
                            }
                        };
                        q06Var = K;
                        i2 = i;
                        xa7Var = xa7Var2;
                        q06Var.q(jt7Var.H0(22, runnable, runnable2));
                        q06Var.k();
                    } else {
                        xa7Var = xa7Var2;
                        q06Var = K;
                        i2 = i;
                    }
                    final String F02 = jt7Var.F0(i2, xa7Var);
                    if (F02 != null) {
                        boolean[] zArr = new boolean[1];
                        q06Var.b(R.drawable.msg_block2, fi6.a0(null, null, zArr[0] ? 2131751316 : 2131751315, qdc.F0(F02, zArr, null, true)), new Runnable(jt7Var) { // from class: ps7
                            public final /* synthetic */ jt7 b;

                            {
                                this.b = jt7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b2;
                                String str2 = F02;
                                jt7 jt7Var2 = this.b;
                                switch (b5) {
                                    case 0:
                                        jt7Var2.E0(str2);
                                        break;
                                    default:
                                        jt7Var2.E0(str2);
                                        break;
                                }
                            }
                        }, false);
                        q06Var.H();
                    }
                    final byte b5 = 0;
                    q06Var.b(R.drawable.msg_share, fi6.M0(2131745093, null), new Runnable(jt7Var) { // from class: qs7
                        public final /* synthetic */ jt7 b;

                        {
                            this.b = jt7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b5) {
                                case 0:
                                    this.b.M0(i2, xa7Var, arrayList2);
                                    break;
                                default:
                                    this.b.M0(i2, xa7Var, arrayList2);
                                    break;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    jt7Var.fragmentView.getLocationInWindow(iArr);
                    int N0 = jt7Var.N0() + iArr[1];
                    int M = bm.M(72.0f) + ((jt7Var.fragmentView.getRootView().getHeight() - iArr[1]) - jt7Var.fragmentView.getHeight()) + jt7Var.H;
                    float M2 = (r2 - bm.M(16.0f)) / cd4Var.getWidth();
                    float M3 = bm.M(22.0f) / M2;
                    q06Var.Z(new ct7(M3, M2, jt7Var.getThemedColor(vxb.X5)));
                    q06Var.C = bm.M(22.0f);
                    z = true;
                    q06Var.y = true;
                    q06Var.z = true;
                    q06Var.D = 0.5f;
                    q06Var.l = (int) M3;
                    q06Var.k = 0;
                    q06Var.u = true;
                    q06Var.v = true;
                    q06Var.S = true;
                    q06Var.b0 = M2;
                    q06Var.c0 = true;
                    q06Var.a0 = true;
                    q06Var.W = N0;
                    q06Var.X = M;
                    q06Var.o0 = true;
                    q06Var.g0 = true;
                    q06Var.c0();
                } else if (jt7Var.getParentActivity() != null) {
                    Point point = bm.q;
                    if (point.x <= point.y) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", -xa7.B0(xa7Var2.k));
                        bundle2.putInt("message_id", xa7Var2.f1());
                        if (jt7Var.getMessagesController().C(bundle2, jt7Var, null, null)) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, jt7Var.resourceProvider, jt7Var.getParentActivity());
                            if (z2) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(jt7Var.H0(12, new Runnable(jt7Var) { // from class: us7
                                    public final /* synthetic */ jt7 b;

                                    {
                                        this.b = jt7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b2;
                                        xa7 xa7Var3 = xa7Var2;
                                        int i4 = i;
                                        jt7 jt7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                jt7Var2.finishPreviewFragment();
                                                jt7Var2.O1(i4, xa7Var3, true);
                                                break;
                                            default:
                                                jt7Var2.finishPreviewFragment();
                                                jt7Var2.O1(i4, xa7Var3, false);
                                                break;
                                        }
                                    }
                                }, new Runnable(jt7Var) { // from class: us7
                                    public final /* synthetic */ jt7 b;

                                    {
                                        this.b = jt7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b;
                                        xa7 xa7Var3 = xa7Var2;
                                        int i4 = i;
                                        jt7 jt7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                jt7Var2.finishPreviewFragment();
                                                jt7Var2.O1(i4, xa7Var3, true);
                                                break;
                                            default:
                                                jt7Var2.finishPreviewFragment();
                                                jt7Var2.O1(i4, xa7Var3, false);
                                                break;
                                        }
                                    }
                                }), x2f.o(-1, 64));
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(jt7Var.getParentActivity(), jt7Var.resourceProvider), x2f.o(-1, 8));
                            }
                            final String F03 = jt7Var.F0(i, xa7Var2);
                            if (F03 != null) {
                                boolean z3 = !z2;
                                boolean[] zArr2 = new boolean[1];
                                String a0 = fi6.a0(null, null, zArr2[0] ? 2131751316 : 2131751315, qdc.F0(F03, zArr2, null, true));
                                Runnable runnable3 = new Runnable(jt7Var) { // from class: ps7
                                    public final /* synthetic */ jt7 b;

                                    {
                                        this.b = jt7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b;
                                        String str2 = F03;
                                        jt7 jt7Var2 = this.b;
                                        switch (b52) {
                                            case 0:
                                                jt7Var2.E0(str2);
                                                break;
                                            default:
                                                jt7Var2.E0(str2);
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
                            G1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z2 && F03 == null, true, R.drawable.msg_share, fi6.M0(i3, str), new Runnable(this) { // from class: qs7
                                public final /* synthetic */ jt7 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (b6) {
                                        case 0:
                                            this.b.M0(i, xa7Var2, arrayList2);
                                            break;
                                        default:
                                            this.b.M0(i, xa7Var2, arrayList2);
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
                                    wbVar.setForeground(new ColorDrawable(hp2.o(getThemedColor(vxb.X5), 100)));
                                    this.C0.setImportantForAccessibility(2);
                                    this.C0.setOnClickListener(new gs7(this, (byte) 1));
                                    ((FrameLayout) this.fragmentView).addView(this.C0, x2f.c(-1.0f, -1));
                                }
                                int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(getThemedColor(vxb.X5));
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.scale(0.11111111f, 0.11111111f);
                                this.C0.setVisibility(8);
                                this.fragmentView.draw(canvas);
                                Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / ov7.J2));
                                this.C0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                                this.C0.setAlpha(0.0f);
                                this.C0.setVisibility(0);
                                this.C0.bringToFront();
                                Q1(false);
                            }
                            w0(i, xa7Var2);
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
                if (view.getParent() instanceof et7) {
                    et7 et7Var = (et7) view.getParent();
                    et7Var.D3 = z;
                    et7Var.E3 = false;
                    et7Var.H0();
                    if (et7Var.getParent() != null) {
                        et7Var.getParent().requestDisallowInterceptTouchEvent(z);
                    }
                }
                return Boolean.TRUE;
            }
        }
        z = true;
        if (view.getParent() instanceof et7) {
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
        xs7 xs7Var = this.y;
        if (xs7Var != null) {
            xs7Var.setAlpha(f2);
        }
        eva evaVar = this.T;
        if (evaVar != null) {
            evaVar.setAlpha(f2);
            this.T.setVisibility(f2 > 0.0f ? 0 : 4);
            yua yuaVar = this.simpleActionBar;
            if (yuaVar != null) {
                yuaVar.setMenuPillAlpha(f2);
            }
        }
        yua yuaVar2 = this.simpleActionBar;
        View backButton = yuaVar2 != null ? yuaVar2.getBackButton() : null;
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
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new zr7(this, tL_feed_setInterestCategories, b)), this.classGuid);
            return;
        }
        if (this.i0 == 0) {
            if (this.n0 == null) {
                this.n0 = V1();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = bu7.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((ni7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.j0);
            hashSet3.retainAll(hashSet2);
            bu7.n(this.currentAccount, hashSet2, hashSet3);
            this.i0 = (byte) 2;
            Z1(this.b[1]);
            a2(true);
            bu7.l(this.currentAccount, new js7(this, b));
        }
    }

    public final lt7 h0(int i) {
        if (i < 0) {
            return null;
        }
        lt7[] lt7VarArr = this.s0;
        if (i >= lt7VarArr.length) {
            return null;
        }
        if (lt7VarArr[i] == null) {
            lt7VarArr[i] = new lt7(this.currentAccount, i == 0);
        }
        return lt7VarArr[i];
    }

    public final void h1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        ft7[] ft7VarArr = this.b;
        if (!z) {
            this.r = true;
            Z1(ft7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        bu7 e = bu7.e(i);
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
        Z1(ft7VarArr[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d6, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i1(TLObject tLObject, ft7 ft7Var, int i, String str, boolean z) {
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z2;
        et7 et7Var;
        ys7 ys7Var;
        et7 et7Var2;
        et7 et7Var3;
        ArrayList<TL_feed.FeedItem> arrayList;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            bu7.a(this.currentAccount, bu7.p((TL_feed.FeedMessages) tLObject));
        }
        ft7Var.s = false;
        ArrayList arrayList2 = ft7Var.a;
        if (ft7Var.w) {
            ft7Var.w = false;
            t1(i, true);
            return;
        }
        if (i == 2 && !str.equals(this.R)) {
            if (TextUtils.isEmpty(this.R) || this.S != null) {
                Z1(ft7Var);
                return;
            } else {
                t1(i, true);
                return;
            }
        }
        boolean z3 = z || !ft7Var.t;
        ft7Var.t = true;
        ft7Var.x = false;
        if (z && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
            arrayList2.clear();
            ft7Var.b.clear();
            ft7Var.c.clear();
            ft7Var.d.clear();
            ft7Var.e.clear();
            ft7Var.p = null;
            ft7Var.r = Utilities.b.nextInt(3);
            ft7Var.G = null;
            ft7Var.u = false;
            ft7Var.J.clear();
            lt7 h0 = h0(i);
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
                    r0(ft7Var, Collections.singletonList(tL_feedItemMessage.message), new ce4(valueOf, i6, "preview"));
                    if (k0(ft7Var, tL_feedItemMessage.message, -1)) {
                        i3++;
                    }
                } else if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                    ArrayList<TLRPC.Message> arrayList4 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                    if (arrayList4 != null) {
                        i6++;
                        r0(ft7Var, arrayList4, new ce4(valueOf, i6, "preview"));
                    }
                    TLRPC.Message B1 = B1(arrayList4);
                    if (k0(ft7Var, B1, -1)) {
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
                                k0(ft7Var, message2, -1);
                            }
                            arrayList3 = arrayList5;
                            arrayList4 = arrayList6;
                        }
                    }
                } else {
                    arrayList = arrayList3;
                    if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i == 0 && !this.s && !S0(ft7Var)) {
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
            if (feedPosition != null && Z0(feedPosition, ft7Var.H)) {
                ft7Var.H = tL_feedMessages.read_max_position;
            }
            i2 = tL_feedMessages.messages.size();
            ArrayList<TLRPC.Message> arrayList7 = tL_feedMessages.messages;
            int size3 = arrayList7.size();
            int i8 = 0;
            i3 = 0;
            while (i8 < size3) {
                TLRPC.Message message3 = arrayList7.get(i8);
                i8++;
                if (k0(ft7Var, message3, -1)) {
                    i3++;
                }
            }
            TL_feed.FeedPosition feedPosition2 = tL_feedMessages.min_position;
            if (feedPosition2 != null) {
                ft7Var.G = feedPosition2;
            } else if (!tL_feedMessages.messages.isEmpty()) {
                TLRPC.Message message4 = (TLRPC.Message) o40.h(1, tL_feedMessages.messages);
                TL_feed.FeedPosition feedPosition3 = new TL_feed.FeedPosition();
                ft7Var.G = feedPosition3;
                feedPosition3.date = message4.date;
                feedPosition3.peer = message4.peer_id;
                feedPosition3.id = message4.id;
            }
        } else {
            if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                ft7Var.v = true;
            }
            i2 = 0;
            i3 = 0;
        }
        if (!ft7Var.v) {
            if (i != 2) {
                if (i == 0) {
                }
                ft7Var.u = r1;
                if (i != 0 || i == 1) {
                    K1(i);
                }
            }
            boolean z4 = true;
            ft7Var.u = z4;
            if (i != 0) {
            }
            K1(i);
        }
        boolean z5 = z3 & ((ft7Var.v || ft7Var.g == null) ? false : true);
        if (z5) {
            i4 = 0;
            ft7Var.g.h3.O(false);
        } else {
            i4 = 0;
            Z1(ft7Var);
        }
        if (z && !ft7Var.v && (et7Var3 = ft7Var.g) != null) {
            et7Var3.A0(i4);
        }
        if (z5 && (et7Var2 = ft7Var.g) != null) {
            et7Var2.getViewTreeObserver().addOnPreDrawListener(new jb(et7Var2, (byte) 6));
            et7Var2.invalidate();
        }
        if (!z || (ys7Var = ft7Var.i) == null) {
            b = 0;
        } else {
            b = 0;
            ys7Var.setRefreshing(false);
        }
        if (i == 1 && (et7Var = ft7Var.g) != null) {
            et7Var.post(new rs7(this, ft7Var, b));
        }
        if (i == 0) {
            if (z && !this.f && !S0(ft7Var)) {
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
        et7 et7Var4 = ft7Var.g;
        if (et7Var4 != null) {
            et7Var4.post(new hs7(this, i, (byte) 3));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // vp6
    public final k55 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(ft7 ft7Var, xa7 xa7Var, int i) {
        TLRPC.Message message = xa7Var.k;
        byte b = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = xa7.B0(message) + ":" + message.id;
            HashSet hashSet = ft7Var.b;
            ArrayList arrayList = ft7Var.a;
            if (hashSet.add(str)) {
                if (ft7Var == this.b[2]) {
                    xa7Var.O5(this.R, true);
                }
                HashMap hashMap = ft7Var.e;
                String H1 = H1(message);
                int i2 = message.id;
                Integer num = (Integer) hashMap.get(H1);
                if (num == null || i2 < num.intValue()) {
                    hashMap.put(H1, Integer.valueOf(i2));
                }
                if (message.grouped_id != 0) {
                    long B0 = xa7.B0(xa7Var.k);
                    long j = xa7Var.k.grouped_id;
                    int i3 = 0;
                    while (true) {
                        IdentityHashMap identityHashMap = ft7Var.c;
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i3);
                        if (obj instanceof xa7) {
                            xa7 xa7Var2 = (xa7) obj;
                            TLRPC.Message message2 = xa7Var2.k;
                            if (message2.grouped_id == j && xa7.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(xa7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = go4.t(xa7Var2);
                                }
                                arrayList2.add(xa7Var);
                                Collections.sort(arrayList2, new ks7(b));
                                if (!TextUtils.isEmpty(xa7Var2.k.message) || TextUtils.isEmpty(xa7Var.k.message)) {
                                    xa7Var = xa7Var2;
                                } else {
                                    identityHashMap.remove(xa7Var2);
                                    arrayList.set(i3, xa7Var);
                                }
                                identityHashMap.put(xa7Var, arrayList2);
                                return true;
                            }
                        }
                        i3++;
                    }
                }
                if (i < 0) {
                    arrayList.add(xa7Var);
                    return true;
                }
                arrayList.add(i, xa7Var);
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ void j1(TLObject tLObject, ft7 ft7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        et7 et7Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            bu7.a(this.currentAccount, bu7.p((TL_feed.FeedMessages) tLObject));
        }
        ft7Var.C = false;
        HashSet hashSet = ft7Var.f;
        ArrayList arrayList2 = ft7Var.a;
        if (ft7Var.s && ft7Var.x) {
            return;
        }
        boolean T0 = T0(ft7Var);
        if (T0 && (et7Var = ft7Var.g) != null) {
            if (et7Var.getChildCount() > 0) {
                i2 = ft7Var.g.g3.K0();
                View m = i2 >= 0 ? ft7Var.g.g3.m(i2) : null;
                if (m != null) {
                    i3 = m.getTop() - ft7Var.g.getPaddingTop();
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
                if (feedPosition != null && Z0(feedPosition, ft7Var.H)) {
                    ft7Var.H = tL_feedMessages.read_max_position;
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
                        if (ft7Var.b.contains(xa7.B0(message2) + ":" + message2.id)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (T0 && !z && tL_feedMessages.messages.size() >= 30) {
                    ft7Var.E = true;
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
                    if (k0(ft7Var, message4, i5)) {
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
                if (T0 && ft7Var.H == null) {
                    hashSet.addAll(arrayList4);
                }
                Y1(ft7Var);
                K1(1);
                et7 et7Var2 = ft7Var.g;
                if (et7Var2 != null) {
                    et7Var2.h3.O(false);
                    if (T0 && i2 >= 0) {
                        ft7Var.g.g3.g1(i2 + i5, i3);
                    }
                    ft7Var.g.post(new is7(this, (byte) 6));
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
                    r0(ft7Var, Collections.singletonList(message5), new ce4(valueOf, i8, "preview"));
                    int size5 = arrayList.size();
                    if (k0(ft7Var, message5, i7)) {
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
                            r0(ft7Var, arrayList9, new ce4(valueOf, i8, "preview"));
                        }
                        TLRPC.Message B1 = B1(arrayList9);
                        int size6 = arrayList.size();
                        if (k0(ft7Var, B1, i7)) {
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
                                    k0(ft7Var, message7, i7);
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
                Y1(ft7Var);
                K1(0);
                et7 et7Var3 = ft7Var.g;
                if (et7Var3 != null) {
                    et7Var3.h3.O(false);
                    if (T0 && i2 >= 0) {
                        ft7Var.g.g3.g1(i2 + i7, i3);
                    }
                    ft7Var.g.post(new is7(this, (byte) 5));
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

    public final boolean k0(ft7 ft7Var, TLRPC.Message message, int i) {
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            if (!ft7Var.b.contains(xa7.B0(message) + ":" + message.id)) {
                return j0(ft7Var, new xa7(this.currentAccount, message, false, false), i);
            }
        }
        return false;
    }

    public final /* synthetic */ dd4 k1(Context context, boolean z) {
        return new dd4(this.resourceProvider, context, !z);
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
            TL_feed.TL_interestCategories f = bu7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                bu7.e(i).r(i);
            }
            this.s = true;
            ft7[] ft7VarArr = this.b;
            for (int size = ft7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (ft7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    ft7VarArr[0].a.remove(size);
                }
            }
            Z1(ft7VarArr[0]);
            e41 Q = m41.b0(this).Q(R.raw.contact_check, 36, fi6.M0(2131747943, null));
            i31 i31Var = Q.e;
            Q.l = true;
            i31Var.pillStyle = true;
            i31Var.f();
            if (i31Var instanceof l31) {
                int themedColor = getThemedColor(vxb.qj);
                ((l31) i31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            c4c.x(null, 2131747944, m41.b0(this), null);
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
        if (!ij7.s1(i).a4.getBoolean("news_src_archive_answered", false)) {
            ij7.s1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        bu7 e = bu7.e(i);
        e.a = z;
        e.q(i);
        if (U1() != 2) {
            this.i0 = (byte) 1;
        }
        this.m0 = false;
        Z1(this.b[1]);
        bu7.l(this.currentAccount, new js7(this, b));
    }

    public final void m1() {
        ek5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void n0(boolean z) {
        if (this.q0) {
            return;
        }
        if (z) {
            bu7.o(this.currentAccount, this.r0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!ij7.s1(i).a4.getBoolean("news_tr_answered", false)) {
            ij7.s1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        bu7 e = bu7.e(i);
        e.d = z;
        e.q(i);
        this.q0 = true;
        Z1(this.b[0]);
        a2(true);
        if (z) {
            bu7.k(this.currentAccount, new js7(this, b));
        } else {
            bm.g3(new is7(this, (byte) 3), 420L);
        }
        q0();
    }

    public final void n1(q06 q06Var, kt7 kt7Var) {
        q06Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = kt7Var.b;
            m41 b0 = m41.b0(this);
            rxb rxbVar = this.resourceProvider;
            is7 is7Var = new is7(this, (byte) 7);
            ts7 ts7Var = new ts7(this, kt7Var, (byte) 3);
            int i2 = lk9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new j75(parentActivity, rxbVar, 0L, bArr, ts7Var, b0, is7Var, i));
        }
    }

    public final void o0(int i) {
        View m;
        float V0;
        bt7 bt7Var = this.Y[i];
        et7 et7Var = this.b[i].g;
        if (bt7Var == null || et7Var == null || (m = et7Var.g3.m(bt7Var.e)) == null) {
            return;
        }
        boolean z = bt7Var.h;
        gt7 gt7Var = this.V;
        if (z) {
            float V02 = V0(m, -1.0f);
            float f = bt7Var.i - (bt7Var.j * V02);
            float f2 = bt7Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (gt7Var.a - f2) / (1.0f - f2)));
            float f3 = bt7Var.n;
            float f4 = 1.0f - max;
            V0 = f3 - (Math.max(0.0f, f3 - bt7Var.l) * f4);
            float f5 = bt7Var.o;
            float max2 = (Math.max(0.0f, bt7Var.m - f5) * f4) + f5;
            if (f + V02 > max2) {
                f = max2 - V02;
            }
            if (f >= V0) {
                V0 = f;
            }
        } else {
            if (!bt7Var.d) {
                bt7Var.b = Math.round(r2) - ((bt7Var.f + bt7Var.g) - (V0(m, gt7Var.b) / 2.0f));
                bt7Var.d = true;
            }
            V0 = ((bt7Var.f + bt7Var.g) - (V0(m, -1.0f) / 2.0f)) + bt7Var.b;
        }
        bt7Var.a = V0;
        bt7Var.c = true;
        et7Var.g3.g1(bt7Var.e, Math.round(V0) - et7Var.getPaddingTop());
    }

    public final /* synthetic */ void o1() {
        if (this.q0) {
            return;
        }
        this.p0 = true;
        HashSet hashSet = this.r0;
        hashSet.clear();
        HashSet g = bu7.g(this.currentAccount);
        if (g == null) {
            g = bu7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(pu7.l(this.currentAccount));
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
        dr5 dr5Var = this.parentLayout;
        if (dr5Var == null || !((ActionBarLayout) dr5Var).v()) {
            W0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, ov7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, ov7.R);
        getNotificationCenter().b(this, ov7.S);
        getNotificationCenter().b(this, ov7.r);
        boolean z = bu7.e(this.currentAccount).c;
        this.f0 = z ? 1 : 0;
        byte b2 = 3;
        if (!z || z) {
            tl4[] tl4VarArr = this.D0;
            if (tl4VarArr[z ? 1 : 0] == null) {
                ft7 ft7Var = this.b[z ? 1 : 0];
                if (!ft7Var.A && !ft7Var.B) {
                    int i2 = this.currentAccount;
                    tl4 tl4Var = new tl4();
                    wl7 a0 = wl7.a0(i2);
                    a0.a.b(new tc5((Object) a0, z ? 1 : 0, (Object) new sr0(i2, tl4Var, b2), (byte) 15));
                    tl4VarArr[z ? 1 : 0] = tl4Var;
                }
            }
        }
        if (pu7.f(this.currentAccount)) {
            Utilities.e.b(new cp3((byte) 20));
        }
        r1();
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new nx0(i3, b2));
        while (true) {
            ae4[] ae4VarArr = this.Z;
            if (i >= ae4VarArr.length) {
                break;
            }
            ae4VarArr[i] = new ae4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        bm.g3(this.a0, 100L);
        String i4 = be4.i(this.currentAccount);
        if (i4 != null) {
            be4.e.postRunnable(new ix2(i4, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.A0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((it7) it.next()).b);
        }
        hashMap.clear();
        W0();
        this.h = true;
        bm.r(this.a0);
        ke4 ke4Var = this.b0;
        ke4Var.e &= ke4Var.d;
        ke4Var.b();
        for (ae4 ae4Var : this.Z) {
            ae4Var.a.b(false);
            ae4Var.a();
        }
        jza jzaVar = this.V.c;
        if (jzaVar != null) {
            jzaVar.d();
        }
        Iterator it2 = this.W.values().iterator();
        while (it2.hasNext()) {
            jza jzaVar2 = ((gt7) it2.next()).c;
            if (jzaVar2 != null) {
                jzaVar2.d();
            }
        }
        Iterator it3 = this.X.values().iterator();
        while (it3.hasNext()) {
            jza jzaVar3 = ((gt7) it3.next()).c;
            if (jzaVar3 != null) {
                jzaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        is7 is7Var = this.S;
        if (is7Var != null) {
            bm.r(is7Var);
        }
        getNotificationCenter().n(this, ov7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ov7.R);
        getNotificationCenter().n(this, ov7.S);
        getNotificationCenter().n(this, ov7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (ft7 ft7Var : this.b) {
            rs7 rs7Var = ft7Var.I;
            if (rs7Var != null) {
                bm.r(rs7Var);
                ft7Var.I.run();
            }
            ft7Var.g = null;
            ft7Var.h = null;
            ft7Var.i = null;
            ft7Var.j = null;
            ft7Var.k = null;
            ft7Var.l = null;
            ft7Var.m = null;
            ft7Var.n = null;
            ft7Var.o = null;
            ft7Var.p = null;
            ft7Var.q = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        rs1 rs1Var;
        super.onResume();
        dr5 dr5Var = this.parentLayout;
        if (dr5Var == null || !((ActionBarLayout) dr5Var).v()) {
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
            g55 g55Var = this.a;
            if (g55Var != null) {
                g55Var.a(getThemedColor(vxb.X5));
            }
            am3 am3Var = this.E;
            if (am3Var != null) {
                am3Var.updateColors();
            }
            getThemedColor(vxb.h6);
            for (int i = 0; i < 2; i++) {
                ft7 ft7Var = this.b[i];
                int i2 = vxb.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = ft7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = ft7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = ft7Var.l;
                if (linearLayout != null) {
                    int M = bm.M(19.0f);
                    int themedColor2 = getThemedColor(vxb.xi);
                    int p1 = vxb.p1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(vxb.g0(M, M, M, M, themedColor2, p1, p1));
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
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

    @Override // bcd
    public final void p(edd eddVar) {
        int i = eddVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        a2(false);
    }

    public final void p0(int i, tl4 tl4Var) {
        if (this.h) {
            return;
        }
        ft7 ft7Var = this.b[i];
        ft7Var.A = false;
        ft7Var.B = true;
        rl7 rl7Var = (rl7) tl4Var.b;
        if (rl7Var == null || ((ArrayList) tl4Var.c) == null || !ft7Var.a.isEmpty() || ((ArrayList) tl4Var.c).isEmpty()) {
            if (!ft7Var.t) {
                t1(i, false);
                return;
            } else {
                if (ft7Var.D) {
                    w1(i);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = (ArrayList) tl4Var.c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            j0(ft7Var, (xa7) obj, -1);
        }
        ft7Var.G = rl7Var.d;
        ft7Var.H = rl7Var.e;
        ft7Var.t = true;
        et7 et7Var = ft7Var.g;
        if (et7Var != null) {
            et7Var.h3.O(false);
            ft7Var.g.post(new hs7(this, i, (byte) 4));
        }
        w1(i);
    }

    public final void p1(String str) {
        if (str.equals(pu7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.r0;
        if (equals) {
            k5f.b(this, sd4.P, pu7.l(this.currentAccount), new HashSet(hashSet), null, new js7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        Z1(this.b[0]);
        a2(true);
    }

    public final void q0() {
        for (ft7 ft7Var : this.b) {
            if (ft7Var.g != null) {
                for (int i = 0; i < ft7Var.g.getChildCount(); i++) {
                    View childAt = ft7Var.g.getChildAt(i);
                    if (childAt instanceof cd4) {
                        ((cd4) childAt).D(true);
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
        if (this.h || ij7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        ij7 messagesController = getMessagesController();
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

    public final void s0(ee4 ee4Var, boolean z, String str) {
        this.b0.a(ee4Var, z, PhotoViewer.C0() && PhotoViewer.r0().V0());
        be4.c(this.currentAccount, ee4Var, str);
    }

    public final void s1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new ns7(this, (byte) 0)), this.classGuid);
    }

    public final void t0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().p1(arrayList, arrayList2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        ys7 ys7Var;
        ft7 ft7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (ft7Var.s) {
            ft7Var.w |= z;
            return;
        }
        if (z || !ft7Var.u) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.R)) {
                    return;
                }
                if (!z && (this.S != null || !ft7Var.t)) {
                    return;
                }
            }
            String str = this.R;
            ft7Var.x = z;
            ft7Var.y = z;
            if (z) {
                ft7Var.f.clear();
                ft7Var.E = false;
                if (i == 0 || i == 1) {
                    ft7Var.F = System.currentTimeMillis();
                    c2(i, true);
                }
            } else if (!ft7Var.t && (i == 0 || i == 1)) {
                ft7Var.F = System.currentTimeMillis();
            }
            if (z && (ys7Var = ft7Var.i) != null) {
                ys7Var.setRefreshing(true);
            }
            ft7Var.s = true;
            ft7Var.v = false;
            Z1(ft7Var);
            if (z) {
                J1(i);
            }
            if (i == 0 || i == 2) {
                TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                tL_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tL_feed_getForYou2.query = str;
                }
                tL_feed_getForYou2.refresh = i == 0 && z && ft7Var.z;
                ft7Var.z = false;
                tL_feed_getForYou = tL_feed_getForYou2;
            } else {
                TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                tL_feed_getFeed.limit = 30;
                tL_feed_getFeed.offset_position = z ? null : ft7Var.G;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new xg7(this, ft7Var, i, str, z)), this.classGuid);
        }
    }

    public final void u0(int i) {
        this.B0[i] = -1;
        ft7 ft7Var = this.b[i];
        Iterator it = this.A0.entrySet().iterator();
        while (it.hasNext()) {
            it7 it7Var = (it7) ((Map.Entry) it.next()).getValue();
            if (it7Var.c == i) {
                ArrayList arrayList = ft7Var.a;
                xa7 xa7Var = it7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == xa7Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(it7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void u1(int i) {
        if (i == 0 || i == 1) {
            ft7 ft7Var = this.b[i];
            if (ft7Var.A || ft7Var.B || this.h) {
                return;
            }
            ft7Var.A = true;
            tl4[] tl4VarArr = this.D0;
            tl4 tl4Var = tl4VarArr[i];
            tl4VarArr[i] = null;
            if (tl4Var == null) {
                int i2 = this.currentAccount;
                tl4Var = new tl4();
                wl7 a0 = wl7.a0(i2);
                a0.a.b(new tc5((Object) a0, i, (Object) new sr0(i2, (Object) tl4Var, (byte) 3), (byte) 15));
            }
            if (tl4Var.a) {
                p0(i, tl4Var);
            } else {
                tl4Var.d = new tc5((Object) this, i, (Object) tl4Var, (byte) 18);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // vp6
    public final void v() {
        int currentPosition;
        if (this.O) {
            currentPosition = 2;
        } else {
            rs1 rs1Var = this.x;
            currentPosition = rs1Var != null ? rs1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            ft7[] ft7VarArr = this.b;
            if (ft7VarArr[currentPosition].g != null) {
                if (currentPosition == 1 && ft7VarArr[1].E) {
                    z1(1);
                } else {
                    L1(currentPosition);
                }
            }
        }
    }

    public final bt7 v0(int i) {
        int T;
        et7 et7Var = this.b[i].g;
        if (et7Var == null || et7Var.getChildCount() == 0 || !et7Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (et7Var.getHeight() - et7Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < et7Var.getChildCount(); i2++) {
            View childAt = et7Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (T = RecyclerView.T(childAt)) != -1) {
                bt7 bt7Var = new bt7();
                bt7Var.e = T;
                bt7Var.f = height;
                bt7Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return bt7Var;
            }
        }
        return null;
    }

    public final void v1(ft7 ft7Var) {
        et7 et7Var;
        int i;
        int i2;
        if (this.h || (et7Var = ft7Var.g) == null) {
            return;
        }
        int K0 = et7Var.g3.K0();
        int M0 = ft7Var.g.g3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                zhc G = ft7Var.g.h3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof xa7) {
                        TLRPC.Message message2 = ((xa7) obj).k;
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
                if (Z0(feedPosition, ft7Var.H)) {
                    ft7Var.H = feedPosition;
                    wl7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new cj7(messagesStorage, ft7Var.G, ft7Var.H, (byte) 5));
                    byte b = 1;
                    c2(1, true);
                    rs7 rs7Var = ft7Var.I;
                    if (rs7Var != null) {
                        bm.r(rs7Var);
                    }
                    rs7 rs7Var2 = new rs7(this, ft7Var, b);
                    ft7Var.I = rs7Var2;
                    bm.g3(rs7Var2, 500L);
                }
            }
        }
    }

    public final void w0(int i, xa7 xa7Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        pu7 pu7Var = this.o0;
        if (i != 0 || xa7Var == null || pu7Var.k(xa7Var.k) != 2 || (j = pu7Var.j(xa7Var.k)) == null || "?".equals(j)) {
            return;
        }
        afc afcVar = getMessagesController().l4;
        String l = pu7.l(this.currentAccount);
        afcVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (xa7Var == null) {
            str = null;
        } else {
            str = xa7.B0(xa7Var.k) + "_" + xa7Var.f1();
        }
        a37.u(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((xa7Var == null || xa7Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(xa7Var != null ? xa7Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(xa7Var == null ? 0 : xa7Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (xa7Var == null || xa7Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = xa7Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long B0 = xa7.B0(xa7Var.k);
        tec tecVar = new tec();
        tecVar.a = message.edit_date;
        tecVar.b = j;
        tecVar.c = l;
        tecVar.d = message.translatedText;
        synchronized (afcVar.w) {
            afcVar.w.put(B0 + "_" + message.id, tecVar);
        }
        Log.d("NEWSTR", "premium=" + afcVar.getUserConfig().p() + " chatTr=" + afcVar.r() + " avail=" + afcVar.v(B0) + " hasSetting=" + afcVar.a.indexOfKey(B0) + " hidden=" + afcVar.z(B0) + " restricted=" + afcVar.w(j) + " chatTo=" + afcVar.m(B0));
        if (!afcVar.getUserConfig().p() || !afcVar.r() || !afcVar.v(B0) || afcVar.a.indexOfKey(B0) >= 0 || afcVar.z(B0) || afcVar.w(j)) {
            return;
        }
        synchronized (afcVar) {
            afcVar.b.add(Long.valueOf(B0));
            afcVar.e.put(Long.valueOf(B0), j);
            if (!l.equals(afcVar.m(B0))) {
                afcVar.d.put(Long.valueOf(B0), l);
            }
            afcVar.a.put(B0, Boolean.TRUE);
        }
        afcVar.I();
        ArrayList arrayList = (ArrayList) afcVar.n.U.f(B0);
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                xa7 xa7Var2 = (xa7) obj;
                if (xa7Var2 != null && afcVar.a(xa7Var2.k) && xa7Var2.k6(false)) {
                    ov7.f(afcVar.currentAccount).k(2, 0);
                }
            }
        }
        ov7.f(afcVar.currentAccount).k(ov7.R1, Long.valueOf(B0), Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (this.h) {
            return;
        }
        if (i == 0 || i == 1) {
            ft7[] ft7VarArr = this.b;
            ft7 ft7Var = ft7VarArr[i];
            if (!ft7Var.B) {
                ft7Var.D = true;
                return;
            }
            if (!T0(ft7Var)) {
                ft7Var.D = false;
                ft7Var.F = System.currentTimeMillis();
                return;
            }
            if (ft7Var.s || ft7Var.C) {
                ft7Var.D = false;
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (i == 0) {
                long j = ft7Var.F;
                if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                    ft7Var.D = false;
                    return;
                }
            }
            ft7Var.D = false;
            ft7Var.F = currentTimeMillis;
            if (this.h) {
                return;
            }
            if (i == 0 || i == 1) {
                ft7 ft7Var2 = ft7VarArr[i];
                if (ft7Var2.C || ft7Var2.s) {
                    return;
                }
                ft7Var2.C = true;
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new th7(this, ft7Var2, i)), this.classGuid);
            }
        }
    }

    public final void x0() {
        int i = this.w;
        int i2 = doa.S0;
        if (i != i2) {
            this.w = i2;
            for (ft7 ft7Var : this.b) {
                et7 et7Var = ft7Var.g;
                if (et7Var != null) {
                    et7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < ft7Var.g.getChildCount(); i3++) {
                        View childAt = ft7Var.g.getChildAt(i3);
                        if (childAt instanceof cd4) {
                            cd4 cd4Var = (cd4) childAt;
                            if (cd4Var.F0 != doa.S0) {
                                xa7 xa7Var = cd4Var.Q;
                                if (xa7Var != null) {
                                    cd4Var.x(xa7Var, cd4Var.R);
                                } else {
                                    cd4Var.a();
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
        gt7 gt7Var = this.V;
        if (gt7Var.b()) {
            return;
        }
        Iterator it = this.W.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            gt7 gt7Var2 = (gt7) it.next();
            if (gt7Var2.b()) {
                z = true;
            } else if (gt7Var2.b == gt7Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            z |= ((gt7) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.Y, (Object) null);
        ft7[] ft7VarArr = this.b;
        for (ft7 ft7Var : ft7VarArr) {
            et7 et7Var = ft7Var.g;
            if (zs8.B(et7Var)) {
                int i = et7.G3;
                et7Var.S1();
            }
        }
        for (int i2 = 0; i2 < ft7VarArr.length; i2++) {
            E1(i2);
            C1(i2);
        }
    }

    public final void y0() {
        am3 am3Var = this.E;
        if (am3Var == null || !this.N) {
            return;
        }
        am3Var.post(new z97(am3Var, (byte) 16));
        this.E.r.getText().clear();
        bm.w1(this.E.r);
        this.E.r.clearFocus();
        this.E.setCloseButtonVisible(false);
        R1(false);
    }

    public final void y1() {
        int i = 0;
        while (true) {
            ft7[] ft7VarArr = this.b;
            if (i >= ft7VarArr.length) {
                return;
            }
            et7 et7Var = ft7VarArr[i].g;
            if (et7Var != null) {
                for (int i2 = 0; i2 < et7Var.getChildCount(); i2++) {
                    View childAt = et7Var.getChildAt(i2);
                    if (childAt instanceof cd4) {
                        ((cd4) childAt).B();
                    } else if (childAt instanceof mc4) {
                        ((mc4) childAt).p();
                    }
                }
                o0(i);
            }
            i++;
        }
    }

    public final void z0(String str) {
        if (bm.g(str)) {
            m41.b0(this).i(fi6.M0(2131743750, null)).j();
        }
    }

    public final void z1(int i) {
        if (i == 0 || i == 1) {
            ft7 ft7Var = this.b[i];
            if (i == 1 && ft7Var.E) {
                ft7Var.E = false;
                c2(1, true);
                t1(1, true);
            } else {
                ft7Var.f.clear();
                c2(i, true);
                L1(i);
            }
        }
    }

    @Override // bcd
    public final void x() {
    }
}

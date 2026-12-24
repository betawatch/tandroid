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
import java.lang.ref.WeakReference;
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
import org.telegram.tlgen.TLMethod_feed_getFeed;
import org.telegram.tlgen.TLMethod_feed_getForYou;
import org.telegram.tlgen.TLMethod_feed_getInterestCategories;
import org.telegram.tlgen.TLMethod_feed_getSettings;
import org.telegram.tlgen.TLMethod_feed_getSponsoredMessages;
import org.telegram.tlgen.TLMethod_feed_setInterestCategories;
import org.telegram.tlgen.TLMethod_messages_clickSponsoredMessage;
import org.telegram.tlgen.TLMethod_messages_reportSponsoredMessage;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class su7 extends e implements pq6, tw7, xfd {
    public static final ce4 G0 = new ce4(null, 0, null);
    public int A0;
    public in5 B0;
    public final HashMap C0;
    public final int[] D0;
    public am3 E;
    public wb E0;
    public float F;
    public sm0 F0;
    public ValueAnimator G;
    public int H;
    public y19 I;
    public l61 J;
    public Boolean K;
    public iu7 L;
    public kxa M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public qt7 S;
    public jxa T;
    public boolean U;
    public final pu7 V;
    public final HashMap W;
    public final HashMap X;
    public final ku7[] Y;
    public final ae4[] Z;
    public u55 a;
    public final qt7 a0;
    public final ou7[] b;
    public final ke4 b0;
    public final ArrayList c;
    public String c0;
    public final HashSet d;
    public boolean d0;
    public final HashSet e;
    public int e0;
    public boolean f;
    public long f0;
    public boolean g0;
    public boolean h;
    public int h0;
    public boolean i0;
    public boolean j0;
    public byte k0;
    public final HashSet l0;
    public final HashSet m0;
    public boolean n;
    public int n0;
    public boolean o0;
    public HashSet p0;
    public final yv7 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public boolean s0;
    public final HashSet t0;
    public final uu7[] u0;
    public cd9 v0;
    public int w;
    public cd9 w0;
    public ks1 x;
    public int x0;
    public gu7 y;
    public boolean y0;
    public boolean z0;

    public su7() {
        super(null);
        byte b = 0;
        this.b = new ou7[]{new ou7(), new ou7(), new ou7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = hqa.T0;
        this.R = "";
        boolean z = pk7.e1().getBoolean("news_expanded", false);
        this.U = z;
        float f = z ? 1.0f : 0.0f;
        this.V = new pu7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new ku7[3];
        this.Z = new ae4[3];
        this.a0 = new qt7(this, (byte) 12);
        this.b0 = new ke4(new xu3((byte) 22), new vd4(be4.i(this.currentAccount), b));
        this.e0 = -1;
        this.l0 = new HashSet();
        this.m0 = new HashSet();
        this.n0 = 1;
        this.q0 = new yv7(this.currentAccount, new rt7(this, (byte) 5));
        this.t0 = new HashSet();
        this.u0 = new uu7[2];
        this.x0 = -1;
        this.A0 = -1;
        this.C0 = new HashMap();
        this.D0 = new int[]{-1, -1, -1};
    }

    public static String B1(int i, fc7 fc7Var) {
        return i + "_" + fc7.E0(fc7Var.k) + "_" + fc7Var.i1();
    }

    public static String F1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(fc7.E0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String G1(ou7 ou7Var, int i) {
        ArrayList arrayList = ou7Var.a;
        HashSet hashSet = ou7Var.b;
        fc7 fc7Var = (fc7) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) ou7Var.c.remove(fc7Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                fc7 fc7Var2 = (fc7) obj;
                if (fc7Var2 != null && fc7Var2.k != null) {
                    hashSet.remove(fc7.E0(fc7Var2.k) + ":" + fc7Var2.k.id);
                }
            }
        } else {
            hashSet.remove(fc7.E0(fc7Var.k) + ":" + fc7Var.k.id);
        }
        String F1 = F1(fc7Var.k);
        ou7Var.d.remove(F1);
        ou7Var.e.remove(F1);
        return F1;
    }

    public static boolean P0(ou7 ou7Var) {
        ArrayList arrayList = ou7Var.a;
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

    public static boolean Q0(ou7 ou7Var) {
        ArrayList arrayList = ou7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof fc7) {
                return true;
            }
        }
        return false;
    }

    public static float S0(View view, float f) {
        int height;
        if (view instanceof cd4) {
            cd4 cd4Var = (cd4) view;
            if (f < 0.0f) {
                f = cd4Var.getProgress();
            }
            height = bm.Y1(Math.max(0.0f, Math.min(1.0f, f)), cd4Var.h0, cd4Var.i0);
        } else {
            if (view instanceof mc4) {
                mc4 mc4Var = (mc4) view;
                if (f < 0.0f) {
                    f = mc4Var.getProgress();
                }
                return (1.0f - mc4Var.g0) * bm.Y1(Math.max(0.0f, Math.min(1.0f, f)), mc4Var.S.p, mc4Var.T.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static boolean W0(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
        int i;
        int i2;
        if (feedPosition2 == null || (i = feedPosition.date) > (i2 = feedPosition2.date)) {
            return true;
        }
        return i == i2 && feedPosition.id > feedPosition2.id;
    }

    public static void Y1(ou7 ou7Var) {
        ArrayList arrayList = ou7Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof fc7) && (i2 = i2 + 1) > 300) {
                G1(ou7Var, i);
                i--;
            }
            i++;
        }
    }

    public static void h0(qd4 qd4Var, int i, HashSet hashSet) {
        ArrayList arrayList = qd4Var.i;
        String l = yv7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = yv7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = bic.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = yv7.i(((shc) obj).a);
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
            String H0 = qgc.H0(str3);
            if (H0 == null) {
                H0 = str3;
            }
            arrayList.add(new od4(H0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                qd4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131747858, null).concat(" ￼"));
        gp2 gp2Var = new gp2(R.drawable.news_chevron_down, 2);
        gp2Var.c(bm.M(12.0f));
        spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new od4(spannableStringBuilder, "more", null));
    }

    public static void j0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(a73.h).withEndAction(z ? null : new hb7(viewGroup, (byte) 14)).start();
    }

    public static void p0(ou7 ou7Var, List list, ce4 ce4Var) {
        HashMap hashMap = ou7Var.d;
        if (ce4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(F1(message))) {
                    hashMap.put(F1(message), ce4Var);
                }
            }
        }
    }

    public final cj2 A0(Context context) {
        fd9 fd9Var = new fd9(context);
        fd9Var.f(R.raw.utyan_empty, xw7.N1, xw7.N1, null);
        fd9Var.d();
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131745390, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        r1c.X(textView, p0c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(wi6.M0(2131745397, null));
        textView2.setTextSize(14.0f);
        r1c.X(textView2, p0c.s6, getResourceProvider());
        textView2.setGravity(17);
        cj2 cj2Var = new cj2(context, textView, textView2, fd9Var);
        cj2Var.setOrientation(1);
        cj2Var.setGravity(17);
        cj2Var.setPadding(bm.M(24.0f), bm.M(12.0f), bm.M(24.0f), bm.M(12.0f));
        cj2Var.addView(fd9Var, o6f.t(xw7.N1, xw7.N1, 1, 0, 0, 0, 16));
        cj2Var.addView(textView, o6f.o(-1, -2));
        cj2Var.addView(textView2, o6f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return cj2Var;
    }

    public final void A1(int i) {
        nu7 nu7Var;
        int height;
        int i2;
        int i3;
        uu7 uu7Var;
        View view;
        Integer num;
        uu7 g0 = g0(i);
        ou7 ou7Var = this.b[i];
        if (g0 != null) {
            ArrayList arrayList = g0.d;
            ArrayList arrayList2 = g0.c;
            if (this.h) {
                return;
            }
            nu7 nu7Var2 = ou7Var.h;
            HashMap hashMap = ou7Var.L;
            if (nu7Var2 == null || !ou7Var.u) {
                return;
            }
            if ((ou7Var.t && ou7Var.y) || ou7Var.w || V0() || (height = (nu7Var = ou7Var.h).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < nu7Var.getChildCount(); i4++) {
                View childAt = nu7Var.getChildAt(i4);
                if (childAt instanceof cd4) {
                    cd4 cd4Var = (cd4) childAt;
                    if (cd4Var.getMessage() != null) {
                        String F1 = F1(cd4Var.getMessage().k);
                        hashMap2.put(F1, childAt);
                        hashMap.put(F1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = ou7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof fc7) {
                    arrayList3.add(F1(((fc7) obj).k));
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
                tu7 tu7Var = arrayList.isEmpty() ? null : (tu7) o40.h(i6, arrayList);
                int indexOf = tu7Var == null ? -1 : arrayList3.indexOf(tu7Var.i);
                if (tu7Var == null) {
                    i2 = i6;
                    i3 = g0.e;
                } else {
                    if (indexOf < 0) {
                        break;
                    }
                    i2 = i6;
                    i3 = g0.f;
                }
                int i9 = i3 + indexOf;
                int size4 = (tu7Var == null || !ou7Var.v) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    uu7Var = g0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && tu7Var != null) {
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
                    if (i10 >= i9 && (tu7Var == null || f2 >= (height << 1))) {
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
                    g0 = uu7Var;
                }
                i10 = -1;
                if (i10 < 0 && tu7Var == null && ou7Var.v) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                tu7 tu7Var2 = (tu7) arrayList2.remove(0);
                tu7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(tu7Var2);
                i6 = i2;
                i8 = i6;
                g0 = uu7Var;
            }
            i2 = i6;
            if (i8 != 0) {
                Z1(ou7Var);
            }
            tu7 tu7Var3 = arrayList.isEmpty() ? null : (tu7) o40.h(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (tu7Var3 == null || (arrayList3.indexOf(tu7Var3.i) <= i7 && !ou7Var.v)) {
                    I1(i);
                }
            }
        }
    }

    @Override // pq6
    public final y55 B() {
        return getBaseSimpleGlass().f();
    }

    public final nu7 B0(Context context, int i) {
        ou7 ou7Var = this.b[i];
        nu7 nu7Var = new nu7(this, context, i, new f((Object) this, i, (Object) ou7Var, (Object) context, (byte) 7), new wf((Object) this, i, (Object) ou7Var, (byte) 10), new qh((Object) this, i, (byte) 14));
        nu7Var.setClipToPadding(false);
        nu7Var.setPadding(0, K0(), 0, L0(i));
        nu7Var.l(new ju7(this, i, nu7Var, ou7Var));
        this.glassEngine.b(nu7Var);
        return nu7Var;
    }

    public final void C0(Context context, int i) {
        ou7 ou7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        qu7 qu7Var = new qu7(context);
        sm0 sm0Var = this.F0;
        sm0 sm0Var2 = sm0Var;
        if (sm0Var == null) {
            u55 u55Var = new u55();
            this.a = u55Var;
            u55Var.a(getThemedColor(p0c.X5));
            sm0 sm0Var3 = new sm0(u55Var, u55Var, u55Var);
            this.F0 = sm0Var3;
            sm0Var2 = sm0Var3;
        }
        qm0 c = sm0Var2.c(qu7Var, new jm0(p0c.X5, this.resourceProvider), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        qu7Var.setBackground(c);
        qu7Var.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), bm.M(11.0f));
        cdf.b(qu7Var, 0.02f, 1.2f);
        int i2 = p0c.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = bm.M(19.0f);
        int themedColor2 = getThemedColor(p0c.xi);
        int p1 = p0c.p1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(p0c.h0(M, M, M, M, themedColor2, p1, p1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, o6f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(wi6.M0(2131747893, null));
        linearLayout.addView(textView, o6f.t(-2, -2, 16, 5, 0, 0, 0));
        qu7Var.addView(linearLayout, o6f.e(-2, -1, 17));
        qu7Var.setOnClickListener(new w0(this, i, (byte) 14));
        qu7Var.setVisibility(4);
        qu7Var.setAlpha(0.0f);
        frameLayout.addView(qu7Var, o6f.e(-2, -1, 17));
        ou7Var.k = frameLayout;
        ou7Var.l = qu7Var;
        ou7Var.m = linearLayout;
        ou7Var.n = imageView;
        ou7Var.o = textView;
        ou7Var.p = Boolean.FALSE;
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
    public final void C1(int i) {
        jmc jmcVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<fc7> arrayList;
        TLRPC.PhotoSize y;
        ad4 ad4Var;
        if (this.h || i < 0) {
            return;
        }
        ou7[] ou7VarArr = this.b;
        if (i < ou7VarArr.length) {
            ou7 ou7Var = ou7VarArr[i];
            nu7 nu7Var = ou7Var.h;
            ArrayList arrayList2 = ou7Var.a;
            if (nu7Var == null || (jmcVar = nu7Var.g3) == null || arrayList2.isEmpty() || (M0 = nu7Var.f3.M0()) < 0) {
                return;
            }
            int[] iArr = this.D0;
            if (M0 != iArr[i]) {
                iArr[i] = M0;
                while (true) {
                    z = false;
                    if (M0 < 0) {
                        break;
                    }
                    ykc G = jmcVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof fc7) {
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
                    if (obj2 instanceof fc7) {
                        i4++;
                        fc7 fc7Var = (fc7) obj2;
                        ArrayList arrayList3 = (ArrayList) ou7Var.c.get(fc7Var);
                        pu7 pu7Var = (pu7) this.W.get(B1(i, fc7Var));
                        if (pu7Var == null) {
                            pu7Var = this.V;
                        }
                        boolean z2 = pu7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(fc7Var);
                        ?? r9 = z;
                        for (fc7 fc7Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = cd4.S0;
                                int b1 = z2 ? bm.b1(z) : bm.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = cd4.s(fc7Var2);
                                ou7 ou7Var2 = ou7Var;
                                if (s != null) {
                                    TLRPC.PhotoSize y2 = uf4.y(s.sizes, b1, z3, null, true);
                                    if (y2 != null && y2.location != null) {
                                        ad4Var = new ad4(gu5.i(y2, s), y2);
                                    }
                                    ad4Var = null;
                                } else {
                                    TLRPC.Document I0 = fc7Var2.I0();
                                    if (I0 != null && (y = uf4.y(I0.thumbs, b1, z3, null, true)) != null && y.location != null) {
                                        ad4Var = new ad4(gu5.c(y, I0), y);
                                    }
                                    ad4Var = null;
                                }
                                if (ad4Var == null) {
                                    ou7Var = ou7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = ad4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String t = uf4.t(null, photoSize);
                                    if (!TextUtils.isEmpty(t)) {
                                        HashMap hashMap = this.C0;
                                        if (!hashMap.containsKey(t)) {
                                            fileLoader.getClass();
                                            if (!uf4.M(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(t, new ru7(fc7Var, photoSize, i));
                                                fileLoader.Y(ad4Var.a, fc7Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    ou7Var = ou7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    ou7Var = ou7Var;
                    z = false;
                }
            }
        }
    }

    public final void D0(String str) {
        HashSet g = kv7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            kv7.o(this.currentAccount, g);
            kv7.k(this.currentAccount, null);
        }
        n0();
        boolean[] zArr = new boolean[1];
        j41.b0(this).K(R.raw.msg_translate, qgc.A0(bm.W2(wi6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, qgc.G0(str, zArr, null)))), wi6.M0(2131745079, null), new qt7(this, (byte) 13)).j();
    }

    public final void D1(zv1 zv1Var, int i, fc7 fc7Var) {
        ee4 F0 = F0(i, fc7Var, "open_post", null);
        ce4 ce4Var = F0.f;
        if (ce4Var != null) {
            zv1Var.Mb = new yz0(ce4Var, new int[]{F0.d}, fc7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        zv1Var.Nb = F0;
    }

    public final String E0(int i, fc7 fc7Var) {
        String j;
        if (i == 0 && fc7Var != null && yv7.f(this.currentAccount)) {
            TLRPC.Message message = fc7Var.k;
            yv7 yv7Var = this.q0;
            if (yv7Var.k(message) != 0 && (j = yv7Var.j(fc7Var.k)) != null && !"?".equals(j) && qgc.G0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 E1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(xw7.p2);
        c8Var.setOnClickListener(new sy5(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    @Override // pq6
    public final void F() {
        v0();
        ks1 ks1Var = this.x;
        if (ks1Var != null) {
            t1(ks1Var.getCurrentPosition());
        }
    }

    public final ee4 F0(int i, fc7 fc7Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-fc7.E0(fc7Var.k)));
        long E0 = fc7.E0(fc7Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        ou7[] ou7VarArr = this.b;
        Integer num = (Integer) ou7VarArr[i].e.get(F1(fc7Var.k));
        return new ee4(E0, j, num != null ? num.intValue() : fc7Var.i1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (ce4) ou7VarArr[i].d.get(F1(fc7Var.k)), be4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout G0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(bm.M(220.0f));
        linearLayout.setMinimumHeight(bm.M(64.0f));
        int themedColor = getThemedColor(p0c.z8);
        int themedColor2 = getThemedColor(p0c.y8);
        int themedColor3 = getThemedColor(p0c.C5);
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
            linearLayout2.addView(imageView, o6f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(wi6.M0(z ? 2131747898 : 2131747891, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, o6f.t(-2, -2, 1, 0, 3, 0, 0));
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
            linearLayout2.setOnClickListener(new vy2(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, o6f.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void H0() {
        if (pk7.u1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        pk7.u1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.y0 = true;
        this.z0 = this.V.b > 0.5f;
        ou7[] ou7VarArr = this.b;
        Z1(ou7VarArr[0]);
        Z1(ou7VarArr[1]);
    }

    public final void H1(ee4 ee4Var) {
        this.b0.b();
        String i = be4.i(this.currentAccount);
        if (i != null) {
            be4.e.postRunnable(new ud4(i, ee4Var, (byte) 0));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r0.equals(r4.e) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int I0() {
        if (!this.N) {
            ks1 ks1Var = this.x;
            int currentPosition = ks1Var != null ? ks1Var.getCurrentPosition() : 0;
            if (currentPosition == 0) {
                if (!this.f) {
                    if (P0(this.b[0]) && !this.c.isEmpty()) {
                        HashSet hashSet = this.d;
                        if (!hashSet.isEmpty()) {
                        }
                    }
                    if (this.r0 && !this.s0) {
                        return 3;
                    }
                }
                return 1;
            }
            if (currentPosition == 1 && this.k0 == 0 && this.o0 && U1() == 2 && !this.l0.equals(this.m0)) {
                return 2;
            }
        }
        return 0;
    }

    public final void I1(int i) {
        uu7 g0 = g0(i);
        if (g0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        pt7 pt7Var = new pt7(this, i, (byte) 1);
        if (g0.g || g0.h || !g0.c.isEmpty()) {
            return;
        }
        g0.g = true;
        TLMethod_feed_getSponsoredMessages tLMethod_feed_getSponsoredMessages = new TLMethod_feed_getSponsoredMessages();
        tLMethod_feed_getSponsoredMessages.for_you = g0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(g0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tLMethod_feed_getSponsoredMessages, new tc((byte) 0), new ji7(g0, pt7Var, (byte) 2));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void J0(int i, fc7 fc7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-fc7.E0(fc7Var.k)));
        if (TextUtils.isEmpty(bf2.K(M0, false))) {
            sb = null;
        } else {
            String K = bf2.K(getMessagesController().M0(Long.valueOf(-fc7.E0(fc7Var.k))), false);
            String l = o40.l(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder m = o40.m(l, "c/");
                m.append(-fc7.E0(fc7Var.k));
                m.append("/");
                m.append(fc7Var.i1());
                sb = m.toString();
            } else {
                StringBuilder p = vu8.p(l, K, "/");
                p.append(fc7Var.i1());
                sb = p.toString();
            }
        }
        tpa tpaVar = new tpa(getParentActivity(), arrayList, null, bf2.V(M0), sb, false, this.resourceProvider);
        tpaVar.j2 = new kq((Object) this, i, (Object) fc7Var, (byte) 11);
        showDialog(tpaVar);
    }

    public final void J1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            ou7 ou7Var = this.b[i];
            en7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = ou7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof fc7) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    fc7 fc7Var = (fc7) obj;
                    ArrayList arrayList3 = (ArrayList) ou7Var.c.get(fc7Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = fc7Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            fc7 fc7Var2 = (fc7) obj2;
                            if (fc7Var2 != null && (message = fc7Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            TL_feed.FeedPosition feedPosition = ou7Var.I;
            TL_feed.FeedPosition feedPosition2 = ou7Var.J;
            messagesStorage.getClass();
            messagesStorage.a.b(new ef7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) feedPosition, (Object) feedPosition2, (byte) 23));
        }
    }

    public final int K0() {
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (dxaVar.getOccupyStatusBar() ? bm.m : 0);
    }

    public final void K1() {
        int U;
        if (this.f0 == 0) {
            return;
        }
        int i = 0;
        nu7 nu7Var = this.b[0].h;
        String str = null;
        if (nu7Var != null && nu7Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < nu7Var.getChildCount()) {
                View childAt = nu7Var.getChildAt(i);
                if (childAt instanceof cd4) {
                    cd4 cd4Var = (cd4) childAt;
                    if (cd4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > nu7Var.getPaddingTop()) {
                        str2 = F1(cd4Var.getMessage().k);
                        i3 = childAt.getTop() - nu7Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        pk7.u1(this.currentAccount).a4.edit().putLong("news_for_you_viewed", this.f0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int L0(int i) {
        int M = bm.M((I0() != 0 ? 60 : 0) + 72) + this.H;
        return i == 2 ? Math.max(M, this.P) : M;
    }

    public final void L1(int i) {
        ou7 ou7Var;
        nu7 nu7Var;
        if (i >= 0) {
            ou7[] ou7VarArr = this.b;
            if (i >= ou7VarArr.length || (nu7Var = (ou7Var = ou7VarArr[i]).h) == null) {
                return;
            }
            if (nu7Var.f3.K0() < 2) {
                ou7Var.h.E0(0);
                return;
            }
            this.Y[i] = null;
            q37 q37Var = ou7Var.i;
            if (q37Var == null) {
                nu7 nu7Var2 = ou7Var.h;
                q37Var = new q37(nu7Var2, nu7Var2.f3);
                ou7Var.i = q37Var;
                q37Var.h = new nt7(this);
                q37Var.i = new cz3(this, (byte) 1);
            }
            q37Var.e(1);
            ou7Var.i.d(0, 0, false, false);
        }
    }

    public final float M0(int i) {
        return Math.max(K0(), ((bm.M(48.0f) + (K0() - bm.M(9.0f))) - bm.M(4.0f)) - N1(i));
    }

    public final void M1(String str) {
        if (str.equals(this.R)) {
            return;
        }
        this.R = str;
        ou7[] ou7VarArr = this.b;
        ou7 ou7Var = ou7VarArr[2];
        qt7 qt7Var = this.S;
        if (qt7Var != null) {
            bm.r(qt7Var);
        }
        this.S = null;
        ou7Var.a.clear();
        ou7Var.b.clear();
        ou7Var.c.clear();
        ou7Var.d.clear();
        s0(2);
        ou7Var.e.clear();
        ou7Var.q = null;
        ou7Var.u = false;
        ou7Var.w = false;
        ou7Var.v = false;
        ou7Var.x = false;
        Z1(ou7Var);
        byte b = 1;
        boolean z = this.N && !TextUtils.isEmpty(this.R);
        if (this.O != z) {
            this.O = z;
            nu7 nu7Var = ou7VarArr[2].h;
            j0(this.x, !z);
            j0(nu7Var, z);
            if (z) {
                nu7Var.B0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new tt7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        qt7 qt7Var2 = new qt7(this, b);
        this.S = qt7Var2;
        bm.h3(qt7Var2, 500L);
    }

    public final int N0() {
        dxa dxaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - bm.M(48.0f)) / 2) + ((dxaVar == null || !dxaVar.getOccupyStatusBar()) ? 0 : bm.m);
    }

    public final float N1(int i) {
        nu7 nu7Var;
        View m;
        int M = bm.M(48.0f);
        if (i < 0 || i >= 2 || (nu7Var = this.b[i].h) == null || nu7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (nu7Var.f3.K0() > 0 || (m = nu7Var.f3.m(0)) == null || (nu7Var.W1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, nu7Var.getPaddingTop() - m.getY()));
    }

    public final void O0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void O1(int i, fc7 fc7Var, boolean z) {
        if (z) {
            H1(F0(i, fc7Var, "feed.likePost", null));
            xu2.u(null, 2131747897, j41.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        im7 im7Var = new im7(new WeakReference(this), new int[]{2}, (byte) 13);
        this.b0.b();
        int i2 = this.currentAccount;
        ee4 F0 = F0(i, fc7Var, "feed.dislikePost", null);
        String i3 = be4.i(i2);
        if (i3 != null) {
            be4.e.postRunnable(new n13(F0, im7Var, i3));
        }
        kv7.m(this.currentAccount, -fc7.E0(fc7Var.k), new w85((Object) this, (Object) im7Var, (byte) 15), true);
        ou7 ou7Var = this.b[i];
        if (ou7Var.a.remove(fc7Var)) {
            ou7Var.c.remove(fc7Var);
            Z1(ou7Var);
        }
        xu2.u(null, 2131747890, j41.b0(this), R.raw.news_thumb_down, 36);
    }

    @Override // xfd
    public final void P() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        a2(false);
    }

    public final void P1(boolean z, boolean z2) {
        ou7[] ou7VarArr;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.D0, -1);
            b2(true);
            pk7.e1().edit().putBoolean("news_expanded", z).apply();
            O0();
            int i = 0;
            while (true) {
                ou7VarArr = this.b;
                if (i >= ou7VarArr.length) {
                    break;
                }
                ku7[] ku7VarArr = this.Y;
                if (z2) {
                    ku7 ku7Var = ku7VarArr[i];
                    if (ku7Var != null) {
                        ku7Var.d = false;
                    }
                } else {
                    ku7VarArr[i] = t0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.W.values().iterator();
            while (it.hasNext()) {
                ((pu7) it.next()).a(f);
            }
            this.V.a(f);
            if (pk7.u1(this.currentAccount).a4.getBoolean("news_pinch_done", false) || this.y0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                Z1(ou7VarArr[i2]);
            }
        }
    }

    public final void Q1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof qq6) {
                    ((qq6) eVar).F.a(z, true);
                }
            }
        }
    }

    @Override // xfd
    public final View R() {
        return this.fragmentView;
    }

    public final vm0 R0(boolean z) {
        vm0 vm0Var = new vm0(this.resourceProvider);
        vm0Var.e = new ut7((byte) 0);
        vm0Var.f(285212672, 117440511);
        vm0Var.e(TLObject.FLAG_29, 301989887);
        vm0Var.d(TLObject.FLAG_29, 83886079);
        float O = bm.O(z ? 1.75f : 2.667f);
        float O2 = bm.O(z ? 0.6f : 0.85f);
        vm0Var.n = O;
        vm0Var.r = O2;
        float O3 = bm.O(0.4f);
        float O4 = bm.O(0.4f);
        vm0Var.f = O3;
        vm0Var.h = O4;
        return vm0Var;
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
        ofFloat.addUpdateListener(new tt7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(a73.h);
        this.G.start();
        c2(0, true);
        c2(1, true);
        a2(true);
    }

    public final void S1(mc4 mc4Var) {
        final tu7 ad = mc4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final g16 L = g16.L(this, mc4Var);
                g16 M = L.M();
                c8 c8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, wi6.M0(2131753742, null), new mo1(L, b), false);
                M.k();
                byte b2 = 5;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = s11.x(parse, null, null, s11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: au7
                        public final /* synthetic */ su7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            tu7 tu7Var = ad;
                            g16 g16Var = L;
                            su7 su7Var = this.b;
                            switch (b3) {
                                case 0:
                                    g16Var.v();
                                    su7Var.y1(tu7Var);
                                    break;
                                default:
                                    su7Var.l1(g16Var, tu7Var);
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
                        C.setOnLongClickListener(new v0(this, ad, b2));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new bu7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new bu7(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, wi6.M0(2131744729, null), new j20(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, wi6.M0(2131751723, null), new bu7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, wi6.M0(2131754939, null), new qt7(this, b2), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, wi6.M0(2131745820, null), new Runnable(this) { // from class: au7
                        public final /* synthetic */ su7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            tu7 tu7Var = ad;
                            g16 g16Var = L;
                            su7 su7Var = this.b;
                            switch (b32) {
                                case 0:
                                    g16Var.v();
                                    su7Var.y1(tu7Var);
                                    break;
                                default:
                                    su7Var.l1(g16Var, tu7Var);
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
                int M2 = bm.M(16.0f) + bm.M(8.0f) + (bm.M(48.0f) * (tL_sponsoredMessage.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int K0 = K0() + iArr[1];
                int M3 = bm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int height = (this.fragmentView.getRootView().getHeight() - K0) - M3;
                int width = mc4Var.getWidth();
                int height2 = mc4Var.getHeight();
                float M4 = width - bm.M(16.0f);
                float f = width;
                float d = j47.d((height - M2) - bm.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = bm.M(22.0f) / d;
                O0();
                L.Z(new lu7(M5, d, getThemedColor(p0c.X5)));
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
                L.W = K0;
                L.X = M3;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - d) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void T0() {
        wb wbVar = this.E0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        this.E0.setVisibility(8);
        this.E0.setBackground(null);
        Q1(true);
    }

    public final void T1() {
        dxa dxaVar;
        View backButton;
        nu7 nu7Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (dxaVar = this.simpleActionBar) == null || (backButton = dxaVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        in5 in5Var = this.B0;
        if (in5Var != null) {
            in5Var.f(true);
        }
        in5 in5Var2 = new in5(getParentActivity(), 1);
        in5Var2.q(true);
        in5Var2.d = 3500L;
        in5Var2.U = true;
        in5Var2.e = true;
        in5Var2.r(12.0f);
        in5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
        in5Var2.w(14.0f);
        in5Var2.g1 = bm.O(16.0f);
        in5Var2.E = bm.O(7.0f);
        in5Var2.F = bm.O(6.0f);
        in5Var2.h1 = bm.O(2.5f);
        in5Var2.i1 = bm.O(4.0f);
        this.B0 = in5Var2;
        in5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, bm.M(8.0f), 0);
        ks1 ks1Var = this.x;
        ou7 ou7Var = this.b[ks1Var != null ? ks1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (nu7Var = ou7Var.h) == null) {
            in5Var2.l(getBaseSimpleGlass().c);
        } else {
            in5Var2.V0 = nu7Var;
            in5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131747875, null));
        spannableStringBuilder.setSpan(new vkc(bm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) wi6.M0(2131747874, null));
        in5Var2.u(spannableStringBuilder);
        in5Var2.r0 = new im7(this, in5Var2, (byte) 11);
        ((FrameLayout) this.fragmentView).addView(in5Var2, o6f.e(-1, xw7.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        in5Var2.p(0.0f, scaleX - in5Var2.getPaddingLeft());
        in5Var2.setTranslationY((height - bm.O(1.67f)) + bm.M(4.0f));
        in5Var2.x();
    }

    public final boolean U0(int i) {
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return false;
        }
        ou7 ou7Var = this.b[i];
        if ((i != 2 && !ou7Var.E) || !ou7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !ou7Var.y) {
            return ou7Var.t || !ou7Var.u;
        }
        return false;
    }

    public final int U1() {
        byte b = this.k0;
        if (b != 0) {
            return b;
        }
        if (pk7.u1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) || kv7.b(this.currentAccount) <= 0) {
            return (pk7.u1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || kv7.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    public final boolean V0() {
        if (this.V.b()) {
            return true;
        }
        Iterator it = this.W.values().iterator();
        while (it.hasNext()) {
            if (((pu7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            if (((pu7) it2.next()).b()) {
                return true;
            }
        }
        return false;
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
            if (obj instanceof fc7) {
                long E0 = fc7.E0(((fc7) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && kv7.h(this.currentAccount, E0)) {
                    hashSet.add(Long.valueOf(E0));
                }
            }
        }
        return hashSet;
    }

    @Override // org.telegram.ui.ActionBar.e, pq6
    public final boolean W(MotionEvent motionEvent, boolean z) {
        if (!Y0(z)) {
            ou7[] ou7VarArr = this.b;
            int length = ou7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    nu7 nu7Var = ou7VarArr[i].h;
                    if (vu8.B(nu7Var) && nu7Var.u3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.O) {
                        ks1 ks1Var = this.x;
                        if (ks1Var != null && !ks1Var.s()) {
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

    public final void W1(int i) {
        nu7 nu7Var;
        if (this.h || this.N || i != 1) {
            return;
        }
        ks1 ks1Var = this.x;
        if (ks1Var == null || ks1Var.getCurrentPosition() == i) {
            ou7 ou7Var = this.b[i];
            HashSet hashSet = ou7Var.f;
            if (hashSet.isEmpty() || (nu7Var = ou7Var.h) == null || nu7Var.getChildCount() == 0) {
                return;
            }
            nu7 nu7Var2 = ou7Var.h;
            int round = Math.round(M0(i));
            int height = nu7Var2.getHeight() - nu7Var2.getPaddingBottom();
            View m = nu7Var2.f3.m(0);
            if (m == null || m.getTop() < round - bm.M(1.0f)) {
                int i2 = -1;
                if (nu7Var2.canScrollVertically(-1)) {
                    for (int i3 = 0; i3 < nu7Var2.getChildCount(); i3++) {
                        View childAt = nu7Var2.getChildAt(i3);
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getTop() >= round - bm.M(1.0f) && childAt.getBottom() <= bm.M(1.0f) + height && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                    if (i2 >= 0) {
                        HashSet hashSet2 = new HashSet();
                        for (int i4 = 0; i4 < i2; i4++) {
                            ykc G = nu7Var2.g3.G(i4);
                            if (G != null) {
                                Object obj = G.H;
                                if (obj instanceof fc7) {
                                    String F1 = F1(((fc7) obj).k);
                                    if (hashSet.contains(F1)) {
                                        hashSet2.add(F1);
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

    public final boolean X0(int i, fc7 fc7Var) {
        pu7 pu7Var = (pu7) this.W.get(B1(i, fc7Var));
        return (pu7Var != null ? pu7Var.b : this.V.b) > 0.5f;
    }

    public final void X1(int i) {
        ou7 ou7Var;
        nu7 nu7Var;
        yv7 yv7Var;
        if (i != 0 || !yv7.f(this.currentAccount) || (nu7Var = (ou7Var = this.b[i]).h) == null || nu7Var.g3 == null) {
            return;
        }
        int K0 = nu7Var.f3.K0();
        int M0 = ou7Var.h.f3.M0();
        if (K0 >= 0) {
            int size = ou7Var.h.g3.E.size();
            while (true) {
                yv7Var = this.q0;
                byte b = 1;
                if (K0 > M0 || K0 >= size) {
                    break;
                }
                ykc G = ou7Var.h.g3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof fc7) {
                        TLRPC.Message message = ((fc7) obj).k;
                        int i2 = yv7Var.a;
                        if (yv7.d(message) && yv7.f(i2) && !yv7Var.l) {
                            wv7.b(i2).c(new tv7(yv7Var, message, b));
                        }
                    }
                }
                K0++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                ykc G2 = ou7Var.h.g3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof fc7) {
                        TLRPC.Message message2 = ((fc7) obj2).k;
                        int i5 = yv7Var.a;
                        if (yv7.d(message2) && yv7.f(i5) && !yv7Var.l) {
                            String g = yv7.g(message2);
                            if (!yv7Var.c.containsKey(g) && !yv7Var.d.containsKey(g)) {
                                wv7.b(i5).c(new tv7(yv7Var, message2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final boolean Y0(boolean z) {
        nu7 nu7Var;
        ou7 ou7Var;
        if (wi6.a0 != z) {
            return false;
        }
        boolean z2 = this.O;
        ou7[] ou7VarArr = this.b;
        if (z2) {
            ou7Var = ou7VarArr[2];
        } else {
            ks1 ks1Var = this.x;
            if (ks1Var == null) {
                nu7Var = null;
                return vu8.B(nu7Var) && nu7Var.o3;
            }
            ou7Var = ou7VarArr[ks1Var.getCurrentPosition()];
        }
        nu7Var = ou7Var.h;
        if (vu8.B(nu7Var)) {
            return false;
        }
    }

    public final /* synthetic */ void Z0(nu7 nu7Var) {
        this.p0 = null;
        if (this.b[1].h != nu7Var) {
            return;
        }
        nu7Var.g3.O(false);
        nu7Var.B0(0);
        nu7Var.setTranslationY(bm.M(12.0f));
        nu7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(a73.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void Z1(ou7 ou7Var) {
        nu7 nu7Var = ou7Var.h;
        if (nu7Var != null) {
            nu7Var.g3.O(true);
        }
        if (ou7Var.h == null || !yv7.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            ou7[] ou7VarArr = this.b;
            if (i >= ou7VarArr.length) {
                i = -1;
                break;
            } else if (ou7VarArr[i] == ou7Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            ou7Var.h.post(new pt7(this, i, b));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x038d, code lost:
    
        if (r7.booleanValue() != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x04fc, code lost:
    
        if (r28 != 2) goto L225;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(int i, ou7 ou7Var, Context context, ArrayList arrayList) {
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
        uu7 g0 = g0(i);
        boolean z4 = g0 != null;
        HashMap hashMap = new HashMap();
        if (g0 != null) {
            ArrayList arrayList2 = g0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                tu7 tu7Var = (tu7) obj;
                if (!tu7Var.j && (str = tu7Var.i) != null) {
                    hashMap.put(str, tu7Var);
                }
            }
        }
        lc4 lc4Var = new lc4();
        lc4Var.a = z4;
        lc4Var.c = fud.a[0];
        lc4Var.d = false;
        lc4Var.b = (byte) 4;
        boolean z5 = Q0(ou7Var) && !U0(i);
        if (i == 1 && z5) {
            int U1 = U1();
            if (U1 == 0) {
                z = z4;
                qd4Var = null;
            } else {
                if (U1 == 1) {
                    qd4Var = new qd4("news_sources", "archive");
                    int max = Math.max(1, kv7.b(this.currentAccount));
                    qd4Var.c = wi6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    md4 md4Var = new md4(new qt7(this, (byte) 14), wi6.M0(2131747860, null), true);
                    ArrayList arrayList3 = qd4Var.l;
                    arrayList3.add(md4Var);
                    arrayList3.add(new md4(new qt7(this, (byte) 15), wi6.M0(2131747861, null), false));
                    z = z4;
                } else {
                    qd4 qd4Var6 = new qd4("news_sources", "folders");
                    qd4Var6.c = wi6.M0(2131747863, null);
                    ArrayList d = kv7.d(this.currentAccount);
                    boolean z6 = this.o0;
                    HashSet hashSet3 = this.l0;
                    if (!z6) {
                        this.o0 = true;
                        hashSet3.clear();
                        if (pk7.u1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(kv7.e(this.currentAccount).b));
                        }
                        HashSet hashSet4 = this.m0;
                        hashSet4.clear();
                        hashSet4.addAll(hashSet3);
                    }
                    int size2 = d.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = d.get(i5);
                        i5++;
                        vj7 vj7Var = (vj7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        qd4Var6.i.add(new od4(vj7Var.b, String.valueOf(vj7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(vj7Var.a))) {
                            qd4Var6.j.add(String.valueOf(vj7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    qd4Var6.k = new rt7(this, (byte) 4);
                    qd4Var = qd4Var6;
                }
                if (this.k0 != 0) {
                    qd4Var.m = new qt7(this, (byte) 16);
                }
            }
        } else {
            z = z4;
            qd4Var = null;
        }
        if (qd4Var != null) {
            arrayList.add(pd4.i(qd4Var));
        }
        if (!z5 || i == 2 || (pk7.u1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.y0)) {
            qd4Var2 = null;
        } else {
            boolean z8 = this.y0 ? this.z0 : this.V.b > 0.5f;
            qd4Var2 = new qd4("news_pinch", "hint");
            qd4Var2.c = wi6.M0(z8 ? 2131747889 : 2131747888, null);
            qd4Var2.g = "pinch";
            qd4Var2.f = Boolean.valueOf(!z8);
            qd4Var2.e = new eu7(this, z8);
            qd4Var2.h = new qt7(this, (byte) 7);
            if (this.y0) {
                qd4Var2.m = new qt7(this, (byte) 8);
            }
        }
        if (qd4Var2 != null && this.A0 < 0) {
            this.A0 = this.U ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(kv7.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!pk7.u1(this.currentAccount).a4.getBoolean("news_tr_answered", false) || this.s0) && (this.s0 || getUserConfig().p()))) {
            qd4Var4 = new qd4("news_translate", !this.r0 ? "ask" : "languages");
            if (this.r0) {
                qd4Var3 = qd4Var2;
                qd4Var4.c = wi6.M0(2131747854, null);
                h0(qd4Var4, this.currentAccount, this.t0);
                qd4Var4.k = new rt7(this, (byte) 3);
            } else {
                String l = yv7.l(this.currentAccount);
                String H0 = qgc.H0(l);
                if (H0 != null) {
                    l = H0;
                }
                qd4Var4.c = wi6.a0(null, null, 2131747856, l);
                qd4Var3 = qd4Var2;
                md4 md4Var2 = new md4(new qt7(this, (byte) 9), wi6.M0(2131747853, null), true);
                ArrayList arrayList5 = qd4Var4.l;
                arrayList5.add(md4Var2);
                arrayList5.add(new md4(new qt7(this, (byte) 10), wi6.M0(2131747857, null), false));
            }
            if (this.s0) {
                qd4Var4.m = new qt7(this, (byte) 11);
            }
        } else {
            qd4Var3 = qd4Var2;
            qd4Var4 = null;
        }
        ArrayList arrayList6 = ou7Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof fc7) {
                fc7 fc7Var = (fc7) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-fc7.E0(fc7Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (qd4Var3 != null && i7 == this.A0) {
                    arrayList.add(pd4.i(qd4Var3));
                    qd4Var3 = null;
                }
                if (qd4Var4 != null && i7 == 3) {
                    arrayList.add(pd4.i(qd4Var4));
                    qd4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.p0;
                    TLRPC.Message message = fc7Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(fc7.E0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(fc7.E0(fc7Var.k));
                            hashSet2 = hashSet5;
                            qd4Var5 = qd4Var4;
                            z3 = z5;
                            Boolean valueOf2 = Boolean.valueOf(kv7.h(this.currentAccount, fc7.E0(fc7Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            qd4Var5 = qd4Var4;
                            z3 = z5;
                        }
                    } else if (hashSet6.contains(Long.valueOf(fc7.E0(message)))) {
                        hashSet2 = hashSet5;
                        qd4Var5 = qd4Var4;
                        z3 = z5;
                    }
                    qd4Var4 = qd4Var5;
                }
                hashSet2 = hashSet5;
                qd4Var5 = qd4Var4;
                z3 = z5;
                ArrayList arrayList8 = (ArrayList) ou7Var.c.get(fc7Var);
                int i9 = vc4.b;
                ykc M = ykc.M(vc4.class);
                M.H = fc7Var;
                M.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                M.d = fc7Var.i1();
                M.C = fc7.E0(fc7Var.k);
                arrayList.add(M);
                i7++;
                tu7 tu7Var2 = (!z || hashMap.isEmpty()) ? null : (tu7) hashMap.get(F1(fc7Var.k));
                if (tu7Var2 != null) {
                    int i10 = ic4.b;
                    ykc M2 = ykc.M(ic4.class);
                    M2.H = tu7Var2;
                    M2.I = lc4Var;
                    M2.d = (int) (-(tu7Var2.a + 1000));
                    arrayList.add(M2);
                }
                qd4Var4 = qd4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = kv7.j(arrayList9);
                    rt7 rt7Var = new rt7(this, (byte) 2);
                    int i11 = nc4.b;
                    ykc M3 = ykc.M(nc4.class);
                    M3.H = new oc4(j, this.d, rt7Var);
                    arrayList.add(M3);
                } else if (this.r) {
                    arrayList.add(ykc.e(-2, wi6.M0(2131745641, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (U0(i)) {
            if (ou7Var.r == null) {
                po4 po4Var = new po4(context, this.resourceProvider);
                ou7Var.r = po4Var;
                po4Var.setViewType(39);
                z2 = false;
                ou7Var.r.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(ykc.r(ou7Var.r, z2));
        } else if ((i == 2 || (!ou7Var.y && ou7Var.E)) && (ou7Var.t || !ou7Var.u)) {
            arrayList.add(ykc.q(-10, 39));
        } else if (ou7Var.w) {
            ViewGroup viewGroup = ou7Var.q;
            if (viewGroup == null) {
                viewGroup = i == 2 ? A0(context) : z0(context, ou7Var.s);
                ou7Var.q = viewGroup;
            }
            arrayList.add(ykc.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !ou7Var.t && ou7Var.u) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((ykc) obj4).H instanceof fc7) {
                    }
                }
                ViewGroup viewGroup2 = ou7Var.q;
                if (viewGroup2 == null) {
                    viewGroup2 = z0(context, ou7Var.s);
                    ou7Var.q = viewGroup2;
                }
                ykc ykcVar = new ykc(-1);
                ykcVar.c = viewGroup2;
                ykcVar.A = -2;
                arrayList.add(ykcVar);
            }
            if (!ou7Var.t && ou7Var.u) {
                if (!arrayList.isEmpty()) {
                    i2 = ou7Var.v ? 2 : 2;
                }
                if (ou7Var.q == null) {
                    ou7Var.q = i == i2 ? A0(context) : z0(context, ou7Var.s);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(ykc.r(ou7Var.q, true));
                } else {
                    ((ykc) o40.h(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = ou7Var.q;
                    ykc ykcVar2 = new ykc(-1);
                    ykcVar2.c = viewGroup3;
                    ykcVar2.A = -2;
                    arrayList.add(ykcVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((ykc) o40.h(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((ykc) obj5).H;
                if (obj6 instanceof fc7) {
                    hashSet7.add(yv7.g(((fc7) obj6).k));
                }
            }
            yv7 yv7Var = this.q0;
            HashSet hashSet8 = yv7Var.e;
            ArrayList arrayList10 = yv7Var.g;
            int i14 = yv7Var.a;
            String l2 = yv7.l(i14);
            ArrayList arrayList11 = yv7Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(yv7.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(yv7.a(message2, l2));
                    int i15 = yv7Var.k;
                    String str2 = message2.message;
                    yv7Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                yv7Var.k = 0;
                hb7 hb7Var = yv7Var.j;
                if (hb7Var != null) {
                    bm.r(hb7Var);
                    yv7Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                uv7 uv7Var = (uv7) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = uv7Var.a;
                    hashSet = uv7Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = uv7Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(yv7.g((TLRPC.Message) uv7Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    uv7Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(uv7Var.d, true);
                }
            }
        }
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
        int L0;
        int I0;
        boolean z2 = I0() != 0;
        if (this.I != null) {
            Boolean bool = this.K;
            boolean z3 = bool == null || bool.booleanValue() != z2;
            if (!z3) {
                if (!z) {
                }
                this.I.setEnabled((z2 || this.f) ? false : true);
                this.J.setLoading(this.f);
                I0 = I0();
                if (I0 != 0) {
                    this.n0 = I0;
                }
                int i = this.n0;
                int size = (i != 2 ? this.l0 : i == 3 ? this.t0 : this.d).size();
                int i2 = this.n0;
                String M0 = wi6.M0((i2 != 2 || i2 == 3) ? 2131747862 : 2131747886, null);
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
                y19 y19Var = this.I;
                if (z2) {
                    if (y19Var.getVisibility() != 0) {
                        this.I.setAlpha(0.0f);
                        this.I.setScaleX(0.7f);
                        this.I.setScaleY(0.7f);
                        this.I.setTranslationY(bm.M(10.0f));
                    }
                    this.I.setVisibility(0);
                    this.I.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(a73.h).withEndAction(null).start();
                } else {
                    y19Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(bm.M(10.0f)).setDuration(320L).setInterpolator(a73.h).withEndAction(new qt7(this, (byte) 17)).start();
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
            I0 = I0();
            if (I0 != 0) {
            }
            int i3 = this.n0;
            int size2 = (i3 != 2 ? this.l0 : i3 == 3 ? this.t0 : this.d).size();
            int i22 = this.n0;
            String M02 = wi6.M0((i22 != 2 || i22 == 3) ? 2131747862 : 2131747886, null);
            this.J.i(M02, z, true);
            this.J.c(size2, z);
            this.I.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams2.bottomMargin = bm.M(72.0f) + this.H;
            this.I.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            ou7[] ou7VarArr = this.b;
            if (i4 >= ou7VarArr.length) {
                return;
            }
            ou7 ou7Var = ou7VarArr[i4];
            if (ou7Var.h != null && ou7Var.h.getPaddingBottom() != (L0 = L0(i4))) {
                nu7 nu7Var = ou7Var.h;
                nu7Var.setPadding(0, nu7Var.getPaddingTop(), 0, L0);
                ViewGroup viewGroup = ou7Var.q;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i4++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d0, code lost:
    
        if (r2 >= r5.getPaddingTop()) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(int i, ou7 ou7Var, ykc ykcVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof mc4) {
            mc4 mc4Var = (mc4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = mc4Var.Q;
            jc4 jc4Var = mc4Var.S;
            float f4 = jc4Var.i;
            jc4 jc4Var2 = mc4Var.T;
            float V1 = bm.V1(f4, jc4Var2.i, f3);
            float V12 = bm.V1(jc4Var.j, jc4Var2.j, f3);
            RectF rectF = mc4Var.y;
            rectF.set(V1 - bm.M(8.0f), V12 - bm.M(16.0f), V1 + mc4Var.b0 + bm.M(8.0f), V12 + bm.M(16.0f));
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
                uk5.V0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            tu7 ad = mc4Var.getAd();
            if (ad != null) {
                y1(ad);
                return;
            }
            return;
        }
        Object obj = ykcVar.H;
        int i4 = -1;
        if (!(obj instanceof fc7)) {
            int i5 = ykcVar.d;
            if (i5 == -1) {
                r1(i, ou7Var.z);
                return;
            } else {
                if (i5 == -2) {
                    q1();
                    return;
                }
                return;
            }
        }
        fc7 fc7Var = (fc7) obj;
        cd4 cd4Var = view instanceof cd4 ? (cd4) view : null;
        if (cd4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            tc4 tc4Var = cd4Var.L;
            if (cd4Var.e0 >= 1.0f && tc4Var.getVisibility() == 0 && floatValue4 >= tc4Var.getTop() && floatValue4 <= tc4Var.getBottom()) {
                float scrollX = (floatValue3 + tc4Var.getScrollX()) - cd4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = cd4Var.H0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + cd4Var.I0[i6]) {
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
            String f5 = be4.f((fc7) arrayList.get(i4));
            fc7 message = cd4Var.getMessage();
            ee4 F0 = f5 != null ? F0(i, message, "open_media", f5) : null;
            fc7 fc7Var2 = (fc7) arrayList.get(0);
            PhotoViewer.s0().U1(null, this, null);
            if (!PhotoViewer.s0().o1(arrayList, i4, fc7.E0(fc7Var2.k), 0L, 0L, new fu7(this, i, message)) || F0 == null) {
                return;
            }
            q0(F0, true, null);
            return;
        }
        if (cd4Var != null && cd4Var.e0 > 0.5f && cd4Var.V && cd4Var.D0 > cd4Var.E0 && cd4Var.f0 < 1.0f) {
            if (cd4Var.getParent() instanceof View) {
                View view2 = (View) cd4Var.getParent();
                float showMoreBottom = cd4Var.getShowMoreBottom() + cd4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String B1 = B1(i, fc7Var);
            HashMap hashMap = this.X;
            pu7 pu7Var = (pu7) hashMap.get(B1);
            if (pu7Var == null || pu7Var.b < 1.0f) {
                H1(F0(i, fc7Var, "expand", null));
            }
            if (pu7Var == null) {
                pu7Var = new pu7(this, 0.0f, 0.0f);
                hashMap.put(B1, pu7Var);
            }
            pu7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long E0 = fc7.E0(fc7Var.k);
        bundle.putLong(E0 < 0 ? "chat_id" : "user_id", Math.abs(E0));
        bundle.putInt("message_id", fc7Var.i1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            u0(i, fc7Var);
            zv1 zv1Var = new zv1(bundle);
            zv1Var.Fb = fc7Var;
            this.b0.b();
            D1(zv1Var, i, fc7Var);
            presentFragment(zv1Var);
        }
    }

    public final void b2(boolean z) {
        kxa kxaVar = this.M;
        if (kxaVar != null) {
            kxaVar.setContentDescription(wi6.M0(this.U ? 2131747904 : 2131747901, null));
            fd9 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.v0 == null) {
                cd9 cd9Var = new cd9(R.raw.media_shrink, bm.M(24.0f), bm.M(24.0f));
                cd9Var.N(iconView);
                cd9Var.F(true);
                cd9Var.h = true;
                cd9Var.G(0);
                this.v0 = cd9Var;
                cd9 cd9Var2 = new cd9(R.raw.media_enlarge, bm.M(24.0f), bm.M(24.0f));
                cd9Var2.N(iconView);
                cd9Var2.F(true);
                cd9Var2.h = true;
                cd9Var2.G(0);
                this.w0 = cd9Var2;
            }
            cd9 cd9Var3 = this.U ? this.w0 : this.v0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                cd9Var3.stop();
                cd9Var3.J(cd9Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(cd9Var3);
            } else {
                this.v0.I(0);
                this.w0.I(0);
                iconView.setImageDrawable(cd9Var3);
                cd9Var3.start();
            }
        }
    }

    public final Boolean c1(final int i, ykc ykcVar, View view) {
        final fc7 fc7Var;
        g16 g16Var;
        final int i2;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final su7 su7Var = this;
        if (view instanceof mc4) {
            su7Var.S1((mc4) view);
            return Boolean.TRUE;
        }
        Object obj = ykcVar.H;
        if (!(obj instanceof fc7) || !(view instanceof cd4)) {
            return Boolean.FALSE;
        }
        cd4 cd4Var = (cd4) view;
        final fc7 fc7Var2 = (fc7) obj;
        ArrayList arrayList = (ArrayList) ykcVar.I;
        pu7 pu7Var = (pu7) su7Var.W.get(B1(i, fc7Var2));
        if (pu7Var == null) {
            pu7Var = su7Var.V;
        }
        if (!pu7Var.b() && su7Var.fragmentView != null) {
            final byte b = 1;
            final byte b2 = 0;
            boolean z = i != 1;
            if (arrayList == null || arrayList.isEmpty()) {
                arrayList = new ArrayList(Collections.singletonList(fc7Var2));
            }
            final ArrayList arrayList2 = arrayList;
            byte b3 = 22;
            if (su7Var.X0(i, fc7Var2)) {
                final g16 K = g16.K(su7Var, cd4Var);
                if (z) {
                    final byte b4 = 0;
                    Runnable runnable = new Runnable(su7Var) { // from class: xt7
                        public final /* synthetic */ su7 b;

                        {
                            this.b = su7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            fc7 fc7Var3 = fc7Var2;
                            int i4 = i;
                            g16 g16Var2 = K;
                            su7 su7Var2 = this.b;
                            su7Var2.getClass();
                            switch (b5) {
                                case 0:
                                    g16Var2.v();
                                    su7Var2.O1(i4, fc7Var3, true);
                                    break;
                                default:
                                    g16Var2.B = true;
                                    g16Var2.v();
                                    su7Var2.O1(i4, fc7Var3, false);
                                    break;
                            }
                        }
                    };
                    final byte b5 = 1;
                    su7Var = this;
                    Runnable runnable2 = new Runnable(su7Var) { // from class: xt7
                        public final /* synthetic */ su7 b;

                        {
                            this.b = su7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b5;
                            fc7 fc7Var3 = fc7Var2;
                            int i4 = i;
                            g16 g16Var2 = K;
                            su7 su7Var2 = this.b;
                            su7Var2.getClass();
                            switch (b52) {
                                case 0:
                                    g16Var2.v();
                                    su7Var2.O1(i4, fc7Var3, true);
                                    break;
                                default:
                                    g16Var2.B = true;
                                    g16Var2.v();
                                    su7Var2.O1(i4, fc7Var3, false);
                                    break;
                            }
                        }
                    };
                    g16Var = K;
                    i2 = i;
                    fc7Var = fc7Var2;
                    g16Var.q(su7Var.G0(22, runnable, runnable2));
                    g16Var.k();
                } else {
                    fc7Var = fc7Var2;
                    g16Var = K;
                    i2 = i;
                }
                final String E0 = su7Var.E0(i2, fc7Var);
                if (E0 != null) {
                    boolean[] zArr = new boolean[1];
                    g16Var.b(R.drawable.msg_block2, wi6.a0(null, null, zArr[0] ? 2131751313 : 2131751312, qgc.G0(E0, zArr, null)), new Runnable(su7Var) { // from class: yt7
                        public final /* synthetic */ su7 b;

                        {
                            this.b = su7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b6 = b2;
                            String str2 = E0;
                            su7 su7Var2 = this.b;
                            switch (b6) {
                                case 0:
                                    su7Var2.D0(str2);
                                    break;
                                default:
                                    su7Var2.D0(str2);
                                    break;
                            }
                        }
                    }, false);
                    g16Var.H();
                }
                final byte b6 = 0;
                g16Var.b(R.drawable.msg_share, wi6.M0(2131745043, null), new Runnable(su7Var) { // from class: zt7
                    public final /* synthetic */ su7 b;

                    {
                        this.b = su7Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b6) {
                            case 0:
                                this.b.J0(i2, fc7Var, arrayList2);
                                break;
                            default:
                                this.b.J0(i2, fc7Var, arrayList2);
                                break;
                        }
                    }
                }, false);
                int[] iArr = new int[2];
                su7Var.fragmentView.getLocationInWindow(iArr);
                int K0 = su7Var.K0() + iArr[1];
                int M = bm.M(72.0f) + ((su7Var.fragmentView.getRootView().getHeight() - iArr[1]) - su7Var.fragmentView.getHeight()) + su7Var.H;
                float M2 = (r2 - bm.M(16.0f)) / cd4Var.getWidth();
                float M3 = bm.M(22.0f) / M2;
                g16Var.Z(new lu7(M3, M2, su7Var.getThemedColor(p0c.X5)));
                g16Var.C = bm.M(22.0f);
                g16Var.y = true;
                g16Var.z = true;
                g16Var.D = 0.5f;
                g16Var.l = (int) M3;
                g16Var.k = 0;
                g16Var.u = true;
                g16Var.v = true;
                g16Var.S = true;
                g16Var.b0 = M2;
                g16Var.c0 = true;
                g16Var.a0 = true;
                g16Var.W = K0;
                g16Var.X = M;
                g16Var.o0 = true;
                g16Var.g0 = true;
                g16Var.c0();
            } else if (su7Var.getParentActivity() != null) {
                Point point = bm.q;
                if (point.x <= point.y) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", -fc7.E0(fc7Var2.k));
                    bundle2.putInt("message_id", fc7Var2.i1());
                    if (su7Var.getMessagesController().C(bundle2, su7Var, null, null)) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, su7Var.resourceProvider, su7Var.getParentActivity());
                        if (z) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(su7Var.G0(12, new Runnable(su7Var) { // from class: du7
                                public final /* synthetic */ su7 b;

                                {
                                    this.b = su7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b2;
                                    fc7 fc7Var3 = fc7Var2;
                                    int i4 = i;
                                    su7 su7Var2 = this.b;
                                    switch (b7) {
                                        case 0:
                                            su7Var2.finishPreviewFragment();
                                            su7Var2.O1(i4, fc7Var3, true);
                                            break;
                                        default:
                                            su7Var2.finishPreviewFragment();
                                            su7Var2.O1(i4, fc7Var3, false);
                                            break;
                                    }
                                }
                            }, new Runnable(su7Var) { // from class: du7
                                public final /* synthetic */ su7 b;

                                {
                                    this.b = su7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b;
                                    fc7 fc7Var3 = fc7Var2;
                                    int i4 = i;
                                    su7 su7Var2 = this.b;
                                    switch (b7) {
                                        case 0:
                                            su7Var2.finishPreviewFragment();
                                            su7Var2.O1(i4, fc7Var3, true);
                                            break;
                                        default:
                                            su7Var2.finishPreviewFragment();
                                            su7Var2.O1(i4, fc7Var3, false);
                                            break;
                                    }
                                }
                            }), o6f.o(-1, 64));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(su7Var.getParentActivity(), su7Var.resourceProvider), o6f.o(-1, 8));
                        }
                        final String E02 = su7Var.E0(i, fc7Var2);
                        if (E02 != null) {
                            boolean z2 = !z;
                            boolean[] zArr2 = new boolean[1];
                            String a0 = wi6.a0(null, null, zArr2[0] ? 2131751313 : 2131751312, qgc.G0(E02, zArr2, null));
                            Runnable runnable3 = new Runnable(su7Var) { // from class: yt7
                                public final /* synthetic */ su7 b;

                                {
                                    this.b = su7Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b;
                                    String str2 = E02;
                                    su7 su7Var2 = this.b;
                                    switch (b62) {
                                        case 0:
                                            su7Var2.D0(str2);
                                            break;
                                        default:
                                            su7Var2.D0(str2);
                                            break;
                                    }
                                }
                            };
                            i3 = 2131745043;
                            bundle = bundle2;
                            str = null;
                            c8 E1 = E1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z2, false, R.drawable.msg_block2, a0, runnable3);
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            E1.setMultiline(false);
                        } else {
                            bundle = bundle2;
                            str = null;
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                            i3 = 2131745043;
                        }
                        final byte b7 = 1;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        E1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z && E02 == null, true, R.drawable.msg_share, wi6.M0(i3, str), new Runnable(this) { // from class: zt7
                            public final /* synthetic */ su7 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (b7) {
                                    case 0:
                                        this.b.J0(i, fc7Var2, arrayList2);
                                        break;
                                    default:
                                        this.b.J0(i, fc7Var2, arrayList2);
                                        break;
                                }
                            }
                        });
                        O0();
                        View view2 = this.fragmentView;
                        if (view2 != null && view2.getWidth() != 0) {
                            if (this.E0 == null) {
                                wb wbVar = new wb(b3, getParentActivity(), this);
                                this.E0 = wbVar;
                                wbVar.setForeground(new ColorDrawable(fp2.p(getThemedColor(p0c.X5), 100)));
                                this.E0.setImportantForAccessibility(2);
                                this.E0.setOnClickListener(new ot7(this, (byte) 1));
                                ((FrameLayout) this.fragmentView).addView(this.E0, o6f.c(-1.0f, -1));
                            }
                            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(getThemedColor(p0c.X5));
                            Canvas canvas = new Canvas(createBitmap);
                            canvas.scale(0.11111111f, 0.11111111f);
                            this.E0.setVisibility(8);
                            this.fragmentView.draw(canvas);
                            Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / xw7.J2));
                            this.E0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                            this.E0.setAlpha(0.0f);
                            this.E0.setVisibility(0);
                            this.E0.bringToFront();
                            Q1(false);
                        }
                        u0(i, fc7Var2);
                        zv1 zv1Var = new zv1(bundle);
                        if (presentFragmentAsPreviewWithMenu(zv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                            zv1Var.na = true;
                        } else {
                            T0();
                        }
                    }
                }
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c2(int i, boolean z) {
        String str;
        boolean z2;
        Boolean bool;
        if (i != 0 && i != 1) {
            return;
        }
        ou7[] ou7VarArr = this.b;
        ou7 ou7Var = ou7VarArr[i];
        if (ou7Var.l == null) {
            return;
        }
        if (!this.N) {
            boolean z3 = ou7Var.H;
            if (i == 0) {
                if (z3) {
                    str = wi6.M0(2131747893, null);
                }
            } else if (z3) {
                str = wi6.M0(2131747893, null);
            } else if (ou7Var.h != null) {
                ou7 ou7Var2 = ou7VarArr[1];
                nu7 nu7Var = ou7Var2.h;
                int i2 = -1;
                if (nu7Var != null && nu7Var.getChildCount() != 0) {
                    int round = Math.round(M0(1));
                    for (int i3 = 0; i3 < ou7Var2.h.getChildCount(); i3++) {
                        View childAt = ou7Var2.h.getChildAt(i3);
                        ou7Var2.h.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0 && childAt.getBottom() > bm.M(1.0f) + round && (i2 < 0 || U < i2)) {
                            i2 = U;
                        }
                    }
                }
                if (i2 > 0) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < i2; i5++) {
                        ykc G = ou7Var.h.g3.G(i5);
                        if (G != null) {
                            Object obj = G.H;
                            if (obj instanceof fc7) {
                                TLRPC.Message message = ((fc7) obj).k;
                                if (ou7Var.J != null) {
                                    TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                                    feedPosition.date = message.date;
                                    feedPosition.id = message.id;
                                    if (!W0(feedPosition, ou7Var.J)) {
                                    }
                                    i4++;
                                } else {
                                    if (!ou7Var.f.contains(F1(message))) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                    if (i4 > 0) {
                        str = wi6.a0(null, null, 2131747892, Integer.valueOf(i4));
                    }
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = ou7Var.o;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    ou7Var.o.setText(str);
                    qu7 qu7Var = ou7Var.l;
                    if (qu7Var.isInLayout()) {
                        qu7Var.post(new hb7(qu7Var, (byte) 13));
                    }
                }
                ou7Var.l.setContentDescription(str);
            }
            bool = ou7Var.p;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            ou7Var.p = Boolean.valueOf(z2);
            ou7Var.l.animate().cancel();
            qu7 qu7Var2 = ou7Var.l;
            if (z) {
                qu7Var2.setAlpha(z2 ? 1.0f : 0.0f);
                ou7Var.l.setScaleX(z2 ? 1.0f : 0.7f);
                ou7Var.l.setScaleY(z2 ? 1.0f : 0.7f);
                ou7Var.l.setTranslationY(z2 ? 0.0f : -bm.M(10.0f));
                ou7Var.l.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                qu7Var2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-bm.M(10.0f)).setDuration(320L).setInterpolator(a73.h).withEndAction(new hb7(ou7Var, (byte) 15)).start();
                return;
            }
            if (qu7Var2.getVisibility() != 0) {
                ou7Var.l.setAlpha(0.0f);
                ou7Var.l.setScaleX(0.7f);
                ou7Var.l.setScaleY(0.7f);
                ou7Var.l.setTranslationY(-bm.M(10.0f));
            }
            ou7Var.l.setVisibility(0);
            ou7Var.l.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(a73.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = ou7Var.p;
        if (bool == null) {
        }
        ou7Var.p = Boolean.valueOf(z2);
        ou7Var.l.animate().cancel();
        qu7 qu7Var22 = ou7Var.l;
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 11));
        jxa D = this.simpleActionBar.D();
        this.T = D;
        byte b2 = 1;
        this.M = D.a(1, this.U ? R.drawable.news_compact : R.drawable.news_expanded);
        b2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(wi6.M0(2131747885, null));
        byte b3 = 4;
        bm6 bm6Var = new bm6(b3, context, this);
        nt7 nt7Var = new nt7(this);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(bm6Var, nt7Var);
        int i = p0c.X5;
        r1c.h(i, getResourceProvider(), bm6Var);
        this.fragmentView = bm6Var;
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        ks1 ks1Var = new ks1(b3, context, this);
        this.x = ks1Var;
        ks1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new io0((byte) 3, context, this));
        bm6Var.addView(this.x, o6f.e(-1, -1, xw7.D1));
        ou7[] ou7VarArr = this.b;
        ou7VarArr[2].h = B0(context, 2);
        ou7VarArr[2].h.setAlpha(0.0f);
        ou7VarArr[2].h.setVisibility(8);
        bm6Var.addView(ou7VarArr[2].h, o6f.c(-1.0f, -1));
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        ks1 ks1Var2 = this.x;
        dxa dxaVar = this.simpleActionBar;
        k0c k0cVar = this.resourceProvider;
        baseSimpleGlass.n = bm6Var;
        baseSimpleGlass.o = ks1Var2;
        baseSimpleGlass.a.c(ks1Var2);
        baseSimpleGlass.l(bm6Var, dxaVar, k0cVar);
        this.simpleActionBar.setButtonsGlassColorProvider(R0(false));
        getBaseSimpleGlass().p = new nh0(this, bm6Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        iu7 iu7Var = new iu7(this, context);
        this.L = iu7Var;
        iu7Var.setImportantForAccessibility(2);
        bm6Var.addView(this.L, bm6Var.indexOfChild(this.simpleActionBar), o6f.e(-1, 0, 48));
        am3 am3Var = new am3(context, this.resourceProvider, b2);
        am3Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        am3Var.setPivotX(0.0f);
        am3Var.setPivotY(0.0f);
        String M0 = wi6.M0(2131745426, null);
        n7 n7Var = am3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(wi6.M0(2131745426, null));
        qm0 c = getBaseSimpleGlass().c.c(am3Var, null, false);
        c.q(R0(false));
        am3Var.setupBlurredBackground(c);
        am3Var.setBlurredBackgroundVisibility(0.0f);
        byte b4 = 15;
        n7Var.setOnFocusChangeListener(new yt0(this, b4));
        am3Var.setCloseButtonOnClickListener(new qt7(this, b));
        am3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new fn6(this, (byte) 5));
        this.E = am3Var;
        bm6Var.addView(am3Var, bm6Var.indexOfChild(this.L), o6f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        gu7 gu7Var = new gu7(context, this.resourceProvider);
        qm0 c2 = getBaseSimpleGlass().c.c(gu7Var, null, false);
        c2.q(R0(true));
        c2.s(bm.M(18.0f));
        c2.r(bm.M(6.666f));
        gu7Var.setBlurredBackground(c2);
        gu7Var.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
        gu7Var.setDelegate(new zd3(this));
        gu7Var.a(0, 0, wi6.M0(2131747900, null));
        gu7Var.a(1, 1, wi6.M0(2131754355, null));
        gu7Var.G.setItemAnimator(null);
        gu7Var.J.f();
        gu7Var.j(1.0f, 0);
        this.y = gu7Var;
        this.simpleActionBar.addView(gu7Var, o6f.e(-2, -2, 1));
        sm0 sm0Var = this.F0;
        if (sm0Var == null) {
            u55 u55Var = new u55();
            this.a = u55Var;
            u55Var.a(getThemedColor(i));
            sm0 sm0Var2 = new sm0(u55Var, u55Var, u55Var);
            this.F0 = sm0Var2;
            sm0Var = sm0Var2;
        }
        y19 y19Var = new y19(context);
        this.I = y19Var;
        qm0 c3 = sm0Var.c(y19Var, new jm0(i, this.resourceProvider), false);
        c3.r(bm.M(8.0f));
        c3.s(bm.M(22.0f));
        this.I.setBackground(c3);
        cdf.b(this.I, 0.02f, 1.2f);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.J = l61Var;
        l61Var.setUseWrapContent(true);
        this.J.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(wi6.M0(2131747886, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, o6f.e(-2, -1, 17));
        this.I.setOnClickListener(new ot7(this, b));
        bm6Var.addView(this.I, o6f.e(-2, 60, 81));
        this.K = null;
        a2(false);
        q1();
        setBulletinDelegate(new dz(this, b4));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.h0;
        if (currentPosition != i2) {
            this.i0 = true;
            this.x.setPosition(i2);
            this.i0 = false;
        }
        return bm6Var;
    }

    public final void d1() {
        int I0 = I0();
        byte b = 1;
        if (I0 != 2) {
            if (I0 == 3) {
                l0(true);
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
            TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories = new TLMethod_feed_setInterestCategories();
            tLMethod_feed_setInterestCategories.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_setInterestCategories, new ze7(this, tLMethod_feed_setInterestCategories, (byte) 4)), this.classGuid);
            return;
        }
        if (this.k0 == 0) {
            if (this.p0 == null) {
                this.p0 = V1();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = kv7.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((vj7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.l0);
            hashSet3.retainAll(hashSet2);
            kv7.n(this.currentAccount, hashSet2, hashSet3);
            this.k0 = (byte) 2;
            Z1(this.b[1]);
            a2(true);
            kv7.l(this.currentAccount, new rt7(this, b));
        }
    }

    public final void d2(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].k) != null) {
            frameLayout.setTranslationY(M0(i) - bm.M(4.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0139  */
    @Override // tw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        nu7 nu7Var;
        nu7 nu7Var2;
        TL_feed.FeedPosition feedPosition;
        if (i == xw7.Q) {
            r1(1, true);
            return;
        }
        int i7 = xw7.R;
        ou7[] ou7VarArr = this.b;
        if (i == i7) {
            Z1(ou7VarArr[0]);
            Z1(ou7VarArr[1]);
            n0();
            boolean z = kv7.e(this.currentAccount).c;
            if (this.j0 || this.d0 || z == this.h0) {
                return;
            }
            this.h0 = z ? 1 : 0;
            ks1 ks1Var = this.x;
            if (ks1Var == null || ks1Var.getCurrentPosition() == z) {
                return;
            }
            this.i0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.i0 = false;
            return;
        }
        if (i == xw7.S) {
            TL_update.TL_updateReadFeed tL_updateReadFeed = (TL_update.TL_updateReadFeed) objArr[0];
            if (tL_updateReadFeed.filter_id != 0 || (feedPosition = tL_updateReadFeed.max_position) == null) {
                return;
            }
            ou7 ou7Var = ou7VarArr[1];
            if (W0(feedPosition, ou7Var.J)) {
                ou7Var.J = tL_updateReadFeed.max_position;
                en7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new ki7((Object) messagesStorage, (Object) ou7Var.I, (Object) ou7Var.J, (byte) 8));
                c2(1, true);
                return;
            }
            return;
        }
        if (i == xw7.r) {
            if (pk7.u1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = kv7.b(this.currentAccount);
            if (b != this.x0) {
                this.x0 = b;
                Z1(ou7VarArr[1]);
            }
            p1();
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
        ou7 ou7Var2 = ou7VarArr[1];
        boolean z2 = ou7Var2.u;
        ArrayList arrayList = ou7Var2.a;
        if (!z2) {
            return;
        }
        if (ou7Var2.t && ou7Var2.y) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (nu7Var2 = ou7Var2.h) == null || nu7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = ou7Var2.h.f3.K0();
            View m = i3 >= 0 ? ou7Var2.h.f3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - ou7Var2.h.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((fc7) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && i0(ou7Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && ou7Var2.J == null) {
                            ou7Var2.f.add(F1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (nu7Var = ou7Var2.h) == null) {
                        Z1(ou7Var2);
                    } else {
                        nu7Var.g3.O(false);
                        if (i3 >= 0) {
                            ou7Var2.h.f3.g1(i3 + size3, i4);
                        }
                        f2();
                        c2(1, true);
                    }
                    Y1(ou7Var2);
                    J1(1);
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

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void e1(TLObject tLObject, ou7 ou7Var) {
        int i;
        int i2;
        ArrayList arrayList;
        boolean z;
        nu7 nu7Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            kv7.a(this.currentAccount, kv7.p((TL_feed.FeedMessages) tLObject));
        }
        ou7Var.F = false;
        ArrayList arrayList2 = ou7Var.a;
        if (ou7Var.t && ou7Var.y) {
            return;
        }
        boolean Q0 = Q0(ou7Var);
        if (Q0 && (nu7Var = ou7Var.h) != null) {
            if (nu7Var.getChildCount() > 0) {
                i = ou7Var.h.f3.K0();
                View m = i >= 0 ? ou7Var.h.f3.m(i) : null;
                if (m != null) {
                    i2 = m.getTop() - ou7Var.h.getPaddingTop();
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (tLObject instanceof TL_feed.TL_feedMessages) {
                return;
            }
            TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
            r0(tL_feedMessages.users, tL_feedMessages.chats);
            TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
            if (feedPosition != null && W0(feedPosition, ou7Var.J)) {
                ou7Var.J = tL_feedMessages.read_max_position;
            }
            ArrayList<TLRPC.Message> arrayList3 = tL_feedMessages.messages;
            int size = arrayList3.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    arrayList = arrayList2;
                    z = false;
                    break;
                }
                TLRPC.Message message = arrayList3.get(i3);
                i3++;
                TLRPC.Message message2 = message;
                if (message2 == null || message2.peer_id == null) {
                    arrayList = arrayList2;
                } else {
                    HashSet hashSet = ou7Var.b;
                    StringBuilder sb = new StringBuilder();
                    arrayList = arrayList2;
                    sb.append(fc7.E0(message2));
                    sb.append(":");
                    sb.append(message2.id);
                    if (hashSet.contains(sb.toString())) {
                        z = true;
                        break;
                    }
                }
                arrayList2 = arrayList;
            }
            if (Q0 && !z && tL_feedMessages.messages.size() >= 30) {
                ou7Var.H = true;
                c2(1, true);
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList<TLRPC.Message> arrayList5 = tL_feedMessages.messages;
            int size2 = arrayList5.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                TLRPC.Message message3 = arrayList5.get(i5);
                i5++;
                TLRPC.Message message4 = message3;
                int size3 = arrayList.size();
                if (i0(ou7Var, message4, i4)) {
                    if (arrayList.size() > size3) {
                        i4++;
                    }
                    arrayList4.add(F1(message4));
                }
            }
            if (i4 <= 0) {
                c2(1, true);
                return;
            }
            if (Q0 && ou7Var.J == null) {
                ou7Var.f.addAll(arrayList4);
            }
            Y1(ou7Var);
            J1(1);
            nu7 nu7Var2 = ou7Var.h;
            if (nu7Var2 != null) {
                nu7Var2.g3.O(false);
                if (Q0 && i >= 0) {
                    ou7Var.h.f3.g1(i + i4, i2);
                }
                ou7Var.h.post(new qt7(this, (byte) 3));
                return;
            }
            return;
        }
        i = -1;
        i2 = 0;
        if (tLObject instanceof TL_feed.TL_feedMessages) {
        }
    }

    public final void e2(int i) {
        ou7 ou7Var;
        String str;
        ou7 ou7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        nu7 nu7Var = ou7Var2.h;
        int i2 = 0;
        while (nu7Var != null && i2 < nu7Var.getChildCount()) {
            View childAt = nu7Var.getChildAt(i2);
            if (childAt instanceof cd4) {
                cd4 cd4Var = (cd4) childAt;
                if (cd4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    fc7 message = cd4Var.getMessage();
                    float y = childAt.getY() + nu7Var.getTranslationY();
                    ce4 ce4Var = (ce4) ou7Var2.d.get(F1(message.k));
                    long E0 = fc7.E0(message.k);
                    Integer num = (Integer) ou7Var2.e.get(F1(message.k));
                    int intValue = num != null ? num.intValue() : message.i1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = nu7Var.getPaddingTop();
                    ou7Var = ou7Var2;
                    float height2 = nu7Var.getHeight() - Math.max(nu7Var.getPaddingBottom(), this.P);
                    if (ce4Var == null) {
                        ce4Var = G0;
                    }
                    fc7 message2 = cd4Var.getMessage();
                    if (X0(i, message2)) {
                        pu7 pu7Var = (pu7) this.X.get(B1(i, message2));
                        str = (!cd4Var.V || cd4Var.D0 <= cd4Var.E0 || (pu7Var != null && pu7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    de4 a = pze.a(E0, intValue, j, y, height, paddingTop, height2, new ce4(ce4Var.a, ce4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    ou7Var2 = ou7Var;
                }
            }
            ou7Var = ou7Var2;
            i2++;
            ou7Var2 = ou7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    public final void f1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        ou7[] ou7VarArr = this.b;
        if (!z) {
            this.r = true;
            Z1(ou7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        kv7 e = kv7.e(i);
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
        Z1(ou7VarArr[0]);
    }

    public final void f2() {
        ks1 ks1Var;
        if (this.E == null || (ks1Var = this.x) == null) {
            return;
        }
        int currentPosition = ks1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float V1 = bm.V1(N1(currentPosition), N1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = bm.M(48.0f);
        float K0 = (K0() - bm.M(9.0f)) - V1;
        float N0 = N0();
        this.E.setTranslationY(bm.V1(K0, N0, this.F));
        this.x.setTranslationY((N0 - K0) * this.F);
        float V12 = bm.V1(1.0f - (V1 / M), 1.0f, this.F);
        this.E.setAlpha(V12);
        this.E.setVisibility(V12 > 0.0f ? 0 : 4);
        this.E.setBlurredBackgroundVisibility(this.F);
        this.E.setTranslationZ(this.F > 0.0f ? bm.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.F;
        gu7 gu7Var = this.y;
        if (gu7Var != null) {
            gu7Var.setAlpha(f2);
        }
        jxa jxaVar = this.T;
        if (jxaVar != null) {
            jxaVar.setAlpha(f2);
            this.T.setVisibility(f2 > 0.0f ? 0 : 4);
            dxa dxaVar = this.simpleActionBar;
            if (dxaVar != null) {
                dxaVar.setMenuPillAlpha(f2);
            }
        }
        View backButton = this.simpleActionBar.getBackButton();
        if (backButton != null) {
            backButton.setAlpha(f2);
            backButton.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.invalidate();
        }
        d2(0);
        d2(1);
    }

    public final uu7 g0(int i) {
        if (i < 0) {
            return null;
        }
        uu7[] uu7VarArr = this.u0;
        if (i >= uu7VarArr.length) {
            return null;
        }
        if (uu7VarArr[i] == null) {
            uu7VarArr[i] = new uu7(this.currentAccount, i == 0);
        }
        return uu7VarArr[i];
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01e8, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g1(TLObject tLObject, ou7 ou7Var, int i, boolean z, String str, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z4;
        nu7 nu7Var;
        hu7 hu7Var;
        nu7 nu7Var2;
        nu7 nu7Var3;
        ArrayList<TL_feed.FeedItem> arrayList;
        int i5;
        TLRPC.Message message;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            kv7.a(this.currentAccount, kv7.p((TL_feed.FeedMessages) tLObject));
        }
        boolean z5 = false;
        ou7Var.t = false;
        if (ou7Var.x) {
            ou7Var.x = false;
            r1(i, true);
            return;
        }
        if (ou7Var.B) {
            ou7Var.A |= z;
            r1(i, false);
            return;
        }
        if (i == 2 && !str.equals(this.R)) {
            if (TextUtils.isEmpty(this.R) || this.S != null) {
                Z1(ou7Var);
                return;
            } else {
                r1(i, true);
                return;
            }
        }
        boolean z6 = z2 || !ou7Var.u;
        ou7Var.u = true;
        ou7Var.y = false;
        if (z2 && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
            w0(i);
        }
        int i6 = -1;
        if (tLObject instanceof TL_feed.ForYouFeed) {
            TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
            Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
            r0(forYouFeed.users, forYouFeed.chats);
            i2 = forYouFeed.items.size();
            ArrayList<TL_feed.FeedItem> arrayList2 = forYouFeed.items;
            int size = arrayList2.size();
            int i7 = 0;
            i3 = 0;
            int i8 = 0;
            while (i8 < size) {
                TL_feed.FeedItem feedItem = arrayList2.get(i8);
                i8++;
                TL_feed.FeedItem feedItem2 = feedItem;
                if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                    TL_feed.TL_feedItemMessage tL_feedItemMessage = (TL_feed.TL_feedItemMessage) feedItem2;
                    i7++;
                    p0(ou7Var, Collections.singletonList(tL_feedItemMessage.message), new ce4(valueOf, i7, "preview"));
                    if (i0(ou7Var, tL_feedItemMessage.message, i6)) {
                        i3++;
                    }
                } else if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                    ArrayList<TLRPC.Message> arrayList3 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                    if (arrayList3 != null) {
                        i7++;
                        p0(ou7Var, arrayList3, new ce4(valueOf, i7, "preview"));
                    }
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        i5 = -1;
                        message = null;
                    } else {
                        int size2 = arrayList3.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size2) {
                                message = arrayList3.get(0);
                                break;
                            }
                            TLRPC.Message message2 = arrayList3.get(i9);
                            i9++;
                            message = message2;
                            if (message != null && !TextUtils.isEmpty(message.message)) {
                                break;
                            }
                        }
                        i5 = -1;
                    }
                    if (i0(ou7Var, message, i5)) {
                        i3++;
                    }
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            TLRPC.Message message3 = arrayList3.get(i10);
                            i10++;
                            TLRPC.Message message4 = message3;
                            ArrayList<TL_feed.FeedItem> arrayList4 = arrayList2;
                            if (message4 != message) {
                                i0(ou7Var, message4, -1);
                            }
                            arrayList2 = arrayList4;
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i == 0 && !this.s && !P0(ou7Var)) {
                        ou7Var.a.add(feedItem2);
                    }
                    arrayList2 = arrayList;
                    z5 = false;
                    i6 = -1;
                }
                arrayList = arrayList2;
                arrayList2 = arrayList;
                z5 = false;
                i6 = -1;
            }
            z3 = z5;
        } else if (tLObject instanceof TL_feed.TL_feedMessages) {
            TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
            r0(tL_feedMessages.users, tL_feedMessages.chats);
            TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
            if (feedPosition != null && W0(feedPosition, ou7Var.J)) {
                ou7Var.J = tL_feedMessages.read_max_position;
            }
            i2 = tL_feedMessages.messages.size();
            ArrayList<TLRPC.Message> arrayList5 = tL_feedMessages.messages;
            int size4 = arrayList5.size();
            int i11 = 0;
            i3 = 0;
            while (i11 < size4) {
                TLRPC.Message message5 = arrayList5.get(i11);
                i11++;
                if (i0(ou7Var, message5, -1)) {
                    i3++;
                }
            }
            TL_feed.FeedPosition feedPosition2 = tL_feedMessages.min_position;
            if (feedPosition2 != null) {
                ou7Var.I = feedPosition2;
            } else if (!tL_feedMessages.messages.isEmpty()) {
                TLRPC.Message message6 = (TLRPC.Message) o40.h(1, tL_feedMessages.messages);
                TL_feed.FeedPosition feedPosition3 = new TL_feed.FeedPosition();
                ou7Var.I = feedPosition3;
                feedPosition3.date = message6.date;
                feedPosition3.peer = message6.peer_id;
                feedPosition3.id = message6.id;
            }
            z3 = false;
        } else {
            if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                ou7Var.w = true;
                ou7Var.A = z;
                if (ou7Var.C) {
                    ou7Var.H = true;
                }
            }
            z3 = false;
            i2 = 0;
            i3 = 0;
        }
        ou7Var.C = z3;
        if (!ou7Var.w) {
            if (i != 2) {
                if (i == 0) {
                }
                ou7Var.v = r1;
                if (i != 0 || i == 1) {
                    J1(i);
                }
            }
            boolean z7 = true;
            ou7Var.v = z7;
            if (i != 0) {
            }
            J1(i);
        }
        boolean z8 = z6 & ((ou7Var.w || ou7Var.h == null) ? false : true);
        if (z8) {
            i4 = 0;
            ou7Var.h.g3.O(false);
        } else {
            i4 = 0;
            Z1(ou7Var);
        }
        if (z2 && !ou7Var.w && (nu7Var3 = ou7Var.h) != null) {
            nu7Var3.B0(i4);
        }
        if (i == 0 && !ou7Var.w && (z2 || z8)) {
            this.f0 = System.currentTimeMillis();
            pk7.u1(this.currentAccount).a4.edit().putLong("news_for_you_viewed", this.f0).remove("news_for_you_post").apply();
        }
        if (z8 && (nu7Var2 = ou7Var.h) != null) {
            nu7Var2.getViewTreeObserver().addOnPreDrawListener(new jb(nu7Var2, (byte) 6));
            nu7Var2.invalidate();
        }
        if (!z2 || (hu7Var = ou7Var.j) == null) {
            b = 0;
        } else {
            b = 0;
            hu7Var.setRefreshing(false);
        }
        if (i == 1 && (nu7Var = ou7Var.h) != null) {
            nu7Var.post(new cu7(this, ou7Var, b));
        }
        if (i == 0) {
            if (z2 && !this.f && !P0(ou7Var)) {
                HashSet hashSet = this.d;
                hashSet.clear();
                hashSet.addAll(this.e);
            }
            z4 = true;
            a2(true);
        } else {
            z4 = true;
        }
        if (i == 0 || i == z4) {
            c2(i, z4);
        }
        if (z2) {
            s0(i);
        }
        nu7 nu7Var4 = ou7Var.h;
        if (nu7Var4 != null) {
            nu7Var4.post(new pt7(this, i, (byte) 3));
        }
    }

    public final void h1(ou7 ou7Var, int i, zm7 zm7Var) {
        if (this.h) {
            return;
        }
        ou7Var.D = false;
        ou7Var.E = true;
        if (zm7Var != null) {
            ArrayList arrayList = zm7Var.c;
            ArrayList arrayList2 = zm7Var.b;
            ArrayList arrayList3 = zm7Var.a;
            if (!arrayList2.isEmpty()) {
                getMessagesController().m4(arrayList2, true);
            }
            if (!arrayList.isEmpty()) {
                getMessagesController().f4(arrayList, true);
            }
            if (i == 0 && this.f0 == 0) {
                this.f0 = zm7Var.f;
            }
            boolean z = i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.f0) >= 3600000;
            if (z && !ou7Var.u) {
                ou7Var.A = true;
            }
            if (ou7Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    i0(ou7Var, (TLRPC.Message) obj, -1);
                }
                ou7Var.I = zm7Var.d;
                ou7Var.J = zm7Var.e;
                ou7Var.u = true;
                nu7 nu7Var = ou7Var.h;
                if (nu7Var != null) {
                    nu7Var.g3.O(false);
                    if (i == 0) {
                        nu7 nu7Var2 = this.b[0].h;
                        String string = pk7.u1(this.currentAccount).a4.getString("news_for_you_post", null);
                        if (nu7Var2 != null) {
                            jmc jmcVar = nu7Var2.g3;
                            if (string != null) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= jmcVar.E.size()) {
                                        break;
                                    }
                                    ykc G = jmcVar.G(i3);
                                    if (G != null) {
                                        Object obj2 = G.H;
                                        if ((obj2 instanceof fc7) && string.equals(F1(((fc7) obj2).k))) {
                                            nu7Var2.f3.g1(i3, pk7.u1(this.currentAccount).a4.getInt("news_for_you_offset", 0));
                                            break;
                                        }
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                    ou7Var.h.post(new pt7(this, i, (byte) 4));
                }
                t1(i);
                return;
            }
        }
        if (!ou7Var.u) {
            r1(i, false);
        } else if (ou7Var.G) {
            t1(i);
        }
    }

    public final boolean i0(ou7 ou7Var, TLRPC.Message message, int i) {
        byte b = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = fc7.E0(message) + ":" + message.id;
            HashSet hashSet = ou7Var.b;
            ArrayList arrayList = ou7Var.a;
            if (hashSet.add(str)) {
                fc7 fc7Var = new fc7(this.currentAccount, message, false, false);
                if (ou7Var == this.b[2]) {
                    fc7Var.W5(this.R, true);
                }
                HashMap hashMap = ou7Var.e;
                String F1 = F1(message);
                int i2 = message.id;
                Integer num = (Integer) hashMap.get(F1);
                if (num == null || i2 < num.intValue()) {
                    hashMap.put(F1, Integer.valueOf(i2));
                }
                if (message.grouped_id != 0) {
                    long E0 = fc7.E0(fc7Var.k);
                    long j = fc7Var.k.grouped_id;
                    int i3 = 0;
                    while (true) {
                        IdentityHashMap identityHashMap = ou7Var.c;
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i3);
                        if (obj instanceof fc7) {
                            fc7 fc7Var2 = (fc7) obj;
                            TLRPC.Message message2 = fc7Var2.k;
                            if (message2.grouped_id == j && fc7.E0(message2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(fc7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = ho4.t(fc7Var2);
                                }
                                arrayList2.add(fc7Var);
                                Collections.sort(arrayList2, new wt7(b));
                                if (!TextUtils.isEmpty(fc7Var2.k.message) || TextUtils.isEmpty(fc7Var.k.message)) {
                                    fc7Var = fc7Var2;
                                } else {
                                    identityHashMap.remove(fc7Var2);
                                    arrayList.set(i3, fc7Var);
                                }
                                identityHashMap.put(fc7Var, arrayList2);
                                return true;
                            }
                        }
                        i3++;
                    }
                }
                if (i < 0) {
                    arrayList.add(fc7Var);
                    return true;
                }
                arrayList.add(i, fc7Var);
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ dd4 i1(Context context, boolean z) {
        return new dd4(this.resourceProvider, context, !z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // pq6
    public final y55 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j1(TLObject tLObject, TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(tLMethod_feed_setInterestCategories.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = tLMethod_feed_setInterestCategories.category_ids;
            TL_feed.TL_interestCategories f = kv7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                kv7.e(i).r(i);
            }
            this.s = true;
            ou7[] ou7VarArr = this.b;
            for (int size = ou7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (ou7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    ou7VarArr[0].a.remove(size);
                }
            }
            Z1(ou7VarArr[0]);
            b41 Q = j41.b0(this).Q(R.raw.contact_check, 36, wi6.M0(2131747894, null));
            f31 f31Var = Q.e;
            Q.l = true;
            f31Var.pillStyle = true;
            f31Var.f();
            if (f31Var instanceof i31) {
                int themedColor = getThemedColor(p0c.qj);
                ((i31) f31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            m0c.x(null, 2131747895, j41.b0(this), null);
        }
        a2(true);
    }

    public final void k0(boolean z) {
        if (this.k0 != 0) {
            return;
        }
        if (this.p0 == null) {
            this.p0 = V1();
        }
        int i = this.currentAccount;
        byte b = 1;
        if (!pk7.u1(i).a4.getBoolean("news_src_archive_answered", false)) {
            pk7.u1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        kv7 e = kv7.e(i);
        e.a = z;
        e.q(i);
        if (U1() != 2) {
            this.k0 = (byte) 1;
        }
        this.o0 = false;
        Z1(this.b[1]);
        kv7.l(this.currentAccount, new rt7(this, b));
    }

    public final void k1() {
        uk5.V0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void l0(boolean z) {
        if (this.s0) {
            return;
        }
        if (z) {
            kv7.o(this.currentAccount, this.t0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!pk7.u1(i).a4.getBoolean("news_tr_answered", false)) {
            pk7.u1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        kv7 e = kv7.e(i);
        e.d = z;
        e.q(i);
        this.s0 = true;
        Z1(this.b[0]);
        a2(true);
        if (z) {
            kv7.k(this.currentAccount, new rt7(this, b));
        } else {
            bm.h3(new qt7(this, (byte) 4), 420L);
        }
        n0();
    }

    public final void l1(g16 g16Var, tu7 tu7Var) {
        g16Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = tu7Var.b;
            j41 b0 = j41.b0(this);
            k0c k0cVar = this.resourceProvider;
            qt7 qt7Var = new qt7(this, (byte) 6);
            bu7 bu7Var = new bu7(this, tu7Var, (byte) 3);
            int i2 = mm9.r1;
            if (parentActivity == null) {
                return;
            }
            TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tLMethod_messages_reportSponsoredMessage.random_id = bArr;
            tLMethod_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_reportSponsoredMessage, new x75(parentActivity, k0cVar, 0L, bArr, bu7Var, b0, qt7Var, i));
        }
    }

    public final void m0(int i) {
        View m;
        float S0;
        ku7 ku7Var = this.Y[i];
        nu7 nu7Var = this.b[i].h;
        if (ku7Var == null || nu7Var == null || (m = nu7Var.f3.m(ku7Var.e)) == null) {
            return;
        }
        boolean z = ku7Var.h;
        pu7 pu7Var = this.V;
        if (z) {
            float S02 = S0(m, -1.0f);
            float f = ku7Var.i - (ku7Var.j * S02);
            float f2 = ku7Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (pu7Var.a - f2) / (1.0f - f2)));
            float f3 = ku7Var.n;
            float f4 = 1.0f - max;
            S0 = f3 - (Math.max(0.0f, f3 - ku7Var.l) * f4);
            float f5 = ku7Var.o;
            float max2 = (Math.max(0.0f, ku7Var.m - f5) * f4) + f5;
            if (f + S02 > max2) {
                f = max2 - S02;
            }
            if (f >= S0) {
                S0 = f;
            }
        } else {
            if (!ku7Var.d) {
                ku7Var.b = Math.round(r2) - ((ku7Var.f + ku7Var.g) - (S0(m, pu7Var.b) / 2.0f));
                ku7Var.d = true;
            }
            S0 = ((ku7Var.f + ku7Var.g) - (S0(m, -1.0f) / 2.0f)) + ku7Var.b;
        }
        ku7Var.a = S0;
        ku7Var.c = true;
        nu7Var.f3.g1(ku7Var.e, Math.round(S0) - nu7Var.getPaddingTop());
    }

    public final /* synthetic */ void m1() {
        if (this.s0) {
            return;
        }
        this.r0 = true;
        HashSet hashSet = this.t0;
        hashSet.clear();
        HashSet g = kv7.g(this.currentAccount);
        if (g == null) {
            g = kv7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(yv7.l(this.currentAccount));
        Z1(this.b[0]);
        a2(true);
    }

    public final void n0() {
        for (ou7 ou7Var : this.b) {
            if (ou7Var.h != null) {
                for (int i = 0; i < ou7Var.h.getChildCount(); i++) {
                    View childAt = ou7Var.h.getChildAt(i);
                    if (childAt instanceof cd4) {
                        ((cd4) childAt).D(true);
                    }
                }
            }
        }
        X1(0);
    }

    public final void n1(String str) {
        if (str.equals(yv7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.t0;
        if (equals) {
            e9f.b(this, sd4.P, yv7.l(this.currentAccount), new HashSet(hashSet), null, new rt7(this, (byte) 6));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        Z1(this.b[0]);
        a2(true);
    }

    public final /* synthetic */ void o1() {
        this.glassEngine.g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.N) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        x0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        tr5 tr5Var = this.parentLayout;
        if (tr5Var == null || !((ActionBarLayout) tr5Var).v()) {
            T0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, xw7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, xw7.R);
        getNotificationCenter().b(this, xw7.S);
        getNotificationCenter().b(this, xw7.r);
        p1();
        this.h0 = kv7.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new TLMethod_feed_getSettings(), new jx0(i2, (byte) 3));
        this.f0 = pk7.u1(this.currentAccount).a4.getLong("news_for_you_viewed", 0L);
        while (true) {
            ae4[] ae4VarArr = this.Z;
            if (i >= ae4VarArr.length) {
                break;
            }
            ae4VarArr[i] = new ae4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        bm.h3(this.a0, 100L);
        String i3 = be4.i(this.currentAccount);
        if (i3 != null) {
            be4.e.postRunnable(new fx2(i3, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.C0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((ru7) it.next()).b);
        }
        hashMap.clear();
        T0();
        this.h = true;
        bm.r(this.a0);
        ke4 ke4Var = this.b0;
        ke4Var.e &= ke4Var.d;
        ke4Var.b();
        for (ae4 ae4Var : this.Z) {
            ae4Var.a.b(false);
            ae4Var.a();
        }
        l1b l1bVar = this.V.c;
        if (l1bVar != null) {
            l1bVar.d();
        }
        Iterator it2 = this.W.values().iterator();
        while (it2.hasNext()) {
            l1b l1bVar2 = ((pu7) it2.next()).c;
            if (l1bVar2 != null) {
                l1bVar2.d();
            }
        }
        Iterator it3 = this.X.values().iterator();
        while (it3.hasNext()) {
            l1b l1bVar3 = ((pu7) it3.next()).c;
            if (l1bVar3 != null) {
                l1bVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        qt7 qt7Var = this.S;
        if (qt7Var != null) {
            bm.r(qt7Var);
        }
        getNotificationCenter().n(this, xw7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, xw7.R);
        getNotificationCenter().n(this, xw7.S);
        getNotificationCenter().n(this, xw7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (ou7 ou7Var : this.b) {
            cu7 cu7Var = ou7Var.K;
            if (cu7Var != null) {
                bm.r(cu7Var);
                ou7Var.K.run();
            }
            ou7Var.h = null;
            ou7Var.i = null;
            ou7Var.j = null;
            ou7Var.k = null;
            ou7Var.l = null;
            ou7Var.m = null;
            ou7Var.n = null;
            ou7Var.o = null;
            ou7Var.p = null;
            ou7Var.q = null;
            ou7Var.r = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.g0) {
            K1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        ks1 ks1Var;
        super.onResume();
        tr5 tr5Var = this.parentLayout;
        if (tr5Var == null || !((ActionBarLayout) tr5Var).v()) {
            T0();
        }
        v0();
        if (!this.d0 || (ks1Var = this.x) == null) {
            return;
        }
        t1(ks1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            u55 u55Var = this.a;
            if (u55Var != null) {
                u55Var.a(getThemedColor(p0c.X5));
            }
            am3 am3Var = this.E;
            if (am3Var != null) {
                am3Var.updateColors();
            }
            getThemedColor(p0c.h6);
            for (int i = 0; i < 2; i++) {
                ou7 ou7Var = this.b[i];
                int i2 = p0c.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = ou7Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = ou7Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = ou7Var.m;
                if (linearLayout != null) {
                    int M = bm.M(19.0f);
                    int themedColor2 = getThemedColor(p0c.xi);
                    int p1 = p0c.p1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(p0c.h0(M, M, M, M, themedColor2, p1, p1));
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
            T0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.E0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        wb wbVar2 = this.E0;
        if (z) {
            f = 1.0f - f;
        }
        wbVar2.setAlpha(f);
    }

    @Override // xfd
    public final void p(bhd bhdVar) {
        int i = bhdVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        a2(false);
    }

    public final void p1() {
        if (this.h || pk7.u1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        pk7 messagesController = getMessagesController();
        if (messagesController.V1.get(1) || messagesController.W0(1).size() >= 1000) {
            return;
        }
        boolean z = messagesController.W1.get(1);
        boolean z2 = !z;
        if (z && messagesController.X1.get(1)) {
            return;
        }
        messagesController.f3(1, -1, 100, z2, null);
    }

    public final void q0(ee4 ee4Var, boolean z, String str) {
        this.b0.a(ee4Var, z, PhotoViewer.D0() && PhotoViewer.s0().W0());
        be4.c(this.currentAccount, ee4Var, str);
    }

    public final void q1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TLMethod_feed_getInterestCategories(), new vt7(this, (byte) 0)), this.classGuid);
    }

    public final void r0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().m4(arrayList, false);
        getMessagesController().f4(arrayList2, false);
        getMessagesStorage().q1(arrayList, arrayList2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r1(int i, boolean z) {
        TLMethod_feed_getForYou tLMethod_feed_getForYou;
        hu7 hu7Var;
        ou7 ou7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (ou7Var.t) {
            ou7Var.x |= z;
            return;
        }
        if (z || !ou7Var.v) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.R)) {
                    return;
                }
                if (!z && (this.S != null || !ou7Var.u)) {
                    return;
                }
            }
            String str = this.R;
            ou7Var.y = z;
            ou7Var.z = z;
            if (z) {
                ou7Var.f.clear();
                ou7Var.H = false;
                if (i == 0 || i == 1) {
                    c2(i, true);
                }
            }
            if (z && (hu7Var = ou7Var.j) != null) {
                hu7Var.setRefreshing(true);
            }
            ou7Var.t = true;
            ou7Var.B = false;
            ou7Var.w = false;
            Z1(ou7Var);
            if (z) {
                I1(i);
            }
            boolean z2 = i == 0 && ou7Var.A;
            if (i == 0 || i == 2) {
                TLMethod_feed_getForYou tLMethod_feed_getForYou2 = new TLMethod_feed_getForYou();
                tLMethod_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tLMethod_feed_getForYou2.query = str;
                }
                tLMethod_feed_getForYou2.refresh = z2;
                ou7Var.A = false;
                tLMethod_feed_getForYou = tLMethod_feed_getForYou2;
            } else {
                TLMethod_feed_getFeed tLMethod_feed_getFeed = new TLMethod_feed_getFeed();
                tLMethod_feed_getFeed.limit = 30;
                tLMethod_feed_getFeed.offset_position = z ? null : ou7Var.I;
                tLMethod_feed_getForYou = tLMethod_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_getForYou, new uf1(this, ou7Var, i, z2, str, z)), this.classGuid);
        }
    }

    public final void s0(int i) {
        this.D0[i] = -1;
        ou7 ou7Var = this.b[i];
        Iterator it = this.C0.entrySet().iterator();
        while (it.hasNext()) {
            ru7 ru7Var = (ru7) ((Map.Entry) it.next()).getValue();
            if (ru7Var.c == i) {
                ArrayList arrayList = ou7Var.a;
                fc7 fc7Var = ru7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == fc7Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(ru7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void s1(ou7 ou7Var) {
        nu7 nu7Var;
        int i;
        int i2;
        if (this.h || (nu7Var = ou7Var.h) == null) {
            return;
        }
        int K0 = nu7Var.f3.K0();
        int M0 = ou7Var.h.f3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                ykc G = ou7Var.h.g3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof fc7) {
                        TLRPC.Message message2 = ((fc7) obj).k;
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
                if (W0(feedPosition, ou7Var.J)) {
                    ou7Var.J = feedPosition;
                    en7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new ki7((Object) messagesStorage, (Object) ou7Var.I, (Object) ou7Var.J, (byte) 8));
                    byte b = 1;
                    c2(1, true);
                    cu7 cu7Var = ou7Var.K;
                    if (cu7Var != null) {
                        bm.r(cu7Var);
                    }
                    cu7 cu7Var2 = new cu7(this, ou7Var, b);
                    ou7Var.K = cu7Var2;
                    bm.h3(cu7Var2, 500L);
                }
            }
        }
    }

    public final ku7 t0(int i) {
        int U;
        nu7 nu7Var = this.b[i].h;
        if (nu7Var == null || nu7Var.getChildCount() == 0 || !nu7Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (nu7Var.getHeight() - nu7Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < nu7Var.getChildCount(); i2++) {
            View childAt = nu7Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                ku7 ku7Var = new ku7();
                ku7Var.e = U;
                ku7Var.f = height;
                ku7Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return ku7Var;
            }
        }
        return null;
    }

    public final void t1(int i) {
        if (this.h) {
            return;
        }
        if (i == 0) {
            z1();
            return;
        }
        if (i == 1) {
            ou7[] ou7VarArr = this.b;
            ou7 ou7Var = ou7VarArr[1];
            if (!ou7Var.E) {
                ou7Var.G = true;
                return;
            }
            ou7Var.G = false;
            if (!Q0(ou7Var) || ou7Var.t || ou7Var.F) {
                return;
            }
            ou7 ou7Var2 = ou7VarArr[1];
            ou7Var2.F = true;
            TLMethod_feed_getFeed tLMethod_feed_getFeed = new TLMethod_feed_getFeed();
            tLMethod_feed_getFeed.limit = 30;
            tLMethod_feed_getFeed.offset_position = null;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_getFeed, new ze7(this, ou7Var2, (byte) 3)), this.classGuid);
        }
    }

    public final void u0(int i, fc7 fc7Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        yv7 yv7Var = this.q0;
        if (i != 0 || fc7Var == null || yv7Var.k(fc7Var.k) != 2 || (j = yv7Var.j(fc7Var.k)) == null || "?".equals(j)) {
            return;
        }
        bic bicVar = getMessagesController().l4;
        String l = yv7.l(this.currentAccount);
        bicVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (fc7Var == null) {
            str = null;
        } else {
            str = fc7.E0(fc7Var.k) + "_" + fc7Var.i1();
        }
        j47.u(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((fc7Var == null || fc7Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(fc7Var != null ? fc7Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(fc7Var == null ? 0 : fc7Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (fc7Var == null || fc7Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = fc7Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long E0 = fc7.E0(fc7Var.k);
        thc thcVar = new thc();
        thcVar.a = message.edit_date;
        thcVar.b = j;
        thcVar.c = l;
        thcVar.d = message.translatedText;
        synchronized (bicVar.w) {
            bicVar.w.put(E0 + "_" + message.id, thcVar);
        }
        Log.d("NEWSTR", "premium=" + bicVar.getUserConfig().p() + " chatTr=" + bicVar.r() + " avail=" + bicVar.v(E0) + " hasSetting=" + bicVar.a.indexOfKey(E0) + " hidden=" + bicVar.z(E0) + " restricted=" + bicVar.w(j) + " chatTo=" + bicVar.m(E0));
        if (!bicVar.getUserConfig().p() || !bicVar.r() || !bicVar.v(E0) || bicVar.a.indexOfKey(E0) >= 0 || bicVar.z(E0) || bicVar.w(j)) {
            return;
        }
        synchronized (bicVar) {
            bicVar.b.add(Long.valueOf(E0));
            bicVar.e.put(Long.valueOf(E0), j);
            if (!l.equals(bicVar.m(E0))) {
                bicVar.d.put(Long.valueOf(E0), l);
            }
            bicVar.a.put(E0, Boolean.TRUE);
        }
        bicVar.I();
        ArrayList arrayList = (ArrayList) bicVar.n.U.f(E0);
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                fc7 fc7Var2 = (fc7) obj;
                if (fc7Var2 != null && bicVar.a(fc7Var2.k) && fc7Var2.s6(false)) {
                    xw7.f(bicVar.currentAccount).k(2, 0);
                }
            }
        }
        xw7.f(bicVar.currentAccount).k(xw7.R1, Long.valueOf(E0), Boolean.TRUE);
    }

    public final void u1() {
        int i = 0;
        ou7 ou7Var = this.b[0];
        while (true) {
            nu7 nu7Var = ou7Var.h;
            if (nu7Var == null || i >= nu7Var.getChildCount()) {
                return;
            }
            View childAt = ou7Var.h.getChildAt(i);
            if (childAt instanceof cd4) {
                cd4 cd4Var = (cd4) childAt;
                if (cd4Var.getMessage() != null) {
                    ou7Var.g.add(F1(cd4Var.getMessage().k));
                }
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // pq6
    public final void v() {
        int currentPosition;
        if (this.O) {
            currentPosition = 2;
        } else {
            ks1 ks1Var = this.x;
            currentPosition = ks1Var != null ? ks1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            ou7[] ou7VarArr = this.b;
            if (ou7VarArr[currentPosition].h != null) {
                if (currentPosition == 1 && ou7VarArr[1].H) {
                    x1(1);
                } else {
                    L1(currentPosition);
                }
            }
        }
    }

    public final void v0() {
        int i = this.w;
        int i2 = hqa.T0;
        if (i != i2) {
            this.w = i2;
            for (ou7 ou7Var : this.b) {
                nu7 nu7Var = ou7Var.h;
                if (nu7Var != null) {
                    nu7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < ou7Var.h.getChildCount(); i3++) {
                        View childAt = ou7Var.h.getChildAt(i3);
                        if (childAt instanceof cd4) {
                            cd4 cd4Var = (cd4) childAt;
                            if (cd4Var.G0 != hqa.T0) {
                                fc7 fc7Var = cd4Var.R;
                                if (fc7Var != null) {
                                    cd4Var.x(fc7Var, cd4Var.S);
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

    public final void v1() {
        if (this.h) {
            return;
        }
        w1();
        pu7 pu7Var = this.V;
        if (pu7Var.b()) {
            return;
        }
        Iterator it = this.W.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            pu7 pu7Var2 = (pu7) it.next();
            if (pu7Var2.b()) {
                z = true;
            } else if (pu7Var2.b == pu7Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            z |= ((pu7) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.Y, (Object) null);
        ou7[] ou7VarArr = this.b;
        for (ou7 ou7Var : ou7VarArr) {
            nu7 nu7Var = ou7Var.h;
            if (vu8.B(nu7Var)) {
                int i = nu7.D3;
                nu7Var.T1();
            }
        }
        for (int i2 = 0; i2 < ou7VarArr.length; i2++) {
            C1(i2);
            A1(i2);
        }
    }

    public final void w0(int i) {
        ou7 ou7Var = this.b[i];
        ou7Var.a.clear();
        ou7Var.b.clear();
        ou7Var.c.clear();
        ou7Var.d.clear();
        ou7Var.e.clear();
        ou7Var.g.clear();
        ou7Var.q = null;
        ou7Var.s = Utilities.b.nextInt(3);
        ou7Var.I = null;
        ou7Var.v = false;
        ou7Var.L.clear();
        uu7 g0 = g0(i);
        if (g0 != null) {
            g0.d.clear();
        }
    }

    public final void w1() {
        int i = 0;
        while (true) {
            ou7[] ou7VarArr = this.b;
            if (i >= ou7VarArr.length) {
                return;
            }
            nu7 nu7Var = ou7VarArr[i].h;
            if (nu7Var != null) {
                for (int i2 = 0; i2 < nu7Var.getChildCount(); i2++) {
                    View childAt = nu7Var.getChildAt(i2);
                    if (childAt instanceof cd4) {
                        ((cd4) childAt).B();
                    } else if (childAt instanceof mc4) {
                        ((mc4) childAt).p();
                    }
                }
                m0(i);
            }
            i++;
        }
    }

    public final void x0() {
        am3 am3Var = this.E;
        if (am3Var == null || !this.N) {
            return;
        }
        am3Var.post(new hb7(am3Var, (byte) 16));
        this.E.r.getText().clear();
        bm.x1(this.E.r);
        this.E.r.clearFocus();
        this.E.setCloseButtonVisible(false);
        R1(false);
    }

    public final void x1(int i) {
        if (i == 0 || i == 1) {
            ou7 ou7Var = this.b[i];
            if (!ou7Var.H) {
                ou7Var.f.clear();
                c2(i, true);
                L1(i);
            } else {
                ou7Var.A = i == 0;
                ou7Var.C = true;
                ou7Var.H = false;
                c2(i, true);
                r1(i, true);
            }
        }
    }

    public final void y0(String str) {
        if (bm.g(str)) {
            j41.b0(this).i(wi6.M0(2131743671, null)).j();
        }
    }

    public final void y1(tu7 tu7Var) {
        uu7 uu7Var;
        if (TextUtils.isEmpty(tu7Var.f) || getParentActivity() == null) {
            return;
        }
        uu7[] uu7VarArr = this.u0;
        int length = uu7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                uu7Var = null;
                break;
            }
            uu7Var = uu7VarArr[i];
            if (uu7Var != null && (uu7Var.d.contains(tu7Var) || uu7Var.c.contains(tu7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (uu7Var != null) {
            TLMethod_messages_clickSponsoredMessage tLMethod_messages_clickSponsoredMessage = new TLMethod_messages_clickSponsoredMessage();
            tLMethod_messages_clickSponsoredMessage.random_id = tu7Var.b.random_id;
            tLMethod_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(uu7Var.a).sendRequest(tLMethod_messages_clickSponsoredMessage, null);
        }
        s11.t(getParentActivity(), Uri.parse(tu7Var.f), true, false, false, null, null, false, getMessagesController().n4.P2.f, false, false);
    }

    public final FrameLayout z0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(bm.M(24.0f), bm.M(24.0f), bm.M(24.0f), bm.M(24.0f));
        frameLayout.addView(linearLayout, o6f.e(-1, -2, 17));
        mf0 mf0Var = new mf0(context);
        linearLayout.addView(mf0Var, o6f.r(xw7.N1, xw7.N1, 1));
        uz6.e0(this.currentAccount).g2(mf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(i == 1 ? 2131747906 : i == 2 ? 2131747907 : 2131747908, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        r1c.X(textView, p0c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView j = nu9.j(linearLayout, textView, o6f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        j.setText(wi6.M0(i == 1 ? 2131747909 : i == 2 ? 2131747910 : 2131747911, null));
        j.setTextSize(14.0f);
        r1c.X(j, p0c.s6, getResourceProvider());
        j.setGravity(17);
        linearLayout.addView(j, o6f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void z1() {
        ou7 ou7Var = this.b[0];
        if (ou7Var.E && !ou7Var.y && Q0(ou7Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.f0);
            if (max >= 600000) {
                if (max < 3600000) {
                    ou7Var.H = true;
                    c2(0, true);
                    return;
                }
                w0(0);
                ou7Var.u = false;
                ou7Var.w = false;
                ou7Var.H = false;
                ou7Var.A = true;
                ou7Var.B = ou7Var.t;
                this.Y[0] = null;
                nu7 nu7Var = ou7Var.h;
                if (nu7Var != null) {
                    nu7Var.I0();
                    ou7Var.h.g3.O(false);
                    ou7Var.h.B0(0);
                }
                f2();
                c2(0, false);
                a2(true);
                s0(0);
                I1(0);
                r1(0, false);
            }
        }
    }

    @Override // xfd
    public final void w() {
    }
}

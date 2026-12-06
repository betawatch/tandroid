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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rr7 extends e implements vn6, ut7, w9d {
    public static final ld4 E0 = new ld4(null, 0, null);
    public final HashMap A0;
    public final int[] B0;
    public vb C0;
    public nm0 D0;
    public kl3 E;
    public float F;
    public ValueAnimator G;
    public int H;
    public gy8 I;
    public g61 J;
    public Boolean K;
    public gr7 L;
    public hta M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public rq7 S;
    public gta T;
    public boolean U;
    public final or7 V;
    public final HashMap W;
    public final HashMap X;
    public final jr7[] Y;
    public final jd4[] Z;
    public n35 a;
    public final rq7 a0;
    public final nr7[] b;
    public final td4 b0;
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
    public final at7 o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final HashSet r0;
    public boolean s;
    public final tr7[] s0;
    public d99 t0;
    public d99 u0;
    public int v0;
    public int w;
    public boolean w0;
    public os1 x;
    public boolean x0;
    public er7 y;
    public int y0;
    public uk5 z0;

    public rr7() {
        super(null);
        byte b = 0;
        this.b = new nr7[]{new nr7(), new nr7(), new nr7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = fma.R0;
        this.R = "";
        boolean z = qh7.e1().getBoolean("news_expanded", false);
        this.U = z;
        float f = z ? 1.0f : 0.0f;
        this.V = new or7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new jr7[3];
        this.Z = new jd4[3];
        this.a0 = new rq7(this, (byte) 12);
        this.b0 = new td4(new du3((byte) 23), new ed4(kd4.i(this.currentAccount), b));
        this.e0 = -1;
        this.j0 = new HashSet();
        this.k0 = new HashSet();
        this.l0 = 1;
        this.o0 = new at7(this.currentAccount, new sq7(this, (byte) 6));
        this.r0 = new HashSet();
        this.s0 = new tr7[2];
        this.v0 = -1;
        this.y0 = -1;
        this.A0 = new HashMap();
        this.B0 = new int[]{-1, -1, -1};
    }

    public static String D1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(k97.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static boolean O0(nr7 nr7Var) {
        ArrayList arrayList = nr7Var.a;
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

    public static boolean P0(nr7 nr7Var) {
        ArrayList arrayList = nr7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof k97) {
                return true;
            }
        }
        return false;
    }

    public static float R0(View view, float f) {
        int height;
        if (view instanceof mc4) {
            mc4 mc4Var = (mc4) view;
            if (f < 0.0f) {
                f = mc4Var.getProgress();
            }
            height = ul.W1(Math.max(0.0f, Math.min(1.0f, f)), mc4Var.g0, mc4Var.h0);
        } else {
            if (view instanceof vb4) {
                vb4 vb4Var = (vb4) view;
                if (f < 0.0f) {
                    f = vb4Var.getProgress();
                }
                return (1.0f - vb4Var.g0) * ul.W1(Math.max(0.0f, Math.min(1.0f, f)), vb4Var.S.p, vb4Var.T.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static void U1(nr7 nr7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = nr7Var.a;
            HashSet hashSet = nr7Var.b;
            if (i >= arrayList.size()) {
                return;
            }
            if ((arrayList.get(i) instanceof k97) && (i2 = i2 + 1) > 300) {
                int i3 = i - 1;
                k97 k97Var = (k97) arrayList.remove(i);
                ArrayList arrayList2 = (ArrayList) nr7Var.c.remove(k97Var);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        k97 k97Var2 = (k97) obj;
                        if (k97Var2 != null && k97Var2.k != null) {
                            hashSet.remove(k97.B0(k97Var2.k) + ":" + k97Var2.k.id);
                        }
                    }
                } else if (k97Var.k != null) {
                    hashSet.remove(k97.B0(k97Var.k) + ":" + k97Var.k.id);
                }
                i = i3;
            }
            i++;
        }
    }

    public static boolean V0(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
        int i;
        int i2;
        if (feedPosition2 == null || (i = feedPosition.date) > (i2 = feedPosition2.date)) {
            return true;
        }
        return i == i2 && feedPosition.id > feedPosition2.id;
    }

    public static void h0(zc4 zc4Var, int i, HashSet hashSet) {
        ArrayList arrayList = zc4Var.i;
        String l = at7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = at7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = tcc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = at7.i(((lcc) obj).a);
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
            String A0 = jbc.A0(jbc.F0(str3, null, null, true));
            if (A0 == null) {
                A0 = str3;
            }
            arrayList.add(new xc4(A0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                zc4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131747940, null).concat(" ￼"));
        ro2 ro2Var = new ro2(R.drawable.news_chevron_down, 2);
        ro2Var.c(ul.M(12.0f));
        spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new xc4(spannableStringBuilder, "more", null));
    }

    public static void j0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(n63.h).withEndAction(z ? null : new ub7(viewGroup, (byte) 11)).start();
    }

    public static void o0(nr7 nr7Var, List list, ld4 ld4Var) {
        HashMap hashMap = nr7Var.d;
        if (ld4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(D1(message))) {
                    hashMap.put(D1(message), ld4Var);
                }
            }
        }
    }

    public static TLRPC.Message x1(ArrayList arrayList) {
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

    public static String z1(int i, k97 k97Var) {
        return i + "_" + k97.B0(k97Var.k) + "_" + k97Var.f1();
    }

    public final void A0(Context context, int i) {
        nr7 nr7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        pr7 pr7Var = new pr7(context);
        nm0 nm0Var = this.D0;
        nm0 nm0Var2 = nm0Var;
        if (nm0Var == null) {
            n35 n35Var = new n35();
            this.a = n35Var;
            n35Var.a(getThemedColor(svb.d6));
            nm0 nm0Var3 = new nm0(n35Var, n35Var, n35Var);
            this.D0 = nm0Var3;
            nm0Var2 = nm0Var3;
        }
        lm0 c = nm0Var2.c(pr7Var, new em0(svb.d6, this.resourceProvider), false);
        c.r(ul.M(8.0f));
        c.s(ul.M(22.0f));
        pr7Var.setBackground(c);
        pr7Var.setPadding(ul.M(11.0f), ul.M(11.0f), ul.M(11.0f), ul.M(11.0f));
        b7f.b(pr7Var, 0.02f, 1.2f);
        int i2 = svb.Hi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(ul.M(14.0f), 0, ul.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = ul.M(19.0f);
        int themedColor2 = getThemedColor(svb.Di);
        int r1 = svb.r1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(svb.i0(M, M, M, M, themedColor2, r1, r1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, n0f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(ul.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(fg6.M0(2131747975, null));
        linearLayout.addView(textView, n0f.t(-2, -2, 16, 5, 0, 0, 0));
        pr7Var.addView(linearLayout, n0f.e(-2, -1, 17));
        pr7Var.setOnClickListener(new w0(this, i, (byte) 14));
        pr7Var.setVisibility(4);
        pr7Var.setAlpha(0.0f);
        frameLayout.addView(pr7Var, n0f.e(-2, -1, 17));
        nr7Var.j = frameLayout;
        nr7Var.k = pr7Var;
        nr7Var.l = linearLayout;
        nr7Var.m = imageView;
        nr7Var.n = textView;
        nr7Var.o = Boolean.FALSE;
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
    public final void A1(int i) {
        hhc hhcVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<k97> arrayList;
        TLRPC.PhotoSize x;
        kc4 kc4Var;
        if (this.h || i < 0) {
            return;
        }
        nr7[] nr7VarArr = this.b;
        if (i < nr7VarArr.length) {
            nr7 nr7Var = nr7VarArr[i];
            mr7 mr7Var = nr7Var.g;
            ArrayList arrayList2 = nr7Var.a;
            if (mr7Var == null || (hhcVar = mr7Var.h3) == null || arrayList2.isEmpty() || (M0 = mr7Var.g3.M0()) < 0) {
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
                    yfc G = hhcVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof k97) {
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
                df4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof k97) {
                        i4++;
                        k97 k97Var = (k97) obj2;
                        ArrayList arrayList3 = (ArrayList) nr7Var.c.get(k97Var);
                        or7 or7Var = (or7) this.W.get(z1(i, k97Var));
                        if (or7Var == null) {
                            or7Var = this.V;
                        }
                        boolean z2 = or7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(k97Var);
                        ?? r9 = z;
                        for (k97 k97Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = mc4.R0;
                                int Z0 = z2 ? ul.Z0(z) : ul.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = mc4.s(k97Var2);
                                nr7 nr7Var2 = nr7Var;
                                if (s != null) {
                                    TLRPC.PhotoSize x2 = df4.x(s.sizes, Z0, z3, null, true);
                                    if (x2 != null && x2.location != null) {
                                        kc4Var = new kc4(sr5.i(x2, s), x2);
                                    }
                                    kc4Var = null;
                                } else {
                                    TLRPC.Document F0 = k97Var2.F0();
                                    if (F0 != null && (x = df4.x(F0.thumbs, Z0, z3, null, true)) != null && x.location != null) {
                                        kc4Var = new kc4(sr5.c(x, F0), x);
                                    }
                                    kc4Var = null;
                                }
                                if (kc4Var == null) {
                                    nr7Var = nr7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = kc4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String s2 = df4.s(null, photoSize);
                                    if (!TextUtils.isEmpty(s2)) {
                                        HashMap hashMap = this.A0;
                                        if (!hashMap.containsKey(s2)) {
                                            fileLoader.getClass();
                                            if (!df4.L(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(s2, new qr7(k97Var, photoSize, i));
                                                fileLoader.X(kc4Var.a, k97Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    nr7Var = nr7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    nr7Var = nr7Var;
                    z = false;
                }
            }
        }
    }

    @Override // vn6
    public final q35 B() {
        return getBaseSimpleGlass().f();
    }

    public final void B0(String str) {
        HashSet g = ks7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            ks7.o(this.currentAccount, g);
            ks7.k(this.currentAccount, null);
        }
        n0();
        boolean[] zArr = new boolean[1];
        h41.b0(this).K(R.raw.msg_translate, jbc.z0(ul.U2(fg6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, jbc.F0(str, zArr, null, true)))), fg6.M0(2131745168, null), new rq7(this, (byte) 14)).j();
    }

    public final void B1(gw1 gw1Var, int i, k97 k97Var) {
        nd4 D0 = D0(i, k97Var, "open_post", null);
        ld4 ld4Var = D0.f;
        if (ld4Var != null) {
            gw1Var.Hb = new xz0(ld4Var, new int[]{D0.d}, k97Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        gw1Var.Ib = D0;
    }

    public final String C0(int i, k97 k97Var) {
        String j;
        if (i == 0 && k97Var != null && at7.f(this.currentAccount)) {
            TLRPC.Message message = k97Var.k;
            at7 at7Var = this.o0;
            if (at7Var.k(message) != 0 && (j = at7Var.j(k97Var.k)) != null && !"?".equals(j) && jbc.F0(j, null, null, false) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 C1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(yt7.p2);
        c8Var.setOnClickListener(new hy5(this, runnable, (byte) 13));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final nd4 D0(int i, k97 k97Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-k97.B0(k97Var.k)));
        long B0 = k97.B0(k97Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        nr7[] nr7VarArr = this.b;
        Integer num = (Integer) nr7VarArr[i].e.get(D1(k97Var.k));
        return new nd4(B0, j, num != null ? num.intValue() : k97Var.f1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (ld4) nr7VarArr[i].d.get(D1(k97Var.k)), kd4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout E0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(ul.M(220.0f));
        linearLayout.setMinimumHeight(ul.M(64.0f));
        int themedColor = getThemedColor(svb.F8);
        int themedColor2 = getThemedColor(svb.E8);
        int themedColor3 = getThemedColor(svb.I5);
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
            linearLayout2.addView(imageView, n0f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(fg6.M0(z ? 2131747980 : 2131747973, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, n0f.t(-2, -2, 1, 0, 3, 0, 0));
            float M = ul.M(i);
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
            linearLayout2.setOnClickListener(new jy2(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, n0f.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void E1(nd4 nd4Var) {
        this.b0.b();
        String i = kd4.i(this.currentAccount);
        if (i != null) {
            kd4.e.postRunnable(new dd4(i, nd4Var, (byte) 0));
        }
    }

    public final int F0(int i) {
        nr7 nr7Var = this.b[i];
        mr7 mr7Var = nr7Var.g;
        int i2 = -1;
        if (mr7Var != null && mr7Var.getChildCount() != 0) {
            int round = Math.round(L0(i));
            for (int i3 = 0; i3 < nr7Var.g.getChildCount(); i3++) {
                View childAt = nr7Var.g.getChildAt(i3);
                nr7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > ul.M(1.0f) + round && (i2 < 0 || S < i2)) {
                    i2 = S;
                }
            }
        }
        return i2;
    }

    public final void F1(int i) {
        tr7 g0 = g0(i);
        if (g0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        qq7 qq7Var = new qq7(this, i, (byte) 1);
        if (g0.g || g0.h || !g0.c.isEmpty()) {
            return;
        }
        g0.g = true;
        TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
        tL_feed_getSponsoredMessages.for_you = g0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(g0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new sc((byte) 0), new ff7(g0, qq7Var, (byte) 3));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    @Override // vn6
    public final void G() {
        u0();
        os1 os1Var = this.x;
        if (os1Var != null) {
            s1(os1Var.getCurrentPosition());
        }
    }

    public final void G0() {
        if (qh7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        qh7.s1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.w0 = true;
        this.x0 = this.V.b > 0.5f;
        nr7[] nr7VarArr = this.b;
        V1(nr7VarArr[0]);
        V1(nr7VarArr[1]);
    }

    public final void G1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            nr7 nr7Var = this.b[i];
            gk7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = nr7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof k97) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    k97 k97Var = (k97) obj;
                    ArrayList arrayList3 = (ArrayList) nr7Var.c.get(k97Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = k97Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            k97 k97Var2 = (k97) obj2;
                            if (k97Var2 != null && (message = k97Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            TL_feed.FeedPosition feedPosition = nr7Var.G;
            TL_feed.FeedPosition feedPosition2 = nr7Var.H;
            messagesStorage.getClass();
            messagesStorage.a.b(new hc7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) feedPosition, (Object) feedPosition2, (byte) 23));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r0.equals(r4.e) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int H0() {
        if (!this.N) {
            os1 os1Var = this.x;
            int currentPosition = os1Var != null ? os1Var.getCurrentPosition() : 0;
            if (currentPosition == 0) {
                if (!this.f) {
                    if (O0(this.b[0]) && !this.c.isEmpty()) {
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
            if (currentPosition == 1 && this.i0 == 0 && this.m0 && Q1() == 2 && !this.j0.equals(this.k0)) {
                return 2;
            }
        }
        return 0;
    }

    public final void H1(int i) {
        nr7 nr7Var;
        mr7 mr7Var;
        if (i >= 0) {
            nr7[] nr7VarArr = this.b;
            if (i >= nr7VarArr.length || (mr7Var = (nr7Var = nr7VarArr[i]).g) == null) {
                return;
            }
            if (mr7Var.g3.K0() < 2) {
                nr7Var.g.C0(0);
                return;
            }
            this.Y[i] = null;
            v07 v07Var = nr7Var.h;
            if (v07Var == null) {
                mr7 mr7Var2 = nr7Var.g;
                v07Var = new v07(mr7Var2, mr7Var2.g3);
                nr7Var.h = v07Var;
                v07Var.n = new oq7(this);
                v07Var.r = new jy3(this, (byte) 1);
            }
            v07Var.p(1);
            nr7Var.h.o(0, 0, false, false);
        }
    }

    public final void I0(int i, k97 k97Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-k97.B0(k97Var.k)));
        if (TextUtils.isEmpty(se2.K(M0, false))) {
            sb = null;
        } else {
            String K = se2.K(getMessagesController().M0(Long.valueOf(-k97.B0(k97Var.k))), false);
            String k = f10.k(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = f10.l(k, "c/");
                l.append(-k97.B0(k97Var.k));
                l.append("/");
                l.append(k97Var.f1());
                sb = l.toString();
            } else {
                StringBuilder p = er8.p(k, K, "/");
                p.append(k97Var.f1());
                sb = p.toString();
            }
        }
        qla qlaVar = new qla(getParentActivity(), arrayList, null, se2.V(M0), sb, false, this.resourceProvider);
        qlaVar.j2 = new cq((Object) this, i, (Object) k97Var, (byte) 10);
        showDialog(qlaVar);
    }

    public final void I1(String str) {
        if (str.equals(this.R)) {
            return;
        }
        this.R = str;
        nr7[] nr7VarArr = this.b;
        nr7 nr7Var = nr7VarArr[2];
        rq7 rq7Var = this.S;
        if (rq7Var != null) {
            ul.r(rq7Var);
        }
        this.S = null;
        nr7Var.a.clear();
        nr7Var.b.clear();
        nr7Var.c.clear();
        nr7Var.d.clear();
        r0(2);
        nr7Var.e.clear();
        nr7Var.p = null;
        nr7Var.t = false;
        nr7Var.v = false;
        nr7Var.u = false;
        nr7Var.w = false;
        V1(nr7Var);
        byte b = 1;
        boolean z = this.N && !TextUtils.isEmpty(this.R);
        if (this.O != z) {
            this.O = z;
            mr7 mr7Var = nr7VarArr[2].g;
            j0(this.x, !z);
            j0(mr7Var, z);
            if (z) {
                mr7Var.z0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new tq7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        rq7 rq7Var2 = new rq7(this, b);
        this.S = rq7Var2;
        ul.f3(rq7Var2, 500L);
    }

    public final int J0() {
        ata ataVar = this.simpleActionBar;
        if (ataVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (ataVar.getOccupyStatusBar() ? ul.m : 0);
    }

    public final float J1(int i) {
        mr7 mr7Var;
        View m;
        int M = ul.M(48.0f);
        if (i < 0 || i >= 2 || (mr7Var = this.b[i].g) == null || mr7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (mr7Var.g3.K0() > 0 || (m = mr7Var.g3.m(0)) == null || (mr7Var.W1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, mr7Var.getPaddingTop() - m.getY()));
    }

    public final int K0(int i) {
        int M = ul.M((H0() != 0 ? 60 : 0) + 72) + this.H;
        return i == 2 ? Math.max(M, this.P) : M;
    }

    public final void K1(int i, k97 k97Var, boolean z) {
        E1(D0(i, k97Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            gu2.u(null, 2131747979, h41.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        ks7.m(this.currentAccount, -k97.B0(k97Var.k), new sq7(this, (byte) 4), true);
        nr7 nr7Var = this.b[i];
        if (nr7Var.a.remove(k97Var)) {
            nr7Var.c.remove(k97Var);
            V1(nr7Var);
        }
        gu2.u(null, 2131747972, h41.b0(this), R.raw.news_thumb_down, 36);
    }

    public final float L0(int i) {
        return Math.max(J0(), ((ul.M(48.0f) + (J0() - ul.M(9.0f))) - ul.M(4.0f)) - J1(i));
    }

    public final void L1(boolean z, boolean z2) {
        nr7[] nr7VarArr;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.B0, -1);
            X1(true);
            qh7.e1().edit().putBoolean("news_expanded", z).apply();
            N0();
            int i = 0;
            while (true) {
                nr7VarArr = this.b;
                if (i >= nr7VarArr.length) {
                    break;
                }
                jr7[] jr7VarArr = this.Y;
                if (z2) {
                    jr7 jr7Var = jr7VarArr[i];
                    if (jr7Var != null) {
                        jr7Var.d = false;
                    }
                } else {
                    jr7VarArr[i] = s0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.W.values().iterator();
            while (it.hasNext()) {
                ((or7) it.next()).a(f);
            }
            this.V.a(f);
            if (qh7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) || this.w0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                V1(nr7VarArr[i2]);
            }
        }
    }

    public final int M0() {
        ata ataVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - ul.M(48.0f)) / 2) + ((ataVar == null || !ataVar.getOccupyStatusBar()) ? 0 : ul.m);
    }

    public final void M1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof wn6) {
                    ((wn6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final void N0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void N1(boolean z) {
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            I1("");
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new tq7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(n63.h);
        this.G.start();
        Y1(0, true);
        Y1(1, true);
        W1(true);
    }

    public final void O1(vb4 vb4Var) {
        final sr7 ad = vb4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final sy5 L = sy5.L(this, vb4Var);
                sy5 M = L.M();
                c8 c8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, fg6.M0(2131753741, null), new uo1(L, b), false);
                M.k();
                byte b2 = 3;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = q11.x(parse, null, null, q11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: zq7
                        public final /* synthetic */ rr7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            sr7 sr7Var = ad;
                            sy5 sy5Var = L;
                            rr7 rr7Var = this.b;
                            switch (b3) {
                                case 0:
                                    sy5Var.v();
                                    rr7Var.w1(sr7Var);
                                    break;
                                default:
                                    rr7Var.k1(sy5Var, sr7Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        tm textView = c8Var2.getTextView();
                        textView.setMaxWidth(ul.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, b2));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new ar7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new ar7(this, ad, b3), false);
                }
                byte b4 = 6;
                L.b(R.drawable.msg_channel, fg6.M0(2131744847, null), new f20(L, M, b4), false);
                L.k();
                L.b(R.drawable.msg_copy, fg6.M0(2131751725, null), new ar7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, fg6.M0(2131754939, null), new rq7(this, b4), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, fg6.M0(2131745903, null), new Runnable(this) { // from class: zq7
                        public final /* synthetic */ rr7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            sr7 sr7Var = ad;
                            sy5 sy5Var = L;
                            rr7 rr7Var = this.b;
                            switch (b32) {
                                case 0:
                                    sy5Var.v();
                                    rr7Var.w1(sr7Var);
                                    break;
                                default:
                                    rr7Var.k1(sy5Var, sr7Var);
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
                int M2 = ul.M(16.0f) + ul.M(8.0f) + (ul.M(48.0f) * (tL_sponsoredMessage.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int J0 = J0() + iArr[1];
                int M3 = ul.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int height = (this.fragmentView.getRootView().getHeight() - J0) - M3;
                int width = vb4Var.getWidth();
                int height2 = vb4Var.getHeight();
                float M4 = width - ul.M(16.0f);
                float f = width;
                float w = ez6.w((height - M2) - ul.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = ul.M(22.0f) / w;
                N0();
                L.Z(new kr7(M5, w, getThemedColor(svb.d6)));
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
                L.W = J0;
                L.X = M3;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - w) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void P1() {
        ata ataVar;
        View backButton;
        mr7 mr7Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (ataVar = this.simpleActionBar) == null || (backButton = ataVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        uk5 uk5Var = this.z0;
        if (uk5Var != null) {
            uk5Var.f(true);
        }
        uk5 uk5Var2 = new uk5(getParentActivity(), 1);
        uk5Var2.q(true);
        uk5Var2.d = 3500L;
        uk5Var2.U = true;
        uk5Var2.e = true;
        uk5Var2.r(12.0f);
        uk5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
        uk5Var2.v(14.0f);
        uk5Var2.g1 = ul.O(16.0f);
        uk5Var2.E = ul.O(7.0f);
        uk5Var2.F = ul.O(6.0f);
        uk5Var2.h1 = ul.O(2.5f);
        uk5Var2.i1 = ul.O(4.0f);
        this.z0 = uk5Var2;
        uk5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, ul.M(8.0f), 0);
        os1 os1Var = this.x;
        nr7 nr7Var = this.b[os1Var != null ? os1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (mr7Var = nr7Var.g) == null) {
            uk5Var2.l(getBaseSimpleGlass().c);
        } else {
            uk5Var2.V0 = mr7Var;
            uk5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131747957, null));
        spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) fg6.M0(2131747956, null));
        uk5Var2.u(spannableStringBuilder);
        uk5Var2.r0 = new sj7(this, uk5Var2, (byte) 6);
        ((FrameLayout) this.fragmentView).addView(uk5Var2, n0f.e(-1, yt7.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        uk5Var2.p(0.0f, scaleX - uk5Var2.getPaddingLeft());
        uk5Var2.setTranslationY((height - ul.O(1.67f)) + ul.M(4.0f));
        uk5Var2.w();
    }

    @Override // w9d
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        W1(false);
    }

    public final rm0 Q0(boolean z) {
        rm0 rm0Var = new rm0(this.resourceProvider);
        rm0Var.e = new s37((byte) 29);
        rm0Var.d(285212672, 117440511);
        rm0Var.c(TLObject.FLAG_29, 301989887);
        rm0Var.b(TLObject.FLAG_29, 83886079);
        float O = ul.O(z ? 1.75f : 2.667f);
        float O2 = ul.O(z ? 0.6f : 0.85f);
        rm0Var.n = O;
        rm0Var.r = O2;
        float O3 = ul.O(0.4f);
        float O4 = ul.O(0.4f);
        rm0Var.f = O3;
        rm0Var.h = O4;
        return rm0Var;
    }

    public final int Q1() {
        byte b = this.i0;
        if (b != 0) {
            return b;
        }
        if (qh7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) || ks7.b(this.currentAccount) <= 0) {
            return (qh7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || ks7.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    public final HashSet R1() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof k97) {
                long B0 = k97.B0(((k97) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && ks7.h(this.currentAccount, B0)) {
                    hashSet.add(Long.valueOf(B0));
                }
            }
        }
        return hashSet;
    }

    @Override // w9d
    public final View S() {
        return this.fragmentView;
    }

    public final void S0() {
        vb vbVar = this.C0;
        if (vbVar == null || vbVar.getVisibility() != 0) {
            return;
        }
        this.C0.setVisibility(8);
        this.C0.setBackground(null);
        M1(true);
    }

    public final void S1(int i) {
        mr7 mr7Var;
        if (this.h || this.N) {
            return;
        }
        if (i == 0 || i == 1) {
            os1 os1Var = this.x;
            if (os1Var == null || os1Var.getCurrentPosition() == i) {
                nr7 nr7Var = this.b[i];
                HashSet hashSet = nr7Var.f;
                if (hashSet.isEmpty() || (mr7Var = nr7Var.g) == null || mr7Var.getChildCount() == 0) {
                    return;
                }
                mr7 mr7Var2 = nr7Var.g;
                int round = Math.round(L0(i));
                int height = mr7Var2.getHeight() - mr7Var2.getPaddingBottom();
                View m = mr7Var2.g3.m(0);
                if (m == null || m.getTop() < round - ul.M(1.0f)) {
                    int i2 = -1;
                    if (mr7Var2.canScrollVertically(-1)) {
                        for (int i3 = 0; i3 < mr7Var2.getChildCount(); i3++) {
                            View childAt = mr7Var2.getChildAt(i3);
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && childAt.getTop() >= round - ul.M(1.0f) && childAt.getBottom() <= ul.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                i2 = S;
                            }
                        }
                        if (i2 >= 0) {
                            HashSet hashSet2 = new HashSet();
                            for (int i4 = 0; i4 < i2; i4++) {
                                yfc G = mr7Var2.h3.G(i4);
                                if (G != null) {
                                    Object obj = G.H;
                                    if (obj instanceof k97) {
                                        String D1 = D1(((k97) obj).k);
                                        if (hashSet.contains(D1)) {
                                            hashSet2.add(D1);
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

    public final boolean T0(int i) {
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return false;
        }
        nr7 nr7Var = this.b[i];
        if ((i != 2 && !nr7Var.B) || !nr7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !nr7Var.x) {
            return nr7Var.s || !nr7Var.t;
        }
        return false;
    }

    public final void T1(int i) {
        nr7 nr7Var;
        mr7 mr7Var;
        at7 at7Var;
        if (i != 0 || !at7.f(this.currentAccount) || (mr7Var = (nr7Var = this.b[i]).g) == null || mr7Var.h3 == null) {
            return;
        }
        int K0 = mr7Var.g3.K0();
        int M0 = nr7Var.g.g3.M0();
        if (K0 >= 0) {
            int size = nr7Var.g.h3.E.size();
            while (true) {
                at7Var = this.o0;
                byte b = 1;
                if (K0 > M0 || K0 >= size) {
                    break;
                }
                yfc G = nr7Var.g.h3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof k97) {
                        TLRPC.Message message = ((k97) obj).k;
                        int i2 = at7Var.a;
                        if (at7.d(message) && at7.f(i2) && !at7Var.l) {
                            ys7.b(i2).c(new vs7(at7Var, message, b));
                        }
                    }
                }
                K0++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                yfc G2 = nr7Var.g.h3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof k97) {
                        TLRPC.Message message2 = ((k97) obj2).k;
                        int i5 = at7Var.a;
                        if (at7.d(message2) && at7.f(i5) && !at7Var.l) {
                            String g = at7.g(message2);
                            if (!at7Var.c.containsKey(g) && !at7Var.d.containsKey(g)) {
                                ys7.b(i5).c(new vs7(at7Var, message2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final boolean U0() {
        if (this.V.b()) {
            return true;
        }
        Iterator it = this.W.values().iterator();
        while (it.hasNext()) {
            if (((or7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            if (((or7) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }

    public final void V1(nr7 nr7Var) {
        mr7 mr7Var = nr7Var.g;
        if (mr7Var != null) {
            mr7Var.h3.O(true);
        }
        if (nr7Var.g == null || !at7.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            nr7[] nr7VarArr = this.b;
            if (i >= nr7VarArr.length) {
                i = -1;
                break;
            } else if (nr7VarArr[i] == nr7Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            nr7Var.g.post(new qq7(this, i, b));
        }
    }

    public final boolean W0() {
        for (nr7 nr7Var : this.b) {
            mr7 mr7Var = nr7Var.g;
            if (mr7Var != null && mr7Var.v3) {
                return true;
            }
        }
        return false;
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
    public final void W1(boolean z) {
        int K0;
        int H0;
        boolean z2 = H0() != 0;
        if (this.I != null) {
            Boolean bool = this.K;
            boolean z3 = bool == null || bool.booleanValue() != z2;
            if (!z3) {
                if (!z) {
                }
                this.I.setEnabled((z2 || this.f) ? false : true);
                this.J.setLoading(this.f);
                H0 = H0();
                if (H0 != 0) {
                    this.l0 = H0;
                }
                int i = this.l0;
                int size = (i != 2 ? this.j0 : i == 3 ? this.r0 : this.d).size();
                int i2 = this.l0;
                String M0 = fg6.M0((i2 != 2 || i2 == 3) ? 2131747944 : 2131747968, null);
                this.J.i(M0, z, true);
                this.J.c(size, z);
                this.I.setContentDescription(M0 + ", " + size);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I.getLayoutParams();
                layoutParams.bottomMargin = ul.M(72.0f) + this.H;
                this.I.setLayoutParams(layoutParams);
            }
            this.K = Boolean.valueOf(z2);
            this.I.animate().cancel();
            if (z && z3) {
                gy8 gy8Var = this.I;
                if (z2) {
                    if (gy8Var.getVisibility() != 0) {
                        this.I.setAlpha(0.0f);
                        this.I.setScaleX(0.7f);
                        this.I.setScaleY(0.7f);
                        this.I.setTranslationY(ul.M(10.0f));
                    }
                    this.I.setVisibility(0);
                    this.I.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(n63.h).withEndAction(null).start();
                } else {
                    gy8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(ul.M(10.0f)).setDuration(320L).setInterpolator(n63.h).withEndAction(new rq7(this, (byte) 18)).start();
                }
            } else {
                this.I.setAlpha(z2 ? 1.0f : 0.0f);
                this.I.setScaleX(z2 ? 1.0f : 0.7f);
                this.I.setScaleY(z2 ? 1.0f : 0.7f);
                this.I.setTranslationY(z2 ? 0.0f : ul.M(10.0f));
                this.I.setVisibility(z2 ? 0 : 8);
            }
            this.I.setEnabled((z2 || this.f) ? false : true);
            this.J.setLoading(this.f);
            H0 = H0();
            if (H0 != 0) {
            }
            int i3 = this.l0;
            int size2 = (i3 != 2 ? this.j0 : i3 == 3 ? this.r0 : this.d).size();
            int i22 = this.l0;
            String M02 = fg6.M0((i22 != 2 || i22 == 3) ? 2131747944 : 2131747968, null);
            this.J.i(M02, z, true);
            this.J.c(size2, z);
            this.I.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams2.bottomMargin = ul.M(72.0f) + this.H;
            this.I.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            nr7[] nr7VarArr = this.b;
            if (i4 >= nr7VarArr.length) {
                return;
            }
            nr7 nr7Var = nr7VarArr[i4];
            if (nr7Var.g != null && nr7Var.g.getPaddingBottom() != (K0 = K0(i4))) {
                mr7 mr7Var = nr7Var.g;
                mr7Var.setPadding(0, mr7Var.getPaddingTop(), 0, K0);
                ViewGroup viewGroup = nr7Var.p;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i4++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, vn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (Y0(z) || W0() || motionEvent.getPointerCount() > 1) {
            return false;
        }
        if (!this.O) {
            os1 os1Var = this.x;
            if (os1Var == null || this.simpleActionBar == null || os1Var.r()) {
                return false;
            }
            this.simpleActionBar.getLocationOnScreen(new int[2]);
            if (motionEvent.getRawY() >= this.simpleActionBar.getHeight() + r0[1] && !z && this.x.getCurrentPosition() > 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean X0(int i, k97 k97Var) {
        or7 or7Var = (or7) this.W.get(z1(i, k97Var));
        return (or7Var != null ? or7Var.b : this.V.b) > 0.5f;
    }

    public final void X1(boolean z) {
        hta htaVar = this.M;
        if (htaVar != null) {
            htaVar.setContentDescription(fg6.M0(this.U ? 2131747986 : 2131747983, null));
            g99 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.t0 == null) {
                d99 d99Var = new d99(R.raw.media_shrink, ul.M(24.0f), ul.M(24.0f));
                d99Var.N(iconView);
                d99Var.F(true);
                d99Var.h = true;
                d99Var.G(0);
                this.t0 = d99Var;
                d99 d99Var2 = new d99(R.raw.media_enlarge, ul.M(24.0f), ul.M(24.0f));
                d99Var2.N(iconView);
                d99Var2.F(true);
                d99Var2.h = true;
                d99Var2.G(0);
                this.u0 = d99Var2;
            }
            d99 d99Var3 = this.U ? this.u0 : this.t0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                d99Var3.stop();
                d99Var3.J(d99Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(d99Var3);
            } else {
                this.t0.I(0);
                this.u0.I(0);
                iconView.setImageDrawable(d99Var3);
                d99Var3.start();
            }
        }
    }

    public final boolean Y0(boolean z) {
        mr7 mr7Var;
        nr7 nr7Var;
        if (fg6.a0 != z) {
            return false;
        }
        boolean z2 = this.O;
        nr7[] nr7VarArr = this.b;
        if (z2) {
            nr7Var = nr7VarArr[2];
        } else {
            os1 os1Var = this.x;
            if (os1Var == null) {
                mr7Var = null;
                return er8.A(mr7Var) && mr7Var.p3;
            }
            nr7Var = nr7VarArr[os1Var.getCurrentPosition()];
        }
        mr7Var = nr7Var.g;
        if (er8.A(mr7Var)) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y1(int i, boolean z) {
        String str;
        boolean z2;
        Boolean bool;
        int F0;
        int F02;
        if (i != 0 && i != 1) {
            return;
        }
        nr7 nr7Var = this.b[i];
        pr7 pr7Var = nr7Var.k;
        HashSet hashSet = nr7Var.f;
        if (pr7Var == null) {
            return;
        }
        if (!this.N) {
            if (i == 0) {
                if (!hashSet.isEmpty() && nr7Var.g != null && (F02 = F0(0)) > 0) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < F02; i3++) {
                        yfc G = nr7Var.g.h3.G(i3);
                        if (G != null) {
                            Object obj = G.H;
                            if ((obj instanceof k97) && hashSet.contains(D1(((k97) obj).k))) {
                                i2++;
                            }
                        }
                    }
                    if (i2 > 0) {
                        str = fg6.M0(2131747975, null);
                    }
                }
            } else if (nr7Var.E) {
                str = fg6.M0(2131747975, null);
            } else if (nr7Var.g != null && (F0 = F0(1)) > 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < F0; i5++) {
                    yfc G2 = nr7Var.g.h3.G(i5);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof k97) {
                            TLRPC.Message message = ((k97) obj2).k;
                            if (nr7Var.H != null) {
                                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                                feedPosition.date = message.date;
                                feedPosition.id = message.id;
                                if (!V0(feedPosition, nr7Var.H)) {
                                }
                                i4++;
                            } else {
                                if (!hashSet.contains(D1(message))) {
                                }
                                i4++;
                            }
                        }
                    }
                }
                if (i4 > 0) {
                    str = fg6.a0(null, null, 2131747974, Integer.valueOf(i4));
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = nr7Var.n;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    nr7Var.n.setText(str);
                    pr7 pr7Var2 = nr7Var.k;
                    if (pr7Var2.isInLayout()) {
                        pr7Var2.post(new ub7(pr7Var2, (byte) 10));
                    }
                }
                nr7Var.k.setContentDescription(str);
            }
            bool = nr7Var.o;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            nr7Var.o = Boolean.valueOf(z2);
            nr7Var.k.animate().cancel();
            pr7 pr7Var3 = nr7Var.k;
            if (z) {
                pr7Var3.setAlpha(z2 ? 1.0f : 0.0f);
                nr7Var.k.setScaleX(z2 ? 1.0f : 0.7f);
                nr7Var.k.setScaleY(z2 ? 1.0f : 0.7f);
                nr7Var.k.setTranslationY(z2 ? 0.0f : -ul.M(10.0f));
                nr7Var.k.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                pr7Var3.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-ul.M(10.0f)).setDuration(320L).setInterpolator(n63.h).withEndAction(new ub7(nr7Var, (byte) 12)).start();
                return;
            }
            if (pr7Var3.getVisibility() != 0) {
                nr7Var.k.setAlpha(0.0f);
                nr7Var.k.setScaleX(0.7f);
                nr7Var.k.setScaleY(0.7f);
                nr7Var.k.setTranslationY(-ul.M(10.0f));
            }
            nr7Var.k.setVisibility(0);
            nr7Var.k.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(n63.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = nr7Var.o;
        if (bool == null) {
        }
        nr7Var.o = Boolean.valueOf(z2);
        nr7Var.k.animate().cancel();
        pr7 pr7Var32 = nr7Var.k;
        if (z) {
        }
    }

    public final /* synthetic */ void Z0(mr7 mr7Var) {
        this.n0 = null;
        if (this.b[1].g != mr7Var) {
            return;
        }
        mr7Var.h3.O(false);
        mr7Var.z0(0);
        mr7Var.setTranslationY(ul.M(12.0f));
        mr7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(n63.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void Z1(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].j) != null) {
            frameLayout.setTranslationY(L0(i) - ul.M(4.0f));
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
    public final void a1(int i, nr7 nr7Var, Context context, ArrayList arrayList) {
        boolean z;
        zc4 zc4Var;
        zc4 zc4Var2;
        zc4 zc4Var3;
        zc4 zc4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        zc4 zc4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return;
        }
        tr7 g0 = g0(i);
        boolean z4 = g0 != null;
        HashMap hashMap = new HashMap();
        if (g0 != null) {
            ArrayList arrayList2 = g0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                sr7 sr7Var = (sr7) obj;
                if (!sr7Var.j && (str = sr7Var.i) != null) {
                    hashMap.put(str, sr7Var);
                }
            }
        }
        ub4 ub4Var = new ub4();
        ub4Var.a = z4;
        ub4Var.c = hod.c[0];
        ub4Var.d = false;
        ub4Var.b = (byte) 4;
        boolean z5 = P0(nr7Var) && !T0(i);
        if (i == 1 && z5) {
            int Q1 = Q1();
            if (Q1 == 0) {
                z = z4;
                zc4Var = null;
            } else {
                if (Q1 == 1) {
                    zc4Var = new zc4("news_sources", "archive");
                    int max = Math.max(1, ks7.b(this.currentAccount));
                    zc4Var.c = fg6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    vc4 vc4Var = new vc4(new rq7(this, (byte) 15), fg6.M0(2131747942, null), true);
                    ArrayList arrayList3 = zc4Var.l;
                    arrayList3.add(vc4Var);
                    arrayList3.add(new vc4(new rq7(this, (byte) 16), fg6.M0(2131747943, null), false));
                    z = z4;
                } else {
                    zc4Var = new zc4("news_sources", "folders");
                    zc4Var.c = fg6.M0(2131747945, null);
                    ArrayList d = ks7.d(this.currentAccount);
                    boolean z6 = this.m0;
                    HashSet hashSet3 = this.j0;
                    if (!z6) {
                        this.m0 = true;
                        hashSet3.clear();
                        if (qh7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(ks7.e(this.currentAccount).b));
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
                        wg7 wg7Var = (wg7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        zc4Var.i.add(new xc4(wg7Var.b, String.valueOf(wg7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(wg7Var.a))) {
                            zc4Var.j.add(String.valueOf(wg7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    zc4Var.k = new sq7(this, (byte) 5);
                }
                if (this.i0 != 0) {
                    zc4Var.m = new rq7(this, (byte) 17);
                }
            }
        } else {
            z = z4;
            zc4Var = null;
        }
        if (zc4Var != null) {
            arrayList.add(yc4.i(zc4Var));
        }
        if (!z5 || i == 2 || (qh7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.w0)) {
            zc4Var2 = null;
        } else {
            boolean z8 = this.w0 ? this.x0 : this.V.b > 0.5f;
            zc4Var2 = new zc4("news_pinch", "hint");
            zc4Var2.c = fg6.M0(z8 ? 2131747971 : 2131747970, null);
            zc4Var2.g = "pinch";
            zc4Var2.f = Boolean.valueOf(!z8);
            zc4Var2.e = new cr7(this, z8);
            zc4Var2.h = new rq7(this, (byte) 8);
            if (this.w0) {
                zc4Var2.m = new rq7(this, (byte) 9);
            }
        }
        if (zc4Var2 != null && this.y0 < 0) {
            this.y0 = this.U ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(ks7.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!qh7.s1(this.currentAccount).a4.getBoolean("news_tr_answered", false) || this.q0) && (this.q0 || getUserConfig().p()))) {
            zc4Var4 = new zc4("news_translate", !this.p0 ? "ask" : "languages");
            if (this.p0) {
                zc4Var3 = zc4Var2;
                zc4Var4.c = fg6.M0(2131747936, null);
                h0(zc4Var4, this.currentAccount, this.r0);
                zc4Var4.k = new sq7(this, (byte) 3);
            } else {
                String l = at7.l(this.currentAccount);
                String A0 = jbc.A0(jbc.F0(l, null, null, true));
                if (A0 != null) {
                    l = A0;
                }
                zc4Var4.c = fg6.a0(null, null, 2131747938, l);
                zc4Var3 = zc4Var2;
                vc4 vc4Var2 = new vc4(new rq7(this, (byte) 10), fg6.M0(2131747935, null), true);
                ArrayList arrayList5 = zc4Var4.l;
                arrayList5.add(vc4Var2);
                arrayList5.add(new vc4(new rq7(this, (byte) 11), fg6.M0(2131747939, null), false));
            }
            if (this.q0) {
                zc4Var4.m = new rq7(this, (byte) 13);
            }
        } else {
            zc4Var3 = zc4Var2;
            zc4Var4 = null;
        }
        ArrayList arrayList6 = nr7Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof k97) {
                k97 k97Var = (k97) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-k97.B0(k97Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (zc4Var3 != null && i7 == this.y0) {
                    arrayList.add(yc4.i(zc4Var3));
                    zc4Var3 = null;
                }
                if (zc4Var4 != null && i7 == 3) {
                    arrayList.add(yc4.i(zc4Var4));
                    zc4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.n0;
                    TLRPC.Message message = k97Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(k97.B0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(k97.B0(k97Var.k));
                            hashSet2 = hashSet5;
                            z3 = z5;
                            zc4Var5 = zc4Var4;
                            Boolean valueOf2 = Boolean.valueOf(ks7.h(this.currentAccount, k97.B0(k97Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            z3 = z5;
                            zc4Var5 = zc4Var4;
                        }
                    } else if (hashSet6.contains(Long.valueOf(k97.B0(message)))) {
                        hashSet2 = hashSet5;
                        z3 = z5;
                        zc4Var5 = zc4Var4;
                    }
                    zc4Var4 = zc4Var5;
                }
                hashSet2 = hashSet5;
                z3 = z5;
                zc4Var5 = zc4Var4;
                ArrayList arrayList8 = (ArrayList) nr7Var.c.get(k97Var);
                int i9 = fc4.b;
                yfc L = yfc.L(fc4.class);
                L.H = k97Var;
                L.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                L.d = k97Var.f1();
                L.C = k97.B0(k97Var.k);
                arrayList.add(L);
                i7++;
                sr7 sr7Var2 = (!z || hashMap.isEmpty()) ? null : (sr7) hashMap.get(D1(k97Var.k));
                if (sr7Var2 != null) {
                    int i10 = rb4.b;
                    yfc L2 = yfc.L(rb4.class);
                    L2.H = sr7Var2;
                    L2.I = ub4Var;
                    L2.d = (int) (-(sr7Var2.a + 1000));
                    arrayList.add(L2);
                }
                zc4Var4 = zc4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = ks7.j(arrayList9);
                    sq7 sq7Var = new sq7(this, (byte) 2);
                    int i11 = wb4.b;
                    yfc L3 = yfc.L(wb4.class);
                    L3.H = new xb4(j, this.d, sq7Var);
                    arrayList.add(L3);
                } else if (this.r) {
                    arrayList.add(yfc.e(-2, fg6.M0(2131745724, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (T0(i)) {
            if (nr7Var.q == null) {
                wn4 wn4Var = new wn4(context, this.resourceProvider);
                nr7Var.q = wn4Var;
                wn4Var.setViewType(39);
                z2 = false;
                nr7Var.q.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(yfc.r(nr7Var.q, z2));
        } else if ((i == 2 || (!nr7Var.x && nr7Var.B)) && (nr7Var.s || !nr7Var.t)) {
            arrayList.add(yfc.q(-10, 39));
        } else if (nr7Var.v) {
            ViewGroup viewGroup = nr7Var.p;
            if (viewGroup == null) {
                viewGroup = i == 2 ? y0(context) : x0(context, nr7Var.r);
                nr7Var.p = viewGroup;
            }
            arrayList.add(yfc.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !nr7Var.s && nr7Var.t) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((yfc) obj4).H instanceof k97) {
                    }
                }
                ViewGroup viewGroup2 = nr7Var.p;
                if (viewGroup2 == null) {
                    viewGroup2 = x0(context, nr7Var.r);
                    nr7Var.p = viewGroup2;
                }
                yfc yfcVar = new yfc(-1);
                yfcVar.c = viewGroup2;
                yfcVar.A = -2;
                arrayList.add(yfcVar);
            }
            if (!nr7Var.s && nr7Var.t) {
                if (!arrayList.isEmpty()) {
                    i2 = nr7Var.u ? 2 : 2;
                }
                if (nr7Var.p == null) {
                    nr7Var.p = i == i2 ? y0(context) : x0(context, nr7Var.r);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(yfc.r(nr7Var.p, true));
                } else {
                    ((yfc) f10.g(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = nr7Var.p;
                    yfc yfcVar2 = new yfc(-1);
                    yfcVar2.c = viewGroup3;
                    yfcVar2.A = -2;
                    arrayList.add(yfcVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((yfc) f10.g(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((yfc) obj5).H;
                if (obj6 instanceof k97) {
                    hashSet7.add(at7.g(((k97) obj6).k));
                }
            }
            at7 at7Var = this.o0;
            HashSet hashSet8 = at7Var.e;
            ArrayList arrayList10 = at7Var.g;
            int i14 = at7Var.a;
            String l2 = at7.l(i14);
            ArrayList arrayList11 = at7Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(at7.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(at7.a(message2, l2));
                    int i15 = at7Var.k;
                    String str2 = message2.message;
                    at7Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                at7Var.k = 0;
                ub7 ub7Var = at7Var.j;
                if (ub7Var != null) {
                    ul.r(ub7Var);
                    at7Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                ws7 ws7Var = (ws7) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = ws7Var.a;
                    hashSet = ws7Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = ws7Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(at7.g((TLRPC.Message) ws7Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    ws7Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(ws7Var.d, true);
                }
            }
        }
    }

    public final void a2(int i) {
        nr7 nr7Var;
        String str;
        nr7 nr7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        mr7 mr7Var = nr7Var2.g;
        int i2 = 0;
        while (mr7Var != null && i2 < mr7Var.getChildCount()) {
            View childAt = mr7Var.getChildAt(i2);
            if (childAt instanceof mc4) {
                mc4 mc4Var = (mc4) childAt;
                if (mc4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    k97 message = mc4Var.getMessage();
                    float y = childAt.getY() + mr7Var.getTranslationY();
                    ld4 ld4Var = (ld4) nr7Var2.d.get(D1(message.k));
                    long B0 = k97.B0(message.k);
                    Integer num = (Integer) nr7Var2.e.get(D1(message.k));
                    int intValue = num != null ? num.intValue() : message.f1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = mr7Var.getPaddingTop();
                    nr7Var = nr7Var2;
                    float height2 = mr7Var.getHeight() - Math.max(mr7Var.getPaddingBottom(), this.P);
                    if (ld4Var == null) {
                        ld4Var = E0;
                    }
                    k97 message2 = mc4Var.getMessage();
                    if (X0(i, message2)) {
                        or7 or7Var = (or7) this.X.get(z1(i, message2));
                        str = (!mc4Var.U || mc4Var.C0 <= mc4Var.D0 || (or7Var != null && or7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    md4 a = ste.a(B0, intValue, j, y, height, paddingTop, height2, new ld4(ld4Var.a, ld4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    nr7Var2 = nr7Var;
                }
            }
            nr7Var = nr7Var2;
            i2++;
            nr7Var2 = nr7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d0, code lost:
    
        if (r2 >= r5.getPaddingTop()) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(int i, nr7 nr7Var, yfc yfcVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof vb4) {
            vb4 vb4Var = (vb4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = vb4Var.Q;
            sb4 sb4Var = vb4Var.S;
            float f4 = sb4Var.i;
            sb4 sb4Var2 = vb4Var.T;
            float T1 = ul.T1(f4, sb4Var2.i, f3);
            float T12 = ul.T1(sb4Var.j, sb4Var2.j, f3);
            RectF rectF = vb4Var.y;
            rectF.set(T1 - ul.M(8.0f), T12 - ul.M(16.0f), T1 + vb4Var.b0 + ul.M(8.0f), T12 + ul.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && vb4Var.K.b != 4) {
                vb4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!vb4Var.a() || vb4Var.K.b != 3 || !vb4Var.h0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = sb4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        vb4.l(f3, rectF, sb4Var.e[i3], rectFArr[i3]);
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
                O1(vb4Var);
                return;
            }
            if (i2 == 1) {
                gi5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            sr7 ad = vb4Var.getAd();
            if (ad != null) {
                w1(ad);
                return;
            }
            return;
        }
        Object obj = yfcVar.H;
        int i4 = -1;
        if (!(obj instanceof k97)) {
            int i5 = yfcVar.d;
            if (i5 == -1) {
                q1(i, nr7Var.y);
                return;
            } else {
                if (i5 == -2) {
                    p1();
                    return;
                }
                return;
            }
        }
        k97 k97Var = (k97) obj;
        mc4 mc4Var = view instanceof mc4 ? (mc4) view : null;
        if (mc4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            cc4 cc4Var = mc4Var.K;
            if (mc4Var.d0 >= 1.0f && cc4Var.getVisibility() == 0 && floatValue4 >= cc4Var.getTop() && floatValue4 <= cc4Var.getBottom()) {
                float scrollX = (floatValue3 + cc4Var.getScrollX()) - mc4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = mc4Var.G0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + mc4Var.H0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(mc4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = kd4.f((k97) arrayList.get(i4));
            k97 message = mc4Var.getMessage();
            nd4 D0 = f5 != null ? D0(i, message, "open_media", f5) : null;
            k97 k97Var2 = (k97) arrayList.get(0);
            PhotoViewer.r0().T1(null, this, null);
            if (!PhotoViewer.r0().n1(arrayList, i4, k97.B0(k97Var2.k), 0L, 0L, new dr7(this, i, message)) || D0 == null) {
                return;
            }
            p0(D0, true, null);
            return;
        }
        if (mc4Var != null && mc4Var.d0 > 0.5f && mc4Var.U && mc4Var.C0 > mc4Var.D0 && mc4Var.e0 < 1.0f) {
            if (mc4Var.getParent() instanceof View) {
                View view2 = (View) mc4Var.getParent();
                float showMoreBottom = mc4Var.getShowMoreBottom() + mc4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String z1 = z1(i, k97Var);
            HashMap hashMap = this.X;
            or7 or7Var = (or7) hashMap.get(z1);
            if (or7Var == null || or7Var.b < 1.0f) {
                E1(D0(i, k97Var, "expand", null));
            }
            if (or7Var == null) {
                or7Var = new or7(this, 0.0f, 0.0f);
                hashMap.put(z1, or7Var);
            }
            or7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = k97.B0(k97Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", k97Var.f1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            t0(i, k97Var);
            gw1 gw1Var = new gw1(bundle);
            gw1Var.Ab = k97Var;
            this.b0.b();
            B1(gw1Var, i, k97Var);
            presentFragment(gw1Var);
        }
    }

    public final void b2() {
        os1 os1Var;
        if (this.E == null || (os1Var = this.x) == null) {
            return;
        }
        int currentPosition = os1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float T1 = ul.T1(J1(currentPosition), J1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = ul.M(48.0f);
        float J0 = (J0() - ul.M(9.0f)) - T1;
        float M0 = M0();
        this.E.setTranslationY(ul.T1(J0, M0, this.F));
        this.x.setTranslationY((M0 - J0) * this.F);
        float T12 = ul.T1(1.0f - (T1 / M), 1.0f, this.F);
        this.E.setAlpha(T12);
        this.E.setVisibility(T12 > 0.0f ? 0 : 4);
        this.E.setBlurredBackgroundVisibility(this.F);
        this.E.setTranslationZ(this.F > 0.0f ? ul.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.F;
        er7 er7Var = this.y;
        if (er7Var != null) {
            er7Var.setAlpha(f2);
        }
        gta gtaVar = this.T;
        if (gtaVar != null) {
            gtaVar.setAlpha(f2);
            this.T.setVisibility(f2 > 0.0f ? 0 : 4);
            ata ataVar = this.simpleActionBar;
            if (ataVar != null) {
                ataVar.setMenuPillAlpha(f2);
            }
        }
        ata ataVar2 = this.simpleActionBar;
        View backButton = ataVar2 != null ? ataVar2.getBackButton() : null;
        if (backButton != null) {
            backButton.setAlpha(f2);
            backButton.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.invalidate();
        }
        Z1(0);
        Z1(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0319  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean c1(final int i, yfc yfcVar, View view) {
        final k97 k97Var;
        sy5 sy5Var;
        final int i2;
        boolean z;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final rr7 rr7Var = this;
        final byte b = 1;
        final byte b2 = 0;
        if (view instanceof vb4) {
            rr7Var.O1((vb4) view);
        } else {
            Object obj = yfcVar.H;
            if (!(obj instanceof k97) || !(view instanceof mc4)) {
                return Boolean.FALSE;
            }
            mc4 mc4Var = (mc4) view;
            final k97 k97Var2 = (k97) obj;
            ArrayList arrayList = (ArrayList) yfcVar.I;
            or7 or7Var = (or7) rr7Var.W.get(z1(i, k97Var2));
            if (or7Var == null) {
                or7Var = rr7Var.V;
            }
            if (!or7Var.b() && rr7Var.fragmentView != null) {
                boolean z2 = i != 1;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(k97Var2));
                }
                final ArrayList arrayList2 = arrayList;
                if (rr7Var.X0(i, k97Var2)) {
                    final sy5 K = sy5.K(rr7Var, mc4Var);
                    if (z2) {
                        final byte b3 = 0;
                        Runnable runnable = new Runnable(rr7Var) { // from class: vq7
                            public final /* synthetic */ rr7 b;

                            {
                                this.b = rr7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                k97 k97Var3 = k97Var2;
                                int i4 = i;
                                sy5 sy5Var2 = K;
                                rr7 rr7Var2 = this.b;
                                rr7Var2.getClass();
                                switch (b4) {
                                    case 0:
                                        sy5Var2.v();
                                        rr7Var2.K1(i4, k97Var3, true);
                                        break;
                                    default:
                                        sy5Var2.B = true;
                                        sy5Var2.v();
                                        rr7Var2.K1(i4, k97Var3, false);
                                        break;
                                }
                            }
                        };
                        final byte b4 = 1;
                        rr7Var = this;
                        Runnable runnable2 = new Runnable(rr7Var) { // from class: vq7
                            public final /* synthetic */ rr7 b;

                            {
                                this.b = rr7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                k97 k97Var3 = k97Var2;
                                int i4 = i;
                                sy5 sy5Var2 = K;
                                rr7 rr7Var2 = this.b;
                                rr7Var2.getClass();
                                switch (b42) {
                                    case 0:
                                        sy5Var2.v();
                                        rr7Var2.K1(i4, k97Var3, true);
                                        break;
                                    default:
                                        sy5Var2.B = true;
                                        sy5Var2.v();
                                        rr7Var2.K1(i4, k97Var3, false);
                                        break;
                                }
                            }
                        };
                        sy5Var = K;
                        i2 = i;
                        k97Var = k97Var2;
                        sy5Var.q(rr7Var.E0(22, runnable, runnable2));
                        sy5Var.k();
                    } else {
                        k97Var = k97Var2;
                        sy5Var = K;
                        i2 = i;
                    }
                    final String C0 = rr7Var.C0(i2, k97Var);
                    if (C0 != null) {
                        boolean[] zArr = new boolean[1];
                        sy5Var.b(R.drawable.msg_block2, fg6.a0(null, null, zArr[0] ? 2131751315 : 2131751314, jbc.F0(C0, zArr, null, true)), new Runnable(rr7Var) { // from class: wq7
                            public final /* synthetic */ rr7 b;

                            {
                                this.b = rr7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b2;
                                String str2 = C0;
                                rr7 rr7Var2 = this.b;
                                switch (b5) {
                                    case 0:
                                        rr7Var2.B0(str2);
                                        break;
                                    default:
                                        rr7Var2.B0(str2);
                                        break;
                                }
                            }
                        }, false);
                        sy5Var.H();
                    }
                    final byte b5 = 0;
                    sy5Var.b(R.drawable.msg_share, fg6.M0(2131745132, null), new Runnable(rr7Var) { // from class: xq7
                        public final /* synthetic */ rr7 b;

                        {
                            this.b = rr7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b5) {
                                case 0:
                                    this.b.I0(i2, k97Var, arrayList2);
                                    break;
                                default:
                                    this.b.I0(i2, k97Var, arrayList2);
                                    break;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    rr7Var.fragmentView.getLocationInWindow(iArr);
                    int J0 = rr7Var.J0() + iArr[1];
                    int M = ul.M(72.0f) + ((rr7Var.fragmentView.getRootView().getHeight() - iArr[1]) - rr7Var.fragmentView.getHeight()) + rr7Var.H;
                    float M2 = (r2 - ul.M(16.0f)) / mc4Var.getWidth();
                    float M3 = ul.M(22.0f) / M2;
                    sy5Var.Z(new kr7(M3, M2, rr7Var.getThemedColor(svb.d6)));
                    sy5Var.C = ul.M(22.0f);
                    z = true;
                    sy5Var.y = true;
                    sy5Var.z = true;
                    sy5Var.D = 0.5f;
                    sy5Var.l = (int) M3;
                    sy5Var.k = 0;
                    sy5Var.u = true;
                    sy5Var.v = true;
                    sy5Var.S = true;
                    sy5Var.b0 = M2;
                    sy5Var.c0 = true;
                    sy5Var.a0 = true;
                    sy5Var.W = J0;
                    sy5Var.X = M;
                    sy5Var.o0 = true;
                    sy5Var.g0 = true;
                    sy5Var.c0();
                } else if (rr7Var.getParentActivity() != null) {
                    Point point = ul.q;
                    if (point.x <= point.y) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", -k97.B0(k97Var2.k));
                        bundle2.putInt("message_id", k97Var2.f1());
                        if (rr7Var.getMessagesController().C(bundle2, rr7Var, null, null)) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, rr7Var.resourceProvider, rr7Var.getParentActivity());
                            if (z2) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(rr7Var.E0(12, new Runnable(rr7Var) { // from class: br7
                                    public final /* synthetic */ rr7 b;

                                    {
                                        this.b = rr7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b2;
                                        k97 k97Var3 = k97Var2;
                                        int i4 = i;
                                        rr7 rr7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                rr7Var2.finishPreviewFragment();
                                                rr7Var2.K1(i4, k97Var3, true);
                                                break;
                                            default:
                                                rr7Var2.finishPreviewFragment();
                                                rr7Var2.K1(i4, k97Var3, false);
                                                break;
                                        }
                                    }
                                }, new Runnable(rr7Var) { // from class: br7
                                    public final /* synthetic */ rr7 b;

                                    {
                                        this.b = rr7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b;
                                        k97 k97Var3 = k97Var2;
                                        int i4 = i;
                                        rr7 rr7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                rr7Var2.finishPreviewFragment();
                                                rr7Var2.K1(i4, k97Var3, true);
                                                break;
                                            default:
                                                rr7Var2.finishPreviewFragment();
                                                rr7Var2.K1(i4, k97Var3, false);
                                                break;
                                        }
                                    }
                                }), n0f.o(-1, 64));
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(rr7Var.getParentActivity(), rr7Var.resourceProvider), n0f.o(-1, 8));
                            }
                            final String C02 = rr7Var.C0(i, k97Var2);
                            if (C02 != null) {
                                boolean z3 = !z2;
                                boolean[] zArr2 = new boolean[1];
                                String a0 = fg6.a0(null, null, zArr2[0] ? 2131751315 : 2131751314, jbc.F0(C02, zArr2, null, true));
                                Runnable runnable3 = new Runnable(rr7Var) { // from class: wq7
                                    public final /* synthetic */ rr7 b;

                                    {
                                        this.b = rr7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b;
                                        String str2 = C02;
                                        rr7 rr7Var2 = this.b;
                                        switch (b52) {
                                            case 0:
                                                rr7Var2.B0(str2);
                                                break;
                                            default:
                                                rr7Var2.B0(str2);
                                                break;
                                        }
                                    }
                                };
                                i3 = 2131745132;
                                bundle = bundle2;
                                str = null;
                                c8 C1 = C1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z3, false, R.drawable.msg_block2, a0, runnable3);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                C1.setMultiline(false);
                            } else {
                                bundle = bundle2;
                                str = null;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                i3 = 2131745132;
                            }
                            final byte b6 = 1;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            C1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z2 && C02 == null, true, R.drawable.msg_share, fg6.M0(i3, str), new Runnable(this) { // from class: xq7
                                public final /* synthetic */ rr7 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (b6) {
                                        case 0:
                                            this.b.I0(i, k97Var2, arrayList2);
                                            break;
                                        default:
                                            this.b.I0(i, k97Var2, arrayList2);
                                            break;
                                    }
                                }
                            });
                            N0();
                            View view2 = this.fragmentView;
                            if (view2 != null && view2.getWidth() != 0) {
                                if (this.C0 == null) {
                                    vb vbVar = new vb((byte) 22, getParentActivity(), this);
                                    this.C0 = vbVar;
                                    vbVar.setForeground(new ColorDrawable(qo2.o(getThemedColor(svb.d6), 100)));
                                    this.C0.setImportantForAccessibility(2);
                                    this.C0.setOnClickListener(new pq7(this, (byte) 1));
                                    ((FrameLayout) this.fragmentView).addView(this.C0, n0f.c(-1.0f, -1));
                                }
                                int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(getThemedColor(svb.d6));
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.scale(0.11111111f, 0.11111111f);
                                this.C0.setVisibility(8);
                                this.fragmentView.draw(canvas);
                                Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / yt7.J2));
                                this.C0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                                this.C0.setAlpha(0.0f);
                                this.C0.setVisibility(0);
                                this.C0.bringToFront();
                                M1(false);
                            }
                            t0(i, k97Var2);
                            gw1 gw1Var = new gw1(bundle);
                            if (presentFragmentAsPreviewWithMenu(gw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                                gw1Var.ia = true;
                                z = true;
                            } else {
                                S0();
                                z = true;
                            }
                        }
                    }
                }
                if (view.getParent() instanceof mr7) {
                    mr7 mr7Var = (mr7) view.getParent();
                    mr7Var.D3 = z;
                    mr7Var.E3 = false;
                    mr7Var.G0();
                    if (mr7Var.getParent() != null) {
                        mr7Var.getParent().requestDisallowInterceptTouchEvent(z);
                    }
                }
                return Boolean.TRUE;
            }
        }
        z = true;
        if (view.getParent() instanceof mr7) {
        }
        return Boolean.TRUE;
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 11));
        gta D = this.simpleActionBar.D();
        this.T = D;
        byte b2 = 1;
        this.M = D.a(1, this.U ? R.drawable.news_compact : R.drawable.news_expanded);
        X1(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(fg6.M0(2131747967, null));
        p66 p66Var = new p66((byte) 5, context, this);
        oq7 oq7Var = new oq7(this);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(p66Var, oq7Var);
        int i = svb.d6;
        qwb.h(i, getResourceProvider(), p66Var);
        this.fragmentView = p66Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        os1 os1Var = new os1((byte) 4, context, this);
        this.x = os1Var;
        os1Var.setAllowDisallowInterceptTouch(false);
        byte b3 = 3;
        this.x.setAdapter(new eo0(b3, context, this));
        p66Var.addView(this.x, n0f.e(-1, -1, yt7.D1));
        nr7[] nr7VarArr = this.b;
        nr7VarArr[2].g = z0(context, 2);
        nr7VarArr[2].g.setAlpha(0.0f);
        nr7VarArr[2].g.setVisibility(8);
        p66Var.addView(nr7VarArr[2].g, n0f.c(-1.0f, -1));
        hh0 baseSimpleGlass = getBaseSimpleGlass();
        os1 os1Var2 = this.x;
        ata ataVar = this.simpleActionBar;
        nvb nvbVar = this.resourceProvider;
        baseSimpleGlass.m = p66Var;
        baseSimpleGlass.n = os1Var2;
        baseSimpleGlass.a.c(os1Var2);
        baseSimpleGlass.l(p66Var, ataVar, nvbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Q0(false));
        getBaseSimpleGlass().o = new gh0(this, p66Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        gr7 gr7Var = new gr7(this, context);
        this.L = gr7Var;
        gr7Var.setImportantForAccessibility(2);
        p66Var.addView(this.L, p66Var.indexOfChild(this.simpleActionBar), n0f.e(-1, 0, 48));
        kl3 kl3Var = new kl3(context, this.resourceProvider, b2);
        kl3Var.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        kl3Var.setPivotX(0.0f);
        kl3Var.setPivotY(0.0f);
        String M0 = fg6.M0(2131745509, null);
        n7 n7Var = kl3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(fg6.M0(2131745509, null));
        lm0 c = getBaseSimpleGlass().c.c(kl3Var, null, false);
        c.q(Q0(false));
        kl3Var.setupBlurredBackground(c);
        kl3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new xt0(this, (byte) 15));
        kl3Var.setCloseButtonOnClickListener(new rq7(this, b));
        kl3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new fm6(this, b3));
        this.E = kl3Var;
        p66Var.addView(kl3Var, p66Var.indexOfChild(this.L), n0f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        er7 er7Var = new er7(context, this.resourceProvider);
        lm0 c2 = getBaseSimpleGlass().c.c(er7Var, null, false);
        c2.q(Q0(true));
        c2.s(ul.M(18.0f));
        c2.r(ul.M(6.666f));
        er7Var.setBlurredBackground(c2);
        er7Var.setPadding(0, ul.M(7.0f), 0, ul.M(7.0f));
        er7Var.setDelegate(new pm4(this));
        er7Var.a(0, 0, fg6.M0(2131747982, null));
        er7Var.a(1, 1, fg6.M0(2131754355, null));
        er7Var.G.setItemAnimator(null);
        er7Var.J.f();
        er7Var.j(1.0f, 0);
        this.y = er7Var;
        this.simpleActionBar.addView(er7Var, n0f.e(-2, -2, 1));
        nm0 nm0Var = this.D0;
        if (nm0Var == null) {
            n35 n35Var = new n35();
            this.a = n35Var;
            n35Var.a(getThemedColor(i));
            nm0 nm0Var2 = new nm0(n35Var, n35Var, n35Var);
            this.D0 = nm0Var2;
            nm0Var = nm0Var2;
        }
        gy8 gy8Var = new gy8(context);
        this.I = gy8Var;
        lm0 c3 = nm0Var.c(gy8Var, new em0(i, this.resourceProvider), false);
        c3.r(ul.M(8.0f));
        c3.s(ul.M(22.0f));
        this.I.setBackground(c3);
        b7f.b(this.I, 0.02f, 1.2f);
        g61 g61Var = new g61(this.resourceProvider, context, true);
        this.J = g61Var;
        g61Var.setUseWrapContent(true);
        this.J.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(fg6.M0(2131747968, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, n0f.e(-2, -1, 17));
        this.I.setOnClickListener(new pq7(this, b));
        p66Var.addView(this.I, n0f.e(-2, 60, 81));
        this.K = null;
        W1(false);
        p1();
        setBulletinDelegate(new yy(this, (byte) 13));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.f0;
        if (currentPosition != i2) {
            this.g0 = true;
            this.x.setPosition(i2);
            this.g0 = false;
        }
        return p66Var;
    }

    public final void d1() {
        int H0 = H0();
        byte b = 1;
        if (H0 != 2) {
            if (H0 == 3) {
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
            W1(true);
            TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
            tL_feed_setInterestCategories.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new iq7(this, tL_feed_setInterestCategories, b)), this.classGuid);
            return;
        }
        if (this.i0 == 0) {
            if (this.n0 == null) {
                this.n0 = R1();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = ks7.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((wg7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.j0);
            hashSet3.retainAll(hashSet2);
            ks7.n(this.currentAccount, hashSet2, hashSet3);
            this.i0 = (byte) 2;
            V1(this.b[1]);
            W1(true);
            ks7.l(this.currentAccount, new sq7(this, b));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0138  */
    @Override // ut7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        mr7 mr7Var;
        mr7 mr7Var2;
        TL_feed.FeedPosition feedPosition;
        if (i == yt7.Q) {
            q1(1, true);
            return;
        }
        int i7 = yt7.R;
        nr7[] nr7VarArr = this.b;
        if (i == i7) {
            V1(nr7VarArr[0]);
            V1(nr7VarArr[1]);
            n0();
            boolean z = ks7.e(this.currentAccount).c;
            if (this.h0 || this.d0 || z == this.f0) {
                return;
            }
            this.f0 = z ? 1 : 0;
            os1 os1Var = this.x;
            if (os1Var == null || os1Var.getCurrentPosition() == z) {
                return;
            }
            this.g0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.g0 = false;
            return;
        }
        if (i == yt7.S) {
            TL_update.TL_updateReadFeed tL_updateReadFeed = (TL_update.TL_updateReadFeed) objArr[0];
            if (tL_updateReadFeed.filter_id != 0 || (feedPosition = tL_updateReadFeed.max_position) == null) {
                return;
            }
            nr7 nr7Var = nr7VarArr[1];
            if (V0(feedPosition, nr7Var.H)) {
                nr7Var.H = tL_updateReadFeed.max_position;
                gk7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new ci7((Object) messagesStorage, (Object) nr7Var.G, (Object) nr7Var.H, (byte) 4));
                Y1(1, true);
                return;
            }
            return;
        }
        if (i == yt7.r) {
            if (qh7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = ks7.b(this.currentAccount);
            if (b != this.v0) {
                this.v0 = b;
                V1(nr7VarArr[1]);
            }
            o1();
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
        if (!se2.V(M0) || se2.r0(M0)) {
            return;
        }
        nr7 nr7Var2 = nr7VarArr[1];
        boolean z2 = nr7Var2.t;
        ArrayList arrayList = nr7Var2.a;
        if (!z2) {
            return;
        }
        if (nr7Var2.s && nr7Var2.x) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (mr7Var2 = nr7Var2.g) == null || mr7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = nr7Var2.g.g3.K0();
            View m = i3 >= 0 ? nr7Var2.g.g3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - nr7Var2.g.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((k97) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && i0(nr7Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && nr7Var2.H == null) {
                            nr7Var2.f.add(D1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (mr7Var = nr7Var2.g) == null) {
                        V1(nr7Var2);
                    } else {
                        mr7Var.h3.O(false);
                        if (i3 >= 0) {
                            nr7Var2.g.g3.g1(i3 + size3, i4);
                        }
                        b2();
                        Y1(1, true);
                    }
                    U1(nr7Var2);
                    G1(1);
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

    public final void e1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        nr7[] nr7VarArr = this.b;
        if (!z) {
            this.r = true;
            V1(nr7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        ks7 e = ks7.e(i);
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
        W1(false);
        V1(nr7VarArr[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d6, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f1(TLObject tLObject, nr7 nr7Var, int i, String str, boolean z) {
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z2;
        mr7 mr7Var;
        fr7 fr7Var;
        mr7 mr7Var2;
        mr7 mr7Var3;
        ArrayList<TL_feed.FeedItem> arrayList;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            ks7.a(this.currentAccount, ks7.p((TL_feed.FeedMessages) tLObject));
        }
        nr7Var.s = false;
        ArrayList arrayList2 = nr7Var.a;
        if (nr7Var.w) {
            nr7Var.w = false;
            q1(i, true);
            return;
        }
        if (i == 2 && !str.equals(this.R)) {
            if (TextUtils.isEmpty(this.R) || this.S != null) {
                V1(nr7Var);
                return;
            } else {
                q1(i, true);
                return;
            }
        }
        boolean z3 = z || !nr7Var.t;
        nr7Var.t = true;
        nr7Var.x = false;
        if (z && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
            arrayList2.clear();
            nr7Var.b.clear();
            nr7Var.c.clear();
            nr7Var.d.clear();
            nr7Var.e.clear();
            nr7Var.p = null;
            nr7Var.r = Utilities.b.nextInt(3);
            nr7Var.G = null;
            nr7Var.u = false;
            nr7Var.J.clear();
            tr7 g0 = g0(i);
            if (g0 != null) {
                g0.d.clear();
            }
        }
        if (tLObject instanceof TL_feed.ForYouFeed) {
            TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
            Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
            q0(forYouFeed.users, forYouFeed.chats);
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
                    o0(nr7Var, Collections.singletonList(tL_feedItemMessage.message), new ld4(valueOf, i6, "preview"));
                    if (i0(nr7Var, tL_feedItemMessage.message, -1)) {
                        i3++;
                    }
                } else if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                    ArrayList<TLRPC.Message> arrayList4 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                    if (arrayList4 != null) {
                        i6++;
                        o0(nr7Var, arrayList4, new ld4(valueOf, i6, "preview"));
                    }
                    TLRPC.Message x1 = x1(arrayList4);
                    if (i0(nr7Var, x1, -1)) {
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
                            if (message2 != x1) {
                                i0(nr7Var, message2, -1);
                            }
                            arrayList3 = arrayList5;
                            arrayList4 = arrayList6;
                        }
                    }
                } else {
                    arrayList = arrayList3;
                    if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i == 0 && !this.s && !O0(nr7Var)) {
                        arrayList2.add(feedItem2);
                    }
                    arrayList3 = arrayList;
                }
                arrayList = arrayList3;
                arrayList3 = arrayList;
            }
        } else if (tLObject instanceof TL_feed.TL_feedMessages) {
            TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
            q0(tL_feedMessages.users, tL_feedMessages.chats);
            TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
            if (feedPosition != null && V0(feedPosition, nr7Var.H)) {
                nr7Var.H = tL_feedMessages.read_max_position;
            }
            i2 = tL_feedMessages.messages.size();
            ArrayList<TLRPC.Message> arrayList7 = tL_feedMessages.messages;
            int size3 = arrayList7.size();
            int i8 = 0;
            i3 = 0;
            while (i8 < size3) {
                TLRPC.Message message3 = arrayList7.get(i8);
                i8++;
                if (i0(nr7Var, message3, -1)) {
                    i3++;
                }
            }
            TL_feed.FeedPosition feedPosition2 = tL_feedMessages.min_position;
            if (feedPosition2 != null) {
                nr7Var.G = feedPosition2;
            } else if (!tL_feedMessages.messages.isEmpty()) {
                TLRPC.Message message4 = (TLRPC.Message) f10.g(1, tL_feedMessages.messages);
                TL_feed.FeedPosition feedPosition3 = new TL_feed.FeedPosition();
                nr7Var.G = feedPosition3;
                feedPosition3.date = message4.date;
                feedPosition3.peer = message4.peer_id;
                feedPosition3.id = message4.id;
            }
        } else {
            if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                nr7Var.v = true;
            }
            i2 = 0;
            i3 = 0;
        }
        if (!nr7Var.v) {
            if (i != 2) {
                if (i == 0) {
                }
                nr7Var.u = r1;
                if (i != 0 || i == 1) {
                    G1(i);
                }
            }
            boolean z4 = true;
            nr7Var.u = z4;
            if (i != 0) {
            }
            G1(i);
        }
        boolean z5 = z3 & ((nr7Var.v || nr7Var.g == null) ? false : true);
        if (z5) {
            i4 = 0;
            nr7Var.g.h3.O(false);
        } else {
            i4 = 0;
            V1(nr7Var);
        }
        if (z && !nr7Var.v && (mr7Var3 = nr7Var.g) != null) {
            mr7Var3.z0(i4);
        }
        if (z5 && (mr7Var2 = nr7Var.g) != null) {
            mr7Var2.getViewTreeObserver().addOnPreDrawListener(new ib(mr7Var2, (byte) 7));
            mr7Var2.invalidate();
        }
        if (!z || (fr7Var = nr7Var.i) == null) {
            b = 0;
        } else {
            b = 0;
            fr7Var.setRefreshing(false);
        }
        if (i == 1 && (mr7Var = nr7Var.g) != null) {
            mr7Var.post(new yq7(this, nr7Var, b));
        }
        if (i == 0) {
            if (z && !this.f && !O0(nr7Var)) {
                HashSet hashSet = this.d;
                hashSet.clear();
                hashSet.addAll(this.e);
            }
            z2 = true;
            W1(true);
        } else {
            z2 = true;
        }
        if (i == 0 || i == z2) {
            Y1(i, z2);
        }
        if (z) {
            r0(i);
        }
        mr7 mr7Var4 = nr7Var.g;
        if (mr7Var4 != null) {
            mr7Var4.post(new qq7(this, i, (byte) 3));
        }
    }

    public final tr7 g0(int i) {
        if (i < 0) {
            return null;
        }
        tr7[] tr7VarArr = this.s0;
        if (i >= tr7VarArr.length) {
            return null;
        }
        if (tr7VarArr[i] == null) {
            tr7VarArr[i] = new tr7(this.currentAccount, i == 0);
        }
        return tr7VarArr[i];
    }

    public final /* synthetic */ void g1(TLObject tLObject, nr7 nr7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        mr7 mr7Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            ks7.a(this.currentAccount, ks7.p((TL_feed.FeedMessages) tLObject));
        }
        nr7Var.C = false;
        HashSet hashSet = nr7Var.f;
        ArrayList arrayList2 = nr7Var.a;
        if (nr7Var.s && nr7Var.x) {
            return;
        }
        boolean P0 = P0(nr7Var);
        if (P0 && (mr7Var = nr7Var.g) != null) {
            if (mr7Var.getChildCount() > 0) {
                i2 = nr7Var.g.g3.K0();
                View m = i2 >= 0 ? nr7Var.g.g3.m(i2) : null;
                if (m != null) {
                    i3 = m.getTop() - nr7Var.g.getPaddingTop();
                }
            } else {
                i2 = 0;
                i3 = 0;
            }
            if (i == 0 || !(tLObject instanceof TL_feed.ForYouFeed)) {
                if (i == 1 || !(tLObject instanceof TL_feed.TL_feedMessages)) {
                }
                TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                q0(tL_feedMessages.users, tL_feedMessages.chats);
                TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                if (feedPosition != null && V0(feedPosition, nr7Var.H)) {
                    nr7Var.H = tL_feedMessages.read_max_position;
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
                        if (nr7Var.b.contains(k97.B0(message2) + ":" + message2.id)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (P0 && !z && tL_feedMessages.messages.size() >= 30) {
                    nr7Var.E = true;
                    Y1(1, true);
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
                    if (i0(nr7Var, message4, i5)) {
                        if (arrayList2.size() > size3) {
                            i5++;
                        }
                        arrayList4.add(D1(message4));
                    }
                }
                if (i5 <= 0) {
                    Y1(1, true);
                    return;
                }
                if (P0 && nr7Var.H == null) {
                    hashSet.addAll(arrayList4);
                }
                U1(nr7Var);
                G1(1);
                mr7 mr7Var2 = nr7Var.g;
                if (mr7Var2 != null) {
                    mr7Var2.h3.O(false);
                    if (P0 && i2 >= 0) {
                        nr7Var.g.g3.g1(i2 + i5, i3);
                    }
                    nr7Var.g.post(new rq7(this, (byte) 4));
                    return;
                }
                return;
            }
            TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
            Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
            q0(forYouFeed.users, forYouFeed.chats);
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
                    o0(nr7Var, Collections.singletonList(message5), new ld4(valueOf, i8, "preview"));
                    int size5 = arrayList.size();
                    if (i0(nr7Var, message5, i7)) {
                        if (arrayList.size() > size5) {
                            i7++;
                        }
                        arrayList6.add(D1(message5));
                    }
                } else {
                    arrayList = arrayList2;
                    if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                        ArrayList<TLRPC.Message> arrayList9 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                        if (arrayList9 != null) {
                            i8++;
                            o0(nr7Var, arrayList9, new ld4(valueOf, i8, "preview"));
                        }
                        TLRPC.Message x1 = x1(arrayList9);
                        int size6 = arrayList.size();
                        if (i0(nr7Var, x1, i7)) {
                            if (arrayList.size() > size6) {
                                i7++;
                            }
                            if (x1 != null) {
                                arrayList6.add(D1(x1));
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
                                if (message7 != x1) {
                                    i0(nr7Var, message7, i7);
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
                if (P0) {
                    hashSet.addAll(arrayList6);
                }
                U1(nr7Var);
                G1(0);
                mr7 mr7Var3 = nr7Var.g;
                if (mr7Var3 != null) {
                    mr7Var3.h3.O(false);
                    if (P0 && i2 >= 0) {
                        nr7Var.g.g3.g1(i2 + i7, i3);
                    }
                    nr7Var.g.post(new rq7(this, (byte) 3));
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

    public final /* synthetic */ nc4 h1(Context context, boolean z) {
        return new nc4(this.resourceProvider, context, !z);
    }

    public final boolean i0(nr7 nr7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = k97.B0(message) + ":" + message.id;
            HashSet hashSet = nr7Var.b;
            ArrayList arrayList = nr7Var.a;
            if (hashSet.add(str)) {
                k97 k97Var = new k97(this.currentAccount, message, false, false);
                if (nr7Var == this.b[2]) {
                    k97Var.L5(this.R, true);
                }
                HashMap hashMap = nr7Var.e;
                String D1 = D1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(D1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(D1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = k97.B0(k97Var.k);
                    long j = k97Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = nr7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof k97) {
                            k97 k97Var2 = (k97) obj;
                            TLRPC.Message message2 = k97Var2.k;
                            if (message2.grouped_id == j && k97.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(k97Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = xg4.t(k97Var2);
                                }
                                arrayList2.add(k97Var);
                                Collections.sort(arrayList2, new sd6((byte) 29));
                                if (!TextUtils.isEmpty(k97Var2.k.message) || TextUtils.isEmpty(k97Var.k.message)) {
                                    k97Var = k97Var2;
                                } else {
                                    identityHashMap.remove(k97Var2);
                                    arrayList.set(i2, k97Var);
                                }
                                identityHashMap.put(k97Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(k97Var);
                    return true;
                }
                arrayList.add(i, k97Var);
                return true;
            }
        }
        return false;
    }

    public final void i1(TLObject tLObject, TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories) {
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
            TL_feed.TL_interestCategories f = ks7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                ks7.e(i).r(i);
            }
            this.s = true;
            nr7[] nr7VarArr = this.b;
            for (int size = nr7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (nr7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    nr7VarArr[0].a.remove(size);
                }
            }
            V1(nr7VarArr[0]);
            z31 Q = h41.b0(this).Q(R.raw.contact_check, 36, fg6.M0(2131747976, null));
            d31 d31Var = Q.e;
            Q.l = true;
            d31Var.pillStyle = true;
            d31Var.f();
            if (d31Var instanceof g31) {
                int themedColor = getThemedColor(svb.wj);
                ((g31) d31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            pvb.x(null, 2131747977, h41.b0(this), null);
        }
        W1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // vn6
    public final q35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j1() {
        gi5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void k0(boolean z) {
        if (this.i0 != 0) {
            return;
        }
        if (this.n0 == null) {
            this.n0 = R1();
        }
        int i = this.currentAccount;
        byte b = 1;
        if (!qh7.s1(i).a4.getBoolean("news_src_archive_answered", false)) {
            qh7.s1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        ks7 e = ks7.e(i);
        e.a = z;
        e.q(i);
        if (Q1() != 2) {
            this.i0 = (byte) 1;
        }
        this.m0 = false;
        V1(this.b[1]);
        ks7.l(this.currentAccount, new sq7(this, b));
    }

    public final void k1(sy5 sy5Var, sr7 sr7Var) {
        sy5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = sr7Var.b;
            h41 b0 = h41.b0(this);
            nvb nvbVar = this.resourceProvider;
            rq7 rq7Var = new rq7(this, (byte) 7);
            ar7 ar7Var = new ar7(this, sr7Var, (byte) 3);
            int i2 = oi9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new p55(parentActivity, nvbVar, 0L, bArr, ar7Var, b0, rq7Var, i));
        }
    }

    public final void l0(boolean z) {
        if (this.q0) {
            return;
        }
        if (z) {
            ks7.o(this.currentAccount, this.r0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!qh7.s1(i).a4.getBoolean("news_tr_answered", false)) {
            qh7.s1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        ks7 e = ks7.e(i);
        e.d = z;
        e.q(i);
        this.q0 = true;
        V1(this.b[0]);
        W1(true);
        if (z) {
            ks7.k(this.currentAccount, new sq7(this, b));
        } else {
            ul.f3(new rq7(this, (byte) 5), 420L);
        }
        n0();
    }

    public final /* synthetic */ void l1() {
        if (this.q0) {
            return;
        }
        this.p0 = true;
        HashSet hashSet = this.r0;
        hashSet.clear();
        HashSet g = ks7.g(this.currentAccount);
        if (g == null) {
            g = ks7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(at7.l(this.currentAccount));
        V1(this.b[0]);
        W1(true);
    }

    public final void m0(int i) {
        View m;
        float R0;
        jr7 jr7Var = this.Y[i];
        mr7 mr7Var = this.b[i].g;
        if (jr7Var == null || mr7Var == null || (m = mr7Var.g3.m(jr7Var.e)) == null) {
            return;
        }
        boolean z = jr7Var.h;
        or7 or7Var = this.V;
        if (z) {
            float R02 = R0(m, -1.0f);
            float f = jr7Var.i - (jr7Var.j * R02);
            float f2 = jr7Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (or7Var.a - f2) / (1.0f - f2)));
            float f3 = jr7Var.n;
            float f4 = 1.0f - max;
            R0 = f3 - (Math.max(0.0f, f3 - jr7Var.l) * f4);
            float f5 = jr7Var.o;
            float max2 = (Math.max(0.0f, jr7Var.m - f5) * f4) + f5;
            if (f + R02 > max2) {
                f = max2 - R02;
            }
            if (f >= R0) {
                R0 = f;
            }
        } else {
            if (!jr7Var.d) {
                jr7Var.b = Math.round(r2) - ((jr7Var.f + jr7Var.g) - (R0(m, or7Var.b) / 2.0f));
                jr7Var.d = true;
            }
            R0 = ((jr7Var.f + jr7Var.g) - (R0(m, -1.0f) / 2.0f)) + jr7Var.b;
        }
        jr7Var.a = R0;
        jr7Var.c = true;
        mr7Var.g3.g1(jr7Var.e, Math.round(R0) - mr7Var.getPaddingTop());
    }

    public final void m1(String str) {
        if (str.equals(at7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.r0;
        if (equals) {
            d3f.b(this, bd4.P, at7.l(this.currentAccount), new HashSet(hashSet), null, new sq7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        V1(this.b[0]);
        W1(true);
    }

    public final void n0() {
        for (nr7 nr7Var : this.b) {
            if (nr7Var.g != null) {
                for (int i = 0; i < nr7Var.g.getChildCount(); i++) {
                    View childAt = nr7Var.g.getChildAt(i);
                    if (childAt instanceof mc4) {
                        ((mc4) childAt).D(true);
                    }
                }
            }
        }
        T1(0);
    }

    public final /* synthetic */ void n1() {
        this.glassEngine.g();
    }

    public final void o1() {
        if (this.h || qh7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        qh7 messagesController = getMessagesController();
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.N) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        v0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        fp5 fp5Var = this.parentLayout;
        if (fp5Var == null || !((ActionBarLayout) fp5Var).w()) {
            S0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, yt7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, yt7.R);
        getNotificationCenter().b(this, yt7.S);
        getNotificationCenter().b(this, yt7.r);
        o1();
        this.f0 = ks7.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_feed.TL_feed_getSettings(), new ix0(i2, (byte) 3));
        while (true) {
            jd4[] jd4VarArr = this.Z;
            if (i >= jd4VarArr.length) {
                break;
            }
            jd4VarArr[i] = new jd4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        ul.f3(this.a0, 100L);
        String i3 = kd4.i(this.currentAccount);
        if (i3 != null) {
            kd4.e.postRunnable(new sw2(i3, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.A0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((qr7) it.next()).b);
        }
        hashMap.clear();
        S0();
        this.h = true;
        ul.r(this.a0);
        td4 td4Var = this.b0;
        td4Var.e &= td4Var.d;
        td4Var.b();
        for (jd4 jd4Var : this.Z) {
            jd4Var.a.b(false);
            jd4Var.a();
        }
        jxa jxaVar = this.V.c;
        if (jxaVar != null) {
            jxaVar.d();
        }
        Iterator it2 = this.W.values().iterator();
        while (it2.hasNext()) {
            jxa jxaVar2 = ((or7) it2.next()).c;
            if (jxaVar2 != null) {
                jxaVar2.d();
            }
        }
        Iterator it3 = this.X.values().iterator();
        while (it3.hasNext()) {
            jxa jxaVar3 = ((or7) it3.next()).c;
            if (jxaVar3 != null) {
                jxaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        rq7 rq7Var = this.S;
        if (rq7Var != null) {
            ul.r(rq7Var);
        }
        getNotificationCenter().n(this, yt7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, yt7.R);
        getNotificationCenter().n(this, yt7.S);
        getNotificationCenter().n(this, yt7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (nr7 nr7Var : this.b) {
            yq7 yq7Var = nr7Var.I;
            if (yq7Var != null) {
                ul.r(yq7Var);
                nr7Var.I.run();
            }
            nr7Var.g = null;
            nr7Var.h = null;
            nr7Var.i = null;
            nr7Var.j = null;
            nr7Var.k = null;
            nr7Var.l = null;
            nr7Var.m = null;
            nr7Var.n = null;
            nr7Var.o = null;
            nr7Var.p = null;
            nr7Var.q = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        os1 os1Var;
        super.onResume();
        fp5 fp5Var = this.parentLayout;
        if (fp5Var == null || !((ActionBarLayout) fp5Var).w()) {
            S0();
        }
        u0();
        if (!this.d0 || (os1Var = this.x) == null) {
            return;
        }
        s1(os1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            n35 n35Var = this.a;
            if (n35Var != null) {
                n35Var.a(getThemedColor(svb.d6));
            }
            kl3 kl3Var = this.E;
            if (kl3Var != null) {
                kl3Var.updateColors();
            }
            getThemedColor(svb.n6);
            for (int i = 0; i < 2; i++) {
                nr7 nr7Var = this.b[i];
                int i2 = svb.Hi;
                int themedColor = getThemedColor(i2);
                TextView textView = nr7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = nr7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = nr7Var.l;
                if (linearLayout != null) {
                    int M = ul.M(19.0f);
                    int themedColor2 = getThemedColor(svb.Di);
                    int r1 = svb.r1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(svb.i0(M, M, M, M, themedColor2, r1, r1));
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            S0();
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

    @Override // w9d
    public final void p(zad zadVar) {
        int i = zadVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        W1(false);
    }

    public final void p0(nd4 nd4Var, boolean z, String str) {
        this.b0.a(nd4Var, z, PhotoViewer.C0() && PhotoViewer.r0().V0());
        kd4.c(this.currentAccount, nd4Var, str);
    }

    public final void p1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new uq7(this, (byte) 0)), this.classGuid);
    }

    public final void q0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().o1(arrayList, arrayList2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        fr7 fr7Var;
        nr7 nr7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (nr7Var.s) {
            nr7Var.w |= z;
            return;
        }
        if (z || !nr7Var.u) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.R)) {
                    return;
                }
                if (!z && (this.S != null || !nr7Var.t)) {
                    return;
                }
            }
            String str = this.R;
            nr7Var.x = z;
            nr7Var.y = z;
            if (z) {
                nr7Var.f.clear();
                nr7Var.E = false;
                if (i == 0 || i == 1) {
                    nr7Var.F = System.currentTimeMillis();
                    Y1(i, true);
                }
            } else if (!nr7Var.t && (i == 0 || i == 1)) {
                nr7Var.F = System.currentTimeMillis();
            }
            if (z && (fr7Var = nr7Var.i) != null) {
                fr7Var.setRefreshing(true);
            }
            nr7Var.s = true;
            nr7Var.v = false;
            V1(nr7Var);
            if (z) {
                F1(i);
            }
            if (i == 0 || i == 2) {
                TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                tL_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tL_feed_getForYou2.query = str;
                }
                tL_feed_getForYou2.refresh = i == 0 && z && nr7Var.z;
                nr7Var.z = false;
                tL_feed_getForYou = tL_feed_getForYou2;
            } else {
                TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                tL_feed_getFeed.limit = 30;
                tL_feed_getFeed.offset_position = z ? null : nr7Var.G;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new if7(this, nr7Var, i, str, z)), this.classGuid);
        }
    }

    public final void r0(int i) {
        this.B0[i] = -1;
        nr7 nr7Var = this.b[i];
        Iterator it = this.A0.entrySet().iterator();
        while (it.hasNext()) {
            qr7 qr7Var = (qr7) ((Map.Entry) it.next()).getValue();
            if (qr7Var.c == i) {
                ArrayList arrayList = nr7Var.a;
                k97 k97Var = qr7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == k97Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(qr7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void r1(nr7 nr7Var) {
        mr7 mr7Var;
        int i;
        int i2;
        if (this.h || (mr7Var = nr7Var.g) == null) {
            return;
        }
        int K0 = mr7Var.g3.K0();
        int M0 = nr7Var.g.g3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                yfc G = nr7Var.g.h3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof k97) {
                        TLRPC.Message message2 = ((k97) obj).k;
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
                if (V0(feedPosition, nr7Var.H)) {
                    nr7Var.H = feedPosition;
                    gk7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new ci7((Object) messagesStorage, (Object) nr7Var.G, (Object) nr7Var.H, (byte) 4));
                    byte b = 1;
                    Y1(1, true);
                    yq7 yq7Var = nr7Var.I;
                    if (yq7Var != null) {
                        ul.r(yq7Var);
                    }
                    yq7 yq7Var2 = new yq7(this, nr7Var, b);
                    nr7Var.I = yq7Var2;
                    ul.f3(yq7Var2, 500L);
                }
            }
        }
    }

    public final jr7 s0(int i) {
        int S;
        mr7 mr7Var = this.b[i].g;
        if (mr7Var == null || mr7Var.getChildCount() == 0 || !mr7Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (mr7Var.getHeight() - mr7Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < mr7Var.getChildCount(); i2++) {
            View childAt = mr7Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (S = RecyclerView.S(childAt)) != -1) {
                jr7 jr7Var = new jr7();
                jr7Var.e = S;
                jr7Var.f = height;
                jr7Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return jr7Var;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (this.h) {
            return;
        }
        if (i == 0 || i == 1) {
            nr7[] nr7VarArr = this.b;
            nr7 nr7Var = nr7VarArr[i];
            if (!nr7Var.B) {
                nr7Var.D = true;
                return;
            }
            if (!P0(nr7Var)) {
                nr7Var.D = false;
                nr7Var.F = System.currentTimeMillis();
                return;
            }
            if (nr7Var.s || nr7Var.C) {
                nr7Var.D = false;
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (i == 0) {
                long j = nr7Var.F;
                if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                    nr7Var.D = false;
                    return;
                }
            }
            nr7Var.D = false;
            nr7Var.F = currentTimeMillis;
            if (this.h) {
                return;
            }
            if (i == 0 || i == 1) {
                nr7 nr7Var2 = nr7VarArr[i];
                if (nr7Var2.C || nr7Var2.s) {
                    return;
                }
                nr7Var2.C = true;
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new dg7(this, nr7Var2, i)), this.classGuid);
            }
        }
    }

    public final void t0(int i, k97 k97Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        at7 at7Var = this.o0;
        if (i != 0 || k97Var == null || at7Var.k(k97Var.k) != 2 || (j = at7Var.j(k97Var.k)) == null || "?".equals(j)) {
            return;
        }
        tcc tccVar = getMessagesController().l4;
        String l = at7.l(this.currentAccount);
        tccVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (k97Var == null) {
            str = null;
        } else {
            str = k97.B0(k97Var.k) + "_" + k97Var.f1();
        }
        ez6.u(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((k97Var == null || k97Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(k97Var != null ? k97Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(k97Var == null ? 0 : k97Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (k97Var == null || k97Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = k97Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long B0 = k97.B0(k97Var.k);
        mcc mccVar = new mcc();
        mccVar.a = message.edit_date;
        mccVar.b = j;
        mccVar.c = l;
        mccVar.d = message.translatedText;
        synchronized (tccVar.w) {
            tccVar.w.put(B0 + "_" + message.id, mccVar);
        }
        Log.d("NEWSTR", "premium=" + tccVar.getUserConfig().p() + " chatTr=" + tccVar.r() + " avail=" + tccVar.v(B0) + " hasSetting=" + tccVar.a.indexOfKey(B0) + " hidden=" + tccVar.z(B0) + " restricted=" + tccVar.w(j) + " chatTo=" + tccVar.m(B0));
        if (!tccVar.getUserConfig().p() || !tccVar.r() || !tccVar.v(B0) || tccVar.a.indexOfKey(B0) >= 0 || tccVar.z(B0) || tccVar.w(j)) {
            return;
        }
        synchronized (tccVar) {
            tccVar.b.add(Long.valueOf(B0));
            tccVar.e.put(Long.valueOf(B0), j);
            if (!l.equals(tccVar.m(B0))) {
                tccVar.d.put(Long.valueOf(B0), l);
            }
            tccVar.a.put(B0, Boolean.TRUE);
        }
        tccVar.I();
        ArrayList arrayList = (ArrayList) tccVar.n.U.f(B0);
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                k97 k97Var2 = (k97) obj;
                if (k97Var2 != null && tccVar.a(k97Var2.k) && k97Var2.h6(false)) {
                    yt7.f(tccVar.currentAccount).k(2, 0);
                }
            }
        }
        yt7.f(tccVar.currentAccount).k(yt7.R1, Long.valueOf(B0), Boolean.TRUE);
    }

    public final void t1() {
        if (this.h) {
            return;
        }
        u1();
        or7 or7Var = this.V;
        if (or7Var.b()) {
            return;
        }
        Iterator it = this.W.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            or7 or7Var2 = (or7) it.next();
            if (or7Var2.b()) {
                z = true;
            } else if (or7Var2.b == or7Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            z |= ((or7) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.Y, (Object) null);
        nr7[] nr7VarArr = this.b;
        for (nr7 nr7Var : nr7VarArr) {
            mr7 mr7Var = nr7Var.g;
            if (er8.A(mr7Var)) {
                int i = mr7.G3;
                mr7Var.S1();
            }
        }
        for (int i2 = 0; i2 < nr7VarArr.length; i2++) {
            A1(i2);
            y1(i2);
        }
    }

    public final void u0() {
        int i = this.w;
        int i2 = fma.R0;
        if (i != i2) {
            this.w = i2;
            for (nr7 nr7Var : this.b) {
                mr7 mr7Var = nr7Var.g;
                if (mr7Var != null) {
                    mr7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < nr7Var.g.getChildCount(); i3++) {
                        View childAt = nr7Var.g.getChildAt(i3);
                        if (childAt instanceof mc4) {
                            mc4 mc4Var = (mc4) childAt;
                            if (mc4Var.F0 != fma.R0) {
                                k97 k97Var = mc4Var.Q;
                                if (k97Var != null) {
                                    mc4Var.x(k97Var, mc4Var.R);
                                } else {
                                    mc4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void u1() {
        int i = 0;
        while (true) {
            nr7[] nr7VarArr = this.b;
            if (i >= nr7VarArr.length) {
                return;
            }
            mr7 mr7Var = nr7VarArr[i].g;
            if (mr7Var != null) {
                for (int i2 = 0; i2 < mr7Var.getChildCount(); i2++) {
                    View childAt = mr7Var.getChildAt(i2);
                    if (childAt instanceof mc4) {
                        ((mc4) childAt).B();
                    } else if (childAt instanceof vb4) {
                        ((vb4) childAt).p();
                    }
                }
                m0(i);
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        kl3 kl3Var = this.E;
        if (kl3Var == null || !this.N) {
            return;
        }
        kl3Var.post(new ub7(kl3Var, (byte) 13));
        this.E.r.getText().clear();
        ul.v1(this.E.r);
        this.E.r.clearFocus();
        this.E.setCloseButtonVisible(false);
        N1(false);
    }

    public final void v1(int i) {
        if (i == 0 || i == 1) {
            nr7 nr7Var = this.b[i];
            if (i == 1 && nr7Var.E) {
                nr7Var.E = false;
                Y1(1, true);
                q1(1, true);
            } else {
                nr7Var.f.clear();
                Y1(i, true);
                H1(i);
            }
        }
    }

    @Override // vn6
    public final void w() {
        int currentPosition;
        if (this.O) {
            currentPosition = 2;
        } else {
            os1 os1Var = this.x;
            currentPosition = os1Var != null ? os1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            nr7[] nr7VarArr = this.b;
            if (nr7VarArr[currentPosition].g != null) {
                if (currentPosition == 1 && nr7VarArr[1].E) {
                    v1(1);
                } else {
                    H1(currentPosition);
                }
            }
        }
    }

    public final void w0(String str) {
        if (ul.g(str)) {
            h41.b0(this).i(fg6.M0(2131743789, null)).j();
        }
    }

    public final void w1(sr7 sr7Var) {
        tr7 tr7Var;
        if (TextUtils.isEmpty(sr7Var.f) || getParentActivity() == null) {
            return;
        }
        tr7[] tr7VarArr = this.s0;
        int length = tr7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                tr7Var = null;
                break;
            }
            tr7Var = tr7VarArr[i];
            if (tr7Var != null && (tr7Var.d.contains(sr7Var) || tr7Var.c.contains(sr7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (tr7Var != null) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = sr7Var.b.random_id;
            tL_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(tr7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
        }
        q11.t(getParentActivity(), Uri.parse(sr7Var.f), true, false, false, null, null, false, getMessagesController().n4.L2.f, false, false);
    }

    public final FrameLayout x0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(ul.M(24.0f), ul.M(24.0f), ul.M(24.0f), ul.M(24.0f));
        frameLayout.addView(linearLayout, n0f.e(-1, -2, 17));
        gf0 gf0Var = new gf0(context);
        linearLayout.addView(gf0Var, n0f.r(yt7.N1, yt7.N1, 1));
        yw6.d0(this.currentAccount).f2(gf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(i == 1 ? 2131747988 : i == 2 ? 2131747989 : 2131747990, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(ul.o());
        qwb.X(textView, svb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = er8.m(linearLayout, textView, n0f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(fg6.M0(i == 1 ? 2131747991 : i == 2 ? 2131747992 : 2131747993, null));
        m.setTextSize(14.0f);
        qwb.X(m, svb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, n0f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final mi2 y0(Context context) {
        g99 g99Var = new g99(context);
        g99Var.f(R.raw.utyan_empty, yt7.N1, yt7.N1, null);
        g99Var.d();
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131745473, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(ul.o());
        qwb.X(textView, svb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(fg6.M0(2131745480, null));
        textView2.setTextSize(14.0f);
        qwb.X(textView2, svb.y6, getResourceProvider());
        textView2.setGravity(17);
        mi2 mi2Var = new mi2(context, textView, textView2, g99Var);
        mi2Var.setOrientation(1);
        mi2Var.setGravity(17);
        mi2Var.setPadding(ul.M(24.0f), ul.M(12.0f), ul.M(24.0f), ul.M(12.0f));
        mi2Var.addView(g99Var, n0f.t(yt7.N1, yt7.N1, 1, 0, 0, 0, 16));
        mi2Var.addView(textView, n0f.o(-1, -2));
        mi2Var.addView(textView2, n0f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return mi2Var;
    }

    public final void y1(int i) {
        mr7 mr7Var;
        int height;
        int i2;
        int i3;
        tr7 tr7Var;
        View view;
        Integer num;
        tr7 g0 = g0(i);
        nr7 nr7Var = this.b[i];
        if (g0 != null) {
            ArrayList arrayList = g0.d;
            ArrayList arrayList2 = g0.c;
            if (this.h) {
                return;
            }
            mr7 mr7Var2 = nr7Var.g;
            HashMap hashMap = nr7Var.J;
            if (mr7Var2 == null || !nr7Var.t) {
                return;
            }
            if ((nr7Var.s && nr7Var.x) || nr7Var.v || U0() || (height = (mr7Var = nr7Var.g).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < mr7Var.getChildCount(); i4++) {
                View childAt = mr7Var.getChildAt(i4);
                if (childAt instanceof mc4) {
                    mc4 mc4Var = (mc4) childAt;
                    if (mc4Var.getMessage() != null) {
                        String D1 = D1(mc4Var.getMessage().k);
                        hashMap2.put(D1, childAt);
                        hashMap.put(D1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = nr7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof k97) {
                    arrayList3.add(D1(((k97) obj).k));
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
                sr7 sr7Var = arrayList.isEmpty() ? null : (sr7) f10.g(i6, arrayList);
                int indexOf = sr7Var == null ? -1 : arrayList3.indexOf(sr7Var.i);
                if (sr7Var == null) {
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
                int size4 = (sr7Var == null || !nr7Var.u) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    tr7Var = g0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && sr7Var != null) {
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
                    if (i10 >= i9 && (sr7Var == null || f2 >= (height << 1))) {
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
                    g0 = tr7Var;
                }
                i10 = -1;
                if (i10 < 0 && sr7Var == null && nr7Var.u) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                sr7 sr7Var2 = (sr7) arrayList2.remove(0);
                sr7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(sr7Var2);
                i6 = i2;
                i8 = i6;
                g0 = tr7Var;
            }
            i2 = i6;
            if (i8 != 0) {
                V1(nr7Var);
            }
            sr7 sr7Var3 = arrayList.isEmpty() ? null : (sr7) f10.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (sr7Var3 == null || (arrayList3.indexOf(sr7Var3.i) <= i7 && !nr7Var.u)) {
                    F1(i);
                }
            }
        }
    }

    public final mr7 z0(Context context, int i) {
        nr7 nr7Var = this.b[i];
        mr7 mr7Var = new mr7(this, context, i, new f((Object) this, i, (Object) nr7Var, (Object) context, (byte) 7), new qf((Object) this, i, (Object) nr7Var, (byte) 10), new kh((Object) this, i, (byte) 16));
        mr7Var.setClipToPadding(false);
        mr7Var.setPadding(0, J0(), 0, K0(i));
        mr7Var.j(new hr7(this, i, mr7Var, nr7Var));
        this.glassEngine.b(mr7Var);
        return mr7Var;
    }

    @Override // w9d
    public final void x() {
    }
}
